package com.example.myapplication

import android.content.res.Configuration
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Matrix
import android.os.Bundle
import android.provider.MediaStore
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.atan2
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {

    private lateinit var previewView: PreviewView
    private lateinit var overlayImage: ImageView

    private val matrix = Matrix()

    private var mode = 0
    private val NONE = 0
    private val DRAG = 1
    private val ZOOM = 2

    private var startX = 0f
    private var startY = 0f
    private var oldDist = 1f
    private var oldAngle = 0f

    private var isLocked = false
    private var crosshairVisible = false

    // Refresh only localized controls so changing language preserves the camera and matrix.
    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        findViewById<Button>(R.id.loadBtn).setText(R.string.select_image)
        findViewById<View>(R.id.menuBtn).contentDescription = getString(R.string.menu_label)
        findViewById<View>(R.id.opacitySeek).contentDescription = getString(R.string.image_opacity)
    }

    private fun chooseLanguage() {
        val tags = listOf("", "en", "ko", "zh-Hans", "zh-Hant", "ja", "es", "fr", "de")
        val names = arrayOf(getString(R.string.system_default), "English", "한국어",
            "简体中文", "繁體中文", "日本語", "Español", "Français", "Deutsch")
        val current = AppCompatDelegate.getApplicationLocales().toLanguageTags().substringBefore(',')
        AlertDialog.Builder(this)
            .setTitle(R.string.language)
            .setSingleChoiceItems(names, tags.indexOf(current)) { dialog, index ->
                dialog.dismiss()
                AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(tags[index]))
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_main)

        // Keep the camera, reference and crosshair in the same full-screen coordinates.
        val controls = findViewById<View>(R.id.tracingControls)
        ViewCompat.setOnApplyWindowInsetsListener(controls) { view, insets ->
            val safe = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(safe.left, safe.top, safe.right, safe.bottom)
            insets
        }
        ViewCompat.requestApplyInsets(controls)

        previewView = findViewById(R.id.previewView)
        overlayImage = findViewById(R.id.overlayImage)

        val loadBtn = findViewById<Button>(R.id.loadBtn)
        val seekBar = findViewById<SeekBar>(R.id.opacitySeek)
        val menuBtn = findViewById<Button>(R.id.menuBtn)

        val crossV = findViewById<View>(R.id.crosshairVertical)
        val crossH = findViewById<View>(R.id.crosshairHorizontal)

        val settings = getSharedPreferences("tracing", MODE_PRIVATE)
        isLocked = settings.getBoolean("locked", false)
        crosshairVisible = settings.getBoolean("crosshair", false)
        fun updateGuides() {
            crossV.visibility = if (crosshairVisible) View.VISIBLE else View.GONE
            crossH.visibility = crossV.visibility
        }
        updateGuides()
        seekBar.progress = settings.getInt("opacity", 50)
        overlayImage.alpha = seekBar.progress / 100f

        overlayImage.scaleType = ImageView.ScaleType.MATRIX
        overlayImage.imageMatrix = matrix

        // 📸 이미지 선택
        loadBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            startActivityForResult(intent, 1)
        }

        // 🌫️ 투명도
        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                overlayImage.alpha = progress / 100f
                if (fromUser) settings.edit().putInt("opacity", progress).apply()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // ⚙️ 메뉴 버튼
        menuBtn.setOnClickListener {
            val popup = PopupMenu(this, menuBtn)
            popup.menuInflater.inflate(R.menu.menu_main, popup.menu)

            popup.menu.findItem(R.id.lock).setCheckable(true).setChecked(isLocked)
            popup.menu.findItem(R.id.crosshair).setCheckable(true).setChecked(crosshairVisible)

            popup.setOnMenuItemClickListener {
                when (it.itemId) {

                    R.id.language -> {
                        chooseLanguage()
                        true
                    }

                    R.id.lock -> {
                        isLocked = !isLocked
                        settings.edit().putBoolean("locked", isLocked).apply()
                        true
                    }

                    R.id.crosshair -> {
                        crosshairVisible = !crosshairVisible

                        updateGuides()
                        settings.edit().putBoolean("crosshair", crosshairVisible).apply()
                        true
                    }

                    else -> false
                }
            }

            popup.show()
        }

        // 🤏 터치 (이동 + 확대 + 회전)
        overlayImage.setOnTouchListener { _, event ->

            if (isLocked) return@setOnTouchListener true

            when (event.action and MotionEvent.ACTION_MASK) {

                MotionEvent.ACTION_DOWN -> {
                    startX = event.x
                    startY = event.y
                    mode = DRAG
                }

                MotionEvent.ACTION_POINTER_DOWN -> {
                    oldDist = spacing(event)
                    oldAngle = rotation(event)
                    if (oldDist > 10f) {
                        mode = ZOOM
                    }
                }

                MotionEvent.ACTION_MOVE -> {
                    if (mode == DRAG) {
                        val dx = event.x - startX
                        val dy = event.y - startY
                        matrix.postTranslate(dx, dy)
                        overlayImage.imageMatrix = matrix

                        startX = event.x
                        startY = event.y
                    } else if (mode == ZOOM) {
                        val newDist = spacing(event)
                        if (newDist > 10f) {
                            val scale = newDist / oldDist
                            val newAngle = rotation(event)
                            val rotation = newAngle - oldAngle

                            matrix.postScale(scale, scale, overlayImage.width / 2f, overlayImage.height / 2f)
                            matrix.postRotate(rotation, overlayImage.width / 2f, overlayImage.height / 2f)

                            overlayImage.imageMatrix = matrix

                            oldDist = newDist
                            oldAngle = newAngle
                        }
                    }
                }

                MotionEvent.ACTION_UP,
                MotionEvent.ACTION_POINTER_UP -> {
                    mode = NONE
                }
            }
            true
        }

        // 📷 카메라 권한
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.CAMERA),
                100
            )
        } else {
            startCamera()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100 && grantResults.isNotEmpty()) {
            if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startCamera()
            } else {
                Toast.makeText(this, R.string.camera_permission_required, Toast.LENGTH_LONG).show()
            }
        }
    }

    // 거리 계산 (줌)
    private fun spacing(event: MotionEvent): Float {
        if (event.pointerCount < 2) return 0f
        val x = event.getX(0) - event.getX(1)
        val y = event.getY(0) - event.getY(1)
        return sqrt(x * x + y * y)
    }

    // 각도 계산 (회전)
    private fun rotation(event: MotionEvent): Float {
        val dx = event.getX(0) - event.getX(1)
        val dy = event.getY(0) - event.getY(1)
        return Math.toDegrees(atan2(dy, dx).toDouble()).toFloat()
    }

    // 카메라 실행
    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)

        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()

            val preview = Preview.Builder().build()
            preview.setSurfaceProvider(previewView.surfaceProvider)

            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

            cameraProvider.unbindAll()
            cameraProvider.bindToLifecycle(this, cameraSelector, preview)

        }, ContextCompat.getMainExecutor(this))
    }

    // 이미지 선택 결과
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 1 && resultCode == RESULT_OK) {

            overlayImage.setImageURI(data?.data)

            overlayImage.post {

                val drawable = overlayImage.drawable ?: return@post

                val viewWidth = overlayImage.width.toFloat()
                val viewHeight = overlayImage.height.toFloat()

                val imgWidth = drawable.intrinsicWidth.toFloat()
                val imgHeight = drawable.intrinsicHeight.toFloat()

                matrix.reset()

                // 👉 화면에 맞게 기본 스케일 계산
                val scale = minOf(viewWidth / imgWidth, viewHeight / imgHeight)

                // 👉 중앙 위치 계산
                val dx = (viewWidth - imgWidth * scale) / 2
                val dy = (viewHeight - imgHeight * scale) / 2

                matrix.postScale(scale, scale)
                matrix.postTranslate(dx, dy)

                overlayImage.imageMatrix = matrix
            }
        }
    }
}

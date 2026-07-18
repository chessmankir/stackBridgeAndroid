package com.example.stackbridgeandroid

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import com.example.domain.CourseRepository
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject

class CourseDetailsActivity : AppCompatActivity() {
    private var liked = false
    private val courseRepository: CourseRepository by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_course_details)

        val title = intent.getStringExtra(EXTRA_TITLE).orEmpty()
        val rate = intent.getStringExtra(EXTRA_RATE).orEmpty()
        val date = intent.getStringExtra(EXTRA_DATE).orEmpty()
        liked = intent.getBooleanExtra(EXTRA_LIKED, false)
        val imageVariant = intent.getIntExtra(EXTRA_IMAGE, 0)
        val courseId = intent.getIntExtra(EXTRA_ID, -1)

        findViewById<TextView>(R.id.detailsTitle).text = title
        findViewById<android.widget.ImageView>(R.id.detailsImage)
            .setImageResource(if (imageVariant == 0) R.drawable.course_java else R.drawable.course_3d)
        findViewById<TextView>(R.id.detailsRatingDate).text =
            getString(R.string.rating_date_format, rate, formatDate(date))

        findViewById<ImageButton>(R.id.backButton).setOnClickListener { finish() }
        val likeButton = findViewById<ImageButton>(R.id.detailsLikeButton)
        updateLike(likeButton)
        likeButton.setOnClickListener {
            liked = !liked
            if (courseId >= 0) lifecycleScope.launch { courseRepository.setFavorite(courseId, liked) }
            updateLike(likeButton)
        }

        findViewById<LinearLayout>(R.id.detailsHomeTab).setOnClickListener { finish() }
        findViewById<LinearLayout>(R.id.detailsFavoritesTab).setOnClickListener { openHome(HomeActivity.TAB_FAVORITES) }
        findViewById<LinearLayout>(R.id.detailsAccountTab).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun updateLike(button: ImageButton) {
        val color = ContextCompat.getColor(this, if (liked) R.color.accent_green else R.color.screen_background)
        button.imageTintList = ColorStateList.valueOf(color)
    }

    private fun openHome(tab: String) {
        startActivity(Intent(this, HomeActivity::class.java).apply {
            putExtra(HomeActivity.EXTRA_TAB, tab)
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        })
        finish()
    }

    private fun formatDate(value: String): String = runCatching {
        LocalDate.parse(value).format(DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.forLanguageTag("ru")))
    }.getOrDefault(value)

    companion object {
        const val EXTRA_ID = "course_id"
        const val EXTRA_TITLE = "course_title"
        const val EXTRA_RATE = "course_rate"
        const val EXTRA_DATE = "course_date"
        const val EXTRA_LIKED = "course_liked"
        const val EXTRA_IMAGE = "course_image"
    }
}

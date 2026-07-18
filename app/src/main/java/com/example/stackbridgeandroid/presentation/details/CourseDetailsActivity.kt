package com.example.stackbridgeandroid.presentation.details

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import com.example.stackbridgeandroid.R
import com.example.stackbridgeandroid.presentation.home.HomeActivity
import com.example.stackbridgeandroid.presentation.profile.ProfileActivity
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class CourseDetailsActivity : AppCompatActivity() {
    private val viewModel: CourseDetailsViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_course_details)

        val imageVariant = intent.getIntExtra(EXTRA_IMAGE, 0)
        val courseId = intent.getIntExtra(EXTRA_ID, -1)
        viewModel.load(courseId, imageVariant)

        findViewById<ImageButton>(R.id.backButton).setOnClickListener { finish() }
        val likeButton = findViewById<ImageButton>(R.id.detailsLikeButton)
        likeButton.setOnClickListener { viewModel.toggleFavorite() }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    val course = state.course ?: return@collect
                    findViewById<TextView>(R.id.detailsTitle).text = course.title
                    findViewById<android.widget.ImageView>(R.id.detailsImage).setImageResource(
                        if (state.imageVariant == 0) R.drawable.course_java else R.drawable.course_3d
                    )
                    findViewById<TextView>(R.id.detailsRatingDate).text = getString(
                        R.string.rating_date_format, course.rate, formatDate(course.startDate)
                    )
                    updateLike(likeButton, course.hasLike)
                }
            }
        }

        findViewById<LinearLayout>(R.id.detailsHomeTab).setOnClickListener { finish() }
        findViewById<LinearLayout>(R.id.detailsFavoritesTab).setOnClickListener { openHome(HomeActivity.TAB_FAVORITES) }
        findViewById<LinearLayout>(R.id.detailsAccountTab).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun updateLike(button: ImageButton, liked: Boolean) {
        button.setImageResource(if (liked) R.drawable.ic_bookmark_filled else R.drawable.ic_bookmark)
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
        const val EXTRA_IMAGE = "course_image"
    }
}

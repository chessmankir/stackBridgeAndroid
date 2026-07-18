package com.example.stackbridgeandroid.presentation.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import com.example.stackbridgeandroid.R
import com.example.stackbridgeandroid.presentation.home.HomeActivity
import com.example.stackbridgeandroid.presentation.login.MainActivity
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class ProfileActivity : AppCompatActivity() {
    private val viewModel: ProfileViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val coursesAdapter = LearningCoursesAdapter()
        findViewById<RecyclerView>(R.id.profileCourses).apply {
            layoutManager = LinearLayoutManager(this@ProfileActivity)
            adapter = coursesAdapter
        }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { coursesAdapter.submitList(it.courses) }
            }
        }

        findViewById<TextView>(R.id.supportButton).setOnClickListener { showNotReady() }
        findViewById<TextView>(R.id.settingsButton).setOnClickListener { showNotReady() }
        findViewById<TextView>(R.id.logoutButton).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            })
        }
        findViewById<LinearLayout>(R.id.profileHomeTab).setOnClickListener { openHome(null) }
        findViewById<LinearLayout>(R.id.profileFavoritesTab).setOnClickListener {
            openHome(HomeActivity.TAB_FAVORITES)
        }
    }

    private fun showNotReady() {
        Toast.makeText(this, R.string.feature_not_ready, Toast.LENGTH_SHORT).show()
    }

    private fun openHome(tab: String?) {
        startActivity(Intent(this, HomeActivity::class.java).apply {
            tab?.let { putExtra(HomeActivity.EXTRA_TAB, it) }
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        })
        finish()
    }

    private class LearningCoursesAdapter : RecyclerView.Adapter<LearningCoursesAdapter.Holder>() {
        private var items: List<LearningCourse> = emptyList()

        fun submitList(courses: List<LearningCourse>) {
            items = courses
            notifyDataSetChanged()
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = Holder(
            LayoutInflater.from(parent.context).inflate(R.layout.item_profile_course, parent, false) as ViewGroup
        )

        override fun getItemCount() = items.size
        override fun onBindViewHolder(holder: Holder, position: Int) = holder.bind(items[position])

        class Holder(root: ViewGroup) : RecyclerView.ViewHolder(root) {
            private val image: ImageView = root.findViewById(R.id.profileCourseImage)
            private val rating: TextView = root.findViewById(R.id.profileRating)
            private val date: TextView = root.findViewById(R.id.profileDate)
            private val title: TextView = root.findViewById(R.id.profileCourseTitle)
            private val percent: TextView = root.findViewById(R.id.profilePercent)
            private val lessons: TextView = root.findViewById(R.id.profileLessons)
            private val progress: ProgressBar = root.findViewById(R.id.profileProgress)

            fun bind(course: LearningCourse) {
                image.setImageResource(course.image)
                rating.text = course.rate
                date.text = course.date
                title.text = course.title
                percent.text = "${course.percent}%"
                lessons.text = itemView.context.getString(
                    R.string.lessons_progress, course.completed, course.total
                )
                progress.progress = course.percent
            }
        }
    }
}

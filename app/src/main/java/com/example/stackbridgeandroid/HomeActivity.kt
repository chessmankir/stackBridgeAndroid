package com.example.stackbridgeandroid

import android.content.res.ColorStateList
import android.os.Bundle
import android.content.Intent
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.lifecycle.Lifecycle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.domain.Course
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeActivity : AppCompatActivity() {
    private val viewModel: HomeViewModel by viewModel()
    private lateinit var adapter: CoursesAdapter
    private lateinit var list: RecyclerView
    private lateinit var progress: ProgressBar
    private lateinit var empty: TextView
    private lateinit var search: EditText
    private var selectedTab = Tab.HOME
    private var sorted = false
    private var allCourses: List<Course> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        list = findViewById(R.id.coursesList)
        progress = findViewById(R.id.progress)
        empty = findViewById(R.id.emptyMessage)
        search = findViewById(R.id.searchInput)
        adapter = CoursesAdapter(
            onLike = { viewModel.toggleLike(it.id) },
            onCourse = { course, position ->
                startActivity(Intent(this, CourseDetailsActivity::class.java).apply {
                    putExtra(CourseDetailsActivity.EXTRA_ID, course.id)
                    putExtra(CourseDetailsActivity.EXTRA_TITLE, course.title)
                    putExtra(CourseDetailsActivity.EXTRA_RATE, course.rate)
                    putExtra(CourseDetailsActivity.EXTRA_DATE, course.startDate)
                    putExtra(CourseDetailsActivity.EXTRA_LIKED, course.hasLike)
                    putExtra(CourseDetailsActivity.EXTRA_IMAGE, position % 2)
                })
            }
        )
        list.layoutManager = LinearLayoutManager(this)
        list.adapter = adapter

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    progress.visibility = if (state.loading) View.VISIBLE else View.GONE
                    allCourses = state.courses
                    renderCourses(state.error)
                }
            }
        }

        findViewById<TextView>(R.id.sortButton).setOnClickListener {
            sorted = !sorted
            renderCourses(false)
        }
        findViewById<LinearLayout>(R.id.homeTab).setOnClickListener { select(Tab.HOME) }
        findViewById<LinearLayout>(R.id.favoritesTab).setOnClickListener { select(Tab.FAVORITES) }
        findViewById<LinearLayout>(R.id.accountTab).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        applyRequestedTab(intent)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        applyRequestedTab(intent)
    }

    private fun applyRequestedTab(intent: Intent) {
        when (intent.getStringExtra(EXTRA_TAB)) {
            TAB_FAVORITES -> select(Tab.FAVORITES)
            TAB_ACCOUNT -> select(Tab.ACCOUNT)
        }
        intent.removeExtra(EXTRA_TAB)
    }

    private fun select(tab: Tab) {
        selectedTab = tab
        val isHome = tab == Tab.HOME
        findViewById<View>(R.id.searchRow).visibility = if (isHome) View.VISIBLE else View.GONE
        findViewById<View>(R.id.sortButton).visibility = if (isHome) View.VISIBLE else View.GONE
        findViewById<View>(R.id.favoritesTitle).visibility = if (tab == Tab.FAVORITES) View.VISIBLE else View.GONE
        updateTabs()
        renderCourses(false)
    }

    private fun renderCourses(error: Boolean) {
        var shown = when (selectedTab) {
            Tab.HOME -> allCourses
            Tab.FAVORITES -> allCourses.filter { it.hasLike }
            Tab.ACCOUNT -> emptyList()
        }
        if (sorted) shown = viewModel.sorted(shown)
        adapter.submitList(shown)
        empty.visibility = if (!progress.isShown && (error || shown.isEmpty())) View.VISIBLE else View.GONE
        empty.text = when {
            error -> getString(R.string.courses_load_error)
            selectedTab == Tab.FAVORITES -> getString(R.string.favorites_empty)
            selectedTab == Tab.ACCOUNT -> getString(R.string.account_placeholder)
            else -> ""
        }
    }

    private fun updateTabs() {
        listOf(R.id.homeTab to Tab.HOME, R.id.favoritesTab to Tab.FAVORITES, R.id.accountTab to Tab.ACCOUNT).forEach { (id, tab) ->
            val container = findViewById<LinearLayout>(id)
            val color = ContextCompat.getColor(this, if (selectedTab == tab) R.color.accent_green else R.color.text_primary)
            (container.getChildAt(0) as ImageView).apply {
                imageTintList = ColorStateList.valueOf(color)
                setBackgroundResource(if (selectedTab == tab) R.drawable.bg_nav_active else 0)
            }
            (container.getChildAt(1) as TextView).setTextColor(color)
        }
    }

    private enum class Tab { HOME, FAVORITES, ACCOUNT }

    companion object {
        const val EXTRA_TAB = "selected_tab"
        const val TAB_FAVORITES = "favorites"
        const val TAB_ACCOUNT = "account"
    }
}

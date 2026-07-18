package com.example.stackbridgeandroid.presentation.home

import android.content.res.ColorStateList
import android.os.Bundle
import android.content.Intent
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import com.example.stackbridgeandroid.R
import com.example.stackbridgeandroid.presentation.details.CourseDetailsActivity
import com.example.stackbridgeandroid.presentation.profile.ProfileActivity
import androidx.lifecycle.Lifecycle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeActivity : AppCompatActivity() {
    private val viewModel: HomeViewModel by viewModel()
    private lateinit var adapter: CoursesAdapter
    private lateinit var list: RecyclerView
    private lateinit var progress: ProgressBar
    private lateinit var empty: TextView
    private lateinit var search: EditText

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
                    render(state)
                }
            }
        }

        findViewById<TextView>(R.id.sortButton).setOnClickListener {
            viewModel.toggleSorting()
        }
        search.doAfterTextChanged { viewModel.changeQuery(it.toString()) }
        findViewById<LinearLayout>(R.id.homeTab).setOnClickListener { viewModel.selectTab(HomeTab.HOME) }
        findViewById<LinearLayout>(R.id.favoritesTab).setOnClickListener { viewModel.selectTab(HomeTab.FAVORITES) }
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
            TAB_FAVORITES -> viewModel.selectTab(HomeTab.FAVORITES)
            TAB_ACCOUNT -> startActivity(Intent(this, ProfileActivity::class.java))
        }
        intent.removeExtra(EXTRA_TAB)
    }

    private fun render(state: HomeState) {
        val isHome = state.selectedTab == HomeTab.HOME
        findViewById<View>(R.id.searchRow).visibility = if (isHome) View.VISIBLE else View.GONE
        findViewById<View>(R.id.sortButton).visibility = if (isHome) View.VISIBLE else View.GONE
        findViewById<View>(R.id.favoritesTitle).visibility = if (!isHome) View.VISIBLE else View.GONE
        updateTabs(state.selectedTab)
        adapter.submitList(state.visibleCourses)
        empty.visibility = if (!state.loading && (state.error || state.visibleCourses.isEmpty())) View.VISIBLE else View.GONE
        empty.text = when {
            state.error -> getString(R.string.courses_load_error)
            state.selectedTab == HomeTab.FAVORITES -> getString(R.string.favorites_empty)
            else -> ""
        }
    }

    private fun updateTabs(selectedTab: HomeTab) {
        listOf(R.id.homeTab to HomeTab.HOME, R.id.favoritesTab to HomeTab.FAVORITES).forEach { (id, tab) ->
            val container = findViewById<LinearLayout>(id)
            val color = ContextCompat.getColor(this, if (selectedTab == tab) R.color.accent_green else R.color.text_primary)
            (container.getChildAt(0) as ImageView).apply {
                imageTintList = ColorStateList.valueOf(color)
                setBackgroundResource(if (selectedTab == tab) R.drawable.bg_nav_active else 0)
            }
            (container.getChildAt(1) as TextView).setTextColor(color)
        }
    }

    companion object {
        const val EXTRA_TAB = "selected_tab"
        const val TAB_FAVORITES = "favorites"
        const val TAB_ACCOUNT = "account"
    }
}

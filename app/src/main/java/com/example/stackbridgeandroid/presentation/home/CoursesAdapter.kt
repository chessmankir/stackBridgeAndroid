package com.example.stackbridgeandroid.presentation.home

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.domain.model.Course
import com.example.stackbridgeandroid.R
import com.hannesdorfmann.adapterdelegates4.AdapterDelegate
import com.hannesdorfmann.adapterdelegates4.AdapterDelegatesManager
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

class CoursesAdapter(
    onLike: (Course) -> Unit,
    onCourse: (Course, Int) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    private var items: List<Course> = emptyList()
    private val delegates = AdapterDelegatesManager<List<Course>>().apply {
        addDelegate(CourseDelegate(onLike, onCourse))
    }

    fun submitList(courses: List<Course>) {
        items = courses
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int) = delegates.getItemViewType(items, position)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = delegates.onCreateViewHolder(parent, viewType)
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) =
        delegates.onBindViewHolder(items, position, holder, emptyList<Any>())
    override fun getItemCount() = items.size
}

private class CourseDelegate(
    private val onLike: (Course) -> Unit,
    private val onCourse: (Course, Int) -> Unit
) : AdapterDelegate<List<Course>>() {
    override fun isForViewType(items: List<Course>, position: Int) = true

    override fun onCreateViewHolder(parent: ViewGroup): RecyclerView.ViewHolder = Holder(
        LayoutInflater.from(parent.context).inflate(R.layout.item_course, parent, false) as ViewGroup,
        onLike,
        onCourse
    )

    override fun onBindViewHolder(
        items: List<Course>,
        position: Int,
        holder: RecyclerView.ViewHolder,
        payloads: List<Any>
    ) = (holder as Holder).bind(items[position], position)

    private class Holder(
        root: ViewGroup,
        private val onLike: (Course) -> Unit,
        private val onCourse: (Course, Int) -> Unit
    ) : RecyclerView.ViewHolder(root) {
        private val image: ImageView = root.findViewById(R.id.courseImage)
        private val rating: TextView = root.findViewById(R.id.courseRating)
        private val date: TextView = root.findViewById(R.id.courseDate)
        private val like: ImageButton = root.findViewById(R.id.likeButton)
        private val title: TextView = root.findViewById(R.id.courseTitle)
        private val description: TextView = root.findViewById(R.id.courseDescription)
        private val price: TextView = root.findViewById(R.id.coursePrice)
        private val details: TextView = root.findViewById(R.id.detailsButton)

        fun bind(course: Course, position: Int) {
            image.setImageResource(if (position % 2 == 0) R.drawable.course_java else R.drawable.course_3d)
            title.text = course.title
            description.text = course.text
            price.text = itemView.context.getString(R.string.price_format, course.price)
            rating.text = course.rate
            date.text = formatDate(course.startDate)
            val color = ContextCompat.getColor(itemView.context, if (course.hasLike) R.color.accent_green else R.color.text_primary)
            like.setImageResource(if (course.hasLike) R.drawable.ic_bookmark_filled else R.drawable.ic_bookmark)
            like.imageTintList = ColorStateList.valueOf(color)
            like.setOnClickListener { onLike(course) }
            itemView.setOnClickListener { onCourse(course, bindingAdapterPosition) }
            details.setOnClickListener { onCourse(course, bindingAdapterPosition) }
        }

        private fun formatDate(value: String): String = runCatching {
            LocalDate.parse(value).format(DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.forLanguageTag("ru")))
        }.getOrDefault(value)
    }
}

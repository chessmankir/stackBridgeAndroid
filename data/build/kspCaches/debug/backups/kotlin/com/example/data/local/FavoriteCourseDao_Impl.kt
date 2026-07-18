package com.example.`data`.local

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.`data`.local.entity.FavoriteCourseEntity
import com.example.`data`.local.entity.FavoriteStateEntity
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class FavoriteCourseDao_Impl(
  __db: RoomDatabase,
) : FavoriteCourseDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfFavoriteStateEntity: EntityInsertAdapter<FavoriteStateEntity>

  private val __insertAdapterOfFavoriteCourseEntity: EntityInsertAdapter<FavoriteCourseEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfFavoriteStateEntity = object : EntityInsertAdapter<FavoriteStateEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `favorite_state` (`id`) VALUES (?)"

      protected override fun bind(statement: SQLiteStatement, entity: FavoriteStateEntity) {
        statement.bindLong(1, entity.id.toLong())
      }
    }
    this.__insertAdapterOfFavoriteCourseEntity = object : EntityInsertAdapter<FavoriteCourseEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `favorite_courses` (`courseId`) VALUES (?)"

      protected override fun bind(statement: SQLiteStatement, entity: FavoriteCourseEntity) {
        statement.bindLong(1, entity.courseId.toLong())
      }
    }
  }

  public override suspend fun markInitialized(entity: FavoriteStateEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfFavoriteStateEntity.insert(_connection, entity)
  }

  public override suspend fun insert(entity: FavoriteCourseEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfFavoriteCourseEntity.insert(_connection, entity)
  }

  public override fun observeIds(): Flow<List<Int>> {
    val _sql: String = "SELECT courseId FROM favorite_courses"
    return createFlow(__db, false, arrayOf("favorite_courses")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: MutableList<Int> = mutableListOf()
        while (_stmt.step()) {
          val _item: Int
          _item = _stmt.getLong(0).toInt()
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun isInitialized(): Int {
    val _sql: String = "SELECT COUNT(*) FROM favorite_state"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun delete(courseId: Int) {
    val _sql: String = "DELETE FROM favorite_courses WHERE courseId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, courseId.toLong())
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}

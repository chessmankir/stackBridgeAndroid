package com.example.`data`.local

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class CoursesDatabase_Impl : CoursesDatabase() {
  private val _favoriteCourseDao: Lazy<FavoriteCourseDao> = lazy {
    FavoriteCourseDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1, "0f718dac5c90a1c052b870b855a1b865", "33a5b8842a209ea31fb76c8ce6635786") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `favorite_courses` (`courseId` INTEGER NOT NULL, PRIMARY KEY(`courseId`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `favorite_state` (`id` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0f718dac5c90a1c052b870b855a1b865')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `favorite_courses`")
        connection.execSQL("DROP TABLE IF EXISTS `favorite_state`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsFavoriteCourses: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsFavoriteCourses.put("courseId", TableInfo.Column("courseId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysFavoriteCourses: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesFavoriteCourses: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoFavoriteCourses: TableInfo = TableInfo("favorite_courses", _columnsFavoriteCourses, _foreignKeysFavoriteCourses, _indicesFavoriteCourses)
        val _existingFavoriteCourses: TableInfo = read(connection, "favorite_courses")
        if (!_infoFavoriteCourses.equals(_existingFavoriteCourses)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |favorite_courses(com.example.data.local.entity.FavoriteCourseEntity).
              | Expected:
              |""".trimMargin() + _infoFavoriteCourses + """
              |
              | Found:
              |""".trimMargin() + _existingFavoriteCourses)
        }
        val _columnsFavoriteState: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsFavoriteState.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysFavoriteState: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesFavoriteState: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoFavoriteState: TableInfo = TableInfo("favorite_state", _columnsFavoriteState, _foreignKeysFavoriteState, _indicesFavoriteState)
        val _existingFavoriteState: TableInfo = read(connection, "favorite_state")
        if (!_infoFavoriteState.equals(_existingFavoriteState)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |favorite_state(com.example.data.local.entity.FavoriteStateEntity).
              | Expected:
              |""".trimMargin() + _infoFavoriteState + """
              |
              | Found:
              |""".trimMargin() + _existingFavoriteState)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "favorite_courses", "favorite_state")
  }

  public override fun clearAllTables() {
    super.performClear(false, "favorite_courses", "favorite_state")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(FavoriteCourseDao::class, FavoriteCourseDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun favoriteCourseDao(): FavoriteCourseDao = _favoriteCourseDao.value
}

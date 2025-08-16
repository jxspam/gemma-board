package com.clipboardai.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ClipboardDatabase_Impl extends ClipboardDatabase {
  private volatile ClipboardDao _clipboardDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `clipboard_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `rawText` TEXT NOT NULL, `cleanedText` TEXT NOT NULL, `textHash` TEXT NOT NULL, `category` TEXT NOT NULL, `categoryConfidence` REAL NOT NULL, `subCategory` TEXT, `extractedData` TEXT, `enrichedData` TEXT, `embedding` TEXT, `sourceApp` TEXT, `timestamp` INTEGER NOT NULL, `lastAccessedAt` INTEGER, `accessCount` INTEGER NOT NULL, `isFavorite` INTEGER NOT NULL, `isPinned` INTEGER NOT NULL, `userNote` TEXT, `isSensitive` INTEGER NOT NULL, `autoDeleteAt` INTEGER, `searchTokens` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '95ceaa760059a4d7bd8b487bf98e7951')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `clipboard_items`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsClipboardItems = new HashMap<String, TableInfo.Column>(20);
        _columnsClipboardItems.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("rawText", new TableInfo.Column("rawText", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("cleanedText", new TableInfo.Column("cleanedText", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("textHash", new TableInfo.Column("textHash", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("categoryConfidence", new TableInfo.Column("categoryConfidence", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("subCategory", new TableInfo.Column("subCategory", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("extractedData", new TableInfo.Column("extractedData", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("enrichedData", new TableInfo.Column("enrichedData", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("embedding", new TableInfo.Column("embedding", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("sourceApp", new TableInfo.Column("sourceApp", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("lastAccessedAt", new TableInfo.Column("lastAccessedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("accessCount", new TableInfo.Column("accessCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("isFavorite", new TableInfo.Column("isFavorite", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("isPinned", new TableInfo.Column("isPinned", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("userNote", new TableInfo.Column("userNote", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("isSensitive", new TableInfo.Column("isSensitive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("autoDeleteAt", new TableInfo.Column("autoDeleteAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsClipboardItems.put("searchTokens", new TableInfo.Column("searchTokens", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysClipboardItems = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesClipboardItems = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoClipboardItems = new TableInfo("clipboard_items", _columnsClipboardItems, _foreignKeysClipboardItems, _indicesClipboardItems);
        final TableInfo _existingClipboardItems = TableInfo.read(db, "clipboard_items");
        if (!_infoClipboardItems.equals(_existingClipboardItems)) {
          return new RoomOpenHelper.ValidationResult(false, "clipboard_items(com.clipboardai.data.ClipboardEntity).\n"
                  + " Expected:\n" + _infoClipboardItems + "\n"
                  + " Found:\n" + _existingClipboardItems);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "95ceaa760059a4d7bd8b487bf98e7951", "c5ad59771463875a8ed7379f537efb34");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "clipboard_items");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `clipboard_items`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ClipboardDao.class, ClipboardDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ClipboardDao clipboardDao() {
    if (_clipboardDao != null) {
      return _clipboardDao;
    } else {
      synchronized(this) {
        if(_clipboardDao == null) {
          _clipboardDao = new ClipboardDao_Impl(this);
        }
        return _clipboardDao;
      }
    }
  }
}

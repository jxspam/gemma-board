package com.clipboardai.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.IllegalStateException;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ClipboardDao_Impl implements ClipboardDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ClipboardEntity> __insertionAdapterOfClipboardEntity;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<ClipboardEntity> __deletionAdapterOfClipboardEntity;

  private final EntityDeletionOrUpdateAdapter<ClipboardEntity> __updateAdapterOfClipboardEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOldItems;

  private final SharedSQLiteStatement __preparedStmtOfDeleteExpiredItems;

  private final SharedSQLiteStatement __preparedStmtOfIncrementAccessCount;

  public ClipboardDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfClipboardEntity = new EntityInsertionAdapter<ClipboardEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR IGNORE INTO `clipboard_items` (`id`,`rawText`,`cleanedText`,`textHash`,`category`,`categoryConfidence`,`subCategory`,`extractedData`,`enrichedData`,`embedding`,`sourceApp`,`timestamp`,`lastAccessedAt`,`accessCount`,`isFavorite`,`isPinned`,`userNote`,`isSensitive`,`autoDeleteAt`,`searchTokens`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ClipboardEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getRawText() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getRawText());
        }
        if (value.getCleanedText() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getCleanedText());
        }
        if (value.getTextHash() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getTextHash());
        }
        final String _tmp = __converters.fromCategory(value.getCategory());
        if (_tmp == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, _tmp);
        }
        stmt.bindDouble(6, value.getCategoryConfidence());
        if (value.getSubCategory() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getSubCategory());
        }
        if (value.getExtractedData() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getExtractedData());
        }
        if (value.getEnrichedData() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getEnrichedData());
        }
        final String _tmp_1 = __converters.fromFloatArray(value.getEmbedding());
        if (_tmp_1 == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, _tmp_1);
        }
        if (value.getSourceApp() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getSourceApp());
        }
        final Long _tmp_2 = __converters.dateToTimestamp(value.getTimestamp());
        if (_tmp_2 == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindLong(12, _tmp_2);
        }
        final Long _tmp_3 = __converters.dateToTimestamp(value.getLastAccessedAt());
        if (_tmp_3 == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindLong(13, _tmp_3);
        }
        stmt.bindLong(14, value.getAccessCount());
        final int _tmp_4 = value.isFavorite() ? 1 : 0;
        stmt.bindLong(15, _tmp_4);
        final int _tmp_5 = value.isPinned() ? 1 : 0;
        stmt.bindLong(16, _tmp_5);
        if (value.getUserNote() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getUserNote());
        }
        final int _tmp_6 = value.isSensitive() ? 1 : 0;
        stmt.bindLong(18, _tmp_6);
        final Long _tmp_7 = __converters.dateToTimestamp(value.getAutoDeleteAt());
        if (_tmp_7 == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindLong(19, _tmp_7);
        }
        if (value.getSearchTokens() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getSearchTokens());
        }
      }
    };
    this.__deletionAdapterOfClipboardEntity = new EntityDeletionOrUpdateAdapter<ClipboardEntity>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `clipboard_items` WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ClipboardEntity value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfClipboardEntity = new EntityDeletionOrUpdateAdapter<ClipboardEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `clipboard_items` SET `id` = ?,`rawText` = ?,`cleanedText` = ?,`textHash` = ?,`category` = ?,`categoryConfidence` = ?,`subCategory` = ?,`extractedData` = ?,`enrichedData` = ?,`embedding` = ?,`sourceApp` = ?,`timestamp` = ?,`lastAccessedAt` = ?,`accessCount` = ?,`isFavorite` = ?,`isPinned` = ?,`userNote` = ?,`isSensitive` = ?,`autoDeleteAt` = ?,`searchTokens` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ClipboardEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getRawText() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getRawText());
        }
        if (value.getCleanedText() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getCleanedText());
        }
        if (value.getTextHash() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getTextHash());
        }
        final String _tmp = __converters.fromCategory(value.getCategory());
        if (_tmp == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, _tmp);
        }
        stmt.bindDouble(6, value.getCategoryConfidence());
        if (value.getSubCategory() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getSubCategory());
        }
        if (value.getExtractedData() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getExtractedData());
        }
        if (value.getEnrichedData() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getEnrichedData());
        }
        final String _tmp_1 = __converters.fromFloatArray(value.getEmbedding());
        if (_tmp_1 == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, _tmp_1);
        }
        if (value.getSourceApp() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getSourceApp());
        }
        final Long _tmp_2 = __converters.dateToTimestamp(value.getTimestamp());
        if (_tmp_2 == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindLong(12, _tmp_2);
        }
        final Long _tmp_3 = __converters.dateToTimestamp(value.getLastAccessedAt());
        if (_tmp_3 == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindLong(13, _tmp_3);
        }
        stmt.bindLong(14, value.getAccessCount());
        final int _tmp_4 = value.isFavorite() ? 1 : 0;
        stmt.bindLong(15, _tmp_4);
        final int _tmp_5 = value.isPinned() ? 1 : 0;
        stmt.bindLong(16, _tmp_5);
        if (value.getUserNote() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getUserNote());
        }
        final int _tmp_6 = value.isSensitive() ? 1 : 0;
        stmt.bindLong(18, _tmp_6);
        final Long _tmp_7 = __converters.dateToTimestamp(value.getAutoDeleteAt());
        if (_tmp_7 == null) {
          stmt.bindNull(19);
        } else {
          stmt.bindLong(19, _tmp_7);
        }
        if (value.getSearchTokens() == null) {
          stmt.bindNull(20);
        } else {
          stmt.bindString(20, value.getSearchTokens());
        }
        stmt.bindLong(21, value.getId());
      }
    };
    this.__preparedStmtOfDeleteOldItems = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM clipboard_items WHERE timestamp < ? AND isPinned = 0";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteExpiredItems = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM clipboard_items WHERE autoDeleteAt <= ?";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementAccessCount = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE clipboard_items SET accessCount = accessCount + 1, lastAccessedAt = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final ClipboardEntity item, final Continuation<? super Long> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          long _result = __insertionAdapterOfClipboardEntity.insertAndReturnId(item);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object delete(final ClipboardEntity item, final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfClipboardEntity.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object update(final ClipboardEntity item, final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfClipboardEntity.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object deleteOldItems(final Date beforeDate,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOldItems.acquire();
        int _argIndex = 1;
        final Long _tmp = __converters.dateToTimestamp(beforeDate);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
          __preparedStmtOfDeleteOldItems.release(_stmt);
        }
      }
    }, continuation);
  }

  @Override
  public Object deleteExpiredItems(final Date now, final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteExpiredItems.acquire();
        int _argIndex = 1;
        final Long _tmp = __converters.dateToTimestamp(now);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
          __preparedStmtOfDeleteExpiredItems.release(_stmt);
        }
      }
    }, continuation);
  }

  @Override
  public Object incrementAccessCount(final long id, final Date now,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementAccessCount.acquire();
        int _argIndex = 1;
        final Long _tmp = __converters.dateToTimestamp(now);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
          __preparedStmtOfIncrementAccessCount.release(_stmt);
        }
      }
    }, continuation);
  }

  @Override
  public Flow<List<ClipboardEntity>> getAllItems() {
    final String _sql = "SELECT * FROM clipboard_items ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"clipboard_items"}, new Callable<List<ClipboardEntity>>() {
      @Override
      public List<ClipboardEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final List<ClipboardEntity> _result = new ArrayList<ClipboardEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final ClipboardEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_1);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_3 = __converters.fromTimestamp(_tmp_2);
            if(_tmp_3 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_3;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_4);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_5 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_6 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_7 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_8);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _item = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ClipboardEntity>> getItemsByCategory(final ClipboardCategory category) {
    final String _sql = "SELECT * FROM clipboard_items WHERE category = ? ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final String _tmp = __converters.fromCategory(category);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, _tmp);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[]{"clipboard_items"}, new Callable<List<ClipboardEntity>>() {
      @Override
      public List<ClipboardEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final List<ClipboardEntity> _result = new ArrayList<ClipboardEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final ClipboardEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp_1);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_2);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_4 = __converters.fromTimestamp(_tmp_3);
            if(_tmp_4 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_4;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_5);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_6 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_7 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_8;
            _tmp_8 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_8 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_9);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _item = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ClipboardEntity>> getFavorites() {
    final String _sql = "SELECT * FROM clipboard_items WHERE isFavorite = 1 ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"clipboard_items"}, new Callable<List<ClipboardEntity>>() {
      @Override
      public List<ClipboardEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final List<ClipboardEntity> _result = new ArrayList<ClipboardEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final ClipboardEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_1);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_3 = __converters.fromTimestamp(_tmp_2);
            if(_tmp_3 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_3;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_4);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_5 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_6 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_7 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_8);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _item = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ClipboardEntity>> getPinnedItems() {
    final String _sql = "SELECT * FROM clipboard_items WHERE isPinned = 1 ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"clipboard_items"}, new Callable<List<ClipboardEntity>>() {
      @Override
      public List<ClipboardEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final List<ClipboardEntity> _result = new ArrayList<ClipboardEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final ClipboardEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_1);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_3 = __converters.fromTimestamp(_tmp_2);
            if(_tmp_3 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_3;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_4);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_5 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_6 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_7 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_8);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _item = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ClipboardEntity>> searchItems(final String query) {
    final String _sql = "\n"
            + "        SELECT * FROM clipboard_items \n"
            + "        WHERE searchTokens LIKE '%' || ? || '%' \n"
            + "        OR cleanedText LIKE '%' || ? || '%'\n"
            + "        ORDER BY timestamp DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 2;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[]{"clipboard_items"}, new Callable<List<ClipboardEntity>>() {
      @Override
      public List<ClipboardEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final List<ClipboardEntity> _result = new ArrayList<ClipboardEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final ClipboardEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_1);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_3 = __converters.fromTimestamp(_tmp_2);
            if(_tmp_3 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_3;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_4);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_5 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_6 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_7 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_8);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _item = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object findByHash(final String hash,
      final Continuation<? super ClipboardEntity> continuation) {
    final String _sql = "SELECT * FROM clipboard_items WHERE textHash = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (hash == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, hash);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ClipboardEntity>() {
      @Override
      public ClipboardEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final ClipboardEntity _result;
          if(_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_1);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_3 = __converters.fromTimestamp(_tmp_2);
            if(_tmp_3 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_3;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_4);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_5 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_6 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_7 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_8);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _result = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, continuation);
  }

  @Override
  public Object findById(final long id, final Continuation<? super ClipboardEntity> continuation) {
    final String _sql = "SELECT * FROM clipboard_items WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ClipboardEntity>() {
      @Override
      public ClipboardEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final ClipboardEntity _result;
          if(_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_1);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_3 = __converters.fromTimestamp(_tmp_2);
            if(_tmp_3 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_3;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_4);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_5 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_6 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_7 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_8);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _result = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, continuation);
  }

  @Override
  public Flow<List<ClipboardEntity>> getItemsBetweenDates(final Date startDate,
      final Date endDate) {
    final String _sql = "\n"
            + "        SELECT * FROM clipboard_items \n"
            + "        WHERE timestamp BETWEEN ? AND ? \n"
            + "        ORDER BY timestamp DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    final Long _tmp = __converters.dateToTimestamp(startDate);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    _argIndex = 2;
    final Long _tmp_1 = __converters.dateToTimestamp(endDate);
    if (_tmp_1 == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp_1);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[]{"clipboard_items"}, new Callable<List<ClipboardEntity>>() {
      @Override
      public List<ClipboardEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final List<ClipboardEntity> _result = new ArrayList<ClipboardEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final ClipboardEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp_2);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_3);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_5 = __converters.fromTimestamp(_tmp_4);
            if(_tmp_5 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_5;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_6);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_7 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_8;
            _tmp_8 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_8 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_9 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_10;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_10);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _item = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getSensitiveItems(final Continuation<? super List<ClipboardEntity>> continuation) {
    final String _sql = "SELECT * FROM clipboard_items WHERE isSensitive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ClipboardEntity>>() {
      @Override
      public List<ClipboardEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final List<ClipboardEntity> _result = new ArrayList<ClipboardEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final ClipboardEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_1);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_3 = __converters.fromTimestamp(_tmp_2);
            if(_tmp_3 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_3;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_4);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_5 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_6 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_7 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_8);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _item = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, continuation);
  }

  @Override
  public Object getCategoryCounts(final Continuation<? super List<CategoryCount>> continuation) {
    final String _sql = "SELECT category, COUNT(*) as count FROM clipboard_items GROUP BY category";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CategoryCount>>() {
      @Override
      public List<CategoryCount> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCategory = 0;
          final int _cursorIndexOfCount = 1;
          final List<CategoryCount> _result = new ArrayList<CategoryCount>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final CategoryCount _item;
            final ClipboardCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp);
            final int _tmpCount;
            _tmpCount = _cursor.getInt(_cursorIndexOfCount);
            _item = new CategoryCount(_tmpCategory,_tmpCount);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, continuation);
  }

  @Override
  public Flow<ClipboardEntity> getItemById(final long id) {
    final String _sql = "SELECT * FROM clipboard_items WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"clipboard_items"}, new Callable<ClipboardEntity>() {
      @Override
      public ClipboardEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final ClipboardEntity _result;
          if(_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_1);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_3 = __converters.fromTimestamp(_tmp_2);
            if(_tmp_3 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_3;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_4);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_5 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_6 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_7 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_8);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _result = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object searchByText(final String query,
      final Continuation<? super List<ClipboardEntity>> continuation) {
    final String _sql = "\n"
            + "        SELECT * FROM clipboard_items \n"
            + "        WHERE rawText LIKE ? OR cleanedText LIKE ?\n"
            + "        ORDER BY timestamp DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 2;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ClipboardEntity>>() {
      @Override
      public List<ClipboardEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfCleanedText = CursorUtil.getColumnIndexOrThrow(_cursor, "cleanedText");
          final int _cursorIndexOfTextHash = CursorUtil.getColumnIndexOrThrow(_cursor, "textHash");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCategoryConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryConfidence");
          final int _cursorIndexOfSubCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "subCategory");
          final int _cursorIndexOfExtractedData = CursorUtil.getColumnIndexOrThrow(_cursor, "extractedData");
          final int _cursorIndexOfEnrichedData = CursorUtil.getColumnIndexOrThrow(_cursor, "enrichedData");
          final int _cursorIndexOfEmbedding = CursorUtil.getColumnIndexOrThrow(_cursor, "embedding");
          final int _cursorIndexOfSourceApp = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceApp");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLastAccessedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAccessedAt");
          final int _cursorIndexOfAccessCount = CursorUtil.getColumnIndexOrThrow(_cursor, "accessCount");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "isPinned");
          final int _cursorIndexOfUserNote = CursorUtil.getColumnIndexOrThrow(_cursor, "userNote");
          final int _cursorIndexOfIsSensitive = CursorUtil.getColumnIndexOrThrow(_cursor, "isSensitive");
          final int _cursorIndexOfAutoDeleteAt = CursorUtil.getColumnIndexOrThrow(_cursor, "autoDeleteAt");
          final int _cursorIndexOfSearchTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "searchTokens");
          final List<ClipboardEntity> _result = new ArrayList<ClipboardEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final ClipboardEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpRawText;
            if (_cursor.isNull(_cursorIndexOfRawText)) {
              _tmpRawText = null;
            } else {
              _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            }
            final String _tmpCleanedText;
            if (_cursor.isNull(_cursorIndexOfCleanedText)) {
              _tmpCleanedText = null;
            } else {
              _tmpCleanedText = _cursor.getString(_cursorIndexOfCleanedText);
            }
            final String _tmpTextHash;
            if (_cursor.isNull(_cursorIndexOfTextHash)) {
              _tmpTextHash = null;
            } else {
              _tmpTextHash = _cursor.getString(_cursorIndexOfTextHash);
            }
            final ClipboardCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            _tmpCategory = __converters.toCategory(_tmp);
            final float _tmpCategoryConfidence;
            _tmpCategoryConfidence = _cursor.getFloat(_cursorIndexOfCategoryConfidence);
            final String _tmpSubCategory;
            if (_cursor.isNull(_cursorIndexOfSubCategory)) {
              _tmpSubCategory = null;
            } else {
              _tmpSubCategory = _cursor.getString(_cursorIndexOfSubCategory);
            }
            final String _tmpExtractedData;
            if (_cursor.isNull(_cursorIndexOfExtractedData)) {
              _tmpExtractedData = null;
            } else {
              _tmpExtractedData = _cursor.getString(_cursorIndexOfExtractedData);
            }
            final String _tmpEnrichedData;
            if (_cursor.isNull(_cursorIndexOfEnrichedData)) {
              _tmpEnrichedData = null;
            } else {
              _tmpEnrichedData = _cursor.getString(_cursorIndexOfEnrichedData);
            }
            final float[] _tmpEmbedding;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfEmbedding)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfEmbedding);
            }
            _tmpEmbedding = __converters.toFloatArray(_tmp_1);
            final String _tmpSourceApp;
            if (_cursor.isNull(_cursorIndexOfSourceApp)) {
              _tmpSourceApp = null;
            } else {
              _tmpSourceApp = _cursor.getString(_cursorIndexOfSourceApp);
            }
            final Date _tmpTimestamp;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimestamp)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfTimestamp);
            }
            final Date _tmp_3 = __converters.fromTimestamp(_tmp_2);
            if(_tmp_3 == null) {
              throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
              _tmpTimestamp = _tmp_3;
            }
            final Date _tmpLastAccessedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastAccessedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastAccessedAt);
            }
            _tmpLastAccessedAt = __converters.fromTimestamp(_tmp_4);
            final int _tmpAccessCount;
            _tmpAccessCount = _cursor.getInt(_cursorIndexOfAccessCount);
            final boolean _tmpIsFavorite;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_5 != 0;
            final boolean _tmpIsPinned;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_6 != 0;
            final String _tmpUserNote;
            if (_cursor.isNull(_cursorIndexOfUserNote)) {
              _tmpUserNote = null;
            } else {
              _tmpUserNote = _cursor.getString(_cursorIndexOfUserNote);
            }
            final boolean _tmpIsSensitive;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSensitive);
            _tmpIsSensitive = _tmp_7 != 0;
            final Date _tmpAutoDeleteAt;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfAutoDeleteAt)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfAutoDeleteAt);
            }
            _tmpAutoDeleteAt = __converters.fromTimestamp(_tmp_8);
            final String _tmpSearchTokens;
            if (_cursor.isNull(_cursorIndexOfSearchTokens)) {
              _tmpSearchTokens = null;
            } else {
              _tmpSearchTokens = _cursor.getString(_cursorIndexOfSearchTokens);
            }
            _item = new ClipboardEntity(_tmpId,_tmpRawText,_tmpCleanedText,_tmpTextHash,_tmpCategory,_tmpCategoryConfidence,_tmpSubCategory,_tmpExtractedData,_tmpEnrichedData,_tmpEmbedding,_tmpSourceApp,_tmpTimestamp,_tmpLastAccessedAt,_tmpAccessCount,_tmpIsFavorite,_tmpIsPinned,_tmpUserNote,_tmpIsSensitive,_tmpAutoDeleteAt,_tmpSearchTokens);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, continuation);
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

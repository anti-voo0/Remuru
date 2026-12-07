package androidx.media3.datasource.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.n1;
import androidx.camera.camera2.internal.q2;
import androidx.media3.database.DatabaseIOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CacheFileMetadataIndex.java */
/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f49947d = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f49951h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f49952i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f49953j = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.database.a f49957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f49958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f49946c = "ExoPlayerCacheFileMetadata";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f49948e = "name";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f49949f = "length";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f49950g = "last_touch_timestamp";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f49954k = "name = ?";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f49956m = "(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f49955l = {"name", "length", "last_touch_timestamp"};

    public d(androidx.media3.database.a aVar) {
        this.f49957a = aVar;
    }

    @n1
    public static void a(androidx.media3.database.a aVar, long j10) throws DatabaseIOException {
        String hexString = Long.toHexString(j10);
        try {
            String strE = e(hexString);
            SQLiteDatabase writableDatabase = aVar.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                androidx.media3.database.f.c(writableDatabase, 2, hexString);
                b(writableDatabase, strE);
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    private static void b(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    private Cursor d() {
        this.f49958b.getClass();
        return this.f49957a.getReadableDatabase().query(this.f49958b, f49955l, null, null, null, null, null);
    }

    private static String e(String str) {
        return q2.a("ExoPlayerCacheFileMetadata", str);
    }

    @n1
    public Map<String, c> c() throws DatabaseIOException {
        try {
            Cursor cursorD = d();
            try {
                HashMap map = new HashMap(cursorD.getCount());
                while (cursorD.moveToNext()) {
                    String string = cursorD.getString(0);
                    string.getClass();
                    map.put(string, new c(cursorD.getLong(1), cursorD.getLong(2)));
                }
                cursorD.close();
                return map;
            } finally {
            }
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    @n1
    public void f(long j10) throws DatabaseIOException {
        try {
            String hexString = Long.toHexString(j10);
            this.f49958b = e(hexString);
            if (androidx.media3.database.f.b(this.f49957a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f49957a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    androidx.media3.database.f.d(writableDatabase, 2, hexString, 1);
                    b(writableDatabase, this.f49958b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f49958b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    @n1
    public void g(String str) throws DatabaseIOException {
        this.f49958b.getClass();
        try {
            this.f49957a.getWritableDatabase().delete(this.f49958b, "name = ?", new String[]{str});
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    @n1
    public void h(Set<String> set) throws DatabaseIOException {
        this.f49958b.getClass();
        try {
            SQLiteDatabase writableDatabase = this.f49957a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f49958b, "name = ?", new String[]{it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    @n1
    public void i(String str, long j10, long j11) throws DatabaseIOException {
        this.f49958b.getClass();
        try {
            SQLiteDatabase writableDatabase = this.f49957a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j10));
            contentValues.put("last_touch_timestamp", Long.valueOf(j11));
            writableDatabase.replaceOrThrow(this.f49958b, null, contentValues);
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }
}
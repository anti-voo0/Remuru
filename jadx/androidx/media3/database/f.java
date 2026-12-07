package androidx.media3.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.e1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;

/* JADX INFO: compiled from: VersionTable.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f49764a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f49765b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f49766c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f49767d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f49768e = 1000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f49769f = "ExoPlayerVersions";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f49770g = "feature";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f49771h = "instance_uid";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f49772i = "version";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f49773j = "feature = ? AND instance_uid = ?";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f49774k = "PRIMARY KEY (feature, instance_uid)";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f49775l = "CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))";

    static {
        e1.a("media3.database");
    }

    private f() {
    }

    private static String[] a(int i10, String str) {
        return new String[]{Integer.toString(i10), str};
    }

    public static int b(SQLiteDatabase sQLiteDatabase, int i10, String str) throws DatabaseIOException {
        try {
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
        if (!r1.G2(sQLiteDatabase, "ExoPlayerVersions")) {
            return -1;
        }
        Cursor cursorQuery = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", a(i10, str), null, null, null);
        try {
            if (cursorQuery.getCount() == 0) {
                cursorQuery.close();
                return -1;
            }
            cursorQuery.moveToNext();
            int i11 = cursorQuery.getInt(0);
            cursorQuery.close();
            return i11;
        } finally {
        }
        throw new DatabaseIOException((Throwable) e10);
    }

    public static void c(SQLiteDatabase sQLiteDatabase, int i10, String str) throws DatabaseIOException {
        try {
            if (r1.G2(sQLiteDatabase, "ExoPlayerVersions")) {
                sQLiteDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", a(i10, str));
            }
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    public static void d(SQLiteDatabase sQLiteDatabase, int i10, String str, int i11) throws DatabaseIOException {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i10));
            contentValues.put("instance_uid", str);
            contentValues.put("version", Integer.valueOf(i11));
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }
}
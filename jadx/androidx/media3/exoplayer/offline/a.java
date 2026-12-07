package androidx.media3.exoplayer.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.q2;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.exoplayer.offline.DownloadRequest;
import com.google.common.base.j0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DefaultDownloadIndex.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements d0 {
    private static final int A = 4;
    private static final int B = 5;
    private static final int C = 6;
    private static final int D = 7;
    private static final int E = 8;
    private static final int F = 9;
    private static final int G = 10;
    private static final int H = 11;
    private static final int I = 12;
    private static final int J = 13;
    private static final int K = 14;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m1
    static final int f52524g = 3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f52540w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f52541x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f52542y = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f52543z = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f52544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f52545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.database.a f52546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f52547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("initializationLock")
    private boolean f52548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f52523f = "ExoPlayerDownloads";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f52525h = "id";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f52526i = "mime_type";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f52527j = "uri";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f52528k = "stream_keys";
    private static final String L = "id = ?";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f52529l = "custom_cache_key";
    private static final String M = "state = 2";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f52530m = "data";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f52531n = "state";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f52532o = "start_time_ms";
    private static final String P = "(id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f52533p = "update_time_ms";
    private static final String Q = "1";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f52534q = "content_length";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f52535r = "stop_reason";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f52536s = "failure_reason";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f52537t = "percent_downloaded";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f52538u = "bytes_downloaded";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f52539v = "key_set_id";
    private static final String N = p(3, 4);
    private static final String[] O = {"id", "mime_type", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultDownloadIndex.java */
    static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Cursor f52549a;

        @Override // androidx.media3.exoplayer.offline.d, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f52549a.close();
        }

        @Override // androidx.media3.exoplayer.offline.d
        public int getCount() {
            return this.f52549a.getCount();
        }

        @Override // androidx.media3.exoplayer.offline.d
        public int getPosition() {
            return this.f52549a.getPosition();
        }

        @Override // androidx.media3.exoplayer.offline.d
        public boolean isClosed() {
            return this.f52549a.isClosed();
        }

        @Override // androidx.media3.exoplayer.offline.d
        public c k1() {
            return a.n(this.f52549a);
        }

        @Override // androidx.media3.exoplayer.offline.d
        public boolean moveToPosition(int i10) {
            return this.f52549a.moveToPosition(i10);
        }

        private b(Cursor cursor) {
            this.f52549a = cursor;
        }
    }

    public a(androidx.media3.database.a aVar) {
        this(aVar, "");
    }

    private static List<StreamKey> j(@q0 String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : r1.z2(str, ",")) {
                String[] strArrSplit = str2.split("\\.", -1);
                j0.g0(strArrSplit.length == 3);
                arrayList.add(new StreamKey(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2])));
            }
        }
        return arrayList;
    }

    @m1
    static String k(List<StreamKey> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            StreamKey streamKey = list.get(i10);
            sb2.append(streamKey.f47564a);
            sb2.append(org.apache.commons.io.j.f116242a);
            sb2.append(streamKey.f47565b);
            sb2.append(org.apache.commons.io.j.f116242a);
            sb2.append(streamKey.f47566c);
            sb2.append(StringUtil.COMMA);
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    private void l() throws DatabaseIOException {
        synchronized (this.f52547d) {
            if (this.f52548e) {
                return;
            }
            try {
                int iB = androidx.media3.database.f.b(this.f52546c.getReadableDatabase(), 0, this.f52544a);
                if (iB != 3) {
                    SQLiteDatabase writableDatabase = this.f52546c.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        androidx.media3.database.f.d(writableDatabase, 0, this.f52544a, 3);
                        List<c> listR = iB == 2 ? r(writableDatabase) : new ArrayList<>();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.f52545b);
                        writableDatabase.execSQL("CREATE TABLE " + this.f52545b + " (id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                        Iterator<c> it = listR.iterator();
                        while (it.hasNext()) {
                            s(it.next(), writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                this.f52548e = true;
            } catch (SQLException e10) {
                throw new DatabaseIOException((Throwable) e10);
            }
        }
    }

    private Cursor m(String str, @q0 String[] strArr) throws DatabaseIOException {
        try {
            return this.f52546c.getReadableDatabase().query(this.f52545b, O, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static c n(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        String string = cursor.getString(0);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        DownloadRequest.b bVar = new DownloadRequest.b(string, Uri.parse(string2));
        bVar.f(cursor.getString(1));
        bVar.g(j(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        bVar.e(blob);
        bVar.c(cursor.getString(4));
        bVar.d(cursor.getBlob(5));
        DownloadRequest downloadRequestA = bVar.a();
        r rVar = new r();
        rVar.f52675a = cursor.getLong(13);
        rVar.f52676b = cursor.getFloat(12);
        int i10 = cursor.getInt(6);
        return new c(downloadRequestA, i10, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i10 == 4 ? cursor.getInt(11) : 0, rVar);
    }

    private static c o(Cursor cursor) {
        String string = cursor.getString(0);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        DownloadRequest.b bVar = new DownloadRequest.b(string, Uri.parse(string2));
        bVar.f(q(cursor.getString(1)));
        bVar.g(j(cursor.getString(3)));
        bVar.c(cursor.getString(4));
        bVar.d(cursor.getBlob(5));
        DownloadRequest downloadRequestA = bVar.a();
        r rVar = new r();
        rVar.f52675a = cursor.getLong(13);
        rVar.f52676b = cursor.getFloat(12);
        int i10 = cursor.getInt(6);
        return new c(downloadRequestA, i10, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i10 == 4 ? cursor.getInt(11) : 0, rVar);
    }

    private static String p(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb2 = new StringBuilder("state IN (");
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (i10 > 0) {
                sb2.append(StringUtil.COMMA);
            }
            sb2.append(iArr[i10]);
        }
        sb2.append(')');
        return sb2.toString();
    }

    private static String q(@q0 String str) {
        return "dash".equals(str) ? "application/dash+xml" : "hls".equals(str) ? "application/x-mpegURL" : "ss".equals(str) ? "application/vnd.ms-sstr+xml" : "video/x-unknown";
    }

    private List<c> r(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!r1.G2(sQLiteDatabase, this.f52545b)) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabase.query(this.f52545b, new String[]{"id", "title", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(o(cursorQuery));
            } finally {
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    private void s(c cVar, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = cVar.f52602a.f52466e;
        if (bArr == null) {
            bArr = r1.f48988f;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", cVar.f52602a.f52462a);
        contentValues.put("mime_type", cVar.f52602a.f52464c);
        contentValues.put("uri", cVar.f52602a.f52463b.toString());
        contentValues.put("stream_keys", k(cVar.f52602a.f52465d));
        contentValues.put("custom_cache_key", cVar.f52602a.f52467f);
        contentValues.put("data", cVar.f52602a.f52468g);
        contentValues.put("state", Integer.valueOf(cVar.f52603b));
        contentValues.put("start_time_ms", Long.valueOf(cVar.f52604c));
        contentValues.put("update_time_ms", Long.valueOf(cVar.f52605d));
        contentValues.put("content_length", Long.valueOf(cVar.f52606e));
        contentValues.put("stop_reason", Integer.valueOf(cVar.f52607f));
        contentValues.put("failure_reason", Integer.valueOf(cVar.f52608g));
        contentValues.put("percent_downloaded", Float.valueOf(cVar.f52609h.f52676b));
        contentValues.put("bytes_downloaded", Long.valueOf(cVar.f52609h.f52675a));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow(this.f52545b, null, contentValues);
    }

    @Override // androidx.media3.exoplayer.offline.d0
    public void a(String str, int i10) throws DatabaseIOException {
        l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i10));
            this.f52546c.getWritableDatabase().update(this.f52545b, contentValues, N + " AND id = ?", new String[]{str});
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    @Override // androidx.media3.exoplayer.offline.d0
    public void b(c cVar) throws DatabaseIOException {
        l();
        try {
            s(cVar, this.f52546c.getWritableDatabase());
        } catch (SQLiteException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    @Override // androidx.media3.exoplayer.offline.d0
    public void c(String str) throws DatabaseIOException {
        l();
        try {
            this.f52546c.getWritableDatabase().delete(this.f52545b, "id = ?", new String[]{str});
        } catch (SQLiteException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    @Override // androidx.media3.exoplayer.offline.k
    public d d(int... iArr) throws DatabaseIOException {
        l();
        return new b(m(p(iArr), null));
    }

    @Override // androidx.media3.exoplayer.offline.k
    @q0
    public c e(String str) throws DatabaseIOException {
        l();
        try {
            Cursor cursorM = m("id = ?", new String[]{str});
            try {
                if (cursorM.getCount() == 0) {
                    cursorM.close();
                    return null;
                }
                cursorM.moveToNext();
                c cVarN = n(cursorM);
                cursorM.close();
                return cVarN;
            } finally {
            }
        } catch (SQLiteException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
        throw new DatabaseIOException((Throwable) e10);
    }

    @Override // androidx.media3.exoplayer.offline.d0
    public void f(int i10) throws DatabaseIOException {
        l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i10));
            this.f52546c.getWritableDatabase().update(this.f52545b, contentValues, N, null);
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    @Override // androidx.media3.exoplayer.offline.d0
    public void g() throws DatabaseIOException {
        l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.f52546c.getWritableDatabase().update(this.f52545b, contentValues, null, null);
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    @Override // androidx.media3.exoplayer.offline.d0
    public void h() throws DatabaseIOException {
        l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.f52546c.getWritableDatabase().update(this.f52545b, contentValues, "state = 2", null);
        } catch (SQLException e10) {
            throw new DatabaseIOException((Throwable) e10);
        }
    }

    public a(androidx.media3.database.a aVar, String str) {
        this.f52544a = str;
        this.f52546c = aVar;
        this.f52545b = q2.a("ExoPlayerDownloads", str);
        this.f52547d = new Object();
    }
}
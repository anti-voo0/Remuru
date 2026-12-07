package androidx.media3.datasource.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.m1;
import androidx.annotation.n1;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.q2;
import androidx.media3.common.util.r1;
import androidx.media3.database.DatabaseIOException;
import com.google.common.base.j0;
import com.google.common.collect.mb;
import com.google.common.collect.y6;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: CachedContentIndex.java */
/* JADX INFO: loaded from: classes3.dex */
class k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f49985g = "cached_content_index.exi";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f49986h = 10485760;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, i> f49987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<String> f49988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f49989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseBooleanArray f49990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f49991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private c f49992f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CachedContentIndex.java */
    static final class a implements c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f49994f = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f49998j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f49999k = 1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f50000l = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.media3.database.a f50004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<i> f50005b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f50006c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f50007d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f49993e = "ExoPlayerCacheIndex";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f49995g = "id";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f49996h = "key";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f49997i = "metadata";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f50001m = "id = ?";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f50003o = "(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String[] f50002n = {"id", "key", "metadata"};

        public a(androidx.media3.database.a aVar) {
            this.f50004a = aVar;
        }

        private void i(SQLiteDatabase sQLiteDatabase, i iVar) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            k.t(iVar.d(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(iVar.f49978a));
            contentValues.put("key", iVar.f49979b);
            contentValues.put("metadata", byteArray);
            String str = this.f50007d;
            str.getClass();
            sQLiteDatabase.replaceOrThrow(str, null, contentValues);
        }

        public static void j(androidx.media3.database.a aVar, long j10) throws DatabaseIOException {
            k(aVar, Long.toHexString(j10));
        }

        private static void k(androidx.media3.database.a aVar, String str) throws DatabaseIOException {
            try {
                String strO = o(str);
                SQLiteDatabase writableDatabase = aVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    androidx.media3.database.f.c(writableDatabase, 1, str);
                    m(writableDatabase, strO);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e10) {
                throw new DatabaseIOException((Throwable) e10);
            }
        }

        private void l(SQLiteDatabase sQLiteDatabase, int i10) {
            String str = this.f50007d;
            str.getClass();
            sQLiteDatabase.delete(str, "id = ?", new String[]{Integer.toString(i10)});
        }

        private static void m(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        private Cursor n() {
            SQLiteDatabase readableDatabase = this.f50004a.getReadableDatabase();
            String str = this.f50007d;
            str.getClass();
            return readableDatabase.query(str, f50002n, null, null, null, null, null);
        }

        private static String o(String str) {
            return q2.a("ExoPlayerCacheIndex", str);
        }

        private void p(SQLiteDatabase sQLiteDatabase) throws DatabaseIOException {
            String str = this.f50006c;
            str.getClass();
            androidx.media3.database.f.d(sQLiteDatabase, 1, str, 1);
            String str2 = this.f50007d;
            str2.getClass();
            m(sQLiteDatabase, str2);
            j.a(new StringBuilder("CREATE TABLE "), this.f50007d, " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)", sQLiteDatabase);
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void a() throws DatabaseIOException {
            androidx.media3.database.a aVar = this.f50004a;
            String str = this.f50006c;
            str.getClass();
            k(aVar, str);
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void b(long j10) {
            String hexString = Long.toHexString(j10);
            this.f50006c = hexString;
            this.f50007d = o(hexString);
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void c(HashMap<String, i> map) throws IOException {
            try {
                SQLiteDatabase writableDatabase = this.f50004a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    p(writableDatabase);
                    Iterator<i> it = map.values().iterator();
                    while (it.hasNext()) {
                        i(writableDatabase, it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f50005b.clear();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            } catch (SQLException e10) {
                throw new DatabaseIOException((Throwable) e10);
            }
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void d(i iVar) {
            this.f50005b.put(iVar.f49978a, iVar);
        }

        @Override // androidx.media3.datasource.cache.k.c
        public boolean e() throws DatabaseIOException {
            try {
                SQLiteDatabase readableDatabase = this.f50004a.getReadableDatabase();
                String str = this.f50006c;
                str.getClass();
                return androidx.media3.database.f.b(readableDatabase, 1, str) != -1;
            } catch (SQLException e10) {
                throw new DatabaseIOException((Throwable) e10);
            }
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void f(HashMap<String, i> map) throws IOException {
            if (this.f50005b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f50004a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i10 = 0; i10 < this.f50005b.size(); i10++) {
                    try {
                        i iVarValueAt = this.f50005b.valueAt(i10);
                        if (iVarValueAt == null) {
                            l(writableDatabase, this.f50005b.keyAt(i10));
                        } else {
                            i(writableDatabase, iVarValueAt);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f50005b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e10) {
                throw new DatabaseIOException((Throwable) e10);
            }
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void g(i iVar, boolean z10) {
            if (z10) {
                this.f50005b.delete(iVar.f49978a);
            } else {
                this.f50005b.put(iVar.f49978a, null);
            }
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void h(HashMap<String, i> map, SparseArray<String> sparseArray) throws IOException {
            j0.g0(this.f50005b.size() == 0);
            try {
                SQLiteDatabase readableDatabase = this.f50004a.getReadableDatabase();
                String str = this.f50006c;
                str.getClass();
                if (androidx.media3.database.f.b(readableDatabase, 1, str) != 1) {
                    SQLiteDatabase writableDatabase = this.f50004a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        p(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorN = n();
                while (cursorN.moveToNext()) {
                    try {
                        int i10 = cursorN.getInt(0);
                        String string = cursorN.getString(1);
                        string.getClass();
                        map.put(string, new i(i10, string, k.q(new DataInputStream(new ByteArrayInputStream(cursorN.getBlob(2))))));
                        sparseArray.put(i10, string);
                    } finally {
                    }
                }
                cursorN.close();
            } catch (SQLiteException e10) {
                map.clear();
                sparseArray.clear();
                throw new DatabaseIOException((Throwable) e10);
            }
        }
    }

    /* JADX INFO: compiled from: CachedContentIndex.java */
    private static class b implements c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f50008h = 2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f50009i = 2;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f50010j = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f50011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private final Cipher f50012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private final SecretKeySpec f50013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private final SecureRandom f50014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final androidx.media3.common.util.b f50015e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f50016f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        private r f50017g;

        public b(File file, @q0 byte[] bArr, boolean z10) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            j0.g0((bArr == null && z10) ? false : true);
            if (bArr != null) {
                j0.d(bArr.length == 16);
                try {
                    cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e10) {
                    throw new IllegalStateException(e10);
                }
            } else {
                j0.d(!z10);
                cipher = null;
                secretKeySpec = null;
            }
            this.f50011a = z10;
            this.f50012b = cipher;
            this.f50013c = secretKeySpec;
            this.f50014d = z10 ? new SecureRandom() : null;
            this.f50015e = new androidx.media3.common.util.b(file);
        }

        private int i(i iVar, int i10) {
            int iHashCode = iVar.f49979b.hashCode() + (iVar.f49978a * 31);
            if (i10 < 2) {
                long jE = l.e(iVar.d());
                return (iHashCode * 31) + ((int) (jE ^ (jE >>> 32)));
            }
            return iVar.d().hashCode() + (iHashCode * 31);
        }

        private i j(int i10, DataInputStream dataInputStream) throws IOException {
            n nVarQ;
            int i11 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i10 < 2) {
                long j10 = dataInputStream.readLong();
                m mVar = new m();
                mVar.e("exo_len", j10);
                nVarQ = n.f50023f.h(mVar);
            } else {
                nVarQ = k.q(dataInputStream);
            }
            return new i(i11, utf, nVarQ);
        }

        private boolean k(HashMap<String, i> map, SparseArray<String> sparseArray) throws Throwable {
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            if (!this.f50015e.c()) {
                return true;
            }
            DataInputStream dataInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(this.f50015e.d());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int i10 = dataInputStream.readInt();
                if (i10 >= 0 && i10 <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f50012b == null) {
                            r1.t(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                        try {
                            Cipher cipher = this.f50012b;
                            SecretKeySpec secretKeySpec = this.f50013c;
                            r1.o(secretKeySpec);
                            cipher.init(2, secretKeySpec, ivParameterSpec);
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f50012b));
                        } catch (InvalidAlgorithmParameterException e10) {
                            e = e10;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e11) {
                            e = e11;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f50011a) {
                        this.f50016f = true;
                    }
                    int i11 = dataInputStream.readInt();
                    int i12 = 0;
                    for (int i13 = 0; i13 < i11; i13++) {
                        i iVarJ = j(i10, dataInputStream);
                        map.put(iVarJ.f49979b, iVarJ);
                        sparseArray.put(iVarJ.f49978a, iVarJ.f49979b);
                        i12 += i(iVarJ, i10);
                    }
                    int i14 = dataInputStream.readInt();
                    boolean z10 = dataInputStream.read() == -1;
                    if (i14 == i12 && z10) {
                        r1.t(dataInputStream);
                        return true;
                    }
                    r1.t(dataInputStream);
                    return false;
                }
                r1.t(dataInputStream);
                return false;
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    r1.t(dataInputStream2);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    r1.t(dataInputStream2);
                }
                throw th;
            }
        }

        private void l(i iVar, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(iVar.f49978a);
            dataOutputStream.writeUTF(iVar.f49979b);
            k.t(iVar.d(), dataOutputStream);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void m(HashMap<String, i> map) throws Throwable {
            r rVar;
            DataOutputStream dataOutputStream;
            DataOutputStream dataOutputStream2 = null;
            try {
                OutputStream outputStreamF = this.f50015e.f();
                r rVar2 = this.f50017g;
                if (rVar2 == null) {
                    this.f50017g = new r(outputStreamF);
                } else {
                    rVar2.a(outputStreamF);
                }
                rVar = this.f50017g;
                dataOutputStream = new DataOutputStream(rVar);
            } catch (Throwable th) {
                th = th;
            }
            try {
                dataOutputStream.writeInt(2);
                int i10 = 0;
                dataOutputStream.writeInt(this.f50011a ? 1 : 0);
                if (this.f50011a) {
                    byte[] bArr = new byte[16];
                    SecureRandom secureRandom = this.f50014d;
                    r1.o(secureRandom);
                    secureRandom.nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        this.f50012b.init(1, this.f50013c, new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(rVar, this.f50012b));
                    } catch (InvalidAlgorithmParameterException e10) {
                        e = e10;
                        throw new IllegalStateException(e);
                    } catch (InvalidKeyException e11) {
                        e = e11;
                        throw new IllegalStateException(e);
                    }
                }
                dataOutputStream.writeInt(map.size());
                for (i iVar : map.values()) {
                    l(iVar, dataOutputStream);
                    i10 += i(iVar, 2);
                }
                dataOutputStream.writeInt(i10);
                this.f50015e.b(dataOutputStream);
                r1.t(null);
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream2 = dataOutputStream;
                r1.t(dataOutputStream2);
                throw th;
            }
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void a() {
            this.f50015e.a();
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void b(long j10) {
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void c(HashMap<String, i> map) throws Throwable {
            m(map);
            this.f50016f = false;
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void d(i iVar) {
            this.f50016f = true;
        }

        @Override // androidx.media3.datasource.cache.k.c
        public boolean e() {
            return this.f50015e.c();
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void f(HashMap<String, i> map) throws Throwable {
            if (this.f50016f) {
                c(map);
            }
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void g(i iVar, boolean z10) {
            this.f50016f = true;
        }

        @Override // androidx.media3.datasource.cache.k.c
        public void h(HashMap<String, i> map, SparseArray<String> sparseArray) {
            j0.g0(!this.f50016f);
            if (k(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f50015e.a();
        }
    }

    /* JADX INFO: compiled from: CachedContentIndex.java */
    private interface c {
        void a() throws IOException;

        void b(long j10);

        void c(HashMap<String, i> map) throws IOException;

        void d(i iVar);

        boolean e() throws IOException;

        void f(HashMap<String, i> map) throws IOException;

        void g(i iVar, boolean z10);

        void h(HashMap<String, i> map, SparseArray<String> sparseArray) throws IOException;
    }

    public k(androidx.media3.database.a aVar) {
        this(aVar, null, null, false, false);
    }

    private i c(String str) {
        int iL = l(this.f49988b);
        i iVar = new i(iL, str);
        this.f49987a.put(str, iVar);
        this.f49988b.put(iL, str);
        this.f49990d.put(iL, true);
        this.f49991e.d(iVar);
        return iVar;
    }

    @n1
    public static void f(androidx.media3.database.a aVar, long j10) throws DatabaseIOException {
        a.j(aVar, j10);
    }

    @m1
    static int l(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int i10 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i10 < size && i10 == sparseArray.keyAt(i10)) {
            i10++;
        }
        return i10;
    }

    public static boolean o(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n q(DataInputStream dataInputStream) throws IOException {
        int i10 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            String utf = dataInputStream.readUTF();
            int i12 = dataInputStream.readInt();
            if (i12 < 0) {
                throw new IOException(android.support.v4.media.a.a("Invalid value size: ", i12));
            }
            int iMin = Math.min(i12, f49986h);
            byte[] bArrCopyOf = r1.f48988f;
            int i13 = 0;
            while (i13 != i12) {
                int i14 = i13 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i14);
                dataInputStream.readFully(bArrCopyOf, i13, iMin);
                iMin = Math.min(i12 - i14, f49986h);
                i13 = i14;
            }
            map.put(utf, bArrCopyOf);
        }
        return new n(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(n nVar, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setI = nVar.i();
        dataOutputStream.writeInt(setI.size());
        for (Map.Entry<String, byte[]> entry : setI) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    public void d(String str, m mVar) {
        i iVarM = m(str);
        if (iVarM.b(mVar)) {
            this.f49991e.d(iVarM);
        }
    }

    public int e(String str) {
        return m(str).f49978a;
    }

    @q0
    public i g(String str) {
        return this.f49987a.get(str);
    }

    public Collection<i> h() {
        return Collections.unmodifiableCollection(this.f49987a.values());
    }

    public l i(String str) {
        i iVarG = g(str);
        return iVarG != null ? iVarG.d() : n.f50023f;
    }

    @q0
    public String j(int i10) {
        return this.f49988b.get(i10);
    }

    public Set<String> k() {
        return this.f49987a.keySet();
    }

    public i m(String str) {
        i iVar = this.f49987a.get(str);
        return iVar == null ? c(str) : iVar;
    }

    @n1
    public void n(long j10) throws IOException {
        c cVar;
        this.f49991e.b(j10);
        c cVar2 = this.f49992f;
        if (cVar2 != null) {
            cVar2.b(j10);
        }
        if (this.f49991e.e() || (cVar = this.f49992f) == null || !cVar.e()) {
            this.f49991e.h(this.f49987a, this.f49988b);
        } else {
            this.f49992f.h(this.f49987a, this.f49988b);
            this.f49991e.c(this.f49987a);
        }
        c cVar3 = this.f49992f;
        if (cVar3 != null) {
            cVar3.a();
            this.f49992f = null;
        }
    }

    public void p(String str) {
        i iVar = this.f49987a.get(str);
        if (iVar != null && iVar.g() && iVar.i()) {
            this.f49987a.remove(str);
            int i10 = iVar.f49978a;
            boolean z10 = this.f49990d.get(i10);
            this.f49991e.g(iVar, z10);
            if (z10) {
                this.f49988b.remove(i10);
                this.f49990d.delete(i10);
            } else {
                this.f49988b.put(i10, null);
                this.f49989c.put(i10, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r() {
        mb it = y6.B(this.f49987a.keySet()).iterator();
        while (it.hasNext()) {
            p((String) it.next());
        }
    }

    @n1
    public void s() throws IOException {
        this.f49991e.f(this.f49987a);
        int size = this.f49989c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f49988b.remove(this.f49989c.keyAt(i10));
        }
        this.f49989c.clear();
        this.f49990d.clear();
    }

    public k(@q0 androidx.media3.database.a aVar, @q0 File file, @q0 byte[] bArr, boolean z10, boolean z11) {
        j0.g0((aVar == null && file == null) ? false : true);
        this.f49987a = new HashMap<>();
        this.f49988b = new SparseArray<>();
        this.f49989c = new SparseBooleanArray();
        this.f49990d = new SparseBooleanArray();
        a aVar2 = aVar != null ? new a(aVar) : null;
        b bVar = file != null ? new b(new File(file, "cached_content_index.exi"), bArr, z10) : null;
        if (aVar2 != null && (bVar == null || !z11)) {
            this.f49991e = aVar2;
            this.f49992f = bVar;
        } else {
            r1.o(bVar);
            this.f49991e = bVar;
            this.f49992f = aVar2;
        }
    }
}
package com.squareup.okhttp.internal;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okio.a1;
import okio.c1;
import okio.f1;
import okio.l;
import okio.m;
import okio.m0;
import okio.n;
import okio.v0;
import okio.w0;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements Closeable, AutoCloseable {
    static final /* synthetic */ boolean E = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final long f94736x = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.squareup.okhttp.internal.io.a f94739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f94740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f94741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f94742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f94743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f94744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f94745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f94746h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private m f94748j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f94750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f94751m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f94752n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f94753o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Executor f94755q;
    private static final String A = "DIRTY";
    private static final String B = "REMOVE";
    private static final String C = "READ";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f94731s = "journal";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f94732t = "journal.tmp";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final String f94733u = "journal.bkp";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f94734v = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final String f94735w = "1";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f94738z = "CLEAN";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final Pattern f94737y = Pattern.compile("[a-z0-9_-]{1,120}");
    private static final a1 D = new d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f94747i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LinkedHashMap<String, f> f94749k = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f94754p = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Runnable f94756r = new a();

    /* JADX INFO: compiled from: DiskLruCache.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (b.this) {
                if ((!b.this.f94752n) || b.this.f94753o) {
                    return;
                }
                try {
                    b.this.d0();
                    if (b.this.P()) {
                        b.this.W();
                        b.this.f94750l = 0;
                    }
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.squareup.okhttp.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.java */
    class C1034b extends com.squareup.okhttp.internal.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ boolean f94758d = false;

        C1034b(a1 a1Var) {
            super(a1Var);
        }

        @Override // com.squareup.okhttp.internal.c
        protected void c(IOException iOException) {
            b.this.f94751m = true;
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    class c implements Iterator<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<f> f94760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f94761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g f94762c;

        c() {
            this.f94760a = new ArrayList(b.this.f94749k.values()).iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            g gVar = this.f94761b;
            this.f94762c = gVar;
            this.f94761b = null;
            return gVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f94761b != null) {
                return true;
            }
            synchronized (b.this) {
                try {
                    if (b.this.f94753o) {
                        return false;
                    }
                    while (this.f94760a.hasNext()) {
                        g gVarN = this.f94760a.next().n();
                        if (gVarN != null) {
                            this.f94761b = gVarN;
                            return true;
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            g gVar = this.f94762c;
            if (gVar == null) {
                throw new IllegalStateException("remove() before next()");
            }
            try {
                b.this.Z(gVar.f94778a);
            } catch (IOException unused) {
            } finally {
                this.f94762c = null;
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    static class d implements a1 {
        d() {
        }

        @Override // okio.a1
        public f1 I() {
            return f1.f115747f;
        }

        @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // okio.a1, java.io.Flushable
        public void flush() throws IOException {
        }

        @Override // okio.a1
        public void m3(l lVar, long j10) throws IOException {
            lVar.skip(j10);
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f94764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f94765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f94766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f94767d;

        /* JADX INFO: compiled from: DiskLruCache.java */
        class a extends com.squareup.okhttp.internal.c {
            a(a1 a1Var) {
                super(a1Var);
            }

            @Override // com.squareup.okhttp.internal.c
            protected void c(IOException iOException) {
                synchronized (b.this) {
                    e.this.f94766c = true;
                }
            }
        }

        /* synthetic */ e(b bVar, f fVar, a aVar) {
            this(fVar);
        }

        public void a() throws IOException {
            synchronized (b.this) {
                b.this.x(this, false);
            }
        }

        public void b() {
            synchronized (b.this) {
                if (!this.f94767d) {
                    try {
                        b.this.x(this, false);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        public void f() throws IOException {
            synchronized (b.this) {
                try {
                    if (this.f94766c) {
                        b.this.x(this, false);
                        b.k(b.this, this.f94764a);
                    } else {
                        b.this.x(this, true);
                    }
                    this.f94767d = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public a1 g(int i10) throws IOException {
            a aVar;
            synchronized (b.this) {
                try {
                    if (this.f94764a.f94775f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f94764a.f94774e) {
                        this.f94765b[i10] = true;
                    }
                    try {
                        aVar = new a(b.this.f94739a.h(this.f94764a.f94773d[i10]));
                    } catch (FileNotFoundException unused) {
                        return b.D;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }

        public c1 h(int i10) throws IOException {
            synchronized (b.this) {
                if (this.f94764a.f94775f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f94764a.f94774e) {
                    return null;
                }
                try {
                    return b.this.f94739a.g(this.f94764a.f94772c[i10]);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        private e(f fVar) {
            this.f94764a = fVar;
            this.f94765b = fVar.f94774e ? null : new boolean[b.this.f94746h];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f94770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f94771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final File[] f94772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f94773d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f94774e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private e f94775f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f94776g;

        /* synthetic */ f(b bVar, String str, a aVar) {
            this(str);
        }

        private IOException l(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(String[] strArr) throws IOException {
            if (strArr.length != b.this.f94746h) {
                l(strArr);
                throw null;
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f94771b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    l(strArr);
                    throw null;
                }
            }
        }

        g n() {
            c1 c1Var;
            if (!Thread.holdsLock(b.this)) {
                throw new AssertionError();
            }
            c1[] c1VarArr = new c1[b.this.f94746h];
            long[] jArr = (long[]) this.f94771b.clone();
            for (int i10 = 0; i10 < b.this.f94746h; i10++) {
                try {
                    c1VarArr[i10] = b.this.f94739a.g(this.f94772c[i10]);
                } catch (FileNotFoundException unused) {
                    for (int i11 = 0; i11 < b.this.f94746h && (c1Var = c1VarArr[i11]) != null; i11++) {
                        j.c(c1Var);
                    }
                    return null;
                }
            }
            return new g(b.this, this.f94770a, this.f94776g, c1VarArr, jArr, null);
        }

        void o(m mVar) throws IOException {
            for (long j10 : this.f94771b) {
                mVar.writeByte(32).s1(j10);
            }
        }

        private f(String str) {
            this.f94770a = str;
            this.f94771b = new long[b.this.f94746h];
            this.f94772c = new File[b.this.f94746h];
            this.f94773d = new File[b.this.f94746h];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append(org.apache.commons.io.j.f116242a);
            int length = sb2.length();
            for (int i10 = 0; i10 < b.this.f94746h; i10++) {
                sb2.append(i10);
                this.f94772c[i10] = new File(b.this.f94740b, sb2.toString());
                sb2.append(".tmp");
                this.f94773d[i10] = new File(b.this.f94740b, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class g implements Closeable, AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f94778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f94779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c1[] f94780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long[] f94781d;

        /* synthetic */ g(b bVar, String str, long j10, c1[] c1VarArr, long[] jArr, a aVar) {
            this(str, j10, c1VarArr, jArr);
        }

        public e b() throws IOException {
            return b.this.C(this.f94778a, this.f94779b);
        }

        public long c(int i10) {
            return this.f94781d[i10];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (c1 c1Var : this.f94780c) {
                j.c(c1Var);
            }
        }

        public c1 d(int i10) {
            return this.f94780c[i10];
        }

        public String e() {
            return this.f94778a;
        }

        private g(String str, long j10, c1[] c1VarArr, long[] jArr) {
            this.f94778a = str;
            this.f94779b = j10;
            this.f94780c = c1VarArr;
            this.f94781d = jArr;
        }
    }

    b(com.squareup.okhttp.internal.io.a aVar, File file, int i10, int i11, long j10, Executor executor) {
        this.f94739a = aVar;
        this.f94740b = file;
        this.f94744f = i10;
        this.f94741c = new File(file, "journal");
        this.f94742d = new File(file, "journal.tmp");
        this.f94743e = new File(file, "journal.bkp");
        this.f94746h = i11;
        this.f94745g = j10;
        this.f94755q = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized e C(String str, long j10) throws IOException {
        N();
        v();
        e0(str);
        f fVar = this.f94749k.get(str);
        a aVar = null;
        if (j10 != -1 && (fVar == null || fVar.f94776g != j10)) {
            return null;
        }
        if (fVar != null && fVar.f94775f != null) {
            return null;
        }
        this.f94748j.i3("DIRTY").writeByte(32).i3(str).writeByte(10);
        this.f94748j.flush();
        if (this.f94751m) {
            return null;
        }
        if (fVar == null) {
            fVar = new f(this, str, aVar);
            this.f94749k.put(str, fVar);
        }
        e eVar = new e(this, fVar, aVar);
        fVar.f94775f = eVar;
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P() {
        int i10 = this.f94750l;
        return i10 >= 2000 && i10 >= this.f94749k.size();
    }

    private m Q() throws FileNotFoundException {
        return m0.d(new C1034b(this.f94739a.e(this.f94741c)));
    }

    private void R() throws IOException {
        this.f94739a.c(this.f94742d);
        Iterator<f> it = this.f94749k.values().iterator();
        while (it.hasNext()) {
            f next = it.next();
            int i10 = 0;
            if (next.f94775f == null) {
                while (i10 < this.f94746h) {
                    this.f94747i += next.f94771b[i10];
                    i10++;
                }
            } else {
                next.f94775f = null;
                while (i10 < this.f94746h) {
                    this.f94739a.c(next.f94772c[i10]);
                    this.f94739a.c(next.f94773d[i10]);
                    i10++;
                }
                it.remove();
            }
        }
    }

    private void T() throws IOException {
        n nVarE = m0.e(this.f94739a.g(this.f94741c));
        try {
            String strA3 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA32 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA33 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA34 = ((w0) nVarE).a3(Long.MAX_VALUE);
            String strA35 = ((w0) nVarE).a3(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strA3) || !"1".equals(strA32) || !Integer.toString(this.f94744f).equals(strA33) || !Integer.toString(this.f94746h).equals(strA34) || !"".equals(strA35)) {
                throw new IOException("unexpected journal header: [" + strA3 + ", " + strA32 + ", " + strA34 + ", " + strA35 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    V(((w0) nVarE).a3(Long.MAX_VALUE));
                    i10++;
                } catch (EOFException unused) {
                    this.f94750l = i10 - this.f94749k.size();
                    if (((w0) nVarE).c4()) {
                        this.f94748j = Q();
                    } else {
                        W();
                    }
                    j.c(nVarE);
                    return;
                }
            }
        } catch (Throwable th) {
            j.c(nVarE);
            throw th;
        }
    }

    private void V(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f94749k.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        f fVar = this.f94749k.get(strSubstring);
        a aVar = null;
        if (fVar == null) {
            fVar = new f(this, strSubstring, aVar);
            this.f94749k.put(strSubstring, fVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            fVar.f94774e = true;
            fVar.f94775f = null;
            fVar.m(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            fVar.f94775f = new e(this, fVar, aVar);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void W() throws IOException {
        try {
            m mVar = this.f94748j;
            if (mVar != null) {
                mVar.close();
            }
            m mVarD = m0.d(this.f94739a.h(this.f94742d));
            try {
                v0 v0Var = (v0) mVarD;
                v0Var.i3("libcore.io.DiskLruCache").writeByte(10);
                v0Var.i3("1").writeByte(10);
                v0Var.s1(this.f94744f);
                v0Var.writeByte(10);
                v0Var.s1(this.f94746h);
                v0Var.writeByte(10);
                v0Var.writeByte(10);
                for (f fVar : this.f94749k.values()) {
                    if (fVar.f94775f != null) {
                        v0Var.i3("DIRTY").writeByte(32);
                        v0Var.i3(fVar.f94770a);
                        v0Var.writeByte(10);
                    } else {
                        v0Var.i3("CLEAN").writeByte(32);
                        v0Var.i3(fVar.f94770a);
                        fVar.o(mVarD);
                        v0Var.writeByte(10);
                    }
                }
                v0Var.close();
                if (this.f94739a.d(this.f94741c)) {
                    this.f94739a.b(this.f94741c, this.f94743e);
                }
                this.f94739a.b(this.f94742d, this.f94741c);
                this.f94739a.c(this.f94743e);
                this.f94748j = Q();
                this.f94751m = false;
            } catch (Throwable th) {
                ((v0) mVarD).close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private boolean a0(f fVar) throws IOException {
        if (fVar.f94775f != null) {
            fVar.f94775f.f94766c = true;
        }
        for (int i10 = 0; i10 < this.f94746h; i10++) {
            this.f94739a.c(fVar.f94772c[i10]);
            this.f94747i -= fVar.f94771b[i10];
            fVar.f94771b[i10] = 0;
        }
        this.f94750l++;
        this.f94748j.i3("REMOVE").writeByte(32).i3(fVar.f94770a).writeByte(10);
        this.f94749k.remove(fVar.f94770a);
        if (P()) {
            this.f94755q.execute(this.f94756r);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() throws IOException {
        while (this.f94747i > this.f94745g) {
            a0(this.f94749k.values().iterator().next());
        }
    }

    private void e0(String str) {
        if (!f94737y.matcher(str).matches()) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
        }
    }

    static /* synthetic */ boolean k(b bVar, f fVar) throws IOException {
        bVar.a0(fVar);
        return true;
    }

    private synchronized void v() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void x(e eVar, boolean z10) throws IOException {
        f fVar = eVar.f94764a;
        if (fVar.f94775f != eVar) {
            throw new IllegalStateException();
        }
        if (z10 && !fVar.f94774e) {
            for (int i10 = 0; i10 < this.f94746h; i10++) {
                if (!eVar.f94765b[i10]) {
                    eVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!this.f94739a.d(fVar.f94773d[i10])) {
                    eVar.a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f94746h; i11++) {
            File file = fVar.f94773d[i11];
            if (!z10) {
                this.f94739a.c(file);
            } else if (this.f94739a.d(file)) {
                File file2 = fVar.f94772c[i11];
                this.f94739a.b(file, file2);
                long j10 = fVar.f94771b[i11];
                long jF = this.f94739a.f(file2);
                fVar.f94771b[i11] = jF;
                this.f94747i = (this.f94747i - j10) + jF;
            }
        }
        this.f94750l++;
        fVar.f94775f = null;
        if (fVar.f94774e || z10) {
            fVar.f94774e = true;
            this.f94748j.i3("CLEAN").writeByte(32);
            this.f94748j.i3(fVar.f94770a);
            fVar.o(this.f94748j);
            this.f94748j.writeByte(10);
            if (z10) {
                long j11 = this.f94754p;
                this.f94754p = 1 + j11;
                fVar.f94776g = j11;
            }
        } else {
            this.f94749k.remove(fVar.f94770a);
            this.f94748j.i3("REMOVE").writeByte(32);
            this.f94748j.i3(fVar.f94770a);
            this.f94748j.writeByte(10);
        }
        this.f94748j.flush();
        if (this.f94747i > this.f94745g || P()) {
            this.f94755q.execute(this.f94756r);
        }
    }

    public static b y(com.squareup.okhttp.internal.io.a aVar, File file, int i10, int i11, long j10) {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 > 0) {
            return new b(aVar, file, i10, i11, j10, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), j.u("OkHttp DiskLruCache", true)));
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    public e A(String str) throws IOException {
        return C(str, -1L);
    }

    public synchronized void D() throws IOException {
        N();
        for (f fVar : (f[]) this.f94749k.values().toArray(new f[this.f94749k.size()])) {
            a0(fVar);
        }
    }

    public synchronized g H(String str) throws IOException {
        N();
        v();
        e0(str);
        f fVar = this.f94749k.get(str);
        if (fVar != null && fVar.f94774e) {
            g gVarN = fVar.n();
            if (gVarN == null) {
                return null;
            }
            this.f94750l++;
            this.f94748j.i3("READ").writeByte(32).i3(str).writeByte(10);
            if (P()) {
                this.f94755q.execute(this.f94756r);
            }
            return gVarN;
        }
        return null;
    }

    public File K() {
        return this.f94740b;
    }

    public synchronized long L() {
        return this.f94745g;
    }

    public synchronized void N() throws IOException {
        try {
            if (this.f94752n) {
                return;
            }
            if (this.f94739a.d(this.f94743e)) {
                if (this.f94739a.d(this.f94741c)) {
                    this.f94739a.c(this.f94743e);
                } else {
                    this.f94739a.b(this.f94743e, this.f94741c);
                }
            }
            if (this.f94739a.d(this.f94741c)) {
                try {
                    T();
                    R();
                    this.f94752n = true;
                    return;
                } catch (IOException e10) {
                    h.f().j("DiskLruCache " + this.f94740b + " is corrupt: " + e10.getMessage() + ", removing");
                    z();
                    this.f94753o = false;
                    W();
                    this.f94752n = true;
                }
            }
            W();
            this.f94752n = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean Z(String str) throws IOException {
        N();
        v();
        e0(str);
        f fVar = this.f94749k.get(str);
        if (fVar == null) {
            return false;
        }
        a0(fVar);
        return true;
    }

    public synchronized void b0(long j10) {
        this.f94745g = j10;
        if (this.f94752n) {
            this.f94755q.execute(this.f94756r);
        }
    }

    public synchronized Iterator<g> c0() throws IOException {
        N();
        return new c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f94752n && !this.f94753o) {
                for (f fVar : (f[]) this.f94749k.values().toArray(new f[this.f94749k.size()])) {
                    if (fVar.f94775f != null) {
                        fVar.f94775f.a();
                    }
                }
                d0();
                this.f94748j.close();
                this.f94748j = null;
                this.f94753o = true;
                return;
            }
            this.f94753o = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        if (this.f94752n) {
            v();
            d0();
            this.f94748j.flush();
        }
    }

    public synchronized boolean isClosed() {
        return this.f94753o;
    }

    public synchronized long size() throws IOException {
        N();
        return this.f94747i;
    }

    public void z() throws IOException {
        close();
        this.f94739a.a(this.f94740b);
    }
}
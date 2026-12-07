package com.loc;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes5.dex */
public final class bm implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Pattern f91644a = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f91645b = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f91646c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static ThreadPoolExecutor f91647d;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final ThreadFactory f91648r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final OutputStream f91649t;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f91650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final File f91651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final File f91652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final File f91653h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f91655j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Writer f91658m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f91661p;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f91657l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f91659n = 1000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final LinkedHashMap<String, c> f91660o = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f91662q = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Callable<Void> f91663s = new Callable<Void>() { // from class: com.loc.bm.2
        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (bm.this) {
                try {
                    if (bm.this.f91658m == null) {
                        return null;
                    }
                    bm.this.l();
                    if (bm.this.j()) {
                        bm.this.i();
                        bm.e(bm.this);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f91654i = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f91656k = 1;

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f91667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean[] f91668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f91669d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f91670e;

        /* JADX INFO: renamed from: com.loc.bm$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DiskLruCache.java */
        private class C0985a extends FilterOutputStream implements AutoCloseable {
            private C0985a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    a.c(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    a.c(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i10) {
                try {
                    ((FilterOutputStream) this).out.write(i10);
                } catch (IOException unused) {
                    a.c(a.this);
                }
            }

            /* synthetic */ C0985a(a aVar, OutputStream outputStream, byte b10) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i10, int i11) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i10, i11);
                } catch (IOException unused) {
                    a.c(a.this);
                }
            }
        }

        private a(c cVar) {
            this.f91667b = cVar;
            this.f91668c = cVar.f91680d ? null : new boolean[bm.this.f91656k];
        }

        public final void b() throws IOException {
            if (this.f91669d) {
                bm.this.a(this, false);
                bm.this.c(this.f91667b.f91678b);
            } else {
                bm.this.a(this, true);
            }
            this.f91670e = true;
        }

        public final void c() throws IOException {
            bm.this.a(this, false);
        }

        /* synthetic */ a(bm bmVar, c cVar, byte b10) {
            this(cVar);
        }

        static /* synthetic */ boolean c(a aVar) {
            aVar.f91669d = true;
            return true;
        }

        public final OutputStream a() throws IOException {
            FileOutputStream fileOutputStream;
            C0985a c0985a;
            if (bm.this.f91656k <= 0) {
                throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + bm.this.f91656k);
            }
            synchronized (bm.this) {
                try {
                    if (this.f91667b.f91681e != this) {
                        throw new IllegalStateException();
                    }
                    byte b10 = 0;
                    if (!this.f91667b.f91680d) {
                        this.f91668c[0] = true;
                    }
                    File fileB = this.f91667b.b(0);
                    try {
                        fileOutputStream = new FileOutputStream(fileB);
                    } catch (FileNotFoundException unused) {
                        bm.this.f91650e.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileB);
                        } catch (FileNotFoundException unused2) {
                            return bm.f91649t;
                        }
                    }
                    c0985a = new C0985a(this, fileOutputStream, b10);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0985a;
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class b implements Closeable, AutoCloseable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f91673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f91674c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InputStream[] f91675d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long[] f91676e;

        private b(String str, long j10, InputStream[] inputStreamArr, long[] jArr) {
            this.f91673b = str;
            this.f91674c = j10;
            this.f91675d = inputStreamArr;
            this.f91676e = jArr;
        }

        public final InputStream a() {
            return this.f91675d[0];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InputStream inputStream : this.f91675d) {
                bm.a(inputStream);
            }
        }

        /* synthetic */ b(bm bmVar, String str, long j10, InputStream[] inputStreamArr, long[] jArr, byte b10) {
            this(str, j10, inputStreamArr, jArr);
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f91678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f91679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f91680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private a f91681e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f91682f;

        private c(String str) {
            this.f91678b = str;
            this.f91679c = new long[bm.this.f91656k];
        }

        /* synthetic */ c(bm bmVar, String str, byte b10) {
            this(str);
        }

        public final File b(int i10) {
            return new File(bm.this.f91650e, this.f91678b + "." + i10 + ".tmp");
        }

        public final File a(int i10) {
            return new File(bm.this.f91650e, this.f91678b + "." + i10);
        }

        private static IOException a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public final String a() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f91679c) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        static /* synthetic */ void a(c cVar, String[] strArr) throws IOException {
            if (strArr.length != bm.this.f91656k) {
                throw a(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    cVar.f91679c[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw a(strArr);
                }
            }
        }

        static /* synthetic */ boolean a(c cVar) {
            cVar.f91680d = true;
            return true;
        }
    }

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.loc.bm.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final AtomicInteger f91664a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "disklrucache#" + this.f91664a.getAndIncrement());
            }
        };
        f91648r = threadFactory;
        f91647d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        f91649t = new OutputStream() { // from class: com.loc.bm.3
            @Override // java.io.OutputStream
            public final void write(int i10) throws IOException {
            }
        };
    }

    private bm(File file, long j10) {
        this.f91650e = file;
        this.f91651f = new File(file, "journal");
        this.f91652g = new File(file, "journal.tmp");
        this.f91653h = new File(file, "journal.bkp");
        this.f91655j = j10;
    }

    private synchronized a d(String str) throws IOException {
        try {
            k();
            e(str);
            c cVar = this.f91660o.get(str);
            byte b10 = 0;
            if (cVar == null) {
                cVar = new c(this, str, b10);
                this.f91660o.put(str, cVar);
            } else if (cVar.f91681e != null) {
                return null;
            }
            a aVar = new a(this, cVar, b10);
            cVar.f91681e = aVar;
            this.f91658m.write("DIRTY " + str + '\n');
            this.f91658m.flush();
            return aVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    static /* synthetic */ int e(bm bmVar) {
        bmVar.f91661p = 0;
        return 0;
    }

    private void h() throws IOException {
        a(this.f91652g);
        Iterator<c> it = this.f91660o.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            int i10 = 0;
            if (next.f91681e == null) {
                while (i10 < this.f91656k) {
                    this.f91657l += next.f91679c[i10];
                    i10++;
                }
            } else {
                next.f91681e = null;
                while (i10 < this.f91656k) {
                    a(next.a(i10));
                    a(next.b(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i() throws IOException {
        try {
            Writer writer = this.f91658m;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f91652g), f91645b));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f91654i));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f91656k));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (c cVar : this.f91660o.values()) {
                    bufferedWriter.write(cVar.f91681e != null ? "DIRTY " + cVar.f91678b + '\n' : "CLEAN " + cVar.f91678b + cVar.a() + '\n');
                }
                bufferedWriter.close();
                if (this.f91651f.exists()) {
                    a(this.f91651f, this.f91653h, true);
                }
                a(this.f91652g, this.f91651f, false);
                this.f91653h.delete();
                this.f91658m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f91651f, true), f91645b));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() {
        int i10 = this.f91661p;
        return i10 >= 2000 && i10 >= this.f91660o.size();
    }

    private void k() {
        if (this.f91658m == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() throws IOException {
        while (true) {
            if (this.f91657l <= this.f91655j && this.f91660o.size() <= this.f91659n) {
                return;
            } else {
                c(this.f91660o.entrySet().iterator().next().getKey());
            }
        }
    }

    public final synchronized b a(String str) throws Throwable {
        Throwable th;
        InputStream inputStream;
        try {
            k();
            e(str);
            c cVar = this.f91660o.get(str);
            if (cVar == null) {
                return null;
            }
            if (!cVar.f91680d) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.f91656k];
            for (int i10 = 0; i10 < this.f91656k; i10++) {
                try {
                    try {
                        try {
                            inputStreamArr[i10] = new FileInputStream(cVar.a(i10));
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException unused) {
                        for (int i11 = 0; i11 < this.f91656k && (inputStream = inputStreamArr[i11]) != null; i11++) {
                            a(inputStream);
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            }
            this.f91661p++;
            this.f91658m.append((CharSequence) ("READ " + str + '\n'));
            if (j()) {
                f().submit(this.f91663s);
            }
            return new b(this, str, cVar.f91682f, inputStreamArr, cVar.f91679c, (byte) 0);
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    public final a b(String str) throws IOException {
        return d(str);
    }

    public final synchronized void c() throws IOException {
        k();
        l();
        this.f91658m.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f91658m == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f91660o.values());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                c cVar = (c) obj;
                if (cVar.f91681e != null) {
                    cVar.f91681e.c();
                }
            }
            l();
            this.f91658m.close();
            this.f91658m = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static bm a(File file, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                a(file2, file3, false);
            }
        }
        bm bmVar = new bm(file, j10);
        if (bmVar.f91651f.exists()) {
            try {
                bmVar.g();
                bmVar.h();
                bmVar.f91658m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(bmVar.f91651f, true), f91645b));
                return bmVar;
            } catch (Throwable unused) {
                bmVar.d();
            }
        }
        file.mkdirs();
        bm bmVar2 = new bm(file, j10);
        bmVar2.i();
        return bmVar2;
    }

    private static ThreadPoolExecutor f() {
        try {
            ThreadPoolExecutor threadPoolExecutor = f91647d;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                f91647d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), f91648r);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f91647d;
    }

    private void g() throws IOException {
        String strA;
        String strSubstring;
        bn bnVar = new bn(new FileInputStream(this.f91651f), f91645b);
        try {
            String strA2 = bnVar.a();
            String strA3 = bnVar.a();
            String strA4 = bnVar.a();
            String strA5 = bnVar.a();
            String strA6 = bnVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA2) || !"1".equals(strA3) || !Integer.toString(this.f91654i).equals(strA4) || !Integer.toString(this.f91656k).equals(strA5) || !"".equals(strA6)) {
                throw new IOException("unexpected journal header: [" + strA2 + ", " + strA3 + ", " + strA5 + ", " + strA6 + "]");
            }
            byte b10 = 0;
            int i10 = 0;
            while (true) {
                try {
                    strA = bnVar.a();
                    int iIndexOf = strA.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: ".concat(strA));
                    }
                    int i11 = iIndexOf + 1;
                    int iIndexOf2 = strA.indexOf(32, i11);
                    if (iIndexOf2 == -1) {
                        strSubstring = strA.substring(i11);
                        if (iIndexOf == 6 && strA.startsWith("REMOVE")) {
                            this.f91660o.remove(strSubstring);
                        }
                        i10++;
                    } else {
                        strSubstring = strA.substring(i11, iIndexOf2);
                    }
                    c cVar = this.f91660o.get(strSubstring);
                    if (cVar == null) {
                        cVar = new c(this, strSubstring, b10);
                        this.f91660o.put(strSubstring, cVar);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5 && strA.startsWith("CLEAN")) {
                        String[] strArrSplit = strA.substring(iIndexOf2 + 1).split(" ");
                        c.a(cVar);
                        cVar.f91681e = null;
                        c.a(cVar, strArrSplit);
                    } else if (iIndexOf2 == -1 && iIndexOf == 5 && strA.startsWith("DIRTY")) {
                        cVar.f91681e = new a(this, cVar, b10);
                    } else if (iIndexOf2 != -1 || iIndexOf != 4 || !strA.startsWith("READ")) {
                        break;
                    }
                    i10++;
                } catch (EOFException unused) {
                    this.f91661p = i10 - this.f91660o.size();
                    a(bnVar);
                    return;
                }
            }
            throw new IOException("unexpected journal line: ".concat(strA));
        } catch (Throwable th) {
            a(bnVar);
            throw th;
        }
    }

    public final File b() {
        return this.f91650e;
    }

    public final void d() throws IOException {
        close();
        b(this.f91650e);
    }

    private static void e(String str) {
        if (!f91644a.matcher(str).matches()) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
        }
    }

    public final synchronized boolean c(String str) throws IOException {
        try {
            k();
            e(str);
            c cVar = this.f91660o.get(str);
            if (cVar != null && cVar.f91681e == null) {
                for (int i10 = 0; i10 < this.f91656k; i10++) {
                    File fileA = cVar.a(i10);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileA)));
                    }
                    this.f91657l -= cVar.f91679c[i10];
                    cVar.f91679c[i10] = 0;
                }
                this.f91661p++;
                this.f91658m.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f91660o.remove(str);
                if (j()) {
                    f().submit(this.f91663s);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    public static void a() {
        ThreadPoolExecutor threadPoolExecutor = f91647d;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        f91647d.shutdown();
    }

    private static void b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                b(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0004 A[PHI: r0
      0x0004: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0002, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i10) {
        int i11 = 10;
        if (i10 < 10) {
            i10 = i11;
        } else {
            i11 = 10000;
            if (i10 > 10000) {
            }
        }
        this.f91659n = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(a aVar, boolean z10) throws IOException {
        c cVar = aVar.f91667b;
        if (cVar.f91681e != aVar) {
            throw new IllegalStateException();
        }
        if (z10 && !cVar.f91680d) {
            for (int i10 = 0; i10 < this.f91656k; i10++) {
                if (!aVar.f91668c[i10]) {
                    aVar.c();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i10)));
                }
                if (!cVar.b(i10).exists()) {
                    aVar.c();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f91656k; i11++) {
            File fileB = cVar.b(i11);
            if (!z10) {
                a(fileB);
            } else if (fileB.exists()) {
                File fileA = cVar.a(i11);
                fileB.renameTo(fileA);
                long j10 = cVar.f91679c[i11];
                long length = fileA.length();
                cVar.f91679c[i11] = length;
                this.f91657l = (this.f91657l - j10) + length;
            }
        }
        this.f91661p++;
        cVar.f91681e = null;
        if (cVar.f91680d || z10) {
            c.a(cVar);
            this.f91658m.write("CLEAN " + cVar.f91678b + cVar.a() + '\n');
            if (z10) {
                long j11 = this.f91662q;
                this.f91662q = 1 + j11;
                cVar.f91682f = j11;
            }
        } else {
            this.f91660o.remove(cVar.f91678b);
            this.f91658m.write("REMOVE " + cVar.f91678b + '\n');
        }
        this.f91658m.flush();
        if (this.f91657l > this.f91655j || j()) {
            f().submit(this.f91663s);
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    private static void a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void a(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }
}
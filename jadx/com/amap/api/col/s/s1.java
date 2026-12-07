package com.amap.api.col.s;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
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
/* JADX INFO: loaded from: classes3.dex */
public final class s1 implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Pattern f71400o = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Charset f71401p = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final Charset f71402q = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final ThreadFactory f71403r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static ThreadPoolExecutor f71404s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final OutputStream f71405t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f71406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f71407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f71408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f71409d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f71411f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f71414i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f71417l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f71413h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f71415j = 1000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LinkedHashMap<String, f> f71416k = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f71418m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Callable<Void> f71419n = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f71410e = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f71412g = 1;

    /* JADX INFO: compiled from: DiskLruCache.java */
    static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f71420a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "disklrucache#" + this.f71420a.getAndIncrement());
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    final class b implements Callable<Void> {
        b() {
        }

        private Void a() throws Exception {
            synchronized (s1.this) {
                try {
                    if (s1.this.f71414i == null) {
                        return null;
                    }
                    s1.this.V();
                    if (s1.this.R()) {
                        s1.this.Q();
                        s1.C(s1.this);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Void call() throws Exception {
            a();
            return null;
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    static class c extends OutputStream {
        c() {
        }

        @Override // java.io.OutputStream
        public final void write(int i10) throws IOException {
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f71422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f71423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f71424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f71425d;

        /* JADX INFO: compiled from: DiskLruCache.java */
        private class a extends FilterOutputStream implements AutoCloseable {
            /* synthetic */ a(d dVar, OutputStream outputStream, byte b10) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    d.f(d.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    d.f(d.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i10) {
                try {
                    ((FilterOutputStream) this).out.write(i10);
                } catch (IOException unused) {
                    d.f(d.this);
                }
            }

            private a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i10, int i11) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i10, i11);
                } catch (IOException unused) {
                    d.f(d.this);
                }
            }
        }

        /* synthetic */ d(s1 s1Var, f fVar, byte b10) {
            this(fVar);
        }

        static /* synthetic */ boolean f(d dVar) {
            dVar.f71424c = true;
            return true;
        }

        public final OutputStream b() throws IOException {
            FileOutputStream fileOutputStream;
            a aVar;
            if (s1.this.f71412g <= 0) {
                throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + s1.this.f71412g);
            }
            synchronized (s1.this) {
                try {
                    if (this.f71422a.f71436d != this) {
                        throw new IllegalStateException();
                    }
                    byte b10 = 0;
                    if (!this.f71422a.f71435c) {
                        this.f71423b[0] = true;
                    }
                    File fileI = this.f71422a.i(0);
                    try {
                        fileOutputStream = new FileOutputStream(fileI);
                    } catch (FileNotFoundException unused) {
                        s1.this.f71406a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileI);
                        } catch (FileNotFoundException unused2) {
                            return s1.f71405t;
                        }
                    }
                    aVar = new a(this, fileOutputStream, b10);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }

        public final void c() throws IOException {
            if (this.f71424c) {
                s1.this.f(this, false);
                s1.this.x(this.f71422a.f71433a);
            } else {
                s1.this.f(this, true);
            }
            this.f71425d = true;
        }

        public final void e() throws IOException {
            s1.this.f(this, false);
        }

        private d(f fVar) {
            this.f71422a = fVar;
            this.f71423b = fVar.f71435c ? null : new boolean[s1.this.f71412g];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class e implements Closeable, AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f71428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f71429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final InputStream[] f71430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long[] f71431d;

        /* synthetic */ e(s1 s1Var, String str, long j10, InputStream[] inputStreamArr, long[] jArr, byte b10) {
            this(str, j10, inputStreamArr, jArr);
        }

        public final InputStream a() {
            return this.f71430c[0];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InputStream inputStream : this.f71430c) {
                s1.h(inputStream);
            }
        }

        private e(String str, long j10, InputStream[] inputStreamArr, long[] jArr) {
            this.f71428a = str;
            this.f71429b = j10;
            this.f71430c = inputStreamArr;
            this.f71431d = jArr;
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f71433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f71434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f71435c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f71436d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f71437e;

        /* synthetic */ f(s1 s1Var, String str, byte b10) {
            this(str);
        }

        private static IOException d(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        static /* synthetic */ void f(f fVar, String[] strArr) throws IOException {
            if (strArr.length != s1.this.f71412g) {
                d(strArr);
                throw null;
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    fVar.f71434b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    d(strArr);
                    throw null;
                }
            }
        }

        static /* synthetic */ boolean g(f fVar) {
            fVar.f71435c = true;
            return true;
        }

        public final File c(int i10) {
            return new File(s1.this.f71406a, this.f71433a + "." + i10);
        }

        public final String e() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f71434b) {
                sb2.append(StringUtil.SPACE);
                sb2.append(j10);
            }
            return sb2.toString();
        }

        public final File i(int i10) {
            return new File(s1.this.f71406a, this.f71433a + "." + i10 + ".tmp");
        }

        private f(String str) {
            this.f71433a = str;
            this.f71434b = new long[s1.this.f71412g];
        }
    }

    static {
        a aVar = new a();
        f71403r = aVar;
        f71404s = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), aVar);
        f71405t = new c();
    }

    private s1(File file, long j10) {
        this.f71406a = file;
        this.f71407b = new File(file, "journal");
        this.f71408c = new File(file, "journal.tmp");
        this.f71409d = new File(file, "journal.bkp");
        this.f71411f = j10;
    }

    static /* synthetic */ int C(s1 s1Var) {
        s1Var.f71417l = 0;
        return 0;
    }

    private static ThreadPoolExecutor D() {
        try {
            ThreadPoolExecutor threadPoolExecutor = f71404s;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                f71404s = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), f71403r);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f71404s;
    }

    private static void H(String str) {
        if (!f71400o.matcher(str).matches()) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
        }
    }

    private void L() throws IOException {
        String strA;
        String strSubstring;
        t1 t1Var = new t1(new FileInputStream(this.f71407b), f71401p);
        try {
            String strA2 = t1Var.a();
            String strA3 = t1Var.a();
            String strA4 = t1Var.a();
            String strA5 = t1Var.a();
            String strA6 = t1Var.a();
            if (!"libcore.io.DiskLruCache".equals(strA2) || !"1".equals(strA3) || !Integer.toString(this.f71410e).equals(strA4) || !Integer.toString(this.f71412g).equals(strA5) || !"".equals(strA6)) {
                throw new IOException("unexpected journal header: [" + strA2 + ", " + strA3 + ", " + strA5 + ", " + strA6 + "]");
            }
            byte b10 = 0;
            int i10 = 0;
            while (true) {
                try {
                    strA = t1Var.a();
                    int iIndexOf = strA.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: ".concat(strA));
                    }
                    int i11 = iIndexOf + 1;
                    int iIndexOf2 = strA.indexOf(32, i11);
                    if (iIndexOf2 == -1) {
                        strSubstring = strA.substring(i11);
                        if (iIndexOf == 6 && strA.startsWith("REMOVE")) {
                            this.f71416k.remove(strSubstring);
                        }
                        i10++;
                    } else {
                        strSubstring = strA.substring(i11, iIndexOf2);
                    }
                    f fVar = this.f71416k.get(strSubstring);
                    if (fVar == null) {
                        fVar = new f(this, strSubstring, b10);
                        this.f71416k.put(strSubstring, fVar);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5 && strA.startsWith("CLEAN")) {
                        String[] strArrSplit = strA.substring(iIndexOf2 + 1).split(" ");
                        f.g(fVar);
                        fVar.f71436d = null;
                        f.f(fVar, strArrSplit);
                    } else if (iIndexOf2 == -1 && iIndexOf == 5 && strA.startsWith("DIRTY")) {
                        fVar.f71436d = new d(this, fVar, b10);
                    } else if (iIndexOf2 != -1 || iIndexOf != 4 || !strA.startsWith("READ")) {
                        break;
                    }
                    i10++;
                } catch (EOFException unused) {
                    this.f71417l = i10 - this.f71416k.size();
                    h(t1Var);
                    return;
                }
            }
            throw new IOException("unexpected journal line: ".concat(strA));
        } catch (Throwable th) {
            h(t1Var);
            throw th;
        }
    }

    private void P() throws IOException {
        i(this.f71408c);
        Iterator<f> it = this.f71416k.values().iterator();
        while (it.hasNext()) {
            f next = it.next();
            int i10 = 0;
            if (next.f71436d == null) {
                while (i10 < this.f71412g) {
                    this.f71413h += next.f71434b[i10];
                    i10++;
                }
            } else {
                next.f71436d = null;
                while (i10 < this.f71412g) {
                    i(next.c(i10));
                    i(next.i(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Q() throws IOException {
        try {
            Writer writer = this.f71414i;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f71408c), f71401p));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f71410e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f71412g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (f fVar : this.f71416k.values()) {
                    if (fVar.f71436d != null) {
                        bufferedWriter.write("DIRTY " + fVar.f71433a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + fVar.f71433a + fVar.e() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.f71407b.exists()) {
                    k(this.f71407b, this.f71409d, true);
                }
                k(this.f71408c, this.f71407b, false);
                this.f71409d.delete();
                this.f71414i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f71407b, true), f71401p));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean R() {
        int i10 = this.f71417l;
        return i10 >= 2000 && i10 >= this.f71416k.size();
    }

    private void T() {
        if (this.f71414i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() throws IOException {
        while (true) {
            if (this.f71413h <= this.f71411f && this.f71416k.size() <= this.f71415j) {
                return;
            } else {
                x(this.f71416k.entrySet().iterator().next().getKey());
            }
        }
    }

    public static s1 b(File file, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                k(file2, file3, false);
            }
        }
        s1 s1Var = new s1(file, j10);
        if (s1Var.f71407b.exists()) {
            try {
                s1Var.L();
                s1Var.P();
                s1Var.f71414i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(s1Var.f71407b, true), f71401p));
                return s1Var;
            } catch (Throwable unused) {
                s1Var.u();
            }
        }
        file.mkdirs();
        s1 s1Var2 = new s1(file, j10);
        s1Var2.Q();
        return s1Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f(d dVar, boolean z10) throws IOException {
        f fVar = dVar.f71422a;
        if (fVar.f71436d != dVar) {
            throw new IllegalStateException();
        }
        if (z10 && !fVar.f71435c) {
            for (int i10 = 0; i10 < this.f71412g; i10++) {
                if (!dVar.f71423b[i10]) {
                    dVar.e();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i10)));
                }
                if (!fVar.i(i10).exists()) {
                    dVar.e();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f71412g; i11++) {
            File fileI = fVar.i(i11);
            if (!z10) {
                i(fileI);
            } else if (fileI.exists()) {
                File fileC = fVar.c(i11);
                fileI.renameTo(fileC);
                long j10 = fVar.f71434b[i11];
                long length = fileC.length();
                fVar.f71434b[i11] = length;
                this.f71413h = (this.f71413h - j10) + length;
            }
        }
        this.f71417l++;
        fVar.f71436d = null;
        if (fVar.f71435c || z10) {
            f.g(fVar);
            this.f71414i.write("CLEAN " + fVar.f71433a + fVar.e() + '\n');
            if (z10) {
                long j11 = this.f71418m;
                this.f71418m = 1 + j11;
                fVar.f71437e = j11;
            }
        } else {
            this.f71416k.remove(fVar.f71433a);
            this.f71414i.write("REMOVE " + fVar.f71433a + '\n');
        }
        this.f71414i.flush();
        if (this.f71413h > this.f71411f || R()) {
            D().submit(this.f71419n);
        }
    }

    public static void h(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    private static void i(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void k(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            i(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private static void t(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                t(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
            }
        }
    }

    private synchronized d y(String str) throws IOException {
        try {
            T();
            H(str);
            f fVar = this.f71416k.get(str);
            byte b10 = 0;
            if (fVar == null) {
                fVar = new f(this, str, b10);
                this.f71416k.put(str, fVar);
            } else if (fVar.f71436d != null) {
                return null;
            }
            d dVar = new d(this, fVar, b10);
            fVar.f71436d = dVar;
            this.f71414i.write("DIRTY " + str + '\n');
            this.f71414i.flush();
            return dVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized e a(String str) throws Throwable {
        Throwable th;
        InputStream inputStream;
        try {
            T();
            H(str);
            f fVar = this.f71416k.get(str);
            if (fVar == null) {
                return null;
            }
            if (!fVar.f71435c) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.f71412g];
            for (int i10 = 0; i10 < this.f71412g; i10++) {
                try {
                    try {
                        try {
                            inputStreamArr[i10] = new FileInputStream(fVar.c(i10));
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException unused) {
                        for (int i11 = 0; i11 < this.f71412g && (inputStream = inputStreamArr[i11]) != null; i11++) {
                            h(inputStream);
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            }
            this.f71417l++;
            this.f71414i.append((CharSequence) ("READ " + str + '\n'));
            if (R()) {
                D().submit(this.f71419n);
            }
            return new e(this, str, fVar.f71437e, inputStreamArr, fVar.f71434b, (byte) 0);
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    public final File c() {
        return this.f71406a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f71414i == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f71416k.values());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                f fVar = (f) obj;
                if (fVar.f71436d != null) {
                    fVar.f71436d.e();
                }
            }
            V();
            this.f71414i.close();
            this.f71414i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0004 A[PHI: r0
      0x0004: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0002, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i10) {
        int i11 = 10;
        if (i10 < 10) {
            i10 = i11;
        } else {
            i11 = 10000;
            if (i10 > 10000) {
            }
        }
        this.f71415j = i10;
    }

    public final d o(String str) throws IOException {
        return y(str);
    }

    public final synchronized void p() throws IOException {
        T();
        V();
        this.f71414i.flush();
    }

    public final void u() throws IOException {
        close();
        t(this.f71406a);
    }

    public final synchronized boolean x(String str) throws IOException {
        try {
            T();
            H(str);
            f fVar = this.f71416k.get(str);
            if (fVar != null && fVar.f71436d == null) {
                for (int i10 = 0; i10 < this.f71412g; i10++) {
                    File fileC = fVar.c(i10);
                    if (fileC.exists() && !fileC.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileC)));
                    }
                    this.f71413h -= fVar.f71434b[i10];
                    fVar.f71434b[i10] = 0;
                }
                this.f71417l++;
                this.f71414i.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f71416k.remove(str);
                if (R()) {
                    D().submit(this.f71419n);
                }
                return true;
            }
            return false;
        } finally {
        }
    }
}
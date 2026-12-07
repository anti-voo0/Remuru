package com.nostra13.universalimageloader.cache.disc.impl.ext;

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
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes5.dex */
final class a implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final long f93026v = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f93031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f93032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f93033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f93034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f93035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f93036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f93037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f93038h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Writer f93041k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f93043m;
    private static final String A = "READ";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final String f93021q = "journal";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f93022r = "journal.tmp";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f93023s = "journal.bkp";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f93024t = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final String f93025u = "1";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f93028x = "CLEAN";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f93029y = "DIRTY";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f93030z = "REMOVE";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Pattern f93027w = Pattern.compile("[a-z0-9_-]{1,64}");
    private static final OutputStream B = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f93039i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f93040j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final LinkedHashMap<String, d> f93042l = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f93044n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final ThreadPoolExecutor f93045o = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Callable<Void> f93046p = new CallableC0991a();

    /* JADX INFO: renamed from: com.nostra13.universalimageloader.cache.disc.impl.ext.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.java */
    class CallableC0991a implements Callable<Void> {
        CallableC0991a() {
        }

        public Void a() throws Exception {
            synchronized (a.this) {
                try {
                    if (a.this.f93041k == null) {
                        return null;
                    }
                    a.this.b0();
                    a.this.a0();
                    if (a.this.L()) {
                        a.this.T();
                        a.this.f93043m = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            a();
            return null;
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    static class b extends OutputStream {
        b() {
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f93048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f93049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f93050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f93051d;

        /* JADX INFO: renamed from: com.nostra13.universalimageloader.cache.disc.impl.ext.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DiskLruCache.java */
        private class C0992a extends FilterOutputStream implements AutoCloseable {
            /* synthetic */ C0992a(c cVar, OutputStream outputStream, CallableC0991a callableC0991a) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.f93050c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.f93050c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i10) {
                try {
                    ((FilterOutputStream) this).out.write(i10);
                } catch (IOException unused) {
                    c.this.f93050c = true;
                }
            }

            private C0992a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i10, int i11) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i10, i11);
                } catch (IOException unused) {
                    c.this.f93050c = true;
                }
            }
        }

        /* synthetic */ c(a aVar, d dVar, CallableC0991a callableC0991a) {
            this(dVar);
        }

        public void a() throws IOException {
            a.this.t(this, false);
        }

        public void b() {
            if (this.f93051d) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void f() throws IOException {
            if (this.f93050c) {
                a.this.t(this, false);
                a.this.V(this.f93048a.f93054a);
            } else {
                a.this.t(this, true);
            }
            this.f93051d = true;
        }

        public String g(int i10) throws IOException {
            InputStream inputStreamH = h(i10);
            if (inputStreamH != null) {
                return a.K(inputStreamH);
            }
            return null;
        }

        public InputStream h(int i10) throws IOException {
            synchronized (a.this) {
                if (this.f93048a.f93057d != this) {
                    throw new IllegalStateException();
                }
                if (!this.f93048a.f93056c) {
                    return null;
                }
                try {
                    return new FileInputStream(this.f93048a.j(i10));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        public OutputStream i(int i10) throws IOException {
            FileOutputStream fileOutputStream;
            C0992a c0992a;
            synchronized (a.this) {
                try {
                    if (this.f93048a.f93057d != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f93048a.f93056c) {
                        this.f93049b[i10] = true;
                    }
                    File fileK = this.f93048a.k(i10);
                    try {
                        fileOutputStream = new FileOutputStream(fileK);
                    } catch (FileNotFoundException unused) {
                        a.this.f93031a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileK);
                        } catch (FileNotFoundException unused2) {
                            return a.B;
                        }
                    }
                    c0992a = new C0992a(this, fileOutputStream, null);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0992a;
        }

        public void j(int i10, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(i(i10), com.nostra13.universalimageloader.cache.disc.impl.ext.d.f93086b);
                try {
                    outputStreamWriter2.write(str);
                    com.nostra13.universalimageloader.cache.disc.impl.ext.d.a(outputStreamWriter2);
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    com.nostra13.universalimageloader.cache.disc.impl.ext.d.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private c(d dVar) {
            this.f93048a = dVar;
            this.f93049b = dVar.f93056c ? null : new boolean[a.this.f93038h];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f93054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f93055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f93056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f93057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f93058e;

        /* synthetic */ d(a aVar, String str, CallableC0991a callableC0991a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f93038h) {
                m(strArr);
                throw null;
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f93055b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    m(strArr);
                    throw null;
                }
            }
        }

        public File j(int i10) {
            return new File(a.this.f93031a, this.f93054a + "" + i10);
        }

        public File k(int i10) {
            return new File(a.this.f93031a, this.f93054a + "" + i10 + ".tmp");
        }

        public String l() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f93055b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f93054a = str;
            this.f93055b = new long[a.this.f93038h];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class e implements Closeable, AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f93060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f93061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private File[] f93062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InputStream[] f93063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long[] f93064e;

        /* synthetic */ e(a aVar, String str, long j10, File[] fileArr, InputStream[] inputStreamArr, long[] jArr, CallableC0991a callableC0991a) {
            this(str, j10, fileArr, inputStreamArr, jArr);
        }

        public c a() throws IOException {
            return a.this.y(this.f93060a, this.f93061b);
        }

        public File b(int i10) {
            return this.f93062c[i10];
        }

        public InputStream c(int i10) {
            return this.f93063d[i10];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f93063d) {
                com.nostra13.universalimageloader.cache.disc.impl.ext.d.a(inputStream);
            }
        }

        public long d(int i10) {
            return this.f93064e[i10];
        }

        public String getString(int i10) throws IOException {
            return a.K(this.f93063d[i10]);
        }

        private e(String str, long j10, File[] fileArr, InputStream[] inputStreamArr, long[] jArr) {
            this.f93060a = str;
            this.f93061b = j10;
            this.f93062c = fileArr;
            this.f93063d = inputStreamArr;
            this.f93064e = jArr;
        }
    }

    private a(File file, int i10, int i11, long j10, int i12) {
        this.f93031a = file;
        this.f93035e = i10;
        this.f93032b = new File(file, "journal");
        this.f93033c = new File(file, "journal.tmp");
        this.f93034d = new File(file, "journal.bkp");
        this.f93038h = i11;
        this.f93036f = j10;
        this.f93037g = i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String K(InputStream inputStream) throws IOException {
        return com.nostra13.universalimageloader.cache.disc.impl.ext.d.c(new InputStreamReader(inputStream, com.nostra13.universalimageloader.cache.disc.impl.ext.d.f93086b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean L() {
        int i10 = this.f93043m;
        return i10 >= 2000 && i10 >= this.f93042l.size();
    }

    public static a N(File file, int i10, int i11, long j10, int i12) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("maxFileCount <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                W(file2, file3, false);
            }
        }
        a aVar = new a(file, i10, i11, j10, i12);
        if (aVar.f93032b.exists()) {
            try {
                aVar.Q();
                aVar.P();
                aVar.f93041k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(aVar.f93032b, true), com.nostra13.universalimageloader.cache.disc.impl.ext.d.f93085a));
                return aVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                aVar.u();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i10, i11, j10, i12);
        aVar2.T();
        return aVar2;
    }

    private void P() throws IOException {
        v(this.f93033c);
        Iterator<d> it = this.f93042l.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i10 = 0;
            if (next.f93057d == null) {
                while (i10 < this.f93038h) {
                    this.f93039i += next.f93055b[i10];
                    this.f93040j++;
                    i10++;
                }
            } else {
                next.f93057d = null;
                while (i10 < this.f93038h) {
                    v(next.j(i10));
                    v(next.k(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    private void Q() throws IOException {
        com.nostra13.universalimageloader.cache.disc.impl.ext.c cVar = new com.nostra13.universalimageloader.cache.disc.impl.ext.c(new FileInputStream(this.f93032b), 8192, com.nostra13.universalimageloader.cache.disc.impl.ext.d.f93085a);
        try {
            String strC = cVar.c();
            String strC2 = cVar.c();
            String strC3 = cVar.c();
            String strC4 = cVar.c();
            String strC5 = cVar.c();
            if (!"libcore.io.DiskLruCache".equals(strC) || !"1".equals(strC2) || !Integer.toString(this.f93035e).equals(strC3) || !Integer.toString(this.f93038h).equals(strC4) || !"".equals(strC5)) {
                throw new IOException("unexpected journal header: [" + strC + ", " + strC2 + ", " + strC4 + ", " + strC5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    R(cVar.c());
                    i10++;
                } catch (EOFException unused) {
                    this.f93043m = i10 - this.f93042l.size();
                    com.nostra13.universalimageloader.cache.disc.impl.ext.d.a(cVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.nostra13.universalimageloader.cache.disc.impl.ext.d.a(cVar);
            throw th;
        }
    }

    private void R(String str) throws IOException {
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
                this.f93042l.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = this.f93042l.get(strSubstring);
        CallableC0991a callableC0991a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0991a);
            this.f93042l.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f93056c = true;
            dVar.f93057d = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f93057d = new c(this, dVar, callableC0991a);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void T() throws IOException {
        try {
            Writer writer = this.f93041k;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f93033c), com.nostra13.universalimageloader.cache.disc.impl.ext.d.f93085a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f93035e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f93038h));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f93042l.values()) {
                    if (dVar.f93057d != null) {
                        bufferedWriter.write("DIRTY " + dVar.f93054a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f93054a + dVar.l() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.f93032b.exists()) {
                    W(this.f93032b, this.f93034d, true);
                }
                W(this.f93033c, this.f93032b, false);
                this.f93034d.delete();
                this.f93041k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f93032b, true), com.nostra13.universalimageloader.cache.disc.impl.ext.d.f93085a));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void W(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            v(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() throws IOException {
        while (this.f93040j > this.f93037g) {
            V(this.f93042l.entrySet().iterator().next().getKey());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() throws IOException {
        while (this.f93039i > this.f93036f) {
            V(this.f93042l.entrySet().iterator().next().getKey());
        }
    }

    private void c0(String str) {
        if (!f93027w.matcher(str).matches()) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("keys must match regex [a-z0-9_-]{1,64}: \"", str, "\""));
        }
    }

    private void r() {
        if (this.f93041k == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void t(c cVar, boolean z10) throws IOException {
        d dVar = cVar.f93048a;
        if (dVar.f93057d != cVar) {
            throw new IllegalStateException();
        }
        if (z10 && !dVar.f93056c) {
            for (int i10 = 0; i10 < this.f93038h; i10++) {
                if (!cVar.f93049b[i10]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!dVar.k(i10).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f93038h; i11++) {
            File fileK = dVar.k(i11);
            if (!z10) {
                v(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i11);
                fileK.renameTo(fileJ);
                long j10 = dVar.f93055b[i11];
                long length = fileJ.length();
                dVar.f93055b[i11] = length;
                this.f93039i = (this.f93039i - j10) + length;
                this.f93040j++;
            }
        }
        this.f93043m++;
        dVar.f93057d = null;
        if (dVar.f93056c || z10) {
            dVar.f93056c = true;
            this.f93041k.write("CLEAN " + dVar.f93054a + dVar.l() + '\n');
            if (z10) {
                long j11 = this.f93044n;
                this.f93044n = 1 + j11;
                dVar.f93058e = j11;
            }
        } else {
            this.f93042l.remove(dVar.f93054a);
            this.f93041k.write("REMOVE " + dVar.f93054a + '\n');
        }
        this.f93041k.flush();
        if (this.f93039i > this.f93036f || this.f93040j > this.f93037g || L()) {
            this.f93045o.submit(this.f93046p);
        }
    }

    private static void v(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized c y(String str, long j10) throws IOException {
        r();
        c0(str);
        d dVar = this.f93042l.get(str);
        CallableC0991a callableC0991a = null;
        if (j10 != -1 && (dVar == null || dVar.f93058e != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0991a);
            this.f93042l.put(str, dVar);
        } else if (dVar.f93057d != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0991a);
        dVar.f93057d = cVar;
        this.f93041k.write("DIRTY " + str + '\n');
        this.f93041k.flush();
        return cVar;
    }

    public synchronized e A(String str) throws Throwable {
        Throwable th;
        InputStream inputStream;
        try {
            r();
            c0(str);
            d dVar = this.f93042l.get(str);
            if (dVar == null) {
                return null;
            }
            if (!dVar.f93056c) {
                return null;
            }
            int i10 = this.f93038h;
            File[] fileArr = new File[i10];
            InputStream[] inputStreamArr = new InputStream[i10];
            for (int i11 = 0; i11 < this.f93038h; i11++) {
                try {
                    try {
                        try {
                            File fileJ = dVar.j(i11);
                            fileArr[i11] = fileJ;
                            inputStreamArr[i11] = new FileInputStream(fileJ);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException unused) {
                        for (int i12 = 0; i12 < this.f93038h && (inputStream = inputStreamArr[i12]) != null; i12++) {
                            com.nostra13.universalimageloader.cache.disc.impl.ext.d.a(inputStream);
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            }
            this.f93043m++;
            this.f93041k.append((CharSequence) ("READ " + str + '\n'));
            if (L()) {
                this.f93045o.submit(this.f93046p);
            }
            return new e(this, str, dVar.f93058e, fileArr, inputStreamArr, dVar.f93055b, null);
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    public File C() {
        return this.f93031a;
    }

    public synchronized int D() {
        return this.f93037g;
    }

    public synchronized long H() {
        return this.f93036f;
    }

    public synchronized boolean V(String str) throws IOException {
        try {
            r();
            c0(str);
            d dVar = this.f93042l.get(str);
            if (dVar != null && dVar.f93057d == null) {
                for (int i10 = 0; i10 < this.f93038h; i10++) {
                    File fileJ = dVar.j(i10);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f93039i -= dVar.f93055b[i10];
                    this.f93040j--;
                    dVar.f93055b[i10] = 0;
                }
                this.f93043m++;
                this.f93041k.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f93042l.remove(str);
                if (L()) {
                    this.f93045o.submit(this.f93046p);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    public synchronized void Z(long j10) {
        this.f93036f = j10;
        this.f93045o.submit(this.f93046p);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f93041k == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f93042l.values());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                d dVar = (d) obj;
                if (dVar.f93057d != null) {
                    dVar.f93057d.a();
                }
            }
            b0();
            a0();
            this.f93041k.close();
            this.f93041k = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        r();
        b0();
        a0();
        this.f93041k.flush();
    }

    public synchronized boolean isClosed() {
        return this.f93041k == null;
    }

    public synchronized long size() {
        return this.f93039i;
    }

    public void u() throws IOException {
        close();
        com.nostra13.universalimageloader.cache.disc.impl.ext.d.b(this.f93031a);
    }

    public c x(String str) throws IOException {
        return y(str, -1L);
    }

    public synchronized long z() {
        return this.f93040j;
    }
}
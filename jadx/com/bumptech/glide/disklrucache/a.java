package com.bumptech.glide.disklrucache;

import android.annotation.TargetApi;
import android.os.StrictMode;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.j;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final long f74719t = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f74724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f74725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f74726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f74727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f74728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f74729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f74730g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f74732i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f74734k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String f74715p = "journal.tmp";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final String f74716q = "journal.bkp";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f74717r = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f74718s = "1";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f74720u = "CLEAN";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f74721v = "DIRTY";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f74722w = "REMOVE";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f74723x = "READ";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f74714o = "journal";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f74731h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashMap<String, d> f74733j = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f74735l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ThreadPoolExecutor f74736m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Callable<Void> f74737n = new CallableC0781a();

    /* JADX INFO: renamed from: com.bumptech.glide.disklrucache.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.java */
    class CallableC0781a implements Callable<Void> {
        CallableC0781a() {
        }

        public Void a() throws Exception {
            synchronized (a.this) {
                try {
                    if (a.this.f74732i == null) {
                        return null;
                    }
                    a.this.W();
                    if (a.this.H()) {
                        a.this.Q();
                        a.this.f74734k = 0;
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
    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        b(CallableC0781a callableC0781a) {
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f74739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f74740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f74741c;

        /* synthetic */ c(a aVar, d dVar, CallableC0781a callableC0781a) {
            this(dVar);
        }

        private InputStream h(int i10) throws IOException {
            synchronized (a.this) {
                if (this.f74739a.f74748f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f74739a.f74747e) {
                    return null;
                }
                try {
                    return new FileInputStream(this.f74739a.f74745c[i10]);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        public void a() throws IOException {
            a.this.r(this, false);
        }

        public void b() {
            if (this.f74741c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() throws IOException {
            a.this.r(this, true);
            this.f74741c = true;
        }

        public File f(int i10) throws IOException {
            File file;
            synchronized (a.this) {
                try {
                    if (this.f74739a.f74748f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f74739a.f74747e) {
                        this.f74740b[i10] = true;
                    }
                    file = this.f74739a.f74746d[i10];
                    if (!a.this.f74724a.exists()) {
                        a.this.f74724a.mkdirs();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return file;
        }

        public String g(int i10) throws IOException {
            InputStream inputStreamH = h(i10);
            if (inputStreamH != null) {
                return a.D(inputStreamH);
            }
            return null;
        }

        public void i(int i10, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(f(i10)), com.bumptech.glide.disklrucache.c.f74765b);
                try {
                    outputStreamWriter2.write(str);
                    com.bumptech.glide.disklrucache.c.a(outputStreamWriter2);
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    com.bumptech.glide.disklrucache.c.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private c(d dVar) {
            this.f74739a = dVar;
            this.f74740b = dVar.f74747e ? null : new boolean[a.this.f74730g];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f74743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f74744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f74745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f74746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f74747e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f74748f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f74749g;

        /* synthetic */ d(a aVar, String str, CallableC0781a callableC0781a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f74730g) {
                m(strArr);
                throw null;
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f74744b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    m(strArr);
                    throw null;
                }
            }
        }

        public File j(int i10) {
            return this.f74745c[i10];
        }

        public File k(int i10) {
            return this.f74746d[i10];
        }

        public String l() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f74744b) {
                sb2.append(StringUtil.SPACE);
                sb2.append(j10);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f74743a = str;
            this.f74744b = new long[a.this.f74730g];
            this.f74745c = new File[a.this.f74730g];
            this.f74746d = new File[a.this.f74730g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append(j.f116242a);
            int length = sb2.length();
            for (int i10 = 0; i10 < a.this.f74730g; i10++) {
                sb2.append(i10);
                this.f74745c[i10] = new File(a.this.f74724a, sb2.toString());
                sb2.append(".tmp");
                this.f74746d[i10] = new File(a.this.f74724a, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f74751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f74752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f74753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f74754d;

        /* synthetic */ e(a aVar, String str, long j10, File[] fileArr, long[] jArr, CallableC0781a callableC0781a) {
            this(str, j10, fileArr, jArr);
        }

        public c a() throws IOException {
            return a.this.x(this.f74751a, this.f74752b);
        }

        public File b(int i10) {
            return this.f74754d[i10];
        }

        public long c(int i10) {
            return this.f74753c[i10];
        }

        public String d(int i10) throws IOException {
            return a.D(new FileInputStream(this.f74754d[i10]));
        }

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f74751a = str;
            this.f74752b = j10;
            this.f74754d = fileArr;
            this.f74753c = jArr;
        }
    }

    private a(File file, int i10, int i11, long j10) {
        this.f74724a = file;
        this.f74728e = i10;
        this.f74725b = new File(file, "journal");
        this.f74726c = new File(file, "journal.tmp");
        this.f74727d = new File(file, "journal.bkp");
        this.f74730g = i11;
        this.f74729f = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String D(InputStream inputStream) throws IOException {
        return com.bumptech.glide.disklrucache.c.c(new InputStreamReader(inputStream, com.bumptech.glide.disklrucache.c.f74765b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H() {
        int i10 = this.f74734k;
        return i10 >= 2000 && i10 >= this.f74733j.size();
    }

    public static a K(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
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
                T(file2, file3, false);
            }
        }
        a aVar = new a(file, i10, i11, j10);
        if (aVar.f74725b.exists()) {
            try {
                aVar.N();
                aVar.L();
                return aVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                aVar.t();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i10, i11, j10);
        aVar2.Q();
        return aVar2;
    }

    private void L() throws IOException {
        u(this.f74726c);
        Iterator<d> it = this.f74733j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i10 = 0;
            if (next.f74748f == null) {
                while (i10 < this.f74730g) {
                    this.f74731h += next.f74744b[i10];
                    i10++;
                }
            } else {
                next.f74748f = null;
                while (i10 < this.f74730g) {
                    u(next.f74745c[i10]);
                    u(next.f74746d[i10]);
                    i10++;
                }
                it.remove();
            }
        }
    }

    private void N() throws IOException {
        com.bumptech.glide.disklrucache.b bVar = new com.bumptech.glide.disklrucache.b(new FileInputStream(this.f74725b), 8192, com.bumptech.glide.disklrucache.c.f74764a);
        try {
            String strD = bVar.d();
            String strD2 = bVar.d();
            String strD3 = bVar.d();
            String strD4 = bVar.d();
            String strD5 = bVar.d();
            if (!"libcore.io.DiskLruCache".equals(strD) || !"1".equals(strD2) || !Integer.toString(this.f74728e).equals(strD3) || !Integer.toString(this.f74730g).equals(strD4) || !"".equals(strD5)) {
                throw new IOException("unexpected journal header: [" + strD + ", " + strD2 + ", " + strD4 + ", " + strD5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    P(bVar.d());
                    i10++;
                } catch (EOFException unused) {
                    this.f74734k = i10 - this.f74733j.size();
                    if (bVar.c()) {
                        Q();
                    } else {
                        this.f74732i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f74725b, true), com.bumptech.glide.disklrucache.c.f74764a));
                    }
                    com.bumptech.glide.disklrucache.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bumptech.glide.disklrucache.c.a(bVar);
            throw th;
        }
    }

    private void P(String str) throws IOException {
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
                this.f74733j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = this.f74733j.get(strSubstring);
        CallableC0781a callableC0781a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0781a);
            this.f74733j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f74747e = true;
            dVar.f74748f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f74748f = new c(this, dVar, callableC0781a);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Q() throws IOException {
        try {
            Writer writer = this.f74732i;
            if (writer != null) {
                p(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f74726c), com.bumptech.glide.disklrucache.c.f74764a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f74728e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f74730g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f74733j.values()) {
                    if (dVar.f74748f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f74743a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f74743a + dVar.l() + '\n');
                    }
                }
                p(bufferedWriter);
                if (this.f74725b.exists()) {
                    T(this.f74725b, this.f74727d, true);
                }
                T(this.f74726c, this.f74725b, false);
                this.f74727d.delete();
                this.f74732i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f74725b, true), com.bumptech.glide.disklrucache.c.f74764a));
            } catch (Throwable th) {
                p(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void T(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            u(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() throws IOException {
        while (this.f74731h > this.f74729f) {
            R(this.f74733j.entrySet().iterator().next().getKey());
        }
    }

    private void o() {
        if (this.f74732i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @TargetApi(26)
    private static void p(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void r(c cVar, boolean z10) throws IOException {
        d dVar = cVar.f74739a;
        if (dVar.f74748f != cVar) {
            throw new IllegalStateException();
        }
        if (z10 && !dVar.f74747e) {
            for (int i10 = 0; i10 < this.f74730g; i10++) {
                if (!cVar.f74740b[i10]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!dVar.f74746d[i10].exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f74730g; i11++) {
            File file = dVar.f74746d[i11];
            if (!z10) {
                u(file);
            } else if (file.exists()) {
                File file2 = dVar.f74745c[i11];
                file.renameTo(file2);
                long j10 = dVar.f74744b[i11];
                long length = file2.length();
                dVar.f74744b[i11] = length;
                this.f74731h = (this.f74731h - j10) + length;
            }
        }
        this.f74734k++;
        dVar.f74748f = null;
        if (dVar.f74747e || z10) {
            dVar.f74747e = true;
            this.f74732i.append((CharSequence) "CLEAN");
            this.f74732i.append(StringUtil.SPACE);
            this.f74732i.append((CharSequence) dVar.f74743a);
            this.f74732i.append((CharSequence) dVar.l());
            this.f74732i.append('\n');
            if (z10) {
                long j11 = this.f74735l;
                this.f74735l = 1 + j11;
                dVar.f74749g = j11;
            }
        } else {
            this.f74733j.remove(dVar.f74743a);
            this.f74732i.append((CharSequence) "REMOVE");
            this.f74732i.append(StringUtil.SPACE);
            this.f74732i.append((CharSequence) dVar.f74743a);
            this.f74732i.append('\n');
        }
        y(this.f74732i);
        if (this.f74731h > this.f74729f || H()) {
            this.f74736m.submit(this.f74737n);
        }
    }

    private static void u(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized c x(String str, long j10) throws IOException {
        o();
        d dVar = this.f74733j.get(str);
        CallableC0781a callableC0781a = null;
        if (j10 != -1 && (dVar == null || dVar.f74749g != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0781a);
            this.f74733j.put(str, dVar);
        } else if (dVar.f74748f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0781a);
        dVar.f74748f = cVar;
        this.f74732i.append((CharSequence) "DIRTY");
        this.f74732i.append(StringUtil.SPACE);
        this.f74732i.append((CharSequence) str);
        this.f74732i.append('\n');
        y(this.f74732i);
        return cVar;
    }

    @TargetApi(26)
    private static void y(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public File A() {
        return this.f74724a;
    }

    public synchronized long C() {
        return this.f74729f;
    }

    public synchronized boolean R(String str) throws IOException {
        try {
            o();
            d dVar = this.f74733j.get(str);
            if (dVar != null && dVar.f74748f == null) {
                for (int i10 = 0; i10 < this.f74730g; i10++) {
                    File file = dVar.f74745c[i10];
                    if (file.exists() && !file.delete()) {
                        throw new IOException("failed to delete " + file);
                    }
                    this.f74731h -= dVar.f74744b[i10];
                    dVar.f74744b[i10] = 0;
                }
                this.f74734k++;
                this.f74732i.append((CharSequence) "REMOVE");
                this.f74732i.append(StringUtil.SPACE);
                this.f74732i.append((CharSequence) str);
                this.f74732i.append('\n');
                this.f74733j.remove(str);
                if (H()) {
                    this.f74736m.submit(this.f74737n);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    public synchronized void V(long j10) {
        this.f74729f = j10;
        this.f74736m.submit(this.f74737n);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f74732i == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f74733j.values());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                d dVar = (d) obj;
                if (dVar.f74748f != null) {
                    dVar.f74748f.a();
                }
            }
            W();
            p(this.f74732i);
            this.f74732i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        o();
        W();
        y(this.f74732i);
    }

    public synchronized boolean isClosed() {
        return this.f74732i == null;
    }

    public synchronized long size() {
        return this.f74731h;
    }

    public void t() throws IOException {
        close();
        com.bumptech.glide.disklrucache.c.b(this.f74724a);
    }

    public c v(String str) throws IOException {
        return x(str, -1L);
    }

    public synchronized e z(String str) throws Throwable {
        Throwable th;
        try {
            try {
                o();
                d dVar = this.f74733j.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f74747e) {
                    return null;
                }
                for (File file : dVar.f74745c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                this.f74734k++;
                this.f74732i.append((CharSequence) "READ");
                this.f74732i.append(StringUtil.SPACE);
                this.f74732i.append((CharSequence) str);
                this.f74732i.append('\n');
                if (H()) {
                    this.f74736m.submit(this.f74737n);
                }
                return new e(this, str, dVar.f74749g, dVar.f74745c, dVar.f74744b, null);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }
}
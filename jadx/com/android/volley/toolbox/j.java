package com.android.volley.toolbox;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.m1;
import androidx.compose.material3.ob;
import androidx.compose.runtime.snapshots.p0;
import com.android.volley.e;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DiskBasedCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements com.android.volley.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f72683e = 5242880;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m1
    static final float f72684f = 0.9f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f72685g = 538247942;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, b> f72686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f72687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f72688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f72689d;

    /* JADX INFO: compiled from: DiskBasedCache.java */
    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f72690a;

        a(File file) {
            this.f72690a = file;
        }

        @Override // com.android.volley.toolbox.j.d
        public File get() {
            return this.f72690a;
        }
    }

    /* JADX INFO: compiled from: DiskBasedCache.java */
    public interface d {
        File get();
    }

    public j(File file, int i10) {
        this.f72686a = new LinkedHashMap(16, 0.75f, true);
        this.f72687b = 0L;
        this.f72688c = new a(file);
        this.f72689d = i10;
    }

    private String g(String str) {
        int length = str.length() / 2;
        StringBuilder sbA = ob.a(String.valueOf(str.substring(0, length).hashCode()));
        sbA.append(String.valueOf(str.substring(length).hashCode()));
        return sbA.toString();
    }

    private void h() {
        if (this.f72688c.get().exists()) {
            return;
        }
        com.android.volley.t.b("Re-initializing cache after external clearing.", new Object[0]);
        this.f72686a.clear();
        this.f72687b = 0L;
        b();
    }

    private void i() {
        if (this.f72687b < this.f72689d) {
            return;
        }
        int i10 = 0;
        if (com.android.volley.t.f72611b) {
            com.android.volley.t.f("Pruning old cache entries.", new Object[0]);
        }
        long j10 = this.f72687b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, b>> it = this.f72686a.entrySet().iterator();
        while (it.hasNext()) {
            b value = it.next().getValue();
            if (f(value.f72693b).delete()) {
                this.f72687b -= value.f72692a;
            } else {
                String str = value.f72693b;
                com.android.volley.t.b("Could not delete cache entry for key=%s, filename=%s", str, g(str));
            }
            it.remove();
            i10++;
            if (this.f72687b < this.f72689d * f72684f) {
                break;
            }
        }
        if (com.android.volley.t.f72611b) {
            com.android.volley.t.f("pruned %d files, %d bytes, %d ms", Integer.valueOf(i10), Long.valueOf(this.f72687b - j10), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    private void j(String str, b bVar) {
        if (this.f72686a.containsKey(str)) {
            this.f72687b = (bVar.f72692a - this.f72686a.get(str).f72692a) + this.f72687b;
        } else {
            this.f72687b += bVar.f72692a;
        }
        this.f72686a.put(str, bVar);
    }

    private static int k(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        if (i10 != -1) {
            return i10;
        }
        throw new EOFException();
    }

    static List<com.android.volley.i> l(c cVar) throws IOException {
        int iM = m(cVar);
        if (iM < 0) {
            throw new IOException(android.support.v4.media.a.a("readHeaderList size=", iM));
        }
        List<com.android.volley.i> arrayList = iM == 0 ? Collections.EMPTY_LIST : new ArrayList<>();
        for (int i10 = 0; i10 < iM; i10++) {
            arrayList.add(new com.android.volley.i(o(cVar).intern(), o(cVar).intern()));
        }
        return arrayList;
    }

    static int m(InputStream inputStream) throws IOException {
        return (k(inputStream) << 24) | k(inputStream) | (k(inputStream) << 8) | (k(inputStream) << 16);
    }

    static long n(InputStream inputStream) throws IOException {
        return (((long) k(inputStream)) & 255) | ((((long) k(inputStream)) & 255) << 8) | ((((long) k(inputStream)) & 255) << 16) | ((((long) k(inputStream)) & 255) << 24) | ((((long) k(inputStream)) & 255) << 32) | ((((long) k(inputStream)) & 255) << 40) | ((((long) k(inputStream)) & 255) << 48) | ((255 & ((long) k(inputStream))) << 56);
    }

    static String o(c cVar) throws IOException {
        return new String(q(cVar, n(cVar)), "UTF-8");
    }

    private void p(String str) {
        b bVarRemove = this.f72686a.remove(str);
        if (bVarRemove != null) {
            this.f72687b -= bVarRemove.f72692a;
        }
    }

    @m1
    static byte[] q(c cVar, long j10) throws IOException {
        long jB = cVar.b();
        if (j10 >= 0 && j10 <= jB) {
            int i10 = (int) j10;
            if (i10 == j10) {
                byte[] bArr = new byte[i10];
                new DataInputStream(cVar).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sbA = p0.a("streamToBytes length=", j10, ", maxLength=");
        sbA.append(jB);
        throw new IOException(sbA.toString());
    }

    static void r(List<com.android.volley.i> list, OutputStream outputStream) throws IOException {
        if (list == null) {
            s(outputStream, 0);
            return;
        }
        s(outputStream, list.size());
        for (com.android.volley.i iVar : list) {
            u(outputStream, iVar.a());
            u(outputStream, iVar.b());
        }
    }

    static void s(OutputStream outputStream, int i10) throws IOException {
        outputStream.write(i10 & 255);
        outputStream.write((i10 >> 8) & 255);
        outputStream.write((i10 >> 16) & 255);
        outputStream.write((i10 >> 24) & 255);
    }

    static void t(OutputStream outputStream, long j10) throws IOException {
        outputStream.write((byte) j10);
        outputStream.write((byte) (j10 >>> 8));
        outputStream.write((byte) (j10 >>> 16));
        outputStream.write((byte) (j10 >>> 24));
        outputStream.write((byte) (j10 >>> 32));
        outputStream.write((byte) (j10 >>> 40));
        outputStream.write((byte) (j10 >>> 48));
        outputStream.write((byte) (j10 >>> 56));
    }

    static void u(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        t(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    @Override // com.android.volley.e
    public synchronized void a(String str, boolean z10) {
        try {
            e.a aVar = get(str);
            if (aVar != null) {
                aVar.f72541f = 0L;
                if (z10) {
                    aVar.f72540e = 0L;
                }
                c(str, aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.android.volley.e
    public synchronized void b() {
        long length;
        c cVar;
        File file = this.f72688c.get();
        if (!file.exists()) {
            if (!file.mkdirs()) {
                com.android.volley.t.c("Unable to create cache dir %s", file.getAbsolutePath());
            }
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            try {
                length = file2.length();
                cVar = new c(new BufferedInputStream(d(file2)), length);
            } catch (IOException unused) {
                file2.delete();
            }
            try {
                b bVarB = b.b(cVar);
                bVarB.f72692a = length;
                j(bVarB.f72693b, bVarB);
                cVar.close();
            } catch (Throwable th) {
                cVar.close();
                throw th;
            }
        }
    }

    @Override // com.android.volley.e
    public synchronized void c(String str, e.a aVar) {
        BufferedOutputStream bufferedOutputStream;
        b bVar;
        long length = this.f72687b + ((long) aVar.f72536a.length);
        int i10 = this.f72689d;
        if (length <= i10 || r2.length <= i10 * f72684f) {
            File fileF = f(str);
            try {
                bufferedOutputStream = new BufferedOutputStream(e(fileF));
                bVar = new b(str, aVar);
            } catch (IOException unused) {
                if (!fileF.delete()) {
                    com.android.volley.t.b("Could not clean up file %s", fileF.getAbsolutePath());
                }
                h();
            }
            if (!bVar.d(bufferedOutputStream)) {
                bufferedOutputStream.close();
                com.android.volley.t.b("Failed to write header for %s", fileF.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(aVar.f72536a);
            bufferedOutputStream.close();
            bVar.f72692a = fileF.length();
            j(str, bVar);
            i();
        }
    }

    @Override // com.android.volley.e
    public synchronized void clear() {
        try {
            File[] fileArrListFiles = this.f72688c.get().listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
            this.f72686a.clear();
            this.f72687b = 0L;
            com.android.volley.t.b("Cache cleared.", new Object[0]);
        } catch (Throwable th) {
            throw th;
        }
    }

    @m1
    InputStream d(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }

    @m1
    OutputStream e(File file) throws FileNotFoundException {
        return new FileOutputStream(file);
    }

    public File f(String str) {
        return new File(this.f72688c.get(), g(str));
    }

    @Override // com.android.volley.e
    public synchronized e.a get(String str) {
        b bVar = this.f72686a.get(str);
        if (bVar == null) {
            return null;
        }
        File fileF = f(str);
        try {
            c cVar = new c(new BufferedInputStream(d(fileF)), fileF.length());
            try {
                b bVarB = b.b(cVar);
                if (TextUtils.equals(str, bVarB.f72693b)) {
                    return bVar.c(q(cVar, cVar.b()));
                }
                com.android.volley.t.b("%s: key=%s, found=%s", fileF.getAbsolutePath(), str, bVarB.f72693b);
                p(str);
                return null;
            } finally {
                cVar.close();
            }
        } catch (IOException e10) {
            com.android.volley.t.b("%s: %s", fileF.getAbsolutePath(), e10.toString());
            remove(str);
            return null;
        }
    }

    @Override // com.android.volley.e
    public synchronized void remove(String str) {
        boolean zDelete = f(str).delete();
        p(str);
        if (!zDelete) {
            com.android.volley.t.b("Could not delete cache entry for key=%s, filename=%s", str, g(str));
        }
    }

    /* JADX INFO: compiled from: DiskBasedCache.java */
    @m1
    static class c extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f72700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f72701b;

        c(InputStream inputStream, long j10) {
            super(inputStream);
            this.f72700a = j10;
        }

        @m1
        long a() {
            return this.f72701b;
        }

        long b() {
            return this.f72700a - this.f72701b;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i10 = super.read();
            if (i10 != -1) {
                this.f72701b++;
            }
            return i10;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = super.read(bArr, i10, i11);
            if (i12 != -1) {
                this.f72701b += (long) i12;
            }
            return i12;
        }
    }

    public j(d dVar, int i10) {
        this.f72686a = new LinkedHashMap(16, 0.75f, true);
        this.f72687b = 0L;
        this.f72688c = dVar;
        this.f72689d = i10;
    }

    /* JADX INFO: compiled from: DiskBasedCache.java */
    @m1
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f72692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f72693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f72694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f72695d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f72696e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final long f72697f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final long f72698g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final List<com.android.volley.i> f72699h;

        private b(String str, String str2, long j10, long j11, long j12, long j13, List<com.android.volley.i> list) {
            this.f72693b = str;
            this.f72694c = "".equals(str2) ? null : str2;
            this.f72695d = j10;
            this.f72696e = j11;
            this.f72697f = j12;
            this.f72698g = j13;
            this.f72699h = list;
        }

        private static List<com.android.volley.i> a(e.a aVar) {
            List<com.android.volley.i> list = aVar.f72543h;
            return list != null ? list : m.i(aVar.f72542g);
        }

        static b b(c cVar) throws IOException {
            if (j.m(cVar) == j.f72685g) {
                return new b(j.o(cVar), j.o(cVar), j.n(cVar), j.n(cVar), j.n(cVar), j.n(cVar), j.l(cVar));
            }
            throw new IOException();
        }

        e.a c(byte[] bArr) {
            e.a aVar = new e.a();
            aVar.f72536a = bArr;
            aVar.f72537b = this.f72694c;
            aVar.f72538c = this.f72695d;
            aVar.f72539d = this.f72696e;
            aVar.f72540e = this.f72697f;
            aVar.f72541f = this.f72698g;
            aVar.f72542g = m.j(this.f72699h);
            aVar.f72543h = Collections.unmodifiableList(this.f72699h);
            return aVar;
        }

        boolean d(OutputStream outputStream) {
            try {
                j.s(outputStream, j.f72685g);
                j.u(outputStream, this.f72693b);
                String str = this.f72694c;
                if (str == null) {
                    str = "";
                }
                j.u(outputStream, str);
                j.t(outputStream, this.f72695d);
                j.t(outputStream, this.f72696e);
                j.t(outputStream, this.f72697f);
                j.t(outputStream, this.f72698g);
                j.r(this.f72699h, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e10) {
                com.android.volley.t.b("%s", e10.toString());
                return false;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        b(String str, e.a aVar) {
            String str2 = aVar.f72537b;
            long j10 = aVar.f72538c;
            long j11 = aVar.f72539d;
            long j12 = aVar.f72540e;
            long j13 = aVar.f72541f;
            List<com.android.volley.i> list = aVar.f72543h;
            this(str, str2, j10, j11, j12, j13, list == null ? m.i(aVar.f72542g) : list);
        }
    }

    public j(File file) {
        this(file, f72683e);
    }

    public j(d dVar) {
        this(dVar, f72683e);
    }
}
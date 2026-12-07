package org.apache.commons.io.input;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: Tailer.java */
/* JADX INFO: loaded from: classes7.dex */
public class t implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f116208h = 1000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f116209i = "r";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f116210j = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f116211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f116212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f116213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f116214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f116215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f116216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f116217g;

    public t(File file, u uVar) {
        this(file, uVar, 1000L, false);
    }

    public static t a(File file, u uVar) {
        return d(file, uVar, 1000L, false, 4096);
    }

    public static t b(File file, u uVar, long j10) {
        return d(file, uVar, j10, false, 4096);
    }

    public static t c(File file, u uVar, long j10, boolean z10) {
        return d(file, uVar, j10, z10, 4096);
    }

    public static t d(File file, u uVar, long j10, boolean z10, int i10) {
        t tVar = new t(file, uVar, j10, z10, false, i10);
        Thread thread = new Thread(tVar);
        thread.setDaemon(true);
        thread.start();
        return tVar;
    }

    public static t e(File file, u uVar, long j10, boolean z10, boolean z11) {
        return f(file, uVar, j10, z10, z11, 4096);
    }

    public static t f(File file, u uVar, long j10, boolean z10, boolean z11, int i10) {
        t tVar = new t(file, uVar, j10, z10, z11, i10);
        Thread thread = new Thread(tVar);
        thread.setDaemon(true);
        thread.start();
        return tVar;
    }

    private long i(RandomAccessFile randomAccessFile) throws IOException {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        long filePointer = randomAccessFile.getFilePointer();
        long filePointer2 = filePointer;
        boolean z10 = false;
        while (this.f116217g && (i10 = randomAccessFile.read(this.f116211a)) != -1) {
            for (int i11 = 0; i11 < i10; i11++) {
                byte b10 = this.f116211a[i11];
                if (b10 == 10) {
                    this.f116215e.getClass();
                    sb2.setLength(0);
                    filePointer = ((long) i11) + filePointer2 + 1;
                    z10 = false;
                } else if (b10 != 13) {
                    if (z10) {
                        this.f116215e.getClass();
                        sb2.setLength(0);
                        filePointer = ((long) i11) + filePointer2 + 1;
                        z10 = false;
                    }
                    sb2.append((char) b10);
                } else {
                    if (z10) {
                        sb2.append('\r');
                    }
                    z10 = true;
                }
            }
            filePointer2 = randomAccessFile.getFilePointer();
        }
        randomAccessFile.seek(filePointer);
        return filePointer;
    }

    public long g() {
        return this.f116213c;
    }

    public File h() {
        return this.f116212b;
    }

    public void j() {
        this.f116217g = false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:80|(1:35)(7:(1:38)|39|(1:41)|60|42|43|(1:87)(5:84|47|48|28|88))|36|39|(0)|60|42|43|(3:82|45|87)(1:86)) */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e A[Catch: all -> 0x0016, Exception -> 0x00ad, TRY_LEAVE, TryCatch #3 {Exception -> 0x00ad, blocks: (B:3:0x0005, B:7:0x000d, B:13:0x0020, B:15:0x0026, B:17:0x002a, B:19:0x0033, B:11:0x0019, B:20:0x003b, B:22:0x003f, B:24:0x004f, B:25:0x0054, B:33:0x0068, B:35:0x0070, B:39:0x008a, B:41:0x008e, B:42:0x0091, B:43:0x0096, B:45:0x009a, B:47:0x009e, B:38:0x007e), top: B:64:0x0005 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        RandomAccessFile randomAccessFile;
        long jI;
        long jCurrentTimeMillis;
        RandomAccessFile randomAccessFile2 = null;
        long jCurrentTimeMillis2 = 0;
        long length = 0;
        while (this.f116217g && randomAccessFile2 == null) {
            try {
                try {
                    try {
                        randomAccessFile2 = new RandomAccessFile(this.f116212b, "r");
                    } catch (FileNotFoundException unused) {
                        this.f116215e.getClass();
                    }
                    if (randomAccessFile2 == null) {
                        try {
                            Thread.sleep(this.f116213c);
                        } catch (InterruptedException unused2) {
                        }
                    } else {
                        length = this.f116214d ? this.f116212b.length() : 0L;
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                        randomAccessFile2.seek(length);
                    }
                } catch (Exception unused3) {
                }
            } catch (Throwable th) {
                th = th;
            }
        }
        while (this.f116217g) {
            boolean zO = org.apache.commons.io.i.O(this.f116212b, jCurrentTimeMillis2);
            long length2 = this.f116212b.length();
            if (length2 < length) {
                this.f116215e.getClass();
                try {
                    randomAccessFile = new RandomAccessFile(this.f116212b, "r");
                    try {
                        try {
                            org.apache.commons.io.m.b(randomAccessFile2);
                            length = 0;
                            randomAccessFile2 = randomAccessFile;
                        } catch (FileNotFoundException unused4) {
                            length = 0;
                            randomAccessFile2 = randomAccessFile;
                            this.f116215e.getClass();
                        }
                    } catch (Exception unused5) {
                        randomAccessFile2 = randomAccessFile;
                        this.f116215e.getClass();
                        org.apache.commons.io.m.b(randomAccessFile2);
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile2 = randomAccessFile;
                        org.apache.commons.io.m.b(randomAccessFile2);
                        throw th;
                    }
                } catch (FileNotFoundException unused6) {
                }
            } else {
                if (length2 > length) {
                    jI = i(randomAccessFile2);
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    if (zO) {
                        randomAccessFile2.seek(0L);
                        jI = i(randomAccessFile2);
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    if (this.f116216f) {
                        org.apache.commons.io.m.b(randomAccessFile2);
                    }
                    Thread.sleep(this.f116213c);
                    if (!this.f116217g && this.f116216f) {
                        randomAccessFile = new RandomAccessFile(this.f116212b, "r");
                        randomAccessFile.seek(length);
                        randomAccessFile2 = randomAccessFile;
                    }
                }
                long j10 = jCurrentTimeMillis;
                length = jI;
                jCurrentTimeMillis2 = j10;
                if (this.f116216f) {
                }
                Thread.sleep(this.f116213c);
                if (!this.f116217g) {
                }
            }
        }
        org.apache.commons.io.m.b(randomAccessFile2);
    }

    public t(File file, u uVar, long j10) {
        this(file, uVar, j10, false);
    }

    public t(File file, u uVar, long j10, boolean z10, boolean z11) {
        this(file, uVar, j10, z10, z11, 4096);
    }

    public t(File file, u uVar, long j10, boolean z10) {
        this(file, uVar, j10, z10, false, 4096);
    }

    public t(File file, u uVar, long j10, boolean z10, int i10) {
        this(file, uVar, j10, z10, false, i10);
    }

    public t(File file, u uVar, long j10, boolean z10, boolean z11, int i10) {
        this.f116217g = true;
        this.f116212b = file;
        this.f116213c = j10;
        this.f116214d = z10;
        this.f116211a = new byte[i10];
        this.f116215e = uVar;
        uVar.getClass();
        this.f116216f = z11;
    }
}
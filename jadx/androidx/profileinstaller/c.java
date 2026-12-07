package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.profileinstaller.i;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DeviceProfileWriter.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final AssetManager f61154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Executor f61155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final i.d f61156c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final File f61158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    private final String f61159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final String f61160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    private final String f61161h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private d[] f61163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private byte[] f61164k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f61162i = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final byte[] f61157d = d();

    @c1({c1.a.LIBRARY})
    public c(@o0 AssetManager assetManager, @o0 Executor executor, @o0 i.d dVar, @o0 String str, @o0 String str2, @o0 String str3, @o0 File file) {
        this.f61154a = assetManager;
        this.f61155b = executor;
        this.f61156c = dVar;
        this.f61159f = str;
        this.f61160g = str2;
        this.f61161h = str3;
        this.f61158e = file;
    }

    @q0
    private c b(d[] dVarArr, byte[] bArr) {
        InputStream inputStreamG;
        try {
            inputStreamG = g(this.f61154a, this.f61161h);
        } catch (FileNotFoundException e10) {
            this.f61156c.a(9, e10);
        } catch (IOException e11) {
            this.f61156c.a(7, e11);
        } catch (IllegalStateException e12) {
            this.f61163j = null;
            this.f61156c.a(8, e12);
        }
        if (inputStreamG == null) {
            if (inputStreamG != null) {
                inputStreamG.close();
            }
            return null;
        }
        try {
            this.f61163j = m.r(inputStreamG, m.p(inputStreamG, m.f61223i), bArr, dVarArr);
            inputStreamG.close();
            return this;
        } catch (Throwable th) {
            try {
                inputStreamG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void c() {
        if (!this.f61162i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    @q0
    private static byte[] d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return o.f61252a;
        }
        switch (i10) {
            case 26:
                return o.f61255d;
            case 27:
                return o.f61254c;
            case 28:
            case 29:
            case 30:
                return o.f61253b;
            default:
                return null;
        }
    }

    @q0
    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f61160g);
        } catch (FileNotFoundException e10) {
            this.f61156c.a(6, e10);
            return null;
        } catch (IOException e11) {
            this.f61156c.a(7, e11);
            return null;
        }
    }

    @q0
    private InputStream g(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f61156c.b(5, null);
            }
            return null;
        }
    }

    @q0
    private d[] i(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        d[] dVarArrX = m.x(inputStream, m.p(inputStream, m.f61222h), this.f61159f);
                        try {
                            inputStream.close();
                            return dVarArrX;
                        } catch (IOException e10) {
                            this.f61156c.a(7, e10);
                            return dVarArrX;
                        }
                    } catch (IOException e11) {
                        this.f61156c.a(7, e11);
                        return null;
                    }
                } catch (IllegalStateException e12) {
                    this.f61156c.a(8, e12);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e13) {
                this.f61156c.a(7, e13);
                inputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f61156c.a(7, e14);
            }
            throw th;
        }
    }

    private static boolean j() {
        return Build.VERSION.SDK_INT >= 31;
    }

    private void k(final int i10, @q0 final Object obj) {
        this.f61155b.execute(new Runnable() { // from class: androidx.profileinstaller.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f61151a.f61156c.a(i10, obj);
            }
        });
    }

    @c1({c1.a.LIBRARY})
    public boolean e() {
        if (this.f61157d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f61158e.exists()) {
            try {
                if (!this.f61158e.createNewFile()) {
                    k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f61158e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f61162i = true;
        return true;
    }

    @c1({c1.a.LIBRARY})
    @o0
    public c h() {
        c cVarB;
        c();
        if (this.f61157d != null) {
            InputStream inputStreamF = f(this.f61154a);
            if (inputStreamF != null) {
                this.f61163j = i(inputStreamF);
            }
            d[] dVarArr = this.f61163j;
            if (dVarArr != null && j() && (cVarB = b(dVarArr, this.f61157d)) != null) {
                return cVarB;
            }
        }
        return this;
    }

    @c1({c1.a.LIBRARY})
    @o0
    public c l() {
        ByteArrayOutputStream byteArrayOutputStream;
        d[] dVarArr = this.f61163j;
        byte[] bArr = this.f61157d;
        if (dVarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byteArrayOutputStream.write(m.f61222h);
                    byteArrayOutputStream.write(bArr);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                this.f61156c.a(7, e10);
            } catch (IllegalStateException e11) {
                this.f61156c.a(8, e11);
            }
            if (!m.C(byteArrayOutputStream, bArr, dVarArr)) {
                this.f61156c.a(5, null);
                this.f61163j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f61164k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f61163j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @c1({c1.a.LIBRARY})
    public boolean m() {
        byte[] bArr = this.f61164k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f61158e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                e.l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                k(1, null);
                                fileLockTryLock.close();
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                return true;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                k(6, e10);
                return false;
            } catch (IOException e11) {
                k(7, e11);
                return false;
            }
        } finally {
            this.f61164k = null;
            this.f61163j = null;
        }
    }
}
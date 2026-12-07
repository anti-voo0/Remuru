package androidx.camera.core;

import android.view.Surface;
import androidx.annotation.c1;
import androidx.camera.core.impl.w1;
import androidx.camera.core.z0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeCloseImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class c3 implements androidx.camera.core.impl.w1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final androidx.camera.core.impl.w1 f4145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private final Surface f4146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private z0.a f4147f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4142a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private int f4143b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f4144c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final z0.a f4148g = new z0.a() { // from class: androidx.camera.core.b3
        @Override // androidx.camera.core.z0.a
        public final void d(c2 c2Var) {
            c3.h(this.f4134a, c2Var);
        }
    };

    public c3(@androidx.annotation.o0 androidx.camera.core.impl.w1 w1Var) {
        this.f4145d = w1Var;
        this.f4146e = w1Var.getSurface();
    }

    public static /* synthetic */ void d(c3 c3Var, w1.a aVar, androidx.camera.core.impl.w1 w1Var) {
        c3Var.getClass();
        aVar.a(c3Var);
    }

    public static /* synthetic */ void h(c3 c3Var, c2 c2Var) {
        z0.a aVar;
        synchronized (c3Var.f4142a) {
            try {
                int i10 = c3Var.f4143b - 1;
                c3Var.f4143b = i10;
                if (c3Var.f4144c && i10 == 0) {
                    c3Var.close();
                }
                aVar = c3Var.f4147f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.d(c2Var);
        }
    }

    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private c2 n(@androidx.annotation.q0 c2 c2Var) {
        if (c2Var == null) {
            return null;
        }
        this.f4143b++;
        e3 e3Var = new e3(c2Var);
        e3Var.a(this.f4148g);
        return e3Var;
    }

    @Override // androidx.camera.core.impl.w1
    public int a() {
        int iA;
        synchronized (this.f4142a) {
            iA = this.f4145d.a();
        }
        return iA;
    }

    @Override // androidx.camera.core.impl.w1
    public int b() {
        int iB;
        synchronized (this.f4142a) {
            iB = this.f4145d.b();
        }
        return iB;
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public c2 c() {
        c2 c2VarN;
        synchronized (this.f4142a) {
            c2VarN = n(this.f4145d.c());
        }
        return c2VarN;
    }

    @Override // androidx.camera.core.impl.w1
    public void close() {
        synchronized (this.f4142a) {
            try {
                Surface surface = this.f4146e;
                if (surface != null) {
                    surface.release();
                }
                this.f4145d.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public c2 e() {
        c2 c2VarN;
        synchronized (this.f4142a) {
            c2VarN = n(this.f4145d.e());
        }
        return c2VarN;
    }

    @Override // androidx.camera.core.impl.w1
    public void f() {
        synchronized (this.f4142a) {
            this.f4145d.f();
        }
    }

    @Override // androidx.camera.core.impl.w1
    public void g(@androidx.annotation.o0 final w1.a aVar, @androidx.annotation.o0 Executor executor) {
        synchronized (this.f4142a) {
            this.f4145d.g(new w1.a() { // from class: androidx.camera.core.a3
                @Override // androidx.camera.core.impl.w1.a
                public final void a(androidx.camera.core.impl.w1 w1Var) {
                    c3.d(this.f4124a, aVar, w1Var);
                }
            }, executor);
        }
    }

    @Override // androidx.camera.core.impl.w1
    public int getHeight() {
        int height;
        synchronized (this.f4142a) {
            height = this.f4145d.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f4142a) {
            surface = this.f4145d.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.w1
    public int getWidth() {
        int width;
        synchronized (this.f4142a) {
            width = this.f4145d.getWidth();
        }
        return width;
    }

    public int i() {
        int iB;
        synchronized (this.f4142a) {
            iB = this.f4145d.b() - this.f4143b;
        }
        return iB;
    }

    @androidx.annotation.o0
    @androidx.annotation.m1
    public androidx.camera.core.impl.w1 j() {
        androidx.camera.core.impl.w1 w1Var;
        synchronized (this.f4142a) {
            w1Var = this.f4145d;
        }
        return w1Var;
    }

    @androidx.annotation.m1
    public boolean k() {
        boolean z10;
        synchronized (this.f4142a) {
            z10 = this.f4144c;
        }
        return z10;
    }

    public void l() {
        synchronized (this.f4142a) {
            try {
                this.f4144c = true;
                this.f4145d.f();
                if (this.f4143b == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(@androidx.annotation.o0 z0.a aVar) {
        synchronized (this.f4142a) {
            this.f4147f = aVar;
        }
    }
}
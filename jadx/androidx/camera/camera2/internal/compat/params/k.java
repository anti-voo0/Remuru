package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import java.util.List;

/* JADX INFO: compiled from: OutputConfigurationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3309b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3310c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3311a;

    /* JADX INFO: compiled from: OutputConfigurationCompat.java */
    interface a {
        void b(int i10);

        void c(@o0 Surface surface);

        void d(@o0 Surface surface);

        List<Surface> e();

        int f();

        int g();

        @q0
        Surface getSurface();

        @q0
        String h();

        void i();

        long j();

        void k(long j10);

        void l(long j10);

        void m(@q0 String str);

        int n();

        long o();

        @q0
        Object p();
    }

    public k(@o0 Surface surface) {
        this(-1, surface);
    }

    @q0
    public static k q(@q0 Object obj) {
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        return new k(i10 >= 33 ? new o((OutputConfiguration) obj) : i10 >= 28 ? n.u((OutputConfiguration) obj) : m.t((OutputConfiguration) obj));
    }

    public void a(@o0 Surface surface) {
        this.f3311a.c(surface);
    }

    public void b() {
        this.f3311a.i();
    }

    public long c() {
        return this.f3311a.j();
    }

    public int d() {
        return this.f3311a.n();
    }

    public int e() {
        return this.f3311a.g();
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f3311a.equals(((k) obj).f3311a);
        }
        return false;
    }

    @q0
    @c1({c1.a.LIBRARY})
    public String f() {
        return this.f3311a.h();
    }

    public long g() {
        return this.f3311a.o();
    }

    @q0
    public Surface h() {
        return this.f3311a.getSurface();
    }

    public int hashCode() {
        return this.f3311a.hashCode();
    }

    public int i() {
        return this.f3311a.f();
    }

    @o0
    public List<Surface> j() {
        return this.f3311a.e();
    }

    public void k(@o0 Surface surface) {
        this.f3311a.d(surface);
    }

    public void l(long j10) {
        this.f3311a.l(j10);
    }

    public void m(int i10) {
        this.f3311a.b(i10);
    }

    public void n(@q0 String str) {
        this.f3311a.m(str);
    }

    public void o(long j10) {
        this.f3311a.k(j10);
    }

    @q0
    public Object p() {
        return this.f3311a.p();
    }

    public k(int i10, @o0 Surface surface) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            this.f3311a = new o(i10, surface);
        } else if (i11 >= 28) {
            this.f3311a = new n(i10, surface);
        } else {
            this.f3311a = new m(i10, surface);
        }
    }

    @x0(26)
    public <T> k(@o0 Size size, @o0 Class<T> cls) {
        OutputConfiguration outputConfiguration = new OutputConfiguration(size, cls);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f3311a = new o(outputConfiguration);
        } else if (i10 >= 28) {
            this.f3311a = n.u(outputConfiguration);
        } else {
            this.f3311a = m.t(outputConfiguration);
        }
    }

    @x0(33)
    public k(@o0 OutputConfiguration outputConfiguration) {
        this.f3311a = new o(outputConfiguration);
    }

    private k(@o0 a aVar) {
        this.f3311a = aVar;
    }
}
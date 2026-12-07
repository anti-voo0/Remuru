package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.core.util.t;
import java.util.List;

/* JADX INFO: compiled from: OutputConfigurationCompatApi33Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(33)
public class o extends n {
    o(@o0 Surface surface) {
        super(new OutputConfiguration(surface));
    }

    @x0(33)
    static o v(@o0 OutputConfiguration outputConfiguration) {
        return new o(outputConfiguration);
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void b(int i10) {
        ((OutputConfiguration) p()).setMirrorMode(i10);
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public /* bridge */ /* synthetic */ void c(@o0 Surface surface) {
        super.c(surface);
    }

    @Override // androidx.camera.camera2.internal.compat.params.n, androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public /* bridge */ /* synthetic */ void d(@o0 Surface surface) {
        super.d(surface);
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @o0
    public /* bridge */ /* synthetic */ List e() {
        return super.e();
    }

    @Override // androidx.camera.camera2.internal.compat.params.p
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public /* bridge */ /* synthetic */ int f() {
        return super.f();
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public int g() {
        return ((OutputConfiguration) p()).getMirrorMode();
    }

    @Override // androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @q0
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return super.getSurface();
    }

    @Override // androidx.camera.camera2.internal.compat.params.n, androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @q0
    public /* bridge */ /* synthetic */ String h() {
        return null;
    }

    @Override // androidx.camera.camera2.internal.compat.params.p
    public int hashCode() {
        return this.f3324a.hashCode();
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    @Override // androidx.camera.camera2.internal.compat.params.n, androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public long j() {
        return ((OutputConfiguration) p()).getDynamicRangeProfile();
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void k(long j10) {
        if (j10 == -1) {
            return;
        }
        ((OutputConfiguration) p()).setStreamUseCase(j10);
    }

    @Override // androidx.camera.camera2.internal.compat.params.n, androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void l(long j10) {
        ((OutputConfiguration) p()).setDynamicRangeProfile(j10);
    }

    @Override // androidx.camera.camera2.internal.compat.params.n, androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public /* bridge */ /* synthetic */ void m(@q0 String str) {
        super.m(str);
    }

    @Override // androidx.camera.camera2.internal.compat.params.n, androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public /* bridge */ /* synthetic */ int n() {
        return super.n();
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public long o() {
        return ((OutputConfiguration) p()).getStreamUseCase();
    }

    @Override // androidx.camera.camera2.internal.compat.params.n, androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @o0
    public Object p() {
        t.a(this.f3324a instanceof OutputConfiguration);
        return this.f3324a;
    }

    o(int i10, @o0 Surface surface) {
        super(new OutputConfiguration(i10, surface));
    }

    o(@o0 Object obj) {
        super(obj);
    }
}
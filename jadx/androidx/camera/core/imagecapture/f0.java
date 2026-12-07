package androidx.camera.core.imagecapture;

import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.c2;
import androidx.camera.core.d3;
import androidx.camera.core.impl.j3;
import androidx.camera.core.impl.w1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: NoMetadataImageReader.java */
/* JADX INFO: loaded from: classes.dex */
public class f0 implements w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final w1 f4287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private q0 f4288b;

    f0(@androidx.annotation.o0 w1 w1Var) {
        this.f4287a = w1Var;
    }

    public static /* synthetic */ void d(f0 f0Var, w1.a aVar, w1 w1Var) {
        f0Var.getClass();
        aVar.a(f0Var);
    }

    @androidx.annotation.q0
    private c2 j(@androidx.annotation.q0 c2 c2Var) {
        if (c2Var == null) {
            return null;
        }
        j3 j3VarB = this.f4288b == null ? j3.b() : j3.a(new Pair(this.f4288b.i(), this.f4288b.h().get(0)));
        this.f4288b = null;
        return new d3(c2Var, new Size(c2Var.getWidth(), c2Var.getHeight()), new androidx.camera.core.internal.d(new androidx.camera.core.streamsharing.k(j3VarB, c2Var.l2().d())));
    }

    @Override // androidx.camera.core.impl.w1
    public int a() {
        return this.f4287a.a();
    }

    @Override // androidx.camera.core.impl.w1
    public int b() {
        return this.f4287a.b();
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public c2 c() {
        return j(this.f4287a.c());
    }

    @Override // androidx.camera.core.impl.w1
    public void close() {
        this.f4287a.close();
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public c2 e() {
        return j(this.f4287a.e());
    }

    @Override // androidx.camera.core.impl.w1
    public void f() {
        this.f4287a.f();
    }

    @Override // androidx.camera.core.impl.w1
    public void g(@androidx.annotation.o0 final w1.a aVar, @androidx.annotation.o0 Executor executor) {
        this.f4287a.g(new w1.a() { // from class: androidx.camera.core.imagecapture.e0
            @Override // androidx.camera.core.impl.w1.a
            public final void a(w1 w1Var) {
                f0.d(this.f4281a, aVar, w1Var);
            }
        }, executor);
    }

    @Override // androidx.camera.core.impl.w1
    public int getHeight() {
        return this.f4287a.getHeight();
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public Surface getSurface() {
        return this.f4287a.getSurface();
    }

    @Override // androidx.camera.core.impl.w1
    public int getWidth() {
        return this.f4287a.getWidth();
    }

    void h(@androidx.annotation.o0 q0 q0Var) {
        androidx.core.util.t.o(this.f4288b == null, "Pending request should be null");
        this.f4288b = q0Var;
    }

    void i() {
        this.f4288b = null;
    }
}
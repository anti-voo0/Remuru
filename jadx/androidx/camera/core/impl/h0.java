package androidx.camera.core.impl;

import android.util.Size;
import androidx.camera.core.x;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraInfoInternal.java */
/* JADX INFO: loaded from: classes.dex */
public interface h0 extends androidx.camera.core.v {
    static /* synthetic */ List w(h0 h0Var, List list) {
        String strH = h0Var.h();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.camera.core.v vVar = (androidx.camera.core.v) it.next();
            androidx.core.util.t.a(vVar instanceof h0);
            if (((h0) vVar).h().equals(strH)) {
                return Collections.singletonList(vVar);
            }
        }
        throw new IllegalStateException(android.support.v4.media.d.a("Unable to find camera with id ", strH, " from list of available cameras."));
    }

    @androidx.annotation.o0
    t2 A();

    @androidx.annotation.o0
    List<Size> B(int i10);

    boolean C();

    @androidx.annotation.o0
    k3 G();

    @androidx.annotation.q0
    Object I(@androidx.annotation.o0 String str);

    boolean K();

    default boolean a() {
        return false;
    }

    default boolean b() {
        return false;
    }

    @androidx.annotation.o0
    Set<androidx.camera.core.m0> d();

    @androidx.annotation.o0
    Set<Integer> e();

    @androidx.annotation.o0
    default h0 f() {
        return this;
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    default androidx.camera.core.x g() {
        x.a aVar = new x.a();
        aVar.a(new androidx.camera.core.u() { // from class: androidx.camera.core.impl.g0
            @Override // androidx.camera.core.u
            public final List b(List list) {
                return h0.w(this.f4521b, list);
            }
        });
        aVar.a(new y1(l()));
        return aVar.b();
    }

    @androidx.annotation.o0
    String h();

    void j(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 r rVar);

    void n(@androidx.annotation.o0 r rVar);

    @androidx.annotation.o0
    j1 r();

    @androidx.annotation.o0
    List<Size> x(int i10);

    @androidx.annotation.o0
    Object y();
}
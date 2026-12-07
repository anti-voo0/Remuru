package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.compat.params.g;
import androidx.camera.core.m0;
import androidx.core.util.t;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangesCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class i implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final g f3302a = new g(new i());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<m0> f3303b = Collections.singleton(m0.f5149n);

    i() {
    }

    @Override // androidx.camera.camera2.internal.compat.params.g.a
    @q0
    public DynamicRangeProfiles a() {
        return null;
    }

    @Override // androidx.camera.camera2.internal.compat.params.g.a
    @o0
    public Set<m0> d() {
        return f3303b;
    }

    @Override // androidx.camera.camera2.internal.compat.params.g.a
    @o0
    public Set<m0> e(@o0 m0 m0Var) {
        t.b(m0.f5149n.equals(m0Var), "DynamicRange is not supported: " + m0Var);
        return f3303b;
    }

    @Override // androidx.camera.camera2.internal.compat.params.g.a
    public boolean f(@o0 m0 m0Var) {
        t.b(m0.f5149n.equals(m0Var), "DynamicRange is not supported: " + m0Var);
        return false;
    }
}
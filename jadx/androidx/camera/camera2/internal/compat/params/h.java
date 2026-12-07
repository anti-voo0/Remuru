package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.compat.params.g;
import androidx.camera.core.m0;
import androidx.core.util.t;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangesCompatApi33Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(33)
class h implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DynamicRangeProfiles f3301a;

    h(@o0 Object obj) {
        this.f3301a = (DynamicRangeProfiles) obj;
    }

    @q0
    private Long b(@o0 m0 m0Var) {
        return d.a(m0Var, this.f3301a);
    }

    @o0
    private static Set<m0> c(@o0 Set<Long> set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator<Long> it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(g(it.next().longValue()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @o0
    private static m0 g(long j10) {
        m0 m0VarB = d.b(j10);
        t.m(m0VarB, "Dynamic range profile cannot be converted to a DynamicRange object: " + j10);
        return m0VarB;
    }

    @Override // androidx.camera.camera2.internal.compat.params.g.a
    @q0
    public DynamicRangeProfiles a() {
        return this.f3301a;
    }

    @Override // androidx.camera.camera2.internal.compat.params.g.a
    @o0
    public Set<m0> d() {
        return c(this.f3301a.getSupportedProfiles());
    }

    @Override // androidx.camera.camera2.internal.compat.params.g.a
    @o0
    public Set<m0> e(@o0 m0 m0Var) {
        Long lA = d.a(m0Var, this.f3301a);
        t.b(lA != null, "DynamicRange is not supported: " + m0Var);
        return c(this.f3301a.getProfileCaptureRequestConstraints(lA.longValue()));
    }

    @Override // androidx.camera.camera2.internal.compat.params.g.a
    public boolean f(@o0 m0 m0Var) {
        Long lA = d.a(m0Var, this.f3301a);
        t.b(lA != null, "DynamicRange is not supported: " + m0Var);
        return this.f3301a.isExtraLatencyPresent(lA.longValue());
    }
}
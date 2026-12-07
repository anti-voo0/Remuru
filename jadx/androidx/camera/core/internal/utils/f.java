package androidx.camera.core.internal.utils;

import androidx.annotation.o0;
import androidx.camera.core.c2;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.w;
import androidx.camera.core.internal.utils.b;
import androidx.camera.core.y1;

/* JADX INFO: compiled from: ZslRingBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends a<c2> {
    public f(int i10, @o0 b.a<c2> aVar) {
        super(i10, aVar);
    }

    private boolean e(@o0 y1 y1Var) {
        v vVarA = w.a(y1Var);
        return (vVarA.c() == u.d.LOCKED_FOCUSED || vVarA.c() == u.d.PASSIVE_FOCUSED) && vVarA.g() == u.b.CONVERGED && vVarA.e() == u.f.CONVERGED;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.camera.core.internal.utils.a, androidx.camera.core.internal.utils.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void c(@o0 c2 c2Var) {
        if (e(c2Var.l2())) {
            super.c(c2Var);
        } else {
            this.f5069d.a((T) c2Var);
        }
    }
}
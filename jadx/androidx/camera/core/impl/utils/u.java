package androidx.camera.core.impl.utils;

import androidx.annotation.q0;
import androidx.camera.core.resolutionselector.c;

/* JADX INFO: compiled from: ResolutionSelectorUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class u {
    private u() {
    }

    @q0
    public static androidx.camera.core.resolutionselector.c a(@q0 androidx.camera.core.resolutionselector.c cVar, @q0 androidx.camera.core.resolutionselector.c cVar2) {
        if (cVar2 == null) {
            return cVar;
        }
        if (cVar == null) {
            return cVar2;
        }
        c.b bVarB = c.b.b(cVar);
        if (cVar2.b() != null) {
            bVarB.d(cVar2.b());
        }
        if (cVar2.d() != null) {
            bVarB.f(cVar2.d());
        }
        if (cVar2.c() != null) {
            bVarB.e(cVar2.c());
        }
        if (cVar2.a() != 0) {
            bVarB.c(cVar2.a());
        }
        return bVarB.a();
    }
}
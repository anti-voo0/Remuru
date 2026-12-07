package androidx.camera.core.impl.utils;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.b3;
import androidx.camera.core.x0;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: SessionProcessorUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class v {
    private v() {
    }

    @q0
    public static x0 a(@q0 b3 b3Var, @o0 x0 x0Var) {
        boolean z10;
        if (b3Var == null) {
            return x0Var;
        }
        x0.a aVar = new x0.a(x0Var);
        boolean z11 = true;
        if (x0Var.c().isEmpty() || b(b3Var, 1, 2)) {
            z10 = false;
        } else {
            aVar.e(1);
            z10 = true;
        }
        if (!x0Var.b().isEmpty() && !b(b3Var, 3)) {
            aVar.e(2);
            z10 = true;
        }
        if (x0Var.d().isEmpty() || b(b3Var, 4)) {
            z11 = z10;
        } else {
            aVar.e(4);
        }
        if (!z11) {
            return x0Var;
        }
        x0 x0VarC = aVar.c();
        if (x0VarC.c().isEmpty() && x0VarC.b().isEmpty() && x0VarC.d().isEmpty()) {
            return null;
        }
        return aVar.c();
    }

    public static boolean b(@q0 b3 b3Var, @o0 int... iArr) {
        if (b3Var == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        b3Var.j();
        return Collections.EMPTY_SET.containsAll(arrayList);
    }
}
package androidx.camera.core.internal.utils;

import android.util.Size;
import androidx.annotation.o0;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.u1;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: UseCaseConfigUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private d() {
    }

    public static void a(@o0 s3.a<?, ?, ?> aVar, int i10) {
        Size sizeH;
        u1 u1Var = (u1) aVar.u();
        int iZ = u1Var.z(-1);
        if (iZ == -1 || iZ != i10) {
            ((u1.a) aVar).c(i10);
        }
        if (iZ == -1 || i10 == -1 || iZ == i10) {
            return;
        }
        if (Math.abs(androidx.camera.core.impl.utils.e.c(i10) - androidx.camera.core.impl.utils.e.c(iZ)) % w.f117711o3 != 90 || (sizeH = u1Var.H(null)) == null) {
            return;
        }
        ((u1.a) aVar).r(new Size(sizeH.getHeight(), sizeH.getWidth()));
    }
}
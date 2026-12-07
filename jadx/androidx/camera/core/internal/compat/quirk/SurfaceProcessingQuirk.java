package androidx.camera.core.internal.compat.quirk;

import androidx.annotation.o0;
import androidx.camera.core.impl.q2;
import androidx.camera.core.impl.t2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface SurfaceProcessingQuirk extends q2 {
    static boolean c(@o0 t2 t2Var) {
        ArrayList arrayList = (ArrayList) t2Var.d(SurfaceProcessingQuirk.class);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (((SurfaceProcessingQuirk) obj).b()) {
                return true;
            }
        }
        return false;
    }

    default boolean b() {
        return true;
    }
}
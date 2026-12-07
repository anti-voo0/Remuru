package androidx.camera.camera2.internal.compat.workaround;

import android.util.Size;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.impl.h3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ResolutionCorrector.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final ExtraCroppingQuirk f3434a;

    public t() {
        this((ExtraCroppingQuirk) androidx.camera.camera2.internal.compat.quirk.c.b(ExtraCroppingQuirk.class));
    }

    @o0
    public List<Size> a(@o0 h3.b bVar, @o0 List<Size> list) {
        Size sizeE;
        ExtraCroppingQuirk extraCroppingQuirk = this.f3434a;
        if (extraCroppingQuirk == null || (sizeE = extraCroppingQuirk.e(bVar)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sizeE);
        for (Size size : list) {
            if (!size.equals(sizeE)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    @m1
    t(@q0 ExtraCroppingQuirk extraCroppingQuirk) {
        this.f3434a = extraCroppingQuirk;
    }
}
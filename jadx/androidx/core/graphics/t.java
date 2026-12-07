package androidx.core.graphics;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.x0;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: PathUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: compiled from: PathUtils.java */
    @x0(26)
    static class a {
        private a() {
        }

        static float[] a(Path path, float f10) {
            return path.approximate(f10);
        }
    }

    private t() {
    }

    @x0(26)
    public static Collection<s> a(Path path) {
        return b(path, 0.5f);
    }

    @x0(26)
    public static Collection<s> b(Path path, @androidx.annotation.x(from = 0.0d) float f10) {
        float[] fArrApproximate = path.approximate(f10);
        int length = fArrApproximate.length / 3;
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 1; i10 < length; i10++) {
            int i11 = i10 * 3;
            int i12 = (i10 - 1) * 3;
            float f11 = fArrApproximate[i11];
            float f12 = fArrApproximate[i11 + 1];
            float f13 = fArrApproximate[i11 + 2];
            float f14 = fArrApproximate[i12];
            float f15 = fArrApproximate[i12 + 1];
            float f16 = fArrApproximate[i12 + 2];
            if (f11 != f14 && (f12 != f15 || f13 != f16)) {
                arrayList.add(new s(new PointF(f15, f16), f14, new PointF(f12, f13), f11));
            }
        }
        return arrayList;
    }
}
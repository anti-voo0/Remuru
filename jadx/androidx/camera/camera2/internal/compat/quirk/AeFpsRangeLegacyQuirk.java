package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.compat.w;
import androidx.camera.core.impl.q2;

/* JADX INFO: loaded from: classes.dex */
public class AeFpsRangeLegacyQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final Range<Integer> f3350a;

    public AeFpsRangeLegacyQuirk(@o0 w wVar) {
        this.f3350a = h((Range[]) wVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
    }

    @o0
    private Range<Integer> e(@o0 Range<Integer> range) {
        int iIntValue = ((Integer) range.getUpper()).intValue();
        int iIntValue2 = ((Integer) range.getLower()).intValue();
        if (((Integer) range.getUpper()).intValue() >= 1000) {
            iIntValue = ((Integer) range.getUpper()).intValue() / 1000;
        }
        if (((Integer) range.getLower()).intValue() >= 1000) {
            iIntValue2 = ((Integer) range.getLower()).intValue() / 1000;
        }
        return new Range<>(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
    }

    static boolean g(@o0 w wVar) {
        Integer num = (Integer) wVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    @q0
    private Range<Integer> h(@q0 Range<Integer>[] rangeArr) {
        Range<Integer> range = null;
        if (rangeArr != null && rangeArr.length != 0) {
            for (Range<Integer> range2 : rangeArr) {
                Range<Integer> rangeE = e(range2);
                if (((Integer) rangeE.getUpper()).intValue() == 30 && (range == null || ((Integer) rangeE.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = rangeE;
                }
            }
        }
        return range;
    }

    @q0
    public Range<Integer> f() {
        return this.f3350a;
    }
}
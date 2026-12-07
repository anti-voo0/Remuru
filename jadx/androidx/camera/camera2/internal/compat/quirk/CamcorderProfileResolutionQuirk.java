package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.p0;
import androidx.camera.camera2.internal.compat.w;
import androidx.camera.core.impl.q2;
import androidx.camera.core.j2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CamcorderProfileResolutionQuirk implements q2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3351c = "CamcorderProfileResolutionQuirk";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f3352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Size> f3353b = null;

    public CamcorderProfileResolutionQuirk(@o0 w wVar) {
        this.f3352a = wVar.c();
    }

    static boolean f(@o0 w wVar) {
        Integer num = (Integer) wVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    @o0
    public List<Size> e() {
        if (this.f3353b == null) {
            Size[] sizeArrC = this.f3352a.c(34);
            this.f3353b = sizeArrC != null ? Arrays.asList((Size[]) sizeArrC.clone()) : Collections.EMPTY_LIST;
            j2.a("CamcorderProfileResolutionQuirk", "mSupportedResolutions = " + this.f3353b);
        }
        return new ArrayList(this.f3353b);
    }
}
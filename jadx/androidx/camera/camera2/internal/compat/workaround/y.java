package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.core.impl.t2;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TemplateParamsOverride.java */
/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3445b;

    public y(@o0 t2 t2Var) {
        this.f3444a = CaptureIntentPreviewQuirk.d(t2Var);
        this.f3445b = t2Var.b(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    @o0
    public Map<CaptureRequest.Key<?>, Object> a(int i10) {
        if (i10 == 3 && this.f3444a) {
            HashMap map = new HashMap();
            map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            return Collections.unmodifiableMap(map);
        }
        if (i10 != 4 || !this.f3445b) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap();
        map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
        return Collections.unmodifiableMap(map2);
    }
}
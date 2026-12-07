package androidx.camera.camera2.internal.compat.workaround;

import android.util.Size;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: compiled from: SupportedRepeatingSurfaceSize.java */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Size f3437b = new Size(320, androidx.media3.extractor.ts.c0.A);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator<Size> f3438c = new androidx.camera.core.impl.utils.g(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final RepeatingStreamConstraintForVideoRecordingQuirk f3439a = (RepeatingStreamConstraintForVideoRecordingQuirk) androidx.camera.camera2.internal.compat.quirk.c.b(RepeatingStreamConstraintForVideoRecordingQuirk.class);

    @o0
    public Size[] a(@o0 Size[] sizeArr) {
        if (this.f3439a == null || !RepeatingStreamConstraintForVideoRecordingQuirk.e()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (f3438c.compare(size, f3437b) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
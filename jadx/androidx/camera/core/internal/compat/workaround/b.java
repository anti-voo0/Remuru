package androidx.camera.core.internal.compat.workaround;

import androidx.annotation.o0;
import androidx.camera.core.c2;
import androidx.camera.core.impl.u0;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.utils.ImageUtil;

/* JADX INFO: compiled from: ExifRotationAvailability.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public boolean a() {
        ImageCaptureRotationOptionQuirk imageCaptureRotationOptionQuirk = (ImageCaptureRotationOptionQuirk) androidx.camera.core.internal.compat.quirk.b.b(ImageCaptureRotationOptionQuirk.class);
        return imageCaptureRotationOptionQuirk == null || imageCaptureRotationOptionQuirk.i(u0.f4666j);
    }

    public boolean b(@o0 c2 c2Var) {
        return a() && ImageUtil.n(c2Var.getFormat());
    }
}
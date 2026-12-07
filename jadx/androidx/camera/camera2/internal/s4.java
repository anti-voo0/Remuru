package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import android.util.SizeF;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;

/* JADX INFO: compiled from: FovUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3847a = "FovUtil";

    private s4() {
    }

    @androidx.annotation.g0(from = 0, to = 360)
    public static int a(float f10, float f11) {
        androidx.core.util.t.b(f10 > 0.0f, "Focal length should be positive.");
        androidx.core.util.t.b(f11 > 0.0f, "Sensor length should be positive.");
        int degrees = (int) Math.toDegrees(Math.atan(f11 / (f10 * 2.0f)) * 2.0d);
        androidx.core.util.t.g(degrees, 0, 360, "The provided focal length and sensor length result in an invalid view angle degrees.");
        return degrees;
    }

    public static float b(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar) {
        float[] fArr = (float[]) wVar.a(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        androidx.core.util.t.m(fArr, "The focal lengths can not be empty.");
        return fArr[0];
    }

    public static int c(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.k0 k0Var, int i10) {
        try {
            for (String str : k0Var.e()) {
                androidx.camera.camera2.internal.compat.w wVarD = k0Var.d(str);
                Integer num = (Integer) wVarD.a(CameraCharacteristics.LENS_FACING);
                androidx.core.util.t.m(num, "Lens facing can not be null");
                if (num.intValue() == z4.b(i10)) {
                    return a(b(wVarD), d(wVarD));
                }
            }
            throw new IllegalArgumentException("Unable to get the default focal length with the specified lens facing.");
        } catch (CameraAccessExceptionCompat unused) {
            throw new IllegalArgumentException("Unable to get the default focal length.");
        }
    }

    public static float d(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar) {
        SizeF sizeFT = (SizeF) wVar.a(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
        Rect rect = (Rect) wVar.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        Size sizeS = (Size) wVar.a(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
        Integer num = (Integer) wVar.a(CameraCharacteristics.SENSOR_ORIENTATION);
        androidx.core.util.t.m(sizeFT, "The sensor size can't be null.");
        androidx.core.util.t.m(num, "The sensor orientation can't be null.");
        androidx.core.util.t.m(rect, "The active array size can't be null.");
        androidx.core.util.t.m(sizeS, "The pixel array size can't be null.");
        Size sizeP = androidx.camera.core.impl.utils.y.p(rect);
        if (androidx.camera.core.impl.utils.y.j(num.intValue())) {
            sizeFT = androidx.camera.core.impl.utils.y.t(sizeFT);
            sizeP = androidx.camera.core.impl.utils.y.s(sizeP);
            sizeS = androidx.camera.core.impl.utils.y.s(sizeS);
        }
        return (sizeFT.getWidth() * sizeP.getWidth()) / sizeS.getWidth();
    }
}
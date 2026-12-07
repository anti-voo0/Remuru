package androidx.camera.core.impl.utils;

import android.view.Surface;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: loaded from: classes.dex */
public class SurfaceUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4699a = "SurfaceUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f4700b = "surface_util_jni";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4701a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4702b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4703c = 0;
    }

    static {
        System.loadLibrary("surface_util_jni");
    }

    private SurfaceUtil() {
    }

    @o0
    public static a a(@o0 Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        a aVar = new a();
        aVar.f4701a = iArrNativeGetSurfaceInfo[0];
        aVar.f4702b = iArrNativeGetSurfaceInfo[1];
        aVar.f4703c = iArrNativeGetSurfaceInfo[2];
        return aVar;
    }

    private static native int[] nativeGetSurfaceInfo(@q0 Surface surface);
}
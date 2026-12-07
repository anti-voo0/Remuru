package androidx.camera.camera2.internal;

import androidx.camera.core.impl.t3;

/* JADX INFO: compiled from: TemplateTypeUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class z5 {

    /* JADX INFO: compiled from: TemplateTypeUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4074a;

        static {
            int[] iArr = new int[t3.b.values().length];
            f4074a = iArr;
            try {
                iArr[t3.b.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4074a[t3.b.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4074a[t3.b.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4074a[t3.b.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4074a[t3.b.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private z5() {
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.core.u0.class})
    public static int a(@androidx.annotation.o0 t3.b bVar, int i10) {
        int i11 = a.f4074a[bVar.ordinal()];
        return i11 != 1 ? i11 != 2 ? 1 : 3 : i10 == 2 ? 5 : 2;
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.core.u0.class})
    public static int b(@androidx.annotation.o0 t3.b bVar, int i10) {
        int i11 = a.f4074a[bVar.ordinal()];
        return i11 != 1 ? i11 != 2 ? 1 : 3 : i10 == 2 ? 5 : 1;
    }
}
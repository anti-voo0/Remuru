package androidx.camera.camera2.internal;

/* JADX INFO: compiled from: LensFacingUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class z4 {
    private z4() {
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.core.q0.class})
    public static int a(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 2;
        }
        throw new IllegalArgumentException(y4.a("The given lens facing integer: ", i10, " can not be recognized."));
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.core.q0.class})
    public static int b(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 2;
        }
        throw new IllegalArgumentException(y4.a("The given lens facing: ", i10, " can not be recognized."));
    }
}
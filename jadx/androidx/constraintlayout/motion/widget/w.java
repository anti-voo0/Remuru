package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.motion.widget.s;

/* JADX INFO: compiled from: TransitionBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f40714a = "TransitionBuilder";

    public static s.b a(s sVar, int i10, int i11, androidx.constraintlayout.widget.e eVar, int i12, androidx.constraintlayout.widget.e eVar2) {
        s.b bVar = new s.b(i10, sVar, i11, i12);
        b(sVar, bVar, eVar, eVar2);
        return bVar;
    }

    private static void b(s sVar, s.b bVar, androidx.constraintlayout.widget.e eVar, androidx.constraintlayout.widget.e eVar2) {
        int I = bVar.I();
        int iB = bVar.B();
        sVar.k0(I, eVar);
        sVar.k0(iB, eVar2);
    }

    public static void c(MotionLayout motionLayout) {
        s sVar = motionLayout.H;
        if (sVar == null) {
            throw new RuntimeException("Invalid motion layout. Layout missing Motion Scene.");
        }
        if (!sVar.t0(motionLayout)) {
            throw new RuntimeException("MotionLayout doesn't have the right motion scene.");
        }
        if (sVar.f40602c == null || sVar.s().isEmpty()) {
            throw new RuntimeException("Invalid motion layout. Motion Scene doesn't have any transition.");
        }
    }
}
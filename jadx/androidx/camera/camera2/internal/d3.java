package androidx.camera.camera2.internal;

import androidx.camera.core.impl.i0;
import androidx.camera.core.y;
import java.util.Objects;

/* JADX INFO: compiled from: CameraStateMachine.java */
/* JADX INFO: loaded from: classes.dex */
class d3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3461c = "CameraStateMachine";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.core.impl.r0 f3462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.lifecycle.b1<androidx.camera.core.y> f3463b;

    /* JADX INFO: compiled from: CameraStateMachine.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3464a;

        static {
            int[] iArr = new int[i0.a.values().length];
            f3464a = iArr;
            try {
                iArr[i0.a.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3464a[i0.a.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3464a[i0.a.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3464a[i0.a.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3464a[i0.a.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3464a[i0.a.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3464a[i0.a.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3464a[i0.a.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    d3(@androidx.annotation.o0 androidx.camera.core.impl.r0 r0Var) {
        this.f3462a = r0Var;
        androidx.lifecycle.b1<androidx.camera.core.y> b1Var = new androidx.lifecycle.b1<>();
        this.f3463b = b1Var;
        b1Var.o(androidx.camera.core.y.a(y.c.CLOSED));
    }

    private androidx.camera.core.y b() {
        return this.f3462a.c() ? androidx.camera.core.y.a(y.c.OPENING) : androidx.camera.core.y.a(y.c.PENDING_OPEN);
    }

    @androidx.annotation.o0
    public androidx.lifecycle.v0<androidx.camera.core.y> a() {
        return this.f3463b;
    }

    public void c(@androidx.annotation.o0 i0.a aVar, @androidx.annotation.q0 y.b bVar) {
        androidx.camera.core.y yVarB;
        switch (a.f3464a[aVar.ordinal()]) {
            case 1:
                yVarB = b();
                break;
            case 2:
                yVarB = androidx.camera.core.y.b(y.c.OPENING, bVar);
                break;
            case 3:
            case 4:
                yVarB = androidx.camera.core.y.b(y.c.OPEN, bVar);
                break;
            case 5:
            case 6:
                yVarB = androidx.camera.core.y.b(y.c.CLOSING, bVar);
                break;
            case 7:
            case 8:
                yVarB = androidx.camera.core.y.b(y.c.CLOSED, bVar);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + aVar);
        }
        androidx.camera.core.j2.a("CameraStateMachine", "New public camera state " + yVarB + " from " + aVar + " and " + bVar);
        if (Objects.equals(this.f3463b.f(), yVarB)) {
            return;
        }
        androidx.camera.core.j2.a("CameraStateMachine", "Publishing new public camera state " + yVarB);
        this.f3463b.o(yVarB);
    }
}
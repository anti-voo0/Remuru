package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u000fBW\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\f\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001f"}, d2 = {"Landroidx/constraintlayout/compose/z2;", "", "", "name", "", "springMass", "springStiffness", "springDamping", "springThreshold", "Landroidx/constraintlayout/compose/v2;", "springBoundary", "maxVelocity", "maxAcceleration", "<init>", "(Ljava/lang/String;FFFFLandroidx/constraintlayout/compose/v2;FF)V", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", "F", "h", "()F", "c", "i", "d", "g", "j", "f", "Landroidx/constraintlayout/compose/v2;", "()Landroidx/constraintlayout/compose/v2;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class z2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final a f38563i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f38564j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final z2 f38565k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final z2 f38566l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f38568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f38569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f38570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f38571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final v2 f38572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f38573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f38574h;

    /* JADX INFO: compiled from: TransitionScope.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Landroidx/constraintlayout/compose/z2$a;", "", "<init>", "()V", "", "maxVelocity", "maxAcceleration", "Landroidx/constraintlayout/compose/z2;", "e", "(FF)Landroidx/constraintlayout/compose/z2;", "mass", "stiffness", "damping", "threshold", "Landroidx/constraintlayout/compose/v2;", "boundary", "c", "(FFFFLandroidx/constraintlayout/compose/v2;)Landroidx/constraintlayout/compose/z2;", "Velocity", "Landroidx/constraintlayout/compose/z2;", "b", "()Landroidx/constraintlayout/compose/z2;", "Spring", "a", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static z2 d(a aVar, float f10, float f11, float f12, float f13, v2 v2Var, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = 1.0f;
            }
            if ((i10 & 2) != 0) {
                f11 = 400.0f;
            }
            if ((i10 & 4) != 0) {
                f12 = 10.0f;
            }
            if ((i10 & 8) != 0) {
                f13 = 0.01f;
            }
            if ((i10 & 16) != 0) {
                v2.f38467b.getClass();
                v2Var = v2.f38469d;
            }
            v2 v2Var2 = v2Var;
            float f14 = f12;
            return aVar.c(f10, f11, f14, f13, v2Var2);
        }

        public static /* synthetic */ z2 f(a aVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = 4.0f;
            }
            if ((i10 & 2) != 0) {
                f11 = 1.2f;
            }
            return aVar.e(f10, f11);
        }

        @qd.l
        public final z2 a() {
            return z2.f38566l;
        }

        @qd.l
        public final z2 b() {
            return z2.f38565k;
        }

        @qd.l
        public final z2 c(float f10, float f11, float f12, float f13, @qd.l v2 v2Var) {
            return new z2("spring", f10, f11, f12, f13, v2Var, 0.0f, 0.0f, 192, null);
        }

        @qd.l
        public final z2 e(float f10, float f11) {
            return new z2("velocity", 0.0f, 0.0f, 0.0f, 0.0f, null, f10, f11, 62, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        a aVar = new a();
        f38563i = aVar;
        f38565k = a.f(aVar, 0.0f, 0.0f, 3, null);
        f38566l = a.d(aVar, 0.0f, 0.0f, 0.0f, 0.0f, null, 31, null);
    }

    public z2(@qd.l String str, float f10, float f11, float f12, float f13, @qd.l v2 v2Var, float f14, float f15) {
        this.f38567a = str;
        this.f38568b = f10;
        this.f38569c = f11;
        this.f38570d = f12;
        this.f38571e = f13;
        this.f38572f = v2Var;
        this.f38573g = f14;
        this.f38574h = f15;
    }

    public final float c() {
        return this.f38574h;
    }

    public final float d() {
        return this.f38573g;
    }

    @qd.l
    public final String e() {
        return this.f38567a;
    }

    @qd.l
    public final v2 f() {
        return this.f38572f;
    }

    public final float g() {
        return this.f38570d;
    }

    public final float h() {
        return this.f38568b;
    }

    public final float i() {
        return this.f38569c;
    }

    public final float j() {
        return this.f38571e;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z2(String str, float f10, float f11, float f12, float f13, v2 v2Var, float f14, float f15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        v2 v2Var2;
        float f16 = (i10 & 2) != 0 ? 1.0f : f10;
        float f17 = (i10 & 4) != 0 ? 400.0f : f11;
        float f18 = (i10 & 8) != 0 ? 10.0f : f12;
        float f19 = (i10 & 16) != 0 ? 0.01f : f13;
        if ((i10 & 32) != 0) {
            v2.f38467b.getClass();
            v2Var2 = v2.f38469d;
        } else {
            v2Var2 = v2Var;
        }
        this(str, f16, f17, f18, f19, v2Var2, (i10 & 64) != 0 ? 4.0f : f14, (i10 & 128) != 0 ? 1.2f : f15);
    }
}
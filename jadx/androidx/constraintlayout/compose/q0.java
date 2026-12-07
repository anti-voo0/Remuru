package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/q0;", "Landroidx/constraintlayout/compose/n2;", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class q0 implements n2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38269c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f38268b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final q0 f38270d = new q0("standard");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final q0 f38271e = new q0("accelerate");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final q0 f38272f = new q0("decelerate");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final q0 f38273g = new q0("linear");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final q0 f38274h = new q0("anticipate");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final q0 f38275i = new q0("overshoot");

    /* JADX INFO: compiled from: TransitionScope.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0018\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/q0$a;", "", "<init>", "()V", "", "x1", "y1", "x2", "y2", "Landroidx/constraintlayout/compose/q0;", "a", "(FFFF)Landroidx/constraintlayout/compose/q0;", "Standard", "Landroidx/constraintlayout/compose/q0;", "g", "()Landroidx/constraintlayout/compose/q0;", "Accelerate", "b", "Decelerate", "d", "Linear", "e", "Anticipate", "c", "Overshoot", "f", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final q0 a(float f10, float f11, float f12, float f13) {
            return new q0("cubic(" + f10 + ", " + f11 + ", " + f12 + ", " + f13 + ')');
        }

        @qd.l
        public final q0 b() {
            return q0.f38271e;
        }

        @qd.l
        public final q0 c() {
            return q0.f38274h;
        }

        @qd.l
        public final q0 d() {
            return q0.f38272f;
        }

        @qd.l
        public final q0 e() {
            return q0.f38273g;
        }

        @qd.l
        public final q0 f() {
            return q0.f38275i;
        }

        @qd.l
        public final q0 g() {
            return q0.f38270d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public q0(@qd.l String str) {
        this.f38276a = str;
    }

    @Override // androidx.constraintlayout.compose.n2
    @qd.l
    public String getName() {
        return this.f38276a;
    }
}
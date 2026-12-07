package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/y2;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class y2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38548c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f38547b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final y2 f38549d = new y2("up");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final y2 f38550e = new y2("down");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final y2 f38551f = new y2("left");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final y2 f38552g = new y2("right");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final y2 f38553h = new y2("start");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final y2 f38554i = new y2("end");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final y2 f38555j = new y2("clockwise");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final y2 f38556k = new y2("anticlockwise");

    /* JADX INFO: compiled from: TransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Landroidx/constraintlayout/compose/y2$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/y2;", "Up", "Landroidx/constraintlayout/compose/y2;", "h", "()Landroidx/constraintlayout/compose/y2;", "Down", "c", "Left", "e", "Right", "f", "Start", "g", "End", "d", "Clockwise", "a", "Counterclockwise", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final y2 a() {
            return y2.f38555j;
        }

        @qd.l
        public final y2 b() {
            return y2.f38556k;
        }

        @qd.l
        public final y2 c() {
            return y2.f38550e;
        }

        @qd.l
        public final y2 d() {
            return y2.f38554i;
        }

        @qd.l
        public final y2 e() {
            return y2.f38551f;
        }

        @qd.l
        public final y2 f() {
            return y2.f38552g;
        }

        @qd.l
        public final y2 g() {
            return y2.f38553h;
        }

        @qd.l
        public final y2 h() {
            return y2.f38549d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public y2(@qd.l String str) {
        this.f38557a = str;
    }

    @qd.l
    public final String i() {
        return this.f38557a;
    }
}
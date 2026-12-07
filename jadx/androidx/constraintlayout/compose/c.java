package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/c;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37652c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f37659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f37651b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final c f37653d = new c("none");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final c f37654e = new c("startVertical");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final c f37655f = new c("startHorizontal");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final c f37656g = new c("flip");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final c f37657h = new c("below");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final c f37658i = new c("above");

    /* JADX INFO: compiled from: TransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Landroidx/constraintlayout/compose/c$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/c;", "None", "Landroidx/constraintlayout/compose/c;", "d", "()Landroidx/constraintlayout/compose/c;", "StartVertical", "f", "StartHorizontal", "e", "Flip", "c", "Below", "b", "Above", "a", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final c a() {
            return c.f37658i;
        }

        @qd.l
        public final c b() {
            return c.f37657h;
        }

        @qd.l
        public final c c() {
            return c.f37656g;
        }

        @qd.l
        public final c d() {
            return c.f37653d;
        }

        @qd.l
        public final c e() {
            return c.f37655f;
        }

        @qd.l
        public final c f() {
            return c.f37654e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public c(@qd.l String str) {
        this.f37659a = str;
    }

    @qd.l
    public final String g() {
        return this.f37659a;
    }
}
package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/v2;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class v2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38468c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f38467b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final v2 f38469d = new v2("overshoot");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final v2 f38470e = new v2("bounceStart");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final v2 f38471f = new v2("bounceEnd");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final v2 f38472g = new v2("bounceBoth");

    /* JADX INFO: compiled from: TransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Landroidx/constraintlayout/compose/v2$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/v2;", "Overshoot", "Landroidx/constraintlayout/compose/v2;", "d", "()Landroidx/constraintlayout/compose/v2;", "BounceStart", "c", "BounceEnd", "b", "BounceBoth", "a", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final v2 a() {
            return v2.f38472g;
        }

        @qd.l
        public final v2 b() {
            return v2.f38471f;
        }

        @qd.l
        public final v2 c() {
            return v2.f38470e;
        }

        @qd.l
        public final v2 d() {
            return v2.f38469d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public v2(@qd.l String str) {
        this.f38473a = str;
    }

    @qd.l
    public final String e() {
        return this.f38473a;
    }
}
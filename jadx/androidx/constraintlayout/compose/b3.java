package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/b3;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class b3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37642c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f37650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f37641b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final b3 f37643d = new b3("autocomplete");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final b3 f37644e = new b3("toStart");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final b3 f37645f = new b3("toEnd");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final b3 f37646g = new b3("stop");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final b3 f37647h = new b3("decelerate");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final b3 f37648i = new b3("neverCompleteStart");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final b3 f37649j = new b3("neverCompleteEnd");

    /* JADX INFO: compiled from: TransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Landroidx/constraintlayout/compose/b3$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/b3;", "AutoComplete", "Landroidx/constraintlayout/compose/b3;", "a", "()Landroidx/constraintlayout/compose/b3;", "ToStart", "g", "ToEnd", "f", "Stop", "e", "Decelerate", "b", "NeverCompleteStart", "d", "NeverCompleteEnd", "c", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final b3 a() {
            return b3.f37643d;
        }

        @qd.l
        public final b3 b() {
            return b3.f37647h;
        }

        @qd.l
        public final b3 c() {
            return b3.f37649j;
        }

        @qd.l
        public final b3 d() {
            return b3.f37648i;
        }

        @qd.l
        public final b3 e() {
            return b3.f37646g;
        }

        @qd.l
        public final b3 f() {
            return b3.f37645f;
        }

        @qd.l
        public final b3 g() {
            return b3.f37644e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public b3(@qd.l String str) {
        this.f37650a = str;
    }

    @qd.l
    public final String h() {
        return this.f37650a;
    }
}
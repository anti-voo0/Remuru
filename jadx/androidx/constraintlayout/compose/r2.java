package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/r2;", "Landroidx/constraintlayout/compose/n2;", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class r2 implements n2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38316c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f38315b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final r2 f38317d = new r2("deltaRelative");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final r2 f38318e = new r2("pathRelative");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final r2 f38319f = new r2("parentRelative");

    /* JADX INFO: compiled from: TransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/constraintlayout/compose/r2$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/r2;", "Delta", "Landroidx/constraintlayout/compose/r2;", "a", "()Landroidx/constraintlayout/compose/r2;", "Path", "c", "Parent", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final r2 a() {
            return r2.f38317d;
        }

        @qd.l
        public final r2 b() {
            return r2.f38319f;
        }

        @qd.l
        public final r2 c() {
            return r2.f38318e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public r2(@qd.l String str) {
        this.f38320a = str;
    }

    @Override // androidx.constraintlayout.compose.n2
    @qd.l
    public String getName() {
        return this.f38320a;
    }
}
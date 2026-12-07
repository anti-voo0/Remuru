package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/j3;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class j3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38099c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f38098b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final j3 f38100d = new j3("top");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final j3 f38101e = new j3("bottom");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final j3 f38102f = new j3("center");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final j3 f38103g = new j3("baseline");

    /* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Landroidx/constraintlayout/compose/j3$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/j3;", "Top", "Landroidx/constraintlayout/compose/j3;", "d", "()Landroidx/constraintlayout/compose/j3;", "Bottom", "b", "Center", "c", "Baseline", "a", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final j3 a() {
            return j3.f38103g;
        }

        @qd.l
        public final j3 b() {
            return j3.f38101e;
        }

        @qd.l
        public final j3 c() {
            return j3.f38102f;
        }

        @qd.l
        public final j3 d() {
            return j3.f38100d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public j3(@qd.l String str) {
        this.f38104a = str;
    }

    @qd.l
    public final String e() {
        return this.f38104a;
    }
}
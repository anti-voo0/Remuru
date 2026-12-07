package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/o3;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class o3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38215c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f38214b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final o3 f38216d = new o3("none");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final o3 f38217e = new o3("chain");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final o3 f38218f = new o3("aligned");

    /* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/constraintlayout/compose/o3$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/o3;", "None", "Landroidx/constraintlayout/compose/o3;", "c", "()Landroidx/constraintlayout/compose/o3;", "Chain", "b", "Aligned", "a", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final o3 a() {
            return o3.f38218f;
        }

        @qd.l
        public final o3 b() {
            return o3.f38217e;
        }

        @qd.l
        public final o3 c() {
            return o3.f38216d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public o3(@qd.l String str) {
        this.f38219a = str;
    }

    @qd.l
    public final String d() {
        return this.f38219a;
    }
}
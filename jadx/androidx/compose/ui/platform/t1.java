package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidWindowInfo.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/platform/t1;", "", "Landroidx/compose/ui/unit/v;", "pxSize", "Landroidx/compose/ui/unit/m;", "dpSize", "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "c", "()J", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class t1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f35678c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f35679d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final t1 f35680e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f35682b;

    /* JADX INFO: compiled from: AndroidWindowInfo.android.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nR\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/platform/t1$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/v;", "pxSize", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/platform/t1;", "b", "(JLandroidx/compose/ui/unit/e;)Landroidx/compose/ui/platform/t1;", "Landroidx/compose/ui/unit/m;", "dpSize", "a", "Zero", "Landroidx/compose/ui/platform/t1;", "c", "()Landroidx/compose/ui/platform/t1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidWindowInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidWindowInfo.android.kt\nandroidx/compose/ui/platform/DerivedSize$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
    public static final class a {
        private a() {
        }

        @qd.l
        public final t1 a(long j10, @qd.l androidx.compose.ui.unit.e eVar) {
            return new t1(androidx.compose.ui.unit.w.g(eVar.E5(j10)), j10, null);
        }

        @qd.l
        public final t1 b(long j10, @qd.l androidx.compose.ui.unit.e eVar) {
            return new t1(j10, eVar.O0(androidx.compose.ui.unit.w.h(j10)), null);
        }

        @qd.l
        public final t1 c() {
            return t1.f35680e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        androidx.compose.ui.unit.v.f37266b.getClass();
        long j10 = androidx.compose.ui.unit.v.f37267c;
        androidx.compose.ui.unit.m.f37250b.getClass();
        f35680e = new t1(j10, androidx.compose.ui.unit.m.f37251c);
    }

    public /* synthetic */ t1(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public final long b() {
        return this.f35682b;
    }

    public final long c() {
        return this.f35681a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return androidx.compose.ui.unit.v.h(this.f35681a, t1Var.f35681a) && androidx.compose.ui.unit.m.l(this.f35682b, t1Var.f35682b);
    }

    public int hashCode() {
        return Long.hashCode(this.f35682b) + (Long.hashCode(this.f35681a) * 31);
    }

    private t1(long j10, long j11) {
        this.f35681a = j10;
        this.f35682b = j11;
    }
}
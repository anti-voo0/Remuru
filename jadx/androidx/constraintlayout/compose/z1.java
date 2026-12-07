package androidx.constraintlayout.compose;

import androidx.compose.foundation.h4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MotionDragHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u0004HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u0006HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\rJ1\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001e\u0010\r\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, d2 = {"Landroidx/constraintlayout/compose/z1;", "", "", "isDragging", "Lo0/g;", "dragAmount", "Landroidx/compose/ui/unit/d0;", "velocity", "<init>", "(ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Z", "b", "()J", "c", "d", "(ZJJ)Landroidx/constraintlayout/compose/z1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "h", "J", "f", "g", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class z1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f38558d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f38559e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f38560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f38561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f38562c;

    /* JADX INFO: compiled from: MotionDragHandler.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"Landroidx/constraintlayout/compose/z1$a;", "", "<init>", "()V", "Lo0/g;", "dragAmount", "Landroidx/constraintlayout/compose/z1;", "a", "(J)Landroidx/constraintlayout/compose/z1;", "Landroidx/compose/ui/unit/d0;", "velocity", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final z1 a(long j10) {
            androidx.compose.ui.unit.d0.f37227b.getClass();
            return new z1(true, j10, androidx.compose.ui.unit.d0.a(), null);
        }

        @qd.l
        public final z1 b(long j10) {
            o0.g.f114490b.getClass();
            return new z1(false, o0.g.f114493e, j10, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ z1(boolean z10, long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, j10, j11);
    }

    public static z1 e(z1 z1Var, boolean z10, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = z1Var.f38560a;
        }
        if ((i10 & 2) != 0) {
            j10 = z1Var.f38561b;
        }
        if ((i10 & 4) != 0) {
            j11 = z1Var.f38562c;
        }
        long j12 = j11;
        z1Var.getClass();
        return new z1(z10, j10, j12);
    }

    public final boolean a() {
        return this.f38560a;
    }

    public final long b() {
        return this.f38561b;
    }

    public final long c() {
        return this.f38562c;
    }

    @qd.l
    public final z1 d(boolean z10, long j10, long j11) {
        return new z1(z10, j10, j11);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return this.f38560a == z1Var.f38560a && o0.g.l(this.f38561b, z1Var.f38561b) && androidx.compose.ui.unit.d0.j(this.f38562c, z1Var.f38562c);
    }

    public final long f() {
        return this.f38561b;
    }

    public final long g() {
        return this.f38562c;
    }

    public final boolean h() {
        return this.f38560a;
    }

    public int hashCode() {
        return Long.hashCode(this.f38562c) + h4.a(this.f38561b, Boolean.hashCode(this.f38560a) * 31, 31);
    }

    @qd.l
    public String toString() {
        return "MotionDragState(isDragging=" + this.f38560a + ", dragAmount=" + ((Object) o0.g.z(this.f38561b)) + ", velocity=" + ((Object) androidx.compose.ui.unit.d0.t(this.f38562c)) + ')';
    }

    private z1(boolean z10, long j10, long j11) {
        this.f38560a = z10;
        this.f38561b = j10;
        this.f38562c = j11;
    }
}
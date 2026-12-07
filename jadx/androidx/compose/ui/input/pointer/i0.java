package androidx.compose.ui.input.pointer;

import androidx.compose.animation.core.r1;
import androidx.compose.animation.y2;
import androidx.compose.foundation.h4;
import androidx.compose.foundation.layout.c5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InternalPointerInput.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b\u0081\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b'\u0010\u001aJ\u0010\u0010(\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b(\u0010!J\u0010\u0010)\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b)\u0010\u001aJ\u0010\u0010*\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b*\u0010\u001aJ\u0098\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u0010#J\u001a\u00103\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u00105\u001a\u0004\b6\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u00105\u001a\u0004\b7\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u00105\u001a\u0004\b8\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u00105\u001a\u0004\b9\u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010:\u001a\u0004\b;\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010<\u001a\u0004\b=\u0010!R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010>\u001a\u0004\b?\u0010#R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010:\u001a\u0004\b@\u0010\u001fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u001e\u0010A\u001a\u0004\bB\u0010&R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u00105\u001a\u0004\bC\u0010\u001aR\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010<\u001a\u0004\bD\u0010!R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\bE\u0010\u001aR\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u00105\u001a\u0004\bF\u0010\u001a¨\u0006G"}, d2 = {"Landroidx/compose/ui/input/pointer/i0;", "", "Landroidx/compose/ui/input/pointer/e0;", "id", "", "uptime", "Lo0/g;", "positionOnScreen", "position", "", "down", "", "pressure", "Landroidx/compose/ui/input/pointer/t0;", "type", "activeHover", "", "Landroidx/compose/ui/input/pointer/e;", "historical", "scrollDelta", "scaleGestureFactor", "panGestureOffset", "originalEventPosition", "<init>", "(JJJJZFIZLjava/util/List;JFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()J", "f", "g", "h", "i", "()Z", "j", "()F", "k", "()I", "l", "m", "()Ljava/util/List;", "b", "c", "d", "e", "n", "(JJJJZFIZLjava/util/List;JFJJ)Landroidx/compose/ui/input/pointer/i0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "J", "s", "B", "w", "v", "Z", "q", "F", "x", "I", "A", "p", "Ljava/util/List;", "r", "z", "y", "u", "t", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class i0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f33885n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f33888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f33889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f33890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f33891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f33892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f33893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final List<e> f33894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f33895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f33896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f33897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f33898m;

    public /* synthetic */ i0(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, float f11, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, z10, f10, i10, z11, list, j14, f11, j15, j16);
    }

    public static i0 o(i0 i0Var, long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, float f11, long j15, long j16, int i11, Object obj) {
        long j17 = (i11 & 1) != 0 ? i0Var.f33886a : j10;
        long j18 = (i11 & 2) != 0 ? i0Var.f33887b : j11;
        long j19 = (i11 & 4) != 0 ? i0Var.f33888c : j12;
        long j20 = (i11 & 8) != 0 ? i0Var.f33889d : j13;
        boolean z12 = (i11 & 16) != 0 ? i0Var.f33890e : z10;
        float f12 = (i11 & 32) != 0 ? i0Var.f33891f : f10;
        int i12 = (i11 & 64) != 0 ? i0Var.f33892g : i10;
        boolean z13 = (i11 & 128) != 0 ? i0Var.f33893h : z11;
        List list2 = (i11 & 256) != 0 ? i0Var.f33894i : list;
        long j21 = j17;
        long j22 = (i11 & 512) != 0 ? i0Var.f33895j : j14;
        float f13 = (i11 & 1024) != 0 ? i0Var.f33896k : f11;
        long j23 = j22;
        long j24 = (i11 & 2048) != 0 ? i0Var.f33897l : j15;
        long j25 = (i11 & 4096) != 0 ? i0Var.f33898m : j16;
        i0Var.getClass();
        return new i0(j21, j18, j19, j20, z12, f12, i12, z13, list2, j23, f13, j24, j25);
    }

    public final int A() {
        return this.f33892g;
    }

    public final long B() {
        return this.f33887b;
    }

    public final long a() {
        return this.f33886a;
    }

    public final long b() {
        return this.f33895j;
    }

    public final float c() {
        return this.f33896k;
    }

    public final long d() {
        return this.f33897l;
    }

    public final long e() {
        return this.f33898m;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return e0.d(this.f33886a, i0Var.f33886a) && this.f33887b == i0Var.f33887b && o0.g.l(this.f33888c, i0Var.f33888c) && o0.g.l(this.f33889d, i0Var.f33889d) && this.f33890e == i0Var.f33890e && Float.compare(this.f33891f, i0Var.f33891f) == 0 && this.f33892g == i0Var.f33892g && this.f33893h == i0Var.f33893h && Intrinsics.g(this.f33894i, i0Var.f33894i) && o0.g.l(this.f33895j, i0Var.f33895j) && Float.compare(this.f33896k, i0Var.f33896k) == 0 && o0.g.l(this.f33897l, i0Var.f33897l) && o0.g.l(this.f33898m, i0Var.f33898m);
    }

    public final long f() {
        return this.f33887b;
    }

    public final long g() {
        return this.f33888c;
    }

    public final long h() {
        return this.f33889d;
    }

    public int hashCode() {
        return Long.hashCode(this.f33898m) + h4.a(this.f33897l, androidx.compose.animation.v0.a(this.f33896k, h4.a(this.f33895j, c5.a(this.f33894i, y2.a(this.f33893h, r1.a(this.f33892g, androidx.compose.animation.v0.a(this.f33891f, y2.a(this.f33890e, h4.a(this.f33889d, h4.a(this.f33888c, h4.a(this.f33887b, Long.hashCode(this.f33886a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final boolean i() {
        return this.f33890e;
    }

    public final float j() {
        return this.f33891f;
    }

    public final int k() {
        return this.f33892g;
    }

    public final boolean l() {
        return this.f33893h;
    }

    @qd.l
    public final List<e> m() {
        return this.f33894i;
    }

    @qd.l
    public final i0 n(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, @qd.l List<e> list, long j14, float f11, long j15, long j16) {
        return new i0(j10, j11, j12, j13, z10, f10, i10, z11, list, j14, f11, j15, j16);
    }

    public final boolean p() {
        return this.f33893h;
    }

    public final boolean q() {
        return this.f33890e;
    }

    @qd.l
    public final List<e> r() {
        return this.f33894i;
    }

    public final long s() {
        return this.f33886a;
    }

    public final long t() {
        return this.f33898m;
    }

    @qd.l
    public String toString() {
        return "PointerInputEventData(id=" + ((Object) e0.g(this.f33886a)) + ", uptime=" + this.f33887b + ", positionOnScreen=" + ((Object) o0.g.z(this.f33888c)) + ", position=" + ((Object) o0.g.z(this.f33889d)) + ", down=" + this.f33890e + ", pressure=" + this.f33891f + ", type=" + ((Object) t0.k(this.f33892g)) + ", activeHover=" + this.f33893h + ", historical=" + this.f33894i + ", scrollDelta=" + ((Object) o0.g.z(this.f33895j)) + ", scaleGestureFactor=" + this.f33896k + ", panGestureOffset=" + ((Object) o0.g.z(this.f33897l)) + ", originalEventPosition=" + ((Object) o0.g.z(this.f33898m)) + ')';
    }

    public final long u() {
        return this.f33897l;
    }

    public final long v() {
        return this.f33889d;
    }

    public final long w() {
        return this.f33888c;
    }

    public final float x() {
        return this.f33891f;
    }

    public final float y() {
        return this.f33896k;
    }

    public final long z() {
        return this.f33895j;
    }

    private i0(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List<e> list, long j14, float f11, long j15, long j16) {
        this.f33886a = j10;
        this.f33887b = j11;
        this.f33888c = j12;
        this.f33889d = j13;
        this.f33890e = z10;
        this.f33891f = f10;
        this.f33892g = i10;
        this.f33893h = z11;
        this.f33894i = list;
        this.f33895j = j14;
        this.f33896k = f11;
        this.f33897l = j15;
        this.f33898m = j16;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i0(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, float f11, long j15, long j16, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        long j17;
        long j18;
        boolean z12 = (i11 & 128) != 0 ? false : z11;
        List arrayList = (i11 & 256) != 0 ? new ArrayList() : list;
        if ((i11 & 512) != 0) {
            o0.g.f114490b.getClass();
            j17 = o0.g.f114491c;
        } else {
            j17 = j14;
        }
        if ((i11 & 4096) != 0) {
            o0.g.f114490b.getClass();
            j18 = o0.g.f114491c;
        } else {
            j18 = j16;
        }
        this(j10, j11, j12, j13, z10, f10, i10, z12, arrayList, j17, f11, j15, j18);
    }
}
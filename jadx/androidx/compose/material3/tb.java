package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NavigationDrawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0013\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b%\u0010\u001e¨\u0006&"}, d2 = {"Landroidx/compose/material3/tb;", "Landroidx/compose/material3/en;", "Landroidx/compose/ui/graphics/h2;", "selectedIconColor", "unselectedIconColor", "selectedTextColor", "unselectedTextColor", "selectedContainerColor", "unselectedContainerColor", "selectedBadgeColor", "unselectedBadgeColor", "<init>", "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "selected", "Landroidx/compose/runtime/d9;", "d", "(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "c", "a", "b", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "g", "()J", "k", "h", "l", "e", "f", "j", "i", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class tb implements en {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f27584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f27585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f27586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f27587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f27588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f27589h;

    public /* synthetic */ tb(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17);
    }

    @Override // androidx.compose.material3.en
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> a(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-433512770);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-433512770, i10, -1, "androidx.compose.material3.DefaultDrawerItemsColor.containerColor (NavigationDrawer.kt:1242)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f27586e : this.f27587f), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material3.en
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> b(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-561675044);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-561675044, i10, -1, "androidx.compose.material3.DefaultDrawerItemsColor.badgeColor (NavigationDrawer.kt:1249)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f27588g : this.f27589h), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material3.en
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> c(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1275109558);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1275109558, i10, -1, "androidx.compose.material3.DefaultDrawerItemsColor.textColor (NavigationDrawer.kt:1237)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f27584c : this.f27585d), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material3.en
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1141354218);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1141354218, i10, -1, "androidx.compose.material3.DefaultDrawerItemsColor.iconColor (NavigationDrawer.kt:1232)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f27582a : this.f27583b), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    public final long e() {
        return this.f27588g;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tb)) {
            return false;
        }
        tb tbVar = (tb) obj;
        if (androidx.compose.ui.graphics.h2.y(this.f27582a, tbVar.f27582a) && ULong.o(this.f27583b, tbVar.f27583b) && ULong.o(this.f27584c, tbVar.f27584c) && ULong.o(this.f27585d, tbVar.f27585d) && ULong.o(this.f27586e, tbVar.f27586e) && ULong.o(this.f27587f, tbVar.f27587f) && ULong.o(this.f27588g, tbVar.f27588g)) {
            return ULong.o(this.f27589h, tbVar.f27589h);
        }
        return false;
    }

    public final long f() {
        return this.f27586e;
    }

    public final long g() {
        return this.f27582a;
    }

    public final long h() {
        return this.f27584c;
    }

    public int hashCode() {
        return ULong.u(this.f27589h) + androidx.compose.animation.d1.a(this.f27588g, androidx.compose.animation.d1.a(this.f27587f, androidx.compose.animation.d1.a(this.f27586e, androidx.compose.animation.d1.a(this.f27585d, androidx.compose.animation.d1.a(this.f27584c, androidx.compose.animation.d1.a(this.f27583b, androidx.compose.ui.graphics.h2.K(this.f27582a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f27589h;
    }

    public final long j() {
        return this.f27587f;
    }

    public final long k() {
        return this.f27583b;
    }

    public final long l() {
        return this.f27585d;
    }

    private tb(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        this.f27582a = j10;
        this.f27583b = j11;
        this.f27584c = j12;
        this.f27585d = j13;
        this.f27586e = j14;
        this.f27587f = j15;
        this.f27588g = j16;
        this.f27589h = j17;
    }
}
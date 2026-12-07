package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\tHÂ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ>\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010\u0013J\u001a\u0010(\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010-R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010.¨\u0006/"}, d2 = {"Landroidx/compose/material3/f6;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/material3/i6;", "Landroidx/compose/material3/k;", "state", "", "autoSwitchToMinute", "Landroidx/compose/material3/h80;", "selection", "Landroidx/compose/animation/core/n;", "", "animationSpec", "<init>", "(Landroidx/compose/material3/k;ZILandroidx/compose/animation/core/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/material3/k;", "f", "()Z", "g", "()I", "h", "()Landroidx/compose/animation/core/n;", "l", "()Landroidx/compose/material3/i6;", "node", "", "m", "(Landroidx/compose/material3/i6;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "j", "(Landroidx/compose/material3/k;ZILandroidx/compose/animation/core/n;)Landroidx/compose/material3/f6;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/material3/k;", "d", "Z", "I", "Landroidx/compose/animation/core/n;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class f6 extends androidx.compose.ui.node.g1<i6> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f21936g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final k f21937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f21938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f21940f;

    public /* synthetic */ f6(k kVar, boolean z10, int i10, androidx.compose.animation.core.n nVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, z10, i10, nVar);
    }

    private final k e() {
        return this.f21937c;
    }

    private final boolean f() {
        return this.f21938d;
    }

    private final int g() {
        return this.f21939e;
    }

    private final androidx.compose.animation.core.n<Float> h() {
        return this.f21940f;
    }

    public static f6 k(f6 f6Var, k kVar, boolean z10, int i10, androidx.compose.animation.core.n nVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            kVar = f6Var.f21937c;
        }
        if ((i11 & 2) != 0) {
            z10 = f6Var.f21938d;
        }
        if ((i11 & 4) != 0) {
            i10 = f6Var.f21939e;
        }
        if ((i11 & 8) != 0) {
            nVar = f6Var.f21940f;
        }
        f6Var.getClass();
        return new f6(kVar, z10, i10, nVar);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f6)) {
            return false;
        }
        f6 f6Var = (f6) obj;
        return Intrinsics.g(this.f21937c, f6Var.f21937c) && this.f21938d == f6Var.f21938d && this.f21939e == f6Var.f21939e && Intrinsics.g(this.f21940f, f6Var.f21940f);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f21940f.hashCode() + androidx.compose.animation.core.r1.a(this.f21939e, androidx.compose.animation.y2.a(this.f21938d, this.f21937c.hashCode() * 31, 31), 31);
    }

    @qd.l
    public final f6 j(@qd.l k kVar, boolean z10, int i10, @qd.l androidx.compose.animation.core.n<Float> nVar) {
        return new f6(kVar, z10, i10, nVar);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public i6 a() {
        return new i6(this.f21937c, this.f21938d, this.f21939e, this.f21940f, null);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l i6 i6Var) {
        i6Var.Dc(this.f21937c, this.f21938d, this.f21939e, this.f21940f);
    }

    @qd.l
    public String toString() {
        return "ClockDialModifier(state=" + this.f21937c + ", autoSwitchToMinute=" + this.f21938d + ", selection=" + ((Object) h80.i(this.f21939e)) + ", animationSpec=" + this.f21940f + ')';
    }

    private f6(k kVar, boolean z10, int i10, androidx.compose.animation.core.n<Float> nVar) {
        this.f21937c = kVar;
        this.f21938d = z10;
        this.f21939e = i10;
        this.f21940f = nVar;
    }
}
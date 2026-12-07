package androidx.compose.material;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001b¨\u0006\""}, d2 = {"Landroidx/compose/material/o7;", "Landroidx/compose/material/gm;", "Landroidx/compose/ui/graphics/h2;", "checkedThumbColor", "checkedTrackColor", "uncheckedThumbColor", "uncheckedTrackColor", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "<init>", "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "checked", "Landroidx/compose/runtime/d9;", "b", "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "a", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "c", "d", "e", "f", "g", "h", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class o7 implements gm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f18350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f18351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f18352h;

    public /* synthetic */ o7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17);
    }

    @Override // androidx.compose.material.gm
    @androidx.compose.runtime.internal.k0(endOffset = 16156, key = -1176343362, startOffset = 15815)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> a(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1176343362);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1176343362, i10, -1, "androidx.compose.material.DefaultSwitchColors.trackColor (Switch.kt:378)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? z11 ? this.f18346b : this.f18348d : z11 ? this.f18350f : this.f18352h), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.gm
    @androidx.compose.runtime.internal.k0(endOffset = 15784, key = -66424183, startOffset = 15443)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> b(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-66424183);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-66424183, i10, -1, "androidx.compose.material.DefaultSwitchColors.thumbColor (Switch.kt:367)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? z11 ? this.f18345a : this.f18347c : z11 ? this.f18349e : this.f18351g), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o7.class != obj.getClass()) {
            return false;
        }
        o7 o7Var = (o7) obj;
        return androidx.compose.ui.graphics.h2.y(this.f18345a, o7Var.f18345a) && ULong.o(this.f18346b, o7Var.f18346b) && ULong.o(this.f18347c, o7Var.f18347c) && ULong.o(this.f18348d, o7Var.f18348d) && ULong.o(this.f18349e, o7Var.f18349e) && ULong.o(this.f18350f, o7Var.f18350f) && ULong.o(this.f18351g, o7Var.f18351g) && ULong.o(this.f18352h, o7Var.f18352h);
    }

    public int hashCode() {
        return ULong.u(this.f18352h) + androidx.compose.animation.d1.a(this.f18351g, androidx.compose.animation.d1.a(this.f18350f, androidx.compose.animation.d1.a(this.f18349e, androidx.compose.animation.d1.a(this.f18348d, androidx.compose.animation.d1.a(this.f18347c, androidx.compose.animation.d1.a(this.f18346b, androidx.compose.ui.graphics.h2.K(this.f18345a) * 31, 31), 31), 31), 31), 31), 31);
    }

    private o7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        this.f18345a = j10;
        this.f18346b = j11;
        this.f18347c = j12;
        this.f18348d = j13;
        this.f18349e = j14;
        this.f18350f = j15;
        this.f18351g = j16;
        this.f18352h = j17;
    }
}
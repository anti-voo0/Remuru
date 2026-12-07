package androidx.compose.material;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001f¨\u0006'"}, d2 = {"Landroidx/compose/material/n7;", "Landroidx/compose/material/oi;", "Landroidx/compose/ui/graphics/h2;", "thumbColor", "disabledThumbColor", "activeTrackColor", "inactiveTrackColor", "disabledActiveTrackColor", "disabledInactiveTrackColor", "activeTickColor", "inactiveTickColor", "disabledActiveTickColor", "disabledInactiveTickColor", "<init>", "(JJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/runtime/d9;", "c", "(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "active", "a", "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "b", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "d", "e", "f", "g", "h", "i", "j", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class n7 implements oi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f18255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f18256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f18257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f18258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f18259j;

    public /* synthetic */ n7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19);
    }

    @Override // androidx.compose.material.oi
    @androidx.compose.runtime.internal.k0(endOffset = 48583, key = 1575395620, startOffset = 48249)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> a(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1575395620);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1575395620, i10, -1, "androidx.compose.material.DefaultSliderColors.trackColor (Slider.kt:1191)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? z11 ? this.f18252c : this.f18253d : z11 ? this.f18254e : this.f18255f), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.oi
    @androidx.compose.runtime.internal.k0(endOffset = 48943, key = -1491563694, startOffset = 48614)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> b(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1491563694);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1491563694, i10, -1, "androidx.compose.material.DefaultSliderColors.tickColor (Slider.kt:1202)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? z11 ? this.f18256g : this.f18257h : z11 ? this.f18258i : this.f18259j), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.oi
    @androidx.compose.runtime.internal.k0(endOffset = 48218, key = -1733795637, startOffset = 48079)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> c(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1733795637);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1733795637, i10, -1, "androidx.compose.material.DefaultSliderColors.thumbColor (Slider.kt:1186)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f18250a : this.f18251b), h0Var, 0);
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
        if (obj == null || n7.class != obj.getClass()) {
            return false;
        }
        n7 n7Var = (n7) obj;
        return androidx.compose.ui.graphics.h2.y(this.f18250a, n7Var.f18250a) && ULong.o(this.f18251b, n7Var.f18251b) && ULong.o(this.f18252c, n7Var.f18252c) && ULong.o(this.f18253d, n7Var.f18253d) && ULong.o(this.f18254e, n7Var.f18254e) && ULong.o(this.f18255f, n7Var.f18255f) && ULong.o(this.f18256g, n7Var.f18256g) && ULong.o(this.f18257h, n7Var.f18257h) && ULong.o(this.f18258i, n7Var.f18258i) && ULong.o(this.f18259j, n7Var.f18259j);
    }

    public int hashCode() {
        return ULong.u(this.f18259j) + androidx.compose.animation.d1.a(this.f18258i, androidx.compose.animation.d1.a(this.f18257h, androidx.compose.animation.d1.a(this.f18256g, androidx.compose.animation.d1.a(this.f18255f, androidx.compose.animation.d1.a(this.f18254e, androidx.compose.animation.d1.a(this.f18253d, androidx.compose.animation.d1.a(this.f18252c, androidx.compose.animation.d1.a(this.f18251b, androidx.compose.ui.graphics.h2.K(this.f18250a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    private n7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        this.f18250a = j10;
        this.f18251b = j11;
        this.f18252c = j12;
        this.f18253d = j13;
        this.f18254e = j14;
        this.f18255f = j15;
        this.f18256g = j16;
        this.f18257h = j17;
        this.f18258i = j18;
        this.f18259j = j19;
    }
}
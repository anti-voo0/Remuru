package androidx.compose.material;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@ga
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/compose/material/h7;", "Landroidx/compose/material/n5;", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "leadingIconContentColor", "disabledBackgroundColor", "disabledContentColor", "disabledLeadingIconContentColor", "<init>", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/runtime/d9;", "a", "(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "b", "c", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "d", "e", "f", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h7 implements n5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f17412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f17413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f17414f;

    public /* synthetic */ h7(long j10, long j11, long j12, long j13, long j14, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15);
    }

    @Override // androidx.compose.material.n5
    @androidx.compose.runtime.internal.k0(endOffset = 27034, key = -1593588247, startOffset = 26880)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> a(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1593588247);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1593588247, i10, -1, "androidx.compose.material.DefaultChipColors.backgroundColor (Chip.kt:576)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f17409a : this.f17412d), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.n5
    @androidx.compose.runtime.internal.k0(endOffset = 27210, key = 483145880, startOffset = 27065)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> b(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(483145880);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(483145880, i10, -1, "androidx.compose.material.DefaultChipColors.contentColor (Chip.kt:581)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f17410b : this.f17413e), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.n5
    @androidx.compose.runtime.internal.k0(endOffset = 27441, key = 1955749013, startOffset = 27241)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> c(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1955749013);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1955749013, i10, -1, "androidx.compose.material.DefaultChipColors.leadingIconContentColor (Chip.kt:586)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f17411c : this.f17414f), h0Var, 0);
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
        if (obj == null || h7.class != obj.getClass()) {
            return false;
        }
        h7 h7Var = (h7) obj;
        return androidx.compose.ui.graphics.h2.y(this.f17409a, h7Var.f17409a) && ULong.o(this.f17410b, h7Var.f17410b) && ULong.o(this.f17411c, h7Var.f17411c) && ULong.o(this.f17412d, h7Var.f17412d) && ULong.o(this.f17413e, h7Var.f17413e) && ULong.o(this.f17414f, h7Var.f17414f);
    }

    public int hashCode() {
        return ULong.u(this.f17414f) + androidx.compose.animation.d1.a(this.f17413e, androidx.compose.animation.d1.a(this.f17412d, androidx.compose.animation.d1.a(this.f17411c, androidx.compose.animation.d1.a(this.f17410b, androidx.compose.ui.graphics.h2.K(this.f17409a) * 31, 31), 31), 31), 31);
    }

    private h7(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f17409a = j10;
        this.f17410b = j11;
        this.f17411c = j12;
        this.f17412d = j13;
        this.f17413e = j14;
        this.f17414f = j15;
    }
}
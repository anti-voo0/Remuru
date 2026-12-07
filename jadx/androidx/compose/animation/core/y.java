package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@x0
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010\"\b\b\u0001\u0010\r*\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/animation/core/y;", "T", "Landroidx/compose/animation/core/k0;", "Landroidx/compose/animation/core/a0;", "mode", "", "durationMillis", "delayMillis", "Landroidx/compose/animation/core/l0;", "easing", "<init>", "(IIILandroidx/compose/animation/core/l0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/z4;", "a", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/z4;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "I", "k", "b", "i", "c", "h", "d", "Landroidx/compose/animation/core/l0;", "j", "()Landroidx/compose/animation/core/l0;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y<T> implements k0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7017e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final l0 f7021d;

    public /* synthetic */ y(int i10, int i11, int i12, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, l0Var);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (this.f7018a == yVar.f7018a && this.f7019b == yVar.f7019b && this.f7020c == yVar.f7020c) {
            return Intrinsics.g(this.f7021d, yVar.f7021d);
        }
        return false;
    }

    public final int h() {
        return this.f7020c;
    }

    public int hashCode() {
        return this.f7021d.hashCode() + (((((Integer.hashCode(this.f7018a) * 31) + this.f7019b) * 31) + this.f7020c) * 31);
    }

    public final int i() {
        return this.f7019b;
    }

    @qd.l
    public final l0 j() {
        return this.f7021d;
    }

    public final int k() {
        return this.f7018a;
    }

    private y(int i10, int i11, int i12, l0 l0Var) {
        this.f7018a = i10;
        this.f7019b = i11;
        this.f7020c = i12;
        this.f7021d = l0Var;
    }

    @Override // androidx.compose.animation.core.n
    @qd.l
    public <V extends v> z4<V> a(@qd.l b4<T, V> b4Var) {
        return new f5(androidx.collection.n0.f(0, this.f7019b), androidx.collection.r0.c(), this.f7019b, this.f7020c, this.f7021d, this.f7018a, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public y(int i10, int i11, int i12, l0 l0Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i13 & 1) != 0) {
            a0.f6396b.getClass();
            i10 = a0.b();
        }
        this(i10, (i13 & 2) != 0 ? 300 : i11, (i13 & 4) != 0 ? 0 : i12, (i13 & 8) != 0 ? v0.d() : l0Var);
    }
}
package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: DecayAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\b*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/animation/core/h0;", "T", "Landroidx/compose/animation/core/g0;", "Landroidx/compose/animation/core/b1;", "floatDecaySpec", "<init>", "(Landroidx/compose/animation/core/b1;)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "typeConverter", "Landroidx/compose/animation/core/y4;", "a", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/y4;", "Landroidx/compose/animation/core/b1;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h0<T> implements g0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b1 f6626a;

    public h0(@qd.l b1 b1Var) {
        this.f6626a = b1Var;
    }

    @Override // androidx.compose.animation.core.g0
    @qd.l
    public <V extends v> y4<V> a(@qd.l b4<T, V> b4Var) {
        return new c5(this.f6626a);
    }
}
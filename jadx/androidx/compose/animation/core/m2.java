package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\b*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Landroidx/compose/animation/core/m2;", "T", "Landroidx/compose/animation/core/k0;", "", "delay", "<init>", "(I)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/z4;", "a", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/z4;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "I", "h", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m2<T> implements k0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6814b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6815a;

    public m2() {
        this(0, 1, null);
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof m2) && ((m2) obj).f6815a == this.f6815a;
    }

    public final int h() {
        return this.f6815a;
    }

    public int hashCode() {
        return this.f6815a;
    }

    public m2(int i10) {
        this.f6815a = i10;
    }

    @Override // androidx.compose.animation.core.n
    @qd.l
    public <V extends v> z4<V> a(@qd.l b4<T, V> b4Var) {
        return new i5(this.f6815a);
    }

    public /* synthetic */ m2(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
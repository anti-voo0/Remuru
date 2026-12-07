package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f\"\b\b\u0001\u0010\t*\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/animation/core/t2;", "T", "Landroidx/compose/animation/core/n;", "animationSpec", "", "startDelayNanos", "<init>", "(Landroidx/compose/animation/core/n;J)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/w4;", "a", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/animation/core/n;", "h", "()Landroidx/compose/animation/core/n;", "b", "J", "i", "()J", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class t2<T> implements n<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n<T> f6953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6954b;

    public t2(@qd.l n<T> nVar, long j10) {
        this.f6953a = nVar;
        this.f6954b = j10;
    }

    @Override // androidx.compose.animation.core.n
    @qd.l
    public <V extends v> w4<V> a(@qd.l b4<T, V> b4Var) {
        return new u2(this.f6953a.a(b4Var), this.f6954b);
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof t2)) {
            return false;
        }
        t2 t2Var = (t2) obj;
        return t2Var.f6954b == this.f6954b && Intrinsics.g(t2Var.f6953a, this.f6953a);
    }

    @qd.l
    public final n<T> h() {
        return this.f6953a;
    }

    public int hashCode() {
        return Long.hashCode(this.f6954b) + (this.f6953a.hashCode() * 31);
    }

    public final long i() {
        return this.f6954b;
    }
}
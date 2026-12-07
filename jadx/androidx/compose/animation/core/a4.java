package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\"\b\b\u0001\u0010\u000b*\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/animation/core/a4;", "T", "Landroidx/compose/animation/core/k0;", "", "durationMillis", "delay", "Landroidx/compose/animation/core/l0;", "easing", "<init>", "(IILandroidx/compose/animation/core/l0;)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/k5;", "k", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/k5;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "i", "b", "h", "c", "Landroidx/compose/animation/core/l0;", "j", "()Landroidx/compose/animation/core/l0;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a4<T> implements k0<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6401d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final l0 f6404c;

    public a4() {
        this(0, 0, null, 7, null);
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof a4) {
            a4 a4Var = (a4) obj;
            if (a4Var.f6402a == this.f6402a && a4Var.f6403b == this.f6403b && Intrinsics.g(a4Var.f6404c, this.f6404c)) {
                return true;
            }
        }
        return false;
    }

    public final int h() {
        return this.f6403b;
    }

    public int hashCode() {
        return ((this.f6404c.hashCode() + (this.f6402a * 31)) * 31) + this.f6403b;
    }

    public final int i() {
        return this.f6402a;
    }

    @qd.l
    public final l0 j() {
        return this.f6404c;
    }

    @Override // androidx.compose.animation.core.k0, androidx.compose.animation.core.z0, androidx.compose.animation.core.n
    @qd.l
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public <V extends v> k5<V> a(@qd.l b4<T, V> b4Var) {
        return new k5<>(this.f6402a, this.f6403b, this.f6404c);
    }

    public a4(int i10, int i11, @qd.l l0 l0Var) {
        this.f6402a = i10;
        this.f6403b = i11;
        this.f6404c = l0Var;
    }

    public /* synthetic */ a4(int i10, int i11, l0 l0Var, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 300 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? v0.d() : l0Var);
    }
}
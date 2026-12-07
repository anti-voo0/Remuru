package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0010J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Landroidx/compose/animation/core/e5;", "Landroidx/compose/animation/core/v;", "V", "", "vectorValue", "Landroidx/compose/animation/core/l0;", "easing", "Landroidx/compose/animation/core/a0;", "arcMode", "<init>", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Landroidx/compose/animation/core/v;", "b", "()Landroidx/compose/animation/core/l0;", "c", "()I", "d", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/l0;I)Landroidx/compose/animation/core/e5;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/animation/core/v;", "h", "Landroidx/compose/animation/core/l0;", "g", "I", "f", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class e5<V extends v> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6549d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final V f6550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final l0 f6551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6552c;

    public /* synthetic */ e5(v vVar, l0 l0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(vVar, l0Var, i10);
    }

    public static e5 e(e5 e5Var, v vVar, l0 l0Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            vVar = e5Var.f6550a;
        }
        if ((i11 & 2) != 0) {
            l0Var = e5Var.f6551b;
        }
        if ((i11 & 4) != 0) {
            i10 = e5Var.f6552c;
        }
        e5Var.getClass();
        return new e5(vVar, l0Var, i10);
    }

    @qd.l
    public final V a() {
        return this.f6550a;
    }

    @qd.l
    public final l0 b() {
        return this.f6551b;
    }

    public final int c() {
        return this.f6552c;
    }

    @qd.l
    public final e5<V> d(@qd.l V v10, @qd.l l0 l0Var, int i10) {
        return new e5<>(v10, l0Var, i10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e5)) {
            return false;
        }
        e5 e5Var = (e5) obj;
        return Intrinsics.g(this.f6550a, e5Var.f6550a) && Intrinsics.g(this.f6551b, e5Var.f6551b) && this.f6552c == e5Var.f6552c;
    }

    public final int f() {
        return this.f6552c;
    }

    @qd.l
    public final l0 g() {
        return this.f6551b;
    }

    @qd.l
    public final V h() {
        return this.f6550a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f6552c) + ((this.f6551b.hashCode() + (this.f6550a.hashCode() * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f6550a + ", easing=" + this.f6551b + ", arcMode=" + ((Object) a0.i(this.f6552c)) + ')';
    }

    private e5(V v10, l0 l0Var, int i10) {
        this.f6550a = v10;
        this.f6551b = l0Var;
        this.f6552c = i10;
    }
}
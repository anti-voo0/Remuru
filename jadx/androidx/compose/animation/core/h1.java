package androidx.compose.animation.core;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\b\u0017\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010\"\b\b\u0001\u0010\r*\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/compose/animation/core/h1;", "T", "Landroidx/compose/animation/core/n;", "Landroidx/compose/animation/core/k0;", "animation", "Landroidx/compose/animation/core/g2;", "repeatMode", "<init>", "(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;)V", "Landroidx/compose/animation/core/v2;", "initialStartOffset", "(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/w4;", "a", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/animation/core/k0;", "h", "()Landroidx/compose/animation/core/k0;", "b", "Landroidx/compose/animation/core/g2;", "j", "()Landroidx/compose/animation/core/g2;", "c", "J", "i", "()J", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class h1<T> implements n<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6627d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k0<T> f6628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g2 f6629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6630c;

    public /* synthetic */ h1(k0 k0Var, g2 g2Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(k0Var, g2Var, j10);
    }

    @Override // androidx.compose.animation.core.n
    @qd.l
    public <V extends v> w4<V> a(@qd.l b4<T, V> b4Var) {
        return new d5(this.f6628a.a((b4) b4Var), this.f6629b, this.f6630c, (DefaultConstructorMarker) null);
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof h1) {
            h1 h1Var = (h1) obj;
            if (Intrinsics.g(h1Var.f6628a, this.f6628a) && h1Var.f6629b == this.f6629b && v2.f(h1Var.f6630c, this.f6630c)) {
                return true;
            }
        }
        return false;
    }

    @qd.l
    public final k0<T> h() {
        return this.f6628a;
    }

    public int hashCode() {
        return Long.hashCode(this.f6630c) + ((this.f6629b.hashCode() + (this.f6628a.hashCode() * 31)) * 31);
    }

    public final long i() {
        return this.f6630c;
    }

    @qd.l
    public final g2 j() {
        return this.f6629b;
    }

    private h1(k0<T> k0Var, g2 g2Var, long j10) {
        this.f6628a = k0Var;
        this.f6629b = g2Var;
        this.f6630c = j10;
        if (k0Var instanceof a4) {
            if (((a4) k0Var).i() != 0 || ((a4) k0Var).h() != 0) {
                return;
            }
        } else if (k0Var instanceof m2) {
            if (((m2) k0Var).h() != 0) {
                return;
            }
        } else if (k0Var instanceof s1) {
            if (((s1) k0Var).h().e() != 0 || ((s1) k0Var).h().d() != 0) {
                return;
            }
        } else if (k0Var instanceof u1) {
            if (((u1) k0Var).h().e() != 0 || ((u1) k0Var).h().d() != 0) {
                return;
            }
        } else if (!(k0Var instanceof y) || ((y) k0Var).i() != 0 || ((y) k0Var).h() != 0) {
            return;
        }
        throw new IllegalArgumentException("Animation to be infinitely repeated cannot have a 0-duration");
    }

    public /* synthetic */ h1(k0 k0Var, g2 g2Var, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(k0Var, (i10 & 2) != 0 ? g2.Restart : g2Var, (i10 & 4) != 0 ? v2.d(0, 0, 2, null) : j10);
    }

    public /* synthetic */ h1(k0 k0Var, g2 g2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(k0Var, (i10 & 2) != 0 ? g2.Restart : g2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This constructor has been deprecated")
    public /* synthetic */ h1(k0 k0Var, g2 g2Var) {
        this(k0Var, g2Var, v2.d(0, 0, 2, null));
    }
}
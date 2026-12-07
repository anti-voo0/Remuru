package androidx.compose.animation.core;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B)\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ3\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\b\b\u0001\u0010\u000f*\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/animation/core/h2;", "T", "Landroidx/compose/animation/core/z0;", "", "iterations", "Landroidx/compose/animation/core/k0;", "animation", "Landroidx/compose/animation/core/g2;", "repeatMode", "<init>", "(ILandroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;)V", "Landroidx/compose/animation/core/v2;", "initialStartOffset", "(ILandroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/a5;", "a", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/a5;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "I", "j", "b", "Landroidx/compose/animation/core/k0;", "h", "()Landroidx/compose/animation/core/k0;", "c", "Landroidx/compose/animation/core/g2;", "k", "()Landroidx/compose/animation/core/g2;", "d", "J", "i", "()J", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h2<T> implements z0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6631e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final k0<T> f6633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final g2 f6634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f6635d;

    public /* synthetic */ h2(int i10, k0 k0Var, g2 g2Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, k0Var, g2Var, j10);
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof h2) {
            h2 h2Var = (h2) obj;
            if (h2Var.f6632a == this.f6632a && Intrinsics.g(h2Var.f6633b, this.f6633b) && h2Var.f6634c == this.f6634c && v2.f(h2Var.f6635d, this.f6635d)) {
                return true;
            }
        }
        return false;
    }

    @qd.l
    public final k0<T> h() {
        return this.f6633b;
    }

    public int hashCode() {
        return Long.hashCode(this.f6635d) + ((this.f6634c.hashCode() + ((this.f6633b.hashCode() + (this.f6632a * 31)) * 31)) * 31);
    }

    public final long i() {
        return this.f6635d;
    }

    public final int j() {
        return this.f6632a;
    }

    @qd.l
    public final g2 k() {
        return this.f6634c;
    }

    private h2(int i10, k0<T> k0Var, g2 g2Var, long j10) {
        this.f6632a = i10;
        this.f6633b = k0Var;
        this.f6634c = g2Var;
        this.f6635d = j10;
    }

    @Override // androidx.compose.animation.core.n
    @qd.l
    public <V extends v> a5<V> a(@qd.l b4<T, V> b4Var) {
        return new h5(this.f6632a, this.f6633b.a((b4) b4Var), this.f6634c, this.f6635d, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ h2(int i10, k0 k0Var, g2 g2Var, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, k0Var, (i11 & 4) != 0 ? g2.Restart : g2Var, (i11 & 8) != 0 ? v2.d(0, 0, 2, null) : j10);
    }

    public /* synthetic */ h2(int i10, k0 k0Var, g2 g2Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, k0Var, (i11 & 4) != 0 ? g2.Restart : g2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This constructor has been deprecated")
    public /* synthetic */ h2(int i10, k0 k0Var, g2 g2Var) {
        this(i10, k0Var, g2Var, v2.d(0, 0, 2, null));
    }
}
package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DecayAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0011\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010\u0019\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0016\u0010\u001a\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u0013\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/animation/core/c5;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/y4;", "Landroidx/compose/animation/core/b1;", "floatDecaySpec", "<init>", "(Landroidx/compose/animation/core/b1;)V", "", "playTimeNanos", "initialValue", "initialVelocity", "e", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "c", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J", "b", "d", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "a", "Landroidx/compose/animation/core/b1;", "f", "()Landroidx/compose/animation/core/b1;", "Landroidx/compose/animation/core/v;", "valueVector", "velocityVector", "targetVector", "", "F", "()F", "absVelocityThreshold", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class c5<V extends v> implements y4<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b1 f6512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V f6513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V f6514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private V f6515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f6516e;

    public c5(@qd.l b1 b1Var) {
        this.f6512a = b1Var;
        this.f6516e = b1Var.a();
    }

    @Override // androidx.compose.animation.core.y4
    public float a() {
        return this.f6516e;
    }

    @Override // androidx.compose.animation.core.y4
    @qd.l
    public V b(long j10, @qd.l V v10, @qd.l V v11) {
        if (this.f6514c == null) {
            this.f6514c = (V) v10.c();
        }
        V v12 = this.f6514c;
        if (v12 == null) {
            Intrinsics.S("velocityVector");
            throw null;
        }
        int iB = v12.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v13 = this.f6514c;
            if (v13 == null) {
                Intrinsics.S("velocityVector");
                throw null;
            }
            v13.e(i10, this.f6512a.b(j10, v10.a(i10), v11.a(i10)));
        }
        V v14 = this.f6514c;
        if (v14 != null) {
            return v14;
        }
        Intrinsics.S("velocityVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.y4
    public long c(@qd.l V v10, @qd.l V v11) {
        if (this.f6514c == null) {
            this.f6514c = (V) v10.c();
        }
        V v12 = this.f6514c;
        if (v12 == null) {
            Intrinsics.S("velocityVector");
            throw null;
        }
        int iB = v12.b();
        long jMax = 0;
        for (int i10 = 0; i10 < iB; i10++) {
            jMax = Math.max(jMax, this.f6512a.c(v10.a(i10), v11.a(i10)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.y4
    @qd.l
    public V d(@qd.l V v10, @qd.l V v11) {
        if (this.f6515d == null) {
            this.f6515d = (V) v10.c();
        }
        V v12 = this.f6515d;
        if (v12 == null) {
            Intrinsics.S("targetVector");
            throw null;
        }
        int iB = v12.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v13 = this.f6515d;
            if (v13 == null) {
                Intrinsics.S("targetVector");
                throw null;
            }
            v13.e(i10, this.f6512a.d(v10.a(i10), v11.a(i10)));
        }
        V v14 = this.f6515d;
        if (v14 != null) {
            return v14;
        }
        Intrinsics.S("targetVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.y4
    @qd.l
    public V e(long j10, @qd.l V v10, @qd.l V v11) {
        if (this.f6513b == null) {
            this.f6513b = (V) v10.c();
        }
        V v12 = this.f6513b;
        if (v12 == null) {
            Intrinsics.S("valueVector");
            throw null;
        }
        int iB = v12.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v13 = this.f6513b;
            if (v13 == null) {
                Intrinsics.S("valueVector");
                throw null;
            }
            v13.e(i10, this.f6512a.e(j10, v10.a(i10), v11.a(i10)));
        }
        V v14 = this.f6513b;
        if (v14 != null) {
            return v14;
        }
        Intrinsics.S("valueVector");
        throw null;
    }

    @qd.l
    public final b1 f() {
        return this.f6512a;
    }
}
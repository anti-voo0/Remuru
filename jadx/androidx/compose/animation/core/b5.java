package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ/\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0016\u0010\u001e\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001a¨\u0006\u001f"}, d2 = {"Landroidx/compose/animation/core/b5;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/a5;", "Landroidx/compose/animation/core/x;", "anims", "<init>", "(Landroidx/compose/animation/core/x;)V", "Landroidx/compose/animation/core/a1;", "anim", "(Landroidx/compose/animation/core/a1;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "i", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "g", "e", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "c", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J", "a", "Landroidx/compose/animation/core/x;", "b", "Landroidx/compose/animation/core/v;", "valueVector", "velocityVector", "d", "endVelocityVector", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class b5<V extends v> implements a5<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6455e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final x f6456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V f6457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V f6458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private V f6459d;

    /* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/animation/core/b5$a", "Landroidx/compose/animation/core/x;", "", "index", "Landroidx/compose/animation/core/a1;", "get", "(I)Landroidx/compose/animation/core/a1;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a1 f6460a;

        a(a1 a1Var) {
            this.f6460a = a1Var;
        }

        @Override // androidx.compose.animation.core.x
        public a1 get(int i10) {
            return this.f6460a;
        }
    }

    public b5(@qd.l x xVar) {
        this.f6456a = xVar;
    }

    @Override // androidx.compose.animation.core.w4
    public long c(@qd.l V v10, @qd.l V v11, @qd.l V v12) {
        int iB = v10.b();
        long jMax = 0;
        for (int i10 = 0; i10 < iB; i10++) {
            jMax = Math.max(jMax, this.f6456a.get(i10).c(v10.a(i10), v11.a(i10), v12.a(i10)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V e(@qd.l V v10, @qd.l V v11, @qd.l V v12) {
        if (this.f6459d == null) {
            this.f6459d = (V) v12.c();
        }
        V v13 = this.f6459d;
        if (v13 == null) {
            Intrinsics.S("endVelocityVector");
            throw null;
        }
        int iB = v13.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v14 = this.f6459d;
            if (v14 == null) {
                Intrinsics.S("endVelocityVector");
                throw null;
            }
            v14.e(i10, this.f6456a.get(i10).f(v10.a(i10), v11.a(i10), v12.a(i10)));
        }
        V v15 = this.f6459d;
        if (v15 != null) {
            return v15;
        }
        Intrinsics.S("endVelocityVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V g(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        if (this.f6458c == null) {
            this.f6458c = (V) v12.c();
        }
        V v13 = this.f6458c;
        if (v13 == null) {
            Intrinsics.S("velocityVector");
            throw null;
        }
        int iB = v13.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v14 = this.f6458c;
            if (v14 == null) {
                Intrinsics.S("velocityVector");
                throw null;
            }
            v14.e(i10, this.f6456a.get(i10).b(j10, v10.a(i10), v11.a(i10), v12.a(i10)));
        }
        V v15 = this.f6458c;
        if (v15 != null) {
            return v15;
        }
        Intrinsics.S("velocityVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V i(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        if (this.f6457b == null) {
            this.f6457b = (V) v10.c();
        }
        V v13 = this.f6457b;
        if (v13 == null) {
            Intrinsics.S("valueVector");
            throw null;
        }
        int iB = v13.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v14 = this.f6457b;
            if (v14 == null) {
                Intrinsics.S("valueVector");
                throw null;
            }
            v14.e(i10, this.f6456a.get(i10).g(j10, v10.a(i10), v11.a(i10), v12.a(i10)));
        }
        V v15 = this.f6457b;
        if (v15 != null) {
            return v15;
        }
        Intrinsics.S("valueVector");
        throw null;
    }

    public b5(@qd.l a1 a1Var) {
        this(new a(a1Var));
    }
}
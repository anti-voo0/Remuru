package androidx.compose.animation;

import androidx.compose.animation.core.n3;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnimatedVisibility.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/animation/r;", "Landroidx/compose/animation/q;", "Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/i0;", "transition", "<init>", "(Landroidx/compose/animation/core/n3;)V", "a", "Landroidx/compose/animation/core/n3;", "b", "()Landroidx/compose/animation/core/n3;", "f", "Landroidx/compose/runtime/e5;", "Landroidx/compose/ui/unit/v;", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/runtime/e5;", "targetSize", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class r implements q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7579c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private n3<i0> f7580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5<androidx.compose.ui.unit.v> f7581b;

    public r(@qd.l n3<i0> n3Var) {
        this.f7580a = n3Var;
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f7581b = y8.g(androidx.compose.ui.unit.v.b(androidx.compose.ui.unit.v.f37267c), null, 2, null);
    }

    @qd.l
    public final e5<androidx.compose.ui.unit.v> a() {
        return this.f7581b;
    }

    @Override // androidx.compose.animation.q
    @qd.l
    public n3<i0> b() {
        return this.f7580a;
    }

    public void f(@qd.l n3<i0> n3Var) {
        this.f7580a = n3Var;
    }
}
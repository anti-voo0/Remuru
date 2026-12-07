package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.v;
import kotlin.Metadata;

/* JADX INFO: compiled from: SnapFlingBehavior.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B#\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0086\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u000bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/a;", "T", "Landroidx/compose/animation/core/v;", "V", "", "remainingOffset", "Landroidx/compose/animation/core/p;", "currentAnimationState", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/p;)V", "a", "()Ljava/lang/Object;", "b", "()Landroidx/compose/animation/core/p;", "Ljava/lang/Object;", "d", "Landroidx/compose/animation/core/p;", "c", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class a<T, V extends v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f9051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.p<T, V> f9052b;

    public a(T t10, @qd.l androidx.compose.animation.core.p<T, V> pVar) {
        this.f9051a = t10;
        this.f9052b = pVar;
    }

    public final T a() {
        return this.f9051a;
    }

    @qd.l
    public final androidx.compose.animation.core.p<T, V> b() {
        return this.f9052b;
    }

    @qd.l
    public final androidx.compose.animation.core.p<T, V> c() {
        return this.f9052b;
    }

    public final T d() {
        return this.f9051a;
    }
}
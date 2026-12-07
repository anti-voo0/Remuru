package androidx.compose.animation;

import androidx.compose.animation.core.n3;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/animation/l;", "Landroidx/compose/animation/k;", "Landroidx/compose/animation/q;", "animatedVisibilityScope", "<init>", "(Landroidx/compose/animation/q;)V", "Landroidx/compose/ui/g0;", "Landroidx/compose/animation/n0;", "enter", "Landroidx/compose/animation/p0;", "exit", "", "label", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;)Landroidx/compose/ui/g0;", "Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/i0;", "b", "()Landroidx/compose/animation/core/n3;", "transition", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class l implements k, q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ q f7294a;

    public l(@qd.l q qVar) {
        this.f7294a = qVar;
    }

    @Override // androidx.compose.animation.q
    @qd.l
    public n3<i0> b() {
        return this.f7294a.b();
    }

    @Override // androidx.compose.animation.q
    @qd.l
    public androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l n0 n0Var, @qd.l p0 p0Var, @qd.l String str) {
        return this.f7294a.d(g0Var, n0Var, p0Var, str);
    }
}
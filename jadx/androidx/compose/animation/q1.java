package androidx.compose.animation;

import androidx.compose.animation.b2;
import kotlin.Metadata;

/* JADX INFO: compiled from: SharedTransitionScope.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/animation/q1;", "Landroidx/compose/animation/b2$c;", "Landroidx/compose/ui/layout/n;", "contentScale", "Landroidx/compose/ui/e;", "alignment", "<init>", "(Landroidx/compose/ui/layout/n;Landroidx/compose/ui/e;)V", "b", "Landroidx/compose/ui/layout/n;", "()Landroidx/compose/ui/layout/n;", "c", "Landroidx/compose/ui/e;", "a", "()Landroidx/compose/ui/e;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q1 implements b2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7573d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.n f7574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f7575c;

    public q1(@qd.l androidx.compose.ui.layout.n nVar, @qd.l androidx.compose.ui.e eVar) {
        this.f7574b = nVar;
        this.f7575c = eVar;
    }

    @qd.l
    public final androidx.compose.ui.e a() {
        return this.f7575c;
    }

    @qd.l
    public final androidx.compose.ui.layout.n b() {
        return this.f7574b;
    }
}
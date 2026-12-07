package androidx.compose.animation;

import androidx.compose.animation.g2;
import kotlin.Metadata;

/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/animation/i1;", "Landroidx/compose/animation/g2$a;", "<init>", "()V", "Landroidx/compose/animation/x2;", "e", "()Landroidx/compose/animation/x2;", "targetData", "Lo0/j;", "c", "()Lo0/j;", "currentBounds", "", "d", "()Z", "matchIsOrHasBeenConfigured", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class i1 extends g2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7248b = 0;

    public i1() {
        super(null);
    }

    @Override // androidx.compose.animation.g2.a
    @qd.l
    public abstract o0.j c();

    @Override // androidx.compose.animation.g2.a
    public boolean d() {
        return true;
    }

    @Override // androidx.compose.animation.g2.a
    @qd.l
    public abstract x2 e();
}
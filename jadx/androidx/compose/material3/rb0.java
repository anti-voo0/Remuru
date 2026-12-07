package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: WideNavigationRailState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0004J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\b\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/rb0;", "", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "f", "Landroidx/compose/material3/yb0;", "targetValue", "h", "(Landroidx/compose/material3/yb0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "()Z", "isAnimating", "c", "()Landroidx/compose/material3/yb0;", "d", "currentValue", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface rb0 {
    boolean b();

    @qd.l
    yb0 c();

    @qd.l
    yb0 d();

    @qd.m
    Object e(@qd.l Continuation<? super Unit> continuation);

    @qd.m
    Object f(@qd.l Continuation<? super Unit> continuation);

    @qd.m
    Object g(@qd.l Continuation<? super Unit> continuation);

    @qd.m
    Object h(@qd.l yb0 yb0Var, @qd.l Continuation<? super Unit> continuation);
}
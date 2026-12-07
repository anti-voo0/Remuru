package androidx.compose.material3.pulltorefresh;

import androidx.annotation.x;
import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00068gX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/pulltorefresh/s;", "", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "", "targetValue", "d", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "()F", "distanceFraction", "", "b", "()Z", "isAnimating", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface s {
    @x(from = 0.0d)
    float a();

    boolean b();

    @qd.m
    Object c(@qd.l Continuation<? super Unit> continuation);

    @qd.m
    Object d(@x(from = 0.0d) float f10, @qd.l Continuation<? super Unit> continuation);

    @qd.m
    Object e(@qd.l Continuation<? super Unit> continuation);
}
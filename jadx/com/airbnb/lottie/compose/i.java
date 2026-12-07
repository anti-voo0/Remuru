package com.airbnb.lottie.compose;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: LottieCompositionResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\bg\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/airbnb/lottie/compose/i;", "Landroidx/compose/runtime/d9;", "Lcom/airbnb/lottie/k;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValue", "()Lcom/airbnb/lottie/k;", "value", "", "getError", "()Ljava/lang/Throwable;", "error", "", "a", "()Z", "isLoading", "b", "isComplete", "F", "isFailure", "isSuccess", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface i extends d9<com.airbnb.lottie.k> {
    boolean F();

    boolean a();

    boolean b();

    @qd.m
    Object f(@qd.l Continuation<? super com.airbnb.lottie.k> continuation);

    @qd.m
    Throwable getError();

    @Override // androidx.compose.runtime.d9
    @qd.m
    com.airbnb.lottie.k getValue();

    boolean isSuccess();
}
package com.airbnb.lottie.compose;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: LottieCompositionResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, d2 = {"Lcom/airbnb/lottie/compose/i;", "Lcom/airbnb/lottie/k;", "a", "(Lcom/airbnb/lottie/compose/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lottie-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class k {

    /* JADX INFO: compiled from: LottieCompositionResult.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.LottieCompositionResultKt", f = "LottieCompositionResult.kt", i = {}, l = {w.f117754x1}, m = "awaitOrNull", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f70173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f70174b;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f70173a = obj;
            this.f70174b |= Integer.MIN_VALUE;
            return k.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@qd.l i iVar, @qd.l Continuation<? super com.airbnb.lottie.k> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f70174b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f70174b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objF = aVar.f70173a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f70174b;
        try {
            if (i11 == 0) {
                ResultKt.n(objF);
                aVar.f70174b = 1;
                objF = iVar.f(aVar);
                if (objF == obj) {
                    return obj;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(objF);
            }
            return (com.airbnb.lottie.k) objF;
        } catch (Throwable unused) {
            return null;
        }
    }
}
package com.airbnb.lottie.compose;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import com.airbnb.lottie.compose.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LottieAnimatable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u0005*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u000e\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/airbnb/lottie/compose/b;", "d", "(Landroidx/compose/runtime/h0;I)Lcom/airbnb/lottie/compose/b;", "a", "()Lcom/airbnb/lottie/compose/b;", "", "e", "(Lcom/airbnb/lottie/compose/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/airbnb/lottie/k;", "composition", "Lcom/airbnb/lottie/compose/h;", "clipSpec", "", "speed", "c", "(Lcom/airbnb/lottie/k;Lcom/airbnb/lottie/compose/h;F)F", "lottie-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLottieAnimatable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieAnimatable.kt\ncom/airbnb/lottie/compose/LottieAnimatableKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,359:1\n25#2:360\n1114#3,6:361\n*S KotlinDebug\n*F\n+ 1 LottieAnimatable.kt\ncom/airbnb/lottie/compose/LottieAnimatableKt\n*L\n29#1:360\n29#1:361,6\n*E\n"})
public final class d {
    @qd.l
    public static final b a() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(com.airbnb.lottie.k kVar, h hVar, float f10) {
        if (f10 < 0.0f && kVar == null) {
            return 1.0f;
        }
        if (kVar != null) {
            if (f10 < 0.0f) {
                if (hVar != null) {
                    return hVar.a(kVar);
                }
                return 1.0f;
            }
            if (hVar != null) {
                return hVar.b(kVar);
            }
        }
        return 0.0f;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final b d(@qd.m h0 h0Var, int i10) {
        h0Var.q0(2024497114);
        if (j0.G()) {
            j0.Q(2024497114, i10, -1, "com.airbnb.lottie.compose.rememberLottieAnimatable (LottieAnimatable.kt:28)");
        }
        h0Var.q0(-492369756);
        Object objR0 = h0Var.r0();
        if (objR0 == h0.f30440a.a()) {
            objR0 = new c();
            h0Var.h0(objR0);
        }
        h0Var.F0();
        b bVar = (b) objR0;
        if (j0.G()) {
            j0.P();
        }
        h0Var.F0();
        return bVar;
    }

    @qd.m
    public static final Object e(@qd.l b bVar, @qd.l Continuation<? super Unit> continuation) {
        Object objC = b.a.c(bVar, null, c(bVar.i(), bVar.T(), bVar.y()), 1, false, continuation, 9, null);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }
}
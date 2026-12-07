package com.airbnb.lottie.compose;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: LottieAnimatable.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J=\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0083\u0001\u0010\u0018\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/airbnb/lottie/compose/b;", "Lcom/airbnb/lottie/compose/f;", "Lcom/airbnb/lottie/k;", "composition", "", "progress", "", "iteration", "", "resetLastFrameNanos", "", "S", "(Lcom/airbnb/lottie/k;FIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "iterations", "reverseOnRepeat", "speed", "Lcom/airbnb/lottie/compose/h;", "clipSpec", "initialProgress", "continueFromPreviousAnimate", "Lcom/airbnb/lottie/compose/g;", "cancellationBehavior", "ignoreSystemAnimationsDisabled", "useCompositionFrameRate", "G", "(Lcom/airbnb/lottie/k;IIZFLcom/airbnb/lottie/compose/h;FZLcom/airbnb/lottie/compose/g;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface b extends f {

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object a(b bVar, com.airbnb.lottie.k kVar, int i10, int i11, boolean z10, float f10, h hVar, float f11, boolean z11, g gVar, boolean z12, boolean z13, Continuation continuation, int i12, Object obj) {
            boolean z14;
            b bVar2;
            Continuation continuation2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animate");
            }
            int iR = (i12 & 2) != 0 ? bVar.R() : i10;
            int iX = (i12 & 4) != 0 ? bVar.x() : i11;
            boolean zN = (i12 & 8) != 0 ? bVar.N() : z10;
            float fY = (i12 & 16) != 0 ? bVar.y() : f10;
            h hVarT = (i12 & 32) != 0 ? bVar.T() : hVar;
            float fC = (i12 & 64) != 0 ? d.c(kVar, hVarT, fY) : f11;
            boolean z15 = (i12 & 128) != 0 ? false : z11;
            g gVar2 = (i12 & 256) != 0 ? g.Immediately : gVar;
            boolean z16 = (i12 & 512) != 0 ? false : z12;
            if ((i12 & 1024) != 0) {
                z14 = false;
                continuation2 = continuation;
                bVar2 = bVar;
            } else {
                z14 = z13;
                bVar2 = bVar;
                continuation2 = continuation;
            }
            return bVar2.G(kVar, iR, iX, zN, fY, hVarT, fC, z15, gVar2, z16, z14, continuation2);
        }

        public static long b(@qd.l b bVar) {
            return Long.MIN_VALUE;
        }

        public static /* synthetic */ Object c(b bVar, com.airbnb.lottie.k kVar, float f10, int i10, boolean z10, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: snapTo");
            }
            if ((i11 & 1) != 0) {
                kVar = bVar.i();
            }
            if ((i11 & 2) != 0) {
                f10 = bVar.e();
            }
            if ((i11 & 4) != 0) {
                i10 = bVar.R();
            }
            if ((i11 & 8) != 0) {
                z10 = !(f10 == bVar.e());
            }
            return bVar.S(kVar, f10, i10, z10, continuation);
        }
    }

    @qd.m
    Object G(@qd.m com.airbnb.lottie.k kVar, int i10, int i11, boolean z10, float f10, @qd.m h hVar, float f11, boolean z11, @qd.l g gVar, boolean z12, boolean z13, @qd.l Continuation<? super Unit> continuation);

    @qd.m
    Object S(@qd.m com.airbnb.lottie.k kVar, float f10, int i10, boolean z10, @qd.l Continuation<? super Unit> continuation);
}
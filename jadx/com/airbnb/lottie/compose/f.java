package com.airbnb.lottie.compose;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import kotlin.Metadata;

/* JADX INFO: compiled from: LottieAnimationState.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0014\u0010\u0006\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0005R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0005¨\u0006$"}, d2 = {"Lcom/airbnb/lottie/compose/f;", "Landroidx/compose/runtime/d9;", "", "", "l", "()Z", "isPlaying", "e", "()F", "progress", "", "R", "()I", "iteration", "x", "iterations", "N", "reverseOnRepeat", "Lcom/airbnb/lottie/compose/h;", "T", "()Lcom/airbnb/lottie/compose/h;", "clipSpec", "y", "speed", "k", "useCompositionFrameRate", "Lcom/airbnb/lottie/k;", "i", "()Lcom/airbnb/lottie/k;", "composition", "", "r", "()J", "lastFrameNanos", "p", "isAtEnd", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface f extends d9<Float> {

    /* JADX INFO: compiled from: LottieAnimationState.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        public static long a(@qd.l f fVar) {
            return Long.MIN_VALUE;
        }
    }

    boolean N();

    int R();

    @qd.m
    h T();

    float e();

    @qd.m
    com.airbnb.lottie.k i();

    boolean k();

    boolean l();

    boolean p();

    long r();

    int x();

    float y();
}
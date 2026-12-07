package com.airbnb.lottie.compose;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;

/* JADX INFO: compiled from: LottieCompositionResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u00020\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R/\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\nR/\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u000eR\u001b\u0010!\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0010\u0010 R\u001b\u0010#\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\u0014\u0010 R\u001b\u0010%\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b$\u0010 R\u001b\u0010'\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006("}, d2 = {"Lcom/airbnb/lottie/compose/j;", "Lcom/airbnb/lottie/compose/i;", "<init>", "()V", "Lcom/airbnb/lottie/k;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composition", "", "c", "(Lcom/airbnb/lottie/k;)V", "", "error", "w", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/x;", "a", "Lkotlinx/coroutines/x;", "compositionDeferred", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "getValue", "()Lcom/airbnb/lottie/k;", "M", "value", "getError", "()Ljava/lang/Throwable;", "z", "", "d", "Landroidx/compose/runtime/d9;", "()Z", "isLoading", "e", "isComplete", "F", "isFailure", "g", "isSuccess", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLottieCompositionResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieCompositionResult.kt\ncom/airbnb/lottie/compose/LottieCompositionResultImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,128:1\n76#2:129\n102#2,2:130\n76#2:132\n102#2,2:133\n76#2:135\n76#2:136\n76#2:137\n76#2:138\n*S KotlinDebug\n*F\n+ 1 LottieCompositionResult.kt\ncom/airbnb/lottie/compose/LottieCompositionResultImpl\n*L\n95#1:129\n95#1:130,2\n98#1:132\n98#1:133,2\n101#1:135\n103#1:136\n105#1:137\n107#1:138\n*E\n"})
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final x<com.airbnb.lottie.k> f70162a = z.c(null, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5 f70163b = t8.l(null, null, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e5 f70164c = t8.l(null, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final d9 f70165d = t8.e(new c());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final d9 f70166e = t8.e(new a());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final d9 f70167f = t8.e(new b());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final d9 f70168g = t8.e(new d());

    /* JADX INFO: compiled from: LottieCompositionResult.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<Boolean> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf((j.this.getValue() == null && j.this.getError() == null) ? false : true);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionResult.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function0<Boolean> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(j.this.getError() != null);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionResult.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function0<Boolean> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(j.this.getValue() == null && j.this.getError() == null);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionResult.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function0<Boolean> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(j.this.getValue() != null);
        }
    }

    private void M(com.airbnb.lottie.k kVar) {
        this.f70163b.setValue(kVar);
    }

    private void z(Throwable th) {
        this.f70164c.setValue(th);
    }

    @Override // com.airbnb.lottie.compose.i
    public boolean F() {
        return ((Boolean) this.f70167f.getValue()).booleanValue();
    }

    @Override // com.airbnb.lottie.compose.i
    public boolean a() {
        return ((Boolean) this.f70165d.getValue()).booleanValue();
    }

    @Override // com.airbnb.lottie.compose.i
    public boolean b() {
        return ((Boolean) this.f70166e.getValue()).booleanValue();
    }

    public final synchronized void c(@qd.l com.airbnb.lottie.k composition) {
        Intrinsics.p(composition, "composition");
        if (b()) {
            return;
        }
        M(composition);
        this.f70162a.h(composition);
    }

    @Override // com.airbnb.lottie.compose.i
    @qd.m
    public Object f(@qd.l Continuation<? super com.airbnb.lottie.k> continuation) {
        return this.f70162a.f(continuation);
    }

    @Override // com.airbnb.lottie.compose.i
    @qd.m
    public Throwable getError() {
        return (Throwable) this.f70164c.getValue();
    }

    @Override // com.airbnb.lottie.compose.i
    public boolean isSuccess() {
        return ((Boolean) this.f70168g.getValue()).booleanValue();
    }

    public final synchronized void w(@qd.l Throwable error) {
        Intrinsics.p(error, "error");
        if (b()) {
            return;
        }
        z(error);
        this.f70162a.g(error);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.d9
    @qd.m
    public com.airbnb.lottie.k getValue() {
        return (com.airbnb.lottie.k) this.f70163b.getValue();
    }
}
package com.airbnb.lottie.compose;

import android.content.Context;
import androidx.camera.camera2.internal.y4;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;
import org.objectweb.asm.d0;

/* JADX INFO: compiled from: animateLottieCompositionAsState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u0011\u001a\u00020\u00102\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/airbnb/lottie/k;", "composition", "", "isPlaying", "restartOnPlay", "reverseOnRepeat", "Lcom/airbnb/lottie/compose/h;", "clipSpec", "", "speed", "", "iterations", "Lcom/airbnb/lottie/compose/g;", "cancellationBehavior", "ignoreSystemAnimatorScale", "useCompositionFrameRate", "Lcom/airbnb/lottie/compose/f;", "c", "(Lcom/airbnb/lottie/k;ZZZLcom/airbnb/lottie/compose/h;FILcom/airbnb/lottie/compose/g;ZZLandroidx/compose/runtime/h0;II)Lcom/airbnb/lottie/compose/f;", "lottie-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nanimateLottieCompositionAsState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 animateLottieCompositionAsState.kt\ncom/airbnb/lottie/compose/AnimateLottieCompositionAsStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,93:1\n1#2:94\n25#3:95\n1114#4,6:96\n76#5:102\n76#6:103\n102#6,2:104\n*S KotlinDebug\n*F\n+ 1 animateLottieCompositionAsState.kt\ncom/airbnb/lottie/compose/AnimateLottieCompositionAsStateKt\n*L\n60#1:95\n60#1:96,6\n63#1:102\n60#1:103\n60#1:104,2\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: animateLottieCompositionAsState.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3", f = "animateLottieCompositionAsState.kt", i = {}, l = {d0.f117365u, 78}, m = "invokeSuspend", n = {}, s = {})
    static final class C0706a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f69998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f69999c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f70000d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.k f70001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f70002f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f70003g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f70004h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ h f70005i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ g f70006j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f70007k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e5<Boolean> f70008l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0706a(boolean z10, boolean z11, b bVar, com.airbnb.lottie.k kVar, int i10, boolean z12, float f10, h hVar, g gVar, boolean z13, e5<Boolean> e5Var, Continuation<? super C0706a> continuation) {
            super(2, continuation);
            this.f69998b = z10;
            this.f69999c = z11;
            this.f70000d = bVar;
            this.f70001e = kVar;
            this.f70002f = i10;
            this.f70003g = z12;
            this.f70004h = f10;
            this.f70005i = hVar;
            this.f70006j = gVar;
            this.f70007k = z13;
            this.f70008l = e5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            return new C0706a(this.f69998b, this.f69999c, this.f70000d, this.f70001e, this.f70002f, this.f70003g, this.f70004h, this.f70005i, this.f70006j, this.f70007k, this.f70008l, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
        
            if (com.airbnb.lottie.compose.b.a.a(r0, r2, 0, r3, r4, r5, r6, r7, false, r9, false, r11, r16, 514, null) == r15) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@qd.l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f69997a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (this.f69998b && !a.d(this.f70008l) && this.f69999c) {
                    b bVar = this.f70000d;
                    this.f69997a = 1;
                    if (d.e(bVar, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                ResultKt.n(obj);
            }
            a.e(this.f70008l, this.f69998b);
            if (!this.f69998b) {
                return Unit.f107790a;
            }
            b bVar2 = this.f70000d;
            com.airbnb.lottie.k kVar = this.f70001e;
            int i11 = this.f70002f;
            boolean z10 = this.f70003g;
            float f10 = this.f70004h;
            h hVar = this.f70005i;
            float fE = bVar2.e();
            g gVar = this.f70006j;
            boolean z11 = this.f70007k;
            this.f69997a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l r0 r0Var, @qd.m Continuation<? super Unit> continuation) {
            return ((C0706a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final f c(@qd.m com.airbnb.lottie.k kVar, boolean z10, boolean z11, boolean z12, @qd.m h hVar, float f10, int i10, @qd.m g gVar, boolean z13, boolean z14, @qd.m h0 h0Var, int i11, int i12) {
        h0Var.q0(683659508);
        boolean z15 = (i12 & 2) != 0 ? true : z10;
        boolean z16 = (i12 & 4) != 0 ? true : z11;
        boolean z17 = (i12 & 8) != 0 ? false : z12;
        h hVar2 = (i12 & 16) != 0 ? null : hVar;
        float f11 = (i12 & 32) != 0 ? 1.0f : f10;
        int i13 = (i12 & 64) != 0 ? 1 : i10;
        g gVar2 = (i12 & 128) != 0 ? g.Immediately : gVar;
        boolean z18 = (i12 & 256) != 0 ? false : z13;
        boolean z19 = (i12 & 512) != 0 ? false : z14;
        if (j0.G()) {
            j0.Q(683659508, i11, -1, "com.airbnb.lottie.compose.animateLottieCompositionAsState (animateLottieCompositionAsState.kt:43)");
        }
        if (i13 <= 0) {
            throw new IllegalArgumentException(y4.a("Iterations must be a positive number (", i13, ").").toString());
        }
        if (Float.isInfinite(f11) || Float.isNaN(f11)) {
            throw new IllegalArgumentException(("Speed must be a finite number. It is " + f11 + org.apache.commons.io.j.f116242a).toString());
        }
        b bVarD = d.d(h0Var, 0);
        h0Var.q0(-492369756);
        Object objR0 = h0Var.r0();
        if (objR0 == h0.f30440a.a()) {
            objR0 = t8.l(Boolean.valueOf(z15), null, 2, null);
            h0Var.h0(objR0);
        }
        h0Var.F0();
        e5 e5Var = (e5) objR0;
        h0Var.q0(-180606834);
        if (!z18) {
            f11 /= com.airbnb.lottie.utils.j.f((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c()));
        }
        float f12 = f11;
        h0Var.F0();
        y1.k(new Object[]{kVar, Boolean.valueOf(z15), hVar2, Float.valueOf(f12), Integer.valueOf(i13)}, new C0706a(z15, z16, bVarD, kVar, i13, z17, f12, hVar2, gVar2, z19, e5Var, null), h0Var, 72);
        if (j0.G()) {
            j0.P();
        }
        h0Var.F0();
        return bVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(e5<Boolean> e5Var) {
        return ((Boolean) e5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }
}
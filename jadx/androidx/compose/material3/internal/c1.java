package androidx.compose.material3.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.a5;
import androidx.compose.foundation.gestures.j5;
import androidx.compose.foundation.z4;
import androidx.compose.material.sb;
import androidx.compose.material3.internal.c1;
import androidx.compose.material3.o90;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.y8;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.t0;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicTooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u007f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001aR\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a`\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001b\u001a\u00020\b*\u00020\b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a3\u0010\u001f\u001a\u00020\b*\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 \u001aA\u0010!\u001a\u00020\b*\u00020\b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012H\u0002¢\u0006\u0004\b!\u0010\"\u001a-\u0010'\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b'\u0010(\u001a-\u0010)\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b)\u0010*\u001a\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0+H\u0003¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Landroidx/compose/ui/window/v;", "positionProvider", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "tooltip", "Landroidx/compose/material3/o90;", "state", "Landroidx/compose/ui/g0;", "modifier", "onDismissRequest", "", "focusable", "enableUserInput", "hasAction", "content", "i", "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/runtime/e5;", "forceKeyboardFocusable", "q", "(ZLandroidx/compose/material3/o90;Landroidx/compose/runtime/e5;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Lkotlinx/coroutines/r0;", "scope", "n", "(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "enabled", "v", "(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/o90;)Landroidx/compose/ui/g0;", "", "label", "s", "(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/material3/o90;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;", "w", "(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/o90;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;)Landroidx/compose/ui/g0;", "initialIsVisible", "isPersistent", "Landroidx/compose/foundation/a5;", "mutatorMutex", "y", "(ZZLandroidx/compose/foundation/a5;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/o90;", "l", "(ZZLandroidx/compose/foundation/a5;)Landroidx/compose/material3/o90;", "Landroidx/compose/runtime/d9;", "z", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,462:1\n607#2:463\n604#2,6:464\n607#2:531\n604#2,6:532\n1282#3,3:470\n1285#3,3:474\n1282#3,6:477\n1282#3,6:525\n1282#3,3:538\n1285#3,3:542\n1282#3,6:586\n1282#3,6:592\n605#4:473\n605#4:541\n70#5:483\n66#5,10:484\n77#5:524\n70#5:545\n67#5,9:546\n77#5:585\n79#6,6:494\n86#6,3:509\n89#6,2:518\n93#6:523\n79#6,6:555\n86#6,3:570\n89#6,2:579\n93#6:584\n347#7,9:500\n356#7,3:520\n347#7,9:561\n356#7,3:581\n4206#8,6:512\n4206#8,6:573\n66#9,5:598\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n*L\n105#1:463\n105#1:464,6\n148#1:531\n148#1:532,6\n105#1:470,3\n105#1:474,3\n106#1:477,6\n136#1:525,6\n148#1:538,3\n148#1:542,3\n174#1:586,6\n347#1:592,6\n105#1:473\n148#1:541\n113#1:483\n113#1:484,10\n113#1:524\n150#1:545\n150#1:546,9\n150#1:585\n113#1:494,6\n113#1:509,3\n113#1:518,2\n113#1:523\n150#1:555,6\n150#1:570,3\n150#1:579,2\n150#1:584\n113#1:500,9\n113#1:520,3\n150#1:561,9\n150#1:581,3\n113#1:512,6\n150#1:573,6\n136#1:598,5\n*E\n"})
public final class c1 {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n*L\n1#1,69:1\n136#2:70\n*E\n"})
    public static final class a implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o90 f23113a;

        public a(o90 o90Var) {
            this.f23113a = o90Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f23113a.a();
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$TooltipPopup$1$1$1", f = "BasicTooltip.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o90 f23115b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o90 o90Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f23115b = o90Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f23115b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f23114a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f23115b.dismiss();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt$TooltipPopup$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,462:1\n1282#2,6:463\n70#3:469\n67#3,9:470\n77#3:509\n79#4,6:479\n86#4,3:494\n89#4,2:503\n93#4:508\n347#5,9:485\n356#5,3:505\n4206#6,6:497\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt$TooltipPopup$2\n*L\n189#1:463,6\n187#1:469\n187#1:470,9\n187#1:509\n187#1:479,6\n187#1:494,3\n187#1:503,2\n187#1:508\n187#1:485,9\n187#1:505,3\n187#1:497,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23117b;

        /* JADX WARN: Multi-variable type inference failed */
        c(String str, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23116a = str;
            this.f23117b = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(String str, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.k.f35977b.getClass();
            androidx.compose.ui.semantics.h0.O1(k0Var, androidx.compose.ui.semantics.k.f35979d);
            androidx.compose.ui.semantics.h0.Q1(k0Var, str);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1287705660, i10, -1, "androidx.compose.material3.internal.TooltipPopup.<anonymous> (BasicTooltip.kt:186)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zM = h0Var.M(this.f23116a);
            final String str = this.f23116a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.internal.d1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return c1.c.h(str, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23117b;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarF);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (sb.a(function2, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$anchorSemantics$1$1$1", f = "BasicTooltip.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o90 f23119b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(o90 o90Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f23119b = o90Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f23119b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23118a;
            if (i10 == 0) {
                ResultKt.n(obj);
                o90 o90Var = this.f23119b;
                this.f23118a = 1;
                if (o90.e(o90Var, null, this, 1, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o90 f23120a;

        /* JADX INFO: compiled from: BasicTooltip.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1", f = "BasicTooltip.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23121a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f23122b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f23123c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ o90 f23124d;

            /* JADX INFO: renamed from: androidx.compose.material3.internal.c1$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BasicTooltip.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1", f = "BasicTooltip.kt", i = {0, 0, 0, 0, 1, 1, 1, 2}, l = {210, 216, 238}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "isLongPressedFlow", "pass", "longPressTimeout", "$this$awaitEachGesture", "isLongPressedFlow", "pass", "isLongPressedFlow"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$0"})
            static final class C0170a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f23125b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f23126c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                long f23127d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                int f23128e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private /* synthetic */ Object f23129f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f23130g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                final /* synthetic */ o90 f23131h;

                /* JADX INFO: renamed from: androidx.compose.material3.internal.c1$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: BasicTooltip.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/input/pointer/f0;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)Landroidx/compose/ui/input/pointer/f0;"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$1", f = "BasicTooltip.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {})
                static final class C0171a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super androidx.compose.ui.input.pointer.f0>, Object> {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f23132b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private /* synthetic */ Object f23133c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ androidx.compose.ui.input.pointer.u f23134d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0171a(androidx.compose.ui.input.pointer.u uVar, Continuation<? super C0171a> continuation) {
                        super(2, continuation);
                        this.f23134d = uVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0171a c0171a = new C0171a(this.f23134d, continuation);
                        c0171a.f23133c = obj;
                        return c0171a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f23132b;
                        if (i10 != 0) {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                            return obj;
                        }
                        ResultKt.n(obj);
                        androidx.compose.ui.input.pointer.c cVar = (androidx.compose.ui.input.pointer.c) this.f23133c;
                        androidx.compose.ui.input.pointer.u uVar = this.f23134d;
                        this.f23132b = 1;
                        Object objW = j5.w(cVar, uVar, this);
                        return objW == coroutineSingletons ? coroutineSingletons : objW;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
                        return ((C0171a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.material3.internal.c1$e$a$a$b */
                /* JADX INFO: compiled from: BasicTooltip.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3", f = "BasicTooltip.kt", i = {}, l = {224, 227, 227}, m = "invokeSuspend", n = {}, s = {})
                static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    Object f23135a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f23136b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ kotlinx.coroutines.flow.i0<Boolean> f23137c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ o90 f23138d;

                    /* JADX INFO: renamed from: androidx.compose.material3.internal.c1$e$a$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: BasicTooltip.kt */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isLongPressed", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
                    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3$1", f = "BasicTooltip.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class C0172a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        int f23139a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        /* synthetic */ boolean f23140b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        final /* synthetic */ o90 f23141c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C0172a(o90 o90Var, Continuation<? super C0172a> continuation) {
                            super(2, continuation);
                            this.f23141c = o90Var;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C0172a c0172a = new C0172a(this.f23141c, continuation);
                            c0172a.f23140b = ((Boolean) obj).booleanValue();
                            return c0172a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                            Boolean bool2 = bool;
                            bool2.booleanValue();
                            return ((C0172a) create(bool2, continuation)).invokeSuspend(Unit.f107790a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (this.f23139a != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                            if (!this.f23140b) {
                                this.f23141c.dismiss();
                            }
                            return Unit.f107790a;
                        }

                        public final Object j(boolean z10, Continuation<? super Unit> continuation) {
                            return ((C0172a) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f107790a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(kotlinx.coroutines.flow.i0<Boolean> i0Var, o90 o90Var, Continuation<? super b> continuation) {
                        super(2, continuation);
                        this.f23137c = i0Var;
                        this.f23138d = o90Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new b(this.f23137c, this.f23138d, continuation);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
                    
                        if (kotlinx.coroutines.flow.k.A(r7, r1, r6) == r0) goto L30;
                     */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Throwable th;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f23136b;
                        try {
                        } catch (Throwable th2) {
                            if (!this.f23138d.isVisible()) {
                                throw th2;
                            }
                            kotlinx.coroutines.flow.i0<Boolean> i0Var = this.f23137c;
                            C0172a c0172a = new C0172a(this.f23138d, null);
                            this.f23135a = th2;
                            this.f23136b = 3;
                            if (kotlinx.coroutines.flow.k.A(i0Var, c0172a, this) != coroutineSingletons) {
                                th = th2;
                            }
                            return coroutineSingletons;
                        }
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            this.f23137c.e(Boolean.TRUE);
                            o90 o90Var = this.f23138d;
                            z4 z4Var = z4.PreventUserInput;
                            this.f23136b = 1;
                            if (o90Var.c(z4Var, this) != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        if (i10 != 1) {
                            if (i10 == 2) {
                                ResultKt.n(obj);
                                return Unit.f107790a;
                            }
                            if (i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            th = (Throwable) this.f23135a;
                            ResultKt.n(obj);
                            throw th;
                        }
                        ResultKt.n(obj);
                        if (this.f23138d.isVisible()) {
                            kotlinx.coroutines.flow.i0<Boolean> i0Var2 = this.f23137c;
                            C0172a c0172a2 = new C0172a(this.f23138d, null);
                            this.f23136b = 2;
                        }
                        return Unit.f107790a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                        return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0170a(kotlinx.coroutines.r0 r0Var, o90 o90Var, Continuation<? super C0170a> continuation) {
                    super(2, continuation);
                    this.f23130g = r0Var;
                    this.f23131h = o90Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0170a c0170a = new C0170a(this.f23130g, this.f23131h, continuation);
                    c0170a.f23129f = obj;
                    return c0170a;
                }

                /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|49|(1:(1:(1:(8:7|8|9|38|(1:40)|31|44|45)(2:12|13))(6:14|47|15|31|44|45))(1:17))(3:18|(1:21)|37)|22|(1:25)|51|27|(4:30|31|44|45)|37|(2:(0)|(0))) */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
                
                    if (r1 == androidx.compose.ui.input.pointer.t0.f33968f) goto L51;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
                
                    r0 = th;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:33:0x00b7, code lost:
                
                    r1 = r4;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:34:0x00b9, code lost:
                
                    r1 = r4;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:36:0x00d7, code lost:
                
                    if (r0 == r6) goto L37;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:42:0x00e2, code lost:
                
                    r1.e(java.lang.Boolean.FALSE);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:43:0x00e7, code lost:
                
                    throw r0;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0 */
                /* JADX WARN: Type inference failed for: r1v1 */
                /* JADX WARN: Type inference failed for: r1v11 */
                /* JADX WARN: Type inference failed for: r1v13, types: [kotlinx.coroutines.flow.h0] */
                /* JADX WARN: Type inference failed for: r1v14 */
                /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.flow.h0] */
                /* JADX WARN: Type inference failed for: r1v21 */
                /* JADX WARN: Type inference failed for: r1v22 */
                /* JADX WARN: Type inference failed for: r1v23 */
                /* JADX WARN: Type inference failed for: r1v24 */
                /* JADX WARN: Type inference failed for: r1v25 */
                /* JADX WARN: Type inference failed for: r1v8 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    long j10;
                    Object objF;
                    androidx.compose.ui.input.pointer.c cVar;
                    androidx.compose.ui.input.pointer.u uVar;
                    kotlinx.coroutines.flow.i0 i0Var;
                    ?? r12;
                    Object objW;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f23128e;
                    ?? r13 = 1;
                    try {
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f23129f;
                            kotlinx.coroutines.flow.i0 i0VarA = kotlinx.coroutines.flow.z0.a(Boolean.FALSE);
                            j10 = cVar2.c().j();
                            androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Initial;
                            this.f23129f = cVar2;
                            this.f23125b = i0VarA;
                            this.f23126c = uVar2;
                            this.f23127d = j10;
                            this.f23128e = 1;
                            objF = j5.f(cVar2, false, uVar2, this, 1, null);
                            if (objF != coroutineSingletons) {
                                cVar = cVar2;
                                uVar = uVar2;
                                i0Var = i0VarA;
                            }
                            return coroutineSingletons;
                        }
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlinx.coroutines.flow.i0 i0Var2 = (kotlinx.coroutines.flow.i0) this.f23129f;
                                ResultKt.n(obj);
                                objW = obj;
                                r13 = i0Var2;
                                androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) objW;
                                r12 = r13;
                                if (f0Var != null) {
                                    f0Var.a();
                                    r12 = r13;
                                }
                                r12.e(Boolean.FALSE);
                                return Unit.f107790a;
                            }
                            uVar = (androidx.compose.ui.input.pointer.u) this.f23126c;
                            kotlinx.coroutines.flow.i0 i0Var3 = (kotlinx.coroutines.flow.i0) this.f23125b;
                            cVar = (androidx.compose.ui.input.pointer.c) this.f23129f;
                            try {
                                ResultKt.n(obj);
                                r12 = i0Var3;
                            } catch (PointerEventTimeoutCancellationException unused) {
                                kotlinx.coroutines.k.f(this.f23130g, null, kotlinx.coroutines.t0.UNDISPATCHED, new b(i0Var3, this.f23131h, null), 1, null);
                                this.f23129f = i0Var3;
                                this.f23125b = null;
                                this.f23126c = null;
                                this.f23128e = 3;
                                objW = j5.w(cVar, uVar, this);
                                r13 = i0Var3;
                            }
                            r12.e(Boolean.FALSE);
                            return Unit.f107790a;
                        }
                        long j11 = this.f23127d;
                        androidx.compose.ui.input.pointer.u uVar3 = (androidx.compose.ui.input.pointer.u) this.f23126c;
                        i0Var = (kotlinx.coroutines.flow.i0) this.f23125b;
                        androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) this.f23129f;
                        ResultKt.n(obj);
                        j10 = j11;
                        uVar = uVar3;
                        cVar = cVar3;
                        objF = obj;
                        int iG = ((androidx.compose.ui.input.pointer.f0) objF).G();
                        t0.a aVar = androidx.compose.ui.input.pointer.t0.f33964b;
                        aVar.getClass();
                        if (iG != androidx.compose.ui.input.pointer.t0.f33966d) {
                            aVar.getClass();
                        }
                        C0171a c0171a = new C0171a(uVar, null);
                        this.f23129f = cVar;
                        this.f23125b = i0Var;
                        this.f23126c = uVar;
                        this.f23128e = 2;
                        if (cVar.G2(j10, c0171a, this) != coroutineSingletons) {
                            r12 = i0Var;
                            r12.e(Boolean.FALSE);
                            return Unit.f107790a;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th) {
                        th = th;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                    return ((C0170a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.input.pointer.n0 n0Var, o90 o90Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f23123c = n0Var;
                this.f23124d = o90Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f23123c, this.f23124d, continuation);
                aVar.f23122b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23121a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f23122b;
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f23123c;
                    C0170a c0170a = new C0170a(r0Var, this.f23124d, null);
                    this.f23121a = 1;
                    if (androidx.compose.foundation.gestures.z2.e(n0Var, c0170a, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        e(o90 o90Var) {
            this.f23120a = o90Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.s0.g(new a(n0Var, this.f23120a, null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o90 f23142a;

        /* JADX INFO: compiled from: BasicTooltip.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1", f = "BasicTooltip.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23143a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f23144b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f23145c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ o90 f23146d;

            /* JADX INFO: renamed from: androidx.compose.material3.internal.c1$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BasicTooltip.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1", f = "BasicTooltip.kt", i = {0, 0}, l = {253}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "pass"}, s = {"L$0", "L$1"})
            static final class C0173a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f23147b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f23148c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private /* synthetic */ Object f23149d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f23150e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ o90 f23151f;

                /* JADX INFO: renamed from: androidx.compose.material3.internal.c1$f$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: BasicTooltip.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1$1", f = "BasicTooltip.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {})
                static final class C0174a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f23152a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ o90 f23153b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0174a(o90 o90Var, Continuation<? super C0174a> continuation) {
                        super(2, continuation);
                        this.f23153b = o90Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0174a(this.f23153b, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f23152a;
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            o90 o90Var = this.f23153b;
                            z4 z4Var = z4.UserInput;
                            this.f23152a = 1;
                            if (o90Var.c(z4Var, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                        }
                        return Unit.f107790a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                        return ((C0174a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0173a(kotlinx.coroutines.r0 r0Var, o90 o90Var, Continuation<? super C0173a> continuation) {
                    super(2, continuation);
                    this.f23150e = r0Var;
                    this.f23151f = o90Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0173a c0173a = new C0173a(this.f23150e, this.f23151f, continuation);
                    c0173a.f23149d = obj;
                    return c0173a;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0031 -> B:12:0x0034). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                    /*
                        r11 = this;
                        kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                        int r1 = r11.f23148c
                        r2 = 1
                        if (r1 == 0) goto L1d
                        if (r1 != r2) goto L15
                        java.lang.Object r1 = r11.f23147b
                        androidx.compose.ui.input.pointer.u r1 = (androidx.compose.ui.input.pointer.u) r1
                        java.lang.Object r3 = r11.f23149d
                        androidx.compose.ui.input.pointer.c r3 = (androidx.compose.ui.input.pointer.c) r3
                        kotlin.ResultKt.n(r12)
                        goto L34
                    L15:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r0)
                        throw r12
                    L1d:
                        kotlin.ResultKt.n(r12)
                        java.lang.Object r12 = r11.f23149d
                        androidx.compose.ui.input.pointer.c r12 = (androidx.compose.ui.input.pointer.c) r12
                        androidx.compose.ui.input.pointer.u r1 = androidx.compose.ui.input.pointer.u.Main
                        r3 = r12
                    L27:
                        r11.f23149d = r3
                        r11.f23147b = r1
                        r11.f23148c = r2
                        java.lang.Object r12 = r3.W8(r1, r11)
                        if (r12 != r0) goto L34
                        return r0
                    L34:
                        androidx.compose.ui.input.pointer.s r12 = (androidx.compose.ui.input.pointer.s) r12
                        java.util.List r4 = r12.e()
                        r5 = 0
                        java.lang.Object r4 = r4.get(r5)
                        androidx.compose.ui.input.pointer.f0 r4 = (androidx.compose.ui.input.pointer.f0) r4
                        int r4 = r4.G()
                        androidx.compose.ui.input.pointer.t0$a r5 = androidx.compose.ui.input.pointer.t0.f33964b
                        r5.getClass()
                        int r5 = androidx.compose.ui.input.pointer.t0.b()
                        if (r4 != r5) goto L27
                        int r12 = r12.j()
                        androidx.compose.ui.input.pointer.w$a r4 = androidx.compose.ui.input.pointer.w.f33972b
                        r4.getClass()
                        int r4 = androidx.compose.ui.input.pointer.w.a()
                        if (r12 != r4) goto L71
                        kotlinx.coroutines.r0 r5 = r11.f23150e
                        androidx.compose.material3.internal.c1$f$a$a$a r8 = new androidx.compose.material3.internal.c1$f$a$a$a
                        androidx.compose.material3.o90 r12 = r11.f23151f
                        r4 = 0
                        r8.<init>(r12, r4)
                        r6 = 0
                        r7 = 0
                        r9 = 3
                        r10 = 0
                        kotlinx.coroutines.i.e(r5, r6, r7, r8, r9, r10)
                        goto L27
                    L71:
                        int r4 = androidx.compose.ui.input.pointer.w.b()
                        if (r12 != r4) goto L27
                        androidx.compose.material3.o90 r12 = r11.f23151f
                        r12.dismiss()
                        goto L27
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.c1.f.a.C0173a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                    return ((C0173a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.input.pointer.n0 n0Var, o90 o90Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f23145c = n0Var;
                this.f23146d = o90Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f23145c, this.f23146d, continuation);
                aVar.f23144b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23143a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f23144b;
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f23145c;
                    C0173a c0173a = new C0173a(r0Var, this.f23146d, null);
                    this.f23143a = 1;
                    if (n0Var.T6(c0173a, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        f(o90 o90Var) {
            this.f23142a = o90Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.s0.g(new a(n0Var, this.f23142a, null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$keyboardBehavior$1$1", f = "BasicTooltip.kt", i = {}, l = {301}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.v0 f23155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o90 f23156c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(androidx.compose.ui.focus.v0 v0Var, o90 o90Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f23155b = v0Var;
            this.f23156c = o90Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f23155b, this.f23156c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23154a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (this.f23155b.a()) {
                    o90 o90Var = this.f23156c;
                    z4 z4Var = z4.PreventUserInput;
                    this.f23154a = 1;
                    if (o90Var.c(z4Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            if (this.f23156c.isVisible() && !this.f23155b.a()) {
                this.f23156c.dismiss();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h implements Function1<androidx.compose.ui.input.key.c, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o90 f23157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<Boolean> f23158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f23159c;

        h(o90 o90Var, e5<Boolean> e5Var, boolean z10) {
            this.f23157a = o90Var;
            this.f23158b = e5Var;
            this.f23159c = z10;
        }

        public final Boolean d(KeyEvent keyEvent) {
            if (!this.f23157a.isVisible()) {
                this.f23158b.setValue(Boolean.FALSE);
            }
            if (this.f23159c) {
                int iB = androidx.compose.ui.input.key.e.b(keyEvent);
                androidx.compose.ui.input.key.d.f33718b.getClass();
                if (iB == androidx.compose.ui.input.key.d.f33721e) {
                    long jA = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                    androidx.compose.ui.input.key.b.f33566b.getClass();
                    if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.C0) && this.f23157a.isVisible()) {
                        e5<Boolean> e5Var = this.f23158b;
                        Boolean bool = Boolean.TRUE;
                        e5Var.setValue(bool);
                        return bool;
                    }
                }
            }
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
            return d(cVar.h());
        }
    }

    public static /* synthetic */ boolean c(kotlinx.coroutines.r0 r0Var, o90 o90Var) {
        u(r0Var, o90Var);
        return true;
    }

    public static androidx.compose.runtime.r1 g(o90 o90Var, androidx.compose.runtime.s1 s1Var) {
        return new a(o90Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final androidx.compose.ui.window.v vVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l o90 o90Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function0<Unit> function0, boolean z10, boolean z11, boolean z12, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function0<Unit> function02;
        int i15;
        int i16;
        boolean z13;
        int i17;
        int i18;
        final o90 o90Var2;
        final boolean z14;
        final androidx.compose.ui.g0 g0Var3;
        final Function0<Unit> function03;
        final boolean z15;
        o7 o7VarC0;
        e5 e5Var;
        int i19;
        int i20;
        boolean z16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1221877520);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(vVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function23 = function2;
                i12 |= h0VarA0.t0(function23) ? 32 : 16;
            }
            if ((i11 & 4) == 0) {
                i12 |= i5.R0;
            } else if ((i10 & i5.R0) == 0) {
                i12 |= (i10 & 512) == 0 ? h0VarA0.M(o90Var) : h0VarA0.t0(o90Var) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function02 = function0;
                        i12 |= h0VarA0.t0(function02) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                        i16 = 196608;
                        z13 = z10;
                    } else {
                        i16 = 196608;
                        z13 = z10;
                        if ((i10 & n.c.f61245m) == 0) {
                            i12 |= h0VarA0.P(z13) ? 131072 : 65536;
                        }
                    }
                    i17 = i11 & 64;
                    if (i17 == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.P(z11) ? 1048576 : 524288;
                    }
                    i18 = i11 & 128;
                    if (i18 == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.P(z12) ? 8388608 : 4194304;
                    }
                    if ((i11 & 256) != 0) {
                        if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.t0(function22) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        boolean z17 = true;
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            Function0<Unit> function04 = i14 != 0 ? null : function02;
                            if (i15 != 0) {
                                z13 = false;
                            }
                            boolean z18 = i17 != 0 ? true : z11;
                            boolean z19 = i18 != 0 ? false : z12;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1221877520, i12, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                            }
                            Object objR0 = h0VarA0.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                                h0VarA0.h0(objR0);
                            }
                            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
                            Object objR02 = h0VarA0.r0();
                            if (objR02 == aVar.a()) {
                                objR02 = y8.g(Boolean.FALSE, null, 2, null);
                                h0VarA0.h0(objR02);
                            }
                            e5 e5Var2 = (e5) objR02;
                            boolean z20 = z19 && (((x2) z(h0VarA0, 0)).getValue().booleanValue() || ((Boolean) e5Var2.getValue()).booleanValue());
                            g0.a aVar2 = androidx.compose.ui.g0.O;
                            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar2);
                            Function0<Unit> function05 = function04;
                            g.a aVar3 = androidx.compose.ui.node.g.S;
                            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
                            if (h0VarA0.b0() == null) {
                                androidx.compose.runtime.a0.r();
                                throw null;
                            }
                            h0VarA0.A();
                            if (h0VarA0.Y()) {
                                h0VarA0.z0(function0B);
                            } else {
                                h0VarA0.v();
                            }
                            Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU);
                            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                            }
                            q9.o(h0VarA0, g0VarN, aVar3.g());
                            if (o90Var.isVisible()) {
                                h0VarA0.N(-1891243071);
                                if (z13 || z20) {
                                    i20 = i12;
                                    z16 = true;
                                } else {
                                    i20 = i12;
                                    z16 = false;
                                }
                                i19 = i20;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24 = function23;
                                e5Var = e5Var2;
                                n(vVar, o90Var, function05, r0Var, z16, e5Var, function24, h0VarA0, (i20 & 14) | i16 | ((i20 >> 3) & org.objectweb.asm.w.Y1) | ((i20 >> 6) & 896) | ((i20 << 15) & 3670016));
                                h0VarA0 = h0VarA0;
                                h0VarA0.J();
                            } else {
                                e5Var = e5Var2;
                                i19 = i12;
                                h0VarA0.N(-1890863476);
                                h0VarA0.J();
                            }
                            o90Var2 = o90Var;
                            boolean z21 = z18;
                            boolean z22 = z19;
                            g0Var3 = g0Var4;
                            q(z21, o90Var2, e5Var, z22, g0Var3, function22, h0VarA0, ((i19 >> 18) & 14) | i5.R0 | ((i19 >> 3) & org.objectweb.asm.w.Y1) | ((i19 >> 12) & 7168) | (57344 & (i19 << 3)) | ((i19 >> 9) & org.objectweb.asm.w.f117652d), 0);
                            h0VarA0.y();
                            if ((i19 & 896) != 256 && ((i19 & 512) == 0 || !h0VarA0.t0(o90Var2))) {
                                z17 = false;
                            }
                            Object objR03 = h0VarA0.r0();
                            if (z17 || objR03 == aVar.a()) {
                                objR03 = new Function1() { // from class: androidx.compose.material3.internal.w0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return new c1.a(o90Var2);
                                    }
                                };
                                h0VarA0.h0(objR03);
                            }
                            androidx.compose.runtime.y1.d(o90Var2, (Function1) objR03, h0VarA0, (i19 >> 6) & 14);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z14 = z21;
                            z15 = z22;
                            function03 = function05;
                        } else {
                            o90Var2 = o90Var;
                            h0VarA0.E();
                            z14 = z11;
                            g0Var3 = g0Var2;
                            function03 = function02;
                            z15 = z12;
                        }
                        androidx.compose.runtime.h0 h0Var2 = h0VarA0;
                        final boolean z23 = z13;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            final o90 o90Var3 = o90Var2;
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.x0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return c1.k(vVar, function2, o90Var3, g0Var3, function03, z23, z14, z15, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 100663296;
                    boolean z172 = true;
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    }
                    androidx.compose.runtime.h0 h0Var22 = h0VarA0;
                    final boolean z232 = z13;
                    o7VarC0 = h0Var22.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function02 = function0;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                i17 = i11 & 64;
                if (i17 == 0) {
                }
                i18 = i11 & 128;
                if (i18 == 0) {
                }
                if ((i11 & 256) != 0) {
                }
                boolean z1722 = true;
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                }
                androidx.compose.runtime.h0 h0Var222 = h0VarA0;
                final boolean z2322 = z13;
                o7VarC0 = h0Var222.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function02 = function0;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            i17 = i11 & 64;
            if (i17 == 0) {
            }
            i18 = i11 & 128;
            if (i18 == 0) {
            }
            if ((i11 & 256) != 0) {
            }
            boolean z17222 = true;
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            androidx.compose.runtime.h0 h0Var2222 = h0VarA0;
            final boolean z23222 = z13;
            o7VarC0 = h0Var2222.c0();
            if (o7VarC0 != null) {
            }
        }
        function23 = function2;
        if ((i11 & 4) == 0) {
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function02 = function0;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        i17 = i11 & 64;
        if (i17 == 0) {
        }
        i18 = i11 & 128;
        if (i18 == 0) {
        }
        if ((i11 & 256) != 0) {
        }
        boolean z172222 = true;
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        androidx.compose.runtime.h0 h0Var22222 = h0VarA0;
        final boolean z232222 = z13;
        o7VarC0 = h0Var22222.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final androidx.compose.runtime.r1 j(o90 o90Var, androidx.compose.runtime.s1 s1Var) {
        return new a(o90Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.window.v vVar, Function2 function2, o90 o90Var, androidx.compose.ui.g0 g0Var, Function0 function0, boolean z10, boolean z11, boolean z12, Function2 function22, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(vVar, function2, o90Var, g0Var, function0, z10, z11, z12, function22, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @a9
    @qd.l
    public static final o90 l(boolean z10, boolean z11, @qd.l a5 a5Var) {
        return new e1(z10, z11, a5Var);
    }

    public static o90 m(boolean z10, boolean z11, a5 a5Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            a5Var = t0.f23489a.a();
        }
        return new e1(z10, z11, a5Var);
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void n(final androidx.compose.ui.window.v vVar, final o90 o90Var, final Function0<Unit> function0, final kotlinx.coroutines.r0 r0Var, final boolean z10, final e5<Boolean> e5Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1413720282);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(vVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0VarA0.M(o90Var) : h0VarA0.t0(o90Var) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(function0) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(r0Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.P(z10) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(e5Var) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.t0(function2) ? 1048576 : 524288;
        }
        if (h0VarA0.r((599187 & i11) != 599186, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1413720282, i11, -1, "androidx.compose.material3.internal.TooltipPopup (BasicTooltip.kt:169)");
            }
            String strA = f1.f23240a.a(h0VarA0, 6);
            boolean zT0 = ((i11 & 896) == 256) | ((i11 & org.objectweb.asm.w.Y1) == 32 || ((i11 & 64) != 0 && h0VarA0.t0(o90Var))) | h0VarA0.t0(r0Var) | ((458752 & i11) == 131072);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material3.internal.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return c1.p(function0, o90Var, r0Var, e5Var);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.window.c.a(vVar, (Function0) objR0, new androidx.compose.ui.window.w(z10, false, false, false, 14, (DefaultConstructorMarker) null), androidx.compose.runtime.internal.a0.e(-1287705660, true, new c(strA, function2), h0VarA0, 54), h0VarA0, (i11 & 14) | 3072, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return c1.o(vVar, o90Var, function0, r0Var, z10, e5Var, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(androidx.compose.ui.window.v vVar, o90 o90Var, Function0 function0, kotlinx.coroutines.r0 r0Var, boolean z10, e5 e5Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        n(vVar, o90Var, function0, r0Var, z10, e5Var, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function0 function0, o90 o90Var, kotlinx.coroutines.r0 r0Var, e5 e5Var) {
        if (function0 != null) {
            function0.invoke();
        } else if (o90Var.isVisible()) {
            kotlinx.coroutines.k.f(r0Var, null, null, new b(o90Var, null), 3, null);
            e5Var.setValue(Boolean.FALSE);
        }
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c4  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void q(final boolean z10, final o90 o90Var, final e5<Boolean> e5Var, final boolean z11, androidx.compose.ui.g0 g0Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        e5<Boolean> e5Var2;
        boolean z12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1873232064);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= (i10 & 64) == 0 ? h0VarA0.M(o90Var) : h0VarA0.t0(o90Var) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= i5.R0;
            e5Var2 = e5Var;
        } else {
            e5Var2 = e5Var;
            if ((i10 & i5.R0) == 0) {
                i12 |= h0VarA0.M(e5Var2) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                z12 = z11;
                i12 |= h0VarA0.P(z12) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
                }
                if ((i11 & 32) != 0) {
                    i12 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i12 |= h0VarA0.t0(function2) ? 131072 : 65536;
                }
                i14 = i12;
                if (h0VarA0.r((74899 & i14) != 74898, i14 & 1)) {
                    if (i13 != 0) {
                        g0Var2 = androidx.compose.ui.g0.O;
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(1873232064, i14, -1, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:146)");
                    }
                    Object objR0 = h0VarA0.r0();
                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                        h0VarA0.h0(objR0);
                    }
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
                    androidx.compose.ui.g0 g0VarW = w(s(v(g0Var2, z10, o90Var), f1.f23240a.b(h0VarA0, 6), z10, o90Var, r0Var), z10, o90Var, r0Var, z12, e5Var2);
                    androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                    int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW);
                    g.a aVar = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                    if (h0VarA0.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw null;
                    }
                    h0VarA0.A();
                    if (h0VarA0.Y()) {
                        h0VarA0.z0(function0B);
                    } else {
                        h0VarA0.v();
                    }
                    Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                        androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                    }
                    q9.o(h0VarA0, g0VarN, aVar.g());
                    if (androidx.compose.foundation.r0.a((i14 >> 15) & 14, function2, h0VarA0)) {
                        androidx.compose.runtime.j0.P();
                    }
                } else {
                    h0VarA0.E();
                }
                final androidx.compose.ui.g0 g0Var3 = g0Var2;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.b1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return c1.r(z10, o90Var, e5Var, z11, g0Var3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 24576;
            g0Var2 = g0Var;
            if ((i11 & 32) != 0) {
            }
            i14 = i12;
            if (h0VarA0.r((74899 & i14) != 74898, i14 & 1)) {
            }
            final androidx.compose.ui.g0 g0Var32 = g0Var2;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        z12 = z11;
        i13 = i11 & 16;
        if (i13 != 0) {
        }
        g0Var2 = g0Var;
        if ((i11 & 32) != 0) {
        }
        i14 = i12;
        if (h0VarA0.r((74899 & i14) != 74898, i14 & 1)) {
        }
        final androidx.compose.ui.g0 g0Var322 = g0Var2;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(boolean z10, o90 o90Var, e5 e5Var, boolean z11, androidx.compose.ui.g0 g0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q(z10, o90Var, e5Var, z11, g0Var, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 s(androidx.compose.ui.g0 g0Var, final String str, boolean z10, final o90 o90Var, final kotlinx.coroutines.r0 r0Var) {
        return z10 ? n1.e(g0Var, new Function1() { // from class: androidx.compose.material3.internal.z0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c1.t(str, r0Var, o90Var, (androidx.compose.ui.semantics.k0) obj);
            }
        }) : g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str, final kotlinx.coroutines.r0 r0Var, final o90 o90Var, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.b1(k0Var, str, new Function0() { // from class: androidx.compose.material3.internal.a1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                c1.c(r0Var, o90Var);
                return Boolean.TRUE;
            }
        });
        return Unit.f107790a;
    }

    private static final boolean u(kotlinx.coroutines.r0 r0Var, o90 o90Var) {
        kotlinx.coroutines.k.f(r0Var, null, null, new d(o90Var, null), 3, null);
        return true;
    }

    private static final androidx.compose.ui.g0 v(androidx.compose.ui.g0 g0Var, boolean z10, o90 o90Var) {
        return z10 ? androidx.compose.ui.input.pointer.a1.e(androidx.compose.ui.input.pointer.a1.e(g0Var, o90Var, new e(o90Var)), o90Var, new f(o90Var)) : g0Var;
    }

    private static final androidx.compose.ui.g0 w(androidx.compose.ui.g0 g0Var, boolean z10, final o90 o90Var, final kotlinx.coroutines.r0 r0Var, boolean z11, e5<Boolean> e5Var) {
        if (z10) {
            return androidx.compose.ui.input.key.g.b(androidx.compose.ui.focus.f.a(g0Var, new Function1() { // from class: androidx.compose.material3.internal.y0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c1.x(r0Var, o90Var, (androidx.compose.ui.focus.v0) obj);
                }
            }), new h(o90Var, e5Var, z11));
        }
        e5Var.setValue(Boolean.FALSE);
        return g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(kotlinx.coroutines.r0 r0Var, o90 o90Var, androidx.compose.ui.focus.v0 v0Var) {
        kotlinx.coroutines.k.f(r0Var, null, null, new g(v0Var, o90Var, null), 3, null);
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final o90 y(boolean z10, boolean z11, @qd.m a5 a5Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            a5Var = t0.f23489a.a();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1483057531, i10, -1, "androidx.compose.material3.internal.rememberBasicTooltipState (BasicTooltip.kt:346)");
        }
        boolean z12 = ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.P(z11)) || (i10 & 48) == 32) | ((((i10 & 896) ^ i5.R0) > 256 && h0Var.M(a5Var)) || (i10 & i5.R0) == 256);
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new e1(z10, z11, a5Var);
            h0Var.h0(objR0);
        }
        e1 e1Var = (e1) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e1Var;
    }

    @androidx.compose.runtime.q
    private static final d9<Boolean> z(androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1960751094, i10, -1, "androidx.compose.material3.internal.rememberTouchExplorationOrSwitchAccessServiceState (BasicTooltip.kt:456)");
        }
        d9<Boolean> d9VarN = androidx.compose.material3.internal.h.n(true, true, false, h0Var, 438, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarN;
    }
}
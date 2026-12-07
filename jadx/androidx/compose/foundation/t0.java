package androidx.compose.foundation;

import androidx.compose.foundation.gestures.f3;
import androidx.compose.foundation.t0;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: BasicTooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001am\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001ac\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aD\u0010\u0013\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\b2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001aB\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001a\u001a\u00020\b*\u00020\b2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001e\u001a\u00020\b*\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010$\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%\u001a-\u0010&\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/compose/ui/window/v;", "positionProvider", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "tooltip", "Landroidx/compose/foundation/u0;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "focusable", "enableUserInput", "propagateMinConstraints", "content", "m", "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "l", "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "y", "(ZLandroidx/compose/foundation/u0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Lkotlinx/coroutines/r0;", "scope", "t", "(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "enabled", "D", "(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/u0;)Landroidx/compose/ui/g0;", "", "label", "A", "(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;", "initialIsVisible", "isPersistent", "Landroidx/compose/foundation/a5;", "mutatorMutex", "E", "(ZZLandroidx/compose/foundation/a5;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/u0;", "r", "(ZZLandroidx/compose/foundation/a5;)Landroidx/compose/foundation/u0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,423:1\n615#2:424\n612#2,6:425\n615#2:444\n612#2,6:445\n1047#3,3:431\n1050#3,3:435\n1047#3,6:438\n1047#3,3:451\n1050#3,3:455\n1047#3,6:494\n1047#3,6:500\n1047#3,6:511\n613#4:434\n613#4:454\n70#5:458\n67#5,9:459\n77#5:493\n70#5:517\n67#5,9:518\n77#5:552\n81#6,6:468\n88#6,6:483\n96#6:492\n81#6,6:527\n88#6,6:542\n96#6:551\n402#7,9:474\n411#7,3:489\n402#7,9:533\n411#7,3:548\n68#8,5:506\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipKt\n*L\n86#1:424\n86#1:425,6\n146#1:444\n146#1:445,6\n86#1:431,3\n86#1:435,3\n106#1:438,6\n146#1:451,3\n146#1:455,3\n171#1:494,6\n279#1:500,6\n180#1:511,6\n86#1:434\n146#1:454\n148#1:458\n148#1:459,9\n148#1:493\n178#1:517\n178#1:518,9\n178#1:552\n148#1:468,6\n148#1:483,6\n148#1:492\n178#1:527,6\n178#1:542,6\n178#1:551\n148#1:474,9\n148#1:489,3\n178#1:533,9\n178#1:548,3\n106#1:506,5\n*E\n"})
public final class t0 {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipKt\n*L\n1#1,629:1\n106#2:630\n*E\n"})
    public static final class a implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u0 f13049a;

        public a(u0 u0Var) {
            this.f13049a = u0Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f13049a.a();
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.BasicTooltipKt$TooltipPopup$1$1$1", f = "BasicTooltip.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u0 f13051b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(u0 u0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13051b = u0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f13051b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f13050a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f13051b.dismiss();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.BasicTooltipKt$anchorSemantics$1$1$1", f = "BasicTooltip.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u0 f13053b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(u0 u0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f13053b = u0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f13053b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13052a;
            if (i10 == 0) {
                ResultKt.n(obj);
                u0 u0Var = this.f13053b;
                this.f13052a = 1;
                if (u0.e(u0Var, null, this, 1, null) == coroutineSingletons) {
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
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u0 f13054a;

        /* JADX INFO: compiled from: BasicTooltip.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.BasicTooltipKt$handleGestures$1$1", f = "BasicTooltip.kt", i = {}, l = {org.objectweb.asm.w.D3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13055a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f13056b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f13057c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ u0 f13058d;

            /* JADX INFO: renamed from: androidx.compose.foundation.t0$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BasicTooltip.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.BasicTooltipKt$handleGestures$1$1$1", f = "BasicTooltip.kt", i = {0, 0, 1, 1}, l = {199, 202, 208}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "pass", "$this$awaitEachGesture", "pass"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
            static final class C0096a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f13059b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f13060c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private /* synthetic */ Object f13061d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f13062e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ u0 f13063f;

                /* JADX INFO: renamed from: androidx.compose.foundation.t0$d$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: BasicTooltip.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.compose.foundation.BasicTooltipKt$handleGestures$1$1$1$1", f = "BasicTooltip.kt", i = {}, l = {HttpStatus.SC_RESET_CONTENT}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0097a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f13064a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ u0 f13065b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0097a(u0 u0Var, Continuation<? super C0097a> continuation) {
                        super(2, continuation);
                        this.f13065b = u0Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0097a(this.f13065b, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f13064a;
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            u0 u0Var = this.f13065b;
                            z4 z4Var = z4.UserInput;
                            this.f13064a = 1;
                            if (u0Var.c(z4Var, this) == coroutineSingletons) {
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
                        return ((C0097a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0096a(kotlinx.coroutines.r0 r0Var, u0 u0Var, Continuation<? super C0096a> continuation) {
                    super(2, continuation);
                    this.f13062e = r0Var;
                    this.f13063f = u0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0096a c0096a = new C0096a(this.f13062e, this.f13063f, continuation);
                    c0096a.f13061d = obj;
                    return c0096a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
                
                    if (r1 == r0) goto L28;
                 */
                /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    androidx.compose.ui.input.pointer.u uVar;
                    Object objF;
                    androidx.compose.ui.input.pointer.c cVar;
                    Object objU;
                    Object objW8;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f13060c;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f13061d;
                        uVar = androidx.compose.ui.input.pointer.u.Initial;
                        this.f13061d = cVar2;
                        this.f13059b = uVar;
                        this.f13060c = 1;
                        objF = androidx.compose.foundation.gestures.j5.f(cVar2, false, uVar, this, 1, null);
                        if (objF != coroutineSingletons) {
                            cVar = cVar2;
                        }
                        return coroutineSingletons;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                            objW8 = obj;
                            List<androidx.compose.ui.input.pointer.f0> listE = ((androidx.compose.ui.input.pointer.s) objW8).e();
                            int size = listE.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                listE.get(i11).a();
                            }
                            return Unit.f107790a;
                        }
                        androidx.compose.ui.input.pointer.u uVar2 = (androidx.compose.ui.input.pointer.u) this.f13059b;
                        cVar = (androidx.compose.ui.input.pointer.c) this.f13061d;
                        ResultKt.n(obj);
                        uVar = uVar2;
                        objU = obj;
                        if (((androidx.compose.foundation.gestures.f3) objU) instanceof f3.c) {
                            kotlinx.coroutines.k.f(this.f13062e, null, null, new C0097a(this.f13063f, null), 3, null);
                            this.f13061d = null;
                            this.f13059b = null;
                            this.f13060c = 3;
                            objW8 = cVar.W8(uVar, this);
                        }
                        return Unit.f107790a;
                    }
                    androidx.compose.ui.input.pointer.u uVar3 = (androidx.compose.ui.input.pointer.u) this.f13059b;
                    cVar = (androidx.compose.ui.input.pointer.c) this.f13061d;
                    ResultKt.n(obj);
                    uVar = uVar3;
                    objF = obj;
                    int iG = ((androidx.compose.ui.input.pointer.f0) objF).G();
                    androidx.compose.ui.input.pointer.t0.f33964b.getClass();
                    if (iG == androidx.compose.ui.input.pointer.t0.f33966d || iG == androidx.compose.ui.input.pointer.t0.f33968f) {
                        this.f13061d = cVar;
                        this.f13059b = uVar;
                        this.f13060c = 2;
                        objU = androidx.compose.foundation.gestures.j5.u(cVar, uVar, this);
                        if (objU != coroutineSingletons) {
                            if (((androidx.compose.foundation.gestures.f3) objU) instanceof f3.c) {
                            }
                        }
                        return coroutineSingletons;
                    }
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                    return ((C0096a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.input.pointer.n0 n0Var, u0 u0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13057c = n0Var;
                this.f13058d = u0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f13057c, this.f13058d, continuation);
                aVar.f13056b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13055a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f13056b;
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f13057c;
                    C0096a c0096a = new C0096a(r0Var, this.f13058d, null);
                    this.f13055a = 1;
                    if (androidx.compose.foundation.gestures.z2.e(n0Var, c0096a, this) == coroutineSingletons) {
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

        d(u0 u0Var) {
            this.f13054a = u0Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.s0.g(new a(n0Var, this.f13054a, null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class e implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u0 f13066a;

        /* JADX INFO: compiled from: BasicTooltip.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.BasicTooltipKt$handleGestures$2$1", f = "BasicTooltip.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13067a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f13068b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f13069c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ u0 f13070d;

            /* JADX INFO: renamed from: androidx.compose.foundation.t0$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BasicTooltip.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.BasicTooltipKt$handleGestures$2$1$1", f = "BasicTooltip.kt", i = {0, 0}, l = {223}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "pass"}, s = {"L$0", "L$1"}, v = 1)
            static final class C0098a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f13071b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f13072c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private /* synthetic */ Object f13073d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f13074e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ u0 f13075f;

                /* JADX INFO: renamed from: androidx.compose.foundation.t0$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: BasicTooltip.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.compose.foundation.BasicTooltipKt$handleGestures$2$1$1$1", f = "BasicTooltip.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0099a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f13076a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ u0 f13077b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0099a(u0 u0Var, Continuation<? super C0099a> continuation) {
                        super(2, continuation);
                        this.f13077b = u0Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0099a(this.f13077b, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f13076a;
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            u0 u0Var = this.f13077b;
                            z4 z4Var = z4.UserInput;
                            this.f13076a = 1;
                            if (u0Var.c(z4Var, this) == coroutineSingletons) {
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
                        return ((C0099a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0098a(kotlinx.coroutines.r0 r0Var, u0 u0Var, Continuation<? super C0098a> continuation) {
                    super(2, continuation);
                    this.f13074e = r0Var;
                    this.f13075f = u0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0098a c0098a = new C0098a(this.f13074e, this.f13075f, continuation);
                    c0098a.f13073d = obj;
                    return c0098a;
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
                        int r1 = r11.f13072c
                        r2 = 1
                        if (r1 == 0) goto L1d
                        if (r1 != r2) goto L15
                        java.lang.Object r1 = r11.f13071b
                        androidx.compose.ui.input.pointer.u r1 = (androidx.compose.ui.input.pointer.u) r1
                        java.lang.Object r3 = r11.f13073d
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
                        java.lang.Object r12 = r11.f13073d
                        androidx.compose.ui.input.pointer.c r12 = (androidx.compose.ui.input.pointer.c) r12
                        androidx.compose.ui.input.pointer.u r1 = androidx.compose.ui.input.pointer.u.Main
                        r3 = r12
                    L27:
                        r11.f13073d = r3
                        r11.f13071b = r1
                        r11.f13072c = r2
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
                        kotlinx.coroutines.r0 r5 = r11.f13074e
                        androidx.compose.foundation.t0$e$a$a$a r8 = new androidx.compose.foundation.t0$e$a$a$a
                        androidx.compose.foundation.u0 r12 = r11.f13075f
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
                        androidx.compose.foundation.u0 r12 = r11.f13075f
                        r12.dismiss()
                        goto L27
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.t0.e.a.C0098a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                    return ((C0098a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.input.pointer.n0 n0Var, u0 u0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13069c = n0Var;
                this.f13070d = u0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f13069c, this.f13070d, continuation);
                aVar.f13068b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13067a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f13068b;
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f13069c;
                    C0098a c0098a = new C0098a(r0Var, this.f13070d, null);
                    this.f13067a = 1;
                    if (n0Var.T6(c0098a, this) == coroutineSingletons) {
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

        e(u0 u0Var) {
            this.f13066a = u0Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.s0.g(new a(n0Var, this.f13066a, null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    private static final androidx.compose.ui.g0 A(androidx.compose.ui.g0 g0Var, final String str, boolean z10, final u0 u0Var, final kotlinx.coroutines.r0 r0Var) {
        return z10 ? androidx.compose.ui.semantics.y.e(g0Var, true, new Function1() { // from class: androidx.compose.foundation.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return t0.B(str, r0Var, u0Var, (androidx.compose.ui.semantics.k0) obj);
            }
        }) : g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(String str, final kotlinx.coroutines.r0 r0Var, final u0 u0Var, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.b1(k0Var, str, new Function0() { // from class: androidx.compose.foundation.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                t0.b(r0Var, u0Var);
                return Boolean.TRUE;
            }
        });
        return Unit.f107790a;
    }

    private static final boolean C(kotlinx.coroutines.r0 r0Var, u0 u0Var) {
        kotlinx.coroutines.k.f(r0Var, null, null, new c(u0Var, null), 3, null);
        return true;
    }

    private static final androidx.compose.ui.g0 D(androidx.compose.ui.g0 g0Var, boolean z10, u0 u0Var) {
        return z10 ? androidx.compose.ui.input.pointer.a1.e(androidx.compose.ui.input.pointer.a1.e(g0Var, u0Var, new d(u0Var)), u0Var, new e(u0Var)) : g0Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10713, key = 1123859613, startOffset = 10292)
    @qd.l
    @w2
    @androidx.compose.runtime.q
    public static final u0 E(boolean z10, boolean z11, @qd.m a5 a5Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            a5Var = e0.f8139a.a();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1123859613, i10, -1, "androidx.compose.foundation.rememberBasicTooltipState (BasicTooltip.kt:278)");
        }
        boolean z12 = ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.P(z11)) || (i10 & 48) == 32) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(a5Var)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256);
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new v0(z10, z11, a5Var);
            h0Var.h0(objR0);
        }
        v0 v0Var = (v0) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v0Var;
    }

    public static androidx.compose.runtime.r1 a(u0 u0Var, androidx.compose.runtime.s1 s1Var) {
        return new a(u0Var);
    }

    public static /* synthetic */ boolean b(kotlinx.coroutines.r0 r0Var, u0 u0Var) {
        C(r0Var, u0Var);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 5275, key = 196062260, startOffset = 4704)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @w2
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with propagateMinConstraints instead.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void l(final androidx.compose.ui.window.v vVar, final Function2 function2, final u0 u0Var, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, final Function2 function22, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        int i14;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z13;
        final boolean z14;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(196062260);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(vVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.M(u0Var) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    z12 = z10;
                    i12 |= h0VarA0.P(z12) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        i12 |= h0VarA0.P(z11) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function22) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        z13 = z12;
                        z14 = z11;
                    } else {
                        androidx.compose.ui.g0 g0Var3 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        boolean z15 = i13 != 0 ? true : z12;
                        boolean z16 = i14 != 0 ? true : z11;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(196062260, i12, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.kt:123)");
                        }
                        h0Var2 = h0VarA0;
                        m(vVar, function2, u0Var, g0Var3, z15, z16, false, function22, h0Var2, (i12 & 14) | 1572864 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | ((i12 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var2 = g0Var3;
                        z13 = z15;
                        z14 = z16;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.g0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return t0.q(vVar, function2, u0Var, g0Var2, z13, z14, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                if ((i10 & 1572864) == 0) {
                }
                if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z10;
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        z12 = z10;
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
    @androidx.compose.runtime.internal.k0(endOffset = 4499, key = -542290032, startOffset = 3593)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @w2
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(@qd.l final androidx.compose.ui.window.v vVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l u0 u0Var, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, boolean z12, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        final androidx.compose.ui.window.v vVar2;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        int i15;
        boolean z15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z16;
        final boolean z17;
        final boolean z18;
        o7 o7VarC0;
        final u0 u0Var2 = u0Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-542290032);
        if ((i10 & 6) == 0) {
            vVar2 = vVar;
            i12 = (h0VarA0.M(vVar2) ? 4 : 2) | i10;
        } else {
            vVar2 = vVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.M(u0Var2) ? 256 : 128;
        }
        int i16 = i11 & 8;
        if (i16 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    z13 = z10;
                    i12 |= h0VarA0.P(z13) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        z14 = z11;
                        i12 |= h0VarA0.P(z14) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i10) == 0) {
                            z15 = z12;
                            i12 |= h0VarA0.P(z15) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            final boolean z19 = i13 != 0 ? true : z13;
                            if (i14 != 0) {
                                z14 = true;
                            }
                            if (i15 != 0) {
                                z15 = false;
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-542290032, i12, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.kt:84)");
                            }
                            Object objR0 = h0VarA0.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                                h0VarA0.h0(objR0);
                            }
                            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
                            int i17 = i12;
                            boolean z20 = z19;
                            u0Var2 = u0Var;
                            androidx.compose.ui.g0 g0Var5 = g0Var4;
                            boolean z21 = z14;
                            boolean z22 = z15;
                            y(z21, u0Var2, z22, g0Var5, androidx.compose.runtime.internal.a0.e(99800901, true, new Function2() { // from class: androidx.compose.foundation.j0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return t0.n(u0Var2, vVar2, r0Var, z19, function2, function22, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0VarA0, 54), h0VarA0, ((i17 >> 15) & 14) | 24576 | ((i17 >> 3) & org.objectweb.asm.w.Y1) | ((i17 >> 12) & 896) | (i17 & 7168), 0);
                            boolean z23 = (i17 & 896) == 256;
                            Object objR02 = h0VarA0.r0();
                            if (z23 || objR02 == aVar.a()) {
                                objR02 = new Function1() { // from class: androidx.compose.foundation.k0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return new t0.a(u0Var2);
                                    }
                                };
                                h0VarA0.h0(objR02);
                            }
                            androidx.compose.runtime.y1.d(u0Var2, (Function1) objR02, h0VarA0, (i17 >> 6) & 14);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z17 = z21;
                            z18 = z22;
                            g0Var3 = g0Var5;
                            h0Var2 = h0VarA0;
                            z16 = z20;
                        } else {
                            h0VarA0.E();
                            h0Var2 = h0VarA0;
                            g0Var3 = g0Var2;
                            z16 = z13;
                            z17 = z14;
                            z18 = z15;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            final u0 u0Var3 = u0Var2;
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.l0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return t0.p(vVar, function2, u0Var3, g0Var3, z16, z17, z18, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    z15 = z12;
                    if ((i10 & 12582912) == 0) {
                    }
                    if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z14 = z11;
                i15 = i11 & 64;
                if (i15 != 0) {
                }
                z15 = z12;
                if ((i10 & 12582912) == 0) {
                }
                if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z10;
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            z14 = z11;
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            z15 = z12;
            if ((i10 & 12582912) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        z13 = z10;
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        z14 = z11;
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        z15 = z12;
        if ((i10 & 12582912) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4432, key = 99800901, startOffset = 4136)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit n(u0 u0Var, androidx.compose.ui.window.v vVar, kotlinx.coroutines.r0 r0Var, boolean z10, Function2 function2, Function2 function22, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(99800901, i10, -1, "androidx.compose.foundation.BasicTooltipBox.<anonymous> (BasicTooltip.kt:92)");
            }
            if (u0Var.isVisible()) {
                h0Var.N(1051311053);
                t(vVar, u0Var, r0Var, z10, function2, h0Var, 0);
                h0Var.J();
            } else {
                h0Var.N(1051541693);
                h0Var.J();
            }
            if (s0.a(0, function22, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    private static final androidx.compose.runtime.r1 o(u0 u0Var, androidx.compose.runtime.s1 s1Var) {
        return new a(u0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.window.v vVar, Function2 function2, u0 u0Var, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, boolean z12, Function2 function22, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        m(vVar, function2, u0Var, g0Var, z10, z11, z12, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.window.v vVar, Function2 function2, u0 u0Var, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, Function2 function22, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(vVar, function2, u0Var, g0Var, z10, z11, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @a9
    @qd.l
    @w2
    public static final u0 r(boolean z10, boolean z11, @qd.l a5 a5Var) {
        return new v0(z10, z11, a5Var);
    }

    public static u0 s(boolean z10, boolean z11, a5 a5Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            a5Var = e0.f8139a.a();
        }
        return new v0(z10, z11, a5Var);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6733, key = -1882542163, startOffset = 5966)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void t(final androidx.compose.ui.window.v vVar, final u0 u0Var, final kotlinx.coroutines.r0 r0Var, final boolean z10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        androidx.compose.ui.window.v vVar2;
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1882542163);
        if ((i10 & 6) == 0) {
            vVar2 = vVar;
            i11 = (h0VarA0.M(vVar2) ? 4 : 2) | i10;
        } else {
            vVar2 = vVar;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(u0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(r0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.P(z10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if (h0VarA0.r((i11 & 9363) != 9362, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1882542163, i11, -1, "androidx.compose.foundation.TooltipPopup (BasicTooltip.kt:166)");
            }
            final String strA = w0.f16159a.a(h0VarA0, 6);
            boolean zT0 = h0VarA0.t0(r0Var) | ((i11 & org.objectweb.asm.w.Y1) == 32);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.foundation.n0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return t0.u(u0Var, r0Var);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.window.c.a(vVar2, (Function0) objR0, new androidx.compose.ui.window.w(z10, false, false, false, false, 30, (DefaultConstructorMarker) null), androidx.compose.runtime.internal.a0.e(916917707, true, new Function2() { // from class: androidx.compose.foundation.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t0.v(strA, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, (i11 & 14) | 3072, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t0.x(vVar, u0Var, r0Var, z10, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(u0 u0Var, kotlinx.coroutines.r0 r0Var) {
        if (u0Var.isVisible()) {
            kotlinx.coroutines.k.f(r0Var, null, null, new b(u0Var, null), 3, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6731, key = 916917707, startOffset = 6480)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit v(final String str, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(916917707, i10, -1, "androidx.compose.foundation.TooltipPopup.<anonymous> (BasicTooltip.kt:177)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zM = h0Var.M(str);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.foundation.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t0.w(str, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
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
            androidx.compose.animation.h0.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            q9.o(h0Var, g0VarN, q0.a(aVar2, h0Var, Integer.valueOf(iHashCode), h0Var));
            if (r0.a(0, function2, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.k.f35977b.getClass();
        androidx.compose.ui.semantics.h0.O1(k0Var, androidx.compose.ui.semantics.k.f35979d);
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(androidx.compose.ui.window.v vVar, u0 u0Var, kotlinx.coroutines.r0 r0Var, boolean z10, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        t(vVar, u0Var, r0Var, z10, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5903, key = 423692761, startOffset = 5338)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void y(final boolean z10, final u0 u0Var, final boolean z11, androidx.compose.ui.g0 g0Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(423692761);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(u0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.P(z11) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(423692761, i12, -1, "androidx.compose.foundation.WrappedAnchor (BasicTooltip.kt:144)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarA = A(D(g0Var, z10, u0Var), w0.f16159a.b(h0VarA0, 6), z10, u0Var, (kotlinx.coroutines.r0) objR0);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), z11);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarA);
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
            androidx.compose.animation.h0.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
            q9.o(h0VarA0, g0VarN, q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
            if (r0.a((i12 >> 12) & 14, function2, h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t0.z(z10, u0Var, z11, g0Var2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(boolean z10, u0 u0Var, boolean z11, androidx.compose.ui.g0 g0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        y(z10, u0Var, z11, g0Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}
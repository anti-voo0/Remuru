package androidx.compose.material3;

import android.R;
import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.material3.qs;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.AbstractComposeView;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ModalBottomSheet.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001DBa\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010$\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\"¢\u0006\u0004\b$\u0010%J3\u0010&\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010)R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006E"}, d2 = {"Landroidx/compose/material3/kk;", "Landroidx/activity/i0;", "Landroidx/compose/ui/platform/o5;", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/material3/nl;", "properties", "Landroidx/compose/ui/graphics/h2;", "contentColor", "Landroid/view/View;", "composeView", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Ljava/util/UUID;", "dialogId", "Landroidx/compose/animation/core/c;", "", "Landroidx/compose/animation/core/r;", "predictiveBackProgress", "Lkotlinx/coroutines/r0;", "scope", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/nl;JLandroid/view/View;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Ljava/util/UUID;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "s", "(Landroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/window/x;", "securePolicy", "t", "(Landroidx/compose/ui/window/x;)V", "Landroidx/compose/runtime/m0;", "parentComposition", "Landroidx/compose/runtime/q;", "children", "r", "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V", "u", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/nl;JLandroidx/compose/ui/unit/x;)V", "q", "()V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cancel", "e", "Lkotlin/jvm/functions/Function0;", "f", "Landroidx/compose/material3/nl;", "g", "J", "h", "Landroid/view/View;", "Landroidx/compose/material3/ik;", "i", "Landroidx/compose/material3/ik;", "dialogLayout", "Landroidx/compose/ui/unit/i;", "j", "F", "maxSupportedElevation", "Landroidx/compose/ui/platform/AbstractComposeView;", "c", "()Landroidx/compose/ui/platform/AbstractComposeView;", "subCompositionView", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@SourceDebugExtension({"SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheetDialogWrapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,655:1\n113#2:656\n1#3:657\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheetDialogWrapper\n*L\n470#1:656\n*E\n"})
final class kk extends androidx.activity.i0 implements androidx.compose.ui.platform.o5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f24352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private nl f24353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f24354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final View f24355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final ik f24356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f24357j;

    /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/material3/kk$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Landroidx/compose/material3/kk$b;", "Landroidx/activity/f1;", "", "isEnabled", "Lkotlinx/coroutines/r0;", "scope", "Landroidx/compose/animation/core/c;", "", "Landroidx/compose/animation/core/r;", "predictiveBackProgress", "Lkotlin/Function0;", "", "onDismissRequest", "<init>", "(ZLkotlinx/coroutines/r0;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function0;)V", "Landroidx/activity/m;", "backEvent", "handleOnBackStarted", "(Landroidx/activity/m;)V", "handleOnBackProgressed", "handleOnBackPressed", "()V", "handleOnBackCancelled", "a", "Lkotlinx/coroutines/r0;", "f", "()Lkotlinx/coroutines/r0;", "b", "Landroidx/compose/animation/core/c;", "e", "()Landroidx/compose/animation/core/c;", "c", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "g", "(Lkotlin/jvm/functions/Function0;)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b extends androidx.activity.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.r0 f24358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f24359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private Function0<Unit> f24360c;

        /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackCancelled$1", f = "ModalBottomSheet.android.kt", i = {}, l = {638}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f24361a;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f24361a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarE = b.this.e();
                    Float f10 = new Float(0.0f);
                    this.f24361a = 1;
                    if (androidx.compose.animation.core.c.i(cVarE, f10, null, null, null, this, 14, null) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: androidx.compose.material3.kk$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackProgressed$1", f = "ModalBottomSheet.android.kt", i = {}, l = {627}, m = "invokeSuspend", n = {}, s = {})
        static final class C0189b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f24363a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.activity.m f24365c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0189b(androidx.activity.m mVar, Continuation<? super C0189b> continuation) {
                super(2, continuation);
                this.f24365c = mVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new C0189b(this.f24365c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f24363a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarE = b.this.e();
                    Float f10 = new Float(androidx.compose.material3.internal.g3.f23266a.a(this.f24365c.b()));
                    this.f24363a = 1;
                    if (cVarE.C(f10, this) == coroutineSingletons) {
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
                return ((C0189b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackStarted$1", f = "ModalBottomSheet.android.kt", i = {}, l = {620}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f24366a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.activity.m f24368c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(androidx.activity.m mVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f24368c = mVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new c(this.f24368c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f24366a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarE = b.this.e();
                    Float f10 = new Float(androidx.compose.material3.internal.g3.f23266a.a(this.f24368c.b()));
                    this.f24366a = 1;
                    if (cVarE.C(f10, this) == coroutineSingletons) {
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

        public b(boolean z10, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, @qd.l Function0<Unit> function0) {
            super(z10);
            this.f24358a = r0Var;
            this.f24359b = cVar;
            this.f24360c = function0;
        }

        @qd.l
        public final Function0<Unit> d() {
            return this.f24360c;
        }

        @qd.l
        public final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> e() {
            return this.f24359b;
        }

        @qd.l
        public final kotlinx.coroutines.r0 f() {
            return this.f24358a;
        }

        public final void g(@qd.l Function0<Unit> function0) {
            this.f24360c = function0;
        }

        @Override // androidx.activity.f1
        public void handleOnBackCancelled() {
            kotlinx.coroutines.k.f(this.f24358a, null, null, new a(null), 3, null);
        }

        @Override // androidx.activity.f1
        public void handleOnBackPressed() {
            this.f24360c.invoke();
        }

        @Override // androidx.activity.f1
        public void handleOnBackProgressed(@qd.l androidx.activity.m mVar) {
            kotlinx.coroutines.k.f(this.f24358a, null, null, new C0189b(mVar, null), 3, null);
        }

        @Override // androidx.activity.f1
        public void handleOnBackStarted(@qd.l androidx.activity.m mVar) {
            kotlinx.coroutines.k.f(this.f24358a, null, null, new c(mVar, null), 3, null);
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24369a;

        static {
            int[] iArr = new int[androidx.compose.ui.unit.x.values().length];
            try {
                iArr[androidx.compose.ui.unit.x.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.unit.x.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24369a = iArr;
        }
    }

    public /* synthetic */ kk(Function0 function0, nl nlVar, long j10, View view, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar, UUID uuid, androidx.compose.animation.core.c cVar, kotlinx.coroutines.r0 r0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, nlVar, j10, view, xVar, eVar, uuid, cVar, r0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(kk kkVar) {
        kkVar.f24352e.invoke();
        return Unit.f107790a;
    }

    private final void s(androidx.compose.ui.unit.x xVar) {
        ik ikVar = this.f24356i;
        int i10 = c.f24369a[xVar.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        ikVar.setLayoutDirection(i11);
    }

    private final void t(androidx.compose.ui.window.x xVar) {
        boolean zP = androidx.compose.material3.internal.s0.p(xVar, tl.p(this.f24355h));
        Window window = getWindow();
        Intrinsics.m(window);
        window.setFlags(zP ? 8192 : -8193, 8192);
    }

    @Override // androidx.compose.ui.platform.o5
    @qd.l
    public AbstractComposeView c() {
        return this.f24356i;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(@qd.l MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.f24352e.invoke();
        }
        return zOnTouchEvent;
    }

    public final void q() {
        this.f24356i.l();
    }

    public final void r(@qd.l androidx.compose.runtime.m0 m0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        this.f24356i.M(m0Var, function2);
    }

    public final void u(@qd.l Function0<Unit> function0, @qd.l nl nlVar, long j10, @qd.l androidx.compose.ui.unit.x xVar) {
        this.f24352e = function0;
        this.f24353f = nlVar;
        this.f24354g = j10;
        t(nlVar.a());
        s(xVar);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    private kk(Function0<Unit> function0, nl nlVar, long j10, View view, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar, UUID uuid, androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, kotlinx.coroutines.r0 r0Var) {
        super(new ContextThemeWrapper(view.getContext(), qs.c.f26556b), 0, 2, null);
        this.f24352e = function0;
        this.f24353f = nlVar;
        this.f24354g = j10;
        this.f24355h = view;
        float f10 = 8;
        this.f24357j = f10;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        androidx.core.view.q2.c(window, false);
        ik ikVar = new ik(getContext(), window);
        ikVar.setTag(i0.b.J, "Dialog:" + uuid);
        ikVar.setClipChildren(false);
        ikVar.setElevation(eVar.va(f10));
        ikVar.setOutlineProvider(new a());
        this.f24356i = ikVar;
        setContentView(ikVar);
        androidx.lifecycle.q2.b(ikVar, androidx.lifecycle.q2.a(view));
        androidx.lifecycle.s2.b(ikVar, androidx.lifecycle.s2.a(view));
        androidx.savedstate.r.b(ikVar, androidx.savedstate.r.a(view));
        u(this.f24352e, this.f24353f, this.f24354g, xVar);
        androidx.core.view.r4 r4Var = new androidx.core.view.r4(window, window.getDecorView());
        Boolean boolD = this.f24353f.d();
        r4Var.i(boolD != null ? boolD.booleanValue() : tl.o(this.f24354g));
        Boolean boolC = this.f24353f.c();
        r4Var.h(boolC != null ? boolC.booleanValue() : tl.o(this.f24354g));
        getOnBackPressedDispatcher().f(this, new b(this.f24353f.b(), r0Var, cVar, new Function0() { // from class: androidx.compose.material3.jk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return kk.p(this.f23885a);
            }
        }));
    }
}
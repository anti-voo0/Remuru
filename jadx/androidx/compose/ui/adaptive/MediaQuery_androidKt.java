package androidx.compose.ui.adaptive;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.Looper;
import android.view.InputDevice;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.ui.adaptive.MediaQuery_androidKt;
import androidx.compose.ui.o0;
import androidx.compose.ui.platform.s5;
import androidx.core.content.e;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.window.layout.c;
import androidx.window.layout.o;
import androidx.window.layout.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.r0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: MediaQuery.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u001a\u001a\u00020\u0010*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001e\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010!\u001a\u00020\u0010*\u00020 H\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010#\u001a\u00020\u0010*\u00020 H\u0002¢\u0006\u0004\b#\u0010\"\u001a\u0013\u0010$\u001a\u00020\u0010*\u00020 H\u0002¢\u0006\u0004\b$\u0010\"\u001a\u0013\u0010%\u001a\u00020\u0010*\u00020 H\u0002¢\u0006\u0004\b%\u0010\"\u001a\u001b\u0010&\u001a\u00020\u0010*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010'\"\u001a\u0010+\u001a\u00020\u0010*\u0004\u0018\u00010(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Landroid/content/Context;", "context", "Landroid/view/View;", "view", "Landroidx/compose/ui/platform/s5;", "windowInfo", "Landroidx/compose/ui/o0;", "t", "(Landroid/content/Context;Landroid/view/View;Landroidx/compose/ui/platform/s5;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/o0;", "Landroidx/window/layout/v;", "layoutInfo", "Landroidx/compose/ui/o0$c;", "v", "(Landroidx/window/layout/v;)Ljava/lang/String;", "Landroid/hardware/input/InputManager;", "inputManager", "", "j", "(Landroid/hardware/input/InputManager;)Z", "Landroidx/compose/ui/o0$b;", "u", "(Landroid/hardware/input/InputManager;)Ljava/lang/String;", "Landroid/view/InputDevice;", "", "source", "axis", "l", "(Landroid/view/InputDevice;II)Z", "Landroid/content/Intent;", "intent", "p", "(Landroid/content/Intent;)Z", "Landroid/content/pm/PackageManager;", "o", "(Landroid/content/pm/PackageManager;)Z", "r", "n", "s", "k", "(II)Z", "Landroidx/core/view/o3;", "q", "(Landroidx/core/view/o3;)Z", "isImeVisible", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaQuery.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,297:1\n1047#2,6:298\n1047#2,6:304\n1047#2,6:310\n1047#2,6:316\n1047#2,6:322\n1047#2,6:328\n1047#2,6:334\n808#3,11:340\n295#3,2:351\n12667#4,2:353\n*S KotlinDebug\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt\n*L\n123#1:298,6\n124#1:304,6\n125#1:310,6\n131#1:316,6\n138#1:322,6\n161#1:328,6\n173#1:334,6\n200#1:340,11\n200#1:351,2\n215#1:353,2\n*E\n"})
public final class MediaQuery_androidKt {

    /* JADX INFO: compiled from: MediaQuery.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.adaptive.MediaQuery_androidKt$obtainUiMediaScope$1$1", f = "MediaQuery.android.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f31669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f31670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.adaptive.b f31671c;

        /* JADX INFO: renamed from: androidx.compose.ui.adaptive.MediaQuery_androidKt$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaQuery.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/window/layout/v;", "layout", "", "<anonymous>", "(Landroidx/window/layout/v;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.ui.adaptive.MediaQuery_androidKt$obtainUiMediaScope$1$1$1", f = "MediaQuery.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0223a extends SuspendLambda implements Function2<v, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f31672a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f31673b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.adaptive.b f31674c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0223a(androidx.compose.ui.adaptive.b bVar, Continuation<? super C0223a> continuation) {
                super(2, continuation);
                this.f31674c = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0223a c0223a = new C0223a(this.f31674c, continuation);
                c0223a.f31673b = obj;
                return c0223a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f31672a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                this.f31674c.t(MediaQuery_androidKt.v((v) this.f31673b));
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(v vVar, Continuation<? super Unit> continuation) {
                return ((C0223a) create(vVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, androidx.compose.ui.adaptive.b bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31670b = context;
            this.f31671c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f31670b, this.f31671c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f31669a;
            if (i10 == 0) {
                ResultKt.n(obj);
                i<v> iVarG = o.f64814a.e(this.f31670b).g(this.f31670b);
                C0223a c0223a = new C0223a(this.f31671c, null);
                this.f31669a = 1;
                if (k.A(iVarG, c0223a, this) == coroutineSingletons) {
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
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: MediaQuery.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "d", "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nMediaQuery.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,297:1\n68#2,5:298\n*S KotlinDebug\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$2$1\n*L\n157#1:298,5\n*E\n"})
    static final class b extends Lambda implements Function1<s1, r1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InputManager f31675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.adaptive.b f31676c;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$2$1\n*L\n1#1,629:1\n157#2:630\n*E\n"})
        public static final class a implements r1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InputManager f31677a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C0224b f31678b;

            public a(InputManager inputManager, C0224b c0224b) {
                this.f31677a = inputManager;
                this.f31678b = c0224b;
            }

            @Override // androidx.compose.runtime.r1
            public void dispose() {
                this.f31677a.unregisterInputDeviceListener(this.f31678b);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.adaptive.MediaQuery_androidKt$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaQuery.android.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/ui/adaptive/MediaQuery_androidKt$b$b", "Landroid/hardware/input/InputManager$InputDeviceListener;", "", "id", "", "onInputDeviceAdded", "(I)V", "onInputDeviceRemoved", "onInputDeviceChanged", "a", "()V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0224b implements InputManager.InputDeviceListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.adaptive.b f31679a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InputManager f31680b;

            C0224b(androidx.compose.ui.adaptive.b bVar, InputManager inputManager) {
                this.f31679a = bVar;
                this.f31680b = inputManager;
            }

            public final void a() {
                this.f31679a.r(MediaQuery_androidKt.u(this.f31680b));
                this.f31679a.p(MediaQuery_androidKt.j(this.f31680b));
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceAdded(int i10) {
                a();
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceChanged(int i10) {
                a();
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceRemoved(int i10) {
                a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InputManager inputManager, androidx.compose.ui.adaptive.b bVar) {
            super(1);
            this.f31675b = inputManager;
            this.f31676c = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r1 invoke(s1 s1Var) {
            androidx.compose.ui.adaptive.b bVar = this.f31676c;
            InputManager inputManager = this.f31675b;
            C0224b c0224b = new C0224b(bVar, inputManager);
            inputManager.registerInputDeviceListener(c0224b, new Handler(Looper.getMainLooper()));
            c0224b.a();
            return new a(this.f31675b, c0224b);
        }
    }

    /* JADX INFO: compiled from: MediaQuery.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "e", "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nMediaQuery.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$3$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,297:1\n68#2,5:298\n*S KotlinDebug\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$3$1\n*L\n169#1:298,5\n*E\n"})
    static final class c extends Lambda implements Function1<s1, r1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f31681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.adaptive.b f31682c;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$3$1\n*L\n1#1,629:1\n169#2:630\n*E\n"})
        public static final class a implements r1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f31683a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f31684b;

            public a(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f31683a = view;
                this.f31684b = onGlobalLayoutListener;
            }

            @Override // androidx.compose.runtime.r1
            public void dispose() {
                this.f31683a.getViewTreeObserver().removeOnGlobalLayoutListener(this.f31684b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(View view, androidx.compose.ui.adaptive.b bVar) {
            super(1);
            this.f31681b = view;
            this.f31682c = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(androidx.compose.ui.adaptive.b bVar, View view) {
            bVar.q(MediaQuery_androidKt.q(y1.t0(view)));
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final r1 invoke(s1 s1Var) {
            final androidx.compose.ui.adaptive.b bVar = this.f31682c;
            final View view = this.f31681b;
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.adaptive.a
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    MediaQuery_androidKt.c.h(bVar, view);
                }
            };
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
            return new a(this.f31681b, onGlobalLayoutListener);
        }
    }

    public static final boolean b(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.hardware.type.automotive");
    }

    public static final boolean c(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.hardware.camera.any");
    }

    public static final boolean f(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.hardware.microphone");
    }

    public static final boolean g(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.software.leanback");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(InputManager inputManager) {
        int[] inputDeviceIds;
        if (inputManager != null && (inputDeviceIds = inputManager.getInputDeviceIds()) != null) {
            for (int i10 : inputDeviceIds) {
                InputDevice inputDevice = inputManager.getInputDevice(i10);
                if (inputDevice != null && inputDevice.getKeyboardType() == 2 && !inputDevice.isVirtual()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static final boolean k(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    private static final boolean l(InputDevice inputDevice, int i10, int i11) {
        return (inputDevice.getSources() & i10) == i10 && inputDevice.getMotionRange(i11, i10) != null;
    }

    static /* synthetic */ boolean m(InputDevice inputDevice, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return l(inputDevice, i10, i11);
    }

    private static final boolean n(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.hardware.type.automotive");
    }

    private static final boolean o(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.hardware.camera.any");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(Intent intent) {
        return (intent == null || intent.getIntExtra("android.intent.extra.DOCK_STATE", 0) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(o3 o3Var) {
        return o3Var != null && o3Var.C(8);
    }

    private static final boolean r(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.hardware.microphone");
    }

    private static final boolean s(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.software.leanback");
    }

    @k0(endOffset = 6894, key = -590796729, startOffset = 4303)
    @l
    @q
    public static final o0 t(@l final Context context, @l View view, @l s5 s5Var, @m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-590796729, i10, -1, "androidx.compose.ui.adaptive.obtainUiMediaScope (MediaQuery.android.kt:121)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = h0.f30440a;
        if (objR0 == aVar.a()) {
            Object systemService = context.getSystemService("input");
            Intrinsics.n(systemService, "null cannot be cast to non-null type android.hardware.input.InputManager");
            objR0 = (InputManager) systemService;
            h0Var.h0(objR0);
        }
        InputManager inputManager = (InputManager) objR0;
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            objR02 = Boolean.valueOf(q(y1.t0(view)));
            h0Var.h0(objR02);
        }
        boolean zBooleanValue = ((Boolean) objR02).booleanValue();
        Object objR03 = h0Var.r0();
        if (objR03 == aVar.a()) {
            objR03 = new androidx.compose.ui.adaptive.b(context, inputManager, s5Var, zBooleanValue);
            h0Var.h0(objR03);
        }
        final androidx.compose.ui.adaptive.b bVar = (androidx.compose.ui.adaptive.b) objR03;
        bVar.s(s5Var);
        boolean zT0 = h0Var.t0(context);
        Object objR04 = h0Var.r0();
        if (zT0 || objR04 == aVar.a()) {
            objR04 = new a(context, bVar, null);
            h0Var.h0(objR04);
        }
        int i11 = i10 & 14;
        androidx.compose.runtime.y1.i(context, (Function2) objR04, h0Var, i11);
        boolean zT02 = h0Var.t0(inputManager);
        Object objR05 = h0Var.r0();
        if (zT02 || objR05 == aVar.a()) {
            objR05 = new b(inputManager, bVar);
            h0Var.h0(objR05);
        }
        androidx.compose.runtime.y1.d(context, (Function1) objR05, h0Var, i11);
        boolean zT03 = h0Var.t0(view);
        Object objR06 = h0Var.r0();
        if (zT03 || objR06 == aVar.a()) {
            objR06 = new c(view, bVar);
            h0Var.h0(objR06);
        }
        androidx.compose.runtime.y1.d(view, (Function1) objR06, h0Var, (i10 >> 3) & 14);
        boolean zT04 = h0Var.t0(context);
        Object objR07 = h0Var.r0();
        if (zT04 || objR07 == aVar.a()) {
            objR07 = new Function1<s1, r1>() { // from class: androidx.compose.ui.adaptive.MediaQuery_androidKt$obtainUiMediaScope$4$1

                /* JADX INFO: compiled from: Effects.kt */
                @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$4$1\n*L\n1#1,629:1\n190#2:630\n*E\n"})
                public static final class a implements r1 {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ Context f31687a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ MediaQuery_androidKt$obtainUiMediaScope$4$1$receiver$1 f31688b;

                    public a(Context context, MediaQuery_androidKt$obtainUiMediaScope$4$1$receiver$1 mediaQuery_androidKt$obtainUiMediaScope$4$1$receiver$1) {
                        this.f31687a = context;
                        this.f31688b = mediaQuery_androidKt$obtainUiMediaScope$4$1$receiver$1;
                    }

                    @Override // androidx.compose.runtime.r1
                    public void dispose() {
                        this.f31687a.unregisterReceiver(this.f31688b);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [android.content.BroadcastReceiver, androidx.compose.ui.adaptive.MediaQuery_androidKt$obtainUiMediaScope$4$1$receiver$1] */
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public final r1 invoke(s1 s1Var) {
                    IntentFilter intentFilter = new IntentFilter("android.intent.action.DOCK_EVENT");
                    final b bVar2 = bVar;
                    ?? r02 = new BroadcastReceiver() { // from class: androidx.compose.ui.adaptive.MediaQuery_androidKt$obtainUiMediaScope$4$1$receiver$1
                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context2, Intent intent) {
                            bVar2.o(MediaQuery_androidKt.p(intent));
                        }
                    };
                    bVar.o(MediaQuery_androidKt.p(e.registerReceiver(context, r02, intentFilter, 2)));
                    return new a(context, r02);
                }
            };
            h0Var.h0(objR07);
        }
        androidx.compose.runtime.y1.d(context, (Function1) objR07, h0Var, i11);
        if (j0.G()) {
            j0.P();
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String u(InputManager inputManager) {
        if (inputManager == null) {
            o0.b.f34924b.getClass();
            return o0.b.f34928f;
        }
        o0.b.f34924b.getClass();
        String str = o0.b.f34928f;
        for (int i10 : inputManager.getInputDeviceIds()) {
            InputDevice inputDevice = inputManager.getInputDevice(i10);
            if (inputDevice != null) {
                if (m(inputDevice, 8194, 0, 2, null) || m(inputDevice, androidx.core.view.h0.f43956n, 0, 2, null) || m(inputDevice, androidx.core.view.h0.f43958p, 0, 2, null)) {
                    o0.b.f34924b.getClass();
                    return o0.b.f34925c;
                }
                if (m(inputDevice, androidx.core.view.h0.f43954l, 0, 2, null)) {
                    o0.b.f34924b.getClass();
                    str = o0.b.f34926d;
                } else {
                    o0.b.a aVar = o0.b.f34924b;
                    aVar.getClass();
                    if (Intrinsics.g(str, o0.b.f34928f) && (m(inputDevice, androidx.core.view.h0.f43961s, 0, 2, null) || m(inputDevice, 1025, 0, 2, null))) {
                        aVar.getClass();
                        str = o0.b.f34927e;
                    }
                }
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String v(v vVar) {
        Object obj;
        List<androidx.window.layout.a> listA = vVar.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listA) {
            if (obj2 instanceof androidx.window.layout.c) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            i10++;
            if (Intrinsics.g(((androidx.window.layout.c) obj).getState(), c.C0638c.f64791d)) {
                break;
            }
        }
        androidx.window.layout.c cVar = (androidx.window.layout.c) obj;
        if (cVar == null) {
            o0.c.f34930b.getClass();
            return o0.c.f34931c;
        }
        if (Intrinsics.g(cVar.a(), c.b.f64787d)) {
            o0.c.f34930b.getClass();
            return o0.c.f34932d;
        }
        o0.c.f34930b.getClass();
        return o0.c.f34933e;
    }
}
package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.text.y7;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldPressGestureFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "", "enabled", "Lkotlin/Function1;", "Lo0/g;", "", "onTap", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldPressGestureFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,86:1\n68#2,5:87\n615#3:92\n612#3,6:93\n1047#4,3:99\n1050#4,3:103\n1047#4,6:106\n1047#4,6:112\n1047#4,6:118\n613#5:102\n*S KotlinDebug\n*F\n+ 1 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt\n*L\n45#1:87,5\n41#1:92\n41#1:93,6\n41#1:99,3\n41#1:103,3\n42#1:106,6\n44#1:112,6\n53#1:118,6\n41#1:102\n*E\n"})
public final class y7 {

    /* JADX INFO: compiled from: TextFieldPressGestureFilter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f16046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<l.b> f16047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f16048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function1<o0.g, Unit>> f16049d;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.y7$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldPressGestureFilter.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/v3;", "Lo0/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v3;Lo0/g;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", f = "TextFieldPressGestureFilter.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0132a extends SuspendLambda implements Function3<androidx.compose.foundation.gestures.v3, o0.g, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f16050a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f16051b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ long f16052c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f16053d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.e5<l.b> f16054e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f16055f;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.y7$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TextFieldPressGestureFilter.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", f = "TextFieldPressGestureFilter.kt", i = {1}, l = {60, 64}, m = "invokeSuspend", n = {"interaction"}, s = {"L$0"}, v = 1)
            static final class C0133a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f16056a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f16057b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.e5<l.b> f16058c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ long f16059d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.interaction.j f16060e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0133a(androidx.compose.runtime.e5<l.b> e5Var, long j10, androidx.compose.foundation.interaction.j jVar, Continuation<? super C0133a> continuation) {
                    super(2, continuation);
                    this.f16058c = e5Var;
                    this.f16059d = j10;
                    this.f16060e = jVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0133a(this.f16058c, this.f16059d, this.f16060e, continuation);
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    androidx.compose.runtime.e5<l.b> e5Var;
                    androidx.compose.runtime.e5<l.b> e5Var2;
                    l.b bVar;
                    androidx.compose.foundation.interaction.j jVar;
                    l.b bVar2;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f16057b;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        l.b value = this.f16058c.getValue();
                        if (value == null) {
                            bVar = new l.b(this.f16059d, null);
                            jVar = this.f16060e;
                            if (jVar != null) {
                            }
                            this.f16058c.setValue(bVar);
                            return Unit.f107790a;
                        }
                        androidx.compose.foundation.interaction.j jVar2 = this.f16060e;
                        e5Var = this.f16058c;
                        l.a aVar = new l.a(value);
                        if (jVar2 != null) {
                            this.f16056a = e5Var;
                            this.f16057b = 1;
                            if (jVar2.b(aVar, this) != coroutineSingletons) {
                                e5Var2 = e5Var;
                            }
                        }
                        e5Var.setValue(null);
                        bVar = new l.b(this.f16059d, null);
                        jVar = this.f16060e;
                        if (jVar != null) {
                            this.f16056a = bVar;
                            this.f16057b = 2;
                            if (jVar.b(bVar, this) != coroutineSingletons) {
                                bVar2 = bVar;
                                bVar = bVar2;
                            }
                        }
                        this.f16058c.setValue(bVar);
                        return Unit.f107790a;
                        return coroutineSingletons;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar2 = (l.b) this.f16056a;
                        ResultKt.n(obj);
                        bVar = bVar2;
                        this.f16058c.setValue(bVar);
                        return Unit.f107790a;
                    }
                    e5Var2 = (androidx.compose.runtime.e5) this.f16056a;
                    ResultKt.n(obj);
                    e5Var = e5Var2;
                    e5Var.setValue(null);
                    bVar = new l.b(this.f16059d, null);
                    jVar = this.f16060e;
                    if (jVar != null) {
                    }
                    this.f16058c.setValue(bVar);
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0133a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text.y7$a$a$b */
            /* JADX INFO: compiled from: TextFieldPressGestureFilter.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", f = "TextFieldPressGestureFilter.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f16061a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f16062b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.e5<l.b> f16063c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ boolean f16064d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.interaction.j f16065e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(androidx.compose.runtime.e5<l.b> e5Var, boolean z10, androidx.compose.foundation.interaction.j jVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f16063c = e5Var;
                    this.f16064d = z10;
                    this.f16065e = jVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f16063c, this.f16064d, this.f16065e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    androidx.compose.runtime.e5<l.b> e5Var;
                    androidx.compose.runtime.e5<l.b> e5Var2;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f16062b;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        l.b value = this.f16063c.getValue();
                        if (value != null) {
                            boolean z10 = this.f16064d;
                            androidx.compose.foundation.interaction.j jVar = this.f16065e;
                            e5Var = this.f16063c;
                            androidx.compose.foundation.interaction.g cVar = z10 ? new l.c(value) : new l.a(value);
                            if (jVar != null) {
                                this.f16061a = e5Var;
                                this.f16062b = 1;
                                if (jVar.b(cVar, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                e5Var2 = e5Var;
                            }
                            e5Var.setValue(null);
                        }
                        return Unit.f107790a;
                    }
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e5Var2 = (androidx.compose.runtime.e5) this.f16061a;
                    ResultKt.n(obj);
                    e5Var = e5Var2;
                    e5Var.setValue(null);
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0132a(kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.e5<l.b> e5Var, androidx.compose.foundation.interaction.j jVar, Continuation<? super C0132a> continuation) {
                super(3, continuation);
                this.f16053d = r0Var;
                this.f16054e = e5Var;
                this.f16055f = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f16050a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.foundation.gestures.v3 v3Var = (androidx.compose.foundation.gestures.v3) this.f16051b;
                    kotlinx.coroutines.k.f(this.f16053d, null, null, new C0133a(this.f16054e, this.f16052c, this.f16055f, null), 3, null);
                    this.f16050a = 1;
                    obj = v3Var.l8(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                kotlinx.coroutines.k.f(this.f16053d, null, null, new b(this.f16054e, ((Boolean) obj).booleanValue(), this.f16055f, null), 3, null);
                return Unit.f107790a;
            }

            public final Object j(androidx.compose.foundation.gestures.v3 v3Var, long j10, Continuation<? super Unit> continuation) {
                C0132a c0132a = new C0132a(this.f16053d, this.f16054e, this.f16055f, continuation);
                c0132a.f16051b = v3Var;
                c0132a.f16052c = j10;
                return c0132a.invokeSuspend(Unit.f107790a);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object r(androidx.compose.foundation.gestures.v3 v3Var, o0.g gVar, Continuation<? super Unit> continuation) {
                return j(v3Var, gVar.B(), continuation);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.e5<l.b> e5Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.d9<? extends Function1<? super o0.g, Unit>> d9Var) {
            this.f16046a = r0Var;
            this.f16047b = e5Var;
            this.f16048c = jVar;
            this.f16049d = d9Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(androidx.compose.runtime.d9 d9Var, o0.g gVar) {
            ((Function1) d9Var.getValue()).invoke(gVar);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            C0132a c0132a = new C0132a(this.f16046a, this.f16047b, this.f16048c, null);
            final androidx.compose.runtime.d9<Function1<o0.g, Unit>> d9Var = this.f16049d;
            Object objL = androidx.compose.foundation.gestures.j5.l(n0Var, c0132a, new Function1() { // from class: androidx.compose.foundation.text.x7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y7.a.b(d9Var, (o0.g) obj);
                }
            }, continuation);
            return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt\n*L\n1#1,629:1\n46#2,6:630\n*E\n"})
    public static final class b implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5 f16066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f16067b;

        public b(androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.interaction.j jVar) {
            this.f16066a = e5Var;
            this.f16067b = jVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            l.b bVar = (l.b) this.f16066a.getValue();
            if (bVar != null) {
                l.a aVar = new l.a(bVar);
                androidx.compose.foundation.interaction.j jVar = this.f16067b;
                if (jVar != null) {
                    jVar.a(aVar);
                }
                this.f16066a.setValue(null);
            }
        }
    }

    public static androidx.compose.runtime.r1 a(androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.s1 s1Var) {
        return new b(e5Var, jVar);
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.m final androidx.compose.foundation.interaction.j jVar, boolean z10, @qd.l final Function1<? super o0.g, Unit> function1) {
        return z10 ? androidx.compose.ui.n.k(g0Var, null, new Function3() { // from class: androidx.compose.foundation.text.v7
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return y7.e(function1, jVar, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null) : g0Var;
    }

    public static /* synthetic */ androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.interaction.j jVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return c(g0Var, jVar, z10, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3823, key = -102778667, startOffset = 1602)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 e(Function1 function1, final androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-102778667);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-102778667, i10, -1, "androidx.compose.foundation.text.tapPressTextFieldModifier.<anonymous> (TextFieldPressGestureFilter.kt:40)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
            h0Var.h0(objR0);
        }
        kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            objR02 = androidx.compose.runtime.y8.g(null, null, 2, null);
            h0Var.h0(objR02);
        }
        final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
        androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w(function1, h0Var, 0);
        boolean zM = h0Var.M(jVar);
        Object objR03 = h0Var.r0();
        if (zM || objR03 == aVar.a()) {
            objR03 = new Function1() { // from class: androidx.compose.foundation.text.w7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new y7.b(e5Var, jVar);
                }
            };
            h0Var.h0(objR03);
        }
        androidx.compose.runtime.y1.d(jVar, (Function1) objR03, h0Var, 0);
        g0.a aVar2 = androidx.compose.ui.g0.O;
        boolean zT0 = h0Var.t0(r0Var) | h0Var.M(jVar) | h0Var.M(d9VarW);
        Object objR04 = h0Var.r0();
        if (zT0 || objR04 == aVar.a()) {
            objR04 = new a(r0Var, e5Var, jVar, d9VarW);
            h0Var.h0(objR04);
        }
        androidx.compose.ui.g0 g0VarE = androidx.compose.ui.input.pointer.a1.e(aVar2, jVar, (PointerInputEventHandler) objR04);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarE;
    }

    private static final androidx.compose.runtime.r1 f(androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.s1 s1Var) {
        return new b(e5Var, jVar);
    }
}
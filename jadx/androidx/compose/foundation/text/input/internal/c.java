package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.internal.d4;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJM\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J!\u0010\u0019\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJK\u0010(\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0003R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u001e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00106\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Landroidx/compose/foundation/text/input/internal/c;", "Landroidx/compose/foundation/text/input/internal/d4;", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/internal/i4;", "", "initializeRequest", "r", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/text/input/y0;", "value", "Landroidx/compose/ui/text/input/u;", "imeOptions", "", "Landroidx/compose/ui/text/input/j;", "onEditCommand", "Landroidx/compose/ui/text/input/t;", "onImeActionPerformed", "h", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "d", "a", "oldValue", "newValue", "b", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/y0;)V", "Lo0/j;", "rect", "c", "(Lo0/j;)V", "textFieldValue", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Landroidx/compose/ui/graphics/v3;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "g", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lkotlin/jvm/functions/Function1;Lo0/j;Lo0/j;)V", "k", "Lkotlinx/coroutines/m2;", "Lkotlinx/coroutines/m2;", "job", "Landroidx/compose/foundation/text/input/internal/i4;", "currentRequest", "Lkotlinx/coroutines/flow/h0;", "e", "Lkotlinx/coroutines/flow/h0;", "backingStylusHandwritingTrigger", "q", "()Lkotlinx/coroutines/flow/h0;", "stylusHandwritingTrigger", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLegacyPlatformTextInputServiceAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyPlatformTextInputServiceAdapter.android.kt\nandroidx/compose/foundation/text/input/internal/AndroidLegacyPlatformTextInputServiceAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,434:1\n1#2:435\n*E\n"})
public final class c extends d4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f13760f = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f13761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private i4 f13762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.flow.h0<Unit> f13763e;

    /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/h3;", "", "<anonymous>", "(Landroidx/compose/ui/platform/h3;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<androidx.compose.ui.platform.h3, Continuation<?>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f13765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<i4, Unit> f13766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f13767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d4.a f13768e;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {org.objectweb.asm.w.J2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0108a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<?>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13769a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f13770b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.h3 f13771c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function1<i4, Unit> f13772d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f13773e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ d4.a f13774f;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {140, org.objectweb.asm.w.B2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0109a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f13775a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ c f13776b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ t3 f13777c;

                /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.c$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C0110a<T> implements kotlinx.coroutines.flow.j {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ t3 f13778a;

                    C0110a(t3 t3Var) {
                        this.f13778a = t3Var;
                    }

                    @Override // kotlinx.coroutines.flow.j
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        this.f13778a.g();
                        return Unit.f107790a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0109a(c cVar, t3 t3Var, Continuation<? super C0109a> continuation) {
                    super(2, continuation);
                    this.f13776b = cVar;
                    this.f13777c = t3Var;
                }

                public static Unit j(long j10) {
                    return Unit.f107790a;
                }

                private static final Unit n(long j10) {
                    return Unit.f107790a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0109a(this.f13776b, this.f13777c, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
                
                    if (r5.collect(r1, r4) == r0) goto L17;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f13775a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.foundation.text.input.internal.b bVar = new androidx.compose.foundation.text.input.internal.b();
                        this.f13775a = 1;
                        if (androidx.compose.runtime.b4.d(bVar, this) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        throw new KotlinNothingValueException();
                    }
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.h0 h0VarQ = this.f13776b.q();
                    if (h0VarQ == null) {
                        return Unit.f107790a;
                    }
                    C0110a c0110a = new C0110a(this.f13777c);
                    this.f13775a = 2;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0109a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.c$a$a$b */
            /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<androidx.compose.ui.graphics.v3, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ d4.a f13779a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(d4.a aVar) {
                    super(1, Intrinsics.Kotlin.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                    this.f13779a = aVar;
                }

                public final void i(float[] fArr) {
                    c.t(this.f13779a, fArr);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.v3 v3Var) {
                    i(v3Var.A());
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0108a(androidx.compose.ui.platform.h3 h3Var, Function1<? super i4, Unit> function1, c cVar, d4.a aVar, Continuation<? super C0108a> continuation) {
                super(2, continuation);
                this.f13771c = h3Var;
                this.f13772d = function1;
                this.f13773e = cVar;
                this.f13774f = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0108a c0108a = new C0108a(this.f13771c, this.f13772d, this.f13773e, this.f13774f, continuation);
                c0108a.f13770b = obj;
                return c0108a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13769a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f13770b;
                        t3 t3VarInvoke = e4.c().invoke(this.f13771c.getView());
                        i4 i4Var = new i4(this.f13771c.getView(), new b(this.f13774f), t3VarInvoke);
                        if (androidx.compose.foundation.text.handwriting.m.a()) {
                            kotlinx.coroutines.k.f(r0Var, null, null, new C0109a(this.f13773e, t3VarInvoke, null), 3, null);
                        }
                        Function1<i4, Unit> function1 = this.f13772d;
                        if (function1 != null) {
                            function1.invoke(i4Var);
                        }
                        this.f13773e.f13762d = i4Var;
                        androidx.compose.ui.platform.h3 h3Var = this.f13771c;
                        this.f13769a = 1;
                        if (h3Var.a(i4Var, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    throw new KotlinNothingValueException();
                } catch (Throwable th) {
                    this.f13773e.f13762d = null;
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<?> continuation) {
                return ((C0108a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super i4, Unit> function1, c cVar, d4.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13766c = function1;
            this.f13767d = cVar;
            this.f13768e = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f13766c, this.f13767d, this.f13768e, continuation);
            aVar.f13765b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13764a;
            if (i10 == 0) {
                ResultKt.n(obj);
                C0108a c0108a = new C0108a((androidx.compose.ui.platform.h3) this.f13765b, this.f13766c, this.f13767d, this.f13768e, null);
                this.f13764a = 1;
                if (kotlinx.coroutines.s0.g(c0108a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.platform.h3 h3Var, Continuation<?> continuation) {
            return ((a) create(h3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.coroutines.flow.h0<Unit> q() {
        kotlinx.coroutines.flow.h0<Unit> h0Var = this.f13763e;
        if (h0Var != null) {
            return h0Var;
        }
        if (!androidx.compose.foundation.text.handwriting.m.a()) {
            return null;
        }
        kotlinx.coroutines.flow.h0<Unit> h0VarB = kotlinx.coroutines.flow.o0.b(1, 0, kotlinx.coroutines.channels.j.DROP_LATEST, 2, null);
        this.f13763e = h0VarB;
        return h0VarB;
    }

    private final void r(Function1<? super i4, Unit> function1) {
        d4.a aVarI = i();
        if (aVarI == null) {
            return;
        }
        this.f13761c = aVarI.q9(new a(function1, this, aVarI, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.ui.text.input.y0 y0Var, c cVar, androidx.compose.ui.text.input.u uVar, Function1 function1, Function1 function12, i4 i4Var) {
        i4Var.u(y0Var, cVar.i(), uVar, function1, function12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(d4.a aVar, float[] fArr) {
        androidx.compose.ui.layout.j0 j0VarO = aVar.O();
        if (j0VarO != null) {
            if (!j0VarO.z()) {
                j0VarO = null;
            }
            if (j0VarO == null) {
                return;
            }
            j0VarO.Q0(fArr);
        }
    }

    @Override // androidx.compose.ui.text.input.q0
    public void a() {
        kotlinx.coroutines.m2 m2Var = this.f13761c;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f13761c = null;
        kotlinx.coroutines.flow.h0<Unit> h0VarQ = q();
        if (h0VarQ != null) {
            h0VarQ.d();
        }
    }

    @Override // androidx.compose.ui.text.input.q0
    public void b(@qd.m androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.y0 y0Var2) {
        i4 i4Var = this.f13762d;
        if (i4Var != null) {
            i4Var.v(y0Var, y0Var2);
        }
    }

    @Override // androidx.compose.ui.text.input.q0
    public void c(@qd.l o0.j jVar) {
        i4 i4Var = this.f13762d;
        if (i4Var != null) {
            i4Var.p(jVar);
        }
    }

    @Override // androidx.compose.ui.text.input.q0
    public void d() {
        r(null);
    }

    @Override // androidx.compose.ui.text.input.q0
    public void g(@qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l androidx.compose.ui.text.m4 m4Var, @qd.l Function1<? super androidx.compose.ui.graphics.v3, Unit> function1, @qd.l o0.j jVar, @qd.l o0.j jVar2) {
        i4 i4Var = this.f13762d;
        if (i4Var != null) {
            i4Var.w(y0Var, m0Var, m4Var, jVar, jVar2);
        }
    }

    @Override // androidx.compose.ui.text.input.q0
    public void h(@qd.l final androidx.compose.ui.text.input.y0 y0Var, @qd.l final androidx.compose.ui.text.input.u uVar, @qd.l final Function1<? super List<? extends androidx.compose.ui.text.input.j>, Unit> function1, @qd.l final Function1<? super androidx.compose.ui.text.input.t, Unit> function12) {
        r(new Function1() { // from class: androidx.compose.foundation.text.input.internal.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c.s(y0Var, this, uVar, function1, function12, (i4) obj);
            }
        });
    }

    @Override // androidx.compose.foundation.text.input.internal.d4
    public void k() {
        kotlinx.coroutines.flow.h0<Unit> h0VarQ = q();
        if (h0VarQ != null) {
            h0VarQ.e(Unit.f107790a);
        }
    }
}
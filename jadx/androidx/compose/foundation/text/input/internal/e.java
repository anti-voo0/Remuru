package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.os.CancellationSignal;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.text.input.internal.e;
import androidx.compose.foundation.text.input.q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0090\u0001\u0010\u0016\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0\tH\u0080@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0092\u0001\u0010\u001a\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\u0006\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0\tH\u0081@¢\u0006\u0004\b\u001a\u0010\u001b\u001a(\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\rH\u0082\b¢\u0006\u0004\b\u001f\u0010 \"\u001a\u0010%\u001a\u00020\u00138\u0000X\u0081T¢\u0006\f\n\u0004\b!\u0010\"\u0012\u0004\b#\u0010$\"\u0014\u0010'\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010&\"\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001c0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010)¨\u0006+"}, d2 = {"Landroidx/compose/ui/platform/h3;", "Landroidx/compose/foundation/text/input/internal/n7;", "state", "Landroidx/compose/foundation/text/input/internal/d7;", "layoutState", "Landroidx/compose/ui/text/input/u;", "imeOptions", "Landroidx/compose/foundation/content/internal/c;", "receiveContentConfiguration", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/t;", "", "onImeAction", "Lkotlin/Function0;", "updateSelectionState", "Lkotlinx/coroutines/flow/h0;", "stylusHandwritingTrigger", "Landroidx/compose/ui/platform/l5;", "viewConfiguration", "", "updateTouchMode", "", "f", "(Landroidx/compose/ui/platform/h3;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/ui/text/input/u;Landroidx/compose/foundation/content/internal/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/flow/h0;Landroidx/compose/ui/platform/l5;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/text/input/internal/u;", "composeImm", "e", "(Landroidx/compose/ui/platform/h3;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/ui/text/input/u;Landroidx/compose/foundation/content/internal/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/text/input/internal/u;Lkotlinx/coroutines/flow/h0;Landroidx/compose/ui/platform/l5;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "tag", "content", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "a", "Z", "b", "()V", "TIA_DEBUG", "Ljava/lang/String;", "TIA_TAG", "", "[Ljava/lang/String;", "ALL_MIME_TYPES", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f13863a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f13864b = "AndroidTextInputSession";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String[] f13865c = {"*/*", "image/*", "video/*"};

    /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt", f = "AndroidTextInputSession.android.kt", i = {}, l = {60}, m = "platformSpecificTextInputSession", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f13866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13867b;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f13866a = obj;
            this.f13867b |= Integer.MIN_VALUE;
            return e.f(null, null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt", f = "AndroidTextInputSession.android.kt", i = {}, l = {org.objectweb.asm.w.f117764z1}, m = "platformSpecificTextInputSession", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f13868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13869b;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f13868a = obj;
            this.f13869b |= Integer.MIN_VALUE;
            return e.e(null, null, null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3", f = "AndroidTextInputSession.android.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nAndroidTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextInputSession.android.kt\nandroidx/compose/foundation/text/input/internal/AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3\n+ 2 AndroidTextInputSession.android.kt\nandroidx/compose/foundation/text/input/internal/AndroidTextInputSession_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n209#2,5:215\n1#3:220\n*S KotlinDebug\n*F\n+ 1 AndroidTextInputSession.android.kt\nandroidx/compose/foundation/text/input/internal/AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3\n*L\n128#1:215,5\n*E\n"})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<?>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f13871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.h0<Unit> f13872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n7 f13873d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d7 f13874e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ u f13875f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.h3 f13876g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.u f13877h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.content.internal.c f13878i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.text.input.t, Unit> f13879j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f13880k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.l5 f13881l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f13882m;

        /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1", f = "AndroidTextInputSession.android.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13883a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n7 f13884b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u f13885c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n7 n7Var, u uVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13884b = n7Var;
                this.f13885c = uVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void n(u uVar, androidx.compose.foundation.text.input.m mVar, androidx.compose.foundation.text.input.m mVar2, boolean z10) {
                long jH = mVar.h();
                androidx.compose.ui.text.t4 t4VarD = mVar.d();
                long jH2 = mVar2.h();
                androidx.compose.ui.text.t4 t4VarD2 = mVar2.d();
                if (z10) {
                    uVar.b();
                } else {
                    if (androidx.compose.ui.text.t4.g(jH, jH2) && Intrinsics.g(t4VarD, t4VarD2)) {
                        return;
                    }
                    uVar.a(androidx.compose.ui.text.t4.l(jH2), androidx.compose.ui.text.t4.k(jH2), t4VarD2 != null ? androidx.compose.ui.text.t4.l(t4VarD2.r()) : -1, t4VarD2 != null ? androidx.compose.ui.text.t4.k(t4VarD2.r()) : -1);
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f13884b, this.f13885c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13883a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    n7 n7Var = this.f13884b;
                    final u uVar = this.f13885c;
                    q.a aVar = new q.a() { // from class: androidx.compose.foundation.text.input.internal.g
                        @Override // androidx.compose.foundation.text.input.q.a
                        public final void a(androidx.compose.foundation.text.input.m mVar, androidx.compose.foundation.text.input.m mVar2, boolean z10) {
                            e.c.a.n(uVar, mVar, mVar2, z10);
                        }
                    };
                    this.f13883a = 1;
                    if (n7Var.m(aVar, this) == coroutineSingletons) {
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
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1", f = "AndroidTextInputSession.android.kt", i = {}, l = {org.objectweb.asm.w.f117640a2, org.objectweb.asm.w.f117645b2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13886a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.h0<Unit> f13887b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u f13888c;

            /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ u f13889a;

                a(u uVar) {
                    this.f13889a = uVar;
                }

                @Override // kotlinx.coroutines.flow.j
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                    this.f13889a.g();
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(kotlinx.coroutines.flow.h0<Unit> h0Var, u uVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f13887b = h0Var;
                this.f13888c = uVar;
            }

            public static Unit j(long j10) {
                return Unit.f107790a;
            }

            private static final Unit n(long j10) {
                return Unit.f107790a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f13887b, this.f13888c, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
            
                if (r5.collect(r1, r4) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13886a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    h hVar = new h();
                    this.f13886a = 1;
                    if (androidx.compose.runtime.b4.d(hVar, this) != coroutineSingletons) {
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
                kotlinx.coroutines.flow.h0<Unit> h0Var = this.f13887b;
                a aVar = new a(this.f13888c);
                this.f13886a = 2;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.e$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
        @Metadata(d1 = {"\u0000m\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0096\u0001¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b%\u0010&J)\u0010+\u001a\u00020\u00052\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00050'¢\u0006\u0002\b)H\u0096\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b-\u0010&R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00104\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"androidx/compose/foundation/text/input/internal/e$c$c", "Landroidx/compose/foundation/text/input/internal/b7;", "Landroidx/compose/foundation/text/input/internal/i3;", "Landroid/view/KeyEvent;", "keyEvent", "", "sendKeyEvent", "(Landroid/view/KeyEvent;)V", "Landroidx/compose/ui/text/input/t;", "imeAction", "a", "(I)V", "Lv/h;", "transferableContent", "", "f", "(Lv/h;)Z", "", "cursorUpdateMode", "requestCursorUpdates", "Landroid/view/inputmethod/HandwritingGesture;", "gesture", "g", "(Landroid/view/inputmethod/HandwritingGesture;)I", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "previewHandwritingGesture", "(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z", "isInTouchMode", "d", "(Z)V", "Landroidx/compose/ui/text/t4;", "range", "i", "(J)J", "h", "beginBatchEdit", "()Z", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/k;", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Lkotlin/jvm/functions/Function1;)V", "endBatchEdit", "Landroidx/compose/foundation/text/input/m;", "b", "()Landroidx/compose/foundation/text/input/m;", "text", "e", "()I", "transformedLength", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0113c implements b7, i3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ e1 f13890a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e1 f13891b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ n7 f13892c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ u f13893d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function1<androidx.compose.ui.text.input.t, Unit> f13894e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.content.internal.c f13895f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ c1 f13896g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ d7 f13897h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f13898i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.l5 f13899j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Function1<Boolean, Unit> f13900k;

            /* JADX WARN: Multi-variable type inference failed */
            C0113c(e1 e1Var, n7 n7Var, u uVar, Function1<? super androidx.compose.ui.text.input.t, Unit> function1, androidx.compose.foundation.content.internal.c cVar, c1 c1Var, d7 d7Var, Function0<Unit> function0, androidx.compose.ui.platform.l5 l5Var, Function1<? super Boolean, Unit> function12) {
                this.f13891b = e1Var;
                this.f13892c = n7Var;
                this.f13893d = uVar;
                this.f13894e = function1;
                this.f13895f = cVar;
                this.f13896g = c1Var;
                this.f13897h = d7Var;
                this.f13898i = function0;
                this.f13899j = l5Var;
                this.f13900k = function12;
                this.f13890a = e1Var;
            }

            @Override // androidx.compose.foundation.text.input.internal.b7
            public void a(int i10) {
                Function1<androidx.compose.ui.text.input.t, Unit> function1 = this.f13894e;
                if (function1 != null) {
                    function1.invoke(androidx.compose.ui.text.input.t.j(i10));
                }
            }

            @Override // androidx.compose.foundation.text.input.internal.b7
            public androidx.compose.foundation.text.input.m b() {
                return this.f13892c.w();
            }

            @Override // androidx.compose.foundation.text.input.internal.i3
            public boolean beginBatchEdit() {
                this.f13890a.beginBatchEdit();
                return true;
            }

            @Override // androidx.compose.foundation.text.input.internal.i3
            public void c(Function1<? super androidx.compose.foundation.text.input.k, Unit> function1) {
                this.f13890a.c(function1);
            }

            @Override // androidx.compose.foundation.text.input.internal.b7
            public void d(boolean z10) {
                this.f13900k.invoke(Boolean.valueOf(z10));
            }

            @Override // androidx.compose.foundation.text.input.internal.i3
            public int e() {
                return this.f13891b.e();
            }

            @Override // androidx.compose.foundation.text.input.internal.i3
            public boolean endBatchEdit() {
                return this.f13890a.endBatchEdit();
            }

            @Override // androidx.compose.foundation.text.input.internal.b7
            public boolean f(v.h hVar) {
                androidx.compose.foundation.content.internal.c cVar = this.f13895f;
                if (cVar != null) {
                    return cVar.b(hVar);
                }
                return false;
            }

            @Override // androidx.compose.foundation.text.input.internal.b7
            public int g(HandwritingGesture handwritingGesture) {
                if (Build.VERSION.SDK_INT >= 34) {
                    return g3.f13955a.o(this.f13892c, handwritingGesture, this.f13897h, this.f13898i, this.f13899j);
                }
                return 2;
            }

            @Override // androidx.compose.foundation.text.input.internal.i3
            public long h(long j10) {
                return this.f13890a.h(j10);
            }

            @Override // androidx.compose.foundation.text.input.internal.i3
            public long i(long j10) {
                return this.f13890a.i(j10);
            }

            @Override // androidx.compose.foundation.text.input.internal.b7
            public boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
                if (Build.VERSION.SDK_INT >= 34) {
                    return g3.f13955a.I(this.f13892c, previewableHandwritingGesture, this.f13897h, cancellationSignal);
                }
                return false;
            }

            @Override // androidx.compose.foundation.text.input.internal.b7
            public void requestCursorUpdates(int i10) {
                this.f13896g.d(i10);
            }

            @Override // androidx.compose.foundation.text.input.internal.b7
            public void sendKeyEvent(KeyEvent keyEvent) {
                this.f13893d.sendKeyEvent(keyEvent);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(kotlinx.coroutines.flow.h0<Unit> h0Var, n7 n7Var, d7 d7Var, u uVar, androidx.compose.ui.platform.h3 h3Var, androidx.compose.ui.text.input.u uVar2, androidx.compose.foundation.content.internal.c cVar, Function1<? super androidx.compose.ui.text.input.t, Unit> function1, Function0<Unit> function0, androidx.compose.ui.platform.l5 l5Var, Function1<? super Boolean, Unit> function12, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f13872c = h0Var;
            this.f13873d = n7Var;
            this.f13874e = d7Var;
            this.f13875f = uVar;
            this.f13876g = h3Var;
            this.f13877h = uVar2;
            this.f13878i = cVar;
            this.f13879j = function1;
            this.f13880k = function0;
            this.f13881l = l5Var;
            this.f13882m = function12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputConnection n(n7 n7Var, androidx.compose.ui.text.input.u uVar, androidx.compose.foundation.content.internal.c cVar, u uVar2, Function1 function1, c1 c1Var, d7 d7Var, Function0 function0, androidx.compose.ui.platform.l5 l5Var, Function1 function12, EditorInfo editorInfo) {
            C0113c c0113c = new C0113c(new e1(n7Var), n7Var, uVar2, function1, cVar, c1Var, d7Var, function0, l5Var, function12);
            v1.b(editorInfo, n7Var.w(), n7Var.w().h(), uVar, cVar != null ? e.f13865c : null);
            return new w4(c0113c, editorInfo);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f13872c, this.f13873d, this.f13874e, this.f13875f, this.f13876g, this.f13877h, this.f13878i, this.f13879j, this.f13880k, this.f13881l, this.f13882m, continuation);
            cVar.f13871b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13870a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f13871b;
                kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new a(this.f13873d, this.f13875f, null), 1, null);
                kotlinx.coroutines.flow.h0<Unit> h0Var = this.f13872c;
                if (h0Var != null) {
                    kotlinx.coroutines.k.f(r0Var, null, null, new b(h0Var, this.f13875f, null), 3, null);
                }
                final c1 c1Var = new c1(this.f13873d, this.f13874e, this.f13875f, r0Var);
                androidx.compose.ui.platform.h3 h3Var = this.f13876g;
                final n7 n7Var = this.f13873d;
                final androidx.compose.ui.text.input.u uVar = this.f13877h;
                final androidx.compose.foundation.content.internal.c cVar = this.f13878i;
                final u uVar2 = this.f13875f;
                final Function1<androidx.compose.ui.text.input.t, Unit> function1 = this.f13879j;
                final d7 d7Var = this.f13874e;
                final Function0<Unit> function0 = this.f13880k;
                final androidx.compose.ui.platform.l5 l5Var = this.f13881l;
                final Function1<Boolean, Unit> function12 = this.f13882m;
                androidx.compose.ui.platform.e3 e3Var = new androidx.compose.ui.platform.e3() { // from class: androidx.compose.foundation.text.input.internal.f
                    @Override // androidx.compose.ui.platform.e3
                    public final InputConnection a(EditorInfo editorInfo) {
                        return e.c.n(n7Var, uVar, cVar, uVar2, function1, c1Var, d7Var, function0, l5Var, function12, editorInfo);
                    }
                };
                this.f13870a = 1;
                if (h3Var.a(e3Var, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<?> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @androidx.annotation.m1
    public static /* synthetic */ void b() {
    }

    private static final void c(String str, Function0<String> function0) {
    }

    static /* synthetic */ void d(String str, Function0 function0, int i10, Object obj) {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @qd.m
    @androidx.annotation.m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(@qd.l androidx.compose.ui.platform.h3 h3Var, @qd.l n7 n7Var, @qd.l d7 d7Var, @qd.l androidx.compose.ui.text.input.u uVar, @qd.m androidx.compose.foundation.content.internal.c cVar, @qd.m Function1<? super androidx.compose.ui.text.input.t, Unit> function1, @qd.m Function0<Unit> function0, @qd.l u uVar2, @qd.m kotlinx.coroutines.flow.h0<Unit> h0Var, @qd.m androidx.compose.ui.platform.l5 l5Var, @qd.l Function1<? super Boolean, Unit> function12, @qd.l Continuation<?> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f13869b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f13869b = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f13868a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f13869b;
        if (i11 == 0) {
            ResultKt.n(obj);
            c cVar2 = new c(h0Var, n7Var, d7Var, uVar2, h3Var, uVar, cVar, function1, function0, l5Var, function12, null);
            bVar.f13869b = 1;
            if (kotlinx.coroutines.s0.g(cVar2, bVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
        }
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(@qd.l androidx.compose.ui.platform.h3 h3Var, @qd.l n7 n7Var, @qd.l d7 d7Var, @qd.l androidx.compose.ui.text.input.u uVar, @qd.m androidx.compose.foundation.content.internal.c cVar, @qd.m Function1<? super androidx.compose.ui.text.input.t, Unit> function1, @qd.m Function0<Unit> function0, @qd.m kotlinx.coroutines.flow.h0<Unit> h0Var, @qd.m androidx.compose.ui.platform.l5 l5Var, @qd.l Function1<? super Boolean, Unit> function12, @qd.l Continuation<?> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f13867b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13867b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        a aVar2 = aVar;
        Object obj = aVar2.f13866a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar2.f13867b;
        if (i11 == 0) {
            ResultKt.n(obj);
            u uVarB = c0.b(h3Var.getView());
            aVar2.f13867b = 1;
            if (e(h3Var, n7Var, d7Var, uVar, cVar, function1, function0, uVarB, h0Var, l5Var, function12, aVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
        }
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ Object g(androidx.compose.ui.platform.h3 h3Var, n7 n7Var, d7 d7Var, androidx.compose.ui.text.input.u uVar, androidx.compose.foundation.content.internal.c cVar, Function1 function1, Function0 function0, kotlinx.coroutines.flow.h0 h0Var, androidx.compose.ui.platform.l5 l5Var, Function1 function12, Continuation continuation, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            function0 = null;
        }
        if ((i10 & 64) != 0) {
            h0Var = null;
        }
        if ((i10 & 128) != 0) {
            l5Var = null;
        }
        return f(h3Var, n7Var, d7Var, uVar, cVar, function1, function0, h0Var, l5Var, function12, continuation);
    }
}
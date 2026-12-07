package androidx.compose.foundation.text;

import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CommonContextMenuArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a*\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a2\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\f\u0010\r\u001a*\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u000e2\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a<\u0010\u0017\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u000e\b\u0004\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0080\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0014\u0010\u001a\u001a\u00020\u0019*\u00020\bH\u0080@¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0014\u0010\u001c\u001a\u00020\u0019*\u00020\u0000H\u0080@¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text/selection/s4;", "manager", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "l", "(Landroidx/compose/foundation/text/selection/s4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "selectionState", "", "enabled", "j", "(Landroidx/compose/foundation/text/input/internal/selection/a0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/text/selection/e3;", "k", "(Landroidx/compose/foundation/text/selection/e3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/contextmenu/s;", "Landroidx/compose/foundation/contextmenu/u;", "state", "Landroidx/compose/foundation/text/o6;", "label", "operation", "v", "(Landroidx/compose/foundation/contextmenu/s;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/text/b6;", "w", "(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonContextMenuArea.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,264:1\n1047#2,6:265\n1047#2,3:278\n1050#2,3:282\n1047#2,6:285\n1047#2,6:291\n1047#2,6:297\n1047#2,6:303\n1047#2,6:309\n1047#2,3:322\n1050#2,3:326\n1047#2,6:329\n1047#2,6:335\n1047#2,6:341\n1047#2,6:347\n1047#2,6:353\n1047#2,6:359\n615#3:271\n612#3,6:272\n615#3:315\n612#3,6:316\n613#4:281\n613#4:325\n*S KotlinDebug\n*F\n+ 1 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt\n*L\n51#1:265,6\n52#1:278,3\n52#1:282,3\n53#1:285,6\n57#1:291,6\n60#1:297,6\n81#1:303,6\n95#1:309,6\n96#1:322,3\n96#1:326,3\n97#1:329,6\n102#1:335,6\n117#1:341,6\n120#1:347,6\n136#1:353,6\n139#1:359,6\n52#1:271\n52#1:272,6\n96#1:315\n96#1:316,6\n52#1:281\n96#1:325\n*E\n"})
public final class s2 {

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.CommonContextMenuAreaKt$CommonContextMenuArea$2$1$1", f = "CommonContextMenuArea.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<b6> f15221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.selection.s4 f15222d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.runtime.e5<b6> e5Var, androidx.compose.foundation.text.selection.s4 s4Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15221c = e5Var;
            this.f15222d = s4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15221c, this.f15222d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            androidx.compose.runtime.e5 e5Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15220b;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.runtime.e5<b6> e5Var2 = this.f15221c;
                androidx.compose.foundation.text.selection.s4 s4Var = this.f15222d;
                this.f15219a = e5Var2;
                this.f15220b = 1;
                Object objX = s2.x(s4Var, this);
                if (objX == coroutineSingletons) {
                    return coroutineSingletons;
                }
                e5Var = e5Var2;
                obj = objX;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e5Var = (androidx.compose.runtime.e5) this.f15219a;
                ResultKt.n(obj);
            }
            e5Var.setValue(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.CommonContextMenuAreaKt$CommonContextMenuArea$5$1$1", f = "CommonContextMenuArea.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<b6> f15225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f15226d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.runtime.e5<b6> e5Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f15225c = e5Var;
            this.f15226d = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f15225c, this.f15226d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            androidx.compose.runtime.e5 e5Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15224b;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.runtime.e5<b6> e5Var2 = this.f15225c;
                androidx.compose.foundation.text.input.internal.selection.a0 a0Var = this.f15226d;
                this.f15223a = e5Var2;
                this.f15224b = 1;
                Object objW = s2.w(a0Var, this);
                if (objW == coroutineSingletons) {
                    return coroutineSingletons;
                }
                e5Var = e5Var2;
                obj = objW;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e5Var = (androidx.compose.runtime.e5) this.f15223a;
                ResultKt.n(obj);
            }
            e5Var.setValue(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.CommonContextMenuAreaKt$CommonContextMenuArea$menuBuilder$1$1$1", f = "CommonContextMenuArea.kt", i = {}, l = {105, org.objectweb.asm.w.S1, org.objectweb.asm.w.T1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o6 f15228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f15229c;

        /* JADX INFO: compiled from: CommonContextMenuArea.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f15230a;

            static {
                int[] iArr = new int[o6.values().length];
                try {
                    iArr[o6.Cut.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o6.Copy.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[o6.Paste.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[o6.SelectAll.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[o6.Autofill.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f15230a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(o6 o6Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f15228b = o6Var;
            this.f15229c = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f15228b, this.f15229c, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            if (r6.X0(r5) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
        
            if (r6.I(false, r5) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
        
            if (r6.N(r5) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15227a;
            if (i10 == 0) {
                ResultKt.n(obj);
                int i11 = a.f15230a[this.f15228b.ordinal()];
                if (i11 == 1) {
                    androidx.compose.foundation.text.input.internal.selection.a0 a0Var = this.f15229c;
                    this.f15227a = 1;
                } else if (i11 == 2) {
                    androidx.compose.foundation.text.input.internal.selection.a0 a0Var2 = this.f15229c;
                    this.f15227a = 2;
                } else if (i11 == 3) {
                    androidx.compose.foundation.text.input.internal.selection.a0 a0Var3 = this.f15229c;
                    this.f15227a = 3;
                } else if (i11 == 4) {
                    this.f15229c.a1();
                } else {
                    if (i11 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f15229c.z();
                }
            } else {
                if (i10 != 1 && i10 != 2 && i10 != 3) {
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

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo0/g;", "clickLocation", "", "<anonymous>", "(Lo0/g;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.CommonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1", f = "CommonContextMenuArea.kt", i = {0}, l = {org.objectweb.asm.w.f117739u1, org.objectweb.asm.w.f117744v1}, m = "invokeSuspend", n = {"clickLocation"}, s = {"J$0"}, v = 1)
    static final class d extends SuspendLambda implements Function2<o0.g, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ long f15232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f15233c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f15233c = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f15233c, continuation);
            dVar.f15232b = ((o0.g) obj).B();
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(o0.g gVar, Continuation<? super Unit> continuation) {
            return j(gVar.B(), continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
        
            if (r5.a(r6, r7, r9, r11) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            long j10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15231a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j11 = this.f15232b;
                androidx.compose.foundation.text.input.internal.selection.a0 a0Var = this.f15233c;
                this.f15232b = j11;
                this.f15231a = 1;
                if (a0Var.t1(this) != coroutineSingletons) {
                    j10 = j11;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            j10 = this.f15232b;
            ResultKt.n(obj);
            androidx.compose.foundation.text.selection.b0 b0VarT0 = this.f15233c.t0();
            if (b0VarT0 != null) {
                CharSequence charSequenceI = this.f15233c.D0().w().i();
                long jH = this.f15233c.D0().w().h();
                o0.g gVarD = o0.g.d(j10);
                this.f15231a = 2;
            }
            return Unit.f107790a;
        }

        public final Object j(long j10, Continuation<? super Unit> continuation) {
            return ((d) create(o0.g.d(j10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nCommonContextMenuArea.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt$TextItem$1\n*L\n1#1,264:1\n*E\n"})
    public static final class e implements Function2<androidx.compose.runtime.h0, Integer, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o6 f15234a;

        public e(o6 o6Var) {
            this.f15234a = o6Var;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 7754, key = -35972707, startOffset = 7728)
        @androidx.compose.runtime.q
        public final String d(androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-35972707);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-35972707, i10, -1, "androidx.compose.foundation.text.TextItem.<anonymous> (CommonContextMenuArea.kt:190)");
            }
            String strF = this.f15234a.f(h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return strF;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ String invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nCommonContextMenuArea.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt$TextItem$2\n*L\n1#1,264:1\n*E\n"})
    public static final class f implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f15235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.contextmenu.u f15236b;

        public f(Function0<Unit> function0, androidx.compose.foundation.contextmenu.u uVar) {
            this.f15235a = function0;
            this.f15236b = uVar;
        }

        public final void d() {
            this.f15235a.invoke();
            androidx.compose.foundation.contextmenu.v.a(this.f15236b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.CommonContextMenuAreaKt", f = "CommonContextMenuArea.kt", i = {0}, l = {200}, m = "getContextMenuItemsAvailability", n = {"$this$getContextMenuItemsAvailability"}, s = {"L$0"}, v = 1)
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f15238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15239c;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f15238b = obj;
            this.f15239c |= Integer.MIN_VALUE;
            return s2.w(null, this);
        }
    }

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.CommonContextMenuAreaKt", f = "CommonContextMenuArea.kt", i = {0}, l = {212}, m = "getContextMenuItemsAvailability", n = {"$this$getContextMenuItemsAvailability"}, s = {"L$0"}, v = 1)
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f15241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15242c;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f15241b = obj;
            this.f15242c |= Integer.MIN_VALUE;
            return s2.x(null, this);
        }
    }

    public static Unit a(androidx.compose.foundation.contextmenu.u uVar) {
        androidx.compose.foundation.contextmenu.v.a(uVar);
        return Unit.f107790a;
    }

    public static Unit b(androidx.compose.foundation.contextmenu.u uVar) {
        androidx.compose.foundation.contextmenu.v.a(uVar);
        return Unit.f107790a;
    }

    public static Unit h(androidx.compose.foundation.contextmenu.u uVar) {
        androidx.compose.foundation.contextmenu.v.a(uVar);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5578, key = -1442752422, startOffset = 3153)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void j(@qd.l final androidx.compose.foundation.text.input.internal.selection.a0 a0Var, boolean z10, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final boolean z11;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.ui.g0 g0VarA;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1442752422);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(a0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1442752422, i11, -1, "androidx.compose.foundation.text.CommonContextMenuArea (CommonContextMenuArea.kt:75)");
            }
            if (androidx.compose.foundation.k2.f9690b) {
                h0VarA0.N(-1299459355);
                if (z10) {
                    h0VarA0.N(-1299415211);
                    g0.a aVar = androidx.compose.ui.g0.O;
                    boolean zT0 = h0VarA0.t0(a0Var);
                    Object objR0 = h0VarA0.r0();
                    if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new d(a0Var, null);
                        h0VarA0.h0(objR0);
                    }
                    g0VarA = androidx.compose.foundation.text.contextmenu.modifier.k.a(aVar, (Function2) objR0);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(-1298836224);
                    h0VarA0.J();
                    g0VarA = androidx.compose.ui.g0.O;
                }
                androidx.compose.foundation.text.contextmenu.internal.t0.m(g0VarA, function2, h0VarA0, (i11 >> 3) & org.objectweb.asm.w.Y1, 0);
                h0VarA0.J();
                z11 = z10;
                function22 = function2;
            } else {
                h0VarA0.N(-1298667367);
                Object objR02 = h0VarA0.r0();
                h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
                if (objR02 == aVar2.a()) {
                    objR02 = new androidx.compose.foundation.contextmenu.u(null, 1, null);
                    h0VarA0.h0(objR02);
                }
                final androidx.compose.foundation.contextmenu.u uVar = (androidx.compose.foundation.contextmenu.u) objR02;
                Object objR03 = h0VarA0.r0();
                if (objR03 == aVar2.a()) {
                    objR03 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                    h0VarA0.h0(objR03);
                }
                final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR03;
                Object objR04 = h0VarA0.r0();
                if (objR04 == aVar2.a()) {
                    b6.f13177b.getClass();
                    objR04 = androidx.compose.runtime.y8.g(b6.b(b6.a()), null, 2, null);
                    h0VarA0.h0(objR04);
                }
                final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR04;
                boolean zT02 = h0VarA0.t0(r0Var);
                Object objR05 = h0VarA0.r0();
                if (zT02 || objR05 == aVar2.a()) {
                    objR05 = new Function2() { // from class: androidx.compose.foundation.text.o2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return s2.t(r0Var, (androidx.compose.foundation.text.input.internal.selection.a0) obj, (o6) obj2);
                        }
                    };
                    h0VarA0.h0(objR05);
                }
                androidx.compose.foundation.text.input.internal.selection.f0 f0Var = new androidx.compose.foundation.text.input.internal.selection.f0(e5Var, uVar, (Function2) objR05, a0Var);
                Object objR06 = h0VarA0.r0();
                if (objR06 == aVar2.a()) {
                    objR06 = new Function0() { // from class: androidx.compose.foundation.text.p2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            androidx.compose.foundation.contextmenu.v.a(uVar);
                            return Unit.f107790a;
                        }
                    };
                    h0VarA0.h0(objR06);
                }
                Function0 function0 = (Function0) objR06;
                boolean zT03 = h0VarA0.t0(r0Var) | h0VarA0.t0(a0Var);
                Object objR07 = h0VarA0.r0();
                if (zT03 || objR07 == aVar2.a()) {
                    objR07 = new Function0() { // from class: androidx.compose.foundation.text.q2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return s2.m(r0Var, e5Var, a0Var);
                        }
                    };
                    h0VarA0.h0(objR07);
                }
                z11 = z10;
                function22 = function2;
                androidx.compose.foundation.contextmenu.i.i(uVar, function0, f0Var, null, z11, (Function0) objR07, function22, h0VarA0, ((i11 << 9) & 57344) | 54 | ((i11 << 12) & 3670016), 8);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            z11 = z10;
            function22 = function2;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.r2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s2.n(a0Var, z11, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6206, key = -614342087, startOffset = 5642)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void k(@qd.l final androidx.compose.foundation.text.selection.e3 e3Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-614342087);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(e3Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-614342087, i11, -1, "androidx.compose.foundation.text.CommonContextMenuArea (CommonContextMenuArea.kt:131)");
            }
            if (androidx.compose.foundation.k2.f9690b) {
                h0VarA0.N(-1009319487);
                androidx.compose.foundation.text.contextmenu.internal.t0.m(e3Var.S(), function2, h0VarA0, i11 & org.objectweb.asm.w.Y1, 0);
                h0VarA0.J();
                function22 = function2;
            } else {
                h0VarA0.N(-1009204043);
                Object objR0 = h0VarA0.r0();
                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                    objR0 = new androidx.compose.foundation.contextmenu.u(null, 1, null);
                    h0VarA0.h0(objR0);
                }
                final androidx.compose.foundation.contextmenu.u uVar = (androidx.compose.foundation.contextmenu.u) objR0;
                Object objR02 = h0VarA0.r0();
                if (objR02 == aVar.a()) {
                    objR02 = new Function0() { // from class: androidx.compose.foundation.text.m2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            androidx.compose.foundation.contextmenu.v.a(uVar);
                            return Unit.f107790a;
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                function22 = function2;
                androidx.compose.foundation.contextmenu.i.i(uVar, (Function0) objR02, new androidx.compose.foundation.text.selection.f3(e3Var, uVar), null, false, null, function22, h0VarA0, ((i11 << 15) & 3670016) | 54, 56);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            function22 = function2;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.n2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s2.p(e3Var, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3089, key = 1533506138, startOffset = 2064)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void l(@qd.l final androidx.compose.foundation.text.selection.s4 s4Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1533506138);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(s4Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1533506138, i11, -1, "androidx.compose.foundation.text.CommonContextMenuArea (CommonContextMenuArea.kt:46)");
            }
            if (androidx.compose.foundation.k2.f9690b) {
                h0VarA0.N(-885604480);
                androidx.compose.foundation.text.contextmenu.internal.t0.m(s4Var.R(), function2, h0VarA0, i11 & org.objectweb.asm.w.Y1, 0);
                h0VarA0.J();
                function22 = function2;
            } else {
                h0VarA0.N(-885475365);
                Object objR0 = h0VarA0.r0();
                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                    objR0 = new androidx.compose.foundation.contextmenu.u(null, 1, null);
                    h0VarA0.h0(objR0);
                }
                final androidx.compose.foundation.contextmenu.u uVar = (androidx.compose.foundation.contextmenu.u) objR0;
                Object objR02 = h0VarA0.r0();
                if (objR02 == aVar.a()) {
                    objR02 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                    h0VarA0.h0(objR02);
                }
                final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR02;
                Object objR03 = h0VarA0.r0();
                if (objR03 == aVar.a()) {
                    b6.f13177b.getClass();
                    objR03 = androidx.compose.runtime.y8.g(b6.b(b6.a()), null, 2, null);
                    h0VarA0.h0(objR03);
                }
                final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR03;
                Object objR04 = h0VarA0.r0();
                if (objR04 == aVar.a()) {
                    objR04 = new Function0() { // from class: androidx.compose.foundation.text.j2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            androidx.compose.foundation.contextmenu.v.a(uVar);
                            return Unit.f107790a;
                        }
                    };
                    h0VarA0.h0(objR04);
                }
                Function0 function0 = (Function0) objR04;
                androidx.compose.foundation.text.selection.y4 y4Var = new androidx.compose.foundation.text.selection.y4(e5Var, s4Var, uVar);
                boolean zY = s4Var.Y();
                boolean zT0 = h0VarA0.t0(r0Var) | h0VarA0.t0(s4Var);
                Object objR05 = h0VarA0.r0();
                if (zT0 || objR05 == aVar.a()) {
                    objR05 = new Function0() { // from class: androidx.compose.foundation.text.k2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return s2.r(r0Var, e5Var, s4Var);
                        }
                    };
                    h0VarA0.h0(objR05);
                }
                function22 = function2;
                androidx.compose.foundation.contextmenu.i.i(uVar, function0, y4Var, null, zY, (Function0) objR05, function22, h0VarA0, ((i11 << 15) & 3670016) | 54, 8);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            function22 = function2;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.l2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s2.s(s4Var, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new b(e5Var, a0Var, null), 1, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, boolean z10, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        j(a0Var, z10, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final Unit o(androidx.compose.foundation.contextmenu.u uVar) {
        androidx.compose.foundation.contextmenu.v.a(uVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.foundation.text.selection.e3 e3Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k(e3Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final Unit q(androidx.compose.foundation.contextmenu.u uVar) {
        androidx.compose.foundation.contextmenu.v.a(uVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.text.selection.s4 s4Var) {
        kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new a(e5Var, s4Var, null), 1, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.foundation.text.selection.s4 s4Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        l(s4Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(kotlinx.coroutines.r0 r0Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var, o6 o6Var) {
        kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new c(o6Var, a0Var, null), 1, null);
        return Unit.f107790a;
    }

    private static final Unit u(androidx.compose.foundation.contextmenu.u uVar) {
        androidx.compose.foundation.contextmenu.v.a(uVar);
        return Unit.f107790a;
    }

    public static final void v(@qd.l androidx.compose.foundation.contextmenu.s sVar, @qd.l androidx.compose.foundation.contextmenu.u uVar, @qd.l o6 o6Var, boolean z10, @qd.l Function0<Unit> function0) {
        if (z10) {
            androidx.compose.foundation.contextmenu.s.g(sVar, new e(o6Var), null, false, null, new f(function0, uVar), 14, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object w(@qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.l Continuation<? super b6> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f15239c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f15239c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        Object obj = gVar.f15238b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f15239c;
        if (i11 == 0) {
            ResultKt.n(obj);
            gVar.f15237a = a0Var;
            gVar.f15239c = 1;
            if (a0Var.t1(gVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a0Var = (androidx.compose.foundation.text.input.internal.selection.a0) gVar.f15237a;
            ResultKt.n(obj);
        }
        return b6.b(b6.d(a0Var.D(), a0Var.F(), a0Var.E(), a0Var.G(), a0Var.C()));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object x(@qd.l androidx.compose.foundation.text.selection.s4 s4Var, @qd.l Continuation<? super b6> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f15242c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f15242c = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        Object obj = hVar.f15241b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar.f15242c;
        if (i11 == 0) {
            ResultKt.n(obj);
            hVar.f15240a = s4Var;
            hVar.f15242c = 1;
            if (s4Var.j1(hVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s4Var = (androidx.compose.foundation.text.selection.s4) hVar.f15240a;
            ResultKt.n(obj);
        }
        return b6.b(b6.d(s4Var.x(), s4Var.z(), s4Var.y(), s4Var.A(), s4Var.w()));
    }
}
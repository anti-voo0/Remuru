package androidx.compose.ui.platform;

import androidx.compose.runtime.g6;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\b\u001a\u00020\u0004*\u00020\u00002'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aG\u0010\u0016\u001a\u00020\u0004*\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017\"\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/platform/f3;", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/i3;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/ui/platform/f3;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/platform/d3;", "interceptor", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "a", "(Landroidx/compose/ui/platform/d3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/node/z1;", "Landroidx/compose/ui/platform/e1;", "chainedInterceptor", "session", "d", "(Landroidx/compose/ui/node/z1;Landroidx/compose/ui/platform/e1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/g6;", "Landroidx/compose/runtime/g6;", "LocalChainedPlatformTextInputInterceptor", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/PlatformTextInputModifierNodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,252:1\n1#2:253\n75#3:254\n1047#4,6:255\n*S KotlinDebug\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/PlatformTextInputModifierNodeKt\n*L\n157#1:254\n163#1:255,6\n*E\n"})
public final class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g6<e1> f35308a = androidx.compose.runtime.y0.p(b.f35312b);

    /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d3 f35309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f35310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f35311d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(d3 d3Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.f35309b = d3Var;
            this.f35310c = function2;
            this.f35311d = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            g3.a(this.f35309b, this.f35310c, h0Var, n6.a(this.f35311d | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/e1;", "d", "()Landroidx/compose/ui/platform/e1;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<e1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f35312b = new b(0);

        b() {
            super(0);
        }

        public final e1 d() {
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ e1 invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", f = "PlatformTextInputModifierNode.kt", i = {}, l = {136}, m = "establishTextInputSession", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f35313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f35314b;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f35313a = obj;
            this.f35314b |= Integer.MIN_VALUE;
            return g3.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", f = "PlatformTextInputModifierNode.kt", i = {}, l = {184, org.objectweb.asm.w.f117741u3}, m = "interceptedTextInputSession", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f35315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f35316b;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f35315a = obj;
            this.f35316b |= Integer.MIN_VALUE;
            return g3.d(null, null, null, this);
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8470, key = -1892278287, startOffset = 7461)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    @androidx.compose.ui.q
    public static final void a(@qd.l d3 d3Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1892278287);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(d3Var) : h0VarA0.t0(d3Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1892278287, i11, -1, "androidx.compose.ui.platform.InterceptPlatformTextInput (PlatformTextInputModifierNode.kt:155)");
            }
            g6<e1> g6Var = f35308a;
            e1 e1Var = (e1) h0VarA0.f0(g6Var);
            boolean zM = h0VarA0.M(e1Var);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new e1(d3Var, e1Var);
                h0VarA0.h0(objR0);
            }
            e1 e1Var2 = (e1) objR0;
            e1Var2.e(d3Var);
            androidx.compose.runtime.y0.f(g6Var.e(e1Var2), function2, h0VarA0, (i11 & org.objectweb.asm.w.Y1) | h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new a(d3Var, function2, i10));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(@qd.l f3 f3Var, @qd.l Function2<? super i3, ? super Continuation<?>, ? extends Object> function2, @qd.l Continuation<?> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f35314b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f35314b = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f35313a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f35314b;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (!f3Var.z().Lb()) {
                throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
            }
            androidx.compose.ui.node.z1 z1VarA = androidx.compose.ui.node.k.A(f3Var);
            e1 e1Var = (e1) androidx.compose.ui.node.k.z(f3Var).o().a(f35308a);
            cVar.f35314b = 1;
            if (d(z1VarA, e1Var, function2, cVar) == coroutineSingletons) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r5.w0(r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        if (r6.d(r5, r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(androidx.compose.ui.node.z1 z1Var, e1 e1Var, Function2<? super i3, ? super Continuation<?>, ? extends Object> function2, Continuation<?> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f35316b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f35316b = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f35315a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f35316b;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (e1Var == null) {
                dVar.f35316b = 1;
            } else {
                dVar.f35316b = 2;
            }
            return obj2;
        }
        if (i11 == 1) {
            ResultKt.n(obj);
            throw new KotlinNothingValueException();
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.n(obj);
        throw new KotlinNothingValueException();
    }
}
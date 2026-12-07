package androidx.constraintlayout.compose;

import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.ui.layout.t2;
import androidx.media3.exoplayer.i5;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LateMotionLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009a\u0001\u0010\u0017\u001a\u00020\n2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\u0002\b\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001ae\u0010\u001f\u001a\u00020\u001e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/runtime/e5;", "Landroidx/constraintlayout/compose/a0;", "start", "end", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlinx/coroutines/channels/p;", "channel", "Landroidx/compose/runtime/d9;", "", "contentTracker", "Landroidx/compose/ui/node/h2;", "Landroidx/constraintlayout/compose/o;", "compositionSource", "", "optimizationLevel", "Lkotlin/Function0;", "finishedAnimationListener", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/runtime/q;", "content", "a", "(Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/n;Lkotlinx/coroutines/channels/p;Landroidx/compose/runtime/d9;Landroidx/compose/ui/node/h2;ILkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "startProvider", "endProvider", "motionProgress", "Landroidx/constraintlayout/compose/g2;", "measurer", "Landroidx/compose/ui/layout/f1;", "b", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/d9;Landroidx/compose/ui/node/h2;Landroidx/compose/runtime/d9;Landroidx/constraintlayout/compose/g2;I)Landroidx/compose/ui/layout/f1;", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLateMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LateMotionLayout.kt\nandroidx/constraintlayout/compose/LateMotionLayoutKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,149:1\n77#2:150\n1225#3,6:151\n1225#3,6:157\n1225#3,6:163\n1225#3,6:169\n1225#3,6:175\n1225#3,6:181\n1225#3,6:187\n1225#3,6:193\n*S KotlinDebug\n*F\n+ 1 LateMotionLayout.kt\nandroidx/constraintlayout/compose/LateMotionLayoutKt\n*L\n59#1:150\n60#1:151,6\n62#1:157,6\n63#1:163,6\n64#1:169,6\n70#1:175,6\n71#1:181,6\n81#1:187,6\n86#1:193,6\n*E\n"})
public final class m1 {

    /* JADX INFO: compiled from: LateMotionLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.semantics.k0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f38150b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g2 g2Var) {
            super(1);
            this.f38150b = g2Var;
        }

        public final void d(androidx.compose.ui.semantics.k0 k0Var) {
            c3.m(k0Var, this.f38150b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.semantics.k0 k0Var) {
            d(k0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LateMotionLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.constraintlayout.compose.LateMotionLayoutKt$LateMotionLayout$2$1", f = "LateMotionLayout.kt", i = {}, l = {org.objectweb.asm.w.f117764z1, 100}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f38152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<a0> f38153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c5 f38154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e5<a0> f38155e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ e5<a0> f38156f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<o> f38157g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f38158h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f38159i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f38160j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlinx.coroutines.channels.p<a0> pVar, c5 c5Var, e5<a0> e5Var, e5<a0> e5Var2, androidx.compose.ui.node.h2<o> h2Var, androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, androidx.compose.animation.core.n<Float> nVar, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f38153c = pVar;
            this.f38154d = c5Var;
            this.f38155e = e5Var;
            this.f38156f = e5Var2;
            this.f38157g = h2Var;
            this.f38158h = cVar;
            this.f38159i = nVar;
            this.f38160j = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f38153c, this.f38154d, this.f38155e, this.f38156f, this.f38157g, this.f38158h, this.f38159i, this.f38160j, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b0, code lost:
        
            if (androidx.compose.animation.core.c.i(r5, r6, r7, null, null, r10, 12, null) == r0) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b0 -> B:7:0x0014). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00ca -> B:12:0x0030). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.channels.r<a0> it;
            kotlinx.coroutines.channels.r<a0> rVar;
            Object objC;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f38152b;
            if (i10 == 0) {
                ResultKt.n(obj);
                it = this.f38153c.iterator();
                this.f38151a = it;
                this.f38152b = 1;
                objC = it.c(this);
                if (objC == coroutineSingletons) {
                }
            } else if (i10 == 1) {
                rVar = (kotlinx.coroutines.channels.r) this.f38151a;
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rVar = (kotlinx.coroutines.channels.r) this.f38151a;
                ResultKt.n(obj);
                b bVar = this;
                it = rVar;
                c5 c5Var = bVar.f38154d;
                c5Var.o(c5Var.h() == 1 ? 0 : 1);
                Function0<Unit> function0 = bVar.f38160j;
                if (function0 != null) {
                    function0.invoke();
                }
                this.f38151a = it;
                this.f38152b = 1;
                objC = it.c(this);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                rVar = it;
                obj = objC;
                if (((Boolean) obj).booleanValue()) {
                    return Unit.f107790a;
                }
                a0 next = rVar.next();
                a0 a0Var = (a0) kotlinx.coroutines.channels.t.h(this.f38153c.B());
                if (a0Var != null) {
                    next = a0Var;
                }
                if (Intrinsics.g(next, (a0) (this.f38154d.h() == 1 ? this.f38155e : this.f38156f).getValue())) {
                    it = rVar;
                    this.f38151a = it;
                    this.f38152b = 1;
                    objC = it.c(this);
                    if (objC == coroutineSingletons) {
                    }
                } else {
                    if (this.f38154d.h() == 1) {
                        this.f38156f.setValue(next);
                    } else {
                        this.f38155e.setValue(next);
                    }
                    this.f38157g.b(o.Content);
                    androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f38158h;
                    Float f10 = new Float(this.f38154d.h());
                    androidx.compose.animation.core.n<Float> nVar = this.f38159i;
                    this.f38151a = rVar;
                    this.f38152b = 2;
                    bVar = this;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LateMotionLayout.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class c extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<a0> f38161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e5<a0> f38162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f38163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<a0> f38164e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d9<Unit> f38165f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<o> f38166g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f38167h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f38168i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f38169j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f38170k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f38171l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(e5<a0> e5Var, e5<a0> e5Var2, androidx.compose.animation.core.n<Float> nVar, kotlinx.coroutines.channels.p<a0> pVar, d9<Unit> d9Var, androidx.compose.ui.node.h2<o> h2Var, int i10, Function0<Unit> function0, androidx.compose.ui.g0 g0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, int i11) {
            super(2);
            this.f38161b = e5Var;
            this.f38162c = e5Var2;
            this.f38163d = nVar;
            this.f38164e = pVar;
            this.f38165f = d9Var;
            this.f38166g = h2Var;
            this.f38167h = i10;
            this.f38168i = function0;
            this.f38169j = g0Var;
            this.f38170k = function2;
            this.f38171l = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            m1.a(this.f38161b, this.f38162c, this.f38163d, this.f38164e, this.f38165f, this.f38166g, this.f38167h, this.f38168i, this.f38169j, this.f38170k, h0Var, n6.a(this.f38171l | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LateMotionLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/constraintlayout/compose/a0;", "d", "()Landroidx/constraintlayout/compose/a0;"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function0<a0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<a0> f38172b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e5<a0> e5Var) {
            super(0);
            this.f38172b = e5Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final a0 invoke() {
            Object value = this.f38172b.getValue();
            Intrinsics.m(value);
            return (a0) value;
        }
    }

    /* JADX INFO: compiled from: LateMotionLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/constraintlayout/compose/a0;", "d", "()Landroidx/constraintlayout/compose/a0;"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function0<a0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<a0> f38173b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(e5<a0> e5Var) {
            super(0);
            this.f38173b = e5Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final a0 invoke() {
            Object value = this.f38173b.getValue();
            Intrinsics.m(value);
            return (a0) value;
        }
    }

    /* JADX INFO: compiled from: LateMotionLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {1, 8, 0})
    static final class f implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d9<Unit> f38174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f38175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<a0> f38176c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<a0> f38177d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f38178e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d9<Float> f38179f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<o> f38180g;

        /* JADX INFO: compiled from: LateMotionLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nLateMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LateMotionLayout.kt\nandroidx/constraintlayout/compose/LateMotionLayoutKt$lateMotionLayoutMeasurePolicy$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g2 f38181b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List<androidx.compose.ui.layout.e1> f38182c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> f38183d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(g2 g2Var, List<? extends androidx.compose.ui.layout.e1> list, Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> map) {
                super(1);
                this.f38181b = g2Var;
                this.f38182c = list;
                this.f38183d = map;
            }

            public final void d(t2.a aVar) {
                this.f38181b.r(aVar, this.f38182c, this.f38183d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        f(d9<Unit> d9Var, g2 g2Var, Function0<? extends a0> function0, Function0<? extends a0> function02, int i10, d9<Float> d9Var2, androidx.compose.ui.node.h2<o> h2Var) {
            this.f38174a = d9Var;
            this.f38175b = g2Var;
            this.f38176c = function0;
            this.f38177d = function02;
            this.f38178e = i10;
            this.f38179f = d9Var2;
            this.f38180g = h2Var;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f38174a.getValue();
            g2 g2Var = this.f38175b;
            androidx.compose.ui.unit.x layoutDirection = h1Var.getLayoutDirection();
            a0 a0VarInvoke = this.f38176c.invoke();
            a0 a0VarInvoke2 = this.f38177d.invoke();
            f3.f37989b.getClass();
            f3 f3VarC = f3.c();
            int i10 = this.f38178e;
            float fFloatValue = ((Number) this.f38179f.getValue()).floatValue();
            o oVar = (o) this.f38180g.a();
            if (oVar == null) {
                oVar = o.Unknown;
            }
            long jM = g2Var.M(j10, layoutDirection, a0VarInvoke, a0VarInvoke2, f3VarC, list, linkedHashMap, i10, fFloatValue, oVar, null);
            this.f38180g.b(o.Unknown);
            return androidx.compose.ui.layout.h1.h8(h1Var, (int) (jM >> 32), (int) (jM & 4294967295L), null, new a(this.f38175b, list, linkedHashMap), 4, null);
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @PublishedApi
    public static final void a(@qd.l e5<a0> e5Var, @qd.l e5<a0> e5Var2, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l kotlinx.coroutines.channels.p<a0> pVar, @qd.l d9<Unit> d9Var, @qd.l androidx.compose.ui.node.h2<o> h2Var, int i10, @qd.m Function0<Unit> function0, @qd.l androidx.compose.ui.g0 g0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i11) {
        int i12;
        d9<Unit> d9Var2;
        int i13;
        androidx.compose.runtime.h0 h0Var2;
        kotlinx.coroutines.channels.p<a0> pVar2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(688627412);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.M(e5Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.M(e5Var2) ? 32 : 16;
        }
        if ((i11 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(nVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= h0VarA0.t0(pVar) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            d9Var2 = d9Var;
            i12 |= h0VarA0.M(d9Var2) ? 16384 : 8192;
        } else {
            d9Var2 = d9Var;
        }
        if ((196608 & i11) == 0) {
            i12 |= (i11 & 262144) == 0 ? h0VarA0.M(h2Var) : h0VarA0.t0(h2Var) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            i13 = i10;
            i12 |= h0VarA0.T(i13) ? 1048576 : 524288;
        } else {
            i13 = i10;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= h0VarA0.t0(function0) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i12 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
        }
        if ((i12 & 306783379) == 306783378 && h0VarA0.n()) {
            h0VarA0.E();
            pVar2 = pVar;
            h0Var2 = h0VarA0;
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(688627412, i12, -1, "androidx.constraintlayout.compose.LateMotionLayout (LateMotionLayout.kt:57)");
            }
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new g2(eVar);
                h0VarA0.h0(objR0);
            }
            g2 g2Var = (g2) objR0;
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);
                h0VarA0.h0(objR02);
            }
            androidx.compose.animation.core.c cVar = (androidx.compose.animation.core.c) objR02;
            Object objR03 = h0VarA0.r0();
            if (objR03 == aVar.a()) {
                objR03 = cVar.j();
                h0VarA0.h0(objR03);
            }
            d9 d9Var3 = (d9) objR03;
            Object objR04 = h0VarA0.r0();
            if (objR04 == aVar.a()) {
                objR04 = b8.b(1);
                h0VarA0.h0(objR04);
            }
            c5 c5Var = (c5) objR04;
            Object objR05 = h0VarA0.r0();
            if (objR05 == aVar.a()) {
                objR05 = new d(e5Var);
                h0VarA0.h0(objR05);
            }
            Function0 function02 = (Function0) objR05;
            Object objR06 = h0VarA0.r0();
            if (objR06 == aVar.a()) {
                objR06 = new e(e5Var2);
                h0VarA0.h0(objR06);
            }
            int i14 = i12;
            f fVar = new f(d9Var2, g2Var, function02, (Function0) objR06, i13, d9Var3, h2Var);
            boolean zT0 = h0VarA0.t0(g2Var);
            Object objR07 = h0VarA0.r0();
            if (zT0 || objR07 == aVar.a()) {
                objR07 = new a(g2Var);
                h0VarA0.h0(objR07);
            }
            h0Var2 = h0VarA0;
            androidx.compose.ui.layout.s0.d(androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR07, 1, null), function2, fVar, h0Var2, (i14 >> 24) & org.objectweb.asm.w.Y1, 0);
            boolean zT02 = h0Var2.t0(pVar) | ((i14 & 14) == 4) | ((i14 & org.objectweb.asm.w.Y1) == 32) | ((i14 & org.objectweb.asm.w.f117652d) == 131072 || ((i14 & 262144) != 0 && h0Var2.t0(h2Var))) | h0Var2.t0(cVar) | h0Var2.t0(nVar) | ((i14 & 29360128) == 8388608);
            Object objR08 = h0Var2.r0();
            if (zT02 || objR08 == aVar.a()) {
                b bVar = new b(pVar, c5Var, e5Var, e5Var2, h2Var, cVar, nVar, function0, null);
                pVar2 = pVar;
                h0Var2.h0(bVar);
                objR08 = bVar;
            } else {
                pVar2 = pVar;
            }
            androidx.compose.runtime.y1.i(pVar2, (Function2) objR08, h0Var2, (i14 >> 9) & 14);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new c(e5Var, e5Var2, nVar, pVar2, d9Var, h2Var, i10, function0, g0Var, function2, i11));
        }
    }

    private static final androidx.compose.ui.layout.f1 b(Function0<? extends a0> function0, Function0<? extends a0> function02, d9<Unit> d9Var, androidx.compose.ui.node.h2<o> h2Var, d9<Float> d9Var2, g2 g2Var, int i10) {
        return new f(d9Var, g2Var, function0, function02, i10, d9Var2, h2Var);
    }
}
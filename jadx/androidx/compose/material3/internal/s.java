package androidx.compose.material3.internal;

import androidx.compose.material3.internal.s;
import androidx.compose.runtime.t8;
import androidx.constraintlayout.core.motion.utils.v;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001aO\u0010\u0014\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a(\u0010\u0017\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0016\u001a\u00028\u0000H\u0080@¢\u0006\u0004\b\u0017\u0010\u0018\u001a2\u0010\u001b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0080@¢\u0006\u0004\b\u001b\u0010\u001c\u001aH\u0010#\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\"\u0010\"\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!\u0012\u0006\u0012\u0004\u0018\u00010\u00000 H\u0082@¢\u0006\u0004\b#\u0010$\u001a\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%\"\u0004\b\u0000\u0010\u0001H\u0002¢\u0006\u0004\b&\u0010'\u001ay\u00100\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2H\u0010/\u001aD\u0012\u0013\u0012\u00110(¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110,¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(-\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00028\u00000.0 H\u0000¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"", "T", "Lkotlin/Function1;", "Landroidx/compose/material3/internal/a2;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/compose/material3/internal/z1;", "a", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/material3/internal/z1;", "Landroidx/compose/ui/g0;", "Landroidx/compose/material3/internal/a0;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/internal/a0;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;)Landroidx/compose/ui/g0;", "targetValue", "k", "(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "velocity", "f", "(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "j", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material3/internal/y2;", "i", "()Landroidx/compose/material3/internal/y2;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/unit/c;", "constraints", "Lkotlin/Pair;", "anchors", "h", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/internal/a0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class s {

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$anchoredDraggable$1", f = "AnchoredDraggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f23420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ float f23421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a0<T> f23422d;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$anchoredDraggable$1$1", f = "AnchoredDraggable.kt", i = {}, l = {org.objectweb.asm.w.f117696l3}, m = "invokeSuspend", n = {}, s = {})
        static final class C0179a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23423a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a0<T> f23424b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f23425c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0179a(a0<T> a0Var, float f10, Continuation<? super C0179a> continuation) {
                super(2, continuation);
                this.f23424b = a0Var;
                this.f23425c = f10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0179a(this.f23424b, this.f23425c, continuation);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23423a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    a0<T> a0Var = this.f23424b;
                    float f10 = this.f23425c;
                    this.f23423a = 1;
                    if (a0Var.Q(f10, this) == coroutineSingletons) {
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
                return ((C0179a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(a0<T> a0Var, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f23422d = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f23419a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            kotlinx.coroutines.k.f((kotlinx.coroutines.r0) this.f23420b, null, null, new C0179a(this.f23422d, this.f23421c, null), 3, null);
            return Unit.f107790a;
        }

        public final Object j(kotlinx.coroutines.r0 r0Var, float f10, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f23422d, continuation);
            aVar.f23420b = r0Var;
            aVar.f23421c = f10;
            return aVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Landroidx/compose/material3/internal/q;", "Landroidx/compose/material3/internal/z1;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", i = {}, l = {682}, m = "invokeSuspend", n = {}, s = {})
    static final class b<T> extends SuspendLambda implements Function4<q, z1<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f23427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f23428c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f23429d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a0<T> f23430e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f23431f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0<T> a0Var, float f10, Continuation<? super b> continuation) {
            super(4, continuation);
            this.f23430e = a0Var;
            this.f23431f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(q qVar, Ref.FloatRef floatRef, float f10, float f11) {
            qVar.a(f10, f11);
            floatRef.f108333a = f10;
            return Unit.f107790a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23426a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final q qVar = (q) this.f23427b;
                float fC = ((z1) this.f23428c).c(this.f23429d);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fC2 = Float.isNaN(this.f23430e.C()) ? 0.0f : this.f23430e.C();
                    floatRef.f108333a = fC2;
                    float f10 = this.f23431f;
                    androidx.compose.animation.core.n<Float> nVarInvoke = this.f23430e.v().invoke();
                    Function2 function2 = new Function2() { // from class: androidx.compose.material3.internal.t
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return s.b.n(qVar, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f23427b = null;
                    this.f23428c = null;
                    this.f23426a = 1;
                    if (androidx.compose.animation.core.h3.l(fC2, fC, f10, nVarInvoke, function2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function4
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object H(q qVar, z1<T> z1Var, T t10, Continuation<? super Unit> continuation) {
            b bVar = new b(this.f23430e, this.f23431f, continuation);
            bVar.f23427b = qVar;
            bVar.f23428c = z1Var;
            bVar.f23429d = t10;
            return bVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {}, l = {v.h.f39505p}, m = "restartable", n = {}, s = {})
    static final class c<I> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f23432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f23433b;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f23432a = obj;
            this.f23433b |= Integer.MIN_VALUE;
            return s.j(null, null, this);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {708}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f23435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<I> f23436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f23437d;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<kotlinx.coroutines.m2> f23438a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f23439b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f23440c;

            /* JADX INFO: renamed from: androidx.compose.material3.internal.s$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", i = {}, l = {715}, m = "invokeSuspend", n = {}, s = {})
            static final class C0180a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f23441a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f23442b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ I f23443c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f23444d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0180a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i10, kotlinx.coroutines.r0 r0Var, Continuation<? super C0180a> continuation) {
                    super(2, continuation);
                    this.f23442b = function2;
                    this.f23443c = i10;
                    this.f23444d = r0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0180a(this.f23442b, this.f23443c, this.f23444d, continuation);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f23441a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f23442b;
                        I i11 = this.f23443c;
                        this.f23441a = 1;
                        if (function2.invoke(i11, this) == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    kotlinx.coroutines.s0.d(this.f23444d, new AnchoredDragFinishedSignal());
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0180a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", i = {0}, l = {711}, m = "emit", n = {"latestInputs"}, s = {"L$0"})
            static final class b extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f23445a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f23446b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f23447c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ a<T> f23448d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                int f23449e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f23448d = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f23447c = obj;
                    this.f23449e |= Integer.MIN_VALUE;
                    return this.f23448d.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Ref.ObjectRef<kotlinx.coroutines.m2> objectRef, kotlinx.coroutines.r0 r0Var, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f23438a = objectRef;
                this.f23439b = r0Var;
                this.f23440c = function2;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(I i10, Continuation<? super Unit> continuation) {
                b bVar;
                Object obj;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i11 = bVar.f23449e;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        bVar.f23449e = i11 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                }
                Object obj2 = bVar.f23447c;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i12 = bVar.f23449e;
                if (i12 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.m2 m2Var = this.f23438a.f108336a;
                    obj = i10;
                    if (m2Var != null) {
                        m2Var.d(new AnchoredDragFinishedSignal());
                        bVar.f23445a = i10;
                        bVar.f23446b = m2Var;
                        bVar.f23449e = 1;
                        obj = i10;
                        if (m2Var.o0(bVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = bVar.f23445a;
                    ResultKt.n(obj2);
                    obj = obj3;
                }
                Ref.ObjectRef<kotlinx.coroutines.m2> objectRef = this.f23438a;
                kotlinx.coroutines.r0 r0Var = this.f23439b;
                objectRef.f108336a = (T) kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new C0180a(this.f23440c, obj, r0Var, null), 1, null);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f23436c = function0;
            this.f23437d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f23436c, this.f23437d, continuation);
            dVar.f23435b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23434a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f23435b;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                kotlinx.coroutines.flow.i iVarZ = t8.z(this.f23436c);
                a aVar = new a(objectRef, r0Var, this.f23437d);
                this.f23434a = 1;
                if (((kotlinx.coroutines.flow.a) iVarZ).collect(aVar, this) == coroutineSingletons) {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Landroidx/compose/material3/internal/q;", "Landroidx/compose/material3/internal/z1;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableKt$snapTo$2", f = "AnchoredDraggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e<T> extends SuspendLambda implements Function4<q, z1<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f23451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f23452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f23453d;

        e(Continuation<? super e> continuation) {
            super(4, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f23450a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            q qVar = (q) this.f23451b;
            float fC = ((z1) this.f23452c).c(this.f23453d);
            if (!Float.isNaN(fC)) {
                q.b(qVar, fC, 0.0f, 2, null);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function4
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object H(q qVar, z1<T> z1Var, T t10, Continuation<? super Unit> continuation) {
            e eVar = new e(4, continuation);
            eVar.f23451b = qVar;
            eVar.f23452c = z1Var;
            eVar.f23453d = t10;
            return eVar.invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    public static final <T> z1<T> a(@qd.l Function1<? super a2<T>, Unit> function1) {
        a2 a2Var = new a2();
        function1.invoke(a2Var);
        return new y2(a2Var.b());
    }

    @qd.l
    public static final <T> androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l a0<T> a0Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, boolean z10, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar) {
        return androidx.compose.foundation.gestures.u2.g(g0Var, a0Var.A(), u3Var, z10, jVar, a0Var.H(), null, new a(a0Var, null), z11, 32, null);
    }

    public static /* synthetic */ androidx.compose.ui.g0 e(androidx.compose.ui.g0 g0Var, a0 a0Var, androidx.compose.foundation.gestures.u3 u3Var, boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        boolean z13 = z11;
        if ((i10 & 16) != 0) {
            jVar = null;
        }
        return d(g0Var, a0Var, u3Var, z12, z13, jVar);
    }

    @qd.m
    public static final <T> Object f(@qd.l a0<T> a0Var, T t10, float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objP = a0.p(a0Var, t10, null, new b(a0Var, f10, null), continuation, 2, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }

    public static /* synthetic */ Object g(a0 a0Var, Object obj, float f10, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            f10 = a0Var.B();
        }
        return f(a0Var, obj, f10, continuation);
    }

    @qd.l
    public static final <T> androidx.compose.ui.g0 h(@qd.l androidx.compose.ui.g0 g0Var, @qd.l a0<T> a0Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, ? extends Pair<? extends z1<T>, ? extends T>> function2) {
        return g0Var.w3(new b2(a0Var, function2, u3Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> y2<T> i() {
        return new y2<>(MapsKt.z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <I> Object j(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f23433b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f23433b = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f23432a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f23433b;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                d dVar = new d(function0, function2, null);
                cVar.f23433b = 1;
                if (kotlinx.coroutines.s0.g(dVar, cVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
        } catch (AnchoredDragFinishedSignal unused) {
        }
        return Unit.f107790a;
    }

    @qd.m
    public static final <T> Object k(@qd.l a0<T> a0Var, T t10, @qd.l Continuation<? super Unit> continuation) {
        Object objP = a0.p(a0Var, t10, null, new e(4, null), continuation, 2, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }
}
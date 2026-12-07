package androidx.compose.material;

import androidx.compose.material.r;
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
@Metadata(d1 = {"\u0000|\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001aY\u0010\u0015\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a(\u0010\u0018\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0017\u001a\u00028\u0000H\u0081@¢\u0006\u0004\b\u0018\u0010\u0019\u001a2\u0010\u001c\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0017\u001a\u00028\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0081@¢\u0006\u0004\b\u001c\u0010\u001d\u001aH\u0010$\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\"\u0010#\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\"\u0012\u0006\u0012\u0004\u0018\u00010\u00000!H\u0082@¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&\"\u0004\b\u0000\u0010\u0001H\u0002¢\u0006\u0004\b'\u0010(\u001ay\u00101\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2H\u00100\u001aD\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110-¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(.\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00028\u00000/0!H\u0001¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"", "T", "Lkotlin/Function1;", "Landroidx/compose/material/e8;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/compose/material/d8;", "a", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/material/d8;", "Landroidx/compose/ui/g0;", "Landroidx/compose/material/z;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "startDragImmediately", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/material/z;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Z)Landroidx/compose/ui/g0;", "targetValue", "k", "(Landroidx/compose/material/z;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "velocity", "f", "(Landroidx/compose/material/z;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "j", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material/qc;", "i", "()Landroidx/compose/material/qc;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/unit/c;", "constraints", "Lkotlin/Pair;", "anchors", "h", "(Landroidx/compose/ui/g0;Landroidx/compose/material/z;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class r {

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$anchoredDraggable$1", f = "AnchoredDraggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f18940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ float f18941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z<T> f18942d;

        /* JADX INFO: renamed from: androidx.compose.material.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$anchoredDraggable$1$1", f = "AnchoredDraggable.kt", i = {}, l = {org.objectweb.asm.w.f117711o3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0142a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f18943a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z<T> f18944b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f18945c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0142a(z<T> zVar, float f10, Continuation<? super C0142a> continuation) {
                super(2, continuation);
                this.f18944b = zVar;
                this.f18945c = f10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0142a(this.f18944b, this.f18945c, continuation);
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
                int i10 = this.f18943a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    z<T> zVar = this.f18944b;
                    float f10 = this.f18945c;
                    this.f18943a = 1;
                    if (zVar.Q(f10, this) == coroutineSingletons) {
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
                return ((C0142a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z<T> zVar, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f18942d = zVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f18939a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            kotlinx.coroutines.k.f((kotlinx.coroutines.r0) this.f18940b, null, null, new C0142a(this.f18942d, this.f18941c, null), 3, null);
            return Unit.f107790a;
        }

        public final Object j(kotlinx.coroutines.r0 r0Var, float f10, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f18942d, continuation);
            aVar.f18940b = r0Var;
            aVar.f18941c = f10;
            return aVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Landroidx/compose/material/p;", "Landroidx/compose/material/d8;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", i = {}, l = {691}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b<T> extends SuspendLambda implements Function4<p, d8<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f18947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f18948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f18949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z<T> f18950e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f18951f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z<T> zVar, float f10, Continuation<? super b> continuation) {
            super(4, continuation);
            this.f18950e = zVar;
            this.f18951f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(p pVar, Ref.FloatRef floatRef, float f10, float f11) {
            pVar.a(f10, f11);
            floatRef.f108333a = f10;
            return Unit.f107790a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18946a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final p pVar = (p) this.f18947b;
                float fC = ((d8) this.f18948c).c(this.f18949d);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fC2 = Float.isNaN(this.f18950e.C()) ? 0.0f : this.f18950e.C();
                    floatRef.f108333a = fC2;
                    float f10 = this.f18951f;
                    androidx.compose.animation.core.n<Float> nVarV = this.f18950e.v();
                    Function2 function2 = new Function2() { // from class: androidx.compose.material.s
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return r.b.n(pVar, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f18947b = null;
                    this.f18948c = null;
                    this.f18946a = 1;
                    if (androidx.compose.animation.core.h3.l(fC2, fC, f10, nVarV, function2, this) == coroutineSingletons) {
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
        public final Object H(p pVar, d8<T> d8Var, T t10, Continuation<? super Unit> continuation) {
            b bVar = new b(this.f18950e, this.f18951f, continuation);
            bVar.f18947b = pVar;
            bVar.f18948c = d8Var;
            bVar.f18949d = t10;
            return bVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {}, l = {716}, m = "restartable", n = {}, s = {}, v = 1)
    static final class c<I> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f18952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18953b;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f18952a = obj;
            this.f18953b |= Integer.MIN_VALUE;
            return r.j(null, null, this);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {718}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f18955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<I> f18956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f18957d;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<kotlinx.coroutines.m2> f18958a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f18959b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f18960c;

            /* JADX INFO: renamed from: androidx.compose.material.r$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", i = {}, l = {725}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0143a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f18961a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f18962b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ I f18963c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f18964d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0143a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i10, kotlinx.coroutines.r0 r0Var, Continuation<? super C0143a> continuation) {
                    super(2, continuation);
                    this.f18962b = function2;
                    this.f18963c = i10;
                    this.f18964d = r0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0143a(this.f18962b, this.f18963c, this.f18964d, continuation);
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
                    int i10 = this.f18961a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f18962b;
                        I i11 = this.f18963c;
                        this.f18961a = 1;
                        if (function2.invoke(i11, this) == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    kotlinx.coroutines.s0.d(this.f18964d, new AnchoredDragFinishedSignal());
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0143a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", i = {0}, l = {721}, m = "emit", n = {"latestInputs"}, s = {"L$0"}, v = 1)
            static final class b extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f18965a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f18966b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f18967c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ a<T> f18968d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                int f18969e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f18968d = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f18967c = obj;
                    this.f18969e |= Integer.MIN_VALUE;
                    return this.f18968d.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Ref.ObjectRef<kotlinx.coroutines.m2> objectRef, kotlinx.coroutines.r0 r0Var, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f18958a = objectRef;
                this.f18959b = r0Var;
                this.f18960c = function2;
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
                    int i11 = bVar.f18969e;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        bVar.f18969e = i11 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                }
                Object obj2 = bVar.f18967c;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i12 = bVar.f18969e;
                if (i12 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.m2 m2Var = this.f18958a.f108336a;
                    obj = i10;
                    if (m2Var != null) {
                        m2Var.d(new AnchoredDragFinishedSignal());
                        bVar.f18965a = i10;
                        bVar.f18966b = m2Var;
                        bVar.f18969e = 1;
                        obj = i10;
                        if (m2Var.o0(bVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = bVar.f18965a;
                    ResultKt.n(obj2);
                    obj = obj3;
                }
                Ref.ObjectRef<kotlinx.coroutines.m2> objectRef = this.f18958a;
                kotlinx.coroutines.r0 r0Var = this.f18959b;
                objectRef.f108336a = (T) kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new C0143a(this.f18960c, obj, r0Var, null), 1, null);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f18956c = function0;
            this.f18957d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f18956c, this.f18957d, continuation);
            dVar.f18955b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18954a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f18955b;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                kotlinx.coroutines.flow.i iVarZ = androidx.compose.runtime.t8.z(this.f18956c);
                a aVar = new a(objectRef, r0Var, this.f18957d);
                this.f18954a = 1;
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
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Landroidx/compose/material/p;", "Landroidx/compose/material/d8;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableKt$snapTo$2", f = "AnchoredDraggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e<T> extends SuspendLambda implements Function4<p, d8<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f18971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f18972c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f18973d;

        e(Continuation<? super e> continuation) {
            super(4, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f18970a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            p pVar = (p) this.f18971b;
            float fC = ((d8) this.f18972c).c(this.f18973d);
            if (!Float.isNaN(fC)) {
                p.b(pVar, fC, 0.0f, 2, null);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function4
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object H(p pVar, d8<T> d8Var, T t10, Continuation<? super Unit> continuation) {
            e eVar = new e(4, continuation);
            eVar.f18971b = pVar;
            eVar.f18972c = d8Var;
            eVar.f18973d = t10;
            return eVar.invokeSuspend(Unit.f107790a);
        }
    }

    @ga
    @qd.l
    public static final <T> d8<T> a(@qd.l Function1<? super e8<T>, Unit> function1) {
        e8 e8Var = new e8();
        function1.invoke(e8Var);
        return new qc(e8Var.b());
    }

    @ga
    @qd.l
    public static final <T> androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l z<T> zVar, @qd.l androidx.compose.foundation.gestures.u3 u3Var, boolean z10, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, boolean z12) {
        return androidx.compose.foundation.gestures.u2.g(g0Var, zVar.A(), u3Var, z10, jVar, z12, null, new a(zVar, null), z11, 32, null);
    }

    public static /* synthetic */ androidx.compose.ui.g0 e(androidx.compose.ui.g0 g0Var, z zVar, androidx.compose.foundation.gestures.u3 u3Var, boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, boolean z12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z13 = z10;
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        boolean z14 = z11;
        if ((i10 & 16) != 0) {
            jVar = null;
        }
        androidx.compose.foundation.interaction.j jVar2 = jVar;
        if ((i10 & 32) != 0) {
            z12 = zVar.H();
        }
        return d(g0Var, zVar, u3Var, z13, z14, jVar2, z12);
    }

    @qd.m
    @ga
    public static final <T> Object f(@qd.l z<T> zVar, T t10, float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objP = z.p(zVar, t10, null, new b(zVar, f10, null), continuation, 2, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }

    public static /* synthetic */ Object g(z zVar, Object obj, float f10, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            f10 = zVar.B();
        }
        return f(zVar, obj, f10, continuation);
    }

    @ga
    @qd.l
    public static final <T> androidx.compose.ui.g0 h(@qd.l androidx.compose.ui.g0 g0Var, @qd.l z<T> zVar, @qd.l androidx.compose.foundation.gestures.u3 u3Var, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, ? extends Pair<? extends d8<T>, ? extends T>> function2) {
        return g0Var.w3(new f8(zVar, function2, u3Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> qc<T> i() {
        return new qc<>(MapsKt.z());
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
            int i10 = cVar.f18953b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f18953b = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f18952a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f18953b;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                d dVar = new d(function0, function2, null);
                cVar.f18953b = 1;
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
    @ga
    public static final <T> Object k(@qd.l z<T> zVar, T t10, @qd.l Continuation<? super Unit> continuation) {
        Object objP = z.p(zVar, t10, null, new e(4, null), continuation, 2, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }
}
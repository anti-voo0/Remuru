package androidx.paging;

import androidx.annotation.c1;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@Metadata(d1 = {"\u0000F\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a{\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u00012F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001am\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001ao\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022B\u0010\u0013\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0010\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004¢\u0006\u0002\b\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u000f\u001aj\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000229\b\u0004\u0010\u0013\u001a3\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001ad\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000223\b\u0004\u0010\u0013\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u0081\u0001\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002\"\u0004\b\u0000\u0010\u0019\"\u0004\b\u0001\u0010\u001a\"\u0004\b\u0002\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022?\b\u0004\u0010\u0013\u001a9\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001cH\u0080H¢\u0006\u0004\b\u001f\u0010 \"\u0014\u0010#\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006$"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/i;", "initial", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "accumulator", "value", "Lkotlin/coroutines/Continuation;", "", "operation", "g", "(Lkotlinx/coroutines/flow/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;", "f", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "", "Lkotlin/ExtensionFunctionType;", "transform", "h", "Lkotlin/Function2;", "d", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;", "e", "T1", "T2", "otherFlow", "Lkotlin/Function4;", "Landroidx/paging/s;", "updateFrom", "b", "(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "NULL", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Object f60410a = new Object();

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Landroidx/paging/b5;", "", "<anonymous>", "(Landroidx/paging/b5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2", f = "FlowExt.kt", i = {}, l = {org.objectweb.asm.w.G2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,208:1\n13537#2,3:209\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n*L\n129#1:209,3\n*E\n"})
    public static final class a<R> extends SuspendLambda implements Function2<b5<R>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T1> f60413c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T2> f60414d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function4<T1, T2, s, Continuation<? super R>, Object> f60415e;

        /* JADX INFO: renamed from: androidx.paging.n0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1", f = "FlowExt.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C0518a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60416a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i<Object> f60417b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AtomicInteger f60418c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ b5<R> f60419d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ j5<T1, T2> f60420e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f60421f;

            /* JADX INFO: renamed from: androidx.paging.n0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
            public static final class C0519a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ j5<T1, T2> f60422a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ int f60423b;

                /* JADX INFO: renamed from: androidx.paging.n0$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FlowExt.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
                @DebugMetadata(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1$1", f = "FlowExt.kt", i = {}, l = {133, 136}, m = "emit", n = {}, s = {}, v = 1)
                static final class C0520a extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f60424a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C0519a<T> f60425b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f60426c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0520a(C0519a<? super T> c0519a, Continuation<? super C0520a> continuation) {
                        super(continuation);
                        this.f60425b = c0519a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f60424a = obj;
                        this.f60426c |= Integer.MIN_VALUE;
                        return this.f60425b.emit(null, this);
                    }
                }

                public C0519a(j5<T1, T2> j5Var, int i10) {
                    this.f60422a = j5Var;
                    this.f60423b = i10;
                }

                /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
                
                    if (kotlinx.coroutines.c4.a(r0) == r1) goto L21;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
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
                @Override // kotlinx.coroutines.flow.j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation<? super Unit> continuation) {
                    C0520a c0520a;
                    if (continuation instanceof C0520a) {
                        c0520a = (C0520a) continuation;
                        int i10 = c0520a.f60426c;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0520a.f60426c = i10 - Integer.MIN_VALUE;
                        } else {
                            c0520a = new C0520a(this, continuation);
                        }
                    }
                    Object obj2 = c0520a.f60424a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = c0520a.f60426c;
                    if (i11 == 0) {
                        ResultKt.n(obj2);
                        j5<T1, T2> j5Var = this.f60422a;
                        int i12 = this.f60423b;
                        c0520a.f60426c = 1;
                        if (j5Var.a(i12, obj, c0520a) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj2);
                        return Unit.f107790a;
                    }
                    ResultKt.n(obj2);
                    c0520a.f60426c = 2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0518a(kotlinx.coroutines.flow.i<? extends Object> iVar, AtomicInteger atomicInteger, b5<R> b5Var, j5<T1, T2> j5Var, int i10, Continuation<? super C0518a> continuation) {
                super(2, continuation);
                this.f60417b = iVar;
                this.f60418c = atomicInteger;
                this.f60419d = b5Var;
                this.f60420e = j5Var;
                this.f60421f = i10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0518a(this.f60417b, this.f60418c, this.f60419d, this.f60420e, this.f60421f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AtomicInteger atomicInteger;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f60416a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.flow.i<Object> iVar = this.f60417b;
                        C0519a c0519a = new C0519a(this.f60420e, this.f60421f);
                        this.f60416a = 1;
                        if (iVar.collect(c0519a, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        m0.a.a(this.f60419d, null, 1, null);
                    }
                    return Unit.f107790a;
                } finally {
                    if (this.f60418c.decrementAndGet() == 0) {
                        m0.a.a(this.f60419d, null, 1, null);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0518a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
        public static final class b implements Function0<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.a0 f60427a;

            public b(kotlinx.coroutines.a0 a0Var) {
                this.f60427a = a0Var;
            }

            public final void d() {
                m2.a.b(this.f60427a, null, 1, null);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T1, T2] */
        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n"}, d2 = {"T1", "T2", "t1", "t2", "Landroidx/paging/s;", "updateFrom", "", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1", f = "FlowExt.kt", i = {}, l = {126, 126}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class c<T1, T2> extends SuspendLambda implements Function4<T1, T2, s, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60428a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60429b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f60430c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            /* synthetic */ Object f60431d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b5<R> f60432e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Function4<T1, T2, s, Continuation<? super R>, Object> f60433f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(b5<R> b5Var, Function4<? super T1, ? super T2, ? super s, ? super Continuation<? super R>, ? extends Object> function4, Continuation<? super c> continuation) {
                super(4, continuation);
                this.f60432e = b5Var;
                this.f60433f = function4;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.n0$a$c<T1, T2> for r8v1 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r8.f60428a
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L21
                    if (r1 == r4) goto L19
                    if (r1 != r3) goto L11
                    kotlin.ResultKt.n(r9)
                    goto L49
                L11:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L19:
                    java.lang.Object r1 = r8.f60429b
                    androidx.paging.b5 r1 = (androidx.paging.b5) r1
                    kotlin.ResultKt.n(r9)
                    goto L3e
                L21:
                    kotlin.ResultKt.n(r9)
                    java.lang.Object r9 = r8.f60429b
                    java.lang.Object r1 = r8.f60430c
                    java.lang.Object r5 = r8.f60431d
                    androidx.paging.s r5 = (androidx.paging.s) r5
                    androidx.paging.b5<R> r6 = r8.f60432e
                    kotlin.jvm.functions.Function4<T1, T2, androidx.paging.s, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r7 = r8.f60433f
                    r8.f60429b = r6
                    r8.f60430c = r2
                    r8.f60428a = r4
                    java.lang.Object r9 = r7.H(r9, r1, r5, r8)
                    if (r9 != r0) goto L3d
                    goto L48
                L3d:
                    r1 = r6
                L3e:
                    r8.f60429b = r2
                    r8.f60428a = r3
                    java.lang.Object r9 = r1.r0(r9, r8)
                    if (r9 != r0) goto L49
                L48:
                    return r0
                L49:
                    kotlin.Unit r9 = kotlin.Unit.f107790a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.n0.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object H(T1 t12, T2 t22, s sVar, Continuation<? super Unit> continuation) {
                c cVar = new c(this.f60432e, this.f60433f, continuation);
                cVar.f60429b = t12;
                cVar.f60430c = t22;
                cVar.f60431d = sVar;
                return cVar.invokeSuspend(Unit.f107790a);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.n0$a$c<T1, T2> for r4v1 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            public final java.lang.Object l(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r5 = r4.f60429b
                    java.lang.Object r0 = r4.f60430c
                    java.lang.Object r1 = r4.f60431d
                    androidx.paging.s r1 = (androidx.paging.s) r1
                    androidx.paging.b5<R> r2 = r4.f60432e
                    kotlin.jvm.functions.Function4<T1, T2, androidx.paging.s, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r3 = r4.f60433f
                    java.lang.Object r5 = r3.H(r5, r0, r1, r4)
                    r2.r0(r5, r4)
                    kotlin.Unit r5 = kotlin.Unit.f107790a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.n0.a.c.l(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(kotlinx.coroutines.flow.i<? extends T1> iVar, kotlinx.coroutines.flow.i<? extends T2> iVar2, Function4<? super T1, ? super T2, ? super s, ? super Continuation<? super R>, ? extends Object> function4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60413c = iVar;
            this.f60414d = iVar2;
            this.f60415e = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f60413c, this.f60414d, this.f60415e, continuation);
            aVar.f60412b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i10 = 0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f60411a;
            if (i11 == 0) {
                ResultKt.n(obj);
                b5 b5Var = (b5) this.f60412b;
                AtomicInteger atomicInteger = new AtomicInteger(2);
                j5 j5Var = new j5(new c(b5Var, this.f60415e, null));
                kotlinx.coroutines.a0 a0VarC = kotlinx.coroutines.q2.c(null, 1, null);
                kotlinx.coroutines.flow.i[] iVarArr = {this.f60413c, this.f60414d};
                int i12 = 0;
                while (i10 < 2) {
                    b5 b5Var2 = b5Var;
                    b5Var = b5Var2;
                    kotlinx.coroutines.k.f(b5Var, a0VarC, null, new C0518a(iVarArr[i10], atomicInteger, b5Var2, j5Var, i12, null), 2, null);
                    i10++;
                    atomicInteger = atomicInteger;
                    i12++;
                    j5Var = j5Var;
                }
                b bVar = new b(a0VarC);
                this.f60411a = 1;
                if (b5Var.l0(bVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b5<R> b5Var, Continuation<? super Unit> continuation) {
            return ((a) create(b5Var, continuation)).invokeSuspend(Unit.f107790a);
        }

        public final Object l(Object obj) {
            b5 b5Var = (b5) this.f60412b;
            AtomicInteger atomicInteger = new AtomicInteger(2);
            j5 j5Var = new j5(new c(b5Var, this.f60415e, null));
            kotlinx.coroutines.a0 a0VarC = kotlinx.coroutines.q2.c(null, 1, null);
            int i10 = 0;
            kotlinx.coroutines.flow.i[] iVarArr = {this.f60413c, this.f60414d};
            int i11 = 0;
            while (i11 < 2) {
                b5 b5Var2 = b5Var;
                b5Var = b5Var2;
                AtomicInteger atomicInteger2 = atomicInteger;
                kotlinx.coroutines.a0 a0Var = a0VarC;
                kotlinx.coroutines.k.f(b5Var, a0Var, null, new C0518a(iVarArr[i11], atomicInteger, b5Var2, j5Var, Integer.valueOf(i10).intValue(), null), 2, null);
                Unit unit = Unit.f107790a;
                i11++;
                a0VarC = a0Var;
                atomicInteger = atomicInteger2;
                i10++;
                j5Var = j5Var;
            }
            b5Var.l0(new b(a0VarC), this);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/j;", "it", "", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleFlatMapLatest$1", f = "FlowExt.kt", i = {}, l = {org.objectweb.asm.w.f117759y1, org.objectweb.asm.w.f117759y1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$simpleFlatMapLatest$1\n*L\n1#1,208:1\n*E\n"})
    public static final class b<R, T> extends SuspendLambda implements Function3<kotlinx.coroutines.flow.j<? super R>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f60436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super kotlinx.coroutines.flow.i<? extends R>>, Object> f60437d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super T, ? super Continuation<? super kotlinx.coroutines.flow.i<? extends R>>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(3, continuation);
            this.f60437d = function2;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.n0$b<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.f60434a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.n(r6)
                goto L45
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L18:
                java.lang.Object r1 = r5.f60435b
                kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.j) r1
                kotlin.ResultKt.n(r6)
                goto L37
            L20:
                kotlin.ResultKt.n(r6)
                java.lang.Object r6 = r5.f60435b
                r1 = r6
                kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.j) r1
                java.lang.Object r6 = r5.f60436c
                kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.i<? extends R>>, java.lang.Object> r4 = r5.f60437d
                r5.f60435b = r1
                r5.f60434a = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L37
                goto L44
            L37:
                kotlinx.coroutines.flow.i r6 = (kotlinx.coroutines.flow.i) r6
                r3 = 0
                r5.f60435b = r3
                r5.f60434a = r2
                java.lang.Object r6 = kotlinx.coroutines.flow.k.m0(r1, r6, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                kotlin.Unit r6 = kotlin.Unit.f107790a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.n0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(kotlinx.coroutines.flow.j<? super R> jVar, T t10, Continuation<? super Unit> continuation) {
            b bVar = new b(this.f60437d, continuation);
            bVar.f60435b = jVar;
            bVar.f60436c = t10;
            return bVar.invokeSuspend(Unit.f107790a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.n0$b<R, T> for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object l(java.lang.Object r3) {
            /*
                r2 = this;
                java.lang.Object r3 = r2.f60435b
                kotlinx.coroutines.flow.j r3 = (kotlinx.coroutines.flow.j) r3
                java.lang.Object r0 = r2.f60436c
                kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.i<? extends R>>, java.lang.Object> r1 = r2.f60437d
                java.lang.Object r0 = r1.invoke(r0, r2)
                kotlinx.coroutines.flow.i r0 = (kotlinx.coroutines.flow.i) r0
                kotlinx.coroutines.flow.k.m0(r3, r0, r2)
                kotlin.Unit r3 = kotlin.Unit.f107790a
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.n0.b.l(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/j;", "it", "", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleMapLatest$1", f = "FlowExt.kt", i = {}, l = {org.objectweb.asm.w.D1, org.objectweb.asm.w.D1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$simpleMapLatest$1\n*L\n1#1,208:1\n*E\n"})
    public static final class c<R, T> extends SuspendLambda implements Function3<kotlinx.coroutines.flow.j<? super R>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f60440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super R>, Object> f60441d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f60441d = function2;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.n0$c<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.f60438a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.n(r6)
                goto L43
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L18:
                java.lang.Object r1 = r5.f60439b
                kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.j) r1
                kotlin.ResultKt.n(r6)
                goto L37
            L20:
                kotlin.ResultKt.n(r6)
                java.lang.Object r6 = r5.f60439b
                r1 = r6
                kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.j) r1
                java.lang.Object r6 = r5.f60440c
                kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r4 = r5.f60441d
                r5.f60439b = r1
                r5.f60438a = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L37
                goto L42
            L37:
                r3 = 0
                r5.f60439b = r3
                r5.f60438a = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L43
            L42:
                return r0
            L43:
                kotlin.Unit r6 = kotlin.Unit.f107790a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.n0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(kotlinx.coroutines.flow.j<? super R> jVar, T t10, Continuation<? super Unit> continuation) {
            c cVar = new c(this.f60441d, continuation);
            cVar.f60439b = jVar;
            cVar.f60440c = t10;
            return cVar.invokeSuspend(Unit.f107790a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.n0$c<R, T> for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object l(java.lang.Object r3) {
            /*
                r2 = this;
                java.lang.Object r3 = r2.f60439b
                kotlinx.coroutines.flow.j r3 = (kotlinx.coroutines.flow.j) r3
                java.lang.Object r0 = r2.f60440c
                kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r1 = r2.f60441d
                java.lang.Object r0 = r1.invoke(r0, r2)
                r3.emit(r0, r2)
                kotlin.Unit r3 = kotlin.Unit.f107790a
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.n0.c.l(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/flow/j;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1", f = "FlowExt.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d<T> extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T> f60444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> f60445d;

        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<Object> f60446a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> f60447b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j<T> f60448c;

            /* JADX INFO: renamed from: androidx.paging.n0$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1$1", f = "FlowExt.kt", i = {}, l = {org.objectweb.asm.d0.f117360p, org.objectweb.asm.d0.f117362r}, m = "emit", n = {}, s = {}, v = 1)
            static final class C0521a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f60449a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f60450b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a<T> f60451c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f60452d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0521a(a<? super T> aVar, Continuation<? super C0521a> continuation) {
                    super(continuation);
                    this.f60451c = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60450b = obj;
                    this.f60452d |= Integer.MIN_VALUE;
                    return this.f60451c.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Ref.ObjectRef<Object> objectRef, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, kotlinx.coroutines.flow.j<? super T> jVar) {
                this.f60446a = objectRef;
                this.f60447b = function3;
                this.f60448c = jVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
            
                if (r8.emit(r9, r0) != r1) goto L27;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) {
                C0521a c0521a;
                Ref.ObjectRef<Object> objectRef;
                Ref.ObjectRef<Object> objectRef2;
                if (continuation instanceof C0521a) {
                    c0521a = (C0521a) continuation;
                    int i10 = c0521a.f60452d;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0521a.f60452d = i10 - Integer.MIN_VALUE;
                    } else {
                        c0521a = new C0521a(this, continuation);
                    }
                }
                Object obj = c0521a.f60450b;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0521a.f60452d;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    objectRef = this.f60446a;
                    if (objectRef.f108336a == n0.f60410a) {
                        objectRef.f108336a = t10;
                        kotlinx.coroutines.flow.j<T> jVar = this.f60448c;
                        T t11 = this.f60446a.f108336a;
                        c0521a.f60449a = null;
                        c0521a.f60452d = 2;
                    } else {
                        Function3<T, T, Continuation<? super T>, Object> function3 = this.f60447b;
                        T t12 = this.f60446a.f108336a;
                        c0521a.f60449a = objectRef;
                        c0521a.f60452d = 1;
                        Object objR = function3.r(t12, t10, c0521a);
                        if (objR != coroutineSingletons) {
                            obj = objR;
                            objectRef2 = objectRef;
                        }
                    }
                    return coroutineSingletons;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                objectRef2 = (Ref.ObjectRef) c0521a.f60449a;
                ResultKt.n(obj);
                Object obj2 = obj;
                objectRef = objectRef2;
                t10 = (T) obj2;
                objectRef.f108336a = t10;
                kotlinx.coroutines.flow.j<T> jVar2 = this.f60448c;
                T t112 = this.f60446a.f108336a;
                c0521a.f60449a = null;
                c0521a.f60452d = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(kotlinx.coroutines.flow.i<? extends T> iVar, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f60444c = iVar;
            this.f60445d = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f60444c, this.f60445d, continuation);
            dVar.f60443b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60442a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) this.f60443b;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.f108336a = (T) n0.f60410a;
                kotlinx.coroutines.flow.i<T> iVar = this.f60444c;
                a aVar = new a(objectRef, this.f60445d, jVar);
                this.f60442a = 1;
                if (iVar.collect(aVar, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.flow.j<? super T> jVar, Continuation<? super Unit> continuation) {
            return ((d) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/flow/j;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleScan$1", f = "FlowExt.kt", i = {0, 0}, l = {51, 52}, m = "invokeSuspend", n = {"$this$flow", "accumulator"}, s = {"L$0", "L$1"}, v = 1)
    static final class e<R> extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super R>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f60454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f60455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ R f60456d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T> f60457e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> f60458f;

        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<R> f60459a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> f60460b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j<R> f60461c;

            /* JADX INFO: renamed from: androidx.paging.n0$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleScan$1$1", f = "FlowExt.kt", i = {}, l = {53, 54}, m = "emit", n = {}, s = {}, v = 1)
            static final class C0522a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f60462a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f60463b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a<T> f60464c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f60465d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0522a(a<? super T> aVar, Continuation<? super C0522a> continuation) {
                    super(continuation);
                    this.f60464c = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60463b = obj;
                    this.f60465d |= Integer.MIN_VALUE;
                    return this.f60464c.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Ref.ObjectRef<R> objectRef, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, kotlinx.coroutines.flow.j<? super R> jVar) {
                this.f60459a = objectRef;
                this.f60460b = function3;
                this.f60461c = jVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
            
                if (r8.emit(r9, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) {
                C0522a c0522a;
                Ref.ObjectRef<R> objectRef;
                if (continuation instanceof C0522a) {
                    c0522a = (C0522a) continuation;
                    int i10 = c0522a.f60465d;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0522a.f60465d = i10 - Integer.MIN_VALUE;
                    } else {
                        c0522a = new C0522a(this, continuation);
                    }
                }
                Object obj = c0522a.f60463b;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0522a.f60465d;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    Ref.ObjectRef<R> objectRef2 = this.f60459a;
                    Function3<R, T, Continuation<? super R>, Object> function3 = this.f60460b;
                    R r10 = objectRef2.f108336a;
                    c0522a.f60462a = objectRef2;
                    c0522a.f60465d = 1;
                    Object objR = function3.r(r10, t10, c0522a);
                    if (objR != coroutineSingletons) {
                        obj = (T) objR;
                        objectRef = objectRef2;
                    }
                    return coroutineSingletons;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                objectRef = (Ref.ObjectRef) c0522a.f60462a;
                ResultKt.n(obj);
                objectRef.f108336a = (T) obj;
                kotlinx.coroutines.flow.j<R> jVar = this.f60461c;
                R r11 = this.f60459a.f108336a;
                c0522a.f60462a = null;
                c0522a.f60465d = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(R r10, kotlinx.coroutines.flow.i<? extends T> iVar, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f60456d = r10;
            this.f60457e = iVar;
            this.f60458f = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f60456d, this.f60457e, this.f60458f, continuation);
            eVar.f60455c = obj;
            return eVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to androidx.paging.n0$e<R> for r6v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r6.f60454b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.n(r7)
                goto L59
            L10:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L18:
                java.lang.Object r1 = r6.f60453a
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r3 = r6.f60455c
                kotlinx.coroutines.flow.j r3 = (kotlinx.coroutines.flow.j) r3
                kotlin.ResultKt.n(r7)
                goto L42
            L24:
                kotlin.ResultKt.n(r7)
                java.lang.Object r7 = r6.f60455c
                kotlinx.coroutines.flow.j r7 = (kotlinx.coroutines.flow.j) r7
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                R r4 = r6.f60456d
                r1.f108336a = r4
                r6.f60455c = r7
                r6.f60453a = r1
                r6.f60454b = r3
                java.lang.Object r3 = r7.emit(r4, r6)
                if (r3 != r0) goto L41
                goto L58
            L41:
                r3 = r7
            L42:
                kotlinx.coroutines.flow.i<T> r7 = r6.f60457e
                androidx.paging.n0$e$a r4 = new androidx.paging.n0$e$a
                kotlin.jvm.functions.Function3<R, T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r5 = r6.f60458f
                r4.<init>(r1, r5, r3)
                r1 = 0
                r6.f60455c = r1
                r6.f60453a = r1
                r6.f60454b = r2
                java.lang.Object r7 = r7.collect(r4, r6)
                if (r7 != r0) goto L59
            L58:
                return r0
            L59:
                kotlin.Unit r7 = kotlin.Unit.f107790a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.n0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super R> jVar, Continuation<? super Unit> continuation) {
            return ((e) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Landroidx/paging/b5;", "", "<anonymous>", "(Landroidx/paging/b5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1", f = "FlowExt.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f<R> extends SuspendLambda implements Function2<b5<R>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T> f60468c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<kotlinx.coroutines.flow.j<? super R>, T, Continuation<? super Unit>, Object> f60469d;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n"}, d2 = {"<anonymous>", "", "T", "value"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1$1", f = "FlowExt.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a<T> extends SuspendLambda implements Function2<T, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60470a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60471b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function3<kotlinx.coroutines.flow.j<? super R>, T, Continuation<? super Unit>, Object> f60472c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ r<R> f60473d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super kotlinx.coroutines.flow.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, r<R> rVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60472c = function3;
                this.f60473d = rVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f60472c, this.f60473d, continuation);
                aVar.f60471b = obj;
                return aVar;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.n0$f$a<T> for r4v1 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r4.f60470a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    kotlin.ResultKt.n(r5)
                    goto L27
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L15:
                    kotlin.ResultKt.n(r5)
                    java.lang.Object r5 = r4.f60471b
                    kotlin.jvm.functions.Function3<kotlinx.coroutines.flow.j<? super R>, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.f60472c
                    androidx.paging.r<R> r3 = r4.f60473d
                    r4.f60470a = r2
                    java.lang.Object r5 = r1.r(r3, r5, r4)
                    if (r5 != r0) goto L27
                    return r0
                L27:
                    kotlin.Unit r5 = kotlin.Unit.f107790a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.n0.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t10, Continuation<? super Unit> continuation) {
                return ((a) create(t10, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(kotlinx.coroutines.flow.i<? extends T> iVar, Function3<? super kotlinx.coroutines.flow.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f60468c = iVar;
            this.f60469d = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f60468c, this.f60469d, continuation);
            fVar.f60467b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60466a;
            if (i10 == 0) {
                ResultKt.n(obj);
                b5 b5Var = (b5) this.f60467b;
                kotlinx.coroutines.flow.i<T> iVar = this.f60468c;
                a aVar = new a(this.f60469d, new r(b5Var), null);
                this.f60466a = 1;
                if (kotlinx.coroutines.flow.k.A(iVar, aVar, this) == coroutineSingletons) {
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
        public final Object invoke(b5<R> b5Var, Continuation<? super Unit> continuation) {
            return ((f) create(b5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.m
    public static final <T1, T2, R> Object b(@qd.l kotlinx.coroutines.flow.i<? extends T1> iVar, @qd.l kotlinx.coroutines.flow.i<? extends T2> iVar2, @qd.l Function4<? super T1, ? super T2, ? super s, ? super Continuation<? super R>, ? extends Object> function4, @qd.l Continuation<? super kotlinx.coroutines.flow.i<? extends R>> continuation) {
        return a5.a(new a(iVar, iVar2, function4, null));
    }

    private static final <T1, T2, R> Object c(kotlinx.coroutines.flow.i<? extends T1> iVar, kotlinx.coroutines.flow.i<? extends T2> iVar2, Function4<? super T1, ? super T2, ? super s, ? super Continuation<? super R>, ? extends Object> function4, Continuation<? super kotlinx.coroutines.flow.i<? extends R>> continuation) {
        return a5.a(new a(iVar, iVar2, function4, null));
    }

    @qd.l
    public static final <T, R> kotlinx.coroutines.flow.i<R> d(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super kotlinx.coroutines.flow.i<? extends R>>, ? extends Object> transform) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(transform, "transform");
        return h(iVar, new b(transform, null));
    }

    @qd.l
    public static final <T, R> kotlinx.coroutines.flow.i<R> e(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(transform, "transform");
        return h(iVar, new c(transform, null));
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> f(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> operation) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(operation, "operation");
        return kotlinx.coroutines.flow.k.I0(new d(iVar, operation, null));
    }

    @qd.l
    public static final <T, R> kotlinx.coroutines.flow.i<R> g(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, R r10, @qd.l Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> operation) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(operation, "operation");
        return kotlinx.coroutines.flow.k.I0(new e(r10, iVar, operation, null));
    }

    @qd.l
    public static final <T, R> kotlinx.coroutines.flow.i<R> h(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function3<? super kotlinx.coroutines.flow.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> transform) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(transform, "transform");
        return a5.a(new f(iVar, transform, null));
    }
}
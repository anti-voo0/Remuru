package kotlinx.coroutines.flow.internal;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.h0;
import kotlinx.coroutines.channels.j0;
import kotlinx.coroutines.channels.l0;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.internal.g1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import org.objectweb.asm.d0;

/* JADX INFO: compiled from: Combine.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008f\u0001\u0010\u000e\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00032\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010\u00030\u000629\u0010\r\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\fH\u0081@¢\u0006\u0004\b\u000e\u0010\u000f\u001am\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0011\"\u0004\b\u0002\u0010\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042(\u0010\r\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015*\u001c\b\u0002\u0010\u0017\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00162\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0016¨\u0006\u0018"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/j;", "", "Lkotlinx/coroutines/flow/i;", "flows", "Lkotlin/Function0;", "arrayFactory", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "transform", "a", "(Lkotlinx/coroutines/flow/j;[Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T1", "T2", "flow", "flow2", "b", "(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;", "Lkotlin/collections/IndexedValue;", "Update", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCombine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,140:1\n105#2:141\n*S KotlinDebug\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n*L\n83#1:141\n*E\n"})
public final class k {

    /* JADX INFO: compiled from: Combine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {51, d0.f117365u, 76}, m = "invokeSuspend", n = {"latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch", "latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch", "latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109881d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109882e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f109883f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T>[] f109884g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0<T[]> f109885h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function3<kotlinx.coroutines.flow.j<? super R>, T[], Continuation<? super Unit>, Object> f109886i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j<R> f109887j;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Combine.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
        static final class C1177a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f109888a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i<T>[] f109889b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f109890c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AtomicInteger f109891d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.channels.p<IndexedValue<Object>> f109892e;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.k$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Combine.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C1178a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.channels.p<IndexedValue<Object>> f109893a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ int f109894b;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.k$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Combine.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", f = "Combine.kt", i = {}, l = {29, 30}, m = "emit", n = {}, s = {})
                static final class C1179a extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f109895a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C1178a<T> f109896b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f109897c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C1179a(C1178a<? super T> c1178a, Continuation<? super C1179a> continuation) {
                        super(continuation);
                        this.f109896b = c1178a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f109895a = obj;
                        this.f109897c |= Integer.MIN_VALUE;
                        return this.f109896b.emit(null, this);
                    }
                }

                C1178a(kotlinx.coroutines.channels.p<IndexedValue<Object>> pVar, int i10) {
                    this.f109893a = pVar;
                    this.f109894b = i10;
                }

                /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
                
                    if (kotlinx.coroutines.c4.a(r0) == r1) goto L21;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                    C1179a c1179a;
                    if (continuation instanceof C1179a) {
                        c1179a = (C1179a) continuation;
                        int i10 = c1179a.f109897c;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1179a.f109897c = i10 - Integer.MIN_VALUE;
                        } else {
                            c1179a = new C1179a(this, continuation);
                        }
                    }
                    Object obj = c1179a.f109895a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = c1179a.f109897c;
                    if (i11 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.channels.p<IndexedValue<Object>> pVar = this.f109893a;
                        IndexedValue indexedValue = new IndexedValue(this.f109894b, t10);
                        c1179a.f109897c = 1;
                        if (pVar.r0(indexedValue, c1179a) != coroutineSingletons) {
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
                    ResultKt.n(obj);
                    c1179a.f109897c = 2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1177a(kotlinx.coroutines.flow.i<? extends T>[] iVarArr, int i10, AtomicInteger atomicInteger, kotlinx.coroutines.channels.p<IndexedValue<Object>> pVar, Continuation<? super C1177a> continuation) {
                super(2, continuation);
                this.f109889b = iVarArr;
                this.f109890c = i10;
                this.f109891d = atomicInteger;
                this.f109892e = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1177a(this.f109889b, this.f109890c, this.f109891d, this.f109892e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                AtomicInteger atomicInteger;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f109888a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.flow.i[] iVarArr = this.f109889b;
                        int i11 = this.f109890c;
                        kotlinx.coroutines.flow.i iVar = iVarArr[i11];
                        C1178a c1178a = new C1178a(this.f109892e, i11);
                        this.f109888a = 1;
                        if (iVar.collect(c1178a, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        m0.a.a(this.f109892e, null, 1, null);
                    }
                    return Unit.f107790a;
                } finally {
                    if (this.f109891d.decrementAndGet() == 0) {
                        m0.a.a(this.f109892e, null, 1, null);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C1177a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.flow.i<? extends T>[] iVarArr, Function0<T[]> function0, Function3<? super kotlinx.coroutines.flow.j<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> function3, kotlinx.coroutines.flow.j<? super R> jVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f109884g = iVarArr;
            this.f109885h = function0;
            this.f109886i = function3;
            this.f109887j = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f109884g, this.f109885h, this.f109886i, this.f109887j, continuation);
            aVar.f109883f = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0104, code lost:
        
            if (r10.r(r11, r9, r21) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0124, code lost:
        
            if (r11.r(r12, r10, r21) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0127, code lost:
        
            if (r6 != 0) goto L44;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00bf A[LOOP:0: B:28:0x00bf->B:47:?, LOOP_START, PHI: r6 r10
          0x00bf: PHI (r6v4 int) = (r6v3 int), (r6v5 int) binds: [B:25:0x00ba, B:47:?] A[DONT_GENERATE, DONT_INLINE]
          0x00bf: PHI (r10v5 kotlin.collections.IndexedValue) = (r10v4 kotlin.collections.IndexedValue), (r10v12 kotlin.collections.IndexedValue) binds: [B:25:0x00ba, B:47:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00e6  */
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
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0104 -> B:44:0x0127). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0124 -> B:44:0x0127). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            int length;
            int i10;
            byte[] bArr;
            Object[] objArr;
            kotlinx.coroutines.channels.p pVar;
            Object objF;
            Object[] objArr2;
            byte[] bArr2;
            int i11;
            int i12;
            IndexedValue indexedValue;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i13 = this.f109882e;
            if (i13 == 0) {
                ResultKt.n(obj);
                r0 r0Var = (r0) this.f109883f;
                length = this.f109884g.length;
                if (length == 0) {
                    return Unit.f107790a;
                }
                Object[] objArr3 = new Object[length];
                ArraysKt.V1(objArr3, s.f109951b, 0, 0, 6, null);
                kotlinx.coroutines.channels.p pVarD = kotlinx.coroutines.channels.s.d(length, null, null, 6, null);
                AtomicInteger atomicInteger = new AtomicInteger(length);
                i10 = 0;
                int i14 = 0;
                while (i14 < length) {
                    AtomicInteger atomicInteger2 = atomicInteger;
                    kotlinx.coroutines.k.f(r0Var, null, null, new C1177a(this.f109884g, i14, atomicInteger2, pVarD, null), 3, null);
                    i14++;
                    atomicInteger = atomicInteger2;
                }
                bArr = new byte[length];
                objArr = objArr3;
                pVar = pVarD;
                byte b10 = (byte) (i10 + 1);
                this.f109883f = objArr;
                this.f109878a = pVar;
                this.f109879b = bArr;
                this.f109880c = length;
                this.f109881d = b10;
                this.f109882e = 1;
                objF = pVar.F(this);
                if (objF != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i13 != 1) {
                if (i13 != 2 && i13 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i12 = this.f109881d;
                i11 = this.f109880c;
                bArr2 = (byte[]) this.f109879b;
                pVar = (kotlinx.coroutines.channels.p) this.f109878a;
                objArr2 = (Object[]) this.f109883f;
                ResultKt.n(obj);
                i10 = i12;
                length = i11;
                bArr = bArr2;
                objArr = objArr2;
                byte b102 = (byte) (i10 + 1);
                this.f109883f = objArr;
                this.f109878a = pVar;
                this.f109879b = bArr;
                this.f109880c = length;
                this.f109881d = b102;
                this.f109882e = 1;
                objF = pVar.F(this);
                if (objF != coroutineSingletons) {
                    byte[] bArr3 = bArr;
                    i11 = length;
                    i12 = b102;
                    objArr2 = objArr;
                    bArr2 = bArr3;
                    indexedValue = (IndexedValue) kotlinx.coroutines.channels.t.h(objF);
                    if (indexedValue != null) {
                        return Unit.f107790a;
                    }
                    while (true) {
                        int iE = indexedValue.e();
                        Object obj2 = objArr2[iE];
                        objArr2[iE] = indexedValue.f();
                        if (obj2 == s.f109951b) {
                            i11--;
                        }
                        if (bArr2[iE] != i12) {
                            bArr2[iE] = (byte) i12;
                            indexedValue = (IndexedValue) kotlinx.coroutines.channels.t.h(pVar.B());
                            if (indexedValue == null) {
                                if (i11 == 0) {
                                }
                            }
                        } else if (i11 == 0) {
                            Object[] objArr4 = (Object[]) this.f109885h.invoke();
                            if (objArr4 == null) {
                                Function3<kotlinx.coroutines.flow.j<? super R>, T[], Continuation<? super Unit>, Object> function3 = this.f109886i;
                                Object obj3 = this.f109887j;
                                this.f109883f = objArr2;
                                this.f109878a = pVar;
                                this.f109879b = bArr2;
                                this.f109880c = i11;
                                this.f109881d = i12;
                                this.f109882e = 2;
                            } else {
                                ArraysKt.K0(objArr2, objArr4, 0, 0, 0, 14, null);
                                Function3<kotlinx.coroutines.flow.j<? super R>, T[], Continuation<? super Unit>, Object> function32 = this.f109886i;
                                Object obj4 = this.f109887j;
                                this.f109883f = objArr2;
                                this.f109878a = pVar;
                                this.f109879b = bArr2;
                                this.f109880c = i11;
                                this.f109881d = i12;
                                this.f109882e = 3;
                            }
                        }
                        byte b1022 = (byte) (i10 + 1);
                        this.f109883f = objArr;
                        this.f109878a = pVar;
                        this.f109879b = bArr;
                        this.f109880c = length;
                        this.f109881d = b1022;
                        this.f109882e = 1;
                        objF = pVar.F(this);
                        if (objF != coroutineSingletons) {
                        }
                    }
                }
                return coroutineSingletons;
            }
            i12 = this.f109881d;
            i11 = this.f109880c;
            bArr2 = (byte[]) this.f109879b;
            pVar = (kotlinx.coroutines.channels.p) this.f109878a;
            objArr2 = (Object[]) this.f109883f;
            ResultKt.n(obj);
            objF = ((kotlinx.coroutines.channels.t) obj).o();
            indexedValue = (IndexedValue) kotlinx.coroutines.channels.t.h(objF);
            if (indexedValue != null) {
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n*L\n1#1,108:1\n84#2:109\n139#2:110\n*E\n"})
    public static final class b<R> implements kotlinx.coroutines.flow.i<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3 f109900c;

        public b(kotlinx.coroutines.flow.i iVar, kotlinx.coroutines.flow.i iVar2, Function3 function3) {
            this.f109898a = iVar;
            this.f109899b = iVar2;
            this.f109900c = function3;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super R> jVar, Continuation<? super Unit> continuation) {
            Object objG = s0.g(new c(this.f109898a, this.f109899b, jVar, this.f109900c, null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Combine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", i = {0, 0}, l = {org.objectweb.asm.w.f117685j2}, m = "invokeSuspend", n = {"second", "collectJob"}, s = {"L$0", "L$1"})
    static final class c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f109902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f109903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T2> f109904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T1> f109905e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j<R> f109906f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<T1, T2, Continuation<? super R>, Object> f109907g;

        /* JADX INFO: compiled from: Combine.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.a0 f109908a;

            a(kotlinx.coroutines.a0 a0Var) {
                this.f109908a = a0Var;
            }

            public final void d(Throwable th) {
                if (this.f109908a.isActive()) {
                    this.f109908a.d(new AbortFlowException(this.f109908a));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                d(th);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: Combine.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", f = "Combine.kt", i = {}, l = {org.objectweb.asm.w.f117690k2}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f109909a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i<T1> f109910b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ CoroutineContext f109911c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Object f109912d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ l0<Object> f109913e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j<R> f109914f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function3<T1, T2, Continuation<? super R>, Object> f109915g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.a0 f109916h;

            /* JADX INFO: compiled from: Combine.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ CoroutineContext f109917a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Object f109918b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ l0<Object> f109919c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.flow.j<R> f109920d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ Function3<T1, T2, Continuation<? super R>, Object> f109921e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.a0 f109922f;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.k$c$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Combine.kt */
                @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", f = "Combine.kt", i = {}, l = {126, 129, 129}, m = "invokeSuspend", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nCombine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,140:1\n516#2:141\n14#3:142\n*S KotlinDebug\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n*L\n126#1:141\n129#1:142\n*E\n"})
                static final class C1180a extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    Object f109923a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f109924b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ l0<Object> f109925c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ kotlinx.coroutines.flow.j<R> f109926d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    final /* synthetic */ Function3<T1, T2, Continuation<? super R>, Object> f109927e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    final /* synthetic */ T1 f109928f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    final /* synthetic */ kotlinx.coroutines.a0 f109929g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C1180a(l0<? extends Object> l0Var, kotlinx.coroutines.flow.j<? super R> jVar, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3, T1 t12, kotlinx.coroutines.a0 a0Var, Continuation<? super C1180a> continuation) {
                        super(2, continuation);
                        this.f109925c = l0Var;
                        this.f109926d = jVar;
                        this.f109927e = function3;
                        this.f109928f = t12;
                        this.f109929g = a0Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C1180a(this.f109925c, this.f109926d, this.f109927e, this.f109928f, this.f109929g, continuation);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:28:0x006c, code lost:
                    
                        if (r1.emit(r9, r8) != r0) goto L30;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [kotlinx.coroutines.flow.j] */
                    /* JADX WARN: Type inference failed for: r1v6 */
                    /* JADX WARN: Type inference failed for: r1v7 */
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
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Object objF;
                        ?? r12;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f109924b;
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            l0<Object> l0Var = this.f109925c;
                            this.f109924b = 1;
                            objF = l0Var.F(this);
                            if (objF != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        if (i10 == 1) {
                            ResultKt.n(obj);
                            objF = ((kotlinx.coroutines.channels.t) obj).o();
                        } else {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.n(obj);
                                return Unit.f107790a;
                            }
                            kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) this.f109923a;
                            ResultKt.n(obj);
                            r12 = jVar;
                            this.f109923a = null;
                            this.f109924b = 3;
                        }
                        kotlinx.coroutines.a0 a0Var = this.f109929g;
                        if (objF instanceof t.c) {
                            Throwable thF = kotlinx.coroutines.channels.t.f(objF);
                            if (thF == null) {
                                throw new AbortFlowException(a0Var);
                            }
                            throw thF;
                        }
                        Object obj2 = this.f109926d;
                        Function3 function3 = this.f109927e;
                        Object obj3 = this.f109928f;
                        if (objF == s.f109950a) {
                            objF = null;
                        }
                        this.f109923a = obj2;
                        this.f109924b = 2;
                        obj = function3.r(obj3, objF, this);
                        r12 = obj2;
                        if (obj != coroutineSingletons) {
                            this.f109923a = null;
                            this.f109924b = 3;
                        }
                        return coroutineSingletons;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                        return ((C1180a) create(unit, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.k$c$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Combine.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1", f = "Combine.kt", i = {}, l = {125}, m = "emit", n = {}, s = {})
                static final class C1181b extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f109930a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ a<T> f109931b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f109932c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C1181b(a<? super T> aVar, Continuation<? super C1181b> continuation) {
                        super(continuation);
                        this.f109931b = aVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f109930a = obj;
                        this.f109932c |= Integer.MIN_VALUE;
                        return this.f109931b.emit(null, this);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                a(CoroutineContext coroutineContext, Object obj, l0<? extends Object> l0Var, kotlinx.coroutines.flow.j<? super R> jVar, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3, kotlinx.coroutines.a0 a0Var) {
                    this.f109917a = coroutineContext;
                    this.f109918b = obj;
                    this.f109919c = l0Var;
                    this.f109920d = jVar;
                    this.f109921e = function3;
                    this.f109922f = a0Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T1 t12, Continuation<? super Unit> continuation) throws Throwable {
                    C1181b c1181b;
                    if (continuation instanceof C1181b) {
                        c1181b = (C1181b) continuation;
                        int i10 = c1181b.f109932c;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1181b.f109932c = i10 - Integer.MIN_VALUE;
                        } else {
                            c1181b = new C1181b(this, continuation);
                        }
                    }
                    Object obj = c1181b.f109930a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = c1181b.f109932c;
                    if (i11 == 0) {
                        ResultKt.n(obj);
                        CoroutineContext coroutineContext = this.f109917a;
                        Unit unit = Unit.f107790a;
                        Object obj2 = this.f109918b;
                        C1180a c1180a = new C1180a(this.f109919c, this.f109920d, this.f109921e, t12, this.f109922f, null);
                        c1181b.f109932c = 1;
                        if (e.c(coroutineContext, unit, obj2, c1180a, c1181b) == coroutineSingletons) {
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
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(kotlinx.coroutines.flow.i<? extends T1> iVar, CoroutineContext coroutineContext, Object obj, l0<? extends Object> l0Var, kotlinx.coroutines.flow.j<? super R> jVar, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3, kotlinx.coroutines.a0 a0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f109910b = iVar;
                this.f109911c = coroutineContext;
                this.f109912d = obj;
                this.f109913e = l0Var;
                this.f109914f = jVar;
                this.f109915g = function3;
                this.f109916h = a0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f109910b, this.f109911c, this.f109912d, this.f109913e, this.f109914f, this.f109915g, this.f109916h, continuation);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to kotlinx.coroutines.flow.internal.k$c$b for r10v1 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r10.f109909a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    kotlin.ResultKt.n(r11)
                    goto L34
                Ld:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L15:
                    kotlin.ResultKt.n(r11)
                    kotlinx.coroutines.flow.i<T1> r11 = r10.f109910b
                    kotlinx.coroutines.flow.internal.k$c$b$a r3 = new kotlinx.coroutines.flow.internal.k$c$b$a
                    kotlin.coroutines.CoroutineContext r4 = r10.f109911c
                    java.lang.Object r5 = r10.f109912d
                    kotlinx.coroutines.channels.l0<java.lang.Object> r6 = r10.f109913e
                    kotlinx.coroutines.flow.j<R> r7 = r10.f109914f
                    kotlin.jvm.functions.Function3<T1, T2, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r8 = r10.f109915g
                    kotlinx.coroutines.a0 r9 = r10.f109916h
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    r10.f109909a = r2
                    java.lang.Object r11 = r11.collect(r3, r10)
                    if (r11 != r0) goto L34
                    return r0
                L34:
                    kotlin.Unit r11 = kotlin.Unit.f107790a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.k.c.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return ((b) create(unit, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.k$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Combine.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1", f = "Combine.kt", i = {}, l = {org.objectweb.asm.w.f117759y1}, m = "invokeSuspend", n = {}, s = {})
        static final class C1182c extends SuspendLambda implements Function2<j0<? super Object>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f109933a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f109934b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i<T2> f109935c;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.k$c$c$a */
            /* JADX INFO: compiled from: Combine.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ j0<Object> f109936a;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.k$c$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Combine.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1", f = "Combine.kt", i = {}, l = {org.objectweb.asm.w.f117764z1}, m = "emit", n = {}, s = {})
                static final class C1183a extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f109937a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ a<T> f109938b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f109939c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C1183a(a<? super T> aVar, Continuation<? super C1183a> continuation) {
                        super(continuation);
                        this.f109938b = aVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f109937a = obj;
                        this.f109939c |= Integer.MIN_VALUE;
                        return this.f109938b.emit(null, this);
                    }
                }

                a(j0<Object> j0Var) {
                    this.f109936a = j0Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T2 t22, Continuation<? super Unit> continuation) throws Throwable {
                    C1183a c1183a;
                    if (continuation instanceof C1183a) {
                        c1183a = (C1183a) continuation;
                        int i10 = c1183a.f109939c;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1183a.f109939c = i10 - Integer.MIN_VALUE;
                        } else {
                            c1183a = new C1183a(this, continuation);
                        }
                    }
                    Object obj = c1183a.f109937a;
                    Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = c1183a.f109939c;
                    if (i11 == 0) {
                        ResultKt.n(obj);
                        m0 m0VarC = this.f109936a.c();
                        Object obj3 = t22;
                        if (t22 == 0) {
                            obj3 = s.f109950a;
                        }
                        c1183a.f109939c = 1;
                        if (m0VarC.r0(obj3, c1183a) == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1182c(kotlinx.coroutines.flow.i<? extends T2> iVar, Continuation<? super C1182c> continuation) {
                super(2, continuation);
                this.f109935c = iVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1182c c1182c = new C1182c(this.f109935c, continuation);
                c1182c.f109934b = obj;
                return c1182c;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to kotlinx.coroutines.flow.internal.k$c$c for r4v1 'this'  kotlin.coroutines.Continuation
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
                    int r1 = r4.f109933a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    kotlin.ResultKt.n(r5)
                    goto L2c
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L15:
                    kotlin.ResultKt.n(r5)
                    java.lang.Object r5 = r4.f109934b
                    kotlinx.coroutines.channels.j0 r5 = (kotlinx.coroutines.channels.j0) r5
                    kotlinx.coroutines.flow.i<T2> r1 = r4.f109935c
                    kotlinx.coroutines.flow.internal.k$c$c$a r3 = new kotlinx.coroutines.flow.internal.k$c$c$a
                    r3.<init>(r5)
                    r4.f109933a = r2
                    java.lang.Object r5 = r1.collect(r3, r4)
                    if (r5 != r0) goto L2c
                    return r0
                L2c:
                    kotlin.Unit r5 = kotlin.Unit.f107790a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.k.c.C1182c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(j0<Object> j0Var, Continuation<? super Unit> continuation) {
                return ((C1182c) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(kotlinx.coroutines.flow.i<? extends T2> iVar, kotlinx.coroutines.flow.i<? extends T1> iVar2, kotlinx.coroutines.flow.j<? super R> jVar, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f109904d = iVar;
            this.f109905e = iVar2;
            this.f109906f = jVar;
            this.f109907g = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f109904d, this.f109905e, this.f109906f, this.f109907g, continuation);
            cVar.f109903c = obj;
            return cVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00b0 A[Catch: all -> 0x001b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x001b, blocks: (B:6:0x0016, B:35:0x00a8, B:40:0x00b0), top: B:45:0x0016 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.a0 a0VarC;
            l0 l0Var;
            l0 l0Var2;
            CoroutineContext coroutineContextP;
            kotlinx.coroutines.a0 a0Var;
            Unit unit;
            b bVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109902b;
            if (i10 == 0) {
                ResultKt.n(obj);
                r0 r0Var = (r0) this.f109903c;
                l0 l0VarH = h0.h(r0Var, null, 0, new C1182c(this.f109904d, null), 3, null);
                a0VarC = q2.c(null, 1, null);
                ((m0) l0VarH).m(new a(a0VarC));
                try {
                    try {
                        CoroutineContext coroutineContext = r0Var.getCoroutineContext();
                        Object objG = g1.g(coroutineContext);
                        coroutineContextP = r0Var.getCoroutineContext().P(a0VarC);
                        try {
                            unit = Unit.f107790a;
                            bVar = new b(this.f109905e, coroutineContext, objG, l0VarH, this.f109906f, this.f109907g, a0VarC, null);
                            l0Var = l0VarH;
                            a0Var = a0VarC;
                        } catch (AbortFlowException e10) {
                            e = e10;
                            l0Var = l0VarH;
                            a0Var = a0VarC;
                        }
                    } catch (AbortFlowException e11) {
                        e = e11;
                        l0Var = l0VarH;
                    }
                } catch (Throwable th) {
                    th = th;
                    l0Var = l0VarH;
                }
                try {
                    this.f109903c = l0Var;
                    this.f109901a = a0Var;
                    this.f109902b = 1;
                    if (e.d(coroutineContextP, unit, null, bVar, this, 4, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    l0Var2 = l0Var;
                } catch (AbortFlowException e12) {
                    e = e12;
                    a0VarC = a0Var;
                    l0Var2 = l0Var;
                    if (e.f109814a != a0VarC) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    l0Var2 = l0Var;
                    l0.a.b(l0Var2, null, 1, null);
                    throw th;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                a0VarC = (kotlinx.coroutines.a0) this.f109901a;
                l0Var2 = (l0) this.f109903c;
                try {
                    try {
                        ResultKt.n(obj);
                    } catch (AbortFlowException e13) {
                        e = e13;
                        if (e.f109814a != a0VarC) {
                            throw e;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    l0.a.b(l0Var2, null, 1, null);
                    throw th;
                }
            }
            l0.a.b(l0Var2, null, 1, null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.m
    @PublishedApi
    public static final <R, T> Object a(@qd.l kotlinx.coroutines.flow.j<? super R> jVar, @qd.l kotlinx.coroutines.flow.i<? extends T>[] iVarArr, @qd.l Function0<T[]> function0, @qd.l Function3<? super kotlinx.coroutines.flow.j<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> function3, @qd.l Continuation<? super Unit> continuation) {
        Object objA = n.a(new a(iVarArr, function0, function3, jVar, null), continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    @qd.l
    public static final <T1, T2, R> kotlinx.coroutines.flow.i<R> b(@qd.l kotlinx.coroutines.flow.i<? extends T1> iVar, @qd.l kotlinx.coroutines.flow.i<? extends T2> iVar2, @qd.l Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return new b(iVar2, iVar, function3);
    }
}
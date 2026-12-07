package androidx.paging;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PagingDataTransforms.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001ai\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000320\b\u0004\u0010\u0007\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aW\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0007¢\u0006\u0004\b\n\u0010\t\u001a]\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032(\u0010\u0007\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0007¢\u0006\u0004\b\f\u0010\t\u001aM\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\t\u001am\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00028\u0001\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102.\u0010\u0013\u001a*\b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a;\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0019\u0010\u0018\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001a"}, d2 = {"", "T", "R", "Landroidx/paging/d3;", "Lkotlin/Function2;", "Landroidx/paging/b2;", "Lkotlin/coroutines/Continuation;", "transform", "l", "(Landroidx/paging/d3;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;", "k", "", "b", "", "predicate", "a", "Landroidx/paging/g5;", "terminalSeparatorType", "Lkotlin/Function3;", "generator", "i", "(Landroidx/paging/d3;Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;)Landroidx/paging/d3;", "item", "f", "(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/lang/Object;)Landroidx/paging/d3;", "c", "paging-common"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/paging/PagingDataTransforms")
@SourceDebugExtension({"SMAP\nPagingDataTransforms.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,156:1\n33#1,2:162\n35#1,3:169\n33#1,2:172\n35#1,3:179\n33#1,2:182\n35#1,3:189\n49#2:157\n51#2:161\n49#2:164\n51#2:168\n49#2:174\n51#2:178\n49#2:184\n51#2:188\n46#3:158\n51#3:160\n46#3:165\n51#3:167\n46#3:175\n51#3:177\n46#3:185\n51#3:187\n105#4:159\n105#4:166\n105#4:176\n105#4:186\n*S KotlinDebug\n*F\n+ 1 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n*L\n46#1:162,2\n46#1:169,3\n58#1:172,2\n58#1:179,3\n64#1:182,2\n64#1:189,3\n34#1:157\n34#1:161\n46#1:164\n46#1:168\n58#1:174\n58#1:178\n64#1:184\n64#1:188\n34#1:158\n34#1:160\n46#1:165\n46#1:167\n58#1:175\n58#1:177\n64#1:185\n64#1:187\n34#1:159\n46#1:166\n58#1:176\n64#1:186\n*E\n"})
final /* synthetic */ class q3 {

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidx/paging/q3$f", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a implements kotlinx.coroutines.flow.i<b2<Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f60596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f60597b;

        /* JADX INFO: renamed from: androidx.paging.q3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n*L\n1#1,49:1\n50#2:50\n34#3:51\n65#3:52\n*E\n"})
        public static final class C0526a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f60598a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f60599b;

            /* JADX INFO: renamed from: androidx.paging.q3$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransformsKt$filter$$inlined$transform$1$2", f = "PagingDataTransforms.kt", i = {}, l = {52, 50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0527a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f60600a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f60601b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f60602c;

                public C0527a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60600a = obj;
                    this.f60601b |= Integer.MIN_VALUE;
                    return C0526a.this.emit(null, this);
                }
            }

            public C0526a(kotlinx.coroutines.flow.j jVar, Function2 function2) {
                this.f60598a = jVar;
                this.f60599b = function2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C0527a c0527a;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof C0527a) {
                    c0527a = (C0527a) continuation;
                    int i10 = c0527a.f60601b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0527a.f60601b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0527a = new C0527a(continuation);
                    }
                }
                Object obj2 = c0527a.f60600a;
                Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0527a.f60601b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f60598a;
                    Function2 function2 = this.f60599b;
                    c0527a.f60602c = jVar2;
                    c0527a.f60601b = 1;
                    Object objA = ((b2) obj).a(function2, c0527a);
                    if (objA != obj3) {
                        obj2 = objA;
                        jVar = jVar2;
                    }
                    return obj3;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) c0527a.f60602c;
                ResultKt.n(obj2);
                jVar = jVar3;
                c0527a.f60602c = null;
                c0527a.f60601b = 2;
            }
        }

        public a(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f60596a = iVar;
            this.f60597b = function2;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super b2<Object>> jVar, Continuation continuation) {
            Object objCollect = this.f60596a.collect(new C0526a(jVar, this.f60597b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidx/paging/q3$f", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class b implements kotlinx.coroutines.flow.i<b2<Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f60604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f60605b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n*L\n1#1,49:1\n50#2:50\n34#3:51\n58#3:52\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f60606a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f60607b;

            /* JADX INFO: renamed from: androidx.paging.q3$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransformsKt$flatMap$$inlined$transform$1$2", f = "PagingDataTransforms.kt", i = {}, l = {52, 50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0528a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f60608a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f60609b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f60610c;

                public C0528a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60608a = obj;
                    this.f60609b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar, Function2 function2) {
                this.f60606a = jVar;
                this.f60607b = function2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C0528a c0528a;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof C0528a) {
                    c0528a = (C0528a) continuation;
                    int i10 = c0528a.f60609b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0528a.f60609b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0528a = new C0528a(continuation);
                    }
                }
                Object obj2 = c0528a.f60608a;
                Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0528a.f60609b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f60606a;
                    Function2 function2 = this.f60607b;
                    c0528a.f60610c = jVar2;
                    c0528a.f60609b = 1;
                    Object objC = ((b2) obj).c(function2, c0528a);
                    if (objC != obj3) {
                        obj2 = objC;
                        jVar = jVar2;
                    }
                    return obj3;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) c0528a.f60610c;
                ResultKt.n(obj2);
                jVar = jVar3;
                c0528a.f60610c = null;
                c0528a.f60609b = 2;
            }
        }

        public b(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f60604a = iVar;
            this.f60605b = function2;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super b2<Object>> jVar, Continuation continuation) {
            Object objCollect = this.f60604a.collect(new a(jVar, this.f60605b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: PagingDataTransforms.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u0001H\u00012\b\u0010\u0004\u001a\u0004\u0018\u0001H\u0001H\n"}, d2 = {"<anonymous>", "T", "", "<unused var>", "after"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransformsKt$insertFooterItem$1", f = "PagingDataTransforms.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c<T> extends SuspendLambda implements Function3<T, T, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f60613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f60614c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(T t10, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f60614c = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f60612a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            if (this.f60613b == null) {
                return this.f60614c;
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(T t10, T t11, Continuation<? super T> continuation) {
            c cVar = new c(this.f60614c, continuation);
            cVar.f60613b = t11;
            return cVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: PagingDataTransforms.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u0001H\u00012\b\u0010\u0004\u001a\u0004\u0018\u0001H\u0001H\n"}, d2 = {"<anonymous>", "T", "", "before", "<unused var>"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransformsKt$insertHeaderItem$1", f = "PagingDataTransforms.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d<T> extends SuspendLambda implements Function3<T, T, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f60616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f60617c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(T t10, Continuation<? super d> continuation) {
            super(3, continuation);
            this.f60617c = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f60615a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            if (this.f60616b == null) {
                return this.f60617c;
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(T t10, T t11, Continuation<? super T> continuation) {
            d dVar = new d(this.f60617c, continuation);
            dVar.f60616b = t10;
            return dVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidx/paging/q3$f", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class e implements kotlinx.coroutines.flow.i<b2<Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f60618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f60619b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n*L\n1#1,49:1\n50#2:50\n34#3:51\n47#3:52\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f60620a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f60621b;

            /* JADX INFO: renamed from: androidx.paging.q3$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransformsKt$map$$inlined$transform$1$2", f = "PagingDataTransforms.kt", i = {}, l = {52, 50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0529a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f60622a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f60623b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f60624c;

                public C0529a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60622a = obj;
                    this.f60623b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar, Function2 function2) {
                this.f60620a = jVar;
                this.f60621b = function2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C0529a c0529a;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof C0529a) {
                    c0529a = (C0529a) continuation;
                    int i10 = c0529a.f60623b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0529a.f60623b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0529a = new C0529a(continuation);
                    }
                }
                Object obj2 = c0529a.f60622a;
                Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0529a.f60623b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f60620a;
                    Function2 function2 = this.f60621b;
                    c0529a.f60624c = jVar2;
                    c0529a.f60623b = 1;
                    Object objE = ((b2) obj).e(function2, c0529a);
                    if (objE != obj3) {
                        obj2 = objE;
                        jVar = jVar2;
                    }
                    return obj3;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) c0529a.f60624c;
                ResultKt.n(obj2);
                jVar = jVar3;
                c0529a.f60624c = null;
                c0529a.f60623b = 2;
            }
        }

        public e(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f60618a = iVar;
            this.f60619b = function2;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super b2<Object>> jVar, Continuation continuation) {
            Object objCollect = this.f60618a.collect(new a(jVar, this.f60619b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$h", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class f<R> implements kotlinx.coroutines.flow.i<b2<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f60626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f60627b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f60628a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f60629b;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f60628a = obj;
                this.f60629b |= Integer.MIN_VALUE;
                return f.this.collect(null, this);
            }
        }

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n*L\n1#1,49:1\n50#2:50\n34#3:51\n*E\n"})
        public static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f60631a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f60632b;

            @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
            @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransformsKt$transform$$inlined$map$1$2", f = "PagingDataTransforms.kt", i = {}, l = {51, 50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f60633a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f60634b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f60635c;

                public a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60633a = obj;
                    this.f60634b |= Integer.MIN_VALUE;
                    return b.this.emit(null, this);
                }
            }

            public b(kotlinx.coroutines.flow.j jVar, Function2 function2) {
                this.f60631a = jVar;
                this.f60632b = function2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object a(Object obj, Continuation continuation) {
                new a(continuation);
                this.f60631a.emit(this.f60632b.invoke((b2) obj, continuation), continuation);
                return Unit.f107790a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                a aVar;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof a) {
                    aVar = (a) continuation;
                    int i10 = aVar.f60634b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f60634b = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(continuation);
                    }
                }
                Object obj2 = aVar.f60633a;
                Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = aVar.f60634b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f60631a;
                    Function2 function2 = this.f60632b;
                    aVar.f60635c = jVar2;
                    aVar.f60634b = 1;
                    Object objInvoke = function2.invoke((b2) obj, aVar);
                    if (objInvoke != obj3) {
                        obj2 = objInvoke;
                        jVar = jVar2;
                    }
                    return obj3;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) aVar.f60635c;
                ResultKt.n(obj2);
                jVar = jVar3;
                aVar.f60635c = null;
                aVar.f60634b = 2;
            }
        }

        public f(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f60626a = iVar;
            this.f60627b = function2;
        }

        public Object c(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            new a(continuation);
            this.f60626a.collect(new b(jVar, this.f60627b), continuation);
            return Unit.f107790a;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f60626a.collect(new b(jVar, this.f60627b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    @androidx.annotation.j
    public static final /* synthetic */ d3 a(d3 d3Var, Function2 predicate) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(predicate, "predicate");
        return new d3(new a(d3Var.n(), predicate), d3Var.p(), d3Var.o(), null, 8, null);
    }

    @androidx.annotation.j
    public static final /* synthetic */ d3 b(d3 d3Var, Function2 transform) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(transform, "transform");
        return new d3(new b(d3Var.n(), transform), d3Var.p(), d3Var.o(), null, 8, null);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <T> d3<T> c(@qd.l d3<T> d3Var, @qd.l g5 terminalSeparatorType, @qd.l T item) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.p(item, "item");
        return i(d3Var, terminalSeparatorType, new c(item, null));
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <T> d3<T> d(@qd.l d3<T> d3Var, @qd.l T item) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(item, "item");
        return e(d3Var, null, item, 1, null);
    }

    public static d3 e(d3 d3Var, g5 g5Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            g5Var = g5.FULLY_COMPLETE;
        }
        return c(d3Var, g5Var, obj);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <T> d3<T> f(@qd.l d3<T> d3Var, @qd.l g5 terminalSeparatorType, @qd.l T item) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.p(item, "item");
        return i(d3Var, terminalSeparatorType, new d(item, null));
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <T> d3<T> g(@qd.l d3<T> d3Var, @qd.l T item) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(item, "item");
        return h(d3Var, null, item, 1, null);
    }

    public static d3 h(d3 d3Var, g5 g5Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            g5Var = g5.FULLY_COMPLETE;
        }
        return f(d3Var, g5Var, obj);
    }

    @androidx.annotation.j
    public static final /* synthetic */ d3 i(d3 d3Var, g5 terminalSeparatorType, Function3 generator) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.p(generator, "generator");
        return new d3(z4.c(d3Var.n(), terminalSeparatorType, generator), d3Var.p(), d3Var.o(), null, 8, null);
    }

    public static /* synthetic */ d3 j(d3 d3Var, g5 g5Var, Function3 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            g5Var = g5.FULLY_COMPLETE;
        }
        return i(d3Var, g5Var, function3);
    }

    @androidx.annotation.j
    public static final /* synthetic */ d3 k(d3 d3Var, Function2 transform) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(transform, "transform");
        return new d3(new e(d3Var.n(), transform), d3Var.p(), d3Var.o(), null, 8, null);
    }

    @qd.l
    public static final <T, R> d3<R> l(@qd.l d3<T> d3Var, @qd.l Function2<? super b2<T>, ? super Continuation<? super b2<R>>, ? extends Object> transform) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(transform, "transform");
        return new d3<>(new f(d3Var.n(), transform), d3Var.p(), d3Var.o(), null, 8, null);
    }
}
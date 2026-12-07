package androidx.paging;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PagingDataTransforms.jvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001aU\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\n0\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\t\u001aE\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\t\u001ae\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0002*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\u0012\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"", "T", "R", "Landroidx/paging/d3;", "Ljava/util/concurrent/Executor;", "executor", "Lkotlin/Function1;", "transform", "f", "(Landroidx/paging/d3;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)Landroidx/paging/d3;", "", "b", "", "predicate", "a", "Landroidx/paging/g5;", "terminalSeparatorType", "Lkotlin/Function2;", "generator", "c", "(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;", "paging-common"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/paging/PagingDataTransforms")
@SourceDebugExtension({"SMAP\nPagingDataTransforms.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataTransforms.jvm.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransforms_jvmKt\n+ 2 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,179:1\n33#2,2:180\n35#2,3:187\n33#2,2:190\n35#2,3:197\n33#2,2:200\n35#2,3:207\n49#3:182\n51#3:186\n49#3:192\n51#3:196\n49#3:202\n51#3:206\n46#4:183\n51#4:185\n46#4:193\n51#4:195\n46#4:203\n51#4:205\n105#5:184\n105#5:194\n105#5:204\n*S KotlinDebug\n*F\n+ 1 PagingDataTransforms.jvm.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransforms_jvmKt\n*L\n37#1:180,2\n37#1:187,3\n51#1:190,2\n51#1:197,3\n65#1:200,2\n65#1:207,3\n37#1:182\n37#1:186\n51#1:192\n51#1:196\n65#1:202\n65#1:206\n37#1:183\n37#1:185\n51#1:193\n51#1:195\n65#1:203\n65#1:205\n37#1:184\n51#1:194\n65#1:204\n*E\n"})
final /* synthetic */ class r3 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidx/paging/q3$f", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a<T> implements kotlinx.coroutines.flow.i<b2<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f60694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f60695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1 f60696c;

        /* JADX INFO: renamed from: androidx.paging.r3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n+ 4 PagingDataTransforms.jvm.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransforms_jvmKt\n*L\n1#1,49:1\n50#2:50\n34#3:51\n66#4:52\n*E\n"})
        public static final class C0531a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f60697a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Executor f60698b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1 f60699c;

            /* JADX INFO: renamed from: androidx.paging.r3$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$filter$$inlined$transform$1$2", f = "PagingDataTransforms.jvm.kt", i = {}, l = {52, 50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0532a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f60700a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f60701b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f60702c;

                public C0532a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60700a = obj;
                    this.f60701b |= Integer.MIN_VALUE;
                    return C0531a.this.emit(null, this);
                }
            }

            public C0531a(kotlinx.coroutines.flow.j jVar, Executor executor, Function1 function1) {
                this.f60697a = jVar;
                this.f60698b = executor;
                this.f60699c = function1;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
            
                if (r10.emit(r11, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C0532a c0532a;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof C0532a) {
                    c0532a = (C0532a) continuation;
                    int i10 = c0532a.f60701b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0532a.f60701b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0532a = new C0532a(continuation);
                    }
                }
                Object obj2 = c0532a.f60700a;
                Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0532a.f60701b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f60697a;
                    kotlinx.coroutines.m0 m0VarC = kotlinx.coroutines.z1.c(this.f60698b);
                    b bVar = new b((b2) obj, this.f60699c, null);
                    c0532a.f60702c = jVar2;
                    c0532a.f60701b = 1;
                    Object objH = kotlinx.coroutines.i.h(m0VarC, bVar, c0532a);
                    if (objH != obj3) {
                        obj2 = objH;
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
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) c0532a.f60702c;
                ResultKt.n(obj2);
                jVar = jVar3;
                c0532a.f60702c = null;
                c0532a.f60701b = 2;
            }
        }

        public a(kotlinx.coroutines.flow.i iVar, Executor executor, Function1 function1) {
            this.f60694a = iVar;
            this.f60695b = executor;
            this.f60696c = function1;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f60694a.collect(new C0531a(jVar, this.f60695b, this.f60696c), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: PagingDataTransforms.jvm.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/r0;", "Landroidx/paging/b2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/paging/b2;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$filter$1$1", f = "PagingDataTransforms.jvm.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b<T> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super b2<T>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b2<T> f60705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f60706c;

        /* JADX INFO: compiled from: PagingDataTransforms.jvm.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n"}, d2 = {"<anonymous>", "", "T", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$filter$1$1$1", f = "PagingDataTransforms.jvm.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<T, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60707a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60708b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1<T, Boolean> f60709c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function1<? super T, Boolean> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60709c = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f60709c, continuation);
                aVar.f60708b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f60707a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return this.f60709c.invoke((T) this.f60708b);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t10, Continuation<? super Boolean> continuation) {
                return ((a) create(t10, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(b2<T> b2Var, Function1<? super T, Boolean> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f60705b = b2Var;
            this.f60706c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f60705b, this.f60706c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60704a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            b2<T> b2Var = this.f60705b;
            a aVar = new a(this.f60706c, null);
            this.f60704a = 1;
            Object objA = b2Var.a(aVar, this);
            return objA == coroutineSingletons ? coroutineSingletons : objA;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super b2<T>> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidx/paging/q3$f", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class c<R> implements kotlinx.coroutines.flow.i<b2<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f60710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f60711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1 f60712c;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n+ 4 PagingDataTransforms.jvm.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransforms_jvmKt\n*L\n1#1,49:1\n50#2:50\n34#3:51\n52#4:52\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f60713a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Executor f60714b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1 f60715c;

            /* JADX INFO: renamed from: androidx.paging.r3$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$flatMap$$inlined$transform$1$2", f = "PagingDataTransforms.jvm.kt", i = {}, l = {52, 50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0533a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f60716a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f60717b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f60718c;

                public C0533a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60716a = obj;
                    this.f60717b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar, Executor executor, Function1 function1) {
                this.f60713a = jVar;
                this.f60714b = executor;
                this.f60715c = function1;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
            
                if (r10.emit(r11, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C0533a c0533a;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof C0533a) {
                    c0533a = (C0533a) continuation;
                    int i10 = c0533a.f60717b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0533a.f60717b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0533a = new C0533a(continuation);
                    }
                }
                Object obj2 = c0533a.f60716a;
                Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0533a.f60717b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f60713a;
                    kotlinx.coroutines.m0 m0VarC = kotlinx.coroutines.z1.c(this.f60714b);
                    d dVar = new d((b2) obj, this.f60715c, null);
                    c0533a.f60718c = jVar2;
                    c0533a.f60717b = 1;
                    Object objH = kotlinx.coroutines.i.h(m0VarC, dVar, c0533a);
                    if (objH != obj3) {
                        obj2 = objH;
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
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) c0533a.f60718c;
                ResultKt.n(obj2);
                jVar = jVar3;
                c0533a.f60718c = null;
                c0533a.f60717b = 2;
            }
        }

        public c(kotlinx.coroutines.flow.i iVar, Executor executor, Function1 function1) {
            this.f60710a = iVar;
            this.f60711b = executor;
            this.f60712c = function1;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f60710a.collect(new a(jVar, this.f60711b, this.f60712c), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: PagingDataTransforms.jvm.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "R", "Lkotlinx/coroutines/r0;", "Landroidx/paging/b2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/paging/b2;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$flatMap$1$1", f = "PagingDataTransforms.jvm.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super b2<R>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b2<T> f60721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<T, Iterable<R>> f60722c;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: PagingDataTransforms.jvm.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0006\u0010\u0005\u001a\u0002H\u0004H\n"}, d2 = {"<anonymous>", "", "R", "", "T", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$flatMap$1$1$1", f = "PagingDataTransforms.jvm.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a<T> extends SuspendLambda implements Function2<T, Continuation<? super Iterable<? extends R>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60723a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60724b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1<T, Iterable<R>> f60725c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function1<? super T, ? extends Iterable<? extends R>> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60725c = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f60725c, continuation);
                aVar.f60724b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f60723a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return this.f60725c.invoke((T) this.f60724b);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t10, Continuation<? super Iterable<? extends R>> continuation) {
                return ((a) create(t10, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(b2<T> b2Var, Function1<? super T, ? extends Iterable<? extends R>> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f60721b = b2Var;
            this.f60722c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f60721b, this.f60722c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60720a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            b2<T> b2Var = this.f60721b;
            a aVar = new a(this.f60722c, null);
            this.f60720a = 1;
            Object objC = b2Var.c(aVar, this);
            return objC == coroutineSingletons ? coroutineSingletons : objC;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super b2<R>> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: compiled from: PagingDataTransforms.jvm.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\u0003*\u0002H\u00012\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00032\b\u0010\u0005\u001a\u0004\u0018\u0001H\u0003H\n"}, d2 = {"<anonymous>", "R", "", "T", "before", "after"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$insertSeparators$1", f = "PagingDataTransforms.jvm.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e<R, T> extends SuspendLambda implements Function3<T, T, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f60727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f60728c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Executor f60729d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<T, T, R> f60730e;

        /* JADX INFO: compiled from: PagingDataTransforms.jvm.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n"}, d2 = {"", "R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$insertSeparators$1$1", f = "PagingDataTransforms.jvm.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60731a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<T, T, R> f60732b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ T f60733c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ T f60734d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super T, ? super T, ? extends R> function2, T t10, T t11, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60732b = function2;
                this.f60733c = t10;
                this.f60734d = t11;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f60732b, this.f60733c, this.f60734d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f60731a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return this.f60732b.invoke(this.f60733c, this.f60734d);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super R> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Executor executor, Function2<? super T, ? super T, ? extends R> function2, Continuation<? super e> continuation) {
            super(3, continuation);
            this.f60729d = executor;
            this.f60730e = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60726a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            Object obj2 = this.f60727b;
            Object obj3 = this.f60728c;
            kotlinx.coroutines.m0 m0VarC = kotlinx.coroutines.z1.c(this.f60729d);
            a aVar = new a(this.f60730e, obj2, obj3, null);
            this.f60727b = null;
            this.f60726a = 1;
            Object objH = kotlinx.coroutines.i.h(m0VarC, aVar, this);
            return objH == coroutineSingletons ? coroutineSingletons : objH;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(T t10, T t11, Continuation<? super R> continuation) {
            e eVar = new e(this.f60729d, this.f60730e, continuation);
            eVar.f60727b = t10;
            eVar.f60728c = t11;
            return eVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidx/paging/q3$f", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class f<R> implements kotlinx.coroutines.flow.i<b2<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f60735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f60736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1 f60737c;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n+ 4 PagingDataTransforms.jvm.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransforms_jvmKt\n*L\n1#1,49:1\n50#2:50\n34#3:51\n38#4:52\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f60738a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Executor f60739b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1 f60740c;

            /* JADX INFO: renamed from: androidx.paging.r3$f$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$map$$inlined$transform$1$2", f = "PagingDataTransforms.jvm.kt", i = {}, l = {52, 50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0534a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f60741a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f60742b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f60743c;

                public C0534a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60741a = obj;
                    this.f60742b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar, Executor executor, Function1 function1) {
                this.f60738a = jVar;
                this.f60739b = executor;
                this.f60740c = function1;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
            
                if (r10.emit(r11, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C0534a c0534a;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof C0534a) {
                    c0534a = (C0534a) continuation;
                    int i10 = c0534a.f60742b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0534a.f60742b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0534a = new C0534a(continuation);
                    }
                }
                Object obj2 = c0534a.f60741a;
                Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0534a.f60742b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f60738a;
                    kotlinx.coroutines.m0 m0VarC = kotlinx.coroutines.z1.c(this.f60739b);
                    g gVar = new g((b2) obj, this.f60740c, null);
                    c0534a.f60743c = jVar2;
                    c0534a.f60742b = 1;
                    Object objH = kotlinx.coroutines.i.h(m0VarC, gVar, c0534a);
                    if (objH != obj3) {
                        obj2 = objH;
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
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) c0534a.f60743c;
                ResultKt.n(obj2);
                jVar = jVar3;
                c0534a.f60743c = null;
                c0534a.f60742b = 2;
            }
        }

        public f(kotlinx.coroutines.flow.i iVar, Executor executor, Function1 function1) {
            this.f60735a = iVar;
            this.f60736b = executor;
            this.f60737c = function1;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f60735a.collect(new a(jVar, this.f60736b, this.f60737c), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: PagingDataTransforms.jvm.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "R", "Lkotlinx/coroutines/r0;", "Landroidx/paging/b2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/paging/b2;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$map$1$1", f = "PagingDataTransforms.jvm.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super b2<R>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b2<T> f60746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<T, R> f60747c;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: PagingDataTransforms.jvm.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u0002H\u0003H\n"}, d2 = {"<anonymous>", "R", "", "T", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.PagingDataTransforms__PagingDataTransforms_jvmKt$map$1$1$1", f = "PagingDataTransforms.jvm.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a<T> extends SuspendLambda implements Function2<T, Continuation<? super R>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60748a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60749b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1<T, R> f60750c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function1<? super T, ? extends R> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60750c = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f60750c, continuation);
                aVar.f60749b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f60748a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return this.f60750c.invoke((T) this.f60749b);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t10, Continuation<? super R> continuation) {
                return ((a) create(t10, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(b2<T> b2Var, Function1<? super T, ? extends R> function1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f60746b = b2Var;
            this.f60747c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f60746b, this.f60747c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60745a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            b2<T> b2Var = this.f60746b;
            a aVar = new a(this.f60747c, null);
            this.f60745a = 1;
            Object objE = b2Var.e(aVar, this);
            return objE == coroutineSingletons ? coroutineSingletons : objE;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super b2<R>> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    @androidx.annotation.j
    @JvmName(name = "filter")
    public static final <T> d3<T> a(@qd.l d3<T> d3Var, @qd.l Executor executor, @qd.l Function1<? super T, Boolean> predicate) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(predicate, "predicate");
        return new d3<>(new a(d3Var.n(), executor, predicate), d3Var.p(), d3Var.o(), null, 8, null);
    }

    @qd.l
    @androidx.annotation.j
    public static final <T, R> d3<R> b(@qd.l d3<T> d3Var, @qd.l Executor executor, @qd.l Function1<? super T, ? extends Iterable<? extends R>> transform) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(transform, "transform");
        return new d3<>(new c(d3Var.n(), executor, transform), d3Var.p(), d3Var.o(), null, 8, null);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <R, T extends R> d3<R> c(@qd.l d3<T> d3Var, @qd.l g5 terminalSeparatorType, @qd.l Executor executor, @qd.l Function2<? super T, ? super T, ? extends R> generator) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(generator, "generator");
        return q3.i(d3Var, terminalSeparatorType, new e(executor, generator, null));
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <R, T extends R> d3<R> d(@qd.l d3<T> d3Var, @qd.l Executor executor, @qd.l Function2<? super T, ? super T, ? extends R> generator) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(generator, "generator");
        return e(d3Var, null, executor, generator, 1, null);
    }

    public static d3 e(d3 d3Var, g5 g5Var, Executor executor, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            g5Var = g5.FULLY_COMPLETE;
        }
        return c(d3Var, g5Var, executor, function2);
    }

    @qd.l
    @androidx.annotation.j
    public static final <T, R> d3<R> f(@qd.l d3<T> d3Var, @qd.l Executor executor, @qd.l Function1<? super T, ? extends R> transform) {
        Intrinsics.p(d3Var, "<this>");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(transform, "transform");
        return new d3<>(new f(d3Var.n(), executor, transform), d3Var.p(), d3Var.o(), null, 8, null);
    }
}
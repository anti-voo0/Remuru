package androidx.paging;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CombinedLoadStates.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/flow/i;", "Landroidx/paging/t;", "Lkotlin/jvm/JvmSuppressWildcards;", "a", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCombinedLoadStates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombinedLoadStates.kt\nandroidx/paging/CombinedLoadStatesKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,150:1\n17#2:151\n19#2:155\n46#3:152\n51#3:154\n105#4:153\n*S KotlinDebug\n*F\n+ 1 CombinedLoadStates.kt\nandroidx/paging/CombinedLoadStatesKt\n*L\n148#1:151\n148#1:155\n148#1:152\n148#1:154\n148#1:153\n*E\n"})
public final class u {

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a implements kotlinx.coroutines.flow.i<t> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f60763a;

        /* JADX INFO: renamed from: androidx.paging.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 CombinedLoadStates.kt\nandroidx/paging/CombinedLoadStatesKt\n*L\n1#1,49:1\n18#2:50\n19#2:52\n148#3:51\n*E\n"})
        public static final class C0535a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f60764a;

            /* JADX INFO: renamed from: androidx.paging.u$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.CombinedLoadStatesKt$awaitNotLoading$$inlined$filter$1$2", f = "CombinedLoadStates.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0536a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f60765a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f60766b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f60767c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f60768d;

                public C0536a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60765a = obj;
                    this.f60766b |= Integer.MIN_VALUE;
                    return C0535a.this.emit(null, this);
                }
            }

            public C0535a(kotlinx.coroutines.flow.j jVar) {
                this.f60764a = jVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C0536a c0536a;
                if (continuation instanceof C0536a) {
                    c0536a = (C0536a) continuation;
                    int i10 = c0536a.f60766b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0536a.f60766b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0536a = new C0536a(continuation);
                    }
                }
                Object obj2 = c0536a.f60765a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0536a.f60766b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar = this.f60764a;
                    t tVar = (t) obj;
                    if (tVar.h() || tVar.g()) {
                        c0536a.f60766b = 1;
                        if (jVar.emit(obj, c0536a) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                }
                return Unit.f107790a;
            }
        }

        public a(kotlinx.coroutines.flow.i iVar) {
            this.f60763a = iVar;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super t> jVar, Continuation continuation) {
            Object objCollect = this.f60763a.collect(new C0535a(jVar), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    @qd.m
    public static final Object a(@qd.l kotlinx.coroutines.flow.i<t> iVar, @qd.l Continuation<t> continuation) {
        return kotlinx.coroutines.flow.k.w0(new a(kotlinx.coroutines.flow.k.a0(iVar, 1L)), continuation);
    }
}
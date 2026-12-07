package androidx.paging;

import androidx.paging.b2;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.y;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: CachedPageEventFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/paging/n;", "", "T", "Lkotlinx/coroutines/flow/i;", "Landroidx/paging/b2;", "src", "Lkotlinx/coroutines/r0;", "scope", "<init>", "(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/r0;)V", "", "f", "()V", "Landroidx/paging/b2$b;", "g", "()Landroidx/paging/b2$b;", "Landroidx/paging/l0;", "a", "Landroidx/paging/l0;", "pageController", "Lkotlinx/coroutines/flow/h0;", "Lkotlin/collections/IndexedValue;", "b", "Lkotlinx/coroutines/flow/h0;", "mutableSharedSrc", "Lkotlinx/coroutines/flow/m0;", "c", "Lkotlinx/coroutines/flow/m0;", "sharedForDownstream", "Lkotlinx/coroutines/m2;", "d", "Lkotlinx/coroutines/m2;", "job", "e", "Lkotlinx/coroutines/flow/i;", "h", "()Lkotlinx/coroutines/flow/i;", "downstreamFlow", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0<T> f60382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.h0<IndexedValue<b2<T>>> f60383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.m0<IndexedValue<b2<T>>> f60384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.m2 f60385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<b2<T>> f60386e;

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lkotlinx/coroutines/flow/j;", "Landroidx/paging/b2;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", f = "CachedPageEventFlow.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super b2<T>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n<T> f60389c;

        /* JADX INFO: renamed from: androidx.paging.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CachedPageEventFlow.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Landroidx/paging/b2;", "it", "", "<anonymous>", "(Lkotlin/collections/IndexedValue;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$1", f = "CachedPageEventFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0515a extends SuspendLambda implements Function2<IndexedValue<? extends b2<T>>, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60390a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60391b;

            C0515a(Continuation<? super C0515a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0515a c0515a = new C0515a(2, continuation);
                c0515a.f60391b = obj;
                return c0515a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f60390a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Boolean.valueOf(((IndexedValue) this.f60391b) != null);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(IndexedValue<? extends b2<T>> indexedValue, Continuation<? super Boolean> continuation) {
                return ((C0515a) create(indexedValue, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: CachedPageEventFlow.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.IntRef f60392a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j<b2<T>> f60393b;

            /* JADX INFO: renamed from: androidx.paging.n$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CachedPageEventFlow.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$2", f = "CachedPageEventFlow.kt", i = {0}, l = {104}, m = "emit", n = {"indexedValue"}, s = {"L$0"}, v = 1)
            static final class C0516a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f60394a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f60395b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ b<T> f60396c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f60397d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0516a(b<? super T> bVar, Continuation<? super C0516a> continuation) {
                    super(continuation);
                    this.f60396c = bVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60395b = obj;
                    this.f60397d |= Integer.MIN_VALUE;
                    return this.f60396c.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            b(Ref.IntRef intRef, kotlinx.coroutines.flow.j<? super b2<T>> jVar) {
                this.f60392a = intRef;
                this.f60393b = jVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(IndexedValue<? extends b2<T>> indexedValue, Continuation<? super Unit> continuation) {
                C0516a c0516a;
                if (continuation instanceof C0516a) {
                    c0516a = (C0516a) continuation;
                    int i10 = c0516a.f60397d;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0516a.f60397d = i10 - Integer.MIN_VALUE;
                    } else {
                        c0516a = new C0516a(this, continuation);
                    }
                }
                Object obj = c0516a.f60395b;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0516a.f60397d;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    Intrinsics.m(indexedValue);
                    if (indexedValue.e() > this.f60392a.f108334a) {
                        kotlinx.coroutines.flow.j<b2<T>> jVar = this.f60393b;
                        b2<T> b2VarF = indexedValue.f();
                        c0516a.f60394a = indexedValue;
                        c0516a.f60397d = 1;
                        if (jVar.emit(b2VarF, c0516a) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return Unit.f107790a;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                indexedValue = (IndexedValue) c0516a.f60394a;
                ResultKt.n(obj);
                this.f60392a.f108334a = indexedValue.e();
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n<T> nVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60389c = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f60389c, continuation);
            aVar.f60388b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60387a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) this.f60388b;
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.f108334a = Integer.MIN_VALUE;
                y.j jVar2 = new y.j(((n) this.f60389c).f60384c, new C0515a(2, null));
                b bVar = new b(intRef, jVar);
                this.f60387a = 1;
                if (jVar2.collect(bVar, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.flow.j<? super b2<T>> jVar, Continuation<? super Unit> continuation) {
            return ((a) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$job$1", f = "CachedPageEventFlow.kt", i = {}, l = {org.objectweb.asm.d0.f117365u}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<b2<T>> f60399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n<T> f60400c;

        /* JADX INFO: compiled from: CachedPageEventFlow.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n<T> f60401a;

            /* JADX INFO: renamed from: androidx.paging.n$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CachedPageEventFlow.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$job$1$1", f = "CachedPageEventFlow.kt", i = {0}, l = {org.objectweb.asm.d0.f117366v, 75}, m = "emit", n = {"it"}, s = {"L$0"}, v = 1)
            static final class C0517a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f60402a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f60403b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a<T> f60404c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f60405d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0517a(a<? super T> aVar, Continuation<? super C0517a> continuation) {
                    super(continuation);
                    this.f60404c = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60403b = obj;
                    this.f60405d |= Integer.MIN_VALUE;
                    return this.f60404c.emit(null, this);
                }
            }

            a(n<T> nVar) {
                this.f60401a = nVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
            
                if (r7.c(r6, r0) == r1) goto L21;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(IndexedValue<? extends b2<T>> indexedValue, Continuation<? super Unit> continuation) {
                C0517a c0517a;
                if (continuation instanceof C0517a) {
                    c0517a = (C0517a) continuation;
                    int i10 = c0517a.f60405d;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0517a.f60405d = i10 - Integer.MIN_VALUE;
                    } else {
                        c0517a = new C0517a(this, continuation);
                    }
                }
                Object obj = c0517a.f60403b;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0517a.f60405d;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.h0 h0Var = ((n) this.f60401a).f60383b;
                    c0517a.f60402a = indexedValue;
                    c0517a.f60405d = 1;
                    if (h0Var.emit(indexedValue, c0517a) != coroutineSingletons) {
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
                indexedValue = (IndexedValue) c0517a.f60402a;
                ResultKt.n(obj);
                l0 l0Var = ((n) this.f60401a).f60382a;
                c0517a.f60402a = null;
                c0517a.f60405d = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(kotlinx.coroutines.flow.i<? extends b2<T>> iVar, n<T> nVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f60399b = iVar;
            this.f60400c = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f60399b, this.f60400c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60398a;
            if (i10 == 0) {
                ResultKt.n(obj);
                e0.o oVar = new e0.o(this.f60399b);
                a aVar = new a(this.f60400c);
                this.f60398a = 1;
                if (oVar.collect(aVar, this) == coroutineSingletons) {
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
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lkotlinx/coroutines/flow/j;", "Lkotlin/collections/IndexedValue;", "Landroidx/paging/b2;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$sharedForDownstream$1", f = "CachedPageEventFlow.kt", i = {0, 1}, l = {61, 66}, m = "invokeSuspend", n = {"$this$onSubscription", "$this$onSubscription"}, s = {"L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nCachedPageEventFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/CachedPageEventFlow$sharedForDownstream$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,268:1\n1869#2,2:269\n*S KotlinDebug\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/CachedPageEventFlow$sharedForDownstream$1\n*L\n66#1:269,2\n*E\n"})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super IndexedValue<? extends b2<T>>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f60407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f60408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n<T> f60409d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n<T> nVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f60409d = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f60409d, continuation);
            cVar.f60408c = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
        
            if (r5 == r0) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.j jVar;
            kotlinx.coroutines.flow.j jVar2;
            Iterator<T> it;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60407b;
            if (i10 == 0) {
                ResultKt.n(obj);
                jVar = (kotlinx.coroutines.flow.j) this.f60408c;
                l0 l0Var = ((n) this.f60409d).f60382a;
                this.f60408c = jVar;
                this.f60407b = 1;
                obj = l0Var.b(this);
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.f60406a;
                    jVar2 = (kotlinx.coroutines.flow.j) this.f60408c;
                    ResultKt.n(obj);
                    while (it.hasNext()) {
                        IndexedValue indexedValue = (IndexedValue) it.next();
                        this.f60408c = jVar2;
                        this.f60406a = it;
                        this.f60407b = 2;
                        if (jVar2.emit(indexedValue, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return Unit.f107790a;
                }
                jVar = (kotlinx.coroutines.flow.j) this.f60408c;
                ResultKt.n(obj);
            }
            ((n) this.f60409d).f60385d.start();
            jVar2 = jVar;
            it = ((List) obj).iterator();
            while (it.hasNext()) {
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super IndexedValue<? extends b2<T>>> jVar, Continuation<? super Unit> continuation) {
            return ((c) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public n(@qd.l kotlinx.coroutines.flow.i<? extends b2<T>> src, @qd.l kotlinx.coroutines.r0 scope) {
        Intrinsics.p(src, "src");
        Intrinsics.p(scope, "scope");
        this.f60382a = new l0<>();
        kotlinx.coroutines.flow.h0<IndexedValue<b2<T>>> h0VarA = kotlinx.coroutines.flow.o0.a(1, Integer.MAX_VALUE, kotlinx.coroutines.channels.j.SUSPEND);
        this.f60383b = h0VarA;
        this.f60384c = kotlinx.coroutines.flow.k.m1(h0VarA, new c(this, null));
        kotlinx.coroutines.m2 m2VarF = kotlinx.coroutines.k.f(scope, null, kotlinx.coroutines.t0.LAZY, new b(src, this, null), 1, null);
        m2VarF.A(new Function1() { // from class: androidx.paging.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n.i(this.f60334a, (Throwable) obj);
            }
        });
        this.f60385d = m2VarF;
        this.f60386e = kotlinx.coroutines.flow.k.I0(new a(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(n nVar, Throwable th) {
        nVar.f60383b.e(null);
        return Unit.f107790a;
    }

    public final void f() {
        m2.a.b(this.f60385d, null, 1, null);
    }

    @qd.m
    public final b2.b<T> g() {
        return this.f60382a.a();
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<b2<T>> h() {
        return this.f60386e;
    }
}
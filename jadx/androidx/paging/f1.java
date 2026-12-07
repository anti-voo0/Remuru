package androidx.paging;

import androidx.paging.b2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: compiled from: ItemSnapshotListFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "T", "Lkotlinx/coroutines/flow/i;", "Landroidx/paging/d3;", "Lkotlin/Function1;", "Landroidx/paging/t;", "", "onLoadError", "Landroidx/paging/c1;", "b", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/i;", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "ItemSnapshotListFlow")
public final class f1 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ItemSnapshotListFlow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lkotlinx/coroutines/channels/j0;", "Landroidx/paging/c1;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.ItemSnapshotListFlow$asItemSnapshotListFlow$2", f = "ItemSnapshotListFlow.kt", i = {}, l = {org.objectweb.asm.w.f117752x}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a<T> extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super c1<T>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<d3<T>> f60074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<t> f60075d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<t, Unit> f60076e;

        /* JADX INFO: renamed from: androidx.paging.f1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ItemSnapshotListFlow.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Landroidx/paging/d3;", "pagingData", "", "<anonymous>", "(Landroidx/paging/d3;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.ItemSnapshotListFlow$asItemSnapshotListFlow$2$1", f = "ItemSnapshotListFlow.kt", i = {}, l = {org.objectweb.asm.w.f117675h2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0509a extends SuspendLambda implements Function2<d3<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60077a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60078b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<t> f60079c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function1<t, Unit> f60080d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.channels.j0<c1<T>> f60081e;

            /* JADX INFO: renamed from: androidx.paging.f1$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ItemSnapshotListFlow.kt */
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Landroidx/paging/m2;", "pageStore", "Landroidx/paging/b2;", "pageEvent", "<anonymous>", "(Landroidx/paging/m2;Landroidx/paging/b2;)Landroidx/paging/m2;"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.paging.ItemSnapshotListFlow$asItemSnapshotListFlow$2$1$1", f = "ItemSnapshotListFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0510a extends SuspendLambda implements Function3<m2<T>, b2<T>, Continuation<? super m2<T>>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f60082a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f60083b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f60084c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ Ref.ObjectRef<t> f60085d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ Function1<t, Unit> f60086e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0510a(Ref.ObjectRef<t> objectRef, Function1<? super t, Unit> function1, Continuation<? super C0510a> continuation) {
                    super(3, continuation);
                    this.f60085d = objectRef;
                    this.f60086e = function1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    q1 q1VarK;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.f60082a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    m2 m2Var = (m2) this.f60083b;
                    b2<T> b2Var = (b2) this.f60084c;
                    if (b2Var instanceof b2.c) {
                        b2.c cVar = (b2.c) b2Var;
                        if (!cVar.l().l() && ((q1VarK = cVar.k()) == null || !q1VarK.l())) {
                            return m2Var;
                        }
                        Ref.ObjectRef<t> objectRef = this.f60085d;
                        objectRef.f108336a = (T) y1.b(objectRef.f108336a, cVar.l(), cVar.k());
                        this.f60086e.invoke(this.f60085d.f108336a);
                        return m2Var;
                    }
                    if (b2Var instanceof b2.d) {
                        b2.d dVar = (b2.d) b2Var;
                        return new m2(CollectionsKt.l(new h5(0, dVar.n())), dVar.q(), dVar.p());
                    }
                    if (b2Var instanceof b2.b) {
                        b2.b bVar = (b2.b) b2Var;
                        if (bVar.o() == r1.REFRESH) {
                            if (m2Var == null) {
                                return new m2(bVar.q(), bVar.s(), bVar.r());
                            }
                            throw new IllegalArgumentException("PageStore should be null on REFRESH. This likely indicates an error in the library. Please file a bug in the Buganizer");
                        }
                    }
                    if (m2Var == null) {
                        throw new IllegalArgumentException("PageStore should only be null on REFRESH. This likely indicates an error in the library. Please file a bug in the Buganizer");
                    }
                    m2Var.p(b2Var);
                    return m2Var;
                }

                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object r(m2<T> m2Var, b2<T> b2Var, Continuation<? super m2<T>> continuation) {
                    C0510a c0510a = new C0510a(this.f60085d, this.f60086e, continuation);
                    c0510a.f60083b = m2Var;
                    c0510a.f60084c = b2Var;
                    return c0510a.invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: renamed from: androidx.paging.f1$a$a$b */
            /* JADX INFO: compiled from: ItemSnapshotListFlow.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class b<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.channels.j0<c1<T>> f60087a;

                /* JADX WARN: Multi-variable type inference failed */
                b(kotlinx.coroutines.channels.j0<? super c1<T>> j0Var) {
                    this.f60087a = j0Var;
                }

                @Override // kotlinx.coroutines.flow.j
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(m2<T> m2Var, Continuation<? super Unit> continuation) {
                    Object objR0 = this.f60087a.r0(m2Var.q(), continuation);
                    return objR0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objR0 : Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0509a(Ref.ObjectRef<t> objectRef, Function1<? super t, Unit> function1, kotlinx.coroutines.channels.j0<? super c1<T>> j0Var, Continuation<? super C0509a> continuation) {
                super(2, continuation);
                this.f60079c = objectRef;
                this.f60080d = function1;
                this.f60081e = j0Var;
            }

            public static int j(m2 m2Var) {
                return m2Var.hashCode();
            }

            private static final int n(m2 m2Var) {
                return m2Var.hashCode();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0509a c0509a = new C0509a(this.f60079c, this.f60080d, this.f60081e, continuation);
                c0509a.f60078b = obj;
                return c0509a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f60077a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.i iVarI0 = kotlinx.coroutines.flow.k.i0(new e0.g(n0.g(((d3) this.f60078b).n(), null, new C0510a(this.f60079c, this.f60080d, null))), new e1());
                    b bVar = new b(this.f60081e);
                    this.f60077a = 1;
                    if (iVarI0.collect(bVar, this) == coroutineSingletons) {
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
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(d3<T> d3Var, Continuation<? super Unit> continuation) {
                return ((C0509a) create(d3Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.flow.i<d3<T>> iVar, Ref.ObjectRef<t> objectRef, Function1<? super t, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60074c = iVar;
            this.f60075d = objectRef;
            this.f60076e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f60074c, this.f60075d, this.f60076e, continuation);
            aVar.f60073b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60072a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f60073b;
                kotlinx.coroutines.flow.i<d3<T>> iVar = this.f60074c;
                C0509a c0509a = new C0509a(this.f60075d, this.f60076e, j0Var, null);
                this.f60072a = 1;
                if (kotlinx.coroutines.flow.k.A(iVar, c0509a, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.channels.j0<? super c1<T>> j0Var, Continuation<? super Unit> continuation) {
            return ((a) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<c1<T>> b(@qd.l kotlinx.coroutines.flow.i<d3<T>> iVar, @qd.l Function1<? super t, Unit> onLoadError) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(onLoadError, "onLoadError");
        return kotlinx.coroutines.flow.k.v(new a(iVar, new Ref.ObjectRef(), onLoadError, null));
    }

    public static /* synthetic */ kotlinx.coroutines.flow.i c(kotlinx.coroutines.flow.i iVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = new d1();
        }
        return b(iVar, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(t it) {
        Intrinsics.p(it, "it");
        return Unit.f107790a;
    }
}
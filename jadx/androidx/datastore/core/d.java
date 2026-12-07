package androidx.datastore.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: DataMigrationInitializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u0005*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/datastore/core/d;", "T", "", "<init>", "()V", "a", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f44567a = new a();

    /* JADX INFO: compiled from: DataMigrationInitializer.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000b\u001a\u00020\n\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ[\u0010\u0011\u001a3\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Landroidx/datastore/core/d$a;", "", "<init>", "()V", "T", "", "Landroidx/datastore/core/c;", "migrations", "Landroidx/datastore/core/h;", "api", "", "c", "(Ljava/util/List;Landroidx/datastore/core/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkotlin/coroutines/Continuation;", "b", "(Ljava/util/List;)Lkotlin/jvm/functions/Function2;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: androidx.datastore.core.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataMigrationInitializer.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/datastore/core/h;", "api", "", "<anonymous>", "(Landroidx/datastore/core/h;)V"}, k = 3, mv = {1, 5, 1})
        @DebugMetadata(c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", f = "DataMigrationInitializer.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {})
        static final class C0382a extends SuspendLambda implements Function2<h<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f44568a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f44569b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List<androidx.datastore.core.c<T>> f44570c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0382a(List<? extends androidx.datastore.core.c<T>> list, Continuation<? super C0382a> continuation) {
                super(2, continuation);
                this.f44570c = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.l
            public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
                C0382a c0382a = new C0382a(this.f44570c, continuation);
                c0382a.f44569b = obj;
                return c0382a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f44568a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    h hVar = (h) this.f44569b;
                    a aVar = d.f44567a;
                    List<androidx.datastore.core.c<T>> list = this.f44570c;
                    this.f44568a = 1;
                    if (aVar.c(list, hVar, this) == coroutineSingletons) {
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
            @qd.m
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@qd.l h<T> hVar, @qd.m Continuation<? super Unit> continuation) {
                return ((C0382a) create(hVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: DataMigrationInitializer.kt */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "androidx.datastore.core.DataMigrationInitializer$Companion", f = "DataMigrationInitializer.kt", i = {0, 1}, l = {42, 57}, m = "runMigrations", n = {"cleanUps", "cleanUpFailure"}, s = {"L$0", "L$0"})
        static final class b<T> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f44571a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f44572b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f44573c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f44575e;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f44573c = obj;
                this.f44575e |= Integer.MIN_VALUE;
                return a.this.c(null, null, this);
            }
        }

        /* JADX INFO: compiled from: DataMigrationInitializer.kt */
        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\u008a@"}, d2 = {"<anonymous>", "T", "startingData"}, k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", i = {0, 0}, l = {44, 46}, m = "invokeSuspend", n = {"migration", "data"}, s = {"L$2", "L$3"})
        static final class c extends SuspendLambda implements Function2<T, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f44576a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f44577b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f44578c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f44579d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f44580e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ List<androidx.datastore.core.c<T>> f44581f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ List<Function1<Continuation<? super Unit>, Object>> f44582g;

            /* JADX INFO: renamed from: androidx.datastore.core.d$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DataMigrationInitializer.kt */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T"}, k = 3, mv = {1, 5, 1}, xi = 48)
            @DebugMetadata(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
            static final class C0383a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f44583a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.datastore.core.c<T> f44584b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0383a(androidx.datastore.core.c<T> cVar, Continuation<? super C0383a> continuation) {
                    super(1, continuation);
                    this.f44584b = cVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @qd.l
                public final Continuation<Unit> create(@qd.l Continuation<?> continuation) {
                    return new C0383a(this.f44584b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @qd.m
                public final Object invokeSuspend(@qd.l Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f44583a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.datastore.core.c<T> cVar = this.f44584b;
                        this.f44583a = 1;
                        if (cVar.b(this) == coroutineSingletons) {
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

                @Override // kotlin.jvm.functions.Function1
                @qd.m
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(@qd.m Continuation<? super Unit> continuation) {
                    return ((C0383a) create(continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(List<? extends androidx.datastore.core.c<T>> list, List<Function1<Continuation<? super Unit>, Object>> list2, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f44581f = list;
                this.f44582g = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.l
            public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
                c cVar = new c(this.f44581f, this.f44582g, continuation);
                cVar.f44580e = obj;
                return cVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x008c A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(@qd.l Object obj) {
                List<Function1<Continuation<? super Unit>, Object>> list;
                Iterator<T> it;
                androidx.datastore.core.c cVar;
                Iterator<T> it2;
                Object obj2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f44579d;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    obj = this.f44580e;
                    List<androidx.datastore.core.c<T>> list2 = this.f44581f;
                    list = this.f44582g;
                    it = list2.iterator();
                } else if (i10 == 1) {
                    obj2 = this.f44578c;
                    androidx.datastore.core.c cVar2 = (androidx.datastore.core.c) this.f44577b;
                    it2 = (Iterator) this.f44576a;
                    List<Function1<Continuation<? super Unit>, Object>> list3 = (List) this.f44580e;
                    ResultKt.n(obj);
                    cVar = cVar2;
                    list = list3;
                    if (!((Boolean) obj).booleanValue()) {
                        list.add(new C0383a(cVar, null));
                        this.f44580e = list;
                        this.f44576a = it2;
                        this.f44577b = null;
                        this.f44578c = null;
                        this.f44579d = 2;
                        obj = cVar.c(obj2, this);
                        if (obj != coroutineSingletons) {
                            it = it2;
                        }
                        return coroutineSingletons;
                    }
                    obj = obj2;
                    it = it2;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.f44576a;
                    list = (List) this.f44580e;
                    ResultKt.n(obj);
                }
                if (!it.hasNext()) {
                    androidx.datastore.core.c cVar3 = (androidx.datastore.core.c) it.next();
                    this.f44580e = list;
                    this.f44576a = it;
                    this.f44577b = cVar3;
                    this.f44578c = obj;
                    this.f44579d = 1;
                    Object objA = cVar3.a(obj, this);
                    if (objA != coroutineSingletons) {
                        Iterator<T> it3 = it;
                        obj2 = obj;
                        obj = objA;
                        cVar = cVar3;
                        it2 = it3;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        if (!it.hasNext()) {
                            return obj;
                        }
                    }
                    return coroutineSingletons;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            @qd.m
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t10, @qd.m Continuation<? super T> continuation) {
                return ((c) create(t10, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r9v3, types: [T, java.lang.Throwable] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0089 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <T> Object c(List<? extends androidx.datastore.core.c<T>> list, h<T> hVar, Continuation<? super Unit> continuation) throws Throwable {
            b bVar;
            List list2;
            Ref.ObjectRef objectRef;
            Iterator<T> it;
            Throwable th;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f44575e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f44575e = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            }
            Object obj = bVar.f44573c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = bVar.f44575e;
            if (i11 == 0) {
                ResultKt.n(obj);
                ArrayList arrayList = new ArrayList();
                Function2<? super T, ? super Continuation<? super T>, ? extends Object> cVar = new c(list, arrayList, null);
                bVar.f44571a = arrayList;
                bVar.f44575e = 1;
                if (hVar.a(cVar, bVar) != coroutineSingletons) {
                    list2 = arrayList;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) bVar.f44572b;
                objectRef = (Ref.ObjectRef) bVar.f44571a;
                try {
                    ResultKt.n(obj);
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    */
                /*
                    this = this;
                    boolean r0 = r9 instanceof androidx.datastore.core.d.a.b
                    if (r0 == 0) goto L13
                    r0 = r9
                    androidx.datastore.core.d$a$b r0 = (androidx.datastore.core.d.a.b) r0
                    int r1 = r0.f44575e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f44575e = r1
                    goto L18
                L13:
                    androidx.datastore.core.d$a$b r0 = new androidx.datastore.core.d$a$b
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f44573c
                    kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r0.f44575e
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L44
                    if (r2 == r4) goto L3c
                    if (r2 != r3) goto L34
                    java.lang.Object r7 = r0.f44572b
                    java.util.Iterator r7 = (java.util.Iterator) r7
                    java.lang.Object r8 = r0.f44571a
                    kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref.ObjectRef) r8
                    kotlin.ResultKt.n(r9)     // Catch: java.lang.Throwable -> L32
                    goto L69
                L32:
                    r9 = move-exception
                    goto L82
                L34:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L3c:
                    java.lang.Object r7 = r0.f44571a
                    java.util.List r7 = (java.util.List) r7
                    kotlin.ResultKt.n(r9)
                    goto L5e
                L44:
                    kotlin.ResultKt.n(r9)
                    java.util.ArrayList r9 = new java.util.ArrayList
                    r9.<init>()
                    androidx.datastore.core.d$a$c r2 = new androidx.datastore.core.d$a$c
                    r5 = 0
                    r2.<init>(r7, r9, r5)
                    r0.f44571a = r9
                    r0.f44575e = r4
                    java.lang.Object r7 = r8.a(r2, r0)
                    if (r7 != r1) goto L5d
                    goto L81
                L5d:
                    r7 = r9
                L5e:
                    kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
                    r8.<init>()
                    java.lang.Iterable r7 = (java.lang.Iterable) r7
                    java.util.Iterator r7 = r7.iterator()
                L69:
                    boolean r9 = r7.hasNext()
                    if (r9 == 0) goto L94
                    java.lang.Object r9 = r7.next()
                    kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
                    r0.f44571a = r8     // Catch: java.lang.Throwable -> L32
                    r0.f44572b = r7     // Catch: java.lang.Throwable -> L32
                    r0.f44575e = r3     // Catch: java.lang.Throwable -> L32
                    java.lang.Object r9 = r9.invoke(r0)     // Catch: java.lang.Throwable -> L32
                    if (r9 != r1) goto L69
                L81:
                    return r1
                L82:
                    T r2 = r8.f108336a
                    if (r2 != 0) goto L89
                    r8.f108336a = r9
                    goto L69
                L89:
                    kotlin.jvm.internal.Intrinsics.m(r2)
                    T r2 = r8.f108336a
                    java.lang.Throwable r2 = (java.lang.Throwable) r2
                    kotlin.ExceptionsKt.a(r2, r9)
                    goto L69
                L94:
                    T r7 = r8.f108336a
                    java.lang.Throwable r7 = (java.lang.Throwable) r7
                    if (r7 != 0) goto L9d
                    kotlin.Unit r7 = kotlin.Unit.f107790a
                    return r7
                L9d:
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.d.a.c(java.util.List, androidx.datastore.core.h, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @qd.l
            public final <T> Function2<h<T>, Continuation<? super Unit>, Object> b(@qd.l List<? extends androidx.datastore.core.c<T>> migrations) {
                Intrinsics.p(migrations, "migrations");
                return new C0382a(migrations, null);
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }
    }
package androidx.room;

import androidx.room.u1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: RoomDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a>\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086@¢\u0006\u0004\b\u0007\u0010\b\u001a>\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086@¢\u0006\u0004\b\t\u0010\b\u001a+\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"R", "Landroidx/room/u1;", "Lkotlin/Function2;", "Landroidx/room/v2;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Landroidx/room/u1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "", "", "migrationStartAndEndVersions", "migrationsNotRequiredFrom", "", "d", "(Ljava/util/Set;Ljava/util/Set;)V", "Landroidx/room/p;", "configuration", "c", "(Landroidx/room/u1;Landroidx/room/p;)V", "e", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/RoomDatabaseKt")
@SourceDebugExtension({"SMAP\nRoomDatabase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.kt\nandroidx/room/RoomDatabaseKt__RoomDatabaseKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,616:1\n1#2:617\n216#3,2:618\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.kt\nandroidx/room/RoomDatabaseKt__RoomDatabaseKt\n*L\n585#1:618,2\n*E\n"})
final /* synthetic */ class x1 {

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt", f = "RoomDatabase.kt", i = {0, 0}, l = {471, 471}, m = "useReaderConnection", n = {"$this$useReaderConnection", "block"}, s = {"L$0", "L$1"})
    static final class a<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f63000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f63001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f63002d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f63001c = obj;
            this.f63002d |= Integer.MIN_VALUE;
            return x1.a(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt$useReaderConnection$2", f = "RoomDatabase.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, s = {})
    static final class b<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1 f63004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<v2, Continuation<? super R>, Object> f63005c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(u1 u1Var, Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f63004b = u1Var;
            this.f63005c = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f63004b, this.f63005c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f63003a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            u1 u1Var = this.f63004b;
            Function2<v2, Continuation<? super R>, Object> function2 = this.f63005c;
            this.f63003a = 1;
            Object objQ0 = u1Var.q0(true, function2, this);
            return objQ0 == coroutineSingletons ? coroutineSingletons : objQ0;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super R> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt", f = "RoomDatabase.kt", i = {0, 0, 1}, l = {501, 501}, m = "useWriterConnection", n = {"$this$useWriterConnection", "block", "$this$useWriterConnection"}, s = {"L$0", "L$1", "L$0"})
    static final class c<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f63006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f63007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f63008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f63009d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f63008c = obj;
            this.f63009d |= Integer.MIN_VALUE;
            return x1.b(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: RoomDatabase.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2", f = "RoomDatabase.kt", i = {}, l = {502}, m = "invokeSuspend", n = {}, s = {})
    static final class d<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1 f63011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<v2, Continuation<? super R>, Object> f63012c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(u1 u1Var, Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f63011b = u1Var;
            this.f63012c = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f63011b, this.f63012c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f63010a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            u1 u1Var = this.f63011b;
            Function2<v2, Continuation<? super R>, Object> function2 = this.f63012c;
            this.f63010a = 1;
            Object objQ0 = u1Var.q0(false, function2, this);
            return objQ0 == coroutineSingletons ? coroutineSingletons : objQ0;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super R> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object a(@qd.l u1 u1Var, @qd.l Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f63002d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f63002d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objF = aVar.f63001c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f63002d;
        if (i11 == 0) {
            ResultKt.n(objF);
            aVar.f62999a = u1Var;
            aVar.f63000b = function2;
            aVar.f63002d = 1;
            objF = androidx.room.util.c.f(u1Var, false, aVar);
            if (objF != coroutineSingletons) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objF);
            return objF;
        }
        function2 = (Function2) aVar.f63000b;
        u1Var = (u1) aVar.f62999a;
        ResultKt.n(objF);
        CoroutineContext coroutineContextP = ((CoroutineContext) objF).P(z1.f63035a);
        b bVar = new b(u1Var, function2, null);
        aVar.f62999a = null;
        aVar.f63000b = null;
        aVar.f63002d = 2;
        Object objH = kotlinx.coroutines.i.h(coroutineContextP, bVar, aVar);
        return objH == coroutineSingletons ? coroutineSingletons : objH;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        if (r7 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object b(@qd.l u1 u1Var, @qd.l Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f63009d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f63009d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objF = cVar.f63008c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f63009d;
        if (i11 == 0) {
            ResultKt.n(objF);
            cVar.f63006a = u1Var;
            cVar.f63007b = function2;
            cVar.f63009d = 1;
            objF = androidx.room.util.c.f(u1Var, false, cVar);
            if (objF != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u1Var = (u1) cVar.f63006a;
            ResultKt.n(objF);
            u1Var.y().E();
            return objF;
        }
        function2 = (Function2) cVar.f63007b;
        u1Var = (u1) cVar.f63006a;
        ResultKt.n(objF);
        CoroutineContext coroutineContextP = ((CoroutineContext) objF).P(z1.f63035a);
        d dVar = new d(u1Var, function2, null);
        cVar.f63006a = u1Var;
        cVar.f63007b = null;
        cVar.f63009d = 2;
        objF = kotlinx.coroutines.i.h(coroutineContextP, dVar, cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009b, code lost:
    
        throw new java.lang.IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(@qd.l u1 u1Var, @qd.l p configuration) {
        Intrinsics.p(u1Var, "<this>");
        Intrinsics.p(configuration, "configuration");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<KClass<? extends androidx.room.migration.a>> setF = u1Var.F();
        int size = configuration.f62495s.size();
        boolean[] zArr = new boolean[size];
        Iterator<KClass<? extends androidx.room.migration.a>> it = setF.iterator();
        while (true) {
            int i10 = -1;
            if (!it.hasNext()) {
                int size2 = configuration.f62495s.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i11 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size2 = i11;
                        }
                    }
                }
                for (androidx.room.migration.b bVar : u1Var.n(linkedHashMap)) {
                    u1.e eVar = configuration.f62480d;
                    int i12 = bVar.f62466a;
                    int i13 = bVar.f62467b;
                    eVar.getClass();
                    if (!androidx.room.util.l.a(eVar, i12, i13)) {
                        configuration.f62480d.a(bVar);
                    }
                }
                return;
            }
            KClass<? extends androidx.room.migration.a> next = it.next();
            int size3 = configuration.f62495s.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i14 = size3 - 1;
                    if (next.M(configuration.f62495s.get(size3))) {
                        zArr[size3] = true;
                        i10 = size3;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        size3 = i14;
                    }
                }
            }
            if (i10 < 0) {
                throw new IllegalArgumentException(("A required auto migration spec (" + next.l() + ") is missing in the database configuration.").toString());
            }
            linkedHashMap.put(next, configuration.f62495s.get(i10));
        }
    }

    public static final void d(@qd.l Set<Integer> migrationStartAndEndVersions, @qd.l Set<Integer> migrationsNotRequiredFrom) {
        Intrinsics.p(migrationStartAndEndVersions, "migrationStartAndEndVersions");
        Intrinsics.p(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
        if (migrationStartAndEndVersions.isEmpty()) {
            return;
        }
        Iterator<Integer> it = migrationStartAndEndVersions.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ", iIntValue).toString());
            }
        }
    }

    public static final void e(@qd.l u1 u1Var, @qd.l p configuration) {
        Intrinsics.p(u1Var, "<this>");
        Intrinsics.p(configuration, "configuration");
        Map<KClass<?>, List<KClass<?>>> mapH = u1Var.H();
        boolean[] zArr = new boolean[configuration.f62494r.size()];
        for (Map.Entry entry : ((LinkedHashMap) mapH).entrySet()) {
            KClass kClass = (KClass) entry.getKey();
            for (KClass<?> kClass2 : (List) entry.getValue()) {
                int size = configuration.f62494r.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i10 = size - 1;
                        if (kClass2.M(configuration.f62494r.get(size))) {
                            zArr[size] = true;
                            break;
                        } else if (i10 < 0) {
                            break;
                        } else {
                            size = i10;
                        }
                    }
                    size = -1;
                } else {
                    size = -1;
                }
                if (size < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + kClass2.l() + ") for " + kClass.l() + " is missing in the database configuration.").toString());
                }
                u1Var.g(kClass2, configuration.f62494r.get(size));
            }
        }
        int size2 = configuration.f62494r.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i11 = size2 - 1;
            if (!zArr[size2]) {
                throw new IllegalArgumentException("Unexpected type converter " + configuration.f62494r.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
            if (i11 < 0) {
                return;
            } else {
                size2 = i11;
            }
        }
    }
}
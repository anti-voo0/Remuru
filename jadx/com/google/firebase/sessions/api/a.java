package com.google.firebase.sessions.api;

import androidx.annotation.m1;
import com.google.firebase.sessions.api.b;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.a;
import kotlinx.coroutines.sync.f;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FirebaseSessionsDependencies.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0010H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0015\u0010\u0003R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017RT\u0010\u001c\u001aB\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\r0\r \u001a* \u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\r0\r\u0018\u00010\u00100\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/google/firebase/sessions/api/a;", "", "<init>", "()V", "Lcom/google/firebase/sessions/api/b$a;", "subscriberName", "", "a", "(Lcom/google/firebase/sessions/api/b$a;)V", "Lcom/google/firebase/sessions/api/b;", "subscriber", "e", "(Lcom/google/firebase/sessions/api/b;)V", "Lcom/google/firebase/sessions/api/a$a;", "b", "(Lcom/google/firebase/sessions/api/b$a;)Lcom/google/firebase/sessions/api/a$a;", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lcom/google/firebase/sessions/api/b$a;)Lcom/google/firebase/sessions/api/b;", "f", "", "Ljava/lang/String;", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/util/Map;", "dependencies", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirebaseSessionsDependencies.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirebaseSessionsDependencies.kt\ncom/google/firebase/sessions/api/FirebaseSessionsDependencies\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,114:1\n442#2:115\n392#2:116\n1238#3,2:117\n1241#3:129\n107#4,10:119\n*S KotlinDebug\n*F\n+ 1 FirebaseSessionsDependencies.kt\ncom/google/firebase/sessions/api/FirebaseSessionsDependencies\n*L\n89#1:115\n89#1:116\n89#1:117,2\n89#1:129\n90#1:119,10\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final String f90188b = "SessionsDependencies";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f90187a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<b.a, C0972a> f90189c = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: renamed from: com.google.firebase.sessions.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FirebaseSessionsDependencies.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\tR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/google/firebase/sessions/api/a$a;", "", "Lkotlinx/coroutines/sync/a;", "mutex", "Lcom/google/firebase/sessions/api/b;", "subscriber", "<init>", "(Lkotlinx/coroutines/sync/a;Lcom/google/firebase/sessions/api/b;)V", "a", "()Lkotlinx/coroutines/sync/a;", "b", "()Lcom/google/firebase/sessions/api/b;", "c", "(Lkotlinx/coroutines/sync/a;Lcom/google/firebase/sessions/api/b;)Lcom/google/firebase/sessions/api/a$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/sync/a;", "e", "Lcom/google/firebase/sessions/api/b;", "f", "g", "(Lcom/google/firebase/sessions/api/b;)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class C0972a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final kotlinx.coroutines.sync.a f90190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @m
        private com.google.firebase.sessions.api.b f90191b;

        public C0972a(@l kotlinx.coroutines.sync.a mutex, @m com.google.firebase.sessions.api.b bVar) {
            Intrinsics.p(mutex, "mutex");
            this.f90190a = mutex;
            this.f90191b = bVar;
        }

        public static /* synthetic */ C0972a d(C0972a c0972a, kotlinx.coroutines.sync.a aVar, com.google.firebase.sessions.api.b bVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aVar = c0972a.f90190a;
            }
            if ((i10 & 2) != 0) {
                bVar = c0972a.f90191b;
            }
            return c0972a.c(aVar, bVar);
        }

        @l
        public final kotlinx.coroutines.sync.a a() {
            return this.f90190a;
        }

        @m
        public final com.google.firebase.sessions.api.b b() {
            return this.f90191b;
        }

        @l
        public final C0972a c(@l kotlinx.coroutines.sync.a mutex, @m com.google.firebase.sessions.api.b bVar) {
            Intrinsics.p(mutex, "mutex");
            return new C0972a(mutex, bVar);
        }

        @l
        public final kotlinx.coroutines.sync.a e() {
            return this.f90190a;
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0972a)) {
                return false;
            }
            C0972a c0972a = (C0972a) obj;
            return Intrinsics.g(this.f90190a, c0972a.f90190a) && Intrinsics.g(this.f90191b, c0972a.f90191b);
        }

        @m
        public final com.google.firebase.sessions.api.b f() {
            return this.f90191b;
        }

        public final void g(@m com.google.firebase.sessions.api.b bVar) {
            this.f90191b = bVar;
        }

        public int hashCode() {
            int iHashCode = this.f90190a.hashCode() * 31;
            com.google.firebase.sessions.api.b bVar = this.f90191b;
            return iHashCode + (bVar == null ? 0 : bVar.hashCode());
        }

        @l
        public String toString() {
            return "Dependency(mutex=" + this.f90190a + ", subscriber=" + this.f90191b + ')';
        }

        public /* synthetic */ C0972a(kotlinx.coroutines.sync.a aVar, com.google.firebase.sessions.api.b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar, (i10 & 2) != 0 ? null : bVar);
        }
    }

    /* JADX INFO: compiled from: FirebaseSessionsDependencies.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.api.FirebaseSessionsDependencies", f = "FirebaseSessionsDependencies.kt", i = {0, 0, 0}, l = {w.f117690k2}, m = "getRegisteredSubscribers$com_google_firebase_firebase_sessions", n = {"destination$iv$iv", "subscriberName", "$this$withLock_u24default$iv"}, s = {"L$0", "L$2", "L$3"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f90192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f90193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f90194c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f90195d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f90196e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f90197f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f90198g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f90200i;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f90198g = obj;
            this.f90200i |= Integer.MIN_VALUE;
            return a.this.c(this);
        }
    }

    private a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void a(@l b.a subscriberName) {
        Intrinsics.p(subscriberName, "subscriberName");
        if (subscriberName == b.a.PERFORMANCE) {
            throw new IllegalArgumentException("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
        }
        Map<b.a, C0972a> dependencies = f90189c;
        if (dependencies.containsKey(subscriberName)) {
            subscriberName.toString();
            return;
        }
        Intrinsics.o(dependencies, "dependencies");
        dependencies.put(subscriberName, new C0972a(new f(true), null, 2, 0 == true ? 1 : 0));
        subscriberName.toString();
    }

    private final C0972a b(b.a aVar) {
        Map<b.a, C0972a> dependencies = f90189c;
        Intrinsics.o(dependencies, "dependencies");
        C0972a c0972a = dependencies.get(aVar);
        if (c0972a != null) {
            return c0972a;
        }
        throw new IllegalStateException("Cannot get dependency " + aVar + ". Dependencies should be added at class load time.");
    }

    @JvmStatic
    public static final void e(@l com.google.firebase.sessions.api.b subscriber) {
        Intrinsics.p(subscriber, "subscriber");
        b.a aVarB = subscriber.b();
        C0972a c0972aB = f90187a.b(aVarB);
        if (c0972aB.f() != null) {
            Objects.toString(aVarB);
            return;
        }
        c0972aB.g(subscriber);
        Objects.toString(aVarB);
        a.C1204a.d(c0972aB.e(), null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x009f -> B:27:0x00a0). Please report as a decompilation issue!!! */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(@l Continuation<? super Map<b.a, ? extends com.google.firebase.sessions.api.b>> continuation) {
        b bVar;
        Iterator it;
        Map map;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f90200i;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f90200i = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f90198g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f90200i;
        if (i11 == 0) {
            ResultKt.n(obj);
            Map<b.a, C0972a> dependencies = f90189c;
            Intrinsics.o(dependencies, "dependencies");
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.j(dependencies.size()));
            it = dependencies.entrySet().iterator();
            map = linkedHashMap;
            if (it.hasNext()) {
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object key = bVar.f90197f;
            map = (Map) bVar.f90196e;
            kotlinx.coroutines.sync.a aVarE = (kotlinx.coroutines.sync.a) bVar.f90195d;
            b.a aVar = (b.a) bVar.f90194c;
            it = (Iterator) bVar.f90193b;
            Map map2 = (Map) bVar.f90192a;
            ResultKt.n(obj);
            try {
                com.google.firebase.sessions.api.b bVarD = f90187a.d(aVar);
                aVarE.i(null);
                map.put(key, bVarD);
                map = map2;
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    key = entry.getKey();
                    aVar = (b.a) entry.getKey();
                    aVarE = ((C0972a) entry.getValue()).e();
                    bVar.f90192a = map;
                    bVar.f90193b = it;
                    bVar.f90194c = aVar;
                    bVar.f90195d = aVarE;
                    bVar.f90196e = map;
                    bVar.f90197f = key;
                    bVar.f90200i = 1;
                    if (aVarE.h(null, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    map2 = map;
                    com.google.firebase.sessions.api.b bVarD2 = f90187a.d(aVar);
                    aVarE.i(null);
                    map.put(key, bVarD2);
                    map = map2;
                    if (it.hasNext()) {
                        return map;
                    }
                }
            } catch (Throwable th) {
                aVarE.i(null);
                throw th;
            }
        }
    }

    @l
    @m1
    public final com.google.firebase.sessions.api.b d(@l b.a subscriberName) {
        Intrinsics.p(subscriberName, "subscriberName");
        com.google.firebase.sessions.api.b bVarF = b(subscriberName).f();
        if (bVarF != null) {
            return bVarF;
        }
        throw new IllegalStateException("Subscriber " + subscriberName + " has not been registered.");
    }

    @m1
    public final void f() {
        f90189c.clear();
    }
}
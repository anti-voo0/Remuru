package com.google.firebase.sessions.settings;

import androidx.annotation.m1;
import androidx.datastore.preferences.core.d;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.j;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SettingsCache.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 32\u00020\u0001:\u00010B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000f\u001a\u00020\b\"\u0004\b\u0000\u0010\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0086@ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b&\u0010$J\u001d\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0086@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020\bH\u0081@ø\u0001\u0000¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"Lcom/google/firebase/sessions/settings/g;", "", "Landroidx/datastore/core/e;", "Landroidx/datastore/preferences/core/d;", "dataStore", "<init>", "(Landroidx/datastore/core/e;)V", "preferences", "", "r", "(Landroidx/datastore/preferences/core/d;)V", "T", "Landroidx/datastore/preferences/core/d$a;", "key", "value", "n", "(Landroidx/datastore/preferences/core/d$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "i", "()Z", "m", "()Ljava/lang/Boolean;", "", "l", "()Ljava/lang/Double;", "", "k", "()Ljava/lang/Integer;", "enabled", "t", "(Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rate", "o", "(Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timeoutInSeconds", "s", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheDurationInSeconds", "p", "", "cacheUpdatedTime", "q", "(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/datastore/core/e;", "Lcom/google/firebase/sessions/settings/e;", "b", "Lcom/google/firebase/sessions/settings/e;", "sessionConfigs", "c", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final androidx.datastore.core.e<androidx.datastore.preferences.core.d> f90398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.firebase.sessions.settings.e f90399b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    @Deprecated
    public static final String f90392d = "SettingsCache";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static final b f90391c = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final d.a<Boolean> f90393e = androidx.datastore.preferences.core.f.a("firebase_sessions_enabled");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private static final d.a<Double> f90394f = androidx.datastore.preferences.core.f.b("firebase_sessions_sampling_rate");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private static final d.a<Integer> f90395g = androidx.datastore.preferences.core.f.d("firebase_sessions_restart_timeout");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private static final d.a<Integer> f90396h = androidx.datastore.preferences.core.f.d("firebase_sessions_cache_duration");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    private static final d.a<Long> f90397i = androidx.datastore.preferences.core.f.e("firebase_sessions_cache_updated_time");

    /* JADX INFO: compiled from: SettingsCache.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.google.firebase.sessions.settings.SettingsCache$1", f = "SettingsCache.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f90400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f90401b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @l
        public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
            return g.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            g gVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f90401b;
            if (i10 == 0) {
                ResultKt.n(obj);
                g gVar2 = g.this;
                i data = gVar2.f90398a.getData();
                this.f90400a = gVar2;
                this.f90401b = 1;
                Object objU0 = k.u0(data, this);
                if (objU0 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                gVar = gVar2;
                obj = objU0;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gVar = (g) this.f90400a;
                ResultKt.n(obj);
            }
            gVar.r(((androidx.datastore.preferences.core.d) obj).e());
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@l r0 r0Var, @m Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SettingsCache.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\tR\u0014\u0010\u0016\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/sessions/settings/g$b;", "", "<init>", "()V", "Landroidx/datastore/preferences/core/d$a;", "", "SESSIONS_ENABLED", "Landroidx/datastore/preferences/core/d$a;", "e", "()Landroidx/datastore/preferences/core/d$a;", "", "SAMPLING_RATE", "d", "", "RESTART_TIMEOUT_SECONDS", "c", "CACHE_DURATION_SECONDS", "a", "", "CACHE_UPDATED_TIME", "b", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class b {
        private b() {
        }

        @l
        public final d.a<Integer> a() {
            return g.f90396h;
        }

        @l
        public final d.a<Long> b() {
            return g.f90397i;
        }

        @l
        public final d.a<Integer> c() {
            return g.f90395g;
        }

        @l
        public final d.a<Double> d() {
            return g.f90394f;
        }

        @l
        public final d.a<Boolean> e() {
            return g.f90393e;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SettingsCache.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.settings.SettingsCache", f = "SettingsCache.kt", i = {}, l = {w.P1}, m = "removeConfigs$com_google_firebase_firebase_sessions", n = {}, s = {})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f90403a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f90405c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f90403a = obj;
            this.f90405c |= Integer.MIN_VALUE;
            return g.this.j(this);
        }
    }

    /* JADX INFO: compiled from: SettingsCache.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/a;", "preferences", "", "<anonymous>", "(Landroidx/datastore/preferences/core/a;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.google.firebase.sessions.settings.SettingsCache$removeConfigs$2", f = "SettingsCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<androidx.datastore.preferences.core.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f90407b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @l
        public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
            d dVar = g.this.new d(continuation);
            dVar.f90407b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f90406a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            androidx.datastore.preferences.core.a aVar = (androidx.datastore.preferences.core.a) this.f90407b;
            aVar.g();
            g.this.r(aVar);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@l androidx.datastore.preferences.core.a aVar, @m Continuation<? super Unit> continuation) {
            return ((d) create(aVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SettingsCache.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.settings.SettingsCache", f = "SettingsCache.kt", i = {}, l = {w.f117665f2}, m = "updateConfigValue", n = {}, s = {})
    static final class e<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f90409a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f90411c;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f90409a = obj;
            this.f90411c |= Integer.MIN_VALUE;
            return g.this.n(null, null, this);
        }
    }

    /* JADX INFO: compiled from: SettingsCache.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/datastore/preferences/core/a;", "preferences", "", "<anonymous>", "(Landroidx/datastore/preferences/core/a;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2", f = "SettingsCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<androidx.datastore.preferences.core.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f90413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f90414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d.a<T> f90415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g f90416e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(T t10, d.a<T> aVar, g gVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f90414c = t10;
            this.f90415d = aVar;
            this.f90416e = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @l
        public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
            f fVar = new f(this.f90414c, this.f90415d, this.f90416e, continuation);
            fVar.f90413b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f90412a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            androidx.datastore.preferences.core.a aVar = (androidx.datastore.preferences.core.a) this.f90413b;
            T t10 = this.f90414c;
            if (t10 != 0) {
                aVar.o(this.f90415d, t10);
            } else {
                aVar.n(this.f90415d);
            }
            this.f90416e.r(aVar);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@l androidx.datastore.preferences.core.a aVar, @m Continuation<? super Unit> continuation) {
            return ((f) create(aVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public g(@l androidx.datastore.core.e<androidx.datastore.preferences.core.d> dataStore) throws InterruptedException {
        Intrinsics.p(dataStore, "dataStore");
        this.f90398a = dataStore;
        j.b(null, new a(null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object n(d.a<T> aVar, T t10, Continuation<? super Unit> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f90411c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f90411c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object obj = eVar.f90409a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f90411c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                androidx.datastore.core.e<androidx.datastore.preferences.core.d> eVar2 = this.f90398a;
                f fVar = new f(t10, aVar, this, null);
                eVar.f90411c = 1;
                if (androidx.datastore.preferences.core.g.a(eVar2, fVar, eVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
        } catch (IOException e10) {
            e10.toString();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(androidx.datastore.preferences.core.d dVar) {
        this.f90399b = new com.google.firebase.sessions.settings.e((Boolean) dVar.c(f90393e), (Double) dVar.c(f90394f), (Integer) dVar.c(f90395g), (Integer) dVar.c(f90396h), (Long) dVar.c(f90397i));
    }

    public final boolean i() {
        com.google.firebase.sessions.settings.e eVar = this.f90399b;
        if (eVar == null) {
            Intrinsics.S("sessionConfigs");
            throw null;
        }
        Long lI = eVar.i();
        com.google.firebase.sessions.settings.e eVar2 = this.f90399b;
        if (eVar2 != null) {
            Integer numH = eVar2.h();
            return lI == null || numH == null || (System.currentTimeMillis() - lI.longValue()) / ((long) 1000) >= ((long) numH.intValue());
        }
        Intrinsics.S("sessionConfigs");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @m
    @m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@l Continuation<? super Unit> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f90405c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f90405c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f90403a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f90405c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                androidx.datastore.core.e<androidx.datastore.preferences.core.d> eVar = this.f90398a;
                d dVar = new d(null);
                cVar.f90405c = 1;
                if (androidx.datastore.preferences.core.g.a(eVar, dVar, cVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
        } catch (IOException e10) {
            e10.toString();
        }
        return Unit.f107790a;
    }

    @m
    public final Integer k() {
        com.google.firebase.sessions.settings.e eVar = this.f90399b;
        if (eVar != null) {
            return eVar.k();
        }
        Intrinsics.S("sessionConfigs");
        throw null;
    }

    @m
    public final Double l() {
        com.google.firebase.sessions.settings.e eVar = this.f90399b;
        if (eVar != null) {
            return eVar.l();
        }
        Intrinsics.S("sessionConfigs");
        throw null;
    }

    @m
    public final Boolean m() {
        com.google.firebase.sessions.settings.e eVar = this.f90399b;
        if (eVar != null) {
            return eVar.j();
        }
        Intrinsics.S("sessionConfigs");
        throw null;
    }

    @m
    public final Object o(@m Double d10, @l Continuation<? super Unit> continuation) {
        Object objN = n(f90394f, d10, continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    @m
    public final Object p(@m Integer num, @l Continuation<? super Unit> continuation) {
        Object objN = n(f90396h, num, continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    @m
    public final Object q(@m Long l10, @l Continuation<? super Unit> continuation) {
        Object objN = n(f90397i, l10, continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    @m
    public final Object s(@m Integer num, @l Continuation<? super Unit> continuation) {
        Object objN = n(f90395g, num, continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    @m
    public final Object t(@m Boolean bool, @l Continuation<? super Unit> continuation) {
        Object objN = n(f90393e, bool, continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }
}
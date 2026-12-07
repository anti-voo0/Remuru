package com.google.firebase.sessions.settings;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import com.google.firebase.installations.k;
import com.google.firebase.o;
import com.google.firebase.sessions.d0;
import com.google.firebase.sessions.w;
import com.google.firebase.sessions.y;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SessionsSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B1\b\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0005\u0010\u0010B)\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001dH\u0086@ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0011\u0010%\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010\u0015\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\"\u0010&R\u001a\u0010\u001a\u001a\u00020\u00198Fø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006)"}, d2 = {"Lcom/google/firebase/sessions/settings/f;", "", "Lcom/google/firebase/sessions/settings/h;", "localOverrideSettings", "remoteSettings", "<init>", "(Lcom/google/firebase/sessions/settings/h;Lcom/google/firebase/sessions/settings/h;)V", "Landroid/content/Context;", "context", "Lkotlin/coroutines/CoroutineContext;", "blockingDispatcher", "backgroundDispatcher", "Lcom/google/firebase/installations/k;", "firebaseInstallationsApi", "Lcom/google/firebase/sessions/b;", "appInfo", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/installations/k;Lcom/google/firebase/sessions/b;)V", "Lcom/google/firebase/g;", "firebaseApp", "(Lcom/google/firebase/g;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/installations/k;)V", "", "samplingRate", "", "e", "(D)Z", "Lkotlin/time/Duration;", "sessionRestartTimeout", "f", "(J)Z", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/google/firebase/sessions/settings/h;", "b", "d", "()Z", "sessionsEnabled", "()D", "c", "()J", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final h f90383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final h f90384b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private static final String f90381d = "SessionsSettings";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final b f90380c = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final ReadOnlyProperty<Context, androidx.datastore.core.e<androidx.datastore.preferences.core.d>> f90382e = androidx.datastore.preferences.a.b(y.f90430a.b(), new u1.b(a.f90385b), null, null, 12, null);

    /* JADX INFO: compiled from: SessionsSettings.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/core/CorruptionException;", "ex", "Landroidx/datastore/preferences/core/d;", "d", "(Landroidx/datastore/core/CorruptionException;)Landroidx/datastore/preferences/core/d;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<CorruptionException, androidx.datastore.preferences.core.d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f90385b = new a(1);

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.datastore.preferences.core.d invoke(@l CorruptionException ex) {
            Intrinsics.p(ex, "ex");
            w.f90429a.e();
            return androidx.datastore.preferences.core.e.b();
        }
    }

    /* JADX INFO: compiled from: SessionsSettings.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/google/firebase/sessions/settings/f$b;", "", "<init>", "()V", "Landroid/content/Context;", "Landroidx/datastore/core/e;", "Landroidx/datastore/preferences/core/d;", "dataStore$delegate", "Lkotlin/properties/ReadOnlyProperty;", "b", "(Landroid/content/Context;)Landroidx/datastore/core/e;", "dataStore", "Lcom/google/firebase/sessions/settings/f;", "c", "()Lcom/google/firebase/sessions/settings/f;", "instance", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ KProperty<Object>[] f90386a = {Reflection.v(new PropertyReference2Impl(b.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final androidx.datastore.core.e<androidx.datastore.preferences.core.d> b(Context context) {
            return (androidx.datastore.core.e) f.f90382e.a(context, f90386a[0]);
        }

        @l
        public final f c() {
            Object objL = o.c(com.google.firebase.d.f89331a).l(f.class);
            Intrinsics.o(objL, "Firebase.app[SessionsSettings::class.java]");
            return (f) objL;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: SessionsSettings.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.settings.SessionsSettings", f = "SessionsSettings.kt", i = {0}, l = {138, 139}, m = "updateSettings", n = {"this"}, s = {"L$0"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f90387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f90388b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f90390d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f90388b = obj;
            this.f90390d |= Integer.MIN_VALUE;
            return f.this.g(this);
        }
    }

    public f(@l h localOverrideSettings, @l h remoteSettings) {
        Intrinsics.p(localOverrideSettings, "localOverrideSettings");
        Intrinsics.p(remoteSettings, "remoteSettings");
        this.f90383a = localOverrideSettings;
        this.f90384b = remoteSettings;
    }

    private final boolean e(double d10) {
        return 0.0d <= d10 && d10 <= 1.0d;
    }

    private final boolean f(long j10) {
        return Duration.N(j10) && Duration.I(j10);
    }

    public final double b() {
        Double dA = this.f90383a.a();
        if (dA != null) {
            double dDoubleValue = dA.doubleValue();
            if (e(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double dA2 = this.f90384b.a();
        if (dA2 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = dA2.doubleValue();
        if (e(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    public final long c() {
        Duration durationD = this.f90383a.d();
        if (durationD != null) {
            long jH0 = durationD.h0();
            if (f(jH0)) {
                return jH0;
            }
        }
        Duration durationD2 = this.f90384b.d();
        if (durationD2 != null) {
            long jH02 = durationD2.h0();
            if (f(jH02)) {
                return jH02;
            }
        }
        Duration.Companion companion = Duration.f108853b;
        return DurationKt.w(30, DurationUnit.MINUTES);
    }

    public final boolean d() {
        Boolean boolC = this.f90383a.c();
        if (boolC != null) {
            return boolC.booleanValue();
        }
        Boolean boolC2 = this.f90384b.c();
        if (boolC2 != null) {
            return boolC2.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r6.b(r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(@l Continuation<? super Unit> continuation) {
        c cVar;
        f fVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f90390d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f90390d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f90388b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f90390d;
        if (i11 == 0) {
            ResultKt.n(obj);
            h hVar = this.f90383a;
            cVar.f90387a = this;
            cVar.f90390d = 1;
            if (hVar.b(cVar) != coroutineSingletons) {
                fVar = this;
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
        fVar = (f) cVar.f90387a;
        ResultKt.n(obj);
        h hVar2 = fVar.f90384b;
        cVar.f90387a = null;
        cVar.f90390d = 2;
    }

    private f(Context context, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, k kVar, com.google.firebase.sessions.b bVar) {
        this(new com.google.firebase.sessions.settings.b(context), new com.google.firebase.sessions.settings.c(coroutineContext2, kVar, bVar, new d(bVar, coroutineContext, null, 4, null), f90380c.b(context)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(@l com.google.firebase.g firebaseApp, @l CoroutineContext blockingDispatcher, @l CoroutineContext backgroundDispatcher, @l k firebaseInstallationsApi) {
        Intrinsics.p(firebaseApp, "firebaseApp");
        Intrinsics.p(blockingDispatcher, "blockingDispatcher");
        Intrinsics.p(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.p(firebaseInstallationsApi, "firebaseInstallationsApi");
        Context contextN = firebaseApp.n();
        Intrinsics.o(contextN, "firebaseApp.applicationContext");
        this(contextN, blockingDispatcher, backgroundDispatcher, firebaseInstallationsApi, d0.f90256a.c(firebaseApp));
    }
}
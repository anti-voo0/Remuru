package com.google.firebase.sessions.settings;

import android.os.Build;
import androidx.annotation.m1;
import com.google.firebase.installations.k;
import com.google.firebase.sessions.t;
import com.tencent.mmkv.MMKV;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import org.json.JSONException;
import org.json.JSONObject;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RemoteSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u001bB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u0004\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010+R\u001f\u0010/\u001a\u0004\u0018\u00010-8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b \u0010.R\u0016\u00102\u001a\u0004\u0018\u0001008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u00101\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00063"}, d2 = {"Lcom/google/firebase/sessions/settings/c;", "Lcom/google/firebase/sessions/settings/h;", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "Lcom/google/firebase/installations/k;", "firebaseInstallationsApi", "Lcom/google/firebase/sessions/b;", "appInfo", "Lcom/google/firebase/sessions/settings/a;", "configsFetcher", "Landroidx/datastore/core/e;", "Landroidx/datastore/preferences/core/d;", "dataStore", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/installations/k;Lcom/google/firebase/sessions/b;Lcom/google/firebase/sessions/settings/a;Landroidx/datastore/core/e;)V", "", "s", "i", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "()Z", "g", "()V", "a", "Lkotlin/coroutines/CoroutineContext;", "Lcom/google/firebase/installations/k;", "c", "Lcom/google/firebase/sessions/b;", "d", "Lcom/google/firebase/sessions/settings/a;", "Lcom/google/firebase/sessions/settings/g;", "Lkotlin/Lazy;", "h", "()Lcom/google/firebase/sessions/settings/g;", "settingsCache", "Lkotlinx/coroutines/sync/a;", "f", "Lkotlinx/coroutines/sync/a;", "fetchInProgress", "()Ljava/lang/Boolean;", "sessionEnabled", "Lkotlin/time/Duration;", "()Lkotlin/time/Duration;", "sessionRestartTimeout", "", "()Ljava/lang/Double;", "samplingRate", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteSettings.kt\ncom/google/firebase/sessions/settings/RemoteSettings\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,164:1\n107#2,10:165\n*S KotlinDebug\n*F\n+ 1 RemoteSettings.kt\ncom/google/firebase/sessions/settings/RemoteSettings\n*L\n68#1:165,10\n*E\n"})
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final CoroutineContext f90343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final k f90344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final com.google.firebase.sessions.b f90345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final com.google.firebase.sessions.settings.a f90346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final Lazy f90347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final kotlinx.coroutines.sync.a f90348f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    @Deprecated
    public static final String f90341h = "SessionConfigFetcher";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    @Deprecated
    public static final String f90342i = "/";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private static final a f90340g = new a();

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/google/firebase/sessions/settings/c$a;", "", "<init>", "()V", "", "FORWARD_SLASH_STRING", "Ljava/lang/String;", "TAG", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.google.firebase.sessions.settings.RemoteSettings$clearCachedSettings$1", f = "RemoteSettings.kt", i = {}, l = {w.L2}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90349a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @l
        public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
            return c.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f90349a;
            if (i10 == 0) {
                ResultKt.n(obj);
                g gVarH = c.this.h();
                this.f90349a = 1;
                if (gVarH.j(this) == coroutineSingletons) {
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
        @m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@l r0 r0Var, @m Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.settings.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/google/firebase/sessions/settings/g;", "d", "()Lcom/google/firebase/sessions/settings/g;"}, k = 3, mv = {1, 8, 0})
    static final class C0976c extends Lambda implements Function0<g> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.datastore.core.e<androidx.datastore.preferences.core.d> f90351b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0976c(androidx.datastore.core.e<androidx.datastore.preferences.core.d> eVar) {
            super(0);
            this.f90351b = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            return new g(this.f90351b);
        }
    }

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.settings.RemoteSettings", f = "RemoteSettings.kt", i = {0, 0, 1, 1, 2}, l = {w.f117661e3, 76, w.G1}, m = "updateSettings", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f90352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f90353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f90354c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f90356e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f90354c = obj;
            this.f90356e |= Integer.MIN_VALUE;
            return c.this.b(this);
        }
    }

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", i = {0, 0, 0, 1, 1, 2}, l = {125, 128, 131, 133, 134, 136}, m = "invokeSuspend", n = {"sessionSamplingRate", "sessionTimeoutSeconds", "cacheDuration", "sessionSamplingRate", "cacheDuration", "cacheDuration"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    @SourceDebugExtension({"SMAP\nRemoteSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteSettings.kt\ncom/google/firebase/sessions/settings/RemoteSettings$updateSettings$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n1#2:165\n*E\n"})
    static final class e extends SuspendLambda implements Function2<JSONObject, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f90357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f90358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f90359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f90360d;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @l
        public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
            e eVar = c.this.new e(continuation);
            eVar.f90360d = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:51:0x0133, code lost:
        
            if (r12.p(r0, r11) == r4) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0176, code lost:
        
            if (r12.q(r2, r11) == r4) goto L61;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00d3  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x011c  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0139  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x013c  */
        /* JADX WARN: Type inference failed for: r12v9, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Double] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@l Object obj) throws JSONException {
            Ref.ObjectRef objectRef;
            Boolean bool;
            Ref.ObjectRef objectRef2;
            Ref.ObjectRef objectRef3;
            Ref.ObjectRef objectRef4;
            Ref.ObjectRef objectRef5;
            Unit unit;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (this.f90359c) {
                case 0:
                    ResultKt.n(obj);
                    JSONObject jSONObject = (JSONObject) this.f90360d;
                    Objects.toString(jSONObject);
                    Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                    objectRef = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
                    if (jSONObject.has("app_quality")) {
                        Object obj2 = jSONObject.get("app_quality");
                        Intrinsics.n(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject2 = (JSONObject) obj2;
                        try {
                            bool = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                            try {
                                if (jSONObject2.has("sampling_rate")) {
                                    objectRef6.f108336a = (Double) jSONObject2.get("sampling_rate");
                                }
                                if (jSONObject2.has("session_timeout_seconds")) {
                                    objectRef.f108336a = (Integer) jSONObject2.get("session_timeout_seconds");
                                }
                                if (jSONObject2.has("cache_duration")) {
                                    objectRef7.f108336a = (Integer) jSONObject2.get("cache_duration");
                                }
                                break;
                            } catch (JSONException unused) {
                            }
                        } catch (JSONException unused2) {
                            bool = null;
                        }
                        if (bool == null) {
                            g gVarH = c.this.h();
                            this.f90360d = objectRef6;
                            this.f90357a = objectRef;
                            this.f90358b = objectRef7;
                            this.f90359c = 1;
                            if (gVarH.t(bool, this) != coroutineSingletons) {
                                objectRef4 = objectRef6;
                                objectRef5 = objectRef;
                                objectRef3 = objectRef7;
                                objectRef = objectRef5;
                                objectRef2 = objectRef4;
                                if (((Integer) objectRef.f108336a) != null) {
                                    g gVarH2 = c.this.h();
                                    Integer num = (Integer) objectRef.f108336a;
                                    this.f90360d = objectRef2;
                                    this.f90357a = objectRef3;
                                    this.f90358b = null;
                                    this.f90359c = 2;
                                    if (gVarH2.s(num, this) != coroutineSingletons) {
                                    }
                                }
                                if (((Double) objectRef2.f108336a) != null) {
                                    g gVarH3 = c.this.h();
                                    Double d10 = (Double) objectRef2.f108336a;
                                    this.f90360d = objectRef3;
                                    this.f90357a = null;
                                    this.f90358b = null;
                                    this.f90359c = 3;
                                    if (gVarH3.o(d10, this) != coroutineSingletons) {
                                    }
                                }
                                if (((Integer) objectRef3.f108336a) == null) {
                                    unit = null;
                                    if (unit == null) {
                                        g gVarH4 = c.this.h();
                                        Integer num2 = new Integer(MMKV.f95338p);
                                        this.f90360d = null;
                                        this.f90357a = null;
                                        this.f90358b = null;
                                        this.f90359c = 5;
                                        if (gVarH4.p(num2, this) != coroutineSingletons) {
                                        }
                                    }
                                    g gVarH5 = c.this.h();
                                    Long l10 = new Long(System.currentTimeMillis());
                                    this.f90360d = null;
                                    this.f90357a = null;
                                    this.f90358b = null;
                                    this.f90359c = 6;
                                } else {
                                    g gVarH6 = c.this.h();
                                    Integer num3 = (Integer) objectRef3.f108336a;
                                    this.f90360d = null;
                                    this.f90357a = null;
                                    this.f90358b = null;
                                    this.f90359c = 4;
                                }
                                break;
                            }
                            return coroutineSingletons;
                        }
                        objectRef2 = objectRef6;
                        objectRef3 = objectRef7;
                        if (((Integer) objectRef.f108336a) != null) {
                        }
                        if (((Double) objectRef2.f108336a) != null) {
                        }
                        if (((Integer) objectRef3.f108336a) == null) {
                        }
                    }
                    bool = null;
                    if (bool == null) {
                    }
                    break;
                case 1:
                    objectRef3 = (Ref.ObjectRef) this.f90358b;
                    objectRef5 = (Ref.ObjectRef) this.f90357a;
                    objectRef4 = (Ref.ObjectRef) this.f90360d;
                    ResultKt.n(obj);
                    objectRef = objectRef5;
                    objectRef2 = objectRef4;
                    if (((Integer) objectRef.f108336a) != null) {
                    }
                    if (((Double) objectRef2.f108336a) != null) {
                    }
                    if (((Integer) objectRef3.f108336a) == null) {
                    }
                    break;
                case 2:
                    objectRef3 = (Ref.ObjectRef) this.f90357a;
                    objectRef2 = (Ref.ObjectRef) this.f90360d;
                    ResultKt.n(obj);
                    if (((Double) objectRef2.f108336a) != null) {
                    }
                    if (((Integer) objectRef3.f108336a) == null) {
                    }
                    break;
                case 3:
                    objectRef3 = (Ref.ObjectRef) this.f90360d;
                    ResultKt.n(obj);
                    if (((Integer) objectRef3.f108336a) == null) {
                    }
                    break;
                case 4:
                    ResultKt.n(obj);
                    unit = Unit.f107790a;
                    if (unit == null) {
                    }
                    g gVarH52 = c.this.h();
                    Long l102 = new Long(System.currentTimeMillis());
                    this.f90360d = null;
                    this.f90357a = null;
                    this.f90358b = null;
                    this.f90359c = 6;
                    break;
                case 5:
                    ResultKt.n(obj);
                    g gVarH522 = c.this.h();
                    Long l1022 = new Long(System.currentTimeMillis());
                    this.f90360d = null;
                    this.f90357a = null;
                    this.f90358b = null;
                    this.f90359c = 6;
                    break;
                case 6:
                    ResultKt.n(obj);
                    return Unit.f107790a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@l JSONObject jSONObject, @m Continuation<? super Unit> continuation) {
            return ((e) create(jSONObject, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "msg", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2", f = "RemoteSettings.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f90363b;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @l
        public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
            f fVar = new f(2, continuation);
            fVar.f90363b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f90362a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@l String str, @m Continuation<? super Unit> continuation) {
            return ((f) create(str, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public c(@l CoroutineContext backgroundDispatcher, @l k firebaseInstallationsApi, @l com.google.firebase.sessions.b appInfo, @l com.google.firebase.sessions.settings.a configsFetcher, @l androidx.datastore.core.e<androidx.datastore.preferences.core.d> dataStore) {
        Intrinsics.p(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.p(firebaseInstallationsApi, "firebaseInstallationsApi");
        Intrinsics.p(appInfo, "appInfo");
        Intrinsics.p(configsFetcher, "configsFetcher");
        Intrinsics.p(dataStore, "dataStore");
        this.f90343a = backgroundDispatcher;
        this.f90344b = firebaseInstallationsApi;
        this.f90345c = appInfo;
        this.f90346d = configsFetcher;
        this.f90347e = LazyKt.c(new C0976c(dataStore));
        this.f90348f = kotlinx.coroutines.sync.g.b(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g h() {
        return (g) this.f90347e.getValue();
    }

    private final String i(String str) {
        return new Regex("/").p(str, "");
    }

    @Override // com.google.firebase.sessions.settings.h
    @m
    public Double a() {
        return h().l();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00be A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #2 {all -> 0x004b, blocks: (B:21:0x0046, B:47:0x00b0, B:49:0x00be, B:52:0x00c4), top: B:64:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c4 A[Catch: all -> 0x004b, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x004b, blocks: (B:21:0x0046, B:47:0x00b0, B:49:0x00be, B:52:0x00c4), top: B:64:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.firebase.sessions.settings.h
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@l Continuation<? super Unit> continuation) throws Throwable {
        d dVar;
        kotlinx.coroutines.sync.a aVar;
        c cVar;
        kotlinx.coroutines.sync.a aVar2;
        Throwable th;
        kotlinx.coroutines.sync.a aVar3;
        String strB;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f90356e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f90356e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f90354c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f90356e;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                if (!this.f90348f.c() && !h().i()) {
                    return Unit.f107790a;
                }
                aVar = this.f90348f;
                dVar.f90352a = this;
                dVar.f90353b = aVar;
                dVar.f90356e = 1;
                if (aVar.h(null, dVar) != coroutineSingletons) {
                    cVar = this;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (kotlinx.coroutines.sync.a) dVar.f90352a;
                    try {
                        ResultKt.n(obj);
                        Unit unit = Unit.f107790a;
                        aVar2.i(null);
                        return unit;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.i(null);
                        throw th;
                    }
                }
                aVar3 = (kotlinx.coroutines.sync.a) dVar.f90353b;
                cVar = (c) dVar.f90352a;
                try {
                    ResultKt.n(obj);
                    strB = ((t) obj).b();
                    if (!Intrinsics.g(strB, "")) {
                        Unit unit2 = Unit.f107790a;
                        aVar3.i(null);
                        return unit2;
                    }
                    Pair pair = new Pair("X-Crashlytics-Installation-ID", strB);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
                    Pair pair2 = new Pair("X-Crashlytics-Device-Model", cVar.i(String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2))));
                    String INCREMENTAL = Build.VERSION.INCREMENTAL;
                    Intrinsics.o(INCREMENTAL, "INCREMENTAL");
                    Pair pair3 = new Pair("X-Crashlytics-OS-Build-Version", cVar.i(INCREMENTAL));
                    String RELEASE = Build.VERSION.RELEASE;
                    Intrinsics.o(RELEASE, "RELEASE");
                    Map mapW = MapsKt.W(pair, pair2, pair3, new Pair("X-Crashlytics-OS-Display-Version", cVar.i(RELEASE)), new Pair("X-Crashlytics-API-Client-Version", cVar.f90345c.n()));
                    com.google.firebase.sessions.settings.a aVar4 = cVar.f90346d;
                    e eVar = cVar.new e(null);
                    f fVar = new f(2, null);
                    dVar.f90352a = aVar3;
                    dVar.f90353b = null;
                    dVar.f90356e = 3;
                    if (aVar4.a(mapW, eVar, fVar, dVar) != coroutineSingletons) {
                        aVar2 = aVar3;
                        Unit unit3 = Unit.f107790a;
                        aVar2.i(null);
                        return unit3;
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    aVar2 = aVar3;
                    aVar2.i(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar5 = (kotlinx.coroutines.sync.a) dVar.f90353b;
            cVar = (c) dVar.f90352a;
            ResultKt.n(obj);
            aVar = aVar5;
            if (!cVar.h().i()) {
                Unit unit4 = Unit.f107790a;
                aVar.i(null);
                return unit4;
            }
            t.a aVar6 = t.f90417c;
            k kVar = cVar.f90344b;
            dVar.f90352a = cVar;
            dVar.f90353b = aVar;
            dVar.f90356e = 2;
            Object objA = aVar6.a(kVar, dVar);
            if (objA != coroutineSingletons) {
                aVar3 = aVar;
                obj = objA;
                strB = ((t) obj).b();
                if (!Intrinsics.g(strB, "")) {
                }
            }
            return coroutineSingletons;
        } catch (Throwable th4) {
            aVar2 = aVar;
            th = th4;
            aVar2.i(null);
            throw th;
        }
    }

    @Override // com.google.firebase.sessions.settings.h
    @m
    public Boolean c() {
        return h().m();
    }

    @Override // com.google.firebase.sessions.settings.h
    @m
    public Duration d() {
        Integer numK = h().k();
        if (numK == null) {
            return null;
        }
        Duration.Companion companion = Duration.f108853b;
        return Duration.f(DurationKt.w(numK.intValue(), DurationUnit.SECONDS));
    }

    @Override // com.google.firebase.sessions.settings.h
    public boolean e() {
        return h().i();
    }

    @m1
    public final void g() {
        kotlinx.coroutines.k.f(s0.a(this.f90343a), null, null, new b(null), 3, null);
    }
}
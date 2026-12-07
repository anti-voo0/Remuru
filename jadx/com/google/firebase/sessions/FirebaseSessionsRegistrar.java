package com.google.firebase.sessions;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirebaseSessionsRegistrar.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lcom/google/firebase/components/c;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @qd.l
    private static final String LIBRARY_NAME = "fire-sessions";

    @qd.l
    private static final a Companion = new a();

    @qd.l
    private static final com.google.firebase.components.a0<com.google.firebase.g> firebaseApp = com.google.firebase.components.a0.b(com.google.firebase.g.class);

    @qd.l
    private static final com.google.firebase.components.a0<com.google.firebase.installations.k> firebaseInstallationsApi = com.google.firebase.components.a0.b(com.google.firebase.installations.k.class);

    @qd.l
    private static final com.google.firebase.components.a0<kotlinx.coroutines.m0> backgroundDispatcher = new com.google.firebase.components.a0<>(e6.a.class, kotlinx.coroutines.m0.class);

    @qd.l
    private static final com.google.firebase.components.a0<kotlinx.coroutines.m0> blockingDispatcher = new com.google.firebase.components.a0<>(e6.b.class, kotlinx.coroutines.m0.class);

    @qd.l
    private static final com.google.firebase.components.a0<com.google.android.datatransport.m> transportFactory = com.google.firebase.components.a0.b(com.google.android.datatransport.m.class);

    @qd.l
    private static final com.google.firebase.components.a0<com.google.firebase.sessions.settings.f> sessionsSettings = com.google.firebase.components.a0.b(com.google.firebase.sessions.settings.f.class);

    @qd.l
    private static final com.google.firebase.components.a0<k0> sessionLifecycleServiceBinder = com.google.firebase.components.a0.b(k0.class);

    /* JADX INFO: compiled from: FirebaseSessionsRegistrar.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\"\u0010\u000e\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\r0\r0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u000f0\u000f0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\"\u0010\u0012\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00110\u00110\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00130\u00130\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00150\u00150\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;", "", "<init>", "()V", "", "LIBRARY_NAME", "Ljava/lang/String;", "Lcom/google/firebase/components/a0;", "Lkotlinx/coroutines/m0;", "kotlin.jvm.PlatformType", "backgroundDispatcher", "Lcom/google/firebase/components/a0;", "blockingDispatcher", "Lcom/google/firebase/g;", "firebaseApp", "Lcom/google/firebase/installations/k;", "firebaseInstallationsApi", "Lcom/google/firebase/sessions/k0;", "sessionLifecycleServiceBinder", "Lcom/google/firebase/sessions/settings/f;", "sessionsSettings", "Lcom/google/android/datatransport/m;", "transportFactory", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l getComponents$lambda$0(com.google.firebase.components.d dVar) {
        Object objI = dVar.i(firebaseApp);
        Intrinsics.o(objI, "container[firebaseApp]");
        Object objI2 = dVar.i(sessionsSettings);
        Intrinsics.o(objI2, "container[sessionsSettings]");
        Object objI3 = dVar.i(backgroundDispatcher);
        Intrinsics.o(objI3, "container[backgroundDispatcher]");
        Object objI4 = dVar.i(sessionLifecycleServiceBinder);
        Intrinsics.o(objI4, "container[sessionLifecycleServiceBinder]");
        return new l((com.google.firebase.g) objI, (com.google.firebase.sessions.settings.f) objI2, (CoroutineContext) objI3, (k0) objI4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final g0 getComponents$lambda$1(com.google.firebase.components.d dVar) {
        return new g0(o0.f90333a, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 getComponents$lambda$2(com.google.firebase.components.d dVar) {
        Object objI = dVar.i(firebaseApp);
        Intrinsics.o(objI, "container[firebaseApp]");
        Object objI2 = dVar.i(firebaseInstallationsApi);
        Intrinsics.o(objI2, "container[firebaseInstallationsApi]");
        Object objI3 = dVar.i(sessionsSettings);
        Intrinsics.o(objI3, "container[sessionsSettings]");
        r6.b bVarF = dVar.f(transportFactory);
        Intrinsics.o(bVarF, "container.getProvider(transportFactory)");
        h hVar = new h(bVarF);
        Object objI4 = dVar.i(backgroundDispatcher);
        Intrinsics.o(objI4, "container[backgroundDispatcher]");
        return new f0((com.google.firebase.g) objI, (com.google.firebase.installations.k) objI2, (com.google.firebase.sessions.settings.f) objI3, hVar, (CoroutineContext) objI4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.google.firebase.sessions.settings.f getComponents$lambda$3(com.google.firebase.components.d dVar) {
        Object objI = dVar.i(firebaseApp);
        Intrinsics.o(objI, "container[firebaseApp]");
        Object objI2 = dVar.i(blockingDispatcher);
        Intrinsics.o(objI2, "container[blockingDispatcher]");
        Object objI3 = dVar.i(backgroundDispatcher);
        Intrinsics.o(objI3, "container[backgroundDispatcher]");
        Object objI4 = dVar.i(firebaseInstallationsApi);
        Intrinsics.o(objI4, "container[firebaseInstallationsApi]");
        return new com.google.firebase.sessions.settings.f((com.google.firebase.g) objI, (CoroutineContext) objI2, (CoroutineContext) objI3, (com.google.firebase.installations.k) objI4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z getComponents$lambda$4(com.google.firebase.components.d dVar) {
        Context contextN = ((com.google.firebase.g) dVar.i(firebaseApp)).n();
        Intrinsics.o(contextN, "container[firebaseApp].applicationContext");
        Object objI = dVar.i(backgroundDispatcher);
        Intrinsics.o(objI, "container[backgroundDispatcher]");
        return new a0(contextN, (CoroutineContext) objI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k0 getComponents$lambda$5(com.google.firebase.components.d dVar) {
        Object objI = dVar.i(firebaseApp);
        Intrinsics.o(objI, "container[firebaseApp]");
        return new l0((com.google.firebase.g) objI);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @qd.l
    public List<com.google.firebase.components.c<? extends Object>> getComponents() {
        c.b bVarH = com.google.firebase.components.c.h(l.class);
        bVarH.h("fire-sessions");
        com.google.firebase.components.a0<com.google.firebase.g> a0Var = firebaseApp;
        bVarH.b(com.google.firebase.components.q.l(a0Var));
        com.google.firebase.components.a0<com.google.firebase.sessions.settings.f> a0Var2 = sessionsSettings;
        bVarH.b(com.google.firebase.components.q.l(a0Var2));
        com.google.firebase.components.a0<kotlinx.coroutines.m0> a0Var3 = backgroundDispatcher;
        bVarH.b(com.google.firebase.components.q.l(a0Var3));
        bVarH.b(com.google.firebase.components.q.l(sessionLifecycleServiceBinder));
        bVarH.f(new n());
        bVarH.e();
        com.google.firebase.components.c cVarD = bVarH.d();
        c.b bVarH2 = com.google.firebase.components.c.h(g0.class);
        bVarH2.h("session-generator");
        bVarH2.f(new o());
        com.google.firebase.components.c cVarD2 = bVarH2.d();
        c.b bVarH3 = com.google.firebase.components.c.h(e0.class);
        bVarH3.h("session-publisher");
        bVarH3.b(com.google.firebase.components.q.l(a0Var));
        com.google.firebase.components.a0<com.google.firebase.installations.k> a0Var4 = firebaseInstallationsApi;
        bVarH3.b(com.google.firebase.components.q.l(a0Var4));
        bVarH3.b(com.google.firebase.components.q.l(a0Var2));
        bVarH3.b(com.google.firebase.components.q.n(transportFactory));
        bVarH3.b(com.google.firebase.components.q.l(a0Var3));
        bVarH3.f(new p());
        com.google.firebase.components.c cVarD3 = bVarH3.d();
        c.b bVarH4 = com.google.firebase.components.c.h(com.google.firebase.sessions.settings.f.class);
        bVarH4.h("sessions-settings");
        bVarH4.b(com.google.firebase.components.q.l(a0Var));
        bVarH4.b(com.google.firebase.components.q.l(blockingDispatcher));
        bVarH4.b(com.google.firebase.components.q.l(a0Var3));
        bVarH4.b(com.google.firebase.components.q.l(a0Var4));
        bVarH4.f(new q());
        com.google.firebase.components.c cVarD4 = bVarH4.d();
        c.b bVarH5 = com.google.firebase.components.c.h(z.class);
        bVarH5.h("sessions-datastore");
        bVarH5.b(com.google.firebase.components.q.l(a0Var));
        bVarH5.b(com.google.firebase.components.q.l(a0Var3));
        bVarH5.f(new r());
        com.google.firebase.components.c cVarD5 = bVarH5.d();
        c.b bVarH6 = com.google.firebase.components.c.h(k0.class);
        bVarH6.h("sessions-service-binder");
        bVarH6.b(com.google.firebase.components.q.l(a0Var));
        bVarH6.f(new s());
        return CollectionsKt.Q(cVarD, cVarD2, cVarD3, cVarD4, cVarD5, bVarH6.d(), com.google.firebase.platforminfo.h.b("fire-sessions", "2.0.3"));
    }
}
package com.google.firebase.sessions;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.sessions.api.b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionEvents.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJO\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/google/firebase/sessions/d0;", "", "<init>", "()V", "Lcom/google/firebase/sessions/api/b;", "subscriber", "Lcom/google/firebase/sessions/e;", "e", "(Lcom/google/firebase/sessions/api/b;)Lcom/google/firebase/sessions/e;", "Lcom/google/firebase/g;", "firebaseApp", "Lcom/google/firebase/sessions/b0;", "sessionDetails", "Lcom/google/firebase/sessions/settings/f;", "sessionsSettings", "", "Lcom/google/firebase/sessions/api/b$a;", "subscribers", "", "firebaseInstallationId", "firebaseAuthenticationToken", "Lcom/google/firebase/sessions/c0;", "a", "(Lcom/google/firebase/g;Lcom/google/firebase/sessions/b0;Lcom/google/firebase/sessions/settings/f;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/sessions/c0;", "Lcom/google/firebase/sessions/b;", "c", "(Lcom/google/firebase/g;)Lcom/google/firebase/sessions/b;", "Lcom/google/firebase/encoders/a;", "b", "Lcom/google/firebase/encoders/a;", "d", "()Lcom/google/firebase/encoders/a;", "SESSION_EVENT_ENCODER", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final d0 f90256a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final com.google.firebase.encoders.a f90257b;

    static {
        com.google.firebase.encoders.json.e eVar = new com.google.firebase.encoders.json.e();
        c.f90213b.a(eVar);
        eVar.l(true);
        f90257b = eVar.j();
    }

    private d0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ c0 b(d0 d0Var, com.google.firebase.g gVar, b0 b0Var, com.google.firebase.sessions.settings.f fVar, Map map, String str, String str2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            map = MapsKt.z();
        }
        return d0Var.a(gVar, b0Var, fVar, map, (i10 & 16) != 0 ? "" : str, (i10 & 32) != 0 ? "" : str2);
    }

    private final e e(com.google.firebase.sessions.api.b bVar) {
        return bVar == null ? e.COLLECTION_SDK_NOT_INSTALLED : bVar.a() ? e.COLLECTION_ENABLED : e.COLLECTION_DISABLED;
    }

    @qd.l
    public final c0 a(@qd.l com.google.firebase.g firebaseApp, @qd.l b0 sessionDetails, @qd.l com.google.firebase.sessions.settings.f sessionsSettings, @qd.l Map<b.a, ? extends com.google.firebase.sessions.api.b> subscribers, @qd.l String firebaseInstallationId, @qd.l String firebaseAuthenticationToken) {
        Intrinsics.p(firebaseApp, "firebaseApp");
        Intrinsics.p(sessionDetails, "sessionDetails");
        Intrinsics.p(sessionsSettings, "sessionsSettings");
        Intrinsics.p(subscribers, "subscribers");
        Intrinsics.p(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.p(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        return new c0(j.SESSION_START, new h0(sessionDetails.h(), sessionDetails.g(), sessionDetails.i(), sessionDetails.j(), new f(e(subscribers.get(b.a.PERFORMANCE)), e(subscribers.get(b.a.CRASHLYTICS)), sessionsSettings.b()), firebaseInstallationId, firebaseAuthenticationToken), c(firebaseApp));
    }

    @qd.l
    public final b c(@qd.l com.google.firebase.g firebaseApp) throws PackageManager.NameNotFoundException {
        Intrinsics.p(firebaseApp, "firebaseApp");
        Context contextN = firebaseApp.n();
        Intrinsics.o(contextN, "firebaseApp.applicationContext");
        String packageName = contextN.getPackageName();
        PackageInfo packageInfo = contextN.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(com.google.firebase.crashlytics.internal.common.a.a(packageInfo)) : String.valueOf(packageInfo.versionCode);
        String strJ = firebaseApp.s().j();
        Intrinsics.o(strJ, "firebaseApp.options.applicationId");
        String MODEL = Build.MODEL;
        Intrinsics.o(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.o(RELEASE, "RELEASE");
        u uVar = u.LOG_ENVIRONMENT_PROD;
        Intrinsics.o(packageName, "packageName");
        String str = packageInfo.versionName;
        String str2 = str == null ? strValueOf : str;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.o(MANUFACTURER, "MANUFACTURER");
        w wVar = w.f90429a;
        Context contextN2 = firebaseApp.n();
        Intrinsics.o(contextN2, "firebaseApp.applicationContext");
        v vVarD = wVar.d(contextN2);
        Context contextN3 = firebaseApp.n();
        Intrinsics.o(contextN3, "firebaseApp.applicationContext");
        return new b(strJ, MODEL, "2.0.3", RELEASE, uVar, new a(packageName, str2, strValueOf, MANUFACTURER, vVarD, wVar.c(contextN3)));
    }

    @qd.l
    public final com.google.firebase.encoders.a d() {
        return f90257b;
    }
}
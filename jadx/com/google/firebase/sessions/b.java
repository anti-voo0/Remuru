package com.google.firebase.sessions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JL\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b#\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lcom/google/firebase/sessions/b;", "", "", "appId", "deviceModel", "sessionSdkVersion", "osVersion", "Lcom/google/firebase/sessions/u;", "logEnvironment", "Lcom/google/firebase/sessions/a;", "androidAppInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/sessions/u;Lcom/google/firebase/sessions/a;)V", "a", "()Ljava/lang/String;", "b", "c", "d", "e", "()Lcom/google/firebase/sessions/u;", "f", "()Lcom/google/firebase/sessions/a;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/sessions/u;Lcom/google/firebase/sessions/a;)Lcom/google/firebase/sessions/b;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "j", "k", "n", "m", "Lcom/google/firebase/sessions/u;", "l", "Lcom/google/firebase/sessions/a;", "i", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f90202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f90203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f90204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f90205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final u f90206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final a f90207f;

    public b(@qd.l String appId, @qd.l String deviceModel, @qd.l String sessionSdkVersion, @qd.l String osVersion, @qd.l u logEnvironment, @qd.l a androidAppInfo) {
        Intrinsics.p(appId, "appId");
        Intrinsics.p(deviceModel, "deviceModel");
        Intrinsics.p(sessionSdkVersion, "sessionSdkVersion");
        Intrinsics.p(osVersion, "osVersion");
        Intrinsics.p(logEnvironment, "logEnvironment");
        Intrinsics.p(androidAppInfo, "androidAppInfo");
        this.f90202a = appId;
        this.f90203b = deviceModel;
        this.f90204c = sessionSdkVersion;
        this.f90205d = osVersion;
        this.f90206e = logEnvironment;
        this.f90207f = androidAppInfo;
    }

    public static /* synthetic */ b h(b bVar, String str, String str2, String str3, String str4, u uVar, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f90202a;
        }
        if ((i10 & 2) != 0) {
            str2 = bVar.f90203b;
        }
        if ((i10 & 4) != 0) {
            str3 = bVar.f90204c;
        }
        if ((i10 & 8) != 0) {
            str4 = bVar.f90205d;
        }
        if ((i10 & 16) != 0) {
            uVar = bVar.f90206e;
        }
        if ((i10 & 32) != 0) {
            aVar = bVar.f90207f;
        }
        u uVar2 = uVar;
        a aVar2 = aVar;
        return bVar.g(str, str2, str3, str4, uVar2, aVar2);
    }

    @qd.l
    public final String a() {
        return this.f90202a;
    }

    @qd.l
    public final String b() {
        return this.f90203b;
    }

    @qd.l
    public final String c() {
        return this.f90204c;
    }

    @qd.l
    public final String d() {
        return this.f90205d;
    }

    @qd.l
    public final u e() {
        return this.f90206e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.g(this.f90202a, bVar.f90202a) && Intrinsics.g(this.f90203b, bVar.f90203b) && Intrinsics.g(this.f90204c, bVar.f90204c) && Intrinsics.g(this.f90205d, bVar.f90205d) && this.f90206e == bVar.f90206e && Intrinsics.g(this.f90207f, bVar.f90207f);
    }

    @qd.l
    public final a f() {
        return this.f90207f;
    }

    @qd.l
    public final b g(@qd.l String appId, @qd.l String deviceModel, @qd.l String sessionSdkVersion, @qd.l String osVersion, @qd.l u logEnvironment, @qd.l a androidAppInfo) {
        Intrinsics.p(appId, "appId");
        Intrinsics.p(deviceModel, "deviceModel");
        Intrinsics.p(sessionSdkVersion, "sessionSdkVersion");
        Intrinsics.p(osVersion, "osVersion");
        Intrinsics.p(logEnvironment, "logEnvironment");
        Intrinsics.p(androidAppInfo, "androidAppInfo");
        return new b(appId, deviceModel, sessionSdkVersion, osVersion, logEnvironment, androidAppInfo);
    }

    public int hashCode() {
        return this.f90207f.hashCode() + ((this.f90206e.hashCode() + androidx.compose.foundation.text.modifiers.k0.a(this.f90205d, androidx.compose.foundation.text.modifiers.k0.a(this.f90204c, androidx.compose.foundation.text.modifiers.k0.a(this.f90203b, this.f90202a.hashCode() * 31, 31), 31), 31)) * 31);
    }

    @qd.l
    public final a i() {
        return this.f90207f;
    }

    @qd.l
    public final String j() {
        return this.f90202a;
    }

    @qd.l
    public final String k() {
        return this.f90203b;
    }

    @qd.l
    public final u l() {
        return this.f90206e;
    }

    @qd.l
    public final String m() {
        return this.f90205d;
    }

    @qd.l
    public final String n() {
        return this.f90204c;
    }

    @qd.l
    public String toString() {
        return "ApplicationInfo(appId=" + this.f90202a + ", deviceModel=" + this.f90203b + ", sessionSdkVersion=" + this.f90204c + ", osVersion=" + this.f90205d + ", logEnvironment=" + this.f90206e + ", androidAppInfo=" + this.f90207f + ')';
    }
}
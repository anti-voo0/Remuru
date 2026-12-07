package com.google.firebase.sessions;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JR\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b#\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010\u0013R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lcom/google/firebase/sessions/a;", "", "", "packageName", "versionName", "appBuildVersion", "deviceManufacturer", "Lcom/google/firebase/sessions/v;", "currentProcessDetails", "", "appProcessDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/sessions/v;Ljava/util/List;)V", "a", "()Ljava/lang/String;", "b", "c", "d", "e", "()Lcom/google/firebase/sessions/v;", "f", "()Ljava/util/List;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/sessions/v;Ljava/util/List;)Lcom/google/firebase/sessions/a;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "m", "n", "i", "l", "Lcom/google/firebase/sessions/v;", "k", "Ljava/util/List;", "j", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f90150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f90151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f90152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f90153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final v f90154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<v> f90155f;

    public a(@qd.l String packageName, @qd.l String versionName, @qd.l String appBuildVersion, @qd.l String deviceManufacturer, @qd.l v currentProcessDetails, @qd.l List<v> appProcessDetails) {
        Intrinsics.p(packageName, "packageName");
        Intrinsics.p(versionName, "versionName");
        Intrinsics.p(appBuildVersion, "appBuildVersion");
        Intrinsics.p(deviceManufacturer, "deviceManufacturer");
        Intrinsics.p(currentProcessDetails, "currentProcessDetails");
        Intrinsics.p(appProcessDetails, "appProcessDetails");
        this.f90150a = packageName;
        this.f90151b = versionName;
        this.f90152c = appBuildVersion;
        this.f90153d = deviceManufacturer;
        this.f90154e = currentProcessDetails;
        this.f90155f = appProcessDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a h(a aVar, String str, String str2, String str3, String str4, v vVar, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f90150a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f90151b;
        }
        if ((i10 & 4) != 0) {
            str3 = aVar.f90152c;
        }
        if ((i10 & 8) != 0) {
            str4 = aVar.f90153d;
        }
        if ((i10 & 16) != 0) {
            vVar = aVar.f90154e;
        }
        if ((i10 & 32) != 0) {
            list = aVar.f90155f;
        }
        v vVar2 = vVar;
        List list2 = list;
        return aVar.g(str, str2, str3, str4, vVar2, list2);
    }

    @qd.l
    public final String a() {
        return this.f90150a;
    }

    @qd.l
    public final String b() {
        return this.f90151b;
    }

    @qd.l
    public final String c() {
        return this.f90152c;
    }

    @qd.l
    public final String d() {
        return this.f90153d;
    }

    @qd.l
    public final v e() {
        return this.f90154e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f90150a, aVar.f90150a) && Intrinsics.g(this.f90151b, aVar.f90151b) && Intrinsics.g(this.f90152c, aVar.f90152c) && Intrinsics.g(this.f90153d, aVar.f90153d) && Intrinsics.g(this.f90154e, aVar.f90154e) && Intrinsics.g(this.f90155f, aVar.f90155f);
    }

    @qd.l
    public final List<v> f() {
        return this.f90155f;
    }

    @qd.l
    public final a g(@qd.l String packageName, @qd.l String versionName, @qd.l String appBuildVersion, @qd.l String deviceManufacturer, @qd.l v currentProcessDetails, @qd.l List<v> appProcessDetails) {
        Intrinsics.p(packageName, "packageName");
        Intrinsics.p(versionName, "versionName");
        Intrinsics.p(appBuildVersion, "appBuildVersion");
        Intrinsics.p(deviceManufacturer, "deviceManufacturer");
        Intrinsics.p(currentProcessDetails, "currentProcessDetails");
        Intrinsics.p(appProcessDetails, "appProcessDetails");
        return new a(packageName, versionName, appBuildVersion, deviceManufacturer, currentProcessDetails, appProcessDetails);
    }

    public int hashCode() {
        return this.f90155f.hashCode() + ((this.f90154e.hashCode() + androidx.compose.foundation.text.modifiers.k0.a(this.f90153d, androidx.compose.foundation.text.modifiers.k0.a(this.f90152c, androidx.compose.foundation.text.modifiers.k0.a(this.f90151b, this.f90150a.hashCode() * 31, 31), 31), 31)) * 31);
    }

    @qd.l
    public final String i() {
        return this.f90152c;
    }

    @qd.l
    public final List<v> j() {
        return this.f90155f;
    }

    @qd.l
    public final v k() {
        return this.f90154e;
    }

    @qd.l
    public final String l() {
        return this.f90153d;
    }

    @qd.l
    public final String m() {
        return this.f90150a;
    }

    @qd.l
    public final String n() {
        return this.f90151b;
    }

    @qd.l
    public String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f90150a + ", versionName=" + this.f90151b + ", appBuildVersion=" + this.f90152c + ", deviceManufacturer=" + this.f90153d + ", currentProcessDetails=" + this.f90154e + ", appProcessDetails=" + this.f90155f + ')';
    }
}
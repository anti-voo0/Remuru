package com.google.firebase.crashlytics.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProcessDetailsProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/crashlytics/internal/j;", "", "<init>", "()V", "", "h", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "", "Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;", "f", "(Landroid/content/Context;)Ljava/util/List;", "g", "(Landroid/content/Context;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;", "processName", "", "pid", "importance", "", "isDefaultProcess", "d", "(Ljava/lang/String;IIZ)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProcessDetailsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessDetailsProvider.kt\ncom/google/firebase/crashlytics/internal/ProcessDetailsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n766#2:93\n857#2,2:94\n1549#2:96\n1620#2,3:97\n1#3:100\n*S KotlinDebug\n*F\n+ 1 ProcessDetailsProvider.kt\ncom/google/firebase/crashlytics/internal/ProcessDetailsProvider\n*L\n41#1:93\n41#1:94,2\n45#1:96\n45#1:97,3\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final j f88669a = new j();

    private j() {
    }

    public static /* synthetic */ g0.f.d.a.c e(j jVar, String str, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        if ((i12 & 8) != 0) {
            z10 = false;
        }
        return jVar.d(str, i10, i11, z10);
    }

    private final String h() {
        String processName;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 33) {
            return (i10 < 28 || (processName = Application.getProcessName()) == null) ? "" : processName;
        }
        String strMyProcessName = Process.myProcessName();
        Intrinsics.o(strMyProcessName, "{\n      Process.myProcessName()\n    }");
        return strMyProcessName;
    }

    @JvmOverloads
    @qd.l
    public final g0.f.d.a.c a(@qd.l String processName) {
        Intrinsics.p(processName, "processName");
        return e(this, processName, 0, 0, false, 14, null);
    }

    @JvmOverloads
    @qd.l
    public final g0.f.d.a.c b(@qd.l String processName, int i10) {
        Intrinsics.p(processName, "processName");
        return e(this, processName, i10, 0, false, 12, null);
    }

    @JvmOverloads
    @qd.l
    public final g0.f.d.a.c c(@qd.l String processName, int i10, int i11) {
        Intrinsics.p(processName, "processName");
        return e(this, processName, i10, i11, false, 8, null);
    }

    @JvmOverloads
    @qd.l
    public final g0.f.d.a.c d(@qd.l String processName, int i10, int i11, boolean z10) {
        Intrinsics.p(processName, "processName");
        g0.f.d.a.c.AbstractC0953a abstractC0953aA = g0.f.d.a.c.a();
        abstractC0953aA.e(processName);
        abstractC0953aA.d(i10);
        abstractC0953aA.c(i11);
        abstractC0953aA.b(z10);
        return abstractC0953aA.a();
    }

    @qd.l
    public final List<g0.f.d.a.c> f(@qd.l Context context) {
        Intrinsics.p(context, "context");
        int i10 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = EmptyList.f107855a;
        }
        List listX2 = CollectionsKt.x2(runningAppProcesses);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX2) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i10) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(arrayList, 10));
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            g0.f.d.a.c.AbstractC0953a abstractC0953aA = g0.f.d.a.c.a();
            abstractC0953aA.e(runningAppProcessInfo.processName);
            abstractC0953aA.d(runningAppProcessInfo.pid);
            abstractC0953aA.c(runningAppProcessInfo.importance);
            abstractC0953aA.b(Intrinsics.g(runningAppProcessInfo.processName, str));
            arrayList2.add(abstractC0953aA.a());
        }
        return arrayList2;
    }

    @qd.l
    public final g0.f.d.a.c g(@qd.l Context context) {
        Object obj;
        Intrinsics.p(context, "context");
        int iMyPid = Process.myPid();
        ArrayList arrayList = (ArrayList) f(context);
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            i10++;
            if (((g0.f.d.a.c) obj).c() == iMyPid) {
                break;
            }
        }
        g0.f.d.a.c cVar = (g0.f.d.a.c) obj;
        return cVar == null ? e(this, h(), iMyPid, 0, false, 12, null) : cVar;
    }
}
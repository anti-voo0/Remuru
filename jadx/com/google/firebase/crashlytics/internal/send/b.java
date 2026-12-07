package com.google.firebase.crashlytics.internal.send;

import android.content.Context;
import androidx.annotation.o0;
import com.google.android.datatransport.k;
import com.google.android.datatransport.m;
import com.google.android.datatransport.runtime.x;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.k0;
import com.google.firebase.crashlytics.internal.model.g0;
import com.google.firebase.crashlytics.internal.model.serialization.j;

/* JADX INFO: compiled from: DataTransportCrashlyticsReportSender.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f89223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k<g0, byte[]> f89224b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f89221f = "FIREBASE_CRASHLYTICS_REPORT";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j f89218c = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f89219d = d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f89220e = d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final k<g0, byte[]> f89222g = new a();

    b(e eVar, k<g0, byte[]> kVar) {
        this.f89223a = eVar;
        this.f89224b = kVar;
    }

    public static b b(Context context, com.google.firebase.crashlytics.internal.settings.j jVar, k0 k0Var) {
        x.f(context);
        m mVarG = x.c().g(new com.google.android.datatransport.cct.a(f89219d, f89220e));
        com.google.android.datatransport.e eVarB = com.google.android.datatransport.e.b("json");
        k<g0, byte[]> kVar = f89222g;
        return new b(new e(mVarG.b("FIREBASE_CRASHLYTICS_REPORT", g0.class, eVarB, kVar), jVar.a(), k0Var), kVar);
    }

    private static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            sb2.append(str.charAt(i10));
            if (str2.length() > i10) {
                sb2.append(str2.charAt(i10));
            }
        }
        return sb2.toString();
    }

    @o0
    public Task<com.google.firebase.crashlytics.internal.common.x> c(@o0 com.google.firebase.crashlytics.internal.common.x xVar, boolean z10) {
        return this.f89223a.i(xVar, z10).getTask();
    }
}
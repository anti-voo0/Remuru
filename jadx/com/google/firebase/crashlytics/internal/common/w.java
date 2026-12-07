package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: CrashlyticsReportDataCapture.java */
/* JADX INFO: loaded from: classes5.dex */
public class w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, Integer> f88630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f88631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f88632i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f88633j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f88634k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f88635l = "0";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f88636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0 f88637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f88638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h6.d f88639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.settings.j f88640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.j f88641f = com.google.firebase.crashlytics.internal.j.f88669a;

    static {
        HashMap map = new HashMap();
        f88630g = map;
        androidx.media3.common.util.n.a(5, map, "armeabi", 6, "armeabi-v7a");
        androidx.media3.common.util.n.a(9, map, "arm64-v8a", 0, "x86");
        map.put("x86_64", 1);
        f88631h = String.format(Locale.US, "Crashlytics Android SDK/%s", "19.0.3");
    }

    public w(Context context, f0 f0Var, b bVar, h6.d dVar, com.google.firebase.crashlytics.internal.settings.j jVar) {
        this.f88636a = context;
        this.f88637b = f0Var;
        this.f88638c = bVar;
        this.f88639d = dVar;
        this.f88640e = jVar;
    }

    private g0.f.d.a.c A(g0.a aVar) {
        return this.f88641f.c(aVar.e(), aVar.d(), aVar.c());
    }

    private g0.a a(g0.a aVar) {
        List<g0.a.AbstractC0939a> listUnmodifiableList;
        if (!this.f88640e.a().f89271b.f89280c || this.f88638c.f88430c.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (g gVar : this.f88638c.f88430c) {
                g0.a.AbstractC0939a.AbstractC0940a abstractC0940aA = g0.a.AbstractC0939a.a();
                abstractC0940aA.d(gVar.c());
                abstractC0940aA.b(gVar.a());
                abstractC0940aA.c(gVar.b());
                arrayList.add(abstractC0940aA.a());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        g0.a.b bVarA = g0.a.a();
        bVarA.c(aVar.c());
        bVarA.e(aVar.e());
        bVarA.g(aVar.g());
        bVarA.i(aVar.i());
        bVarA.d(aVar.d());
        bVarA.f(aVar.f());
        bVarA.h(aVar.h());
        bVarA.j(aVar.j());
        bVarA.b(listUnmodifiableList);
        return bVarA.a();
    }

    private g0.c b() {
        g0.c cVarB = com.google.firebase.crashlytics.internal.model.g0.b();
        cVarB.l("19.0.3");
        cVarB.h(this.f88638c.f88428a);
        cVarB.i(this.f88637b.a().c());
        cVarB.g(this.f88637b.a().e());
        cVarB.f(this.f88637b.a().d());
        cVarB.d(this.f88638c.f88433f);
        cVarB.e(this.f88638c.f88434g);
        cVarB.k(4);
        return cVarB;
    }

    private static long f(long j10) {
        if (j10 > 0) {
            return j10;
        }
        return 0L;
    }

    private static int g() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = f88630g.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    private g0.f.d.a.b.AbstractC0944a h() {
        g0.f.d.a.b.AbstractC0944a.AbstractC0945a abstractC0945aA = g0.f.d.a.b.AbstractC0944a.a();
        abstractC0945aA.b(0L);
        abstractC0945aA.d(0L);
        abstractC0945aA.c(this.f88638c.f88432e);
        abstractC0945aA.e(this.f88638c.f88429b);
        return abstractC0945aA.a();
    }

    private List<g0.f.d.a.b.AbstractC0944a> i() {
        return Collections.singletonList(h());
    }

    private g0.f.d.a j(int i10, g0.a aVar) {
        boolean z10 = aVar.c() != 100;
        g0.f.d.a.AbstractC0943a abstractC0943aA = g0.f.d.a.a();
        abstractC0943aA.c(Boolean.valueOf(z10));
        abstractC0943aA.d(A(aVar));
        abstractC0943aA.h(i10);
        abstractC0943aA.f(o(aVar));
        return abstractC0943aA.a();
    }

    private g0.f.d.a k(int i10, h6.e eVar, Thread thread, int i11, int i12, boolean z10) {
        Boolean boolValueOf;
        g0.f.d.a.c cVarG = this.f88641f.g(this.f88636a);
        if (cVarG.b() > 0) {
            boolValueOf = Boolean.valueOf(cVarG.b() != 100);
        } else {
            boolValueOf = null;
        }
        g0.f.d.a.AbstractC0943a abstractC0943aA = g0.f.d.a.a();
        abstractC0943aA.c(boolValueOf);
        abstractC0943aA.d(cVarG);
        abstractC0943aA.b(this.f88641f.f(this.f88636a));
        abstractC0943aA.h(i10);
        abstractC0943aA.f(p(eVar, thread, i11, i12, z10));
        return abstractC0943aA.a();
    }

    private g0.f.d.c l(int i10) {
        f fVarA = f.a(this.f88636a);
        Float fB = fVarA.b();
        Double dValueOf = fB != null ? Double.valueOf(fB.doubleValue()) : null;
        int iC = fVarA.c();
        boolean zO = k.o(this.f88636a);
        long jF = f(k.b(this.f88636a) - k.a(this.f88636a));
        long jC = k.c(Environment.getDataDirectory().getPath());
        g0.f.d.c.a aVarA = g0.f.d.c.a();
        aVarA.b(dValueOf);
        aVarA.c(iC);
        aVarA.f(zO);
        aVarA.e(i10);
        aVarA.g(jF);
        aVarA.d(jC);
        return aVarA.a();
    }

    private g0.f.d.a.b.c m(h6.e eVar, int i10, int i11) {
        return n(eVar, i10, i11, 0);
    }

    private g0.f.d.a.b.c n(h6.e eVar, int i10, int i11, int i12) {
        String str = eVar.f98345b;
        String str2 = eVar.f98344a;
        StackTraceElement[] stackTraceElementArr = eVar.f98346c;
        int i13 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        h6.e eVar2 = eVar.f98347d;
        if (i12 >= i11) {
            h6.e eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.f98347d;
                i13++;
            }
        }
        g0.f.d.a.b.c.AbstractC0947a abstractC0947aA = g0.f.d.a.b.c.a();
        abstractC0947aA.f(str);
        abstractC0947aA.e(str2);
        abstractC0947aA.c(r(stackTraceElementArr, i10));
        abstractC0947aA.d(i13);
        if (eVar2 != null && i13 == 0) {
            abstractC0947aA.b(n(eVar2, i10, i11, i12 + 1));
        }
        return abstractC0947aA.a();
    }

    private g0.f.d.a.b o(g0.a aVar) {
        g0.f.d.a.b.AbstractC0946b abstractC0946bA = g0.f.d.a.b.a();
        abstractC0946bA.b(aVar);
        abstractC0946bA.e(w());
        abstractC0946bA.c(i());
        return abstractC0946bA.a();
    }

    private g0.f.d.a.b p(h6.e eVar, Thread thread, int i10, int i11, boolean z10) {
        g0.f.d.a.b.AbstractC0946b abstractC0946bA = g0.f.d.a.b.a();
        abstractC0946bA.f(z(eVar, thread, i10, z10));
        abstractC0946bA.d(n(eVar, i10, i11, 0));
        abstractC0946bA.e(w());
        abstractC0946bA.c(i());
        return abstractC0946bA.a();
    }

    private g0.f.d.a.b.e.AbstractC0951b q(StackTraceElement stackTraceElement, g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a abstractC0952a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a abstractC0952aE = abstractC0952a.e(jMax);
        abstractC0952aE.f(str);
        abstractC0952aE.b(fileName);
        abstractC0952aE.d(lineNumber);
        return abstractC0952aE.a();
    }

    private List<g0.f.d.a.b.e.AbstractC0951b> r(StackTraceElement[] stackTraceElementArr, int i10) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a abstractC0952aA = g0.f.d.a.b.e.AbstractC0951b.a();
            abstractC0952aA.c(i10);
            arrayList.add(q(stackTraceElement, abstractC0952aA));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private g0.f.a s() {
        g0.f.a.AbstractC0941a abstractC0941aA = g0.f.a.a();
        abstractC0941aA.e(this.f88637b.f());
        abstractC0941aA.h(this.f88638c.f88433f);
        abstractC0941aA.d(this.f88638c.f88434g);
        abstractC0941aA.f(this.f88637b.a().c());
        abstractC0941aA.b(this.f88638c.f88435h.d());
        abstractC0941aA.c(this.f88638c.f88435h.e());
        return abstractC0941aA.a();
    }

    private g0.f t(String str, long j10) {
        g0.f.b bVarA = g0.f.a();
        bVarA.m(j10);
        bVarA.j(str);
        bVarA.h(f88631h);
        bVarA.b(s());
        bVarA.l(v());
        bVarA.e(u());
        bVarA.i(3);
        return bVarA.a();
    }

    private g0.f.c u() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iG = g();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jB = k.b(this.f88636a);
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zX = k.x();
        int iL = k.l();
        String str = Build.MANUFACTURER;
        String str2 = Build.PRODUCT;
        g0.f.c.a aVarA = g0.f.c.a();
        aVarA.b(iG);
        aVarA.f(Build.MODEL);
        aVarA.c(iAvailableProcessors);
        aVarA.h(jB);
        aVarA.d(blockCount);
        aVarA.i(zX);
        aVarA.j(iL);
        aVarA.e(str);
        aVarA.g(str2);
        return aVarA.a();
    }

    private g0.f.e v() {
        g0.f.e.a aVarA = g0.f.e.a();
        aVarA.d(3);
        aVarA.e(Build.VERSION.RELEASE);
        aVarA.b(Build.VERSION.CODENAME);
        aVarA.c(k.z());
        return aVarA.a();
    }

    private g0.f.d.a.b.AbstractC0948d w() {
        g0.f.d.a.b.AbstractC0948d.AbstractC0949a abstractC0949aA = g0.f.d.a.b.AbstractC0948d.a();
        abstractC0949aA.d("0");
        abstractC0949aA.c("0");
        abstractC0949aA.b(0L);
        return abstractC0949aA.a();
    }

    private g0.f.d.a.b.e x(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return y(thread, stackTraceElementArr, 0);
    }

    private g0.f.d.a.b.e y(Thread thread, StackTraceElement[] stackTraceElementArr, int i10) {
        g0.f.d.a.b.e.AbstractC0950a abstractC0950aA = g0.f.d.a.b.e.a();
        abstractC0950aA.d(thread.getName());
        abstractC0950aA.c(i10);
        abstractC0950aA.b(r(stackTraceElementArr, i10));
        return abstractC0950aA.a();
    }

    private List<g0.f.d.a.b.e> z(h6.e eVar, Thread thread, int i10, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(y(thread, eVar.f98346c, i10));
        if (z10) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(y(key, this.f88639d.a(entry.getValue()), 0));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public g0.f.d c(g0.a aVar) {
        int i10 = this.f88636a.getResources().getConfiguration().orientation;
        g0.f.d.b bVarA = g0.f.d.a();
        bVarA.g("anr");
        bVarA.f(aVar.i());
        bVarA.b(j(i10, a(aVar)));
        bVarA.c(l(i10));
        return bVarA.a();
    }

    public g0.f.d d(Throwable th, Thread thread, String str, long j10, int i10, int i11, boolean z10) {
        int i12 = this.f88636a.getResources().getConfiguration().orientation;
        h6.e eVarA = h6.e.a(th, this.f88639d);
        g0.f.d.b bVarA = g0.f.d.a();
        bVarA.g(str);
        bVarA.f(j10);
        bVarA.b(k(i12, eVarA, thread, i10, i11, z10));
        bVarA.c(l(i12));
        return bVarA.a();
    }

    public com.google.firebase.crashlytics.internal.model.g0 e(String str, long j10) {
        g0.c cVarB = b();
        cVarB.m(t(str, j10));
        return cVarB.a();
    }
}
package com.google.android.datatransport.runtime;

import android.content.Context;
import androidx.annotation.c1;
import androidx.annotation.m1;
import com.google.android.datatransport.runtime.g;
import com.google.android.datatransport.runtime.k;
import com.google.android.datatransport.runtime.s;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: TransportRuntime.java */
/* JADX INFO: loaded from: classes3.dex */
@wb.f
public class x implements w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile y f77780e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.e f77783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.jobscheduling.s f77784d;

    @wb.a
    x(@com.google.android.datatransport.runtime.time.h com.google.android.datatransport.runtime.time.a aVar, @com.google.android.datatransport.runtime.time.b com.google.android.datatransport.runtime.time.a aVar2, com.google.android.datatransport.runtime.scheduling.e eVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.s sVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.w wVar) {
        this.f77781a = aVar;
        this.f77782b = aVar2;
        this.f77783c = eVar;
        this.f77784d = sVar;
        wVar.c();
    }

    private k b(r rVar) {
        k.a aVarA = k.a();
        aVarA.i(this.f77781a.a());
        aVarA.o(this.f77782b.a());
        aVarA.n(rVar.g());
        aVarA.h(new j(rVar.b(), rVar.d()));
        aVarA.g(rVar.c().a());
        if (rVar.c().e() != null && rVar.c().e().a() != null) {
            aVarA.l(rVar.c().e().a());
        }
        if (rVar.c().b() != null) {
            com.google.android.datatransport.g gVarB = rVar.c().b();
            if (gVarB.d() != null) {
                aVarA.m(gVarB.d());
            }
            if (gVarB.b() != null) {
                aVarA.j(gVarB.b());
            }
            if (gVarB.c() != null) {
                aVarA.k(gVarB.c());
            }
        }
        return aVarA.d();
    }

    public static x c() {
        y yVar = f77780e;
        if (yVar != null) {
            return yVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<com.google.android.datatransport.e> d(h hVar) {
        return hVar instanceof i ? Collections.unmodifiableSet(((i) hVar).a()) : Collections.singleton(com.google.android.datatransport.e.b("proto"));
    }

    public static void f(Context context) {
        if (f77780e == null) {
            synchronized (x.class) {
                try {
                    if (f77780e == null) {
                        g.b bVar = new g.b();
                        bVar.a(context);
                        f77780e = bVar.build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @c1({c1.a.TESTS})
    @m1
    static void i(y yVar, Callable<Void> callable) throws Throwable {
        y yVar2;
        synchronized (x.class) {
            yVar2 = f77780e;
            f77780e = yVar;
        }
        try {
            callable.call();
            synchronized (x.class) {
                f77780e = yVar2;
            }
        } catch (Throwable th) {
            synchronized (x.class) {
                f77780e = yVar2;
                throw th;
            }
        }
    }

    @Override // com.google.android.datatransport.runtime.w
    public void a(r rVar, com.google.android.datatransport.n nVar) {
        this.f77783c.a(rVar.f().f(rVar.c().d()), b(rVar), nVar);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public com.google.android.datatransport.runtime.scheduling.jobscheduling.s e() {
        return this.f77784d;
    }

    public com.google.android.datatransport.m g(h hVar) {
        Set<com.google.android.datatransport.e> setD = d(hVar);
        s.a aVarA = s.a();
        hVar.getClass();
        aVarA.b("cct");
        aVarA.c(hVar.getExtras());
        return new t(setD, aVarA.a(), this);
    }

    @Deprecated
    public com.google.android.datatransport.m h(String str) {
        Set<com.google.android.datatransport.e> setD = d(null);
        s.a aVarA = s.a();
        aVarA.b(str);
        return new t(setD, aVarA.a(), this);
    }
}
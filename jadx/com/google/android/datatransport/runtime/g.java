package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.m;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;
import com.google.android.datatransport.runtime.scheduling.persistence.o0;
import com.google.android.datatransport.runtime.scheduling.persistence.x0;
import com.google.android.datatransport.runtime.y;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.a
final class g {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
    static final class b implements y.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f77532a;

        private b() {
        }

        @Override // com.google.android.datatransport.runtime.y.a
        public y.a a(Context context) {
            context.getClass();
            this.f77532a = context;
            return this;
        }

        public b b(Context context) {
            context.getClass();
            this.f77532a = context;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.y.a
        public y build() {
            com.google.android.datatransport.runtime.dagger.internal.e.a(this.f77532a, Context.class);
            return new c(this.f77532a);
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
    private static final class c extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f77533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private wb.c<Executor> f77534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private wb.c<Context> f77535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private wb.c f77536d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private wb.c f77537e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private wb.c f77538f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private wb.c<String> f77539g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private wb.c<n0> f77540h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.g> f77541i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.y> f77542j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private wb.c<com.google.android.datatransport.runtime.scheduling.c> f77543k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.s> f77544l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.w> f77545m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private wb.c<x> f77546n;

        private c(Context context) {
            this.f77533a = this;
            c(context);
        }

        private void c(Context context) {
            this.f77534b = com.google.android.datatransport.runtime.dagger.internal.b.b(m.a.f77549a);
            com.google.android.datatransport.runtime.dagger.internal.c cVarA = com.google.android.datatransport.runtime.dagger.internal.d.a(context);
            this.f77535c = cVarA;
            com.google.android.datatransport.runtime.backends.k kVar = new com.google.android.datatransport.runtime.backends.k(cVarA, com.google.android.datatransport.runtime.time.e.a(), com.google.android.datatransport.runtime.time.f.a());
            this.f77536d = kVar;
            this.f77537e = com.google.android.datatransport.runtime.dagger.internal.b.b(new com.google.android.datatransport.runtime.backends.m(this.f77535c, kVar));
            this.f77538f = new x0(this.f77535c, com.google.android.datatransport.runtime.scheduling.persistence.g.a(), com.google.android.datatransport.runtime.scheduling.persistence.i.a());
            this.f77539g = com.google.android.datatransport.runtime.dagger.internal.b.b(new com.google.android.datatransport.runtime.scheduling.persistence.h(this.f77535c));
            this.f77540h = com.google.android.datatransport.runtime.dagger.internal.b.b(new o0(com.google.android.datatransport.runtime.time.e.a(), com.google.android.datatransport.runtime.time.f.a(), com.google.android.datatransport.runtime.scheduling.persistence.j.a(), this.f77538f, this.f77539g));
            com.google.android.datatransport.runtime.scheduling.g gVar = new com.google.android.datatransport.runtime.scheduling.g(com.google.android.datatransport.runtime.time.e.a());
            this.f77541i = gVar;
            com.google.android.datatransport.runtime.scheduling.i iVar = new com.google.android.datatransport.runtime.scheduling.i(this.f77535c, this.f77540h, gVar, com.google.android.datatransport.runtime.time.f.a());
            this.f77542j = iVar;
            wb.c<Executor> cVar = this.f77534b;
            wb.c cVar2 = this.f77537e;
            wb.c<n0> cVar3 = this.f77540h;
            this.f77543k = new com.google.android.datatransport.runtime.scheduling.d(cVar, cVar2, iVar, cVar3, cVar3);
            wb.c<Context> cVar4 = this.f77535c;
            com.google.android.datatransport.runtime.time.e eVarA = com.google.android.datatransport.runtime.time.e.a();
            com.google.android.datatransport.runtime.time.f fVarA = com.google.android.datatransport.runtime.time.f.a();
            wb.c<n0> cVar5 = this.f77540h;
            this.f77544l = new com.google.android.datatransport.runtime.scheduling.jobscheduling.t(cVar4, cVar2, cVar3, iVar, cVar, cVar3, eVarA, fVarA, cVar5);
            this.f77545m = new com.google.android.datatransport.runtime.scheduling.jobscheduling.x(this.f77534b, cVar5, this.f77542j, cVar5);
            this.f77546n = com.google.android.datatransport.runtime.dagger.internal.b.b(new z(com.google.android.datatransport.runtime.time.e.a(), com.google.android.datatransport.runtime.time.f.a(), this.f77543k, this.f77544l, this.f77545m));
        }

        @Override // com.google.android.datatransport.runtime.y
        com.google.android.datatransport.runtime.scheduling.persistence.d a() {
            return this.f77540h.get();
        }

        @Override // com.google.android.datatransport.runtime.y
        x b() {
            return this.f77546n.get();
        }
    }

    private g() {
    }

    public static y.a a() {
        return new b();
    }
}
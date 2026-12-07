package com.google.firebase.crashlytics.internal;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;
import com.google.firebase.crashlytics.internal.model.h0;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import r6.a;

/* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements com.google.firebase.crashlytics.internal.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f88652c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r6.a<com.google.firebase.crashlytics.internal.a> f88653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<com.google.firebase.crashlytics.internal.a> f88654b = new AtomicReference<>(null);

    /* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
    private static final class b implements h {
        private b() {
        }

        @Override // com.google.firebase.crashlytics.internal.h
        public File a() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.h
        public g0.a b() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.h
        public File c() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.h
        public File d() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.h
        public File e() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.h
        public File f() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.h
        public File g() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.h
        public File h() {
            return null;
        }

        b(a aVar) {
        }
    }

    public d(r6.a<com.google.firebase.crashlytics.internal.a> aVar) {
        this.f88653a = aVar;
        aVar.a(new a.InterfaceC1304a() { // from class: com.google.firebase.crashlytics.internal.b
            @Override // r6.a.InterfaceC1304a
            public final void a(r6.b bVar) {
                d.f(this.f88413a, bVar);
            }
        });
    }

    public static void f(d dVar, r6.b bVar) {
        dVar.getClass();
        g.f88666d.b("Crashlytics native component now available.");
        dVar.f88654b.set((com.google.firebase.crashlytics.internal.a) bVar.get());
    }

    @Override // com.google.firebase.crashlytics.internal.a
    public void a(@o0 final String str, @o0 final String str2, final long j10, @o0 final h0 h0Var) {
        g.f88666d.k("Deferring native open session: " + str);
        this.f88653a.a(new a.InterfaceC1304a() { // from class: com.google.firebase.crashlytics.internal.c
            @Override // r6.a.InterfaceC1304a
            public final void a(r6.b bVar) {
                ((a) bVar.get()).a(str, str2, j10, h0Var);
            }
        });
    }

    @Override // com.google.firebase.crashlytics.internal.a
    @o0
    public h b(@o0 String str) {
        com.google.firebase.crashlytics.internal.a aVar = this.f88654b.get();
        return aVar == null ? f88652c : aVar.b(str);
    }

    @Override // com.google.firebase.crashlytics.internal.a
    public boolean c() {
        com.google.firebase.crashlytics.internal.a aVar = this.f88654b.get();
        return aVar != null && aVar.c();
    }

    @Override // com.google.firebase.crashlytics.internal.a
    public boolean d(@o0 String str) {
        com.google.firebase.crashlytics.internal.a aVar = this.f88654b.get();
        return aVar != null && aVar.d(str);
    }
}
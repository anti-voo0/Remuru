package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.d;

/* JADX INFO: compiled from: TransportImpl.java */
/* JADX INFO: loaded from: classes3.dex */
final class v<T> implements com.google.android.datatransport.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f77775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f77776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.e f77777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.k<T, byte[]> f77778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f77779e;

    v(s sVar, String str, com.google.android.datatransport.e eVar, com.google.android.datatransport.k<T, byte[]> kVar, w wVar) {
        this.f77775a = sVar;
        this.f77776b = str;
        this.f77777c = eVar;
        this.f77778d = kVar;
        this.f77779e = wVar;
    }

    public static /* synthetic */ void c(Exception exc) {
    }

    private static /* synthetic */ void e(Exception exc) {
    }

    @Override // com.google.android.datatransport.l
    public void a(com.google.android.datatransport.f<T> fVar, com.google.android.datatransport.n nVar) {
        w wVar = this.f77779e;
        d.b bVar = new d.b();
        bVar.f(this.f77775a);
        bVar.c(fVar);
        bVar.g(this.f77776b);
        bVar.e(this.f77778d);
        bVar.b(this.f77777c);
        wVar.a(bVar.a(), nVar);
    }

    @Override // com.google.android.datatransport.l
    public void b(com.google.android.datatransport.f<T> fVar) {
        a(fVar, new u());
    }

    s d() {
        return this.f77775a;
    }
}
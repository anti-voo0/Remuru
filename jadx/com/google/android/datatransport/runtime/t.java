package com.google.android.datatransport.runtime;

import java.util.Set;

/* JADX INFO: compiled from: TransportFactoryImpl.java */
/* JADX INFO: loaded from: classes3.dex */
final class t implements com.google.android.datatransport.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.google.android.datatransport.e> f77769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f77770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f77771c;

    t(Set<com.google.android.datatransport.e> set, s sVar, w wVar) {
        this.f77769a = set;
        this.f77770b = sVar;
        this.f77771c = wVar;
    }

    @Override // com.google.android.datatransport.m
    public <T> com.google.android.datatransport.l<T> a(String str, Class<T> cls, com.google.android.datatransport.k<T, byte[]> kVar) {
        return b(str, cls, com.google.android.datatransport.e.b("proto"), kVar);
    }

    @Override // com.google.android.datatransport.m
    public <T> com.google.android.datatransport.l<T> b(String str, Class<T> cls, com.google.android.datatransport.e eVar, com.google.android.datatransport.k<T, byte[]> kVar) {
        if (this.f77769a.contains(eVar)) {
            return new v(this.f77770b, str, eVar, kVar, this.f77771c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", eVar, this.f77769a));
    }
}
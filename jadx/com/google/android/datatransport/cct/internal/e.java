package com.google.android.datatransport.cct.internal;

import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.o;

/* JADX INFO: compiled from: AutoValue_ClientInfo.java */
/* JADX INFO: loaded from: classes3.dex */
final class e extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.b f77346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.cct.internal.a f77347b;

    /* JADX INFO: compiled from: AutoValue_ClientInfo.java */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o.b f77348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.android.datatransport.cct.internal.a f77349b;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.o.a
        public o a() {
            return new e(this.f77348a, this.f77349b);
        }

        @Override // com.google.android.datatransport.cct.internal.o.a
        public o.a b(@q0 com.google.android.datatransport.cct.internal.a aVar) {
            this.f77349b = aVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.o.a
        public o.a c(@q0 o.b bVar) {
            this.f77348a = bVar;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.o
    @q0
    public com.google.android.datatransport.cct.internal.a b() {
        return this.f77347b;
    }

    @Override // com.google.android.datatransport.cct.internal.o
    @q0
    public o.b c() {
        return this.f77346a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        o.b bVar = this.f77346a;
        if (bVar == null) {
            if (oVar.c() != null) {
                return false;
            }
        } else if (!bVar.equals(oVar.c())) {
            return false;
        }
        com.google.android.datatransport.cct.internal.a aVar = this.f77347b;
        return aVar == null ? oVar.b() == null : aVar.equals(oVar.b());
    }

    public int hashCode() {
        o.b bVar = this.f77346a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        com.google.android.datatransport.cct.internal.a aVar = this.f77347b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f77346a + ", androidClientInfo=" + this.f77347b + "}";
    }

    private e(@q0 o.b bVar, @q0 com.google.android.datatransport.cct.internal.a aVar) {
        this.f77346a = bVar;
        this.f77347b = aVar;
    }
}
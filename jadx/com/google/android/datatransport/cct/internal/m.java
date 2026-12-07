package com.google.android.datatransport.cct.internal;

import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.w;

/* JADX INFO: compiled from: AutoValue_NetworkConnectionInfo.java */
/* JADX INFO: loaded from: classes3.dex */
final class m extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w.c f77395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w.b f77396b;

    /* JADX INFO: compiled from: AutoValue_NetworkConnectionInfo.java */
    static final class b extends w.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private w.c f77397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private w.b f77398b;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.w.a
        public w a() {
            return new m(this.f77397a, this.f77398b);
        }

        @Override // com.google.android.datatransport.cct.internal.w.a
        public w.a b(@q0 w.b bVar) {
            this.f77398b = bVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.w.a
        public w.a c(@q0 w.c cVar) {
            this.f77397a = cVar;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.w
    @q0
    public w.b b() {
        return this.f77396b;
    }

    @Override // com.google.android.datatransport.cct.internal.w
    @q0
    public w.c c() {
        return this.f77395a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        w.c cVar = this.f77395a;
        if (cVar == null) {
            if (wVar.c() != null) {
                return false;
            }
        } else if (!cVar.equals(wVar.c())) {
            return false;
        }
        w.b bVar = this.f77396b;
        return bVar == null ? wVar.b() == null : bVar.equals(wVar.b());
    }

    public int hashCode() {
        w.c cVar = this.f77395a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        w.b bVar = this.f77396b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f77395a + ", mobileSubtype=" + this.f77396b + "}";
    }

    private m(@q0 w.c cVar, @q0 w.b bVar) {
        this.f77395a = cVar;
        this.f77396b = bVar;
    }
}
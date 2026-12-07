package com.google.android.datatransport.cct.internal;

import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.p;

/* JADX INFO: compiled from: AutoValue_ComplianceData.java */
/* JADX INFO: loaded from: classes3.dex */
final class f extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f77350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p.b f77351b;

    /* JADX INFO: compiled from: AutoValue_ComplianceData.java */
    static final class b extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s f77352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p.b f77353b;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.p.a
        public p a() {
            return new f(this.f77352a, this.f77353b);
        }

        @Override // com.google.android.datatransport.cct.internal.p.a
        public p.a b(@q0 s sVar) {
            this.f77352a = sVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.p.a
        public p.a c(@q0 p.b bVar) {
            this.f77353b = bVar;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.p
    @q0
    public s b() {
        return this.f77350a;
    }

    @Override // com.google.android.datatransport.cct.internal.p
    @q0
    public p.b c() {
        return this.f77351b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        s sVar = this.f77350a;
        if (sVar == null) {
            if (pVar.b() != null) {
                return false;
            }
        } else if (!sVar.equals(pVar.b())) {
            return false;
        }
        p.b bVar = this.f77351b;
        return bVar == null ? pVar.c() == null : bVar.equals(pVar.c());
    }

    public int hashCode() {
        s sVar = this.f77350a;
        int iHashCode = ((sVar == null ? 0 : sVar.hashCode()) ^ 1000003) * 1000003;
        p.b bVar = this.f77351b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f77350a + ", productIdOrigin=" + this.f77351b + "}";
    }

    private f(@q0 s sVar, @q0 p.b bVar) {
        this.f77350a = sVar;
        this.f77351b = bVar;
    }
}
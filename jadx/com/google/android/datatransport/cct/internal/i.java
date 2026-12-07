package com.google.android.datatransport.cct.internal;

import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.s;

/* JADX INFO: compiled from: AutoValue_ExternalPrivacyContext.java */
/* JADX INFO: loaded from: classes3.dex */
final class i extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f77360a;

    /* JADX INFO: compiled from: AutoValue_ExternalPrivacyContext.java */
    static final class b extends s.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private r f77361a;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.s.a
        public s a() {
            return new i(this.f77361a);
        }

        @Override // com.google.android.datatransport.cct.internal.s.a
        public s.a b(@q0 r rVar) {
            this.f77361a = rVar;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.s
    @q0
    public r b() {
        return this.f77360a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        r rVar = this.f77360a;
        r rVarB = ((s) obj).b();
        return rVar == null ? rVarB == null : rVar.equals(rVarB);
    }

    public int hashCode() {
        r rVar = this.f77360a;
        return (rVar == null ? 0 : rVar.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f77360a + "}";
    }

    private i(@q0 r rVar) {
        this.f77360a = rVar;
    }
}
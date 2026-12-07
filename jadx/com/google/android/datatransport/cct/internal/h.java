package com.google.android.datatransport.cct.internal;

import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.r;

/* JADX INFO: compiled from: AutoValue_ExternalPRequestContext.java */
/* JADX INFO: loaded from: classes3.dex */
final class h extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f77358a;

    /* JADX INFO: compiled from: AutoValue_ExternalPRequestContext.java */
    static final class b extends r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f77359a;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r a() {
            return new h(this.f77359a);
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a b(@q0 Integer num) {
            this.f77359a = num;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.r
    @q0
    public Integer b() {
        return this.f77358a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        Integer num = this.f77358a;
        Integer numB = ((r) obj).b();
        return num == null ? numB == null : num.equals(numB);
    }

    public int hashCode() {
        Integer num = this.f77358a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f77358a + "}";
    }

    private h(@q0 Integer num) {
        this.f77358a = num;
    }
}
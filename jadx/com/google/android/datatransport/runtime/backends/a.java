package com.google.android.datatransport.runtime.backends;

import androidx.annotation.q0;
import com.google.android.datatransport.runtime.backends.g;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_BackendRequest.java */
/* JADX INFO: loaded from: classes3.dex */
final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<com.google.android.datatransport.runtime.k> f77428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f77429b;

    /* JADX INFO: compiled from: AutoValue_BackendRequest.java */
    static final class b extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable<com.google.android.datatransport.runtime.k> f77430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f77431b;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.backends.g.a
        public g a() {
            String str = this.f77430a == null ? " events" : "";
            if (str.isEmpty()) {
                return new a(this.f77430a, this.f77431b);
            }
            throw new IllegalStateException("Missing required properties:".concat(str));
        }

        @Override // com.google.android.datatransport.runtime.backends.g.a
        public g.a b(Iterable<com.google.android.datatransport.runtime.k> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f77430a = iterable;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.backends.g.a
        public g.a c(@q0 byte[] bArr) {
            this.f77431b = bArr;
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.g
    public Iterable<com.google.android.datatransport.runtime.k> c() {
        return this.f77428a;
    }

    @Override // com.google.android.datatransport.runtime.backends.g
    @q0
    public byte[] d() {
        return this.f77429b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f77428a.equals(gVar.c())) {
            return Arrays.equals(this.f77429b, gVar instanceof a ? ((a) gVar).f77429b : gVar.d());
        }
        return false;
    }

    public int hashCode() {
        return ((this.f77428a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f77429b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f77428a + ", extras=" + Arrays.toString(this.f77429b) + "}";
    }

    private a(Iterable<com.google.android.datatransport.runtime.k> iterable, @q0 byte[] bArr) {
        this.f77428a = iterable;
        this.f77429b = bArr;
    }
}
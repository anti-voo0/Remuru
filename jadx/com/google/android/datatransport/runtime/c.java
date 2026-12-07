package com.google.android.datatransport.runtime;

import androidx.annotation.q0;
import com.google.android.datatransport.runtime.k;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: AutoValue_EventInternal.java */
/* JADX INFO: loaded from: classes3.dex */
final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f77455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f77456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f77457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f77458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, String> f77459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f77460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f77461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f77462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final byte[] f77463j;

    /* JADX INFO: compiled from: AutoValue_EventInternal.java */
    static final class b extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f77464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f77465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j f77466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f77467d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f77468e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map<String, String> f77469f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f77470g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f77471h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f77472i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] f77473j;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k d() {
            String strA = this.f77464a == null ? " transportName" : "";
            if (this.f77466c == null) {
                strA = androidx.camera.core.k.a(strA, " encodedPayload");
            }
            if (this.f77467d == null) {
                strA = androidx.camera.core.k.a(strA, " eventMillis");
            }
            if (this.f77468e == null) {
                strA = androidx.camera.core.k.a(strA, " uptimeMillis");
            }
            if (this.f77469f == null) {
                strA = androidx.camera.core.k.a(strA, " autoMetadata");
            }
            if (strA.isEmpty()) {
                return new c(this.f77464a, this.f77465b, this.f77466c, this.f77467d.longValue(), this.f77468e.longValue(), this.f77469f, this.f77470g, this.f77471h, this.f77472i, this.f77473j);
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // com.google.android.datatransport.runtime.k.a
        protected Map<String, String> e() {
            Map<String, String> map = this.f77469f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // com.google.android.datatransport.runtime.k.a
        protected k.a f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f77469f = map;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a g(Integer num) {
            this.f77465b = num;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a h(j jVar) {
            if (jVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f77466c = jVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a i(long j10) {
            this.f77467d = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a j(byte[] bArr) {
            this.f77472i = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a k(byte[] bArr) {
            this.f77473j = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a l(Integer num) {
            this.f77470g = num;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a m(String str) {
            this.f77471h = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a n(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f77464a = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.k.a
        public k.a o(long j10) {
            this.f77468e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.k
    protected Map<String, String> c() {
        return this.f77459f;
    }

    @Override // com.google.android.datatransport.runtime.k
    @q0
    public Integer d() {
        return this.f77455b;
    }

    @Override // com.google.android.datatransport.runtime.k
    public j e() {
        return this.f77456c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!this.f77454a.equals(kVar.p())) {
            return false;
        }
        Integer num = this.f77455b;
        if (num == null) {
            if (kVar.d() != null) {
                return false;
            }
        } else if (!num.equals(kVar.d())) {
            return false;
        }
        if (!this.f77456c.equals(kVar.e()) || this.f77457d != kVar.f() || this.f77458e != kVar.q() || !this.f77459f.equals(kVar.c())) {
            return false;
        }
        Integer num2 = this.f77460g;
        if (num2 == null) {
            if (kVar.n() != null) {
                return false;
            }
        } else if (!num2.equals(kVar.n())) {
            return false;
        }
        String str = this.f77461h;
        if (str == null) {
            if (kVar.o() != null) {
                return false;
            }
        } else if (!str.equals(kVar.o())) {
            return false;
        }
        boolean z10 = kVar instanceof c;
        if (Arrays.equals(this.f77462i, z10 ? ((c) kVar).f77462i : kVar.g())) {
            return Arrays.equals(this.f77463j, z10 ? ((c) kVar).f77463j : kVar.h());
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.k
    public long f() {
        return this.f77457d;
    }

    @Override // com.google.android.datatransport.runtime.k
    @q0
    public byte[] g() {
        return this.f77462i;
    }

    @Override // com.google.android.datatransport.runtime.k
    @q0
    public byte[] h() {
        return this.f77463j;
    }

    public int hashCode() {
        int iHashCode = (this.f77454a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f77455b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f77456c.hashCode()) * 1000003;
        long j10 = this.f77457d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f77458e;
        int iHashCode3 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f77459f.hashCode()) * 1000003;
        Integer num2 = this.f77460g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f77461h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f77462i)) * 1000003) ^ Arrays.hashCode(this.f77463j);
    }

    @Override // com.google.android.datatransport.runtime.k
    @q0
    public Integer n() {
        return this.f77460g;
    }

    @Override // com.google.android.datatransport.runtime.k
    @q0
    public String o() {
        return this.f77461h;
    }

    @Override // com.google.android.datatransport.runtime.k
    public String p() {
        return this.f77454a;
    }

    @Override // com.google.android.datatransport.runtime.k
    public long q() {
        return this.f77458e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f77454a + ", code=" + this.f77455b + ", encodedPayload=" + this.f77456c + ", eventMillis=" + this.f77457d + ", uptimeMillis=" + this.f77458e + ", autoMetadata=" + this.f77459f + ", productId=" + this.f77460g + ", pseudonymousId=" + this.f77461h + ", experimentIdsClear=" + Arrays.toString(this.f77462i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f77463j) + "}";
    }

    private c(String str, @q0 Integer num, j jVar, long j10, long j11, Map<String, String> map, @q0 Integer num2, @q0 String str2, @q0 byte[] bArr, @q0 byte[] bArr2) {
        this.f77454a = str;
        this.f77455b = num;
        this.f77456c = jVar;
        this.f77457d = j10;
        this.f77458e = j11;
        this.f77459f = map;
        this.f77460g = num2;
        this.f77461h = str2;
        this.f77462i = bArr;
        this.f77463j = bArr2;
    }
}
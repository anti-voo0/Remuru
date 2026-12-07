package com.squareup.okhttp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: MultipartBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f95259e = u.c("multipart/mixed");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f95260f = u.c("multipart/alternative");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f95261g = u.c("multipart/digest");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f95262h = u.c("multipart/parallel");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f95263i = u.c("multipart/form-data");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f95264j = {58, 32};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte[] f95265k = {13, 10};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte[] f95266l = {45, 45};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okio.o f95267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f95268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<r> f95269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<z> f95270d;

    /* JADX INFO: compiled from: MultipartBuilder.java */
    private static final class a extends z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okio.o f95271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f95272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<r> f95273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<z> f95274d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f95275e = -1;

        public a(u uVar, okio.o oVar, List<r> list, List<z> list2) {
            if (uVar == null) {
                throw new NullPointerException("type == null");
            }
            this.f95271a = oVar;
            this.f95272b = u.c(uVar + "; boundary=" + oVar.s0());
            this.f95273c = com.squareup.okhttp.internal.j.k(list);
            this.f95274d = com.squareup.okhttp.internal.j.k(list2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private long i(okio.m mVar, boolean z10) throws IOException {
            okio.l lVar;
            if (z10) {
                mVar = new okio.l();
                lVar = mVar;
            } else {
                lVar = 0;
            }
            int size = this.f95273c.size();
            long j10 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                r rVar = this.f95273c.get(i10);
                z zVar = this.f95274d.get(i10);
                mVar.write(v.f95266l);
                mVar.v2(this.f95271a);
                mVar.write(v.f95265k);
                if (rVar != null) {
                    int i11 = rVar.i();
                    for (int i12 = 0; i12 < i11; i12++) {
                        mVar.i3(rVar.d(i12)).write(v.f95264j).i3(rVar.k(i12)).write(v.f95265k);
                    }
                }
                u uVarB = zVar.b();
                if (uVarB != null) {
                    mVar.i3("Content-Type: ").i3(uVarB.toString()).write(v.f95265k);
                }
                long jA = zVar.a();
                if (jA != -1) {
                    mVar.i3("Content-Length: ").s1(jA).write(v.f95265k);
                } else if (z10) {
                    lVar.c();
                    return -1L;
                }
                mVar.write(v.f95265k);
                if (z10) {
                    j10 += jA;
                } else {
                    this.f95274d.get(i10).h(mVar);
                }
                mVar.write(v.f95265k);
            }
            mVar.write(v.f95266l);
            mVar.v2(this.f95271a);
            mVar.write(v.f95266l);
            mVar.write(v.f95265k);
            if (!z10) {
                return j10;
            }
            long size2 = lVar.size() + j10;
            lVar.c();
            return size2;
        }

        @Override // com.squareup.okhttp.z
        public long a() throws IOException {
            long j10 = this.f95275e;
            if (j10 != -1) {
                return j10;
            }
            long jI = i(null, true);
            this.f95275e = jI;
            return jI;
        }

        @Override // com.squareup.okhttp.z
        public u b() {
            return this.f95272b;
        }

        @Override // com.squareup.okhttp.z
        public void h(okio.m mVar) throws IOException {
            i(mVar, false);
        }
    }

    public v() {
        this(UUID.randomUUID().toString());
    }

    private static StringBuilder h(StringBuilder sb2, String str) {
        sb2.append('\"');
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\n') {
                sb2.append("%0A");
            } else if (cCharAt == '\r') {
                sb2.append("%0D");
            } else if (cCharAt != '\"') {
                sb2.append(cCharAt);
            } else {
                sb2.append("%22");
            }
        }
        sb2.append('\"');
        return sb2;
    }

    public v d(String str, String str2) {
        e(str, null, z.d(null, str2));
        return this;
    }

    public v e(String str, String str2, z zVar) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        StringBuilder sb2 = new StringBuilder("form-data; name=");
        h(sb2, str);
        if (str2 != null) {
            sb2.append("; filename=");
            h(sb2, str2);
        }
        f(r.h("Content-Disposition", sb2.toString()), zVar);
        return this;
    }

    public v f(r rVar, z zVar) {
        if (zVar == null) {
            throw new NullPointerException("body == null");
        }
        if (rVar != null && rVar.a("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (rVar != null && rVar.a("Content-Length") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        this.f95269c.add(rVar);
        this.f95270d.add(zVar);
        return this;
    }

    public v g(z zVar) {
        f(null, zVar);
        return this;
    }

    public z i() {
        if (this.f95269c.isEmpty()) {
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
        return new a(this.f95268b, this.f95267a, this.f95269c, this.f95270d);
    }

    public v j(u uVar) {
        if (uVar == null) {
            throw new NullPointerException("type == null");
        }
        if (uVar.e().equals("multipart")) {
            this.f95268b = uVar;
            return this;
        }
        throw new IllegalArgumentException("multipart != " + uVar);
    }

    public v(String str) {
        this.f95268b = f95259e;
        this.f95269c = new ArrayList();
        this.f95270d = new ArrayList();
        this.f95267a = okio.o.m(str);
    }
}
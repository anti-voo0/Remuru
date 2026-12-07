package com.google.common.io;

import com.google.common.collect.k6;
import com.google.common.io.k;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: ByteSource.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
public abstract class f {

    /* JADX INFO: compiled from: ByteSource.java */
    class a extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Charset f84206a;

        a(Charset charset) {
            charset.getClass();
            this.f84206a = charset;
        }

        @Override // com.google.common.io.k
        public f a(Charset charset) {
            return charset.equals(this.f84206a) ? f.this : new k.a(charset);
        }

        @Override // com.google.common.io.k
        public Reader m() throws IOException {
            return new InputStreamReader(f.this.m(), this.f84206a);
        }

        @Override // com.google.common.io.k
        public String n() throws IOException {
            return new String(f.this.o(), this.f84206a);
        }

        public String toString() {
            return f.this.toString() + ".asCharSource(" + this.f84206a + ")";
        }
    }

    /* JADX INFO: compiled from: ByteSource.java */
    private static class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final byte[] f84208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f84209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f84210c;

        b(byte[] bytes) {
            this(bytes, 0, bytes.length);
        }

        @Override // com.google.common.io.f
        public long g(OutputStream output) throws IOException {
            output.write(this.f84208a, this.f84209b, this.f84210c);
            return this.f84210c;
        }

        @Override // com.google.common.io.f
        public com.google.common.hash.p j(com.google.common.hash.q hashFunction) throws IOException {
            return hashFunction.k(this.f84208a, this.f84209b, this.f84210c);
        }

        @Override // com.google.common.io.f
        public boolean k() {
            return this.f84210c == 0;
        }

        @Override // com.google.common.io.f
        public InputStream l() {
            return m();
        }

        @Override // com.google.common.io.f
        public InputStream m() {
            return new ByteArrayInputStream(this.f84208a, this.f84209b, this.f84210c);
        }

        @Override // com.google.common.io.f
        @f0
        public <T> T n(com.google.common.io.d<T> processor) throws IOException {
            processor.b(this.f84208a, this.f84209b, this.f84210c);
            return processor.a();
        }

        @Override // com.google.common.io.f
        public byte[] o() {
            byte[] bArr = this.f84208a;
            int i10 = this.f84209b;
            return Arrays.copyOfRange(bArr, i10, this.f84210c + i10);
        }

        @Override // com.google.common.io.f
        public long p() {
            return this.f84210c;
        }

        @Override // com.google.common.io.f
        public com.google.common.base.e0<Long> q() {
            return com.google.common.base.e0.f(Long.valueOf(this.f84210c));
        }

        @Override // com.google.common.io.f
        public f r(long offset, long length) {
            com.google.common.base.j0.p(offset >= 0, "offset (%s) may not be negative", offset);
            com.google.common.base.j0.p(length >= 0, "length (%s) may not be negative", length);
            long jMin = Math.min(offset, this.f84210c);
            return new b(this.f84208a, this.f84209b + ((int) jMin), (int) Math.min(length, ((long) this.f84210c) - jMin));
        }

        public String toString() {
            return "ByteSource.wrap(" + com.google.common.base.c.k(BaseEncoding.a().m(this.f84208a, this.f84209b, this.f84210c), 30, "...") + ")";
        }

        b(byte[] bytes, int offset, int length) {
            this.f84208a = bytes;
            this.f84209b = offset;
            this.f84210c = length;
        }
    }

    /* JADX INFO: compiled from: ByteSource.java */
    private static final class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterable<? extends f> f84211a;

        c(Iterable<? extends f> sources) {
            sources.getClass();
            this.f84211a = sources;
        }

        @Override // com.google.common.io.f
        public boolean k() throws IOException {
            Iterator<? extends f> it = this.f84211a.iterator();
            while (it.hasNext()) {
                if (!it.next().k()) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.io.f
        public InputStream m() throws IOException {
            return new d0(this.f84211a.iterator());
        }

        @Override // com.google.common.io.f
        public long p() throws IOException {
            Iterator<? extends f> it = this.f84211a.iterator();
            long jP = 0;
            while (it.hasNext()) {
                jP += it.next().p();
                if (jP < 0) {
                    return Long.MAX_VALUE;
                }
            }
            return jP;
        }

        @Override // com.google.common.io.f
        public com.google.common.base.e0<Long> q() {
            Iterable<? extends f> iterable = this.f84211a;
            if (!(iterable instanceof Collection)) {
                return com.google.common.base.e0.a();
            }
            Iterator<? extends f> it = iterable.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                com.google.common.base.e0<Long> e0VarQ = it.next().q();
                if (!e0VarQ.e()) {
                    return com.google.common.base.e0.a();
                }
                jLongValue += ((Long) e0VarQ.d()).longValue();
                if (jLongValue < 0) {
                    return com.google.common.base.e0.f(Long.MAX_VALUE);
                }
            }
            return com.google.common.base.e0.f(Long.valueOf(jLongValue));
        }

        public String toString() {
            return "ByteSource.concat(" + this.f84211a + ")";
        }
    }

    /* JADX INFO: compiled from: ByteSource.java */
    private static final class d extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final d f84212d = new d();

        d() {
            super(new byte[0], 0, 0);
        }

        @Override // com.google.common.io.f
        public k a(Charset charset) {
            charset.getClass();
            return k.d.f84253c;
        }

        @Override // com.google.common.io.f.b, com.google.common.io.f
        public byte[] o() {
            return this.f84208a;
        }

        @Override // com.google.common.io.f.b
        public String toString() {
            return "ByteSource.empty()";
        }
    }

    /* JADX INFO: compiled from: ByteSource.java */
    private final class e extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f84213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f84214b;

        e(long offset, long length) {
            com.google.common.base.j0.p(offset >= 0, "offset (%s) may not be negative", offset);
            com.google.common.base.j0.p(length >= 0, "length (%s) may not be negative", length);
            this.f84213a = offset;
            this.f84214b = length;
        }

        private InputStream t(InputStream in) throws IOException {
            long j10 = this.f84213a;
            if (j10 > 0) {
                try {
                    if (h.t(in, j10) < this.f84213a) {
                        in.close();
                        return new ByteArrayInputStream(new byte[0]);
                    }
                } finally {
                }
            }
            return h.f(in, this.f84214b);
        }

        @Override // com.google.common.io.f
        public boolean k() throws IOException {
            return this.f84214b == 0 || super.k();
        }

        @Override // com.google.common.io.f
        public InputStream l() throws IOException {
            return t(f.this.l());
        }

        @Override // com.google.common.io.f
        public InputStream m() throws IOException {
            return t(f.this.m());
        }

        @Override // com.google.common.io.f
        public com.google.common.base.e0<Long> q() {
            com.google.common.base.e0<Long> e0VarQ = f.this.q();
            if (!e0VarQ.e()) {
                return com.google.common.base.e0.a();
            }
            long jLongValue = ((Long) e0VarQ.d()).longValue();
            return com.google.common.base.e0.f(Long.valueOf(Math.min(this.f84214b, jLongValue - Math.min(this.f84213a, jLongValue))));
        }

        @Override // com.google.common.io.f
        public f r(long offset, long length) {
            com.google.common.base.j0.p(offset >= 0, "offset (%s) may not be negative", offset);
            com.google.common.base.j0.p(length >= 0, "length (%s) may not be negative", length);
            long j10 = this.f84214b - offset;
            return j10 <= 0 ? d.f84212d : f.this.r(this.f84213a + offset, Math.min(length, j10));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f.this.toString());
            sb2.append(".slice(");
            sb2.append(this.f84213a);
            sb2.append(", ");
            return android.support.v4.media.session.b.a(sb2, this.f84214b, ")");
        }
    }

    protected f() {
    }

    public static f b(Iterable<? extends f> sources) {
        return new c(sources);
    }

    public static f c(Iterator<? extends f> sources) {
        return new c(k6.B(sources));
    }

    public static f d(f... sources) {
        return new c(k6.E(sources));
    }

    private long h(InputStream in) throws IOException {
        long j10 = 0;
        while (true) {
            long jT = h.t(in, 2147483647L);
            if (jT <= 0) {
                return j10;
            }
            j10 += jT;
        }
    }

    public static f i() {
        return d.f84212d;
    }

    public static f s(byte[] b10) {
        return new b(b10);
    }

    public k a(Charset charset) {
        return new a(charset);
    }

    public boolean e(f other) throws IOException {
        int iN;
        other.getClass();
        byte[] bArrD = h.d();
        byte[] bArr = new byte[8192];
        o oVarB = o.b();
        try {
            InputStream inputStreamM = m();
            oVarB.c(inputStreamM);
            InputStream inputStreamM2 = other.m();
            oVarB.c(inputStreamM2);
            do {
                iN = h.n(inputStreamM, bArrD, 0, 8192);
                if (iN != h.n(inputStreamM2, bArr, 0, 8192) || !Arrays.equals(bArrD, bArr)) {
                    return false;
                }
            } while (iN == 8192);
            oVarB.close();
            return true;
        } finally {
        }
    }

    @y5.a
    public long f(com.google.common.io.e sink) throws IOException {
        sink.getClass();
        o oVarB = o.b();
        try {
            InputStream inputStreamM = m();
            oVarB.c(inputStreamM);
            OutputStream outputStreamC = sink.c();
            oVarB.c(outputStreamC);
            return h.b(inputStreamM, outputStreamC);
        } finally {
        }
    }

    @y5.a
    public long g(OutputStream output) throws IOException {
        output.getClass();
        o oVarB = o.b();
        try {
            InputStream inputStreamM = m();
            oVarB.c(inputStreamM);
            return h.b(inputStreamM, output);
        } finally {
        }
    }

    public com.google.common.hash.p j(com.google.common.hash.q hashFunction) throws IOException {
        com.google.common.hash.r rVarI = hashFunction.i();
        g(com.google.common.hash.o.a(rVarI));
        return rVarI.n();
    }

    public boolean k() throws IOException {
        com.google.common.base.e0<Long> e0VarQ = q();
        if (e0VarQ.e()) {
            return ((Long) e0VarQ.d()).longValue() == 0;
        }
        o oVarB = o.b();
        try {
            InputStream inputStreamM = m();
            oVarB.c(inputStreamM);
            return inputStreamM.read() == -1;
        } finally {
        }
    }

    public InputStream l() throws IOException {
        InputStream inputStreamM = m();
        return inputStreamM instanceof BufferedInputStream ? (BufferedInputStream) inputStreamM : new BufferedInputStream(inputStreamM);
    }

    public abstract InputStream m() throws IOException;

    @f0
    @y5.a
    public <T> T n(com.google.common.io.d<T> dVar) throws IOException {
        dVar.getClass();
        o oVarB = o.b();
        try {
            InputStream inputStreamM = m();
            oVarB.c(inputStreamM);
            return (T) h.o(inputStreamM, dVar);
        } finally {
        }
    }

    public byte[] o() throws IOException {
        o oVarB = o.b();
        try {
            InputStream inputStreamM = m();
            oVarB.c(inputStreamM);
            com.google.common.base.e0<Long> e0VarQ = q();
            return e0VarQ.e() ? h.v(inputStreamM, ((Long) e0VarQ.d()).longValue()) : h.u(inputStreamM);
        } catch (Throwable th) {
            try {
                oVarB.d(th);
                throw null;
            } finally {
                oVarB.close();
            }
        }
    }

    public long p() throws IOException {
        com.google.common.base.e0<Long> e0VarQ = q();
        if (e0VarQ.e()) {
            return ((Long) e0VarQ.d()).longValue();
        }
        o oVarB = o.b();
        try {
            InputStream inputStreamM = m();
            oVarB.c(inputStreamM);
            return h(inputStreamM);
        } catch (IOException unused) {
            oVarB.close();
            oVarB = o.b();
            try {
                InputStream inputStreamM2 = m();
                oVarB.c(inputStreamM2);
                return h.e(inputStreamM2);
            } finally {
            }
        } finally {
        }
    }

    public com.google.common.base.e0<Long> q() {
        return com.google.common.base.e0.a();
    }

    public f r(long offset, long length) {
        return new e(offset, length);
    }
}
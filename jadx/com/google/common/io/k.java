package com.google.common.io;

import com.google.common.collect.k6;
import com.google.common.io.f;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: CharSource.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
public abstract class k {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CharSource.java */
    final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Charset f84246a;

        a(Charset charset) {
            charset.getClass();
            this.f84246a = charset;
        }

        @Override // com.google.common.io.f
        public k a(Charset charset) {
            return charset.equals(this.f84246a) ? k.this : new f.a(charset);
        }

        @Override // com.google.common.io.f
        public InputStream m() throws IOException {
            return new h0(k.this.m(), this.f84246a, 8192);
        }

        public String toString() {
            return k.this.toString() + ".asByteSource(" + this.f84246a + ")";
        }
    }

    /* JADX INFO: compiled from: CharSource.java */
    private static class b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.common.base.o0 f84248b = com.google.common.base.o0.l("\r\n|\n|\r");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final CharSequence f84249a;

        /* JADX INFO: compiled from: CharSource.java */
        class a extends com.google.common.collect.c<String> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Iterator<String> f84250c;

            a() {
                this.f84250c = b.f84248b.n(b.this.f84249a).iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public String a() {
                if (this.f84250c.hasNext()) {
                    String next = this.f84250c.next();
                    if (this.f84250c.hasNext() || !next.isEmpty()) {
                        return next;
                    }
                }
                b();
                return null;
            }
        }

        protected b(CharSequence seq) {
            seq.getClass();
            this.f84249a = seq;
        }

        private Iterator<String> t() {
            return new a();
        }

        @Override // com.google.common.io.k
        public boolean i() {
            return this.f84249a.length() == 0;
        }

        @Override // com.google.common.io.k
        public long j() {
            return this.f84249a.length();
        }

        @Override // com.google.common.io.k
        public com.google.common.base.e0<Long> k() {
            return com.google.common.base.e0.f(Long.valueOf(this.f84249a.length()));
        }

        @Override // com.google.common.io.k
        public Reader m() {
            return new i(this.f84249a);
        }

        @Override // com.google.common.io.k
        public String n() {
            return this.f84249a.toString();
        }

        @Override // com.google.common.io.k
        @tb.a
        public String o() {
            a aVar = new a();
            if (aVar.hasNext()) {
                return (String) aVar.next();
            }
            return null;
        }

        @Override // com.google.common.io.k
        public k6<String> p() {
            return k6.B(new a());
        }

        @Override // com.google.common.io.k
        @f0
        public <T> T q(z<T> processor) throws IOException {
            a aVar = new a();
            while (aVar.hasNext()) {
                processor.b((String) aVar.next());
            }
            return processor.a();
        }

        public String toString() {
            return "CharSource.wrap(" + com.google.common.base.c.k(this.f84249a, 30, "...") + ")";
        }
    }

    /* JADX INFO: compiled from: CharSource.java */
    private static final class c extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterable<? extends k> f84252a;

        c(Iterable<? extends k> sources) {
            sources.getClass();
            this.f84252a = sources;
        }

        @Override // com.google.common.io.k
        public boolean i() throws IOException {
            Iterator<? extends k> it = this.f84252a.iterator();
            while (it.hasNext()) {
                if (!it.next().i()) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.io.k
        public long j() throws IOException {
            Iterator<? extends k> it = this.f84252a.iterator();
            long j10 = 0;
            while (it.hasNext()) {
                j10 += it.next().j();
            }
            return j10;
        }

        @Override // com.google.common.io.k
        public com.google.common.base.e0<Long> k() {
            Iterator<? extends k> it = this.f84252a.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                com.google.common.base.e0<Long> e0VarK = it.next().k();
                if (!e0VarK.e()) {
                    return com.google.common.base.e0.a();
                }
                jLongValue += ((Long) e0VarK.d()).longValue();
            }
            return com.google.common.base.e0.f(Long.valueOf(jLongValue));
        }

        @Override // com.google.common.io.k
        public Reader m() throws IOException {
            return new e0(this.f84252a.iterator());
        }

        public String toString() {
            return "CharSource.concat(" + this.f84252a + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CharSource.java */
    static final class d extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final d f84253c = new d();

        private d() {
            super((CharSequence) "");
        }

        @Override // com.google.common.io.k.b
        public String toString() {
            return "CharSource.empty()";
        }
    }

    /* JADX INFO: compiled from: CharSource.java */
    private static class e extends b {
        protected e(String seq) {
            super(seq);
        }

        @Override // com.google.common.io.k
        public long e(j sink) throws IOException {
            sink.getClass();
            o oVarB = o.b();
            try {
                Writer writerB = sink.b();
                oVarB.c(writerB);
                writerB.write((String) this.f84249a);
                return this.f84249a.length();
            } finally {
            }
        }

        @Override // com.google.common.io.k
        public long f(Appendable appendable) throws IOException {
            appendable.append(this.f84249a);
            return this.f84249a.length();
        }

        @Override // com.google.common.io.k.b, com.google.common.io.k
        public Reader m() {
            return new StringReader((String) this.f84249a);
        }
    }

    protected k() {
    }

    public static k b(Iterable<? extends k> sources) {
        return new c(sources);
    }

    public static k c(Iterator<? extends k> sources) {
        return new c(k6.B(sources));
    }

    public static k d(k... sources) {
        return new c(k6.E(sources));
    }

    private long g(Reader reader) throws IOException {
        long j10 = 0;
        while (true) {
            long jSkip = reader.skip(Long.MAX_VALUE);
            if (jSkip == 0) {
                return j10;
            }
            j10 += jSkip;
        }
    }

    public static k h() {
        return d.f84253c;
    }

    public static k r(CharSequence charSequence) {
        return charSequence instanceof String ? new e(charSequence) : new b(charSequence);
    }

    public f a(Charset charset) {
        return new a(charset);
    }

    @y5.a
    public long e(j sink) throws IOException {
        sink.getClass();
        o oVarB = o.b();
        try {
            Reader readerM = m();
            oVarB.c(readerM);
            Writer writerB = sink.b();
            oVarB.c(writerB);
            return l.b(readerM, writerB);
        } finally {
        }
    }

    @y5.a
    public long f(Appendable appendable) throws IOException {
        appendable.getClass();
        o oVarB = o.b();
        try {
            Reader readerM = m();
            oVarB.c(readerM);
            return l.b(readerM, appendable);
        } finally {
        }
    }

    public boolean i() throws IOException {
        com.google.common.base.e0<Long> e0VarK = k();
        if (e0VarK.e()) {
            return ((Long) e0VarK.d()).longValue() == 0;
        }
        o oVarB = o.b();
        try {
            Reader readerM = m();
            oVarB.c(readerM);
            return readerM.read() == -1;
        } finally {
        }
    }

    public long j() throws IOException {
        com.google.common.base.e0<Long> e0VarK = k();
        if (e0VarK.e()) {
            return ((Long) e0VarK.d()).longValue();
        }
        o oVarB = o.b();
        try {
            Reader readerM = m();
            oVarB.c(readerM);
            return g(readerM);
        } finally {
        }
    }

    public com.google.common.base.e0<Long> k() {
        return com.google.common.base.e0.a();
    }

    public BufferedReader l() throws IOException {
        Reader readerM = m();
        return readerM instanceof BufferedReader ? (BufferedReader) readerM : new BufferedReader(readerM);
    }

    public abstract Reader m() throws IOException;

    public String n() throws IOException {
        o oVarB = o.b();
        try {
            Reader readerM = m();
            oVarB.c(readerM);
            return l.k(readerM);
        } finally {
        }
    }

    @tb.a
    public String o() throws IOException {
        o oVarB = o.b();
        try {
            BufferedReader bufferedReaderL = l();
            oVarB.c(bufferedReaderL);
            return bufferedReaderL.readLine();
        } finally {
        }
    }

    public k6<String> p() throws IOException {
        o oVarB = o.b();
        try {
            BufferedReader bufferedReaderL = l();
            oVarB.c(bufferedReaderL);
            ArrayList arrayList = new ArrayList();
            while (true) {
                String line = bufferedReaderL.readLine();
                if (line == null) {
                    return k6.z(arrayList);
                }
                arrayList.add(line);
            }
        } finally {
        }
    }

    @f0
    @y5.a
    public <T> T q(z<T> zVar) throws IOException {
        zVar.getClass();
        o oVarB = o.b();
        try {
            Reader readerM = m();
            oVarB.c(readerM);
            return (T) l.h(readerM, zVar);
        } finally {
        }
    }
}
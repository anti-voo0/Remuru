package org.jsoup.parser;

import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/* JADX INFO: compiled from: StreamParser.java */
/* JADX INFO: loaded from: classes7.dex */
public class s implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f117151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0 f117152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f117153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private org.jsoup.nodes.f f117154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f117155e;

    /* JADX INFO: compiled from: StreamParser.java */
    final class a implements Iterator<org.jsoup.nodes.o>, org.jsoup.select.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<org.jsoup.nodes.o> f117156a = new LinkedList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private org.jsoup.nodes.o f117157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private org.jsoup.nodes.o f117158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private org.jsoup.nodes.o f117159d;

        a() {
        }

        private void d() {
            if (s.this.f117155e || this.f117158c != null) {
                return;
            }
            if (!this.f117156a.isEmpty()) {
                this.f117158c = this.f117156a.remove();
                return;
            }
            while (s.this.f117152b.z()) {
                if (!this.f117156a.isEmpty()) {
                    this.f117158c = this.f117156a.remove();
                    return;
                }
            }
            s.this.x();
            s.this.close();
            org.jsoup.nodes.o oVar = this.f117159d;
            if (oVar != null) {
                this.f117158c = oVar;
                this.f117159d = null;
            }
        }

        @Override // org.jsoup.select.o
        public void a(org.jsoup.nodes.v vVar, int i10) {
            if (vVar instanceof org.jsoup.nodes.o) {
                org.jsoup.nodes.o oVar = (org.jsoup.nodes.o) vVar;
                this.f117159d = oVar;
                org.jsoup.nodes.o oVarB3 = oVar.b3();
                if (oVarB3 != null) {
                    this.f117156a.add(oVarB3);
                }
            }
        }

        @Override // org.jsoup.select.o
        public void c(org.jsoup.nodes.v vVar, int i10) {
            org.jsoup.nodes.o oVarJ0;
            if (!(vVar instanceof org.jsoup.nodes.o) || (oVarJ0 = vVar.J0()) == null) {
                return;
            }
            this.f117156a.add(oVarJ0);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public org.jsoup.nodes.o next() {
            d();
            org.jsoup.nodes.o oVar = this.f117158c;
            if (oVar == null) {
                throw new NoSuchElementException();
            }
            this.f117157b = oVar;
            this.f117158c = null;
            return oVar;
        }

        void f() {
            this.f117156a.clear();
            this.f117159d = null;
            this.f117158c = null;
            this.f117157b = null;
            s.this.f117155e = false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            d();
            return this.f117158c != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            org.jsoup.nodes.o oVar = this.f117157b;
            if (oVar == null) {
                throw new NoSuchElementException();
            }
            oVar.M0();
        }
    }

    public s(r rVar) {
        a aVar = new a();
        this.f117153c = aVar;
        this.f117155e = false;
        this.f117151a = rVar;
        p0 p0VarD = rVar.d();
        this.f117152b = p0VarD;
        p0VarD.n(aVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f117152b.a();
    }

    public org.jsoup.nodes.f d() throws IOException {
        org.jsoup.nodes.f fVarF = f();
        this.f117152b.y();
        return fVarF;
    }

    public List<org.jsoup.nodes.v> e() throws IOException {
        this.f117152b.y();
        return this.f117152b.b();
    }

    public org.jsoup.nodes.f f() {
        org.jsoup.nodes.f fVar = this.f117152b.f117122d;
        this.f117154d = fVar;
        org.jsoup.helper.k.r(fVar, "Must run parse() before calling.");
        return this.f117154d;
    }

    public org.jsoup.nodes.o g(String str) throws IOException {
        org.jsoup.nodes.o oVarR = r(str);
        org.jsoup.helper.k.e(oVarR, "No elements matched the query '%s' in the document.", str);
        return oVarR;
    }

    public org.jsoup.nodes.o h(String str) throws IOException {
        org.jsoup.nodes.o oVarU = u(str);
        org.jsoup.helper.k.e(oVarU, "No elements matched the query '%s' in the document.", str);
        return oVarU;
    }

    public s i(Reader reader, String str) {
        close();
        this.f117153c.f();
        this.f117152b.k(reader, str, this.f117151a);
        this.f117154d = this.f117152b.f117122d;
        return this;
    }

    public Iterator<org.jsoup.nodes.o> iterator() {
        return this.f117153c;
    }

    public s k(String str, String str2) {
        return i(new StringReader(str), str2);
    }

    public s o(Reader reader, org.jsoup.nodes.o oVar, String str) {
        i(reader, str);
        this.f117152b.l(oVar);
        return this;
    }

    public s p(String str, org.jsoup.nodes.o oVar, String str2) {
        return o(new StringReader(str), oVar, str2);
    }

    public org.jsoup.nodes.o r(String str) throws IOException {
        return t(org.jsoup.select.t.C(str));
    }

    public org.jsoup.nodes.o t(org.jsoup.select.k kVar) throws IOException {
        org.jsoup.nodes.o oVarC3 = f().C3(kVar);
        return oVarC3 != null ? oVarC3 : v(kVar);
    }

    public org.jsoup.nodes.o u(String str) throws IOException {
        return v(org.jsoup.select.t.C(str));
    }

    public org.jsoup.nodes.o v(org.jsoup.select.k kVar) throws IOException {
        try {
            return y().filter(kVar.d(f())).findFirst().orElse(null);
        } catch (UncheckedIOException e10) {
            throw e10.getCause();
        }
    }

    public s x() {
        this.f117155e = true;
        return this;
    }

    public Stream<org.jsoup.nodes.o> y() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(this.f117153c, 273), false);
    }
}
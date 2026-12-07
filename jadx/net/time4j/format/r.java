package net.time4j.format;

import net.time4j.engine.ChronoException;
import net.time4j.g0;

/* JADX INFO: compiled from: RawValues.java */
/* JADX INFO: loaded from: classes7.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private net.time4j.engine.p f113850a = new b();

    /* JADX INFO: compiled from: RawValues.java */
    private static class b implements net.time4j.engine.p {
        private b() {
        }

        @Override // net.time4j.engine.p
        public boolean f() {
            return false;
        }

        @Override // net.time4j.engine.p
        public <V> V i(net.time4j.engine.q<V> qVar) {
            throw new ChronoException(g0.a(qVar, new StringBuilder("Not supported:")));
        }

        @Override // net.time4j.engine.p
        public boolean o(net.time4j.engine.q<?> qVar) {
            return false;
        }

        @Override // net.time4j.engine.p
        public <V> V p(net.time4j.engine.q<V> qVar) {
            throw new ChronoException(g0.a(qVar, new StringBuilder("Not supported:")));
        }

        @Override // net.time4j.engine.p
        public int s(net.time4j.engine.q<Integer> qVar) {
            return Integer.MIN_VALUE;
        }

        public String toString() {
            return "raw-values={}";
        }

        @Override // net.time4j.engine.p
        public <V> V v(net.time4j.engine.q<V> qVar) {
            throw new ChronoException(g0.a(qVar, new StringBuilder("Not supported:")));
        }

        @Override // net.time4j.engine.p
        public net.time4j.tz.k x() {
            throw new ChronoException("Timezone does not exist.");
        }

        b(a aVar) {
        }
    }

    public void a(net.time4j.engine.p pVar) {
        if (pVar == null) {
            throw new NullPointerException("Missing raw values.");
        }
        this.f113850a = pVar;
    }

    public net.time4j.engine.p b() {
        return this.f113850a;
    }
}
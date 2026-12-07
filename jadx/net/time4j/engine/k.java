package net.time4j.engine;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import net.time4j.engine.m;
import net.time4j.engine.x;

/* JADX INFO: compiled from: CalendarFamily.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T extends m<T>> extends x<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<String, ? extends l<T>> f113503h;

    /* JADX INFO: compiled from: CalendarFamily.java */
    public static final class b<T extends m<T>> extends x.a<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map<String, ? extends l<T>> f113504f;

        private b(Class<T> cls, u<T> uVar, Map<String, ? extends l<T>> map) {
            super(cls, uVar);
            if (map.isEmpty()) {
                throw new IllegalArgumentException("Missing calendar variants.");
            }
            this.f113504f = map;
        }

        public static <T extends m<T>> b<T> i(Class<T> cls, u<T> uVar, Map<String, ? extends l<T>> map) {
            return new b<>(cls, uVar, map);
        }

        @Override // net.time4j.engine.x.a
        public x.a a(q qVar, a0 a0Var) {
            super.a(qVar, a0Var);
            return this;
        }

        @Override // net.time4j.engine.x.a
        public x.a b(s sVar) {
            super.b(sVar);
            return this;
        }

        public <V> b<T> f(q<V> qVar, a0<T, V> a0Var) {
            super.a(qVar, a0Var);
            return this;
        }

        public b<T> g(s sVar) {
            super.b(sVar);
            return this;
        }

        @Override // net.time4j.engine.x.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public k<T> c() {
            k<T> kVar = new k<>(this.f113513a, this.f113515c, this.f113516d, this.f113517e, this.f113504f);
            x.a0(kVar);
            return kVar;
        }
    }

    /* JADX INFO: compiled from: CalendarFamily.java */
    private static class c<D extends m<D>> implements k0<D>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final transient l<D> f113505a;
        private final Class<D> chronoType;
        private final String variant;

        private Object readResolve() throws ObjectStreamException {
            return new c(x.W(this.chronoType), this.variant);
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(D d10, D d11) {
            long jD = d10.d();
            long jD2 = d11.d();
            if (jD < jD2) {
                return -1;
            }
            return jD > jD2 ? 1 : 0;
        }

        @Override // net.time4j.engine.k0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public D r0(D d10) {
            if (d10.d() == this.f113505a.g()) {
                return null;
            }
            return (D) d10.R(i.f113477b);
        }

        @Override // java.util.Comparator
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (this.chronoType == cVar.chronoType && this.variant.equals(cVar.variant)) {
                    return true;
                }
            }
            return false;
        }

        @Override // net.time4j.engine.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public D A0(D d10) {
            if (d10.d() == this.f113505a.e()) {
                return null;
            }
            return (D) d10.S(i.f113477b);
        }

        public int hashCode() {
            return (this.variant.hashCode() * 31) + this.chronoType.hashCode();
        }

        @Override // net.time4j.engine.k0
        public boolean o() {
            return true;
        }

        private c(x<D> xVar, String str) {
            this.f113505a = xVar.A(str);
            this.chronoType = xVar.D();
            this.variant = str;
        }
    }

    @Override // net.time4j.engine.x
    public l<T> A(String str) {
        if (str.isEmpty()) {
            y();
            throw null;
        }
        l<T> lVar = this.f113503h.get(str);
        if (lVar != null) {
            return lVar;
        }
        super.A(str);
        throw null;
    }

    @Override // net.time4j.engine.x
    public boolean V(q<?> qVar) {
        return super.V(qVar) || (qVar instanceof b0);
    }

    public k0<T> b0(String str) {
        return new c(this, str);
    }

    public k0<T> c0(q0 q0Var) {
        return b0(q0Var.t());
    }

    @Override // net.time4j.engine.x
    public l<T> y() {
        throw new ChronoException("Cannot determine calendar system without variant.");
    }

    private k(Class<T> cls, u<T> uVar, Map<q<?>, a0<T, ?>> map, List<s> list, Map<String, ? extends l<T>> map2) {
        super(cls, uVar, map, list);
        this.f113503h = map2;
    }
}
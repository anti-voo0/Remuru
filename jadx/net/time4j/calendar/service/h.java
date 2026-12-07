package net.time4j.calendar.service;

import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.lang.Comparable;
import net.time4j.calendar.o0;
import net.time4j.engine.b0;
import net.time4j.engine.h0;
import net.time4j.engine.q;
import net.time4j.engine.r;
import net.time4j.engine.v;
import net.time4j.engine.x;

/* JADX INFO: compiled from: StdDateElement.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h<V extends Comparable<V>, T extends r<T>> extends net.time4j.format.d<V> implements o0<V, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient char f113385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient boolean f113386c;
    private final Class<T> chrono;

    /* JADX INFO: compiled from: StdDateElement.java */
    private static class a<T extends r<T>> implements v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f113387a;

        a(boolean z10) {
            this.f113387a = z10;
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T apply(T t10) {
            b0 b0Var = b0.UTC;
            long jLongValue = ((Long) t10.v(b0Var)).longValue();
            return (T) t10.I(b0Var, this.f113387a ? jLongValue - 1 : jLongValue + 1);
        }
    }

    public h(String str, Class<T> cls, char c10, boolean z10) {
        super(str);
        this.chrono = cls;
        this.f113385b = c10;
        this.f113386c = z10;
    }

    @Override // net.time4j.engine.e
    protected boolean A(net.time4j.engine.e<?> eVar) {
        return this.chrono == ((h) eVar).chrono;
    }

    protected Class<T> L() {
        return this.chrono;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.calendar.o0
    public v<T> b() {
        return h0.l(this);
    }

    @Override // net.time4j.calendar.o0
    public v<T> c() {
        return h0.j(this);
    }

    @Override // net.time4j.calendar.o0
    public v<T> e() {
        return h0.c(this);
    }

    @Override // net.time4j.calendar.o0
    public v<T> f() {
        return h0.d(this);
    }

    public v<T> i() {
        return this.f113386c ? new a(true) : h0.f(this);
    }

    @Override // net.time4j.engine.e, net.time4j.engine.q
    public char l() {
        return this.f113385b;
    }

    public v<T> m() {
        return this.f113386c ? new a(false) : h0.h(this);
    }

    protected Object readResolve() throws ObjectStreamException {
        String strName = name();
        for (q<?> qVar : x.W(this.chrono).N()) {
            if (qVar.name().equals(strName)) {
                return qVar;
            }
        }
        throw new InvalidObjectException(strName);
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }
}
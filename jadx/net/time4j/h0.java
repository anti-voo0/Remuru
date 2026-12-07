package net.time4j;

import java.lang.Enum;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: NavigationOperator.java */
/* JADX INFO: loaded from: classes7.dex */
final class h0<V extends Enum<V>> extends q<l0> {
    private final V A;
    private final int B;
    private final net.time4j.engine.v<n0> C;

    /* JADX INFO: compiled from: NavigationOperator.java */
    class a implements net.time4j.engine.v<n0> {
        a() {
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n0 apply(n0 n0Var) {
            return (n0) h0.this.l(n0Var);
        }
    }

    h0(net.time4j.engine.q<V> qVar, int i10, V v10) {
        super(qVar, i10);
        if (v10 == null) {
            throw new NullPointerException("Missing value.");
        }
        this.A = v10;
        this.B = ((Enum[]) qVar.getType().getEnumConstants()).length;
        this.C = new a();
    }

    private int k(int i10) {
        int iOrdinal = this.A.ordinal();
        switch (d()) {
            case 9:
                return iOrdinal <= i10 ? iOrdinal + this.B : iOrdinal;
            case 10:
                return iOrdinal >= i10 ? iOrdinal - this.B : iOrdinal;
            case 11:
                return iOrdinal < i10 ? iOrdinal + this.B : iOrdinal;
            case 12:
                return iOrdinal > i10 ? iOrdinal - this.B : iOrdinal;
            default:
                throw new AssertionError("Unknown: " + d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends net.time4j.engine.r<T>> T l(T t10) {
        String str;
        net.time4j.engine.q<l0> qVar = l0.f114065o;
        if (t10.o(qVar)) {
            l0 l0Var = (l0) t10.v(qVar);
            int iOrdinal = ((Enum) Enum.class.cast(l0Var.v(c()))).ordinal();
            return k(iOrdinal) == iOrdinal ? t10 : (T) t10.J(qVar, l0Var.S(r3 - iOrdinal, l0Var.z().g0(c())));
        }
        switch (d()) {
            case 9:
                str = "setToNext";
                break;
            case 10:
                str = "setToPrevious";
                break;
            case 11:
                str = "setToNextOrSame";
                break;
            case 12:
                str = "setToPreviousOrSame";
                break;
            default:
                throw new AssertionError("Unknown: " + d());
        }
        throw new ChronoException(g0.a(c(), androidx.camera.core.processing.util.e.a(str, "()-operation not supported on: ")));
    }

    @Override // net.time4j.engine.v
    public Object apply(Object obj) {
        return (l0) l((l0) obj);
    }

    @Override // net.time4j.q
    net.time4j.engine.v<n0> h() {
        return this.C;
    }

    public l0 j(l0 l0Var) {
        return (l0) l(l0Var);
    }
}
package net.time4j.engine;

/* JADX INFO: compiled from: BasicUnit.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f implements w {
    protected f() {
    }

    protected final <T extends r<T>> o0<T> a(T t10) {
        return b(t10.z());
    }

    protected <T extends r<T>> o0<T> b(x<T> xVar) {
        return null;
    }

    @Override // net.time4j.engine.w
    public boolean o() {
        return Double.compare(getLength(), 86400.0d) >= 0;
    }
}
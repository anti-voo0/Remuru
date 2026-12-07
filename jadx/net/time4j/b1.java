package net.time4j;

/* JADX INFO: compiled from: ValueOperator.java */
/* JADX INFO: loaded from: classes7.dex */
final class b1<T> implements net.time4j.engine.v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.v<T> f112617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f112618b;

    private b1(net.time4j.engine.v<T> vVar, Object obj) {
        this.f112617a = vVar;
        this.f112618b = obj;
    }

    static <T> b1 b(net.time4j.engine.v<T> vVar, Object obj) {
        return new b1(vVar, obj);
    }

    Object a() {
        return this.f112618b;
    }

    @Override // net.time4j.engine.v
    public T apply(T t10) {
        return this.f112617a.apply(t10);
    }
}
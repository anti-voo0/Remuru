package com.annimon.stream.operator;

/* JADX INFO: compiled from: ObjTakeUntilIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class u2<T> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.annimon.stream.iterator.a<? extends T> f73447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.f0<? super T> f73448e;

    public u2(com.annimon.stream.iterator.a<? extends T> aVar, com.annimon.stream.function.f0<? super T> f0Var) {
        this.f73447d = aVar;
        this.f73448e = f0Var;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        boolean z10 = this.f73447d.hasNext() && !(this.f73184c && this.f73448e.a(this.f73447d.a(), this.f73182a));
        this.f73183b = z10;
        if (z10) {
            this.f73182a = this.f73447d.next();
        }
    }
}
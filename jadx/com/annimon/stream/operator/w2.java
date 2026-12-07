package com.annimon.stream.operator;

/* JADX INFO: compiled from: ObjTakeWhileIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class w2<T> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.annimon.stream.iterator.a<? extends T> f73465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.f0<? super T> f73466e;

    public w2(com.annimon.stream.iterator.a<? extends T> aVar, com.annimon.stream.function.f0<? super T> f0Var) {
        this.f73465d = aVar;
        this.f73466e = f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    @Override // com.annimon.stream.iterator.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void a() {
        boolean z10;
        if (this.f73465d.hasNext()) {
            com.annimon.stream.function.f0<? super T> f0Var = this.f73466e;
            int iA = this.f73465d.a();
            Object next = this.f73465d.next();
            this.f73182a = next;
            z10 = f0Var.a(iA, next);
        }
        this.f73183b = z10;
    }
}
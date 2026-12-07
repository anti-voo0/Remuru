package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjConcat.java */
/* JADX INFO: loaded from: classes3.dex */
public class t1<T> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Iterator<? extends T> f73437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f73438f = true;

    public t1(Iterator<? extends T> it, Iterator<? extends T> it2) {
        this.f73436d = it;
        this.f73437e = it2;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        if (this.f73438f) {
            if (this.f73436d.hasNext()) {
                this.f73182a = this.f73436d.next();
                this.f73183b = true;
                return;
            }
            this.f73438f = false;
        }
        if (!this.f73437e.hasNext()) {
            this.f73183b = false;
        } else {
            this.f73182a = this.f73437e.next();
            this.f73183b = true;
        }
    }
}
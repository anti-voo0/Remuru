package com.google.common.eventbus;

import com.google.common.base.b0;

/* JADX INFO: compiled from: DeadEvent.java */
/* JADX INFO: loaded from: classes4.dex */
@e
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f83773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f83774b;

    public c(Object source, Object event) {
        source.getClass();
        this.f83773a = source;
        event.getClass();
        this.f83774b = event;
    }

    public Object a() {
        return this.f83774b;
    }

    public Object b() {
        return this.f83773a;
    }

    public String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("source", this.f83773a);
        bVarC.f("event", this.f83774b);
        return bVarC.toString();
    }
}
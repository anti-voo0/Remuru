package com.google.common.eventbus;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: SubscriberExceptionContext.java */
/* JADX INFO: loaded from: classes4.dex */
@e
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f83798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f83799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f83800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f83801d;

    k(f eventBus, Object event, Object subscriber, Method subscriberMethod) {
        eventBus.getClass();
        this.f83798a = eventBus;
        event.getClass();
        this.f83799b = event;
        subscriber.getClass();
        this.f83800c = subscriber;
        subscriberMethod.getClass();
        this.f83801d = subscriberMethod;
    }

    public Object a() {
        return this.f83799b;
    }

    public f b() {
        return this.f83798a;
    }

    public Object c() {
        return this.f83800c;
    }

    public Method d() {
        return this.f83801d;
    }
}
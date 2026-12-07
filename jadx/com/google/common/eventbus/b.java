package com.google.common.eventbus;

import com.google.common.eventbus.f;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AsyncEventBus.java */
/* JADX INFO: loaded from: classes4.dex */
@e
public class b extends f {
    public b(String identifier, Executor executor) {
        super(identifier, executor, d.c(), f.a.f83791a);
    }

    public b(Executor executor, l subscriberExceptionHandler) {
        super("default", executor, d.c(), subscriberExceptionHandler);
    }

    public b(Executor executor) {
        super("default", executor, d.c(), f.a.f83791a);
    }
}
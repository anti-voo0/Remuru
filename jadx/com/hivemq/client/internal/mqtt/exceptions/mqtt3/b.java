package com.hivemq.client.internal.mqtt.exceptions.mqtt3;

import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Mqtt3ExceptionFactory.map((Throwable) obj);
    }
}
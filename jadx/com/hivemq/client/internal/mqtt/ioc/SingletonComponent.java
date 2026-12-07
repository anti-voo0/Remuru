package com.hivemq.client.internal.mqtt.ioc;

import com.hivemq.client.internal.mqtt.ioc.ClientComponent;
import com.hivemq.client.internal.shaded.dagger.Component;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
@Component
public interface SingletonComponent {

    @NotNull
    public static final SingletonComponent INSTANCE = DaggerSingletonComponent.create();

    ClientComponent.Builder clientComponentBuilder();
}
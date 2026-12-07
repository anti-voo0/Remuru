package com.hivemq.client.mqtt.mqtt3.message;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3Message {
    @NotNull
    Mqtt3MessageType getType();
}
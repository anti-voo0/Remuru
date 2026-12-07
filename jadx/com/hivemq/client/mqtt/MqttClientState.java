package com.hivemq.client.mqtt;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes5.dex */
public enum MqttClientState {
    DISCONNECTED,
    CONNECTING,
    CONNECTED,
    DISCONNECTED_RECONNECT,
    CONNECTING_RECONNECT;


    @NotNull
    private static final EnumSet<MqttClientState> CONNECTED_OR_RECONNECT = EnumSet.of(CONNECTED, DISCONNECTED_RECONNECT, CONNECTING_RECONNECT);

    public boolean isConnected() {
        return this == CONNECTED;
    }

    public boolean isConnectedOrReconnect() {
        return CONNECTED_OR_RECONNECT.contains(this);
    }
}
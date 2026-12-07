package com.hivemq.client.mqtt.mqtt3.message;

import com.hivemq.client.annotations.DoNotImplement;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3ReturnCode {
    int getCode();

    boolean isError();
}
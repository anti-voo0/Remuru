package com.hivemq.client.mqtt.mqtt5.message.connect;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5ConnectRestrictionsBuilderBase<B extends Mqtt5ConnectRestrictionsBuilderBase<B>> {
    @CheckReturnValue
    @NotNull
    B maximumPacketSize(int i10);

    @CheckReturnValue
    @NotNull
    B receiveMaximum(int i10);

    @CheckReturnValue
    @NotNull
    B requestProblemInformation(boolean z10);

    @CheckReturnValue
    @NotNull
    B requestResponseInformation(boolean z10);

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: sendMaximum */
    B mo15sendMaximum(int i10);

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: sendMaximumPacketSize */
    B mo16sendMaximumPacketSize(int i10);

    @CheckReturnValue
    @NotNull
    B sendTopicAliasMaximum(int i10);

    @CheckReturnValue
    @NotNull
    B topicAliasMaximum(int i10);
}
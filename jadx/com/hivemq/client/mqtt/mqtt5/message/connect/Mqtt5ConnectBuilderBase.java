package com.hivemq.client.mqtt.mqtt5.message.connect;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.auth.Mqtt5EnhancedAuthMechanism;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder;
import com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5SimpleAuth;
import com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5SimpleAuthBuilder;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilderBase;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictionsBuilder;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublishBuilder;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5ConnectBuilderBase<B extends Mqtt5ConnectBuilderBase<B>> {
    @CheckReturnValue
    @NotNull
    B cleanStart(boolean z10);

    @CheckReturnValue
    @NotNull
    B enhancedAuth(@Nullable Mqtt5EnhancedAuthMechanism mqtt5EnhancedAuthMechanism);

    @CheckReturnValue
    @NotNull
    B keepAlive(int i10);

    @CheckReturnValue
    @NotNull
    B noKeepAlive();

    @CheckReturnValue
    @NotNull
    B noSessionExpiry();

    @CheckReturnValue
    @NotNull
    B restrictions(@NotNull Mqtt5ConnectRestrictions mqtt5ConnectRestrictions);

    @CheckReturnValue
    Mqtt5ConnectRestrictionsBuilder.Nested<? extends B> restrictions();

    @CheckReturnValue
    @NotNull
    B sessionExpiryInterval(long j10);

    @CheckReturnValue
    Mqtt5SimpleAuthBuilder.Nested<? extends B> simpleAuth();

    @CheckReturnValue
    @NotNull
    B simpleAuth(@Nullable Mqtt5SimpleAuth mqtt5SimpleAuth);

    @CheckReturnValue
    Mqtt5UserPropertiesBuilder.Nested<? extends B> userProperties();

    @CheckReturnValue
    @NotNull
    B userProperties(@NotNull Mqtt5UserProperties mqtt5UserProperties);

    @CheckReturnValue
    @NotNull
    B willPublish(@Nullable Mqtt5Publish mqtt5Publish);

    @CheckReturnValue
    Mqtt5WillPublishBuilder.Nested<? extends B> willPublish();
}
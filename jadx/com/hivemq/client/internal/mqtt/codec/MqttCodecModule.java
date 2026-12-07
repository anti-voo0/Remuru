package com.hivemq.client.internal.mqtt.codec;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttMessageDecoders;
import com.hivemq.client.internal.mqtt.codec.decoder.mqtt3.Mqtt3ClientMessageDecoders;
import com.hivemq.client.internal.mqtt.codec.decoder.mqtt5.Mqtt5ClientMessageDecoders;
import com.hivemq.client.internal.mqtt.codec.encoder.MqttMessageEncoders;
import com.hivemq.client.internal.mqtt.codec.encoder.mqtt3.Mqtt3ClientMessageEncoders;
import com.hivemq.client.internal.mqtt.codec.encoder.mqtt5.Mqtt5ClientMessageEncoders;
import com.hivemq.client.internal.mqtt.ioc.ConnectionScope;
import com.hivemq.client.internal.shaded.dagger.Lazy;
import com.hivemq.client.internal.shaded.dagger.Module;
import com.hivemq.client.internal.shaded.dagger.Provides;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.MqttVersion;

/* JADX INFO: loaded from: classes5.dex */
@Module
public abstract class MqttCodecModule {

    /* JADX INFO: renamed from: com.hivemq.client.internal.mqtt.codec.MqttCodecModule$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$hivemq$client$mqtt$MqttVersion;

        static {
            int[] iArr = new int[MqttVersion.values().length];
            $SwitchMap$com$hivemq$client$mqtt$MqttVersion = iArr;
            try {
                iArr[MqttVersion.MQTT_5_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hivemq$client$mqtt$MqttVersion[MqttVersion.MQTT_3_1_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @ConnectionScope
    @Provides
    @NotNull
    static MqttMessageDecoders provideMessageDecoders(@NotNull MqttClientConfig mqttClientConfig, @NotNull Lazy<Mqtt5ClientMessageDecoders> lazy, @NotNull Lazy<Mqtt3ClientMessageDecoders> lazy2) {
        int i10 = AnonymousClass1.$SwitchMap$com$hivemq$client$mqtt$MqttVersion[mqttClientConfig.getMqttVersion().ordinal()];
        if (i10 == 1) {
            return lazy.get();
        }
        if (i10 == 2) {
            return lazy2.get();
        }
        throw new IllegalStateException();
    }

    @ConnectionScope
    @Provides
    @NotNull
    static MqttMessageEncoders provideMessageEncoders(@NotNull MqttClientConfig mqttClientConfig, @NotNull Lazy<Mqtt5ClientMessageEncoders> lazy, @NotNull Lazy<Mqtt3ClientMessageEncoders> lazy2) {
        int i10 = AnonymousClass1.$SwitchMap$com$hivemq$client$mqtt$MqttVersion[mqttClientConfig.getMqttVersion().ordinal()];
        if (i10 == 1) {
            return lazy.get();
        }
        if (i10 == 2) {
            return lazy2.get();
        }
        throw new IllegalStateException();
    }
}
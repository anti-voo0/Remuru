package com.hivemq.client.internal.mqtt.handler.publish.incoming;

import com.hivemq.client.internal.annotations.CallByThread;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.HandleList;
import com.hivemq.client.mqtt.MqttGlobalPublishFilter;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import org.reactivestreams.v;

/* JADX INFO: loaded from: classes5.dex */
public class MqttGlobalIncomingPublishFlow extends MqttIncomingPublishFlow {

    @NotNull
    private final MqttGlobalPublishFilter filter;

    @Nullable
    private HandleList.Handle<MqttGlobalIncomingPublishFlow> handle;

    MqttGlobalIncomingPublishFlow(@NotNull v<? super Mqtt5Publish> vVar, @NotNull MqttClientConfig mqttClientConfig, @NotNull MqttIncomingQosHandler mqttIncomingQosHandler, @NotNull MqttGlobalPublishFilter mqttGlobalPublishFilter, boolean z10) {
        super(vVar, mqttClientConfig, mqttIncomingQosHandler, z10);
        this.filter = mqttGlobalPublishFilter;
    }

    @NotNull
    MqttGlobalPublishFilter getFilter() {
        return this.filter;
    }

    @Nullable
    HandleList.Handle<MqttGlobalIncomingPublishFlow> getHandle() {
        return this.handle;
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow, io.reactivex.k
    @CallByThread("Netty EventLoop")
    public /* bridge */ /* synthetic */ void onComplete() {
        super.onComplete();
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow, io.reactivex.k
    @CallByThread("Netty EventLoop")
    public /* bridge */ /* synthetic */ void onError(@NotNull Throwable th) {
        super.onError(th);
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow
    @CallByThread("Netty EventLoop")
    public /* bridge */ /* synthetic */ void onNext(@NotNull Mqtt5Publish mqtt5Publish) {
        super.onNext(mqtt5Publish);
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow, org.reactivestreams.w
    public /* bridge */ /* synthetic */ void request(long j10) {
        super.request(j10);
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow, java.lang.Runnable
    @CallByThread("Netty EventLoop")
    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow
    void runCancel() {
        this.incomingPublishService.incomingPublishFlows.cancelGlobal(this);
        super.runCancel();
    }

    void setHandle(@NotNull HandleList.Handle<MqttGlobalIncomingPublishFlow> handle) {
        this.handle = handle;
    }
}
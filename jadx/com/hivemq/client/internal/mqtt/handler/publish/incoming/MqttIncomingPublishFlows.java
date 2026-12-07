package com.hivemq.client.internal.mqtt.handler.publish.incoming;

import com.hivemq.client.internal.annotations.NotThreadSafe;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImpl;
import com.hivemq.client.internal.mqtt.ioc.ClientScope;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribe;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscription;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribe;
import com.hivemq.client.internal.mqtt.message.unsubscribe.unsuback.mqtt3.Mqtt3UnsubAckView;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.HandleList;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.MqttGlobalPublishFilter;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAckReasonCode;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAckReasonCode;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@NotThreadSafe
@ClientScope
public class MqttIncomingPublishFlows {

    @NotNull
    private final MqttSubscribedPublishFlows subscribedFlows = new MqttSubscribedPublishFlowTree();

    @Nullable
    private final HandleList<MqttGlobalIncomingPublishFlow>[] globalFlows = new HandleList[MqttGlobalPublishFilter.values().length];

    @Inject
    MqttIncomingPublishFlows() {
    }

    private static void add(@NotNull MqttStatefulPublishWithFlows mqttStatefulPublishWithFlows, @Nullable HandleList<MqttGlobalIncomingPublishFlow> handleList) {
        if (handleList == null) {
            return;
        }
        Object first = handleList.getFirst();
        while (true) {
            HandleList.Handle handle = (HandleList.Handle) first;
            if (handle == null) {
                return;
            }
            mqttStatefulPublishWithFlows.add((MqttIncomingPublishFlow) handle.getElement());
            first = handle.getNext();
        }
    }

    void cancel(@NotNull MqttSubscribedPublishFlow mqttSubscribedPublishFlow) {
        this.subscribedFlows.cancel(mqttSubscribedPublishFlow);
    }

    void cancelGlobal(@NotNull MqttGlobalIncomingPublishFlow mqttGlobalIncomingPublishFlow) {
        int iOrdinal = mqttGlobalIncomingPublishFlow.getFilter().ordinal();
        HandleList<MqttGlobalIncomingPublishFlow> handleList = this.globalFlows[iOrdinal];
        HandleList.Handle<MqttGlobalIncomingPublishFlow> handle = mqttGlobalIncomingPublishFlow.getHandle();
        if (handleList == null || handle == null) {
            return;
        }
        handleList.remove(handle);
        if (handleList.isEmpty()) {
            this.globalFlows[iOrdinal] = null;
        }
    }

    public void clear(@NotNull Throwable th) {
        this.subscribedFlows.clear(th);
        int i10 = 0;
        while (true) {
            HandleList<MqttGlobalIncomingPublishFlow>[] handleListArr = this.globalFlows;
            if (i10 >= handleListArr.length) {
                return;
            }
            HandleList<MqttGlobalIncomingPublishFlow> handleList = handleListArr[i10];
            if (handleList != null) {
                Object first = handleList.getFirst();
                while (true) {
                    HandleList.Handle handle = (HandleList.Handle) first;
                    if (handle != null) {
                        ((MqttGlobalIncomingPublishFlow) handle.getElement()).onError(th);
                        first = handle.getNext();
                    }
                }
            }
            this.globalFlows[i10] = null;
            i10++;
        }
    }

    void findMatching(@NotNull MqttStatefulPublishWithFlows mqttStatefulPublishWithFlows) {
        this.subscribedFlows.findMatching(mqttStatefulPublishWithFlows);
        if (mqttStatefulPublishWithFlows.subscriptionFound) {
            add(mqttStatefulPublishWithFlows, this.globalFlows[MqttGlobalPublishFilter.SUBSCRIBED.ordinal()]);
        } else {
            add(mqttStatefulPublishWithFlows, this.globalFlows[MqttGlobalPublishFilter.UNSOLICITED.ordinal()]);
        }
        add(mqttStatefulPublishWithFlows, this.globalFlows[MqttGlobalPublishFilter.ALL.ordinal()]);
        if (mqttStatefulPublishWithFlows.isEmpty()) {
            add(mqttStatefulPublishWithFlows, this.globalFlows[MqttGlobalPublishFilter.REMAINING.ordinal()]);
        }
    }

    @NotNull
    public Map<Integer, List<MqttSubscription>> getSubscriptions() {
        return this.subscribedFlows.getSubscriptions();
    }

    public void subAck(@NotNull MqttSubscribe mqttSubscribe, int i10, @NotNull ImmutableList<Mqtt5SubAckReasonCode> immutableList) {
        ImmutableList<MqttSubscription> subscriptions = mqttSubscribe.getSubscriptions();
        boolean z10 = subscriptions.size() > immutableList.size();
        for (int i11 = 0; i11 < subscriptions.size(); i11++) {
            this.subscribedFlows.suback(subscriptions.get(i11).getTopicFilter(), i10, z10 || immutableList.get(i11).isError());
        }
    }

    public void subscribe(@NotNull MqttSubscribe mqttSubscribe, int i10, @Nullable MqttSubscribedPublishFlow mqttSubscribedPublishFlow) {
        ImmutableList<MqttSubscription> subscriptions = mqttSubscribe.getSubscriptions();
        for (int i11 = 0; i11 < subscriptions.size(); i11++) {
            this.subscribedFlows.subscribe(subscriptions.get(i11), i10, mqttSubscribedPublishFlow);
        }
    }

    public void subscribeGlobal(@NotNull MqttGlobalIncomingPublishFlow mqttGlobalIncomingPublishFlow) {
        int iOrdinal = mqttGlobalIncomingPublishFlow.getFilter().ordinal();
        HandleList<MqttGlobalIncomingPublishFlow> handleList = this.globalFlows[iOrdinal];
        if (handleList == null) {
            handleList = new HandleList<>();
            this.globalFlows[iOrdinal] = handleList;
        }
        mqttGlobalIncomingPublishFlow.setHandle(handleList.add(mqttGlobalIncomingPublishFlow));
    }

    public void unsubscribe(@NotNull MqttUnsubscribe mqttUnsubscribe, @NotNull ImmutableList<Mqtt5UnsubAckReasonCode> immutableList) {
        ImmutableList<MqttTopicFilterImpl> topicFilters = mqttUnsubscribe.getTopicFilters();
        boolean z10 = immutableList == Mqtt3UnsubAckView.REASON_CODES_ALL_SUCCESS;
        for (int i10 = 0; i10 < topicFilters.size(); i10++) {
            if (z10 || !immutableList.get(i10).isError()) {
                this.subscribedFlows.unsubscribe(topicFilters.get(i10));
            }
        }
    }
}
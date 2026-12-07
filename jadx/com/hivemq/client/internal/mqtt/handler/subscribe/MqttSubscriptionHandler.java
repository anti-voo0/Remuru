package com.hivemq.client.internal.mqtt.handler.subscribe;

import com.hivemq.client.internal.annotations.CallByThread;
import com.hivemq.client.internal.logging.InternalLogger;
import com.hivemq.client.internal.logging.InternalLoggerFactory;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientConnectionConfig;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.handler.MqttSessionAwareHandler;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectUtil;
import com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttGlobalIncomingPublishFlow;
import com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlows;
import com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttSubscribedPublishFlow;
import com.hivemq.client.internal.mqtt.ioc.ClientScope;
import com.hivemq.client.internal.mqtt.message.MqttCommonReasonCode;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttStatefulSubscribe;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribe;
import com.hivemq.client.internal.mqtt.message.subscribe.suback.MqttSubAck;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttStatefulUnsubscribe;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribe;
import com.hivemq.client.internal.mqtt.message.unsubscribe.unsuback.MqttUnsubAck;
import com.hivemq.client.internal.mqtt.message.unsubscribe.unsuback.mqtt3.Mqtt3UnsubAckView;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Ranges;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.internal.util.collections.IntIndex;
import com.hivemq.client.internal.util.collections.NodeList;
import com.hivemq.client.mqtt.MqttClientState;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5SubAckException;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5UnsubAckException;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAckReasonCode;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAckReasonCode;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes5.dex */
@ClientScope
public class MqttSubscriptionHandler extends MqttSessionAwareHandler implements Runnable {
    public static final int MAX_SUB_PENDING = 10;

    @NotNull
    private final MqttClientConfig clientConfig;

    @Nullable
    private MqttSubOrUnsubWithFlow currentPending;

    @NotNull
    private final MqttIncomingPublishFlows incomingPublishFlows;

    @Nullable
    private MqttSubOrUnsubWithFlow sendPending;
    private boolean subscriptionIdentifiersAvailable;

    @NotNull
    public static final String NAME = "subscription";

    @NotNull
    private static final InternalLogger LOGGER = InternalLoggerFactory.getLogger(MqttSubscriptionHandler.class);
    private static final IntIndex.Spec<MqttSubOrUnsubWithFlow> INDEX_SPEC = new IntIndex.Spec<>((ToIntFunction) new d(), 4);

    @NotNull
    private final NodeList<MqttSubOrUnsubWithFlow> pending = new NodeList<>();
    private int nextSubscriptionIdentifier = 1;

    @NotNull
    private final IntIndex<MqttSubOrUnsubWithFlow> pendingIndex = new IntIndex<>(INDEX_SPEC);

    @NotNull
    private final Ranges packetIdentifiers = new Ranges(65526, 65535);

    @Inject
    MqttSubscriptionHandler(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttIncomingPublishFlows mqttIncomingPublishFlows) {
        this.clientConfig = mqttClientConfig;
        this.incomingPublishFlows = mqttIncomingPublishFlows;
    }

    public static /* synthetic */ void a(MqttSubscriptionHandler mqttSubscriptionHandler, MqttSubscriptionFlow mqttSubscriptionFlow, MqttSubscribe mqttSubscribe) {
        mqttSubscriptionHandler.getClass();
        if (mqttSubscriptionFlow.init()) {
            int i10 = mqttSubscriptionHandler.nextSubscriptionIdentifier;
            mqttSubscriptionHandler.nextSubscriptionIdentifier = i10 + 1;
            mqttSubscriptionHandler.incomingPublishFlows.subscribe(mqttSubscribe, i10, mqttSubscriptionFlow instanceof MqttSubscribedPublishFlow ? (MqttSubscribedPublishFlow) mqttSubscriptionFlow : null);
            mqttSubscriptionHandler.queue(new MqttSubscribeWithFlow(mqttSubscribe, i10, mqttSubscriptionFlow));
        }
    }

    public static /* synthetic */ void b(MqttSubscriptionHandler mqttSubscriptionHandler, MqttSubOrUnsubAckFlow mqttSubOrUnsubAckFlow, MqttUnsubscribe mqttUnsubscribe) {
        mqttSubscriptionHandler.getClass();
        if (mqttSubOrUnsubAckFlow.init()) {
            mqttSubscriptionHandler.queue(new MqttUnsubscribeWithFlow(mqttUnsubscribe, mqttSubOrUnsubAckFlow));
        }
    }

    public static /* synthetic */ void c(MqttSubscriptionHandler mqttSubscriptionHandler, Integer num, List list) {
        mqttSubscriptionHandler.getClass();
        mqttSubscriptionHandler.pending.addFirst(new MqttSubscribeWithFlow(new MqttSubscribe(ImmutableList.copyOf((Collection) list), MqttUserPropertiesImpl.NO_USER_PROPERTIES), num.intValue(), null));
    }

    private void completePending(@NotNull MqttSubOrUnsubWithFlow mqttSubOrUnsubWithFlow) {
        this.pending.remove(mqttSubOrUnsubWithFlow);
        this.packetIdentifiers.returnId(mqttSubOrUnsubWithFlow.packetIdentifier);
        run();
    }

    public static /* synthetic */ void d(MqttSubscriptionHandler mqttSubscriptionHandler, MqttGlobalIncomingPublishFlow mqttGlobalIncomingPublishFlow) {
        mqttSubscriptionHandler.getClass();
        if (mqttGlobalIncomingPublishFlow.init()) {
            mqttSubscriptionHandler.incomingPublishFlows.subscribeGlobal(mqttGlobalIncomingPublishFlow);
        }
    }

    private void queue(@NotNull MqttSubOrUnsubWithFlow mqttSubOrUnsubWithFlow) {
        this.pending.add(mqttSubOrUnsubWithFlow);
        if (this.sendPending == null) {
            this.sendPending = mqttSubOrUnsubWithFlow;
            run();
        }
    }

    private void readSubAck(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttSubAck mqttSubAck) {
        MqttSubOrUnsubWithFlow mqttSubOrUnsubWithFlowRemove = this.pendingIndex.remove(mqttSubAck.getPacketIdentifier());
        if (mqttSubOrUnsubWithFlowRemove == null) {
            MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "Unknown packet identifier for SUBACK");
            return;
        }
        if (!(mqttSubOrUnsubWithFlowRemove instanceof MqttSubscribeWithFlow)) {
            MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "SUBACK received for an UNSUBSCRIBE");
            return;
        }
        MqttSubscribeWithFlow mqttSubscribeWithFlow = (MqttSubscribeWithFlow) mqttSubOrUnsubWithFlowRemove;
        MqttSubscriptionFlow<MqttSubAck> flow = mqttSubscribeWithFlow.getFlow();
        ImmutableList<Mqtt5SubAckReasonCode> reasonCodes = mqttSubAck.getReasonCodes();
        boolean z10 = mqttSubscribeWithFlow.subscribe.getSubscriptions().size() != reasonCodes.size();
        boolean zAllErrors = MqttCommonReasonCode.allErrors(mqttSubAck.getReasonCodes());
        this.incomingPublishFlows.subAck(mqttSubscribeWithFlow.subscribe, mqttSubscribeWithFlow.subscriptionIdentifier, reasonCodes);
        if (flow != null) {
            if (z10 || zAllErrors) {
                String str = z10 ? "Count of Reason Codes in SUBACK does not match count of subscriptions in SUBSCRIBE" : "SUBACK contains only Error Codes";
                if (flow.isCancelled()) {
                    LOGGER.warn(str.concat(" but the SubAck flow has been cancelled"));
                } else {
                    flow.onError(new Mqtt5SubAckException(mqttSubAck, str));
                }
            } else if (flow.isCancelled()) {
                LOGGER.warn("Subscribe was successful but the SubAck flow has been cancelled");
            } else {
                flow.onSuccess(mqttSubAck);
            }
        }
        completePending(mqttSubscribeWithFlow);
    }

    private void readUnsubAck(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttUnsubAck mqttUnsubAck) {
        MqttSubOrUnsubWithFlow mqttSubOrUnsubWithFlowRemove = this.pendingIndex.remove(mqttUnsubAck.getPacketIdentifier());
        if (mqttSubOrUnsubWithFlowRemove == null) {
            MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "Unknown packet identifier for UNSUBACK");
            return;
        }
        if (!(mqttSubOrUnsubWithFlowRemove instanceof MqttUnsubscribeWithFlow)) {
            MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, "UNSUBACK received for a SUBSCRIBE");
            return;
        }
        MqttUnsubscribeWithFlow mqttUnsubscribeWithFlow = (MqttUnsubscribeWithFlow) mqttSubOrUnsubWithFlowRemove;
        MqttSubOrUnsubAckFlow<MqttUnsubAck> flow = mqttUnsubscribeWithFlow.getFlow();
        ImmutableList<Mqtt5UnsubAckReasonCode> reasonCodes = mqttUnsubAck.getReasonCodes();
        boolean z10 = mqttUnsubscribeWithFlow.unsubscribe.getTopicFilters().size() != reasonCodes.size();
        boolean zAllErrors = MqttCommonReasonCode.allErrors(mqttUnsubAck.getReasonCodes());
        if (reasonCodes == Mqtt3UnsubAckView.REASON_CODES_ALL_SUCCESS || !(z10 || zAllErrors)) {
            this.incomingPublishFlows.unsubscribe(mqttUnsubscribeWithFlow.unsubscribe, reasonCodes);
            if (flow.isCancelled()) {
                LOGGER.warn("Unsubscribe was successful but the UnsubAck flow has been cancelled");
            } else {
                flow.onSuccess(mqttUnsubAck);
            }
        } else {
            String str = z10 ? "Count of Reason Codes in UNSUBACK does not match count of Topic Filters in UNSUBSCRIBE" : "UNSUBACK contains only Error Codes";
            if (flow.isCancelled()) {
                LOGGER.warn(str.concat(" but the UnsubAck flow has been cancelled"));
            } else {
                flow.onError(new Mqtt5UnsubAckException(mqttUnsubAck, str));
            }
        }
        completePending(mqttUnsubscribeWithFlow);
    }

    private void writeSubscribe(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttSubscribeWithFlow mqttSubscribeWithFlow) {
        MqttStatefulSubscribe mqttStatefulSubscribeCreateStateful = mqttSubscribeWithFlow.subscribe.createStateful(mqttSubscribeWithFlow.packetIdentifier, this.subscriptionIdentifiersAvailable ? mqttSubscribeWithFlow.subscriptionIdentifier : -1);
        this.currentPending = mqttSubscribeWithFlow;
        channelHandlerContext.write(mqttStatefulSubscribeCreateStateful, channelHandlerContext.voidPromise());
        this.currentPending = null;
    }

    private void writeUnsubscribe(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttUnsubscribeWithFlow mqttUnsubscribeWithFlow) {
        MqttStatefulUnsubscribe mqttStatefulUnsubscribeCreateStateful = mqttUnsubscribeWithFlow.unsubscribe.createStateful(mqttUnsubscribeWithFlow.packetIdentifier);
        this.currentPending = mqttUnsubscribeWithFlow;
        channelHandlerContext.write(mqttStatefulUnsubscribeCreateStateful, channelHandlerContext.voidPromise());
        this.currentPending = null;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelRead(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj) {
        if (obj instanceof MqttSubAck) {
            readSubAck(channelHandlerContext, (MqttSubAck) obj);
        } else if (obj instanceof MqttUnsubAck) {
            readUnsubAck(channelHandlerContext, (MqttUnsubAck) obj);
        } else {
            channelHandlerContext.fireChannelRead(obj);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Throwable th) {
        MqttSubOrUnsubWithFlow mqttSubOrUnsubWithFlow;
        if ((th instanceof IOException) || (mqttSubOrUnsubWithFlow = this.currentPending) == null) {
            channelHandlerContext.fireExceptionCaught(th);
            return;
        }
        this.pending.remove(mqttSubOrUnsubWithFlow);
        this.packetIdentifiers.returnId(this.currentPending.packetIdentifier);
        this.pendingIndex.remove(this.currentPending.packetIdentifier);
        MqttSubscriptionFlow<?> flow = this.currentPending.getFlow();
        if (flow != null) {
            flow.onError(th);
        }
        MqttSubOrUnsubWithFlow mqttSubOrUnsubWithFlow2 = this.currentPending;
        if (mqttSubOrUnsubWithFlow2 instanceof MqttSubscribeWithFlow) {
            MqttSubscribeWithFlow mqttSubscribeWithFlow = (MqttSubscribeWithFlow) mqttSubOrUnsubWithFlow2;
            this.incomingPublishFlows.subAck(mqttSubscribeWithFlow.subscribe, mqttSubscribeWithFlow.subscriptionIdentifier, ImmutableList.of(Mqtt5SubAckReasonCode.UNSPECIFIED_ERROR));
        }
        this.currentPending = null;
    }

    @Override // com.hivemq.client.internal.mqtt.handler.MqttSessionAwareHandler
    public void onSessionEnd(@NotNull Throwable th) {
        int i10;
        super.onSessionEnd(th);
        this.pendingIndex.clear();
        this.sendPending = null;
        NodeList.Node first = this.pending.getFirst();
        while (true) {
            MqttSubOrUnsubWithFlow mqttSubOrUnsubWithFlow = (MqttSubOrUnsubWithFlow) first;
            if (mqttSubOrUnsubWithFlow == null || (i10 = mqttSubOrUnsubWithFlow.packetIdentifier) == 0) {
                break;
            }
            this.packetIdentifiers.returnId(i10);
            mqttSubOrUnsubWithFlow.packetIdentifier = 0;
            first = mqttSubOrUnsubWithFlow.getNext();
        }
        if (this.clientConfig.isResubscribeIfSessionExpired() && this.clientConfig.getState() != MqttClientState.DISCONNECTED) {
            return;
        }
        this.incomingPublishFlows.clear(th);
        NodeList.Node first2 = this.pending.getFirst();
        while (true) {
            MqttSubOrUnsubWithFlow mqttSubOrUnsubWithFlow2 = (MqttSubOrUnsubWithFlow) first2;
            if (mqttSubOrUnsubWithFlow2 == null) {
                this.pending.clear();
                this.nextSubscriptionIdentifier = 1;
                return;
            } else {
                MqttSubscriptionFlow<?> flow = mqttSubOrUnsubWithFlow2.getFlow();
                if (flow != null) {
                    flow.onError(th);
                }
                first2 = mqttSubOrUnsubWithFlow2.getNext();
            }
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.MqttSessionAwareHandler
    public void onSessionStartOrResume(@NotNull MqttClientConnectionConfig mqttClientConnectionConfig, @NotNull EventLoop eventLoop) {
        this.subscriptionIdentifiersAvailable = mqttClientConnectionConfig.areSubscriptionIdentifiersAvailable();
        if (!this.hasSession) {
            this.incomingPublishFlows.getSubscriptions().forEach(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.handler.subscribe.a
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    MqttSubscriptionHandler.c(this.f91333a, (Integer) obj, (List) obj2);
                }
            });
        }
        this.pendingIndex.clear();
        MqttSubOrUnsubWithFlow mqttSubOrUnsubWithFlow = (MqttSubOrUnsubWithFlow) this.pending.getFirst();
        this.sendPending = mqttSubOrUnsubWithFlow;
        if (mqttSubOrUnsubWithFlow != null) {
            eventLoop.execute(this);
        }
        super.onSessionStartOrResume(mqttClientConnectionConfig, eventLoop);
    }

    @Override // java.lang.Runnable
    @CallByThread("Netty EventLoop")
    public void run() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext == null) {
            return;
        }
        MqttSubOrUnsubWithFlow next = this.sendPending;
        int i10 = 0;
        while (next != null && this.pendingIndex.size() < 10) {
            if (next.packetIdentifier == 0) {
                int id2 = this.packetIdentifiers.getId();
                if (id2 == -1) {
                    LOGGER.error("No Packet Identifier available for (UN)SUBSCRIBE. This must not happen and is a bug.");
                    return;
                }
                next.packetIdentifier = id2;
            }
            this.pendingIndex.put(next);
            if (this.sendPending instanceof MqttSubscribeWithFlow) {
                writeSubscribe(channelHandlerContext, (MqttSubscribeWithFlow) next);
            } else {
                writeUnsubscribe(channelHandlerContext, (MqttUnsubscribeWithFlow) next);
            }
            i10++;
            next = next.getNext();
            this.sendPending = next;
        }
        if (i10 > 0) {
            channelHandlerContext.flush();
        }
    }

    public void subscribe(@NotNull final MqttSubscribe mqttSubscribe, @NotNull final MqttSubscriptionFlow<MqttSubAck> mqttSubscriptionFlow) {
        mqttSubscriptionFlow.getEventLoop().execute(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.subscribe.b
            @Override // java.lang.Runnable
            public final void run() {
                MqttSubscriptionHandler.a(this.f91334a, mqttSubscriptionFlow, mqttSubscribe);
            }
        });
    }

    public void subscribeGlobal(@NotNull final MqttGlobalIncomingPublishFlow mqttGlobalIncomingPublishFlow) {
        mqttGlobalIncomingPublishFlow.getEventLoop().execute(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.subscribe.e
            @Override // java.lang.Runnable
            public final void run() {
                MqttSubscriptionHandler.d(this.f91340a, mqttGlobalIncomingPublishFlow);
            }
        });
    }

    public void unsubscribe(@NotNull final MqttUnsubscribe mqttUnsubscribe, @NotNull final MqttSubOrUnsubAckFlow<MqttUnsubAck> mqttSubOrUnsubAckFlow) {
        mqttSubOrUnsubAckFlow.getEventLoop().execute(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.subscribe.c
            @Override // java.lang.Runnable
            public final void run() {
                MqttSubscriptionHandler.b(this.f91337a, mqttSubOrUnsubAckFlow, mqttUnsubscribe);
            }
        });
    }
}
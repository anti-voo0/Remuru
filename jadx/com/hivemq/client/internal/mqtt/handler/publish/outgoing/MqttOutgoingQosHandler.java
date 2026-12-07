package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.annotations.CallByThread;
import com.hivemq.client.internal.logging.InternalLogger;
import com.hivemq.client.internal.logging.InternalLoggerFactory;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientConnectionConfig;
import com.hivemq.client.internal.mqtt.advanced.interceptor.MqttClientInterceptors;
import com.hivemq.client.internal.mqtt.exceptions.MqttClientStateExceptions;
import com.hivemq.client.internal.mqtt.handler.MqttSessionAwareHandler;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectUtil;
import com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttPubRelWithFlow;
import com.hivemq.client.internal.mqtt.ioc.ClientScope;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult;
import com.hivemq.client.internal.mqtt.message.publish.MqttStatefulPublish;
import com.hivemq.client.internal.mqtt.message.publish.puback.MqttPubAck;
import com.hivemq.client.internal.mqtt.message.publish.pubcomp.MqttPubComp;
import com.hivemq.client.internal.mqtt.message.publish.pubrec.MqttPubRec;
import com.hivemq.client.internal.mqtt.message.publish.pubrel.MqttPubRel;
import com.hivemq.client.internal.mqtt.message.publish.pubrel.MqttPubRelBuilder;
import com.hivemq.client.internal.netty.ContextFuture;
import com.hivemq.client.internal.netty.DefaultContextPromise;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.org.jctools.queues.SpscUnboundedArrayQueue;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Ranges;
import com.hivemq.client.internal.util.collections.IntIndex;
import com.hivemq.client.internal.util.collections.NodeList;
import com.hivemq.client.mqtt.MqttClientState;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.exceptions.ConnectionClosedException;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.qos1.Mqtt5OutgoingQos1Interceptor;
import com.hivemq.client.mqtt.mqtt5.advanced.interceptor.qos2.Mqtt5OutgoingQos2Interceptor;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5PubAckException;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5PubRecException;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;
import com.hivemq.client.mqtt.mqtt5.message.publish.puback.Mqtt5PubAckReasonCode;
import com.hivemq.client.mqtt.mqtt5.message.publish.pubrec.Mqtt5PubRecReasonCode;
import io.reactivex.l;
import io.reactivex.q;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.u;
import org.reactivestreams.w;
import qb.o;

/* JADX INFO: loaded from: classes5.dex */
@ClientScope
public class MqttOutgoingQosHandler extends MqttSessionAwareHandler implements q<MqttPublishWithFlow>, Runnable, ContextFuture.Listener<MqttPublishWithFlow> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_CONCURRENT_PUBLISH_FLOWABLES = 64;
    private static final boolean QOS_2_COMPLETE_RESULT = false;

    @NotNull
    private final MqttClientConfig clientConfig;

    @Nullable
    private MqttPublishWithFlow currentPending;

    @Nullable
    private MqttPubOrRelWithFlow resendPending;
    private int sendMaximum;
    private int shrinkRequests;

    @Nullable
    private w subscription;

    @Nullable
    private MqttTopicAliasMapping topicAliasMapping;

    @NotNull
    public static final String NAME = "qos.outgoing";

    @NotNull
    private static final InternalLogger LOGGER = InternalLoggerFactory.getLogger(MqttOutgoingQosHandler.class);
    private static final IntIndex.Spec<MqttPubOrRelWithFlow> INDEX_SPEC = new IntIndex.Spec<>(new b());

    @NotNull
    private final SpscUnboundedArrayQueue<MqttPublishWithFlow> queue = new SpscUnboundedArrayQueue<>(32);

    @NotNull
    private final AtomicInteger queuedCounter = new AtomicInteger();

    @NotNull
    private final NodeList<MqttPubOrRelWithFlow> pending = new NodeList<>();

    @NotNull
    private final Ranges packetIdentifiers = new Ranges(1, 0);

    @NotNull
    private final IntIndex<MqttPubOrRelWithFlow> pendingIndex = new IntIndex<>(INDEX_SPEC);

    @NotNull
    private final MqttPublishFlowables publishFlowables = new MqttPublishFlowables();

    @Inject
    MqttOutgoingQosHandler(@NotNull MqttClientConfig mqttClientConfig) {
        this.clientConfig = mqttClientConfig;
    }

    public static /* synthetic */ u b(l lVar) {
        return lVar;
    }

    @NotNull
    private MqttPubRel buildPubRel(@NotNull MqttPublish mqttPublish, @NotNull MqttPubRec mqttPubRec) {
        Mqtt5OutgoingQos2Interceptor outgoingQos2Interceptor;
        MqttPubRelBuilder mqttPubRelBuilder = new MqttPubRelBuilder(mqttPubRec);
        MqttClientInterceptors interceptors = this.clientConfig.getAdvancedConfig().getInterceptors();
        if (interceptors != null && (outgoingQos2Interceptor = interceptors.getOutgoingQos2Interceptor()) != null) {
            outgoingQos2Interceptor.onPubRec(this.clientConfig, mqttPublish, mqttPubRec, mqttPubRelBuilder);
        }
        return mqttPubRelBuilder.build();
    }

    private void clearQueued(@NotNull Throwable th) {
        int i10;
        do {
            i10 = 0;
            while (true) {
                MqttPublishWithFlow mqttPublishWithFlow = (MqttPublishWithFlow) this.queue.poll();
                if (mqttPublishWithFlow == null) {
                    break;
                }
                mqttPublishWithFlow.getAckFlow().onNext(new MqttPublishResult(mqttPublishWithFlow.getPublish(), th));
                i10++;
            }
        } while (this.queuedCounter.addAndGet(-i10) != 0);
    }

    private void completePending(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttPubOrRelWithFlow mqttPubOrRelWithFlow) {
        this.pending.remove(mqttPubOrRelWithFlow);
        int i10 = mqttPubOrRelWithFlow.packetIdentifier;
        this.packetIdentifiers.returnId(i10);
        int i11 = this.sendMaximum;
        if (i10 > i11) {
            this.packetIdentifiers.resize(i11);
        }
        if (this.resendPending != null) {
            channelHandlerContext.channel().eventLoop().execute(this);
        }
    }

    private static void error(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull String str) {
        MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, str);
    }

    private boolean isRepublishIfSessionExpired() {
        return this.clientConfig.isRepublishIfSessionExpired() && this.clientConfig.getState() != MqttClientState.DISCONNECTED;
    }

    private void onPubAck(@NotNull MqttPublish mqttPublish, @NotNull MqttPubAck mqttPubAck) {
        Mqtt5OutgoingQos1Interceptor outgoingQos1Interceptor;
        MqttClientInterceptors interceptors = this.clientConfig.getAdvancedConfig().getInterceptors();
        if (interceptors == null || (outgoingQos1Interceptor = interceptors.getOutgoingQos1Interceptor()) == null) {
            return;
        }
        outgoingQos1Interceptor.onPubAck(this.clientConfig, mqttPublish, mqttPubAck);
    }

    private void onPubComp(@NotNull MqttPubRel mqttPubRel, @NotNull MqttPubComp mqttPubComp) {
        Mqtt5OutgoingQos2Interceptor outgoingQos2Interceptor;
        MqttClientInterceptors interceptors = this.clientConfig.getAdvancedConfig().getInterceptors();
        if (interceptors == null || (outgoingQos2Interceptor = interceptors.getOutgoingQos2Interceptor()) == null) {
            return;
        }
        outgoingQos2Interceptor.onPubComp(this.clientConfig, mqttPubRel, mqttPubComp);
    }

    private void onPubRecError(@NotNull MqttPublish mqttPublish, @NotNull MqttPubRec mqttPubRec) {
        Mqtt5OutgoingQos2Interceptor outgoingQos2Interceptor;
        MqttClientInterceptors interceptors = this.clientConfig.getAdvancedConfig().getInterceptors();
        if (interceptors == null || (outgoingQos2Interceptor = interceptors.getOutgoingQos2Interceptor()) == null) {
            return;
        }
        outgoingQos2Interceptor.onPubRecError(this.clientConfig, mqttPublish, mqttPubRec);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readPubAck(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttPubAck mqttPubAck) {
        MqttPubOrRelWithFlow mqttPubOrRelWithFlowRemove = this.pendingIndex.remove(mqttPubAck.getPacketIdentifier());
        if (mqttPubOrRelWithFlowRemove == null) {
            error(channelHandlerContext, "PUBACK contained unknown packet identifier");
            return;
        }
        if (!(mqttPubOrRelWithFlowRemove instanceof MqttPublishWithFlow)) {
            this.pendingIndex.put(mqttPubOrRelWithFlowRemove);
            error(channelHandlerContext, "PUBACK must not be received for a PUBREL");
            return;
        }
        MqttPublishWithFlow mqttPublishWithFlow = (MqttPublishWithFlow) mqttPubOrRelWithFlowRemove;
        MqttPublish publish = mqttPublishWithFlow.getPublish();
        if (publish.getQos() != MqttQos.AT_LEAST_ONCE) {
            this.pendingIndex.put(mqttPubOrRelWithFlowRemove);
            error(channelHandlerContext, "PUBACK must not be received for a QoS 2 PUBLISH");
        } else {
            completePending(channelHandlerContext, mqttPublishWithFlow);
            onPubAck(publish, mqttPubAck);
            mqttPublishWithFlow.getAckFlow().onNext(new MqttPublishResult.MqttQos1Result(publish, ((Mqtt5PubAckReasonCode) mqttPubAck.getReasonCode()).isError() ? new Mqtt5PubAckException(mqttPubAck, "PUBACK contained an Error Code") : null, mqttPubAck));
        }
    }

    private void readPubComp(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttPubComp mqttPubComp) {
        MqttPubOrRelWithFlow mqttPubOrRelWithFlowRemove = this.pendingIndex.remove(mqttPubComp.getPacketIdentifier());
        if (mqttPubOrRelWithFlowRemove == null) {
            error(channelHandlerContext, "PUBCOMP contained unknown packet identifier");
            return;
        }
        if (!(mqttPubOrRelWithFlowRemove instanceof MqttPubRelWithFlow)) {
            this.pendingIndex.put(mqttPubOrRelWithFlowRemove);
            if (((MqttPublishWithFlow) mqttPubOrRelWithFlowRemove).getPublish().getQos() == MqttQos.AT_LEAST_ONCE) {
                error(channelHandlerContext, "PUBCOMP must not be received for a QoS 1 PUBLISH");
                return;
            } else {
                error(channelHandlerContext, "PUBCOMP must not be received when the PUBREL has not been sent yet");
                return;
            }
        }
        MqttPubRelWithFlow mqttPubRelWithFlow = (MqttPubRelWithFlow) mqttPubOrRelWithFlowRemove;
        MqttPubRel pubRel = mqttPubRelWithFlow.getPubRel();
        MqttAckFlow ackFlow = mqttPubRelWithFlow.getAckFlow();
        completePending(channelHandlerContext, mqttPubRelWithFlow);
        onPubComp(pubRel, mqttPubComp);
        if (((MqttPubRelWithFlow.MqttQos2IntermediateWithFlow) mqttPubRelWithFlow).getAsBoolean()) {
            ackFlow.acknowledged(1L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readPubRec(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttPubRec mqttPubRec) {
        int packetIdentifier = mqttPubRec.getPacketIdentifier();
        MqttPubOrRelWithFlow mqttPubOrRelWithFlow = this.pendingIndex.get(packetIdentifier);
        if (mqttPubOrRelWithFlow == null) {
            error(channelHandlerContext, "PUBREC contained unknown packet identifier");
            return;
        }
        if (!(mqttPubOrRelWithFlow instanceof MqttPublishWithFlow)) {
            error(channelHandlerContext, "PUBREC must not be received when the PUBREL has already been sent");
            return;
        }
        MqttPublishWithFlow mqttPublishWithFlow = (MqttPublishWithFlow) mqttPubOrRelWithFlow;
        MqttPublish publish = mqttPublishWithFlow.getPublish();
        if (publish.getQos() != MqttQos.EXACTLY_ONCE) {
            error(channelHandlerContext, "PUBREC must not be received for a QoS 1 PUBLISH");
            return;
        }
        MqttAckFlow ackFlow = mqttPublishWithFlow.getAckFlow();
        if (((Mqtt5PubRecReasonCode) mqttPubRec.getReasonCode()).isError()) {
            this.pendingIndex.remove(packetIdentifier);
            completePending(channelHandlerContext, mqttPublishWithFlow);
            onPubRecError(publish, mqttPubRec);
            ackFlow.onNext(new MqttPublishResult.MqttQos2Result(publish, new Mqtt5PubRecException(mqttPubRec, "PUBREC contained an Error Code"), mqttPubRec));
            return;
        }
        MqttPubRel mqttPubRelBuildPubRel = buildPubRel(publish, mqttPubRec);
        MqttPubRelWithFlow.MqttQos2IntermediateWithFlow mqttQos2IntermediateWithFlow = new MqttPubRelWithFlow.MqttQos2IntermediateWithFlow(mqttPubRelBuildPubRel, ackFlow);
        replacePending(mqttPublishWithFlow, mqttQos2IntermediateWithFlow);
        ackFlow.onNext(new MqttPublishResult.MqttQos2IntermediateResult(publish, mqttPubRec, mqttQos2IntermediateWithFlow));
        writePubRel(channelHandlerContext, mqttPubRelBuildPubRel);
        channelHandlerContext.flush();
    }

    private void replacePending(@NotNull MqttPublishWithFlow mqttPublishWithFlow, @NotNull MqttPubRelWithFlow mqttPubRelWithFlow) {
        mqttPubRelWithFlow.packetIdentifier = mqttPublishWithFlow.packetIdentifier;
        this.pendingIndex.put(mqttPubRelWithFlow);
        this.pending.replace(mqttPublishWithFlow, mqttPubRelWithFlow);
    }

    private void resend(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttPubOrRelWithFlow mqttPubOrRelWithFlow) {
        this.pendingIndex.put(mqttPubOrRelWithFlow);
        if (!(mqttPubOrRelWithFlow instanceof MqttPublishWithFlow)) {
            writePubRel(channelHandlerContext, ((MqttPubRelWithFlow) mqttPubOrRelWithFlow).getPubRel());
        } else {
            MqttPublishWithFlow mqttPublishWithFlow = (MqttPublishWithFlow) mqttPubOrRelWithFlow;
            writeQos1Or2Publish(channelHandlerContext, mqttPublishWithFlow.getPublish().createStateful(mqttPublishWithFlow.packetIdentifier, true, this.topicAliasMapping), mqttPublishWithFlow);
        }
    }

    private void writePubRel(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttPubRel mqttPubRel) {
        channelHandlerContext.write(mqttPubRel, channelHandlerContext.voidPromise());
    }

    private void writePublish(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttPublishWithFlow mqttPublishWithFlow) {
        if (mqttPublishWithFlow.getPublish().getQos() == MqttQos.AT_MOST_ONCE) {
            writeQos0Publish(channelHandlerContext, mqttPublishWithFlow);
        } else {
            writeQos1Or2Publish(channelHandlerContext, mqttPublishWithFlow);
        }
    }

    private void writeQos0Publish(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttPublishWithFlow mqttPublishWithFlow) {
        channelHandlerContext.write(mqttPublishWithFlow.getPublish().createStateful(-1, false, this.topicAliasMapping), new DefaultContextPromise(channelHandlerContext.channel(), mqttPublishWithFlow)).addListener((GenericFutureListener<? extends Future<? super Void>>) this);
    }

    private void writeQos1Or2Publish(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttPublishWithFlow mqttPublishWithFlow) {
        int id2 = this.packetIdentifiers.getId();
        if (id2 < 0) {
            LOGGER.error("No Packet Identifier available for QoS 1 or 2 PUBLISH. This must not happen and is a bug.");
            return;
        }
        mqttPublishWithFlow.packetIdentifier = id2;
        this.pendingIndex.put(mqttPublishWithFlow);
        this.pending.add(mqttPublishWithFlow);
        writeQos1Or2Publish(channelHandlerContext, mqttPublishWithFlow.getPublish().createStateful(id2, false, this.topicAliasMapping), mqttPublishWithFlow);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelRead(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj) {
        if (obj instanceof MqttPubAck) {
            readPubAck(channelHandlerContext, (MqttPubAck) obj);
            return;
        }
        if (obj instanceof MqttPubRec) {
            readPubRec(channelHandlerContext, (MqttPubRec) obj);
        } else if (obj instanceof MqttPubComp) {
            readPubComp(channelHandlerContext, (MqttPubComp) obj);
        } else {
            channelHandlerContext.fireChannelRead(obj);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelWritabilityChanged(@NotNull ChannelHandlerContext channelHandlerContext) {
        Channel channel = channelHandlerContext.channel();
        if (channel.isWritable()) {
            channel.eventLoop().execute(this);
        }
        channelHandlerContext.fireChannelWritabilityChanged();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Throwable th) {
        MqttPublishWithFlow mqttPublishWithFlow;
        if ((th instanceof IOException) || (mqttPublishWithFlow = this.currentPending) == null) {
            channelHandlerContext.fireExceptionCaught(th);
            return;
        }
        this.pendingIndex.remove(mqttPublishWithFlow.packetIdentifier);
        this.currentPending.getAckFlow().onNext(new MqttPublishResult(this.currentPending.getPublish(), th));
        completePending(channelHandlerContext, this.currentPending);
        this.currentPending = null;
    }

    @NotNull
    MqttPublishFlowables getPublishFlowables() {
        return this.publishFlowables;
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        LOGGER.error("MqttPublishFlowables is global and must never complete. This must not happen and is a bug.");
    }

    @Override // org.reactivestreams.v
    public void onError(@NotNull Throwable th) {
        LOGGER.error("MqttPublishFlowables is global and must never error. This must not happen and is a bug.", th);
    }

    @Override // com.hivemq.client.internal.mqtt.handler.MqttSessionAwareHandler
    public void onSessionEnd(@NotNull Throwable th) {
        super.onSessionEnd(th);
        this.pendingIndex.clear();
        this.resendPending = null;
        if (isRepublishIfSessionExpired()) {
            return;
        }
        NodeList.Node first = this.pending.getFirst();
        while (true) {
            MqttPubOrRelWithFlow mqttPubOrRelWithFlow = (MqttPubOrRelWithFlow) first;
            if (mqttPubOrRelWithFlow == null) {
                this.pending.clear();
                clearQueued(th);
                return;
            }
            this.packetIdentifiers.returnId(mqttPubOrRelWithFlow.packetIdentifier);
            if (mqttPubOrRelWithFlow instanceof MqttPublishWithFlow) {
                mqttPubOrRelWithFlow.getAckFlow().onNext(new MqttPublishResult(((MqttPublishWithFlow) mqttPubOrRelWithFlow).getPublish(), th));
            } else {
                MqttPubRelWithFlow.MqttQos2IntermediateWithFlow mqttQos2IntermediateWithFlow = (MqttPubRelWithFlow.MqttQos2IntermediateWithFlow) mqttPubOrRelWithFlow;
                if (mqttQos2IntermediateWithFlow.getAsBoolean()) {
                    mqttQos2IntermediateWithFlow.getAckFlow().acknowledged(1L);
                }
            }
            first = mqttPubOrRelWithFlow.getNext();
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.MqttSessionAwareHandler
    public void onSessionStartOrResume(@NotNull MqttClientConnectionConfig mqttClientConnectionConfig, @NotNull EventLoop eventLoop) {
        int i10 = this.sendMaximum;
        int iMin = Math.min(mqttClientConnectionConfig.getSendMaximum(), 65525);
        this.sendMaximum = iMin;
        this.packetIdentifiers.resize(iMin);
        if (i10 == 0) {
            this.publishFlowables.flatMap((o) new a(), true, 64, Math.min(iMin, l.bufferSize())).subscribe((q<? super R>) this);
            this.subscription.request(iMin);
        } else {
            int i11 = (iMin - i10) - this.shrinkRequests;
            if (i11 > 0) {
                this.shrinkRequests = 0;
                this.subscription.request(i11);
            } else {
                this.shrinkRequests = -i11;
            }
        }
        this.topicAliasMapping = mqttClientConnectionConfig.getSendTopicAliasMapping();
        this.pendingIndex.clear();
        MqttPubOrRelWithFlow mqttPubOrRelWithFlow = (MqttPubOrRelWithFlow) this.pending.getFirst();
        this.resendPending = mqttPubOrRelWithFlow;
        if (mqttPubOrRelWithFlow != null || this.queuedCounter.get() > 0) {
            eventLoop.execute(this);
        }
        super.onSessionStartOrResume(mqttClientConnectionConfig, eventLoop);
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(@NotNull w wVar) {
        this.subscription = wVar;
    }

    @CallByThread("Netty EventLoop")
    void request(long j10) {
        int i10 = this.shrinkRequests;
        if (i10 == 0) {
            this.subscription.request(j10);
            return;
        }
        long j11 = i10;
        if (j10 <= j11) {
            this.shrinkRequests = (int) (((long) i10) - j10);
        } else {
            this.shrinkRequests = 0;
            this.subscription.request(j10 - j11);
        }
    }

    @Override // java.lang.Runnable
    @CallByThread("Netty EventLoop")
    public void run() {
        if (!this.hasSession) {
            if (isRepublishIfSessionExpired()) {
                return;
            }
            clearQueued(MqttClientStateExceptions.notConnected());
            return;
        }
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext == null) {
            return;
        }
        Channel channel = channelHandlerContext.channel();
        int size = this.sendMaximum - this.pendingIndex.size();
        MqttPubOrRelWithFlow next = this.resendPending;
        int i10 = 0;
        int i11 = 0;
        while (next != null && i11 < size && channel.isWritable()) {
            resend(channelHandlerContext, next);
            i11++;
            next = next.getNext();
            this.resendPending = next;
        }
        while (i11 < size && channel.isWritable()) {
            MqttPublishWithFlow mqttPublishWithFlow = (MqttPublishWithFlow) this.queue.poll();
            if (mqttPublishWithFlow == null) {
                break;
            }
            writePublish(channelHandlerContext, mqttPublishWithFlow);
            i11++;
            i10++;
        }
        if (i11 > 0) {
            boolean zIsWritable = channel.isWritable();
            channelHandlerContext.flush();
            if (i10 <= 0 || this.queuedCounter.addAndGet(-i10) <= 0 || !zIsWritable) {
                return;
            }
            channel.eventLoop().execute(this);
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(@NotNull MqttPublishWithFlow mqttPublishWithFlow) {
        this.queue.offer(mqttPublishWithFlow);
        if (this.queuedCounter.getAndIncrement() == 0) {
            mqttPublishWithFlow.getAckFlow().getEventLoop().execute(this);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(@NotNull ContextFuture<? extends MqttPublishWithFlow> contextFuture) {
        MqttPublishWithFlow context = contextFuture.getContext();
        MqttPublish publish = context.getPublish();
        MqttAckFlow ackFlow = context.getAckFlow();
        Throwable thCause = contextFuture.cause();
        if (!(thCause instanceof IOException)) {
            ackFlow.onNext(new MqttPublishResult(publish, thCause));
        } else {
            ackFlow.onNext(new MqttPublishResult(publish, new ConnectionClosedException(thCause)));
            contextFuture.channel().pipeline().fireExceptionCaught(thCause);
        }
    }

    private void writeQos1Or2Publish(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttStatefulPublish mqttStatefulPublish, @NotNull MqttPublishWithFlow mqttPublishWithFlow) {
        this.currentPending = mqttPublishWithFlow;
        channelHandlerContext.write(mqttStatefulPublish, channelHandlerContext.voidPromise());
        this.currentPending = null;
    }
}
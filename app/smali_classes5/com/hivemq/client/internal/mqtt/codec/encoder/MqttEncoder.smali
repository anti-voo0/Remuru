.class public Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;
.source "MqttEncoder.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/mqtt/ioc/ConnectionScope;
.end annotation


# static fields
.field public static final NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final context:Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final encoders:Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private inRead:Z

.field private pendingFlush:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "encoder"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->NAME:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->inRead:Z

    .line 7
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->pendingFlush:Z

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->encoders:Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;

    .line 11
    new-instance p1, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;

    .line 13
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 15
    invoke-direct {p1, v0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)V

    .line 18
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->context:Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;

    .line 20
    return-void
.end method


# virtual methods
.method public channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->inRead:Z

    .line 4
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 7
    return-void
.end method

.method public channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->inRead:Z

    .line 7
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->pendingFlush:Z

    .line 9
    if-eqz v1, :cond_0

    .line 11
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->pendingFlush:Z

    .line 13
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    :cond_0
    return-void
.end method

.method public flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->inRead:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->pendingFlush:Z

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 12
    return-void
.end method

.method public isSharable()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public onConnected(Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->context:Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;

    .line 3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConnectionConfig;->getSendMaximumPacketSize()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->setMaximumPacketSize(I)V

    .line 10
    return-void
.end method

.method public write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/mqtt/message/MqttMessage;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    check-cast p2, Lcom/hivemq/client/internal/mqtt/message/MqttMessage;

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->encoders:Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;

    .line 9
    invoke-interface {p2}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5Message;->getType()Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;->getCode()I

    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;->get(I)Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoder;

    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;->context:Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;

    .line 25
    invoke-virtual {v0, p2, v1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoder;->castAndEncode(Lcom/hivemq/client/internal/mqtt/message/MqttMessage;Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 28
    move-result-object p2

    .line 29
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 32
    return-void

    .line 33
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 35
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 38
    throw p1

    .line 39
    :cond_1
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 42
    return-void
.end method

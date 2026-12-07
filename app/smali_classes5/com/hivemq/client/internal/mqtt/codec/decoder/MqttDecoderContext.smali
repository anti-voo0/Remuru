.class public Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;
.super Ljava/lang/Object;
.source "MqttDecoderContext.java"


# instance fields
.field private final directBufferAuth:Z

.field private final directBufferCorrelationData:Z

.field private final directBufferPayload:Z

.field private final maximumPacketSize:I

.field private final problemInformationRequested:Z

.field private final responseInformationRequested:Z

.field private final topicAliasMapping:[Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final validatePayloadFormat:Z


# direct methods
.method constructor <init>(IIZZZZZZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->maximumPacketSize:I

    .line 6
    if-nez p2, :cond_0

    .line 8
    const/4 p1, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-array p1, p2, [Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 12
    :goto_0
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->topicAliasMapping:[Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 14
    iput-boolean p3, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->problemInformationRequested:Z

    .line 16
    iput-boolean p4, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->responseInformationRequested:Z

    .line 18
    iput-boolean p5, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->validatePayloadFormat:Z

    .line 20
    iput-boolean p6, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->directBufferPayload:Z

    .line 22
    iput-boolean p7, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->directBufferAuth:Z

    .line 24
    iput-boolean p8, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->directBufferCorrelationData:Z

    .line 26
    return-void
.end method


# virtual methods
.method public getMaximumPacketSize()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->maximumPacketSize:I

    .line 3
    return v0
.end method

.method public getTopicAliasMapping()[Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->topicAliasMapping:[Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 3
    return-object v0
.end method

.method public isProblemInformationRequested()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->problemInformationRequested:Z

    .line 3
    return v0
.end method

.method public isResponseInformationRequested()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->responseInformationRequested:Z

    .line 3
    return v0
.end method

.method public useDirectBufferAuth()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->directBufferAuth:Z

    .line 3
    return v0
.end method

.method public useDirectBufferCorrelationData()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->directBufferCorrelationData:Z

    .line 3
    return v0
.end method

.method public useDirectBufferPayload()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->directBufferPayload:Z

    .line 3
    return v0
.end method

.method public validatePayloadFormat()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoderContext;->validatePayloadFormat:Z

    .line 3
    return v0
.end method

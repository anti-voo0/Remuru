.class abstract Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;
.super Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;
.source "MqttPublishBuilder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x40a
    name = "WillBase"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase<",
        "TB;>;>",
        "Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder<",
        "TB;>;"
    }
.end annotation


# instance fields
.field private delayInterval:J


# direct methods
.method constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;-><init>()V

    const-wide/16 v0, 0x0

    .line 2
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;->delayInterval:J

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;-><init>(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;)V

    const-wide/16 v0, 0x0

    .line 4
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;->delayInterval:J

    .line 5
    instance-of v0, p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;->getDelayInterval()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;->delayInterval:J

    return-void

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->payload:Ljava/nio/ByteBuffer;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;->payload(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;-><init>(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;)V

    const-wide/16 v0, 0x0

    .line 9
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;->delayInterval:J

    .line 10
    instance-of v0, p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;

    if-eqz v0, :cond_0

    .line 11
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;

    iget-wide v0, p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;->delayInterval:J

    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;->delayInterval:J

    return-void

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->payload:Ljava/nio/ByteBuffer;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;->payload(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;

    return-void
.end method


# virtual methods
.method public build()Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;
    .locals 17
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->topic:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 5
    const-string v2, "Topic"

    .line 7
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    new-instance v3, Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    .line 12
    iget-object v4, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->topic:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 14
    iget-object v5, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->payload:Ljava/nio/ByteBuffer;

    .line 16
    iget-object v6, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->qos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 18
    iget-boolean v7, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->retain:Z

    .line 20
    iget-wide v8, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->messageExpiryInterval:J

    .line 22
    iget-object v10, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->payloadFormatIndicator:Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;

    .line 24
    iget-object v11, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->contentType:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 26
    iget-object v12, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->responseTopic:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    .line 28
    iget-object v13, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->correlationData:Ljava/nio/ByteBuffer;

    .line 30
    iget-object v14, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->userProperties:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 32
    iget-wide v1, v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;->delayInterval:J

    .line 34
    move-wide v15, v1

    .line 35
    invoke-direct/range {v3 .. v16}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;-><init>(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;Ljava/nio/ByteBuffer;Lcom/hivemq/client/mqtt/datatypes/MqttQos;ZJLcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PayloadFormatIndicator;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;Ljava/nio/ByteBuffer;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;J)V

    .line 38
    return-object v3
.end method

.method public delayInterval(J)Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Will delay interval"

    .line 3
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/util/Checks;->unsignedInt(JLjava/lang/String;)J

    .line 6
    move-result-wide p1

    .line 7
    iput-wide p1, p0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;->delayInterval:J

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;

    .line 15
    return-object p1
.end method

.method public payload(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;
    .locals 1
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/ByteBuffer;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 3
    const-string v0, "Payload"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->binaryDataOrNull(Ljava/nio/ByteBuffer;Ljava/lang/String;)Ljava/nio/ByteBuffer;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->payload:Ljava/nio/ByteBuffer;

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;

    return-object p1
.end method

.method public payload([B)Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Payload"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->binaryDataOrNull([BLjava/lang/String;)Ljava/nio/ByteBuffer;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->payload:Ljava/nio/ByteBuffer;

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillBase;

    return-object p1
.end method

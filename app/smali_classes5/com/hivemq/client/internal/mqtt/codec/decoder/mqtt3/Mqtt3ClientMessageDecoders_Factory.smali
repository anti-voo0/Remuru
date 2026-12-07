.class public final Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;
.super Ljava/lang/Object;
.source "Mqtt3ClientMessageDecoders_Factory.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/dagger/internal/Factory;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/dagger/internal/Factory<",
        "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;",
        ">;"
    }
.end annotation


# instance fields
.field private final connAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ConnAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private final pingRespDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttPingRespDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private final pubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private final pubCompDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubCompDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private final pubRecDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRecDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private final pubRelDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRelDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private final publishDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PublishDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private final subAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3SubAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private final unsubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3UnsubAckDecoder;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ConnAckDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PublishDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubAckDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRecDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRelDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubCompDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3SubAckDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3UnsubAckDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttPingRespDecoder;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->connAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->publishDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->pubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 10
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->pubRecDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 12
    iput-object p5, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->pubRelDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 14
    iput-object p6, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->pubCompDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 16
    iput-object p7, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->subAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 18
    iput-object p8, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->unsubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 20
    iput-object p9, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->pingRespDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 22
    return-void
.end method

.method public static create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ConnAckDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PublishDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubAckDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRecDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRelDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubCompDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3SubAckDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3UnsubAckDecoder;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttPingRespDecoder;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;

    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    move-object/from16 v7, p6

    .line 11
    move-object/from16 v8, p7

    .line 13
    move-object/from16 v9, p8

    .line 15
    invoke-direct/range {v0 .. v9}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;-><init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V

    .line 18
    return-object v0
.end method

.method public static newInstance(Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ConnAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PublishDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRecDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRelDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubCompDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3SubAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3UnsubAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttPingRespDecoder;)Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;
    .locals 10

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;

    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    move-object/from16 v7, p6

    .line 11
    move-object/from16 v8, p7

    .line 13
    move-object/from16 v9, p8

    .line 15
    invoke-direct/range {v0 .. v9}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;-><init>(Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ConnAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PublishDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRecDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRelDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubCompDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3SubAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3UnsubAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttPingRespDecoder;)V

    .line 18
    return-object v0
.end method


# virtual methods
.method public get()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;
    .locals 10

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->connAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ConnAckDecoder;

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->publishDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PublishDecoder;

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->pubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubAckDecoder;

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->pubRecDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRecDecoder;

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->pubRelDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRelDecoder;

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->pubCompDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubCompDecoder;

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->subAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3SubAckDecoder;

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->unsubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3UnsubAckDecoder;

    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->pingRespDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttPingRespDecoder;

    invoke-static/range {v1 .. v9}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->newInstance(Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ConnAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PublishDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRecDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRelDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubCompDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3SubAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3UnsubAckDecoder;Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttPingRespDecoder;)Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->get()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;

    move-result-object v0

    return-object v0
.end method

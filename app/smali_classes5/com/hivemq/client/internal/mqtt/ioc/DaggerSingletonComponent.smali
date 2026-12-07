.class public final Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;
.super Ljava/lang/Object;
.source "DaggerSingletonComponent.java"

# interfaces
.implements Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;,
        Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentBuilder;,
        Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$Builder;
    }
.end annotation


# instance fields
.field private mqtt3ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3ClientMessageEncodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3ClientMessageEncoders;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3ConnAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ConnAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3ConnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3ConnectEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3DisconnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3DisconnectEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3PubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3PubAckEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubAckEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3PubCompDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubCompDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3PubCompEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubCompEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3PubRecDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRecDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3PubRecEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubRecEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3PubRelDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRelDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3PubRelEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubRelEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3PublishDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PublishDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3PublishEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PublishEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3SubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3SubAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3SubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3SubscribeEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3UnsubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3UnsubAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt3UnsubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3UnsubscribeEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5AuthDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5AuthDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5AuthEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5AuthEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ClientMessageDecoders;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5ClientMessageEncodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ClientMessageEncoders;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5ConnAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ConnAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5ConnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5DisconnectDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5DisconnectDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5DisconnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5DisconnectEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5PubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5PubAckEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubAckEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5PubCompDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubCompDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5PubCompEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubCompEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5PubRecDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubRecDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5PubRecEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubRecEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5PubRelDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubRelDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5PubRelEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubRelEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5PublishDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PublishDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5PublishEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5SubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5SubAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5SubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5SubscribeEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5UnsubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5UnsubAckDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqtt5UnsubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5UnsubscribeEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqttDisconnectOnAuthHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/auth/MqttDisconnectOnAuthHandler;",
            ">;"
        }
    .end annotation
.end field

.field private mqttPingReqEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttPingReqEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqttPingRespDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttPingRespDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqttWebSocketCodecProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->initialize()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;-><init>()V

    return-void
.end method

.method static synthetic access$1000(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 3
    return-object p0
.end method

.method static synthetic access$1200(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqttDisconnectOnAuthHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 3
    return-object p0
.end method

.method static synthetic access$1300(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqttWebSocketCodecProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 3
    return-object p0
.end method

.method static synthetic access$700(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5ClientMessageEncodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 3
    return-object p0
.end method

.method static synthetic access$800(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3ClientMessageEncodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 3
    return-object p0
.end method

.method static synthetic access$900(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 3
    return-object p0
.end method

.method public static builder()Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$Builder;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$Builder;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$Builder;-><init>(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$1;)V

    .line 7
    return-object v0
.end method

.method public static create()Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$Builder;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$Builder;-><init>(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$1;)V

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$Builder;->build()Lcom/hivemq/client/internal/mqtt/ioc/SingletonComponent;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method private initialize()V
    .locals 12

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PublishEncoder_Factory;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PublishEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 11
    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ConnectEncoder_Factory;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5ConnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 21
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubAckEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubAckEncoder_Factory;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubAckEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 31
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubRecEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubRecEncoder_Factory;

    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubRecEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 41
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubRelEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubRelEncoder_Factory;

    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubRelEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 51
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubCompEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5PubCompEncoder_Factory;

    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubCompEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 61
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5SubscribeEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5SubscribeEncoder_Factory;

    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 68
    move-result-object v0

    .line 69
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5SubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 71
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5UnsubscribeEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5UnsubscribeEncoder_Factory;

    .line 74
    move-result-object v0

    .line 75
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5UnsubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 81
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttPingReqEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttPingReqEncoder_Factory;

    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 88
    move-result-object v0

    .line 89
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqttPingReqEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 91
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5DisconnectEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5DisconnectEncoder_Factory;

    .line 94
    move-result-object v0

    .line 95
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 98
    move-result-object v0

    .line 99
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5DisconnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 101
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5AuthEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5AuthEncoder_Factory;

    .line 104
    move-result-object v0

    .line 105
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 108
    move-result-object v11

    .line 109
    iput-object v11, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5AuthEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 111
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5ConnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 113
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PublishEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 115
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubAckEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 117
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubRecEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 119
    iget-object v5, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubRelEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 121
    iget-object v6, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubCompEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 123
    iget-object v7, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5SubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 125
    iget-object v8, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5UnsubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 127
    iget-object v9, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqttPingReqEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 129
    iget-object v10, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5DisconnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 131
    invoke-static/range {v1 .. v11}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ClientMessageEncoders_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt5/Mqtt5ClientMessageEncoders_Factory;

    .line 134
    move-result-object v0

    .line 135
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 138
    move-result-object v0

    .line 139
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5ClientMessageEncodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 141
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3ConnectEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3ConnectEncoder_Factory;

    .line 144
    move-result-object v0

    .line 145
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 148
    move-result-object v0

    .line 149
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3ConnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 151
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PublishEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PublishEncoder_Factory;

    .line 154
    move-result-object v0

    .line 155
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 158
    move-result-object v0

    .line 159
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PublishEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 161
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubAckEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubAckEncoder_Factory;

    .line 164
    move-result-object v0

    .line 165
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 168
    move-result-object v0

    .line 169
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubAckEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 171
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubRecEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubRecEncoder_Factory;

    .line 174
    move-result-object v0

    .line 175
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 178
    move-result-object v0

    .line 179
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubRecEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 181
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubRelEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubRelEncoder_Factory;

    .line 184
    move-result-object v0

    .line 185
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 188
    move-result-object v0

    .line 189
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubRelEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 191
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubCompEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3PubCompEncoder_Factory;

    .line 194
    move-result-object v0

    .line 195
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 198
    move-result-object v0

    .line 199
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubCompEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 201
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3SubscribeEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3SubscribeEncoder_Factory;

    .line 204
    move-result-object v0

    .line 205
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 208
    move-result-object v0

    .line 209
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3SubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 211
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3UnsubscribeEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3UnsubscribeEncoder_Factory;

    .line 214
    move-result-object v0

    .line 215
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 218
    move-result-object v0

    .line 219
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3UnsubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 221
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3DisconnectEncoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3DisconnectEncoder_Factory;

    .line 224
    move-result-object v0

    .line 225
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 228
    move-result-object v10

    .line 229
    iput-object v10, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3DisconnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 231
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3ConnectEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 233
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PublishEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 235
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubAckEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 237
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubRecEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 239
    iget-object v5, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubRelEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 241
    iget-object v6, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubCompEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 243
    iget-object v7, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3SubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 245
    iget-object v8, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3UnsubscribeEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 247
    iget-object v9, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqttPingReqEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 249
    invoke-static/range {v1 .. v10}, Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3ClientMessageEncoders_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/encoder/mqtt3/Mqtt3ClientMessageEncoders_Factory;

    .line 252
    move-result-object v0

    .line 253
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 256
    move-result-object v0

    .line 257
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3ClientMessageEncodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 259
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ConnAckDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ConnAckDecoder_Factory;

    .line 262
    move-result-object v0

    .line 263
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 266
    move-result-object v0

    .line 267
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5ConnAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 269
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PublishDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PublishDecoder_Factory;

    .line 272
    move-result-object v0

    .line 273
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 276
    move-result-object v0

    .line 277
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PublishDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 279
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubAckDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubAckDecoder_Factory;

    .line 282
    move-result-object v0

    .line 283
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 286
    move-result-object v0

    .line 287
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 289
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubRecDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubRecDecoder_Factory;

    .line 292
    move-result-object v0

    .line 293
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 296
    move-result-object v0

    .line 297
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubRecDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 299
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubRelDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubRelDecoder_Factory;

    .line 302
    move-result-object v0

    .line 303
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 306
    move-result-object v0

    .line 307
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubRelDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 309
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubCompDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5PubCompDecoder_Factory;

    .line 312
    move-result-object v0

    .line 313
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 316
    move-result-object v0

    .line 317
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubCompDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 319
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5SubAckDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5SubAckDecoder_Factory;

    .line 322
    move-result-object v0

    .line 323
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 326
    move-result-object v0

    .line 327
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5SubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 329
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5UnsubAckDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5UnsubAckDecoder_Factory;

    .line 332
    move-result-object v0

    .line 333
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 336
    move-result-object v0

    .line 337
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5UnsubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 339
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttPingRespDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttPingRespDecoder_Factory;

    .line 342
    move-result-object v0

    .line 343
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 346
    move-result-object v0

    .line 347
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqttPingRespDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 349
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5DisconnectDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5DisconnectDecoder_Factory;

    .line 352
    move-result-object v0

    .line 353
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 356
    move-result-object v0

    .line 357
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5DisconnectDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 359
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5AuthDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5AuthDecoder_Factory;

    .line 362
    move-result-object v0

    .line 363
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 366
    move-result-object v11

    .line 367
    iput-object v11, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5AuthDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 369
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5ConnAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 371
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PublishDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 373
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 375
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubRecDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 377
    iget-object v5, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubRelDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 379
    iget-object v6, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5PubCompDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 381
    iget-object v7, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5SubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 383
    iget-object v8, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5UnsubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 385
    iget-object v9, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqttPingRespDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 387
    iget-object v10, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5DisconnectDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 389
    invoke-static/range {v1 .. v11}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ClientMessageDecoders_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ClientMessageDecoders_Factory;

    .line 392
    move-result-object v0

    .line 393
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 396
    move-result-object v0

    .line 397
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt5ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 399
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ConnAckDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ConnAckDecoder_Factory;

    .line 402
    move-result-object v0

    .line 403
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 406
    move-result-object v0

    .line 407
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3ConnAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 409
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PublishDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PublishDecoder_Factory;

    .line 412
    move-result-object v0

    .line 413
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 416
    move-result-object v0

    .line 417
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PublishDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 419
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubAckDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubAckDecoder_Factory;

    .line 422
    move-result-object v0

    .line 423
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 426
    move-result-object v0

    .line 427
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 429
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRecDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRecDecoder_Factory;

    .line 432
    move-result-object v0

    .line 433
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 436
    move-result-object v0

    .line 437
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubRecDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 439
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRelDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubRelDecoder_Factory;

    .line 442
    move-result-object v0

    .line 443
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 446
    move-result-object v0

    .line 447
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubRelDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 449
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubCompDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3PubCompDecoder_Factory;

    .line 452
    move-result-object v0

    .line 453
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 456
    move-result-object v0

    .line 457
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubCompDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 459
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3SubAckDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3SubAckDecoder_Factory;

    .line 462
    move-result-object v0

    .line 463
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 466
    move-result-object v0

    .line 467
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3SubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 469
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3UnsubAckDecoder_Factory;->create()Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3UnsubAckDecoder_Factory;

    .line 472
    move-result-object v0

    .line 473
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 476
    move-result-object v8

    .line 477
    iput-object v8, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3UnsubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 479
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3ConnAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 481
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PublishDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 483
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 485
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubRecDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 487
    iget-object v5, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubRelDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 489
    iget-object v6, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3PubCompDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 491
    iget-object v7, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3SubAckDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 493
    iget-object v9, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqttPingRespDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 495
    invoke-static/range {v1 .. v9}, Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders_Factory;

    .line 498
    move-result-object v0

    .line 499
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 502
    move-result-object v0

    .line 503
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqtt3ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 505
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttDisconnectOnAuthHandler_Factory;->create()Lcom/hivemq/client/internal/mqtt/handler/auth/MqttDisconnectOnAuthHandler_Factory;

    .line 508
    move-result-object v0

    .line 509
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 512
    move-result-object v0

    .line 513
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqttDisconnectOnAuthHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 515
    invoke-static {}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec_Factory;->create()Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec_Factory;

    .line 518
    move-result-object v0

    .line 519
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 522
    move-result-object v0

    .line 523
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->mqttWebSocketCodecProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 525
    return-void
.end method


# virtual methods
.method public clientComponentBuilder()Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent$Builder;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentBuilder;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentBuilder;-><init>(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$1;)V

    .line 7
    return-object v0
.end method

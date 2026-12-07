.class final Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;
.super Ljava/lang/Object;
.source "DaggerSingletonComponent.java"

# interfaces
.implements Lcom/hivemq/client/internal/mqtt/ioc/ConnectionComponent;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "ConnectionComponentImpl"
.end annotation


# instance fields
.field private connAckFlowProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;",
            ">;"
        }
    .end annotation
.end field

.field private connectProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;",
            ">;"
        }
    .end annotation
.end field

.field private mqttChannelInitializerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;",
            ">;"
        }
    .end annotation
.end field

.field private mqttConnectAuthHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;",
            ">;"
        }
    .end annotation
.end field

.field private mqttConnectHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler;",
            ">;"
        }
    .end annotation
.end field

.field private mqttDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqttDisconnectHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;",
            ">;"
        }
    .end annotation
.end field

.field private mqttEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;",
            ">;"
        }
    .end annotation
.end field

.field private mqttWebSocketInitializerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;",
            ">;"
        }
    .end annotation
.end field

.field private provideAuthHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;",
            ">;"
        }
    .end annotation
.end field

.field private provideMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;",
            ">;"
        }
    .end annotation
.end field

.field private provideMessageEncodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;)V
    .locals 0

    .prologue
    .line 2
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->initialize(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;-><init>(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;)V

    return-void
.end method

.method private initialize(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;)V
    .locals 8

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/InstanceFactory;->create(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/dagger/internal/Factory;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->connectProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 7
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/dagger/internal/InstanceFactory;->create(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/dagger/internal/Factory;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->connAckFlowProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 13
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 15
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->access$600(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 18
    move-result-object p1

    .line 19
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 21
    iget-object p2, p2, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->this$0:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;

    .line 23
    invoke-static {p2}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->access$700(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 26
    move-result-object p2

    .line 27
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 29
    iget-object v0, v0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->this$0:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;

    .line 31
    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->access$800(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 34
    move-result-object v0

    .line 35
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageEncodersFactory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageEncodersFactory;

    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->provideMessageEncodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 45
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;

    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 55
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 57
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->access$600(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 60
    move-result-object p1

    .line 61
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 63
    iget-object p2, p2, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->this$0:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;

    .line 65
    invoke-static {p2}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->access$900(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 68
    move-result-object p2

    .line 69
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 71
    iget-object v0, v0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->this$0:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;

    .line 73
    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->access$1000(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 76
    move-result-object v0

    .line 77
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;

    .line 80
    move-result-object p1

    .line 81
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->provideMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 87
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 89
    invoke-static {p2}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->access$600(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 92
    move-result-object p2

    .line 93
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->connectProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 95
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttDecoder_Factory;

    .line 98
    move-result-object p1

    .line 99
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 102
    move-result-object p1

    .line 103
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 105
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->connectProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 107
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->connAckFlowProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 109
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 111
    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->access$600(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 114
    move-result-object v0

    .line 115
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 117
    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->access$1100(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 120
    move-result-object v1

    .line 121
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttDecoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 123
    invoke-static {p1, p2, v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnectHandler_Factory;

    .line 126
    move-result-object p1

    .line 127
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 130
    move-result-object p1

    .line 131
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttConnectHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 133
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 135
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->access$600(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 138
    move-result-object p1

    .line 139
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 141
    invoke-static {p2}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->access$1100(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 144
    move-result-object p2

    .line 145
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler_Factory;

    .line 148
    move-result-object p1

    .line 149
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 152
    move-result-object p1

    .line 153
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttDisconnectHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 155
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 157
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->access$600(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 160
    move-result-object p1

    .line 161
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->connectProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 163
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler_Factory;

    .line 166
    move-result-object p1

    .line 167
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 170
    move-result-object p1

    .line 171
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttConnectAuthHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 173
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->connectProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 175
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 177
    iget-object v0, v0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->this$0:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;

    .line 179
    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->access$1200(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 182
    move-result-object v0

    .line 183
    invoke-static {p2, p1, v0}, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideAuthHandlerFactory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideAuthHandlerFactory;

    .line 186
    move-result-object p1

    .line 187
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 190
    move-result-object p1

    .line 191
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->provideAuthHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 193
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 195
    iget-object p1, p1, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->this$0:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;

    .line 197
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;->access$1300(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 200
    move-result-object p1

    .line 201
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;

    .line 204
    move-result-object p1

    .line 205
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 208
    move-result-object p1

    .line 209
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttWebSocketInitializerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 211
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->this$1:Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;

    .line 213
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;->access$600(Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 216
    move-result-object v0

    .line 217
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->connectProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 219
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->connAckFlowProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 221
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttEncoderProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 223
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttConnectHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 225
    iget-object v5, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttDisconnectHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 227
    iget-object v6, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->provideAuthHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 229
    iget-object v7, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttWebSocketInitializerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 231
    invoke-static/range {v0 .. v7}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer_Factory;->create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer_Factory;

    .line 234
    move-result-object p1

    .line 235
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->provider(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 238
    move-result-object p1

    .line 239
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttChannelInitializerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 241
    return-void
.end method


# virtual methods
.method public bootstrap()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/DaggerSingletonComponent$ClientComponentImpl$ConnectionComponentImpl;->mqttChannelInitializerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;

    .line 9
    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideBootstrapFactory;->provideBootstrap(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

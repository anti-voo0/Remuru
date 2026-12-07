.class public final Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;
.super Ljava/lang/Object;
.source "MqttCodecModule_ProvideMessageDecodersFactory.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/dagger/internal/Factory;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/dagger/internal/Factory<",
        "Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;",
        ">;"
    }
.end annotation


# instance fields
.field private final clientConfigProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/MqttClientConfig;",
            ">;"
        }
    .end annotation
.end field

.field private final mqtt3ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;",
            ">;"
        }
    .end annotation
.end field

.field private final mqtt5ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ClientMessageDecoders;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/MqttClientConfig;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ClientMessageDecoders;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;->clientConfigProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;->mqtt5ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;->mqtt3ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 10
    return-void
.end method

.method public static create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/MqttClientConfig;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ClientMessageDecoders;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;-><init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V

    .line 6
    return-object v0
.end method

.method public static provideMessageDecoders(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/shaded/dagger/Lazy;Lcom/hivemq/client/internal/shaded/dagger/Lazy;)Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/MqttClientConfig;",
            "Lcom/hivemq/client/internal/shaded/dagger/Lazy<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt5/Mqtt5ClientMessageDecoders;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/dagger/Lazy<",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/mqtt3/Mqtt3ClientMessageDecoders;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule;->provideMessageDecoders(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/shaded/dagger/Lazy;Lcom/hivemq/client/internal/shaded/dagger/Lazy;)Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;

    .line 4
    move-result-object p0

    .line 5
    const-string p1, "Cannot return null from a non-@Nullable @Provides method"

    .line 7
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/dagger/internal/Preconditions;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;

    .line 13
    return-object p0
.end method


# virtual methods
.method public get()Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;
    .locals 3

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;->clientConfigProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;->mqtt5ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->lazy(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/dagger/Lazy;

    move-result-object v1

    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;->mqtt3ClientMessageDecodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/dagger/internal/DoubleCheck;->lazy(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/shaded/dagger/Lazy;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;->provideMessageDecoders(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/shaded/dagger/Lazy;Lcom/hivemq/client/internal/shaded/dagger/Lazy;)Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/codec/MqttCodecModule_ProvideMessageDecodersFactory;->get()Lcom/hivemq/client/internal/mqtt/codec/decoder/MqttMessageDecoders;

    move-result-object v0

    return-object v0
.end method

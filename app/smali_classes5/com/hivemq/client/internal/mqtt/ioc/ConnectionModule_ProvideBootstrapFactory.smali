.class public final Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideBootstrapFactory;
.super Ljava/lang/Object;
.source "ConnectionModule_ProvideBootstrapFactory.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/dagger/internal/Factory;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/dagger/internal/Factory<",
        "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;",
        ">;"
    }
.end annotation


# instance fields
.field private final channelInitializerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideBootstrapFactory;->channelInitializerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 6
    return-void
.end method

.method public static create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideBootstrapFactory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideBootstrapFactory;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideBootstrapFactory;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideBootstrapFactory;-><init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V

    .line 6
    return-object v0
.end method

.method public static provideBootstrap(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule;->provideBootstrap(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "Cannot return null from a non-@Nullable @Provides method"

    .line 7
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/dagger/internal/Preconditions;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 13
    return-object p0
.end method


# virtual methods
.method public get()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideBootstrapFactory;->channelInitializerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;

    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideBootstrapFactory;->provideBootstrap(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/ioc/ConnectionModule_ProvideBootstrapFactory;->get()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    move-result-object v0

    return-object v0
.end method

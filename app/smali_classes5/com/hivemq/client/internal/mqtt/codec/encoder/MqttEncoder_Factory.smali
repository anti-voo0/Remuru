.class public final Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;
.super Ljava/lang/Object;
.source "MqttEncoder_Factory.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/dagger/internal/Factory;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/dagger/internal/Factory<",
        "Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;",
        ">;"
    }
.end annotation


# instance fields
.field private final encodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;",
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
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;->encodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 6
    return-void
.end method

.method public static create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;-><init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V

    .line 6
    return-object v0
.end method

.method public static newInstance(Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;)Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;-><init>(Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public get()Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;->encodersProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;

    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;->newInstance(Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttMessageEncoders;)Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder_Factory;->get()Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoder;

    move-result-object v0

    return-object v0
.end method

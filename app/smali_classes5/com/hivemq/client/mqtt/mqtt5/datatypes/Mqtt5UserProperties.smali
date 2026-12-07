.class public interface abstract Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;
.super Ljava/lang/Object;
.source "Mqtt5UserProperties.java"


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# direct methods
.method public static builder()Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserPropertiesBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Default;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Default;-><init>()V

    .line 6
    return-object v0
.end method

.method public static of()Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->NO_USER_PROPERTIES:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    return-object v0
.end method

.method public static of(Ljava/util/Collection;)Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;
    .locals 0
    .param p0    # Ljava/util/Collection;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperty;",
            ">;)",
            "Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;"
        }
    .end annotation

    .prologue
    .line 3
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->userProperties(Ljava/util/Collection;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    move-result-object p0

    return-object p0
.end method

.method public static varargs of([Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperty;)Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;
    .locals 0
    .param p0    # [Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperty;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->userProperties([Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperty;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public abstract asList()Ljava/util/List;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperty;",
            ">;"
        }
    .end annotation
.end method

.method public abstract extend()Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserPropertiesBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.class public abstract Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes;
.super Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;
.source "MqttSubscribeBuilder.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilder$Publishes$Start$Complete;
.implements Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilder$Publishes$Args;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "Publishes"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<P:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder<",
        "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes<",
        "TP;>;>;",
        "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilder$Publishes$Start$Complete<",
        "TP;>;",
        "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilder$Publishes$Args<",
        "TP;>;"
    }
.end annotation


# instance fields
.field protected manualAcknowledgement:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic addSubscription(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscription;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilderBase$Complete;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscription;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->addSubscription(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscription;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilderBase$Complete;

    return-object p1
.end method

.method public bridge synthetic addSubscription()Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilder$Nested;
    .locals 1

    .prologue
    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->addSubscription()Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscriptionBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic addSubscriptions(Ljava/util/Collection;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilderBase$Complete;
    .locals 0
    .param p1    # Ljava/util/Collection;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->addSubscriptions(Ljava/util/Collection;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilderBase$Complete;

    return-object p1
.end method

.method public bridge synthetic addSubscriptions(Ljava/util/stream/Stream;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilderBase$Complete;
    .locals 0
    .param p1    # Ljava/util/stream/Stream;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->addSubscriptions(Ljava/util/stream/Stream;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilderBase$Complete;

    return-object p1
.end method

.method public bridge synthetic addSubscriptions([Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscription;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilderBase$Complete;
    .locals 0
    .param p1    # [Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscription;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->addSubscriptions([Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscription;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilderBase$Complete;

    return-object p1
.end method

.method public manualAcknowledgement(Z)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes<",
            "TP;>;"
        }
    .end annotation

    .prologue
    .line 2
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes;->manualAcknowledgement:Z

    return-object p0
.end method

.method public bridge synthetic manualAcknowledgement(Z)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilder$Publishes$Args;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes;->manualAcknowledgement(Z)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic noLocal(Z)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->noLocal(Z)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;

    .line 7
    return-object p1
.end method

.method public bridge synthetic qos(Lcom/hivemq/client/mqtt/datatypes/MqttQos;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/datatypes/MqttQos;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->qos(Lcom/hivemq/client/mqtt/datatypes/MqttQos;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;

    .line 7
    return-object p1
.end method

.method public bridge synthetic retainAsPublished(Z)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->retainAsPublished(Z)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;

    .line 7
    return-object p1
.end method

.method public bridge synthetic retainHandling(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5RetainHandling;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5RetainHandling;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->retainHandling(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5RetainHandling;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;

    .line 7
    return-object p1
.end method

.method protected self()Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes<",
            "TP;>;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method protected bridge synthetic self()Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes;->self()Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder$Publishes;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic topicFilter()Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilterBuilder$Nested;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->topicFilter()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImplBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic topicFilter(Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilter;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilter;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->topicFilter(Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilter;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;

    return-object p1
.end method

.method public bridge synthetic topicFilter(Ljava/lang/String;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->topicFilter(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscriptionBuilderBase$Complete;

    return-object p1
.end method

.method public bridge synthetic userProperties()Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserPropertiesBuilder$Nested;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->userProperties()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic userProperties(Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilderBase$Complete;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;->userProperties(Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribeBuilder;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5SubscribeBuilderBase$Complete;

    return-object p1
.end method

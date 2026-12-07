.class public Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;
.super Ljava/lang/Object;
.source "MqttConnAckRestrictions.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckRestrictions;


# annotations
.annotation build Lcom/hivemq/client/annotations/Immutable;
.end annotation


# static fields
.field public static final DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final maximumPacketSize:I

.field private final maximumQos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final receiveMaximum:I

.field private final retainAvailable:Z

.field private final sharedSubscriptionAvailable:Z

.field private final subscriptionIdentifiersAvailable:Z

.field private final topicAliasMaximum:I

.field private final wildcardSubscriptionAvailable:Z


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;

    .line 3
    sget-object v4, Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAckRestrictions;->DEFAULT_MAXIMUM_QOS:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 5
    const/4 v7, 0x1

    .line 6
    const/4 v8, 0x1

    .line 7
    const v1, 0xffff

    .line 10
    const v2, 0x10000004

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v5, 0x1

    .line 15
    const/4 v6, 0x1

    .line 16
    invoke-direct/range {v0 .. v8}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;-><init>(IIILcom/hivemq/client/mqtt/datatypes/MqttQos;ZZZZ)V

    .line 19
    sput-object v0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;

    .line 21
    return-void
.end method

.method public constructor <init>(IIILcom/hivemq/client/mqtt/datatypes/MqttQos;ZZZZ)V
    .locals 0
    .param p4    # Lcom/hivemq/client/mqtt/datatypes/MqttQos;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->receiveMaximum:I

    .line 6
    iput p2, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumPacketSize:I

    .line 8
    iput p3, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->topicAliasMaximum:I

    .line 10
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumQos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 12
    iput-boolean p5, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->retainAvailable:Z

    .line 14
    iput-boolean p6, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->wildcardSubscriptionAvailable:Z

    .line 16
    iput-boolean p7, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->sharedSubscriptionAvailable:Z

    .line 18
    iput-boolean p8, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->subscriptionIdentifiersAvailable:Z

    .line 20
    return-void
.end method

.method private toAttributeString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "receiveMaximum="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->receiveMaximum:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", maximumPacketSize="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumPacketSize:I

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", topicAliasMaximum="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->topicAliasMaximum:I

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", maximumQos="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumQos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", retainAvailable="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->retainAvailable:Z

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 53
    const-string v1, ", wildcardSubscriptionAvailable="

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->wildcardSubscriptionAvailable:Z

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 63
    const-string v1, ", sharedSubscriptionAvailable="

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->sharedSubscriptionAvailable:Z

    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 73
    const-string v1, ", subscriptionIdentifiersAvailable="

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->subscriptionIdentifiersAvailable:Z

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 83
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    move-result-object v0

    .line 87
    return-object v0
.end method


# virtual methods
.method public areSubscriptionIdentifiersAvailable()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->subscriptionIdentifiersAvailable:Z

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;

    .line 13
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->receiveMaximum:I

    .line 15
    iget v3, p1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->receiveMaximum:I

    .line 17
    if-ne v1, v3, :cond_2

    .line 19
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumPacketSize:I

    .line 21
    iget v3, p1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumPacketSize:I

    .line 23
    if-ne v1, v3, :cond_2

    .line 25
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->topicAliasMaximum:I

    .line 27
    iget v3, p1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->topicAliasMaximum:I

    .line 29
    if-ne v1, v3, :cond_2

    .line 31
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumQos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 33
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumQos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 35
    if-ne v1, v3, :cond_2

    .line 37
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->retainAvailable:Z

    .line 39
    iget-boolean v3, p1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->retainAvailable:Z

    .line 41
    if-ne v1, v3, :cond_2

    .line 43
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->wildcardSubscriptionAvailable:Z

    .line 45
    iget-boolean v3, p1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->wildcardSubscriptionAvailable:Z

    .line 47
    if-ne v1, v3, :cond_2

    .line 49
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->sharedSubscriptionAvailable:Z

    .line 51
    iget-boolean v3, p1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->sharedSubscriptionAvailable:Z

    .line 53
    if-ne v1, v3, :cond_2

    .line 55
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->subscriptionIdentifiersAvailable:Z

    .line 57
    iget-boolean p1, p1, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->subscriptionIdentifiersAvailable:Z

    .line 59
    if-ne v1, p1, :cond_2

    .line 61
    return v0

    .line 62
    :cond_2
    return v2
.end method

.method public getMaximumPacketSize()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumPacketSize:I

    .line 3
    return v0
.end method

.method public getMaximumQos()Lcom/hivemq/client/mqtt/datatypes/MqttQos;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumQos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 3
    return-object v0
.end method

.method public getReceiveMaximum()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->receiveMaximum:I

    .line 3
    return v0
.end method

.method public getTopicAliasMaximum()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->topicAliasMaximum:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->receiveMaximum:I

    .line 3
    const/16 v1, 0x1f

    .line 5
    mul-int/2addr v0, v1

    .line 6
    iget v2, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumPacketSize:I

    .line 8
    add-int/2addr v0, v2

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->topicAliasMaximum:I

    .line 12
    add-int/2addr v0, v2

    .line 13
    mul-int/2addr v0, v1

    .line 14
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->maximumQos:Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 19
    move-result v2

    .line 20
    add-int/2addr v2, v0

    .line 21
    mul-int/2addr v2, v1

    .line 22
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->retainAvailable:Z

    .line 24
    invoke-static {v0, v2, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 27
    move-result v0

    .line 28
    iget-boolean v2, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->wildcardSubscriptionAvailable:Z

    .line 30
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 33
    move-result v0

    .line 34
    iget-boolean v2, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->sharedSubscriptionAvailable:Z

    .line 36
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 39
    move-result v0

    .line 40
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->subscriptionIdentifiersAvailable:Z

    .line 42
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 45
    move-result v1

    .line 46
    add-int/2addr v1, v0

    .line 47
    return v1
.end method

.method public isRetainAvailable()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->retainAvailable:Z

    .line 3
    return v0
.end method

.method public isSharedSubscriptionAvailable()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->sharedSubscriptionAvailable:Z

    .line 3
    return v0
.end method

.method public isWildcardSubscriptionAvailable()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->wildcardSubscriptionAvailable:Z

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "MqttConnAckRestrictions{"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAckRestrictions;->toAttributeString()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    const/16 v2, 0x7d

    .line 14
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/layout/bc;->a(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

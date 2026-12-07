.class public Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
.super Lcom/hivemq/client/internal/util/ByteArray;
.source "MqttTopicLevel.java"


# static fields
.field private static final SINGLE_LEVEL_WILDCARD:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [B

    .line 6
    const/16 v2, 0x2b

    .line 8
    const/4 v3, 0x0

    .line 9
    aput-byte v2, v1, v3

    .line 11
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;-><init>([B)V

    .line 14
    sput-object v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->SINGLE_LEVEL_WILDCARD:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 16
    return-void
.end method

.method constructor <init>([B)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/ByteArray;-><init>([B)V

    .line 4
    return-void
.end method

.method private static isSingleLevelWildcard([BII)Z
    .locals 1

    .prologue
    sub-int/2addr p2, p1

    const/4 v0, 0x1

    if-ne p2, v0, :cond_0

    .line 1
    aget-byte p0, p0, p1

    const/16 p1, 0x2b

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method static of([BII)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->isSingleLevelWildcard([BII)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->SINGLE_LEVEL_WILDCARD:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 12
    invoke-static {p0, p1, p2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;-><init>([B)V

    .line 19
    return-object v0
.end method

.method public static toFilter([BLcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;Z)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
    .locals 5
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 4
    array-length v1, p0

    .line 5
    add-int/lit8 v1, v1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v1, v0

    .line 9
    :goto_0
    if-eqz p1, :cond_1

    .line 11
    iget-object v2, p1, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 13
    array-length v2, v2

    .line 14
    add-int/2addr v1, v2

    .line 15
    :cond_1
    if-eqz p2, :cond_3

    .line 17
    if-eqz p1, :cond_2

    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 21
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 23
    :cond_3
    new-array v1, v1, [B

    .line 25
    const/16 v2, 0x2f

    .line 27
    if-eqz p0, :cond_4

    .line 29
    array-length v3, p0

    .line 30
    invoke-static {p0, v0, v1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 33
    array-length p0, p0

    .line 34
    aput-byte v2, v1, p0

    .line 36
    add-int/lit8 p0, p0, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_4
    move p0, v0

    .line 40
    :goto_1
    if-eqz p1, :cond_5

    .line 42
    iget-object v3, p1, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 44
    array-length v4, v3

    .line 45
    invoke-static {v3, v0, v1, p0, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 48
    iget-object v0, p1, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 50
    array-length v0, v0

    .line 51
    add-int/2addr p0, v0

    .line 52
    :cond_5
    if-eqz p2, :cond_7

    .line 54
    if-eqz p1, :cond_6

    .line 56
    aput-byte v2, v1, p0

    .line 58
    add-int/lit8 p0, p0, 0x1

    .line 60
    :cond_6
    const/16 p1, 0x23

    .line 62
    aput-byte p1, v1, p0

    .line 64
    :cond_7
    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->of([B)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;

    .line 67
    move-result-object p0

    .line 68
    return-object p0
.end method


# virtual methods
.method getArray()[B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 3
    return-object v0
.end method

.method public isSingleLevelWildcard()Z
    .locals 3

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/ByteArray;->getStart()I

    move-result v1

    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/ByteArray;->getEnd()I

    move-result v2

    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->isSingleLevelWildcard([BII)Z

    move-result v0

    return v0
.end method

.method public trim()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

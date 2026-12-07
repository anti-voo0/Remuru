.class public Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
.super Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;
.source "MqttTopicFilterImpl.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilter;


# annotations
.annotation build Lcom/hivemq/client/annotations/Immutable;
.end annotation


# static fields
.field static final WILDCARD_CHECK_FAILURE:I = -0x1

.field private static final WILDCARD_CHECK_STATE_BEFORE:I = 0x1

.field private static final WILDCARD_CHECK_STATE_MULTI_LEVEL:I = 0x2

.field private static final WILDCARD_CHECK_STATE_NOT_BEFORE:I = 0x0

.field private static final WILDCARD_CHECK_STATE_SINGLE_LEVEL:I = 0x3

.field private static final WILDCARD_FLAG_MULTI_LEVEL:I = 0x1

.field private static final WILDCARD_FLAG_SINGLE_LEVEL:I = 0x2


# instance fields
.field final wildcardFlags:I


# direct methods
.method constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;-><init>(Ljava/lang/String;)V

    .line 4
    iput p2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->wildcardFlags:I

    return-void
.end method

.method constructor <init>([BI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;-><init>([B)V

    .line 2
    iput p2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->wildcardFlags:I

    return-void
.end method

.method public static decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
    .locals 0
    .param p0    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttBinaryData;->decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)[B

    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->of([B)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static matches([BI[B)Z
    .locals 8

    .prologue
    const/4 v0, 0x0

    move v1, v0

    .line 3
    :goto_0
    array-length v2, p0

    const/4 v3, 0x1

    if-ge p1, v2, :cond_7

    add-int/lit8 v2, p1, 0x1

    .line 4
    aget-byte v4, p0, p1

    const/16 v5, 0x23

    if-ne v4, v5, :cond_0

    return v3

    :cond_0
    const/16 v6, 0x2b

    const/16 v7, 0x2f

    if-ne v4, v6, :cond_2

    .line 5
    :goto_1
    array-length p1, p2

    if-ge v1, p1, :cond_6

    .line 6
    aget-byte p1, p2, v1

    if-ne p1, v7, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    .line 7
    :cond_2
    array-length v6, p2

    if-ne v1, v6, :cond_4

    if-ne v4, v7, :cond_3

    add-int/lit8 p1, p1, 0x2

    .line 8
    array-length p2, p0

    if-ne p1, p2, :cond_3

    aget-byte p0, p0, v2

    if-ne p0, v5, :cond_3

    return v3

    :cond_3
    return v0

    :cond_4
    add-int/lit8 p1, v1, 0x1

    .line 9
    aget-byte v1, p2, v1

    if-eq v1, v4, :cond_5

    return v0

    :cond_5
    move v1, p1

    :cond_6
    :goto_2
    move p1, v2

    goto :goto_0

    .line 10
    :cond_7
    array-length p0, p0

    if-ne p1, p0, :cond_8

    array-length p0, p2

    if-ne v1, p0, :cond_8

    return v3

    :cond_8
    return v0
.end method

.method private static matches([BI[BI)Z
    .locals 7

    .prologue
    .line 13
    :goto_0
    array-length v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ge p1, v0, :cond_8

    add-int/lit8 v0, p1, 0x1

    .line 14
    aget-byte v3, p0, p1

    const/16 v4, 0x23

    if-ne v3, v4, :cond_0

    return v2

    :cond_0
    const/16 v5, 0x2b

    const/16 v6, 0x2f

    if-ne v3, v5, :cond_3

    .line 15
    aget-byte p1, p2, p3

    if-ne p1, v4, :cond_1

    return v1

    .line 16
    :cond_1
    :goto_1
    array-length p1, p2

    if-ge p3, p1, :cond_7

    .line 17
    aget-byte p1, p2, p3

    if-ne p1, v6, :cond_2

    goto :goto_2

    :cond_2
    add-int/lit8 p3, p3, 0x1

    goto :goto_1

    .line 18
    :cond_3
    array-length v5, p2

    if-ne p3, v5, :cond_5

    if-ne v3, v6, :cond_4

    add-int/lit8 p1, p1, 0x2

    .line 19
    array-length p2, p0

    if-ne p1, p2, :cond_4

    aget-byte p0, p0, v0

    if-ne p0, v4, :cond_4

    return v2

    :cond_4
    return v1

    :cond_5
    add-int/lit8 p1, p3, 0x1

    .line 20
    aget-byte p3, p2, p3

    if-eq p3, v3, :cond_6

    return v1

    :cond_6
    move p3, p1

    :cond_7
    :goto_2
    move p1, v0

    goto :goto_0

    .line 21
    :cond_8
    array-length p0, p0

    if-ne p1, p0, :cond_9

    array-length p0, p2

    if-ne p3, p0, :cond_9

    return v2

    :cond_9
    return v1
.end method

.method public static of(Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
    .locals 2
    .param p0    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 9
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;->getTopicFilterString()Ljava/lang/String;

    move-result-object v1

    iget p0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->wildcardFlags:I

    invoke-direct {v0, v1, p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;-><init>(Ljava/lang/String;I)V

    return-object v0
.end method

.method public static of(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
    .locals 2
    .param p0    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 8
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;-><init>(Ljava/lang/String;I)V

    return-object v0
.end method

.method public static of(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Contract;
        value = "null -> fail"
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    const-string v0, "Topic filter"

    invoke-static {p0, v0}, Lcom/hivemq/client/internal/util/Checks;->notEmpty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->checkLength(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->checkWellFormed(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;->isShared(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;->ofInternal(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    .line 6
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->validateWildcards(Ljava/lang/String;I)I

    move-result v0

    .line 7
    new-instance v1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;

    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;-><init>(Ljava/lang/String;I)V

    return-object v1
.end method

.method public static of([B)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
    .locals 3
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 10
    array-length v0, p0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttBinaryData;->isInRange([B)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->isWellFormed([B)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 11
    :cond_0
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;->isShared([B)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;->ofInternal([B)Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 v0, 0x0

    .line 13
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->validateWildcards([BI)I

    move-result v0

    const/4 v2, -0x1

    if-ne v0, v2, :cond_2

    return-object v1

    .line 14
    :cond_2
    new-instance v1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;

    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;-><init>([BI)V

    :cond_3
    :goto_0
    return-object v1
.end method

.method static validateWildcards(Ljava/lang/String;I)I
    .locals 12
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    move v2, p1

    move v3, v0

    move v4, v1

    .line 3
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v2, v5, :cond_a

    .line 4
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x2b

    const/16 v7, 0x23

    .line 5
    const-string v8, "Topic filter ["

    const/16 v9, 0x2f

    if-eqz v4, :cond_7

    const/4 v10, 0x3

    const/4 v11, 0x2

    if-eq v4, v1, :cond_4

    if-eq v4, v11, :cond_3

    if-eq v4, v10, :cond_0

    goto :goto_2

    :cond_0
    if-ne v5, v9, :cond_2

    :cond_1
    :goto_1
    move v4, v1

    goto :goto_2

    .line 6
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "] contains misplaced wildcard characters. Single level wildcard (+) at index "

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sub-int/2addr v2, p1

    sub-int/2addr v2, v1

    const-string p0, " must be followed by a topic level separator."

    .line 7
    invoke-static {v3, v2, p0}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 8
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 9
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "] contains misplaced wildcard characters. Multi level wildcard (#) must be the last character."

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    if-eq v5, v7, :cond_6

    if-eq v5, v6, :cond_5

    if-eq v5, v9, :cond_1

    move v4, v0

    goto :goto_2

    :cond_5
    or-int/lit8 v3, v3, 0x2

    move v4, v10

    goto :goto_2

    :cond_6
    or-int/lit8 v3, v3, 0x1

    move v4, v11

    goto :goto_2

    :cond_7
    if-eq v5, v6, :cond_9

    if-eq v5, v7, :cond_9

    if-ne v5, v9, :cond_8

    goto :goto_1

    :cond_8
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 10
    :cond_9
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "] contains misplaced wildcard characters. Wildcard ("

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string p0, ") at index "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sub-int/2addr v2, p1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " must follow a topic level separator."

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_a
    return v3
.end method

.method static validateWildcards([BI)I
    .locals 11

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    move v2, v0

    move v3, v1

    .line 1
    :goto_0
    array-length v4, p0

    if-ge p1, v4, :cond_a

    .line 2
    aget-byte v4, p0, p1

    const/16 v5, 0x2b

    const/16 v6, 0x23

    const/4 v7, -0x1

    const/16 v8, 0x2f

    if-eqz v3, :cond_6

    const/4 v9, 0x3

    const/4 v10, 0x2

    if-eq v3, v1, :cond_3

    if-eq v3, v10, :cond_2

    if-eq v3, v9, :cond_0

    goto :goto_2

    :cond_0
    if-eq v4, v8, :cond_1

    return v7

    :cond_1
    :goto_1
    move v3, v1

    goto :goto_2

    :cond_2
    return v7

    :cond_3
    if-eq v4, v6, :cond_5

    if-eq v4, v5, :cond_4

    if-eq v4, v8, :cond_1

    move v3, v0

    goto :goto_2

    :cond_4
    or-int/lit8 v2, v2, 0x2

    move v3, v9

    goto :goto_2

    :cond_5
    or-int/lit8 v2, v2, 0x1

    move v3, v10

    goto :goto_2

    :cond_6
    if-eq v4, v5, :cond_9

    if-ne v4, v6, :cond_7

    goto :goto_3

    :cond_7
    if-ne v4, v8, :cond_8

    goto :goto_1

    :cond_8
    :goto_2
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_9
    :goto_3
    return v7

    :cond_a
    return v2
.end method


# virtual methods
.method public containsMultiLevelWildcard()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->wildcardFlags:I

    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public containsSingleLevelWildcard()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->wildcardFlags:I

    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public containsWildcards()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->wildcardFlags:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public extend()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImplBuilder$Default;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImplBuilder$Default;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImplBuilder$Default;-><init>(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;)V

    return-object v0
.end method

.method public bridge synthetic extend()Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilterBuilder$Complete;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->extend()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImplBuilder$Default;

    move-result-object v0

    return-object v0
.end method

.method getFilterByteStart()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public getLevels()Lcom/hivemq/client/internal/util/collections/ImmutableList;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->getTopicFilterString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;->splitLevels(Ljava/lang/String;)Lcom/hivemq/client/internal/util/collections/ImmutableList;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getLevels()Ljava/util/List;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->getLevels()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    move-result-object v0

    return-object v0
.end method

.method public getPrefix()[B
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->getFilterByteStart()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->toBinary()[B

    .line 12
    move-result-object v1

    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {v1, v2, v0}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public getTopicFilterString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->toString()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public isShared()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public matches(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;)Z
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 12
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->toBinary()[B

    move-result-object v0

    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->getFilterByteStart()I

    move-result v1

    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->toBinary()[B

    move-result-object v2

    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->getFilterByteStart()I

    move-result p1

    invoke-static {v0, v1, v2, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->matches([BI[BI)Z

    move-result p1

    return p1
.end method

.method public matches(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;)Z
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->toBinary()[B

    move-result-object v0

    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->getFilterByteStart()I

    move-result v1

    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->toBinary()[B

    move-result-object p1

    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->matches([BI[B)Z

    move-result p1

    return p1
.end method

.method public matches(Lcom/hivemq/client/mqtt/datatypes/MqttTopic;)Z
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/datatypes/MqttTopic;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->topic(Lcom/hivemq/client/mqtt/datatypes/MqttTopic;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->matches(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;)Z

    move-result p1

    return p1
.end method

.method public matches(Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilter;)Z
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilter;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 11
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->topicFilter(Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilter;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->matches(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;)Z

    move-result p1

    return p1
.end method

.method public share(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-static {p1, p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;->of(Ljava/lang/String;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic share(Ljava/lang/String;)Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilter;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->share(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;

    move-result-object p1

    return-object p1
.end method

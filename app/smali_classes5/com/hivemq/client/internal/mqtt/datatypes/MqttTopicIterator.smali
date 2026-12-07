.class public Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
.super Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
.source "MqttTopicIterator.java"


# instance fields
.field private final allEnd:I

.field private end:I

.field private start:I


# direct methods
.method private constructor <init>([BIII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;-><init>([B)V

    .line 4
    iput p2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->start:I

    .line 6
    iput p3, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 8
    iput p4, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->allEnd:I

    .line 10
    return-void
.end method

.method public static of(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
    .locals 3
    .param p0    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->toBinary()[B

    move-result-object v0

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->getFilterByteStart()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    .line 5
    new-instance v2, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->containsMultiLevelWildcard()Z

    move-result p0

    if-eqz p0, :cond_0

    array-length p0, v0

    add-int/lit8 p0, p0, -0x2

    goto :goto_0

    :cond_0
    array-length p0, v0

    :goto_0
    invoke-direct {v2, v0, v1, v1, p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;-><init>([BIII)V

    return-object v2
.end method

.method public static of(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
    .locals 3
    .param p0    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->toBinary()[B

    move-result-object p0

    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;

    array-length v1, p0

    const/4 v2, -0x1

    invoke-direct {v0, p0, v2, v2, v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;-><init>([BIII)V

    return-object v0
.end method


# virtual methods
.method public fork()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
    .locals 5
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 5
    iget v2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->start:I

    .line 7
    iget v3, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 9
    iget v4, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->allEnd:I

    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;-><init>([BIII)V

    .line 14
    return-object v0
.end method

.method public forwardIfEqual(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;)Z
    .locals 7
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->getArray()[B

    .line 4
    move-result-object v3

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;->getEnd()I

    .line 8
    move-result p1

    .line 9
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 11
    array-length v1, v3

    .line 12
    add-int/2addr v1, v0

    .line 13
    sub-int v2, v1, p1

    .line 15
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->allEnd:I

    .line 17
    if-gt v2, v1, :cond_1

    .line 19
    if-eq v2, v1, :cond_0

    .line 21
    iget-object v1, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 23
    aget-byte v1, v1, v2

    .line 25
    const/16 v4, 0x2f

    .line 27
    if-ne v1, v4, :cond_1

    .line 29
    :cond_0
    move v1, v0

    .line 30
    iget-object v0, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 32
    const/4 v6, 0x1

    .line 33
    add-int/2addr v1, v6

    .line 34
    add-int/lit8 v4, p1, 0x1

    .line 36
    array-length v5, v3

    .line 37
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/util/ByteArrayUtil;->equals([BII[BII)Z

    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 43
    iput v2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 45
    iput v2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->start:I

    .line 47
    return v6

    .line 48
    :cond_1
    const/4 p1, 0x0

    .line 49
    return p1
.end method

.method public forwardIfMatch(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;)Z
    .locals 7
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasNext()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 11
    const/4 v2, 0x1

    .line 12
    add-int/2addr v0, v2

    .line 13
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;->getEnd()I

    .line 16
    move-result v3

    .line 17
    add-int/2addr v3, v2

    .line 18
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->getArray()[B

    .line 21
    move-result-object p1

    .line 22
    :goto_0
    iget v4, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->allEnd:I

    .line 24
    if-ne v0, v4, :cond_1

    .line 26
    move v4, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v4, v1

    .line 29
    :goto_1
    array-length v5, p1

    .line 30
    const/16 v6, 0x2f

    .line 32
    if-ne v3, v5, :cond_4

    .line 34
    if-nez v4, :cond_3

    .line 36
    iget-object p1, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 38
    aget-byte p1, p1, v0

    .line 40
    if-ne p1, v6, :cond_2

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    return v1

    .line 44
    :cond_3
    :goto_2
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 46
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->start:I

    .line 48
    return v2

    .line 49
    :cond_4
    if-eqz v4, :cond_5

    .line 51
    return v1

    .line 52
    :cond_5
    aget-byte v4, p1, v3

    .line 54
    iget-object v5, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 56
    aget-byte v5, v5, v0

    .line 58
    if-ne v5, v4, :cond_7

    .line 60
    add-int/lit8 v0, v0, 0x1

    .line 62
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_7
    const/16 v5, 0x2b

    .line 67
    if-ne v4, v5, :cond_8

    .line 69
    :goto_3
    iget v4, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->allEnd:I

    .line 71
    if-ge v0, v4, :cond_6

    .line 73
    iget-object v4, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 75
    aget-byte v4, v4, v0

    .line 77
    if-eq v4, v6, :cond_6

    .line 79
    add-int/lit8 v0, v0, 0x1

    .line 81
    goto :goto_3

    .line 82
    :cond_8
    return v1
.end method

.method public forwardWhileEqual(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;)I
    .locals 8
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasNext()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;->getEnd()I

    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 14
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;->getEnd()I

    .line 17
    move-result v1

    .line 18
    add-int/lit8 v2, v0, 0x1

    .line 20
    add-int/lit8 v3, v1, 0x1

    .line 22
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->getArray()[B

    .line 25
    move-result-object p1

    .line 26
    :goto_0
    iget v4, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->allEnd:I

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x1

    .line 30
    if-ne v2, v4, :cond_1

    .line 32
    move v4, v6

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v4, v5

    .line 35
    :goto_1
    array-length v7, p1

    .line 36
    if-ne v3, v7, :cond_2

    .line 38
    move v5, v6

    .line 39
    :cond_2
    const/16 v6, 0x2f

    .line 41
    if-nez v5, :cond_5

    .line 43
    if-eqz v4, :cond_3

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    aget-byte v4, p1, v3

    .line 48
    iget-object v5, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 50
    aget-byte v5, v5, v2

    .line 52
    if-ne v5, v4, :cond_8

    .line 54
    if-ne v4, v6, :cond_4

    .line 56
    move v0, v2

    .line 57
    move v1, v3

    .line 58
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 60
    add-int/lit8 v3, v3, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_5
    :goto_2
    if-nez v5, :cond_6

    .line 65
    aget-byte p1, p1, v3

    .line 67
    if-ne p1, v6, :cond_8

    .line 69
    :cond_6
    if-nez v4, :cond_7

    .line 71
    iget-object p1, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 73
    aget-byte p1, p1, v2

    .line 75
    if-ne p1, v6, :cond_8

    .line 77
    :cond_7
    move v0, v2

    .line 78
    move v1, v3

    .line 79
    :cond_8
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 81
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->start:I

    .line 83
    return v1
.end method

.method protected getEnd()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 3
    return v0
.end method

.method protected getStart()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->start:I

    .line 3
    return v0
.end method

.method public hasMultiLevelWildcard()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->allEnd:I

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 5
    array-length v1, v1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public hasNext()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 3
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->allEnd:I

    .line 5
    if-eq v0, v1, :cond_0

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

.method public next()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
    .locals 3
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasNext()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 11
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->start:I

    .line 13
    iget-object v1, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 15
    const/16 v2, 0x2f

    .line 17
    invoke-static {v1, v0, v2}, Lcom/hivemq/client/internal/util/ByteArrayUtil;->indexOf([BIB)I

    .line 20
    move-result v0

    .line 21
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 23
    return-object p0

    .line 24
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 26
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 29
    throw v0
.end method

.method public trim()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
    .locals 5
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasNext()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 9
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->start:I

    .line 11
    iget v2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 13
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->of([BII)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->start:I

    .line 20
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 22
    iget v2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->allEnd:I

    .line 24
    iput v2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->end:I

    .line 26
    iput v2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->start:I

    .line 28
    new-instance v3, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;

    .line 30
    iget-object v4, p0, Lcom/hivemq/client/internal/util/ByteArray;->array:[B

    .line 32
    invoke-static {v4, v0, v2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 35
    move-result-object v2

    .line 36
    sub-int/2addr v1, v0

    .line 37
    invoke-direct {v3, v2, v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;-><init>([BI)V

    .line 40
    return-object v3
.end method

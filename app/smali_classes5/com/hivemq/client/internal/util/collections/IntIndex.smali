.class public Lcom/hivemq/client/internal/util/collections/IntIndex;
.super Ljava/lang/Object;
.source "IntIndex.java"


# annotations
.annotation build Lcom/hivemq/client/internal/annotations/NotThreadSafe;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/util/collections/IntIndex$Node;,
        Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field private static final MAX_CAPACITY:I = 0x40000000


# instance fields
.field private nodeCount:I

.field private nodeThreshold:I

.field private size:I

.field private final spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/IntIndex$Spec<",
            "TE;>;"
        }
    .end annotation
.end field

.field private table:[Ljava/lang/Object;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/IntIndex$Spec<",
            "TE;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 6
    iget p1, p1, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->minCapacity:I

    .line 8
    invoke-static {p1}, Lcom/hivemq/client/internal/util/Pow2Util;->roundToPowerOf2Bits(I)I

    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x1

    .line 13
    shl-int p1, v0, p1

    .line 15
    new-array v0, p1, [Ljava/lang/Object;

    .line 17
    iput-object v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 19
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/IntIndex;->calcThresholds(I)V

    .line 22
    return-void
.end method

.method private added()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->size:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->size:I

    .line 7
    return-void
.end method

.method private addedNode()V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeCount:I

    .line 5
    add-int/lit8 v1, v1, 0x1

    .line 7
    iput v1, v0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeCount:I

    .line 9
    iget v2, v0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeThreshold:I

    .line 11
    if-le v1, v2, :cond_d

    .line 13
    iget-object v1, v0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 15
    array-length v2, v1

    .line 16
    const/high16 v3, 0x40000000    # 2.0f

    .line 18
    if-ge v2, v3, :cond_d

    .line 20
    array-length v2, v1

    .line 21
    shl-int/lit8 v3, v2, 0x1

    .line 23
    add-int/lit8 v4, v3, -0x1

    .line 25
    new-array v5, v3, [Ljava/lang/Object;

    .line 27
    const/4 v6, 0x0

    .line 28
    move v7, v6

    .line 29
    :goto_0
    if-ge v6, v2, :cond_c

    .line 31
    aget-object v8, v1, v6

    .line 33
    if-eqz v8, :cond_b

    .line 35
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    move-result-object v9

    .line 39
    const-class v10, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 41
    if-ne v9, v10, :cond_a

    .line 43
    check-cast v8, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 45
    add-int v9, v6, v2

    .line 47
    const/4 v11, 0x0

    .line 48
    move-object v12, v11

    .line 49
    move-object v13, v12

    .line 50
    move-object v14, v13

    .line 51
    :goto_1
    iget v15, v8, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->key:I

    .line 53
    and-int/2addr v15, v4

    .line 54
    if-ne v15, v6, :cond_1

    .line 56
    if-nez v12, :cond_0

    .line 58
    aput-object v8, v5, v6

    .line 60
    :goto_2
    move-object v12, v8

    .line 61
    goto :goto_4

    .line 62
    :cond_0
    iput-object v8, v12, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 64
    move-object v13, v12

    .line 65
    goto :goto_2

    .line 66
    :cond_1
    if-nez v11, :cond_2

    .line 68
    aput-object v8, v5, v9

    .line 70
    :goto_3
    move-object v11, v8

    .line 71
    goto :goto_4

    .line 72
    :cond_2
    iput-object v8, v11, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 74
    move-object v14, v11

    .line 75
    goto :goto_3

    .line 76
    :goto_4
    add-int/lit8 v15, v7, 0x1

    .line 78
    iget-object v8, v8, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 80
    move-object/from16 v16, v1

    .line 82
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    move-result-object v1

    .line 86
    if-ne v1, v10, :cond_3

    .line 88
    check-cast v8, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 90
    move v7, v15

    .line 91
    move-object/from16 v1, v16

    .line 93
    goto :goto_1

    .line 94
    :cond_3
    invoke-direct {v0, v8}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    move-result-object v1

    .line 98
    iget-object v8, v0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 100
    iget-object v8, v8, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    .line 102
    invoke-interface {v8, v1}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    .line 105
    move-result v8

    .line 106
    and-int/2addr v8, v4

    .line 107
    if-ne v8, v6, :cond_6

    .line 109
    if-nez v12, :cond_4

    .line 111
    aput-object v1, v5, v6

    .line 113
    goto :goto_5

    .line 114
    :cond_4
    iput-object v1, v12, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 116
    :goto_5
    if-eqz v11, :cond_9

    .line 118
    if-nez v14, :cond_5

    .line 120
    iget-object v1, v11, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 122
    aput-object v1, v5, v9

    .line 124
    goto :goto_7

    .line 125
    :cond_5
    iget-object v1, v11, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 127
    iput-object v1, v14, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 129
    goto :goto_7

    .line 130
    :cond_6
    if-nez v11, :cond_7

    .line 132
    aput-object v1, v5, v9

    .line 134
    goto :goto_6

    .line 135
    :cond_7
    iput-object v1, v11, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 137
    :goto_6
    if-eqz v12, :cond_9

    .line 139
    if-nez v13, :cond_8

    .line 141
    iget-object v1, v12, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 143
    aput-object v1, v5, v6

    .line 145
    goto :goto_7

    .line 146
    :cond_8
    iget-object v1, v12, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 148
    iput-object v1, v13, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 150
    goto :goto_7

    .line 151
    :cond_9
    move v7, v15

    .line 152
    goto :goto_7

    .line 153
    :cond_a
    move-object/from16 v16, v1

    .line 155
    iget-object v1, v0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 157
    iget-object v1, v1, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    .line 159
    invoke-direct {v0, v8}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    move-result-object v9

    .line 163
    invoke-interface {v1, v9}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    .line 166
    move-result v1

    .line 167
    and-int/2addr v1, v4

    .line 168
    aput-object v8, v5, v1

    .line 170
    goto :goto_7

    .line 171
    :cond_b
    move-object/from16 v16, v1

    .line 173
    :goto_7
    add-int/lit8 v6, v6, 0x1

    .line 175
    move-object/from16 v1, v16

    .line 177
    goto/16 :goto_0

    .line 179
    :cond_c
    iput-object v5, v0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 181
    iput v7, v0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeCount:I

    .line 183
    invoke-direct {v0, v3}, Lcom/hivemq/client/internal/util/collections/IntIndex;->calcThresholds(I)V

    .line 186
    :cond_d
    return-void
.end method

.method private calcThresholds(I)V
    .locals 1

    .prologue
    .line 1
    int-to-float p1, p1

    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 4
    iget v0, v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->nodeThresholdFactor:F

    .line 6
    mul-float/2addr p1, v0

    .line 7
    float-to-int p1, p1

    .line 8
    iput p1, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeThreshold:I

    .line 10
    return-void
.end method

.method private cast(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TE;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p1
.end method

.method private put(Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;Z)TE;"
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    iget-object v1, v1, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    invoke-interface {v1, p1}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    move-result v1

    .line 4
    array-length v2, v0

    add-int/lit8 v2, v2, -0x1

    and-int/2addr v2, v1

    .line 5
    aget-object v3, v0, v2

    const/4 v4, 0x0

    if-nez v3, :cond_0

    .line 6
    aput-object p1, v0, v2

    .line 7
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->added()V

    return-object v4

    .line 8
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    const-class v6, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    if-ne v5, v6, :cond_6

    .line 9
    check-cast v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 10
    :goto_0
    iget v0, v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->key:I

    if-ne v0, v1, :cond_2

    .line 11
    iget-object v0, v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    if-eqz p2, :cond_1

    .line 12
    iput-object p1, v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 13
    :cond_1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 14
    :cond_2
    iget-object v0, v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    if-ne v2, v6, :cond_3

    .line 16
    move-object v3, v0

    check-cast v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    goto :goto_0

    .line 17
    :cond_3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 18
    iget-object v5, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    iget-object v5, v5, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    invoke-interface {v5, v2}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    move-result v5

    if-ne v5, v1, :cond_5

    if-eqz p2, :cond_4

    .line 19
    iput-object p1, v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    :cond_4
    return-object v2

    .line 20
    :cond_5
    new-instance p2, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    invoke-direct {p2, v5, v0, p1}, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput-object p2, v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 21
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->added()V

    .line 22
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->addedNode()V

    return-object v4

    .line 23
    :cond_6
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 24
    iget-object v6, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    iget-object v6, v6, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    invoke-interface {v6, v5}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    move-result v6

    if-ne v6, v1, :cond_8

    if-eqz p2, :cond_7

    .line 25
    aput-object p1, v0, v2

    :cond_7
    return-object v5

    .line 26
    :cond_8
    new-instance p2, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    invoke-direct {p2, v6, v3, p1}, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    aput-object p2, v0, v2

    .line 27
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->added()V

    .line 28
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->addedNode()V

    return-object v4
.end method

.method private removed()V
    .locals 12

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->size:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->size:I

    .line 7
    iget v1, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeThreshold:I

    .line 9
    if-ge v0, v1, :cond_5

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 13
    array-length v1, v0

    .line 14
    iget-object v2, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 16
    iget v2, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->minCapacity:I

    .line 18
    if-le v1, v2, :cond_5

    .line 20
    array-length v1, v0

    .line 21
    shr-int/lit8 v2, v1, 0x1

    .line 23
    new-array v3, v2, [Ljava/lang/Object;

    .line 25
    iget v4, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeCount:I

    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static {v0, v5, v3, v5, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 31
    move v5, v2

    .line 32
    :goto_0
    if-ge v5, v1, :cond_4

    .line 34
    aget-object v6, v0, v5

    .line 36
    if-eqz v6, :cond_3

    .line 38
    sub-int v7, v5, v2

    .line 40
    aget-object v8, v3, v7

    .line 42
    if-nez v8, :cond_0

    .line 44
    aput-object v6, v3, v7

    .line 46
    goto :goto_3

    .line 47
    :cond_0
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    move-result-object v9

    .line 51
    const-class v10, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 53
    if-ne v9, v10, :cond_2

    .line 55
    check-cast v8, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 57
    :goto_1
    iget-object v7, v8, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 59
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    move-result-object v9

    .line 63
    if-ne v9, v10, :cond_1

    .line 65
    move-object v8, v7

    .line 66
    check-cast v8, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    new-instance v9, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 71
    iget-object v10, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 73
    iget-object v10, v10, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    .line 75
    invoke-direct {p0, v7}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    move-result-object v11

    .line 79
    invoke-interface {v10, v11}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    .line 82
    move-result v10

    .line 83
    invoke-direct {v9, v10, v7, v6}, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 86
    iput-object v9, v8, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 88
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 90
    goto :goto_3

    .line 91
    :cond_2
    new-instance v9, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 93
    iget-object v10, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 95
    iget-object v10, v10, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    .line 97
    invoke-direct {p0, v8}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    move-result-object v11

    .line 101
    invoke-interface {v10, v11}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    .line 104
    move-result v10

    .line 105
    invoke-direct {v9, v10, v8, v6}, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 108
    aput-object v9, v3, v7

    .line 110
    goto :goto_2

    .line 111
    :cond_3
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 113
    goto :goto_0

    .line 114
    :cond_4
    iput-object v3, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 116
    iput v4, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeCount:I

    .line 118
    invoke-direct {p0, v2}, Lcom/hivemq/client/internal/util/collections/IntIndex;->calcThresholds(I)V

    .line 121
    :cond_5
    return-void
.end method

.method private removedNode()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeCount:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeCount:I

    .line 7
    return-void
.end method


# virtual methods
.method public clear()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->size:I

    .line 3
    if-lez v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 7
    array-length v1, v0

    .line 8
    iget-object v2, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 10
    iget v2, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->minCapacity:I

    .line 12
    if-ne v1, v2, :cond_0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-array v0, v2, [Ljava/lang/Object;

    .line 21
    iput-object v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 23
    :goto_0
    const/4 v0, 0x0

    .line 24
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->size:I

    .line 26
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->nodeCount:I

    .line 28
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 30
    iget v0, v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->minCapacity:I

    .line 32
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->calcThresholds(I)V

    .line 35
    :cond_1
    return-void
.end method

.method public forEach(Ljava/util/function/Consumer;)V
    .locals 6
    .param p1    # Ljava/util/function/Consumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/Consumer<",
            "-TE;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_3

    .line 7
    aget-object v3, v0, v2

    .line 9
    if-eqz v3, :cond_2

    .line 11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    move-result-object v4

    .line 15
    const-class v5, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 17
    if-ne v4, v5, :cond_1

    .line 19
    check-cast v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 21
    :goto_1
    iget-object v4, v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 23
    invoke-direct {p0, v4}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object v4

    .line 27
    invoke-interface {p1, v4}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 30
    iget-object v3, v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 32
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    move-result-object v4

    .line 36
    if-ne v4, v5, :cond_0

    .line 38
    check-cast v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    move-result-object v3

    .line 45
    invoke-interface {p1, v3}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    move-result-object v3

    .line 53
    invoke-interface {p1, v3}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 56
    :cond_2
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    return-void
.end method

.method public get(I)Ljava/lang/Object;
    .locals 4
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 3
    array-length v1, v0

    .line 4
    add-int/lit8 v1, v1, -0x1

    .line 6
    and-int/2addr v1, p1

    .line 7
    aget-object v0, v0, v1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 12
    return-object v1

    .line 13
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    move-result-object v2

    .line 17
    const-class v3, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 19
    if-ne v2, v3, :cond_4

    .line 21
    check-cast v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 23
    :goto_0
    iget v2, v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->key:I

    .line 25
    if-ne v2, p1, :cond_1

    .line 27
    iget-object p1, v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 29
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_1
    iget-object v0, v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    move-result-object v2

    .line 40
    if-ne v2, v3, :cond_2

    .line 42
    check-cast v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    move-result-object v0

    .line 49
    iget-object v2, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 51
    iget-object v2, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    .line 53
    invoke-interface {v2, v0}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    .line 56
    move-result v2

    .line 57
    if-ne v2, p1, :cond_3

    .line 59
    return-object v0

    .line 60
    :cond_3
    return-object v1

    .line 61
    :cond_4
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    move-result-object v0

    .line 65
    iget-object v2, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 67
    iget-object v2, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    .line 69
    invoke-interface {v2, v0}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    .line 72
    move-result v2

    .line 73
    if-ne v2, p1, :cond_5

    .line 75
    return-object v0

    .line 76
    :cond_5
    return-object v1
.end method

.method public put(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)TE;"
        }
    .end annotation

    .prologue
    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->put(Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public putIfAbsent(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->put(Ljava/lang/Object;Z)Ljava/lang/Object;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public remove(I)Ljava/lang/Object;
    .locals 7
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->table:[Ljava/lang/Object;

    .line 3
    array-length v1, v0

    .line 4
    add-int/lit8 v1, v1, -0x1

    .line 6
    and-int/2addr v1, p1

    .line 7
    aget-object v2, v0, v1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-nez v2, :cond_0

    .line 12
    return-object v3

    .line 13
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    move-result-object v4

    .line 17
    const-class v5, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 19
    if-ne v4, v5, :cond_7

    .line 21
    check-cast v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 23
    iget v4, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->key:I

    .line 25
    if-ne v4, p1, :cond_1

    .line 27
    iget-object p1, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 29
    aput-object p1, v0, v1

    .line 31
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->removedNode()V

    .line 34
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->removed()V

    .line 37
    iget-object p1, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 39
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :cond_1
    iget-object v4, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 46
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    move-result-object v6

    .line 50
    if-eq v6, v5, :cond_3

    .line 52
    invoke-direct {p0, v4}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    move-result-object v4

    .line 56
    iget-object v5, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 58
    iget-object v5, v5, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    .line 60
    invoke-interface {v5, v4}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    .line 63
    move-result v5

    .line 64
    if-ne v5, p1, :cond_2

    .line 66
    iget-object p1, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 68
    aput-object p1, v0, v1

    .line 70
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->removedNode()V

    .line 73
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->removed()V

    .line 76
    return-object v4

    .line 77
    :cond_2
    return-object v3

    .line 78
    :cond_3
    :goto_0
    move-object v0, v4

    .line 79
    check-cast v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;

    .line 81
    iget v1, v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->key:I

    .line 83
    if-ne v1, p1, :cond_4

    .line 85
    iget-object p1, v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 87
    iput-object p1, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 89
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->removedNode()V

    .line 92
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->removed()V

    .line 95
    iget-object p1, v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 97
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :cond_4
    iget-object v4, v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 104
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    move-result-object v1

    .line 108
    if-eq v1, v5, :cond_6

    .line 110
    invoke-direct {p0, v4}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    move-result-object v1

    .line 114
    iget-object v4, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 116
    iget-object v4, v4, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    .line 118
    invoke-interface {v4, v1}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    .line 121
    move-result v4

    .line 122
    if-ne v4, p1, :cond_5

    .line 124
    iget-object p1, v0, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->value:Ljava/lang/Object;

    .line 126
    iput-object p1, v2, Lcom/hivemq/client/internal/util/collections/IntIndex$Node;->next:Ljava/lang/Object;

    .line 128
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->removedNode()V

    .line 131
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->removed()V

    .line 134
    return-object v1

    .line 135
    :cond_5
    return-object v3

    .line 136
    :cond_6
    move-object v2, v0

    .line 137
    goto :goto_0

    .line 138
    :cond_7
    invoke-direct {p0, v2}, Lcom/hivemq/client/internal/util/collections/IntIndex;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    move-result-object v2

    .line 142
    iget-object v4, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->spec:Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;

    .line 144
    iget-object v4, v4, Lcom/hivemq/client/internal/util/collections/IntIndex$Spec;->keyFunction:Ljava/util/function/ToIntFunction;

    .line 146
    invoke-interface {v4, v2}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    .line 149
    move-result v4

    .line 150
    if-ne v4, p1, :cond_8

    .line 152
    aput-object v3, v0, v1

    .line 154
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/IntIndex;->removed()V

    .line 157
    return-object v2

    .line 158
    :cond_8
    return-object v3
.end method

.method public size()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/IntIndex;->size:I

    .line 3
    return v0
.end method

.class public Lcom/hivemq/client/internal/util/collections/Index;
.super Ljava/lang/Object;
.source "Index.java"


# annotations
.annotation build Lcom/hivemq/client/internal/annotations/NotThreadSafe;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/util/collections/Index$Node;,
        Lcom/hivemq/client/internal/util/collections/Index$Spec;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        "K:",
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

.field private final spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/Index$Spec<",
            "TE;TK;>;"
        }
    .end annotation
.end field

.field private table:[Ljava/lang/Object;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/util/collections/Index$Spec;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/util/collections/Index$Spec;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/Index$Spec<",
            "TE;TK;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 6
    iget p1, p1, Lcom/hivemq/client/internal/util/collections/Index$Spec;->minCapacity:I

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
    iput-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

    .line 19
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/Index;->calcThresholds(I)V

    .line 22
    return-void
.end method

.method private added()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->size:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->size:I

    .line 7
    return-void
.end method

.method private addedNode()V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Lcom/hivemq/client/internal/util/collections/Index;->nodeCount:I

    .line 5
    add-int/lit8 v1, v1, 0x1

    .line 7
    iput v1, v0, Lcom/hivemq/client/internal/util/collections/Index;->nodeCount:I

    .line 9
    iget v2, v0, Lcom/hivemq/client/internal/util/collections/Index;->nodeThreshold:I

    .line 11
    if-le v1, v2, :cond_d

    .line 13
    iget-object v1, v0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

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
    const-class v10, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 41
    if-ne v9, v10, :cond_a

    .line 43
    check-cast v8, Lcom/hivemq/client/internal/util/collections/Index$Node;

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
    iget v15, v8, Lcom/hivemq/client/internal/util/collections/Index$Node;->hash:I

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
    iput-object v8, v12, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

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
    iput-object v8, v11, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 74
    move-object v14, v11

    .line 75
    goto :goto_3

    .line 76
    :goto_4
    add-int/lit8 v15, v7, 0x1

    .line 78
    iget-object v8, v8, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 80
    move-object/from16 v16, v1

    .line 82
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    move-result-object v1

    .line 86
    if-ne v1, v10, :cond_3

    .line 88
    check-cast v8, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 90
    move v7, v15

    .line 91
    move-object/from16 v1, v16

    .line 93
    goto :goto_1

    .line 94
    :cond_3
    invoke-direct {v0, v8}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    move-result-object v1

    .line 98
    iget-object v8, v0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 100
    iget-object v8, v8, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 102
    invoke-interface {v8, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    move-result-object v8

    .line 106
    invoke-virtual {v8}, Ljava/lang/Object;->hashCode()I

    .line 109
    move-result v8

    .line 110
    and-int/2addr v8, v4

    .line 111
    if-ne v8, v6, :cond_6

    .line 113
    if-nez v12, :cond_4

    .line 115
    aput-object v1, v5, v6

    .line 117
    goto :goto_5

    .line 118
    :cond_4
    iput-object v1, v12, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 120
    :goto_5
    if-eqz v11, :cond_9

    .line 122
    if-nez v14, :cond_5

    .line 124
    iget-object v1, v11, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 126
    aput-object v1, v5, v9

    .line 128
    goto :goto_7

    .line 129
    :cond_5
    iget-object v1, v11, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 131
    iput-object v1, v14, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 133
    goto :goto_7

    .line 134
    :cond_6
    if-nez v11, :cond_7

    .line 136
    aput-object v1, v5, v9

    .line 138
    goto :goto_6

    .line 139
    :cond_7
    iput-object v1, v11, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 141
    :goto_6
    if-eqz v12, :cond_9

    .line 143
    if-nez v13, :cond_8

    .line 145
    iget-object v1, v12, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 147
    aput-object v1, v5, v6

    .line 149
    goto :goto_7

    .line 150
    :cond_8
    iget-object v1, v12, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 152
    iput-object v1, v13, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 154
    goto :goto_7

    .line 155
    :cond_9
    move v7, v15

    .line 156
    goto :goto_7

    .line 157
    :cond_a
    move-object/from16 v16, v1

    .line 159
    iget-object v1, v0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 161
    iget-object v1, v1, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 163
    invoke-direct {v0, v8}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    move-result-object v9

    .line 167
    invoke-interface {v1, v9}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 174
    move-result v1

    .line 175
    and-int/2addr v1, v4

    .line 176
    aput-object v8, v5, v1

    .line 178
    goto :goto_7

    .line 179
    :cond_b
    move-object/from16 v16, v1

    .line 181
    :goto_7
    add-int/lit8 v6, v6, 0x1

    .line 183
    move-object/from16 v1, v16

    .line 185
    goto/16 :goto_0

    .line 187
    :cond_c
    iput-object v5, v0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

    .line 189
    iput v7, v0, Lcom/hivemq/client/internal/util/collections/Index;->nodeCount:I

    .line 191
    invoke-direct {v0, v3}, Lcom/hivemq/client/internal/util/collections/Index;->calcThresholds(I)V

    .line 194
    :cond_d
    return-void
.end method

.method private calcThresholds(I)V
    .locals 1

    .prologue
    .line 1
    int-to-float p1, p1

    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 4
    iget v0, v0, Lcom/hivemq/client/internal/util/collections/Index$Spec;->nodeThresholdFactor:F

    .line 6
    mul-float/2addr p1, v0

    .line 7
    float-to-int p1, p1

    .line 8
    iput p1, p0, Lcom/hivemq/client/internal/util/collections/Index;->nodeThreshold:I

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
    .locals 8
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
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    iget-object v1, v1, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    invoke-interface {v1, p1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    .line 5
    array-length v3, v0

    add-int/lit8 v3, v3, -0x1

    and-int/2addr v3, v2

    .line 6
    aget-object v4, v0, v3

    const/4 v5, 0x0

    if-nez v4, :cond_0

    .line 7
    aput-object p1, v0, v3

    .line 8
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->added()V

    return-object v5

    .line 9
    :cond_0
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    const-class v7, Lcom/hivemq/client/internal/util/collections/Index$Node;

    if-ne v6, v7, :cond_6

    .line 10
    check-cast v4, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 11
    :goto_0
    iget v0, v4, Lcom/hivemq/client/internal/util/collections/Index$Node;->hash:I

    if-ne v0, v2, :cond_2

    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    iget-object v0, v0, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    iget-object v3, v4, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 12
    iget-object v0, v4, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    if-eqz p2, :cond_1

    .line 13
    iput-object p1, v4, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 14
    :cond_1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 15
    :cond_2
    iget-object v0, v4, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    if-ne v3, v7, :cond_3

    .line 17
    move-object v4, v0

    check-cast v4, Lcom/hivemq/client/internal/util/collections/Index$Node;

    goto :goto_0

    .line 18
    :cond_3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 19
    iget-object v3, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    iget-object v3, v3, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    invoke-interface {v3, v2}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 20
    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    if-eqz p2, :cond_4

    .line 21
    iput-object p1, v4, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    :cond_4
    return-object v2

    .line 22
    :cond_5
    new-instance p2, Lcom/hivemq/client/internal/util/collections/Index$Node;

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-direct {p2, v1, v0, p1}, Lcom/hivemq/client/internal/util/collections/Index$Node;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput-object p2, v4, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 23
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->added()V

    .line 24
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->addedNode()V

    return-object v5

    .line 25
    :cond_6
    invoke-direct {p0, v4}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 26
    iget-object v6, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    iget-object v6, v6, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    invoke-interface {v6, v2}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 27
    invoke-virtual {v6, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    if-eqz p2, :cond_7

    .line 28
    aput-object p1, v0, v3

    :cond_7
    return-object v2

    .line 29
    :cond_8
    new-instance p2, Lcom/hivemq/client/internal/util/collections/Index$Node;

    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-direct {p2, v1, v4, p1}, Lcom/hivemq/client/internal/util/collections/Index$Node;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    aput-object p2, v0, v3

    .line 30
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->added()V

    .line 31
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->addedNode()V

    return-object v5
.end method

.method private removed()V
    .locals 12

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->size:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->size:I

    .line 7
    iget v1, p0, Lcom/hivemq/client/internal/util/collections/Index;->nodeThreshold:I

    .line 9
    if-ge v0, v1, :cond_5

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

    .line 13
    array-length v1, v0

    .line 14
    iget-object v2, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 16
    iget v2, v2, Lcom/hivemq/client/internal/util/collections/Index$Spec;->minCapacity:I

    .line 18
    if-le v1, v2, :cond_5

    .line 20
    array-length v1, v0

    .line 21
    shr-int/lit8 v2, v1, 0x1

    .line 23
    new-array v3, v2, [Ljava/lang/Object;

    .line 25
    iget v4, p0, Lcom/hivemq/client/internal/util/collections/Index;->nodeCount:I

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
    const-class v10, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 53
    if-ne v9, v10, :cond_2

    .line 55
    check-cast v8, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 57
    :goto_1
    iget-object v7, v8, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 59
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    move-result-object v9

    .line 63
    if-ne v9, v10, :cond_1

    .line 65
    move-object v8, v7

    .line 66
    check-cast v8, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    new-instance v9, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 71
    iget-object v10, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 73
    iget-object v10, v10, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 75
    invoke-direct {p0, v7}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    move-result-object v11

    .line 79
    invoke-interface {v10, v11}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    move-result-object v10

    .line 83
    invoke-virtual {v10}, Ljava/lang/Object;->hashCode()I

    .line 86
    move-result v10

    .line 87
    invoke-direct {v9, v10, v7, v6}, Lcom/hivemq/client/internal/util/collections/Index$Node;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 90
    iput-object v9, v8, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 92
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 94
    goto :goto_3

    .line 95
    :cond_2
    new-instance v9, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 97
    iget-object v10, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 99
    iget-object v10, v10, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 101
    invoke-direct {p0, v8}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    move-result-object v11

    .line 105
    invoke-interface {v10, v11}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    move-result-object v10

    .line 109
    invoke-virtual {v10}, Ljava/lang/Object;->hashCode()I

    .line 112
    move-result v10

    .line 113
    invoke-direct {v9, v10, v8, v6}, Lcom/hivemq/client/internal/util/collections/Index$Node;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 116
    aput-object v9, v3, v7

    .line 118
    goto :goto_2

    .line 119
    :cond_3
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 121
    goto :goto_0

    .line 122
    :cond_4
    iput-object v3, p0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

    .line 124
    iput v4, p0, Lcom/hivemq/client/internal/util/collections/Index;->nodeCount:I

    .line 126
    invoke-direct {p0, v2}, Lcom/hivemq/client/internal/util/collections/Index;->calcThresholds(I)V

    .line 129
    :cond_5
    return-void
.end method

.method private removedNode()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->nodeCount:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->nodeCount:I

    .line 7
    return-void
.end method


# virtual methods
.method public any()Ljava/lang/Object;
    .locals 4
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_2

    .line 7
    aget-object v3, v0, v2

    .line 9
    if-eqz v3, :cond_1

    .line 11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    move-result-object v0

    .line 15
    const-class v1, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 17
    if-ne v0, v1, :cond_0

    .line 19
    check-cast v3, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 21
    iget-object v0, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 23
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :cond_0
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 38
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 41
    throw v0
.end method

.method public clear()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->size:I

    .line 3
    if-lez v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

    .line 7
    array-length v1, v0

    .line 8
    iget-object v2, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 10
    iget v2, v2, Lcom/hivemq/client/internal/util/collections/Index$Spec;->minCapacity:I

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
    iput-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

    .line 23
    :goto_0
    const/4 v0, 0x0

    .line 24
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->size:I

    .line 26
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->nodeCount:I

    .line 28
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 30
    iget v0, v0, Lcom/hivemq/client/internal/util/collections/Index$Spec;->minCapacity:I

    .line 32
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/Index;->calcThresholds(I)V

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
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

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
    const-class v5, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 17
    if-ne v4, v5, :cond_1

    .line 19
    check-cast v3, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 21
    :goto_1
    iget-object v4, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 23
    invoke-direct {p0, v4}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object v4

    .line 27
    invoke-interface {p1, v4}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 30
    iget-object v3, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 32
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    move-result-object v4

    .line 36
    if-ne v4, v5, :cond_0

    .line 38
    check-cast v3, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    move-result-object v3

    .line 45
    invoke-interface {p1, v3}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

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

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v1

    .line 7
    array-length v2, v0

    .line 8
    add-int/lit8 v2, v2, -0x1

    .line 10
    and-int/2addr v2, v1

    .line 11
    aget-object v0, v0, v2

    .line 13
    const/4 v2, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 16
    return-object v2

    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    move-result-object v3

    .line 21
    const-class v4, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 23
    if-ne v3, v4, :cond_4

    .line 25
    check-cast v0, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 27
    :goto_0
    iget v3, v0, Lcom/hivemq/client/internal/util/collections/Index$Node;->hash:I

    .line 29
    if-ne v3, v1, :cond_1

    .line 31
    iget-object v3, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 33
    iget-object v3, v3, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 35
    iget-object v5, v0, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 37
    invoke-direct {p0, v5}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object v5

    .line 41
    invoke-interface {v3, v5}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_1

    .line 51
    iget-object p1, v0, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 53
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :cond_1
    iget-object v0, v0, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 60
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    move-result-object v3

    .line 64
    if-ne v3, v4, :cond_2

    .line 66
    check-cast v0, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    move-result-object v0

    .line 73
    iget-object v1, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 75
    iget-object v1, v1, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 77
    invoke-interface {v1, v0}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_3

    .line 87
    return-object v0

    .line 88
    :cond_3
    return-object v2

    .line 89
    :cond_4
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    move-result-object v0

    .line 93
    iget-object v1, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 95
    iget-object v1, v1, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 97
    invoke-interface {v1, v0}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_5

    .line 107
    return-object v0

    .line 108
    :cond_5
    return-object v2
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
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/util/collections/Index;->put(Ljava/lang/Object;Z)Ljava/lang/Object;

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
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/util/collections/Index;->put(Ljava/lang/Object;Z)Ljava/lang/Object;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->table:[Ljava/lang/Object;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v1

    .line 7
    array-length v2, v0

    .line 8
    add-int/lit8 v2, v2, -0x1

    .line 10
    and-int/2addr v2, v1

    .line 11
    aget-object v3, v0, v2

    .line 13
    const/4 v4, 0x0

    .line 14
    if-nez v3, :cond_0

    .line 16
    return-object v4

    .line 17
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    move-result-object v5

    .line 21
    const-class v6, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 23
    if-ne v5, v6, :cond_7

    .line 25
    check-cast v3, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 27
    iget v5, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->hash:I

    .line 29
    if-ne v5, v1, :cond_1

    .line 31
    iget-object v5, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 33
    iget-object v5, v5, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 35
    iget-object v7, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 37
    invoke-direct {p0, v7}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object v7

    .line 41
    invoke-interface {v5, v7}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {v5, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_1

    .line 51
    iget-object p1, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 53
    aput-object p1, v0, v2

    .line 55
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->removedNode()V

    .line 58
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->removed()V

    .line 61
    iget-object p1, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 63
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    :cond_1
    iget-object v5, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 70
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    move-result-object v7

    .line 74
    if-eq v7, v6, :cond_3

    .line 76
    invoke-direct {p0, v5}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    move-result-object v1

    .line 80
    iget-object v5, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 82
    iget-object v5, v5, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 84
    invoke-interface {v5, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    move-result-object v5

    .line 88
    invoke-virtual {v5, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_2

    .line 94
    iget-object p1, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 96
    aput-object p1, v0, v2

    .line 98
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->removedNode()V

    .line 101
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->removed()V

    .line 104
    return-object v1

    .line 105
    :cond_2
    return-object v4

    .line 106
    :cond_3
    :goto_0
    move-object v0, v5

    .line 107
    check-cast v0, Lcom/hivemq/client/internal/util/collections/Index$Node;

    .line 109
    iget v2, v0, Lcom/hivemq/client/internal/util/collections/Index$Node;->hash:I

    .line 111
    if-ne v2, v1, :cond_4

    .line 113
    iget-object v2, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 115
    iget-object v2, v2, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 117
    iget-object v5, v0, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 119
    invoke-direct {p0, v5}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    move-result-object v5

    .line 123
    invoke-interface {v2, v5}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 130
    move-result v2

    .line 131
    if-eqz v2, :cond_4

    .line 133
    iget-object p1, v0, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 135
    iput-object p1, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 137
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->removedNode()V

    .line 140
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->removed()V

    .line 143
    iget-object p1, v0, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 145
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    move-result-object p1

    .line 149
    return-object p1

    .line 150
    :cond_4
    iget-object v5, v0, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 152
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    move-result-object v2

    .line 156
    if-eq v2, v6, :cond_6

    .line 158
    invoke-direct {p0, v5}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    move-result-object v1

    .line 162
    iget-object v2, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 164
    iget-object v2, v2, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 166
    invoke-interface {v2, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 173
    move-result p1

    .line 174
    if-eqz p1, :cond_5

    .line 176
    iget-object p1, v0, Lcom/hivemq/client/internal/util/collections/Index$Node;->value:Ljava/lang/Object;

    .line 178
    iput-object p1, v3, Lcom/hivemq/client/internal/util/collections/Index$Node;->next:Ljava/lang/Object;

    .line 180
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->removedNode()V

    .line 183
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->removed()V

    .line 186
    return-object v1

    .line 187
    :cond_5
    return-object v4

    .line 188
    :cond_6
    move-object v3, v0

    .line 189
    goto :goto_0

    .line 190
    :cond_7
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/util/collections/Index;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    move-result-object v1

    .line 194
    iget-object v3, p0, Lcom/hivemq/client/internal/util/collections/Index;->spec:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 196
    iget-object v3, v3, Lcom/hivemq/client/internal/util/collections/Index$Spec;->keyFunction:Ljava/util/function/Function;

    .line 198
    invoke-interface {v3, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    move-result-object v3

    .line 202
    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 205
    move-result p1

    .line 206
    if-eqz p1, :cond_8

    .line 208
    aput-object v4, v0, v2

    .line 210
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/Index;->removed()V

    .line 213
    return-object v1

    .line 214
    :cond_8
    return-object v4
.end method

.method public size()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/Index;->size:I

    .line 3
    return v0
.end method

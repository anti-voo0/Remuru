.class public Lcom/hivemq/client/internal/util/Ranges;
.super Ljava/lang/Object;
.source "Ranges.java"


# annotations
.annotation build Lcom/hivemq/client/internal/annotations/NotThreadSafe;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/util/Ranges$Range;
    }
.end annotation


# instance fields
.field private rootRange:Lcom/hivemq/client/internal/util/Ranges$Range;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(II)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/util/Ranges$Range;

    .line 6
    add-int/lit8 p2, p2, 0x1

    .line 8
    invoke-direct {v0, p1, p2}, Lcom/hivemq/client/internal/util/Ranges$Range;-><init>(II)V

    .line 11
    iput-object v0, p0, Lcom/hivemq/client/internal/util/Ranges;->rootRange:Lcom/hivemq/client/internal/util/Ranges$Range;

    .line 13
    return-void
.end method

.method private returnId(Lcom/hivemq/client/internal/util/Ranges$Range;I)Lcom/hivemq/client/internal/util/Ranges$Range;
    .locals 4
    .param p1    # Lcom/hivemq/client/internal/util/Ranges$Range;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 8
    iget-object v0, p1, Lcom/hivemq/client/internal/util/Ranges$Range;->next:Lcom/hivemq/client/internal/util/Ranges$Range;

    .line 9
    iget v1, p1, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    add-int/lit8 v1, v1, -0x1

    const/4 v2, 0x0

    if-ne p2, v1, :cond_0

    .line 10
    iput p2, p1, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    return-object v2

    .line 11
    :cond_0
    iget v1, p1, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    if-lt p2, v1, :cond_5

    .line 12
    const-string v3, "The id is greater than maxId. This must not happen and is a bug."

    if-ne p2, v1, :cond_3

    if-eqz v0, :cond_2

    add-int/lit8 v1, v1, 0x1

    .line 13
    iput v1, p1, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    .line 14
    iget p2, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    if-ne v1, p2, :cond_1

    .line 15
    iget p2, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    iput p2, p1, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    .line 16
    iget-object p2, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->next:Lcom/hivemq/client/internal/util/Ranges$Range;

    iput-object p2, p1, Lcom/hivemq/client/internal/util/Ranges$Range;->next:Lcom/hivemq/client/internal/util/Ranges$Range;

    :cond_1
    return-object v2

    .line 17
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    if-eqz v0, :cond_4

    return-object v0

    .line 18
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 19
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "The id was already returned. This must not happen and is a bug."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public getId()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/Ranges;->rootRange:Lcom/hivemq/client/internal/util/Ranges$Range;

    .line 3
    iget v1, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    .line 5
    iget v2, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    .line 7
    if-ne v1, v2, :cond_0

    .line 9
    const/4 v0, -0x1

    .line 10
    return v0

    .line 11
    :cond_0
    add-int/lit8 v3, v1, 0x1

    .line 13
    iput v3, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    .line 15
    if-ne v3, v2, :cond_1

    .line 17
    iget-object v0, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->next:Lcom/hivemq/client/internal/util/Ranges$Range;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iput-object v0, p0, Lcom/hivemq/client/internal/util/Ranges;->rootRange:Lcom/hivemq/client/internal/util/Ranges$Range;

    .line 23
    :cond_1
    return v1
.end method

.method public resize(I)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/Ranges;->rootRange:Lcom/hivemq/client/internal/util/Ranges$Range;

    .line 3
    :goto_0
    iget v1, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    .line 5
    const/4 v2, 0x0

    .line 6
    if-gt v1, p1, :cond_1

    .line 8
    iget-object v1, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->next:Lcom/hivemq/client/internal/util/Ranges$Range;

    .line 10
    if-nez v1, :cond_0

    .line 12
    add-int/lit8 p1, p1, 0x1

    .line 14
    iput p1, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    .line 16
    return v2

    .line 17
    :cond_0
    move-object v0, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget v1, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    .line 21
    add-int/lit8 p1, p1, 0x1

    .line 23
    sub-int/2addr v1, p1

    .line 24
    if-gez v1, :cond_2

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    move v2, v1

    .line 28
    :goto_1
    iget-object v1, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->next:Lcom/hivemq/client/internal/util/Ranges$Range;

    .line 30
    if-eqz v1, :cond_3

    .line 32
    iget v3, v1, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    .line 34
    iget v0, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    .line 36
    sub-int/2addr v3, v0

    .line 37
    add-int/2addr v2, v3

    .line 38
    move-object v0, v1

    .line 39
    goto :goto_1

    .line 40
    :cond_3
    if-nez v2, :cond_4

    .line 42
    iput p1, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    .line 44
    :cond_4
    return v2
.end method

.method public returnId(I)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/Ranges;->rootRange:Lcom/hivemq/client/internal/util/Ranges$Range;

    .line 2
    iget v1, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    add-int/lit8 v1, v1, -0x1

    if-ge p1, v1, :cond_0

    .line 3
    new-instance v1, Lcom/hivemq/client/internal/util/Ranges$Range;

    add-int/lit8 v2, p1, 0x1

    invoke-direct {v1, p1, v2, v0}, Lcom/hivemq/client/internal/util/Ranges$Range;-><init>(IILcom/hivemq/client/internal/util/Ranges$Range;)V

    iput-object v1, p0, Lcom/hivemq/client/internal/util/Ranges;->rootRange:Lcom/hivemq/client/internal/util/Ranges$Range;

    return-void

    .line 4
    :cond_0
    invoke-direct {p0, v0, p1}, Lcom/hivemq/client/internal/util/Ranges;->returnId(Lcom/hivemq/client/internal/util/Ranges$Range;I)Lcom/hivemq/client/internal/util/Ranges$Range;

    move-result-object v1

    :goto_0
    move-object v4, v1

    move-object v1, v0

    move-object v0, v4

    if-eqz v0, :cond_2

    .line 5
    iget v2, v0, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    add-int/lit8 v2, v2, -0x1

    if-ge p1, v2, :cond_1

    .line 6
    new-instance v2, Lcom/hivemq/client/internal/util/Ranges$Range;

    add-int/lit8 v3, p1, 0x1

    invoke-direct {v2, p1, v3, v0}, Lcom/hivemq/client/internal/util/Ranges$Range;-><init>(IILcom/hivemq/client/internal/util/Ranges$Range;)V

    iput-object v2, v1, Lcom/hivemq/client/internal/util/Ranges$Range;->next:Lcom/hivemq/client/internal/util/Ranges$Range;

    return-void

    .line 7
    :cond_1
    invoke-direct {p0, v0, p1}, Lcom/hivemq/client/internal/util/Ranges;->returnId(Lcom/hivemq/client/internal/util/Ranges$Range;I)Lcom/hivemq/client/internal/util/Ranges$Range;

    move-result-object v1

    goto :goto_0

    :cond_2
    return-void
.end method

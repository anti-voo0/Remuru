.class public final Lcom/google/common/primitives/i$c;
.super Ljava/lang/Object;
.source "ImmutableDoubleArray.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/primitives/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private a:[D

.field private b:I


# direct methods
.method constructor <init>(I)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "initialCapacity"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 7
    new-array p1, p1, [D

    .line 9
    iput-object p1, p0, Lcom/google/common/primitives/i$c;->a:[D

    .line 11
    return-void
.end method

.method private g(I)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "numberToAdd"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    iget-object p1, p0, Lcom/google/common/primitives/i$c;->a:[D

    .line 6
    array-length v1, p1

    .line 7
    if-le v0, v1, :cond_0

    .line 9
    array-length v1, p1

    .line 10
    invoke-static {v1, v0}, Lcom/google/common/primitives/i$c;->h(II)I

    .line 13
    move-result v0

    .line 14
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/google/common/primitives/i$c;->a:[D

    .line 20
    :cond_0
    return-void
.end method

.method private static h(II)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "oldCapacity",
            "minCapacity"
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_2

    .line 3
    shr-int/lit8 v0, p0, 0x1

    .line 5
    add-int/2addr p0, v0

    .line 6
    add-int/lit8 p0, p0, 0x1

    .line 8
    if-ge p0, p1, :cond_0

    .line 10
    add-int/lit8 p1, p1, -0x1

    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 15
    move-result p0

    .line 16
    shl-int/lit8 p0, p0, 0x1

    .line 18
    :cond_0
    if-gez p0, :cond_1

    .line 20
    const p0, 0x7fffffff

    .line 23
    :cond_1
    return p0

    .line 24
    :cond_2
    new-instance p0, Ljava/lang/AssertionError;

    .line 26
    const-string p1, "cannot store more than MAX_VALUE elements"

    .line 28
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 31
    throw p0
.end method


# virtual methods
.method public a(D)Lcom/google/common/primitives/i$c;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/common/primitives/i$c;->g(I)V

    .line 5
    iget-object v1, p0, Lcom/google/common/primitives/i$c;->a:[D

    .line 7
    iget v2, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 9
    aput-wide p1, v1, v2

    .line 11
    add-int/2addr v2, v0

    .line 12
    iput v2, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 14
    return-object p0
.end method

.method public b(Lcom/google/common/primitives/i;)Lcom/google/common/primitives/i$c;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "values"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/common/primitives/i;->r()I

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Lcom/google/common/primitives/i$c;->g(I)V

    .line 8
    invoke-static {p1}, Lcom/google/common/primitives/i;->a(Lcom/google/common/primitives/i;)[D

    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1}, Lcom/google/common/primitives/i;->b(Lcom/google/common/primitives/i;)I

    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lcom/google/common/primitives/i$c;->a:[D

    .line 18
    iget v3, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 20
    invoke-virtual {p1}, Lcom/google/common/primitives/i;->r()I

    .line 23
    move-result v4

    .line 24
    invoke-static {v0, v1, v2, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 27
    iget v0, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 29
    invoke-virtual {p1}, Lcom/google/common/primitives/i;->r()I

    .line 32
    move-result p1

    .line 33
    add-int/2addr p1, v0

    .line 34
    iput p1, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 36
    return-object p0
.end method

.method public c(Ljava/lang/Iterable;)Lcom/google/common/primitives/i$c;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "values"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Double;",
            ">;)",
            "Lcom/google/common/primitives/i$c;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Ljava/util/Collection;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Ljava/util/Collection;

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/common/primitives/i$c;->d(Ljava/util/Collection;)Lcom/google/common/primitives/i$c;

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Double;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 30
    move-result-wide v0

    .line 31
    invoke-virtual {p0, v0, v1}, Lcom/google/common/primitives/i$c;->a(D)Lcom/google/common/primitives/i$c;

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-object p0
.end method

.method public d(Ljava/util/Collection;)Lcom/google/common/primitives/i$c;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "values"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/Double;",
            ">;)",
            "Lcom/google/common/primitives/i$c;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Lcom/google/common/primitives/i$c;->g(I)V

    .line 8
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object p1

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Double;

    .line 24
    iget-object v1, p0, Lcom/google/common/primitives/i$c;->a:[D

    .line 26
    iget v2, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 28
    add-int/lit8 v3, v2, 0x1

    .line 30
    iput v3, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 32
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 35
    move-result-wide v3

    .line 36
    aput-wide v3, v1, v2

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-object p0
.end method

.method public e([D)Lcom/google/common/primitives/i$c;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "values"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/common/primitives/i$c;->g(I)V

    .line 5
    iget-object v0, p0, Lcom/google/common/primitives/i$c;->a:[D

    .line 7
    iget v1, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 9
    array-length v2, p1

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {p1, v3, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 14
    iget v0, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 16
    array-length p1, p1

    .line 17
    add-int/2addr v0, p1

    .line 18
    iput v0, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 20
    return-object p0
.end method

.method public f()Lcom/google/common/primitives/i;
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Lcom/google/common/primitives/i$c;->b:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Lcom/google/common/primitives/i;->c()Lcom/google/common/primitives/i;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v1, Lcom/google/common/primitives/i;

    .line 12
    iget-object v2, p0, Lcom/google/common/primitives/i$c;->a:[D

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-direct {v1, v2, v3, v0, v4}, Lcom/google/common/primitives/i;-><init>([DIILcom/google/common/primitives/i$a;)V

    .line 19
    return-object v1
.end method

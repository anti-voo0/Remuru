.class public final Landroidx/media3/common/util/j;
.super Ljava/lang/Object;
.source "CircularIntArray.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field private a:[I

.field private b:I

.field private c:I

.field private d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x7

    .line 5
    iput v0, p0, Landroidx/media3/common/util/j;->d:I

    .line 7
    const/16 v0, 0x8

    .line 9
    new-array v0, v0, [I

    .line 11
    iput-object v0, p0, Landroidx/media3/common/util/j;->a:[I

    .line 13
    return-void
.end method

.method private c()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/j;->a:[I

    .line 3
    array-length v1, v0

    .line 4
    iget v2, p0, Landroidx/media3/common/util/j;->b:I

    .line 6
    sub-int v3, v1, v2

    .line 8
    shl-int/lit8 v4, v1, 0x1

    .line 10
    new-array v5, v4, [I

    .line 12
    const/4 v6, 0x0

    .line 13
    invoke-static {v0, v2, v5, v6, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 16
    iget-object v0, p0, Landroidx/media3/common/util/j;->a:[I

    .line 18
    iget v2, p0, Landroidx/media3/common/util/j;->b:I

    .line 20
    invoke-static {v0, v6, v5, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 23
    iput-object v5, p0, Landroidx/media3/common/util/j;->a:[I

    .line 25
    iput v6, p0, Landroidx/media3/common/util/j;->b:I

    .line 27
    iput v1, p0, Landroidx/media3/common/util/j;->c:I

    .line 29
    add-int/lit8 v4, v4, -0x1

    .line 31
    iput v4, p0, Landroidx/media3/common/util/j;->d:I

    .line 33
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/j;->a:[I

    .line 3
    iget v1, p0, Landroidx/media3/common/util/j;->c:I

    .line 5
    aput p1, v0, v1

    .line 7
    add-int/lit8 v1, v1, 0x1

    .line 9
    iget p1, p0, Landroidx/media3/common/util/j;->d:I

    .line 11
    and-int/2addr p1, v1

    .line 12
    iput p1, p0, Landroidx/media3/common/util/j;->c:I

    .line 14
    iget v0, p0, Landroidx/media3/common/util/j;->b:I

    .line 16
    if-ne p1, v0, :cond_0

    .line 18
    invoke-direct {p0}, Landroidx/media3/common/util/j;->c()V

    .line 21
    :cond_0
    return-void
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/j;->b:I

    .line 3
    iput v0, p0, Landroidx/media3/common/util/j;->c:I

    .line 5
    return-void
.end method

.method public d()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/j;->b:I

    .line 3
    iget v1, p0, Landroidx/media3/common/util/j;->c:I

    .line 5
    if-ne v0, v1, :cond_0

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

.method public e()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/j;->b:I

    .line 3
    iget v1, p0, Landroidx/media3/common/util/j;->c:I

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/media3/common/util/j;->a:[I

    .line 9
    aget v1, v1, v0

    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 13
    iget v2, p0, Landroidx/media3/common/util/j;->d:I

    .line 15
    and-int/2addr v0, v2

    .line 16
    iput v0, p0, Landroidx/media3/common/util/j;->b:I

    .line 18
    return v1

    .line 19
    :cond_0
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 21
    invoke-direct {v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 24
    throw v0
.end method

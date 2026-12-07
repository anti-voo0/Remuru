.class public final Landroidx/media3/common/util/d0;
.super Ljava/lang/Object;
.source "LongArray.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final c:I = 0x20


# instance fields
.field private a:I

.field private b:[J


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/16 v0, 0x20

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/common/util/d0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-array p1, p1, [J

    iput-object p1, p0, Landroidx/media3/common/util/d0;->b:[J

    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/d0;->a:I

    .line 3
    iget-object v1, p0, Landroidx/media3/common/util/d0;->b:[J

    .line 5
    array-length v2, v1

    .line 6
    if-ne v0, v2, :cond_0

    .line 8
    mul-int/lit8 v0, v0, 0x2

    .line 10
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Landroidx/media3/common/util/d0;->b:[J

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/util/d0;->b:[J

    .line 18
    iget v1, p0, Landroidx/media3/common/util/d0;->a:I

    .line 20
    add-int/lit8 v2, v1, 0x1

    .line 22
    iput v2, p0, Landroidx/media3/common/util/d0;->a:I

    .line 24
    aput-wide p1, v0, v1

    .line 26
    return-void
.end method

.method public b([J)V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/d0;->a:I

    .line 3
    array-length v1, p1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iget-object v1, p0, Landroidx/media3/common/util/d0;->b:[J

    .line 7
    array-length v2, v1

    .line 8
    if-le v0, v2, :cond_0

    .line 10
    array-length v2, v1

    .line 11
    mul-int/lit8 v2, v2, 0x2

    .line 13
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 16
    move-result v2

    .line 17
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 20
    move-result-object v1

    .line 21
    iput-object v1, p0, Landroidx/media3/common/util/d0;->b:[J

    .line 23
    :cond_0
    iget-object v1, p0, Landroidx/media3/common/util/d0;->b:[J

    .line 25
    iget v2, p0, Landroidx/media3/common/util/d0;->a:I

    .line 27
    array-length v3, p1

    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-static {p1, v4, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 32
    iput v0, p0, Landroidx/media3/common/util/d0;->a:I

    .line 34
    return-void
.end method

.method public c(I)J
    .locals 3

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    iget v0, p0, Landroidx/media3/common/util/d0;->a:I

    .line 5
    if-ge p1, v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/common/util/d0;->b:[J

    .line 9
    aget-wide v1, v0, p1

    .line 11
    return-wide v1

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 14
    const-string v1, "Invalid index "

    .line 16
    const-string v2, ", size is "

    .line 18
    invoke-static {v1, p1, v2}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    move-result-object p1

    .line 22
    iget v1, p0, Landroidx/media3/common/util/d0;->a:I

    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 34
    throw v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/d0;->a:I

    .line 3
    return v0
.end method

.method public e()[J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/d0;->b:[J

    .line 3
    iget v1, p0, Landroidx/media3/common/util/d0;->a:I

    .line 5
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.class final Landroidx/media3/exoplayer/source/b0;
.super Ljava/lang/Object;
.source "IcyDataSource.java"

# interfaces
.implements Landroidx/media3/datasource/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/b0$a;
    }
.end annotation


# instance fields
.field private final b:Landroidx/media3/datasource/o;

.field private final c:I

.field private final d:Landroidx/media3/exoplayer/source/b0$a;

.field private final e:[B

.field private f:I


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/o;ILandroidx/media3/exoplayer/source/b0$a;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    if-lez p2, :cond_0

    .line 7
    move v1, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/source/b0;->b:Landroidx/media3/datasource/o;

    .line 15
    iput p2, p0, Landroidx/media3/exoplayer/source/b0;->c:I

    .line 17
    iput-object p3, p0, Landroidx/media3/exoplayer/source/b0;->d:Landroidx/media3/exoplayer/source/b0$a;

    .line 19
    new-array p1, v0, [B

    .line 21
    iput-object p1, p0, Landroidx/media3/exoplayer/source/b0;->e:[B

    .line 23
    iput p2, p0, Landroidx/media3/exoplayer/source/b0;->f:I

    .line 25
    return-void
.end method

.method private u()Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b0;->b:Landroidx/media3/datasource/o;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/b0;->e:[B

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-interface {v0, v1, v2, v3}, Landroidx/media3/common/b0;->read([BII)I

    .line 10
    move-result v0

    .line 11
    const/4 v1, -0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b0;->e:[B

    .line 17
    aget-byte v0, v0, v2

    .line 19
    and-int/lit16 v0, v0, 0xff

    .line 21
    shl-int/lit8 v0, v0, 0x4

    .line 23
    if-nez v0, :cond_1

    .line 25
    goto :goto_3

    .line 26
    :cond_1
    new-array v4, v0, [B

    .line 28
    move v5, v0

    .line 29
    move v6, v2

    .line 30
    :goto_0
    if-lez v5, :cond_3

    .line 32
    iget-object v7, p0, Landroidx/media3/exoplayer/source/b0;->b:Landroidx/media3/datasource/o;

    .line 34
    invoke-interface {v7, v4, v6, v5}, Landroidx/media3/common/b0;->read([BII)I

    .line 37
    move-result v7

    .line 38
    if-ne v7, v1, :cond_2

    .line 40
    :goto_1
    return v2

    .line 41
    :cond_2
    add-int/2addr v6, v7

    .line 42
    sub-int/2addr v5, v7

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    :goto_2
    if-lez v0, :cond_4

    .line 46
    add-int/lit8 v1, v0, -0x1

    .line 48
    aget-byte v1, v4, v1

    .line 50
    if-nez v1, :cond_4

    .line 52
    add-int/lit8 v0, v0, -0x1

    .line 54
    goto :goto_2

    .line 55
    :cond_4
    if-lez v0, :cond_5

    .line 57
    iget-object v1, p0, Landroidx/media3/exoplayer/source/b0;->d:Landroidx/media3/exoplayer/source/b0$a;

    .line 59
    new-instance v2, Landroidx/media3/common/util/s0;

    .line 61
    invoke-direct {v2, v4, v0}, Landroidx/media3/common/util/s0;-><init>([BI)V

    .line 64
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/source/b0$a;->b(Landroidx/media3/common/util/s0;)V

    .line 67
    :cond_5
    :goto_3
    return v3
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/v;)J
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public b()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b0;->b:Landroidx/media3/datasource/o;

    .line 3
    invoke-interface {v0}, Landroidx/media3/datasource/o;->b()Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public close()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw v0
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b0;->b:Landroidx/media3/datasource/o;

    .line 3
    invoke-interface {v0}, Landroidx/media3/datasource/o;->getUri()Landroid/net/Uri;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k(Landroidx/media3/datasource/m1;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b0;->b:Landroidx/media3/datasource/o;

    .line 6
    invoke-interface {v0, p1}, Landroidx/media3/datasource/o;->k(Landroidx/media3/datasource/m1;)V

    .line 9
    return-void
.end method

.method public read([BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/b0;->f:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-nez v0, :cond_1

    .line 6
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/b0;->u()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget v0, p0, Landroidx/media3/exoplayer/source/b0;->c:I

    .line 14
    iput v0, p0, Landroidx/media3/exoplayer/source/b0;->f:I

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return v1

    .line 18
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/b0;->b:Landroidx/media3/datasource/o;

    .line 20
    iget v2, p0, Landroidx/media3/exoplayer/source/b0;->f:I

    .line 22
    invoke-static {v2, p3}, Ljava/lang/Math;->min(II)I

    .line 25
    move-result p3

    .line 26
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/b0;->read([BII)I

    .line 29
    move-result p1

    .line 30
    if-eq p1, v1, :cond_2

    .line 32
    iget p2, p0, Landroidx/media3/exoplayer/source/b0;->f:I

    .line 34
    sub-int/2addr p2, p1

    .line 35
    iput p2, p0, Landroidx/media3/exoplayer/source/b0;->f:I

    .line 37
    :cond_2
    return p1
.end method

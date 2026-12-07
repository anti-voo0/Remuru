.class public final Landroidx/media3/datasource/a;
.super Ljava/lang/Object;
.source "AesCipherDataSink.java"

# interfaces
.implements Landroidx/media3/datasource/n;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/datasource/n;

.field private final b:[B

.field private final c:[B
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Landroidx/media3/datasource/c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>([BLandroidx/media3/datasource/n;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/datasource/a;-><init>([BLandroidx/media3/datasource/n;[B)V

    return-void
.end method

.method public constructor <init>([BLandroidx/media3/datasource/n;[B)V
    .locals 0
    .param p3    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Landroidx/media3/datasource/a;->a:Landroidx/media3/datasource/n;

    .line 4
    iput-object p1, p0, Landroidx/media3/datasource/a;->b:[B

    .line 5
    iput-object p3, p0, Landroidx/media3/datasource/a;->c:[B

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/v;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/a;->a:Landroidx/media3/datasource/n;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/datasource/n;->a(Landroidx/media3/datasource/v;)V

    .line 6
    new-instance v1, Landroidx/media3/datasource/c;

    .line 8
    iget-object v3, p0, Landroidx/media3/datasource/a;->b:[B

    .line 10
    iget-object v4, p1, Landroidx/media3/datasource/v;->i:Ljava/lang/String;

    .line 12
    iget-wide v5, p1, Landroidx/media3/datasource/v;->b:J

    .line 14
    iget-wide v7, p1, Landroidx/media3/datasource/v;->g:J

    .line 16
    add-long/2addr v5, v7

    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-direct/range {v1 .. v6}, Landroidx/media3/datasource/c;-><init>(I[BLjava/lang/String;J)V

    .line 21
    iput-object v1, p0, Landroidx/media3/datasource/a;->d:Landroidx/media3/datasource/c;

    .line 23
    return-void
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/datasource/a;->d:Landroidx/media3/datasource/c;

    .line 4
    iget-object v0, p0, Landroidx/media3/datasource/a;->a:Landroidx/media3/datasource/n;

    .line 6
    invoke-interface {v0}, Landroidx/media3/datasource/n;->close()V

    .line 9
    return-void
.end method

.method public write([BII)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/a;->c:[B

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/datasource/a;->d:Landroidx/media3/datasource/c;

    .line 7
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-object v4, p1

    .line 11
    move v5, p2

    .line 12
    move-object v1, p1

    .line 13
    move v2, p2

    .line 14
    move v3, p3

    .line 15
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/datasource/c;->d([BII[BI)V

    .line 18
    iget-object v0, p0, Landroidx/media3/datasource/a;->a:Landroidx/media3/datasource/n;

    .line 20
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/datasource/n;->write([BII)V

    .line 23
    return-void

    .line 24
    :cond_0
    move v3, p3

    .line 25
    const/4 v0, 0x0

    .line 26
    move v4, v0

    .line 27
    :goto_0
    if-ge v4, v3, :cond_1

    .line 29
    sub-int v5, v3, v4

    .line 31
    iget-object v6, p0, Landroidx/media3/datasource/a;->c:[B

    .line 33
    array-length v6, v6

    .line 34
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 37
    move-result v9

    .line 38
    iget-object v6, p0, Landroidx/media3/datasource/a;->d:Landroidx/media3/datasource/c;

    .line 40
    invoke-static {v6}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    add-int v8, p2, v4

    .line 45
    iget-object v10, p0, Landroidx/media3/datasource/a;->c:[B

    .line 47
    const/4 v11, 0x0

    .line 48
    move-object v7, p1

    .line 49
    invoke-virtual/range {v6 .. v11}, Landroidx/media3/datasource/c;->d([BII[BI)V

    .line 52
    iget-object v1, p0, Landroidx/media3/datasource/a;->a:Landroidx/media3/datasource/n;

    .line 54
    iget-object v5, p0, Landroidx/media3/datasource/a;->c:[B

    .line 56
    invoke-interface {v1, v5, v0, v9}, Landroidx/media3/datasource/n;->write([BII)V

    .line 59
    add-int/2addr v4, v9

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    return-void
.end method

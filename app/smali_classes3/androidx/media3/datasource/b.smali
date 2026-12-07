.class public final Landroidx/media3/datasource/b;
.super Ljava/lang/Object;
.source "AesCipherDataSource.java"

# interfaces
.implements Landroidx/media3/datasource/o;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final b:Landroidx/media3/datasource/o;

.field private final c:[B

.field private d:Landroidx/media3/datasource/c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>([BLandroidx/media3/datasource/o;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/media3/datasource/b;->b:Landroidx/media3/datasource/o;

    .line 6
    iput-object p1, p0, Landroidx/media3/datasource/b;->c:[B

    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/v;)J
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/b;->b:Landroidx/media3/datasource/o;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/datasource/o;->a(Landroidx/media3/datasource/v;)J

    .line 6
    move-result-wide v0

    .line 7
    new-instance v2, Landroidx/media3/datasource/c;

    .line 9
    iget-object v4, p0, Landroidx/media3/datasource/b;->c:[B

    .line 11
    iget-object v5, p1, Landroidx/media3/datasource/v;->i:Ljava/lang/String;

    .line 13
    iget-wide v6, p1, Landroidx/media3/datasource/v;->b:J

    .line 15
    iget-wide v8, p1, Landroidx/media3/datasource/v;->g:J

    .line 17
    add-long/2addr v6, v8

    .line 18
    const/4 v3, 0x2

    .line 19
    invoke-direct/range {v2 .. v7}, Landroidx/media3/datasource/c;-><init>(I[BLjava/lang/String;J)V

    .line 22
    iput-object v2, p0, Landroidx/media3/datasource/b;->d:Landroidx/media3/datasource/c;

    .line 24
    return-wide v0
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
    iget-object v0, p0, Landroidx/media3/datasource/b;->b:Landroidx/media3/datasource/o;

    .line 3
    invoke-interface {v0}, Landroidx/media3/datasource/o;->b()Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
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
    iput-object v0, p0, Landroidx/media3/datasource/b;->d:Landroidx/media3/datasource/c;

    .line 4
    iget-object v0, p0, Landroidx/media3/datasource/b;->b:Landroidx/media3/datasource/o;

    .line 6
    invoke-interface {v0}, Landroidx/media3/datasource/o;->close()V

    .line 9
    return-void
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/b;->b:Landroidx/media3/datasource/o;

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
    iget-object v0, p0, Landroidx/media3/datasource/b;->b:Landroidx/media3/datasource/o;

    .line 6
    invoke-interface {v0, p1}, Landroidx/media3/datasource/o;->k(Landroidx/media3/datasource/m1;)V

    .line 9
    return-void
.end method

.method public read([BII)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object v0, p0, Landroidx/media3/datasource/b;->b:Landroidx/media3/datasource/o;

    .line 7
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/b0;->read([BII)I

    .line 10
    move-result v4

    .line 11
    const/4 p3, -0x1

    .line 12
    if-ne v4, p3, :cond_1

    .line 14
    return p3

    .line 15
    :cond_1
    iget-object v1, p0, Landroidx/media3/datasource/b;->d:Landroidx/media3/datasource/c;

    .line 17
    invoke-static {v1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-object v5, p1

    .line 21
    move v6, p2

    .line 22
    move-object v2, p1

    .line 23
    move v3, p2

    .line 24
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/datasource/c;->d([BII[BI)V

    .line 27
    return v4
.end method

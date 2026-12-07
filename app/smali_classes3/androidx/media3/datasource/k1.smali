.class public final Landroidx/media3/datasource/k1;
.super Ljava/lang/Object;
.source "StatsDataSource.java"

# interfaces
.implements Landroidx/media3/datasource/o;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final b:Landroidx/media3/datasource/o;

.field private c:J

.field private d:Landroid/net/Uri;

.field private e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/o;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p1, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

    .line 9
    sget-object p1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 11
    iput-object p1, p0, Landroidx/media3/datasource/k1;->d:Landroid/net/Uri;

    .line 13
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 15
    iput-object p1, p0, Landroidx/media3/datasource/k1;->e:Ljava/util/Map;

    .line 17
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/v;)J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 3
    iput-object v0, p0, Landroidx/media3/datasource/k1;->d:Landroid/net/Uri;

    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 7
    iput-object v0, p0, Landroidx/media3/datasource/k1;->e:Ljava/util/Map;

    .line 9
    :try_start_0
    iget-object v0, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

    .line 11
    invoke-interface {v0, p1}, Landroidx/media3/datasource/o;->a(Landroidx/media3/datasource/v;)J

    .line 14
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    iget-object p1, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

    .line 17
    invoke-interface {p1}, Landroidx/media3/datasource/o;->getUri()Landroid/net/Uri;

    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 23
    iput-object p1, p0, Landroidx/media3/datasource/k1;->d:Landroid/net/Uri;

    .line 25
    :cond_0
    iget-object p1, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

    .line 27
    invoke-interface {p1}, Landroidx/media3/datasource/o;->b()Ljava/util/Map;

    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Landroidx/media3/datasource/k1;->e:Ljava/util/Map;

    .line 33
    return-wide v0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    iget-object v0, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

    .line 37
    invoke-interface {v0}, Landroidx/media3/datasource/o;->getUri()Landroid/net/Uri;

    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_1

    .line 43
    iput-object v0, p0, Landroidx/media3/datasource/k1;->d:Landroid/net/Uri;

    .line 45
    :cond_1
    iget-object v0, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

    .line 47
    invoke-interface {v0}, Landroidx/media3/datasource/o;->b()Ljava/util/Map;

    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Landroidx/media3/datasource/k1;->e:Ljava/util/Map;

    .line 53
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
    iget-object v0, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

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
    iget-object v0, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

    .line 3
    invoke-interface {v0}, Landroidx/media3/datasource/o;->close()V

    .line 6
    return-void
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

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
    iget-object v0, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

    .line 6
    invoke-interface {v0, p1}, Landroidx/media3/datasource/o;->k(Landroidx/media3/datasource/m1;)V

    .line 9
    return-void
.end method

.method public read([BII)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/k1;->b:Landroidx/media3/datasource/o;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/b0;->read([BII)I

    .line 6
    move-result p1

    .line 7
    const/4 p2, -0x1

    .line 8
    if-eq p1, p2, :cond_0

    .line 10
    iget-wide p2, p0, Landroidx/media3/datasource/k1;->c:J

    .line 12
    int-to-long v0, p1

    .line 13
    add-long/2addr p2, v0

    .line 14
    iput-wide p2, p0, Landroidx/media3/datasource/k1;->c:J

    .line 16
    :cond_0
    return p1
.end method

.method public u()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/datasource/k1;->c:J

    .line 3
    return-wide v0
.end method

.method public v()Landroid/net/Uri;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/k1;->d:Landroid/net/Uri;

    .line 3
    return-object v0
.end method

.method public w()Ljava/util/Map;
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
    iget-object v0, p0, Landroidx/media3/datasource/k1;->e:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method public x()V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/datasource/k1;->c:J

    .line 5
    return-void
.end method

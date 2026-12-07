.class public final Landroidx/media3/exoplayer/upstream/contentsteering/a;
.super Ljava/lang/Object;
.source "SteeringManifest.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/upstream/contentsteering/a$b;,
        Landroidx/media3/exoplayer/upstream/contentsteering/a$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:J

.field public final c:Landroid/net/Uri;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final d:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/exoplayer/upstream/contentsteering/a$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IJLandroid/net/Uri;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .param p4    # Landroid/net/Uri;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Landroid/net/Uri;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/upstream/contentsteering/a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->a:I

    .line 6
    iput-wide p2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->b:J

    .line 8
    iput-object p4, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->c:Landroid/net/Uri;

    .line 10
    invoke-static {p5}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->d:Lcom/google/common/collect/k6;

    .line 16
    invoke-static {p6}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->e:Lcom/google/common/collect/k6;

    .line 22
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 13
    iget v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->a:I

    .line 15
    iget v3, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a;->a:I

    .line 17
    if-ne v1, v3, :cond_2

    .line 19
    iget-wide v3, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->b:J

    .line 21
    iget-wide v5, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a;->b:J

    .line 23
    cmp-long v1, v3, v5

    .line 25
    if-nez v1, :cond_2

    .line 27
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->c:Landroid/net/Uri;

    .line 29
    iget-object v3, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a;->c:Landroid/net/Uri;

    .line 31
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 37
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->d:Lcom/google/common/collect/k6;

    .line 39
    iget-object v3, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a;->d:Lcom/google/common/collect/k6;

    .line 41
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 47
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->e:Lcom/google/common/collect/k6;

    .line 49
    iget-object p1, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a;->e:Lcom/google/common/collect/k6;

    .line 51
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_2

    .line 57
    return v0

    .line 58
    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v0

    .line 7
    iget-wide v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->b:J

    .line 9
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->c:Landroid/net/Uri;

    .line 15
    iget-object v3, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->d:Lcom/google/common/collect/k6;

    .line 17
    iget-object v4, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->e:Lcom/google/common/collect/k6;

    .line 19
    filled-new-array {v0, v1, v2, v3, v4}, [Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 26
    move-result v0

    .line 27
    return v0
.end method

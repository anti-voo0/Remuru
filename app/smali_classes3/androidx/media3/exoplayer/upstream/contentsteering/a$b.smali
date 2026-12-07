.class public final Landroidx/media3/exoplayer/upstream/contentsteering/a$b;
.super Ljava/lang/Object;
.source "SteeringManifest.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/upstream/contentsteering/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final b:Lcom/google/common/collect/m6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/m6<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lcom/google/common/collect/m6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/m6<",
            "Ljava/lang/String;",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lcom/google/common/collect/m6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/m6<",
            "Ljava/lang/String;",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/net/Uri;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/net/Uri;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->a:Ljava/lang/String;

    .line 6
    invoke-static {p2}, Lcom/google/common/collect/m6;->h(Ljava/util/Map;)Lcom/google/common/collect/m6;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->b:Lcom/google/common/collect/m6;

    .line 12
    invoke-static {p3}, Lcom/google/common/collect/m6;->h(Ljava/util/Map;)Lcom/google/common/collect/m6;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->c:Lcom/google/common/collect/m6;

    .line 18
    invoke-static {p4}, Lcom/google/common/collect/m6;->h(Ljava/util/Map;)Lcom/google/common/collect/m6;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->d:Lcom/google/common/collect/m6;

    .line 24
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4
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
    instance-of v1, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;

    .line 13
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->a:Ljava/lang/String;

    .line 15
    iget-object v3, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->a:Ljava/lang/String;

    .line 17
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->b:Lcom/google/common/collect/m6;

    .line 25
    iget-object v3, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->b:Lcom/google/common/collect/m6;

    .line 27
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->c:Lcom/google/common/collect/m6;

    .line 35
    iget-object v3, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->c:Lcom/google/common/collect/m6;

    .line 37
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 43
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->d:Lcom/google/common/collect/m6;

    .line 45
    iget-object p1, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->d:Lcom/google/common/collect/m6;

    .line 47
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_2

    .line 53
    return v0

    .line 54
    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->b:Lcom/google/common/collect/m6;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->c:Lcom/google/common/collect/m6;

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;->d:Lcom/google/common/collect/m6;

    .line 9
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 16
    move-result v0

    .line 17
    return v0
.end method

.class public final Landroidx/media3/exoplayer/drm/j;
.super Ljava/lang/Object;
.source "DefaultDrmSessionManagerProvider.java"

# interfaces
.implements Landroidx/media3/exoplayer/drm/t;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;

.field private b:Landroidx/media3/common/z0$f;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field

.field private c:Landroidx/media3/exoplayer/drm/r;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field

.field private d:Landroidx/media3/datasource/o$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:Landroidx/media3/exoplayer/upstream/m;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/j;->a:Ljava/lang/Object;

    .line 11
    return-void
.end method

.method private b(Landroidx/media3/common/z0$f;)Landroidx/media3/exoplayer/drm/r;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/j;->d:Landroidx/media3/datasource/o$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Landroidx/media3/datasource/z$b;

    .line 8
    invoke-direct {v0}, Landroidx/media3/datasource/z$b;-><init>()V

    .line 11
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/j;->e:Ljava/lang/String;

    .line 13
    invoke-virtual {v0, v1}, Landroidx/media3/datasource/z$b;->l(Ljava/lang/String;)Landroidx/media3/datasource/z$b;

    .line 16
    :goto_0
    new-instance v1, Landroidx/media3/exoplayer/drm/m0;

    .line 18
    iget-object v2, p1, Landroidx/media3/common/z0$f;->c:Landroid/net/Uri;

    .line 20
    if-nez v2, :cond_1

    .line 22
    const/4 v2, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 27
    move-result-object v2

    .line 28
    :goto_1
    iget-boolean v3, p1, Landroidx/media3/common/z0$f;->h:Z

    .line 30
    invoke-direct {v1, v2, v3, v0}, Landroidx/media3/exoplayer/drm/m0;-><init>(Ljava/lang/String;ZLandroidx/media3/datasource/o$a;)V

    .line 33
    iget-object v0, p1, Landroidx/media3/common/z0$f;->e:Lcom/google/common/collect/m6;

    .line 35
    invoke-virtual {v0}, Lcom/google/common/collect/m6;->m()Lcom/google/common/collect/y6;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/google/common/collect/y6;->l()Lcom/google/common/collect/mb;

    .line 42
    move-result-object v0

    .line 43
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Ljava/util/Map$Entry;

    .line 55
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Ljava/lang/String;

    .line 61
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Ljava/lang/String;

    .line 67
    invoke-virtual {v1, v3, v2}, Landroidx/media3/exoplayer/drm/m0;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    goto :goto_2

    .line 71
    :cond_2
    new-instance v0, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;

    .line 73
    invoke-direct {v0}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;-><init>()V

    .line 76
    iget-object v2, p1, Landroidx/media3/common/z0$f;->a:Ljava/util/UUID;

    .line 78
    sget-object v3, Landroidx/media3/exoplayer/drm/l0;->k:Landroidx/media3/exoplayer/drm/x$g;

    .line 80
    invoke-virtual {v0, v2, v3}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;->h(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/x$g;)Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;

    .line 83
    iget-boolean v2, p1, Landroidx/media3/common/z0$f;->f:Z

    .line 85
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;->d(Z)Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;

    .line 88
    iget-boolean v2, p1, Landroidx/media3/common/z0$f;->g:Z

    .line 90
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;->e(Z)Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;

    .line 93
    iget-object v2, p1, Landroidx/media3/common/z0$f;->j:Lcom/google/common/collect/k6;

    .line 95
    invoke-static {v2}, Lcom/google/common/primitives/l;->E(Ljava/util/Collection;)[I

    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;->g([I)Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;

    .line 102
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/j;->f:Landroidx/media3/exoplayer/upstream/m;

    .line 104
    if-eqz v2, :cond_3

    .line 106
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;->c(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;

    .line 109
    :cond_3
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;->a(Landroidx/media3/exoplayer/drm/p0;)Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 112
    move-result-object v0

    .line 113
    const/4 v1, 0x0

    .line 114
    invoke-virtual {p1}, Landroidx/media3/common/z0$f;->d()[B

    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;->E(I[B)V

    .line 121
    return-object v0
.end method


# virtual methods
.method public a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/drm/r;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 8
    iget-object p1, p1, Landroidx/media3/common/z0$h;->c:Landroidx/media3/common/z0$f;

    .line 10
    if-nez p1, :cond_0

    .line 12
    sget-object p1, Landroidx/media3/exoplayer/drm/r;->a:Landroidx/media3/exoplayer/drm/r;

    .line 14
    return-object p1

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/j;->a:Ljava/lang/Object;

    .line 17
    monitor-enter v0

    .line 18
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/j;->b:Landroidx/media3/common/z0$f;

    .line 20
    invoke-virtual {p1, v1}, Landroidx/media3/common/z0$f;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 26
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/j;->b:Landroidx/media3/common/z0$f;

    .line 28
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/j;->b(Landroidx/media3/common/z0$f;)Landroidx/media3/exoplayer/drm/r;

    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/j;->c:Landroidx/media3/exoplayer/drm/r;

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/j;->c:Landroidx/media3/exoplayer/drm/r;

    .line 39
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    monitor-exit v0

    .line 43
    return-object p1

    .line 44
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    throw p1
.end method

.method public c(Landroidx/media3/datasource/o$a;)V
    .locals 0
    .param p1    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/j;->d:Landroidx/media3/datasource/o$a;

    .line 3
    return-void
.end method

.method public d(Landroidx/media3/exoplayer/upstream/m;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/j;->f:Landroidx/media3/exoplayer/upstream/m;

    .line 3
    return-void
.end method

.method public e(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/j;->e:Ljava/lang/String;

    .line 3
    return-void
.end method

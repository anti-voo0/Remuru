.class public final Landroidx/media3/exoplayer/drm/m0;
.super Ljava/lang/Object;
.source "HttpMediaDrmCallback.java"

# interfaces
.implements Landroidx/media3/exoplayer/drm/p0;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/datasource/o$a;

.field private final b:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final c:Z

.field private final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroidx/media3/datasource/o$a;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0, p2}, Landroidx/media3/exoplayer/drm/m0;-><init>(Ljava/lang/String;ZLandroidx/media3/datasource/o$a;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZLandroidx/media3/datasource/o$a;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p2, :cond_1

    .line 3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 4
    iput-object p3, p0, Landroidx/media3/exoplayer/drm/m0;->a:Landroidx/media3/datasource/o$a;

    .line 5
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/m0;->b:Ljava/lang/String;

    .line 6
    iput-boolean p2, p0, Landroidx/media3/exoplayer/drm/m0;->c:Z

    .line 7
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/drm/m0;->d:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public a(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/x$b;)Landroidx/media3/exoplayer/drm/p0$b;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/exoplayer/drm/x$b;->b()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/drm/m0;->c:Z

    .line 7
    if-nez v1, :cond_0

    .line 9
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/m0;->b:Ljava/lang/String;

    .line 17
    :cond_1
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_5

    .line 23
    new-instance v1, Ljava/util/HashMap;

    .line 25
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 28
    sget-object v2, Landroidx/media3/common/z;->w2:Ljava/util/UUID;

    .line 30
    invoke-virtual {v2, p1}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_2

    .line 36
    const-string v3, "text/xml"

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    sget-object v3, Landroidx/media3/common/z;->u2:Ljava/util/UUID;

    .line 41
    invoke-virtual {v3, p1}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_3

    .line 47
    const-string v3, "application/json"

    .line 49
    goto :goto_0

    .line 50
    :cond_3
    const-string v3, "application/octet-stream"

    .line 52
    :goto_0
    const-string v4, "Content-Type"

    .line 54
    invoke-virtual {v1, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    invoke-virtual {v2, p1}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_4

    .line 63
    const-string p1, "SOAPAction"

    .line 65
    const-string v2, "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense"

    .line 67
    invoke-virtual {v1, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/m0;->d:Ljava/util/Map;

    .line 72
    monitor-enter p1

    .line 73
    :try_start_0
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/m0;->d:Ljava/util/Map;

    .line 75
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 78
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/m0;->a:Landroidx/media3/datasource/o$a;

    .line 81
    invoke-interface {p1}, Landroidx/media3/datasource/o$a;->a()Landroidx/media3/datasource/o;

    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p2}, Landroidx/media3/exoplayer/drm/x$b;->a()[B

    .line 88
    move-result-object p2

    .line 89
    invoke-static {p1, v0, p2, v1}, Landroidx/media3/exoplayer/drm/u;->a(Landroidx/media3/datasource/o;Ljava/lang/String;[BLjava/util/Map;)Landroidx/media3/exoplayer/drm/p0$b;

    .line 92
    move-result-object p1

    .line 93
    return-object p1

    .line 94
    :catchall_0
    move-exception v0

    .line 95
    move-object p2, v0

    .line 96
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    throw p2

    .line 98
    :cond_5
    new-instance v0, Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;

    .line 100
    new-instance p1, Landroidx/media3/datasource/v$b;

    .line 102
    invoke-direct {p1}, Landroidx/media3/datasource/v$b;-><init>()V

    .line 105
    sget-object v2, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 107
    invoke-virtual {p1, v2}, Landroidx/media3/datasource/v$b;->j(Landroid/net/Uri;)Landroidx/media3/datasource/v$b;

    .line 110
    invoke-virtual {p1}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 113
    move-result-object v1

    .line 114
    invoke-static {}, Lcom/google/common/collect/m6;->r()Lcom/google/common/collect/m6;

    .line 117
    move-result-object v3

    .line 118
    new-instance v6, Ljava/lang/IllegalStateException;

    .line 120
    const-string p1, "No license URL"

    .line 122
    invoke-direct {v6, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 125
    const-wide/16 v4, 0x0

    .line 127
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;-><init>(Landroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JLjava/lang/Throwable;)V

    .line 130
    throw v0
.end method

.method public b(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/x$h;)Landroidx/media3/exoplayer/drm/p0$b;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 3
    const-string v0, "{\"signedRequest\":\""

    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p2}, Landroidx/media3/exoplayer/drm/x$h;->a()[B

    .line 12
    move-result-object v1

    .line 13
    const-string v2, "\"}"

    .line 15
    invoke-virtual {v2, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 18
    move-result-object p1

    .line 19
    filled-new-array {v0, v1, p1}, [[B

    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, Lcom/google/common/primitives/b;->e([[B)[B

    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/m0;->a:Landroidx/media3/datasource/o$a;

    .line 29
    invoke-interface {v0}, Landroidx/media3/datasource/o$a;->a()Landroidx/media3/datasource/o;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p2}, Landroidx/media3/exoplayer/drm/x$h;->b()Ljava/lang/String;

    .line 36
    move-result-object p2

    .line 37
    sget-object v1, Lcom/google/common/net/i;->L0:Lcom/google/common/net/i;

    .line 39
    invoke-virtual {v1}, Lcom/google/common/net/i;->toString()Ljava/lang/String;

    .line 42
    move-result-object v1

    .line 43
    array-length v2, p1

    .line 44
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 47
    move-result-object v2

    .line 48
    const-string v3, "Content-Type"

    .line 50
    const-string v4, "Content-Length"

    .line 52
    invoke-static {v3, v1, v4, v2}, Lcom/google/common/collect/m6;->t(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6;

    .line 55
    move-result-object v1

    .line 56
    invoke-static {v0, p2, p1, v1}, Landroidx/media3/exoplayer/drm/u;->a(Landroidx/media3/datasource/o;Ljava/lang/String;[BLjava/util/Map;)Landroidx/media3/exoplayer/drm/p0$b;

    .line 59
    move-result-object p1

    .line 60
    return-object p1
.end method

.method public c()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/m0;->d:Ljava/util/Map;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/m0;->d:Ljava/util/Map;

    .line 6
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw v1
.end method

.method public d(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/m0;->d:Ljava/util/Map;

    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/m0;->d:Ljava/util/Map;

    .line 9
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw p1
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/m0;->d:Ljava/util/Map;

    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/m0;->d:Ljava/util/Map;

    .line 12
    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    monitor-exit v0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p1
.end method

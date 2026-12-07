.class public Landroidx/media3/exoplayer/source/z;
.super Ljava/lang/Object;
.source "ForwardingMediaSourceFactory.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/s0$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final c:Landroidx/media3/exoplayer/source/s0$a;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/s0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/z;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/z;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->a(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(I)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/z;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->b(I)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Z)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/z;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->c(Z)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/z;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->d(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e()[I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/z;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/s0$a;->e()[I

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/z;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->f(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public g(Landroidx/media3/exoplayer/upstream/f$c;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/z;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->g(Landroidx/media3/exoplayer/upstream/f$c;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/z;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public i(Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;)",
            "Landroidx/media3/exoplayer/source/s0$a;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/z;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->i(Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

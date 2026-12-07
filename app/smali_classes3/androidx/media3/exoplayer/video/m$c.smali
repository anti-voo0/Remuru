.class final Landroidx/media3/exoplayer/video/m$c;
.super Ljava/lang/Object;
.source "PlaybackVideoGraphWrapper.java"

# interfaces
.implements Landroidx/media3/exoplayer/video/VideoSink$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/video/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field final synthetic b:Landroidx/media3/exoplayer/video/m;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/video/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$c;->b:Landroidx/media3/exoplayer/video/m;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/video/m;Landroidx/media3/exoplayer/video/m$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/m$c;-><init>(Landroidx/media3/exoplayer/video/m;)V

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/b5;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$c;->b:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->F(Landroidx/media3/exoplayer/video/m;)Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/media3/exoplayer/video/m$e;

    .line 23
    invoke-interface {v1, p1}, Landroidx/media3/exoplayer/video/m$e;->a(Landroidx/media3/common/b5;)V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public b(Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$c;->b:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->F(Landroidx/media3/exoplayer/video/m;)Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/media3/exoplayer/video/m$e;

    .line 23
    invoke-static {p1}, Landroidx/media3/common/VideoFrameProcessingException;->a(Ljava/lang/Exception;)Landroidx/media3/common/VideoFrameProcessingException;

    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/video/m$e;->d(Landroidx/media3/common/VideoFrameProcessingException;)V

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public j()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$c;->b:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->F(Landroidx/media3/exoplayer/video/m;)Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/media3/exoplayer/video/m$e;

    .line 23
    invoke-interface {v1}, Landroidx/media3/exoplayer/video/m$e;->j()V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public onFirstFrameRendered()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$c;->b:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->F(Landroidx/media3/exoplayer/video/m;)Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/media3/exoplayer/video/m$e;

    .line 23
    invoke-interface {v1}, Landroidx/media3/exoplayer/video/m$e;->onFirstFrameRendered()V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

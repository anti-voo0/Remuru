.class Landroidx/media3/exoplayer/video/m$a;
.super Ljava/lang/Object;
.source "PlaybackVideoGraphWrapper.java"

# interfaces
.implements Landroidx/media3/exoplayer/video/VideoSink$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/video/m;-><init>(Landroidx/media3/exoplayer/video/m$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/video/m;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/video/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$a;->a:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$a;->a:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    const-wide/16 v1, -0x2

    .line 12
    invoke-interface {v0, v1, v2}, Landroidx/media3/common/a5;->h(J)V

    .line 15
    return-void
.end method

.method public b(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$a;->a:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/a5;->h(J)V

    .line 13
    return-void
.end method

.class Landroidx/media3/exoplayer/r3$a;
.super Ljava/lang/Object;
.source "ExoPlayerImplInternal.java"

# interfaces
.implements Landroidx/media3/exoplayer/h5$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/r3;->G(Landroidx/media3/exoplayer/d4;IZJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/r3;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/r3;)V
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
    iput-object p1, p0, Landroidx/media3/exoplayer/r3$a;->a:Landroidx/media3/exoplayer/r3;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/r3$a;->a:Landroidx/media3/exoplayer/r3;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/r3;->t(Landroidx/media3/exoplayer/r3;Z)Z

    .line 7
    return-void
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/r3$a;->a:Landroidx/media3/exoplayer/r3;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/r3;->p(Landroidx/media3/exoplayer/r3;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/r3$a;->a:Landroidx/media3/exoplayer/r3;

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/r3;->q(Landroidx/media3/exoplayer/r3;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/r3$a;->a:Landroidx/media3/exoplayer/r3;

    .line 21
    invoke-static {v0}, Landroidx/media3/exoplayer/r3;->s(Landroidx/media3/exoplayer/r3;)Landroidx/media3/common/util/x;

    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x2

    .line 26
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->n(I)Z

    .line 29
    return-void
.end method

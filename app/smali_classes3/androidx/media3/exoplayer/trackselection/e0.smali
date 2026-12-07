.class public abstract Landroidx/media3/exoplayer/trackselection/e0;
.super Ljava/lang/Object;
.source "TrackSelector.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/trackselection/e0$b;,
        Landroidx/media3/exoplayer/trackselection/e0$a;
    }
.end annotation


# instance fields
.field private a:Landroidx/media3/exoplayer/trackselection/e0$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private b:Landroidx/media3/exoplayer/upstream/d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method protected final b()Landroidx/media3/exoplayer/upstream/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/e0;->b:Landroidx/media3/exoplayer/upstream/d;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-object v0
.end method

.method public c()Landroidx/media3/common/t4;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/t4;->J:Landroidx/media3/common/t4;

    .line 3
    return-object v0
.end method

.method public d()Landroidx/media3/exoplayer/i5$f;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public e(Landroidx/media3/exoplayer/trackselection/e0$b;Landroidx/media3/exoplayer/upstream/d;)V
    .locals 1
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/e0;->a:Landroidx/media3/exoplayer/trackselection/e0$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/e0;->a:Landroidx/media3/exoplayer/trackselection/e0$b;

    .line 13
    iput-object p2, p0, Landroidx/media3/exoplayer/trackselection/e0;->b:Landroidx/media3/exoplayer/upstream/d;

    .line 15
    return-void
.end method

.method protected final f()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/e0;->a:Landroidx/media3/exoplayer/trackselection/e0$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/e0$b;->b()V

    .line 8
    :cond_0
    return-void
.end method

.method protected final g(Landroidx/media3/exoplayer/h5;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/e0;->a:Landroidx/media3/exoplayer/trackselection/e0$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/trackselection/e0$b;->a(Landroidx/media3/exoplayer/h5;)V

    .line 8
    :cond_0
    return-void
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/media3/exoplayer/trackselection/o;

    .line 3
    return v0
.end method

.method public abstract i(Ljava/lang/Object;)V
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method

.method public j()V
    .locals 1
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/e0;->a:Landroidx/media3/exoplayer/trackselection/e0$b;

    .line 4
    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/e0;->b:Landroidx/media3/exoplayer/upstream/d;

    .line 6
    return-void
.end method

.method public abstract k([Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/o4;)Landroidx/media3/exoplayer/trackselection/f0;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation
.end method

.method public l(Landroidx/media3/common/h;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public m(Landroidx/media3/common/t4;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

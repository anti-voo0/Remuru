.class public interface abstract Landroidx/media3/exoplayer/source/s0;
.super Ljava/lang/Object;
.source "MediaSource.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/s0$b;,
        Landroidx/media3/exoplayer/source/s0$c;,
        Landroidx/media3/exoplayer/source/s0$a;
    }
.end annotation


# virtual methods
.method public abstract D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public abstract F(Landroidx/media3/exoplayer/drm/q;)V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public abstract I(Landroidx/media3/exoplayer/source/s0$c;Landroidx/media3/datasource/m1;Landroidx/media3/exoplayer/analytics/j4;)V
    .param p2    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public abstract L(Landroidx/media3/exoplayer/source/s0$c;)V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public M(Landroidx/media3/common/z0;)V
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public abstract P(Landroidx/media3/exoplayer/source/s0$c;)V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public Q()Z
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/media3/exoplayer/source/j;

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    return v0
.end method

.method public R(Landroidx/media3/common/z0;)Z
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    instance-of p1, p0, Landroidx/media3/exoplayer/source/l;

    .line 3
    return p1
.end method

.method public abstract a(Landroid/os/Handler;Landroidx/media3/exoplayer/source/a1;)V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public abstract b()Landroidx/media3/common/z0;
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public abstract e(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/q;)V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public abstract r(Landroidx/media3/exoplayer/source/r0;)V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public abstract s(Landroidx/media3/exoplayer/source/s0$c;)V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public abstract v()V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public x()Landroidx/media3/common/o4;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public abstract z(Landroidx/media3/exoplayer/source/a1;)V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

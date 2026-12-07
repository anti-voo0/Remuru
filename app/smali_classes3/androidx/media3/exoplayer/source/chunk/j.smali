.class public interface abstract Landroidx/media3/exoplayer/source/chunk/j;
.super Ljava/lang/Object;
.source "ChunkSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# virtual methods
.method public abstract a(Landroidx/media3/exoplayer/source/chunk/f;ZLandroidx/media3/exoplayer/upstream/m$d;Landroidx/media3/exoplayer/upstream/m;)Z
.end method

.method public abstract b()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract c(JLandroidx/media3/exoplayer/o5;)J
.end method

.method public abstract d(Landroidx/media3/exoplayer/source/chunk/f;)V
.end method

.method public abstract e(Landroidx/media3/exoplayer/w3;JLjava/util/List;Landroidx/media3/exoplayer/source/chunk/h;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/w3;",
            "J",
            "Ljava/util/List<",
            "+",
            "Landroidx/media3/exoplayer/source/chunk/n;",
            ">;",
            "Landroidx/media3/exoplayer/source/chunk/h;",
            ")V"
        }
    .end annotation
.end method

.method public abstract g(JLjava/util/List;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "+",
            "Landroidx/media3/exoplayer/source/chunk/n;",
            ">;)I"
        }
    .end annotation
.end method

.method public abstract i(JLandroidx/media3/exoplayer/source/chunk/f;Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/media3/exoplayer/source/chunk/f;",
            "Ljava/util/List<",
            "+",
            "Landroidx/media3/exoplayer/source/chunk/n;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract release()V
.end method

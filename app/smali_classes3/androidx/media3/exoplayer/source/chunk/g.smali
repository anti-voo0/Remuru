.class public interface abstract Landroidx/media3/exoplayer/source/chunk/g;
.super Ljava/lang/Object;
.source "ChunkExtractor.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/chunk/g$b;,
        Landroidx/media3/exoplayer/source/chunk/g$a;
    }
.end annotation


# virtual methods
.method public abstract a(Landroidx/media3/extractor/t;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract c()Landroidx/media3/extractor/g;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public abstract d(Landroidx/media3/exoplayer/source/chunk/g$b;JJ)V
    .param p1    # Landroidx/media3/exoplayer/source/chunk/g$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method

.method public abstract e()[Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public abstract release()V
.end method

.class public interface abstract Landroidx/media3/exoplayer/offline/d;
.super Ljava/lang/Object;
.source "DownloadCursor.java"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# virtual methods
.method public abstract close()V
.end method

.method public abstract getCount()I
.end method

.method public abstract getPosition()I
.end method

.method public isAfterLast()Z
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getPosition()I

    .line 12
    move-result v0

    .line 13
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getCount()I

    .line 16
    move-result v2

    .line 17
    if-ne v0, v2, :cond_1

    .line 19
    return v1

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public isBeforeFirst()Z
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getPosition()I

    .line 12
    move-result v0

    .line 13
    const/4 v2, -0x1

    .line 14
    if-ne v0, v2, :cond_1

    .line 16
    return v1

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public abstract isClosed()Z
.end method

.method public isFirst()Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getPosition()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getCount()I

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public isLast()Z
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getCount()I

    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getPosition()I

    .line 8
    move-result v1

    .line 9
    add-int/lit8 v2, v0, -0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public abstract k1()Landroidx/media3/exoplayer/offline/c;
.end method

.method public moveToFirst()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Landroidx/media3/exoplayer/offline/d;->moveToPosition(I)Z

    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public moveToLast()Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getCount()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    invoke-interface {p0, v0}, Landroidx/media3/exoplayer/offline/d;->moveToPosition(I)Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public moveToNext()Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getPosition()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 7
    invoke-interface {p0, v0}, Landroidx/media3/exoplayer/offline/d;->moveToPosition(I)Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public abstract moveToPosition(I)Z
.end method

.method public moveToPrevious()Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/offline/d;->getPosition()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    invoke-interface {p0, v0}, Landroidx/media3/exoplayer/offline/d;->moveToPosition(I)Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

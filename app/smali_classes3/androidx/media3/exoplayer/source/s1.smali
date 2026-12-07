.class public interface abstract Landroidx/media3/exoplayer/source/s1;
.super Ljava/lang/Object;
.source "ShuffleOrder.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/s1$b;,
        Landroidx/media3/exoplayer/source/s1$a;
    }
.end annotation


# virtual methods
.method public abstract a(I)I
.end method

.method public abstract b(I)I
.end method

.method public abstract c()I
.end method

.method public abstract d()Landroidx/media3/exoplayer/source/s1;
.end method

.method public abstract e()I
.end method

.method public f(III)Landroidx/media3/exoplayer/source/s1;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public abstract g(II)Landroidx/media3/exoplayer/source/s1;
.end method

.method public abstract getLength()I
.end method

.method public h(II)Landroidx/media3/exoplayer/source/s1;
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/source/s1;->d()Landroidx/media3/exoplayer/source/s1;

    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p2, v0, p1}, Landroidx/media3/exoplayer/source/s1;->i(II)Landroidx/media3/exoplayer/source/s1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public abstract i(II)Landroidx/media3/exoplayer/source/s1;
.end method

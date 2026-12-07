.class public interface abstract Landroidx/media3/exoplayer/source/r0;
.super Ljava/lang/Object;
.source "MediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r1;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/r0$a;
    }
.end annotation


# virtual methods
.method public abstract a()Z
.end method

.method public abstract c(JLandroidx/media3/exoplayer/o5;)J
.end method

.method public abstract d()J
.end method

.method public abstract e(J)V
.end method

.method public abstract f(Landroidx/media3/exoplayer/w3;)Z
.end method

.method public abstract g()J
.end method

.method public i(Ljava/util/List;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/v;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/media3/common/StreamKey;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 3
    return-object p1
.end method

.method public abstract j(J)J
.end method

.method public abstract k()J
.end method

.method public l(J)J
    .locals 0

    .prologue
    .line 1
    const-wide/high16 p1, -0x8000000000000000L

    .line 3
    return-wide p1
.end method

.method public abstract p()Landroidx/media3/exoplayer/source/f2;
.end method

.method public abstract s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J
.end method

.method public abstract u()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract v(Landroidx/media3/exoplayer/source/r0$a;J)V
.end method

.method public abstract x(JZ)V
.end method

.class public interface abstract Landroidx/media3/exoplayer/h5;
.super Ljava/lang/Object;
.source "Renderer.java"

# interfaces
.implements Landroidx/media3/exoplayer/e5$b;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/h5$b;,
        Landroidx/media3/exoplayer/h5$a;,
        Landroidx/media3/exoplayer/h5$c;
    }
.end annotation


# static fields
.field public static final A0:I = 0x16

.field public static final B0:I = 0x17

.field public static final C0:I = 0x2710

.field public static final D0:I = 0x0

.field public static final E0:I = 0x1

.field public static final F0:I = 0x2

.field public static final c0:J = 0x2710L

.field public static final d0:J = 0xf4240L

.field public static final e0:I = 0x1

.field public static final f0:I = 0x2

.field public static final g0:I = 0x3

.field public static final h0:I = 0x4

.field public static final i0:I = 0x5

.field public static final j0:I = 0x6

.field public static final k0:I = 0x7

.field public static final l0:I = 0x8

.field public static final m0:I = 0x9

.field public static final n0:I = 0xa

.field public static final o0:I = 0xb

.field public static final q0:I = 0xc

.field public static final r0:I = 0xd

.field public static final s0:I = 0xe

.field public static final t0:I = 0xf

.field public static final u0:I = 0x10

.field public static final v0:I = 0x11

.field public static final w0:I = 0x12

.field public static final x0:I = 0x13

.field public static final y0:I = 0x14

.field public static final z0:I = 0x15


# virtual methods
.method public abstract E(ILandroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/util/k;)V
.end method

.method public F()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract G()V
.end method

.method public abstract K()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public L(J)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public N(JJ)J
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/h5;->getState()I

    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x1

    .line 6
    if-ne p1, p2, :cond_1

    .line 8
    invoke-interface {p0}, Landroidx/media3/exoplayer/h5;->isReady()Z

    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 14
    invoke-interface {p0}, Landroidx/media3/exoplayer/h5;->b()Z

    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 20
    :cond_0
    const-wide/32 p1, 0xf4240

    .line 23
    return-wide p1

    .line 24
    :cond_1
    const-wide/16 p1, 0x2710

    .line 26
    return-wide p1
.end method

.method public abstract O(Landroidx/media3/common/o4;)V
.end method

.method public abstract P()Landroidx/media3/exoplayer/i5;
.end method

.method public R(FF)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public abstract b()Z
.end method

.method public abstract e()V
.end method

.method public abstract f(JJ)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract g()Landroidx/media3/exoplayer/source/q1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method public abstract getState()I
.end method

.method public abstract h()I
.end method

.method public abstract i()Z
.end method

.method public abstract isReady()Z
.end method

.method public abstract k(Landroidx/media3/exoplayer/k5;[Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JZZJJLandroidx/media3/exoplayer/source/s0$b;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract p([Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JJLandroidx/media3/exoplayer/source/s0$b;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract reset()V
.end method

.method public abstract s()Z
.end method

.method public abstract start()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract stop()V
.end method

.method public abstract v(JZ)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract y()J
.end method

.method public abstract z()Landroidx/media3/exoplayer/x3;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

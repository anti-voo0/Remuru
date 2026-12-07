.class final Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;
.super Ljava/lang/Object;
.source "AdsMediaSource.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/ads/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/ads/AdsMediaSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# instance fields
.field private final a:Landroid/os/Handler;

.field private volatile b:Z

.field final synthetic c:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroid/os/Handler;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->c:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->a:Landroid/os/Handler;

    .line 8
    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;Landroidx/media3/common/b;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->c:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 8
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->J0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/common/b;)V

    .line 11
    return-void
.end method


# virtual methods
.method public c(Landroidx/media3/common/b;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->a:Landroid/os/Handler;

    .line 8
    new-instance v1, Landroidx/media3/exoplayer/source/ads/h;

    .line 10
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/ads/h;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;Landroidx/media3/common/b;)V

    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    return-void
.end method

.method public d(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$AdLoadException;Landroidx/media3/datasource/v;)V
    .locals 7

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->c:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->I0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Landroidx/media3/exoplayer/source/c0;

    .line 15
    invoke-static {}, Landroidx/media3/exoplayer/source/c0;->b()J

    .line 18
    move-result-wide v2

    .line 19
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 22
    move-result-wide v5

    .line 23
    move-object v4, p2

    .line 24
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;J)V

    .line 27
    const/4 p2, 0x6

    .line 28
    const/4 v2, 0x1

    .line 29
    invoke-virtual {v0, v1, p2, p1, v2}, Landroidx/media3/exoplayer/source/a1$a;->s(Landroidx/media3/exoplayer/source/c0;ILjava/io/IOException;Z)V

    .line 32
    return-void
.end method

.method public f()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->b:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->a:Landroid/os/Handler;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

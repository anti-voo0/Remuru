.class final Landroidx/media3/exoplayer/v2$b;
.super Ljava/lang/Object;
.source "ExoPlayerImpl.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1f
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/v2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Landroid/content/Context;ZLandroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/analytics/f4;->L0(Landroid/content/Context;)Landroidx/media3/exoplayer/analytics/f4;

    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    const-string p0, "ExoPlayerImpl"

    .line 9
    const-string p1, "MediaMetricsService unavailable."

    .line 11
    invoke-static {p0, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    return-void

    .line 15
    :cond_0
    if-eqz p1, :cond_1

    .line 17
    invoke-virtual {p2, p0}, Landroidx/media3/exoplayer/v2;->P1(Landroidx/media3/exoplayer/analytics/b;)V

    .line 20
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/analytics/f4;->S0()Landroid/media/metrics/LogSessionId;

    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p3, p0}, Landroidx/media3/exoplayer/analytics/j4;->b(Landroid/media/metrics/LogSessionId;)V

    .line 27
    return-void
.end method

.method public static b(Landroid/content/Context;Landroidx/media3/exoplayer/v2;ZLandroidx/media3/exoplayer/analytics/j4;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/v2;->B()Landroidx/media3/common/util/k;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroidx/media3/exoplayer/v2;->r2()Landroid/os/Looper;

    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-interface {v0, v1, v2}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Landroidx/media3/exoplayer/w2;

    .line 16
    invoke-direct {v1, p0, p2, p1, p3}, Landroidx/media3/exoplayer/w2;-><init>(Landroid/content/Context;ZLandroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 19
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 22
    return-void
.end method

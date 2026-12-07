.class public final synthetic Landroidx/media3/exoplayer/source/ads/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;

.field public final synthetic b:Landroidx/media3/exoplayer/source/s0$b;

.field public final synthetic c:Ljava/io/IOException;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;Landroidx/media3/exoplayer/source/s0$b;Ljava/io/IOException;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/f;->a:Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/ads/f;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/ads/f;->c:Ljava/io/IOException;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/f;->a:Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/f;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ads/f;->c:Ljava/io/IOException;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->c(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;Landroidx/media3/exoplayer/source/s0$b;Ljava/io/IOException;)V

    .line 10
    return-void
.end method

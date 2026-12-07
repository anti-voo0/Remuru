.class final Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;
.super Ljava/lang/Object;
.source "AdsMediaSource.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/e0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/ads/AdsMediaSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/z0;

.field final synthetic b:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/common/z0;)V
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
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->b:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->a:Landroidx/media3/common/z0;

    .line 8
    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;Landroidx/media3/exoplayer/source/s0$b;Ljava/io/IOException;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->b:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->M0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)Landroidx/media3/exoplayer/source/ads/a;

    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->b:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 9
    iget v1, p1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 11
    iget p1, p1, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 13
    invoke-interface {v0, p0, v1, p1, p2}, Landroidx/media3/exoplayer/source/ads/a;->g(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;IILjava/io/IOException;)V

    .line 16
    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;Landroidx/media3/exoplayer/source/s0$b;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->b:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->M0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)Landroidx/media3/exoplayer/source/ads/a;

    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->b:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 9
    iget v1, p1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 11
    iget p1, p1, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 13
    invoke-interface {v0, p0, v1, p1}, Landroidx/media3/exoplayer/source/ads/a;->d(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;II)V

    .line 16
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/source/s0$b;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->b:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->K0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)Landroid/os/Handler;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/source/ads/g;

    .line 9
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/ads/g;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;Landroidx/media3/exoplayer/source/s0$b;)V

    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    return-void
.end method

.method public b(Landroidx/media3/exoplayer/source/s0$b;Ljava/io/IOException;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->b:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->L0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/source/c0;

    .line 9
    invoke-static {}, Landroidx/media3/exoplayer/source/c0;->b()J

    .line 12
    move-result-wide v2

    .line 13
    new-instance v4, Landroidx/media3/datasource/v;

    .line 15
    iget-object v5, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->a:Landroidx/media3/common/z0;

    .line 17
    iget-object v5, v5, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 19
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    iget-object v5, v5, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 24
    invoke-direct {v4, v5}, Landroidx/media3/datasource/v;-><init>(Landroid/net/Uri;)V

    .line 27
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 30
    move-result-wide v5

    .line 31
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;J)V

    .line 34
    invoke-static {p2}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$AdLoadException;->a(Ljava/lang/Exception;)Landroidx/media3/exoplayer/source/ads/AdsMediaSource$AdLoadException;

    .line 37
    move-result-object v2

    .line 38
    const/4 v3, 0x1

    .line 39
    const/4 v4, 0x6

    .line 40
    invoke-virtual {v0, v1, v4, v2, v3}, Landroidx/media3/exoplayer/source/a1$a;->s(Landroidx/media3/exoplayer/source/c0;ILjava/io/IOException;Z)V

    .line 43
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;->b:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 45
    invoke-static {v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->K0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)Landroid/os/Handler;

    .line 48
    move-result-object v0

    .line 49
    new-instance v1, Landroidx/media3/exoplayer/source/ads/f;

    .line 51
    invoke-direct {v1, p0, p1, p2}, Landroidx/media3/exoplayer/source/ads/f;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;Landroidx/media3/exoplayer/source/s0$b;Ljava/io/IOException;)V

    .line 54
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 57
    return-void
.end method

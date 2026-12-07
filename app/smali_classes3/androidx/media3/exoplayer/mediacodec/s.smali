.class public final Landroidx/media3/exoplayer/mediacodec/s;
.super Ljava/lang/Object;
.source "LoudnessCodecController.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x23
.end annotation

.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/mediacodec/s$b;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Landroid/media/MediaCodec;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Landroidx/media3/exoplayer/mediacodec/s$b;

.field private c:Landroid/media/LoudnessCodecController;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/mediacodec/s$b;->a:Landroidx/media3/exoplayer/mediacodec/s$b;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/s;-><init>(Landroidx/media3/exoplayer/mediacodec/s$b;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/mediacodec/s$b;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/s;->a:Ljava/util/HashSet;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/s;->b:Landroidx/media3/exoplayer/mediacodec/s$b;

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/mediacodec/s;)Landroidx/media3/exoplayer/mediacodec/s$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/mediacodec/s;->b:Landroidx/media3/exoplayer/mediacodec/s$b;

    .line 3
    return-object p0
.end method


# virtual methods
.method public b(Landroid/media/MediaCodec;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/s;->c:Landroid/media/LoudnessCodecController;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/mediacodec/o;->a(Landroid/media/LoudnessCodecController;Landroid/media/MediaCodec;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/s;->a:Ljava/util/HashSet;

    .line 14
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 17
    move-result p1

    .line 18
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 21
    return-void
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/s;->a:Ljava/util/HashSet;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/s;->c:Landroid/media/LoudnessCodecController;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-static {v0}, Landroidx/media3/exoplayer/mediacodec/q;->a(Landroid/media/LoudnessCodecController;)V

    .line 13
    :cond_0
    return-void
.end method

.method public d(Landroid/media/MediaCodec;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/s;->a:Ljava/util/HashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/s;->c:Landroid/media/LoudnessCodecController;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/mediacodec/p;->a(Landroid/media/LoudnessCodecController;Landroid/media/MediaCodec;)V

    .line 16
    :cond_0
    return-void
.end method

.method public e(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/s;->c:Landroid/media/LoudnessCodecController;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/media3/exoplayer/mediacodec/q;->a(Landroid/media/LoudnessCodecController;)V

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/s;->c:Landroid/media/LoudnessCodecController;

    .line 11
    :cond_0
    invoke-static {}, Lcom/google/common/util/concurrent/a2;->c()Ljava/util/concurrent/Executor;

    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Landroidx/media3/exoplayer/mediacodec/s$a;

    .line 17
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/mediacodec/s$a;-><init>(Landroidx/media3/exoplayer/mediacodec/s;)V

    .line 20
    invoke-static {p1, v0, v1}, Landroidx/media3/exoplayer/mediacodec/r;->a(ILjava/util/concurrent/Executor;Landroid/media/LoudnessCodecController$OnLoudnessCodecUpdateListener;)Landroid/media/LoudnessCodecController;

    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/s;->c:Landroid/media/LoudnessCodecController;

    .line 26
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/s;->a:Ljava/util/HashSet;

    .line 28
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object v0

    .line 32
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroid/media/MediaCodec;

    .line 44
    invoke-static {p1, v1}, Landroidx/media3/exoplayer/mediacodec/o;->a(Landroid/media/LoudnessCodecController;Landroid/media/MediaCodec;)Z

    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_1

    .line 50
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    return-void
.end method

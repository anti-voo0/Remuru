.class final Landroidx/media3/exoplayer/video/f$b;
.super Ljava/lang/Object;
.source "DefaultVideoSink.java"

# interfaces
.implements Landroidx/media3/exoplayer/video/f0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/video/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field private a:Landroidx/media3/common/m0;

.field final synthetic b:Landroidx/media3/exoplayer/video/f;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/video/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/video/f;Landroidx/media3/exoplayer/video/f$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/f$b;-><init>(Landroidx/media3/exoplayer/video/f;)V

    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/video/f$b;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/video/f;->F(Landroidx/media3/exoplayer/video/f;)Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Landroidx/media3/exoplayer/video/VideoSink$c;->onFirstFrameRendered()V

    .line 10
    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/video/f$b;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/video/f;->F(Landroidx/media3/exoplayer/video/f;)Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Landroidx/media3/exoplayer/video/VideoSink$c;->j()V

    .line 10
    return-void
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/video/f$b;Landroidx/media3/common/b5;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/video/f;->F(Landroidx/media3/exoplayer/video/f;)Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/video/VideoSink$c;->a(Landroidx/media3/common/b5;)V

    .line 10
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/b5;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 6
    iget v1, p1, Landroidx/media3/common/b5;->a:I

    .line 8
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 11
    iget v1, p1, Landroidx/media3/common/b5;->b:I

    .line 13
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 16
    const-string v1, "video/raw"

    .line 18
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 21
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Landroidx/media3/exoplayer/video/f$b;->a:Landroidx/media3/common/m0;

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    .line 29
    invoke-static {v0}, Landroidx/media3/exoplayer/video/f;->j(Landroidx/media3/exoplayer/video/f;)Ljava/util/concurrent/Executor;

    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Landroidx/media3/exoplayer/video/i;

    .line 35
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/video/i;-><init>(Landroidx/media3/exoplayer/video/f$b;Landroidx/media3/common/b5;)V

    .line 38
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 41
    return-void
.end method

.method public b(JJZ)V
    .locals 7

    .prologue
    .line 1
    if-eqz p5, :cond_0

    .line 3
    iget-object p5, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    .line 5
    invoke-static {p5}, Landroidx/media3/exoplayer/video/f;->k(Landroidx/media3/exoplayer/video/f;)Landroid/view/Surface;

    .line 8
    move-result-object p5

    .line 9
    if-eqz p5, :cond_0

    .line 11
    iget-object p5, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    .line 13
    invoke-static {p5}, Landroidx/media3/exoplayer/video/f;->j(Landroidx/media3/exoplayer/video/f;)Ljava/util/concurrent/Executor;

    .line 16
    move-result-object p5

    .line 17
    new-instance v0, Landroidx/media3/exoplayer/video/g;

    .line 19
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/video/g;-><init>(Landroidx/media3/exoplayer/video/f$b;)V

    .line 22
    invoke-interface {p5, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 25
    :cond_0
    iget-object p5, p0, Landroidx/media3/exoplayer/video/f$b;->a:Landroidx/media3/common/m0;

    .line 27
    if-nez p5, :cond_1

    .line 29
    new-instance p5, Landroidx/media3/common/m0$b;

    .line 31
    invoke-direct {p5}, Landroidx/media3/common/m0$b;-><init>()V

    .line 34
    invoke-virtual {p5}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 37
    move-result-object p5

    .line 38
    :cond_1
    move-object v5, p5

    .line 39
    iget-object p5, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    .line 41
    invoke-static {p5}, Landroidx/media3/exoplayer/video/f;->D(Landroidx/media3/exoplayer/video/f;)Landroidx/media3/exoplayer/video/u;

    .line 44
    move-result-object v0

    .line 45
    const/4 v6, 0x0

    .line 46
    move-wide v3, p1

    .line 47
    move-wide v1, p3

    .line 48
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/video/u;->j(JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V

    .line 51
    iget-object p1, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    .line 53
    invoke-static {p1}, Landroidx/media3/exoplayer/video/f;->E(Landroidx/media3/exoplayer/video/f;)Ljava/util/Queue;

    .line 56
    move-result-object p1

    .line 57
    invoke-interface {p1}, Ljava/util/Queue;->remove()Ljava/lang/Object;

    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Landroidx/media3/exoplayer/video/VideoSink$d;

    .line 63
    invoke-interface {p1, v3, v4}, Landroidx/media3/exoplayer/video/VideoSink$d;->b(J)V

    .line 66
    return-void
.end method

.method public c()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/f;->j(Landroidx/media3/exoplayer/video/f;)Ljava/util/concurrent/Executor;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/video/h;

    .line 9
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/video/h;-><init>(Landroidx/media3/exoplayer/video/f$b;)V

    .line 12
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f$b;->b:Landroidx/media3/exoplayer/video/f;

    .line 17
    invoke-static {v0}, Landroidx/media3/exoplayer/video/f;->E(Landroidx/media3/exoplayer/video/f;)Ljava/util/Queue;

    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Ljava/util/Queue;->remove()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/media3/exoplayer/video/VideoSink$d;

    .line 27
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink$d;->a()V

    .line 30
    return-void
.end method

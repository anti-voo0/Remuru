.class final Landroidx/media3/exoplayer/mediacodec/f;
.super Ljava/lang/Object;
.source "AsynchronousMediaCodecAdapter.java"

# interfaces
.implements Landroidx/media3/exoplayer/mediacodec/u;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/mediacodec/f$b;
    }
.end annotation


# static fields
.field private static final g:I = 0x0

.field private static final h:I = 0x1

.field private static final i:I = 0x2


# instance fields
.field private final a:Landroid/media/MediaCodec;

.field private final b:Landroidx/media3/exoplayer/mediacodec/k;

.field private final c:Landroidx/media3/exoplayer/mediacodec/v;

.field private final d:Landroidx/media3/exoplayer/mediacodec/s;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Z

.field private f:I


# direct methods
.method private constructor <init>(Landroid/media/MediaCodec;Landroid/os/HandlerThread;Landroidx/media3/exoplayer/mediacodec/v;Landroidx/media3/exoplayer/mediacodec/s;)V
    .locals 0
    .param p4    # Landroidx/media3/exoplayer/mediacodec/s;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 4
    new-instance p1, Landroidx/media3/exoplayer/mediacodec/k;

    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/mediacodec/k;-><init>(Landroid/os/HandlerThread;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/mediacodec/f;->c:Landroidx/media3/exoplayer/mediacodec/v;

    .line 6
    iput-object p4, p0, Landroidx/media3/exoplayer/mediacodec/f;->d:Landroidx/media3/exoplayer/mediacodec/s;

    const/4 p1, 0x0

    .line 7
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/f;->f:I

    return-void
.end method

.method synthetic constructor <init>(Landroid/media/MediaCodec;Landroid/os/HandlerThread;Landroidx/media3/exoplayer/mediacodec/v;Landroidx/media3/exoplayer/mediacodec/s;Landroidx/media3/exoplayer/mediacodec/f$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/f;-><init>(Landroid/media/MediaCodec;Landroid/os/HandlerThread;Landroidx/media3/exoplayer/mediacodec/v;Landroidx/media3/exoplayer/mediacodec/s;)V

    return-void
.end method

.method public static synthetic n(Landroidx/media3/exoplayer/mediacodec/f;Landroidx/media3/exoplayer/mediacodec/u$d;Landroid/media/MediaCodec;JJ)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-object p2, p1

    .line 5
    move-object p1, p0

    .line 6
    move-object p0, p2

    .line 7
    move-wide p2, p3

    .line 8
    move-wide p4, p5

    .line 9
    invoke-interface/range {p0 .. p5}, Landroidx/media3/exoplayer/mediacodec/u$d;->a(Landroidx/media3/exoplayer/mediacodec/u;JJ)V

    .line 12
    return-void
.end method

.method public static synthetic o(Landroidx/media3/exoplayer/mediacodec/f;Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->c:Landroidx/media3/exoplayer/mediacodec/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/v;->b()V

    .line 6
    iget-object p0, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 8
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/mediacodec/k;->r(Ljava/lang/Runnable;)V

    .line 11
    return-void
.end method

.method static synthetic p(Landroidx/media3/exoplayer/mediacodec/f;Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/f;->v(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    .line 4
    return-void
.end method

.method static q(I)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "ExoPlayer:MediaCodecQueueingThread:"

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/exoplayer/mediacodec/f;->u(ILjava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method static r(I)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "ExoPlayer:MediaCodecAsyncAdapter:"

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/exoplayer/mediacodec/f;->u(ILjava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static s(I)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "ExoPlayer:MediaCodecAsyncAdapter:"

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/exoplayer/mediacodec/f;->u(ILjava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static t(I)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "ExoPlayer:MediaCodecQueueingThread:"

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/exoplayer/mediacodec/f;->u(ILjava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static u(ILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    const/4 p1, 0x1

    .line 7
    if-ne p0, p1, :cond_0

    .line 9
    const-string p0, "Audio"

    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x2

    .line 16
    if-ne p0, p1, :cond_1

    .line 18
    const-string p0, "Video"

    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const-string p1, "Unknown("

    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    const-string p0, ")"

    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method private v(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V
    .locals 2
    .param p1    # Landroid/media/MediaFormat;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroid/view/Surface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroid/media/MediaCrypto;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/mediacodec/k;->h(Landroid/media/MediaCodec;)V

    .line 8
    const-string v0, "configureCodec"

    .line 10
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 15
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/media/MediaCodec;->configure(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    .line 18
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 21
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/f;->c:Landroidx/media3/exoplayer/mediacodec/v;

    .line 23
    invoke-interface {p1}, Landroidx/media3/exoplayer/mediacodec/v;->start()V

    .line 26
    const-string p1, "startCodec"

    .line 28
    invoke-static {p1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 31
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 33
    invoke-virtual {p1}, Landroid/media/MediaCodec;->start()V

    .line 36
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 39
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 41
    const/16 p2, 0x23

    .line 43
    if-lt p1, p2, :cond_0

    .line 45
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/f;->d:Landroidx/media3/exoplayer/mediacodec/s;

    .line 47
    if-eqz p1, :cond_0

    .line 49
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 51
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/mediacodec/s;->b(Landroid/media/MediaCodec;)V

    .line 54
    :cond_0
    const/4 p1, 0x1

    .line 55
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/f;->f:I

    .line 57
    return-void
.end method


# virtual methods
.method public a(IILandroidx/media3/decoder/c;JI)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->c:Landroidx/media3/exoplayer/mediacodec/v;

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-wide v4, p4

    .line 7
    move v6, p6

    .line 8
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/v;->a(IILandroidx/media3/decoder/c;JI)V

    .line 11
    return-void
.end method

.method public b(Ljava/util/List;)V
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/mediacodec/c;->a(Landroid/media/MediaCodec;Ljava/util/List;)V

    .line 6
    return-void
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public d(Ljava/lang/Runnable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/mediacodec/d;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/mediacodec/d;-><init>(Landroidx/media3/exoplayer/mediacodec/f;Ljava/lang/Runnable;)V

    .line 8
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/mediacodec/k;->r(Ljava/lang/Runnable;)V

    .line 11
    return-void
.end method

.method public e(IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroid/media/MediaCodec;->releaseOutputBuffer(IJ)V

    .line 6
    return-void
.end method

.method public f(Landroid/media/MediaCodec$BufferInfo;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->c:Landroidx/media3/exoplayer/mediacodec/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/v;->b()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/mediacodec/k;->d(Landroid/media/MediaCodec$BufferInfo;)I

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public flush()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->c:Landroidx/media3/exoplayer/mediacodec/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/v;->flush()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 8
    invoke-virtual {v0}, Landroid/media/MediaCodec;->flush()V

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 13
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/k;->e()V

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 18
    invoke-virtual {v0}, Landroid/media/MediaCodec;->start()V

    .line 21
    return-void
.end method

.method public g(Landroidx/media3/exoplayer/mediacodec/u$c;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/mediacodec/k;->p(Landroidx/media3/exoplayer/mediacodec/u$c;)V

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public getInputBuffer(I)Ljava/nio/ByteBuffer;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->getInputBuffer(I)Ljava/nio/ByteBuffer;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getMetrics()Landroid/os/PersistableBundle;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    invoke-virtual {v0}, Landroid/media/MediaCodec;->getMetrics()Landroid/os/PersistableBundle;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getOutputBuffer(I)Ljava/nio/ByteBuffer;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->getOutputBuffer(I)Ljava/nio/ByteBuffer;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getOutputFormat()Landroid/media/MediaFormat;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/k;->g()Landroid/media/MediaFormat;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h(Landroidx/media3/exoplayer/mediacodec/u$d;Landroid/os/Handler;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/mediacodec/e;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/mediacodec/e;-><init>(Landroidx/media3/exoplayer/mediacodec/f;Landroidx/media3/exoplayer/mediacodec/u$d;)V

    .line 8
    invoke-virtual {v0, v1, p2}, Landroid/media/MediaCodec;->setOnFrameRenderedListener(Landroid/media/MediaCodec$OnFrameRenderedListener;Landroid/os/Handler;)V

    .line 11
    return-void
.end method

.method public i(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->setVideoScalingMode(I)V

    .line 6
    return-void
.end method

.method public j()V
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x23
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/mediacodec/a;->a(Landroid/media/MediaCodec;)V

    .line 6
    return-void
.end method

.method public k(Ljava/util/List;)V
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/mediacodec/b;->a(Landroid/media/MediaCodec;Ljava/util/List;)V

    .line 6
    return-void
.end method

.method public l(Landroid/view/Surface;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->setOutputSurface(Landroid/view/Surface;)V

    .line 6
    return-void
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->c:Landroidx/media3/exoplayer/mediacodec/v;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/v;->b()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/k;->c()I

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public queueInputBuffer(IIIJI)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->c:Landroidx/media3/exoplayer/mediacodec/v;

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move-wide v4, p4

    .line 7
    move v6, p6

    .line 8
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/v;->queueInputBuffer(IIIJI)V

    .line 11
    return-void
.end method

.method public release()V
    .locals 6

    .prologue
    .line 1
    const/16 v0, 0x21

    .line 3
    const/16 v1, 0x1e

    .line 5
    const/16 v2, 0x23

    .line 7
    const/4 v3, 0x1

    .line 8
    :try_start_0
    iget v4, p0, Landroidx/media3/exoplayer/mediacodec/f;->f:I

    .line 10
    if-ne v4, v3, :cond_0

    .line 12
    iget-object v4, p0, Landroidx/media3/exoplayer/mediacodec/f;->c:Landroidx/media3/exoplayer/mediacodec/v;

    .line 14
    invoke-interface {v4}, Landroidx/media3/exoplayer/mediacodec/v;->shutdown()V

    .line 17
    iget-object v4, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 19
    invoke-virtual {v4}, Landroidx/media3/exoplayer/mediacodec/k;->q()V

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v4

    .line 24
    goto :goto_3

    .line 25
    :cond_0
    :goto_0
    const/4 v4, 0x2

    .line 26
    iput v4, p0, Landroidx/media3/exoplayer/mediacodec/f;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    iget-boolean v4, p0, Landroidx/media3/exoplayer/mediacodec/f;->e:Z

    .line 30
    if-nez v4, :cond_4

    .line 32
    :try_start_1
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 34
    if-lt v4, v1, :cond_1

    .line 36
    if-ge v4, v0, :cond_1

    .line 38
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 40
    invoke-virtual {v0}, Landroid/media/MediaCodec;->stop()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 43
    goto :goto_1

    .line 44
    :catchall_1
    move-exception v0

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    :goto_1
    if-lt v4, v2, :cond_2

    .line 48
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->d:Landroidx/media3/exoplayer/mediacodec/s;

    .line 50
    if-eqz v0, :cond_2

    .line 52
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 54
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/mediacodec/s;->d(Landroid/media/MediaCodec;)V

    .line 57
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 59
    invoke-virtual {v0}, Landroid/media/MediaCodec;->release()V

    .line 62
    iput-boolean v3, p0, Landroidx/media3/exoplayer/mediacodec/f;->e:Z

    .line 64
    return-void

    .line 65
    :goto_2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 67
    if-lt v1, v2, :cond_3

    .line 69
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/f;->d:Landroidx/media3/exoplayer/mediacodec/s;

    .line 71
    if-eqz v1, :cond_3

    .line 73
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 75
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/mediacodec/s;->d(Landroid/media/MediaCodec;)V

    .line 78
    :cond_3
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 80
    invoke-virtual {v1}, Landroid/media/MediaCodec;->release()V

    .line 83
    iput-boolean v3, p0, Landroidx/media3/exoplayer/mediacodec/f;->e:Z

    .line 85
    throw v0

    .line 86
    :cond_4
    return-void

    .line 87
    :goto_3
    iget-boolean v5, p0, Landroidx/media3/exoplayer/mediacodec/f;->e:Z

    .line 89
    if-nez v5, :cond_8

    .line 91
    :try_start_2
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 93
    if-lt v5, v1, :cond_5

    .line 95
    if-ge v5, v0, :cond_5

    .line 97
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 99
    invoke-virtual {v0}, Landroid/media/MediaCodec;->stop()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 102
    goto :goto_4

    .line 103
    :catchall_2
    move-exception v0

    .line 104
    goto :goto_5

    .line 105
    :cond_5
    :goto_4
    if-lt v5, v2, :cond_6

    .line 107
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->d:Landroidx/media3/exoplayer/mediacodec/s;

    .line 109
    if-eqz v0, :cond_6

    .line 111
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 113
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/mediacodec/s;->d(Landroid/media/MediaCodec;)V

    .line 116
    :cond_6
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 118
    invoke-virtual {v0}, Landroid/media/MediaCodec;->release()V

    .line 121
    iput-boolean v3, p0, Landroidx/media3/exoplayer/mediacodec/f;->e:Z

    .line 123
    goto :goto_6

    .line 124
    :goto_5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 126
    if-lt v1, v2, :cond_7

    .line 128
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/f;->d:Landroidx/media3/exoplayer/mediacodec/s;

    .line 130
    if-eqz v1, :cond_7

    .line 132
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 134
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/mediacodec/s;->d(Landroid/media/MediaCodec;)V

    .line 137
    :cond_7
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 139
    invoke-virtual {v1}, Landroid/media/MediaCodec;->release()V

    .line 142
    iput-boolean v3, p0, Landroidx/media3/exoplayer/mediacodec/f;->e:Z

    .line 144
    throw v0

    .line 145
    :cond_8
    :goto_6
    throw v4
.end method

.method public releaseOutputBuffer(IZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V

    .line 6
    return-void
.end method

.method public setParameters(Landroid/os/Bundle;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->c:Landroidx/media3/exoplayer/mediacodec/v;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/v;->setParameters(Landroid/os/Bundle;)V

    .line 6
    return-void
.end method

.method w(Landroid/media/MediaCodec$CodecException;)V
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 5
    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/mediacodec/k;->onError(Landroid/media/MediaCodec;Landroid/media/MediaCodec$CodecException;)V

    .line 8
    return-void
.end method

.method x(Landroid/media/MediaFormat;)V
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->b:Landroidx/media3/exoplayer/mediacodec/k;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/f;->a:Landroid/media/MediaCodec;

    .line 5
    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/mediacodec/k;->onOutputFormatChanged(Landroid/media/MediaCodec;Landroid/media/MediaFormat;)V

    .line 8
    return-void
.end method

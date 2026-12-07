.class public Landroidx/media3/exoplayer/mediacodec/s0$b;
.super Ljava/lang/Object;
.source "SynchronousMediaCodecAdapter.java"

# interfaces
.implements Landroidx/media3/exoplayer/mediacodec/u$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/mediacodec/s0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroidx/media3/exoplayer/mediacodec/u;
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/mediacodec/s0$b;->c(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroid/media/MediaCodec;

    .line 5
    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_2

    .line 6
    :try_start_1
    const-string v2, "configureCodec"

    .line 8
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 11
    iget-object v2, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->d:Landroid/view/Surface;

    .line 13
    if-nez v2, :cond_0

    .line 15
    iget-object v3, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->a:Landroidx/media3/exoplayer/mediacodec/w;

    .line 17
    iget-boolean v3, v3, Landroidx/media3/exoplayer/mediacodec/w;->k:Z

    .line 19
    if-eqz v3, :cond_0

    .line 21
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    const/16 v4, 0x23

    .line 25
    if-lt v3, v4, :cond_0

    .line 27
    const/16 v3, 0x8

    .line 29
    goto :goto_1

    .line 30
    :catch_0
    move-exception p1

    .line 31
    :goto_0
    move-object v0, v1

    .line 32
    goto :goto_2

    .line 33
    :catch_1
    move-exception p1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v3, 0x0

    .line 36
    :goto_1
    iget-object v4, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->b:Landroid/media/MediaFormat;

    .line 38
    iget-object v5, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->e:Landroid/media/MediaCrypto;

    .line 40
    invoke-virtual {v1, v4, v2, v5, v3}, Landroid/media/MediaCodec;->configure(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    .line 43
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 46
    const-string v2, "startCodec"

    .line 48
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 51
    invoke-virtual {v1}, Landroid/media/MediaCodec;->start()V

    .line 54
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 57
    new-instance v2, Landroidx/media3/exoplayer/mediacodec/s0;

    .line 59
    iget-object p1, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->f:Landroidx/media3/exoplayer/mediacodec/s;

    .line 61
    invoke-direct {v2, v1, p1, v0}, Landroidx/media3/exoplayer/mediacodec/s0;-><init>(Landroid/media/MediaCodec;Landroidx/media3/exoplayer/mediacodec/s;Landroidx/media3/exoplayer/mediacodec/s0$a;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 64
    return-object v2

    .line 65
    :catch_2
    move-exception p1

    .line 66
    goto :goto_2

    .line 67
    :catch_3
    move-exception p1

    .line 68
    :goto_2
    if-eqz v0, :cond_1

    .line 70
    invoke-virtual {v0}, Landroid/media/MediaCodec;->release()V

    .line 73
    :cond_1
    throw p1
.end method

.method protected c(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroid/media/MediaCodec;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->a:Landroidx/media3/exoplayer/mediacodec/w;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object p1, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->a:Landroidx/media3/exoplayer/mediacodec/w;

    .line 8
    iget-object p1, p1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    const-string v1, "createCodec:"

    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 27
    invoke-static {p1}, Landroid/media/MediaCodec;->createByCodecName(Ljava/lang/String;)Landroid/media/MediaCodec;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 34
    return-object p1
.end method

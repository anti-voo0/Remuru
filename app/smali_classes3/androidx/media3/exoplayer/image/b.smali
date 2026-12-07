.class public final Landroidx/media3/exoplayer/image/b;
.super Ljava/lang/Object;
.source "ExternallyLoadedImageDecoder.java"

# interfaces
.implements Landroidx/media3/exoplayer/image/c;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/image/b$b;,
        Landroidx/media3/exoplayer/image/b$c;,
        Landroidx/media3/exoplayer/image/b$d;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/image/b$b;

.field private final b:Landroidx/media3/decoder/DecoderInputBuffer;

.field private final c:Landroidx/media3/exoplayer/image/e;

.field private d:Lcom/google/common/util/concurrent/t1;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/util/concurrent/t1<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field private e:J

.field private f:Z


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/image/b$b;)V
    .locals 2

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/image/b;->a:Landroidx/media3/exoplayer/image/b$b;

    .line 4
    new-instance p1, Landroidx/media3/decoder/DecoderInputBuffer;

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 5
    invoke-direct {p1, v1, v0}, Landroidx/media3/decoder/DecoderInputBuffer;-><init>(II)V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/image/b;->b:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 7
    new-instance p1, Landroidx/media3/exoplayer/image/b$a;

    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/image/b$a;-><init>(Landroidx/media3/exoplayer/image/b;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/image/b;->c:Landroidx/media3/exoplayer/image/e;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/image/b$b;Landroidx/media3/exoplayer/image/b$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/image/b;-><init>(Landroidx/media3/exoplayer/image/b$b;)V

    return-void
.end method

.method private h()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/image/b;->d:Lcom/google/common/util/concurrent/t1;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Landroidx/media3/exoplayer/image/b;->d:Lcom/google/common/util/concurrent/t1;

    .line 12
    :cond_0
    iput-boolean v1, p0, Landroidx/media3/exoplayer/image/b;->f:Z

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/image/b;->b:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 16
    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/image/b;->c:Landroidx/media3/exoplayer/image/e;

    .line 21
    invoke-virtual {v0}, Landroidx/media3/decoder/e;->p()V

    .line 24
    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/image/e;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/image/ImageDecoderException;
        }
    .end annotation

    .prologue
    .line 2
    iget-boolean v0, p0, Landroidx/media3/exoplayer/image/b;->f:Z

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/image/b;->c:Landroidx/media3/exoplayer/image/e;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroidx/media3/decoder/a;->e(I)V

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Landroidx/media3/exoplayer/image/b;->f:Z

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/image/b;->c:Landroidx/media3/exoplayer/image/e;

    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/image/b;->d:Lcom/google/common/util/concurrent/t1;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_3

    .line 7
    :cond_1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/image/b;->c:Landroidx/media3/exoplayer/image/e;

    iget-object v2, p0, Landroidx/media3/exoplayer/image/b;->d:Lcom/google/common/util/concurrent/t1;

    invoke-static {v2}, Lcom/google/common/util/concurrent/h1;->j(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/Bitmap;

    iput-object v2, v0, Landroidx/media3/exoplayer/image/e;->e:Landroid/graphics/Bitmap;

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/image/b;->c:Landroidx/media3/exoplayer/image/e;

    iget-wide v2, p0, Landroidx/media3/exoplayer/image/b;->e:J

    iput-wide v2, v0, Landroidx/media3/decoder/e;->b:J
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iput-object v1, p0, Landroidx/media3/exoplayer/image/b;->d:Lcom/google/common/util/concurrent/t1;

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_1

    .line 10
    :goto_0
    :try_start_1
    new-instance v2, Landroidx/media3/exoplayer/image/ImageDecoderException;

    .line 11
    invoke-direct {v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 12
    throw v2

    .line 13
    :goto_1
    new-instance v2, Landroidx/media3/exoplayer/image/ImageDecoderException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    .line 14
    invoke-direct {v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 15
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    :goto_2
    iput-object v1, p0, Landroidx/media3/exoplayer/image/b;->d:Lcom/google/common/util/concurrent/t1;

    .line 17
    throw v0

    :cond_2
    :goto_3
    return-object v1
.end method

.method public bridge synthetic a()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/image/b;->a()Landroidx/media3/exoplayer/image/e;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/decoder/DecoderInputBuffer;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/image/b;->e(Landroidx/media3/decoder/DecoderInputBuffer;)V

    .line 6
    return-void
.end method

.method public c(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public bridge synthetic d()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/image/b;->g()Landroidx/media3/decoder/DecoderInputBuffer;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public e(Landroidx/media3/decoder/DecoderInputBuffer;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->j()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Landroidx/media3/exoplayer/image/b;->f:Z

    .line 10
    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p1, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->hasArray()Z

    .line 22
    move-result v1

    .line 23
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 26
    new-instance v1, Ljava/lang/String;

    .line 28
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 35
    move-result v3

    .line 36
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 39
    move-result v0

    .line 40
    sget-object v4, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 42
    invoke-direct {v1, v2, v3, v0, v4}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 45
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 48
    move-result-object v0

    .line 49
    iget-object v1, p0, Landroidx/media3/exoplayer/image/b;->a:Landroidx/media3/exoplayer/image/b$b;

    .line 51
    new-instance v2, Landroidx/media3/exoplayer/image/b$c;

    .line 53
    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/image/b$c;-><init>(Landroid/net/Uri;)V

    .line 56
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/image/b$b;->a(Landroidx/media3/exoplayer/image/b$c;)Lcom/google/common/util/concurrent/t1;

    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Landroidx/media3/exoplayer/image/b;->d:Lcom/google/common/util/concurrent/t1;

    .line 62
    iget-wide v0, p1, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 64
    iput-wide v0, p0, Landroidx/media3/exoplayer/image/b;->e:J

    .line 66
    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 69
    return-void
.end method

.method public flush()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/image/b;->h()V

    .line 4
    return-void
.end method

.method public g()Landroidx/media3/decoder/DecoderInputBuffer;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/image/b;->d:Lcom/google/common/util/concurrent/t1;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/image/b;->b:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "externallyLoadedImageDecoder"

    .line 3
    return-object v0
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/image/b;->h()V

    .line 4
    return-void
.end method

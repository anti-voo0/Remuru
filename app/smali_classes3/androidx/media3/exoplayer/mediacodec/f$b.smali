.class public final Landroidx/media3/exoplayer/mediacodec/f$b;
.super Ljava/lang/Object;
.source "AsynchronousMediaCodecAdapter.java"

# interfaces
.implements Landroidx/media3/exoplayer/mediacodec/u$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/mediacodec/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final b:Lcom/google/common/base/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroid/os/HandlerThread;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Lcom/google/common/base/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroid/os/HandlerThread;",
            ">;"
        }
    .end annotation
.end field

.field private d:Z

.field private e:Z


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/g;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/mediacodec/g;-><init>(I)V

    new-instance v1, Landroidx/media3/exoplayer/mediacodec/h;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/mediacodec/h;-><init>(I)V

    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/mediacodec/f$b;-><init>(Lcom/google/common/base/s0;Lcom/google/common/base/s0;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/common/base/s0;Lcom/google/common/base/s0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/base/s0<",
            "Landroid/os/HandlerThread;",
            ">;",
            "Lcom/google/common/base/s0<",
            "Landroid/os/HandlerThread;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/f$b;->b:Lcom/google/common/base/s0;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/mediacodec/f$b;->c:Lcom/google/common/base/s0;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/f$b;->d:Z

    return-void
.end method

.method public static synthetic c(I)Landroid/os/HandlerThread;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroid/os/HandlerThread;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/mediacodec/f;->q(I)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 10
    return-object v0
.end method

.method public static synthetic d(I)Landroid/os/HandlerThread;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroid/os/HandlerThread;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/mediacodec/f;->r(I)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 10
    return-object v0
.end method

.method private static h()Z
    .locals 2
    .annotation build Landroidx/annotation/k;
        api = 0x24
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x24

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method


# virtual methods
.method public bridge synthetic a(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroidx/media3/exoplayer/mediacodec/u;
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
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/mediacodec/f$b;->e(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroidx/media3/exoplayer/mediacodec/f;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroidx/media3/exoplayer/mediacodec/f;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "createCodec:"

    .line 3
    iget-object v1, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->a:Landroidx/media3/exoplayer/mediacodec/w;

    .line 5
    iget-object v1, v1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 7
    const/4 v2, 0x0

    .line 8
    :try_start_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 23
    invoke-static {v1}, Landroid/media/MediaCodec;->createByCodecName(Ljava/lang/String;)Landroid/media/MediaCodec;

    .line 26
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 27
    :try_start_1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/f$b;->d:Z

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/f$b;->h()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/t0;

    .line 39
    invoke-direct {v0, v4}, Landroidx/media3/exoplayer/mediacodec/t0;-><init>(Landroid/media/MediaCodec;)V

    .line 42
    const/4 v1, 0x4

    .line 43
    :goto_0
    move-object v6, v0

    .line 44
    goto :goto_1

    .line 45
    :catch_0
    move-exception v0

    .line 46
    move-object p1, v0

    .line 47
    goto :goto_3

    .line 48
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/i;

    .line 50
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/f$b;->c:Lcom/google/common/base/s0;

    .line 52
    invoke-interface {v1}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Landroid/os/HandlerThread;

    .line 58
    iget-boolean v3, p0, Landroidx/media3/exoplayer/mediacodec/f$b;->e:Z

    .line 60
    invoke-direct {v0, v4, v1, v3}, Landroidx/media3/exoplayer/mediacodec/i;-><init>(Landroid/media/MediaCodec;Landroid/os/HandlerThread;Z)V

    .line 63
    const/4 v1, 0x0

    .line 64
    goto :goto_0

    .line 65
    :goto_1
    new-instance v3, Landroidx/media3/exoplayer/mediacodec/f;

    .line 67
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/f$b;->b:Lcom/google/common/base/s0;

    .line 69
    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 72
    move-result-object v0

    .line 73
    move-object v5, v0

    .line 74
    check-cast v5, Landroid/os/HandlerThread;

    .line 76
    iget-object v7, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->f:Landroidx/media3/exoplayer/mediacodec/s;

    .line 78
    const/4 v8, 0x0

    .line 79
    invoke-direct/range {v3 .. v8}, Landroidx/media3/exoplayer/mediacodec/f;-><init>(Landroid/media/MediaCodec;Landroid/os/HandlerThread;Landroidx/media3/exoplayer/mediacodec/v;Landroidx/media3/exoplayer/mediacodec/s;Landroidx/media3/exoplayer/mediacodec/f$a;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 82
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 85
    iget-object v0, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->d:Landroid/view/Surface;

    .line 87
    if-nez v0, :cond_1

    .line 89
    iget-object v2, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->a:Landroidx/media3/exoplayer/mediacodec/w;

    .line 91
    iget-boolean v2, v2, Landroidx/media3/exoplayer/mediacodec/w;->k:Z

    .line 93
    if-eqz v2, :cond_1

    .line 95
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 97
    const/16 v5, 0x23

    .line 99
    if-lt v2, v5, :cond_1

    .line 101
    or-int/lit8 v1, v1, 0x8

    .line 103
    goto :goto_2

    .line 104
    :catch_1
    move-exception v0

    .line 105
    move-object p1, v0

    .line 106
    move-object v2, v3

    .line 107
    goto :goto_3

    .line 108
    :cond_1
    :goto_2
    iget-object v2, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->b:Landroid/media/MediaFormat;

    .line 110
    iget-object p1, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->e:Landroid/media/MediaCrypto;

    .line 112
    invoke-static {v3, v2, v0, p1, v1}, Landroidx/media3/exoplayer/mediacodec/f;->p(Landroidx/media3/exoplayer/mediacodec/f;Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 115
    return-object v3

    .line 116
    :catch_2
    move-exception v0

    .line 117
    move-object p1, v0

    .line 118
    move-object v4, v2

    .line 119
    :goto_3
    if-nez v2, :cond_2

    .line 121
    if-eqz v4, :cond_3

    .line 123
    invoke-virtual {v4}, Landroid/media/MediaCodec;->release()V

    .line 126
    goto :goto_4

    .line 127
    :cond_2
    invoke-virtual {v2}, Landroidx/media3/exoplayer/mediacodec/f;->release()V

    .line 130
    :cond_3
    :goto_4
    throw p1
.end method

.method public f(Z)V
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/f$b;->d:Z

    .line 3
    return-void
.end method

.method public g(Z)V
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/f$b;->e:Z

    .line 3
    return-void
.end method

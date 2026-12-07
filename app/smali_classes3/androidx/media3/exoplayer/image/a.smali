.class public final Landroidx/media3/exoplayer/image/a;
.super Landroidx/media3/decoder/g;
.source "BitmapFactoryImageDecoder.java"

# interfaces
.implements Landroidx/media3/exoplayer/image/c;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/image/a$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/media3/decoder/g<",
        "Landroidx/media3/decoder/DecoderInputBuffer;",
        "Landroidx/media3/exoplayer/image/e;",
        "Landroidx/media3/exoplayer/image/ImageDecoderException;",
        ">;",
        "Landroidx/media3/exoplayer/image/c;"
    }
.end annotation


# instance fields
.field private final o:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final p:I


# direct methods
.method private constructor <init>(Landroid/content/Context;I)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x1

    .line 2
    new-array v1, v0, [Landroidx/media3/decoder/DecoderInputBuffer;

    new-array v0, v0, [Landroidx/media3/exoplayer/image/e;

    invoke-direct {p0, v1, v0}, Landroidx/media3/decoder/g;-><init>([Landroidx/media3/decoder/DecoderInputBuffer;[Landroidx/media3/decoder/e;)V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/image/a;->o:Landroid/content/Context;

    .line 4
    iput p2, p0, Landroidx/media3/exoplayer/image/a;->p:I

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;ILandroidx/media3/exoplayer/image/a$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/image/a;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method static synthetic x(Landroidx/media3/exoplayer/image/a;Landroidx/media3/decoder/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/decoder/g;->t(Landroidx/media3/decoder/e;)V

    .line 4
    return-void
.end method


# virtual methods
.method protected A(Landroidx/media3/decoder/DecoderInputBuffer;Landroidx/media3/exoplayer/image/e;Z)Landroidx/media3/exoplayer/image/ImageDecoderException;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object p3, p1, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 3
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->hasArray()Z

    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 13
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-nez v0, :cond_0

    .line 20
    move v0, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 26
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/image/a;->p:I

    .line 28
    const/4 v2, -0x1

    .line 29
    if-eq v0, v2, :cond_1

    .line 31
    goto :goto_2

    .line 32
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/image/a;->o:Landroid/content/Context;

    .line 34
    if-eqz v0, :cond_4

    .line 36
    invoke-static {v0}, Landroidx/media3/common/util/r1;->q0(Landroid/content/Context;)Landroid/graphics/Point;

    .line 39
    move-result-object v0

    .line 40
    iget v3, v0, Landroid/graphics/Point;->x:I

    .line 42
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 44
    iget-object v4, p1, Landroidx/media3/decoder/DecoderInputBuffer;->b:Landroidx/media3/common/m0;

    .line 46
    if-eqz v4, :cond_3

    .line 48
    iget v5, v4, Landroidx/media3/common/m0;->O:I

    .line 50
    if-eq v5, v2, :cond_2

    .line 52
    mul-int/2addr v3, v5

    .line 53
    :cond_2
    iget v4, v4, Landroidx/media3/common/m0;->P:I

    .line 55
    if-eq v4, v2, :cond_3

    .line 57
    mul-int/2addr v0, v4

    .line 58
    goto :goto_1

    .line 59
    :catch_0
    move-exception p1

    .line 60
    goto :goto_3

    .line 61
    :catch_1
    move-exception p1

    .line 62
    goto :goto_4

    .line 63
    :cond_3
    :goto_1
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 66
    move-result v0

    .line 67
    mul-int/lit8 v0, v0, 0x2

    .line 69
    sub-int/2addr v0, v1

    .line 70
    goto :goto_2

    .line 71
    :cond_4
    const/16 v0, 0x1000

    .line 73
    :goto_2
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->array()[B

    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p3}, Ljava/nio/Buffer;->remaining()I

    .line 80
    move-result p3

    .line 81
    const/4 v2, 0x0

    .line 82
    invoke-static {v1, p3, v2, v0}, Landroidx/media3/datasource/f;->a([BILandroid/graphics/BitmapFactory$Options;I)Landroid/graphics/Bitmap;

    .line 85
    move-result-object p3

    .line 86
    iput-object p3, p2, Landroidx/media3/exoplayer/image/e;->e:Landroid/graphics/Bitmap;
    :try_end_0
    .catch Landroidx/media3/common/ParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    iget-wide v0, p1, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 90
    iput-wide v0, p2, Landroidx/media3/decoder/e;->b:J

    .line 92
    return-object v2

    .line 93
    :goto_3
    new-instance p2, Landroidx/media3/exoplayer/image/ImageDecoderException;

    .line 95
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 98
    return-object p2

    .line 99
    :goto_4
    new-instance p2, Landroidx/media3/exoplayer/image/ImageDecoderException;

    .line 101
    const-string p3, "Could not decode image data with BitmapFactory."

    .line 103
    invoke-direct {p2, p3, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 106
    return-object p2
.end method

.method public bridge synthetic a()Landroidx/media3/exoplayer/image/e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/image/ImageDecoderException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/decoder/g;->o()Landroidx/media3/decoder/e;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/media3/exoplayer/image/e;

    .line 7
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "BitmapFactoryImageDecoder"

    .line 3
    return-object v0
.end method

.method protected i()Landroidx/media3/decoder/DecoderInputBuffer;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/decoder/DecoderInputBuffer;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v2, v1}, Landroidx/media3/decoder/DecoderInputBuffer;-><init>(II)V

    .line 8
    return-object v0
.end method

.method protected j()Landroidx/media3/decoder/e;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/image/a$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/image/a$a;-><init>(Landroidx/media3/exoplayer/image/a;)V

    .line 6
    return-object v0
.end method

.method protected bridge synthetic k(Ljava/lang/Throwable;)Landroidx/media3/decoder/DecoderException;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/image/a;->z(Ljava/lang/Throwable;)Landroidx/media3/exoplayer/image/ImageDecoderException;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected bridge synthetic l(Landroidx/media3/decoder/DecoderInputBuffer;Landroidx/media3/decoder/e;Z)Landroidx/media3/decoder/DecoderException;
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Landroidx/media3/exoplayer/image/e;

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/image/a;->A(Landroidx/media3/decoder/DecoderInputBuffer;Landroidx/media3/exoplayer/image/e;Z)Landroidx/media3/exoplayer/image/ImageDecoderException;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method protected y()Landroidx/media3/exoplayer/image/e;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/image/a$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/image/a$a;-><init>(Landroidx/media3/exoplayer/image/a;)V

    .line 6
    return-object v0
.end method

.method protected z(Ljava/lang/Throwable;)Landroidx/media3/exoplayer/image/ImageDecoderException;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/image/ImageDecoderException;

    .line 3
    const-string v1, "Unexpected decode error"

    .line 5
    invoke-direct {v0, v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    return-object v0
.end method

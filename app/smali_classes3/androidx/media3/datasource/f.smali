.class public final Landroidx/media3/datasource/f;
.super Ljava/lang/Object;
.source "BitmapUtil.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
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

.method public static a([BILandroid/graphics/BitmapFactory$Options;I)Landroid/graphics/Bitmap;
    .locals 10
    .param p2    # Landroid/graphics/BitmapFactory$Options;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-eq p3, v0, :cond_1

    .line 6
    if-nez p2, :cond_0

    .line 8
    new-instance p2, Landroid/graphics/BitmapFactory$Options;

    .line 10
    invoke-direct {p2}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 13
    :cond_0
    iput-boolean v1, p2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 15
    invoke-static {p0, v2, p1, p2}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 18
    iget v0, p2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 20
    iget v3, p2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 22
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 25
    move-result v0

    .line 26
    iput-boolean v2, p2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 28
    iput v1, p2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 30
    :goto_0
    if-le v0, p3, :cond_1

    .line 32
    iget v3, p2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 34
    mul-int/lit8 v3, v3, 0x2

    .line 36
    iput v3, p2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 38
    div-int/lit8 v0, v0, 0x2

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {p0, v2, p1, p2}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 44
    move-result-object v3

    .line 45
    if-eqz p2, :cond_2

    .line 47
    iput v1, p2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 49
    :cond_2
    if-eqz v3, :cond_4

    .line 51
    new-instance p1, Ljava/io/ByteArrayInputStream;

    .line 53
    invoke-direct {p1, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 56
    :try_start_0
    new-instance p0, Landroidx/exifinterface/media/b;

    .line 58
    invoke-direct {p0, p1, v2}, Landroidx/exifinterface/media/b;-><init>(Ljava/io/InputStream;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 64
    invoke-virtual {p0}, Landroidx/exifinterface/media/b;->B()I

    .line 67
    move-result p0

    .line 68
    if-eqz p0, :cond_3

    .line 70
    new-instance v8, Landroid/graphics/Matrix;

    .line 72
    invoke-direct {v8}, Landroid/graphics/Matrix;-><init>()V

    .line 75
    int-to-float p0, p0

    .line 76
    invoke-virtual {v8, p0}, Landroid/graphics/Matrix;->postRotate(F)Z

    .line 79
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 82
    move-result v6

    .line 83
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 86
    move-result v7

    .line 87
    const/4 v9, 0x0

    .line 88
    const/4 v4, 0x0

    .line 89
    const/4 v5, 0x0

    .line 90
    invoke-static/range {v3 .. v9}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :cond_3
    return-object v3

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    move-object p0, v0

    .line 98
    :try_start_1
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 101
    goto :goto_1

    .line 102
    :catchall_1
    move-exception v0

    .line 103
    move-object p1, v0

    .line 104
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 107
    :goto_1
    throw p0

    .line 108
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 110
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 113
    const-string p1, "Could not decode image data"

    .line 115
    invoke-static {p1, p0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 118
    move-result-object p0

    .line 119
    throw p0
.end method

.method public static b(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1f

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/media3/datasource/e;->a(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 10
    move-result-object p0

    .line 11
    :cond_0
    return-object p0
.end method

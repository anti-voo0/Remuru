.class public final Lcoil3/decode/r;
.super Ljava/lang/Object;
.source "ExifUtils.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nExifUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExifUtils.kt\ncoil3/decode/ExifUtils\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,114:1\n95#2:115\n95#2:116\n43#2,3:117\n*S KotlinDebug\n*F\n+ 1 ExifUtils.kt\ncoil3/decode/ExifUtils\n*L\n60#1:115\n62#1:116\n65#1:117,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\u000b\u001a\u00020\n2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcoil3/decode/r;",
        "",
        "<init>",
        "()V",
        "",
        "mimeType",
        "Lokio/n;",
        "source",
        "Lcoil3/decode/q;",
        "strategy",
        "Lcoil3/decode/l;",
        "a",
        "(Ljava/lang/String;Lokio/n;Lcoil3/decode/q;)Lcoil3/decode/l;",
        "Landroid/graphics/Bitmap;",
        "inBitmap",
        "exifData",
        "b",
        "(Landroid/graphics/Bitmap;Lcoil3/decode/l;)Landroid/graphics/Bitmap;",
        "Landroid/graphics/Paint;",
        "Landroid/graphics/Paint;",
        "paint",
        "coil-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nExifUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExifUtils.kt\ncoil3/decode/ExifUtils\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,114:1\n95#2:115\n95#2:116\n43#2,3:117\n*S KotlinDebug\n*F\n+ 1 ExifUtils.kt\ncoil3/decode/ExifUtils\n*L\n60#1:115\n62#1:116\n65#1:117,3\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Lcoil3/decode/r;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroid/graphics/Paint;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcoil3/decode/r;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcoil3/decode/r;->a:Lcoil3/decode/r;

    .line 8
    new-instance v0, Landroid/graphics/Paint;

    .line 10
    const/4 v1, 0x3

    .line 11
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 14
    sput-object v0, Lcoil3/decode/r;->b:Landroid/graphics/Paint;

    .line 16
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lokio/n;Lcoil3/decode/q;)Lcoil3/decode/l;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lokio/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lcoil3/decode/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p3, p1, p2}, Lcoil3/decode/q;->e(Ljava/lang/String;Lokio/n;)Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    new-instance p1, Landroidx/exifinterface/media/b;

    .line 9
    new-instance p3, Lcoil3/decode/m;

    .line 11
    invoke-interface {p2}, Lokio/n;->peek()Lokio/n;

    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lokio/w0;

    .line 17
    invoke-virtual {p2}, Lokio/w0;->r0()Ljava/io/InputStream;

    .line 20
    move-result-object p2

    .line 21
    invoke-direct {p3, p2}, Lcoil3/decode/m;-><init>(Ljava/io/InputStream;)V

    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-direct {p1, p3, p2}, Landroidx/exifinterface/media/b;-><init>(Ljava/io/InputStream;I)V

    .line 28
    new-instance p2, Lcoil3/decode/l;

    .line 30
    invoke-virtual {p1}, Landroidx/exifinterface/media/b;->Q()Z

    .line 33
    move-result p3

    .line 34
    invoke-virtual {p1}, Landroidx/exifinterface/media/b;->B()I

    .line 37
    move-result p1

    .line 38
    invoke-direct {p2, p3, p1}, Lcoil3/decode/l;-><init>(ZI)V

    .line 41
    return-object p2

    .line 42
    :cond_0
    sget-object p1, Lcoil3/decode/l;->d:Lcoil3/decode/l;

    .line 44
    return-object p1
.end method

.method public final b(Landroid/graphics/Bitmap;Lcoil3/decode/l;)Landroid/graphics/Bitmap;
    .locals 5
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcoil3/decode/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lcoil3/decode/l;->b()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p2}, Lcoil3/decode/l;->a()I

    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object p1

    .line 15
    :cond_1
    :goto_0
    new-instance v0, Landroid/graphics/Matrix;

    .line 17
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 20
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 23
    move-result v1

    .line 24
    int-to-float v1, v1

    .line 25
    const/high16 v2, 0x40000000    # 2.0f

    .line 27
    div-float/2addr v1, v2

    .line 28
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 31
    move-result v3

    .line 32
    int-to-float v3, v3

    .line 33
    div-float/2addr v3, v2

    .line 34
    invoke-virtual {p2}, Lcoil3/decode/l;->b()Z

    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_2

    .line 40
    const/high16 v2, -0x40800000    # -1.0f

    .line 42
    const/high16 v4, 0x3f800000    # 1.0f

    .line 44
    invoke-virtual {v0, v2, v4, v1, v3}, Landroid/graphics/Matrix;->postScale(FFFF)Z

    .line 47
    :cond_2
    invoke-virtual {p2}, Lcoil3/decode/l;->a()I

    .line 50
    move-result v2

    .line 51
    if-lez v2, :cond_3

    .line 53
    invoke-virtual {p2}, Lcoil3/decode/l;->a()I

    .line 56
    move-result v2

    .line 57
    int-to-float v2, v2

    .line 58
    invoke-virtual {v0, v2, v1, v3}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 61
    :cond_3
    new-instance v1, Landroid/graphics/RectF;

    .line 63
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 66
    move-result v2

    .line 67
    int-to-float v2, v2

    .line 68
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 71
    move-result v3

    .line 72
    int-to-float v3, v3

    .line 73
    const/4 v4, 0x0

    .line 74
    invoke-direct {v1, v4, v4, v2, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 77
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 80
    iget v2, v1, Landroid/graphics/RectF;->left:F

    .line 82
    cmpg-float v3, v2, v4

    .line 84
    if-nez v3, :cond_4

    .line 86
    iget v3, v1, Landroid/graphics/RectF;->top:F

    .line 88
    cmpg-float v3, v3, v4

    .line 90
    if-nez v3, :cond_4

    .line 92
    goto :goto_1

    .line 93
    :cond_4
    neg-float v2, v2

    .line 94
    iget v1, v1, Landroid/graphics/RectF;->top:F

    .line 96
    neg-float v1, v1

    .line 97
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 100
    :goto_1
    invoke-static {p2}, Lcoil3/decode/s;->b(Lcoil3/decode/l;)Z

    .line 103
    move-result p2

    .line 104
    if-eqz p2, :cond_6

    .line 106
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 109
    move-result p2

    .line 110
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 113
    move-result v1

    .line 114
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 117
    move-result-object v2

    .line 118
    if-nez v2, :cond_5

    .line 120
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 122
    :cond_5
    invoke-static {p2, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 125
    move-result-object p2

    .line 126
    goto :goto_2

    .line 127
    :cond_6
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 130
    move-result p2

    .line 131
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 134
    move-result v1

    .line 135
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 138
    move-result-object v2

    .line 139
    if-nez v2, :cond_7

    .line 141
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 143
    :cond_7
    invoke-static {p2, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 146
    move-result-object p2

    .line 147
    :goto_2
    new-instance v1, Landroid/graphics/Canvas;

    .line 149
    invoke-direct {v1, p2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 152
    sget-object v2, Lcoil3/decode/r;->b:Landroid/graphics/Paint;

    .line 154
    invoke-virtual {v1, p1, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 157
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 160
    return-object p2
.end method

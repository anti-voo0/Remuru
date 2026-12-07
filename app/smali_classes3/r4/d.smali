.class public final Lr4/d;
.super Ljava/lang/Object;
.source "VideoFrameDecoder.kt"

# interfaces
.implements Lcoil3/decode/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr4/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nVideoFrameDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFrameDecoder.kt\ncoil3/video/VideoFrameDecoder\n+ 2 utils.kt\ncoil3/video/internal/UtilsKt\n+ 3 collections.kt\ncoil3/util/CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n+ 6 Dimension.kt\ncoil3/size/DimensionKt\n+ 7 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,273:1\n11#2,2:274\n15#2,4:281\n23#3,3:276\n1#4:279\n28#5:280\n43#6:285\n43#6:286\n43#6:291\n43#6:292\n95#7:287\n43#7,3:288\n*S KotlinDebug\n*F\n+ 1 VideoFrameDecoder.kt\ncoil3/video/VideoFrameDecoder\n*L\n52#1:274,2\n52#1:281,4\n69#1:276,3\n147#1:280\n178#1:285\n179#1:286\n211#1:291\n212#1:292\n190#1:287\n191#1:288,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u0019*\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0004\u0008\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010 \u00a8\u0006!"
    }
    d2 = {
        "Lr4/d;",
        "Lcoil3/decode/k;",
        "Lcoil3/decode/u;",
        "source",
        "Lcoil3/request/p;",
        "options",
        "<init>",
        "(Lcoil3/decode/u;Lcoil3/request/p;)V",
        "Landroid/media/MediaMetadataRetriever;",
        "retriever",
        "",
        "b",
        "(Landroid/media/MediaMetadataRetriever;)J",
        "Landroid/graphics/Bitmap;",
        "inBitmap",
        "Lcoil3/size/i;",
        "size",
        "e",
        "(Landroid/graphics/Bitmap;Lcoil3/size/i;)Landroid/graphics/Bitmap;",
        "bitmap",
        "",
        "c",
        "(Landroid/graphics/Bitmap;Lcoil3/request/p;)Z",
        "d",
        "(Landroid/graphics/Bitmap;Lcoil3/request/p;Lcoil3/size/i;)Z",
        "",
        "f",
        "(Landroid/media/MediaMetadataRetriever;Lcoil3/decode/u;)V",
        "Lcoil3/decode/i;",
        "a",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcoil3/decode/u;",
        "Lcoil3/request/p;",
        "coil-video_release"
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
        "SMAP\nVideoFrameDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFrameDecoder.kt\ncoil3/video/VideoFrameDecoder\n+ 2 utils.kt\ncoil3/video/internal/UtilsKt\n+ 3 collections.kt\ncoil3/util/CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n+ 6 Dimension.kt\ncoil3/size/DimensionKt\n+ 7 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,273:1\n11#2,2:274\n15#2,4:281\n23#3,3:276\n1#4:279\n28#5:280\n43#6:285\n43#6:286\n43#6:291\n43#6:292\n95#7:287\n43#7,3:288\n*S KotlinDebug\n*F\n+ 1 VideoFrameDecoder.kt\ncoil3/video/VideoFrameDecoder\n*L\n52#1:274,2\n52#1:281,4\n69#1:276,3\n147#1:280\n178#1:285\n179#1:286\n211#1:291\n212#1:292\n190#1:287\n191#1:288,3\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lcoil3/decode/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lcoil3/request/p;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcoil3/decode/u;Lcoil3/request/p;)V
    .locals 0
    .param p1    # Lcoil3/decode/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcoil3/request/p;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lr4/d;->a:Lcoil3/decode/u;

    .line 6
    iput-object p2, p0, Lr4/d;->b:Lcoil3/request/p;

    .line 8
    return-void
.end method

.method private final b(Landroid/media/MediaMetadataRetriever;)J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lr4/d;->b:Lcoil3/request/p;

    .line 3
    invoke-static {v0}, Lr4/a;->e(Lcoil3/request/p;)J

    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 9
    cmp-long v4, v0, v2

    .line 11
    if-ltz v4, :cond_0

    .line 13
    return-wide v0

    .line 14
    :cond_0
    iget-object v0, p0, Lr4/d;->b:Lcoil3/request/p;

    .line 16
    invoke-static {v0}, Lr4/a;->k(Lcoil3/request/p;)D

    .line 19
    move-result-wide v0

    .line 20
    const-wide/16 v4, 0x0

    .line 22
    cmpl-double v4, v0, v4

    .line 24
    if-ltz v4, :cond_2

    .line 26
    const/16 v4, 0x9

    .line 28
    invoke-virtual {p1, v4}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_1

    .line 34
    invoke-static {p1}, Lkotlin/text/StringsKt;->r1(Ljava/lang/String;)Ljava/lang/Long;

    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_1

    .line 40
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 43
    move-result-wide v2

    .line 44
    :cond_1
    const/16 p1, 0x3e8

    .line 46
    int-to-long v4, p1

    .line 47
    long-to-double v2, v2

    .line 48
    mul-double/2addr v0, v2

    .line 49
    invoke-static {v0, v1}, Lkotlin/math/MathKt;->M0(D)J

    .line 52
    move-result-wide v0

    .line 53
    mul-long/2addr v0, v4

    .line 54
    return-wide v0

    .line 55
    :cond_2
    return-wide v2
.end method

.method private final c(Landroid/graphics/Bitmap;Lcoil3/request/p;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 7
    if-ne p1, v0, :cond_1

    .line 9
    invoke-static {p2}, Lcoil3/request/k;->F(Lcoil3/request/p;)Landroid/graphics/Bitmap$Config;

    .line 12
    move-result-object p1

    .line 13
    if-ne p1, v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1

    .line 18
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method private final d(Landroid/graphics/Bitmap;Lcoil3/request/p;Lcoil3/size/i;)Z
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p2}, Lcoil3/request/p;->j()Lcoil3/size/c;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcoil3/size/c;->INEXACT:Lcoil3/size/c;

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    return v2

    .line 11
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 18
    move-result v1

    .line 19
    invoke-virtual {p3}, Lcoil3/size/i;->f()Lcoil3/size/a;

    .line 22
    move-result-object v3

    .line 23
    instance-of v4, v3, Lcoil3/size/a$a;

    .line 25
    if-eqz v4, :cond_1

    .line 27
    check-cast v3, Lcoil3/size/a$a;

    .line 29
    invoke-virtual {v3}, Lcoil3/size/a$a;->h()I

    .line 32
    move-result v3

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 37
    move-result v3

    .line 38
    :goto_0
    invoke-virtual {p3}, Lcoil3/size/i;->e()Lcoil3/size/a;

    .line 41
    move-result-object p3

    .line 42
    instance-of v4, p3, Lcoil3/size/a$a;

    .line 44
    if-eqz v4, :cond_2

    .line 46
    check-cast p3, Lcoil3/size/a$a;

    .line 48
    invoke-virtual {p3}, Lcoil3/size/a$a;->h()I

    .line 51
    move-result p1

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 56
    move-result p1

    .line 57
    :goto_1
    invoke-virtual {p2}, Lcoil3/request/p;->k()Lcoil3/size/f;

    .line 60
    move-result-object p2

    .line 61
    invoke-static {v0, v1, v3, p1, p2}, Lcoil3/decode/j;->d(IIIILcoil3/size/f;)D

    .line 64
    move-result-wide p1

    .line 65
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 67
    cmpg-double p1, p1, v0

    .line 69
    if-nez p1, :cond_3

    .line 71
    return v2

    .line 72
    :cond_3
    const/4 p1, 0x0

    .line 73
    return p1
.end method

.method private final e(Landroid/graphics/Bitmap;Lcoil3/size/i;)Landroid/graphics/Bitmap;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lr4/d;->b:Lcoil3/request/p;

    .line 3
    invoke-direct {p0, p1, v0}, Lr4/d;->c(Landroid/graphics/Bitmap;Lcoil3/request/p;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lr4/d;->b:Lcoil3/request/p;

    .line 11
    invoke-direct {p0, p1, v0, p2}, Lr4/d;->d(Landroid/graphics/Bitmap;Lcoil3/request/p;Lcoil3/size/i;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 25
    move-result v1

    .line 26
    invoke-virtual {p2}, Lcoil3/size/i;->f()Lcoil3/size/a;

    .line 29
    move-result-object v2

    .line 30
    instance-of v3, v2, Lcoil3/size/a$a;

    .line 32
    if-eqz v3, :cond_1

    .line 34
    check-cast v2, Lcoil3/size/a$a;

    .line 36
    invoke-virtual {v2}, Lcoil3/size/a$a;->h()I

    .line 39
    move-result v2

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 44
    move-result v2

    .line 45
    :goto_0
    invoke-virtual {p2}, Lcoil3/size/i;->e()Lcoil3/size/a;

    .line 48
    move-result-object p2

    .line 49
    instance-of v3, p2, Lcoil3/size/a$a;

    .line 51
    if-eqz v3, :cond_2

    .line 53
    check-cast p2, Lcoil3/size/a$a;

    .line 55
    invoke-virtual {p2}, Lcoil3/size/a$a;->h()I

    .line 58
    move-result p2

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 63
    move-result p2

    .line 64
    :goto_1
    iget-object v3, p0, Lr4/d;->b:Lcoil3/request/p;

    .line 66
    invoke-virtual {v3}, Lcoil3/request/p;->k()Lcoil3/size/f;

    .line 69
    move-result-object v3

    .line 70
    invoke-static {v0, v1, v2, p2, v3}, Lcoil3/decode/j;->d(IIIILcoil3/size/f;)D

    .line 73
    move-result-wide v0

    .line 74
    double-to-float p2, v0

    .line 75
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 78
    move-result v0

    .line 79
    int-to-float v0, v0

    .line 80
    mul-float/2addr v0, p2

    .line 81
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 84
    move-result v0

    .line 85
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 88
    move-result v1

    .line 89
    int-to-float v1, v1

    .line 90
    mul-float/2addr v1, p2

    .line 91
    invoke-static {v1}, Lkotlin/math/MathKt;->L0(F)I

    .line 94
    move-result v1

    .line 95
    iget-object v2, p0, Lr4/d;->b:Lcoil3/request/p;

    .line 97
    invoke-static {v2}, Lcoil3/request/k;->F(Lcoil3/request/p;)Landroid/graphics/Bitmap$Config;

    .line 100
    move-result-object v2

    .line 101
    sget-object v3, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 103
    if-ne v2, v3, :cond_3

    .line 105
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 107
    goto :goto_2

    .line 108
    :cond_3
    iget-object v2, p0, Lr4/d;->b:Lcoil3/request/p;

    .line 110
    invoke-static {v2}, Lcoil3/request/k;->F(Lcoil3/request/p;)Landroid/graphics/Bitmap$Config;

    .line 113
    move-result-object v2

    .line 114
    :goto_2
    new-instance v3, Landroid/graphics/Paint;

    .line 116
    const/4 v4, 0x3

    .line 117
    invoke-direct {v3, v4}, Landroid/graphics/Paint;-><init>(I)V

    .line 120
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 123
    move-result-object v0

    .line 124
    new-instance v1, Landroid/graphics/Canvas;

    .line 126
    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 129
    invoke-virtual {v1, p2, p2}, Landroid/graphics/Canvas;->scale(FF)V

    .line 132
    const/4 p2, 0x0

    .line 133
    invoke-virtual {v1, p1, p2, p2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 136
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 139
    return-object v0
.end method

.method private final f(Landroid/media/MediaMetadataRetriever;Lcoil3/decode/u;)V
    .locals 6

    .prologue
    .line 1
    invoke-interface {p2}, Lcoil3/decode/u;->getMetadata()Lcoil3/decode/u$a;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lr4/b$c;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Lr4/b$c;

    .line 11
    invoke-virtual {v0}, Lr4/b$c;->a()Landroid/media/MediaDataSource;

    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p1, p2}, Landroid/media/MediaMetadataRetriever;->setDataSource(Landroid/media/MediaDataSource;)V

    .line 18
    return-void

    .line 19
    :cond_0
    instance-of v1, v0, Lcoil3/decode/a;

    .line 21
    if-eqz v1, :cond_1

    .line 23
    iget-object p2, p0, Lr4/d;->b:Lcoil3/request/p;

    .line 25
    invoke-virtual {p2}, Lcoil3/request/p;->c()Landroid/content/Context;

    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 32
    move-result-object p2

    .line 33
    check-cast v0, Lcoil3/decode/a;

    .line 35
    invoke-virtual {v0}, Lcoil3/decode/a;->a()Ljava/lang/String;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p2, v0}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 42
    move-result-object p2

    .line 43
    :try_start_0
    invoke-virtual {p2}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {p2}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    .line 50
    move-result-wide v2

    .line 51
    invoke-virtual {p2}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    .line 54
    move-result-wide v4

    .line 55
    move-object v0, p1

    .line 56
    invoke-virtual/range {v0 .. v5}, Landroid/media/MediaMetadataRetriever;->setDataSource(Ljava/io/FileDescriptor;JJ)V

    .line 59
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    invoke-interface {p2}, Ljava/io/Closeable;->close()V

    .line 64
    return-void

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    move-object p1, v0

    .line 67
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 68
    :catchall_1
    move-exception v0

    .line 69
    invoke-static {p2, p1}, Lkotlin/io/CloseableKt;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 72
    throw v0

    .line 73
    :cond_1
    instance-of v1, v0, Lcoil3/decode/g;

    .line 75
    if-eqz v1, :cond_2

    .line 77
    iget-object p2, p0, Lr4/d;->b:Lcoil3/request/p;

    .line 79
    invoke-virtual {p2}, Lcoil3/request/p;->c()Landroid/content/Context;

    .line 82
    move-result-object p2

    .line 83
    check-cast v0, Lcoil3/decode/g;

    .line 85
    invoke-virtual {v0}, Lcoil3/decode/g;->b()Lcoil3/l0;

    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0}, Lcoil3/n0;->a(Lcoil3/l0;)Landroid/net/Uri;

    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p1, p2, v0}, Landroid/media/MediaMetadataRetriever;->setDataSource(Landroid/content/Context;Landroid/net/Uri;)V

    .line 96
    return-void

    .line 97
    :cond_2
    instance-of v1, v0, Lcoil3/decode/w;

    .line 99
    if-eqz v1, :cond_3

    .line 101
    new-instance p2, Ljava/lang/StringBuilder;

    .line 103
    const-string v1, "android.resource://"

    .line 105
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 108
    check-cast v0, Lcoil3/decode/w;

    .line 110
    invoke-virtual {v0}, Lcoil3/decode/w;->b()Ljava/lang/String;

    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    const/16 v1, 0x2f

    .line 119
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 122
    invoke-virtual {v0}, Lcoil3/decode/w;->c()I

    .line 125
    move-result v0

    .line 126
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 129
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    move-result-object p2

    .line 133
    invoke-virtual {p1, p2}, Landroid/media/MediaMetadataRetriever;->setDataSource(Ljava/lang/String;)V

    .line 136
    return-void

    .line 137
    :cond_3
    invoke-interface {p2}, Lcoil3/decode/u;->X()Lokio/v;

    .line 140
    move-result-object v0

    .line 141
    sget-object v1, Lokio/v;->b:Lokio/v;

    .line 143
    if-ne v0, v1, :cond_4

    .line 145
    invoke-interface {p2}, Lcoil3/decode/u;->file()Lokio/s0;

    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {p2}, Lokio/s0;->B()Ljava/io/File;

    .line 152
    move-result-object p2

    .line 153
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 156
    move-result-object p2

    .line 157
    invoke-virtual {p1, p2}, Landroid/media/MediaMetadataRetriever;->setDataSource(Ljava/lang/String;)V

    .line 160
    return-void

    .line 161
    :cond_4
    invoke-interface {p2}, Lcoil3/decode/u;->X()Lokio/v;

    .line 164
    move-result-object v0

    .line 165
    invoke-interface {p2}, Lcoil3/decode/u;->file()Lokio/s0;

    .line 168
    move-result-object p2

    .line 169
    invoke-virtual {v0, p2}, Lokio/v;->F(Lokio/s0;)Lokio/t;

    .line 172
    move-result-object p2

    .line 173
    new-instance v0, Ls4/a;

    .line 175
    invoke-direct {v0, p2}, Ls4/a;-><init>(Lokio/t;)V

    .line 178
    invoke-virtual {p1, v0}, Landroid/media/MediaMetadataRetriever;->setDataSource(Landroid/media/MediaDataSource;)V

    .line 181
    return-void
.end method


# virtual methods
.method public a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 18
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcoil3/decode/i;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "Failed to decode frame at "

    .line 5
    new-instance v2, Landroid/media/MediaMetadataRetriever;

    .line 7
    invoke-direct {v2}, Landroid/media/MediaMetadataRetriever;-><init>()V

    .line 10
    const/16 v9, 0x1d

    .line 12
    :try_start_0
    iget-object v3, v1, Lr4/d;->a:Lcoil3/decode/u;

    .line 14
    invoke-direct {v1, v2, v3}, Lr4/d;->f(Landroid/media/MediaMetadataRetriever;Lcoil3/decode/u;)V

    .line 17
    const/16 v3, 0x18

    .line 19
    invoke-virtual {v2, v3}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_0

    .line 25
    invoke-static {v3}, Lkotlin/text/StringsKt;->p1(Ljava/lang/String;)Ljava/lang/Integer;

    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_0

    .line 31
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 34
    move-result v3

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    goto/16 :goto_a

    .line 39
    :cond_0
    const/4 v3, 0x0

    .line 40
    :goto_0
    const/16 v4, 0x5a

    .line 42
    const/16 v5, 0x13

    .line 44
    const/16 v6, 0x12

    .line 46
    if-eq v3, v4, :cond_3

    .line 48
    const/16 v4, 0x10e

    .line 50
    if-eq v3, v4, :cond_3

    .line 52
    invoke-virtual {v2, v6}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 55
    move-result-object v3

    .line 56
    if-eqz v3, :cond_1

    .line 58
    invoke-static {v3}, Lkotlin/text/StringsKt;->p1(Ljava/lang/String;)Ljava/lang/Integer;

    .line 61
    move-result-object v3

    .line 62
    if-eqz v3, :cond_1

    .line 64
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 67
    move-result v3

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    const/4 v3, 0x0

    .line 70
    :goto_1
    invoke-virtual {v2, v5}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 73
    move-result-object v4

    .line 74
    if-eqz v4, :cond_2

    .line 76
    invoke-static {v4}, Lkotlin/text/StringsKt;->p1(Ljava/lang/String;)Ljava/lang/Integer;

    .line 79
    move-result-object v4

    .line 80
    if-eqz v4, :cond_2

    .line 82
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 85
    move-result v4

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    const/4 v4, 0x0

    .line 88
    :goto_2
    move v11, v3

    .line 89
    move v12, v4

    .line 90
    goto :goto_4

    .line 91
    :cond_3
    invoke-virtual {v2, v5}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 94
    move-result-object v3

    .line 95
    if-eqz v3, :cond_4

    .line 97
    invoke-static {v3}, Lkotlin/text/StringsKt;->p1(Ljava/lang/String;)Ljava/lang/Integer;

    .line 100
    move-result-object v3

    .line 101
    if-eqz v3, :cond_4

    .line 103
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 106
    move-result v3

    .line 107
    goto :goto_3

    .line 108
    :cond_4
    const/4 v3, 0x0

    .line 109
    :goto_3
    invoke-virtual {v2, v6}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 112
    move-result-object v4

    .line 113
    if-eqz v4, :cond_2

    .line 115
    invoke-static {v4}, Lkotlin/text/StringsKt;->p1(Ljava/lang/String;)Ljava/lang/Integer;

    .line 118
    move-result-object v4

    .line 119
    if-eqz v4, :cond_2

    .line 121
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 124
    move-result v4

    .line 125
    goto :goto_2

    .line 126
    :goto_4
    const-wide/high16 v13, 0x3ff0000000000000L    # 1.0

    .line 128
    if-lez v11, :cond_6

    .line 130
    if-lez v12, :cond_6

    .line 132
    iget-object v3, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 134
    invoke-virtual {v3}, Lcoil3/request/p;->l()Lcoil3/size/i;

    .line 137
    move-result-object v3

    .line 138
    iget-object v4, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 140
    invoke-virtual {v4}, Lcoil3/request/p;->k()Lcoil3/size/f;

    .line 143
    move-result-object v4

    .line 144
    iget-object v5, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 146
    invoke-static {v5}, Lcoil3/request/g;->j(Lcoil3/request/p;)Lcoil3/size/i;

    .line 149
    move-result-object v5

    .line 150
    invoke-static {v11, v12, v3, v4, v5}, Lcoil3/decode/j;->b(IILcoil3/size/i;Lcoil3/size/f;Lcoil3/size/i;)J

    .line 153
    move-result-wide v3

    .line 154
    const/16 v5, 0x20

    .line 156
    shr-long v5, v3, v5

    .line 158
    long-to-int v5, v5

    .line 159
    const-wide v6, 0xffffffffL

    .line 164
    and-long/2addr v3, v6

    .line 165
    long-to-int v3, v3

    .line 166
    iget-object v4, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 168
    invoke-virtual {v4}, Lcoil3/request/p;->k()Lcoil3/size/f;

    .line 171
    move-result-object v4

    .line 172
    invoke-static {v11, v12, v5, v3, v4}, Lcoil3/decode/j;->d(IIIILcoil3/size/f;)D

    .line 175
    move-result-wide v3

    .line 176
    iget-object v5, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 178
    invoke-virtual {v5}, Lcoil3/request/p;->j()Lcoil3/size/c;

    .line 181
    move-result-object v5

    .line 182
    sget-object v6, Lcoil3/size/c;->INEXACT:Lcoil3/size/c;

    .line 184
    if-ne v5, v6, :cond_5

    .line 186
    cmpl-double v5, v3, v13

    .line 188
    if-lez v5, :cond_5

    .line 190
    move-wide v3, v13

    .line 191
    :cond_5
    int-to-double v5, v11

    .line 192
    mul-double/2addr v5, v3

    .line 193
    invoke-static {v5, v6}, Lkotlin/math/MathKt;->K0(D)I

    .line 196
    move-result v5

    .line 197
    int-to-double v6, v12

    .line 198
    mul-double/2addr v3, v6

    .line 199
    invoke-static {v3, v4}, Lkotlin/math/MathKt;->K0(D)I

    .line 202
    move-result v3

    .line 203
    invoke-static {v5, v3}, Lcoil3/size/j;->a(II)Lcoil3/size/i;

    .line 206
    move-result-object v3

    .line 207
    :goto_5
    move-object v15, v3

    .line 208
    goto :goto_6

    .line 209
    :cond_6
    sget-object v3, Lcoil3/size/i;->d:Lcoil3/size/i;

    .line 211
    goto :goto_5

    .line 212
    :goto_6
    invoke-direct {v1, v2}, Lr4/d;->b(Landroid/media/MediaMetadataRetriever;)J

    .line 215
    move-result-wide v3

    .line 216
    invoke-virtual {v15}, Lcoil3/size/i;->a()Lcoil3/size/a;

    .line 219
    move-result-object v5

    .line 220
    invoke-virtual {v15}, Lcoil3/size/i;->b()Lcoil3/size/a;

    .line 223
    move-result-object v6

    .line 224
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 226
    const/16 v8, 0x1c

    .line 228
    const/16 v16, 0x0

    .line 230
    if-lt v7, v8, :cond_9

    .line 232
    iget-object v8, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 234
    invoke-static {v8}, Lr4/a;->b(Lcoil3/request/p;)I

    .line 237
    move-result v8

    .line 238
    if-ltz v8, :cond_9

    .line 240
    iget-object v5, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 242
    invoke-static {v5}, Lr4/a;->b(Lcoil3/request/p;)I

    .line 245
    move-result v5

    .line 246
    iget-object v6, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 248
    invoke-static {v6}, Lcoil3/request/k;->F(Lcoil3/request/p;)Landroid/graphics/Bitmap$Config;

    .line 251
    move-result-object v6

    .line 252
    invoke-static {v2, v5, v6}, Ls4/i;->a(Landroid/media/MediaMetadataRetriever;ILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 255
    move-result-object v5

    .line 256
    if-eqz v5, :cond_7

    .line 258
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getWidth()I

    .line 261
    move-result v11

    .line 262
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getHeight()I

    .line 265
    move-result v12

    .line 266
    move v10, v7

    .line 267
    goto :goto_8

    .line 268
    :cond_7
    move v10, v7

    .line 269
    :cond_8
    :goto_7
    move-object/from16 v5, v16

    .line 271
    goto :goto_8

    .line 272
    :cond_9
    const/16 v8, 0x1b

    .line 274
    if-lt v7, v8, :cond_a

    .line 276
    instance-of v8, v5, Lcoil3/size/a$a;

    .line 278
    if-eqz v8, :cond_a

    .line 280
    instance-of v8, v6, Lcoil3/size/a$a;

    .line 282
    if-eqz v8, :cond_a

    .line 284
    iget-object v8, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 286
    invoke-static {v8}, Lr4/a;->h(Lcoil3/request/p;)I

    .line 289
    move-result v8

    .line 290
    check-cast v5, Lcoil3/size/a$a;

    .line 292
    invoke-virtual {v5}, Lcoil3/size/a$a;->h()I

    .line 295
    move-result v5

    .line 296
    check-cast v6, Lcoil3/size/a$a;

    .line 298
    invoke-virtual {v6}, Lcoil3/size/a$a;->h()I

    .line 301
    move-result v6

    .line 302
    iget-object v10, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 304
    invoke-static {v10}, Lcoil3/request/k;->F(Lcoil3/request/p;)Landroid/graphics/Bitmap$Config;

    .line 307
    move-result-object v10

    .line 308
    move/from16 v17, v6

    .line 310
    move v6, v5

    .line 311
    move v5, v8

    .line 312
    move-object v8, v10

    .line 313
    move v10, v7

    .line 314
    move/from16 v7, v17

    .line 316
    invoke-static/range {v2 .. v8}, Ls4/i;->c(Landroid/media/MediaMetadataRetriever;JIIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 319
    move-result-object v16

    .line 320
    goto :goto_7

    .line 321
    :cond_a
    move v10, v7

    .line 322
    iget-object v5, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 324
    invoke-static {v5}, Lr4/a;->h(Lcoil3/request/p;)I

    .line 327
    move-result v5

    .line 328
    iget-object v6, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 330
    invoke-static {v6}, Lcoil3/request/k;->F(Lcoil3/request/p;)Landroid/graphics/Bitmap$Config;

    .line 333
    move-result-object v6

    .line 334
    invoke-static {v2, v3, v4, v5, v6}, Ls4/i;->b(Landroid/media/MediaMetadataRetriever;JILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 337
    move-result-object v5

    .line 338
    if-eqz v5, :cond_8

    .line 340
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getWidth()I

    .line 343
    move-result v11

    .line 344
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getHeight()I

    .line 347
    move-result v12

    .line 348
    :goto_8
    if-eqz v5, :cond_e

    .line 350
    invoke-direct {v1, v5, v15}, Lr4/d;->e(Landroid/graphics/Bitmap;Lcoil3/size/i;)Landroid/graphics/Bitmap;

    .line 353
    move-result-object v0

    .line 354
    const/4 v3, 0x1

    .line 355
    if-lez v11, :cond_c

    .line 357
    if-lez v12, :cond_c

    .line 359
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 362
    move-result v4

    .line 363
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 366
    move-result v5

    .line 367
    iget-object v6, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 369
    invoke-virtual {v6}, Lcoil3/request/p;->k()Lcoil3/size/f;

    .line 372
    move-result-object v6

    .line 373
    invoke-static {v11, v12, v4, v5, v6}, Lcoil3/decode/j;->d(IIIILcoil3/size/f;)D

    .line 376
    move-result-wide v4

    .line 377
    cmpg-double v4, v4, v13

    .line 379
    if-gez v4, :cond_b

    .line 381
    goto :goto_9

    .line 382
    :cond_b
    const/4 v3, 0x0

    .line 383
    :cond_c
    :goto_9
    new-instance v4, Lcoil3/decode/i;

    .line 385
    iget-object v5, v1, Lr4/d;->b:Lcoil3/request/p;

    .line 387
    invoke-virtual {v5}, Lcoil3/request/p;->c()Landroid/content/Context;

    .line 390
    move-result-object v5

    .line 391
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 394
    move-result-object v5

    .line 395
    new-instance v6, Landroid/graphics/drawable/BitmapDrawable;

    .line 397
    invoke-direct {v6, v5, v0}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 400
    invoke-static {v6}, Lcoil3/x;->e(Landroid/graphics/drawable/Drawable;)Lcoil3/n;

    .line 403
    move-result-object v0

    .line 404
    invoke-direct {v4, v0, v3}, Lcoil3/decode/i;-><init>(Lcoil3/n;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 407
    if-lt v10, v9, :cond_d

    .line 409
    invoke-static {v2}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 412
    return-object v4

    .line 413
    :cond_d
    invoke-virtual {v2}, Landroid/media/MediaMetadataRetriever;->release()V

    .line 416
    return-object v4

    .line 417
    :cond_e
    :try_start_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 419
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 422
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 425
    const-string v0, " microseconds."

    .line 427
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 433
    move-result-object v0

    .line 434
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 436
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 439
    move-result-object v0

    .line 440
    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 443
    throw v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 444
    :goto_a
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 446
    if-lt v3, v9, :cond_f

    .line 448
    invoke-static {v2}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 451
    goto :goto_b

    .line 452
    :cond_f
    invoke-virtual {v2}, Landroid/media/MediaMetadataRetriever;->release()V

    .line 455
    :goto_b
    throw v0
.end method

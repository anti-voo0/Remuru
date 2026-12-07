.class public final Lcom/bumptech/glide/load/resource/bitmap/p;
.super Ljava/lang/Object;
.source "Downsampler.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/load/resource/bitmap/p$b;
    }
.end annotation


# static fields
.field static final f:Ljava/lang/String;

.field public static final g:Lcom/bumptech/glide/load/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/h<",
            "Lcom/bumptech/glide/load/b;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Lcom/bumptech/glide/load/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/h<",
            "Lcom/bumptech/glide/load/j;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:Lcom/bumptech/glide/load/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/h<",
            "Lcom/bumptech/glide/load/resource/bitmap/o;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final j:Lcom/bumptech/glide/load/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/h<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final k:Lcom/bumptech/glide/load/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/h<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final o:Lcom/bumptech/glide/load/resource/bitmap/p$b;

.field private static final p:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;",
            ">;"
        }
    .end annotation
.end field

.field private static final q:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Landroid/graphics/BitmapFactory$Options;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

.field private final b:Landroid/util/DisplayMetrics;

.field private final c:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/bumptech/glide/load/ImageHeaderParser;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Lcom/bumptech/glide/load/resource/bitmap/v;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "Downsampler"

    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->f:Ljava/lang/String;

    const-string v0, "image/vnd.wap.wbmp"

    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->l:Ljava/lang/String;

    const-string v0, "image/x-ico"

    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->m:Ljava/lang/String;

    .line 1
    const-string v0, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat"

    .line 3
    sget-object v1, Lcom/bumptech/glide/load/b;->DEFAULT:Lcom/bumptech/glide/load/b;

    .line 5
    invoke-static {v0, v1}, Lcom/bumptech/glide/load/h;->g(Ljava/lang/String;Ljava/lang/Object;)Lcom/bumptech/glide/load/h;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->g:Lcom/bumptech/glide/load/h;

    .line 11
    const-string v0, "com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace"

    .line 13
    sget-object v1, Lcom/bumptech/glide/load/j;->SRGB:Lcom/bumptech/glide/load/j;

    .line 15
    invoke-static {v0, v1}, Lcom/bumptech/glide/load/h;->g(Ljava/lang/String;Ljava/lang/Object;)Lcom/bumptech/glide/load/h;

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->h:Lcom/bumptech/glide/load/h;

    .line 21
    sget-object v0, Lcom/bumptech/glide/load/resource/bitmap/o;->h:Lcom/bumptech/glide/load/h;

    .line 23
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->i:Lcom/bumptech/glide/load/h;

    .line 25
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 27
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize"

    .line 29
    invoke-static {v1, v0}, Lcom/bumptech/glide/load/h;->g(Ljava/lang/String;Ljava/lang/Object;)Lcom/bumptech/glide/load/h;

    .line 32
    move-result-object v1

    .line 33
    sput-object v1, Lcom/bumptech/glide/load/resource/bitmap/p;->j:Lcom/bumptech/glide/load/h;

    .line 35
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode"

    .line 37
    invoke-static {v1, v0}, Lcom/bumptech/glide/load/h;->g(Ljava/lang/String;Ljava/lang/Object;)Lcom/bumptech/glide/load/h;

    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->k:Lcom/bumptech/glide/load/h;

    .line 43
    new-instance v0, Ljava/util/HashSet;

    .line 45
    const-string v1, "image/vnd.wap.wbmp"

    .line 47
    const-string v2, "image/x-ico"

    .line 49
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 60
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 63
    move-result-object v0

    .line 64
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->n:Ljava/util/Set;

    .line 66
    new-instance v0, Lcom/bumptech/glide/load/resource/bitmap/p$a;

    .line 68
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 71
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->o:Lcom/bumptech/glide/load/resource/bitmap/p$b;

    .line 73
    sget-object v0, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->JPEG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 75
    sget-object v1, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG_A:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 77
    sget-object v2, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 79
    invoke-static {v0, v1, v2}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->p:Ljava/util/Set;

    .line 89
    const/4 v0, 0x0

    .line 90
    invoke-static {v0}, Lcom/bumptech/glide/util/m;->f(I)Ljava/util/Queue;

    .line 93
    move-result-object v0

    .line 94
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->q:Ljava/util/Queue;

    .line 96
    return-void
.end method

.method public constructor <init>(Ljava/util/List;Landroid/util/DisplayMetrics;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/bumptech/glide/load/ImageHeaderParser;",
            ">;",
            "Landroid/util/DisplayMetrics;",
            "Lcom/bumptech/glide/load/engine/bitmap_recycle/e;",
            "Lcom/bumptech/glide/load/engine/bitmap_recycle/b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Lcom/bumptech/glide/load/resource/bitmap/v;->a()Lcom/bumptech/glide/load/resource/bitmap/v;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->e:Lcom/bumptech/glide/load/resource/bitmap/v;

    .line 10
    iput-object p1, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->d:Ljava/util/List;

    .line 12
    const-string p1, "Argument must not be null"

    .line 14
    invoke-static {p2, p1}, Lcom/bumptech/glide/util/k;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    iput-object p2, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->b:Landroid/util/DisplayMetrics;

    .line 19
    invoke-static {p3, p1}, Lcom/bumptech/glide/util/k;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    iput-object p3, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->a:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 24
    invoke-static {p4, p1}, Lcom/bumptech/glide/util/k;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    iput-object p4, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 29
    return-void
.end method

.method private static a(D)I
    .locals 7

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/bumptech/glide/load/resource/bitmap/p;->l(D)I

    .line 4
    move-result v0

    .line 5
    int-to-double v1, v0

    .line 6
    mul-double/2addr v1, p0

    .line 7
    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    .line 9
    add-double/2addr v1, v3

    .line 10
    double-to-int v1, v1

    .line 11
    int-to-float v2, v1

    .line 12
    int-to-float v0, v0

    .line 13
    div-float/2addr v2, v0

    .line 14
    float-to-double v5, v2

    .line 15
    div-double/2addr p0, v5

    .line 16
    int-to-double v0, v1

    .line 17
    mul-double/2addr p0, v0

    .line 18
    add-double/2addr p0, v3

    .line 19
    double-to-int p0, p0

    .line 20
    return p0
.end method

.method private b(Lcom/bumptech/glide/load/resource/bitmap/w;Lcom/bumptech/glide/load/b;ZZLandroid/graphics/BitmapFactory$Options;II)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->e:Lcom/bumptech/glide/load/resource/bitmap/v;

    .line 3
    move v4, p3

    .line 4
    move v5, p4

    .line 5
    move-object v3, p5

    .line 6
    move v1, p6

    .line 7
    move v2, p7

    .line 8
    invoke-virtual/range {v0 .. v5}, Lcom/bumptech/glide/load/resource/bitmap/v;->e(IILandroid/graphics/BitmapFactory$Options;ZZ)Z

    .line 11
    move-result p3

    .line 12
    if-eqz p3, :cond_0

    .line 14
    goto :goto_2

    .line 15
    :cond_0
    sget-object p3, Lcom/bumptech/glide/load/b;->PREFER_ARGB_8888:Lcom/bumptech/glide/load/b;

    .line 17
    if-eq p2, p3, :cond_4

    .line 19
    :try_start_0
    invoke-interface {p1}, Lcom/bumptech/glide/load/resource/bitmap/w;->d()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->hasAlpha()Z

    .line 26
    move-result p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    goto :goto_0

    .line 28
    :catch_0
    const-string p1, "Downsampler"

    .line 30
    const/4 p3, 0x3

    .line 31
    invoke-static {p1, p3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 37
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    :cond_1
    const/4 p1, 0x0

    .line 41
    :goto_0
    if-eqz p1, :cond_2

    .line 43
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    sget-object p1, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 48
    :goto_1
    iput-object p1, v3, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 50
    sget-object p2, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 52
    if-ne p1, p2, :cond_3

    .line 54
    const/4 p1, 0x1

    .line 55
    iput-boolean p1, v3, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    .line 57
    :cond_3
    :goto_2
    return-void

    .line 58
    :cond_4
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 60
    iput-object p1, v3, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 62
    return-void
.end method

.method private static c(Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;Lcom/bumptech/glide/load/resource/bitmap/w;Lcom/bumptech/glide/load/resource/bitmap/p$b;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Lcom/bumptech/glide/load/resource/bitmap/o;IIIIILandroid/graphics/BitmapFactory$Options;)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p4

    .line 5
    move/from16 v2, p6

    .line 7
    move/from16 v3, p7

    .line 9
    move/from16 v4, p8

    .line 11
    move/from16 v5, p9

    .line 13
    move-object/from16 v6, p10

    .line 15
    const-string v7, "Downsampler"

    .line 17
    if-lez v2, :cond_f

    .line 19
    if-gtz v3, :cond_0

    .line 21
    goto/16 :goto_7

    .line 23
    :cond_0
    invoke-static/range {p5 .. p5}, Lcom/bumptech/glide/load/resource/bitmap/p;->r(I)Z

    .line 26
    move-result v8

    .line 27
    if-eqz v8, :cond_1

    .line 29
    move v9, v2

    .line 30
    move v8, v3

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move v8, v2

    .line 33
    move v9, v3

    .line 34
    :goto_0
    invoke-virtual {v1, v8, v9, v4, v5}, Lcom/bumptech/glide/load/resource/bitmap/o;->b(IIII)F

    .line 37
    move-result v10

    .line 38
    const/4 v11, 0x0

    .line 39
    cmpg-float v11, v10, v11

    .line 41
    if-lez v11, :cond_e

    .line 43
    invoke-virtual {v1, v8, v9, v4, v5}, Lcom/bumptech/glide/load/resource/bitmap/o;->a(IIII)Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 46
    move-result-object v2

    .line 47
    if-eqz v2, :cond_d

    .line 49
    int-to-float v3, v8

    .line 50
    mul-float v11, v10, v3

    .line 52
    float-to-double v11, v11

    .line 53
    const-wide/high16 v13, 0x3fe0000000000000L    # 0.5

    .line 55
    add-double/2addr v11, v13

    .line 56
    double-to-int v11, v11

    .line 57
    int-to-float v12, v9

    .line 58
    mul-float v15, v10, v12

    .line 60
    move-wide/from16 p5, v13

    .line 62
    float-to-double v13, v15

    .line 63
    add-double v13, v13, p5

    .line 65
    double-to-int v13, v13

    .line 66
    div-int v11, v8, v11

    .line 68
    div-int v13, v9, v13

    .line 70
    sget-object v14, Lcom/bumptech/glide/load/resource/bitmap/o$g;->MEMORY:Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 72
    if-ne v2, v14, :cond_2

    .line 74
    invoke-static {v11, v13}, Ljava/lang/Math;->max(II)I

    .line 77
    move-result v11

    .line 78
    goto :goto_1

    .line 79
    :cond_2
    invoke-static {v11, v13}, Ljava/lang/Math;->min(II)I

    .line 82
    move-result v11

    .line 83
    :goto_1
    invoke-static {v11}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 86
    move-result v11

    .line 87
    const/4 v13, 0x1

    .line 88
    invoke-static {v13, v11}, Ljava/lang/Math;->max(II)I

    .line 91
    move-result v11

    .line 92
    if-ne v2, v14, :cond_3

    .line 94
    int-to-float v2, v11

    .line 95
    const/high16 v14, 0x3f800000    # 1.0f

    .line 97
    div-float/2addr v14, v10

    .line 98
    cmpg-float v2, v2, v14

    .line 100
    if-gez v2, :cond_3

    .line 102
    shl-int/lit8 v11, v11, 0x1

    .line 104
    :cond_3
    iput v11, v6, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 106
    sget-object v2, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->JPEG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 108
    const/4 v10, 0x0

    .line 109
    if-ne v0, v2, :cond_4

    .line 111
    const/16 v0, 0x8

    .line 113
    invoke-static {v11, v0}, Ljava/lang/Math;->min(II)I

    .line 116
    move-result v2

    .line 117
    int-to-float v2, v2

    .line 118
    div-float/2addr v3, v2

    .line 119
    float-to-double v8, v3

    .line 120
    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    .line 123
    move-result-wide v8

    .line 124
    double-to-int v3, v8

    .line 125
    div-float/2addr v12, v2

    .line 126
    float-to-double v8, v12

    .line 127
    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    .line 130
    move-result-wide v8

    .line 131
    double-to-int v2, v8

    .line 132
    div-int/2addr v11, v0

    .line 133
    if-lez v11, :cond_b

    .line 135
    div-int/2addr v3, v11

    .line 136
    div-int/2addr v2, v11

    .line 137
    goto :goto_5

    .line 138
    :cond_4
    sget-object v2, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 140
    if-eq v0, v2, :cond_a

    .line 142
    sget-object v2, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG_A:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 144
    if-ne v0, v2, :cond_5

    .line 146
    goto :goto_4

    .line 147
    :cond_5
    sget-object v2, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->WEBP:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 149
    if-eq v0, v2, :cond_9

    .line 151
    sget-object v2, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->WEBP_A:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 153
    if-ne v0, v2, :cond_6

    .line 155
    goto :goto_3

    .line 156
    :cond_6
    rem-int v0, v8, v11

    .line 158
    if-nez v0, :cond_7

    .line 160
    rem-int v0, v9, v11

    .line 162
    if-eqz v0, :cond_8

    .line 164
    :cond_7
    move-object/from16 v0, p1

    .line 166
    move-object/from16 v2, p2

    .line 168
    move-object/from16 v3, p3

    .line 170
    goto :goto_2

    .line 171
    :cond_8
    div-int v3, v8, v11

    .line 173
    div-int v2, v9, v11

    .line 175
    goto :goto_5

    .line 176
    :goto_2
    invoke-static {v0, v6, v2, v3}, Lcom/bumptech/glide/load/resource/bitmap/p;->m(Lcom/bumptech/glide/load/resource/bitmap/w;Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/resource/bitmap/p$b;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)[I

    .line 179
    move-result-object v0

    .line 180
    aget v3, v0, v10

    .line 182
    aget v2, v0, v13

    .line 184
    goto :goto_5

    .line 185
    :cond_9
    :goto_3
    int-to-float v0, v11

    .line 186
    div-float/2addr v3, v0

    .line 187
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 190
    move-result v3

    .line 191
    div-float/2addr v12, v0

    .line 192
    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    .line 195
    move-result v2

    .line 196
    goto :goto_5

    .line 197
    :cond_a
    :goto_4
    int-to-float v0, v11

    .line 198
    div-float/2addr v3, v0

    .line 199
    float-to-double v2, v3

    .line 200
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 203
    move-result-wide v2

    .line 204
    double-to-int v3, v2

    .line 205
    div-float/2addr v12, v0

    .line 206
    float-to-double v8, v12

    .line 207
    invoke-static {v8, v9}, Ljava/lang/Math;->floor(D)D

    .line 210
    move-result-wide v8

    .line 211
    double-to-int v2, v8

    .line 212
    :cond_b
    :goto_5
    invoke-virtual {v1, v3, v2, v4, v5}, Lcom/bumptech/glide/load/resource/bitmap/o;->b(IIII)F

    .line 215
    move-result v0

    .line 216
    float-to-double v0, v0

    .line 217
    invoke-static {v0, v1}, Lcom/bumptech/glide/load/resource/bitmap/p;->a(D)I

    .line 220
    move-result v2

    .line 221
    iput v2, v6, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 223
    invoke-static {v0, v1}, Lcom/bumptech/glide/load/resource/bitmap/p;->l(D)I

    .line 226
    move-result v0

    .line 227
    iput v0, v6, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 229
    invoke-static {v6}, Lcom/bumptech/glide/load/resource/bitmap/p;->s(Landroid/graphics/BitmapFactory$Options;)Z

    .line 232
    move-result v0

    .line 233
    if-eqz v0, :cond_c

    .line 235
    iput-boolean v13, v6, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 237
    goto :goto_6

    .line 238
    :cond_c
    iput v10, v6, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 240
    iput v10, v6, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 242
    :goto_6
    const/4 v0, 0x2

    .line 243
    invoke-static {v7, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 246
    return-void

    .line 247
    :cond_d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 249
    const-string v1, "Cannot round with null rounding"

    .line 251
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 254
    throw v0

    .line 255
    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 257
    new-instance v6, Ljava/lang/StringBuilder;

    .line 259
    const-string v7, "Cannot scale with factor: "

    .line 261
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 264
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 267
    const-string v7, " from: "

    .line 269
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 275
    const-string v1, ", source: ["

    .line 277
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    const-string v1, "x"

    .line 282
    const-string v7, "], target: ["

    .line 284
    invoke-static {v6, v2, v1, v3, v7}, Landroidx/compose/ui/spatial/d;->a(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 287
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 290
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 293
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 296
    const-string v1, "]"

    .line 298
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 304
    move-result-object v1

    .line 305
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 308
    throw v0

    .line 309
    :cond_f
    :goto_7
    const/4 v1, 0x3

    .line 310
    invoke-static {v7, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 313
    move-result v1

    .line 314
    if-eqz v1, :cond_10

    .line 316
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 319
    :cond_10
    return-void
.end method

.method private e(Lcom/bumptech/glide/load/resource/bitmap/w;IILcom/bumptech/glide/load/i;Lcom/bumptech/glide/load/resource/bitmap/p$b;)Lcom/bumptech/glide/load/engine/u;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/load/resource/bitmap/w;",
            "II",
            "Lcom/bumptech/glide/load/i;",
            "Lcom/bumptech/glide/load/resource/bitmap/p$b;",
            ")",
            "Lcom/bumptech/glide/load/engine/u<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    iget-object v1, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 5
    const/high16 v2, 0x10000

    .line 7
    const-class v3, [B

    .line 9
    invoke-interface {v1, v2, v3}, Lcom/bumptech/glide/load/engine/bitmap_recycle/b;->d(ILjava/lang/Class;)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, [B

    .line 15
    invoke-static {}, Lcom/bumptech/glide/load/resource/bitmap/p;->k()Landroid/graphics/BitmapFactory$Options;

    .line 18
    move-result-object v4

    .line 19
    iput-object v1, v4, Landroid/graphics/BitmapFactory$Options;->inTempStorage:[B

    .line 21
    sget-object v2, Lcom/bumptech/glide/load/resource/bitmap/p;->g:Lcom/bumptech/glide/load/h;

    .line 23
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/load/i;->a(Lcom/bumptech/glide/load/h;)Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    move-object v6, v2

    .line 28
    check-cast v6, Lcom/bumptech/glide/load/b;

    .line 30
    sget-object v2, Lcom/bumptech/glide/load/resource/bitmap/p;->h:Lcom/bumptech/glide/load/h;

    .line 32
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/load/i;->a(Lcom/bumptech/glide/load/h;)Ljava/lang/Object;

    .line 35
    move-result-object v2

    .line 36
    move-object v7, v2

    .line 37
    check-cast v7, Lcom/bumptech/glide/load/j;

    .line 39
    sget-object v2, Lcom/bumptech/glide/load/resource/bitmap/o;->h:Lcom/bumptech/glide/load/h;

    .line 41
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/load/i;->a(Lcom/bumptech/glide/load/h;)Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    move-object v5, v2

    .line 46
    check-cast v5, Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 48
    sget-object v2, Lcom/bumptech/glide/load/resource/bitmap/p;->j:Lcom/bumptech/glide/load/h;

    .line 50
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/load/i;->a(Lcom/bumptech/glide/load/h;)Ljava/lang/Object;

    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Ljava/lang/Boolean;

    .line 56
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    move-result v11

    .line 60
    sget-object v2, Lcom/bumptech/glide/load/resource/bitmap/p;->k:Lcom/bumptech/glide/load/h;

    .line 62
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/load/i;->a(Lcom/bumptech/glide/load/h;)Ljava/lang/Object;

    .line 65
    move-result-object v3

    .line 66
    if-eqz v3, :cond_0

    .line 68
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/load/i;->a(Lcom/bumptech/glide/load/h;)Ljava/lang/Object;

    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Ljava/lang/Boolean;

    .line 74
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_0

    .line 80
    const/4 v0, 0x1

    .line 81
    :goto_0
    move-object v2, p0

    .line 82
    move-object v3, p1

    .line 83
    move v9, p2

    .line 84
    move/from16 v10, p3

    .line 86
    move-object/from16 v12, p5

    .line 88
    move v8, v0

    .line 89
    goto :goto_1

    .line 90
    :cond_0
    const/4 v0, 0x0

    .line 91
    goto :goto_0

    .line 92
    :goto_1
    :try_start_0
    invoke-direct/range {v2 .. v12}, Lcom/bumptech/glide/load/resource/bitmap/p;->h(Lcom/bumptech/glide/load/resource/bitmap/w;Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/resource/bitmap/o;Lcom/bumptech/glide/load/b;Lcom/bumptech/glide/load/j;ZIIZLcom/bumptech/glide/load/resource/bitmap/p$b;)Landroid/graphics/Bitmap;

    .line 95
    move-result-object p1

    .line 96
    iget-object p2, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->a:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 98
    invoke-static {p1, p2}, Lcom/bumptech/glide/load/resource/bitmap/g;->e(Landroid/graphics/Bitmap;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)Lcom/bumptech/glide/load/resource/bitmap/g;

    .line 101
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    invoke-static {v4}, Lcom/bumptech/glide/load/resource/bitmap/p;->v(Landroid/graphics/BitmapFactory$Options;)V

    .line 105
    iget-object p2, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 107
    invoke-interface {p2, v1}, Lcom/bumptech/glide/load/engine/bitmap_recycle/b;->put(Ljava/lang/Object;)V

    .line 110
    return-object p1

    .line 111
    :catchall_0
    move-exception v0

    .line 112
    move-object p1, v0

    .line 113
    invoke-static {v4}, Lcom/bumptech/glide/load/resource/bitmap/p;->v(Landroid/graphics/BitmapFactory$Options;)V

    .line 116
    iget-object p2, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 118
    invoke-interface {p2, v1}, Lcom/bumptech/glide/load/engine/bitmap_recycle/b;->put(Ljava/lang/Object;)V

    .line 121
    throw p1
.end method

.method private h(Lcom/bumptech/glide/load/resource/bitmap/w;Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/resource/bitmap/o;Lcom/bumptech/glide/load/b;Lcom/bumptech/glide/load/j;ZIIZLcom/bumptech/glide/load/resource/bitmap/p$b;)Landroid/graphics/Bitmap;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v5, p2

    .line 7
    move-object/from16 v3, p10

    .line 9
    invoke-static {}, Lcom/bumptech/glide/util/g;->b()J

    .line 12
    move-result-wide v12

    .line 13
    iget-object v2, v0, Lcom/bumptech/glide/load/resource/bitmap/p;->a:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 15
    invoke-static {v1, v5, v3, v2}, Lcom/bumptech/glide/load/resource/bitmap/p;->m(Lcom/bumptech/glide/load/resource/bitmap/w;Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/resource/bitmap/p$b;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)[I

    .line 18
    move-result-object v2

    .line 19
    const/4 v4, 0x0

    .line 20
    aget v7, v2, v4

    .line 22
    const/4 v6, 0x1

    .line 23
    aget v8, v2, v6

    .line 25
    iget-object v14, v5, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 27
    const/4 v2, -0x1

    .line 28
    if-eq v7, v2, :cond_1

    .line 30
    if-ne v8, v2, :cond_0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move/from16 v15, p6

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    move v15, v4

    .line 37
    :goto_1
    invoke-interface {v1}, Lcom/bumptech/glide/load/resource/bitmap/w;->b()I

    .line 40
    move-result v2

    .line 41
    move v9, v6

    .line 42
    invoke-static {v2}, Lcom/bumptech/glide/load/resource/bitmap/f0;->j(I)I

    .line 45
    move-result v6

    .line 46
    packed-switch v2, :pswitch_data_0

    .line 49
    move/from16 v16, v4

    .line 51
    goto :goto_2

    .line 52
    :pswitch_0
    move/from16 v16, v9

    .line 54
    :goto_2
    const/high16 v4, -0x80000000

    .line 56
    move/from16 v9, p7

    .line 58
    if-ne v9, v4, :cond_3

    .line 60
    invoke-static {v6}, Lcom/bumptech/glide/load/resource/bitmap/p;->r(I)Z

    .line 63
    move-result v10

    .line 64
    if-eqz v10, :cond_2

    .line 66
    move/from16 v10, p8

    .line 68
    move v9, v8

    .line 69
    goto :goto_3

    .line 70
    :cond_2
    move/from16 v10, p8

    .line 72
    move v9, v7

    .line 73
    goto :goto_3

    .line 74
    :cond_3
    move/from16 v10, p8

    .line 76
    :goto_3
    if-ne v10, v4, :cond_5

    .line 78
    invoke-static {v6}, Lcom/bumptech/glide/load/resource/bitmap/p;->r(I)Z

    .line 81
    move-result v4

    .line 82
    if-eqz v4, :cond_4

    .line 84
    move v10, v7

    .line 85
    goto :goto_4

    .line 86
    :cond_4
    move v10, v8

    .line 87
    :cond_5
    :goto_4
    invoke-interface/range {p1 .. p1}, Lcom/bumptech/glide/load/resource/bitmap/w;->d()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 90
    move-result-object v1

    .line 91
    iget-object v4, v0, Lcom/bumptech/glide/load/resource/bitmap/p;->a:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 93
    move-object v11, v5

    .line 94
    move-wide/from16 v17, v12

    .line 96
    move-object/from16 v5, p3

    .line 98
    move v12, v2

    .line 99
    move-object/from16 v2, p1

    .line 101
    invoke-static/range {v1 .. v11}, Lcom/bumptech/glide/load/resource/bitmap/p;->c(Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;Lcom/bumptech/glide/load/resource/bitmap/w;Lcom/bumptech/glide/load/resource/bitmap/p$b;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Lcom/bumptech/glide/load/resource/bitmap/o;IIIIILandroid/graphics/BitmapFactory$Options;)V

    .line 104
    move-object v1, v2

    .line 105
    move v6, v9

    .line 106
    move-object v5, v11

    .line 107
    move/from16 v4, v16

    .line 109
    move-object/from16 v2, p4

    .line 111
    move v9, v7

    .line 112
    move v7, v10

    .line 113
    move v10, v8

    .line 114
    move-object v8, v3

    .line 115
    move v3, v15

    .line 116
    invoke-direct/range {v0 .. v7}, Lcom/bumptech/glide/load/resource/bitmap/p;->b(Lcom/bumptech/glide/load/resource/bitmap/w;Lcom/bumptech/glide/load/b;ZZLandroid/graphics/BitmapFactory$Options;II)V

    .line 119
    move-object v11, v0

    .line 120
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 122
    const-string v3, "Downsampler"

    .line 124
    if-ltz v9, :cond_6

    .line 126
    if-ltz v10, :cond_6

    .line 128
    if-eqz p9, :cond_6

    .line 130
    move v2, v6

    .line 131
    move-object v6, v3

    .line 132
    goto :goto_6

    .line 133
    :cond_6
    invoke-static {v5}, Lcom/bumptech/glide/load/resource/bitmap/p;->s(Landroid/graphics/BitmapFactory$Options;)Z

    .line 136
    move-result v4

    .line 137
    if-eqz v4, :cond_7

    .line 139
    iget v4, v5, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 141
    int-to-float v4, v4

    .line 142
    iget v6, v5, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 144
    int-to-float v6, v6

    .line 145
    div-float/2addr v4, v6

    .line 146
    goto :goto_5

    .line 147
    :cond_7
    const/high16 v4, 0x3f800000    # 1.0f

    .line 149
    :goto_5
    iget v6, v5, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 151
    int-to-float v7, v9

    .line 152
    int-to-float v6, v6

    .line 153
    div-float/2addr v7, v6

    .line 154
    move-object/from16 p4, v3

    .line 156
    float-to-double v2, v7

    .line 157
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 160
    move-result-wide v2

    .line 161
    double-to-int v2, v2

    .line 162
    int-to-float v3, v10

    .line 163
    div-float/2addr v3, v6

    .line 164
    float-to-double v6, v3

    .line 165
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 168
    move-result-wide v6

    .line 169
    double-to-int v3, v6

    .line 170
    int-to-float v2, v2

    .line 171
    mul-float/2addr v2, v4

    .line 172
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 175
    move-result v2

    .line 176
    int-to-float v3, v3

    .line 177
    mul-float/2addr v3, v4

    .line 178
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 181
    move-result v3

    .line 182
    move-object/from16 v6, p4

    .line 184
    const/4 v4, 0x2

    .line 185
    invoke-static {v6, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 188
    move v7, v3

    .line 189
    :goto_6
    if-lez v2, :cond_8

    .line 191
    if-lez v7, :cond_8

    .line 193
    iget-object v3, v11, Lcom/bumptech/glide/load/resource/bitmap/p;->a:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 195
    invoke-static {v5, v3, v2, v7}, Lcom/bumptech/glide/load/resource/bitmap/p;->y(Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;II)V

    .line 198
    :cond_8
    const/16 v2, 0x1c

    .line 200
    if-lt v0, v2, :cond_a

    .line 202
    sget-object v0, Lcom/bumptech/glide/load/j;->DISPLAY_P3:Lcom/bumptech/glide/load/j;

    .line 204
    move-object/from16 v2, p5

    .line 206
    if-ne v2, v0, :cond_9

    .line 208
    iget-object v0, v5, Landroid/graphics/BitmapFactory$Options;->outColorSpace:Landroid/graphics/ColorSpace;

    .line 210
    if-eqz v0, :cond_9

    .line 212
    invoke-virtual {v0}, Landroid/graphics/ColorSpace;->isWideGamut()Z

    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_9

    .line 218
    sget-object v0, Landroid/graphics/ColorSpace$Named;->DISPLAY_P3:Landroid/graphics/ColorSpace$Named;

    .line 220
    goto :goto_7

    .line 221
    :cond_9
    sget-object v0, Landroid/graphics/ColorSpace$Named;->SRGB:Landroid/graphics/ColorSpace$Named;

    .line 223
    :goto_7
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 226
    move-result-object v0

    .line 227
    iput-object v0, v5, Landroid/graphics/BitmapFactory$Options;->inPreferredColorSpace:Landroid/graphics/ColorSpace;

    .line 229
    goto :goto_8

    .line 230
    :cond_a
    sget-object v0, Landroid/graphics/ColorSpace$Named;->SRGB:Landroid/graphics/ColorSpace$Named;

    .line 232
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 235
    move-result-object v0

    .line 236
    iput-object v0, v5, Landroid/graphics/BitmapFactory$Options;->inPreferredColorSpace:Landroid/graphics/ColorSpace;

    .line 238
    :goto_8
    iget-object v0, v11, Lcom/bumptech/glide/load/resource/bitmap/p;->a:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 240
    invoke-static {v1, v5, v8, v0}, Lcom/bumptech/glide/load/resource/bitmap/p;->i(Lcom/bumptech/glide/load/resource/bitmap/w;Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/resource/bitmap/p$b;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)Landroid/graphics/Bitmap;

    .line 243
    move-result-object v4

    .line 244
    iget-object v0, v11, Lcom/bumptech/glide/load/resource/bitmap/p;->a:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 246
    invoke-interface {v8, v0, v4}, Lcom/bumptech/glide/load/resource/bitmap/p$b;->b(Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Landroid/graphics/Bitmap;)V

    .line 249
    const/4 v0, 0x2

    .line 250
    invoke-static {v6, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_b

    .line 256
    move/from16 v6, p8

    .line 258
    move-object v3, v5

    .line 259
    move v0, v9

    .line 260
    move v1, v10

    .line 261
    move-object v2, v14

    .line 262
    move-wide/from16 v7, v17

    .line 264
    move/from16 v5, p7

    .line 266
    invoke-static/range {v0 .. v8}, Lcom/bumptech/glide/load/resource/bitmap/p;->t(IILjava/lang/String;Landroid/graphics/BitmapFactory$Options;Landroid/graphics/Bitmap;IIJ)V

    .line 269
    :cond_b
    if-eqz v4, :cond_d

    .line 271
    iget-object v0, v11, Lcom/bumptech/glide/load/resource/bitmap/p;->b:Landroid/util/DisplayMetrics;

    .line 273
    iget v0, v0, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 275
    invoke-virtual {v4, v0}, Landroid/graphics/Bitmap;->setDensity(I)V

    .line 278
    iget-object v0, v11, Lcom/bumptech/glide/load/resource/bitmap/p;->a:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 280
    invoke-static {v0, v4, v12}, Lcom/bumptech/glide/load/resource/bitmap/f0;->o(Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 287
    move-result v1

    .line 288
    if-nez v1, :cond_c

    .line 290
    iget-object v1, v11, Lcom/bumptech/glide/load/resource/bitmap/p;->a:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 292
    invoke-interface {v1, v4}, Lcom/bumptech/glide/load/engine/bitmap_recycle/e;->e(Landroid/graphics/Bitmap;)V

    .line 295
    :cond_c
    return-object v0

    .line 296
    :cond_d
    const/4 v0, 0x0

    .line 297
    return-object v0

    .line 46
    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private static i(Lcom/bumptech/glide/load/resource/bitmap/w;Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/resource/bitmap/p$b;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)Landroid/graphics/Bitmap;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-interface {p2}, Lcom/bumptech/glide/load/resource/bitmap/p$b;->a()V

    .line 8
    invoke-interface {p0}, Lcom/bumptech/glide/load/resource/bitmap/w;->a()V

    .line 11
    :cond_0
    iget v0, p1, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 13
    iget v1, p1, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 15
    iget-object v2, p1, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 17
    invoke-static {}, Lcom/bumptech/glide/load/resource/bitmap/f0;->i()Ljava/util/concurrent/locks/Lock;

    .line 20
    move-result-object v3

    .line 21
    invoke-interface {v3}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 24
    :try_start_0
    invoke-interface {p0, p1}, Lcom/bumptech/glide/load/resource/bitmap/w;->c(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 27
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    :goto_0
    invoke-static {}, Lcom/bumptech/glide/load/resource/bitmap/f0;->i()Ljava/util/concurrent/locks/Lock;

    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 35
    return-object p0

    .line 36
    :catch_0
    move-exception v3

    .line 37
    :try_start_1
    invoke-static {v3, v0, v1, v2, p1}, Lcom/bumptech/glide/load/resource/bitmap/p;->u(Ljava/lang/IllegalArgumentException;IILjava/lang/String;Landroid/graphics/BitmapFactory$Options;)Ljava/io/IOException;

    .line 40
    move-result-object v0

    .line 41
    const-string v1, "Downsampler"

    .line 43
    const/4 v2, 0x3

    .line 44
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 47
    iget-object v1, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    if-eqz v1, :cond_1

    .line 51
    :try_start_2
    invoke-interface {p3, v1}, Lcom/bumptech/glide/load/engine/bitmap_recycle/e;->e(Landroid/graphics/Bitmap;)V

    .line 54
    const/4 v1, 0x0

    .line 55
    iput-object v1, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 57
    invoke-static {p0, p1, p2, p3}, Lcom/bumptech/glide/load/resource/bitmap/p;->i(Lcom/bumptech/glide/load/resource/bitmap/w;Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/resource/bitmap/p$b;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)Landroid/graphics/Bitmap;

    .line 60
    move-result-object p0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 61
    goto :goto_0

    .line 62
    :catch_1
    :try_start_3
    throw v0

    .line 63
    :cond_1
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 64
    :catchall_0
    move-exception p0

    .line 65
    invoke-static {}, Lcom/bumptech/glide/load/resource/bitmap/f0;->i()Ljava/util/concurrent/locks/Lock;

    .line 68
    move-result-object p1

    .line 69
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 72
    throw p0
.end method

.method private static j(Landroid/graphics/Bitmap;)Ljava/lang/String;
    .locals 3
    .annotation build Landroid/annotation/TargetApi;
        value = 0x13
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    const-string v1, " ("

    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getAllocationByteCount()I

    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    const-string v1, ")"

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    const-string v2, "["

    .line 32
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 38
    move-result v2

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    const-string v2, "x"

    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 50
    move-result v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    const-string v2, "] "

    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method

.method private static declared-synchronized k()Landroid/graphics/BitmapFactory$Options;
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/bumptech/glide/load/resource/bitmap/p;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/bumptech/glide/load/resource/bitmap/p;->q:Ljava/util/Queue;

    .line 6
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    :try_start_1
    invoke-interface {v1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Landroid/graphics/BitmapFactory$Options;

    .line 13
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 14
    if-nez v2, :cond_0

    .line 16
    :try_start_2
    new-instance v2, Landroid/graphics/BitmapFactory$Options;

    .line 18
    invoke-direct {v2}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 21
    invoke-static {v2}, Lcom/bumptech/glide/load/resource/bitmap/p;->w(Landroid/graphics/BitmapFactory$Options;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit v0

    .line 28
    return-object v2

    .line 29
    :catchall_1
    move-exception v2

    .line 30
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 31
    :try_start_4
    throw v2

    .line 32
    :goto_1
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 33
    throw v1
.end method

.method private static l(D)I
    .locals 3

    .prologue
    .line 1
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 3
    cmpg-double v2, p0, v0

    .line 5
    if-gtz v2, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    div-double p0, v0, p0

    .line 10
    :goto_0
    const-wide v0, 0x41dfffffffc00000L    # 2.147483647E9

    .line 15
    mul-double/2addr p0, v0

    .line 16
    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    .line 19
    move-result-wide p0

    .line 20
    long-to-int p0, p0

    .line 21
    return p0
.end method

.method private static m(Lcom/bumptech/glide/load/resource/bitmap/w;Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/resource/bitmap/p$b;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)[I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 4
    invoke-static {p0, p1, p2, p3}, Lcom/bumptech/glide/load/resource/bitmap/p;->i(Lcom/bumptech/glide/load/resource/bitmap/w;Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/resource/bitmap/p$b;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)Landroid/graphics/Bitmap;

    .line 7
    const/4 p0, 0x0

    .line 8
    iput-boolean p0, p1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 10
    iget p0, p1, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 12
    iget p1, p1, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 14
    filled-new-array {p0, p1}, [I

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method private static n(Landroid/graphics/BitmapFactory$Options;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 3
    invoke-static {p0}, Lcom/bumptech/glide/load/resource/bitmap/p;->j(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static r(I)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x5a

    .line 3
    if-eq p0, v0, :cond_1

    .line 5
    const/16 v0, 0x10e

    .line 7
    if-ne p0, v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    return p0
.end method

.method private static s(Landroid/graphics/BitmapFactory$Options;)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    iget p0, p0, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 7
    if-lez p0, :cond_0

    .line 9
    if-eq v0, p0, :cond_0

    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method private static t(IILjava/lang/String;Landroid/graphics/BitmapFactory$Options;Landroid/graphics/Bitmap;IIJ)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p4}, Lcom/bumptech/glide/load/resource/bitmap/p;->j(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 4
    iget-object p0, p3, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 6
    invoke-static {p0}, Lcom/bumptech/glide/load/resource/bitmap/p;->j(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 16
    invoke-static {p7, p8}, Lcom/bumptech/glide/util/g;->a(J)D

    .line 19
    return-void
.end method

.method private static u(Ljava/lang/IllegalArgumentException;IILjava/lang/String;Landroid/graphics/BitmapFactory$Options;)Ljava/io/IOException;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/io/IOException;

    .line 3
    const-string v1, "Exception decoding bitmap, outWidth: "

    .line 5
    const-string v2, ", outHeight: "

    .line 7
    const-string v3, ", outMimeType: "

    .line 9
    invoke-static {v1, p1, v2, p2, v3}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    const-string p2, ", inBitmap: "

    .line 18
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    iget-object p2, p4, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 23
    invoke-static {p2}, Lcom/bumptech/glide/load/resource/bitmap/p;->j(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-direct {v0, p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 37
    return-object v0
.end method

.method private static v(Landroid/graphics/BitmapFactory$Options;)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/load/resource/bitmap/p;->w(Landroid/graphics/BitmapFactory$Options;)V

    .line 4
    sget-object v0, Lcom/bumptech/glide/load/resource/bitmap/p;->q:Ljava/util/Queue;

    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    invoke-interface {v0, p0}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw p0
.end method

.method private static w(Landroid/graphics/BitmapFactory$Options;)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inTempStorage:[B

    .line 4
    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    .line 7
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 9
    const/4 v2, 0x1

    .line 10
    iput v2, p0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 12
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 14
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 16
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 18
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 20
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inPreferredColorSpace:Landroid/graphics/ColorSpace;

    .line 22
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->outColorSpace:Landroid/graphics/ColorSpace;

    .line 24
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->outConfig:Landroid/graphics/Bitmap$Config;

    .line 26
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 28
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 30
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 32
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 34
    iput-boolean v2, p0, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    .line 36
    return-void
.end method

.method private static x(D)I
    .locals 2

    .prologue
    .line 1
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 3
    add-double/2addr p0, v0

    .line 4
    double-to-int p0, p0

    .line 5
    return p0
.end method

.method private static y(Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;II)V
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 3
    sget-object v1, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p0, Landroid/graphics/BitmapFactory$Options;->outConfig:Landroid/graphics/Bitmap$Config;

    .line 10
    if-nez v1, :cond_1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    move-object v0, v1

    .line 14
    :goto_0
    invoke-interface {p1, p2, p3, v0}, Lcom/bumptech/glide/load/engine/bitmap_recycle/e;->g(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 20
    return-void
.end method

.method private z(Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method


# virtual methods
.method public d(Landroid/os/ParcelFileDescriptor;IILcom/bumptech/glide/load/i;)Lcom/bumptech/glide/load/engine/u;
    .locals 6
    .annotation build Landroidx/annotation/x0;
        value = 0x15
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/ParcelFileDescriptor;",
            "II",
            "Lcom/bumptech/glide/load/i;",
            ")",
            "Lcom/bumptech/glide/load/engine/u<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lcom/bumptech/glide/load/resource/bitmap/w$b;

    .line 3
    iget-object v0, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->d:Ljava/util/List;

    .line 5
    iget-object v2, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 7
    invoke-direct {v1, p1, v0, v2}, Lcom/bumptech/glide/load/resource/bitmap/w$b;-><init>(Landroid/os/ParcelFileDescriptor;Ljava/util/List;Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)V

    .line 10
    sget-object v5, Lcom/bumptech/glide/load/resource/bitmap/p;->o:Lcom/bumptech/glide/load/resource/bitmap/p$b;

    .line 12
    move-object v0, p0

    .line 13
    move v2, p2

    .line 14
    move v3, p3

    .line 15
    move-object v4, p4

    .line 16
    invoke-direct/range {v0 .. v5}, Lcom/bumptech/glide/load/resource/bitmap/p;->e(Lcom/bumptech/glide/load/resource/bitmap/w;IILcom/bumptech/glide/load/i;Lcom/bumptech/glide/load/resource/bitmap/p$b;)Lcom/bumptech/glide/load/engine/u;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public f(Ljava/io/InputStream;IILcom/bumptech/glide/load/i;)Lcom/bumptech/glide/load/engine/u;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            "II",
            "Lcom/bumptech/glide/load/i;",
            ")",
            "Lcom/bumptech/glide/load/engine/u<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v5, Lcom/bumptech/glide/load/resource/bitmap/p;->o:Lcom/bumptech/glide/load/resource/bitmap/p$b;

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    move-object v4, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lcom/bumptech/glide/load/resource/bitmap/p;->g(Ljava/io/InputStream;IILcom/bumptech/glide/load/i;Lcom/bumptech/glide/load/resource/bitmap/p$b;)Lcom/bumptech/glide/load/engine/u;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public g(Ljava/io/InputStream;IILcom/bumptech/glide/load/i;Lcom/bumptech/glide/load/resource/bitmap/p$b;)Lcom/bumptech/glide/load/engine/u;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            "II",
            "Lcom/bumptech/glide/load/i;",
            "Lcom/bumptech/glide/load/resource/bitmap/p$b;",
            ")",
            "Lcom/bumptech/glide/load/engine/u<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lcom/bumptech/glide/load/resource/bitmap/w$a;

    .line 3
    iget-object v0, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->d:Ljava/util/List;

    .line 5
    iget-object v2, p0, Lcom/bumptech/glide/load/resource/bitmap/p;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 7
    invoke-direct {v1, p1, v0, v2}, Lcom/bumptech/glide/load/resource/bitmap/w$a;-><init>(Ljava/io/InputStream;Ljava/util/List;Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)V

    .line 10
    move-object v0, p0

    .line 11
    move v2, p2

    .line 12
    move v3, p3

    .line 13
    move-object v4, p4

    .line 14
    move-object v5, p5

    .line 15
    invoke-direct/range {v0 .. v5}, Lcom/bumptech/glide/load/resource/bitmap/p;->e(Lcom/bumptech/glide/load/resource/bitmap/w;IILcom/bumptech/glide/load/i;Lcom/bumptech/glide/load/resource/bitmap/p$b;)Lcom/bumptech/glide/load/engine/u;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public o(Landroid/os/ParcelFileDescriptor;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public p(Ljava/io/InputStream;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public q(Ljava/nio/ByteBuffer;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

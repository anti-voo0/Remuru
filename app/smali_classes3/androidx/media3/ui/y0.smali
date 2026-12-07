.class final Landroidx/media3/ui/y0;
.super Ljava/lang/Object;
.source "SubtitlePainter.java"


# static fields
.field private static final K:Ljava/lang/String;

.field private static final L:F = 0.125f


# instance fields
.field private A:I

.field private B:I

.field private C:I

.field private D:I

.field private E:Landroid/text/StaticLayout;

.field private F:Landroid/text/StaticLayout;

.field private G:I

.field private H:I

.field private I:I

.field private J:Landroid/graphics/Rect;

.field private final a:F

.field private final b:F

.field private final c:F

.field private final d:F

.field private final e:F

.field private final f:Landroid/text/TextPaint;

.field private final g:Landroid/graphics/Paint;

.field private final h:Landroid/graphics/Paint;

.field private i:Ljava/lang/CharSequence;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Landroid/text/Layout$Alignment;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:Landroid/graphics/Bitmap;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:F

.field private m:I

.field private n:I

.field private o:F

.field private p:I

.field private q:F

.field private r:F

.field private s:I

.field private t:I

.field private u:I

.field private v:I

.field private w:I

.field private x:F

.field private y:F

.field private z:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SubtitlePainter"

    sput-object v0, Landroidx/media3/ui/y0;->K:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const v0, 0x1010217

    .line 7
    const v1, 0x1010218

    .line 10
    filled-new-array {v0, v1}, [I

    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {p1, v1, v0, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, v2, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 23
    move-result v1

    .line 24
    int-to-float v1, v1

    .line 25
    iput v1, p0, Landroidx/media3/ui/y0;->e:F

    .line 27
    const/high16 v1, 0x3f800000    # 1.0f

    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-virtual {v0, v2, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 33
    move-result v1

    .line 34
    iput v1, p0, Landroidx/media3/ui/y0;->d:F

    .line 36
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 39
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 46
    move-result-object p1

    .line 47
    iget p1, p1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 49
    int-to-float p1, p1

    .line 50
    const/high16 v0, 0x40000000    # 2.0f

    .line 52
    mul-float/2addr p1, v0

    .line 53
    const/high16 v0, 0x43200000    # 160.0f

    .line 55
    div-float/2addr p1, v0

    .line 56
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 59
    move-result p1

    .line 60
    int-to-float p1, p1

    .line 61
    iput p1, p0, Landroidx/media3/ui/y0;->a:F

    .line 63
    iput p1, p0, Landroidx/media3/ui/y0;->b:F

    .line 65
    iput p1, p0, Landroidx/media3/ui/y0;->c:F

    .line 67
    new-instance p1, Landroid/text/TextPaint;

    .line 69
    invoke-direct {p1}, Landroid/text/TextPaint;-><init>()V

    .line 72
    iput-object p1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 74
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 77
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setSubpixelText(Z)V

    .line 80
    new-instance p1, Landroid/graphics/Paint;

    .line 82
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 85
    iput-object p1, p0, Landroidx/media3/ui/y0;->g:Landroid/graphics/Paint;

    .line 87
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 90
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 92
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 95
    new-instance p1, Landroid/graphics/Paint;

    .line 97
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 100
    iput-object p1, p0, Landroidx/media3/ui/y0;->h:Landroid/graphics/Paint;

    .line 102
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 105
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 108
    return-void
.end method

.method private static a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z
    .locals 0
    .param p0    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eq p0, p1, :cond_1

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method private c(Landroid/graphics/Canvas;)V
    .locals 4
    .annotation runtime Lxc/m;
        value = {
            "cueBitmap",
            "bitmapRect"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/y0;->k:Landroid/graphics/Bitmap;

    .line 3
    iget-object v1, p0, Landroidx/media3/ui/y0;->J:Landroid/graphics/Rect;

    .line 5
    iget-object v2, p0, Landroidx/media3/ui/y0;->h:Landroid/graphics/Paint;

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 11
    return-void
.end method

.method private d(Landroid/graphics/Canvas;Z)V
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-direct {p0, p1}, Landroidx/media3/ui/y0;->e(Landroid/graphics/Canvas;)V

    .line 6
    return-void

    .line 7
    :cond_0
    iget-object p2, p0, Landroidx/media3/ui/y0;->J:Landroid/graphics/Rect;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object p2, p0, Landroidx/media3/ui/y0;->k:Landroid/graphics/Bitmap;

    .line 14
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-direct {p0, p1}, Landroidx/media3/ui/y0;->c(Landroid/graphics/Canvas;)V

    .line 20
    return-void
.end method

.method private e(Landroid/graphics/Canvas;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/y0;->E:Landroid/text/StaticLayout;

    .line 3
    iget-object v1, p0, Landroidx/media3/ui/y0;->F:Landroid/text/StaticLayout;

    .line 5
    if-eqz v0, :cond_9

    .line 7
    if-nez v1, :cond_0

    .line 9
    goto/16 :goto_4

    .line 11
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 14
    move-result v2

    .line 15
    iget v3, p0, Landroidx/media3/ui/y0;->G:I

    .line 17
    int-to-float v3, v3

    .line 18
    iget v4, p0, Landroidx/media3/ui/y0;->H:I

    .line 20
    int-to-float v4, v4

    .line 21
    invoke-virtual {p1, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 24
    iget v3, p0, Landroidx/media3/ui/y0;->u:I

    .line 26
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 29
    move-result v3

    .line 30
    if-lez v3, :cond_1

    .line 32
    iget-object v3, p0, Landroidx/media3/ui/y0;->g:Landroid/graphics/Paint;

    .line 34
    iget v4, p0, Landroidx/media3/ui/y0;->u:I

    .line 36
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 39
    iget v3, p0, Landroidx/media3/ui/y0;->I:I

    .line 41
    neg-int v3, v3

    .line 42
    int-to-float v5, v3

    .line 43
    invoke-virtual {v0}, Landroid/text/Layout;->getWidth()I

    .line 46
    move-result v3

    .line 47
    iget v4, p0, Landroidx/media3/ui/y0;->I:I

    .line 49
    add-int/2addr v3, v4

    .line 50
    int-to-float v7, v3

    .line 51
    invoke-virtual {v0}, Landroid/text/Layout;->getHeight()I

    .line 54
    move-result v3

    .line 55
    int-to-float v8, v3

    .line 56
    iget-object v9, p0, Landroidx/media3/ui/y0;->g:Landroid/graphics/Paint;

    .line 58
    const/4 v6, 0x0

    .line 59
    move-object v4, p1

    .line 60
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    move-object v4, p1

    .line 65
    :goto_0
    iget p1, p0, Landroidx/media3/ui/y0;->w:I

    .line 67
    const/4 v3, 0x0

    .line 68
    const/4 v5, 0x1

    .line 69
    if-ne p1, v5, :cond_2

    .line 71
    iget-object p1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 73
    sget-object v5, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 75
    invoke-virtual {p1, v5}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 78
    iget-object p1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 80
    iget v5, p0, Landroidx/media3/ui/y0;->a:F

    .line 82
    invoke-virtual {p1, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 85
    iget-object p1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 87
    iget v5, p0, Landroidx/media3/ui/y0;->v:I

    .line 89
    invoke-virtual {p1, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 92
    iget-object p1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 94
    sget-object v5, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 96
    invoke-virtual {p1, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 99
    invoke-virtual {v1, v4}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 102
    goto :goto_3

    .line 103
    :cond_2
    const/4 v6, 0x2

    .line 104
    if-ne p1, v6, :cond_3

    .line 106
    iget-object p1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 108
    iget v1, p0, Landroidx/media3/ui/y0;->b:F

    .line 110
    iget v5, p0, Landroidx/media3/ui/y0;->c:F

    .line 112
    iget v6, p0, Landroidx/media3/ui/y0;->v:I

    .line 114
    invoke-virtual {p1, v1, v5, v5, v6}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 117
    goto :goto_3

    .line 118
    :cond_3
    const/4 v6, 0x3

    .line 119
    if-eq p1, v6, :cond_4

    .line 121
    const/4 v7, 0x4

    .line 122
    if-ne p1, v7, :cond_8

    .line 124
    :cond_4
    if-ne p1, v6, :cond_5

    .line 126
    goto :goto_1

    .line 127
    :cond_5
    move v5, v3

    .line 128
    :goto_1
    const/4 p1, -0x1

    .line 129
    if-eqz v5, :cond_6

    .line 131
    move v6, p1

    .line 132
    goto :goto_2

    .line 133
    :cond_6
    iget v6, p0, Landroidx/media3/ui/y0;->v:I

    .line 135
    :goto_2
    if-eqz v5, :cond_7

    .line 137
    iget p1, p0, Landroidx/media3/ui/y0;->v:I

    .line 139
    :cond_7
    iget v5, p0, Landroidx/media3/ui/y0;->b:F

    .line 141
    const/high16 v7, 0x40000000    # 2.0f

    .line 143
    div-float/2addr v5, v7

    .line 144
    iget-object v7, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 146
    iget v8, p0, Landroidx/media3/ui/y0;->s:I

    .line 148
    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 151
    iget-object v7, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 153
    sget-object v8, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 155
    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 158
    iget-object v7, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 160
    iget v8, p0, Landroidx/media3/ui/y0;->b:F

    .line 162
    neg-float v9, v5

    .line 163
    invoke-virtual {v7, v8, v9, v9, v6}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 166
    invoke-virtual {v1, v4}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 169
    iget-object v1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 171
    iget v6, p0, Landroidx/media3/ui/y0;->b:F

    .line 173
    invoke-virtual {v1, v6, v5, v5, p1}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 176
    :cond_8
    :goto_3
    iget-object p1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 178
    iget v1, p0, Landroidx/media3/ui/y0;->s:I

    .line 180
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 183
    iget-object p1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 185
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 187
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 190
    invoke-virtual {v0, v4}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 193
    iget-object p1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 195
    const/4 v0, 0x0

    .line 196
    invoke-virtual {p1, v0, v0, v0, v3}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 199
    invoke-virtual {v4, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 202
    :cond_9
    :goto_4
    return-void
.end method

.method private f()V
    .locals 7
    .annotation runtime Lxc/m;
        value = {
            "cueBitmap"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/y0;->k:Landroid/graphics/Bitmap;

    .line 3
    iget v1, p0, Landroidx/media3/ui/y0;->C:I

    .line 5
    iget v2, p0, Landroidx/media3/ui/y0;->A:I

    .line 7
    sub-int/2addr v1, v2

    .line 8
    iget v3, p0, Landroidx/media3/ui/y0;->D:I

    .line 10
    iget v4, p0, Landroidx/media3/ui/y0;->B:I

    .line 12
    sub-int/2addr v3, v4

    .line 13
    int-to-float v2, v2

    .line 14
    int-to-float v1, v1

    .line 15
    iget v5, p0, Landroidx/media3/ui/y0;->o:F

    .line 17
    mul-float/2addr v5, v1

    .line 18
    add-float/2addr v5, v2

    .line 19
    int-to-float v2, v4

    .line 20
    int-to-float v3, v3

    .line 21
    iget v4, p0, Landroidx/media3/ui/y0;->l:F

    .line 23
    mul-float/2addr v4, v3

    .line 24
    add-float/2addr v4, v2

    .line 25
    iget v2, p0, Landroidx/media3/ui/y0;->q:F

    .line 27
    mul-float/2addr v1, v2

    .line 28
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 31
    move-result v1

    .line 32
    iget v2, p0, Landroidx/media3/ui/y0;->r:F

    .line 34
    const v6, -0x800001

    .line 37
    cmpl-float v6, v2, v6

    .line 39
    if-eqz v6, :cond_0

    .line 41
    mul-float/2addr v3, v2

    .line 42
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 45
    move-result v0

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    int-to-float v2, v1

    .line 48
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 51
    move-result v3

    .line 52
    int-to-float v3, v3

    .line 53
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 56
    move-result v0

    .line 57
    int-to-float v0, v0

    .line 58
    div-float/2addr v3, v0

    .line 59
    mul-float/2addr v3, v2

    .line 60
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 63
    move-result v0

    .line 64
    :goto_0
    iget v2, p0, Landroidx/media3/ui/y0;->p:I

    .line 66
    const/4 v3, 0x1

    .line 67
    const/4 v6, 0x2

    .line 68
    if-ne v2, v6, :cond_1

    .line 70
    int-to-float v2, v1

    .line 71
    :goto_1
    sub-float/2addr v5, v2

    .line 72
    goto :goto_2

    .line 73
    :cond_1
    if-ne v2, v3, :cond_2

    .line 75
    div-int/lit8 v2, v1, 0x2

    .line 77
    int-to-float v2, v2

    .line 78
    goto :goto_1

    .line 79
    :cond_2
    :goto_2
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 82
    move-result v2

    .line 83
    iget v5, p0, Landroidx/media3/ui/y0;->n:I

    .line 85
    if-ne v5, v6, :cond_3

    .line 87
    int-to-float v3, v0

    .line 88
    :goto_3
    sub-float/2addr v4, v3

    .line 89
    goto :goto_4

    .line 90
    :cond_3
    if-ne v5, v3, :cond_4

    .line 92
    div-int/lit8 v3, v0, 0x2

    .line 94
    int-to-float v3, v3

    .line 95
    goto :goto_3

    .line 96
    :cond_4
    :goto_4
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 99
    move-result v3

    .line 100
    new-instance v4, Landroid/graphics/Rect;

    .line 102
    add-int/2addr v1, v2

    .line 103
    add-int/2addr v0, v3

    .line 104
    invoke-direct {v4, v2, v3, v1, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 107
    iput-object v4, p0, Landroidx/media3/ui/y0;->J:Landroid/graphics/Rect;

    .line 109
    return-void
.end method

.method private g()V
    .locals 24
    .annotation runtime Lxc/m;
        value = {
            "cueText"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/ui/y0;->i:Ljava/lang/CharSequence;

    .line 5
    instance-of v2, v1, Landroid/text/SpannableStringBuilder;

    .line 7
    if-eqz v2, :cond_0

    .line 9
    check-cast v1, Landroid/text/SpannableStringBuilder;

    .line 11
    :goto_0
    move-object v4, v1

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    new-instance v1, Landroid/text/SpannableStringBuilder;

    .line 15
    iget-object v2, v0, Landroidx/media3/ui/y0;->i:Ljava/lang/CharSequence;

    .line 17
    invoke-direct {v1, v2}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    iget v1, v0, Landroidx/media3/ui/y0;->C:I

    .line 23
    iget v2, v0, Landroidx/media3/ui/y0;->A:I

    .line 25
    sub-int/2addr v1, v2

    .line 26
    iget v2, v0, Landroidx/media3/ui/y0;->D:I

    .line 28
    iget v3, v0, Landroidx/media3/ui/y0;->B:I

    .line 30
    sub-int/2addr v2, v3

    .line 31
    iget-object v3, v0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 33
    iget v5, v0, Landroidx/media3/ui/y0;->x:F

    .line 35
    invoke-virtual {v3, v5}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 38
    iget v3, v0, Landroidx/media3/ui/y0;->x:F

    .line 40
    const/high16 v5, 0x3e000000    # 0.125f

    .line 42
    mul-float/2addr v3, v5

    .line 43
    const/high16 v5, 0x3f000000    # 0.5f

    .line 45
    add-float/2addr v3, v5

    .line 46
    float-to-int v11, v3

    .line 47
    mul-int/lit8 v12, v11, 0x2

    .line 49
    sub-int v3, v1, v12

    .line 51
    iget v5, v0, Landroidx/media3/ui/y0;->q:F

    .line 53
    const v13, -0x800001

    .line 56
    cmpl-float v6, v5, v13

    .line 58
    if-eqz v6, :cond_1

    .line 60
    int-to-float v3, v3

    .line 61
    mul-float/2addr v3, v5

    .line 62
    float-to-int v3, v3

    .line 63
    :cond_1
    move v6, v3

    .line 64
    const-string v14, "SubtitlePainter"

    .line 66
    if-gtz v6, :cond_2

    .line 68
    const-string v1, "Skipped drawing subtitle cue (insufficient space)"

    .line 70
    invoke-static {v14, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    return-void

    .line 74
    :cond_2
    iget v3, v0, Landroidx/media3/ui/y0;->y:F

    .line 76
    const/4 v15, 0x0

    .line 77
    cmpl-float v3, v3, v15

    .line 79
    const/high16 v5, 0xff0000

    .line 81
    const/4 v7, 0x0

    .line 82
    if-lez v3, :cond_3

    .line 84
    new-instance v3, Landroid/text/style/AbsoluteSizeSpan;

    .line 86
    iget v8, v0, Landroidx/media3/ui/y0;->y:F

    .line 88
    float-to-int v8, v8

    .line 89
    invoke-direct {v3, v8}, Landroid/text/style/AbsoluteSizeSpan;-><init>(I)V

    .line 92
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 95
    move-result v8

    .line 96
    invoke-virtual {v4, v3, v7, v8, v5}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 99
    :cond_3
    new-instance v3, Landroid/text/SpannableStringBuilder;

    .line 101
    invoke-direct {v3, v4}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 104
    iget v8, v0, Landroidx/media3/ui/y0;->w:I

    .line 106
    const/4 v9, 0x1

    .line 107
    if-ne v8, v9, :cond_4

    .line 109
    invoke-virtual {v3}, Landroid/text/SpannableStringBuilder;->length()I

    .line 112
    move-result v8

    .line 113
    const-class v10, Landroid/text/style/ForegroundColorSpan;

    .line 115
    invoke-virtual {v3, v7, v8, v10}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 118
    move-result-object v8

    .line 119
    check-cast v8, [Landroid/text/style/ForegroundColorSpan;

    .line 121
    array-length v10, v8

    .line 122
    move v9, v7

    .line 123
    :goto_2
    if-ge v9, v10, :cond_4

    .line 125
    move/from16 v17, v13

    .line 127
    aget-object v13, v8, v9

    .line 129
    invoke-virtual {v3, v13}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    .line 132
    add-int/lit8 v9, v9, 0x1

    .line 134
    move/from16 v13, v17

    .line 136
    goto :goto_2

    .line 137
    :cond_4
    move/from16 v17, v13

    .line 139
    iget v8, v0, Landroidx/media3/ui/y0;->t:I

    .line 141
    invoke-static {v8}, Landroid/graphics/Color;->alpha(I)I

    .line 144
    move-result v8

    .line 145
    const/4 v13, 0x2

    .line 146
    if-lez v8, :cond_7

    .line 148
    iget v8, v0, Landroidx/media3/ui/y0;->w:I

    .line 150
    if-eqz v8, :cond_6

    .line 152
    if-ne v8, v13, :cond_5

    .line 154
    goto :goto_3

    .line 155
    :cond_5
    new-instance v8, Landroid/text/style/BackgroundColorSpan;

    .line 157
    iget v9, v0, Landroidx/media3/ui/y0;->t:I

    .line 159
    invoke-direct {v8, v9}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    .line 162
    invoke-virtual {v3}, Landroid/text/SpannableStringBuilder;->length()I

    .line 165
    move-result v9

    .line 166
    invoke-virtual {v3, v8, v7, v9, v5}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 169
    goto :goto_4

    .line 170
    :cond_6
    :goto_3
    new-instance v8, Landroid/text/style/BackgroundColorSpan;

    .line 172
    iget v9, v0, Landroidx/media3/ui/y0;->t:I

    .line 174
    invoke-direct {v8, v9}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    .line 177
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 180
    move-result v9

    .line 181
    invoke-virtual {v4, v8, v7, v9, v5}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 184
    :cond_7
    :goto_4
    iget-object v5, v0, Landroidx/media3/ui/y0;->j:Landroid/text/Layout$Alignment;

    .line 186
    if-nez v5, :cond_8

    .line 188
    sget-object v5, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 190
    :cond_8
    move-object/from16 v20, v5

    .line 192
    move-object v5, v3

    .line 193
    new-instance v3, Landroid/text/StaticLayout;

    .line 195
    move-object v8, v5

    .line 196
    iget-object v5, v0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 198
    move-object v9, v8

    .line 199
    iget v8, v0, Landroidx/media3/ui/y0;->d:F

    .line 201
    move-object v10, v9

    .line 202
    iget v9, v0, Landroidx/media3/ui/y0;->e:F

    .line 204
    move-object/from16 v18, v10

    .line 206
    const/4 v10, 0x1

    .line 207
    move/from16 v19, v15

    .line 209
    move-object/from16 v7, v20

    .line 211
    const/4 v15, 0x1

    .line 212
    invoke-direct/range {v3 .. v10}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 215
    iput-object v3, v0, Landroidx/media3/ui/y0;->E:Landroid/text/StaticLayout;

    .line 217
    invoke-virtual {v3}, Landroid/text/Layout;->getHeight()I

    .line 220
    move-result v3

    .line 221
    iget-object v5, v0, Landroidx/media3/ui/y0;->E:Landroid/text/StaticLayout;

    .line 223
    invoke-virtual {v5}, Landroid/text/StaticLayout;->getLineCount()I

    .line 226
    move-result v5

    .line 227
    const/4 v8, 0x0

    .line 228
    const/4 v9, 0x0

    .line 229
    :goto_5
    if-ge v9, v5, :cond_9

    .line 231
    iget-object v10, v0, Landroidx/media3/ui/y0;->E:Landroid/text/StaticLayout;

    .line 233
    invoke-virtual {v10, v9}, Landroid/text/Layout;->getLineWidth(I)F

    .line 236
    move-result v10

    .line 237
    move-object/from16 v20, v14

    .line 239
    float-to-double v13, v10

    .line 240
    invoke-static {v13, v14}, Ljava/lang/Math;->ceil(D)D

    .line 243
    move-result-wide v13

    .line 244
    double-to-int v10, v13

    .line 245
    invoke-static {v10, v8}, Ljava/lang/Math;->max(II)I

    .line 248
    move-result v8

    .line 249
    add-int/lit8 v9, v9, 0x1

    .line 251
    move-object/from16 v14, v20

    .line 253
    const/4 v13, 0x2

    .line 254
    goto :goto_5

    .line 255
    :cond_9
    move-object/from16 v20, v14

    .line 257
    iget v5, v0, Landroidx/media3/ui/y0;->q:F

    .line 259
    cmpl-float v5, v5, v17

    .line 261
    if-eqz v5, :cond_a

    .line 263
    if-ge v8, v6, :cond_a

    .line 265
    goto :goto_6

    .line 266
    :cond_a
    move v6, v8

    .line 267
    :goto_6
    add-int/2addr v6, v12

    .line 268
    iget v5, v0, Landroidx/media3/ui/y0;->o:F

    .line 270
    cmpl-float v8, v5, v17

    .line 272
    if-eqz v8, :cond_d

    .line 274
    int-to-float v1, v1

    .line 275
    mul-float/2addr v1, v5

    .line 276
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 279
    move-result v1

    .line 280
    iget v5, v0, Landroidx/media3/ui/y0;->A:I

    .line 282
    add-int/2addr v1, v5

    .line 283
    iget v8, v0, Landroidx/media3/ui/y0;->p:I

    .line 285
    if-eq v8, v15, :cond_c

    .line 287
    const/4 v9, 0x2

    .line 288
    if-eq v8, v9, :cond_b

    .line 290
    goto :goto_7

    .line 291
    :cond_b
    sub-int/2addr v1, v6

    .line 292
    goto :goto_7

    .line 293
    :cond_c
    const/4 v9, 0x2

    .line 294
    mul-int/lit8 v1, v1, 0x2

    .line 296
    sub-int/2addr v1, v6

    .line 297
    div-int/2addr v1, v9

    .line 298
    :goto_7
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 301
    move-result v1

    .line 302
    add-int/2addr v6, v1

    .line 303
    iget v5, v0, Landroidx/media3/ui/y0;->C:I

    .line 305
    invoke-static {v6, v5}, Ljava/lang/Math;->min(II)I

    .line 308
    move-result v5

    .line 309
    goto :goto_8

    .line 310
    :cond_d
    const/4 v9, 0x2

    .line 311
    sub-int/2addr v1, v6

    .line 312
    div-int/2addr v1, v9

    .line 313
    iget v5, v0, Landroidx/media3/ui/y0;->A:I

    .line 315
    add-int/2addr v1, v5

    .line 316
    add-int v5, v1, v6

    .line 318
    :goto_8
    sub-int v6, v5, v1

    .line 320
    if-gtz v6, :cond_e

    .line 322
    const-string v1, "Skipped drawing subtitle cue (invalid horizontal positioning)"

    .line 324
    move-object/from16 v2, v20

    .line 326
    invoke-static {v2, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 329
    return-void

    .line 330
    :cond_e
    iget v5, v0, Landroidx/media3/ui/y0;->l:F

    .line 332
    cmpl-float v8, v5, v17

    .line 334
    if-eqz v8, :cond_14

    .line 336
    iget v8, v0, Landroidx/media3/ui/y0;->m:I

    .line 338
    if-nez v8, :cond_10

    .line 340
    int-to-float v2, v2

    .line 341
    mul-float/2addr v2, v5

    .line 342
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 345
    move-result v2

    .line 346
    iget v5, v0, Landroidx/media3/ui/y0;->B:I

    .line 348
    add-int/2addr v2, v5

    .line 349
    iget v5, v0, Landroidx/media3/ui/y0;->n:I

    .line 351
    const/4 v9, 0x2

    .line 352
    if-ne v5, v9, :cond_f

    .line 354
    goto :goto_9

    .line 355
    :cond_f
    if-ne v5, v15, :cond_12

    .line 357
    mul-int/lit8 v2, v2, 0x2

    .line 359
    sub-int/2addr v2, v3

    .line 360
    div-int/2addr v2, v9

    .line 361
    goto :goto_a

    .line 362
    :cond_10
    iget-object v2, v0, Landroidx/media3/ui/y0;->E:Landroid/text/StaticLayout;

    .line 364
    const/4 v5, 0x0

    .line 365
    invoke-virtual {v2, v5}, Landroid/text/Layout;->getLineBottom(I)I

    .line 368
    move-result v2

    .line 369
    iget-object v8, v0, Landroidx/media3/ui/y0;->E:Landroid/text/StaticLayout;

    .line 371
    invoke-virtual {v8, v5}, Landroid/text/StaticLayout;->getLineTop(I)I

    .line 374
    move-result v5

    .line 375
    sub-int/2addr v2, v5

    .line 376
    iget v5, v0, Landroidx/media3/ui/y0;->l:F

    .line 378
    cmpl-float v8, v5, v19

    .line 380
    if-ltz v8, :cond_11

    .line 382
    int-to-float v2, v2

    .line 383
    mul-float/2addr v5, v2

    .line 384
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 387
    move-result v2

    .line 388
    iget v5, v0, Landroidx/media3/ui/y0;->B:I

    .line 390
    add-int/2addr v2, v5

    .line 391
    goto :goto_a

    .line 392
    :cond_11
    const/high16 v8, 0x3f800000    # 1.0f

    .line 394
    add-float/2addr v5, v8

    .line 395
    int-to-float v2, v2

    .line 396
    mul-float/2addr v5, v2

    .line 397
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 400
    move-result v2

    .line 401
    iget v5, v0, Landroidx/media3/ui/y0;->D:I

    .line 403
    add-int/2addr v2, v5

    .line 404
    :goto_9
    sub-int/2addr v2, v3

    .line 405
    :cond_12
    :goto_a
    add-int v5, v2, v3

    .line 407
    iget v8, v0, Landroidx/media3/ui/y0;->D:I

    .line 409
    if-le v5, v8, :cond_13

    .line 411
    sub-int v2, v8, v3

    .line 413
    goto :goto_b

    .line 414
    :cond_13
    iget v3, v0, Landroidx/media3/ui/y0;->B:I

    .line 416
    if-ge v2, v3, :cond_15

    .line 418
    move v2, v3

    .line 419
    goto :goto_b

    .line 420
    :cond_14
    iget v5, v0, Landroidx/media3/ui/y0;->D:I

    .line 422
    sub-int/2addr v5, v3

    .line 423
    int-to-float v2, v2

    .line 424
    iget v3, v0, Landroidx/media3/ui/y0;->z:F

    .line 426
    mul-float/2addr v2, v3

    .line 427
    float-to-int v2, v2

    .line 428
    sub-int v2, v5, v2

    .line 430
    :cond_15
    :goto_b
    new-instance v3, Landroid/text/StaticLayout;

    .line 432
    iget-object v5, v0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 434
    iget v8, v0, Landroidx/media3/ui/y0;->d:F

    .line 436
    iget v9, v0, Landroidx/media3/ui/y0;->e:F

    .line 438
    const/4 v10, 0x1

    .line 439
    invoke-direct/range {v3 .. v10}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 442
    move/from16 v19, v6

    .line 444
    iput-object v3, v0, Landroidx/media3/ui/y0;->E:Landroid/text/StaticLayout;

    .line 446
    new-instance v16, Landroid/text/StaticLayout;

    .line 448
    iget-object v3, v0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 450
    iget v4, v0, Landroidx/media3/ui/y0;->d:F

    .line 452
    iget v5, v0, Landroidx/media3/ui/y0;->e:F

    .line 454
    const/16 v23, 0x1

    .line 456
    move/from16 v21, v4

    .line 458
    move/from16 v22, v5

    .line 460
    move-object/from16 v20, v7

    .line 462
    move-object/from16 v17, v18

    .line 464
    move-object/from16 v18, v3

    .line 466
    invoke-direct/range {v16 .. v23}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 469
    move-object/from16 v3, v16

    .line 471
    iput-object v3, v0, Landroidx/media3/ui/y0;->F:Landroid/text/StaticLayout;

    .line 473
    iput v1, v0, Landroidx/media3/ui/y0;->G:I

    .line 475
    iput v2, v0, Landroidx/media3/ui/y0;->H:I

    .line 477
    iput v11, v0, Landroidx/media3/ui/y0;->I:I

    .line 479
    return-void
.end method


# virtual methods
.method public b(Landroidx/media3/common/text/a;Landroidx/media3/ui/c;FFFLandroid/graphics/Canvas;IIII)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-eqz v0, :cond_3

    .line 10
    iget-object v1, p1, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 12
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 18
    return-void

    .line 19
    :cond_1
    iget-boolean v1, p1, Landroidx/media3/common/text/a;->l:Z

    .line 21
    if-eqz v1, :cond_2

    .line 23
    iget v1, p1, Landroidx/media3/common/text/a;->m:I

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    iget v1, p2, Landroidx/media3/ui/c;->c:I

    .line 28
    goto :goto_1

    .line 29
    :cond_3
    const/high16 v1, -0x1000000

    .line 31
    :goto_1
    iget-object v2, p0, Landroidx/media3/ui/y0;->i:Ljava/lang/CharSequence;

    .line 33
    iget-object v3, p1, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 35
    invoke-static {v2, v3}, Landroidx/media3/ui/y0;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_4

    .line 41
    iget-object v2, p0, Landroidx/media3/ui/y0;->j:Landroid/text/Layout$Alignment;

    .line 43
    iget-object v3, p1, Landroidx/media3/common/text/a;->b:Landroid/text/Layout$Alignment;

    .line 45
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_4

    .line 51
    iget-object v2, p0, Landroidx/media3/ui/y0;->k:Landroid/graphics/Bitmap;

    .line 53
    iget-object v3, p1, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 55
    if-ne v2, v3, :cond_4

    .line 57
    iget v2, p0, Landroidx/media3/ui/y0;->l:F

    .line 59
    iget v3, p1, Landroidx/media3/common/text/a;->e:F

    .line 61
    cmpl-float v2, v2, v3

    .line 63
    if-nez v2, :cond_4

    .line 65
    iget v2, p0, Landroidx/media3/ui/y0;->m:I

    .line 67
    iget v3, p1, Landroidx/media3/common/text/a;->f:I

    .line 69
    if-ne v2, v3, :cond_4

    .line 71
    iget v2, p0, Landroidx/media3/ui/y0;->n:I

    .line 73
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    move-result-object v2

    .line 77
    iget v3, p1, Landroidx/media3/common/text/a;->g:I

    .line 79
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_4

    .line 89
    iget v2, p0, Landroidx/media3/ui/y0;->o:F

    .line 91
    iget v3, p1, Landroidx/media3/common/text/a;->h:F

    .line 93
    cmpl-float v2, v2, v3

    .line 95
    if-nez v2, :cond_4

    .line 97
    iget v2, p0, Landroidx/media3/ui/y0;->p:I

    .line 99
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    move-result-object v2

    .line 103
    iget v3, p1, Landroidx/media3/common/text/a;->i:I

    .line 105
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_4

    .line 115
    iget v2, p0, Landroidx/media3/ui/y0;->q:F

    .line 117
    iget v3, p1, Landroidx/media3/common/text/a;->j:F

    .line 119
    cmpl-float v2, v2, v3

    .line 121
    if-nez v2, :cond_4

    .line 123
    iget v2, p0, Landroidx/media3/ui/y0;->r:F

    .line 125
    iget v3, p1, Landroidx/media3/common/text/a;->k:F

    .line 127
    cmpl-float v2, v2, v3

    .line 129
    if-nez v2, :cond_4

    .line 131
    iget v2, p0, Landroidx/media3/ui/y0;->s:I

    .line 133
    iget v3, p2, Landroidx/media3/ui/c;->a:I

    .line 135
    if-ne v2, v3, :cond_4

    .line 137
    iget v2, p0, Landroidx/media3/ui/y0;->t:I

    .line 139
    iget v3, p2, Landroidx/media3/ui/c;->b:I

    .line 141
    if-ne v2, v3, :cond_4

    .line 143
    iget v2, p0, Landroidx/media3/ui/y0;->u:I

    .line 145
    if-ne v2, v1, :cond_4

    .line 147
    iget v2, p0, Landroidx/media3/ui/y0;->w:I

    .line 149
    iget v3, p2, Landroidx/media3/ui/c;->d:I

    .line 151
    if-ne v2, v3, :cond_4

    .line 153
    iget v2, p0, Landroidx/media3/ui/y0;->v:I

    .line 155
    iget v3, p2, Landroidx/media3/ui/c;->e:I

    .line 157
    if-ne v2, v3, :cond_4

    .line 159
    iget-object v2, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 161
    invoke-virtual {v2}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    .line 164
    move-result-object v2

    .line 165
    iget-object v3, p2, Landroidx/media3/ui/c;->f:Landroid/graphics/Typeface;

    .line 167
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 170
    move-result v2

    .line 171
    if-eqz v2, :cond_4

    .line 173
    iget v2, p0, Landroidx/media3/ui/y0;->x:F

    .line 175
    cmpl-float v2, v2, p3

    .line 177
    if-nez v2, :cond_4

    .line 179
    iget v2, p0, Landroidx/media3/ui/y0;->y:F

    .line 181
    cmpl-float v2, v2, p4

    .line 183
    if-nez v2, :cond_4

    .line 185
    iget v2, p0, Landroidx/media3/ui/y0;->z:F

    .line 187
    cmpl-float v2, v2, p5

    .line 189
    if-nez v2, :cond_4

    .line 191
    iget v2, p0, Landroidx/media3/ui/y0;->A:I

    .line 193
    if-ne v2, p7, :cond_4

    .line 195
    iget v2, p0, Landroidx/media3/ui/y0;->B:I

    .line 197
    if-ne v2, p8, :cond_4

    .line 199
    iget v2, p0, Landroidx/media3/ui/y0;->C:I

    .line 201
    if-ne v2, p9, :cond_4

    .line 203
    iget v2, p0, Landroidx/media3/ui/y0;->D:I

    .line 205
    if-ne v2, p10, :cond_4

    .line 207
    invoke-direct {p0, p6, v0}, Landroidx/media3/ui/y0;->d(Landroid/graphics/Canvas;Z)V

    .line 210
    return-void

    .line 211
    :cond_4
    iget-object v2, p1, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 213
    invoke-static {v2}, Landroidx/media3/ui/b;->a(Ljava/lang/CharSequence;)Z

    .line 216
    move-result v2

    .line 217
    if-eqz v2, :cond_5

    .line 219
    iget-object v2, p1, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 221
    invoke-static {v2}, Landroidx/media3/ui/b;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 224
    move-result-object v2

    .line 225
    goto :goto_2

    .line 226
    :cond_5
    iget-object v2, p1, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 228
    :goto_2
    iput-object v2, p0, Landroidx/media3/ui/y0;->i:Ljava/lang/CharSequence;

    .line 230
    iget-object v2, p1, Landroidx/media3/common/text/a;->b:Landroid/text/Layout$Alignment;

    .line 232
    iput-object v2, p0, Landroidx/media3/ui/y0;->j:Landroid/text/Layout$Alignment;

    .line 234
    iget-object v2, p1, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 236
    iput-object v2, p0, Landroidx/media3/ui/y0;->k:Landroid/graphics/Bitmap;

    .line 238
    iget v2, p1, Landroidx/media3/common/text/a;->e:F

    .line 240
    iput v2, p0, Landroidx/media3/ui/y0;->l:F

    .line 242
    iget v2, p1, Landroidx/media3/common/text/a;->f:I

    .line 244
    iput v2, p0, Landroidx/media3/ui/y0;->m:I

    .line 246
    iget v2, p1, Landroidx/media3/common/text/a;->g:I

    .line 248
    iput v2, p0, Landroidx/media3/ui/y0;->n:I

    .line 250
    iget v2, p1, Landroidx/media3/common/text/a;->h:F

    .line 252
    iput v2, p0, Landroidx/media3/ui/y0;->o:F

    .line 254
    iget v2, p1, Landroidx/media3/common/text/a;->i:I

    .line 256
    iput v2, p0, Landroidx/media3/ui/y0;->p:I

    .line 258
    iget v2, p1, Landroidx/media3/common/text/a;->j:F

    .line 260
    iput v2, p0, Landroidx/media3/ui/y0;->q:F

    .line 262
    iget p1, p1, Landroidx/media3/common/text/a;->k:F

    .line 264
    iput p1, p0, Landroidx/media3/ui/y0;->r:F

    .line 266
    iget p1, p2, Landroidx/media3/ui/c;->a:I

    .line 268
    iput p1, p0, Landroidx/media3/ui/y0;->s:I

    .line 270
    iget p1, p2, Landroidx/media3/ui/c;->b:I

    .line 272
    iput p1, p0, Landroidx/media3/ui/y0;->t:I

    .line 274
    iput v1, p0, Landroidx/media3/ui/y0;->u:I

    .line 276
    iget p1, p2, Landroidx/media3/ui/c;->d:I

    .line 278
    iput p1, p0, Landroidx/media3/ui/y0;->w:I

    .line 280
    iget p1, p2, Landroidx/media3/ui/c;->e:I

    .line 282
    iput p1, p0, Landroidx/media3/ui/y0;->v:I

    .line 284
    iget-object p1, p0, Landroidx/media3/ui/y0;->f:Landroid/text/TextPaint;

    .line 286
    iget-object p2, p2, Landroidx/media3/ui/c;->f:Landroid/graphics/Typeface;

    .line 288
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 291
    iput p3, p0, Landroidx/media3/ui/y0;->x:F

    .line 293
    iput p4, p0, Landroidx/media3/ui/y0;->y:F

    .line 295
    iput p5, p0, Landroidx/media3/ui/y0;->z:F

    .line 297
    iput p7, p0, Landroidx/media3/ui/y0;->A:I

    .line 299
    iput p8, p0, Landroidx/media3/ui/y0;->B:I

    .line 301
    iput p9, p0, Landroidx/media3/ui/y0;->C:I

    .line 303
    iput p10, p0, Landroidx/media3/ui/y0;->D:I

    .line 305
    if-eqz v0, :cond_6

    .line 307
    iget-object p1, p0, Landroidx/media3/ui/y0;->i:Ljava/lang/CharSequence;

    .line 309
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 312
    invoke-direct {p0}, Landroidx/media3/ui/y0;->g()V

    .line 315
    goto :goto_3

    .line 316
    :cond_6
    iget-object p1, p0, Landroidx/media3/ui/y0;->k:Landroid/graphics/Bitmap;

    .line 318
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    invoke-direct {p0}, Landroidx/media3/ui/y0;->f()V

    .line 324
    :goto_3
    invoke-direct {p0, p6, v0}, Landroidx/media3/ui/y0;->d(Landroid/graphics/Canvas;Z)V

    .line 327
    return-void
.end method

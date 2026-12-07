.class Landroidx/constraintlayout/motion/widget/MotionLayout$f;
.super Ljava/lang/Object;
.source "MotionLayout.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/motion/widget/MotionLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "f"
.end annotation


# static fields
.field private static final v:I = 0x10


# instance fields
.field a:[F

.field b:[I

.field c:[F

.field d:Landroid/graphics/Path;

.field e:Landroid/graphics/Paint;

.field f:Landroid/graphics/Paint;

.field g:Landroid/graphics/Paint;

.field h:Landroid/graphics/Paint;

.field i:Landroid/graphics/Paint;

.field private j:[F

.field final k:I

.field final l:I

.field final m:I

.field final n:I

.field final o:I

.field p:Landroid/graphics/DashPathEffect;

.field q:I

.field r:Landroid/graphics/Rect;

.field s:Z

.field t:I

.field final synthetic u:Landroidx/constraintlayout/motion/widget/MotionLayout;


# direct methods
.method constructor <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->u:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/16 v0, -0x55cd

    .line 8
    iput v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->k:I

    .line 10
    const v1, -0x1f8a66

    .line 13
    iput v1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->l:I

    .line 15
    const v2, -0xcc5600

    .line 18
    iput v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->m:I

    .line 20
    const/high16 v3, 0x77000000

    .line 22
    iput v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->n:I

    .line 24
    const/16 v3, 0xa

    .line 26
    iput v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->o:I

    .line 28
    new-instance v3, Landroid/graphics/Rect;

    .line 30
    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 33
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->r:Landroid/graphics/Rect;

    .line 35
    const/4 v3, 0x0

    .line 36
    iput-boolean v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->s:Z

    .line 38
    const/4 v3, 0x1

    .line 39
    iput v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->t:I

    .line 41
    new-instance v4, Landroid/graphics/Paint;

    .line 43
    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    .line 46
    iput-object v4, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 48
    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 51
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 53
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 56
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 58
    const/high16 v4, 0x40000000    # 2.0f

    .line 60
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 63
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 65
    sget-object v5, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 67
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 70
    new-instance v0, Landroid/graphics/Paint;

    .line 72
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 75
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f:Landroid/graphics/Paint;

    .line 77
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 80
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f:Landroid/graphics/Paint;

    .line 82
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 85
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f:Landroid/graphics/Paint;

    .line 87
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 90
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f:Landroid/graphics/Paint;

    .line 92
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 95
    new-instance v0, Landroid/graphics/Paint;

    .line 97
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 100
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 102
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 105
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 107
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 110
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 112
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 115
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 117
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 120
    new-instance v0, Landroid/graphics/Paint;

    .line 122
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 125
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 127
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 130
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 132
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 135
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 137
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 148
    move-result-object p1

    .line 149
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 151
    const/high16 v1, 0x41400000    # 12.0f

    .line 153
    mul-float/2addr p1, v1

    .line 154
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 157
    const/16 p1, 0x8

    .line 159
    new-array p1, p1, [F

    .line 161
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->j:[F

    .line 163
    new-instance p1, Landroid/graphics/Paint;

    .line 165
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 168
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->i:Landroid/graphics/Paint;

    .line 170
    invoke-virtual {p1, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 173
    new-instance p1, Landroid/graphics/DashPathEffect;

    .line 175
    const/high16 v0, 0x41000000    # 8.0f

    .line 177
    const/4 v1, 0x2

    .line 178
    new-array v1, v1, [F

    .line 180
    fill-array-data v1, :array_0

    .line 183
    const/4 v2, 0x0

    .line 184
    invoke-direct {p1, v1, v2}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 187
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->p:Landroid/graphics/DashPathEffect;

    .line 189
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 191
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 194
    const/16 p1, 0x64

    .line 196
    new-array p1, p1, [F

    .line 198
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->c:[F

    .line 200
    const/16 p1, 0x32

    .line 202
    new-array p1, p1, [I

    .line 204
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->b:[I

    .line 206
    iget-boolean p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->s:Z

    .line 208
    if-eqz p1, :cond_0

    .line 210
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 212
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 215
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->i:Landroid/graphics/Paint;

    .line 217
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 220
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f:Landroid/graphics/Paint;

    .line 222
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 225
    const/4 p1, 0x4

    .line 226
    iput p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->t:I

    .line 228
    :cond_0
    return-void

    .line 180
    :array_0
    .array-data 4
        0x40800000    # 4.0f
        0x41000000    # 8.0f
    .end array-data
.end method

.method private c(Landroid/graphics/Canvas;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->a:[F

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 5
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawLines([FLandroid/graphics/Paint;)V

    .line 8
    return-void
.end method

.method private d(Landroid/graphics/Canvas;)V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    iget v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->q:I

    .line 6
    if-ge v0, v3, :cond_2

    .line 8
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->b:[I

    .line 10
    aget v3, v3, v0

    .line 12
    const/4 v4, 0x1

    .line 13
    if-ne v3, v4, :cond_0

    .line 15
    move v1, v4

    .line 16
    :cond_0
    if-nez v3, :cond_1

    .line 18
    move v2, v4

    .line 19
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_2
    if-eqz v1, :cond_3

    .line 24
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g(Landroid/graphics/Canvas;)V

    .line 27
    :cond_3
    if-eqz v2, :cond_4

    .line 29
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e(Landroid/graphics/Canvas;)V

    .line 32
    :cond_4
    return-void
.end method

.method private e(Landroid/graphics/Canvas;)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->a:[F

    .line 5
    const/4 v2, 0x0

    .line 6
    aget v2, v1, v2

    .line 8
    const/4 v3, 0x1

    .line 9
    aget v4, v1, v3

    .line 11
    array-length v5, v1

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 14
    aget v5, v1, v5

    .line 16
    array-length v6, v1

    .line 17
    sub-int/2addr v6, v3

    .line 18
    aget v1, v1, v6

    .line 20
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 23
    move-result v7

    .line 24
    invoke-static {v4, v1}, Ljava/lang/Math;->max(FF)F

    .line 27
    move-result v8

    .line 28
    invoke-static {v2, v5}, Ljava/lang/Math;->max(FF)F

    .line 31
    move-result v9

    .line 32
    invoke-static {v4, v1}, Ljava/lang/Math;->max(FF)F

    .line 35
    move-result v10

    .line 36
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 38
    move-object/from16 v6, p1

    .line 40
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 43
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 46
    move-result v13

    .line 47
    invoke-static {v4, v1}, Ljava/lang/Math;->min(FF)F

    .line 50
    move-result v14

    .line 51
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 54
    move-result v15

    .line 55
    invoke-static {v4, v1}, Ljava/lang/Math;->max(FF)F

    .line 58
    move-result v16

    .line 59
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 61
    move-object/from16 v12, p1

    .line 63
    move-object/from16 v17, v1

    .line 65
    invoke-virtual/range {v12 .. v17}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 68
    return-void
.end method

.method private f(Landroid/graphics/Canvas;FF)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->a:[F

    .line 7
    const/4 v3, 0x0

    .line 8
    aget v3, v2, v3

    .line 10
    const/4 v4, 0x1

    .line 11
    aget v7, v2, v4

    .line 13
    array-length v5, v2

    .line 14
    add-int/lit8 v5, v5, -0x2

    .line 16
    aget v5, v2, v5

    .line 18
    array-length v6, v2

    .line 19
    sub-int/2addr v6, v4

    .line 20
    aget v8, v2, v6

    .line 22
    invoke-static {v3, v5}, Ljava/lang/Math;->min(FF)F

    .line 25
    move-result v2

    .line 26
    invoke-static {v7, v8}, Ljava/lang/Math;->max(FF)F

    .line 29
    move-result v9

    .line 30
    invoke-static {v3, v5}, Ljava/lang/Math;->min(FF)F

    .line 33
    move-result v4

    .line 34
    sub-float v4, p2, v4

    .line 36
    invoke-static {v7, v8}, Ljava/lang/Math;->max(FF)F

    .line 39
    move-result v6

    .line 40
    sub-float v10, v6, p3

    .line 42
    new-instance v6, Ljava/lang/StringBuilder;

    .line 44
    const-string v11, ""

    .line 46
    invoke-direct {v6, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    const/high16 v12, 0x42c80000    # 100.0f

    .line 51
    mul-float v13, v4, v12

    .line 53
    sub-float v14, v5, v3

    .line 55
    invoke-static {v14}, Ljava/lang/Math;->abs(F)F

    .line 58
    move-result v14

    .line 59
    div-float/2addr v13, v14

    .line 60
    float-to-double v13, v13

    .line 61
    const-wide/high16 v15, 0x3fe0000000000000L    # 0.5

    .line 63
    add-double/2addr v13, v15

    .line 64
    double-to-int v13, v13

    .line 65
    int-to-float v13, v13

    .line 66
    div-float/2addr v13, v12

    .line 67
    invoke-virtual {v6, v13}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object v6

    .line 74
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 76
    invoke-virtual {v0, v6, v13}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->m(Ljava/lang/String;Landroid/graphics/Paint;)V

    .line 79
    const/high16 v13, 0x40000000    # 2.0f

    .line 81
    div-float/2addr v4, v13

    .line 82
    iget-object v14, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->r:Landroid/graphics/Rect;

    .line 84
    invoke-virtual {v14}, Landroid/graphics/Rect;->width()I

    .line 87
    move-result v14

    .line 88
    div-int/lit8 v14, v14, 0x2

    .line 90
    int-to-float v14, v14

    .line 91
    sub-float/2addr v4, v14

    .line 92
    add-float/2addr v4, v2

    .line 93
    const/high16 v2, 0x41a00000    # 20.0f

    .line 95
    sub-float v2, p3, v2

    .line 97
    iget-object v14, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 99
    invoke-virtual {v1, v6, v4, v2, v14}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 102
    invoke-static {v3, v5}, Ljava/lang/Math;->min(FF)F

    .line 105
    move-result v4

    .line 106
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 108
    move/from16 v5, p3

    .line 110
    move/from16 v2, p2

    .line 112
    move/from16 v3, p3

    .line 114
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 117
    new-instance v2, Ljava/lang/StringBuilder;

    .line 119
    invoke-direct {v2, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 122
    mul-float v3, v10, v12

    .line 124
    sub-float v4, v8, v7

    .line 126
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 129
    move-result v4

    .line 130
    div-float/2addr v3, v4

    .line 131
    float-to-double v3, v3

    .line 132
    add-double/2addr v3, v15

    .line 133
    double-to-int v3, v3

    .line 134
    int-to-float v3, v3

    .line 135
    div-float/2addr v3, v12

    .line 136
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 139
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    move-result-object v2

    .line 143
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 145
    invoke-virtual {v0, v2, v3}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->m(Ljava/lang/String;Landroid/graphics/Paint;)V

    .line 148
    div-float/2addr v10, v13

    .line 149
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->r:Landroid/graphics/Rect;

    .line 151
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    .line 154
    move-result v3

    .line 155
    div-int/lit8 v3, v3, 0x2

    .line 157
    int-to-float v3, v3

    .line 158
    sub-float/2addr v10, v3

    .line 159
    const/high16 v3, 0x40a00000    # 5.0f

    .line 161
    add-float v3, p2, v3

    .line 163
    sub-float/2addr v9, v10

    .line 164
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 166
    invoke-virtual {v1, v2, v3, v9, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 169
    invoke-static {v7, v8}, Ljava/lang/Math;->max(FF)F

    .line 172
    move-result v5

    .line 173
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 175
    move/from16 v4, p2

    .line 177
    move/from16 v2, p2

    .line 179
    move/from16 v3, p3

    .line 181
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 184
    return-void
.end method

.method private g(Landroid/graphics/Canvas;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->a:[F

    .line 3
    const/4 v1, 0x0

    .line 4
    aget v3, v0, v1

    .line 6
    const/4 v1, 0x1

    .line 7
    aget v4, v0, v1

    .line 9
    array-length v2, v0

    .line 10
    add-int/lit8 v2, v2, -0x2

    .line 12
    aget v5, v0, v2

    .line 14
    array-length v2, v0

    .line 15
    sub-int/2addr v2, v1

    .line 16
    aget v6, v0, v2

    .line 18
    iget-object v7, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 20
    move-object v2, p1

    .line 21
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 24
    return-void
.end method

.method private h(Landroid/graphics/Canvas;FF)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v2, p2

    .line 5
    move/from16 v3, p3

    .line 7
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->a:[F

    .line 9
    const/4 v4, 0x0

    .line 10
    aget v4, v1, v4

    .line 12
    const/4 v5, 0x1

    .line 13
    aget v6, v1, v5

    .line 15
    array-length v7, v1

    .line 16
    add-int/lit8 v7, v7, -0x2

    .line 18
    aget v7, v1, v7

    .line 20
    array-length v8, v1

    .line 21
    sub-int/2addr v8, v5

    .line 22
    aget v1, v1, v8

    .line 24
    sub-float v5, v4, v7

    .line 26
    float-to-double v8, v5

    .line 27
    sub-float v5, v6, v1

    .line 29
    float-to-double v10, v5

    .line 30
    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->hypot(DD)D

    .line 33
    move-result-wide v8

    .line 34
    double-to-float v5, v8

    .line 35
    sub-float v8, v2, v4

    .line 37
    sub-float/2addr v7, v4

    .line 38
    mul-float/2addr v8, v7

    .line 39
    sub-float v9, v3, v6

    .line 41
    sub-float/2addr v1, v6

    .line 42
    mul-float/2addr v9, v1

    .line 43
    add-float/2addr v9, v8

    .line 44
    mul-float v8, v5, v5

    .line 46
    div-float/2addr v9, v8

    .line 47
    mul-float/2addr v7, v9

    .line 48
    add-float/2addr v4, v7

    .line 49
    mul-float/2addr v9, v1

    .line 50
    add-float/2addr v9, v6

    .line 51
    new-instance v12, Landroid/graphics/Path;

    .line 53
    invoke-direct {v12}, Landroid/graphics/Path;-><init>()V

    .line 56
    invoke-virtual {v12, v2, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 59
    invoke-virtual {v12, v4, v9}, Landroid/graphics/Path;->lineTo(FF)V

    .line 62
    sub-float v1, v4, v2

    .line 64
    float-to-double v6, v1

    .line 65
    sub-float v1, v9, v3

    .line 67
    float-to-double v10, v1

    .line 68
    invoke-static {v6, v7, v10, v11}, Ljava/lang/Math;->hypot(DD)D

    .line 71
    move-result-wide v6

    .line 72
    double-to-float v1, v6

    .line 73
    new-instance v6, Ljava/lang/StringBuilder;

    .line 75
    const-string v7, ""

    .line 77
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    const/high16 v7, 0x42c80000    # 100.0f

    .line 82
    mul-float v8, v1, v7

    .line 84
    div-float/2addr v8, v5

    .line 85
    float-to-int v5, v8

    .line 86
    int-to-float v5, v5

    .line 87
    div-float/2addr v5, v7

    .line 88
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 91
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    move-result-object v11

    .line 95
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 97
    invoke-virtual {v0, v11, v5}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->m(Ljava/lang/String;Landroid/graphics/Paint;)V

    .line 100
    const/high16 v5, 0x40000000    # 2.0f

    .line 102
    div-float/2addr v1, v5

    .line 103
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->r:Landroid/graphics/Rect;

    .line 105
    invoke-virtual {v5}, Landroid/graphics/Rect;->width()I

    .line 108
    move-result v5

    .line 109
    div-int/lit8 v5, v5, 0x2

    .line 111
    int-to-float v5, v5

    .line 112
    sub-float v13, v1, v5

    .line 114
    const/high16 v14, -0x3e600000    # -20.0f

    .line 116
    iget-object v15, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 118
    move-object/from16 v10, p1

    .line 120
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawTextOnPath(Ljava/lang/String;Landroid/graphics/Path;FFLandroid/graphics/Paint;)V

    .line 123
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 125
    move-object/from16 v1, p1

    .line 127
    move v5, v9

    .line 128
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 131
    return-void
.end method

.method private i(Landroid/graphics/Canvas;FFII)V
    .locals 13

    .prologue
    .line 1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 3
    const-string v6, ""

    .line 5
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    div-int/lit8 v2, p4, 0x2

    .line 10
    int-to-float v2, v2

    .line 11
    sub-float v2, p2, v2

    .line 13
    const/high16 v7, 0x42c80000    # 100.0f

    .line 15
    mul-float/2addr v2, v7

    .line 16
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->u:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 18
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 21
    move-result v3

    .line 22
    sub-int v3, v3, p4

    .line 24
    int-to-float v3, v3

    .line 25
    div-float/2addr v2, v3

    .line 26
    float-to-double v2, v2

    .line 27
    const-wide/high16 v8, 0x3fe0000000000000L    # 0.5

    .line 29
    add-double/2addr v2, v8

    .line 30
    double-to-int v2, v2

    .line 31
    int-to-float v2, v2

    .line 32
    div-float/2addr v2, v7

    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    move-result-object v1

    .line 40
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 42
    invoke-virtual {p0, v1, v2}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->m(Ljava/lang/String;Landroid/graphics/Paint;)V

    .line 45
    const/high16 v10, 0x40000000    # 2.0f

    .line 47
    div-float v2, p2, v10

    .line 49
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->r:Landroid/graphics/Rect;

    .line 51
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    .line 54
    move-result v3

    .line 55
    div-int/lit8 v3, v3, 0x2

    .line 57
    int-to-float v3, v3

    .line 58
    sub-float/2addr v2, v3

    .line 59
    const/4 v11, 0x0

    .line 60
    add-float/2addr v2, v11

    .line 61
    const/high16 v3, 0x41a00000    # 20.0f

    .line 63
    sub-float v3, p3, v3

    .line 65
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 67
    invoke-virtual {p1, v1, v2, v3, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 70
    const/high16 v12, 0x3f800000    # 1.0f

    .line 72
    invoke-static {v11, v12}, Ljava/lang/Math;->min(FF)F

    .line 75
    move-result v3

    .line 76
    iget-object v5, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 78
    move/from16 v4, p3

    .line 80
    move-object v0, p1

    .line 81
    move v1, p2

    .line 82
    move/from16 v2, p3

    .line 84
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 87
    new-instance v1, Ljava/lang/StringBuilder;

    .line 89
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    div-int/lit8 v2, p5, 0x2

    .line 94
    int-to-float v2, v2

    .line 95
    sub-float v2, p3, v2

    .line 97
    mul-float/2addr v2, v7

    .line 98
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->u:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 100
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 103
    move-result v3

    .line 104
    sub-int v3, v3, p5

    .line 106
    int-to-float v3, v3

    .line 107
    div-float/2addr v2, v3

    .line 108
    float-to-double v2, v2

    .line 109
    add-double/2addr v2, v8

    .line 110
    double-to-int v2, v2

    .line 111
    int-to-float v2, v2

    .line 112
    div-float/2addr v2, v7

    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 116
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    move-result-object v1

    .line 120
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 122
    invoke-virtual {p0, v1, v2}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->m(Ljava/lang/String;Landroid/graphics/Paint;)V

    .line 125
    div-float v2, p3, v10

    .line 127
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->r:Landroid/graphics/Rect;

    .line 129
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    .line 132
    move-result v3

    .line 133
    div-int/lit8 v3, v3, 0x2

    .line 135
    int-to-float v3, v3

    .line 136
    sub-float/2addr v2, v3

    .line 137
    const/high16 v3, 0x40a00000    # 5.0f

    .line 139
    add-float/2addr v3, p2

    .line 140
    sub-float v2, v11, v2

    .line 142
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 144
    invoke-virtual {p1, v1, v3, v2, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 147
    invoke-static {v11, v12}, Ljava/lang/Math;->max(FF)F

    .line 150
    move-result v4

    .line 151
    iget-object v5, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 153
    move v3, p2

    .line 154
    move v1, p2

    .line 155
    move/from16 v2, p3

    .line 157
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 160
    return-void
.end method

.method private j(Landroid/graphics/Canvas;Landroidx/constraintlayout/motion/widget/o;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 6
    const/4 v0, 0x0

    .line 7
    move v1, v0

    .line 8
    :goto_0
    const/16 v2, 0x32

    .line 10
    if-gt v1, v2, :cond_0

    .line 12
    int-to-float v3, v1

    .line 13
    int-to-float v2, v2

    .line 14
    div-float/2addr v3, v2

    .line 15
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->j:[F

    .line 17
    invoke-virtual {p2, v3, v2, v0}, Landroidx/constraintlayout/motion/widget/o;->g(F[FI)V

    .line 20
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 22
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->j:[F

    .line 24
    aget v4, v3, v0

    .line 26
    const/4 v5, 0x1

    .line 27
    aget v3, v3, v5

    .line 29
    invoke-virtual {v2, v4, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 32
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 34
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->j:[F

    .line 36
    const/4 v4, 0x2

    .line 37
    aget v4, v3, v4

    .line 39
    const/4 v5, 0x3

    .line 40
    aget v3, v3, v5

    .line 42
    invoke-virtual {v2, v4, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 45
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 47
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->j:[F

    .line 49
    const/4 v4, 0x4

    .line 50
    aget v4, v3, v4

    .line 52
    const/4 v5, 0x5

    .line 53
    aget v3, v3, v5

    .line 55
    invoke-virtual {v2, v4, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 58
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 60
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->j:[F

    .line 62
    const/4 v4, 0x6

    .line 63
    aget v4, v3, v4

    .line 65
    const/4 v5, 0x7

    .line 66
    aget v3, v3, v5

    .line 68
    invoke-virtual {v2, v4, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 71
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 73
    invoke-virtual {v2}, Landroid/graphics/Path;->close()V

    .line 76
    add-int/lit8 v1, v1, 0x1

    .line 78
    goto :goto_0

    .line 79
    :cond_0
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 81
    const/high16 v0, 0x44000000    # 512.0f

    .line 83
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 86
    const/high16 p2, 0x40000000    # 2.0f

    .line 88
    invoke-virtual {p1, p2, p2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 91
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 93
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 95
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 98
    const/high16 p2, -0x40000000    # -2.0f

    .line 100
    invoke-virtual {p1, p2, p2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 103
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 105
    const/high16 v0, -0x10000

    .line 107
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 110
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 112
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 114
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 117
    return-void
.end method

.method private k(Landroid/graphics/Canvas;IILandroidx/constraintlayout/motion/widget/o;)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v6, p2

    .line 7
    move-object/from16 v7, p4

    .line 9
    iget-object v2, v7, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 11
    const/4 v8, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 14
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 17
    move-result v2

    .line 18
    iget-object v3, v7, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 20
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 23
    move-result v3

    .line 24
    move v4, v2

    .line 25
    move v5, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v4, v8

    .line 28
    move v5, v4

    .line 29
    :goto_0
    const/4 v9, 0x1

    .line 30
    move v10, v9

    .line 31
    :goto_1
    add-int/lit8 v2, p3, -0x1

    .line 33
    const/4 v11, 0x2

    .line 34
    if-ge v10, v2, :cond_9

    .line 36
    const/4 v2, 0x4

    .line 37
    if-ne v6, v2, :cond_1

    .line 39
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->b:[I

    .line 41
    add-int/lit8 v12, v10, -0x1

    .line 43
    aget v3, v3, v12

    .line 45
    if-nez v3, :cond_1

    .line 47
    goto/16 :goto_3

    .line 49
    :cond_1
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->c:[F

    .line 51
    mul-int/lit8 v12, v10, 0x2

    .line 53
    aget v13, v3, v12

    .line 55
    add-int/2addr v12, v9

    .line 56
    aget v12, v3, v12

    .line 58
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 60
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 63
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 65
    const/high16 v14, 0x41200000    # 10.0f

    .line 67
    add-float v15, v12, v14

    .line 69
    invoke-virtual {v3, v13, v15}, Landroid/graphics/Path;->moveTo(FF)V

    .line 72
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 74
    add-float v15, v13, v14

    .line 76
    invoke-virtual {v3, v15, v12}, Landroid/graphics/Path;->lineTo(FF)V

    .line 79
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 81
    sub-float v15, v12, v14

    .line 83
    invoke-virtual {v3, v13, v15}, Landroid/graphics/Path;->lineTo(FF)V

    .line 86
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 88
    sub-float v14, v13, v14

    .line 90
    invoke-virtual {v3, v14, v12}, Landroid/graphics/Path;->lineTo(FF)V

    .line 93
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 95
    invoke-virtual {v3}, Landroid/graphics/Path;->close()V

    .line 98
    add-int/lit8 v3, v10, -0x1

    .line 100
    invoke-virtual {v7, v3}, Landroidx/constraintlayout/motion/widget/o;->w(I)Landroidx/constraintlayout/motion/widget/r;

    .line 103
    const/4 v14, 0x0

    .line 104
    if-ne v6, v2, :cond_5

    .line 106
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->b:[I

    .line 108
    aget v2, v2, v3

    .line 110
    if-ne v2, v9, :cond_2

    .line 112
    sub-float v2, v13, v14

    .line 114
    sub-float v3, v12, v14

    .line 116
    invoke-direct {v0, v1, v2, v3}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h(Landroid/graphics/Canvas;FF)V

    .line 119
    goto :goto_2

    .line 120
    :cond_2
    if-nez v2, :cond_3

    .line 122
    sub-float v2, v13, v14

    .line 124
    sub-float v3, v12, v14

    .line 126
    invoke-direct {v0, v1, v2, v3}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f(Landroid/graphics/Canvas;FF)V

    .line 129
    goto :goto_2

    .line 130
    :cond_3
    if-ne v2, v11, :cond_4

    .line 132
    sub-float v2, v13, v14

    .line 134
    sub-float v3, v12, v14

    .line 136
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->i(Landroid/graphics/Canvas;FFII)V

    .line 139
    :cond_4
    :goto_2
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 141
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->i:Landroid/graphics/Paint;

    .line 143
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 146
    :cond_5
    if-ne v6, v11, :cond_6

    .line 148
    sub-float v2, v13, v14

    .line 150
    sub-float v3, v12, v14

    .line 152
    invoke-direct {v0, v1, v2, v3}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h(Landroid/graphics/Canvas;FF)V

    .line 155
    :cond_6
    const/4 v2, 0x3

    .line 156
    if-ne v6, v2, :cond_7

    .line 158
    sub-float v2, v13, v14

    .line 160
    sub-float v3, v12, v14

    .line 162
    invoke-direct {v0, v1, v2, v3}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f(Landroid/graphics/Canvas;FF)V

    .line 165
    :cond_7
    const/4 v2, 0x6

    .line 166
    if-ne v6, v2, :cond_8

    .line 168
    sub-float v2, v13, v14

    .line 170
    sub-float v3, v12, v14

    .line 172
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->i(Landroid/graphics/Canvas;FFII)V

    .line 175
    :cond_8
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 177
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->i:Landroid/graphics/Paint;

    .line 179
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 182
    :goto_3
    add-int/lit8 v10, v10, 0x1

    .line 184
    goto/16 :goto_1

    .line 186
    :cond_9
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->a:[F

    .line 188
    array-length v3, v2

    .line 189
    if-le v3, v9, :cond_a

    .line 191
    aget v3, v2, v8

    .line 193
    aget v2, v2, v9

    .line 195
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f:Landroid/graphics/Paint;

    .line 197
    const/high16 v5, 0x41000000    # 8.0f

    .line 199
    invoke-virtual {v1, v3, v2, v5, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 202
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->a:[F

    .line 204
    array-length v3, v2

    .line 205
    sub-int/2addr v3, v11

    .line 206
    aget v3, v2, v3

    .line 208
    array-length v4, v2

    .line 209
    sub-int/2addr v4, v9

    .line 210
    aget v2, v2, v4

    .line 212
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f:Landroid/graphics/Paint;

    .line 214
    invoke-virtual {v1, v3, v2, v5, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 217
    :cond_a
    return-void
.end method

.method private l(Landroid/graphics/Canvas;FFFF)V
    .locals 12

    .prologue
    .line 1
    iget-object v5, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 3
    move-object v0, p1

    .line 4
    move v1, p2

    .line 5
    move v2, p3

    .line 6
    move/from16 v3, p4

    .line 8
    move/from16 v4, p5

    .line 10
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 13
    iget-object v11, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 15
    move-object v6, p1

    .line 16
    move v7, p2

    .line 17
    move v8, p3

    .line 18
    move/from16 v9, p4

    .line 20
    move/from16 v10, p5

    .line 22
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 25
    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Canvas;Ljava/util/HashMap;II)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Ljava/util/HashMap<",
            "Landroid/view/View;",
            "Landroidx/constraintlayout/motion/widget/o;",
            ">;II)V"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_8

    .line 3
    invoke-virtual {p2}, Ljava/util/HashMap;->size()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto/16 :goto_1

    .line 11
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 14
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->u:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 16
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 22
    and-int/lit8 v0, p4, 0x1

    .line 24
    const/4 v1, 0x2

    .line 25
    if-ne v0, v1, :cond_1

    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 29
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->u:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 34
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    move-result-object v1

    .line 42
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->u:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 44
    invoke-static {v2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->c0(Landroidx/constraintlayout/motion/widget/MotionLayout;)I

    .line 47
    move-result v2

    .line 48
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    const-string v1, ":"

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->u:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 62
    invoke-virtual {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 65
    move-result v1

    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 69
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    move-result-object v0

    .line 73
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->u:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 75
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 78
    move-result v1

    .line 79
    add-int/lit8 v1, v1, -0x1e

    .line 81
    int-to-float v1, v1

    .line 82
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->h:Landroid/graphics/Paint;

    .line 84
    const/high16 v3, 0x41200000    # 10.0f

    .line 86
    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 89
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->u:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 91
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 94
    move-result v1

    .line 95
    add-int/lit8 v1, v1, -0x1d

    .line 97
    int-to-float v1, v1

    .line 98
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 100
    const/high16 v3, 0x41300000    # 11.0f

    .line 102
    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 105
    :cond_1
    invoke-virtual {p2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 108
    move-result-object p2

    .line 109
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 112
    move-result-object p2

    .line 113
    :cond_2
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_7

    .line 119
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Landroidx/constraintlayout/motion/widget/o;

    .line 125
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/o;->q()I

    .line 128
    move-result v1

    .line 129
    const/4 v2, 0x1

    .line 130
    if-lez p4, :cond_3

    .line 132
    if-nez v1, :cond_3

    .line 134
    move v1, v2

    .line 135
    :cond_3
    if-nez v1, :cond_4

    .line 137
    goto :goto_0

    .line 138
    :cond_4
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->c:[F

    .line 140
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->b:[I

    .line 142
    invoke-virtual {v0, v3, v4}, Landroidx/constraintlayout/motion/widget/o;->e([F[I)I

    .line 145
    move-result v3

    .line 146
    iput v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->q:I

    .line 148
    if-lt v1, v2, :cond_2

    .line 150
    div-int/lit8 v2, p3, 0x10

    .line 152
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->a:[F

    .line 154
    if-eqz v3, :cond_5

    .line 156
    array-length v3, v3

    .line 157
    mul-int/lit8 v4, v2, 0x2

    .line 159
    if-eq v3, v4, :cond_6

    .line 161
    :cond_5
    mul-int/lit8 v3, v2, 0x2

    .line 163
    new-array v3, v3, [F

    .line 165
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->a:[F

    .line 167
    new-instance v3, Landroid/graphics/Path;

    .line 169
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 172
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d:Landroid/graphics/Path;

    .line 174
    :cond_6
    iget v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->t:I

    .line 176
    int-to-float v3, v3

    .line 177
    invoke-virtual {p1, v3, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 180
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 182
    const/high16 v4, 0x77000000

    .line 184
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 187
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->i:Landroid/graphics/Paint;

    .line 189
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 192
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f:Landroid/graphics/Paint;

    .line 194
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 197
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 199
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 202
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->a:[F

    .line 204
    invoke-virtual {v0, v3, v2}, Landroidx/constraintlayout/motion/widget/o;->f([FI)V

    .line 207
    iget v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->q:I

    .line 209
    invoke-virtual {p0, p1, v1, v2, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->b(Landroid/graphics/Canvas;IILandroidx/constraintlayout/motion/widget/o;)V

    .line 212
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e:Landroid/graphics/Paint;

    .line 214
    const/16 v3, -0x55cd

    .line 216
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 219
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->f:Landroid/graphics/Paint;

    .line 221
    const v3, -0x1f8a66

    .line 224
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 227
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->i:Landroid/graphics/Paint;

    .line 229
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 232
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g:Landroid/graphics/Paint;

    .line 234
    const v3, -0xcc5600

    .line 237
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 240
    iget v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->t:I

    .line 242
    neg-int v2, v2

    .line 243
    int-to-float v2, v2

    .line 244
    invoke-virtual {p1, v2, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 247
    iget v2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->q:I

    .line 249
    invoke-virtual {p0, p1, v1, v2, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->b(Landroid/graphics/Canvas;IILandroidx/constraintlayout/motion/widget/o;)V

    .line 252
    const/4 v2, 0x5

    .line 253
    if-ne v1, v2, :cond_2

    .line 255
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->j(Landroid/graphics/Canvas;Landroidx/constraintlayout/motion/widget/o;)V

    .line 258
    goto/16 :goto_0

    .line 260
    :cond_7
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 263
    :cond_8
    :goto_1
    return-void
.end method

.method public b(Landroid/graphics/Canvas;IILandroidx/constraintlayout/motion/widget/o;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p2, v0, :cond_0

    .line 4
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->d(Landroid/graphics/Canvas;)V

    .line 7
    :cond_0
    const/4 v0, 0x2

    .line 8
    if-ne p2, v0, :cond_1

    .line 10
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->g(Landroid/graphics/Canvas;)V

    .line 13
    :cond_1
    const/4 v0, 0x3

    .line 14
    if-ne p2, v0, :cond_2

    .line 16
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->e(Landroid/graphics/Canvas;)V

    .line 19
    :cond_2
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->c(Landroid/graphics/Canvas;)V

    .line 22
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->k(Landroid/graphics/Canvas;IILandroidx/constraintlayout/motion/widget/o;)V

    .line 25
    return-void
.end method

.method m(Ljava/lang/String;Landroid/graphics/Paint;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$f;->r:Landroid/graphics/Rect;

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {p2, p1, v2, v0, v1}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 11
    return-void
.end method

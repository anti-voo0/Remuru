.class public Lcom/google/android/material/shadow/a;
.super Landroidx/appcompat/graphics/drawable/c;
.source "ShadowDrawableWrapper.java"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field static final r:D

.field static final s:F = 1.5f

.field static final t:F = 0.25f

.field static final u:F = 0.5f

.field static final v:F = 1.0f


# instance fields
.field final b:Landroid/graphics/Paint;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field final c:Landroid/graphics/Paint;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field final d:Landroid/graphics/RectF;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field e:F

.field f:Landroid/graphics/Path;

.field g:F

.field h:F

.field i:F

.field j:F

.field private k:Z

.field private final l:I

.field private final m:I

.field private final n:I

.field private o:Z

.field private p:F

.field private q:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x4046800000000000L    # 45.0

    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 13
    move-result-wide v0

    .line 14
    sput-wide v0, Lcom/google/android/material/shadow/a;->r:D

    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;FFF)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/appcompat/graphics/drawable/c;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 4
    const/4 p2, 0x1

    .line 5
    iput-boolean p2, p0, Lcom/google/android/material/shadow/a;->k:Z

    .line 7
    iput-boolean p2, p0, Lcom/google/android/material/shadow/a;->o:Z

    .line 9
    const/4 p2, 0x0

    .line 10
    iput-boolean p2, p0, Lcom/google/android/material/shadow/a;->q:Z

    .line 12
    sget v0, Lk5/a$e;->F:I

    .line 14
    invoke-static {p1, v0}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 17
    move-result v0

    .line 18
    iput v0, p0, Lcom/google/android/material/shadow/a;->l:I

    .line 20
    sget v0, Lk5/a$e;->E:I

    .line 22
    invoke-static {p1, v0}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 25
    move-result v0

    .line 26
    iput v0, p0, Lcom/google/android/material/shadow/a;->m:I

    .line 28
    sget v0, Lk5/a$e;->D:I

    .line 30
    invoke-static {p1, v0}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 33
    move-result p1

    .line 34
    iput p1, p0, Lcom/google/android/material/shadow/a;->n:I

    .line 36
    new-instance p1, Landroid/graphics/Paint;

    .line 38
    const/4 v0, 0x5

    .line 39
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 42
    iput-object p1, p0, Lcom/google/android/material/shadow/a;->b:Landroid/graphics/Paint;

    .line 44
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 46
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 49
    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    .line 52
    move-result p3

    .line 53
    int-to-float p3, p3

    .line 54
    iput p3, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 56
    new-instance p3, Landroid/graphics/RectF;

    .line 58
    invoke-direct {p3}, Landroid/graphics/RectF;-><init>()V

    .line 61
    iput-object p3, p0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 63
    new-instance p3, Landroid/graphics/Paint;

    .line 65
    invoke-direct {p3, p1}, Landroid/graphics/Paint;-><init>(Landroid/graphics/Paint;)V

    .line 68
    iput-object p3, p0, Lcom/google/android/material/shadow/a;->c:Landroid/graphics/Paint;

    .line 70
    invoke-virtual {p3, p2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 73
    invoke-virtual {p0, p4, p5}, Lcom/google/android/material/shadow/a;->r(FF)V

    .line 76
    return-void
.end method

.method private c(Landroid/graphics/Rect;)V
    .locals 6
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 3
    const/high16 v1, 0x3fc00000    # 1.5f

    .line 5
    mul-float/2addr v1, v0

    .line 6
    iget-object v2, p0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 8
    iget v3, p1, Landroid/graphics/Rect;->left:I

    .line 10
    int-to-float v3, v3

    .line 11
    add-float/2addr v3, v0

    .line 12
    iget v4, p1, Landroid/graphics/Rect;->top:I

    .line 14
    int-to-float v4, v4

    .line 15
    add-float/2addr v4, v1

    .line 16
    iget v5, p1, Landroid/graphics/Rect;->right:I

    .line 18
    int-to-float v5, v5

    .line 19
    sub-float/2addr v5, v0

    .line 20
    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    .line 22
    int-to-float p1, p1

    .line 23
    sub-float/2addr p1, v1

    .line 24
    invoke-virtual {v2, v3, v4, v5, p1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 27
    invoke-virtual {p0}, Landroidx/appcompat/graphics/drawable/c;->a()Landroid/graphics/drawable/Drawable;

    .line 30
    move-result-object p1

    .line 31
    iget-object v0, p0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 33
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 35
    float-to-int v1, v1

    .line 36
    iget v2, v0, Landroid/graphics/RectF;->top:F

    .line 38
    float-to-int v2, v2

    .line 39
    iget v3, v0, Landroid/graphics/RectF;->right:F

    .line 41
    float-to-int v3, v3

    .line 42
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 44
    float-to-int v0, v0

    .line 45
    invoke-virtual {p1, v1, v2, v3, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 48
    invoke-direct {p0}, Lcom/google/android/material/shadow/a;->d()V

    .line 51
    return-void
.end method

.method private d()V
    .locals 15

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    new-instance v2, Landroid/graphics/RectF;

    .line 5
    iget v3, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 7
    neg-float v4, v3

    .line 8
    neg-float v5, v3

    .line 9
    invoke-direct {v2, v4, v5, v3, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 12
    new-instance v3, Landroid/graphics/RectF;

    .line 14
    invoke-direct {v3, v2}, Landroid/graphics/RectF;-><init>(Landroid/graphics/RectF;)V

    .line 17
    iget v4, p0, Lcom/google/android/material/shadow/a;->i:F

    .line 19
    neg-float v5, v4

    .line 20
    neg-float v4, v4

    .line 21
    invoke-virtual {v3, v5, v4}, Landroid/graphics/RectF;->inset(FF)V

    .line 24
    iget-object v4, p0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 26
    if-nez v4, :cond_0

    .line 28
    new-instance v4, Landroid/graphics/Path;

    .line 30
    invoke-direct {v4}, Landroid/graphics/Path;-><init>()V

    .line 33
    iput-object v4, p0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v4}, Landroid/graphics/Path;->reset()V

    .line 39
    :goto_0
    iget-object v4, p0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 41
    sget-object v5, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    .line 43
    invoke-virtual {v4, v5}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    .line 46
    iget-object v4, p0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 48
    iget v5, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 50
    neg-float v5, v5

    .line 51
    const/4 v6, 0x0

    .line 52
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 55
    iget-object v4, p0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 57
    iget v5, p0, Lcom/google/android/material/shadow/a;->i:F

    .line 59
    neg-float v5, v5

    .line 60
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 63
    iget-object v4, p0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 65
    const/high16 v5, 0x43340000    # 180.0f

    .line 67
    const/high16 v7, 0x42b40000    # 90.0f

    .line 69
    invoke-virtual {v4, v3, v5, v7, v1}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FFZ)V

    .line 72
    iget-object v4, p0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 74
    const/high16 v5, 0x43870000    # 270.0f

    .line 76
    const/high16 v7, -0x3d4c0000    # -90.0f

    .line 78
    invoke-virtual {v4, v2, v5, v7, v1}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FFZ)V

    .line 81
    iget-object v4, p0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 83
    invoke-virtual {v4}, Landroid/graphics/Path;->close()V

    .line 86
    iget v4, v3, Landroid/graphics/RectF;->top:F

    .line 88
    neg-float v10, v4

    .line 89
    cmpl-float v4, v10, v6

    .line 91
    const/high16 v5, 0x3f800000    # 1.0f

    .line 93
    if-lez v4, :cond_1

    .line 95
    iget v4, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 97
    div-float/2addr v4, v10

    .line 98
    const/high16 v7, 0x40000000    # 2.0f

    .line 100
    invoke-static {v5, v4, v7, v4}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 103
    move-result v7

    .line 104
    iget-object v14, p0, Lcom/google/android/material/shadow/a;->b:Landroid/graphics/Paint;

    .line 106
    move v8, v7

    .line 107
    new-instance v7, Landroid/graphics/RadialGradient;

    .line 109
    iget v9, p0, Lcom/google/android/material/shadow/a;->l:I

    .line 111
    iget v11, p0, Lcom/google/android/material/shadow/a;->m:I

    .line 113
    iget v12, p0, Lcom/google/android/material/shadow/a;->n:I

    .line 115
    filled-new-array {v1, v9, v11, v12}, [I

    .line 118
    move-result-object v11

    .line 119
    const/4 v9, 0x4

    .line 120
    new-array v12, v9, [F

    .line 122
    aput v6, v12, v1

    .line 124
    const/4 v6, 0x1

    .line 125
    aput v4, v12, v6

    .line 127
    const/4 v4, 0x2

    .line 128
    aput v8, v12, v4

    .line 130
    aput v5, v12, v0

    .line 132
    sget-object v13, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 134
    const/4 v8, 0x0

    .line 135
    const/4 v9, 0x0

    .line 136
    invoke-direct/range {v7 .. v13}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 139
    invoke-virtual {v14, v7}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 142
    :cond_1
    iget-object v4, p0, Lcom/google/android/material/shadow/a;->c:Landroid/graphics/Paint;

    .line 144
    new-instance v5, Landroid/graphics/LinearGradient;

    .line 146
    iget v7, v2, Landroid/graphics/RectF;->top:F

    .line 148
    iget v9, v3, Landroid/graphics/RectF;->top:F

    .line 150
    iget v2, p0, Lcom/google/android/material/shadow/a;->l:I

    .line 152
    iget v3, p0, Lcom/google/android/material/shadow/a;->m:I

    .line 154
    iget v6, p0, Lcom/google/android/material/shadow/a;->n:I

    .line 156
    filled-new-array {v2, v3, v6}, [I

    .line 159
    move-result-object v10

    .line 160
    new-array v11, v0, [F

    .line 162
    fill-array-data v11, :array_0

    .line 165
    sget-object v12, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 167
    const/4 v6, 0x0

    .line 168
    const/4 v8, 0x0

    .line 169
    invoke-direct/range {v5 .. v12}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 172
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 175
    iget-object v0, p0, Lcom/google/android/material/shadow/a;->c:Landroid/graphics/Paint;

    .line 177
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 180
    return-void

    .line 162
    :array_0
    .array-data 4
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public static e(FFZ)F
    .locals 6

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    float-to-double v0, p0

    .line 4
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 6
    sget-wide v4, Lcom/google/android/material/shadow/a;->r:D

    .line 8
    sub-double/2addr v2, v4

    .line 9
    float-to-double p0, p1

    .line 10
    mul-double/2addr v2, p0

    .line 11
    add-double/2addr v2, v0

    .line 12
    double-to-float p0, v2

    .line 13
    :cond_0
    return p0
.end method

.method public static f(FFZ)F
    .locals 6

    .prologue
    .line 1
    const/high16 v0, 0x3fc00000    # 1.5f

    .line 3
    if-eqz p2, :cond_0

    .line 5
    mul-float/2addr p0, v0

    .line 6
    float-to-double v0, p0

    .line 7
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 9
    sget-wide v4, Lcom/google/android/material/shadow/a;->r:D

    .line 11
    sub-double/2addr v2, v4

    .line 12
    float-to-double p0, p1

    .line 13
    mul-double/2addr v2, p0

    .line 14
    add-double/2addr v2, v0

    .line 15
    double-to-float p0, v2

    .line 16
    return p0

    .line 17
    :cond_0
    mul-float/2addr p0, v0

    .line 18
    return p0
.end method

.method private g(Landroid/graphics/Canvas;)V
    .locals 18
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 8
    move-result v7

    .line 9
    iget v2, v0, Lcom/google/android/material/shadow/a;->p:F

    .line 11
    iget-object v3, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 13
    invoke-virtual {v3}, Landroid/graphics/RectF;->centerX()F

    .line 16
    move-result v3

    .line 17
    iget-object v4, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 19
    invoke-virtual {v4}, Landroid/graphics/RectF;->centerY()F

    .line 22
    move-result v4

    .line 23
    invoke-virtual {v1, v2, v3, v4}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 26
    iget v8, v0, Lcom/google/android/material/shadow/a;->e:F

    .line 28
    neg-float v2, v8

    .line 29
    iget v3, v0, Lcom/google/android/material/shadow/a;->i:F

    .line 31
    sub-float v3, v2, v3

    .line 33
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 35
    invoke-virtual {v2}, Landroid/graphics/RectF;->width()F

    .line 38
    move-result v2

    .line 39
    const/high16 v4, 0x40000000    # 2.0f

    .line 41
    mul-float v9, v8, v4

    .line 43
    sub-float/2addr v2, v9

    .line 44
    const/4 v4, 0x0

    .line 45
    cmpl-float v2, v2, v4

    .line 47
    const/4 v5, 0x0

    .line 48
    const/4 v6, 0x1

    .line 49
    if-lez v2, :cond_0

    .line 51
    move v10, v6

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move v10, v5

    .line 54
    :goto_0
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 56
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 59
    move-result v2

    .line 60
    sub-float/2addr v2, v9

    .line 61
    cmpl-float v2, v2, v4

    .line 63
    if-lez v2, :cond_1

    .line 65
    move v11, v6

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    move v11, v5

    .line 68
    :goto_1
    iget v2, v0, Lcom/google/android/material/shadow/a;->j:F

    .line 70
    const/high16 v4, 0x3e800000    # 0.25f

    .line 72
    mul-float/2addr v4, v2

    .line 73
    sub-float v4, v2, v4

    .line 75
    const/high16 v5, 0x3f000000    # 0.5f

    .line 77
    mul-float/2addr v5, v2

    .line 78
    sub-float v5, v2, v5

    .line 80
    const/high16 v12, 0x3f800000    # 1.0f

    .line 82
    mul-float v6, v2, v12

    .line 84
    sub-float/2addr v2, v6

    .line 85
    add-float/2addr v5, v8

    .line 86
    div-float v13, v8, v5

    .line 88
    add-float/2addr v4, v8

    .line 89
    div-float v14, v8, v4

    .line 91
    add-float/2addr v2, v8

    .line 92
    div-float v15, v8, v2

    .line 94
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 97
    move-result v2

    .line 98
    iget-object v4, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 100
    iget v5, v4, Landroid/graphics/RectF;->left:F

    .line 102
    add-float/2addr v5, v8

    .line 103
    iget v4, v4, Landroid/graphics/RectF;->top:F

    .line 105
    add-float/2addr v4, v8

    .line 106
    invoke-virtual {v1, v5, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 109
    invoke-virtual {v1, v13, v14}, Landroid/graphics/Canvas;->scale(FF)V

    .line 112
    iget-object v4, v0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 114
    iget-object v5, v0, Lcom/google/android/material/shadow/a;->b:Landroid/graphics/Paint;

    .line 116
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 119
    if-eqz v10, :cond_2

    .line 121
    div-float v4, v12, v13

    .line 123
    invoke-virtual {v1, v4, v12}, Landroid/graphics/Canvas;->scale(FF)V

    .line 126
    iget-object v4, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 128
    invoke-virtual {v4}, Landroid/graphics/RectF;->width()F

    .line 131
    move-result v4

    .line 132
    sub-float/2addr v4, v9

    .line 133
    iget v5, v0, Lcom/google/android/material/shadow/a;->e:F

    .line 135
    neg-float v5, v5

    .line 136
    iget-object v6, v0, Lcom/google/android/material/shadow/a;->c:Landroid/graphics/Paint;

    .line 138
    move/from16 v16, v2

    .line 140
    const/4 v2, 0x0

    .line 141
    move/from16 v17, v12

    .line 143
    move/from16 v12, v16

    .line 145
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 148
    goto :goto_2

    .line 149
    :cond_2
    move/from16 v17, v12

    .line 151
    move v12, v2

    .line 152
    :goto_2
    invoke-virtual {v1, v12}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 155
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 158
    move-result v12

    .line 159
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 161
    iget v4, v2, Landroid/graphics/RectF;->right:F

    .line 163
    sub-float/2addr v4, v8

    .line 164
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    .line 166
    sub-float/2addr v2, v8

    .line 167
    invoke-virtual {v1, v4, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 170
    invoke-virtual {v1, v13, v15}, Landroid/graphics/Canvas;->scale(FF)V

    .line 173
    const/high16 v2, 0x43340000    # 180.0f

    .line 175
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->rotate(F)V

    .line 178
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 180
    iget-object v4, v0, Lcom/google/android/material/shadow/a;->b:Landroid/graphics/Paint;

    .line 182
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 185
    if-eqz v10, :cond_3

    .line 187
    div-float v2, v17, v13

    .line 189
    move/from16 v4, v17

    .line 191
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 194
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 196
    invoke-virtual {v2}, Landroid/graphics/RectF;->width()F

    .line 199
    move-result v2

    .line 200
    sub-float v4, v2, v9

    .line 202
    iget v2, v0, Lcom/google/android/material/shadow/a;->e:F

    .line 204
    neg-float v2, v2

    .line 205
    iget v5, v0, Lcom/google/android/material/shadow/a;->i:F

    .line 207
    add-float/2addr v5, v2

    .line 208
    iget-object v6, v0, Lcom/google/android/material/shadow/a;->c:Landroid/graphics/Paint;

    .line 210
    const/4 v2, 0x0

    .line 211
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 214
    :cond_3
    invoke-virtual {v1, v12}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 217
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 220
    move-result v10

    .line 221
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 223
    iget v4, v2, Landroid/graphics/RectF;->left:F

    .line 225
    add-float/2addr v4, v8

    .line 226
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    .line 228
    sub-float/2addr v2, v8

    .line 229
    invoke-virtual {v1, v4, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 232
    invoke-virtual {v1, v13, v15}, Landroid/graphics/Canvas;->scale(FF)V

    .line 235
    const/high16 v2, 0x43870000    # 270.0f

    .line 237
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->rotate(F)V

    .line 240
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 242
    iget-object v4, v0, Lcom/google/android/material/shadow/a;->b:Landroid/graphics/Paint;

    .line 244
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 247
    if-eqz v11, :cond_4

    .line 249
    const/high16 v4, 0x3f800000    # 1.0f

    .line 251
    div-float v12, v4, v15

    .line 253
    invoke-virtual {v1, v12, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 256
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 258
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 261
    move-result v2

    .line 262
    sub-float v4, v2, v9

    .line 264
    iget v2, v0, Lcom/google/android/material/shadow/a;->e:F

    .line 266
    neg-float v5, v2

    .line 267
    iget-object v6, v0, Lcom/google/android/material/shadow/a;->c:Landroid/graphics/Paint;

    .line 269
    const/4 v2, 0x0

    .line 270
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 273
    :cond_4
    invoke-virtual {v1, v10}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 276
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 279
    move-result v10

    .line 280
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 282
    iget v4, v2, Landroid/graphics/RectF;->right:F

    .line 284
    sub-float/2addr v4, v8

    .line 285
    iget v2, v2, Landroid/graphics/RectF;->top:F

    .line 287
    add-float/2addr v2, v8

    .line 288
    invoke-virtual {v1, v4, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 291
    invoke-virtual {v1, v13, v14}, Landroid/graphics/Canvas;->scale(FF)V

    .line 294
    const/high16 v2, 0x42b40000    # 90.0f

    .line 296
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->rotate(F)V

    .line 299
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->f:Landroid/graphics/Path;

    .line 301
    iget-object v4, v0, Lcom/google/android/material/shadow/a;->b:Landroid/graphics/Paint;

    .line 303
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 306
    if-eqz v11, :cond_5

    .line 308
    const/high16 v4, 0x3f800000    # 1.0f

    .line 310
    div-float v12, v4, v14

    .line 312
    invoke-virtual {v1, v12, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 315
    iget-object v2, v0, Lcom/google/android/material/shadow/a;->d:Landroid/graphics/RectF;

    .line 317
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 320
    move-result v2

    .line 321
    sub-float v4, v2, v9

    .line 323
    iget v2, v0, Lcom/google/android/material/shadow/a;->e:F

    .line 325
    neg-float v5, v2

    .line 326
    iget-object v6, v0, Lcom/google/android/material/shadow/a;->c:Landroid/graphics/Paint;

    .line 328
    const/4 v2, 0x0

    .line 329
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 332
    :cond_5
    invoke-virtual {v1, v10}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 335
    invoke-virtual {v1, v7}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 338
    return-void
.end method

.method private static s(F)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 4
    move-result p0

    .line 5
    rem-int/lit8 v0, p0, 0x2

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    sub-int/2addr p0, v1

    .line 11
    :cond_0
    return p0
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/shadow/a;->k:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/google/android/material/shadow/a;->c(Landroid/graphics/Rect;)V

    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/google/android/material/shadow/a;->k:Z

    .line 15
    :cond_0
    invoke-direct {p0, p1}, Lcom/google/android/material/shadow/a;->g(Landroid/graphics/Canvas;)V

    .line 18
    invoke-super {p0, p1}, Landroidx/appcompat/graphics/drawable/c;->draw(Landroid/graphics/Canvas;)V

    .line 21
    return-void
.end method

.method public getOpacity()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public getPadding(Landroid/graphics/Rect;)Z
    .locals 4
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 3
    iget v1, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 5
    iget-boolean v2, p0, Lcom/google/android/material/shadow/a;->o:Z

    .line 7
    invoke-static {v0, v1, v2}, Lcom/google/android/material/shadow/a;->f(FFZ)F

    .line 10
    move-result v0

    .line 11
    float-to-double v0, v0

    .line 12
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 15
    move-result-wide v0

    .line 16
    double-to-int v0, v0

    .line 17
    iget v1, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 19
    iget v2, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 21
    iget-boolean v3, p0, Lcom/google/android/material/shadow/a;->o:Z

    .line 23
    invoke-static {v1, v2, v3}, Lcom/google/android/material/shadow/a;->e(FFZ)F

    .line 26
    move-result v1

    .line 27
    float-to-double v1, v1

    .line 28
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 31
    move-result-wide v1

    .line 32
    double-to-int v1, v1

    .line 33
    invoke-virtual {p1, v1, v0, v1, v0}, Landroid/graphics/Rect;->set(IIII)V

    .line 36
    const/4 p1, 0x1

    .line 37
    return p1
.end method

.method public h()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 3
    return v0
.end method

.method public i()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 3
    return v0
.end method

.method public j()F
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 3
    iget v1, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 5
    const/high16 v2, 0x3fc00000    # 1.5f

    .line 7
    mul-float v3, v0, v2

    .line 9
    const/high16 v4, 0x40000000    # 2.0f

    .line 11
    div-float/2addr v3, v4

    .line 12
    add-float/2addr v3, v1

    .line 13
    invoke-static {v0, v3}, Ljava/lang/Math;->max(FF)F

    .line 16
    move-result v0

    .line 17
    mul-float/2addr v0, v4

    .line 18
    iget v1, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 20
    mul-float/2addr v1, v2

    .line 21
    mul-float/2addr v1, v4

    .line 22
    add-float/2addr v1, v0

    .line 23
    return v1
.end method

.method public k()F
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 3
    iget v1, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 5
    const/high16 v2, 0x40000000    # 2.0f

    .line 7
    div-float v3, v0, v2

    .line 9
    add-float/2addr v3, v1

    .line 10
    invoke-static {v0, v3}, Ljava/lang/Math;->max(FF)F

    .line 13
    move-result v0

    .line 14
    mul-float/2addr v0, v2

    .line 15
    iget v1, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 17
    mul-float/2addr v1, v2

    .line 18
    add-float/2addr v1, v0

    .line 19
    return v1
.end method

.method public l()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shadow/a;->j:F

    .line 3
    return v0
.end method

.method public m(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/shadow/a;->o:Z

    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 6
    return-void
.end method

.method public n(F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 4
    move-result p1

    .line 5
    int-to-float p1, p1

    .line 6
    iget v0, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 8
    cmpl-float v0, v0, p1

    .line 10
    if-nez v0, :cond_0

    .line 12
    return-void

    .line 13
    :cond_0
    iput p1, p0, Lcom/google/android/material/shadow/a;->e:F

    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lcom/google/android/material/shadow/a;->k:Z

    .line 18
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 21
    return-void
.end method

.method public o(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shadow/a;->j:F

    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/shadow/a;->r(FF)V

    .line 6
    return-void
.end method

.method protected onBoundsChange(Landroid/graphics/Rect;)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/google/android/material/shadow/a;->k:Z

    .line 4
    return-void
.end method

.method public final p(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shadow/a;->p:F

    .line 3
    cmpl-float v0, v0, p1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput p1, p0, Lcom/google/android/material/shadow/a;->p:F

    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 12
    :cond_0
    return-void
.end method

.method public q(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/shadow/a;->r(FF)V

    .line 6
    return-void
.end method

.method public r(FF)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 4
    if-ltz v1, :cond_3

    .line 6
    cmpg-float v0, p2, v0

    .line 8
    if-ltz v0, :cond_3

    .line 10
    invoke-static {p1}, Lcom/google/android/material/shadow/a;->s(F)I

    .line 13
    move-result p1

    .line 14
    int-to-float p1, p1

    .line 15
    invoke-static {p2}, Lcom/google/android/material/shadow/a;->s(F)I

    .line 18
    move-result p2

    .line 19
    int-to-float p2, p2

    .line 20
    cmpl-float v0, p1, p2

    .line 22
    const/4 v1, 0x1

    .line 23
    if-lez v0, :cond_1

    .line 25
    iget-boolean p1, p0, Lcom/google/android/material/shadow/a;->q:Z

    .line 27
    if-nez p1, :cond_0

    .line 29
    iput-boolean v1, p0, Lcom/google/android/material/shadow/a;->q:Z

    .line 31
    :cond_0
    move p1, p2

    .line 32
    :cond_1
    iget v0, p0, Lcom/google/android/material/shadow/a;->j:F

    .line 34
    cmpl-float v0, v0, p1

    .line 36
    if-nez v0, :cond_2

    .line 38
    iget v0, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 40
    cmpl-float v0, v0, p2

    .line 42
    if-nez v0, :cond_2

    .line 44
    return-void

    .line 45
    :cond_2
    iput p1, p0, Lcom/google/android/material/shadow/a;->j:F

    .line 47
    iput p2, p0, Lcom/google/android/material/shadow/a;->h:F

    .line 49
    const/high16 v0, 0x3fc00000    # 1.5f

    .line 51
    mul-float/2addr p1, v0

    .line 52
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 55
    move-result p1

    .line 56
    int-to-float p1, p1

    .line 57
    iput p1, p0, Lcom/google/android/material/shadow/a;->i:F

    .line 59
    iput p2, p0, Lcom/google/android/material/shadow/a;->g:F

    .line 61
    iput-boolean v1, p0, Lcom/google/android/material/shadow/a;->k:Z

    .line 63
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 66
    return-void

    .line 67
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 69
    const-string p2, "invalid shadow size"

    .line 71
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 74
    throw p1
.end method

.method public setAlpha(I)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/graphics/drawable/c;->setAlpha(I)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/shadow/a;->b:Landroid/graphics/Paint;

    .line 6
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 9
    iget-object v0, p0, Lcom/google/android/material/shadow/a;->c:Landroid/graphics/Paint;

    .line 11
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 14
    return-void
.end method

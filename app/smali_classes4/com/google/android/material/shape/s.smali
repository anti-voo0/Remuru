.class public Lcom/google/android/material/shape/s;
.super Ljava/lang/Object;
.source "ShapeAppearancePathProvider.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/shape/s$a;,
        Lcom/google/android/material/shape/s$b;,
        Lcom/google/android/material/shape/s$c;
    }
.end annotation


# static fields
.field protected static final m:I = 0x0

.field protected static final n:I = 0x1

.field protected static final o:I = 0x2

.field protected static final p:I = 0x3


# instance fields
.field private final a:[Lcom/google/android/material/shape/t;

.field private final b:[Landroid/graphics/Matrix;

.field private final c:[Landroid/graphics/Matrix;

.field private final d:Landroid/graphics/PointF;

.field private final e:Landroid/graphics/Path;

.field private final f:Landroid/graphics/Path;

.field private final g:Lcom/google/android/material/shape/t;

.field private final h:[F

.field private final i:[F

.field private final j:Landroid/graphics/Path;

.field private final k:Landroid/graphics/Path;

.field private l:Z


# direct methods
.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x4

    .line 5
    new-array v1, v0, [Lcom/google/android/material/shape/t;

    .line 7
    iput-object v1, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 9
    new-array v1, v0, [Landroid/graphics/Matrix;

    .line 11
    iput-object v1, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 13
    new-array v1, v0, [Landroid/graphics/Matrix;

    .line 15
    iput-object v1, p0, Lcom/google/android/material/shape/s;->c:[Landroid/graphics/Matrix;

    .line 17
    new-instance v1, Landroid/graphics/PointF;

    .line 19
    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    .line 22
    iput-object v1, p0, Lcom/google/android/material/shape/s;->d:Landroid/graphics/PointF;

    .line 24
    new-instance v1, Landroid/graphics/Path;

    .line 26
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 29
    iput-object v1, p0, Lcom/google/android/material/shape/s;->e:Landroid/graphics/Path;

    .line 31
    new-instance v1, Landroid/graphics/Path;

    .line 33
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 36
    iput-object v1, p0, Lcom/google/android/material/shape/s;->f:Landroid/graphics/Path;

    .line 38
    new-instance v1, Lcom/google/android/material/shape/t;

    .line 40
    invoke-direct {v1}, Lcom/google/android/material/shape/t;-><init>()V

    .line 43
    iput-object v1, p0, Lcom/google/android/material/shape/s;->g:Lcom/google/android/material/shape/t;

    .line 45
    const/4 v1, 0x2

    .line 46
    new-array v2, v1, [F

    .line 48
    iput-object v2, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 50
    new-array v1, v1, [F

    .line 52
    iput-object v1, p0, Lcom/google/android/material/shape/s;->i:[F

    .line 54
    new-instance v1, Landroid/graphics/Path;

    .line 56
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 59
    iput-object v1, p0, Lcom/google/android/material/shape/s;->j:Landroid/graphics/Path;

    .line 61
    new-instance v1, Landroid/graphics/Path;

    .line 63
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 66
    iput-object v1, p0, Lcom/google/android/material/shape/s;->k:Landroid/graphics/Path;

    .line 68
    const/4 v1, 0x1

    .line 69
    iput-boolean v1, p0, Lcom/google/android/material/shape/s;->l:Z

    .line 71
    const/4 v1, 0x0

    .line 72
    :goto_0
    if-ge v1, v0, :cond_0

    .line 74
    iget-object v2, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 76
    new-instance v3, Lcom/google/android/material/shape/t;

    .line 78
    invoke-direct {v3}, Lcom/google/android/material/shape/t;-><init>()V

    .line 81
    aput-object v3, v2, v1

    .line 83
    iget-object v2, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 85
    new-instance v3, Landroid/graphics/Matrix;

    .line 87
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 90
    aput-object v3, v2, v1

    .line 92
    iget-object v2, p0, Lcom/google/android/material/shape/s;->c:[Landroid/graphics/Matrix;

    .line 94
    new-instance v3, Landroid/graphics/Matrix;

    .line 96
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 99
    aput-object v3, v2, v1

    .line 101
    add-int/lit8 v1, v1, 0x1

    .line 103
    goto :goto_0

    .line 104
    :cond_0
    return-void
.end method

.method private a(I)F
    .locals 0

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 3
    rem-int/lit8 p1, p1, 0x4

    .line 5
    mul-int/lit8 p1, p1, 0x5a

    .line 7
    int-to-float p1, p1

    .line 8
    return p1
.end method

.method private b(Lcom/google/android/material/shape/s$c;I)V
    .locals 4
    .param p1    # Lcom/google/android/material/shape/s$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 5
    aget-object v1, v1, p2

    .line 7
    invoke-virtual {v1}, Lcom/google/android/material/shape/t;->l()F

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    aput v1, v0, v2

    .line 14
    iget-object v0, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 16
    iget-object v1, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 18
    aget-object v1, v1, p2

    .line 20
    invoke-virtual {v1}, Lcom/google/android/material/shape/t;->m()F

    .line 23
    move-result v1

    .line 24
    const/4 v3, 0x1

    .line 25
    aput v1, v0, v3

    .line 27
    iget-object v0, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 29
    aget-object v0, v0, p2

    .line 31
    iget-object v1, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 33
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 36
    if-nez p2, :cond_0

    .line 38
    iget-object v0, p1, Lcom/google/android/material/shape/s$c;->b:Landroid/graphics/Path;

    .line 40
    iget-object v1, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 42
    aget v2, v1, v2

    .line 44
    aget v1, v1, v3

    .line 46
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    iget-object v0, p1, Lcom/google/android/material/shape/s$c;->b:Landroid/graphics/Path;

    .line 52
    iget-object v1, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 54
    aget v2, v1, v2

    .line 56
    aget v1, v1, v3

    .line 58
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 61
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 63
    aget-object v0, v0, p2

    .line 65
    iget-object v1, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 67
    aget-object v1, v1, p2

    .line 69
    iget-object v2, p1, Lcom/google/android/material/shape/s$c;->b:Landroid/graphics/Path;

    .line 71
    invoke-virtual {v0, v1, v2}, Lcom/google/android/material/shape/t;->d(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 74
    iget-object p1, p1, Lcom/google/android/material/shape/s$c;->d:Lcom/google/android/material/shape/s$b;

    .line 76
    if-eqz p1, :cond_1

    .line 78
    iget-object v0, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 80
    aget-object v0, v0, p2

    .line 82
    iget-object v1, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 84
    aget-object v1, v1, p2

    .line 86
    invoke-interface {p1, v0, v1, p2}, Lcom/google/android/material/shape/s$b;->a(Lcom/google/android/material/shape/t;Landroid/graphics/Matrix;I)V

    .line 89
    :cond_1
    return-void
.end method

.method private c(Lcom/google/android/material/shape/s$c;I)V
    .locals 8
    .param p1    # Lcom/google/android/material/shape/s$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 3
    rem-int/lit8 v0, v0, 0x4

    .line 5
    iget-object v1, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 7
    iget-object v2, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 9
    aget-object v2, v2, p2

    .line 11
    invoke-virtual {v2}, Lcom/google/android/material/shape/t;->j()F

    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    aput v2, v1, v3

    .line 18
    iget-object v1, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 20
    iget-object v2, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 22
    aget-object v2, v2, p2

    .line 24
    invoke-virtual {v2}, Lcom/google/android/material/shape/t;->k()F

    .line 27
    move-result v2

    .line 28
    const/4 v4, 0x1

    .line 29
    aput v2, v1, v4

    .line 31
    iget-object v1, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 33
    aget-object v1, v1, p2

    .line 35
    iget-object v2, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 37
    invoke-virtual {v1, v2}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 40
    iget-object v1, p0, Lcom/google/android/material/shape/s;->i:[F

    .line 42
    iget-object v2, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 44
    aget-object v2, v2, v0

    .line 46
    invoke-virtual {v2}, Lcom/google/android/material/shape/t;->l()F

    .line 49
    move-result v2

    .line 50
    aput v2, v1, v3

    .line 52
    iget-object v1, p0, Lcom/google/android/material/shape/s;->i:[F

    .line 54
    iget-object v2, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 56
    aget-object v2, v2, v0

    .line 58
    invoke-virtual {v2}, Lcom/google/android/material/shape/t;->m()F

    .line 61
    move-result v2

    .line 62
    aput v2, v1, v4

    .line 64
    iget-object v1, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 66
    aget-object v1, v1, v0

    .line 68
    iget-object v2, p0, Lcom/google/android/material/shape/s;->i:[F

    .line 70
    invoke-virtual {v1, v2}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 73
    iget-object v1, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 75
    aget v2, v1, v3

    .line 77
    iget-object v5, p0, Lcom/google/android/material/shape/s;->i:[F

    .line 79
    aget v6, v5, v3

    .line 81
    sub-float/2addr v2, v6

    .line 82
    float-to-double v6, v2

    .line 83
    aget v1, v1, v4

    .line 85
    aget v2, v5, v4

    .line 87
    sub-float/2addr v1, v2

    .line 88
    float-to-double v1, v1

    .line 89
    invoke-static {v6, v7, v1, v2}, Ljava/lang/Math;->hypot(DD)D

    .line 92
    move-result-wide v1

    .line 93
    double-to-float v1, v1

    .line 94
    const v2, 0x3a83126f    # 0.001f

    .line 97
    sub-float/2addr v1, v2

    .line 98
    const/4 v2, 0x0

    .line 99
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 102
    move-result v1

    .line 103
    iget-object v5, p1, Lcom/google/android/material/shape/s$c;->c:Landroid/graphics/RectF;

    .line 105
    invoke-direct {p0, v5, p2}, Lcom/google/android/material/shape/s;->j(Landroid/graphics/RectF;I)F

    .line 108
    move-result v5

    .line 109
    iget-object v6, p0, Lcom/google/android/material/shape/s;->g:Lcom/google/android/material/shape/t;

    .line 111
    invoke-virtual {v6, v2, v2}, Lcom/google/android/material/shape/t;->q(FF)V

    .line 114
    iget-object v2, p1, Lcom/google/android/material/shape/s$c;->a:Lcom/google/android/material/shape/r;

    .line 116
    invoke-direct {p0, p2, v2}, Lcom/google/android/material/shape/s;->k(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/h;

    .line 119
    move-result-object v2

    .line 120
    iget v6, p1, Lcom/google/android/material/shape/s$c;->e:F

    .line 122
    iget-object v7, p0, Lcom/google/android/material/shape/s;->g:Lcom/google/android/material/shape/t;

    .line 124
    invoke-virtual {v2, v1, v5, v6, v7}, Lcom/google/android/material/shape/h;->b(FFFLcom/google/android/material/shape/t;)V

    .line 127
    iget-object v1, p0, Lcom/google/android/material/shape/s;->j:Landroid/graphics/Path;

    .line 129
    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    .line 132
    iget-object v1, p0, Lcom/google/android/material/shape/s;->g:Lcom/google/android/material/shape/t;

    .line 134
    iget-object v5, p0, Lcom/google/android/material/shape/s;->c:[Landroid/graphics/Matrix;

    .line 136
    aget-object v5, v5, p2

    .line 138
    iget-object v6, p0, Lcom/google/android/material/shape/s;->j:Landroid/graphics/Path;

    .line 140
    invoke-virtual {v1, v5, v6}, Lcom/google/android/material/shape/t;->d(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 143
    iget-boolean v1, p0, Lcom/google/android/material/shape/s;->l:Z

    .line 145
    if-eqz v1, :cond_1

    .line 147
    invoke-virtual {v2}, Lcom/google/android/material/shape/h;->a()Z

    .line 150
    move-result v1

    .line 151
    if-nez v1, :cond_0

    .line 153
    iget-object v1, p0, Lcom/google/android/material/shape/s;->j:Landroid/graphics/Path;

    .line 155
    invoke-direct {p0, v1, p2}, Lcom/google/android/material/shape/s;->n(Landroid/graphics/Path;I)Z

    .line 158
    move-result v1

    .line 159
    if-nez v1, :cond_0

    .line 161
    iget-object v1, p0, Lcom/google/android/material/shape/s;->j:Landroid/graphics/Path;

    .line 163
    invoke-direct {p0, v1, v0}, Lcom/google/android/material/shape/s;->n(Landroid/graphics/Path;I)Z

    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_1

    .line 169
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/shape/s;->j:Landroid/graphics/Path;

    .line 171
    iget-object v1, p0, Lcom/google/android/material/shape/s;->f:Landroid/graphics/Path;

    .line 173
    sget-object v2, Landroid/graphics/Path$Op;->DIFFERENCE:Landroid/graphics/Path$Op;

    .line 175
    invoke-virtual {v0, v0, v1, v2}, Landroid/graphics/Path;->op(Landroid/graphics/Path;Landroid/graphics/Path;Landroid/graphics/Path$Op;)Z

    .line 178
    iget-object v0, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 180
    iget-object v1, p0, Lcom/google/android/material/shape/s;->g:Lcom/google/android/material/shape/t;

    .line 182
    invoke-virtual {v1}, Lcom/google/android/material/shape/t;->l()F

    .line 185
    move-result v1

    .line 186
    aput v1, v0, v3

    .line 188
    iget-object v0, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 190
    iget-object v1, p0, Lcom/google/android/material/shape/s;->g:Lcom/google/android/material/shape/t;

    .line 192
    invoke-virtual {v1}, Lcom/google/android/material/shape/t;->m()F

    .line 195
    move-result v1

    .line 196
    aput v1, v0, v4

    .line 198
    iget-object v0, p0, Lcom/google/android/material/shape/s;->c:[Landroid/graphics/Matrix;

    .line 200
    aget-object v0, v0, p2

    .line 202
    iget-object v1, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 204
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 207
    iget-object v0, p0, Lcom/google/android/material/shape/s;->e:Landroid/graphics/Path;

    .line 209
    iget-object v1, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 211
    aget v2, v1, v3

    .line 213
    aget v1, v1, v4

    .line 215
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 218
    iget-object v0, p0, Lcom/google/android/material/shape/s;->g:Lcom/google/android/material/shape/t;

    .line 220
    iget-object v1, p0, Lcom/google/android/material/shape/s;->c:[Landroid/graphics/Matrix;

    .line 222
    aget-object v1, v1, p2

    .line 224
    iget-object v2, p0, Lcom/google/android/material/shape/s;->e:Landroid/graphics/Path;

    .line 226
    invoke-virtual {v0, v1, v2}, Lcom/google/android/material/shape/t;->d(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 229
    goto :goto_0

    .line 230
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/shape/s;->g:Lcom/google/android/material/shape/t;

    .line 232
    iget-object v1, p0, Lcom/google/android/material/shape/s;->c:[Landroid/graphics/Matrix;

    .line 234
    aget-object v1, v1, p2

    .line 236
    iget-object v2, p1, Lcom/google/android/material/shape/s$c;->b:Landroid/graphics/Path;

    .line 238
    invoke-virtual {v0, v1, v2}, Lcom/google/android/material/shape/t;->d(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 241
    :goto_0
    iget-object p1, p1, Lcom/google/android/material/shape/s$c;->d:Lcom/google/android/material/shape/s$b;

    .line 243
    if-eqz p1, :cond_2

    .line 245
    iget-object v0, p0, Lcom/google/android/material/shape/s;->g:Lcom/google/android/material/shape/t;

    .line 247
    iget-object v1, p0, Lcom/google/android/material/shape/s;->c:[Landroid/graphics/Matrix;

    .line 249
    aget-object v1, v1, p2

    .line 251
    invoke-interface {p1, v0, v1, p2}, Lcom/google/android/material/shape/s$b;->b(Lcom/google/android/material/shape/t;Landroid/graphics/Matrix;I)V

    .line 254
    :cond_2
    return-void
.end method

.method private g(ILandroid/graphics/RectF;Landroid/graphics/PointF;)V
    .locals 1
    .param p2    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/PointF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_2

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_1

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_0

    .line 10
    iget p1, p2, Landroid/graphics/RectF;->right:F

    .line 12
    iget p2, p2, Landroid/graphics/RectF;->top:F

    .line 14
    invoke-virtual {p3, p1, p2}, Landroid/graphics/PointF;->set(FF)V

    .line 17
    return-void

    .line 18
    :cond_0
    iget p1, p2, Landroid/graphics/RectF;->left:F

    .line 20
    iget p2, p2, Landroid/graphics/RectF;->top:F

    .line 22
    invoke-virtual {p3, p1, p2}, Landroid/graphics/PointF;->set(FF)V

    .line 25
    return-void

    .line 26
    :cond_1
    iget p1, p2, Landroid/graphics/RectF;->left:F

    .line 28
    iget p2, p2, Landroid/graphics/RectF;->bottom:F

    .line 30
    invoke-virtual {p3, p1, p2}, Landroid/graphics/PointF;->set(FF)V

    .line 33
    return-void

    .line 34
    :cond_2
    iget p1, p2, Landroid/graphics/RectF;->right:F

    .line 36
    iget p2, p2, Landroid/graphics/RectF;->bottom:F

    .line 38
    invoke-virtual {p3, p1, p2}, Landroid/graphics/PointF;->set(FF)V

    .line 41
    return-void
.end method

.method private i(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/f;
    .locals 1
    .param p2    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_2

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_1

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_0

    .line 10
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->B()Lcom/google/android/material/shape/f;

    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->z()Lcom/google/android/material/shape/f;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_1
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->r()Lcom/google/android/material/shape/f;

    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_2
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->t()Lcom/google/android/material/shape/f;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method private j(Landroid/graphics/RectF;I)F
    .locals 4
    .param p1    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 5
    aget-object v1, v1, p2

    .line 7
    iget v2, v1, Lcom/google/android/material/shape/t;->c:F

    .line 9
    const/4 v3, 0x0

    .line 10
    aput v2, v0, v3

    .line 12
    iget v1, v1, Lcom/google/android/material/shape/t;->d:F

    .line 14
    const/4 v2, 0x1

    .line 15
    aput v1, v0, v2

    .line 17
    iget-object v1, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 19
    aget-object v1, v1, p2

    .line 21
    invoke-virtual {v1, v0}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 24
    if-eq p2, v2, :cond_0

    .line 26
    const/4 v0, 0x3

    .line 27
    if-eq p2, v0, :cond_0

    .line 29
    invoke-virtual {p1}, Landroid/graphics/RectF;->centerY()F

    .line 32
    move-result p1

    .line 33
    iget-object p2, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 35
    aget p2, p2, v2

    .line 37
    sub-float/2addr p1, p2

    .line 38
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 41
    move-result p1

    .line 42
    return p1

    .line 43
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/RectF;->centerX()F

    .line 46
    move-result p1

    .line 47
    iget-object p2, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 49
    aget p2, p2, v3

    .line 51
    sub-float/2addr p1, p2

    .line 52
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 55
    move-result p1

    .line 56
    return p1
.end method

.method private k(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/h;
    .locals 1
    .param p2    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_2

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_1

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_0

    .line 10
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->x()Lcom/google/android/material/shape/h;

    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->y()Lcom/google/android/material/shape/h;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_1
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->w()Lcom/google/android/material/shape/h;

    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_2
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->q()Lcom/google/android/material/shape/h;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public static l()Lcom/google/android/material/shape/s;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/l1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/shape/s$a;->a:Lcom/google/android/material/shape/s;

    .line 3
    return-object v0
.end method

.method public static m()Lcom/google/android/material/shape/s;
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    sget-object v0, Lcom/google/android/material/shape/s$a;->a:Lcom/google/android/material/shape/s;

    .line 17
    return-object v0

    .line 18
    :cond_0
    new-instance v0, Lcom/google/android/material/shape/s;

    .line 20
    invoke-direct {v0}, Lcom/google/android/material/shape/s;-><init>()V

    .line 23
    return-object v0
.end method

.method private n(Landroid/graphics/Path;I)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/s;->k:Landroid/graphics/Path;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 8
    aget-object v0, v0, p2

    .line 10
    iget-object v1, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 12
    aget-object p2, v1, p2

    .line 14
    iget-object v1, p0, Lcom/google/android/material/shape/s;->k:Landroid/graphics/Path;

    .line 16
    invoke-virtual {v0, p2, v1}, Lcom/google/android/material/shape/t;->d(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 19
    new-instance p2, Landroid/graphics/RectF;

    .line 21
    invoke-direct {p2}, Landroid/graphics/RectF;-><init>()V

    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 28
    iget-object v1, p0, Lcom/google/android/material/shape/s;->k:Landroid/graphics/Path;

    .line 30
    invoke-virtual {v1, p2, v0}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 33
    iget-object v1, p0, Lcom/google/android/material/shape/s;->k:Landroid/graphics/Path;

    .line 35
    sget-object v2, Landroid/graphics/Path$Op;->INTERSECT:Landroid/graphics/Path$Op;

    .line 37
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Path;->op(Landroid/graphics/Path;Landroid/graphics/Path$Op;)Z

    .line 40
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 43
    invoke-virtual {p2}, Landroid/graphics/RectF;->isEmpty()Z

    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 49
    invoke-virtual {p2}, Landroid/graphics/RectF;->width()F

    .line 52
    move-result p1

    .line 53
    const/high16 v1, 0x3f800000    # 1.0f

    .line 55
    cmpl-float p1, p1, v1

    .line 57
    if-lez p1, :cond_0

    .line 59
    invoke-virtual {p2}, Landroid/graphics/RectF;->height()F

    .line 62
    move-result p1

    .line 63
    cmpl-float p1, p1, v1

    .line 65
    if-lez p1, :cond_0

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const/4 p1, 0x0

    .line 69
    return p1

    .line 70
    :cond_1
    :goto_0
    return v0
.end method

.method private o(Lcom/google/android/material/shape/s$c;I[F)V
    .locals 7
    .param p1    # Lcom/google/android/material/shape/s$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # [F
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    iget-object p3, p1, Lcom/google/android/material/shape/s$c;->a:Lcom/google/android/material/shape/r;

    .line 5
    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/shape/s;->h(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/e;

    .line 8
    move-result-object p3

    .line 9
    move-object v6, p3

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Lcom/google/android/material/shape/c;

    .line 13
    aget p3, p3, p2

    .line 15
    invoke-direct {v0, p3}, Lcom/google/android/material/shape/c;-><init>(F)V

    .line 18
    move-object v6, v0

    .line 19
    :goto_0
    iget-object p3, p1, Lcom/google/android/material/shape/s$c;->a:Lcom/google/android/material/shape/r;

    .line 21
    invoke-direct {p0, p2, p3}, Lcom/google/android/material/shape/s;->i(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/f;

    .line 24
    move-result-object v1

    .line 25
    iget-object p3, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 27
    aget-object v2, p3, p2

    .line 29
    iget v4, p1, Lcom/google/android/material/shape/s$c;->e:F

    .line 31
    iget-object v5, p1, Lcom/google/android/material/shape/s$c;->c:Landroid/graphics/RectF;

    .line 33
    const/high16 v3, 0x42b40000    # 90.0f

    .line 35
    invoke-virtual/range {v1 .. v6}, Lcom/google/android/material/shape/f;->c(Lcom/google/android/material/shape/t;FFLandroid/graphics/RectF;Lcom/google/android/material/shape/e;)V

    .line 38
    invoke-direct {p0, p2}, Lcom/google/android/material/shape/s;->a(I)F

    .line 41
    move-result p3

    .line 42
    iget-object v0, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 44
    aget-object v0, v0, p2

    .line 46
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 49
    iget-object p1, p1, Lcom/google/android/material/shape/s$c;->c:Landroid/graphics/RectF;

    .line 51
    iget-object v0, p0, Lcom/google/android/material/shape/s;->d:Landroid/graphics/PointF;

    .line 53
    invoke-direct {p0, p2, p1, v0}, Lcom/google/android/material/shape/s;->g(ILandroid/graphics/RectF;Landroid/graphics/PointF;)V

    .line 56
    iget-object p1, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 58
    aget-object p1, p1, p2

    .line 60
    iget-object v0, p0, Lcom/google/android/material/shape/s;->d:Landroid/graphics/PointF;

    .line 62
    iget v1, v0, Landroid/graphics/PointF;->x:F

    .line 64
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 66
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 69
    iget-object p1, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 71
    aget-object p1, p1, p2

    .line 73
    invoke-virtual {p1, p3}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 76
    return-void
.end method

.method private q(I)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 3
    iget-object v1, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 5
    aget-object v1, v1, p1

    .line 7
    invoke-virtual {v1}, Lcom/google/android/material/shape/t;->j()F

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    aput v1, v0, v2

    .line 14
    iget-object v0, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 16
    iget-object v1, p0, Lcom/google/android/material/shape/s;->a:[Lcom/google/android/material/shape/t;

    .line 18
    aget-object v1, v1, p1

    .line 20
    invoke-virtual {v1}, Lcom/google/android/material/shape/t;->k()F

    .line 23
    move-result v1

    .line 24
    const/4 v3, 0x1

    .line 25
    aput v1, v0, v3

    .line 27
    iget-object v0, p0, Lcom/google/android/material/shape/s;->b:[Landroid/graphics/Matrix;

    .line 29
    aget-object v0, v0, p1

    .line 31
    iget-object v1, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 33
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 36
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/s;->a(I)F

    .line 39
    move-result v0

    .line 40
    iget-object v1, p0, Lcom/google/android/material/shape/s;->c:[Landroid/graphics/Matrix;

    .line 42
    aget-object v1, v1, p1

    .line 44
    invoke-virtual {v1}, Landroid/graphics/Matrix;->reset()V

    .line 47
    iget-object v1, p0, Lcom/google/android/material/shape/s;->c:[Landroid/graphics/Matrix;

    .line 49
    aget-object v1, v1, p1

    .line 51
    iget-object v4, p0, Lcom/google/android/material/shape/s;->h:[F

    .line 53
    aget v2, v4, v2

    .line 55
    aget v3, v4, v3

    .line 57
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 60
    iget-object v1, p0, Lcom/google/android/material/shape/s;->c:[Landroid/graphics/Matrix;

    .line 62
    aget-object p1, v1, p1

    .line 64
    invoke-virtual {p1, v0}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 67
    return-void
.end method


# virtual methods
.method public d(Lcom/google/android/material/shape/r;FLandroid/graphics/RectF;Landroid/graphics/Path;)V
    .locals 6
    .param p4    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v5, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/shape/s;->e(Lcom/google/android/material/shape/r;FLandroid/graphics/RectF;Lcom/google/android/material/shape/s$b;Landroid/graphics/Path;)V

    .line 10
    return-void
.end method

.method public e(Lcom/google/android/material/shape/r;FLandroid/graphics/RectF;Lcom/google/android/material/shape/s$b;Landroid/graphics/Path;)V
    .locals 7
    .param p5    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v2, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v3, p2

    .line 5
    move-object v4, p3

    .line 6
    move-object v5, p4

    .line 7
    move-object v6, p5

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/material/shape/s;->f(Lcom/google/android/material/shape/r;[FFLandroid/graphics/RectF;Lcom/google/android/material/shape/s$b;Landroid/graphics/Path;)V

    .line 11
    return-void
.end method

.method public f(Lcom/google/android/material/shape/r;[FFLandroid/graphics/RectF;Lcom/google/android/material/shape/s$b;Landroid/graphics/Path;)V
    .locals 8
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # [F
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p6}, Landroid/graphics/Path;->rewind()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/shape/s;->e:Landroid/graphics/Path;

    .line 6
    invoke-virtual {v0}, Landroid/graphics/Path;->rewind()V

    .line 9
    iget-object v0, p0, Lcom/google/android/material/shape/s;->f:Landroid/graphics/Path;

    .line 11
    invoke-virtual {v0}, Landroid/graphics/Path;->rewind()V

    .line 14
    iget-object v0, p0, Lcom/google/android/material/shape/s;->f:Landroid/graphics/Path;

    .line 16
    sget-object v1, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 18
    invoke-virtual {v0, p4, v1}, Landroid/graphics/Path;->addRect(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    .line 21
    new-instance v2, Lcom/google/android/material/shape/s$c;

    .line 23
    move-object v3, p1

    .line 24
    move v4, p3

    .line 25
    move-object v5, p4

    .line 26
    move-object v6, p5

    .line 27
    move-object v7, p6

    .line 28
    invoke-direct/range {v2 .. v7}, Lcom/google/android/material/shape/s$c;-><init>(Lcom/google/android/material/shape/r;FLandroid/graphics/RectF;Lcom/google/android/material/shape/s$b;Landroid/graphics/Path;)V

    .line 31
    const/4 p1, 0x0

    .line 32
    move p3, p1

    .line 33
    :goto_0
    const/4 p4, 0x4

    .line 34
    if-ge p3, p4, :cond_0

    .line 36
    invoke-direct {p0, v2, p3, p2}, Lcom/google/android/material/shape/s;->o(Lcom/google/android/material/shape/s$c;I[F)V

    .line 39
    invoke-direct {p0, p3}, Lcom/google/android/material/shape/s;->q(I)V

    .line 42
    add-int/lit8 p3, p3, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    :goto_1
    if-ge p1, p4, :cond_1

    .line 47
    invoke-direct {p0, v2, p1}, Lcom/google/android/material/shape/s;->b(Lcom/google/android/material/shape/s$c;I)V

    .line 50
    invoke-direct {p0, v2, p1}, Lcom/google/android/material/shape/s;->c(Lcom/google/android/material/shape/s$c;I)V

    .line 53
    add-int/lit8 p1, p1, 0x1

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    invoke-virtual {v7}, Landroid/graphics/Path;->close()V

    .line 59
    iget-object p1, p0, Lcom/google/android/material/shape/s;->e:Landroid/graphics/Path;

    .line 61
    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    .line 64
    iget-object p1, p0, Lcom/google/android/material/shape/s;->e:Landroid/graphics/Path;

    .line 66
    invoke-virtual {p1}, Landroid/graphics/Path;->isEmpty()Z

    .line 69
    move-result p1

    .line 70
    if-nez p1, :cond_2

    .line 72
    iget-object p1, p0, Lcom/google/android/material/shape/s;->e:Landroid/graphics/Path;

    .line 74
    sget-object p2, Landroid/graphics/Path$Op;->UNION:Landroid/graphics/Path$Op;

    .line 76
    invoke-virtual {v7, p1, p2}, Landroid/graphics/Path;->op(Landroid/graphics/Path;Landroid/graphics/Path$Op;)Z

    .line 79
    :cond_2
    return-void
.end method

.method h(ILcom/google/android/material/shape/r;)Lcom/google/android/material/shape/e;
    .locals 1
    .param p2    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_2

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_1

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_0

    .line 10
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->C()Lcom/google/android/material/shape/e;

    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->A()Lcom/google/android/material/shape/e;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_1
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->s()Lcom/google/android/material/shape/e;

    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_2
    invoke-virtual {p2}, Lcom/google/android/material/shape/r;->u()Lcom/google/android/material/shape/e;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method p(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/shape/s;->l:Z

    .line 3
    return-void
.end method

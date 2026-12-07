.class final Lcom/google/android/material/progressindicator/d;
.super Lcom/google/android/material/progressindicator/k;
.source "CircularDrawingDelegate.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/material/progressindicator/k<",
        "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
        ">;"
    }
.end annotation


# static fields
.field private static final s:F = 0.01f

.field private static final t:F = 0.5522848f


# instance fields
.field private g:F

.field private h:F

.field private i:F

.field private j:F

.field private k:F

.field private l:F

.field private m:I

.field private n:F

.field private o:Z

.field private p:F
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation
.end field

.field private final q:Landroid/graphics/RectF;

.field private final r:Landroid/util/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Pair<",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">.b;",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">.b;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)V
    .locals 2
    .param p1    # Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/k;-><init>(Lcom/google/android/material/progressindicator/c;)V

    .line 4
    new-instance p1, Landroid/graphics/RectF;

    .line 6
    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/google/android/material/progressindicator/d;->q:Landroid/graphics/RectF;

    .line 11
    new-instance p1, Landroid/util/Pair;

    .line 13
    new-instance v0, Lcom/google/android/material/progressindicator/k$b;

    .line 15
    invoke-direct {v0, p0}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;)V

    .line 18
    new-instance v1, Lcom/google/android/material/progressindicator/k$b;

    .line 20
    invoke-direct {v1, p0}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;)V

    .line 23
    invoke-direct {p1, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    iput-object p1, p0, Lcom/google/android/material/progressindicator/d;->r:Landroid/util/Pair;

    .line 28
    return-void
.end method

.method private j(Landroid/graphics/Path;Lcom/google/android/material/progressindicator/k$b;Lcom/google/android/material/progressindicator/k$b;)V
    .locals 9
    .param p1    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/progressindicator/k$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/progressindicator/k$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Path;",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">.b;",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">.b;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/d;->k:F

    .line 3
    const/high16 v1, 0x40000000    # 2.0f

    .line 5
    div-float/2addr v0, v1

    .line 6
    const v1, 0x3ef5c28f    # 0.48f

    .line 9
    mul-float/2addr v0, v1

    .line 10
    new-instance v1, Lcom/google/android/material/progressindicator/k$b;

    .line 12
    invoke-direct {v1, p0, p2}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;Lcom/google/android/material/progressindicator/k$b;)V

    .line 15
    new-instance p2, Lcom/google/android/material/progressindicator/k$b;

    .line 17
    invoke-direct {p2, p0, p3}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;Lcom/google/android/material/progressindicator/k$b;)V

    .line 20
    invoke-virtual {v1, v0}, Lcom/google/android/material/progressindicator/k$b;->c(F)V

    .line 23
    neg-float v0, v0

    .line 24
    invoke-virtual {p2, v0}, Lcom/google/android/material/progressindicator/k$b;->c(F)V

    .line 27
    iget-object v0, v1, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 29
    const/4 v1, 0x0

    .line 30
    aget v3, v0, v1

    .line 32
    const/4 v2, 0x1

    .line 33
    aget v4, v0, v2

    .line 35
    iget-object p2, p2, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 37
    aget v5, p2, v1

    .line 39
    aget v6, p2, v2

    .line 41
    iget-object p2, p3, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 43
    aget v7, p2, v1

    .line 45
    aget v8, p2, v2

    .line 47
    move-object v2, p1

    .line 48
    invoke-virtual/range {v2 .. v8}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 51
    return-void
.end method

.method private k(Landroid/graphics/PathMeasure;Landroid/graphics/Path;Landroid/util/Pair;FFFF)V
    .locals 5
    .param p1    # Landroid/graphics/PathMeasure;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/util/Pair;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/PathMeasure;",
            "Landroid/graphics/Path;",
            "Landroid/util/Pair<",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">.b;",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">.b;>;FFFF)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/d;->i:F

    .line 3
    mul-float/2addr v0, p6

    .line 4
    iget-boolean p6, p0, Lcom/google/android/material/progressindicator/d;->o:Z

    .line 6
    if-eqz p6, :cond_0

    .line 8
    iget-object p6, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 10
    check-cast p6, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 12
    iget p6, p6, Lcom/google/android/material/progressindicator/c;->j:I

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p6, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 17
    check-cast p6, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 19
    iget p6, p6, Lcom/google/android/material/progressindicator/c;->k:I

    .line 21
    :goto_0
    iget v1, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 23
    iget v2, p0, Lcom/google/android/material/progressindicator/d;->n:F

    .line 25
    cmpl-float v2, v1, v2

    .line 27
    if-nez v2, :cond_1

    .line 29
    iget-object v2, p0, Lcom/google/android/material/progressindicator/k;->d:Landroid/graphics/PathMeasure;

    .line 31
    if-ne p1, v2, :cond_2

    .line 33
    iget v2, p0, Lcom/google/android/material/progressindicator/d;->l:F

    .line 35
    cmpl-float v2, v0, v2

    .line 37
    if-nez v2, :cond_1

    .line 39
    iget v2, p0, Lcom/google/android/material/progressindicator/d;->m:I

    .line 41
    if-eq p6, v2, :cond_2

    .line 43
    :cond_1
    iput v0, p0, Lcom/google/android/material/progressindicator/d;->l:F

    .line 45
    iput p6, p0, Lcom/google/android/material/progressindicator/d;->m:I

    .line 47
    iput v1, p0, Lcom/google/android/material/progressindicator/d;->n:F

    .line 49
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/d;->g()V

    .line 52
    :cond_2
    invoke-virtual {p2}, Landroid/graphics/Path;->rewind()V

    .line 55
    const/4 p6, 0x0

    .line 56
    const/high16 v0, 0x3f800000    # 1.0f

    .line 58
    invoke-static {p5, p6, v0}, Lo1/a;->d(FFF)F

    .line 61
    move-result p5

    .line 62
    iget-object v1, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 64
    check-cast v1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 66
    iget-boolean v2, p0, Lcom/google/android/material/progressindicator/d;->o:Z

    .line 68
    invoke-virtual {v1, v2}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_3

    .line 74
    iget v1, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 76
    float-to-double v1, v1

    .line 77
    const-wide v3, 0x401921fb54442d18L    # 6.283185307179586

    .line 82
    mul-double/2addr v1, v3

    .line 83
    iget v3, p0, Lcom/google/android/material/progressindicator/d;->k:F

    .line 85
    float-to-double v3, v3

    .line 86
    div-double/2addr v1, v3

    .line 87
    double-to-float v1, v1

    .line 88
    div-float/2addr p7, v1

    .line 89
    add-float/2addr p4, p7

    .line 90
    const/high16 v1, 0x43b40000    # 360.0f

    .line 92
    mul-float/2addr p7, v1

    .line 93
    sub-float/2addr p6, p7

    .line 94
    :cond_3
    rem-float/2addr p4, v0

    .line 95
    invoke-virtual {p1}, Landroid/graphics/PathMeasure;->getLength()F

    .line 98
    move-result p7

    .line 99
    mul-float/2addr p7, p4

    .line 100
    const/high16 v0, 0x40000000    # 2.0f

    .line 102
    div-float/2addr p7, v0

    .line 103
    add-float/2addr p4, p5

    .line 104
    invoke-virtual {p1}, Landroid/graphics/PathMeasure;->getLength()F

    .line 107
    move-result p5

    .line 108
    mul-float/2addr p5, p4

    .line 109
    div-float/2addr p5, v0

    .line 110
    const/4 p4, 0x1

    .line 111
    invoke-virtual {p1, p7, p5, p2, p4}, Landroid/graphics/PathMeasure;->getSegment(FFLandroid/graphics/Path;Z)Z

    .line 114
    iget-object p4, p3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 116
    check-cast p4, Lcom/google/android/material/progressindicator/k$b;

    .line 118
    invoke-virtual {p4}, Lcom/google/android/material/progressindicator/k$b;->d()V

    .line 121
    iget-object v0, p4, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 123
    iget-object v1, p4, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 125
    invoke-virtual {p1, p7, v0, v1}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 128
    iget-object p3, p3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 130
    check-cast p3, Lcom/google/android/material/progressindicator/k$b;

    .line 132
    invoke-virtual {p3}, Lcom/google/android/material/progressindicator/k$b;->d()V

    .line 135
    iget-object p7, p3, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 137
    iget-object v0, p3, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 139
    invoke-virtual {p1, p5, p7, v0}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 142
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 144
    invoke-virtual {p1}, Landroid/graphics/Matrix;->reset()V

    .line 147
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 149
    invoke-virtual {p1, p6}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 152
    invoke-virtual {p4, p6}, Lcom/google/android/material/progressindicator/k$b;->e(F)V

    .line 155
    invoke-virtual {p3, p6}, Lcom/google/android/material/progressindicator/k$b;->e(F)V

    .line 158
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 160
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 163
    return-void
.end method

.method private l(Landroid/graphics/PathMeasure;Landroid/graphics/Path;F)V
    .locals 10
    .param p1    # Landroid/graphics/PathMeasure;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Landroid/graphics/Path;->rewind()V

    .line 4
    invoke-virtual {p1}, Landroid/graphics/PathMeasure;->getLength()F

    .line 7
    move-result v0

    .line 8
    iget-boolean v1, p0, Lcom/google/android/material/progressindicator/d;->o:Z

    .line 10
    if-eqz v1, :cond_0

    .line 12
    iget-object v1, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 14
    check-cast v1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 16
    iget v1, v1, Lcom/google/android/material/progressindicator/c;->j:I

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 21
    check-cast v1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 23
    iget v1, v1, Lcom/google/android/material/progressindicator/c;->k:I

    .line 25
    :goto_0
    int-to-float v1, v1

    .line 26
    div-float v1, v0, v1

    .line 28
    const/high16 v2, 0x40000000    # 2.0f

    .line 30
    div-float/2addr v1, v2

    .line 31
    float-to-int v1, v1

    .line 32
    const/4 v3, 0x3

    .line 33
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 36
    move-result v1

    .line 37
    mul-int/lit8 v1, v1, 0x2

    .line 39
    int-to-float v3, v1

    .line 40
    div-float/2addr v0, v3

    .line 41
    iput v0, p0, Lcom/google/android/material/progressindicator/d;->k:F

    .line 43
    new-instance v0, Ljava/util/ArrayList;

    .line 45
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 48
    const/4 v3, 0x0

    .line 49
    move v4, v3

    .line 50
    :goto_1
    if-ge v4, v1, :cond_1

    .line 52
    new-instance v5, Lcom/google/android/material/progressindicator/k$b;

    .line 54
    invoke-direct {v5, p0}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;)V

    .line 57
    iget v6, p0, Lcom/google/android/material/progressindicator/d;->k:F

    .line 59
    int-to-float v7, v4

    .line 60
    mul-float/2addr v6, v7

    .line 61
    iget-object v8, v5, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 63
    iget-object v9, v5, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 65
    invoke-virtual {p1, v6, v8, v9}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 68
    new-instance v6, Lcom/google/android/material/progressindicator/k$b;

    .line 70
    invoke-direct {v6, p0}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;)V

    .line 73
    iget v8, p0, Lcom/google/android/material/progressindicator/d;->k:F

    .line 75
    mul-float/2addr v7, v8

    .line 76
    div-float/2addr v8, v2

    .line 77
    add-float/2addr v8, v7

    .line 78
    iget-object v7, v6, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 80
    iget-object v9, v6, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 82
    invoke-virtual {p1, v8, v7, v9}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 85
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 88
    mul-float v5, p3, v2

    .line 90
    invoke-virtual {v6, v5}, Lcom/google/android/material/progressindicator/k$b;->b(F)V

    .line 93
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    add-int/lit8 v4, v4, 0x1

    .line 98
    goto :goto_1

    .line 99
    :cond_1
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Lcom/google/android/material/progressindicator/k$b;

    .line 105
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Lcom/google/android/material/progressindicator/k$b;

    .line 114
    iget-object p3, p1, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 116
    aget v1, p3, v3

    .line 118
    const/4 v2, 0x1

    .line 119
    aget p3, p3, v2

    .line 121
    invoke-virtual {p2, v1, p3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 124
    :goto_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 127
    move-result p3

    .line 128
    if-ge v2, p3, :cond_2

    .line 130
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 133
    move-result-object p3

    .line 134
    check-cast p3, Lcom/google/android/material/progressindicator/k$b;

    .line 136
    invoke-direct {p0, p2, p1, p3}, Lcom/google/android/material/progressindicator/d;->j(Landroid/graphics/Path;Lcom/google/android/material/progressindicator/k$b;Lcom/google/android/material/progressindicator/k$b;)V

    .line 139
    add-int/lit8 v2, v2, 0x1

    .line 141
    move-object p1, p3

    .line 142
    goto :goto_2

    .line 143
    :cond_2
    return-void
.end method

.method private m(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIIIFFZ)V
    .locals 13
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param
    .param p7    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    cmpl-float v1, p4, p3

    .line 3
    const/high16 v2, 0x3f800000    # 1.0f

    .line 5
    if-ltz v1, :cond_0

    .line 7
    sub-float v1, p4, p3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    add-float v1, p4, v2

    .line 12
    sub-float v1, v1, p3

    .line 14
    :goto_0
    rem-float v3, p3, v2

    .line 16
    const/4 v8, 0x0

    .line 17
    cmpg-float v4, v3, v8

    .line 19
    if-gez v4, :cond_1

    .line 21
    add-float/2addr v3, v2

    .line 22
    :cond_1
    iget v4, p0, Lcom/google/android/material/progressindicator/d;->p:F

    .line 24
    cmpg-float v4, v4, v2

    .line 26
    if-gez v4, :cond_2

    .line 28
    add-float v11, v3, v1

    .line 30
    cmpl-float v4, v11, v2

    .line 32
    if-lez v4, :cond_2

    .line 34
    const/high16 v4, 0x3f800000    # 1.0f

    .line 36
    const/4 v7, 0x0

    .line 37
    move-object v0, p0

    .line 38
    move-object v1, p1

    .line 39
    move-object v2, p2

    .line 40
    move/from16 v5, p5

    .line 42
    move/from16 v6, p6

    .line 44
    move/from16 v8, p8

    .line 46
    move/from16 v9, p9

    .line 48
    move/from16 v10, p10

    .line 50
    invoke-direct/range {v0 .. v10}, Lcom/google/android/material/progressindicator/d;->m(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIIIFFZ)V

    .line 53
    const/high16 v3, 0x3f800000    # 1.0f

    .line 55
    const/4 v6, 0x0

    .line 56
    move/from16 v7, p7

    .line 58
    move v4, v11

    .line 59
    invoke-direct/range {v0 .. v10}, Lcom/google/android/material/progressindicator/d;->m(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIIIFFZ)V

    .line 62
    return-void

    .line 63
    :cond_2
    iget v5, p0, Lcom/google/android/material/progressindicator/d;->h:F

    .line 65
    iget v6, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 67
    div-float/2addr v5, v6

    .line 68
    float-to-double v5, v5

    .line 69
    invoke-static {v5, v6}, Ljava/lang/Math;->toDegrees(D)D

    .line 72
    move-result-wide v5

    .line 73
    double-to-float v5, v5

    .line 74
    const v6, 0x3f7d70a4    # 0.99f

    .line 77
    sub-float v6, v1, v6

    .line 79
    cmpl-float v7, v6, v8

    .line 81
    const/high16 v9, 0x40000000    # 2.0f

    .line 83
    if-ltz v7, :cond_3

    .line 85
    mul-float/2addr v6, v5

    .line 86
    const/high16 v7, 0x43340000    # 180.0f

    .line 88
    div-float/2addr v6, v7

    .line 89
    const v7, 0x3c23d70a    # 0.01f

    .line 92
    div-float/2addr v6, v7

    .line 93
    add-float/2addr v1, v6

    .line 94
    if-nez p10, :cond_3

    .line 96
    div-float/2addr v6, v9

    .line 97
    sub-float/2addr v3, v6

    .line 98
    :cond_3
    iget v6, p0, Lcom/google/android/material/progressindicator/d;->p:F

    .line 100
    sub-float v6, v2, v6

    .line 102
    invoke-static {v6, v2, v3}, Lp5/a;->g(FFF)F

    .line 105
    move-result v2

    .line 106
    iget v3, p0, Lcom/google/android/material/progressindicator/d;->p:F

    .line 108
    invoke-static {v8, v3, v1}, Lp5/a;->g(FFF)F

    .line 111
    move-result v1

    .line 112
    move/from16 v6, p6

    .line 114
    int-to-float v3, v6

    .line 115
    iget v6, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 117
    div-float/2addr v3, v6

    .line 118
    float-to-double v6, v3

    .line 119
    invoke-static {v6, v7}, Ljava/lang/Math;->toDegrees(D)D

    .line 122
    move-result-wide v6

    .line 123
    double-to-float v3, v6

    .line 124
    move/from16 v7, p7

    .line 126
    int-to-float v6, v7

    .line 127
    iget v7, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 129
    div-float/2addr v6, v7

    .line 130
    float-to-double v6, v6

    .line 131
    invoke-static {v6, v7}, Ljava/lang/Math;->toDegrees(D)D

    .line 134
    move-result-wide v6

    .line 135
    double-to-float v6, v6

    .line 136
    const/high16 v7, 0x43b40000    # 360.0f

    .line 138
    mul-float/2addr v1, v7

    .line 139
    sub-float/2addr v1, v3

    .line 140
    sub-float/2addr v1, v6

    .line 141
    mul-float/2addr v2, v7

    .line 142
    add-float/2addr v2, v3

    .line 143
    cmpg-float v3, v1, v8

    .line 145
    if-gtz v3, :cond_4

    .line 147
    goto/16 :goto_5

    .line 149
    :cond_4
    iget-object v3, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 151
    check-cast v3, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 153
    iget-boolean v6, p0, Lcom/google/android/material/progressindicator/d;->o:Z

    .line 155
    invoke-virtual {v3, v6}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 158
    move-result v3

    .line 159
    const/4 v6, 0x1

    .line 160
    if-eqz v3, :cond_5

    .line 162
    if-eqz p10, :cond_5

    .line 164
    cmpl-float v3, p8, v8

    .line 166
    if-lez v3, :cond_5

    .line 168
    move v3, v6

    .line 169
    goto :goto_1

    .line 170
    :cond_5
    const/4 v3, 0x0

    .line 171
    :goto_1
    invoke-virtual {p2, v6}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 174
    move/from16 v6, p5

    .line 176
    invoke-virtual {p2, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 179
    iget v6, p0, Lcom/google/android/material/progressindicator/d;->g:F

    .line 181
    invoke-virtual {p2, v6}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 184
    iget v6, p0, Lcom/google/android/material/progressindicator/d;->h:F

    .line 186
    mul-float/2addr v6, v9

    .line 187
    mul-float v10, v5, v9

    .line 189
    cmpg-float v11, v1, v10

    .line 191
    const/high16 v12, 0x42b40000    # 90.0f

    .line 193
    if-gez v11, :cond_9

    .line 195
    div-float/2addr v1, v10

    .line 196
    mul-float/2addr v5, v1

    .line 197
    add-float/2addr v5, v2

    .line 198
    new-instance v2, Lcom/google/android/material/progressindicator/k$b;

    .line 200
    invoke-direct {v2, p0}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;)V

    .line 203
    if-nez v3, :cond_6

    .line 205
    add-float/2addr v5, v12

    .line 206
    invoke-virtual {v2, v5}, Lcom/google/android/material/progressindicator/k$b;->e(F)V

    .line 209
    iget v3, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 211
    neg-float v3, v3

    .line 212
    invoke-virtual {v2, v3}, Lcom/google/android/material/progressindicator/k$b;->b(F)V

    .line 215
    goto :goto_2

    .line 216
    :cond_6
    div-float/2addr v5, v7

    .line 217
    iget-object v3, p0, Lcom/google/android/material/progressindicator/k;->d:Landroid/graphics/PathMeasure;

    .line 219
    invoke-virtual {v3}, Landroid/graphics/PathMeasure;->getLength()F

    .line 222
    move-result v3

    .line 223
    mul-float/2addr v3, v5

    .line 224
    div-float/2addr v3, v9

    .line 225
    iget v5, p0, Lcom/google/android/material/progressindicator/d;->i:F

    .line 227
    mul-float v5, v5, p8

    .line 229
    iget v7, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 231
    iget v8, p0, Lcom/google/android/material/progressindicator/d;->n:F

    .line 233
    cmpl-float v8, v7, v8

    .line 235
    if-nez v8, :cond_7

    .line 237
    iget v8, p0, Lcom/google/android/material/progressindicator/d;->l:F

    .line 239
    cmpl-float v8, v5, v8

    .line 241
    if-eqz v8, :cond_8

    .line 243
    :cond_7
    iput v5, p0, Lcom/google/android/material/progressindicator/d;->l:F

    .line 245
    iput v7, p0, Lcom/google/android/material/progressindicator/d;->n:F

    .line 247
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/d;->g()V

    .line 250
    :cond_8
    iget-object v5, p0, Lcom/google/android/material/progressindicator/k;->d:Landroid/graphics/PathMeasure;

    .line 252
    iget-object v7, v2, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 254
    iget-object v8, v2, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 256
    invoke-virtual {v5, v3, v7, v8}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 259
    :goto_2
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 261
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 264
    iget v3, p0, Lcom/google/android/material/progressindicator/d;->g:F

    .line 266
    move-object/from16 p3, p0

    .line 268
    move-object/from16 p4, p1

    .line 270
    move-object/from16 p5, p2

    .line 272
    move/from16 p9, v1

    .line 274
    move-object/from16 p6, v2

    .line 276
    move/from16 p8, v3

    .line 278
    move/from16 p7, v6

    .line 280
    invoke-direct/range {p3 .. p9}, Lcom/google/android/material/progressindicator/d;->o(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFF)V

    .line 283
    return-void

    .line 284
    :cond_9
    move v9, v6

    .line 285
    sget-object v6, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 287
    invoke-virtual {p2, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 290
    iget-object v6, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 292
    check-cast v6, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 294
    invoke-virtual {v6}, Lcom/google/android/material/progressindicator/c;->g()Z

    .line 297
    move-result v6

    .line 298
    if-eqz v6, :cond_a

    .line 300
    sget-object v6, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 302
    goto :goto_3

    .line 303
    :cond_a
    sget-object v6, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    .line 305
    :goto_3
    invoke-virtual {p2, v6}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 308
    add-float/2addr v2, v5

    .line 309
    sub-float/2addr v1, v10

    .line 310
    iget-object v5, p0, Lcom/google/android/material/progressindicator/d;->r:Landroid/util/Pair;

    .line 312
    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 314
    check-cast v5, Lcom/google/android/material/progressindicator/k$b;

    .line 316
    invoke-virtual {v5}, Lcom/google/android/material/progressindicator/k$b;->d()V

    .line 319
    iget-object v5, p0, Lcom/google/android/material/progressindicator/d;->r:Landroid/util/Pair;

    .line 321
    iget-object v5, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 323
    check-cast v5, Lcom/google/android/material/progressindicator/k$b;

    .line 325
    invoke-virtual {v5}, Lcom/google/android/material/progressindicator/k$b;->d()V

    .line 328
    if-nez v3, :cond_b

    .line 330
    iget-object v3, p0, Lcom/google/android/material/progressindicator/d;->r:Landroid/util/Pair;

    .line 332
    iget-object v3, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 334
    check-cast v3, Lcom/google/android/material/progressindicator/k$b;

    .line 336
    add-float v5, v2, v12

    .line 338
    invoke-virtual {v3, v5}, Lcom/google/android/material/progressindicator/k$b;->e(F)V

    .line 341
    iget-object v3, p0, Lcom/google/android/material/progressindicator/d;->r:Landroid/util/Pair;

    .line 343
    iget-object v3, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 345
    check-cast v3, Lcom/google/android/material/progressindicator/k$b;

    .line 347
    iget v5, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 349
    neg-float v5, v5

    .line 350
    invoke-virtual {v3, v5}, Lcom/google/android/material/progressindicator/k$b;->b(F)V

    .line 353
    iget-object v3, p0, Lcom/google/android/material/progressindicator/d;->r:Landroid/util/Pair;

    .line 355
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 357
    check-cast v3, Lcom/google/android/material/progressindicator/k$b;

    .line 359
    add-float v5, v2, v1

    .line 361
    add-float/2addr v5, v12

    .line 362
    invoke-virtual {v3, v5}, Lcom/google/android/material/progressindicator/k$b;->e(F)V

    .line 365
    iget-object v3, p0, Lcom/google/android/material/progressindicator/d;->r:Landroid/util/Pair;

    .line 367
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 369
    check-cast v3, Lcom/google/android/material/progressindicator/k$b;

    .line 371
    iget v5, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 373
    neg-float v5, v5

    .line 374
    invoke-virtual {v3, v5}, Lcom/google/android/material/progressindicator/k$b;->b(F)V

    .line 377
    iget-object v3, p0, Lcom/google/android/material/progressindicator/d;->q:Landroid/graphics/RectF;

    .line 379
    iget v5, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 381
    neg-float v6, v5

    .line 382
    invoke-virtual {v3, v6, v6, v5, v5}, Landroid/graphics/RectF;->set(FFFF)V

    .line 385
    iget-object v3, p0, Lcom/google/android/material/progressindicator/d;->q:Landroid/graphics/RectF;

    .line 387
    const/4 v5, 0x0

    .line 388
    move-object/from16 p3, p1

    .line 390
    move-object/from16 p8, p2

    .line 392
    move/from16 p6, v1

    .line 394
    move/from16 p5, v2

    .line 396
    move-object/from16 p4, v3

    .line 398
    move/from16 p7, v5

    .line 400
    invoke-virtual/range {p3 .. p8}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 403
    goto :goto_4

    .line 404
    :cond_b
    iget-object v3, p0, Lcom/google/android/material/progressindicator/k;->d:Landroid/graphics/PathMeasure;

    .line 406
    move v4, v2

    .line 407
    iget-object v2, p0, Lcom/google/android/material/progressindicator/k;->c:Landroid/graphics/Path;

    .line 409
    move v5, v1

    .line 410
    move-object v1, v3

    .line 411
    iget-object v3, p0, Lcom/google/android/material/progressindicator/d;->r:Landroid/util/Pair;

    .line 413
    div-float/2addr v4, v7

    .line 414
    div-float/2addr v5, v7

    .line 415
    move-object v0, p0

    .line 416
    move/from16 v6, p8

    .line 418
    move/from16 v7, p9

    .line 420
    invoke-direct/range {v0 .. v7}, Lcom/google/android/material/progressindicator/d;->k(Landroid/graphics/PathMeasure;Landroid/graphics/Path;Landroid/util/Pair;FFFF)V

    .line 423
    iget-object v1, p0, Lcom/google/android/material/progressindicator/k;->c:Landroid/graphics/Path;

    .line 425
    invoke-virtual {p1, v1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 428
    :goto_4
    iget-object v1, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 430
    check-cast v1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 432
    invoke-virtual {v1}, Lcom/google/android/material/progressindicator/c;->g()Z

    .line 435
    move-result v1

    .line 436
    if-nez v1, :cond_c

    .line 438
    iget v1, p0, Lcom/google/android/material/progressindicator/d;->h:F

    .line 440
    cmpl-float v1, v1, v8

    .line 442
    if-lez v1, :cond_c

    .line 444
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 446
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 449
    iget-object v1, p0, Lcom/google/android/material/progressindicator/d;->r:Landroid/util/Pair;

    .line 451
    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 453
    check-cast v1, Lcom/google/android/material/progressindicator/k$b;

    .line 455
    iget v3, p0, Lcom/google/android/material/progressindicator/d;->g:F

    .line 457
    move-object/from16 p3, p0

    .line 459
    move-object/from16 p4, p1

    .line 461
    move-object/from16 p5, p2

    .line 463
    move-object/from16 p6, v1

    .line 465
    move/from16 p8, v3

    .line 467
    move/from16 p7, v9

    .line 469
    invoke-direct/range {p3 .. p8}, Lcom/google/android/material/progressindicator/d;->n(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FF)V

    .line 472
    iget-object v1, p0, Lcom/google/android/material/progressindicator/d;->r:Landroid/util/Pair;

    .line 474
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 476
    check-cast v1, Lcom/google/android/material/progressindicator/k$b;

    .line 478
    iget v2, p0, Lcom/google/android/material/progressindicator/d;->g:F

    .line 480
    move-object/from16 p6, v1

    .line 482
    move/from16 p8, v2

    .line 484
    invoke-direct/range {p3 .. p8}, Lcom/google/android/material/progressindicator/d;->n(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FF)V

    .line 487
    :cond_c
    :goto_5
    return-void
.end method

.method private n(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FF)V
    .locals 7
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/progressindicator/k$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">.b;FF)V"
        }
    .end annotation

    .prologue
    .line 1
    const/high16 v6, 0x3f800000    # 1.0f

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move v4, p4

    .line 8
    move v5, p5

    .line 9
    invoke-direct/range {v0 .. v6}, Lcom/google/android/material/progressindicator/d;->o(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFF)V

    .line 12
    return-void
.end method

.method private o(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFF)V
    .locals 5
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/progressindicator/k$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">.b;FFF)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/d;->g:F

    .line 3
    invoke-static {p5, v0}, Ljava/lang/Math;->min(FF)F

    .line 6
    move-result p5

    .line 7
    iget v0, p0, Lcom/google/android/material/progressindicator/d;->h:F

    .line 9
    mul-float/2addr v0, p5

    .line 10
    iget v1, p0, Lcom/google/android/material/progressindicator/d;->g:F

    .line 12
    div-float/2addr v0, v1

    .line 13
    const/high16 v1, 0x40000000    # 2.0f

    .line 15
    div-float v2, p4, v1

    .line 17
    invoke-static {v2, v0}, Ljava/lang/Math;->min(FF)F

    .line 20
    move-result v0

    .line 21
    new-instance v3, Landroid/graphics/RectF;

    .line 23
    neg-float p4, p4

    .line 24
    div-float/2addr p4, v1

    .line 25
    neg-float v4, p5

    .line 26
    div-float/2addr v4, v1

    .line 27
    div-float/2addr p5, v1

    .line 28
    invoke-direct {v3, p4, v4, v2, p5}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 31
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 34
    iget-object p4, p3, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 36
    const/4 p5, 0x0

    .line 37
    aget p5, p4, p5

    .line 39
    const/4 v1, 0x1

    .line 40
    aget p4, p4, v1

    .line 42
    invoke-virtual {p1, p5, p4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 45
    iget-object p3, p3, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 47
    invoke-virtual {p0, p3}, Lcom/google/android/material/progressindicator/k;->i([F)F

    .line 50
    move-result p3

    .line 51
    invoke-virtual {p1, p3}, Landroid/graphics/Canvas;->rotate(F)V

    .line 54
    invoke-virtual {p1, p6, p6}, Landroid/graphics/Canvas;->scale(FF)V

    .line 57
    invoke-virtual {p1, v3, v0, v0, p2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 60
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 63
    return-void
.end method

.method private p()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 6
    iget v1, v1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;->r:I

    .line 8
    check-cast v0, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 10
    iget v0, v0, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;->s:I

    .line 12
    mul-int/lit8 v0, v0, 0x2

    .line 14
    add-int/2addr v0, v1

    .line 15
    return v0
.end method


# virtual methods
.method a(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V
    .locals 7
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/d;->p()I

    .line 9
    move-result v1

    .line 10
    int-to-float v1, v1

    .line 11
    div-float/2addr v0, v1

    .line 12
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 15
    move-result v1

    .line 16
    int-to-float v1, v1

    .line 17
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/d;->p()I

    .line 20
    move-result v2

    .line 21
    int-to-float v2, v2

    .line 22
    div-float/2addr v1, v2

    .line 23
    iget-object v2, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 25
    check-cast v2, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 27
    iget v3, v2, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;->r:I

    .line 29
    int-to-float v3, v3

    .line 30
    const/high16 v4, 0x40000000    # 2.0f

    .line 32
    div-float/2addr v3, v4

    .line 33
    iget v2, v2, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;->s:I

    .line 35
    int-to-float v2, v2

    .line 36
    add-float/2addr v3, v2

    .line 37
    mul-float v2, v3, v0

    .line 39
    mul-float v5, v3, v1

    .line 41
    iget v6, p2, Landroid/graphics/Rect;->left:I

    .line 43
    int-to-float v6, v6

    .line 44
    add-float/2addr v2, v6

    .line 45
    iget p2, p2, Landroid/graphics/Rect;->top:I

    .line 47
    int-to-float p2, p2

    .line 48
    add-float/2addr v5, p2

    .line 49
    invoke-virtual {p1, v2, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 52
    const/high16 p2, -0x3d4c0000    # -90.0f

    .line 54
    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->rotate(F)V

    .line 57
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->scale(FF)V

    .line 60
    iget-object p2, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 62
    check-cast p2, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 64
    iget p2, p2, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;->t:I

    .line 66
    const/high16 v0, 0x3f800000    # 1.0f

    .line 68
    if-eqz p2, :cond_0

    .line 70
    const/high16 p2, -0x40800000    # -1.0f

    .line 72
    invoke-virtual {p1, v0, p2}, Landroid/graphics/Canvas;->scale(FF)V

    .line 75
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 77
    const/16 v1, 0x1d

    .line 79
    if-ne p2, v1, :cond_0

    .line 81
    const p2, 0x3dcccccd    # 0.1f

    .line 84
    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->rotate(F)V

    .line 87
    :cond_0
    neg-float p2, v3

    .line 88
    invoke-virtual {p1, p2, p2, v3, v3}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 91
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 93
    check-cast p1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 95
    iget p2, p1, Lcom/google/android/material/progressindicator/c;->a:I

    .line 97
    int-to-float v1, p2

    .line 98
    mul-float/2addr v1, p3

    .line 99
    iput v1, p0, Lcom/google/android/material/progressindicator/d;->g:F

    .line 101
    const/4 v1, 0x2

    .line 102
    div-int/2addr p2, v1

    .line 103
    invoke-virtual {p1}, Lcom/google/android/material/progressindicator/c;->a()I

    .line 106
    move-result p1

    .line 107
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    .line 110
    move-result p1

    .line 111
    int-to-float p1, p1

    .line 112
    mul-float/2addr p1, p3

    .line 113
    iput p1, p0, Lcom/google/android/material/progressindicator/d;->h:F

    .line 115
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 117
    check-cast p1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 119
    iget p2, p1, Lcom/google/android/material/progressindicator/c;->l:I

    .line 121
    int-to-float p2, p2

    .line 122
    mul-float/2addr p2, p3

    .line 123
    iput p2, p0, Lcom/google/android/material/progressindicator/d;->i:F

    .line 125
    iget p2, p1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;->r:I

    .line 127
    iget v2, p1, Lcom/google/android/material/progressindicator/c;->a:I

    .line 129
    sub-int/2addr p2, v2

    .line 130
    int-to-float p2, p2

    .line 131
    div-float/2addr p2, v4

    .line 132
    iput p2, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 134
    if-nez p4, :cond_1

    .line 136
    if-eqz p5, :cond_7

    .line 138
    :cond_1
    sub-float v3, v0, p3

    .line 140
    int-to-float v2, v2

    .line 141
    mul-float/2addr v3, v2

    .line 142
    div-float/2addr v3, v4

    .line 143
    if-eqz p4, :cond_2

    .line 145
    iget v2, p1, Lcom/google/android/material/progressindicator/c;->g:I

    .line 147
    if-eq v2, v1, :cond_3

    .line 149
    :cond_2
    const/4 v2, 0x1

    .line 150
    if-eqz p5, :cond_4

    .line 152
    iget v4, p1, Lcom/google/android/material/progressindicator/c;->h:I

    .line 154
    if-ne v4, v2, :cond_4

    .line 156
    :cond_3
    add-float/2addr p2, v3

    .line 157
    iput p2, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 159
    goto :goto_0

    .line 160
    :cond_4
    if-eqz p4, :cond_5

    .line 162
    iget p4, p1, Lcom/google/android/material/progressindicator/c;->g:I

    .line 164
    if-eq p4, v2, :cond_6

    .line 166
    :cond_5
    if-eqz p5, :cond_7

    .line 168
    iget p4, p1, Lcom/google/android/material/progressindicator/c;->h:I

    .line 170
    if-ne p4, v1, :cond_7

    .line 172
    :cond_6
    sub-float/2addr p2, v3

    .line 173
    iput p2, p0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 175
    :cond_7
    :goto_0
    if-eqz p5, :cond_8

    .line 177
    iget p1, p1, Lcom/google/android/material/progressindicator/c;->h:I

    .line 179
    const/4 p2, 0x3

    .line 180
    if-ne p1, p2, :cond_8

    .line 182
    iput p3, p0, Lcom/google/android/material/progressindicator/d;->p:F

    .line 184
    return-void

    .line 185
    :cond_8
    iput v0, p0, Lcom/google/android/material/progressindicator/d;->p:F

    .line 187
    return-void
.end method

.method b(Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V
    .locals 0
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method c(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$a;I)V
    .locals 13
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/progressindicator/k$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    iget v1, v0, Lcom/google/android/material/progressindicator/k$a;->c:I

    .line 5
    move/from16 v2, p4

    .line 7
    invoke-static {v1, v2}, Lcom/google/android/material/color/u;->a(II)I

    .line 10
    move-result v7

    .line 11
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 14
    iget v1, v0, Lcom/google/android/material/progressindicator/k$a;->g:F

    .line 16
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->rotate(F)V

    .line 19
    iget-boolean v1, v0, Lcom/google/android/material/progressindicator/k$a;->h:Z

    .line 21
    iput-boolean v1, p0, Lcom/google/android/material/progressindicator/d;->o:Z

    .line 23
    iget v5, v0, Lcom/google/android/material/progressindicator/k$a;->a:F

    .line 25
    iget v6, v0, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 27
    iget v8, v0, Lcom/google/android/material/progressindicator/k$a;->d:I

    .line 29
    iget v10, v0, Lcom/google/android/material/progressindicator/k$a;->e:F

    .line 31
    iget v11, v0, Lcom/google/android/material/progressindicator/k$a;->f:F

    .line 33
    const/4 v12, 0x1

    .line 34
    move v9, v8

    .line 35
    move-object v2, p0

    .line 36
    move-object v3, p1

    .line 37
    move-object v4, p2

    .line 38
    invoke-direct/range {v2 .. v12}, Lcom/google/android/material/progressindicator/d;->m(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIIIFFZ)V

    .line 41
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 44
    return-void
.end method

.method d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V
    .locals 11
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static/range {p5 .. p6}, Lcom/google/android/material/color/u;->a(II)I

    .line 4
    move-result v5

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/google/android/material/progressindicator/d;->o:Z

    .line 8
    const/4 v9, 0x0

    .line 9
    const/4 v10, 0x0

    .line 10
    const/4 v8, 0x0

    .line 11
    move/from16 v7, p7

    .line 13
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    move-object v2, p2

    .line 16
    move v3, p3

    .line 17
    move v4, p4

    .line 18
    move/from16 v6, p7

    .line 20
    invoke-direct/range {v0 .. v10}, Lcom/google/android/material/progressindicator/d;->m(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIIIFFZ)V

    .line 23
    return-void
.end method

.method e()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/d;->p()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method f()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/d;->p()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method g()V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 5
    invoke-virtual {v1}, Landroid/graphics/Path;->rewind()V

    .line 8
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 10
    const/high16 v2, 0x3f800000    # 1.0f

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 16
    const/4 v1, 0x0

    .line 17
    move v2, v1

    .line 18
    :goto_0
    const/4 v3, 0x2

    .line 19
    if-ge v2, v3, :cond_0

    .line 21
    iget-object v4, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 23
    const v7, 0x3f0d6289

    .line 26
    const/high16 v8, 0x3f800000    # 1.0f

    .line 28
    const/high16 v5, 0x3f800000    # 1.0f

    .line 30
    const v6, 0x3f0d6289

    .line 33
    const/4 v9, 0x0

    .line 34
    const/high16 v10, 0x3f800000    # 1.0f

    .line 36
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 39
    iget-object v11, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 41
    const/high16 v14, -0x40800000    # -1.0f

    .line 43
    const v15, 0x3f0d6289

    .line 46
    const v12, -0x40f29d77

    .line 49
    const/high16 v13, 0x3f800000    # 1.0f

    .line 51
    const/high16 v16, -0x40800000    # -1.0f

    .line 53
    const/16 v17, 0x0

    .line 55
    invoke-virtual/range {v11 .. v17}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 58
    iget-object v3, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 60
    const v6, -0x40f29d77

    .line 63
    const/high16 v7, -0x40800000    # -1.0f

    .line 65
    const/high16 v4, -0x40800000    # -1.0f

    .line 67
    const v5, -0x40f29d77

    .line 70
    const/4 v8, 0x0

    .line 71
    const/high16 v9, -0x40800000    # -1.0f

    .line 73
    invoke-virtual/range {v3 .. v9}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 76
    iget-object v10, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 78
    const v14, -0x40f29d77

    .line 81
    const v11, 0x3f0d6289

    .line 84
    const/high16 v12, -0x40800000    # -1.0f

    .line 86
    const/high16 v15, 0x3f800000    # 1.0f

    .line 88
    const/16 v16, 0x0

    .line 90
    invoke-virtual/range {v10 .. v16}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 95
    goto :goto_0

    .line 96
    :cond_0
    iget-object v2, v0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 98
    invoke-virtual {v2}, Landroid/graphics/Matrix;->reset()V

    .line 101
    iget-object v2, v0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 103
    iget v3, v0, Lcom/google/android/material/progressindicator/d;->j:F

    .line 105
    invoke-virtual {v2, v3, v3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 108
    iget-object v2, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 110
    iget-object v3, v0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 112
    invoke-virtual {v2, v3}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 115
    iget-object v2, v0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 117
    check-cast v2, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 119
    iget-boolean v3, v0, Lcom/google/android/material/progressindicator/d;->o:Z

    .line 121
    invoke-virtual {v2, v3}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_1

    .line 127
    iget-object v2, v0, Lcom/google/android/material/progressindicator/k;->d:Landroid/graphics/PathMeasure;

    .line 129
    iget-object v3, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 131
    invoke-virtual {v2, v3, v1}, Landroid/graphics/PathMeasure;->setPath(Landroid/graphics/Path;Z)V

    .line 134
    iget-object v2, v0, Lcom/google/android/material/progressindicator/k;->d:Landroid/graphics/PathMeasure;

    .line 136
    iget-object v3, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 138
    iget v4, v0, Lcom/google/android/material/progressindicator/d;->l:F

    .line 140
    invoke-direct {v0, v2, v3, v4}, Lcom/google/android/material/progressindicator/d;->l(Landroid/graphics/PathMeasure;Landroid/graphics/Path;F)V

    .line 143
    :cond_1
    iget-object v2, v0, Lcom/google/android/material/progressindicator/k;->d:Landroid/graphics/PathMeasure;

    .line 145
    iget-object v3, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 147
    invoke-virtual {v2, v3, v1}, Landroid/graphics/PathMeasure;->setPath(Landroid/graphics/Path;Z)V

    .line 150
    return-void
.end method

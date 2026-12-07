.class Lcom/google/android/material/loadingindicator/c;
.super Ljava/lang/Object;
.source "LoadingIndicatorDrawingDelegate.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/loadingindicator/c$a;
    }
.end annotation


# static fields
.field private static final d:[Landroidx/graphics/shapes/x;

.field private static final e:[Landroidx/graphics/shapes/n;


# instance fields
.field a:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field final b:Landroid/graphics/Path;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field final c:Landroid/graphics/Matrix;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/shape/m;->E:Landroidx/graphics/shapes/x;

    .line 3
    new-instance v1, Landroid/graphics/RectF;

    .line 5
    const/high16 v2, -0x40800000    # -1.0f

    .line 7
    const/high16 v3, 0x3f800000    # 1.0f

    .line 9
    invoke-direct {v1, v2, v2, v3, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 12
    const/4 v4, 0x1

    .line 13
    invoke-static {v0, v4, v1}, Lcom/google/android/material/shape/m;->S(Landroidx/graphics/shapes/x;ZLandroid/graphics/RectF;)Landroidx/graphics/shapes/x;

    .line 16
    move-result-object v5

    .line 17
    sget-object v0, Lcom/google/android/material/shape/m;->y:Landroidx/graphics/shapes/x;

    .line 19
    new-instance v1, Landroid/graphics/RectF;

    .line 21
    invoke-direct {v1, v2, v2, v3, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 24
    invoke-static {v0, v4, v1}, Lcom/google/android/material/shape/m;->S(Landroidx/graphics/shapes/x;ZLandroid/graphics/RectF;)Landroidx/graphics/shapes/x;

    .line 27
    move-result-object v6

    .line 28
    sget-object v0, Lcom/google/android/material/shape/m;->r:Landroidx/graphics/shapes/x;

    .line 30
    new-instance v1, Landroid/graphics/RectF;

    .line 32
    invoke-direct {v1, v2, v2, v3, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 35
    invoke-static {v0, v4, v1}, Lcom/google/android/material/shape/m;->S(Landroidx/graphics/shapes/x;ZLandroid/graphics/RectF;)Landroidx/graphics/shapes/x;

    .line 38
    move-result-object v7

    .line 39
    sget-object v0, Lcom/google/android/material/shape/m;->n:Landroidx/graphics/shapes/x;

    .line 41
    new-instance v1, Landroid/graphics/RectF;

    .line 43
    invoke-direct {v1, v2, v2, v3, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 46
    invoke-static {v0, v4, v1}, Lcom/google/android/material/shape/m;->S(Landroidx/graphics/shapes/x;ZLandroid/graphics/RectF;)Landroidx/graphics/shapes/x;

    .line 49
    move-result-object v8

    .line 50
    sget-object v0, Lcom/google/android/material/shape/m;->t:Landroidx/graphics/shapes/x;

    .line 52
    new-instance v1, Landroid/graphics/RectF;

    .line 54
    invoke-direct {v1, v2, v2, v3, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 57
    invoke-static {v0, v4, v1}, Lcom/google/android/material/shape/m;->S(Landroidx/graphics/shapes/x;ZLandroid/graphics/RectF;)Landroidx/graphics/shapes/x;

    .line 60
    move-result-object v9

    .line 61
    sget-object v0, Lcom/google/android/material/shape/m;->v:Landroidx/graphics/shapes/x;

    .line 63
    new-instance v1, Landroid/graphics/RectF;

    .line 65
    invoke-direct {v1, v2, v2, v3, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 68
    invoke-static {v0, v4, v1}, Lcom/google/android/material/shape/m;->S(Landroidx/graphics/shapes/x;ZLandroid/graphics/RectF;)Landroidx/graphics/shapes/x;

    .line 71
    move-result-object v10

    .line 72
    sget-object v0, Lcom/google/android/material/shape/m;->m:Landroidx/graphics/shapes/x;

    .line 74
    new-instance v1, Landroid/graphics/RectF;

    .line 76
    invoke-direct {v1, v2, v2, v3, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 79
    invoke-static {v0, v4, v1}, Lcom/google/android/material/shape/m;->S(Landroidx/graphics/shapes/x;ZLandroid/graphics/RectF;)Landroidx/graphics/shapes/x;

    .line 82
    move-result-object v11

    .line 83
    filled-new-array/range {v5 .. v11}, [Landroidx/graphics/shapes/x;

    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lcom/google/android/material/loadingindicator/c;->d:[Landroidx/graphics/shapes/x;

    .line 89
    array-length v0, v0

    .line 90
    new-array v0, v0, [Landroidx/graphics/shapes/n;

    .line 92
    sput-object v0, Lcom/google/android/material/loadingindicator/c;->e:[Landroidx/graphics/shapes/n;

    .line 94
    const/4 v0, 0x0

    .line 95
    :goto_0
    sget-object v1, Lcom/google/android/material/loadingindicator/c;->d:[Landroidx/graphics/shapes/x;

    .line 97
    array-length v2, v1

    .line 98
    if-ge v0, v2, :cond_0

    .line 100
    sget-object v2, Lcom/google/android/material/loadingindicator/c;->e:[Landroidx/graphics/shapes/n;

    .line 102
    new-instance v3, Landroidx/graphics/shapes/n;

    .line 104
    aget-object v4, v1, v0

    .line 106
    add-int/lit8 v5, v0, 0x1

    .line 108
    array-length v6, v1

    .line 109
    rem-int v6, v5, v6

    .line 111
    aget-object v1, v1, v6

    .line 113
    invoke-direct {v3, v4, v1}, Landroidx/graphics/shapes/n;-><init>(Landroidx/graphics/shapes/x;Landroidx/graphics/shapes/x;)V

    .line 116
    aput-object v3, v2, v0

    .line 118
    move v0, v5

    .line 119
    goto :goto_0

    .line 120
    :cond_0
    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;)V
    .locals 1
    .param p1    # Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroid/graphics/Path;

    .line 6
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/loadingindicator/c;->b:Landroid/graphics/Path;

    .line 11
    new-instance v0, Landroid/graphics/Matrix;

    .line 13
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 16
    iput-object v0, p0, Lcom/google/android/material/loadingindicator/c;->c:Landroid/graphics/Matrix;

    .line 18
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/c;->a:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 20
    return-void
.end method


# virtual methods
.method a(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V
    .locals 4
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Landroid/graphics/Rect;->centerX()I

    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-virtual {p2}, Landroid/graphics/Rect;->centerY()I

    .line 9
    move-result v1

    .line 10
    int-to-float v1, v1

    .line 11
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 14
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/c;->a:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 16
    iget-boolean v0, v0, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->a:Z

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 23
    move-result v0

    .line 24
    int-to-float v0, v0

    .line 25
    invoke-virtual {p0}, Lcom/google/android/material/loadingindicator/c;->e()I

    .line 28
    move-result v1

    .line 29
    int-to-float v1, v1

    .line 30
    div-float/2addr v0, v1

    .line 31
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 34
    move-result p2

    .line 35
    int-to-float p2, p2

    .line 36
    invoke-virtual {p0}, Lcom/google/android/material/loadingindicator/c;->d()I

    .line 39
    move-result v1

    .line 40
    int-to-float v1, v1

    .line 41
    div-float/2addr p2, v1

    .line 42
    invoke-static {v0, p2}, Ljava/lang/Math;->min(FF)F

    .line 45
    move-result p2

    .line 46
    invoke-virtual {p1, p2, p2}, Landroid/graphics/Canvas;->scale(FF)V

    .line 49
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/loadingindicator/c;->e()I

    .line 52
    move-result p2

    .line 53
    neg-int p2, p2

    .line 54
    int-to-float p2, p2

    .line 55
    const/high16 v0, 0x40000000    # 2.0f

    .line 57
    div-float/2addr p2, v0

    .line 58
    invoke-virtual {p0}, Lcom/google/android/material/loadingindicator/c;->d()I

    .line 61
    move-result v1

    .line 62
    neg-int v1, v1

    .line 63
    int-to-float v1, v1

    .line 64
    div-float/2addr v1, v0

    .line 65
    invoke-virtual {p0}, Lcom/google/android/material/loadingindicator/c;->e()I

    .line 68
    move-result v2

    .line 69
    int-to-float v2, v2

    .line 70
    div-float/2addr v2, v0

    .line 71
    invoke-virtual {p0}, Lcom/google/android/material/loadingindicator/c;->d()I

    .line 74
    move-result v3

    .line 75
    int-to-float v3, v3

    .line 76
    div-float/2addr v3, v0

    .line 77
    invoke-virtual {p1, p2, v1, v2, v3}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 80
    const/high16 p2, -0x3d4c0000    # -90.0f

    .line 82
    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->rotate(F)V

    .line 85
    return-void
.end method

.method b(Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V
    .locals 5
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
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/c;->a:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 3
    iget v1, v0, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->c:I

    .line 5
    iget v0, v0, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->d:I

    .line 7
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 10
    move-result v0

    .line 11
    int-to-float v0, v0

    .line 12
    const/high16 v1, 0x40000000    # 2.0f

    .line 14
    div-float/2addr v0, v1

    .line 15
    invoke-static {p3, p4}, Lcom/google/android/material/color/u;->a(II)I

    .line 18
    move-result p3

    .line 19
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 22
    sget-object p3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 24
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 27
    new-instance p3, Landroid/graphics/RectF;

    .line 29
    iget-object p4, p0, Lcom/google/android/material/loadingindicator/c;->a:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 31
    iget v2, p4, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->c:I

    .line 33
    neg-int v3, v2

    .line 34
    int-to-float v3, v3

    .line 35
    div-float/2addr v3, v1

    .line 36
    iget p4, p4, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->d:I

    .line 38
    neg-int v4, p4

    .line 39
    int-to-float v4, v4

    .line 40
    div-float/2addr v4, v1

    .line 41
    int-to-float v2, v2

    .line 42
    div-float/2addr v2, v1

    .line 43
    int-to-float p4, p4

    .line 44
    div-float/2addr p4, v1

    .line 45
    invoke-direct {p3, v3, v4, v2, p4}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 48
    invoke-virtual {p1, p3, v0, v0, p2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 51
    return-void
.end method

.method c(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/loadingindicator/c$a;I)V
    .locals 2
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/loadingindicator/c$a;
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
    iget v0, p3, Lcom/google/android/material/loadingindicator/c$a;->a:I

    .line 3
    invoke-static {v0, p4}, Lcom/google/android/material/color/u;->a(II)I

    .line 6
    move-result p4

    .line 7
    invoke-virtual {p2, p4}, Landroid/graphics/Paint;->setColor(I)V

    .line 10
    sget-object p4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 12
    invoke-virtual {p2, p4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 15
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 18
    iget p4, p3, Lcom/google/android/material/loadingindicator/c$a;->c:F

    .line 20
    invoke-virtual {p1, p4}, Landroid/graphics/Canvas;->rotate(F)V

    .line 23
    iget-object p4, p0, Lcom/google/android/material/loadingindicator/c;->b:Landroid/graphics/Path;

    .line 25
    invoke-virtual {p4}, Landroid/graphics/Path;->rewind()V

    .line 28
    iget p4, p3, Lcom/google/android/material/loadingindicator/c$a;->b:F

    .line 30
    float-to-double v0, p4

    .line 31
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 34
    move-result-wide v0

    .line 35
    double-to-int p4, v0

    .line 36
    sget-object v0, Lcom/google/android/material/loadingindicator/c;->e:[Landroidx/graphics/shapes/n;

    .line 38
    array-length v1, v0

    .line 39
    invoke-static {p4, v1}, Lp5/a;->e(II)I

    .line 42
    move-result v1

    .line 43
    iget p3, p3, Lcom/google/android/material/loadingindicator/c$a;->b:F

    .line 45
    int-to-float p4, p4

    .line 46
    sub-float/2addr p3, p4

    .line 47
    aget-object p4, v0, v1

    .line 49
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/c;->b:Landroid/graphics/Path;

    .line 51
    invoke-static {p4, p3, v0}, Landroidx/graphics/shapes/a0;->b(Landroidx/graphics/shapes/n;FLandroid/graphics/Path;)Landroid/graphics/Path;

    .line 54
    iget-object p3, p0, Lcom/google/android/material/loadingindicator/c;->c:Landroid/graphics/Matrix;

    .line 56
    iget-object p4, p0, Lcom/google/android/material/loadingindicator/c;->a:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 58
    iget p4, p4, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->b:I

    .line 60
    int-to-float v0, p4

    .line 61
    const/high16 v1, 0x40000000    # 2.0f

    .line 63
    div-float/2addr v0, v1

    .line 64
    int-to-float p4, p4

    .line 65
    div-float/2addr p4, v1

    .line 66
    invoke-virtual {p3, v0, p4}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 69
    iget-object p3, p0, Lcom/google/android/material/loadingindicator/c;->b:Landroid/graphics/Path;

    .line 71
    iget-object p4, p0, Lcom/google/android/material/loadingindicator/c;->c:Landroid/graphics/Matrix;

    .line 73
    invoke-virtual {p3, p4}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 76
    iget-object p3, p0, Lcom/google/android/material/loadingindicator/c;->b:Landroid/graphics/Path;

    .line 78
    invoke-virtual {p1, p3, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 81
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 84
    return-void
.end method

.method d()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/c;->a:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 3
    iget v1, v0, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->c:I

    .line 5
    iget v0, v0, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->b:I

    .line 7
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method e()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/c;->a:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 3
    iget v1, v0, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->d:I

    .line 5
    iget v0, v0, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->b:I

    .line 7
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

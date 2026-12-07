.class public Lcom/google/android/material/progressindicator/k$b;
.super Ljava/lang/Object;
.source "DrawingDelegate.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/progressindicator/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4
    name = "b"
.end annotation


# instance fields
.field a:[F

.field b:[F

.field final c:Landroid/graphics/Matrix;

.field final synthetic d:Lcom/google/android/material/progressindicator/k;


# direct methods
.method public constructor <init>(Lcom/google/android/material/progressindicator/k;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/progressindicator/k$b;->d:Lcom/google/android/material/progressindicator/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x2

    .line 2
    new-array v0, p1, [F

    iput-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 3
    new-array p1, p1, [F

    iput-object p1, p0, Lcom/google/android/material/progressindicator/k$b;->b:[F

    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    aput v1, p1, v0

    .line 5
    new-instance p1, Landroid/graphics/Matrix;

    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/progressindicator/k$b;->c:Landroid/graphics/Matrix;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/progressindicator/k;Lcom/google/android/material/progressindicator/k$b;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/progressindicator/k<",
            "TS;>.b;)V"
        }
    .end annotation

    .prologue
    .line 6
    iget-object v0, p2, Lcom/google/android/material/progressindicator/k$b;->a:[F

    iget-object p2, p2, Lcom/google/android/material/progressindicator/k$b;->b:[F

    invoke-direct {p0, p1, v0, p2}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;[F[F)V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/progressindicator/k;[F[F)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 7
    iput-object p1, p0, Lcom/google/android/material/progressindicator/k$b;->d:Lcom/google/android/material/progressindicator/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x2

    .line 8
    new-array v0, p1, [F

    iput-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 9
    new-array v1, p1, [F

    iput-object v1, p0, Lcom/google/android/material/progressindicator/k$b;->b:[F

    const/4 v1, 0x0

    .line 10
    invoke-static {p2, v1, v0, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    iget-object p2, p0, Lcom/google/android/material/progressindicator/k$b;->b:[F

    invoke-static {p3, v1, p2, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 12
    new-instance p1, Landroid/graphics/Matrix;

    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/progressindicator/k$b;->c:Landroid/graphics/Matrix;

    return-void
.end method


# virtual methods
.method a(Lcom/google/android/material/progressindicator/k$b;)F
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/progressindicator/k<",
            "TS;>.b;)F"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p1, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 3
    const/4 v0, 0x0

    .line 4
    aget v1, p1, v0

    .line 6
    iget-object v2, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 8
    aget v0, v2, v0

    .line 10
    sub-float/2addr v1, v0

    .line 11
    float-to-double v0, v1

    .line 12
    const/4 v3, 0x1

    .line 13
    aget p1, p1, v3

    .line 15
    aget v2, v2, v3

    .line 17
    sub-float/2addr p1, v2

    .line 18
    float-to-double v2, p1

    .line 19
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->hypot(DD)D

    .line 22
    move-result-wide v0

    .line 23
    double-to-float p1, v0

    .line 24
    return p1
.end method

.method b(F)V
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 3
    const/4 v1, 0x1

    .line 4
    aget v2, v0, v1

    .line 6
    float-to-double v2, v2

    .line 7
    const/4 v4, 0x0

    .line 8
    aget v0, v0, v4

    .line 10
    float-to-double v5, v0

    .line 11
    invoke-static {v2, v3, v5, v6}, Ljava/lang/Math;->atan2(DD)D

    .line 14
    move-result-wide v2

    .line 15
    const-wide v5, 0x3ff921fb54442d18L    # 1.5707963267948966

    .line 20
    add-double/2addr v2, v5

    .line 21
    double-to-float v0, v2

    .line 22
    iget-object v2, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 24
    aget v3, v2, v4

    .line 26
    float-to-double v5, v3

    .line 27
    float-to-double v9, p1

    .line 28
    float-to-double v7, v0

    .line 29
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 32
    move-result-wide v11

    .line 33
    mul-double/2addr v11, v9

    .line 34
    add-double/2addr v11, v5

    .line 35
    double-to-float p1, v11

    .line 36
    aput p1, v2, v4

    .line 38
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 40
    aget v0, p1, v1

    .line 42
    float-to-double v11, v0

    .line 43
    invoke-static/range {v7 .. v12}, Landroidx/appcompat/app/x;->a(DDD)D

    .line 46
    move-result-wide v2

    .line 47
    double-to-float v0, v2

    .line 48
    aput v0, p1, v1

    .line 50
    return-void
.end method

.method c(F)V
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 3
    const/4 v1, 0x1

    .line 4
    aget v2, v0, v1

    .line 6
    float-to-double v2, v2

    .line 7
    const/4 v4, 0x0

    .line 8
    aget v0, v0, v4

    .line 10
    float-to-double v5, v0

    .line 11
    invoke-static {v2, v3, v5, v6}, Ljava/lang/Math;->atan2(DD)D

    .line 14
    move-result-wide v2

    .line 15
    double-to-float v0, v2

    .line 16
    iget-object v2, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 18
    aget v3, v2, v4

    .line 20
    float-to-double v5, v3

    .line 21
    float-to-double v9, p1

    .line 22
    float-to-double v7, v0

    .line 23
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 26
    move-result-wide v11

    .line 27
    mul-double/2addr v11, v9

    .line 28
    add-double/2addr v11, v5

    .line 29
    double-to-float p1, v11

    .line 30
    aput p1, v2, v4

    .line 32
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 34
    aget v0, p1, v1

    .line 36
    float-to-double v11, v0

    .line 37
    invoke-static/range {v7 .. v12}, Landroidx/appcompat/app/x;->a(DDD)D

    .line 40
    move-result-wide v2

    .line 41
    double-to-float v0, v2

    .line 42
    aput v0, p1, v1

    .line 44
    return-void
.end method

.method public d()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 9
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 12
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 14
    const/4 v1, 0x0

    .line 15
    const/high16 v2, 0x3f800000    # 1.0f

    .line 17
    aput v2, v0, v1

    .line 19
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->c:Landroid/graphics/Matrix;

    .line 21
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 24
    return-void
.end method

.method public e(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->c:Landroid/graphics/Matrix;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->c:Landroid/graphics/Matrix;

    .line 8
    invoke-virtual {v0, p1}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 11
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k$b;->c:Landroid/graphics/Matrix;

    .line 13
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 15
    invoke-virtual {p1, v0}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 18
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k$b;->c:Landroid/graphics/Matrix;

    .line 20
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 22
    invoke-virtual {p1, v0}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 25
    return-void
.end method

.method f(FF)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 3
    const/4 v1, 0x0

    .line 4
    aget v2, v0, v1

    .line 6
    mul-float/2addr v2, p1

    .line 7
    aput v2, v0, v1

    .line 9
    const/4 v2, 0x1

    .line 10
    aget v3, v0, v2

    .line 12
    mul-float/2addr v3, p2

    .line 13
    aput v3, v0, v2

    .line 15
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 17
    aget v3, v0, v1

    .line 19
    mul-float/2addr v3, p1

    .line 20
    aput v3, v0, v1

    .line 22
    aget p1, v0, v2

    .line 24
    mul-float/2addr p1, p2

    .line 25
    aput p1, v0, v2

    .line 27
    return-void
.end method

.method g(FF)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 3
    const/4 v1, 0x0

    .line 4
    aget v2, v0, v1

    .line 6
    add-float/2addr v2, p1

    .line 7
    aput v2, v0, v1

    .line 9
    const/4 p1, 0x1

    .line 10
    aget v1, v0, p1

    .line 12
    add-float/2addr v1, p2

    .line 13
    aput v1, v0, p1

    .line 15
    return-void
.end method

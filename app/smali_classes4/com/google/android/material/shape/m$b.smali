.class Lcom/google/android/material/shape/m$b;
.super Ljava/lang/Object;
.source "MaterialShapes.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/shape/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# instance fields
.field private a:Landroid/graphics/PointF;

.field private b:Landroidx/graphics/shapes/c;


# direct methods
.method private constructor <init>(Landroid/graphics/PointF;)V
    .locals 1
    .param p1    # Landroid/graphics/PointF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 3
    sget-object v0, Landroidx/graphics/shapes/c;->d:Landroidx/graphics/shapes/c;

    invoke-direct {p0, p1, v0}, Lcom/google/android/material/shape/m$b;-><init>(Landroid/graphics/PointF;Landroidx/graphics/shapes/c;)V

    return-void
.end method

.method private constructor <init>(Landroid/graphics/PointF;Landroidx/graphics/shapes/c;)V
    .locals 0
    .param p1    # Landroid/graphics/PointF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/graphics/shapes/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/google/android/material/shape/m$b;->a:Landroid/graphics/PointF;

    .line 6
    iput-object p2, p0, Lcom/google/android/material/shape/m$b;->b:Landroidx/graphics/shapes/c;

    return-void
.end method

.method synthetic constructor <init>(Landroid/graphics/PointF;Landroidx/graphics/shapes/c;Lcom/google/android/material/shape/m$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/shape/m$b;-><init>(Landroid/graphics/PointF;Landroidx/graphics/shapes/c;)V

    return-void
.end method

.method synthetic constructor <init>(Landroid/graphics/PointF;Lcom/google/android/material/shape/m$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/m$b;-><init>(Landroid/graphics/PointF;)V

    return-void
.end method

.method static synthetic a(Lcom/google/android/material/shape/m$b;)Landroid/graphics/PointF;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/m$b;->a:Landroid/graphics/PointF;

    .line 3
    return-object p0
.end method

.method static synthetic b(Lcom/google/android/material/shape/m$b;)Landroidx/graphics/shapes/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/shape/m$b;->b:Landroidx/graphics/shapes/c;

    .line 3
    return-object p0
.end method

.method static synthetic c(Lcom/google/android/material/shape/m$b;FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/shape/m$b;->f(FF)V

    .line 4
    return-void
.end method

.method static synthetic d(Lcom/google/android/material/shape/m$b;FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/shape/m$b;->e(FF)V

    .line 4
    return-void
.end method

.method private e(FF)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/m$b;->a:Landroid/graphics/PointF;

    .line 3
    iget v1, v0, Landroid/graphics/PointF;->y:F

    .line 5
    float-to-double v1, v1

    .line 6
    iget v0, v0, Landroid/graphics/PointF;->x:F

    .line 8
    float-to-double v3, v0

    .line 9
    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    .line 12
    move-result-wide v3

    .line 13
    mul-double/2addr v3, v1

    .line 14
    float-to-double v0, p1

    .line 15
    add-double/2addr v3, v0

    .line 16
    double-to-float p1, v3

    .line 17
    iget-object v0, p0, Lcom/google/android/material/shape/m$b;->a:Landroid/graphics/PointF;

    .line 19
    iget v1, v0, Landroid/graphics/PointF;->y:F

    .line 21
    float-to-double v1, v1

    .line 22
    iget v0, v0, Landroid/graphics/PointF;->x:F

    .line 24
    float-to-double v3, v0

    .line 25
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    .line 28
    move-result-wide v3

    .line 29
    mul-double/2addr v3, v1

    .line 30
    float-to-double v0, p2

    .line 31
    add-double/2addr v3, v0

    .line 32
    double-to-float p2, v3

    .line 33
    iget-object v0, p0, Lcom/google/android/material/shape/m$b;->a:Landroid/graphics/PointF;

    .line 35
    iput p1, v0, Landroid/graphics/PointF;->x:F

    .line 37
    iput p2, v0, Landroid/graphics/PointF;->y:F

    .line 39
    return-void
.end method

.method private f(FF)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/m$b;->a:Landroid/graphics/PointF;

    .line 3
    neg-float p1, p1

    .line 4
    neg-float p2, p2

    .line 5
    invoke-virtual {v0, p1, p2}, Landroid/graphics/PointF;->offset(FF)V

    .line 8
    iget-object p1, p0, Lcom/google/android/material/shape/m$b;->a:Landroid/graphics/PointF;

    .line 10
    iget p2, p1, Landroid/graphics/PointF;->y:F

    .line 12
    float-to-double v0, p2

    .line 13
    iget p1, p1, Landroid/graphics/PointF;->x:F

    .line 15
    float-to-double p1, p1

    .line 16
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->atan2(DD)D

    .line 19
    move-result-wide p1

    .line 20
    double-to-float p1, p1

    .line 21
    iget-object p2, p0, Lcom/google/android/material/shape/m$b;->a:Landroid/graphics/PointF;

    .line 23
    iget v0, p2, Landroid/graphics/PointF;->x:F

    .line 25
    float-to-double v0, v0

    .line 26
    iget p2, p2, Landroid/graphics/PointF;->y:F

    .line 28
    float-to-double v2, p2

    .line 29
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->hypot(DD)D

    .line 32
    move-result-wide v0

    .line 33
    double-to-float p2, v0

    .line 34
    iget-object v0, p0, Lcom/google/android/material/shape/m$b;->a:Landroid/graphics/PointF;

    .line 36
    iput p1, v0, Landroid/graphics/PointF;->x:F

    .line 38
    iput p2, v0, Landroid/graphics/PointF;->y:F

    .line 40
    return-void
.end method

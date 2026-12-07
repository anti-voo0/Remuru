.class Landroidx/constraintlayout/motion/widget/MotionLayout$e;
.super Landroidx/constraintlayout/motion/widget/q;
.source "MotionLayout.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/motion/widget/MotionLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "e"
.end annotation


# instance fields
.field a:F

.field b:F

.field c:F

.field final synthetic d:Landroidx/constraintlayout/motion/widget/MotionLayout;


# direct methods
.method constructor <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V
    .locals 0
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
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->d:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    invoke-direct {p0}, Landroidx/constraintlayout/motion/widget/q;-><init>()V

    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->a:F

    .line 9
    iput p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->b:F

    .line 11
    return-void
.end method


# virtual methods
.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->d:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/MotionLayout;->M:F

    .line 5
    return v0
.end method

.method public b(FFF)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->a:F

    .line 3
    iput p2, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->b:F

    .line 5
    iput p3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->c:F

    .line 7
    return-void
.end method

.method public getInterpolation(F)F
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->a:F

    .line 3
    const/4 v1, 0x0

    .line 4
    cmpl-float v1, v0, v1

    .line 6
    const/high16 v2, 0x40000000    # 2.0f

    .line 8
    if-lez v1, :cond_1

    .line 10
    iget v1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->c:F

    .line 12
    div-float v3, v0, v1

    .line 14
    cmpg-float v3, v3, p1

    .line 16
    if-gez v3, :cond_0

    .line 18
    div-float p1, v0, v1

    .line 20
    :cond_0
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->d:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 22
    mul-float v4, v1, p1

    .line 24
    sub-float v4, v0, v4

    .line 26
    iput v4, v3, Landroidx/constraintlayout/motion/widget/MotionLayout;->M:F

    .line 28
    mul-float/2addr v0, p1

    .line 29
    mul-float/2addr v1, p1

    .line 30
    mul-float/2addr v1, p1

    .line 31
    div-float/2addr v1, v2

    .line 32
    sub-float/2addr v0, v1

    .line 33
    iget p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->b:F

    .line 35
    add-float/2addr v0, p1

    .line 36
    return v0

    .line 37
    :cond_1
    neg-float v1, v0

    .line 38
    iget v3, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->c:F

    .line 40
    div-float/2addr v1, v3

    .line 41
    cmpg-float v1, v1, p1

    .line 43
    if-gez v1, :cond_2

    .line 45
    neg-float p1, v0

    .line 46
    div-float/2addr p1, v3

    .line 47
    :cond_2
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->d:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 49
    mul-float v4, v3, p1

    .line 51
    add-float/2addr v4, v0

    .line 52
    iput v4, v1, Landroidx/constraintlayout/motion/widget/MotionLayout;->M:F

    .line 54
    mul-float/2addr v0, p1

    .line 55
    mul-float/2addr v3, p1

    .line 56
    mul-float/2addr v3, p1

    .line 57
    div-float/2addr v3, v2

    .line 58
    add-float/2addr v3, v0

    .line 59
    iget p1, p0, Landroidx/constraintlayout/motion/widget/MotionLayout$e;->b:F

    .line 61
    add-float/2addr v3, p1

    .line 62
    return v3
.end method

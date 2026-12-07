.class public Landroidx/constraintlayout/helper/widget/Layer;
.super Landroidx/constraintlayout/widget/ConstraintHelper;
.source "Layer.java"


# static fields
.field private static final C:Ljava/lang/String;


# instance fields
.field private A:Z

.field private B:Z

.field private k:F

.field private l:F

.field private m:F

.field n:Landroidx/constraintlayout/widget/ConstraintLayout;

.field private o:F

.field private p:F

.field protected q:F

.field protected r:F

.field protected s:F

.field protected t:F

.field protected u:F

.field protected v:F

.field w:Z

.field x:[Landroid/view/View;

.field private y:F

.field private z:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Layer"

    sput-object v0, Landroidx/constraintlayout/helper/widget/Layer;->C:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/ConstraintHelper;-><init>(Landroid/content/Context;)V

    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 2
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->k:F

    .line 3
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->l:F

    .line 4
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->o:F

    .line 6
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->p:F

    .line 7
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->q:F

    .line 8
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->r:F

    .line 9
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->s:F

    .line 10
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->t:F

    .line 11
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->u:F

    .line 12
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->v:F

    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->w:Z

    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->x:[Landroid/view/View;

    const/4 p1, 0x0

    .line 15
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->y:F

    .line 16
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->z:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .prologue
    .line 17
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/widget/ConstraintHelper;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 18
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->k:F

    .line 19
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->l:F

    .line 20
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    const/high16 p2, 0x3f800000    # 1.0f

    .line 21
    iput p2, p0, Landroidx/constraintlayout/helper/widget/Layer;->o:F

    .line 22
    iput p2, p0, Landroidx/constraintlayout/helper/widget/Layer;->p:F

    .line 23
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->q:F

    .line 24
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->r:F

    .line 25
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->s:F

    .line 26
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->t:F

    .line 27
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->u:F

    .line 28
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->v:F

    const/4 p1, 0x1

    .line 29
    iput-boolean p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->w:Z

    const/4 p1, 0x0

    .line 30
    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->x:[Landroid/view/View;

    const/4 p1, 0x0

    .line 31
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->y:F

    .line 32
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->z:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .prologue
    .line 33
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/widget/ConstraintHelper;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 34
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->k:F

    .line 35
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->l:F

    .line 36
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    const/high16 p2, 0x3f800000    # 1.0f

    .line 37
    iput p2, p0, Landroidx/constraintlayout/helper/widget/Layer;->o:F

    .line 38
    iput p2, p0, Landroidx/constraintlayout/helper/widget/Layer;->p:F

    .line 39
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->q:F

    .line 40
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->r:F

    .line 41
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->s:F

    .line 42
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->t:F

    .line 43
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->u:F

    .line 44
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->v:F

    const/4 p1, 0x1

    .line 45
    iput-boolean p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->w:Z

    const/4 p1, 0x0

    .line 46
    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->x:[Landroid/view/View;

    const/4 p1, 0x0

    .line 47
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->y:F

    .line 48
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->z:F

    return-void
.end method

.method private S()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 8
    if-nez v0, :cond_1

    .line 10
    goto :goto_1

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/constraintlayout/helper/widget/Layer;->x:[Landroid/view/View;

    .line 13
    if-eqz v1, :cond_2

    .line 15
    array-length v1, v1

    .line 16
    if-eq v1, v0, :cond_3

    .line 18
    :cond_2
    new-array v0, v0, [Landroid/view/View;

    .line 20
    iput-object v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->x:[Landroid/view/View;

    .line 22
    :cond_3
    const/4 v0, 0x0

    .line 23
    :goto_0
    iget v1, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 25
    if-ge v0, v1, :cond_4

    .line 27
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->a:[I

    .line 29
    aget v1, v1, v0

    .line 31
    iget-object v2, p0, Landroidx/constraintlayout/helper/widget/Layer;->x:[Landroid/view/View;

    .line 33
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Layer;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 35
    invoke-virtual {v3, v1}, Landroidx/constraintlayout/widget/ConstraintLayout;->E(I)Landroid/view/View;

    .line 38
    move-result-object v1

    .line 39
    aput-object v1, v2, v0

    .line 41
    add-int/lit8 v0, v0, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_4
    :goto_1
    return-void
.end method

.method private T()V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto/16 :goto_2

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->x:[Landroid/view/View;

    .line 9
    if-nez v0, :cond_1

    .line 11
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Layer;->S()V

    .line 14
    :cond_1
    invoke-virtual {p0}, Landroidx/constraintlayout/helper/widget/Layer;->R()V

    .line 17
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    .line 19
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 25
    const-wide/16 v0, 0x0

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    .line 30
    float-to-double v0, v0

    .line 31
    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    .line 34
    move-result-wide v0

    .line 35
    :goto_0
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 38
    move-result-wide v2

    .line 39
    double-to-float v2, v2

    .line 40
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 43
    move-result-wide v0

    .line 44
    double-to-float v0, v0

    .line 45
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Layer;->o:F

    .line 47
    mul-float v3, v1, v0

    .line 49
    iget v4, p0, Landroidx/constraintlayout/helper/widget/Layer;->p:F

    .line 51
    neg-float v5, v4

    .line 52
    mul-float/2addr v5, v2

    .line 53
    mul-float/2addr v1, v2

    .line 54
    mul-float/2addr v4, v0

    .line 55
    const/4 v0, 0x0

    .line 56
    :goto_1
    iget v2, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 58
    if-ge v0, v2, :cond_4

    .line 60
    iget-object v2, p0, Landroidx/constraintlayout/helper/widget/Layer;->x:[Landroid/view/View;

    .line 62
    aget-object v2, v2, v0

    .line 64
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 67
    move-result v6

    .line 68
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 71
    move-result v7

    .line 72
    add-int/2addr v7, v6

    .line 73
    div-int/lit8 v7, v7, 0x2

    .line 75
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 78
    move-result v6

    .line 79
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 82
    move-result v8

    .line 83
    add-int/2addr v8, v6

    .line 84
    div-int/lit8 v8, v8, 0x2

    .line 86
    int-to-float v6, v7

    .line 87
    iget v7, p0, Landroidx/constraintlayout/helper/widget/Layer;->q:F

    .line 89
    sub-float/2addr v6, v7

    .line 90
    int-to-float v7, v8

    .line 91
    iget v8, p0, Landroidx/constraintlayout/helper/widget/Layer;->r:F

    .line 93
    sub-float/2addr v7, v8

    .line 94
    mul-float v8, v3, v6

    .line 96
    mul-float v9, v5, v7

    .line 98
    add-float/2addr v9, v8

    .line 99
    sub-float/2addr v9, v6

    .line 100
    iget v8, p0, Landroidx/constraintlayout/helper/widget/Layer;->y:F

    .line 102
    add-float/2addr v9, v8

    .line 103
    mul-float/2addr v6, v1

    .line 104
    mul-float v8, v4, v7

    .line 106
    add-float/2addr v8, v6

    .line 107
    sub-float/2addr v8, v7

    .line 108
    iget v6, p0, Landroidx/constraintlayout/helper/widget/Layer;->z:F

    .line 110
    add-float/2addr v8, v6

    .line 111
    invoke-virtual {v2, v9}, Landroid/view/View;->setTranslationX(F)V

    .line 114
    invoke-virtual {v2, v8}, Landroid/view/View;->setTranslationY(F)V

    .line 117
    iget v6, p0, Landroidx/constraintlayout/helper/widget/Layer;->p:F

    .line 119
    invoke-virtual {v2, v6}, Landroid/view/View;->setScaleY(F)V

    .line 122
    iget v6, p0, Landroidx/constraintlayout/helper/widget/Layer;->o:F

    .line 124
    invoke-virtual {v2, v6}, Landroid/view/View;->setScaleX(F)V

    .line 127
    iget v6, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    .line 129
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 132
    move-result v6

    .line 133
    if-nez v6, :cond_3

    .line 135
    iget v6, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    .line 137
    invoke-virtual {v2, v6}, Landroid/view/View;->setRotation(F)V

    .line 140
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 142
    goto :goto_1

    .line 143
    :cond_4
    :goto_2
    return-void
.end method


# virtual methods
.method protected C(Landroid/util/AttributeSet;)V
    .locals 5

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/ConstraintHelper;->C(Landroid/util/AttributeSet;)V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->e:Z

    .line 7
    if-eqz p1, :cond_3

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Landroidx/constraintlayout/widget/h$c;->H1:[I

    .line 15
    invoke-virtual {v1, p1, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 22
    move-result v1

    .line 23
    :goto_0
    if-ge v0, v1, :cond_2

    .line 25
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 28
    move-result v2

    .line 29
    sget v3, Landroidx/constraintlayout/widget/h$c;->O1:I

    .line 31
    const/4 v4, 0x1

    .line 32
    if-ne v2, v3, :cond_0

    .line 34
    iput-boolean v4, p0, Landroidx/constraintlayout/helper/widget/Layer;->A:Z

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    sget v3, Landroidx/constraintlayout/widget/h$c;->e2:I

    .line 39
    if-ne v2, v3, :cond_1

    .line 41
    iput-boolean v4, p0, Landroidx/constraintlayout/helper/widget/Layer;->B:Z

    .line 43
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 49
    :cond_3
    return-void
.end method

.method public L(Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Layer;->S()V

    .line 4
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 6
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->q:F

    .line 8
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->r:F

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 16
    invoke-virtual {p1}, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->b()Landroidx/constraintlayout/core/widgets/e;

    .line 19
    move-result-object p1

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 24
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 27
    invoke-virtual {p0}, Landroidx/constraintlayout/helper/widget/Layer;->R()V

    .line 30
    iget p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->u:F

    .line 32
    float-to-int p1, p1

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 36
    move-result v0

    .line 37
    sub-int/2addr p1, v0

    .line 38
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->v:F

    .line 40
    float-to-int v0, v0

    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 44
    move-result v1

    .line 45
    sub-int/2addr v0, v1

    .line 46
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Layer;->s:F

    .line 48
    float-to-int v1, v1

    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 52
    move-result v2

    .line 53
    add-int/2addr v2, v1

    .line 54
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Layer;->t:F

    .line 56
    float-to-int v1, v1

    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 60
    move-result v3

    .line 61
    add-int/2addr v3, v1

    .line 62
    invoke-virtual {p0, p1, v0, v2, v3}, Landroid/view/View;->layout(IIII)V

    .line 65
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Layer;->T()V

    .line 68
    return-void
.end method

.method public N(Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getRotation()F

    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    cmpl-float v0, p1, v0

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    .line 14
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 20
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    .line 22
    :cond_0
    return-void

    .line 23
    :cond_1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    .line 25
    return-void
.end method

.method protected R()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-boolean v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->w:Z

    .line 8
    if-nez v0, :cond_1

    .line 10
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->q:F

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->r:F

    .line 20
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 26
    :goto_0
    return-void

    .line 27
    :cond_1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->k:F

    .line 29
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_3

    .line 35
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->l:F

    .line 37
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->l:F

    .line 46
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->r:F

    .line 48
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->k:F

    .line 50
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->q:F

    .line 52
    return-void

    .line 53
    :cond_3
    :goto_1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 55
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/widget/ConstraintHelper;->A(Landroidx/constraintlayout/widget/ConstraintLayout;)[Landroid/view/View;

    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x0

    .line 60
    aget-object v2, v0, v1

    .line 62
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 65
    move-result v2

    .line 66
    aget-object v3, v0, v1

    .line 68
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 71
    move-result v3

    .line 72
    aget-object v4, v0, v1

    .line 74
    invoke-virtual {v4}, Landroid/view/View;->getRight()I

    .line 77
    move-result v4

    .line 78
    aget-object v5, v0, v1

    .line 80
    invoke-virtual {v5}, Landroid/view/View;->getBottom()I

    .line 83
    move-result v5

    .line 84
    :goto_2
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 86
    if-ge v1, v6, :cond_4

    .line 88
    aget-object v6, v0, v1

    .line 90
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 93
    move-result v7

    .line 94
    invoke-static {v2, v7}, Ljava/lang/Math;->min(II)I

    .line 97
    move-result v2

    .line 98
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 101
    move-result v7

    .line 102
    invoke-static {v3, v7}, Ljava/lang/Math;->min(II)I

    .line 105
    move-result v3

    .line 106
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 109
    move-result v7

    .line 110
    invoke-static {v4, v7}, Ljava/lang/Math;->max(II)I

    .line 113
    move-result v4

    .line 114
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 117
    move-result v6

    .line 118
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    .line 121
    move-result v5

    .line 122
    add-int/lit8 v1, v1, 0x1

    .line 124
    goto :goto_2

    .line 125
    :cond_4
    int-to-float v0, v4

    .line 126
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->s:F

    .line 128
    int-to-float v0, v5

    .line 129
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->t:F

    .line 131
    int-to-float v0, v2

    .line 132
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->u:F

    .line 134
    int-to-float v0, v3

    .line 135
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->v:F

    .line 137
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->k:F

    .line 139
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_5

    .line 145
    add-int/2addr v2, v4

    .line 146
    div-int/lit8 v2, v2, 0x2

    .line 148
    int-to-float v0, v2

    .line 149
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->q:F

    .line 151
    goto :goto_3

    .line 152
    :cond_5
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->k:F

    .line 154
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->q:F

    .line 156
    :goto_3
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->l:F

    .line 158
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_6

    .line 164
    add-int/2addr v3, v5

    .line 165
    div-int/lit8 v3, v3, 0x2

    .line 167
    int-to-float v0, v3

    .line 168
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->r:F

    .line 170
    return-void

    .line 171
    :cond_6
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->l:F

    .line 173
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->r:F

    .line 175
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 5

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/constraintlayout/widget/ConstraintHelper;->onAttachedToWindow()V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 10
    iput-object v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 12
    iget-boolean v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->A:Z

    .line 14
    if-nez v0, :cond_0

    .line 16
    iget-boolean v0, p0, Landroidx/constraintlayout/helper/widget/Layer;->B:Z

    .line 18
    if-eqz v0, :cond_3

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 23
    move-result v0

    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getElevation()F

    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x0

    .line 29
    :goto_0
    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 31
    if-ge v2, v3, :cond_3

    .line 33
    iget-object v3, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->a:[I

    .line 35
    aget v3, v3, v2

    .line 37
    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Layer;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 39
    invoke-virtual {v4, v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->E(I)Landroid/view/View;

    .line 42
    move-result-object v3

    .line 43
    if-eqz v3, :cond_2

    .line 45
    iget-boolean v4, p0, Landroidx/constraintlayout/helper/widget/Layer;->A:Z

    .line 47
    if-eqz v4, :cond_1

    .line 49
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 52
    :cond_1
    iget-boolean v4, p0, Landroidx/constraintlayout/helper/widget/Layer;->B:Z

    .line 54
    if-eqz v4, :cond_2

    .line 56
    const/4 v4, 0x0

    .line 57
    cmpl-float v4, v1, v4

    .line 59
    if-lez v4, :cond_2

    .line 61
    invoke-virtual {v3}, Landroid/view/View;->getTranslationZ()F

    .line 64
    move-result v4

    .line 65
    add-float/2addr v4, v1

    .line 66
    invoke-virtual {v3, v4}, Landroid/view/View;->setTranslationZ(F)V

    .line 69
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    return-void
.end method

.method public setElevation(F)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setElevation(F)V

    .line 4
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintHelper;->s()V

    .line 7
    return-void
.end method

.method public setPivotX(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->k:F

    .line 3
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Layer;->T()V

    .line 6
    return-void
.end method

.method public setPivotY(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->l:F

    .line 3
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Layer;->T()V

    .line 6
    return-void
.end method

.method public setRotation(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->m:F

    .line 3
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Layer;->T()V

    .line 6
    return-void
.end method

.method public setScaleX(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->o:F

    .line 3
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Layer;->T()V

    .line 6
    return-void
.end method

.method public setScaleY(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->p:F

    .line 3
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Layer;->T()V

    .line 6
    return-void
.end method

.method public setTranslationX(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->y:F

    .line 3
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Layer;->T()V

    .line 6
    return-void
.end method

.method public setTranslationY(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Layer;->z:F

    .line 3
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Layer;->T()V

    .line 6
    return-void
.end method

.method public setVisibility(I)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 4
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintHelper;->s()V

    .line 7
    return-void
.end method

.method protected u(Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintHelper;->t(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 4
    return-void
.end method

.class public Lcom/google/android/material/motion/i;
.super Lcom/google/android/material/motion/a;
.source "MaterialMainContainerBackHelper.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/material/motion/a<",
        "Landroid/view/View;",
        ">;"
    }
.end annotation


# static fields
.field private static final q:F = 0.9f


# instance fields
.field private final k:F

.field private final l:F

.field private m:F

.field private n:Landroid/graphics/Rect;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private o:Landroid/graphics/Rect;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:[F
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/motion/a;-><init>(Landroid/view/View;)V

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 7
    move-result-object p1

    .line 8
    sget v0, Lk5/a$f;->u0:I

    .line 10
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/google/android/material/motion/i;->k:F

    .line 16
    sget v0, Lk5/a$f;->t0:I

    .line 18
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lcom/google/android/material/motion/i;->l:F

    .line 24
    return-void
.end method

.method public static synthetic f(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, [F

    .line 3
    check-cast p2, [F

    .line 5
    invoke-static {p1, p2, p0}, Lcom/google/android/material/motion/i;->s([F[FF)[F

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic g(Lcom/google/android/material/internal/ClippableRoundedCornerLayout;Landroid/animation/ValueAnimator;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, [F

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->f([F)V

    .line 10
    return-void
.end method

.method private h()[F
    .locals 14

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x2

    .line 7
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    const/16 v6, 0x1f

    .line 11
    if-lt v5, v6, :cond_4

    .line 13
    iget-object v5, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 15
    invoke-virtual {v5}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    .line 18
    move-result-object v5

    .line 19
    if-eqz v5, :cond_4

    .line 21
    iget-object v6, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 23
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 26
    move-result-object v6

    .line 27
    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 30
    move-result-object v6

    .line 31
    iget v7, v6, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 33
    iget v6, v6, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 35
    new-array v8, v4, [I

    .line 37
    iget-object v9, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 39
    invoke-virtual {v9, v8}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 42
    aget v9, v8, v3

    .line 44
    aget v8, v8, v2

    .line 46
    iget-object v10, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 48
    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    .line 51
    move-result v10

    .line 52
    iget-object v11, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 54
    invoke-virtual {v11}, Landroid/view/View;->getHeight()I

    .line 57
    move-result v11

    .line 58
    if-nez v9, :cond_0

    .line 60
    if-nez v8, :cond_0

    .line 62
    invoke-static {v5, v3}, Lcom/google/android/material/bottomsheet/a;->a(Landroid/view/WindowInsets;I)Landroid/view/RoundedCorner;

    .line 65
    move-result-object v12

    .line 66
    if-eqz v12, :cond_0

    .line 68
    invoke-static {v12}, Lcom/google/android/material/bottomsheet/b;->a(Landroid/view/RoundedCorner;)I

    .line 71
    move-result v12

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    move v12, v3

    .line 74
    :goto_0
    add-int/2addr v10, v9

    .line 75
    if-lt v10, v7, :cond_1

    .line 77
    if-nez v8, :cond_1

    .line 79
    invoke-static {v5, v2}, Lcom/google/android/material/bottomsheet/a;->a(Landroid/view/WindowInsets;I)Landroid/view/RoundedCorner;

    .line 82
    move-result-object v13

    .line 83
    if-eqz v13, :cond_1

    .line 85
    invoke-static {v13}, Lcom/google/android/material/bottomsheet/b;->a(Landroid/view/RoundedCorner;)I

    .line 88
    move-result v13

    .line 89
    goto :goto_1

    .line 90
    :cond_1
    move v13, v3

    .line 91
    :goto_1
    if-lt v10, v7, :cond_2

    .line 93
    add-int v7, v8, v11

    .line 95
    if-lt v7, v6, :cond_2

    .line 97
    invoke-static {v5, v4}, Lcom/google/android/material/bottomsheet/a;->a(Landroid/view/WindowInsets;I)Landroid/view/RoundedCorner;

    .line 100
    move-result-object v7

    .line 101
    if-eqz v7, :cond_2

    .line 103
    invoke-static {v7}, Lcom/google/android/material/bottomsheet/b;->a(Landroid/view/RoundedCorner;)I

    .line 106
    move-result v7

    .line 107
    goto :goto_2

    .line 108
    :cond_2
    move v7, v3

    .line 109
    :goto_2
    if-nez v9, :cond_3

    .line 111
    add-int/2addr v8, v11

    .line 112
    if-lt v8, v6, :cond_3

    .line 114
    invoke-static {v5, v1}, Lcom/google/android/material/bottomsheet/a;->a(Landroid/view/WindowInsets;I)Landroid/view/RoundedCorner;

    .line 117
    move-result-object v5

    .line 118
    if-eqz v5, :cond_3

    .line 120
    invoke-static {v5}, Lcom/google/android/material/bottomsheet/b;->a(Landroid/view/RoundedCorner;)I

    .line 123
    move-result v5

    .line 124
    goto :goto_3

    .line 125
    :cond_3
    move v5, v3

    .line 126
    :goto_3
    int-to-float v6, v12

    .line 127
    int-to-float v8, v13

    .line 128
    int-to-float v7, v7

    .line 129
    int-to-float v5, v5

    .line 130
    new-array v0, v0, [F

    .line 132
    aput v6, v0, v3

    .line 134
    aput v6, v0, v2

    .line 136
    aput v8, v0, v4

    .line 138
    aput v8, v0, v1

    .line 140
    const/4 v1, 0x4

    .line 141
    aput v7, v0, v1

    .line 143
    const/4 v1, 0x5

    .line 144
    aput v7, v0, v1

    .line 146
    const/4 v1, 0x6

    .line 147
    aput v5, v0, v1

    .line 149
    const/4 v1, 0x7

    .line 150
    aput v5, v0, v1

    .line 152
    return-object v0

    .line 153
    :cond_4
    new-array v0, v0, [F

    .line 155
    fill-array-data v0, :array_0

    .line 158
    return-object v0

    .line 155
    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method private k(Lcom/google/android/material/internal/ClippableRoundedCornerLayout;)Landroid/animation/ValueAnimator;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/motion/g;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p1}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->a()[F

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {p0}, Lcom/google/android/material/motion/i;->n()[F

    .line 13
    move-result-object v2

    .line 14
    filled-new-array {v1, v2}, [Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    invoke-static {v0, v1}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lcom/google/android/material/motion/h;

    .line 24
    invoke-direct {v1, p1}, Lcom/google/android/material/motion/h;-><init>(Lcom/google/android/material/internal/ClippableRoundedCornerLayout;)V

    .line 27
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 30
    return-object v0
.end method

.method private l(Landroid/view/View;)Landroid/animation/AnimatorSet;
    .locals 10
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 8
    sget-object v2, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 10
    const/high16 v3, 0x3f800000    # 1.0f

    .line 12
    const/4 v4, 0x1

    .line 13
    new-array v5, v4, [F

    .line 15
    const/4 v6, 0x0

    .line 16
    aput v3, v5, v6

    .line 18
    invoke-static {v1, v2, v5}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 21
    move-result-object v1

    .line 22
    iget-object v2, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 24
    sget-object v5, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 26
    new-array v7, v4, [F

    .line 28
    aput v3, v7, v6

    .line 30
    invoke-static {v2, v5, v7}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 33
    move-result-object v2

    .line 34
    iget-object v3, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 36
    sget-object v5, Landroid/view/View;->TRANSLATION_X:Landroid/util/Property;

    .line 38
    const/4 v7, 0x0

    .line 39
    new-array v8, v4, [F

    .line 41
    aput v7, v8, v6

    .line 43
    invoke-static {v3, v5, v8}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 46
    move-result-object v3

    .line 47
    iget-object v5, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 49
    sget-object v8, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 51
    new-array v9, v4, [F

    .line 53
    aput v7, v9, v6

    .line 55
    invoke-static {v5, v8, v9}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 58
    move-result-object v5

    .line 59
    const/4 v7, 0x4

    .line 60
    new-array v7, v7, [Landroid/animation/Animator;

    .line 62
    aput-object v1, v7, v6

    .line 64
    aput-object v2, v7, v4

    .line 66
    const/4 v1, 0x2

    .line 67
    aput-object v3, v7, v1

    .line 69
    const/4 v1, 0x3

    .line 70
    aput-object v5, v7, v1

    .line 72
    invoke-virtual {v0, v7}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 75
    new-instance v1, Lcom/google/android/material/motion/i$a;

    .line 77
    invoke-direct {v1, p0, p1}, Lcom/google/android/material/motion/i$a;-><init>(Lcom/google/android/material/motion/i;Landroid/view/View;)V

    .line 80
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 83
    return-object v0
.end method

.method private q(Landroid/view/WindowInsets;I)I
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Lcom/google/android/material/bottomsheet/a;->a(Landroid/view/WindowInsets;I)Landroid/view/RoundedCorner;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-static {p1}, Lcom/google/android/material/bottomsheet/b;->a(Landroid/view/RoundedCorner;)I

    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method private static r([FFF)[F
    .locals 18

    .prologue
    .line 1
    move/from16 v0, p1

    .line 3
    move/from16 v1, p2

    .line 5
    const/4 v2, 0x0

    .line 6
    aget v3, p0, v2

    .line 8
    invoke-static {v3, v0, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x1

    .line 13
    aget v5, p0, v4

    .line 15
    invoke-static {v5, v0, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 18
    move-result v5

    .line 19
    const/4 v6, 0x2

    .line 20
    aget v7, p0, v6

    .line 22
    invoke-static {v7, v0, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 25
    move-result v7

    .line 26
    const/4 v8, 0x3

    .line 27
    aget v9, p0, v8

    .line 29
    invoke-static {v9, v0, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 32
    move-result v9

    .line 33
    const/4 v10, 0x4

    .line 34
    aget v11, p0, v10

    .line 36
    invoke-static {v11, v0, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 39
    move-result v11

    .line 40
    const/4 v12, 0x5

    .line 41
    aget v13, p0, v12

    .line 43
    invoke-static {v13, v0, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 46
    move-result v13

    .line 47
    const/4 v14, 0x6

    .line 48
    aget v15, p0, v14

    .line 50
    invoke-static {v15, v0, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 53
    move-result v15

    .line 54
    const/16 v16, 0x7

    .line 56
    move/from16 v17, v2

    .line 58
    aget v2, p0, v16

    .line 60
    invoke-static {v2, v0, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 63
    move-result v0

    .line 64
    const/16 v1, 0x8

    .line 66
    new-array v1, v1, [F

    .line 68
    aput v3, v1, v17

    .line 70
    aput v5, v1, v4

    .line 72
    aput v7, v1, v6

    .line 74
    aput v9, v1, v8

    .line 76
    aput v11, v1, v10

    .line 78
    aput v13, v1, v12

    .line 80
    aput v15, v1, v14

    .line 82
    aput v0, v1, v16

    .line 84
    return-object v1
.end method

.method private static s([F[FF)[F
    .locals 18

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    const/4 v1, 0x0

    .line 4
    aget v2, p0, v1

    .line 6
    aget v3, p1, v1

    .line 8
    invoke-static {v2, v3, v0}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x1

    .line 13
    aget v4, p0, v3

    .line 15
    aget v5, p1, v3

    .line 17
    invoke-static {v4, v5, v0}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 20
    move-result v4

    .line 21
    const/4 v5, 0x2

    .line 22
    aget v6, p0, v5

    .line 24
    aget v7, p1, v5

    .line 26
    invoke-static {v6, v7, v0}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 29
    move-result v6

    .line 30
    const/4 v7, 0x3

    .line 31
    aget v8, p0, v7

    .line 33
    aget v9, p1, v7

    .line 35
    invoke-static {v8, v9, v0}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 38
    move-result v8

    .line 39
    const/4 v9, 0x4

    .line 40
    aget v10, p0, v9

    .line 42
    aget v11, p1, v9

    .line 44
    invoke-static {v10, v11, v0}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 47
    move-result v10

    .line 48
    const/4 v11, 0x5

    .line 49
    aget v12, p0, v11

    .line 51
    aget v13, p1, v11

    .line 53
    invoke-static {v12, v13, v0}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 56
    move-result v12

    .line 57
    const/4 v13, 0x6

    .line 58
    aget v14, p0, v13

    .line 60
    aget v15, p1, v13

    .line 62
    invoke-static {v14, v15, v0}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 65
    move-result v14

    .line 66
    const/4 v15, 0x7

    .line 67
    move/from16 v16, v1

    .line 69
    aget v1, p0, v15

    .line 71
    move/from16 v17, v3

    .line 73
    aget v3, p1, v15

    .line 75
    invoke-static {v1, v3, v0}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 78
    move-result v0

    .line 79
    const/16 v1, 0x8

    .line 81
    new-array v1, v1, [F

    .line 83
    aput v2, v1, v16

    .line 85
    aput v4, v1, v17

    .line 87
    aput v6, v1, v5

    .line 89
    aput v8, v1, v7

    .line 91
    aput v10, v1, v9

    .line 93
    aput v12, v1, v11

    .line 95
    aput v14, v1, v13

    .line 97
    aput v0, v1, v15

    .line 99
    return-object v1
.end method

.method private t()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/google/android/material/motion/i;->m:F

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/google/android/material/motion/i;->n:Landroid/graphics/Rect;

    .line 7
    iput-object v0, p0, Lcom/google/android/material/motion/i;->o:Landroid/graphics/Rect;

    .line 9
    return-void
.end method


# virtual methods
.method public i(Landroid/view/View;)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/motion/a;->b()Landroidx/activity/m;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Lcom/google/android/material/motion/i;->l(Landroid/view/View;)Landroid/animation/AnimatorSet;

    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 14
    instance-of v1, v0, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 16
    if-eqz v1, :cond_1

    .line 18
    check-cast v0, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 20
    invoke-direct {p0, v0}, Lcom/google/android/material/motion/i;->k(Lcom/google/android/material/internal/ClippableRoundedCornerLayout;)Landroid/animation/ValueAnimator;

    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x1

    .line 25
    new-array v1, v1, [Landroid/animation/Animator;

    .line 27
    const/4 v2, 0x0

    .line 28
    aput-object v0, v1, v2

    .line 30
    invoke-virtual {p1, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 33
    :cond_1
    iget v0, p0, Lcom/google/android/material/motion/a;->e:I

    .line 35
    int-to-long v0, v0

    .line 36
    invoke-virtual {p1, v0, v1}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 39
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->start()V

    .line 42
    invoke-direct {p0}, Lcom/google/android/material/motion/i;->t()V

    .line 45
    return-void
.end method

.method public j()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/google/android/material/motion/i;->p:[F

    .line 4
    return-void
.end method

.method public m(JLandroid/view/View;)V
    .locals 0
    .param p3    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/google/android/material/motion/i;->l(Landroid/view/View;)Landroid/animation/AnimatorSet;

    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p3, p1, p2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 8
    invoke-virtual {p3}, Landroid/animation/AnimatorSet;->start()V

    .line 11
    invoke-direct {p0}, Lcom/google/android/material/motion/i;->t()V

    .line 14
    return-void
.end method

.method public n()[F
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/motion/i;->p:[F

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/google/android/material/motion/i;->h()[F

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/google/android/material/motion/i;->p:[F

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/motion/i;->p:[F

    .line 13
    return-object v0
.end method

.method public o()Landroid/graphics/Rect;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/motion/i;->o:Landroid/graphics/Rect;

    .line 3
    return-object v0
.end method

.method public p()Landroid/graphics/Rect;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/motion/i;->n:Landroid/graphics/Rect;

    .line 3
    return-object v0
.end method

.method public u(FLandroid/view/View;)V
    .locals 2
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/google/android/material/internal/g0;->e(Landroid/view/View;I)Landroid/graphics/Rect;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/google/android/material/motion/i;->n:Landroid/graphics/Rect;

    .line 10
    if-eqz p2, :cond_0

    .line 12
    iget-object v0, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 14
    invoke-static {v0, p2}, Lcom/google/android/material/internal/g0;->c(Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;

    .line 17
    move-result-object p2

    .line 18
    iput-object p2, p0, Lcom/google/android/material/motion/i;->o:Landroid/graphics/Rect;

    .line 20
    :cond_0
    iput p1, p0, Lcom/google/android/material/motion/i;->m:F

    .line 22
    return-void
.end method

.method public v(Landroidx/activity/m;Landroid/view/View;)V
    .locals 0
    .param p1    # Landroidx/activity/m;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/google/android/material/motion/a;->d(Landroidx/activity/m;)V

    .line 4
    invoke-virtual {p1}, Landroidx/activity/m;->e()F

    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/motion/i;->u(FLandroid/view/View;)V

    .line 11
    return-void
.end method

.method public w(FZFF)V
    .locals 6
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/motion/a;->a(F)F

    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 10
    move-result v0

    .line 11
    int-to-float v0, v0

    .line 12
    iget-object v1, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 14
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 17
    move-result v1

    .line 18
    int-to-float v1, v1

    .line 19
    const/4 v2, 0x0

    .line 20
    cmpg-float v3, v0, v2

    .line 22
    if-lez v3, :cond_3

    .line 24
    cmpg-float v3, v1, v2

    .line 26
    if-gtz v3, :cond_0

    .line 28
    goto/16 :goto_1

    .line 30
    :cond_0
    const/high16 v3, 0x3f800000    # 1.0f

    .line 32
    const v4, 0x3f666666    # 0.9f

    .line 35
    invoke-static {v3, v4, p1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 38
    move-result v3

    .line 39
    const/high16 v5, 0x40000000    # 2.0f

    .line 41
    invoke-static {v0, v4, v0, v5}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 44
    move-result v0

    .line 45
    iget v4, p0, Lcom/google/android/material/motion/i;->k:F

    .line 47
    sub-float/2addr v0, v4

    .line 48
    invoke-static {v2, v0}, Ljava/lang/Math;->max(FF)F

    .line 51
    move-result v0

    .line 52
    invoke-static {v2, v0, p1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 55
    move-result v0

    .line 56
    if-eqz p2, :cond_1

    .line 58
    const/4 p2, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const/4 p2, -0x1

    .line 61
    :goto_0
    int-to-float p2, p2

    .line 62
    mul-float/2addr v0, p2

    .line 63
    invoke-static {v3, v1, v1, v5}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 66
    move-result p2

    .line 67
    iget v4, p0, Lcom/google/android/material/motion/i;->k:F

    .line 69
    sub-float/2addr p2, v4

    .line 70
    invoke-static {v2, p2}, Ljava/lang/Math;->max(FF)F

    .line 73
    move-result p2

    .line 74
    iget v4, p0, Lcom/google/android/material/motion/i;->l:F

    .line 76
    invoke-static {p2, v4}, Ljava/lang/Math;->min(FF)F

    .line 79
    move-result p2

    .line 80
    iget v4, p0, Lcom/google/android/material/motion/i;->m:F

    .line 82
    sub-float/2addr p3, v4

    .line 83
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 86
    move-result v4

    .line 87
    div-float/2addr v4, v1

    .line 88
    invoke-static {p3}, Ljava/lang/Math;->signum(F)F

    .line 91
    move-result p3

    .line 92
    invoke-static {v2, p2, v4}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 95
    move-result p2

    .line 96
    mul-float/2addr p2, p3

    .line 97
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 100
    move-result p3

    .line 101
    if-nez p3, :cond_3

    .line 103
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 106
    move-result p3

    .line 107
    if-nez p3, :cond_3

    .line 109
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 112
    move-result p3

    .line 113
    if-eqz p3, :cond_2

    .line 115
    goto :goto_1

    .line 116
    :cond_2
    iget-object p3, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 118
    invoke-virtual {p3, v3}, Landroid/view/View;->setScaleX(F)V

    .line 121
    iget-object p3, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 123
    invoke-virtual {p3, v3}, Landroid/view/View;->setScaleY(F)V

    .line 126
    iget-object p3, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 128
    invoke-virtual {p3, v0}, Landroid/view/View;->setTranslationX(F)V

    .line 131
    iget-object p3, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 133
    invoke-virtual {p3, p2}, Landroid/view/View;->setTranslationY(F)V

    .line 136
    iget-object p2, p0, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 138
    instance-of p3, p2, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 140
    if-eqz p3, :cond_3

    .line 142
    check-cast p2, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 144
    invoke-virtual {p0}, Lcom/google/android/material/motion/i;->n()[F

    .line 147
    move-result-object p3

    .line 148
    invoke-static {p3, p4, p1}, Lcom/google/android/material/motion/i;->r([FFF)[F

    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p2, p1}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->f([F)V

    .line 155
    :cond_3
    :goto_1
    return-void
.end method

.method public x(Landroidx/activity/m;Landroid/view/View;F)V
    .locals 2
    .param p1    # Landroidx/activity/m;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/google/android/material/motion/a;->e(Landroidx/activity/m;)Landroidx/activity/m;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p2, :cond_1

    .line 10
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v1, :cond_1

    .line 17
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    :cond_1
    invoke-virtual {p1}, Landroidx/activity/m;->c()I

    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_2

    .line 26
    const/4 p2, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    const/4 p2, 0x0

    .line 29
    :goto_0
    invoke-virtual {p1}, Landroidx/activity/m;->b()F

    .line 32
    move-result v0

    .line 33
    invoke-virtual {p1}, Landroidx/activity/m;->e()F

    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0, v0, p2, p1, p3}, Lcom/google/android/material/motion/i;->w(FZFF)V

    .line 40
    return-void
.end method

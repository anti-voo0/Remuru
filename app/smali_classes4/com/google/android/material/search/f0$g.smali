.class Lcom/google/android/material/search/f0$g;
.super Ljava/lang/Object;
.source "SearchViewAnimationHelper.java"

# interfaces
.implements Lcom/google/android/material/search/f0$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/search/f0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "g"
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/search/f0;


# direct methods
.method private constructor <init>(Lcom/google/android/material/search/f0;)V
    .locals 0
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
    iput-object p1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/material/search/f0;Lcom/google/android/material/search/f0$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;-><init>(Lcom/google/android/material/search/f0;)V

    return-void
.end method

.method private A(Z)Landroid/animation/Animator;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->l(Lcom/google/android/material/search/f0;)Landroid/widget/TextView;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/search/f0$g;->D(ZLandroid/view/View;)Landroid/animation/Animator;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private B(Z)Landroid/animation/AnimatorSet;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 6
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0$g;->m(Landroid/animation/AnimatorSet;)V

    .line 9
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0$g;->l(Landroid/animation/AnimatorSet;)V

    .line 12
    if-eqz p1, :cond_0

    .line 14
    const-wide/16 v1, 0x12c

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide/16 v1, 0xfa

    .line 19
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 22
    sget-object v1, Lcom/google/android/material/animation/c;->a:Landroid/animation/TimeInterpolator;

    .line 24
    invoke-static {p1, v1}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 31
    return-object v0
.end method

.method private C(ZLandroid/view/View;II)Landroid/animation/Animator;
    .locals 5

    .prologue
    .line 1
    int-to-float p3, p3

    .line 2
    const/4 v0, 0x0

    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v2, v1, [F

    .line 6
    const/4 v3, 0x0

    .line 7
    aput p3, v2, v3

    .line 9
    const/4 p3, 0x1

    .line 10
    aput v0, v2, p3

    .line 12
    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 15
    move-result-object v2

    .line 16
    filled-new-array {p2}, [Landroid/view/View;

    .line 19
    move-result-object v4

    .line 20
    invoke-static {v4}, Lcom/google/android/material/internal/r;->n([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 23
    move-result-object v4

    .line 24
    invoke-virtual {v2, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 27
    int-to-float p4, p4

    .line 28
    new-array v4, v1, [F

    .line 30
    aput p4, v4, v3

    .line 32
    aput v0, v4, p3

    .line 34
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 37
    move-result-object p4

    .line 38
    filled-new-array {p2}, [Landroid/view/View;

    .line 41
    move-result-object p2

    .line 42
    invoke-static {p2}, Lcom/google/android/material/internal/r;->p([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p4, p2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 49
    new-instance p2, Landroid/animation/AnimatorSet;

    .line 51
    invoke-direct {p2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 54
    new-array v0, v1, [Landroid/animation/Animator;

    .line 56
    aput-object v2, v0, v3

    .line 58
    aput-object p4, v0, p3

    .line 60
    invoke-virtual {p2, v0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 63
    if-eqz p1, :cond_0

    .line 65
    const-wide/16 p3, 0x12c

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const-wide/16 p3, 0xfa

    .line 70
    :goto_0
    invoke-virtual {p2, p3, p4}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 73
    sget-object p3, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 75
    invoke-static {p1, p3}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p2, p1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 82
    return-object p2
.end method

.method private D(ZLandroid/view/View;)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->L1()Landroid/widget/TextView;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 21
    if-eqz p1, :cond_1

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 25
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->R1()Landroid/widget/TextView;

    .line 32
    move-result-object v0

    .line 33
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 35
    invoke-static {v1, v0}, Lcom/google/android/material/search/f0;->m(Lcom/google/android/material/search/f0;Landroid/view/View;)I

    .line 38
    move-result v1

    .line 39
    iget-object v2, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 41
    invoke-static {v2, p2}, Lcom/google/android/material/search/f0;->m(Lcom/google/android/material/search/f0;Landroid/view/View;)I

    .line 44
    move-result v2

    .line 45
    sub-int/2addr v1, v2

    .line 46
    iget-object v2, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 48
    invoke-static {v2}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2}, Lcom/google/android/material/internal/g0;->s(Landroid/view/View;)Z

    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_2

    .line 58
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 61
    move-result v0

    .line 62
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 65
    move-result v2

    .line 66
    sub-int/2addr v0, v2

    .line 67
    add-int/2addr v1, v0

    .line 68
    :cond_2
    invoke-direct {p0}, Lcom/google/android/material/search/f0$g;->w()I

    .line 71
    move-result v0

    .line 72
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/google/android/material/search/f0$g;->C(ZLandroid/view/View;II)Landroid/animation/Animator;

    .line 75
    move-result-object p1

    .line 76
    return-object p1
.end method

.method private E(F[FF)[F
    .locals 18

    .prologue
    .line 1
    move/from16 v0, p1

    .line 3
    move/from16 v1, p3

    .line 5
    const/4 v2, 0x0

    .line 6
    aget v3, p2, v2

    .line 8
    invoke-static {v0, v3, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x1

    .line 13
    aget v5, p2, v4

    .line 15
    invoke-static {v0, v5, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 18
    move-result v5

    .line 19
    const/4 v6, 0x2

    .line 20
    aget v7, p2, v6

    .line 22
    invoke-static {v0, v7, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 25
    move-result v7

    .line 26
    const/4 v8, 0x3

    .line 27
    aget v9, p2, v8

    .line 29
    invoke-static {v0, v9, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 32
    move-result v9

    .line 33
    const/4 v10, 0x4

    .line 34
    aget v11, p2, v10

    .line 36
    invoke-static {v0, v11, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 39
    move-result v11

    .line 40
    const/4 v12, 0x5

    .line 41
    aget v13, p2, v12

    .line 43
    invoke-static {v0, v13, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 46
    move-result v13

    .line 47
    const/4 v14, 0x6

    .line 48
    aget v15, p2, v14

    .line 50
    invoke-static {v0, v15, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 53
    move-result v15

    .line 54
    const/16 v16, 0x7

    .line 56
    move/from16 v17, v2

    .line 58
    aget v2, p2, v16

    .line 60
    invoke-static {v0, v2, v1}, Lcom/google/android/material/animation/c;->a(FFF)F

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

.method private F([F[F)[F
    .locals 17

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget v1, p1, v0

    .line 4
    aget v2, p2, v0

    .line 6
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    aget v3, p1, v2

    .line 13
    aget v4, p2, v2

    .line 15
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x2

    .line 20
    aget v5, p1, v4

    .line 22
    aget v6, p2, v4

    .line 24
    invoke-static {v5, v6}, Ljava/lang/Math;->max(FF)F

    .line 27
    move-result v5

    .line 28
    const/4 v6, 0x3

    .line 29
    aget v7, p1, v6

    .line 31
    aget v8, p2, v6

    .line 33
    invoke-static {v7, v8}, Ljava/lang/Math;->max(FF)F

    .line 36
    move-result v7

    .line 37
    const/4 v8, 0x4

    .line 38
    aget v9, p1, v8

    .line 40
    aget v10, p2, v8

    .line 42
    invoke-static {v9, v10}, Ljava/lang/Math;->max(FF)F

    .line 45
    move-result v9

    .line 46
    const/4 v10, 0x5

    .line 47
    aget v11, p1, v10

    .line 49
    aget v12, p2, v10

    .line 51
    invoke-static {v11, v12}, Ljava/lang/Math;->max(FF)F

    .line 54
    move-result v11

    .line 55
    const/4 v12, 0x6

    .line 56
    aget v13, p1, v12

    .line 58
    aget v14, p2, v12

    .line 60
    invoke-static {v13, v14}, Ljava/lang/Math;->max(FF)F

    .line 63
    move-result v13

    .line 64
    const/4 v14, 0x7

    .line 65
    aget v15, p1, v14

    .line 67
    move/from16 v16, v0

    .line 69
    aget v0, p2, v14

    .line 71
    invoke-static {v15, v0}, Ljava/lang/Math;->max(FF)F

    .line 74
    move-result v0

    .line 75
    const/16 v15, 0x8

    .line 77
    new-array v15, v15, [F

    .line 79
    aput v1, v15, v16

    .line 81
    aput v3, v15, v2

    .line 83
    aput v5, v15, v4

    .line 85
    aput v7, v15, v6

    .line 87
    aput v9, v15, v8

    .line 89
    aput v11, v15, v10

    .line 91
    aput v13, v15, v12

    .line 93
    aput v0, v15, v14

    .line 95
    return-object v15
.end method

.method public static synthetic g(Lcom/google/android/material/search/f0$g;Landroid/animation/ValueAnimator;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/Float;

    .line 13
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 20
    iget-object p0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 22
    invoke-static {p0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Lcom/google/android/material/search/SearchBar;->R1()Landroid/widget/TextView;

    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/lang/Float;

    .line 36
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 39
    move-result p1

    .line 40
    const/high16 v0, 0x3f800000    # 1.0f

    .line 42
    sub-float/2addr v0, p1

    .line 43
    invoke-virtual {p0, v0}, Landroid/view/View;->setAlpha(F)V

    .line 46
    return-void
.end method

.method public static synthetic h(Lcom/google/android/material/search/f0$g;Landroid/graphics/Rect;Landroid/animation/ValueAnimator;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    move-result-object p2

    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 10
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 13
    move-result p2

    .line 14
    iput p2, p1, Landroid/graphics/Rect;->right:I

    .line 16
    iget-object p0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 18
    invoke-static {p0}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0, p1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 25
    return-void
.end method

.method public static synthetic i(Lcom/google/android/material/search/f0$g;F[FLandroid/graphics/Rect;Landroid/animation/ValueAnimator;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p4}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 7
    move-result p4

    .line 8
    invoke-direct {p0, p1, p2, p4}, Lcom/google/android/material/search/f0$g;->E(F[FF)[F

    .line 11
    move-result-object p1

    .line 12
    iget-object p0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 14
    invoke-static {p0}, Lcom/google/android/material/search/f0;->q(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0, p3, p1}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->d(Landroid/graphics/Rect;[F)V

    .line 21
    return-void
.end method

.method private j(Landroid/animation/AnimatorSet;)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 6
    invoke-static {v3}, Lcom/google/android/material/search/f0;->k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 9
    move-result-object v3

    .line 10
    invoke-static {v3}, Lcom/google/android/material/internal/d0;->b(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 13
    move-result-object v3

    .line 14
    if-nez v3, :cond_0

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v4, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 19
    invoke-static {v4}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 22
    move-result-object v4

    .line 23
    invoke-static {v4}, Lcom/google/android/material/internal/d0;->b(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 26
    move-result-object v4

    .line 27
    iget-object v5, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 29
    invoke-static {v5, v4, v3}, Lcom/google/android/material/search/f0;->s(Lcom/google/android/material/search/f0;Landroid/view/View;Landroid/view/View;)I

    .line 32
    move-result v4

    .line 33
    int-to-float v4, v4

    .line 34
    const/4 v5, 0x0

    .line 35
    new-array v6, v0, [F

    .line 37
    aput v4, v6, v2

    .line 39
    aput v5, v6, v1

    .line 41
    invoke-static {v6}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 44
    move-result-object v4

    .line 45
    new-array v6, v1, [Landroid/view/View;

    .line 47
    aput-object v3, v6, v2

    .line 49
    invoke-static {v6}, Lcom/google/android/material/internal/r;->n([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v4, v6}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 56
    invoke-direct {p0}, Lcom/google/android/material/search/f0$g;->w()I

    .line 59
    move-result v6

    .line 60
    int-to-float v6, v6

    .line 61
    new-array v7, v0, [F

    .line 63
    aput v6, v7, v2

    .line 65
    aput v5, v7, v1

    .line 67
    invoke-static {v7}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 70
    move-result-object v5

    .line 71
    new-array v6, v1, [Landroid/view/View;

    .line 73
    aput-object v3, v6, v2

    .line 75
    invoke-static {v6}, Lcom/google/android/material/internal/r;->p([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v5, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 82
    new-array v0, v0, [Landroid/animation/Animator;

    .line 84
    aput-object v4, v0, v2

    .line 86
    aput-object v5, v0, v1

    .line 88
    invoke-virtual {p1, v0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 91
    return-void
.end method

.method private k(Landroid/animation/AnimatorSet;)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 6
    invoke-static {v3}, Lcom/google/android/material/search/f0;->k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 9
    move-result-object v3

    .line 10
    invoke-static {v3}, Lcom/google/android/material/internal/d0;->e(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    .line 13
    move-result-object v3

    .line 14
    if-nez v3, :cond_0

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v4, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 19
    invoke-static {v4}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 22
    move-result-object v4

    .line 23
    invoke-static {v4}, Lcom/google/android/material/internal/d0;->e(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    .line 26
    move-result-object v4

    .line 27
    iget-object v5, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 29
    invoke-static {v5, v4, v3}, Lcom/google/android/material/search/f0;->s(Lcom/google/android/material/search/f0;Landroid/view/View;Landroid/view/View;)I

    .line 32
    move-result v4

    .line 33
    int-to-float v4, v4

    .line 34
    const/4 v5, 0x0

    .line 35
    new-array v6, v0, [F

    .line 37
    aput v4, v6, v2

    .line 39
    aput v5, v6, v1

    .line 41
    invoke-static {v6}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 44
    move-result-object v4

    .line 45
    new-array v6, v1, [Landroid/view/View;

    .line 47
    aput-object v3, v6, v2

    .line 49
    invoke-static {v6}, Lcom/google/android/material/internal/r;->n([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v4, v6}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 56
    invoke-direct {p0}, Lcom/google/android/material/search/f0$g;->w()I

    .line 59
    move-result v6

    .line 60
    int-to-float v6, v6

    .line 61
    new-array v7, v0, [F

    .line 63
    aput v6, v7, v2

    .line 65
    aput v5, v7, v1

    .line 67
    invoke-static {v7}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 70
    move-result-object v5

    .line 71
    new-array v6, v1, [Landroid/view/View;

    .line 73
    aput-object v3, v6, v2

    .line 75
    invoke-static {v6}, Lcom/google/android/material/internal/r;->p([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v5, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 82
    new-array v0, v0, [Landroid/animation/Animator;

    .line 84
    aput-object v4, v0, v2

    .line 86
    aput-object v5, v0, v1

    .line 88
    invoke-virtual {p1, v0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 91
    return-void
.end method

.method private l(Landroid/animation/AnimatorSet;)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 4
    invoke-static {v1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_1

    .line 10
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 12
    invoke-static {v1}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 19
    move-result-object v1

    .line 20
    iget-object v2, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 22
    invoke-static {v2}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Lcom/google/android/material/search/SearchBar;->P1()Ljava/lang/CharSequence;

    .line 29
    move-result-object v2

    .line 30
    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v1, Landroid/graphics/Rect;

    .line 39
    iget-object v2, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 41
    invoke-static {v2}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 48
    move-result v2

    .line 49
    iget-object v3, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 51
    invoke-static {v3}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 58
    move-result v3

    .line 59
    invoke-direct {v1, v0, v0, v2, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 62
    iget-object v2, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 64
    invoke-static {v2}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v2}, Lcom/google/android/material/search/SearchBar;->R1()Landroid/widget/TextView;

    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 75
    move-result v2

    .line 76
    iget-object v3, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 78
    invoke-static {v3}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 85
    move-result v3

    .line 86
    filled-new-array {v2, v3}, [I

    .line 89
    move-result-object v2

    .line 90
    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 93
    move-result-object v2

    .line 94
    new-instance v3, Lcom/google/android/material/search/m0;

    .line 96
    invoke-direct {v3, p0, v1}, Lcom/google/android/material/search/m0;-><init>(Lcom/google/android/material/search/f0$g;Landroid/graphics/Rect;)V

    .line 99
    invoke-virtual {v2, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 102
    const/4 v1, 0x1

    .line 103
    new-array v1, v1, [Landroid/animation/Animator;

    .line 105
    aput-object v2, v1, v0

    .line 107
    invoke-virtual {p1, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 110
    :cond_1
    :goto_0
    return-void
.end method

.method private m(Landroid/animation/AnimatorSet;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 11
    invoke-static {v0}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 21
    invoke-static {v1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchBar;->P1()Ljava/lang/CharSequence;

    .line 28
    move-result-object v1

    .line 29
    invoke-static {v0, v1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x2

    .line 37
    new-array v0, v0, [F

    .line 39
    fill-array-data v0, :array_0

    .line 42
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Lcom/google/android/material/search/k0;

    .line 48
    invoke-direct {v1, p0}, Lcom/google/android/material/search/k0;-><init>(Lcom/google/android/material/search/f0$g;)V

    .line 51
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 54
    const/4 v1, 0x1

    .line 55
    new-array v1, v1, [Landroid/animation/Animator;

    .line 57
    const/4 v2, 0x0

    .line 58
    aput-object v0, v1, v2

    .line 60
    invoke-virtual {p1, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 63
    :cond_1
    :goto_0
    return-void

    .line 39
    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private n(Z)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [F

    .line 4
    fill-array-data v0, :array_0

    .line 7
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 10
    move-result-object v0

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-wide/16 v1, 0x12c

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-wide/16 v1, 0xfa

    .line 18
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 21
    sget-object v1, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 23
    invoke-static {p1, v1}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 30
    iget-object p1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 32
    invoke-static {p1}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->S()Z

    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 42
    iget-object p1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 44
    invoke-static {p1}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Lcom/google/android/material/internal/d0;->b(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 51
    move-result-object p1

    .line 52
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 54
    invoke-static {v1}, Lcom/google/android/material/search/f0;->k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 57
    move-result-object v1

    .line 58
    invoke-static {v1}, Lcom/google/android/material/internal/d0;->b(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 61
    move-result-object v1

    .line 62
    new-instance v2, Lcom/google/android/material/internal/j;

    .line 64
    invoke-direct {v2, p1, v1}, Lcom/google/android/material/internal/j;-><init>(Landroid/view/View;Landroid/view/View;)V

    .line 67
    invoke-virtual {v0, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 70
    :cond_1
    return-object v0

    .line 4
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private o(Z)Landroid/animation/AnimatorSet;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 6
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0$g;->k(Landroid/animation/AnimatorSet;)V

    .line 9
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0$g;->j(Landroid/animation/AnimatorSet;)V

    .line 12
    if-eqz p1, :cond_0

    .line 14
    const-wide/16 v1, 0x12c

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide/16 v1, 0xfa

    .line 19
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 22
    sget-object v1, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 24
    invoke-static {p1, v1}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 31
    return-object v0
.end method

.method private p(Z)Landroid/animation/Animator;
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [F

    .line 4
    fill-array-data v1, :array_0

    .line 7
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 10
    move-result-object v1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-wide/16 v2, 0x96

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-wide/16 v2, 0x53

    .line 18
    :goto_0
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 21
    if-eqz p1, :cond_1

    .line 23
    const-wide/16 v2, 0x4b

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const-wide/16 v2, 0x0

    .line 28
    :goto_1
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 31
    sget-object v2, Lcom/google/android/material/animation/c;->a:Landroid/animation/TimeInterpolator;

    .line 33
    invoke-static {p1, v2}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v1, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 40
    iget-object p1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 42
    invoke-static {p1}, Lcom/google/android/material/search/f0;->n(Lcom/google/android/material/search/f0;)Landroid/view/View;

    .line 45
    move-result-object p1

    .line 46
    iget-object v2, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 48
    invoke-static {v2}, Lcom/google/android/material/search/f0;->o(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 51
    move-result-object v2

    .line 52
    new-array v0, v0, [Landroid/view/View;

    .line 54
    const/4 v3, 0x0

    .line 55
    aput-object p1, v0, v3

    .line 57
    const/4 p1, 0x1

    .line 58
    aput-object v2, v0, p1

    .line 60
    invoke-static {v0}, Lcom/google/android/material/internal/r;->f([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v1, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 67
    return-object v1

    .line 4
    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private q(Z)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 6
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->p(Z)Landroid/animation/Animator;

    .line 9
    move-result-object v1

    .line 10
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->s(Z)Landroid/animation/Animator;

    .line 13
    move-result-object v2

    .line 14
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->r(Z)Landroid/animation/Animator;

    .line 17
    move-result-object p1

    .line 18
    filled-new-array {v1, v2, p1}, [Landroid/animation/Animator;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 25
    return-object v0
.end method

.method private r(Z)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [F

    .line 4
    fill-array-data v0, :array_0

    .line 7
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 10
    move-result-object v0

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-wide/16 v1, 0x12c

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-wide/16 v1, 0xfa

    .line 18
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 21
    sget-object v1, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 23
    invoke-static {p1, v1}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 30
    iget-object p1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 32
    invoke-static {p1}, Lcom/google/android/material/search/f0;->o(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 35
    move-result-object p1

    .line 36
    const/4 v1, 0x1

    .line 37
    new-array v1, v1, [Landroid/view/View;

    .line 39
    const/4 v2, 0x0

    .line 40
    aput-object p1, v1, v2

    .line 42
    invoke-static {v1}, Lcom/google/android/material/internal/r;->h([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 49
    return-object v0

    .line 4
    nop

    :array_0
    .array-data 4
        0x3f733333    # 0.95f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private s(Z)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->o(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 10
    move-result v0

    .line 11
    int-to-float v0, v0

    .line 12
    const v1, 0x3d4cccd0    # 0.050000012f

    .line 15
    mul-float/2addr v0, v1

    .line 16
    const/high16 v1, 0x40000000    # 2.0f

    .line 18
    div-float/2addr v0, v1

    .line 19
    const/4 v1, 0x2

    .line 20
    new-array v1, v1, [F

    .line 22
    const/4 v2, 0x0

    .line 23
    aput v0, v1, v2

    .line 25
    const/4 v0, 0x0

    .line 26
    const/4 v2, 0x1

    .line 27
    aput v0, v1, v2

    .line 29
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 32
    move-result-object v0

    .line 33
    if-eqz p1, :cond_0

    .line 35
    const-wide/16 v1, 0x12c

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const-wide/16 v1, 0xfa

    .line 40
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 43
    sget-object v1, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 45
    invoke-static {p1, v1}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 52
    iget-object p1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 54
    invoke-static {p1}, Lcom/google/android/material/search/f0;->n(Lcom/google/android/material/search/f0;)Landroid/view/View;

    .line 57
    move-result-object p1

    .line 58
    filled-new-array {p1}, [Landroid/view/View;

    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, Lcom/google/android/material/internal/r;->p([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 69
    return-object v0
.end method

.method private t(Z)Landroid/animation/Animator;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 9
    invoke-static {v1}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 12
    move-result-object v1

    .line 13
    invoke-direct {p0, v1}, Lcom/google/android/material/search/f0$g;->v(Landroid/view/View;)I

    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 19
    invoke-static {v2}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Landroid/view/View;->getPaddingEnd()I

    .line 26
    move-result v2

    .line 27
    iget-object v3, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 29
    invoke-static {v3}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3}, Landroid/view/View;->getPaddingEnd()I

    .line 36
    move-result v3

    .line 37
    sub-int/2addr v2, v3

    .line 38
    sub-int/2addr v1, v2

    .line 39
    invoke-direct {p0}, Lcom/google/android/material/search/f0$g;->w()I

    .line 42
    move-result v2

    .line 43
    invoke-direct {p0, p1, v0, v1, v2}, Lcom/google/android/material/search/f0$g;->C(ZLandroid/view/View;II)Landroid/animation/Animator;

    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method private u(Z)Landroid/animation/Animator;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/search/f0$g;->D(ZLandroid/view/View;)Landroid/animation/Animator;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private v(Landroid/view/View;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 7
    invoke-virtual {p1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 13
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Lcom/google/android/material/search/f0;->m(Lcom/google/android/material/search/f0;Landroid/view/View;)I

    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 23
    invoke-static {v1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Lcom/google/android/material/internal/g0;->s(Landroid/view/View;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 33
    sub-int/2addr v0, p1

    .line 34
    return v0

    .line 35
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 37
    invoke-static {v1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 44
    move-result v1

    .line 45
    add-int/2addr v1, v0

    .line 46
    add-int/2addr v1, p1

    .line 47
    iget-object p1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 49
    invoke-static {p1}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 56
    move-result p1

    .line 57
    sub-int/2addr v1, p1

    .line 58
    return v1
.end method

.method private w()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->p(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 13
    invoke-static {v1}, Lcom/google/android/material/search/f0;->p(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 20
    move-result v1

    .line 21
    div-int/lit8 v1, v1, 0x2

    .line 23
    add-int/2addr v1, v0

    .line 24
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 26
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 29
    move-result-object v2

    .line 30
    invoke-static {v0, v2}, Lcom/google/android/material/search/f0;->r(Lcom/google/android/material/search/f0;Landroid/view/View;)I

    .line 33
    move-result v0

    .line 34
    iget-object v2, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 36
    invoke-static {v2}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 43
    move-result v2

    .line 44
    div-int/lit8 v2, v2, 0x2

    .line 46
    add-int/2addr v2, v0

    .line 47
    sub-int/2addr v2, v1

    .line 48
    return v2
.end method

.method private x(Z)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->j(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 9
    invoke-static {v1}, Lcom/google/android/material/search/f0;->j(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;

    .line 12
    move-result-object v1

    .line 13
    invoke-direct {p0, v1}, Lcom/google/android/material/search/f0$g;->v(Landroid/view/View;)I

    .line 16
    move-result v1

    .line 17
    invoke-direct {p0}, Lcom/google/android/material/search/f0$g;->w()I

    .line 20
    move-result v2

    .line 21
    invoke-direct {p0, p1, v0, v1, v2}, Lcom/google/android/material/search/f0$g;->C(ZLandroid/view/View;II)Landroid/animation/Animator;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method private y(Z)Landroid/animation/Animator;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->h(Lcom/google/android/material/search/f0;)Lcom/google/android/material/motion/i;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/motion/i;->p()Landroid/graphics/Rect;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 13
    invoke-static {v1}, Lcom/google/android/material/search/f0;->h(Lcom/google/android/material/search/f0;)Lcom/google/android/material/motion/i;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/google/android/material/motion/i;->o()Landroid/graphics/Rect;

    .line 20
    move-result-object v1

    .line 21
    if-eqz v0, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 26
    invoke-static {v0}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 29
    move-result-object v0

    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-static {v0, v2}, Lcom/google/android/material/internal/g0;->e(Landroid/view/View;I)Landroid/graphics/Rect;

    .line 34
    move-result-object v0

    .line 35
    :goto_0
    if-eqz v1, :cond_1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 40
    invoke-static {v1}, Lcom/google/android/material/search/f0;->q(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 43
    move-result-object v1

    .line 44
    iget-object v2, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 46
    invoke-static {v2}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 49
    move-result-object v2

    .line 50
    invoke-static {v1, v2}, Lcom/google/android/material/internal/g0;->c(Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;

    .line 53
    move-result-object v1

    .line 54
    :goto_1
    new-instance v2, Landroid/graphics/Rect;

    .line 56
    invoke-direct {v2, v1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 59
    iget-object v3, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 61
    invoke-static {v3}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v3}, Lcom/google/android/material/search/SearchBar;->E1()F

    .line 68
    move-result v3

    .line 69
    iget-object v4, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 71
    invoke-static {v4}, Lcom/google/android/material/search/f0;->q(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v4}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->a()[F

    .line 78
    move-result-object v4

    .line 79
    iget-object v5, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 81
    invoke-static {v5}, Lcom/google/android/material/search/f0;->h(Lcom/google/android/material/search/f0;)Lcom/google/android/material/motion/i;

    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v5}, Lcom/google/android/material/motion/i;->n()[F

    .line 88
    move-result-object v5

    .line 89
    invoke-direct {p0, v4, v5}, Lcom/google/android/material/search/f0$g;->F([F[F)[F

    .line 92
    move-result-object v4

    .line 93
    new-instance v5, Lcom/google/android/material/internal/v;

    .line 95
    invoke-direct {v5, v2}, Lcom/google/android/material/internal/v;-><init>(Landroid/graphics/Rect;)V

    .line 98
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 101
    move-result-object v0

    .line 102
    invoke-static {v5, v0}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    .line 105
    move-result-object v0

    .line 106
    new-instance v1, Lcom/google/android/material/search/l0;

    .line 108
    invoke-direct {v1, p0, v3, v4, v2}, Lcom/google/android/material/search/l0;-><init>(Lcom/google/android/material/search/f0$g;F[FLandroid/graphics/Rect;)V

    .line 111
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 114
    if-eqz p1, :cond_2

    .line 116
    const-wide/16 v1, 0x12c

    .line 118
    goto :goto_2

    .line 119
    :cond_2
    const-wide/16 v1, 0xfa

    .line 121
    :goto_2
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 124
    sget-object v1, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 126
    invoke-static {p1, v1}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 133
    return-object v0
.end method

.method private z(Z)Landroid/animation/Animator;
    .locals 4

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    sget-object v0, Lcom/google/android/material/animation/c;->a:Landroid/animation/TimeInterpolator;

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 8
    :goto_0
    const/4 v1, 0x2

    .line 9
    new-array v1, v1, [F

    .line 11
    fill-array-data v1, :array_0

    .line 14
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 17
    move-result-object v1

    .line 18
    if-eqz p1, :cond_1

    .line 20
    const-wide/16 v2, 0x12c

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const-wide/16 v2, 0xfa

    .line 25
    :goto_1
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 28
    if-eqz p1, :cond_2

    .line 30
    const-wide/16 v2, 0x64

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    const-wide/16 v2, 0x0

    .line 35
    :goto_2
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 38
    invoke-static {p1, v0}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v1, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 45
    iget-object p1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 47
    invoke-static {p1}, Lcom/google/android/material/search/f0;->i(Lcom/google/android/material/search/f0;)Landroid/view/View;

    .line 50
    move-result-object p1

    .line 51
    filled-new-array {p1}, [Landroid/view/View;

    .line 54
    move-result-object p1

    .line 55
    invoke-static {p1}, Lcom/google/android/material/internal/r;->f([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v1, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 62
    return-object v1

    .line 11
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method


# virtual methods
.method public a(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 9
    :goto_0
    invoke-static {v0, p1}, Lcom/google/android/material/search/f0;->g(Lcom/google/android/material/search/f0;F)V

    .line 12
    return-void
.end method

.method public b(Z)Landroid/animation/AnimatorSet;
    .locals 13
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    new-instance v2, Landroid/animation/AnimatorSet;

    .line 5
    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 8
    iget-object v3, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 10
    invoke-static {v3}, Lcom/google/android/material/search/f0;->F(Lcom/google/android/material/search/f0;)Landroid/animation/AnimatorSet;

    .line 13
    move-result-object v3

    .line 14
    if-nez v3, :cond_0

    .line 16
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->o(Z)Landroid/animation/AnimatorSet;

    .line 19
    move-result-object v3

    .line 20
    new-array v4, v1, [Landroid/animation/Animator;

    .line 22
    aput-object v3, v4, v0

    .line 24
    invoke-virtual {v2, v4}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 27
    :cond_0
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->z(Z)Landroid/animation/Animator;

    .line 30
    move-result-object v3

    .line 31
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->y(Z)Landroid/animation/Animator;

    .line 34
    move-result-object v4

    .line 35
    iget-object v5, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 37
    invoke-static {v5, p1}, Lcom/google/android/material/search/f0;->G(Lcom/google/android/material/search/f0;Z)Landroid/animation/Animator;

    .line 40
    move-result-object v5

    .line 41
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->q(Z)Landroid/animation/Animator;

    .line 44
    move-result-object v6

    .line 45
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->x(Z)Landroid/animation/Animator;

    .line 48
    move-result-object v7

    .line 49
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->t(Z)Landroid/animation/Animator;

    .line 52
    move-result-object v8

    .line 53
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->n(Z)Landroid/animation/Animator;

    .line 56
    move-result-object v9

    .line 57
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->u(Z)Landroid/animation/Animator;

    .line 60
    move-result-object v10

    .line 61
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->A(Z)Landroid/animation/Animator;

    .line 64
    move-result-object v11

    .line 65
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$g;->B(Z)Landroid/animation/AnimatorSet;

    .line 68
    move-result-object p1

    .line 69
    const/16 v12, 0xa

    .line 71
    new-array v12, v12, [Landroid/animation/Animator;

    .line 73
    aput-object v3, v12, v0

    .line 75
    aput-object v4, v12, v1

    .line 77
    const/4 v0, 0x2

    .line 78
    aput-object v5, v12, v0

    .line 80
    const/4 v0, 0x3

    .line 81
    aput-object v6, v12, v0

    .line 83
    const/4 v0, 0x4

    .line 84
    aput-object v7, v12, v0

    .line 86
    const/4 v0, 0x5

    .line 87
    aput-object v8, v12, v0

    .line 89
    const/4 v0, 0x6

    .line 90
    aput-object v9, v12, v0

    .line 92
    const/4 v0, 0x7

    .line 93
    aput-object v10, v12, v0

    .line 95
    const/16 v0, 0x8

    .line 97
    aput-object v11, v12, v0

    .line 99
    const/16 v0, 0x9

    .line 101
    aput-object p1, v12, v0

    .line 103
    invoke-virtual {v2, v12}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 106
    return-object v2
.end method

.method public c(Z)Ljava/util/List;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/List<",
            "Landroidx/dynamicanimation/animation/n;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/util/ArrayList;

    .line 3
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    return-object p1
.end method

.method public d(Z)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    if-eqz p1, :cond_0

    .line 7
    move v2, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v2, 0x0

    .line 10
    :goto_0
    invoke-static {v0, v2}, Lcom/google/android/material/search/f0;->g(Lcom/google/android/material/search/f0;F)V

    .line 13
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 15
    invoke-static {v0}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 22
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 24
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 32
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->R1()Landroid/widget/TextView;

    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 43
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 45
    invoke-static {v0}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 48
    move-result-object v0

    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 53
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 55
    invoke-static {v0}, Lcom/google/android/material/search/f0;->q(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->b()V

    .line 62
    if-nez p1, :cond_2

    .line 64
    iget-object p1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 66
    invoke-static {p1}, Lcom/google/android/material/search/f0;->h(Lcom/google/android/material/search/f0;)Lcom/google/android/material/motion/i;

    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Lcom/google/android/material/motion/i;->j()V

    .line 73
    :cond_2
    return-void
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0$g;->o(Z)Landroid/animation/AnimatorSet;

    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 9
    return-void
.end method

.method public f()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->J()Landroid/view/Menu;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {v0}, Landroid/view/Menu;->clear()V

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 18
    invoke-static {v0}, Lcom/google/android/material/search/f0;->C(Lcom/google/android/material/search/f0;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 26
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 32
    invoke-static {v1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchBar;->K1()I

    .line 39
    move-result v1

    .line 40
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/Toolbar;->f0(I)V

    .line 43
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 45
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 48
    move-result-object v1

    .line 49
    invoke-static {v0, v1}, Lcom/google/android/material/search/f0;->E(Lcom/google/android/material/search/f0;Landroidx/appcompat/widget/Toolbar;)V

    .line 52
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 54
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 57
    move-result-object v0

    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 62
    return-void

    .line 63
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/search/f0$g;->a:Lcom/google/android/material/search/f0;

    .line 65
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 68
    move-result-object v0

    .line 69
    const/16 v1, 0x8

    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 74
    return-void
.end method

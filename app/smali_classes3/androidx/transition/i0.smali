.class Landroidx/transition/i0;
.super Ljava/lang/Object;
.source "TranslationAnimationCreator.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/transition/i0$a;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(Landroid/view/View;Landroidx/transition/g0;IIFFFFLandroid/animation/TimeInterpolator;Landroidx/transition/Transition;)Landroid/animation/Animator;
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 7
    move-result v3

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 11
    move-result v4

    .line 12
    iget-object v5, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 14
    sget v6, Landroidx/transition/p$a;->k:I

    .line 16
    invoke-virtual {v5, v6}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 19
    move-result-object v5

    .line 20
    check-cast v5, [I

    .line 22
    if-eqz v5, :cond_0

    .line 24
    aget p4, v5, v2

    .line 26
    sub-int/2addr p4, p2

    .line 27
    int-to-float p2, p4

    .line 28
    add-float p4, p2, v3

    .line 30
    aget p2, v5, v1

    .line 32
    sub-int/2addr p2, p3

    .line 33
    int-to-float p2, p2

    .line 34
    add-float/2addr p2, v4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move p2, p5

    .line 37
    :goto_0
    invoke-virtual {p0, p4}, Landroid/view/View;->setTranslationX(F)V

    .line 40
    invoke-virtual {p0, p2}, Landroid/view/View;->setTranslationY(F)V

    .line 43
    cmpl-float p3, p4, p6

    .line 45
    if-nez p3, :cond_1

    .line 47
    cmpl-float p3, p2, p7

    .line 49
    if-nez p3, :cond_1

    .line 51
    const/4 p0, 0x0

    .line 52
    return-object p0

    .line 53
    :cond_1
    sget-object p3, Landroid/view/View;->TRANSLATION_X:Landroid/util/Property;

    .line 55
    new-array v5, v0, [F

    .line 57
    aput p4, v5, v2

    .line 59
    aput p6, v5, v1

    .line 61
    invoke-static {p3, v5}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 64
    move-result-object p3

    .line 65
    sget-object p4, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 67
    new-array v0, v0, [F

    .line 69
    aput p2, v0, v2

    .line 71
    aput p7, v0, v1

    .line 73
    invoke-static {p4, v0}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 76
    move-result-object p2

    .line 77
    filled-new-array {p3, p2}, [Landroid/animation/PropertyValuesHolder;

    .line 80
    move-result-object p2

    .line 81
    invoke-static {p0, p2}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 84
    move-result-object p2

    .line 85
    new-instance p3, Landroidx/transition/i0$a;

    .line 87
    iget-object p1, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 89
    invoke-direct {p3, p0, p1, v3, v4}, Landroidx/transition/i0$a;-><init>(Landroid/view/View;Landroid/view/View;FF)V

    .line 92
    move-object/from16 p0, p9

    .line 94
    invoke-virtual {p0, p3}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 97
    invoke-virtual {p2, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 100
    invoke-virtual {p2, p8}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 103
    return-object p2
.end method

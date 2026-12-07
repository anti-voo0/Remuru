.class public Landroidx/transition/ChangeImageTransform;
.super Landroidx/transition/Transition;
.source "ChangeImageTransform.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/transition/ChangeImageTransform$d;
    }
.end annotation


# static fields
.field private static final F2:Ljava/lang/String;

.field private static final G2:Ljava/lang/String;

.field private static final H2:[Ljava/lang/String;

.field private static final I2:Landroid/animation/TypeEvaluator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/animation/TypeEvaluator<",
            "Landroid/graphics/Matrix;",
            ">;"
        }
    .end annotation
.end field

.field private static final J2:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/widget/ImageView;",
            "Landroid/graphics/Matrix;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "android:changeImageTransform:bounds"

    sput-object v0, Landroidx/transition/ChangeImageTransform;->G2:Ljava/lang/String;

    const-string v0, "android:changeImageTransform:matrix"

    sput-object v0, Landroidx/transition/ChangeImageTransform;->F2:Ljava/lang/String;

    .line 1
    const-string v0, "android:changeImageTransform:matrix"

    .line 3
    const-string v1, "android:changeImageTransform:bounds"

    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Landroidx/transition/ChangeImageTransform;->H2:[Ljava/lang/String;

    .line 11
    new-instance v0, Landroidx/transition/ChangeImageTransform$a;

    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    sput-object v0, Landroidx/transition/ChangeImageTransform;->I2:Landroid/animation/TypeEvaluator;

    .line 18
    new-instance v0, Landroidx/transition/ChangeImageTransform$b;

    .line 20
    const-class v1, Landroid/graphics/Matrix;

    .line 22
    const-string v2, "animatedTransform"

    .line 24
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 27
    sput-object v0, Landroidx/transition/ChangeImageTransform;->J2:Landroid/util/Property;

    .line 29
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/transition/Transition;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/transition/Transition;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private O0(Landroidx/transition/g0;Z)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 3
    instance-of v1, v0, Landroid/widget/ImageView;

    .line 5
    if-eqz v1, :cond_4

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    move-object v1, v0

    .line 15
    check-cast v1, Landroid/widget/ImageView;

    .line 17
    invoke-virtual {v1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 20
    move-result-object v2

    .line 21
    if-nez v2, :cond_1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget-object p1, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 33
    move-result v3

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 37
    move-result v4

    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 41
    move-result v0

    .line 42
    new-instance v5, Landroid/graphics/Rect;

    .line 44
    invoke-direct {v5, v2, v3, v4, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 47
    const-string v0, "android:changeImageTransform:bounds"

    .line 49
    invoke-interface {p1, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    if-eqz p2, :cond_2

    .line 54
    sget p2, Landroidx/transition/p$a;->h:I

    .line 56
    invoke-virtual {v1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 59
    move-result-object p2

    .line 60
    check-cast p2, Landroid/graphics/Matrix;

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 p2, 0x0

    .line 64
    :goto_0
    if-nez p2, :cond_3

    .line 66
    invoke-static {v1}, Landroidx/transition/ChangeImageTransform;->Q0(Landroid/widget/ImageView;)Landroid/graphics/Matrix;

    .line 69
    move-result-object p2

    .line 70
    :cond_3
    const-string v0, "android:changeImageTransform:matrix"

    .line 72
    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    :cond_4
    :goto_1
    return-void
.end method

.method private static P0(Landroid/widget/ImageView;)Landroid/graphics/Matrix;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 12
    move-result v2

    .line 13
    int-to-float v2, v2

    .line 14
    int-to-float v1, v1

    .line 15
    div-float v3, v2, v1

    .line 17
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 24
    move-result p0

    .line 25
    int-to-float p0, p0

    .line 26
    int-to-float v0, v0

    .line 27
    div-float v4, p0, v0

    .line 29
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 32
    move-result v3

    .line 33
    mul-float/2addr v1, v3

    .line 34
    mul-float/2addr v0, v3

    .line 35
    sub-float/2addr v2, v1

    .line 36
    const/high16 v1, 0x40000000    # 2.0f

    .line 38
    div-float/2addr v2, v1

    .line 39
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 42
    move-result v2

    .line 43
    sub-float/2addr p0, v0

    .line 44
    div-float/2addr p0, v1

    .line 45
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 48
    move-result p0

    .line 49
    new-instance v0, Landroid/graphics/Matrix;

    .line 51
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 54
    invoke-virtual {v0, v3, v3}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 57
    int-to-float v1, v2

    .line 58
    int-to-float p0, p0

    .line 59
    invoke-virtual {v0, v1, p0}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 62
    return-object v0
.end method

.method private static Q0(Landroid/widget/ImageView;)Landroid/graphics/Matrix;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_2

    .line 11
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 14
    move-result v0

    .line 15
    if-lez v0, :cond_2

    .line 17
    sget-object v0, Landroidx/transition/ChangeImageTransform$c;->a:[I

    .line 19
    invoke-virtual {p0}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    move-result v1

    .line 27
    aget v0, v0, v1

    .line 29
    const/4 v1, 0x1

    .line 30
    if-eq v0, v1, :cond_1

    .line 32
    const/4 v1, 0x2

    .line 33
    if-eq v0, v1, :cond_0

    .line 35
    new-instance v0, Landroid/graphics/Matrix;

    .line 37
    invoke-virtual {p0}, Landroid/widget/ImageView;->getImageMatrix()Landroid/graphics/Matrix;

    .line 40
    move-result-object p0

    .line 41
    invoke-direct {v0, p0}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 44
    return-object v0

    .line 45
    :cond_0
    invoke-static {p0}, Landroidx/transition/ChangeImageTransform;->P0(Landroid/widget/ImageView;)Landroid/graphics/Matrix;

    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_1
    invoke-static {p0}, Landroidx/transition/ChangeImageTransform;->T0(Landroid/widget/ImageView;)Landroid/graphics/Matrix;

    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_2
    new-instance v0, Landroid/graphics/Matrix;

    .line 57
    invoke-virtual {p0}, Landroid/widget/ImageView;->getImageMatrix()Landroid/graphics/Matrix;

    .line 60
    move-result-object p0

    .line 61
    invoke-direct {v0, p0}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 64
    return-object v0
.end method

.method private R0(Landroid/widget/ImageView;Landroid/graphics/Matrix;Landroid/graphics/Matrix;)Landroid/animation/ObjectAnimator;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/transition/ChangeImageTransform;->J2:Landroid/util/Property;

    .line 3
    new-instance v1, Landroidx/transition/f0$b;

    .line 5
    invoke-direct {v1}, Landroidx/transition/f0$b;-><init>()V

    .line 8
    filled-new-array {p2, p3}, [Landroid/graphics/Matrix;

    .line 11
    move-result-object p2

    .line 12
    invoke-static {p1, v0, v1, p2}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ObjectAnimator;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method private S0(Landroid/widget/ImageView;)Landroid/animation/ObjectAnimator;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/transition/ChangeImageTransform;->J2:Landroid/util/Property;

    .line 3
    sget-object v1, Landroidx/transition/ChangeImageTransform;->I2:Landroid/animation/TypeEvaluator;

    .line 5
    sget-object v2, Landroidx/transition/l;->a:Landroid/graphics/Matrix;

    .line 7
    filled-new-array {v2, v2}, [Landroid/graphics/Matrix;

    .line 10
    move-result-object v2

    .line 11
    invoke-static {p1, v0, v1, v2}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ObjectAnimator;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method private static T0(Landroid/widget/ImageView;)Landroid/graphics/Matrix;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroid/graphics/Matrix;

    .line 7
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 13
    move-result v2

    .line 14
    int-to-float v2, v2

    .line 15
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 18
    move-result v3

    .line 19
    int-to-float v3, v3

    .line 20
    div-float/2addr v2, v3

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 24
    move-result p0

    .line 25
    int-to-float p0, p0

    .line 26
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 29
    move-result v0

    .line 30
    int-to-float v0, v0

    .line 31
    div-float/2addr p0, v0

    .line 32
    invoke-virtual {v1, v2, p0}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 35
    return-object v1
.end method


# virtual methods
.method public b0()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/transition/ChangeImageTransform;->H2:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public e0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public l(Landroidx/transition/g0;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/transition/ChangeImageTransform;->O0(Landroidx/transition/g0;Z)V

    .line 5
    return-void
.end method

.method public o(Landroidx/transition/g0;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/transition/ChangeImageTransform;->O0(Landroidx/transition/g0;Z)V

    .line 5
    return-void
.end method

.method public s(Landroid/view/ViewGroup;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    if-eqz p2, :cond_a

    .line 3
    if-nez p3, :cond_0

    .line 5
    goto/16 :goto_2

    .line 7
    :cond_0
    iget-object p1, p2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 9
    const-string v0, "android:changeImageTransform:bounds"

    .line 11
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/graphics/Rect;

    .line 17
    iget-object v1, p3, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 19
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/graphics/Rect;

    .line 25
    if-eqz p1, :cond_a

    .line 27
    if-nez v0, :cond_1

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    iget-object p2, p2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 32
    const-string v1, "android:changeImageTransform:matrix"

    .line 34
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Landroid/graphics/Matrix;

    .line 40
    iget-object v2, p3, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 42
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroid/graphics/Matrix;

    .line 48
    if-nez p2, :cond_2

    .line 50
    if-eqz v1, :cond_3

    .line 52
    :cond_2
    if-eqz p2, :cond_4

    .line 54
    invoke-virtual {p2, v1}, Landroid/graphics/Matrix;->equals(Ljava/lang/Object;)Z

    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_4

    .line 60
    :cond_3
    const/4 v2, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_4
    const/4 v2, 0x0

    .line 63
    :goto_0
    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_5

    .line 69
    if-eqz v2, :cond_5

    .line 71
    goto :goto_2

    .line 72
    :cond_5
    iget-object p1, p3, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 74
    check-cast p1, Landroid/widget/ImageView;

    .line 76
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 79
    move-result-object p3

    .line 80
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 83
    move-result v0

    .line 84
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 87
    move-result p3

    .line 88
    if-lez v0, :cond_9

    .line 90
    if-gtz p3, :cond_6

    .line 92
    goto :goto_1

    .line 93
    :cond_6
    if-nez p2, :cond_7

    .line 95
    sget-object p2, Landroidx/transition/l;->a:Landroid/graphics/Matrix;

    .line 97
    :cond_7
    if-nez v1, :cond_8

    .line 99
    sget-object v1, Landroidx/transition/l;->a:Landroid/graphics/Matrix;

    .line 101
    :cond_8
    sget-object p3, Landroidx/transition/ChangeImageTransform;->J2:Landroid/util/Property;

    .line 103
    invoke-virtual {p3, p1, p2}, Landroid/util/Property;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    invoke-direct {p0, p1, p2, v1}, Landroidx/transition/ChangeImageTransform;->R0(Landroid/widget/ImageView;Landroid/graphics/Matrix;Landroid/graphics/Matrix;)Landroid/animation/ObjectAnimator;

    .line 109
    move-result-object p3

    .line 110
    new-instance v0, Landroidx/transition/ChangeImageTransform$d;

    .line 112
    invoke-direct {v0, p1, p2, v1}, Landroidx/transition/ChangeImageTransform$d;-><init>(Landroid/widget/ImageView;Landroid/graphics/Matrix;Landroid/graphics/Matrix;)V

    .line 115
    invoke-virtual {p3, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 118
    invoke-virtual {p3, v0}, Landroid/animation/Animator;->addPauseListener(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 121
    invoke-virtual {p0, v0}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 124
    return-object p3

    .line 125
    :cond_9
    :goto_1
    invoke-direct {p0, p1}, Landroidx/transition/ChangeImageTransform;->S0(Landroid/widget/ImageView;)Landroid/animation/ObjectAnimator;

    .line 128
    move-result-object p1

    .line 129
    return-object p1

    .line 130
    :cond_a
    :goto_2
    const/4 p1, 0x0

    .line 131
    return-object p1
.end method

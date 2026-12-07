.class Lcom/google/android/material/navigationrail/b;
.super Landroidx/transition/Transition;
.source "LabelMoveTransition.java"


# static fields
.field private static final F2:Ljava/lang/String;

.field private static final G2:F = -30.0f


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "NavigationRailLabelVisibility"

    sput-object v0, Lcom/google/android/material/navigationrail/b;->F2:Ljava/lang/String;

    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/transition/Transition;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic O0(Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 4
    move-result p1

    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    sub-float/2addr v0, p1

    .line 8
    const/high16 p1, -0x3e100000    # -30.0f

    .line 10
    mul-float/2addr v0, p1

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/View;->setTranslationX(F)V

    .line 14
    return-void
.end method


# virtual methods
.method public l(Landroidx/transition/g0;)V
    .locals 2
    .param p1    # Landroidx/transition/g0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 3
    iget-object p1, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p1

    .line 13
    const-string v1, "NavigationRailLabelVisibility"

    .line 15
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    return-void
.end method

.method public o(Landroidx/transition/g0;)V
    .locals 2
    .param p1    # Landroidx/transition/g0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 3
    iget-object p1, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p1

    .line 13
    const-string v1, "NavigationRailLabelVisibility"

    .line 15
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    return-void
.end method

.method public s(Landroid/view/ViewGroup;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/transition/g0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/transition/g0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p2, :cond_2

    .line 4
    if-eqz p3, :cond_2

    .line 6
    iget-object v0, p2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 8
    const-string v1, "NavigationRailLabelVisibility"

    .line 10
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_2

    .line 16
    iget-object v0, p3, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 18
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p2, p2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 27
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Ljava/lang/Integer;

    .line 33
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 36
    move-result p2

    .line 37
    const/16 v0, 0x8

    .line 39
    if-ne p2, v0, :cond_2

    .line 41
    iget-object p2, p3, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 43
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Ljava/lang/Integer;

    .line 49
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 52
    move-result p2

    .line 53
    if-eqz p2, :cond_1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-object p1, p3, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 58
    const/4 p2, 0x2

    .line 59
    new-array p2, p2, [F

    .line 61
    fill-array-data p2, :array_0

    .line 64
    invoke-static {p2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 67
    move-result-object p2

    .line 68
    new-instance p3, Lcom/google/android/material/navigationrail/a;

    .line 70
    invoke-direct {p3, p1}, Lcom/google/android/material/navigationrail/a;-><init>(Landroid/view/View;)V

    .line 73
    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 76
    return-object p2

    .line 77
    :cond_2
    :goto_0
    return-object p1

    .line 61
    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.class Lcom/google/android/material/search/f0$f;
.super Ljava/lang/Object;
.source "SearchViewAnimationHelper.java"

# interfaces
.implements Lcom/google/android/material/search/f0$e;


# annotations
.annotation build Landroidx/annotation/m1;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/search/f0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "f"
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/search/f0;


# direct methods
.method constructor <init>(Lcom/google/android/material/search/f0;)V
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
    iput-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method private A()Landroid/view/View;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Landroidx/appcompat/widget/Toolbar;

    .line 13
    if-nez v1, :cond_0

    .line 15
    const/4 v0, 0x0

    .line 16
    return-object v0

    .line 17
    :cond_0
    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    .line 19
    invoke-static {v0}, Lcom/google/android/material/internal/d0;->b(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method private B(Z)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->l(Z)Landroid/animation/ValueAnimator;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 7
    invoke-static {v1}, Lcom/google/android/material/search/f0;->v(Lcom/google/android/material/search/f0;)I

    .line 10
    move-result v1

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 15
    if-eqz p1, :cond_0

    .line 17
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 19
    invoke-static {p1}, Lcom/google/android/material/search/f0;->x(Lcom/google/android/material/search/f0;)Landroid/animation/TimeInterpolator;

    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 26
    invoke-static {p1}, Lcom/google/android/material/search/f0;->y(Lcom/google/android/material/search/f0;)Landroid/animation/TimeInterpolator;

    .line 29
    move-result-object p1

    .line 30
    :goto_0
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 33
    new-instance p1, Lcom/google/android/material/search/h0;

    .line 35
    invoke-direct {p1, p0}, Lcom/google/android/material/search/h0;-><init>(Lcom/google/android/material/search/f0$f;)V

    .line 38
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 41
    return-object v0
.end method

.method private C(Z)Landroidx/dynamicanimation/animation/n;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/search/f0$f;->H()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 8
    move v2, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v2, v1

    .line 11
    :goto_0
    if-eqz p1, :cond_1

    .line 13
    move v0, v1

    .line 14
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 16
    invoke-static {p1}, Lcom/google/android/material/search/f0;->p(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;

    .line 19
    move-result-object p1

    .line 20
    sget-object v1, Landroidx/dynamicanimation/animation/h;->o:Landroidx/dynamicanimation/animation/h$s;

    .line 22
    int-to-float v2, v2

    .line 23
    int-to-float v0, v0

    .line 24
    invoke-direct {p0, p1, v1, v2, v0}, Lcom/google/android/material/search/f0$f;->x(Landroid/view/View;Landroidx/dynamicanimation/animation/j;FF)Landroidx/dynamicanimation/animation/n;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method private D()Landroid/view/View;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Landroidx/appcompat/widget/Toolbar;

    .line 13
    if-nez v1, :cond_0

    .line 15
    const/4 v0, 0x0

    .line 16
    return-object v0

    .line 17
    :cond_0
    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    .line 19
    invoke-static {v0}, Lcom/google/android/material/internal/d0;->e(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method private E(Landroidx/appcompat/widget/Toolbar;)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/google/android/material/search/f0;->m(Lcom/google/android/material/search/f0;Landroid/view/View;)I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 13
    invoke-static {v1}, Lcom/google/android/material/search/f0;->p(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getPaddingStart()I

    .line 20
    move-result v1

    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 27
    invoke-virtual {p1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 30
    move-result p1

    .line 31
    iget-object v2, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 33
    invoke-static {v2}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 36
    move-result-object v2

    .line 37
    invoke-static {v2}, Lcom/google/android/material/internal/g0;->s(Landroid/view/View;)Z

    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_0

    .line 43
    iget-object v2, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 45
    invoke-static {v2}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 52
    move-result v2

    .line 53
    add-int/2addr v2, v0

    .line 54
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 56
    invoke-static {v0}, Lcom/google/android/material/search/f0;->p(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;

    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 63
    move-result v0

    .line 64
    sub-int/2addr v0, v1

    .line 65
    sub-int/2addr v0, p1

    .line 66
    sub-int/2addr v2, v0

    .line 67
    return v2

    .line 68
    :cond_0
    sub-int/2addr v0, v1

    .line 69
    sub-int/2addr v0, p1

    .line 70
    return v0
.end method

.method private F(Z)Landroidx/dynamicanimation/animation/n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/search/f0$f;->G(ZLandroidx/appcompat/widget/Toolbar;)Landroidx/dynamicanimation/animation/n;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private G(ZLandroidx/appcompat/widget/Toolbar;)Landroidx/dynamicanimation/animation/n;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/google/android/material/search/f0$f;->E(Landroidx/appcompat/widget/Toolbar;)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 8
    move v2, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v2, v1

    .line 11
    :goto_0
    if-eqz p1, :cond_1

    .line 13
    move v0, v1

    .line 14
    :cond_1
    sget-object p1, Landroidx/dynamicanimation/animation/h;->n:Landroidx/dynamicanimation/animation/h$s;

    .line 16
    int-to-float v1, v2

    .line 17
    int-to-float v0, v0

    .line 18
    invoke-direct {p0, p2, p1, v1, v0}, Lcom/google/android/material/search/f0$f;->x(Landroid/view/View;Landroidx/dynamicanimation/animation/j;FF)Landroidx/dynamicanimation/animation/n;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method private H()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/google/android/material/search/f0;->r(Lcom/google/android/material/search/f0;Landroid/view/View;)I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 13
    invoke-static {v1}, Lcom/google/android/material/search/f0;->k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 16
    move-result-object v2

    .line 17
    invoke-static {v1, v2}, Lcom/google/android/material/search/f0;->r(Lcom/google/android/material/search/f0;Landroid/view/View;)I

    .line 20
    move-result v1

    .line 21
    sub-int/2addr v0, v1

    .line 22
    return v0
.end method

.method private I()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->p(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 13
    invoke-static {v1}, Lcom/google/android/material/search/f0;->p(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getPaddingStart()I

    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 23
    invoke-static {v2}, Lcom/google/android/material/search/f0;->p(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Landroid/view/View;->getPaddingEnd()I

    .line 30
    move-result v2

    .line 31
    add-int/2addr v2, v1

    .line 32
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 34
    invoke-static {v1}, Lcom/google/android/material/search/f0;->k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 44
    invoke-virtual {v1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 47
    move-result v3

    .line 48
    invoke-virtual {v1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 51
    move-result v1

    .line 52
    add-int/2addr v1, v3

    .line 53
    sub-int/2addr v0, v2

    .line 54
    sub-int/2addr v0, v1

    .line 55
    return v0
.end method

.method private J(Z)Landroidx/dynamicanimation/animation/n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/search/f0$f;->K(ZLandroidx/appcompat/widget/Toolbar;)Landroidx/dynamicanimation/animation/n;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private K(ZLandroidx/appcompat/widget/Toolbar;)Landroidx/dynamicanimation/animation/n;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 10
    move-result v0

    .line 11
    invoke-direct {p0}, Lcom/google/android/material/search/f0$f;->I()I

    .line 14
    move-result v1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    move v2, v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v2, v1

    .line 20
    :goto_0
    if-eqz p1, :cond_1

    .line 22
    move v0, v1

    .line 23
    :cond_1
    invoke-direct {p0}, Lcom/google/android/material/search/f0$f;->L()Landroidx/dynamicanimation/animation/j;

    .line 26
    move-result-object v1

    .line 27
    int-to-float v2, v2

    .line 28
    int-to-float v0, v0

    .line 29
    invoke-direct {p0, p2, v1, v2, v0}, Lcom/google/android/material/search/f0$f;->x(Landroid/view/View;Landroidx/dynamicanimation/animation/j;FF)Landroidx/dynamicanimation/animation/n;

    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Lcom/google/android/material/search/g0;

    .line 35
    invoke-direct {v1, p0, p1, p2}, Lcom/google/android/material/search/g0;-><init>(Lcom/google/android/material/search/f0$f;ZLandroidx/appcompat/widget/Toolbar;)V

    .line 38
    invoke-virtual {v0, v1}, Landroidx/dynamicanimation/animation/h;->b(Landroidx/dynamicanimation/animation/h$q;)Landroidx/dynamicanimation/animation/h;

    .line 41
    return-object v0
.end method

.method private L()Landroidx/dynamicanimation/animation/j;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/dynamicanimation/animation/j<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/search/f0$f$a;

    .line 3
    const-string v1, "width"

    .line 5
    invoke-direct {v0, p0, v1}, Lcom/google/android/material/search/f0$f$a;-><init>(Lcom/google/android/material/search/f0$f;Ljava/lang/String;)V

    .line 8
    return-object v0
.end method

.method private M()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->R1()Landroid/widget/TextView;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 13
    invoke-static {v1}, Lcom/google/android/material/search/f0;->t(Lcom/google/android/material/search/f0;)Landroid/widget/TextView;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 24
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 26
    invoke-static {v1}, Lcom/google/android/material/search/f0;->t(Lcom/google/android/material/search/f0;)Landroid/widget/TextView;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0}, Landroid/widget/TextView;->getHint()Ljava/lang/CharSequence;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 37
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 39
    invoke-static {v0}, Lcom/google/android/material/search/f0;->t(Lcom/google/android/material/search/f0;)Landroid/widget/TextView;

    .line 42
    move-result-object v0

    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 47
    return-void
.end method

.method private N(Landroid/view/View;I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    move-result-object v0

    .line 5
    iput p2, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 10
    return-void
.end method

.method public static synthetic g(Lcom/google/android/material/search/f0$f;Landroid/animation/ValueAnimator;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->t(Lcom/google/android/material/search/f0;)Landroid/widget/TextView;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/Integer;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    move-result p1

    .line 17
    invoke-direct {p0, v0, p1}, Lcom/google/android/material/search/f0$f;->N(Landroid/view/View;I)V

    .line 20
    return-void
.end method

.method public static synthetic h(Lcom/google/android/material/search/f0$f;ZLandroidx/appcompat/widget/Toolbar;Landroidx/dynamicanimation/animation/h;ZFF)V
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    const/4 p1, -0x1

    .line 4
    invoke-direct {p0, p2, p1}, Lcom/google/android/material/search/f0$f;->N(Landroid/view/View;I)V

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    return-void
.end method

.method public static synthetic i(Lcom/google/android/material/search/f0$f;Landroid/animation/ValueAnimator;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Float;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    move-result p1

    .line 13
    invoke-static {p0, p1}, Lcom/google/android/material/search/f0;->u(Lcom/google/android/material/search/f0;F)V

    .line 16
    return-void
.end method

.method public static synthetic j(Lcom/google/android/material/search/f0$f;Landroid/animation/ValueAnimator;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {p0}, Lcom/google/android/material/search/f0;->k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/Float;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 20
    return-void
.end method

.method static synthetic k(Lcom/google/android/material/search/f0$f;Landroid/view/View;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/search/f0$f;->N(Landroid/view/View;I)V

    .line 4
    return-void
.end method

.method private l(Z)Landroid/animation/ValueAnimator;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    if-eqz p1, :cond_0

    .line 4
    new-array p1, v0, [F

    .line 6
    fill-array-data p1, :array_0

    .line 9
    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-array p1, v0, [F

    .line 16
    fill-array-data p1, :array_1

    .line 19
    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 6
    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 16
    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method private m(Z)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->l(Z)Landroid/animation/ValueAnimator;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 7
    invoke-static {v1}, Lcom/google/android/material/search/f0;->v(Lcom/google/android/material/search/f0;)I

    .line 10
    move-result v1

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 15
    if-eqz p1, :cond_0

    .line 17
    const-wide/16 v1, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 22
    invoke-static {v1}, Lcom/google/android/material/search/f0;->w(Lcom/google/android/material/search/f0;)I

    .line 25
    move-result v1

    .line 26
    int-to-long v1, v1

    .line 27
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 30
    if-eqz p1, :cond_1

    .line 32
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 34
    invoke-static {p1}, Lcom/google/android/material/search/f0;->x(Lcom/google/android/material/search/f0;)Landroid/animation/TimeInterpolator;

    .line 37
    move-result-object p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 41
    invoke-static {p1}, Lcom/google/android/material/search/f0;->y(Lcom/google/android/material/search/f0;)Landroid/animation/TimeInterpolator;

    .line 44
    move-result-object p1

    .line 45
    :goto_1
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 48
    new-instance p1, Lcom/google/android/material/search/i0;

    .line 50
    invoke-direct {p1, p0}, Lcom/google/android/material/search/i0;-><init>(Lcom/google/android/material/search/f0$f;)V

    .line 53
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 56
    return-object v0
.end method

.method private n(Z)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->l(Z)Landroid/animation/ValueAnimator;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 7
    invoke-static {v1}, Lcom/google/android/material/search/f0;->v(Lcom/google/android/material/search/f0;)I

    .line 10
    move-result v1

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 15
    if-eqz p1, :cond_0

    .line 17
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 19
    invoke-static {v1}, Lcom/google/android/material/search/f0;->w(Lcom/google/android/material/search/f0;)I

    .line 22
    move-result v1

    .line 23
    int-to-long v1, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-wide/16 v1, 0x0

    .line 27
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 30
    if-eqz p1, :cond_1

    .line 32
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 34
    invoke-static {p1}, Lcom/google/android/material/search/f0;->y(Lcom/google/android/material/search/f0;)Landroid/animation/TimeInterpolator;

    .line 37
    move-result-object p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 41
    invoke-static {p1}, Lcom/google/android/material/search/f0;->x(Lcom/google/android/material/search/f0;)Landroid/animation/TimeInterpolator;

    .line 44
    move-result-object p1

    .line 45
    :goto_1
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 48
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 50
    invoke-static {p1}, Lcom/google/android/material/search/f0;->o(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 53
    move-result-object p1

    .line 54
    const/4 v1, 0x1

    .line 55
    new-array v1, v1, [Landroid/view/View;

    .line 57
    const/4 v2, 0x0

    .line 58
    aput-object p1, v1, v2

    .line 60
    invoke-static {v1}, Lcom/google/android/material/internal/r;->f([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 67
    return-object v0
.end method

.method private o(Z)Landroidx/dynamicanimation/animation/n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->t(Lcom/google/android/material/search/f0;)Landroid/widget/TextView;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/search/f0$f;->z(ZLandroid/view/View;)Landroidx/dynamicanimation/animation/n;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private p(Z)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->R1()Landroid/widget/TextView;

    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {v0}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 17
    move-result-object v0

    .line 18
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 20
    if-eqz p1, :cond_1

    .line 22
    invoke-static {v1}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 25
    move-result-object v1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-static {v1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchBar;->R1()Landroid/widget/TextView;

    .line 34
    move-result-object v1

    .line 35
    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 38
    move-result v0

    .line 39
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 42
    move-result v1

    .line 43
    filled-new-array {v0, v1}, [I

    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 50
    move-result-object v0

    .line 51
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 53
    invoke-static {v1}, Lcom/google/android/material/search/f0;->v(Lcom/google/android/material/search/f0;)I

    .line 56
    move-result v1

    .line 57
    int-to-long v1, v1

    .line 58
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 61
    if-eqz p1, :cond_2

    .line 63
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 65
    invoke-static {p1}, Lcom/google/android/material/search/f0;->x(Lcom/google/android/material/search/f0;)Landroid/animation/TimeInterpolator;

    .line 68
    move-result-object p1

    .line 69
    goto :goto_2

    .line 70
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 72
    invoke-static {p1}, Lcom/google/android/material/search/f0;->y(Lcom/google/android/material/search/f0;)Landroid/animation/TimeInterpolator;

    .line 75
    move-result-object p1

    .line 76
    :goto_2
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 79
    new-instance p1, Lcom/google/android/material/search/j0;

    .line 81
    invoke-direct {p1, p0}, Lcom/google/android/material/search/j0;-><init>(Lcom/google/android/material/search/f0$f;)V

    .line 84
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 87
    return-object v0
.end method

.method private q(Z)Landroidx/dynamicanimation/animation/n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/search/f0$f;->G(ZLandroidx/appcompat/widget/Toolbar;)Landroidx/dynamicanimation/animation/n;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private r(Z)Landroidx/dynamicanimation/animation/n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/search/f0$f;->K(ZLandroidx/appcompat/widget/Toolbar;)Landroidx/dynamicanimation/animation/n;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private s(Z)Landroidx/dynamicanimation/animation/n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/search/f0$f;->z(ZLandroid/view/View;)Landroidx/dynamicanimation/animation/n;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private u(Z)Landroid/animation/Animator;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 8
    invoke-static {v1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchBar;->B1()Lcom/google/android/material/appbar/AppBarLayout;

    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 18
    invoke-static {v2}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_5

    .line 24
    if-nez v1, :cond_0

    .line 26
    goto/16 :goto_3

    .line 28
    :cond_0
    invoke-virtual {p0, v1}, Lcom/google/android/material/search/f0$f;->y(Lcom/google/android/material/appbar/AppBarLayout;)Landroid/view/View;

    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p0, v1}, Lcom/google/android/material/search/f0$f;->t(Lcom/google/android/material/appbar/AppBarLayout;)Landroid/view/View;

    .line 35
    move-result-object v3

    .line 36
    iget-object v4, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 38
    invoke-static {v4}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 41
    move-result-object v4

    .line 42
    invoke-static {v4}, Lcom/google/android/material/internal/g0;->s(Landroid/view/View;)Z

    .line 45
    move-result v4

    .line 46
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 49
    move-result v5

    .line 50
    if-eqz v2, :cond_2

    .line 52
    invoke-static {v1, v2}, Lcom/google/android/material/internal/g0;->c(Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;

    .line 55
    move-result-object v6

    .line 56
    if-eqz v4, :cond_1

    .line 58
    iget v6, v6, Landroid/graphics/Rect;->left:I

    .line 60
    sub-int v6, v5, v6

    .line 62
    :goto_0
    int-to-float v6, v6

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    iget v6, v6, Landroid/graphics/Rect;->right:I

    .line 66
    neg-int v6, v6

    .line 67
    goto :goto_0

    .line 68
    :goto_1
    invoke-direct {p0, v2, p1, v6}, Lcom/google/android/material/search/f0$f;->w(Landroid/view/View;ZF)Landroid/animation/Animator;

    .line 71
    move-result-object v6

    .line 72
    filled-new-array {v6}, [Landroid/animation/Animator;

    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {v0, v6}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 79
    invoke-direct {p0, v2, p1}, Lcom/google/android/material/search/f0$f;->v(Landroid/view/View;Z)Landroid/animation/Animator;

    .line 82
    move-result-object v2

    .line 83
    filled-new-array {v2}, [Landroid/animation/Animator;

    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v0, v2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 90
    :cond_2
    if-eqz v3, :cond_4

    .line 92
    invoke-static {v1, v3}, Lcom/google/android/material/internal/g0;->c(Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;

    .line 95
    move-result-object v1

    .line 96
    if-eqz v4, :cond_3

    .line 98
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 100
    neg-int v1, v1

    .line 101
    int-to-float v1, v1

    .line 102
    goto :goto_2

    .line 103
    :cond_3
    iget v1, v1, Landroid/graphics/Rect;->left:I

    .line 105
    sub-int/2addr v5, v1

    .line 106
    int-to-float v1, v5

    .line 107
    :goto_2
    invoke-direct {p0, v3, p1, v1}, Lcom/google/android/material/search/f0$f;->w(Landroid/view/View;ZF)Landroid/animation/Animator;

    .line 110
    move-result-object v1

    .line 111
    filled-new-array {v1}, [Landroid/animation/Animator;

    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 118
    invoke-direct {p0, v3, p1}, Lcom/google/android/material/search/f0$f;->v(Landroid/view/View;Z)Landroid/animation/Animator;

    .line 121
    move-result-object p1

    .line 122
    filled-new-array {p1}, [Landroid/animation/Animator;

    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 129
    :cond_4
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 131
    invoke-static {p1}, Lcom/google/android/material/search/f0;->v(Lcom/google/android/material/search/f0;)I

    .line 134
    move-result p1

    .line 135
    int-to-long v1, p1

    .line 136
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 139
    sget-object p1, Lcom/google/android/material/animation/c;->a:Landroid/animation/TimeInterpolator;

    .line 141
    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 144
    :cond_5
    :goto_3
    return-object v0
.end method

.method private v(Landroid/view/View;Z)Landroid/animation/Animator;
    .locals 0

    .prologue
    .line 1
    xor-int/lit8 p2, p2, 0x1

    .line 3
    invoke-direct {p0, p2}, Lcom/google/android/material/search/f0$f;->l(Z)Landroid/animation/ValueAnimator;

    .line 6
    move-result-object p2

    .line 7
    filled-new-array {p1}, [Landroid/view/View;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lcom/google/android/material/internal/r;->f([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p2, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 18
    return-object p2
.end method

.method private w(Landroid/view/View;ZF)Landroid/animation/Animator;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 4
    move v1, v0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move v1, p3

    .line 7
    :goto_0
    if-eqz p2, :cond_1

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    move p3, v0

    .line 11
    :goto_1
    const/4 p2, 0x2

    .line 12
    new-array p2, p2, [F

    .line 14
    const/4 v0, 0x0

    .line 15
    aput v1, p2, v0

    .line 17
    const/4 v0, 0x1

    .line 18
    aput p3, p2, v0

    .line 20
    invoke-static {p2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 23
    move-result-object p2

    .line 24
    filled-new-array {p1}, [Landroid/view/View;

    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Lcom/google/android/material/internal/r;->n([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p2, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 35
    return-object p2
.end method

.method private x(Landroid/view/View;Landroidx/dynamicanimation/animation/j;FF)Landroidx/dynamicanimation/animation/n;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Landroidx/dynamicanimation/animation/j<",
            "Landroid/view/View;",
            ">;FF)",
            "Landroidx/dynamicanimation/animation/n;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/dynamicanimation/animation/n;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/dynamicanimation/animation/n;-><init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/j;)V

    .line 6
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 8
    invoke-static {p1}, Lcom/google/android/material/search/f0;->z(Lcom/google/android/material/search/f0;)Landroid/content/Context;

    .line 11
    move-result-object p1

    .line 12
    sget p2, Lk5/a$c;->la:I

    .line 14
    sget v1, Lk5/a$n;->n2:I

    .line 16
    invoke-static {p1, p2, v1}, Lcom/google/android/material/motion/k;->h(Landroid/content/Context;II)Landroidx/dynamicanimation/animation/o;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, Landroidx/dynamicanimation/animation/n;->G(Landroidx/dynamicanimation/animation/o;)Landroidx/dynamicanimation/animation/n;

    .line 23
    invoke-virtual {v0, p3}, Landroidx/dynamicanimation/animation/h;->w(F)Landroidx/dynamicanimation/animation/h;

    .line 26
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/n;->E()Landroidx/dynamicanimation/animation/o;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p4}, Landroidx/dynamicanimation/animation/o;->h(F)Landroidx/dynamicanimation/animation/o;

    .line 33
    return-object v0
.end method

.method private z(ZLandroid/view/View;)Landroidx/dynamicanimation/animation/n;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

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
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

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
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 35
    invoke-static {v1, v0, p2}, Lcom/google/android/material/search/f0;->s(Lcom/google/android/material/search/f0;Landroid/view/View;Landroid/view/View;)I

    .line 38
    move-result v1

    .line 39
    iget-object v2, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 41
    invoke-static {v2}, Lcom/google/android/material/search/f0;->k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 44
    move-result-object v2

    .line 45
    invoke-direct {p0, v2}, Lcom/google/android/material/search/f0$f;->E(Landroidx/appcompat/widget/Toolbar;)I

    .line 48
    move-result v2

    .line 49
    sub-int/2addr v1, v2

    .line 50
    int-to-float v1, v1

    .line 51
    iget-object v2, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 53
    invoke-static {v2}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 56
    move-result-object v2

    .line 57
    invoke-static {v2}, Lcom/google/android/material/internal/g0;->s(Landroid/view/View;)Z

    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_2

    .line 63
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 66
    move-result v0

    .line 67
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 70
    move-result v2

    .line 71
    sub-int/2addr v0, v2

    .line 72
    int-to-float v0, v0

    .line 73
    add-float/2addr v1, v0

    .line 74
    :cond_2
    const/4 v0, 0x0

    .line 75
    if-eqz p1, :cond_3

    .line 77
    move v2, v1

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    move v2, v0

    .line 80
    :goto_0
    if-eqz p1, :cond_4

    .line 82
    move v1, v0

    .line 83
    :cond_4
    sget-object p1, Landroidx/dynamicanimation/animation/h;->n:Landroidx/dynamicanimation/animation/h$s;

    .line 85
    invoke-direct {p0, p2, p1, v2, v1}, Lcom/google/android/material/search/f0$f;->x(Landroid/view/View;Landroidx/dynamicanimation/animation/j;FF)Landroidx/dynamicanimation/animation/n;

    .line 88
    move-result-object p1

    .line 89
    return-object p1
.end method


# virtual methods
.method public a(Z)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p1, v0}, Lcom/google/android/material/search/f0;->u(Lcom/google/android/material/search/f0;F)V

    .line 9
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 11
    invoke-static {p1}, Lcom/google/android/material/search/f0;->k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 18
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 20
    invoke-static {p1}, Lcom/google/android/material/search/f0;->o(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 27
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 29
    invoke-static {p1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 32
    move-result-object p1

    .line 33
    const/4 v0, 0x4

    .line 34
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 40
    const/high16 v0, 0x3f800000    # 1.0f

    .line 42
    invoke-static {p1, v0}, Lcom/google/android/material/search/f0;->u(Lcom/google/android/material/search/f0;F)V

    .line 45
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 47
    invoke-static {p1}, Lcom/google/android/material/search/f0;->o(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 54
    :goto_0
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 56
    invoke-static {p1}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 59
    move-result-object p1

    .line 60
    const/4 v0, 0x0

    .line 61
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 64
    return-void
.end method

.method public b(Z)Landroid/animation/AnimatorSet;
    .locals 7
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 6
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->m(Z)Landroid/animation/Animator;

    .line 9
    move-result-object v1

    .line 10
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->n(Z)Landroid/animation/Animator;

    .line 13
    move-result-object v2

    .line 14
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->B(Z)Landroid/animation/Animator;

    .line 17
    move-result-object v3

    .line 18
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->p(Z)Landroid/animation/Animator;

    .line 21
    move-result-object v4

    .line 22
    iget-object v5, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 24
    invoke-static {v5, p1}, Lcom/google/android/material/search/f0;->G(Lcom/google/android/material/search/f0;Z)Landroid/animation/Animator;

    .line 27
    move-result-object v5

    .line 28
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->u(Z)Landroid/animation/Animator;

    .line 31
    move-result-object v6

    .line 32
    filled-new-array/range {v1 .. v6}, [Landroid/animation/Animator;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 39
    return-object v0
.end method

.method public c(Z)Ljava/util/List;
    .locals 7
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
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->J(Z)Landroidx/dynamicanimation/animation/n;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->F(Z)Landroidx/dynamicanimation/animation/n;

    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->r(Z)Landroidx/dynamicanimation/animation/n;

    .line 12
    move-result-object v2

    .line 13
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->q(Z)Landroidx/dynamicanimation/animation/n;

    .line 16
    move-result-object v3

    .line 17
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->C(Z)Landroidx/dynamicanimation/animation/n;

    .line 20
    move-result-object v4

    .line 21
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->s(Z)Landroidx/dynamicanimation/animation/n;

    .line 24
    move-result-object v5

    .line 25
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0$f;->o(Z)Landroidx/dynamicanimation/animation/n;

    .line 28
    move-result-object v6

    .line 29
    filled-new-array/range {v0 .. v6}, [Landroidx/dynamicanimation/animation/n;

    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

.method public d(Z)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    invoke-static {p1, v0}, Lcom/google/android/material/search/f0;->u(Lcom/google/android/material/search/f0;F)V

    .line 10
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 12
    invoke-static {p1}, Lcom/google/android/material/search/f0;->o(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {p1, v0}, Lcom/google/android/material/search/f0;->u(Lcom/google/android/material/search/f0;F)V

    .line 26
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 28
    invoke-static {p1}, Lcom/google/android/material/search/f0;->o(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 35
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 37
    invoke-static {p1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 40
    move-result-object p1

    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 45
    :goto_0
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 47
    invoke-static {p1}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 50
    move-result-object p1

    .line 51
    const/4 v0, 0x4

    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 55
    iget-object p1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 57
    invoke-static {p1}, Lcom/google/android/material/search/f0;->t(Lcom/google/android/material/search/f0;)Landroid/widget/TextView;

    .line 60
    move-result-object p1

    .line 61
    const/4 v0, -0x2

    .line 62
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/search/f0$f;->N(Landroid/view/View;I)V

    .line 65
    return-void
.end method

.method public e()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public f()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/search/f0$f;->M()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 6
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 18
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_0

    .line 32
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 34
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 40
    invoke-static {v1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 59
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 61
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->J()Landroid/view/Menu;

    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_1

    .line 71
    invoke-interface {v0}, Landroid/view/Menu;->clear()V

    .line 74
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 76
    invoke-static {v0}, Lcom/google/android/material/search/f0;->C(Lcom/google/android/material/search/f0;)Z

    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_2

    .line 82
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 84
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 87
    move-result-object v0

    .line 88
    iget-object v1, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 90
    invoke-static {v1}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchBar;->K1()I

    .line 97
    move-result v1

    .line 98
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/Toolbar;->f0(I)V

    .line 101
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 103
    invoke-static {v0}, Lcom/google/android/material/search/f0;->B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;

    .line 106
    move-result-object v1

    .line 107
    invoke-static {v0, v1}, Lcom/google/android/material/search/f0;->E(Lcom/google/android/material/search/f0;Landroidx/appcompat/widget/Toolbar;)V

    .line 110
    :cond_2
    return-void
.end method

.method t(Lcom/google/android/material/appbar/AppBarLayout;)Landroid/view/View;
    .locals 2
    .param p1    # Lcom/google/android/material/appbar/AppBarLayout;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->H1()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, -0x1

    .line 12
    if-eq v0, v1, :cond_0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/search/f0$f;->A()Landroid/view/View;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method y(Lcom/google/android/material/appbar/AppBarLayout;)Landroid/view/View;
    .locals 2
    .param p1    # Lcom/google/android/material/appbar/AppBarLayout;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/search/f0;->D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->M1()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, -0x1

    .line 12
    if-eq v0, v1, :cond_0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/search/f0$f;->D()Landroid/view/View;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

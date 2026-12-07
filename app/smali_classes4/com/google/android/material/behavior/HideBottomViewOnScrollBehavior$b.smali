.class Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$b;
.super Landroid/animation/AnimatorListenerAdapter;
.source "HideBottomViewOnScrollBehavior.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;->U(Landroid/view/View;IJLandroid/animation/TimeInterpolator;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/view/View;

.field final synthetic b:Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;


# direct methods
.method constructor <init>(Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$b;->b:Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;

    .line 3
    iput-object p2, p0, Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$b;->a:Landroid/view/View;

    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$b;->b:Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;->R(Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;Landroid/view/ViewPropertyAnimator;)Landroid/view/ViewPropertyAnimator;

    .line 7
    iget-object p1, p0, Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$b;->b:Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;

    .line 9
    invoke-static {p1}, Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;->S(Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;)I

    .line 12
    move-result p1

    .line 13
    const/4 v0, 0x1

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    iget-object p1, p0, Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$b;->a:Landroid/view/View;

    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 24
    iget-object p1, p0, Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior$b;->a:Landroid/view/View;

    .line 26
    const/4 v0, 0x4

    .line 27
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 30
    :cond_0
    return-void
.end method

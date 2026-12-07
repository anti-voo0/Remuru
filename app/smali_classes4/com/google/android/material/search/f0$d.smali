.class Lcom/google/android/material/search/f0$d;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SearchViewAnimationHelper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/search/f0;->l0()Landroid/animation/AnimatorSet;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/animation/AnimatorSet;

.field final synthetic b:Lcom/google/android/material/search/f0;


# direct methods
.method constructor <init>(Lcom/google/android/material/search/f0;Landroid/animation/AnimatorSet;)V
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
    iput-object p1, p0, Lcom/google/android/material/search/f0$d;->b:Lcom/google/android/material/search/f0;

    .line 3
    iput-object p2, p0, Lcom/google/android/material/search/f0$d;->a:Landroid/animation/AnimatorSet;

    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/search/f0$d;->b:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/search/f0;->q(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x8

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 12
    iget-object p1, p0, Lcom/google/android/material/search/f0$d;->b:Lcom/google/android/material/search/f0;

    .line 14
    invoke-static {p1}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->O()Z

    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 24
    iget-object p1, p0, Lcom/google/android/material/search/f0$d;->b:Lcom/google/android/material/search/f0;

    .line 26
    invoke-static {p1}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Landroid/view/View;->clearFocus()V

    .line 33
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/search/f0$d;->b:Lcom/google/android/material/search/f0;

    .line 35
    invoke-static {p1}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 38
    move-result-object p1

    .line 39
    sget-object v0, Lcom/google/android/material/search/SearchView$d;->HIDDEN:Lcom/google/android/material/search/SearchView$d;

    .line 41
    invoke-virtual {p1, v0}, Lcom/google/android/material/search/SearchView;->q0(Lcom/google/android/material/search/SearchView$d;)V

    .line 44
    iget-object p1, p0, Lcom/google/android/material/search/f0$d;->b:Lcom/google/android/material/search/f0;

    .line 46
    iget-object v0, p1, Lcom/google/android/material/search/f0;->p:Landroid/animation/AnimatorSet;

    .line 48
    iget-object v1, p0, Lcom/google/android/material/search/f0$d;->a:Landroid/animation/AnimatorSet;

    .line 50
    if-ne v0, v1, :cond_1

    .line 52
    const/4 v0, 0x0

    .line 53
    iput-object v0, p1, Lcom/google/android/material/search/f0;->p:Landroid/animation/AnimatorSet;

    .line 55
    :cond_1
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/search/f0$d;->b:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Lcom/google/android/material/search/SearchView$d;->HIDING:Lcom/google/android/material/search/SearchView$d;

    .line 9
    invoke-virtual {p1, v0}, Lcom/google/android/material/search/SearchView;->q0(Lcom/google/android/material/search/SearchView$d;)V

    .line 12
    return-void
.end method

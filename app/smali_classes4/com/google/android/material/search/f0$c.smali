.class Lcom/google/android/material/search/f0$c;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SearchViewAnimationHelper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/search/f0;->n0()V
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
    iput-object p1, p0, Lcom/google/android/material/search/f0$c;->b:Lcom/google/android/material/search/f0;

    .line 3
    iput-object p2, p0, Lcom/google/android/material/search/f0$c;->a:Landroid/animation/AnimatorSet;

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
    iget-object p1, p0, Lcom/google/android/material/search/f0$c;->b:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->O()Z

    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 13
    iget-object p1, p0, Lcom/google/android/material/search/f0$c;->b:Lcom/google/android/material/search/f0;

    .line 15
    invoke-static {p1}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->c0()V

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/search/f0$c;->b:Lcom/google/android/material/search/f0;

    .line 24
    invoke-static {p1}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 27
    move-result-object p1

    .line 28
    sget-object v0, Lcom/google/android/material/search/SearchView$d;->SHOWN:Lcom/google/android/material/search/SearchView$d;

    .line 30
    invoke-virtual {p1, v0}, Lcom/google/android/material/search/SearchView;->q0(Lcom/google/android/material/search/SearchView$d;)V

    .line 33
    iget-object p1, p0, Lcom/google/android/material/search/f0$c;->b:Lcom/google/android/material/search/f0;

    .line 35
    iget-object v0, p1, Lcom/google/android/material/search/f0;->p:Landroid/animation/AnimatorSet;

    .line 37
    iget-object v1, p0, Lcom/google/android/material/search/f0$c;->a:Landroid/animation/AnimatorSet;

    .line 39
    if-ne v0, v1, :cond_1

    .line 41
    const/4 v0, 0x0

    .line 42
    iput-object v0, p1, Lcom/google/android/material/search/f0;->p:Landroid/animation/AnimatorSet;

    .line 44
    :cond_1
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/search/f0$c;->b:Lcom/google/android/material/search/f0;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/search/f0;->q(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 11
    iget-object p1, p0, Lcom/google/android/material/search/f0$c;->b:Lcom/google/android/material/search/f0;

    .line 13
    invoke-static {p1}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 16
    move-result-object p1

    .line 17
    sget-object v0, Lcom/google/android/material/search/SearchView$d;->SHOWING:Lcom/google/android/material/search/SearchView$d;

    .line 19
    invoke-virtual {p1, v0}, Lcom/google/android/material/search/SearchView;->q0(Lcom/google/android/material/search/SearchView$d;)V

    .line 22
    return-void
.end method

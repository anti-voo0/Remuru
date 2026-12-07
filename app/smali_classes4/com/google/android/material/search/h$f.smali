.class Lcom/google/android/material/search/h$f;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SearchBarAnimationHelper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/search/h;->l(Lcom/google/android/material/search/SearchBar;Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/search/SearchBar;

.field final synthetic b:Lcom/google/android/material/search/h;


# direct methods
.method constructor <init>(Lcom/google/android/material/search/h;Lcom/google/android/material/search/SearchBar;)V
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
    iput-object p1, p0, Lcom/google/android/material/search/h$f;->b:Lcom/google/android/material/search/h;

    .line 3
    iput-object p2, p0, Lcom/google/android/material/search/h$f;->a:Lcom/google/android/material/search/SearchBar;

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
    iget-object p1, p0, Lcom/google/android/material/search/h$f;->a:Lcom/google/android/material/search/SearchBar;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    iget-object p1, p0, Lcom/google/android/material/search/h$f;->b:Lcom/google/android/material/search/h;

    .line 9
    invoke-static {p1, v0}, Lcom/google/android/material/search/h;->g(Lcom/google/android/material/search/h;Z)Z

    .line 12
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/search/h$f;->a:Lcom/google/android/material/search/SearchBar;

    .line 3
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchBar;->D2()V

    .line 6
    return-void
.end method

.class Lcom/google/android/material/search/f0$b;
.super Ljava/lang/Object;
.source "SearchViewAnimationHelper.java"

# interfaces
.implements Lcom/google/android/material/animation/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/search/f0;->k0()Landroid/animation/AnimatorSet;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:Lcom/google/android/material/animation/b;

.field final synthetic c:Lcom/google/android/material/search/f0;


# direct methods
.method constructor <init>(Lcom/google/android/material/search/f0;ZLcom/google/android/material/animation/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/search/f0$b;->c:Lcom/google/android/material/search/f0;

    .line 3
    iput-boolean p2, p0, Lcom/google/android/material/search/f0$b;->a:Z

    .line 5
    iput-object p3, p0, Lcom/google/android/material/search/f0$b;->b:Lcom/google/android/material/animation/b;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$b;->c:Lcom/google/android/material/search/f0;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/search/f0;->u:Lcom/google/android/material/search/f0$e;

    .line 5
    iget-boolean v1, p0, Lcom/google/android/material/search/f0$b;->a:Z

    .line 7
    invoke-interface {v0, v1}, Lcom/google/android/material/search/f0$e;->a(Z)V

    .line 10
    iget-object v0, p0, Lcom/google/android/material/search/f0$b;->c:Lcom/google/android/material/search/f0;

    .line 12
    invoke-static {v0}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/google/android/material/search/SearchView$d;->HIDING:Lcom/google/android/material/search/SearchView$d;

    .line 18
    invoke-virtual {v0, v1}, Lcom/google/android/material/search/SearchView;->q0(Lcom/google/android/material/search/SearchView$d;)V

    .line 21
    return-void
.end method

.method public b()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$b;->c:Lcom/google/android/material/search/f0;

    .line 3
    iget-object v0, v0, Lcom/google/android/material/search/f0;->u:Lcom/google/android/material/search/f0$e;

    .line 5
    iget-boolean v1, p0, Lcom/google/android/material/search/f0$b;->a:Z

    .line 7
    invoke-interface {v0, v1}, Lcom/google/android/material/search/f0$e;->d(Z)V

    .line 10
    iget-object v0, p0, Lcom/google/android/material/search/f0$b;->c:Lcom/google/android/material/search/f0;

    .line 12
    invoke-static {v0}, Lcom/google/android/material/search/f0;->q(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 15
    move-result-object v0

    .line 16
    const/16 v1, 0x8

    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 21
    iget-object v0, p0, Lcom/google/android/material/search/f0$b;->c:Lcom/google/android/material/search/f0;

    .line 23
    invoke-static {v0}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->O()Z

    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 33
    iget-object v0, p0, Lcom/google/android/material/search/f0$b;->c:Lcom/google/android/material/search/f0;

    .line 35
    invoke-static {v0}, Lcom/google/android/material/search/f0;->A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 42
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/f0$b;->c:Lcom/google/android/material/search/f0;

    .line 44
    invoke-static {v0}, Lcom/google/android/material/search/f0;->f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;

    .line 47
    move-result-object v0

    .line 48
    sget-object v1, Lcom/google/android/material/search/SearchView$d;->HIDDEN:Lcom/google/android/material/search/SearchView$d;

    .line 50
    invoke-virtual {v0, v1}, Lcom/google/android/material/search/SearchView;->q0(Lcom/google/android/material/search/SearchView$d;)V

    .line 53
    iget-object v0, p0, Lcom/google/android/material/search/f0$b;->c:Lcom/google/android/material/search/f0;

    .line 55
    iget-object v1, v0, Lcom/google/android/material/search/f0;->o:Lcom/google/android/material/animation/b;

    .line 57
    iget-object v2, p0, Lcom/google/android/material/search/f0$b;->b:Lcom/google/android/material/animation/b;

    .line 59
    if-ne v1, v2, :cond_1

    .line 61
    const/4 v1, 0x0

    .line 62
    iput-object v1, v0, Lcom/google/android/material/search/f0;->o:Lcom/google/android/material/animation/b;

    .line 64
    :cond_1
    return-void
.end method

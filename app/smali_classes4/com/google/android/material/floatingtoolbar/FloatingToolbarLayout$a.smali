.class Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;
.super Ljava/lang/Object;
.source "FloatingToolbarLayout.java"

# interfaces
.implements Landroidx/core/view/d1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;


# direct methods
.method constructor <init>(Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;)V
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
    iput-object p1, p0, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;->a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/core/view/o3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;->a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;->a(Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;)Z

    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    iget-object p1, p0, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;->a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;

    .line 11
    invoke-static {p1}, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;->b(Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;)Z

    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 17
    iget-object p1, p0, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;->a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;

    .line 19
    invoke-static {p1}, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;->c(Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;)Z

    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 25
    iget-object p1, p0, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;->a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;

    .line 27
    invoke-static {p1}, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;->d(Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;)Z

    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_0

    .line 33
    return-object p2

    .line 34
    :cond_0
    const/16 p1, 0x28f

    .line 36
    invoke-virtual {p2, p1}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;->a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;

    .line 42
    iget v1, p1, Landroidx/core/graphics/m;->d:I

    .line 44
    invoke-static {v0, v1}, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;->e(Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;I)I

    .line 47
    iget-object v0, p0, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;->a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;

    .line 49
    iget v1, p1, Landroidx/core/graphics/m;->b:I

    .line 51
    invoke-static {v0, v1}, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;->f(Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;I)I

    .line 54
    iget-object v0, p0, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;->a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;

    .line 56
    iget v1, p1, Landroidx/core/graphics/m;->c:I

    .line 58
    invoke-static {v0, v1}, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;->g(Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;I)I

    .line 61
    iget-object v0, p0, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;->a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;

    .line 63
    iget p1, p1, Landroidx/core/graphics/m;->a:I

    .line 65
    invoke-static {v0, p1}, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;->h(Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;I)I

    .line 68
    iget-object p1, p0, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout$a;->a:Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;

    .line 70
    invoke-static {p1}, Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;->i(Lcom/google/android/material/floatingtoolbar/FloatingToolbarLayout;)V

    .line 73
    return-object p2
.end method

.class Landroidx/transition/ChangeBounds$h;
.super Landroidx/transition/b0;
.source "ChangeBounds.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/transition/ChangeBounds;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "h"
.end annotation


# instance fields
.field a:Z

.field final b:Landroid/view/ViewGroup;


# direct methods
.method constructor <init>(Landroid/view/ViewGroup;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/transition/ChangeBounds$h;->a:Z

    .line 7
    iput-object p1, p0, Landroidx/transition/ChangeBounds$h;->b:Landroid/view/ViewGroup;

    .line 9
    return-void
.end method


# virtual methods
.method public b(Landroidx/transition/Transition;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/transition/ChangeBounds$h;->b:Landroid/view/ViewGroup;

    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Landroidx/transition/k0;->c(Landroid/view/ViewGroup;Z)V

    .line 7
    return-void
.end method

.method public l(Landroidx/transition/Transition;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/transition/ChangeBounds$h;->b:Landroid/view/ViewGroup;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Landroidx/transition/k0;->c(Landroid/view/ViewGroup;Z)V

    .line 7
    return-void
.end method

.method public p(Landroidx/transition/Transition;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/transition/ChangeBounds$h;->a:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/transition/ChangeBounds$h;->b:Landroid/view/ViewGroup;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v0, v1}, Landroidx/transition/k0;->c(Landroid/view/ViewGroup;Z)V

    .line 11
    :cond_0
    invoke-virtual {p1, p0}, Landroidx/transition/Transition;->u0(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 14
    return-void
.end method

.method public r(Landroidx/transition/Transition;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/transition/ChangeBounds$h;->b:Landroid/view/ViewGroup;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Landroidx/transition/k0;->c(Landroid/view/ViewGroup;Z)V

    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Landroidx/transition/ChangeBounds$h;->a:Z

    .line 10
    return-void
.end method

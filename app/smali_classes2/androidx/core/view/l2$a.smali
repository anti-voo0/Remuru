.class Landroidx/core/view/l2$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "ViewPropertyAnimatorCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/core/view/l2;->u(Landroid/view/View;Landroidx/core/view/m2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/core/view/m2;

.field final synthetic b:Landroid/view/View;

.field final synthetic c:Landroidx/core/view/l2;


# direct methods
.method constructor <init>(Landroidx/core/view/l2;Landroidx/core/view/m2;Landroid/view/View;)V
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

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/view/l2$a;->c:Landroidx/core/view/l2;

    .line 3
    iput-object p2, p0, Landroidx/core/view/l2$a;->a:Landroidx/core/view/m2;

    .line 5
    iput-object p3, p0, Landroidx/core/view/l2$a;->b:Landroid/view/View;

    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/core/view/l2$a;->a:Landroidx/core/view/m2;

    .line 3
    iget-object v0, p0, Landroidx/core/view/l2$a;->b:Landroid/view/View;

    .line 5
    invoke-interface {p1, v0}, Landroidx/core/view/m2;->a(Landroid/view/View;)V

    .line 8
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/core/view/l2$a;->a:Landroidx/core/view/m2;

    .line 3
    iget-object v0, p0, Landroidx/core/view/l2$a;->b:Landroid/view/View;

    .line 5
    invoke-interface {p1, v0}, Landroidx/core/view/m2;->b(Landroid/view/View;)V

    .line 8
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/core/view/l2$a;->a:Landroidx/core/view/m2;

    .line 3
    iget-object v0, p0, Landroidx/core/view/l2$a;->b:Landroid/view/View;

    .line 5
    invoke-interface {p1, v0}, Landroidx/core/view/m2;->c(Landroid/view/View;)V

    .line 8
    return-void
.end method

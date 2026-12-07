.class public final Lcom/lzf/easyfloat/core/g$b;
.super Ljava/lang/Object;
.source "TouchUtils.kt"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/lzf/easyfloat/core/g;->h(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u0019\u0010\u0008\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0006\u00a8\u0006\n"
    }
    d2 = {
        "com/lzf/easyfloat/core/g$b",
        "Landroid/animation/Animator$AnimatorListener;",
        "Landroid/animation/Animator;",
        "animation",
        "",
        "onAnimationRepeat",
        "(Landroid/animation/Animator;)V",
        "onAnimationEnd",
        "onAnimationCancel",
        "onAnimationStart",
        "easyfloat_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x5,
        0x1
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Lcom/lzf/easyfloat/core/g;

.field final synthetic b:Landroid/view/View;


# direct methods
.method constructor <init>(Lcom/lzf/easyfloat/core/g;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/lzf/easyfloat/core/g$b;->a:Lcom/lzf/easyfloat/core/g;

    .line 3
    iput-object p2, p0, Lcom/lzf/easyfloat/core/g$b;->b:Landroid/view/View;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1
    .param p1    # Landroid/animation/Animator;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Lcom/lzf/easyfloat/core/g$b;->a:Lcom/lzf/easyfloat/core/g;

    .line 3
    iget-object v0, p0, Lcom/lzf/easyfloat/core/g$b;->b:Landroid/view/View;

    .line 5
    invoke-static {p1, v0}, Lcom/lzf/easyfloat/core/g;->b(Lcom/lzf/easyfloat/core/g;Landroid/view/View;)V

    .line 8
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1
    .param p1    # Landroid/animation/Animator;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Lcom/lzf/easyfloat/core/g$b;->a:Lcom/lzf/easyfloat/core/g;

    .line 3
    iget-object v0, p0, Lcom/lzf/easyfloat/core/g$b;->b:Landroid/view/View;

    .line 5
    invoke-static {p1, v0}, Lcom/lzf/easyfloat/core/g;->b(Lcom/lzf/easyfloat/core/g;Landroid/view/View;)V

    .line 8
    return-void
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0
    .param p1    # Landroid/animation/Animator;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1
    .param p1    # Landroid/animation/Animator;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Lcom/lzf/easyfloat/core/g$b;->a:Lcom/lzf/easyfloat/core/g;

    .line 3
    invoke-virtual {p1}, Lcom/lzf/easyfloat/core/g;->d()Lcom/lzf/easyfloat/data/FloatConfig;

    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1, v0}, Lcom/lzf/easyfloat/data/FloatConfig;->setAnim(Z)V

    .line 11
    return-void
.end method

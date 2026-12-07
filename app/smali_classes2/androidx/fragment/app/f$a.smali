.class final Landroidx/fragment/app/f$a;
.super Landroidx/fragment/app/i1$b;
.source "DefaultSpecialEffectsController.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/fragment/app/f$a;",
        "Landroidx/fragment/app/i1$b;",
        "Landroidx/fragment/app/f$b;",
        "animationInfo",
        "<init>",
        "(Landroidx/fragment/app/f$b;)V",
        "Landroid/view/ViewGroup;",
        "container",
        "",
        "d",
        "(Landroid/view/ViewGroup;)V",
        "c",
        "Landroidx/fragment/app/f$b;",
        "h",
        "()Landroidx/fragment/app/f$b;",
        "fragment_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final d:Landroidx/fragment/app/f$b;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/f$b;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/f$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "animationInfo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/fragment/app/i1$b;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/fragment/app/f$a;->d:Landroidx/fragment/app/f$b;

    .line 11
    return-void
.end method


# virtual methods
.method public c(Landroid/view/ViewGroup;)V
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "container"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/fragment/app/f$a;->d:Landroidx/fragment/app/f$b;

    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/i1$d;->h()Landroidx/fragment/app/Fragment;

    .line 15
    move-result-object v1

    .line 16
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->mView:Landroid/view/View;

    .line 18
    invoke-virtual {v1}, Landroid/view/View;->clearAnimation()V

    .line 21
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    .line 24
    iget-object p1, p0, Landroidx/fragment/app/f$a;->d:Landroidx/fragment/app/f$b;

    .line 26
    invoke-virtual {p1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p0}, Landroidx/fragment/app/i1$d;->e(Landroidx/fragment/app/i1$b;)V

    .line 33
    const/4 p1, 0x2

    .line 34
    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_0

    .line 40
    invoke-virtual {v0}, Landroidx/fragment/app/i1$d;->toString()Ljava/lang/String;

    .line 43
    :cond_0
    return-void
.end method

.method public d(Landroid/view/ViewGroup;)V
    .locals 5
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "container"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/fragment/app/f$a;->d:Landroidx/fragment/app/f$b;

    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/f$f;->b()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object p1, p0, Landroidx/fragment/app/f$a;->d:Landroidx/fragment/app/f$b;

    .line 16
    invoke-virtual {p1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p0}, Landroidx/fragment/app/i1$d;->e(Landroidx/fragment/app/i1$b;)V

    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Landroidx/fragment/app/f$a;->d:Landroidx/fragment/app/f$b;

    .line 30
    invoke-virtual {v1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Landroidx/fragment/app/i1$d;->h()Landroidx/fragment/app/Fragment;

    .line 37
    move-result-object v2

    .line 38
    iget-object v2, v2, Landroidx/fragment/app/Fragment;->mView:Landroid/view/View;

    .line 40
    iget-object v3, p0, Landroidx/fragment/app/f$a;->d:Landroidx/fragment/app/f$b;

    .line 42
    const-string v4, "context"

    .line 44
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    invoke-virtual {v3, v0}, Landroidx/fragment/app/f$b;->c(Landroid/content/Context;)Landroidx/fragment/app/v$a;

    .line 50
    move-result-object v0

    .line 51
    const-string v3, "Required value was null."

    .line 53
    if-eqz v0, :cond_4

    .line 55
    iget-object v0, v0, Landroidx/fragment/app/v$a;->a:Landroid/view/animation/Animation;

    .line 57
    if-eqz v0, :cond_3

    .line 59
    invoke-virtual {v1}, Landroidx/fragment/app/i1$d;->g()Landroidx/fragment/app/i1$d$b;

    .line 62
    move-result-object v3

    .line 63
    sget-object v4, Landroidx/fragment/app/i1$d$b;->REMOVED:Landroidx/fragment/app/i1$d$b;

    .line 65
    if-eq v3, v4, :cond_1

    .line 67
    invoke-virtual {v2, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 70
    iget-object p1, p0, Landroidx/fragment/app/f$a;->d:Landroidx/fragment/app/f$b;

    .line 72
    invoke-virtual {p1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1, p0}, Landroidx/fragment/app/i1$d;->e(Landroidx/fragment/app/i1$b;)V

    .line 79
    return-void

    .line 80
    :cond_1
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    .line 83
    new-instance v3, Landroidx/fragment/app/v$b;

    .line 85
    invoke-direct {v3, v0, p1, v2}, Landroidx/fragment/app/v$b;-><init>(Landroid/view/animation/Animation;Landroid/view/ViewGroup;Landroid/view/View;)V

    .line 88
    new-instance v0, Landroidx/fragment/app/f$a$a;

    .line 90
    invoke-direct {v0, v1, p1, v2, p0}, Landroidx/fragment/app/f$a$a;-><init>(Landroidx/fragment/app/i1$d;Landroid/view/ViewGroup;Landroid/view/View;Landroidx/fragment/app/f$a;)V

    .line 93
    invoke-virtual {v3, v0}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 96
    invoke-virtual {v2, v3}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 99
    const/4 p1, 0x2

    .line 100
    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_2

    .line 106
    invoke-virtual {v1}, Landroidx/fragment/app/i1$d;->toString()Ljava/lang/String;

    .line 109
    :cond_2
    return-void

    .line 110
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 112
    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 115
    throw p1

    .line 116
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 118
    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 121
    throw p1
.end method

.method public final h()Landroidx/fragment/app/f$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/f$a;->d:Landroidx/fragment/app/f$b;

    .line 3
    return-object v0
.end method

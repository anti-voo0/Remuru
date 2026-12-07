.class final Landroidx/fragment/app/f$c;
.super Landroidx/fragment/app/i1$b;
.source "DefaultSpecialEffectsController.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "Landroidx/fragment/app/f$c;",
        "Landroidx/fragment/app/i1$b;",
        "Landroidx/fragment/app/f$b;",
        "animatorInfo",
        "<init>",
        "(Landroidx/fragment/app/f$b;)V",
        "Landroid/view/ViewGroup;",
        "container",
        "",
        "f",
        "(Landroid/view/ViewGroup;)V",
        "Landroidx/activity/m;",
        "backEvent",
        "e",
        "(Landroidx/activity/m;Landroid/view/ViewGroup;)V",
        "d",
        "c",
        "Landroidx/fragment/app/f$b;",
        "i",
        "()Landroidx/fragment/app/f$b;",
        "Landroid/animation/AnimatorSet;",
        "Landroid/animation/AnimatorSet;",
        "h",
        "()Landroid/animation/AnimatorSet;",
        "j",
        "(Landroid/animation/AnimatorSet;)V",
        "animator",
        "",
        "b",
        "()Z",
        "isSeekingSupported",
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

.field private e:Landroid/animation/AnimatorSet;
    .annotation build Lqd/m;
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
    const-string v0, "animatorInfo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/fragment/app/i1$b;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 11
    return-void
.end method


# virtual methods
.method public b()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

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
    iget-object p1, p0, Landroidx/fragment/app/f$c;->e:Landroid/animation/AnimatorSet;

    .line 8
    if-nez p1, :cond_0

    .line 10
    iget-object p1, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 12
    invoke-virtual {p1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p0}, Landroidx/fragment/app/i1$d;->e(Landroidx/fragment/app/i1$b;)V

    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 22
    invoke-virtual {v0}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroidx/fragment/app/i1$d;->m()Z

    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 32
    sget-object v1, Landroidx/fragment/app/f$e;->a:Landroidx/fragment/app/f$e;

    .line 34
    invoke-virtual {v1, p1}, Landroidx/fragment/app/f$e;->a(Landroid/animation/AnimatorSet;)V

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->end()V

    .line 41
    :goto_0
    const/4 p1, 0x2

    .line 42
    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_2

    .line 48
    invoke-virtual {v0}, Landroidx/fragment/app/i1$d;->toString()Ljava/lang/String;

    .line 51
    :cond_2
    return-void
.end method

.method public d(Landroid/view/ViewGroup;)V
    .locals 1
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
    iget-object p1, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 8
    invoke-virtual {p1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Landroidx/fragment/app/f$c;->e:Landroid/animation/AnimatorSet;

    .line 14
    if-nez v0, :cond_0

    .line 16
    iget-object p1, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 18
    invoke-virtual {p1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, p0}, Landroidx/fragment/app/i1$d;->e(Landroidx/fragment/app/i1$b;)V

    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 29
    const/4 v0, 0x2

    .line 30
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 36
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    :cond_1
    return-void
.end method

.method public e(Landroidx/activity/m;Landroid/view/ViewGroup;)V
    .locals 8
    .param p1    # Landroidx/activity/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "backEvent"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "container"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object p2, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 13
    invoke-virtual {p2}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 16
    move-result-object p2

    .line 17
    iget-object v0, p0, Landroidx/fragment/app/f$c;->e:Landroid/animation/AnimatorSet;

    .line 19
    if-nez v0, :cond_0

    .line 21
    iget-object p1, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 23
    invoke-virtual {p1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, p0}, Landroidx/fragment/app/i1$d;->e(Landroidx/fragment/app/i1$b;)V

    .line 30
    return-void

    .line 31
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    const/16 v2, 0x22

    .line 35
    if-lt v1, v2, :cond_5

    .line 37
    invoke-virtual {p2}, Landroidx/fragment/app/i1$d;->h()Landroidx/fragment/app/Fragment;

    .line 40
    move-result-object v1

    .line 41
    iget-boolean v1, v1, Landroidx/fragment/app/Fragment;->mTransitioning:Z

    .line 43
    if-eqz v1, :cond_5

    .line 45
    const/4 v1, 0x2

    .line 46
    invoke-static {v1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_1

    .line 52
    invoke-virtual {p2}, Landroidx/fragment/app/i1$d;->toString()Ljava/lang/String;

    .line 55
    :cond_1
    sget-object v2, Landroidx/fragment/app/f$d;->a:Landroidx/fragment/app/f$d;

    .line 57
    invoke-virtual {v2, v0}, Landroidx/fragment/app/f$d;->a(Landroid/animation/AnimatorSet;)J

    .line 60
    move-result-wide v2

    .line 61
    invoke-virtual {p1}, Landroidx/activity/m;->b()F

    .line 64
    move-result p1

    .line 65
    long-to-float v4, v2

    .line 66
    mul-float/2addr p1, v4

    .line 67
    float-to-long v4, p1

    .line 68
    const-wide/16 v6, 0x0

    .line 70
    cmp-long p1, v4, v6

    .line 72
    const-wide/16 v6, 0x1

    .line 74
    if-nez p1, :cond_2

    .line 76
    move-wide v4, v6

    .line 77
    :cond_2
    cmp-long p1, v4, v2

    .line 79
    if-nez p1, :cond_3

    .line 81
    sub-long v4, v2, v6

    .line 83
    :cond_3
    invoke-static {v1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_4

    .line 89
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 92
    invoke-virtual {p2}, Landroidx/fragment/app/i1$d;->toString()Ljava/lang/String;

    .line 95
    :cond_4
    sget-object p1, Landroidx/fragment/app/f$e;->a:Landroidx/fragment/app/f$e;

    .line 97
    invoke-virtual {p1, v0, v4, v5}, Landroidx/fragment/app/f$e;->b(Landroid/animation/AnimatorSet;J)V

    .line 100
    :cond_5
    return-void
.end method

.method public f(Landroid/view/ViewGroup;)V
    .locals 7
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
    iget-object v0, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/f$f;->b()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    move-object v6, p0

    .line 15
    goto :goto_4

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 22
    const-string v2, "context"

    .line 24
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    invoke-virtual {v1, v0}, Landroidx/fragment/app/f$b;->c(Landroid/content/Context;)Landroidx/fragment/app/v$a;

    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    iget-object v0, v0, Landroidx/fragment/app/v$a;->b:Landroid/animation/AnimatorSet;

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    :goto_0
    iput-object v0, p0, Landroidx/fragment/app/f$c;->e:Landroid/animation/AnimatorSet;

    .line 39
    iget-object v0, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 41
    invoke-virtual {v0}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {v5}, Landroidx/fragment/app/i1$d;->h()Landroidx/fragment/app/Fragment;

    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v5}, Landroidx/fragment/app/i1$d;->g()Landroidx/fragment/app/i1$d$b;

    .line 52
    move-result-object v1

    .line 53
    sget-object v2, Landroidx/fragment/app/i1$d$b;->GONE:Landroidx/fragment/app/i1$d$b;

    .line 55
    if-ne v1, v2, :cond_2

    .line 57
    const/4 v1, 0x1

    .line 58
    :goto_1
    move v4, v1

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/4 v1, 0x0

    .line 61
    goto :goto_1

    .line 62
    :goto_2
    iget-object v3, v0, Landroidx/fragment/app/Fragment;->mView:Landroid/view/View;

    .line 64
    invoke-virtual {p1, v3}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    .line 67
    iget-object v0, p0, Landroidx/fragment/app/f$c;->e:Landroid/animation/AnimatorSet;

    .line 69
    if-eqz v0, :cond_3

    .line 71
    new-instance v1, Landroidx/fragment/app/f$c$a;

    .line 73
    move-object v6, p0

    .line 74
    move-object v2, p1

    .line 75
    invoke-direct/range {v1 .. v6}, Landroidx/fragment/app/f$c$a;-><init>(Landroid/view/ViewGroup;Landroid/view/View;ZLandroidx/fragment/app/i1$d;Landroidx/fragment/app/f$c;)V

    .line 78
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 81
    goto :goto_3

    .line 82
    :cond_3
    move-object v6, p0

    .line 83
    :goto_3
    iget-object p1, v6, Landroidx/fragment/app/f$c;->e:Landroid/animation/AnimatorSet;

    .line 85
    if-eqz p1, :cond_4

    .line 87
    invoke-virtual {p1, v3}, Landroid/animation/AnimatorSet;->setTarget(Ljava/lang/Object;)V

    .line 90
    :cond_4
    :goto_4
    return-void
.end method

.method public final h()Landroid/animation/AnimatorSet;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/f$c;->e:Landroid/animation/AnimatorSet;

    .line 3
    return-object v0
.end method

.method public final i()Landroidx/fragment/app/f$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/f$c;->d:Landroidx/fragment/app/f$b;

    .line 3
    return-object v0
.end method

.method public final j(Landroid/animation/AnimatorSet;)V
    .locals 0
    .param p1    # Landroid/animation/AnimatorSet;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/fragment/app/f$c;->e:Landroid/animation/AnimatorSet;

    .line 3
    return-void
.end method

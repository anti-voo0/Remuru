.class public final Landroidx/fragment/app/f$c$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "DefaultSpecialEffectsController.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/f$c;->f(Landroid/view/ViewGroup;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "androidx/fragment/app/f$c$a",
        "Landroid/animation/AnimatorListenerAdapter;",
        "Landroid/animation/Animator;",
        "anim",
        "",
        "onAnimationEnd",
        "(Landroid/animation/Animator;)V",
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
.field final synthetic a:Landroid/view/ViewGroup;

.field final synthetic b:Landroid/view/View;

.field final synthetic c:Z

.field final synthetic d:Landroidx/fragment/app/i1$d;

.field final synthetic e:Landroidx/fragment/app/f$c;


# direct methods
.method constructor <init>(Landroid/view/ViewGroup;Landroid/view/View;ZLandroidx/fragment/app/i1$d;Landroidx/fragment/app/f$c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/fragment/app/f$c$a;->a:Landroid/view/ViewGroup;

    .line 3
    iput-object p2, p0, Landroidx/fragment/app/f$c$a;->b:Landroid/view/View;

    .line 5
    iput-boolean p3, p0, Landroidx/fragment/app/f$c$a;->c:Z

    .line 7
    iput-object p4, p0, Landroidx/fragment/app/f$c$a;->d:Landroidx/fragment/app/i1$d;

    .line 9
    iput-object p5, p0, Landroidx/fragment/app/f$c$a;->e:Landroidx/fragment/app/f$c;

    .line 11
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2
    .param p1    # Landroid/animation/Animator;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "anim"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Landroidx/fragment/app/f$c$a;->a:Landroid/view/ViewGroup;

    .line 8
    iget-object v0, p0, Landroidx/fragment/app/f$c$a;->b:Landroid/view/View;

    .line 10
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    .line 13
    iget-boolean p1, p0, Landroidx/fragment/app/f$c$a;->c:Z

    .line 15
    if-nez p1, :cond_0

    .line 17
    iget-object p1, p0, Landroidx/fragment/app/f$c$a;->d:Landroidx/fragment/app/i1$d;

    .line 19
    invoke-virtual {p1}, Landroidx/fragment/app/i1$d;->g()Landroidx/fragment/app/i1$d$b;

    .line 22
    move-result-object p1

    .line 23
    sget-object v0, Landroidx/fragment/app/i1$d$b;->GONE:Landroidx/fragment/app/i1$d$b;

    .line 25
    if-ne p1, v0, :cond_1

    .line 27
    :cond_0
    iget-object p1, p0, Landroidx/fragment/app/f$c$a;->d:Landroidx/fragment/app/i1$d;

    .line 29
    invoke-virtual {p1}, Landroidx/fragment/app/i1$d;->g()Landroidx/fragment/app/i1$d$b;

    .line 32
    move-result-object p1

    .line 33
    iget-object v0, p0, Landroidx/fragment/app/f$c$a;->b:Landroid/view/View;

    .line 35
    const-string v1, "viewToAnimate"

    .line 37
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    iget-object v1, p0, Landroidx/fragment/app/f$c$a;->a:Landroid/view/ViewGroup;

    .line 42
    invoke-virtual {p1, v0, v1}, Landroidx/fragment/app/i1$d$b;->b(Landroid/view/View;Landroid/view/ViewGroup;)V

    .line 45
    :cond_1
    iget-object p1, p0, Landroidx/fragment/app/f$c$a;->e:Landroidx/fragment/app/f$c;

    .line 47
    invoke-virtual {p1}, Landroidx/fragment/app/f$c;->i()Landroidx/fragment/app/f$b;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 54
    move-result-object p1

    .line 55
    iget-object v0, p0, Landroidx/fragment/app/f$c$a;->e:Landroidx/fragment/app/f$c;

    .line 57
    invoke-virtual {p1, v0}, Landroidx/fragment/app/i1$d;->e(Landroidx/fragment/app/i1$b;)V

    .line 60
    const/4 p1, 0x2

    .line 61
    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_2

    .line 67
    iget-object p1, p0, Landroidx/fragment/app/f$c$a;->d:Landroidx/fragment/app/i1$d;

    .line 69
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    :cond_2
    return-void
.end method

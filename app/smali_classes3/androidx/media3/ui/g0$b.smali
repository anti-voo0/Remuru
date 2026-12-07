.class Landroidx/media3/ui/g0$b;
.super Landroid/animation/AnimatorListenerAdapter;
.source "PlayerControlViewLayoutManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/ui/g0;-><init>(Landroidx/media3/ui/PlayerControlView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/ui/g0;


# direct methods
.method constructor <init>(Landroidx/media3/ui/g0;)V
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
    iput-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 3
    invoke-static {p1}, Landroidx/media3/ui/g0;->q(Landroidx/media3/ui/g0;)Landroid/view/View;

    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 10
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 12
    invoke-static {p1}, Landroidx/media3/ui/g0;->q(Landroidx/media3/ui/g0;)Landroid/view/View;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 19
    :cond_0
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 21
    invoke-static {p1}, Landroidx/media3/ui/g0;->r(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 29
    invoke-static {p1}, Landroidx/media3/ui/g0;->r(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 36
    :cond_1
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 38
    invoke-static {p1}, Landroidx/media3/ui/g0;->s(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_2

    .line 44
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 46
    invoke-static {p1}, Landroidx/media3/ui/g0;->s(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 53
    :cond_2
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 55
    invoke-static {p1}, Landroidx/media3/ui/g0;->t(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_4

    .line 61
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 63
    invoke-static {p1}, Landroidx/media3/ui/g0;->t(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 66
    move-result-object p1

    .line 67
    iget-object v1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 69
    invoke-static {v1}, Landroidx/media3/ui/g0;->o(Landroidx/media3/ui/g0;)Z

    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_3

    .line 75
    goto :goto_0

    .line 76
    :cond_3
    const/4 v0, 0x4

    .line 77
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 80
    :cond_4
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 82
    invoke-static {p1}, Landroidx/media3/ui/g0;->n(Landroidx/media3/ui/g0;)Landroid/view/View;

    .line 85
    move-result-object p1

    .line 86
    instance-of p1, p1, Landroidx/media3/ui/DefaultTimeBar;

    .line 88
    if-eqz p1, :cond_5

    .line 90
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 92
    invoke-static {p1}, Landroidx/media3/ui/g0;->o(Landroidx/media3/ui/g0;)Z

    .line 95
    move-result p1

    .line 96
    if-nez p1, :cond_5

    .line 98
    iget-object p1, p0, Landroidx/media3/ui/g0$b;->a:Landroidx/media3/ui/g0;

    .line 100
    invoke-static {p1}, Landroidx/media3/ui/g0;->n(Landroidx/media3/ui/g0;)Landroid/view/View;

    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Landroidx/media3/ui/DefaultTimeBar;

    .line 106
    const-wide/16 v0, 0xfa

    .line 108
    invoke-virtual {p1, v0, v1}, Landroidx/media3/ui/DefaultTimeBar;->G(J)V

    .line 111
    :cond_5
    return-void
.end method

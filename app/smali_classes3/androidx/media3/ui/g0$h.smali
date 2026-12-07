.class Landroidx/media3/ui/g0$h;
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
    iput-object p1, p0, Landroidx/media3/ui/g0$h;->a:Landroidx/media3/ui/g0;

    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/ui/g0$h;->a:Landroidx/media3/ui/g0;

    .line 3
    invoke-static {p1}, Landroidx/media3/ui/g0;->p(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/media3/ui/g0$h;->a:Landroidx/media3/ui/g0;

    .line 11
    invoke-static {p1}, Landroidx/media3/ui/g0;->p(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 14
    move-result-object p1

    .line 15
    const/4 v0, 0x4

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 19
    :cond_0
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/ui/g0$h;->a:Landroidx/media3/ui/g0;

    .line 3
    invoke-static {p1}, Landroidx/media3/ui/g0;->y(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/media3/ui/g0$h;->a:Landroidx/media3/ui/g0;

    .line 11
    invoke-static {p1}, Landroidx/media3/ui/g0;->y(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 14
    move-result-object p1

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 19
    iget-object p1, p0, Landroidx/media3/ui/g0$h;->a:Landroidx/media3/ui/g0;

    .line 21
    invoke-static {p1}, Landroidx/media3/ui/g0;->y(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 24
    move-result-object p1

    .line 25
    iget-object v1, p0, Landroidx/media3/ui/g0$h;->a:Landroidx/media3/ui/g0;

    .line 27
    invoke-static {v1}, Landroidx/media3/ui/g0;->y(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 34
    move-result v1

    .line 35
    int-to-float v1, v1

    .line 36
    invoke-virtual {p1, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 39
    iget-object p1, p0, Landroidx/media3/ui/g0$h;->a:Landroidx/media3/ui/g0;

    .line 41
    invoke-static {p1}, Landroidx/media3/ui/g0;->y(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 44
    move-result-object p1

    .line 45
    iget-object v1, p0, Landroidx/media3/ui/g0$h;->a:Landroidx/media3/ui/g0;

    .line 47
    invoke-static {v1}, Landroidx/media3/ui/g0;->y(Landroidx/media3/ui/g0;)Landroid/view/ViewGroup;

    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 54
    move-result v1

    .line 55
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->scrollTo(II)V

    .line 58
    :cond_0
    return-void
.end method

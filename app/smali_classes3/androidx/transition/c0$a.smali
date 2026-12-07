.class Landroidx/transition/c0$a;
.super Ljava/lang/Object;
.source "TransitionManager.java"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/transition/c0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# instance fields
.field a:Landroidx/transition/Transition;

.field b:Landroid/view/ViewGroup;


# direct methods
.method constructor <init>(Landroidx/transition/Transition;Landroid/view/ViewGroup;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/transition/c0$a;->a:Landroidx/transition/Transition;

    .line 6
    iput-object p2, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 8
    return-void
.end method

.method private a()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 10
    iget-object v0, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 12
    invoke-virtual {v0, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 15
    return-void
.end method


# virtual methods
.method public onPreDraw()Z
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/transition/c0$a;->a()V

    .line 4
    sget-object v0, Landroidx/transition/c0;->f:Ljava/util/ArrayList;

    .line 6
    iget-object v1, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez v0, :cond_0

    .line 15
    return v1

    .line 16
    :cond_0
    invoke-static {}, Landroidx/transition/c0;->g()Landroidx/collection/a;

    .line 19
    move-result-object v0

    .line 20
    iget-object v2, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 22
    invoke-virtual {v0, v2}, Landroidx/collection/a;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/util/ArrayList;

    .line 28
    const/4 v3, 0x0

    .line 29
    if-nez v2, :cond_1

    .line 31
    new-instance v2, Ljava/util/ArrayList;

    .line 33
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 36
    iget-object v4, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 38
    invoke-virtual {v0, v4, v2}, Landroidx/collection/o3;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 45
    move-result v4

    .line 46
    if-lez v4, :cond_2

    .line 48
    new-instance v3, Ljava/util/ArrayList;

    .line 50
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 53
    :cond_2
    :goto_0
    iget-object v4, p0, Landroidx/transition/c0$a;->a:Landroidx/transition/Transition;

    .line 55
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    iget-object v2, p0, Landroidx/transition/c0$a;->a:Landroidx/transition/Transition;

    .line 60
    new-instance v4, Landroidx/transition/c0$a$a;

    .line 62
    invoke-direct {v4, p0, v0}, Landroidx/transition/c0$a$a;-><init>(Landroidx/transition/c0$a;Landroidx/collection/a;)V

    .line 65
    invoke-virtual {v2, v4}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 68
    iget-object v0, p0, Landroidx/transition/c0$a;->a:Landroidx/transition/Transition;

    .line 70
    iget-object v2, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 72
    const/4 v4, 0x0

    .line 73
    invoke-virtual {v0, v2, v4}, Landroidx/transition/Transition;->p(Landroid/view/ViewGroup;Z)V

    .line 76
    if-eqz v3, :cond_3

    .line 78
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 81
    move-result v0

    .line 82
    :goto_1
    if-ge v4, v0, :cond_3

    .line 84
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 87
    move-result-object v2

    .line 88
    add-int/lit8 v4, v4, 0x1

    .line 90
    check-cast v2, Landroidx/transition/Transition;

    .line 92
    iget-object v5, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 94
    invoke-virtual {v2, v5}, Landroidx/transition/Transition;->z0(Landroid/view/View;)V

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    iget-object v0, p0, Landroidx/transition/c0$a;->a:Landroidx/transition/Transition;

    .line 100
    iget-object v2, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 102
    invoke-virtual {v0, v2}, Landroidx/transition/Transition;->s0(Landroid/view/ViewGroup;)V

    .line 105
    return v1
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/transition/c0$a;->a()V

    .line 4
    sget-object p1, Landroidx/transition/c0;->f:Ljava/util/ArrayList;

    .line 6
    iget-object v0, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 8
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 11
    invoke-static {}, Landroidx/transition/c0;->g()Landroidx/collection/a;

    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 17
    invoke-virtual {p1, v0}, Landroidx/collection/a;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/util/ArrayList;

    .line 23
    if-eqz p1, :cond_0

    .line 25
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 28
    move-result v0

    .line 29
    if-lez v0, :cond_0

    .line 31
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 34
    move-result v0

    .line 35
    const/4 v1, 0x0

    .line 36
    :goto_0
    if-ge v1, v0, :cond_0

    .line 38
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v2

    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 44
    check-cast v2, Landroidx/transition/Transition;

    .line 46
    iget-object v3, p0, Landroidx/transition/c0$a;->b:Landroid/view/ViewGroup;

    .line 48
    invoke-virtual {v2, v3}, Landroidx/transition/Transition;->z0(Landroid/view/View;)V

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object p1, p0, Landroidx/transition/c0$a;->a:Landroidx/transition/Transition;

    .line 54
    const/4 v0, 0x1

    .line 55
    invoke-virtual {p1, v0}, Landroidx/transition/Transition;->q(Z)V

    .line 58
    return-void
.end method

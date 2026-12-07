.class public Landroidx/constraintlayout/motion/widget/z;
.super Ljava/lang/Object;
.source "ViewTransitionController.java"


# instance fields
.field private final a:Landroidx/constraintlayout/motion/widget/MotionLayout;

.field private b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/motion/widget/y;",
            ">;"
        }
    .end annotation
.end field

.field private c:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private d:Ljava/lang/String;

.field e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/motion/widget/y$b;",
            ">;"
        }
    .end annotation
.end field

.field f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/motion/widget/y$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->b:Ljava/util/ArrayList;

    .line 11
    const-string v0, "ViewTransitionController"

    .line 13
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->d:Ljava/lang/String;

    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->f:Ljava/util/ArrayList;

    .line 22
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 24
    return-void
.end method

.method static synthetic a(Landroidx/constraintlayout/motion/widget/z;)Landroidx/constraintlayout/motion/widget/MotionLayout;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    return-object p0
.end method

.method private i(Landroidx/constraintlayout/motion/widget/y;Z)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/y;->i()I

    .line 4
    move-result v3

    .line 5
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/y;->g()I

    .line 8
    move-result v5

    .line 9
    invoke-static {}, Landroidx/constraintlayout/widget/ConstraintLayout;->C()Landroidx/constraintlayout/widget/i;

    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/y;->i()I

    .line 16
    move-result v7

    .line 17
    new-instance v0, Landroidx/constraintlayout/motion/widget/z$a;

    .line 19
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    move v4, p2

    .line 22
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/motion/widget/z$a;-><init>(Landroidx/constraintlayout/motion/widget/z;Landroidx/constraintlayout/motion/widget/y;IZI)V

    .line 25
    invoke-virtual {v6, v7, v0}, Landroidx/constraintlayout/widget/i;->a(ILandroidx/constraintlayout/widget/i$a;)V

    .line 28
    return-void
.end method

.method private varargs n(Landroidx/constraintlayout/motion/widget/y;[Landroid/view/View;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->X0()I

    .line 6
    move-result v4

    .line 7
    iget v0, p1, Landroidx/constraintlayout/motion/widget/y;->f:I

    .line 9
    const/4 v1, 0x2

    .line 10
    if-eq v0, v1, :cond_2

    .line 12
    const/4 v0, -0x1

    .line 13
    if-ne v4, v0, :cond_0

    .line 15
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 17
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->toString()Ljava/lang/String;

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 23
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/motion/widget/MotionLayout;->U0(I)Landroidx/constraintlayout/widget/e;

    .line 26
    move-result-object v5

    .line 27
    if-nez v5, :cond_1

    .line 29
    return-void

    .line 30
    :cond_1
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 32
    move-object v2, p0

    .line 33
    move-object v1, p1

    .line 34
    move-object v6, p2

    .line 35
    invoke-virtual/range {v1 .. v6}, Landroidx/constraintlayout/motion/widget/y;->c(Landroidx/constraintlayout/motion/widget/z;Landroidx/constraintlayout/motion/widget/MotionLayout;ILandroidx/constraintlayout/widget/e;[Landroid/view/View;)V

    .line 38
    return-void

    .line 39
    :cond_2
    move-object v2, p0

    .line 40
    move-object v1, p1

    .line 41
    move-object v6, p2

    .line 42
    iget-object v3, v2, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 44
    const/4 v5, 0x0

    .line 45
    invoke-virtual/range {v1 .. v6}, Landroidx/constraintlayout/motion/widget/y;->c(Landroidx/constraintlayout/motion/widget/z;Landroidx/constraintlayout/motion/widget/MotionLayout;ILandroidx/constraintlayout/widget/e;[Landroid/view/View;)V

    .line 48
    return-void
.end method


# virtual methods
.method public b(Landroidx/constraintlayout/motion/widget/y;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->c:Ljava/util/HashSet;

    .line 9
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/y;->j()I

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x4

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/motion/widget/z;->i(Landroidx/constraintlayout/motion/widget/y;Z)V

    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/y;->j()I

    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x5

    .line 26
    if-ne v0, v1, :cond_1

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/motion/widget/z;->i(Landroidx/constraintlayout/motion/widget/y;Z)V

    .line 32
    :cond_1
    return-void
.end method

.method c(Landroidx/constraintlayout/motion/widget/y$b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->e:Ljava/util/ArrayList;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->e:Ljava/util/ArrayList;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->e:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method d()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->e:Ljava/util/ArrayList;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 19
    check-cast v3, Landroidx/constraintlayout/motion/widget/y$b;

    .line 21
    invoke-virtual {v3}, Landroidx/constraintlayout/motion/widget/y$b;->a()V

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->e:Ljava/util/ArrayList;

    .line 27
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/z;->f:Ljava/util/ArrayList;

    .line 29
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 32
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->f:Ljava/util/ArrayList;

    .line 34
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 37
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->e:Ljava/util/ArrayList;

    .line 39
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 45
    const/4 v0, 0x0

    .line 46
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->e:Ljava/util/ArrayList;

    .line 48
    :cond_2
    :goto_1
    return-void
.end method

.method e(ILandroidx/constraintlayout/motion/widget/o;)Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :cond_0
    if-ge v3, v1, :cond_1

    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 17
    check-cast v4, Landroidx/constraintlayout/motion/widget/y;

    .line 19
    invoke-virtual {v4}, Landroidx/constraintlayout/motion/widget/y;->e()I

    .line 22
    move-result v5

    .line 23
    if-ne v5, p1, :cond_0

    .line 25
    iget-object p1, v4, Landroidx/constraintlayout/motion/widget/y;->g:Landroidx/constraintlayout/motion/widget/i;

    .line 27
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/i;->a(Landroidx/constraintlayout/motion/widget/o;)V

    .line 30
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_1
    return v2
.end method

.method f(IZ)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    if-ge v2, v1, :cond_1

    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    check-cast v3, Landroidx/constraintlayout/motion/widget/y;

    .line 18
    invoke-virtual {v3}, Landroidx/constraintlayout/motion/widget/y;->e()I

    .line 21
    move-result v4

    .line 22
    if-ne v4, p1, :cond_0

    .line 24
    invoke-virtual {v3, p2}, Landroidx/constraintlayout/motion/widget/y;->n(Z)V

    .line 27
    :cond_1
    return-void
.end method

.method g()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 6
    return-void
.end method

.method h(I)Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :cond_0
    if-ge v3, v1, :cond_1

    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 17
    check-cast v4, Landroidx/constraintlayout/motion/widget/y;

    .line 19
    invoke-virtual {v4}, Landroidx/constraintlayout/motion/widget/y;->e()I

    .line 22
    move-result v5

    .line 23
    if-ne v5, p1, :cond_0

    .line 25
    invoke-virtual {v4}, Landroidx/constraintlayout/motion/widget/y;->k()Z

    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_1
    return v2
.end method

.method j(I)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    const/4 v3, 0x0

    .line 9
    if-ge v2, v1, :cond_1

    .line 11
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 17
    check-cast v4, Landroidx/constraintlayout/motion/widget/y;

    .line 19
    invoke-virtual {v4}, Landroidx/constraintlayout/motion/widget/y;->e()I

    .line 22
    move-result v5

    .line 23
    if-ne v5, p1, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move-object v4, v3

    .line 27
    :goto_0
    if-eqz v4, :cond_2

    .line 29
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/z;->c:Ljava/util/HashSet;

    .line 31
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/z;->b:Ljava/util/ArrayList;

    .line 33
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 36
    :cond_2
    return-void
.end method

.method k(Landroidx/constraintlayout/motion/widget/y$b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->f:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method l(Landroid/view/MotionEvent;)V
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->X0()I

    .line 6
    move-result v4

    .line 7
    const/4 v0, -0x1

    .line 8
    if-ne v4, v0, :cond_0

    .line 10
    goto/16 :goto_4

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->c:Ljava/util/HashSet;

    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_3

    .line 17
    new-instance v0, Ljava/util/HashSet;

    .line 19
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 22
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->c:Ljava/util/HashSet;

    .line 24
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/z;->b:Ljava/util/ArrayList;

    .line 26
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 29
    move-result v2

    .line 30
    move v3, v1

    .line 31
    :cond_1
    if-ge v3, v2, :cond_3

    .line 33
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v5

    .line 37
    add-int/lit8 v3, v3, 0x1

    .line 39
    check-cast v5, Landroidx/constraintlayout/motion/widget/y;

    .line 41
    iget-object v6, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 43
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    .line 46
    move-result v6

    .line 47
    move v7, v1

    .line 48
    :goto_0
    if-ge v7, v6, :cond_1

    .line 50
    iget-object v8, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 52
    invoke-virtual {v8, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 55
    move-result-object v8

    .line 56
    invoke-virtual {v5, v8}, Landroidx/constraintlayout/motion/widget/y;->l(Landroid/view/View;)Z

    .line 59
    move-result v9

    .line 60
    if-eqz v9, :cond_2

    .line 62
    invoke-virtual {v8}, Landroid/view/View;->getId()I

    .line 65
    iget-object v9, p0, Landroidx/constraintlayout/motion/widget/z;->c:Ljava/util/HashSet;

    .line 67
    invoke-virtual {v9, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 70
    :cond_2
    add-int/lit8 v7, v7, 0x1

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 76
    move-result v0

    .line 77
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 80
    move-result v7

    .line 81
    new-instance v8, Landroid/graphics/Rect;

    .line 83
    invoke-direct {v8}, Landroid/graphics/Rect;-><init>()V

    .line 86
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 89
    move-result p1

    .line 90
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/z;->e:Ljava/util/ArrayList;

    .line 92
    if-eqz v2, :cond_4

    .line 94
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 97
    move-result v2

    .line 98
    if-nez v2, :cond_4

    .line 100
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/z;->e:Ljava/util/ArrayList;

    .line 102
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 105
    move-result v3

    .line 106
    move v5, v1

    .line 107
    :goto_1
    if-ge v5, v3, :cond_4

    .line 109
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 112
    move-result-object v6

    .line 113
    add-int/lit8 v5, v5, 0x1

    .line 115
    check-cast v6, Landroidx/constraintlayout/motion/widget/y$b;

    .line 117
    invoke-virtual {v6, p1, v0, v7}, Landroidx/constraintlayout/motion/widget/y$b;->d(IFF)V

    .line 120
    goto :goto_1

    .line 121
    :cond_4
    if-eqz p1, :cond_5

    .line 123
    const/4 v2, 0x1

    .line 124
    if-eq p1, v2, :cond_5

    .line 126
    goto :goto_4

    .line 127
    :cond_5
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 129
    invoke-virtual {v2, v4}, Landroidx/constraintlayout/motion/widget/MotionLayout;->U0(I)Landroidx/constraintlayout/widget/e;

    .line 132
    move-result-object v5

    .line 133
    iget-object v9, p0, Landroidx/constraintlayout/motion/widget/z;->b:Ljava/util/ArrayList;

    .line 135
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 138
    move-result v10

    .line 139
    :goto_2
    if-ge v1, v10, :cond_9

    .line 141
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 144
    move-result-object v2

    .line 145
    add-int/lit8 v11, v1, 0x1

    .line 147
    move-object v1, v2

    .line 148
    check-cast v1, Landroidx/constraintlayout/motion/widget/y;

    .line 150
    invoke-virtual {v1, p1}, Landroidx/constraintlayout/motion/widget/y;->t(I)Z

    .line 153
    move-result v2

    .line 154
    if-eqz v2, :cond_8

    .line 156
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/z;->c:Ljava/util/HashSet;

    .line 158
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 161
    move-result-object v12

    .line 162
    :cond_6
    :goto_3
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 165
    move-result v2

    .line 166
    if-eqz v2, :cond_8

    .line 168
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 171
    move-result-object v2

    .line 172
    check-cast v2, Landroid/view/View;

    .line 174
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/motion/widget/y;->l(Landroid/view/View;)Z

    .line 177
    move-result v3

    .line 178
    if-nez v3, :cond_7

    .line 180
    goto :goto_3

    .line 181
    :cond_7
    invoke-virtual {v2, v8}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    .line 184
    float-to-int v3, v0

    .line 185
    float-to-int v6, v7

    .line 186
    invoke-virtual {v8, v3, v6}, Landroid/graphics/Rect;->contains(II)Z

    .line 189
    move-result v3

    .line 190
    if-eqz v3, :cond_6

    .line 192
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/z;->a:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 194
    filled-new-array {v2}, [Landroid/view/View;

    .line 197
    move-result-object v6

    .line 198
    move-object v2, p0

    .line 199
    invoke-virtual/range {v1 .. v6}, Landroidx/constraintlayout/motion/widget/y;->c(Landroidx/constraintlayout/motion/widget/z;Landroidx/constraintlayout/motion/widget/MotionLayout;ILandroidx/constraintlayout/widget/e;[Landroid/view/View;)V

    .line 202
    goto :goto_3

    .line 203
    :cond_8
    move v1, v11

    .line 204
    goto :goto_2

    .line 205
    :cond_9
    :goto_4
    return-void
.end method

.method varargs m(I[Landroid/view/View;)V
    .locals 10

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/z;->b:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :cond_0
    :goto_0
    if-ge v4, v2, :cond_3

    .line 16
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v5

    .line 20
    add-int/lit8 v4, v4, 0x1

    .line 22
    check-cast v5, Landroidx/constraintlayout/motion/widget/y;

    .line 24
    invoke-virtual {v5}, Landroidx/constraintlayout/motion/widget/y;->e()I

    .line 27
    move-result v6

    .line 28
    if-ne v6, p1, :cond_0

    .line 30
    array-length v6, p2

    .line 31
    move v7, v3

    .line 32
    :goto_1
    if-ge v7, v6, :cond_2

    .line 34
    aget-object v8, p2, v7

    .line 36
    invoke-virtual {v5, v8}, Landroidx/constraintlayout/motion/widget/y;->d(Landroid/view/View;)Z

    .line 39
    move-result v9

    .line 40
    if-eqz v9, :cond_1

    .line 42
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 51
    move-result v6

    .line 52
    if-nez v6, :cond_0

    .line 54
    new-array v6, v3, [Landroid/view/View;

    .line 56
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 59
    move-result-object v6

    .line 60
    check-cast v6, [Landroid/view/View;

    .line 62
    invoke-direct {p0, v5, v6}, Landroidx/constraintlayout/motion/widget/z;->n(Landroidx/constraintlayout/motion/widget/y;[Landroid/view/View;)V

    .line 65
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    return-void
.end method

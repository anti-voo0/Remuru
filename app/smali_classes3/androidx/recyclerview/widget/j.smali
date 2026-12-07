.class public Landroidx/recyclerview/widget/j;
.super Landroidx/recyclerview/widget/d0;
.source "DefaultItemAnimator.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/j$i;,
        Landroidx/recyclerview/widget/j$j;
    }
.end annotation


# static fields
.field private static final DEBUG:Z

.field private static sDefaultInterpolator:Landroid/animation/TimeInterpolator;


# instance fields
.field mAddAnimations:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$e0;",
            ">;"
        }
    .end annotation
.end field

.field mAdditionsList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$e0;",
            ">;>;"
        }
    .end annotation
.end field

.field mChangeAnimations:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$e0;",
            ">;"
        }
    .end annotation
.end field

.field mChangesList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/j$i;",
            ">;>;"
        }
    .end annotation
.end field

.field mMoveAnimations:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$e0;",
            ">;"
        }
    .end annotation
.end field

.field mMovesList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/j$j;",
            ">;>;"
        }
    .end annotation
.end field

.field private mPendingAdditions:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$e0;",
            ">;"
        }
    .end annotation
.end field

.field private mPendingChanges:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/j$i;",
            ">;"
        }
    .end annotation
.end field

.field private mPendingMoves:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/j$j;",
            ">;"
        }
    .end annotation
.end field

.field private mPendingRemovals:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$e0;",
            ">;"
        }
    .end annotation
.end field

.field mRemoveAnimations:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$e0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/d0;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingRemovals:Ljava/util/ArrayList;

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingAdditions:Ljava/util/ArrayList;

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingChanges:Ljava/util/ArrayList;

    .line 32
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 37
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mAdditionsList:Ljava/util/ArrayList;

    .line 39
    new-instance v0, Ljava/util/ArrayList;

    .line 41
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 44
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mMovesList:Ljava/util/ArrayList;

    .line 46
    new-instance v0, Ljava/util/ArrayList;

    .line 48
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 51
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mChangesList:Ljava/util/ArrayList;

    .line 53
    new-instance v0, Ljava/util/ArrayList;

    .line 55
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 58
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mAddAnimations:Ljava/util/ArrayList;

    .line 60
    new-instance v0, Ljava/util/ArrayList;

    .line 62
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 65
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mMoveAnimations:Ljava/util/ArrayList;

    .line 67
    new-instance v0, Ljava/util/ArrayList;

    .line 69
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 72
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mRemoveAnimations:Ljava/util/ArrayList;

    .line 74
    new-instance v0, Ljava/util/ArrayList;

    .line 76
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 79
    iput-object v0, p0, Landroidx/recyclerview/widget/j;->mChangeAnimations:Ljava/util/ArrayList;

    .line 81
    return-void
.end method

.method private animateRemoveImpl(Landroidx/recyclerview/widget/RecyclerView$e0;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Landroidx/recyclerview/widget/j;->mRemoveAnimations:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->getRemoveDuration()J

    .line 15
    move-result-wide v2

    .line 16
    invoke-virtual {v1, v2, v3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 24
    move-result-object v2

    .line 25
    new-instance v3, Landroidx/recyclerview/widget/j$d;

    .line 27
    invoke-direct {v3, p0, p1, v1, v0}, Landroidx/recyclerview/widget/j$d;-><init>(Landroidx/recyclerview/widget/j;Landroidx/recyclerview/widget/RecyclerView$e0;Landroid/view/ViewPropertyAnimator;Landroid/view/View;)V

    .line 30
    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 37
    return-void
.end method

.method private endChangeAnimation(Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView$e0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/j$i;",
            ">;",
            "Landroidx/recyclerview/widget/RecyclerView$e0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    :goto_0
    if-ltz v0, :cond_1

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/recyclerview/widget/j$i;

    .line 15
    invoke-direct {p0, v1, p2}, Landroidx/recyclerview/widget/j;->endChangeAnimationIfNecessary(Landroidx/recyclerview/widget/j$i;Landroidx/recyclerview/widget/RecyclerView$e0;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    iget-object v2, v1, Landroidx/recyclerview/widget/j$i;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 23
    if-nez v2, :cond_0

    .line 25
    iget-object v2, v1, Landroidx/recyclerview/widget/j$i;->b:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 27
    if-nez v2, :cond_0

    .line 29
    invoke-interface {p1, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 32
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
.end method

.method private endChangeAnimationIfNecessary(Landroidx/recyclerview/widget/j$i;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/recyclerview/widget/j$i;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/recyclerview/widget/j;->endChangeAnimationIfNecessary(Landroidx/recyclerview/widget/j$i;Landroidx/recyclerview/widget/RecyclerView$e0;)Z

    .line 3
    :cond_0
    iget-object v0, p1, Landroidx/recyclerview/widget/j$i;->b:Landroidx/recyclerview/widget/RecyclerView$e0;

    if-eqz v0, :cond_1

    .line 4
    invoke-direct {p0, p1, v0}, Landroidx/recyclerview/widget/j;->endChangeAnimationIfNecessary(Landroidx/recyclerview/widget/j$i;Landroidx/recyclerview/widget/RecyclerView$e0;)Z

    :cond_1
    return-void
.end method

.method private endChangeAnimationIfNecessary(Landroidx/recyclerview/widget/j$i;Landroidx/recyclerview/widget/RecyclerView$e0;)Z
    .locals 4

    .prologue
    .line 5
    iget-object v0, p1, Landroidx/recyclerview/widget/j$i;->b:Landroidx/recyclerview/widget/RecyclerView$e0;

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-ne v0, p2, :cond_0

    .line 6
    iput-object v2, p1, Landroidx/recyclerview/widget/j$i;->b:Landroidx/recyclerview/widget/RecyclerView$e0;

    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p1, Landroidx/recyclerview/widget/j$i;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    if-ne v0, p2, :cond_1

    .line 8
    iput-object v2, p1, Landroidx/recyclerview/widget/j$i;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    move v3, v1

    .line 9
    :goto_0
    iget-object p1, p2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 10
    iget-object p1, p2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationX(F)V

    .line 11
    iget-object p1, p2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 12
    invoke-virtual {p0, p2, v3}, Landroidx/recyclerview/widget/d0;->dispatchChangeFinished(Landroidx/recyclerview/widget/RecyclerView$e0;Z)V

    return v1

    :cond_1
    return v3
.end method

.method private resetAnimation(Landroidx/recyclerview/widget/RecyclerView$e0;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/recyclerview/widget/j;->sDefaultInterpolator:Landroid/animation/TimeInterpolator;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroid/animation/ValueAnimator;

    .line 7
    invoke-direct {v0}, Landroid/animation/ValueAnimator;-><init>()V

    .line 10
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->getInterpolator()Landroid/animation/TimeInterpolator;

    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Landroidx/recyclerview/widget/j;->sDefaultInterpolator:Landroid/animation/TimeInterpolator;

    .line 16
    :cond_0
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 18
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Landroidx/recyclerview/widget/j;->sDefaultInterpolator:Landroid/animation/TimeInterpolator;

    .line 24
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 27
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/j;->endAnimation(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 30
    return-void
.end method


# virtual methods
.method public animateAdd(Landroidx/recyclerview/widget/RecyclerView$e0;)Z
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/j;->resetAnimation(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 4
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 10
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingAdditions:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    const/4 p1, 0x1

    .line 16
    return p1
.end method

.method animateAddImpl(Landroidx/recyclerview/widget/RecyclerView$e0;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Landroidx/recyclerview/widget/j;->mAddAnimations:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    const/high16 v2, 0x3f800000    # 1.0f

    .line 14
    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->getAddDuration()J

    .line 21
    move-result-wide v3

    .line 22
    invoke-virtual {v2, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 25
    move-result-object v2

    .line 26
    new-instance v3, Landroidx/recyclerview/widget/j$e;

    .line 28
    invoke-direct {v3, p0, p1, v0, v1}, Landroidx/recyclerview/widget/j$e;-><init>(Landroidx/recyclerview/widget/j;Landroidx/recyclerview/widget/RecyclerView$e0;Landroid/view/View;Landroid/view/ViewPropertyAnimator;)V

    .line 31
    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 38
    return-void
.end method

.method public animateChange(Landroidx/recyclerview/widget/RecyclerView$e0;Landroidx/recyclerview/widget/RecyclerView$e0;IIII)Z
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .prologue
    .line 1
    if-ne p1, p2, :cond_0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move v2, p3

    .line 6
    move v3, p4

    .line 7
    move v4, p5

    .line 8
    move v5, p6

    .line 9
    invoke-virtual/range {v0 .. v5}, Landroidx/recyclerview/widget/j;->animateMove(Landroidx/recyclerview/widget/RecyclerView$e0;IIII)Z

    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    move-object v0, p0

    .line 15
    move-object v1, p1

    .line 16
    move v2, p3

    .line 17
    move v3, p4

    .line 18
    move v4, p5

    .line 19
    move v5, p6

    .line 20
    iget-object p1, v1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 22
    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    .line 25
    move-result p1

    .line 26
    iget-object p3, v1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 28
    invoke-virtual {p3}, Landroid/view/View;->getTranslationY()F

    .line 31
    move-result p3

    .line 32
    iget-object p4, v1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 34
    invoke-virtual {p4}, Landroid/view/View;->getAlpha()F

    .line 37
    move-result p4

    .line 38
    invoke-direct {p0, v1}, Landroidx/recyclerview/widget/j;->resetAnimation(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 41
    sub-int p5, v4, v2

    .line 43
    int-to-float p5, p5

    .line 44
    sub-float/2addr p5, p1

    .line 45
    float-to-int p5, p5

    .line 46
    sub-int p6, v5, v3

    .line 48
    int-to-float p6, p6

    .line 49
    sub-float/2addr p6, p3

    .line 50
    float-to-int p6, p6

    .line 51
    iget-object v6, v1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 53
    invoke-virtual {v6, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 56
    iget-object p1, v1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 58
    invoke-virtual {p1, p3}, Landroid/view/View;->setTranslationY(F)V

    .line 61
    iget-object p1, v1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 63
    invoke-virtual {p1, p4}, Landroid/view/View;->setAlpha(F)V

    .line 66
    if-eqz p2, :cond_1

    .line 68
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/j;->resetAnimation(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 71
    iget-object p1, p2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 73
    neg-int p3, p5

    .line 74
    int-to-float p3, p3

    .line 75
    invoke-virtual {p1, p3}, Landroid/view/View;->setTranslationX(F)V

    .line 78
    iget-object p1, p2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 80
    neg-int p3, p6

    .line 81
    int-to-float p3, p3

    .line 82
    invoke-virtual {p1, p3}, Landroid/view/View;->setTranslationY(F)V

    .line 85
    iget-object p1, p2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 87
    const/4 p3, 0x0

    .line 88
    invoke-virtual {p1, p3}, Landroid/view/View;->setAlpha(F)V

    .line 91
    :cond_1
    iget-object p1, v0, Landroidx/recyclerview/widget/j;->mPendingChanges:Ljava/util/ArrayList;

    .line 93
    move v6, v4

    .line 94
    move v4, v2

    .line 95
    move-object v2, v1

    .line 96
    new-instance v1, Landroidx/recyclerview/widget/j$i;

    .line 98
    move v7, v5

    .line 99
    move v5, v3

    .line 100
    move-object v3, p2

    .line 101
    invoke-direct/range {v1 .. v7}, Landroidx/recyclerview/widget/j$i;-><init>(Landroidx/recyclerview/widget/RecyclerView$e0;Landroidx/recyclerview/widget/RecyclerView$e0;IIII)V

    .line 104
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    const/4 p1, 0x1

    .line 108
    return p1
.end method

.method animateChangeImpl(Landroidx/recyclerview/widget/j$i;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/recyclerview/widget/j$i;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    move-object v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 10
    :goto_0
    iget-object v2, p1, Landroidx/recyclerview/widget/j$i;->b:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 12
    if-eqz v2, :cond_1

    .line 14
    iget-object v1, v2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 16
    :cond_1
    const/4 v2, 0x0

    .line 17
    if-eqz v0, :cond_2

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->getChangeDuration()J

    .line 26
    move-result-wide v4

    .line 27
    invoke-virtual {v3, v4, v5}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 30
    move-result-object v3

    .line 31
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mChangeAnimations:Ljava/util/ArrayList;

    .line 33
    iget-object v5, p1, Landroidx/recyclerview/widget/j$i;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 35
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    iget v4, p1, Landroidx/recyclerview/widget/j$i;->e:I

    .line 40
    iget v5, p1, Landroidx/recyclerview/widget/j$i;->c:I

    .line 42
    sub-int/2addr v4, v5

    .line 43
    int-to-float v4, v4

    .line 44
    invoke-virtual {v3, v4}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 47
    iget v4, p1, Landroidx/recyclerview/widget/j$i;->f:I

    .line 49
    iget v5, p1, Landroidx/recyclerview/widget/j$i;->d:I

    .line 51
    sub-int/2addr v4, v5

    .line 52
    int-to-float v4, v4

    .line 53
    invoke-virtual {v3, v4}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    .line 56
    invoke-virtual {v3, v2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 59
    move-result-object v4

    .line 60
    new-instance v5, Landroidx/recyclerview/widget/j$g;

    .line 62
    invoke-direct {v5, p0, p1, v3, v0}, Landroidx/recyclerview/widget/j$g;-><init>(Landroidx/recyclerview/widget/j;Landroidx/recyclerview/widget/j$i;Landroid/view/ViewPropertyAnimator;Landroid/view/View;)V

    .line 65
    invoke-virtual {v4, v5}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 72
    :cond_2
    if-eqz v1, :cond_3

    .line 74
    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 77
    move-result-object v0

    .line 78
    iget-object v3, p0, Landroidx/recyclerview/widget/j;->mChangeAnimations:Ljava/util/ArrayList;

    .line 80
    iget-object v4, p1, Landroidx/recyclerview/widget/j$i;->b:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 82
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    invoke-virtual {v0, v2}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v3, v2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->getChangeDuration()J

    .line 96
    move-result-wide v3

    .line 97
    invoke-virtual {v2, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 100
    move-result-object v2

    .line 101
    const/high16 v3, 0x3f800000    # 1.0f

    .line 103
    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 106
    move-result-object v2

    .line 107
    new-instance v3, Landroidx/recyclerview/widget/j$h;

    .line 109
    invoke-direct {v3, p0, p1, v0, v1}, Landroidx/recyclerview/widget/j$h;-><init>(Landroidx/recyclerview/widget/j;Landroidx/recyclerview/widget/j$i;Landroid/view/ViewPropertyAnimator;Landroid/view/View;)V

    .line 112
    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 119
    :cond_3
    return-void
.end method

.method public animateMove(Landroidx/recyclerview/widget/RecyclerView$e0;IIII)Z
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    .line 6
    move-result v1

    .line 7
    float-to-int v1, v1

    .line 8
    add-int v4, p2, v1

    .line 10
    iget-object p2, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    .line 15
    move-result p2

    .line 16
    float-to-int p2, p2

    .line 17
    add-int v5, p3, p2

    .line 19
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/j;->resetAnimation(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 22
    sub-int p2, p4, v4

    .line 24
    sub-int p3, p5, v5

    .line 26
    if-nez p2, :cond_0

    .line 28
    if-nez p3, :cond_0

    .line 30
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/d0;->dispatchMoveFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 33
    const/4 p1, 0x0

    .line 34
    return p1

    .line 35
    :cond_0
    if-eqz p2, :cond_1

    .line 37
    neg-int p2, p2

    .line 38
    int-to-float p2, p2

    .line 39
    invoke-virtual {v0, p2}, Landroid/view/View;->setTranslationX(F)V

    .line 42
    :cond_1
    if-eqz p3, :cond_2

    .line 44
    neg-int p2, p3

    .line 45
    int-to-float p2, p2

    .line 46
    invoke-virtual {v0, p2}, Landroid/view/View;->setTranslationY(F)V

    .line 49
    :cond_2
    iget-object p2, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 51
    new-instance v2, Landroidx/recyclerview/widget/j$j;

    .line 53
    move-object v3, p1

    .line 54
    move v6, p4

    .line 55
    move v7, p5

    .line 56
    invoke-direct/range {v2 .. v7}, Landroidx/recyclerview/widget/j$j;-><init>(Landroidx/recyclerview/widget/RecyclerView$e0;IIII)V

    .line 59
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    const/4 p1, 0x1

    .line 63
    return p1
.end method

.method animateMoveImpl(Landroidx/recyclerview/widget/RecyclerView$e0;IIII)V
    .locals 7

    .prologue
    .line 1
    iget-object v4, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 3
    sub-int v3, p4, p2

    .line 5
    sub-int v5, p5, p3

    .line 7
    const/4 p2, 0x0

    .line 8
    if-eqz v3, :cond_0

    .line 10
    invoke-virtual {v4}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 13
    move-result-object p3

    .line 14
    invoke-virtual {p3, p2}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 17
    :cond_0
    if-eqz v5, :cond_1

    .line 19
    invoke-virtual {v4}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p3, p2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    .line 26
    :cond_1
    invoke-virtual {v4}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 29
    move-result-object v6

    .line 30
    iget-object p2, p0, Landroidx/recyclerview/widget/j;->mMoveAnimations:Ljava/util/ArrayList;

    .line 32
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->getMoveDuration()J

    .line 38
    move-result-wide p2

    .line 39
    invoke-virtual {v6, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 42
    move-result-object p2

    .line 43
    new-instance v0, Landroidx/recyclerview/widget/j$f;

    .line 45
    move-object v1, p0

    .line 46
    move-object v2, p1

    .line 47
    invoke-direct/range {v0 .. v6}, Landroidx/recyclerview/widget/j$f;-><init>(Landroidx/recyclerview/widget/j;Landroidx/recyclerview/widget/RecyclerView$e0;ILandroid/view/View;ILandroid/view/ViewPropertyAnimator;)V

    .line 50
    invoke-virtual {p2, v0}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 57
    return-void
.end method

.method public animateRemove(Landroidx/recyclerview/widget/RecyclerView$e0;)Z
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/j;->resetAnimation(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 4
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingRemovals:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1
.end method

.method public canReuseUpdatedViewHolder(Landroidx/recyclerview/widget/RecyclerView$e0;Ljava/util/List;)Z
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$e0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$e0;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$m;->canReuseUpdatedViewHolder(Landroidx/recyclerview/widget/RecyclerView$e0;Ljava/util/List;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    return p1
.end method

.method cancelAll(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/RecyclerView$e0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    :goto_0
    if-ltz v0, :cond_0

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 15
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 17
    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 24
    add-int/lit8 v0, v0, -0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method dispatchFinishedWhenDone()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/j;->isRunning()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->dispatchAnimationsFinished()V

    .line 10
    :cond_0
    return-void
.end method

.method public endAnimation(Landroidx/recyclerview/widget/RecyclerView$e0;)V
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 10
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v1

    .line 16
    add-int/lit8 v1, v1, -0x1

    .line 18
    :goto_0
    const/4 v2, 0x0

    .line 19
    if-ltz v1, :cond_1

    .line 21
    iget-object v3, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 23
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Landroidx/recyclerview/widget/j$j;

    .line 29
    iget-object v3, v3, Landroidx/recyclerview/widget/j$j;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 31
    if-ne v3, p1, :cond_0

    .line 33
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 36
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 39
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/d0;->dispatchMoveFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 42
    iget-object v2, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 44
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 47
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mPendingChanges:Ljava/util/ArrayList;

    .line 52
    invoke-direct {p0, v1, p1}, Landroidx/recyclerview/widget/j;->endChangeAnimation(Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 55
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mPendingRemovals:Ljava/util/ArrayList;

    .line 57
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 60
    move-result v1

    .line 61
    const/high16 v3, 0x3f800000    # 1.0f

    .line 63
    if-eqz v1, :cond_2

    .line 65
    invoke-virtual {v0, v3}, Landroid/view/View;->setAlpha(F)V

    .line 68
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/d0;->dispatchRemoveFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 71
    :cond_2
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mPendingAdditions:Ljava/util/ArrayList;

    .line 73
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_3

    .line 79
    invoke-virtual {v0, v3}, Landroid/view/View;->setAlpha(F)V

    .line 82
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/d0;->dispatchAddFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 85
    :cond_3
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mChangesList:Ljava/util/ArrayList;

    .line 87
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 90
    move-result v1

    .line 91
    add-int/lit8 v1, v1, -0x1

    .line 93
    :goto_1
    if-ltz v1, :cond_5

    .line 95
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mChangesList:Ljava/util/ArrayList;

    .line 97
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 100
    move-result-object v4

    .line 101
    check-cast v4, Ljava/util/ArrayList;

    .line 103
    invoke-direct {p0, v4, p1}, Landroidx/recyclerview/widget/j;->endChangeAnimation(Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 106
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 109
    move-result v4

    .line 110
    if-eqz v4, :cond_4

    .line 112
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mChangesList:Ljava/util/ArrayList;

    .line 114
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 117
    :cond_4
    add-int/lit8 v1, v1, -0x1

    .line 119
    goto :goto_1

    .line 120
    :cond_5
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mMovesList:Ljava/util/ArrayList;

    .line 122
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 125
    move-result v1

    .line 126
    add-int/lit8 v1, v1, -0x1

    .line 128
    :goto_2
    if-ltz v1, :cond_8

    .line 130
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mMovesList:Ljava/util/ArrayList;

    .line 132
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 135
    move-result-object v4

    .line 136
    check-cast v4, Ljava/util/ArrayList;

    .line 138
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 141
    move-result v5

    .line 142
    add-int/lit8 v5, v5, -0x1

    .line 144
    :goto_3
    if-ltz v5, :cond_7

    .line 146
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 149
    move-result-object v6

    .line 150
    check-cast v6, Landroidx/recyclerview/widget/j$j;

    .line 152
    iget-object v6, v6, Landroidx/recyclerview/widget/j$j;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 154
    if-ne v6, p1, :cond_6

    .line 156
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 159
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 162
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/d0;->dispatchMoveFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 165
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 168
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 171
    move-result v4

    .line 172
    if-eqz v4, :cond_7

    .line 174
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mMovesList:Ljava/util/ArrayList;

    .line 176
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 179
    goto :goto_4

    .line 180
    :cond_6
    add-int/lit8 v5, v5, -0x1

    .line 182
    goto :goto_3

    .line 183
    :cond_7
    :goto_4
    add-int/lit8 v1, v1, -0x1

    .line 185
    goto :goto_2

    .line 186
    :cond_8
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mAdditionsList:Ljava/util/ArrayList;

    .line 188
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 191
    move-result v1

    .line 192
    add-int/lit8 v1, v1, -0x1

    .line 194
    :goto_5
    if-ltz v1, :cond_a

    .line 196
    iget-object v2, p0, Landroidx/recyclerview/widget/j;->mAdditionsList:Ljava/util/ArrayList;

    .line 198
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 201
    move-result-object v2

    .line 202
    check-cast v2, Ljava/util/ArrayList;

    .line 204
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 207
    move-result v4

    .line 208
    if-eqz v4, :cond_9

    .line 210
    invoke-virtual {v0, v3}, Landroid/view/View;->setAlpha(F)V

    .line 213
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/d0;->dispatchAddFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 216
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 219
    move-result v2

    .line 220
    if-eqz v2, :cond_9

    .line 222
    iget-object v2, p0, Landroidx/recyclerview/widget/j;->mAdditionsList:Ljava/util/ArrayList;

    .line 224
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 227
    :cond_9
    add-int/lit8 v1, v1, -0x1

    .line 229
    goto :goto_5

    .line 230
    :cond_a
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mRemoveAnimations:Ljava/util/ArrayList;

    .line 232
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 235
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mAddAnimations:Ljava/util/ArrayList;

    .line 237
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 240
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mChangeAnimations:Ljava/util/ArrayList;

    .line 242
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 245
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mMoveAnimations:Ljava/util/ArrayList;

    .line 247
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 250
    invoke-virtual {p0}, Landroidx/recyclerview/widget/j;->dispatchFinishedWhenDone()V

    .line 253
    return-void
.end method

.method public endAnimations()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    :goto_0
    const/4 v1, 0x0

    .line 10
    if-ltz v0, :cond_0

    .line 12
    iget-object v2, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Landroidx/recyclerview/widget/j$j;

    .line 20
    iget-object v3, v2, Landroidx/recyclerview/widget/j$j;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 22
    iget-object v3, v3, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 24
    invoke-virtual {v3, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 27
    invoke-virtual {v3, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 30
    iget-object v1, v2, Landroidx/recyclerview/widget/j$j;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 32
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/d0;->dispatchMoveFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 35
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 37
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 40
    add-int/lit8 v0, v0, -0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingRemovals:Ljava/util/ArrayList;

    .line 45
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 48
    move-result v0

    .line 49
    add-int/lit8 v0, v0, -0x1

    .line 51
    :goto_1
    if-ltz v0, :cond_1

    .line 53
    iget-object v2, p0, Landroidx/recyclerview/widget/j;->mPendingRemovals:Ljava/util/ArrayList;

    .line 55
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 61
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/d0;->dispatchRemoveFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 64
    iget-object v2, p0, Landroidx/recyclerview/widget/j;->mPendingRemovals:Ljava/util/ArrayList;

    .line 66
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 69
    add-int/lit8 v0, v0, -0x1

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingAdditions:Ljava/util/ArrayList;

    .line 74
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 77
    move-result v0

    .line 78
    add-int/lit8 v0, v0, -0x1

    .line 80
    :goto_2
    const/high16 v2, 0x3f800000    # 1.0f

    .line 82
    if-ltz v0, :cond_2

    .line 84
    iget-object v3, p0, Landroidx/recyclerview/widget/j;->mPendingAdditions:Ljava/util/ArrayList;

    .line 86
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 89
    move-result-object v3

    .line 90
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 92
    iget-object v4, v3, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 94
    invoke-virtual {v4, v2}, Landroid/view/View;->setAlpha(F)V

    .line 97
    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/d0;->dispatchAddFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 100
    iget-object v2, p0, Landroidx/recyclerview/widget/j;->mPendingAdditions:Ljava/util/ArrayList;

    .line 102
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 105
    add-int/lit8 v0, v0, -0x1

    .line 107
    goto :goto_2

    .line 108
    :cond_2
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingChanges:Ljava/util/ArrayList;

    .line 110
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 113
    move-result v0

    .line 114
    add-int/lit8 v0, v0, -0x1

    .line 116
    :goto_3
    if-ltz v0, :cond_3

    .line 118
    iget-object v3, p0, Landroidx/recyclerview/widget/j;->mPendingChanges:Ljava/util/ArrayList;

    .line 120
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 123
    move-result-object v3

    .line 124
    check-cast v3, Landroidx/recyclerview/widget/j$i;

    .line 126
    invoke-direct {p0, v3}, Landroidx/recyclerview/widget/j;->endChangeAnimationIfNecessary(Landroidx/recyclerview/widget/j$i;)V

    .line 129
    add-int/lit8 v0, v0, -0x1

    .line 131
    goto :goto_3

    .line 132
    :cond_3
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingChanges:Ljava/util/ArrayList;

    .line 134
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 137
    invoke-virtual {p0}, Landroidx/recyclerview/widget/j;->isRunning()Z

    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_4

    .line 143
    return-void

    .line 144
    :cond_4
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mMovesList:Ljava/util/ArrayList;

    .line 146
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 149
    move-result v0

    .line 150
    add-int/lit8 v0, v0, -0x1

    .line 152
    :goto_4
    if-ltz v0, :cond_7

    .line 154
    iget-object v3, p0, Landroidx/recyclerview/widget/j;->mMovesList:Ljava/util/ArrayList;

    .line 156
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 159
    move-result-object v3

    .line 160
    check-cast v3, Ljava/util/ArrayList;

    .line 162
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 165
    move-result v4

    .line 166
    add-int/lit8 v4, v4, -0x1

    .line 168
    :goto_5
    if-ltz v4, :cond_6

    .line 170
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 173
    move-result-object v5

    .line 174
    check-cast v5, Landroidx/recyclerview/widget/j$j;

    .line 176
    iget-object v6, v5, Landroidx/recyclerview/widget/j$j;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 178
    iget-object v6, v6, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 180
    invoke-virtual {v6, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 183
    invoke-virtual {v6, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 186
    iget-object v5, v5, Landroidx/recyclerview/widget/j$j;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 188
    invoke-virtual {p0, v5}, Landroidx/recyclerview/widget/d0;->dispatchMoveFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 191
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 194
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 197
    move-result v5

    .line 198
    if-eqz v5, :cond_5

    .line 200
    iget-object v5, p0, Landroidx/recyclerview/widget/j;->mMovesList:Ljava/util/ArrayList;

    .line 202
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 205
    :cond_5
    add-int/lit8 v4, v4, -0x1

    .line 207
    goto :goto_5

    .line 208
    :cond_6
    add-int/lit8 v0, v0, -0x1

    .line 210
    goto :goto_4

    .line 211
    :cond_7
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mAdditionsList:Ljava/util/ArrayList;

    .line 213
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 216
    move-result v0

    .line 217
    add-int/lit8 v0, v0, -0x1

    .line 219
    :goto_6
    if-ltz v0, :cond_a

    .line 221
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mAdditionsList:Ljava/util/ArrayList;

    .line 223
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 226
    move-result-object v1

    .line 227
    check-cast v1, Ljava/util/ArrayList;

    .line 229
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 232
    move-result v3

    .line 233
    add-int/lit8 v3, v3, -0x1

    .line 235
    :goto_7
    if-ltz v3, :cond_9

    .line 237
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 240
    move-result-object v4

    .line 241
    check-cast v4, Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 243
    iget-object v5, v4, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 245
    invoke-virtual {v5, v2}, Landroid/view/View;->setAlpha(F)V

    .line 248
    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/d0;->dispatchAddFinished(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 251
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 254
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 257
    move-result v4

    .line 258
    if-eqz v4, :cond_8

    .line 260
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mAdditionsList:Ljava/util/ArrayList;

    .line 262
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 265
    :cond_8
    add-int/lit8 v3, v3, -0x1

    .line 267
    goto :goto_7

    .line 268
    :cond_9
    add-int/lit8 v0, v0, -0x1

    .line 270
    goto :goto_6

    .line 271
    :cond_a
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mChangesList:Ljava/util/ArrayList;

    .line 273
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 276
    move-result v0

    .line 277
    add-int/lit8 v0, v0, -0x1

    .line 279
    :goto_8
    if-ltz v0, :cond_d

    .line 281
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mChangesList:Ljava/util/ArrayList;

    .line 283
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 286
    move-result-object v1

    .line 287
    check-cast v1, Ljava/util/ArrayList;

    .line 289
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 292
    move-result v2

    .line 293
    add-int/lit8 v2, v2, -0x1

    .line 295
    :goto_9
    if-ltz v2, :cond_c

    .line 297
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 300
    move-result-object v3

    .line 301
    check-cast v3, Landroidx/recyclerview/widget/j$i;

    .line 303
    invoke-direct {p0, v3}, Landroidx/recyclerview/widget/j;->endChangeAnimationIfNecessary(Landroidx/recyclerview/widget/j$i;)V

    .line 306
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 309
    move-result v3

    .line 310
    if-eqz v3, :cond_b

    .line 312
    iget-object v3, p0, Landroidx/recyclerview/widget/j;->mChangesList:Ljava/util/ArrayList;

    .line 314
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 317
    :cond_b
    add-int/lit8 v2, v2, -0x1

    .line 319
    goto :goto_9

    .line 320
    :cond_c
    add-int/lit8 v0, v0, -0x1

    .line 322
    goto :goto_8

    .line 323
    :cond_d
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mRemoveAnimations:Ljava/util/ArrayList;

    .line 325
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/j;->cancelAll(Ljava/util/List;)V

    .line 328
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mMoveAnimations:Ljava/util/ArrayList;

    .line 330
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/j;->cancelAll(Ljava/util/List;)V

    .line 333
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mAddAnimations:Ljava/util/ArrayList;

    .line 335
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/j;->cancelAll(Ljava/util/List;)V

    .line 338
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mChangeAnimations:Ljava/util/ArrayList;

    .line 340
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/j;->cancelAll(Ljava/util/List;)V

    .line 343
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->dispatchAnimationsFinished()V

    .line 346
    return-void
.end method

.method public isRunning()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingAdditions:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingChanges:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 17
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 19
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingRemovals:Ljava/util/ArrayList;

    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mMoveAnimations:Ljava/util/ArrayList;

    .line 35
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 41
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mRemoveAnimations:Ljava/util/ArrayList;

    .line 43
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mAddAnimations:Ljava/util/ArrayList;

    .line 51
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_1

    .line 57
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mChangeAnimations:Ljava/util/ArrayList;

    .line 59
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_1

    .line 65
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mMovesList:Ljava/util/ArrayList;

    .line 67
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_1

    .line 73
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mAdditionsList:Ljava/util/ArrayList;

    .line 75
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_1

    .line 81
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mChangesList:Ljava/util/ArrayList;

    .line 83
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_0

    .line 89
    goto :goto_0

    .line 90
    :cond_0
    const/4 v0, 0x0

    .line 91
    return v0

    .line 92
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 93
    return v0
.end method

.method public runPendingAnimations()V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/j;->mPendingRemovals:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Landroidx/recyclerview/widget/j;->mPendingChanges:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 18
    move-result v2

    .line 19
    iget-object v3, p0, Landroidx/recyclerview/widget/j;->mPendingAdditions:Ljava/util/ArrayList;

    .line 21
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 24
    move-result v3

    .line 25
    if-eqz v0, :cond_0

    .line 27
    if-eqz v1, :cond_0

    .line 29
    if-eqz v3, :cond_0

    .line 31
    if-eqz v2, :cond_0

    .line 33
    goto/16 :goto_6

    .line 35
    :cond_0
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mPendingRemovals:Ljava/util/ArrayList;

    .line 37
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 40
    move-result v5

    .line 41
    const/4 v6, 0x0

    .line 42
    move v7, v6

    .line 43
    :goto_0
    if-ge v7, v5, :cond_1

    .line 45
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v8

    .line 49
    add-int/lit8 v7, v7, 0x1

    .line 51
    check-cast v8, Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 53
    invoke-direct {p0, v8}, Landroidx/recyclerview/widget/j;->animateRemoveImpl(Landroidx/recyclerview/widget/RecyclerView$e0;)V

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mPendingRemovals:Ljava/util/ArrayList;

    .line 59
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 62
    if-nez v1, :cond_3

    .line 64
    new-instance v4, Ljava/util/ArrayList;

    .line 66
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 69
    iget-object v5, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 71
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 74
    iget-object v5, p0, Landroidx/recyclerview/widget/j;->mMovesList:Ljava/util/ArrayList;

    .line 76
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    iget-object v5, p0, Landroidx/recyclerview/widget/j;->mPendingMoves:Ljava/util/ArrayList;

    .line 81
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 84
    new-instance v5, Landroidx/recyclerview/widget/j$a;

    .line 86
    invoke-direct {v5, p0, v4}, Landroidx/recyclerview/widget/j$a;-><init>(Landroidx/recyclerview/widget/j;Ljava/util/ArrayList;)V

    .line 89
    if-nez v0, :cond_2

    .line 91
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 94
    move-result-object v4

    .line 95
    check-cast v4, Landroidx/recyclerview/widget/j$j;

    .line 97
    iget-object v4, v4, Landroidx/recyclerview/widget/j$j;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 99
    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 101
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->getRemoveDuration()J

    .line 104
    move-result-wide v7

    .line 105
    invoke-static {v4, v5, v7, v8}, Landroidx/core/view/y1;->x1(Landroid/view/View;Ljava/lang/Runnable;J)V

    .line 108
    goto :goto_1

    .line 109
    :cond_2
    invoke-virtual {v5}, Landroidx/recyclerview/widget/j$a;->run()V

    .line 112
    :cond_3
    :goto_1
    if-nez v2, :cond_5

    .line 114
    new-instance v4, Ljava/util/ArrayList;

    .line 116
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 119
    iget-object v5, p0, Landroidx/recyclerview/widget/j;->mPendingChanges:Ljava/util/ArrayList;

    .line 121
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 124
    iget-object v5, p0, Landroidx/recyclerview/widget/j;->mChangesList:Ljava/util/ArrayList;

    .line 126
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 129
    iget-object v5, p0, Landroidx/recyclerview/widget/j;->mPendingChanges:Ljava/util/ArrayList;

    .line 131
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 134
    new-instance v5, Landroidx/recyclerview/widget/j$b;

    .line 136
    invoke-direct {v5, p0, v4}, Landroidx/recyclerview/widget/j$b;-><init>(Landroidx/recyclerview/widget/j;Ljava/util/ArrayList;)V

    .line 139
    if-nez v0, :cond_4

    .line 141
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 144
    move-result-object v4

    .line 145
    check-cast v4, Landroidx/recyclerview/widget/j$i;

    .line 147
    iget-object v4, v4, Landroidx/recyclerview/widget/j$i;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 149
    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 151
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->getRemoveDuration()J

    .line 154
    move-result-wide v7

    .line 155
    invoke-static {v4, v5, v7, v8}, Landroidx/core/view/y1;->x1(Landroid/view/View;Ljava/lang/Runnable;J)V

    .line 158
    goto :goto_2

    .line 159
    :cond_4
    invoke-virtual {v5}, Landroidx/recyclerview/widget/j$b;->run()V

    .line 162
    :cond_5
    :goto_2
    if-nez v3, :cond_b

    .line 164
    new-instance v3, Ljava/util/ArrayList;

    .line 166
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 169
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mPendingAdditions:Ljava/util/ArrayList;

    .line 171
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 174
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mAdditionsList:Ljava/util/ArrayList;

    .line 176
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 179
    iget-object v4, p0, Landroidx/recyclerview/widget/j;->mPendingAdditions:Ljava/util/ArrayList;

    .line 181
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 184
    new-instance v4, Landroidx/recyclerview/widget/j$c;

    .line 186
    invoke-direct {v4, p0, v3}, Landroidx/recyclerview/widget/j$c;-><init>(Landroidx/recyclerview/widget/j;Ljava/util/ArrayList;)V

    .line 189
    if-eqz v0, :cond_7

    .line 191
    if-eqz v1, :cond_7

    .line 193
    if-nez v2, :cond_6

    .line 195
    goto :goto_3

    .line 196
    :cond_6
    invoke-virtual {v4}, Landroidx/recyclerview/widget/j$c;->run()V

    .line 199
    return-void

    .line 200
    :cond_7
    :goto_3
    const-wide/16 v7, 0x0

    .line 202
    if-nez v0, :cond_8

    .line 204
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->getRemoveDuration()J

    .line 207
    move-result-wide v9

    .line 208
    goto :goto_4

    .line 209
    :cond_8
    move-wide v9, v7

    .line 210
    :goto_4
    if-nez v1, :cond_9

    .line 212
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->getMoveDuration()J

    .line 215
    move-result-wide v0

    .line 216
    goto :goto_5

    .line 217
    :cond_9
    move-wide v0, v7

    .line 218
    :goto_5
    if-nez v2, :cond_a

    .line 220
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$m;->getChangeDuration()J

    .line 223
    move-result-wide v7

    .line 224
    :cond_a
    invoke-static {v0, v1, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 227
    move-result-wide v0

    .line 228
    add-long/2addr v0, v9

    .line 229
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 232
    move-result-object v2

    .line 233
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 235
    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 237
    invoke-static {v2, v4, v0, v1}, Landroidx/core/view/y1;->x1(Landroid/view/View;Ljava/lang/Runnable;J)V

    .line 240
    :cond_b
    :goto_6
    return-void
.end method

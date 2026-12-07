.class Lcom/google/android/material/search/f0;
.super Ljava/lang/Object;
.source "SearchViewAnimationHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/search/f0$f;,
        Lcom/google/android/material/search/f0$g;,
        Lcom/google/android/material/search/f0$e;
    }
.end annotation


# static fields
.field private static final A:J = 0x32L

.field private static final B:J = 0xfaL

.field private static final C:J = 0x96L

.field private static final D:J = 0x4bL

.field private static final E:J = 0x12cL

.field private static final F:J = 0x64L

.field private static final G:J = 0xfaL

.field private static final H:J = 0x2aL

.field private static final I:J = 0x0L

.field private static final J:J = 0x53L

.field private static final K:J = 0x0L

.field private static final L:J = 0xfaL

.field private static final M:F = 0.95f

.field private static final N:J = 0x15eL

.field private static final O:J = 0x96L

.field private static final P:J = 0x12cL

.field private static final Q:I = 0x64

.field private static final R:Landroid/animation/TimeInterpolator;

.field private static final z:J = 0x12cL


# instance fields
.field private final a:Lcom/google/android/material/search/SearchView;

.field private final b:Landroid/view/View;

.field private final c:Landroid/view/View;

.field private final d:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

.field private final e:Landroid/widget/FrameLayout;

.field private final f:Landroid/widget/FrameLayout;

.field private final g:Landroidx/appcompat/widget/Toolbar;

.field private final h:Landroidx/appcompat/widget/Toolbar;

.field private final i:Landroid/widget/TextView;

.field private final j:Landroid/widget/TextView;

.field private final k:Landroid/widget/EditText;

.field private final l:Landroid/widget/ImageButton;

.field private final m:Landroid/view/View;

.field private final n:Lcom/google/android/material/internal/TouchObserverFrameLayout;

.field o:Lcom/google/android/material/animation/b;
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field p:Landroid/animation/AnimatorSet;
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final q:Lcom/google/android/material/motion/i;

.field private r:Landroid/animation/AnimatorSet;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private s:Lcom/google/android/material/search/SearchBar;

.field private final t:Landroid/content/Context;

.field final u:Lcom/google/android/material/search/f0$e;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private final v:Landroid/animation/TimeInterpolator;

.field private final w:Landroid/animation/TimeInterpolator;

.field private final x:I

.field private final y:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/animation/c;->a:Landroid/animation/TimeInterpolator;

    .line 3
    sput-object v0, Lcom/google/android/material/search/f0;->R:Landroid/animation/TimeInterpolator;

    .line 5
    return-void
.end method

.method constructor <init>(Landroid/content/Context;Lcom/google/android/material/search/SearchView;Z)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/search/f0;->t:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 8
    iget-object v0, p2, Lcom/google/android/material/search/SearchView;->a:Landroid/view/View;

    .line 10
    iput-object v0, p0, Lcom/google/android/material/search/f0;->b:Landroid/view/View;

    .line 12
    iget-object v0, p2, Lcom/google/android/material/search/SearchView;->c:Landroid/view/View;

    .line 14
    iput-object v0, p0, Lcom/google/android/material/search/f0;->c:Landroid/view/View;

    .line 16
    iget-object v0, p2, Lcom/google/android/material/search/SearchView;->b:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 18
    iput-object v0, p0, Lcom/google/android/material/search/f0;->d:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 20
    iget-object v1, p2, Lcom/google/android/material/search/SearchView;->e:Landroid/widget/FrameLayout;

    .line 22
    iput-object v1, p0, Lcom/google/android/material/search/f0;->e:Landroid/widget/FrameLayout;

    .line 24
    iget-object v1, p2, Lcom/google/android/material/search/SearchView;->f:Landroid/widget/FrameLayout;

    .line 26
    iput-object v1, p0, Lcom/google/android/material/search/f0;->f:Landroid/widget/FrameLayout;

    .line 28
    iget-object v1, p2, Lcom/google/android/material/search/SearchView;->g:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 30
    iput-object v1, p0, Lcom/google/android/material/search/f0;->g:Landroidx/appcompat/widget/Toolbar;

    .line 32
    iget-object v1, p2, Lcom/google/android/material/search/SearchView;->h:Landroidx/appcompat/widget/Toolbar;

    .line 34
    iput-object v1, p0, Lcom/google/android/material/search/f0;->h:Landroidx/appcompat/widget/Toolbar;

    .line 36
    iget-object v1, p2, Lcom/google/android/material/search/SearchView;->i:Landroid/widget/TextView;

    .line 38
    iput-object v1, p0, Lcom/google/android/material/search/f0;->i:Landroid/widget/TextView;

    .line 40
    iget-object v1, p2, Lcom/google/android/material/search/SearchView;->j:Landroid/widget/TextView;

    .line 42
    iput-object v1, p0, Lcom/google/android/material/search/f0;->j:Landroid/widget/TextView;

    .line 44
    iget-object v1, p2, Lcom/google/android/material/search/SearchView;->l:Landroid/widget/EditText;

    .line 46
    iput-object v1, p0, Lcom/google/android/material/search/f0;->k:Landroid/widget/EditText;

    .line 48
    iget-object v1, p2, Lcom/google/android/material/search/SearchView;->m:Landroid/widget/ImageButton;

    .line 50
    iput-object v1, p0, Lcom/google/android/material/search/f0;->l:Landroid/widget/ImageButton;

    .line 52
    iget-object v1, p2, Lcom/google/android/material/search/SearchView;->n:Landroid/view/View;

    .line 54
    iput-object v1, p0, Lcom/google/android/material/search/f0;->m:Landroid/view/View;

    .line 56
    iget-object p2, p2, Lcom/google/android/material/search/SearchView;->o:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 58
    iput-object p2, p0, Lcom/google/android/material/search/f0;->n:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 60
    new-instance p2, Lcom/google/android/material/motion/i;

    .line 62
    invoke-direct {p2, v0}, Lcom/google/android/material/motion/i;-><init>(Landroid/view/View;)V

    .line 65
    iput-object p2, p0, Lcom/google/android/material/search/f0;->q:Lcom/google/android/material/motion/i;

    .line 67
    sget p2, Lk5/a$c;->ea:I

    .line 69
    sget-object v0, Lcom/google/android/material/search/f0;->R:Landroid/animation/TimeInterpolator;

    .line 71
    invoke-static {p1, p2, v0}, Lcom/google/android/material/motion/k;->g(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 74
    move-result-object p2

    .line 75
    iput-object p2, p0, Lcom/google/android/material/search/f0;->v:Landroid/animation/TimeInterpolator;

    .line 77
    sget p2, Lk5/a$c;->fa:I

    .line 79
    invoke-static {p1, p2, v0}, Lcom/google/android/material/motion/k;->g(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 82
    move-result-object p2

    .line 83
    iput-object p2, p0, Lcom/google/android/material/search/f0;->w:Landroid/animation/TimeInterpolator;

    .line 85
    sget p2, Lk5/a$c;->R9:I

    .line 87
    const/16 v0, 0x64

    .line 89
    invoke-static {p1, p2, v0}, Lcom/google/android/material/resources/b;->h(Landroid/content/Context;II)I

    .line 92
    move-result p2

    .line 93
    iput p2, p0, Lcom/google/android/material/search/f0;->x:I

    .line 95
    sget p2, Lk5/a$c;->S9:I

    .line 97
    invoke-static {p1, p2, v0}, Lcom/google/android/material/resources/b;->h(Landroid/content/Context;II)I

    .line 100
    move-result p1

    .line 101
    iput p1, p0, Lcom/google/android/material/search/f0;->y:I

    .line 103
    if-eqz p3, :cond_0

    .line 105
    new-instance p1, Lcom/google/android/material/search/f0$f;

    .line 107
    invoke-direct {p1, p0}, Lcom/google/android/material/search/f0$f;-><init>(Lcom/google/android/material/search/f0;)V

    .line 110
    goto :goto_0

    .line 111
    :cond_0
    new-instance p1, Lcom/google/android/material/search/f0$g;

    .line 113
    const/4 p2, 0x0

    .line 114
    invoke-direct {p1, p0, p2}, Lcom/google/android/material/search/f0$g;-><init>(Lcom/google/android/material/search/f0;Lcom/google/android/material/search/f0$a;)V

    .line 117
    :goto_0
    iput-object p1, p0, Lcom/google/android/material/search/f0;->u:Lcom/google/android/material/search/f0$e;

    .line 119
    return-void
.end method

.method static synthetic A(Lcom/google/android/material/search/f0;)Landroid/widget/EditText;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->k:Landroid/widget/EditText;

    .line 3
    return-object p0
.end method

.method static synthetic B(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->h:Landroidx/appcompat/widget/Toolbar;

    .line 3
    return-object p0
.end method

.method static synthetic C(Lcom/google/android/material/search/f0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/search/f0;->h0()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic D(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchBar;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 3
    return-object p0
.end method

.method static synthetic E(Lcom/google/android/material/search/f0;Landroidx/appcompat/widget/Toolbar;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0;->f0(Landroidx/appcompat/widget/Toolbar;)V

    .line 4
    return-void
.end method

.method static synthetic F(Lcom/google/android/material/search/f0;)Landroid/animation/AnimatorSet;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 3
    return-object p0
.end method

.method static synthetic G(Lcom/google/android/material/search/f0;Z)Landroid/animation/Animator;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0;->Q(Z)Landroid/animation/Animator;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private H(Landroid/animation/AnimatorSet;Landroid/widget/ImageButton;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->N()Landroid/graphics/drawable/Drawable;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x2

    .line 13
    new-array v0, v0, [F

    .line 15
    fill-array-data v0, :array_0

    .line 18
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lcom/google/android/material/search/e0;

    .line 24
    invoke-direct {v1, p2}, Lcom/google/android/material/search/e0;-><init>(Landroid/widget/ImageButton;)V

    .line 27
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 30
    const/4 p2, 0x1

    .line 31
    new-array p2, p2, [Landroid/animation/Animator;

    .line 33
    const/4 v1, 0x0

    .line 34
    aput-object v0, p2, v1

    .line 36
    invoke-virtual {p1, p2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 39
    :cond_1
    :goto_0
    return-void

    .line 15
    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private I(Landroid/animation/AnimatorSet;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->g:Landroidx/appcompat/widget/Toolbar;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/internal/d0;->e(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1}, Landroidx/core/graphics/drawable/c;->q(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 17
    move-result-object v1

    .line 18
    iget-object v2, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 20
    invoke-virtual {v2}, Lcom/google/android/material/search/SearchView;->P()Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 26
    invoke-direct {p0, p1, v1}, Lcom/google/android/material/search/f0;->J(Landroid/animation/AnimatorSet;Landroid/graphics/drawable/Drawable;)V

    .line 29
    invoke-direct {p0, p1, v1}, Lcom/google/android/material/search/f0;->K(Landroid/animation/AnimatorSet;Landroid/graphics/drawable/Drawable;)V

    .line 32
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/search/f0;->H(Landroid/animation/AnimatorSet;Landroid/widget/ImageButton;)V

    .line 35
    return-void

    .line 36
    :cond_1
    invoke-direct {p0, v1}, Lcom/google/android/material/search/f0;->e0(Landroid/graphics/drawable/Drawable;)V

    .line 39
    return-void
.end method

.method private J(Landroid/animation/AnimatorSet;Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/appcompat/graphics/drawable/e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p2, Landroidx/appcompat/graphics/drawable/e;

    .line 7
    const/4 v0, 0x2

    .line 8
    new-array v0, v0, [F

    .line 10
    fill-array-data v0, :array_0

    .line 13
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/google/android/material/search/z;

    .line 19
    invoke-direct {v1, p2}, Lcom/google/android/material/search/z;-><init>(Landroidx/appcompat/graphics/drawable/e;)V

    .line 22
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 25
    const/4 p2, 0x1

    .line 26
    new-array p2, p2, [Landroid/animation/Animator;

    .line 28
    const/4 v1, 0x0

    .line 29
    aput-object v0, p2, v1

    .line 31
    invoke-virtual {p1, p2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 34
    :cond_0
    return-void

    .line 10
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private K(Landroid/animation/AnimatorSet;Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p2, Lcom/google/android/material/internal/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p2, Lcom/google/android/material/internal/i;

    .line 7
    const/4 v0, 0x2

    .line 8
    new-array v0, v0, [F

    .line 10
    fill-array-data v0, :array_0

    .line 13
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/google/android/material/search/b0;

    .line 19
    invoke-direct {v1, p2}, Lcom/google/android/material/search/b0;-><init>(Lcom/google/android/material/internal/i;)V

    .line 22
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 25
    const/4 p2, 0x1

    .line 26
    new-array p2, p2, [Landroid/animation/Animator;

    .line 28
    const/4 v1, 0x0

    .line 29
    aput-object v0, p2, v1

    .line 31
    invoke-virtual {p1, p2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 34
    :cond_0
    return-void

    .line 10
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private P(Z)Landroid/animation/AnimatorSet;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 6
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0;->I(Landroid/animation/AnimatorSet;)V

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const-wide/16 v1, 0x12c

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v1, 0xfa

    .line 16
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 19
    sget-object v1, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 21
    invoke-static {p1, v1}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 28
    return-object v0
.end method

.method private Q(Z)Landroid/animation/Animator;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [F

    .line 4
    fill-array-data v0, :array_0

    .line 7
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 10
    move-result-object v0

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const-wide/16 v1, 0x32

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-wide/16 v1, 0x2a

    .line 18
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 21
    if-eqz p1, :cond_1

    .line 23
    const-wide/16 v1, 0xfa

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const-wide/16 v1, 0x0

    .line 28
    :goto_1
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 31
    sget-object v1, Lcom/google/android/material/animation/c;->a:Landroid/animation/TimeInterpolator;

    .line 33
    invoke-static {p1, v1}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 40
    iget-object p1, p0, Lcom/google/android/material/search/f0;->l:Landroid/widget/ImageButton;

    .line 42
    const/4 v1, 0x1

    .line 43
    new-array v1, v1, [Landroid/view/View;

    .line 45
    const/4 v2, 0x0

    .line 46
    aput-object p1, v1, v2

    .line 48
    invoke-static {v1}, Lcom/google/android/material/internal/r;->f([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 55
    return-object v0

    .line 4
    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private R(Z)Landroid/animation/AnimatorSet;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->u:Lcom/google/android/material/search/f0$e;

    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/material/search/f0$e;->b(Z)Landroid/animation/AnimatorSet;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 9
    if-nez v1, :cond_0

    .line 11
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0;->P(Z)Landroid/animation/AnimatorSet;

    .line 14
    move-result-object p1

    .line 15
    const/4 v1, 0x1

    .line 16
    new-array v1, v1, [Landroid/animation/Animator;

    .line 18
    const/4 v2, 0x0

    .line 19
    aput-object p1, v1, v2

    .line 21
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 24
    :cond_0
    return-object v0
.end method

.method private S(Z)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/List<",
            "Landroidx/dynamicanimation/animation/n;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->u:Lcom/google/android/material/search/f0$e;

    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/material/search/f0$e;->c(Z)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method private T(Z)Landroid/animation/AnimatorSet;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/search/f0;->V()Landroid/animation/Animator;

    .line 9
    move-result-object v1

    .line 10
    filled-new-array {v1}, [Landroid/animation/Animator;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 17
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0;->I(Landroid/animation/AnimatorSet;)V

    .line 20
    sget-object v1, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 22
    invoke-static {p1, v1}, Lcom/google/android/material/internal/w;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 29
    if-eqz p1, :cond_0

    .line 31
    const-wide/16 v1, 0x15e

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-wide/16 v1, 0x12c

    .line 36
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 39
    return-object v0
.end method

.method private U(Landroid/view/View;Landroid/view/View;)I
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_1

    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 9
    invoke-virtual {p1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 12
    move-result p1

    .line 13
    iget-object p2, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getPaddingStart()I

    .line 18
    move-result p2

    .line 19
    iget-object v0, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 21
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0;->W(Landroid/view/View;)I

    .line 24
    move-result v0

    .line 25
    iget-object v1, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 27
    invoke-static {v1}, Lcom/google/android/material/internal/g0;->s(Landroid/view/View;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 33
    iget-object v1, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 35
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 38
    move-result v1

    .line 39
    add-int/2addr v1, v0

    .line 40
    add-int/2addr v1, p1

    .line 41
    sub-int/2addr v1, p2

    .line 42
    iget-object p1, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 47
    move-result p1

    .line 48
    sub-int/2addr v1, p1

    .line 49
    return v1

    .line 50
    :cond_0
    sub-int/2addr v0, p1

    .line 51
    add-int/2addr v0, p2

    .line 52
    return v0

    .line 53
    :cond_1
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0;->W(Landroid/view/View;)I

    .line 56
    move-result p1

    .line 57
    invoke-direct {p0, p2}, Lcom/google/android/material/search/f0;->W(Landroid/view/View;)I

    .line 60
    move-result p2

    .line 61
    sub-int/2addr p1, p2

    .line 62
    return p1
.end method

.method private V()Landroid/animation/Animator;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->d:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    const/4 v1, 0x2

    .line 9
    new-array v1, v1, [F

    .line 11
    const/4 v2, 0x0

    .line 12
    aput v0, v1, v2

    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    aput v0, v1, v3

    .line 18
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/google/android/material/search/f0;->d:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 24
    new-array v3, v3, [Landroid/view/View;

    .line 26
    aput-object v1, v3, v2

    .line 28
    invoke-static {v3}, Lcom/google/android/material/internal/r;->p([Landroid/view/View;)Lcom/google/android/material/internal/r;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 35
    return-object v0
.end method

.method private W(Landroid/view/View;)I
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 8
    move-result-object p1

    .line 9
    :goto_0
    instance-of v1, p1, Landroid/view/View;

    .line 11
    if-eqz v1, :cond_0

    .line 13
    iget-object v1, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 18
    move-result-object v1

    .line 19
    if-eq p1, v1, :cond_0

    .line 21
    move-object v1, p1

    .line 22
    check-cast v1, Landroid/view/View;

    .line 24
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 27
    move-result v1

    .line 28
    add-int/2addr v0, v1

    .line 29
    invoke-interface {p1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 32
    move-result-object p1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return v0
.end method

.method private X(Landroid/view/View;)I
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 8
    move-result-object p1

    .line 9
    :goto_0
    instance-of v1, p1, Landroid/view/View;

    .line 11
    if-eqz v1, :cond_0

    .line 13
    iget-object v1, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 18
    move-result-object v1

    .line 19
    if-eq p1, v1, :cond_0

    .line 21
    move-object v1, p1

    .line 22
    check-cast v1, Landroid/view/View;

    .line 24
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 27
    move-result v1

    .line 28
    add-int/2addr v0, v1

    .line 29
    invoke-interface {p1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 32
    move-result-object p1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return v0
.end method

.method private Y(Landroid/view/Menu;)Z
    .locals 3
    .param p1    # Landroid/view/Menu;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    move v1, v0

    .line 6
    :goto_0
    invoke-interface {p1}, Landroid/view/Menu;->size()I

    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_2

    .line 12
    invoke-interface {p1, v1}, Landroid/view/Menu;->getItem(I)Landroid/view/MenuItem;

    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v2}, Landroid/view/MenuItem;->isVisible()Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 22
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_2
    return v0
.end method

.method public static synthetic a(Lcom/google/android/material/search/f0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->d:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 6
    move-result v1

    .line 7
    int-to-float v1, v1

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0;->T(Z)Landroid/animation/AnimatorSet;

    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lcom/google/android/material/search/f0$c;

    .line 18
    invoke-direct {v1, p0, v0}, Lcom/google/android/material/search/f0$c;-><init>(Lcom/google/android/material/search/f0;Landroid/animation/AnimatorSet;)V

    .line 21
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 24
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 27
    iput-object v0, p0, Lcom/google/android/material/search/f0;->p:Landroid/animation/AnimatorSet;

    .line 29
    return-void
.end method

.method public static synthetic b(Landroidx/appcompat/graphics/drawable/e;Landroid/animation/ValueAnimator;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, Landroidx/appcompat/graphics/drawable/e;->s(F)V

    .line 14
    return-void
.end method

.method private b0(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->S()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/search/f0;->g:Landroidx/appcompat/widget/Toolbar;

    .line 11
    invoke-static {v0}, Lcom/google/android/material/internal/d0;->b(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 20
    :cond_0
    return-void
.end method

.method public static c(Lcom/google/android/material/search/f0;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Lcom/google/android/material/animation/b;

    .line 6
    invoke-direct {v0}, Lcom/google/android/material/animation/b;-><init>()V

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-direct {p0, v1}, Lcom/google/android/material/search/f0;->R(Z)Landroid/animation/AnimatorSet;

    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v2}, Lcom/google/android/material/animation/b;->b(Landroid/animation/Animator;)V

    .line 17
    iget-object v2, p0, Lcom/google/android/material/search/f0;->u:Lcom/google/android/material/search/f0$e;

    .line 19
    invoke-interface {v2, v1}, Lcom/google/android/material/search/f0$e;->c(Z)Ljava/util/List;

    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    move-result-object v2

    .line 27
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 33
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Landroidx/dynamicanimation/animation/n;

    .line 39
    invoke-virtual {v0, v3}, Lcom/google/android/material/animation/b;->c(Landroidx/dynamicanimation/animation/h;)V

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    new-instance v2, Lcom/google/android/material/search/f0$a;

    .line 45
    invoke-direct {v2, p0, v1, v0}, Lcom/google/android/material/search/f0$a;-><init>(Lcom/google/android/material/search/f0;ZLcom/google/android/material/animation/b;)V

    .line 48
    invoke-virtual {v0, v2}, Lcom/google/android/material/animation/b;->d(Lcom/google/android/material/animation/b$c;)V

    .line 51
    invoke-virtual {v0}, Lcom/google/android/material/animation/b;->i()V

    .line 54
    iput-object v0, p0, Lcom/google/android/material/search/f0;->o:Lcom/google/android/material/animation/b;

    .line 56
    return-void
.end method

.method private c0(F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->c:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 10
    move-result-object v0

    .line 11
    const/high16 v1, 0x437f0000    # 255.0f

    .line 13
    mul-float/2addr p1, v1

    .line 14
    float-to-int p1, p1

    .line 15
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 18
    return-void
.end method

.method public static synthetic d(Lcom/google/android/material/internal/i;Landroid/animation/ValueAnimator;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/i;->a(F)V

    .line 14
    return-void
.end method

.method private d0(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->l:Landroid/widget/ImageButton;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/search/f0;->m:Landroid/view/View;

    .line 8
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 11
    iget-object v0, p0, Lcom/google/android/material/search/f0;->n:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 16
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0;->b0(F)V

    .line 19
    return-void
.end method

.method public static synthetic e(Landroid/widget/ImageButton;Landroid/animation/ValueAnimator;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 14
    return-void
.end method

.method private e0(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/appcompat/graphics/drawable/e;

    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    if-eqz v0, :cond_0

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Landroidx/appcompat/graphics/drawable/e;

    .line 10
    invoke-virtual {v0, v1}, Landroidx/appcompat/graphics/drawable/e;->s(F)V

    .line 13
    :cond_0
    instance-of v0, p1, Lcom/google/android/material/internal/i;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    check-cast p1, Lcom/google/android/material/internal/i;

    .line 19
    invoke-virtual {p1, v1}, Lcom/google/android/material/internal/i;->a(F)V

    .line 22
    :cond_1
    return-void
.end method

.method static synthetic f(Lcom/google/android/material/search/f0;)Lcom/google/android/material/search/SearchView;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 3
    return-object p0
.end method

.method private f0(Landroidx/appcompat/widget/Toolbar;)V
    .locals 3

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/material/internal/d0;->b(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 12
    move-result v2

    .line 13
    if-ge v1, v2, :cond_0

    .line 15
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2, v0}, Landroid/view/View;->setClickable(Z)V

    .line 22
    invoke-virtual {v2, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 25
    invoke-virtual {v2, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method static synthetic g(Lcom/google/android/material/search/f0;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0;->d0(F)V

    .line 4
    return-void
.end method

.method static synthetic h(Lcom/google/android/material/search/f0;)Lcom/google/android/material/motion/i;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->q:Lcom/google/android/material/motion/i;

    .line 3
    return-object p0
.end method

.method private h0()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->K1()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 10
    iget-object v0, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 12
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->S()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    iget-object v0, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 20
    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->J()Landroid/view/Menu;

    .line 23
    move-result-object v0

    .line 24
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0;->Y(Landroid/view/Menu;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 30
    const/4 v0, 0x1

    .line 31
    return v0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    return v0
.end method

.method static synthetic i(Lcom/google/android/material/search/f0;)Landroid/view/View;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->b:Landroid/view/View;

    .line 3
    return-object p0
.end method

.method static synthetic j(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->e:Landroid/widget/FrameLayout;

    .line 3
    return-object p0
.end method

.method static synthetic k(Lcom/google/android/material/search/f0;)Landroidx/appcompat/widget/Toolbar;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->g:Landroidx/appcompat/widget/Toolbar;

    .line 3
    return-object p0
.end method

.method private k0()Landroid/animation/AnimatorSet;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->O()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/search/f0;->k:Landroid/widget/EditText;

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 14
    :cond_0
    new-instance v0, Lcom/google/android/material/animation/b;

    .line 16
    invoke-direct {v0}, Lcom/google/android/material/animation/b;-><init>()V

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {p0, v1}, Lcom/google/android/material/search/f0;->R(Z)Landroid/animation/AnimatorSet;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0, v2}, Lcom/google/android/material/animation/b;->b(Landroid/animation/Animator;)V

    .line 27
    iget-object v3, p0, Lcom/google/android/material/search/f0;->u:Lcom/google/android/material/search/f0$e;

    .line 29
    invoke-interface {v3, v1}, Lcom/google/android/material/search/f0$e;->c(Z)Ljava/util/List;

    .line 32
    move-result-object v3

    .line 33
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 36
    move-result-object v3

    .line 37
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_1

    .line 43
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Landroidx/dynamicanimation/animation/n;

    .line 49
    invoke-virtual {v0, v4}, Lcom/google/android/material/animation/b;->c(Landroidx/dynamicanimation/animation/h;)V

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    new-instance v3, Lcom/google/android/material/search/f0$b;

    .line 55
    invoke-direct {v3, p0, v1, v0}, Lcom/google/android/material/search/f0$b;-><init>(Lcom/google/android/material/search/f0;ZLcom/google/android/material/animation/b;)V

    .line 58
    invoke-virtual {v0, v3}, Lcom/google/android/material/animation/b;->d(Lcom/google/android/material/animation/b$c;)V

    .line 61
    invoke-virtual {v0}, Lcom/google/android/material/animation/b;->i()V

    .line 64
    iput-object v0, p0, Lcom/google/android/material/search/f0;->o:Lcom/google/android/material/animation/b;

    .line 66
    return-object v2
.end method

.method static synthetic l(Lcom/google/android/material/search/f0;)Landroid/widget/TextView;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->i:Landroid/widget/TextView;

    .line 3
    return-object p0
.end method

.method private l0()Landroid/animation/AnimatorSet;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->O()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/search/f0;->k:Landroid/widget/EditText;

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    invoke-direct {p0, v0}, Lcom/google/android/material/search/f0;->T(Z)Landroid/animation/AnimatorSet;

    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/google/android/material/search/f0$d;

    .line 21
    invoke-direct {v1, p0, v0}, Lcom/google/android/material/search/f0$d;-><init>(Lcom/google/android/material/search/f0;Landroid/animation/AnimatorSet;)V

    .line 24
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 27
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 30
    iput-object v0, p0, Lcom/google/android/material/search/f0;->p:Landroid/animation/AnimatorSet;

    .line 32
    return-object v0
.end method

.method static synthetic m(Lcom/google/android/material/search/f0;Landroid/view/View;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0;->W(Landroid/view/View;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private m0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->O()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->c0()V

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 16
    sget-object v1, Lcom/google/android/material/search/SearchView$d;->SHOWING:Lcom/google/android/material/search/SearchView$d;

    .line 18
    invoke-virtual {v0, v1}, Lcom/google/android/material/search/SearchView;->q0(Lcom/google/android/material/search/SearchView$d;)V

    .line 21
    iget-object v0, p0, Lcom/google/android/material/search/f0;->u:Lcom/google/android/material/search/f0$e;

    .line 23
    invoke-interface {v0}, Lcom/google/android/material/search/f0$e;->f()V

    .line 26
    iget-object v0, p0, Lcom/google/android/material/search/f0;->k:Landroid/widget/EditText;

    .line 28
    iget-object v1, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 30
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchBar;->P1()Ljava/lang/CharSequence;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 37
    iget-object v0, p0, Lcom/google/android/material/search/f0;->k:Landroid/widget/EditText;

    .line 39
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 46
    move-result v1

    .line 47
    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setSelection(I)V

    .line 50
    iget-object v0, p0, Lcom/google/android/material/search/f0;->d:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 52
    const/4 v1, 0x4

    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 56
    iget-object v0, p0, Lcom/google/android/material/search/f0;->d:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 58
    new-instance v1, Lcom/google/android/material/search/a0;

    .line 60
    invoke-direct {v1, p0}, Lcom/google/android/material/search/a0;-><init>(Lcom/google/android/material/search/f0;)V

    .line 63
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 66
    return-void
.end method

.method static synthetic n(Lcom/google/android/material/search/f0;)Landroid/view/View;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->m:Landroid/view/View;

    .line 3
    return-object p0
.end method

.method private n0()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->O()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 11
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    new-instance v1, Lcom/google/android/material/search/c0;

    .line 16
    invoke-direct {v1, v0}, Lcom/google/android/material/search/c0;-><init>(Lcom/google/android/material/search/SearchView;)V

    .line 19
    const-wide/16 v2, 0x96

    .line 21
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/f0;->d:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 26
    const/4 v1, 0x4

    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    iget-object v0, p0, Lcom/google/android/material/search/f0;->d:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 32
    new-instance v1, Lcom/google/android/material/search/d0;

    .line 34
    invoke-direct {v1, p0}, Lcom/google/android/material/search/d0;-><init>(Lcom/google/android/material/search/f0;)V

    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 40
    return-void
.end method

.method static synthetic o(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/TouchObserverFrameLayout;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->n:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 3
    return-object p0
.end method

.method static synthetic p(Lcom/google/android/material/search/f0;)Landroid/widget/FrameLayout;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->f:Landroid/widget/FrameLayout;

    .line 3
    return-object p0
.end method

.method static synthetic q(Lcom/google/android/material/search/f0;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->d:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 3
    return-object p0
.end method

.method static synthetic r(Lcom/google/android/material/search/f0;Landroid/view/View;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0;->X(Landroid/view/View;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic s(Lcom/google/android/material/search/f0;Landroid/view/View;Landroid/view/View;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/search/f0;->U(Landroid/view/View;Landroid/view/View;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic t(Lcom/google/android/material/search/f0;)Landroid/widget/TextView;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->j:Landroid/widget/TextView;

    .line 3
    return-object p0
.end method

.method static synthetic u(Lcom/google/android/material/search/f0;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0;->c0(F)V

    .line 4
    return-void
.end method

.method static synthetic v(Lcom/google/android/material/search/f0;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/search/f0;->y:I

    .line 3
    return p0
.end method

.method static synthetic w(Lcom/google/android/material/search/f0;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/search/f0;->x:I

    .line 3
    return p0
.end method

.method static synthetic x(Lcom/google/android/material/search/f0;)Landroid/animation/TimeInterpolator;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->w:Landroid/animation/TimeInterpolator;

    .line 3
    return-object p0
.end method

.method static synthetic y(Lcom/google/android/material/search/f0;)Landroid/animation/TimeInterpolator;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->v:Landroid/animation/TimeInterpolator;

    .line 3
    return-object p0
.end method

.method static synthetic z(Lcom/google/android/material/search/f0;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/f0;->t:Landroid/content/Context;

    .line 3
    return-object p0
.end method


# virtual methods
.method public L()V
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->q:Lcom/google/android/material/motion/i;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/android/material/motion/i;->i(Landroid/view/View;)V

    .line 8
    iget-object v0, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->reverse()V

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 18
    return-void
.end method

.method M()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->o:Lcom/google/android/material/animation/b;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/animation/b;->e()V

    .line 9
    iput-object v1, p0, Lcom/google/android/material/search/f0;->o:Lcom/google/android/material/animation/b;

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/f0;->p:Landroid/animation/AnimatorSet;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->cancel()V

    .line 18
    iput-object v1, p0, Lcom/google/android/material/search/f0;->p:Landroid/animation/AnimatorSet;

    .line 20
    :cond_1
    return-void
.end method

.method public N()V
    .locals 4
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/search/f0;->Z()Landroid/animation/AnimatorSet;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->getTotalDuration()J

    .line 8
    move-result-wide v0

    .line 9
    iget-object v2, p0, Lcom/google/android/material/search/f0;->q:Lcom/google/android/material/motion/i;

    .line 11
    iget-object v3, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 13
    invoke-virtual {v2, v0, v1, v3}, Lcom/google/android/material/motion/i;->m(JLandroid/view/View;)V

    .line 16
    iget-object v0, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v0, p0, Lcom/google/android/material/search/f0;->u:Lcom/google/android/material/search/f0$e;

    .line 22
    invoke-interface {v0}, Lcom/google/android/material/search/f0$e;->e()V

    .line 25
    iget-object v0, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 27
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->resume()V

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    iput-object v0, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 33
    return-void
.end method

.method O()Lcom/google/android/material/motion/i;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->q:Lcom/google/android/material/motion/i;

    .line 3
    return-object v0
.end method

.method Z()Landroid/animation/AnimatorSet;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/search/f0;->M()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/google/android/material/search/f0;->k0()Landroid/animation/AnimatorSet;

    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/search/f0;->l0()Landroid/animation/AnimatorSet;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public a0()Landroidx/activity/m;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->q:Lcom/google/android/material/motion/i;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/motion/a;->c()Landroidx/activity/m;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method g0(Lcom/google/android/material/search/SearchBar;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 3
    return-void
.end method

.method i0()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/search/f0;->M()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/google/android/material/search/f0;->m0()V

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/search/f0;->n0()V

    .line 15
    return-void
.end method

.method j0(Landroidx/activity/m;)V
    .locals 2
    .param p1    # Landroidx/activity/m;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0;->q:Lcom/google/android/material/motion/i;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 5
    invoke-virtual {v0, p1, v1}, Lcom/google/android/material/motion/i;->v(Landroidx/activity/m;Landroid/view/View;)V

    .line 8
    return-void
.end method

.method public o0(Landroidx/activity/m;)V
    .locals 3
    .param p1    # Landroidx/activity/m;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/activity/m;->b()F

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpg-float v0, v0, v1

    .line 8
    if-gtz v0, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/f0;->q:Lcom/google/android/material/motion/i;

    .line 13
    iget-object v1, p0, Lcom/google/android/material/search/f0;->s:Lcom/google/android/material/search/SearchBar;

    .line 15
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchBar;->E1()F

    .line 18
    move-result v2

    .line 19
    invoke-virtual {v0, p1, v1, v2}, Lcom/google/android/material/motion/i;->x(Landroidx/activity/m;Landroid/view/View;F)V

    .line 22
    iget-object v0, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 24
    if-nez v0, :cond_3

    .line 26
    iget-object p1, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 28
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->O()Z

    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 34
    iget-object p1, p0, Lcom/google/android/material/search/f0;->k:Landroid/widget/EditText;

    .line 36
    invoke-virtual {p1}, Landroid/view/View;->clearFocus()V

    .line 39
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/search/f0;->a:Lcom/google/android/material/search/SearchView;

    .line 41
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->P()Z

    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_2

    .line 47
    :goto_0
    return-void

    .line 48
    :cond_2
    const/4 p1, 0x0

    .line 49
    invoke-direct {p0, p1}, Lcom/google/android/material/search/f0;->P(Z)Landroid/animation/AnimatorSet;

    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 55
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->start()V

    .line 58
    iget-object p1, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 60
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->pause()V

    .line 63
    return-void

    .line 64
    :cond_3
    invoke-virtual {p1}, Landroidx/activity/m;->b()F

    .line 67
    move-result p1

    .line 68
    iget-object v1, p0, Lcom/google/android/material/search/f0;->r:Landroid/animation/AnimatorSet;

    .line 70
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->getDuration()J

    .line 73
    move-result-wide v1

    .line 74
    long-to-float v1, v1

    .line 75
    mul-float/2addr p1, v1

    .line 76
    float-to-long v1, p1

    .line 77
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setCurrentPlayTime(J)V

    .line 80
    return-void
.end method

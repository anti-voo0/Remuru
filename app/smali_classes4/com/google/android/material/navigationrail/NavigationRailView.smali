.class public Lcom/google/android/material/navigationrail/NavigationRailView;
.super Lcom/google/android/material/navigation/NavigationBarView;
.source "NavigationRailView.java"


# static fields
.field private static final Q1:I = 0x31

.field static final p0:I = 0x31

.field static final p1:I = 0x7

.field static final p2:I = -0x1

.field private static final w2:I = 0x1f4

.field private static final x2:Landroid/animation/TimeInterpolator;

.field private static final y2:I = 0x64


# instance fields
.field private A:Ljava/lang/Boolean;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private B:Ljava/lang/Boolean;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private C:Z

.field private D:I

.field private E:I

.field private F:I

.field private G:I

.field private H:I

.field private I:I

.field private L:I

.field private M:I

.field private Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

.field private final s:I

.field private final t:I

.field private final u:I

.field private final v:I

.field private final w:Z

.field private x:Z

.field private y:Landroid/view/View;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private z:Ljava/lang/Boolean;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 3
    const v1, 0x3e6147ae    # 0.22f

    .line 6
    const/high16 v2, 0x3f800000    # 1.0f

    .line 8
    const v3, 0x3ec28f5c    # 0.38f

    .line 11
    const v4, 0x3f9ae148    # 1.21f

    .line 14
    invoke-direct {v0, v3, v4, v1, v2}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 17
    sput-object v0, Lcom/google/android/material/navigationrail/NavigationRailView;->x2:Landroid/animation/TimeInterpolator;

    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/navigationrail/NavigationRailView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    sget v0, Lk5/a$c;->pa:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/navigationrail/NavigationRailView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 3
    sget v0, Lk5/a$n;->mk:I

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/google/android/material/navigationrail/NavigationRailView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 8
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/google/android/material/navigation/NavigationBarView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->z:Ljava/lang/Boolean;

    .line 6
    iput-object p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->A:Ljava/lang/Boolean;

    .line 7
    iput-object p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->B:Ljava/lang/Boolean;

    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->E:I

    .line 10
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->F:I

    const/16 v1, 0x31

    .line 11
    iput v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->G:I

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    .line 14
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    sget v4, Lk5/a$f;->La:I

    .line 15
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v3

    iput v3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->M:I

    const v3, 0x800013

    .line 16
    iput v3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->L:I

    const/4 v3, 0x1

    .line 17
    iput v3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->I:I

    .line 18
    sget-object v4, Lk5/a$o;->l9:[I

    new-array v7, p1, [I

    move-object v3, p2

    move v5, p3

    move v6, p4

    .line 19
    invoke-static/range {v2 .. v7}, Lcom/google/android/material/internal/c0;->l(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroidx/appcompat/widget/w1;

    move-result-object p2

    .line 20
    sget p3, Lk5/a$o;->n9:I

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    sget v3, Lk5/a$f;->Zg:I

    invoke-virtual {p4, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p4

    .line 22
    invoke-virtual {p2, p3, p4}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->s:I

    .line 23
    sget p3, Lk5/a$o;->t9:I

    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    sget v3, Lk5/a$f;->Zg:I

    invoke-virtual {p4, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p4

    .line 25
    invoke-virtual {p2, p3, p4}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->t:I

    .line 26
    sget p3, Lk5/a$o;->A9:I

    .line 27
    invoke-virtual {p2, p3, p1}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result p3

    iput-boolean p3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->w:Z

    .line 28
    sget p3, Lk5/a$o;->D9:I

    invoke-virtual {p2, p3, p1}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result p3

    invoke-virtual {p0, p3}, Lcom/google/android/material/navigationrail/NavigationRailView;->i1(Z)V

    .line 29
    invoke-direct {p0}, Lcom/google/android/material/navigationrail/NavigationRailView;->H0()V

    .line 30
    sget p3, Lk5/a$o;->s9:I

    invoke-virtual {p2, p3, p1}, Landroidx/appcompat/widget/w1;->u(II)I

    move-result p3

    if-eqz p3, :cond_0

    .line 31
    invoke-virtual {p0, p3}, Lcom/google/android/material/navigationrail/NavigationRailView;->I0(I)V

    .line 32
    :cond_0
    sget p3, Lk5/a$o;->w9:I

    .line 33
    invoke-virtual {p2, p3, v1}, Landroidx/appcompat/widget/w1;->o(II)I

    move-result p3

    .line 34
    invoke-virtual {p0, p3}, Lcom/google/android/material/navigationrail/NavigationRailView;->h1(I)V

    .line 35
    sget p3, Lk5/a$o;->u9:I

    invoke-virtual {p2, p3, v0}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result p3

    .line 36
    sget p4, Lk5/a$o;->u9:I

    invoke-virtual {p2, p4, v0}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result p4

    .line 37
    sget v1, Lk5/a$o;->m9:I

    invoke-virtual {p2, v1}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 38
    sget p3, Lk5/a$o;->m9:I

    invoke-virtual {p2, p3, v0}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result p3

    .line 39
    :cond_1
    sget v1, Lk5/a$o;->p9:I

    invoke-virtual {p2, v1}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 40
    sget p4, Lk5/a$o;->p9:I

    invoke-virtual {p2, p4, v0}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result p4

    .line 41
    :cond_2
    invoke-virtual {p0, p3}, Lcom/google/android/material/navigationrail/NavigationRailView;->b1(I)V

    .line 42
    invoke-virtual {p0, p4}, Lcom/google/android/material/navigationrail/NavigationRailView;->e1(I)V

    .line 43
    sget p3, Lk5/a$o;->r9:I

    .line 44
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    sget v0, Lk5/a$f;->ab:I

    .line 45
    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p4

    .line 46
    invoke-virtual {p2, p3, p4}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->u:I

    .line 47
    sget p3, Lk5/a$o;->q9:I

    .line 48
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    sget v0, Lk5/a$f;->Za:I

    .line 49
    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p4

    .line 50
    invoke-virtual {p2, p3, p4}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->v:I

    .line 51
    sget p3, Lk5/a$o;->z9:I

    invoke-virtual {p2, p3}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result p3

    if-eqz p3, :cond_3

    .line 52
    sget p3, Lk5/a$o;->z9:I

    .line 53
    invoke-virtual {p2, p3, p1}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result p3

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    iput-object p3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->z:Ljava/lang/Boolean;

    .line 54
    :cond_3
    sget p3, Lk5/a$o;->x9:I

    invoke-virtual {p2, p3}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result p3

    if-eqz p3, :cond_4

    .line 55
    sget p3, Lk5/a$o;->x9:I

    .line 56
    invoke-virtual {p2, p3, p1}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result p3

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    iput-object p3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->A:Ljava/lang/Boolean;

    .line 57
    :cond_4
    sget p3, Lk5/a$o;->y9:I

    invoke-virtual {p2, p3}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result p3

    if-eqz p3, :cond_5

    .line 58
    sget p3, Lk5/a$o;->y9:I

    .line 59
    invoke-virtual {p2, p3, p1}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result p3

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    iput-object p3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->B:Ljava/lang/Boolean;

    .line 60
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    sget p4, Lk5/a$f;->Xa:I

    .line 61
    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p3

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    sget v0, Lk5/a$f;->Va:I

    .line 63
    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p4

    .line 64
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->fontScale:F

    const/high16 v1, 0x3f800000    # 1.0f

    sub-float/2addr v0, v1

    const/4 v2, 0x0

    const v3, 0x3e99999a    # 0.3f

    .line 65
    invoke-static {v2, v1, v3, v1, v0}, Lcom/google/android/material/animation/c;->b(FFFFF)F

    move-result v0

    .line 66
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->y()I

    move-result v1

    invoke-static {v1, p3, v0}, Lcom/google/android/material/animation/c;->c(IIF)I

    move-result p3

    int-to-float p3, p3

    .line 67
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->x()I

    move-result v1

    invoke-static {v1, p4, v0}, Lcom/google/android/material/animation/c;->c(IIF)I

    move-result p4

    int-to-float p4, p4

    .line 68
    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/google/android/material/navigation/NavigationBarView;->p0(I)V

    .line 69
    invoke-static {p4}, Ljava/lang/Math;->round(F)I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/google/android/material/navigation/NavigationBarView;->o0(I)V

    .line 70
    sget p3, Lk5/a$o;->v9:I

    .line 71
    invoke-virtual {p2, p3, p1}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result p3

    .line 72
    invoke-virtual {p0, p3}, Lcom/google/android/material/navigationrail/NavigationRailView;->c1(I)V

    .line 73
    sget p3, Lk5/a$o;->o9:I

    invoke-virtual {p2, p3, p1}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result p1

    invoke-direct {p0, p1}, Lcom/google/android/material/navigationrail/NavigationRailView;->d1(Z)V

    .line 74
    invoke-virtual {p2}, Landroidx/appcompat/widget/w1;->I()V

    .line 75
    invoke-direct {p0}, Lcom/google/android/material/navigationrail/NavigationRailView;->K0()V

    return-void
.end method

.method static synthetic D0(Lcom/google/android/material/navigationrail/NavigationRailView;)Ljava/lang/Boolean;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->z:Ljava/lang/Boolean;

    .line 3
    return-object p0
.end method

.method static synthetic E0(Lcom/google/android/material/navigationrail/NavigationRailView;Ljava/lang/Boolean;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/navigationrail/NavigationRailView;->j1(Ljava/lang/Boolean;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic F0(Lcom/google/android/material/navigationrail/NavigationRailView;)Ljava/lang/Boolean;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->A:Ljava/lang/Boolean;

    .line 3
    return-object p0
.end method

.method static synthetic G0(Lcom/google/android/material/navigationrail/NavigationRailView;)Ljava/lang/Boolean;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->B:Ljava/lang/Boolean;

    .line 3
    return-object p0
.end method

.method private H0()V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/View;

    .line 7
    new-instance v1, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v1, v2}, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;-><init>(Landroid/content/Context;)V

    .line 16
    iput-object v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 18
    iget v2, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->s:I

    .line 20
    iput v2, v1, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;->a:I

    .line 22
    iget-boolean v2, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->w:Z

    .line 24
    invoke-virtual {v1, v2}, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;->b(Z)V

    .line 27
    iget-object v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 33
    iget-object v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 35
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 37
    const/4 v4, -0x1

    .line 38
    invoke-direct {v3, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 41
    invoke-virtual {v1, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 44
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 46
    const/4 v3, -0x2

    .line 47
    invoke-direct {v1, v3, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 53
    iget-object v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 55
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 58
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->w:Z

    .line 60
    if-nez v0, :cond_0

    .line 62
    iget-object v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 64
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 67
    return-void

    .line 68
    :cond_0
    new-instance v0, Landroid/widget/ScrollView;

    .line 70
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 73
    move-result-object v1

    .line 74
    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 77
    invoke-virtual {v0, v2}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 80
    iget-object v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 82
    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 85
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 87
    invoke-direct {v1, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 90
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 93
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 96
    return-void
.end method

.method private K0()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/navigationrail/NavigationRailView$a;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/android/material/navigationrail/NavigationRailView$a;-><init>(Lcom/google/android/material/navigationrail/NavigationRailView;)V

    .line 6
    invoke-static {p0, v0}, Lcom/google/android/material/internal/g0;->h(Landroid/view/View;Lcom/google/android/material/internal/g0$e;)V

    .line 9
    return-void
.end method

.method private T0()I
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 7
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    move v2, v1

    .line 13
    :goto_0
    if-ge v1, v0, :cond_1

    .line 15
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 21
    invoke-virtual {v3, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 28
    move-result v4

    .line 29
    const/16 v5, 0x8

    .line 31
    if-eq v4, v5, :cond_0

    .line 33
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarDividerView;

    .line 35
    if-nez v4, :cond_0

    .line 37
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 40
    move-result v3

    .line 41
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 44
    move-result v2

    .line 45
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return v2
.end method

.method private V0()Lcom/google/android/material/navigationrail/NavigationRailMenuView;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 7
    return-object v0
.end method

.method private Y0(II)I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->u:I

    .line 3
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    move-result v1

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 10
    move-result v0

    .line 11
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 14
    move-result v1

    .line 15
    const/high16 v2, 0x40000000    # 2.0f

    .line 17
    if-eq v1, v2, :cond_1

    .line 19
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 22
    move-result p1

    .line 23
    iget-object p2, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->y:Landroid/view/View;

    .line 25
    if-eqz p2, :cond_0

    .line 27
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 30
    move-result p2

    .line 31
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 34
    move-result p1

    .line 35
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 38
    move-result p2

    .line 39
    iget v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->v:I

    .line 41
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 44
    move-result p1

    .line 45
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 48
    move-result p1

    .line 49
    invoke-static {p1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 52
    move-result p1

    .line 53
    :cond_1
    return p1
.end method

.method private Z0(I)I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 8
    move-result v1

    .line 9
    const/high16 v2, 0x40000000    # 2.0f

    .line 11
    if-eq v1, v2, :cond_0

    .line 13
    if-lez v0, :cond_0

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 18
    move-result v1

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 22
    move-result v3

    .line 23
    add-int/2addr v3, v1

    .line 24
    add-int/2addr v3, v0

    .line 25
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 28
    move-result p1

    .line 29
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    .line 32
    move-result p1

    .line 33
    invoke-static {p1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 36
    move-result p1

    .line 37
    :cond_0
    return p1
.end method

.method private d1(Z)V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/navigationrail/NavigationRailView;->k1()V

    .line 9
    iput-boolean p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 11
    iget v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->F:I

    .line 13
    iget v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->D:I

    .line 15
    iget v2, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->E:I

    .line 17
    iget v3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->G:I

    .line 19
    if-eqz p1, :cond_1

    .line 21
    iget v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->I:I

    .line 23
    iget v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->M:I

    .line 25
    iget v2, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->H:I

    .line 27
    iget v3, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->L:I

    .line 29
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 35
    invoke-virtual {v4, v3}, Lcom/google/android/material/navigation/NavigationBarMenuView;->A0(I)V

    .line 38
    invoke-super {p0, v0}, Lcom/google/android/material/navigation/NavigationBarView;->j0(I)V

    .line 41
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 47
    invoke-virtual {v0, v1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->d1(I)V

    .line 50
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 56
    invoke-virtual {v0, v2}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->c1(I)V

    .line 59
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 65
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->i0(Z)V

    .line 68
    return-void
.end method

.method private j1(Ljava/lang/Boolean;)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    move-result p1

    .line 7
    return p1

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getFitsSystemWindows()Z

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method private k1()V
    .locals 12

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Landroidx/transition/ChangeBounds;

    .line 10
    invoke-direct {v0}, Landroidx/transition/ChangeBounds;-><init>()V

    .line 13
    const-wide/16 v1, 0x1f4

    .line 15
    invoke-virtual {v0, v1, v2}, Landroidx/transition/Transition;->F0(J)Landroidx/transition/Transition;

    .line 18
    sget-object v1, Lcom/google/android/material/navigationrail/NavigationRailView;->x2:Landroid/animation/TimeInterpolator;

    .line 20
    invoke-virtual {v0, v1}, Landroidx/transition/Transition;->H0(Landroid/animation/TimeInterpolator;)Landroidx/transition/Transition;

    .line 23
    new-instance v1, Landroidx/transition/Fade;

    .line 25
    invoke-direct {v1}, Landroidx/transition/Visibility;-><init>()V

    .line 28
    const-wide/16 v2, 0x64

    .line 30
    invoke-virtual {v1, v2, v3}, Landroidx/transition/Transition;->F0(J)Landroidx/transition/Transition;

    .line 33
    new-instance v4, Landroidx/transition/Fade;

    .line 35
    invoke-direct {v4}, Landroidx/transition/Visibility;-><init>()V

    .line 38
    invoke-virtual {v4, v2, v3}, Landroidx/transition/Transition;->F0(J)Landroidx/transition/Transition;

    .line 41
    new-instance v5, Lcom/google/android/material/navigationrail/b;

    .line 43
    invoke-direct {v5}, Landroidx/transition/Transition;-><init>()V

    .line 46
    new-instance v6, Landroidx/transition/Fade;

    .line 48
    invoke-direct {v6}, Landroidx/transition/Visibility;-><init>()V

    .line 51
    invoke-virtual {v6, v2, v3}, Landroidx/transition/Transition;->F0(J)Landroidx/transition/Transition;

    .line 54
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 60
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 63
    move-result v2

    .line 64
    const/4 v3, 0x0

    .line 65
    move v7, v3

    .line 66
    :goto_0
    const/4 v8, 0x1

    .line 67
    if-ge v7, v2, :cond_3

    .line 69
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 72
    move-result-object v9

    .line 73
    check-cast v9, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 75
    invoke-virtual {v9, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 78
    move-result-object v9

    .line 79
    instance-of v10, v9, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 81
    if-eqz v10, :cond_2

    .line 83
    move-object v10, v9

    .line 84
    check-cast v10, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 86
    invoke-virtual {v10}, Lcom/google/android/material/navigation/NavigationBarItemView;->x()Lcom/google/android/material/internal/BaselineLayout;

    .line 89
    move-result-object v11

    .line 90
    invoke-virtual {v0, v11, v8}, Landroidx/transition/Transition;->D(Landroid/view/View;Z)Landroidx/transition/Transition;

    .line 93
    invoke-virtual {v10}, Lcom/google/android/material/navigation/NavigationBarItemView;->o()Lcom/google/android/material/internal/BaselineLayout;

    .line 96
    move-result-object v11

    .line 97
    invoke-virtual {v0, v11, v8}, Landroidx/transition/Transition;->D(Landroid/view/View;Z)Landroidx/transition/Transition;

    .line 100
    iget-boolean v8, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 102
    if-eqz v8, :cond_1

    .line 104
    invoke-virtual {v10}, Lcom/google/android/material/navigation/NavigationBarItemView;->o()Lcom/google/android/material/internal/BaselineLayout;

    .line 107
    move-result-object v8

    .line 108
    invoke-virtual {v4, v8}, Landroidx/transition/Transition;->e(Landroid/view/View;)Landroidx/transition/Transition;

    .line 111
    invoke-virtual {v10}, Lcom/google/android/material/navigation/NavigationBarItemView;->x()Lcom/google/android/material/internal/BaselineLayout;

    .line 114
    move-result-object v8

    .line 115
    invoke-virtual {v1, v8}, Landroidx/transition/Transition;->e(Landroid/view/View;)Landroidx/transition/Transition;

    .line 118
    goto :goto_1

    .line 119
    :cond_1
    invoke-virtual {v10}, Lcom/google/android/material/navigation/NavigationBarItemView;->x()Lcom/google/android/material/internal/BaselineLayout;

    .line 122
    move-result-object v8

    .line 123
    invoke-virtual {v4, v8}, Landroidx/transition/Transition;->e(Landroid/view/View;)Landroidx/transition/Transition;

    .line 126
    invoke-virtual {v10}, Lcom/google/android/material/navigation/NavigationBarItemView;->o()Lcom/google/android/material/internal/BaselineLayout;

    .line 129
    move-result-object v8

    .line 130
    invoke-virtual {v1, v8}, Landroidx/transition/Transition;->e(Landroid/view/View;)Landroidx/transition/Transition;

    .line 133
    :goto_1
    invoke-virtual {v10}, Lcom/google/android/material/navigation/NavigationBarItemView;->o()Lcom/google/android/material/internal/BaselineLayout;

    .line 136
    move-result-object v8

    .line 137
    invoke-virtual {v5, v8}, Landroidx/transition/Transition;->e(Landroid/view/View;)Landroidx/transition/Transition;

    .line 140
    :cond_2
    invoke-virtual {v6, v9}, Landroidx/transition/Transition;->e(Landroid/view/View;)Landroidx/transition/Transition;

    .line 143
    add-int/lit8 v7, v7, 0x1

    .line 145
    goto :goto_0

    .line 146
    :cond_3
    new-instance v2, Landroidx/transition/TransitionSet;

    .line 148
    invoke-direct {v2}, Landroidx/transition/TransitionSet;-><init>()V

    .line 151
    invoke-virtual {v2, v3}, Landroidx/transition/TransitionSet;->k1(I)Landroidx/transition/TransitionSet;

    .line 154
    invoke-virtual {v2, v0}, Landroidx/transition/TransitionSet;->T0(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;

    .line 157
    invoke-virtual {v2, v1}, Landroidx/transition/TransitionSet;->T0(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;

    .line 160
    invoke-virtual {v2, v5}, Landroidx/transition/TransitionSet;->T0(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;

    .line 163
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 165
    if-nez v0, :cond_4

    .line 167
    invoke-virtual {v2, v6}, Landroidx/transition/TransitionSet;->T0(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;

    .line 170
    :cond_4
    new-instance v0, Landroidx/transition/TransitionSet;

    .line 172
    invoke-direct {v0}, Landroidx/transition/TransitionSet;-><init>()V

    .line 175
    invoke-virtual {v0, v3}, Landroidx/transition/TransitionSet;->k1(I)Landroidx/transition/TransitionSet;

    .line 178
    invoke-virtual {v0, v4}, Landroidx/transition/TransitionSet;->T0(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;

    .line 181
    iget-boolean v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 183
    if-eqz v1, :cond_5

    .line 185
    invoke-virtual {v0, v6}, Landroidx/transition/TransitionSet;->T0(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;

    .line 188
    :cond_5
    new-instance v1, Landroidx/transition/TransitionSet;

    .line 190
    invoke-direct {v1}, Landroidx/transition/TransitionSet;-><init>()V

    .line 193
    invoke-virtual {v1, v8}, Landroidx/transition/TransitionSet;->k1(I)Landroidx/transition/TransitionSet;

    .line 196
    invoke-virtual {v1, v0}, Landroidx/transition/TransitionSet;->T0(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;

    .line 199
    invoke-virtual {v1, v2}, Landroidx/transition/TransitionSet;->T0(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;

    .line 202
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 205
    move-result-object v0

    .line 206
    check-cast v0, Landroid/view/ViewGroup;

    .line 208
    invoke-static {v0, v1}, Landroidx/transition/c0;->b(Landroid/view/ViewGroup;Landroidx/transition/Transition;)V

    .line 211
    return-void
.end method


# virtual methods
.method public F()I
    .locals 1

    .prologue
    .line 1
    const v0, 0x7fffffff

    .line 4
    return v0
.end method

.method public I0(I)V
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/j0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, p1, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigationrail/NavigationRailView;->J0(Landroid/view/View;)V

    .line 17
    return-void
.end method

.method public J0(Landroid/view/View;)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigationrail/NavigationRailView;->a1()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->y:Landroid/view/View;

    .line 6
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 8
    const/4 v1, -0x2

    .line 9
    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 12
    const/16 v1, 0x31

    .line 14
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 16
    iget v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->t:I

    .line 18
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 20
    iget-object v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v1, p1, v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 26
    return-void
.end method

.method public L0()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Lcom/google/android/material/navigationrail/NavigationRailView;->d1(Z)V

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 13
    move-result-object v0

    .line 14
    sget v1, Lk5/a$m;->M1:I

    .line 16
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, v0}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 23
    return-void
.end method

.method protected M0(Landroid/content/Context;)Lcom/google/android/material/navigationrail/NavigationRailMenuView;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 3
    invoke-direct {v0, p1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;-><init>(Landroid/content/Context;)V

    .line 6
    return-object v0
.end method

.method public N0()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    invoke-direct {p0, v0}, Lcom/google/android/material/navigationrail/NavigationRailView;->d1(Z)V

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 13
    move-result-object v0

    .line 14
    sget v1, Lk5/a$m;->N1:I

    .line 16
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, v0}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 23
    return-void
.end method

.method public O0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->E:I

    .line 3
    return v0
.end method

.method public P0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->H:I

    .line 3
    return v0
.end method

.method public Q0()Landroid/view/View;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->y:Landroid/view/View;

    .line 3
    return-object v0
.end method

.method public R0()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->V0()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public S0()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->W0()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public U0()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->X0()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public W0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->x:Z

    .line 3
    return v0
.end method

.method public X0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 3
    return v0
.end method

.method public a1()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->y:Landroid/view/View;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 7
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->y:Landroid/view/View;

    .line 13
    :cond_0
    return-void
.end method

.method public b1(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->E:I

    .line 3
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 13
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->c1(I)V

    .line 16
    :cond_0
    return-void
.end method

.method protected bridge synthetic c(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarMenuView;
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigationrail/NavigationRailView;->M0(Landroid/content/Context;)Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c1(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->D:I

    .line 3
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 13
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->d1(I)V

    .line 16
    :cond_0
    return-void
.end method

.method public e1(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->H:I

    .line 3
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 13
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->c1(I)V

    .line 16
    :cond_0
    return-void
.end method

.method public f()I
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x7

    .line 2
    return v0
.end method

.method public f1(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->E:I

    .line 3
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->H:I

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->c1(I)V

    .line 14
    return-void
.end method

.method public g1(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->D:I

    .line 3
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->M:I

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->d1(I)V

    .line 14
    return-void
.end method

.method public h1(I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 7
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->e1(I)V

    .line 10
    return-void
.end method

.method public i0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->G:I

    .line 3
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->L:I

    .line 5
    invoke-super {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->i0(I)V

    .line 8
    return-void
.end method

.method public i1(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->x:Z

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->x:Z

    .line 8
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 14
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q0(Z)V

    .line 17
    return-void
.end method

.method public j0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->F:I

    .line 3
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->I:I

    .line 5
    invoke-super {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->j0(I)V

    .line 8
    return-void
.end method

.method protected onMeasure(II)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/navigationrail/NavigationRailView;->Z0(I)I

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->C:Z

    .line 7
    if-eqz v1, :cond_1

    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 15
    invoke-virtual {p0, v0, p1, p2}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 18
    iget-object v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->y:Landroid/view/View;

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-virtual {p0, v0, p1, p2}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 25
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/navigationrail/NavigationRailView;->T0()I

    .line 28
    move-result v0

    .line 29
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/navigationrail/NavigationRailView;->Y0(II)I

    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->m()I

    .line 36
    move-result p1

    .line 37
    const/4 v1, -0x1

    .line 38
    if-ne p1, v1, :cond_1

    .line 40
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 46
    invoke-static {v0}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 49
    move-result v1

    .line 50
    invoke-virtual {p1, v1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->S0(I)V

    .line 53
    :cond_1
    invoke-super {p0, v0, p2}, Landroid/view/View;->onMeasure(II)V

    .line 56
    iget-object p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 58
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 61
    move-result p1

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 65
    move-result p2

    .line 66
    if-ge p1, p2, :cond_2

    .line 68
    iget-object p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView;->Q:Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;

    .line 70
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 73
    move-result p2

    .line 74
    const/high16 v1, 0x40000000    # 2.0f

    .line 76
    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 79
    move-result p2

    .line 80
    invoke-virtual {p0, p1, v0, p2}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 83
    :cond_2
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 4
    const/4 p1, 0x1

    .line 5
    return p1
.end method

.method public t()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->E()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public u()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->I()Landroidx/appcompat/view/menu/p;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->F()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

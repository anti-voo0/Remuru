.class public Lcom/google/android/material/bottomsheet/c;
.super Landroidx/appcompat/app/p;
.source "BottomSheetDialog.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/bottomsheet/c$f;
    }
.end annotation


# instance fields
.field private g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "Landroid/widget/FrameLayout;",
            ">;"
        }
    .end annotation
.end field

.field private h:Landroid/widget/FrameLayout;

.field private i:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

.field private j:Landroid/widget/FrameLayout;

.field private k:Landroidx/core/view/insets/ProtectionLayout;

.field l:Z

.field m:Z

.field private n:Z

.field private o:Z

.field private p:Lcom/google/android/material/bottomsheet/c$f;

.field private q:Z

.field private r:Lcom/google/android/material/motion/c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/core/view/insets/e;",
            ">;"
        }
    .end annotation
.end field

.field private t:Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/bottomsheet/c;-><init>(Landroid/content/Context;I)V

    .line 2
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;->B()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 3
    invoke-static {p1, p2}, Lcom/google/android/material/bottomsheet/c;->q(Landroid/content/Context;I)I

    move-result p2

    invoke-direct {p0, p1, p2}, Landroidx/appcompat/app/p;-><init>(Landroid/content/Context;I)V

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 5
    iput-boolean p1, p0, Lcom/google/android/material/bottomsheet/c;->n:Z

    .line 6
    new-instance p2, Lcom/google/android/material/bottomsheet/c$e;

    invoke-direct {p2, p0}, Lcom/google/android/material/bottomsheet/c$e;-><init>(Lcom/google/android/material/bottomsheet/c;)V

    iput-object p2, p0, Lcom/google/android/material/bottomsheet/c;->t:Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;

    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/p;->s(I)Z

    .line 8
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;->B()V

    return-void
.end method

.method protected constructor <init>(Landroid/content/Context;ZLandroid/content/DialogInterface$OnCancelListener;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 9
    invoke-direct {p0, p1, p2, p3}, Landroidx/appcompat/app/p;-><init>(Landroid/content/Context;ZLandroid/content/DialogInterface$OnCancelListener;)V

    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 11
    iput-boolean p1, p0, Lcom/google/android/material/bottomsheet/c;->n:Z

    .line 12
    new-instance p3, Lcom/google/android/material/bottomsheet/c$e;

    invoke-direct {p3, p0}, Lcom/google/android/material/bottomsheet/c$e;-><init>(Lcom/google/android/material/bottomsheet/c;)V

    iput-object p3, p0, Lcom/google/android/material/bottomsheet/c;->t:Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;

    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/p;->s(I)Z

    .line 14
    iput-boolean p2, p0, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 15
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;->B()V

    return-void
.end method

.method private B()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 8
    move-result-object v0

    .line 9
    sget v1, Lk5/a$c;->Y3:I

    .line 11
    filled-new-array {v1}, [I

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, v1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 23
    move-result v1

    .line 24
    iput-boolean v1, p0, Lcom/google/android/material/bottomsheet/c;->q:Z

    .line 26
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 29
    return-void
.end method

.method public static E(Landroid/view/View;Z)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 4
    move-result v0

    .line 5
    if-eqz p1, :cond_0

    .line 7
    or-int/lit16 p1, v0, 0x2000

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    and-int/lit16 p1, v0, -0x2001

    .line 12
    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 15
    return-void
.end method

.method private H()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->r:Lcom/google/android/material/motion/c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v1, p0, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 8
    if-eqz v1, :cond_1

    .line 10
    invoke-virtual {v0}, Lcom/google/android/material/motion/c;->c()V

    .line 13
    return-void

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/material/motion/c;->f()V

    .line 17
    return-void
.end method

.method private I(ILandroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View;
    .locals 2
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;->x()Landroid/widget/FrameLayout;

    .line 4
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->h:Landroid/widget/FrameLayout;

    .line 6
    sget v1, Lk5/a$h;->B:I

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 14
    if-eqz p1, :cond_0

    .line 16
    if-nez p2, :cond_0

    .line 18
    invoke-virtual {p0}, Landroid/app/Dialog;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 21
    move-result-object p2

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {p2, p1, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 26
    move-result-object p2

    .line 27
    :cond_0
    iget-boolean p1, p0, Lcom/google/android/material/bottomsheet/c;->q:Z

    .line 29
    if-eqz p1, :cond_1

    .line 31
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/c;->h:Landroid/widget/FrameLayout;

    .line 33
    new-instance v1, Lcom/google/android/material/bottomsheet/c$a;

    .line 35
    invoke-direct {v1, p0}, Lcom/google/android/material/bottomsheet/c$a;-><init>(Lcom/google/android/material/bottomsheet/c;)V

    .line 38
    invoke-static {p1, v1}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 41
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/c;->j:Landroid/widget/FrameLayout;

    .line 43
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 46
    if-nez p3, :cond_2

    .line 48
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/c;->j:Landroid/widget/FrameLayout;

    .line 50
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/c;->j:Landroid/widget/FrameLayout;

    .line 56
    invoke-virtual {p1, p2, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 59
    :goto_0
    sget p1, Lk5/a$h;->c3:I

    .line 61
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 64
    move-result-object p1

    .line 65
    new-instance p2, Lcom/google/android/material/bottomsheet/c$b;

    .line 67
    invoke-direct {p2, p0}, Lcom/google/android/material/bottomsheet/c$b;-><init>(Lcom/google/android/material/bottomsheet/c;)V

    .line 70
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/c;->j:Landroid/widget/FrameLayout;

    .line 75
    new-instance p2, Lcom/google/android/material/bottomsheet/c$c;

    .line 77
    invoke-direct {p2, p0}, Lcom/google/android/material/bottomsheet/c$c;-><init>(Lcom/google/android/material/bottomsheet/c;)V

    .line 80
    invoke-static {p1, p2}, Landroidx/core/view/y1;->I1(Landroid/view/View;Landroidx/core/view/a;)V

    .line 83
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/c;->j:Landroid/widget/FrameLayout;

    .line 85
    new-instance p2, Lcom/google/android/material/bottomsheet/c$d;

    .line 87
    invoke-direct {p2, p0}, Lcom/google/android/material/bottomsheet/c$d;-><init>(Lcom/google/android/material/bottomsheet/c;)V

    .line 90
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 93
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/c;->h:Landroid/widget/FrameLayout;

    .line 95
    return-object p1
.end method

.method private static q(Landroid/content/Context;I)I
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_1

    .line 3
    new-instance p1, Landroid/util/TypedValue;

    .line 5
    invoke-direct {p1}, Landroid/util/TypedValue;-><init>()V

    .line 8
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 11
    move-result-object p0

    .line 12
    sget v0, Lk5/a$c;->e0:I

    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-virtual {p0, v0, p1, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 21
    iget p0, p1, Landroid/util/TypedValue;->resourceId:I

    .line 23
    return p0

    .line 24
    :cond_0
    sget p0, Lk5/a$n;->S9:I

    .line 26
    return p0

    .line 27
    :cond_1
    return p1
.end method

.method static synthetic t(Lcom/google/android/material/bottomsheet/c;)Lcom/google/android/material/bottomsheet/c$f;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/bottomsheet/c;->p:Lcom/google/android/material/bottomsheet/c$f;

    .line 3
    return-object p0
.end method

.method static synthetic u(Lcom/google/android/material/bottomsheet/c;Lcom/google/android/material/bottomsheet/c$f;)Lcom/google/android/material/bottomsheet/c$f;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/bottomsheet/c;->p:Lcom/google/android/material/bottomsheet/c$f;

    .line 3
    return-object p1
.end method

.method static synthetic v(Lcom/google/android/material/bottomsheet/c;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/bottomsheet/c;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 3
    return-object p0
.end method

.method static synthetic w(Lcom/google/android/material/bottomsheet/c;)Landroid/widget/FrameLayout;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/bottomsheet/c;->j:Landroid/widget/FrameLayout;

    .line 3
    return-object p0
.end method

.method private x()Landroid/widget/FrameLayout;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->h:Landroid/widget/FrameLayout;

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 8
    move-result-object v0

    .line 9
    sget v1, Lk5/a$k;->b:I

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroid/widget/FrameLayout;

    .line 18
    iput-object v0, p0, Lcom/google/android/material/bottomsheet/c;->h:Landroid/widget/FrameLayout;

    .line 20
    sget v1, Lk5/a$h;->o2:I

    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroidx/core/view/insets/ProtectionLayout;

    .line 28
    iput-object v0, p0, Lcom/google/android/material/bottomsheet/c;->k:Landroidx/core/view/insets/ProtectionLayout;

    .line 30
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->s:Ljava/util/List;

    .line 32
    if-eqz v0, :cond_0

    .line 34
    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/c;->F(Ljava/util/List;)V

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->h:Landroid/widget/FrameLayout;

    .line 39
    sget v1, Lk5/a$h;->B:I

    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 47
    iput-object v0, p0, Lcom/google/android/material/bottomsheet/c;->i:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 49
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->h:Landroid/widget/FrameLayout;

    .line 51
    sget v1, Lk5/a$h;->I:I

    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/FrameLayout;

    .line 59
    iput-object v0, p0, Lcom/google/android/material/bottomsheet/c;->j:Landroid/widget/FrameLayout;

    .line 61
    invoke-static {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->C0(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 64
    move-result-object v0

    .line 65
    iput-object v0, p0, Lcom/google/android/material/bottomsheet/c;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 67
    iget-object v1, p0, Lcom/google/android/material/bottomsheet/c;->t:Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;

    .line 69
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->k0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;)V

    .line 72
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 74
    iget-boolean v1, p0, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 76
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->C1(Z)V

    .line 79
    new-instance v0, Lcom/google/android/material/motion/c;

    .line 81
    iget-object v1, p0, Lcom/google/android/material/bottomsheet/c;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 83
    iget-object v2, p0, Lcom/google/android/material/bottomsheet/c;->j:Landroid/widget/FrameLayout;

    .line 85
    invoke-direct {v0, v1, v2}, Lcom/google/android/material/motion/c;-><init>(Lcom/google/android/material/motion/b;Landroid/view/View;)V

    .line 88
    iput-object v0, p0, Lcom/google/android/material/bottomsheet/c;->r:Lcom/google/android/material/motion/c;

    .line 90
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->h:Landroid/widget/FrameLayout;

    .line 92
    return-object v0
.end method


# virtual methods
.method public A()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/c;->q:Z

    .line 3
    return v0
.end method

.method C()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/bottomsheet/c;->t:Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->m1(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;)V

    .line 8
    return-void
.end method

.method public D(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/bottomsheet/c;->l:Z

    .line 3
    return-void
.end method

.method public F(Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/core/view/insets/e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/bottomsheet/c;->s:Ljava/util/List;

    .line 3
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->k:Landroidx/core/view/insets/ProtectionLayout;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0, p1}, Landroidx/core/view/insets/ProtectionLayout;->f(Ljava/util/List;)V

    .line 10
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->k:Landroidx/core/view/insets/ProtectionLayout;

    .line 12
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 18
    const/16 p1, 0x8

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 25
    :cond_1
    return-void
.end method

.method G()Z
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/c;->o:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 8
    move-result-object v0

    .line 9
    const v1, 0x101035b

    .line 12
    filled-new-array {v1}, [I

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 25
    move-result v1

    .line 26
    iput-boolean v1, p0, Lcom/google/android/material/bottomsheet/c;->n:Z

    .line 28
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 31
    iput-boolean v2, p0, Lcom/google/android/material/bottomsheet/c;->o:Z

    .line 33
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/c;->n:Z

    .line 35
    return v0
.end method

.method public cancel()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/c;->y()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Lcom/google/android/material/bottomsheet/c;->l:Z

    .line 7
    if-eqz v1, :cond_1

    .line 9
    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->getState()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x5

    .line 14
    if-ne v1, v2, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->h(I)V

    .line 20
    return-void

    .line 21
    :cond_1
    :goto_0
    invoke-super {p0}, Landroid/app/Dialog;->cancel()V

    .line 24
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 5

    .prologue
    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->onAttachedToWindow()V

    .line 4
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_3

    .line 10
    iget-boolean v1, p0, Lcom/google/android/material/bottomsheet/c;->q:Z

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-static {v0}, Lcom/google/android/material/internal/e;->d(Landroid/view/Window;)I

    .line 18
    move-result v1

    .line 19
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 22
    move-result v1

    .line 23
    const/16 v3, 0xff

    .line 25
    if-ge v1, v3, :cond_0

    .line 27
    move v1, v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v1, 0x0

    .line 30
    :goto_0
    iget-object v3, p0, Lcom/google/android/material/bottomsheet/c;->h:Landroid/widget/FrameLayout;

    .line 32
    if-eqz v3, :cond_1

    .line 34
    xor-int/lit8 v4, v1, 0x1

    .line 36
    invoke-virtual {v3, v4}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 39
    :cond_1
    iget-object v3, p0, Lcom/google/android/material/bottomsheet/c;->i:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 41
    if-eqz v3, :cond_2

    .line 43
    xor-int/lit8 v4, v1, 0x1

    .line 45
    invoke-virtual {v3, v4}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->setFitsSystemWindows(Z)V

    .line 48
    :cond_2
    xor-int/2addr v1, v2

    .line 49
    invoke-static {v0, v1}, Landroidx/core/view/q2;->c(Landroid/view/Window;Z)V

    .line 52
    iget-object v1, p0, Lcom/google/android/material/bottomsheet/c;->p:Lcom/google/android/material/bottomsheet/c$f;

    .line 54
    if-eqz v1, :cond_3

    .line 56
    invoke-virtual {v1, v0}, Lcom/google/android/material/bottomsheet/c$f;->e(Landroid/view/Window;)V

    .line 59
    :cond_3
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;->H()V

    .line 62
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/p;->onCreate(Landroid/os/Bundle;)V

    .line 4
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-static {p1, v0}, Lcom/google/android/material/internal/e;->j(Landroid/view/Window;I)V

    .line 14
    const/high16 v0, -0x80000000

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    .line 19
    const/4 v0, -0x1

    .line 20
    invoke-virtual {p1, v0, v0}, Landroid/view/Window;->setLayout(II)V

    .line 23
    :cond_0
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->p:Lcom/google/android/material/bottomsheet/c$f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/c$f;->e(Landroid/view/Window;)V

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->r:Lcom/google/android/material/motion/c;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {v0}, Lcom/google/android/material/motion/c;->f()V

    .line 16
    :cond_1
    return-void
.end method

.method protected onStart()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/activity/i0;->onStart()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->getState()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x5

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 17
    const/4 v1, 0x4

    .line 18
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->h(I)V

    .line 21
    :cond_0
    return-void
.end method

.method public setCancelable(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 4
    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 6
    if-eq v0, p1, :cond_1

    .line 8
    iput-boolean p1, p0, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 10
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {v0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->C1(Z)V

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 23
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;->H()V

    .line 26
    :cond_1
    return-void
.end method

.method public setCanceledOnTouchOutside(Z)V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 4
    const/4 v0, 0x1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-boolean v1, p0, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 9
    if-nez v1, :cond_0

    .line 11
    iput-boolean v0, p0, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 13
    :cond_0
    iput-boolean p1, p0, Lcom/google/android/material/bottomsheet/c;->n:Z

    .line 15
    iput-boolean v0, p0, Lcom/google/android/material/bottomsheet/c;->o:Z

    .line 17
    return-void
.end method

.method public setContentView(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/j0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v0}, Lcom/google/android/material/bottomsheet/c;->I(ILandroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View;

    move-result-object p1

    invoke-super {p0, p1}, Landroidx/appcompat/app/p;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public setContentView(Landroid/view/View;)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, v0, p1, v1}, Lcom/google/android/material/bottomsheet/c;->I(ILandroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View;

    move-result-object p1

    invoke-super {p0, p1}, Landroidx/appcompat/app/p;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0, p1, p2}, Lcom/google/android/material/bottomsheet/c;->I(ILandroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View;

    move-result-object p1

    invoke-super {p0, p1}, Landroidx/appcompat/app/p;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public y()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "Landroid/widget/FrameLayout;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;->x()Landroid/widget/FrameLayout;

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 10
    return-object v0
.end method

.method public z()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/c;->l:Z

    .line 3
    return v0
.end method

.class public Lcom/google/android/material/navigation/NavigationView;
.super Lcom/google/android/material/internal/ScrimInsetsFrameLayout;
.source "NavigationView.java"

# interfaces
.implements Lcom/google/android/material/motion/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/navigation/NavigationView$d;,
        Lcom/google/android/material/navigation/NavigationView$SavedState;,
        Lcom/google/android/material/navigation/NavigationView$e;
    }
.end annotation


# static fields
.field private static final B:[I

.field private static final C:[I

.field private static final D:I

.field private static final E:I = 0x1


# instance fields
.field private final A:Lcom/google/android/material/navigation/NavigationView$d;

.field private final h:Lcom/google/android/material/internal/s;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final i:Lcom/google/android/material/internal/t;

.field j:Lcom/google/android/material/navigation/NavigationView$e;

.field private final k:I

.field private final l:[I

.field private m:Landroid/view/MenuInflater;

.field private n:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

.field private o:Z

.field private p:Z

.field private q:Z

.field private r:Z

.field private s:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field private final t:Z

.field private final u:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field private final v:Lcom/google/android/material/shape/w;

.field private w:Lcom/google/android/material/shape/r;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final x:Lcom/google/android/material/motion/j;

.field private final y:Lcom/google/android/material/motion/c;

.field private final z:Landroidx/drawerlayout/widget/DrawerLayout$e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const v0, 0x10100a0

    .line 4
    filled-new-array {v0}, [I

    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/google/android/material/navigation/NavigationView;->B:[I

    .line 10
    const v0, -0x101009e

    .line 13
    filled-new-array {v0}, [I

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/google/android/material/navigation/NavigationView;->C:[I

    .line 19
    sget v0, Lk5/a$n;->hd:I

    .line 21
    sput v0, Lcom/google/android/material/navigation/NavigationView;->D:I

    .line 23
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
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/navigation/NavigationView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, Lk5/a$c;->qa:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/navigation/NavigationView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 16
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v2, p2

    move/from16 v4, p3

    .line 3
    sget v5, Lcom/google/android/material/navigation/NavigationView;->D:I

    move-object/from16 v1, p1

    invoke-static {v1, v2, v4, v5}, Lq5/a;->d(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, v2, v4}, Lcom/google/android/material/internal/ScrimInsetsFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance v7, Lcom/google/android/material/internal/t;

    invoke-direct {v7}, Lcom/google/android/material/internal/t;-><init>()V

    iput-object v7, v0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    const/4 v1, 0x2

    .line 5
    new-array v1, v1, [I

    iput-object v1, v0, Lcom/google/android/material/navigation/NavigationView;->l:[I

    const/4 v8, 0x1

    .line 6
    iput-boolean v8, v0, Lcom/google/android/material/navigation/NavigationView;->o:Z

    .line 7
    iput-boolean v8, v0, Lcom/google/android/material/navigation/NavigationView;->p:Z

    .line 8
    iput-boolean v8, v0, Lcom/google/android/material/navigation/NavigationView;->q:Z

    .line 9
    iput-boolean v8, v0, Lcom/google/android/material/navigation/NavigationView;->r:Z

    const/4 v9, 0x0

    .line 10
    iput v9, v0, Lcom/google/android/material/navigation/NavigationView;->s:I

    .line 11
    invoke-static {v0}, Lcom/google/android/material/shape/w;->a(Landroid/view/View;)Lcom/google/android/material/shape/w;

    move-result-object v1

    iput-object v1, v0, Lcom/google/android/material/navigation/NavigationView;->v:Lcom/google/android/material/shape/w;

    .line 12
    new-instance v1, Lcom/google/android/material/motion/j;

    invoke-direct {v1, v0}, Lcom/google/android/material/motion/j;-><init>(Landroid/view/View;)V

    iput-object v1, v0, Lcom/google/android/material/navigation/NavigationView;->x:Lcom/google/android/material/motion/j;

    .line 13
    new-instance v1, Lcom/google/android/material/motion/c;

    .line 14
    invoke-direct {v1, v0, v0}, Lcom/google/android/material/motion/c;-><init>(Lcom/google/android/material/motion/b;Landroid/view/View;)V

    .line 15
    iput-object v1, v0, Lcom/google/android/material/navigation/NavigationView;->y:Lcom/google/android/material/motion/c;

    .line 16
    new-instance v1, Lcom/google/android/material/navigation/NavigationView$a;

    invoke-direct {v1, v0}, Lcom/google/android/material/navigation/NavigationView$a;-><init>(Lcom/google/android/material/navigation/NavigationView;)V

    iput-object v1, v0, Lcom/google/android/material/navigation/NavigationView;->z:Landroidx/drawerlayout/widget/DrawerLayout$e;

    .line 17
    new-instance v1, Lcom/google/android/material/navigation/NavigationView$d;

    const/4 v10, 0x0

    invoke-direct {v1, v0, v10}, Lcom/google/android/material/navigation/NavigationView$d;-><init>(Lcom/google/android/material/navigation/NavigationView;Lcom/google/android/material/navigation/NavigationView$a;)V

    iput-object v1, v0, Lcom/google/android/material/navigation/NavigationView;->A:Lcom/google/android/material/navigation/NavigationView$d;

    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 19
    new-instance v11, Lcom/google/android/material/internal/s;

    .line 20
    invoke-direct {v11, v1}, Landroidx/appcompat/view/menu/h;-><init>(Landroid/content/Context;)V

    .line 21
    iput-object v11, v0, Lcom/google/android/material/navigation/NavigationView;->h:Lcom/google/android/material/internal/s;

    .line 22
    sget-object v3, Lk5/a$o;->E9:[I

    new-array v6, v9, [I

    .line 23
    invoke-static/range {v1 .. v6}, Lcom/google/android/material/internal/c0;->l(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroidx/appcompat/widget/w1;

    move-result-object v3

    .line 24
    sget v6, Lk5/a$o;->G9:I

    invoke-virtual {v3, v6}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v6

    if-eqz v6, :cond_0

    .line 25
    sget v6, Lk5/a$o;->G9:I

    invoke-virtual {v3, v6}, Landroidx/appcompat/widget/w1;->h(I)Landroid/graphics/drawable/Drawable;

    move-result-object v6

    invoke-virtual {v0, v6}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 26
    :cond_0
    sget v6, Lk5/a$o;->M9:I

    .line 27
    invoke-virtual {v3, v6, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v6

    iput v6, v0, Lcom/google/android/material/navigation/NavigationView;->s:I

    if-nez v6, :cond_1

    move v6, v8

    goto :goto_0

    :cond_1
    move v6, v9

    .line 28
    :goto_0
    iput-boolean v6, v0, Lcom/google/android/material/navigation/NavigationView;->t:Z

    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    sget v12, Lk5/a$f;->va:I

    invoke-virtual {v6, v12}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v6

    iput v6, v0, Lcom/google/android/material/navigation/NavigationView;->u:I

    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v6

    .line 31
    invoke-static {v6}, Lcom/google/android/material/drawable/d;->g(Landroid/graphics/drawable/Drawable;)Landroid/content/res/ColorStateList;

    move-result-object v12

    if-eqz v6, :cond_2

    if-eqz v12, :cond_4

    .line 32
    :cond_2
    invoke-static {v1, v2, v4, v5, v9}, Lcom/google/android/material/shape/r;->l(Landroid/content/Context;Landroid/util/AttributeSet;III)Lcom/google/android/material/shape/r$b;

    move-result-object v2

    .line 33
    invoke-virtual {v2}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    move-result-object v2

    .line 34
    new-instance v4, Lcom/google/android/material/shape/k;

    invoke-direct {v4, v2}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/r;)V

    if-eqz v12, :cond_3

    .line 35
    invoke-virtual {v4, v12}, Lcom/google/android/material/shape/k;->D0(Landroid/content/res/ColorStateList;)V

    .line 36
    :cond_3
    invoke-virtual {v4, v1}, Lcom/google/android/material/shape/k;->m0(Landroid/content/Context;)V

    .line 37
    invoke-virtual {v0, v4}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 38
    :cond_4
    sget v2, Lk5/a$o;->N9:I

    invoke-virtual {v3, v2}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v2

    if-eqz v2, :cond_5

    .line 39
    sget v2, Lk5/a$o;->N9:I

    invoke-virtual {v3, v2, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v0, v2}, Lcom/google/android/material/navigation/NavigationView;->setElevation(F)V

    .line 40
    :cond_5
    sget v2, Lk5/a$o;->H9:I

    invoke-virtual {v3, v2, v9}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result v2

    invoke-virtual {v0, v2}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 41
    sget v2, Lk5/a$o;->I9:I

    invoke-virtual {v3, v2, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v2

    iput v2, v0, Lcom/google/android/material/navigation/NavigationView;->k:I

    .line 42
    sget v2, Lk5/a$o;->ma:I

    invoke-virtual {v3, v2}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v2

    if-eqz v2, :cond_6

    .line 43
    sget v2, Lk5/a$o;->ma:I

    invoke-virtual {v3, v2}, Landroidx/appcompat/widget/w1;->d(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    goto :goto_1

    :cond_6
    move-object v2, v10

    .line 44
    :goto_1
    sget v4, Lk5/a$o;->pa:I

    invoke-virtual {v3, v4}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v4

    if-eqz v4, :cond_7

    .line 45
    sget v4, Lk5/a$o;->pa:I

    .line 46
    invoke-virtual {v3, v4, v9}, Landroidx/appcompat/widget/w1;->u(II)I

    move-result v4

    goto :goto_2

    :cond_7
    move v4, v9

    :goto_2
    const v5, 0x1010038

    if-nez v4, :cond_8

    if-nez v2, :cond_8

    .line 47
    invoke-direct {v0, v5}, Lcom/google/android/material/navigation/NavigationView;->t(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    .line 48
    :cond_8
    sget v6, Lk5/a$o;->U9:I

    invoke-virtual {v3, v6}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v6

    if-eqz v6, :cond_9

    .line 49
    sget v5, Lk5/a$o;->U9:I

    invoke-virtual {v3, v5}, Landroidx/appcompat/widget/w1;->d(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    goto :goto_3

    .line 50
    :cond_9
    invoke-direct {v0, v5}, Lcom/google/android/material/navigation/NavigationView;->t(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    .line 51
    :goto_3
    sget v6, Lk5/a$o;->ea:I

    invoke-virtual {v3, v6}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v6

    if-eqz v6, :cond_a

    .line 52
    sget v6, Lk5/a$o;->ea:I

    invoke-virtual {v3, v6, v9}, Landroidx/appcompat/widget/w1;->u(II)I

    move-result v6

    goto :goto_4

    :cond_a
    move v6, v9

    .line 53
    :goto_4
    sget v12, Lk5/a$o;->fa:I

    .line 54
    invoke-virtual {v3, v12, v8}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result v12

    .line 55
    sget v13, Lk5/a$o;->T9:I

    invoke-virtual {v3, v13}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v13

    if-eqz v13, :cond_b

    .line 56
    sget v13, Lk5/a$o;->T9:I

    invoke-virtual {v3, v13, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v13

    invoke-virtual {v0, v13}, Lcom/google/android/material/navigation/NavigationView;->l0(I)V

    .line 57
    :cond_b
    sget v13, Lk5/a$o;->ga:I

    invoke-virtual {v3, v13}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v13

    if-eqz v13, :cond_c

    .line 58
    sget v13, Lk5/a$o;->ga:I

    invoke-virtual {v3, v13}, Landroidx/appcompat/widget/w1;->d(I)Landroid/content/res/ColorStateList;

    move-result-object v13

    goto :goto_5

    :cond_c
    move-object v13, v10

    :goto_5
    if-nez v6, :cond_d

    if-nez v13, :cond_d

    const v13, 0x1010036

    .line 59
    invoke-direct {v0, v13}, Lcom/google/android/material/navigation/NavigationView;->t(I)Landroid/content/res/ColorStateList;

    move-result-object v13

    .line 60
    :cond_d
    sget v14, Lk5/a$o;->Q9:I

    invoke-virtual {v3, v14}, Landroidx/appcompat/widget/w1;->h(I)Landroid/graphics/drawable/Drawable;

    move-result-object v14

    if-nez v14, :cond_f

    .line 61
    invoke-direct {v0, v3}, Lcom/google/android/material/navigation/NavigationView;->N(Landroidx/appcompat/widget/w1;)Z

    move-result v15

    if-eqz v15, :cond_f

    .line 62
    invoke-direct {v0, v3}, Lcom/google/android/material/navigation/NavigationView;->u(Landroidx/appcompat/widget/w1;)Landroid/graphics/drawable/Drawable;

    move-result-object v14

    .line 63
    sget v15, Lk5/a$o;->W9:I

    .line 64
    invoke-static {v1, v3, v15}, Lcom/google/android/material/resources/c;->b(Landroid/content/Context;Landroidx/appcompat/widget/w1;I)Landroid/content/res/ColorStateList;

    move-result-object v15

    if-eqz v15, :cond_f

    .line 65
    invoke-direct {v0, v3, v10}, Lcom/google/android/material/navigation/NavigationView;->v(Landroidx/appcompat/widget/w1;Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable;

    move-result-object v8

    .line 66
    new-instance v9, Landroid/graphics/drawable/RippleDrawable;

    .line 67
    invoke-static {v15}, Lcom/google/android/material/ripple/b;->e(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    move-result-object v15

    invoke-direct {v9, v15, v10, v8}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 68
    invoke-static {v1, v9}, Lcom/google/android/material/focus/FocusRingDrawable;->H(Landroid/content/Context;Landroid/graphics/drawable/LayerDrawable;)Lcom/google/android/material/focus/FocusRingDrawable;

    move-result-object v8

    if-eqz v8, :cond_e

    .line 69
    iget-object v10, v0, Lcom/google/android/material/navigation/NavigationView;->w:Lcom/google/android/material/shape/r;

    invoke-virtual {v8, v10}, Lcom/google/android/material/focus/FocusRingDrawable;->X(Lcom/google/android/material/shape/q;)V

    .line 70
    :cond_e
    invoke-virtual {v7, v9}, Lcom/google/android/material/internal/t;->M(Landroid/graphics/drawable/RippleDrawable;)V

    .line 71
    :cond_f
    sget v8, Lk5/a$o;->R9:I

    invoke-virtual {v3, v8}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v8

    if-eqz v8, :cond_10

    .line 72
    sget v8, Lk5/a$o;->R9:I

    const/4 v9, 0x0

    .line 73
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v8

    .line 74
    invoke-virtual {v0, v8}, Lcom/google/android/material/navigation/NavigationView;->h0(I)V

    goto :goto_6

    :cond_10
    const/4 v9, 0x0

    .line 75
    :goto_6
    sget v8, Lk5/a$o;->ha:I

    invoke-virtual {v3, v8}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v8

    if-eqz v8, :cond_11

    .line 76
    sget v8, Lk5/a$o;->ha:I

    .line 77
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v8

    .line 78
    invoke-virtual {v0, v8}, Lcom/google/android/material/navigation/NavigationView;->r0(I)V

    .line 79
    :cond_11
    sget v8, Lk5/a$o;->L9:I

    .line 80
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v8

    .line 81
    invoke-virtual {v0, v8}, Lcom/google/android/material/navigation/NavigationView;->c0(I)V

    .line 82
    sget v8, Lk5/a$o;->K9:I

    .line 83
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v8

    .line 84
    invoke-virtual {v0, v8}, Lcom/google/android/material/navigation/NavigationView;->b0(I)V

    .line 85
    sget v8, Lk5/a$o;->oa:I

    .line 86
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v8

    .line 87
    invoke-virtual {v0, v8}, Lcom/google/android/material/navigation/NavigationView;->w0(I)V

    .line 88
    sget v8, Lk5/a$o;->na:I

    .line 89
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v8

    .line 90
    invoke-virtual {v0, v8}, Lcom/google/android/material/navigation/NavigationView;->v0(I)V

    .line 91
    sget v8, Lk5/a$o;->qa:I

    iget-boolean v9, v0, Lcom/google/android/material/navigation/NavigationView;->o:Z

    .line 92
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result v8

    .line 93
    invoke-virtual {v0, v8}, Lcom/google/android/material/navigation/NavigationView;->x0(Z)V

    .line 94
    sget v8, Lk5/a$o;->J9:I

    iget-boolean v9, v0, Lcom/google/android/material/navigation/NavigationView;->p:Z

    .line 95
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result v8

    .line 96
    invoke-virtual {v0, v8}, Lcom/google/android/material/navigation/NavigationView;->Y(Z)V

    .line 97
    sget v8, Lk5/a$o;->la:I

    iget-boolean v9, v0, Lcom/google/android/material/navigation/NavigationView;->q:Z

    .line 98
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result v8

    .line 99
    invoke-virtual {v0, v8}, Lcom/google/android/material/navigation/NavigationView;->u0(Z)V

    .line 100
    sget v8, Lk5/a$o;->O9:I

    iget-boolean v9, v0, Lcom/google/android/material/navigation/NavigationView;->r:Z

    .line 101
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result v8

    .line 102
    invoke-virtual {v0, v8}, Lcom/google/android/material/navigation/NavigationView;->d0(Z)V

    .line 103
    sget v8, Lk5/a$o;->S9:I

    const/4 v9, 0x0

    .line 104
    invoke-virtual {v3, v8, v9}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result v8

    .line 105
    sget v9, Lk5/a$o;->V9:I

    const/4 v10, 0x1

    invoke-virtual {v3, v9, v10}, Landroidx/appcompat/widget/w1;->o(II)I

    move-result v9

    invoke-virtual {v0, v9}, Lcom/google/android/material/navigation/NavigationView;->n0(I)V

    .line 106
    new-instance v9, Lcom/google/android/material/navigation/NavigationView$b;

    invoke-direct {v9, v0}, Lcom/google/android/material/navigation/NavigationView$b;-><init>(Lcom/google/android/material/navigation/NavigationView;)V

    invoke-virtual {v11, v9}, Landroidx/appcompat/view/menu/h;->Y(Landroidx/appcompat/view/menu/h$a;)V

    .line 107
    invoke-virtual {v7, v10}, Lcom/google/android/material/internal/t;->K(I)V

    .line 108
    invoke-virtual {v7, v1, v11}, Lcom/google/android/material/internal/t;->i(Landroid/content/Context;Landroidx/appcompat/view/menu/h;)V

    if-eqz v4, :cond_12

    .line 109
    invoke-virtual {v7, v4}, Lcom/google/android/material/internal/t;->a0(I)V

    .line 110
    :cond_12
    invoke-virtual {v7, v2}, Lcom/google/android/material/internal/t;->X(Landroid/content/res/ColorStateList;)V

    .line 111
    invoke-virtual {v7, v5}, Lcom/google/android/material/internal/t;->Q(Landroid/content/res/ColorStateList;)V

    .line 112
    invoke-virtual {v0}, Landroid/view/View;->getOverScrollMode()I

    move-result v1

    invoke-virtual {v7, v1}, Lcom/google/android/material/internal/t;->W(I)V

    if-eqz v6, :cond_13

    .line 113
    invoke-virtual {v7, v6}, Lcom/google/android/material/internal/t;->S(I)V

    .line 114
    :cond_13
    invoke-virtual {v7, v12}, Lcom/google/android/material/internal/t;->T(Z)V

    .line 115
    invoke-virtual {v7, v13}, Lcom/google/android/material/internal/t;->U(Landroid/content/res/ColorStateList;)V

    .line 116
    invoke-virtual {v7, v14}, Lcom/google/android/material/internal/t;->L(Landroid/graphics/drawable/Drawable;)V

    .line 117
    invoke-virtual {v7, v8}, Lcom/google/android/material/internal/t;->O(I)V

    .line 118
    invoke-virtual {v11, v7}, Landroidx/appcompat/view/menu/h;->b(Landroidx/appcompat/view/menu/o;)V

    .line 119
    invoke-virtual {v7, v0}, Lcom/google/android/material/internal/t;->n(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/p;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 120
    sget v1, Lk5/a$o;->ia:I

    invoke-virtual {v3, v1}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v1

    if-eqz v1, :cond_14

    .line 121
    sget v1, Lk5/a$o;->ia:I

    const/4 v9, 0x0

    invoke-virtual {v3, v1, v9}, Landroidx/appcompat/widget/w1;->u(II)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/google/android/material/navigation/NavigationView;->P(I)V

    goto :goto_7

    :cond_14
    const/4 v9, 0x0

    .line 122
    :goto_7
    sget v1, Lk5/a$o;->P9:I

    invoke-virtual {v3, v1}, Landroidx/appcompat/widget/w1;->C(I)Z

    move-result v1

    if-eqz v1, :cond_15

    .line 123
    sget v1, Lk5/a$o;->P9:I

    invoke-virtual {v3, v1, v9}, Landroidx/appcompat/widget/w1;->u(II)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/google/android/material/navigation/NavigationView;->O(I)Landroid/view/View;

    .line 124
    :cond_15
    invoke-virtual {v3}, Landroidx/appcompat/widget/w1;->I()V

    .line 125
    invoke-direct {v0}, Lcom/google/android/material/navigation/NavigationView;->y0()V

    return-void
.end method

.method private K()Landroid/view/MenuInflater;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->m:Landroid/view/MenuInflater;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/appcompat/view/h;

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Landroidx/appcompat/view/h;-><init>(Landroid/content/Context;)V

    .line 14
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->m:Landroid/view/MenuInflater;

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->m:Landroid/view/MenuInflater;

    .line 18
    return-object v0
.end method

.method private N(Landroidx/appcompat/widget/w1;)Z
    .locals 1
    .param p1    # Landroidx/appcompat/widget/w1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Lk5/a$o;->X9:I

    .line 3
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    sget v0, Lk5/a$o;->Y9:I

    .line 11
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    return p1
.end method

.method private U()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationView;->t:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Lcom/google/android/material/navigation/NavigationView;->s:I

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/google/android/material/navigation/NavigationView;->s:I

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 19
    move-result v1

    .line 20
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/navigation/NavigationView;->V(II)V

    .line 23
    :cond_0
    return-void
.end method

.method private V(II)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 7
    if-eqz v0, :cond_3

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    move-result-object v0

    .line 13
    instance-of v0, v0, Landroidx/drawerlayout/widget/DrawerLayout$LayoutParams;

    .line 15
    if-eqz v0, :cond_3

    .line 17
    iget v0, p0, Lcom/google/android/material/navigation/NavigationView;->s:I

    .line 19
    if-gtz v0, :cond_0

    .line 21
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationView;->t:Z

    .line 23
    if-eqz v0, :cond_3

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 28
    move-result-object v0

    .line 29
    instance-of v0, v0, Lcom/google/android/material/shape/k;

    .line 31
    if-eqz v0, :cond_3

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout$LayoutParams;

    .line 39
    iget v0, v0, Landroidx/drawerlayout/widget/DrawerLayout$LayoutParams;->a:I

    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 44
    move-result v1

    .line 45
    invoke-static {v0, v1}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 48
    move-result v0

    .line 49
    const/4 v1, 0x3

    .line 50
    const/4 v2, 0x1

    .line 51
    if-ne v0, v1, :cond_1

    .line 53
    move v0, v2

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v0, 0x0

    .line 56
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lcom/google/android/material/shape/k;

    .line 62
    invoke-virtual {v1}, Lcom/google/android/material/shape/k;->f()Lcom/google/android/material/shape/r;

    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v3}, Lcom/google/android/material/shape/r;->F()Lcom/google/android/material/shape/r$b;

    .line 69
    move-result-object v3

    .line 70
    iget v4, p0, Lcom/google/android/material/navigation/NavigationView;->s:I

    .line 72
    int-to-float v4, v4

    .line 73
    invoke-virtual {v3, v4}, Lcom/google/android/material/shape/r$b;->o(F)Lcom/google/android/material/shape/r$b;

    .line 76
    const/4 v4, 0x0

    .line 77
    if-eqz v0, :cond_2

    .line 79
    invoke-virtual {v3, v4}, Lcom/google/android/material/shape/r$b;->L(F)Lcom/google/android/material/shape/r$b;

    .line 82
    invoke-virtual {v3, v4}, Lcom/google/android/material/shape/r$b;->x(F)Lcom/google/android/material/shape/r$b;

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-virtual {v3, v4}, Lcom/google/android/material/shape/r$b;->Q(F)Lcom/google/android/material/shape/r$b;

    .line 89
    invoke-virtual {v3, v4}, Lcom/google/android/material/shape/r$b;->C(F)Lcom/google/android/material/shape/r$b;

    .line 92
    :goto_1
    invoke-virtual {v3}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v1, v0}, Lcom/google/android/material/shape/k;->n(Lcom/google/android/material/shape/r;)V

    .line 99
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->v:Lcom/google/android/material/shape/w;

    .line 101
    invoke-virtual {v1, p0, v0}, Lcom/google/android/material/shape/w;->g(Landroid/view/View;Lcom/google/android/material/shape/r;)V

    .line 104
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->v:Lcom/google/android/material/shape/w;

    .line 106
    new-instance v1, Landroid/graphics/RectF;

    .line 108
    int-to-float p1, p1

    .line 109
    int-to-float p2, p2

    .line 110
    invoke-direct {v1, v4, v4, p1, p2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 113
    invoke-virtual {v0, p0, v1}, Lcom/google/android/material/shape/w;->f(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 116
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationView;->v:Lcom/google/android/material/shape/w;

    .line 118
    invoke-virtual {p1, p0, v2}, Lcom/google/android/material/shape/w;->i(Landroid/view/View;Z)V

    .line 121
    :cond_3
    return-void
.end method

.method private X()Landroid/util/Pair;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/Pair<",
            "Landroidx/drawerlayout/widget/DrawerLayout;",
            "Landroidx/drawerlayout/widget/DrawerLayout$LayoutParams;",
            ">;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 8
    move-result-object v1

    .line 9
    instance-of v2, v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 11
    if-eqz v2, :cond_0

    .line 13
    instance-of v2, v1, Landroidx/drawerlayout/widget/DrawerLayout$LayoutParams;

    .line 15
    if-eqz v2, :cond_0

    .line 17
    new-instance v2, Landroid/util/Pair;

    .line 19
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 21
    check-cast v1, Landroidx/drawerlayout/widget/DrawerLayout$LayoutParams;

    .line 23
    invoke-direct {v2, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    return-object v2

    .line 27
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 29
    const-string v1, "NavigationView back progress requires the direct parent view to be a DrawerLayout."

    .line 31
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    throw v0
.end method

.method public static synthetic n(Lcom/google/android/material/navigation/NavigationView;Landroid/graphics/Canvas;)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 4
    return-void
.end method

.method static synthetic o(Lcom/google/android/material/navigation/NavigationView;)Lcom/google/android/material/motion/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/navigation/NavigationView;->y:Lcom/google/android/material/motion/c;

    .line 3
    return-object p0
.end method

.method static synthetic p(Lcom/google/android/material/navigation/NavigationView;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationView;->U()V

    .line 4
    return-void
.end method

.method static synthetic q(Lcom/google/android/material/navigation/NavigationView;)[I
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/navigation/NavigationView;->l:[I

    .line 3
    return-object p0
.end method

.method static synthetic r(Lcom/google/android/material/navigation/NavigationView;)Lcom/google/android/material/internal/t;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    return-object p0
.end method

.method private t(I)Landroid/content/res/ColorStateList;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/util/TypedValue;

    .line 3
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v1, p1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 18
    move-result p1

    .line 19
    const/4 v1, 0x0

    .line 20
    if-nez p1, :cond_0

    .line 22
    return-object v1

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    move-result-object p1

    .line 27
    iget v3, v0, Landroid/util/TypedValue;->resourceId:I

    .line 29
    invoke-static {p1, v3}, Landroidx/core/content/e;->getColorStateList(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 40
    move-result-object v3

    .line 41
    sget v4, Ld/a$b;->J0:I

    .line 43
    invoke-virtual {v3, v4, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_1

    .line 49
    return-object v1

    .line 50
    :cond_1
    iget v0, v0, Landroid/util/TypedValue;->data:I

    .line 52
    invoke-virtual {p1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 55
    move-result v1

    .line 56
    new-instance v2, Landroid/content/res/ColorStateList;

    .line 58
    sget-object v3, Lcom/google/android/material/navigation/NavigationView;->C:[I

    .line 60
    sget-object v4, Lcom/google/android/material/navigation/NavigationView;->B:[I

    .line 62
    sget-object v5, Landroid/widget/FrameLayout;->EMPTY_STATE_SET:[I

    .line 64
    filled-new-array {v3, v4, v5}, [[I

    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {p1, v3, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 71
    move-result p1

    .line 72
    filled-new-array {p1, v0, v1}, [I

    .line 75
    move-result-object p1

    .line 76
    invoke-direct {v2, v4, p1}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 79
    return-object v2
.end method

.method private u(Landroidx/appcompat/widget/w1;)Landroid/graphics/drawable/Drawable;
    .locals 2
    .param p1    # Landroidx/appcompat/widget/w1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    sget v1, Lk5/a$o;->Z9:I

    .line 7
    invoke-static {v0, p1, v1}, Lcom/google/android/material/resources/c;->b(Landroid/content/Context;Landroidx/appcompat/widget/w1;I)Landroid/content/res/ColorStateList;

    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/navigation/NavigationView;->v(Landroidx/appcompat/widget/w1;Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method private v(Landroidx/appcompat/widget/w1;Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable;
    .locals 8
    .param p1    # Landroidx/appcompat/widget/w1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget v0, Lk5/a$o;->X9:I

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, v0, v1}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 7
    move-result v0

    .line 8
    sget v2, Lk5/a$o;->Y9:I

    .line 10
    invoke-virtual {p1, v2, v1}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 13
    move-result v2

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    move-result-object v3

    .line 18
    invoke-static {v3, v0, v2}, Lcom/google/android/material/shape/r;->h(Landroid/content/Context;II)Lcom/google/android/material/shape/r$b;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->w:Lcom/google/android/material/shape/r;

    .line 28
    new-instance v3, Lcom/google/android/material/shape/k;

    .line 30
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->w:Lcom/google/android/material/shape/r;

    .line 32
    invoke-direct {v3, v0}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/r;)V

    .line 35
    invoke-virtual {v3, p2}, Lcom/google/android/material/shape/k;->D0(Landroid/content/res/ColorStateList;)V

    .line 38
    sget p2, Lk5/a$o;->ca:I

    .line 40
    invoke-virtual {p1, p2, v1}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 43
    move-result v4

    .line 44
    sget p2, Lk5/a$o;->da:I

    .line 46
    invoke-virtual {p1, p2, v1}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 49
    move-result v5

    .line 50
    sget p2, Lk5/a$o;->ba:I

    .line 52
    invoke-virtual {p1, p2, v1}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 55
    move-result v6

    .line 56
    sget p2, Lk5/a$o;->aa:I

    .line 58
    invoke-virtual {p1, p2, v1}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 61
    move-result v7

    .line 62
    new-instance v2, Landroid/graphics/drawable/InsetDrawable;

    .line 64
    invoke-direct/range {v2 .. v7}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    .line 67
    return-object v2
.end method

.method private y0()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/navigation/NavigationView$c;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/android/material/navigation/NavigationView$c;-><init>(Lcom/google/android/material/navigation/NavigationView;)V

    .line 6
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->n:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->n:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 17
    return-void
.end method


# virtual methods
.method public A()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->r()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public B(I)Landroid/view/View;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->s(I)Landroid/view/View;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public C()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->t()Landroid/graphics/drawable/Drawable;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public D()I
    .locals 1
    .annotation build Landroidx/annotation/r;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->u()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public E()I
    .locals 1
    .annotation build Landroidx/annotation/r;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->v()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public F()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->y()Landroid/content/res/ColorStateList;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public G()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->w()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public H()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->x()Landroid/content/res/ColorStateList;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public I()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->z()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public J()Landroid/view/Menu;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->h:Lcom/google/android/material/internal/s;

    .line 3
    return-object v0
.end method

.method public L()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->A()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public M()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->B()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public O(I)Landroid/view/View;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/j0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->D(I)Landroid/view/View;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public P(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/internal/t;->b0(Z)V

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationView;->K()Landroid/view/MenuInflater;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->h:Lcom/google/android/material/internal/s;

    .line 13
    invoke-virtual {v0, p1, v1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 16
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/t;->b0(Z)V

    .line 22
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 24
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/t;->f(Z)V

    .line 27
    return-void
.end method

.method public Q()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationView;->p:Z

    .line 3
    return v0
.end method

.method public R()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationView;->r:Z

    .line 3
    return v0
.end method

.method public S()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationView;->q:Z

    .line 3
    return v0
.end method

.method public T()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationView;->o:Z

    .line 3
    return v0
.end method

.method public W(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->F(Landroid/view/View;)V

    .line 6
    return-void
.end method

.method public Y(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationView;->p:Z

    .line 3
    return-void
.end method

.method public Z(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->h:Lcom/google/android/material/internal/s;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/h;->findItem(I)Landroid/view/MenuItem;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 11
    check-cast p1, Landroidx/appcompat/view/menu/k;

    .line 13
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->H(Landroidx/appcompat/view/menu/k;)V

    .line 16
    :cond_0
    return-void
.end method

.method public a0(Landroid/view/MenuItem;)V
    .locals 1
    .param p1    # Landroid/view/MenuItem;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->h:Lcom/google/android/material/internal/s;

    .line 3
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/h;->findItem(I)Landroid/view/MenuItem;

    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 15
    check-cast p1, Landroidx/appcompat/view/menu/k;

    .line 17
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->H(Landroidx/appcompat/view/menu/k;)V

    .line 20
    return-void

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 23
    const-string v0, "Called setCheckedItem(MenuItem) with an item that is not in the current menu."

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1
.end method

.method public b(Landroidx/activity/m;)V
    .locals 1
    .param p1    # Landroidx/activity/m;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationView;->X()Landroid/util/Pair;

    .line 4
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->x:Lcom/google/android/material/motion/j;

    .line 6
    invoke-virtual {v0, p1}, Lcom/google/android/material/motion/j;->j(Landroidx/activity/m;)V

    .line 9
    return-void
.end method

.method public b0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->I(I)V

    .line 6
    return-void
.end method

.method public c(Landroidx/activity/m;)V
    .locals 2
    .param p1    # Landroidx/activity/m;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationView;->X()Landroid/util/Pair;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->x:Lcom/google/android/material/motion/j;

    .line 7
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 9
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout$LayoutParams;

    .line 11
    iget v0, v0, Landroidx/drawerlayout/widget/DrawerLayout$LayoutParams;->a:I

    .line 13
    invoke-virtual {v1, p1, v0}, Lcom/google/android/material/motion/j;->l(Landroidx/activity/m;I)V

    .line 16
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationView;->t:Z

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->x:Lcom/google/android/material/motion/j;

    .line 22
    invoke-virtual {p1}, Landroidx/activity/m;->b()F

    .line 25
    move-result p1

    .line 26
    invoke-virtual {v0, p1}, Lcom/google/android/material/motion/a;->a(F)F

    .line 29
    move-result p1

    .line 30
    const/4 v0, 0x0

    .line 31
    iget v1, p0, Lcom/google/android/material/navigation/NavigationView;->u:I

    .line 33
    invoke-static {v0, v1, p1}, Lcom/google/android/material/animation/c;->c(IIF)I

    .line 36
    move-result p1

    .line 37
    iput p1, p0, Lcom/google/android/material/navigation/NavigationView;->s:I

    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 42
    move-result p1

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 46
    move-result v0

    .line 47
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/navigation/NavigationView;->V(II)V

    .line 50
    :cond_0
    return-void
.end method

.method public c0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->J(I)V

    .line 6
    return-void
.end method

.method protected d(Landroidx/core/view/o3;)V
    .locals 1
    .param p1    # Landroidx/core/view/o3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->k(Landroidx/core/view/o3;)V

    .line 6
    return-void
.end method

.method public d0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationView;->r:Z

    .line 3
    return-void
.end method

.method protected dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 2
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->v:Lcom/google/android/material/shape/w;

    .line 3
    new-instance v1, Lcom/google/android/material/navigation/i;

    .line 5
    invoke-direct {v1, p0}, Lcom/google/android/material/navigation/i;-><init>(Lcom/google/android/material/navigation/NavigationView;)V

    .line 8
    invoke-virtual {v0, p1, v1}, Lcom/google/android/material/shape/w;->e(Landroid/graphics/Canvas;Ll5/a$a;)V

    .line 11
    return-void
.end method

.method public e()V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationView;->X()Landroid/util/Pair;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 7
    check-cast v1, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 9
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationView;->x:Lcom/google/android/material/motion/j;

    .line 11
    invoke-virtual {v2}, Lcom/google/android/material/motion/a;->c()Landroidx/activity/m;

    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_1

    .line 17
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    const/16 v4, 0x22

    .line 21
    if-ge v3, v4, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 26
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout$LayoutParams;

    .line 28
    iget v0, v0, Landroidx/drawerlayout/widget/DrawerLayout$LayoutParams;->a:I

    .line 30
    invoke-static {v1, p0}, Lcom/google/android/material/navigation/c;->b(Landroidx/drawerlayout/widget/DrawerLayout;Landroid/view/View;)Landroid/animation/Animator$AnimatorListener;

    .line 33
    move-result-object v3

    .line 34
    new-instance v4, Lcom/google/android/material/navigation/b;

    .line 36
    invoke-direct {v4, v1}, Lcom/google/android/material/navigation/b;-><init>(Landroidx/drawerlayout/widget/DrawerLayout;)V

    .line 39
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->x:Lcom/google/android/material/motion/j;

    .line 41
    invoke-virtual {v1, v2, v0, v3, v4}, Lcom/google/android/material/motion/j;->h(Landroidx/activity/m;ILandroid/animation/Animator$AnimatorListener;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 44
    return-void

    .line 45
    :cond_1
    :goto_0
    invoke-virtual {v1, p0}, Landroidx/drawerlayout/widget/DrawerLayout;->f(Landroid/view/View;)V

    .line 48
    return-void
.end method

.method public e0(Z)V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->v:Lcom/google/android/material/shape/w;

    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/google/android/material/shape/w;->h(Landroid/view/View;Z)V

    .line 6
    return-void
.end method

.method public f0(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->L(Landroid/graphics/drawable/Drawable;)V

    .line 6
    return-void
.end method

.method public g()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationView;->X()Landroid/util/Pair;

    .line 4
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->x:Lcom/google/android/material/motion/j;

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/motion/j;->f()V

    .line 9
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationView;->U()V

    .line 12
    return-void
.end method

.method public g0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationView;->f0(Landroid/graphics/drawable/Drawable;)V

    .line 12
    return-void
.end method

.method public h0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->N(I)V

    .line 6
    return-void
.end method

.method public i0(I)V
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/q;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->N(I)V

    .line 14
    return-void
.end method

.method public j0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->O(I)V

    .line 6
    return-void
.end method

.method public k0(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->O(I)V

    .line 14
    return-void
.end method

.method public l0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->P(I)V

    .line 6
    return-void
.end method

.method public m0(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->Q(Landroid/content/res/ColorStateList;)V

    .line 6
    return-void
.end method

.method public n0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->R(I)V

    .line 6
    return-void
.end method

.method public o0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->S(I)V

    .line 6
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/internal/ScrimInsetsFrameLayout;->onAttachedToWindow()V

    .line 4
    invoke-static {p0}, Lcom/google/android/material/shape/l;->e(Landroid/view/View;)V

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 13
    if-eqz v1, :cond_0

    .line 15
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 17
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->A:Lcom/google/android/material/navigation/NavigationView$d;

    .line 19
    invoke-virtual {v1}, Lcom/google/android/material/navigation/NavigationView$d;->e()V

    .line 22
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->A:Lcom/google/android/material/navigation/NavigationView$d;

    .line 24
    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->Q(Landroidx/drawerlayout/widget/DrawerLayout$e;)V

    .line 27
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->A:Lcom/google/android/material/navigation/NavigationView$d;

    .line 29
    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->a(Landroidx/drawerlayout/widget/DrawerLayout$e;)V

    .line 32
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->y:Lcom/google/android/material/motion/c;

    .line 34
    invoke-virtual {v1}, Lcom/google/android/material/motion/c;->b()Z

    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_0

    .line 40
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->z:Landroidx/drawerlayout/widget/DrawerLayout$e;

    .line 42
    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->Q(Landroidx/drawerlayout/widget/DrawerLayout$e;)V

    .line 45
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->z:Landroidx/drawerlayout/widget/DrawerLayout$e;

    .line 47
    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->a(Landroidx/drawerlayout/widget/DrawerLayout$e;)V

    .line 50
    invoke-virtual {v0, p0}, Landroidx/drawerlayout/widget/DrawerLayout;->F(Landroid/view/View;)Z

    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 56
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->y:Lcom/google/android/material/motion/c;

    .line 58
    invoke-virtual {v0}, Lcom/google/android/material/motion/c;->e()V

    .line 61
    :cond_0
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/internal/ScrimInsetsFrameLayout;->onDetachedFromWindow()V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->n:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    move-result-object v0

    .line 17
    instance-of v1, v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 19
    if-eqz v1, :cond_0

    .line 21
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 23
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->z:Landroidx/drawerlayout/widget/DrawerLayout$e;

    .line 25
    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->Q(Landroidx/drawerlayout/widget/DrawerLayout$e;)V

    .line 28
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->A:Lcom/google/android/material/navigation/NavigationView$d;

    .line 30
    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->Q(Landroidx/drawerlayout/widget/DrawerLayout$e;)V

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->y:Lcom/google/android/material/motion/c;

    .line 35
    invoke-virtual {v0}, Lcom/google/android/material/motion/c;->f()V

    .line 38
    return-void
.end method

.method protected onMeasure(II)V
    .locals 3

    .prologue
    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, -0x80000000

    .line 7
    const/high16 v2, 0x40000000    # 2.0f

    .line 9
    if-eq v0, v1, :cond_1

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget p1, p0, Lcom/google/android/material/navigation/NavigationView;->k:I

    .line 16
    invoke-static {p1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 19
    move-result p1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 24
    move-result p1

    .line 25
    iget v0, p0, Lcom/google/android/material/navigation/NavigationView;->k:I

    .line 27
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 30
    move-result p1

    .line 31
    invoke-static {p1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 34
    move-result p1

    .line 35
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 38
    return-void
.end method

.method protected onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/android/material/navigation/NavigationView$SavedState;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/google/android/material/navigation/NavigationView$SavedState;

    .line 11
    invoke-virtual {p1}, Landroidx/customview/view/AbsSavedState;->a()Landroid/os/Parcelable;

    .line 14
    move-result-object v0

    .line 15
    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 18
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->h:Lcom/google/android/material/internal/s;

    .line 20
    iget-object p1, p1, Lcom/google/android/material/navigation/NavigationView$SavedState;->c:Landroid/os/Bundle;

    .line 22
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/h;->V(Landroid/os/Bundle;)V

    .line 25
    return-void
.end method

.method protected onSaveInstanceState()Landroid/os/Parcelable;
    .locals 3

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/google/android/material/navigation/NavigationView$SavedState;

    .line 7
    invoke-direct {v1, v0}, Lcom/google/android/material/navigation/NavigationView$SavedState;-><init>(Landroid/os/Parcelable;)V

    .line 10
    new-instance v0, Landroid/os/Bundle;

    .line 12
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 15
    iput-object v0, v1, Lcom/google/android/material/navigation/NavigationView$SavedState;->c:Landroid/os/Bundle;

    .line 17
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationView;->h:Lcom/google/android/material/internal/s;

    .line 19
    invoke-virtual {v2, v0}, Landroidx/appcompat/view/menu/h;->X(Landroid/os/Bundle;)V

    .line 22
    return-object v1
.end method

.method protected onSizeChanged(IIII)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/navigation/NavigationView;->V(II)V

    .line 7
    return-void
.end method

.method public p0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->T(Z)V

    .line 6
    return-void
.end method

.method public q0(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->U(Landroid/content/res/ColorStateList;)V

    .line 6
    return-void
.end method

.method public r0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->V(I)V

    .line 6
    return-void
.end method

.method public s(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->c(Landroid/view/View;)V

    .line 6
    return-void
.end method

.method public s0(I)V
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/q;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->V(I)V

    .line 14
    return-void
.end method

.method public setElevation(F)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setElevation(F)V

    .line 4
    invoke-static {p0, p1}, Lcom/google/android/material/shape/l;->d(Landroid/view/View;F)V

    .line 7
    return-void
.end method

.method public setOverScrollMode(I)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setOverScrollMode(I)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->W(I)V

    .line 11
    :cond_0
    return-void
.end method

.method public t0(Lcom/google/android/material/navigation/NavigationView$e;)V
    .locals 0
    .param p1    # Lcom/google/android/material/navigation/NavigationView$e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lcom/google/android/material/navigation/NavigationView$e;

    .line 3
    return-void
.end method

.method public u0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationView;->q:Z

    .line 3
    return-void
.end method

.method public v0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->Y(I)V

    .line 6
    return-void
.end method

.method w()Lcom/google/android/material/motion/j;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->x:Lcom/google/android/material/motion/j;

    .line 3
    return-object v0
.end method

.method public w0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/t;->Z(I)V

    .line 6
    return-void
.end method

.method public x()Landroid/view/MenuItem;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->o()Landroidx/appcompat/view/menu/k;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public x0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationView;->o:Z

    .line 3
    return-void
.end method

.method public y()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->p()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public z()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/internal/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/internal/t;->q()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

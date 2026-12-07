.class public abstract Lcom/google/android/material/navigation/NavigationBarMenuView;
.super Landroid/view/ViewGroup;
.source "NavigationBarMenuView.java"

# interfaces
.implements Landroidx/appcompat/view/menu/p;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field private static final C2:I = -0x1

.field private static final D2:[I

.field private static final E2:[I

.field private static final F2:I = -0x1

.field private static final G2:I = 0x7


# instance fields
.field private A:Z

.field private A2:Z

.field private B:I

.field private final B2:Landroid/graphics/Rect;

.field private C:I

.field private D:I

.field private E:I

.field private F:I

.field private G:I

.field private H:I

.field private I:Lcom/google/android/material/shape/r;

.field private L:Z

.field private M:Landroid/content/res/ColorStateList;

.field private Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

.field private Q1:Z

.field private final a:Landroidx/transition/TransitionSet;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final b:Landroid/view/View$OnClickListener;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private c:Landroidx/core/util/s$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/s$a<",
            "Lcom/google/android/material/navigation/NavigationBarItemView;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Landroid/util/SparseArray;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/view/View$OnTouchListener;",
            ">;"
        }
    .end annotation
.end field

.field private e:I

.field private f:I

.field private g:[Lcom/google/android/material/navigation/g;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:I

.field private i:I

.field private j:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:I
    .annotation build Landroidx/annotation/r;
    .end annotation
.end field

.field private l:Landroid/content/res/ColorStateList;

.field private final m:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private n:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private o:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private p:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private p0:Lcom/google/android/material/navigation/f;

.field private p1:Z

.field private p2:I

.field private q:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private r:Z

.field private s:Landroid/graphics/drawable/Drawable;

.field private t:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private u:I

.field private final v:Landroid/util/SparseArray;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/google/android/material/badge/a;",
            ">;"
        }
    .end annotation
.end field

.field private w:I

.field private w2:I

.field private x:I

.field private x2:Z

.field private y:I

.field private y2:Landroid/view/MenuItem;

.field private z:I

.field private z2:I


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
    sput-object v0, Lcom/google/android/material/navigation/NavigationBarMenuView;->D2:[I

    .line 10
    const v0, -0x101009e

    .line 13
    filled-new-array {v0}, [I

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/google/android/material/navigation/NavigationBarMenuView;->E2:[I

    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 5
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    .line 4
    new-instance p1, Landroid/util/SparseArray;

    .line 6
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->d:Landroid/util/SparseArray;

    .line 11
    const/4 p1, -0x1

    .line 12
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->h:I

    .line 14
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->i:I

    .line 16
    new-instance v0, Landroid/util/SparseArray;

    .line 18
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 21
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 23
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->w:I

    .line 25
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->x:I

    .line 27
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->y:I

    .line 29
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->z:I

    .line 31
    const/16 p1, 0x31

    .line 33
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->H:I

    .line 35
    const/4 p1, 0x0

    .line 36
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->L:Z

    .line 38
    const/4 v0, 0x1

    .line 39
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p2:I

    .line 41
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->w2:I

    .line 43
    const/4 v1, 0x0

    .line 44
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->y2:Landroid/view/MenuItem;

    .line 46
    const/4 v2, 0x7

    .line 47
    iput v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->z2:I

    .line 49
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->A2:Z

    .line 51
    new-instance v2, Landroid/graphics/Rect;

    .line 53
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 56
    iput-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->B2:Landroid/graphics/Rect;

    .line 58
    const v2, 0x1010038

    .line 61
    invoke-virtual {p0, v2}, Lcom/google/android/material/navigation/NavigationBarMenuView;->f(I)Landroid/content/res/ColorStateList;

    .line 64
    move-result-object v2

    .line 65
    iput-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->m:Landroid/content/res/ColorStateList;

    .line 67
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_0

    .line 73
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->a:Landroidx/transition/TransitionSet;

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    new-instance v1, Landroidx/transition/AutoTransition;

    .line 78
    invoke-direct {v1}, Landroidx/transition/AutoTransition;-><init>()V

    .line 81
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->a:Landroidx/transition/TransitionSet;

    .line 83
    invoke-virtual {v1, p1}, Landroidx/transition/TransitionSet;->k1(I)Landroidx/transition/TransitionSet;

    .line 86
    const-class p1, Landroid/widget/TextView;

    .line 88
    invoke-virtual {v1, p1, v0}, Landroidx/transition/TransitionSet;->E(Ljava/lang/Class;Z)Landroidx/transition/Transition;

    .line 91
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 94
    move-result-object p1

    .line 95
    sget v2, Lk5/a$c;->Q9:I

    .line 97
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 100
    move-result-object v3

    .line 101
    sget v4, Lk5/a$i;->N:I

    .line 103
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getInteger(I)I

    .line 106
    move-result v3

    .line 107
    invoke-static {p1, v2, v3}, Lcom/google/android/material/resources/b;->h(Landroid/content/Context;II)I

    .line 110
    move-result p1

    .line 111
    int-to-long v2, p1

    .line 112
    invoke-virtual {v1, v2, v3}, Landroidx/transition/TransitionSet;->i1(J)Landroidx/transition/TransitionSet;

    .line 115
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 118
    move-result-object p1

    .line 119
    sget v2, Lk5/a$c;->da:I

    .line 121
    sget-object v3, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 123
    invoke-static {p1, v2, v3}, Lcom/google/android/material/motion/k;->g(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {v1, p1}, Landroidx/transition/TransitionSet;->j1(Landroid/animation/TimeInterpolator;)Landroidx/transition/TransitionSet;

    .line 130
    new-instance p1, Lcom/google/android/material/internal/a0;

    .line 132
    invoke-direct {p1}, Landroidx/transition/Transition;-><init>()V

    .line 135
    invoke-virtual {v1, p1}, Landroidx/transition/TransitionSet;->T0(Landroidx/transition/Transition;)Landroidx/transition/TransitionSet;

    .line 138
    :goto_0
    new-instance p1, Lcom/google/android/material/navigation/NavigationBarMenuView$a;

    .line 140
    invoke-direct {p1, p0}, Lcom/google/android/material/navigation/NavigationBarMenuView$a;-><init>(Lcom/google/android/material/navigation/NavigationBarMenuView;)V

    .line 143
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->b:Landroid/view/View$OnClickListener;

    .line 145
    invoke-virtual {p0, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 148
    return-void
.end method

.method private Q()Lcom/google/android/material/navigation/NavigationBarItemView;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->c:Landroidx/core/util/s$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/core/util/s$a;->a()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->i(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 22
    move-result-object v0

    .line 23
    :cond_1
    return-object v0
.end method

.method private U0(I)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->Z(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    const-string p1, " is not a valid view id"

    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    throw v0
.end method

.method private X()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_7

    .line 6
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 8
    if-eqz v0, :cond_7

    .line 10
    invoke-virtual {v0}, Lcom/google/android/material/navigation/f;->g()I

    .line 13
    move-result v0

    .line 14
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 16
    array-length v2, v2

    .line 17
    if-eq v0, v2, :cond_0

    .line 19
    goto :goto_3

    .line 20
    :cond_0
    move v0, v1

    .line 21
    :goto_0
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 23
    array-length v2, v2

    .line 24
    const/4 v3, 0x1

    .line 25
    if-ge v0, v2, :cond_6

    .line 27
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 29
    invoke-virtual {v2, v0}, Lcom/google/android/material/navigation/f;->b(I)Landroid/view/MenuItem;

    .line 32
    move-result-object v2

    .line 33
    instance-of v2, v2, Lcom/google/android/material/navigation/a;

    .line 35
    if-eqz v2, :cond_1

    .line 37
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 39
    aget-object v2, v2, v0

    .line 41
    instance-of v2, v2, Lcom/google/android/material/navigation/NavigationBarDividerView;

    .line 43
    if-nez v2, :cond_1

    .line 45
    return v1

    .line 46
    :cond_1
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 48
    invoke-virtual {v2, v0}, Lcom/google/android/material/navigation/f;->b(I)Landroid/view/MenuItem;

    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v2}, Landroid/view/MenuItem;->hasSubMenu()Z

    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_2

    .line 58
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 60
    aget-object v2, v2, v0

    .line 62
    instance-of v2, v2, Lcom/google/android/material/navigation/NavigationBarSubheaderView;

    .line 64
    if-nez v2, :cond_2

    .line 66
    move v2, v3

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    move v2, v1

    .line 69
    :goto_1
    iget-object v4, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 71
    invoke-virtual {v4, v0}, Lcom/google/android/material/navigation/f;->b(I)Landroid/view/MenuItem;

    .line 74
    move-result-object v4

    .line 75
    invoke-interface {v4}, Landroid/view/MenuItem;->hasSubMenu()Z

    .line 78
    move-result v4

    .line 79
    if-nez v4, :cond_3

    .line 81
    iget-object v4, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 83
    aget-object v4, v4, v0

    .line 85
    instance-of v4, v4, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 87
    if-nez v4, :cond_3

    .line 89
    goto :goto_2

    .line 90
    :cond_3
    move v3, v1

    .line 91
    :goto_2
    iget-object v4, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 93
    invoke-virtual {v4, v0}, Lcom/google/android/material/navigation/f;->b(I)Landroid/view/MenuItem;

    .line 96
    move-result-object v4

    .line 97
    instance-of v4, v4, Lcom/google/android/material/navigation/a;

    .line 99
    if-nez v4, :cond_5

    .line 101
    if-nez v2, :cond_4

    .line 103
    if-eqz v3, :cond_5

    .line 105
    :cond_4
    return v1

    .line 106
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 108
    goto :goto_0

    .line 109
    :cond_6
    return v3

    .line 110
    :cond_7
    :goto_3
    return v1
.end method

.method private Z(I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_0

    .line 4
    const/4 p1, 0x1

    .line 5
    return p1

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method static synthetic a(Lcom/google/android/material/navigation/NavigationBarMenuView;)Lcom/google/android/material/navigation/NavigationBarPresenter;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 3
    return-object p0
.end method

.method private a0()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->c:Landroidx/core/util/s$a;

    .line 7
    if-eqz v1, :cond_1

    .line 9
    array-length v1, v0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    aget-object v3, v0, v2

    .line 15
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 17
    if-eqz v4, :cond_0

    .line 19
    iget-object v4, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->c:Landroidx/core/util/s$a;

    .line 21
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 23
    invoke-interface {v4, v3}, Landroidx/core/util/s$a;->b(Ljava/lang/Object;)Z

    .line 26
    invoke-virtual {v3}, Lcom/google/android/material/navigation/NavigationBarItemView;->i()V

    .line 29
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method

.method static synthetic b(Lcom/google/android/material/navigation/NavigationBarMenuView;)Lcom/google/android/material/navigation/f;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 3
    return-object p0
.end method

.method private c0()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    iget-object v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 10
    invoke-virtual {v3}, Lcom/google/android/material/navigation/f;->g()I

    .line 13
    move-result v3

    .line 14
    if-ge v2, v3, :cond_0

    .line 16
    iget-object v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 18
    invoke-virtual {v3, v2}, Lcom/google/android/material/navigation/f;->b(I)Landroid/view/MenuItem;

    .line 21
    move-result-object v3

    .line 22
    invoke-interface {v3}, Landroid/view/MenuItem;->getItemId()I

    .line 25
    move-result v3

    .line 26
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 33
    add-int/lit8 v2, v2, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    :goto_1
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 38
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 41
    move-result v2

    .line 42
    if-ge v1, v2, :cond_2

    .line 44
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 46
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 49
    move-result v2

    .line 50
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_1

    .line 60
    iget-object v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 62
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->delete(I)V

    .line 65
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    return-void
.end method

.method private f0(Lcom/google/android/material/navigation/NavigationBarItemView;)V
    .locals 2
    .param p1    # Lcom/google/android/material/navigation/NavigationBarItemView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->Z(I)Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 14
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/google/android/material/badge/a;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    invoke-virtual {p1, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->S(Lcom/google/android/material/badge/a;)V

    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method private g()Landroid/graphics/drawable/Drawable;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->I:Lcom/google/android/material/shape/r;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->M:Landroid/content/res/ColorStateList;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Lcom/google/android/material/shape/k;

    .line 11
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->I:Lcom/google/android/material/shape/r;

    .line 13
    invoke-direct {v0, v1}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/r;)V

    .line 16
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->M:Landroid/content/res/ColorStateList;

    .line 18
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/k;->D0(Landroid/content/res/ColorStateList;)V

    .line 21
    return-object v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return-object v0
.end method

.method private h(ILandroidx/appcompat/view/menu/k;ZZ)Lcom/google/android/material/navigation/NavigationBarItemView;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/navigation/NavigationBarPresenter;->k(Z)V

    .line 7
    invoke-virtual {p2, v1}, Landroidx/appcompat/view/menu/k;->setCheckable(Z)Landroid/view/MenuItem;

    .line 10
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lcom/google/android/material/navigation/NavigationBarPresenter;->k(Z)V

    .line 16
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q()Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->o0(Z)V

    .line 23
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p2:I

    .line 25
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->i0(I)V

    .line 28
    iget-object p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->j:Landroid/content/res/ColorStateList;

    .line 30
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->Y(Landroid/content/res/ColorStateList;)V

    .line 33
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->k:I

    .line 35
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->X(I)V

    .line 38
    iget-object p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->m:Landroid/content/res/ColorStateList;

    .line 40
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->u0(Landroid/content/res/ColorStateList;)V

    .line 43
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->n:I

    .line 45
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->s0(I)V

    .line 48
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->o:I

    .line 50
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->p0(I)V

    .line 53
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p:I

    .line 55
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->V(I)V

    .line 58
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->q:I

    .line 60
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->U(I)V

    .line 63
    iget-boolean p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->r:Z

    .line 65
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->q0(Z)V

    .line 68
    iget-object p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->l:Landroid/content/res/ColorStateList;

    .line 70
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->u0(Landroid/content/res/ColorStateList;)V

    .line 73
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->w:I

    .line 75
    const/4 v2, -0x1

    .line 76
    if-eq p3, v2, :cond_0

    .line 78
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->e0(I)V

    .line 81
    :cond_0
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->x:I

    .line 83
    if-eq p3, v2, :cond_1

    .line 85
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->d0(I)V

    .line 88
    :cond_1
    iget-boolean p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p1:Z

    .line 90
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->n0(Z)V

    .line 93
    iget-boolean p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q1:Z

    .line 95
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->h0(Z)V

    .line 98
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->y:I

    .line 100
    if-eq p3, v2, :cond_2

    .line 102
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->N(I)V

    .line 105
    :cond_2
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->z:I

    .line 107
    if-eq p3, v2, :cond_3

    .line 109
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->W(I)V

    .line 112
    :cond_3
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->B:I

    .line 114
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->R(I)V

    .line 117
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->C:I

    .line 119
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->M(I)V

    .line 122
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->D:I

    .line 124
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->L(I)V

    .line 127
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->E:I

    .line 129
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->I(I)V

    .line 132
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->F:I

    .line 134
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->O(I)V

    .line 137
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->H:I

    .line 139
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->b0(I)V

    .line 142
    iget-object p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->B2:Landroid/graphics/Rect;

    .line 144
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->K(Landroid/graphics/Rect;)V

    .line 147
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->G:I

    .line 149
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->J(I)V

    .line 152
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->g()Landroid/graphics/drawable/Drawable;

    .line 155
    move-result-object p3

    .line 156
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->G(Landroid/graphics/drawable/Drawable;)V

    .line 159
    iget-boolean p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->L:Z

    .line 161
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->Q(Z)V

    .line 164
    iget-boolean p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->A:Z

    .line 166
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->H(Z)V

    .line 169
    iget-object p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->s:Landroid/graphics/drawable/Drawable;

    .line 171
    if-eqz p3, :cond_4

    .line 173
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->a0(Landroid/graphics/drawable/Drawable;)V

    .line 176
    goto :goto_0

    .line 177
    :cond_4
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->u:I

    .line 179
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->Z(I)V

    .line 182
    :goto_0
    iget-object p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->t:Landroid/content/res/ColorStateList;

    .line 184
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->g0(Landroid/content/res/ColorStateList;)V

    .line 187
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->e:I

    .line 189
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->k0(I)V

    .line 192
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->f:I

    .line 194
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->c0(I)V

    .line 197
    invoke-virtual {v0, p4}, Lcom/google/android/material/navigation/NavigationBarItemView;->h(Z)V

    .line 200
    iget-boolean p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->x2:Z

    .line 202
    invoke-virtual {v0, p3}, Lcom/google/android/material/navigation/NavigationBarItemView;->a(Z)V

    .line 205
    invoke-virtual {v0, p2, v1}, Lcom/google/android/material/navigation/NavigationBarItemView;->n(Landroidx/appcompat/view/menu/k;I)V

    .line 208
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->f0(I)V

    .line 211
    invoke-virtual {p2}, Landroidx/appcompat/view/menu/k;->getItemId()I

    .line 214
    move-result p2

    .line 215
    iget-object p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->d:Landroid/util/SparseArray;

    .line 217
    invoke-virtual {p3, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 220
    move-result-object p3

    .line 221
    check-cast p3, Landroid/view/View$OnTouchListener;

    .line 223
    invoke-virtual {v0, p3}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 226
    iget-object p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->b:Landroid/view/View$OnClickListener;

    .line 228
    invoke-virtual {v0, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 231
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->h:I

    .line 233
    if-eqz p3, :cond_5

    .line 235
    if-ne p2, p3, :cond_5

    .line 237
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->i:I

    .line 239
    :cond_5
    invoke-direct {p0, v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->f0(Lcom/google/android/material/navigation/NavigationBarItemView;)V

    .line 242
    return-object v0
.end method

.method private n()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->z2:I

    .line 3
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 5
    invoke-virtual {v1}, Lcom/google/android/material/navigation/f;->d()I

    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method


# virtual methods
.method public A()Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->I:Lcom/google/android/material/shape/r;

    .line 3
    return-object v0
.end method

.method public A0(I)V
    .locals 5

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->H:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->b0(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public B()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->B:I

    .line 3
    return v0
.end method

.method public B0(I)V
    .locals 5

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->f:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->c0(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public C()Landroid/graphics/drawable/Drawable;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    array-length v1, v0

    .line 6
    if-lez v1, :cond_1

    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_1

    .line 12
    aget-object v3, v0, v2

    .line 14
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 16
    if-eqz v4, :cond_0

    .line 18
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 20
    invoke-virtual {v3}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->s:Landroid/graphics/drawable/Drawable;

    .line 30
    return-object v0
.end method

.method public C0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->k:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->X(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public D()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->u:I

    .line 3
    return v0
.end method

.method public D0(ILandroid/view/View$OnTouchListener;)V
    .locals 5
    .param p2    # Landroid/view/View$OnTouchListener;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->d:Landroid/util/SparseArray;

    .line 5
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->remove(I)V

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->d:Landroid/util/SparseArray;

    .line 11
    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 14
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 16
    if-eqz v0, :cond_2

    .line 18
    array-length v1, v0

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_1
    if-ge v2, v1, :cond_2

    .line 22
    aget-object v3, v0, v2

    .line 24
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 26
    if-eqz v4, :cond_1

    .line 28
    invoke-interface {v3}, Landroidx/appcompat/view/menu/p$a;->r()Landroidx/appcompat/view/menu/k;

    .line 31
    move-result-object v4

    .line 32
    if-eqz v4, :cond_1

    .line 34
    invoke-interface {v3}, Landroidx/appcompat/view/menu/p$a;->r()Landroidx/appcompat/view/menu/k;

    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v4}, Landroidx/appcompat/view/menu/k;->getItemId()I

    .line 41
    move-result v4

    .line 42
    if-ne v4, p1, :cond_1

    .line 44
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 46
    invoke-virtual {v3, p2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 49
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    return-void
.end method

.method public E()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->H:I

    .line 3
    return v0
.end method

.method public E0(I)V
    .locals 4
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->x:I

    .line 3
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz p1, :cond_1

    .line 7
    array-length v0, p1

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_1

    .line 11
    aget-object v2, p1, v1

    .line 13
    instance-of v3, v2, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v3, :cond_0

    .line 17
    check-cast v2, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    iget v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->x:I

    .line 21
    invoke-virtual {v2, v3}, Lcom/google/android/material/navigation/NavigationBarItemView;->d0(I)V

    .line 24
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-void
.end method

.method public F()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->f:I

    .line 3
    return v0
.end method

.method public F0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->w:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->e0(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public G()I
    .locals 1
    .annotation build Landroidx/annotation/r;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->k:I

    .line 3
    return v0
.end method

.method public G0(Landroid/content/res/ColorStateList;)V
    .locals 5
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->t:Landroid/content/res/ColorStateList;

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->g0(Landroid/content/res/ColorStateList;)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public H()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->x:I

    .line 3
    return v0
.end method

.method public H0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->o:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->p0(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public I()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->w:I

    .line 3
    return v0
.end method

.method public I0(Z)V
    .locals 5

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->r:Z

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->q0(Z)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public J()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->t:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method public J0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->n:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->s0(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public K()I
    .locals 1
    .annotation build Landroidx/annotation/h1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->o:I

    .line 3
    return v0
.end method

.method public K0(Landroid/content/res/ColorStateList;)V
    .locals 5
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->l:Landroid/content/res/ColorStateList;

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->u0(Landroid/content/res/ColorStateList;)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public L()I
    .locals 1
    .annotation build Landroidx/annotation/h1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->n:I

    .line 3
    return v0
.end method

.method public L0(Z)V
    .locals 5

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q1:Z

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->h0(Z)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public M()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->l:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method public M0(I)V
    .locals 5

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p2:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->i0(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public N()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p2:I

    .line 3
    return v0
.end method

.method public N0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->e:I

    .line 3
    return-void
.end method

.method public O()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->e:I

    .line 3
    return v0
.end method

.method public O0(Z)V
    .locals 5

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p1:Z

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->n0(Z)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method protected P()Lcom/google/android/material/navigation/f;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 3
    return-object v0
.end method

.method public P0(Lcom/google/android/material/navigation/NavigationBarPresenter;)V
    .locals 0
    .param p1    # Lcom/google/android/material/navigation/NavigationBarPresenter;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 3
    return-void
.end method

.method public Q0(Z)V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->A2:Z

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->A2:Z

    .line 8
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 10
    if-eqz v0, :cond_2

    .line 12
    array-length v1, v0

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_2

    .line 16
    aget-object v3, v0, v2

    .line 18
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarDividerView;

    .line 20
    if-eqz v4, :cond_1

    .line 22
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarDividerView;

    .line 24
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarDividerView;->c(Z)V

    .line 27
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    :goto_1
    return-void
.end method

.method R(I)Lcom/google/android/material/badge/a;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->U0(I)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 6
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/google/android/material/badge/a;

    .line 12
    if-nez v0, :cond_0

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/google/android/material/badge/a;->g(Landroid/content/Context;)Lcom/google/android/material/badge/a;

    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 24
    invoke-virtual {v1, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 27
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->j(I)Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-virtual {p1, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->S(Lcom/google/android/material/badge/a;)V

    .line 36
    :cond_1
    return-object v0
.end method

.method R0(I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/f;->g()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_1

    .line 10
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 12
    invoke-virtual {v2, v1}, Lcom/google/android/material/navigation/f;->b(I)Landroid/view/MenuItem;

    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v2}, Landroid/view/MenuItem;->getItemId()I

    .line 19
    move-result v3

    .line 20
    if-ne p1, v3, :cond_0

    .line 22
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->h:I

    .line 24
    iput v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->i:I

    .line 26
    invoke-virtual {p0, v2}, Lcom/google/android/material/navigation/NavigationBarMenuView;->g0(Landroid/view/MenuItem;)V

    .line 29
    return-void

    .line 30
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method public S()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q1:Z

    .line 3
    return v0
.end method

.method public S0(I)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    aget-object v3, v0, v2

    .line 11
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 13
    if-eqz v4, :cond_0

    .line 15
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 17
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->A0(I)V

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return-void
.end method

.method public T()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->h:I

    .line 3
    return v0
.end method

.method public T0()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 3
    if-eqz v0, :cond_7

    .line 5
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto/16 :goto_2

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Lcom/google/android/material/navigation/NavigationBarPresenter;->k(Z)V

    .line 17
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 19
    invoke-virtual {v0}, Lcom/google/android/material/navigation/f;->f()V

    .line 22
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v2}, Lcom/google/android/material/navigation/NavigationBarPresenter;->k(Z)V

    .line 28
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->X()Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 34
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->e()V

    .line 37
    return-void

    .line 38
    :cond_1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->h:I

    .line 40
    iget-object v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 42
    invoke-virtual {v3}, Lcom/google/android/material/navigation/f;->g()I

    .line 45
    move-result v3

    .line 46
    move v4, v2

    .line 47
    :goto_0
    if-ge v4, v3, :cond_3

    .line 49
    iget-object v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 51
    invoke-virtual {v5, v4}, Lcom/google/android/material/navigation/f;->b(I)Landroid/view/MenuItem;

    .line 54
    move-result-object v5

    .line 55
    invoke-interface {v5}, Landroid/view/MenuItem;->isChecked()Z

    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_2

    .line 61
    invoke-virtual {p0, v5}, Lcom/google/android/material/navigation/NavigationBarMenuView;->g0(Landroid/view/MenuItem;)V

    .line 64
    invoke-interface {v5}, Landroid/view/MenuItem;->getItemId()I

    .line 67
    move-result v5

    .line 68
    iput v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->h:I

    .line 70
    iput v4, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->i:I

    .line 72
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    iget v4, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->h:I

    .line 77
    if-eq v0, v4, :cond_4

    .line 79
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->a:Landroidx/transition/TransitionSet;

    .line 81
    if-eqz v0, :cond_4

    .line 83
    invoke-static {p0, v0}, Landroidx/transition/c0;->b(Landroid/view/ViewGroup;Landroidx/transition/Transition;)V

    .line 86
    :cond_4
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->e:I

    .line 88
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->o()I

    .line 91
    move-result v4

    .line 92
    invoke-virtual {p0, v0, v4}, Lcom/google/android/material/navigation/NavigationBarMenuView;->Y(II)Z

    .line 95
    move-result v0

    .line 96
    move v4, v2

    .line 97
    :goto_1
    if-ge v4, v3, :cond_7

    .line 99
    iget-object v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 101
    invoke-virtual {v5, v1}, Lcom/google/android/material/navigation/NavigationBarPresenter;->k(Z)V

    .line 104
    iget-object v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 106
    aget-object v5, v5, v4

    .line 108
    iget-boolean v6, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->x2:Z

    .line 110
    invoke-interface {v5, v6}, Lcom/google/android/material/navigation/g;->a(Z)V

    .line 113
    iget-object v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 115
    aget-object v5, v5, v4

    .line 117
    instance-of v6, v5, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 119
    if-eqz v6, :cond_5

    .line 121
    check-cast v5, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 123
    iget v6, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->e:I

    .line 125
    invoke-virtual {v5, v6}, Lcom/google/android/material/navigation/NavigationBarItemView;->k0(I)V

    .line 128
    iget v6, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->f:I

    .line 130
    invoke-virtual {v5, v6}, Lcom/google/android/material/navigation/NavigationBarItemView;->c0(I)V

    .line 133
    iget v6, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->H:I

    .line 135
    invoke-virtual {v5, v6}, Lcom/google/android/material/navigation/NavigationBarItemView;->b0(I)V

    .line 138
    invoke-virtual {v5, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->o0(Z)V

    .line 141
    :cond_5
    iget-object v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 143
    invoke-virtual {v5, v4}, Lcom/google/android/material/navigation/f;->b(I)Landroid/view/MenuItem;

    .line 146
    move-result-object v5

    .line 147
    instance-of v5, v5, Landroidx/appcompat/view/menu/k;

    .line 149
    if-eqz v5, :cond_6

    .line 151
    iget-object v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 153
    aget-object v5, v5, v4

    .line 155
    iget-object v6, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 157
    invoke-virtual {v6, v4}, Lcom/google/android/material/navigation/f;->b(I)Landroid/view/MenuItem;

    .line 160
    move-result-object v6

    .line 161
    check-cast v6, Landroidx/appcompat/view/menu/k;

    .line 163
    invoke-interface {v5, v6, v2}, Landroidx/appcompat/view/menu/p$a;->n(Landroidx/appcompat/view/menu/k;I)V

    .line 166
    :cond_6
    iget-object v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 168
    invoke-virtual {v5, v2}, Lcom/google/android/material/navigation/NavigationBarPresenter;->k(Z)V

    .line 171
    add-int/lit8 v4, v4, 0x1

    .line 173
    goto :goto_1

    .line 174
    :cond_7
    :goto_2
    return-void
.end method

.method protected U()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->i:I

    .line 3
    return v0
.end method

.method public V()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->x2:Z

    .line 3
    return v0
.end method

.method protected W()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->L:Z

    .line 3
    return v0
.end method

.method protected Y(II)Z
    .locals 3

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    if-ne p1, v0, :cond_1

    .line 6
    const/4 p1, 0x3

    .line 7
    if-le p2, p1, :cond_0

    .line 9
    return v2

    .line 10
    :cond_0
    return v1

    .line 11
    :cond_1
    if-nez p1, :cond_2

    .line 13
    return v2

    .line 14
    :cond_2
    return v1
.end method

.method b0(I)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->U0(I)V

    .line 4
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->j(I)Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->F()V

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 19
    return-void
.end method

.method public c(Landroidx/appcompat/view/menu/h;)V
    .locals 1
    .param p1    # Landroidx/appcompat/view/menu/h;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/navigation/f;

    .line 3
    invoke-direct {v0, p1}, Lcom/google/android/material/navigation/f;-><init>(Landroidx/appcompat/view/menu/h;)V

    .line 6
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 8
    return-void
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method d0(Landroid/util/SparseArray;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/google/android/material/badge/a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 9
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 12
    move-result v2

    .line 13
    iget-object v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 15
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 18
    move-result v3

    .line 19
    if-gez v3, :cond_0

    .line 21
    iget-object v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 23
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Lcom/google/android/material/badge/a;

    .line 29
    invoke-virtual {v3, v2, v4}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 32
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 37
    if-eqz p1, :cond_3

    .line 39
    array-length v1, p1

    .line 40
    :goto_1
    if-ge v0, v1, :cond_3

    .line 42
    aget-object v2, p1, v0

    .line 44
    instance-of v3, v2, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 46
    if-eqz v3, :cond_2

    .line 48
    iget-object v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 50
    check-cast v2, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 52
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 55
    move-result v4

    .line 56
    invoke-virtual {v3, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Lcom/google/android/material/badge/a;

    .line 62
    if-eqz v3, :cond_2

    .line 64
    invoke-virtual {v2, v3}, Lcom/google/android/material/navigation/NavigationBarItemView;->S(Lcom/google/android/material/badge/a;)V

    .line 67
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    return-void
.end method

.method public e()V
    .locals 11
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->a0()V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1}, Lcom/google/android/material/navigation/NavigationBarPresenter;->k(Z)V

    .line 13
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 15
    invoke-virtual {v0}, Lcom/google/android/material/navigation/f;->f()V

    .line 18
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->Q:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {v0, v2}, Lcom/google/android/material/navigation/NavigationBarPresenter;->k(Z)V

    .line 24
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 26
    invoke-virtual {v0}, Lcom/google/android/material/navigation/f;->a()I

    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 32
    iput v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->h:I

    .line 34
    iput v2, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->i:I

    .line 36
    const/4 v0, 0x0

    .line 37
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 39
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->c:Landroidx/core/util/s$a;

    .line 41
    return-void

    .line 42
    :cond_0
    iget-object v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->c:Landroidx/core/util/s$a;

    .line 44
    if-eqz v3, :cond_1

    .line 46
    iget v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->w2:I

    .line 48
    if-eq v3, v0, :cond_2

    .line 50
    :cond_1
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->w2:I

    .line 52
    new-instance v3, Landroidx/core/util/s$c;

    .line 54
    invoke-direct {v3, v0}, Landroidx/core/util/s$c;-><init>(I)V

    .line 57
    iput-object v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->c:Landroidx/core/util/s$a;

    .line 59
    :cond_2
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->c0()V

    .line 62
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 64
    invoke-virtual {v0}, Lcom/google/android/material/navigation/f;->g()I

    .line 67
    move-result v0

    .line 68
    new-array v3, v0, [Lcom/google/android/material/navigation/g;

    .line 70
    iput-object v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 72
    iget v3, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->e:I

    .line 74
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->o()I

    .line 77
    move-result v4

    .line 78
    invoke-virtual {p0, v3, v4}, Lcom/google/android/material/navigation/NavigationBarMenuView;->Y(II)Z

    .line 81
    move-result v3

    .line 82
    move v4, v2

    .line 83
    move v5, v4

    .line 84
    move v6, v5

    .line 85
    :goto_0
    if-ge v4, v0, :cond_a

    .line 87
    iget-object v7, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 89
    invoke-virtual {v7, v4}, Lcom/google/android/material/navigation/f;->b(I)Landroid/view/MenuItem;

    .line 92
    move-result-object v7

    .line 93
    instance-of v8, v7, Lcom/google/android/material/navigation/a;

    .line 95
    if-eqz v8, :cond_3

    .line 97
    new-instance v9, Lcom/google/android/material/navigation/NavigationBarDividerView;

    .line 99
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 102
    move-result-object v10

    .line 103
    invoke-direct {v9, v10}, Lcom/google/android/material/navigation/NavigationBarDividerView;-><init>(Landroid/content/Context;)V

    .line 106
    invoke-virtual {v9, v1}, Lcom/google/android/material/navigation/NavigationBarDividerView;->h(Z)V

    .line 109
    iget-boolean v10, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->A2:Z

    .line 111
    invoke-virtual {v9, v10}, Lcom/google/android/material/navigation/NavigationBarDividerView;->c(Z)V

    .line 114
    goto :goto_3

    .line 115
    :cond_3
    invoke-interface {v7}, Landroid/view/MenuItem;->hasSubMenu()Z

    .line 118
    move-result v9

    .line 119
    if-eqz v9, :cond_6

    .line 121
    if-gtz v5, :cond_5

    .line 123
    new-instance v9, Lcom/google/android/material/navigation/NavigationBarSubheaderView;

    .line 125
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 128
    move-result-object v5

    .line 129
    invoke-direct {v9, v5}, Lcom/google/android/material/navigation/NavigationBarSubheaderView;-><init>(Landroid/content/Context;)V

    .line 132
    iget v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->q:I

    .line 134
    if-eqz v5, :cond_4

    .line 136
    goto :goto_1

    .line 137
    :cond_4
    iget v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->o:I

    .line 139
    :goto_1
    invoke-virtual {v9, v5}, Lcom/google/android/material/navigation/NavigationBarSubheaderView;->c(I)V

    .line 142
    iget-object v5, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->l:Landroid/content/res/ColorStateList;

    .line 144
    invoke-virtual {v9, v5}, Lcom/google/android/material/navigation/NavigationBarSubheaderView;->d(Landroid/content/res/ColorStateList;)V

    .line 147
    invoke-virtual {v9, v1}, Lcom/google/android/material/navigation/NavigationBarSubheaderView;->h(Z)V

    .line 150
    move-object v5, v7

    .line 151
    check-cast v5, Landroidx/appcompat/view/menu/k;

    .line 153
    invoke-virtual {v9, v5, v2}, Lcom/google/android/material/navigation/NavigationBarSubheaderView;->n(Landroidx/appcompat/view/menu/k;I)V

    .line 156
    invoke-interface {v7}, Landroid/view/MenuItem;->getSubMenu()Landroid/view/SubMenu;

    .line 159
    move-result-object v5

    .line 160
    invoke-interface {v5}, Landroid/view/Menu;->size()I

    .line 163
    move-result v5

    .line 164
    goto :goto_3

    .line 165
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 167
    const-string v1, "Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar."

    .line 169
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 172
    throw v0

    .line 173
    :cond_6
    if-lez v5, :cond_7

    .line 175
    move-object v9, v7

    .line 176
    check-cast v9, Landroidx/appcompat/view/menu/k;

    .line 178
    invoke-direct {p0, v4, v9, v3, v1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->h(ILandroidx/appcompat/view/menu/k;ZZ)Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 181
    move-result-object v9

    .line 182
    add-int/lit8 v5, v5, -0x1

    .line 184
    goto :goto_3

    .line 185
    :cond_7
    move-object v9, v7

    .line 186
    check-cast v9, Landroidx/appcompat/view/menu/k;

    .line 188
    iget v10, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->z2:I

    .line 190
    if-lt v6, v10, :cond_8

    .line 192
    move v10, v1

    .line 193
    goto :goto_2

    .line 194
    :cond_8
    move v10, v2

    .line 195
    :goto_2
    invoke-direct {p0, v4, v9, v3, v10}, Lcom/google/android/material/navigation/NavigationBarMenuView;->h(ILandroidx/appcompat/view/menu/k;ZZ)Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 198
    move-result-object v9

    .line 199
    add-int/lit8 v6, v6, 0x1

    .line 201
    :goto_3
    if-nez v8, :cond_9

    .line 203
    invoke-interface {v7}, Landroid/view/MenuItem;->isCheckable()Z

    .line 206
    move-result v7

    .line 207
    if-eqz v7, :cond_9

    .line 209
    iget v7, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->i:I

    .line 211
    const/4 v8, -0x1

    .line 212
    if-ne v7, v8, :cond_9

    .line 214
    iput v4, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->i:I

    .line 216
    :cond_9
    iget-object v7, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 218
    aput-object v9, v7, v4

    .line 220
    invoke-virtual {p0, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 223
    add-int/lit8 v4, v4, 0x1

    .line 225
    goto/16 :goto_0

    .line 227
    :cond_a
    sub-int/2addr v0, v1

    .line 228
    iget v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->i:I

    .line 230
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 233
    move-result v0

    .line 234
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->i:I

    .line 236
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 238
    aget-object v0, v1, v0

    .line 240
    invoke-interface {v0}, Landroidx/appcompat/view/menu/p$a;->r()Landroidx/appcompat/view/menu/k;

    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {p0, v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->g0(Landroid/view/MenuItem;)V

    .line 247
    return-void
.end method

.method public e0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->y:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->N(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public f(I)Landroid/content/res/ColorStateList;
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
    sget-object v3, Lcom/google/android/material/navigation/NavigationBarMenuView;->E2:[I

    .line 60
    sget-object v4, Lcom/google/android/material/navigation/NavigationBarMenuView;->D2:[I

    .line 62
    sget-object v5, Landroid/view/ViewGroup;->EMPTY_STATE_SET:[I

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

.method public g0(Landroid/view/MenuItem;)V
    .locals 2
    .param p1    # Landroid/view/MenuItem;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->y2:Landroid/view/MenuItem;

    .line 3
    if-eq v0, p1, :cond_2

    .line 5
    invoke-interface {p1}, Landroid/view/MenuItem;->isCheckable()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->y2:Landroid/view/MenuItem;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-interface {v0}, Landroid/view/MenuItem;->isChecked()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->y2:Landroid/view/MenuItem;

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 28
    :cond_1
    const/4 v0, 0x1

    .line 29
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 32
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->y2:Landroid/view/MenuItem;

    .line 34
    :cond_2
    :goto_0
    return-void
.end method

.method public h0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->z2:I

    .line 3
    return-void
.end method

.method protected abstract i(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarItemView;
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public i0(Z)V
    .locals 4

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->x2:Z

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    aget-object v3, v0, v2

    .line 13
    invoke-interface {v3, p1}, Lcom/google/android/material/navigation/g;->a(Z)V

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-void
.end method

.method public j(I)Lcom/google/android/material/navigation/NavigationBarItemView;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->U0(I)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 6
    if-eqz v0, :cond_1

    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_1

    .line 12
    aget-object v3, v0, v2

    .line 14
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 16
    if-eqz v4, :cond_0

    .line 18
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 20
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 23
    move-result v4

    .line 24
    if-ne v4, p1, :cond_0

    .line 26
    return-object v3

    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method public j0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->q:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->U(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public k()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->y:I

    .line 3
    return v0
.end method

.method public k0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->V(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public l(I)Lcom/google/android/material/badge/a;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/google/android/material/badge/a;

    .line 9
    return-object p1
.end method

.method public l0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->z:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->W(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method m()Landroid/util/SparseArray;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/SparseArray<",
            "Lcom/google/android/material/badge/a;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->v:Landroid/util/SparseArray;

    .line 3
    return-object v0
.end method

.method public m0(Landroid/content/res/ColorStateList;)V
    .locals 5
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->j:Landroid/content/res/ColorStateList;

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->Y(Landroid/content/res/ColorStateList;)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public n0(Landroid/content/res/ColorStateList;)V
    .locals 4
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->M:Landroid/content/res/ColorStateList;

    .line 3
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz p1, :cond_1

    .line 7
    array-length v0, p1

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_1

    .line 11
    aget-object v2, p1, v1

    .line 13
    instance-of v3, v2, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v3, :cond_0

    .line 17
    check-cast v2, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->g()Landroid/graphics/drawable/Drawable;

    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2, v3}, Lcom/google/android/material/navigation/NavigationBarItemView;->G(Landroid/graphics/drawable/Drawable;)V

    .line 26
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public o()I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->x2:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0:Lcom/google/android/material/navigation/f;

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/navigation/f;->c()I

    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->n()I

    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public o0(Z)V
    .locals 5

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->A:Z

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->H(Z)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 3
    .param p1    # Landroid/view/accessibility/AccessibilityNodeInfo;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 4
    invoke-static {p1}, Landroidx/core/view/accessibility/b0;->t2(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroidx/core/view/accessibility/b0;

    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->o()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-static {v2, v0, v1, v2}, Landroidx/core/view/accessibility/b0$f;->h(IIZI)Landroidx/core/view/accessibility/b0$f;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, Landroidx/core/view/accessibility/b0;->m1(Ljava/lang/Object;)V

    .line 21
    return-void
.end method

.method public p()I
    .locals 1
    .annotation build Landroidx/annotation/h1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->q:I

    .line 3
    return v0
.end method

.method public p0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->E:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->I(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public q()I
    .locals 1
    .annotation build Landroidx/annotation/h1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->p:I

    .line 3
    return v0
.end method

.method public q0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->G:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->J(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public r()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->z:I

    .line 3
    return v0
.end method

.method public r0(IIII)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->B2:Landroid/graphics/Rect;

    .line 3
    iput p1, v0, Landroid/graphics/Rect;->left:I

    .line 5
    iput p2, v0, Landroid/graphics/Rect;->top:I

    .line 7
    iput p3, v0, Landroid/graphics/Rect;->right:I

    .line 9
    iput p4, v0, Landroid/graphics/Rect;->bottom:I

    .line 11
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 13
    if-eqz p1, :cond_1

    .line 15
    array-length p2, p1

    .line 16
    const/4 p3, 0x0

    .line 17
    :goto_0
    if-ge p3, p2, :cond_1

    .line 19
    aget-object p4, p1, p3

    .line 21
    instance-of v0, p4, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 23
    if-eqz v0, :cond_0

    .line 25
    check-cast p4, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 27
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->B2:Landroid/graphics/Rect;

    .line 29
    invoke-virtual {p4, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->K(Landroid/graphics/Rect;)V

    .line 32
    :cond_0
    add-int/lit8 p3, p3, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
.end method

.method public s()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->j:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method public s0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->D:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->L(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public t()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->M:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method public t0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->C:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->M(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public u()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->A:Z

    .line 3
    return v0
.end method

.method public u0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->F:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->O(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public v()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->E:I

    .line 3
    return v0
.end method

.method protected v0(Z)V
    .locals 5

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->L:Z

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->Q(Z)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public w()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->G:I

    .line 3
    return v0
.end method

.method public w0(Lcom/google/android/material/shape/r;)V
    .locals 4
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->I:Lcom/google/android/material/shape/r;

    .line 3
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz p1, :cond_1

    .line 7
    array-length v0, p1

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_1

    .line 11
    aget-object v2, p1, v1

    .line 13
    instance-of v3, v2, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v3, :cond_0

    .line 17
    check-cast v2, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->g()Landroid/graphics/drawable/Drawable;

    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2, v3}, Lcom/google/android/material/navigation/NavigationBarItemView;->G(Landroid/graphics/drawable/Drawable;)V

    .line 26
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public x()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->D:I

    .line 3
    return v0
.end method

.method public x0(I)V
    .locals 5
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->B:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->R(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public y()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->C:I

    .line 3
    return v0
.end method

.method public y0(Landroid/graphics/drawable/Drawable;)V
    .locals 5
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->s:Landroid/graphics/drawable/Drawable;

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->a0(Landroid/graphics/drawable/Drawable;)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public z()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->F:I

    .line 3
    return v0
.end method

.method public z0(I)V
    .locals 5

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->u:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarMenuView;->g:[Lcom/google/android/material/navigation/g;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    aget-object v3, v0, v2

    .line 13
    instance-of v4, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 15
    if-eqz v4, :cond_0

    .line 17
    check-cast v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 19
    invoke-virtual {v3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->Z(I)V

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

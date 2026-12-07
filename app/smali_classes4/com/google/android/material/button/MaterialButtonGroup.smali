.class public Lcom/google/android/material/button/MaterialButtonGroup;
.super Landroid/widget/LinearLayout;
.source "MaterialButtonGroup.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/button/MaterialButtonGroup$d;,
        Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;,
        Lcom/google/android/material/button/MaterialButtonGroup$c;,
        Lcom/google/android/material/button/MaterialButtonGroup$b;
    }
.end annotation


# static fields
.field private static final t:Ljava/lang/String;

.field private static final u:I

.field public static final v:Ljava/lang/Object;

.field public static final w:I = 0x0

.field public static final x:I = 0x1

.field public static final y:I = 0x2


# instance fields
.field private a:I

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/material/shape/q;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Lcom/google/android/material/button/MaterialButtonGroup$d;

.field private final d:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Lcom/google/android/material/button/MaterialButton;",
            ">;"
        }
    .end annotation
.end field

.field private e:[Ljava/lang/Integer;

.field f:Lcom/google/android/material/shape/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Lcom/google/android/material/shape/b0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field private i:Lcom/google/android/material/shape/c0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Z

.field private final k:I

.field private l:Z

.field private m:Lcom/google/android/material/button/MaterialButton;

.field private n:Landroidx/appcompat/widget/i1;

.field private final o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroid/widget/Button;",
            ">;"
        }
    .end annotation
.end field

.field private final p:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/widget/Button;",
            "Landroid/view/MenuItem;",
            ">;"
        }
    .end annotation
.end field

.field private final q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/widget/Button;",
            ">;"
        }
    .end annotation
.end field

.field private final r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/widget/Button;",
            ">;"
        }
    .end annotation
.end field

.field private final s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "MButtonGroup"

    sput-object v0, Lcom/google/android/material/button/MaterialButtonGroup;->t:Ljava/lang/String;

    .line 1
    sget v0, Lk5/a$n;->Pg:I

    .line 3
    sput v0, Lcom/google/android/material/button/MaterialButtonGroup;->u:I

    .line 5
    new-instance v0, Ljava/lang/Object;

    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    sput-object v0, Lcom/google/android/material/button/MaterialButtonGroup;->v:Ljava/lang/Object;

    .line 12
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
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/button/MaterialButtonGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, Lk5/a$c;->s8:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/button/MaterialButtonGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7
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
    sget v4, Lcom/google/android/material/button/MaterialButtonGroup;->u:I

    invoke-static {p1, p2, p3, v4}, Lq5/a;->d(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->a:I

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->b:Ljava/util/List;

    .line 6
    new-instance v0, Lcom/google/android/material/button/MaterialButtonGroup$d;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/google/android/material/button/MaterialButtonGroup$d;-><init>(Lcom/google/android/material/button/MaterialButtonGroup;Lcom/google/android/material/button/MaterialButtonGroup$a;)V

    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->c:Lcom/google/android/material/button/MaterialButtonGroup$d;

    .line 7
    new-instance v0, Lcom/google/android/material/button/i;

    invoke-direct {v0, p0}, Lcom/google/android/material/button/i;-><init>(Lcom/google/android/material/button/MaterialButtonGroup;)V

    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->d:Ljava/util/Comparator;

    const/4 v6, 0x1

    .line 8
    iput-boolean v6, p0, Lcom/google/android/material/button/MaterialButtonGroup;->j:Z

    .line 9
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->o:Ljava/util/Map;

    .line 10
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->p:Ljava/util/Map;

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->q:Ljava/util/List;

    .line 12
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->r:Ljava/util/List;

    .line 13
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 15
    sget-object v2, Lk5/a$o;->j6:[I

    new-array v5, p1, [I

    move-object v1, p2

    move v3, p3

    .line 16
    invoke-static/range {v0 .. v5}, Lcom/google/android/material/internal/c0;->k(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p2

    .line 17
    sget p3, Lk5/a$o;->m6:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_0

    .line 18
    sget p3, Lk5/a$o;->m6:I

    .line 19
    invoke-static {v0, p2, p3}, Lcom/google/android/material/shape/c0;->b(Landroid/content/Context;Landroid/content/res/TypedArray;I)Lcom/google/android/material/shape/c0;

    move-result-object p3

    iput-object p3, p0, Lcom/google/android/material/button/MaterialButtonGroup;->i:Lcom/google/android/material/shape/c0;

    .line 20
    :cond_0
    sget p3, Lk5/a$o;->q6:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_1

    .line 21
    sget p3, Lk5/a$o;->q6:I

    .line 22
    invoke-static {v0, p2, p3}, Lcom/google/android/material/shape/b0;->h(Landroid/content/Context;Landroid/content/res/TypedArray;I)Lcom/google/android/material/shape/b0;

    move-result-object p3

    iput-object p3, p0, Lcom/google/android/material/button/MaterialButtonGroup;->g:Lcom/google/android/material/shape/b0;

    if-nez p3, :cond_1

    .line 23
    new-instance p3, Lcom/google/android/material/shape/b0$b;

    sget v1, Lk5/a$o;->q6:I

    .line 24
    invoke-virtual {p2, v1, p1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    sget v2, Lk5/a$o;->r6:I

    .line 25
    invoke-virtual {p2, v2, p1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    .line 26
    invoke-static {v0, v1, v2}, Lcom/google/android/material/shape/r;->h(Landroid/content/Context;II)Lcom/google/android/material/shape/r$b;

    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    move-result-object v1

    invoke-direct {p3, v1}, Lcom/google/android/material/shape/b0$b;-><init>(Lcom/google/android/material/shape/r;)V

    .line 28
    invoke-virtual {p3}, Lcom/google/android/material/shape/b0$b;->j()Lcom/google/android/material/shape/b0;

    move-result-object p3

    iput-object p3, p0, Lcom/google/android/material/button/MaterialButtonGroup;->g:Lcom/google/android/material/shape/b0;

    .line 29
    :cond_1
    sget p3, Lk5/a$o;->n6:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_2

    .line 30
    sget p3, Lk5/a$o;->n6:I

    new-instance v1, Lcom/google/android/material/shape/a;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lcom/google/android/material/shape/a;-><init>(F)V

    .line 31
    invoke-static {v0, p2, p3, v1}, Lcom/google/android/material/shape/a0;->b(Landroid/content/Context;Landroid/content/res/TypedArray;ILcom/google/android/material/shape/e;)Lcom/google/android/material/shape/a0;

    move-result-object p3

    iput-object p3, p0, Lcom/google/android/material/button/MaterialButtonGroup;->f:Lcom/google/android/material/shape/a0;

    .line 32
    :cond_2
    sget p3, Lk5/a$o;->l6:I

    invoke-virtual {p2, p3, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/button/MaterialButtonGroup;->h:I

    .line 33
    invoke-virtual {p0, v6}, Landroid/view/ViewGroup;->setChildrenDrawingOrderEnabled(Z)V

    .line 34
    sget p3, Lk5/a$o;->k6:I

    invoke-virtual {p2, p3, v6}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    invoke-virtual {p0, p3}, Lcom/google/android/material/button/MaterialButtonGroup;->setEnabled(Z)V

    .line 35
    sget p3, Lk5/a$o;->p6:I

    .line 36
    invoke-virtual {p2, p3, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    .line 37
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->T(I)V

    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget p3, Lk5/a$f;->d1:I

    .line 39
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p1

    iput p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->k:I

    .line 40
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->F()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 41
    invoke-virtual {p0, v0, p2}, Lcom/google/android/material/button/MaterialButtonGroup;->D(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 42
    :cond_3
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method private E(I)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 8
    move-result p1

    .line 9
    const/16 v0, 0x8

    .line 11
    if-eq p1, v0, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method private G(II)V
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->l:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->a:I

    .line 8
    const/16 v1, 0x8

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq v0, v2, :cond_1

    .line 13
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 15
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 22
    move-result v0

    .line 23
    const/4 v3, 0x0

    .line 24
    if-nez v0, :cond_2

    .line 26
    move v0, v2

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    move v0, v3

    .line 29
    :goto_0
    iget-object v4, p0, Lcom/google/android/material/button/MaterialButtonGroup;->q:Ljava/util/List;

    .line 31
    invoke-interface {v4}, Ljava/util/List;->clear()V

    .line 34
    if-eqz v0, :cond_3

    .line 36
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 39
    move-result v4

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 44
    move-result v4

    .line 45
    :goto_1
    iget-object v5, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 47
    invoke-direct {p0, v0, v5, p1, p2}, Lcom/google/android/material/button/MaterialButtonGroup;->J(ZLandroid/widget/Button;II)I

    .line 50
    move-result v5

    .line 51
    move v6, v3

    .line 52
    move v7, v6

    .line 53
    :goto_2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 56
    move-result v8

    .line 57
    sub-int/2addr v8, v2

    .line 58
    if-ge v6, v8, :cond_7

    .line 60
    invoke-virtual {p0, v6}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 63
    move-result-object v8

    .line 64
    invoke-direct {p0, v0, v8, p1, p2}, Lcom/google/android/material/button/MaterialButtonGroup;->J(ZLandroid/widget/Button;II)I

    .line 67
    move-result v9

    .line 68
    add-int/2addr v7, v9

    .line 69
    add-int v9, v7, v5

    .line 71
    if-le v9, v4, :cond_4

    .line 73
    iget-object v9, p0, Lcom/google/android/material/button/MaterialButtonGroup;->q:Ljava/util/List;

    .line 75
    invoke-interface {v9, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 78
    :cond_4
    if-le v7, v4, :cond_6

    .line 80
    add-int/2addr v6, v2

    .line 81
    :goto_3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 84
    move-result p1

    .line 85
    sub-int/2addr p1, v2

    .line 86
    if-ge v6, p1, :cond_5

    .line 88
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->q:Ljava/util/List;

    .line 90
    add-int/lit8 p2, v6, 0x1

    .line 92
    invoke-virtual {p0, v6}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 95
    move-result-object v0

    .line 96
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 99
    move v6, p2

    .line 100
    goto :goto_3

    .line 101
    :cond_5
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 103
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 106
    goto :goto_4

    .line 107
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 109
    goto :goto_2

    .line 110
    :cond_7
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 112
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 115
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->q:Ljava/util/List;

    .line 117
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 120
    :goto_4
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->H()V

    .line 123
    return-void
.end method

.method private H()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->q:Ljava/util/List;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->r:Ljava/util/List;

    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    move v1, v0

    .line 14
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 17
    move-result v2

    .line 18
    add-int/lit8 v2, v2, -0x1

    .line 20
    if-ge v1, v2, :cond_2

    .line 22
    invoke-virtual {p0, v1}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 25
    move-result-object v2

    .line 26
    iget-object v3, p0, Lcom/google/android/material/button/MaterialButtonGroup;->p:Ljava/util/Map;

    .line 28
    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 34
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 37
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->r:Ljava/util/List;

    .line 42
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 45
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->r:Ljava/util/List;

    .line 47
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->q:Ljava/util/List;

    .line 49
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 52
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->n:Landroidx/appcompat/widget/i1;

    .line 54
    invoke-virtual {v0}, Landroidx/appcompat/widget/i1;->d()Landroid/view/Menu;

    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->o:Ljava/util/Map;

    .line 60
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 63
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->p:Ljava/util/Map;

    .line 65
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 68
    invoke-interface {v0}, Landroid/view/Menu;->clear()V

    .line 71
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->r:Ljava/util/List;

    .line 73
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 76
    move-result-object v1

    .line 77
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_4

    .line 83
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Landroid/widget/Button;

    .line 89
    invoke-direct {p0, v0, v2}, Lcom/google/android/material/button/MaterialButtonGroup;->d(Landroid/view/Menu;Landroid/widget/Button;)Landroid/view/MenuItem;

    .line 92
    move-result-object v3

    .line 93
    if-nez v3, :cond_3

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    iget-object v4, p0, Lcom/google/android/material/button/MaterialButtonGroup;->o:Ljava/util/Map;

    .line 98
    invoke-interface {v3}, Landroid/view/MenuItem;->getItemId()I

    .line 101
    move-result v5

    .line 102
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    move-result-object v5

    .line 106
    invoke-interface {v4, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    iget-object v4, p0, Lcom/google/android/material/button/MaterialButtonGroup;->p:Ljava/util/Map;

    .line 111
    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    const/16 v3, 0x8

    .line 116
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 119
    goto :goto_1

    .line 120
    :cond_4
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->Z()V

    .line 123
    return-void
.end method

.method private I(II)I
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 5
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 8
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 11
    move-result v1

    .line 12
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 17
    new-instance v3, Ljava/util/ArrayList;

    .line 19
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v8, 0x0

    .line 26
    :goto_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 29
    move-result v9

    .line 30
    if-ge v5, v9, :cond_8

    .line 32
    invoke-direct {v0, v5}, Lcom/google/android/material/button/MaterialButtonGroup;->E(I)Z

    .line 35
    move-result v9

    .line 36
    if-nez v9, :cond_0

    .line 38
    move/from16 v10, p1

    .line 40
    move/from16 v11, p2

    .line 42
    goto/16 :goto_4

    .line 44
    :cond_0
    invoke-virtual {v0, v5}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 47
    move-result-object v9

    .line 48
    move/from16 v10, p1

    .line 50
    move/from16 v11, p2

    .line 52
    invoke-virtual {v0, v9, v10, v11}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 55
    invoke-virtual {v9}, Landroid/view/View;->getMeasuredWidth()I

    .line 58
    move-result v12

    .line 59
    invoke-virtual {v9}, Landroid/view/View;->getMeasuredHeight()I

    .line 62
    move-result v13

    .line 63
    if-gtz v12, :cond_1

    .line 65
    goto :goto_4

    .line 66
    :cond_1
    invoke-virtual {v0, v9}, Lcom/google/android/material/button/MaterialButtonGroup;->h(Landroid/view/View;)Landroid/widget/LinearLayout$LayoutParams;

    .line 69
    move-result-object v14

    .line 70
    add-int v15, v6, v12

    .line 72
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 75
    move-result v16

    .line 76
    if-eqz v16, :cond_2

    .line 78
    const/4 v4, 0x0

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    iget v4, v0, Lcom/google/android/material/button/MaterialButtonGroup;->h:I

    .line 82
    :goto_1
    add-int/2addr v15, v4

    .line 83
    if-gt v15, v1, :cond_3

    .line 85
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_6

    .line 91
    :cond_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 94
    move-result v4

    .line 95
    if-nez v4, :cond_4

    .line 97
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 104
    :cond_4
    iget-object v4, v0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 106
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 109
    move-result v4

    .line 110
    if-eqz v4, :cond_5

    .line 112
    const/4 v4, 0x0

    .line 113
    goto :goto_2

    .line 114
    :cond_5
    iget v4, v0, Lcom/google/android/material/button/MaterialButtonGroup;->h:I

    .line 116
    :goto_2
    add-int/2addr v7, v4

    .line 117
    add-int/2addr v8, v7

    .line 118
    iget-object v4, v0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 120
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    move-result-object v7

    .line 124
    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    neg-int v4, v6

    .line 128
    invoke-virtual {v14, v4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 131
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 134
    const/4 v6, 0x0

    .line 135
    const/4 v7, 0x0

    .line 136
    :cond_6
    if-nez v6, :cond_7

    .line 138
    const/4 v4, 0x0

    .line 139
    goto :goto_3

    .line 140
    :cond_7
    iget v4, v0, Lcom/google/android/material/button/MaterialButtonGroup;->h:I

    .line 142
    :goto_3
    add-int/2addr v12, v4

    .line 143
    add-int/2addr v6, v12

    .line 144
    invoke-static {v7, v13}, Ljava/lang/Math;->max(II)I

    .line 147
    move-result v7

    .line 148
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    move-result-object v4

    .line 152
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    iget v4, v14, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 157
    add-int/2addr v4, v8

    .line 158
    iput v4, v14, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 160
    invoke-virtual {v9, v14}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 163
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 165
    goto/16 :goto_0

    .line 167
    :cond_8
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 174
    invoke-static {v3}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    .line 177
    move-result-object v1

    .line 178
    check-cast v1, Ljava/lang/Integer;

    .line 180
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 183
    move-result v1

    .line 184
    const/4 v4, 0x0

    .line 185
    const/16 v16, 0x0

    .line 187
    :goto_5
    iget-object v2, v0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 189
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 192
    move-result v2

    .line 193
    if-ge v4, v2, :cond_b

    .line 195
    iget-object v2, v0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 197
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 200
    move-result-object v2

    .line 201
    check-cast v2, Ljava/lang/Integer;

    .line 203
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 206
    move-result v2

    .line 207
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 210
    move-result-object v5

    .line 211
    check-cast v5, Ljava/lang/Integer;

    .line 213
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 216
    move-result v5

    .line 217
    invoke-virtual {v0, v2}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v0, v2}, Lcom/google/android/material/button/MaterialButtonGroup;->h(Landroid/view/View;)Landroid/widget/LinearLayout$LayoutParams;

    .line 224
    move-result-object v6

    .line 225
    iget v9, v6, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 227
    const v10, 0x800007

    .line 230
    and-int/2addr v9, v10

    .line 231
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 234
    move-result v10

    .line 235
    invoke-static {v9, v10}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 238
    move-result v10

    .line 239
    sub-int v5, v1, v5

    .line 241
    const v11, 0x800003

    .line 244
    if-ne v9, v11, :cond_9

    .line 246
    goto :goto_6

    .line 247
    :cond_9
    const/4 v9, 0x1

    .line 248
    if-ne v10, v9, :cond_a

    .line 250
    div-int/lit8 v5, v5, 0x2

    .line 252
    :cond_a
    invoke-virtual {v6}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 255
    move-result v9

    .line 256
    add-int/2addr v9, v5

    .line 257
    sub-int v9, v9, v16

    .line 259
    invoke-virtual {v6, v9}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 262
    invoke-virtual {v2, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 265
    move/from16 v16, v5

    .line 267
    :goto_6
    add-int/lit8 v4, v4, 0x1

    .line 269
    goto :goto_5

    .line 270
    :cond_b
    add-int/2addr v8, v7

    .line 271
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 274
    move-result v1

    .line 275
    add-int/2addr v1, v8

    .line 276
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 279
    move-result v2

    .line 280
    add-int/2addr v2, v1

    .line 281
    return v2
.end method

.method private J(ZLandroid/widget/Button;II)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p2, p3, p4}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 4
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    move-result-object p3

    .line 8
    check-cast p3, Landroid/widget/LinearLayout$LayoutParams;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 15
    move-result p4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 20
    move-result p4

    .line 21
    :goto_0
    if-eqz p1, :cond_1

    .line 23
    iget v0, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 25
    iget p3, p3, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 27
    :goto_1
    add-int/2addr v0, p3

    .line 28
    goto :goto_2

    .line 29
    :cond_1
    iget v0, p3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 31
    iget p3, p3, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 33
    goto :goto_1

    .line 34
    :goto_2
    if-nez p4, :cond_3

    .line 36
    if-eqz p1, :cond_2

    .line 38
    invoke-virtual {p2}, Landroid/view/View;->getMinimumWidth()I

    .line 41
    move-result p1

    .line 42
    :goto_3
    move p4, p1

    .line 43
    goto :goto_4

    .line 44
    :cond_2
    invoke-virtual {p2}, Landroid/view/View;->getMinimumHeight()I

    .line 47
    move-result p1

    .line 48
    goto :goto_3

    .line 49
    :cond_3
    :goto_4
    add-int/2addr p4, v0

    .line 50
    return p4
.end method

.method private L()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    invoke-virtual {p0, v0}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/google/android/material/button/MaterialButton;->z0()V

    .line 15
    add-int/lit8 v0, v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void
.end method

.method private M(I)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    const/4 v0, -0x1

    .line 8
    if-ne p1, v0, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->h(Landroid/view/View;)Landroid/widget/LinearLayout$LayoutParams;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x1

    .line 24
    const/4 v2, 0x0

    .line 25
    if-ne v0, v1, :cond_1

    .line 27
    iput v2, p1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 29
    iput v2, p1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 31
    return-void

    .line 32
    :cond_1
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 35
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 38
    iput v2, p1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 40
    iput v2, p1, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 42
    :cond_2
    :goto_0
    return-void
.end method

.method private O(Lcom/google/android/material/button/MaterialButton;)V
    .locals 2
    .param p1    # Lcom/google/android/material/button/MaterialButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setId(I)V

    .line 15
    :cond_0
    return-void
.end method

.method private X()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Ljava/util/TreeMap;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->d:Ljava/util/Comparator;

    .line 5
    invoke-direct {v0, v1}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    .line 8
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    :goto_0
    if-ge v3, v1, :cond_0

    .line 16
    invoke-virtual {p0, v3}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 19
    move-result-object v4

    .line 20
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {v0, v4, v5}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {v0}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    .line 33
    move-result-object v0

    .line 34
    new-array v1, v2, [Ljava/lang/Integer;

    .line 36
    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    check-cast v0, [Ljava/lang/Integer;

    .line 42
    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->e:[Ljava/lang/Integer;

    .line 44
    return-void
.end method

.method private Z()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->p:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Landroid/widget/Button;

    .line 29
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Landroid/view/MenuItem;

    .line 35
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 38
    move-result-object v1

    .line 39
    instance-of v1, v1, Lcom/google/android/material/button/MaterialButton;

    .line 41
    if-eqz v1, :cond_0

    .line 43
    move-object v1, v2

    .line 44
    check-cast v1, Lcom/google/android/material/button/MaterialButton;

    .line 46
    invoke-virtual {v1}, Lcom/google/android/material/button/MaterialButton;->l0()Z

    .line 49
    move-result v4

    .line 50
    invoke-interface {v3, v4}, Landroid/view/MenuItem;->setCheckable(Z)Landroid/view/MenuItem;

    .line 53
    invoke-virtual {v1}, Lcom/google/android/material/button/MaterialButton;->isChecked()Z

    .line 56
    move-result v1

    .line 57
    invoke-interface {v3, v1}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 60
    :cond_0
    invoke-virtual {v2}, Landroid/view/View;->isEnabled()Z

    .line 63
    move-result v1

    .line 64
    invoke-interface {v3, v1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    return-void
.end method

.method public static synthetic a(Landroid/widget/Button;Landroid/view/MenuItem;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->performClick()Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/google/android/material/button/MaterialButtonGroup;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p1}, Lcom/google/android/material/button/MaterialButton;->isChecked()Z

    .line 7
    move-result v0

    .line 8
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p2}, Lcom/google/android/material/button/MaterialButton;->isChecked()Z

    .line 15
    move-result v1

    .line 16
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->compareTo(Ljava/lang/Boolean;)I

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    return v0

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->isPressed()Z

    .line 30
    move-result v0

    .line 31
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p2}, Landroid/view/View;->isPressed()Z

    .line 38
    move-result v1

    .line 39
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->compareTo(Ljava/lang/Boolean;)I

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    return v0

    .line 50
    :cond_1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 53
    move-result p1

    .line 54
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 57
    move-result p0

    .line 58
    invoke-static {p1, p0}, Ljava/lang/Integer;->compare(II)I

    .line 61
    move-result p0

    .line 62
    return p0
.end method

.method public static synthetic c(Lcom/google/android/material/button/MaterialButtonGroup;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->Z()V

    .line 4
    iget-object p0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->n:Landroidx/appcompat/widget/i1;

    .line 6
    invoke-virtual {p0}, Landroidx/appcompat/widget/i1;->l()V

    .line 9
    return-void
.end method

.method private d(Landroid/view/Menu;Landroid/widget/Button;)Landroid/view/MenuItem;
    .locals 8
    .param p1    # Landroid/view/Menu;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/widget/Button;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    .line 17
    iget-object v1, v0, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;->b:Ljava/lang/CharSequence;

    .line 19
    invoke-static {p2, v1}, Lcom/google/android/material/button/MaterialButtonGroup$c;->a(Landroid/view/View;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 22
    move-result-object v1

    .line 23
    iget-object v3, v0, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;->a:Landroid/graphics/drawable/Drawable;

    .line 25
    invoke-interface {p1, v1}, Landroid/view/Menu;->add(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 28
    move-result-object p1

    .line 29
    if-eqz v3, :cond_1

    .line 31
    new-instance v2, Landroid/graphics/drawable/InsetDrawable;

    .line 33
    iget v4, p0, Lcom/google/android/material/button/MaterialButtonGroup;->k:I

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v7, 0x0

    .line 37
    move v6, v4

    .line 38
    invoke-direct/range {v2 .. v7}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    .line 41
    invoke-interface {p1, v2}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    .line 44
    :cond_1
    new-instance v0, Lcom/google/android/material/button/j;

    .line 46
    invoke-direct {v0, p2}, Lcom/google/android/material/button/j;-><init>(Landroid/widget/Button;)V

    .line 49
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 52
    return-object p1
.end method

.method private e()V
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->p()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    add-int/lit8 v1, v0, 0x1

    .line 11
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_4

    .line 17
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 20
    move-result-object v2

    .line 21
    add-int/lit8 v3, v1, -0x1

    .line 23
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    move-result-object v3

    .line 27
    instance-of v4, v2, Lcom/google/android/material/button/MaterialButton;

    .line 29
    const/4 v5, 0x0

    .line 30
    if-eqz v4, :cond_2

    .line 32
    instance-of v4, v3, Lcom/google/android/material/button/MaterialButton;

    .line 34
    if-eqz v4, :cond_2

    .line 36
    move-object v4, v2

    .line 37
    check-cast v4, Lcom/google/android/material/button/MaterialButton;

    .line 39
    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    .line 41
    iget v6, p0, Lcom/google/android/material/button/MaterialButtonGroup;->h:I

    .line 43
    if-gtz v6, :cond_1

    .line 45
    invoke-virtual {v4}, Lcom/google/android/material/button/MaterialButton;->f0()I

    .line 48
    move-result v6

    .line 49
    invoke-virtual {v3}, Lcom/google/android/material/button/MaterialButton;->f0()I

    .line 52
    move-result v7

    .line 53
    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    .line 56
    move-result v6

    .line 57
    const/4 v7, 0x1

    .line 58
    invoke-virtual {v4, v7}, Lcom/google/android/material/button/MaterialButton;->h1(Z)V

    .line 61
    invoke-virtual {v3, v7}, Lcom/google/android/material/button/MaterialButton;->h1(Z)V

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    invoke-virtual {v4, v5}, Lcom/google/android/material/button/MaterialButton;->h1(Z)V

    .line 68
    invoke-virtual {v3, v5}, Lcom/google/android/material/button/MaterialButton;->h1(Z)V

    .line 71
    :cond_2
    move v6, v5

    .line 72
    :goto_1
    invoke-virtual {p0, v2}, Lcom/google/android/material/button/MaterialButtonGroup;->h(Landroid/view/View;)Landroid/widget/LinearLayout$LayoutParams;

    .line 75
    move-result-object v3

    .line 76
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 79
    move-result v4

    .line 80
    if-nez v4, :cond_3

    .line 82
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 85
    iget v4, p0, Lcom/google/android/material/button/MaterialButtonGroup;->h:I

    .line 87
    sub-int/2addr v4, v6

    .line 88
    invoke-virtual {v3, v4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 91
    iput v5, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    iput v5, v3, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 96
    iget v4, p0, Lcom/google/android/material/button/MaterialButtonGroup;->h:I

    .line 98
    sub-int/2addr v4, v6

    .line 99
    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 101
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 104
    :goto_2
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 107
    add-int/lit8 v1, v1, 0x1

    .line 109
    goto :goto_0

    .line 110
    :cond_4
    invoke-direct {p0, v0}, Lcom/google/android/material/button/MaterialButtonGroup;->M(I)V

    .line 113
    return-void
.end method

.method private f()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->p()I

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->s()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, -0x1

    .line 10
    if-eq v0, v2, :cond_3

    .line 12
    iget-object v2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->i:Lcom/google/android/material/shape/c0;

    .line 14
    if-nez v2, :cond_0

    .line 16
    goto :goto_3

    .line 17
    :cond_0
    iget v2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->a:I

    .line 19
    const/4 v3, 0x2

    .line 20
    if-ne v2, v3, :cond_2

    .line 22
    const/4 v0, 0x0

    .line 23
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 25
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 28
    move-result v1

    .line 29
    if-ge v0, v1, :cond_3

    .line 31
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 33
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Ljava/lang/Integer;

    .line 39
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 42
    move-result v1

    .line 43
    iget-object v2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 45
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 48
    move-result v2

    .line 49
    add-int/lit8 v2, v2, -0x1

    .line 51
    if-ne v0, v2, :cond_1

    .line 53
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 56
    move-result v2

    .line 57
    :goto_1
    add-int/lit8 v2, v2, -0x1

    .line 59
    goto :goto_2

    .line 60
    :cond_1
    iget-object v2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 62
    add-int/lit8 v3, v0, 0x1

    .line 64
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    move-result-object v2

    .line 68
    check-cast v2, Ljava/lang/Integer;

    .line 70
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 73
    move-result v2

    .line 74
    goto :goto_1

    .line 75
    :goto_2
    invoke-direct {p0, v1, v2}, Lcom/google/android/material/button/MaterialButtonGroup;->g(II)V

    .line 78
    add-int/lit8 v0, v0, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/button/MaterialButtonGroup;->g(II)V

    .line 84
    :cond_3
    :goto_3
    return-void
.end method

.method private g(II)V
    .locals 4

    .prologue
    .line 1
    if-ne p1, p2, :cond_0

    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lcom/google/android/material/button/MaterialButton$e;->NONE:Lcom/google/android/material/button/MaterialButton$e;

    .line 9
    invoke-virtual {p1, p2}, Lcom/google/android/material/button/MaterialButton;->o1(Lcom/google/android/material/button/MaterialButton$e;)V

    .line 12
    return-void

    .line 13
    :cond_0
    const v0, 0x7fffffff

    .line 16
    move v1, p1

    .line 17
    :goto_0
    if-gt v1, p2, :cond_5

    .line 19
    invoke-direct {p0, v1}, Lcom/google/android/material/button/MaterialButtonGroup;->E(I)Z

    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_1

    .line 25
    goto :goto_2

    .line 26
    :cond_1
    invoke-virtual {p0, v1}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 29
    move-result-object v2

    .line 30
    if-ne v1, p1, :cond_2

    .line 32
    sget-object v3, Lcom/google/android/material/button/MaterialButton$e;->END:Lcom/google/android/material/button/MaterialButton$e;

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    if-ne v1, p2, :cond_3

    .line 37
    sget-object v3, Lcom/google/android/material/button/MaterialButton$e;->START:Lcom/google/android/material/button/MaterialButton$e;

    .line 39
    goto :goto_1

    .line 40
    :cond_3
    sget-object v3, Lcom/google/android/material/button/MaterialButton$e;->BOTH:Lcom/google/android/material/button/MaterialButton$e;

    .line 42
    :goto_1
    invoke-virtual {v2, v3}, Lcom/google/android/material/button/MaterialButton;->o1(Lcom/google/android/material/button/MaterialButton$e;)V

    .line 45
    invoke-direct {p0, v1}, Lcom/google/android/material/button/MaterialButtonGroup;->l(I)I

    .line 48
    move-result v2

    .line 49
    if-eq v1, p1, :cond_4

    .line 51
    if-eq v1, p2, :cond_4

    .line 53
    div-int/lit8 v2, v2, 0x2

    .line 55
    :cond_4
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 58
    move-result v0

    .line 59
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_5
    :goto_3
    if-gt p1, p2, :cond_7

    .line 64
    invoke-direct {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->E(I)Z

    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_6

    .line 70
    goto :goto_4

    .line 71
    :cond_6
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 74
    move-result-object v1

    .line 75
    iget-object v2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->i:Lcom/google/android/material/shape/c0;

    .line 77
    invoke-virtual {v1, v2}, Lcom/google/android/material/button/MaterialButton;->i1(Lcom/google/android/material/shape/c0;)V

    .line 80
    mul-int/lit8 v2, v0, 0x2

    .line 82
    invoke-virtual {v1, v2}, Lcom/google/android/material/button/MaterialButton;->p1(I)V

    .line 85
    :goto_4
    add-int/lit8 p1, p1, 0x1

    .line 87
    goto :goto_3

    .line 88
    :cond_7
    return-void
.end method

.method private l(I)I
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->E(I)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_3

    .line 8
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->i:Lcom/google/android/material/shape/c0;

    .line 10
    if-nez v0, :cond_0

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->i:Lcom/google/android/material/shape/c0;

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 22
    move-result v0

    .line 23
    invoke-virtual {v2, v0}, Lcom/google/android/material/shape/c0;->d(I)I

    .line 26
    move-result v0

    .line 27
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 30
    move-result v0

    .line 31
    const/4 v2, 0x1

    .line 32
    invoke-direct {p0, p1, v2}, Lcom/google/android/material/button/MaterialButtonGroup;->z(IZ)Lcom/google/android/material/button/MaterialButton;

    .line 35
    move-result-object v3

    .line 36
    if-nez v3, :cond_1

    .line 38
    move v3, v1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v3}, Lcom/google/android/material/button/MaterialButton;->G()I

    .line 43
    move-result v3

    .line 44
    :goto_0
    invoke-direct {p0, p1, v2}, Lcom/google/android/material/button/MaterialButtonGroup;->u(IZ)Lcom/google/android/material/button/MaterialButton;

    .line 47
    move-result-object p1

    .line 48
    if-nez p1, :cond_2

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-virtual {p1}, Lcom/google/android/material/button/MaterialButton;->G()I

    .line 54
    move-result v1

    .line 55
    :goto_1
    add-int/2addr v3, v1

    .line 56
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 59
    move-result p1

    .line 60
    return p1

    .line 61
    :cond_3
    :goto_2
    return v1
.end method

.method private p()I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 8
    invoke-direct {p0, v1}, Lcom/google/android/material/button/MaterialButtonGroup;->E(I)Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v0, -0x1

    .line 19
    return v0
.end method

.method private s()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    :goto_0
    if-ltz v0, :cond_1

    .line 9
    invoke-direct {p0, v0}, Lcom/google/android/material/button/MaterialButtonGroup;->E(I)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    return v0

    .line 16
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, -0x1

    .line 20
    return v0
.end method

.method private t(I)Lcom/google/android/material/button/MaterialButton;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/button/MaterialButtonGroup;->u(IZ)Lcom/google/android/material/button/MaterialButton;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method private u(IZ)Lcom/google/android/material/button/MaterialButton;
    .locals 7
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v1, p1, 0x1

    .line 7
    :goto_0
    const/4 v2, -0x1

    .line 8
    if-ge v1, v0, :cond_1

    .line 10
    invoke-direct {p0, v1}, Lcom/google/android/material/button/MaterialButtonGroup;->E(I)Z

    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move v1, v2

    .line 21
    :goto_1
    const/4 v3, 0x0

    .line 22
    if-eqz p2, :cond_5

    .line 24
    iget-object p2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 26
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 29
    move-result p2

    .line 30
    if-nez p2, :cond_5

    .line 32
    const/4 p2, 0x0

    .line 33
    :goto_2
    iget-object v4, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 35
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 38
    move-result v4

    .line 39
    if-ge p2, v4, :cond_5

    .line 41
    iget-object v4, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 43
    invoke-interface {v4, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Ljava/lang/Integer;

    .line 49
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 52
    move-result v4

    .line 53
    iget-object v5, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 55
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 58
    move-result v5

    .line 59
    add-int/lit8 v5, v5, -0x1

    .line 61
    if-ne p2, v5, :cond_2

    .line 63
    add-int/lit8 v5, v0, -0x1

    .line 65
    goto :goto_3

    .line 66
    :cond_2
    iget-object v5, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 68
    add-int/lit8 v6, p2, 0x1

    .line 70
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    move-result-object v5

    .line 74
    check-cast v5, Ljava/lang/Integer;

    .line 76
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 79
    move-result v5

    .line 80
    add-int/lit8 v5, v5, -0x1

    .line 82
    :goto_3
    if-lt p1, v4, :cond_4

    .line 84
    if-gt p1, v5, :cond_4

    .line 86
    if-lt v1, v4, :cond_3

    .line 88
    if-le v1, v5, :cond_4

    .line 90
    :cond_3
    return-object v3

    .line 91
    :cond_4
    add-int/lit8 p2, p2, 0x1

    .line 93
    goto :goto_2

    .line 94
    :cond_5
    if-ne v1, v2, :cond_6

    .line 96
    return-object v3

    .line 97
    :cond_6
    invoke-virtual {p0, v1}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 100
    move-result-object p1

    .line 101
    return-object p1
.end method

.method private v(ZZI)Lcom/google/android/material/shape/b0$b;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->g:Lcom/google/android/material/shape/b0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    if-nez p1, :cond_1

    .line 7
    if-eqz p2, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->b:Ljava/util/List;

    .line 12
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    move-object v0, p1

    .line 17
    check-cast v0, Lcom/google/android/material/shape/q;

    .line 19
    :cond_1
    :goto_0
    instance-of p1, v0, Lcom/google/android/material/shape/b0;

    .line 21
    if-nez p1, :cond_2

    .line 23
    new-instance p1, Lcom/google/android/material/shape/b0$b;

    .line 25
    iget-object p2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->b:Ljava/util/List;

    .line 27
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Lcom/google/android/material/shape/r;

    .line 33
    invoke-direct {p1, p2}, Lcom/google/android/material/shape/b0$b;-><init>(Lcom/google/android/material/shape/r;)V

    .line 36
    return-object p1

    .line 37
    :cond_2
    check-cast v0, Lcom/google/android/material/shape/b0;

    .line 39
    invoke-virtual {v0}, Lcom/google/android/material/shape/b0;->n()Lcom/google/android/material/shape/b0$b;

    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method private y(I)Lcom/google/android/material/button/MaterialButton;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/button/MaterialButtonGroup;->z(IZ)Lcom/google/android/material/button/MaterialButton;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method private z(IZ)Lcom/google/android/material/button/MaterialButton;
    .locals 7
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v1, p1, -0x1

    .line 7
    :goto_0
    const/4 v2, -0x1

    .line 8
    if-ltz v1, :cond_1

    .line 10
    invoke-direct {p0, v1}, Lcom/google/android/material/button/MaterialButtonGroup;->E(I)Z

    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move v1, v2

    .line 21
    :goto_1
    const/4 v3, 0x0

    .line 22
    if-eqz p2, :cond_5

    .line 24
    iget-object p2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 26
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 29
    move-result p2

    .line 30
    if-nez p2, :cond_5

    .line 32
    const/4 p2, 0x0

    .line 33
    :goto_2
    iget-object v4, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 35
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 38
    move-result v4

    .line 39
    if-ge p2, v4, :cond_5

    .line 41
    iget-object v4, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 43
    invoke-interface {v4, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Ljava/lang/Integer;

    .line 49
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 52
    move-result v4

    .line 53
    iget-object v5, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 55
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 58
    move-result v5

    .line 59
    add-int/lit8 v5, v5, -0x1

    .line 61
    if-ne p2, v5, :cond_2

    .line 63
    move v5, v0

    .line 64
    goto :goto_3

    .line 65
    :cond_2
    iget-object v5, p0, Lcom/google/android/material/button/MaterialButtonGroup;->s:Ljava/util/List;

    .line 67
    add-int/lit8 v6, p2, 0x1

    .line 69
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    move-result-object v5

    .line 73
    check-cast v5, Ljava/lang/Integer;

    .line 75
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 78
    move-result v5

    .line 79
    :goto_3
    if-lt p1, v4, :cond_4

    .line 81
    if-ge p1, v5, :cond_4

    .line 83
    if-lt v1, v4, :cond_3

    .line 85
    if-lt v1, v5, :cond_4

    .line 87
    :cond_3
    return-object v3

    .line 88
    :cond_4
    add-int/lit8 p2, p2, 0x1

    .line 90
    goto :goto_2

    .line 91
    :cond_5
    if-ne v1, v2, :cond_6

    .line 93
    return-object v3

    .line 94
    :cond_6
    invoke-virtual {p0, v1}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 97
    move-result-object p1

    .line 98
    return-object p1
.end method


# virtual methods
.method public A()Lcom/google/android/material/shape/r;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->g:Lcom/google/android/material/shape/b0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/b0;->i(Z)Lcom/google/android/material/shape/r;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public B()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->h:I

    .line 3
    return v0
.end method

.method public C()Lcom/google/android/material/shape/b0;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->g:Lcom/google/android/material/shape/b0;

    .line 3
    return-object v0
.end method

.method D(Landroid/content/Context;Landroid/content/res/TypedArray;)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Lk5/a$o;->o6:I

    .line 3
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 6
    move-result-object p2

    .line 7
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    move-result-object p1

    .line 11
    sget v0, Lk5/a$k;->t:I

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    .line 20
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 22
    sget-object v0, Lcom/google/android/material/button/MaterialButtonGroup;->v:Ljava/lang/Object;

    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    invoke-virtual {p0, p2}, Lcom/google/android/material/button/MaterialButtonGroup;->R(Landroid/graphics/drawable/Drawable;)V

    .line 30
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 35
    move-result-object p1

    .line 36
    if-nez p1, :cond_0

    .line 38
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 43
    move-result-object p2

    .line 44
    sget v0, Lk5/a$m;->v0:I

    .line 46
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p1, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 53
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 55
    const/16 p2, 0x8

    .line 57
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 60
    sget p1, Lk5/a$c;->r8:I

    .line 62
    invoke-static {p0, p1}, Lcom/google/android/material/resources/b;->n(Landroid/view/View;I)Landroid/util/TypedValue;

    .line 65
    move-result-object p1

    .line 66
    iget v5, p1, Landroid/util/TypedValue;->data:I

    .line 68
    new-instance v0, Landroidx/appcompat/widget/i1;

    .line 70
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 73
    move-result-object v1

    .line 74
    iget-object v2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 76
    const/16 v3, 0x11

    .line 78
    const/4 v4, 0x0

    .line 79
    invoke-direct/range {v0 .. v5}, Landroidx/appcompat/widget/i1;-><init>(Landroid/content/Context;Landroid/view/View;III)V

    .line 82
    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->n:Landroidx/appcompat/widget/i1;

    .line 84
    const/4 p1, 0x1

    .line 85
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/i1;->h(Z)V

    .line 88
    iget-object p2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 90
    new-instance v0, Lcom/google/android/material/button/h;

    .line 92
    invoke-direct {v0, p0}, Lcom/google/android/material/button/h;-><init>(Lcom/google/android/material/button/MaterialButtonGroup;)V

    .line 95
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 98
    iget-object p2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 100
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 103
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->l:Z

    .line 105
    return-void
.end method

.method F()Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    return v0
.end method

.method K(Lcom/google/android/material/button/MaterialButton;I)V
    .locals 3
    .param p1    # Lcom/google/android/material/button/MaterialButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 4
    move-result p1

    .line 5
    if-gez p1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/button/MaterialButtonGroup;->z(IZ)Lcom/google/android/material/button/MaterialButton;

    .line 12
    move-result-object v1

    .line 13
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/button/MaterialButtonGroup;->u(IZ)Lcom/google/android/material/button/MaterialButton;

    .line 16
    move-result-object p1

    .line 17
    if-nez v1, :cond_1

    .line 19
    if-nez p1, :cond_1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    if-nez v1, :cond_2

    .line 24
    invoke-virtual {p1, p2}, Lcom/google/android/material/button/MaterialButton;->H0(I)V

    .line 27
    :cond_2
    if-nez p1, :cond_3

    .line 29
    invoke-virtual {v1, p2}, Lcom/google/android/material/button/MaterialButton;->H0(I)V

    .line 32
    :cond_3
    if-eqz v1, :cond_4

    .line 34
    if-eqz p1, :cond_4

    .line 36
    div-int/lit8 v2, p2, 0x2

    .line 38
    invoke-virtual {v1, v2}, Lcom/google/android/material/button/MaterialButton;->H0(I)V

    .line 41
    add-int/2addr p2, v0

    .line 42
    div-int/lit8 p2, p2, 0x2

    .line 44
    invoke-virtual {p1, p2}, Lcom/google/android/material/button/MaterialButton;->H0(I)V

    .line 47
    :cond_4
    :goto_0
    return-void
.end method

.method public N(Lcom/google/android/material/shape/c0;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/c0;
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
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->i:Lcom/google/android/material/shape/c0;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->i:Lcom/google/android/material/shape/c0;

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->f()V

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 16
    :cond_0
    return-void
.end method

.method public P(Lcom/google/android/material/shape/e;)V
    .locals 0
    .param p1    # Lcom/google/android/material/shape/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/material/shape/a0;->c(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/a0;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->f:Lcom/google/android/material/shape/a0;

    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->j:Z

    .line 10
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->Y()V

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 16
    return-void
.end method

.method public Q(Lcom/google/android/material/shape/a0;)V
    .locals 0
    .param p1    # Lcom/google/android/material/shape/a0;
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
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->f:Lcom/google/android/material/shape/a0;

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->j:Z

    .line 6
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->Y()V

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 12
    return-void
.end method

.method public R(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/button/MaterialButton;->J0(Landroid/graphics/drawable/Drawable;)V

    .line 6
    return-void
.end method

.method public S(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/button/MaterialButton;->M0(I)V

    .line 6
    return-void
.end method

.method public T(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->a:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->a:I

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 13
    :cond_0
    return-void
.end method

.method public U(Lcom/google/android/material/shape/r;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/b0$b;

    .line 3
    invoke-direct {v0, p1}, Lcom/google/android/material/shape/b0$b;-><init>(Lcom/google/android/material/shape/r;)V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/shape/b0$b;->j()Lcom/google/android/material/shape/b0;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->g:Lcom/google/android/material/shape/b0;

    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->j:Z

    .line 15
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->Y()V

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 21
    return-void
.end method

.method public V(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->h:I

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 9
    return-void
.end method

.method public W(Lcom/google/android/material/shape/b0;)V
    .locals 0
    .param p1    # Lcom/google/android/material/shape/b0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->g:Lcom/google/android/material/shape/b0;

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->j:Z

    .line 6
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->Y()V

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 12
    return-void
.end method

.method Y()V
    .locals 12
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->f:Lcom/google/android/material/shape/a0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->g:Lcom/google/android/material/shape/b0;

    .line 7
    if-eqz v0, :cond_d

    .line 9
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->j:Z

    .line 11
    if-nez v0, :cond_1

    .line 13
    goto/16 :goto_a

    .line 15
    :cond_1
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->j:Z

    .line 18
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 21
    move-result v1

    .line 22
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->p()I

    .line 25
    move-result v2

    .line 26
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->s()I

    .line 29
    move-result v3

    .line 30
    move v4, v0

    .line 31
    :goto_0
    if-ge v4, v1, :cond_d

    .line 33
    invoke-virtual {p0, v4}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 36
    move-result-object v5

    .line 37
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 40
    move-result v6

    .line 41
    const/16 v7, 0x8

    .line 43
    if-ne v6, v7, :cond_2

    .line 45
    goto/16 :goto_9

    .line 47
    :cond_2
    const/4 v6, 0x1

    .line 48
    if-ne v4, v2, :cond_3

    .line 50
    move v7, v6

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    move v7, v0

    .line 53
    :goto_1
    if-ne v4, v3, :cond_4

    .line 55
    move v8, v6

    .line 56
    goto :goto_2

    .line 57
    :cond_4
    move v8, v0

    .line 58
    :goto_2
    invoke-direct {p0, v7, v8, v4}, Lcom/google/android/material/button/MaterialButtonGroup;->v(ZZI)Lcom/google/android/material/shape/b0$b;

    .line 61
    move-result-object v9

    .line 62
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 65
    move-result v10

    .line 66
    if-nez v10, :cond_5

    .line 68
    move v10, v6

    .line 69
    goto :goto_3

    .line 70
    :cond_5
    move v10, v0

    .line 71
    :goto_3
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 74
    move-result v11

    .line 75
    if-ne v11, v6, :cond_6

    .line 77
    move v11, v6

    .line 78
    goto :goto_4

    .line 79
    :cond_6
    move v11, v0

    .line 80
    :goto_4
    if-eqz v10, :cond_9

    .line 82
    if-eqz v7, :cond_7

    .line 84
    const/4 v7, 0x5

    .line 85
    goto :goto_5

    .line 86
    :cond_7
    move v7, v0

    .line 87
    :goto_5
    if-eqz v8, :cond_8

    .line 89
    or-int/lit8 v7, v7, 0xa

    .line 91
    :cond_8
    if-eqz v11, :cond_b

    .line 93
    invoke-static {v7}, Lcom/google/android/material/shape/b0;->m(I)I

    .line 96
    move-result v7

    .line 97
    goto :goto_7

    .line 98
    :cond_9
    if-eqz v7, :cond_a

    .line 100
    const/4 v7, 0x3

    .line 101
    goto :goto_6

    .line 102
    :cond_a
    move v7, v0

    .line 103
    :goto_6
    if-eqz v8, :cond_b

    .line 105
    or-int/lit8 v7, v7, 0xc

    .line 107
    :cond_b
    :goto_7
    not-int v7, v7

    .line 108
    iget-object v8, p0, Lcom/google/android/material/button/MaterialButtonGroup;->f:Lcom/google/android/material/shape/a0;

    .line 110
    invoke-virtual {v9, v8, v7}, Lcom/google/android/material/shape/b0$b;->m(Lcom/google/android/material/shape/a0;I)Lcom/google/android/material/shape/b0$b;

    .line 113
    invoke-virtual {v9}, Lcom/google/android/material/shape/b0$b;->j()Lcom/google/android/material/shape/b0;

    .line 116
    move-result-object v7

    .line 117
    invoke-virtual {v7}, Lcom/google/android/material/shape/b0;->f()Z

    .line 120
    move-result v8

    .line 121
    if-eqz v8, :cond_c

    .line 123
    goto :goto_8

    .line 124
    :cond_c
    invoke-virtual {v7, v6}, Lcom/google/android/material/shape/b0;->i(Z)Lcom/google/android/material/shape/r;

    .line 127
    move-result-object v7

    .line 128
    :goto_8
    invoke-virtual {v5, v7}, Lcom/google/android/material/button/MaterialButton;->g1(Lcom/google/android/material/shape/q;)V

    .line 131
    :goto_9
    add-int/lit8 v4, v4, 0x1

    .line 133
    goto :goto_0

    .line 134
    :cond_d
    :goto_a
    return-void
.end method

.method public addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/android/material/button/MaterialButton;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->L()V

    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->j:Z

    .line 12
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 14
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 17
    move-result v0

    .line 18
    if-ltz v0, :cond_1

    .line 20
    const/4 v1, -0x1

    .line 21
    if-ne p2, v1, :cond_1

    .line 23
    invoke-super {p0, p1, v0, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 30
    :goto_0
    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    .line 32
    invoke-direct {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->O(Lcom/google/android/material/button/MaterialButton;)V

    .line 35
    iget-object p2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->c:Lcom/google/android/material/button/MaterialButtonGroup$d;

    .line 37
    invoke-virtual {p1, p2}, Lcom/google/android/material/button/MaterialButton;->W0(Lcom/google/android/material/button/MaterialButton$d;)V

    .line 40
    iget-object p2, p0, Lcom/google/android/material/button/MaterialButtonGroup;->b:Ljava/util/List;

    .line 42
    invoke-virtual {p1}, Lcom/google/android/material/button/MaterialButton;->d0()Lcom/google/android/material/shape/q;

    .line 45
    move-result-object p3

    .line 46
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 52
    move-result p2

    .line 53
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 56
    return-void
.end method

.method protected checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of p1, p1, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    .line 3
    return p1
.end method

.method protected dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 0
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->X()V

    .line 4
    invoke-super {p0, p1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 7
    return-void
.end method

.method protected bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->i()Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic generateDefaultLayoutParams()Landroid/widget/LinearLayout$LayoutParams;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->i()Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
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
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->j(Landroid/util/AttributeSet;)Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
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
    .line 2
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->k(Landroid/view/ViewGroup$LayoutParams;)Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/widget/LinearLayout$LayoutParams;
    .locals 0
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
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
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->j(Landroid/util/AttributeSet;)Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/widget/LinearLayout$LayoutParams;
    .locals 0
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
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
    .line 4
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->k(Landroid/view/ViewGroup$LayoutParams;)Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method protected getChildDrawingOrder(II)I
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->e:[Ljava/lang/Integer;

    .line 3
    if-eqz p1, :cond_1

    .line 5
    array-length v0, p1

    .line 6
    if-lt p2, v0, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    aget-object p1, p1, p2

    .line 11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    return p2
.end method

.method h(Landroid/view/View;)Landroid/widget/LinearLayout$LayoutParams;
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    .line 14
    iget v1, p1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 16
    iget p1, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 18
    invoke-direct {v0, v1, p1}, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;-><init>(II)V

    .line 21
    return-object v0
.end method

.method protected i()Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;-><init>(II)V

    .line 7
    return-object v0
.end method

.method public j(Landroid/util/AttributeSet;)Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;
    .locals 2
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 10
    return-object v0
.end method

.method protected k(Landroid/view/ViewGroup$LayoutParams;)Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;
    .locals 1
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    .line 7
    check-cast p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 9
    invoke-direct {v0, p1}, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;-><init>(Landroid/widget/LinearLayout$LayoutParams;)V

    .line 12
    return-object v0

    .line 13
    :cond_0
    instance-of v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    new-instance v0, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    .line 19
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 21
    invoke-direct {v0, p1}, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    .line 24
    return-object v0

    .line 25
    :cond_1
    new-instance v0, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;

    .line 27
    invoke-direct {v0, p1}, Lcom/google/android/material/button/MaterialButtonGroup$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 30
    return-object v0
.end method

.method public m()Lcom/google/android/material/shape/c0;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->i:Lcom/google/android/material/shape/c0;

    .line 3
    return-object v0
.end method

.method n(I)Lcom/google/android/material/button/MaterialButton;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    .line 7
    return-object p1
.end method

.method public o(I)Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/google/android/material/shape/q;

    .line 9
    invoke-interface {p1}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    .prologue
    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/LinearLayout;->onLayout(ZIIII)V

    .line 4
    if-eqz p1, :cond_0

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->L()V

    .line 9
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->f()V

    .line 12
    :cond_0
    return-void
.end method

.method protected onMeasure(II)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->e()V

    .line 4
    iget v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->a:I

    .line 6
    const/4 v1, 0x2

    .line 7
    if-ne v0, v1, :cond_2

    .line 9
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eq v0, v2, :cond_1

    .line 16
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 19
    move-result v0

    .line 20
    const/high16 v2, -0x80000000

    .line 22
    if-eq v0, v2, :cond_0

    .line 24
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/button/MaterialButtonGroup;->I(II)I

    .line 27
    move-result v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 31
    const-string p2, "The wrap overflow mode is not compatible with wrap_content layout width."

    .line 33
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    throw p1

    .line 37
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 39
    const-string p2, "The wrap overflow mode is not compatible to the vertical orientation."

    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    throw p1

    .line 45
    :cond_2
    const/4 v0, 0x0

    .line 46
    :goto_0
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/button/MaterialButtonGroup;->G(II)V

    .line 49
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->Y()V

    .line 52
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->onMeasure(II)V

    .line 55
    iget p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->a:I

    .line 57
    if-ne p1, v1, :cond_3

    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 62
    move-result p1

    .line 63
    if-eq v0, p1, :cond_3

    .line 65
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 68
    move-result p1

    .line 69
    invoke-virtual {p0, p1, v0}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 72
    :cond_3
    return-void
.end method

.method public onViewRemoved(Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewRemoved(Landroid/view/View;)V

    .line 4
    instance-of v0, p1, Lcom/google/android/material/button/MaterialButton;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButton;->W0(Lcom/google/android/material/button/MaterialButton$d;)V

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 18
    move-result p1

    .line 19
    if-ltz p1, :cond_1

    .line 21
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->b:Ljava/util/List;

    .line 23
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 26
    :cond_1
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButtonGroup;->j:Z

    .line 29
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->Y()V

    .line 32
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->L()V

    .line 35
    invoke-direct {p0}, Lcom/google/android/material/button/MaterialButtonGroup;->e()V

    .line 38
    return-void
.end method

.method public q()Lcom/google/android/material/shape/e;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->f:Lcom/google/android/material/shape/a0;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/shape/a0;->e()Lcom/google/android/material/shape/e;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public r()Lcom/google/android/material/shape/a0;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->f:Lcom/google/android/material/shape/a0;

    .line 3
    return-object v0
.end method

.method public setEnabled(Z)V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 11
    invoke-virtual {p0, v0}, Lcom/google/android/material/button/MaterialButtonGroup;->n(I)Lcom/google/android/material/button/MaterialButton;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void
.end method

.method public setOrientation(I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 4
    move-result v0

    .line 5
    if-eq v0, p1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->j:Z

    .line 10
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 13
    return-void
.end method

.method public w()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->m:Lcom/google/android/material/button/MaterialButton;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/button/MaterialButton;->L()Landroid/graphics/drawable/Drawable;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public x()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/MaterialButtonGroup;->a:I

    .line 3
    return v0
.end method

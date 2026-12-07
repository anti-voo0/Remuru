.class public Lcom/google/android/material/listitem/ListItemLayout;
.super Landroid/widget/FrameLayout;
.source "ListItemLayout.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/listitem/ListItemLayout$e;,
        Lcom/google/android/material/listitem/ListItemLayout$d;
    }
.end annotation


# static fields
.field private static final o:[I

.field private static final p:[I

.field private static final q:[I

.field private static final r:[I

.field private static final s:I = 0x15e

.field private static final t:I = 0x1f4

.field public static final u:I = 0x0

.field public static final v:I = 0x1

.field public static final w:I = 0x2

.field public static final x:I = 0x3

.field private static final y:Landroid/animation/TimeInterpolator;


# instance fields
.field private a:[I
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private b:Landroidx/customview/widget/d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:Landroid/view/GestureDetector;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:I

.field private e:I

.field private f:Landroid/view/View;

.field private g:Landroid/view/View;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:Landroid/view/View;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:Lcom/google/android/material/listitem/e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Z

.field private k:Landroid/view/View$AccessibilityDelegate;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:I

.field private m:I

.field private final n:Lcom/google/android/material/listitem/ListItemLayout$e;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    const v0, 0x10100a4

    .line 4
    filled-new-array {v0}, [I

    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/google/android/material/listitem/ListItemLayout;->o:[I

    .line 10
    const v0, 0x10100a5

    .line 13
    filled-new-array {v0}, [I

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/google/android/material/listitem/ListItemLayout;->p:[I

    .line 19
    const v0, 0x10100a6

    .line 22
    filled-new-array {v0}, [I

    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/google/android/material/listitem/ListItemLayout;->q:[I

    .line 28
    const v0, 0x10100a3

    .line 31
    filled-new-array {v0}, [I

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/google/android/material/listitem/ListItemLayout;->r:[I

    .line 37
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 39
    const v1, 0x3e570a3d    # 0.21f

    .line 42
    const v2, 0x3f666666    # 0.9f

    .line 45
    const v3, 0x3ed70a3d    # 0.42f

    .line 48
    const v4, 0x3fd5c28f    # 1.67f

    .line 51
    invoke-direct {v0, v3, v4, v1, v2}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 54
    sput-object v0, Lcom/google/android/material/listitem/ListItemLayout;->y:Landroid/animation/TimeInterpolator;

    .line 56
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
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/listitem/ListItemLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, Lk5/a$c;->R7:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/listitem/ListItemLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    sget v0, Lk5/a$n;->Lg:I

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/google/android/material/listitem/ListItemLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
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
    invoke-static {p1, p2, p3, p4}, Lq5/a;->d(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x3

    .line 5
    iput p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->l:I

    .line 6
    iput p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->m:I

    .line 7
    new-instance p1, Lcom/google/android/material/listitem/ListItemLayout$e;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lcom/google/android/material/listitem/ListItemLayout$e;-><init>(Lcom/google/android/material/listitem/ListItemLayout;Lcom/google/android/material/listitem/ListItemLayout$a;)V

    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->n:Lcom/google/android/material/listitem/ListItemLayout$e;

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    return-void
.end method

.method private A(I)I
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->E(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 12
    :goto_0
    if-nez v0, :cond_1

    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 22
    check-cast v0, Lcom/google/android/material/listitem/e;

    .line 24
    invoke-interface {v0}, Lcom/google/android/material/listitem/e;->b()I

    .line 27
    move-result v0

    .line 28
    iget v2, v1, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 30
    add-int/2addr v0, v2

    .line 31
    iget v1, v1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 33
    add-int/2addr v0, v1

    .line 34
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->E(I)Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_2

    .line 40
    const/4 p1, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const/4 p1, -0x1

    .line 43
    :goto_1
    iget v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 45
    mul-int/2addr p1, v0

    .line 46
    add-int/2addr p1, v1

    .line 47
    return p1
.end method

.method private C(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 13
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 18
    move-result v1

    .line 19
    iget v2, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 21
    add-int/2addr v1, v2

    .line 22
    iget v0, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 24
    add-int/2addr v1, v0

    .line 25
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->E(I)Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 31
    const/4 p1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, -0x1

    .line 34
    :goto_0
    iget v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 36
    mul-int/2addr p1, v1

    .line 37
    add-int/2addr p1, v0

    .line 38
    return p1
.end method

.method private D()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 3
    return v0
.end method

.method private E(I)Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->x(I)I

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x3

    .line 6
    if-ne p1, v0, :cond_0

    .line 8
    const/4 p1, 0x1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method private F(Landroid/view/View;II)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 7
    invoke-static {p1}, Lcom/google/android/material/listitem/c;->a(Landroid/view/View;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    iget p2, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 15
    sub-int/2addr p3, p2

    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 19
    move-result p2

    .line 20
    sub-int p2, p3, p2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget p3, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 25
    add-int/2addr p2, p3

    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 29
    move-result p3

    .line 30
    add-int/2addr p3, p2

    .line 31
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 34
    move-result v0

    .line 35
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 38
    move-result v1

    .line 39
    invoke-virtual {p1, p2, v0, p3, v1}, Landroid/view/View;->layout(IIII)V

    .line 42
    return-void
.end method

.method private G()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {v0}, Lcom/google/android/material/listitem/c;->a(Landroid/view/View;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    move v0, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    iget-object v3, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 18
    if-eqz v3, :cond_1

    .line 20
    invoke-static {v3}, Lcom/google/android/material/listitem/c;->a(Landroid/view/View;)Z

    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_1

    .line 26
    move v1, v2

    .line 27
    :cond_1
    if-eqz v0, :cond_2

    .line 29
    if-eqz v1, :cond_2

    .line 31
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 33
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 35
    iput-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 37
    iput-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 39
    iget v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->d:I

    .line 41
    mul-int/lit8 v0, v0, -0x1

    .line 43
    iput v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->d:I

    .line 45
    return-void

    .line 46
    :cond_2
    const/4 v2, 0x0

    .line 47
    const-string v3, "Cannot have more than one RevealableListItem with the same absolute gravity."

    .line 49
    if-eqz v0, :cond_4

    .line 51
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 53
    if-nez v0, :cond_3

    .line 55
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 57
    iput-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 59
    iput-object v2, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 61
    iget v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->d:I

    .line 63
    mul-int/lit8 v0, v0, -0x1

    .line 65
    iput v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->d:I

    .line 67
    return-void

    .line 68
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 70
    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    throw v0

    .line 74
    :cond_4
    if-eqz v1, :cond_6

    .line 76
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 78
    if-nez v0, :cond_5

    .line 80
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 82
    iput-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 84
    iput-object v2, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 86
    iget v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->d:I

    .line 88
    mul-int/lit8 v0, v0, -0x1

    .line 90
    iput v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->d:I

    .line 92
    return-void

    .line 93
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 95
    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 98
    throw v0

    .line 99
    :cond_6
    return-void
.end method

.method private L(II)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/google/android/material/listitem/ListItemLayout;->x(I)I

    .line 4
    move-result p2

    .line 5
    iget v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->l:I

    .line 7
    const/4 v1, 0x3

    .line 8
    const/4 v2, 0x5

    .line 9
    if-ne p1, v0, :cond_1

    .line 11
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->i:Lcom/google/android/material/listitem/e;

    .line 13
    if-eqz v0, :cond_3

    .line 15
    check-cast v0, Landroid/view/View;

    .line 17
    invoke-static {v0}, Lcom/google/android/material/listitem/c;->a(Landroid/view/View;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    move v0, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v0, v1

    .line 26
    :goto_0
    if-ne v0, p2, :cond_1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    if-eq p1, v1, :cond_2

    .line 31
    invoke-direct {p0, p2}, Lcom/google/android/material/listitem/ListItemLayout;->O(I)Z

    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    if-ne p1, v2, :cond_4

    .line 40
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->i:Lcom/google/android/material/listitem/e;

    .line 42
    if-eqz v0, :cond_3

    .line 44
    invoke-interface {v0}, Lcom/google/android/material/listitem/e;->c()I

    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_4

    .line 50
    :cond_3
    :goto_1
    return-void

    .line 51
    :cond_4
    invoke-direct {p0, p2}, Lcom/google/android/material/listitem/ListItemLayout;->E(I)Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_5

    .line 57
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 59
    check-cast v0, Lcom/google/android/material/listitem/e;

    .line 61
    goto :goto_2

    .line 62
    :cond_5
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 64
    check-cast v0, Lcom/google/android/material/listitem/e;

    .line 66
    :goto_2
    iput-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->i:Lcom/google/android/material/listitem/e;

    .line 68
    iput p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->l:I

    .line 70
    const/4 v1, 0x1

    .line 71
    if-eq p1, v1, :cond_6

    .line 73
    const/4 v1, 0x2

    .line 74
    if-eq p1, v1, :cond_6

    .line 76
    iput p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->m:I

    .line 78
    :cond_6
    if-eqz v0, :cond_7

    .line 80
    check-cast v0, Landroid/view/View;

    .line 82
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Landroid/widget/FrameLayout$LayoutParams;

    .line 88
    iget p2, p2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 90
    :cond_7
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 92
    check-cast v0, Lcom/google/android/material/listitem/f;

    .line 94
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->i:Lcom/google/android/material/listitem/e;

    .line 96
    check-cast v1, Landroid/view/View;

    .line 98
    const/4 v2, -0x1

    .line 99
    if-ne p2, v2, :cond_8

    .line 101
    const p2, 0x800005

    .line 104
    :cond_8
    invoke-interface {v0, p1, v1, p2}, Lcom/google/android/material/listitem/f;->o(ILandroid/view/View;I)V

    .line 107
    return-void
.end method

.method private M(Landroid/view/View;II)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0, p2, p3}, Lcom/google/android/material/listitem/ListItemLayout;->z(II)I

    .line 9
    move-result v3

    .line 10
    const/4 v0, 0x4

    .line 11
    if-ne p2, v0, :cond_1

    .line 13
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 18
    move-result v4

    .line 19
    sget-object v0, Lcom/google/android/material/listitem/ListItemLayout;->y:Landroid/animation/TimeInterpolator;

    .line 21
    move-object v6, v0

    .line 22
    check-cast v6, Landroid/view/animation/Interpolator;

    .line 24
    const/16 v5, 0x15e

    .line 26
    move-object v2, p1

    .line 27
    invoke-virtual/range {v1 .. v6}, Landroidx/customview/widget/d;->b0(Landroid/view/View;IIILandroid/view/animation/Interpolator;)Z

    .line 30
    move-result p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move-object v2, p1

    .line 33
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 35
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 38
    move-result v0

    .line 39
    invoke-virtual {p1, v2, v3, v0}, Landroidx/customview/widget/d;->a0(Landroid/view/View;II)Z

    .line 42
    move-result p1

    .line 43
    :goto_0
    if-eqz p1, :cond_2

    .line 45
    const/4 p1, 0x2

    .line 46
    invoke-direct {p0, p1, p3}, Lcom/google/android/material/listitem/ListItemLayout;->L(II)V

    .line 49
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->n:Lcom/google/android/material/listitem/ListItemLayout$e;

    .line 51
    invoke-static {p1, p2, p3}, Lcom/google/android/material/listitem/ListItemLayout$e;->b(Lcom/google/android/material/listitem/ListItemLayout$e;II)V

    .line 54
    return-void

    .line 55
    :cond_2
    invoke-direct {p0, p2, p3}, Lcom/google/android/material/listitem/ListItemLayout;->L(II)V

    .line 58
    return-void
.end method

.method private N()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 3
    instance-of v0, v0, Lcom/google/android/material/listitem/e;

    .line 5
    if-nez v0, :cond_1

    .line 7
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 9
    instance-of v0, v0, Lcom/google/android/material/listitem/e;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method private O(I)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->G()V

    .line 4
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->E(I)Z

    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 10
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 12
    instance-of p1, p1, Lcom/google/android/material/listitem/e;

    .line 14
    return p1

    .line 15
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 17
    instance-of p1, p1, Lcom/google/android/material/listitem/e;

    .line 19
    return p1
.end method

.method private P(II)V
    .locals 1

    .prologue
    .line 1
    if-ne p2, p1, :cond_0

    .line 3
    iget p2, p0, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 5
    add-int/2addr p2, p1

    .line 6
    div-int/lit8 p2, p2, 0x2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    add-int/2addr p2, p1

    .line 10
    div-int/lit8 p2, p2, 0x2

    .line 12
    :goto_0
    iget v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->d:I

    .line 14
    sub-int/2addr v0, p2

    .line 15
    int-to-float v0, v0

    .line 16
    sub-int/2addr p1, p2

    .line 17
    int-to-float p1, p1

    .line 18
    div-float/2addr v0, p1

    .line 19
    const/high16 p1, 0x3f800000    # 1.0f

    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-static {p1, p2, v0}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 25
    move-result p1

    .line 26
    iget-object p2, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 28
    invoke-virtual {p2, p1}, Landroid/view/View;->setAlpha(F)V

    .line 31
    return-void
.end method

.method private S(I)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 3
    instance-of v0, v0, Lcom/google/android/material/listitem/f;

    .line 5
    if-eqz v0, :cond_b

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->N()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto/16 :goto_4

    .line 15
    :cond_0
    iget v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 17
    sub-int/2addr p1, v0

    .line 18
    iput p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->d:I

    .line 20
    const/4 v0, 0x1

    .line 21
    const/4 v1, 0x0

    .line 22
    if-lez p1, :cond_1

    .line 24
    move v2, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move v2, v1

    .line 27
    :goto_0
    if-gez p1, :cond_2

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v0, v1

    .line 31
    :goto_1
    if-eqz v2, :cond_3

    .line 33
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 35
    instance-of v3, p1, Lcom/google/android/material/listitem/e;

    .line 37
    if-eqz v3, :cond_3

    .line 39
    check-cast p1, Lcom/google/android/material/listitem/e;

    .line 41
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->i:Lcom/google/android/material/listitem/e;

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    if-eqz v0, :cond_4

    .line 46
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 48
    instance-of v3, p1, Lcom/google/android/material/listitem/e;

    .line 50
    if-eqz v3, :cond_4

    .line 52
    check-cast p1, Lcom/google/android/material/listitem/e;

    .line 54
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->i:Lcom/google/android/material/listitem/e;

    .line 56
    :cond_4
    :goto_2
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 58
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 64
    iget-object v3, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 66
    instance-of v4, v3, Lcom/google/android/material/listitem/e;

    .line 68
    if-eqz v4, :cond_6

    .line 70
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 76
    iget v4, p0, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 78
    iget-object v5, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 80
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 83
    move-result v5

    .line 84
    sub-int/2addr v4, v5

    .line 85
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 88
    move-result v4

    .line 89
    iget v5, p1, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 91
    sub-int/2addr v4, v5

    .line 92
    invoke-virtual {v3}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 95
    move-result v5

    .line 96
    sub-int/2addr v4, v5

    .line 97
    invoke-virtual {v3}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 100
    move-result v3

    .line 101
    sub-int/2addr v4, v3

    .line 102
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 105
    move-result v3

    .line 106
    if-eqz v2, :cond_5

    .line 108
    goto :goto_3

    .line 109
    :cond_5
    move v3, v1

    .line 110
    :goto_3
    iget-object v4, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 112
    check-cast v4, Lcom/google/android/material/listitem/e;

    .line 114
    invoke-interface {v4, v3}, Lcom/google/android/material/listitem/e;->d(I)V

    .line 117
    :cond_6
    iget-object v3, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 119
    instance-of v4, v3, Lcom/google/android/material/listitem/e;

    .line 121
    if-eqz v4, :cond_8

    .line 123
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 126
    move-result-object v3

    .line 127
    check-cast v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 129
    iget v4, p0, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 131
    iget-object v5, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 133
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 136
    move-result v5

    .line 137
    sub-int/2addr v4, v5

    .line 138
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 141
    move-result v4

    .line 142
    iget p1, p1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 144
    sub-int/2addr v4, p1

    .line 145
    invoke-virtual {v3}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 148
    move-result p1

    .line 149
    sub-int/2addr v4, p1

    .line 150
    invoke-virtual {v3}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 153
    move-result p1

    .line 154
    sub-int/2addr v4, p1

    .line 155
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 158
    move-result p1

    .line 159
    if-eqz v0, :cond_7

    .line 161
    move v1, p1

    .line 162
    :cond_7
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 164
    check-cast p1, Lcom/google/android/material/listitem/e;

    .line 166
    invoke-interface {p1, v1}, Lcom/google/android/material/listitem/e;->d(I)V

    .line 169
    :cond_8
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 171
    check-cast p1, Lcom/google/android/material/listitem/f;

    .line 173
    iget v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->d:I

    .line 175
    invoke-interface {p1, v1}, Lcom/google/android/material/listitem/f;->a(I)V

    .line 178
    if-eqz v0, :cond_9

    .line 180
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 182
    instance-of p1, p1, Lcom/google/android/material/listitem/e;

    .line 184
    if-eqz p1, :cond_9

    .line 186
    const/4 p1, 0x5

    .line 187
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->C(I)I

    .line 190
    move-result v0

    .line 191
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->A(I)I

    .line 194
    move-result p1

    .line 195
    invoke-direct {p0, v0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->P(II)V

    .line 198
    return-void

    .line 199
    :cond_9
    if-eqz v2, :cond_a

    .line 201
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 203
    instance-of p1, p1, Lcom/google/android/material/listitem/e;

    .line 205
    if-eqz p1, :cond_a

    .line 207
    const/4 p1, 0x3

    .line 208
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->C(I)I

    .line 211
    move-result v0

    .line 212
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->A(I)I

    .line 215
    move-result p1

    .line 216
    invoke-direct {p0, v0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->P(II)V

    .line 219
    return-void

    .line 220
    :cond_a
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 222
    const/high16 v0, 0x3f800000    # 1.0f

    .line 224
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 227
    :cond_b
    :goto_4
    return-void
.end method

.method public static synthetic a(Lcom/google/android/material/listitem/ListItemLayout;ZII)V
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_1

    .line 3
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/customview/widget/d;->a()V

    .line 10
    :cond_0
    invoke-direct {p0, p2, p3}, Lcom/google/android/material/listitem/ListItemLayout;->z(II)I

    .line 13
    move-result p1

    .line 14
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 19
    move-result v1

    .line 20
    sub-int v1, p1, v1

    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 25
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->S(I)V

    .line 28
    invoke-direct {p0, p2, p3}, Lcom/google/android/material/listitem/ListItemLayout;->L(II)V

    .line 31
    return-void

    .line 32
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 34
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/listitem/ListItemLayout;->M(Landroid/view/View;II)V

    .line 37
    return-void
.end method

.method static synthetic b(Lcom/google/android/material/listitem/ListItemLayout;)Landroidx/customview/widget/d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 3
    return-object p0
.end method

.method static synthetic c(Lcom/google/android/material/listitem/ListItemLayout;)Lcom/google/android/material/listitem/e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/listitem/ListItemLayout;->i:Lcom/google/android/material/listitem/e;

    .line 3
    return-object p0
.end method

.method static synthetic d(Lcom/google/android/material/listitem/ListItemLayout;Landroid/view/View;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->y(Landroid/view/View;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic e(Lcom/google/android/material/listitem/ListItemLayout;Landroid/view/View;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/listitem/ListItemLayout;->M(Landroid/view/View;II)V

    .line 4
    return-void
.end method

.method static synthetic f(Lcom/google/android/material/listitem/ListItemLayout;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->O(I)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic g(Lcom/google/android/material/listitem/ListItemLayout;I)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->A(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic h(Lcom/google/android/material/listitem/ListItemLayout;I)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->C(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic i(Lcom/google/android/material/listitem/ListItemLayout;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/listitem/ListItemLayout;->m:I

    .line 3
    return p0
.end method

.method static j(Lcom/google/android/material/listitem/ListItemLayout;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 3
    return p0
.end method

.method static synthetic k(Lcom/google/android/material/listitem/ListItemLayout;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/listitem/ListItemLayout;->l:I

    .line 3
    return p0
.end method

.method static synthetic l(Lcom/google/android/material/listitem/ListItemLayout;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/listitem/ListItemLayout;->L(II)V

    .line 4
    return-void
.end method

.method static synthetic m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 3
    return-object p0
.end method

.method static synthetic n(Lcom/google/android/material/listitem/ListItemLayout;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->N()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic o(Lcom/google/android/material/listitem/ListItemLayout;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 3
    return p0
.end method

.method static synthetic p(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 3
    return-object p0
.end method

.method static synthetic q(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 3
    return-object p0
.end method

.method static synthetic r(Lcom/google/android/material/listitem/ListItemLayout;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->S(I)V

    .line 4
    return-void
.end method

.method private s(Lcom/google/android/material/listitem/e;)Landroid/view/View;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ":",
            "Lcom/google/android/material/listitem/e;",
            ">(",
            "Lcom/google/android/material/listitem/e;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroid/view/View;

    .line 3
    return-object p1
.end method

.method private t()Landroid/view/GestureDetector;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/view/GestureDetector;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Lcom/google/android/material/listitem/ListItemLayout$b;

    .line 9
    invoke-direct {v2, p0}, Lcom/google/android/material/listitem/ListItemLayout$b;-><init>(Lcom/google/android/material/listitem/ListItemLayout;)V

    .line 12
    invoke-direct {v0, v1, v2}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 15
    return-object v0
.end method

.method private u()Landroid/view/View$AccessibilityDelegate;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/listitem/ListItemLayout$c;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/android/material/listitem/ListItemLayout$c;-><init>(Lcom/google/android/material/listitem/ListItemLayout;)V

    .line 6
    return-object v0
.end method

.method private v()Landroidx/customview/widget/d;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/listitem/ListItemLayout$a;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/android/material/listitem/ListItemLayout$a;-><init>(Lcom/google/android/material/listitem/ListItemLayout;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/customview/widget/d;->r(Landroid/view/ViewGroup;Landroidx/customview/widget/d$d;)Landroidx/customview/widget/d;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method private w()Z
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->N()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_5

    .line 8
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 10
    if-nez v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 15
    if-nez v0, :cond_1

    .line 17
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->v()Landroidx/customview/widget/d;

    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 23
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->c:Landroid/view/GestureDetector;

    .line 25
    if-nez v0, :cond_2

    .line 27
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->t()Landroid/view/GestureDetector;

    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->c:Landroid/view/GestureDetector;

    .line 33
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->k:Landroid/view/View$AccessibilityDelegate;

    .line 35
    if-nez v0, :cond_3

    .line 37
    new-instance v0, Lcom/google/android/material/listitem/ListItemLayout$c;

    .line 39
    invoke-direct {v0, p0}, Lcom/google/android/material/listitem/ListItemLayout$c;-><init>(Lcom/google/android/material/listitem/ListItemLayout;)V

    .line 42
    iput-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->k:Landroid/view/View$AccessibilityDelegate;

    .line 44
    iget-object v2, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 46
    invoke-virtual {v2, v0}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 49
    :cond_3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getClipToPadding()Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_4

    .line 55
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getClipToPadding()Z

    .line 58
    move-result v0

    .line 59
    iput-boolean v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->j:Z

    .line 61
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 64
    :cond_4
    const/4 v0, 0x1

    .line 65
    return v0

    .line 66
    :cond_5
    :goto_0
    return v1
.end method

.method private x(I)I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p1, v0}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 8
    move-result p1

    .line 9
    and-int/lit8 p1, p1, 0x7

    .line 11
    const/4 v0, 0x3

    .line 12
    if-ne p1, v0, :cond_0

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v1, 0x5

    .line 16
    if-ne p1, v1, :cond_1

    .line 18
    return v1

    .line 19
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 22
    move-result p1

    .line 23
    const/4 v2, 0x1

    .line 24
    if-ne p1, v2, :cond_2

    .line 26
    return v0

    .line 27
    :cond_2
    return v1
.end method

.method private y(Landroid/view/View;)I
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/material/listitem/c;->a(Landroid/view/View;)Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p1, 0x5

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x3

    .line 10
    return p1
.end method

.method private z(II)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/google/android/material/listitem/ListItemLayout;->O(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_2

    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p1, v0, :cond_1

    .line 13
    const/4 v0, 0x5

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    invoke-direct {p0, p2}, Lcom/google/android/material/listitem/ListItemLayout;->C(I)I

    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 23
    const-string v0, "Invalid state to get swipe offset: "

    .line 25
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p2

    .line 33
    :cond_1
    invoke-direct {p0, p2}, Lcom/google/android/material/listitem/ListItemLayout;->A(I)I

    .line 36
    move-result p1

    .line 37
    return p1

    .line 38
    :cond_2
    iget p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 40
    return p1

    .line 41
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 43
    const-string v0, "No RevealableListItem with gravity "

    .line 45
    invoke-static {v0, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 48
    move-result-object p2

    .line 49
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    throw p1
.end method


# virtual methods
.method public B()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->l:I

    .line 3
    return v0
.end method

.method public H(II)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/material/listitem/ListItemLayout;->I(IIZ)V

    .line 5
    return-void
.end method

.method public I(IIZ)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p1, v0, :cond_1

    .line 4
    const/4 v1, 0x4

    .line 5
    if-eq p1, v1, :cond_1

    .line 7
    const/4 v1, 0x5

    .line 8
    if-ne p1, v1, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 13
    const-string p3, "Invalid swipe state: "

    .line 15
    invoke-static {p3, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p2

    .line 23
    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 25
    instance-of v1, v1, Lcom/google/android/material/listitem/f;

    .line 27
    if-eqz v1, :cond_5

    .line 29
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->N()Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_5

    .line 35
    if-eq p1, v0, :cond_3

    .line 37
    invoke-direct {p0, p2}, Lcom/google/android/material/listitem/ListItemLayout;->O(I)Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    const-string p3, "No RevealableListItem is defined for the given gravity: "

    .line 48
    invoke-static {p3, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 51
    move-result-object p2

    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1

    .line 56
    :cond_3
    :goto_1
    new-instance v0, Lcom/google/android/material/listitem/a;

    .line 58
    invoke-direct {v0, p0, p3, p1, p2}, Lcom/google/android/material/listitem/a;-><init>(Lcom/google/android/material/listitem/ListItemLayout;ZII)V

    .line 61
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_4

    .line 67
    invoke-virtual {v0}, Lcom/google/android/material/listitem/a;->run()V

    .line 70
    return-void

    .line 71
    :cond_4
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 74
    return-void

    .line 75
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 77
    const-string p2, "ListItemLayout must have a SwipeableListItem child and a RevealableListItem child to be swiped."

    .line 79
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 82
    throw p1
.end method

.method public J(ILandroid/view/View;)V
    .locals 1
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ":",
            "Lcom/google/android/material/listitem/e;",
            ">(ITT;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/material/listitem/ListItemLayout;->K(ILandroid/view/View;Z)V

    .line 5
    return-void
.end method

.method public K(ILandroid/view/View;Z)V
    .locals 1
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ":",
            "Lcom/google/android/material/listitem/e;",
            ">(ITT;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 3
    if-eq p2, v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 7
    if-ne p2, v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    const-string p2, "revealView must be a child of ListItemLayout."

    .line 14
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    throw p1

    .line 18
    :cond_1
    :goto_0
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Landroid/widget/FrameLayout$LayoutParams;

    .line 24
    iget p2, p2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 26
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/listitem/ListItemLayout;->I(IIZ)V

    .line 29
    return-void
.end method

.method public Q(I)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_3

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_2

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_1

    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p1, v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object p1, Lcom/google/android/material/listitem/ListItemLayout;->r:[I

    .line 15
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    sget-object p1, Lcom/google/android/material/listitem/ListItemLayout;->q:[I

    .line 20
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 22
    goto :goto_0

    .line 23
    :cond_2
    sget-object p1, Lcom/google/android/material/listitem/ListItemLayout;->p:[I

    .line 25
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 27
    goto :goto_0

    .line 28
    :cond_3
    sget-object p1, Lcom/google/android/material/listitem/ListItemLayout;->o:[I

    .line 30
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 32
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 35
    return-void
.end method

.method public R(II)V
    .locals 1

    .prologue
    .line 1
    if-ltz p1, :cond_4

    .line 3
    if-gez p2, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    if-ne p2, v0, :cond_1

    .line 9
    sget-object p1, Lcom/google/android/material/listitem/ListItemLayout;->r:[I

    .line 11
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    if-nez p1, :cond_2

    .line 16
    sget-object p1, Lcom/google/android/material/listitem/ListItemLayout;->o:[I

    .line 18
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    sub-int/2addr p2, v0

    .line 22
    if-ne p1, p2, :cond_3

    .line 24
    sget-object p1, Lcom/google/android/material/listitem/ListItemLayout;->q:[I

    .line 26
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 28
    goto :goto_1

    .line 29
    :cond_3
    sget-object p1, Lcom/google/android/material/listitem/ListItemLayout;->p:[I

    .line 31
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 33
    goto :goto_1

    .line 34
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 35
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 37
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 40
    return-void
.end method

.method public addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 4
    instance-of p2, p1, Lcom/google/android/material/listitem/e;

    .line 6
    if-eqz p2, :cond_3

    .line 8
    invoke-static {p1}, Lcom/google/android/material/listitem/c;->a(Landroid/view/View;)Z

    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_1

    .line 14
    iget-object p2, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 16
    if-nez p2, :cond_0

    .line 18
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 23
    const-string p2, "Only one RevealableListItem with end gravity is supported."

    .line 25
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1

    .line 29
    :cond_1
    iget-object p2, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 31
    if-nez p2, :cond_2

    .line 33
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 35
    :goto_0
    move-object p2, p1

    .line 36
    check-cast p2, Lcom/google/android/material/listitem/e;

    .line 38
    const/4 p3, 0x0

    .line 39
    invoke-interface {p2, p3}, Lcom/google/android/material/listitem/e;->d(I)V

    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getElevation()F

    .line 45
    move-result p2

    .line 46
    const/high16 p3, 0x3f800000    # 1.0f

    .line 48
    sub-float/2addr p2, p3

    .line 49
    invoke-virtual {p1, p2}, Landroid/view/View;->setElevation(F)V

    .line 52
    return-void

    .line 53
    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 55
    const-string p2, "Only one RevealableListItem with start gravity is supported."

    .line 57
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p1

    .line 61
    :cond_3
    iget-object p2, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 63
    if-eqz p2, :cond_5

    .line 65
    instance-of p2, p1, Lcom/google/android/material/listitem/f;

    .line 67
    if-nez p2, :cond_4

    .line 69
    goto :goto_1

    .line 70
    :cond_4
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 72
    const-string p2, "Only one SwipeableListItem view is allowed in a ListItemLayout."

    .line 74
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 77
    throw p1

    .line 78
    :cond_5
    :goto_1
    instance-of p2, p1, Lcom/google/android/material/listitem/f;

    .line 80
    if-eqz p2, :cond_6

    .line 82
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 84
    :cond_6
    return-void
.end method

.method protected onCreateDrawableState(I)[I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-super {p0, p1}, Landroid/view/View;->onCreateDrawableState(I)[I

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 12
    invoke-super {p0, p1}, Landroid/view/View;->onCreateDrawableState(I)[I

    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->a:[I

    .line 18
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->w()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_1

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->c:Landroid/view/GestureDetector;

    .line 20
    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 23
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 25
    invoke-virtual {v0, p1}, Landroidx/customview/widget/d;->Z(Landroid/view/MotionEvent;)Z

    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 32
    invoke-virtual {p1}, Landroidx/customview/widget/d;->d()V

    .line 35
    const/4 p1, 0x0

    .line 36
    return p1

    .line 37
    :cond_2
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 40
    move-result p1

    .line 41
    return p1
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    .prologue
    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    .line 4
    move-object p1, p0

    .line 5
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->G()V

    .line 8
    iget-object p2, p1, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 10
    if-eqz p2, :cond_1

    .line 12
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->N()Z

    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_1

    .line 18
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->w()Z

    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_1

    .line 24
    iget-object p2, p1, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 26
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 29
    move-result p2

    .line 30
    iput p2, p1, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 32
    iget-object p2, p1, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 34
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 37
    move-result p2

    .line 38
    iget-object p3, p1, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 40
    iget p4, p1, Lcom/google/android/material/listitem/ListItemLayout;->d:I

    .line 42
    invoke-virtual {p3, p4}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 45
    iget-object p3, p1, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 47
    if-eqz p3, :cond_0

    .line 49
    iget p4, p1, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 51
    invoke-direct {p0, p3, p4, p2}, Lcom/google/android/material/listitem/ListItemLayout;->F(Landroid/view/View;II)V

    .line 54
    :cond_0
    iget-object p3, p1, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 56
    if-eqz p3, :cond_1

    .line 58
    iget p4, p1, Lcom/google/android/material/listitem/ListItemLayout;->e:I

    .line 60
    invoke-direct {p0, p3, p4, p2}, Lcom/google/android/material/listitem/ListItemLayout;->F(Landroid/view/View;II)V

    .line 63
    :cond_1
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->w()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/customview/widget/d;->O(Landroid/view/MotionEvent;)V

    .line 12
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->c:Landroid/view/GestureDetector;

    .line 14
    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 17
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 19
    invoke-virtual {v0}, Landroidx/customview/widget/d;->H()I

    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x1

    .line 24
    if-ne v0, v1, :cond_0

    .line 26
    return v1

    .line 27
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method public onViewRemoved(Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewRemoved(Landroid/view/View;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 6
    const/4 v1, 0x0

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    iput-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->g:Landroid/view/View;

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 14
    if-ne p1, v0, :cond_1

    .line 16
    iput-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->h:Landroid/view/View;

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 21
    if-ne v0, p1, :cond_2

    .line 23
    iput-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 25
    :cond_2
    :goto_0
    invoke-direct {p0}, Lcom/google/android/material/listitem/ListItemLayout;->N()Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_4

    .line 31
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->f:Landroid/view/View;

    .line 33
    if-nez p1, :cond_3

    .line 35
    goto :goto_1

    .line 36
    :cond_3
    return-void

    .line 37
    :cond_4
    :goto_1
    iput-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->b:Landroidx/customview/widget/d;

    .line 39
    iput-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->c:Landroid/view/GestureDetector;

    .line 41
    iput-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout;->k:Landroid/view/View$AccessibilityDelegate;

    .line 43
    iget-boolean p1, p0, Lcom/google/android/material/listitem/ListItemLayout;->j:Z

    .line 45
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 48
    return-void
.end method

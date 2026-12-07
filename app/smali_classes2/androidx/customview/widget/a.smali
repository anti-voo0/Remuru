.class public abstract Landroidx/customview/widget/a;
.super Landroidx/core/view/a;
.source "ExploreByTouchHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/customview/widget/a$c;
    }
.end annotation


# static fields
.field public static final k:I = -0x80000000

.field public static final l:I = -0x1

.field private static final m:Ljava/lang/String;

.field private static final n:Landroid/graphics/Rect;

.field private static final o:Landroidx/customview/widget/b$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/customview/widget/b$a<",
            "Landroidx/core/view/accessibility/b0;",
            ">;"
        }
    .end annotation
.end field

.field private static final p:Landroidx/customview/widget/b$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/customview/widget/b$b<",
            "Landroidx/collection/q3<",
            "Landroidx/core/view/accessibility/b0;",
            ">;",
            "Landroidx/core/view/accessibility/b0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Landroid/graphics/Rect;

.field private final b:Landroid/graphics/Rect;

.field private final c:Landroid/graphics/Rect;

.field private final d:[I

.field private final e:Landroid/view/accessibility/AccessibilityManager;

.field private final f:Landroid/view/View;

.field private g:Landroidx/customview/widget/a$c;

.field h:I

.field i:I

.field private j:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "android.view.View"

    sput-object v0, Landroidx/customview/widget/a;->m:Ljava/lang/String;

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 3
    const v1, 0x7fffffff

    .line 6
    const/high16 v2, -0x80000000

    .line 8
    invoke-direct {v0, v1, v1, v2, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 11
    sput-object v0, Landroidx/customview/widget/a;->n:Landroid/graphics/Rect;

    .line 13
    new-instance v0, Landroidx/customview/widget/a$a;

    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    sput-object v0, Landroidx/customview/widget/a;->o:Landroidx/customview/widget/b$a;

    .line 20
    new-instance v0, Landroidx/customview/widget/a$b;

    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    sput-object v0, Landroidx/customview/widget/a;->p:Landroidx/customview/widget/b$b;

    .line 27
    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/core/view/a;-><init>()V

    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/customview/widget/a;->a:Landroid/graphics/Rect;

    .line 11
    new-instance v0, Landroid/graphics/Rect;

    .line 13
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/customview/widget/a;->b:Landroid/graphics/Rect;

    .line 18
    new-instance v0, Landroid/graphics/Rect;

    .line 20
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 23
    iput-object v0, p0, Landroidx/customview/widget/a;->c:Landroid/graphics/Rect;

    .line 25
    const/4 v0, 0x2

    .line 26
    new-array v0, v0, [I

    .line 28
    iput-object v0, p0, Landroidx/customview/widget/a;->d:[I

    .line 30
    const/high16 v0, -0x80000000

    .line 32
    iput v0, p0, Landroidx/customview/widget/a;->h:I

    .line 34
    iput v0, p0, Landroidx/customview/widget/a;->i:I

    .line 36
    iput v0, p0, Landroidx/customview/widget/a;->j:I

    .line 38
    if-eqz p1, :cond_1

    .line 40
    iput-object p1, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    move-result-object v0

    .line 46
    const-string v1, "accessibility"

    .line 48
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    .line 54
    iput-object v0, p0, Landroidx/customview/widget/a;->e:Landroid/view/accessibility/AccessibilityManager;

    .line 56
    const/4 v0, 0x1

    .line 57
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getImportantForAccessibility()I

    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_0

    .line 66
    invoke-virtual {p1, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 69
    :cond_0
    return-void

    .line 70
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 72
    const-string v0, "View may not be null"

    .line 74
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    throw p1
.end method

.method private H(IILandroid/os/Bundle;)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_3

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_2

    .line 7
    const/16 v0, 0x40

    .line 9
    if-eq p2, v0, :cond_1

    .line 11
    const/16 v0, 0x80

    .line 13
    if-eq p2, v0, :cond_0

    .line 15
    invoke-virtual {p0, p1, p2, p3}, Landroidx/customview/widget/a;->A(IILandroid/os/Bundle;)Z

    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    invoke-direct {p0, p1}, Landroidx/customview/widget/a;->a(I)Z

    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_1
    invoke-direct {p0, p1}, Landroidx/customview/widget/a;->J(I)Z

    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/customview/widget/a;->b(I)Z

    .line 33
    move-result p1

    .line 34
    return p1

    .line 35
    :cond_3
    invoke-virtual {p0, p1}, Landroidx/customview/widget/a;->K(I)Z

    .line 38
    move-result p1

    .line 39
    return p1
.end method

.method private I(ILandroid/os/Bundle;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/view/View;->performAccessibilityAction(ILandroid/os/Bundle;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method private J(I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/a;->e:Landroid/view/accessibility/AccessibilityManager;

    .line 3
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 10
    iget-object v0, p0, Landroidx/customview/widget/a;->e:Landroid/view/accessibility/AccessibilityManager;

    .line 12
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget v0, p0, Landroidx/customview/widget/a;->h:I

    .line 21
    if-eq v0, p1, :cond_2

    .line 23
    const/high16 v1, -0x80000000

    .line 25
    if-eq v0, v1, :cond_1

    .line 27
    invoke-direct {p0, v0}, Landroidx/customview/widget/a;->a(I)Z

    .line 30
    :cond_1
    iput p1, p0, Landroidx/customview/widget/a;->h:I

    .line 32
    iget-object v0, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 37
    const v0, 0x8000

    .line 40
    invoke-virtual {p0, p1, v0}, Landroidx/customview/widget/a;->L(II)Z

    .line 43
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_2
    :goto_0
    return v1
.end method

.method private N(I)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/a;->j:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/customview/widget/a;->j:I

    .line 8
    const/16 v1, 0x80

    .line 10
    invoke-virtual {p0, p1, v1}, Landroidx/customview/widget/a;->L(II)Z

    .line 13
    const/16 p1, 0x100

    .line 15
    invoke-virtual {p0, v0, p1}, Landroidx/customview/widget/a;->L(II)Z

    .line 18
    return-void
.end method

.method private a(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/a;->h:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    const/high16 v0, -0x80000000

    .line 7
    iput v0, p0, Landroidx/customview/widget/a;->h:I

    .line 9
    iget-object v0, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 14
    const/high16 v0, 0x10000

    .line 16
    invoke-virtual {p0, p1, v0}, Landroidx/customview/widget/a;->L(II)Z

    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method private c()Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/a;->i:I

    .line 3
    const/high16 v1, -0x80000000

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/16 v1, 0x10

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {p0, v0, v1, v2}, Landroidx/customview/widget/a;->A(IILandroid/os/Bundle;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0
.end method

.method private d(II)Landroid/view/accessibility/AccessibilityEvent;
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_0

    .line 4
    invoke-direct {p0, p1, p2}, Landroidx/customview/widget/a;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 7
    move-result-object p1

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-direct {p0, p2}, Landroidx/customview/widget/a;->f(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method private e(II)Landroid/view/accessibility/AccessibilityEvent;
    .locals 3

    .prologue
    .line 1
    invoke-static {p2}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p1}, Landroidx/customview/widget/a;->y(I)Landroidx/core/view/accessibility/b0;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->a0()Ljava/lang/CharSequence;

    .line 16
    move-result-object v2

    .line 17
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->D()Ljava/lang/CharSequence;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 27
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->I0()Z

    .line 30
    move-result v1

    .line 31
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityRecord;->setScrollable(Z)V

    .line 34
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->G0()Z

    .line 37
    move-result v1

    .line 38
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityRecord;->setPassword(Z)V

    .line 41
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->x0()Z

    .line 44
    move-result v1

    .line 45
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityRecord;->setEnabled(Z)V

    .line 48
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->r0()Z

    .line 51
    move-result v1

    .line 52
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityRecord;->setChecked(Z)V

    .line 55
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 58
    move-result-object v1

    .line 59
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_1

    .line 65
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityRecord;->getContentDescription()Ljava/lang/CharSequence;

    .line 68
    move-result-object v1

    .line 69
    if-eqz v1, :cond_0

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 74
    const-string p2, "Callbacks must add text or a content description in populateEventForVirtualViewId()"

    .line 76
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 79
    throw p1

    .line 80
    :cond_1
    :goto_0
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->y()Ljava/lang/CharSequence;

    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 87
    iget-object v0, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 89
    invoke-virtual {p2, v0, p1}, Landroid/view/accessibility/AccessibilityRecord;->setSource(Landroid/view/View;I)V

    .line 92
    iget-object p1, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 94
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityEvent;->setPackageName(Ljava/lang/CharSequence;)V

    .line 105
    return-object p2
.end method

.method private f(I)Landroid/view/accessibility/AccessibilityEvent;
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 10
    return-object p1
.end method

.method private g(I)Landroidx/core/view/accessibility/b0;
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/view/accessibility/b0;->O0()Landroidx/core/view/accessibility/b0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Landroidx/core/view/accessibility/b0;->v1(Z)V

    .line 9
    invoke-virtual {v0, v1}, Landroidx/core/view/accessibility/b0;->y1(Z)V

    .line 12
    const-string v2, "android.view.View"

    .line 14
    invoke-virtual {v0, v2}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    .line 17
    sget-object v2, Landroidx/customview/widget/a;->n:Landroid/graphics/Rect;

    .line 19
    invoke-virtual {v0, v2}, Landroidx/core/view/accessibility/b0;->e1(Landroid/graphics/Rect;)V

    .line 22
    invoke-virtual {v0, v2}, Landroidx/core/view/accessibility/b0;->f1(Landroid/graphics/Rect;)V

    .line 25
    iget-object v3, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 27
    invoke-virtual {v0, v3}, Landroidx/core/view/accessibility/b0;->R1(Landroid/view/View;)V

    .line 30
    invoke-virtual {p0, p1, v0}, Landroidx/customview/widget/a;->E(ILandroidx/core/view/accessibility/b0;)V

    .line 33
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->a0()Ljava/lang/CharSequence;

    .line 36
    move-result-object v3

    .line 37
    if-nez v3, :cond_1

    .line 39
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->D()Ljava/lang/CharSequence;

    .line 42
    move-result-object v3

    .line 43
    if-eqz v3, :cond_0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 48
    const-string v0, "Callbacks must add text or a content description in populateNodeForVirtualViewId()"

    .line 50
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p1

    .line 54
    :cond_1
    :goto_0
    iget-object v3, p0, Landroidx/customview/widget/a;->b:Landroid/graphics/Rect;

    .line 56
    invoke-virtual {v0, v3}, Landroidx/core/view/accessibility/b0;->s(Landroid/graphics/Rect;)V

    .line 59
    iget-object v3, p0, Landroidx/customview/widget/a;->a:Landroid/graphics/Rect;

    .line 61
    invoke-virtual {v0, v3}, Landroidx/core/view/accessibility/b0;->t(Landroid/graphics/Rect;)V

    .line 64
    iget-object v3, p0, Landroidx/customview/widget/a;->b:Landroid/graphics/Rect;

    .line 66
    invoke-virtual {v3, v2}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_3

    .line 72
    iget-object v3, p0, Landroidx/customview/widget/a;->a:Landroid/graphics/Rect;

    .line 74
    invoke-virtual {v3, v2}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 77
    move-result v3

    .line 78
    if-nez v3, :cond_2

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 83
    const-string v0, "Callbacks must set parent bounds or screen bounds in populateNodeForVirtualViewId()"

    .line 85
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 88
    throw p1

    .line 89
    :cond_3
    :goto_1
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->p()I

    .line 92
    move-result v3

    .line 93
    and-int/lit8 v4, v3, 0x40

    .line 95
    if-nez v4, :cond_b

    .line 97
    const/16 v4, 0x80

    .line 99
    and-int/2addr v3, v4

    .line 100
    if-nez v3, :cond_a

    .line 102
    iget-object v3, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 104
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {v0, v3}, Landroidx/core/view/accessibility/b0;->P1(Ljava/lang/CharSequence;)V

    .line 115
    iget-object v3, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 117
    invoke-virtual {v0, v3, p1}, Landroidx/core/view/accessibility/b0;->d2(Landroid/view/View;I)V

    .line 120
    iget v3, p0, Landroidx/customview/widget/a;->h:I

    .line 122
    const/4 v5, 0x0

    .line 123
    if-ne v3, p1, :cond_4

    .line 125
    invoke-virtual {v0, v1}, Landroidx/core/view/accessibility/b0;->b1(Z)V

    .line 128
    invoke-virtual {v0, v4}, Landroidx/core/view/accessibility/b0;->a(I)V

    .line 131
    goto :goto_2

    .line 132
    :cond_4
    invoke-virtual {v0, v5}, Landroidx/core/view/accessibility/b0;->b1(Z)V

    .line 135
    const/16 v3, 0x40

    .line 137
    invoke-virtual {v0, v3}, Landroidx/core/view/accessibility/b0;->a(I)V

    .line 140
    :goto_2
    iget v3, p0, Landroidx/customview/widget/a;->i:I

    .line 142
    if-ne v3, p1, :cond_5

    .line 144
    move p1, v1

    .line 145
    goto :goto_3

    .line 146
    :cond_5
    move p1, v5

    .line 147
    :goto_3
    if-eqz p1, :cond_6

    .line 149
    const/4 v3, 0x2

    .line 150
    invoke-virtual {v0, v3}, Landroidx/core/view/accessibility/b0;->a(I)V

    .line 153
    goto :goto_4

    .line 154
    :cond_6
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->z0()Z

    .line 157
    move-result v3

    .line 158
    if-eqz v3, :cond_7

    .line 160
    invoke-virtual {v0, v1}, Landroidx/core/view/accessibility/b0;->a(I)V

    .line 163
    :cond_7
    :goto_4
    invoke-virtual {v0, p1}, Landroidx/core/view/accessibility/b0;->z1(Z)V

    .line 166
    iget-object p1, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 168
    iget-object v3, p0, Landroidx/customview/widget/a;->d:[I

    .line 170
    invoke-virtual {p1, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 173
    iget-object p1, p0, Landroidx/customview/widget/a;->a:Landroid/graphics/Rect;

    .line 175
    invoke-virtual {p1, v2}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 178
    move-result p1

    .line 179
    if-eqz p1, :cond_8

    .line 181
    iget-object p1, p0, Landroidx/customview/widget/a;->b:Landroid/graphics/Rect;

    .line 183
    invoke-virtual {p0, v0, p1}, Landroidx/customview/widget/a;->M(Landroidx/core/view/accessibility/b0;Landroid/graphics/Rect;)V

    .line 186
    iget-object p1, p0, Landroidx/customview/widget/a;->a:Landroid/graphics/Rect;

    .line 188
    invoke-virtual {v0, p1}, Landroidx/core/view/accessibility/b0;->t(Landroid/graphics/Rect;)V

    .line 191
    :cond_8
    iget-object p1, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 193
    iget-object v2, p0, Landroidx/customview/widget/a;->c:Landroid/graphics/Rect;

    .line 195
    invoke-virtual {p1, v2}, Landroid/view/View;->getLocalVisibleRect(Landroid/graphics/Rect;)Z

    .line 198
    move-result p1

    .line 199
    if-eqz p1, :cond_9

    .line 201
    iget-object p1, p0, Landroidx/customview/widget/a;->c:Landroid/graphics/Rect;

    .line 203
    iget-object v2, p0, Landroidx/customview/widget/a;->d:[I

    .line 205
    aget v2, v2, v5

    .line 207
    iget-object v3, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 209
    invoke-virtual {v3}, Landroid/view/View;->getScrollX()I

    .line 212
    move-result v3

    .line 213
    sub-int/2addr v2, v3

    .line 214
    iget-object v3, p0, Landroidx/customview/widget/a;->d:[I

    .line 216
    aget v3, v3, v1

    .line 218
    iget-object v4, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 220
    invoke-virtual {v4}, Landroid/view/View;->getScrollY()I

    .line 223
    move-result v4

    .line 224
    sub-int/2addr v3, v4

    .line 225
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Rect;->offset(II)V

    .line 228
    iget-object p1, p0, Landroidx/customview/widget/a;->a:Landroid/graphics/Rect;

    .line 230
    iget-object v2, p0, Landroidx/customview/widget/a;->c:Landroid/graphics/Rect;

    .line 232
    invoke-virtual {p1, v2}, Landroid/graphics/Rect;->intersect(Landroid/graphics/Rect;)Z

    .line 235
    move-result p1

    .line 236
    if-eqz p1, :cond_9

    .line 238
    iget-object p1, p0, Landroidx/customview/widget/a;->a:Landroid/graphics/Rect;

    .line 240
    invoke-virtual {v0, p1}, Landroidx/core/view/accessibility/b0;->f1(Landroid/graphics/Rect;)V

    .line 243
    iget-object p1, p0, Landroidx/customview/widget/a;->a:Landroid/graphics/Rect;

    .line 245
    invoke-direct {p0, p1}, Landroidx/customview/widget/a;->v(Landroid/graphics/Rect;)Z

    .line 248
    move-result p1

    .line 249
    if-eqz p1, :cond_9

    .line 251
    invoke-virtual {v0, v1}, Landroidx/core/view/accessibility/b0;->r2(Z)V

    .line 254
    :cond_9
    return-object v0

    .line 255
    :cond_a
    new-instance p1, Ljava/lang/RuntimeException;

    .line 257
    const-string v0, "Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()"

    .line 259
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 262
    throw p1

    .line 263
    :cond_b
    new-instance p1, Ljava/lang/RuntimeException;

    .line 265
    const-string v0, "Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()"

    .line 267
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 270
    throw p1
.end method

.method private h()Landroidx/core/view/accessibility/b0;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 3
    invoke-static {v0}, Landroidx/core/view/accessibility/b0;->P0(Landroid/view/View;)Landroidx/core/view/accessibility/b0;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 9
    invoke-static {v1, v0}, Landroidx/core/view/y1;->n1(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V

    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 17
    invoke-virtual {p0, v1}, Landroidx/customview/widget/a;->q(Ljava/util/List;)V

    .line 20
    invoke-virtual {v0}, Landroidx/core/view/accessibility/b0;->x()I

    .line 23
    move-result v2

    .line 24
    if-lez v2, :cond_1

    .line 26
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 29
    move-result v2

    .line 30
    if-gtz v2, :cond_0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 35
    const-string v1, "Views cannot have both real and virtual children"

    .line 37
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 40
    throw v0

    .line 41
    :cond_1
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 44
    move-result v2

    .line 45
    const/4 v3, 0x0

    .line 46
    :goto_1
    if-ge v3, v2, :cond_2

    .line 48
    iget-object v4, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 50
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Ljava/lang/Integer;

    .line 56
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 59
    move-result v5

    .line 60
    invoke-virtual {v0, v4, v5}, Landroidx/core/view/accessibility/b0;->d(Landroid/view/View;I)V

    .line 63
    add-int/lit8 v3, v3, 0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    return-object v0
.end method

.method private l()Landroidx/collection/q3;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/q3<",
            "Landroidx/core/view/accessibility/b0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-virtual {p0, v0}, Landroidx/customview/widget/a;->q(Ljava/util/List;)V

    .line 9
    new-instance v1, Landroidx/collection/q3;

    .line 11
    invoke-direct {v1}, Landroidx/collection/q3;-><init>()V

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 18
    move-result v3

    .line 19
    if-ge v2, v3, :cond_0

    .line 21
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Ljava/lang/Integer;

    .line 27
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 30
    move-result v3

    .line 31
    invoke-direct {p0, v3}, Landroidx/customview/widget/a;->g(I)Landroidx/core/view/accessibility/b0;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Ljava/lang/Integer;

    .line 41
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 44
    move-result v4

    .line 45
    invoke-virtual {v1, v4, v3}, Landroidx/collection/q3;->n(ILjava/lang/Object;)V

    .line 48
    add-int/lit8 v2, v2, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-object v1
.end method

.method private m(ILandroid/graphics/Rect;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/customview/widget/a;->y(I)Landroidx/core/view/accessibility/b0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Landroidx/core/view/accessibility/b0;->t(Landroid/graphics/Rect;)V

    .line 8
    return-void
.end method

.method private static r(Landroid/view/View;ILandroid/graphics/Rect;)Landroid/graphics/Rect;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 8
    move-result p0

    .line 9
    const/16 v1, 0x11

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eq p1, v1, :cond_3

    .line 14
    const/16 v1, 0x21

    .line 16
    if-eq p1, v1, :cond_2

    .line 18
    const/16 v1, 0x42

    .line 20
    const/4 v3, -0x1

    .line 21
    if-eq p1, v1, :cond_1

    .line 23
    const/16 p0, 0x82

    .line 25
    if-ne p1, p0, :cond_0

    .line 27
    invoke-virtual {p2, v2, v3, v0, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 30
    return-object p2

    .line 31
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 33
    const-string p1, "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."

    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    throw p0

    .line 39
    :cond_1
    invoke-virtual {p2, v3, v2, v3, p0}, Landroid/graphics/Rect;->set(IIII)V

    .line 42
    return-object p2

    .line 43
    :cond_2
    invoke-virtual {p2, v2, p0, v0, p0}, Landroid/graphics/Rect;->set(IIII)V

    .line 46
    return-object p2

    .line 47
    :cond_3
    invoke-virtual {p2, v0, v2, v0, p0}, Landroid/graphics/Rect;->set(IIII)V

    .line 50
    return-object p2
.end method

.method private v(Landroid/graphics/Rect;)Z
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_5

    .line 4
    invoke-virtual {p1}, Landroid/graphics/Rect;->isEmpty()Z

    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 10
    goto :goto_2

    .line 11
    :cond_0
    iget-object p1, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getWindowVisibility()I

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 19
    return v0

    .line 20
    :cond_1
    iget-object p1, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 22
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 25
    move-result-object p1

    .line 26
    :goto_0
    instance-of v1, p1, Landroid/view/View;

    .line 28
    if-eqz v1, :cond_4

    .line 30
    check-cast p1, Landroid/view/View;

    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 35
    move-result v1

    .line 36
    const/4 v2, 0x0

    .line 37
    cmpg-float v1, v1, v2

    .line 39
    if-lez v1, :cond_3

    .line 41
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 51
    move-result-object p1

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    :goto_1
    return v0

    .line 54
    :cond_4
    if-eqz p1, :cond_5

    .line 56
    const/4 p1, 0x1

    .line 57
    return p1

    .line 58
    :cond_5
    :goto_2
    return v0
.end method

.method private static w(I)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x13

    .line 3
    if-eq p0, v0, :cond_2

    .line 5
    const/16 v0, 0x15

    .line 7
    if-eq p0, v0, :cond_1

    .line 9
    const/16 v0, 0x16

    .line 11
    if-eq p0, v0, :cond_0

    .line 13
    const/16 p0, 0x82

    .line 15
    return p0

    .line 16
    :cond_0
    const/16 p0, 0x42

    .line 18
    return p0

    .line 19
    :cond_1
    const/16 p0, 0x11

    .line 21
    return p0

    .line 22
    :cond_2
    const/16 p0, 0x21

    .line 24
    return p0
.end method

.method private x(ILandroid/graphics/Rect;)Z
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/customview/widget/a;->l()Landroidx/collection/q3;

    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Landroidx/customview/widget/a;->i:I

    .line 7
    const/high16 v7, -0x80000000

    .line 9
    if-ne v1, v7, :cond_0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    move-object v3, v1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-static {v0, v1}, Landroidx/collection/r3;->g(Landroidx/collection/q3;I)Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroidx/core/view/accessibility/b0;

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    const/4 v1, 0x1

    .line 22
    if-eq p1, v1, :cond_5

    .line 24
    const/4 v2, 0x2

    .line 25
    if-eq p1, v2, :cond_5

    .line 27
    const/16 v1, 0x11

    .line 29
    if-eq p1, v1, :cond_2

    .line 31
    const/16 v1, 0x21

    .line 33
    if-eq p1, v1, :cond_2

    .line 35
    const/16 v1, 0x42

    .line 37
    if-eq p1, v1, :cond_2

    .line 39
    const/16 v1, 0x82

    .line 41
    if-ne p1, v1, :cond_1

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    const-string p2, "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."

    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1

    .line 52
    :cond_2
    :goto_2
    new-instance v4, Landroid/graphics/Rect;

    .line 54
    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    .line 57
    iget v1, p0, Landroidx/customview/widget/a;->i:I

    .line 59
    if-eq v1, v7, :cond_3

    .line 61
    invoke-direct {p0, v1, v4}, Landroidx/customview/widget/a;->m(ILandroid/graphics/Rect;)V

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    if-eqz p2, :cond_4

    .line 67
    invoke-virtual {v4, p2}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    iget-object p2, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 73
    invoke-static {p2, p1, v4}, Landroidx/customview/widget/a;->r(Landroid/view/View;ILandroid/graphics/Rect;)Landroid/graphics/Rect;

    .line 76
    :goto_3
    sget-object v1, Landroidx/customview/widget/a;->p:Landroidx/customview/widget/b$b;

    .line 78
    sget-object v2, Landroidx/customview/widget/a;->o:Landroidx/customview/widget/b$a;

    .line 80
    move v5, p1

    .line 81
    invoke-static/range {v0 .. v5}, Landroidx/customview/widget/b;->c(Ljava/lang/Object;Landroidx/customview/widget/b$b;Landroidx/customview/widget/b$a;Ljava/lang/Object;Landroid/graphics/Rect;I)Ljava/lang/Object;

    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Landroidx/core/view/accessibility/b0;

    .line 87
    goto :goto_6

    .line 88
    :cond_5
    move v4, p1

    .line 89
    iget-object p1, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 91
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    .line 94
    move-result p1

    .line 95
    if-ne p1, v1, :cond_6

    .line 97
    :goto_4
    move v5, v1

    .line 98
    goto :goto_5

    .line 99
    :cond_6
    const/4 v1, 0x0

    .line 100
    goto :goto_4

    .line 101
    :goto_5
    sget-object v1, Landroidx/customview/widget/a;->p:Landroidx/customview/widget/b$b;

    .line 103
    sget-object v2, Landroidx/customview/widget/a;->o:Landroidx/customview/widget/b$a;

    .line 105
    const/4 v6, 0x0

    .line 106
    invoke-static/range {v0 .. v6}, Landroidx/customview/widget/b;->d(Ljava/lang/Object;Landroidx/customview/widget/b$b;Landroidx/customview/widget/b$a;Ljava/lang/Object;IZZ)Ljava/lang/Object;

    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Landroidx/core/view/accessibility/b0;

    .line 112
    :goto_6
    if-nez p1, :cond_7

    .line 114
    goto :goto_7

    .line 115
    :cond_7
    invoke-virtual {v0, p1}, Landroidx/collection/q3;->k(Ljava/lang/Object;)I

    .line 118
    move-result p1

    .line 119
    invoke-virtual {v0, p1}, Landroidx/collection/q3;->m(I)I

    .line 122
    move-result v7

    .line 123
    :goto_7
    invoke-virtual {p0, v7}, Landroidx/customview/widget/a;->K(I)Z

    .line 126
    move-result p1

    .line 127
    return p1
.end method


# virtual methods
.method protected abstract A(IILandroid/os/Bundle;)Z
.end method

.method protected B(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected C(ILandroid/view/accessibility/AccessibilityEvent;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected D(Landroidx/core/view/accessibility/b0;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected abstract E(ILandroidx/core/view/accessibility/b0;)V
.end method

.method protected F(IZ)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method G(IILandroid/os/Bundle;)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Landroidx/customview/widget/a;->H(IILandroid/os/Bundle;)Z

    .line 7
    move-result p1

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object p1, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 11
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->performAccessibilityAction(ILandroid/os/Bundle;)Z

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public final K(I)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 12
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    return v1

    .line 19
    :cond_0
    iget v0, p0, Landroidx/customview/widget/a;->i:I

    .line 21
    if-ne v0, p1, :cond_1

    .line 23
    return v1

    .line 24
    :cond_1
    const/high16 v2, -0x80000000

    .line 26
    if-eq v0, v2, :cond_2

    .line 28
    invoke-virtual {p0, v0}, Landroidx/customview/widget/a;->b(I)Z

    .line 31
    :cond_2
    if-ne p1, v2, :cond_3

    .line 33
    return v1

    .line 34
    :cond_3
    iput p1, p0, Landroidx/customview/widget/a;->i:I

    .line 36
    const/4 v0, 0x1

    .line 37
    invoke-virtual {p0, p1, v0}, Landroidx/customview/widget/a;->F(IZ)V

    .line 40
    const/16 v1, 0x8

    .line 42
    invoke-virtual {p0, p1, v1}, Landroidx/customview/widget/a;->L(II)Z

    .line 45
    return v0
.end method

.method public final L(II)Z
    .locals 2

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eq p1, v0, :cond_2

    .line 6
    iget-object v0, p0, Landroidx/customview/widget/a;->e:Landroid/view/accessibility/AccessibilityManager;

    .line 8
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    return v1

    .line 24
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/customview/widget/a;->d(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 27
    move-result-object p1

    .line 28
    iget-object p2, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 30
    invoke-interface {v0, p2, p1}, Landroid/view/ViewParent;->requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 33
    move-result p1

    .line 34
    return p1

    .line 35
    :cond_2
    :goto_0
    return v1
.end method

.method public final M(Landroidx/core/view/accessibility/b0;Landroid/graphics/Rect;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/core/view/accessibility/b0;->e1(Landroid/graphics/Rect;)V

    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 9
    invoke-virtual {v0, p2}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 12
    iget p2, p1, Landroidx/core/view/accessibility/b0;->b:I

    .line 14
    const/4 v1, -0x1

    .line 15
    if-eq p2, v1, :cond_0

    .line 17
    invoke-static {}, Landroidx/core/view/accessibility/b0;->O0()Landroidx/core/view/accessibility/b0;

    .line 20
    move-result-object p2

    .line 21
    new-instance v2, Landroid/graphics/Rect;

    .line 23
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 26
    iget v3, p1, Landroidx/core/view/accessibility/b0;->b:I

    .line 28
    :goto_0
    if-eq v3, v1, :cond_0

    .line 30
    iget-object v4, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 32
    invoke-virtual {p2, v4, v1}, Landroidx/core/view/accessibility/b0;->S1(Landroid/view/View;I)V

    .line 35
    sget-object v4, Landroidx/customview/widget/a;->n:Landroid/graphics/Rect;

    .line 37
    invoke-virtual {p2, v4}, Landroidx/core/view/accessibility/b0;->e1(Landroid/graphics/Rect;)V

    .line 40
    invoke-virtual {p0, v3, p2}, Landroidx/customview/widget/a;->E(ILandroidx/core/view/accessibility/b0;)V

    .line 43
    invoke-virtual {p2, v2}, Landroidx/core/view/accessibility/b0;->s(Landroid/graphics/Rect;)V

    .line 46
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 48
    iget v4, v2, Landroid/graphics/Rect;->top:I

    .line 50
    invoke-virtual {v0, v3, v4}, Landroid/graphics/Rect;->offset(II)V

    .line 53
    iget v3, p2, Landroidx/core/view/accessibility/b0;->b:I

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iget-object p2, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 58
    iget-object v1, p0, Landroidx/customview/widget/a;->d:[I

    .line 60
    invoke-virtual {p2, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 63
    iget-object p2, p0, Landroidx/customview/widget/a;->d:[I

    .line 65
    const/4 v1, 0x0

    .line 66
    aget p2, p2, v1

    .line 68
    iget-object v1, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 70
    invoke-virtual {v1}, Landroid/view/View;->getScrollX()I

    .line 73
    move-result v1

    .line 74
    sub-int/2addr p2, v1

    .line 75
    iget-object v1, p0, Landroidx/customview/widget/a;->d:[I

    .line 77
    const/4 v2, 0x1

    .line 78
    aget v1, v1, v2

    .line 80
    iget-object v2, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 82
    invoke-virtual {v2}, Landroid/view/View;->getScrollY()I

    .line 85
    move-result v2

    .line 86
    sub-int/2addr v1, v2

    .line 87
    invoke-virtual {v0, p2, v1}, Landroid/graphics/Rect;->offset(II)V

    .line 90
    invoke-virtual {p1, v0}, Landroidx/core/view/accessibility/b0;->f1(Landroid/graphics/Rect;)V

    .line 93
    return-void
.end method

.method public final b(I)Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/a;->i:I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eq v0, p1, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const/high16 v0, -0x80000000

    .line 9
    iput v0, p0, Landroidx/customview/widget/a;->i:I

    .line 11
    invoke-virtual {p0, p1, v1}, Landroidx/customview/widget/a;->F(IZ)V

    .line 14
    const/16 v0, 0x8

    .line 16
    invoke-virtual {p0, p1, v0}, Landroidx/customview/widget/a;->L(II)Z

    .line 19
    const/4 p1, 0x1

    .line 20
    return p1
.end method

.method public getAccessibilityNodeProvider(Landroid/view/View;)Landroidx/core/view/accessibility/g0;
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/customview/widget/a;->g:Landroidx/customview/widget/a$c;

    .line 3
    if-nez p1, :cond_0

    .line 5
    new-instance p1, Landroidx/customview/widget/a$c;

    .line 7
    invoke-direct {p1, p0}, Landroidx/customview/widget/a$c;-><init>(Landroidx/customview/widget/a;)V

    .line 10
    iput-object p1, p0, Landroidx/customview/widget/a;->g:Landroidx/customview/widget/a$c;

    .line 12
    :cond_0
    iget-object p1, p0, Landroidx/customview/widget/a;->g:Landroidx/customview/widget/a$c;

    .line 14
    return-object p1
.end method

.method public final i(Landroid/view/MotionEvent;)Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/a;->e:Landroid/view/accessibility/AccessibilityManager;

    .line 3
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_4

    .line 10
    iget-object v0, p0, Landroidx/customview/widget/a;->e:Landroid/view/accessibility/AccessibilityManager;

    .line 12
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 22
    move-result v0

    .line 23
    const/4 v2, 0x7

    .line 24
    const/4 v3, 0x1

    .line 25
    const/high16 v4, -0x80000000

    .line 27
    if-eq v0, v2, :cond_3

    .line 29
    const/16 v2, 0x9

    .line 31
    if-eq v0, v2, :cond_3

    .line 33
    const/16 p1, 0xa

    .line 35
    if-eq v0, p1, :cond_1

    .line 37
    return v1

    .line 38
    :cond_1
    iget p1, p0, Landroidx/customview/widget/a;->j:I

    .line 40
    if-eq p1, v4, :cond_2

    .line 42
    invoke-direct {p0, v4}, Landroidx/customview/widget/a;->N(I)V

    .line 45
    return v3

    .line 46
    :cond_2
    return v1

    .line 47
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 50
    move-result v0

    .line 51
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0, v0, p1}, Landroidx/customview/widget/a;->p(FF)I

    .line 58
    move-result p1

    .line 59
    invoke-direct {p0, p1}, Landroidx/customview/widget/a;->N(I)V

    .line 62
    if-eq p1, v4, :cond_4

    .line 64
    return v3

    .line 65
    :cond_4
    :goto_0
    return v1
.end method

.method public final j(Landroid/view/KeyEvent;)Z
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_4

    .line 9
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 12
    move-result v0

    .line 13
    const/16 v3, 0x3d

    .line 15
    const/4 v4, 0x0

    .line 16
    if-eq v0, v3, :cond_2

    .line 18
    const/16 v3, 0x42

    .line 20
    if-eq v0, v3, :cond_1

    .line 22
    packed-switch v0, :pswitch_data_0

    .line 25
    goto :goto_1

    .line 26
    :pswitch_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->hasNoModifiers()Z

    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_4

    .line 32
    invoke-static {v0}, Landroidx/customview/widget/a;->w(I)I

    .line 35
    move-result v0

    .line 36
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 39
    move-result p1

    .line 40
    add-int/2addr p1, v2

    .line 41
    move v3, v1

    .line 42
    :goto_0
    if-ge v1, p1, :cond_0

    .line 44
    invoke-direct {p0, v0, v4}, Landroidx/customview/widget/a;->x(ILandroid/graphics/Rect;)Z

    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_0

    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 52
    move v3, v2

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    return v3

    .line 55
    :cond_1
    :pswitch_1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->hasNoModifiers()Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_4

    .line 61
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_4

    .line 67
    invoke-direct {p0}, Landroidx/customview/widget/a;->c()Z

    .line 70
    return v2

    .line 71
    :cond_2
    invoke-virtual {p1}, Landroid/view/KeyEvent;->hasNoModifiers()Z

    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_3

    .line 77
    const/4 p1, 0x2

    .line 78
    invoke-direct {p0, p1, v4}, Landroidx/customview/widget/a;->x(ILandroid/graphics/Rect;)Z

    .line 81
    move-result p1

    .line 82
    return p1

    .line 83
    :cond_3
    invoke-virtual {p1, v2}, Landroid/view/KeyEvent;->hasModifiers(I)Z

    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_4

    .line 89
    invoke-direct {p0, v2, v4}, Landroidx/customview/widget/a;->x(ILandroid/graphics/Rect;)Z

    .line 92
    move-result p1

    .line 93
    return p1

    .line 94
    :cond_4
    :goto_1
    return v1

    .line 22
    :pswitch_data_0
    .packed-switch 0x13
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public final k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/a;->h:I

    .line 3
    return v0
.end method

.method public n()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/a;->h:I

    .line 3
    return v0
.end method

.method public final o()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/a;->i:I

    .line 3
    return v0
.end method

.method public onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/core/view/a;->onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 4
    return-void
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/core/view/a;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V

    .line 4
    invoke-virtual {p0, p2}, Landroidx/customview/widget/a;->D(Landroidx/core/view/accessibility/b0;)V

    .line 7
    return-void
.end method

.method protected abstract p(FF)I
.end method

.method protected abstract q(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation
.end method

.method public final s()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Landroidx/customview/widget/a;->u(II)V

    .line 6
    return-void
.end method

.method public final t(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/customview/widget/a;->u(II)V

    .line 5
    return-void
.end method

.method public final u(II)V
    .locals 2

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/customview/widget/a;->e:Landroid/view/accessibility/AccessibilityManager;

    .line 7
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const/16 v1, 0x800

    .line 23
    invoke-direct {p0, p1, v1}, Landroidx/customview/widget/a;->d(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 30
    iget-object p2, p0, Landroidx/customview/widget/a;->f:Landroid/view/View;

    .line 32
    invoke-interface {v0, p2, p1}, Landroid/view/ViewParent;->requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 35
    :cond_0
    return-void
.end method

.method y(I)Landroidx/core/view/accessibility/b0;
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 4
    invoke-direct {p0}, Landroidx/customview/widget/a;->h()Landroidx/core/view/accessibility/b0;

    .line 7
    move-result-object p1

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Landroidx/customview/widget/a;->g(I)Landroidx/core/view/accessibility/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final z(ZILandroid/graphics/Rect;)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/a;->i:I

    .line 3
    const/high16 v1, -0x80000000

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    invoke-virtual {p0, v0}, Landroidx/customview/widget/a;->b(I)Z

    .line 10
    :cond_0
    if-eqz p1, :cond_1

    .line 12
    invoke-direct {p0, p2, p3}, Landroidx/customview/widget/a;->x(ILandroid/graphics/Rect;)Z

    .line 15
    :cond_1
    return-void
.end method

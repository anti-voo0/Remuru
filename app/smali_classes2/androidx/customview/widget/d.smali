.class public Landroidx/customview/widget/d;
.super Ljava/lang/Object;
.source "ViewDragHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/customview/widget/d$d;
    }
.end annotation


# static fields
.field public static final A:I = 0x0

.field public static final B:I = 0x1

.field public static final C:I = 0x2

.field public static final D:I = 0x1

.field public static final E:I = 0x2

.field public static final F:I = 0x4

.field public static final G:I = 0x8

.field public static final H:I = 0xf

.field public static final I:I = 0x1

.field public static final J:I = 0x2

.field public static final K:I = 0x3

.field private static final L:I = 0x14

.field private static final M:I = 0x100

.field private static final N:I = 0x258

.field private static final O:Z = false

.field private static final P:Landroid/view/animation/Interpolator;

.field private static final y:Ljava/lang/String;

.field public static final z:I = -0x1


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private d:[F

.field private e:[F

.field private f:[F

.field private g:[F

.field private h:[I

.field private i:[I

.field private j:[I

.field private k:I

.field private l:Landroid/view/VelocityTracker;

.field private final m:F

.field private n:F

.field private o:I

.field private final p:I

.field private q:I

.field private final r:Landroid/widget/OverScroller;

.field private final s:Landroidx/customview/widget/d$d;

.field private t:Landroid/view/View;

.field private u:Z

.field private final v:Landroid/view/ViewGroup;

.field private w:Landroid/view/animation/Interpolator;

.field private final x:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "ViewDragHelper"

    sput-object v0, Landroidx/customview/widget/d;->y:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/customview/widget/d$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/customview/widget/d;->P:Landroid/view/animation/Interpolator;

    .line 8
    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroidx/customview/widget/d$d;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/customview/widget/d;->c:I

    .line 7
    new-instance v0, Landroidx/customview/widget/d$b;

    .line 9
    invoke-direct {v0, p0}, Landroidx/customview/widget/d$b;-><init>(Landroidx/customview/widget/d;)V

    .line 12
    iput-object v0, p0, Landroidx/customview/widget/d;->x:Ljava/lang/Runnable;

    .line 14
    const-string v0, "Parent view may not be null"

    .line 16
    invoke-static {p2, v0}, Landroidx/customview/widget/d;->R(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "Callback may not be null"

    .line 21
    invoke-static {p3, v0}, Landroidx/customview/widget/d;->R(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    iput-object p2, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 26
    iput-object p3, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 28
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    move-result-object p3

    .line 36
    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 39
    move-result-object p3

    .line 40
    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    .line 42
    const/high16 v0, 0x41a00000    # 20.0f

    .line 44
    mul-float/2addr p3, v0

    .line 45
    const/high16 v0, 0x3f000000    # 0.5f

    .line 47
    add-float/2addr p3, v0

    .line 48
    float-to-int p3, p3

    .line 49
    iput p3, p0, Landroidx/customview/widget/d;->p:I

    .line 51
    iput p3, p0, Landroidx/customview/widget/d;->o:I

    .line 53
    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 56
    move-result p3

    .line 57
    iput p3, p0, Landroidx/customview/widget/d;->b:I

    .line 59
    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 62
    move-result p3

    .line 63
    int-to-float p3, p3

    .line 64
    iput p3, p0, Landroidx/customview/widget/d;->m:F

    .line 66
    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    .line 69
    move-result p2

    .line 70
    int-to-float p2, p2

    .line 71
    iput p2, p0, Landroidx/customview/widget/d;->n:F

    .line 73
    sget-object p2, Landroidx/customview/widget/d;->P:Landroid/view/animation/Interpolator;

    .line 75
    iput-object p2, p0, Landroidx/customview/widget/d;->w:Landroid/view/animation/Interpolator;

    .line 77
    new-instance p2, Landroidx/customview/widget/d$c;

    .line 79
    invoke-direct {p2, p0}, Landroidx/customview/widget/d$c;-><init>(Landroidx/customview/widget/d;)V

    .line 82
    new-instance p3, Landroid/widget/OverScroller;

    .line 84
    invoke-direct {p3, p1, p2}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 87
    iput-object p3, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 89
    return-void
.end method

.method private E(II)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/customview/widget/d;->o:I

    .line 9
    add-int/2addr v0, v1

    .line 10
    if-ge p1, v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v1, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 20
    move-result v1

    .line 21
    iget v2, p0, Landroidx/customview/widget/d;->o:I

    .line 23
    add-int/2addr v1, v2

    .line 24
    if-ge p2, v1, :cond_1

    .line 26
    or-int/lit8 v0, v0, 0x4

    .line 28
    :cond_1
    iget-object v1, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 30
    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    .line 33
    move-result v1

    .line 34
    iget v2, p0, Landroidx/customview/widget/d;->o:I

    .line 36
    sub-int/2addr v1, v2

    .line 37
    if-le p1, v1, :cond_2

    .line 39
    or-int/lit8 v0, v0, 0x2

    .line 41
    :cond_2
    iget-object p1, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 46
    move-result p1

    .line 47
    iget v1, p0, Landroidx/customview/widget/d;->o:I

    .line 49
    sub-int/2addr p1, v1

    .line 50
    if-le p2, p1, :cond_3

    .line 52
    or-int/lit8 p1, v0, 0x8

    .line 54
    return p1

    .line 55
    :cond_3
    return v0
.end method

.method private M(I)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/customview/widget/d;->L(I)Z

    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x1

    .line 10
    return p1
.end method

.method private P()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 3
    const/16 v1, 0x3e8

    .line 5
    iget v2, p0, Landroidx/customview/widget/d;->m:F

    .line 7
    invoke-virtual {v0, v1, v2}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 10
    iget-object v0, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 12
    iget v1, p0, Landroidx/customview/widget/d;->c:I

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 17
    move-result v0

    .line 18
    iget v1, p0, Landroidx/customview/widget/d;->n:F

    .line 20
    iget v2, p0, Landroidx/customview/widget/d;->m:F

    .line 22
    invoke-direct {p0, v0, v1, v2}, Landroidx/customview/widget/d;->j(FFF)F

    .line 25
    move-result v0

    .line 26
    iget-object v1, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 28
    iget v2, p0, Landroidx/customview/widget/d;->c:I

    .line 30
    invoke-virtual {v1, v2}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 33
    move-result v1

    .line 34
    iget v2, p0, Landroidx/customview/widget/d;->n:F

    .line 36
    iget v3, p0, Landroidx/customview/widget/d;->m:F

    .line 38
    invoke-direct {p0, v1, v2, v3}, Landroidx/customview/widget/d;->j(FFF)F

    .line 41
    move-result v1

    .line 42
    invoke-direct {p0, v0, v1}, Landroidx/customview/widget/d;->s(FF)V

    .line 45
    return-void
.end method

.method private Q(FFI)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/customview/widget/d;->f(FFII)Z

    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {p0, p2, p1, p3, v1}, Landroidx/customview/widget/d;->f(FFII)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    or-int/lit8 v0, v0, 0x4

    .line 15
    :cond_0
    const/4 v1, 0x2

    .line 16
    invoke-direct {p0, p1, p2, p3, v1}, Landroidx/customview/widget/d;->f(FFII)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    or-int/lit8 v0, v0, 0x2

    .line 24
    :cond_1
    const/16 v1, 0x8

    .line 26
    invoke-direct {p0, p2, p1, p3, v1}, Landroidx/customview/widget/d;->f(FFII)Z

    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_2

    .line 32
    or-int/lit8 v0, v0, 0x8

    .line 34
    :cond_2
    if-eqz v0, :cond_3

    .line 36
    iget-object p1, p0, Landroidx/customview/widget/d;->i:[I

    .line 38
    aget p2, p1, p3

    .line 40
    or-int/2addr p2, v0

    .line 41
    aput p2, p1, p3

    .line 43
    iget-object p1, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 45
    invoke-virtual {p1, v0, p3}, Landroidx/customview/widget/d$d;->f(II)V

    .line 48
    :cond_3
    return-void
.end method

.method private static R(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 6
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 9
    throw p0
.end method

.method private S(FFI)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/customview/widget/d;->v(I)V

    .line 4
    iget-object v0, p0, Landroidx/customview/widget/d;->d:[F

    .line 6
    iget-object v1, p0, Landroidx/customview/widget/d;->f:[F

    .line 8
    aput p1, v1, p3

    .line 10
    aput p1, v0, p3

    .line 12
    iget-object v0, p0, Landroidx/customview/widget/d;->e:[F

    .line 14
    iget-object v1, p0, Landroidx/customview/widget/d;->g:[F

    .line 16
    aput p2, v1, p3

    .line 18
    aput p2, v0, p3

    .line 20
    iget-object v0, p0, Landroidx/customview/widget/d;->h:[I

    .line 22
    float-to-int p1, p1

    .line 23
    float-to-int p2, p2

    .line 24
    invoke-direct {p0, p1, p2}, Landroidx/customview/widget/d;->E(II)I

    .line 27
    move-result p1

    .line 28
    aput p1, v0, p3

    .line 30
    iget p1, p0, Landroidx/customview/widget/d;->k:I

    .line 32
    const/4 p2, 0x1

    .line 33
    shl-int/2addr p2, p3

    .line 34
    or-int/2addr p1, p2

    .line 35
    iput p1, p0, Landroidx/customview/widget/d;->k:I

    .line 37
    return-void
.end method

.method private T(Landroid/view/MotionEvent;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 8
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 11
    move-result v2

    .line 12
    invoke-direct {p0, v2}, Landroidx/customview/widget/d;->M(I)Z

    .line 15
    move-result v3

    .line 16
    if-nez v3, :cond_0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    .line 22
    move-result v3

    .line 23
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    .line 26
    move-result v4

    .line 27
    iget-object v5, p0, Landroidx/customview/widget/d;->f:[F

    .line 29
    aput v3, v5, v2

    .line 31
    iget-object v3, p0, Landroidx/customview/widget/d;->g:[F

    .line 33
    aput v4, v3, v2

    .line 35
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-void
.end method

.method static synthetic b(Landroidx/customview/widget/d;)Landroid/view/animation/Interpolator;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/customview/widget/d;->w:Landroid/view/animation/Interpolator;

    .line 3
    return-object p0
.end method

.method private f(FFII)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 4
    move-result p1

    .line 5
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 8
    move-result p2

    .line 9
    iget-object v0, p0, Landroidx/customview/widget/d;->h:[I

    .line 11
    aget v0, v0, p3

    .line 13
    and-int/2addr v0, p4

    .line 14
    if-ne v0, p4, :cond_2

    .line 16
    iget v0, p0, Landroidx/customview/widget/d;->q:I

    .line 18
    and-int/2addr v0, p4

    .line 19
    if-eqz v0, :cond_2

    .line 21
    iget-object v0, p0, Landroidx/customview/widget/d;->j:[I

    .line 23
    aget v0, v0, p3

    .line 25
    and-int/2addr v0, p4

    .line 26
    if-eq v0, p4, :cond_2

    .line 28
    iget-object v0, p0, Landroidx/customview/widget/d;->i:[I

    .line 30
    aget v0, v0, p3

    .line 32
    and-int/2addr v0, p4

    .line 33
    if-eq v0, p4, :cond_2

    .line 35
    iget v0, p0, Landroidx/customview/widget/d;->b:I

    .line 37
    int-to-float v0, v0

    .line 38
    cmpg-float v1, p1, v0

    .line 40
    if-gtz v1, :cond_0

    .line 42
    cmpg-float v0, p2, v0

    .line 44
    if-gtz v0, :cond_0

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/high16 v0, 0x3f000000    # 0.5f

    .line 49
    mul-float/2addr p2, v0

    .line 50
    cmpg-float p2, p1, p2

    .line 52
    if-gez p2, :cond_1

    .line 54
    iget-object p2, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 56
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    :cond_1
    iget-object p2, p0, Landroidx/customview/widget/d;->i:[I

    .line 61
    aget p2, p2, p3

    .line 63
    and-int/2addr p2, p4

    .line 64
    if-nez p2, :cond_2

    .line 66
    iget p2, p0, Landroidx/customview/widget/d;->b:I

    .line 68
    int-to-float p2, p2

    .line 69
    cmpl-float p1, p1, p2

    .line 71
    if-lez p1, :cond_2

    .line 73
    const/4 p1, 0x1

    .line 74
    return p1

    .line 75
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 76
    return p1
.end method

.method private i(Landroid/view/View;FF)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 7
    invoke-virtual {v1, p1}, Landroidx/customview/widget/d$d;->d(Landroid/view/View;)I

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-lez v1, :cond_1

    .line 14
    move v1, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move v1, v0

    .line 17
    :goto_0
    iget-object v3, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 19
    invoke-virtual {v3, p1}, Landroidx/customview/widget/d$d;->e(Landroid/view/View;)I

    .line 22
    move-result p1

    .line 23
    if-lez p1, :cond_2

    .line 25
    move p1, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    move p1, v0

    .line 28
    :goto_1
    if-eqz v1, :cond_4

    .line 30
    if-eqz p1, :cond_4

    .line 32
    mul-float/2addr p2, p2

    .line 33
    mul-float/2addr p3, p3

    .line 34
    add-float/2addr p3, p2

    .line 35
    iget p1, p0, Landroidx/customview/widget/d;->b:I

    .line 37
    mul-int/2addr p1, p1

    .line 38
    int-to-float p1, p1

    .line 39
    cmpl-float p1, p3, p1

    .line 41
    if-lez p1, :cond_3

    .line 43
    return v2

    .line 44
    :cond_3
    return v0

    .line 45
    :cond_4
    if-eqz v1, :cond_6

    .line 47
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 50
    move-result p1

    .line 51
    iget p2, p0, Landroidx/customview/widget/d;->b:I

    .line 53
    int-to-float p2, p2

    .line 54
    cmpl-float p1, p1, p2

    .line 56
    if-lez p1, :cond_5

    .line 58
    return v2

    .line 59
    :cond_5
    return v0

    .line 60
    :cond_6
    if-eqz p1, :cond_7

    .line 62
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 65
    move-result p1

    .line 66
    iget p2, p0, Landroidx/customview/widget/d;->b:I

    .line 68
    int-to-float p2, p2

    .line 69
    cmpl-float p1, p1, p2

    .line 71
    if-lez p1, :cond_7

    .line 73
    return v2

    .line 74
    :cond_7
    return v0
.end method

.method private j(FFF)F
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 4
    move-result v0

    .line 5
    cmpg-float p2, v0, p2

    .line 7
    const/4 v1, 0x0

    .line 8
    if-gez p2, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    cmpl-float p2, v0, p3

    .line 13
    if-lez p2, :cond_2

    .line 15
    cmpl-float p1, p1, v1

    .line 17
    if-lez p1, :cond_1

    .line 19
    return p3

    .line 20
    :cond_1
    neg-float p1, p3

    .line 21
    :cond_2
    return p1
.end method

.method private k(III)I
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 4
    move-result v0

    .line 5
    if-ge v0, p2, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    if-le v0, p3, :cond_2

    .line 11
    if-lez p1, :cond_1

    .line 13
    return p3

    .line 14
    :cond_1
    neg-int p1, p3

    .line 15
    :cond_2
    return p1
.end method

.method private l()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->d:[F

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 10
    iget-object v0, p0, Landroidx/customview/widget/d;->e:[F

    .line 12
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 15
    iget-object v0, p0, Landroidx/customview/widget/d;->f:[F

    .line 17
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 20
    iget-object v0, p0, Landroidx/customview/widget/d;->g:[F

    .line 22
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 25
    iget-object v0, p0, Landroidx/customview/widget/d;->h:[I

    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 31
    iget-object v0, p0, Landroidx/customview/widget/d;->i:[I

    .line 33
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 36
    iget-object v0, p0, Landroidx/customview/widget/d;->j:[I

    .line 38
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 41
    iput v1, p0, Landroidx/customview/widget/d;->k:I

    .line 43
    return-void
.end method

.method private m(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->d:[F

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/customview/widget/d;->L(I)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/customview/widget/d;->d:[F

    .line 14
    const/4 v1, 0x0

    .line 15
    aput v1, v0, p1

    .line 17
    iget-object v0, p0, Landroidx/customview/widget/d;->e:[F

    .line 19
    aput v1, v0, p1

    .line 21
    iget-object v0, p0, Landroidx/customview/widget/d;->f:[F

    .line 23
    aput v1, v0, p1

    .line 25
    iget-object v0, p0, Landroidx/customview/widget/d;->g:[F

    .line 27
    aput v1, v0, p1

    .line 29
    iget-object v0, p0, Landroidx/customview/widget/d;->h:[I

    .line 31
    const/4 v1, 0x0

    .line 32
    aput v1, v0, p1

    .line 34
    iget-object v0, p0, Landroidx/customview/widget/d;->i:[I

    .line 36
    aput v1, v0, p1

    .line 38
    iget-object v0, p0, Landroidx/customview/widget/d;->j:[I

    .line 40
    aput v1, v0, p1

    .line 42
    iget v0, p0, Landroidx/customview/widget/d;->k:I

    .line 44
    const/4 v1, 0x1

    .line 45
    shl-int p1, v1, p1

    .line 47
    not-int p1, p1

    .line 48
    and-int/2addr p1, v0

    .line 49
    iput p1, p0, Landroidx/customview/widget/d;->k:I

    .line 51
    :cond_1
    :goto_0
    return-void
.end method

.method private n(III)I
    .locals 3

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object v0, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 10
    move-result v0

    .line 11
    div-int/lit8 v1, v0, 0x2

    .line 13
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 16
    move-result v2

    .line 17
    int-to-float v2, v2

    .line 18
    int-to-float v0, v0

    .line 19
    div-float/2addr v2, v0

    .line 20
    const/high16 v0, 0x3f800000    # 1.0f

    .line 22
    invoke-static {v0, v2}, Ljava/lang/Math;->min(FF)F

    .line 25
    move-result v2

    .line 26
    int-to-float v1, v1

    .line 27
    invoke-direct {p0, v2}, Landroidx/customview/widget/d;->t(F)F

    .line 30
    move-result v2

    .line 31
    mul-float/2addr v2, v1

    .line 32
    add-float/2addr v2, v1

    .line 33
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 36
    move-result p2

    .line 37
    if-lez p2, :cond_1

    .line 39
    int-to-float p1, p2

    .line 40
    div-float/2addr v2, p1

    .line 41
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 44
    move-result p1

    .line 45
    const/high16 p2, 0x447a0000    # 1000.0f

    .line 47
    mul-float/2addr p1, p2

    .line 48
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 51
    move-result p1

    .line 52
    mul-int/lit8 p1, p1, 0x4

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 58
    move-result p1

    .line 59
    int-to-float p1, p1

    .line 60
    int-to-float p2, p3

    .line 61
    div-float/2addr p1, p2

    .line 62
    add-float/2addr p1, v0

    .line 63
    const/high16 p2, 0x43800000    # 256.0f

    .line 65
    mul-float/2addr p1, p2

    .line 66
    float-to-int p1, p1

    .line 67
    :goto_0
    const/16 p2, 0x258

    .line 69
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 72
    move-result p1

    .line 73
    return p1
.end method

.method private o(Landroid/view/View;IIII)I
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/d;->n:F

    .line 3
    float-to-int v0, v0

    .line 4
    iget v1, p0, Landroidx/customview/widget/d;->m:F

    .line 6
    float-to-int v1, v1

    .line 7
    invoke-direct {p0, p4, v0, v1}, Landroidx/customview/widget/d;->k(III)I

    .line 10
    move-result p4

    .line 11
    iget v0, p0, Landroidx/customview/widget/d;->n:F

    .line 13
    float-to-int v0, v0

    .line 14
    iget v1, p0, Landroidx/customview/widget/d;->m:F

    .line 16
    float-to-int v1, v1

    .line 17
    invoke-direct {p0, p5, v0, v1}, Landroidx/customview/widget/d;->k(III)I

    .line 20
    move-result p5

    .line 21
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 24
    move-result v0

    .line 25
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 28
    move-result v1

    .line 29
    invoke-static {p4}, Ljava/lang/Math;->abs(I)I

    .line 32
    move-result v2

    .line 33
    invoke-static {p5}, Ljava/lang/Math;->abs(I)I

    .line 36
    move-result v3

    .line 37
    add-int v4, v2, v3

    .line 39
    add-int v5, v0, v1

    .line 41
    if-eqz p4, :cond_0

    .line 43
    int-to-float v0, v2

    .line 44
    int-to-float v2, v4

    .line 45
    :goto_0
    div-float/2addr v0, v2

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    int-to-float v0, v0

    .line 48
    int-to-float v2, v5

    .line 49
    goto :goto_0

    .line 50
    :goto_1
    if-eqz p5, :cond_1

    .line 52
    int-to-float v1, v3

    .line 53
    int-to-float v2, v4

    .line 54
    :goto_2
    div-float/2addr v1, v2

    .line 55
    goto :goto_3

    .line 56
    :cond_1
    int-to-float v1, v1

    .line 57
    int-to-float v2, v5

    .line 58
    goto :goto_2

    .line 59
    :goto_3
    iget-object v2, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 61
    invoke-virtual {v2, p1}, Landroidx/customview/widget/d$d;->d(Landroid/view/View;)I

    .line 64
    move-result v2

    .line 65
    invoke-direct {p0, p2, p4, v2}, Landroidx/customview/widget/d;->n(III)I

    .line 68
    move-result p2

    .line 69
    iget-object p4, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 71
    invoke-virtual {p4, p1}, Landroidx/customview/widget/d$d;->e(Landroid/view/View;)I

    .line 74
    move-result p1

    .line 75
    invoke-direct {p0, p3, p5, p1}, Landroidx/customview/widget/d;->n(III)I

    .line 78
    move-result p1

    .line 79
    int-to-float p2, p2

    .line 80
    mul-float/2addr p2, v0

    .line 81
    int-to-float p1, p1

    .line 82
    mul-float/2addr p1, v1

    .line 83
    add-float/2addr p1, p2

    .line 84
    float-to-int p1, p1

    .line 85
    return p1
.end method

.method public static q(Landroid/view/ViewGroup;FLandroidx/customview/widget/d$d;)Landroidx/customview/widget/d;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0, p2}, Landroidx/customview/widget/d;->r(Landroid/view/ViewGroup;Landroidx/customview/widget/d$d;)Landroidx/customview/widget/d;

    .line 4
    move-result-object p0

    .line 5
    iget p2, p0, Landroidx/customview/widget/d;->b:I

    .line 7
    int-to-float p2, p2

    .line 8
    const/high16 v0, 0x3f800000    # 1.0f

    .line 10
    div-float/2addr v0, p1

    .line 11
    mul-float/2addr v0, p2

    .line 12
    float-to-int p1, v0

    .line 13
    iput p1, p0, Landroidx/customview/widget/d;->b:I

    .line 15
    return-object p0
.end method

.method public static r(Landroid/view/ViewGroup;Landroidx/customview/widget/d$d;)Landroidx/customview/widget/d;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/customview/widget/d;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p0, p1}, Landroidx/customview/widget/d;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroidx/customview/widget/d$d;)V

    .line 10
    return-object v0
.end method

.method private s(FF)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/customview/widget/d;->u:Z

    .line 4
    iget-object v1, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 6
    iget-object v2, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 8
    invoke-virtual {v1, v2, p1, p2}, Landroidx/customview/widget/d$d;->l(Landroid/view/View;FF)V

    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Landroidx/customview/widget/d;->u:Z

    .line 14
    iget p2, p0, Landroidx/customview/widget/d;->a:I

    .line 16
    if-ne p2, v0, :cond_0

    .line 18
    invoke-virtual {p0, p1}, Landroidx/customview/widget/d;->U(I)V

    .line 21
    :cond_0
    return-void
.end method

.method private t(F)F
    .locals 2

    .prologue
    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 3
    sub-float/2addr p1, v0

    .line 4
    const v0, 0x3ef1463b

    .line 7
    mul-float/2addr p1, v0

    .line 8
    float-to-double v0, p1

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 12
    move-result-wide v0

    .line 13
    double-to-float p1, v0

    .line 14
    return p1
.end method

.method private u(IIII)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 12
    move-result v1

    .line 13
    if-eqz p3, :cond_0

    .line 15
    iget-object v2, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 17
    iget-object v3, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 19
    invoke-virtual {v2, v3, p1, p3}, Landroidx/customview/widget/d$d;->a(Landroid/view/View;II)I

    .line 22
    move-result p1

    .line 23
    iget-object v2, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 25
    sub-int v3, p1, v0

    .line 27
    invoke-static {v2, v3}, Landroidx/core/view/y1;->j1(Landroid/view/View;I)V

    .line 30
    :cond_0
    move v6, p1

    .line 31
    if-eqz p4, :cond_1

    .line 33
    iget-object p1, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 35
    iget-object v2, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 37
    invoke-virtual {p1, v2, p2, p4}, Landroidx/customview/widget/d$d;->b(Landroid/view/View;II)I

    .line 40
    move-result p2

    .line 41
    iget-object p1, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 43
    sub-int v2, p2, v1

    .line 45
    invoke-static {p1, v2}, Landroidx/core/view/y1;->k1(Landroid/view/View;I)V

    .line 48
    :cond_1
    move v7, p2

    .line 49
    if-nez p3, :cond_3

    .line 51
    if-eqz p4, :cond_2

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    return-void

    .line 55
    :cond_3
    :goto_0
    sub-int v8, v6, v0

    .line 57
    sub-int v9, v7, v1

    .line 59
    iget-object v4, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 61
    iget-object v5, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 63
    invoke-virtual/range {v4 .. v9}, Landroidx/customview/widget/d$d;->k(Landroid/view/View;IIII)V

    .line 66
    return-void
.end method

.method private v(I)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->d:[F

    .line 3
    if-eqz v0, :cond_1

    .line 5
    array-length v1, v0

    .line 6
    if-gt v1, p1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    return-void

    .line 10
    :cond_1
    :goto_0
    add-int/lit8 p1, p1, 0x1

    .line 12
    new-array v1, p1, [F

    .line 14
    new-array v2, p1, [F

    .line 16
    new-array v3, p1, [F

    .line 18
    new-array v4, p1, [F

    .line 20
    new-array v5, p1, [I

    .line 22
    new-array v6, p1, [I

    .line 24
    new-array p1, p1, [I

    .line 26
    if-eqz v0, :cond_2

    .line 28
    array-length v7, v0

    .line 29
    const/4 v8, 0x0

    .line 30
    invoke-static {v0, v8, v1, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 33
    iget-object v0, p0, Landroidx/customview/widget/d;->e:[F

    .line 35
    array-length v7, v0

    .line 36
    invoke-static {v0, v8, v2, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 39
    iget-object v0, p0, Landroidx/customview/widget/d;->f:[F

    .line 41
    array-length v7, v0

    .line 42
    invoke-static {v0, v8, v3, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 45
    iget-object v0, p0, Landroidx/customview/widget/d;->g:[F

    .line 47
    array-length v7, v0

    .line 48
    invoke-static {v0, v8, v4, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 51
    iget-object v0, p0, Landroidx/customview/widget/d;->h:[I

    .line 53
    array-length v7, v0

    .line 54
    invoke-static {v0, v8, v5, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 57
    iget-object v0, p0, Landroidx/customview/widget/d;->i:[I

    .line 59
    array-length v7, v0

    .line 60
    invoke-static {v0, v8, v6, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 63
    iget-object v0, p0, Landroidx/customview/widget/d;->j:[I

    .line 65
    array-length v7, v0

    .line 66
    invoke-static {v0, v8, p1, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 69
    :cond_2
    iput-object v1, p0, Landroidx/customview/widget/d;->d:[F

    .line 71
    iput-object v2, p0, Landroidx/customview/widget/d;->e:[F

    .line 73
    iput-object v3, p0, Landroidx/customview/widget/d;->f:[F

    .line 75
    iput-object v4, p0, Landroidx/customview/widget/d;->g:[F

    .line 77
    iput-object v5, p0, Landroidx/customview/widget/d;->h:[I

    .line 79
    iput-object v6, p0, Landroidx/customview/widget/d;->i:[I

    .line 81
    iput-object p1, p0, Landroidx/customview/widget/d;->j:[I

    .line 83
    return-void
.end method

.method private y(IIII)Z
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 6
    move-result v2

    .line 7
    iget-object v0, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 12
    move-result v3

    .line 13
    sub-int v4, p1, v2

    .line 15
    sub-int v5, p2, v3

    .line 17
    if-nez v4, :cond_0

    .line 19
    if-nez v5, :cond_0

    .line 21
    iget-object p1, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 23
    invoke-virtual {p1}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 26
    const/4 p1, 0x0

    .line 27
    invoke-virtual {p0, p1}, Landroidx/customview/widget/d;->U(I)V

    .line 30
    return p1

    .line 31
    :cond_0
    move v7, v5

    .line 32
    iget-object v5, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 34
    move v8, p3

    .line 35
    move v9, p4

    .line 36
    move v6, v4

    .line 37
    move-object v4, p0

    .line 38
    invoke-direct/range {v4 .. v9}, Landroidx/customview/widget/d;->o(Landroid/view/View;IIII)I

    .line 41
    move-result p1

    .line 42
    move-object p2, v4

    .line 43
    move v4, v6

    .line 44
    sget-object p3, Landroidx/customview/widget/d;->P:Landroid/view/animation/Interpolator;

    .line 46
    iput-object p3, p2, Landroidx/customview/widget/d;->w:Landroid/view/animation/Interpolator;

    .line 48
    iget-object v1, p2, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 50
    move v6, p1

    .line 51
    move v5, v7

    .line 52
    invoke-virtual/range {v1 .. v6}, Landroid/widget/OverScroller;->startScroll(IIIII)V

    .line 55
    const/4 p1, 0x2

    .line 56
    invoke-virtual {p0, p1}, Landroidx/customview/widget/d;->U(I)V

    .line 59
    const/4 p1, 0x1

    .line 60
    return p1
.end method

.method private z(IIILandroid/view/animation/Interpolator;)Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 6
    move-result v2

    .line 7
    iget-object v0, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 12
    move-result v3

    .line 13
    sub-int v4, p1, v2

    .line 15
    sub-int v5, p2, v3

    .line 17
    if-nez v4, :cond_0

    .line 19
    if-nez v5, :cond_0

    .line 21
    iget-object p1, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 23
    invoke-virtual {p1}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 26
    const/4 p1, 0x0

    .line 27
    invoke-virtual {p0, p1}, Landroidx/customview/widget/d;->U(I)V

    .line 30
    return p1

    .line 31
    :cond_0
    if-eqz p4, :cond_1

    .line 33
    iput-object p4, p0, Landroidx/customview/widget/d;->w:Landroid/view/animation/Interpolator;

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    sget-object p1, Landroidx/customview/widget/d;->P:Landroid/view/animation/Interpolator;

    .line 38
    iput-object p1, p0, Landroidx/customview/widget/d;->w:Landroid/view/animation/Interpolator;

    .line 40
    :goto_0
    iget-object v1, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 42
    move v6, p3

    .line 43
    invoke-virtual/range {v1 .. v6}, Landroid/widget/OverScroller;->startScroll(IIIII)V

    .line 46
    const/4 p1, 0x2

    .line 47
    invoke-virtual {p0, p1}, Landroidx/customview/widget/d;->U(I)V

    .line 50
    const/4 p1, 0x1

    .line 51
    return p1
.end method


# virtual methods
.method public A()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/d;->c:I

    .line 3
    return v0
.end method

.method public B()Landroid/view/View;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 3
    return-object v0
.end method

.method public C()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/d;->p:I

    .line 3
    return v0
.end method

.method public D()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/d;->o:I

    .line 3
    return v0
.end method

.method public F()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/d;->n:F

    .line 3
    return v0
.end method

.method public G()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/d;->b:I

    .line 3
    return v0
.end method

.method public H()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/d;->a:I

    .line 3
    return v0
.end method

.method public I(II)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 3
    invoke-virtual {p0, v0, p1, p2}, Landroidx/customview/widget/d;->N(Landroid/view/View;II)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public J(I)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->h:[I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    array-length v0, v0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_2

    .line 11
    invoke-virtual {p0, p1, v2}, Landroidx/customview/widget/d;->K(II)Z

    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_1

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_2
    return v1
.end method

.method public K(II)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Landroidx/customview/widget/d;->L(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/customview/widget/d;->h:[I

    .line 9
    if-eqz v0, :cond_0

    .line 11
    aget p2, v0, p2

    .line 13
    and-int/2addr p1, p2

    .line 14
    if-eqz p1, :cond_0

    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public L(I)Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/d;->k:I

    .line 3
    const/4 v1, 0x1

    .line 4
    shl-int p1, v1, p1

    .line 6
    and-int/2addr p1, v0

    .line 7
    if-eqz p1, :cond_0

    .line 9
    return v1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public N(Landroid/view/View;II)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 8
    move-result v1

    .line 9
    if-lt p2, v1, :cond_1

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 14
    move-result v1

    .line 15
    if-ge p2, v1, :cond_1

    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 20
    move-result p2

    .line 21
    if-lt p3, p2, :cond_1

    .line 23
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 26
    move-result p1

    .line 27
    if-ge p3, p1, :cond_1

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_1
    return v0
.end method

.method public O(Landroid/view/MotionEvent;)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 8
    move-result v1

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-virtual {p0}, Landroidx/customview/widget/d;->d()V

    .line 14
    :cond_0
    iget-object v2, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 16
    if-nez v2, :cond_1

    .line 18
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 21
    move-result-object v2

    .line 22
    iput-object v2, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 24
    :cond_1
    iget-object v2, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 26
    invoke-virtual {v2, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 29
    const/4 v2, 0x0

    .line 30
    if-eqz v0, :cond_15

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eq v0, v3, :cond_13

    .line 35
    const/4 v4, 0x2

    .line 36
    const/4 v5, -0x1

    .line 37
    if-eq v0, v4, :cond_b

    .line 39
    const/4 v4, 0x3

    .line 40
    if-eq v0, v4, :cond_9

    .line 42
    const/4 v4, 0x5

    .line 43
    if-eq v0, v4, :cond_7

    .line 45
    const/4 v4, 0x6

    .line 46
    if-eq v0, v4, :cond_2

    .line 48
    goto/16 :goto_6

    .line 50
    :cond_2
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 53
    move-result v0

    .line 54
    iget v1, p0, Landroidx/customview/widget/d;->a:I

    .line 56
    if-ne v1, v3, :cond_6

    .line 58
    iget v1, p0, Landroidx/customview/widget/d;->c:I

    .line 60
    if-ne v0, v1, :cond_6

    .line 62
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 65
    move-result v1

    .line 66
    :goto_0
    if-ge v2, v1, :cond_5

    .line 68
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 71
    move-result v3

    .line 72
    iget v4, p0, Landroidx/customview/widget/d;->c:I

    .line 74
    if-ne v3, v4, :cond_3

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getX(I)F

    .line 80
    move-result v4

    .line 81
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getY(I)F

    .line 84
    move-result v6

    .line 85
    float-to-int v4, v4

    .line 86
    float-to-int v6, v6

    .line 87
    invoke-virtual {p0, v4, v6}, Landroidx/customview/widget/d;->w(II)Landroid/view/View;

    .line 90
    move-result-object v4

    .line 91
    iget-object v6, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 93
    if-ne v4, v6, :cond_4

    .line 95
    invoke-virtual {p0, v6, v3}, Landroidx/customview/widget/d;->c0(Landroid/view/View;I)Z

    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_4

    .line 101
    iget p1, p0, Landroidx/customview/widget/d;->c:I

    .line 103
    goto :goto_2

    .line 104
    :cond_4
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 106
    goto :goto_0

    .line 107
    :cond_5
    move p1, v5

    .line 108
    :goto_2
    if-ne p1, v5, :cond_6

    .line 110
    invoke-direct {p0}, Landroidx/customview/widget/d;->P()V

    .line 113
    :cond_6
    invoke-direct {p0, v0}, Landroidx/customview/widget/d;->m(I)V

    .line 116
    return-void

    .line 117
    :cond_7
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 120
    move-result v0

    .line 121
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    .line 124
    move-result v2

    .line 125
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    .line 128
    move-result p1

    .line 129
    invoke-direct {p0, v2, p1, v0}, Landroidx/customview/widget/d;->S(FFI)V

    .line 132
    iget v1, p0, Landroidx/customview/widget/d;->a:I

    .line 134
    if-nez v1, :cond_8

    .line 136
    float-to-int v1, v2

    .line 137
    float-to-int p1, p1

    .line 138
    invoke-virtual {p0, v1, p1}, Landroidx/customview/widget/d;->w(II)Landroid/view/View;

    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p0, p1, v0}, Landroidx/customview/widget/d;->c0(Landroid/view/View;I)Z

    .line 145
    iget-object p1, p0, Landroidx/customview/widget/d;->h:[I

    .line 147
    aget p1, p1, v0

    .line 149
    iget v1, p0, Landroidx/customview/widget/d;->q:I

    .line 151
    and-int/2addr p1, v1

    .line 152
    if-eqz p1, :cond_16

    .line 154
    iget-object v1, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 156
    invoke-virtual {v1, p1, v0}, Landroidx/customview/widget/d$d;->h(II)V

    .line 159
    return-void

    .line 160
    :cond_8
    float-to-int v1, v2

    .line 161
    float-to-int p1, p1

    .line 162
    invoke-virtual {p0, v1, p1}, Landroidx/customview/widget/d;->I(II)Z

    .line 165
    move-result p1

    .line 166
    if-eqz p1, :cond_16

    .line 168
    iget-object p1, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 170
    invoke-virtual {p0, p1, v0}, Landroidx/customview/widget/d;->c0(Landroid/view/View;I)Z

    .line 173
    return-void

    .line 174
    :cond_9
    iget p1, p0, Landroidx/customview/widget/d;->a:I

    .line 176
    if-ne p1, v3, :cond_a

    .line 178
    const/4 p1, 0x0

    .line 179
    invoke-direct {p0, p1, p1}, Landroidx/customview/widget/d;->s(FF)V

    .line 182
    :cond_a
    invoke-virtual {p0}, Landroidx/customview/widget/d;->d()V

    .line 185
    return-void

    .line 186
    :cond_b
    iget v0, p0, Landroidx/customview/widget/d;->a:I

    .line 188
    if-ne v0, v3, :cond_e

    .line 190
    iget v0, p0, Landroidx/customview/widget/d;->c:I

    .line 192
    invoke-direct {p0, v0}, Landroidx/customview/widget/d;->M(I)Z

    .line 195
    move-result v0

    .line 196
    if-nez v0, :cond_c

    .line 198
    goto/16 :goto_6

    .line 200
    :cond_c
    iget v0, p0, Landroidx/customview/widget/d;->c:I

    .line 202
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 205
    move-result v0

    .line 206
    if-ne v0, v5, :cond_d

    .line 208
    goto/16 :goto_6

    .line 210
    :cond_d
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 213
    move-result v1

    .line 214
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 217
    move-result v0

    .line 218
    iget-object v2, p0, Landroidx/customview/widget/d;->f:[F

    .line 220
    iget v3, p0, Landroidx/customview/widget/d;->c:I

    .line 222
    aget v2, v2, v3

    .line 224
    sub-float/2addr v1, v2

    .line 225
    float-to-int v1, v1

    .line 226
    iget-object v2, p0, Landroidx/customview/widget/d;->g:[F

    .line 228
    aget v2, v2, v3

    .line 230
    sub-float/2addr v0, v2

    .line 231
    float-to-int v0, v0

    .line 232
    iget-object v2, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 234
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 237
    move-result v2

    .line 238
    add-int/2addr v2, v1

    .line 239
    iget-object v3, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 241
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 244
    move-result v3

    .line 245
    add-int/2addr v3, v0

    .line 246
    invoke-direct {p0, v2, v3, v1, v0}, Landroidx/customview/widget/d;->u(IIII)V

    .line 249
    goto :goto_5

    .line 250
    :cond_e
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 253
    move-result v0

    .line 254
    :goto_3
    if-ge v2, v0, :cond_12

    .line 256
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 259
    move-result v1

    .line 260
    invoke-direct {p0, v1}, Landroidx/customview/widget/d;->M(I)Z

    .line 263
    move-result v4

    .line 264
    if-nez v4, :cond_f

    .line 266
    goto :goto_4

    .line 267
    :cond_f
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getX(I)F

    .line 270
    move-result v4

    .line 271
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getY(I)F

    .line 274
    move-result v5

    .line 275
    iget-object v6, p0, Landroidx/customview/widget/d;->d:[F

    .line 277
    aget v6, v6, v1

    .line 279
    sub-float v6, v4, v6

    .line 281
    iget-object v7, p0, Landroidx/customview/widget/d;->e:[F

    .line 283
    aget v7, v7, v1

    .line 285
    sub-float v7, v5, v7

    .line 287
    invoke-direct {p0, v6, v7, v1}, Landroidx/customview/widget/d;->Q(FFI)V

    .line 290
    iget v8, p0, Landroidx/customview/widget/d;->a:I

    .line 292
    if-ne v8, v3, :cond_10

    .line 294
    goto :goto_5

    .line 295
    :cond_10
    float-to-int v4, v4

    .line 296
    float-to-int v5, v5

    .line 297
    invoke-virtual {p0, v4, v5}, Landroidx/customview/widget/d;->w(II)Landroid/view/View;

    .line 300
    move-result-object v4

    .line 301
    invoke-direct {p0, v4, v6, v7}, Landroidx/customview/widget/d;->i(Landroid/view/View;FF)Z

    .line 304
    move-result v5

    .line 305
    if-eqz v5, :cond_11

    .line 307
    invoke-virtual {p0, v4, v1}, Landroidx/customview/widget/d;->c0(Landroid/view/View;I)Z

    .line 310
    move-result v1

    .line 311
    if-eqz v1, :cond_11

    .line 313
    goto :goto_5

    .line 314
    :cond_11
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 316
    goto :goto_3

    .line 317
    :cond_12
    :goto_5
    invoke-direct {p0, p1}, Landroidx/customview/widget/d;->T(Landroid/view/MotionEvent;)V

    .line 320
    return-void

    .line 321
    :cond_13
    iget p1, p0, Landroidx/customview/widget/d;->a:I

    .line 323
    if-ne p1, v3, :cond_14

    .line 325
    invoke-direct {p0}, Landroidx/customview/widget/d;->P()V

    .line 328
    :cond_14
    invoke-virtual {p0}, Landroidx/customview/widget/d;->d()V

    .line 331
    return-void

    .line 332
    :cond_15
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 335
    move-result v0

    .line 336
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 339
    move-result v1

    .line 340
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 343
    move-result p1

    .line 344
    float-to-int v2, v0

    .line 345
    float-to-int v3, v1

    .line 346
    invoke-virtual {p0, v2, v3}, Landroidx/customview/widget/d;->w(II)Landroid/view/View;

    .line 349
    move-result-object v2

    .line 350
    invoke-direct {p0, v0, v1, p1}, Landroidx/customview/widget/d;->S(FFI)V

    .line 353
    invoke-virtual {p0, v2, p1}, Landroidx/customview/widget/d;->c0(Landroid/view/View;I)Z

    .line 356
    iget-object v0, p0, Landroidx/customview/widget/d;->h:[I

    .line 358
    aget v0, v0, p1

    .line 360
    iget v1, p0, Landroidx/customview/widget/d;->q:I

    .line 362
    and-int/2addr v0, v1

    .line 363
    if-eqz v0, :cond_16

    .line 365
    iget-object v1, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 367
    invoke-virtual {v1, v0, p1}, Landroidx/customview/widget/d$d;->h(II)V

    .line 370
    :cond_16
    :goto_6
    return-void
.end method

.method U(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 3
    iget-object v1, p0, Landroidx/customview/widget/d;->x:Ljava/lang/Runnable;

    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 8
    iget v0, p0, Landroidx/customview/widget/d;->a:I

    .line 10
    if-eq v0, p1, :cond_0

    .line 12
    iput p1, p0, Landroidx/customview/widget/d;->a:I

    .line 14
    iget-object v0, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 16
    invoke-virtual {v0, p1}, Landroidx/customview/widget/d$d;->j(I)V

    .line 19
    iget p1, p0, Landroidx/customview/widget/d;->a:I

    .line 21
    if-nez p1, :cond_0

    .line 23
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 26
    :cond_0
    return-void
.end method

.method public V(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation

        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Landroidx/customview/widget/d;->o:I

    .line 3
    return-void
.end method

.method public W(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/customview/widget/d;->q:I

    .line 3
    return-void
.end method

.method public X(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/customview/widget/d;->n:F

    .line 3
    return-void
.end method

.method public Y(II)Z
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/customview/widget/d;->u:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 7
    iget v1, p0, Landroidx/customview/widget/d;->c:I

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 12
    move-result v0

    .line 13
    float-to-int v0, v0

    .line 14
    iget-object v1, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 16
    iget v2, p0, Landroidx/customview/widget/d;->c:I

    .line 18
    invoke-virtual {v1, v2}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 21
    move-result v1

    .line 22
    float-to-int v1, v1

    .line 23
    invoke-direct {p0, p1, p2, v0, v1}, Landroidx/customview/widget/d;->y(IIII)Z

    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    const-string p2, "Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased"

    .line 32
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    throw p1
.end method

.method public Z(Landroid/view/MotionEvent;)Z
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 8
    move-result v2

    .line 9
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 12
    move-result v3

    .line 13
    if-nez v2, :cond_0

    .line 15
    invoke-virtual {v0}, Landroidx/customview/widget/d;->d()V

    .line 18
    :cond_0
    iget-object v4, v0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 20
    if-nez v4, :cond_1

    .line 22
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 25
    move-result-object v4

    .line 26
    iput-object v4, v0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 28
    :cond_1
    iget-object v4, v0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 30
    invoke-virtual {v4, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v6, 0x2

    .line 35
    if-eqz v2, :cond_e

    .line 37
    if-eq v2, v4, :cond_d

    .line 39
    if-eq v2, v6, :cond_5

    .line 41
    const/4 v7, 0x3

    .line 42
    if-eq v2, v7, :cond_d

    .line 44
    const/4 v7, 0x5

    .line 45
    if-eq v2, v7, :cond_3

    .line 47
    const/4 v6, 0x6

    .line 48
    if-eq v2, v6, :cond_2

    .line 50
    goto/16 :goto_3

    .line 52
    :cond_2
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 55
    move-result v1

    .line 56
    invoke-direct {v0, v1}, Landroidx/customview/widget/d;->m(I)V

    .line 59
    goto/16 :goto_3

    .line 61
    :cond_3
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 64
    move-result v2

    .line 65
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getX(I)F

    .line 68
    move-result v7

    .line 69
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getY(I)F

    .line 72
    move-result v1

    .line 73
    invoke-direct {v0, v7, v1, v2}, Landroidx/customview/widget/d;->S(FFI)V

    .line 76
    iget v3, v0, Landroidx/customview/widget/d;->a:I

    .line 78
    if-nez v3, :cond_4

    .line 80
    iget-object v1, v0, Landroidx/customview/widget/d;->h:[I

    .line 82
    aget v1, v1, v2

    .line 84
    iget v3, v0, Landroidx/customview/widget/d;->q:I

    .line 86
    and-int/2addr v1, v3

    .line 87
    if-eqz v1, :cond_10

    .line 89
    iget-object v3, v0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 91
    invoke-virtual {v3, v1, v2}, Landroidx/customview/widget/d$d;->h(II)V

    .line 94
    goto/16 :goto_3

    .line 96
    :cond_4
    if-ne v3, v6, :cond_10

    .line 98
    float-to-int v3, v7

    .line 99
    float-to-int v1, v1

    .line 100
    invoke-virtual {v0, v3, v1}, Landroidx/customview/widget/d;->w(II)Landroid/view/View;

    .line 103
    move-result-object v1

    .line 104
    iget-object v3, v0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 106
    if-ne v1, v3, :cond_10

    .line 108
    invoke-virtual {v0, v1, v2}, Landroidx/customview/widget/d;->c0(Landroid/view/View;I)Z

    .line 111
    goto/16 :goto_3

    .line 113
    :cond_5
    iget-object v2, v0, Landroidx/customview/widget/d;->d:[F

    .line 115
    if-eqz v2, :cond_10

    .line 117
    iget-object v2, v0, Landroidx/customview/widget/d;->e:[F

    .line 119
    if-nez v2, :cond_6

    .line 121
    goto/16 :goto_3

    .line 123
    :cond_6
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 126
    move-result v2

    .line 127
    const/4 v3, 0x0

    .line 128
    :goto_0
    if-ge v3, v2, :cond_c

    .line 130
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 133
    move-result v6

    .line 134
    invoke-direct {v0, v6}, Landroidx/customview/widget/d;->M(I)Z

    .line 137
    move-result v7

    .line 138
    if-nez v7, :cond_7

    .line 140
    goto :goto_1

    .line 141
    :cond_7
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getX(I)F

    .line 144
    move-result v7

    .line 145
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getY(I)F

    .line 148
    move-result v8

    .line 149
    iget-object v9, v0, Landroidx/customview/widget/d;->d:[F

    .line 151
    aget v9, v9, v6

    .line 153
    sub-float v9, v7, v9

    .line 155
    iget-object v10, v0, Landroidx/customview/widget/d;->e:[F

    .line 157
    aget v10, v10, v6

    .line 159
    sub-float v10, v8, v10

    .line 161
    float-to-int v7, v7

    .line 162
    float-to-int v8, v8

    .line 163
    invoke-virtual {v0, v7, v8}, Landroidx/customview/widget/d;->w(II)Landroid/view/View;

    .line 166
    move-result-object v7

    .line 167
    invoke-direct {v0, v7, v9, v10}, Landroidx/customview/widget/d;->i(Landroid/view/View;FF)Z

    .line 170
    move-result v8

    .line 171
    if-eqz v8, :cond_9

    .line 173
    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    .line 176
    move-result v11

    .line 177
    float-to-int v12, v9

    .line 178
    add-int v13, v11, v12

    .line 180
    iget-object v14, v0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 182
    invoke-virtual {v14, v7, v13, v12}, Landroidx/customview/widget/d$d;->a(Landroid/view/View;II)I

    .line 185
    move-result v12

    .line 186
    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    .line 189
    move-result v13

    .line 190
    float-to-int v14, v10

    .line 191
    add-int v15, v13, v14

    .line 193
    iget-object v5, v0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 195
    invoke-virtual {v5, v7, v15, v14}, Landroidx/customview/widget/d$d;->b(Landroid/view/View;II)I

    .line 198
    move-result v5

    .line 199
    iget-object v14, v0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 201
    invoke-virtual {v14, v7}, Landroidx/customview/widget/d$d;->d(Landroid/view/View;)I

    .line 204
    move-result v14

    .line 205
    iget-object v15, v0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 207
    invoke-virtual {v15, v7}, Landroidx/customview/widget/d$d;->e(Landroid/view/View;)I

    .line 210
    move-result v15

    .line 211
    if-eqz v14, :cond_8

    .line 213
    if-lez v14, :cond_9

    .line 215
    if-ne v12, v11, :cond_9

    .line 217
    :cond_8
    if-eqz v15, :cond_c

    .line 219
    if-lez v15, :cond_9

    .line 221
    if-ne v5, v13, :cond_9

    .line 223
    goto :goto_2

    .line 224
    :cond_9
    invoke-direct {v0, v9, v10, v6}, Landroidx/customview/widget/d;->Q(FFI)V

    .line 227
    iget v5, v0, Landroidx/customview/widget/d;->a:I

    .line 229
    if-ne v5, v4, :cond_a

    .line 231
    goto :goto_2

    .line 232
    :cond_a
    if-eqz v8, :cond_b

    .line 234
    invoke-virtual {v0, v7, v6}, Landroidx/customview/widget/d;->c0(Landroid/view/View;I)Z

    .line 237
    move-result v5

    .line 238
    if-eqz v5, :cond_b

    .line 240
    goto :goto_2

    .line 241
    :cond_b
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 243
    goto :goto_0

    .line 244
    :cond_c
    :goto_2
    invoke-direct/range {p0 .. p1}, Landroidx/customview/widget/d;->T(Landroid/view/MotionEvent;)V

    .line 247
    goto :goto_3

    .line 248
    :cond_d
    invoke-virtual {v0}, Landroidx/customview/widget/d;->d()V

    .line 251
    goto :goto_3

    .line 252
    :cond_e
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    .line 255
    move-result v2

    .line 256
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    .line 259
    move-result v3

    .line 260
    const/4 v5, 0x0

    .line 261
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 264
    move-result v1

    .line 265
    invoke-direct {v0, v2, v3, v1}, Landroidx/customview/widget/d;->S(FFI)V

    .line 268
    float-to-int v2, v2

    .line 269
    float-to-int v3, v3

    .line 270
    invoke-virtual {v0, v2, v3}, Landroidx/customview/widget/d;->w(II)Landroid/view/View;

    .line 273
    move-result-object v2

    .line 274
    iget-object v3, v0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 276
    if-ne v2, v3, :cond_f

    .line 278
    iget v3, v0, Landroidx/customview/widget/d;->a:I

    .line 280
    if-ne v3, v6, :cond_f

    .line 282
    invoke-virtual {v0, v2, v1}, Landroidx/customview/widget/d;->c0(Landroid/view/View;I)Z

    .line 285
    :cond_f
    iget-object v2, v0, Landroidx/customview/widget/d;->h:[I

    .line 287
    aget v2, v2, v1

    .line 289
    iget v3, v0, Landroidx/customview/widget/d;->q:I

    .line 291
    and-int/2addr v2, v3

    .line 292
    if-eqz v2, :cond_10

    .line 294
    iget-object v3, v0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 296
    invoke-virtual {v3, v2, v1}, Landroidx/customview/widget/d$d;->h(II)V

    .line 299
    :cond_10
    :goto_3
    iget v1, v0, Landroidx/customview/widget/d;->a:I

    .line 301
    if-ne v1, v4, :cond_11

    .line 303
    return v4

    .line 304
    :cond_11
    const/16 v16, 0x0

    .line 306
    return v16
.end method

.method public a()V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/customview/widget/d;->d()V

    .line 4
    iget v0, p0, Landroidx/customview/widget/d;->a:I

    .line 6
    const/4 v1, 0x2

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 11
    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrX()I

    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 17
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getCurrY()I

    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 23
    invoke-virtual {v2}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 26
    iget-object v2, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 28
    invoke-virtual {v2}, Landroid/widget/OverScroller;->getCurrX()I

    .line 31
    move-result v5

    .line 32
    iget-object v2, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 34
    invoke-virtual {v2}, Landroid/widget/OverScroller;->getCurrY()I

    .line 37
    move-result v6

    .line 38
    iget-object v3, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 40
    iget-object v4, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 42
    sub-int v7, v5, v0

    .line 44
    sub-int v8, v6, v1

    .line 46
    invoke-virtual/range {v3 .. v8}, Landroidx/customview/widget/d$d;->k(Landroid/view/View;IIII)V

    .line 49
    :cond_0
    sget-object v0, Landroidx/customview/widget/d;->P:Landroid/view/animation/Interpolator;

    .line 51
    iput-object v0, p0, Landroidx/customview/widget/d;->w:Landroid/view/animation/Interpolator;

    .line 53
    const/4 v0, 0x0

    .line 54
    invoke-virtual {p0, v0}, Landroidx/customview/widget/d;->U(I)V

    .line 57
    return-void
.end method

.method public a0(Landroid/view/View;II)Z
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 3
    const/4 p1, -0x1

    .line 4
    iput p1, p0, Landroidx/customview/widget/d;->c:I

    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-direct {p0, p2, p3, p1, p1}, Landroidx/customview/widget/d;->y(IIII)Z

    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 13
    iget p2, p0, Landroidx/customview/widget/d;->a:I

    .line 15
    if-nez p2, :cond_0

    .line 17
    iget-object p2, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 19
    if-eqz p2, :cond_0

    .line 21
    const/4 p2, 0x0

    .line 22
    iput-object p2, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 24
    :cond_0
    return p1
.end method

.method public b0(Landroid/view/View;IIILandroid/view/animation/Interpolator;)Z
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 3
    const/4 p1, -0x1

    .line 4
    iput p1, p0, Landroidx/customview/widget/d;->c:I

    .line 6
    invoke-direct {p0, p2, p3, p4, p5}, Landroidx/customview/widget/d;->z(IIILandroid/view/animation/Interpolator;)Z

    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 12
    iget p2, p0, Landroidx/customview/widget/d;->a:I

    .line 14
    if-nez p2, :cond_0

    .line 16
    iget-object p2, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 18
    if-eqz p2, :cond_0

    .line 20
    const/4 p2, 0x0

    .line 21
    iput-object p2, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 23
    :cond_0
    return p1
.end method

.method protected c(Landroid/view/View;ZIIII)Z
    .locals 12

    .prologue
    .line 1
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Landroid/view/ViewGroup;

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 12
    move-result v2

    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    .line 16
    move-result v3

    .line 17
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 20
    move-result v4

    .line 21
    sub-int/2addr v4, v1

    .line 22
    :goto_0
    if-ltz v4, :cond_1

    .line 24
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 27
    move-result-object v6

    .line 28
    add-int v5, p5, v2

    .line 30
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 33
    move-result v7

    .line 34
    if-lt v5, v7, :cond_0

    .line 36
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 39
    move-result v7

    .line 40
    if-ge v5, v7, :cond_0

    .line 42
    add-int v7, p6, v3

    .line 44
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 47
    move-result v8

    .line 48
    if-lt v7, v8, :cond_0

    .line 50
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 53
    move-result v8

    .line 54
    if-ge v7, v8, :cond_0

    .line 56
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 59
    move-result v8

    .line 60
    sub-int v10, v5, v8

    .line 62
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 65
    move-result v5

    .line 66
    sub-int v11, v7, v5

    .line 68
    const/4 v7, 0x1

    .line 69
    move-object v5, p0

    .line 70
    move v8, p3

    .line 71
    move/from16 v9, p4

    .line 73
    invoke-virtual/range {v5 .. v11}, Landroidx/customview/widget/d;->c(Landroid/view/View;ZIIII)Z

    .line 76
    move-result v6

    .line 77
    if-eqz v6, :cond_0

    .line 79
    return v1

    .line 80
    :cond_0
    add-int/lit8 v4, v4, -0x1

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    if-eqz p2, :cond_3

    .line 85
    neg-int p2, p3

    .line 86
    invoke-virtual {p1, p2}, Landroid/view/View;->canScrollHorizontally(I)Z

    .line 89
    move-result p2

    .line 90
    if-nez p2, :cond_2

    .line 92
    move/from16 v9, p4

    .line 94
    neg-int p2, v9

    .line 95
    invoke-virtual {p1, p2}, Landroid/view/View;->canScrollVertically(I)Z

    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_3

    .line 101
    :cond_2
    return v1

    .line 102
    :cond_3
    const/4 p1, 0x0

    .line 103
    return p1
.end method

.method c0(Landroid/view/View;I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 6
    iget v0, p0, Landroidx/customview/widget/d;->c:I

    .line 8
    if-ne v0, p2, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 15
    invoke-virtual {v0, p1, p2}, Landroidx/customview/widget/d$d;->m(Landroid/view/View;I)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iput p2, p0, Landroidx/customview/widget/d;->c:I

    .line 23
    invoke-virtual {p0, p1, p2}, Landroidx/customview/widget/d;->e(Landroid/view/View;I)V

    .line 26
    return v1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/customview/widget/d;->c:I

    .line 4
    invoke-direct {p0}, Landroidx/customview/widget/d;->l()V

    .line 7
    iget-object v0, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 17
    :cond_0
    return-void
.end method

.method public e(Landroid/view/View;I)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 11
    iput p2, p0, Landroidx/customview/widget/d;->c:I

    .line 13
    iget-object v0, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 15
    invoke-virtual {v0, p1, p2}, Landroidx/customview/widget/d$d;->i(Landroid/view/View;I)V

    .line 18
    const/4 p1, 0x1

    .line 19
    invoke-virtual {p0, p1}, Landroidx/customview/widget/d;->U(I)V

    .line 22
    return-void

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 25
    new-instance p2, Ljava/lang/StringBuilder;

    .line 27
    const-string v0, "captureChildView: parameter must be a descendant of the ViewDragHelper\'s tracked parent view ("

    .line 29
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    iget-object v0, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 34
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    const-string v0, ")"

    .line 39
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object p2

    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p1
.end method

.method public g(I)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->d:[F

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    array-length v0, v0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_2

    .line 11
    invoke-virtual {p0, p1, v2}, Landroidx/customview/widget/d;->h(II)Z

    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_1

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_2
    return v1
.end method

.method public h(II)Z
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Landroidx/customview/widget/d;->L(I)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    goto :goto_3

    .line 9
    :cond_0
    and-int/lit8 v0, p1, 0x1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-ne v0, v2, :cond_1

    .line 14
    move v0, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move v0, v1

    .line 17
    :goto_0
    const/4 v3, 0x2

    .line 18
    and-int/2addr p1, v3

    .line 19
    if-ne p1, v3, :cond_2

    .line 21
    move p1, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    move p1, v1

    .line 24
    :goto_1
    iget-object v3, p0, Landroidx/customview/widget/d;->d:[F

    .line 26
    if-eqz v3, :cond_6

    .line 28
    iget-object v4, p0, Landroidx/customview/widget/d;->e:[F

    .line 30
    if-eqz v4, :cond_6

    .line 32
    iget-object v5, p0, Landroidx/customview/widget/d;->f:[F

    .line 34
    if-eqz v5, :cond_6

    .line 36
    iget-object v6, p0, Landroidx/customview/widget/d;->g:[F

    .line 38
    if-nez v6, :cond_3

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    aget v5, v5, p2

    .line 43
    aget v3, v3, p2

    .line 45
    sub-float/2addr v5, v3

    .line 46
    aget v3, v6, p2

    .line 48
    aget p2, v4, p2

    .line 50
    sub-float/2addr v3, p2

    .line 51
    if-eqz v0, :cond_4

    .line 53
    if-eqz p1, :cond_4

    .line 55
    mul-float/2addr v5, v5

    .line 56
    mul-float/2addr v3, v3

    .line 57
    add-float/2addr v3, v5

    .line 58
    iget p1, p0, Landroidx/customview/widget/d;->b:I

    .line 60
    mul-int/2addr p1, p1

    .line 61
    int-to-float p1, p1

    .line 62
    cmpl-float p1, v3, p1

    .line 64
    if-lez p1, :cond_6

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    if-eqz v0, :cond_5

    .line 69
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 72
    move-result p1

    .line 73
    iget p2, p0, Landroidx/customview/widget/d;->b:I

    .line 75
    int-to-float p2, p2

    .line 76
    cmpl-float p1, p1, p2

    .line 78
    if-lez p1, :cond_6

    .line 80
    goto :goto_2

    .line 81
    :cond_5
    if-eqz p1, :cond_6

    .line 83
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 86
    move-result p1

    .line 87
    iget p2, p0, Landroidx/customview/widget/d;->b:I

    .line 89
    int-to-float p2, p2

    .line 90
    cmpl-float p1, p1, p2

    .line 92
    if-lez p1, :cond_6

    .line 94
    :goto_2
    return v2

    .line 95
    :cond_6
    :goto_3
    return v1
.end method

.method public p(Z)Z
    .locals 10

    .prologue
    .line 1
    iget v0, p0, Landroidx/customview/widget/d;->a:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    if-ne v0, v2, :cond_6

    .line 7
    iget-object v0, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 9
    invoke-virtual {v0}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    .line 12
    move-result v0

    .line 13
    iget-object v3, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 15
    invoke-virtual {v3}, Landroid/widget/OverScroller;->getCurrX()I

    .line 18
    move-result v6

    .line 19
    iget-object v3, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 21
    invoke-virtual {v3}, Landroid/widget/OverScroller;->getCurrY()I

    .line 24
    move-result v7

    .line 25
    iget-object v3, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 27
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 30
    move-result v3

    .line 31
    sub-int v8, v6, v3

    .line 33
    iget-object v3, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 35
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 38
    move-result v3

    .line 39
    sub-int v9, v7, v3

    .line 41
    if-eqz v8, :cond_0

    .line 43
    iget-object v3, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 45
    invoke-static {v3, v8}, Landroidx/core/view/y1;->j1(Landroid/view/View;I)V

    .line 48
    :cond_0
    if-eqz v9, :cond_1

    .line 50
    iget-object v3, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 52
    invoke-static {v3, v9}, Landroidx/core/view/y1;->k1(Landroid/view/View;I)V

    .line 55
    :cond_1
    if-nez v8, :cond_2

    .line 57
    if-eqz v9, :cond_3

    .line 59
    :cond_2
    iget-object v4, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 61
    iget-object v5, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 63
    invoke-virtual/range {v4 .. v9}, Landroidx/customview/widget/d$d;->k(Landroid/view/View;IIII)V

    .line 66
    :cond_3
    if-eqz v0, :cond_4

    .line 68
    iget-object v3, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 70
    invoke-virtual {v3}, Landroid/widget/OverScroller;->getFinalX()I

    .line 73
    move-result v3

    .line 74
    if-ne v6, v3, :cond_4

    .line 76
    iget-object v3, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 78
    invoke-virtual {v3}, Landroid/widget/OverScroller;->getFinalY()I

    .line 81
    move-result v3

    .line 82
    if-ne v7, v3, :cond_4

    .line 84
    iget-object v0, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 86
    invoke-virtual {v0}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 89
    move v0, v1

    .line 90
    :cond_4
    if-nez v0, :cond_6

    .line 92
    if-eqz p1, :cond_5

    .line 94
    iget-object p1, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 96
    iget-object v0, p0, Landroidx/customview/widget/d;->x:Ljava/lang/Runnable;

    .line 98
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 101
    goto :goto_0

    .line 102
    :cond_5
    invoke-virtual {p0, v1}, Landroidx/customview/widget/d;->U(I)V

    .line 105
    :cond_6
    :goto_0
    iget p1, p0, Landroidx/customview/widget/d;->a:I

    .line 107
    if-ne p1, v2, :cond_7

    .line 109
    const/4 p1, 0x1

    .line 110
    return p1

    .line 111
    :cond_7
    return v1
.end method

.method public w(II)Landroid/view/View;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    :goto_0
    if-ltz v0, :cond_1

    .line 11
    iget-object v1, p0, Landroidx/customview/widget/d;->v:Landroid/view/ViewGroup;

    .line 13
    iget-object v2, p0, Landroidx/customview/widget/d;->s:Landroidx/customview/widget/d$d;

    .line 15
    invoke-virtual {v2, v0}, Landroidx/customview/widget/d$d;->c(I)I

    .line 18
    move-result v2

    .line 19
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 26
    move-result v2

    .line 27
    if-lt p1, v2, :cond_0

    .line 29
    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    .line 32
    move-result v2

    .line 33
    if-ge p1, v2, :cond_0

    .line 35
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 38
    move-result v2

    .line 39
    if-lt p2, v2, :cond_0

    .line 41
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    .line 44
    move-result v2

    .line 45
    if-ge p2, v2, :cond_0

    .line 47
    return-object v1

    .line 48
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/4 p1, 0x0

    .line 52
    return-object p1
.end method

.method public x(IIII)V
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/customview/widget/d;->u:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/customview/widget/d;->P:Landroid/view/animation/Interpolator;

    .line 7
    iput-object v0, p0, Landroidx/customview/widget/d;->w:Landroid/view/animation/Interpolator;

    .line 9
    iget-object v1, p0, Landroidx/customview/widget/d;->r:Landroid/widget/OverScroller;

    .line 11
    iget-object v0, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 16
    move-result v2

    .line 17
    iget-object v0, p0, Landroidx/customview/widget/d;->t:Landroid/view/View;

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 22
    move-result v3

    .line 23
    iget-object v0, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 25
    iget v4, p0, Landroidx/customview/widget/d;->c:I

    .line 27
    invoke-virtual {v0, v4}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 30
    move-result v0

    .line 31
    float-to-int v4, v0

    .line 32
    iget-object v0, p0, Landroidx/customview/widget/d;->l:Landroid/view/VelocityTracker;

    .line 34
    iget v5, p0, Landroidx/customview/widget/d;->c:I

    .line 36
    invoke-virtual {v0, v5}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 39
    move-result v0

    .line 40
    float-to-int v5, v0

    .line 41
    move v6, p1

    .line 42
    move v8, p2

    .line 43
    move v7, p3

    .line 44
    move v9, p4

    .line 45
    invoke-virtual/range {v1 .. v9}, Landroid/widget/OverScroller;->fling(IIIIIIII)V

    .line 48
    const/4 p1, 0x2

    .line 49
    invoke-virtual {p0, p1}, Landroidx/customview/widget/d;->U(I)V

    .line 52
    return-void

    .line 53
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    const-string p2, "Cannot flingCapturedView outside of a call to Callback#onViewReleased"

    .line 57
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p1
.end method

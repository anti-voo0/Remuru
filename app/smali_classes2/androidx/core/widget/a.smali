.class public abstract Landroidx/core/widget/a;
.super Ljava/lang/Object;
.source "AutoScrollHelper.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/widget/a$a;,
        Landroidx/core/widget/a$b;
    }
.end annotation


# static fields
.field private static final A:I = 0x13b

.field private static final B:I = 0x627

.field private static final C:F = 3.4028235E38f

.field private static final D:F = 0.2f

.field private static final E:F = 1.0f

.field private static final F:I

.field private static final G:I = 0x1f4

.field private static final H:I = 0x1f4

.field public static final r:F = 0.0f

.field public static final s:F = 3.4028235E38f

.field public static final t:F = 0.0f

.field public static final u:I = 0x0

.field public static final v:I = 0x1

.field public static final w:I = 0x2

.field private static final x:I = 0x0

.field private static final y:I = 0x1

.field private static final z:I = 0x1


# instance fields
.field final a:Landroidx/core/widget/a$a;

.field private final b:Landroid/view/animation/Interpolator;

.field final c:Landroid/view/View;

.field private d:Ljava/lang/Runnable;

.field private e:[F

.field private f:[F

.field private g:I

.field private h:I

.field private i:[F

.field private j:[F

.field private k:[F

.field private l:Z

.field m:Z

.field n:Z

.field o:Z

.field private p:Z

.field private q:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroid/view/ViewConfiguration;->getTapTimeout()I

    .line 4
    move-result v0

    .line 5
    sput v0, Landroidx/core/widget/a;->F:I

    .line 7
    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/core/widget/a$a;

    .line 6
    invoke-direct {v0}, Landroidx/core/widget/a$a;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/core/widget/a;->a:Landroidx/core/widget/a$a;

    .line 11
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 13
    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/core/widget/a;->b:Landroid/view/animation/Interpolator;

    .line 18
    const/4 v0, 0x2

    .line 19
    new-array v1, v0, [F

    .line 21
    fill-array-data v1, :array_0

    .line 24
    iput-object v1, p0, Landroidx/core/widget/a;->e:[F

    .line 26
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 29
    new-array v2, v0, [F

    .line 31
    fill-array-data v2, :array_1

    .line 34
    iput-object v2, p0, Landroidx/core/widget/a;->f:[F

    .line 36
    new-array v2, v0, [F

    .line 38
    fill-array-data v2, :array_2

    .line 41
    iput-object v2, p0, Landroidx/core/widget/a;->i:[F

    .line 43
    new-array v2, v0, [F

    .line 45
    fill-array-data v2, :array_3

    .line 48
    iput-object v2, p0, Landroidx/core/widget/a;->j:[F

    .line 50
    new-array v0, v0, [F

    .line 52
    fill-array-data v0, :array_4

    .line 55
    iput-object v0, p0, Landroidx/core/widget/a;->k:[F

    .line 57
    iput-object p1, p0, Landroidx/core/widget/a;->c:Landroid/view/View;

    .line 59
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 66
    move-result-object p1

    .line 67
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 69
    const v0, 0x44c4e000    # 1575.0f

    .line 72
    mul-float/2addr v0, p1

    .line 73
    const/high16 v2, 0x3f000000    # 0.5f

    .line 75
    add-float/2addr v0, v2

    .line 76
    float-to-int v0, v0

    .line 77
    const v3, 0x439d8000    # 315.0f

    .line 80
    mul-float/2addr p1, v3

    .line 81
    add-float/2addr p1, v2

    .line 82
    float-to-int p1, p1

    .line 83
    int-to-float v0, v0

    .line 84
    invoke-virtual {p0, v0, v0}, Landroidx/core/widget/a;->r(FF)Landroidx/core/widget/a;

    .line 87
    int-to-float p1, p1

    .line 88
    invoke-virtual {p0, p1, p1}, Landroidx/core/widget/a;->s(FF)Landroidx/core/widget/a;

    .line 91
    const/4 p1, 0x1

    .line 92
    invoke-virtual {p0, p1}, Landroidx/core/widget/a;->n(I)Landroidx/core/widget/a;

    .line 95
    invoke-virtual {p0, v1, v1}, Landroidx/core/widget/a;->q(FF)Landroidx/core/widget/a;

    .line 98
    const p1, 0x3e4ccccd    # 0.2f

    .line 101
    invoke-virtual {p0, p1, p1}, Landroidx/core/widget/a;->v(FF)Landroidx/core/widget/a;

    .line 104
    const/high16 p1, 0x3f800000    # 1.0f

    .line 106
    invoke-virtual {p0, p1, p1}, Landroidx/core/widget/a;->w(FF)Landroidx/core/widget/a;

    .line 109
    sget p1, Landroidx/core/widget/a;->F:I

    .line 111
    invoke-virtual {p0, p1}, Landroidx/core/widget/a;->m(I)Landroidx/core/widget/a;

    .line 114
    const/16 p1, 0x1f4

    .line 116
    invoke-virtual {p0, p1}, Landroidx/core/widget/a;->u(I)Landroidx/core/widget/a;

    .line 119
    invoke-virtual {p0, p1}, Landroidx/core/widget/a;->t(I)Landroidx/core/widget/a;

    .line 122
    return-void

    .line 21
    :array_0
    .array-data 4
        0x0
        0x0
    .end array-data

    .line 31
    :array_1
    .array-data 4
        0x7f7fffff    # Float.MAX_VALUE
        0x7f7fffff    # Float.MAX_VALUE
    .end array-data

    .line 38
    :array_2
    .array-data 4
        0x0
        0x0
    .end array-data

    .line 45
    :array_3
    .array-data 4
        0x0
        0x0
    .end array-data

    .line 52
    :array_4
    .array-data 4
        0x7f7fffff    # Float.MAX_VALUE
        0x7f7fffff    # Float.MAX_VALUE
    .end array-data
.end method

.method private d(IFFF)F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/widget/a;->e:[F

    .line 3
    aget v0, v0, p1

    .line 5
    iget-object v1, p0, Landroidx/core/widget/a;->f:[F

    .line 7
    aget v1, v1, p1

    .line 9
    invoke-direct {p0, v0, p3, v1, p2}, Landroidx/core/widget/a;->h(FFFF)F

    .line 12
    move-result p2

    .line 13
    const/4 p3, 0x0

    .line 14
    cmpl-float v0, p2, p3

    .line 16
    if-nez v0, :cond_0

    .line 18
    return p3

    .line 19
    :cond_0
    iget-object p3, p0, Landroidx/core/widget/a;->i:[F

    .line 21
    aget p3, p3, p1

    .line 23
    iget-object v1, p0, Landroidx/core/widget/a;->j:[F

    .line 25
    aget v1, v1, p1

    .line 27
    iget-object v2, p0, Landroidx/core/widget/a;->k:[F

    .line 29
    aget p1, v2, p1

    .line 31
    mul-float/2addr p3, p4

    .line 32
    if-lez v0, :cond_1

    .line 34
    mul-float/2addr p2, p3

    .line 35
    invoke-static {p2, v1, p1}, Landroidx/core/widget/a;->e(FFF)F

    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_1
    neg-float p2, p2

    .line 41
    mul-float/2addr p2, p3

    .line 42
    invoke-static {p2, v1, p1}, Landroidx/core/widget/a;->e(FFF)F

    .line 45
    move-result p1

    .line 46
    neg-float p1, p1

    .line 47
    return p1
.end method

.method static e(FFF)F
    .locals 1

    .prologue
    .line 1
    cmpl-float v0, p0, p2

    .line 3
    if-lez v0, :cond_0

    .line 5
    return p2

    .line 6
    :cond_0
    cmpg-float p2, p0, p1

    .line 8
    if-gez p2, :cond_1

    .line 10
    return p1

    .line 11
    :cond_1
    return p0
.end method

.method static f(III)I
    .locals 0

    .prologue
    .line 1
    if-le p0, p2, :cond_0

    .line 3
    return p2

    .line 4
    :cond_0
    if-ge p0, p1, :cond_1

    .line 6
    return p1

    .line 7
    :cond_1
    return p0
.end method

.method private g(FF)F
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v1, p2, v0

    .line 4
    if-nez v1, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v1, p0, Landroidx/core/widget/a;->g:I

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 12
    if-eq v1, v2, :cond_2

    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq v1, v2, :cond_1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    cmpg-float v1, p1, v0

    .line 20
    if-gez v1, :cond_4

    .line 22
    neg-float p2, p2

    .line 23
    div-float/2addr p1, p2

    .line 24
    return p1

    .line 25
    :cond_2
    cmpg-float v3, p1, p2

    .line 27
    if-gez v3, :cond_4

    .line 29
    cmpl-float v3, p1, v0

    .line 31
    const/high16 v4, 0x3f800000    # 1.0f

    .line 33
    if-ltz v3, :cond_3

    .line 35
    div-float/2addr p1, p2

    .line 36
    sub-float/2addr v4, p1

    .line 37
    return v4

    .line 38
    :cond_3
    iget-boolean p1, p0, Landroidx/core/widget/a;->o:Z

    .line 40
    if-eqz p1, :cond_4

    .line 42
    if-ne v1, v2, :cond_4

    .line 44
    return v4

    .line 45
    :cond_4
    :goto_0
    return v0
.end method

.method private h(FFFF)F
    .locals 1

    .prologue
    .line 1
    mul-float/2addr p1, p2

    .line 2
    const/4 v0, 0x0

    .line 3
    invoke-static {p1, v0, p3}, Landroidx/core/widget/a;->e(FFF)F

    .line 6
    move-result p1

    .line 7
    invoke-direct {p0, p4, p1}, Landroidx/core/widget/a;->g(FF)F

    .line 10
    move-result p3

    .line 11
    sub-float/2addr p2, p4

    .line 12
    invoke-direct {p0, p2, p1}, Landroidx/core/widget/a;->g(FF)F

    .line 15
    move-result p1

    .line 16
    sub-float/2addr p1, p3

    .line 17
    cmpg-float p2, p1, v0

    .line 19
    if-gez p2, :cond_0

    .line 21
    iget-object p2, p0, Landroidx/core/widget/a;->b:Landroid/view/animation/Interpolator;

    .line 23
    neg-float p1, p1

    .line 24
    invoke-interface {p2, p1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 27
    move-result p1

    .line 28
    neg-float p1, p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    cmpl-float p2, p1, v0

    .line 32
    if-lez p2, :cond_1

    .line 34
    iget-object p2, p0, Landroidx/core/widget/a;->b:Landroid/view/animation/Interpolator;

    .line 36
    invoke-interface {p2, p1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 39
    move-result p1

    .line 40
    :goto_0
    const/high16 p2, -0x40800000    # -1.0f

    .line 42
    const/high16 p3, 0x3f800000    # 1.0f

    .line 44
    invoke-static {p1, p2, p3}, Landroidx/core/widget/a;->e(FFF)F

    .line 47
    move-result p1

    .line 48
    return p1

    .line 49
    :cond_1
    return v0
.end method

.method private k()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/widget/a;->m:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Landroidx/core/widget/a;->o:Z

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/core/widget/a;->a:Landroidx/core/widget/a$a;

    .line 11
    invoke-virtual {v0}, Landroidx/core/widget/a$a;->i()V

    .line 14
    return-void
.end method

.method private y()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/widget/a;->d:Ljava/lang/Runnable;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/core/widget/a$b;

    .line 7
    invoke-direct {v0, p0}, Landroidx/core/widget/a$b;-><init>(Landroidx/core/widget/a;)V

    .line 10
    iput-object v0, p0, Landroidx/core/widget/a;->d:Ljava/lang/Runnable;

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Landroidx/core/widget/a;->o:Z

    .line 15
    iput-boolean v0, p0, Landroidx/core/widget/a;->m:Z

    .line 17
    iget-boolean v1, p0, Landroidx/core/widget/a;->l:Z

    .line 19
    if-nez v1, :cond_1

    .line 21
    iget v1, p0, Landroidx/core/widget/a;->h:I

    .line 23
    if-lez v1, :cond_1

    .line 25
    iget-object v2, p0, Landroidx/core/widget/a;->c:Landroid/view/View;

    .line 27
    iget-object v3, p0, Landroidx/core/widget/a;->d:Ljava/lang/Runnable;

    .line 29
    int-to-long v4, v1

    .line 30
    invoke-static {v2, v3, v4, v5}, Landroidx/core/view/y1;->x1(Landroid/view/View;Ljava/lang/Runnable;J)V

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v1, p0, Landroidx/core/widget/a;->d:Ljava/lang/Runnable;

    .line 36
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 39
    :goto_0
    iput-boolean v0, p0, Landroidx/core/widget/a;->l:Z

    .line 41
    return-void
.end method


# virtual methods
.method public abstract a(I)Z
.end method

.method public abstract b(I)Z
.end method

.method c()V
    .locals 8

    .prologue
    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 4
    move-result-wide v0

    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x0

    .line 9
    move-wide v2, v0

    .line 10
    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/core/widget/a;->c:Landroid/view/View;

    .line 16
    invoke-virtual {v1, v0}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 19
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    .line 22
    return-void
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/widget/a;->p:Z

    .line 3
    return v0
.end method

.method public j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/widget/a;->q:Z

    .line 3
    return v0
.end method

.method public abstract l(II)V
.end method

.method public m(I)Landroidx/core/widget/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/widget/a;->h:I

    .line 3
    return-object p0
.end method

.method public n(I)Landroidx/core/widget/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/widget/a;->g:I

    .line 3
    return-object p0
.end method

.method public o(Z)Landroidx/core/widget/a;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/widget/a;->p:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    if-nez p1, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/core/widget/a;->k()V

    .line 10
    :cond_0
    iput-boolean p1, p0, Landroidx/core/widget/a;->p:Z

    .line 12
    return-object p0
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/widget/a;->p:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    goto :goto_1

    .line 7
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v0, :cond_2

    .line 14
    if-eq v0, v2, :cond_1

    .line 16
    const/4 v3, 0x2

    .line 17
    if-eq v0, v3, :cond_3

    .line 19
    const/4 p1, 0x3

    .line 20
    if-eq v0, p1, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-direct {p0}, Landroidx/core/widget/a;->k()V

    .line 26
    goto :goto_0

    .line 27
    :cond_2
    iput-boolean v2, p0, Landroidx/core/widget/a;->n:Z

    .line 29
    iput-boolean v1, p0, Landroidx/core/widget/a;->l:Z

    .line 31
    :cond_3
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 34
    move-result v0

    .line 35
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 38
    move-result v3

    .line 39
    int-to-float v3, v3

    .line 40
    iget-object v4, p0, Landroidx/core/widget/a;->c:Landroid/view/View;

    .line 42
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 45
    move-result v4

    .line 46
    int-to-float v4, v4

    .line 47
    invoke-direct {p0, v1, v0, v3, v4}, Landroidx/core/widget/a;->d(IFFF)F

    .line 50
    move-result v0

    .line 51
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 54
    move-result p2

    .line 55
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 58
    move-result p1

    .line 59
    int-to-float p1, p1

    .line 60
    iget-object v3, p0, Landroidx/core/widget/a;->c:Landroid/view/View;

    .line 62
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 65
    move-result v3

    .line 66
    int-to-float v3, v3

    .line 67
    invoke-direct {p0, v2, p2, p1, v3}, Landroidx/core/widget/a;->d(IFFF)F

    .line 70
    move-result p1

    .line 71
    iget-object p2, p0, Landroidx/core/widget/a;->a:Landroidx/core/widget/a$a;

    .line 73
    invoke-virtual {p2, v0, p1}, Landroidx/core/widget/a$a;->l(FF)V

    .line 76
    iget-boolean p1, p0, Landroidx/core/widget/a;->o:Z

    .line 78
    if-nez p1, :cond_4

    .line 80
    invoke-virtual {p0}, Landroidx/core/widget/a;->x()Z

    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_4

    .line 86
    invoke-direct {p0}, Landroidx/core/widget/a;->y()V

    .line 89
    :cond_4
    :goto_0
    iget-boolean p1, p0, Landroidx/core/widget/a;->q:Z

    .line 91
    if-eqz p1, :cond_5

    .line 93
    iget-boolean p1, p0, Landroidx/core/widget/a;->o:Z

    .line 95
    if-eqz p1, :cond_5

    .line 97
    return v2

    .line 98
    :cond_5
    :goto_1
    return v1
.end method

.method public p(Z)Landroidx/core/widget/a;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/widget/a;->q:Z

    .line 3
    return-object p0
.end method

.method public q(FF)Landroidx/core/widget/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/widget/a;->f:[F

    .line 3
    const/4 v1, 0x0

    .line 4
    aput p1, v0, v1

    .line 6
    const/4 p1, 0x1

    .line 7
    aput p2, v0, p1

    .line 9
    return-object p0
.end method

.method public r(FF)Landroidx/core/widget/a;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/widget/a;->k:[F

    .line 3
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 5
    div-float/2addr p1, v1

    .line 6
    const/4 v2, 0x0

    .line 7
    aput p1, v0, v2

    .line 9
    const/4 p1, 0x1

    .line 10
    div-float/2addr p2, v1

    .line 11
    aput p2, v0, p1

    .line 13
    return-object p0
.end method

.method public s(FF)Landroidx/core/widget/a;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/widget/a;->j:[F

    .line 3
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 5
    div-float/2addr p1, v1

    .line 6
    const/4 v2, 0x0

    .line 7
    aput p1, v0, v2

    .line 9
    const/4 p1, 0x1

    .line 10
    div-float/2addr p2, v1

    .line 11
    aput p2, v0, p1

    .line 13
    return-object p0
.end method

.method public t(I)Landroidx/core/widget/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/widget/a;->a:Landroidx/core/widget/a$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/widget/a$a;->j(I)V

    .line 6
    return-object p0
.end method

.method public u(I)Landroidx/core/widget/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/widget/a;->a:Landroidx/core/widget/a$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/widget/a$a;->k(I)V

    .line 6
    return-object p0
.end method

.method public v(FF)Landroidx/core/widget/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/widget/a;->e:[F

    .line 3
    const/4 v1, 0x0

    .line 4
    aput p1, v0, v1

    .line 6
    const/4 p1, 0x1

    .line 7
    aput p2, v0, p1

    .line 9
    return-object p0
.end method

.method public w(FF)Landroidx/core/widget/a;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/widget/a;->i:[F

    .line 3
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 5
    div-float/2addr p1, v1

    .line 6
    const/4 v2, 0x0

    .line 7
    aput p1, v0, v2

    .line 9
    const/4 p1, 0x1

    .line 10
    div-float/2addr p2, v1

    .line 11
    aput p2, v0, p1

    .line 13
    return-object p0
.end method

.method x()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/widget/a;->a:Landroidx/core/widget/a$a;

    .line 3
    invoke-virtual {v0}, Landroidx/core/widget/a$a;->f()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Landroidx/core/widget/a$a;->d()I

    .line 10
    if-eqz v1, :cond_1

    .line 12
    invoke-virtual {p0, v1}, Landroidx/core/widget/a;->b(I)Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

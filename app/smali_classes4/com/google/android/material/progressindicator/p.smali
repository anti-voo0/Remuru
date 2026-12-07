.class final Lcom/google/android/material/progressindicator/p;
.super Lcom/google/android/material/progressindicator/l;
.source "LinearIndeterminateDisjointAnimatorDelegate.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/material/progressindicator/l<",
        "Landroid/animation/ObjectAnimator;",
        ">;"
    }
.end annotation


# static fields
.field private static final k:I = 0x708

.field private static final l:[I

.field private static final m:[I

.field private static final n:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lcom/google/android/material/progressindicator/p;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private c:Landroid/animation/ObjectAnimator;

.field private d:Landroid/animation/ObjectAnimator;

.field private final e:[Landroid/view/animation/Interpolator;

.field private final f:Lcom/google/android/material/progressindicator/c;

.field private g:I

.field private h:Z

.field private i:F

.field j:Landroidx/vectordrawable/graphics/drawable/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x352

    .line 3
    const/16 v1, 0x2ee

    .line 5
    const/16 v2, 0x215

    .line 7
    const/16 v3, 0x237

    .line 9
    filled-new-array {v2, v3, v0, v1}, [I

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/google/android/material/progressindicator/p;->l:[I

    .line 15
    const/16 v0, 0x14d

    .line 17
    const/4 v1, 0x0

    .line 18
    const/16 v2, 0x4f3

    .line 20
    const/16 v3, 0x3e8

    .line 22
    filled-new-array {v2, v3, v0, v1}, [I

    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/google/android/material/progressindicator/p;->m:[I

    .line 28
    new-instance v0, Lcom/google/android/material/progressindicator/p$c;

    .line 30
    const-class v1, Ljava/lang/Float;

    .line 32
    const-string v2, "animationFraction"

    .line 34
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 37
    sput-object v0, Lcom/google/android/material/progressindicator/p;->n:Landroid/util/Property;

    .line 39
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)V
    .locals 5
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/google/android/material/progressindicator/l;-><init>(I)V

    .line 5
    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/google/android/material/progressindicator/p;->g:I

    .line 8
    const/4 v2, 0x0

    .line 9
    iput-object v2, p0, Lcom/google/android/material/progressindicator/p;->j:Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 11
    iput-object p2, p0, Lcom/google/android/material/progressindicator/p;->f:Lcom/google/android/material/progressindicator/c;

    .line 13
    sget p2, Lk5/a$a;->e:I

    .line 15
    invoke-static {p1, p2}, Landroidx/vectordrawable/graphics/drawable/d;->b(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 18
    move-result-object p2

    .line 19
    sget v2, Lk5/a$a;->f:I

    .line 21
    invoke-static {p1, v2}, Landroidx/vectordrawable/graphics/drawable/d;->b(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 24
    move-result-object v2

    .line 25
    sget v3, Lk5/a$a;->g:I

    .line 27
    invoke-static {p1, v3}, Landroidx/vectordrawable/graphics/drawable/d;->b(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 30
    move-result-object v3

    .line 31
    sget v4, Lk5/a$a;->h:I

    .line 33
    invoke-static {p1, v4}, Landroidx/vectordrawable/graphics/drawable/d;->b(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 36
    move-result-object p1

    .line 37
    const/4 v4, 0x4

    .line 38
    new-array v4, v4, [Landroid/view/animation/Interpolator;

    .line 40
    aput-object p2, v4, v1

    .line 42
    const/4 p2, 0x1

    .line 43
    aput-object v2, v4, p2

    .line 45
    aput-object v3, v4, v0

    .line 47
    const/4 p2, 0x3

    .line 48
    aput-object p1, v4, p2

    .line 50
    iput-object v4, p0, Lcom/google/android/material/progressindicator/p;->e:[Landroid/view/animation/Interpolator;

    .line 52
    return-void
.end method

.method static synthetic k(Lcom/google/android/material/progressindicator/p;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/progressindicator/p;->g:I

    .line 3
    return p0
.end method

.method static synthetic l(Lcom/google/android/material/progressindicator/p;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/progressindicator/p;->g:I

    .line 3
    return p1
.end method

.method static synthetic m(Lcom/google/android/material/progressindicator/p;)Lcom/google/android/material/progressindicator/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/progressindicator/p;->f:Lcom/google/android/material/progressindicator/c;

    .line 3
    return-object p0
.end method

.method static synthetic n(Lcom/google/android/material/progressindicator/p;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/progressindicator/p;->h:Z

    .line 3
    return p1
.end method

.method static o(Lcom/google/android/material/progressindicator/p;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/progressindicator/p;->i:F

    .line 3
    return p0
.end method

.method private p()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/p;->i:F

    .line 3
    return v0
.end method

.method private q()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->c:Landroid/animation/ObjectAnimator;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/high16 v2, 0x44e10000    # 1800.0f

    .line 6
    if-nez v0, :cond_0

    .line 8
    sget-object v0, Lcom/google/android/material/progressindicator/p;->n:Landroid/util/Property;

    .line 10
    const/4 v3, 0x2

    .line 11
    new-array v3, v3, [F

    .line 13
    fill-array-data v3, :array_0

    .line 16
    invoke-static {p0, v0, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/google/android/material/progressindicator/p;->c:Landroid/animation/ObjectAnimator;

    .line 22
    iget-object v3, p0, Lcom/google/android/material/progressindicator/p;->f:Lcom/google/android/material/progressindicator/c;

    .line 24
    iget v3, v3, Lcom/google/android/material/progressindicator/c;->n:F

    .line 26
    mul-float/2addr v3, v2

    .line 27
    float-to-long v3, v3

    .line 28
    invoke-virtual {v0, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 31
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->c:Landroid/animation/ObjectAnimator;

    .line 33
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 36
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->c:Landroid/animation/ObjectAnimator;

    .line 38
    const/4 v3, -0x1

    .line 39
    invoke-virtual {v0, v3}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 42
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->c:Landroid/animation/ObjectAnimator;

    .line 44
    new-instance v3, Lcom/google/android/material/progressindicator/p$a;

    .line 46
    invoke-direct {v3, p0}, Lcom/google/android/material/progressindicator/p$a;-><init>(Lcom/google/android/material/progressindicator/p;)V

    .line 49
    invoke-virtual {v0, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 52
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->d:Landroid/animation/ObjectAnimator;

    .line 54
    if-nez v0, :cond_1

    .line 56
    sget-object v0, Lcom/google/android/material/progressindicator/p;->n:Landroid/util/Property;

    .line 58
    const/4 v3, 0x1

    .line 59
    new-array v3, v3, [F

    .line 61
    const/high16 v4, 0x3f800000    # 1.0f

    .line 63
    const/4 v5, 0x0

    .line 64
    aput v4, v3, v5

    .line 66
    invoke-static {p0, v0, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/google/android/material/progressindicator/p;->d:Landroid/animation/ObjectAnimator;

    .line 72
    iget-object v3, p0, Lcom/google/android/material/progressindicator/p;->f:Lcom/google/android/material/progressindicator/c;

    .line 74
    iget v3, v3, Lcom/google/android/material/progressindicator/c;->n:F

    .line 76
    mul-float/2addr v3, v2

    .line 77
    float-to-long v2, v3

    .line 78
    invoke-virtual {v0, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 81
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->d:Landroid/animation/ObjectAnimator;

    .line 83
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 86
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->d:Landroid/animation/ObjectAnimator;

    .line 88
    new-instance v1, Lcom/google/android/material/progressindicator/p$b;

    .line 90
    invoke-direct {v1, p0}, Lcom/google/android/material/progressindicator/p$b;-><init>(Lcom/google/android/material/progressindicator/p;)V

    .line 93
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 96
    :cond_1
    return-void

    .line 13
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private r()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/p;->h:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/google/android/material/progressindicator/k$a;

    .line 23
    iget-object v2, p0, Lcom/google/android/material/progressindicator/p;->f:Lcom/google/android/material/progressindicator/c;

    .line 25
    iget-object v2, v2, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 27
    iget v3, p0, Lcom/google/android/material/progressindicator/p;->g:I

    .line 29
    aget v2, v2, v3

    .line 31
    iput v2, v1, Lcom/google/android/material/progressindicator/k$a;->c:I

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    iput-boolean v0, p0, Lcom/google/android/material/progressindicator/p;->h:Z

    .line 37
    :cond_1
    return-void
.end method

.method private s()V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/p;->q()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->c:Landroid/animation/ObjectAnimator;

    .line 6
    iget-object v1, p0, Lcom/google/android/material/progressindicator/p;->f:Lcom/google/android/material/progressindicator/c;

    .line 8
    iget v1, v1, Lcom/google/android/material/progressindicator/c;->n:F

    .line 10
    const/high16 v2, 0x44e10000    # 1800.0f

    .line 12
    mul-float/2addr v1, v2

    .line 13
    float-to-long v3, v1

    .line 14
    invoke-virtual {v0, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 17
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->d:Landroid/animation/ObjectAnimator;

    .line 19
    iget-object v1, p0, Lcom/google/android/material/progressindicator/p;->f:Lcom/google/android/material/progressindicator/c;

    .line 21
    iget v1, v1, Lcom/google/android/material/progressindicator/c;->n:F

    .line 23
    mul-float/2addr v1, v2

    .line 24
    float-to-long v1, v1

    .line 25
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 28
    return-void
.end method

.method private t(I)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/google/android/material/progressindicator/k$a;

    .line 18
    sget-object v2, Lcom/google/android/material/progressindicator/p;->m:[I

    .line 20
    mul-int/lit8 v3, v0, 0x2

    .line 22
    aget v4, v2, v3

    .line 24
    sget-object v5, Lcom/google/android/material/progressindicator/p;->l:[I

    .line 26
    aget v6, v5, v3

    .line 28
    invoke-virtual {p0, p1, v4, v6}, Lcom/google/android/material/progressindicator/l;->b(III)F

    .line 31
    move-result v4

    .line 32
    iget-object v6, p0, Lcom/google/android/material/progressindicator/p;->e:[Landroid/view/animation/Interpolator;

    .line 34
    aget-object v6, v6, v3

    .line 36
    invoke-interface {v6, v4}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 39
    move-result v4

    .line 40
    const/4 v6, 0x0

    .line 41
    const/high16 v7, 0x3f800000    # 1.0f

    .line 43
    invoke-static {v4, v6, v7}, Lo1/a;->d(FFF)F

    .line 46
    move-result v4

    .line 47
    iput v4, v1, Lcom/google/android/material/progressindicator/k$a;->a:F

    .line 49
    add-int/lit8 v3, v3, 0x1

    .line 51
    aget v2, v2, v3

    .line 53
    aget v4, v5, v3

    .line 55
    invoke-virtual {p0, p1, v2, v4}, Lcom/google/android/material/progressindicator/l;->b(III)F

    .line 58
    move-result v2

    .line 59
    iget-object v4, p0, Lcom/google/android/material/progressindicator/p;->e:[Landroid/view/animation/Interpolator;

    .line 61
    aget-object v3, v4, v3

    .line 63
    invoke-interface {v3, v2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 66
    move-result v2

    .line 67
    invoke-static {v2, v6, v7}, Lo1/a;->d(FFF)F

    .line 70
    move-result v2

    .line 71
    iput v2, v1, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 73
    add-int/lit8 v0, v0, 0x1

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->c:Landroid/animation/ObjectAnimator;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 8
    :cond_0
    return-void
.end method

.method public c()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/p;->s()V

    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/p;->g()V

    .line 7
    return-void
.end method

.method public d(Landroidx/vectordrawable/graphics/drawable/b$a;)V
    .locals 0
    .param p1    # Landroidx/vectordrawable/graphics/drawable/b$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/progressindicator/p;->j:Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 3
    return-void
.end method

.method public f()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->d:Landroid/animation/ObjectAnimator;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroid/animation/Animator;->isRunning()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/p;->a()V

    .line 15
    iget-object v0, p0, Lcom/google/android/material/progressindicator/l;->a:Lcom/google/android/material/progressindicator/m;

    .line 17
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->d:Landroid/animation/ObjectAnimator;

    .line 25
    iget v1, p0, Lcom/google/android/material/progressindicator/p;->i:F

    .line 27
    const/high16 v2, 0x3f800000    # 1.0f

    .line 29
    const/4 v3, 0x2

    .line 30
    new-array v3, v3, [F

    .line 32
    const/4 v4, 0x0

    .line 33
    aput v1, v3, v4

    .line 35
    const/4 v1, 0x1

    .line 36
    aput v2, v3, v1

    .line 38
    invoke-virtual {v0, v3}, Landroid/animation/ObjectAnimator;->setFloatValues([F)V

    .line 41
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->d:Landroid/animation/ObjectAnimator;

    .line 43
    iget v1, p0, Lcom/google/android/material/progressindicator/p;->i:F

    .line 45
    sub-float/2addr v2, v1

    .line 46
    const/high16 v1, 0x44e10000    # 1800.0f

    .line 48
    mul-float/2addr v2, v1

    .line 49
    float-to-long v1, v2

    .line 50
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 53
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->d:Landroid/animation/ObjectAnimator;

    .line 55
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    .line 58
    :cond_1
    :goto_0
    return-void
.end method

.method g()V
    .locals 4
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/google/android/material/progressindicator/p;->g:I

    .line 4
    iget-object v1, p0, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 6
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/google/android/material/progressindicator/k$a;

    .line 22
    iget-object v3, p0, Lcom/google/android/material/progressindicator/p;->f:Lcom/google/android/material/progressindicator/c;

    .line 24
    iget-object v3, v3, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 26
    aget v3, v3, v0

    .line 28
    iput v3, v2, Lcom/google/android/material/progressindicator/k$a;->c:I

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method h(F)V
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/progressindicator/p;->i:F

    .line 3
    const/high16 v0, 0x44e10000    # 1800.0f

    .line 5
    mul-float/2addr p1, v0

    .line 6
    float-to-int p1, p1

    .line 7
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/p;->t(I)V

    .line 10
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/p;->r()V

    .line 13
    iget-object p1, p0, Lcom/google/android/material/progressindicator/l;->a:Lcom/google/android/material/progressindicator/m;

    .line 15
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 18
    return-void
.end method

.method public i()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/p;->q()V

    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/p;->g()V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/progressindicator/p;->c:Landroid/animation/ObjectAnimator;

    .line 9
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    .line 12
    return-void
.end method

.method public j()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/google/android/material/progressindicator/p;->j:Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 4
    return-void
.end method

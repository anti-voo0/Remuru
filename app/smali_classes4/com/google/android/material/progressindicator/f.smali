.class final Lcom/google/android/material/progressindicator/f;
.super Lcom/google/android/material/progressindicator/l;
.source "CircularIndeterminateRetreatAnimatorDelegate.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/material/progressindicator/l<",
        "Landroid/animation/ObjectAnimator;",
        ">;"
    }
.end annotation


# static fields
.field private static final k:Landroid/animation/TimeInterpolator;

.field private static final l:I = 0x1770

.field private static final m:I = 0x1f4

.field private static final n:I = 0xbb8

.field private static final o:I = 0xbb8

.field private static final p:[I

.field private static final q:I = 0x0

.field private static final r:I = 0xbb8

.field private static final s:I = 0x1f4

.field private static final t:I = 0x64

.field private static final u:I = 0x438

.field private static final v:I = 0x5a

.field private static final w:F

.field private static final x:[F

.field private static final y:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lcom/google/android/material/progressindicator/f;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private static final z:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lcom/google/android/material/progressindicator/f;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private c:Landroid/animation/ObjectAnimator;

.field private d:Landroid/animation/ObjectAnimator;

.field private final e:Landroid/animation/TimeInterpolator;

.field private final f:Lcom/google/android/material/progressindicator/c;

.field private g:I

.field private h:F

.field private i:F

.field j:Landroidx/vectordrawable/graphics/drawable/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 3
    sput-object v0, Lcom/google/android/material/progressindicator/f;->k:Landroid/animation/TimeInterpolator;

    .line 5
    const/16 v0, 0xbb8

    .line 7
    const/16 v1, 0x1194

    .line 9
    const/4 v2, 0x0

    .line 10
    const/16 v3, 0x5dc

    .line 12
    filled-new-array {v2, v3, v0, v1}, [I

    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/google/android/material/progressindicator/f;->p:[I

    .line 18
    const/4 v0, 0x2

    .line 19
    new-array v0, v0, [F

    .line 21
    fill-array-data v0, :array_0

    .line 24
    sput-object v0, Lcom/google/android/material/progressindicator/f;->x:[F

    .line 26
    new-instance v0, Lcom/google/android/material/progressindicator/f$c;

    .line 28
    const-class v1, Ljava/lang/Float;

    .line 30
    const-string v2, "animationFraction"

    .line 32
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 35
    sput-object v0, Lcom/google/android/material/progressindicator/f;->y:Landroid/util/Property;

    .line 37
    new-instance v0, Lcom/google/android/material/progressindicator/f$d;

    .line 39
    const-string v2, "completeEndFraction"

    .line 41
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 44
    sput-object v0, Lcom/google/android/material/progressindicator/f;->z:Landroid/util/Property;

    .line 46
    return-void

    .line 21
    :array_0
    .array-data 4
        0x3dcccccd    # 0.1f
        0x3f5eb852    # 0.87f
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/android/material/progressindicator/l;-><init>(I)V

    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/google/android/material/progressindicator/f;->g:I

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/google/android/material/progressindicator/f;->j:Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 11
    iput-object p2, p0, Lcom/google/android/material/progressindicator/f;->f:Lcom/google/android/material/progressindicator/c;

    .line 13
    sget p2, Lk5/a$c;->ga:I

    .line 15
    sget-object v0, Lcom/google/android/material/progressindicator/f;->k:Landroid/animation/TimeInterpolator;

    .line 17
    invoke-static {p1, p2, v0}, Lcom/google/android/material/motion/k;->g(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/google/android/material/progressindicator/f;->e:Landroid/animation/TimeInterpolator;

    .line 23
    return-void
.end method

.method static synthetic k(Lcom/google/android/material/progressindicator/f;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/progressindicator/f;->g:I

    .line 3
    return p0
.end method

.method static synthetic l(Lcom/google/android/material/progressindicator/f;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/progressindicator/f;->g:I

    .line 3
    return p1
.end method

.method static synthetic m()[I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/progressindicator/f;->p:[I

    .line 3
    return-object v0
.end method

.method static synthetic n(Lcom/google/android/material/progressindicator/f;)Lcom/google/android/material/progressindicator/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/progressindicator/f;->f:Lcom/google/android/material/progressindicator/c;

    .line 3
    return-object p0
.end method

.method static o(Lcom/google/android/material/progressindicator/f;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/progressindicator/f;->h:F

    .line 3
    return p0
.end method

.method static p(Lcom/google/android/material/progressindicator/f;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/progressindicator/f;->i:F

    .line 3
    return p0
.end method

.method static q(Lcom/google/android/material/progressindicator/f;F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/progressindicator/f;->i:F

    .line 3
    return-void
.end method

.method private r()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/f;->h:F

    .line 3
    return v0
.end method

.method private s()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/f;->i:F

    .line 3
    return v0
.end method

.method private t()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, Lcom/google/android/material/progressindicator/f;->c:Landroid/animation/ObjectAnimator;

    .line 4
    if-nez v1, :cond_0

    .line 6
    sget-object v1, Lcom/google/android/material/progressindicator/f;->y:Landroid/util/Property;

    .line 8
    new-array v2, v0, [F

    .line 10
    fill-array-data v2, :array_0

    .line 13
    invoke-static {p0, v1, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 16
    move-result-object v1

    .line 17
    iput-object v1, p0, Lcom/google/android/material/progressindicator/f;->c:Landroid/animation/ObjectAnimator;

    .line 19
    iget-object v2, p0, Lcom/google/android/material/progressindicator/f;->f:Lcom/google/android/material/progressindicator/c;

    .line 21
    iget v2, v2, Lcom/google/android/material/progressindicator/c;->n:F

    .line 23
    const v3, 0x45bb8000    # 6000.0f

    .line 26
    mul-float/2addr v2, v3

    .line 27
    float-to-long v2, v2

    .line 28
    invoke-virtual {v1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 31
    iget-object v1, p0, Lcom/google/android/material/progressindicator/f;->c:Landroid/animation/ObjectAnimator;

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 37
    iget-object v1, p0, Lcom/google/android/material/progressindicator/f;->c:Landroid/animation/ObjectAnimator;

    .line 39
    const/4 v2, -0x1

    .line 40
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 43
    iget-object v1, p0, Lcom/google/android/material/progressindicator/f;->c:Landroid/animation/ObjectAnimator;

    .line 45
    new-instance v2, Lcom/google/android/material/progressindicator/f$a;

    .line 47
    invoke-direct {v2, p0}, Lcom/google/android/material/progressindicator/f$a;-><init>(Lcom/google/android/material/progressindicator/f;)V

    .line 50
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 53
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/progressindicator/f;->d:Landroid/animation/ObjectAnimator;

    .line 55
    if-nez v1, :cond_1

    .line 57
    sget-object v1, Lcom/google/android/material/progressindicator/f;->z:Landroid/util/Property;

    .line 59
    new-array v0, v0, [F

    .line 61
    fill-array-data v0, :array_1

    .line 64
    invoke-static {p0, v1, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 67
    move-result-object v0

    .line 68
    iput-object v0, p0, Lcom/google/android/material/progressindicator/f;->d:Landroid/animation/ObjectAnimator;

    .line 70
    iget-object v1, p0, Lcom/google/android/material/progressindicator/f;->f:Lcom/google/android/material/progressindicator/c;

    .line 72
    iget v1, v1, Lcom/google/android/material/progressindicator/c;->n:F

    .line 74
    const/high16 v2, 0x43fa0000    # 500.0f

    .line 76
    mul-float/2addr v1, v2

    .line 77
    float-to-long v1, v1

    .line 78
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 81
    iget-object v0, p0, Lcom/google/android/material/progressindicator/f;->d:Landroid/animation/ObjectAnimator;

    .line 83
    new-instance v1, Lcom/google/android/material/progressindicator/f$b;

    .line 85
    invoke-direct {v1, p0}, Lcom/google/android/material/progressindicator/f$b;-><init>(Lcom/google/android/material/progressindicator/f;)V

    .line 88
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 91
    :cond_1
    return-void

    .line 10
    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 61
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private u(I)V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    sget-object v2, Lcom/google/android/material/progressindicator/f;->p:[I

    .line 5
    array-length v3, v2

    .line 6
    if-ge v1, v3, :cond_1

    .line 8
    aget v2, v2, v1

    .line 10
    const/16 v3, 0x64

    .line 12
    invoke-virtual {p0, p1, v2, v3}, Lcom/google/android/material/progressindicator/l;->b(III)F

    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    cmpl-float v3, v2, v3

    .line 19
    if-ltz v3, :cond_0

    .line 21
    const/high16 v3, 0x3f800000    # 1.0f

    .line 23
    cmpg-float v3, v2, v3

    .line 25
    if-gtz v3, :cond_0

    .line 27
    iget p1, p0, Lcom/google/android/material/progressindicator/f;->g:I

    .line 29
    add-int/2addr v1, p1

    .line 30
    iget-object p1, p0, Lcom/google/android/material/progressindicator/f;->f:Lcom/google/android/material/progressindicator/c;

    .line 32
    iget-object p1, p1, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 34
    array-length v3, p1

    .line 35
    rem-int/2addr v1, v3

    .line 36
    add-int/lit8 v3, v1, 0x1

    .line 38
    array-length v4, p1

    .line 39
    rem-int/2addr v3, v4

    .line 40
    aget v1, p1, v1

    .line 42
    aget p1, p1, v3

    .line 44
    iget-object v3, p0, Lcom/google/android/material/progressindicator/f;->e:Landroid/animation/TimeInterpolator;

    .line 46
    invoke-interface {v3, v2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 49
    move-result v2

    .line 50
    iget-object v3, p0, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 52
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/google/android/material/progressindicator/k$a;

    .line 58
    invoke-static {}, Lcom/google/android/material/animation/e;->b()Lcom/google/android/material/animation/e;

    .line 61
    move-result-object v3

    .line 62
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    move-result-object v1

    .line 66
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {v3, v2, v1, p1}, Lcom/google/android/material/animation/e;->a(FLjava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 77
    move-result p1

    .line 78
    iput p1, v0, Lcom/google/android/material/progressindicator/k$a;->c:I

    .line 80
    return-void

    .line 81
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 83
    goto :goto_0

    .line 84
    :cond_1
    return-void
.end method

.method private v(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/progressindicator/f;->i:F

    .line 3
    return-void
.end method

.method private w()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/f;->t()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/progressindicator/f;->c:Landroid/animation/ObjectAnimator;

    .line 6
    iget-object v1, p0, Lcom/google/android/material/progressindicator/f;->f:Lcom/google/android/material/progressindicator/c;

    .line 8
    iget v1, v1, Lcom/google/android/material/progressindicator/c;->n:F

    .line 10
    const v2, 0x45bb8000    # 6000.0f

    .line 13
    mul-float/2addr v1, v2

    .line 14
    float-to-long v1, v1

    .line 15
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 18
    iget-object v0, p0, Lcom/google/android/material/progressindicator/f;->d:Landroid/animation/ObjectAnimator;

    .line 20
    iget-object v1, p0, Lcom/google/android/material/progressindicator/f;->f:Lcom/google/android/material/progressindicator/c;

    .line 22
    iget v1, v1, Lcom/google/android/material/progressindicator/c;->n:F

    .line 24
    const/high16 v2, 0x43fa0000    # 500.0f

    .line 26
    mul-float/2addr v1, v2

    .line 27
    float-to-long v1, v1

    .line 28
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 31
    return-void
.end method

.method private x(I)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/google/android/material/progressindicator/k$a;

    .line 10
    const/high16 v2, 0x44870000    # 1080.0f

    .line 12
    iget v3, p0, Lcom/google/android/material/progressindicator/f;->h:F

    .line 14
    mul-float/2addr v3, v2

    .line 15
    sget-object v2, Lcom/google/android/material/progressindicator/f;->p:[I

    .line 17
    array-length v4, v2

    .line 18
    const/4 v5, 0x0

    .line 19
    move v6, v1

    .line 20
    move v7, v5

    .line 21
    :goto_0
    if-ge v6, v4, :cond_0

    .line 23
    aget v8, v2, v6

    .line 25
    iget-object v9, p0, Lcom/google/android/material/progressindicator/f;->e:Landroid/animation/TimeInterpolator;

    .line 27
    const/16 v10, 0x1f4

    .line 29
    invoke-virtual {p0, p1, v8, v10}, Lcom/google/android/material/progressindicator/l;->b(III)F

    .line 32
    move-result v8

    .line 33
    invoke-interface {v9, v8}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 36
    move-result v8

    .line 37
    const/high16 v9, 0x42b40000    # 90.0f

    .line 39
    mul-float/2addr v8, v9

    .line 40
    add-float/2addr v7, v8

    .line 41
    add-int/lit8 v6, v6, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    add-float/2addr v3, v7

    .line 45
    iput v3, v0, Lcom/google/android/material/progressindicator/k$a;->g:F

    .line 47
    iget-object v2, p0, Lcom/google/android/material/progressindicator/f;->e:Landroid/animation/TimeInterpolator;

    .line 49
    const/16 v3, 0xbb8

    .line 51
    invoke-virtual {p0, p1, v1, v3}, Lcom/google/android/material/progressindicator/l;->b(III)F

    .line 54
    move-result v4

    .line 55
    invoke-interface {v2, v4}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 58
    move-result v2

    .line 59
    iget-object v4, p0, Lcom/google/android/material/progressindicator/f;->e:Landroid/animation/TimeInterpolator;

    .line 61
    invoke-virtual {p0, p1, v3, v3}, Lcom/google/android/material/progressindicator/l;->b(III)F

    .line 64
    move-result p1

    .line 65
    invoke-interface {v4, p1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 68
    move-result p1

    .line 69
    sub-float/2addr v2, p1

    .line 70
    iput v5, v0, Lcom/google/android/material/progressindicator/k$a;->a:F

    .line 72
    sget-object p1, Lcom/google/android/material/progressindicator/f;->x:[F

    .line 74
    aget v1, p1, v1

    .line 76
    const/4 v3, 0x1

    .line 77
    aget p1, p1, v3

    .line 79
    invoke-static {v1, p1, v2}, Lp5/a;->g(FFF)F

    .line 82
    move-result p1

    .line 83
    iput p1, v0, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 85
    iget v1, p0, Lcom/google/android/material/progressindicator/f;->i:F

    .line 87
    cmpl-float v2, v1, v5

    .line 89
    if-lez v2, :cond_1

    .line 91
    const/high16 v2, 0x3f800000    # 1.0f

    .line 93
    sub-float/2addr v2, v1

    .line 94
    mul-float/2addr v2, p1

    .line 95
    iput v2, v0, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 97
    :cond_1
    return-void
.end method


# virtual methods
.method a()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/f;->c:Landroid/animation/ObjectAnimator;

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
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/f;->w()V

    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/f;->g()V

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
    iput-object p1, p0, Lcom/google/android/material/progressindicator/f;->j:Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 3
    return-void
.end method

.method f()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/f;->d:Landroid/animation/ObjectAnimator;

    .line 3
    if-eqz v0, :cond_2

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
    iget-object v0, p0, Lcom/google/android/material/progressindicator/l;->a:Lcom/google/android/material/progressindicator/m;

    .line 14
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    iget-object v0, p0, Lcom/google/android/material/progressindicator/f;->d:Landroid/animation/ObjectAnimator;

    .line 22
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    .line 25
    return-void

    .line 26
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/f;->a()V

    .line 29
    :cond_2
    :goto_0
    return-void
.end method

.method g()V
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/google/android/material/progressindicator/f;->g:I

    .line 4
    iget-object v1, p0, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 6
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lcom/google/android/material/progressindicator/k$a;

    .line 12
    iget-object v2, p0, Lcom/google/android/material/progressindicator/f;->f:Lcom/google/android/material/progressindicator/c;

    .line 14
    iget-object v2, v2, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 16
    aget v0, v2, v0

    .line 18
    iput v0, v1, Lcom/google/android/material/progressindicator/k$a;->c:I

    .line 20
    const/4 v0, 0x0

    .line 21
    iput v0, p0, Lcom/google/android/material/progressindicator/f;->i:F

    .line 23
    return-void
.end method

.method h(F)V
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/progressindicator/f;->h:F

    .line 3
    const v0, 0x45bb8000    # 6000.0f

    .line 6
    mul-float/2addr p1, v0

    .line 7
    float-to-int p1, p1

    .line 8
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/f;->x(I)V

    .line 11
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/f;->u(I)V

    .line 14
    iget-object p1, p0, Lcom/google/android/material/progressindicator/l;->a:Lcom/google/android/material/progressindicator/m;

    .line 16
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 19
    return-void
.end method

.method i()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/f;->t()V

    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/f;->g()V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/progressindicator/f;->c:Landroid/animation/ObjectAnimator;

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
    iput-object v0, p0, Lcom/google/android/material/progressindicator/f;->j:Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 4
    return-void
.end method

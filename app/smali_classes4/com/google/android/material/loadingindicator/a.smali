.class Lcom/google/android/material/loadingindicator/a;
.super Ljava/lang/Object;
.source "LoadingIndicatorAnimatorDelegate.java"


# static fields
.field private static final i:I = 0x28a

.field private static final j:I = 0x32

.field private static final k:I = 0x5a

.field private static final l:F = 200.0f

.field private static final m:F = 0.6f

.field private static final n:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lcom/google/android/material/loadingindicator/a;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private static final o:Landroidx/dynamicanimation/animation/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/dynamicanimation/animation/j<",
            "Lcom/google/android/material/loadingindicator/a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private a:I

.field private b:F

.field private c:F

.field private d:Landroid/animation/ObjectAnimator;

.field private e:Landroidx/dynamicanimation/animation/n;

.field f:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field g:Lcom/google/android/material/loadingindicator/b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field h:Lcom/google/android/material/loadingindicator/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/loadingindicator/a$b;

    .line 3
    const-class v1, Ljava/lang/Float;

    .line 5
    const-string v2, "animationFraction"

    .line 7
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 10
    sput-object v0, Lcom/google/android/material/loadingindicator/a;->n:Landroid/util/Property;

    .line 12
    new-instance v0, Lcom/google/android/material/loadingindicator/a$c;

    .line 14
    const-string v1, "morphFactor"

    .line 16
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 19
    sput-object v0, Lcom/google/android/material/loadingindicator/a;->o:Landroidx/dynamicanimation/animation/j;

    .line 21
    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;)V
    .locals 0
    .param p1    # Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/a;->f:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 6
    new-instance p1, Lcom/google/android/material/loadingindicator/c$a;

    .line 8
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/a;->h:Lcom/google/android/material/loadingindicator/c$a;

    .line 13
    return-void
.end method

.method static synthetic a(Lcom/google/android/material/loadingindicator/a;)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/loadingindicator/a;->a:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Lcom/google/android/material/loadingindicator/a;->a:I

    .line 7
    return v0
.end method

.method static synthetic b(Lcom/google/android/material/loadingindicator/a;)Landroidx/dynamicanimation/animation/n;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/loadingindicator/a;->e:Landroidx/dynamicanimation/animation/n;

    .line 3
    return-object p0
.end method

.method static c(Lcom/google/android/material/loadingindicator/a;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/loadingindicator/a;->b:F

    .line 3
    return p0
.end method

.method static d(Lcom/google/android/material/loadingindicator/a;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/loadingindicator/a;->c:F

    .line 3
    return p0
.end method

.method private f()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/loadingindicator/a;->b:F

    .line 3
    return v0
.end method

.method private g()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/loadingindicator/a;->c:F

    .line 3
    return v0
.end method

.method private i()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->e:Landroidx/dynamicanimation/animation/n;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/dynamicanimation/animation/n;

    .line 7
    sget-object v1, Lcom/google/android/material/loadingindicator/a;->o:Landroidx/dynamicanimation/animation/j;

    .line 9
    invoke-direct {v0, p0, v1}, Landroidx/dynamicanimation/animation/n;-><init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/j;)V

    .line 12
    new-instance v1, Landroidx/dynamicanimation/animation/o;

    .line 14
    invoke-direct {v1}, Landroidx/dynamicanimation/animation/o;-><init>()V

    .line 17
    const/high16 v2, 0x43480000    # 200.0f

    .line 19
    invoke-virtual {v1, v2}, Landroidx/dynamicanimation/animation/o;->i(F)Landroidx/dynamicanimation/animation/o;

    .line 22
    const v2, 0x3f19999a    # 0.6f

    .line 25
    invoke-virtual {v1, v2}, Landroidx/dynamicanimation/animation/o;->g(F)Landroidx/dynamicanimation/animation/o;

    .line 28
    invoke-virtual {v0, v1}, Landroidx/dynamicanimation/animation/n;->G(Landroidx/dynamicanimation/animation/o;)Landroidx/dynamicanimation/animation/n;

    .line 31
    const v1, 0x3c23d70a    # 0.01f

    .line 34
    invoke-virtual {v0, v1}, Landroidx/dynamicanimation/animation/h;->t(F)Landroidx/dynamicanimation/animation/h;

    .line 37
    iput-object v0, p0, Lcom/google/android/material/loadingindicator/a;->e:Landroidx/dynamicanimation/animation/n;

    .line 39
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->d:Landroid/animation/ObjectAnimator;

    .line 41
    if-nez v0, :cond_1

    .line 43
    sget-object v0, Lcom/google/android/material/loadingindicator/a;->n:Landroid/util/Property;

    .line 45
    const/4 v1, 0x2

    .line 46
    new-array v1, v1, [F

    .line 48
    fill-array-data v1, :array_0

    .line 51
    invoke-static {p0, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/google/android/material/loadingindicator/a;->d:Landroid/animation/ObjectAnimator;

    .line 57
    const-wide/16 v1, 0x28a

    .line 59
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 62
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->d:Landroid/animation/ObjectAnimator;

    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 68
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->d:Landroid/animation/ObjectAnimator;

    .line 70
    const/4 v1, -0x1

    .line 71
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 74
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->d:Landroid/animation/ObjectAnimator;

    .line 76
    new-instance v1, Lcom/google/android/material/loadingindicator/a$a;

    .line 78
    invoke-direct {v1, p0}, Lcom/google/android/material/loadingindicator/a$a;-><init>(Lcom/google/android/material/loadingindicator/a;)V

    .line 81
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 84
    :cond_1
    return-void

    .line 48
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private p(I)V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/loadingindicator/a;->a:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    int-to-float v0, v0

    .line 6
    iget v1, p0, Lcom/google/android/material/loadingindicator/a;->c:F

    .line 8
    sub-float/2addr v1, v0

    .line 9
    int-to-float p1, p1

    .line 10
    const v2, 0x44228000    # 650.0f

    .line 13
    div-float/2addr p1, v2

    .line 14
    const/high16 v2, 0x3f800000    # 1.0f

    .line 16
    cmpl-float v2, p1, v2

    .line 18
    if-nez v2, :cond_0

    .line 20
    const/4 p1, 0x0

    .line 21
    :cond_0
    iget-object v2, p0, Lcom/google/android/material/loadingindicator/a;->h:Lcom/google/android/material/loadingindicator/c$a;

    .line 23
    const/high16 v3, 0x430c0000    # 140.0f

    .line 25
    mul-float/2addr v0, v3

    .line 26
    const/high16 v3, 0x42480000    # 50.0f

    .line 28
    mul-float/2addr p1, v3

    .line 29
    add-float/2addr p1, v0

    .line 30
    const/high16 v0, 0x42b40000    # 90.0f

    .line 32
    mul-float/2addr v1, v0

    .line 33
    add-float/2addr v1, p1

    .line 34
    const/high16 p1, 0x43b40000    # 360.0f

    .line 36
    rem-float/2addr v1, p1

    .line 37
    iput v1, v2, Lcom/google/android/material/loadingindicator/c$a;->c:F

    .line 39
    return-void
.end method

.method private q()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->h:Lcom/google/android/material/loadingindicator/c$a;

    .line 3
    iget v1, p0, Lcom/google/android/material/loadingindicator/a;->c:F

    .line 5
    iput v1, v0, Lcom/google/android/material/loadingindicator/c$a;->b:F

    .line 7
    iget v1, p0, Lcom/google/android/material/loadingindicator/a;->a:I

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 11
    iget-object v2, p0, Lcom/google/android/material/loadingindicator/a;->f:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 13
    iget-object v2, v2, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->e:[I

    .line 15
    array-length v3, v2

    .line 16
    rem-int/2addr v1, v3

    .line 17
    add-int/lit8 v3, v1, 0x1

    .line 19
    array-length v4, v2

    .line 20
    rem-int/2addr v3, v4

    .line 21
    aget v1, v2, v1

    .line 23
    aget v2, v2, v3

    .line 25
    invoke-static {}, Lcom/google/android/material/animation/e;->b()Lcom/google/android/material/animation/e;

    .line 28
    move-result-object v3

    .line 29
    iget v4, p0, Lcom/google/android/material/loadingindicator/a;->c:F

    .line 31
    iget v5, p0, Lcom/google/android/material/loadingindicator/a;->a:I

    .line 33
    add-int/lit8 v5, v5, -0x1

    .line 35
    int-to-float v5, v5

    .line 36
    sub-float/2addr v4, v5

    .line 37
    const/4 v5, 0x0

    .line 38
    const/high16 v6, 0x3f800000    # 1.0f

    .line 40
    invoke-static {v4, v5, v6}, Lo1/a;->d(FFF)F

    .line 43
    move-result v4

    .line 44
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    move-result-object v1

    .line 48
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v3, v4, v1, v2}, Lcom/google/android/material/animation/e;->a(FLjava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 59
    move-result v1

    .line 60
    iput v1, v0, Lcom/google/android/material/loadingindicator/c$a;->a:I

    .line 62
    return-void
.end method


# virtual methods
.method e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->d:Landroid/animation/ObjectAnimator;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->e:Landroidx/dynamicanimation/animation/n;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/n;->H()V

    .line 15
    :cond_1
    return-void
.end method

.method h()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/loadingindicator/a;->k()V

    .line 4
    return-void
.end method

.method protected j(Lcom/google/android/material/loadingindicator/b;)V
    .locals 0
    .param p1    # Lcom/google/android/material/loadingindicator/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/a;->g:Lcom/google/android/material/loadingindicator/b;

    .line 3
    return-void
.end method

.method k()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/google/android/material/loadingindicator/a;->a:I

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/google/android/material/loadingindicator/a;->m(F)V

    .line 8
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->h:Lcom/google/android/material/loadingindicator/c$a;

    .line 10
    iget-object v1, p0, Lcom/google/android/material/loadingindicator/a;->f:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 12
    iget-object v1, v1, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->e:[I

    .line 14
    const/4 v2, 0x0

    .line 15
    aget v1, v1, v2

    .line 17
    iput v1, v0, Lcom/google/android/material/loadingindicator/c$a;->a:I

    .line 19
    return-void
.end method

.method l(F)V
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/loadingindicator/a;->b:F

    .line 3
    const v0, 0x44228000    # 650.0f

    .line 6
    mul-float/2addr p1, v0

    .line 7
    float-to-int p1, p1

    .line 8
    invoke-direct {p0, p1}, Lcom/google/android/material/loadingindicator/a;->p(I)V

    .line 11
    iget-object p1, p0, Lcom/google/android/material/loadingindicator/a;->g:Lcom/google/android/material/loadingindicator/b;

    .line 13
    if-eqz p1, :cond_0

    .line 15
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 18
    :cond_0
    return-void
.end method

.method m(F)V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/loadingindicator/a;->c:F

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/loadingindicator/a;->q()V

    .line 6
    iget-object p1, p0, Lcom/google/android/material/loadingindicator/a;->g:Lcom/google/android/material/loadingindicator/b;

    .line 8
    if-eqz p1, :cond_0

    .line 10
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 13
    :cond_0
    return-void
.end method

.method n(I)V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/loadingindicator/a;->a:I

    .line 3
    return-void
.end method

.method o()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/loadingindicator/a;->i()V

    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/loadingindicator/a;->k()V

    .line 7
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->e:Landroidx/dynamicanimation/animation/n;

    .line 9
    iget v1, p0, Lcom/google/android/material/loadingindicator/a;->a:I

    .line 11
    int-to-float v1, v1

    .line 12
    invoke-virtual {v0, v1}, Landroidx/dynamicanimation/animation/n;->C(F)V

    .line 15
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/a;->d:Landroid/animation/ObjectAnimator;

    .line 17
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    .line 20
    return-void
.end method

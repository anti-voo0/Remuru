.class public final Lcom/google/android/material/progressindicator/i;
.super Lcom/google/android/material/progressindicator/j;
.source "DeterminateDrawable.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lcom/google/android/material/progressindicator/c;",
        ">",
        "Lcom/google/android/material/progressindicator/j;"
    }
.end annotation


# static fields
.field static final E:I = 0x2710

.field static final F:F = 0.1f

.field static final G:F = 0.9f

.field private static final H:F = 50.0f

.field static final I:F = 0.01f

.field private static final L:I = 0x3e8

.field private static final M:I = 0x1f4

.field private static final Q:Landroidx/dynamicanimation/animation/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/dynamicanimation/animation/j<",
            "Lcom/google/android/material/progressindicator/i<",
            "*>;>;"
        }
    .end annotation
.end field


# instance fields
.field private A:Landroid/animation/ValueAnimator;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private B:Landroid/animation/TimeInterpolator;

.field private C:Landroid/animation/TimeInterpolator;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private D:Landroid/animation/TimeInterpolator;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private u:Lcom/google/android/material/progressindicator/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/progressindicator/k<",
            "TS;>;"
        }
    .end annotation
.end field

.field private final v:Landroidx/dynamicanimation/animation/n;

.field private final w:Lcom/google/android/material/progressindicator/k$a;

.field private x:F

.field private y:Z

.field private final z:Landroid/animation/ValueAnimator;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/progressindicator/i$a;

    .line 3
    const-string v1, "indicatorLevel"

    .line 5
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 8
    sput-object v0, Lcom/google/android/material/progressindicator/i;->Q:Landroidx/dynamicanimation/animation/j;

    .line 10
    return-void
.end method

.method constructor <init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;Lcom/google/android/material/progressindicator/k;)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/progressindicator/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/progressindicator/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/progressindicator/c;",
            "Lcom/google/android/material/progressindicator/k<",
            "TS;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/progressindicator/j;-><init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;)V

    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/google/android/material/progressindicator/i;->y:Z

    .line 7
    iput-object p3, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 9
    new-instance p1, Lcom/google/android/material/progressindicator/k$a;

    .line 11
    invoke-direct {p1}, Lcom/google/android/material/progressindicator/k$a;-><init>()V

    .line 14
    iput-object p1, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 16
    const/4 p3, 0x1

    .line 17
    iput-boolean p3, p1, Lcom/google/android/material/progressindicator/k$a;->h:Z

    .line 19
    new-instance p1, Landroidx/dynamicanimation/animation/n;

    .line 21
    sget-object v0, Lcom/google/android/material/progressindicator/i;->Q:Landroidx/dynamicanimation/animation/j;

    .line 23
    invoke-direct {p1, p0, v0}, Landroidx/dynamicanimation/animation/n;-><init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/j;)V

    .line 26
    iput-object p1, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 28
    new-instance v0, Landroidx/dynamicanimation/animation/o;

    .line 30
    invoke-direct {v0}, Landroidx/dynamicanimation/animation/o;-><init>()V

    .line 33
    const/high16 v1, 0x3f800000    # 1.0f

    .line 35
    invoke-virtual {v0, v1}, Landroidx/dynamicanimation/animation/o;->g(F)Landroidx/dynamicanimation/animation/o;

    .line 38
    const/high16 v2, 0x42480000    # 50.0f

    .line 40
    invoke-virtual {v0, v2}, Landroidx/dynamicanimation/animation/o;->i(F)Landroidx/dynamicanimation/animation/o;

    .line 43
    invoke-virtual {p1, v0}, Landroidx/dynamicanimation/animation/n;->G(Landroidx/dynamicanimation/animation/o;)Landroidx/dynamicanimation/animation/n;

    .line 46
    new-instance p1, Landroid/animation/ValueAnimator;

    .line 48
    invoke-direct {p1}, Landroid/animation/ValueAnimator;-><init>()V

    .line 51
    iput-object p1, p0, Lcom/google/android/material/progressindicator/i;->z:Landroid/animation/ValueAnimator;

    .line 53
    const-wide/16 v2, 0x3e8

    .line 55
    invoke-virtual {p1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 58
    const/4 v0, 0x2

    .line 59
    new-array v0, v0, [F

    .line 61
    fill-array-data v0, :array_0

    .line 64
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 67
    const/4 v0, -0x1

    .line 68
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 71
    new-instance v0, Lcom/google/android/material/progressindicator/h;

    .line 73
    invoke-direct {v0, p0, p2}, Lcom/google/android/material/progressindicator/h;-><init>(Lcom/google/android/material/progressindicator/i;Lcom/google/android/material/progressindicator/c;)V

    .line 76
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 79
    invoke-virtual {p2, p3}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 82
    move-result p3

    .line 83
    if-eqz p3, :cond_0

    .line 85
    iget p2, p2, Lcom/google/android/material/progressindicator/c;->m:I

    .line 87
    if-eqz p2, :cond_0

    .line 89
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 92
    :cond_0
    invoke-virtual {p0, v1}, Lcom/google/android/material/progressindicator/j;->s(F)V

    .line 95
    return-void

    .line 61
    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public static synthetic B(Lcom/google/android/material/progressindicator/i;Lcom/google/android/material/progressindicator/c;Landroid/animation/ValueAnimator;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const/4 p2, 0x1

    .line 5
    invoke-virtual {p1, p2}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    iget p1, p1, Lcom/google/android/material/progressindicator/c;->m:I

    .line 13
    if-eqz p1, :cond_0

    .line 15
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 24
    :cond_0
    return-void
.end method

.method public static synthetic C(Lcom/google/android/material/progressindicator/i;Landroid/animation/ValueAnimator;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 3
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->B:Landroid/animation/TimeInterpolator;

    .line 5
    iget-object p0, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 7
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 10
    move-result p0

    .line 11
    invoke-interface {v0, p0}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 14
    move-result p0

    .line 15
    iput p0, p1, Lcom/google/android/material/progressindicator/k$a;->e:F

    .line 17
    return-void
.end method

.method static D(Lcom/google/android/material/progressindicator/i;)F
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 3
    iget p0, p0, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 5
    return p0
.end method

.method static synthetic E(Lcom/google/android/material/progressindicator/i;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/i;->V(F)V

    .line 4
    return-void
.end method

.method static synthetic F(Lcom/google/android/material/progressindicator/i;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/i;->Q(I)V

    .line 4
    return-void
.end method

.method public static H(Landroid/content/Context;Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)Lcom/google/android/material/progressindicator/i;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ")",
            "Lcom/google/android/material/progressindicator/i<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/progressindicator/d;

    .line 3
    invoke-direct {v0, p1}, Lcom/google/android/material/progressindicator/d;-><init>(Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)V

    .line 6
    new-instance v1, Lcom/google/android/material/progressindicator/i;

    .line 8
    invoke-direct {v1, p0, p1, v0}, Lcom/google/android/material/progressindicator/i;-><init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;Lcom/google/android/material/progressindicator/k;)V

    .line 11
    return-object v1
.end method

.method static I(Landroid/content/Context;Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;Lcom/google/android/material/progressindicator/d;)Lcom/google/android/material/progressindicator/i;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/progressindicator/d;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            "Lcom/google/android/material/progressindicator/d;",
            ")",
            "Lcom/google/android/material/progressindicator/i<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/progressindicator/i;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/google/android/material/progressindicator/i;-><init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;Lcom/google/android/material/progressindicator/k;)V

    .line 6
    return-object v0
.end method

.method public static J(Landroid/content/Context;Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)Lcom/google/android/material/progressindicator/i;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ")",
            "Lcom/google/android/material/progressindicator/i<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/progressindicator/n;

    .line 3
    invoke-direct {v0, p1}, Lcom/google/android/material/progressindicator/n;-><init>(Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)V

    .line 6
    new-instance v1, Lcom/google/android/material/progressindicator/i;

    .line 8
    invoke-direct {v1, p0, p1, v0}, Lcom/google/android/material/progressindicator/i;-><init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;Lcom/google/android/material/progressindicator/k;)V

    .line 11
    return-object v1
.end method

.method static K(Landroid/content/Context;Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;Lcom/google/android/material/progressindicator/n;)Lcom/google/android/material/progressindicator/i;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/progressindicator/n;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            "Lcom/google/android/material/progressindicator/n;",
            ")",
            "Lcom/google/android/material/progressindicator/i<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/progressindicator/i;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/google/android/material/progressindicator/i;-><init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;Lcom/google/android/material/progressindicator/k;)V

    .line 6
    return-object v0
.end method

.method private L(I)F
    .locals 3

    .prologue
    .line 1
    int-to-float p1, p1

    .line 2
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 4
    iget v1, v0, Lcom/google/android/material/progressindicator/c;->o:F

    .line 6
    const v2, 0x461c4000    # 10000.0f

    .line 9
    mul-float/2addr v1, v2

    .line 10
    cmpl-float v1, p1, v1

    .line 12
    if-ltz v1, :cond_0

    .line 14
    iget v0, v0, Lcom/google/android/material/progressindicator/c;->p:F

    .line 16
    mul-float/2addr v0, v2

    .line 17
    cmpg-float p1, p1, v0

    .line 19
    if-gtz p1, :cond_0

    .line 21
    const/high16 p1, 0x3f800000    # 1.0f

    .line 23
    return p1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method private N()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 3
    iget v0, v0, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 5
    return v0
.end method

.method private P()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->a:Landroid/content/Context;

    .line 8
    sget v1, Lk5/a$c;->ga:I

    .line 10
    sget-object v2, Lcom/google/android/material/animation/c;->a:Landroid/animation/TimeInterpolator;

    .line 12
    invoke-static {v0, v1, v2}, Lcom/google/android/material/motion/k;->g(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/google/android/material/progressindicator/i;->C:Landroid/animation/TimeInterpolator;

    .line 18
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->a:Landroid/content/Context;

    .line 20
    sget v1, Lk5/a$c;->Y9:I

    .line 22
    invoke-static {v0, v1, v2}, Lcom/google/android/material/motion/k;->g(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/google/android/material/progressindicator/i;->D:Landroid/animation/TimeInterpolator;

    .line 28
    new-instance v0, Landroid/animation/ValueAnimator;

    .line 30
    invoke-direct {v0}, Landroid/animation/ValueAnimator;-><init>()V

    .line 33
    iput-object v0, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 35
    const-wide/16 v1, 0x1f4

    .line 37
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 40
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 42
    const/4 v1, 0x2

    .line 43
    new-array v1, v1, [F

    .line 45
    fill-array-data v1, :array_0

    .line 48
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 51
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 57
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 59
    new-instance v1, Lcom/google/android/material/progressindicator/g;

    .line 61
    invoke-direct {v1, p0}, Lcom/google/android/material/progressindicator/g;-><init>(Lcom/google/android/material/progressindicator/i;)V

    .line 64
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 67
    return-void

    .line 45
    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private Q(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/i;->P()V

    .line 14
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/i;->L(I)F

    .line 17
    move-result p1

    .line 18
    iget v0, p0, Lcom/google/android/material/progressindicator/i;->x:F

    .line 20
    cmpl-float v0, p1, v0

    .line 22
    if-eqz v0, :cond_3

    .line 24
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 26
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 34
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 37
    :cond_1
    iput p1, p0, Lcom/google/android/material/progressindicator/i;->x:F

    .line 39
    const/high16 v0, 0x3f800000    # 1.0f

    .line 41
    cmpl-float p1, p1, v0

    .line 43
    if-nez p1, :cond_2

    .line 45
    iget-object p1, p0, Lcom/google/android/material/progressindicator/i;->C:Landroid/animation/TimeInterpolator;

    .line 47
    iput-object p1, p0, Lcom/google/android/material/progressindicator/i;->B:Landroid/animation/TimeInterpolator;

    .line 49
    iget-object p1, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 51
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 54
    return-void

    .line 55
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/progressindicator/i;->D:Landroid/animation/TimeInterpolator;

    .line 57
    iput-object p1, p0, Lcom/google/android/material/progressindicator/i;->B:Landroid/animation/TimeInterpolator;

    .line 59
    iget-object p1, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 61
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->reverse()V

    .line 64
    return-void

    .line 65
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->A:Landroid/animation/ValueAnimator;

    .line 67
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_4

    .line 73
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/i;->S(F)V

    .line 76
    :cond_4
    :goto_0
    return-void
.end method

.method private S(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 3
    iput p1, v0, Lcom/google/android/material/progressindicator/k$a;->e:F

    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 8
    return-void
.end method

.method private V(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 3
    iput p1, v0, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 8
    return-void
.end method

.method private a0()V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 16
    move-result v1

    .line 17
    if-lez v0, :cond_2

    .line 19
    if-gtz v1, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v2, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 24
    instance-of v2, v2, Lcom/google/android/material/progressindicator/n;

    .line 26
    if-eqz v2, :cond_1

    .line 28
    iget-object v1, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 30
    const v2, 0x461c4000    # 10000.0f

    .line 33
    int-to-float v0, v0

    .line 34
    div-float/2addr v2, v0

    .line 35
    invoke-virtual {v1, v2}, Landroidx/dynamicanimation/animation/h;->t(F)Landroidx/dynamicanimation/animation/h;

    .line 38
    return-void

    .line 39
    :cond_1
    iget-object v2, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 41
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 44
    move-result v0

    .line 45
    int-to-double v0, v0

    .line 46
    const-wide v3, 0x400921fb54442d18L    # Math.PI

    .line 51
    mul-double/2addr v0, v3

    .line 52
    const-wide v3, 0x40c3880000000000L    # 10000.0

    .line 57
    div-double/2addr v3, v0

    .line 58
    double-to-float v0, v3

    .line 59
    invoke-virtual {v2, v0}, Landroidx/dynamicanimation/animation/h;->t(F)Landroidx/dynamicanimation/animation/h;

    .line 62
    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method A(ZZZ)Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/android/material/progressindicator/j;->A(ZZZ)Z

    .line 4
    move-result p1

    .line 5
    iget-object p2, p0, Lcom/google/android/material/progressindicator/j;->c:Lcom/google/android/material/progressindicator/a;

    .line 7
    iget-object p3, p0, Lcom/google/android/material/progressindicator/j;->a:Landroid/content/Context;

    .line 9
    invoke-virtual {p3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p2, p3}, Lcom/google/android/material/progressindicator/a;->a(Landroid/content/ContentResolver;)F

    .line 16
    move-result p2

    .line 17
    const/4 p3, 0x0

    .line 18
    cmpl-float p3, p2, p3

    .line 20
    if-nez p3, :cond_0

    .line 22
    const/4 p2, 0x1

    .line 23
    iput-boolean p2, p0, Lcom/google/android/material/progressindicator/i;->y:Z

    .line 25
    return p1

    .line 26
    :cond_0
    const/4 p3, 0x0

    .line 27
    iput-boolean p3, p0, Lcom/google/android/material/progressindicator/i;->y:Z

    .line 29
    iget-object p3, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 31
    invoke-virtual {p3}, Landroidx/dynamicanimation/animation/n;->E()Landroidx/dynamicanimation/animation/o;

    .line 34
    move-result-object p3

    .line 35
    const/high16 v0, 0x42480000    # 50.0f

    .line 37
    div-float/2addr v0, p2

    .line 38
    invoke-virtual {p3, v0}, Landroidx/dynamicanimation/animation/o;->i(F)Landroidx/dynamicanimation/animation/o;

    .line 41
    return p1
.end method

.method public G(Landroidx/dynamicanimation/animation/h$q;)V
    .locals 1
    .param p1    # Landroidx/dynamicanimation/animation/h$q;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/dynamicanimation/animation/h;->b(Landroidx/dynamicanimation/animation/h$q;)Landroidx/dynamicanimation/animation/h;

    .line 6
    return-void
.end method

.method M()Lcom/google/android/material/progressindicator/k;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/material/progressindicator/k<",
            "TS;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 3
    return-object v0
.end method

.method public O()Landroidx/dynamicanimation/animation/o;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 3
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/n;->E()Landroidx/dynamicanimation/animation/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public R(Landroidx/dynamicanimation/animation/h$q;)V
    .locals 1
    .param p1    # Landroidx/dynamicanimation/animation/h$q;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/dynamicanimation/animation/h;->n(Landroidx/dynamicanimation/animation/h$q;)V

    .line 6
    return-void
.end method

.method T(Lcom/google/android/material/progressindicator/k;)V
    .locals 0
    .param p1    # Lcom/google/android/material/progressindicator/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/progressindicator/k<",
            "TS;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 3
    return-void
.end method

.method U(Z)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->z:Landroid/animation/ValueAnimator;

    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object p1, p0, Lcom/google/android/material/progressindicator/i;->z:Landroid/animation/ValueAnimator;

    .line 13
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 16
    return-void

    .line 17
    :cond_0
    if-nez p1, :cond_1

    .line 19
    iget-object p1, p0, Lcom/google/android/material/progressindicator/i;->z:Landroid/animation/ValueAnimator;

    .line 21
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    iget-object p1, p0, Lcom/google/android/material/progressindicator/i;->z:Landroid/animation/ValueAnimator;

    .line 29
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 32
    :cond_1
    return-void
.end method

.method W(F)V
    .locals 1

    .prologue
    .line 1
    const v0, 0x461c4000    # 10000.0f

    .line 4
    mul-float/2addr p1, v0

    .line 5
    float-to-int p1, p1

    .line 6
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 9
    return-void
.end method

.method public X(Landroidx/dynamicanimation/animation/o;)V
    .locals 1
    .param p1    # Landroidx/dynamicanimation/animation/o;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/dynamicanimation/animation/n;->G(Landroidx/dynamicanimation/animation/o;)Landroidx/dynamicanimation/animation/n;

    .line 6
    return-void
.end method

.method Y(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 3
    iput p1, v0, Lcom/google/android/material/progressindicator/c;->p:F

    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 8
    return-void
.end method

.method Z(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 3
    iput p1, v0, Lcom/google/android/material/progressindicator/c;->o:F

    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 8
    return-void
.end method

.method public bridge synthetic b(Landroidx/vectordrawable/graphics/drawable/b$a;)Z
    .locals 0
    .param p1    # Landroidx/vectordrawable/graphics/drawable/b$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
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
    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/j;->b(Landroidx/vectordrawable/graphics/drawable/b$a;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic c(Landroidx/vectordrawable/graphics/drawable/b$a;)V
    .locals 0
    .param p1    # Landroidx/vectordrawable/graphics/drawable/b$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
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
    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/j;->c(Landroidx/vectordrawable/graphics/drawable/b$a;)V

    .line 4
    return-void
.end method

.method public bridge synthetic d()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->d()V

    .line 4
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 9
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/Rect;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_3

    .line 11
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_3

    .line 17
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->p:Landroid/graphics/Rect;

    .line 19
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    goto/16 :goto_3

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 30
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 32
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/j;->k()F

    .line 39
    move-result v3

    .line 40
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->q()Z

    .line 43
    move-result v4

    .line 44
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->p()Z

    .line 47
    move-result v5

    .line 48
    move-object v1, p1

    .line 49
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/progressindicator/k;->h(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V

    .line 52
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 54
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/j;->m()F

    .line 57
    move-result v1

    .line 58
    iput v1, v0, Lcom/google/android/material/progressindicator/k$a;->f:F

    .line 60
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 62
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 64
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 67
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 69
    const/4 v1, 0x1

    .line 70
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 73
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 75
    iget-object v1, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 77
    iget-object v2, v1, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 79
    const/4 v8, 0x0

    .line 80
    aget v2, v2, v8

    .line 82
    iput v2, v0, Lcom/google/android/material/progressindicator/k$a;->c:I

    .line 84
    iget v2, v1, Lcom/google/android/material/progressindicator/c;->i:I

    .line 86
    if-lez v2, :cond_2

    .line 88
    iget-object v1, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 90
    instance-of v1, v1, Lcom/google/android/material/progressindicator/n;

    .line 92
    if-eqz v1, :cond_1

    .line 94
    :goto_0
    move v7, v2

    .line 95
    goto :goto_1

    .line 96
    :cond_1
    int-to-float v1, v2

    .line 97
    iget v0, v0, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 99
    const/4 v2, 0x0

    .line 100
    const v3, 0x3c23d70a    # 0.01f

    .line 103
    invoke-static {v0, v2, v3}, Lo1/a;->d(FFF)F

    .line 106
    move-result v0

    .line 107
    mul-float/2addr v0, v1

    .line 108
    div-float/2addr v0, v3

    .line 109
    float-to-int v2, v0

    .line 110
    goto :goto_0

    .line 111
    :goto_1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 113
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 115
    iget-object v1, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 117
    iget v3, v1, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 119
    iget-object v1, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 121
    iget v5, v1, Lcom/google/android/material/progressindicator/c;->f:I

    .line 123
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->getAlpha()I

    .line 126
    move-result v6

    .line 127
    const/high16 v4, 0x3f800000    # 1.0f

    .line 129
    move-object v1, p1

    .line 130
    invoke-virtual/range {v0 .. v7}, Lcom/google/android/material/progressindicator/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 133
    goto :goto_2

    .line 134
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 136
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 138
    iget v5, v1, Lcom/google/android/material/progressindicator/c;->f:I

    .line 140
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->getAlpha()I

    .line 143
    move-result v6

    .line 144
    const/4 v3, 0x0

    .line 145
    const/high16 v4, 0x3f800000    # 1.0f

    .line 147
    const/4 v7, 0x0

    .line 148
    move-object v1, p1

    .line 149
    invoke-virtual/range {v0 .. v7}, Lcom/google/android/material/progressindicator/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 152
    :goto_2
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 154
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 156
    iget-object v3, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 158
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->getAlpha()I

    .line 161
    move-result v4

    .line 162
    invoke-virtual {v0, p1, v2, v3, v4}, Lcom/google/android/material/progressindicator/k;->c(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$a;I)V

    .line 165
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 167
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 169
    iget-object v3, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 171
    iget-object v3, v3, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 173
    aget v3, v3, v8

    .line 175
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->getAlpha()I

    .line 178
    move-result v4

    .line 179
    invoke-virtual {v0, p1, v2, v3, v4}, Lcom/google/android/material/progressindicator/k;->b(Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    .line 182
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 185
    :cond_3
    :goto_3
    return-void
.end method

.method public bridge synthetic getAlpha()I
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->getAlpha()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/progressindicator/k;->e()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->u:Lcom/google/android/material/progressindicator/k;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/progressindicator/k;->f()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic getOpacity()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public bridge synthetic isRunning()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->isRunning()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public jumpToCurrentState()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 3
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/n;->H()V

    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLevel()I

    .line 9
    move-result v0

    .line 10
    int-to-float v0, v0

    .line 11
    const v1, 0x461c4000    # 10000.0f

    .line 14
    div-float/2addr v0, v1

    .line 15
    invoke-direct {p0, v0}, Lcom/google/android/material/progressindicator/i;->V(F)V

    .line 18
    return-void
.end method

.method public n()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0, v0}, Lcom/google/android/material/progressindicator/i;->z(ZZZ)Z

    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method protected onLevelChange(I)Z
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/i;->L(I)F

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/google/android/material/progressindicator/i;->y:Z

    .line 7
    const v2, 0x461c4000    # 10000.0f

    .line 10
    if-eqz v1, :cond_0

    .line 12
    iget-object v1, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 14
    invoke-virtual {v1}, Landroidx/dynamicanimation/animation/n;->H()V

    .line 17
    int-to-float p1, p1

    .line 18
    div-float/2addr p1, v2

    .line 19
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/i;->V(F)V

    .line 22
    invoke-direct {p0, v0}, Lcom/google/android/material/progressindicator/i;->S(F)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/i;->a0()V

    .line 29
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 31
    iget-object v1, p0, Lcom/google/android/material/progressindicator/i;->w:Lcom/google/android/material/progressindicator/k$a;

    .line 33
    iget v1, v1, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 35
    mul-float/2addr v1, v2

    .line 36
    invoke-virtual {v0, v1}, Landroidx/dynamicanimation/animation/h;->w(F)Landroidx/dynamicanimation/animation/h;

    .line 39
    iget-object v0, p0, Lcom/google/android/material/progressindicator/i;->v:Landroidx/dynamicanimation/animation/n;

    .line 41
    int-to-float p1, p1

    .line 42
    invoke-virtual {v0, p1}, Landroidx/dynamicanimation/animation/n;->C(F)V

    .line 45
    :goto_0
    const/4 p1, 0x1

    .line 46
    return p1
.end method

.method public bridge synthetic p()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->p()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic q()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->q()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic setAlpha(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param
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
    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/j;->setAlpha(I)V

    .line 4
    return-void
.end method

.method public bridge synthetic setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0
    .param p1    # Landroid/graphics/ColorFilter;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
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
    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/j;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 4
    return-void
.end method

.method public setVisible(ZZ)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/material/progressindicator/i;->z(ZZZ)Z

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public bridge synthetic start()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->start()V

    .line 4
    return-void
.end method

.method public bridge synthetic stop()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->stop()V

    .line 4
    return-void
.end method

.method public bridge synthetic z(ZZZ)Z
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/android/material/progressindicator/j;->z(ZZZ)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

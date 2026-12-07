.class abstract Lcom/google/android/material/progressindicator/j;
.super Landroid/graphics/drawable/Drawable;
.source "DrawableWithAnimatedVisibilityChange.java"

# interfaces
.implements Landroidx/vectordrawable/graphics/drawable/b;


# static fields
.field private static final q:F = -1.0f

.field private static final r:Z = false

.field private static final s:I = 0x1f4

.field private static final t:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lcom/google/android/material/progressindicator/j;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field final a:Landroid/content/Context;

.field final b:Lcom/google/android/material/progressindicator/c;

.field c:Lcom/google/android/material/progressindicator/a;

.field private d:Landroid/animation/ValueAnimator;

.field private e:Landroid/animation/ValueAnimator;

.field private f:Z

.field private g:Z

.field private h:F

.field private i:F

.field private j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/vectordrawable/graphics/drawable/b$a;",
            ">;"
        }
    .end annotation
.end field

.field private k:Landroidx/vectordrawable/graphics/drawable/b$a;

.field private l:Z

.field private m:F

.field final n:Landroid/graphics/Paint;

.field private o:I
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
        to = 0xffL
    .end annotation
.end field

.field p:Landroid/graphics/Rect;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/progressindicator/j$c;

    .line 3
    const-class v1, Ljava/lang/Float;

    .line 5
    const-string v2, "growFraction"

    .line 7
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 10
    sput-object v0, Lcom/google/android/material/progressindicator/j;->t:Landroid/util/Property;

    .line 12
    return-void
.end method

.method constructor <init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/progressindicator/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 4
    const/high16 v0, -0x40800000    # -1.0f

    .line 6
    iput v0, p0, Lcom/google/android/material/progressindicator/j;->i:F

    .line 8
    new-instance v0, Landroid/graphics/Paint;

    .line 10
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 13
    iput-object v0, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 15
    iput-object p1, p0, Lcom/google/android/material/progressindicator/j;->a:Landroid/content/Context;

    .line 17
    iput-object p2, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 19
    new-instance p1, Landroid/graphics/Rect;

    .line 21
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 24
    iput-object p1, p0, Lcom/google/android/material/progressindicator/j;->p:Landroid/graphics/Rect;

    .line 26
    new-instance p1, Lcom/google/android/material/progressindicator/a;

    .line 28
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 31
    iput-object p1, p0, Lcom/google/android/material/progressindicator/j;->c:Lcom/google/android/material/progressindicator/a;

    .line 33
    const/16 p1, 0xff

    .line 35
    invoke-virtual {p0, p1}, Lcom/google/android/material/progressindicator/j;->setAlpha(I)V

    .line 38
    return-void
.end method

.method static synthetic a(Lcom/google/android/material/progressindicator/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/j;->i()V

    .line 4
    return-void
.end method

.method static synthetic e(Lcom/google/android/material/progressindicator/j;ZZ)Z
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic f(Lcom/google/android/material/progressindicator/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/j;->h()V

    .line 4
    return-void
.end method

.method private varargs g([Landroid/animation/ValueAnimator;)V
    .locals 4
    .param p1    # [Landroid/animation/ValueAnimator;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/j;->l:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Lcom/google/android/material/progressindicator/j;->l:Z

    .line 6
    array-length v1, p1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 10
    aget-object v3, p1, v2

    .line 12
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->cancel()V

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iput-boolean v0, p0, Lcom/google/android/material/progressindicator/j;->l:Z

    .line 20
    return-void
.end method

.method private h()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->k:Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p0}, Landroidx/vectordrawable/graphics/drawable/b$a;->b(Landroid/graphics/drawable/Drawable;)V

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-boolean v1, p0, Lcom/google/android/material/progressindicator/j;->l:Z

    .line 14
    if-nez v1, :cond_1

    .line 16
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 32
    invoke-virtual {v1, p0}, Landroidx/vectordrawable/graphics/drawable/b$a;->b(Landroid/graphics/drawable/Drawable;)V

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method private i()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->k:Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p0}, Landroidx/vectordrawable/graphics/drawable/b$a;->c(Landroid/graphics/drawable/Drawable;)V

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-boolean v1, p0, Lcom/google/android/material/progressindicator/j;->l:Z

    .line 14
    if-nez v1, :cond_1

    .line 16
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 32
    invoke-virtual {v1, p0}, Landroidx/vectordrawable/graphics/drawable/b$a;->c(Landroid/graphics/drawable/Drawable;)V

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method private varargs j([Landroid/animation/ValueAnimator;)V
    .locals 4
    .param p1    # [Landroid/animation/ValueAnimator;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/j;->l:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Lcom/google/android/material/progressindicator/j;->l:Z

    .line 6
    array-length v1, p1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 10
    aget-object v3, p1, v2

    .line 12
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->end()V

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iput-boolean v0, p0, Lcom/google/android/material/progressindicator/j;->l:Z

    .line 20
    return-void
.end method

.method private o()Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/google/android/material/progressindicator/i;

    .line 3
    return v0
.end method

.method private r()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, Lcom/google/android/material/progressindicator/j;->d:Landroid/animation/ValueAnimator;

    .line 4
    const-wide/16 v2, 0x1f4

    .line 6
    if-nez v1, :cond_0

    .line 8
    sget-object v1, Lcom/google/android/material/progressindicator/j;->t:Landroid/util/Property;

    .line 10
    new-array v4, v0, [F

    .line 12
    fill-array-data v4, :array_0

    .line 15
    invoke-static {p0, v1, v4}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 18
    move-result-object v1

    .line 19
    iput-object v1, p0, Lcom/google/android/material/progressindicator/j;->d:Landroid/animation/ValueAnimator;

    .line 21
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 24
    iget-object v1, p0, Lcom/google/android/material/progressindicator/j;->d:Landroid/animation/ValueAnimator;

    .line 26
    sget-object v4, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 28
    invoke-virtual {v1, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 31
    iget-object v1, p0, Lcom/google/android/material/progressindicator/j;->d:Landroid/animation/ValueAnimator;

    .line 33
    invoke-direct {p0, v1}, Lcom/google/android/material/progressindicator/j;->y(Landroid/animation/ValueAnimator;)V

    .line 36
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/progressindicator/j;->e:Landroid/animation/ValueAnimator;

    .line 38
    if-nez v1, :cond_1

    .line 40
    sget-object v1, Lcom/google/android/material/progressindicator/j;->t:Landroid/util/Property;

    .line 42
    new-array v0, v0, [F

    .line 44
    fill-array-data v0, :array_1

    .line 47
    invoke-static {p0, v1, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lcom/google/android/material/progressindicator/j;->e:Landroid/animation/ValueAnimator;

    .line 53
    invoke-virtual {v0, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 56
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->e:Landroid/animation/ValueAnimator;

    .line 58
    sget-object v1, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 60
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 63
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->e:Landroid/animation/ValueAnimator;

    .line 65
    invoke-direct {p0, v0}, Lcom/google/android/material/progressindicator/j;->t(Landroid/animation/ValueAnimator;)V

    .line 68
    :cond_1
    return-void

    .line 12
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 44
    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method private t(Landroid/animation/ValueAnimator;)V
    .locals 1
    .param p1    # Landroid/animation/ValueAnimator;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->e:Landroid/animation/ValueAnimator;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    const-string v0, "Cannot set hideAnimator while the current hideAnimator is running."

    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/google/android/material/progressindicator/j;->e:Landroid/animation/ValueAnimator;

    .line 22
    new-instance v0, Lcom/google/android/material/progressindicator/j$b;

    .line 24
    invoke-direct {v0, p0}, Lcom/google/android/material/progressindicator/j$b;-><init>(Lcom/google/android/material/progressindicator/j;)V

    .line 27
    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 30
    return-void
.end method

.method private y(Landroid/animation/ValueAnimator;)V
    .locals 1
    .param p1    # Landroid/animation/ValueAnimator;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->d:Landroid/animation/ValueAnimator;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    const-string v0, "Cannot set showAnimator while the current showAnimator is running."

    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/google/android/material/progressindicator/j;->d:Landroid/animation/ValueAnimator;

    .line 22
    new-instance v0, Lcom/google/android/material/progressindicator/j$a;

    .line 24
    invoke-direct {v0, p0}, Lcom/google/android/material/progressindicator/j$a;-><init>(Lcom/google/android/material/progressindicator/j;)V

    .line 27
    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 30
    return-void
.end method


# virtual methods
.method A(ZZZ)Z
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/j;->r()V

    .line 4
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 11
    if-nez p1, :cond_0

    .line 13
    goto :goto_3

    .line 14
    :cond_0
    if-eqz p1, :cond_1

    .line 16
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->d:Landroid/animation/ValueAnimator;

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->e:Landroid/animation/ValueAnimator;

    .line 21
    :goto_0
    if-eqz p1, :cond_2

    .line 23
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->e:Landroid/animation/ValueAnimator;

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->d:Landroid/animation/ValueAnimator;

    .line 28
    :goto_1
    if-nez p3, :cond_5

    .line 30
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_3

    .line 36
    filled-new-array {v2}, [Landroid/animation/ValueAnimator;

    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p0, p2}, Lcom/google/android/material/progressindicator/j;->g([Landroid/animation/ValueAnimator;)V

    .line 43
    :cond_3
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_4

    .line 49
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->end()V

    .line 52
    goto :goto_2

    .line 53
    :cond_4
    filled-new-array {v0}, [Landroid/animation/ValueAnimator;

    .line 56
    move-result-object p2

    .line 57
    invoke-direct {p0, p2}, Lcom/google/android/material/progressindicator/j;->j([Landroid/animation/ValueAnimator;)V

    .line 60
    :goto_2
    invoke-super {p0, p1, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 63
    move-result p1

    .line 64
    return p1

    .line 65
    :cond_5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 68
    move-result p3

    .line 69
    if-eqz p3, :cond_6

    .line 71
    :goto_3
    return v1

    .line 72
    :cond_6
    if-eqz p1, :cond_7

    .line 74
    invoke-super {p0, p1, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 77
    move-result p3

    .line 78
    if-eqz p3, :cond_8

    .line 80
    :cond_7
    const/4 v1, 0x1

    .line 81
    :cond_8
    if-eqz p1, :cond_9

    .line 83
    iget-object p1, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 85
    invoke-virtual {p1}, Lcom/google/android/material/progressindicator/c;->d()Z

    .line 88
    move-result p1

    .line 89
    goto :goto_4

    .line 90
    :cond_9
    iget-object p1, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 92
    invoke-virtual {p1}, Lcom/google/android/material/progressindicator/c;->c()Z

    .line 95
    move-result p1

    .line 96
    :goto_4
    if-nez p1, :cond_a

    .line 98
    filled-new-array {v0}, [Landroid/animation/ValueAnimator;

    .line 101
    move-result-object p1

    .line 102
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/j;->j([Landroid/animation/ValueAnimator;)V

    .line 105
    return v1

    .line 106
    :cond_a
    if-nez p2, :cond_c

    .line 108
    invoke-virtual {v0}, Landroid/animation/Animator;->isPaused()Z

    .line 111
    move-result p1

    .line 112
    if-nez p1, :cond_b

    .line 114
    goto :goto_5

    .line 115
    :cond_b
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->resume()V

    .line 118
    return v1

    .line 119
    :cond_c
    :goto_5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 122
    return v1
.end method

.method public b(Landroidx/vectordrawable/graphics/drawable/b$a;)Z
    .locals 1
    .param p1    # Landroidx/vectordrawable/graphics/drawable/b$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 16
    iget-object p1, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 18
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 24
    const/4 p1, 0x0

    .line 25
    iput-object p1, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 27
    :cond_0
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method public c(Landroidx/vectordrawable/graphics/drawable/b$a;)V
    .locals 1
    .param p1    # Landroidx/vectordrawable/graphics/drawable/b$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    iput-object v0, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 20
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 22
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    :cond_1
    return-void
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/google/android/material/progressindicator/j;->j:Ljava/util/List;

    .line 9
    return-void
.end method

.method public getAlpha()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/j;->o:I

    .line 3
    return v0
.end method

.method public getOpacity()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public isRunning()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/j;->q()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/j;->p()Z

    .line 10
    move-result v0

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

.method k()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/progressindicator/c;->d()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/progressindicator/c;->c()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    const/high16 v0, 0x3f800000    # 1.0f

    .line 19
    return v0

    .line 20
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/j;->g:Z

    .line 22
    if-nez v0, :cond_2

    .line 24
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/j;->f:Z

    .line 26
    if-eqz v0, :cond_1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget v0, p0, Lcom/google/android/material/progressindicator/j;->m:F

    .line 31
    return v0

    .line 32
    :cond_2
    :goto_0
    iget v0, p0, Lcom/google/android/material/progressindicator/j;->h:F

    .line 34
    return v0
.end method

.method l()Landroid/animation/ValueAnimator;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->e:Landroid/animation/ValueAnimator;

    .line 3
    return-object v0
.end method

.method m()F
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/j;->i:F

    .line 3
    const/4 v1, 0x0

    .line 4
    cmpl-float v2, v0, v1

    .line 6
    if-lez v2, :cond_0

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 11
    instance-of v2, p0, Lcom/google/android/material/progressindicator/i;

    .line 13
    invoke-virtual {v0, v2}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_3

    .line 19
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 21
    iget v0, v0, Lcom/google/android/material/progressindicator/c;->m:I

    .line 23
    if-eqz v0, :cond_3

    .line 25
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->c:Lcom/google/android/material/progressindicator/a;

    .line 27
    iget-object v3, p0, Lcom/google/android/material/progressindicator/j;->a:Landroid/content/Context;

    .line 29
    invoke-virtual {v3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v0, v3}, Lcom/google/android/material/progressindicator/a;->a(Landroid/content/ContentResolver;)F

    .line 36
    move-result v0

    .line 37
    cmpl-float v3, v0, v1

    .line 39
    if-lez v3, :cond_3

    .line 41
    if-eqz v2, :cond_1

    .line 43
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 45
    iget v2, v2, Lcom/google/android/material/progressindicator/c;->j:I

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 50
    iget v2, v2, Lcom/google/android/material/progressindicator/c;->k:I

    .line 52
    :goto_0
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 54
    int-to-float v2, v2

    .line 55
    mul-float/2addr v2, v3

    .line 56
    iget-object v3, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 58
    iget v3, v3, Lcom/google/android/material/progressindicator/c;->m:I

    .line 60
    int-to-float v3, v3

    .line 61
    div-float/2addr v2, v3

    .line 62
    mul-float/2addr v2, v0

    .line 63
    float-to-int v0, v2

    .line 64
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 67
    move-result-wide v2

    .line 68
    int-to-long v4, v0

    .line 69
    rem-long/2addr v2, v4

    .line 70
    long-to-float v2, v2

    .line 71
    int-to-float v0, v0

    .line 72
    div-float/2addr v2, v0

    .line 73
    cmpg-float v0, v2, v1

    .line 75
    if-gez v0, :cond_2

    .line 77
    const/high16 v0, 0x3f800000    # 1.0f

    .line 79
    rem-float/2addr v2, v0

    .line 80
    add-float/2addr v2, v0

    .line 81
    :cond_2
    return v2

    .line 82
    :cond_3
    return v1
.end method

.method public n()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0, v0}, Lcom/google/android/material/progressindicator/j;->z(ZZZ)Z

    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public p()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->e:Landroid/animation/ValueAnimator;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/j;->g:Z

    .line 13
    if-eqz v0, :cond_2

    .line 15
    :cond_1
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_2
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public q()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->d:Landroid/animation/ValueAnimator;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/j;->f:Z

    .line 13
    if-eqz v0, :cond_2

    .line 15
    :cond_1
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_2
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method s(F)V
    .locals 1
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/j;->m:F

    .line 3
    cmpl-float v0, v0, p1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput p1, p0, Lcom/google/android/material/progressindicator/j;->m:F

    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 12
    :cond_0
    return-void
.end method

.method public setAlpha(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/progressindicator/j;->o:I

    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 6
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1
    .param p1    # Landroid/graphics/ColorFilter;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 9
    return-void
.end method

.method public setVisible(ZZ)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/material/progressindicator/j;->z(ZZZ)Z

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public start()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v0, v1}, Lcom/google/android/material/progressindicator/j;->A(ZZZ)Z

    .line 6
    return-void
.end method

.method public stop()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1, v0}, Lcom/google/android/material/progressindicator/j;->A(ZZZ)Z

    .line 6
    return-void
.end method

.method u(Landroidx/vectordrawable/graphics/drawable/b$a;)V
    .locals 0
    .param p1    # Landroidx/vectordrawable/graphics/drawable/b$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/progressindicator/j;->k:Landroidx/vectordrawable/graphics/drawable/b$a;

    .line 3
    return-void
.end method

.method v(ZF)V
    .locals 0
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/progressindicator/j;->g:Z

    .line 3
    iput p2, p0, Lcom/google/android/material/progressindicator/j;->h:F

    .line 5
    return-void
.end method

.method w(F)V
    .locals 0
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/progressindicator/j;->i:F

    .line 3
    return-void
.end method

.method x(ZF)V
    .locals 0
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/progressindicator/j;->f:Z

    .line 3
    iput p2, p0, Lcom/google/android/material/progressindicator/j;->h:F

    .line 5
    return-void
.end method

.method public z(ZZZ)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->c:Lcom/google/android/material/progressindicator/a;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/progressindicator/j;->a:Landroid/content/Context;

    .line 5
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/android/material/progressindicator/a;->a(Landroid/content/ContentResolver;)F

    .line 12
    move-result v0

    .line 13
    if-eqz p3, :cond_0

    .line 15
    const/4 p3, 0x0

    .line 16
    cmpl-float p3, v0, p3

    .line 18
    if-lez p3, :cond_0

    .line 20
    const/4 p3, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p3, 0x0

    .line 23
    :goto_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/progressindicator/j;->A(ZZZ)Z

    .line 26
    move-result p1

    .line 27
    return p1
.end method

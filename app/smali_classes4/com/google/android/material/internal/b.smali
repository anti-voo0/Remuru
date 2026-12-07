.class public final Lcom/google/android/material/internal/b;
.super Ljava/lang/Object;
.source "CollapsingTextHelper.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field private static final A0:Z = false

.field private static final B0:Landroid/graphics/Paint; = null
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public static final C0:I = 0x40ff00ff

.field private static final D0:I = 0x1

.field private static final x0:Ljava/lang/String;

.field private static final y0:Ljava/lang/String;

.field private static final z0:F = 0.5f


# instance fields
.field private A:Landroid/graphics/Typeface;

.field private B:Landroid/graphics/Typeface;

.field private C:Landroid/graphics/Typeface;

.field private D:Landroid/graphics/Typeface;

.field private E:Lcom/google/android/material/resources/a;

.field private F:Lcom/google/android/material/resources/a;

.field private G:Landroid/text/TextUtils$TruncateAt;

.field private H:Ljava/lang/CharSequence;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private I:Ljava/lang/CharSequence;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private J:Z

.field private K:Z

.field private L:F

.field private M:F

.field private N:F

.field private O:F

.field private P:F

.field private Q:I

.field private R:I

.field private S:[I

.field private T:Z

.field private final U:Landroid/text/TextPaint;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final V:Landroid/text/TextPaint;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private W:Landroid/animation/TimeInterpolator;

.field private X:Landroid/animation/TimeInterpolator;

.field private Y:F

.field private Z:F

.field private final a:Landroid/view/View;

.field private a0:F

.field private b:F

.field private b0:Landroid/content/res/ColorStateList;

.field private c:Z

.field private c0:F

.field private d:F

.field private d0:F

.field private e:F

.field private e0:F

.field private f:I

.field private f0:Landroid/content/res/ColorStateList;

.field private final g:Landroid/graphics/Rect;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private g0:F

.field private final h:Landroid/graphics/Rect;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private h0:F

.field private i:Landroid/graphics/Rect;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i0:F

.field private final j:Landroid/graphics/RectF;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private j0:Landroid/text/StaticLayout;

.field private k:I

.field private k0:F

.field private l:I

.field private l0:F

.field private m:F

.field private m0:F

.field private n:F

.field private n0:Ljava/lang/CharSequence;

.field private o:Landroid/content/res/ColorStateList;

.field private o0:I

.field private p:Landroid/content/res/ColorStateList;

.field private p0:I

.field private q:I

.field private q0:F

.field private r:F

.field private r0:F

.field private s:F

.field private s0:I

.field private t:F

.field private t0:Lcom/google/android/material/internal/y;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private u:F

.field private u0:I

.field private v:F

.field private v0:I

.field private w:F

.field private w0:Z

.field private x:Landroid/graphics/Typeface;

.field private y:Landroid/graphics/Typeface;

.field private z:Landroid/graphics/Typeface;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "\u2026"

    sput-object v0, Lcom/google/android/material/internal/b;->y0:Ljava/lang/String;

    const-string v0, "CollapsingTextHelper"

    sput-object v0, Lcom/google/android/material/internal/b;->x0:Ljava/lang/String;

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/16 v0, 0x10

    .line 6
    iput v0, p0, Lcom/google/android/material/internal/b;->k:I

    .line 8
    iput v0, p0, Lcom/google/android/material/internal/b;->l:I

    .line 10
    const/high16 v0, 0x41700000    # 15.0f

    .line 12
    iput v0, p0, Lcom/google/android/material/internal/b;->m:F

    .line 14
    iput v0, p0, Lcom/google/android/material/internal/b;->n:F

    .line 16
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 18
    iput-object v0, p0, Lcom/google/android/material/internal/b;->G:Landroid/text/TextUtils$TruncateAt;

    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Lcom/google/android/material/internal/b;->K:Z

    .line 23
    iput v0, p0, Lcom/google/android/material/internal/b;->o0:I

    .line 25
    iput v0, p0, Lcom/google/android/material/internal/b;->p0:I

    .line 27
    const/4 v0, 0x0

    .line 28
    iput v0, p0, Lcom/google/android/material/internal/b;->q0:F

    .line 30
    const/high16 v0, 0x3f800000    # 1.0f

    .line 32
    iput v0, p0, Lcom/google/android/material/internal/b;->r0:F

    .line 34
    sget v0, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->o:I

    .line 36
    iput v0, p0, Lcom/google/android/material/internal/b;->s0:I

    .line 38
    const/4 v0, -0x1

    .line 39
    iput v0, p0, Lcom/google/android/material/internal/b;->u0:I

    .line 41
    iput v0, p0, Lcom/google/android/material/internal/b;->v0:I

    .line 43
    iput-object p1, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 45
    new-instance v0, Landroid/text/TextPaint;

    .line 47
    const/16 v1, 0x81

    .line 49
    invoke-direct {v0, v1}, Landroid/text/TextPaint;-><init>(I)V

    .line 52
    iput-object v0, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 54
    new-instance v1, Landroid/text/TextPaint;

    .line 56
    invoke-direct {v1, v0}, Landroid/text/TextPaint;-><init>(Landroid/graphics/Paint;)V

    .line 59
    iput-object v1, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 61
    new-instance v0, Landroid/graphics/Rect;

    .line 63
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 66
    iput-object v0, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 68
    new-instance v0, Landroid/graphics/Rect;

    .line 70
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 73
    iput-object v0, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 75
    new-instance v0, Landroid/graphics/RectF;

    .line 77
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 80
    iput-object v0, p0, Lcom/google/android/material/internal/b;->j:Landroid/graphics/RectF;

    .line 82
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->e()F

    .line 85
    move-result v0

    .line 86
    iput v0, p0, Lcom/google/android/material/internal/b;->e:F

    .line 88
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->b0(Landroid/content/res/Configuration;)V

    .line 103
    return-void
.end method

.method private E0(Landroid/graphics/Typeface;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->E:Lcom/google/android/material/resources/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/material/resources/a;->c()V

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/internal/b;->C:Landroid/graphics/Typeface;

    .line 10
    if-eq v0, p1, :cond_2

    .line 12
    iput-object p1, p0, Lcom/google/android/material/internal/b;->C:Landroid/graphics/Typeface;

    .line 14
    iget-object v0, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0, p1}, Lcom/google/android/material/resources/h;->b(Landroid/content/res/Configuration;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/google/android/material/internal/b;->B:Landroid/graphics/Typeface;

    .line 34
    if-nez p1, :cond_1

    .line 36
    iget-object p1, p0, Lcom/google/android/material/internal/b;->C:Landroid/graphics/Typeface;

    .line 38
    :cond_1
    iput-object p1, p0, Lcom/google/android/material/internal/b;->A:Landroid/graphics/Typeface;

    .line 40
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    :cond_2
    const/4 p1, 0x0

    .line 43
    return p1
.end method

.method private J0(F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/internal/b;->i(FZ)V

    .line 5
    iget-object p1, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 10
    return-void
.end method

.method private O()Landroid/text/Layout$Alignment;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->k:I

    .line 3
    iget-boolean v1, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 5
    invoke-static {v0, v1}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 8
    move-result v0

    .line 9
    and-int/lit8 v0, v0, 0x7

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 14
    const/4 v1, 0x5

    .line 15
    if-eq v0, v1, :cond_1

    .line 17
    iget-boolean v0, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 19
    if-eqz v0, :cond_0

    .line 21
    sget-object v0, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 23
    return-object v0

    .line 24
    :cond_0
    sget-object v0, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 26
    return-object v0

    .line 27
    :cond_1
    iget-boolean v0, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 29
    if-eqz v0, :cond_2

    .line 31
    sget-object v0, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 33
    return-object v0

    .line 34
    :cond_2
    sget-object v0, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 36
    return-object v0

    .line 37
    :cond_3
    sget-object v0, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 39
    return-object v0
.end method

.method private R(Landroid/text/TextPaint;)V
    .locals 1
    .param p1    # Landroid/text/TextPaint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->n:F

    .line 3
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/internal/b;->x:Landroid/graphics/Typeface;

    .line 8
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 11
    iget v0, p0, Lcom/google/android/material/internal/b;->g0:F

    .line 13
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 16
    return-void
.end method

.method private S(Landroid/text/TextPaint;)V
    .locals 1
    .param p1    # Landroid/text/TextPaint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->m:F

    .line 3
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/internal/b;->A:Landroid/graphics/Typeface;

    .line 8
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 11
    iget v0, p0, Lcom/google/android/material/internal/b;->h0:F

    .line 13
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 16
    return-void
.end method

.method private U(F)V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j:Landroid/graphics/RectF;

    .line 7
    iget v1, p0, Lcom/google/android/material/internal/b;->e:F

    .line 9
    cmpg-float p1, p1, v1

    .line 11
    if-gez p1, :cond_0

    .line 13
    iget-object p1, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 18
    :goto_0
    invoke-virtual {v0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 21
    return-void

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j:Landroid/graphics/RectF;

    .line 24
    iget-object v1, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 26
    iget v1, v1, Landroid/graphics/Rect;->left:I

    .line 28
    int-to-float v1, v1

    .line 29
    iget-object v2, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 31
    iget v2, v2, Landroid/graphics/Rect;->left:I

    .line 33
    int-to-float v2, v2

    .line 34
    iget-object v3, p0, Lcom/google/android/material/internal/b;->W:Landroid/animation/TimeInterpolator;

    .line 36
    invoke-static {v1, v2, p1, v3}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 39
    move-result v1

    .line 40
    iput v1, v0, Landroid/graphics/RectF;->left:F

    .line 42
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j:Landroid/graphics/RectF;

    .line 44
    iget v1, p0, Lcom/google/android/material/internal/b;->r:F

    .line 46
    iget v2, p0, Lcom/google/android/material/internal/b;->s:F

    .line 48
    iget-object v3, p0, Lcom/google/android/material/internal/b;->W:Landroid/animation/TimeInterpolator;

    .line 50
    invoke-static {v1, v2, p1, v3}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 53
    move-result v1

    .line 54
    iput v1, v0, Landroid/graphics/RectF;->top:F

    .line 56
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j:Landroid/graphics/RectF;

    .line 58
    iget-object v1, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 60
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 62
    int-to-float v1, v1

    .line 63
    iget-object v2, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 65
    iget v2, v2, Landroid/graphics/Rect;->right:I

    .line 67
    int-to-float v2, v2

    .line 68
    iget-object v3, p0, Lcom/google/android/material/internal/b;->W:Landroid/animation/TimeInterpolator;

    .line 70
    invoke-static {v1, v2, p1, v3}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 73
    move-result v1

    .line 74
    iput v1, v0, Landroid/graphics/RectF;->right:F

    .line 76
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j:Landroid/graphics/RectF;

    .line 78
    iget-object v1, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 80
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 82
    int-to-float v1, v1

    .line 83
    iget-object v2, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 85
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 87
    int-to-float v2, v2

    .line 88
    iget-object v3, p0, Lcom/google/android/material/internal/b;->W:Landroid/animation/TimeInterpolator;

    .line 90
    invoke-static {v1, v2, p1, v3}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 93
    move-result p1

    .line 94
    iput p1, v0, Landroid/graphics/RectF;->bottom:F

    .line 96
    return-void
.end method

.method private U0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->o0:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-gt v0, v1, :cond_0

    .line 6
    iget v0, p0, Lcom/google/android/material/internal/b;->p0:I

    .line 8
    if-le v0, v1, :cond_1

    .line 10
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 12
    if-eqz v0, :cond_2

    .line 14
    iget-boolean v0, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 16
    if-eqz v0, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    return v0

    .line 21
    :cond_2
    :goto_0
    return v1
.end method

.method private static V(FF)Z
    .locals 0

    .prologue
    .line 1
    sub-float/2addr p0, p1

    .line 2
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 5
    move-result p0

    .line 6
    const p1, 0x3727c5ac    # 1.0E-5f

    .line 9
    cmpg-float p0, p0, p1

    .line 11
    if-gez p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private V0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->p0:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method private W()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method private Z(Ljava/lang/CharSequence;Z)Z
    .locals 2
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    sget-object p2, Landroidx/core/text/e0;->d:Landroidx/core/text/d0;

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p2, Landroidx/core/text/e0;->c:Landroidx/core/text/d0;

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {p2, p1, v1, v0}, Landroidx/core/text/d0;->a(Ljava/lang/CharSequence;II)Z

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method private static a(IIF)I
    .locals 5
    .param p0    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    sub-float/2addr v0, p2

    .line 4
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    .line 7
    move-result v1

    .line 8
    int-to-float v1, v1

    .line 9
    mul-float/2addr v1, v0

    .line 10
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 13
    move-result v2

    .line 14
    int-to-float v2, v2

    .line 15
    mul-float/2addr v2, p2

    .line 16
    add-float/2addr v2, v1

    .line 17
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 20
    move-result v1

    .line 21
    int-to-float v1, v1

    .line 22
    mul-float/2addr v1, v0

    .line 23
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 26
    move-result v3

    .line 27
    int-to-float v3, v3

    .line 28
    mul-float/2addr v3, p2

    .line 29
    add-float/2addr v3, v1

    .line 30
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 33
    move-result v1

    .line 34
    int-to-float v1, v1

    .line 35
    mul-float/2addr v1, v0

    .line 36
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 39
    move-result v4

    .line 40
    int-to-float v4, v4

    .line 41
    mul-float/2addr v4, p2

    .line 42
    add-float/2addr v4, v1

    .line 43
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 46
    move-result p0

    .line 47
    int-to-float p0, p0

    .line 48
    mul-float/2addr p0, v0

    .line 49
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 52
    move-result p1

    .line 53
    int-to-float p1, p1

    .line 54
    mul-float/2addr p1, p2

    .line 55
    add-float/2addr p1, p0

    .line 56
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 59
    move-result p0

    .line 60
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 63
    move-result p2

    .line 64
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 67
    move-result v0

    .line 68
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 71
    move-result p1

    .line 72
    invoke-static {p0, p2, v0, p1}, Landroid/graphics/Color;->argb(IIII)I

    .line 75
    move-result p0

    .line 76
    return p0
.end method

.method private static a0(FFFLandroid/animation/TimeInterpolator;)F
    .locals 0
    .param p3    # Landroid/animation/TimeInterpolator;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    invoke-interface {p3, p2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 6
    move-result p2

    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private b(Z)V
    .locals 10

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    invoke-direct {p0, v0, p1}, Lcom/google/android/material/internal/b;->i(FZ)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/internal/b;->I:Ljava/lang/CharSequence;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->V0()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v0, p0, Lcom/google/android/material/internal/b;->I:Ljava/lang/CharSequence;

    .line 22
    iget-object v1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 24
    iget-object v2, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 26
    invoke-virtual {v2}, Landroid/text/Layout;->getWidth()I

    .line 29
    move-result v2

    .line 30
    int-to-float v2, v2

    .line 31
    iget-object v3, p0, Lcom/google/android/material/internal/b;->G:Landroid/text/TextUtils$TruncateAt;

    .line 33
    invoke-static {v0, v1, v2, v3}, Landroid/text/TextUtils;->ellipsize(Ljava/lang/CharSequence;Landroid/text/TextPaint;FLandroid/text/TextUtils$TruncateAt;)Ljava/lang/CharSequence;

    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/internal/b;->I:Ljava/lang/CharSequence;

    .line 40
    :goto_0
    iput-object v0, p0, Lcom/google/android/material/internal/b;->n0:Ljava/lang/CharSequence;

    .line 42
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->n0:Ljava/lang/CharSequence;

    .line 44
    const/4 v1, 0x0

    .line 45
    if-eqz v0, :cond_2

    .line 47
    iget-object v2, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 49
    invoke-direct {p0, v2, v0}, Lcom/google/android/material/internal/b;->c0(Landroid/text/TextPaint;Ljava/lang/CharSequence;)F

    .line 52
    move-result v0

    .line 53
    iput v0, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    iput v1, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 58
    :goto_1
    iget v0, p0, Lcom/google/android/material/internal/b;->l:I

    .line 60
    iget-boolean v2, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 62
    invoke-static {v0, v2}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 65
    move-result v0

    .line 66
    iget-object v2, p0, Lcom/google/android/material/internal/b;->i:Landroid/graphics/Rect;

    .line 68
    if-eqz v2, :cond_3

    .line 70
    goto :goto_2

    .line 71
    :cond_3
    iget-object v2, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 73
    :goto_2
    and-int/lit8 v3, v0, 0x70

    .line 75
    const/16 v4, 0x50

    .line 77
    const/16 v5, 0x30

    .line 79
    const/high16 v6, 0x40000000    # 2.0f

    .line 81
    if-eq v3, v5, :cond_5

    .line 83
    if-eq v3, v4, :cond_4

    .line 85
    iget-object v3, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 87
    invoke-virtual {v3}, Landroid/graphics/Paint;->descent()F

    .line 90
    move-result v3

    .line 91
    iget-object v7, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 93
    invoke-virtual {v7}, Landroid/graphics/Paint;->ascent()F

    .line 96
    move-result v7

    .line 97
    sub-float/2addr v3, v7

    .line 98
    div-float/2addr v3, v6

    .line 99
    invoke-virtual {v2}, Landroid/graphics/Rect;->centerY()I

    .line 102
    move-result v7

    .line 103
    int-to-float v7, v7

    .line 104
    sub-float/2addr v7, v3

    .line 105
    iput v7, p0, Lcom/google/android/material/internal/b;->s:F

    .line 107
    goto :goto_3

    .line 108
    :cond_4
    iget v3, v2, Landroid/graphics/Rect;->bottom:I

    .line 110
    int-to-float v3, v3

    .line 111
    iget-object v7, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 113
    invoke-virtual {v7}, Landroid/graphics/Paint;->ascent()F

    .line 116
    move-result v7

    .line 117
    add-float/2addr v7, v3

    .line 118
    iput v7, p0, Lcom/google/android/material/internal/b;->s:F

    .line 120
    goto :goto_3

    .line 121
    :cond_5
    iget v3, v2, Landroid/graphics/Rect;->top:I

    .line 123
    int-to-float v3, v3

    .line 124
    iput v3, p0, Lcom/google/android/material/internal/b;->s:F

    .line 126
    :goto_3
    const v3, 0x800007

    .line 129
    and-int/2addr v0, v3

    .line 130
    const/4 v7, 0x5

    .line 131
    const/4 v8, 0x1

    .line 132
    if-eq v0, v8, :cond_7

    .line 134
    if-eq v0, v7, :cond_6

    .line 136
    iget v0, v2, Landroid/graphics/Rect;->left:I

    .line 138
    int-to-float v0, v0

    .line 139
    iput v0, p0, Lcom/google/android/material/internal/b;->u:F

    .line 141
    goto :goto_4

    .line 142
    :cond_6
    iget v0, v2, Landroid/graphics/Rect;->right:I

    .line 144
    int-to-float v0, v0

    .line 145
    iget v2, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 147
    sub-float/2addr v0, v2

    .line 148
    iput v0, p0, Lcom/google/android/material/internal/b;->u:F

    .line 150
    goto :goto_4

    .line 151
    :cond_7
    invoke-virtual {v2}, Landroid/graphics/Rect;->centerX()I

    .line 154
    move-result v0

    .line 155
    int-to-float v0, v0

    .line 156
    iget v2, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 158
    div-float/2addr v2, v6

    .line 159
    sub-float/2addr v0, v2

    .line 160
    iput v0, p0, Lcom/google/android/material/internal/b;->u:F

    .line 162
    :goto_4
    iget v0, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 164
    iget-object v2, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 166
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 169
    move-result v2

    .line 170
    int-to-float v2, v2

    .line 171
    cmpg-float v0, v0, v2

    .line 173
    if-gtz v0, :cond_8

    .line 175
    iget v0, p0, Lcom/google/android/material/internal/b;->u:F

    .line 177
    iget-object v2, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 179
    iget v2, v2, Landroid/graphics/Rect;->left:I

    .line 181
    int-to-float v2, v2

    .line 182
    sub-float/2addr v2, v0

    .line 183
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 186
    move-result v2

    .line 187
    add-float/2addr v2, v0

    .line 188
    iput v2, p0, Lcom/google/android/material/internal/b;->u:F

    .line 190
    iget-object v0, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 192
    iget v0, v0, Landroid/graphics/Rect;->right:I

    .line 194
    int-to-float v0, v0

    .line 195
    iget v9, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 197
    add-float/2addr v9, v2

    .line 198
    sub-float/2addr v0, v9

    .line 199
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 202
    move-result v0

    .line 203
    add-float/2addr v0, v2

    .line 204
    iput v0, p0, Lcom/google/android/material/internal/b;->u:F

    .line 206
    :cond_8
    invoke-virtual {p0}, Lcom/google/android/material/internal/b;->m()F

    .line 209
    move-result v0

    .line 210
    iget-object v2, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 212
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 215
    move-result v2

    .line 216
    int-to-float v2, v2

    .line 217
    cmpg-float v0, v0, v2

    .line 219
    if-gtz v0, :cond_9

    .line 221
    iget v0, p0, Lcom/google/android/material/internal/b;->s:F

    .line 223
    iget-object v2, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 225
    iget v2, v2, Landroid/graphics/Rect;->top:I

    .line 227
    int-to-float v2, v2

    .line 228
    sub-float/2addr v2, v0

    .line 229
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 232
    move-result v2

    .line 233
    add-float/2addr v2, v0

    .line 234
    iput v2, p0, Lcom/google/android/material/internal/b;->s:F

    .line 236
    iget-object v0, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 238
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 240
    int-to-float v0, v0

    .line 241
    invoke-virtual {p0}, Lcom/google/android/material/internal/b;->r()F

    .line 244
    move-result v9

    .line 245
    add-float/2addr v9, v2

    .line 246
    sub-float/2addr v0, v9

    .line 247
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 250
    move-result v0

    .line 251
    add-float/2addr v0, v2

    .line 252
    iput v0, p0, Lcom/google/android/material/internal/b;->s:F

    .line 254
    :cond_9
    invoke-direct {p0, v1, p1}, Lcom/google/android/material/internal/b;->i(FZ)V

    .line 257
    iget-object p1, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 259
    if-eqz p1, :cond_a

    .line 261
    invoke-virtual {p1}, Landroid/text/Layout;->getHeight()I

    .line 264
    move-result p1

    .line 265
    int-to-float p1, p1

    .line 266
    goto :goto_5

    .line 267
    :cond_a
    move p1, v1

    .line 268
    :goto_5
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 270
    if-eqz v0, :cond_b

    .line 272
    iget v2, p0, Lcom/google/android/material/internal/b;->o0:I

    .line 274
    if-le v2, v8, :cond_b

    .line 276
    invoke-virtual {v0}, Landroid/text/Layout;->getWidth()I

    .line 279
    move-result v0

    .line 280
    int-to-float v0, v0

    .line 281
    goto :goto_6

    .line 282
    :cond_b
    iget-object v0, p0, Lcom/google/android/material/internal/b;->I:Ljava/lang/CharSequence;

    .line 284
    if-eqz v0, :cond_c

    .line 286
    iget-object v2, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 288
    invoke-direct {p0, v2, v0}, Lcom/google/android/material/internal/b;->c0(Landroid/text/TextPaint;Ljava/lang/CharSequence;)F

    .line 291
    move-result v0

    .line 292
    goto :goto_6

    .line 293
    :cond_c
    move v0, v1

    .line 294
    :goto_6
    iget-object v2, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 296
    if-eqz v2, :cond_d

    .line 298
    invoke-virtual {v2}, Landroid/text/StaticLayout;->getLineCount()I

    .line 301
    move-result v2

    .line 302
    goto :goto_7

    .line 303
    :cond_d
    const/4 v2, 0x0

    .line 304
    :goto_7
    iput v2, p0, Lcom/google/android/material/internal/b;->q:I

    .line 306
    iget v2, p0, Lcom/google/android/material/internal/b;->k:I

    .line 308
    iget-boolean v9, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 310
    invoke-static {v2, v9}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 313
    move-result v2

    .line 314
    and-int/lit8 v9, v2, 0x70

    .line 316
    if-eq v9, v5, :cond_10

    .line 318
    if-eq v9, v4, :cond_e

    .line 320
    div-float/2addr p1, v6

    .line 321
    iget-object v1, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 323
    invoke-virtual {v1}, Landroid/graphics/Rect;->centerY()I

    .line 326
    move-result v1

    .line 327
    int-to-float v1, v1

    .line 328
    sub-float/2addr v1, p1

    .line 329
    iput v1, p0, Lcom/google/android/material/internal/b;->r:F

    .line 331
    goto :goto_8

    .line 332
    :cond_e
    iget-object v4, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 334
    iget v4, v4, Landroid/graphics/Rect;->bottom:I

    .line 336
    int-to-float v4, v4

    .line 337
    sub-float/2addr v4, p1

    .line 338
    iget-boolean p1, p0, Lcom/google/android/material/internal/b;->w0:Z

    .line 340
    if-eqz p1, :cond_f

    .line 342
    iget-object p1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 344
    invoke-virtual {p1}, Landroid/graphics/Paint;->descent()F

    .line 347
    move-result v1

    .line 348
    :cond_f
    add-float/2addr v4, v1

    .line 349
    iput v4, p0, Lcom/google/android/material/internal/b;->r:F

    .line 351
    goto :goto_8

    .line 352
    :cond_10
    iget-object p1, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 354
    iget p1, p1, Landroid/graphics/Rect;->top:I

    .line 356
    int-to-float p1, p1

    .line 357
    iput p1, p0, Lcom/google/android/material/internal/b;->r:F

    .line 359
    :goto_8
    and-int p1, v2, v3

    .line 361
    if-eq p1, v8, :cond_12

    .line 363
    if-eq p1, v7, :cond_11

    .line 365
    iget-object p1, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 367
    iget p1, p1, Landroid/graphics/Rect;->left:I

    .line 369
    int-to-float p1, p1

    .line 370
    iput p1, p0, Lcom/google/android/material/internal/b;->t:F

    .line 372
    goto :goto_9

    .line 373
    :cond_11
    iget-object p1, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 375
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 377
    int-to-float p1, p1

    .line 378
    sub-float/2addr p1, v0

    .line 379
    iput p1, p0, Lcom/google/android/material/internal/b;->t:F

    .line 381
    goto :goto_9

    .line 382
    :cond_12
    iget-object p1, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 384
    invoke-virtual {p1}, Landroid/graphics/Rect;->centerX()I

    .line 387
    move-result p1

    .line 388
    int-to-float p1, p1

    .line 389
    div-float/2addr v0, v6

    .line 390
    sub-float/2addr p1, v0

    .line 391
    iput p1, p0, Lcom/google/android/material/internal/b;->t:F

    .line 393
    :goto_9
    iget p1, p0, Lcom/google/android/material/internal/b;->b:F

    .line 395
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/b;->J0(F)V

    .line 398
    return-void
.end method

.method private c()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->b:F

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/internal/b;->g(F)V

    .line 6
    return-void
.end method

.method private c0(Landroid/text/TextPaint;Ljava/lang/CharSequence;)F
    .locals 2

    .prologue
    .line 1
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, p2, v1, v0}, Landroid/graphics/Paint;->measureText(Ljava/lang/CharSequence;II)F

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method private d(F)F
    .locals 4
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->e:F

    .line 3
    cmpg-float v1, p1, v0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/high16 v3, 0x3f800000    # 1.0f

    .line 8
    if-gtz v1, :cond_0

    .line 10
    iget v1, p0, Lcom/google/android/material/internal/b;->d:F

    .line 12
    invoke-static {v3, v2, v1, v0, p1}, Lcom/google/android/material/animation/c;->b(FFFFF)F

    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    invoke-static {v2, v3, v0, v3, p1}, Lcom/google/android/material/animation/c;->b(FFFFF)F

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method private e()F
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->d:F

    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    const/high16 v2, 0x3f000000    # 0.5f

    .line 7
    invoke-static {v1, v0, v2, v0}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method private f(Ljava/lang/CharSequence;)Z
    .locals 2
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->W()Z

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/google/android/material/internal/b;->K:Z

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/internal/b;->Z(Ljava/lang/CharSequence;Z)Z

    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    return v0
.end method

.method private static f0(Landroid/graphics/Rect;IIII)Z
    .locals 1
    .param p0    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroid/graphics/Rect;->left:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    iget p1, p0, Landroid/graphics/Rect;->top:I

    .line 7
    if-ne p1, p2, :cond_0

    .line 9
    iget p1, p0, Landroid/graphics/Rect;->right:I

    .line 11
    if-ne p1, p3, :cond_0

    .line 13
    iget p0, p0, Landroid/graphics/Rect;->bottom:I

    .line 15
    if-ne p0, p4, :cond_0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method private g(F)V
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/b;->U(F)V

    .line 4
    iget-boolean v0, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 6
    const/4 v1, 0x0

    .line 7
    const/high16 v2, 0x3f800000    # 1.0f

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget v0, p0, Lcom/google/android/material/internal/b;->e:F

    .line 13
    cmpg-float v0, p1, v0

    .line 15
    if-gez v0, :cond_0

    .line 17
    iget v0, p0, Lcom/google/android/material/internal/b;->t:F

    .line 19
    iput v0, p0, Lcom/google/android/material/internal/b;->v:F

    .line 21
    iget v0, p0, Lcom/google/android/material/internal/b;->r:F

    .line 23
    iput v0, p0, Lcom/google/android/material/internal/b;->w:F

    .line 25
    invoke-direct {p0, v1}, Lcom/google/android/material/internal/b;->J0(F)V

    .line 28
    move v0, v1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget v0, p0, Lcom/google/android/material/internal/b;->u:F

    .line 32
    iput v0, p0, Lcom/google/android/material/internal/b;->v:F

    .line 34
    iget v0, p0, Lcom/google/android/material/internal/b;->s:F

    .line 36
    const/4 v3, 0x0

    .line 37
    iget v4, p0, Lcom/google/android/material/internal/b;->f:I

    .line 39
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 42
    move-result v3

    .line 43
    int-to-float v3, v3

    .line 44
    sub-float/2addr v0, v3

    .line 45
    iput v0, p0, Lcom/google/android/material/internal/b;->w:F

    .line 47
    invoke-direct {p0, v2}, Lcom/google/android/material/internal/b;->J0(F)V

    .line 50
    move v0, v2

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    iget v0, p0, Lcom/google/android/material/internal/b;->t:F

    .line 54
    iget v3, p0, Lcom/google/android/material/internal/b;->u:F

    .line 56
    iget-object v4, p0, Lcom/google/android/material/internal/b;->W:Landroid/animation/TimeInterpolator;

    .line 58
    invoke-static {v0, v3, p1, v4}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 61
    move-result v0

    .line 62
    iput v0, p0, Lcom/google/android/material/internal/b;->v:F

    .line 64
    iget v0, p0, Lcom/google/android/material/internal/b;->r:F

    .line 66
    iget v3, p0, Lcom/google/android/material/internal/b;->s:F

    .line 68
    iget-object v4, p0, Lcom/google/android/material/internal/b;->W:Landroid/animation/TimeInterpolator;

    .line 70
    invoke-static {v0, v3, p1, v4}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 73
    move-result v0

    .line 74
    iput v0, p0, Lcom/google/android/material/internal/b;->w:F

    .line 76
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/b;->J0(F)V

    .line 79
    iget v0, p0, Lcom/google/android/material/internal/b;->g0:F

    .line 81
    iget v3, p0, Lcom/google/android/material/internal/b;->h0:F

    .line 83
    cmpl-float v4, v0, v3

    .line 85
    if-eqz v4, :cond_2

    .line 87
    iget-object v4, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 89
    sget-object v5, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 91
    invoke-static {v3, v0, p1, v5}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 94
    move-result v0

    .line 95
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 98
    goto :goto_0

    .line 99
    :cond_2
    iget-object v3, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 101
    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 104
    :goto_0
    move v0, p1

    .line 105
    :goto_1
    sub-float v3, v2, p1

    .line 107
    sget-object v4, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 109
    invoke-static {v1, v2, v3, v4}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 112
    move-result v3

    .line 113
    sub-float v3, v2, v3

    .line 115
    invoke-direct {p0, v3}, Lcom/google/android/material/internal/b;->m0(F)V

    .line 118
    invoke-static {v2, v1, p1, v4}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 121
    move-result v1

    .line 122
    invoke-direct {p0, v1}, Lcom/google/android/material/internal/b;->z0(F)V

    .line 125
    iget-object v1, p0, Lcom/google/android/material/internal/b;->p:Landroid/content/res/ColorStateList;

    .line 127
    iget-object v2, p0, Lcom/google/android/material/internal/b;->o:Landroid/content/res/ColorStateList;

    .line 129
    if-eq v1, v2, :cond_3

    .line 131
    iget-object v1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 133
    invoke-direct {p0, v2}, Lcom/google/android/material/internal/b;->x(Landroid/content/res/ColorStateList;)I

    .line 136
    move-result v2

    .line 137
    iget-object v3, p0, Lcom/google/android/material/internal/b;->p:Landroid/content/res/ColorStateList;

    .line 139
    invoke-direct {p0, v3}, Lcom/google/android/material/internal/b;->x(Landroid/content/res/ColorStateList;)I

    .line 142
    move-result v3

    .line 143
    invoke-static {v2, v3, v0}, Lcom/google/android/material/internal/b;->a(IIF)I

    .line 146
    move-result v0

    .line 147
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 150
    goto :goto_2

    .line 151
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 153
    invoke-direct {p0, v1}, Lcom/google/android/material/internal/b;->x(Landroid/content/res/ColorStateList;)I

    .line 156
    move-result v1

    .line 157
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 160
    :goto_2
    iget v0, p0, Lcom/google/android/material/internal/b;->c0:F

    .line 162
    iget v1, p0, Lcom/google/android/material/internal/b;->Y:F

    .line 164
    invoke-static {v0, v1, p1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 167
    move-result v0

    .line 168
    iput v0, p0, Lcom/google/android/material/internal/b;->N:F

    .line 170
    iget v0, p0, Lcom/google/android/material/internal/b;->d0:F

    .line 172
    iget v1, p0, Lcom/google/android/material/internal/b;->Z:F

    .line 174
    invoke-static {v0, v1, p1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 177
    move-result v0

    .line 178
    iput v0, p0, Lcom/google/android/material/internal/b;->O:F

    .line 180
    iget v0, p0, Lcom/google/android/material/internal/b;->e0:F

    .line 182
    iget v1, p0, Lcom/google/android/material/internal/b;->a0:F

    .line 184
    invoke-static {v0, v1, p1}, Lcom/google/android/material/animation/c;->a(FFF)F

    .line 187
    move-result v0

    .line 188
    iput v0, p0, Lcom/google/android/material/internal/b;->P:F

    .line 190
    iget-object v0, p0, Lcom/google/android/material/internal/b;->f0:Landroid/content/res/ColorStateList;

    .line 192
    invoke-direct {p0, v0}, Lcom/google/android/material/internal/b;->x(Landroid/content/res/ColorStateList;)I

    .line 195
    move-result v0

    .line 196
    iget-object v1, p0, Lcom/google/android/material/internal/b;->b0:Landroid/content/res/ColorStateList;

    .line 198
    invoke-direct {p0, v1}, Lcom/google/android/material/internal/b;->x(Landroid/content/res/ColorStateList;)I

    .line 201
    move-result v1

    .line 202
    invoke-static {v0, v1, p1}, Lcom/google/android/material/internal/b;->a(IIF)I

    .line 205
    move-result v0

    .line 206
    iput v0, p0, Lcom/google/android/material/internal/b;->Q:I

    .line 208
    iget-object v1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 210
    iget v2, p0, Lcom/google/android/material/internal/b;->N:F

    .line 212
    iget v3, p0, Lcom/google/android/material/internal/b;->O:F

    .line 214
    iget v4, p0, Lcom/google/android/material/internal/b;->P:F

    .line 216
    invoke-virtual {v1, v2, v3, v4, v0}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 219
    iget-boolean v0, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 221
    if-eqz v0, :cond_4

    .line 223
    iget-object v0, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 225
    invoke-virtual {v0}, Landroid/graphics/Paint;->getAlpha()I

    .line 228
    move-result v0

    .line 229
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/b;->d(F)F

    .line 232
    move-result p1

    .line 233
    int-to-float v0, v0

    .line 234
    mul-float/2addr p1, v0

    .line 235
    float-to-int p1, p1

    .line 236
    iget-object v0, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 238
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 241
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 243
    const/16 v0, 0x1f

    .line 245
    if-lt p1, v0, :cond_4

    .line 247
    iget-object p1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 249
    iget v0, p0, Lcom/google/android/material/internal/b;->N:F

    .line 251
    iget v1, p0, Lcom/google/android/material/internal/b;->O:F

    .line 253
    iget v2, p0, Lcom/google/android/material/internal/b;->P:F

    .line 255
    iget v3, p0, Lcom/google/android/material/internal/b;->Q:I

    .line 257
    invoke-virtual {p1}, Landroid/graphics/Paint;->getAlpha()I

    .line 260
    move-result v4

    .line 261
    invoke-static {v3, v4}, Lcom/google/android/material/color/u;->a(II)I

    .line 264
    move-result v3

    .line 265
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 268
    :cond_4
    iget-object p1, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 270
    invoke-virtual {p1}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 273
    return-void
.end method

.method private h(F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/internal/b;->i(FZ)V

    .line 5
    return-void
.end method

.method private i(FZ)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->H:Ljava/lang/CharSequence;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto/16 :goto_f

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 9
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 12
    move-result v0

    .line 13
    int-to-float v0, v0

    .line 14
    iget-object v1, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 16
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 19
    move-result v1

    .line 20
    int-to-float v1, v1

    .line 21
    const/high16 v2, 0x3f800000    # 1.0f

    .line 23
    invoke-static {p1, v2}, Lcom/google/android/material/internal/b;->V(FF)Z

    .line 26
    move-result v3

    .line 27
    const/4 v4, 0x0

    .line 28
    if-eqz v3, :cond_5

    .line 30
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->V0()Z

    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_1

    .line 36
    iget p2, p0, Lcom/google/android/material/internal/b;->n:F

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget p2, p0, Lcom/google/android/material/internal/b;->m:F

    .line 41
    :goto_0
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->V0()Z

    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_2

    .line 47
    iget v3, p0, Lcom/google/android/material/internal/b;->g0:F

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    iget v3, p0, Lcom/google/android/material/internal/b;->h0:F

    .line 52
    :goto_1
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->V0()Z

    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_3

    .line 58
    move v5, v2

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    iget v5, p0, Lcom/google/android/material/internal/b;->m:F

    .line 62
    iget v6, p0, Lcom/google/android/material/internal/b;->n:F

    .line 64
    iget-object v7, p0, Lcom/google/android/material/internal/b;->X:Landroid/animation/TimeInterpolator;

    .line 66
    invoke-static {v5, v6, p1, v7}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 69
    move-result v5

    .line 70
    iget v6, p0, Lcom/google/android/material/internal/b;->m:F

    .line 72
    div-float/2addr v5, v6

    .line 73
    :goto_2
    iput v5, p0, Lcom/google/android/material/internal/b;->L:F

    .line 75
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->V0()Z

    .line 78
    move-result v5

    .line 79
    if-eqz v5, :cond_4

    .line 81
    goto :goto_3

    .line 82
    :cond_4
    move v0, v1

    .line 83
    :goto_3
    iget-object v1, p0, Lcom/google/android/material/internal/b;->x:Landroid/graphics/Typeface;

    .line 85
    move-object v6, v1

    .line 86
    move v1, v0

    .line 87
    goto :goto_6

    .line 88
    :cond_5
    iget v3, p0, Lcom/google/android/material/internal/b;->m:F

    .line 90
    iget v5, p0, Lcom/google/android/material/internal/b;->h0:F

    .line 92
    iget-object v6, p0, Lcom/google/android/material/internal/b;->A:Landroid/graphics/Typeface;

    .line 94
    invoke-static {p1, v4}, Lcom/google/android/material/internal/b;->V(FF)Z

    .line 97
    move-result v7

    .line 98
    if-eqz v7, :cond_6

    .line 100
    iput v2, p0, Lcom/google/android/material/internal/b;->L:F

    .line 102
    goto :goto_4

    .line 103
    :cond_6
    iget v7, p0, Lcom/google/android/material/internal/b;->m:F

    .line 105
    iget v8, p0, Lcom/google/android/material/internal/b;->n:F

    .line 107
    iget-object v9, p0, Lcom/google/android/material/internal/b;->X:Landroid/animation/TimeInterpolator;

    .line 109
    invoke-static {v7, v8, p1, v9}, Lcom/google/android/material/internal/b;->a0(FFFLandroid/animation/TimeInterpolator;)F

    .line 112
    move-result v7

    .line 113
    iget v8, p0, Lcom/google/android/material/internal/b;->m:F

    .line 115
    div-float/2addr v7, v8

    .line 116
    iput v7, p0, Lcom/google/android/material/internal/b;->L:F

    .line 118
    :goto_4
    iget v7, p0, Lcom/google/android/material/internal/b;->n:F

    .line 120
    iget v8, p0, Lcom/google/android/material/internal/b;->m:F

    .line 122
    div-float/2addr v7, v8

    .line 123
    mul-float v8, v1, v7

    .line 125
    if-nez p2, :cond_8

    .line 127
    iget-boolean p2, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 129
    if-eqz p2, :cond_7

    .line 131
    goto :goto_5

    .line 132
    :cond_7
    cmpl-float p2, v8, v0

    .line 134
    if-lez p2, :cond_8

    .line 136
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->V0()Z

    .line 139
    move-result p2

    .line 140
    if-eqz p2, :cond_8

    .line 142
    div-float/2addr v0, v7

    .line 143
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 146
    move-result v1

    .line 147
    :cond_8
    :goto_5
    move p2, v3

    .line 148
    move v3, v5

    .line 149
    :goto_6
    const/high16 v0, 0x3f000000    # 0.5f

    .line 151
    cmpg-float p1, p1, v0

    .line 153
    if-gez p1, :cond_9

    .line 155
    iget p1, p0, Lcom/google/android/material/internal/b;->o0:I

    .line 157
    goto :goto_7

    .line 158
    :cond_9
    iget p1, p0, Lcom/google/android/material/internal/b;->p0:I

    .line 160
    :goto_7
    cmpl-float v0, v1, v4

    .line 162
    const/4 v4, 0x1

    .line 163
    const/4 v5, 0x0

    .line 164
    if-lez v0, :cond_12

    .line 166
    iget v0, p0, Lcom/google/android/material/internal/b;->M:F

    .line 168
    cmpl-float v0, v0, p2

    .line 170
    if-eqz v0, :cond_a

    .line 172
    move v0, v4

    .line 173
    goto :goto_8

    .line 174
    :cond_a
    move v0, v5

    .line 175
    :goto_8
    iget v7, p0, Lcom/google/android/material/internal/b;->i0:F

    .line 177
    cmpl-float v7, v7, v3

    .line 179
    if-eqz v7, :cond_b

    .line 181
    move v7, v4

    .line 182
    goto :goto_9

    .line 183
    :cond_b
    move v7, v5

    .line 184
    :goto_9
    iget-object v8, p0, Lcom/google/android/material/internal/b;->D:Landroid/graphics/Typeface;

    .line 186
    if-eq v8, v6, :cond_c

    .line 188
    move v8, v4

    .line 189
    goto :goto_a

    .line 190
    :cond_c
    move v8, v5

    .line 191
    :goto_a
    iget-object v9, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 193
    if-eqz v9, :cond_d

    .line 195
    invoke-virtual {v9}, Landroid/text/Layout;->getWidth()I

    .line 198
    move-result v9

    .line 199
    int-to-float v9, v9

    .line 200
    cmpl-float v9, v1, v9

    .line 202
    if-eqz v9, :cond_d

    .line 204
    move v9, v4

    .line 205
    goto :goto_b

    .line 206
    :cond_d
    move v9, v5

    .line 207
    :goto_b
    iget v10, p0, Lcom/google/android/material/internal/b;->R:I

    .line 209
    if-eq v10, p1, :cond_e

    .line 211
    move v10, v4

    .line 212
    goto :goto_c

    .line 213
    :cond_e
    move v10, v5

    .line 214
    :goto_c
    if-nez v0, :cond_10

    .line 216
    if-nez v7, :cond_10

    .line 218
    if-nez v9, :cond_10

    .line 220
    if-nez v8, :cond_10

    .line 222
    if-nez v10, :cond_10

    .line 224
    iget-boolean v0, p0, Lcom/google/android/material/internal/b;->T:Z

    .line 226
    if-eqz v0, :cond_f

    .line 228
    goto :goto_d

    .line 229
    :cond_f
    move v0, v5

    .line 230
    goto :goto_e

    .line 231
    :cond_10
    :goto_d
    move v0, v4

    .line 232
    :goto_e
    iput p2, p0, Lcom/google/android/material/internal/b;->M:F

    .line 234
    iput v3, p0, Lcom/google/android/material/internal/b;->i0:F

    .line 236
    iput-object v6, p0, Lcom/google/android/material/internal/b;->D:Landroid/graphics/Typeface;

    .line 238
    iput-boolean v5, p0, Lcom/google/android/material/internal/b;->T:Z

    .line 240
    iput p1, p0, Lcom/google/android/material/internal/b;->R:I

    .line 242
    iget-object p2, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 244
    iget v3, p0, Lcom/google/android/material/internal/b;->L:F

    .line 246
    cmpl-float v3, v3, v2

    .line 248
    if-eqz v3, :cond_11

    .line 250
    move v5, v4

    .line 251
    :cond_11
    invoke-virtual {p2, v5}, Landroid/graphics/Paint;->setLinearText(Z)V

    .line 254
    move v5, v0

    .line 255
    :cond_12
    iget-object p2, p0, Lcom/google/android/material/internal/b;->I:Ljava/lang/CharSequence;

    .line 257
    if-eqz p2, :cond_14

    .line 259
    if-eqz v5, :cond_13

    .line 261
    goto :goto_10

    .line 262
    :cond_13
    :goto_f
    return-void

    .line 263
    :cond_14
    :goto_10
    iget-object p2, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 265
    iget v0, p0, Lcom/google/android/material/internal/b;->M:F

    .line 267
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 270
    iget-object p2, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 272
    iget-object v0, p0, Lcom/google/android/material/internal/b;->D:Landroid/graphics/Typeface;

    .line 274
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 277
    iget-object p2, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 279
    iget v0, p0, Lcom/google/android/material/internal/b;->i0:F

    .line 281
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 284
    iget-object p2, p0, Lcom/google/android/material/internal/b;->H:Ljava/lang/CharSequence;

    .line 286
    invoke-direct {p0, p2}, Lcom/google/android/material/internal/b;->f(Ljava/lang/CharSequence;)Z

    .line 289
    move-result p2

    .line 290
    iput-boolean p2, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 292
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->U0()Z

    .line 295
    move-result p2

    .line 296
    if-eqz p2, :cond_15

    .line 298
    move v6, p1

    .line 299
    goto :goto_11

    .line 300
    :cond_15
    move v6, v4

    .line 301
    :goto_11
    iget-object v7, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 303
    iget-object v8, p0, Lcom/google/android/material/internal/b;->H:Ljava/lang/CharSequence;

    .line 305
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->V0()Z

    .line 308
    move-result p1

    .line 309
    if-eqz p1, :cond_16

    .line 311
    goto :goto_12

    .line 312
    :cond_16
    iget v2, p0, Lcom/google/android/material/internal/b;->L:F

    .line 314
    :goto_12
    mul-float v9, v1, v2

    .line 316
    iget-boolean v10, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 318
    move-object v5, p0

    .line 319
    invoke-direct/range {v5 .. v10}, Lcom/google/android/material/internal/b;->j(ILandroid/text/TextPaint;Ljava/lang/CharSequence;FZ)Landroid/text/StaticLayout;

    .line 322
    move-result-object p1

    .line 323
    iput-object p1, v5, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 325
    invoke-virtual {p1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 328
    move-result-object p1

    .line 329
    iput-object p1, v5, Lcom/google/android/material/internal/b;->I:Ljava/lang/CharSequence;

    .line 331
    return-void
.end method

.method private j(ILandroid/text/TextPaint;Ljava/lang/CharSequence;FZ)Landroid/text/StaticLayout;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 4
    :try_start_0
    sget-object v0, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception p1

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->O()Landroid/text/Layout$Alignment;

    .line 12
    move-result-object v0

    .line 13
    :goto_0
    float-to-int p4, p4

    .line 14
    invoke-static {p3, p2, p4}, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->c(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)Lcom/google/android/material/internal/StaticLayoutBuilderCompat;

    .line 17
    move-result-object p2

    .line 18
    iget-object p3, p0, Lcom/google/android/material/internal/b;->G:Landroid/text/TextUtils$TruncateAt;

    .line 20
    invoke-virtual {p2, p3}, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->e(Landroid/text/TextUtils$TruncateAt;)Lcom/google/android/material/internal/StaticLayoutBuilderCompat;

    .line 23
    invoke-virtual {p2, p5}, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->i(Z)Lcom/google/android/material/internal/StaticLayoutBuilderCompat;

    .line 26
    invoke-virtual {p2, v0}, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->d(Landroid/text/Layout$Alignment;)Lcom/google/android/material/internal/StaticLayoutBuilderCompat;

    .line 29
    const/4 p3, 0x0

    .line 30
    invoke-virtual {p2, p3}, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->h(Z)Lcom/google/android/material/internal/StaticLayoutBuilderCompat;

    .line 33
    invoke-virtual {p2, p1}, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->k(I)Lcom/google/android/material/internal/StaticLayoutBuilderCompat;

    .line 36
    iget p1, p0, Lcom/google/android/material/internal/b;->q0:F

    .line 38
    iget p3, p0, Lcom/google/android/material/internal/b;->r0:F

    .line 40
    invoke-virtual {p2, p1, p3}, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->j(FF)Lcom/google/android/material/internal/StaticLayoutBuilderCompat;

    .line 43
    iget p1, p0, Lcom/google/android/material/internal/b;->s0:I

    .line 45
    invoke-virtual {p2, p1}, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->g(I)Lcom/google/android/material/internal/StaticLayoutBuilderCompat;

    .line 48
    iget-object p1, p0, Lcom/google/android/material/internal/b;->t0:Lcom/google/android/material/internal/y;

    .line 50
    invoke-virtual {p2, p1}, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->m(Lcom/google/android/material/internal/y;)Lcom/google/android/material/internal/StaticLayoutBuilderCompat;

    .line 53
    invoke-virtual {p2}, Lcom/google/android/material/internal/StaticLayoutBuilderCompat;->a()Landroid/text/StaticLayout;

    .line 56
    move-result-object p1
    :try_end_0
    .catch Lcom/google/android/material/internal/StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    goto :goto_2

    .line 58
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 65
    const/4 p1, 0x0

    .line 66
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    return-object p1
.end method

.method private l(Landroid/graphics/Canvas;FF)V
    .locals 11
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Paint;->getAlpha()I

    .line 6
    move-result v0

    .line 7
    invoke-virtual/range {p1 .. p3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 10
    iget-boolean v1, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 12
    const/16 v2, 0x1f

    .line 14
    if-nez v1, :cond_1

    .line 16
    iget-object v1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 18
    iget v3, p0, Lcom/google/android/material/internal/b;->m0:F

    .line 20
    int-to-float v4, v0

    .line 21
    mul-float/2addr v3, v4

    .line 22
    float-to-int v3, v3

    .line 23
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 26
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 28
    if-lt v1, v2, :cond_0

    .line 30
    iget-object v1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 32
    iget v3, p0, Lcom/google/android/material/internal/b;->N:F

    .line 34
    iget v4, p0, Lcom/google/android/material/internal/b;->O:F

    .line 36
    iget v5, p0, Lcom/google/android/material/internal/b;->P:F

    .line 38
    iget v6, p0, Lcom/google/android/material/internal/b;->Q:I

    .line 40
    invoke-virtual {v1}, Landroid/graphics/Paint;->getAlpha()I

    .line 43
    move-result v7

    .line 44
    invoke-static {v6, v7}, Lcom/google/android/material/color/u;->a(II)I

    .line 47
    move-result v6

    .line 48
    invoke-virtual {v1, v3, v4, v5, v6}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 51
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 53
    invoke-virtual {v1, p1}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 56
    :cond_1
    iget-boolean v1, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 58
    if-nez v1, :cond_2

    .line 60
    iget-object v1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 62
    iget v4, p0, Lcom/google/android/material/internal/b;->l0:F

    .line 64
    int-to-float v5, v0

    .line 65
    mul-float/2addr v4, v5

    .line 66
    float-to-int v4, v4

    .line 67
    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 70
    :cond_2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 72
    if-lt v1, v2, :cond_3

    .line 74
    iget-object v4, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 76
    iget v5, p0, Lcom/google/android/material/internal/b;->N:F

    .line 78
    iget v6, p0, Lcom/google/android/material/internal/b;->O:F

    .line 80
    iget v7, p0, Lcom/google/android/material/internal/b;->P:F

    .line 82
    iget v8, p0, Lcom/google/android/material/internal/b;->Q:I

    .line 84
    invoke-virtual {v4}, Landroid/graphics/Paint;->getAlpha()I

    .line 87
    move-result v9

    .line 88
    invoke-static {v8, v9}, Lcom/google/android/material/color/u;->a(II)I

    .line 91
    move-result v8

    .line 92
    invoke-virtual {v4, v5, v6, v7, v8}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 95
    :cond_3
    iget-object v4, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 97
    const/4 v10, 0x0

    .line 98
    invoke-virtual {v4, v10}, Landroid/text/Layout;->getLineBaseline(I)I

    .line 101
    move-result v4

    .line 102
    iget-object v5, p0, Lcom/google/android/material/internal/b;->n0:Ljava/lang/CharSequence;

    .line 104
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 107
    move-result v6

    .line 108
    int-to-float v8, v4

    .line 109
    iget-object v9, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 111
    move-object v4, v5

    .line 112
    const/4 v5, 0x0

    .line 113
    const/4 v7, 0x0

    .line 114
    move-object v3, p1

    .line 115
    invoke-virtual/range {v3 .. v9}, Landroid/graphics/Canvas;->drawText(Ljava/lang/CharSequence;IIFFLandroid/graphics/Paint;)V

    .line 118
    if-lt v1, v2, :cond_4

    .line 120
    iget-object v1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 122
    iget v2, p0, Lcom/google/android/material/internal/b;->N:F

    .line 124
    iget v3, p0, Lcom/google/android/material/internal/b;->O:F

    .line 126
    iget v4, p0, Lcom/google/android/material/internal/b;->P:F

    .line 128
    iget v5, p0, Lcom/google/android/material/internal/b;->Q:I

    .line 130
    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 133
    :cond_4
    iget-boolean v1, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 135
    if-nez v1, :cond_6

    .line 137
    iget-object v1, p0, Lcom/google/android/material/internal/b;->n0:Ljava/lang/CharSequence;

    .line 139
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 146
    move-result-object v1

    .line 147
    const-string v2, "\u2026"

    .line 149
    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 152
    move-result v2

    .line 153
    if-eqz v2, :cond_5

    .line 155
    const/4 v2, 0x1

    .line 156
    invoke-static {v1, v2, v10}, Landroidx/core/content/g;->a(Ljava/lang/String;II)Ljava/lang/String;

    .line 159
    move-result-object v1

    .line 160
    :cond_5
    move-object v4, v1

    .line 161
    iget-object v1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 163
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 166
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 168
    invoke-virtual {v0, v10}, Landroid/text/Layout;->getLineEnd(I)I

    .line 171
    move-result v0

    .line 172
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 175
    move-result v1

    .line 176
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 179
    move-result v6

    .line 180
    const/4 v7, 0x0

    .line 181
    iget-object v9, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 183
    const/4 v5, 0x0

    .line 184
    move-object v3, p1

    .line 185
    invoke-virtual/range {v3 .. v9}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V

    .line 188
    :cond_6
    return-void
.end method

.method private m0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/internal/b;->l0:F

    .line 3
    iget-object p1, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 8
    return-void
.end method

.method private r0(Landroid/graphics/Typeface;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->F:Lcom/google/android/material/resources/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/material/resources/a;->c()V

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/internal/b;->z:Landroid/graphics/Typeface;

    .line 10
    if-eq v0, p1, :cond_2

    .line 12
    iput-object p1, p0, Lcom/google/android/material/internal/b;->z:Landroid/graphics/Typeface;

    .line 14
    iget-object v0, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0, p1}, Lcom/google/android/material/resources/h;->b(Landroid/content/res/Configuration;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/google/android/material/internal/b;->y:Landroid/graphics/Typeface;

    .line 34
    if-nez p1, :cond_1

    .line 36
    iget-object p1, p0, Lcom/google/android/material/internal/b;->z:Landroid/graphics/Typeface;

    .line 38
    :cond_1
    iput-object p1, p0, Lcom/google/android/material/internal/b;->x:Landroid/graphics/Typeface;

    .line 40
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    :cond_2
    const/4 p1, 0x0

    .line 43
    return p1
.end method

.method private s(II)F
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x11

    .line 3
    if-eq p2, v0, :cond_5

    .line 5
    and-int/lit8 v0, p2, 0x7

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const p1, 0x800005

    .line 14
    and-int v0, p2, p1

    .line 16
    if-eq v0, p1, :cond_3

    .line 18
    const/4 p1, 0x5

    .line 19
    and-int/2addr p2, p1

    .line 20
    if-ne p2, p1, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-boolean p1, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 25
    if-eqz p1, :cond_2

    .line 27
    iget-object p1, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 29
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 31
    int-to-float p1, p1

    .line 32
    iget p2, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 34
    sub-float/2addr p1, p2

    .line 35
    return p1

    .line 36
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 38
    iget p1, p1, Landroid/graphics/Rect;->left:I

    .line 40
    int-to-float p1, p1

    .line 41
    return p1

    .line 42
    :cond_3
    :goto_0
    iget-boolean p1, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 44
    if-eqz p1, :cond_4

    .line 46
    iget-object p1, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 48
    iget p1, p1, Landroid/graphics/Rect;->left:I

    .line 50
    int-to-float p1, p1

    .line 51
    return p1

    .line 52
    :cond_4
    iget-object p1, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 54
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 56
    int-to-float p1, p1

    .line 57
    iget p2, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 59
    sub-float/2addr p1, p2

    .line 60
    return p1

    .line 61
    :cond_5
    :goto_1
    int-to-float p1, p1

    .line 62
    const/high16 p2, 0x40000000    # 2.0f

    .line 64
    div-float/2addr p1, p2

    .line 65
    iget v0, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 67
    div-float/2addr v0, p2

    .line 68
    sub-float/2addr p1, v0

    .line 69
    return p1
.end method

.method private t(Landroid/graphics/RectF;II)F
    .locals 2
    .param p1    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/16 v0, 0x11

    .line 3
    if-eq p3, v0, :cond_5

    .line 5
    and-int/lit8 v0, p3, 0x7

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const p2, 0x800005

    .line 14
    and-int v0, p3, p2

    .line 16
    if-eq v0, p2, :cond_3

    .line 18
    const/4 p2, 0x5

    .line 19
    and-int/2addr p3, p2

    .line 20
    if-ne p3, p2, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-boolean p2, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 25
    if-eqz p2, :cond_2

    .line 27
    iget-object p1, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 29
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 31
    int-to-float p1, p1

    .line 32
    return p1

    .line 33
    :cond_2
    iget p1, p1, Landroid/graphics/RectF;->left:F

    .line 35
    iget p2, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 37
    add-float/2addr p1, p2

    .line 38
    return p1

    .line 39
    :cond_3
    :goto_0
    iget-boolean p2, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 41
    if-eqz p2, :cond_4

    .line 43
    iget p1, p1, Landroid/graphics/RectF;->left:F

    .line 45
    iget p2, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 47
    add-float/2addr p1, p2

    .line 48
    return p1

    .line 49
    :cond_4
    iget-object p1, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 51
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 53
    int-to-float p1, p1

    .line 54
    return p1

    .line 55
    :cond_5
    :goto_1
    int-to-float p1, p2

    .line 56
    const/high16 p2, 0x40000000    # 2.0f

    .line 58
    div-float/2addr p1, p2

    .line 59
    iget p3, p0, Lcom/google/android/material/internal/b;->k0:F

    .line 61
    div-float/2addr p3, p2

    .line 62
    add-float/2addr p3, p1

    .line 63
    return p3
.end method

.method private x(Landroid/content/res/ColorStateList;)I
    .locals 2
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/internal/b;->S:[I

    .line 7
    if-eqz v1, :cond_1

    .line 9
    invoke-virtual {p1, v1, v0}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method private y()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->o:Landroid/content/res/ColorStateList;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/internal/b;->x(Landroid/content/res/ColorStateList;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private z0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/internal/b;->m0:F

    .line 3
    iget-object p1, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 8
    return-void
.end method


# virtual methods
.method public A()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->o0:I

    .line 3
    return v0
.end method

.method public A0(Landroid/content/res/ColorStateList;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->o:Landroid/content/res/ColorStateList;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Lcom/google/android/material/internal/b;->o:Landroid/content/res/ColorStateList;

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public B()Landroid/content/res/ColorStateList;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->o:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method public B0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->k:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/internal/b;->k:I

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public C()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/internal/b;->S(Landroid/text/TextPaint;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 8
    invoke-virtual {v0}, Landroid/graphics/Paint;->ascent()F

    .line 11
    move-result v0

    .line 12
    neg-float v0, v0

    .line 13
    iget-object v1, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 15
    invoke-virtual {v1}, Landroid/graphics/Paint;->descent()F

    .line 18
    move-result v1

    .line 19
    add-float/2addr v1, v0

    .line 20
    return v1
.end method

.method public C0(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->m:F

    .line 3
    cmpl-float v0, v0, p1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput p1, p0, Lcom/google/android/material/internal/b;->m:F

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 13
    :cond_0
    return-void
.end method

.method public D()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->k:I

    .line 3
    return v0
.end method

.method public D0(Landroid/graphics/Typeface;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/b;->E0(Landroid/graphics/Typeface;)Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public E()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->v0:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    int-to-float v0, v0

    .line 7
    return v0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/internal/b;->F()F

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public F()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/internal/b;->S(Landroid/text/TextPaint;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 8
    invoke-virtual {v0}, Landroid/graphics/Paint;->ascent()F

    .line 11
    move-result v0

    .line 12
    neg-float v0, v0

    .line 13
    return v0
.end method

.method public F0(F)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    invoke-static {p1, v0, v1}, Lo1/a;->d(FFF)F

    .line 7
    move-result p1

    .line 8
    iget v0, p0, Lcom/google/android/material/internal/b;->b:F

    .line 10
    cmpl-float v0, p1, v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iput p1, p0, Lcom/google/android/material/internal/b;->b:F

    .line 16
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->c()V

    .line 19
    :cond_0
    return-void
.end method

.method public G()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->m:F

    .line 3
    return v0
.end method

.method public G0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 3
    return-void
.end method

.method public H()Landroid/graphics/Typeface;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->A:Landroid/graphics/Typeface;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    sget-object v0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 8
    return-object v0
.end method

.method public H0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/internal/b;->d:F

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->e()F

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/google/android/material/internal/b;->e:F

    .line 9
    return-void
.end method

.method public I()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->b:F

    .line 3
    return v0
.end method

.method public I0(I)V
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/internal/b;->s0:I

    .line 3
    return-void
.end method

.method public J()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->e:F

    .line 3
    return v0
.end method

.method public K()I
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->s0:I

    .line 3
    return v0
.end method

.method public K0(F)V
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/internal/b;->q0:F

    .line 3
    return-void
.end method

.method public L()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/text/StaticLayout;->getLineCount()I

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public L0(F)V
    .locals 0
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/internal/b;->r0:F

    .line 3
    return-void
.end method

.method public M()F
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 3
    invoke-virtual {v0}, Landroid/text/Layout;->getSpacingAdd()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public M0(Landroid/animation/TimeInterpolator;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/internal/b;->W:Landroid/animation/TimeInterpolator;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 7
    return-void
.end method

.method public N()F
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 3
    invoke-virtual {v0}, Landroid/text/Layout;->getSpacingMultiplier()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public N0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/internal/b;->K:Z

    .line 3
    return-void
.end method

.method public final O0([I)Z
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/internal/b;->S:[I

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/internal/b;->Y()Z

    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    return v0
.end method

.method public P()Landroid/animation/TimeInterpolator;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->W:Landroid/animation/TimeInterpolator;

    .line 3
    return-object v0
.end method

.method public P0(Lcom/google/android/material/internal/y;)V
    .locals 1
    .param p1    # Lcom/google/android/material/internal/y;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->t0:Lcom/google/android/material/internal/y;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Lcom/google/android/material/internal/b;->t0:Lcom/google/android/material/internal/y;

    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public Q()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->H:Ljava/lang/CharSequence;

    .line 3
    return-object v0
.end method

.method public Q0(Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-object v0, p0, Lcom/google/android/material/internal/b;->H:Ljava/lang/CharSequence;

    .line 5
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/google/android/material/internal/b;->H:Ljava/lang/CharSequence;

    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lcom/google/android/material/internal/b;->I:Ljava/lang/CharSequence;

    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 22
    return-void
.end method

.method public R0(Landroid/animation/TimeInterpolator;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/internal/b;->X:Landroid/animation/TimeInterpolator;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 7
    return-void
.end method

.method public S0(Landroid/text/TextUtils$TruncateAt;)V
    .locals 0
    .param p1    # Landroid/text/TextUtils$TruncateAt;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/internal/b;->G:Landroid/text/TextUtils$TruncateAt;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 7
    return-void
.end method

.method public T()Landroid/text/TextUtils$TruncateAt;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->G:Landroid/text/TextUtils$TruncateAt;

    .line 3
    return-object v0
.end method

.method public T0(Landroid/graphics/Typeface;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/b;->r0(Landroid/graphics/Typeface;)Z

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/b;->E0(Landroid/graphics/Typeface;)Z

    .line 8
    move-result p1

    .line 9
    if-nez v0, :cond_1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 16
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 19
    return-void
.end method

.method public W0(I)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/internal/b;->R(Landroid/text/TextPaint;)V

    .line 6
    iget v2, p0, Lcom/google/android/material/internal/b;->p0:I

    .line 8
    iget-object v3, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 10
    iget-object v4, p0, Lcom/google/android/material/internal/b;->H:Ljava/lang/CharSequence;

    .line 12
    int-to-float v9, p1

    .line 13
    iget p1, p0, Lcom/google/android/material/internal/b;->n:F

    .line 15
    iget v0, p0, Lcom/google/android/material/internal/b;->m:F

    .line 17
    div-float/2addr p1, v0

    .line 18
    mul-float v5, p1, v9

    .line 20
    iget-boolean v6, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 22
    move-object v1, p0

    .line 23
    invoke-direct/range {v1 .. v6}, Lcom/google/android/material/internal/b;->j(ILandroid/text/TextPaint;Ljava/lang/CharSequence;FZ)Landroid/text/StaticLayout;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/text/Layout;->getHeight()I

    .line 30
    move-result p1

    .line 31
    iput p1, v1, Lcom/google/android/material/internal/b;->u0:I

    .line 33
    iget-object p1, v1, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 35
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/b;->S(Landroid/text/TextPaint;)V

    .line 38
    iget v6, v1, Lcom/google/android/material/internal/b;->o0:I

    .line 40
    iget-object v7, v1, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 42
    iget-object v8, v1, Lcom/google/android/material/internal/b;->H:Ljava/lang/CharSequence;

    .line 44
    iget-boolean v10, v1, Lcom/google/android/material/internal/b;->J:Z

    .line 46
    move-object v5, v1

    .line 47
    invoke-direct/range {v5 .. v10}, Lcom/google/android/material/internal/b;->j(ILandroid/text/TextPaint;Ljava/lang/CharSequence;FZ)Landroid/text/StaticLayout;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroid/text/Layout;->getHeight()I

    .line 54
    move-result p1

    .line 55
    iput p1, v1, Lcom/google/android/material/internal/b;->v0:I

    .line 57
    return-void
.end method

.method public X()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/internal/b;->K:Z

    .line 3
    return v0
.end method

.method public final Y()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->p:Landroid/content/res/ColorStateList;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/internal/b;->o:Landroid/content/res/ColorStateList;

    .line 13
    if-eqz v0, :cond_2

    .line 15
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 21
    :cond_1
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_2
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public b0(Landroid/content/res/Configuration;)V
    .locals 2
    .param p1    # Landroid/content/res/Configuration;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1f

    .line 5
    if-lt v0, v1, :cond_4

    .line 7
    iget-object v0, p0, Lcom/google/android/material/internal/b;->z:Landroid/graphics/Typeface;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-static {p1, v0}, Lcom/google/android/material/resources/h;->b(Landroid/content/res/Configuration;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/google/android/material/internal/b;->y:Landroid/graphics/Typeface;

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/internal/b;->C:Landroid/graphics/Typeface;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    invoke-static {p1, v0}, Lcom/google/android/material/resources/h;->b(Landroid/content/res/Configuration;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/google/android/material/internal/b;->B:Landroid/graphics/Typeface;

    .line 27
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/internal/b;->y:Landroid/graphics/Typeface;

    .line 29
    if-eqz p1, :cond_2

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/internal/b;->z:Landroid/graphics/Typeface;

    .line 34
    :goto_0
    iput-object p1, p0, Lcom/google/android/material/internal/b;->x:Landroid/graphics/Typeface;

    .line 36
    iget-object p1, p0, Lcom/google/android/material/internal/b;->B:Landroid/graphics/Typeface;

    .line 38
    if-eqz p1, :cond_3

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    iget-object p1, p0, Lcom/google/android/material/internal/b;->C:Landroid/graphics/Typeface;

    .line 43
    :goto_1
    iput-object p1, p0, Lcom/google/android/material/internal/b;->A:Landroid/graphics/Typeface;

    .line 45
    const/4 p1, 0x1

    .line 46
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 49
    :cond_4
    return-void
.end method

.method public d0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 5
    return-void
.end method

.method public e0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 14
    move-result v0

    .line 15
    if-gtz v0, :cond_1

    .line 17
    :cond_0
    if-eqz p1, :cond_2

    .line 19
    :cond_1
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/b;->b(Z)V

    .line 22
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->c()V

    .line 25
    :cond_2
    return-void
.end method

.method public g0(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->p:Landroid/content/res/ColorStateList;

    .line 3
    if-ne v0, p1, :cond_1

    .line 5
    iget-object v0, p0, Lcom/google/android/material/internal/b;->o:Landroid/content/res/ColorStateList;

    .line 7
    if-eq v0, p1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void

    .line 11
    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/google/android/material/internal/b;->p:Landroid/content/res/ColorStateList;

    .line 13
    iput-object p1, p0, Lcom/google/android/material/internal/b;->o:Landroid/content/res/ColorStateList;

    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 19
    return-void
.end method

.method public h0(IIII)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Lcom/google/android/material/internal/b;->f0(Landroid/graphics/Rect;IIII)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 11
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lcom/google/android/material/internal/b;->T:Z

    .line 17
    :cond_0
    return-void
.end method

.method public i0(Landroid/graphics/Rect;)V
    .locals 3
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 3
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 5
    iget v2, p1, Landroid/graphics/Rect;->right:I

    .line 7
    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    .line 9
    invoke-virtual {p0, v0, v1, v2, p1}, Lcom/google/android/material/internal/b;->h0(IIII)V

    .line 12
    return-void
.end method

.method public j0(IIII)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->i:Landroid/graphics/Rect;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    new-instance v0, Landroid/graphics/Rect;

    .line 8
    invoke-direct {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 11
    iput-object v0, p0, Lcom/google/android/material/internal/b;->i:Landroid/graphics/Rect;

    .line 13
    iput-boolean v1, p0, Lcom/google/android/material/internal/b;->T:Z

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/internal/b;->i:Landroid/graphics/Rect;

    .line 17
    invoke-static {v0, p1, p2, p3, p4}, Lcom/google/android/material/internal/b;->f0(Landroid/graphics/Rect;IIII)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    iget-object v0, p0, Lcom/google/android/material/internal/b;->i:Landroid/graphics/Rect;

    .line 25
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 28
    iput-boolean v1, p0, Lcom/google/android/material/internal/b;->T:Z

    .line 30
    :cond_1
    return-void
.end method

.method public k(Landroid/graphics/Canvas;)V
    .locals 5
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/internal/b;->I:Ljava/lang/CharSequence;

    .line 7
    if-eqz v1, :cond_3

    .line 9
    iget-object v1, p0, Lcom/google/android/material/internal/b;->j:Landroid/graphics/RectF;

    .line 11
    invoke-virtual {v1}, Landroid/graphics/RectF;->width()F

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    cmpl-float v1, v1, v2

    .line 18
    if-lez v1, :cond_3

    .line 20
    iget-object v1, p0, Lcom/google/android/material/internal/b;->j:Landroid/graphics/RectF;

    .line 22
    invoke-virtual {v1}, Landroid/graphics/RectF;->height()F

    .line 25
    move-result v1

    .line 26
    cmpl-float v1, v1, v2

    .line 28
    if-lez v1, :cond_3

    .line 30
    iget-object v1, p0, Lcom/google/android/material/internal/b;->U:Landroid/text/TextPaint;

    .line 32
    iget v2, p0, Lcom/google/android/material/internal/b;->M:F

    .line 34
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 37
    iget v1, p0, Lcom/google/android/material/internal/b;->v:F

    .line 39
    iget v2, p0, Lcom/google/android/material/internal/b;->w:F

    .line 41
    iget v3, p0, Lcom/google/android/material/internal/b;->L:F

    .line 43
    const/high16 v4, 0x3f800000    # 1.0f

    .line 45
    cmpl-float v4, v3, v4

    .line 47
    if-eqz v4, :cond_0

    .line 49
    iget-boolean v4, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 51
    if-nez v4, :cond_0

    .line 53
    invoke-virtual {p1, v3, v3, v1, v2}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 56
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->U0()Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_2

    .line 62
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->V0()Z

    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_2

    .line 68
    iget-boolean v3, p0, Lcom/google/android/material/internal/b;->c:Z

    .line 70
    if-eqz v3, :cond_1

    .line 72
    iget v3, p0, Lcom/google/android/material/internal/b;->b:F

    .line 74
    iget v4, p0, Lcom/google/android/material/internal/b;->e:F

    .line 76
    cmpl-float v3, v3, v4

    .line 78
    if-lez v3, :cond_2

    .line 80
    :cond_1
    iget v1, p0, Lcom/google/android/material/internal/b;->v:F

    .line 82
    iget-object v3, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 84
    const/4 v4, 0x0

    .line 85
    invoke-virtual {v3, v4}, Landroid/text/StaticLayout;->getLineStart(I)I

    .line 88
    move-result v3

    .line 89
    int-to-float v3, v3

    .line 90
    sub-float/2addr v1, v3

    .line 91
    invoke-direct {p0, p1, v1, v2}, Lcom/google/android/material/internal/b;->l(Landroid/graphics/Canvas;FF)V

    .line 94
    goto :goto_0

    .line 95
    :cond_2
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 98
    iget-object v1, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 100
    invoke-virtual {v1, p1}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 103
    :goto_0
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 106
    :cond_3
    return-void
.end method

.method public k0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->p0:I

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/internal/b;->p0:I

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public l0(I)V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/resources/d;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1, p1}, Lcom/google/android/material/resources/d;-><init>(Landroid/content/Context;I)V

    .line 12
    invoke-virtual {v0}, Lcom/google/android/material/resources/d;->k()Landroid/content/res/ColorStateList;

    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 18
    invoke-virtual {v0}, Lcom/google/android/material/resources/d;->k()Landroid/content/res/ColorStateList;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/google/android/material/internal/b;->p:Landroid/content/res/ColorStateList;

    .line 24
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/material/resources/d;->l()F

    .line 27
    move-result p1

    .line 28
    const/4 v1, 0x0

    .line 29
    cmpl-float p1, p1, v1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-virtual {v0}, Lcom/google/android/material/resources/d;->l()F

    .line 36
    move-result p1

    .line 37
    iput p1, p0, Lcom/google/android/material/internal/b;->n:F

    .line 39
    :cond_1
    iget-object p1, v0, Lcom/google/android/material/resources/d;->c:Landroid/content/res/ColorStateList;

    .line 41
    if-eqz p1, :cond_2

    .line 43
    iput-object p1, p0, Lcom/google/android/material/internal/b;->b0:Landroid/content/res/ColorStateList;

    .line 45
    :cond_2
    iget p1, v0, Lcom/google/android/material/resources/d;->i:F

    .line 47
    iput p1, p0, Lcom/google/android/material/internal/b;->Z:F

    .line 49
    iget p1, v0, Lcom/google/android/material/resources/d;->j:F

    .line 51
    iput p1, p0, Lcom/google/android/material/internal/b;->a0:F

    .line 53
    iget p1, v0, Lcom/google/android/material/resources/d;->k:F

    .line 55
    iput p1, p0, Lcom/google/android/material/internal/b;->Y:F

    .line 57
    iget p1, v0, Lcom/google/android/material/resources/d;->m:F

    .line 59
    iput p1, p0, Lcom/google/android/material/internal/b;->g0:F

    .line 61
    iget-object p1, p0, Lcom/google/android/material/internal/b;->F:Lcom/google/android/material/resources/a;

    .line 63
    if-eqz p1, :cond_3

    .line 65
    invoke-virtual {p1}, Lcom/google/android/material/resources/a;->c()V

    .line 68
    :cond_3
    new-instance p1, Lcom/google/android/material/resources/a;

    .line 70
    new-instance v1, Lcom/google/android/material/internal/b$a;

    .line 72
    invoke-direct {v1, p0}, Lcom/google/android/material/internal/b$a;-><init>(Lcom/google/android/material/internal/b;)V

    .line 75
    invoke-virtual {v0}, Lcom/google/android/material/resources/d;->e()Landroid/graphics/Typeface;

    .line 78
    move-result-object v2

    .line 79
    invoke-direct {p1, v1, v2}, Lcom/google/android/material/resources/a;-><init>(Lcom/google/android/material/resources/a$a;Landroid/graphics/Typeface;)V

    .line 82
    iput-object p1, p0, Lcom/google/android/material/internal/b;->F:Lcom/google/android/material/resources/a;

    .line 84
    iget-object p1, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 86
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 89
    move-result-object p1

    .line 90
    iget-object v1, p0, Lcom/google/android/material/internal/b;->F:Lcom/google/android/material/resources/a;

    .line 92
    invoke-virtual {v0, p1, v1}, Lcom/google/android/material/resources/d;->h(Landroid/content/Context;Lcom/google/android/material/resources/f;)V

    .line 95
    const/4 p1, 0x0

    .line 96
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 99
    return-void
.end method

.method public m()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/internal/b;->R(Landroid/text/TextPaint;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 8
    invoke-virtual {v0}, Landroid/graphics/Paint;->ascent()F

    .line 11
    move-result v0

    .line 12
    neg-float v0, v0

    .line 13
    iget-object v1, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 15
    invoke-virtual {v1}, Landroid/graphics/Paint;->descent()F

    .line 18
    move-result v1

    .line 19
    add-float/2addr v1, v0

    .line 20
    return v1
.end method

.method public n()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/internal/b;->R(Landroid/text/TextPaint;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/internal/b;->V:Landroid/text/TextPaint;

    .line 8
    invoke-virtual {v0}, Landroid/graphics/Paint;->ascent()F

    .line 11
    move-result v0

    .line 12
    neg-float v0, v0

    .line 13
    return v0
.end method

.method public n0(Landroid/content/res/ColorStateList;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->p:Landroid/content/res/ColorStateList;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Lcom/google/android/material/internal/b;->p:Landroid/content/res/ColorStateList;

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public o(Landroid/graphics/RectF;II)V
    .locals 2
    .param p1    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->H:Ljava/lang/CharSequence;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/internal/b;->f(Ljava/lang/CharSequence;)Z

    .line 6
    move-result v0

    .line 7
    iput-boolean v0, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 9
    invoke-direct {p0, p2, p3}, Lcom/google/android/material/internal/b;->s(II)F

    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 15
    iget v1, v1, Landroid/graphics/Rect;->left:I

    .line 17
    int-to-float v1, v1

    .line 18
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 21
    move-result v0

    .line 22
    iput v0, p1, Landroid/graphics/RectF;->left:F

    .line 24
    iget-object v0, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 26
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 28
    int-to-float v0, v0

    .line 29
    iput v0, p1, Landroid/graphics/RectF;->top:F

    .line 31
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/internal/b;->t(Landroid/graphics/RectF;II)F

    .line 34
    move-result p2

    .line 35
    iget-object p3, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 37
    iget p3, p3, Landroid/graphics/Rect;->right:I

    .line 39
    int-to-float p3, p3

    .line 40
    invoke-static {p2, p3}, Ljava/lang/Math;->min(FF)F

    .line 43
    move-result p2

    .line 44
    iput p2, p1, Landroid/graphics/RectF;->right:F

    .line 46
    iget-object p2, p0, Lcom/google/android/material/internal/b;->h:Landroid/graphics/Rect;

    .line 48
    iget p2, p2, Landroid/graphics/Rect;->top:I

    .line 50
    int-to-float p2, p2

    .line 51
    invoke-virtual {p0}, Lcom/google/android/material/internal/b;->r()F

    .line 54
    move-result p3

    .line 55
    add-float/2addr p3, p2

    .line 56
    iput p3, p1, Landroid/graphics/RectF;->bottom:F

    .line 58
    iget-object p2, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 60
    if-eqz p2, :cond_1

    .line 62
    invoke-direct {p0}, Lcom/google/android/material/internal/b;->V0()Z

    .line 65
    move-result p2

    .line 66
    if-nez p2, :cond_1

    .line 68
    iget-object p2, p0, Lcom/google/android/material/internal/b;->j0:Landroid/text/StaticLayout;

    .line 70
    invoke-virtual {p2}, Landroid/text/StaticLayout;->getLineCount()I

    .line 73
    move-result p3

    .line 74
    add-int/lit8 p3, p3, -0x1

    .line 76
    invoke-virtual {p2, p3}, Landroid/text/Layout;->getLineWidth(I)F

    .line 79
    move-result p2

    .line 80
    iget p3, p0, Lcom/google/android/material/internal/b;->n:F

    .line 82
    iget v0, p0, Lcom/google/android/material/internal/b;->m:F

    .line 84
    div-float/2addr p3, v0

    .line 85
    mul-float/2addr p3, p2

    .line 86
    iget-boolean p2, p0, Lcom/google/android/material/internal/b;->J:Z

    .line 88
    if-eqz p2, :cond_0

    .line 90
    iget p2, p1, Landroid/graphics/RectF;->right:F

    .line 92
    sub-float/2addr p2, p3

    .line 93
    iput p2, p1, Landroid/graphics/RectF;->left:F

    .line 95
    return-void

    .line 96
    :cond_0
    iget p2, p1, Landroid/graphics/RectF;->left:F

    .line 98
    add-float/2addr p2, p3

    .line 99
    iput p2, p1, Landroid/graphics/RectF;->right:F

    .line 101
    :cond_1
    return-void
.end method

.method public o0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->l:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/internal/b;->l:I

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public p()Landroid/content/res/ColorStateList;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->p:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method public p0(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->n:F

    .line 3
    cmpl-float v0, v0, p1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput p1, p0, Lcom/google/android/material/internal/b;->n:F

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 13
    :cond_0
    return-void
.end method

.method public q()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->l:I

    .line 3
    return v0
.end method

.method public q0(Landroid/graphics/Typeface;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/b;->r0(Landroid/graphics/Typeface;)Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public r()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->u0:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    int-to-float v0, v0

    .line 7
    return v0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/internal/b;->n()F

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public s0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/internal/b;->f:I

    .line 3
    return-void
.end method

.method public t0(IIII)V
    .locals 6

    .prologue
    .line 1
    const/4 v5, 0x1

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/internal/b;->u0(IIIIZ)V

    .line 10
    return-void
.end method

.method public u()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->n:F

    .line 3
    return v0
.end method

.method public u0(IIIIZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Lcom/google/android/material/internal/b;->f0(Landroid/graphics/Rect;IIII)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-boolean v0, p0, Lcom/google/android/material/internal/b;->w0:Z

    .line 11
    if-eq p5, v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/internal/b;->g:Landroid/graphics/Rect;

    .line 17
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Lcom/google/android/material/internal/b;->T:Z

    .line 23
    iput-boolean p5, p0, Lcom/google/android/material/internal/b;->w0:Z

    .line 25
    return-void
.end method

.method public v()Landroid/graphics/Typeface;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->x:Landroid/graphics/Typeface;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    sget-object v0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 8
    return-object v0
.end method

.method public v0(Landroid/graphics/Rect;)V
    .locals 6
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v1, p1, Landroid/graphics/Rect;->left:I

    .line 3
    iget v2, p1, Landroid/graphics/Rect;->top:I

    .line 5
    iget v3, p1, Landroid/graphics/Rect;->right:I

    .line 7
    iget v4, p1, Landroid/graphics/Rect;->bottom:I

    .line 9
    const/4 v5, 0x1

    .line 10
    move-object v0, p0

    .line 11
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/internal/b;->u0(IIIIZ)V

    .line 14
    return-void
.end method

.method public w()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/b;->p:Landroid/content/res/ColorStateList;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/internal/b;->x(Landroid/content/res/ColorStateList;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w0(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->h0:F

    .line 3
    cmpl-float v0, v0, p1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput p1, p0, Lcom/google/android/material/internal/b;->h0:F

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 13
    :cond_0
    return-void
.end method

.method public x0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->o0:I

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/internal/b;->o0:I

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public y0(I)V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/resources/d;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1, p1}, Lcom/google/android/material/resources/d;-><init>(Landroid/content/Context;I)V

    .line 12
    invoke-virtual {v0}, Lcom/google/android/material/resources/d;->k()Landroid/content/res/ColorStateList;

    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 18
    invoke-virtual {v0}, Lcom/google/android/material/resources/d;->k()Landroid/content/res/ColorStateList;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/google/android/material/internal/b;->o:Landroid/content/res/ColorStateList;

    .line 24
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/material/resources/d;->l()F

    .line 27
    move-result p1

    .line 28
    const/4 v1, 0x0

    .line 29
    cmpl-float p1, p1, v1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-virtual {v0}, Lcom/google/android/material/resources/d;->l()F

    .line 36
    move-result p1

    .line 37
    iput p1, p0, Lcom/google/android/material/internal/b;->m:F

    .line 39
    :cond_1
    iget-object p1, v0, Lcom/google/android/material/resources/d;->c:Landroid/content/res/ColorStateList;

    .line 41
    if-eqz p1, :cond_2

    .line 43
    iput-object p1, p0, Lcom/google/android/material/internal/b;->f0:Landroid/content/res/ColorStateList;

    .line 45
    :cond_2
    iget p1, v0, Lcom/google/android/material/resources/d;->i:F

    .line 47
    iput p1, p0, Lcom/google/android/material/internal/b;->d0:F

    .line 49
    iget p1, v0, Lcom/google/android/material/resources/d;->j:F

    .line 51
    iput p1, p0, Lcom/google/android/material/internal/b;->e0:F

    .line 53
    iget p1, v0, Lcom/google/android/material/resources/d;->k:F

    .line 55
    iput p1, p0, Lcom/google/android/material/internal/b;->c0:F

    .line 57
    iget p1, v0, Lcom/google/android/material/resources/d;->m:F

    .line 59
    iput p1, p0, Lcom/google/android/material/internal/b;->h0:F

    .line 61
    iget-object p1, p0, Lcom/google/android/material/internal/b;->E:Lcom/google/android/material/resources/a;

    .line 63
    if-eqz p1, :cond_3

    .line 65
    invoke-virtual {p1}, Lcom/google/android/material/resources/a;->c()V

    .line 68
    :cond_3
    new-instance p1, Lcom/google/android/material/resources/a;

    .line 70
    new-instance v1, Lcom/google/android/material/internal/b$b;

    .line 72
    invoke-direct {v1, p0}, Lcom/google/android/material/internal/b$b;-><init>(Lcom/google/android/material/internal/b;)V

    .line 75
    invoke-virtual {v0}, Lcom/google/android/material/resources/d;->e()Landroid/graphics/Typeface;

    .line 78
    move-result-object v2

    .line 79
    invoke-direct {p1, v1, v2}, Lcom/google/android/material/resources/a;-><init>(Lcom/google/android/material/resources/a$a;Landroid/graphics/Typeface;)V

    .line 82
    iput-object p1, p0, Lcom/google/android/material/internal/b;->E:Lcom/google/android/material/resources/a;

    .line 84
    iget-object p1, p0, Lcom/google/android/material/internal/b;->a:Landroid/view/View;

    .line 86
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 89
    move-result-object p1

    .line 90
    iget-object v1, p0, Lcom/google/android/material/internal/b;->E:Lcom/google/android/material/resources/a;

    .line 92
    invoke-virtual {v0, p1, v1}, Lcom/google/android/material/resources/d;->h(Landroid/content/Context;Lcom/google/android/material/resources/f;)V

    .line 95
    const/4 p1, 0x0

    .line 96
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/b;->e0(Z)V

    .line 99
    return-void
.end method

.method public z()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/internal/b;->q:I

    .line 3
    return v0
.end method

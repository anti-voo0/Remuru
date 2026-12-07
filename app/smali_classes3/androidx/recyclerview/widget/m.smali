.class Landroidx/recyclerview/widget/m;
.super Landroidx/recyclerview/widget/RecyclerView$o;
.source "FastScroller.java"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$r;


# annotations
.annotation build Landroidx/annotation/m1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/m$d;,
        Landroidx/recyclerview/widget/m$c;
    }
.end annotation


# static fields
.field private static final D:I = 0x0

.field private static final E:I = 0x1

.field private static final F:I = 0x2

.field private static final G:I = 0x0

.field private static final H:I = 0x1

.field private static final I:I = 0x2

.field private static final J:I = 0x0

.field private static final K:I = 0x1

.field private static final L:I = 0x2

.field private static final M:I = 0x3

.field private static final N:I = 0x1f4

.field private static final O:I = 0x5dc

.field private static final P:I = 0x4b0

.field private static final Q:I = 0x1f4

.field private static final R:I = 0xff

.field private static final S:[I

.field private static final T:[I


# instance fields
.field A:I

.field private final B:Ljava/lang/Runnable;

.field private final C:Landroidx/recyclerview/widget/RecyclerView$s;

.field private final a:I

.field private final b:I

.field final c:Landroid/graphics/drawable/StateListDrawable;

.field final d:Landroid/graphics/drawable/Drawable;

.field private final e:I

.field private final f:I

.field private final g:Landroid/graphics/drawable/StateListDrawable;

.field private final h:Landroid/graphics/drawable/Drawable;

.field private final i:I

.field private final j:I

.field k:I
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field l:I
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field m:F
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field n:I
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field o:I
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field p:F
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private q:I

.field private r:I

.field private s:Landroidx/recyclerview/widget/RecyclerView;

.field private t:Z

.field private u:Z

.field private v:I

.field private w:I

.field private final x:[I

.field private final y:[I

.field final z:Landroid/animation/ValueAnimator;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const v0, 0x10100a7

    .line 4
    filled-new-array {v0}, [I

    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Landroidx/recyclerview/widget/m;->S:[I

    .line 10
    const/4 v0, 0x0

    .line 11
    new-array v0, v0, [I

    .line 13
    sput-object v0, Landroidx/recyclerview/widget/m;->T:[I

    .line 15
    return-void
.end method

.method constructor <init>(Landroidx/recyclerview/widget/RecyclerView;Landroid/graphics/drawable/StateListDrawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/StateListDrawable;Landroid/graphics/drawable/Drawable;III)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$o;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/recyclerview/widget/m;->q:I

    .line 7
    iput v0, p0, Landroidx/recyclerview/widget/m;->r:I

    .line 9
    iput-boolean v0, p0, Landroidx/recyclerview/widget/m;->t:Z

    .line 11
    iput-boolean v0, p0, Landroidx/recyclerview/widget/m;->u:Z

    .line 13
    iput v0, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 15
    iput v0, p0, Landroidx/recyclerview/widget/m;->w:I

    .line 17
    const/4 v1, 0x2

    .line 18
    new-array v2, v1, [I

    .line 20
    iput-object v2, p0, Landroidx/recyclerview/widget/m;->x:[I

    .line 22
    new-array v2, v1, [I

    .line 24
    iput-object v2, p0, Landroidx/recyclerview/widget/m;->y:[I

    .line 26
    new-array v1, v1, [F

    .line 28
    fill-array-data v1, :array_0

    .line 31
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 34
    move-result-object v1

    .line 35
    iput-object v1, p0, Landroidx/recyclerview/widget/m;->z:Landroid/animation/ValueAnimator;

    .line 37
    iput v0, p0, Landroidx/recyclerview/widget/m;->A:I

    .line 39
    new-instance v0, Landroidx/recyclerview/widget/m$a;

    .line 41
    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/m$a;-><init>(Landroidx/recyclerview/widget/m;)V

    .line 44
    iput-object v0, p0, Landroidx/recyclerview/widget/m;->B:Ljava/lang/Runnable;

    .line 46
    new-instance v0, Landroidx/recyclerview/widget/m$b;

    .line 48
    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/m$b;-><init>(Landroidx/recyclerview/widget/m;)V

    .line 51
    iput-object v0, p0, Landroidx/recyclerview/widget/m;->C:Landroidx/recyclerview/widget/RecyclerView$s;

    .line 53
    iput-object p2, p0, Landroidx/recyclerview/widget/m;->c:Landroid/graphics/drawable/StateListDrawable;

    .line 55
    iput-object p3, p0, Landroidx/recyclerview/widget/m;->d:Landroid/graphics/drawable/Drawable;

    .line 57
    iput-object p4, p0, Landroidx/recyclerview/widget/m;->g:Landroid/graphics/drawable/StateListDrawable;

    .line 59
    iput-object p5, p0, Landroidx/recyclerview/widget/m;->h:Landroid/graphics/drawable/Drawable;

    .line 61
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 64
    move-result v0

    .line 65
    invoke-static {p6, v0}, Ljava/lang/Math;->max(II)I

    .line 68
    move-result v0

    .line 69
    iput v0, p0, Landroidx/recyclerview/widget/m;->e:I

    .line 71
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 74
    move-result v0

    .line 75
    invoke-static {p6, v0}, Ljava/lang/Math;->max(II)I

    .line 78
    move-result v0

    .line 79
    iput v0, p0, Landroidx/recyclerview/widget/m;->f:I

    .line 81
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 84
    move-result p4

    .line 85
    invoke-static {p6, p4}, Ljava/lang/Math;->max(II)I

    .line 88
    move-result p4

    .line 89
    iput p4, p0, Landroidx/recyclerview/widget/m;->i:I

    .line 91
    invoke-virtual {p5}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 94
    move-result p4

    .line 95
    invoke-static {p6, p4}, Ljava/lang/Math;->max(II)I

    .line 98
    move-result p4

    .line 99
    iput p4, p0, Landroidx/recyclerview/widget/m;->j:I

    .line 101
    iput p7, p0, Landroidx/recyclerview/widget/m;->a:I

    .line 103
    iput p8, p0, Landroidx/recyclerview/widget/m;->b:I

    .line 105
    const/16 p4, 0xff

    .line 107
    invoke-virtual {p2, p4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 110
    invoke-virtual {p3, p4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 113
    new-instance p2, Landroidx/recyclerview/widget/m$c;

    .line 115
    invoke-direct {p2, p0}, Landroidx/recyclerview/widget/m$c;-><init>(Landroidx/recyclerview/widget/m;)V

    .line 118
    invoke-virtual {v1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 121
    new-instance p2, Landroidx/recyclerview/widget/m$d;

    .line 123
    invoke-direct {p2, p0}, Landroidx/recyclerview/widget/m$d;-><init>(Landroidx/recyclerview/widget/m;)V

    .line 126
    invoke-virtual {v1, p2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 129
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/m;->f(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 132
    return-void

    .line 28
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private B()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->q(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 6
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->t(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 11
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->C:Landroidx/recyclerview/widget/RecyclerView$s;

    .line 15
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->u(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 18
    return-void
.end method

.method private E(F)V
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/m;->n()[I

    .line 4
    move-result-object v3

    .line 5
    const/4 v7, 0x0

    .line 6
    aget v0, v3, v7

    .line 8
    int-to-float v0, v0

    .line 9
    const/4 v1, 0x1

    .line 10
    aget v1, v3, v1

    .line 12
    int-to-float v1, v1

    .line 13
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 16
    move-result p1

    .line 17
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 20
    move-result v2

    .line 21
    iget p1, p0, Landroidx/recyclerview/widget/m;->l:I

    .line 23
    int-to-float p1, p1

    .line 24
    sub-float/2addr p1, v2

    .line 25
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 28
    move-result p1

    .line 29
    const/high16 v0, 0x40000000    # 2.0f

    .line 31
    cmpg-float p1, p1, v0

    .line 33
    if-gez p1, :cond_0

    .line 35
    return-void

    .line 36
    :cond_0
    iget v1, p0, Landroidx/recyclerview/widget/m;->m:F

    .line 38
    iget-object p1, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 40
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollRange()I

    .line 43
    move-result v4

    .line 44
    iget-object p1, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 46
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollOffset()I

    .line 49
    move-result v5

    .line 50
    iget v6, p0, Landroidx/recyclerview/widget/m;->r:I

    .line 52
    move-object v0, p0

    .line 53
    invoke-direct/range {v0 .. v6}, Landroidx/recyclerview/widget/m;->z(FF[IIII)I

    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_1

    .line 59
    iget-object v1, v0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 61
    invoke-virtual {v1, v7, p1}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 64
    :cond_1
    iput v2, v0, Landroidx/recyclerview/widget/m;->m:F

    .line 66
    return-void
.end method

.method private g()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->B:Ljava/lang/Runnable;

    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 8
    return-void
.end method

.method private h()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->P1(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 6
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->S1(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 11
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->C:Landroidx/recyclerview/widget/RecyclerView$s;

    .line 15
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->T1(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 18
    invoke-direct {p0}, Landroidx/recyclerview/widget/m;->g()V

    .line 21
    return-void
.end method

.method private i(Landroid/graphics/Canvas;)V
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/m;->r:I

    .line 3
    iget v1, p0, Landroidx/recyclerview/widget/m;->i:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v2, p0, Landroidx/recyclerview/widget/m;->o:I

    .line 8
    iget v3, p0, Landroidx/recyclerview/widget/m;->n:I

    .line 10
    div-int/lit8 v4, v3, 0x2

    .line 12
    sub-int/2addr v2, v4

    .line 13
    iget-object v4, p0, Landroidx/recyclerview/widget/m;->g:Landroid/graphics/drawable/StateListDrawable;

    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-virtual {v4, v5, v5, v3, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 19
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->h:Landroid/graphics/drawable/Drawable;

    .line 21
    iget v3, p0, Landroidx/recyclerview/widget/m;->q:I

    .line 23
    iget v4, p0, Landroidx/recyclerview/widget/m;->j:I

    .line 25
    invoke-virtual {v1, v5, v5, v3, v4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 28
    int-to-float v1, v0

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-virtual {p1, v3, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 33
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->h:Landroid/graphics/drawable/Drawable;

    .line 35
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 38
    int-to-float v1, v2

    .line 39
    invoke-virtual {p1, v1, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 42
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->g:Landroid/graphics/drawable/StateListDrawable;

    .line 44
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 47
    neg-int v1, v2

    .line 48
    int-to-float v1, v1

    .line 49
    neg-int v0, v0

    .line 50
    int-to-float v0, v0

    .line 51
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 54
    return-void
.end method

.method private j(Landroid/graphics/Canvas;)V
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/m;->q:I

    .line 3
    iget v1, p0, Landroidx/recyclerview/widget/m;->e:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v2, p0, Landroidx/recyclerview/widget/m;->l:I

    .line 8
    iget v3, p0, Landroidx/recyclerview/widget/m;->k:I

    .line 10
    div-int/lit8 v4, v3, 0x2

    .line 12
    sub-int/2addr v2, v4

    .line 13
    iget-object v4, p0, Landroidx/recyclerview/widget/m;->c:Landroid/graphics/drawable/StateListDrawable;

    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-virtual {v4, v5, v5, v1, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 19
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->d:Landroid/graphics/drawable/Drawable;

    .line 21
    iget v3, p0, Landroidx/recyclerview/widget/m;->f:I

    .line 23
    iget v4, p0, Landroidx/recyclerview/widget/m;->r:I

    .line 25
    invoke-virtual {v1, v5, v5, v3, v4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 28
    invoke-direct {p0}, Landroidx/recyclerview/widget/m;->t()Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 34
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->d:Landroid/graphics/drawable/Drawable;

    .line 36
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 39
    iget v0, p0, Landroidx/recyclerview/widget/m;->e:I

    .line 41
    int-to-float v0, v0

    .line 42
    int-to-float v1, v2

    .line 43
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 46
    const/high16 v0, -0x40800000    # -1.0f

    .line 48
    const/high16 v1, 0x3f800000    # 1.0f

    .line 50
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->scale(FF)V

    .line 53
    iget-object v3, p0, Landroidx/recyclerview/widget/m;->c:Landroid/graphics/drawable/StateListDrawable;

    .line 55
    invoke-virtual {v3, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 58
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->scale(FF)V

    .line 61
    iget v0, p0, Landroidx/recyclerview/widget/m;->e:I

    .line 63
    neg-int v0, v0

    .line 64
    int-to-float v0, v0

    .line 65
    neg-int v1, v2

    .line 66
    int-to-float v1, v1

    .line 67
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 70
    return-void

    .line 71
    :cond_0
    int-to-float v1, v0

    .line 72
    const/4 v3, 0x0

    .line 73
    invoke-virtual {p1, v1, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 76
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->d:Landroid/graphics/drawable/Drawable;

    .line 78
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 81
    int-to-float v1, v2

    .line 82
    invoke-virtual {p1, v3, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 85
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->c:Landroid/graphics/drawable/StateListDrawable;

    .line 87
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 90
    neg-int v0, v0

    .line 91
    int-to-float v0, v0

    .line 92
    neg-int v1, v2

    .line 93
    int-to-float v1, v1

    .line 94
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 97
    return-void
.end method

.method private k()[I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->y:[I

    .line 3
    iget v1, p0, Landroidx/recyclerview/widget/m;->b:I

    .line 5
    const/4 v2, 0x0

    .line 6
    aput v1, v0, v2

    .line 8
    iget v2, p0, Landroidx/recyclerview/widget/m;->q:I

    .line 10
    sub-int/2addr v2, v1

    .line 11
    const/4 v1, 0x1

    .line 12
    aput v2, v0, v1

    .line 14
    return-object v0
.end method

.method private n()[I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->x:[I

    .line 3
    iget v1, p0, Landroidx/recyclerview/widget/m;->b:I

    .line 5
    const/4 v2, 0x0

    .line 6
    aput v1, v0, v2

    .line 8
    iget v2, p0, Landroidx/recyclerview/widget/m;->r:I

    .line 10
    sub-int/2addr v2, v1

    .line 11
    const/4 v1, 0x1

    .line 12
    aput v2, v0, v1

    .line 14
    return-object v0
.end method

.method private r(F)V
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/m;->k()[I

    .line 4
    move-result-object v3

    .line 5
    const/4 v7, 0x0

    .line 6
    aget v0, v3, v7

    .line 8
    int-to-float v0, v0

    .line 9
    const/4 v1, 0x1

    .line 10
    aget v1, v3, v1

    .line 12
    int-to-float v1, v1

    .line 13
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 16
    move-result p1

    .line 17
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 20
    move-result v2

    .line 21
    iget p1, p0, Landroidx/recyclerview/widget/m;->o:I

    .line 23
    int-to-float p1, p1

    .line 24
    sub-float/2addr p1, v2

    .line 25
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 28
    move-result p1

    .line 29
    const/high16 v0, 0x40000000    # 2.0f

    .line 31
    cmpg-float p1, p1, v0

    .line 33
    if-gez p1, :cond_0

    .line 35
    return-void

    .line 36
    :cond_0
    iget v1, p0, Landroidx/recyclerview/widget/m;->p:F

    .line 38
    iget-object p1, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 40
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->computeHorizontalScrollRange()I

    .line 43
    move-result v4

    .line 44
    iget-object p1, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 46
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->computeHorizontalScrollOffset()I

    .line 49
    move-result v5

    .line 50
    iget v6, p0, Landroidx/recyclerview/widget/m;->q:I

    .line 52
    move-object v0, p0

    .line 53
    invoke-direct/range {v0 .. v6}, Landroidx/recyclerview/widget/m;->z(FF[IIII)I

    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_1

    .line 59
    iget-object v1, v0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 61
    invoke-virtual {v1, p1, v7}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 64
    :cond_1
    iput v2, v0, Landroidx/recyclerview/widget/m;->p:F

    .line 66
    return-void
.end method

.method private t()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-static {v0}, Landroidx/core/view/y1;->e0(Landroid/view/View;)I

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

.method private y(I)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/m;->g()V

    .line 4
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->B:Ljava/lang/Runnable;

    .line 8
    int-to-long v2, p1

    .line 9
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 12
    return-void
.end method

.method private z(FF[IIII)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    aget v0, p3, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    aget p3, p3, v1

    .line 7
    sub-int/2addr v0, p3

    .line 8
    if-nez v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    sub-float/2addr p2, p1

    .line 12
    int-to-float p1, v0

    .line 13
    div-float/2addr p2, p1

    .line 14
    sub-int/2addr p4, p6

    .line 15
    int-to-float p1, p4

    .line 16
    mul-float/2addr p2, p1

    .line 17
    float-to-int p1, p2

    .line 18
    add-int/2addr p5, p1

    .line 19
    if-ge p5, p4, :cond_1

    .line 21
    if-ltz p5, :cond_1

    .line 23
    return p1

    .line 24
    :cond_1
    return v1
.end method


# virtual methods
.method A(I)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_0

    .line 4
    iget v1, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 6
    if-eq v1, v0, :cond_0

    .line 8
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->c:Landroid/graphics/drawable/StateListDrawable;

    .line 10
    sget-object v2, Landroidx/recyclerview/widget/m;->S:[I

    .line 12
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 15
    invoke-direct {p0}, Landroidx/recyclerview/widget/m;->g()V

    .line 18
    :cond_0
    if-nez p1, :cond_1

    .line 20
    invoke-virtual {p0}, Landroidx/recyclerview/widget/m;->x()V

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/m;->C()V

    .line 27
    :goto_0
    iget v1, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 29
    if-ne v1, v0, :cond_2

    .line 31
    if-eq p1, v0, :cond_2

    .line 33
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->c:Landroid/graphics/drawable/StateListDrawable;

    .line 35
    sget-object v1, Landroidx/recyclerview/widget/m;->T:[I

    .line 37
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 40
    const/16 v0, 0x4b0

    .line 42
    invoke-direct {p0, v0}, Landroidx/recyclerview/widget/m;->y(I)V

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const/4 v0, 0x1

    .line 47
    if-ne p1, v0, :cond_3

    .line 49
    const/16 v0, 0x5dc

    .line 51
    invoke-direct {p0, v0}, Landroidx/recyclerview/widget/m;->y(I)V

    .line 54
    :cond_3
    :goto_1
    iput p1, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 56
    return-void
.end method

.method public C()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Landroidx/recyclerview/widget/m;->A:I

    .line 4
    if-eqz v1, :cond_1

    .line 6
    const/4 v2, 0x3

    .line 7
    if-eq v1, v2, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->z:Landroid/animation/ValueAnimator;

    .line 12
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 15
    :cond_1
    iput v0, p0, Landroidx/recyclerview/widget/m;->A:I

    .line 17
    iget-object v1, p0, Landroidx/recyclerview/widget/m;->z:Landroid/animation/ValueAnimator;

    .line 19
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Ljava/lang/Float;

    .line 25
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x2

    .line 30
    new-array v3, v3, [F

    .line 32
    const/4 v4, 0x0

    .line 33
    aput v2, v3, v4

    .line 35
    const/high16 v2, 0x3f800000    # 1.0f

    .line 37
    aput v2, v3, v0

    .line 39
    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 42
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->z:Landroid/animation/ValueAnimator;

    .line 44
    const-wide/16 v1, 0x1f4

    .line 46
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 49
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->z:Landroid/animation/ValueAnimator;

    .line 51
    const-wide/16 v1, 0x0

    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 56
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->z:Landroid/animation/ValueAnimator;

    .line 58
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 61
    return-void
.end method

.method D(II)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollRange()I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/recyclerview/widget/m;->r:I

    .line 9
    sub-int v2, v0, v1

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x1

    .line 13
    if-lez v2, :cond_0

    .line 15
    iget v2, p0, Landroidx/recyclerview/widget/m;->a:I

    .line 17
    if-lt v1, v2, :cond_0

    .line 19
    move v2, v4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v2, v3

    .line 22
    :goto_0
    iput-boolean v2, p0, Landroidx/recyclerview/widget/m;->t:Z

    .line 24
    iget-object v2, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->computeHorizontalScrollRange()I

    .line 29
    move-result v2

    .line 30
    iget v5, p0, Landroidx/recyclerview/widget/m;->q:I

    .line 32
    sub-int v6, v2, v5

    .line 34
    if-lez v6, :cond_1

    .line 36
    iget v6, p0, Landroidx/recyclerview/widget/m;->a:I

    .line 38
    if-lt v5, v6, :cond_1

    .line 40
    move v6, v4

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v6, v3

    .line 43
    :goto_1
    iput-boolean v6, p0, Landroidx/recyclerview/widget/m;->u:Z

    .line 45
    iget-boolean v7, p0, Landroidx/recyclerview/widget/m;->t:Z

    .line 47
    if-nez v7, :cond_2

    .line 49
    if-nez v6, :cond_2

    .line 51
    iget p1, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 53
    if-eqz p1, :cond_5

    .line 55
    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/m;->A(I)V

    .line 58
    return-void

    .line 59
    :cond_2
    const/high16 v3, 0x40000000    # 2.0f

    .line 61
    if-eqz v7, :cond_3

    .line 63
    int-to-float p2, p2

    .line 64
    int-to-float v6, v1

    .line 65
    div-float v7, v6, v3

    .line 67
    add-float/2addr v7, p2

    .line 68
    mul-float/2addr v7, v6

    .line 69
    int-to-float p2, v0

    .line 70
    div-float/2addr v7, p2

    .line 71
    float-to-int p2, v7

    .line 72
    iput p2, p0, Landroidx/recyclerview/widget/m;->l:I

    .line 74
    mul-int p2, v1, v1

    .line 76
    div-int/2addr p2, v0

    .line 77
    invoke-static {v1, p2}, Ljava/lang/Math;->min(II)I

    .line 80
    move-result p2

    .line 81
    iput p2, p0, Landroidx/recyclerview/widget/m;->k:I

    .line 83
    :cond_3
    iget-boolean p2, p0, Landroidx/recyclerview/widget/m;->u:Z

    .line 85
    if-eqz p2, :cond_4

    .line 87
    int-to-float p1, p1

    .line 88
    int-to-float p2, v5

    .line 89
    div-float v0, p2, v3

    .line 91
    add-float/2addr v0, p1

    .line 92
    mul-float/2addr v0, p2

    .line 93
    int-to-float p1, v2

    .line 94
    div-float/2addr v0, p1

    .line 95
    float-to-int p1, v0

    .line 96
    iput p1, p0, Landroidx/recyclerview/widget/m;->o:I

    .line 98
    mul-int p1, v5, v5

    .line 100
    div-int/2addr p1, v2

    .line 101
    invoke-static {v5, p1}, Ljava/lang/Math;->min(II)I

    .line 104
    move-result p1

    .line 105
    iput p1, p0, Landroidx/recyclerview/widget/m;->n:I

    .line 107
    :cond_4
    iget p1, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 109
    if-eqz p1, :cond_6

    .line 111
    if-ne p1, v4, :cond_5

    .line 113
    goto :goto_2

    .line 114
    :cond_5
    return-void

    .line 115
    :cond_6
    :goto_2
    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/m;->A(I)V

    .line 118
    return-void
.end method

.method public a(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V
    .locals 4
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/MotionEvent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget p1, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 3
    if-nez p1, :cond_0

    .line 5
    goto/16 :goto_1

    .line 7
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x1

    .line 12
    const/4 v1, 0x2

    .line 13
    if-nez p1, :cond_4

    .line 15
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 18
    move-result p1

    .line 19
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 22
    move-result v2

    .line 23
    invoke-virtual {p0, p1, v2}, Landroidx/recyclerview/widget/m;->v(FF)Z

    .line 26
    move-result p1

    .line 27
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 30
    move-result v2

    .line 31
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 34
    move-result v3

    .line 35
    invoke-virtual {p0, v2, v3}, Landroidx/recyclerview/widget/m;->u(FF)Z

    .line 38
    move-result v2

    .line 39
    if-nez p1, :cond_1

    .line 41
    if-eqz v2, :cond_7

    .line 43
    :cond_1
    if-eqz v2, :cond_2

    .line 45
    iput v0, p0, Landroidx/recyclerview/widget/m;->w:I

    .line 47
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 50
    move-result p1

    .line 51
    float-to-int p1, p1

    .line 52
    int-to-float p1, p1

    .line 53
    iput p1, p0, Landroidx/recyclerview/widget/m;->p:F

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    if-eqz p1, :cond_3

    .line 58
    iput v1, p0, Landroidx/recyclerview/widget/m;->w:I

    .line 60
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 63
    move-result p1

    .line 64
    float-to-int p1, p1

    .line 65
    int-to-float p1, p1

    .line 66
    iput p1, p0, Landroidx/recyclerview/widget/m;->m:F

    .line 68
    :cond_3
    :goto_0
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/m;->A(I)V

    .line 71
    return-void

    .line 72
    :cond_4
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 75
    move-result p1

    .line 76
    if-ne p1, v0, :cond_5

    .line 78
    iget p1, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 80
    if-ne p1, v1, :cond_5

    .line 82
    const/4 p1, 0x0

    .line 83
    iput p1, p0, Landroidx/recyclerview/widget/m;->m:F

    .line 85
    iput p1, p0, Landroidx/recyclerview/widget/m;->p:F

    .line 87
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/m;->A(I)V

    .line 90
    const/4 p1, 0x0

    .line 91
    iput p1, p0, Landroidx/recyclerview/widget/m;->w:I

    .line 93
    return-void

    .line 94
    :cond_5
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 97
    move-result p1

    .line 98
    if-ne p1, v1, :cond_7

    .line 100
    iget p1, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 102
    if-ne p1, v1, :cond_7

    .line 104
    invoke-virtual {p0}, Landroidx/recyclerview/widget/m;->C()V

    .line 107
    iget p1, p0, Landroidx/recyclerview/widget/m;->w:I

    .line 109
    if-ne p1, v0, :cond_6

    .line 111
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 114
    move-result p1

    .line 115
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/m;->r(F)V

    .line 118
    :cond_6
    iget p1, p0, Landroidx/recyclerview/widget/m;->w:I

    .line 120
    if-ne p1, v1, :cond_7

    .line 122
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 125
    move-result p1

    .line 126
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/m;->E(F)V

    .line 129
    :cond_7
    :goto_1
    return-void
.end method

.method public c(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z
    .locals 4
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/MotionEvent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget p1, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 3
    const/4 v0, 0x2

    .line 4
    const/4 v1, 0x1

    .line 5
    if-ne p1, v1, :cond_3

    .line 7
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 10
    move-result p1

    .line 11
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 14
    move-result v2

    .line 15
    invoke-virtual {p0, p1, v2}, Landroidx/recyclerview/widget/m;->v(FF)Z

    .line 18
    move-result p1

    .line 19
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 22
    move-result v2

    .line 23
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 26
    move-result v3

    .line 27
    invoke-virtual {p0, v2, v3}, Landroidx/recyclerview/widget/m;->u(FF)Z

    .line 30
    move-result v2

    .line 31
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_4

    .line 37
    if-nez p1, :cond_0

    .line 39
    if-eqz v2, :cond_4

    .line 41
    :cond_0
    if-eqz v2, :cond_1

    .line 43
    iput v1, p0, Landroidx/recyclerview/widget/m;->w:I

    .line 45
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 48
    move-result p1

    .line 49
    float-to-int p1, p1

    .line 50
    int-to-float p1, p1

    .line 51
    iput p1, p0, Landroidx/recyclerview/widget/m;->p:F

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    if-eqz p1, :cond_2

    .line 56
    iput v0, p0, Landroidx/recyclerview/widget/m;->w:I

    .line 58
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 61
    move-result p1

    .line 62
    float-to-int p1, p1

    .line 63
    int-to-float p1, p1

    .line 64
    iput p1, p0, Landroidx/recyclerview/widget/m;->m:F

    .line 66
    :cond_2
    :goto_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/m;->A(I)V

    .line 69
    return v1

    .line 70
    :cond_3
    if-ne p1, v0, :cond_4

    .line 72
    return v1

    .line 73
    :cond_4
    const/4 p1, 0x0

    .line 74
    return p1
.end method

.method public e(Z)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public f(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-eqz v0, :cond_1

    .line 8
    invoke-direct {p0}, Landroidx/recyclerview/widget/m;->h()V

    .line 11
    :cond_1
    iput-object p1, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    if-eqz p1, :cond_2

    .line 15
    invoke-direct {p0}, Landroidx/recyclerview/widget/m;->B()V

    .line 18
    :cond_2
    :goto_0
    return-void
.end method

.method l()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->g:Landroid/graphics/drawable/StateListDrawable;

    .line 3
    return-object v0
.end method

.method m()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->h:Landroid/graphics/drawable/Drawable;

    .line 3
    return-object v0
.end method

.method o()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->c:Landroid/graphics/drawable/StateListDrawable;

    .line 3
    return-object v0
.end method

.method public onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V
    .locals 0

    .prologue
    .line 1
    iget p2, p0, Landroidx/recyclerview/widget/m;->q:I

    .line 3
    iget-object p3, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    .line 8
    move-result p3

    .line 9
    if-ne p2, p3, :cond_3

    .line 11
    iget p2, p0, Landroidx/recyclerview/widget/m;->r:I

    .line 13
    iget-object p3, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 15
    invoke-virtual {p3}, Landroid/view/View;->getHeight()I

    .line 18
    move-result p3

    .line 19
    if-eq p2, p3, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget p2, p0, Landroidx/recyclerview/widget/m;->A:I

    .line 24
    if-eqz p2, :cond_2

    .line 26
    iget-boolean p2, p0, Landroidx/recyclerview/widget/m;->t:Z

    .line 28
    if-eqz p2, :cond_1

    .line 30
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/m;->j(Landroid/graphics/Canvas;)V

    .line 33
    :cond_1
    iget-boolean p2, p0, Landroidx/recyclerview/widget/m;->u:Z

    .line 35
    if-eqz p2, :cond_2

    .line 37
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/m;->i(Landroid/graphics/Canvas;)V

    .line 40
    :cond_2
    return-void

    .line 41
    :cond_3
    :goto_0
    iget-object p1, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 46
    move-result p1

    .line 47
    iput p1, p0, Landroidx/recyclerview/widget/m;->q:I

    .line 49
    iget-object p1, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 51
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 54
    move-result p1

    .line 55
    iput p1, p0, Landroidx/recyclerview/widget/m;->r:I

    .line 57
    const/4 p1, 0x0

    .line 58
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/m;->A(I)V

    .line 61
    return-void
.end method

.method p()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->d:Landroid/graphics/drawable/Drawable;

    .line 3
    return-object v0
.end method

.method q(I)V
    .locals 5
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, Landroidx/recyclerview/widget/m;->A:I

    .line 5
    if-eq v2, v1, :cond_0

    .line 7
    if-eq v2, v0, :cond_1

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v2, p0, Landroidx/recyclerview/widget/m;->z:Landroid/animation/ValueAnimator;

    .line 12
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 15
    :cond_1
    const/4 v2, 0x3

    .line 16
    iput v2, p0, Landroidx/recyclerview/widget/m;->A:I

    .line 18
    iget-object v2, p0, Landroidx/recyclerview/widget/m;->z:Landroid/animation/ValueAnimator;

    .line 20
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Ljava/lang/Float;

    .line 26
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 29
    move-result v3

    .line 30
    new-array v0, v0, [F

    .line 32
    const/4 v4, 0x0

    .line 33
    aput v3, v0, v4

    .line 35
    const/4 v3, 0x0

    .line 36
    aput v3, v0, v1

    .line 38
    invoke-virtual {v2, v0}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 41
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->z:Landroid/animation/ValueAnimator;

    .line 43
    int-to-long v1, p1

    .line 44
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 47
    iget-object p1, p0, Landroidx/recyclerview/widget/m;->z:Landroid/animation/ValueAnimator;

    .line 49
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 52
    return-void
.end method

.method public s()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/m;->v:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method u(FF)Z
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/m;->r:I

    .line 3
    iget v1, p0, Landroidx/recyclerview/widget/m;->i:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    int-to-float v0, v0

    .line 7
    cmpl-float p2, p2, v0

    .line 9
    if-ltz p2, :cond_0

    .line 11
    iget p2, p0, Landroidx/recyclerview/widget/m;->o:I

    .line 13
    iget v0, p0, Landroidx/recyclerview/widget/m;->n:I

    .line 15
    div-int/lit8 v1, v0, 0x2

    .line 17
    sub-int v1, p2, v1

    .line 19
    int-to-float v1, v1

    .line 20
    cmpl-float v1, p1, v1

    .line 22
    if-ltz v1, :cond_0

    .line 24
    div-int/lit8 v0, v0, 0x2

    .line 26
    add-int/2addr v0, p2

    .line 27
    int-to-float p2, v0

    .line 28
    cmpg-float p1, p1, p2

    .line 30
    if-gtz p1, :cond_0

    .line 32
    const/4 p1, 0x1

    .line 33
    return p1

    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    return p1
.end method

.method v(FF)Z
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/m;->t()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget v0, p0, Landroidx/recyclerview/widget/m;->e:I

    .line 9
    int-to-float v0, v0

    .line 10
    cmpg-float p1, p1, v0

    .line 12
    if-gtz p1, :cond_1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget v0, p0, Landroidx/recyclerview/widget/m;->q:I

    .line 17
    iget v1, p0, Landroidx/recyclerview/widget/m;->e:I

    .line 19
    sub-int/2addr v0, v1

    .line 20
    int-to-float v0, v0

    .line 21
    cmpl-float p1, p1, v0

    .line 23
    if-ltz p1, :cond_1

    .line 25
    :goto_0
    iget p1, p0, Landroidx/recyclerview/widget/m;->l:I

    .line 27
    iget v0, p0, Landroidx/recyclerview/widget/m;->k:I

    .line 29
    div-int/lit8 v1, v0, 0x2

    .line 31
    sub-int v1, p1, v1

    .line 33
    int-to-float v1, v1

    .line 34
    cmpl-float v1, p2, v1

    .line 36
    if-ltz v1, :cond_1

    .line 38
    div-int/lit8 v0, v0, 0x2

    .line 40
    add-int/2addr v0, p1

    .line 41
    int-to-float p1, v0

    .line 42
    cmpg-float p1, p2, p1

    .line 44
    if-gtz p1, :cond_1

    .line 46
    const/4 p1, 0x1

    .line 47
    return p1

    .line 48
    :cond_1
    const/4 p1, 0x0

    .line 49
    return p1
.end method

.method w()Z
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/m;->v:I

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

.method x()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/m;->s:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 6
    return-void
.end method

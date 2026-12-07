.class public Landroidx/viewpager/widget/ViewPager;
.super Landroid/view/ViewGroup;
.source "ViewPager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/viewpager/widget/ViewPager$m;,
        Landroidx/viewpager/widget/ViewPager$LayoutParams;,
        Landroidx/viewpager/widget/ViewPager$k;,
        Landroidx/viewpager/widget/ViewPager$g;,
        Landroidx/viewpager/widget/ViewPager$SavedState;,
        Landroidx/viewpager/widget/ViewPager$e;,
        Landroidx/viewpager/widget/ViewPager$h;,
        Landroidx/viewpager/widget/ViewPager$j;,
        Landroidx/viewpager/widget/ViewPager$l;,
        Landroidx/viewpager/widget/ViewPager$i;,
        Landroidx/viewpager/widget/ViewPager$f;
    }
.end annotation


# static fields
.field private static final L2:Ljava/lang/String;

.field private static final M2:Z = false

.field private static final N2:Z = false

.field private static final O2:I = 0x1

.field private static final P2:I = 0x258

.field private static final Q2:I = 0x19

.field private static final R2:I = 0x10

.field private static final S2:I = 0x190

.field static final T2:[I

.field private static final U2:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Landroidx/viewpager/widget/ViewPager$f;",
            ">;"
        }
    .end annotation
.end field

.field private static final V2:Landroid/view/animation/Interpolator;

.field private static final W2:I = -0x1

.field private static final X2:I = 0x2

.field private static final Y2:I = 0x0

.field private static final Z2:I = 0x1

.field private static final a3:I = 0x2

.field private static final b3:Landroidx/viewpager/widget/ViewPager$m;

.field public static final c3:I = 0x0

.field public static final d3:I = 0x1

.field public static final e3:I = 0x2


# instance fields
.field private A:I

.field private A2:I

.field private B:I

.field private B2:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/viewpager/widget/ViewPager$i;",
            ">;"
        }
    .end annotation
.end field

.field private C:I

.field private C2:Landroidx/viewpager/widget/ViewPager$i;

.field private D:F

.field private D2:Landroidx/viewpager/widget/ViewPager$i;

.field private E:F

.field private E2:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/viewpager/widget/ViewPager$h;",
            ">;"
        }
    .end annotation
.end field

.field private F:F

.field private F2:Landroidx/viewpager/widget/ViewPager$j;

.field private G:F

.field private G2:I

.field private H:I

.field private H2:I

.field private I:Landroid/view/VelocityTracker;

.field private I2:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private final J2:Ljava/lang/Runnable;

.field private K2:I

.field private L:I

.field private M:I

.field private Q:I

.field private Q1:J

.field private a:I

.field private final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/viewpager/widget/ViewPager$f;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroidx/viewpager/widget/ViewPager$f;

.field private final d:Landroid/graphics/Rect;

.field e:Landroidx/viewpager/widget/a;

.field f:I

.field private g:I

.field private h:Landroid/os/Parcelable;

.field private i:Ljava/lang/ClassLoader;

.field private j:Landroid/widget/Scroller;

.field private k:Z

.field private l:Landroidx/viewpager/widget/ViewPager$k;

.field private m:I

.field private n:Landroid/graphics/drawable/Drawable;

.field private o:I

.field private p:I

.field private p0:I

.field private p1:Z

.field private p2:Landroid/widget/EdgeEffect;

.field private q:F

.field private r:F

.field private s:I

.field private t:I

.field private u:Z

.field private v:Z

.field private w:Z

.field private w2:Landroid/widget/EdgeEffect;

.field private x:I

.field private x2:Z

.field private y:Z

.field private y2:Z

.field private z:Z

.field private z2:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "ViewPager"

    sput-object v0, Landroidx/viewpager/widget/ViewPager;->L2:Ljava/lang/String;

    .line 1
    const v0, 0x10100b3

    .line 4
    filled-new-array {v0}, [I

    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Landroidx/viewpager/widget/ViewPager;->T2:[I

    .line 10
    new-instance v0, Landroidx/viewpager/widget/ViewPager$a;

    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    sput-object v0, Landroidx/viewpager/widget/ViewPager;->U2:Ljava/util/Comparator;

    .line 17
    new-instance v0, Landroidx/viewpager/widget/ViewPager$b;

    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 22
    sput-object v0, Landroidx/viewpager/widget/ViewPager;->V2:Landroid/view/animation/Interpolator;

    .line 24
    new-instance v0, Landroidx/viewpager/widget/ViewPager$m;

    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    sput-object v0, Landroidx/viewpager/widget/ViewPager;->b3:Landroidx/viewpager/widget/ViewPager$m;

    .line 31
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 3
    new-instance p1, Landroidx/viewpager/widget/ViewPager$f;

    invoke-direct {p1}, Landroidx/viewpager/widget/ViewPager$f;-><init>()V

    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->c:Landroidx/viewpager/widget/ViewPager$f;

    .line 4
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->d:Landroid/graphics/Rect;

    const/4 p1, -0x1

    .line 5
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->g:I

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Landroidx/viewpager/widget/ViewPager;->h:Landroid/os/Parcelable;

    .line 7
    iput-object v0, p0, Landroidx/viewpager/widget/ViewPager;->i:Ljava/lang/ClassLoader;

    const v0, -0x800001

    .line 8
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->q:F

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 9
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->r:F

    const/4 v0, 0x1

    .line 10
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->x:I

    .line 11
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 12
    iput-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->x2:Z

    const/4 p1, 0x0

    .line 13
    iput-boolean p1, p0, Landroidx/viewpager/widget/ViewPager;->y2:Z

    .line 14
    new-instance v0, Landroidx/viewpager/widget/ViewPager$c;

    invoke-direct {v0, p0}, Landroidx/viewpager/widget/ViewPager$c;-><init>(Landroidx/viewpager/widget/ViewPager;)V

    iput-object v0, p0, Landroidx/viewpager/widget/ViewPager;->J2:Ljava/lang/Runnable;

    .line 15
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->K2:I

    .line 16
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->E()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 17
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 18
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 19
    new-instance p1, Landroidx/viewpager/widget/ViewPager$f;

    invoke-direct {p1}, Landroidx/viewpager/widget/ViewPager$f;-><init>()V

    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->c:Landroidx/viewpager/widget/ViewPager$f;

    .line 20
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->d:Landroid/graphics/Rect;

    const/4 p1, -0x1

    .line 21
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->g:I

    const/4 p2, 0x0

    .line 22
    iput-object p2, p0, Landroidx/viewpager/widget/ViewPager;->h:Landroid/os/Parcelable;

    .line 23
    iput-object p2, p0, Landroidx/viewpager/widget/ViewPager;->i:Ljava/lang/ClassLoader;

    const p2, -0x800001

    .line 24
    iput p2, p0, Landroidx/viewpager/widget/ViewPager;->q:F

    const p2, 0x7f7fffff    # Float.MAX_VALUE

    .line 25
    iput p2, p0, Landroidx/viewpager/widget/ViewPager;->r:F

    const/4 p2, 0x1

    .line 26
    iput p2, p0, Landroidx/viewpager/widget/ViewPager;->x:I

    .line 27
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 28
    iput-boolean p2, p0, Landroidx/viewpager/widget/ViewPager;->x2:Z

    const/4 p1, 0x0

    .line 29
    iput-boolean p1, p0, Landroidx/viewpager/widget/ViewPager;->y2:Z

    .line 30
    new-instance p2, Landroidx/viewpager/widget/ViewPager$c;

    invoke-direct {p2, p0}, Landroidx/viewpager/widget/ViewPager$c;-><init>(Landroidx/viewpager/widget/ViewPager;)V

    iput-object p2, p0, Landroidx/viewpager/widget/ViewPager;->J2:Ljava/lang/Runnable;

    .line 31
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->K2:I

    .line 32
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->E()V

    return-void
.end method

.method private C()Landroidx/viewpager/widget/ViewPager$f;
    .locals 12

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-lez v0, :cond_0

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 11
    move-result v2

    .line 12
    int-to-float v2, v2

    .line 13
    int-to-float v3, v0

    .line 14
    div-float/2addr v2, v3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v2, v1

    .line 17
    :goto_0
    if-lez v0, :cond_1

    .line 19
    iget v3, p0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 21
    int-to-float v3, v3

    .line 22
    int-to-float v0, v0

    .line 23
    div-float/2addr v3, v0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v3, v1

    .line 26
    :goto_1
    const/4 v0, 0x1

    .line 27
    const/4 v4, -0x1

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    move v9, v0

    .line 31
    move v8, v5

    .line 32
    move-object v7, v6

    .line 33
    move v6, v4

    .line 34
    move v4, v1

    .line 35
    :goto_2
    iget-object v10, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 37
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 40
    move-result v10

    .line 41
    if-ge v8, v10, :cond_6

    .line 43
    iget-object v10, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 45
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v10

    .line 49
    check-cast v10, Landroidx/viewpager/widget/ViewPager$f;

    .line 51
    if-nez v9, :cond_2

    .line 53
    iget v11, v10, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 55
    add-int/2addr v6, v0

    .line 56
    if-eq v11, v6, :cond_2

    .line 58
    iget-object v10, p0, Landroidx/viewpager/widget/ViewPager;->c:Landroidx/viewpager/widget/ViewPager$f;

    .line 60
    add-float/2addr v1, v4

    .line 61
    add-float/2addr v1, v3

    .line 62
    iput v1, v10, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 64
    iput v6, v10, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 66
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 68
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    const/high16 v1, 0x3f800000    # 1.0f

    .line 73
    iput v1, v10, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 75
    add-int/lit8 v8, v8, -0x1

    .line 77
    :cond_2
    move-object v6, v10

    .line 78
    iget v1, v6, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 80
    iget v4, v6, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 82
    add-float/2addr v4, v1

    .line 83
    add-float/2addr v4, v3

    .line 84
    if-nez v9, :cond_3

    .line 86
    cmpl-float v9, v2, v1

    .line 88
    if-ltz v9, :cond_6

    .line 90
    :cond_3
    cmpg-float v4, v2, v4

    .line 92
    if-ltz v4, :cond_5

    .line 94
    iget-object v4, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 96
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 99
    move-result v4

    .line 100
    sub-int/2addr v4, v0

    .line 101
    if-ne v8, v4, :cond_4

    .line 103
    goto :goto_3

    .line 104
    :cond_4
    iget v4, v6, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 106
    iget v7, v6, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 108
    add-int/lit8 v8, v8, 0x1

    .line 110
    move-object v9, v6

    .line 111
    move v6, v4

    .line 112
    move v4, v7

    .line 113
    move-object v7, v9

    .line 114
    move v9, v5

    .line 115
    goto :goto_2

    .line 116
    :cond_5
    :goto_3
    return-object v6

    .line 117
    :cond_6
    return-object v7
.end method

.method private static F(Landroid/view/View;)Z
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroidx/viewpager/widget/ViewPager$e;

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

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

.method private H(FF)Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->B:I

    .line 3
    int-to-float v0, v0

    .line 4
    cmpg-float v0, p1, v0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-gez v0, :cond_0

    .line 9
    cmpl-float v0, p2, v1

    .line 11
    if-gtz v0, :cond_1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 16
    move-result v0

    .line 17
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->B:I

    .line 19
    sub-int/2addr v0, v2

    .line 20
    int-to-float v0, v0

    .line 21
    cmpl-float p1, p1, v0

    .line 23
    if-lez p1, :cond_2

    .line 25
    cmpg-float p1, p2, v1

    .line 27
    if-gez p1, :cond_2

    .line 29
    :cond_1
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_2
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method private J(Landroid/view/MotionEvent;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 8
    move-result v1

    .line 9
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 11
    if-ne v1, v2, :cond_1

    .line 13
    if-nez v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 21
    move-result v1

    .line 22
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 24
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 27
    move-result p1

    .line 28
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 30
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 32
    if-eqz p1, :cond_1

    .line 34
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->clear()V

    .line 37
    :cond_1
    return-void
.end method

.method private M(I)Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    const-string v1, "onPageScrolled did not call superclass implementation"

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v0, :cond_2

    .line 12
    iget-boolean p1, p0, Landroidx/viewpager/widget/ViewPager;->x2:Z

    .line 14
    if-eqz p1, :cond_0

    .line 16
    return v2

    .line 17
    :cond_0
    iput-boolean v2, p0, Landroidx/viewpager/widget/ViewPager;->z2:Z

    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-virtual {p0, v2, p1, v2}, Landroidx/viewpager/widget/ViewPager;->I(IFI)V

    .line 23
    iget-boolean p1, p0, Landroidx/viewpager/widget/ViewPager;->z2:Z

    .line 25
    if-eqz p1, :cond_1

    .line 27
    return v2

    .line 28
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p1

    .line 34
    :cond_2
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->C()Landroidx/viewpager/widget/ViewPager$f;

    .line 37
    move-result-object v0

    .line 38
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 41
    move-result v3

    .line 42
    iget v4, p0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 44
    add-int v5, v3, v4

    .line 46
    int-to-float v4, v4

    .line 47
    int-to-float v3, v3

    .line 48
    div-float/2addr v4, v3

    .line 49
    iget v6, v0, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 51
    int-to-float p1, p1

    .line 52
    div-float/2addr p1, v3

    .line 53
    iget v3, v0, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 55
    sub-float/2addr p1, v3

    .line 56
    iget v0, v0, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 58
    add-float/2addr v0, v4

    .line 59
    div-float/2addr p1, v0

    .line 60
    int-to-float v0, v5

    .line 61
    mul-float/2addr v0, p1

    .line 62
    float-to-int v0, v0

    .line 63
    iput-boolean v2, p0, Landroidx/viewpager/widget/ViewPager;->z2:Z

    .line 65
    invoke-virtual {p0, v6, p1, v0}, Landroidx/viewpager/widget/ViewPager;->I(IFI)V

    .line 68
    iget-boolean p1, p0, Landroidx/viewpager/widget/ViewPager;->z2:Z

    .line 70
    if-eqz p1, :cond_3

    .line 72
    const/4 p1, 0x1

    .line 73
    return p1

    .line 74
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 76
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    throw p1
.end method

.method private N(F)Z
    .locals 9

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 3
    sub-float/2addr v0, p1

    .line 4
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 9
    move-result p1

    .line 10
    int-to-float p1, p1

    .line 11
    add-float/2addr p1, v0

    .line 12
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 15
    move-result v0

    .line 16
    int-to-float v0, v0

    .line 17
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->q:F

    .line 19
    mul-float/2addr v1, v0

    .line 20
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->r:F

    .line 22
    mul-float/2addr v2, v0

    .line 23
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Landroidx/viewpager/widget/ViewPager$f;

    .line 32
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 34
    const/4 v6, 0x1

    .line 35
    invoke-static {v5, v6}, Landroidx/compose/runtime/l2;->a(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 41
    iget v7, v3, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 43
    if-eqz v7, :cond_0

    .line 45
    iget v1, v3, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 47
    mul-float/2addr v1, v0

    .line 48
    move v3, v4

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move v3, v6

    .line 51
    :goto_0
    iget v7, v5, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 53
    iget-object v8, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 55
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    const/16 v8, 0x960

    .line 60
    if-eq v7, v8, :cond_1

    .line 62
    iget v2, v5, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 64
    mul-float/2addr v2, v0

    .line 65
    move v5, v4

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    move v5, v6

    .line 68
    :goto_1
    cmpg-float v7, p1, v1

    .line 70
    if-gez v7, :cond_3

    .line 72
    if-eqz v3, :cond_2

    .line 74
    sub-float p1, v1, p1

    .line 76
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->p2:Landroid/widget/EdgeEffect;

    .line 78
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 81
    move-result p1

    .line 82
    div-float/2addr p1, v0

    .line 83
    invoke-virtual {v2, p1}, Landroid/widget/EdgeEffect;->onPull(F)V

    .line 86
    move v4, v6

    .line 87
    :cond_2
    move p1, v1

    .line 88
    goto :goto_2

    .line 89
    :cond_3
    cmpl-float v1, p1, v2

    .line 91
    if-lez v1, :cond_5

    .line 93
    if-eqz v5, :cond_4

    .line 95
    sub-float/2addr p1, v2

    .line 96
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->w2:Landroid/widget/EdgeEffect;

    .line 98
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 101
    move-result p1

    .line 102
    div-float/2addr p1, v0

    .line 103
    invoke-virtual {v1, p1}, Landroid/widget/EdgeEffect;->onPull(F)V

    .line 106
    move v4, v6

    .line 107
    :cond_4
    move p1, v2

    .line 108
    :cond_5
    :goto_2
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 110
    float-to-int v1, p1

    .line 111
    int-to-float v2, v1

    .line 112
    sub-float/2addr p1, v2

    .line 113
    add-float/2addr p1, v0

    .line 114
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 116
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 119
    move-result p1

    .line 120
    invoke-virtual {p0, v1, p1}, Landroid/view/View;->scrollTo(II)V

    .line 123
    invoke-direct {p0, v1}, Landroidx/viewpager/widget/ViewPager;->M(I)Z

    .line 126
    return v4
.end method

.method private Q(IIII)V
    .locals 1

    .prologue
    .line 1
    if-lez p2, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 13
    invoke-virtual {v0}, Landroid/widget/Scroller;->isFinished()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 21
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->x()I

    .line 24
    move-result p2

    .line 25
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 28
    move-result p3

    .line 29
    mul-int/2addr p2, p3

    .line 30
    invoke-virtual {p1, p2}, Landroid/widget/Scroller;->setFinalX(I)V

    .line 33
    return-void

    .line 34
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 37
    move-result v0

    .line 38
    sub-int/2addr p1, v0

    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 42
    move-result v0

    .line 43
    sub-int/2addr p1, v0

    .line 44
    add-int/2addr p1, p3

    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 48
    move-result p3

    .line 49
    sub-int/2addr p2, p3

    .line 50
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 53
    move-result p3

    .line 54
    sub-int/2addr p2, p3

    .line 55
    add-int/2addr p2, p4

    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 59
    move-result p3

    .line 60
    int-to-float p3, p3

    .line 61
    int-to-float p2, p2

    .line 62
    div-float/2addr p3, p2

    .line 63
    int-to-float p1, p1

    .line 64
    mul-float/2addr p3, p1

    .line 65
    float-to-int p1, p3

    .line 66
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 69
    move-result p2

    .line 70
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->scrollTo(II)V

    .line 73
    return-void

    .line 74
    :cond_1
    iget p2, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 76
    invoke-virtual {p0, p2}, Landroidx/viewpager/widget/ViewPager;->D(I)Landroidx/viewpager/widget/ViewPager$f;

    .line 79
    move-result-object p2

    .line 80
    if-eqz p2, :cond_2

    .line 82
    iget p2, p2, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 84
    iget p3, p0, Landroidx/viewpager/widget/ViewPager;->r:F

    .line 86
    invoke-static {p2, p3}, Ljava/lang/Math;->min(FF)F

    .line 89
    move-result p2

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    const/4 p2, 0x0

    .line 92
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 95
    move-result p3

    .line 96
    sub-int/2addr p1, p3

    .line 97
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 100
    move-result p3

    .line 101
    sub-int/2addr p1, p3

    .line 102
    int-to-float p1, p1

    .line 103
    mul-float/2addr p2, p1

    .line 104
    float-to-int p1, p2

    .line 105
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 108
    move-result p2

    .line 109
    if-eq p1, p2, :cond_3

    .line 111
    const/4 p2, 0x0

    .line 112
    invoke-direct {p0, p2}, Landroidx/viewpager/widget/ViewPager;->i(Z)V

    .line 115
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 118
    move-result p2

    .line 119
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->scrollTo(II)V

    .line 122
    :cond_3
    return-void
.end method

.method private R()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 8
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 18
    iget-boolean v1, v1, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 20
    if-nez v1, :cond_0

    .line 22
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 25
    add-int/lit8 v0, v0, -0x1

    .line 27
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method private U(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {v0, p1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 10
    :cond_0
    return-void
.end method

.method private V()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 4
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->q()V

    .line 7
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->p2:Landroid/widget/EdgeEffect;

    .line 9
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 12
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->w2:Landroid/widget/EdgeEffect;

    .line 14
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 17
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->p2:Landroid/widget/EdgeEffect;

    .line 19
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->w2:Landroid/widget/EdgeEffect;

    .line 27
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    return v0

    .line 36
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 37
    return v0
.end method

.method private W(IZIZ)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/viewpager/widget/ViewPager;->D(I)Landroidx/viewpager/widget/ViewPager$f;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 11
    move-result v2

    .line 12
    int-to-float v2, v2

    .line 13
    iget v3, p0, Landroidx/viewpager/widget/ViewPager;->q:F

    .line 15
    iget v0, v0, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 17
    iget v4, p0, Landroidx/viewpager/widget/ViewPager;->r:F

    .line 19
    invoke-static {v0, v4}, Ljava/lang/Math;->min(FF)F

    .line 22
    move-result v0

    .line 23
    invoke-static {v3, v0}, Ljava/lang/Math;->max(FF)F

    .line 26
    move-result v0

    .line 27
    mul-float/2addr v0, v2

    .line 28
    float-to-int v0, v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v0, v1

    .line 31
    :goto_0
    if-eqz p2, :cond_2

    .line 33
    invoke-virtual {p0, v0, v1, p3}, Landroidx/viewpager/widget/ViewPager;->n0(III)V

    .line 36
    if-eqz p4, :cond_1

    .line 38
    invoke-direct {p0, p1}, Landroidx/viewpager/widget/ViewPager;->m(I)V

    .line 41
    :cond_1
    return-void

    .line 42
    :cond_2
    if-eqz p4, :cond_3

    .line 44
    invoke-direct {p0, p1}, Landroidx/viewpager/widget/ViewPager;->m(I)V

    .line 47
    :cond_3
    invoke-direct {p0, v1}, Landroidx/viewpager/widget/ViewPager;->i(Z)V

    .line 50
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->scrollTo(II)V

    .line 53
    invoke-direct {p0, v0}, Landroidx/viewpager/widget/ViewPager;->M(I)Z

    .line 56
    return-void
.end method

.method private f(Landroidx/viewpager/widget/ViewPager$f;ILandroidx/viewpager/widget/ViewPager$f;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_0

    .line 12
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 14
    int-to-float v1, v1

    .line 15
    int-to-float v0, v0

    .line 16
    div-float/2addr v1, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz p3, :cond_6

    .line 24
    iget v3, p3, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 26
    iget v4, p1, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 28
    if-ge v3, v4, :cond_3

    .line 30
    iget v4, p3, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 32
    iget p3, p3, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 34
    add-float/2addr v4, p3

    .line 35
    add-float/2addr v4, v1

    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 38
    move p3, v2

    .line 39
    :goto_1
    iget v5, p1, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 41
    if-gt v3, v5, :cond_6

    .line 43
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 45
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 48
    move-result v5

    .line 49
    if-ge p3, v5, :cond_6

    .line 51
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 53
    invoke-virtual {v5, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v5

    .line 57
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 59
    :goto_2
    iget v6, v5, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 61
    if-le v3, v6, :cond_1

    .line 63
    iget-object v6, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 65
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 68
    move-result v6

    .line 69
    add-int/lit8 v6, v6, -0x1

    .line 71
    if-ge p3, v6, :cond_1

    .line 73
    add-int/lit8 p3, p3, 0x1

    .line 75
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 77
    invoke-virtual {v5, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    move-result-object v5

    .line 81
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 83
    goto :goto_2

    .line 84
    :cond_1
    :goto_3
    iget v6, v5, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 86
    if-ge v3, v6, :cond_2

    .line 88
    iget-object v6, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 90
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    add-float v6, v0, v1

    .line 95
    add-float/2addr v4, v6

    .line 96
    add-int/lit8 v3, v3, 0x1

    .line 98
    goto :goto_3

    .line 99
    :cond_2
    iput v4, v5, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 101
    iget v5, v5, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 103
    add-float/2addr v5, v1

    .line 104
    add-float/2addr v4, v5

    .line 105
    add-int/lit8 v3, v3, 0x1

    .line 107
    goto :goto_1

    .line 108
    :cond_3
    if-le v3, v4, :cond_6

    .line 110
    iget-object v4, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 112
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 115
    move-result v4

    .line 116
    add-int/lit8 v4, v4, -0x1

    .line 118
    iget p3, p3, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 120
    add-int/lit8 v3, v3, -0x1

    .line 122
    :goto_4
    iget v5, p1, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 124
    if-lt v3, v5, :cond_6

    .line 126
    if-ltz v4, :cond_6

    .line 128
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 130
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 133
    move-result-object v5

    .line 134
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 136
    :goto_5
    iget v6, v5, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 138
    if-ge v3, v6, :cond_4

    .line 140
    if-lez v4, :cond_4

    .line 142
    add-int/lit8 v4, v4, -0x1

    .line 144
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 146
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 149
    move-result-object v5

    .line 150
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 152
    goto :goto_5

    .line 153
    :cond_4
    :goto_6
    iget v6, v5, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 155
    if-le v3, v6, :cond_5

    .line 157
    iget-object v6, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 159
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    add-float v6, v0, v1

    .line 164
    sub-float/2addr p3, v6

    .line 165
    add-int/lit8 v3, v3, -0x1

    .line 167
    goto :goto_6

    .line 168
    :cond_5
    iget v6, v5, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 170
    add-float/2addr v6, v1

    .line 171
    sub-float/2addr p3, v6

    .line 172
    iput p3, v5, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 174
    add-int/lit8 v3, v3, -0x1

    .line 176
    goto :goto_4

    .line 177
    :cond_6
    iget-object p3, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 179
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 182
    move-result p3

    .line 183
    iget v3, p1, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 185
    iget v4, p1, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 187
    add-int/lit8 v5, v4, -0x1

    .line 189
    if-nez v4, :cond_7

    .line 191
    move v6, v3

    .line 192
    goto :goto_7

    .line 193
    :cond_7
    const v6, -0x800001

    .line 196
    :goto_7
    iput v6, p0, Landroidx/viewpager/widget/ViewPager;->q:F

    .line 198
    const/16 v6, 0x960

    .line 200
    if-ne v4, v6, :cond_8

    .line 202
    iget v4, p1, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 204
    add-float/2addr v4, v3

    .line 205
    sub-float/2addr v4, v0

    .line 206
    goto :goto_8

    .line 207
    :cond_8
    const v4, 0x7f7fffff    # Float.MAX_VALUE

    .line 210
    :goto_8
    iput v4, p0, Landroidx/viewpager/widget/ViewPager;->r:F

    .line 212
    add-int/lit8 v4, p2, -0x1

    .line 214
    :goto_9
    if-ltz v4, :cond_b

    .line 216
    iget-object v7, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 218
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 221
    move-result-object v7

    .line 222
    check-cast v7, Landroidx/viewpager/widget/ViewPager$f;

    .line 224
    :goto_a
    iget v8, v7, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 226
    if-le v5, v8, :cond_9

    .line 228
    iget-object v8, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 230
    add-int/lit8 v5, v5, -0x1

    .line 232
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    add-float v8, v0, v1

    .line 237
    sub-float/2addr v3, v8

    .line 238
    goto :goto_a

    .line 239
    :cond_9
    iget v9, v7, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 241
    add-float/2addr v9, v1

    .line 242
    sub-float/2addr v3, v9

    .line 243
    iput v3, v7, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 245
    if-nez v8, :cond_a

    .line 247
    iput v3, p0, Landroidx/viewpager/widget/ViewPager;->q:F

    .line 249
    :cond_a
    add-int/lit8 v4, v4, -0x1

    .line 251
    add-int/lit8 v5, v5, -0x1

    .line 253
    goto :goto_9

    .line 254
    :cond_b
    iget v3, p1, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 256
    iget v4, p1, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 258
    add-float/2addr v3, v4

    .line 259
    add-float/2addr v3, v1

    .line 260
    iget p1, p1, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 262
    add-int/lit8 p1, p1, 0x1

    .line 264
    add-int/lit8 p2, p2, 0x1

    .line 266
    :goto_b
    if-ge p2, p3, :cond_e

    .line 268
    iget-object v4, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 270
    invoke-virtual {v4, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 273
    move-result-object v4

    .line 274
    check-cast v4, Landroidx/viewpager/widget/ViewPager$f;

    .line 276
    :goto_c
    iget v5, v4, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 278
    if-ge p1, v5, :cond_c

    .line 280
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 282
    add-int/lit8 p1, p1, 0x1

    .line 284
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    add-float v5, v0, v1

    .line 289
    add-float/2addr v3, v5

    .line 290
    goto :goto_c

    .line 291
    :cond_c
    if-ne v5, v6, :cond_d

    .line 293
    iget v5, v4, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 295
    add-float/2addr v5, v3

    .line 296
    sub-float/2addr v5, v0

    .line 297
    iput v5, p0, Landroidx/viewpager/widget/ViewPager;->r:F

    .line 299
    :cond_d
    iput v3, v4, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 301
    iget v4, v4, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 303
    add-float/2addr v4, v1

    .line 304
    add-float/2addr v3, v4

    .line 305
    add-int/lit8 p2, p2, 0x1

    .line 307
    add-int/lit8 p1, p1, 0x1

    .line 309
    goto :goto_b

    .line 310
    :cond_e
    iput-boolean v2, p0, Landroidx/viewpager/widget/ViewPager;->y2:Z

    .line 312
    return-void
.end method

.method private i(Z)V
    .locals 7

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->K2:I

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    move v0, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v3

    .line 11
    :goto_0
    if-eqz v0, :cond_2

    .line 13
    invoke-direct {p0, v3}, Landroidx/viewpager/widget/ViewPager;->l0(Z)V

    .line 16
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 18
    invoke-virtual {v1}, Landroid/widget/Scroller;->isFinished()Z

    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_2

    .line 24
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 26
    invoke-virtual {v1}, Landroid/widget/Scroller;->abortAnimation()V

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 32
    move-result v1

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 36
    move-result v4

    .line 37
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 39
    invoke-virtual {v5}, Landroid/widget/Scroller;->getCurrX()I

    .line 42
    move-result v5

    .line 43
    iget-object v6, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 45
    invoke-virtual {v6}, Landroid/widget/Scroller;->getCurrY()I

    .line 48
    move-result v6

    .line 49
    if-ne v1, v5, :cond_1

    .line 51
    if-eq v4, v6, :cond_2

    .line 53
    :cond_1
    invoke-virtual {p0, v5, v6}, Landroid/view/View;->scrollTo(II)V

    .line 56
    if-eq v5, v1, :cond_2

    .line 58
    invoke-direct {p0, v5}, Landroidx/viewpager/widget/ViewPager;->M(I)Z

    .line 61
    :cond_2
    iput-boolean v3, p0, Landroidx/viewpager/widget/ViewPager;->w:Z

    .line 63
    move v1, v3

    .line 64
    :goto_1
    iget-object v4, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 66
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 69
    move-result v4

    .line 70
    if-ge v1, v4, :cond_4

    .line 72
    iget-object v4, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 74
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 77
    move-result-object v4

    .line 78
    check-cast v4, Landroidx/viewpager/widget/ViewPager$f;

    .line 80
    iget-boolean v5, v4, Landroidx/viewpager/widget/ViewPager$f;->c:Z

    .line 82
    if-eqz v5, :cond_3

    .line 84
    iput-boolean v3, v4, Landroidx/viewpager/widget/ViewPager$f;->c:Z

    .line 86
    move v0, v2

    .line 87
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    if-eqz v0, :cond_6

    .line 92
    if-eqz p1, :cond_5

    .line 94
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->J2:Ljava/lang/Runnable;

    .line 96
    invoke-static {p0, p1}, Landroidx/core/view/y1;->w1(Landroid/view/View;Ljava/lang/Runnable;)V

    .line 99
    return-void

    .line 100
    :cond_5
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->J2:Ljava/lang/Runnable;

    .line 102
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 105
    :cond_6
    return-void
.end method

.method private k(IFII)I
    .locals 1

    .prologue
    .line 1
    invoke-static {p4}, Ljava/lang/Math;->abs(I)I

    .line 4
    move-result p4

    .line 5
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->Q:I

    .line 7
    if-le p4, v0, :cond_1

    .line 9
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 12
    move-result p4

    .line 13
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->L:I

    .line 15
    if-le p4, v0, :cond_1

    .line 17
    if-lez p3, :cond_0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget p3, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 25
    if-lt p1, p3, :cond_2

    .line 27
    const p3, 0x3ecccccd    # 0.4f

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const p3, 0x3f19999a    # 0.6f

    .line 34
    :goto_0
    add-float/2addr p2, p3

    .line 35
    float-to-int p2, p2

    .line 36
    add-int/2addr p1, p2

    .line 37
    :goto_1
    iget-object p2, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 39
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 42
    move-result p2

    .line 43
    if-lez p2, :cond_3

    .line 45
    iget-object p2, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 47
    const/4 p3, 0x0

    .line 48
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Landroidx/viewpager/widget/ViewPager$f;

    .line 54
    iget-object p3, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 56
    const/4 p4, 0x1

    .line 57
    invoke-static {p3, p4}, Landroidx/compose/runtime/l2;->a(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 60
    move-result-object p3

    .line 61
    check-cast p3, Landroidx/viewpager/widget/ViewPager$f;

    .line 63
    iget p2, p2, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 65
    iget p3, p3, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 67
    invoke-static {p1, p3}, Ljava/lang/Math;->min(II)I

    .line 70
    move-result p1

    .line 71
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 74
    move-result p1

    .line 75
    :cond_3
    return p1
.end method

.method private l(IFI)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->C2:Landroidx/viewpager/widget/ViewPager$i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1, p2, p3}, Landroidx/viewpager/widget/ViewPager$i;->a(IFI)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 10
    if-eqz v0, :cond_2

    .line 12
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, v0, :cond_2

    .line 19
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 21
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/viewpager/widget/ViewPager$i;

    .line 27
    if-eqz v2, :cond_1

    .line 29
    invoke-interface {v2, p1, p2, p3}, Landroidx/viewpager/widget/ViewPager$i;->a(IFI)V

    .line 32
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->D2:Landroidx/viewpager/widget/ViewPager$i;

    .line 37
    if-eqz v0, :cond_3

    .line 39
    invoke-interface {v0, p1, p2, p3}, Landroidx/viewpager/widget/ViewPager$i;->a(IFI)V

    .line 42
    :cond_3
    return-void
.end method

.method private l0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->v:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/viewpager/widget/ViewPager;->v:Z

    .line 7
    :cond_0
    return-void
.end method

.method private m(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->C2:Landroidx/viewpager/widget/ViewPager$i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Landroidx/viewpager/widget/ViewPager$i;->d(I)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 10
    if-eqz v0, :cond_2

    .line 12
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, v0, :cond_2

    .line 19
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 21
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/viewpager/widget/ViewPager$i;

    .line 27
    if-eqz v2, :cond_1

    .line 29
    invoke-interface {v2, p1}, Landroidx/viewpager/widget/ViewPager$i;->d(I)V

    .line 32
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->D2:Landroidx/viewpager/widget/ViewPager$i;

    .line 37
    if-eqz v0, :cond_3

    .line 39
    invoke-interface {v0, p1}, Landroidx/viewpager/widget/ViewPager$i;->d(I)V

    .line 42
    :cond_3
    return-void
.end method

.method private n(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->C2:Landroidx/viewpager/widget/ViewPager$i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Landroidx/viewpager/widget/ViewPager$i;->b(I)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 10
    if-eqz v0, :cond_2

    .line 12
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, v0, :cond_2

    .line 19
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 21
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/viewpager/widget/ViewPager$i;

    .line 27
    if-eqz v2, :cond_1

    .line 29
    invoke-interface {v2, p1}, Landroidx/viewpager/widget/ViewPager$i;->b(I)V

    .line 32
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->D2:Landroidx/viewpager/widget/ViewPager$i;

    .line 37
    if-eqz v0, :cond_3

    .line 39
    invoke-interface {v0, p1}, Landroidx/viewpager/widget/ViewPager$i;->b(I)V

    .line 42
    :cond_3
    return-void
.end method

.method private o0()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->H2:I

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I2:Ljava/util/ArrayList;

    .line 7
    if-nez v0, :cond_0

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    iput-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I2:Ljava/util/ArrayList;

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 20
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x0

    .line 25
    :goto_1
    if-ge v1, v0, :cond_1

    .line 27
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->I2:Ljava/util/ArrayList;

    .line 33
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    add-int/lit8 v1, v1, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I2:Ljava/util/ArrayList;

    .line 41
    sget-object v1, Landroidx/viewpager/widget/ViewPager;->b3:Landroidx/viewpager/widget/ViewPager$m;

    .line 43
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 46
    :cond_2
    return-void
.end method

.method private p(Z)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, v0, :cond_1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    iget v3, p0, Landroidx/viewpager/widget/ViewPager;->G2:I

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    move v3, v1

    .line 15
    :goto_1
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    move-result-object v4

    .line 19
    const/4 v5, 0x0

    .line 20
    invoke-virtual {v4, v3, v5}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return-void
.end method

.method private q()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 4
    iput-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->z:Z

    .line 6
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 16
    :cond_0
    return-void
.end method

.method private v(Landroid/graphics/Rect;Landroid/view/View;)Landroid/graphics/Rect;
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    new-instance p1, Landroid/graphics/Rect;

    .line 5
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 8
    :cond_0
    if-nez p2, :cond_1

    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-virtual {p1, p2, p2, p2, p2}, Landroid/graphics/Rect;->set(IIII)V

    .line 14
    return-object p1

    .line 15
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 18
    move-result v0

    .line 19
    iput v0, p1, Landroid/graphics/Rect;->left:I

    .line 21
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 24
    move-result v0

    .line 25
    iput v0, p1, Landroid/graphics/Rect;->right:I

    .line 27
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 30
    move-result v0

    .line 31
    iput v0, p1, Landroid/graphics/Rect;->top:I

    .line 33
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 36
    move-result v0

    .line 37
    iput v0, p1, Landroid/graphics/Rect;->bottom:I

    .line 39
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 42
    move-result-object p2

    .line 43
    :goto_0
    instance-of v0, p2, Landroid/view/ViewGroup;

    .line 45
    if-eqz v0, :cond_2

    .line 47
    if-eq p2, p0, :cond_2

    .line 49
    check-cast p2, Landroid/view/ViewGroup;

    .line 51
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 53
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 56
    move-result v1

    .line 57
    add-int/2addr v1, v0

    .line 58
    iput v1, p1, Landroid/graphics/Rect;->left:I

    .line 60
    iget v0, p1, Landroid/graphics/Rect;->right:I

    .line 62
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 65
    move-result v1

    .line 66
    add-int/2addr v1, v0

    .line 67
    iput v1, p1, Landroid/graphics/Rect;->right:I

    .line 69
    iget v0, p1, Landroid/graphics/Rect;->top:I

    .line 71
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 74
    move-result v1

    .line 75
    add-int/2addr v1, v0

    .line 76
    iput v1, p1, Landroid/graphics/Rect;->top:I

    .line 78
    iget v0, p1, Landroid/graphics/Rect;->bottom:I

    .line 80
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 83
    move-result v1

    .line 84
    add-int/2addr v1, v0

    .line 85
    iput v1, p1, Landroid/graphics/Rect;->bottom:I

    .line 87
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 90
    move-result-object p2

    .line 91
    goto :goto_0

    .line 92
    :cond_2
    return-object p1
.end method

.method private w()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 13
    move-result v1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    return v0
.end method


# virtual methods
.method A(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;
    .locals 1

    .prologue
    .line 1
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    move-result-object v0

    .line 5
    if-eq v0, p0, :cond_2

    .line 7
    if-eqz v0, :cond_1

    .line 9
    instance-of p1, v0, Landroid/view/View;

    .line 11
    if-nez p1, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    move-object p1, v0

    .line 15
    check-cast p1, Landroid/view/View;

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    :goto_1
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/viewpager/widget/ViewPager;->B(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method B(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/viewpager/widget/ViewPager$f;

    .line 18
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 20
    iget-object v3, v1, Landroidx/viewpager/widget/ViewPager$f;->a:Ljava/lang/Object;

    .line 22
    invoke-virtual {v2, p1, v3}, Landroidx/viewpager/widget/a;->k(Landroid/view/View;Ljava/lang/Object;)Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 28
    return-object v1

    .line 29
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    return-object p1
.end method

.method D(I)Landroidx/viewpager/widget/ViewPager$f;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/viewpager/widget/ViewPager$f;

    .line 18
    iget v2, v1, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 20
    if-ne v2, p1, :cond_0

    .line 22
    return-object v1

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    return-object p1
.end method

.method E()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 5
    const/high16 v0, 0x40000

    .line 7
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Landroid/widget/Scroller;

    .line 20
    sget-object v3, Landroidx/viewpager/widget/ViewPager;->V2:Landroid/view/animation/Interpolator;

    .line 22
    invoke-direct {v2, v1, v3}, Landroid/widget/Scroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 25
    iput-object v2, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 27
    invoke-static {v1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 38
    move-result-object v3

    .line 39
    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    .line 41
    invoke-virtual {v2}, Landroid/view/ViewConfiguration;->getScaledPagingTouchSlop()I

    .line 44
    move-result v4

    .line 45
    iput v4, p0, Landroidx/viewpager/widget/ViewPager;->C:I

    .line 47
    const/high16 v4, 0x43c80000    # 400.0f

    .line 49
    mul-float/2addr v4, v3

    .line 50
    float-to-int v4, v4

    .line 51
    iput v4, p0, Landroidx/viewpager/widget/ViewPager;->L:I

    .line 53
    invoke-virtual {v2}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 56
    move-result v2

    .line 57
    iput v2, p0, Landroidx/viewpager/widget/ViewPager;->M:I

    .line 59
    new-instance v2, Landroid/widget/EdgeEffect;

    .line 61
    invoke-direct {v2, v1}, Landroid/widget/EdgeEffect;-><init>(Landroid/content/Context;)V

    .line 64
    iput-object v2, p0, Landroidx/viewpager/widget/ViewPager;->p2:Landroid/widget/EdgeEffect;

    .line 66
    new-instance v2, Landroid/widget/EdgeEffect;

    .line 68
    invoke-direct {v2, v1}, Landroid/widget/EdgeEffect;-><init>(Landroid/content/Context;)V

    .line 71
    iput-object v2, p0, Landroidx/viewpager/widget/ViewPager;->w2:Landroid/widget/EdgeEffect;

    .line 73
    const/high16 v1, 0x41c80000    # 25.0f

    .line 75
    mul-float/2addr v1, v3

    .line 76
    float-to-int v1, v1

    .line 77
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->Q:I

    .line 79
    const/high16 v1, 0x40000000    # 2.0f

    .line 81
    mul-float/2addr v1, v3

    .line 82
    float-to-int v1, v1

    .line 83
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->p0:I

    .line 85
    const/high16 v1, 0x41800000    # 16.0f

    .line 87
    mul-float/2addr v3, v1

    .line 88
    float-to-int v1, v3

    .line 89
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->A:I

    .line 91
    new-instance v1, Landroidx/viewpager/widget/ViewPager$g;

    .line 93
    invoke-direct {v1, p0}, Landroidx/viewpager/widget/ViewPager$g;-><init>(Landroidx/viewpager/widget/ViewPager;)V

    .line 96
    invoke-static {p0, v1}, Landroidx/core/view/y1;->I1(Landroid/view/View;Landroidx/core/view/a;)V

    .line 99
    invoke-virtual {p0}, Landroid/view/View;->getImportantForAccessibility()I

    .line 102
    move-result v1

    .line 103
    if-nez v1, :cond_0

    .line 105
    invoke-virtual {p0, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 108
    :cond_0
    new-instance v0, Landroidx/viewpager/widget/ViewPager$d;

    .line 110
    invoke-direct {v0, p0}, Landroidx/viewpager/widget/ViewPager$d;-><init>(Landroidx/viewpager/widget/ViewPager;)V

    .line 113
    invoke-static {p0, v0}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 116
    return-void
.end method

.method public G()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->p1:Z

    .line 3
    return v0
.end method

.method protected I(IFI)V
    .locals 12
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->A2:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-lez v0, :cond_5

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 18
    move-result v4

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 22
    move-result v5

    .line 23
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 26
    move-result v6

    .line 27
    move v7, v1

    .line 28
    :goto_0
    if-ge v7, v6, :cond_5

    .line 30
    invoke-virtual {p0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 33
    move-result-object v8

    .line 34
    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 37
    move-result-object v9

    .line 38
    check-cast v9, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 40
    iget-boolean v10, v9, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 42
    if-nez v10, :cond_0

    .line 44
    goto :goto_3

    .line 45
    :cond_0
    iget v9, v9, Landroidx/viewpager/widget/ViewPager$LayoutParams;->b:I

    .line 47
    and-int/lit8 v9, v9, 0x7

    .line 49
    if-eq v9, v2, :cond_3

    .line 51
    const/4 v10, 0x3

    .line 52
    if-eq v9, v10, :cond_2

    .line 54
    const/4 v10, 0x5

    .line 55
    if-eq v9, v10, :cond_1

    .line 57
    move v9, v3

    .line 58
    goto :goto_2

    .line 59
    :cond_1
    sub-int v9, v5, v4

    .line 61
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredWidth()I

    .line 64
    move-result v10

    .line 65
    sub-int/2addr v9, v10

    .line 66
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredWidth()I

    .line 69
    move-result v10

    .line 70
    add-int/2addr v4, v10

    .line 71
    :goto_1
    move v11, v9

    .line 72
    move v9, v3

    .line 73
    move v3, v11

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 78
    move-result v9

    .line 79
    add-int/2addr v9, v3

    .line 80
    goto :goto_2

    .line 81
    :cond_3
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredWidth()I

    .line 84
    move-result v9

    .line 85
    sub-int v9, v5, v9

    .line 87
    div-int/lit8 v9, v9, 0x2

    .line 89
    invoke-static {v9, v3}, Ljava/lang/Math;->max(II)I

    .line 92
    move-result v9

    .line 93
    goto :goto_1

    .line 94
    :goto_2
    add-int/2addr v3, v0

    .line 95
    invoke-virtual {v8}, Landroid/view/View;->getLeft()I

    .line 98
    move-result v10

    .line 99
    sub-int/2addr v3, v10

    .line 100
    if-eqz v3, :cond_4

    .line 102
    invoke-virtual {v8, v3}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 105
    :cond_4
    move v3, v9

    .line 106
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 108
    goto :goto_0

    .line 109
    :cond_5
    invoke-direct {p0, p1, p2, p3}, Landroidx/viewpager/widget/ViewPager;->l(IFI)V

    .line 112
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->F2:Landroidx/viewpager/widget/ViewPager$j;

    .line 114
    if-eqz p1, :cond_7

    .line 116
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 119
    move-result p1

    .line 120
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 123
    move-result p2

    .line 124
    :goto_4
    if-ge v1, p2, :cond_7

    .line 126
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 129
    move-result-object p3

    .line 130
    invoke-virtual {p3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 136
    iget-boolean v0, v0, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 138
    if-eqz v0, :cond_6

    .line 140
    goto :goto_5

    .line 141
    :cond_6
    invoke-virtual {p3}, Landroid/view/View;->getLeft()I

    .line 144
    move-result v0

    .line 145
    sub-int/2addr v0, p1

    .line 146
    int-to-float v0, v0

    .line 147
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 150
    move-result v3

    .line 151
    int-to-float v3, v3

    .line 152
    div-float/2addr v0, v3

    .line 153
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->F2:Landroidx/viewpager/widget/ViewPager$j;

    .line 155
    invoke-interface {v3, p3, v0}, Landroidx/viewpager/widget/ViewPager$j;->a(Landroid/view/View;F)V

    .line 158
    :goto_5
    add-int/lit8 v1, v1, 0x1

    .line 160
    goto :goto_4

    .line 161
    :cond_7
    iput-boolean v2, p0, Landroidx/viewpager/widget/ViewPager;->z2:Z

    .line 163
    return-void
.end method

.method K()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    const/4 v1, 0x1

    .line 6
    sub-int/2addr v0, v1

    .line 7
    invoke-virtual {p0, v0, v1}, Landroidx/viewpager/widget/ViewPager;->Z(IZ)V

    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method L()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 7
    const/16 v1, 0x960

    .line 9
    if-ge v0, v1, :cond_0

    .line 11
    const/4 v1, 0x1

    .line 12
    add-int/2addr v0, v1

    .line 13
    invoke-virtual {p0, v0, v1}, Landroidx/viewpager/widget/ViewPager;->Z(IZ)V

    .line 16
    return v1

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method O()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 3
    invoke-virtual {p0, v0}, Landroidx/viewpager/widget/ViewPager;->P(I)V

    .line 6
    return-void
.end method

.method P(I)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    iget v2, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 7
    if-eq v2, v1, :cond_0

    .line 9
    invoke-virtual {v0, v2}, Landroidx/viewpager/widget/ViewPager;->D(I)Landroidx/viewpager/widget/ViewPager$f;

    .line 12
    move-result-object v2

    .line 13
    iput v1, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    :goto_0
    iget-object v1, v0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 19
    if-nez v1, :cond_1

    .line 21
    invoke-direct {v0}, Landroidx/viewpager/widget/ViewPager;->o0()V

    .line 24
    return-void

    .line 25
    :cond_1
    iget-boolean v1, v0, Landroidx/viewpager/widget/ViewPager;->w:Z

    .line 27
    if-eqz v1, :cond_2

    .line 29
    invoke-direct {v0}, Landroidx/viewpager/widget/ViewPager;->o0()V

    .line 32
    return-void

    .line 33
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 36
    move-result-object v1

    .line 37
    if-nez v1, :cond_3

    .line 39
    goto/16 :goto_11

    .line 41
    :cond_3
    iget-object v1, v0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 43
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/a;->t(Landroid/view/ViewGroup;)V

    .line 46
    iget v1, v0, Landroidx/viewpager/widget/ViewPager;->x:I

    .line 48
    iget v4, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 50
    sub-int/2addr v4, v1

    .line 51
    const/4 v5, 0x0

    .line 52
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 55
    move-result v4

    .line 56
    iget-object v6, v0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 58
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    iget v6, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 63
    add-int/2addr v6, v1

    .line 64
    const/16 v1, 0x960

    .line 66
    invoke-static {v1, v6}, Ljava/lang/Math;->min(II)I

    .line 69
    move-result v1

    .line 70
    iget v6, v0, Landroidx/viewpager/widget/ViewPager;->a:I

    .line 72
    const/16 v7, 0x961

    .line 74
    if-ne v7, v6, :cond_1e

    .line 76
    move v6, v5

    .line 77
    :goto_1
    iget-object v8, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 79
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 82
    move-result v8

    .line 83
    if-ge v6, v8, :cond_5

    .line 85
    iget-object v8, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 87
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 90
    move-result-object v8

    .line 91
    check-cast v8, Landroidx/viewpager/widget/ViewPager$f;

    .line 93
    iget v9, v8, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 95
    iget v10, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 97
    if-lt v9, v10, :cond_4

    .line 99
    if-ne v9, v10, :cond_5

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 104
    goto :goto_1

    .line 105
    :cond_5
    const/4 v8, 0x0

    .line 106
    :goto_2
    if-nez v8, :cond_6

    .line 108
    iget v8, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 110
    invoke-virtual {v0, v8, v6}, Landroidx/viewpager/widget/ViewPager;->a(II)Landroidx/viewpager/widget/ViewPager$f;

    .line 113
    move-result-object v8

    .line 114
    :cond_6
    const/4 v9, 0x0

    .line 115
    if-eqz v8, :cond_17

    .line 117
    add-int/lit8 v10, v6, -0x1

    .line 119
    if-ltz v10, :cond_7

    .line 121
    iget-object v11, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 123
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 126
    move-result-object v11

    .line 127
    check-cast v11, Landroidx/viewpager/widget/ViewPager$f;

    .line 129
    goto :goto_3

    .line 130
    :cond_7
    const/4 v11, 0x0

    .line 131
    :goto_3
    invoke-direct {v0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 134
    move-result v12

    .line 135
    const/high16 v13, 0x40000000    # 2.0f

    .line 137
    if-gtz v12, :cond_8

    .line 139
    move v15, v9

    .line 140
    goto :goto_4

    .line 141
    :cond_8
    iget v14, v8, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 143
    sub-float v14, v13, v14

    .line 145
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 148
    move-result v15

    .line 149
    int-to-float v15, v15

    .line 150
    int-to-float v3, v12

    .line 151
    div-float/2addr v15, v3

    .line 152
    add-float/2addr v15, v14

    .line 153
    :goto_4
    iget v3, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 155
    add-int/lit8 v3, v3, -0x1

    .line 157
    move v14, v9

    .line 158
    :goto_5
    if-ltz v3, :cond_e

    .line 160
    cmpl-float v16, v14, v15

    .line 162
    if-ltz v16, :cond_b

    .line 164
    if-ge v3, v4, :cond_b

    .line 166
    if-nez v11, :cond_9

    .line 168
    goto :goto_8

    .line 169
    :cond_9
    iget v5, v11, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 171
    if-ne v3, v5, :cond_d

    .line 173
    iget-boolean v5, v11, Landroidx/viewpager/widget/ViewPager$f;->c:Z

    .line 175
    if-nez v5, :cond_d

    .line 177
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 179
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 182
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 184
    iget-object v11, v11, Landroidx/viewpager/widget/ViewPager$f;->a:Ljava/lang/Object;

    .line 186
    invoke-virtual {v5, v0, v3, v11}, Landroidx/viewpager/widget/a;->b(Landroid/view/ViewGroup;ILjava/lang/Object;)V

    .line 189
    add-int/lit8 v10, v10, -0x1

    .line 191
    add-int/lit8 v6, v6, -0x1

    .line 193
    if-ltz v10, :cond_a

    .line 195
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 197
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 200
    move-result-object v5

    .line 201
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 203
    goto :goto_6

    .line 204
    :cond_a
    const/4 v5, 0x0

    .line 205
    :goto_6
    move-object v11, v5

    .line 206
    goto :goto_7

    .line 207
    :cond_b
    if-eqz v11, :cond_c

    .line 209
    iget v5, v11, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 211
    if-ne v3, v5, :cond_c

    .line 213
    iget v5, v11, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 215
    add-float/2addr v14, v5

    .line 216
    add-int/lit8 v10, v10, -0x1

    .line 218
    if-ltz v10, :cond_a

    .line 220
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 222
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 225
    move-result-object v5

    .line 226
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 228
    goto :goto_6

    .line 229
    :cond_c
    add-int/lit8 v5, v10, 0x1

    .line 231
    invoke-virtual {v0, v3, v5}, Landroidx/viewpager/widget/ViewPager;->a(II)Landroidx/viewpager/widget/ViewPager$f;

    .line 234
    move-result-object v5

    .line 235
    iget v5, v5, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 237
    add-float/2addr v14, v5

    .line 238
    add-int/lit8 v6, v6, 0x1

    .line 240
    if-ltz v10, :cond_a

    .line 242
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 244
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 247
    move-result-object v5

    .line 248
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 250
    goto :goto_6

    .line 251
    :cond_d
    :goto_7
    add-int/lit8 v3, v3, -0x1

    .line 253
    const/4 v5, 0x0

    .line 254
    goto :goto_5

    .line 255
    :cond_e
    :goto_8
    iget v3, v8, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 257
    add-int/lit8 v4, v6, 0x1

    .line 259
    cmpg-float v5, v3, v13

    .line 261
    if-gez v5, :cond_16

    .line 263
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 265
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 268
    move-result v5

    .line 269
    if-ge v4, v5, :cond_f

    .line 271
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 273
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 276
    move-result-object v5

    .line 277
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 279
    goto :goto_9

    .line 280
    :cond_f
    const/4 v5, 0x0

    .line 281
    :goto_9
    if-gtz v12, :cond_10

    .line 283
    move v10, v9

    .line 284
    goto :goto_a

    .line 285
    :cond_10
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 288
    move-result v10

    .line 289
    int-to-float v10, v10

    .line 290
    int-to-float v11, v12

    .line 291
    div-float/2addr v10, v11

    .line 292
    add-float/2addr v10, v13

    .line 293
    :goto_a
    iget v11, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 295
    :goto_b
    add-int/lit8 v11, v11, 0x1

    .line 297
    if-ge v11, v7, :cond_16

    .line 299
    cmpl-float v12, v3, v10

    .line 301
    if-ltz v12, :cond_13

    .line 303
    if-le v11, v1, :cond_13

    .line 305
    if-nez v5, :cond_11

    .line 307
    goto :goto_d

    .line 308
    :cond_11
    iget v12, v5, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 310
    if-ne v11, v12, :cond_15

    .line 312
    iget-boolean v12, v5, Landroidx/viewpager/widget/ViewPager$f;->c:Z

    .line 314
    if-nez v12, :cond_15

    .line 316
    iget-object v12, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 318
    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 321
    iget-object v12, v0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 323
    iget-object v5, v5, Landroidx/viewpager/widget/ViewPager$f;->a:Ljava/lang/Object;

    .line 325
    invoke-virtual {v12, v0, v11, v5}, Landroidx/viewpager/widget/a;->b(Landroid/view/ViewGroup;ILjava/lang/Object;)V

    .line 328
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 330
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 333
    move-result v5

    .line 334
    if-ge v4, v5, :cond_12

    .line 336
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 338
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 341
    move-result-object v5

    .line 342
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 344
    goto :goto_c

    .line 345
    :cond_12
    const/4 v5, 0x0

    .line 346
    goto :goto_c

    .line 347
    :cond_13
    if-eqz v5, :cond_14

    .line 349
    iget v12, v5, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 351
    if-ne v11, v12, :cond_14

    .line 353
    iget v5, v5, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 355
    add-float/2addr v3, v5

    .line 356
    add-int/lit8 v4, v4, 0x1

    .line 358
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 360
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 363
    move-result v5

    .line 364
    if-ge v4, v5, :cond_12

    .line 366
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 368
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 371
    move-result-object v5

    .line 372
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 374
    goto :goto_c

    .line 375
    :cond_14
    invoke-virtual {v0, v11, v4}, Landroidx/viewpager/widget/ViewPager;->a(II)Landroidx/viewpager/widget/ViewPager$f;

    .line 378
    move-result-object v5

    .line 379
    add-int/lit8 v4, v4, 0x1

    .line 381
    iget v5, v5, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 383
    add-float/2addr v3, v5

    .line 384
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 386
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 389
    move-result v5

    .line 390
    if-ge v4, v5, :cond_12

    .line 392
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 394
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 397
    move-result-object v5

    .line 398
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 400
    :cond_15
    :goto_c
    goto :goto_b

    .line 401
    :cond_16
    :goto_d
    invoke-direct {v0, v8, v6, v2}, Landroidx/viewpager/widget/ViewPager;->f(Landroidx/viewpager/widget/ViewPager$f;ILandroidx/viewpager/widget/ViewPager$f;)V

    .line 404
    iget-object v1, v0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 406
    iget v2, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 408
    iget-object v3, v8, Landroidx/viewpager/widget/ViewPager$f;->a:Ljava/lang/Object;

    .line 410
    invoke-virtual {v1, v0, v2, v3}, Landroidx/viewpager/widget/a;->q(Landroid/view/ViewGroup;ILjava/lang/Object;)V

    .line 413
    :cond_17
    iget-object v1, v0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 415
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/a;->d(Landroid/view/ViewGroup;)V

    .line 418
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 421
    move-result v1

    .line 422
    const/4 v2, 0x0

    .line 423
    :goto_e
    if-ge v2, v1, :cond_19

    .line 425
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 428
    move-result-object v3

    .line 429
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 432
    move-result-object v4

    .line 433
    check-cast v4, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 435
    iput v2, v4, Landroidx/viewpager/widget/ViewPager$LayoutParams;->f:I

    .line 437
    iget-boolean v5, v4, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 439
    if-nez v5, :cond_18

    .line 441
    iget v5, v4, Landroidx/viewpager/widget/ViewPager$LayoutParams;->c:F

    .line 443
    cmpl-float v5, v5, v9

    .line 445
    if-nez v5, :cond_18

    .line 447
    invoke-virtual {v0, v3}, Landroidx/viewpager/widget/ViewPager;->B(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;

    .line 450
    move-result-object v3

    .line 451
    if-eqz v3, :cond_18

    .line 453
    iget v5, v3, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 455
    iput v5, v4, Landroidx/viewpager/widget/ViewPager$LayoutParams;->c:F

    .line 457
    iget v3, v3, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 459
    iput v3, v4, Landroidx/viewpager/widget/ViewPager$LayoutParams;->e:I

    .line 461
    :cond_18
    add-int/lit8 v2, v2, 0x1

    .line 463
    goto :goto_e

    .line 464
    :cond_19
    invoke-direct {v0}, Landroidx/viewpager/widget/ViewPager;->o0()V

    .line 467
    invoke-virtual {v0}, Landroid/view/View;->hasFocus()Z

    .line 470
    move-result v1

    .line 471
    if-eqz v1, :cond_1d

    .line 473
    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 476
    move-result-object v1

    .line 477
    if-eqz v1, :cond_1a

    .line 479
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->A(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;

    .line 482
    move-result-object v3

    .line 483
    goto :goto_f

    .line 484
    :cond_1a
    const/4 v3, 0x0

    .line 485
    :goto_f
    if-eqz v3, :cond_1b

    .line 487
    iget v1, v3, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 489
    iget v2, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 491
    if-eq v1, v2, :cond_1d

    .line 493
    :cond_1b
    const/4 v5, 0x0

    .line 494
    :goto_10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 497
    move-result v1

    .line 498
    if-ge v5, v1, :cond_1d

    .line 500
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 503
    move-result-object v1

    .line 504
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->B(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;

    .line 507
    move-result-object v2

    .line 508
    if-eqz v2, :cond_1c

    .line 510
    iget v2, v2, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 512
    iget v3, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 514
    if-ne v2, v3, :cond_1c

    .line 516
    const/4 v2, 0x2

    .line 517
    invoke-virtual {v1, v2}, Landroid/view/View;->requestFocus(I)Z

    .line 520
    move-result v1

    .line 521
    if-eqz v1, :cond_1c

    .line 523
    goto :goto_11

    .line 524
    :cond_1c
    add-int/lit8 v5, v5, 0x1

    .line 526
    goto :goto_10

    .line 527
    :cond_1d
    :goto_11
    return-void

    .line 528
    :cond_1e
    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 531
    move-result-object v1

    .line 532
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 535
    move-result v2

    .line 536
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 539
    move-result-object v1
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 540
    goto :goto_12

    .line 541
    :catch_0
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 544
    move-result v1

    .line 545
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 548
    move-result-object v1

    .line 549
    :goto_12
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 551
    new-instance v3, Ljava/lang/StringBuilder;

    .line 553
    const-string v4, "The application\'s PagerAdapter changed the adapter\'s contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: "

    .line 555
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 558
    iget v4, v0, Landroidx/viewpager/widget/ViewPager;->a:I

    .line 560
    const-string v5, ", found: 2401 Pager id: "

    .line 562
    const-string v6, " Pager class: "

    .line 564
    invoke-static {v3, v4, v5, v1, v6}, Landroidx/paging/l2;->a(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 567
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 570
    move-result-object v1

    .line 571
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 574
    const-string v1, " Problematic adapter: "

    .line 576
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 579
    iget-object v1, v0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 581
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 584
    move-result-object v1

    .line 585
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 588
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 591
    move-result-object v1

    .line 592
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 595
    throw v2
.end method

.method public S(Landroidx/viewpager/widget/ViewPager$h;)V
    .locals 1
    .param p1    # Landroidx/viewpager/widget/ViewPager$h;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->E2:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 8
    :cond_0
    return-void
.end method

.method public T(Landroidx/viewpager/widget/ViewPager$i;)V
    .locals 1
    .param p1    # Landroidx/viewpager/widget/ViewPager$i;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 8
    :cond_0
    return-void
.end method

.method public X(Landroidx/viewpager/widget/a;)V
    .locals 7
    .param p1    # Landroidx/viewpager/widget/a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/a;->r(Landroid/database/DataSetObserver;)V

    .line 10
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 12
    invoke-virtual {v0, p0}, Landroidx/viewpager/widget/a;->t(Landroid/view/ViewGroup;)V

    .line 15
    move v0, v2

    .line 16
    :goto_0
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 21
    move-result v3

    .line 22
    if-ge v0, v3, :cond_0

    .line 24
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 26
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Landroidx/viewpager/widget/ViewPager$f;

    .line 32
    iget-object v4, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 34
    iget v5, v3, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 36
    iget-object v3, v3, Landroidx/viewpager/widget/ViewPager$f;->a:Ljava/lang/Object;

    .line 38
    invoke-virtual {v4, p0, v5, v3}, Landroidx/viewpager/widget/a;->b(Landroid/view/ViewGroup;ILjava/lang/Object;)V

    .line 41
    add-int/lit8 v0, v0, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 46
    invoke-virtual {v0, p0}, Landroidx/viewpager/widget/a;->d(Landroid/view/ViewGroup;)V

    .line 49
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 51
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 54
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->R()V

    .line 57
    iput v2, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 59
    invoke-virtual {p0, v2, v2}, Landroid/view/View;->scrollTo(II)V

    .line 62
    :cond_1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 64
    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 66
    iput v2, p0, Landroidx/viewpager/widget/ViewPager;->a:I

    .line 68
    if-eqz p1, :cond_5

    .line 70
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->l:Landroidx/viewpager/widget/ViewPager$k;

    .line 72
    if-nez v3, :cond_2

    .line 74
    new-instance v3, Landroidx/viewpager/widget/ViewPager$k;

    .line 76
    invoke-direct {v3, p0}, Landroidx/viewpager/widget/ViewPager$k;-><init>(Landroidx/viewpager/widget/ViewPager;)V

    .line 79
    iput-object v3, p0, Landroidx/viewpager/widget/ViewPager;->l:Landroidx/viewpager/widget/ViewPager$k;

    .line 81
    :cond_2
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 83
    iget-object v4, p0, Landroidx/viewpager/widget/ViewPager;->l:Landroidx/viewpager/widget/ViewPager$k;

    .line 85
    invoke-virtual {v3, v4}, Landroidx/viewpager/widget/a;->r(Landroid/database/DataSetObserver;)V

    .line 88
    iput-boolean v2, p0, Landroidx/viewpager/widget/ViewPager;->w:Z

    .line 90
    iget-boolean v3, p0, Landroidx/viewpager/widget/ViewPager;->x2:Z

    .line 92
    const/4 v4, 0x1

    .line 93
    iput-boolean v4, p0, Landroidx/viewpager/widget/ViewPager;->x2:Z

    .line 95
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 97
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    const/16 v5, 0x961

    .line 102
    iput v5, p0, Landroidx/viewpager/widget/ViewPager;->a:I

    .line 104
    iget v5, p0, Landroidx/viewpager/widget/ViewPager;->g:I

    .line 106
    if-ltz v5, :cond_3

    .line 108
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 110
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->h:Landroid/os/Parcelable;

    .line 112
    iget-object v6, p0, Landroidx/viewpager/widget/ViewPager;->i:Ljava/lang/ClassLoader;

    .line 114
    invoke-virtual {v3, v5, v6}, Landroidx/viewpager/widget/a;->n(Landroid/os/Parcelable;Ljava/lang/ClassLoader;)V

    .line 117
    iget v3, p0, Landroidx/viewpager/widget/ViewPager;->g:I

    .line 119
    invoke-virtual {p0, v3, v2, v4}, Landroidx/viewpager/widget/ViewPager;->a0(IZZ)V

    .line 122
    const/4 v3, -0x1

    .line 123
    iput v3, p0, Landroidx/viewpager/widget/ViewPager;->g:I

    .line 125
    iput-object v1, p0, Landroidx/viewpager/widget/ViewPager;->h:Landroid/os/Parcelable;

    .line 127
    iput-object v1, p0, Landroidx/viewpager/widget/ViewPager;->i:Ljava/lang/ClassLoader;

    .line 129
    goto :goto_1

    .line 130
    :cond_3
    if-nez v3, :cond_4

    .line 132
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->O()V

    .line 135
    goto :goto_1

    .line 136
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 139
    :cond_5
    :goto_1
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->E2:Ljava/util/List;

    .line 141
    if-eqz v1, :cond_6

    .line 143
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 146
    move-result v1

    .line 147
    if-nez v1, :cond_6

    .line 149
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->E2:Ljava/util/List;

    .line 151
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 154
    move-result v1

    .line 155
    :goto_2
    if-ge v2, v1, :cond_6

    .line 157
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->E2:Ljava/util/List;

    .line 159
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 162
    move-result-object v3

    .line 163
    check-cast v3, Landroidx/viewpager/widget/ViewPager$h;

    .line 165
    invoke-interface {v3, p0, v0, p1}, Landroidx/viewpager/widget/ViewPager$h;->c(Landroidx/viewpager/widget/ViewPager;Landroidx/viewpager/widget/a;Landroidx/viewpager/widget/a;)V

    .line 168
    add-int/lit8 v2, v2, 0x1

    .line 170
    goto :goto_2

    .line 171
    :cond_6
    return-void
.end method

.method public Y(I)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->w:Z

    .line 4
    iget-boolean v1, p0, Landroidx/viewpager/widget/ViewPager;->x2:Z

    .line 6
    xor-int/lit8 v1, v1, 0x1

    .line 8
    invoke-virtual {p0, p1, v1, v0}, Landroidx/viewpager/widget/ViewPager;->a0(IZZ)V

    .line 11
    return-void
.end method

.method public Z(IZ)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->w:Z

    .line 4
    invoke-virtual {p0, p1, p2, v0}, Landroidx/viewpager/widget/ViewPager;->a0(IZZ)V

    .line 7
    return-void
.end method

.method a(II)Landroidx/viewpager/widget/ViewPager$f;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/viewpager/widget/ViewPager$f;

    .line 3
    invoke-direct {v0}, Landroidx/viewpager/widget/ViewPager$f;-><init>()V

    .line 6
    iput p1, v0, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 8
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 10
    invoke-virtual {v1, p0, p1}, Landroidx/viewpager/widget/a;->j(Landroid/view/ViewGroup;I)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, v0, Landroidx/viewpager/widget/ViewPager$f;->a:Ljava/lang/Object;

    .line 16
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    const/high16 p1, 0x3f800000    # 1.0f

    .line 23
    iput p1, v0, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 25
    if-ltz p2, :cond_1

    .line 27
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 29
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 32
    move-result p1

    .line 33
    if-lt p2, p1, :cond_0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 38
    invoke-virtual {p1, p2, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 41
    return-object v0

    .line 42
    :cond_1
    :goto_0
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 44
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    return-object v0
.end method

.method a0(IZZ)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/viewpager/widget/ViewPager;->b0(IZZI)V

    .line 5
    return-void
.end method

.method public addFocusables(Ljava/util/ArrayList;II)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getDescendantFocusability()I

    .line 8
    move-result v1

    .line 9
    const/high16 v2, 0x60000

    .line 11
    if-eq v1, v2, :cond_1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 17
    move-result v3

    .line 18
    if-ge v2, v3, :cond_1

    .line 20
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 27
    move-result v4

    .line 28
    if-nez v4, :cond_0

    .line 30
    invoke-virtual {p0, v3}, Landroidx/viewpager/widget/ViewPager;->B(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;

    .line 33
    move-result-object v4

    .line 34
    if-eqz v4, :cond_0

    .line 36
    iget v4, v4, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 38
    iget v5, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 40
    if-ne v4, v5, :cond_0

    .line 42
    invoke-virtual {v3, p1, p2, p3}, Landroid/view/View;->addFocusables(Ljava/util/ArrayList;II)V

    .line 45
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/high16 p2, 0x40000

    .line 50
    if-ne v1, p2, :cond_2

    .line 52
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 55
    move-result p2

    .line 56
    if-ne v0, p2, :cond_4

    .line 58
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->isFocusable()Z

    .line 61
    move-result p2

    .line 62
    if-nez p2, :cond_3

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    const/4 p2, 0x1

    .line 66
    and-int/2addr p3, p2

    .line 67
    if-ne p3, p2, :cond_5

    .line 69
    invoke-virtual {p0}, Landroid/view/View;->isInTouchMode()Z

    .line 72
    move-result p2

    .line 73
    if-eqz p2, :cond_5

    .line 75
    invoke-virtual {p0}, Landroid/view/View;->isFocusableInTouchMode()Z

    .line 78
    move-result p2

    .line 79
    if-nez p2, :cond_5

    .line 81
    :cond_4
    :goto_1
    return-void

    .line 82
    :cond_5
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    return-void
.end method

.method public addTouchables(Ljava/util/ArrayList;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 8
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_0

    .line 18
    invoke-virtual {p0, v1}, Landroidx/viewpager/widget/ViewPager;->B(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;

    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    iget v2, v2, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 26
    iget v3, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 28
    if-ne v2, v3, :cond_0

    .line 30
    invoke-virtual {v1, p1}, Landroid/view/View;->addTouchables(Ljava/util/ArrayList;)V

    .line 33
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method public addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p3}, Landroidx/viewpager/widget/ViewPager;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0, p3}, Landroidx/viewpager/widget/ViewPager;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;

    .line 10
    move-result-object p3

    .line 11
    :cond_0
    move-object v0, p3

    .line 12
    check-cast v0, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 14
    iget-boolean v1, v0, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 16
    invoke-static {p1}, Landroidx/viewpager/widget/ViewPager;->F(Landroid/view/View;)Z

    .line 19
    move-result v2

    .line 20
    or-int/2addr v1, v2

    .line 21
    iput-boolean v1, v0, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 23
    iget-boolean v2, p0, Landroidx/viewpager/widget/ViewPager;->u:Z

    .line 25
    if-eqz v2, :cond_2

    .line 27
    if-nez v1, :cond_1

    .line 29
    const/4 v1, 0x1

    .line 30
    iput-boolean v1, v0, Landroidx/viewpager/widget/ViewPager$LayoutParams;->d:Z

    .line 32
    invoke-virtual {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)Z

    .line 35
    return-void

    .line 36
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    const-string p2, "Cannot add pager decor view during layout"

    .line 40
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p1

    .line 44
    :cond_2
    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 47
    return-void
.end method

.method public b(Landroidx/viewpager/widget/ViewPager$h;)V
    .locals 1
    .param p1    # Landroidx/viewpager/widget/ViewPager$h;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->E2:Ljava/util/List;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/viewpager/widget/ViewPager;->E2:Ljava/util/List;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->E2:Ljava/util/List;

    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method b0(IZZI)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_8

    .line 6
    if-nez p3, :cond_0

    .line 8
    iget p3, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 10
    if-ne p3, p1, :cond_0

    .line 12
    iget-object p3, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result p3

    .line 18
    if-eqz p3, :cond_0

    .line 20
    invoke-direct {p0, v1}, Landroidx/viewpager/widget/ViewPager;->l0(Z)V

    .line 23
    return-void

    .line 24
    :cond_0
    if-gez p1, :cond_1

    .line 26
    move p1, v1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object p3, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 30
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    const/16 p3, 0x961

    .line 35
    if-lt p1, p3, :cond_2

    .line 37
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 39
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    const/16 p1, 0x960

    .line 44
    :cond_2
    :goto_0
    iget p3, p0, Landroidx/viewpager/widget/ViewPager;->x:I

    .line 46
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 48
    add-int v2, v0, p3

    .line 50
    const/4 v3, 0x1

    .line 51
    if-gt p1, v2, :cond_3

    .line 53
    sub-int/2addr v0, p3

    .line 54
    if-ge p1, v0, :cond_4

    .line 56
    :cond_3
    move p3, v1

    .line 57
    :goto_1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 59
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 62
    move-result v0

    .line 63
    if-ge p3, v0, :cond_4

    .line 65
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 67
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroidx/viewpager/widget/ViewPager$f;

    .line 73
    iput-boolean v3, v0, Landroidx/viewpager/widget/ViewPager$f;->c:Z

    .line 75
    add-int/lit8 p3, p3, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    iget p3, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 80
    if-eq p3, p1, :cond_5

    .line 82
    move v1, v3

    .line 83
    :cond_5
    iget-boolean p3, p0, Landroidx/viewpager/widget/ViewPager;->x2:Z

    .line 85
    if-eqz p3, :cond_7

    .line 87
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 89
    if-eqz v1, :cond_6

    .line 91
    invoke-direct {p0, p1}, Landroidx/viewpager/widget/ViewPager;->m(I)V

    .line 94
    :cond_6
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 97
    return-void

    .line 98
    :cond_7
    invoke-virtual {p0, p1}, Landroidx/viewpager/widget/ViewPager;->P(I)V

    .line 101
    invoke-direct {p0, p1, p2, p4, v1}, Landroidx/viewpager/widget/ViewPager;->W(IZIZ)V

    .line 104
    return-void

    .line 105
    :cond_8
    invoke-direct {p0, v1}, Landroidx/viewpager/widget/ViewPager;->l0(Z)V

    .line 108
    return-void
.end method

.method public c(Landroidx/viewpager/widget/ViewPager$i;)V
    .locals 1
    .param p1    # Landroidx/viewpager/widget/ViewPager$i;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method c0(Landroidx/viewpager/widget/ViewPager$i;)Landroidx/viewpager/widget/ViewPager$i;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->D2:Landroidx/viewpager/widget/ViewPager$i;

    .line 3
    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->D2:Landroidx/viewpager/widget/ViewPager$i;

    .line 5
    return-object v0
.end method

.method public canScrollHorizontally(I)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x1

    .line 16
    if-gez p1, :cond_2

    .line 18
    int-to-float p1, v0

    .line 19
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->q:F

    .line 21
    mul-float/2addr p1, v0

    .line 22
    float-to-int p1, p1

    .line 23
    if-le v2, p1, :cond_1

    .line 25
    return v3

    .line 26
    :cond_1
    return v1

    .line 27
    :cond_2
    if-lez p1, :cond_3

    .line 29
    int-to-float p1, v0

    .line 30
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->r:F

    .line 32
    mul-float/2addr p1, v0

    .line 33
    float-to-int p1, p1

    .line 34
    if-ge v2, p1, :cond_3

    .line 36
    return v3

    .line 37
    :cond_3
    return v1
.end method

.method protected checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public computeScroll()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->k:Z

    .line 4
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 6
    invoke-virtual {v1}, Landroid/widget/Scroller;->isFinished()Z

    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_2

    .line 12
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 14
    invoke-virtual {v1}, Landroid/widget/Scroller;->computeScrollOffset()Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_2

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 23
    move-result v0

    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 27
    move-result v1

    .line 28
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 30
    invoke-virtual {v2}, Landroid/widget/Scroller;->getCurrX()I

    .line 33
    move-result v2

    .line 34
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 36
    invoke-virtual {v3}, Landroid/widget/Scroller;->getCurrY()I

    .line 39
    move-result v3

    .line 40
    if-ne v0, v2, :cond_0

    .line 42
    if-eq v1, v3, :cond_1

    .line 44
    :cond_0
    invoke-virtual {p0, v2, v3}, Landroid/view/View;->scrollTo(II)V

    .line 47
    invoke-direct {p0, v2}, Landroidx/viewpager/widget/ViewPager;->M(I)Z

    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_1

    .line 53
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 55
    invoke-virtual {v0}, Landroid/widget/Scroller;->abortAnimation()V

    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-virtual {p0, v0, v3}, Landroid/view/View;->scrollTo(II)V

    .line 62
    :cond_1
    invoke-static {p0}, Landroidx/core/view/y1;->u1(Landroid/view/View;)V

    .line 65
    return-void

    .line 66
    :cond_2
    invoke-direct {p0, v0}, Landroidx/viewpager/widget/ViewPager;->i(Z)V

    .line 69
    return-void
.end method

.method public d(I)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-ne v0, p0, :cond_1

    .line 8
    :cond_0
    move-object v0, v1

    .line 9
    goto :goto_2

    .line 10
    :cond_1
    if-eqz v0, :cond_4

    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 15
    move-result-object v2

    .line 16
    :goto_0
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 18
    if-eqz v3, :cond_3

    .line 20
    if-ne v2, p0, :cond_2

    .line 22
    goto :goto_2

    .line 23
    :cond_2
    invoke-interface {v2}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 26
    move-result-object v2

    .line 27
    goto :goto_0

    .line 28
    :cond_3
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 47
    move-result-object v0

    .line 48
    :goto_1
    instance-of v3, v0, Landroid/view/ViewGroup;

    .line 50
    if-eqz v3, :cond_0

    .line 52
    const-string v3, " => "

    .line 54
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 71
    move-result-object v0

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    :goto_2
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1, p0, v0, p1}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 80
    move-result-object v1

    .line 81
    const/16 v2, 0x42

    .line 83
    const/16 v3, 0x11

    .line 85
    if-eqz v1, :cond_8

    .line 87
    if-eq v1, v0, :cond_8

    .line 89
    if-ne p1, v3, :cond_6

    .line 91
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->d:Landroid/graphics/Rect;

    .line 93
    invoke-direct {p0, v2, v1}, Landroidx/viewpager/widget/ViewPager;->v(Landroid/graphics/Rect;Landroid/view/View;)Landroid/graphics/Rect;

    .line 96
    move-result-object v2

    .line 97
    iget v2, v2, Landroid/graphics/Rect;->left:I

    .line 99
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->d:Landroid/graphics/Rect;

    .line 101
    invoke-direct {p0, v3, v0}, Landroidx/viewpager/widget/ViewPager;->v(Landroid/graphics/Rect;Landroid/view/View;)Landroid/graphics/Rect;

    .line 104
    move-result-object v3

    .line 105
    iget v3, v3, Landroid/graphics/Rect;->left:I

    .line 107
    if-eqz v0, :cond_5

    .line 109
    if-lt v2, v3, :cond_5

    .line 111
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->K()Z

    .line 114
    move-result v0

    .line 115
    goto :goto_5

    .line 116
    :cond_5
    invoke-virtual {v1}, Landroid/view/View;->requestFocus()Z

    .line 119
    move-result v0

    .line 120
    goto :goto_5

    .line 121
    :cond_6
    if-ne p1, v2, :cond_a

    .line 123
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->d:Landroid/graphics/Rect;

    .line 125
    invoke-direct {p0, v2, v1}, Landroidx/viewpager/widget/ViewPager;->v(Landroid/graphics/Rect;Landroid/view/View;)Landroid/graphics/Rect;

    .line 128
    move-result-object v2

    .line 129
    iget v2, v2, Landroid/graphics/Rect;->left:I

    .line 131
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->d:Landroid/graphics/Rect;

    .line 133
    invoke-direct {p0, v3, v0}, Landroidx/viewpager/widget/ViewPager;->v(Landroid/graphics/Rect;Landroid/view/View;)Landroid/graphics/Rect;

    .line 136
    move-result-object v3

    .line 137
    iget v3, v3, Landroid/graphics/Rect;->left:I

    .line 139
    if-eqz v0, :cond_7

    .line 141
    if-gt v2, v3, :cond_7

    .line 143
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->L()Z

    .line 146
    move-result v0

    .line 147
    goto :goto_5

    .line 148
    :cond_7
    invoke-virtual {v1}, Landroid/view/View;->requestFocus()Z

    .line 151
    move-result v0

    .line 152
    goto :goto_5

    .line 153
    :cond_8
    if-eq p1, v3, :cond_c

    .line 155
    const/4 v0, 0x1

    .line 156
    if-ne p1, v0, :cond_9

    .line 158
    goto :goto_4

    .line 159
    :cond_9
    if-eq p1, v2, :cond_b

    .line 161
    const/4 v0, 0x2

    .line 162
    if-ne p1, v0, :cond_a

    .line 164
    goto :goto_3

    .line 165
    :cond_a
    const/4 v0, 0x0

    .line 166
    goto :goto_5

    .line 167
    :cond_b
    :goto_3
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->L()Z

    .line 170
    move-result v0

    .line 171
    goto :goto_5

    .line 172
    :cond_c
    :goto_4
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->K()Z

    .line 175
    move-result v0

    .line 176
    :goto_5
    if-eqz v0, :cond_d

    .line 178
    invoke-static {p1}, Landroid/view/SoundEffectConstants;->getContantForFocusDirection(I)I

    .line 181
    move-result p1

    .line 182
    invoke-virtual {p0, p1}, Landroid/view/View;->playSoundEffect(I)V

    .line 185
    :cond_d
    return v0
.end method

.method public d0(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ge p1, v0, :cond_0

    .line 4
    move p1, v0

    .line 5
    :cond_0
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->x:I

    .line 7
    if-eq p1, v0, :cond_1

    .line 9
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->x:I

    .line 11
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->O()V

    .line 14
    :cond_1
    return-void
.end method

.method public dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/viewpager/widget/ViewPager;->s(Landroid/view/KeyEvent;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    return p1
.end method

.method public dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x1000

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-super {p0, p1}, Landroid/view/View;->dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    move v2, v1

    .line 20
    :goto_0
    if-ge v2, v0, :cond_2

    .line 22
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 29
    move-result v4

    .line 30
    if-nez v4, :cond_1

    .line 32
    invoke-virtual {p0, v3}, Landroidx/viewpager/widget/ViewPager;->B(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;

    .line 35
    move-result-object v4

    .line 36
    if-eqz v4, :cond_1

    .line 38
    iget v4, v4, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 40
    iget v5, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 42
    if-ne v4, v5, :cond_1

    .line 44
    invoke-virtual {v3, p1}, Landroid/view/View;->dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_1

    .line 50
    const/4 p1, 0x1

    .line 51
    return p1

    .line 52
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    return v1
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 7

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getOverScrollMode()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-ne v0, v2, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 16
    if-eqz v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->p2:Landroid/widget/EdgeEffect;

    .line 21
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->finish()V

    .line 24
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->w2:Landroid/widget/EdgeEffect;

    .line 26
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->finish()V

    .line 29
    goto/16 :goto_1

    .line 31
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->p2:Landroid/widget/EdgeEffect;

    .line 33
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 39
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 42
    move-result v0

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 46
    move-result v1

    .line 47
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 50
    move-result v2

    .line 51
    sub-int/2addr v1, v2

    .line 52
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 55
    move-result v2

    .line 56
    sub-int/2addr v1, v2

    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 60
    move-result v2

    .line 61
    const/high16 v3, 0x43870000    # 270.0f

    .line 63
    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->rotate(F)V

    .line 66
    neg-int v3, v1

    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 70
    move-result v4

    .line 71
    add-int/2addr v4, v3

    .line 72
    int-to-float v3, v4

    .line 73
    iget v4, p0, Landroidx/viewpager/widget/ViewPager;->q:F

    .line 75
    int-to-float v5, v2

    .line 76
    mul-float/2addr v4, v5

    .line 77
    invoke-virtual {p1, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 80
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->p2:Landroid/widget/EdgeEffect;

    .line 82
    invoke-virtual {v3, v1, v2}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 85
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->p2:Landroid/widget/EdgeEffect;

    .line 87
    invoke-virtual {v1, p1}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 90
    move-result v1

    .line 91
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 94
    :cond_2
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->w2:Landroid/widget/EdgeEffect;

    .line 96
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_3

    .line 102
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 105
    move-result v0

    .line 106
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 109
    move-result v2

    .line 110
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 113
    move-result v3

    .line 114
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 117
    move-result v4

    .line 118
    sub-int/2addr v3, v4

    .line 119
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 122
    move-result v4

    .line 123
    sub-int/2addr v3, v4

    .line 124
    const/high16 v4, 0x42b40000    # 90.0f

    .line 126
    invoke-virtual {p1, v4}, Landroid/graphics/Canvas;->rotate(F)V

    .line 129
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 132
    move-result v4

    .line 133
    neg-int v4, v4

    .line 134
    int-to-float v4, v4

    .line 135
    iget v5, p0, Landroidx/viewpager/widget/ViewPager;->r:F

    .line 137
    const/high16 v6, 0x3f800000    # 1.0f

    .line 139
    add-float/2addr v5, v6

    .line 140
    neg-float v5, v5

    .line 141
    int-to-float v6, v2

    .line 142
    mul-float/2addr v5, v6

    .line 143
    invoke-virtual {p1, v4, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 146
    iget-object v4, p0, Landroidx/viewpager/widget/ViewPager;->w2:Landroid/widget/EdgeEffect;

    .line 148
    invoke-virtual {v4, v3, v2}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 151
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->w2:Landroid/widget/EdgeEffect;

    .line 153
    invoke-virtual {v2, p1}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 156
    move-result v2

    .line 157
    or-int/2addr v1, v2

    .line 158
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 161
    :cond_3
    :goto_1
    if-eqz v1, :cond_4

    .line 163
    invoke-static {p0}, Landroidx/core/view/y1;->u1(Landroid/view/View;)V

    .line 166
    :cond_4
    return-void
.end method

.method protected drawableStateChanged()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->drawableStateChanged()V

    .line 4
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->n:Landroid/graphics/drawable/Drawable;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 21
    :cond_0
    return-void
.end method

.method public e()Z
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->p1:Z

    .line 10
    invoke-virtual {p0, v0}, Landroidx/viewpager/widget/ViewPager;->k0(I)V

    .line 13
    const/4 v1, 0x0

    .line 14
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 16
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->F:F

    .line 18
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 20
    if-nez v1, :cond_1

    .line 22
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 25
    move-result-object v1

    .line 26
    iput-object v1, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v1}, Landroid/view/VelocityTracker;->clear()V

    .line 32
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 35
    move-result-wide v2

    .line 36
    const/4 v8, 0x0

    .line 37
    const/4 v9, 0x0

    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v7, 0x0

    .line 40
    move-wide v4, v2

    .line 41
    invoke-static/range {v2 .. v9}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 44
    move-result-object v1

    .line 45
    iget-object v4, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 47
    invoke-virtual {v4, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 50
    invoke-virtual {v1}, Landroid/view/MotionEvent;->recycle()V

    .line 53
    iput-wide v2, p0, Landroidx/viewpager/widget/ViewPager;->Q1:J

    .line 55
    return v0
.end method

.method public e0(Landroidx/viewpager/widget/ViewPager$i;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->C2:Landroidx/viewpager/widget/ViewPager$i;

    .line 3
    return-void
.end method

.method public f0(I)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 3
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 8
    move-result v1

    .line 9
    invoke-direct {p0, v1, v1, p1, v0}, Landroidx/viewpager/widget/ViewPager;->Q(IIII)V

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 15
    return-void
.end method

.method protected g(Landroid/view/View;ZIII)Z
    .locals 11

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
    add-int v5, p4, v2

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
    add-int v7, p5, v3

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
    sub-int v9, v5, v8

    .line 62
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 65
    move-result v5

    .line 66
    sub-int v10, v7, v5

    .line 68
    const/4 v7, 0x1

    .line 69
    move-object v5, p0

    .line 70
    move v8, p3

    .line 71
    invoke-virtual/range {v5 .. v10}, Landroidx/viewpager/widget/ViewPager;->g(Landroid/view/View;ZIII)Z

    .line 74
    move-result v6

    .line 75
    if-eqz v6, :cond_0

    .line 77
    return v1

    .line 78
    :cond_0
    add-int/lit8 v4, v4, -0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    if-eqz p2, :cond_2

    .line 83
    neg-int p2, p3

    .line 84
    invoke-virtual {p1, p2}, Landroid/view/View;->canScrollHorizontally(I)Z

    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_2

    .line 90
    return v1

    .line 91
    :cond_2
    const/4 p1, 0x0

    .line 92
    return p1
.end method

.method public g0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Landroidx/core/content/e;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Landroidx/viewpager/widget/ViewPager;->h0(Landroid/graphics/drawable/Drawable;)V

    .line 12
    return-void
.end method

.method protected generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 3
    invoke-direct {v0}, Landroidx/viewpager/widget/ViewPager$LayoutParams;-><init>()V

    .line 6
    return-object v0
.end method

.method public generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 2

    .prologue
    .line 2
    new-instance v0, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Landroidx/viewpager/widget/ViewPager$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method protected generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method protected getChildDrawingOrder(II)I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->H2:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    add-int/lit8 p1, p1, -0x1

    .line 8
    sub-int p2, p1, p2

    .line 10
    :cond_0
    iget-object p1, p0, Landroidx/viewpager/widget/ViewPager;->I2:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroid/view/View;

    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 24
    iget p1, p1, Landroidx/viewpager/widget/ViewPager$LayoutParams;->f:I

    .line 26
    return p1
.end method

.method public h()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->B2:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 8
    :cond_0
    return-void
.end method

.method public h0(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->n:Landroid/graphics/drawable/Drawable;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 19
    return-void
.end method

.method public i0(ZLandroidx/viewpager/widget/ViewPager$j;)V
    .locals 1
    .param p2    # Landroidx/viewpager/widget/ViewPager$j;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Landroidx/viewpager/widget/ViewPager;->j0(ZLandroidx/viewpager/widget/ViewPager$j;I)V

    .line 5
    return-void
.end method

.method j()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    const/16 v0, 0x961

    .line 8
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->a:I

    .line 10
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v1

    .line 16
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->x:I

    .line 18
    mul-int/lit8 v2, v2, 0x2

    .line 20
    const/4 v3, 0x1

    .line 21
    add-int/2addr v2, v3

    .line 22
    const/4 v4, 0x0

    .line 23
    if-ge v1, v2, :cond_0

    .line 25
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 27
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 30
    move-result v1

    .line 31
    if-ge v1, v0, :cond_0

    .line 33
    move v0, v3

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v0, v4

    .line 36
    :goto_0
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 38
    move v2, v4

    .line 39
    move v5, v2

    .line 40
    :goto_1
    iget-object v6, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 42
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 45
    move-result v6

    .line 46
    if-ge v2, v6, :cond_7

    .line 48
    iget-object v6, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 50
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    move-result-object v6

    .line 54
    check-cast v6, Landroidx/viewpager/widget/ViewPager$f;

    .line 56
    iget-object v7, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 58
    iget-object v8, v6, Landroidx/viewpager/widget/ViewPager$f;->a:Ljava/lang/Object;

    .line 60
    invoke-virtual {v7, v8}, Landroidx/viewpager/widget/a;->f(Ljava/lang/Object;)I

    .line 63
    move-result v7

    .line 64
    const/4 v8, -0x1

    .line 65
    if-ne v7, v8, :cond_1

    .line 67
    goto :goto_3

    .line 68
    :cond_1
    const/4 v8, -0x2

    .line 69
    if-ne v7, v8, :cond_4

    .line 71
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 73
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 76
    add-int/lit8 v2, v2, -0x1

    .line 78
    if-nez v5, :cond_2

    .line 80
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 82
    invoke-virtual {v0, p0}, Landroidx/viewpager/widget/a;->t(Landroid/view/ViewGroup;)V

    .line 85
    move v5, v3

    .line 86
    :cond_2
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 88
    iget v7, v6, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 90
    iget-object v8, v6, Landroidx/viewpager/widget/ViewPager$f;->a:Ljava/lang/Object;

    .line 92
    invoke-virtual {v0, p0, v7, v8}, Landroidx/viewpager/widget/a;->b(Landroid/view/ViewGroup;ILjava/lang/Object;)V

    .line 95
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 97
    iget v6, v6, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 99
    if-ne v0, v6, :cond_3

    .line 101
    const/16 v1, 0x960

    .line 103
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 106
    move-result v0

    .line 107
    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    .line 110
    move-result v0

    .line 111
    move v1, v0

    .line 112
    :cond_3
    :goto_2
    move v0, v3

    .line 113
    goto :goto_3

    .line 114
    :cond_4
    iget v8, v6, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 116
    if-eq v8, v7, :cond_6

    .line 118
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 120
    if-ne v8, v0, :cond_5

    .line 122
    move v1, v7

    .line 123
    :cond_5
    iput v7, v6, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 125
    goto :goto_2

    .line 126
    :cond_6
    :goto_3
    add-int/2addr v2, v3

    .line 127
    goto :goto_1

    .line 128
    :cond_7
    if-eqz v5, :cond_8

    .line 130
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 132
    invoke-virtual {v2, p0}, Landroidx/viewpager/widget/a;->d(Landroid/view/ViewGroup;)V

    .line 135
    :cond_8
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 137
    sget-object v5, Landroidx/viewpager/widget/ViewPager;->U2:Ljava/util/Comparator;

    .line 139
    invoke-static {v2, v5}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 142
    if-eqz v0, :cond_b

    .line 144
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 147
    move-result v0

    .line 148
    move v2, v4

    .line 149
    :goto_4
    if-ge v2, v0, :cond_a

    .line 151
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 154
    move-result-object v5

    .line 155
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 158
    move-result-object v5

    .line 159
    check-cast v5, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 161
    iget-boolean v6, v5, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 163
    if-nez v6, :cond_9

    .line 165
    const/4 v6, 0x0

    .line 166
    iput v6, v5, Landroidx/viewpager/widget/ViewPager$LayoutParams;->c:F

    .line 168
    :cond_9
    add-int/lit8 v2, v2, 0x1

    .line 170
    goto :goto_4

    .line 171
    :cond_a
    invoke-virtual {p0, v1, v4, v3}, Landroidx/viewpager/widget/ViewPager;->a0(IZZ)V

    .line 174
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 177
    :cond_b
    return-void
.end method

.method public j0(ZLandroidx/viewpager/widget/ViewPager$j;I)V
    .locals 4
    .param p2    # Landroidx/viewpager/widget/ViewPager$j;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->F2:Landroidx/viewpager/widget/ViewPager$j;

    .line 10
    if-eqz v3, :cond_1

    .line 12
    move v3, v1

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    move v3, v0

    .line 15
    :goto_1
    if-eq v2, v3, :cond_2

    .line 17
    move v3, v1

    .line 18
    goto :goto_2

    .line 19
    :cond_2
    move v3, v0

    .line 20
    :goto_2
    iput-object p2, p0, Landroidx/viewpager/widget/ViewPager;->F2:Landroidx/viewpager/widget/ViewPager$j;

    .line 22
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->setChildrenDrawingOrderEnabled(Z)V

    .line 25
    if-eqz v2, :cond_4

    .line 27
    if-eqz p1, :cond_3

    .line 29
    const/4 v1, 0x2

    .line 30
    :cond_3
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->H2:I

    .line 32
    iput p3, p0, Landroidx/viewpager/widget/ViewPager;->G2:I

    .line 34
    goto :goto_3

    .line 35
    :cond_4
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->H2:I

    .line 37
    :goto_3
    if-eqz v3, :cond_5

    .line 39
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->O()V

    .line 42
    :cond_5
    return-void
.end method

.method k0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->K2:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->K2:I

    .line 8
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->F2:Landroidx/viewpager/widget/ViewPager$j;

    .line 10
    if-eqz v0, :cond_2

    .line 12
    if-eqz p1, :cond_1

    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-direct {p0, v0}, Landroidx/viewpager/widget/ViewPager;->p(Z)V

    .line 20
    :cond_2
    invoke-direct {p0, p1}, Landroidx/viewpager/widget/ViewPager;->n(I)V

    .line 23
    return-void
.end method

.method m0(II)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Landroidx/viewpager/widget/ViewPager;->n0(III)V

    .line 5
    return-void
.end method

.method n0(III)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0, v1}, Landroidx/viewpager/widget/ViewPager;->l0(Z)V

    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 14
    if-eqz v0, :cond_2

    .line 16
    invoke-virtual {v0}, Landroid/widget/Scroller;->isFinished()Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 22
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->k:Z

    .line 24
    if-eqz v0, :cond_1

    .line 26
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 28
    invoke-virtual {v0}, Landroid/widget/Scroller;->getCurrX()I

    .line 31
    move-result v0

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 35
    invoke-virtual {v0}, Landroid/widget/Scroller;->getStartX()I

    .line 38
    move-result v0

    .line 39
    :goto_0
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 41
    invoke-virtual {v2}, Landroid/widget/Scroller;->abortAnimation()V

    .line 44
    invoke-direct {p0, v1}, Landroidx/viewpager/widget/ViewPager;->l0(Z)V

    .line 47
    :goto_1
    move v3, v0

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 52
    move-result v0

    .line 53
    goto :goto_1

    .line 54
    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 57
    move-result v4

    .line 58
    sub-int v5, p1, v3

    .line 60
    sub-int v6, p2, v4

    .line 62
    if-nez v5, :cond_3

    .line 64
    if-nez v6, :cond_3

    .line 66
    invoke-direct {p0, v1}, Landroidx/viewpager/widget/ViewPager;->i(Z)V

    .line 69
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->O()V

    .line 72
    invoke-virtual {p0, v1}, Landroidx/viewpager/widget/ViewPager;->k0(I)V

    .line 75
    return-void

    .line 76
    :cond_3
    const/4 p1, 0x1

    .line 77
    invoke-direct {p0, p1}, Landroidx/viewpager/widget/ViewPager;->l0(Z)V

    .line 80
    const/4 p1, 0x2

    .line 81
    invoke-virtual {p0, p1}, Landroidx/viewpager/widget/ViewPager;->k0(I)V

    .line 84
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 87
    move-result p1

    .line 88
    div-int/lit8 p2, p1, 0x2

    .line 90
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 93
    move-result v0

    .line 94
    int-to-float v0, v0

    .line 95
    const/high16 v2, 0x3f800000    # 1.0f

    .line 97
    mul-float/2addr v0, v2

    .line 98
    int-to-float p1, p1

    .line 99
    div-float/2addr v0, p1

    .line 100
    invoke-static {v2, v0}, Ljava/lang/Math;->min(FF)F

    .line 103
    move-result v0

    .line 104
    int-to-float p2, p2

    .line 105
    invoke-virtual {p0, v0}, Landroidx/viewpager/widget/ViewPager;->o(F)F

    .line 108
    move-result v0

    .line 109
    mul-float/2addr v0, p2

    .line 110
    add-float/2addr v0, p2

    .line 111
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 114
    move-result p2

    .line 115
    if-lez p2, :cond_4

    .line 117
    int-to-float p1, p2

    .line 118
    div-float/2addr v0, p1

    .line 119
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 122
    move-result p1

    .line 123
    const/high16 p2, 0x447a0000    # 1000.0f

    .line 125
    mul-float/2addr p1, p2

    .line 126
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 129
    move-result p1

    .line 130
    mul-int/lit8 p1, p1, 0x4

    .line 132
    goto :goto_3

    .line 133
    :cond_4
    iget-object p2, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 135
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    mul-float/2addr p1, v2

    .line 139
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 142
    move-result p2

    .line 143
    int-to-float p2, p2

    .line 144
    iget p3, p0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 146
    int-to-float p3, p3

    .line 147
    add-float/2addr p1, p3

    .line 148
    div-float/2addr p2, p1

    .line 149
    add-float/2addr p2, v2

    .line 150
    const/high16 p1, 0x42c80000    # 100.0f

    .line 152
    mul-float/2addr p2, p1

    .line 153
    float-to-int p1, p2

    .line 154
    :goto_3
    const/16 p2, 0x258

    .line 156
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 159
    move-result v7

    .line 160
    iput-boolean v1, p0, Landroidx/viewpager/widget/ViewPager;->k:Z

    .line 162
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 164
    invoke-virtual/range {v2 .. v7}, Landroid/widget/Scroller;->startScroll(IIIII)V

    .line 167
    invoke-static {p0}, Landroidx/core/view/y1;->u1(Landroid/view/View;)V

    .line 170
    return-void
.end method

.method o(F)F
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

.method protected onAttachedToWindow()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->x2:Z

    .line 7
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->J2:Ljava/lang/Runnable;

    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 6
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {v0}, Landroid/widget/Scroller;->isFinished()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 18
    invoke-virtual {v0}, Landroid/widget/Scroller;->abortAnimation()V

    .line 21
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 24
    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 6
    iget v1, v0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 8
    if-lez v1, :cond_4

    .line 10
    iget-object v1, v0, Landroidx/viewpager/widget/ViewPager;->n:Landroid/graphics/drawable/Drawable;

    .line 12
    if-eqz v1, :cond_4

    .line 14
    iget-object v1, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 19
    move-result v1

    .line 20
    if-lez v1, :cond_4

    .line 22
    iget-object v1, v0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 24
    if-eqz v1, :cond_4

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 33
    move-result v2

    .line 34
    iget v3, v0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 36
    int-to-float v3, v3

    .line 37
    int-to-float v4, v2

    .line 38
    div-float/2addr v3, v4

    .line 39
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 41
    const/4 v6, 0x0

    .line 42
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    move-result-object v5

    .line 46
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 48
    iget v7, v5, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 50
    iget-object v8, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 52
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 55
    move-result v8

    .line 56
    iget v9, v5, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 58
    iget-object v10, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 60
    add-int/lit8 v11, v8, -0x1

    .line 62
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object v10

    .line 66
    check-cast v10, Landroidx/viewpager/widget/ViewPager$f;

    .line 68
    iget v10, v10, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 70
    :goto_0
    if-ge v9, v10, :cond_4

    .line 72
    :goto_1
    iget v11, v5, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 74
    if-le v9, v11, :cond_0

    .line 76
    if-ge v6, v8, :cond_0

    .line 78
    iget-object v5, v0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 80
    add-int/lit8 v6, v6, 0x1

    .line 82
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 85
    move-result-object v5

    .line 86
    check-cast v5, Landroidx/viewpager/widget/ViewPager$f;

    .line 88
    goto :goto_1

    .line 89
    :cond_0
    if-ne v9, v11, :cond_1

    .line 91
    iget v7, v5, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 93
    iget v11, v5, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 95
    add-float/2addr v7, v11

    .line 96
    mul-float v11, v7, v4

    .line 98
    add-float/2addr v7, v3

    .line 99
    goto :goto_2

    .line 100
    :cond_1
    iget-object v11, v0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 102
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    const/high16 v11, 0x3f800000    # 1.0f

    .line 107
    add-float v12, v7, v11

    .line 109
    mul-float/2addr v12, v4

    .line 110
    add-float/2addr v11, v3

    .line 111
    add-float/2addr v11, v7

    .line 112
    move v7, v11

    .line 113
    move v11, v12

    .line 114
    :goto_2
    iget v12, v0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 116
    int-to-float v12, v12

    .line 117
    add-float/2addr v12, v11

    .line 118
    int-to-float v13, v1

    .line 119
    cmpl-float v12, v12, v13

    .line 121
    if-lez v12, :cond_2

    .line 123
    iget-object v12, v0, Landroidx/viewpager/widget/ViewPager;->n:Landroid/graphics/drawable/Drawable;

    .line 125
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    .line 128
    move-result v13

    .line 129
    iget v14, v0, Landroidx/viewpager/widget/ViewPager;->o:I

    .line 131
    iget v15, v0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 133
    int-to-float v15, v15

    .line 134
    add-float/2addr v15, v11

    .line 135
    invoke-static {v15}, Ljava/lang/Math;->round(F)I

    .line 138
    move-result v15

    .line 139
    move/from16 v16, v1

    .line 141
    iget v1, v0, Landroidx/viewpager/widget/ViewPager;->p:I

    .line 143
    invoke-virtual {v12, v13, v14, v15, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 146
    iget-object v1, v0, Landroidx/viewpager/widget/ViewPager;->n:Landroid/graphics/drawable/Drawable;

    .line 148
    move-object/from16 v12, p1

    .line 150
    invoke-virtual {v1, v12}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 153
    goto :goto_3

    .line 154
    :cond_2
    move-object/from16 v12, p1

    .line 156
    move/from16 v16, v1

    .line 158
    :goto_3
    add-int v1, v16, v2

    .line 160
    int-to-float v1, v1

    .line 161
    cmpl-float v1, v11, v1

    .line 163
    if-lez v1, :cond_3

    .line 165
    goto :goto_4

    .line 166
    :cond_3
    add-int/lit8 v9, v9, 0x1

    .line 168
    move/from16 v1, v16

    .line 170
    goto :goto_0

    .line 171
    :cond_4
    :goto_4
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 13

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 4
    move-result v1

    .line 5
    and-int/lit16 v1, v1, 0xff

    .line 7
    const/4 v2, 0x3

    .line 8
    const/4 v6, 0x0

    .line 9
    if-eq v1, v2, :cond_e

    .line 11
    const/4 v7, 0x1

    .line 12
    if-ne v1, v7, :cond_0

    .line 14
    goto/16 :goto_3

    .line 16
    :cond_0
    if-eqz v1, :cond_2

    .line 18
    iget-boolean v2, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 20
    if-eqz v2, :cond_1

    .line 22
    return v7

    .line 23
    :cond_1
    iget-boolean v2, p0, Landroidx/viewpager/widget/ViewPager;->z:Z

    .line 25
    if-eqz v2, :cond_2

    .line 27
    return v6

    .line 28
    :cond_2
    const/4 v2, 0x2

    .line 29
    if-eqz v1, :cond_a

    .line 31
    if-eq v1, v2, :cond_4

    .line 33
    const/4 v2, 0x6

    .line 34
    if-eq v1, v2, :cond_3

    .line 36
    goto/16 :goto_2

    .line 38
    :cond_3
    invoke-direct/range {p0 .. p1}, Landroidx/viewpager/widget/ViewPager;->J(Landroid/view/MotionEvent;)V

    .line 41
    goto/16 :goto_2

    .line 43
    :cond_4
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 45
    const/4 v2, -0x1

    .line 46
    if-ne v1, v2, :cond_5

    .line 48
    goto/16 :goto_2

    .line 50
    :cond_5
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 53
    move-result v1

    .line 54
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    .line 57
    move-result v8

    .line 58
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 60
    sub-float v2, v8, v2

    .line 62
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 65
    move-result v9

    .line 66
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    .line 69
    move-result v10

    .line 70
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->G:F

    .line 72
    sub-float v1, v10, v1

    .line 74
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 77
    move-result v11

    .line 78
    const/4 v1, 0x0

    .line 79
    cmpl-float v12, v2, v1

    .line 81
    if-eqz v12, :cond_6

    .line 83
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 85
    invoke-direct {p0, v1, v2}, Landroidx/viewpager/widget/ViewPager;->H(FF)Z

    .line 88
    move-result v1

    .line 89
    if-nez v1, :cond_6

    .line 91
    float-to-int v3, v2

    .line 92
    float-to-int v4, v8

    .line 93
    float-to-int v5, v10

    .line 94
    const/4 v2, 0x0

    .line 95
    move-object v1, p0

    .line 96
    move-object v0, p0

    .line 97
    invoke-virtual/range {v0 .. v5}, Landroidx/viewpager/widget/ViewPager;->g(Landroid/view/View;ZIII)Z

    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_6

    .line 103
    iput v8, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 105
    iput v10, p0, Landroidx/viewpager/widget/ViewPager;->E:F

    .line 107
    iput-boolean v7, p0, Landroidx/viewpager/widget/ViewPager;->z:Z

    .line 109
    return v6

    .line 110
    :cond_6
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->C:I

    .line 112
    int-to-float v2, v1

    .line 113
    cmpl-float v2, v9, v2

    .line 115
    if-lez v2, :cond_8

    .line 117
    const/high16 v2, 0x3f000000    # 0.5f

    .line 119
    mul-float/2addr v9, v2

    .line 120
    cmpl-float v2, v9, v11

    .line 122
    if-lez v2, :cond_8

    .line 124
    iput-boolean v7, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 126
    invoke-direct {p0, v7}, Landroidx/viewpager/widget/ViewPager;->U(Z)V

    .line 129
    invoke-virtual {p0, v7}, Landroidx/viewpager/widget/ViewPager;->k0(I)V

    .line 132
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->F:F

    .line 134
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->C:I

    .line 136
    int-to-float v2, v2

    .line 137
    if-lez v12, :cond_7

    .line 139
    add-float/2addr v1, v2

    .line 140
    goto :goto_0

    .line 141
    :cond_7
    sub-float/2addr v1, v2

    .line 142
    :goto_0
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 144
    iput v10, p0, Landroidx/viewpager/widget/ViewPager;->E:F

    .line 146
    invoke-direct {p0, v7}, Landroidx/viewpager/widget/ViewPager;->l0(Z)V

    .line 149
    goto :goto_1

    .line 150
    :cond_8
    int-to-float v1, v1

    .line 151
    cmpl-float v1, v11, v1

    .line 153
    if-lez v1, :cond_9

    .line 155
    iput-boolean v7, p0, Landroidx/viewpager/widget/ViewPager;->z:Z

    .line 157
    :cond_9
    :goto_1
    iget-boolean v1, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 159
    if-eqz v1, :cond_c

    .line 161
    invoke-direct {p0, v8}, Landroidx/viewpager/widget/ViewPager;->N(F)Z

    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_c

    .line 167
    invoke-static {p0}, Landroidx/core/view/y1;->u1(Landroid/view/View;)V

    .line 170
    goto :goto_2

    .line 171
    :cond_a
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 174
    move-result v1

    .line 175
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->F:F

    .line 177
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 179
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 182
    move-result v1

    .line 183
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->G:F

    .line 185
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->E:F

    .line 187
    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 190
    move-result v1

    .line 191
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 193
    iput-boolean v6, p0, Landroidx/viewpager/widget/ViewPager;->z:Z

    .line 195
    iput-boolean v7, p0, Landroidx/viewpager/widget/ViewPager;->k:Z

    .line 197
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 199
    invoke-virtual {v1}, Landroid/widget/Scroller;->computeScrollOffset()Z

    .line 202
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->K2:I

    .line 204
    if-ne v1, v2, :cond_b

    .line 206
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 208
    invoke-virtual {v1}, Landroid/widget/Scroller;->getFinalX()I

    .line 211
    move-result v1

    .line 212
    iget-object v2, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 214
    invoke-virtual {v2}, Landroid/widget/Scroller;->getCurrX()I

    .line 217
    move-result v2

    .line 218
    sub-int/2addr v1, v2

    .line 219
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 222
    move-result v1

    .line 223
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->p0:I

    .line 225
    if-le v1, v2, :cond_b

    .line 227
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 229
    invoke-virtual {v1}, Landroid/widget/Scroller;->abortAnimation()V

    .line 232
    iput-boolean v6, p0, Landroidx/viewpager/widget/ViewPager;->w:Z

    .line 234
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->O()V

    .line 237
    iput-boolean v7, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 239
    invoke-direct {p0, v7}, Landroidx/viewpager/widget/ViewPager;->U(Z)V

    .line 242
    invoke-virtual {p0, v7}, Landroidx/viewpager/widget/ViewPager;->k0(I)V

    .line 245
    goto :goto_2

    .line 246
    :cond_b
    invoke-direct {p0, v6}, Landroidx/viewpager/widget/ViewPager;->i(Z)V

    .line 249
    iput-boolean v6, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 251
    :cond_c
    :goto_2
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 253
    if-nez v1, :cond_d

    .line 255
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 258
    move-result-object v1

    .line 259
    iput-object v1, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 261
    :cond_d
    iget-object v1, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 263
    invoke-virtual {v1, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 266
    iget-boolean v1, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 268
    return v1

    .line 269
    :cond_e
    :goto_3
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->V()Z

    .line 272
    return v6
.end method

.method protected onLayout(ZIIII)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    move-result v1

    .line 7
    sub-int v2, p4, p2

    .line 9
    sub-int v3, p5, p3

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 14
    move-result v4

    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 18
    move-result v5

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 22
    move-result v6

    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 26
    move-result v7

    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    .line 30
    move-result v8

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    :goto_0
    const/16 v12, 0x8

    .line 35
    if-ge v10, v1, :cond_7

    .line 37
    invoke-virtual {v0, v10}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 40
    move-result-object v13

    .line 41
    invoke-virtual {v13}, Landroid/view/View;->getVisibility()I

    .line 44
    move-result v14

    .line 45
    if-eq v14, v12, :cond_6

    .line 47
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 50
    move-result-object v12

    .line 51
    check-cast v12, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 53
    iget-boolean v14, v12, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 55
    if-eqz v14, :cond_6

    .line 57
    iget v12, v12, Landroidx/viewpager/widget/ViewPager$LayoutParams;->b:I

    .line 59
    and-int/lit8 v14, v12, 0x7

    .line 61
    and-int/lit8 v12, v12, 0x70

    .line 63
    const/4 v15, 0x1

    .line 64
    if-eq v14, v15, :cond_2

    .line 66
    const/4 v15, 0x3

    .line 67
    if-eq v14, v15, :cond_1

    .line 69
    const/4 v15, 0x5

    .line 70
    if-eq v14, v15, :cond_0

    .line 72
    move v14, v4

    .line 73
    goto :goto_2

    .line 74
    :cond_0
    sub-int v14, v2, v6

    .line 76
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 79
    move-result v15

    .line 80
    sub-int/2addr v14, v15

    .line 81
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 84
    move-result v15

    .line 85
    add-int/2addr v6, v15

    .line 86
    :goto_1
    move/from16 v17, v14

    .line 88
    move v14, v4

    .line 89
    move/from16 v4, v17

    .line 91
    goto :goto_2

    .line 92
    :cond_1
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 95
    move-result v14

    .line 96
    add-int/2addr v14, v4

    .line 97
    goto :goto_2

    .line 98
    :cond_2
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 101
    move-result v14

    .line 102
    sub-int v14, v2, v14

    .line 104
    div-int/lit8 v14, v14, 0x2

    .line 106
    invoke-static {v14, v4}, Ljava/lang/Math;->max(II)I

    .line 109
    move-result v14

    .line 110
    goto :goto_1

    .line 111
    :goto_2
    const/16 v15, 0x10

    .line 113
    if-eq v12, v15, :cond_5

    .line 115
    const/16 v15, 0x30

    .line 117
    if-eq v12, v15, :cond_4

    .line 119
    const/16 v15, 0x50

    .line 121
    if-eq v12, v15, :cond_3

    .line 123
    move v12, v5

    .line 124
    goto :goto_4

    .line 125
    :cond_3
    sub-int v12, v3, v7

    .line 127
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 130
    move-result v15

    .line 131
    sub-int/2addr v12, v15

    .line 132
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 135
    move-result v15

    .line 136
    add-int/2addr v7, v15

    .line 137
    :goto_3
    move/from16 v17, v12

    .line 139
    move v12, v5

    .line 140
    move/from16 v5, v17

    .line 142
    goto :goto_4

    .line 143
    :cond_4
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 146
    move-result v12

    .line 147
    add-int/2addr v12, v5

    .line 148
    goto :goto_4

    .line 149
    :cond_5
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 152
    move-result v12

    .line 153
    sub-int v12, v3, v12

    .line 155
    div-int/lit8 v12, v12, 0x2

    .line 157
    invoke-static {v12, v5}, Ljava/lang/Math;->max(II)I

    .line 160
    move-result v12

    .line 161
    goto :goto_3

    .line 162
    :goto_4
    add-int/2addr v4, v8

    .line 163
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 166
    move-result v15

    .line 167
    add-int/2addr v15, v4

    .line 168
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 171
    move-result v16

    .line 172
    add-int v9, v16, v5

    .line 174
    invoke-virtual {v13, v4, v5, v15, v9}, Landroid/view/View;->layout(IIII)V

    .line 177
    add-int/lit8 v11, v11, 0x1

    .line 179
    move v5, v12

    .line 180
    move v4, v14

    .line 181
    :cond_6
    add-int/lit8 v10, v10, 0x1

    .line 183
    goto/16 :goto_0

    .line 185
    :cond_7
    sub-int/2addr v2, v4

    .line 186
    sub-int/2addr v2, v6

    .line 187
    const/4 v6, 0x0

    .line 188
    :goto_5
    if-ge v6, v1, :cond_a

    .line 190
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 193
    move-result-object v8

    .line 194
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    .line 197
    move-result v9

    .line 198
    if-eq v9, v12, :cond_9

    .line 200
    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 203
    move-result-object v9

    .line 204
    check-cast v9, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 206
    iget-boolean v10, v9, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 208
    if-nez v10, :cond_9

    .line 210
    invoke-virtual {v0, v8}, Landroidx/viewpager/widget/ViewPager;->B(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;

    .line 213
    move-result-object v10

    .line 214
    if-eqz v10, :cond_9

    .line 216
    int-to-float v13, v2

    .line 217
    iget v10, v10, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 219
    mul-float/2addr v10, v13

    .line 220
    float-to-int v10, v10

    .line 221
    add-int/2addr v10, v4

    .line 222
    iget-boolean v14, v9, Landroidx/viewpager/widget/ViewPager$LayoutParams;->d:Z

    .line 224
    if-eqz v14, :cond_8

    .line 226
    const/4 v14, 0x0

    .line 227
    iput-boolean v14, v9, Landroidx/viewpager/widget/ViewPager$LayoutParams;->d:Z

    .line 229
    iget v9, v9, Landroidx/viewpager/widget/ViewPager$LayoutParams;->c:F

    .line 231
    mul-float/2addr v13, v9

    .line 232
    float-to-int v9, v13

    .line 233
    const/high16 v13, 0x40000000    # 2.0f

    .line 235
    invoke-static {v9, v13}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 238
    move-result v9

    .line 239
    sub-int v14, v3, v5

    .line 241
    sub-int/2addr v14, v7

    .line 242
    invoke-static {v14, v13}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 245
    move-result v13

    .line 246
    invoke-virtual {v8, v9, v13}, Landroid/view/View;->measure(II)V

    .line 249
    :cond_8
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredWidth()I

    .line 252
    move-result v9

    .line 253
    add-int/2addr v9, v10

    .line 254
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredHeight()I

    .line 257
    move-result v13

    .line 258
    add-int/2addr v13, v5

    .line 259
    invoke-virtual {v8, v10, v5, v9, v13}, Landroid/view/View;->layout(IIII)V

    .line 262
    :cond_9
    add-int/lit8 v6, v6, 0x1

    .line 264
    goto :goto_5

    .line 265
    :cond_a
    iput v5, v0, Landroidx/viewpager/widget/ViewPager;->o:I

    .line 267
    sub-int/2addr v3, v7

    .line 268
    iput v3, v0, Landroidx/viewpager/widget/ViewPager;->p:I

    .line 270
    iput v11, v0, Landroidx/viewpager/widget/ViewPager;->A2:I

    .line 272
    iget-boolean v1, v0, Landroidx/viewpager/widget/ViewPager;->x2:Z

    .line 274
    if-eqz v1, :cond_b

    .line 276
    iget v1, v0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 278
    const/4 v14, 0x0

    .line 279
    invoke-direct {v0, v1, v14, v14, v14}, Landroidx/viewpager/widget/ViewPager;->W(IZIZ)V

    .line 282
    goto :goto_6

    .line 283
    :cond_b
    const/4 v14, 0x0

    .line 284
    :goto_6
    iput-boolean v14, v0, Landroidx/viewpager/widget/ViewPager;->x2:Z

    .line 286
    return-void
.end method

.method protected onMeasure(II)V
    .locals 13

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Landroid/view/View;->getDefaultSize(II)I

    .line 5
    move-result p1

    .line 6
    invoke-static {v0, p2}, Landroid/view/View;->getDefaultSize(II)I

    .line 9
    move-result p2

    .line 10
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 16
    move-result p1

    .line 17
    div-int/lit8 p2, p1, 0xa

    .line 19
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->A:I

    .line 21
    invoke-static {p2, v1}, Ljava/lang/Math;->min(II)I

    .line 24
    move-result p2

    .line 25
    iput p2, p0, Landroidx/viewpager/widget/ViewPager;->B:I

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 30
    move-result p2

    .line 31
    sub-int/2addr p1, p2

    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 35
    move-result p2

    .line 36
    sub-int/2addr p1, p2

    .line 37
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 40
    move-result p2

    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 44
    move-result v1

    .line 45
    sub-int/2addr p2, v1

    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 49
    move-result v1

    .line 50
    sub-int/2addr p2, v1

    .line 51
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 54
    move-result v1

    .line 55
    move v2, v0

    .line 56
    :goto_0
    const/16 v3, 0x8

    .line 58
    const/4 v4, 0x1

    .line 59
    const/high16 v5, 0x40000000    # 2.0f

    .line 61
    if-ge v2, v1, :cond_c

    .line 63
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 70
    move-result v7

    .line 71
    if-eq v7, v3, :cond_b

    .line 73
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 79
    if-eqz v3, :cond_b

    .line 81
    iget-boolean v7, v3, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 83
    if-eqz v7, :cond_b

    .line 85
    iget v7, v3, Landroidx/viewpager/widget/ViewPager$LayoutParams;->b:I

    .line 87
    and-int/lit8 v8, v7, 0x7

    .line 89
    and-int/lit8 v7, v7, 0x70

    .line 91
    const/16 v9, 0x30

    .line 93
    if-eq v7, v9, :cond_1

    .line 95
    const/16 v9, 0x50

    .line 97
    if-ne v7, v9, :cond_0

    .line 99
    goto :goto_1

    .line 100
    :cond_0
    move v7, v0

    .line 101
    goto :goto_2

    .line 102
    :cond_1
    :goto_1
    move v7, v4

    .line 103
    :goto_2
    const/4 v9, 0x3

    .line 104
    if-eq v8, v9, :cond_3

    .line 106
    const/4 v9, 0x5

    .line 107
    if-ne v8, v9, :cond_2

    .line 109
    goto :goto_3

    .line 110
    :cond_2
    move v4, v0

    .line 111
    :cond_3
    :goto_3
    const/high16 v8, -0x80000000

    .line 113
    if-eqz v7, :cond_4

    .line 115
    move v9, v8

    .line 116
    move v8, v5

    .line 117
    goto :goto_4

    .line 118
    :cond_4
    if-eqz v4, :cond_5

    .line 120
    move v9, v5

    .line 121
    goto :goto_4

    .line 122
    :cond_5
    move v9, v8

    .line 123
    :goto_4
    iget v10, v3, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 125
    const/4 v11, -0x1

    .line 126
    const/4 v12, -0x2

    .line 127
    if-eq v10, v12, :cond_7

    .line 129
    if-eq v10, v11, :cond_6

    .line 131
    :goto_5
    move v8, v5

    .line 132
    goto :goto_6

    .line 133
    :cond_6
    move v10, p1

    .line 134
    goto :goto_5

    .line 135
    :cond_7
    move v10, p1

    .line 136
    :goto_6
    iget v3, v3, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 138
    if-eq v3, v12, :cond_9

    .line 140
    if-eq v3, v11, :cond_8

    .line 142
    goto :goto_7

    .line 143
    :cond_8
    move v3, p2

    .line 144
    goto :goto_7

    .line 145
    :cond_9
    move v3, p2

    .line 146
    move v5, v9

    .line 147
    :goto_7
    invoke-static {v10, v8}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 150
    move-result v8

    .line 151
    invoke-static {v3, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 154
    move-result v3

    .line 155
    invoke-virtual {v6, v8, v3}, Landroid/view/View;->measure(II)V

    .line 158
    if-eqz v7, :cond_a

    .line 160
    invoke-virtual {v6}, Landroid/view/View;->getMeasuredHeight()I

    .line 163
    move-result v3

    .line 164
    sub-int/2addr p2, v3

    .line 165
    goto :goto_8

    .line 166
    :cond_a
    if-eqz v4, :cond_b

    .line 168
    invoke-virtual {v6}, Landroid/view/View;->getMeasuredWidth()I

    .line 171
    move-result v3

    .line 172
    sub-int/2addr p1, v3

    .line 173
    :cond_b
    :goto_8
    add-int/lit8 v2, v2, 0x1

    .line 175
    goto :goto_0

    .line 176
    :cond_c
    invoke-static {p1, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 179
    move-result v1

    .line 180
    iput v1, p0, Landroidx/viewpager/widget/ViewPager;->s:I

    .line 182
    invoke-static {p2, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 185
    move-result p2

    .line 186
    iput p2, p0, Landroidx/viewpager/widget/ViewPager;->t:I

    .line 188
    iput-boolean v4, p0, Landroidx/viewpager/widget/ViewPager;->u:Z

    .line 190
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->O()V

    .line 193
    iput-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->u:Z

    .line 195
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 198
    move-result p2

    .line 199
    :goto_9
    if-ge v0, p2, :cond_f

    .line 201
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 208
    move-result v2

    .line 209
    if-eq v2, v3, :cond_e

    .line 211
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 214
    move-result-object v2

    .line 215
    check-cast v2, Landroidx/viewpager/widget/ViewPager$LayoutParams;

    .line 217
    if-eqz v2, :cond_d

    .line 219
    iget-boolean v4, v2, Landroidx/viewpager/widget/ViewPager$LayoutParams;->a:Z

    .line 221
    if-nez v4, :cond_e

    .line 223
    :cond_d
    int-to-float v4, p1

    .line 224
    iget v2, v2, Landroidx/viewpager/widget/ViewPager$LayoutParams;->c:F

    .line 226
    mul-float/2addr v4, v2

    .line 227
    float-to-int v2, v4

    .line 228
    invoke-static {v2, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 231
    move-result v2

    .line 232
    iget v4, p0, Landroidx/viewpager/widget/ViewPager;->t:I

    .line 234
    invoke-virtual {v1, v2, v4}, Landroid/view/View;->measure(II)V

    .line 237
    :cond_e
    add-int/lit8 v0, v0, 0x1

    .line 239
    goto :goto_9

    .line 240
    :cond_f
    return-void
.end method

.method protected onRequestFocusInDescendants(ILandroid/graphics/Rect;)Z
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result v0

    .line 5
    and-int/lit8 v1, p1, 0x2

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    move v1, v0

    .line 12
    move v0, v2

    .line 13
    move v4, v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 17
    const/4 v1, -0x1

    .line 18
    move v4, v1

    .line 19
    :goto_0
    if-eq v0, v1, :cond_2

    .line 21
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 28
    move-result v6

    .line 29
    if-nez v6, :cond_1

    .line 31
    invoke-virtual {p0, v5}, Landroidx/viewpager/widget/ViewPager;->B(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$f;

    .line 34
    move-result-object v6

    .line 35
    if-eqz v6, :cond_1

    .line 37
    iget v6, v6, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 39
    iget v7, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 41
    if-ne v6, v7, :cond_1

    .line 43
    invoke-virtual {v5, p1, p2}, Landroid/view/View;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 46
    move-result v5

    .line 47
    if-eqz v5, :cond_1

    .line 49
    return v3

    .line 50
    :cond_1
    add-int/2addr v0, v4

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return v2
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 3

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/viewpager/widget/ViewPager$SavedState;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Landroidx/viewpager/widget/ViewPager$SavedState;

    .line 11
    invoke-virtual {p1}, Landroidx/customview/view/AbsSavedState;->a()Landroid/os/Parcelable;

    .line 14
    move-result-object v0

    .line 15
    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 18
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    iget-object v1, p1, Landroidx/viewpager/widget/ViewPager$SavedState;->d:Landroid/os/Parcelable;

    .line 24
    iget-object v2, p1, Landroidx/viewpager/widget/ViewPager$SavedState;->e:Ljava/lang/ClassLoader;

    .line 26
    invoke-virtual {v0, v1, v2}, Landroidx/viewpager/widget/a;->n(Landroid/os/Parcelable;Ljava/lang/ClassLoader;)V

    .line 29
    iget p1, p1, Landroidx/viewpager/widget/ViewPager$SavedState;->c:I

    .line 31
    const/4 v0, 0x0

    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {p0, p1, v0, v1}, Landroidx/viewpager/widget/ViewPager;->a0(IZZ)V

    .line 36
    return-void

    .line 37
    :cond_1
    iget v0, p1, Landroidx/viewpager/widget/ViewPager$SavedState;->c:I

    .line 39
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->g:I

    .line 41
    iget-object v0, p1, Landroidx/viewpager/widget/ViewPager$SavedState;->d:Landroid/os/Parcelable;

    .line 43
    iput-object v0, p0, Landroidx/viewpager/widget/ViewPager;->h:Landroid/os/Parcelable;

    .line 45
    iget-object p1, p1, Landroidx/viewpager/widget/ViewPager$SavedState;->e:Ljava/lang/ClassLoader;

    .line 47
    iput-object p1, p0, Landroidx/viewpager/widget/ViewPager;->i:Ljava/lang/ClassLoader;

    .line 49
    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/viewpager/widget/ViewPager$SavedState;

    .line 7
    invoke-direct {v1, v0}, Landroidx/viewpager/widget/ViewPager$SavedState;-><init>(Landroid/os/Parcelable;)V

    .line 10
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 12
    iput v0, v1, Landroidx/viewpager/widget/ViewPager$SavedState;->c:I

    .line 14
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {v0}, Landroidx/viewpager/widget/a;->o()Landroid/os/Parcelable;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, v1, Landroidx/viewpager/widget/ViewPager$SavedState;->d:Landroid/os/Parcelable;

    .line 24
    :cond_0
    return-object v1
.end method

.method protected onSizeChanged(IIII)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 4
    if-eq p1, p3, :cond_0

    .line 6
    iget p2, p0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 8
    invoke-direct {p0, p1, p3, p2, p2}, Landroidx/viewpager/widget/ViewPager;->Q(IIII)V

    .line 11
    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 7

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->p1:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    goto/16 :goto_2

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 15
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEdgeFlags()I

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    goto/16 :goto_3

    .line 23
    :cond_1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 25
    if-eqz v0, :cond_e

    .line 27
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 29
    if-nez v0, :cond_2

    .line 31
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 37
    :cond_2
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 39
    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 42
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 45
    move-result v0

    .line 46
    and-int/lit16 v0, v0, 0xff

    .line 48
    if-eqz v0, :cond_b

    .line 50
    if-eq v0, v1, :cond_a

    .line 52
    const/4 v3, 0x2

    .line 53
    if-eq v0, v3, :cond_6

    .line 55
    const/4 v3, 0x3

    .line 56
    if-eq v0, v3, :cond_5

    .line 58
    const/4 v3, 0x5

    .line 59
    if-eq v0, v3, :cond_4

    .line 61
    const/4 v3, 0x6

    .line 62
    if-eq v0, v3, :cond_3

    .line 64
    goto/16 :goto_1

    .line 66
    :cond_3
    invoke-direct {p0, p1}, Landroidx/viewpager/widget/ViewPager;->J(Landroid/view/MotionEvent;)V

    .line 69
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 71
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 74
    move-result v0

    .line 75
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 78
    move-result p1

    .line 79
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 81
    goto/16 :goto_1

    .line 83
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 86
    move-result v0

    .line 87
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 90
    move-result v3

    .line 91
    iput v3, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 93
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 96
    move-result p1

    .line 97
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 99
    goto/16 :goto_1

    .line 101
    :cond_5
    iget-boolean p1, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 103
    if-eqz p1, :cond_c

    .line 105
    iget p1, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 107
    invoke-direct {p0, p1, v1, v2, v2}, Landroidx/viewpager/widget/ViewPager;->W(IZIZ)V

    .line 110
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->V()Z

    .line 113
    move-result v2

    .line 114
    goto/16 :goto_1

    .line 116
    :cond_6
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 118
    if-nez v0, :cond_9

    .line 120
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 122
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 125
    move-result v0

    .line 126
    const/4 v3, -0x1

    .line 127
    if-ne v0, v3, :cond_7

    .line 129
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->V()Z

    .line 132
    move-result v2

    .line 133
    goto/16 :goto_1

    .line 135
    :cond_7
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 138
    move-result v3

    .line 139
    iget v4, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 141
    sub-float v4, v3, v4

    .line 143
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 146
    move-result v4

    .line 147
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 150
    move-result v0

    .line 151
    iget v5, p0, Landroidx/viewpager/widget/ViewPager;->E:F

    .line 153
    sub-float v5, v0, v5

    .line 155
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 158
    move-result v5

    .line 159
    iget v6, p0, Landroidx/viewpager/widget/ViewPager;->C:I

    .line 161
    int-to-float v6, v6

    .line 162
    cmpl-float v6, v4, v6

    .line 164
    if-lez v6, :cond_9

    .line 166
    cmpl-float v4, v4, v5

    .line 168
    if-lez v4, :cond_9

    .line 170
    iput-boolean v1, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 172
    invoke-direct {p0, v1}, Landroidx/viewpager/widget/ViewPager;->U(Z)V

    .line 175
    iget v4, p0, Landroidx/viewpager/widget/ViewPager;->F:F

    .line 177
    sub-float/2addr v3, v4

    .line 178
    const/4 v5, 0x0

    .line 179
    cmpl-float v3, v3, v5

    .line 181
    if-lez v3, :cond_8

    .line 183
    iget v3, p0, Landroidx/viewpager/widget/ViewPager;->C:I

    .line 185
    int-to-float v3, v3

    .line 186
    add-float/2addr v4, v3

    .line 187
    goto :goto_0

    .line 188
    :cond_8
    iget v3, p0, Landroidx/viewpager/widget/ViewPager;->C:I

    .line 190
    int-to-float v3, v3

    .line 191
    sub-float/2addr v4, v3

    .line 192
    :goto_0
    iput v4, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 194
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->E:F

    .line 196
    invoke-virtual {p0, v1}, Landroidx/viewpager/widget/ViewPager;->k0(I)V

    .line 199
    invoke-direct {p0, v1}, Landroidx/viewpager/widget/ViewPager;->l0(Z)V

    .line 202
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 205
    move-result-object v0

    .line 206
    if-eqz v0, :cond_9

    .line 208
    invoke-interface {v0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 211
    :cond_9
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 213
    if-eqz v0, :cond_c

    .line 215
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 217
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 220
    move-result v0

    .line 221
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 224
    move-result p1

    .line 225
    invoke-direct {p0, p1}, Landroidx/viewpager/widget/ViewPager;->N(F)Z

    .line 228
    move-result v2

    .line 229
    goto :goto_1

    .line 230
    :cond_a
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->y:Z

    .line 232
    if-eqz v0, :cond_c

    .line 234
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 236
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->M:I

    .line 238
    int-to-float v2, v2

    .line 239
    const/16 v3, 0x3e8

    .line 241
    invoke-virtual {v0, v3, v2}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 244
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 246
    invoke-virtual {v0, v2}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 249
    move-result v0

    .line 250
    float-to-int v0, v0

    .line 251
    iput-boolean v1, p0, Landroidx/viewpager/widget/ViewPager;->w:Z

    .line 253
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 256
    move-result v2

    .line 257
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 260
    move-result v3

    .line 261
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->C()Landroidx/viewpager/widget/ViewPager$f;

    .line 264
    move-result-object v4

    .line 265
    iget v5, p0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 267
    int-to-float v5, v5

    .line 268
    int-to-float v2, v2

    .line 269
    div-float/2addr v5, v2

    .line 270
    iget v6, v4, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 272
    int-to-float v3, v3

    .line 273
    div-float/2addr v3, v2

    .line 274
    iget v2, v4, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 276
    sub-float/2addr v3, v2

    .line 277
    iget v2, v4, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 279
    add-float/2addr v2, v5

    .line 280
    div-float/2addr v3, v2

    .line 281
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 283
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 286
    move-result v2

    .line 287
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getX(I)F

    .line 290
    move-result p1

    .line 291
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->F:F

    .line 293
    sub-float/2addr p1, v2

    .line 294
    float-to-int p1, p1

    .line 295
    invoke-direct {p0, v6, v3, v0, p1}, Landroidx/viewpager/widget/ViewPager;->k(IFII)I

    .line 298
    move-result p1

    .line 299
    invoke-virtual {p0, p1, v1, v1, v0}, Landroidx/viewpager/widget/ViewPager;->b0(IZZI)V

    .line 302
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->V()Z

    .line 305
    move-result v2

    .line 306
    goto :goto_1

    .line 307
    :cond_b
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->j:Landroid/widget/Scroller;

    .line 309
    invoke-virtual {v0}, Landroid/widget/Scroller;->abortAnimation()V

    .line 312
    iput-boolean v2, p0, Landroidx/viewpager/widget/ViewPager;->w:Z

    .line 314
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->O()V

    .line 317
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 320
    move-result v0

    .line 321
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->F:F

    .line 323
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 325
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 328
    move-result v0

    .line 329
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->G:F

    .line 331
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->E:F

    .line 333
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 336
    move-result p1

    .line 337
    iput p1, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 339
    :cond_c
    :goto_1
    if-eqz v2, :cond_d

    .line 341
    invoke-static {p0}, Landroidx/core/view/y1;->u1(Landroid/view/View;)V

    .line 344
    :cond_d
    :goto_2
    return v1

    .line 345
    :cond_e
    :goto_3
    return v2
.end method

.method public r()V
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->p1:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 11
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->M:I

    .line 13
    int-to-float v1, v1

    .line 14
    const/16 v2, 0x3e8

    .line 16
    invoke-virtual {v0, v2, v1}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 19
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 24
    move-result v0

    .line 25
    float-to-int v0, v0

    .line 26
    const/4 v1, 0x1

    .line 27
    iput-boolean v1, p0, Landroidx/viewpager/widget/ViewPager;->w:Z

    .line 29
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 32
    move-result v2

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 36
    move-result v3

    .line 37
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->C()Landroidx/viewpager/widget/ViewPager$f;

    .line 40
    move-result-object v4

    .line 41
    iget v5, v4, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 43
    int-to-float v3, v3

    .line 44
    int-to-float v2, v2

    .line 45
    div-float/2addr v3, v2

    .line 46
    iget v2, v4, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 48
    sub-float/2addr v3, v2

    .line 49
    iget v2, v4, Landroidx/viewpager/widget/ViewPager$f;->d:F

    .line 51
    div-float/2addr v3, v2

    .line 52
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 54
    iget v4, p0, Landroidx/viewpager/widget/ViewPager;->F:F

    .line 56
    sub-float/2addr v2, v4

    .line 57
    float-to-int v2, v2

    .line 58
    invoke-direct {p0, v5, v3, v0, v2}, Landroidx/viewpager/widget/ViewPager;->k(IFII)I

    .line 61
    move-result v2

    .line 62
    invoke-virtual {p0, v2, v1, v1, v0}, Landroidx/viewpager/widget/ViewPager;->b0(IZZI)V

    .line 65
    :cond_0
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->q()V

    .line 68
    const/4 v0, 0x0

    .line 69
    iput-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->p1:Z

    .line 71
    return-void

    .line 72
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 74
    const-string v1, "No fake drag in progress. Call beginFakeDrag first."

    .line 76
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    throw v0
.end method

.method public removeView(Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->u:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 12
    return-void
.end method

.method public s(Landroid/view/KeyEvent;)Z
    .locals 3
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_6

    .line 7
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 10
    move-result v0

    .line 11
    const/16 v1, 0x15

    .line 13
    const/4 v2, 0x2

    .line 14
    if-eq v0, v1, :cond_4

    .line 16
    const/16 v1, 0x16

    .line 18
    if-eq v0, v1, :cond_2

    .line 20
    const/16 v1, 0x3d

    .line 22
    if-eq v0, v1, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->hasNoModifiers()Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 31
    invoke-virtual {p0, v2}, Landroidx/viewpager/widget/ViewPager;->d(I)Z

    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :cond_1
    const/4 v0, 0x1

    .line 37
    invoke-virtual {p1, v0}, Landroid/view/KeyEvent;->hasModifiers(I)Z

    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_6

    .line 43
    invoke-virtual {p0, v0}, Landroidx/viewpager/widget/ViewPager;->d(I)Z

    .line 46
    move-result p1

    .line 47
    return p1

    .line 48
    :cond_2
    invoke-virtual {p1, v2}, Landroid/view/KeyEvent;->hasModifiers(I)Z

    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_3

    .line 54
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->L()Z

    .line 57
    move-result p1

    .line 58
    return p1

    .line 59
    :cond_3
    const/16 p1, 0x42

    .line 61
    invoke-virtual {p0, p1}, Landroidx/viewpager/widget/ViewPager;->d(I)Z

    .line 64
    move-result p1

    .line 65
    return p1

    .line 66
    :cond_4
    invoke-virtual {p1, v2}, Landroid/view/KeyEvent;->hasModifiers(I)Z

    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_5

    .line 72
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->K()Z

    .line 75
    move-result p1

    .line 76
    return p1

    .line 77
    :cond_5
    const/16 p1, 0x11

    .line 79
    invoke-virtual {p0, p1}, Landroidx/viewpager/widget/ViewPager;->d(I)Z

    .line 82
    move-result p1

    .line 83
    return p1

    .line 84
    :cond_6
    :goto_0
    const/4 p1, 0x0

    .line 85
    return p1
.end method

.method public t(F)V
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/viewpager/widget/ViewPager;->p1:Z

    .line 3
    if-eqz v0, :cond_5

    .line 5
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 12
    add-float/2addr v0, p1

    .line 13
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 18
    move-result v0

    .line 19
    int-to-float v0, v0

    .line 20
    sub-float/2addr v0, p1

    .line 21
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager;->w()I

    .line 24
    move-result p1

    .line 25
    int-to-float p1, p1

    .line 26
    iget v1, p0, Landroidx/viewpager/widget/ViewPager;->q:F

    .line 28
    mul-float/2addr v1, p1

    .line 29
    iget v2, p0, Landroidx/viewpager/widget/ViewPager;->r:F

    .line 31
    mul-float/2addr v2, p1

    .line 32
    iget-object v3, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Landroidx/viewpager/widget/ViewPager$f;

    .line 41
    iget-object v4, p0, Landroidx/viewpager/widget/ViewPager;->b:Ljava/util/ArrayList;

    .line 43
    const/4 v5, 0x1

    .line 44
    invoke-static {v4, v5}, Landroidx/compose/runtime/l2;->a(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 47
    move-result-object v4

    .line 48
    check-cast v4, Landroidx/viewpager/widget/ViewPager$f;

    .line 50
    iget v5, v3, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 52
    if-eqz v5, :cond_1

    .line 54
    iget v1, v3, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 56
    mul-float/2addr v1, p1

    .line 57
    :cond_1
    iget v3, v4, Landroidx/viewpager/widget/ViewPager$f;->b:I

    .line 59
    iget-object v5, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 61
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    const/16 v5, 0x960

    .line 66
    if-eq v3, v5, :cond_2

    .line 68
    iget v2, v4, Landroidx/viewpager/widget/ViewPager$f;->e:F

    .line 70
    mul-float/2addr v2, p1

    .line 71
    :cond_2
    cmpg-float p1, v0, v1

    .line 73
    if-gez p1, :cond_3

    .line 75
    move v0, v1

    .line 76
    goto :goto_0

    .line 77
    :cond_3
    cmpl-float p1, v0, v2

    .line 79
    if-lez p1, :cond_4

    .line 81
    move v0, v2

    .line 82
    :cond_4
    :goto_0
    iget p1, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 84
    float-to-int v1, v0

    .line 85
    int-to-float v2, v1

    .line 86
    sub-float/2addr v0, v2

    .line 87
    add-float/2addr v0, p1

    .line 88
    iput v0, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 90
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 93
    move-result p1

    .line 94
    invoke-virtual {p0, v1, p1}, Landroid/view/View;->scrollTo(II)V

    .line 97
    invoke-direct {p0, v1}, Landroidx/viewpager/widget/ViewPager;->M(I)Z

    .line 100
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 103
    move-result-wide v4

    .line 104
    iget-wide v2, p0, Landroidx/viewpager/widget/ViewPager;->Q1:J

    .line 106
    iget v7, p0, Landroidx/viewpager/widget/ViewPager;->D:F

    .line 108
    const/4 v9, 0x0

    .line 109
    const/4 v6, 0x2

    .line 110
    const/4 v8, 0x0

    .line 111
    invoke-static/range {v2 .. v9}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 114
    move-result-object p1

    .line 115
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->I:Landroid/view/VelocityTracker;

    .line 117
    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 120
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 123
    return-void

    .line 124
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 126
    const-string v0, "No fake drag in progress. Call beginFakeDrag first."

    .line 128
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 131
    throw p1
.end method

.method public u()Landroidx/viewpager/widget/a;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->e:Landroidx/viewpager/widget/a;

    .line 3
    return-object v0
.end method

.method protected verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/viewpager/widget/ViewPager;->n:Landroid/graphics/drawable/Drawable;

    .line 9
    if-ne p1, v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method public x()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->f:I

    .line 3
    return v0
.end method

.method public y()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->x:I

    .line 3
    return v0
.end method

.method public z()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/viewpager/widget/ViewPager;->m:I

    .line 3
    return v0
.end method

.class public Landroidx/constraintlayout/helper/widget/Carousel;
.super Landroidx/constraintlayout/motion/widget/MotionHelper;
.source "Carousel.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/helper/widget/Carousel$b;
    }
.end annotation


# static fields
.field private static final I:Z = false

.field private static final L:Ljava/lang/String;

.field public static final M:I = 0x1

.field public static final Q:I = 0x2


# instance fields
.field private A:I

.field private B:I

.field private C:I

.field private D:F

.field private E:I

.field private F:I

.field G:I

.field H:Ljava/lang/Runnable;

.field private o:Landroidx/constraintlayout/helper/widget/Carousel$b;

.field private final p:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private q:I

.field private r:I

.field private s:Landroidx/constraintlayout/motion/widget/MotionLayout;

.field private t:I

.field private u:Z

.field private v:I

.field private w:I

.field private x:I

.field private y:I

.field private z:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Carousel"

    sput-object v0, Landroidx/constraintlayout/helper/widget/Carousel;->L:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/MotionHelper;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->p:Ljava/util/ArrayList;

    const/4 p1, 0x0

    .line 4
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->q:I

    .line 5
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    const/4 v0, -0x1

    .line 6
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->t:I

    .line 7
    iput-boolean p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->u:Z

    .line 8
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->v:I

    .line 9
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->w:I

    .line 10
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->x:I

    .line 11
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->y:I

    const v1, 0x3f666666    # 0.9f

    .line 12
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->z:F

    .line 13
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->A:I

    const/4 p1, 0x4

    .line 14
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->B:I

    const/4 p1, 0x1

    .line 15
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->C:I

    const/high16 p1, 0x40000000    # 2.0f

    .line 16
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->D:F

    .line 17
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->E:I

    const/16 p1, 0xc8

    .line 18
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->F:I

    .line 19
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->G:I

    .line 20
    new-instance p1, Landroidx/constraintlayout/helper/widget/Carousel$a;

    invoke-direct {p1, p0}, Landroidx/constraintlayout/helper/widget/Carousel$a;-><init>(Landroidx/constraintlayout/helper/widget/Carousel;)V

    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->H:Ljava/lang/Runnable;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .prologue
    .line 21
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/motion/widget/MotionHelper;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 23
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->p:Ljava/util/ArrayList;

    const/4 v0, 0x0

    .line 24
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->q:I

    .line 25
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    const/4 v1, -0x1

    .line 26
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->t:I

    .line 27
    iput-boolean v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->u:Z

    .line 28
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->v:I

    .line 29
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->w:I

    .line 30
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->x:I

    .line 31
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->y:I

    const v2, 0x3f666666    # 0.9f

    .line 32
    iput v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->z:F

    .line 33
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->A:I

    const/4 v0, 0x4

    .line 34
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->B:I

    const/4 v0, 0x1

    .line 35
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->C:I

    const/high16 v0, 0x40000000    # 2.0f

    .line 36
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->D:F

    .line 37
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->E:I

    const/16 v0, 0xc8

    .line 38
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->F:I

    .line 39
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->G:I

    .line 40
    new-instance v0, Landroidx/constraintlayout/helper/widget/Carousel$a;

    invoke-direct {v0, p0}, Landroidx/constraintlayout/helper/widget/Carousel$a;-><init>(Landroidx/constraintlayout/helper/widget/Carousel;)V

    iput-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->H:Ljava/lang/Runnable;

    .line 41
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/helper/widget/Carousel;->f0(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .prologue
    .line 42
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/motion/widget/MotionHelper;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x0

    .line 43
    iput-object p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 44
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->p:Ljava/util/ArrayList;

    const/4 p3, 0x0

    .line 45
    iput p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->q:I

    .line 46
    iput p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    const/4 v0, -0x1

    .line 47
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->t:I

    .line 48
    iput-boolean p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->u:Z

    .line 49
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->v:I

    .line 50
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->w:I

    .line 51
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->x:I

    .line 52
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->y:I

    const v1, 0x3f666666    # 0.9f

    .line 53
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->z:F

    .line 54
    iput p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->A:I

    const/4 p3, 0x4

    .line 55
    iput p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->B:I

    const/4 p3, 0x1

    .line 56
    iput p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->C:I

    const/high16 p3, 0x40000000    # 2.0f

    .line 57
    iput p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->D:F

    .line 58
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->E:I

    const/16 p3, 0xc8

    .line 59
    iput p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->F:I

    .line 60
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->G:I

    .line 61
    new-instance p3, Landroidx/constraintlayout/helper/widget/Carousel$a;

    invoke-direct {p3, p0}, Landroidx/constraintlayout/helper/widget/Carousel$a;-><init>(Landroidx/constraintlayout/helper/widget/Carousel;)V

    iput-object p3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->H:Ljava/lang/Runnable;

    .line 62
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/helper/widget/Carousel;->f0(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public static synthetic S(Landroidx/constraintlayout/helper/widget/Carousel;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->F:I

    .line 5
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->R1(I)V

    .line 8
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->E:I

    .line 10
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 12
    if-ge v0, v1, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 16
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->x:I

    .line 18
    iget p0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->F:I

    .line 20
    invoke-virtual {v0, v1, p0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->d2(II)V

    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 26
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->y:I

    .line 28
    iget p0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->F:I

    .line 30
    invoke-virtual {v0, v1, p0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->d2(II)V

    .line 33
    return-void
.end method

.method static synthetic T(Landroidx/constraintlayout/helper/widget/Carousel;)Landroidx/constraintlayout/motion/widget/MotionLayout;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    return-object p0
.end method

.method static synthetic U(Landroidx/constraintlayout/helper/widget/Carousel;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Carousel;->m0()V

    .line 4
    return-void
.end method

.method static synthetic V(Landroidx/constraintlayout/helper/widget/Carousel;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 3
    return p0
.end method

.method static synthetic W(Landroidx/constraintlayout/helper/widget/Carousel;)Landroidx/constraintlayout/helper/widget/Carousel$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 3
    return-object p0
.end method

.method static synthetic X(Landroidx/constraintlayout/helper/widget/Carousel;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->C:I

    .line 3
    return p0
.end method

.method static synthetic Y(Landroidx/constraintlayout/helper/widget/Carousel;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->D:F

    .line 3
    return p0
.end method

.method static synthetic Z(Landroidx/constraintlayout/helper/widget/Carousel;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->z:F

    .line 3
    return p0
.end method

.method static synthetic a0(Landroidx/constraintlayout/helper/widget/Carousel;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->q:I

    .line 3
    return p0
.end method

.method private b0(Z)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Y0()Ljava/util/ArrayList;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_0

    .line 14
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v3

    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 20
    check-cast v3, Landroidx/constraintlayout/motion/widget/s$b;

    .line 22
    invoke-virtual {v3, p1}, Landroidx/constraintlayout/motion/widget/s$b;->P(Z)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method private c0(IZ)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 7
    if-nez v0, :cond_1

    .line 9
    goto :goto_0

    .line 10
    :cond_1
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->i1(I)Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_2

    .line 16
    goto :goto_0

    .line 17
    :cond_2
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/s$b;->K()Z

    .line 20
    move-result v0

    .line 21
    if-ne p2, v0, :cond_3

    .line 23
    :goto_0
    const/4 p1, 0x0

    .line 24
    return p1

    .line 25
    :cond_3
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/motion/widget/s$b;->P(Z)V

    .line 28
    const/4 p1, 0x1

    .line 29
    return p1
.end method

.method private f0(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .prologue
    .line 1
    if-eqz p2, :cond_b

    .line 3
    sget-object v0, Landroidx/constraintlayout/widget/h$c;->a:[I

    .line 5
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 12
    move-result p2

    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-ge v0, p2, :cond_a

    .line 16
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 19
    move-result v1

    .line 20
    sget v2, Landroidx/constraintlayout/widget/h$c;->e:I

    .line 22
    if-ne v1, v2, :cond_0

    .line 24
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->t:I

    .line 26
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 29
    move-result v1

    .line 30
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->t:I

    .line 32
    goto/16 :goto_1

    .line 34
    :cond_0
    sget v2, Landroidx/constraintlayout/widget/h$c;->c:I

    .line 36
    if-ne v1, v2, :cond_1

    .line 38
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->v:I

    .line 40
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 43
    move-result v1

    .line 44
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->v:I

    .line 46
    goto/16 :goto_1

    .line 48
    :cond_1
    sget v2, Landroidx/constraintlayout/widget/h$c;->f:I

    .line 50
    if-ne v1, v2, :cond_2

    .line 52
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->w:I

    .line 54
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 57
    move-result v1

    .line 58
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->w:I

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    sget v2, Landroidx/constraintlayout/widget/h$c;->d:I

    .line 63
    if-ne v1, v2, :cond_3

    .line 65
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->B:I

    .line 67
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 70
    move-result v1

    .line 71
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->B:I

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    sget v2, Landroidx/constraintlayout/widget/h$c;->i:I

    .line 76
    if-ne v1, v2, :cond_4

    .line 78
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->x:I

    .line 80
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 83
    move-result v1

    .line 84
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->x:I

    .line 86
    goto :goto_1

    .line 87
    :cond_4
    sget v2, Landroidx/constraintlayout/widget/h$c;->h:I

    .line 89
    if-ne v1, v2, :cond_5

    .line 91
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->y:I

    .line 93
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 96
    move-result v1

    .line 97
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->y:I

    .line 99
    goto :goto_1

    .line 100
    :cond_5
    sget v2, Landroidx/constraintlayout/widget/h$c;->k:I

    .line 102
    if-ne v1, v2, :cond_6

    .line 104
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->z:F

    .line 106
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 109
    move-result v1

    .line 110
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->z:F

    .line 112
    goto :goto_1

    .line 113
    :cond_6
    sget v2, Landroidx/constraintlayout/widget/h$c;->j:I

    .line 115
    if-ne v1, v2, :cond_7

    .line 117
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->C:I

    .line 119
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 122
    move-result v1

    .line 123
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->C:I

    .line 125
    goto :goto_1

    .line 126
    :cond_7
    sget v2, Landroidx/constraintlayout/widget/h$c;->l:I

    .line 128
    if-ne v1, v2, :cond_8

    .line 130
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->D:F

    .line 132
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 135
    move-result v1

    .line 136
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->D:F

    .line 138
    goto :goto_1

    .line 139
    :cond_8
    sget v2, Landroidx/constraintlayout/widget/h$c;->g:I

    .line 141
    if-ne v1, v2, :cond_9

    .line 143
    iget-boolean v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->u:Z

    .line 145
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 148
    move-result v1

    .line 149
    iput-boolean v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->u:Z

    .line 151
    :cond_9
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 153
    goto/16 :goto_0

    .line 155
    :cond_a
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 158
    :cond_b
    return-void
.end method

.method private m0()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto/16 :goto_6

    .line 7
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 9
    if-nez v1, :cond_1

    .line 11
    goto/16 :goto_6

    .line 13
    :cond_1
    invoke-interface {v0}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 19
    goto/16 :goto_6

    .line 21
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->p:Ljava/util/ArrayList;

    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x0

    .line 28
    move v2, v1

    .line 29
    :goto_0
    if-ge v2, v0, :cond_d

    .line 31
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->p:Ljava/util/ArrayList;

    .line 33
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Landroid/view/View;

    .line 39
    iget v4, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 41
    add-int/2addr v4, v2

    .line 42
    iget v5, p0, Landroidx/constraintlayout/helper/widget/Carousel;->A:I

    .line 44
    sub-int/2addr v4, v5

    .line 45
    iget-boolean v5, p0, Landroidx/constraintlayout/helper/widget/Carousel;->u:Z

    .line 47
    if-eqz v5, :cond_a

    .line 49
    const/4 v5, 0x4

    .line 50
    if-gez v4, :cond_5

    .line 52
    iget v6, p0, Landroidx/constraintlayout/helper/widget/Carousel;->B:I

    .line 54
    if-eq v6, v5, :cond_3

    .line 56
    invoke-direct {p0, v3, v6}, Landroidx/constraintlayout/helper/widget/Carousel;->o0(Landroid/view/View;I)Z

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-direct {p0, v3, v1}, Landroidx/constraintlayout/helper/widget/Carousel;->o0(Landroid/view/View;I)Z

    .line 63
    :goto_1
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 65
    invoke-interface {v5}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 68
    move-result v5

    .line 69
    rem-int v5, v4, v5

    .line 71
    if-nez v5, :cond_4

    .line 73
    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 75
    invoke-interface {v4, v3, v1}, Landroidx/constraintlayout/helper/widget/Carousel$b;->b(Landroid/view/View;I)V

    .line 78
    goto/16 :goto_4

    .line 80
    :cond_4
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 82
    invoke-interface {v5}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 85
    move-result v6

    .line 86
    iget-object v7, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 88
    invoke-interface {v7}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 91
    move-result v7

    .line 92
    rem-int/2addr v4, v7

    .line 93
    add-int/2addr v4, v6

    .line 94
    invoke-interface {v5, v3, v4}, Landroidx/constraintlayout/helper/widget/Carousel$b;->b(Landroid/view/View;I)V

    .line 97
    goto :goto_4

    .line 98
    :cond_5
    iget-object v6, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 100
    invoke-interface {v6}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 103
    move-result v6

    .line 104
    if-lt v4, v6, :cond_9

    .line 106
    iget-object v6, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 108
    invoke-interface {v6}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 111
    move-result v6

    .line 112
    if-ne v4, v6, :cond_6

    .line 114
    move v4, v1

    .line 115
    goto :goto_2

    .line 116
    :cond_6
    iget-object v6, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 118
    invoke-interface {v6}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 121
    move-result v6

    .line 122
    if-le v4, v6, :cond_7

    .line 124
    iget-object v6, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 126
    invoke-interface {v6}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 129
    move-result v6

    .line 130
    rem-int/2addr v4, v6

    .line 131
    :cond_7
    :goto_2
    iget v6, p0, Landroidx/constraintlayout/helper/widget/Carousel;->B:I

    .line 133
    if-eq v6, v5, :cond_8

    .line 135
    invoke-direct {p0, v3, v6}, Landroidx/constraintlayout/helper/widget/Carousel;->o0(Landroid/view/View;I)Z

    .line 138
    goto :goto_3

    .line 139
    :cond_8
    invoke-direct {p0, v3, v1}, Landroidx/constraintlayout/helper/widget/Carousel;->o0(Landroid/view/View;I)Z

    .line 142
    :goto_3
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 144
    invoke-interface {v5, v3, v4}, Landroidx/constraintlayout/helper/widget/Carousel$b;->b(Landroid/view/View;I)V

    .line 147
    goto :goto_4

    .line 148
    :cond_9
    invoke-direct {p0, v3, v1}, Landroidx/constraintlayout/helper/widget/Carousel;->o0(Landroid/view/View;I)Z

    .line 151
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 153
    invoke-interface {v5, v3, v4}, Landroidx/constraintlayout/helper/widget/Carousel$b;->b(Landroid/view/View;I)V

    .line 156
    goto :goto_4

    .line 157
    :cond_a
    if-gez v4, :cond_b

    .line 159
    iget v4, p0, Landroidx/constraintlayout/helper/widget/Carousel;->B:I

    .line 161
    invoke-direct {p0, v3, v4}, Landroidx/constraintlayout/helper/widget/Carousel;->o0(Landroid/view/View;I)Z

    .line 164
    goto :goto_4

    .line 165
    :cond_b
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 167
    invoke-interface {v5}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 170
    move-result v5

    .line 171
    if-lt v4, v5, :cond_c

    .line 173
    iget v4, p0, Landroidx/constraintlayout/helper/widget/Carousel;->B:I

    .line 175
    invoke-direct {p0, v3, v4}, Landroidx/constraintlayout/helper/widget/Carousel;->o0(Landroid/view/View;I)Z

    .line 178
    goto :goto_4

    .line 179
    :cond_c
    invoke-direct {p0, v3, v1}, Landroidx/constraintlayout/helper/widget/Carousel;->o0(Landroid/view/View;I)Z

    .line 182
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 184
    invoke-interface {v5, v3, v4}, Landroidx/constraintlayout/helper/widget/Carousel$b;->b(Landroid/view/View;I)V

    .line 187
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 189
    goto/16 :goto_0

    .line 191
    :cond_d
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->E:I

    .line 193
    const/4 v2, -0x1

    .line 194
    if-eq v0, v2, :cond_e

    .line 196
    iget v3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 198
    if-eq v0, v3, :cond_e

    .line 200
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 202
    new-instance v3, Landroidx/constraintlayout/helper/widget/a;

    .line 204
    invoke-direct {v3, p0}, Landroidx/constraintlayout/helper/widget/a;-><init>(Landroidx/constraintlayout/helper/widget/Carousel;)V

    .line 207
    invoke-virtual {v0, v3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 210
    goto :goto_5

    .line 211
    :cond_e
    iget v3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 213
    if-ne v0, v3, :cond_f

    .line 215
    iput v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->E:I

    .line 217
    :cond_f
    :goto_5
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->v:I

    .line 219
    if-eq v0, v2, :cond_14

    .line 221
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->w:I

    .line 223
    if-ne v0, v2, :cond_10

    .line 225
    goto :goto_8

    .line 226
    :cond_10
    iget-boolean v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->u:Z

    .line 228
    if-eqz v0, :cond_11

    .line 230
    :goto_6
    return-void

    .line 231
    :cond_11
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 233
    invoke-interface {v0}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 236
    move-result v0

    .line 237
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 239
    const/4 v3, 0x1

    .line 240
    if-nez v2, :cond_12

    .line 242
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->v:I

    .line 244
    invoke-direct {p0, v2, v1}, Landroidx/constraintlayout/helper/widget/Carousel;->c0(IZ)Z

    .line 247
    goto :goto_7

    .line 248
    :cond_12
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->v:I

    .line 250
    invoke-direct {p0, v2, v3}, Landroidx/constraintlayout/helper/widget/Carousel;->c0(IZ)Z

    .line 253
    iget-object v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 255
    iget v4, p0, Landroidx/constraintlayout/helper/widget/Carousel;->v:I

    .line 257
    invoke-virtual {v2, v4}, Landroidx/constraintlayout/motion/widget/MotionLayout;->O1(I)V

    .line 260
    :goto_7
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 262
    sub-int/2addr v0, v3

    .line 263
    if-ne v2, v0, :cond_13

    .line 265
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->w:I

    .line 267
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/helper/widget/Carousel;->c0(IZ)Z

    .line 270
    return-void

    .line 271
    :cond_13
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->w:I

    .line 273
    invoke-direct {p0, v0, v3}, Landroidx/constraintlayout/helper/widget/Carousel;->c0(IZ)Z

    .line 276
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 278
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->w:I

    .line 280
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->O1(I)V

    .line 283
    :cond_14
    :goto_8
    return-void
.end method

.method private n0(ILandroid/view/View;I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->U0(I)Landroidx/constraintlayout/widget/e;

    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 14
    move-result v1

    .line 15
    invoke-virtual {p1, v1}, Landroidx/constraintlayout/widget/e;->k0(I)Landroidx/constraintlayout/widget/e$a;

    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_1

    .line 21
    return v0

    .line 22
    :cond_1
    iget-object p1, p1, Landroidx/constraintlayout/widget/e$a;->c:Landroidx/constraintlayout/widget/e$d;

    .line 24
    const/4 v0, 0x1

    .line 25
    iput v0, p1, Landroidx/constraintlayout/widget/e$d;->c:I

    .line 27
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 30
    return v0
.end method

.method private o0(Landroid/view/View;I)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->V0()[I

    .line 10
    move-result-object v0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    array-length v3, v0

    .line 13
    if-ge v1, v3, :cond_1

    .line 15
    aget v3, v0, v1

    .line 17
    invoke-direct {p0, v3, p1, p2}, Landroidx/constraintlayout/helper/widget/Carousel;->n0(ILandroid/view/View;I)Z

    .line 20
    move-result v3

    .line 21
    or-int/2addr v2, v3

    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return v2
.end method


# virtual methods
.method public d0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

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

.method public e0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 3
    return v0
.end method

.method public g0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->u:Z

    .line 3
    return v0
.end method

.method public h(Landroidx/constraintlayout/motion/widget/MotionLayout;IIF)V
    .locals 0

    .prologue
    .line 1
    iput p2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->G:I

    .line 3
    return-void
.end method

.method public h0(I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/helper/widget/Carousel;->d0()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 15
    move-result p1

    .line 16
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 18
    invoke-virtual {p0}, Landroidx/constraintlayout/helper/widget/Carousel;->i0()V

    .line 21
    return-void
.end method

.method public i0()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->p:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 11
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Carousel;->p:Ljava/util/ArrayList;

    .line 13
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Landroid/view/View;

    .line 19
    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 21
    invoke-interface {v4}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 24
    move-result v4

    .line 25
    if-nez v4, :cond_0

    .line 27
    iget v4, p0, Landroidx/constraintlayout/helper/widget/Carousel;->B:I

    .line 29
    invoke-direct {p0, v3, v4}, Landroidx/constraintlayout/helper/widget/Carousel;->o0(Landroid/view/View;I)Z

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    invoke-direct {p0, v3, v1}, Landroidx/constraintlayout/helper/widget/Carousel;->o0(Landroid/view/View;I)Z

    .line 36
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 41
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->z1()V

    .line 44
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Carousel;->m0()V

    .line 47
    return-void
.end method

.method public j0(Landroidx/constraintlayout/helper/widget/Carousel$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 3
    return-void
.end method

.method public k(Landroidx/constraintlayout/motion/widget/MotionLayout;I)V
    .locals 1

    .prologue
    .line 1
    iget p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 3
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->q:I

    .line 5
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->y:I

    .line 7
    if-ne p2, v0, :cond_0

    .line 9
    add-int/lit8 p1, p1, 0x1

    .line 11
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->x:I

    .line 16
    if-ne p2, v0, :cond_1

    .line 18
    add-int/lit8 p1, p1, -0x1

    .line 20
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 22
    :cond_1
    :goto_0
    iget-boolean p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->u:Z

    .line 24
    const/4 p2, 0x0

    .line 25
    if-eqz p1, :cond_3

    .line 27
    iget p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 29
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 31
    invoke-interface {v0}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 34
    move-result v0

    .line 35
    if-lt p1, v0, :cond_2

    .line 37
    iput p2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 39
    :cond_2
    iget p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 41
    if-gez p1, :cond_5

    .line 43
    iget-object p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 45
    invoke-interface {p1}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 48
    move-result p1

    .line 49
    add-int/lit8 p1, p1, -0x1

    .line 51
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    iget p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 56
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 58
    invoke-interface {v0}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 61
    move-result v0

    .line 62
    if-lt p1, v0, :cond_4

    .line 64
    iget-object p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->o:Landroidx/constraintlayout/helper/widget/Carousel$b;

    .line 66
    invoke-interface {p1}, Landroidx/constraintlayout/helper/widget/Carousel$b;->count()I

    .line 69
    move-result p1

    .line 70
    add-int/lit8 p1, p1, -0x1

    .line 72
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 74
    :cond_4
    iget p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 76
    if-gez p1, :cond_5

    .line 78
    iput p2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 80
    :cond_5
    :goto_1
    iget p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->q:I

    .line 82
    iget p2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 84
    if-eq p1, p2, :cond_6

    .line 86
    iget-object p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 88
    iget-object p2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->H:Ljava/lang/Runnable;

    .line 90
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 93
    :cond_6
    return-void
.end method

.method public k0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->u:Z

    .line 3
    return-void
.end method

.method public l0(II)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/helper/widget/Carousel;->d0()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 15
    move-result v0

    .line 16
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->E:I

    .line 18
    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    .line 21
    move-result p2

    .line 22
    iput p2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->F:I

    .line 24
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 26
    invoke-virtual {v0, p2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->R1(I)V

    .line 29
    iget p2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->r:I

    .line 31
    if-ge p1, p2, :cond_0

    .line 33
    iget-object p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 35
    iget p2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->x:I

    .line 37
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->F:I

    .line 39
    invoke-virtual {p1, p2, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->d2(II)V

    .line 42
    return-void

    .line 43
    :cond_0
    iget-object p1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 45
    iget p2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->y:I

    .line 47
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->F:I

    .line 49
    invoke-virtual {p1, p2, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->d2(II)V

    .line 52
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 5

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/constraintlayout/widget/ConstraintHelper;->onAttachedToWindow()V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 7
    move-result-object v0

    .line 8
    instance-of v0, v0, Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 10
    if-eqz v0, :cond_4

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 18
    iget-object v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->p:Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 23
    const/4 v1, 0x0

    .line 24
    :goto_0
    iget v2, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 26
    if-ge v1, v2, :cond_1

    .line 28
    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->a:[I

    .line 30
    aget v2, v2, v1

    .line 32
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->E(I)Landroid/view/View;

    .line 35
    move-result-object v3

    .line 36
    iget v4, p0, Landroidx/constraintlayout/helper/widget/Carousel;->t:I

    .line 38
    if-ne v4, v2, :cond_0

    .line 40
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->A:I

    .line 42
    :cond_0
    iget-object v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->p:Ljava/util/ArrayList;

    .line 44
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    add-int/lit8 v1, v1, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iput-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 52
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->C:I

    .line 54
    const/4 v2, 0x2

    .line 55
    if-ne v1, v2, :cond_3

    .line 57
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Carousel;->w:I

    .line 59
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->i1(I)Landroidx/constraintlayout/motion/widget/s$b;

    .line 62
    move-result-object v0

    .line 63
    const/4 v1, 0x5

    .line 64
    if-eqz v0, :cond_2

    .line 66
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/motion/widget/s$b;->T(I)V

    .line 69
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->s:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 71
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Carousel;->v:I

    .line 73
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->i1(I)Landroidx/constraintlayout/motion/widget/s$b;

    .line 76
    move-result-object v0

    .line 77
    if-eqz v0, :cond_3

    .line 79
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/motion/widget/s$b;->T(I)V

    .line 82
    :cond_3
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Carousel;->m0()V

    .line 85
    :cond_4
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 4
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel;->p:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 9
    return-void
.end method

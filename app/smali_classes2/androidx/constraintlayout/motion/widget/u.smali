.class Landroidx/constraintlayout/motion/widget/u;
.super Ljava/lang/Object;
.source "TouchResponse.java"


# static fields
.field private static final G:Ljava/lang/String;

.field private static final H:Z = false

.field private static final I:I = 0x3e8

.field private static final J:F = 1.0E-7f

.field private static final K:[[F

.field private static final L:[[F

.field private static final M:I = 0x0

.field private static final N:I = 0x1

.field private static final O:I = 0x2

.field private static final P:I = 0x3

.field private static final Q:I = 0x4

.field private static final R:I = 0x5

.field private static final S:I = 0x0

.field private static final T:I = 0x1

.field private static final U:I = 0x2

.field private static final V:I = 0x3

.field private static final W:I = 0x4

.field private static final X:I = 0x5

.field private static final Y:I = 0x6

.field static final Z:I = 0x1

.field static final a0:I = 0x2

.field static final b0:I = 0x4

.field public static final c0:I = 0x0

.field public static final d0:I = 0x1


# instance fields
.field private A:F

.field private B:F

.field private C:F

.field private D:F

.field private E:I

.field private F:I

.field private a:I

.field private b:I

.field private c:I

.field private d:I

.field private e:I

.field private f:I

.field private g:F

.field private h:F

.field i:F

.field j:F

.field private k:I

.field l:Z

.field private m:F

.field private n:F

.field private o:Z

.field private p:[F

.field private q:[I

.field private r:F

.field private s:F

.field private final t:Landroidx/constraintlayout/motion/widget/MotionLayout;

.field private u:F

.field private v:F

.field private w:Z

.field private x:F

.field private y:I

.field private z:F


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    const-string v0, "TouchResponse"

    sput-object v0, Landroidx/constraintlayout/motion/widget/u;->G:Ljava/lang/String;

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [F

    .line 4
    fill-array-data v1, :array_0

    .line 7
    new-array v2, v0, [F

    .line 9
    fill-array-data v2, :array_1

    .line 12
    new-array v3, v0, [F

    .line 14
    fill-array-data v3, :array_2

    .line 17
    new-array v4, v0, [F

    .line 19
    fill-array-data v4, :array_3

    .line 22
    new-array v5, v0, [F

    .line 24
    fill-array-data v5, :array_4

    .line 27
    new-array v6, v0, [F

    .line 29
    fill-array-data v6, :array_5

    .line 32
    new-array v7, v0, [F

    .line 34
    fill-array-data v7, :array_6

    .line 37
    filled-new-array/range {v1 .. v7}, [[F

    .line 40
    move-result-object v1

    .line 41
    sput-object v1, Landroidx/constraintlayout/motion/widget/u;->K:[[F

    .line 43
    new-array v2, v0, [F

    .line 45
    fill-array-data v2, :array_7

    .line 48
    new-array v3, v0, [F

    .line 50
    fill-array-data v3, :array_8

    .line 53
    new-array v4, v0, [F

    .line 55
    fill-array-data v4, :array_9

    .line 58
    new-array v5, v0, [F

    .line 60
    fill-array-data v5, :array_a

    .line 63
    new-array v6, v0, [F

    .line 65
    fill-array-data v6, :array_b

    .line 68
    new-array v7, v0, [F

    .line 70
    fill-array-data v7, :array_c

    .line 73
    filled-new-array/range {v2 .. v7}, [[F

    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Landroidx/constraintlayout/motion/widget/u;->L:[[F

    .line 79
    return-void

    .line 4
    nop

    :array_0
    .array-data 4
        0x3f000000    # 0.5f
        0x0
    .end array-data

    .line 9
    :array_1
    .array-data 4
        0x0
        0x3f000000    # 0.5f
    .end array-data

    .line 14
    :array_2
    .array-data 4
        0x3f800000    # 1.0f
        0x3f000000    # 0.5f
    .end array-data

    .line 19
    :array_3
    .array-data 4
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data

    .line 24
    :array_4
    .array-data 4
        0x3f000000    # 0.5f
        0x3f000000    # 0.5f
    .end array-data

    .line 29
    :array_5
    .array-data 4
        0x0
        0x3f000000    # 0.5f
    .end array-data

    .line 34
    :array_6
    .array-data 4
        0x3f800000    # 1.0f
        0x3f000000    # 0.5f
    .end array-data

    .line 45
    :array_7
    .array-data 4
        0x0
        -0x40800000    # -1.0f
    .end array-data

    .line 50
    :array_8
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 55
    :array_9
    .array-data 4
        -0x40800000    # -1.0f
        0x0
    .end array-data

    .line 60
    :array_a
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data

    .line 65
    :array_b
    .array-data 4
        -0x40800000    # -1.0f
        0x0
    .end array-data

    .line 70
    :array_c
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method constructor <init>(Landroid/content/Context;Landroidx/constraintlayout/motion/widget/MotionLayout;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->a:I

    .line 3
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->b:I

    .line 4
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->c:I

    const/4 v1, -0x1

    .line 5
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 6
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->e:I

    .line 7
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->f:I

    const/high16 v2, 0x3f000000    # 0.5f

    .line 8
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 9
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 10
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->i:F

    .line 11
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->j:F

    .line 12
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->k:I

    .line 13
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/u;->l:Z

    const/4 v1, 0x0

    .line 14
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    const/high16 v1, 0x3f800000    # 1.0f

    .line 15
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 16
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    const/4 v2, 0x2

    .line 17
    new-array v3, v2, [F

    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 18
    new-array v2, v2, [I

    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    const/high16 v2, 0x40800000    # 4.0f

    .line 19
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->u:F

    const v2, 0x3f99999a    # 1.2f

    .line 20
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->v:F

    const/4 v2, 0x1

    .line 21
    iput-boolean v2, p0, Landroidx/constraintlayout/motion/widget/u;->w:Z

    .line 22
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->x:F

    .line 23
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->y:I

    const/high16 v2, 0x41200000    # 10.0f

    .line 24
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->z:F

    .line 25
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->A:F

    .line 26
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->B:F

    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 27
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->C:F

    .line 28
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->D:F

    .line 29
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->E:I

    .line 30
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->F:I

    .line 31
    iput-object p2, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 32
    invoke-static {p3}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/motion/widget/u;->c(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method constructor <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/motion/widget/t;)V
    .locals 5

    .prologue
    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 34
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->a:I

    .line 35
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->b:I

    .line 36
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->c:I

    const/4 v1, -0x1

    .line 37
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 38
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->e:I

    .line 39
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->f:I

    const/high16 v2, 0x3f000000    # 0.5f

    .line 40
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 41
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 42
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->i:F

    .line 43
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->j:F

    .line 44
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->k:I

    .line 45
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/u;->l:Z

    const/4 v2, 0x0

    .line 46
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    const/high16 v2, 0x3f800000    # 1.0f

    .line 47
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 48
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    const/4 v3, 0x2

    .line 49
    new-array v4, v3, [F

    iput-object v4, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 50
    new-array v3, v3, [I

    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    const/high16 v3, 0x40800000    # 4.0f

    .line 51
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->u:F

    const v3, 0x3f99999a    # 1.2f

    .line 52
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->v:F

    const/4 v3, 0x1

    .line 53
    iput-boolean v3, p0, Landroidx/constraintlayout/motion/widget/u;->w:Z

    .line 54
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->x:F

    .line 55
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->y:I

    const/high16 v4, 0x41200000    # 10.0f

    .line 56
    iput v4, p0, Landroidx/constraintlayout/motion/widget/u;->z:F

    .line 57
    iput v4, p0, Landroidx/constraintlayout/motion/widget/u;->A:F

    .line 58
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->B:F

    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 59
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->C:F

    .line 60
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->D:F

    .line 61
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->E:I

    .line 62
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->F:I

    .line 63
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 64
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->q()I

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 65
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->r()I

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->a:I

    if-eq p1, v1, :cond_0

    .line 66
    sget-object v1, Landroidx/constraintlayout/motion/widget/u;->K:[[F

    aget-object p1, v1, p1

    aget v1, p1, v0

    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 67
    aget p1, p1, v3

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 68
    :cond_0
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->b()I

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->b:I

    .line 69
    sget-object v1, Landroidx/constraintlayout/motion/widget/u;->L:[[F

    array-length v4, v1

    if-ge p1, v4, :cond_1

    .line 70
    aget-object p1, v1, p1

    aget v0, p1, v0

    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 71
    aget p1, p1, v3

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    goto :goto_0

    .line 72
    :cond_1
    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    iput v2, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 73
    iput-boolean v3, p0, Landroidx/constraintlayout/motion/widget/u;->l:Z

    .line 74
    :goto_0
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->g()F

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->u:F

    .line 75
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->f()F

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->v:F

    .line 76
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->h()Z

    move-result p1

    iput-boolean p1, p0, Landroidx/constraintlayout/motion/widget/u;->w:Z

    .line 77
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->c()F

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->x:F

    .line 78
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->d()F

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->z:F

    .line 79
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->s()I

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->e:I

    .line 80
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->j()I

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 81
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->i()I

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->y:I

    .line 82
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->e()I

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->f:I

    .line 83
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->k()I

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->k:I

    .line 84
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->l()I

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->E:I

    .line 85
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->m()F

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->A:F

    .line 86
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->n()F

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->B:F

    .line 87
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->o()F

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->C:F

    .line 88
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->p()F

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->D:F

    .line 89
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/t;->a()I

    move-result p1

    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->F:I

    return-void
.end method

.method private b(Landroid/content/res/TypedArray;)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, v0, :cond_14

    .line 9
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 12
    move-result v3

    .line 13
    sget v4, Landroidx/constraintlayout/widget/h$c;->oe:I

    .line 15
    if-ne v3, v4, :cond_0

    .line 17
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 19
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 22
    move-result v3

    .line 23
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 25
    goto/16 :goto_1

    .line 27
    :cond_0
    sget v4, Landroidx/constraintlayout/widget/h$c;->pe:I

    .line 29
    const/4 v5, 0x1

    .line 30
    if-ne v3, v4, :cond_1

    .line 32
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->a:I

    .line 34
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 37
    move-result v3

    .line 38
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->a:I

    .line 40
    sget-object v4, Landroidx/constraintlayout/motion/widget/u;->K:[[F

    .line 42
    aget-object v3, v4, v3

    .line 44
    aget v4, v3, v1

    .line 46
    iput v4, p0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 48
    aget v3, v3, v5

    .line 50
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 52
    goto/16 :goto_1

    .line 54
    :cond_1
    sget v4, Landroidx/constraintlayout/widget/h$c;->Zd:I

    .line 56
    if-ne v3, v4, :cond_3

    .line 58
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->b:I

    .line 60
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 63
    move-result v3

    .line 64
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->b:I

    .line 66
    sget-object v4, Landroidx/constraintlayout/motion/widget/u;->L:[[F

    .line 68
    array-length v6, v4

    .line 69
    if-ge v3, v6, :cond_2

    .line 71
    aget-object v3, v4, v3

    .line 73
    aget v4, v3, v1

    .line 75
    iput v4, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 77
    aget v3, v3, v5

    .line 79
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 81
    goto/16 :goto_1

    .line 83
    :cond_2
    const/high16 v3, 0x7fc00000    # Float.NaN

    .line 85
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 87
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 89
    iput-boolean v5, p0, Landroidx/constraintlayout/motion/widget/u;->l:Z

    .line 91
    goto/16 :goto_1

    .line 93
    :cond_3
    sget v4, Landroidx/constraintlayout/widget/h$c;->ee:I

    .line 95
    if-ne v3, v4, :cond_4

    .line 97
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->u:F

    .line 99
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 102
    move-result v3

    .line 103
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->u:F

    .line 105
    goto/16 :goto_1

    .line 107
    :cond_4
    sget v4, Landroidx/constraintlayout/widget/h$c;->de:I

    .line 109
    if-ne v3, v4, :cond_5

    .line 111
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->v:F

    .line 113
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 116
    move-result v3

    .line 117
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->v:F

    .line 119
    goto/16 :goto_1

    .line 121
    :cond_5
    sget v4, Landroidx/constraintlayout/widget/h$c;->fe:I

    .line 123
    if-ne v3, v4, :cond_6

    .line 125
    iget-boolean v4, p0, Landroidx/constraintlayout/motion/widget/u;->w:Z

    .line 127
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 130
    move-result v3

    .line 131
    iput-boolean v3, p0, Landroidx/constraintlayout/motion/widget/u;->w:Z

    .line 133
    goto/16 :goto_1

    .line 135
    :cond_6
    sget v4, Landroidx/constraintlayout/widget/h$c;->ae:I

    .line 137
    if-ne v3, v4, :cond_7

    .line 139
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->x:F

    .line 141
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 144
    move-result v3

    .line 145
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->x:F

    .line 147
    goto/16 :goto_1

    .line 149
    :cond_7
    sget v4, Landroidx/constraintlayout/widget/h$c;->be:I

    .line 151
    if-ne v3, v4, :cond_8

    .line 153
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->z:F

    .line 155
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 158
    move-result v3

    .line 159
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->z:F

    .line 161
    goto/16 :goto_1

    .line 163
    :cond_8
    sget v4, Landroidx/constraintlayout/widget/h$c;->qe:I

    .line 165
    if-ne v3, v4, :cond_9

    .line 167
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->e:I

    .line 169
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 172
    move-result v3

    .line 173
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->e:I

    .line 175
    goto/16 :goto_1

    .line 177
    :cond_9
    sget v4, Landroidx/constraintlayout/widget/h$c;->he:I

    .line 179
    if-ne v3, v4, :cond_a

    .line 181
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 183
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 186
    move-result v3

    .line 187
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 189
    goto/16 :goto_1

    .line 191
    :cond_a
    sget v4, Landroidx/constraintlayout/widget/h$c;->ge:I

    .line 193
    if-ne v3, v4, :cond_b

    .line 195
    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 198
    move-result v3

    .line 199
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->y:I

    .line 201
    goto :goto_1

    .line 202
    :cond_b
    sget v4, Landroidx/constraintlayout/widget/h$c;->ce:I

    .line 204
    if-ne v3, v4, :cond_c

    .line 206
    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 209
    move-result v3

    .line 210
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->f:I

    .line 212
    goto :goto_1

    .line 213
    :cond_c
    sget v4, Landroidx/constraintlayout/widget/h$c;->ie:I

    .line 215
    if-ne v3, v4, :cond_d

    .line 217
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->k:I

    .line 219
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 222
    move-result v3

    .line 223
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->k:I

    .line 225
    goto :goto_1

    .line 226
    :cond_d
    sget v4, Landroidx/constraintlayout/widget/h$c;->ke:I

    .line 228
    if-ne v3, v4, :cond_e

    .line 230
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->A:F

    .line 232
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 235
    move-result v3

    .line 236
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->A:F

    .line 238
    goto :goto_1

    .line 239
    :cond_e
    sget v4, Landroidx/constraintlayout/widget/h$c;->le:I

    .line 241
    if-ne v3, v4, :cond_f

    .line 243
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->B:F

    .line 245
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 248
    move-result v3

    .line 249
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->B:F

    .line 251
    goto :goto_1

    .line 252
    :cond_f
    sget v4, Landroidx/constraintlayout/widget/h$c;->me:I

    .line 254
    if-ne v3, v4, :cond_10

    .line 256
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->C:F

    .line 258
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 261
    move-result v3

    .line 262
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->C:F

    .line 264
    goto :goto_1

    .line 265
    :cond_10
    sget v4, Landroidx/constraintlayout/widget/h$c;->ne:I

    .line 267
    if-ne v3, v4, :cond_11

    .line 269
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->D:F

    .line 271
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 274
    move-result v3

    .line 275
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->D:F

    .line 277
    goto :goto_1

    .line 278
    :cond_11
    sget v4, Landroidx/constraintlayout/widget/h$c;->je:I

    .line 280
    if-ne v3, v4, :cond_12

    .line 282
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->E:I

    .line 284
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 287
    move-result v3

    .line 288
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->E:I

    .line 290
    goto :goto_1

    .line 291
    :cond_12
    sget v4, Landroidx/constraintlayout/widget/h$c;->Yd:I

    .line 293
    if-ne v3, v4, :cond_13

    .line 295
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->F:I

    .line 297
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 300
    move-result v3

    .line 301
    iput v3, p0, Landroidx/constraintlayout/motion/widget/u;->F:I

    .line 303
    :cond_13
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 305
    goto/16 :goto_0

    .line 307
    :cond_14
    return-void
.end method

.method private c(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/widget/h$c;->Xd:[I

    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/u;->b(Landroid/content/res/TypedArray;)V

    .line 10
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 13
    return-void
.end method


# virtual methods
.method A(FF)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->r:F

    .line 3
    iput p2, p0, Landroidx/constraintlayout/motion/widget/u;->s:F

    .line 5
    return-void
.end method

.method public B(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->v:F

    .line 3
    return-void
.end method

.method public C(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->u:F

    .line 3
    return-void
.end method

.method public D(Z)V
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x6

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x4

    .line 4
    const/4 v3, 0x1

    .line 5
    const/4 v4, 0x2

    .line 6
    const/4 v5, 0x5

    .line 7
    if-eqz p1, :cond_0

    .line 9
    sget-object p1, Landroidx/constraintlayout/motion/widget/u;->L:[[F

    .line 11
    aget-object v1, p1, v1

    .line 13
    aput-object v1, p1, v2

    .line 15
    aget-object v1, p1, v4

    .line 17
    aput-object v1, p1, v5

    .line 19
    sget-object p1, Landroidx/constraintlayout/motion/widget/u;->K:[[F

    .line 21
    aget-object v1, p1, v4

    .line 23
    aput-object v1, p1, v5

    .line 25
    aget-object v1, p1, v3

    .line 27
    aput-object v1, p1, v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget-object p1, Landroidx/constraintlayout/motion/widget/u;->L:[[F

    .line 32
    aget-object v6, p1, v4

    .line 34
    aput-object v6, p1, v2

    .line 36
    aget-object v1, p1, v1

    .line 38
    aput-object v1, p1, v5

    .line 40
    sget-object p1, Landroidx/constraintlayout/motion/widget/u;->K:[[F

    .line 42
    aget-object v1, p1, v3

    .line 44
    aput-object v1, p1, v5

    .line 46
    aget-object v1, p1, v4

    .line 48
    aput-object v1, p1, v0

    .line 50
    :goto_0
    sget-object p1, Landroidx/constraintlayout/motion/widget/u;->K:[[F

    .line 52
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->a:I

    .line 54
    aget-object p1, p1, v0

    .line 56
    const/4 v0, 0x0

    .line 57
    aget v1, p1, v0

    .line 59
    iput v1, p0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 61
    aget p1, p1, v3

    .line 63
    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 65
    iget p1, p0, Landroidx/constraintlayout/motion/widget/u;->b:I

    .line 67
    sget-object v1, Landroidx/constraintlayout/motion/widget/u;->L:[[F

    .line 69
    array-length v2, v1

    .line 70
    if-lt p1, v2, :cond_1

    .line 72
    return-void

    .line 73
    :cond_1
    aget-object p1, v1, p1

    .line 75
    aget v0, p1, v0

    .line 77
    iput v0, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 79
    aget p1, p1, v3

    .line 81
    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 83
    return-void
.end method

.method public E(FF)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 3
    iput p2, p0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 5
    return-void
.end method

.method public F(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 3
    return-void
.end method

.method G(FF)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->r:F

    .line 3
    iput p2, p0, Landroidx/constraintlayout/motion/widget/u;->s:F

    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 8
    return-void
.end method

.method H()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 8
    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 14
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    move-result-object v1

    .line 20
    iget v2, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 22
    invoke-static {v1, v2}, Landroidx/constraintlayout/motion/widget/c;->i(Landroid/content/Context;I)Ljava/lang/String;

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :cond_1
    :goto_0
    instance-of v1, v0, Landroidx/core/widget/NestedScrollView;

    .line 29
    if-eqz v1, :cond_2

    .line 31
    check-cast v0, Landroidx/core/widget/NestedScrollView;

    .line 33
    new-instance v1, Landroidx/constraintlayout/motion/widget/u$a;

    .line 35
    invoke-direct {v1, p0}, Landroidx/constraintlayout/motion/widget/u$a;-><init>(Landroidx/constraintlayout/motion/widget/u;)V

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 41
    new-instance v1, Landroidx/constraintlayout/motion/widget/u$b;

    .line 43
    invoke-direct {v1, p0}, Landroidx/constraintlayout/motion/widget/u$b;-><init>(Landroidx/constraintlayout/motion/widget/u;)V

    .line 46
    invoke-virtual {v0, v1}, Landroidx/core/widget/NestedScrollView;->d0(Landroidx/core/widget/NestedScrollView$e;)V

    .line 49
    :cond_2
    return-void
.end method

.method a(FF)F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 3
    mul-float/2addr p1, v0

    .line 4
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 6
    mul-float/2addr p2, v0

    .line 7
    add-float/2addr p2, p1

    .line 8
    return p2
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->F:I

    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->y:I

    .line 3
    return v0
.end method

.method g(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->f:I

    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    return-object v2

    .line 8
    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_1

    .line 14
    return-object v2

    .line 15
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 18
    move-result v0

    .line 19
    int-to-float v0, v0

    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 23
    move-result v1

    .line 24
    int-to-float v1, v1

    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 28
    move-result v2

    .line 29
    int-to-float v2, v2

    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 33
    move-result p1

    .line 34
    int-to-float p1, p1

    .line 35
    invoke-virtual {p2, v0, v1, v2, p1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 38
    return-object p2
.end method

.method h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->f:I

    .line 3
    return v0
.end method

.method i()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->v:F

    .line 3
    return v0
.end method

.method public j()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->u:F

    .line 3
    return v0
.end method

.method k()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/motion/widget/u;->w:Z

    .line 3
    return v0
.end method

.method l(FF)F
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 6
    move-result v3

    .line 7
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 9
    iget v2, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 11
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 13
    iget v5, p0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 15
    iget-object v6, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 17
    invoke-virtual/range {v1 .. v6}, Landroidx/constraintlayout/motion/widget/MotionLayout;->T0(IFFF[F)V

    .line 20
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 22
    const/4 v1, 0x0

    .line 23
    cmpl-float v2, v0, v1

    .line 25
    const v3, 0x33d6bf95    # 1.0E-7f

    .line 28
    if-eqz v2, :cond_1

    .line 30
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 32
    const/4 v2, 0x0

    .line 33
    aget v4, p2, v2

    .line 35
    cmpl-float v1, v4, v1

    .line 37
    if-nez v1, :cond_0

    .line 39
    aput v3, p2, v2

    .line 41
    :cond_0
    mul-float/2addr p1, v0

    .line 42
    aget p2, p2, v2

    .line 44
    div-float/2addr p1, p2

    .line 45
    return p1

    .line 46
    :cond_1
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 48
    const/4 v0, 0x1

    .line 49
    aget v2, p1, v0

    .line 51
    cmpl-float v1, v2, v1

    .line 53
    if-nez v1, :cond_2

    .line 55
    aput v3, p1, v0

    .line 57
    :cond_2
    iget v1, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 59
    mul-float/2addr p2, v1

    .line 60
    aget p1, p1, v0

    .line 62
    div-float/2addr p2, p1

    .line 63
    return p2
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->E:I

    .line 3
    return v0
.end method

.method public n()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->A:F

    .line 3
    return v0
.end method

.method public o()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->B:F

    .line 3
    return v0
.end method

.method public p()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->C:F

    .line 3
    return v0
.end method

.method public q()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->D:F

    .line 3
    return v0
.end method

.method r(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->e:I

    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    return-object v2

    .line 8
    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_1

    .line 14
    return-object v2

    .line 15
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 18
    move-result v0

    .line 19
    int-to-float v0, v0

    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 23
    move-result v1

    .line 24
    int-to-float v1, v1

    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 28
    move-result v2

    .line 29
    int-to-float v2, v2

    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 33
    move-result p1

    .line 34
    int-to-float p1, p1

    .line 35
    invoke-virtual {p2, v0, v1, v2, p1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 38
    return-object p2
.end method

.method s()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->e:I

    .line 3
    return v0
.end method

.method t()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 3
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-string v0, "rotation"

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    iget v1, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 22
    const-string v1, " , "

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    iget v1, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.method u(Landroid/view/MotionEvent;Landroidx/constraintlayout/motion/widget/MotionLayout$h;ILandroidx/constraintlayout/motion/widget/s;)V
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    iget-boolean v2, v0, Landroidx/constraintlayout/motion/widget/u;->l:Z

    .line 7
    if-eqz v2, :cond_0

    .line 9
    invoke-virtual/range {p0 .. p4}, Landroidx/constraintlayout/motion/widget/u;->v(Landroid/view/MotionEvent;Landroidx/constraintlayout/motion/widget/MotionLayout$h;ILandroidx/constraintlayout/motion/widget/s;)V

    .line 12
    return-void

    .line 13
    :cond_0
    move-object/from16 v2, p1

    .line 15
    invoke-interface {v1, v2}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->c(Landroid/view/MotionEvent;)V

    .line 18
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getAction()I

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_1b

    .line 24
    const/16 v5, 0x3e8

    .line 26
    const/4 v6, 0x7

    .line 27
    const/4 v7, 0x6

    .line 28
    const/4 v8, -0x1

    .line 29
    const/high16 v9, 0x3f800000    # 1.0f

    .line 31
    const/4 v10, 0x1

    .line 32
    const/4 v11, 0x0

    .line 33
    if-eq v3, v10, :cond_e

    .line 35
    const/4 v12, 0x2

    .line 36
    if-eq v3, v12, :cond_1

    .line 38
    goto/16 :goto_9

    .line 40
    :cond_1
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    .line 43
    move-result v3

    .line 44
    iget v12, v0, Landroidx/constraintlayout/motion/widget/u;->s:F

    .line 46
    sub-float/2addr v3, v12

    .line 47
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    .line 50
    move-result v12

    .line 51
    iget v13, v0, Landroidx/constraintlayout/motion/widget/u;->r:F

    .line 53
    sub-float/2addr v12, v13

    .line 54
    iget v13, v0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 56
    mul-float/2addr v13, v12

    .line 57
    iget v14, v0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 59
    mul-float/2addr v14, v3

    .line 60
    add-float/2addr v14, v13

    .line 61
    invoke-static {v14}, Ljava/lang/Math;->abs(F)F

    .line 64
    move-result v13

    .line 65
    iget v14, v0, Landroidx/constraintlayout/motion/widget/u;->z:F

    .line 67
    cmpl-float v13, v13, v14

    .line 69
    if-gtz v13, :cond_2

    .line 71
    iget-boolean v13, v0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 73
    if-eqz v13, :cond_19

    .line 75
    :cond_2
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 77
    invoke-virtual {v13}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 80
    move-result v13

    .line 81
    iget-boolean v14, v0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 83
    if-nez v14, :cond_3

    .line 85
    iput-boolean v10, v0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 87
    iget-object v14, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 89
    invoke-virtual {v14, v13}, Landroidx/constraintlayout/motion/widget/MotionLayout;->J1(F)V

    .line 92
    :cond_3
    iget v15, v0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 94
    if-eq v15, v8, :cond_4

    .line 96
    iget-object v14, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 98
    iget v8, v0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 100
    move/from16 p3, v10

    .line 102
    iget v10, v0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 104
    const/16 p4, 0x0

    .line 106
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 108
    move-object/from16 v19, v4

    .line 110
    move/from16 v17, v8

    .line 112
    move/from16 v18, v10

    .line 114
    move/from16 v16, v13

    .line 116
    invoke-virtual/range {v14 .. v19}, Landroidx/constraintlayout/motion/widget/MotionLayout;->T0(IFFF[F)V

    .line 119
    goto :goto_0

    .line 120
    :cond_4
    move/from16 p3, v10

    .line 122
    move/from16 v16, v13

    .line 124
    const/16 p4, 0x0

    .line 126
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 128
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 131
    move-result v4

    .line 132
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 134
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 137
    move-result v8

    .line 138
    invoke-static {v4, v8}, Ljava/lang/Math;->min(II)I

    .line 141
    move-result v4

    .line 142
    int-to-float v4, v4

    .line 143
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 145
    iget v10, v0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 147
    mul-float/2addr v10, v4

    .line 148
    aput v10, v8, p3

    .line 150
    iget v10, v0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 152
    mul-float/2addr v4, v10

    .line 153
    aput v4, v8, p4

    .line 155
    :goto_0
    iget v4, v0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 157
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 159
    aget v10, v8, p4

    .line 161
    mul-float/2addr v4, v10

    .line 162
    iget v10, v0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 164
    aget v8, v8, p3

    .line 166
    mul-float/2addr v10, v8

    .line 167
    add-float/2addr v10, v4

    .line 168
    iget v4, v0, Landroidx/constraintlayout/motion/widget/u;->x:F

    .line 170
    mul-float/2addr v10, v4

    .line 171
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 174
    move-result v4

    .line 175
    float-to-double v13, v4

    .line 176
    const-wide v17, 0x3f847ae147ae147bL    # 0.01

    .line 181
    cmpg-double v4, v13, v17

    .line 183
    const v8, 0x3c23d70a    # 0.01f

    .line 186
    if-gez v4, :cond_5

    .line 188
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 190
    aput v8, v4, p4

    .line 192
    aput v8, v4, p3

    .line 194
    :cond_5
    iget v4, v0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 196
    cmpl-float v4, v4, v11

    .line 198
    if-eqz v4, :cond_6

    .line 200
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 202
    aget v3, v3, p4

    .line 204
    div-float/2addr v12, v3

    .line 205
    goto :goto_1

    .line 206
    :cond_6
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 208
    aget v4, v4, p3

    .line 210
    div-float v12, v3, v4

    .line 212
    :goto_1
    add-float v13, v16, v12

    .line 214
    invoke-static {v13, v9}, Ljava/lang/Math;->min(FF)F

    .line 217
    move-result v3

    .line 218
    invoke-static {v3, v11}, Ljava/lang/Math;->max(FF)F

    .line 221
    move-result v3

    .line 222
    iget v4, v0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 224
    if-ne v4, v7, :cond_7

    .line 226
    invoke-static {v3, v8}, Ljava/lang/Math;->max(FF)F

    .line 229
    move-result v3

    .line 230
    :cond_7
    iget v4, v0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 232
    if-ne v4, v6, :cond_8

    .line 234
    const v4, 0x3f7d70a4    # 0.99f

    .line 237
    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    .line 240
    move-result v3

    .line 241
    :cond_8
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 243
    invoke-virtual {v4}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 246
    move-result v4

    .line 247
    cmpl-float v6, v3, v4

    .line 249
    if-eqz v6, :cond_d

    .line 251
    cmpl-float v6, v4, v11

    .line 253
    if-eqz v6, :cond_9

    .line 255
    cmpl-float v4, v4, v9

    .line 257
    if-nez v4, :cond_b

    .line 259
    :cond_9
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 261
    if-nez v6, :cond_a

    .line 263
    move/from16 v6, p3

    .line 265
    goto :goto_2

    .line 266
    :cond_a
    move/from16 v6, p4

    .line 268
    :goto_2
    invoke-virtual {v4, v6}, Landroidx/constraintlayout/motion/widget/MotionLayout;->M0(Z)V

    .line 271
    :cond_b
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 273
    invoke-virtual {v4, v3}, Landroidx/constraintlayout/motion/widget/MotionLayout;->J1(F)V

    .line 276
    invoke-interface {v1, v5}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->f(I)V

    .line 279
    invoke-interface {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->g()F

    .line 282
    move-result v3

    .line 283
    invoke-interface {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->d()F

    .line 286
    move-result v1

    .line 287
    iget v4, v0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 289
    cmpl-float v4, v4, v11

    .line 291
    if-eqz v4, :cond_c

    .line 293
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 295
    aget v1, v1, p4

    .line 297
    div-float/2addr v3, v1

    .line 298
    goto :goto_3

    .line 299
    :cond_c
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 301
    aget v3, v3, p3

    .line 303
    div-float v3, v1, v3

    .line 305
    :goto_3
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 307
    iput v3, v1, Landroidx/constraintlayout/motion/widget/MotionLayout;->M:F

    .line 309
    goto :goto_4

    .line 310
    :cond_d
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 312
    iput v11, v1, Landroidx/constraintlayout/motion/widget/MotionLayout;->M:F

    .line 314
    :goto_4
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    .line 317
    move-result v1

    .line 318
    iput v1, v0, Landroidx/constraintlayout/motion/widget/u;->r:F

    .line 320
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    .line 323
    move-result v1

    .line 324
    iput v1, v0, Landroidx/constraintlayout/motion/widget/u;->s:F

    .line 326
    return-void

    .line 327
    :cond_e
    move/from16 p3, v10

    .line 329
    const/4 v2, 0x0

    .line 330
    iput-boolean v2, v0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 332
    invoke-interface {v1, v5}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->f(I)V

    .line 335
    invoke-interface {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->g()F

    .line 338
    move-result v2

    .line 339
    invoke-interface {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->d()F

    .line 342
    move-result v1

    .line 343
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 345
    invoke-virtual {v3}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 348
    move-result v14

    .line 349
    iget v13, v0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 351
    if-eq v13, v8, :cond_f

    .line 353
    iget-object v12, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 355
    iget v15, v0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 357
    iget v3, v0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 359
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 361
    move/from16 v16, v3

    .line 363
    move-object/from16 v17, v4

    .line 365
    invoke-virtual/range {v12 .. v17}, Landroidx/constraintlayout/motion/widget/MotionLayout;->T0(IFFF[F)V

    .line 368
    const/4 v5, 0x0

    .line 369
    goto :goto_5

    .line 370
    :cond_f
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 372
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 375
    move-result v3

    .line 376
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 378
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 381
    move-result v4

    .line 382
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 385
    move-result v3

    .line 386
    int-to-float v3, v3

    .line 387
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 389
    iget v5, v0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 391
    mul-float/2addr v5, v3

    .line 392
    aput v5, v4, p3

    .line 394
    iget v5, v0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 396
    mul-float/2addr v3, v5

    .line 397
    const/4 v5, 0x0

    .line 398
    aput v3, v4, v5

    .line 400
    :goto_5
    iget v3, v0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 402
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 404
    aget v5, v4, v5

    .line 406
    aget v4, v4, p3

    .line 408
    cmpl-float v3, v3, v11

    .line 410
    if-eqz v3, :cond_10

    .line 412
    div-float/2addr v2, v5

    .line 413
    goto :goto_6

    .line 414
    :cond_10
    div-float v2, v1, v4

    .line 416
    :goto_6
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 419
    move-result v1

    .line 420
    if-nez v1, :cond_11

    .line 422
    const/high16 v1, 0x40400000    # 3.0f

    .line 424
    div-float v1, v2, v1

    .line 426
    add-float/2addr v1, v14

    .line 427
    goto :goto_7

    .line 428
    :cond_11
    move v1, v14

    .line 429
    :goto_7
    cmpl-float v3, v1, v11

    .line 431
    if-eqz v3, :cond_18

    .line 433
    cmpl-float v3, v1, v9

    .line 435
    if-eqz v3, :cond_18

    .line 437
    iget v3, v0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 439
    const/4 v4, 0x3

    .line 440
    if-eq v3, v4, :cond_18

    .line 442
    float-to-double v4, v1

    .line 443
    const-wide/high16 v12, 0x3fe0000000000000L    # 0.5

    .line 445
    cmpg-double v1, v4, v12

    .line 447
    if-gez v1, :cond_12

    .line 449
    move v1, v11

    .line 450
    goto :goto_8

    .line 451
    :cond_12
    move v1, v9

    .line 452
    :goto_8
    if-ne v3, v7, :cond_14

    .line 454
    add-float v1, v14, v2

    .line 456
    cmpg-float v1, v1, v11

    .line 458
    if-gez v1, :cond_13

    .line 460
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 463
    move-result v2

    .line 464
    :cond_13
    move v1, v9

    .line 465
    :cond_14
    iget v3, v0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 467
    if-ne v3, v6, :cond_16

    .line 469
    add-float v1, v14, v2

    .line 471
    cmpl-float v1, v1, v9

    .line 473
    if-lez v1, :cond_15

    .line 475
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 478
    move-result v1

    .line 479
    neg-float v2, v1

    .line 480
    :cond_15
    move v1, v11

    .line 481
    :cond_16
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 483
    iget v4, v0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 485
    invoke-virtual {v3, v4, v1, v2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->W1(IFF)V

    .line 488
    cmpl-float v1, v11, v14

    .line 490
    if-gez v1, :cond_17

    .line 492
    cmpg-float v1, v9, v14

    .line 494
    if-gtz v1, :cond_19

    .line 496
    :cond_17
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 498
    sget-object v2, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->FINISHED:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 500
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 503
    return-void

    .line 504
    :cond_18
    cmpl-float v2, v11, v1

    .line 506
    if-gez v2, :cond_1a

    .line 508
    cmpg-float v1, v9, v1

    .line 510
    if-gtz v1, :cond_19

    .line 512
    goto :goto_a

    .line 513
    :cond_19
    :goto_9
    return-void

    .line 514
    :cond_1a
    :goto_a
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 516
    sget-object v2, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->FINISHED:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 518
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 521
    return-void

    .line 522
    :cond_1b
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    .line 525
    move-result v1

    .line 526
    iput v1, v0, Landroidx/constraintlayout/motion/widget/u;->r:F

    .line 528
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    .line 531
    move-result v1

    .line 532
    iput v1, v0, Landroidx/constraintlayout/motion/widget/u;->s:F

    .line 534
    const/4 v2, 0x0

    .line 535
    iput-boolean v2, v0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 537
    return-void
.end method

.method v(Landroid/view/MotionEvent;Landroidx/constraintlayout/motion/widget/MotionLayout$h;ILandroidx/constraintlayout/motion/widget/s;)V
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object/from16 v2, p1

    .line 7
    invoke-interface {v1, v2}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->c(Landroid/view/MotionEvent;)V

    .line 10
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getAction()I

    .line 13
    move-result v3

    .line 14
    const/4 v4, 0x0

    .line 15
    if-eqz v3, :cond_1b

    .line 17
    const/4 v6, -0x1

    .line 18
    const/high16 v7, 0x3f800000    # 1.0f

    .line 20
    const/high16 v9, 0x40000000    # 2.0f

    .line 22
    const/4 v10, 0x1

    .line 23
    if-eq v3, v10, :cond_d

    .line 25
    const/4 v11, 0x2

    .line 26
    if-eq v3, v11, :cond_0

    .line 28
    goto/16 :goto_b

    .line 30
    :cond_0
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    .line 33
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    .line 36
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 38
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 41
    move-result v3

    .line 42
    int-to-float v3, v3

    .line 43
    div-float/2addr v3, v9

    .line 44
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 46
    invoke-virtual {v11}, Landroid/view/View;->getHeight()I

    .line 49
    move-result v11

    .line 50
    int-to-float v11, v11

    .line 51
    div-float/2addr v11, v9

    .line 52
    iget v12, v0, Landroidx/constraintlayout/motion/widget/u;->k:I

    .line 54
    if-eq v12, v6, :cond_1

    .line 56
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 58
    invoke-virtual {v3, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    move-result-object v3

    .line 62
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 64
    iget-object v12, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 66
    invoke-virtual {v11, v12}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 69
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 71
    aget v11, v11, v4

    .line 73
    int-to-float v11, v11

    .line 74
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 77
    move-result v12

    .line 78
    invoke-virtual {v3}, Landroid/view/View;->getRight()I

    .line 81
    move-result v13

    .line 82
    add-int/2addr v13, v12

    .line 83
    int-to-float v12, v13

    .line 84
    div-float/2addr v12, v9

    .line 85
    add-float/2addr v11, v12

    .line 86
    iget-object v12, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 88
    aget v12, v12, v10

    .line 90
    int-to-float v12, v12

    .line 91
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 94
    move-result v13

    .line 95
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 98
    move-result v3

    .line 99
    add-int/2addr v3, v13

    .line 100
    int-to-float v3, v3

    .line 101
    div-float/2addr v3, v9

    .line 102
    add-float/2addr v3, v12

    .line 103
    move/from16 v22, v11

    .line 105
    move v11, v3

    .line 106
    move/from16 v3, v22

    .line 108
    goto :goto_0

    .line 109
    :cond_1
    iget v12, v0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 111
    if-eq v12, v6, :cond_3

    .line 113
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 115
    invoke-virtual {v13, v12}, Landroidx/constraintlayout/motion/widget/MotionLayout;->c1(I)Landroidx/constraintlayout/motion/widget/o;

    .line 118
    move-result-object v12

    .line 119
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 121
    invoke-virtual {v12}, Landroidx/constraintlayout/motion/widget/o;->k()I

    .line 124
    move-result v12

    .line 125
    invoke-virtual {v13, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 128
    move-result-object v12

    .line 129
    if-nez v12, :cond_2

    .line 131
    goto :goto_0

    .line 132
    :cond_2
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 134
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 136
    invoke-virtual {v3, v11}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 139
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 141
    aget v3, v3, v4

    .line 143
    int-to-float v3, v3

    .line 144
    invoke-virtual {v12}, Landroid/view/View;->getLeft()I

    .line 147
    move-result v11

    .line 148
    invoke-virtual {v12}, Landroid/view/View;->getRight()I

    .line 151
    move-result v13

    .line 152
    add-int/2addr v13, v11

    .line 153
    int-to-float v11, v13

    .line 154
    div-float/2addr v11, v9

    .line 155
    add-float/2addr v3, v11

    .line 156
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 158
    aget v11, v11, v10

    .line 160
    int-to-float v11, v11

    .line 161
    invoke-virtual {v12}, Landroid/view/View;->getTop()I

    .line 164
    move-result v13

    .line 165
    invoke-virtual {v12}, Landroid/view/View;->getBottom()I

    .line 168
    move-result v12

    .line 169
    add-int/2addr v12, v13

    .line 170
    int-to-float v12, v12

    .line 171
    div-float/2addr v12, v9

    .line 172
    add-float/2addr v11, v12

    .line 173
    :cond_3
    :goto_0
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    .line 176
    move-result v9

    .line 177
    sub-float/2addr v9, v3

    .line 178
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    .line 181
    move-result v12

    .line 182
    sub-float/2addr v12, v11

    .line 183
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    .line 186
    move-result v13

    .line 187
    sub-float/2addr v13, v11

    .line 188
    float-to-double v13, v13

    .line 189
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    .line 192
    move-result v15

    .line 193
    sub-float/2addr v15, v3

    .line 194
    const/high16 p4, 0x43b40000    # 360.0f

    .line 196
    float-to-double v4, v15

    .line 197
    invoke-static {v13, v14, v4, v5}, Ljava/lang/Math;->atan2(DD)D

    .line 200
    move-result-wide v4

    .line 201
    iget v13, v0, Landroidx/constraintlayout/motion/widget/u;->s:F

    .line 203
    sub-float/2addr v13, v11

    .line 204
    float-to-double v13, v13

    .line 205
    iget v11, v0, Landroidx/constraintlayout/motion/widget/u;->r:F

    .line 207
    sub-float/2addr v11, v3

    .line 208
    move v15, v9

    .line 209
    float-to-double v8, v11

    .line 210
    invoke-static {v13, v14, v8, v9}, Ljava/lang/Math;->atan2(DD)D

    .line 213
    move-result-wide v8

    .line 214
    sub-double v8, v4, v8

    .line 216
    const-wide v13, 0x4066800000000000L    # 180.0

    .line 221
    mul-double/2addr v8, v13

    .line 222
    const-wide v13, 0x400921fb54442d18L    # Math.PI

    .line 227
    div-double/2addr v8, v13

    .line 228
    double-to-float v8, v8

    .line 229
    const/high16 v9, 0x43a50000    # 330.0f

    .line 231
    cmpl-float v9, v8, v9

    .line 233
    if-lez v9, :cond_4

    .line 235
    sub-float v8, v8, p4

    .line 237
    goto :goto_1

    .line 238
    :cond_4
    const/high16 v9, -0x3c5b0000    # -330.0f

    .line 240
    cmpg-float v9, v8, v9

    .line 242
    if-gez v9, :cond_5

    .line 244
    add-float v8, v8, p4

    .line 246
    :cond_5
    :goto_1
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 249
    move-result v9

    .line 250
    float-to-double v13, v9

    .line 251
    const-wide v16, 0x3f847ae147ae147bL    # 0.01

    .line 256
    cmpl-double v9, v13, v16

    .line 258
    if-gtz v9, :cond_6

    .line 260
    iget-boolean v9, v0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 262
    if-eqz v9, :cond_19

    .line 264
    :cond_6
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 266
    invoke-virtual {v9}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 269
    move-result v9

    .line 270
    iget-boolean v11, v0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 272
    if-nez v11, :cond_7

    .line 274
    iput-boolean v10, v0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 276
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 278
    invoke-virtual {v11, v9}, Landroidx/constraintlayout/motion/widget/MotionLayout;->J1(F)V

    .line 281
    :cond_7
    iget v11, v0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 283
    if-eq v11, v6, :cond_8

    .line 285
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 287
    iget v13, v0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 289
    iget v14, v0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 291
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 293
    move-object/from16 v21, v3

    .line 295
    move-object/from16 v16, v6

    .line 297
    move/from16 v18, v9

    .line 299
    move/from16 v17, v11

    .line 301
    move/from16 v19, v13

    .line 303
    move/from16 v20, v14

    .line 305
    invoke-virtual/range {v16 .. v21}, Landroidx/constraintlayout/motion/widget/MotionLayout;->T0(IFFF[F)V

    .line 308
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 310
    aget v6, v3, v10

    .line 312
    float-to-double v13, v6

    .line 313
    invoke-static {v13, v14}, Ljava/lang/Math;->toDegrees(D)D

    .line 316
    move-result-wide v13

    .line 317
    double-to-float v6, v13

    .line 318
    aput v6, v3, v10

    .line 320
    goto :goto_2

    .line 321
    :cond_8
    move/from16 v18, v9

    .line 323
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 325
    aput p4, v3, v10

    .line 327
    :goto_2
    iget v3, v0, Landroidx/constraintlayout/motion/widget/u;->x:F

    .line 329
    mul-float/2addr v8, v3

    .line 330
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 332
    aget v3, v3, v10

    .line 334
    div-float/2addr v8, v3

    .line 335
    add-float v8, v8, v18

    .line 337
    invoke-static {v8, v7}, Ljava/lang/Math;->min(FF)F

    .line 340
    move-result v3

    .line 341
    const/4 v6, 0x0

    .line 342
    invoke-static {v3, v6}, Ljava/lang/Math;->max(FF)F

    .line 345
    move-result v3

    .line 346
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 348
    invoke-virtual {v8}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 351
    move-result v8

    .line 352
    cmpl-float v9, v3, v8

    .line 354
    if-eqz v9, :cond_c

    .line 356
    cmpl-float v6, v8, v6

    .line 358
    if-eqz v6, :cond_9

    .line 360
    cmpl-float v7, v8, v7

    .line 362
    if-nez v7, :cond_b

    .line 364
    :cond_9
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 366
    if-nez v6, :cond_a

    .line 368
    goto :goto_3

    .line 369
    :cond_a
    const/4 v10, 0x0

    .line 370
    :goto_3
    invoke-virtual {v7, v10}, Landroidx/constraintlayout/motion/widget/MotionLayout;->M0(Z)V

    .line 373
    :cond_b
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 375
    invoke-virtual {v6, v3}, Landroidx/constraintlayout/motion/widget/MotionLayout;->J1(F)V

    .line 378
    const/16 v3, 0x3e8

    .line 380
    invoke-interface {v1, v3}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->f(I)V

    .line 383
    invoke-interface {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->g()F

    .line 386
    move-result v3

    .line 387
    invoke-interface {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->d()F

    .line 390
    move-result v1

    .line 391
    float-to-double v6, v1

    .line 392
    float-to-double v8, v3

    .line 393
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->hypot(DD)D

    .line 396
    move-result-wide v10

    .line 397
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->atan2(DD)D

    .line 400
    move-result-wide v6

    .line 401
    sub-double/2addr v6, v4

    .line 402
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 405
    move-result-wide v3

    .line 406
    mul-double/2addr v3, v10

    .line 407
    float-to-double v5, v15

    .line 408
    float-to-double v7, v12

    .line 409
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->hypot(DD)D

    .line 412
    move-result-wide v5

    .line 413
    div-double/2addr v3, v5

    .line 414
    double-to-float v1, v3

    .line 415
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 417
    float-to-double v4, v1

    .line 418
    invoke-static {v4, v5}, Ljava/lang/Math;->toDegrees(D)D

    .line 421
    move-result-wide v4

    .line 422
    double-to-float v1, v4

    .line 423
    iput v1, v3, Landroidx/constraintlayout/motion/widget/MotionLayout;->M:F

    .line 425
    goto :goto_4

    .line 426
    :cond_c
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 428
    const/4 v3, 0x0

    .line 429
    iput v3, v1, Landroidx/constraintlayout/motion/widget/MotionLayout;->M:F

    .line 431
    :goto_4
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    .line 434
    move-result v1

    .line 435
    iput v1, v0, Landroidx/constraintlayout/motion/widget/u;->r:F

    .line 437
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    .line 440
    move-result v1

    .line 441
    iput v1, v0, Landroidx/constraintlayout/motion/widget/u;->s:F

    .line 443
    return-void

    .line 444
    :cond_d
    const/high16 p4, 0x43b40000    # 360.0f

    .line 446
    iput-boolean v4, v0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 448
    const/16 v4, 0x10

    .line 450
    invoke-interface {v1, v4}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->f(I)V

    .line 453
    invoke-interface {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->g()F

    .line 456
    move-result v4

    .line 457
    invoke-interface {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout$h;->d()F

    .line 460
    move-result v1

    .line 461
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 463
    invoke-virtual {v5}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 466
    move-result v13

    .line 467
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 469
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 472
    move-result v5

    .line 473
    int-to-float v5, v5

    .line 474
    div-float/2addr v5, v9

    .line 475
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 477
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 480
    move-result v8

    .line 481
    int-to-float v8, v8

    .line 482
    div-float/2addr v8, v9

    .line 483
    iget v11, v0, Landroidx/constraintlayout/motion/widget/u;->k:I

    .line 485
    if-eq v11, v6, :cond_e

    .line 487
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 489
    invoke-virtual {v5, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 492
    move-result-object v5

    .line 493
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 495
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 497
    invoke-virtual {v8, v11}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 500
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 502
    const/4 v11, 0x0

    .line 503
    aget v8, v8, v11

    .line 505
    int-to-float v8, v8

    .line 506
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 509
    move-result v11

    .line 510
    invoke-virtual {v5}, Landroid/view/View;->getRight()I

    .line 513
    move-result v12

    .line 514
    add-int/2addr v12, v11

    .line 515
    int-to-float v11, v12

    .line 516
    div-float/2addr v11, v9

    .line 517
    add-float/2addr v8, v11

    .line 518
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 520
    aget v11, v11, v10

    .line 522
    int-to-float v11, v11

    .line 523
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 526
    move-result v12

    .line 527
    invoke-virtual {v5}, Landroid/view/View;->getBottom()I

    .line 530
    move-result v5

    .line 531
    :goto_5
    add-int/2addr v5, v12

    .line 532
    int-to-float v5, v5

    .line 533
    div-float/2addr v5, v9

    .line 534
    add-float/2addr v5, v11

    .line 535
    move/from16 v22, v8

    .line 537
    move v8, v5

    .line 538
    move/from16 v5, v22

    .line 540
    goto :goto_6

    .line 541
    :cond_e
    iget v11, v0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 543
    if-eq v11, v6, :cond_f

    .line 545
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 547
    invoke-virtual {v5, v11}, Landroidx/constraintlayout/motion/widget/MotionLayout;->c1(I)Landroidx/constraintlayout/motion/widget/o;

    .line 550
    move-result-object v5

    .line 551
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 553
    invoke-virtual {v5}, Landroidx/constraintlayout/motion/widget/o;->k()I

    .line 556
    move-result v5

    .line 557
    invoke-virtual {v8, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 560
    move-result-object v5

    .line 561
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 563
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 565
    invoke-virtual {v8, v11}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 568
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 570
    const/4 v11, 0x0

    .line 571
    aget v8, v8, v11

    .line 573
    int-to-float v8, v8

    .line 574
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 577
    move-result v11

    .line 578
    invoke-virtual {v5}, Landroid/view/View;->getRight()I

    .line 581
    move-result v12

    .line 582
    add-int/2addr v12, v11

    .line 583
    int-to-float v11, v12

    .line 584
    div-float/2addr v11, v9

    .line 585
    add-float/2addr v8, v11

    .line 586
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->q:[I

    .line 588
    aget v11, v11, v10

    .line 590
    int-to-float v11, v11

    .line 591
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 594
    move-result v12

    .line 595
    invoke-virtual {v5}, Landroid/view/View;->getBottom()I

    .line 598
    move-result v5

    .line 599
    goto :goto_5

    .line 600
    :cond_f
    :goto_6
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    .line 603
    move-result v9

    .line 604
    sub-float/2addr v9, v5

    .line 605
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    .line 608
    move-result v2

    .line 609
    sub-float/2addr v2, v8

    .line 610
    float-to-double v11, v2

    .line 611
    float-to-double v14, v9

    .line 612
    invoke-static {v11, v12, v14, v15}, Ljava/lang/Math;->atan2(DD)D

    .line 615
    move-result-wide v11

    .line 616
    invoke-static {v11, v12}, Ljava/lang/Math;->toDegrees(D)D

    .line 619
    move-result-wide v17

    .line 620
    iget v12, v0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 622
    if-eq v12, v6, :cond_10

    .line 624
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 626
    iget v14, v0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 628
    iget v15, v0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 630
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 632
    move-object/from16 v16, v5

    .line 634
    invoke-virtual/range {v11 .. v16}, Landroidx/constraintlayout/motion/widget/MotionLayout;->T0(IFFF[F)V

    .line 637
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 639
    aget v6, v5, v10

    .line 641
    float-to-double v11, v6

    .line 642
    invoke-static {v11, v12}, Ljava/lang/Math;->toDegrees(D)D

    .line 645
    move-result-wide v11

    .line 646
    double-to-float v6, v11

    .line 647
    aput v6, v5, v10

    .line 649
    goto :goto_7

    .line 650
    :cond_10
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 652
    aput p4, v5, v10

    .line 654
    :goto_7
    add-float/2addr v1, v2

    .line 655
    float-to-double v1, v1

    .line 656
    add-float/2addr v4, v9

    .line 657
    float-to-double v4, v4

    .line 658
    invoke-static {v1, v2, v4, v5}, Ljava/lang/Math;->atan2(DD)D

    .line 661
    move-result-wide v1

    .line 662
    invoke-static {v1, v2}, Ljava/lang/Math;->toDegrees(D)D

    .line 665
    move-result-wide v1

    .line 666
    sub-double v1, v1, v17

    .line 668
    double-to-float v1, v1

    .line 669
    const/high16 v2, 0x427a0000    # 62.5f

    .line 671
    mul-float/2addr v1, v2

    .line 672
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 675
    move-result v2

    .line 676
    const/high16 v4, 0x40400000    # 3.0f

    .line 678
    if-nez v2, :cond_11

    .line 680
    mul-float v2, v1, v4

    .line 682
    iget v5, v0, Landroidx/constraintlayout/motion/widget/u;->x:F

    .line 684
    mul-float/2addr v2, v5

    .line 685
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 687
    aget v5, v5, v10

    .line 689
    div-float/2addr v2, v5

    .line 690
    add-float/2addr v2, v13

    .line 691
    :goto_8
    const/4 v3, 0x0

    .line 692
    goto :goto_9

    .line 693
    :cond_11
    move v2, v13

    .line 694
    goto :goto_8

    .line 695
    :goto_9
    cmpl-float v5, v2, v3

    .line 697
    if-eqz v5, :cond_18

    .line 699
    cmpl-float v5, v2, v7

    .line 701
    if-eqz v5, :cond_18

    .line 703
    iget v5, v0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 705
    const/4 v6, 0x3

    .line 706
    if-eq v5, v6, :cond_18

    .line 708
    iget v6, v0, Landroidx/constraintlayout/motion/widget/u;->x:F

    .line 710
    mul-float/2addr v1, v6

    .line 711
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 713
    aget v6, v6, v10

    .line 715
    div-float/2addr v1, v6

    .line 716
    float-to-double v8, v2

    .line 717
    const-wide/high16 v10, 0x3fe0000000000000L    # 0.5

    .line 719
    cmpg-double v2, v8, v10

    .line 721
    if-gez v2, :cond_12

    .line 723
    const/4 v2, 0x0

    .line 724
    goto :goto_a

    .line 725
    :cond_12
    move v2, v7

    .line 726
    :goto_a
    const/4 v6, 0x6

    .line 727
    if-ne v5, v6, :cond_14

    .line 729
    add-float v2, v13, v1

    .line 731
    const/4 v3, 0x0

    .line 732
    cmpg-float v2, v2, v3

    .line 734
    if-gez v2, :cond_13

    .line 736
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 739
    move-result v1

    .line 740
    :cond_13
    move v2, v7

    .line 741
    :cond_14
    iget v5, v0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 743
    const/4 v6, 0x7

    .line 744
    if-ne v5, v6, :cond_16

    .line 746
    add-float v2, v13, v1

    .line 748
    cmpl-float v2, v2, v7

    .line 750
    if-lez v2, :cond_15

    .line 752
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 755
    move-result v1

    .line 756
    neg-float v1, v1

    .line 757
    :cond_15
    const/4 v2, 0x0

    .line 758
    :cond_16
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 760
    iget v6, v0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 762
    mul-float/2addr v1, v4

    .line 763
    invoke-virtual {v5, v6, v2, v1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->W1(IFF)V

    .line 766
    const/4 v3, 0x0

    .line 767
    cmpl-float v1, v3, v13

    .line 769
    if-gez v1, :cond_17

    .line 771
    cmpg-float v1, v7, v13

    .line 773
    if-gtz v1, :cond_19

    .line 775
    :cond_17
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 777
    sget-object v2, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->FINISHED:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 779
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 782
    return-void

    .line 783
    :cond_18
    const/4 v3, 0x0

    .line 784
    cmpl-float v1, v3, v2

    .line 786
    if-gez v1, :cond_1a

    .line 788
    cmpg-float v1, v7, v2

    .line 790
    if-gtz v1, :cond_19

    .line 792
    goto :goto_c

    .line 793
    :cond_19
    :goto_b
    return-void

    .line 794
    :cond_1a
    :goto_c
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 796
    sget-object v2, Landroidx/constraintlayout/motion/widget/MotionLayout$l;->FINISHED:Landroidx/constraintlayout/motion/widget/MotionLayout$l;

    .line 798
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->N1(Landroidx/constraintlayout/motion/widget/MotionLayout$l;)V

    .line 801
    return-void

    .line 802
    :cond_1b
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    .line 805
    move-result v1

    .line 806
    iput v1, v0, Landroidx/constraintlayout/motion/widget/u;->r:F

    .line 808
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    .line 811
    move-result v1

    .line 812
    iput v1, v0, Landroidx/constraintlayout/motion/widget/u;->s:F

    .line 814
    const/4 v11, 0x0

    .line 815
    iput-boolean v11, v0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 817
    return-void
.end method

.method w(FF)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 6
    move-result v3

    .line 7
    iget-boolean v0, p0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 9
    const/4 v7, 0x1

    .line 10
    if-nez v0, :cond_0

    .line 12
    iput-boolean v7, p0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 14
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 16
    invoke-virtual {v0, v3}, Landroidx/constraintlayout/motion/widget/MotionLayout;->J1(F)V

    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 21
    iget v2, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 23
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 25
    iget v5, p0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 27
    iget-object v6, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 29
    invoke-virtual/range {v1 .. v6}, Landroidx/constraintlayout/motion/widget/MotionLayout;->T0(IFFF[F)V

    .line 32
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 34
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 36
    const/4 v2, 0x0

    .line 37
    aget v4, v1, v2

    .line 39
    mul-float/2addr v0, v4

    .line 40
    iget v4, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 42
    aget v1, v1, v7

    .line 44
    mul-float/2addr v4, v1

    .line 45
    add-float/2addr v4, v0

    .line 46
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 49
    move-result v0

    .line 50
    float-to-double v0, v0

    .line 51
    const-wide v4, 0x3f847ae147ae147bL    # 0.01

    .line 56
    cmpg-double v0, v0, v4

    .line 58
    if-gez v0, :cond_1

    .line 60
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 62
    const v1, 0x3c23d70a    # 0.01f

    .line 65
    aput v1, v0, v2

    .line 67
    aput v1, v0, v7

    .line 69
    :cond_1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 71
    const/4 v1, 0x0

    .line 72
    cmpl-float v4, v0, v1

    .line 74
    if-eqz v4, :cond_2

    .line 76
    mul-float/2addr p1, v0

    .line 77
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 79
    aget p2, p2, v2

    .line 81
    div-float/2addr p1, p2

    .line 82
    goto :goto_0

    .line 83
    :cond_2
    iget p1, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 85
    mul-float/2addr p2, p1

    .line 86
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 88
    aget p1, p1, v7

    .line 90
    div-float p1, p2, p1

    .line 92
    :goto_0
    add-float/2addr v3, p1

    .line 93
    const/high16 p1, 0x3f800000    # 1.0f

    .line 95
    invoke-static {v3, p1}, Ljava/lang/Math;->min(FF)F

    .line 98
    move-result p1

    .line 99
    invoke-static {p1, v1}, Ljava/lang/Math;->max(FF)F

    .line 102
    move-result p1

    .line 103
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 105
    invoke-virtual {p2}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 108
    move-result p2

    .line 109
    cmpl-float p2, p1, p2

    .line 111
    if-eqz p2, :cond_3

    .line 113
    iget-object p2, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 115
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->J1(F)V

    .line 118
    :cond_3
    return-void
.end method

.method x(FF)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/u;->o:Z

    .line 4
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 6
    invoke-virtual {v1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 9
    move-result v4

    .line 10
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 12
    iget v3, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 14
    iget v5, p0, Landroidx/constraintlayout/motion/widget/u;->h:F

    .line 16
    iget v6, p0, Landroidx/constraintlayout/motion/widget/u;->g:F

    .line 18
    iget-object v7, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 20
    invoke-virtual/range {v2 .. v7}, Landroidx/constraintlayout/motion/widget/MotionLayout;->T0(IFFF[F)V

    .line 23
    iget v1, p0, Landroidx/constraintlayout/motion/widget/u;->m:F

    .line 25
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/u;->p:[F

    .line 27
    aget v0, v2, v0

    .line 29
    iget v3, p0, Landroidx/constraintlayout/motion/widget/u;->n:F

    .line 31
    const/4 v5, 0x1

    .line 32
    aget v2, v2, v5

    .line 34
    const/4 v5, 0x0

    .line 35
    cmpl-float v6, v1, v5

    .line 37
    if-eqz v6, :cond_0

    .line 39
    mul-float/2addr p1, v1

    .line 40
    div-float/2addr p1, v0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    mul-float/2addr p2, v3

    .line 43
    div-float p1, p2, v2

    .line 45
    :goto_0
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 48
    move-result p2

    .line 49
    if-nez p2, :cond_1

    .line 51
    const/high16 p2, 0x40400000    # 3.0f

    .line 53
    div-float p2, p1, p2

    .line 55
    add-float/2addr v4, p2

    .line 56
    :cond_1
    cmpl-float p2, v4, v5

    .line 58
    if-eqz p2, :cond_3

    .line 60
    const/high16 p2, 0x3f800000    # 1.0f

    .line 62
    cmpl-float v0, v4, p2

    .line 64
    if-eqz v0, :cond_3

    .line 66
    iget v0, p0, Landroidx/constraintlayout/motion/widget/u;->c:I

    .line 68
    const/4 v1, 0x3

    .line 69
    if-eq v0, v1, :cond_3

    .line 71
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/u;->t:Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 73
    float-to-double v2, v4

    .line 74
    const-wide/high16 v6, 0x3fe0000000000000L    # 0.5

    .line 76
    cmpg-double v2, v2, v6

    .line 78
    if-gez v2, :cond_2

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    move v5, p2

    .line 82
    :goto_1
    invoke-virtual {v1, v0, v5, p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->W1(IFF)V

    .line 85
    :cond_3
    return-void
.end method

.method public y(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->d:I

    .line 3
    return-void
.end method

.method z(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/u;->F:I

    .line 3
    return-void
.end method

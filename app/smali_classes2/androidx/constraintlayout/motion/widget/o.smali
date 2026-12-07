.class public Landroidx/constraintlayout/motion/widget/o;
.super Ljava/lang/Object;
.source "MotionController.java"


# static fields
.field public static final N:I = 0x0

.field public static final O:I = 0x1

.field public static final P:I = 0x2

.field public static final Q:I = 0x3

.field public static final R:I = 0x4

.field public static final S:I = 0x5

.field public static final T:I = 0x0

.field public static final U:I = 0x1

.field public static final V:I = 0x2

.field public static final W:I = 0x3

.field public static final X:I = 0x4

.field public static final Y:I = 0x5

.field public static final Z:I = 0x6

.field public static final a0:I = 0x1

.field public static final b0:I = 0x2

.field private static final c0:Ljava/lang/String;

.field private static final d0:Z = false

.field private static final e0:Z = false

.field static final f0:I = 0x0

.field static final g0:I = 0x1

.field static final h0:I = 0x2

.field static final i0:I = 0x3

.field static final j0:I = 0x4

.field static final k0:I = 0x5

.field private static final l0:I = -0x1

.field private static final m0:I = -0x2

.field private static final n0:I = -0x3


# instance fields
.field private A:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/motion/widget/f;",
            ">;"
        }
    .end annotation
.end field

.field private B:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/motion/utils/f;",
            ">;"
        }
    .end annotation
.end field

.field private C:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/motion/utils/d;",
            ">;"
        }
    .end annotation
.end field

.field private D:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/motion/utils/c;",
            ">;"
        }
    .end annotation
.end field

.field private E:[Landroidx/constraintlayout/motion/widget/m;

.field private F:I

.field private G:I

.field private H:Landroid/view/View;

.field private I:I

.field private J:F

.field private K:Landroid/view/animation/Interpolator;

.field private L:Z

.field M:[Ljava/lang/String;

.field a:Landroid/graphics/Rect;

.field b:Landroid/view/View;

.field c:I

.field d:Z

.field e:Ljava/lang/String;

.field private f:I

.field private g:Landroidx/constraintlayout/motion/widget/r;

.field private h:Landroidx/constraintlayout/motion/widget/r;

.field private i:Landroidx/constraintlayout/motion/widget/n;

.field private j:Landroidx/constraintlayout/motion/widget/n;

.field private k:[Landroidx/constraintlayout/core/motion/utils/b;

.field private l:Landroidx/constraintlayout/core/motion/utils/b;

.field m:F

.field n:F

.field o:F

.field p:F

.field q:F

.field private r:[I

.field private s:[D

.field private t:[D

.field private u:[Ljava/lang/String;

.field private v:[I

.field private w:I

.field private x:[F

.field private y:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/motion/widget/r;",
            ">;"
        }
    .end annotation
.end field

.field private z:[F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "MotionController"

    sput-object v0, Landroidx/constraintlayout/motion/widget/o;->c0:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/view/View;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->a:Landroid/graphics/Rect;

    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/o;->d:Z

    .line 14
    const/4 v1, -0x1

    .line 15
    iput v1, p0, Landroidx/constraintlayout/motion/widget/o;->f:I

    .line 17
    new-instance v1, Landroidx/constraintlayout/motion/widget/r;

    .line 19
    invoke-direct {v1}, Landroidx/constraintlayout/motion/widget/r;-><init>()V

    .line 22
    iput-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 24
    new-instance v1, Landroidx/constraintlayout/motion/widget/r;

    .line 26
    invoke-direct {v1}, Landroidx/constraintlayout/motion/widget/r;-><init>()V

    .line 29
    iput-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 31
    new-instance v1, Landroidx/constraintlayout/motion/widget/n;

    .line 33
    invoke-direct {v1}, Landroidx/constraintlayout/motion/widget/n;-><init>()V

    .line 36
    iput-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 38
    new-instance v1, Landroidx/constraintlayout/motion/widget/n;

    .line 40
    invoke-direct {v1}, Landroidx/constraintlayout/motion/widget/n;-><init>()V

    .line 43
    iput-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->j:Landroidx/constraintlayout/motion/widget/n;

    .line 45
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 47
    iput v1, p0, Landroidx/constraintlayout/motion/widget/o;->m:F

    .line 49
    const/4 v2, 0x0

    .line 50
    iput v2, p0, Landroidx/constraintlayout/motion/widget/o;->n:F

    .line 52
    const/high16 v2, 0x3f800000    # 1.0f

    .line 54
    iput v2, p0, Landroidx/constraintlayout/motion/widget/o;->o:F

    .line 56
    const/4 v2, 0x4

    .line 57
    iput v2, p0, Landroidx/constraintlayout/motion/widget/o;->w:I

    .line 59
    new-array v2, v2, [F

    .line 61
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->x:[F

    .line 63
    new-instance v2, Ljava/util/ArrayList;

    .line 65
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 68
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 70
    const/4 v2, 0x1

    .line 71
    new-array v2, v2, [F

    .line 73
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->z:[F

    .line 75
    new-instance v2, Ljava/util/ArrayList;

    .line 77
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 80
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 82
    sget v2, Landroidx/constraintlayout/motion/widget/f;->f:I

    .line 84
    iput v2, p0, Landroidx/constraintlayout/motion/widget/o;->F:I

    .line 86
    iput v2, p0, Landroidx/constraintlayout/motion/widget/o;->G:I

    .line 88
    const/4 v3, 0x0

    .line 89
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/o;->H:Landroid/view/View;

    .line 91
    iput v2, p0, Landroidx/constraintlayout/motion/widget/o;->I:I

    .line 93
    iput v1, p0, Landroidx/constraintlayout/motion/widget/o;->J:F

    .line 95
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/o;->K:Landroid/view/animation/Interpolator;

    .line 97
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/o;->L:Z

    .line 99
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/motion/widget/o;->Z(Landroid/view/View;)V

    .line 102
    return-void
.end method

.method private D()F
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v7, v1, [F

    .line 6
    const/16 v1, 0x63

    .line 8
    int-to-float v1, v1

    .line 9
    const/high16 v9, 0x3f800000    # 1.0f

    .line 11
    div-float v1, v9, v1

    .line 13
    const-wide/16 v2, 0x0

    .line 15
    move-wide v12, v2

    .line 16
    move-wide v14, v12

    .line 17
    const/4 v2, 0x0

    .line 18
    const/16 v16, 0x0

    .line 20
    :goto_0
    const/16 v3, 0x64

    .line 22
    if-ge v2, v3, :cond_6

    .line 24
    int-to-float v3, v2

    .line 25
    mul-float/2addr v3, v1

    .line 26
    float-to-double v4, v3

    .line 27
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 29
    iget-object v6, v6, Landroidx/constraintlayout/motion/widget/r;->a:Landroidx/constraintlayout/core/motion/utils/d;

    .line 31
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 33
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 36
    move-result v9

    .line 37
    const/high16 v17, 0x7fc00000    # Float.NaN

    .line 39
    const/4 v10, 0x0

    .line 40
    const/16 v18, 0x0

    .line 42
    :goto_1
    if-ge v10, v9, :cond_2

    .line 44
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    move-result-object v19

    .line 48
    add-int/lit8 v10, v10, 0x1

    .line 50
    const/16 v20, 0x0

    .line 52
    move-object/from16 v11, v19

    .line 54
    check-cast v11, Landroidx/constraintlayout/motion/widget/r;

    .line 56
    move/from16 v19, v1

    .line 58
    iget-object v1, v11, Landroidx/constraintlayout/motion/widget/r;->a:Landroidx/constraintlayout/core/motion/utils/d;

    .line 60
    if-eqz v1, :cond_1

    .line 62
    move-object/from16 v21, v1

    .line 64
    iget v1, v11, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 66
    cmpg-float v22, v1, v3

    .line 68
    if-gez v22, :cond_0

    .line 70
    move/from16 v18, v1

    .line 72
    move-object/from16 v6, v21

    .line 74
    goto :goto_2

    .line 75
    :cond_0
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->isNaN(F)Z

    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_1

    .line 81
    iget v1, v11, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 83
    move/from16 v17, v1

    .line 85
    :cond_1
    :goto_2
    move/from16 v1, v19

    .line 87
    goto :goto_1

    .line 88
    :cond_2
    move/from16 v19, v1

    .line 90
    const/16 v20, 0x0

    .line 92
    if-eqz v6, :cond_4

    .line 94
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->isNaN(F)Z

    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_3

    .line 100
    const/high16 v17, 0x3f800000    # 1.0f

    .line 102
    :cond_3
    sub-float v3, v3, v18

    .line 104
    sub-float v17, v17, v18

    .line 106
    div-float v3, v3, v17

    .line 108
    float-to-double v3, v3

    .line 109
    invoke-virtual {v6, v3, v4}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 112
    move-result-wide v3

    .line 113
    double-to-float v1, v3

    .line 114
    mul-float v1, v1, v17

    .line 116
    add-float v1, v1, v18

    .line 118
    float-to-double v4, v1

    .line 119
    :cond_4
    move-wide v3, v4

    .line 120
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 122
    aget-object v1, v1, v20

    .line 124
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 126
    invoke-virtual {v1, v3, v4, v5}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 129
    move v11, v2

    .line 130
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 132
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 134
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 136
    const/4 v8, 0x0

    .line 137
    invoke-virtual/range {v2 .. v8}, Landroidx/constraintlayout/motion/widget/r;->h(D[I[D[FI)V

    .line 140
    const/4 v1, 0x1

    .line 141
    if-lez v11, :cond_5

    .line 143
    aget v2, v7, v1

    .line 145
    float-to-double v2, v2

    .line 146
    sub-double/2addr v14, v2

    .line 147
    aget v2, v7, v20

    .line 149
    float-to-double v2, v2

    .line 150
    sub-double/2addr v12, v2

    .line 151
    invoke-static {v14, v15, v12, v13}, Ljava/lang/Math;->hypot(DD)D

    .line 154
    move-result-wide v2

    .line 155
    double-to-float v2, v2

    .line 156
    add-float v16, v16, v2

    .line 158
    :cond_5
    aget v2, v7, v20

    .line 160
    float-to-double v12, v2

    .line 161
    aget v1, v7, v1

    .line 163
    float-to-double v14, v1

    .line 164
    add-int/lit8 v2, v11, 0x1

    .line 166
    move/from16 v1, v19

    .line 168
    const/high16 v9, 0x3f800000    # 1.0f

    .line 170
    goto/16 :goto_0

    .line 172
    :cond_6
    return v16
.end method

.method private K(Landroidx/constraintlayout/motion/widget/r;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 3
    invoke-static {v0, p1}, Ljava/util/Collections;->binarySearch(Ljava/util/List;Ljava/lang/Object;)I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget v1, p1, Landroidx/constraintlayout/motion/widget/r;->d:F

    .line 11
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 13
    neg-int v0, v0

    .line 14
    add-int/lit8 v0, v0, -0x1

    .line 16
    invoke-virtual {v1, v0, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 19
    return-void
.end method

.method private O(Landroidx/constraintlayout/motion/widget/r;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getX()F

    .line 6
    move-result v0

    .line 7
    float-to-int v0, v0

    .line 8
    int-to-float v0, v0

    .line 9
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getY()F

    .line 14
    move-result v1

    .line 15
    float-to-int v1, v1

    .line 16
    int-to-float v1, v1

    .line 17
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 19
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 22
    move-result v2

    .line 23
    int-to-float v2, v2

    .line 24
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 26
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 29
    move-result v3

    .line 30
    int-to-float v3, v3

    .line 31
    invoke-virtual {p1, v0, v1, v2, v3}, Landroidx/constraintlayout/motion/widget/r;->t(FFFF)V

    .line 34
    return-void
.end method

.method private j(F[F)F
    .locals 12

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz p2, :cond_0

    .line 7
    aput v1, p2, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v3, p0, Landroidx/constraintlayout/motion/widget/o;->o:F

    .line 12
    float-to-double v4, v3

    .line 13
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 15
    cmpl-double v4, v4, v6

    .line 17
    if-eqz v4, :cond_2

    .line 19
    iget v4, p0, Landroidx/constraintlayout/motion/widget/o;->n:F

    .line 21
    cmpg-float v5, p1, v4

    .line 23
    if-gez v5, :cond_1

    .line 25
    move p1, v0

    .line 26
    :cond_1
    cmpl-float v5, p1, v4

    .line 28
    if-lez v5, :cond_2

    .line 30
    float-to-double v8, p1

    .line 31
    cmpg-double v5, v8, v6

    .line 33
    if-gez v5, :cond_2

    .line 35
    sub-float/2addr p1, v4

    .line 36
    mul-float/2addr p1, v3

    .line 37
    invoke-static {p1, v1}, Ljava/lang/Math;->min(FF)F

    .line 40
    move-result p1

    .line 41
    :cond_2
    :goto_0
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 43
    iget-object v3, v3, Landroidx/constraintlayout/motion/widget/r;->a:Landroidx/constraintlayout/core/motion/utils/d;

    .line 45
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 47
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 50
    move-result v5

    .line 51
    const/high16 v6, 0x7fc00000    # Float.NaN

    .line 53
    move v7, v2

    .line 54
    :cond_3
    :goto_1
    if-ge v7, v5, :cond_5

    .line 56
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 59
    move-result-object v8

    .line 60
    add-int/lit8 v7, v7, 0x1

    .line 62
    check-cast v8, Landroidx/constraintlayout/motion/widget/r;

    .line 64
    iget-object v9, v8, Landroidx/constraintlayout/motion/widget/r;->a:Landroidx/constraintlayout/core/motion/utils/d;

    .line 66
    if-eqz v9, :cond_3

    .line 68
    iget v10, v8, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 70
    cmpg-float v11, v10, p1

    .line 72
    if-gez v11, :cond_4

    .line 74
    move-object v3, v9

    .line 75
    move v0, v10

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 80
    move-result v9

    .line 81
    if-eqz v9, :cond_3

    .line 83
    iget v6, v8, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 85
    goto :goto_1

    .line 86
    :cond_5
    if-eqz v3, :cond_7

    .line 88
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 91
    move-result v4

    .line 92
    if-eqz v4, :cond_6

    .line 94
    goto :goto_2

    .line 95
    :cond_6
    move v1, v6

    .line 96
    :goto_2
    sub-float/2addr p1, v0

    .line 97
    sub-float/2addr v1, v0

    .line 98
    div-float/2addr p1, v1

    .line 99
    float-to-double v4, p1

    .line 100
    invoke-virtual {v3, v4, v5}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 103
    move-result-wide v6

    .line 104
    double-to-float p1, v6

    .line 105
    mul-float/2addr p1, v1

    .line 106
    add-float/2addr p1, v0

    .line 107
    if-eqz p2, :cond_7

    .line 109
    invoke-virtual {v3, v4, v5}, Landroidx/constraintlayout/core/motion/utils/d;->b(D)D

    .line 112
    move-result-wide v0

    .line 113
    double-to-float v0, v0

    .line 114
    aput v0, p2, v2

    .line 116
    :cond_7
    return p1
.end method

.method private static v(Landroid/content/Context;ILjava/lang/String;I)Landroid/view/animation/Interpolator;
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x2

    .line 2
    if-eq p1, v0, :cond_6

    .line 4
    const/4 p0, -0x1

    .line 5
    if-eq p1, p0, :cond_5

    .line 7
    if-eqz p1, :cond_4

    .line 9
    const/4 p0, 0x1

    .line 10
    if-eq p1, p0, :cond_3

    .line 12
    const/4 p0, 0x2

    .line 13
    if-eq p1, p0, :cond_2

    .line 15
    const/4 p0, 0x4

    .line 16
    if-eq p1, p0, :cond_1

    .line 18
    const/4 p0, 0x5

    .line 19
    if-eq p1, p0, :cond_0

    .line 21
    const/4 p0, 0x0

    .line 22
    return-object p0

    .line 23
    :cond_0
    new-instance p0, Landroid/view/animation/OvershootInterpolator;

    .line 25
    invoke-direct {p0}, Landroid/view/animation/OvershootInterpolator;-><init>()V

    .line 28
    return-object p0

    .line 29
    :cond_1
    new-instance p0, Landroid/view/animation/BounceInterpolator;

    .line 31
    invoke-direct {p0}, Landroid/view/animation/BounceInterpolator;-><init>()V

    .line 34
    return-object p0

    .line 35
    :cond_2
    new-instance p0, Landroid/view/animation/DecelerateInterpolator;

    .line 37
    invoke-direct {p0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 40
    return-object p0

    .line 41
    :cond_3
    new-instance p0, Landroid/view/animation/AccelerateInterpolator;

    .line 43
    invoke-direct {p0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 46
    return-object p0

    .line 47
    :cond_4
    new-instance p0, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 49
    invoke-direct {p0}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 52
    return-object p0

    .line 53
    :cond_5
    invoke-static {p2}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 56
    move-result-object p0

    .line 57
    new-instance p1, Landroidx/constraintlayout/motion/widget/o$a;

    .line 59
    invoke-direct {p1, p0}, Landroidx/constraintlayout/motion/widget/o$a;-><init>(Landroidx/constraintlayout/core/motion/utils/d;)V

    .line 62
    return-object p1

    .line 63
    :cond_6
    invoke-static {p0, p3}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method


# virtual methods
.method A(D)[D
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 8
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->l:Landroidx/constraintlayout/core/motion/utils/b;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 17
    array-length v2, v1

    .line 18
    if-lez v2, :cond_0

    .line 20
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 23
    :cond_0
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 25
    return-object p1
.end method

.method B(IIFF)Landroidx/constraintlayout/motion/widget/k;
    .locals 10

    .prologue
    .line 1
    new-instance v3, Landroid/graphics/RectF;

    .line 3
    invoke-direct {v3}, Landroid/graphics/RectF;-><init>()V

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 8
    iget v1, v0, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 10
    iput v1, v3, Landroid/graphics/RectF;->left:F

    .line 12
    iget v2, v0, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 14
    iput v2, v3, Landroid/graphics/RectF;->top:F

    .line 16
    iget v4, v0, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 18
    add-float/2addr v1, v4

    .line 19
    iput v1, v3, Landroid/graphics/RectF;->right:F

    .line 21
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 23
    add-float/2addr v2, v0

    .line 24
    iput v2, v3, Landroid/graphics/RectF;->bottom:F

    .line 26
    new-instance v4, Landroid/graphics/RectF;

    .line 28
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 31
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 33
    iget v1, v0, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 35
    iput v1, v4, Landroid/graphics/RectF;->left:F

    .line 37
    iget v2, v0, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 39
    iput v2, v4, Landroid/graphics/RectF;->top:F

    .line 41
    iget v5, v0, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 43
    add-float/2addr v1, v5

    .line 44
    iput v1, v4, Landroid/graphics/RectF;->right:F

    .line 46
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 48
    add-float/2addr v2, v0

    .line 49
    iput v2, v4, Landroid/graphics/RectF;->bottom:F

    .line 51
    iget-object v7, p0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 53
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 56
    move-result v8

    .line 57
    const/4 v0, 0x0

    .line 58
    :goto_0
    if-ge v0, v8, :cond_2

    .line 60
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v1

    .line 64
    add-int/lit8 v9, v0, 0x1

    .line 66
    check-cast v1, Landroidx/constraintlayout/motion/widget/f;

    .line 68
    instance-of v0, v1, Landroidx/constraintlayout/motion/widget/k;

    .line 70
    if-eqz v0, :cond_0

    .line 72
    move-object v0, v1

    .line 73
    check-cast v0, Landroidx/constraintlayout/motion/widget/k;

    .line 75
    move v1, p1

    .line 76
    move v2, p2

    .line 77
    move v5, p3

    .line 78
    move v6, p4

    .line 79
    invoke-virtual/range {v0 .. v6}, Landroidx/constraintlayout/motion/widget/k;->r(IILandroid/graphics/RectF;Landroid/graphics/RectF;FF)Z

    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_1

    .line 85
    return-object v0

    .line 86
    :cond_0
    move v1, p1

    .line 87
    move v2, p2

    .line 88
    move v5, p3

    .line 89
    move v6, p4

    .line 90
    :cond_1
    move p1, v1

    .line 91
    move p2, v2

    .line 92
    move p3, v5

    .line 93
    move p4, v6

    .line 94
    move v0, v9

    .line 95
    goto :goto_0

    .line 96
    :cond_2
    const/4 p1, 0x0

    .line 97
    return-object p1
.end method

.method C(FIIFF[F)V
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->z:[F

    .line 5
    move/from16 v2, p1

    .line 7
    invoke-direct {v0, v2, v1}, Landroidx/constraintlayout/motion/widget/o;->j(F[F)F

    .line 10
    move-result v1

    .line 11
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 13
    const-string v3, "translationX"

    .line 15
    const/4 v4, 0x0

    .line 16
    if-nez v2, :cond_0

    .line 18
    move-object v2, v4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/constraintlayout/core/motion/utils/o;

    .line 26
    :goto_0
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 28
    const-string v6, "translationY"

    .line 30
    if-nez v5, :cond_1

    .line 32
    move-object v5, v4

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    move-result-object v5

    .line 38
    check-cast v5, Landroidx/constraintlayout/core/motion/utils/o;

    .line 40
    :goto_1
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 42
    const-string v8, "rotation"

    .line 44
    if-nez v7, :cond_2

    .line 46
    move-object v7, v4

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    invoke-virtual {v7, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    move-result-object v7

    .line 52
    check-cast v7, Landroidx/constraintlayout/core/motion/utils/o;

    .line 54
    :goto_2
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 56
    const-string v10, "scaleX"

    .line 58
    if-nez v9, :cond_3

    .line 60
    move-object v9, v4

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    move-result-object v9

    .line 66
    check-cast v9, Landroidx/constraintlayout/core/motion/utils/o;

    .line 68
    :goto_3
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 70
    const-string v12, "scaleY"

    .line 72
    if-nez v11, :cond_4

    .line 74
    move-object v11, v4

    .line 75
    goto :goto_4

    .line 76
    :cond_4
    invoke-virtual {v11, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    move-result-object v11

    .line 80
    check-cast v11, Landroidx/constraintlayout/core/motion/utils/o;

    .line 82
    :goto_4
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 84
    if-nez v13, :cond_5

    .line 86
    move-object v3, v4

    .line 87
    goto :goto_5

    .line 88
    :cond_5
    invoke-virtual {v13, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    move-result-object v3

    .line 92
    check-cast v3, Landroidx/constraintlayout/motion/utils/c;

    .line 94
    :goto_5
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 96
    if-nez v13, :cond_6

    .line 98
    move-object v6, v4

    .line 99
    goto :goto_6

    .line 100
    :cond_6
    invoke-virtual {v13, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    move-result-object v6

    .line 104
    check-cast v6, Landroidx/constraintlayout/motion/utils/c;

    .line 106
    :goto_6
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 108
    if-nez v13, :cond_7

    .line 110
    move-object v8, v4

    .line 111
    goto :goto_7

    .line 112
    :cond_7
    invoke-virtual {v13, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    move-result-object v8

    .line 116
    check-cast v8, Landroidx/constraintlayout/motion/utils/c;

    .line 118
    :goto_7
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 120
    if-nez v13, :cond_8

    .line 122
    move-object v10, v4

    .line 123
    goto :goto_8

    .line 124
    :cond_8
    invoke-virtual {v13, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    move-result-object v10

    .line 128
    check-cast v10, Landroidx/constraintlayout/motion/utils/c;

    .line 130
    :goto_8
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 132
    if-nez v13, :cond_9

    .line 134
    goto :goto_9

    .line 135
    :cond_9
    invoke-virtual {v13, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    move-result-object v4

    .line 139
    check-cast v4, Landroidx/constraintlayout/motion/utils/c;

    .line 141
    :goto_9
    new-instance v12, Landroidx/constraintlayout/core/motion/utils/x;

    .line 143
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 146
    invoke-virtual {v12}, Landroidx/constraintlayout/core/motion/utils/x;->b()V

    .line 149
    invoke-virtual {v12, v7, v1}, Landroidx/constraintlayout/core/motion/utils/x;->d(Landroidx/constraintlayout/core/motion/utils/o;F)V

    .line 152
    invoke-virtual {v12, v2, v5, v1}, Landroidx/constraintlayout/core/motion/utils/x;->h(Landroidx/constraintlayout/core/motion/utils/o;Landroidx/constraintlayout/core/motion/utils/o;F)V

    .line 155
    invoke-virtual {v12, v9, v11, v1}, Landroidx/constraintlayout/core/motion/utils/x;->f(Landroidx/constraintlayout/core/motion/utils/o;Landroidx/constraintlayout/core/motion/utils/o;F)V

    .line 158
    invoke-virtual {v12, v8, v1}, Landroidx/constraintlayout/core/motion/utils/x;->c(Landroidx/constraintlayout/core/motion/utils/h;F)V

    .line 161
    invoke-virtual {v12, v3, v6, v1}, Landroidx/constraintlayout/core/motion/utils/x;->g(Landroidx/constraintlayout/core/motion/utils/h;Landroidx/constraintlayout/core/motion/utils/h;F)V

    .line 164
    invoke-virtual {v12, v10, v4, v1}, Landroidx/constraintlayout/core/motion/utils/x;->e(Landroidx/constraintlayout/core/motion/utils/h;Landroidx/constraintlayout/core/motion/utils/h;F)V

    .line 167
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/o;->l:Landroidx/constraintlayout/core/motion/utils/b;

    .line 169
    if-eqz v13, :cond_b

    .line 171
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 173
    array-length v3, v2

    .line 174
    if-lez v3, :cond_a

    .line 176
    float-to-double v3, v1

    .line 177
    invoke-virtual {v13, v3, v4, v2}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 180
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->l:Landroidx/constraintlayout/core/motion/utils/b;

    .line 182
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 184
    invoke-virtual {v1, v3, v4, v2}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 187
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 189
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 191
    iget-object v10, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 193
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 195
    move/from16 v6, p4

    .line 197
    move/from16 v7, p5

    .line 199
    move-object/from16 v8, p6

    .line 201
    invoke-virtual/range {v5 .. v11}, Landroidx/constraintlayout/motion/widget/r;->u(FF[F[I[D[D)V

    .line 204
    :cond_a
    move/from16 v15, p2

    .line 206
    move/from16 v16, p3

    .line 208
    move/from16 v13, p4

    .line 210
    move/from16 v14, p5

    .line 212
    move-object/from16 v17, p6

    .line 214
    invoke-virtual/range {v12 .. v17}, Landroidx/constraintlayout/core/motion/utils/x;->a(FFII[F)V

    .line 217
    return-void

    .line 218
    :cond_b
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 220
    const/4 v14, 0x0

    .line 221
    if-eqz v13, :cond_d

    .line 223
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->z:[F

    .line 225
    invoke-direct {v0, v1, v2}, Landroidx/constraintlayout/motion/widget/o;->j(F[F)F

    .line 228
    move-result v1

    .line 229
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 231
    aget-object v2, v2, v14

    .line 233
    float-to-double v3, v1

    .line 234
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 236
    invoke-virtual {v2, v3, v4, v1}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 239
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 241
    aget-object v1, v1, v14

    .line 243
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 245
    invoke-virtual {v1, v3, v4, v2}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 248
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->z:[F

    .line 250
    aget v1, v1, v14

    .line 252
    :goto_a
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 254
    array-length v3, v2

    .line 255
    if-ge v14, v3, :cond_c

    .line 257
    aget-wide v3, v2, v14

    .line 259
    float-to-double v5, v1

    .line 260
    mul-double/2addr v3, v5

    .line 261
    aput-wide v3, v2, v14

    .line 263
    add-int/lit8 v14, v14, 0x1

    .line 265
    goto :goto_a

    .line 266
    :cond_c
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 268
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 270
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 272
    move/from16 v14, p4

    .line 274
    move/from16 v15, p5

    .line 276
    move-object/from16 v16, p6

    .line 278
    move-object/from16 v17, v1

    .line 280
    move-object/from16 v18, v2

    .line 282
    move-object/from16 v19, v3

    .line 284
    invoke-virtual/range {v13 .. v19}, Landroidx/constraintlayout/motion/widget/r;->u(FF[F[I[D[D)V

    .line 287
    move v13, v14

    .line 288
    move v14, v15

    .line 289
    move-object/from16 v17, v16

    .line 291
    move/from16 v15, p2

    .line 293
    move/from16 v16, p3

    .line 295
    invoke-virtual/range {v12 .. v17}, Landroidx/constraintlayout/core/motion/utils/x;->a(FFII[F)V

    .line 298
    return-void

    .line 299
    :cond_d
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 301
    iget v15, v13, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 303
    move/from16 p1, v14

    .line 305
    iget-object v14, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 307
    iget v0, v14, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 309
    sub-float/2addr v15, v0

    .line 310
    iget v0, v13, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 312
    move/from16 v16, v0

    .line 314
    iget v0, v14, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 316
    sub-float v0, v16, v0

    .line 318
    move/from16 v16, v0

    .line 320
    iget v0, v13, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 322
    move/from16 v17, v0

    .line 324
    iget v0, v14, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 326
    sub-float v0, v17, v0

    .line 328
    iget v13, v13, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 330
    iget v14, v14, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 332
    sub-float/2addr v13, v14

    .line 333
    add-float/2addr v0, v15

    .line 334
    add-float v13, v16, v13

    .line 336
    const/high16 v14, 0x3f800000    # 1.0f

    .line 338
    sub-float v17, v14, p4

    .line 340
    mul-float v17, v17, v15

    .line 342
    mul-float v0, v0, p4

    .line 344
    add-float v0, v0, v17

    .line 346
    aput v0, p6, p1

    .line 348
    sub-float v14, v14, p5

    .line 350
    mul-float v14, v14, v16

    .line 352
    mul-float v13, v13, p5

    .line 354
    add-float/2addr v13, v14

    .line 355
    const/4 v0, 0x1

    .line 356
    aput v13, p6, v0

    .line 358
    invoke-virtual {v12}, Landroidx/constraintlayout/core/motion/utils/x;->b()V

    .line 361
    invoke-virtual {v12, v7, v1}, Landroidx/constraintlayout/core/motion/utils/x;->d(Landroidx/constraintlayout/core/motion/utils/o;F)V

    .line 364
    invoke-virtual {v12, v2, v5, v1}, Landroidx/constraintlayout/core/motion/utils/x;->h(Landroidx/constraintlayout/core/motion/utils/o;Landroidx/constraintlayout/core/motion/utils/o;F)V

    .line 367
    invoke-virtual {v12, v9, v11, v1}, Landroidx/constraintlayout/core/motion/utils/x;->f(Landroidx/constraintlayout/core/motion/utils/o;Landroidx/constraintlayout/core/motion/utils/o;F)V

    .line 370
    invoke-virtual {v12, v8, v1}, Landroidx/constraintlayout/core/motion/utils/x;->c(Landroidx/constraintlayout/core/motion/utils/h;F)V

    .line 373
    invoke-virtual {v12, v3, v6, v1}, Landroidx/constraintlayout/core/motion/utils/x;->g(Landroidx/constraintlayout/core/motion/utils/h;Landroidx/constraintlayout/core/motion/utils/h;F)V

    .line 376
    invoke-virtual {v12, v10, v4, v1}, Landroidx/constraintlayout/core/motion/utils/x;->e(Landroidx/constraintlayout/core/motion/utils/h;Landroidx/constraintlayout/core/motion/utils/h;F)V

    .line 379
    move/from16 v15, p2

    .line 381
    move/from16 v16, p3

    .line 383
    move/from16 v13, p4

    .line 385
    move/from16 v14, p5

    .line 387
    move-object/from16 v17, p6

    .line 389
    invoke-virtual/range {v12 .. v17}, Landroidx/constraintlayout/core/motion/utils/x;->a(FFII[F)V

    .line 392
    return-void
.end method

.method public E()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 5
    return v0
.end method

.method public F()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 5
    return v0
.end method

.method public G()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 5
    return v0
.end method

.method public H()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 5
    return v0
.end method

.method public I()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/o;->G:I

    .line 3
    return v0
.end method

.method public J()Landroid/view/View;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 3
    return-object v0
.end method

.method L(Landroid/view/View;FJLandroidx/constraintlayout/core/motion/utils/g;)Z
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    const/4 v1, 0x0

    .line 6
    move/from16 v3, p2

    .line 8
    invoke-direct {v0, v3, v1}, Landroidx/constraintlayout/motion/widget/o;->j(F[F)F

    .line 11
    move-result v3

    .line 12
    iget v4, v0, Landroidx/constraintlayout/motion/widget/o;->I:I

    .line 14
    sget v5, Landroidx/constraintlayout/motion/widget/f;->f:I

    .line 16
    const/high16 v12, 0x3f800000    # 1.0f

    .line 18
    if-eq v4, v5, :cond_3

    .line 20
    int-to-float v4, v4

    .line 21
    div-float v4, v12, v4

    .line 23
    div-float v5, v3, v4

    .line 25
    float-to-double v5, v5

    .line 26
    invoke-static {v5, v6}, Ljava/lang/Math;->floor(D)D

    .line 29
    move-result-wide v5

    .line 30
    double-to-float v5, v5

    .line 31
    mul-float/2addr v5, v4

    .line 32
    rem-float/2addr v3, v4

    .line 33
    div-float/2addr v3, v4

    .line 34
    iget v6, v0, Landroidx/constraintlayout/motion/widget/o;->J:F

    .line 36
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 39
    move-result v6

    .line 40
    if-nez v6, :cond_0

    .line 42
    iget v6, v0, Landroidx/constraintlayout/motion/widget/o;->J:F

    .line 44
    add-float/2addr v3, v6

    .line 45
    rem-float/2addr v3, v12

    .line 46
    :cond_0
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->K:Landroid/view/animation/Interpolator;

    .line 48
    if-eqz v6, :cond_1

    .line 50
    invoke-interface {v6, v3}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 53
    move-result v3

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    float-to-double v6, v3

    .line 56
    const-wide/high16 v8, 0x3fe0000000000000L    # 0.5

    .line 58
    cmpl-double v3, v6, v8

    .line 60
    if-lez v3, :cond_2

    .line 62
    move v3, v12

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const/4 v3, 0x0

    .line 65
    :goto_0
    mul-float/2addr v3, v4

    .line 66
    add-float/2addr v3, v5

    .line 67
    :cond_3
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 69
    if-eqz v4, :cond_4

    .line 71
    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 74
    move-result-object v4

    .line 75
    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 78
    move-result-object v4

    .line 79
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    move-result v5

    .line 83
    if-eqz v5, :cond_4

    .line 85
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    move-result-object v5

    .line 89
    check-cast v5, Landroidx/constraintlayout/motion/utils/d;

    .line 91
    invoke-virtual {v5, v2, v3}, Landroidx/constraintlayout/motion/utils/d;->m(Landroid/view/View;F)V

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->B:Ljava/util/HashMap;

    .line 97
    const/4 v13, 0x0

    .line 98
    if-eqz v4, :cond_7

    .line 100
    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 103
    move-result-object v4

    .line 104
    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 107
    move-result-object v7

    .line 108
    move-object v8, v1

    .line 109
    move v9, v13

    .line 110
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_6

    .line 116
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    move-result-object v1

    .line 120
    check-cast v1, Landroidx/constraintlayout/motion/utils/f;

    .line 122
    instance-of v4, v1, Landroidx/constraintlayout/motion/utils/f$d;

    .line 124
    if-eqz v4, :cond_5

    .line 126
    move-object v8, v1

    .line 127
    check-cast v8, Landroidx/constraintlayout/motion/utils/f$d;

    .line 129
    goto :goto_2

    .line 130
    :cond_5
    move-wide/from16 v4, p3

    .line 132
    move-object/from16 v6, p5

    .line 134
    invoke-virtual/range {v1 .. v6}, Landroidx/constraintlayout/motion/utils/f;->j(Landroid/view/View;FJLandroidx/constraintlayout/core/motion/utils/g;)Z

    .line 137
    move-result v1

    .line 138
    or-int/2addr v9, v1

    .line 139
    move-object/from16 v2, p1

    .line 141
    goto :goto_2

    .line 142
    :cond_6
    move v14, v9

    .line 143
    move-object v9, v8

    .line 144
    goto :goto_3

    .line 145
    :cond_7
    move-object v9, v1

    .line 146
    move v14, v13

    .line 147
    :goto_3
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 149
    const/4 v15, 0x1

    .line 150
    if-eqz v1, :cond_13

    .line 152
    aget-object v1, v1, v13

    .line 154
    float-to-double v4, v3

    .line 155
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 157
    invoke-virtual {v1, v4, v5, v2}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 160
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 162
    aget-object v1, v1, v13

    .line 164
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 166
    invoke-virtual {v1, v4, v5, v2}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 169
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->l:Landroidx/constraintlayout/core/motion/utils/b;

    .line 171
    if-eqz v1, :cond_8

    .line 173
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 175
    array-length v6, v2

    .line 176
    if-lez v6, :cond_8

    .line 178
    invoke-virtual {v1, v4, v5, v2}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 181
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->l:Landroidx/constraintlayout/core/motion/utils/b;

    .line 183
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 185
    invoke-virtual {v1, v4, v5, v2}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 188
    :cond_8
    iget-boolean v1, v0, Landroidx/constraintlayout/motion/widget/o;->L:Z

    .line 190
    if-nez v1, :cond_9

    .line 192
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 194
    move-wide v5, v4

    .line 195
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 197
    move-wide v6, v5

    .line 198
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 200
    move-wide v7, v6

    .line 201
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 203
    move-wide/from16 v16, v7

    .line 205
    const/4 v7, 0x0

    .line 206
    iget-boolean v8, v0, Landroidx/constraintlayout/motion/widget/o;->d:Z

    .line 208
    move v2, v3

    .line 209
    move/from16 v18, v12

    .line 211
    move-wide/from16 v11, v16

    .line 213
    const/16 p2, 0x0

    .line 215
    move-object/from16 v3, p1

    .line 217
    invoke-virtual/range {v1 .. v8}, Landroidx/constraintlayout/motion/widget/r;->v(FLandroid/view/View;[I[D[D[DZ)V

    .line 220
    move-object/from16 v19, v3

    .line 222
    move v3, v2

    .line 223
    move-object/from16 v2, v19

    .line 225
    iput-boolean v13, v0, Landroidx/constraintlayout/motion/widget/o;->d:Z

    .line 227
    goto :goto_4

    .line 228
    :cond_9
    move-object/from16 v2, p1

    .line 230
    move/from16 v18, v12

    .line 232
    const/16 p2, 0x0

    .line 234
    move-wide v11, v4

    .line 235
    :goto_4
    iget v1, v0, Landroidx/constraintlayout/motion/widget/o;->G:I

    .line 237
    sget v4, Landroidx/constraintlayout/motion/widget/f;->f:I

    .line 239
    if-eq v1, v4, :cond_b

    .line 241
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->H:Landroid/view/View;

    .line 243
    if-nez v1, :cond_a

    .line 245
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 248
    move-result-object v1

    .line 249
    check-cast v1, Landroid/view/View;

    .line 251
    iget v4, v0, Landroidx/constraintlayout/motion/widget/o;->G:I

    .line 253
    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 256
    move-result-object v1

    .line 257
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->H:Landroid/view/View;

    .line 259
    :cond_a
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->H:Landroid/view/View;

    .line 261
    if-eqz v1, :cond_b

    .line 263
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 266
    move-result v1

    .line 267
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->H:Landroid/view/View;

    .line 269
    invoke-virtual {v4}, Landroid/view/View;->getBottom()I

    .line 272
    move-result v4

    .line 273
    add-int/2addr v4, v1

    .line 274
    int-to-float v1, v4

    .line 275
    const/high16 v4, 0x40000000    # 2.0f

    .line 277
    div-float/2addr v1, v4

    .line 278
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->H:Landroid/view/View;

    .line 280
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 283
    move-result v5

    .line 284
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->H:Landroid/view/View;

    .line 286
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 289
    move-result v6

    .line 290
    add-int/2addr v6, v5

    .line 291
    int-to-float v5, v6

    .line 292
    div-float/2addr v5, v4

    .line 293
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 296
    move-result v4

    .line 297
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 300
    move-result v6

    .line 301
    sub-int/2addr v4, v6

    .line 302
    if-lez v4, :cond_b

    .line 304
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 307
    move-result v4

    .line 308
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 311
    move-result v6

    .line 312
    sub-int/2addr v4, v6

    .line 313
    if-lez v4, :cond_b

    .line 315
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 318
    move-result v4

    .line 319
    int-to-float v4, v4

    .line 320
    sub-float/2addr v5, v4

    .line 321
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 324
    move-result v4

    .line 325
    int-to-float v4, v4

    .line 326
    sub-float/2addr v1, v4

    .line 327
    invoke-virtual {v2, v5}, Landroid/view/View;->setPivotX(F)V

    .line 330
    invoke-virtual {v2, v1}, Landroid/view/View;->setPivotY(F)V

    .line 333
    :cond_b
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 335
    if-eqz v1, :cond_d

    .line 337
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 340
    move-result-object v1

    .line 341
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 344
    move-result-object v8

    .line 345
    :goto_5
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 348
    move-result v1

    .line 349
    if-eqz v1, :cond_d

    .line 351
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 354
    move-result-object v1

    .line 355
    check-cast v1, Landroidx/constraintlayout/core/motion/utils/o;

    .line 357
    instance-of v4, v1, Landroidx/constraintlayout/motion/utils/d$d;

    .line 359
    if-eqz v4, :cond_c

    .line 361
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 363
    array-length v5, v4

    .line 364
    if-le v5, v15, :cond_c

    .line 366
    check-cast v1, Landroidx/constraintlayout/motion/utils/d$d;

    .line 368
    aget-wide v5, v4, v13

    .line 370
    aget-wide v16, v4, v15

    .line 372
    move-wide v4, v5

    .line 373
    move-wide/from16 v6, v16

    .line 375
    invoke-virtual/range {v1 .. v7}, Landroidx/constraintlayout/motion/utils/d$d;->n(Landroid/view/View;FDD)V

    .line 378
    :cond_c
    move-object/from16 v2, p1

    .line 380
    goto :goto_5

    .line 381
    :cond_d
    if-eqz v9, :cond_e

    .line 383
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 385
    aget-wide v7, v1, v13

    .line 387
    aget-wide v4, v1, v15

    .line 389
    move-object/from16 v2, p1

    .line 391
    move-object v1, v9

    .line 392
    move-wide v9, v4

    .line 393
    move-wide/from16 v5, p3

    .line 395
    move v4, v3

    .line 396
    move-object/from16 v3, p5

    .line 398
    invoke-virtual/range {v1 .. v10}, Landroidx/constraintlayout/motion/utils/f$d;->k(Landroid/view/View;Landroidx/constraintlayout/core/motion/utils/g;FJDD)Z

    .line 401
    move-result v1

    .line 402
    move v3, v4

    .line 403
    or-int/2addr v14, v1

    .line 404
    goto :goto_6

    .line 405
    :cond_e
    move-object/from16 v2, p1

    .line 407
    :goto_6
    move v1, v15

    .line 408
    :goto_7
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 410
    array-length v5, v4

    .line 411
    if-ge v1, v5, :cond_f

    .line 413
    aget-object v4, v4, v1

    .line 415
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->x:[F

    .line 417
    invoke-virtual {v4, v11, v12, v5}, Landroidx/constraintlayout/core/motion/utils/b;->e(D[F)V

    .line 420
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 422
    iget-object v4, v4, Landroidx/constraintlayout/motion/widget/r;->o:Ljava/util/LinkedHashMap;

    .line 424
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->u:[Ljava/lang/String;

    .line 426
    add-int/lit8 v6, v1, -0x1

    .line 428
    aget-object v5, v5, v6

    .line 430
    invoke-virtual {v4, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 433
    move-result-object v4

    .line 434
    check-cast v4, Landroidx/constraintlayout/widget/a;

    .line 436
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->x:[F

    .line 438
    invoke-static {v4, v2, v5}, Landroidx/constraintlayout/motion/utils/a;->b(Landroidx/constraintlayout/widget/a;Landroid/view/View;[F)V

    .line 441
    add-int/lit8 v1, v1, 0x1

    .line 443
    goto :goto_7

    .line 444
    :cond_f
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 446
    iget v4, v1, Landroidx/constraintlayout/motion/widget/n;->b:I

    .line 448
    if-nez v4, :cond_12

    .line 450
    cmpg-float v4, v3, p2

    .line 452
    if-gtz v4, :cond_10

    .line 454
    iget v1, v1, Landroidx/constraintlayout/motion/widget/n;->c:I

    .line 456
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 459
    goto :goto_8

    .line 460
    :cond_10
    cmpl-float v4, v3, v18

    .line 462
    if-ltz v4, :cond_11

    .line 464
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->j:Landroidx/constraintlayout/motion/widget/n;

    .line 466
    iget v1, v1, Landroidx/constraintlayout/motion/widget/n;->c:I

    .line 468
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 471
    goto :goto_8

    .line 472
    :cond_11
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->j:Landroidx/constraintlayout/motion/widget/n;

    .line 474
    iget v4, v4, Landroidx/constraintlayout/motion/widget/n;->c:I

    .line 476
    iget v1, v1, Landroidx/constraintlayout/motion/widget/n;->c:I

    .line 478
    if-eq v4, v1, :cond_12

    .line 480
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 483
    :cond_12
    :goto_8
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->E:[Landroidx/constraintlayout/motion/widget/m;

    .line 485
    if-eqz v1, :cond_16

    .line 487
    move v1, v13

    .line 488
    :goto_9
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->E:[Landroidx/constraintlayout/motion/widget/m;

    .line 490
    array-length v5, v4

    .line 491
    if-ge v1, v5, :cond_16

    .line 493
    aget-object v4, v4, v1

    .line 495
    invoke-virtual {v4, v3, v2}, Landroidx/constraintlayout/motion/widget/m;->A(FLandroid/view/View;)V

    .line 498
    add-int/lit8 v1, v1, 0x1

    .line 500
    goto :goto_9

    .line 501
    :cond_13
    move-object/from16 v2, p1

    .line 503
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 505
    iget v4, v1, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 507
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 509
    iget v6, v5, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 511
    invoke-static {v6, v4, v3, v4}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 514
    move-result v4

    .line 515
    iget v6, v1, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 517
    iget v7, v5, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 519
    invoke-static {v7, v6, v3, v6}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 522
    move-result v6

    .line 523
    iget v7, v1, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 525
    iget v8, v5, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 527
    invoke-static {v8, v7, v3, v7}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 530
    move-result v9

    .line 531
    iget v1, v1, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 533
    iget v5, v5, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 535
    invoke-static {v5, v1, v3, v1}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 538
    move-result v10

    .line 539
    const/high16 v11, 0x3f000000    # 0.5f

    .line 541
    add-float/2addr v4, v11

    .line 542
    float-to-int v12, v4

    .line 543
    add-float/2addr v6, v11

    .line 544
    float-to-int v11, v6

    .line 545
    add-float/2addr v4, v9

    .line 546
    float-to-int v4, v4

    .line 547
    add-float/2addr v6, v10

    .line 548
    float-to-int v6, v6

    .line 549
    sub-int v9, v4, v12

    .line 551
    sub-int v10, v6, v11

    .line 553
    cmpl-float v7, v8, v7

    .line 555
    if-nez v7, :cond_14

    .line 557
    cmpl-float v1, v5, v1

    .line 559
    if-nez v1, :cond_14

    .line 561
    iget-boolean v1, v0, Landroidx/constraintlayout/motion/widget/o;->d:Z

    .line 563
    if-eqz v1, :cond_15

    .line 565
    :cond_14
    const/high16 v1, 0x40000000    # 2.0f

    .line 567
    invoke-static {v9, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 570
    move-result v5

    .line 571
    invoke-static {v10, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 574
    move-result v1

    .line 575
    invoke-virtual {v2, v5, v1}, Landroid/view/View;->measure(II)V

    .line 578
    iput-boolean v13, v0, Landroidx/constraintlayout/motion/widget/o;->d:Z

    .line 580
    :cond_15
    invoke-virtual {v2, v12, v11, v4, v6}, Landroid/view/View;->layout(IIII)V

    .line 583
    :cond_16
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 585
    if-eqz v1, :cond_18

    .line 587
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 590
    move-result-object v1

    .line 591
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 594
    move-result-object v8

    .line 595
    :goto_a
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 598
    move-result v1

    .line 599
    if-eqz v1, :cond_18

    .line 601
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 604
    move-result-object v1

    .line 605
    check-cast v1, Landroidx/constraintlayout/motion/utils/c;

    .line 607
    instance-of v4, v1, Landroidx/constraintlayout/motion/utils/c$d;

    .line 609
    if-eqz v4, :cond_17

    .line 611
    check-cast v1, Landroidx/constraintlayout/motion/utils/c$d;

    .line 613
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 615
    aget-wide v5, v4, v13

    .line 617
    aget-wide v9, v4, v15

    .line 619
    move-wide v4, v5

    .line 620
    move-wide v6, v9

    .line 621
    invoke-virtual/range {v1 .. v7}, Landroidx/constraintlayout/motion/utils/c$d;->n(Landroid/view/View;FDD)V

    .line 624
    goto :goto_a

    .line 625
    :cond_17
    invoke-virtual {v1, v2, v3}, Landroidx/constraintlayout/motion/utils/c;->m(Landroid/view/View;F)V

    .line 628
    goto :goto_a

    .line 629
    :cond_18
    return v14
.end method

.method M()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 13
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method N(Landroid/view/View;Landroidx/constraintlayout/motion/widget/k;FF[Ljava/lang/String;[F)V
    .locals 8

    .prologue
    .line 1
    new-instance v2, Landroid/graphics/RectF;

    .line 3
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 8
    iget v1, v0, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 10
    iput v1, v2, Landroid/graphics/RectF;->left:F

    .line 12
    iget v3, v0, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 14
    iput v3, v2, Landroid/graphics/RectF;->top:F

    .line 16
    iget v4, v0, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 18
    add-float/2addr v1, v4

    .line 19
    iput v1, v2, Landroid/graphics/RectF;->right:F

    .line 21
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 23
    add-float/2addr v3, v0

    .line 24
    iput v3, v2, Landroid/graphics/RectF;->bottom:F

    .line 26
    new-instance v3, Landroid/graphics/RectF;

    .line 28
    invoke-direct {v3}, Landroid/graphics/RectF;-><init>()V

    .line 31
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 33
    iget v1, v0, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 35
    iput v1, v3, Landroid/graphics/RectF;->left:F

    .line 37
    iget v4, v0, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 39
    iput v4, v3, Landroid/graphics/RectF;->top:F

    .line 41
    iget v5, v0, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 43
    add-float/2addr v1, v5

    .line 44
    iput v1, v3, Landroid/graphics/RectF;->right:F

    .line 46
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 48
    add-float/2addr v4, v0

    .line 49
    iput v4, v3, Landroid/graphics/RectF;->bottom:F

    .line 51
    move-object v1, p1

    .line 52
    move-object v0, p2

    .line 53
    move v4, p3

    .line 54
    move v5, p4

    .line 55
    move-object v6, p5

    .line 56
    move-object v7, p6

    .line 57
    invoke-virtual/range {v0 .. v7}, Landroidx/constraintlayout/motion/widget/k;->s(Landroid/view/View;Landroid/graphics/RectF;Landroid/graphics/RectF;FF[Ljava/lang/String;[F)V

    .line 60
    return-void
.end method

.method public P()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/o;->d:Z

    .line 4
    return-void
.end method

.method Q(Landroid/graphics/Rect;Landroid/graphics/Rect;III)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    if-eq p3, v0, :cond_3

    .line 5
    if-eq p3, v1, :cond_2

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p3, v0, :cond_1

    .line 10
    const/4 p5, 0x4

    .line 11
    if-eq p3, p5, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    iget p3, p1, Landroid/graphics/Rect;->left:I

    .line 16
    iget p5, p1, Landroid/graphics/Rect;->right:I

    .line 18
    add-int/2addr p3, p5

    .line 19
    iget p5, p1, Landroid/graphics/Rect;->bottom:I

    .line 21
    iget v0, p1, Landroid/graphics/Rect;->top:I

    .line 23
    add-int/2addr p5, v0

    .line 24
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 27
    move-result v0

    .line 28
    add-int/2addr v0, p5

    .line 29
    div-int/2addr v0, v1

    .line 30
    sub-int/2addr p4, v0

    .line 31
    iput p4, p2, Landroid/graphics/Rect;->left:I

    .line 33
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 36
    move-result p4

    .line 37
    sub-int/2addr p3, p4

    .line 38
    div-int/2addr p3, v1

    .line 39
    iput p3, p2, Landroid/graphics/Rect;->top:I

    .line 41
    iget p3, p2, Landroid/graphics/Rect;->left:I

    .line 43
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 46
    move-result p4

    .line 47
    add-int/2addr p4, p3

    .line 48
    iput p4, p2, Landroid/graphics/Rect;->right:I

    .line 50
    iget p3, p2, Landroid/graphics/Rect;->top:I

    .line 52
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 55
    move-result p1

    .line 56
    add-int/2addr p1, p3

    .line 57
    iput p1, p2, Landroid/graphics/Rect;->bottom:I

    .line 59
    return-void

    .line 60
    :cond_1
    iget p3, p1, Landroid/graphics/Rect;->left:I

    .line 62
    iget p4, p1, Landroid/graphics/Rect;->right:I

    .line 64
    add-int/2addr p3, p4

    .line 65
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 68
    move-result p4

    .line 69
    div-int/2addr p4, v1

    .line 70
    iget v0, p1, Landroid/graphics/Rect;->top:I

    .line 72
    add-int/2addr p4, v0

    .line 73
    div-int/lit8 v0, p3, 0x2

    .line 75
    sub-int/2addr p4, v0

    .line 76
    iput p4, p2, Landroid/graphics/Rect;->left:I

    .line 78
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 81
    move-result p4

    .line 82
    add-int/2addr p4, p3

    .line 83
    div-int/2addr p4, v1

    .line 84
    sub-int/2addr p5, p4

    .line 85
    iput p5, p2, Landroid/graphics/Rect;->top:I

    .line 87
    iget p3, p2, Landroid/graphics/Rect;->left:I

    .line 89
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 92
    move-result p4

    .line 93
    add-int/2addr p4, p3

    .line 94
    iput p4, p2, Landroid/graphics/Rect;->right:I

    .line 96
    iget p3, p2, Landroid/graphics/Rect;->top:I

    .line 98
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 101
    move-result p1

    .line 102
    add-int/2addr p1, p3

    .line 103
    iput p1, p2, Landroid/graphics/Rect;->bottom:I

    .line 105
    return-void

    .line 106
    :cond_2
    iget p3, p1, Landroid/graphics/Rect;->left:I

    .line 108
    iget p5, p1, Landroid/graphics/Rect;->right:I

    .line 110
    add-int/2addr p3, p5

    .line 111
    iget p5, p1, Landroid/graphics/Rect;->top:I

    .line 113
    iget v0, p1, Landroid/graphics/Rect;->bottom:I

    .line 115
    add-int/2addr p5, v0

    .line 116
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 119
    move-result v0

    .line 120
    add-int/2addr v0, p5

    .line 121
    div-int/2addr v0, v1

    .line 122
    sub-int/2addr p4, v0

    .line 123
    iput p4, p2, Landroid/graphics/Rect;->left:I

    .line 125
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 128
    move-result p4

    .line 129
    sub-int/2addr p3, p4

    .line 130
    div-int/2addr p3, v1

    .line 131
    iput p3, p2, Landroid/graphics/Rect;->top:I

    .line 133
    iget p3, p2, Landroid/graphics/Rect;->left:I

    .line 135
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 138
    move-result p4

    .line 139
    add-int/2addr p4, p3

    .line 140
    iput p4, p2, Landroid/graphics/Rect;->right:I

    .line 142
    iget p3, p2, Landroid/graphics/Rect;->top:I

    .line 144
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 147
    move-result p1

    .line 148
    add-int/2addr p1, p3

    .line 149
    iput p1, p2, Landroid/graphics/Rect;->bottom:I

    .line 151
    return-void

    .line 152
    :cond_3
    iget p3, p1, Landroid/graphics/Rect;->left:I

    .line 154
    iget p4, p1, Landroid/graphics/Rect;->right:I

    .line 156
    add-int/2addr p3, p4

    .line 157
    iget p4, p1, Landroid/graphics/Rect;->top:I

    .line 159
    iget v0, p1, Landroid/graphics/Rect;->bottom:I

    .line 161
    add-int/2addr p4, v0

    .line 162
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 165
    move-result v0

    .line 166
    sub-int/2addr p4, v0

    .line 167
    div-int/2addr p4, v1

    .line 168
    iput p4, p2, Landroid/graphics/Rect;->left:I

    .line 170
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 173
    move-result p4

    .line 174
    add-int/2addr p4, p3

    .line 175
    div-int/2addr p4, v1

    .line 176
    sub-int/2addr p5, p4

    .line 177
    iput p5, p2, Landroid/graphics/Rect;->top:I

    .line 179
    iget p3, p2, Landroid/graphics/Rect;->left:I

    .line 181
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 184
    move-result p4

    .line 185
    add-int/2addr p4, p3

    .line 186
    iput p4, p2, Landroid/graphics/Rect;->right:I

    .line 188
    iget p3, p2, Landroid/graphics/Rect;->top:I

    .line 190
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 193
    move-result p1

    .line 194
    add-int/2addr p1, p3

    .line 195
    iput p1, p2, Landroid/graphics/Rect;->bottom:I

    .line 197
    return-void
.end method

.method R(Landroid/view/View;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 6
    iput v1, v0, Landroidx/constraintlayout/motion/widget/r;->d:F

    .line 8
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Landroidx/constraintlayout/motion/widget/o;->L:Z

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 14
    move-result v1

    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 22
    move-result v3

    .line 23
    int-to-float v3, v3

    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 27
    move-result v4

    .line 28
    int-to-float v4, v4

    .line 29
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/constraintlayout/motion/widget/r;->t(FFFF)V

    .line 32
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 34
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 37
    move-result v1

    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 41
    move-result v2

    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 45
    move-result v3

    .line 46
    int-to-float v3, v3

    .line 47
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 50
    move-result v4

    .line 51
    int-to-float v4, v4

    .line 52
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/constraintlayout/motion/widget/r;->t(FFFF)V

    .line 55
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 57
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/motion/widget/n;->o(Landroid/view/View;)V

    .line 60
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->j:Landroidx/constraintlayout/motion/widget/n;

    .line 62
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/motion/widget/n;->o(Landroid/view/View;)V

    .line 65
    return-void
.end method

.method public S(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/motion/widget/r;->b:I

    .line 5
    return-void
.end method

.method T(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/e;II)V
    .locals 6

    .prologue
    .line 1
    iget v3, p2, Landroidx/constraintlayout/widget/e;->e:I

    .line 3
    if-eqz v3, :cond_0

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->a:Landroid/graphics/Rect;

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move v4, p3

    .line 10
    move v5, p4

    .line 11
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/motion/widget/o;->Q(Landroid/graphics/Rect;Landroid/graphics/Rect;III)V

    .line 14
    iget-object p1, v0, Landroidx/constraintlayout/motion/widget/o;->a:Landroid/graphics/Rect;

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v0, p0

    .line 18
    move-object v1, p1

    .line 19
    :goto_0
    iget-object p3, v0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 21
    const/high16 p4, 0x3f800000    # 1.0f

    .line 23
    iput p4, p3, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 25
    iput p4, p3, Landroidx/constraintlayout/motion/widget/r;->d:F

    .line 27
    invoke-direct {p0, p3}, Landroidx/constraintlayout/motion/widget/o;->O(Landroidx/constraintlayout/motion/widget/r;)V

    .line 30
    iget-object p3, v0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 32
    iget p4, p1, Landroid/graphics/Rect;->left:I

    .line 34
    int-to-float p4, p4

    .line 35
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 37
    int-to-float v1, v1

    .line 38
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 41
    move-result v2

    .line 42
    int-to-float v2, v2

    .line 43
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 46
    move-result v4

    .line 47
    int-to-float v4, v4

    .line 48
    invoke-virtual {p3, p4, v1, v2, v4}, Landroidx/constraintlayout/motion/widget/r;->t(FFFF)V

    .line 51
    iget-object p3, v0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 53
    iget p4, v0, Landroidx/constraintlayout/motion/widget/o;->c:I

    .line 55
    invoke-virtual {p2, p4}, Landroidx/constraintlayout/widget/e;->q0(I)Landroidx/constraintlayout/widget/e$a;

    .line 58
    move-result-object p4

    .line 59
    invoke-virtual {p3, p4}, Landroidx/constraintlayout/motion/widget/r;->a(Landroidx/constraintlayout/widget/e$a;)V

    .line 62
    iget-object p3, v0, Landroidx/constraintlayout/motion/widget/o;->j:Landroidx/constraintlayout/motion/widget/n;

    .line 64
    iget p4, v0, Landroidx/constraintlayout/motion/widget/o;->c:I

    .line 66
    invoke-virtual {p3, p1, p2, v3, p4}, Landroidx/constraintlayout/motion/widget/n;->n(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/e;II)V

    .line 69
    return-void
.end method

.method public U(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/o;->F:I

    .line 3
    return-void
.end method

.method V(Landroid/view/View;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 6
    iput v1, v0, Landroidx/constraintlayout/motion/widget/r;->d:F

    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 11
    move-result v1

    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 15
    move-result v2

    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 19
    move-result v3

    .line 20
    int-to-float v3, v3

    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 24
    move-result v4

    .line 25
    int-to-float v4, v4

    .line 26
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/constraintlayout/motion/widget/r;->t(FFFF)V

    .line 29
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 31
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/motion/widget/n;->o(Landroid/view/View;)V

    .line 34
    return-void
.end method

.method W(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/e;II)V
    .locals 6

    .prologue
    .line 1
    iget v3, p2, Landroidx/constraintlayout/widget/e;->e:I

    .line 3
    if-eqz v3, :cond_0

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->a:Landroid/graphics/Rect;

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move v4, p3

    .line 10
    move v5, p4

    .line 11
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/motion/widget/o;->Q(Landroid/graphics/Rect;Landroid/graphics/Rect;III)V

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, p0

    .line 16
    move-object v1, p1

    .line 17
    :goto_0
    iget-object p1, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 19
    const/4 p3, 0x0

    .line 20
    iput p3, p1, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 22
    iput p3, p1, Landroidx/constraintlayout/motion/widget/r;->d:F

    .line 24
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/o;->O(Landroidx/constraintlayout/motion/widget/r;)V

    .line 27
    iget-object p1, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 29
    iget p3, v1, Landroid/graphics/Rect;->left:I

    .line 31
    int-to-float p3, p3

    .line 32
    iget p4, v1, Landroid/graphics/Rect;->top:I

    .line 34
    int-to-float p4, p4

    .line 35
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 38
    move-result v2

    .line 39
    int-to-float v2, v2

    .line 40
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 43
    move-result v4

    .line 44
    int-to-float v4, v4

    .line 45
    invoke-virtual {p1, p3, p4, v2, v4}, Landroidx/constraintlayout/motion/widget/r;->t(FFFF)V

    .line 48
    iget p1, v0, Landroidx/constraintlayout/motion/widget/o;->c:I

    .line 50
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/widget/e;->q0(I)Landroidx/constraintlayout/widget/e$a;

    .line 53
    move-result-object p1

    .line 54
    iget-object p3, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 56
    invoke-virtual {p3, p1}, Landroidx/constraintlayout/motion/widget/r;->a(Landroidx/constraintlayout/widget/e$a;)V

    .line 59
    iget-object p3, p1, Landroidx/constraintlayout/widget/e$a;->d:Landroidx/constraintlayout/widget/e$c;

    .line 61
    iget p3, p3, Landroidx/constraintlayout/widget/e$c;->g:F

    .line 63
    iput p3, v0, Landroidx/constraintlayout/motion/widget/o;->m:F

    .line 65
    iget-object p3, v0, Landroidx/constraintlayout/motion/widget/o;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 67
    iget p4, v0, Landroidx/constraintlayout/motion/widget/o;->c:I

    .line 69
    invoke-virtual {p3, v1, p2, v3, p4}, Landroidx/constraintlayout/motion/widget/n;->n(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/e;II)V

    .line 72
    iget-object p2, p1, Landroidx/constraintlayout/widget/e$a;->f:Landroidx/constraintlayout/widget/e$e;

    .line 74
    iget p2, p2, Landroidx/constraintlayout/widget/e$e;->i:I

    .line 76
    iput p2, v0, Landroidx/constraintlayout/motion/widget/o;->G:I

    .line 78
    iget-object p2, p1, Landroidx/constraintlayout/widget/e$a;->d:Landroidx/constraintlayout/widget/e$c;

    .line 80
    iget p3, p2, Landroidx/constraintlayout/widget/e$c;->k:I

    .line 82
    iput p3, v0, Landroidx/constraintlayout/motion/widget/o;->I:I

    .line 84
    iget p2, p2, Landroidx/constraintlayout/widget/e$c;->j:F

    .line 86
    iput p2, v0, Landroidx/constraintlayout/motion/widget/o;->J:F

    .line 88
    iget-object p2, v0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 90
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 93
    move-result-object p2

    .line 94
    iget-object p1, p1, Landroidx/constraintlayout/widget/e$a;->d:Landroidx/constraintlayout/widget/e$c;

    .line 96
    iget p3, p1, Landroidx/constraintlayout/widget/e$c;->m:I

    .line 98
    iget-object p4, p1, Landroidx/constraintlayout/widget/e$c;->l:Ljava/lang/String;

    .line 100
    iget p1, p1, Landroidx/constraintlayout/widget/e$c;->n:I

    .line 102
    invoke-static {p2, p3, p4, p1}, Landroidx/constraintlayout/motion/widget/o;->v(Landroid/content/Context;ILjava/lang/String;I)Landroid/view/animation/Interpolator;

    .line 105
    move-result-object p1

    .line 106
    iput-object p1, v0, Landroidx/constraintlayout/motion/widget/o;->K:Landroid/view/animation/Interpolator;

    .line 108
    return-void
.end method

.method public X(Landroidx/constraintlayout/motion/utils/e;Landroid/view/View;III)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 6
    iput v1, v0, Landroidx/constraintlayout/motion/widget/r;->d:F

    .line 8
    new-instance v0, Landroid/graphics/Rect;

    .line 10
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq p3, v1, :cond_1

    .line 17
    if-eq p3, v2, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget p4, p1, Landroidx/constraintlayout/motion/utils/e;->b:I

    .line 22
    iget v1, p1, Landroidx/constraintlayout/motion/utils/e;->d:I

    .line 24
    add-int/2addr p4, v1

    .line 25
    iget v1, p1, Landroidx/constraintlayout/motion/utils/e;->c:I

    .line 27
    iget v3, p1, Landroidx/constraintlayout/motion/utils/e;->e:I

    .line 29
    add-int/2addr v1, v3

    .line 30
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/utils/e;->c()I

    .line 33
    move-result v3

    .line 34
    add-int/2addr v3, v1

    .line 35
    div-int/2addr v3, v2

    .line 36
    sub-int/2addr p5, v3

    .line 37
    iput p5, v0, Landroid/graphics/Rect;->left:I

    .line 39
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/utils/e;->b()I

    .line 42
    move-result p5

    .line 43
    sub-int/2addr p4, p5

    .line 44
    div-int/2addr p4, v2

    .line 45
    iput p4, v0, Landroid/graphics/Rect;->top:I

    .line 47
    iget p4, v0, Landroid/graphics/Rect;->left:I

    .line 49
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/utils/e;->c()I

    .line 52
    move-result p5

    .line 53
    add-int/2addr p5, p4

    .line 54
    iput p5, v0, Landroid/graphics/Rect;->right:I

    .line 56
    iget p4, v0, Landroid/graphics/Rect;->top:I

    .line 58
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/utils/e;->b()I

    .line 61
    move-result p5

    .line 62
    add-int/2addr p5, p4

    .line 63
    iput p5, v0, Landroid/graphics/Rect;->bottom:I

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    iget p5, p1, Landroidx/constraintlayout/motion/utils/e;->b:I

    .line 68
    iget v1, p1, Landroidx/constraintlayout/motion/utils/e;->d:I

    .line 70
    add-int/2addr p5, v1

    .line 71
    iget v1, p1, Landroidx/constraintlayout/motion/utils/e;->c:I

    .line 73
    iget v3, p1, Landroidx/constraintlayout/motion/utils/e;->e:I

    .line 75
    add-int/2addr v1, v3

    .line 76
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/utils/e;->c()I

    .line 79
    move-result v3

    .line 80
    sub-int/2addr v1, v3

    .line 81
    div-int/2addr v1, v2

    .line 82
    iput v1, v0, Landroid/graphics/Rect;->left:I

    .line 84
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/utils/e;->b()I

    .line 87
    move-result v1

    .line 88
    add-int/2addr v1, p5

    .line 89
    div-int/2addr v1, v2

    .line 90
    sub-int/2addr p4, v1

    .line 91
    iput p4, v0, Landroid/graphics/Rect;->top:I

    .line 93
    iget p4, v0, Landroid/graphics/Rect;->left:I

    .line 95
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/utils/e;->c()I

    .line 98
    move-result p5

    .line 99
    add-int/2addr p5, p4

    .line 100
    iput p5, v0, Landroid/graphics/Rect;->right:I

    .line 102
    iget p4, v0, Landroid/graphics/Rect;->top:I

    .line 104
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/utils/e;->b()I

    .line 107
    move-result p5

    .line 108
    add-int/2addr p5, p4

    .line 109
    iput p5, v0, Landroid/graphics/Rect;->bottom:I

    .line 111
    :goto_0
    iget-object p4, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 113
    iget p5, v0, Landroid/graphics/Rect;->left:I

    .line 115
    int-to-float p5, p5

    .line 116
    iget v1, v0, Landroid/graphics/Rect;->top:I

    .line 118
    int-to-float v1, v1

    .line 119
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 122
    move-result v2

    .line 123
    int-to-float v2, v2

    .line 124
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 127
    move-result v3

    .line 128
    int-to-float v3, v3

    .line 129
    invoke-virtual {p4, p5, v1, v2, v3}, Landroidx/constraintlayout/motion/widget/r;->t(FFFF)V

    .line 132
    iget-object p4, p0, Landroidx/constraintlayout/motion/widget/o;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 134
    iget p1, p1, Landroidx/constraintlayout/motion/utils/e;->a:F

    .line 136
    invoke-virtual {p4, v0, p2, p3, p1}, Landroidx/constraintlayout/motion/widget/n;->m(Landroid/graphics/Rect;Landroid/view/View;IF)V

    .line 139
    return-void
.end method

.method public Y(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/motion/widget/o;->G:I

    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->H:Landroid/view/View;

    .line 6
    return-void
.end method

.method public Z(Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 6
    move-result v0

    .line 7
    iput v0, p0, Landroidx/constraintlayout/motion/widget/o;->c:I

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    move-result-object p1

    .line 13
    instance-of v0, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 19
    invoke-virtual {p1}, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->a()Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->e:Ljava/lang/String;

    .line 25
    :cond_0
    return-void
.end method

.method public a(Landroidx/constraintlayout/motion/widget/f;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public a0(IIFJ)V
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Ljava/util/HashSet;

    .line 5
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 8
    new-instance v1, Ljava/util/HashSet;

    .line 10
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 13
    new-instance v2, Ljava/util/HashSet;

    .line 15
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 18
    new-instance v3, Ljava/util/HashSet;

    .line 20
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 23
    new-instance v4, Ljava/util/HashMap;

    .line 25
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 28
    iget v5, v0, Landroidx/constraintlayout/motion/widget/o;->F:I

    .line 30
    sget v6, Landroidx/constraintlayout/motion/widget/f;->f:I

    .line 32
    if-eq v5, v6, :cond_0

    .line 34
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 36
    iput v5, v6, Landroidx/constraintlayout/motion/widget/r;->k:I

    .line 38
    :cond_0
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 40
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->j:Landroidx/constraintlayout/motion/widget/n;

    .line 42
    invoke-virtual {v5, v6, v2}, Landroidx/constraintlayout/motion/widget/n;->f(Landroidx/constraintlayout/motion/widget/n;Ljava/util/HashSet;)V

    .line 45
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 47
    const/4 v6, 0x0

    .line 48
    if-eqz v5, :cond_7

    .line 50
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 53
    move-result v8

    .line 54
    move v10, v6

    .line 55
    const/4 v9, 0x0

    .line 56
    :cond_1
    :goto_0
    if-ge v10, v8, :cond_8

    .line 58
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v11

    .line 62
    add-int/lit8 v10, v10, 0x1

    .line 64
    check-cast v11, Landroidx/constraintlayout/motion/widget/f;

    .line 66
    instance-of v12, v11, Landroidx/constraintlayout/motion/widget/j;

    .line 68
    if-eqz v12, :cond_2

    .line 70
    move-object/from16 v16, v11

    .line 72
    check-cast v16, Landroidx/constraintlayout/motion/widget/j;

    .line 74
    new-instance v13, Landroidx/constraintlayout/motion/widget/r;

    .line 76
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 78
    iget-object v12, v0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 80
    move/from16 v14, p1

    .line 82
    move/from16 v15, p2

    .line 84
    move-object/from16 v17, v11

    .line 86
    move-object/from16 v18, v12

    .line 88
    invoke-direct/range {v13 .. v18}, Landroidx/constraintlayout/motion/widget/r;-><init>(IILandroidx/constraintlayout/motion/widget/j;Landroidx/constraintlayout/motion/widget/r;Landroidx/constraintlayout/motion/widget/r;)V

    .line 91
    move-object/from16 v11, v16

    .line 93
    invoke-direct {v0, v13}, Landroidx/constraintlayout/motion/widget/o;->K(Landroidx/constraintlayout/motion/widget/r;)V

    .line 96
    iget v11, v11, Landroidx/constraintlayout/motion/widget/k;->D:I

    .line 98
    sget v12, Landroidx/constraintlayout/motion/widget/f;->f:I

    .line 100
    if-eq v11, v12, :cond_1

    .line 102
    iput v11, v0, Landroidx/constraintlayout/motion/widget/o;->f:I

    .line 104
    goto :goto_0

    .line 105
    :cond_2
    instance-of v12, v11, Landroidx/constraintlayout/motion/widget/h;

    .line 107
    if-eqz v12, :cond_3

    .line 109
    invoke-virtual {v11, v3}, Landroidx/constraintlayout/motion/widget/f;->d(Ljava/util/HashSet;)V

    .line 112
    goto :goto_0

    .line 113
    :cond_3
    instance-of v12, v11, Landroidx/constraintlayout/motion/widget/l;

    .line 115
    if-eqz v12, :cond_4

    .line 117
    invoke-virtual {v11, v1}, Landroidx/constraintlayout/motion/widget/f;->d(Ljava/util/HashSet;)V

    .line 120
    goto :goto_0

    .line 121
    :cond_4
    instance-of v12, v11, Landroidx/constraintlayout/motion/widget/m;

    .line 123
    if-eqz v12, :cond_6

    .line 125
    if-nez v9, :cond_5

    .line 127
    new-instance v9, Ljava/util/ArrayList;

    .line 129
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 132
    :cond_5
    check-cast v11, Landroidx/constraintlayout/motion/widget/m;

    .line 134
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    goto :goto_0

    .line 138
    :cond_6
    invoke-virtual {v11, v4}, Landroidx/constraintlayout/motion/widget/f;->i(Ljava/util/HashMap;)V

    .line 141
    invoke-virtual {v11, v2}, Landroidx/constraintlayout/motion/widget/f;->d(Ljava/util/HashSet;)V

    .line 144
    goto :goto_0

    .line 145
    :cond_7
    const/4 v9, 0x0

    .line 146
    :cond_8
    if-eqz v9, :cond_9

    .line 148
    new-array v5, v6, [Landroidx/constraintlayout/motion/widget/m;

    .line 150
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 153
    move-result-object v5

    .line 154
    check-cast v5, [Landroidx/constraintlayout/motion/widget/m;

    .line 156
    iput-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->E:[Landroidx/constraintlayout/motion/widget/m;

    .line 158
    :cond_9
    invoke-virtual {v2}, Ljava/util/HashSet;->isEmpty()Z

    .line 161
    move-result v5

    .line 162
    const/4 v8, 0x1

    .line 163
    const-string v9, ","

    .line 165
    const-string v10, "CUSTOM,"

    .line 167
    if-nez v5, :cond_14

    .line 169
    new-instance v5, Ljava/util/HashMap;

    .line 171
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 174
    iput-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 176
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 179
    move-result-object v5

    .line 180
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 183
    move-result v11

    .line 184
    if-eqz v11, :cond_f

    .line 186
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 189
    move-result-object v11

    .line 190
    check-cast v11, Ljava/lang/String;

    .line 192
    invoke-virtual {v11, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 195
    move-result v12

    .line 196
    if-eqz v12, :cond_d

    .line 198
    new-instance v12, Landroid/util/SparseArray;

    .line 200
    invoke-direct {v12}, Landroid/util/SparseArray;-><init>()V

    .line 203
    invoke-virtual {v11, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 206
    move-result-object v13

    .line 207
    aget-object v13, v13, v8

    .line 209
    iget-object v14, v0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 211
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 214
    move-result v15

    .line 215
    move v7, v6

    .line 216
    :goto_2
    if-ge v7, v15, :cond_c

    .line 218
    invoke-virtual {v14, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 221
    move-result-object v16

    .line 222
    add-int/lit8 v7, v7, 0x1

    .line 224
    move/from16 p1, v8

    .line 226
    move-object/from16 v8, v16

    .line 228
    check-cast v8, Landroidx/constraintlayout/motion/widget/f;

    .line 230
    iget-object v6, v8, Landroidx/constraintlayout/motion/widget/f;->e:Ljava/util/HashMap;

    .line 232
    if-nez v6, :cond_b

    .line 234
    :cond_a
    :goto_3
    move/from16 v8, p1

    .line 236
    const/4 v6, 0x0

    .line 237
    goto :goto_2

    .line 238
    :cond_b
    invoke-virtual {v6, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 241
    move-result-object v6

    .line 242
    check-cast v6, Landroidx/constraintlayout/widget/a;

    .line 244
    if-eqz v6, :cond_a

    .line 246
    iget v8, v8, Landroidx/constraintlayout/motion/widget/f;->a:I

    .line 248
    invoke-virtual {v12, v8, v6}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 251
    goto :goto_3

    .line 252
    :cond_c
    move/from16 p1, v8

    .line 254
    new-instance v6, Landroidx/constraintlayout/motion/utils/d$b;

    .line 256
    invoke-direct {v6, v11, v12}, Landroidx/constraintlayout/motion/utils/d$b;-><init>(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 259
    goto :goto_4

    .line 260
    :cond_d
    move/from16 p1, v8

    .line 262
    invoke-static {v11}, Landroidx/constraintlayout/motion/utils/d;->l(Ljava/lang/String;)Landroidx/constraintlayout/motion/utils/d;

    .line 265
    move-result-object v6

    .line 266
    :goto_4
    if-nez v6, :cond_e

    .line 268
    :goto_5
    move/from16 v8, p1

    .line 270
    const/4 v6, 0x0

    .line 271
    goto :goto_1

    .line 272
    :cond_e
    invoke-virtual {v6, v11}, Landroidx/constraintlayout/core/motion/utils/o;->i(Ljava/lang/String;)V

    .line 275
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 277
    invoke-virtual {v7, v11, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 280
    goto :goto_5

    .line 281
    :cond_f
    move/from16 p1, v8

    .line 283
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 285
    if-eqz v5, :cond_11

    .line 287
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 290
    move-result v6

    .line 291
    const/4 v7, 0x0

    .line 292
    :cond_10
    :goto_6
    if-ge v7, v6, :cond_11

    .line 294
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 297
    move-result-object v8

    .line 298
    add-int/lit8 v7, v7, 0x1

    .line 300
    check-cast v8, Landroidx/constraintlayout/motion/widget/f;

    .line 302
    instance-of v11, v8, Landroidx/constraintlayout/motion/widget/g;

    .line 304
    if-eqz v11, :cond_10

    .line 306
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 308
    invoke-virtual {v8, v11}, Landroidx/constraintlayout/motion/widget/f;->a(Ljava/util/HashMap;)V

    .line 311
    goto :goto_6

    .line 312
    :cond_11
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 314
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 316
    const/4 v7, 0x0

    .line 317
    invoke-virtual {v5, v6, v7}, Landroidx/constraintlayout/motion/widget/n;->a(Ljava/util/HashMap;I)V

    .line 320
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->j:Landroidx/constraintlayout/motion/widget/n;

    .line 322
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 324
    const/16 v7, 0x64

    .line 326
    invoke-virtual {v5, v6, v7}, Landroidx/constraintlayout/motion/widget/n;->a(Ljava/util/HashMap;I)V

    .line 329
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 331
    invoke-virtual {v5}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 334
    move-result-object v5

    .line 335
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 338
    move-result-object v5

    .line 339
    :cond_12
    :goto_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 342
    move-result v6

    .line 343
    if-eqz v6, :cond_15

    .line 345
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 348
    move-result-object v6

    .line 349
    check-cast v6, Ljava/lang/String;

    .line 351
    invoke-virtual {v4, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 354
    move-result v7

    .line 355
    if-eqz v7, :cond_13

    .line 357
    invoke-virtual {v4, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 360
    move-result-object v7

    .line 361
    check-cast v7, Ljava/lang/Integer;

    .line 363
    if-eqz v7, :cond_13

    .line 365
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 368
    move-result v7

    .line 369
    goto :goto_8

    .line 370
    :cond_13
    const/4 v7, 0x0

    .line 371
    :goto_8
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 373
    invoke-virtual {v8, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 376
    move-result-object v6

    .line 377
    check-cast v6, Landroidx/constraintlayout/core/motion/utils/o;

    .line 379
    if-eqz v6, :cond_12

    .line 381
    invoke-virtual {v6, v7}, Landroidx/constraintlayout/core/motion/utils/o;->j(I)V

    .line 384
    goto :goto_7

    .line 385
    :cond_14
    move/from16 p1, v8

    .line 387
    :cond_15
    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    .line 390
    move-result v5

    .line 391
    if-nez v5, :cond_21

    .line 393
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->B:Ljava/util/HashMap;

    .line 395
    if-nez v5, :cond_16

    .line 397
    new-instance v5, Ljava/util/HashMap;

    .line 399
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 402
    iput-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->B:Ljava/util/HashMap;

    .line 404
    :cond_16
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 407
    move-result-object v1

    .line 408
    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 411
    move-result v5

    .line 412
    if-eqz v5, :cond_1d

    .line 414
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 417
    move-result-object v5

    .line 418
    check-cast v5, Ljava/lang/String;

    .line 420
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->B:Ljava/util/HashMap;

    .line 422
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 425
    move-result v6

    .line 426
    if-eqz v6, :cond_17

    .line 428
    goto :goto_9

    .line 429
    :cond_17
    invoke-virtual {v5, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 432
    move-result v6

    .line 433
    if-eqz v6, :cond_1b

    .line 435
    new-instance v6, Landroid/util/SparseArray;

    .line 437
    invoke-direct {v6}, Landroid/util/SparseArray;-><init>()V

    .line 440
    invoke-virtual {v5, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 443
    move-result-object v7

    .line 444
    aget-object v7, v7, p1

    .line 446
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 448
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 451
    move-result v11

    .line 452
    const/4 v12, 0x0

    .line 453
    :cond_18
    :goto_a
    if-ge v12, v11, :cond_1a

    .line 455
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 458
    move-result-object v13

    .line 459
    add-int/lit8 v12, v12, 0x1

    .line 461
    check-cast v13, Landroidx/constraintlayout/motion/widget/f;

    .line 463
    iget-object v14, v13, Landroidx/constraintlayout/motion/widget/f;->e:Ljava/util/HashMap;

    .line 465
    if-nez v14, :cond_19

    .line 467
    goto :goto_a

    .line 468
    :cond_19
    invoke-virtual {v14, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 471
    move-result-object v14

    .line 472
    check-cast v14, Landroidx/constraintlayout/widget/a;

    .line 474
    if-eqz v14, :cond_18

    .line 476
    iget v13, v13, Landroidx/constraintlayout/motion/widget/f;->a:I

    .line 478
    invoke-virtual {v6, v13, v14}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 481
    goto :goto_a

    .line 482
    :cond_1a
    new-instance v7, Landroidx/constraintlayout/motion/utils/f$b;

    .line 484
    invoke-direct {v7, v5, v6}, Landroidx/constraintlayout/motion/utils/f$b;-><init>(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 487
    move-object v8, v7

    .line 488
    move-wide/from16 v6, p4

    .line 490
    goto :goto_b

    .line 491
    :cond_1b
    move-wide/from16 v6, p4

    .line 493
    invoke-static {v5, v6, v7}, Landroidx/constraintlayout/motion/utils/f;->i(Ljava/lang/String;J)Landroidx/constraintlayout/motion/utils/f;

    .line 496
    move-result-object v8

    .line 497
    :goto_b
    if-nez v8, :cond_1c

    .line 499
    goto :goto_9

    .line 500
    :cond_1c
    invoke-virtual {v8, v5}, Landroidx/constraintlayout/core/motion/utils/t;->e(Ljava/lang/String;)V

    .line 503
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/o;->B:Ljava/util/HashMap;

    .line 505
    invoke-virtual {v11, v5, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 508
    goto :goto_9

    .line 509
    :cond_1d
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 511
    if-eqz v1, :cond_1f

    .line 513
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 516
    move-result v5

    .line 517
    const/4 v6, 0x0

    .line 518
    :cond_1e
    :goto_c
    if-ge v6, v5, :cond_1f

    .line 520
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 523
    move-result-object v7

    .line 524
    add-int/lit8 v6, v6, 0x1

    .line 526
    check-cast v7, Landroidx/constraintlayout/motion/widget/f;

    .line 528
    instance-of v8, v7, Landroidx/constraintlayout/motion/widget/l;

    .line 530
    if-eqz v8, :cond_1e

    .line 532
    check-cast v7, Landroidx/constraintlayout/motion/widget/l;

    .line 534
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/o;->B:Ljava/util/HashMap;

    .line 536
    invoke-virtual {v7, v8}, Landroidx/constraintlayout/motion/widget/l;->W(Ljava/util/HashMap;)V

    .line 539
    goto :goto_c

    .line 540
    :cond_1f
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->B:Ljava/util/HashMap;

    .line 542
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 545
    move-result-object v1

    .line 546
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 549
    move-result-object v1

    .line 550
    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 553
    move-result v5

    .line 554
    if-eqz v5, :cond_21

    .line 556
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 559
    move-result-object v5

    .line 560
    check-cast v5, Ljava/lang/String;

    .line 562
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 565
    move-result v6

    .line 566
    if-eqz v6, :cond_20

    .line 568
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 571
    move-result-object v6

    .line 572
    check-cast v6, Ljava/lang/Integer;

    .line 574
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 577
    move-result v6

    .line 578
    goto :goto_e

    .line 579
    :cond_20
    const/4 v6, 0x0

    .line 580
    :goto_e
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/o;->B:Ljava/util/HashMap;

    .line 582
    invoke-virtual {v7, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 585
    move-result-object v5

    .line 586
    check-cast v5, Landroidx/constraintlayout/motion/utils/f;

    .line 588
    invoke-virtual {v5, v6}, Landroidx/constraintlayout/core/motion/utils/t;->f(I)V

    .line 591
    goto :goto_d

    .line 592
    :cond_21
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 594
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 597
    move-result v1

    .line 598
    add-int/lit8 v4, v1, 0x2

    .line 600
    new-array v5, v4, [Landroidx/constraintlayout/motion/widget/r;

    .line 602
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 604
    const/4 v7, 0x0

    .line 605
    aput-object v6, v5, v7

    .line 607
    add-int/lit8 v1, v1, 0x1

    .line 609
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 611
    aput-object v6, v5, v1

    .line 613
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 615
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 618
    move-result v1

    .line 619
    if-lez v1, :cond_22

    .line 621
    iget v1, v0, Landroidx/constraintlayout/motion/widget/o;->f:I

    .line 623
    const/4 v6, -0x1

    .line 624
    if-ne v1, v6, :cond_22

    .line 626
    iput v7, v0, Landroidx/constraintlayout/motion/widget/o;->f:I

    .line 628
    :cond_22
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 630
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 633
    move-result v6

    .line 634
    move/from16 v8, p1

    .line 636
    const/4 v7, 0x0

    .line 637
    :goto_f
    if-ge v7, v6, :cond_23

    .line 639
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 642
    move-result-object v9

    .line 643
    add-int/lit8 v7, v7, 0x1

    .line 645
    check-cast v9, Landroidx/constraintlayout/motion/widget/r;

    .line 647
    add-int/lit8 v11, v8, 0x1

    .line 649
    aput-object v9, v5, v8

    .line 651
    move v8, v11

    .line 652
    goto :goto_f

    .line 653
    :cond_23
    new-instance v1, Ljava/util/HashSet;

    .line 655
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 658
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 660
    iget-object v6, v6, Landroidx/constraintlayout/motion/widget/r;->o:Ljava/util/LinkedHashMap;

    .line 662
    invoke-virtual {v6}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 665
    move-result-object v6

    .line 666
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 669
    move-result-object v6

    .line 670
    :cond_24
    :goto_10
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 673
    move-result v7

    .line 674
    if-eqz v7, :cond_25

    .line 676
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 679
    move-result-object v7

    .line 680
    check-cast v7, Ljava/lang/String;

    .line 682
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 684
    iget-object v8, v8, Landroidx/constraintlayout/motion/widget/r;->o:Ljava/util/LinkedHashMap;

    .line 686
    invoke-virtual {v8, v7}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 689
    move-result v8

    .line 690
    if-eqz v8, :cond_24

    .line 692
    new-instance v8, Ljava/lang/StringBuilder;

    .line 694
    invoke-direct {v8, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 697
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 700
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 703
    move-result-object v8

    .line 704
    invoke-virtual {v2, v8}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 707
    move-result v8

    .line 708
    if-nez v8, :cond_24

    .line 710
    invoke-virtual {v1, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 713
    goto :goto_10

    .line 714
    :cond_25
    const/4 v7, 0x0

    .line 715
    new-array v2, v7, [Ljava/lang/String;

    .line 717
    invoke-virtual {v1, v2}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 720
    move-result-object v1

    .line 721
    check-cast v1, [Ljava/lang/String;

    .line 723
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->u:[Ljava/lang/String;

    .line 725
    array-length v1, v1

    .line 726
    new-array v1, v1, [I

    .line 728
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->v:[I

    .line 730
    const/4 v1, 0x0

    .line 731
    :goto_11
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->u:[Ljava/lang/String;

    .line 733
    array-length v6, v2

    .line 734
    if-ge v1, v6, :cond_28

    .line 736
    aget-object v2, v2, v1

    .line 738
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->v:[I

    .line 740
    const/16 v16, 0x0

    .line 742
    aput v16, v6, v1

    .line 744
    const/4 v6, 0x0

    .line 745
    :goto_12
    if-ge v6, v4, :cond_27

    .line 747
    aget-object v7, v5, v6

    .line 749
    iget-object v7, v7, Landroidx/constraintlayout/motion/widget/r;->o:Ljava/util/LinkedHashMap;

    .line 751
    invoke-virtual {v7, v2}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 754
    move-result v7

    .line 755
    if-eqz v7, :cond_26

    .line 757
    aget-object v7, v5, v6

    .line 759
    iget-object v7, v7, Landroidx/constraintlayout/motion/widget/r;->o:Ljava/util/LinkedHashMap;

    .line 761
    invoke-virtual {v7, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 764
    move-result-object v7

    .line 765
    check-cast v7, Landroidx/constraintlayout/widget/a;

    .line 767
    if-eqz v7, :cond_26

    .line 769
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->v:[I

    .line 771
    aget v6, v2, v1

    .line 773
    invoke-virtual {v7}, Landroidx/constraintlayout/widget/a;->p()I

    .line 776
    move-result v7

    .line 777
    add-int/2addr v7, v6

    .line 778
    aput v7, v2, v1

    .line 780
    goto :goto_13

    .line 781
    :cond_26
    add-int/lit8 v6, v6, 0x1

    .line 783
    goto :goto_12

    .line 784
    :cond_27
    :goto_13
    add-int/lit8 v1, v1, 0x1

    .line 786
    goto :goto_11

    .line 787
    :cond_28
    const/16 v16, 0x0

    .line 789
    aget-object v1, v5, v16

    .line 791
    iget v1, v1, Landroidx/constraintlayout/motion/widget/r;->k:I

    .line 793
    sget v6, Landroidx/constraintlayout/motion/widget/f;->f:I

    .line 795
    if-eq v1, v6, :cond_29

    .line 797
    move/from16 v1, p1

    .line 799
    goto :goto_14

    .line 800
    :cond_29
    const/4 v1, 0x0

    .line 801
    :goto_14
    array-length v2, v2

    .line 802
    const/16 v6, 0x12

    .line 804
    add-int/2addr v6, v2

    .line 805
    new-array v2, v6, [Z

    .line 807
    move/from16 v7, p1

    .line 809
    :goto_15
    if-ge v7, v4, :cond_2a

    .line 811
    aget-object v8, v5, v7

    .line 813
    add-int/lit8 v9, v7, -0x1

    .line 815
    aget-object v9, v5, v9

    .line 817
    iget-object v10, v0, Landroidx/constraintlayout/motion/widget/o;->u:[Ljava/lang/String;

    .line 819
    invoke-virtual {v8, v9, v2, v10, v1}, Landroidx/constraintlayout/motion/widget/r;->e(Landroidx/constraintlayout/motion/widget/r;[Z[Ljava/lang/String;Z)V

    .line 822
    add-int/lit8 v7, v7, 0x1

    .line 824
    goto :goto_15

    .line 825
    :cond_2a
    move/from16 v7, p1

    .line 827
    const/4 v1, 0x0

    .line 828
    :goto_16
    if-ge v7, v6, :cond_2c

    .line 830
    aget-boolean v8, v2, v7

    .line 832
    if-eqz v8, :cond_2b

    .line 834
    add-int/lit8 v1, v1, 0x1

    .line 836
    :cond_2b
    add-int/lit8 v7, v7, 0x1

    .line 838
    goto :goto_16

    .line 839
    :cond_2c
    new-array v7, v1, [I

    .line 841
    iput-object v7, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 843
    const/4 v7, 0x2

    .line 844
    invoke-static {v7, v1}, Ljava/lang/Math;->max(II)I

    .line 847
    move-result v1

    .line 848
    new-array v8, v1, [D

    .line 850
    iput-object v8, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 852
    new-array v1, v1, [D

    .line 854
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 856
    move/from16 v8, p1

    .line 858
    const/4 v1, 0x0

    .line 859
    :goto_17
    if-ge v8, v6, :cond_2e

    .line 861
    aget-boolean v9, v2, v8

    .line 863
    if-eqz v9, :cond_2d

    .line 865
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 867
    add-int/lit8 v10, v1, 0x1

    .line 869
    aput v8, v9, v1

    .line 871
    move v1, v10

    .line 872
    :cond_2d
    add-int/lit8 v8, v8, 0x1

    .line 874
    goto :goto_17

    .line 875
    :cond_2e
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 877
    array-length v1, v1

    .line 878
    new-array v2, v7, [I

    .line 880
    aput v1, v2, p1

    .line 882
    const/16 v16, 0x0

    .line 884
    aput v4, v2, v16

    .line 886
    sget-object v1, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 888
    invoke-static {v1, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 891
    move-result-object v2

    .line 892
    check-cast v2, [[D

    .line 894
    new-array v6, v4, [D

    .line 896
    const/4 v8, 0x0

    .line 897
    :goto_18
    if-ge v8, v4, :cond_2f

    .line 899
    aget-object v9, v5, v8

    .line 901
    aget-object v10, v2, v8

    .line 903
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 905
    invoke-virtual {v9, v10, v11}, Landroidx/constraintlayout/motion/widget/r;->f([D[I)V

    .line 908
    aget-object v9, v5, v8

    .line 910
    iget v9, v9, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 912
    float-to-double v9, v9

    .line 913
    aput-wide v9, v6, v8

    .line 915
    add-int/lit8 v8, v8, 0x1

    .line 917
    goto :goto_18

    .line 918
    :cond_2f
    const/4 v8, 0x0

    .line 919
    :goto_19
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 921
    array-length v10, v9

    .line 922
    if-ge v8, v10, :cond_31

    .line 924
    aget v9, v9, v8

    .line 926
    sget-object v10, Landroidx/constraintlayout/motion/widget/r;->F:[Ljava/lang/String;

    .line 928
    array-length v10, v10

    .line 929
    if-ge v9, v10, :cond_30

    .line 931
    new-instance v9, Ljava/lang/StringBuilder;

    .line 933
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 936
    sget-object v10, Landroidx/constraintlayout/motion/widget/r;->F:[Ljava/lang/String;

    .line 938
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 940
    aget v11, v11, v8

    .line 942
    aget-object v10, v10, v11

    .line 944
    const-string v11, " ["

    .line 946
    invoke-static {v9, v10, v11}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 949
    move-result-object v9

    .line 950
    const/4 v10, 0x0

    .line 951
    :goto_1a
    if-ge v10, v4, :cond_30

    .line 953
    invoke-static {v9}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 956
    move-result-object v9

    .line 957
    aget-object v11, v2, v10

    .line 959
    aget-wide v12, v11, v8

    .line 961
    invoke-virtual {v9, v12, v13}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 964
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 967
    move-result-object v9

    .line 968
    add-int/lit8 v10, v10, 0x1

    .line 970
    goto :goto_1a

    .line 971
    :cond_30
    add-int/lit8 v8, v8, 0x1

    .line 973
    goto :goto_19

    .line 974
    :cond_31
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/o;->u:[Ljava/lang/String;

    .line 976
    array-length v8, v8

    .line 977
    add-int/lit8 v8, v8, 0x1

    .line 979
    new-array v8, v8, [Landroidx/constraintlayout/core/motion/utils/b;

    .line 981
    iput-object v8, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 983
    const/4 v8, 0x0

    .line 984
    :goto_1b
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/o;->u:[Ljava/lang/String;

    .line 986
    array-length v10, v9

    .line 987
    if-ge v8, v10, :cond_35

    .line 989
    aget-object v9, v9, v8

    .line 991
    const/4 v10, 0x0

    .line 992
    const/4 v11, 0x0

    .line 993
    const/4 v12, 0x0

    .line 994
    const/4 v13, 0x0

    .line 995
    :goto_1c
    if-ge v10, v4, :cond_34

    .line 997
    aget-object v14, v5, v10

    .line 999
    invoke-virtual {v14, v9}, Landroidx/constraintlayout/motion/widget/r;->n(Ljava/lang/String;)Z

    .line 1002
    move-result v14

    .line 1003
    if-eqz v14, :cond_33

    .line 1005
    if-nez v13, :cond_32

    .line 1007
    new-array v12, v4, [D

    .line 1009
    aget-object v13, v5, v10

    .line 1011
    invoke-virtual {v13, v9}, Landroidx/constraintlayout/motion/widget/r;->l(Ljava/lang/String;)I

    .line 1014
    move-result v13

    .line 1015
    new-array v14, v7, [I

    .line 1017
    aput v13, v14, p1

    .line 1019
    const/4 v15, 0x0

    .line 1020
    aput v4, v14, v15

    .line 1022
    invoke-static {v1, v14}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 1025
    move-result-object v13

    .line 1026
    check-cast v13, [[D

    .line 1028
    goto :goto_1d

    .line 1029
    :cond_32
    const/4 v15, 0x0

    .line 1030
    :goto_1d
    aget-object v14, v5, v10

    .line 1032
    iget v7, v14, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 1034
    move/from16 v17, v8

    .line 1036
    float-to-double v7, v7

    .line 1037
    aput-wide v7, v12, v11

    .line 1039
    aget-object v7, v13, v11

    .line 1041
    invoke-virtual {v14, v9, v7, v15}, Landroidx/constraintlayout/motion/widget/r;->k(Ljava/lang/String;[DI)I

    .line 1044
    add-int/lit8 v11, v11, 0x1

    .line 1046
    goto :goto_1e

    .line 1047
    :cond_33
    move/from16 v17, v8

    .line 1049
    :goto_1e
    add-int/lit8 v10, v10, 0x1

    .line 1051
    move/from16 v8, v17

    .line 1053
    const/4 v7, 0x2

    .line 1054
    goto :goto_1c

    .line 1055
    :cond_34
    move/from16 v17, v8

    .line 1057
    invoke-static {v12, v11}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 1060
    move-result-object v7

    .line 1061
    invoke-static {v13, v11}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 1064
    move-result-object v8

    .line 1065
    check-cast v8, [[D

    .line 1067
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 1069
    add-int/lit8 v10, v17, 0x1

    .line 1071
    iget v11, v0, Landroidx/constraintlayout/motion/widget/o;->f:I

    .line 1073
    invoke-static {v11, v7, v8}, Landroidx/constraintlayout/core/motion/utils/b;->a(I[D[[D)Landroidx/constraintlayout/core/motion/utils/b;

    .line 1076
    move-result-object v7

    .line 1077
    aput-object v7, v9, v10

    .line 1079
    move v8, v10

    .line 1080
    const/4 v7, 0x2

    .line 1081
    goto :goto_1b

    .line 1082
    :cond_35
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 1084
    iget v8, v0, Landroidx/constraintlayout/motion/widget/o;->f:I

    .line 1086
    invoke-static {v8, v6, v2}, Landroidx/constraintlayout/core/motion/utils/b;->a(I[D[[D)Landroidx/constraintlayout/core/motion/utils/b;

    .line 1089
    move-result-object v2

    .line 1090
    const/16 v16, 0x0

    .line 1092
    aput-object v2, v7, v16

    .line 1094
    aget-object v2, v5, v16

    .line 1096
    iget v2, v2, Landroidx/constraintlayout/motion/widget/r;->k:I

    .line 1098
    sget v6, Landroidx/constraintlayout/motion/widget/f;->f:I

    .line 1100
    if-eq v2, v6, :cond_37

    .line 1102
    new-array v2, v4, [I

    .line 1104
    new-array v6, v4, [D

    .line 1106
    const/4 v7, 0x2

    .line 1107
    new-array v8, v7, [I

    .line 1109
    aput v7, v8, p1

    .line 1111
    aput v4, v8, v16

    .line 1113
    invoke-static {v1, v8}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 1116
    move-result-object v1

    .line 1117
    check-cast v1, [[D

    .line 1119
    const/4 v7, 0x0

    .line 1120
    :goto_1f
    if-ge v7, v4, :cond_36

    .line 1122
    aget-object v8, v5, v7

    .line 1124
    iget v9, v8, Landroidx/constraintlayout/motion/widget/r;->k:I

    .line 1126
    aput v9, v2, v7

    .line 1128
    iget v9, v8, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 1130
    float-to-double v9, v9

    .line 1131
    aput-wide v9, v6, v7

    .line 1133
    aget-object v9, v1, v7

    .line 1135
    iget v10, v8, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 1137
    float-to-double v10, v10

    .line 1138
    const/16 v16, 0x0

    .line 1140
    aput-wide v10, v9, v16

    .line 1142
    iget v8, v8, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 1144
    float-to-double v10, v8

    .line 1145
    aput-wide v10, v9, p1

    .line 1147
    add-int/lit8 v7, v7, 0x1

    .line 1149
    goto :goto_1f

    .line 1150
    :cond_36
    const/16 v16, 0x0

    .line 1152
    new-instance v4, Landroidx/constraintlayout/core/motion/utils/a;

    .line 1154
    invoke-direct {v4, v2, v6, v1}, Landroidx/constraintlayout/core/motion/utils/a;-><init>([I[D[[D)V

    .line 1157
    iput-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->l:Landroidx/constraintlayout/core/motion/utils/b;

    .line 1159
    :cond_37
    new-instance v1, Ljava/util/HashMap;

    .line 1161
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 1164
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 1166
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 1168
    if-eqz v1, :cond_3d

    .line 1170
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 1173
    move-result-object v1

    .line 1174
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 1176
    :goto_20
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1179
    move-result v3

    .line 1180
    if-eqz v3, :cond_3a

    .line 1182
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1185
    move-result-object v3

    .line 1186
    check-cast v3, Ljava/lang/String;

    .line 1188
    invoke-static {v3}, Landroidx/constraintlayout/motion/utils/c;->l(Ljava/lang/String;)Landroidx/constraintlayout/motion/utils/c;

    .line 1191
    move-result-object v4

    .line 1192
    if-nez v4, :cond_38

    .line 1194
    goto :goto_20

    .line 1195
    :cond_38
    invoke-virtual {v4}, Landroidx/constraintlayout/core/motion/utils/h;->k()Z

    .line 1198
    move-result v5

    .line 1199
    if-eqz v5, :cond_39

    .line 1201
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 1204
    move-result v5

    .line 1205
    if-eqz v5, :cond_39

    .line 1207
    invoke-direct {v0}, Landroidx/constraintlayout/motion/widget/o;->D()F

    .line 1210
    move-result v2

    .line 1211
    :cond_39
    invoke-virtual {v4, v3}, Landroidx/constraintlayout/core/motion/utils/h;->i(Ljava/lang/String;)V

    .line 1214
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 1216
    invoke-virtual {v5, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1219
    goto :goto_20

    .line 1220
    :cond_3a
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 1222
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1225
    move-result v3

    .line 1226
    move/from16 v6, v16

    .line 1228
    :cond_3b
    :goto_21
    if-ge v6, v3, :cond_3c

    .line 1230
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1233
    move-result-object v4

    .line 1234
    add-int/lit8 v6, v6, 0x1

    .line 1236
    check-cast v4, Landroidx/constraintlayout/motion/widget/f;

    .line 1238
    instance-of v5, v4, Landroidx/constraintlayout/motion/widget/h;

    .line 1240
    if-eqz v5, :cond_3b

    .line 1242
    check-cast v4, Landroidx/constraintlayout/motion/widget/h;

    .line 1244
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 1246
    invoke-virtual {v4, v5}, Landroidx/constraintlayout/motion/widget/h;->a0(Ljava/util/HashMap;)V

    .line 1249
    goto :goto_21

    .line 1250
    :cond_3c
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 1252
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 1255
    move-result-object v1

    .line 1256
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1259
    move-result-object v1

    .line 1260
    :goto_22
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1263
    move-result v3

    .line 1264
    if-eqz v3, :cond_3d

    .line 1266
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1269
    move-result-object v3

    .line 1270
    check-cast v3, Landroidx/constraintlayout/motion/utils/c;

    .line 1272
    invoke-virtual {v3, v2}, Landroidx/constraintlayout/core/motion/utils/h;->j(F)V

    .line 1275
    goto :goto_22

    .line 1276
    :cond_3d
    return-void
.end method

.method b(Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/motion/widget/f;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 6
    return-void
.end method

.method public b0(Landroidx/constraintlayout/motion/widget/o;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget-object v1, p1, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 5
    invoke-virtual {v0, p1, v1}, Landroidx/constraintlayout/motion/widget/r;->w(Landroidx/constraintlayout/motion/widget/o;Landroidx/constraintlayout/motion/widget/r;)V

    .line 8
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 10
    iget-object v1, p1, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 12
    invoke-virtual {v0, p1, v1}, Landroidx/constraintlayout/motion/widget/r;->w(Landroidx/constraintlayout/motion/widget/o;Landroidx/constraintlayout/motion/widget/r;)V

    .line 15
    return-void
.end method

.method c([FI)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    add-int/lit8 v2, v1, -0x1

    .line 7
    int-to-float v2, v2

    .line 8
    const/high16 v3, 0x3f800000    # 1.0f

    .line 10
    div-float v2, v3, v2

    .line 12
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 14
    const-string v5, "translationX"

    .line 16
    if-nez v4, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Landroidx/constraintlayout/core/motion/utils/o;

    .line 25
    :goto_0
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 27
    const-string v6, "translationY"

    .line 29
    if-nez v4, :cond_1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {v4, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    move-result-object v4

    .line 36
    check-cast v4, Landroidx/constraintlayout/core/motion/utils/o;

    .line 38
    :goto_1
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 40
    if-nez v4, :cond_2

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Landroidx/constraintlayout/motion/utils/c;

    .line 49
    :goto_2
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 51
    if-nez v4, :cond_3

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    invoke-virtual {v4, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    move-result-object v4

    .line 58
    check-cast v4, Landroidx/constraintlayout/motion/utils/c;

    .line 60
    :goto_3
    const/4 v5, 0x0

    .line 61
    :goto_4
    if-ge v5, v1, :cond_c

    .line 63
    int-to-float v6, v5

    .line 64
    mul-float/2addr v6, v2

    .line 65
    iget v7, v0, Landroidx/constraintlayout/motion/widget/o;->o:F

    .line 67
    cmpl-float v8, v7, v3

    .line 69
    const/4 v9, 0x0

    .line 70
    if-eqz v8, :cond_5

    .line 72
    iget v8, v0, Landroidx/constraintlayout/motion/widget/o;->n:F

    .line 74
    cmpg-float v10, v6, v8

    .line 76
    if-gez v10, :cond_4

    .line 78
    move v6, v9

    .line 79
    :cond_4
    cmpl-float v10, v6, v8

    .line 81
    if-lez v10, :cond_5

    .line 83
    float-to-double v10, v6

    .line 84
    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    .line 86
    cmpg-double v10, v10, v12

    .line 88
    if-gez v10, :cond_5

    .line 90
    sub-float/2addr v6, v8

    .line 91
    mul-float/2addr v6, v7

    .line 92
    invoke-static {v6, v3}, Ljava/lang/Math;->min(FF)F

    .line 95
    move-result v6

    .line 96
    :cond_5
    float-to-double v7, v6

    .line 97
    iget-object v10, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 99
    iget-object v10, v10, Landroidx/constraintlayout/motion/widget/r;->a:Landroidx/constraintlayout/core/motion/utils/d;

    .line 101
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 103
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 106
    move-result v12

    .line 107
    const/high16 v13, 0x7fc00000    # Float.NaN

    .line 109
    const/4 v14, 0x0

    .line 110
    :goto_5
    if-ge v14, v12, :cond_8

    .line 112
    invoke-virtual {v11, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 115
    move-result-object v15

    .line 116
    add-int/lit8 v14, v14, 0x1

    .line 118
    check-cast v15, Landroidx/constraintlayout/motion/widget/r;

    .line 120
    iget-object v3, v15, Landroidx/constraintlayout/motion/widget/r;->a:Landroidx/constraintlayout/core/motion/utils/d;

    .line 122
    const/16 v16, 0x0

    .line 124
    if-eqz v3, :cond_7

    .line 126
    iget v4, v15, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 128
    cmpg-float v17, v4, v6

    .line 130
    if-gez v17, :cond_6

    .line 132
    move-object v10, v3

    .line 133
    move v9, v4

    .line 134
    goto :goto_6

    .line 135
    :cond_6
    invoke-static {v13}, Ljava/lang/Float;->isNaN(F)Z

    .line 138
    move-result v3

    .line 139
    if-eqz v3, :cond_7

    .line 141
    iget v3, v15, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 143
    move v13, v3

    .line 144
    :cond_7
    :goto_6
    const/high16 v3, 0x3f800000    # 1.0f

    .line 146
    goto :goto_5

    .line 147
    :cond_8
    const/16 v16, 0x0

    .line 149
    if-eqz v10, :cond_a

    .line 151
    invoke-static {v13}, Ljava/lang/Float;->isNaN(F)Z

    .line 154
    move-result v3

    .line 155
    if-eqz v3, :cond_9

    .line 157
    const/high16 v13, 0x3f800000    # 1.0f

    .line 159
    :cond_9
    sub-float/2addr v6, v9

    .line 160
    sub-float/2addr v13, v9

    .line 161
    div-float/2addr v6, v13

    .line 162
    float-to-double v3, v6

    .line 163
    invoke-virtual {v10, v3, v4}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 166
    move-result-wide v3

    .line 167
    double-to-float v3, v3

    .line 168
    mul-float/2addr v3, v13

    .line 169
    add-float/2addr v3, v9

    .line 170
    float-to-double v7, v3

    .line 171
    :cond_a
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 173
    aget-object v3, v3, v16

    .line 175
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 177
    invoke-virtual {v3, v7, v8, v4}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 180
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/o;->l:Landroidx/constraintlayout/core/motion/utils/b;

    .line 182
    if-eqz v3, :cond_b

    .line 184
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 186
    array-length v6, v4

    .line 187
    if-lez v6, :cond_b

    .line 189
    invoke-virtual {v3, v7, v8, v4}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 192
    :cond_b
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 194
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 196
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 198
    mul-int/lit8 v7, v5, 0x2

    .line 200
    move-object/from16 v8, p1

    .line 202
    invoke-virtual {v3, v4, v6, v8, v7}, Landroidx/constraintlayout/motion/widget/r;->g([I[D[FI)V

    .line 205
    add-int/lit8 v5, v5, 0x1

    .line 207
    const/high16 v3, 0x3f800000    # 1.0f

    .line 209
    goto/16 :goto_4

    .line 211
    :cond_c
    return-void
.end method

.method d([F[I)I
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 4
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 6
    aget-object v1, v1, v0

    .line 8
    invoke-virtual {v1}, Landroidx/constraintlayout/core/motion/utils/b;->h()[D

    .line 11
    move-result-object v1

    .line 12
    if-eqz p2, :cond_0

    .line 14
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 19
    move-result v3

    .line 20
    move v4, v0

    .line 21
    move v5, v4

    .line 22
    :goto_0
    if-ge v5, v3, :cond_0

    .line 24
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v6

    .line 28
    add-int/lit8 v5, v5, 0x1

    .line 30
    check-cast v6, Landroidx/constraintlayout/motion/widget/r;

    .line 32
    add-int/lit8 v7, v4, 0x1

    .line 34
    iget v6, v6, Landroidx/constraintlayout/motion/widget/r;->p:I

    .line 36
    aput v6, p2, v4

    .line 38
    move v4, v7

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move p2, v0

    .line 41
    move v2, p2

    .line 42
    :goto_1
    array-length v3, v1

    .line 43
    if-ge p2, v3, :cond_1

    .line 45
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 47
    aget-object v3, v3, v0

    .line 49
    aget-wide v4, v1, p2

    .line 51
    iget-object v6, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 53
    invoke-virtual {v3, v4, v5, v6}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 56
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 58
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 60
    iget-object v5, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 62
    invoke-virtual {v3, v4, v5, p1, v2}, Landroidx/constraintlayout/motion/widget/r;->g([I[D[FI)V

    .line 65
    add-int/lit8 v2, v2, 0x2

    .line 67
    add-int/lit8 p2, p2, 0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    div-int/lit8 v2, v2, 0x2

    .line 72
    return v2

    .line 73
    :cond_2
    return v0
.end method

.method e([F[I)I
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 4
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 6
    aget-object v1, v1, v0

    .line 8
    invoke-virtual {v1}, Landroidx/constraintlayout/core/motion/utils/b;->h()[D

    .line 11
    move-result-object v1

    .line 12
    if-eqz p2, :cond_0

    .line 14
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 19
    move-result v3

    .line 20
    move v4, v0

    .line 21
    move v5, v4

    .line 22
    :goto_0
    if-ge v5, v3, :cond_0

    .line 24
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v6

    .line 28
    add-int/lit8 v5, v5, 0x1

    .line 30
    check-cast v6, Landroidx/constraintlayout/motion/widget/r;

    .line 32
    add-int/lit8 v7, v4, 0x1

    .line 34
    iget v6, v6, Landroidx/constraintlayout/motion/widget/r;->p:I

    .line 36
    aput v6, p2, v4

    .line 38
    move v4, v7

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move p2, v0

    .line 41
    move v8, p2

    .line 42
    :goto_1
    array-length v2, v1

    .line 43
    if-ge p2, v2, :cond_1

    .line 45
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 47
    aget-object v2, v2, v0

    .line 49
    aget-wide v3, v1, p2

    .line 51
    iget-object v5, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 53
    invoke-virtual {v2, v3, v4, v5}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 56
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 58
    aget-wide v3, v1, p2

    .line 60
    iget-object v5, p0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 62
    iget-object v6, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 64
    move-object v7, p1

    .line 65
    invoke-virtual/range {v2 .. v8}, Landroidx/constraintlayout/motion/widget/r;->h(D[I[D[FI)V

    .line 68
    add-int/lit8 v8, v8, 0x2

    .line 70
    add-int/lit8 p2, p2, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    div-int/lit8 v8, v8, 0x2

    .line 75
    return v8

    .line 76
    :cond_2
    return v0
.end method

.method f([FI)V
    .locals 27

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    add-int/lit8 v2, v1, -0x1

    .line 7
    int-to-float v2, v2

    .line 8
    const/high16 v3, 0x3f800000    # 1.0f

    .line 10
    div-float v2, v3, v2

    .line 12
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 14
    const-string v5, "translationX"

    .line 16
    const/4 v6, 0x0

    .line 17
    if-nez v4, :cond_0

    .line 19
    move-object v4, v6

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Landroidx/constraintlayout/core/motion/utils/o;

    .line 27
    :goto_0
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 29
    const-string v8, "translationY"

    .line 31
    if-nez v7, :cond_1

    .line 33
    move-object v7, v6

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v7, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object v7

    .line 39
    check-cast v7, Landroidx/constraintlayout/core/motion/utils/o;

    .line 41
    :goto_1
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 43
    if-nez v9, :cond_2

    .line 45
    move-object v5, v6

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    invoke-virtual {v9, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    move-result-object v5

    .line 51
    check-cast v5, Landroidx/constraintlayout/motion/utils/c;

    .line 53
    :goto_2
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/o;->D:Ljava/util/HashMap;

    .line 55
    if-nez v9, :cond_3

    .line 57
    goto :goto_3

    .line 58
    :cond_3
    invoke-virtual {v9, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    move-result-object v6

    .line 62
    check-cast v6, Landroidx/constraintlayout/motion/utils/c;

    .line 64
    :goto_3
    const/4 v9, 0x0

    .line 65
    :goto_4
    if-ge v9, v1, :cond_10

    .line 67
    int-to-float v10, v9

    .line 68
    mul-float/2addr v10, v2

    .line 69
    iget v11, v0, Landroidx/constraintlayout/motion/widget/o;->o:F

    .line 71
    cmpl-float v12, v11, v3

    .line 73
    const/4 v13, 0x0

    .line 74
    if-eqz v12, :cond_5

    .line 76
    iget v12, v0, Landroidx/constraintlayout/motion/widget/o;->n:F

    .line 78
    cmpg-float v14, v10, v12

    .line 80
    if-gez v14, :cond_4

    .line 82
    move v10, v13

    .line 83
    :cond_4
    cmpl-float v14, v10, v12

    .line 85
    if-lez v14, :cond_5

    .line 87
    float-to-double v14, v10

    .line 88
    const-wide/high16 v16, 0x3ff0000000000000L    # 1.0

    .line 90
    cmpg-double v14, v14, v16

    .line 92
    if-gez v14, :cond_5

    .line 94
    sub-float/2addr v10, v12

    .line 95
    mul-float/2addr v10, v11

    .line 96
    invoke-static {v10, v3}, Ljava/lang/Math;->min(FF)F

    .line 99
    move-result v10

    .line 100
    :cond_5
    float-to-double v11, v10

    .line 101
    iget-object v14, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 103
    iget-object v14, v14, Landroidx/constraintlayout/motion/widget/r;->a:Landroidx/constraintlayout/core/motion/utils/d;

    .line 105
    iget-object v15, v0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 107
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 110
    move-result v3

    .line 111
    const/high16 v17, 0x7fc00000    # Float.NaN

    .line 113
    const/4 v8, 0x0

    .line 114
    const/16 v18, 0x0

    .line 116
    :goto_5
    if-ge v8, v3, :cond_8

    .line 118
    invoke-virtual {v15, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 121
    move-result-object v19

    .line 122
    add-int/lit8 v8, v8, 0x1

    .line 124
    move-object/from16 v1, v19

    .line 126
    check-cast v1, Landroidx/constraintlayout/motion/widget/r;

    .line 128
    move/from16 v19, v2

    .line 130
    iget-object v2, v1, Landroidx/constraintlayout/motion/widget/r;->a:Landroidx/constraintlayout/core/motion/utils/d;

    .line 132
    if-eqz v2, :cond_7

    .line 134
    move-object/from16 v20, v2

    .line 136
    iget v2, v1, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 138
    cmpg-float v21, v2, v10

    .line 140
    if-gez v21, :cond_6

    .line 142
    move v13, v2

    .line 143
    move-object/from16 v14, v20

    .line 145
    goto :goto_6

    .line 146
    :cond_6
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->isNaN(F)Z

    .line 149
    move-result v2

    .line 150
    if-eqz v2, :cond_7

    .line 152
    iget v1, v1, Landroidx/constraintlayout/motion/widget/r;->c:F

    .line 154
    move/from16 v17, v1

    .line 156
    :cond_7
    :goto_6
    move/from16 v1, p2

    .line 158
    move/from16 v2, v19

    .line 160
    goto :goto_5

    .line 161
    :cond_8
    move/from16 v19, v2

    .line 163
    if-eqz v14, :cond_a

    .line 165
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->isNaN(F)Z

    .line 168
    move-result v1

    .line 169
    if-eqz v1, :cond_9

    .line 171
    const/high16 v17, 0x3f800000    # 1.0f

    .line 173
    :cond_9
    sub-float v1, v10, v13

    .line 175
    sub-float v17, v17, v13

    .line 177
    div-float v1, v1, v17

    .line 179
    float-to-double v1, v1

    .line 180
    invoke-virtual {v14, v1, v2}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 183
    move-result-wide v1

    .line 184
    double-to-float v1, v1

    .line 185
    mul-float v1, v1, v17

    .line 187
    add-float/2addr v1, v13

    .line 188
    float-to-double v11, v1

    .line 189
    :cond_a
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 191
    aget-object v1, v1, v18

    .line 193
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 195
    invoke-virtual {v1, v11, v12, v2}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 198
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->l:Landroidx/constraintlayout/core/motion/utils/b;

    .line 200
    if-eqz v1, :cond_b

    .line 202
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 204
    array-length v3, v2

    .line 205
    if-lez v3, :cond_b

    .line 207
    invoke-virtual {v1, v11, v12, v2}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 210
    :cond_b
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 212
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 214
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 216
    mul-int/lit8 v26, v9, 0x2

    .line 218
    move-object/from16 v25, p1

    .line 220
    move-object/from16 v20, v1

    .line 222
    move-object/from16 v23, v2

    .line 224
    move-object/from16 v24, v3

    .line 226
    move-wide/from16 v21, v11

    .line 228
    invoke-virtual/range {v20 .. v26}, Landroidx/constraintlayout/motion/widget/r;->h(D[I[D[FI)V

    .line 231
    if-eqz v5, :cond_c

    .line 233
    aget v1, p1, v26

    .line 235
    invoke-virtual {v5, v10}, Landroidx/constraintlayout/core/motion/utils/h;->a(F)F

    .line 238
    move-result v2

    .line 239
    add-float/2addr v2, v1

    .line 240
    aput v2, p1, v26

    .line 242
    goto :goto_7

    .line 243
    :cond_c
    if-eqz v4, :cond_d

    .line 245
    aget v1, p1, v26

    .line 247
    invoke-virtual {v4, v10}, Landroidx/constraintlayout/core/motion/utils/o;->a(F)F

    .line 250
    move-result v2

    .line 251
    add-float/2addr v2, v1

    .line 252
    aput v2, p1, v26

    .line 254
    :cond_d
    :goto_7
    if-eqz v6, :cond_e

    .line 256
    add-int/lit8 v26, v26, 0x1

    .line 258
    aget v1, p1, v26

    .line 260
    invoke-virtual {v6, v10}, Landroidx/constraintlayout/core/motion/utils/h;->a(F)F

    .line 263
    move-result v2

    .line 264
    add-float/2addr v2, v1

    .line 265
    aput v2, p1, v26

    .line 267
    goto :goto_8

    .line 268
    :cond_e
    if-eqz v7, :cond_f

    .line 270
    add-int/lit8 v26, v26, 0x1

    .line 272
    aget v1, p1, v26

    .line 274
    invoke-virtual {v7, v10}, Landroidx/constraintlayout/core/motion/utils/o;->a(F)F

    .line 277
    move-result v2

    .line 278
    add-float/2addr v2, v1

    .line 279
    aput v2, p1, v26

    .line 281
    :cond_f
    :goto_8
    add-int/lit8 v9, v9, 0x1

    .line 283
    move/from16 v1, p2

    .line 285
    move/from16 v2, v19

    .line 287
    const/high16 v3, 0x3f800000    # 1.0f

    .line 289
    goto/16 :goto_4

    .line 291
    :cond_10
    return-void
.end method

.method g(F[FI)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/motion/widget/o;->j(F[F)F

    .line 5
    move-result p1

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 8
    const/4 v1, 0x0

    .line 9
    aget-object v0, v0, v1

    .line 11
    float-to-double v1, p1

    .line 12
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 14
    invoke-virtual {v0, v1, v2, p1}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 17
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 19
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 21
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 23
    invoke-virtual {p1, v0, v1, p2, p3}, Landroidx/constraintlayout/motion/widget/r;->m([I[D[FI)V

    .line 26
    return-void
.end method

.method h([FI)V
    .locals 7

    .prologue
    .line 1
    add-int/lit8 v0, p2, -0x1

    .line 3
    int-to-float v0, v0

    .line 4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    div-float/2addr v1, v0

    .line 7
    const/4 v0, 0x0

    .line 8
    move v2, v0

    .line 9
    :goto_0
    if-ge v2, p2, :cond_0

    .line 11
    int-to-float v3, v2

    .line 12
    mul-float/2addr v3, v1

    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-direct {p0, v3, v4}, Landroidx/constraintlayout/motion/widget/o;->j(F[F)F

    .line 17
    move-result v3

    .line 18
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 20
    aget-object v4, v4, v0

    .line 22
    float-to-double v5, v3

    .line 23
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 25
    invoke-virtual {v4, v5, v6, v3}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 28
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 30
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 32
    iget-object v5, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 34
    mul-int/lit8 v6, v2, 0x8

    .line 36
    invoke-virtual {v3, v4, v5, p1, v6}, Landroidx/constraintlayout/motion/widget/r;->m([I[D[FI)V

    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-void
.end method

.method i(Z)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/c;->k(Landroid/view/View;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "button"

    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->E:[Landroidx/constraintlayout/motion/widget/m;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->E:[Landroidx/constraintlayout/motion/widget/m;

    .line 22
    array-length v2, v1

    .line 23
    if-ge v0, v2, :cond_1

    .line 25
    aget-object v1, v1, v0

    .line 27
    if-eqz p1, :cond_0

    .line 29
    const/high16 v2, -0x3d380000    # -100.0f

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    const/high16 v2, 0x42c80000    # 100.0f

    .line 34
    :goto_1
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/o;->b:Landroid/view/View;

    .line 36
    invoke-virtual {v1, v2, v3}, Landroidx/constraintlayout/motion/widget/m;->A(FLandroid/view/View;)V

    .line 39
    add-int/lit8 v0, v0, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-void
.end method

.method public k()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->l:I

    .line 5
    return v0
.end method

.method l(Ljava/lang/String;[FI)I
    .locals 1

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/constraintlayout/motion/widget/o;->C:Ljava/util/HashMap;

    .line 3
    invoke-virtual {p3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/core/motion/utils/o;

    .line 9
    if-nez p1, :cond_0

    .line 11
    const/4 p1, -0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p3, 0x0

    .line 14
    :goto_0
    array-length v0, p2

    .line 15
    if-ge p3, v0, :cond_1

    .line 17
    array-length v0, p2

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 20
    div-int v0, p3, v0

    .line 22
    int-to-float v0, v0

    .line 23
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/motion/utils/o;->a(F)F

    .line 26
    move-result v0

    .line 27
    aput v0, p2, p3

    .line 29
    add-int/lit8 p3, p3, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    array-length p1, p2

    .line 33
    return p1
.end method

.method public m(D[F[F)V
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v5, v0, [D

    .line 4
    new-array v7, v0, [D

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 8
    const/4 v1, 0x0

    .line 9
    aget-object v0, v0, v1

    .line 11
    invoke-virtual {v0, p1, p2, v5}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 14
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 16
    aget-object v0, v0, v1

    .line 18
    invoke-virtual {v0, p1, p2, v7}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-static {p4, v0}, Ljava/util/Arrays;->fill([FF)V

    .line 25
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 27
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 29
    move-wide v2, p1

    .line 30
    move-object v6, p3

    .line 31
    move-object v8, p4

    .line 32
    invoke-virtual/range {v1 .. v8}, Landroidx/constraintlayout/motion/widget/r;->i(D[I[D[F[D[F)V

    .line 35
    return-void
.end method

.method public n()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/o;->p:F

    .line 3
    return v0
.end method

.method public o()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/o;->q:F

    .line 3
    return v0
.end method

.method p(FFF[F)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->z:[F

    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/motion/widget/o;->j(F[F)F

    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_3

    .line 12
    aget-object v0, v0, v1

    .line 14
    float-to-double v2, p1

    .line 15
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 17
    invoke-virtual {v0, v2, v3, p1}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 20
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 22
    aget-object p1, p1, v1

    .line 24
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 26
    invoke-virtual {p1, v2, v3, v0}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 29
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->z:[F

    .line 31
    aget p1, p1, v1

    .line 33
    :goto_0
    iget-object v9, p0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 35
    array-length v0, v9

    .line 36
    if-ge v1, v0, :cond_0

    .line 38
    aget-wide v4, v9, v1

    .line 40
    float-to-double v6, p1

    .line 41
    mul-double/2addr v4, v6

    .line 42
    aput-wide v4, v9, v1

    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->l:Landroidx/constraintlayout/core/motion/utils/b;

    .line 49
    if-eqz p1, :cond_2

    .line 51
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 53
    array-length v1, v0

    .line 54
    if-lez v1, :cond_1

    .line 56
    invoke-virtual {p1, v2, v3, v0}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 59
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->l:Landroidx/constraintlayout/core/motion/utils/b;

    .line 61
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 63
    invoke-virtual {p1, v2, v3, v0}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 66
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 68
    iget-object v8, p0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 70
    iget-object v9, p0, Landroidx/constraintlayout/motion/widget/o;->t:[D

    .line 72
    iget-object v10, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 74
    move v5, p2

    .line 75
    move v6, p3

    .line 76
    move-object v7, p4

    .line 77
    invoke-virtual/range {v4 .. v10}, Landroidx/constraintlayout/motion/widget/r;->u(FF[F[I[D[D)V

    .line 80
    :cond_1
    return-void

    .line 81
    :cond_2
    move v5, p2

    .line 82
    move v6, p3

    .line 83
    move-object v7, p4

    .line 84
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 86
    iget-object v8, p0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 88
    iget-object v10, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 90
    invoke-virtual/range {v4 .. v10}, Landroidx/constraintlayout/motion/widget/r;->u(FF[F[I[D[D)V

    .line 93
    return-void

    .line 94
    :cond_3
    move v5, p2

    .line 95
    move v6, p3

    .line 96
    move-object v7, p4

    .line 97
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 99
    iget p2, p1, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 101
    iget-object p3, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 103
    iget p4, p3, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 105
    sub-float/2addr p2, p4

    .line 106
    iget p4, p1, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 108
    iget v0, p3, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 110
    sub-float/2addr p4, v0

    .line 111
    iget v0, p1, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 113
    iget v2, p3, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 115
    sub-float/2addr v0, v2

    .line 116
    iget p1, p1, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 118
    iget p3, p3, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 120
    sub-float/2addr p1, p3

    .line 121
    add-float/2addr v0, p2

    .line 122
    add-float/2addr p1, p4

    .line 123
    const/high16 p3, 0x3f800000    # 1.0f

    .line 125
    sub-float v2, p3, v5

    .line 127
    mul-float/2addr v2, p2

    .line 128
    mul-float/2addr v0, v5

    .line 129
    add-float/2addr v0, v2

    .line 130
    aput v0, v7, v1

    .line 132
    sub-float/2addr p3, v6

    .line 133
    mul-float/2addr p3, p4

    .line 134
    mul-float/2addr p1, v6

    .line 135
    add-float/2addr p1, p3

    .line 136
    const/4 p2, 0x1

    .line 137
    aput p1, v7, p2

    .line 139
    return-void
.end method

.method public q()I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->b:I

    .line 5
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 7
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v2, :cond_0

    .line 14
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v4

    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 20
    check-cast v4, Landroidx/constraintlayout/motion/widget/r;

    .line 22
    iget v4, v4, Landroidx/constraintlayout/motion/widget/r;->b:I

    .line 24
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 27
    move-result v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 31
    iget v1, v1, Landroidx/constraintlayout/motion/widget/r;->b:I

    .line 33
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 36
    move-result v0

    .line 37
    return v0
.end method

.method public r()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 5
    return v0
.end method

.method public s()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 5
    return v0
.end method

.method public t()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 5
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, " start: x: "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 10
    iget v1, v1, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, " y: "

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 22
    iget v2, v2, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 27
    const-string v2, " end: x: "

    .line 29
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 34
    iget v2, v2, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 44
    iget v1, v1, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    move-result-object v0

    .line 53
    return-object v0
.end method

.method public u()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 5
    return v0
.end method

.method w(I)Landroidx/constraintlayout/motion/widget/r;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->y:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/motion/widget/r;

    .line 9
    return-object p1
.end method

.method public x(I[I)I
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v8, v2, [F

    .line 8
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v10

    .line 14
    const/4 v11, 0x0

    .line 15
    move v3, v11

    .line 16
    move v12, v3

    .line 17
    move v13, v12

    .line 18
    :goto_0
    if-ge v3, v10, :cond_2

    .line 20
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v4

    .line 24
    add-int/lit8 v14, v3, 0x1

    .line 26
    move-object v15, v4

    .line 27
    check-cast v15, Landroidx/constraintlayout/motion/widget/f;

    .line 29
    iget v3, v15, Landroidx/constraintlayout/motion/widget/f;->d:I

    .line 31
    if-eq v3, v1, :cond_0

    .line 33
    const/4 v4, -0x1

    .line 34
    if-ne v1, v4, :cond_0

    .line 36
    :goto_1
    move v3, v14

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    aput v11, p2, v13

    .line 40
    add-int/lit8 v4, v13, 0x1

    .line 42
    aput v3, p2, v4

    .line 44
    add-int/lit8 v3, v13, 0x2

    .line 46
    iget v4, v15, Landroidx/constraintlayout/motion/widget/f;->a:I

    .line 48
    aput v4, p2, v3

    .line 50
    int-to-float v3, v4

    .line 51
    const/high16 v4, 0x42c80000    # 100.0f

    .line 53
    div-float/2addr v3, v4

    .line 54
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 56
    aget-object v4, v4, v11

    .line 58
    float-to-double v5, v3

    .line 59
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 61
    invoke-virtual {v4, v5, v6, v3}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 64
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 66
    move-wide v4, v5

    .line 67
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 69
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 71
    const/4 v9, 0x0

    .line 72
    invoke-virtual/range {v3 .. v9}, Landroidx/constraintlayout/motion/widget/r;->h(D[I[D[FI)V

    .line 75
    add-int/lit8 v3, v13, 0x3

    .line 77
    aget v4, v8, v11

    .line 79
    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 82
    move-result v4

    .line 83
    aput v4, p2, v3

    .line 85
    add-int/lit8 v3, v13, 0x4

    .line 87
    const/4 v4, 0x1

    .line 88
    aget v5, v8, v4

    .line 90
    invoke-static {v5}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 93
    move-result v5

    .line 94
    aput v5, p2, v3

    .line 96
    instance-of v5, v15, Landroidx/constraintlayout/motion/widget/j;

    .line 98
    if-eqz v5, :cond_1

    .line 100
    check-cast v15, Landroidx/constraintlayout/motion/widget/j;

    .line 102
    add-int/lit8 v3, v13, 0x5

    .line 104
    iget v5, v15, Landroidx/constraintlayout/motion/widget/j;->O:I

    .line 106
    aput v5, p2, v3

    .line 108
    add-int/lit8 v3, v13, 0x6

    .line 110
    iget v5, v15, Landroidx/constraintlayout/motion/widget/j;->K:F

    .line 112
    invoke-static {v5}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 115
    move-result v5

    .line 116
    aput v5, p2, v3

    .line 118
    add-int/lit8 v3, v13, 0x7

    .line 120
    iget v5, v15, Landroidx/constraintlayout/motion/widget/j;->L:F

    .line 122
    invoke-static {v5}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 125
    move-result v5

    .line 126
    aput v5, p2, v3

    .line 128
    :cond_1
    add-int/2addr v3, v4

    .line 129
    sub-int v4, v3, v13

    .line 131
    aput v4, p2, v13

    .line 133
    add-int/lit8 v12, v12, 0x1

    .line 135
    move v13, v3

    .line 136
    goto :goto_1

    .line 137
    :cond_2
    return v12
.end method

.method y(IFF)F
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->h:Landroidx/constraintlayout/motion/widget/r;

    .line 3
    iget v1, v0, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 7
    iget v3, v2, Landroidx/constraintlayout/motion/widget/r;->e:F

    .line 9
    sub-float/2addr v1, v3

    .line 10
    iget v0, v0, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 12
    iget v4, v2, Landroidx/constraintlayout/motion/widget/r;->f:F

    .line 14
    sub-float/2addr v0, v4

    .line 15
    iget v5, v2, Landroidx/constraintlayout/motion/widget/r;->g:F

    .line 17
    const/high16 v6, 0x40000000    # 2.0f

    .line 19
    div-float/2addr v5, v6

    .line 20
    add-float/2addr v5, v3

    .line 21
    iget v2, v2, Landroidx/constraintlayout/motion/widget/r;->h:F

    .line 23
    div-float/2addr v2, v6

    .line 24
    add-float/2addr v2, v4

    .line 25
    float-to-double v3, v1

    .line 26
    float-to-double v6, v0

    .line 27
    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->hypot(DD)D

    .line 30
    move-result-wide v3

    .line 31
    double-to-float v3, v3

    .line 32
    float-to-double v6, v3

    .line 33
    const-wide v8, 0x3e7ad7f29abcaf48L    # 1.0E-7

    .line 38
    cmpg-double v4, v6, v8

    .line 40
    if-gez v4, :cond_0

    .line 42
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 44
    return p1

    .line 45
    :cond_0
    sub-float/2addr p2, v5

    .line 46
    sub-float/2addr p3, v2

    .line 47
    float-to-double v4, p2

    .line 48
    float-to-double v6, p3

    .line 49
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->hypot(DD)D

    .line 52
    move-result-wide v4

    .line 53
    double-to-float v2, v4

    .line 54
    const/4 v4, 0x0

    .line 55
    cmpl-float v2, v2, v4

    .line 57
    if-nez v2, :cond_1

    .line 59
    return v4

    .line 60
    :cond_1
    mul-float v2, p2, v1

    .line 62
    mul-float v5, p3, v0

    .line 64
    add-float/2addr v5, v2

    .line 65
    if-eqz p1, :cond_7

    .line 67
    const/4 v2, 0x1

    .line 68
    if-eq p1, v2, :cond_6

    .line 70
    const/4 v2, 0x2

    .line 71
    if-eq p1, v2, :cond_5

    .line 73
    const/4 v2, 0x3

    .line 74
    if-eq p1, v2, :cond_4

    .line 76
    const/4 v1, 0x4

    .line 77
    if-eq p1, v1, :cond_3

    .line 79
    const/4 p2, 0x5

    .line 80
    if-eq p1, p2, :cond_2

    .line 82
    return v4

    .line 83
    :cond_2
    div-float/2addr p3, v0

    .line 84
    return p3

    .line 85
    :cond_3
    div-float/2addr p2, v0

    .line 86
    return p2

    .line 87
    :cond_4
    div-float/2addr p3, v1

    .line 88
    return p3

    .line 89
    :cond_5
    div-float/2addr p2, v1

    .line 90
    return p2

    .line 91
    :cond_6
    mul-float/2addr v3, v3

    .line 92
    mul-float/2addr v5, v5

    .line 93
    sub-float/2addr v3, v5

    .line 94
    float-to-double p1, v3

    .line 95
    invoke-static {p1, p2}, Ljava/lang/Math;->sqrt(D)D

    .line 98
    move-result-wide p1

    .line 99
    double-to-float p1, p1

    .line 100
    return p1

    .line 101
    :cond_7
    div-float/2addr v5, v3

    .line 102
    return v5
.end method

.method public z([I[F)I
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/o;->A:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    move v4, v3

    .line 10
    move v10, v4

    .line 11
    :goto_0
    if-ge v4, v1, :cond_0

    .line 13
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v5

    .line 17
    add-int/lit8 v11, v4, 0x1

    .line 19
    check-cast v5, Landroidx/constraintlayout/motion/widget/f;

    .line 21
    add-int/lit8 v12, v3, 0x1

    .line 23
    iget v4, v5, Landroidx/constraintlayout/motion/widget/f;->a:I

    .line 25
    iget v5, v5, Landroidx/constraintlayout/motion/widget/f;->d:I

    .line 27
    mul-int/lit16 v5, v5, 0x3e8

    .line 29
    add-int/2addr v5, v4

    .line 30
    aput v5, p1, v3

    .line 32
    int-to-float v3, v4

    .line 33
    const/high16 v4, 0x42c80000    # 100.0f

    .line 35
    div-float/2addr v3, v4

    .line 36
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/o;->k:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 38
    aget-object v4, v4, v2

    .line 40
    float-to-double v5, v3

    .line 41
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 43
    invoke-virtual {v4, v5, v6, v3}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 46
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/o;->g:Landroidx/constraintlayout/motion/widget/r;

    .line 48
    iget-object v7, p0, Landroidx/constraintlayout/motion/widget/o;->r:[I

    .line 50
    iget-object v8, p0, Landroidx/constraintlayout/motion/widget/o;->s:[D

    .line 52
    move-object v9, p2

    .line 53
    invoke-virtual/range {v4 .. v10}, Landroidx/constraintlayout/motion/widget/r;->h(D[I[D[FI)V

    .line 56
    add-int/lit8 v10, v10, 0x2

    .line 58
    move v4, v11

    .line 59
    move v3, v12

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    return v3
.end method

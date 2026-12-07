.class public Landroidx/constraintlayout/core/motion/c;
.super Ljava/lang/Object;
.source "Motion.java"

# interfaces
.implements Landroidx/constraintlayout/core/motion/utils/v;


# static fields
.field public static final U:I = 0x0

.field public static final V:I = 0x1

.field public static final W:I = 0x2

.field public static final X:I = 0x3

.field public static final Y:I = 0x4

.field public static final Z:I = 0x5

.field public static final a0:I = 0x0

.field public static final b0:I = 0x1

.field public static final c0:I = 0x2

.field public static final d0:I = 0x3

.field public static final e0:I = 0x4

.field public static final f0:I = 0x5

.field public static final g0:I = 0x6

.field public static final h0:I = 0x1

.field public static final i0:I = 0x2

.field private static final j0:Ljava/lang/String;

.field private static final k0:Z = false

.field private static final l0:Z = false

.field static final m0:I = 0x0

.field static final n0:I = 0x1

.field static final o0:I = 0x2

.field static final p0:I = 0x3

.field static final q0:I = 0x4

.field static final r0:I = 0x5

.field private static final s0:I = -0x1

.field private static final t0:I = -0x2

.field private static final u0:I = -0x3


# instance fields
.field private A:[Ljava/lang/String;

.field private B:[I

.field private C:I

.field private D:[F

.field private E:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/motion/e;",
            ">;"
        }
    .end annotation
.end field

.field private F:[F

.field private G:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/motion/key/b;",
            ">;"
        }
    .end annotation
.end field

.field private H:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/core/motion/utils/t;",
            ">;"
        }
    .end annotation
.end field

.field private I:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/core/motion/utils/o;",
            ">;"
        }
    .end annotation
.end field

.field private J:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/core/motion/utils/h;",
            ">;"
        }
    .end annotation
.end field

.field private K:[Landroidx/constraintlayout/core/motion/key/g;

.field private L:I

.field private M:I

.field private N:Landroidx/constraintlayout/core/motion/f;

.field private O:I

.field private P:F

.field private Q:Landroidx/constraintlayout/core/motion/utils/c;

.field private R:Z

.field S:Landroidx/constraintlayout/core/motion/c;

.field T:[Ljava/lang/String;

.field h:Landroidx/constraintlayout/core/motion/utils/m;

.field i:Landroidx/constraintlayout/core/motion/f;

.field public j:Ljava/lang/String;

.field k:Ljava/lang/String;

.field private l:I

.field private m:Landroidx/constraintlayout/core/motion/e;

.field private n:Landroidx/constraintlayout/core/motion/e;

.field private o:Landroidx/constraintlayout/core/motion/d;

.field private p:Landroidx/constraintlayout/core/motion/d;

.field private q:[Landroidx/constraintlayout/core/motion/utils/b;

.field private r:Landroidx/constraintlayout/core/motion/utils/b;

.field s:F

.field t:F

.field u:F

.field v:F

.field w:F

.field private x:[I

.field private y:[D

.field private z:[D


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "MotionController"

    sput-object v0, Landroidx/constraintlayout/core/motion/c;->j0:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/core/motion/f;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/constraintlayout/core/motion/utils/m;

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/motion/c;->h:Landroidx/constraintlayout/core/motion/utils/m;

    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Landroidx/constraintlayout/core/motion/c;->l:I

    .line 14
    new-instance v1, Landroidx/constraintlayout/core/motion/e;

    .line 16
    invoke-direct {v1}, Landroidx/constraintlayout/core/motion/e;-><init>()V

    .line 19
    iput-object v1, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 21
    new-instance v1, Landroidx/constraintlayout/core/motion/e;

    .line 23
    invoke-direct {v1}, Landroidx/constraintlayout/core/motion/e;-><init>()V

    .line 26
    iput-object v1, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 28
    new-instance v1, Landroidx/constraintlayout/core/motion/d;

    .line 30
    invoke-direct {v1}, Landroidx/constraintlayout/core/motion/d;-><init>()V

    .line 33
    iput-object v1, p0, Landroidx/constraintlayout/core/motion/c;->o:Landroidx/constraintlayout/core/motion/d;

    .line 35
    new-instance v1, Landroidx/constraintlayout/core/motion/d;

    .line 37
    invoke-direct {v1}, Landroidx/constraintlayout/core/motion/d;-><init>()V

    .line 40
    iput-object v1, p0, Landroidx/constraintlayout/core/motion/c;->p:Landroidx/constraintlayout/core/motion/d;

    .line 42
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 44
    iput v1, p0, Landroidx/constraintlayout/core/motion/c;->s:F

    .line 46
    const/4 v2, 0x0

    .line 47
    iput v2, p0, Landroidx/constraintlayout/core/motion/c;->t:F

    .line 49
    const/high16 v2, 0x3f800000    # 1.0f

    .line 51
    iput v2, p0, Landroidx/constraintlayout/core/motion/c;->u:F

    .line 53
    const/4 v2, 0x4

    .line 54
    iput v2, p0, Landroidx/constraintlayout/core/motion/c;->C:I

    .line 56
    new-array v2, v2, [F

    .line 58
    iput-object v2, p0, Landroidx/constraintlayout/core/motion/c;->D:[F

    .line 60
    new-instance v2, Ljava/util/ArrayList;

    .line 62
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 65
    iput-object v2, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

    .line 67
    const/4 v2, 0x1

    .line 68
    new-array v2, v2, [F

    .line 70
    iput-object v2, p0, Landroidx/constraintlayout/core/motion/c;->F:[F

    .line 72
    new-instance v2, Ljava/util/ArrayList;

    .line 74
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 77
    iput-object v2, p0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

    .line 79
    const/4 v2, -0x1

    .line 80
    iput v2, p0, Landroidx/constraintlayout/core/motion/c;->L:I

    .line 82
    iput v2, p0, Landroidx/constraintlayout/core/motion/c;->M:I

    .line 84
    const/4 v3, 0x0

    .line 85
    iput-object v3, p0, Landroidx/constraintlayout/core/motion/c;->N:Landroidx/constraintlayout/core/motion/f;

    .line 87
    iput v2, p0, Landroidx/constraintlayout/core/motion/c;->O:I

    .line 89
    iput v1, p0, Landroidx/constraintlayout/core/motion/c;->P:F

    .line 91
    iput-object v3, p0, Landroidx/constraintlayout/core/motion/c;->Q:Landroidx/constraintlayout/core/motion/utils/c;

    .line 93
    iput-boolean v0, p0, Landroidx/constraintlayout/core/motion/c;->R:Z

    .line 95
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/motion/c;->g0(Landroidx/constraintlayout/core/motion/f;)V

    .line 98
    return-void
.end method

.method private static A(ILjava/lang/String;I)Landroidx/constraintlayout/core/motion/utils/c;
    .locals 0

    .prologue
    .line 1
    const/4 p2, -0x1

    .line 2
    if-eq p0, p2, :cond_0

    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-static {p1}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 9
    move-result-object p0

    .line 10
    new-instance p1, Landroidx/constraintlayout/core/motion/c$a;

    .line 12
    invoke-direct {p1, p0}, Landroidx/constraintlayout/core/motion/c$a;-><init>(Landroidx/constraintlayout/core/motion/utils/d;)V

    .line 15
    return-object p1
.end method

.method private J()F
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
    iget-object v6, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 29
    iget-object v6, v6, Landroidx/constraintlayout/core/motion/e;->b:Landroidx/constraintlayout/core/motion/utils/d;

    .line 31
    iget-object v8, v0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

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
    check-cast v11, Landroidx/constraintlayout/core/motion/e;

    .line 56
    move/from16 v19, v1

    .line 58
    iget-object v1, v11, Landroidx/constraintlayout/core/motion/e;->b:Landroidx/constraintlayout/core/motion/utils/d;

    .line 60
    if-eqz v1, :cond_1

    .line 62
    move-object/from16 v21, v1

    .line 64
    iget v1, v11, Landroidx/constraintlayout/core/motion/e;->d:F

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
    iget v1, v11, Landroidx/constraintlayout/core/motion/e;->d:F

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
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 122
    aget-object v1, v1, v20

    .line 124
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 126
    invoke-virtual {v1, v3, v4, v5}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 129
    move v11, v2

    .line 130
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 132
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 134
    iget-object v6, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 136
    const/4 v8, 0x0

    .line 137
    invoke-virtual/range {v2 .. v8}, Landroidx/constraintlayout/core/motion/e;->h(D[I[D[FI)V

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

.method private Q(Landroidx/constraintlayout/core/motion/e;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :cond_0
    :goto_0
    if-ge v3, v1, :cond_1

    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 17
    check-cast v4, Landroidx/constraintlayout/core/motion/e;

    .line 19
    iget v5, p1, Landroidx/constraintlayout/core/motion/e;->e:F

    .line 21
    iget v6, v4, Landroidx/constraintlayout/core/motion/e;->e:F

    .line 23
    cmpl-float v5, v5, v6

    .line 25
    if-nez v5, :cond_0

    .line 27
    move-object v2, v4

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    if-eqz v2, :cond_2

    .line 31
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

    .line 33
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 36
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

    .line 38
    invoke-static {v0, p1}, Ljava/util/Collections;->binarySearch(Ljava/util/List;Ljava/lang/Object;)I

    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_3

    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 46
    const-string v2, " KeyPath position \""

    .line 48
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    iget v2, p1, Landroidx/constraintlayout/core/motion/e;->e:F

    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 56
    const-string v2, "\" outside of range"

    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object v1

    .line 65
    const-string v2, "MotionController"

    .line 67
    invoke-static {v2, v1}, Landroidx/constraintlayout/core/motion/utils/w;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    :cond_3
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

    .line 72
    neg-int v0, v0

    .line 73
    add-int/lit8 v0, v0, -0x1

    .line 75
    invoke-virtual {v1, v0, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 78
    return-void
.end method

.method private U(Landroidx/constraintlayout/core/motion/e;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->i:Landroidx/constraintlayout/core/motion/f;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/motion/f;->E()I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->i:Landroidx/constraintlayout/core/motion/f;

    .line 10
    invoke-virtual {v1}, Landroidx/constraintlayout/core/motion/f;->F()I

    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/c;->i:Landroidx/constraintlayout/core/motion/f;

    .line 17
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/f;->D()I

    .line 20
    move-result v2

    .line 21
    int-to-float v2, v2

    .line 22
    iget-object v3, p0, Landroidx/constraintlayout/core/motion/c;->i:Landroidx/constraintlayout/core/motion/f;

    .line 24
    invoke-virtual {v3}, Landroidx/constraintlayout/core/motion/f;->k()I

    .line 27
    move-result v3

    .line 28
    int-to-float v3, v3

    .line 29
    invoke-virtual {p1, v0, v1, v2, v3}, Landroidx/constraintlayout/core/motion/e;->s(FFFF)V

    .line 32
    return-void
.end method

.method private i0()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->S:Landroidx/constraintlayout/core/motion/c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 8
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 10
    invoke-virtual {v1, v0, v2}, Landroidx/constraintlayout/core/motion/e;->v(Landroidx/constraintlayout/core/motion/c;Landroidx/constraintlayout/core/motion/e;)V

    .line 13
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->S:Landroidx/constraintlayout/core/motion/c;

    .line 17
    iget-object v2, v1, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 19
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/motion/e;->v(Landroidx/constraintlayout/core/motion/c;Landroidx/constraintlayout/core/motion/e;)V

    .line 22
    return-void
.end method

.method private o(F[F)F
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
    iget v3, p0, Landroidx/constraintlayout/core/motion/c;->u:F

    .line 12
    float-to-double v4, v3

    .line 13
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 15
    cmpl-double v4, v4, v6

    .line 17
    if-eqz v4, :cond_2

    .line 19
    iget v4, p0, Landroidx/constraintlayout/core/motion/c;->t:F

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
    iget-object v3, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 43
    iget-object v3, v3, Landroidx/constraintlayout/core/motion/e;->b:Landroidx/constraintlayout/core/motion/utils/d;

    .line 45
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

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
    check-cast v8, Landroidx/constraintlayout/core/motion/e;

    .line 64
    iget-object v9, v8, Landroidx/constraintlayout/core/motion/e;->b:Landroidx/constraintlayout/core/motion/utils/d;

    .line 66
    if-eqz v9, :cond_3

    .line 68
    iget v10, v8, Landroidx/constraintlayout/core/motion/e;->d:F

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
    iget v6, v8, Landroidx/constraintlayout/core/motion/e;->d:F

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


# virtual methods
.method public B(I)Landroidx/constraintlayout/core/motion/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/core/motion/e;

    .line 9
    return-object p1
.end method

.method public C(I[I)I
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
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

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
    check-cast v15, Landroidx/constraintlayout/core/motion/key/b;

    .line 29
    iget v3, v15, Landroidx/constraintlayout/core/motion/key/b;->k:I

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
    iget v4, v15, Landroidx/constraintlayout/core/motion/key/b;->h:I

    .line 48
    aput v4, p2, v3

    .line 50
    int-to-float v3, v4

    .line 51
    const/high16 v4, 0x42c80000    # 100.0f

    .line 53
    div-float/2addr v3, v4

    .line 54
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 56
    aget-object v4, v4, v11

    .line 58
    float-to-double v5, v3

    .line 59
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 61
    invoke-virtual {v4, v5, v6, v3}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 64
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 66
    move-wide v4, v5

    .line 67
    iget-object v6, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 69
    iget-object v7, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 71
    const/4 v9, 0x0

    .line 72
    invoke-virtual/range {v3 .. v9}, Landroidx/constraintlayout/core/motion/e;->h(D[I[D[FI)V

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
    instance-of v5, v15, Landroidx/constraintlayout/core/motion/key/e;

    .line 98
    if-eqz v5, :cond_1

    .line 100
    check-cast v15, Landroidx/constraintlayout/core/motion/key/e;

    .line 102
    add-int/lit8 v3, v13, 0x5

    .line 104
    iget v5, v15, Landroidx/constraintlayout/core/motion/key/e;->I:I

    .line 106
    aput v5, p2, v3

    .line 108
    add-int/lit8 v3, v13, 0x6

    .line 110
    iget v5, v15, Landroidx/constraintlayout/core/motion/key/e;->E:F

    .line 112
    invoke-static {v5}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 115
    move-result v5

    .line 116
    aput v5, p2, v3

    .line 118
    add-int/lit8 v3, v13, 0x7

    .line 120
    iget v5, v15, Landroidx/constraintlayout/core/motion/key/e;->F:F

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

.method D(IFF)F
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget v1, v0, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 7
    iget v3, v2, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 9
    sub-float/2addr v1, v3

    .line 10
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 12
    iget v4, v2, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 14
    sub-float/2addr v0, v4

    .line 15
    iget v5, v2, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 17
    const/high16 v6, 0x40000000    # 2.0f

    .line 19
    div-float/2addr v5, v6

    .line 20
    add-float/2addr v5, v3

    .line 21
    iget v2, v2, Landroidx/constraintlayout/core/motion/e;->i:F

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

.method public E([I[F)I
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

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
    check-cast v5, Landroidx/constraintlayout/core/motion/key/b;

    .line 21
    add-int/lit8 v12, v3, 0x1

    .line 23
    iget v4, v5, Landroidx/constraintlayout/core/motion/key/b;->h:I

    .line 25
    iget v5, v5, Landroidx/constraintlayout/core/motion/key/b;->k:I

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
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 38
    aget-object v4, v4, v2

    .line 40
    float-to-double v5, v3

    .line 41
    iget-object v3, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 43
    invoke-virtual {v4, v5, v6, v3}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 46
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 48
    iget-object v7, p0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 50
    iget-object v8, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 52
    move-object v9, p2

    .line 53
    invoke-virtual/range {v4 .. v10}, Landroidx/constraintlayout/core/motion/e;->h(D[I[D[FI)V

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

.method public F()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/motion/c;->s:F

    .line 3
    return v0
.end method

.method G(D)[D
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 8
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->r:Landroidx/constraintlayout/core/motion/utils/b;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 17
    array-length v2, v1

    .line 18
    if-lez v2, :cond_0

    .line 20
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 23
    :cond_0
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 25
    return-object p1
.end method

.method H(IIFF)Landroidx/constraintlayout/core/motion/key/e;
    .locals 10

    .prologue
    .line 1
    new-instance v3, Landroidx/constraintlayout/core/motion/utils/e;

    .line 3
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 8
    iget v1, v0, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 10
    iput v1, v3, Landroidx/constraintlayout/core/motion/utils/e;->b:F

    .line 12
    iget v2, v0, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 14
    iput v2, v3, Landroidx/constraintlayout/core/motion/utils/e;->d:F

    .line 16
    iget v4, v0, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 18
    add-float/2addr v1, v4

    .line 19
    iput v1, v3, Landroidx/constraintlayout/core/motion/utils/e;->c:F

    .line 21
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->i:F

    .line 23
    add-float/2addr v2, v0

    .line 24
    iput v2, v3, Landroidx/constraintlayout/core/motion/utils/e;->a:F

    .line 26
    new-instance v4, Landroidx/constraintlayout/core/motion/utils/e;

    .line 28
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 31
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 33
    iget v1, v0, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 35
    iput v1, v4, Landroidx/constraintlayout/core/motion/utils/e;->b:F

    .line 37
    iget v2, v0, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 39
    iput v2, v4, Landroidx/constraintlayout/core/motion/utils/e;->d:F

    .line 41
    iget v5, v0, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 43
    add-float/2addr v1, v5

    .line 44
    iput v1, v4, Landroidx/constraintlayout/core/motion/utils/e;->c:F

    .line 46
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->i:F

    .line 48
    add-float/2addr v2, v0

    .line 49
    iput v2, v4, Landroidx/constraintlayout/core/motion/utils/e;->a:F

    .line 51
    iget-object v7, p0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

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
    check-cast v1, Landroidx/constraintlayout/core/motion/key/b;

    .line 68
    instance-of v0, v1, Landroidx/constraintlayout/core/motion/key/e;

    .line 70
    if-eqz v0, :cond_0

    .line 72
    move-object v0, v1

    .line 73
    check-cast v0, Landroidx/constraintlayout/core/motion/key/e;

    .line 75
    move v1, p1

    .line 76
    move v2, p2

    .line 77
    move v5, p3

    .line 78
    move v6, p4

    .line 79
    invoke-virtual/range {v0 .. v6}, Landroidx/constraintlayout/core/motion/key/e;->B(IILandroidx/constraintlayout/core/motion/utils/e;Landroidx/constraintlayout/core/motion/utils/e;FF)Z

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

.method I(FIIFF[F)V
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->F:[F

    .line 5
    move/from16 v2, p1

    .line 7
    invoke-direct {v0, v2, v1}, Landroidx/constraintlayout/core/motion/c;->o(F[F)F

    .line 10
    move-result v1

    .line 11
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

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
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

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
    iget-object v7, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

    .line 42
    const-string v8, "rotationZ"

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
    iget-object v9, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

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
    iget-object v11, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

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
    iget-object v13, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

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
    check-cast v3, Landroidx/constraintlayout/core/motion/utils/h;

    .line 94
    :goto_5
    iget-object v13, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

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
    check-cast v6, Landroidx/constraintlayout/core/motion/utils/h;

    .line 106
    :goto_6
    iget-object v13, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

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
    check-cast v8, Landroidx/constraintlayout/core/motion/utils/h;

    .line 118
    :goto_7
    iget-object v13, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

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
    check-cast v10, Landroidx/constraintlayout/core/motion/utils/h;

    .line 130
    :goto_8
    iget-object v13, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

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
    check-cast v4, Landroidx/constraintlayout/core/motion/utils/h;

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
    iget-object v13, v0, Landroidx/constraintlayout/core/motion/c;->r:Landroidx/constraintlayout/core/motion/utils/b;

    .line 169
    if-eqz v13, :cond_b

    .line 171
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 173
    array-length v3, v2

    .line 174
    if-lez v3, :cond_a

    .line 176
    float-to-double v3, v1

    .line 177
    invoke-virtual {v13, v3, v4, v2}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 180
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->r:Landroidx/constraintlayout/core/motion/utils/b;

    .line 182
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 184
    invoke-virtual {v1, v3, v4, v2}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 187
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 189
    iget-object v9, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 191
    iget-object v10, v0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 193
    iget-object v11, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 195
    move/from16 v6, p4

    .line 197
    move/from16 v7, p5

    .line 199
    move-object/from16 v8, p6

    .line 201
    invoke-virtual/range {v5 .. v11}, Landroidx/constraintlayout/core/motion/e;->t(FF[F[I[D[D)V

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
    iget-object v13, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 220
    const/4 v14, 0x0

    .line 221
    if-eqz v13, :cond_d

    .line 223
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->F:[F

    .line 225
    invoke-direct {v0, v1, v2}, Landroidx/constraintlayout/core/motion/c;->o(F[F)F

    .line 228
    move-result v1

    .line 229
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 231
    aget-object v2, v2, v14

    .line 233
    float-to-double v3, v1

    .line 234
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 236
    invoke-virtual {v2, v3, v4, v1}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 239
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 241
    aget-object v1, v1, v14

    .line 243
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 245
    invoke-virtual {v1, v3, v4, v2}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 248
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->F:[F

    .line 250
    aget v1, v1, v14

    .line 252
    :goto_a
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->z:[D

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
    iget-object v13, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 268
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 270
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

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
    invoke-virtual/range {v13 .. v19}, Landroidx/constraintlayout/core/motion/e;->t(FF[F[I[D[D)V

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
    iget-object v13, v0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 301
    iget v15, v13, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 303
    move/from16 p1, v14

    .line 305
    iget-object v14, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 307
    iget v0, v14, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 309
    sub-float/2addr v15, v0

    .line 310
    iget v0, v13, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 312
    move/from16 v16, v0

    .line 314
    iget v0, v14, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 316
    sub-float v0, v16, v0

    .line 318
    move/from16 v16, v0

    .line 320
    iget v0, v13, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 322
    move/from16 v17, v0

    .line 324
    iget v0, v14, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 326
    sub-float v0, v17, v0

    .line 328
    iget v13, v13, Landroidx/constraintlayout/core/motion/e;->i:F

    .line 330
    iget v14, v14, Landroidx/constraintlayout/core/motion/e;->i:F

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

.method public K()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->i:F

    .line 5
    return v0
.end method

.method public L()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 5
    return v0
.end method

.method public M()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 5
    return v0
.end method

.method public N()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 5
    return v0
.end method

.method public O()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/motion/c;->M:I

    .line 3
    return v0
.end method

.method public P()Landroidx/constraintlayout/core/motion/f;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->i:Landroidx/constraintlayout/core/motion/f;

    .line 3
    return-object v0
.end method

.method public R(Landroidx/constraintlayout/core/motion/f;FJLandroidx/constraintlayout/core/motion/utils/g;)Z
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    const/4 v8, 0x0

    .line 6
    move/from16 v1, p2

    .line 8
    invoke-direct {v0, v1, v8}, Landroidx/constraintlayout/core/motion/c;->o(F[F)F

    .line 11
    move-result v1

    .line 12
    iget v3, v0, Landroidx/constraintlayout/core/motion/c;->O:I

    .line 14
    const/4 v9, 0x0

    .line 15
    const/high16 v10, 0x3f800000    # 1.0f

    .line 17
    const/4 v11, -0x1

    .line 18
    if-eq v3, v11, :cond_3

    .line 20
    int-to-float v3, v3

    .line 21
    div-float v3, v10, v3

    .line 23
    div-float v4, v1, v3

    .line 25
    float-to-double v4, v4

    .line 26
    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    .line 29
    move-result-wide v4

    .line 30
    double-to-float v4, v4

    .line 31
    mul-float/2addr v4, v3

    .line 32
    rem-float/2addr v1, v3

    .line 33
    div-float/2addr v1, v3

    .line 34
    iget v5, v0, Landroidx/constraintlayout/core/motion/c;->P:F

    .line 36
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 39
    move-result v5

    .line 40
    if-nez v5, :cond_0

    .line 42
    iget v5, v0, Landroidx/constraintlayout/core/motion/c;->P:F

    .line 44
    add-float/2addr v1, v5

    .line 45
    rem-float/2addr v1, v10

    .line 46
    :cond_0
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->Q:Landroidx/constraintlayout/core/motion/utils/c;

    .line 48
    if-eqz v5, :cond_1

    .line 50
    invoke-interface {v5, v1}, Landroidx/constraintlayout/core/motion/utils/c;->getInterpolation(F)F

    .line 53
    move-result v1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    float-to-double v5, v1

    .line 56
    const-wide/high16 v12, 0x3fe0000000000000L    # 0.5

    .line 58
    cmpl-double v1, v5, v12

    .line 60
    if-lez v1, :cond_2

    .line 62
    move v1, v10

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    move v1, v9

    .line 65
    :goto_0
    mul-float/2addr v1, v3

    .line 66
    add-float/2addr v1, v4

    .line 67
    :cond_3
    move v3, v1

    .line 68
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

    .line 70
    if-eqz v1, :cond_4

    .line 72
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 75
    move-result-object v1

    .line 76
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 79
    move-result-object v1

    .line 80
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_4

    .line 86
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    move-result-object v4

    .line 90
    check-cast v4, Landroidx/constraintlayout/core/motion/utils/o;

    .line 92
    invoke-virtual {v4, v2, v3}, Landroidx/constraintlayout/core/motion/utils/o;->h(Landroidx/constraintlayout/core/motion/utils/v;F)V

    .line 95
    goto :goto_1

    .line 96
    :cond_4
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 98
    const/4 v12, 0x1

    .line 99
    const/4 v13, 0x0

    .line 100
    if-eqz v1, :cond_d

    .line 102
    aget-object v1, v1, v13

    .line 104
    float-to-double v14, v3

    .line 105
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 107
    invoke-virtual {v1, v14, v15, v4}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 110
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 112
    aget-object v1, v1, v13

    .line 114
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 116
    invoke-virtual {v1, v14, v15, v4}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 119
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->r:Landroidx/constraintlayout/core/motion/utils/b;

    .line 121
    if-eqz v1, :cond_5

    .line 123
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 125
    array-length v5, v4

    .line 126
    if-lez v5, :cond_5

    .line 128
    invoke-virtual {v1, v14, v15, v4}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 131
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->r:Landroidx/constraintlayout/core/motion/utils/b;

    .line 133
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 135
    invoke-virtual {v1, v14, v15, v4}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 138
    :cond_5
    iget-boolean v1, v0, Landroidx/constraintlayout/core/motion/c;->R:Z

    .line 140
    if-nez v1, :cond_6

    .line 142
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 144
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 146
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 148
    iget-object v6, v0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 150
    const/4 v7, 0x0

    .line 151
    move/from16 v16, v3

    .line 153
    move-object v3, v2

    .line 154
    move/from16 v2, v16

    .line 156
    invoke-virtual/range {v1 .. v7}, Landroidx/constraintlayout/core/motion/e;->u(FLandroidx/constraintlayout/core/motion/f;[I[D[D[D)V

    .line 159
    move-object/from16 v16, v3

    .line 161
    move v3, v2

    .line 162
    move-object/from16 v2, v16

    .line 164
    :cond_6
    iget v1, v0, Landroidx/constraintlayout/core/motion/c;->M:I

    .line 166
    if-eq v1, v11, :cond_8

    .line 168
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->N:Landroidx/constraintlayout/core/motion/f;

    .line 170
    if-eqz v1, :cond_7

    .line 172
    if-eqz v1, :cond_8

    .line 174
    invoke-virtual {v1}, Landroidx/constraintlayout/core/motion/f;->w()I

    .line 177
    move-result v1

    .line 178
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->N:Landroidx/constraintlayout/core/motion/f;

    .line 180
    invoke-virtual {v4}, Landroidx/constraintlayout/core/motion/f;->h()I

    .line 183
    move-result v4

    .line 184
    add-int/2addr v4, v1

    .line 185
    int-to-float v1, v4

    .line 186
    const/high16 v4, 0x40000000    # 2.0f

    .line 188
    div-float/2addr v1, v4

    .line 189
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->N:Landroidx/constraintlayout/core/motion/f;

    .line 191
    invoke-virtual {v5}, Landroidx/constraintlayout/core/motion/f;->l()I

    .line 194
    move-result v5

    .line 195
    iget-object v6, v0, Landroidx/constraintlayout/core/motion/c;->N:Landroidx/constraintlayout/core/motion/f;

    .line 197
    invoke-virtual {v6}, Landroidx/constraintlayout/core/motion/f;->q()I

    .line 200
    move-result v6

    .line 201
    add-int/2addr v6, v5

    .line 202
    int-to-float v5, v6

    .line 203
    div-float/2addr v5, v4

    .line 204
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/f;->q()I

    .line 207
    move-result v4

    .line 208
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/f;->l()I

    .line 211
    move-result v6

    .line 212
    sub-int/2addr v4, v6

    .line 213
    if-lez v4, :cond_8

    .line 215
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/f;->h()I

    .line 218
    move-result v4

    .line 219
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/f;->w()I

    .line 222
    move-result v6

    .line 223
    sub-int/2addr v4, v6

    .line 224
    if-lez v4, :cond_8

    .line 226
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/f;->l()I

    .line 229
    move-result v4

    .line 230
    int-to-float v4, v4

    .line 231
    sub-float/2addr v5, v4

    .line 232
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/f;->w()I

    .line 235
    move-result v4

    .line 236
    int-to-float v4, v4

    .line 237
    sub-float/2addr v1, v4

    .line 238
    invoke-virtual {v2, v5}, Landroidx/constraintlayout/core/motion/f;->N(F)V

    .line 241
    invoke-virtual {v2, v1}, Landroidx/constraintlayout/core/motion/f;->O(F)V

    .line 244
    goto :goto_2

    .line 245
    :cond_7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    throw v8

    .line 249
    :cond_8
    :goto_2
    move v1, v12

    .line 250
    :goto_3
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 252
    array-length v5, v4

    .line 253
    if-ge v1, v5, :cond_9

    .line 255
    aget-object v4, v4, v1

    .line 257
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->D:[F

    .line 259
    invoke-virtual {v4, v14, v15, v5}, Landroidx/constraintlayout/core/motion/utils/b;->e(D[F)V

    .line 262
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 264
    iget-object v4, v4, Landroidx/constraintlayout/core/motion/e;->p:Ljava/util/HashMap;

    .line 266
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->A:[Ljava/lang/String;

    .line 268
    add-int/lit8 v6, v1, -0x1

    .line 270
    aget-object v5, v5, v6

    .line 272
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    move-result-object v4

    .line 276
    check-cast v4, Landroidx/constraintlayout/core/motion/b;

    .line 278
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->D:[F

    .line 280
    invoke-virtual {v4, v2, v5}, Landroidx/constraintlayout/core/motion/b;->w(Landroidx/constraintlayout/core/motion/f;[F)V

    .line 283
    add-int/lit8 v1, v1, 0x1

    .line 285
    goto :goto_3

    .line 286
    :cond_9
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->o:Landroidx/constraintlayout/core/motion/d;

    .line 288
    iget v4, v1, Landroidx/constraintlayout/core/motion/d;->b:I

    .line 290
    if-nez v4, :cond_c

    .line 292
    cmpg-float v4, v3, v9

    .line 294
    if-gtz v4, :cond_a

    .line 296
    iget v1, v1, Landroidx/constraintlayout/core/motion/d;->c:I

    .line 298
    invoke-virtual {v2, v1}, Landroidx/constraintlayout/core/motion/f;->b0(I)V

    .line 301
    goto :goto_4

    .line 302
    :cond_a
    cmpl-float v4, v3, v10

    .line 304
    if-ltz v4, :cond_b

    .line 306
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->p:Landroidx/constraintlayout/core/motion/d;

    .line 308
    iget v1, v1, Landroidx/constraintlayout/core/motion/d;->c:I

    .line 310
    invoke-virtual {v2, v1}, Landroidx/constraintlayout/core/motion/f;->b0(I)V

    .line 313
    goto :goto_4

    .line 314
    :cond_b
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->p:Landroidx/constraintlayout/core/motion/d;

    .line 316
    iget v4, v4, Landroidx/constraintlayout/core/motion/d;->c:I

    .line 318
    iget v1, v1, Landroidx/constraintlayout/core/motion/d;->c:I

    .line 320
    if-eq v4, v1, :cond_c

    .line 322
    const/4 v1, 0x4

    .line 323
    invoke-virtual {v2, v1}, Landroidx/constraintlayout/core/motion/f;->b0(I)V

    .line 326
    :cond_c
    :goto_4
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->K:[Landroidx/constraintlayout/core/motion/key/g;

    .line 328
    if-eqz v1, :cond_e

    .line 330
    move v1, v13

    .line 331
    :goto_5
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->K:[Landroidx/constraintlayout/core/motion/key/g;

    .line 333
    array-length v5, v4

    .line 334
    if-ge v1, v5, :cond_e

    .line 336
    aget-object v4, v4, v1

    .line 338
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 341
    add-int/lit8 v1, v1, 0x1

    .line 343
    goto :goto_5

    .line 344
    :cond_d
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 346
    iget v4, v1, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 348
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 350
    iget v6, v5, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 352
    invoke-static {v6, v4, v3, v4}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 355
    move-result v4

    .line 356
    iget v6, v1, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 358
    iget v7, v5, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 360
    invoke-static {v7, v6, v3, v6}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 363
    move-result v6

    .line 364
    iget v7, v1, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 366
    iget v8, v5, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 368
    invoke-static {v8, v7, v3, v7}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 371
    move-result v7

    .line 372
    iget v1, v1, Landroidx/constraintlayout/core/motion/e;->i:F

    .line 374
    iget v5, v5, Landroidx/constraintlayout/core/motion/e;->i:F

    .line 376
    invoke-static {v5, v1, v3, v1}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 379
    move-result v1

    .line 380
    const/high16 v5, 0x3f000000    # 0.5f

    .line 382
    add-float/2addr v4, v5

    .line 383
    float-to-int v8, v4

    .line 384
    add-float/2addr v6, v5

    .line 385
    float-to-int v5, v6

    .line 386
    add-float/2addr v4, v7

    .line 387
    float-to-int v4, v4

    .line 388
    add-float/2addr v6, v1

    .line 389
    float-to-int v1, v6

    .line 390
    invoke-virtual {v2, v8, v5, v4, v1}, Landroidx/constraintlayout/core/motion/f;->G(IIII)V

    .line 393
    :cond_e
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

    .line 395
    if-eqz v1, :cond_10

    .line 397
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 400
    move-result-object v1

    .line 401
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 404
    move-result-object v8

    .line 405
    :goto_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 408
    move-result v1

    .line 409
    if-eqz v1, :cond_10

    .line 411
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 414
    move-result-object v1

    .line 415
    check-cast v1, Landroidx/constraintlayout/core/motion/utils/h;

    .line 417
    instance-of v4, v1, Landroidx/constraintlayout/core/motion/utils/h$d;

    .line 419
    if-eqz v4, :cond_f

    .line 421
    check-cast v1, Landroidx/constraintlayout/core/motion/utils/h$d;

    .line 423
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 425
    aget-wide v5, v4, v13

    .line 427
    aget-wide v9, v4, v12

    .line 429
    move-wide v4, v5

    .line 430
    move-wide v6, v9

    .line 431
    invoke-virtual/range {v1 .. v7}, Landroidx/constraintlayout/core/motion/utils/h$d;->l(Landroidx/constraintlayout/core/motion/f;FDD)V

    .line 434
    goto :goto_6

    .line 435
    :cond_f
    invoke-virtual {v1, v2, v3}, Landroidx/constraintlayout/core/motion/utils/h;->h(Landroidx/constraintlayout/core/motion/f;F)V

    .line 438
    goto :goto_6

    .line 439
    :cond_10
    return v13
.end method

.method S()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->i:Landroidx/constraintlayout/core/motion/f;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/motion/f;->m()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method T(Landroidx/constraintlayout/core/motion/f;Landroidx/constraintlayout/core/motion/key/e;FF[Ljava/lang/String;[F)V
    .locals 8

    .prologue
    .line 1
    new-instance v2, Landroidx/constraintlayout/core/motion/utils/e;

    .line 3
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 8
    iget v1, v0, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 10
    iput v1, v2, Landroidx/constraintlayout/core/motion/utils/e;->b:F

    .line 12
    iget v3, v0, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 14
    iput v3, v2, Landroidx/constraintlayout/core/motion/utils/e;->d:F

    .line 16
    iget v4, v0, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 18
    add-float/2addr v1, v4

    .line 19
    iput v1, v2, Landroidx/constraintlayout/core/motion/utils/e;->c:F

    .line 21
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->i:F

    .line 23
    add-float/2addr v3, v0

    .line 24
    iput v3, v2, Landroidx/constraintlayout/core/motion/utils/e;->a:F

    .line 26
    new-instance v3, Landroidx/constraintlayout/core/motion/utils/e;

    .line 28
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 31
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 33
    iget v1, v0, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 35
    iput v1, v3, Landroidx/constraintlayout/core/motion/utils/e;->b:F

    .line 37
    iget v4, v0, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 39
    iput v4, v3, Landroidx/constraintlayout/core/motion/utils/e;->d:F

    .line 41
    iget v5, v0, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 43
    add-float/2addr v1, v5

    .line 44
    iput v1, v3, Landroidx/constraintlayout/core/motion/utils/e;->c:F

    .line 46
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->i:F

    .line 48
    add-float/2addr v4, v0

    .line 49
    iput v4, v3, Landroidx/constraintlayout/core/motion/utils/e;->a:F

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
    invoke-virtual/range {v0 .. v7}, Landroidx/constraintlayout/core/motion/key/e;->C(Landroidx/constraintlayout/core/motion/f;Landroidx/constraintlayout/core/motion/utils/e;Landroidx/constraintlayout/core/motion/utils/e;FF[Ljava/lang/String;[F)V

    .line 60
    return-void
.end method

.method V(Landroidx/constraintlayout/core/motion/utils/m;Landroidx/constraintlayout/core/motion/utils/m;III)V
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
    iget p3, p1, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 16
    iget p5, p1, Landroidx/constraintlayout/core/motion/utils/m;->c:I

    .line 18
    add-int/2addr p3, p5

    .line 19
    iget p5, p1, Landroidx/constraintlayout/core/motion/utils/m;->a:I

    .line 21
    iget v0, p1, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 23
    add-int/2addr p5, v0

    .line 24
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->b()I

    .line 27
    move-result v0

    .line 28
    add-int/2addr v0, p5

    .line 29
    div-int/2addr v0, v1

    .line 30
    sub-int/2addr p4, v0

    .line 31
    iput p4, p2, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 33
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->a()I

    .line 36
    move-result p4

    .line 37
    sub-int/2addr p3, p4

    .line 38
    div-int/2addr p3, v1

    .line 39
    iput p3, p2, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 41
    iget p3, p2, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 43
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->b()I

    .line 46
    move-result p4

    .line 47
    add-int/2addr p4, p3

    .line 48
    iput p4, p2, Landroidx/constraintlayout/core/motion/utils/m;->c:I

    .line 50
    iget p3, p2, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 52
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->a()I

    .line 55
    move-result p1

    .line 56
    add-int/2addr p1, p3

    .line 57
    iput p1, p2, Landroidx/constraintlayout/core/motion/utils/m;->a:I

    .line 59
    return-void

    .line 60
    :cond_1
    iget p3, p1, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 62
    iget p4, p1, Landroidx/constraintlayout/core/motion/utils/m;->c:I

    .line 64
    add-int/2addr p3, p4

    .line 65
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->a()I

    .line 68
    move-result p4

    .line 69
    div-int/2addr p4, v1

    .line 70
    iget v0, p1, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 72
    add-int/2addr p4, v0

    .line 73
    div-int/lit8 v0, p3, 0x2

    .line 75
    sub-int/2addr p4, v0

    .line 76
    iput p4, p2, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 78
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->a()I

    .line 81
    move-result p4

    .line 82
    add-int/2addr p4, p3

    .line 83
    div-int/2addr p4, v1

    .line 84
    sub-int/2addr p5, p4

    .line 85
    iput p5, p2, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 87
    iget p3, p2, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 89
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->b()I

    .line 92
    move-result p4

    .line 93
    add-int/2addr p4, p3

    .line 94
    iput p4, p2, Landroidx/constraintlayout/core/motion/utils/m;->c:I

    .line 96
    iget p3, p2, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 98
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->a()I

    .line 101
    move-result p1

    .line 102
    add-int/2addr p1, p3

    .line 103
    iput p1, p2, Landroidx/constraintlayout/core/motion/utils/m;->a:I

    .line 105
    return-void

    .line 106
    :cond_2
    iget p3, p1, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 108
    iget p5, p1, Landroidx/constraintlayout/core/motion/utils/m;->c:I

    .line 110
    add-int/2addr p3, p5

    .line 111
    iget p5, p1, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 113
    iget v0, p1, Landroidx/constraintlayout/core/motion/utils/m;->a:I

    .line 115
    add-int/2addr p5, v0

    .line 116
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->b()I

    .line 119
    move-result v0

    .line 120
    add-int/2addr v0, p5

    .line 121
    div-int/2addr v0, v1

    .line 122
    sub-int/2addr p4, v0

    .line 123
    iput p4, p2, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 125
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->a()I

    .line 128
    move-result p4

    .line 129
    sub-int/2addr p3, p4

    .line 130
    div-int/2addr p3, v1

    .line 131
    iput p3, p2, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 133
    iget p3, p2, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 135
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->b()I

    .line 138
    move-result p4

    .line 139
    add-int/2addr p4, p3

    .line 140
    iput p4, p2, Landroidx/constraintlayout/core/motion/utils/m;->c:I

    .line 142
    iget p3, p2, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 144
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->a()I

    .line 147
    move-result p1

    .line 148
    add-int/2addr p1, p3

    .line 149
    iput p1, p2, Landroidx/constraintlayout/core/motion/utils/m;->a:I

    .line 151
    return-void

    .line 152
    :cond_3
    iget p3, p1, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 154
    iget p4, p1, Landroidx/constraintlayout/core/motion/utils/m;->c:I

    .line 156
    add-int/2addr p3, p4

    .line 157
    iget p4, p1, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 159
    iget v0, p1, Landroidx/constraintlayout/core/motion/utils/m;->a:I

    .line 161
    add-int/2addr p4, v0

    .line 162
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->b()I

    .line 165
    move-result v0

    .line 166
    sub-int/2addr p4, v0

    .line 167
    div-int/2addr p4, v1

    .line 168
    iput p4, p2, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 170
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->a()I

    .line 173
    move-result p4

    .line 174
    add-int/2addr p4, p3

    .line 175
    div-int/2addr p4, v1

    .line 176
    sub-int/2addr p5, p4

    .line 177
    iput p5, p2, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 179
    iget p3, p2, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 181
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->b()I

    .line 184
    move-result p4

    .line 185
    add-int/2addr p4, p3

    .line 186
    iput p4, p2, Landroidx/constraintlayout/core/motion/utils/m;->c:I

    .line 188
    iget p3, p2, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 190
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/m;->a()I

    .line 193
    move-result p1

    .line 194
    add-int/2addr p1, p3

    .line 195
    iput p1, p2, Landroidx/constraintlayout/core/motion/utils/m;->a:I

    .line 197
    return-void
.end method

.method W(Landroidx/constraintlayout/core/motion/f;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Landroidx/constraintlayout/core/motion/e;->d:F

    .line 6
    iput v1, v0, Landroidx/constraintlayout/core/motion/e;->e:F

    .line 8
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Landroidx/constraintlayout/core/motion/c;->R:Z

    .line 11
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->E()I

    .line 14
    move-result v1

    .line 15
    int-to-float v1, v1

    .line 16
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->F()I

    .line 19
    move-result v2

    .line 20
    int-to-float v2, v2

    .line 21
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->D()I

    .line 24
    move-result v3

    .line 25
    int-to-float v3, v3

    .line 26
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->k()I

    .line 29
    move-result v4

    .line 30
    int-to-float v4, v4

    .line 31
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/constraintlayout/core/motion/e;->s(FFFF)V

    .line 34
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 36
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->E()I

    .line 39
    move-result v1

    .line 40
    int-to-float v1, v1

    .line 41
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->F()I

    .line 44
    move-result v2

    .line 45
    int-to-float v2, v2

    .line 46
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->D()I

    .line 49
    move-result v3

    .line 50
    int-to-float v3, v3

    .line 51
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->k()I

    .line 54
    move-result v4

    .line 55
    int-to-float v4, v4

    .line 56
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/constraintlayout/core/motion/e;->s(FFFF)V

    .line 59
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->o:Landroidx/constraintlayout/core/motion/d;

    .line 61
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/motion/d;->l(Landroidx/constraintlayout/core/motion/f;)V

    .line 64
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->p:Landroidx/constraintlayout/core/motion/d;

    .line 66
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/motion/d;->l(Landroidx/constraintlayout/core/motion/f;)V

    .line 69
    return-void
.end method

.method public X(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/core/motion/e;->c:I

    .line 5
    return-void
.end method

.method public Y(Landroidx/constraintlayout/core/motion/f;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    iput v1, v0, Landroidx/constraintlayout/core/motion/e;->d:F

    .line 7
    iput v1, v0, Landroidx/constraintlayout/core/motion/e;->e:F

    .line 9
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/motion/c;->U(Landroidx/constraintlayout/core/motion/e;)V

    .line 12
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 14
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->l()I

    .line 17
    move-result v1

    .line 18
    int-to-float v1, v1

    .line 19
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->w()I

    .line 22
    move-result v2

    .line 23
    int-to-float v2, v2

    .line 24
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->D()I

    .line 27
    move-result v3

    .line 28
    int-to-float v3, v3

    .line 29
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->k()I

    .line 32
    move-result v4

    .line 33
    int-to-float v4, v4

    .line 34
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/constraintlayout/core/motion/e;->s(FFFF)V

    .line 37
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 39
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/motion/e;->a(Landroidx/constraintlayout/core/motion/f;)V

    .line 42
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->p:Landroidx/constraintlayout/core/motion/d;

    .line 44
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/motion/d;->l(Landroidx/constraintlayout/core/motion/f;)V

    .line 47
    return-void
.end method

.method public Z(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/motion/c;->j:Ljava/lang/String;

    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 5
    iput-object p1, v0, Landroidx/constraintlayout/core/motion/e;->a:Ljava/lang/String;

    .line 7
    return-void
.end method

.method public a(Ljava/lang/String;)I
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public a0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/motion/c;->L:I

    .line 3
    return-void
.end method

.method public b(II)Z
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x1fd

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq p1, v0, :cond_2

    .line 6
    const/16 v0, 0x262

    .line 8
    if-eq p1, v0, :cond_1

    .line 10
    const/16 p2, 0x2c0

    .line 12
    if-eq p1, p2, :cond_0

    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    return v1

    .line 17
    :cond_1
    iput p2, p0, Landroidx/constraintlayout/core/motion/c;->O:I

    .line 19
    return v1

    .line 20
    :cond_2
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/core/motion/c;->a0(I)V

    .line 23
    return v1
.end method

.method public b0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/motion/c;->t:F

    .line 3
    return-void
.end method

.method public c(IF)Z
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x25a

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 6
    iput p2, p0, Landroidx/constraintlayout/core/motion/c;->P:F

    .line 8
    return v1

    .line 9
    :cond_0
    const/16 v0, 0x258

    .line 11
    if-ne v0, p1, :cond_1

    .line 13
    iput p2, p0, Landroidx/constraintlayout/core/motion/c;->s:F

    .line 15
    return v1

    .line 16
    :cond_1
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public c0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/motion/c;->u:F

    .line 3
    return-void
.end method

.method public d(IZ)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public d0(Landroidx/constraintlayout/core/motion/f;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Landroidx/constraintlayout/core/motion/e;->d:F

    .line 6
    iput v1, v0, Landroidx/constraintlayout/core/motion/e;->e:F

    .line 8
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->E()I

    .line 11
    move-result v1

    .line 12
    int-to-float v1, v1

    .line 13
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->F()I

    .line 16
    move-result v2

    .line 17
    int-to-float v2, v2

    .line 18
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->D()I

    .line 21
    move-result v3

    .line 22
    int-to-float v3, v3

    .line 23
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->k()I

    .line 26
    move-result v4

    .line 27
    int-to-float v4, v4

    .line 28
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/constraintlayout/core/motion/e;->s(FFFF)V

    .line 31
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 33
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/motion/e;->a(Landroidx/constraintlayout/core/motion/f;)V

    .line 36
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->o:Landroidx/constraintlayout/core/motion/d;

    .line 38
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/motion/d;->l(Landroidx/constraintlayout/core/motion/f;)V

    .line 41
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/f;->C()Landroidx/constraintlayout/core/state/v;

    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/v;->m()Landroidx/constraintlayout/core/motion/utils/u;

    .line 48
    move-result-object p1

    .line 49
    if-eqz p1, :cond_0

    .line 51
    invoke-virtual {p1, p0}, Landroidx/constraintlayout/core/motion/utils/u;->g(Landroidx/constraintlayout/core/motion/utils/v;)V

    .line 54
    :cond_0
    return-void
.end method

.method public e(ILjava/lang/String;)Z
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x2c1

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, p1, :cond_2

    .line 7
    const/16 v0, 0x263

    .line 9
    if-ne v0, p1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/16 v0, 0x25d

    .line 14
    if-ne v0, p1, :cond_1

    .line 16
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 18
    iput-object p2, p1, Landroidx/constraintlayout/core/motion/e;->m:Ljava/lang/String;

    .line 20
    return v2

    .line 21
    :cond_1
    return v1

    .line 22
    :cond_2
    :goto_0
    const/4 p1, -0x1

    .line 23
    invoke-static {p1, p2, v1}, Landroidx/constraintlayout/core/motion/c;->A(ILjava/lang/String;I)Landroidx/constraintlayout/core/motion/utils/c;

    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Landroidx/constraintlayout/core/motion/c;->Q:Landroidx/constraintlayout/core/motion/utils/c;

    .line 29
    return v2
.end method

.method public e0(Landroidx/constraintlayout/core/motion/utils/y;Landroidx/constraintlayout/core/motion/f;III)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Landroidx/constraintlayout/core/motion/e;->d:F

    .line 6
    iput v1, v0, Landroidx/constraintlayout/core/motion/e;->e:F

    .line 8
    new-instance v0, Landroidx/constraintlayout/core/motion/utils/m;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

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
    iget p4, p1, Landroidx/constraintlayout/core/motion/utils/y;->b:I

    .line 22
    iget v1, p1, Landroidx/constraintlayout/core/motion/utils/y;->d:I

    .line 24
    add-int/2addr p4, v1

    .line 25
    iget v1, p1, Landroidx/constraintlayout/core/motion/utils/y;->c:I

    .line 27
    iget v3, p1, Landroidx/constraintlayout/core/motion/utils/y;->e:I

    .line 29
    add-int/2addr v1, v3

    .line 30
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/y;->c()I

    .line 33
    move-result v3

    .line 34
    add-int/2addr v3, v1

    .line 35
    div-int/2addr v3, v2

    .line 36
    sub-int/2addr p5, v3

    .line 37
    iput p5, v0, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 39
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/y;->b()I

    .line 42
    move-result p5

    .line 43
    sub-int/2addr p4, p5

    .line 44
    div-int/2addr p4, v2

    .line 45
    iput p4, v0, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 47
    iget p4, v0, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 49
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/y;->c()I

    .line 52
    move-result p5

    .line 53
    add-int/2addr p5, p4

    .line 54
    iput p5, v0, Landroidx/constraintlayout/core/motion/utils/m;->c:I

    .line 56
    iget p4, v0, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 58
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/y;->b()I

    .line 61
    move-result p5

    .line 62
    add-int/2addr p5, p4

    .line 63
    iput p5, v0, Landroidx/constraintlayout/core/motion/utils/m;->a:I

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    iget p5, p1, Landroidx/constraintlayout/core/motion/utils/y;->b:I

    .line 68
    iget v1, p1, Landroidx/constraintlayout/core/motion/utils/y;->d:I

    .line 70
    add-int/2addr p5, v1

    .line 71
    iget v1, p1, Landroidx/constraintlayout/core/motion/utils/y;->c:I

    .line 73
    iget v3, p1, Landroidx/constraintlayout/core/motion/utils/y;->e:I

    .line 75
    add-int/2addr v1, v3

    .line 76
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/y;->c()I

    .line 79
    move-result v3

    .line 80
    sub-int/2addr v1, v3

    .line 81
    div-int/2addr v1, v2

    .line 82
    iput v1, v0, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 84
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/y;->b()I

    .line 87
    move-result v1

    .line 88
    add-int/2addr v1, p5

    .line 89
    div-int/2addr v1, v2

    .line 90
    sub-int/2addr p4, v1

    .line 91
    iput p4, v0, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 93
    iget p4, v0, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 95
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/y;->c()I

    .line 98
    move-result p5

    .line 99
    add-int/2addr p5, p4

    .line 100
    iput p5, v0, Landroidx/constraintlayout/core/motion/utils/m;->c:I

    .line 102
    iget p4, v0, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 104
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/utils/y;->b()I

    .line 107
    move-result p5

    .line 108
    add-int/2addr p5, p4

    .line 109
    iput p5, v0, Landroidx/constraintlayout/core/motion/utils/m;->a:I

    .line 111
    :goto_0
    iget-object p4, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 113
    iget p5, v0, Landroidx/constraintlayout/core/motion/utils/m;->b:I

    .line 115
    int-to-float p5, p5

    .line 116
    iget v1, v0, Landroidx/constraintlayout/core/motion/utils/m;->d:I

    .line 118
    int-to-float v1, v1

    .line 119
    invoke-virtual {v0}, Landroidx/constraintlayout/core/motion/utils/m;->b()I

    .line 122
    move-result v2

    .line 123
    int-to-float v2, v2

    .line 124
    invoke-virtual {v0}, Landroidx/constraintlayout/core/motion/utils/m;->a()I

    .line 127
    move-result v3

    .line 128
    int-to-float v3, v3

    .line 129
    invoke-virtual {p4, p5, v1, v2, v3}, Landroidx/constraintlayout/core/motion/e;->s(FFFF)V

    .line 132
    iget-object p4, p0, Landroidx/constraintlayout/core/motion/c;->o:Landroidx/constraintlayout/core/motion/d;

    .line 134
    iget p1, p1, Landroidx/constraintlayout/core/motion/utils/y;->a:F

    .line 136
    invoke-virtual {p4, v0, p2, p3, p1}, Landroidx/constraintlayout/core/motion/d;->m(Landroidx/constraintlayout/core/motion/utils/m;Landroidx/constraintlayout/core/motion/f;IF)V

    .line 139
    return-void
.end method

.method public f(Landroidx/constraintlayout/core/motion/key/b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public f0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/motion/c;->M:I

    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/core/motion/c;->N:Landroidx/constraintlayout/core/motion/f;

    .line 6
    return-void
.end method

.method g(Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/motion/key/b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 6
    return-void
.end method

.method public g0(Landroidx/constraintlayout/core/motion/f;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/motion/c;->i:Landroidx/constraintlayout/core/motion/f;

    .line 3
    return-void
.end method

.method h([FI)V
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
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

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
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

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
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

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
    check-cast v4, Landroidx/constraintlayout/core/motion/utils/h;

    .line 49
    :goto_2
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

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
    check-cast v4, Landroidx/constraintlayout/core/motion/utils/h;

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
    iget v7, v0, Landroidx/constraintlayout/core/motion/c;->u:F

    .line 67
    cmpl-float v8, v7, v3

    .line 69
    const/4 v9, 0x0

    .line 70
    if-eqz v8, :cond_5

    .line 72
    iget v8, v0, Landroidx/constraintlayout/core/motion/c;->t:F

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
    iget-object v10, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 99
    iget-object v10, v10, Landroidx/constraintlayout/core/motion/e;->b:Landroidx/constraintlayout/core/motion/utils/d;

    .line 101
    iget-object v11, v0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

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
    check-cast v15, Landroidx/constraintlayout/core/motion/e;

    .line 120
    iget-object v3, v15, Landroidx/constraintlayout/core/motion/e;->b:Landroidx/constraintlayout/core/motion/utils/d;

    .line 122
    const/16 v16, 0x0

    .line 124
    if-eqz v3, :cond_7

    .line 126
    iget v4, v15, Landroidx/constraintlayout/core/motion/e;->d:F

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
    iget v3, v15, Landroidx/constraintlayout/core/motion/e;->d:F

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
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 173
    aget-object v3, v3, v16

    .line 175
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 177
    invoke-virtual {v3, v7, v8, v4}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 180
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->r:Landroidx/constraintlayout/core/motion/utils/b;

    .line 182
    if-eqz v3, :cond_b

    .line 184
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 186
    array-length v6, v4

    .line 187
    if-lez v6, :cond_b

    .line 189
    invoke-virtual {v3, v7, v8, v4}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 192
    :cond_b
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 194
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 196
    iget-object v6, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 198
    mul-int/lit8 v7, v5, 0x2

    .line 200
    move-object/from16 v8, p1

    .line 202
    invoke-virtual {v3, v4, v6, v8, v7}, Landroidx/constraintlayout/core/motion/e;->g([I[D[FI)V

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

.method public h0(IIFJ)V
    .locals 22

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v1, p4

    .line 5
    new-instance v3, Ljava/util/HashSet;

    .line 7
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 10
    new-instance v3, Ljava/util/HashSet;

    .line 12
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 15
    new-instance v4, Ljava/util/HashSet;

    .line 17
    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 20
    new-instance v5, Ljava/util/HashSet;

    .line 22
    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 25
    new-instance v6, Ljava/util/HashMap;

    .line 27
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 30
    invoke-direct {v0}, Landroidx/constraintlayout/core/motion/c;->i0()V

    .line 33
    iget v7, v0, Landroidx/constraintlayout/core/motion/c;->L:I

    .line 35
    const/4 v8, -0x1

    .line 36
    if-eq v7, v8, :cond_0

    .line 38
    iget-object v9, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 40
    iget v10, v9, Landroidx/constraintlayout/core/motion/e;->l:I

    .line 42
    if-ne v10, v8, :cond_0

    .line 44
    iput v7, v9, Landroidx/constraintlayout/core/motion/e;->l:I

    .line 46
    :cond_0
    iget-object v7, v0, Landroidx/constraintlayout/core/motion/c;->o:Landroidx/constraintlayout/core/motion/d;

    .line 48
    iget-object v9, v0, Landroidx/constraintlayout/core/motion/c;->p:Landroidx/constraintlayout/core/motion/d;

    .line 50
    invoke-virtual {v7, v9, v4}, Landroidx/constraintlayout/core/motion/d;->e(Landroidx/constraintlayout/core/motion/d;Ljava/util/HashSet;)V

    .line 53
    iget-object v7, v0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

    .line 55
    const/4 v9, 0x0

    .line 56
    if-eqz v7, :cond_7

    .line 58
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 61
    move-result v11

    .line 62
    move v13, v9

    .line 63
    const/4 v12, 0x0

    .line 64
    :cond_1
    :goto_0
    if-ge v13, v11, :cond_8

    .line 66
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 69
    move-result-object v14

    .line 70
    add-int/lit8 v13, v13, 0x1

    .line 72
    check-cast v14, Landroidx/constraintlayout/core/motion/key/b;

    .line 74
    instance-of v15, v14, Landroidx/constraintlayout/core/motion/key/e;

    .line 76
    if-eqz v15, :cond_2

    .line 78
    move-object/from16 v19, v14

    .line 80
    check-cast v19, Landroidx/constraintlayout/core/motion/key/e;

    .line 82
    new-instance v16, Landroidx/constraintlayout/core/motion/e;

    .line 84
    iget-object v14, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 86
    iget-object v15, v0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 88
    move/from16 v17, p1

    .line 90
    move/from16 v18, p2

    .line 92
    move-object/from16 v20, v14

    .line 94
    move-object/from16 v21, v15

    .line 96
    invoke-direct/range {v16 .. v21}, Landroidx/constraintlayout/core/motion/e;-><init>(IILandroidx/constraintlayout/core/motion/key/e;Landroidx/constraintlayout/core/motion/e;Landroidx/constraintlayout/core/motion/e;)V

    .line 99
    move-object/from16 v15, v16

    .line 101
    move-object/from16 v14, v19

    .line 103
    invoke-direct {v0, v15}, Landroidx/constraintlayout/core/motion/c;->Q(Landroidx/constraintlayout/core/motion/e;)V

    .line 106
    iget v14, v14, Landroidx/constraintlayout/core/motion/key/e;->y:I

    .line 108
    if-eq v14, v8, :cond_1

    .line 110
    iput v14, v0, Landroidx/constraintlayout/core/motion/c;->l:I

    .line 112
    goto :goto_0

    .line 113
    :cond_2
    instance-of v15, v14, Landroidx/constraintlayout/core/motion/key/d;

    .line 115
    if-eqz v15, :cond_3

    .line 117
    invoke-virtual {v14, v5}, Landroidx/constraintlayout/core/motion/key/b;->i(Ljava/util/HashSet;)V

    .line 120
    goto :goto_0

    .line 121
    :cond_3
    instance-of v15, v14, Landroidx/constraintlayout/core/motion/key/f;

    .line 123
    if-eqz v15, :cond_4

    .line 125
    invoke-virtual {v14, v3}, Landroidx/constraintlayout/core/motion/key/b;->i(Ljava/util/HashSet;)V

    .line 128
    goto :goto_0

    .line 129
    :cond_4
    instance-of v15, v14, Landroidx/constraintlayout/core/motion/key/g;

    .line 131
    if-eqz v15, :cond_6

    .line 133
    if-nez v12, :cond_5

    .line 135
    new-instance v12, Ljava/util/ArrayList;

    .line 137
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 140
    :cond_5
    check-cast v14, Landroidx/constraintlayout/core/motion/key/g;

    .line 142
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    goto :goto_0

    .line 146
    :cond_6
    invoke-virtual {v14, v6}, Landroidx/constraintlayout/core/motion/key/b;->q(Ljava/util/HashMap;)V

    .line 149
    invoke-virtual {v14, v4}, Landroidx/constraintlayout/core/motion/key/b;->i(Ljava/util/HashSet;)V

    .line 152
    goto :goto_0

    .line 153
    :cond_7
    const/4 v12, 0x0

    .line 154
    :cond_8
    if-eqz v12, :cond_9

    .line 156
    new-array v7, v9, [Landroidx/constraintlayout/core/motion/key/g;

    .line 158
    invoke-virtual {v12, v7}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 161
    move-result-object v7

    .line 162
    check-cast v7, [Landroidx/constraintlayout/core/motion/key/g;

    .line 164
    iput-object v7, v0, Landroidx/constraintlayout/core/motion/c;->K:[Landroidx/constraintlayout/core/motion/key/g;

    .line 166
    :cond_9
    invoke-virtual {v4}, Ljava/util/HashSet;->isEmpty()Z

    .line 169
    move-result v7

    .line 170
    const/4 v11, 0x1

    .line 171
    const-string v12, ","

    .line 173
    const-string v13, "CUSTOM,"

    .line 175
    if-nez v7, :cond_13

    .line 177
    new-instance v7, Ljava/util/HashMap;

    .line 179
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 182
    iput-object v7, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

    .line 184
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 187
    move-result-object v7

    .line 188
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 191
    move-result v14

    .line 192
    if-eqz v14, :cond_e

    .line 194
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 197
    move-result-object v14

    .line 198
    check-cast v14, Ljava/lang/String;

    .line 200
    invoke-virtual {v14, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 203
    move-result v15

    .line 204
    if-eqz v15, :cond_d

    .line 206
    new-instance v15, Landroidx/constraintlayout/core/motion/utils/i$b;

    .line 208
    invoke-direct {v15}, Landroidx/constraintlayout/core/motion/utils/i$b;-><init>()V

    .line 211
    invoke-virtual {v14, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 214
    move-result-object v16

    .line 215
    aget-object v10, v16, v11

    .line 217
    move/from16 p1, v11

    .line 219
    iget-object v11, v0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

    .line 221
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 224
    move-result v8

    .line 225
    :goto_2
    if-ge v9, v8, :cond_c

    .line 227
    invoke-virtual {v11, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 230
    move-result-object v18

    .line 231
    add-int/lit8 v9, v9, 0x1

    .line 233
    move-object/from16 v19, v3

    .line 235
    move-object/from16 v3, v18

    .line 237
    check-cast v3, Landroidx/constraintlayout/core/motion/key/b;

    .line 239
    move-object/from16 v18, v5

    .line 241
    iget-object v5, v3, Landroidx/constraintlayout/core/motion/key/b;->l:Ljava/util/HashMap;

    .line 243
    if-nez v5, :cond_b

    .line 245
    :cond_a
    :goto_3
    move-object/from16 v5, v18

    .line 247
    move-object/from16 v3, v19

    .line 249
    goto :goto_2

    .line 250
    :cond_b
    invoke-virtual {v5, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    move-result-object v5

    .line 254
    check-cast v5, Landroidx/constraintlayout/core/motion/b;

    .line 256
    if-eqz v5, :cond_a

    .line 258
    iget v3, v3, Landroidx/constraintlayout/core/motion/key/b;->h:I

    .line 260
    invoke-virtual {v15, v3, v5}, Landroidx/constraintlayout/core/motion/utils/i$b;->a(ILandroidx/constraintlayout/core/motion/b;)V

    .line 263
    goto :goto_3

    .line 264
    :cond_c
    move-object/from16 v19, v3

    .line 266
    move-object/from16 v18, v5

    .line 268
    new-instance v3, Landroidx/constraintlayout/core/motion/utils/o$c;

    .line 270
    invoke-direct {v3, v14, v15}, Landroidx/constraintlayout/core/motion/utils/o$c;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/i$b;)V

    .line 273
    goto :goto_4

    .line 274
    :cond_d
    move-object/from16 v19, v3

    .line 276
    move-object/from16 v18, v5

    .line 278
    move/from16 p1, v11

    .line 280
    invoke-static {v14, v1, v2}, Landroidx/constraintlayout/core/motion/utils/o;->f(Ljava/lang/String;J)Landroidx/constraintlayout/core/motion/utils/o;

    .line 283
    move-result-object v3

    .line 284
    :goto_4
    invoke-virtual {v3, v14}, Landroidx/constraintlayout/core/motion/utils/o;->i(Ljava/lang/String;)V

    .line 287
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

    .line 289
    invoke-virtual {v5, v14, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    move/from16 v11, p1

    .line 294
    move-object/from16 v5, v18

    .line 296
    move-object/from16 v3, v19

    .line 298
    const/4 v8, -0x1

    .line 299
    const/4 v9, 0x0

    .line 300
    goto :goto_1

    .line 301
    :cond_e
    move-object/from16 v19, v3

    .line 303
    move-object/from16 v18, v5

    .line 305
    move/from16 p1, v11

    .line 307
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

    .line 309
    if-eqz v3, :cond_10

    .line 311
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 314
    move-result v5

    .line 315
    const/4 v7, 0x0

    .line 316
    :cond_f
    :goto_5
    if-ge v7, v5, :cond_10

    .line 318
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 321
    move-result-object v8

    .line 322
    add-int/lit8 v7, v7, 0x1

    .line 324
    check-cast v8, Landroidx/constraintlayout/core/motion/key/b;

    .line 326
    instance-of v9, v8, Landroidx/constraintlayout/core/motion/key/c;

    .line 328
    if-eqz v9, :cond_f

    .line 330
    iget-object v9, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

    .line 332
    invoke-virtual {v8, v9}, Landroidx/constraintlayout/core/motion/key/b;->f(Ljava/util/HashMap;)V

    .line 335
    goto :goto_5

    .line 336
    :cond_10
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->o:Landroidx/constraintlayout/core/motion/d;

    .line 338
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

    .line 340
    const/4 v7, 0x0

    .line 341
    invoke-virtual {v3, v5, v7}, Landroidx/constraintlayout/core/motion/d;->a(Ljava/util/HashMap;I)V

    .line 344
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->p:Landroidx/constraintlayout/core/motion/d;

    .line 346
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

    .line 348
    const/16 v7, 0x64

    .line 350
    invoke-virtual {v3, v5, v7}, Landroidx/constraintlayout/core/motion/d;->a(Ljava/util/HashMap;I)V

    .line 353
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

    .line 355
    invoke-virtual {v3}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 358
    move-result-object v3

    .line 359
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 362
    move-result-object v3

    .line 363
    :cond_11
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 366
    move-result v5

    .line 367
    if-eqz v5, :cond_14

    .line 369
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 372
    move-result-object v5

    .line 373
    check-cast v5, Ljava/lang/String;

    .line 375
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 378
    move-result v7

    .line 379
    if-eqz v7, :cond_12

    .line 381
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 384
    move-result-object v7

    .line 385
    check-cast v7, Ljava/lang/Integer;

    .line 387
    if-eqz v7, :cond_12

    .line 389
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 392
    move-result v7

    .line 393
    goto :goto_7

    .line 394
    :cond_12
    const/4 v7, 0x0

    .line 395
    :goto_7
    iget-object v8, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

    .line 397
    invoke-virtual {v8, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 400
    move-result-object v5

    .line 401
    check-cast v5, Landroidx/constraintlayout/core/motion/utils/o;

    .line 403
    if-eqz v5, :cond_11

    .line 405
    invoke-virtual {v5, v7}, Landroidx/constraintlayout/core/motion/utils/o;->j(I)V

    .line 408
    goto :goto_6

    .line 409
    :cond_13
    move-object/from16 v19, v3

    .line 411
    move-object/from16 v18, v5

    .line 413
    move/from16 p1, v11

    .line 415
    :cond_14
    invoke-virtual/range {v19 .. v19}, Ljava/util/HashSet;->isEmpty()Z

    .line 418
    move-result v3

    .line 419
    if-nez v3, :cond_1f

    .line 421
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->H:Ljava/util/HashMap;

    .line 423
    if-nez v3, :cond_15

    .line 425
    new-instance v3, Ljava/util/HashMap;

    .line 427
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 430
    iput-object v3, v0, Landroidx/constraintlayout/core/motion/c;->H:Ljava/util/HashMap;

    .line 432
    :cond_15
    invoke-virtual/range {v19 .. v19}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 435
    move-result-object v3

    .line 436
    :goto_8
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 439
    move-result v5

    .line 440
    if-eqz v5, :cond_1b

    .line 442
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 445
    move-result-object v5

    .line 446
    check-cast v5, Ljava/lang/String;

    .line 448
    iget-object v7, v0, Landroidx/constraintlayout/core/motion/c;->H:Ljava/util/HashMap;

    .line 450
    invoke-virtual {v7, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 453
    move-result v7

    .line 454
    if-eqz v7, :cond_16

    .line 456
    goto :goto_8

    .line 457
    :cond_16
    invoke-virtual {v5, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 460
    move-result v7

    .line 461
    if-eqz v7, :cond_1a

    .line 463
    new-instance v7, Landroidx/constraintlayout/core/motion/utils/i$b;

    .line 465
    invoke-direct {v7}, Landroidx/constraintlayout/core/motion/utils/i$b;-><init>()V

    .line 468
    invoke-virtual {v5, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 471
    move-result-object v8

    .line 472
    aget-object v8, v8, p1

    .line 474
    iget-object v9, v0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

    .line 476
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 479
    move-result v10

    .line 480
    const/4 v11, 0x0

    .line 481
    :cond_17
    :goto_9
    if-ge v11, v10, :cond_19

    .line 483
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 486
    move-result-object v14

    .line 487
    add-int/lit8 v11, v11, 0x1

    .line 489
    check-cast v14, Landroidx/constraintlayout/core/motion/key/b;

    .line 491
    iget-object v15, v14, Landroidx/constraintlayout/core/motion/key/b;->l:Ljava/util/HashMap;

    .line 493
    if-nez v15, :cond_18

    .line 495
    goto :goto_9

    .line 496
    :cond_18
    invoke-virtual {v15, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 499
    move-result-object v15

    .line 500
    check-cast v15, Landroidx/constraintlayout/core/motion/b;

    .line 502
    if-eqz v15, :cond_17

    .line 504
    iget v14, v14, Landroidx/constraintlayout/core/motion/key/b;->h:I

    .line 506
    invoke-virtual {v7, v14, v15}, Landroidx/constraintlayout/core/motion/utils/i$b;->a(ILandroidx/constraintlayout/core/motion/b;)V

    .line 509
    goto :goto_9

    .line 510
    :cond_19
    new-instance v8, Landroidx/constraintlayout/core/motion/utils/o$c;

    .line 512
    invoke-direct {v8, v5, v7}, Landroidx/constraintlayout/core/motion/utils/o$c;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/i$b;)V

    .line 515
    goto :goto_a

    .line 516
    :cond_1a
    invoke-static {v5, v1, v2}, Landroidx/constraintlayout/core/motion/utils/o;->f(Ljava/lang/String;J)Landroidx/constraintlayout/core/motion/utils/o;

    .line 519
    move-result-object v8

    .line 520
    :goto_a
    invoke-virtual {v8, v5}, Landroidx/constraintlayout/core/motion/utils/o;->i(Ljava/lang/String;)V

    .line 523
    goto :goto_8

    .line 524
    :cond_1b
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

    .line 526
    if-eqz v1, :cond_1d

    .line 528
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 531
    move-result v2

    .line 532
    const/4 v3, 0x0

    .line 533
    :cond_1c
    :goto_b
    if-ge v3, v2, :cond_1d

    .line 535
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 538
    move-result-object v5

    .line 539
    add-int/lit8 v3, v3, 0x1

    .line 541
    check-cast v5, Landroidx/constraintlayout/core/motion/key/b;

    .line 543
    instance-of v7, v5, Landroidx/constraintlayout/core/motion/key/f;

    .line 545
    if-eqz v7, :cond_1c

    .line 547
    check-cast v5, Landroidx/constraintlayout/core/motion/key/f;

    .line 549
    iget-object v7, v0, Landroidx/constraintlayout/core/motion/c;->H:Ljava/util/HashMap;

    .line 551
    invoke-virtual {v5, v7}, Landroidx/constraintlayout/core/motion/key/f;->v(Ljava/util/HashMap;)V

    .line 554
    goto :goto_b

    .line 555
    :cond_1d
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->H:Ljava/util/HashMap;

    .line 557
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 560
    move-result-object v1

    .line 561
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 564
    move-result-object v1

    .line 565
    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 568
    move-result v2

    .line 569
    if-eqz v2, :cond_1f

    .line 571
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 574
    move-result-object v2

    .line 575
    check-cast v2, Ljava/lang/String;

    .line 577
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 580
    move-result v3

    .line 581
    if-eqz v3, :cond_1e

    .line 583
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 586
    move-result-object v3

    .line 587
    check-cast v3, Ljava/lang/Integer;

    .line 589
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 592
    move-result v3

    .line 593
    goto :goto_d

    .line 594
    :cond_1e
    const/4 v3, 0x0

    .line 595
    :goto_d
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->H:Ljava/util/HashMap;

    .line 597
    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 600
    move-result-object v2

    .line 601
    check-cast v2, Landroidx/constraintlayout/core/motion/utils/t;

    .line 603
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/motion/utils/t;->f(I)V

    .line 606
    goto :goto_c

    .line 607
    :cond_1f
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

    .line 609
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 612
    move-result v1

    .line 613
    add-int/lit8 v2, v1, 0x2

    .line 615
    new-array v3, v2, [Landroidx/constraintlayout/core/motion/e;

    .line 617
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 619
    const/4 v7, 0x0

    .line 620
    aput-object v5, v3, v7

    .line 622
    add-int/lit8 v1, v1, 0x1

    .line 624
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 626
    aput-object v5, v3, v1

    .line 628
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

    .line 630
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 633
    move-result v1

    .line 634
    if-lez v1, :cond_20

    .line 636
    iget v1, v0, Landroidx/constraintlayout/core/motion/c;->l:I

    .line 638
    sget v5, Landroidx/constraintlayout/core/motion/key/b;->m:I

    .line 640
    if-ne v1, v5, :cond_20

    .line 642
    iput v7, v0, Landroidx/constraintlayout/core/motion/c;->l:I

    .line 644
    :cond_20
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

    .line 646
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 649
    move-result v5

    .line 650
    move/from16 v7, p1

    .line 652
    const/4 v6, 0x0

    .line 653
    :goto_e
    if-ge v6, v5, :cond_21

    .line 655
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 658
    move-result-object v8

    .line 659
    add-int/lit8 v6, v6, 0x1

    .line 661
    check-cast v8, Landroidx/constraintlayout/core/motion/e;

    .line 663
    add-int/lit8 v9, v7, 0x1

    .line 665
    aput-object v8, v3, v7

    .line 667
    move v7, v9

    .line 668
    goto :goto_e

    .line 669
    :cond_21
    new-instance v1, Ljava/util/HashSet;

    .line 671
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 674
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 676
    iget-object v5, v5, Landroidx/constraintlayout/core/motion/e;->p:Ljava/util/HashMap;

    .line 678
    invoke-virtual {v5}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 681
    move-result-object v5

    .line 682
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 685
    move-result-object v5

    .line 686
    :cond_22
    :goto_f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 689
    move-result v6

    .line 690
    if-eqz v6, :cond_23

    .line 692
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 695
    move-result-object v6

    .line 696
    check-cast v6, Ljava/lang/String;

    .line 698
    iget-object v7, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 700
    iget-object v7, v7, Landroidx/constraintlayout/core/motion/e;->p:Ljava/util/HashMap;

    .line 702
    invoke-virtual {v7, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 705
    move-result v7

    .line 706
    if-eqz v7, :cond_22

    .line 708
    new-instance v7, Ljava/lang/StringBuilder;

    .line 710
    invoke-direct {v7, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 713
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 716
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 719
    move-result-object v7

    .line 720
    invoke-virtual {v4, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 723
    move-result v7

    .line 724
    if-nez v7, :cond_22

    .line 726
    invoke-virtual {v1, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 729
    goto :goto_f

    .line 730
    :cond_23
    const/4 v7, 0x0

    .line 731
    new-array v4, v7, [Ljava/lang/String;

    .line 733
    invoke-virtual {v1, v4}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 736
    move-result-object v1

    .line 737
    check-cast v1, [Ljava/lang/String;

    .line 739
    iput-object v1, v0, Landroidx/constraintlayout/core/motion/c;->A:[Ljava/lang/String;

    .line 741
    array-length v1, v1

    .line 742
    new-array v1, v1, [I

    .line 744
    iput-object v1, v0, Landroidx/constraintlayout/core/motion/c;->B:[I

    .line 746
    const/4 v1, 0x0

    .line 747
    :goto_10
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->A:[Ljava/lang/String;

    .line 749
    array-length v5, v4

    .line 750
    if-ge v1, v5, :cond_26

    .line 752
    aget-object v4, v4, v1

    .line 754
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->B:[I

    .line 756
    const/16 v17, 0x0

    .line 758
    aput v17, v5, v1

    .line 760
    const/4 v5, 0x0

    .line 761
    :goto_11
    if-ge v5, v2, :cond_25

    .line 763
    aget-object v6, v3, v5

    .line 765
    iget-object v6, v6, Landroidx/constraintlayout/core/motion/e;->p:Ljava/util/HashMap;

    .line 767
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 770
    move-result v6

    .line 771
    if-eqz v6, :cond_24

    .line 773
    aget-object v6, v3, v5

    .line 775
    iget-object v6, v6, Landroidx/constraintlayout/core/motion/e;->p:Ljava/util/HashMap;

    .line 777
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 780
    move-result-object v6

    .line 781
    check-cast v6, Landroidx/constraintlayout/core/motion/b;

    .line 783
    if-eqz v6, :cond_24

    .line 785
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->B:[I

    .line 787
    aget v5, v4, v1

    .line 789
    invoke-virtual {v6}, Landroidx/constraintlayout/core/motion/b;->r()I

    .line 792
    move-result v6

    .line 793
    add-int/2addr v6, v5

    .line 794
    aput v6, v4, v1

    .line 796
    goto :goto_12

    .line 797
    :cond_24
    add-int/lit8 v5, v5, 0x1

    .line 799
    goto :goto_11

    .line 800
    :cond_25
    :goto_12
    add-int/lit8 v1, v1, 0x1

    .line 802
    goto :goto_10

    .line 803
    :cond_26
    const/16 v17, 0x0

    .line 805
    aget-object v1, v3, v17

    .line 807
    iget v1, v1, Landroidx/constraintlayout/core/motion/e;->l:I

    .line 809
    const/4 v5, -0x1

    .line 810
    if-eq v1, v5, :cond_27

    .line 812
    move/from16 v1, p1

    .line 814
    goto :goto_13

    .line 815
    :cond_27
    const/4 v1, 0x0

    .line 816
    :goto_13
    array-length v4, v4

    .line 817
    const/16 v5, 0x12

    .line 819
    add-int/2addr v5, v4

    .line 820
    new-array v4, v5, [Z

    .line 822
    move/from16 v6, p1

    .line 824
    :goto_14
    if-ge v6, v2, :cond_28

    .line 826
    aget-object v7, v3, v6

    .line 828
    add-int/lit8 v8, v6, -0x1

    .line 830
    aget-object v8, v3, v8

    .line 832
    iget-object v9, v0, Landroidx/constraintlayout/core/motion/c;->A:[Ljava/lang/String;

    .line 834
    invoke-virtual {v7, v8, v4, v9, v1}, Landroidx/constraintlayout/core/motion/e;->e(Landroidx/constraintlayout/core/motion/e;[Z[Ljava/lang/String;Z)V

    .line 837
    add-int/lit8 v6, v6, 0x1

    .line 839
    goto :goto_14

    .line 840
    :cond_28
    move/from16 v6, p1

    .line 842
    const/4 v1, 0x0

    .line 843
    :goto_15
    if-ge v6, v5, :cond_2a

    .line 845
    aget-boolean v7, v4, v6

    .line 847
    if-eqz v7, :cond_29

    .line 849
    add-int/lit8 v1, v1, 0x1

    .line 851
    :cond_29
    add-int/lit8 v6, v6, 0x1

    .line 853
    goto :goto_15

    .line 854
    :cond_2a
    new-array v6, v1, [I

    .line 856
    iput-object v6, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 858
    const/4 v6, 0x2

    .line 859
    invoke-static {v6, v1}, Ljava/lang/Math;->max(II)I

    .line 862
    move-result v1

    .line 863
    new-array v7, v1, [D

    .line 865
    iput-object v7, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 867
    new-array v1, v1, [D

    .line 869
    iput-object v1, v0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 871
    move/from16 v7, p1

    .line 873
    const/4 v1, 0x0

    .line 874
    :goto_16
    if-ge v7, v5, :cond_2c

    .line 876
    aget-boolean v8, v4, v7

    .line 878
    if-eqz v8, :cond_2b

    .line 880
    iget-object v8, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 882
    add-int/lit8 v9, v1, 0x1

    .line 884
    aput v7, v8, v1

    .line 886
    move v1, v9

    .line 887
    :cond_2b
    add-int/lit8 v7, v7, 0x1

    .line 889
    goto :goto_16

    .line 890
    :cond_2c
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 892
    array-length v1, v1

    .line 893
    new-array v4, v6, [I

    .line 895
    aput v1, v4, p1

    .line 897
    const/16 v17, 0x0

    .line 899
    aput v2, v4, v17

    .line 901
    sget-object v1, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 903
    invoke-static {v1, v4}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 906
    move-result-object v4

    .line 907
    check-cast v4, [[D

    .line 909
    new-array v5, v2, [D

    .line 911
    const/4 v7, 0x0

    .line 912
    :goto_17
    if-ge v7, v2, :cond_2d

    .line 914
    aget-object v8, v3, v7

    .line 916
    aget-object v9, v4, v7

    .line 918
    iget-object v10, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 920
    invoke-virtual {v8, v9, v10}, Landroidx/constraintlayout/core/motion/e;->f([D[I)V

    .line 923
    aget-object v8, v3, v7

    .line 925
    iget v8, v8, Landroidx/constraintlayout/core/motion/e;->d:F

    .line 927
    float-to-double v8, v8

    .line 928
    aput-wide v8, v5, v7

    .line 930
    add-int/lit8 v7, v7, 0x1

    .line 932
    goto :goto_17

    .line 933
    :cond_2d
    const/4 v7, 0x0

    .line 934
    :goto_18
    iget-object v8, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 936
    array-length v9, v8

    .line 937
    if-ge v7, v9, :cond_2f

    .line 939
    aget v8, v8, v7

    .line 941
    sget-object v9, Landroidx/constraintlayout/core/motion/e;->G:[Ljava/lang/String;

    .line 943
    array-length v9, v9

    .line 944
    if-ge v8, v9, :cond_2e

    .line 946
    new-instance v8, Ljava/lang/StringBuilder;

    .line 948
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 951
    sget-object v9, Landroidx/constraintlayout/core/motion/e;->G:[Ljava/lang/String;

    .line 953
    iget-object v10, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 955
    aget v10, v10, v7

    .line 957
    aget-object v9, v9, v10

    .line 959
    const-string v10, " ["

    .line 961
    invoke-static {v8, v9, v10}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 964
    move-result-object v8

    .line 965
    const/4 v9, 0x0

    .line 966
    :goto_19
    if-ge v9, v2, :cond_2e

    .line 968
    invoke-static {v8}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 971
    move-result-object v8

    .line 972
    aget-object v10, v4, v9

    .line 974
    aget-wide v11, v10, v7

    .line 976
    invoke-virtual {v8, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 979
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 982
    move-result-object v8

    .line 983
    add-int/lit8 v9, v9, 0x1

    .line 985
    goto :goto_19

    .line 986
    :cond_2e
    add-int/lit8 v7, v7, 0x1

    .line 988
    goto :goto_18

    .line 989
    :cond_2f
    iget-object v7, v0, Landroidx/constraintlayout/core/motion/c;->A:[Ljava/lang/String;

    .line 991
    array-length v7, v7

    .line 992
    add-int/lit8 v7, v7, 0x1

    .line 994
    new-array v7, v7, [Landroidx/constraintlayout/core/motion/utils/b;

    .line 996
    iput-object v7, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 998
    const/4 v7, 0x0

    .line 999
    :goto_1a
    iget-object v8, v0, Landroidx/constraintlayout/core/motion/c;->A:[Ljava/lang/String;

    .line 1001
    array-length v9, v8

    .line 1002
    if-ge v7, v9, :cond_33

    .line 1004
    aget-object v8, v8, v7

    .line 1006
    const/4 v9, 0x0

    .line 1007
    const/4 v10, 0x0

    .line 1008
    const/4 v11, 0x0

    .line 1009
    const/4 v12, 0x0

    .line 1010
    :goto_1b
    if-ge v9, v2, :cond_32

    .line 1012
    aget-object v13, v3, v9

    .line 1014
    invoke-virtual {v13, v8}, Landroidx/constraintlayout/core/motion/e;->n(Ljava/lang/String;)Z

    .line 1017
    move-result v13

    .line 1018
    if-eqz v13, :cond_31

    .line 1020
    if-nez v12, :cond_30

    .line 1022
    new-array v11, v2, [D

    .line 1024
    aget-object v12, v3, v9

    .line 1026
    invoke-virtual {v12, v8}, Landroidx/constraintlayout/core/motion/e;->l(Ljava/lang/String;)I

    .line 1029
    move-result v12

    .line 1030
    new-array v13, v6, [I

    .line 1032
    aput v12, v13, p1

    .line 1034
    const/4 v14, 0x0

    .line 1035
    aput v2, v13, v14

    .line 1037
    invoke-static {v1, v13}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 1040
    move-result-object v12

    .line 1041
    check-cast v12, [[D

    .line 1043
    goto :goto_1c

    .line 1044
    :cond_30
    const/4 v14, 0x0

    .line 1045
    :goto_1c
    aget-object v13, v3, v9

    .line 1047
    iget v15, v13, Landroidx/constraintlayout/core/motion/e;->d:F

    .line 1049
    move/from16 v19, v7

    .line 1051
    float-to-double v6, v15

    .line 1052
    aput-wide v6, v11, v10

    .line 1054
    aget-object v6, v12, v10

    .line 1056
    invoke-virtual {v13, v8, v6, v14}, Landroidx/constraintlayout/core/motion/e;->k(Ljava/lang/String;[DI)I

    .line 1059
    add-int/lit8 v10, v10, 0x1

    .line 1061
    goto :goto_1d

    .line 1062
    :cond_31
    move/from16 v19, v7

    .line 1064
    :goto_1d
    add-int/lit8 v9, v9, 0x1

    .line 1066
    move/from16 v7, v19

    .line 1068
    const/4 v6, 0x2

    .line 1069
    goto :goto_1b

    .line 1070
    :cond_32
    move/from16 v19, v7

    .line 1072
    invoke-static {v11, v10}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 1075
    move-result-object v6

    .line 1076
    invoke-static {v12, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 1079
    move-result-object v7

    .line 1080
    check-cast v7, [[D

    .line 1082
    iget-object v8, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 1084
    add-int/lit8 v9, v19, 0x1

    .line 1086
    iget v10, v0, Landroidx/constraintlayout/core/motion/c;->l:I

    .line 1088
    invoke-static {v10, v6, v7}, Landroidx/constraintlayout/core/motion/utils/b;->a(I[D[[D)Landroidx/constraintlayout/core/motion/utils/b;

    .line 1091
    move-result-object v6

    .line 1092
    aput-object v6, v8, v9

    .line 1094
    move v7, v9

    .line 1095
    const/4 v6, 0x2

    .line 1096
    goto :goto_1a

    .line 1097
    :cond_33
    iget-object v6, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 1099
    iget v7, v0, Landroidx/constraintlayout/core/motion/c;->l:I

    .line 1101
    invoke-static {v7, v5, v4}, Landroidx/constraintlayout/core/motion/utils/b;->a(I[D[[D)Landroidx/constraintlayout/core/motion/utils/b;

    .line 1104
    move-result-object v4

    .line 1105
    const/16 v17, 0x0

    .line 1107
    aput-object v4, v6, v17

    .line 1109
    aget-object v4, v3, v17

    .line 1111
    iget v4, v4, Landroidx/constraintlayout/core/motion/e;->l:I

    .line 1113
    const/4 v5, -0x1

    .line 1114
    if-eq v4, v5, :cond_35

    .line 1116
    new-array v4, v2, [I

    .line 1118
    new-array v5, v2, [D

    .line 1120
    const/4 v6, 0x2

    .line 1121
    new-array v7, v6, [I

    .line 1123
    aput v6, v7, p1

    .line 1125
    aput v2, v7, v17

    .line 1127
    invoke-static {v1, v7}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 1130
    move-result-object v1

    .line 1131
    check-cast v1, [[D

    .line 1133
    const/4 v7, 0x0

    .line 1134
    :goto_1e
    if-ge v7, v2, :cond_34

    .line 1136
    aget-object v6, v3, v7

    .line 1138
    iget v8, v6, Landroidx/constraintlayout/core/motion/e;->l:I

    .line 1140
    aput v8, v4, v7

    .line 1142
    iget v8, v6, Landroidx/constraintlayout/core/motion/e;->d:F

    .line 1144
    float-to-double v8, v8

    .line 1145
    aput-wide v8, v5, v7

    .line 1147
    aget-object v8, v1, v7

    .line 1149
    iget v9, v6, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 1151
    float-to-double v9, v9

    .line 1152
    const/16 v17, 0x0

    .line 1154
    aput-wide v9, v8, v17

    .line 1156
    iget v6, v6, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 1158
    float-to-double v9, v6

    .line 1159
    aput-wide v9, v8, p1

    .line 1161
    add-int/lit8 v7, v7, 0x1

    .line 1163
    goto :goto_1e

    .line 1164
    :cond_34
    const/16 v17, 0x0

    .line 1166
    new-instance v2, Landroidx/constraintlayout/core/motion/utils/a;

    .line 1168
    invoke-direct {v2, v4, v5, v1}, Landroidx/constraintlayout/core/motion/utils/a;-><init>([I[D[[D)V

    .line 1171
    iput-object v2, v0, Landroidx/constraintlayout/core/motion/c;->r:Landroidx/constraintlayout/core/motion/utils/b;

    .line 1173
    :cond_35
    new-instance v1, Ljava/util/HashMap;

    .line 1175
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 1178
    iput-object v1, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

    .line 1180
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

    .line 1182
    if-eqz v1, :cond_3a

    .line 1184
    invoke-virtual/range {v18 .. v18}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 1187
    move-result-object v1

    .line 1188
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 1190
    :goto_1f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1193
    move-result v3

    .line 1194
    if-eqz v3, :cond_37

    .line 1196
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1199
    move-result-object v3

    .line 1200
    check-cast v3, Ljava/lang/String;

    .line 1202
    invoke-static {v3}, Landroidx/constraintlayout/core/motion/utils/h;->d(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/h;

    .line 1205
    move-result-object v4

    .line 1206
    invoke-virtual {v4}, Landroidx/constraintlayout/core/motion/utils/h;->k()Z

    .line 1209
    move-result v5

    .line 1210
    if-eqz v5, :cond_36

    .line 1212
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 1215
    move-result v5

    .line 1216
    if-eqz v5, :cond_36

    .line 1218
    invoke-direct {v0}, Landroidx/constraintlayout/core/motion/c;->J()F

    .line 1221
    move-result v2

    .line 1222
    :cond_36
    invoke-virtual {v4, v3}, Landroidx/constraintlayout/core/motion/utils/h;->i(Ljava/lang/String;)V

    .line 1225
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

    .line 1227
    invoke-virtual {v5, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1230
    goto :goto_1f

    .line 1231
    :cond_37
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->G:Ljava/util/ArrayList;

    .line 1233
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1236
    move-result v3

    .line 1237
    move/from16 v9, v17

    .line 1239
    :cond_38
    :goto_20
    if-ge v9, v3, :cond_39

    .line 1241
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1244
    move-result-object v4

    .line 1245
    add-int/lit8 v9, v9, 0x1

    .line 1247
    check-cast v4, Landroidx/constraintlayout/core/motion/key/b;

    .line 1249
    instance-of v5, v4, Landroidx/constraintlayout/core/motion/key/d;

    .line 1251
    if-eqz v5, :cond_38

    .line 1253
    check-cast v4, Landroidx/constraintlayout/core/motion/key/d;

    .line 1255
    iget-object v5, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

    .line 1257
    invoke-virtual {v4, v5}, Landroidx/constraintlayout/core/motion/key/d;->v(Ljava/util/HashMap;)V

    .line 1260
    goto :goto_20

    .line 1261
    :cond_39
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

    .line 1263
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 1266
    move-result-object v1

    .line 1267
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1270
    move-result-object v1

    .line 1271
    :goto_21
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1274
    move-result v3

    .line 1275
    if-eqz v3, :cond_3a

    .line 1277
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1280
    move-result-object v3

    .line 1281
    check-cast v3, Landroidx/constraintlayout/core/motion/utils/h;

    .line 1283
    invoke-virtual {v3, v2}, Landroidx/constraintlayout/core/motion/utils/h;->j(F)V

    .line 1286
    goto :goto_21

    .line 1287
    :cond_3a
    return-void
.end method

.method i([F[I)I
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 4
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 6
    aget-object v1, v1, v0

    .line 8
    invoke-virtual {v1}, Landroidx/constraintlayout/core/motion/utils/b;->h()[D

    .line 11
    move-result-object v1

    .line 12
    if-eqz p2, :cond_0

    .line 14
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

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
    check-cast v6, Landroidx/constraintlayout/core/motion/e;

    .line 32
    add-int/lit8 v7, v4, 0x1

    .line 34
    iget v6, v6, Landroidx/constraintlayout/core/motion/e;->q:I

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
    iget-object v3, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 47
    aget-object v3, v3, v0

    .line 49
    aget-wide v4, v1, p2

    .line 51
    iget-object v6, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 53
    invoke-virtual {v3, v4, v5, v6}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 56
    iget-object v3, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 58
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 60
    iget-object v5, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 62
    invoke-virtual {v3, v4, v5, p1, v2}, Landroidx/constraintlayout/core/motion/e;->g([I[D[FI)V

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

.method public j([F[I[I)I
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 4
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 6
    aget-object v1, v1, v0

    .line 8
    invoke-virtual {v1}, Landroidx/constraintlayout/core/motion/utils/b;->h()[D

    .line 11
    move-result-object v1

    .line 12
    if-eqz p2, :cond_0

    .line 14
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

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
    check-cast v6, Landroidx/constraintlayout/core/motion/e;

    .line 32
    add-int/lit8 v7, v4, 0x1

    .line 34
    iget v6, v6, Landroidx/constraintlayout/core/motion/e;->q:I

    .line 36
    aput v6, p2, v4

    .line 38
    move v4, v7

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    if-eqz p3, :cond_1

    .line 42
    iget-object p2, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

    .line 44
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 47
    move-result v2

    .line 48
    move v3, v0

    .line 49
    move v4, v3

    .line 50
    :goto_1
    if-ge v4, v2, :cond_1

    .line 52
    invoke-virtual {p2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object v5

    .line 56
    add-int/lit8 v4, v4, 0x1

    .line 58
    check-cast v5, Landroidx/constraintlayout/core/motion/e;

    .line 60
    add-int/lit8 v6, v3, 0x1

    .line 62
    const/high16 v7, 0x42c80000    # 100.0f

    .line 64
    iget v5, v5, Landroidx/constraintlayout/core/motion/e;->e:F

    .line 66
    mul-float/2addr v5, v7

    .line 67
    float-to-int v5, v5

    .line 68
    aput v5, p3, v3

    .line 70
    move v3, v6

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    move p2, v0

    .line 73
    move v8, p2

    .line 74
    :goto_2
    array-length p3, v1

    .line 75
    if-ge p2, p3, :cond_2

    .line 77
    iget-object p3, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 79
    aget-object p3, p3, v0

    .line 81
    aget-wide v2, v1, p2

    .line 83
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 85
    invoke-virtual {p3, v2, v3, v4}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 88
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 90
    aget-wide v3, v1, p2

    .line 92
    iget-object v5, p0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 94
    iget-object v6, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 96
    move-object v7, p1

    .line 97
    invoke-virtual/range {v2 .. v8}, Landroidx/constraintlayout/core/motion/e;->h(D[I[D[FI)V

    .line 100
    add-int/lit8 v8, v8, 0x2

    .line 102
    add-int/lit8 p2, p2, 0x1

    .line 104
    goto :goto_2

    .line 105
    :cond_2
    div-int/lit8 v8, v8, 0x2

    .line 107
    return v8

    .line 108
    :cond_3
    return v0
.end method

.method public j0(Landroidx/constraintlayout/core/motion/c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/motion/c;->S:Landroidx/constraintlayout/core/motion/c;

    .line 3
    return-void
.end method

.method public k([FI)V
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
    iget-object v4, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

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
    iget-object v7, v0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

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
    iget-object v9, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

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
    check-cast v5, Landroidx/constraintlayout/core/motion/utils/h;

    .line 53
    :goto_2
    iget-object v9, v0, Landroidx/constraintlayout/core/motion/c;->J:Ljava/util/HashMap;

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
    check-cast v6, Landroidx/constraintlayout/core/motion/utils/h;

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
    iget v11, v0, Landroidx/constraintlayout/core/motion/c;->u:F

    .line 71
    cmpl-float v12, v11, v3

    .line 73
    const/4 v13, 0x0

    .line 74
    if-eqz v12, :cond_5

    .line 76
    iget v12, v0, Landroidx/constraintlayout/core/motion/c;->t:F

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
    iget-object v14, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 103
    iget-object v14, v14, Landroidx/constraintlayout/core/motion/e;->b:Landroidx/constraintlayout/core/motion/utils/d;

    .line 105
    iget-object v15, v0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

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
    check-cast v1, Landroidx/constraintlayout/core/motion/e;

    .line 128
    move/from16 v19, v2

    .line 130
    iget-object v2, v1, Landroidx/constraintlayout/core/motion/e;->b:Landroidx/constraintlayout/core/motion/utils/d;

    .line 132
    if-eqz v2, :cond_7

    .line 134
    move-object/from16 v20, v2

    .line 136
    iget v2, v1, Landroidx/constraintlayout/core/motion/e;->d:F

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
    iget v1, v1, Landroidx/constraintlayout/core/motion/e;->d:F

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
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 191
    aget-object v1, v1, v18

    .line 193
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 195
    invoke-virtual {v1, v11, v12, v2}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 198
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->r:Landroidx/constraintlayout/core/motion/utils/b;

    .line 200
    if-eqz v1, :cond_b

    .line 202
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 204
    array-length v3, v2

    .line 205
    if-lez v3, :cond_b

    .line 207
    invoke-virtual {v1, v11, v12, v2}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 210
    :cond_b
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 212
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 214
    iget-object v3, v0, Landroidx/constraintlayout/core/motion/c;->y:[D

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
    invoke-virtual/range {v20 .. v26}, Landroidx/constraintlayout/core/motion/e;->h(D[I[D[FI)V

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

.method public l(F[FI)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/core/motion/c;->o(F[F)F

    .line 5
    move-result p1

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 8
    const/4 v1, 0x0

    .line 9
    aget-object v0, v0, v1

    .line 11
    float-to-double v1, p1

    .line 12
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 14
    invoke-virtual {v0, v1, v2, p1}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 17
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 19
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 21
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 23
    invoke-virtual {p1, v0, v1, p2, p3}, Landroidx/constraintlayout/core/motion/e;->m([I[D[FI)V

    .line 26
    return-void
.end method

.method m([FI)V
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
    invoke-direct {p0, v3, v4}, Landroidx/constraintlayout/core/motion/c;->o(F[F)F

    .line 17
    move-result v3

    .line 18
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 20
    aget-object v4, v4, v0

    .line 22
    float-to-double v5, v3

    .line 23
    iget-object v3, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 25
    invoke-virtual {v4, v5, v6, v3}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 28
    iget-object v3, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 30
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 32
    iget-object v5, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 34
    mul-int/lit8 v6, v2, 0x8

    .line 36
    invoke-virtual {v3, v4, v5, p1, v6}, Landroidx/constraintlayout/core/motion/e;->m([I[D[FI)V

    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-void
.end method

.method n(Z)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public p()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget-object v0, v0, Landroidx/constraintlayout/core/motion/e;->m:Ljava/lang/String;

    .line 5
    return-object v0
.end method

.method q(Ljava/lang/String;[FI)I
    .locals 1

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/constraintlayout/core/motion/c;->I:Ljava/util/HashMap;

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

.method public r(D[F[F)V
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v5, v0, [D

    .line 4
    new-array v7, v0, [D

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 8
    const/4 v1, 0x0

    .line 9
    aget-object v0, v0, v1

    .line 11
    invoke-virtual {v0, p1, p2, v5}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 14
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 16
    aget-object v0, v0, v1

    .line 18
    invoke-virtual {v0, p1, p2, v7}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-static {p4, v0}, Ljava/util/Arrays;->fill([FF)V

    .line 25
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 27
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 29
    move-wide v2, p1

    .line 30
    move-object v6, p3

    .line 31
    move-object v8, p4

    .line 32
    invoke-virtual/range {v1 .. v8}, Landroidx/constraintlayout/core/motion/e;->i(D[I[D[F[D[F)V

    .line 35
    return-void
.end method

.method public s()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/motion/c;->v:F

    .line 3
    return v0
.end method

.method public t()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/motion/c;->w:F

    .line 3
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
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 10
    iget v1, v1, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, " y: "

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 22
    iget v2, v2, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 27
    const-string v2, " end: x: "

    .line 29
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 34
    iget v2, v2, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 44
    iget v1, v1, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    move-result-object v0

    .line 53
    return-object v0
.end method

.method public u(FFF[F)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->F:[F

    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/core/motion/c;->o(F[F)F

    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_3

    .line 12
    aget-object v0, v0, v1

    .line 14
    float-to-double v2, p1

    .line 15
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 17
    invoke-virtual {v0, v2, v3, p1}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 20
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/c;->q:[Landroidx/constraintlayout/core/motion/utils/b;

    .line 22
    aget-object p1, p1, v1

    .line 24
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 26
    invoke-virtual {p1, v2, v3, v0}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 29
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/c;->F:[F

    .line 31
    aget p1, p1, v1

    .line 33
    :goto_0
    iget-object v9, p0, Landroidx/constraintlayout/core/motion/c;->z:[D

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
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/c;->r:Landroidx/constraintlayout/core/motion/utils/b;

    .line 49
    if-eqz p1, :cond_2

    .line 51
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 53
    array-length v1, v0

    .line 54
    if-lez v1, :cond_1

    .line 56
    invoke-virtual {p1, v2, v3, v0}, Landroidx/constraintlayout/core/motion/utils/b;->d(D[D)V

    .line 59
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/c;->r:Landroidx/constraintlayout/core/motion/utils/b;

    .line 61
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 63
    invoke-virtual {p1, v2, v3, v0}, Landroidx/constraintlayout/core/motion/utils/b;->g(D[D)V

    .line 66
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 68
    iget-object v8, p0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 70
    iget-object v9, p0, Landroidx/constraintlayout/core/motion/c;->z:[D

    .line 72
    iget-object v10, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 74
    move v5, p2

    .line 75
    move v6, p3

    .line 76
    move-object v7, p4

    .line 77
    invoke-virtual/range {v4 .. v10}, Landroidx/constraintlayout/core/motion/e;->t(FF[F[I[D[D)V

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
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 86
    iget-object v8, p0, Landroidx/constraintlayout/core/motion/c;->x:[I

    .line 88
    iget-object v10, p0, Landroidx/constraintlayout/core/motion/c;->y:[D

    .line 90
    invoke-virtual/range {v4 .. v10}, Landroidx/constraintlayout/core/motion/e;->t(FF[F[I[D[D)V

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
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 99
    iget p2, p1, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 101
    iget-object p3, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 103
    iget p4, p3, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 105
    sub-float/2addr p2, p4

    .line 106
    iget p4, p1, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 108
    iget v0, p3, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 110
    sub-float/2addr p4, v0

    .line 111
    iget v0, p1, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 113
    iget v2, p3, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 115
    sub-float/2addr v0, v2

    .line 116
    iget p1, p1, Landroidx/constraintlayout/core/motion/e;->i:F

    .line 118
    iget p3, p3, Landroidx/constraintlayout/core/motion/e;->i:F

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

.method public v()I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->m:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->c:I

    .line 5
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->E:Ljava/util/ArrayList;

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
    check-cast v4, Landroidx/constraintlayout/core/motion/e;

    .line 22
    iget v4, v4, Landroidx/constraintlayout/core/motion/e;->c:I

    .line 24
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 27
    move-result v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 31
    iget v1, v1, Landroidx/constraintlayout/core/motion/e;->c:I

    .line 33
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 36
    move-result v0

    .line 37
    return v0
.end method

.method public w()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->i:F

    .line 5
    return v0
.end method

.method public x()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->h:F

    .line 5
    return v0
.end method

.method public y()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->f:F

    .line 5
    return v0
.end method

.method public z()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/c;->n:Landroidx/constraintlayout/core/motion/e;

    .line 3
    iget v0, v0, Landroidx/constraintlayout/core/motion/e;->g:F

    .line 5
    return v0
.end method

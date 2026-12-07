.class Landroidx/constraintlayout/core/motion/utils/a$a;
.super Ljava/lang/Object;
.source "ArcCurveFit.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/motion/utils/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# static fields
.field private static final s:Ljava/lang/String;

.field private static t:[D = null

.field private static final u:D = 0.001


# instance fields
.field a:[D

.field b:D

.field c:D

.field d:D

.field e:D

.field f:D

.field g:D

.field h:D

.field i:D

.field j:D

.field k:D

.field l:D

.field m:D

.field n:D

.field o:D

.field p:D

.field q:Z

.field r:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "Arc"

    sput-object v0, Landroidx/constraintlayout/core/motion/utils/a$a;->s:Ljava/lang/String;

    .line 1
    const/16 v0, 0x5b

    .line 3
    new-array v0, v0, [D

    .line 5
    sput-object v0, Landroidx/constraintlayout/core/motion/utils/a$a;->t:[D

    .line 7
    return-void
.end method

.method constructor <init>(IDDDDDD)V
    .locals 15

    .prologue
    .line 1
    move/from16 v0, p1

    .line 3
    move-wide/from16 v1, p2

    .line 5
    move-wide/from16 v3, p4

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    const/4 v5, 0x0

    .line 11
    iput-boolean v5, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->r:Z

    .line 13
    sub-double v6, p10, p6

    .line 15
    sub-double v8, p12, p8

    .line 17
    const/4 v10, 0x1

    .line 18
    if-eq v0, v10, :cond_4

    .line 20
    const/4 v11, 0x4

    .line 21
    const-wide/16 v12, 0x0

    .line 23
    if-eq v0, v11, :cond_2

    .line 25
    const/4 v11, 0x5

    .line 26
    if-eq v0, v11, :cond_0

    .line 28
    iput-boolean v5, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->q:Z

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    cmpg-double v11, v8, v12

    .line 33
    if-gez v11, :cond_1

    .line 35
    move v5, v10

    .line 36
    :cond_1
    iput-boolean v5, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->q:Z

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    cmpl-double v11, v8, v12

    .line 41
    if-lez v11, :cond_3

    .line 43
    move v5, v10

    .line 44
    :cond_3
    iput-boolean v5, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->q:Z

    .line 46
    goto :goto_0

    .line 47
    :cond_4
    iput-boolean v10, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->q:Z

    .line 49
    :goto_0
    iput-wide v1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->c:D

    .line 51
    iput-wide v3, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->d:D

    .line 53
    const-wide/high16 v11, 0x3ff0000000000000L    # 1.0

    .line 55
    sub-double v1, v3, v1

    .line 57
    div-double/2addr v11, v1

    .line 58
    iput-wide v11, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->i:D

    .line 60
    const/4 v1, 0x3

    .line 61
    if-ne v1, v0, :cond_5

    .line 63
    iput-boolean v10, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->r:Z

    .line 65
    :cond_5
    iget-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->r:Z

    .line 67
    if-nez v0, :cond_6

    .line 69
    invoke-static {v6, v7}, Ljava/lang/Math;->abs(D)D

    .line 72
    move-result-wide v0

    .line 73
    const-wide v2, 0x3f50624dd2f1a9fcL    # 0.001

    .line 78
    cmpg-double v0, v0, v2

    .line 80
    if-ltz v0, :cond_6

    .line 82
    invoke-static {v8, v9}, Ljava/lang/Math;->abs(D)D

    .line 85
    move-result-wide v0

    .line 86
    cmpg-double v0, v0, v2

    .line 88
    if-gez v0, :cond_7

    .line 90
    :cond_6
    move-wide/from16 v1, p6

    .line 92
    move-wide/from16 v3, p8

    .line 94
    move-wide/from16 v11, p10

    .line 96
    move-wide/from16 v13, p12

    .line 98
    goto :goto_5

    .line 99
    :cond_7
    const/16 v0, 0x65

    .line 101
    new-array v0, v0, [D

    .line 103
    iput-object v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->a:[D

    .line 105
    iget-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->q:Z

    .line 107
    const/4 v1, -0x1

    .line 108
    if-eqz v0, :cond_8

    .line 110
    move v2, v1

    .line 111
    goto :goto_1

    .line 112
    :cond_8
    move v2, v10

    .line 113
    :goto_1
    int-to-double v2, v2

    .line 114
    mul-double/2addr v6, v2

    .line 115
    iput-wide v6, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->j:D

    .line 117
    if-eqz v0, :cond_9

    .line 119
    goto :goto_2

    .line 120
    :cond_9
    move v10, v1

    .line 121
    :goto_2
    int-to-double v1, v10

    .line 122
    mul-double/2addr v8, v1

    .line 123
    iput-wide v8, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->k:D

    .line 125
    if-eqz v0, :cond_a

    .line 127
    move-wide/from16 v1, p10

    .line 129
    goto :goto_3

    .line 130
    :cond_a
    move-wide/from16 v1, p6

    .line 132
    :goto_3
    iput-wide v1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->l:D

    .line 134
    if-eqz v0, :cond_b

    .line 136
    move-wide/from16 v0, p8

    .line 138
    goto :goto_4

    .line 139
    :cond_b
    move-wide/from16 v0, p12

    .line 141
    :goto_4
    iput-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->m:D

    .line 143
    move-object v0, p0

    .line 144
    move-wide/from16 v1, p6

    .line 146
    move-wide/from16 v3, p8

    .line 148
    move-wide/from16 v5, p10

    .line 150
    move-wide/from16 v7, p12

    .line 152
    invoke-direct/range {v0 .. v8}, Landroidx/constraintlayout/core/motion/utils/a$a;->a(DDDD)V

    .line 155
    iget-wide v1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->b:D

    .line 157
    iget-wide v3, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->i:D

    .line 159
    mul-double/2addr v1, v3

    .line 160
    iput-wide v1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->n:D

    .line 162
    return-void

    .line 163
    :goto_5
    iput-boolean v10, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->r:Z

    .line 165
    iput-wide v1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->e:D

    .line 167
    iput-wide v11, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->f:D

    .line 169
    iput-wide v3, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->g:D

    .line 171
    iput-wide v13, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->h:D

    .line 173
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->hypot(DD)D

    .line 176
    move-result-wide v1

    .line 177
    iput-wide v1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->b:D

    .line 179
    iget-wide v3, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->i:D

    .line 181
    mul-double/2addr v1, v3

    .line 182
    iput-wide v1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->n:D

    .line 184
    iget-wide v1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->d:D

    .line 186
    iget-wide v3, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->c:D

    .line 188
    sub-double v10, v1, v3

    .line 190
    div-double/2addr v6, v10

    .line 191
    iput-wide v6, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->l:D

    .line 193
    sub-double/2addr v1, v3

    .line 194
    div-double/2addr v8, v1

    .line 195
    iput-wide v8, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->m:D

    .line 197
    return-void
.end method

.method private a(DDDD)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sub-double v1, p5, p1

    .line 5
    sub-double v3, p3, p7

    .line 7
    const/4 v8, 0x0

    .line 8
    const-wide/16 v9, 0x0

    .line 10
    const-wide/16 v11, 0x0

    .line 12
    const-wide/16 v13, 0x0

    .line 14
    :goto_0
    sget-object v15, Landroidx/constraintlayout/core/motion/utils/a$a;->t:[D

    .line 16
    const-wide/16 p1, 0x0

    .line 18
    array-length v5, v15

    .line 19
    if-ge v8, v5, :cond_1

    .line 21
    const-wide p3, 0x4056800000000000L    # 90.0

    .line 26
    int-to-double v5, v8

    .line 27
    mul-double v5, v5, p3

    .line 29
    array-length v15, v15

    .line 30
    add-int/lit8 v15, v15, -0x1

    .line 32
    move/from16 p4, v8

    .line 34
    int-to-double v7, v15

    .line 35
    div-double/2addr v5, v7

    .line 36
    invoke-static {v5, v6}, Ljava/lang/Math;->toRadians(D)D

    .line 39
    move-result-wide v5

    .line 40
    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    .line 43
    move-result-wide v7

    .line 44
    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    .line 47
    move-result-wide v5

    .line 48
    mul-double/2addr v7, v1

    .line 49
    mul-double/2addr v5, v3

    .line 50
    if-lez p4, :cond_0

    .line 52
    sub-double v11, v7, v11

    .line 54
    sub-double v13, v5, v13

    .line 56
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->hypot(DD)D

    .line 59
    move-result-wide v11

    .line 60
    add-double/2addr v9, v11

    .line 61
    sget-object v11, Landroidx/constraintlayout/core/motion/utils/a$a;->t:[D

    .line 63
    aput-wide v9, v11, p4

    .line 65
    :cond_0
    add-int/lit8 v11, p4, 0x1

    .line 67
    move-wide v13, v7

    .line 68
    move v8, v11

    .line 69
    move-wide v11, v13

    .line 70
    move-wide v13, v5

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    iput-wide v9, v0, Landroidx/constraintlayout/core/motion/utils/a$a;->b:D

    .line 74
    const/4 v1, 0x0

    .line 75
    :goto_1
    sget-object v2, Landroidx/constraintlayout/core/motion/utils/a$a;->t:[D

    .line 77
    array-length v3, v2

    .line 78
    if-ge v1, v3, :cond_2

    .line 80
    aget-wide v3, v2, v1

    .line 82
    div-double/2addr v3, v9

    .line 83
    aput-wide v3, v2, v1

    .line 85
    add-int/lit8 v1, v1, 0x1

    .line 87
    goto :goto_1

    .line 88
    :cond_2
    const/4 v7, 0x0

    .line 89
    :goto_2
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/utils/a$a;->a:[D

    .line 91
    array-length v2, v1

    .line 92
    if-ge v7, v2, :cond_5

    .line 94
    int-to-double v2, v7

    .line 95
    array-length v1, v1

    .line 96
    add-int/lit8 v1, v1, -0x1

    .line 98
    int-to-double v4, v1

    .line 99
    div-double/2addr v2, v4

    .line 100
    sget-object v1, Landroidx/constraintlayout/core/motion/utils/a$a;->t:[D

    .line 102
    invoke-static {v1, v2, v3}, Ljava/util/Arrays;->binarySearch([DD)I

    .line 105
    move-result v1

    .line 106
    if-ltz v1, :cond_3

    .line 108
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/utils/a$a;->a:[D

    .line 110
    int-to-double v3, v1

    .line 111
    sget-object v1, Landroidx/constraintlayout/core/motion/utils/a$a;->t:[D

    .line 113
    array-length v1, v1

    .line 114
    add-int/lit8 v1, v1, -0x1

    .line 116
    int-to-double v5, v1

    .line 117
    div-double/2addr v3, v5

    .line 118
    aput-wide v3, v2, v7

    .line 120
    goto :goto_3

    .line 121
    :cond_3
    const/4 v4, -0x1

    .line 122
    if-ne v1, v4, :cond_4

    .line 124
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/utils/a$a;->a:[D

    .line 126
    aput-wide p1, v1, v7

    .line 128
    goto :goto_3

    .line 129
    :cond_4
    neg-int v1, v1

    .line 130
    add-int/lit8 v4, v1, -0x2

    .line 132
    add-int/lit8 v1, v1, -0x1

    .line 134
    int-to-double v5, v4

    .line 135
    sget-object v8, Landroidx/constraintlayout/core/motion/utils/a$a;->t:[D

    .line 137
    aget-wide v9, v8, v4

    .line 139
    sub-double/2addr v2, v9

    .line 140
    aget-wide v11, v8, v1

    .line 142
    sub-double/2addr v11, v9

    .line 143
    div-double/2addr v2, v11

    .line 144
    add-double/2addr v2, v5

    .line 145
    array-length v1, v8

    .line 146
    add-int/lit8 v1, v1, -0x1

    .line 148
    int-to-double v4, v1

    .line 149
    div-double/2addr v2, v4

    .line 150
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/utils/a$a;->a:[D

    .line 152
    aput-wide v2, v1, v7

    .line 154
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 156
    goto :goto_2

    .line 157
    :cond_5
    return-void
.end method


# virtual methods
.method b()D
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->j:D

    .line 3
    iget-wide v2, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->p:D

    .line 5
    mul-double/2addr v0, v2

    .line 6
    iget-wide v2, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->k:D

    .line 8
    neg-double v2, v2

    .line 9
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->o:D

    .line 11
    mul-double/2addr v2, v4

    .line 12
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->n:D

    .line 14
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->hypot(DD)D

    .line 17
    move-result-wide v2

    .line 18
    div-double/2addr v4, v2

    .line 19
    iget-boolean v2, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->q:Z

    .line 21
    if-eqz v2, :cond_0

    .line 23
    neg-double v0, v0

    .line 24
    mul-double/2addr v0, v4

    .line 25
    return-wide v0

    .line 26
    :cond_0
    mul-double/2addr v0, v4

    .line 27
    return-wide v0
.end method

.method c()D
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->j:D

    .line 3
    iget-wide v2, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->p:D

    .line 5
    mul-double/2addr v0, v2

    .line 6
    iget-wide v2, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->k:D

    .line 8
    neg-double v2, v2

    .line 9
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->o:D

    .line 11
    mul-double/2addr v2, v4

    .line 12
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->n:D

    .line 14
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->hypot(DD)D

    .line 17
    move-result-wide v0

    .line 18
    div-double/2addr v4, v0

    .line 19
    iget-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->q:Z

    .line 21
    if-eqz v0, :cond_0

    .line 23
    neg-double v0, v2

    .line 24
    mul-double/2addr v0, v4

    .line 25
    return-wide v0

    .line 26
    :cond_0
    mul-double/2addr v2, v4

    .line 27
    return-wide v2
.end method

.method public d(D)D
    .locals 0

    .prologue
    .line 1
    iget-wide p1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->l:D

    .line 3
    return-wide p1
.end method

.method public e(D)D
    .locals 0

    .prologue
    .line 1
    iget-wide p1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->m:D

    .line 3
    return-wide p1
.end method

.method public f(D)D
    .locals 10

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->c:D

    .line 3
    sub-double/2addr p1, v0

    .line 4
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->i:D

    .line 6
    mul-double v6, p1, v0

    .line 8
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->e:D

    .line 10
    iget-wide v2, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->f:D

    .line 12
    move-wide v8, v4

    .line 13
    invoke-static/range {v2 .. v9}, Lb0/f;->a(DDDD)D

    .line 16
    move-result-wide p1

    .line 17
    return-wide p1
.end method

.method public g(D)D
    .locals 10

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->c:D

    .line 3
    sub-double/2addr p1, v0

    .line 4
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->i:D

    .line 6
    mul-double v6, p1, v0

    .line 8
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->g:D

    .line 10
    iget-wide v2, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->h:D

    .line 12
    move-wide v8, v4

    .line 13
    invoke-static/range {v2 .. v9}, Lb0/f;->a(DDDD)D

    .line 16
    move-result-wide p1

    .line 17
    return-wide p1
.end method

.method h()D
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->l:D

    .line 3
    iget-wide v2, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->j:D

    .line 5
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->o:D

    .line 7
    mul-double/2addr v2, v4

    .line 8
    add-double/2addr v2, v0

    .line 9
    return-wide v2
.end method

.method i()D
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->m:D

    .line 3
    iget-wide v2, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->k:D

    .line 5
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->p:D

    .line 7
    mul-double/2addr v2, v4

    .line 8
    add-double/2addr v2, v0

    .line 9
    return-wide v2
.end method

.method j(D)D
    .locals 12

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmpg-double v2, p1, v0

    .line 5
    if-gtz v2, :cond_0

    .line 7
    return-wide v0

    .line 8
    :cond_0
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 10
    cmpl-double v2, p1, v0

    .line 12
    if-ltz v2, :cond_1

    .line 14
    return-wide v0

    .line 15
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->a:[D

    .line 17
    array-length v1, v0

    .line 18
    add-int/lit8 v1, v1, -0x1

    .line 20
    int-to-double v1, v1

    .line 21
    mul-double/2addr p1, v1

    .line 22
    double-to-int v1, p1

    .line 23
    int-to-double v2, v1

    .line 24
    sub-double v8, p1, v2

    .line 26
    aget-wide v6, v0, v1

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 30
    aget-wide v4, v0, v1

    .line 32
    move-wide v10, v6

    .line 33
    invoke-static/range {v4 .. v11}, Lb0/f;->a(DDDD)D

    .line 36
    move-result-wide p1

    .line 37
    return-wide p1
.end method

.method k(D)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->q:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->d:D

    .line 7
    sub-double/2addr v0, p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->c:D

    .line 11
    sub-double v0, p1, v0

    .line 13
    :goto_0
    iget-wide p1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->i:D

    .line 15
    mul-double/2addr v0, p1

    .line 16
    const-wide p1, 0x3ff921fb54442d18L    # 1.5707963267948966

    .line 21
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/motion/utils/a$a;->j(D)D

    .line 24
    move-result-wide v0

    .line 25
    mul-double/2addr v0, p1

    .line 26
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 29
    move-result-wide p1

    .line 30
    iput-wide p1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->o:D

    .line 32
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 35
    move-result-wide p1

    .line 36
    iput-wide p1, p0, Landroidx/constraintlayout/core/motion/utils/a$a;->p:D

    .line 38
    return-void
.end method

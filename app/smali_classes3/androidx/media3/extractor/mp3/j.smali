.class final Landroidx/media3/extractor/mp3/j;
.super Ljava/lang/Object;
.source "VbriSeeker.java"

# interfaces
.implements Landroidx/media3/extractor/mp3/i;


# static fields
.field private static final g:Ljava/lang/String;


# instance fields
.field private final a:[J

.field private final b:[J

.field private final c:J

.field private final d:J

.field private final e:J

.field private final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "VbriSeeker"

    sput-object v0, Landroidx/media3/extractor/mp3/j;->g:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>([J[JJJJI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/mp3/j;->a:[J

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/mp3/j;->b:[J

    .line 8
    iput-wide p3, p0, Landroidx/media3/extractor/mp3/j;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/media3/extractor/mp3/j;->d:J

    .line 12
    iput-wide p7, p0, Landroidx/media3/extractor/mp3/j;->e:J

    .line 14
    iput p9, p0, Landroidx/media3/extractor/mp3/j;->f:I

    .line 16
    return-void
.end method

.method public static c(JJLandroidx/media3/extractor/o0$a;Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/mp3/j;
    .locals 22
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    move-wide/from16 v0, p0

    .line 3
    move-object/from16 v2, p4

    .line 5
    move-object/from16 v3, p5

    .line 7
    const/4 v4, 0x6

    .line 8
    invoke-virtual {v3, v4}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 11
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->B()I

    .line 14
    move-result v4

    .line 15
    iget v5, v2, Landroidx/media3/extractor/o0$a;->c:I

    .line 17
    int-to-long v5, v5

    .line 18
    add-long v12, p2, v5

    .line 20
    int-to-long v4, v4

    .line 21
    add-long/2addr v4, v12

    .line 22
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->B()I

    .line 25
    move-result v6

    .line 26
    const/4 v7, 0x0

    .line 27
    if-gtz v6, :cond_0

    .line 29
    return-object v7

    .line 30
    :cond_0
    iget v8, v2, Landroidx/media3/extractor/o0$a;->d:I

    .line 32
    int-to-long v9, v6

    .line 33
    iget v6, v2, Landroidx/media3/extractor/o0$a;->g:I

    .line 35
    int-to-long v14, v6

    .line 36
    mul-long/2addr v9, v14

    .line 37
    const-wide/16 v14, 0x1

    .line 39
    sub-long/2addr v9, v14

    .line 40
    invoke-static {v9, v10, v8}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 43
    move-result-wide v10

    .line 44
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->c0()I

    .line 47
    move-result v6

    .line 48
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->c0()I

    .line 51
    move-result v8

    .line 52
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->c0()I

    .line 55
    move-result v9

    .line 56
    const/4 v14, 0x2

    .line 57
    invoke-virtual {v3, v14}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 60
    iget v15, v2, Landroidx/media3/extractor/o0$a;->c:I

    .line 62
    move-object/from16 v16, v7

    .line 64
    move/from16 v17, v8

    .line 66
    int-to-long v7, v15

    .line 67
    add-long v7, p2, v7

    .line 69
    move-wide/from16 v18, v7

    .line 71
    new-array v8, v6, [J

    .line 73
    new-array v7, v6, [J

    .line 75
    const/4 v15, 0x0

    .line 76
    move v3, v15

    .line 77
    move-wide/from16 v14, v18

    .line 79
    :goto_0
    if-ge v3, v6, :cond_5

    .line 81
    move-object/from16 v19, v7

    .line 83
    move-object/from16 v18, v8

    .line 85
    int-to-long v7, v3

    .line 86
    mul-long/2addr v7, v10

    .line 87
    move-wide/from16 p2, v7

    .line 89
    int-to-long v7, v6

    .line 90
    div-long v7, p2, v7

    .line 92
    aput-wide v7, v18, v3

    .line 94
    aput-wide v14, v19, v3

    .line 96
    const/4 v7, 0x1

    .line 97
    if-eq v9, v7, :cond_4

    .line 99
    const/4 v7, 0x2

    .line 100
    if-eq v9, v7, :cond_3

    .line 102
    const/4 v8, 0x3

    .line 103
    if-eq v9, v8, :cond_2

    .line 105
    const/4 v8, 0x4

    .line 106
    if-eq v9, v8, :cond_1

    .line 108
    return-object v16

    .line 109
    :cond_1
    invoke-virtual/range {p5 .. p5}, Landroidx/media3/common/util/s0;->Y()I

    .line 112
    move-result v8

    .line 113
    goto :goto_1

    .line 114
    :cond_2
    invoke-virtual/range {p5 .. p5}, Landroidx/media3/common/util/s0;->X()I

    .line 117
    move-result v8

    .line 118
    goto :goto_1

    .line 119
    :cond_3
    invoke-virtual/range {p5 .. p5}, Landroidx/media3/common/util/s0;->c0()I

    .line 122
    move-result v8

    .line 123
    goto :goto_1

    .line 124
    :cond_4
    const/4 v7, 0x2

    .line 125
    invoke-virtual/range {p5 .. p5}, Landroidx/media3/common/util/s0;->U()I

    .line 128
    move-result v8

    .line 129
    :goto_1
    int-to-long v7, v8

    .line 130
    move/from16 p2, v3

    .line 132
    move-wide/from16 v20, v7

    .line 134
    move/from16 v3, v17

    .line 136
    move/from16 v17, v6

    .line 138
    int-to-long v6, v3

    .line 139
    mul-long v7, v20, v6

    .line 141
    add-long/2addr v14, v7

    .line 142
    add-int/lit8 v6, p2, 0x1

    .line 144
    move/from16 v7, v17

    .line 146
    move/from16 v17, v3

    .line 148
    move v3, v6

    .line 149
    move v6, v7

    .line 150
    move-object/from16 v8, v18

    .line 152
    move-object/from16 v7, v19

    .line 154
    goto :goto_0

    .line 155
    :cond_5
    move-object/from16 v19, v7

    .line 157
    move-object/from16 v18, v8

    .line 159
    const-wide/16 v6, -0x1

    .line 161
    cmp-long v3, v0, v6

    .line 163
    const-string v6, ", "

    .line 165
    const-string v7, "VbriSeeker"

    .line 167
    if-eqz v3, :cond_6

    .line 169
    cmp-long v3, v0, v4

    .line 171
    if-eqz v3, :cond_6

    .line 173
    const-string v3, "VBRI data size mismatch: "

    .line 175
    invoke-static {v3, v0, v1, v6}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 182
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    move-result-object v0

    .line 186
    invoke-static {v7, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 189
    :cond_6
    cmp-long v0, v4, v14

    .line 191
    if-eqz v0, :cond_7

    .line 193
    const-string v0, "VBRI bytes and ToC mismatch (using max): "

    .line 195
    invoke-static {v0, v4, v5, v6}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {v0, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 202
    const-string v1, "\nSeeking will be inaccurate."

    .line 204
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    move-result-object v0

    .line 211
    invoke-static {v7, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 214
    invoke-static {v4, v5, v14, v15}, Ljava/lang/Math;->max(JJ)J

    .line 217
    move-result-wide v4

    .line 218
    :cond_7
    move-wide v14, v4

    .line 219
    new-instance v7, Landroidx/media3/extractor/mp3/j;

    .line 221
    iget v0, v2, Landroidx/media3/extractor/o0$a;->f:I

    .line 223
    move/from16 v16, v0

    .line 225
    move-object/from16 v8, v18

    .line 227
    move-object/from16 v9, v19

    .line 229
    invoke-direct/range {v7 .. v16}, Landroidx/media3/extractor/mp3/j;-><init>([J[JJJJI)V

    .line 232
    return-object v7
.end method


# virtual methods
.method public a(J)J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/j;->a:[J

    .line 3
    iget-object v1, p0, Landroidx/media3/extractor/mp3/j;->b:[J

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v1, p1, p2, v2, v2}, Landroidx/media3/common/util/r1;->n([JJZZ)I

    .line 9
    move-result p1

    .line 10
    aget-wide p1, v0, p1

    .line 12
    return-wide p1
.end method

.method public b(J)Landroidx/media3/extractor/s0$a;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/j;->a:[J

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, p1, p2, v1, v1}, Landroidx/media3/common/util/r1;->n([JJZZ)I

    .line 7
    move-result v0

    .line 8
    new-instance v2, Landroidx/media3/extractor/t0;

    .line 10
    iget-object v3, p0, Landroidx/media3/extractor/mp3/j;->a:[J

    .line 12
    aget-wide v4, v3, v0

    .line 14
    iget-object v6, p0, Landroidx/media3/extractor/mp3/j;->b:[J

    .line 16
    aget-wide v7, v6, v0

    .line 18
    invoke-direct {v2, v4, v5, v7, v8}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 21
    cmp-long p1, v4, p1

    .line 23
    if-gez p1, :cond_1

    .line 25
    array-length p1, v3

    .line 26
    sub-int/2addr p1, v1

    .line 27
    if-ne v0, p1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance p1, Landroidx/media3/extractor/t0;

    .line 32
    add-int/2addr v0, v1

    .line 33
    aget-wide v4, v3, v0

    .line 35
    aget-wide v0, v6, v0

    .line 37
    invoke-direct {p1, v4, v5, v0, v1}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 40
    new-instance p2, Landroidx/media3/extractor/s0$a;

    .line 42
    invoke-direct {p2, v2, p1}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 45
    return-object p2

    .line 46
    :cond_1
    :goto_0
    new-instance p1, Landroidx/media3/extractor/s0$a;

    .line 48
    invoke-direct {p1, v2, v2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 51
    return-object p1
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/j;->d:J

    .line 3
    return-wide v0
.end method

.method public h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/j;->e:J

    .line 3
    return-wide v0
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp3/j;->f:I

    .line 3
    return v0
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/j;->c:J

    .line 3
    return-wide v0
.end method

.class final Lcom/google/common/hash/l;
.super Lcom/google/common/hash/e;
.source "FarmHashFingerprint64.java"


# annotations
.annotation runtime Lcom/google/common/hash/k;
.end annotation


# static fields
.field static final a:Lcom/google/common/hash/q;

.field private static final b:J = -0x3c5a37a36834ced9L

.field private static final c:J = -0x4b6d499041670d8dL

.field private static final d:J = -0x651e95c4d06fbfb1L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/hash/l;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/google/common/hash/l;->a:Lcom/google/common/hash/q;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static l([BII)J
    .locals 1
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "bytes",
            "offset",
            "length"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    if-gt p2, v0, :cond_1

    .line 5
    const/16 v0, 0x10

    .line 7
    if-gt p2, v0, :cond_0

    .line 9
    invoke-static {p0, p1, p2}, Lcom/google/common/hash/l;->m([BII)J

    .line 12
    move-result-wide p0

    .line 13
    return-wide p0

    .line 14
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/google/common/hash/l;->o([BII)J

    .line 17
    move-result-wide p0

    .line 18
    return-wide p0

    .line 19
    :cond_1
    const/16 v0, 0x40

    .line 21
    if-gt p2, v0, :cond_2

    .line 23
    invoke-static {p0, p1, p2}, Lcom/google/common/hash/l;->p([BII)J

    .line 26
    move-result-wide p0

    .line 27
    return-wide p0

    .line 28
    :cond_2
    invoke-static {p0, p1, p2}, Lcom/google/common/hash/l;->q([BII)J

    .line 31
    move-result-wide p0

    .line 32
    return-wide p0
.end method

.method private static m([BII)J
    .locals 12
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "bytes",
            "offset",
            "length"
        }
    .end annotation

    .prologue
    .line 1
    const-wide v0, -0x651e95c4d06fbfb1L    # -3.35749372464804E-179

    .line 6
    const/16 v2, 0x8

    .line 8
    if-lt p2, v2, :cond_0

    .line 10
    int-to-long v3, p2

    .line 11
    const-wide/16 v5, 0x2

    .line 13
    mul-long/2addr v3, v5

    .line 14
    add-long v9, v3, v0

    .line 16
    invoke-static {p0, p1}, Lcom/google/common/hash/y;->b([BI)J

    .line 19
    move-result-wide v3

    .line 20
    add-long/2addr v3, v0

    .line 21
    add-int/2addr p1, p2

    .line 22
    sub-int/2addr p1, v2

    .line 23
    invoke-static {p0, p1}, Lcom/google/common/hash/y;->b([BI)J

    .line 26
    move-result-wide p0

    .line 27
    const/16 p2, 0x25

    .line 29
    invoke-static {p0, p1, p2}, Ljava/lang/Long;->rotateRight(JI)J

    .line 32
    move-result-wide v0

    .line 33
    mul-long/2addr v0, v9

    .line 34
    add-long v5, v0, v3

    .line 36
    const/16 p2, 0x19

    .line 38
    invoke-static {v3, v4, p2}, Ljava/lang/Long;->rotateRight(JI)J

    .line 41
    move-result-wide v0

    .line 42
    add-long/2addr v0, p0

    .line 43
    mul-long v7, v0, v9

    .line 45
    invoke-static/range {v5 .. v10}, Lcom/google/common/hash/l;->n(JJJ)J

    .line 48
    move-result-wide p0

    .line 49
    return-wide p0

    .line 50
    :cond_0
    const/4 v3, 0x4

    .line 51
    if-lt p2, v3, :cond_1

    .line 53
    mul-int/lit8 v2, p2, 0x2

    .line 55
    int-to-long v4, v2

    .line 56
    add-long v10, v4, v0

    .line 58
    invoke-static {p0, p1}, Lcom/google/common/hash/y;->a([BI)I

    .line 61
    move-result v0

    .line 62
    int-to-long v0, v0

    .line 63
    const-wide v4, 0xffffffffL

    .line 68
    and-long/2addr v0, v4

    .line 69
    int-to-long v6, p2

    .line 70
    const/4 v2, 0x3

    .line 71
    shl-long/2addr v0, v2

    .line 72
    add-long/2addr v6, v0

    .line 73
    add-int/2addr p1, p2

    .line 74
    sub-int/2addr p1, v3

    .line 75
    invoke-static {p0, p1}, Lcom/google/common/hash/y;->a([BI)I

    .line 78
    move-result p0

    .line 79
    int-to-long p0, p0

    .line 80
    and-long v8, p0, v4

    .line 82
    invoke-static/range {v6 .. v11}, Lcom/google/common/hash/l;->n(JJJ)J

    .line 85
    move-result-wide p0

    .line 86
    return-wide p0

    .line 87
    :cond_1
    if-lez p2, :cond_2

    .line 89
    aget-byte v3, p0, p1

    .line 91
    shr-int/lit8 v4, p2, 0x1

    .line 93
    add-int/2addr v4, p1

    .line 94
    aget-byte v4, p0, v4

    .line 96
    add-int/lit8 v5, p2, -0x1

    .line 98
    add-int/2addr v5, p1

    .line 99
    aget-byte p0, p0, v5

    .line 101
    and-int/lit16 p1, v3, 0xff

    .line 103
    and-int/lit16 v3, v4, 0xff

    .line 105
    shl-int/lit8 v2, v3, 0x8

    .line 107
    add-int/2addr p1, v2

    .line 108
    and-int/lit16 p0, p0, 0xff

    .line 110
    shl-int/lit8 p0, p0, 0x2

    .line 112
    add-int/2addr p2, p0

    .line 113
    int-to-long p0, p1

    .line 114
    mul-long/2addr p0, v0

    .line 115
    int-to-long v2, p2

    .line 116
    const-wide v4, -0x3c5a37a36834ced9L    # -7.848031385787155E17

    .line 121
    mul-long/2addr v2, v4

    .line 122
    xor-long/2addr p0, v2

    .line 123
    invoke-static {p0, p1}, Lcom/google/common/hash/l;->r(J)J

    .line 126
    move-result-wide p0

    .line 127
    mul-long/2addr p0, v0

    .line 128
    return-wide p0

    .line 129
    :cond_2
    return-wide v0
.end method

.method private static n(JJJ)J
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "u",
            "v",
            "mul"
        }
    .end annotation

    .prologue
    .line 1
    xor-long/2addr p0, p2

    .line 2
    mul-long/2addr p0, p4

    .line 3
    const/16 v0, 0x2f

    .line 5
    ushr-long v1, p0, v0

    .line 7
    xor-long/2addr p0, v1

    .line 8
    xor-long/2addr p0, p2

    .line 9
    mul-long/2addr p0, p4

    .line 10
    ushr-long p2, p0, v0

    .line 12
    xor-long/2addr p0, p2

    .line 13
    mul-long/2addr p0, p4

    .line 14
    return-wide p0
.end method

.method private static o([BII)J
    .locals 16
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "bytes",
            "offset",
            "length"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    int-to-long v2, v1

    .line 6
    const-wide/16 v4, 0x2

    .line 8
    mul-long/2addr v2, v4

    .line 9
    const-wide v4, -0x651e95c4d06fbfb1L    # -3.35749372464804E-179

    .line 14
    add-long v10, v2, v4

    .line 16
    invoke-static/range {p0 .. p1}, Lcom/google/common/hash/y;->b([BI)J

    .line 19
    move-result-wide v2

    .line 20
    const-wide v6, -0x4b6d499041670d8dL    # -1.9079014105469082E-55

    .line 25
    mul-long/2addr v2, v6

    .line 26
    add-int/lit8 v6, p1, 0x8

    .line 28
    invoke-static {v0, v6}, Lcom/google/common/hash/y;->b([BI)J

    .line 31
    move-result-wide v6

    .line 32
    add-int v1, p1, v1

    .line 34
    add-int/lit8 v8, v1, -0x8

    .line 36
    invoke-static {v0, v8}, Lcom/google/common/hash/y;->b([BI)J

    .line 39
    move-result-wide v8

    .line 40
    mul-long/2addr v8, v10

    .line 41
    add-int/lit8 v1, v1, -0x10

    .line 43
    invoke-static {v0, v1}, Lcom/google/common/hash/y;->b([BI)J

    .line 46
    move-result-wide v0

    .line 47
    mul-long/2addr v0, v4

    .line 48
    add-long v12, v2, v6

    .line 50
    const/16 v14, 0x2b

    .line 52
    invoke-static {v12, v13, v14}, Ljava/lang/Long;->rotateRight(JI)J

    .line 55
    move-result-wide v12

    .line 56
    const/16 v14, 0x1e

    .line 58
    invoke-static {v8, v9, v14}, Ljava/lang/Long;->rotateRight(JI)J

    .line 61
    move-result-wide v14

    .line 62
    add-long/2addr v14, v12

    .line 63
    add-long/2addr v14, v0

    .line 64
    add-long/2addr v6, v4

    .line 65
    const/16 v0, 0x12

    .line 67
    invoke-static {v6, v7, v0}, Ljava/lang/Long;->rotateRight(JI)J

    .line 70
    move-result-wide v0

    .line 71
    add-long/2addr v0, v2

    .line 72
    add-long/2addr v8, v0

    .line 73
    move-wide v6, v14

    .line 74
    invoke-static/range {v6 .. v11}, Lcom/google/common/hash/l;->n(JJJ)J

    .line 77
    move-result-wide v0

    .line 78
    return-wide v0
.end method

.method private static p([BII)J
    .locals 20
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "bytes",
            "offset",
            "length"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    int-to-long v2, v1

    .line 6
    const-wide/16 v4, 0x2

    .line 8
    mul-long/2addr v2, v4

    .line 9
    const-wide v4, -0x651e95c4d06fbfb1L    # -3.35749372464804E-179

    .line 14
    add-long v10, v2, v4

    .line 16
    invoke-static/range {p0 .. p1}, Lcom/google/common/hash/y;->b([BI)J

    .line 19
    move-result-wide v2

    .line 20
    mul-long/2addr v2, v4

    .line 21
    add-int/lit8 v6, p1, 0x8

    .line 23
    invoke-static {v0, v6}, Lcom/google/common/hash/y;->b([BI)J

    .line 26
    move-result-wide v6

    .line 27
    add-int v1, p1, v1

    .line 29
    add-int/lit8 v8, v1, -0x8

    .line 31
    invoke-static {v0, v8}, Lcom/google/common/hash/y;->b([BI)J

    .line 34
    move-result-wide v8

    .line 35
    mul-long/2addr v8, v10

    .line 36
    add-int/lit8 v12, v1, -0x10

    .line 38
    invoke-static {v0, v12}, Lcom/google/common/hash/y;->b([BI)J

    .line 41
    move-result-wide v12

    .line 42
    mul-long/2addr v12, v4

    .line 43
    add-long v14, v2, v6

    .line 45
    move-wide/from16 v16, v4

    .line 47
    const/16 v4, 0x2b

    .line 49
    invoke-static {v14, v15, v4}, Ljava/lang/Long;->rotateRight(JI)J

    .line 52
    move-result-wide v14

    .line 53
    const/16 v5, 0x1e

    .line 55
    invoke-static {v8, v9, v5}, Ljava/lang/Long;->rotateRight(JI)J

    .line 58
    move-result-wide v18

    .line 59
    add-long v18, v18, v14

    .line 61
    add-long v18, v18, v12

    .line 63
    add-long v6, v6, v16

    .line 65
    const/16 v12, 0x12

    .line 67
    invoke-static {v6, v7, v12}, Ljava/lang/Long;->rotateRight(JI)J

    .line 70
    move-result-wide v6

    .line 71
    add-long/2addr v6, v2

    .line 72
    add-long/2addr v8, v6

    .line 73
    move-wide/from16 v6, v18

    .line 75
    invoke-static/range {v6 .. v11}, Lcom/google/common/hash/l;->n(JJJ)J

    .line 78
    move-result-wide v8

    .line 79
    add-int/lit8 v13, p1, 0x10

    .line 81
    invoke-static {v0, v13}, Lcom/google/common/hash/y;->b([BI)J

    .line 84
    move-result-wide v13

    .line 85
    mul-long/2addr v13, v10

    .line 86
    add-int/lit8 v15, p1, 0x18

    .line 88
    invoke-static {v0, v15}, Lcom/google/common/hash/y;->b([BI)J

    .line 91
    move-result-wide v15

    .line 92
    add-int/lit8 v12, v1, -0x20

    .line 94
    invoke-static {v0, v12}, Lcom/google/common/hash/y;->b([BI)J

    .line 97
    move-result-wide v17

    .line 98
    add-long v18, v6, v17

    .line 100
    mul-long v6, v18, v10

    .line 102
    add-int/lit8 v1, v1, -0x18

    .line 104
    invoke-static {v0, v1}, Lcom/google/common/hash/y;->b([BI)J

    .line 107
    move-result-wide v0

    .line 108
    add-long/2addr v8, v0

    .line 109
    mul-long/2addr v8, v10

    .line 110
    add-long v0, v13, v15

    .line 112
    invoke-static {v0, v1, v4}, Ljava/lang/Long;->rotateRight(JI)J

    .line 115
    move-result-wide v0

    .line 116
    invoke-static {v6, v7, v5}, Ljava/lang/Long;->rotateRight(JI)J

    .line 119
    move-result-wide v4

    .line 120
    add-long/2addr v4, v0

    .line 121
    add-long/2addr v4, v8

    .line 122
    add-long v0, v15, v2

    .line 124
    const/16 v2, 0x12

    .line 126
    invoke-static {v0, v1, v2}, Ljava/lang/Long;->rotateRight(JI)J

    .line 129
    move-result-wide v0

    .line 130
    add-long/2addr v0, v13

    .line 131
    add-long v8, v0, v6

    .line 133
    move-wide v6, v4

    .line 134
    invoke-static/range {v6 .. v11}, Lcom/google/common/hash/l;->n(JJJ)J

    .line 137
    move-result-wide v0

    .line 138
    return-wide v0
.end method

.method private static q([BII)J
    .locals 32
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "bytes",
            "offset",
            "length"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/16 v1, 0x51

    .line 5
    int-to-long v1, v1

    .line 6
    const-wide v7, -0x4b6d499041670d8dL    # -1.9079014105469082E-55

    .line 11
    mul-long v3, v1, v7

    .line 13
    const-wide/16 v5, 0x71

    .line 15
    add-long/2addr v3, v5

    .line 16
    const-wide v9, -0x651e95c4d06fbfb1L    # -3.35749372464804E-179

    .line 21
    mul-long v11, v3, v9

    .line 23
    add-long/2addr v11, v5

    .line 24
    invoke-static {v11, v12}, Lcom/google/common/hash/l;->r(J)J

    .line 27
    move-result-wide v5

    .line 28
    mul-long/2addr v5, v9

    .line 29
    const/4 v11, 0x2

    .line 30
    move-wide v12, v5

    .line 31
    new-array v6, v11, [J

    .line 33
    new-array v11, v11, [J

    .line 35
    mul-long/2addr v1, v9

    .line 36
    invoke-static/range {p0 .. p1}, Lcom/google/common/hash/y;->b([BI)J

    .line 39
    move-result-wide v9

    .line 40
    add-long/2addr v1, v9

    .line 41
    const/4 v9, 0x1

    .line 42
    add-int/lit8 v5, p2, -0x1

    .line 44
    const/16 v10, 0x40

    .line 46
    const/16 v14, 0x40

    .line 48
    move/from16 v15, p1

    .line 50
    invoke-static {v5, v10, v14, v15}, Landroidx/datastore/preferences/protobuf/n2;->a(IIII)I

    .line 53
    move-result v10

    .line 54
    and-int/lit8 v5, v5, 0x3f

    .line 56
    add-int v16, v10, v5

    .line 58
    add-int/lit8 v17, v16, -0x3f

    .line 60
    move-wide/from16 v18, v12

    .line 62
    move-wide v12, v3

    .line 63
    move-wide v2, v1

    .line 64
    move v1, v15

    .line 65
    :goto_0
    add-long/2addr v2, v12

    .line 66
    const/4 v15, 0x0

    .line 67
    aget-wide v20, v6, v15

    .line 69
    add-long v2, v2, v20

    .line 71
    add-int/lit8 v4, v1, 0x8

    .line 73
    invoke-static {v0, v4}, Lcom/google/common/hash/y;->b([BI)J

    .line 76
    move-result-wide v20

    .line 77
    add-long v2, v2, v20

    .line 79
    const/16 v4, 0x25

    .line 81
    invoke-static {v2, v3, v4}, Ljava/lang/Long;->rotateRight(JI)J

    .line 84
    move-result-wide v2

    .line 85
    mul-long/2addr v2, v7

    .line 86
    aget-wide v20, v6, v9

    .line 88
    add-long v12, v12, v20

    .line 90
    add-int/lit8 v4, v1, 0x30

    .line 92
    invoke-static {v0, v4}, Lcom/google/common/hash/y;->b([BI)J

    .line 95
    move-result-wide v20

    .line 96
    add-long v12, v12, v20

    .line 98
    const/16 v4, 0x2a

    .line 100
    invoke-static {v12, v13, v4}, Ljava/lang/Long;->rotateRight(JI)J

    .line 103
    move-result-wide v12

    .line 104
    mul-long/2addr v12, v7

    .line 105
    aget-wide v20, v11, v9

    .line 107
    xor-long v20, v2, v20

    .line 109
    aget-wide v2, v6, v15

    .line 111
    add-int/lit8 v4, v1, 0x28

    .line 113
    invoke-static {v0, v4}, Lcom/google/common/hash/y;->b([BI)J

    .line 116
    move-result-wide v22

    .line 117
    add-long v2, v2, v22

    .line 119
    add-long/2addr v12, v2

    .line 120
    aget-wide v2, v11, v15

    .line 122
    add-long v2, v18, v2

    .line 124
    const/16 v4, 0x21

    .line 126
    invoke-static {v2, v3, v4}, Ljava/lang/Long;->rotateRight(JI)J

    .line 129
    move-result-wide v2

    .line 130
    mul-long v18, v2, v7

    .line 132
    aget-wide v2, v6, v9

    .line 134
    mul-long/2addr v2, v7

    .line 135
    aget-wide v22, v11, v15

    .line 137
    add-long v22, v20, v22

    .line 139
    move-wide/from16 v24, v7

    .line 141
    move/from16 p2, v14

    .line 143
    const/16 v8, 0x25

    .line 145
    move v14, v4

    .line 146
    move v7, v5

    .line 147
    move-wide/from16 v4, v22

    .line 149
    move/from16 v22, v9

    .line 151
    const/16 v9, 0x2a

    .line 153
    invoke-static/range {v0 .. v6}, Lcom/google/common/hash/l;->s([BIJJ[J)V

    .line 156
    move/from16 v26, v1

    .line 158
    move-object/from16 v23, v6

    .line 160
    add-int/lit8 v1, v26, 0x20

    .line 162
    aget-wide v2, v11, v22

    .line 164
    add-long v2, v18, v2

    .line 166
    add-int/lit8 v4, v26, 0x10

    .line 168
    invoke-static {v0, v4}, Lcom/google/common/hash/y;->b([BI)J

    .line 171
    move-result-wide v4

    .line 172
    add-long/2addr v4, v12

    .line 173
    move-object v6, v11

    .line 174
    invoke-static/range {v0 .. v6}, Lcom/google/common/hash/l;->s([BIJJ[J)V

    .line 177
    add-int/lit8 v1, v26, 0x40

    .line 179
    if-ne v1, v10, :cond_0

    .line 181
    const-wide/16 v1, 0xff

    .line 183
    and-long v1, v20, v1

    .line 185
    shl-long v1, v1, v22

    .line 187
    add-long v30, v1, v24

    .line 189
    aget-wide v1, v11, v15

    .line 191
    int-to-long v3, v7

    .line 192
    add-long/2addr v1, v3

    .line 193
    aput-wide v1, v11, v15

    .line 195
    aget-wide v3, v23, v15

    .line 197
    add-long/2addr v3, v1

    .line 198
    aput-wide v3, v23, v15

    .line 200
    aget-wide v1, v11, v15

    .line 202
    add-long/2addr v1, v3

    .line 203
    aput-wide v1, v11, v15

    .line 205
    add-long v18, v18, v12

    .line 207
    aget-wide v1, v23, v15

    .line 209
    add-long v18, v18, v1

    .line 211
    add-int/lit8 v1, v16, -0x37

    .line 213
    invoke-static {v0, v1}, Lcom/google/common/hash/y;->b([BI)J

    .line 216
    move-result-wide v1

    .line 217
    add-long v1, v18, v1

    .line 219
    invoke-static {v1, v2, v8}, Ljava/lang/Long;->rotateRight(JI)J

    .line 222
    move-result-wide v1

    .line 223
    mul-long v1, v1, v30

    .line 225
    aget-wide v3, v23, v22

    .line 227
    add-long/2addr v12, v3

    .line 228
    add-int/lit8 v3, v16, -0xf

    .line 230
    invoke-static {v0, v3}, Lcom/google/common/hash/y;->b([BI)J

    .line 233
    move-result-wide v3

    .line 234
    add-long/2addr v12, v3

    .line 235
    invoke-static {v12, v13, v9}, Ljava/lang/Long;->rotateRight(JI)J

    .line 238
    move-result-wide v3

    .line 239
    mul-long v3, v3, v30

    .line 241
    aget-wide v5, v11, v22

    .line 243
    const-wide/16 v7, 0x9

    .line 245
    mul-long/2addr v5, v7

    .line 246
    xor-long v9, v1, v5

    .line 248
    aget-wide v1, v23, v15

    .line 250
    mul-long/2addr v1, v7

    .line 251
    add-int/lit8 v5, v16, -0x17

    .line 253
    invoke-static {v0, v5}, Lcom/google/common/hash/y;->b([BI)J

    .line 256
    move-result-wide v5

    .line 257
    add-long/2addr v1, v5

    .line 258
    add-long v7, v1, v3

    .line 260
    aget-wide v1, v11, v15

    .line 262
    add-long v1, v20, v1

    .line 264
    invoke-static {v1, v2, v14}, Ljava/lang/Long;->rotateRight(JI)J

    .line 267
    move-result-wide v1

    .line 268
    mul-long v12, v1, v30

    .line 270
    aget-wide v1, v23, v22

    .line 272
    mul-long v2, v1, v30

    .line 274
    aget-wide v4, v11, v15

    .line 276
    add-long/2addr v4, v9

    .line 277
    move/from16 v1, v17

    .line 279
    move-object/from16 v6, v23

    .line 281
    invoke-static/range {v0 .. v6}, Lcom/google/common/hash/l;->s([BIJJ[J)V

    .line 284
    add-int/lit8 v1, v16, -0x1f

    .line 286
    aget-wide v2, v11, v22

    .line 288
    add-long/2addr v2, v12

    .line 289
    add-int/lit8 v4, v16, -0x2f

    .line 291
    invoke-static {v0, v4}, Lcom/google/common/hash/y;->b([BI)J

    .line 294
    move-result-wide v4

    .line 295
    add-long/2addr v4, v7

    .line 296
    move-object v6, v11

    .line 297
    invoke-static/range {v0 .. v6}, Lcom/google/common/hash/l;->s([BIJJ[J)V

    .line 300
    aget-wide v26, v23, v15

    .line 302
    aget-wide v28, v6, v15

    .line 304
    invoke-static/range {v26 .. v31}, Lcom/google/common/hash/l;->n(JJJ)J

    .line 307
    move-result-wide v0

    .line 308
    invoke-static {v7, v8}, Lcom/google/common/hash/l;->r(J)J

    .line 311
    move-result-wide v2

    .line 312
    const-wide v4, -0x3c5a37a36834ced9L    # -7.848031385787155E17

    .line 317
    mul-long/2addr v2, v4

    .line 318
    add-long/2addr v2, v0

    .line 319
    add-long/2addr v2, v9

    .line 320
    aget-wide v26, v23, v22

    .line 322
    aget-wide v28, v6, v22

    .line 324
    invoke-static/range {v26 .. v31}, Lcom/google/common/hash/l;->n(JJJ)J

    .line 327
    move-result-wide v0

    .line 328
    add-long v28, v0, v12

    .line 330
    move-wide/from16 v26, v2

    .line 332
    invoke-static/range {v26 .. v31}, Lcom/google/common/hash/l;->n(JJJ)J

    .line 335
    move-result-wide v0

    .line 336
    return-wide v0

    .line 337
    :cond_0
    move-object/from16 v0, p0

    .line 339
    move/from16 v14, p2

    .line 341
    move v5, v7

    .line 342
    move-wide/from16 v2, v18

    .line 344
    move-wide/from16 v18, v20

    .line 346
    move/from16 v9, v22

    .line 348
    move-object/from16 v6, v23

    .line 350
    move-wide/from16 v7, v24

    .line 352
    goto/16 :goto_0
.end method

.method private static r(J)J
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "val"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x2f

    .line 3
    ushr-long v0, p0, v0

    .line 5
    xor-long/2addr p0, v0

    .line 6
    return-wide p0
.end method

.method private static s([BIJJ[J)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "bytes",
            "offset",
            "seedA",
            "seedB",
            "output"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/common/hash/y;->b([BI)J

    .line 4
    move-result-wide v0

    .line 5
    add-int/lit8 v2, p1, 0x8

    .line 7
    invoke-static {p0, v2}, Lcom/google/common/hash/y;->b([BI)J

    .line 10
    move-result-wide v2

    .line 11
    add-int/lit8 v4, p1, 0x10

    .line 13
    invoke-static {p0, v4}, Lcom/google/common/hash/y;->b([BI)J

    .line 16
    move-result-wide v4

    .line 17
    add-int/lit8 p1, p1, 0x18

    .line 19
    invoke-static {p0, p1}, Lcom/google/common/hash/y;->b([BI)J

    .line 22
    move-result-wide p0

    .line 23
    add-long/2addr p2, v0

    .line 24
    add-long/2addr p4, p2

    .line 25
    add-long/2addr p4, p0

    .line 26
    const/16 v0, 0x15

    .line 28
    invoke-static {p4, p5, v0}, Ljava/lang/Long;->rotateRight(JI)J

    .line 31
    move-result-wide p4

    .line 32
    add-long/2addr v2, p2

    .line 33
    add-long/2addr v2, v4

    .line 34
    const/16 v0, 0x2c

    .line 36
    invoke-static {v2, v3, v0}, Ljava/lang/Long;->rotateRight(JI)J

    .line 39
    move-result-wide v0

    .line 40
    add-long/2addr v0, p4

    .line 41
    const/4 p4, 0x0

    .line 42
    add-long/2addr v2, p0

    .line 43
    aput-wide v2, p6, p4

    .line 45
    const/4 p0, 0x1

    .line 46
    add-long/2addr v0, p2

    .line 47
    aput-wide v0, p6, p0

    .line 49
    return-void
.end method


# virtual methods
.method public h()I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x40

    .line 3
    return v0
.end method

.method public k([BII)Lcom/google/common/hash/p;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "input",
            "off",
            "len"
        }
    .end annotation

    .prologue
    .line 1
    add-int v0, p2, p3

    .line 3
    array-length v1, p1

    .line 4
    invoke-static {p2, v0, v1}, Lcom/google/common/base/j0;->f0(III)V

    .line 7
    invoke-static {p1, p2, p3}, Lcom/google/common/hash/l;->l([BII)J

    .line 10
    move-result-wide p1

    .line 11
    invoke-static {p1, p2}, Lcom/google/common/hash/p;->j(J)Lcom/google/common/hash/p;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "Hashing.farmHashFingerprint64()"

    .line 3
    return-object v0
.end method

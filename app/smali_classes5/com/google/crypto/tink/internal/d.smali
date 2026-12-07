.class public final Lcom/google/crypto/tink/internal/d;
.super Ljava/lang/Object;
.source "Curve25519.java"


# annotations
.annotation build Lu5/a;
.end annotation


# static fields
.field static final a:[[B


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    new-array v1, v0, [B

    .line 5
    fill-array-data v1, :array_0

    .line 8
    new-array v2, v0, [B

    .line 10
    fill-array-data v2, :array_1

    .line 13
    new-array v3, v0, [B

    .line 15
    fill-array-data v3, :array_2

    .line 18
    new-array v4, v0, [B

    .line 20
    fill-array-data v4, :array_3

    .line 23
    new-array v5, v0, [B

    .line 25
    fill-array-data v5, :array_4

    .line 28
    new-array v6, v0, [B

    .line 30
    fill-array-data v6, :array_5

    .line 33
    new-array v7, v0, [B

    .line 35
    fill-array-data v7, :array_6

    .line 38
    filled-new-array/range {v1 .. v7}, [[B

    .line 41
    move-result-object v0

    .line 42
    sput-object v0, Lcom/google/crypto/tink/internal/d;->a:[[B

    .line 44
    return-void

    .line 5
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data

    .line 10
    :array_1
    .array-data 1
        0x1t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data

    .line 15
    :array_2
    .array-data 1
        -0x20t
        -0x15t
        0x7at
        0x7ct
        0x3bt
        0x41t
        -0x48t
        -0x52t
        0x16t
        0x56t
        -0x1dt
        -0x6t
        -0xft
        -0x61t
        -0x3ct
        0x6at
        -0x26t
        0x9t
        -0x73t
        -0x15t
        -0x64t
        0x32t
        -0x4ft
        -0x3t
        -0x7at
        0x62t
        0x5t
        0x16t
        0x5ft
        0x49t
        -0x48t
        0x0t
    .end array-data

    .line 20
    :array_3
    .array-data 1
        0x5ft
        -0x64t
        -0x6bt
        -0x44t
        -0x5dt
        0x50t
        -0x74t
        0x24t
        -0x4ft
        -0x30t
        -0x4ft
        0x55t
        -0x64t
        -0x7dt
        -0x11t
        0x5bt
        0x4t
        0x44t
        0x5ct
        -0x3ct
        0x58t
        0x1ct
        -0x72t
        -0x7at
        -0x28t
        0x22t
        0x4et
        -0x23t
        -0x30t
        -0x61t
        0x11t
        0x57t
    .end array-data

    .line 25
    :array_4
    .array-data 1
        -0x14t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        0x7ft
    .end array-data

    .line 30
    :array_5
    .array-data 1
        -0x13t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        0x7ft
    .end array-data

    .line 35
    :array_6
    .array-data 1
        -0x12t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        -0x1t
        0x7ft
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a([J[JI)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "a",
            "b",
            "icopy"
        }
    .end annotation

    .prologue
    .line 1
    neg-int p2, p2

    .line 2
    const/4 v0, 0x0

    .line 3
    :goto_0
    const/16 v1, 0xa

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    aget-wide v1, p0, v0

    .line 9
    long-to-int v3, v1

    .line 10
    aget-wide v4, p1, v0

    .line 12
    long-to-int v4, v4

    .line 13
    xor-int/2addr v3, v4

    .line 14
    and-int/2addr v3, p2

    .line 15
    long-to-int v1, v1

    .line 16
    xor-int/2addr v1, v3

    .line 17
    int-to-long v1, v1

    .line 18
    aput-wide v1, p0, v0

    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public static b([J[B[B)V
    .locals 17
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "resultx",
            "n",
            "qBytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static/range {p2 .. p2}, Lcom/google/crypto/tink/internal/d;->f([B)[B

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Lcom/google/crypto/tink/internal/i;->c([B)[J

    .line 10
    move-result-object v10

    .line 11
    const/16 v1, 0x13

    .line 13
    new-array v2, v1, [J

    .line 15
    new-array v3, v1, [J

    .line 17
    const/4 v11, 0x0

    .line 18
    const-wide/16 v4, 0x1

    .line 20
    aput-wide v4, v3, v11

    .line 22
    new-array v6, v1, [J

    .line 24
    aput-wide v4, v6, v11

    .line 26
    new-array v7, v1, [J

    .line 28
    new-array v8, v1, [J

    .line 30
    new-array v9, v1, [J

    .line 32
    aput-wide v4, v9, v11

    .line 34
    new-array v12, v1, [J

    .line 36
    new-array v1, v1, [J

    .line 38
    aput-wide v4, v1, v11

    .line 40
    const/16 v13, 0xa

    .line 42
    invoke-static {v10, v11, v2, v11, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 45
    move v14, v11

    .line 46
    :goto_0
    const/16 v4, 0x20

    .line 48
    if-ge v14, v4, :cond_1

    .line 50
    rsub-int/lit8 v4, v14, 0x1f

    .line 52
    aget-byte v4, p1, v4

    .line 54
    and-int/lit16 v15, v4, 0xff

    .line 56
    move-object v4, v8

    .line 57
    move-object v5, v9

    .line 58
    move-object v8, v2

    .line 59
    move-object v9, v3

    .line 60
    move-object v2, v12

    .line 61
    move-object v3, v1

    .line 62
    move v1, v11

    .line 63
    :goto_1
    const/16 v12, 0x8

    .line 65
    if-ge v1, v12, :cond_0

    .line 67
    rsub-int/lit8 v12, v1, 0x7

    .line 69
    shr-int v12, v15, v12

    .line 71
    and-int/lit8 v12, v12, 0x1

    .line 73
    invoke-static {v6, v8, v12}, Lcom/google/crypto/tink/internal/d;->e([J[JI)V

    .line 76
    invoke-static {v7, v9, v12}, Lcom/google/crypto/tink/internal/d;->e([J[JI)V

    .line 79
    invoke-static/range {v2 .. v10}, Lcom/google/crypto/tink/internal/d;->d([J[J[J[J[J[J[J[J[J)V

    .line 82
    invoke-static {v2, v4, v12}, Lcom/google/crypto/tink/internal/d;->e([J[JI)V

    .line 85
    invoke-static {v3, v5, v12}, Lcom/google/crypto/tink/internal/d;->e([J[JI)V

    .line 88
    add-int/lit8 v1, v1, 0x1

    .line 90
    move-object/from16 v16, v6

    .line 92
    move-object v6, v2

    .line 93
    move-object/from16 v2, v16

    .line 95
    move-object/from16 v16, v7

    .line 97
    move-object v7, v3

    .line 98
    move-object/from16 v3, v16

    .line 100
    move-object/from16 v16, v8

    .line 102
    move-object v8, v4

    .line 103
    move-object/from16 v4, v16

    .line 105
    move-object/from16 v16, v9

    .line 107
    move-object v9, v5

    .line 108
    move-object/from16 v5, v16

    .line 110
    goto :goto_1

    .line 111
    :cond_0
    add-int/lit8 v14, v14, 0x1

    .line 113
    move-object v12, v2

    .line 114
    move-object v1, v3

    .line 115
    move-object v2, v8

    .line 116
    move-object v3, v9

    .line 117
    move-object v8, v4

    .line 118
    move-object v9, v5

    .line 119
    goto :goto_0

    .line 120
    :cond_1
    new-array v1, v13, [J

    .line 122
    invoke-static {v1, v7}, Lcom/google/crypto/tink/internal/i;->e([J[J)V

    .line 125
    invoke-static {v0, v6, v1}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 128
    invoke-static {v10, v0, v2, v3}, Lcom/google/crypto/tink/internal/d;->c([J[J[J[J)Z

    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_2

    .line 134
    return-void

    .line 135
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 137
    new-instance v1, Ljava/lang/StringBuilder;

    .line 139
    const-string v2, "Arithmetic error in curve multiplication with the public key: "

    .line 141
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    invoke-static/range {p2 .. p2}, Lcom/google/crypto/tink/subtle/x;->b([B)Ljava/lang/String;

    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    move-result-object v1

    .line 155
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 158
    throw v0
.end method

.method private static c([J[J[J[J)Z
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "x1",
            "x2",
            "x3",
            "z3"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    new-array v1, v0, [J

    .line 5
    new-array v2, v0, [J

    .line 7
    const/16 v3, 0xb

    .line 9
    new-array v4, v3, [J

    .line 11
    new-array v5, v3, [J

    .line 13
    new-array v3, v3, [J

    .line 15
    invoke-static {v1, p0, p1}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 18
    invoke-static {v2, p0, p1}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 21
    new-array p0, v0, [J

    .line 23
    const/4 p1, 0x0

    .line 24
    const-wide/32 v6, 0x76d06

    .line 27
    aput-wide v6, p0, p1

    .line 29
    invoke-static {v5, v2, p0}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 32
    invoke-static {v5, v5, p3}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 35
    invoke-static {v5, v5, p2}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 38
    invoke-static {v5, v5, v1}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 41
    invoke-static {v5, v5, p2}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 44
    const-wide/16 p0, 0x4

    .line 46
    invoke-static {v4, v5, p0, p1}, Lcom/google/crypto/tink/internal/i;->k([J[JJ)V

    .line 49
    invoke-static {v4}, Lcom/google/crypto/tink/internal/i;->i([J)V

    .line 52
    invoke-static {v5, v1, p3}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 55
    invoke-static {v5, v5, p3}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 58
    invoke-static {v3, v2, p2}, Lcom/google/crypto/tink/internal/i;->f([J[J[J)V

    .line 61
    invoke-static {v5, v5, v3}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 64
    invoke-static {v5, v5}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 67
    invoke-static {v4}, Lcom/google/crypto/tink/internal/i;->a([J)[B

    .line 70
    move-result-object p0

    .line 71
    invoke-static {v5}, Lcom/google/crypto/tink/internal/i;->a([J)[B

    .line 74
    move-result-object p1

    .line 75
    invoke-static {p0, p1}, Ljava/security/MessageDigest;->isEqual([B[B)Z

    .line 78
    move-result p0

    .line 79
    return p0
.end method

.method private static d([J[J[J[J[J[J[J[J[J)V
    .locals 13
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "x2",
            "z2",
            "x3",
            "z3",
            "x",
            "z",
            "xprime",
            "zprime",
            "qmqp"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    move-object/from16 v1, p5

    .line 5
    move-object/from16 v2, p6

    .line 7
    move-object/from16 v3, p7

    .line 9
    const/16 v4, 0xa

    .line 11
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 14
    move-result-object v5

    .line 15
    const/16 v6, 0x13

    .line 17
    new-array v7, v6, [J

    .line 19
    new-array v8, v6, [J

    .line 21
    new-array v9, v6, [J

    .line 23
    new-array v10, v6, [J

    .line 25
    new-array v11, v6, [J

    .line 27
    new-array v12, v6, [J

    .line 29
    new-array v6, v6, [J

    .line 31
    invoke-static {v0, v0, v1}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 34
    invoke-static {v1, v5, v1}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 37
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 40
    move-result-object v5

    .line 41
    invoke-static {v2, v2, v3}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 44
    invoke-static {v3, v5, v3}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 47
    invoke-static {v10, v2, v1}, Lcom/google/crypto/tink/internal/i;->g([J[J[J)V

    .line 50
    invoke-static {v11, v0, v3}, Lcom/google/crypto/tink/internal/i;->g([J[J[J)V

    .line 53
    invoke-static {v10}, Lcom/google/crypto/tink/internal/i;->j([J)V

    .line 56
    invoke-static {v10}, Lcom/google/crypto/tink/internal/i;->i([J)V

    .line 59
    invoke-static {v11}, Lcom/google/crypto/tink/internal/i;->j([J)V

    .line 62
    invoke-static {v11}, Lcom/google/crypto/tink/internal/i;->i([J)V

    .line 65
    const/4 v2, 0x0

    .line 66
    invoke-static {v10, v2, v5, v2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 69
    invoke-static {v10, v10, v11}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 72
    invoke-static {v11, v5, v11}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 75
    invoke-static {v6, v10}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 78
    invoke-static {v12, v11}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 81
    move-object/from16 v3, p8

    .line 83
    invoke-static {v11, v12, v3}, Lcom/google/crypto/tink/internal/i;->g([J[J[J)V

    .line 86
    invoke-static {v11}, Lcom/google/crypto/tink/internal/i;->j([J)V

    .line 89
    invoke-static {v11}, Lcom/google/crypto/tink/internal/i;->i([J)V

    .line 92
    invoke-static {v6, v2, p2, v2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 95
    move-object/from16 p2, p3

    .line 97
    invoke-static {v11, v2, p2, v2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 100
    invoke-static {v8, v0}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 103
    invoke-static {v9, v1}, Lcom/google/crypto/tink/internal/i;->l([J[J)V

    .line 106
    invoke-static {p0, v8, v9}, Lcom/google/crypto/tink/internal/i;->g([J[J[J)V

    .line 109
    invoke-static {p0}, Lcom/google/crypto/tink/internal/i;->j([J)V

    .line 112
    invoke-static {p0}, Lcom/google/crypto/tink/internal/i;->i([J)V

    .line 115
    invoke-static {v9, v8, v9}, Lcom/google/crypto/tink/internal/i;->o([J[J[J)V

    .line 118
    const/16 p0, 0x12

    .line 120
    const-wide/16 v0, 0x0

    .line 122
    invoke-static {v7, v4, p0, v0, v1}, Ljava/util/Arrays;->fill([JIIJ)V

    .line 125
    const-wide/32 v0, 0x1db41

    .line 128
    invoke-static {v7, v9, v0, v1}, Lcom/google/crypto/tink/internal/i;->k([J[JJ)V

    .line 131
    invoke-static {v7}, Lcom/google/crypto/tink/internal/i;->i([J)V

    .line 134
    invoke-static {v7, v7, v8}, Lcom/google/crypto/tink/internal/i;->q([J[J[J)V

    .line 137
    invoke-static {p1, v9, v7}, Lcom/google/crypto/tink/internal/i;->g([J[J[J)V

    .line 140
    invoke-static {p1}, Lcom/google/crypto/tink/internal/i;->j([J)V

    .line 143
    invoke-static {p1}, Lcom/google/crypto/tink/internal/i;->i([J)V

    .line 146
    return-void
.end method

.method static e([J[JI)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "a",
            "b",
            "iswap"
        }
    .end annotation

    .prologue
    .line 1
    neg-int p2, p2

    .line 2
    const/4 v0, 0x0

    .line 3
    :goto_0
    const/16 v1, 0xa

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    aget-wide v1, p0, v0

    .line 9
    long-to-int v3, v1

    .line 10
    aget-wide v4, p1, v0

    .line 12
    long-to-int v4, v4

    .line 13
    xor-int/2addr v3, v4

    .line 14
    and-int/2addr v3, p2

    .line 15
    long-to-int v1, v1

    .line 16
    xor-int/2addr v1, v3

    .line 17
    int-to-long v1, v1

    .line 18
    aput-wide v1, p0, v0

    .line 20
    aget-wide v1, p1, v0

    .line 22
    long-to-int v1, v1

    .line 23
    xor-int/2addr v1, v3

    .line 24
    int-to-long v1, v1

    .line 25
    aput-wide v1, p1, v0

    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method private static f([B)[B
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "pubKey"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/16 v1, 0x20

    .line 4
    if-ne v0, v1, :cond_2

    .line 6
    array-length v0, p0

    .line 7
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 10
    move-result-object p0

    .line 11
    const/16 v0, 0x1f

    .line 13
    aget-byte v1, p0, v0

    .line 15
    and-int/lit8 v1, v1, 0x7f

    .line 17
    int-to-byte v1, v1

    .line 18
    aput-byte v1, p0, v0

    .line 20
    const/4 v0, 0x0

    .line 21
    :goto_0
    sget-object v1, Lcom/google/crypto/tink/internal/d;->a:[[B

    .line 23
    array-length v2, v1

    .line 24
    if-ge v0, v2, :cond_1

    .line 26
    aget-object v2, v1, v0

    .line 28
    invoke-static {v2, p0}, Ljava/security/MessageDigest;->isEqual([B[B)Z

    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_0

    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p0, Ljava/security/InvalidKeyException;

    .line 39
    new-instance v2, Ljava/lang/StringBuilder;

    .line 41
    const-string v3, "Banned public key: "

    .line 43
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    aget-object v0, v1, v0

    .line 48
    invoke-static {v0}, Lcom/google/crypto/tink/subtle/x;->b([B)Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    move-result-object v0

    .line 59
    invoke-direct {p0, v0}, Ljava/security/InvalidKeyException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p0

    .line 63
    :cond_1
    return-object p0

    .line 64
    :cond_2
    new-instance p0, Ljava/security/InvalidKeyException;

    .line 66
    const-string v0, "Public key length is not 32-byte"

    .line 68
    invoke-direct {p0, v0}, Ljava/security/InvalidKeyException;-><init>(Ljava/lang/String;)V

    .line 71
    throw p0
.end method

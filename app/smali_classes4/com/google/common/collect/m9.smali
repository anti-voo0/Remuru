.class final Lcom/google/common/collect/m9;
.super Lcom/google/common/collect/m6;
.source "RegularImmutableMap.java"


# annotations
.annotation build Lcom/google/common/annotations/b;
    emulated = true
    serializable = true
.end annotation

.annotation runtime Lcom/google/common/collect/z3;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/common/collect/m9$a;,
        Lcom/google/common/collect/m9$c;,
        Lcom/google/common/collect/m9$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/google/common/collect/m6<",
        "TK;TV;>;"
    }
.end annotation


# static fields
.field private static final j:B = -0x1t

.field private static final k:I = 0x80

.field private static final l:I = 0x8000

.field private static final m:I = 0xff

.field private static final n:I = 0xffff

.field static final o:Lcom/google/common/collect/m6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/m6<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static final p:J
    .annotation build Lcom/google/common/annotations/d;
    .end annotation
.end field


# instance fields
.field private final transient g:Ljava/lang/Object;
    .annotation runtime Ltb/a;
    .end annotation
.end field

.field final transient h:[Ljava/lang/Object;
    .annotation build Lcom/google/common/annotations/e;
    .end annotation
.end field

.field private final transient i:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/collect/m9;

    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [Ljava/lang/Object;

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v3, v2, v1}, Lcom/google/common/collect/m9;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    .line 10
    sput-object v0, Lcom/google/common/collect/m9;->o:Lcom/google/common/collect/m6;

    .line 12
    return-void
.end method

.method private constructor <init>(Ljava/lang/Object;[Ljava/lang/Object;I)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "hashTable",
            "alternatingKeysAndValues",
            "size"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/common/collect/m6;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/common/collect/m9;->g:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Lcom/google/common/collect/m9;->h:[Ljava/lang/Object;

    .line 8
    iput p3, p0, Lcom/google/common/collect/m9;->i:I

    .line 10
    return-void
.end method

.method static I(I[Ljava/lang/Object;)Lcom/google/common/collect/m9;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "n",
            "alternatingKeysAndValues"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(I[",
            "Ljava/lang/Object;",
            ")",
            "Lcom/google/common/collect/m9<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0}, Lcom/google/common/collect/m9;->J(I[Ljava/lang/Object;Lcom/google/common/collect/m6$b;)Lcom/google/common/collect/m9;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method static J(I[Ljava/lang/Object;Lcom/google/common/collect/m6$b;)Lcom/google/common/collect/m9;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "n",
            "alternatingKeysAndValues",
            "builder"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(I[",
            "Ljava/lang/Object;",
            "Lcom/google/common/collect/m6$b<",
            "TK;TV;>;)",
            "Lcom/google/common/collect/m9<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    sget-object p0, Lcom/google/common/collect/m9;->o:Lcom/google/common/collect/m6;

    .line 5
    check-cast p0, Lcom/google/common/collect/m9;

    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne p0, v1, :cond_1

    .line 12
    aget-object p0, p1, v0

    .line 14
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    aget-object p0, p1, v1

    .line 19
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    new-instance p0, Lcom/google/common/collect/m9;

    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-direct {p0, p2, p1, v1}, Lcom/google/common/collect/m9;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    .line 28
    return-object p0

    .line 29
    :cond_1
    array-length v2, p1

    .line 30
    shr-int/2addr v2, v1

    .line 31
    invoke-static {p0, v2}, Lcom/google/common/base/j0;->d0(II)I

    .line 34
    invoke-static {p0}, Lcom/google/common/collect/y6;->w(I)I

    .line 37
    move-result v2

    .line 38
    invoke-static {p1, p0, v2, v0}, Lcom/google/common/collect/m9;->K([Ljava/lang/Object;III)Ljava/lang/Object;

    .line 41
    move-result-object v2

    .line 42
    instance-of v3, v2, [Ljava/lang/Object;

    .line 44
    if-eqz v3, :cond_3

    .line 46
    check-cast v2, [Ljava/lang/Object;

    .line 48
    const/4 p0, 0x2

    .line 49
    aget-object p0, v2, p0

    .line 51
    check-cast p0, Lcom/google/common/collect/m6$b$a;

    .line 53
    if-eqz p2, :cond_2

    .line 55
    iput-object p0, p2, Lcom/google/common/collect/m6$b;->e:Lcom/google/common/collect/m6$b$a;

    .line 57
    aget-object p0, v2, v0

    .line 59
    aget-object p2, v2, v1

    .line 61
    check-cast p2, Ljava/lang/Integer;

    .line 63
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 66
    move-result p2

    .line 67
    mul-int/lit8 v0, p2, 0x2

    .line 69
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 72
    move-result-object p1

    .line 73
    move-object v2, p0

    .line 74
    move p0, p2

    .line 75
    goto :goto_0

    .line 76
    :cond_2
    invoke-virtual {p0}, Lcom/google/common/collect/m6$b$a;->a()Ljava/lang/IllegalArgumentException;

    .line 79
    move-result-object p0

    .line 80
    throw p0

    .line 81
    :cond_3
    :goto_0
    new-instance p2, Lcom/google/common/collect/m9;

    .line 83
    invoke-direct {p2, v2, p1, p0}, Lcom/google/common/collect/m9;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    .line 86
    return-object p2
.end method

.method private static K([Ljava/lang/Object;III)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "alternatingKeysAndValues",
            "n",
            "tableSize",
            "keyOffset"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p1

    .line 3
    move/from16 v1, p2

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-ne v0, v3, :cond_0

    .line 9
    aget-object v0, p0, p3

    .line 11
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    xor-int/lit8 v0, p3, 0x1

    .line 16
    aget-object v0, p0, v0

    .line 18
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    return-object v2

    .line 22
    :cond_0
    add-int/lit8 v4, v1, -0x1

    .line 24
    const/16 v5, 0x80

    .line 26
    const/4 v6, 0x3

    .line 27
    const/4 v7, -0x1

    .line 28
    const/4 v8, 0x2

    .line 29
    const/4 v9, 0x0

    .line 30
    if-gt v1, v5, :cond_6

    .line 32
    new-array v1, v1, [B

    .line 34
    invoke-static {v1, v7}, Ljava/util/Arrays;->fill([BB)V

    .line 37
    move v5, v9

    .line 38
    move v7, v5

    .line 39
    :goto_0
    if-ge v5, v0, :cond_4

    .line 41
    mul-int/lit8 v10, v5, 0x2

    .line 43
    add-int v10, v10, p3

    .line 45
    mul-int/lit8 v11, v7, 0x2

    .line 47
    add-int v11, v11, p3

    .line 49
    aget-object v12, p0, v10

    .line 51
    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    xor-int/2addr v10, v3

    .line 55
    aget-object v10, p0, v10

    .line 57
    invoke-static {v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    invoke-virtual {v12}, Ljava/lang/Object;->hashCode()I

    .line 63
    move-result v13

    .line 64
    invoke-static {v13}, Lcom/google/common/collect/b6;->c(I)I

    .line 67
    move-result v13

    .line 68
    :goto_1
    and-int/2addr v13, v4

    .line 69
    aget-byte v14, v1, v13

    .line 71
    const/16 v15, 0xff

    .line 73
    and-int/2addr v14, v15

    .line 74
    if-ne v14, v15, :cond_2

    .line 76
    int-to-byte v14, v11

    .line 77
    aput-byte v14, v1, v13

    .line 79
    if-ge v7, v5, :cond_1

    .line 81
    aput-object v12, p0, v11

    .line 83
    xor-int/lit8 v11, v11, 0x1

    .line 85
    aput-object v10, p0, v11

    .line 87
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 89
    goto :goto_2

    .line 90
    :cond_2
    aget-object v15, p0, v14

    .line 92
    invoke-virtual {v12, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 95
    move-result v15

    .line 96
    if-eqz v15, :cond_3

    .line 98
    new-instance v2, Lcom/google/common/collect/m6$b$a;

    .line 100
    xor-int/lit8 v11, v14, 0x1

    .line 102
    aget-object v13, p0, v11

    .line 104
    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    invoke-direct {v2, v12, v10, v13}, Lcom/google/common/collect/m6$b$a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    aput-object v10, p0, v11

    .line 112
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 114
    goto :goto_0

    .line 115
    :cond_3
    add-int/lit8 v13, v13, 0x1

    .line 117
    goto :goto_1

    .line 118
    :cond_4
    if-ne v7, v0, :cond_5

    .line 120
    return-object v1

    .line 121
    :cond_5
    new-array v0, v6, [Ljava/lang/Object;

    .line 123
    aput-object v1, v0, v9

    .line 125
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    move-result-object v1

    .line 129
    aput-object v1, v0, v3

    .line 131
    aput-object v2, v0, v8

    .line 133
    return-object v0

    .line 134
    :cond_6
    const v5, 0x8000

    .line 137
    if-gt v1, v5, :cond_c

    .line 139
    new-array v1, v1, [S

    .line 141
    invoke-static {v1, v7}, Ljava/util/Arrays;->fill([SS)V

    .line 144
    move v5, v9

    .line 145
    move v7, v5

    .line 146
    :goto_3
    if-ge v5, v0, :cond_a

    .line 148
    mul-int/lit8 v10, v5, 0x2

    .line 150
    add-int v10, v10, p3

    .line 152
    mul-int/lit8 v11, v7, 0x2

    .line 154
    add-int v11, v11, p3

    .line 156
    aget-object v12, p0, v10

    .line 158
    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    xor-int/2addr v10, v3

    .line 162
    aget-object v10, p0, v10

    .line 164
    invoke-static {v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    invoke-virtual {v12}, Ljava/lang/Object;->hashCode()I

    .line 170
    move-result v13

    .line 171
    invoke-static {v13}, Lcom/google/common/collect/b6;->c(I)I

    .line 174
    move-result v13

    .line 175
    :goto_4
    and-int/2addr v13, v4

    .line 176
    aget-short v14, v1, v13

    .line 178
    const v15, 0xffff

    .line 181
    and-int/2addr v14, v15

    .line 182
    if-ne v14, v15, :cond_8

    .line 184
    int-to-short v14, v11

    .line 185
    aput-short v14, v1, v13

    .line 187
    if-ge v7, v5, :cond_7

    .line 189
    aput-object v12, p0, v11

    .line 191
    xor-int/lit8 v11, v11, 0x1

    .line 193
    aput-object v10, p0, v11

    .line 195
    :cond_7
    add-int/lit8 v7, v7, 0x1

    .line 197
    goto :goto_5

    .line 198
    :cond_8
    aget-object v15, p0, v14

    .line 200
    invoke-virtual {v12, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 203
    move-result v15

    .line 204
    if-eqz v15, :cond_9

    .line 206
    new-instance v2, Lcom/google/common/collect/m6$b$a;

    .line 208
    xor-int/lit8 v11, v14, 0x1

    .line 210
    aget-object v13, p0, v11

    .line 212
    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    invoke-direct {v2, v12, v10, v13}, Lcom/google/common/collect/m6$b$a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 218
    aput-object v10, p0, v11

    .line 220
    :goto_5
    add-int/lit8 v5, v5, 0x1

    .line 222
    goto :goto_3

    .line 223
    :cond_9
    add-int/lit8 v13, v13, 0x1

    .line 225
    goto :goto_4

    .line 226
    :cond_a
    if-ne v7, v0, :cond_b

    .line 228
    return-object v1

    .line 229
    :cond_b
    new-array v0, v6, [Ljava/lang/Object;

    .line 231
    aput-object v1, v0, v9

    .line 233
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    move-result-object v1

    .line 237
    aput-object v1, v0, v3

    .line 239
    aput-object v2, v0, v8

    .line 241
    return-object v0

    .line 242
    :cond_c
    new-array v1, v1, [I

    .line 244
    invoke-static {v1, v7}, Ljava/util/Arrays;->fill([II)V

    .line 247
    move v5, v9

    .line 248
    move v10, v5

    .line 249
    :goto_6
    if-ge v5, v0, :cond_10

    .line 251
    mul-int/lit8 v11, v5, 0x2

    .line 253
    add-int v11, v11, p3

    .line 255
    mul-int/lit8 v12, v10, 0x2

    .line 257
    add-int v12, v12, p3

    .line 259
    aget-object v13, p0, v11

    .line 261
    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    xor-int/2addr v11, v3

    .line 265
    aget-object v11, p0, v11

    .line 267
    invoke-static {v11}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    invoke-virtual {v13}, Ljava/lang/Object;->hashCode()I

    .line 273
    move-result v14

    .line 274
    invoke-static {v14}, Lcom/google/common/collect/b6;->c(I)I

    .line 277
    move-result v14

    .line 278
    :goto_7
    and-int/2addr v14, v4

    .line 279
    aget v15, v1, v14

    .line 281
    if-ne v15, v7, :cond_e

    .line 283
    aput v12, v1, v14

    .line 285
    if-ge v10, v5, :cond_d

    .line 287
    aput-object v13, p0, v12

    .line 289
    xor-int/lit8 v12, v12, 0x1

    .line 291
    aput-object v11, p0, v12

    .line 293
    :cond_d
    add-int/lit8 v10, v10, 0x1

    .line 295
    move/from16 v16, v3

    .line 297
    goto :goto_8

    .line 298
    :cond_e
    move/from16 v16, v3

    .line 300
    aget-object v3, p0, v15

    .line 302
    invoke-virtual {v13, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 305
    move-result v3

    .line 306
    if-eqz v3, :cond_f

    .line 308
    new-instance v2, Lcom/google/common/collect/m6$b$a;

    .line 310
    xor-int/lit8 v3, v15, 0x1

    .line 312
    aget-object v12, p0, v3

    .line 314
    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    invoke-direct {v2, v13, v11, v12}, Lcom/google/common/collect/m6$b$a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 320
    aput-object v11, p0, v3

    .line 322
    :goto_8
    add-int/lit8 v5, v5, 0x1

    .line 324
    move/from16 v3, v16

    .line 326
    goto :goto_6

    .line 327
    :cond_f
    add-int/lit8 v14, v14, 0x1

    .line 329
    move/from16 v3, v16

    .line 331
    goto :goto_7

    .line 332
    :cond_10
    move/from16 v16, v3

    .line 334
    if-ne v10, v0, :cond_11

    .line 336
    return-object v1

    .line 337
    :cond_11
    new-array v0, v6, [Ljava/lang/Object;

    .line 339
    aput-object v1, v0, v9

    .line 341
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 344
    move-result-object v1

    .line 345
    aput-object v1, v0, v16

    .line 347
    aput-object v2, v0, v8

    .line 349
    return-object v0
.end method

.method static L([Ljava/lang/Object;III)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "alternatingKeysAndValues",
            "n",
            "tableSize",
            "keyOffset"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/common/collect/m9;->K([Ljava/lang/Object;III)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    instance-of p1, p0, [Ljava/lang/Object;

    .line 7
    if-nez p1, :cond_0

    .line 9
    return-object p0

    .line 10
    :cond_0
    check-cast p0, [Ljava/lang/Object;

    .line 12
    const/4 p1, 0x2

    .line 13
    aget-object p0, p0, p1

    .line 15
    check-cast p0, Lcom/google/common/collect/m6$b$a;

    .line 17
    invoke-virtual {p0}, Lcom/google/common/collect/m6$b$a;->a()Ljava/lang/IllegalArgumentException;

    .line 20
    move-result-object p0

    .line 21
    throw p0
.end method

.method static M(Ljava/lang/Object;[Ljava/lang/Object;IILjava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .param p0    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "hashTableObject",
            "alternatingKeysAndValues",
            "size",
            "keyOffset",
            "key"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p4, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    const/4 v1, 0x1

    .line 6
    if-ne p2, v1, :cond_2

    .line 8
    aget-object p0, p1, p3

    .line 10
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    invoke-virtual {p0, p4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 19
    xor-int/lit8 p0, p3, 0x1

    .line 21
    aget-object p0, p1, p0

    .line 23
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    return-object p0

    .line 27
    :cond_1
    return-object v0

    .line 28
    :cond_2
    if-nez p0, :cond_3

    .line 30
    return-object v0

    .line 31
    :cond_3
    instance-of p2, p0, [B

    .line 33
    if-eqz p2, :cond_6

    .line 35
    move-object p2, p0

    .line 36
    check-cast p2, [B

    .line 38
    array-length p0, p2

    .line 39
    add-int/lit8 p3, p0, -0x1

    .line 41
    invoke-virtual {p4}, Ljava/lang/Object;->hashCode()I

    .line 44
    move-result p0

    .line 45
    invoke-static {p0}, Lcom/google/common/collect/b6;->c(I)I

    .line 48
    move-result p0

    .line 49
    :goto_0
    and-int/2addr p0, p3

    .line 50
    aget-byte v2, p2, p0

    .line 52
    const/16 v3, 0xff

    .line 54
    and-int/2addr v2, v3

    .line 55
    if-ne v2, v3, :cond_4

    .line 57
    return-object v0

    .line 58
    :cond_4
    aget-object v3, p1, v2

    .line 60
    invoke-virtual {p4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_5

    .line 66
    xor-int/lit8 p0, v2, 0x1

    .line 68
    aget-object p0, p1, p0

    .line 70
    return-object p0

    .line 71
    :cond_5
    add-int/lit8 p0, p0, 0x1

    .line 73
    goto :goto_0

    .line 74
    :cond_6
    instance-of p2, p0, [S

    .line 76
    if-eqz p2, :cond_9

    .line 78
    move-object p2, p0

    .line 79
    check-cast p2, [S

    .line 81
    array-length p0, p2

    .line 82
    add-int/lit8 p3, p0, -0x1

    .line 84
    invoke-virtual {p4}, Ljava/lang/Object;->hashCode()I

    .line 87
    move-result p0

    .line 88
    invoke-static {p0}, Lcom/google/common/collect/b6;->c(I)I

    .line 91
    move-result p0

    .line 92
    :goto_1
    and-int/2addr p0, p3

    .line 93
    aget-short v2, p2, p0

    .line 95
    const v3, 0xffff

    .line 98
    and-int/2addr v2, v3

    .line 99
    if-ne v2, v3, :cond_7

    .line 101
    return-object v0

    .line 102
    :cond_7
    aget-object v3, p1, v2

    .line 104
    invoke-virtual {p4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_8

    .line 110
    xor-int/lit8 p0, v2, 0x1

    .line 112
    aget-object p0, p1, p0

    .line 114
    return-object p0

    .line 115
    :cond_8
    add-int/lit8 p0, p0, 0x1

    .line 117
    goto :goto_1

    .line 118
    :cond_9
    check-cast p0, [I

    .line 120
    array-length p2, p0

    .line 121
    sub-int/2addr p2, v1

    .line 122
    invoke-virtual {p4}, Ljava/lang/Object;->hashCode()I

    .line 125
    move-result p3

    .line 126
    invoke-static {p3}, Lcom/google/common/collect/b6;->c(I)I

    .line 129
    move-result p3

    .line 130
    :goto_2
    and-int/2addr p3, p2

    .line 131
    aget v2, p0, p3

    .line 133
    const/4 v3, -0x1

    .line 134
    if-ne v2, v3, :cond_a

    .line 136
    return-object v0

    .line 137
    :cond_a
    aget-object v3, p1, v2

    .line 139
    invoke-virtual {p4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 142
    move-result v3

    .line 143
    if-eqz v3, :cond_b

    .line 145
    xor-int/lit8 p0, v2, 0x1

    .line 147
    aget-object p0, p1, p0

    .line 149
    return-object p0

    .line 150
    :cond_b
    add-int/lit8 p3, p3, 0x1

    .line 152
    goto :goto_2
.end method


# virtual methods
.method H()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/google/common/annotations/c;
    .end annotation

    .annotation build Lcom/google/common/annotations/d;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/collect/m6$e;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/common/collect/m6$e;-><init>(Lcom/google/common/collect/m6;)V

    .line 6
    return-object v0
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "key"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/m9;->g:Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Lcom/google/common/collect/m9;->h:[Ljava/lang/Object;

    .line 5
    iget v2, p0, Lcom/google/common/collect/m9;->i:I

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v0, v1, v2, v3, p1}, Lcom/google/common/collect/m9;->M(Ljava/lang/Object;[Ljava/lang/Object;IILjava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 14
    const/4 p1, 0x0

    .line 15
    :cond_0
    return-object p1
.end method

.method i()Lcom/google/common/collect/y6;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/y6<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/collect/m9$a;

    .line 3
    iget-object v1, p0, Lcom/google/common/collect/m9;->h:[Ljava/lang/Object;

    .line 5
    const/4 v2, 0x0

    .line 6
    iget v3, p0, Lcom/google/common/collect/m9;->i:I

    .line 8
    invoke-direct {v0, p0, v1, v2, v3}, Lcom/google/common/collect/m9$a;-><init>(Lcom/google/common/collect/m6;[Ljava/lang/Object;II)V

    .line 11
    return-object v0
.end method

.method j()Lcom/google/common/collect/y6;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/y6<",
            "TK;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/collect/m9$c;

    .line 3
    iget-object v1, p0, Lcom/google/common/collect/m9;->h:[Ljava/lang/Object;

    .line 5
    const/4 v2, 0x0

    .line 6
    iget v3, p0, Lcom/google/common/collect/m9;->i:I

    .line 8
    invoke-direct {v0, v1, v2, v3}, Lcom/google/common/collect/m9$c;-><init>([Ljava/lang/Object;II)V

    .line 11
    new-instance v1, Lcom/google/common/collect/m9$b;

    .line 13
    invoke-direct {v1, p0, v0}, Lcom/google/common/collect/m9$b;-><init>(Lcom/google/common/collect/m6;Lcom/google/common/collect/k6;)V

    .line 16
    return-object v1
.end method

.method k()Lcom/google/common/collect/g6;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/g6<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/collect/m9$c;

    .line 3
    iget-object v1, p0, Lcom/google/common/collect/m9;->h:[Ljava/lang/Object;

    .line 5
    const/4 v2, 0x1

    .line 6
    iget v3, p0, Lcom/google/common/collect/m9;->i:I

    .line 8
    invoke-direct {v0, v1, v2, v3}, Lcom/google/common/collect/m9$c;-><init>([Ljava/lang/Object;II)V

    .line 11
    return-object v0
.end method

.method o()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public size()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/common/collect/m9;->i:I

    .line 3
    return v0
.end method

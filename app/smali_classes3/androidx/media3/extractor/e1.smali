.class public final Landroidx/media3/extractor/e1;
.super Ljava/lang/Object;
.source "VvcConfig.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation
.end field

.field public final b:I

.field public final c:Ljava/lang/String;

.field public final d:I


# direct methods
.method private constructor <init>(Ljava/util/List;ILjava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;I",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/e1;->a:Ljava/util/List;

    .line 6
    iput p2, p0, Landroidx/media3/extractor/e1;->b:I

    .line 8
    iput-object p3, p0, Landroidx/media3/extractor/e1;->c:Ljava/lang/String;

    .line 10
    iput p4, p0, Landroidx/media3/extractor/e1;->d:I

    .line 12
    return-void
.end method

.method public static a(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/e1;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    :try_start_0
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_b

    .line 9
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 12
    move-result v1
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    shr-int/lit8 v2, v1, 0x1

    .line 15
    and-int/lit8 v2, v2, 0x3

    .line 17
    const/4 v3, 0x1

    .line 18
    and-int/2addr v1, v3

    .line 19
    const/4 v4, 0x0

    .line 20
    if-eqz v1, :cond_0

    .line 22
    move v1, v3

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v1, v4

    .line 25
    :goto_0
    add-int/2addr v2, v3

    .line 26
    const-string v5, "L"

    .line 28
    const/4 v6, 0x4

    .line 29
    if-eqz v1, :cond_4

    .line 31
    :try_start_1
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 34
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 37
    move-result v1

    .line 38
    shr-int/2addr v1, v6

    .line 39
    and-int/lit8 v1, v1, 0x7

    .line 41
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 44
    move-result v7

    .line 45
    shr-int/lit8 v7, v7, 0x5

    .line 47
    and-int/lit8 v7, v7, 0x7

    .line 49
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 52
    move-result v8

    .line 53
    and-int/lit8 v8, v8, 0x3f

    .line 55
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 58
    move-result v9

    .line 59
    shr-int/lit8 v10, v9, 0x1

    .line 61
    and-int/lit8 v10, v10, 0x7f

    .line 63
    and-int/2addr v9, v3

    .line 64
    if-eqz v9, :cond_1

    .line 66
    const-string v5, "H"

    .line 68
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 71
    move-result v9

    .line 72
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 75
    if-le v1, v3, :cond_3

    .line 77
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 80
    move-result v8

    .line 81
    move v11, v4

    .line 82
    :goto_1
    add-int/lit8 v12, v1, -0x1

    .line 84
    if-ge v11, v12, :cond_3

    .line 86
    rsub-int/lit8 v12, v11, 0x7

    .line 88
    shr-int v12, v8, v12

    .line 90
    and-int/2addr v12, v3

    .line 91
    if-eqz v12, :cond_2

    .line 93
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 96
    :cond_2
    add-int/lit8 v11, v11, 0x1

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 102
    move-result v1

    .line 103
    mul-int/2addr v1, v6

    .line 104
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 107
    const/4 v1, 0x6

    .line 108
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 111
    goto :goto_2

    .line 112
    :cond_4
    move v7, v4

    .line 113
    move v9, v7

    .line 114
    move v10, v9

    .line 115
    :goto_2
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 118
    move-result v1

    .line 119
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 122
    move-result v8

    .line 123
    move v11, v4

    .line 124
    move v12, v11

    .line 125
    :goto_3
    const/16 v13, 0xc

    .line 127
    const/16 v14, 0xd

    .line 129
    if-ge v11, v1, :cond_7

    .line 131
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 134
    move-result v15

    .line 135
    and-int/lit8 v15, v15, 0x1f

    .line 137
    if-eq v15, v14, :cond_5

    .line 139
    if-eq v15, v13, :cond_5

    .line 141
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 144
    move-result v13

    .line 145
    goto :goto_4

    .line 146
    :cond_5
    move v13, v3

    .line 147
    :goto_4
    move v14, v4

    .line 148
    :goto_5
    if-ge v14, v13, :cond_6

    .line 150
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 153
    move-result v15

    .line 154
    add-int/lit8 v16, v15, 0x4

    .line 156
    add-int v12, v16, v12

    .line 158
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 161
    add-int/lit8 v14, v14, 0x1

    .line 163
    goto :goto_5

    .line 164
    :cond_6
    add-int/lit8 v11, v11, 0x1

    .line 166
    goto :goto_3

    .line 167
    :cond_7
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 170
    new-array v8, v12, [B

    .line 172
    move v11, v4

    .line 173
    move v12, v11

    .line 174
    :goto_6
    if-ge v11, v1, :cond_a

    .line 176
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 179
    move-result v15

    .line 180
    and-int/lit8 v15, v15, 0x1f

    .line 182
    if-eq v15, v14, :cond_8

    .line 184
    if-eq v15, v13, :cond_8

    .line 186
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 189
    move-result v15

    .line 190
    goto :goto_7

    .line 191
    :cond_8
    move v15, v3

    .line 192
    :goto_7
    move v3, v4

    .line 193
    :goto_8
    if-ge v3, v15, :cond_9

    .line 195
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 198
    move-result v13

    .line 199
    sget-object v14, Landroidx/media3/container/h;->F:[B

    .line 201
    invoke-static {v14, v4, v8, v12, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 204
    add-int/lit8 v12, v12, 0x4

    .line 206
    invoke-virtual {v0, v8, v12, v13}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 209
    add-int/2addr v12, v13

    .line 210
    add-int/lit8 v3, v3, 0x1

    .line 212
    const/16 v13, 0xc

    .line 214
    const/16 v14, 0xd

    .line 216
    goto :goto_8

    .line 217
    :cond_9
    add-int/lit8 v11, v11, 0x1

    .line 219
    const/4 v3, 0x1

    .line 220
    const/16 v13, 0xc

    .line 222
    const/16 v14, 0xd

    .line 224
    goto :goto_6

    .line 225
    :cond_a
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 227
    const-string v1, "vvc1.%d.%s%d"

    .line 229
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 232
    move-result-object v3

    .line 233
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    move-result-object v4

    .line 237
    filled-new-array {v3, v5, v4}, [Ljava/lang/Object;

    .line 240
    move-result-object v3

    .line 241
    invoke-static {v0, v1, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 244
    move-result-object v0

    .line 245
    new-instance v1, Landroidx/media3/extractor/e1;

    .line 247
    invoke-static {v8}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 250
    move-result-object v3

    .line 251
    add-int/lit8 v7, v7, 0x8

    .line 253
    invoke-direct {v1, v3, v2, v0, v7}, Landroidx/media3/extractor/e1;-><init>(Ljava/util/List;ILjava/lang/String;I)V

    .line 256
    return-object v1

    .line 257
    :cond_b
    const-string v0, "Unsupported VVC version"

    .line 259
    const/4 v1, 0x0

    .line 260
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 263
    move-result-object v0

    .line 264
    throw v0
    :try_end_1
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_0

    .line 265
    :catch_0
    move-exception v0

    .line 266
    const-string v1, "Error parsing VVC configuration"

    .line 268
    invoke-static {v1, v0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 271
    move-result-object v0

    .line 272
    throw v0
.end method

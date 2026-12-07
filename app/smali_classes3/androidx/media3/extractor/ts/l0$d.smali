.class Landroidx/media3/extractor/ts/l0$d;
.super Ljava/lang/Object;
.source "TsExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/ts/d0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/ts/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "d"
.end annotation


# static fields
.field private static final f:I = 0x5

.field private static final g:I = 0xa

.field private static final h:I = 0x6a

.field private static final i:I = 0x6f

.field private static final j:I = 0x7a

.field private static final k:I = 0x7b

.field private static final l:I = 0x7f

.field private static final m:I = 0x59

.field private static final n:I = 0x15

.field private static final o:I = 0xe

.field private static final p:I = 0x21


# instance fields
.field private final a:Landroidx/media3/common/util/r0;

.field private final b:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/extractor/ts/m0;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroid/util/SparseIntArray;

.field private final d:I

.field final synthetic e:Landroidx/media3/extractor/ts/l0;


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/ts/l0;I)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Landroidx/media3/common/util/r0;

    .line 8
    const/4 v0, 0x5

    .line 9
    new-array v1, v0, [B

    .line 11
    invoke-direct {p1, v1, v0}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 14
    iput-object p1, p0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 16
    new-instance p1, Landroid/util/SparseArray;

    .line 18
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 21
    iput-object p1, p0, Landroidx/media3/extractor/ts/l0$d;->b:Landroid/util/SparseArray;

    .line 23
    new-instance p1, Landroid/util/SparseIntArray;

    .line 25
    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    .line 28
    iput-object p1, p0, Landroidx/media3/extractor/ts/l0$d;->c:Landroid/util/SparseIntArray;

    .line 30
    iput p2, p0, Landroidx/media3/extractor/ts/l0$d;->d:I

    .line 32
    return-void
.end method

.method private b(Landroidx/media3/common/util/s0;I)Landroidx/media3/extractor/ts/m0$b;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 6
    move-result v1

    .line 7
    add-int v2, v1, p2

    .line 9
    const/4 v3, -0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    move v7, v3

    .line 13
    move-object v8, v4

    .line 14
    move-object v10, v8

    .line 15
    move v9, v5

    .line 16
    :goto_0
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 19
    move-result v3

    .line 20
    if-ge v3, v2, :cond_f

    .line 22
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 25
    move-result v3

    .line 26
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 29
    move-result v4

    .line 30
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 33
    move-result v6

    .line 34
    add-int/2addr v6, v4

    .line 35
    if-le v6, v2, :cond_0

    .line 37
    goto/16 :goto_7

    .line 39
    :cond_0
    const/4 v4, 0x5

    .line 40
    const/16 v11, 0xac

    .line 42
    const/16 v12, 0x87

    .line 44
    const/16 v13, 0x81

    .line 46
    if-ne v3, v4, :cond_4

    .line 48
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    .line 51
    move-result-wide v3

    .line 52
    const-wide/32 v14, 0x41432d33

    .line 55
    cmp-long v14, v3, v14

    .line 57
    if-nez v14, :cond_1

    .line 59
    goto :goto_2

    .line 60
    :cond_1
    const-wide/32 v13, 0x45414333

    .line 63
    cmp-long v13, v3, v13

    .line 65
    if-nez v13, :cond_2

    .line 67
    goto :goto_3

    .line 68
    :cond_2
    const-wide/32 v12, 0x41432d34

    .line 71
    cmp-long v12, v3, v12

    .line 73
    if-nez v12, :cond_3

    .line 75
    :goto_1
    move v7, v11

    .line 76
    goto/16 :goto_6

    .line 78
    :cond_3
    const-wide/32 v11, 0x48455643

    .line 81
    cmp-long v3, v3, v11

    .line 83
    if-nez v3, :cond_e

    .line 85
    const/16 v7, 0x24

    .line 87
    goto/16 :goto_6

    .line 89
    :cond_4
    const/16 v4, 0x6a

    .line 91
    if-ne v3, v4, :cond_5

    .line 93
    :goto_2
    move v7, v13

    .line 94
    goto/16 :goto_6

    .line 96
    :cond_5
    const/16 v4, 0x7a

    .line 98
    if-ne v3, v4, :cond_6

    .line 100
    :goto_3
    move v7, v12

    .line 101
    goto/16 :goto_6

    .line 103
    :cond_6
    const/16 v4, 0x7f

    .line 105
    if-ne v3, v4, :cond_9

    .line 107
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 110
    move-result v3

    .line 111
    const/16 v4, 0x15

    .line 113
    if-ne v3, v4, :cond_7

    .line 115
    goto :goto_1

    .line 116
    :cond_7
    const/16 v4, 0xe

    .line 118
    if-ne v3, v4, :cond_8

    .line 120
    const/16 v7, 0x88

    .line 122
    goto :goto_6

    .line 123
    :cond_8
    const/16 v4, 0x21

    .line 125
    if-ne v3, v4, :cond_e

    .line 127
    const/16 v7, 0x8b

    .line 129
    goto :goto_6

    .line 130
    :cond_9
    const/16 v4, 0x7b

    .line 132
    if-ne v3, v4, :cond_a

    .line 134
    const/16 v3, 0x8a

    .line 136
    :goto_4
    move v7, v3

    .line 137
    goto :goto_6

    .line 138
    :cond_a
    const/16 v4, 0xa

    .line 140
    const/4 v11, 0x3

    .line 141
    if-ne v3, v4, :cond_b

    .line 143
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 145
    invoke-virtual {v0, v11, v3}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 152
    move-result-object v3

    .line 153
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 156
    move-result v9

    .line 157
    move-object v8, v3

    .line 158
    goto :goto_6

    .line 159
    :cond_b
    const/16 v4, 0x59

    .line 161
    if-ne v3, v4, :cond_d

    .line 163
    new-instance v3, Ljava/util/ArrayList;

    .line 165
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 168
    :goto_5
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 171
    move-result v7

    .line 172
    if-ge v7, v6, :cond_c

    .line 174
    sget-object v7, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 176
    invoke-virtual {v0, v11, v7}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 179
    move-result-object v7

    .line 180
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 183
    move-result-object v7

    .line 184
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 187
    move-result v10

    .line 188
    const/4 v12, 0x4

    .line 189
    new-array v13, v12, [B

    .line 191
    invoke-virtual {v0, v13, v5, v12}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 194
    new-instance v12, Landroidx/media3/extractor/ts/m0$a;

    .line 196
    invoke-direct {v12, v7, v10, v13}, Landroidx/media3/extractor/ts/m0$a;-><init>(Ljava/lang/String;I[B)V

    .line 199
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 202
    goto :goto_5

    .line 203
    :cond_c
    move-object v10, v3

    .line 204
    move v7, v4

    .line 205
    goto :goto_6

    .line 206
    :cond_d
    const/16 v4, 0x6f

    .line 208
    if-ne v3, v4, :cond_e

    .line 210
    const/16 v3, 0x101

    .line 212
    goto :goto_4

    .line 213
    :cond_e
    :goto_6
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 216
    move-result v3

    .line 217
    sub-int/2addr v6, v3

    .line 218
    invoke-virtual {v0, v6}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 221
    goto/16 :goto_0

    .line 223
    :cond_f
    :goto_7
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 226
    new-instance v6, Landroidx/media3/extractor/ts/m0$b;

    .line 228
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 231
    move-result-object v0

    .line 232
    invoke-static {v0, v1, v2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 235
    move-result-object v11

    .line 236
    invoke-direct/range {v6 .. v11}, Landroidx/media3/extractor/ts/m0$b;-><init>(ILjava/lang/String;ILjava/util/List;[B)V

    .line 239
    return-object v6
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->U()I

    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x2

    .line 10
    if-eq v2, v3, :cond_0

    .line 12
    goto/16 :goto_8

    .line 14
    :cond_0
    iget-object v2, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 16
    invoke-static {v2}, Landroidx/media3/extractor/ts/l0;->o(Landroidx/media3/extractor/ts/l0;)I

    .line 19
    move-result v2

    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x1

    .line 22
    if-eq v2, v5, :cond_2

    .line 24
    iget-object v2, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 26
    invoke-static {v2}, Landroidx/media3/extractor/ts/l0;->o(Landroidx/media3/extractor/ts/l0;)I

    .line 29
    move-result v2

    .line 30
    if-eq v2, v3, :cond_2

    .line 32
    iget-object v2, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 34
    invoke-static {v2}, Landroidx/media3/extractor/ts/l0;->j(Landroidx/media3/extractor/ts/l0;)I

    .line 37
    move-result v2

    .line 38
    if-ne v2, v5, :cond_1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    new-instance v2, Landroidx/media3/common/util/c1;

    .line 43
    iget-object v6, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 45
    invoke-static {v6}, Landroidx/media3/extractor/ts/l0;->p(Landroidx/media3/extractor/ts/l0;)Ljava/util/List;

    .line 48
    move-result-object v6

    .line 49
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    move-result-object v6

    .line 53
    check-cast v6, Landroidx/media3/common/util/c1;

    .line 55
    invoke-virtual {v6}, Landroidx/media3/common/util/c1;->d()J

    .line 58
    move-result-wide v6

    .line 59
    invoke-direct {v2, v6, v7}, Landroidx/media3/common/util/c1;-><init>(J)V

    .line 62
    iget-object v6, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 64
    invoke-static {v6}, Landroidx/media3/extractor/ts/l0;->p(Landroidx/media3/extractor/ts/l0;)Ljava/util/List;

    .line 67
    move-result-object v6

    .line 68
    invoke-interface {v6, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    :goto_0
    iget-object v2, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 74
    invoke-static {v2}, Landroidx/media3/extractor/ts/l0;->p(Landroidx/media3/extractor/ts/l0;)Ljava/util/List;

    .line 77
    move-result-object v2

    .line 78
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Landroidx/media3/common/util/c1;

    .line 84
    :goto_1
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->U()I

    .line 87
    move-result v6

    .line 88
    and-int/lit16 v6, v6, 0x80

    .line 90
    if-nez v6, :cond_3

    .line 92
    goto/16 :goto_8

    .line 94
    :cond_3
    invoke-virtual {v1, v5}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 97
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->c0()I

    .line 100
    move-result v6

    .line 101
    const/4 v7, 0x3

    .line 102
    invoke-virtual {v1, v7}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 105
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 107
    invoke-virtual {v1, v8, v3}, Landroidx/media3/common/util/s0;->u(Landroidx/media3/common/util/r0;I)V

    .line 110
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 112
    invoke-virtual {v8, v7}, Landroidx/media3/common/util/r0;->s(I)V

    .line 115
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 117
    iget-object v9, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 119
    const/16 v10, 0xd

    .line 121
    invoke-virtual {v9, v10}, Landroidx/media3/common/util/r0;->h(I)I

    .line 124
    move-result v9

    .line 125
    invoke-static {v8, v9}, Landroidx/media3/extractor/ts/l0;->q(Landroidx/media3/extractor/ts/l0;I)I

    .line 128
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 130
    invoke-virtual {v1, v8, v3}, Landroidx/media3/common/util/s0;->u(Landroidx/media3/common/util/r0;I)V

    .line 133
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 135
    const/4 v9, 0x4

    .line 136
    invoke-virtual {v8, v9}, Landroidx/media3/common/util/r0;->s(I)V

    .line 139
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 141
    const/16 v11, 0xc

    .line 143
    invoke-virtual {v8, v11}, Landroidx/media3/common/util/r0;->h(I)I

    .line 146
    move-result v8

    .line 147
    invoke-virtual {v1, v8}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 150
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 152
    invoke-static {v8}, Landroidx/media3/extractor/ts/l0;->o(Landroidx/media3/extractor/ts/l0;)I

    .line 155
    move-result v8

    .line 156
    const/16 v12, 0x2000

    .line 158
    const/16 v13, 0x15

    .line 160
    if-ne v8, v3, :cond_4

    .line 162
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 164
    invoke-static {v8}, Landroidx/media3/extractor/ts/l0;->r(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/ts/m0;

    .line 167
    move-result-object v8

    .line 168
    if-nez v8, :cond_4

    .line 170
    new-instance v14, Landroidx/media3/extractor/ts/m0$b;

    .line 172
    const/16 v18, 0x0

    .line 174
    sget-object v19, Landroidx/media3/common/util/r1;->f:[B

    .line 176
    const/16 v15, 0x15

    .line 178
    const/16 v16, 0x0

    .line 180
    const/16 v17, 0x0

    .line 182
    invoke-direct/range {v14 .. v19}, Landroidx/media3/extractor/ts/m0$b;-><init>(ILjava/lang/String;ILjava/util/List;[B)V

    .line 185
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 187
    invoke-static {v8}, Landroidx/media3/extractor/ts/l0;->t(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/ts/m0$c;

    .line 190
    move-result-object v15

    .line 191
    invoke-interface {v15, v13, v14}, Landroidx/media3/extractor/ts/m0$c;->a(ILandroidx/media3/extractor/ts/m0$b;)Landroidx/media3/extractor/ts/m0;

    .line 194
    move-result-object v14

    .line 195
    invoke-static {v8, v14}, Landroidx/media3/extractor/ts/l0;->s(Landroidx/media3/extractor/ts/l0;Landroidx/media3/extractor/ts/m0;)Landroidx/media3/extractor/ts/m0;

    .line 198
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 200
    invoke-static {v8}, Landroidx/media3/extractor/ts/l0;->r(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/ts/m0;

    .line 203
    move-result-object v8

    .line 204
    if-eqz v8, :cond_4

    .line 206
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 208
    invoke-static {v8}, Landroidx/media3/extractor/ts/l0;->r(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/ts/m0;

    .line 211
    move-result-object v8

    .line 212
    iget-object v14, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 214
    invoke-static {v14}, Landroidx/media3/extractor/ts/l0;->u(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/u;

    .line 217
    move-result-object v14

    .line 218
    new-instance v15, Landroidx/media3/extractor/ts/m0$e;

    .line 220
    invoke-direct {v15, v6, v13, v12}, Landroidx/media3/extractor/ts/m0$e;-><init>(III)V

    .line 223
    invoke-interface {v8, v2, v14, v15}, Landroidx/media3/extractor/ts/m0;->c(Landroidx/media3/common/util/c1;Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V

    .line 226
    :cond_4
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->b:Landroid/util/SparseArray;

    .line 228
    invoke-virtual {v8}, Landroid/util/SparseArray;->clear()V

    .line 231
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->c:Landroid/util/SparseIntArray;

    .line 233
    invoke-virtual {v8}, Landroid/util/SparseIntArray;->clear()V

    .line 236
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->a()I

    .line 239
    move-result v8

    .line 240
    :goto_2
    if-lez v8, :cond_c

    .line 242
    iget-object v14, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 244
    const/4 v15, 0x5

    .line 245
    invoke-virtual {v1, v14, v15}, Landroidx/media3/common/util/s0;->u(Landroidx/media3/common/util/r0;I)V

    .line 248
    iget-object v14, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 250
    const/16 v4, 0x8

    .line 252
    invoke-virtual {v14, v4}, Landroidx/media3/common/util/r0;->h(I)I

    .line 255
    move-result v4

    .line 256
    iget-object v14, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 258
    invoke-virtual {v14, v7}, Landroidx/media3/common/util/r0;->s(I)V

    .line 261
    iget-object v14, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 263
    invoke-virtual {v14, v10}, Landroidx/media3/common/util/r0;->h(I)I

    .line 266
    move-result v14

    .line 267
    iget-object v7, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 269
    invoke-virtual {v7, v9}, Landroidx/media3/common/util/r0;->s(I)V

    .line 272
    iget-object v7, v0, Landroidx/media3/extractor/ts/l0$d;->a:Landroidx/media3/common/util/r0;

    .line 274
    invoke-virtual {v7, v11}, Landroidx/media3/common/util/r0;->h(I)I

    .line 277
    move-result v7

    .line 278
    invoke-direct {v0, v1, v7}, Landroidx/media3/extractor/ts/l0$d;->b(Landroidx/media3/common/util/s0;I)Landroidx/media3/extractor/ts/m0$b;

    .line 281
    move-result-object v9

    .line 282
    const/4 v10, 0x6

    .line 283
    if-eq v4, v10, :cond_5

    .line 285
    if-ne v4, v15, :cond_6

    .line 287
    :cond_5
    iget v4, v9, Landroidx/media3/extractor/ts/m0$b;->a:I

    .line 289
    :cond_6
    add-int/lit8 v7, v7, 0x5

    .line 291
    sub-int/2addr v8, v7

    .line 292
    iget-object v7, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 294
    invoke-static {v7}, Landroidx/media3/extractor/ts/l0;->o(Landroidx/media3/extractor/ts/l0;)I

    .line 297
    move-result v7

    .line 298
    if-ne v7, v3, :cond_7

    .line 300
    move v7, v4

    .line 301
    goto :goto_3

    .line 302
    :cond_7
    move v7, v14

    .line 303
    :goto_3
    iget-object v10, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 305
    invoke-static {v10}, Landroidx/media3/extractor/ts/l0;->v(Landroidx/media3/extractor/ts/l0;)Landroid/util/SparseBooleanArray;

    .line 308
    move-result-object v10

    .line 309
    invoke-virtual {v10, v7}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 312
    move-result v10

    .line 313
    if-eqz v10, :cond_8

    .line 315
    goto :goto_5

    .line 316
    :cond_8
    iget-object v10, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 318
    invoke-static {v10}, Landroidx/media3/extractor/ts/l0;->o(Landroidx/media3/extractor/ts/l0;)I

    .line 321
    move-result v10

    .line 322
    if-ne v10, v3, :cond_9

    .line 324
    if-ne v4, v13, :cond_9

    .line 326
    iget-object v4, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 328
    invoke-static {v4}, Landroidx/media3/extractor/ts/l0;->r(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/ts/m0;

    .line 331
    move-result-object v4

    .line 332
    goto :goto_4

    .line 333
    :cond_9
    iget-object v10, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 335
    invoke-static {v10}, Landroidx/media3/extractor/ts/l0;->t(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/ts/m0$c;

    .line 338
    move-result-object v10

    .line 339
    invoke-interface {v10, v4, v9}, Landroidx/media3/extractor/ts/m0$c;->a(ILandroidx/media3/extractor/ts/m0$b;)Landroidx/media3/extractor/ts/m0;

    .line 342
    move-result-object v4

    .line 343
    :goto_4
    iget-object v9, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 345
    invoke-static {v9}, Landroidx/media3/extractor/ts/l0;->o(Landroidx/media3/extractor/ts/l0;)I

    .line 348
    move-result v9

    .line 349
    if-ne v9, v3, :cond_a

    .line 351
    iget-object v9, v0, Landroidx/media3/extractor/ts/l0$d;->c:Landroid/util/SparseIntArray;

    .line 353
    invoke-virtual {v9, v7, v12}, Landroid/util/SparseIntArray;->get(II)I

    .line 356
    move-result v9

    .line 357
    if-ge v14, v9, :cond_b

    .line 359
    :cond_a
    iget-object v9, v0, Landroidx/media3/extractor/ts/l0$d;->c:Landroid/util/SparseIntArray;

    .line 361
    invoke-virtual {v9, v7, v14}, Landroid/util/SparseIntArray;->put(II)V

    .line 364
    iget-object v9, v0, Landroidx/media3/extractor/ts/l0$d;->b:Landroid/util/SparseArray;

    .line 366
    invoke-virtual {v9, v7, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 369
    :cond_b
    :goto_5
    const/4 v4, 0x0

    .line 370
    const/4 v7, 0x3

    .line 371
    const/4 v9, 0x4

    .line 372
    const/16 v10, 0xd

    .line 374
    goto/16 :goto_2

    .line 376
    :cond_c
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->c:Landroid/util/SparseIntArray;

    .line 378
    invoke-virtual {v1}, Landroid/util/SparseIntArray;->size()I

    .line 381
    move-result v1

    .line 382
    const/4 v4, 0x0

    .line 383
    :goto_6
    if-ge v4, v1, :cond_f

    .line 385
    iget-object v7, v0, Landroidx/media3/extractor/ts/l0$d;->c:Landroid/util/SparseIntArray;

    .line 387
    invoke-virtual {v7, v4}, Landroid/util/SparseIntArray;->keyAt(I)I

    .line 390
    move-result v7

    .line 391
    iget-object v8, v0, Landroidx/media3/extractor/ts/l0$d;->c:Landroid/util/SparseIntArray;

    .line 393
    invoke-virtual {v8, v4}, Landroid/util/SparseIntArray;->valueAt(I)I

    .line 396
    move-result v8

    .line 397
    iget-object v9, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 399
    invoke-static {v9}, Landroidx/media3/extractor/ts/l0;->v(Landroidx/media3/extractor/ts/l0;)Landroid/util/SparseBooleanArray;

    .line 402
    move-result-object v9

    .line 403
    invoke-virtual {v9, v7, v5}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 406
    iget-object v9, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 408
    invoke-static {v9}, Landroidx/media3/extractor/ts/l0;->w(Landroidx/media3/extractor/ts/l0;)Landroid/util/SparseBooleanArray;

    .line 411
    move-result-object v9

    .line 412
    invoke-virtual {v9, v8, v5}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 415
    iget-object v9, v0, Landroidx/media3/extractor/ts/l0$d;->b:Landroid/util/SparseArray;

    .line 417
    invoke-virtual {v9, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 420
    move-result-object v9

    .line 421
    check-cast v9, Landroidx/media3/extractor/ts/m0;

    .line 423
    if-eqz v9, :cond_e

    .line 425
    iget-object v10, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 427
    invoke-static {v10}, Landroidx/media3/extractor/ts/l0;->r(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/ts/m0;

    .line 430
    move-result-object v10

    .line 431
    if-eq v9, v10, :cond_d

    .line 433
    iget-object v10, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 435
    invoke-static {v10}, Landroidx/media3/extractor/ts/l0;->u(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/u;

    .line 438
    move-result-object v10

    .line 439
    new-instance v11, Landroidx/media3/extractor/ts/m0$e;

    .line 441
    invoke-direct {v11, v6, v7, v12}, Landroidx/media3/extractor/ts/m0$e;-><init>(III)V

    .line 444
    invoke-interface {v9, v2, v10, v11}, Landroidx/media3/extractor/ts/m0;->c(Landroidx/media3/common/util/c1;Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V

    .line 447
    :cond_d
    iget-object v7, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 449
    invoke-static {v7}, Landroidx/media3/extractor/ts/l0;->i(Landroidx/media3/extractor/ts/l0;)Landroid/util/SparseArray;

    .line 452
    move-result-object v7

    .line 453
    invoke-virtual {v7, v8, v9}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 456
    :cond_e
    add-int/lit8 v4, v4, 0x1

    .line 458
    goto :goto_6

    .line 459
    :cond_f
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 461
    invoke-static {v1}, Landroidx/media3/extractor/ts/l0;->o(Landroidx/media3/extractor/ts/l0;)I

    .line 464
    move-result v1

    .line 465
    if-ne v1, v3, :cond_10

    .line 467
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 469
    invoke-static {v1}, Landroidx/media3/extractor/ts/l0;->k(Landroidx/media3/extractor/ts/l0;)Z

    .line 472
    move-result v1

    .line 473
    if-nez v1, :cond_12

    .line 475
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 477
    invoke-static {v1}, Landroidx/media3/extractor/ts/l0;->u(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/u;

    .line 480
    move-result-object v1

    .line 481
    invoke-interface {v1}, Landroidx/media3/extractor/u;->o()V

    .line 484
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 486
    const/4 v2, 0x0

    .line 487
    invoke-static {v1, v2}, Landroidx/media3/extractor/ts/l0;->m(Landroidx/media3/extractor/ts/l0;I)I

    .line 490
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 492
    invoke-static {v1, v5}, Landroidx/media3/extractor/ts/l0;->l(Landroidx/media3/extractor/ts/l0;Z)Z

    .line 495
    return-void

    .line 496
    :cond_10
    const/4 v2, 0x0

    .line 497
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 499
    invoke-static {v1}, Landroidx/media3/extractor/ts/l0;->i(Landroidx/media3/extractor/ts/l0;)Landroid/util/SparseArray;

    .line 502
    move-result-object v1

    .line 503
    iget v3, v0, Landroidx/media3/extractor/ts/l0$d;->d:I

    .line 505
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->remove(I)V

    .line 508
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 510
    invoke-static {v1}, Landroidx/media3/extractor/ts/l0;->o(Landroidx/media3/extractor/ts/l0;)I

    .line 513
    move-result v3

    .line 514
    if-ne v3, v5, :cond_11

    .line 516
    move v4, v2

    .line 517
    goto :goto_7

    .line 518
    :cond_11
    iget-object v2, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 520
    invoke-static {v2}, Landroidx/media3/extractor/ts/l0;->j(Landroidx/media3/extractor/ts/l0;)I

    .line 523
    move-result v2

    .line 524
    add-int/lit8 v4, v2, -0x1

    .line 526
    :goto_7
    invoke-static {v1, v4}, Landroidx/media3/extractor/ts/l0;->m(Landroidx/media3/extractor/ts/l0;I)I

    .line 529
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 531
    invoke-static {v1}, Landroidx/media3/extractor/ts/l0;->j(Landroidx/media3/extractor/ts/l0;)I

    .line 534
    move-result v1

    .line 535
    if-nez v1, :cond_12

    .line 537
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 539
    invoke-static {v1}, Landroidx/media3/extractor/ts/l0;->u(Landroidx/media3/extractor/ts/l0;)Landroidx/media3/extractor/u;

    .line 542
    move-result-object v1

    .line 543
    invoke-interface {v1}, Landroidx/media3/extractor/u;->o()V

    .line 546
    iget-object v1, v0, Landroidx/media3/extractor/ts/l0$d;->e:Landroidx/media3/extractor/ts/l0;

    .line 548
    invoke-static {v1, v5}, Landroidx/media3/extractor/ts/l0;->l(Landroidx/media3/extractor/ts/l0;Z)Z

    .line 551
    :cond_12
    :goto_8
    return-void
.end method

.method public c(Landroidx/media3/common/util/c1;Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.class public Lcom/bumptech/glide/gifdecoder/f;
.super Ljava/lang/Object;
.source "StandardGifDecoder.java"

# interfaces
.implements Lcom/bumptech/glide/gifdecoder/a;


# static fields
.field private static final A:Ljava/lang/String;

.field private static final B:I = 0x1000

.field private static final C:I = -0x1

.field private static final D:I = -0x1

.field private static final E:I = 0x4

.field private static final F:I = 0xff

.field private static final G:I
    .annotation build Landroidx/annotation/l;
    .end annotation
.end field


# instance fields
.field private f:[I
    .annotation build Landroidx/annotation/l;
    .end annotation
.end field

.field private final g:[I
    .annotation build Landroidx/annotation/l;
    .end annotation
.end field

.field private final h:Lcom/bumptech/glide/gifdecoder/a$a;

.field private i:Ljava/nio/ByteBuffer;

.field private j:[B

.field private k:Lcom/bumptech/glide/gifdecoder/d;

.field private l:[S

.field private m:[B

.field private n:[B

.field private o:[B

.field private p:[I
    .annotation build Landroidx/annotation/l;
    .end annotation
.end field

.field private q:I

.field private r:Lcom/bumptech/glide/gifdecoder/c;

.field private s:Landroid/graphics/Bitmap;

.field private t:Z

.field private u:I

.field private v:I

.field private w:I

.field private x:I

.field private y:Ljava/lang/Boolean;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private z:Landroid/graphics/Bitmap$Config;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "f"

    sput-object v0, Lcom/bumptech/glide/gifdecoder/f;->A:Ljava/lang/String;

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/gifdecoder/a$a;)V
    .locals 1
    .param p1    # Lcom/bumptech/glide/gifdecoder/a$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x100

    .line 5
    new-array v0, v0, [I

    iput-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->g:[I

    .line 6
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    iput-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->z:Landroid/graphics/Bitmap$Config;

    .line 7
    iput-object p1, p0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 8
    new-instance p1, Lcom/bumptech/glide/gifdecoder/c;

    invoke-direct {p1}, Lcom/bumptech/glide/gifdecoder/c;-><init>()V

    iput-object p1, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/gifdecoder/a$a;Lcom/bumptech/glide/gifdecoder/c;Ljava/nio/ByteBuffer;)V
    .locals 1
    .param p1    # Lcom/bumptech/glide/gifdecoder/a$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/bumptech/glide/gifdecoder/f;-><init>(Lcom/bumptech/glide/gifdecoder/a$a;Lcom/bumptech/glide/gifdecoder/c;Ljava/nio/ByteBuffer;I)V

    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/gifdecoder/a$a;Lcom/bumptech/glide/gifdecoder/c;Ljava/nio/ByteBuffer;I)V
    .locals 0
    .param p1    # Lcom/bumptech/glide/gifdecoder/a$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/bumptech/glide/gifdecoder/f;-><init>(Lcom/bumptech/glide/gifdecoder/a$a;)V

    .line 3
    invoke-virtual {p0, p2, p3, p4}, Lcom/bumptech/glide/gifdecoder/f;->n(Lcom/bumptech/glide/gifdecoder/c;Ljava/nio/ByteBuffer;I)V

    return-void
.end method

.method private p(III)I
    .locals 9
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, p1

    .line 3
    move v2, v0

    .line 4
    move v3, v2

    .line 5
    move v4, v3

    .line 6
    move v5, v4

    .line 7
    move v6, v5

    .line 8
    :goto_0
    iget v7, p0, Lcom/bumptech/glide/gifdecoder/f;->v:I

    .line 10
    add-int/2addr v7, p1

    .line 11
    if-ge v1, v7, :cond_1

    .line 13
    iget-object v7, p0, Lcom/bumptech/glide/gifdecoder/f;->o:[B

    .line 15
    array-length v8, v7

    .line 16
    if-ge v1, v8, :cond_1

    .line 18
    if-ge v1, p2, :cond_1

    .line 20
    aget-byte v7, v7, v1

    .line 22
    and-int/lit16 v7, v7, 0xff

    .line 24
    iget-object v8, p0, Lcom/bumptech/glide/gifdecoder/f;->f:[I

    .line 26
    aget v7, v8, v7

    .line 28
    if-eqz v7, :cond_0

    .line 30
    shr-int/lit8 v8, v7, 0x18

    .line 32
    and-int/lit16 v8, v8, 0xff

    .line 34
    add-int/2addr v2, v8

    .line 35
    shr-int/lit8 v8, v7, 0x10

    .line 37
    and-int/lit16 v8, v8, 0xff

    .line 39
    add-int/2addr v3, v8

    .line 40
    shr-int/lit8 v8, v7, 0x8

    .line 42
    and-int/lit16 v8, v8, 0xff

    .line 44
    add-int/2addr v4, v8

    .line 45
    and-int/lit16 v7, v7, 0xff

    .line 47
    add-int/2addr v5, v7

    .line 48
    add-int/lit8 v6, v6, 0x1

    .line 50
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    add-int/2addr p1, p3

    .line 54
    move p3, p1

    .line 55
    :goto_1
    iget v1, p0, Lcom/bumptech/glide/gifdecoder/f;->v:I

    .line 57
    add-int/2addr v1, p1

    .line 58
    if-ge p3, v1, :cond_3

    .line 60
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->o:[B

    .line 62
    array-length v7, v1

    .line 63
    if-ge p3, v7, :cond_3

    .line 65
    if-ge p3, p2, :cond_3

    .line 67
    aget-byte v1, v1, p3

    .line 69
    and-int/lit16 v1, v1, 0xff

    .line 71
    iget-object v7, p0, Lcom/bumptech/glide/gifdecoder/f;->f:[I

    .line 73
    aget v1, v7, v1

    .line 75
    if-eqz v1, :cond_2

    .line 77
    shr-int/lit8 v7, v1, 0x18

    .line 79
    and-int/lit16 v7, v7, 0xff

    .line 81
    add-int/2addr v2, v7

    .line 82
    shr-int/lit8 v7, v1, 0x10

    .line 84
    and-int/lit16 v7, v7, 0xff

    .line 86
    add-int/2addr v3, v7

    .line 87
    shr-int/lit8 v7, v1, 0x8

    .line 89
    and-int/lit16 v7, v7, 0xff

    .line 91
    add-int/2addr v4, v7

    .line 92
    and-int/lit16 v1, v1, 0xff

    .line 94
    add-int/2addr v5, v1

    .line 95
    add-int/lit8 v6, v6, 0x1

    .line 97
    :cond_2
    add-int/lit8 p3, p3, 0x1

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    if-nez v6, :cond_4

    .line 102
    return v0

    .line 103
    :cond_4
    div-int/2addr v2, v6

    .line 104
    shl-int/lit8 p1, v2, 0x18

    .line 106
    div-int/2addr v3, v6

    .line 107
    shl-int/lit8 p2, v3, 0x10

    .line 109
    or-int/2addr p1, p2

    .line 110
    div-int/2addr v4, v6

    .line 111
    shl-int/lit8 p2, v4, 0x8

    .line 113
    or-int/2addr p1, p2

    .line 114
    div-int/2addr v5, v6

    .line 115
    or-int/2addr p1, v5

    .line 116
    return p1
.end method

.method private q(Lcom/bumptech/glide/gifdecoder/b;)V
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-object v2, v0, Lcom/bumptech/glide/gifdecoder/f;->p:[I

    .line 7
    iget v3, v1, Lcom/bumptech/glide/gifdecoder/b;->d:I

    .line 9
    iget v4, v0, Lcom/bumptech/glide/gifdecoder/f;->v:I

    .line 11
    div-int/2addr v3, v4

    .line 12
    iget v5, v1, Lcom/bumptech/glide/gifdecoder/b;->b:I

    .line 14
    div-int/2addr v5, v4

    .line 15
    iget v6, v1, Lcom/bumptech/glide/gifdecoder/b;->c:I

    .line 17
    div-int/2addr v6, v4

    .line 18
    iget v7, v1, Lcom/bumptech/glide/gifdecoder/b;->a:I

    .line 20
    div-int/2addr v7, v4

    .line 21
    iget v8, v0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 23
    if-nez v8, :cond_0

    .line 25
    const/4 v8, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v8, 0x0

    .line 28
    :goto_0
    iget v11, v0, Lcom/bumptech/glide/gifdecoder/f;->x:I

    .line 30
    iget v12, v0, Lcom/bumptech/glide/gifdecoder/f;->w:I

    .line 32
    iget-object v13, v0, Lcom/bumptech/glide/gifdecoder/f;->o:[B

    .line 34
    iget-object v14, v0, Lcom/bumptech/glide/gifdecoder/f;->f:[I

    .line 36
    iget-object v15, v0, Lcom/bumptech/glide/gifdecoder/f;->y:Ljava/lang/Boolean;

    .line 38
    const/16 v16, 0x8

    .line 40
    const/4 v9, 0x0

    .line 41
    const/4 v10, 0x0

    .line 42
    const/16 v18, 0x1

    .line 44
    :goto_1
    if-ge v10, v3, :cond_f

    .line 46
    move-object/from16 v19, v2

    .line 48
    iget-boolean v2, v1, Lcom/bumptech/glide/gifdecoder/b;->e:Z

    .line 50
    if-eqz v2, :cond_5

    .line 52
    if-lt v9, v3, :cond_4

    .line 54
    add-int/lit8 v2, v18, 0x1

    .line 56
    move/from16 v20, v3

    .line 58
    const/4 v3, 0x2

    .line 59
    if-eq v2, v3, :cond_3

    .line 61
    const/4 v3, 0x3

    .line 62
    if-eq v2, v3, :cond_2

    .line 64
    const/4 v3, 0x4

    .line 65
    if-eq v2, v3, :cond_1

    .line 67
    move/from16 v18, v2

    .line 69
    goto :goto_2

    .line 70
    :cond_1
    move/from16 v18, v2

    .line 72
    const/4 v9, 0x1

    .line 73
    const/16 v16, 0x2

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    const/4 v3, 0x4

    .line 77
    move/from16 v18, v2

    .line 79
    move/from16 v16, v3

    .line 81
    const/4 v9, 0x2

    .line 82
    goto :goto_2

    .line 83
    :cond_3
    const/4 v3, 0x4

    .line 84
    move/from16 v18, v2

    .line 86
    move v9, v3

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    move/from16 v20, v3

    .line 90
    :goto_2
    add-int v2, v9, v16

    .line 92
    goto :goto_3

    .line 93
    :cond_5
    move/from16 v20, v3

    .line 95
    move v2, v9

    .line 96
    move v9, v10

    .line 97
    :goto_3
    add-int/2addr v9, v5

    .line 98
    const/4 v3, 0x1

    .line 99
    if-ne v4, v3, :cond_6

    .line 101
    move/from16 v17, v3

    .line 103
    goto :goto_4

    .line 104
    :cond_6
    const/16 v17, 0x0

    .line 106
    :goto_4
    if-ge v9, v12, :cond_d

    .line 108
    mul-int/2addr v9, v11

    .line 109
    add-int v3, v9, v7

    .line 111
    move/from16 v21, v2

    .line 113
    add-int v2, v3, v6

    .line 115
    add-int/2addr v9, v11

    .line 116
    if-ge v9, v2, :cond_7

    .line 118
    move v2, v9

    .line 119
    :cond_7
    mul-int v9, v10, v4

    .line 121
    move/from16 v22, v5

    .line 123
    iget v5, v1, Lcom/bumptech/glide/gifdecoder/b;->c:I

    .line 125
    mul-int/2addr v9, v5

    .line 126
    if-eqz v17, :cond_a

    .line 128
    :goto_5
    if-ge v3, v2, :cond_e

    .line 130
    aget-byte v5, v13, v9

    .line 132
    and-int/lit16 v5, v5, 0xff

    .line 134
    aget v5, v14, v5

    .line 136
    if-eqz v5, :cond_8

    .line 138
    aput v5, v19, v3

    .line 140
    goto :goto_6

    .line 141
    :cond_8
    if-eqz v8, :cond_9

    .line 143
    if-nez v15, :cond_9

    .line 145
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 147
    move-object v15, v5

    .line 148
    :cond_9
    :goto_6
    add-int/2addr v9, v4

    .line 149
    add-int/lit8 v3, v3, 0x1

    .line 151
    goto :goto_5

    .line 152
    :cond_a
    invoke-static {v2, v3, v4, v9}, Landroidx/compose/foundation/text/u4;->a(IIII)I

    .line 155
    move-result v5

    .line 156
    :goto_7
    if-ge v3, v2, :cond_e

    .line 158
    move/from16 v17, v2

    .line 160
    iget v2, v1, Lcom/bumptech/glide/gifdecoder/b;->c:I

    .line 162
    invoke-direct {v0, v9, v5, v2}, Lcom/bumptech/glide/gifdecoder/f;->p(III)I

    .line 165
    move-result v2

    .line 166
    if-eqz v2, :cond_b

    .line 168
    aput v2, v19, v3

    .line 170
    goto :goto_8

    .line 171
    :cond_b
    if-eqz v8, :cond_c

    .line 173
    if-nez v15, :cond_c

    .line 175
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 177
    move-object v15, v2

    .line 178
    :cond_c
    :goto_8
    add-int/2addr v9, v4

    .line 179
    add-int/lit8 v3, v3, 0x1

    .line 181
    move/from16 v2, v17

    .line 183
    goto :goto_7

    .line 184
    :cond_d
    move/from16 v21, v2

    .line 186
    move/from16 v22, v5

    .line 188
    :cond_e
    add-int/lit8 v10, v10, 0x1

    .line 190
    move-object/from16 v2, v19

    .line 192
    move/from16 v3, v20

    .line 194
    move/from16 v9, v21

    .line 196
    move/from16 v5, v22

    .line 198
    goto/16 :goto_1

    .line 200
    :cond_f
    iget-object v1, v0, Lcom/bumptech/glide/gifdecoder/f;->y:Ljava/lang/Boolean;

    .line 202
    if-nez v1, :cond_11

    .line 204
    if-nez v15, :cond_10

    .line 206
    const/4 v10, 0x0

    .line 207
    goto :goto_9

    .line 208
    :cond_10
    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    .line 211
    move-result v10

    .line 212
    :goto_9
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 215
    move-result-object v1

    .line 216
    iput-object v1, v0, Lcom/bumptech/glide/gifdecoder/f;->y:Ljava/lang/Boolean;

    .line 218
    :cond_11
    return-void
.end method

.method private r(Lcom/bumptech/glide/gifdecoder/b;)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-object v2, v0, Lcom/bumptech/glide/gifdecoder/f;->p:[I

    .line 7
    iget v3, v1, Lcom/bumptech/glide/gifdecoder/b;->d:I

    .line 9
    iget v4, v1, Lcom/bumptech/glide/gifdecoder/b;->b:I

    .line 11
    iget v5, v1, Lcom/bumptech/glide/gifdecoder/b;->c:I

    .line 13
    iget v6, v1, Lcom/bumptech/glide/gifdecoder/b;->a:I

    .line 15
    iget v7, v0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 17
    if-nez v7, :cond_0

    .line 19
    const/4 v7, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v7, 0x0

    .line 22
    :goto_0
    iget v10, v0, Lcom/bumptech/glide/gifdecoder/f;->x:I

    .line 24
    iget-object v11, v0, Lcom/bumptech/glide/gifdecoder/f;->o:[B

    .line 26
    iget-object v12, v0, Lcom/bumptech/glide/gifdecoder/f;->f:[I

    .line 28
    const/4 v14, 0x0

    .line 29
    const/4 v15, -0x1

    .line 30
    :goto_1
    if-ge v14, v3, :cond_5

    .line 32
    add-int v16, v14, v4

    .line 34
    mul-int v16, v16, v10

    .line 36
    add-int v17, v16, v6

    .line 38
    add-int v8, v17, v5

    .line 40
    add-int v9, v16, v10

    .line 42
    if-ge v9, v8, :cond_1

    .line 44
    move v8, v9

    .line 45
    :cond_1
    iget v9, v1, Lcom/bumptech/glide/gifdecoder/b;->c:I

    .line 47
    mul-int/2addr v9, v14

    .line 48
    move/from16 v13, v17

    .line 50
    :goto_2
    if-ge v13, v8, :cond_4

    .line 52
    aget-byte v1, v11, v9

    .line 54
    move-object/from16 v17, v2

    .line 56
    and-int/lit16 v2, v1, 0xff

    .line 58
    if-eq v2, v15, :cond_3

    .line 60
    aget v2, v12, v2

    .line 62
    if-eqz v2, :cond_2

    .line 64
    aput v2, v17, v13

    .line 66
    goto :goto_3

    .line 67
    :cond_2
    move v15, v1

    .line 68
    :cond_3
    :goto_3
    add-int/lit8 v9, v9, 0x1

    .line 70
    add-int/lit8 v13, v13, 0x1

    .line 72
    move-object/from16 v1, p1

    .line 74
    move-object/from16 v2, v17

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    move-object/from16 v17, v2

    .line 79
    add-int/lit8 v14, v14, 0x1

    .line 81
    move-object/from16 v1, p1

    .line 83
    goto :goto_1

    .line 84
    :cond_5
    iget-object v1, v0, Lcom/bumptech/glide/gifdecoder/f;->y:Ljava/lang/Boolean;

    .line 86
    if-eqz v1, :cond_6

    .line 88
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_7

    .line 94
    :cond_6
    iget-object v1, v0, Lcom/bumptech/glide/gifdecoder/f;->y:Ljava/lang/Boolean;

    .line 96
    if-nez v1, :cond_8

    .line 98
    if-eqz v7, :cond_8

    .line 100
    const/4 v1, -0x1

    .line 101
    if-eq v15, v1, :cond_8

    .line 103
    :cond_7
    const/4 v8, 0x1

    .line 104
    goto :goto_4

    .line 105
    :cond_8
    const/4 v8, 0x0

    .line 106
    :goto_4
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 109
    move-result-object v1

    .line 110
    iput-object v1, v0, Lcom/bumptech/glide/gifdecoder/f;->y:Ljava/lang/Boolean;

    .line 112
    return-void
.end method

.method private s(Lcom/bumptech/glide/gifdecoder/b;)V
    .locals 28

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    if-eqz v1, :cond_0

    .line 7
    iget-object v2, v0, Lcom/bumptech/glide/gifdecoder/f;->i:Ljava/nio/ByteBuffer;

    .line 9
    iget v3, v1, Lcom/bumptech/glide/gifdecoder/b;->j:I

    .line 11
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 14
    :cond_0
    if-nez v1, :cond_1

    .line 16
    iget-object v1, v0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 18
    iget v2, v1, Lcom/bumptech/glide/gifdecoder/c;->f:I

    .line 20
    iget v1, v1, Lcom/bumptech/glide/gifdecoder/c;->g:I

    .line 22
    :goto_0
    mul-int/2addr v2, v1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget v2, v1, Lcom/bumptech/glide/gifdecoder/b;->c:I

    .line 26
    iget v1, v1, Lcom/bumptech/glide/gifdecoder/b;->d:I

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v1, v0, Lcom/bumptech/glide/gifdecoder/f;->o:[B

    .line 31
    if-eqz v1, :cond_2

    .line 33
    array-length v1, v1

    .line 34
    if-ge v1, v2, :cond_3

    .line 36
    :cond_2
    iget-object v1, v0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 38
    invoke-interface {v1, v2}, Lcom/bumptech/glide/gifdecoder/a$a;->a(I)[B

    .line 41
    move-result-object v1

    .line 42
    iput-object v1, v0, Lcom/bumptech/glide/gifdecoder/f;->o:[B

    .line 44
    :cond_3
    iget-object v1, v0, Lcom/bumptech/glide/gifdecoder/f;->o:[B

    .line 46
    iget-object v3, v0, Lcom/bumptech/glide/gifdecoder/f;->l:[S

    .line 48
    const/16 v4, 0x1000

    .line 50
    if-nez v3, :cond_4

    .line 52
    new-array v3, v4, [S

    .line 54
    iput-object v3, v0, Lcom/bumptech/glide/gifdecoder/f;->l:[S

    .line 56
    :cond_4
    iget-object v3, v0, Lcom/bumptech/glide/gifdecoder/f;->l:[S

    .line 58
    iget-object v5, v0, Lcom/bumptech/glide/gifdecoder/f;->m:[B

    .line 60
    if-nez v5, :cond_5

    .line 62
    new-array v5, v4, [B

    .line 64
    iput-object v5, v0, Lcom/bumptech/glide/gifdecoder/f;->m:[B

    .line 66
    :cond_5
    iget-object v5, v0, Lcom/bumptech/glide/gifdecoder/f;->m:[B

    .line 68
    iget-object v6, v0, Lcom/bumptech/glide/gifdecoder/f;->n:[B

    .line 70
    if-nez v6, :cond_6

    .line 72
    const/16 v6, 0x1001

    .line 74
    new-array v6, v6, [B

    .line 76
    iput-object v6, v0, Lcom/bumptech/glide/gifdecoder/f;->n:[B

    .line 78
    :cond_6
    iget-object v6, v0, Lcom/bumptech/glide/gifdecoder/f;->n:[B

    .line 80
    invoke-direct {v0}, Lcom/bumptech/glide/gifdecoder/f;->w()I

    .line 83
    move-result v7

    .line 84
    const/4 v8, 0x1

    .line 85
    shl-int v9, v8, v7

    .line 87
    add-int/lit8 v10, v9, 0x1

    .line 89
    add-int/lit8 v11, v9, 0x2

    .line 91
    add-int/2addr v7, v8

    .line 92
    shl-int v12, v8, v7

    .line 94
    sub-int/2addr v12, v8

    .line 95
    const/4 v13, 0x0

    .line 96
    move v14, v13

    .line 97
    :goto_2
    if-ge v14, v9, :cond_7

    .line 99
    aput-short v13, v3, v14

    .line 101
    int-to-byte v15, v14

    .line 102
    aput-byte v15, v5, v14

    .line 104
    add-int/lit8 v14, v14, 0x1

    .line 106
    goto :goto_2

    .line 107
    :cond_7
    iget-object v14, v0, Lcom/bumptech/glide/gifdecoder/f;->j:[B

    .line 109
    const/4 v15, -0x1

    .line 110
    move/from16 v23, v7

    .line 112
    move/from16 p1, v8

    .line 114
    move/from16 v21, v11

    .line 116
    move/from16 v22, v12

    .line 118
    move v8, v13

    .line 119
    move/from16 v16, v8

    .line 121
    move/from16 v17, v16

    .line 123
    move/from16 v18, v17

    .line 125
    move/from16 v19, v18

    .line 127
    move/from16 v20, v19

    .line 129
    move/from16 v25, v20

    .line 131
    move/from16 v26, v25

    .line 133
    move/from16 v24, v15

    .line 135
    :goto_3
    if-ge v8, v2, :cond_8

    .line 137
    if-nez v16, :cond_a

    .line 139
    invoke-direct {v0}, Lcom/bumptech/glide/gifdecoder/f;->v()I

    .line 142
    move-result v16

    .line 143
    if-gtz v16, :cond_9

    .line 145
    const/4 v3, 0x3

    .line 146
    iput v3, v0, Lcom/bumptech/glide/gifdecoder/f;->u:I

    .line 148
    :cond_8
    move v0, v13

    .line 149
    move/from16 v13, v20

    .line 151
    goto/16 :goto_8

    .line 153
    :cond_9
    move/from16 v17, v13

    .line 155
    :cond_a
    aget-byte v13, v14, v17

    .line 157
    and-int/lit16 v13, v13, 0xff

    .line 159
    shl-int v13, v13, v18

    .line 161
    add-int v19, v19, v13

    .line 163
    add-int/lit8 v18, v18, 0x8

    .line 165
    add-int/lit8 v17, v17, 0x1

    .line 167
    add-int/lit8 v16, v16, -0x1

    .line 169
    move/from16 v13, v18

    .line 171
    move/from16 v4, v21

    .line 173
    move/from16 v15, v23

    .line 175
    move/from16 v0, v24

    .line 177
    move-object/from16 v23, v3

    .line 179
    move/from16 v3, v25

    .line 181
    :goto_4
    move-object/from16 v24, v5

    .line 183
    if-lt v13, v15, :cond_12

    .line 185
    and-int v5, v19, v22

    .line 187
    shr-int v19, v19, v15

    .line 189
    sub-int/2addr v13, v15

    .line 190
    if-ne v5, v9, :cond_b

    .line 192
    move v15, v7

    .line 193
    move v4, v11

    .line 194
    move/from16 v22, v12

    .line 196
    move-object/from16 v5, v24

    .line 198
    const/4 v0, -0x1

    .line 199
    goto :goto_4

    .line 200
    :cond_b
    if-ne v5, v10, :cond_c

    .line 202
    move/from16 v25, v3

    .line 204
    move/from16 v21, v4

    .line 206
    :goto_5
    move/from16 v18, v13

    .line 208
    move-object/from16 v3, v23

    .line 210
    move-object/from16 v5, v24

    .line 212
    const/16 v4, 0x1000

    .line 214
    const/4 v13, 0x0

    .line 215
    move/from16 v24, v0

    .line 217
    move/from16 v23, v15

    .line 219
    const/4 v15, -0x1

    .line 220
    move-object/from16 v0, p0

    .line 222
    goto :goto_3

    .line 223
    :cond_c
    move-object/from16 v25, v6

    .line 225
    const/4 v6, -0x1

    .line 226
    if-ne v0, v6, :cond_d

    .line 228
    aget-byte v0, v24, v5

    .line 230
    aput-byte v0, v1, v20

    .line 232
    add-int/lit8 v20, v20, 0x1

    .line 234
    add-int/lit8 v8, v8, 0x1

    .line 236
    move v0, v5

    .line 237
    move v3, v0

    .line 238
    move-object/from16 v5, v24

    .line 240
    move-object/from16 v6, v25

    .line 242
    goto :goto_4

    .line 243
    :cond_d
    if-lt v5, v4, :cond_e

    .line 245
    int-to-byte v3, v3

    .line 246
    aput-byte v3, v25, v26

    .line 248
    add-int/lit8 v26, v26, 0x1

    .line 250
    move v3, v0

    .line 251
    goto :goto_6

    .line 252
    :cond_e
    move v3, v5

    .line 253
    :goto_6
    if-lt v3, v9, :cond_f

    .line 255
    aget-byte v21, v24, v3

    .line 257
    aput-byte v21, v25, v26

    .line 259
    add-int/lit8 v26, v26, 0x1

    .line 261
    aget-short v3, v23, v3

    .line 263
    goto :goto_6

    .line 264
    :cond_f
    aget-byte v3, v24, v3

    .line 266
    and-int/lit16 v3, v3, 0xff

    .line 268
    int-to-byte v6, v3

    .line 269
    aput-byte v6, v1, v20

    .line 271
    :goto_7
    add-int/lit8 v20, v20, 0x1

    .line 273
    add-int/lit8 v8, v8, 0x1

    .line 275
    if-lez v26, :cond_10

    .line 277
    add-int/lit8 v26, v26, -0x1

    .line 279
    aget-byte v27, v25, v26

    .line 281
    aput-byte v27, v1, v20

    .line 283
    goto :goto_7

    .line 284
    :cond_10
    move/from16 v27, v3

    .line 286
    const/16 v3, 0x1000

    .line 288
    if-ge v4, v3, :cond_11

    .line 290
    int-to-short v0, v0

    .line 291
    aput-short v0, v23, v4

    .line 293
    aput-byte v6, v24, v4

    .line 295
    add-int/lit8 v4, v4, 0x1

    .line 297
    and-int v0, v4, v22

    .line 299
    if-nez v0, :cond_11

    .line 301
    if-ge v4, v3, :cond_11

    .line 303
    add-int/lit8 v15, v15, 0x1

    .line 305
    add-int v22, v22, v4

    .line 307
    :cond_11
    move v0, v5

    .line 308
    move-object/from16 v5, v24

    .line 310
    move-object/from16 v6, v25

    .line 312
    move/from16 v3, v27

    .line 314
    goto/16 :goto_4

    .line 316
    :cond_12
    move v5, v3

    .line 317
    move/from16 v21, v4

    .line 319
    move/from16 v25, v5

    .line 321
    goto :goto_5

    .line 322
    :goto_8
    invoke-static {v1, v13, v2, v0}, Ljava/util/Arrays;->fill([BIIB)V

    .line 325
    return-void
.end method

.method private t()Lcom/bumptech/glide/gifdecoder/d;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->k:Lcom/bumptech/glide/gifdecoder/d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lcom/bumptech/glide/gifdecoder/d;

    .line 7
    invoke-direct {v0}, Lcom/bumptech/glide/gifdecoder/d;-><init>()V

    .line 10
    iput-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->k:Lcom/bumptech/glide/gifdecoder/d;

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->k:Lcom/bumptech/glide/gifdecoder/d;

    .line 14
    return-object v0
.end method

.method private u()Landroid/graphics/Bitmap;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->y:Ljava/lang/Boolean;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->z:Landroid/graphics/Bitmap$Config;

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 17
    :goto_1
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 19
    iget v2, p0, Lcom/bumptech/glide/gifdecoder/f;->x:I

    .line 21
    iget v3, p0, Lcom/bumptech/glide/gifdecoder/f;->w:I

    .line 23
    invoke-interface {v1, v2, v3, v0}, Lcom/bumptech/glide/gifdecoder/a$a;->b(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {v0, v1}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 31
    return-object v0
.end method

.method private v()I
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/gifdecoder/f;->w()I

    .line 4
    move-result v0

    .line 5
    if-gtz v0, :cond_0

    .line 7
    return v0

    .line 8
    :cond_0
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->i:Ljava/nio/ByteBuffer;

    .line 10
    iget-object v2, p0, Lcom/bumptech/glide/gifdecoder/f;->j:[B

    .line 12
    invoke-virtual {v1}, Ljava/nio/Buffer;->remaining()I

    .line 15
    move-result v3

    .line 16
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 19
    move-result v3

    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-virtual {v1, v2, v4, v3}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 24
    return v0
.end method

.method private w()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->i:Ljava/nio/ByteBuffer;

    .line 3
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->get()B

    .line 6
    move-result v0

    .line 7
    and-int/lit16 v0, v0, 0xff

    .line 9
    return v0
.end method

.method private x(Lcom/bumptech/glide/gifdecoder/b;Lcom/bumptech/glide/gifdecoder/b;)Landroid/graphics/Bitmap;
    .locals 8

    .prologue
    .line 1
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->p:[I

    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p2, :cond_1

    .line 6
    iget-object v2, p0, Lcom/bumptech/glide/gifdecoder/f;->s:Landroid/graphics/Bitmap;

    .line 8
    if-eqz v2, :cond_0

    .line 10
    iget-object v3, p0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 12
    invoke-interface {v3, v2}, Lcom/bumptech/glide/gifdecoder/a$a;->c(Landroid/graphics/Bitmap;)V

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    iput-object v2, p0, Lcom/bumptech/glide/gifdecoder/f;->s:Landroid/graphics/Bitmap;

    .line 18
    invoke-static {v1, v0}, Ljava/util/Arrays;->fill([II)V

    .line 21
    :cond_1
    const/4 v2, 0x3

    .line 22
    if-eqz p2, :cond_2

    .line 24
    iget v3, p2, Lcom/bumptech/glide/gifdecoder/b;->g:I

    .line 26
    if-ne v3, v2, :cond_2

    .line 28
    iget-object v3, p0, Lcom/bumptech/glide/gifdecoder/f;->s:Landroid/graphics/Bitmap;

    .line 30
    if-nez v3, :cond_2

    .line 32
    invoke-static {v1, v0}, Ljava/util/Arrays;->fill([II)V

    .line 35
    :cond_2
    if-eqz p2, :cond_7

    .line 37
    iget v3, p2, Lcom/bumptech/glide/gifdecoder/b;->g:I

    .line 39
    if-lez v3, :cond_7

    .line 41
    const/4 v4, 0x2

    .line 42
    if-ne v3, v4, :cond_6

    .line 44
    iget-boolean v2, p1, Lcom/bumptech/glide/gifdecoder/b;->f:Z

    .line 46
    if-nez v2, :cond_4

    .line 48
    iget-object v2, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 50
    iget v3, v2, Lcom/bumptech/glide/gifdecoder/c;->l:I

    .line 52
    iget-object v4, p1, Lcom/bumptech/glide/gifdecoder/b;->k:[I

    .line 54
    if-eqz v4, :cond_3

    .line 56
    iget v2, v2, Lcom/bumptech/glide/gifdecoder/c;->j:I

    .line 58
    iget v4, p1, Lcom/bumptech/glide/gifdecoder/b;->h:I

    .line 60
    if-ne v2, v4, :cond_3

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    move v0, v3

    .line 64
    :cond_4
    :goto_0
    iget v2, p2, Lcom/bumptech/glide/gifdecoder/b;->d:I

    .line 66
    iget v3, p0, Lcom/bumptech/glide/gifdecoder/f;->v:I

    .line 68
    div-int/2addr v2, v3

    .line 69
    iget v4, p2, Lcom/bumptech/glide/gifdecoder/b;->b:I

    .line 71
    div-int/2addr v4, v3

    .line 72
    iget v5, p2, Lcom/bumptech/glide/gifdecoder/b;->c:I

    .line 74
    div-int/2addr v5, v3

    .line 75
    iget p2, p2, Lcom/bumptech/glide/gifdecoder/b;->a:I

    .line 77
    div-int/2addr p2, v3

    .line 78
    iget v3, p0, Lcom/bumptech/glide/gifdecoder/f;->x:I

    .line 80
    mul-int/2addr v4, v3

    .line 81
    add-int/2addr v4, p2

    .line 82
    mul-int/2addr v2, v3

    .line 83
    add-int/2addr v2, v4

    .line 84
    :goto_1
    if-ge v4, v2, :cond_7

    .line 86
    add-int p2, v4, v5

    .line 88
    move v3, v4

    .line 89
    :goto_2
    if-ge v3, p2, :cond_5

    .line 91
    aput v0, v1, v3

    .line 93
    add-int/lit8 v3, v3, 0x1

    .line 95
    goto :goto_2

    .line 96
    :cond_5
    iget p2, p0, Lcom/bumptech/glide/gifdecoder/f;->x:I

    .line 98
    add-int/2addr v4, p2

    .line 99
    goto :goto_1

    .line 100
    :cond_6
    if-ne v3, v2, :cond_7

    .line 102
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->s:Landroid/graphics/Bitmap;

    .line 104
    if-eqz v0, :cond_7

    .line 106
    iget v3, p0, Lcom/bumptech/glide/gifdecoder/f;->x:I

    .line 108
    const/4 v5, 0x0

    .line 109
    iget v7, p0, Lcom/bumptech/glide/gifdecoder/f;->w:I

    .line 111
    const/4 v2, 0x0

    .line 112
    const/4 v4, 0x0

    .line 113
    move v6, v3

    .line 114
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 117
    :cond_7
    invoke-direct {p0, p1}, Lcom/bumptech/glide/gifdecoder/f;->s(Lcom/bumptech/glide/gifdecoder/b;)V

    .line 120
    iget-boolean p2, p1, Lcom/bumptech/glide/gifdecoder/b;->e:Z

    .line 122
    const/4 v0, 0x1

    .line 123
    if-nez p2, :cond_9

    .line 125
    iget p2, p0, Lcom/bumptech/glide/gifdecoder/f;->v:I

    .line 127
    if-eq p2, v0, :cond_8

    .line 129
    goto :goto_3

    .line 130
    :cond_8
    invoke-direct {p0, p1}, Lcom/bumptech/glide/gifdecoder/f;->r(Lcom/bumptech/glide/gifdecoder/b;)V

    .line 133
    goto :goto_4

    .line 134
    :cond_9
    :goto_3
    invoke-direct {p0, p1}, Lcom/bumptech/glide/gifdecoder/f;->q(Lcom/bumptech/glide/gifdecoder/b;)V

    .line 137
    :goto_4
    iget-boolean p2, p0, Lcom/bumptech/glide/gifdecoder/f;->t:Z

    .line 139
    if-eqz p2, :cond_c

    .line 141
    iget p1, p1, Lcom/bumptech/glide/gifdecoder/b;->g:I

    .line 143
    if-eqz p1, :cond_a

    .line 145
    if-ne p1, v0, :cond_c

    .line 147
    :cond_a
    iget-object p1, p0, Lcom/bumptech/glide/gifdecoder/f;->s:Landroid/graphics/Bitmap;

    .line 149
    if-nez p1, :cond_b

    .line 151
    invoke-direct {p0}, Lcom/bumptech/glide/gifdecoder/f;->u()Landroid/graphics/Bitmap;

    .line 154
    move-result-object p1

    .line 155
    iput-object p1, p0, Lcom/bumptech/glide/gifdecoder/f;->s:Landroid/graphics/Bitmap;

    .line 157
    :cond_b
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->s:Landroid/graphics/Bitmap;

    .line 159
    iget v3, p0, Lcom/bumptech/glide/gifdecoder/f;->x:I

    .line 161
    const/4 v5, 0x0

    .line 162
    iget v7, p0, Lcom/bumptech/glide/gifdecoder/f;->w:I

    .line 164
    const/4 v2, 0x0

    .line 165
    const/4 v4, 0x0

    .line 166
    move v6, v3

    .line 167
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 170
    :cond_c
    invoke-direct {p0}, Lcom/bumptech/glide/gifdecoder/f;->u()Landroid/graphics/Bitmap;

    .line 173
    move-result-object v0

    .line 174
    iget v3, p0, Lcom/bumptech/glide/gifdecoder/f;->x:I

    .line 176
    const/4 v5, 0x0

    .line 177
    iget v7, p0, Lcom/bumptech/glide/gifdecoder/f;->w:I

    .line 179
    const/4 v2, 0x0

    .line 180
    const/4 v4, 0x0

    .line 181
    move v6, v3

    .line 182
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 185
    return-object v0
.end method


# virtual methods
.method public a(Ljava/io/InputStream;I)I
    .locals 5
    .param p1    # Ljava/io/InputStream;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    const/16 v0, 0x4000

    .line 5
    if-lez p2, :cond_0

    .line 7
    add-int/lit16 p2, p2, 0x1000

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p2, v0

    .line 11
    :goto_0
    :try_start_0
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 13
    invoke-direct {v1, p2}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 16
    new-array p2, v0, [B

    .line 18
    :goto_1
    const/4 v2, 0x0

    .line 19
    invoke-virtual {p1, p2, v2, v0}, Ljava/io/InputStream;->read([BII)I

    .line 22
    move-result v3

    .line 23
    const/4 v4, -0x1

    .line 24
    if-eq v3, v4, :cond_1

    .line 26
    invoke-virtual {v1, p2, v2, v3}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {v1}, Ljava/io/OutputStream;->flush()V

    .line 33
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p0, p2}, Lcom/bumptech/glide/gifdecoder/f;->read([B)I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    const/4 p2, 0x2

    .line 42
    iput p2, p0, Lcom/bumptech/glide/gifdecoder/f;->u:I

    .line 44
    :catch_0
    :goto_2
    if-eqz p1, :cond_3

    .line 46
    :try_start_1
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 49
    :catch_1
    :cond_3
    iget p1, p0, Lcom/bumptech/glide/gifdecoder/f;->u:I

    .line 51
    return p1
.end method

.method public b(Landroid/graphics/Bitmap$Config;)V
    .locals 5
    .param p1    # Landroid/graphics/Bitmap$Config;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 3
    if-eq p1, v0, :cond_1

    .line 5
    sget-object v1, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 7
    if-ne p1, v1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 12
    new-instance v3, Ljava/lang/StringBuilder;

    .line 14
    const-string v4, "Unsupported format: "

    .line 16
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    const-string p1, ", must be one of "

    .line 24
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    const-string p1, " or "

    .line 32
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object p1

    .line 42
    invoke-direct {v2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    throw v2

    .line 46
    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/bumptech/glide/gifdecoder/f;->z:Landroid/graphics/Bitmap$Config;

    .line 48
    return-void
.end method

.method public c()I
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 3
    iget v0, v0, Lcom/bumptech/glide/gifdecoder/c;->m:I

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    :cond_0
    return v0
.end method

.method public clear()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 4
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->o:[B

    .line 6
    if-eqz v1, :cond_0

    .line 8
    iget-object v2, p0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 10
    invoke-interface {v2, v1}, Lcom/bumptech/glide/gifdecoder/a$a;->e([B)V

    .line 13
    :cond_0
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->p:[I

    .line 15
    if-eqz v1, :cond_1

    .line 17
    iget-object v2, p0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 19
    invoke-interface {v2, v1}, Lcom/bumptech/glide/gifdecoder/a$a;->f([I)V

    .line 22
    :cond_1
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->s:Landroid/graphics/Bitmap;

    .line 24
    if-eqz v1, :cond_2

    .line 26
    iget-object v2, p0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 28
    invoke-interface {v2, v1}, Lcom/bumptech/glide/gifdecoder/a$a;->c(Landroid/graphics/Bitmap;)V

    .line 31
    :cond_2
    iput-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->s:Landroid/graphics/Bitmap;

    .line 33
    iput-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->i:Ljava/nio/ByteBuffer;

    .line 35
    iput-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->y:Ljava/lang/Boolean;

    .line 37
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->j:[B

    .line 39
    if-eqz v0, :cond_3

    .line 41
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 43
    invoke-interface {v1, v0}, Lcom/bumptech/glide/gifdecoder/a$a;->e([B)V

    .line 46
    :cond_3
    return-void
.end method

.method public declared-synchronized d(Lcom/bumptech/glide/gifdecoder/c;[B)V
    .locals 0
    .param p1    # Lcom/bumptech/glide/gifdecoder/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # [B
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p2}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 5
    move-result-object p2

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/bumptech/glide/gifdecoder/f;->m(Lcom/bumptech/glide/gifdecoder/c;Ljava/nio/ByteBuffer;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw p1
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 4
    return-void
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 3
    return v0
.end method

.method public g()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->i:Ljava/nio/ByteBuffer;

    .line 3
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->o:[B

    .line 9
    array-length v1, v1

    .line 10
    add-int/2addr v0, v1

    .line 11
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->p:[I

    .line 13
    array-length v1, v1

    .line 14
    mul-int/lit8 v1, v1, 0x4

    .line 16
    add-int/2addr v1, v0

    .line 17
    return v1
.end method

.method public getData()Ljava/nio/ByteBuffer;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->i:Ljava/nio/ByteBuffer;

    .line 3
    return-object v0
.end method

.method public getHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 3
    iget v0, v0, Lcom/bumptech/glide/gifdecoder/c;->g:I

    .line 5
    return v0
.end method

.method public declared-synchronized getNextFrame()Landroid/graphics/Bitmap;
    .locals 8
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 4
    iget v0, v0, Lcom/bumptech/glide/gifdecoder/c;->c:I

    .line 6
    const/4 v1, 0x3

    .line 7
    const/4 v2, 0x1

    .line 8
    if-lez v0, :cond_0

    .line 10
    iget v0, p0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 12
    if-gez v0, :cond_2

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto/16 :goto_4

    .line 18
    :cond_0
    :goto_0
    sget-object v0, Lcom/bumptech/glide/gifdecoder/f;->A:Ljava/lang/String;

    .line 20
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 28
    iget v0, v0, Lcom/bumptech/glide/gifdecoder/c;->c:I

    .line 30
    :cond_1
    iput v2, p0, Lcom/bumptech/glide/gifdecoder/f;->u:I

    .line 32
    :cond_2
    iget v0, p0, Lcom/bumptech/glide/gifdecoder/f;->u:I

    .line 34
    const/4 v3, 0x0

    .line 35
    if-eq v0, v2, :cond_9

    .line 37
    const/4 v4, 0x2

    .line 38
    if-ne v0, v4, :cond_3

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    const/4 v0, 0x0

    .line 42
    iput v0, p0, Lcom/bumptech/glide/gifdecoder/f;->u:I

    .line 44
    iget-object v5, p0, Lcom/bumptech/glide/gifdecoder/f;->j:[B

    .line 46
    if-nez v5, :cond_4

    .line 48
    iget-object v5, p0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 50
    const/16 v6, 0xff

    .line 52
    invoke-interface {v5, v6}, Lcom/bumptech/glide/gifdecoder/a$a;->a(I)[B

    .line 55
    move-result-object v5

    .line 56
    iput-object v5, p0, Lcom/bumptech/glide/gifdecoder/f;->j:[B

    .line 58
    :cond_4
    iget-object v5, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 60
    iget-object v5, v5, Lcom/bumptech/glide/gifdecoder/c;->e:Ljava/util/List;

    .line 62
    iget v6, p0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 64
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Lcom/bumptech/glide/gifdecoder/b;

    .line 70
    iget v6, p0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 72
    sub-int/2addr v6, v2

    .line 73
    if-ltz v6, :cond_5

    .line 75
    iget-object v7, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 77
    iget-object v7, v7, Lcom/bumptech/glide/gifdecoder/c;->e:Ljava/util/List;

    .line 79
    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    move-result-object v6

    .line 83
    check-cast v6, Lcom/bumptech/glide/gifdecoder/b;

    .line 85
    goto :goto_1

    .line 86
    :cond_5
    move-object v6, v3

    .line 87
    :goto_1
    iget-object v7, v5, Lcom/bumptech/glide/gifdecoder/b;->k:[I

    .line 89
    if-eqz v7, :cond_6

    .line 91
    goto :goto_2

    .line 92
    :cond_6
    iget-object v7, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 94
    iget-object v7, v7, Lcom/bumptech/glide/gifdecoder/c;->a:[I

    .line 96
    :goto_2
    iput-object v7, p0, Lcom/bumptech/glide/gifdecoder/f;->f:[I

    .line 98
    if-nez v7, :cond_7

    .line 100
    sget-object v0, Lcom/bumptech/glide/gifdecoder/f;->A:Ljava/lang/String;

    .line 102
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 105
    iput v2, p0, Lcom/bumptech/glide/gifdecoder/f;->u:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 107
    monitor-exit p0

    .line 108
    return-object v3

    .line 109
    :cond_7
    :try_start_1
    iget-boolean v1, v5, Lcom/bumptech/glide/gifdecoder/b;->f:Z

    .line 111
    if-eqz v1, :cond_8

    .line 113
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->g:[I

    .line 115
    array-length v2, v7

    .line 116
    invoke-static {v7, v0, v1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 119
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->g:[I

    .line 121
    iput-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->f:[I

    .line 123
    iget v2, v5, Lcom/bumptech/glide/gifdecoder/b;->h:I

    .line 125
    aput v0, v1, v2

    .line 127
    iget v0, v5, Lcom/bumptech/glide/gifdecoder/b;->g:I

    .line 129
    if-ne v0, v4, :cond_8

    .line 131
    iget v0, p0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 133
    if-nez v0, :cond_8

    .line 135
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 137
    iput-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->y:Ljava/lang/Boolean;

    .line 139
    :cond_8
    invoke-direct {p0, v5, v6}, Lcom/bumptech/glide/gifdecoder/f;->x(Lcom/bumptech/glide/gifdecoder/b;Lcom/bumptech/glide/gifdecoder/b;)Landroid/graphics/Bitmap;

    .line 142
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 143
    monitor-exit p0

    .line 144
    return-object v0

    .line 145
    :cond_9
    :goto_3
    :try_start_2
    sget-object v0, Lcom/bumptech/glide/gifdecoder/f;->A:Ljava/lang/String;

    .line 147
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 150
    monitor-exit p0

    .line 151
    return-object v3

    .line 152
    :goto_4
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 153
    throw v0
.end method

.method public getStatus()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/bumptech/glide/gifdecoder/f;->u:I

    .line 3
    return v0
.end method

.method public getWidth()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 3
    iget v0, v0, Lcom/bumptech/glide/gifdecoder/c;->f:I

    .line 5
    return v0
.end method

.method public h()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iget-object v1, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 7
    iget v1, v1, Lcom/bumptech/glide/gifdecoder/c;->c:I

    .line 9
    rem-int/2addr v0, v1

    .line 10
    iput v0, p0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 12
    return-void
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 3
    iget v0, v0, Lcom/bumptech/glide/gifdecoder/c;->c:I

    .line 5
    return v0
.end method

.method public j(I)I
    .locals 2

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 5
    iget v1, v0, Lcom/bumptech/glide/gifdecoder/c;->c:I

    .line 7
    if-ge p1, v1, :cond_0

    .line 9
    iget-object v0, v0, Lcom/bumptech/glide/gifdecoder/c;->e:Ljava/util/List;

    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/bumptech/glide/gifdecoder/b;

    .line 17
    iget p1, p1, Lcom/bumptech/glide/gifdecoder/b;->i:I

    .line 19
    return p1

    .line 20
    :cond_0
    const/4 p1, -0x1

    .line 21
    return p1
.end method

.method public k()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 3
    iget v0, v0, Lcom/bumptech/glide/gifdecoder/c;->m:I

    .line 5
    const/4 v1, -0x1

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    return v2

    .line 10
    :cond_0
    if-nez v0, :cond_1

    .line 12
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    add-int/2addr v0, v2

    .line 15
    return v0
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 3
    iget v0, v0, Lcom/bumptech/glide/gifdecoder/c;->c:I

    .line 5
    if-lez v0, :cond_1

    .line 7
    iget v0, p0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 9
    if-gez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, v0}, Lcom/bumptech/glide/gifdecoder/f;->j(I)I

    .line 15
    move-result v0

    .line 16
    return v0

    .line 17
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public declared-synchronized m(Lcom/bumptech/glide/gifdecoder/c;Ljava/nio/ByteBuffer;)V
    .locals 1
    .param p1    # Lcom/bumptech/glide/gifdecoder/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/nio/ByteBuffer;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    invoke-virtual {p0, p1, p2, v0}, Lcom/bumptech/glide/gifdecoder/f;->n(Lcom/bumptech/glide/gifdecoder/c;Ljava/nio/ByteBuffer;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    throw p1
.end method

.method public declared-synchronized n(Lcom/bumptech/glide/gifdecoder/c;Ljava/nio/ByteBuffer;I)V
    .locals 2
    .param p1    # Lcom/bumptech/glide/gifdecoder/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/nio/ByteBuffer;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "Sample size must be >=0, not: "

    .line 3
    monitor-enter p0

    .line 4
    if-lez p3, :cond_2

    .line 6
    :try_start_0
    invoke-static {p3}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 9
    move-result p3

    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, Lcom/bumptech/glide/gifdecoder/f;->u:I

    .line 13
    iput-object p1, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 15
    const/4 v1, -0x1

    .line 16
    iput v1, p0, Lcom/bumptech/glide/gifdecoder/f;->q:I

    .line 18
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 21
    move-result-object p2

    .line 22
    iput-object p2, p0, Lcom/bumptech/glide/gifdecoder/f;->i:Ljava/nio/ByteBuffer;

    .line 24
    invoke-virtual {p2, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 27
    iget-object p2, p0, Lcom/bumptech/glide/gifdecoder/f;->i:Ljava/nio/ByteBuffer;

    .line 29
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 31
    invoke-virtual {p2, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 34
    iput-boolean v0, p0, Lcom/bumptech/glide/gifdecoder/f;->t:Z

    .line 36
    iget-object p2, p1, Lcom/bumptech/glide/gifdecoder/c;->e:Ljava/util/List;

    .line 38
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 41
    move-result-object p2

    .line 42
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 48
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/bumptech/glide/gifdecoder/b;

    .line 54
    iget v0, v0, Lcom/bumptech/glide/gifdecoder/b;->g:I

    .line 56
    const/4 v1, 0x3

    .line 57
    if-ne v0, v1, :cond_0

    .line 59
    const/4 p2, 0x1

    .line 60
    iput-boolean p2, p0, Lcom/bumptech/glide/gifdecoder/f;->t:Z

    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    :goto_0
    iput p3, p0, Lcom/bumptech/glide/gifdecoder/f;->v:I

    .line 67
    iget p2, p1, Lcom/bumptech/glide/gifdecoder/c;->f:I

    .line 69
    div-int v0, p2, p3

    .line 71
    iput v0, p0, Lcom/bumptech/glide/gifdecoder/f;->x:I

    .line 73
    iget p1, p1, Lcom/bumptech/glide/gifdecoder/c;->g:I

    .line 75
    div-int p3, p1, p3

    .line 77
    iput p3, p0, Lcom/bumptech/glide/gifdecoder/f;->w:I

    .line 79
    iget-object p3, p0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 81
    mul-int/2addr p2, p1

    .line 82
    invoke-interface {p3, p2}, Lcom/bumptech/glide/gifdecoder/a$a;->a(I)[B

    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p0, Lcom/bumptech/glide/gifdecoder/f;->o:[B

    .line 88
    iget-object p1, p0, Lcom/bumptech/glide/gifdecoder/f;->h:Lcom/bumptech/glide/gifdecoder/a$a;

    .line 90
    iget p2, p0, Lcom/bumptech/glide/gifdecoder/f;->x:I

    .line 92
    iget p3, p0, Lcom/bumptech/glide/gifdecoder/f;->w:I

    .line 94
    mul-int/2addr p2, p3

    .line 95
    invoke-interface {p1, p2}, Lcom/bumptech/glide/gifdecoder/a$a;->d(I)[I

    .line 98
    move-result-object p1

    .line 99
    iput-object p1, p0, Lcom/bumptech/glide/gifdecoder/f;->p:[I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    monitor-exit p0

    .line 102
    return-void

    .line 103
    :cond_2
    :try_start_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 105
    new-instance p2, Ljava/lang/StringBuilder;

    .line 107
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    move-result-object p2

    .line 117
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 120
    throw p1

    .line 121
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 122
    throw p1
.end method

.method public o()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 3
    iget v0, v0, Lcom/bumptech/glide/gifdecoder/c;->m:I

    .line 5
    return v0
.end method

.method public declared-synchronized read([B)I
    .locals 1
    .param p1    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/bumptech/glide/gifdecoder/f;->t()Lcom/bumptech/glide/gifdecoder/d;

    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/gifdecoder/d;->r([B)Lcom/bumptech/glide/gifdecoder/d;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/bumptech/glide/gifdecoder/d;->d()Lcom/bumptech/glide/gifdecoder/c;

    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/bumptech/glide/gifdecoder/f;->r:Lcom/bumptech/glide/gifdecoder/c;

    .line 16
    if-eqz p1, :cond_0

    .line 18
    invoke-virtual {p0, v0, p1}, Lcom/bumptech/glide/gifdecoder/f;->d(Lcom/bumptech/glide/gifdecoder/c;[B)V

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    iget p1, p0, Lcom/bumptech/glide/gifdecoder/f;->u:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    monitor-exit p0

    .line 27
    return p1

    .line 28
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw p1
.end method

.class final Landroidx/media3/extractor/wav/b$a;
.super Ljava/lang/Object;
.source "WavExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/wav/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/wav/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field private static final m:[I

.field private static final n:[I


# instance fields
.field private final a:Landroidx/media3/extractor/u;

.field private final b:Landroidx/media3/extractor/a1;

.field private final c:Landroidx/media3/extractor/wav/c;

.field private final d:I

.field private final e:[B

.field private final f:Landroidx/media3/common/util/s0;

.field private final g:I

.field private final h:Landroidx/media3/common/m0;

.field private i:I

.field private j:J

.field private k:I

.field private l:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    new-array v0, v0, [I

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Landroidx/media3/extractor/wav/b$a;->m:[I

    .line 10
    const/16 v0, 0x59

    .line 12
    new-array v0, v0, [I

    .line 14
    fill-array-data v0, :array_1

    .line 17
    sput-object v0, Landroidx/media3/extractor/wav/b$a;->n:[I

    .line 19
    return-void

    .line 5
    nop

    :array_0
    .array-data 4
        -0x1
        -0x1
        -0x1
        -0x1
        0x2
        0x4
        0x6
        0x8
        -0x1
        -0x1
        -0x1
        -0x1
        0x2
        0x4
        0x6
        0x8
    .end array-data

    .line 14
    :array_1
    .array-data 4
        0x7
        0x8
        0x9
        0xa
        0xb
        0xc
        0xd
        0xe
        0x10
        0x11
        0x13
        0x15
        0x17
        0x19
        0x1c
        0x1f
        0x22
        0x25
        0x29
        0x2d
        0x32
        0x37
        0x3c
        0x42
        0x49
        0x50
        0x58
        0x61
        0x6b
        0x76
        0x82
        0x8f
        0x9d
        0xad
        0xbe
        0xd1
        0xe6
        0xfd
        0x117
        0x133
        0x151
        0x173
        0x198
        0x1c1
        0x1ee
        0x220
        0x256
        0x292
        0x2d4
        0x31c
        0x36c
        0x3c3
        0x424
        0x48e
        0x502
        0x583
        0x610
        0x6ab
        0x756
        0x812
        0x8e0
        0x9c3
        0xabd
        0xbd0
        0xcff
        0xe4c
        0xfba
        0x114c
        0x1307
        0x14ee
        0x1706
        0x1954
        0x1bdc
        0x1ea5
        0x21b6
        0x2515
        0x28ca
        0x2cdf
        0x315b
        0x364b
        0x3bb9
        0x41b2
        0x4844
        0x4f7e
        0x5771
        0x602f
        0x69ce
        0x7462
        0x7fff
    .end array-data
.end method

.method public constructor <init>(Landroidx/media3/extractor/u;Landroidx/media3/extractor/a1;Landroidx/media3/extractor/wav/c;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/wav/b$a;->a:Landroidx/media3/extractor/u;

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/wav/b$a;->b:Landroidx/media3/extractor/a1;

    .line 8
    iput-object p3, p0, Landroidx/media3/extractor/wav/b$a;->c:Landroidx/media3/extractor/wav/c;

    .line 10
    iget p1, p3, Landroidx/media3/extractor/wav/c;->c:I

    .line 12
    div-int/lit8 p1, p1, 0xa

    .line 14
    const/4 p2, 0x1

    .line 15
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 18
    move-result p1

    .line 19
    iput p1, p0, Landroidx/media3/extractor/wav/b$a;->g:I

    .line 21
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 23
    iget-object v1, p3, Landroidx/media3/extractor/wav/c;->g:[B

    .line 25
    invoke-direct {v0, v1}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 28
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->M()I

    .line 31
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->M()I

    .line 34
    move-result v0

    .line 35
    iput v0, p0, Landroidx/media3/extractor/wav/b$a;->d:I

    .line 37
    iget v1, p3, Landroidx/media3/extractor/wav/c;->b:I

    .line 39
    iget v2, p3, Landroidx/media3/extractor/wav/c;->e:I

    .line 41
    mul-int/lit8 v3, v1, 0x4

    .line 43
    sub-int/2addr v2, v3

    .line 44
    mul-int/lit8 v2, v2, 0x8

    .line 46
    iget v3, p3, Landroidx/media3/extractor/wav/c;->f:I

    .line 48
    mul-int/2addr v3, v1

    .line 49
    div-int/2addr v2, v3

    .line 50
    add-int/2addr v2, p2

    .line 51
    if-ne v0, v2, :cond_0

    .line 53
    invoke-static {p1, v0}, Landroidx/media3/common/util/r1;->q(II)I

    .line 56
    move-result p2

    .line 57
    iget v2, p3, Landroidx/media3/extractor/wav/c;->e:I

    .line 59
    mul-int/2addr v2, p2

    .line 60
    new-array v2, v2, [B

    .line 62
    iput-object v2, p0, Landroidx/media3/extractor/wav/b$a;->e:[B

    .line 64
    new-instance v2, Landroidx/media3/common/util/s0;

    .line 66
    mul-int/lit8 v3, v0, 0x2

    .line 68
    mul-int/2addr v3, v1

    .line 69
    mul-int/2addr v3, p2

    .line 70
    invoke-direct {v2, v3}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 73
    iput-object v2, p0, Landroidx/media3/extractor/wav/b$a;->f:Landroidx/media3/common/util/s0;

    .line 75
    iget p2, p3, Landroidx/media3/extractor/wav/c;->c:I

    .line 77
    iget v2, p3, Landroidx/media3/extractor/wav/c;->e:I

    .line 79
    mul-int/2addr p2, v2

    .line 80
    mul-int/lit8 p2, p2, 0x8

    .line 82
    div-int/2addr p2, v0

    .line 83
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 85
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 88
    const-string v2, "audio/raw"

    .line 90
    invoke-virtual {v0, v2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 93
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->T(I)Landroidx/media3/common/m0$b;

    .line 96
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->u0(I)Landroidx/media3/common/m0$b;

    .line 99
    const/4 p2, 0x2

    .line 100
    mul-int/2addr p1, p2

    .line 101
    mul-int/2addr p1, v1

    .line 102
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->p0(I)Landroidx/media3/common/m0$b;

    .line 105
    iget p1, p3, Landroidx/media3/extractor/wav/c;->b:I

    .line 107
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 110
    iget p1, p3, Landroidx/media3/extractor/wav/c;->c:I

    .line 112
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 115
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->t0(I)Landroidx/media3/common/m0$b;

    .line 118
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 121
    move-result-object p1

    .line 122
    iput-object p1, p0, Landroidx/media3/extractor/wav/b$a;->h:Landroidx/media3/common/m0;

    .line 124
    return-void

    .line 125
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 127
    const-string p2, "Expected frames per block: "

    .line 129
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 135
    const-string p2, "; got: "

    .line 137
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 143
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    move-result-object p1

    .line 147
    const/4 p2, 0x0

    .line 148
    invoke-static {p1, p2}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 151
    move-result-object p1

    .line 152
    throw p1
.end method

.method private d([BILandroidx/media3/common/util/s0;)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    if-ge v1, p2, :cond_1

    .line 5
    move v2, v0

    .line 6
    :goto_1
    iget-object v3, p0, Landroidx/media3/extractor/wav/b$a;->c:Landroidx/media3/extractor/wav/c;

    .line 8
    iget v3, v3, Landroidx/media3/extractor/wav/c;->b:I

    .line 10
    if-ge v2, v3, :cond_0

    .line 12
    invoke-virtual {p3}, Landroidx/media3/common/util/s0;->f()[B

    .line 15
    move-result-object v3

    .line 16
    invoke-direct {p0, p1, v1, v2, v3}, Landroidx/media3/extractor/wav/b$a;->e([BII[B)V

    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget p1, p0, Landroidx/media3/extractor/wav/b$a;->d:I

    .line 27
    mul-int/2addr p1, p2

    .line 28
    invoke-direct {p0, p1}, Landroidx/media3/extractor/wav/b$a;->g(I)I

    .line 31
    move-result p1

    .line 32
    invoke-virtual {p3, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 35
    invoke-virtual {p3, p1}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 38
    return-void
.end method

.method private e([BII[B)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/wav/b$a;->c:Landroidx/media3/extractor/wav/c;

    .line 3
    iget v1, v0, Landroidx/media3/extractor/wav/c;->e:I

    .line 5
    iget v0, v0, Landroidx/media3/extractor/wav/c;->b:I

    .line 7
    mul-int v2, p2, v1

    .line 9
    mul-int/lit8 v3, p3, 0x4

    .line 11
    add-int/2addr v3, v2

    .line 12
    mul-int/lit8 v2, v0, 0x4

    .line 14
    add-int/2addr v2, v3

    .line 15
    div-int/2addr v1, v0

    .line 16
    add-int/lit8 v1, v1, -0x4

    .line 18
    add-int/lit8 v4, v3, 0x1

    .line 20
    aget-byte v4, p1, v4

    .line 22
    and-int/lit16 v4, v4, 0xff

    .line 24
    shl-int/lit8 v4, v4, 0x8

    .line 26
    aget-byte v5, p1, v3

    .line 28
    and-int/lit16 v5, v5, 0xff

    .line 30
    or-int/2addr v4, v5

    .line 31
    int-to-short v4, v4

    .line 32
    add-int/lit8 v3, v3, 0x2

    .line 34
    aget-byte v3, p1, v3

    .line 36
    and-int/lit16 v3, v3, 0xff

    .line 38
    const/16 v5, 0x58

    .line 40
    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    .line 43
    move-result v3

    .line 44
    sget-object v5, Landroidx/media3/extractor/wav/b$a;->n:[I

    .line 46
    aget v5, v5, v3

    .line 48
    iget v6, p0, Landroidx/media3/extractor/wav/b$a;->d:I

    .line 50
    mul-int/2addr p2, v6

    .line 51
    mul-int/2addr p2, v0

    .line 52
    add-int/2addr p2, p3

    .line 53
    mul-int/lit8 p2, p2, 0x2

    .line 55
    and-int/lit16 p3, v4, 0xff

    .line 57
    int-to-byte p3, p3

    .line 58
    aput-byte p3, p4, p2

    .line 60
    add-int/lit8 p3, p2, 0x1

    .line 62
    shr-int/lit8 v6, v4, 0x8

    .line 64
    int-to-byte v6, v6

    .line 65
    aput-byte v6, p4, p3

    .line 67
    const/4 p3, 0x0

    .line 68
    move v6, p3

    .line 69
    :goto_0
    mul-int/lit8 v7, v1, 0x2

    .line 71
    if-ge v6, v7, :cond_2

    .line 73
    div-int/lit8 v7, v6, 0x8

    .line 75
    div-int/lit8 v8, v6, 0x2

    .line 77
    rem-int/lit8 v8, v8, 0x4

    .line 79
    mul-int/2addr v7, v0

    .line 80
    mul-int/lit8 v7, v7, 0x4

    .line 82
    add-int/2addr v7, v2

    .line 83
    add-int/2addr v7, v8

    .line 84
    aget-byte v7, p1, v7

    .line 86
    and-int/lit16 v8, v7, 0xff

    .line 88
    rem-int/lit8 v9, v6, 0x2

    .line 90
    if-nez v9, :cond_0

    .line 92
    and-int/lit8 v7, v7, 0xf

    .line 94
    goto :goto_1

    .line 95
    :cond_0
    shr-int/lit8 v7, v8, 0x4

    .line 97
    :goto_1
    and-int/lit8 v8, v7, 0x7

    .line 99
    mul-int/lit8 v8, v8, 0x2

    .line 101
    add-int/lit8 v8, v8, 0x1

    .line 103
    mul-int/2addr v8, v5

    .line 104
    shr-int/lit8 v5, v8, 0x3

    .line 106
    and-int/lit8 v8, v7, 0x8

    .line 108
    if-eqz v8, :cond_1

    .line 110
    neg-int v5, v5

    .line 111
    :cond_1
    add-int/2addr v4, v5

    .line 112
    const/16 v5, -0x8000

    .line 114
    const/16 v8, 0x7fff

    .line 116
    invoke-static {v4, v5, v8}, Landroidx/media3/common/util/r1;->x(III)I

    .line 119
    move-result v4

    .line 120
    mul-int/lit8 v5, v0, 0x2

    .line 122
    add-int/2addr p2, v5

    .line 123
    and-int/lit16 v5, v4, 0xff

    .line 125
    int-to-byte v5, v5

    .line 126
    aput-byte v5, p4, p2

    .line 128
    add-int/lit8 v5, p2, 0x1

    .line 130
    shr-int/lit8 v8, v4, 0x8

    .line 132
    int-to-byte v8, v8

    .line 133
    aput-byte v8, p4, v5

    .line 135
    sget-object v5, Landroidx/media3/extractor/wav/b$a;->m:[I

    .line 137
    aget v5, v5, v7

    .line 139
    add-int/2addr v3, v5

    .line 140
    sget-object v5, Landroidx/media3/extractor/wav/b$a;->n:[I

    .line 142
    array-length v7, v5

    .line 143
    add-int/lit8 v7, v7, -0x1

    .line 145
    invoke-static {v3, p3, v7}, Landroidx/media3/common/util/r1;->x(III)I

    .line 148
    move-result v3

    .line 149
    aget v5, v5, v3

    .line 151
    add-int/lit8 v6, v6, 0x1

    .line 153
    goto :goto_0

    .line 154
    :cond_2
    return-void
.end method

.method private f(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/wav/b$a;->c:Landroidx/media3/extractor/wav/c;

    .line 3
    iget v0, v0, Landroidx/media3/extractor/wav/c;->b:I

    .line 5
    mul-int/lit8 v0, v0, 0x2

    .line 7
    div-int/2addr p1, v0

    .line 8
    return p1
.end method

.method private g(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/wav/b$a;->c:Landroidx/media3/extractor/wav/c;

    .line 3
    iget v0, v0, Landroidx/media3/extractor/wav/c;->b:I

    .line 5
    mul-int/lit8 p1, p1, 0x2

    .line 7
    mul-int/2addr p1, v0

    .line 8
    return p1
.end method

.method private static h(II)I
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p0, p0, 0x2

    .line 3
    mul-int/2addr p0, p1

    .line 4
    return p0
.end method

.method private i(I)V
    .locals 11

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/wav/b$a;->j:J

    .line 3
    iget-wide v2, p0, Landroidx/media3/extractor/wav/b$a;->l:J

    .line 5
    iget-object v4, p0, Landroidx/media3/extractor/wav/b$a;->c:Landroidx/media3/extractor/wav/c;

    .line 7
    iget v4, v4, Landroidx/media3/extractor/wav/c;->c:I

    .line 9
    int-to-long v6, v4

    .line 10
    const-wide/32 v4, 0xf4240

    .line 13
    invoke-static/range {v2 .. v7}, Landroidx/media3/common/util/r1;->l2(JJJ)J

    .line 16
    move-result-wide v2

    .line 17
    add-long v5, v0, v2

    .line 19
    invoke-direct {p0, p1}, Landroidx/media3/extractor/wav/b$a;->g(I)I

    .line 22
    move-result v8

    .line 23
    iget v0, p0, Landroidx/media3/extractor/wav/b$a;->k:I

    .line 25
    sub-int v9, v0, v8

    .line 27
    iget-object v4, p0, Landroidx/media3/extractor/wav/b$a;->b:Landroidx/media3/extractor/a1;

    .line 29
    const/4 v7, 0x1

    .line 30
    const/4 v10, 0x0

    .line 31
    invoke-interface/range {v4 .. v10}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 34
    iget-wide v0, p0, Landroidx/media3/extractor/wav/b$a;->l:J

    .line 36
    int-to-long v2, p1

    .line 37
    add-long/2addr v0, v2

    .line 38
    iput-wide v0, p0, Landroidx/media3/extractor/wav/b$a;->l:J

    .line 40
    iget p1, p0, Landroidx/media3/extractor/wav/b$a;->k:I

    .line 42
    sub-int/2addr p1, v8

    .line 43
    iput p1, p0, Landroidx/media3/extractor/wav/b$a;->k:I

    .line 45
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/extractor/t;J)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/wav/b$a;->g:I

    .line 3
    iget v1, p0, Landroidx/media3/extractor/wav/b$a;->k:I

    .line 5
    invoke-direct {p0, v1}, Landroidx/media3/extractor/wav/b$a;->f(I)I

    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    iget v1, p0, Landroidx/media3/extractor/wav/b$a;->d:I

    .line 12
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->q(II)I

    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Landroidx/media3/extractor/wav/b$a;->c:Landroidx/media3/extractor/wav/c;

    .line 18
    iget v1, v1, Landroidx/media3/extractor/wav/c;->e:I

    .line 20
    mul-int/2addr v0, v1

    .line 21
    const-wide/16 v1, 0x0

    .line 23
    cmp-long v1, p2, v1

    .line 25
    const/4 v2, 0x1

    .line 26
    if-nez v1, :cond_0

    .line 28
    :goto_0
    move v1, v2

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    :goto_1
    if-nez v1, :cond_2

    .line 33
    iget v3, p0, Landroidx/media3/extractor/wav/b$a;->i:I

    .line 35
    if-ge v3, v0, :cond_2

    .line 37
    sub-int v3, v0, v3

    .line 39
    int-to-long v3, v3

    .line 40
    invoke-static {v3, v4, p2, p3}, Ljava/lang/Math;->min(JJ)J

    .line 43
    move-result-wide v3

    .line 44
    long-to-int v3, v3

    .line 45
    iget-object v4, p0, Landroidx/media3/extractor/wav/b$a;->e:[B

    .line 47
    iget v5, p0, Landroidx/media3/extractor/wav/b$a;->i:I

    .line 49
    invoke-interface {p1, v4, v5, v3}, Landroidx/media3/extractor/t;->read([BII)I

    .line 52
    move-result v3

    .line 53
    const/4 v4, -0x1

    .line 54
    if-ne v3, v4, :cond_1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget v4, p0, Landroidx/media3/extractor/wav/b$a;->i:I

    .line 59
    add-int/2addr v4, v3

    .line 60
    iput v4, p0, Landroidx/media3/extractor/wav/b$a;->i:I

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    iget p1, p0, Landroidx/media3/extractor/wav/b$a;->i:I

    .line 65
    iget-object p2, p0, Landroidx/media3/extractor/wav/b$a;->c:Landroidx/media3/extractor/wav/c;

    .line 67
    iget p2, p2, Landroidx/media3/extractor/wav/c;->e:I

    .line 69
    div-int/2addr p1, p2

    .line 70
    if-lez p1, :cond_3

    .line 72
    iget-object p2, p0, Landroidx/media3/extractor/wav/b$a;->e:[B

    .line 74
    iget-object p3, p0, Landroidx/media3/extractor/wav/b$a;->f:Landroidx/media3/common/util/s0;

    .line 76
    invoke-direct {p0, p2, p1, p3}, Landroidx/media3/extractor/wav/b$a;->d([BILandroidx/media3/common/util/s0;)V

    .line 79
    iget p2, p0, Landroidx/media3/extractor/wav/b$a;->i:I

    .line 81
    iget-object p3, p0, Landroidx/media3/extractor/wav/b$a;->c:Landroidx/media3/extractor/wav/c;

    .line 83
    iget p3, p3, Landroidx/media3/extractor/wav/c;->e:I

    .line 85
    mul-int/2addr p1, p3

    .line 86
    sub-int/2addr p2, p1

    .line 87
    iput p2, p0, Landroidx/media3/extractor/wav/b$a;->i:I

    .line 89
    iget-object p1, p0, Landroidx/media3/extractor/wav/b$a;->f:Landroidx/media3/common/util/s0;

    .line 91
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 94
    move-result p1

    .line 95
    iget-object p2, p0, Landroidx/media3/extractor/wav/b$a;->b:Landroidx/media3/extractor/a1;

    .line 97
    iget-object p3, p0, Landroidx/media3/extractor/wav/b$a;->f:Landroidx/media3/common/util/s0;

    .line 99
    invoke-interface {p2, p3, p1}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 102
    iget p2, p0, Landroidx/media3/extractor/wav/b$a;->k:I

    .line 104
    add-int/2addr p2, p1

    .line 105
    iput p2, p0, Landroidx/media3/extractor/wav/b$a;->k:I

    .line 107
    invoke-direct {p0, p2}, Landroidx/media3/extractor/wav/b$a;->f(I)I

    .line 110
    move-result p1

    .line 111
    iget p2, p0, Landroidx/media3/extractor/wav/b$a;->g:I

    .line 113
    if-lt p1, p2, :cond_3

    .line 115
    invoke-direct {p0, p2}, Landroidx/media3/extractor/wav/b$a;->i(I)V

    .line 118
    :cond_3
    if-eqz v1, :cond_4

    .line 120
    iget p1, p0, Landroidx/media3/extractor/wav/b$a;->k:I

    .line 122
    invoke-direct {p0, p1}, Landroidx/media3/extractor/wav/b$a;->f(I)I

    .line 125
    move-result p1

    .line 126
    if-lez p1, :cond_4

    .line 128
    invoke-direct {p0, p1}, Landroidx/media3/extractor/wav/b$a;->i(I)V

    .line 131
    :cond_4
    return v1
.end method

.method public b(IJ)V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/wav/e;

    .line 3
    iget-object v1, p0, Landroidx/media3/extractor/wav/b$a;->c:Landroidx/media3/extractor/wav/c;

    .line 5
    iget v2, p0, Landroidx/media3/extractor/wav/b$a;->d:I

    .line 7
    int-to-long v3, p1

    .line 8
    move-wide v5, p2

    .line 9
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/wav/e;-><init>(Landroidx/media3/extractor/wav/c;IJJ)V

    .line 12
    iget-object p1, p0, Landroidx/media3/extractor/wav/b$a;->a:Landroidx/media3/extractor/u;

    .line 14
    invoke-interface {p1, v0}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 17
    iget-object p1, p0, Landroidx/media3/extractor/wav/b$a;->b:Landroidx/media3/extractor/a1;

    .line 19
    iget-object p2, p0, Landroidx/media3/extractor/wav/b$a;->h:Landroidx/media3/common/m0;

    .line 21
    invoke-interface {p1, p2}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 24
    iget-object p1, p0, Landroidx/media3/extractor/wav/b$a;->b:Landroidx/media3/extractor/a1;

    .line 26
    invoke-virtual {v0}, Landroidx/media3/extractor/wav/e;->k()J

    .line 29
    move-result-wide p2

    .line 30
    invoke-interface {p1, p2, p3}, Landroidx/media3/extractor/a1;->c(J)V

    .line 33
    return-void
.end method

.method public c(J)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/extractor/wav/b$a;->i:I

    .line 4
    iput-wide p1, p0, Landroidx/media3/extractor/wav/b$a;->j:J

    .line 6
    iput v0, p0, Landroidx/media3/extractor/wav/b$a;->k:I

    .line 8
    const-wide/16 p1, 0x0

    .line 10
    iput-wide p1, p0, Landroidx/media3/extractor/wav/b$a;->l:J

    .line 12
    return-void
.end method

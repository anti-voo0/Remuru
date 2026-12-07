.class public final Landroidx/media3/extractor/ts/n;
.super Ljava/lang/Object;
.source "H262Reader.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/ts/n$a;
    }
.end annotation


# static fields
.field private static final r:I = 0x0

.field private static final s:I = 0xb3

.field private static final t:I = 0xb5

.field private static final u:I = 0xb8

.field private static final v:I = 0xb2

.field private static final w:[D


# instance fields
.field private a:Ljava/lang/String;

.field private b:Landroidx/media3/extractor/a1;

.field private final c:Landroidx/media3/extractor/ts/p0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final d:Ljava/lang/String;

.field private final e:Landroidx/media3/common/util/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final f:Landroidx/media3/extractor/ts/w;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final g:[Z

.field private final h:Landroidx/media3/extractor/ts/n$a;

.field private i:J

.field private j:Z

.field private k:Z

.field private l:J

.field private m:J

.field private n:J

.field private o:J

.field private p:Z

.field private q:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    new-array v0, v0, [D

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Landroidx/media3/extractor/ts/n;->w:[D

    .line 10
    return-void

    .line 5
    :array_0
    .array-data 8
        0x4037f9dcb5112287L    # 23.976023976023978
        0x4038000000000000L    # 24.0
        0x4039000000000000L    # 25.0
        0x403df853e2556b28L    # 29.97002997002997
        0x403e000000000000L    # 30.0
        0x4049000000000000L    # 50.0
        0x404df853e2556b28L    # 59.94005994005994
        0x404e000000000000L    # 60.0
    .end array-data
.end method

.method constructor <init>(Landroidx/media3/extractor/ts/p0;Ljava/lang/String;)V
    .locals 1
    .param p1    # Landroidx/media3/extractor/ts/p0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/extractor/ts/n;->c:Landroidx/media3/extractor/ts/p0;

    .line 4
    iput-object p2, p0, Landroidx/media3/extractor/ts/n;->d:Ljava/lang/String;

    const/4 p2, 0x4

    .line 5
    new-array p2, p2, [Z

    iput-object p2, p0, Landroidx/media3/extractor/ts/n;->g:[Z

    .line 6
    new-instance p2, Landroidx/media3/extractor/ts/n$a;

    const/16 v0, 0x80

    invoke-direct {p2, v0}, Landroidx/media3/extractor/ts/n$a;-><init>(I)V

    iput-object p2, p0, Landroidx/media3/extractor/ts/n;->h:Landroidx/media3/extractor/ts/n$a;

    if-eqz p1, :cond_0

    .line 7
    new-instance p1, Landroidx/media3/extractor/ts/w;

    const/16 p2, 0xb2

    invoke-direct {p1, p2, v0}, Landroidx/media3/extractor/ts/w;-><init>(II)V

    iput-object p1, p0, Landroidx/media3/extractor/ts/n;->f:Landroidx/media3/extractor/ts/w;

    .line 8
    new-instance p1, Landroidx/media3/common/util/s0;

    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/ts/n;->e:Landroidx/media3/common/util/s0;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Landroidx/media3/extractor/ts/n;->f:Landroidx/media3/extractor/ts/w;

    .line 10
    iput-object p1, p0, Landroidx/media3/extractor/ts/n;->e:Landroidx/media3/common/util/s0;

    :goto_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    iput-wide p1, p0, Landroidx/media3/extractor/ts/n;->m:J

    .line 12
    iput-wide p1, p0, Landroidx/media3/extractor/ts/n;->o:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, p1}, Landroidx/media3/extractor/ts/n;-><init>(Landroidx/media3/extractor/ts/p0;Ljava/lang/String;)V

    return-void
.end method

.method private static f(Landroidx/media3/extractor/ts/n$a;Ljava/lang/String;Ljava/lang/String;)Landroid/util/Pair;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/extractor/ts/n$a;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Landroidx/media3/common/m0;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/n$a;->d:[B

    .line 3
    iget v1, p0, Landroidx/media3/extractor/ts/n$a;->b:I

    .line 5
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x4

    .line 10
    aget-byte v2, v0, v1

    .line 12
    and-int/lit16 v2, v2, 0xff

    .line 14
    const/4 v3, 0x5

    .line 15
    aget-byte v4, v0, v3

    .line 17
    and-int/lit16 v5, v4, 0xff

    .line 19
    const/4 v6, 0x6

    .line 20
    aget-byte v6, v0, v6

    .line 22
    and-int/lit16 v6, v6, 0xff

    .line 24
    shl-int/2addr v2, v1

    .line 25
    shr-int/2addr v5, v1

    .line 26
    or-int/2addr v2, v5

    .line 27
    and-int/lit8 v4, v4, 0xf

    .line 29
    shl-int/lit8 v4, v4, 0x8

    .line 31
    or-int/2addr v4, v6

    .line 32
    const/4 v5, 0x7

    .line 33
    aget-byte v6, v0, v5

    .line 35
    and-int/lit16 v6, v6, 0xf0

    .line 37
    shr-int/2addr v6, v1

    .line 38
    const/4 v7, 0x2

    .line 39
    if-eq v6, v7, :cond_2

    .line 41
    const/4 v7, 0x3

    .line 42
    if-eq v6, v7, :cond_1

    .line 44
    if-eq v6, v1, :cond_0

    .line 46
    const/high16 v1, 0x3f800000    # 1.0f

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    mul-int/lit8 v1, v4, 0x79

    .line 51
    int-to-float v1, v1

    .line 52
    mul-int/lit8 v6, v2, 0x64

    .line 54
    :goto_0
    int-to-float v6, v6

    .line 55
    div-float/2addr v1, v6

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    mul-int/lit8 v1, v4, 0x10

    .line 59
    int-to-float v1, v1

    .line 60
    mul-int/lit8 v6, v2, 0x9

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    mul-int/lit8 v1, v4, 0x4

    .line 65
    int-to-float v1, v1

    .line 66
    mul-int/lit8 v6, v2, 0x3

    .line 68
    goto :goto_0

    .line 69
    :goto_1
    new-instance v6, Landroidx/media3/common/m0$b;

    .line 71
    invoke-direct {v6}, Landroidx/media3/common/m0$b;-><init>()V

    .line 74
    invoke-virtual {v6, p1}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 77
    invoke-virtual {v6, p2}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 80
    const-string p1, "video/mpeg2"

    .line 82
    invoke-virtual {v6, p1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 85
    invoke-virtual {v6, v2}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 88
    invoke-virtual {v6, v4}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 91
    invoke-virtual {v6, v1}, Landroidx/media3/common/m0$b;->v0(F)Landroidx/media3/common/m0$b;

    .line 94
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {v6, p1}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 101
    invoke-virtual {v6}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 104
    move-result-object p1

    .line 105
    aget-byte p2, v0, v5

    .line 107
    and-int/lit8 p2, p2, 0xf

    .line 109
    add-int/lit8 p2, p2, -0x1

    .line 111
    if-ltz p2, :cond_4

    .line 113
    sget-object v1, Landroidx/media3/extractor/ts/n;->w:[D

    .line 115
    array-length v2, v1

    .line 116
    if-ge p2, v2, :cond_4

    .line 118
    aget-wide v4, v1, p2

    .line 120
    iget p0, p0, Landroidx/media3/extractor/ts/n$a;->c:I

    .line 122
    add-int/lit8 p0, p0, 0x9

    .line 124
    aget-byte p0, v0, p0

    .line 126
    and-int/lit8 p2, p0, 0x60

    .line 128
    shr-int/2addr p2, v3

    .line 129
    and-int/lit8 p0, p0, 0x1f

    .line 131
    if-eq p2, p0, :cond_3

    .line 133
    int-to-double v0, p2

    .line 134
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 136
    add-double/2addr v0, v2

    .line 137
    add-int/lit8 p0, p0, 0x1

    .line 139
    int-to-double v2, p0

    .line 140
    div-double/2addr v0, v2

    .line 141
    mul-double/2addr v4, v0

    .line 142
    :cond_3
    const-wide v0, 0x412e848000000000L    # 1000000.0

    .line 147
    div-double/2addr v0, v4

    .line 148
    double-to-long v0, v0

    .line 149
    goto :goto_2

    .line 150
    :cond_4
    const-wide/16 v0, 0x0

    .line 152
    :goto_2
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 155
    move-result-object p0

    .line 156
    invoke-static {p1, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 159
    move-result-object p0

    .line 160
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/extractor/ts/n;->b:Landroidx/media3/extractor/a1;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->g()I

    .line 11
    move-result v1

    .line 12
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->j()I

    .line 15
    move-result v2

    .line 16
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 19
    move-result-object v3

    .line 20
    iget-wide v4, v0, Landroidx/media3/extractor/ts/n;->i:J

    .line 22
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->a()I

    .line 25
    move-result v6

    .line 26
    int-to-long v6, v6

    .line 27
    add-long/2addr v4, v6

    .line 28
    iput-wide v4, v0, Landroidx/media3/extractor/ts/n;->i:J

    .line 30
    iget-object v4, v0, Landroidx/media3/extractor/ts/n;->b:Landroidx/media3/extractor/a1;

    .line 32
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->a()I

    .line 35
    move-result v5

    .line 36
    move-object/from16 v6, p1

    .line 38
    invoke-interface {v4, v6, v5}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 41
    :goto_0
    iget-object v4, v0, Landroidx/media3/extractor/ts/n;->g:[Z

    .line 43
    invoke-static {v3, v1, v2, v4}, Landroidx/media3/container/h;->f([BII[Z)I

    .line 46
    move-result v4

    .line 47
    if-ne v4, v2, :cond_2

    .line 49
    iget-boolean v4, v0, Landroidx/media3/extractor/ts/n;->k:Z

    .line 51
    if-nez v4, :cond_0

    .line 53
    iget-object v4, v0, Landroidx/media3/extractor/ts/n;->h:Landroidx/media3/extractor/ts/n$a;

    .line 55
    invoke-virtual {v4, v3, v1, v2}, Landroidx/media3/extractor/ts/n$a;->a([BII)V

    .line 58
    :cond_0
    iget-object v4, v0, Landroidx/media3/extractor/ts/n;->f:Landroidx/media3/extractor/ts/w;

    .line 60
    if-eqz v4, :cond_1

    .line 62
    invoke-virtual {v4, v3, v1, v2}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 65
    :cond_1
    return-void

    .line 66
    :cond_2
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->f()[B

    .line 69
    move-result-object v5

    .line 70
    add-int/lit8 v7, v4, 0x3

    .line 72
    aget-byte v5, v5, v7

    .line 74
    and-int/lit16 v5, v5, 0xff

    .line 76
    sub-int v8, v4, v1

    .line 78
    iget-boolean v9, v0, Landroidx/media3/extractor/ts/n;->k:Z

    .line 80
    const/4 v10, 0x0

    .line 81
    const/4 v11, 0x1

    .line 82
    if-nez v9, :cond_5

    .line 84
    if-lez v8, :cond_3

    .line 86
    iget-object v9, v0, Landroidx/media3/extractor/ts/n;->h:Landroidx/media3/extractor/ts/n$a;

    .line 88
    invoke-virtual {v9, v3, v1, v4}, Landroidx/media3/extractor/ts/n$a;->a([BII)V

    .line 91
    :cond_3
    if-gez v8, :cond_4

    .line 93
    neg-int v9, v8

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    move v9, v10

    .line 96
    :goto_1
    iget-object v12, v0, Landroidx/media3/extractor/ts/n;->h:Landroidx/media3/extractor/ts/n$a;

    .line 98
    invoke-virtual {v12, v5, v9}, Landroidx/media3/extractor/ts/n$a;->b(II)Z

    .line 101
    move-result v9

    .line 102
    if-eqz v9, :cond_5

    .line 104
    iget-object v9, v0, Landroidx/media3/extractor/ts/n;->h:Landroidx/media3/extractor/ts/n$a;

    .line 106
    iget-object v12, v0, Landroidx/media3/extractor/ts/n;->a:Ljava/lang/String;

    .line 108
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    iget-object v13, v0, Landroidx/media3/extractor/ts/n;->d:Ljava/lang/String;

    .line 113
    invoke-static {v9, v12, v13}, Landroidx/media3/extractor/ts/n;->f(Landroidx/media3/extractor/ts/n$a;Ljava/lang/String;Ljava/lang/String;)Landroid/util/Pair;

    .line 116
    move-result-object v9

    .line 117
    iget-object v12, v0, Landroidx/media3/extractor/ts/n;->b:Landroidx/media3/extractor/a1;

    .line 119
    iget-object v13, v9, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 121
    check-cast v13, Landroidx/media3/common/m0;

    .line 123
    invoke-interface {v12, v13}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 126
    iget-object v9, v9, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 128
    check-cast v9, Ljava/lang/Long;

    .line 130
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 133
    move-result-wide v12

    .line 134
    iput-wide v12, v0, Landroidx/media3/extractor/ts/n;->l:J

    .line 136
    iput-boolean v11, v0, Landroidx/media3/extractor/ts/n;->k:Z

    .line 138
    :cond_5
    iget-object v9, v0, Landroidx/media3/extractor/ts/n;->f:Landroidx/media3/extractor/ts/w;

    .line 140
    if-eqz v9, :cond_8

    .line 142
    if-lez v8, :cond_6

    .line 144
    invoke-virtual {v9, v3, v1, v4}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 147
    move v1, v10

    .line 148
    goto :goto_2

    .line 149
    :cond_6
    neg-int v1, v8

    .line 150
    :goto_2
    iget-object v8, v0, Landroidx/media3/extractor/ts/n;->f:Landroidx/media3/extractor/ts/w;

    .line 152
    invoke-virtual {v8, v1}, Landroidx/media3/extractor/ts/w;->b(I)Z

    .line 155
    move-result v1

    .line 156
    if-eqz v1, :cond_7

    .line 158
    iget-object v1, v0, Landroidx/media3/extractor/ts/n;->f:Landroidx/media3/extractor/ts/w;

    .line 160
    iget-object v8, v1, Landroidx/media3/extractor/ts/w;->d:[B

    .line 162
    iget v1, v1, Landroidx/media3/extractor/ts/w;->e:I

    .line 164
    invoke-static {v8, v1}, Landroidx/media3/container/h;->P([BI)I

    .line 167
    move-result v1

    .line 168
    iget-object v8, v0, Landroidx/media3/extractor/ts/n;->e:Landroidx/media3/common/util/s0;

    .line 170
    invoke-static {v8}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    iget-object v9, v0, Landroidx/media3/extractor/ts/n;->f:Landroidx/media3/extractor/ts/w;

    .line 175
    iget-object v9, v9, Landroidx/media3/extractor/ts/w;->d:[B

    .line 177
    invoke-virtual {v8, v9, v1}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 180
    iget-object v1, v0, Landroidx/media3/extractor/ts/n;->c:Landroidx/media3/extractor/ts/p0;

    .line 182
    iget-wide v8, v0, Landroidx/media3/extractor/ts/n;->o:J

    .line 184
    iget-object v12, v0, Landroidx/media3/extractor/ts/n;->e:Landroidx/media3/common/util/s0;

    .line 186
    invoke-virtual {v1, v8, v9, v12}, Landroidx/media3/extractor/ts/p0;->b(JLandroidx/media3/common/util/s0;)V

    .line 189
    :cond_7
    const/16 v1, 0xb2

    .line 191
    if-ne v5, v1, :cond_8

    .line 193
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->f()[B

    .line 196
    move-result-object v1

    .line 197
    add-int/lit8 v8, v4, 0x2

    .line 199
    aget-byte v1, v1, v8

    .line 201
    if-ne v1, v11, :cond_8

    .line 203
    iget-object v1, v0, Landroidx/media3/extractor/ts/n;->f:Landroidx/media3/extractor/ts/w;

    .line 205
    invoke-virtual {v1, v5}, Landroidx/media3/extractor/ts/w;->e(I)V

    .line 208
    :cond_8
    if-eqz v5, :cond_b

    .line 210
    const/16 v1, 0xb3

    .line 212
    if-ne v5, v1, :cond_9

    .line 214
    goto :goto_3

    .line 215
    :cond_9
    const/16 v1, 0xb8

    .line 217
    if-ne v5, v1, :cond_a

    .line 219
    iput-boolean v11, v0, Landroidx/media3/extractor/ts/n;->p:Z

    .line 221
    :cond_a
    move v4, v2

    .line 222
    goto :goto_9

    .line 223
    :cond_b
    :goto_3
    sub-int v17, v2, v4

    .line 225
    iget-boolean v1, v0, Landroidx/media3/extractor/ts/n;->q:Z

    .line 227
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 232
    if-eqz v1, :cond_c

    .line 234
    iget-boolean v1, v0, Landroidx/media3/extractor/ts/n;->k:Z

    .line 236
    if-eqz v1, :cond_c

    .line 238
    iget-wide v13, v0, Landroidx/media3/extractor/ts/n;->o:J

    .line 240
    cmp-long v1, v13, v8

    .line 242
    if-eqz v1, :cond_c

    .line 244
    iget-boolean v15, v0, Landroidx/media3/extractor/ts/n;->p:Z

    .line 246
    iget-wide v11, v0, Landroidx/media3/extractor/ts/n;->i:J

    .line 248
    move v4, v2

    .line 249
    iget-wide v1, v0, Landroidx/media3/extractor/ts/n;->n:J

    .line 251
    sub-long/2addr v11, v1

    .line 252
    long-to-int v1, v11

    .line 253
    sub-int v16, v1, v17

    .line 255
    iget-object v12, v0, Landroidx/media3/extractor/ts/n;->b:Landroidx/media3/extractor/a1;

    .line 257
    const/16 v18, 0x0

    .line 259
    invoke-interface/range {v12 .. v18}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 262
    :goto_4
    move/from16 v2, v17

    .line 264
    goto :goto_5

    .line 265
    :cond_c
    move v4, v2

    .line 266
    goto :goto_4

    .line 267
    :goto_5
    iget-boolean v1, v0, Landroidx/media3/extractor/ts/n;->j:Z

    .line 269
    if-eqz v1, :cond_e

    .line 271
    iget-boolean v1, v0, Landroidx/media3/extractor/ts/n;->q:Z

    .line 273
    if-eqz v1, :cond_d

    .line 275
    goto :goto_6

    .line 276
    :cond_d
    const/4 v1, 0x1

    .line 277
    goto :goto_8

    .line 278
    :cond_e
    :goto_6
    iget-wide v11, v0, Landroidx/media3/extractor/ts/n;->i:J

    .line 280
    int-to-long v1, v2

    .line 281
    sub-long/2addr v11, v1

    .line 282
    iput-wide v11, v0, Landroidx/media3/extractor/ts/n;->n:J

    .line 284
    iget-wide v1, v0, Landroidx/media3/extractor/ts/n;->m:J

    .line 286
    cmp-long v11, v1, v8

    .line 288
    if-eqz v11, :cond_f

    .line 290
    goto :goto_7

    .line 291
    :cond_f
    iget-wide v1, v0, Landroidx/media3/extractor/ts/n;->o:J

    .line 293
    cmp-long v11, v1, v8

    .line 295
    if-eqz v11, :cond_10

    .line 297
    iget-wide v11, v0, Landroidx/media3/extractor/ts/n;->l:J

    .line 299
    add-long/2addr v1, v11

    .line 300
    goto :goto_7

    .line 301
    :cond_10
    move-wide v1, v8

    .line 302
    :goto_7
    iput-wide v1, v0, Landroidx/media3/extractor/ts/n;->o:J

    .line 304
    iput-boolean v10, v0, Landroidx/media3/extractor/ts/n;->p:Z

    .line 306
    iput-wide v8, v0, Landroidx/media3/extractor/ts/n;->m:J

    .line 308
    const/4 v1, 0x1

    .line 309
    iput-boolean v1, v0, Landroidx/media3/extractor/ts/n;->j:Z

    .line 311
    :goto_8
    if-nez v5, :cond_11

    .line 313
    move v10, v1

    .line 314
    :cond_11
    iput-boolean v10, v0, Landroidx/media3/extractor/ts/n;->q:Z

    .line 316
    :goto_9
    move v2, v4

    .line 317
    move v1, v7

    .line 318
    goto/16 :goto_0
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/n;->g:[Z

    .line 3
    invoke-static {v0}, Landroidx/media3/container/h;->c([Z)V

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/ts/n;->h:Landroidx/media3/extractor/ts/n$a;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/n$a;->c()V

    .line 11
    iget-object v0, p0, Landroidx/media3/extractor/ts/n;->f:Landroidx/media3/extractor/ts/w;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 18
    :cond_0
    const-wide/16 v0, 0x0

    .line 20
    iput-wide v0, p0, Landroidx/media3/extractor/ts/n;->i:J

    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/n;->j:Z

    .line 25
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    iput-wide v0, p0, Landroidx/media3/extractor/ts/n;->m:J

    .line 32
    iput-wide v0, p0, Landroidx/media3/extractor/ts/n;->o:J

    .line 34
    return-void
.end method

.method public c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->a()V

    .line 4
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->b()Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/media3/extractor/ts/n;->a:Ljava/lang/String;

    .line 10
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->c()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Landroidx/media3/extractor/ts/n;->b:Landroidx/media3/extractor/a1;

    .line 21
    iget-object v0, p0, Landroidx/media3/extractor/ts/n;->c:Landroidx/media3/extractor/ts/p0;

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/ts/p0;->c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V

    .line 28
    :cond_0
    return-void
.end method

.method public d(JI)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/extractor/ts/n;->m:J

    .line 3
    return-void
.end method

.method public e(Z)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/n;->b:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    if-eqz p1, :cond_0

    .line 8
    iget-boolean v4, p0, Landroidx/media3/extractor/ts/n;->p:Z

    .line 10
    iget-wide v0, p0, Landroidx/media3/extractor/ts/n;->i:J

    .line 12
    iget-wide v2, p0, Landroidx/media3/extractor/ts/n;->n:J

    .line 14
    sub-long/2addr v0, v2

    .line 15
    long-to-int v5, v0

    .line 16
    iget-object v1, p0, Landroidx/media3/extractor/ts/n;->b:Landroidx/media3/extractor/a1;

    .line 18
    iget-wide v2, p0, Landroidx/media3/extractor/ts/n;->o:J

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    invoke-interface/range {v1 .. v7}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 25
    :cond_0
    return-void
.end method

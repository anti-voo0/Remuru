.class public final Landroidx/media3/extractor/mp3/g;
.super Ljava/lang/Object;
.source "Mp3Extractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/mp3/g$a;
    }
.end annotation


# static fields
.field public static final A:I = 0x1

.field public static final B:I = 0x2

.field public static final C:I = 0x4

.field public static final D:I = 0x8

.field private static final E:Ljava/lang/String;

.field private static final F:Landroidx/media3/extractor/metadata/id3/h$a;

.field private static final G:I = 0x20000

.field private static final H:I = 0xa

.field private static final I:I = -0x1f400

.field private static final J:I = 0x58696e67

.field private static final K:I = 0x496e666f

.field private static final L:I = 0x56425249

.field private static final M:I

.field public static final z:Landroidx/media3/extractor/x;


# instance fields
.field private final d:I

.field private final e:J

.field private final f:Landroidx/media3/common/util/s0;

.field private final g:Landroidx/media3/extractor/o0$a;

.field private final h:Landroidx/media3/extractor/k0;

.field private final i:Landroidx/media3/extractor/m0;

.field private final j:Landroidx/media3/extractor/a1;

.field private k:Landroidx/media3/extractor/u;

.field private l:Landroidx/media3/extractor/a1;

.field private m:Landroidx/media3/extractor/a1;

.field private n:I

.field private o:Landroidx/media3/common/g1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:Landroidx/media3/common/g1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private q:J

.field private r:J

.field private s:J

.field private t:J

.field private u:I

.field private v:Landroidx/media3/extractor/mp3/i;

.field private w:Z

.field private x:Z

.field private y:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "Mp3Extractor"

    sput-object v0, Landroidx/media3/extractor/mp3/g;->E:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/media3/extractor/mp3/d;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/extractor/mp3/g;->z:Landroidx/media3/extractor/x;

    .line 8
    new-instance v0, Landroidx/media3/extractor/mp3/e;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/media3/extractor/mp3/g;->F:Landroidx/media3/extractor/metadata/id3/h$a;

    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/extractor/mp3/g;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .prologue
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    invoke-direct {p0, p1, v0, v1}, Landroidx/media3/extractor/mp3/g;-><init>(IJ)V

    return-void
.end method

.method public constructor <init>(IJ)V
    .locals 1

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x2

    if-eqz v0, :cond_0

    or-int/lit8 p1, p1, 0x1

    .line 4
    :cond_0
    iput p1, p0, Landroidx/media3/extractor/mp3/g;->d:I

    .line 5
    iput-wide p2, p0, Landroidx/media3/extractor/mp3/g;->e:J

    .line 6
    new-instance p1, Landroidx/media3/common/util/s0;

    const/16 p2, 0xa

    invoke-direct {p1, p2}, Landroidx/media3/common/util/s0;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/extractor/mp3/g;->f:Landroidx/media3/common/util/s0;

    .line 7
    new-instance p1, Landroidx/media3/extractor/o0$a;

    .line 8
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 10
    new-instance p1, Landroidx/media3/extractor/k0;

    invoke-direct {p1}, Landroidx/media3/extractor/k0;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp3/g;->h:Landroidx/media3/extractor/k0;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    iput-wide p1, p0, Landroidx/media3/extractor/mp3/g;->q:J

    .line 12
    new-instance p1, Landroidx/media3/extractor/m0;

    invoke-direct {p1}, Landroidx/media3/extractor/m0;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp3/g;->i:Landroidx/media3/extractor/m0;

    .line 13
    new-instance p1, Landroidx/media3/extractor/o;

    invoke-direct {p1}, Landroidx/media3/extractor/o;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp3/g;->j:Landroidx/media3/extractor/a1;

    .line 14
    iput-object p1, p0, Landroidx/media3/extractor/mp3/g;->m:Landroidx/media3/extractor/a1;

    const-wide/16 p1, -0x1

    .line 15
    iput-wide p1, p0, Landroidx/media3/extractor/mp3/g;->t:J

    return-void
.end method

.method public static synthetic g(Landroidx/media3/extractor/metadata/id3/n;)Z
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/extractor/metadata/id3/i;->a:Ljava/lang/String;

    .line 3
    const-string v0, "TLEN"

    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static synthetic h()[Landroidx/media3/extractor/s;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/mp3/g;

    .line 3
    invoke-direct {v0}, Landroidx/media3/extractor/mp3/g;-><init>()V

    .line 6
    const/4 v1, 0x1

    .line 7
    new-array v1, v1, [Landroidx/media3/extractor/s;

    .line 9
    const/4 v2, 0x0

    .line 10
    aput-object v0, v1, v2

    .line 12
    return-object v1
.end method

.method public static synthetic i(IIIII)Z
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x43

    .line 3
    const/4 v1, 0x2

    .line 4
    const/16 v2, 0x4d

    .line 6
    if-ne p1, v0, :cond_0

    .line 8
    const/16 v0, 0x4f

    .line 10
    if-ne p2, v0, :cond_0

    .line 12
    if-ne p3, v2, :cond_0

    .line 14
    if-eq p4, v2, :cond_1

    .line 16
    if-eq p0, v1, :cond_1

    .line 18
    :cond_0
    if-ne p1, v2, :cond_2

    .line 20
    const/16 p1, 0x4c

    .line 22
    if-ne p2, p1, :cond_2

    .line 24
    if-ne p3, p1, :cond_2

    .line 26
    const/16 p1, 0x54

    .line 28
    if-eq p4, p1, :cond_1

    .line 30
    if-ne p0, v1, :cond_2

    .line 32
    :cond_1
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method private j()V
    .locals 1
    .annotation runtime Lxc/d;
        value = {
            "extractorOutput",
            "realTrackOutput"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->l:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->k:Landroidx/media3/extractor/u;

    .line 8
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    return-void
.end method

.method private k(Landroidx/media3/extractor/t;)Landroidx/media3/extractor/mp3/i;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "realTrackOutput"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-direct/range {p0 .. p1}, Landroidx/media3/extractor/mp3/g;->t(Landroidx/media3/extractor/t;)Landroidx/media3/extractor/mp3/i;

    .line 8
    move-result-object v2

    .line 9
    iget-object v3, v0, Landroidx/media3/extractor/mp3/g;->o:Landroidx/media3/common/g1;

    .line 11
    invoke-interface {v1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 14
    move-result-wide v4

    .line 15
    invoke-static {v3, v4, v5}, Landroidx/media3/extractor/mp3/g;->s(Landroidx/media3/common/g1;J)Landroidx/media3/extractor/mp3/c;

    .line 18
    move-result-object v3

    .line 19
    iget-boolean v4, v0, Landroidx/media3/extractor/mp3/g;->w:Z

    .line 21
    if-eqz v4, :cond_0

    .line 23
    new-instance v1, Landroidx/media3/extractor/mp3/i$a;

    .line 25
    invoke-direct {v1}, Landroidx/media3/extractor/mp3/i$a;-><init>()V

    .line 28
    return-object v1

    .line 29
    :cond_0
    if-eqz v3, :cond_1

    .line 31
    move-object v2, v3

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    if-eqz v2, :cond_2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 v2, 0x0

    .line 37
    :goto_0
    const/4 v3, 0x0

    .line 38
    const/4 v4, 0x1

    .line 39
    if-nez v2, :cond_4

    .line 41
    iget v2, v0, Landroidx/media3/extractor/mp3/g;->d:I

    .line 43
    and-int/lit8 v2, v2, 0x2

    .line 45
    if-eqz v2, :cond_3

    .line 47
    move v2, v4

    .line 48
    goto :goto_1

    .line 49
    :cond_3
    move v2, v3

    .line 50
    :goto_1
    invoke-direct {v0, v1, v2}, Landroidx/media3/extractor/mp3/g;->o(Landroidx/media3/extractor/t;Z)Landroidx/media3/extractor/mp3/i;

    .line 53
    move-result-object v2

    .line 54
    :cond_4
    iget v5, v0, Landroidx/media3/extractor/mp3/g;->d:I

    .line 56
    and-int/lit8 v5, v5, 0x4

    .line 58
    if-eqz v5, :cond_5

    .line 60
    invoke-interface {v2}, Landroidx/media3/extractor/s0;->d()Z

    .line 63
    move-result v5

    .line 64
    if-nez v5, :cond_5

    .line 66
    new-instance v6, Landroidx/media3/extractor/mp3/b;

    .line 68
    invoke-interface {v2}, Landroidx/media3/extractor/s0;->k()J

    .line 71
    move-result-wide v7

    .line 72
    invoke-interface {v1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 75
    move-result-wide v9

    .line 76
    invoke-interface {v2}, Landroidx/media3/extractor/mp3/i;->h()J

    .line 79
    move-result-wide v11

    .line 80
    invoke-direct/range {v6 .. v12}, Landroidx/media3/extractor/mp3/b;-><init>(JJJ)V

    .line 83
    move-object v2, v6

    .line 84
    :cond_5
    invoke-direct {v0, v2}, Landroidx/media3/extractor/mp3/g;->y(Landroidx/media3/extractor/mp3/i;)Z

    .line 87
    move-result v5

    .line 88
    if-eqz v5, :cond_9

    .line 90
    invoke-interface {v2}, Landroidx/media3/extractor/s0;->k()J

    .line 93
    move-result-wide v5

    .line 94
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 99
    cmp-long v5, v5, v7

    .line 101
    if-eqz v5, :cond_9

    .line 103
    invoke-interface {v2}, Landroidx/media3/extractor/mp3/i;->h()J

    .line 106
    move-result-wide v5

    .line 107
    const-wide/16 v7, -0x1

    .line 109
    cmp-long v5, v5, v7

    .line 111
    if-nez v5, :cond_6

    .line 113
    invoke-interface {v1}, Landroidx/media3/extractor/t;->getLength()J

    .line 116
    move-result-wide v5

    .line 117
    cmp-long v5, v5, v7

    .line 119
    if-eqz v5, :cond_9

    .line 121
    :cond_6
    invoke-interface {v2}, Landroidx/media3/extractor/mp3/i;->f()J

    .line 124
    move-result-wide v3

    .line 125
    cmp-long v3, v3, v7

    .line 127
    if-eqz v3, :cond_7

    .line 129
    invoke-interface {v2}, Landroidx/media3/extractor/mp3/i;->f()J

    .line 132
    move-result-wide v3

    .line 133
    :goto_2
    move-wide v12, v3

    .line 134
    goto :goto_3

    .line 135
    :cond_7
    const-wide/16 v3, 0x0

    .line 137
    goto :goto_2

    .line 138
    :goto_3
    invoke-interface {v2}, Landroidx/media3/extractor/mp3/i;->h()J

    .line 141
    move-result-wide v3

    .line 142
    cmp-long v3, v3, v7

    .line 144
    if-eqz v3, :cond_8

    .line 146
    invoke-interface {v2}, Landroidx/media3/extractor/mp3/i;->h()J

    .line 149
    move-result-wide v3

    .line 150
    :goto_4
    move-wide v10, v3

    .line 151
    goto :goto_5

    .line 152
    :cond_8
    invoke-interface {v1}, Landroidx/media3/extractor/t;->getLength()J

    .line 155
    move-result-wide v3

    .line 156
    goto :goto_4

    .line 157
    :goto_5
    sub-long v3, v10, v12

    .line 159
    invoke-interface {v2}, Landroidx/media3/extractor/s0;->k()J

    .line 162
    move-result-wide v7

    .line 163
    sget-object v9, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    .line 165
    const-wide/32 v5, 0x7a1200

    .line 168
    invoke-static/range {v3 .. v9}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 171
    move-result-wide v1

    .line 172
    invoke-static {v1, v2}, Lcom/google/common/primitives/l;->A(J)I

    .line 175
    move-result v14

    .line 176
    new-instance v9, Landroidx/media3/extractor/mp3/a;

    .line 178
    const/4 v15, -0x1

    .line 179
    const/16 v16, 0x0

    .line 181
    invoke-direct/range {v9 .. v16}, Landroidx/media3/extractor/mp3/a;-><init>(JJIIZ)V

    .line 184
    move-object v2, v9

    .line 185
    goto :goto_6

    .line 186
    :cond_9
    invoke-direct {v0, v2}, Landroidx/media3/extractor/mp3/g;->y(Landroidx/media3/extractor/mp3/i;)Z

    .line 189
    move-result v5

    .line 190
    if-eqz v5, :cond_b

    .line 192
    iget v2, v0, Landroidx/media3/extractor/mp3/g;->d:I

    .line 194
    and-int/lit8 v2, v2, 0x2

    .line 196
    if-eqz v2, :cond_a

    .line 198
    move v3, v4

    .line 199
    :cond_a
    invoke-direct {v0, v1, v3}, Landroidx/media3/extractor/mp3/g;->o(Landroidx/media3/extractor/t;Z)Landroidx/media3/extractor/mp3/i;

    .line 202
    move-result-object v2

    .line 203
    :cond_b
    :goto_6
    iget-object v1, v0, Landroidx/media3/extractor/mp3/g;->l:Landroidx/media3/extractor/a1;

    .line 205
    invoke-interface {v2}, Landroidx/media3/extractor/s0;->k()J

    .line 208
    move-result-wide v3

    .line 209
    invoke-interface {v1, v3, v4}, Landroidx/media3/extractor/a1;->c(J)V

    .line 212
    return-object v2
.end method

.method private l(J)J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/g;->q:J

    .line 3
    const-wide/32 v2, 0xf4240

    .line 6
    mul-long/2addr p1, v2

    .line 7
    iget-object v2, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 9
    iget v2, v2, Landroidx/media3/extractor/o0$a;->d:I

    .line 11
    int-to-long v2, v2

    .line 12
    div-long/2addr p1, v2

    .line 13
    add-long/2addr p1, v0

    .line 14
    return-wide p1
.end method

.method private n(JLandroidx/media3/extractor/mp3/k;J)Landroidx/media3/extractor/mp3/i;
    .locals 15
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    invoke-virtual {v0}, Landroidx/media3/extractor/mp3/k;->a()J

    .line 6
    move-result-wide v5

    .line 7
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    cmp-long v1, v5, v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-nez v1, :cond_0

    .line 17
    return-object v2

    .line 18
    :cond_0
    iget-wide v3, v0, Landroidx/media3/extractor/mp3/k;->c:J

    .line 20
    const-wide/16 v7, -0x1

    .line 22
    cmp-long v1, v3, v7

    .line 24
    if-eqz v1, :cond_1

    .line 26
    add-long v1, p1, v3

    .line 28
    iget-object v7, v0, Landroidx/media3/extractor/mp3/k;->a:Landroidx/media3/extractor/o0$a;

    .line 30
    iget v7, v7, Landroidx/media3/extractor/o0$a;->c:I

    .line 32
    int-to-long v7, v7

    .line 33
    sub-long/2addr v3, v7

    .line 34
    move-wide v8, v1

    .line 35
    :goto_0
    move-wide v1, v3

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    cmp-long v1, p4, v7

    .line 39
    if-eqz v1, :cond_2

    .line 41
    sub-long v1, p4, p1

    .line 43
    iget-object v3, v0, Landroidx/media3/extractor/mp3/k;->a:Landroidx/media3/extractor/o0$a;

    .line 45
    iget v3, v3, Landroidx/media3/extractor/o0$a;->c:I

    .line 47
    int-to-long v3, v3

    .line 48
    sub-long v3, v1, v3

    .line 50
    move-wide/from16 v8, p4

    .line 52
    goto :goto_0

    .line 53
    :goto_1
    sget-object v7, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    .line 55
    const-wide/32 v3, 0x7a1200

    .line 58
    invoke-static/range {v1 .. v7}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 61
    move-result-wide v3

    .line 62
    invoke-static {v3, v4}, Lcom/google/common/primitives/l;->e(J)I

    .line 65
    move-result v12

    .line 66
    iget-wide v3, v0, Landroidx/media3/extractor/mp3/k;->b:J

    .line 68
    invoke-static {v1, v2, v3, v4, v7}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 71
    move-result-wide v1

    .line 72
    invoke-static {v1, v2}, Lcom/google/common/primitives/l;->e(J)I

    .line 75
    move-result v13

    .line 76
    new-instance v7, Landroidx/media3/extractor/mp3/a;

    .line 78
    iget-object v0, v0, Landroidx/media3/extractor/mp3/k;->a:Landroidx/media3/extractor/o0$a;

    .line 80
    iget v0, v0, Landroidx/media3/extractor/o0$a;->c:I

    .line 82
    int-to-long v0, v0

    .line 83
    add-long v10, p1, v0

    .line 85
    const/4 v14, 0x0

    .line 86
    invoke-direct/range {v7 .. v14}, Landroidx/media3/extractor/mp3/a;-><init>(JJIIZ)V

    .line 89
    return-object v7

    .line 90
    :cond_2
    return-object v2
.end method

.method private o(Landroidx/media3/extractor/t;Z)Landroidx/media3/extractor/mp3/i;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->f:Landroidx/media3/common/util/s0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x4

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-interface {p1, v0, v2, v1}, Landroidx/media3/extractor/t;->j([BII)V

    .line 12
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->f:Landroidx/media3/common/util/s0;

    .line 14
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 17
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 19
    iget-object v1, p0, Landroidx/media3/extractor/mp3/g;->f:Landroidx/media3/common/util/s0;

    .line 21
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->B()I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {v0, v1}, Landroidx/media3/extractor/o0$a;->a(I)Z

    .line 28
    new-instance v2, Landroidx/media3/extractor/mp3/a;

    .line 30
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 33
    move-result-wide v3

    .line 34
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 37
    move-result-wide v5

    .line 38
    iget-object v7, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 40
    move v8, p2

    .line 41
    invoke-direct/range {v2 .. v8}, Landroidx/media3/extractor/mp3/a;-><init>(JJLandroidx/media3/extractor/o0$a;Z)V

    .line 44
    return-object v2
.end method

.method private static p(Landroidx/media3/common/g1;)J
    .locals 4
    .param p0    # Landroidx/media3/common/g1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    if-nez p0, :cond_0

    .line 8
    return-wide v0

    .line 9
    :cond_0
    new-instance v2, Landroidx/media3/extractor/mp3/f;

    .line 11
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 14
    const-class v3, Landroidx/media3/extractor/metadata/id3/n;

    .line 16
    invoke-virtual {p0, v3, v2}, Landroidx/media3/common/g1;->h(Ljava/lang/Class;Lcom/google/common/base/k0;)Landroidx/media3/common/g1$a;

    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Landroidx/media3/extractor/metadata/id3/n;

    .line 22
    if-nez p0, :cond_1

    .line 24
    return-wide v0

    .line 25
    :cond_1
    iget-object p0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Ljava/lang/String;

    .line 34
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 37
    move-result-wide v0

    .line 38
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 41
    move-result-wide v0

    .line 42
    return-wide v0
.end method

.method private static q(Landroidx/media3/common/util/s0;I)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->j()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v1, p1, 0x4

    .line 7
    if-lt v0, v1, :cond_1

    .line 9
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 12
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 15
    move-result p1

    .line 16
    const v0, 0x58696e67

    .line 19
    if-eq p1, v0, :cond_0

    .line 21
    const v0, 0x496e666f

    .line 24
    if-ne p1, v0, :cond_1

    .line 26
    :cond_0
    return p1

    .line 27
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->j()I

    .line 30
    move-result p1

    .line 31
    const/16 v0, 0x28

    .line 33
    if-lt p1, v0, :cond_2

    .line 35
    const/16 p1, 0x24

    .line 37
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 40
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 43
    move-result p0

    .line 44
    const p1, 0x56425249

    .line 47
    if-ne p0, p1, :cond_2

    .line 49
    return p1

    .line 50
    :cond_2
    const/4 p0, 0x0

    .line 51
    return p0
.end method

.method private static r(IJ)Z
    .locals 4

    .prologue
    .line 1
    const v0, -0x1f400

    .line 4
    and-int/2addr p0, v0

    .line 5
    int-to-long v0, p0

    .line 6
    const-wide/32 v2, -0x1f400

    .line 9
    and-long p0, p1, v2

    .line 11
    cmp-long p0, v0, p0

    .line 13
    if-nez p0, :cond_0

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method private static s(Landroidx/media3/common/g1;J)Landroidx/media3/extractor/mp3/c;
    .locals 4
    .param p0    # Landroidx/media3/common/g1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    const-class v1, Landroidx/media3/extractor/metadata/id3/l;

    .line 7
    invoke-virtual {p0, v1}, Landroidx/media3/common/g1;->g(Ljava/lang/Class;)Landroidx/media3/common/g1$a;

    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroidx/media3/extractor/metadata/id3/l;

    .line 13
    if-nez v1, :cond_1

    .line 15
    return-object v0

    .line 16
    :cond_1
    invoke-static {p0}, Landroidx/media3/extractor/mp3/g;->p(Landroidx/media3/common/g1;)J

    .line 19
    move-result-wide v2

    .line 20
    invoke-static {p1, p2, v1, v2, v3}, Landroidx/media3/extractor/mp3/c;->c(JLandroidx/media3/extractor/metadata/id3/l;J)Landroidx/media3/extractor/mp3/c;

    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method private t(Landroidx/media3/extractor/t;)Landroidx/media3/extractor/mp3/i;
    .locals 12
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v5, Landroidx/media3/common/util/s0;

    .line 3
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 5
    iget v0, v0, Landroidx/media3/extractor/o0$a;->c:I

    .line 7
    invoke-direct {v5, v0}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 10
    invoke-virtual {v5}, Landroidx/media3/common/util/s0;->f()[B

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 16
    iget v1, v1, Landroidx/media3/extractor/o0$a;->c:I

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-interface {p1, v0, v2, v1}, Landroidx/media3/extractor/t;->j([BII)V

    .line 22
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 24
    iget v1, v0, Landroidx/media3/extractor/o0$a;->a:I

    .line 26
    const/4 v2, 0x1

    .line 27
    and-int/2addr v1, v2

    .line 28
    const/16 v3, 0x15

    .line 30
    if-eqz v1, :cond_0

    .line 32
    iget v0, v0, Landroidx/media3/extractor/o0$a;->e:I

    .line 34
    if-eq v0, v2, :cond_2

    .line 36
    const/16 v3, 0x24

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget v0, v0, Landroidx/media3/extractor/o0$a;->e:I

    .line 41
    if-eq v0, v2, :cond_1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/16 v3, 0xd

    .line 46
    :cond_2
    :goto_0
    invoke-static {v5, v3}, Landroidx/media3/extractor/mp3/g;->q(Landroidx/media3/common/util/s0;I)I

    .line 49
    move-result v0

    .line 50
    const v1, 0x496e666f

    .line 53
    const v2, 0x58696e67

    .line 56
    if-eq v0, v1, :cond_4

    .line 58
    const v1, 0x56425249

    .line 61
    if-eq v0, v1, :cond_3

    .line 63
    if-eq v0, v2, :cond_4

    .line 65
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 68
    const/4 p1, 0x0

    .line 69
    return-object p1

    .line 70
    :cond_3
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 73
    move-result-wide v0

    .line 74
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 77
    move-result-wide v2

    .line 78
    iget-object v4, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 80
    invoke-static/range {v0 .. v5}, Landroidx/media3/extractor/mp3/j;->c(JJLandroidx/media3/extractor/o0$a;Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/mp3/j;

    .line 83
    move-result-object v0

    .line 84
    iget-object v1, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 86
    iget v1, v1, Landroidx/media3/extractor/o0$a;->c:I

    .line 88
    invoke-interface {p1, v1}, Landroidx/media3/extractor/t;->r(I)V

    .line 91
    return-object v0

    .line 92
    :cond_4
    iget-object v1, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 94
    invoke-static {v1, v5}, Landroidx/media3/extractor/mp3/k;->c(Landroidx/media3/extractor/o0$a;Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/mp3/k;

    .line 97
    move-result-object v9

    .line 98
    iget-object v1, p0, Landroidx/media3/extractor/mp3/g;->h:Landroidx/media3/extractor/k0;

    .line 100
    invoke-virtual {v1}, Landroidx/media3/extractor/k0;->c()Z

    .line 103
    move-result v1

    .line 104
    if-nez v1, :cond_5

    .line 106
    iget v1, v9, Landroidx/media3/extractor/mp3/k;->e:I

    .line 108
    const/4 v3, -0x1

    .line 109
    if-eq v1, v3, :cond_5

    .line 111
    iget v4, v9, Landroidx/media3/extractor/mp3/k;->f:I

    .line 113
    if-eq v4, v3, :cond_5

    .line 115
    iget-object v3, p0, Landroidx/media3/extractor/mp3/g;->h:Landroidx/media3/extractor/k0;

    .line 117
    iput v1, v3, Landroidx/media3/extractor/k0;->a:I

    .line 119
    iput v4, v3, Landroidx/media3/extractor/k0;->b:I

    .line 121
    :cond_5
    invoke-virtual {v9}, Landroidx/media3/extractor/mp3/k;->b()Landroidx/media3/common/g1;

    .line 124
    move-result-object v1

    .line 125
    iput-object v1, p0, Landroidx/media3/extractor/mp3/g;->p:Landroidx/media3/common/g1;

    .line 127
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 130
    move-result-wide v7

    .line 131
    iget-object v1, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 133
    iget v1, v1, Landroidx/media3/extractor/o0$a;->c:I

    .line 135
    invoke-interface {p1, v1}, Landroidx/media3/extractor/t;->r(I)V

    .line 138
    if-ne v0, v2, :cond_6

    .line 140
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 143
    move-result-wide v0

    .line 144
    invoke-static {v9, v7, v8, v0, v1}, Landroidx/media3/extractor/mp3/l;->c(Landroidx/media3/extractor/mp3/k;JJ)Landroidx/media3/extractor/mp3/l;

    .line 147
    move-result-object p1

    .line 148
    return-object p1

    .line 149
    :cond_6
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 152
    move-result-wide v10

    .line 153
    move-object v6, p0

    .line 154
    invoke-direct/range {v6 .. v11}, Landroidx/media3/extractor/mp3/g;->n(JLandroidx/media3/extractor/mp3/k;J)Landroidx/media3/extractor/mp3/i;

    .line 157
    move-result-object p1

    .line 158
    return-object p1
.end method

.method private u()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 3
    instance-of v1, v0, Landroidx/media3/extractor/mp3/a;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Landroidx/media3/extractor/j;

    .line 9
    invoke-virtual {v0}, Landroidx/media3/extractor/j;->d()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/g;->t:J

    .line 17
    const-wide/16 v2, -0x1

    .line 19
    cmp-long v2, v0, v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    iget-object v2, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 25
    invoke-interface {v2}, Landroidx/media3/extractor/mp3/i;->h()J

    .line 28
    move-result-wide v2

    .line 29
    cmp-long v0, v0, v2

    .line 31
    if-eqz v0, :cond_0

    .line 33
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 35
    check-cast v0, Landroidx/media3/extractor/mp3/a;

    .line 37
    iget-wide v1, p0, Landroidx/media3/extractor/mp3/g;->t:J

    .line 39
    invoke-virtual {v0, v1, v2}, Landroidx/media3/extractor/mp3/a;->n(J)Landroidx/media3/extractor/mp3/a;

    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 45
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->k:Landroidx/media3/extractor/u;

    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    iget-object v1, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 52
    invoke-interface {v0, v1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 55
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->l:Landroidx/media3/extractor/a1;

    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    iget-object v1, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 62
    invoke-interface {v1}, Landroidx/media3/extractor/s0;->k()J

    .line 65
    move-result-wide v1

    .line 66
    invoke-interface {v0, v1, v2}, Landroidx/media3/extractor/a1;->c(J)V

    .line 69
    :cond_0
    return-void
.end method

.method private v(Landroidx/media3/extractor/t;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0}, Landroidx/media3/extractor/mp3/i;->h()J

    .line 9
    move-result-wide v2

    .line 10
    const-wide/16 v4, -0x1

    .line 12
    cmp-long v0, v2, v4

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-interface {p1}, Landroidx/media3/extractor/t;->p()J

    .line 19
    move-result-wide v4

    .line 20
    const-wide/16 v6, 0x4

    .line 22
    sub-long/2addr v2, v6

    .line 23
    cmp-long v0, v4, v2

    .line 25
    if-lez v0, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_0
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->f:Landroidx/media3/common/util/s0;

    .line 30
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 33
    move-result-object v0

    .line 34
    const/4 v2, 0x0

    .line 35
    const/4 v3, 0x4

    .line 36
    invoke-interface {p1, v0, v2, v3, v1}, Landroidx/media3/extractor/t;->n([BIIZ)Z

    .line 39
    move-result p1
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    xor-int/2addr p1, v1

    .line 41
    return p1

    .line 42
    :catch_0
    :goto_0
    return v1
.end method

.method private w(Landroidx/media3/extractor/t;)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "extractorOutput",
            "realTrackOutput"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp3/g;->n:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    :try_start_0
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/mp3/g;->z(Landroidx/media3/extractor/t;Z)Z
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    goto :goto_0

    .line 10
    :catch_0
    const/4 p1, -0x1

    .line 11
    return p1

    .line 12
    :cond_0
    :goto_0
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 14
    if-nez v0, :cond_4

    .line 16
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp3/g;->k(Landroidx/media3/extractor/t;)Landroidx/media3/extractor/mp3/i;

    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 22
    iget-object v1, p0, Landroidx/media3/extractor/mp3/g;->k:Landroidx/media3/extractor/u;

    .line 24
    invoke-interface {v1, v0}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 27
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->o:Landroidx/media3/common/g1;

    .line 29
    if-eqz v0, :cond_1

    .line 31
    iget v1, p0, Landroidx/media3/extractor/mp3/g;->d:I

    .line 33
    and-int/lit8 v1, v1, 0x8

    .line 35
    if-nez v1, :cond_1

    .line 37
    iget-object v1, p0, Landroidx/media3/extractor/mp3/g;->p:Landroidx/media3/common/g1;

    .line 39
    if-eqz v1, :cond_2

    .line 41
    invoke-virtual {v0, v1}, Landroidx/media3/common/g1;->b(Landroidx/media3/common/g1;)Landroidx/media3/common/g1;

    .line 44
    move-result-object v0

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->p:Landroidx/media3/common/g1;

    .line 48
    :cond_2
    :goto_1
    new-instance v1, Landroidx/media3/common/m0$b;

    .line 50
    invoke-direct {v1}, Landroidx/media3/common/m0$b;-><init>()V

    .line 53
    const-string v2, "audio/mpeg"

    .line 55
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 58
    iget-object v2, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 60
    iget-object v2, v2, Landroidx/media3/extractor/o0$a;->b:Ljava/lang/String;

    .line 62
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 65
    const/16 v2, 0x1000

    .line 67
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->p0(I)Landroidx/media3/common/m0$b;

    .line 70
    iget-object v2, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 72
    iget v2, v2, Landroidx/media3/extractor/o0$a;->e:I

    .line 74
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 77
    iget-object v2, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 79
    iget v2, v2, Landroidx/media3/extractor/o0$a;->d:I

    .line 81
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 84
    iget-object v2, p0, Landroidx/media3/extractor/mp3/g;->h:Landroidx/media3/extractor/k0;

    .line 86
    iget v2, v2, Landroidx/media3/extractor/k0;->a:I

    .line 88
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->e0(I)Landroidx/media3/common/m0$b;

    .line 91
    iget-object v2, p0, Landroidx/media3/extractor/mp3/g;->h:Landroidx/media3/extractor/k0;

    .line 93
    iget v2, v2, Landroidx/media3/extractor/k0;->b:I

    .line 95
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->f0(I)Landroidx/media3/common/m0$b;

    .line 98
    invoke-virtual {v1, v0}, Landroidx/media3/common/m0$b;->s0(Landroidx/media3/common/g1;)Landroidx/media3/common/m0$b;

    .line 101
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 103
    invoke-interface {v0}, Landroidx/media3/extractor/mp3/i;->j()I

    .line 106
    move-result v0

    .line 107
    const v2, -0x7fffffff

    .line 110
    if-eq v0, v2, :cond_3

    .line 112
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 114
    invoke-interface {v0}, Landroidx/media3/extractor/mp3/i;->j()I

    .line 117
    move-result v0

    .line 118
    invoke-virtual {v1, v0}, Landroidx/media3/common/m0$b;->T(I)Landroidx/media3/common/m0$b;

    .line 121
    :cond_3
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->m:Landroidx/media3/extractor/a1;

    .line 123
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 126
    move-result-object v1

    .line 127
    invoke-interface {v0, v1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 130
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 133
    move-result-wide v0

    .line 134
    iput-wide v0, p0, Landroidx/media3/extractor/mp3/g;->s:J

    .line 136
    goto :goto_2

    .line 137
    :cond_4
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/g;->s:J

    .line 139
    const-wide/16 v2, 0x0

    .line 141
    cmp-long v0, v0, v2

    .line 143
    if-eqz v0, :cond_5

    .line 145
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 148
    move-result-wide v0

    .line 149
    iget-wide v2, p0, Landroidx/media3/extractor/mp3/g;->s:J

    .line 151
    cmp-long v4, v0, v2

    .line 153
    if-gez v4, :cond_5

    .line 155
    sub-long/2addr v2, v0

    .line 156
    long-to-int v0, v2

    .line 157
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 160
    :cond_5
    :goto_2
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp3/g;->x(Landroidx/media3/extractor/t;)I

    .line 163
    move-result p1

    .line 164
    return p1
.end method

.method private x(Landroidx/media3/extractor/t;)I
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "realTrackOutput",
            "seeker"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp3/g;->u:I

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, -0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    if-nez v0, :cond_4

    .line 8
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 11
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp3/g;->v(Landroidx/media3/extractor/t;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto/16 :goto_2

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->f:Landroidx/media3/common/util/s0;

    .line 21
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 24
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->f:Landroidx/media3/common/util/s0;

    .line 26
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 29
    move-result v0

    .line 30
    iget v4, p0, Landroidx/media3/extractor/mp3/g;->n:I

    .line 32
    int-to-long v4, v4

    .line 33
    invoke-static {v0, v4, v5}, Landroidx/media3/extractor/mp3/g;->r(IJ)Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_3

    .line 39
    invoke-static {v0}, Landroidx/media3/extractor/o0;->j(I)I

    .line 42
    move-result v4

    .line 43
    if-ne v4, v2, :cond_1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v4, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 48
    invoke-virtual {v4, v0}, Landroidx/media3/extractor/o0$a;->a(I)Z

    .line 51
    iget-wide v4, p0, Landroidx/media3/extractor/mp3/g;->q:J

    .line 53
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 58
    cmp-long v0, v4, v6

    .line 60
    if-nez v0, :cond_2

    .line 62
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 64
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 67
    move-result-wide v4

    .line 68
    invoke-interface {v0, v4, v5}, Landroidx/media3/extractor/mp3/i;->a(J)J

    .line 71
    move-result-wide v4

    .line 72
    iput-wide v4, p0, Landroidx/media3/extractor/mp3/g;->q:J

    .line 74
    iget-wide v4, p0, Landroidx/media3/extractor/mp3/g;->e:J

    .line 76
    cmp-long v0, v4, v6

    .line 78
    if-eqz v0, :cond_2

    .line 80
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 82
    const-wide/16 v4, 0x0

    .line 84
    invoke-interface {v0, v4, v5}, Landroidx/media3/extractor/mp3/i;->a(J)J

    .line 87
    move-result-wide v4

    .line 88
    iget-wide v6, p0, Landroidx/media3/extractor/mp3/g;->q:J

    .line 90
    iget-wide v8, p0, Landroidx/media3/extractor/mp3/g;->e:J

    .line 92
    sub-long/2addr v8, v4

    .line 93
    add-long/2addr v8, v6

    .line 94
    iput-wide v8, p0, Landroidx/media3/extractor/mp3/g;->q:J

    .line 96
    :cond_2
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 98
    iget v0, v0, Landroidx/media3/extractor/o0$a;->c:I

    .line 100
    iput v0, p0, Landroidx/media3/extractor/mp3/g;->u:I

    .line 102
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 105
    move-result-wide v4

    .line 106
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 108
    iget v6, v0, Landroidx/media3/extractor/o0$a;->c:I

    .line 110
    int-to-long v6, v6

    .line 111
    add-long/2addr v4, v6

    .line 112
    iput-wide v4, p0, Landroidx/media3/extractor/mp3/g;->t:J

    .line 114
    iget-object v4, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 116
    instance-of v5, v4, Landroidx/media3/extractor/mp3/b;

    .line 118
    if-eqz v5, :cond_4

    .line 120
    check-cast v4, Landroidx/media3/extractor/mp3/b;

    .line 122
    iget-wide v5, p0, Landroidx/media3/extractor/mp3/g;->r:J

    .line 124
    iget v0, v0, Landroidx/media3/extractor/o0$a;->g:I

    .line 126
    int-to-long v7, v0

    .line 127
    add-long/2addr v5, v7

    .line 128
    invoke-direct {p0, v5, v6}, Landroidx/media3/extractor/mp3/g;->l(J)J

    .line 131
    move-result-wide v5

    .line 132
    iget-wide v7, p0, Landroidx/media3/extractor/mp3/g;->t:J

    .line 134
    invoke-virtual {v4, v5, v6, v7, v8}, Landroidx/media3/extractor/mp3/b;->l(JJ)V

    .line 137
    iget-boolean v0, p0, Landroidx/media3/extractor/mp3/g;->x:Z

    .line 139
    if-eqz v0, :cond_4

    .line 141
    iget-wide v5, p0, Landroidx/media3/extractor/mp3/g;->y:J

    .line 143
    invoke-virtual {v4, v5, v6}, Landroidx/media3/extractor/mp3/b;->c(J)Z

    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_4

    .line 149
    iput-boolean v3, p0, Landroidx/media3/extractor/mp3/g;->x:Z

    .line 151
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->l:Landroidx/media3/extractor/a1;

    .line 153
    iput-object v0, p0, Landroidx/media3/extractor/mp3/g;->m:Landroidx/media3/extractor/a1;

    .line 155
    goto :goto_1

    .line 156
    :cond_3
    :goto_0
    invoke-interface {p1, v1}, Landroidx/media3/extractor/t;->r(I)V

    .line 159
    iput v3, p0, Landroidx/media3/extractor/mp3/g;->n:I

    .line 161
    return v3

    .line 162
    :cond_4
    :goto_1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->m:Landroidx/media3/extractor/a1;

    .line 164
    iget v4, p0, Landroidx/media3/extractor/mp3/g;->u:I

    .line 166
    invoke-interface {v0, p1, v4, v1}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 169
    move-result p1

    .line 170
    if-ne p1, v2, :cond_5

    .line 172
    :goto_2
    return v2

    .line 173
    :cond_5
    iget v0, p0, Landroidx/media3/extractor/mp3/g;->u:I

    .line 175
    sub-int/2addr v0, p1

    .line 176
    iput v0, p0, Landroidx/media3/extractor/mp3/g;->u:I

    .line 178
    if-lez v0, :cond_6

    .line 180
    return v3

    .line 181
    :cond_6
    iget-object v4, p0, Landroidx/media3/extractor/mp3/g;->m:Landroidx/media3/extractor/a1;

    .line 183
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/g;->r:J

    .line 185
    invoke-direct {p0, v0, v1}, Landroidx/media3/extractor/mp3/g;->l(J)J

    .line 188
    move-result-wide v5

    .line 189
    iget-object p1, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 191
    iget v8, p1, Landroidx/media3/extractor/o0$a;->c:I

    .line 193
    const/4 v10, 0x0

    .line 194
    const/4 v7, 0x1

    .line 195
    const/4 v9, 0x0

    .line 196
    invoke-interface/range {v4 .. v10}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 199
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/g;->r:J

    .line 201
    iget-object p1, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 203
    iget p1, p1, Landroidx/media3/extractor/o0$a;->g:I

    .line 205
    int-to-long v4, p1

    .line 206
    add-long/2addr v0, v4

    .line 207
    iput-wide v0, p0, Landroidx/media3/extractor/mp3/g;->r:J

    .line 209
    iput v3, p0, Landroidx/media3/extractor/mp3/g;->u:I

    .line 211
    return v3
.end method

.method private y(Landroidx/media3/extractor/mp3/i;)Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/extractor/s0;->d()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    instance-of p1, p1, Landroidx/media3/extractor/mp3/a;

    .line 9
    if-nez p1, :cond_0

    .line 11
    iget p1, p0, Landroidx/media3/extractor/mp3/g;->d:I

    .line 13
    const/4 v0, 0x1

    .line 14
    and-int/2addr p1, v0

    .line 15
    if-eqz p1, :cond_0

    .line 17
    return v0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method private z(Landroidx/media3/extractor/t;Z)Z
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 4
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 7
    move-result-wide v0

    .line 8
    const-wide/16 v2, 0x0

    .line 10
    cmp-long v0, v0, v2

    .line 12
    const/high16 v1, 0x20000

    .line 14
    const/4 v2, 0x0

    .line 15
    if-nez v0, :cond_3

    .line 17
    iget v0, p0, Landroidx/media3/extractor/mp3/g;->d:I

    .line 19
    and-int/lit8 v0, v0, 0x8

    .line 21
    if-nez v0, :cond_0

    .line 23
    const/4 v0, 0x0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object v0, Landroidx/media3/extractor/mp3/g;->F:Landroidx/media3/extractor/metadata/id3/h$a;

    .line 27
    :goto_0
    iget-object v3, p0, Landroidx/media3/extractor/mp3/g;->i:Landroidx/media3/extractor/m0;

    .line 29
    invoke-virtual {v3, p1, v0, v1}, Landroidx/media3/extractor/m0;->b(Landroidx/media3/extractor/t;Landroidx/media3/extractor/metadata/id3/h$a;I)Landroidx/media3/common/g1;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Landroidx/media3/extractor/mp3/g;->o:Landroidx/media3/common/g1;

    .line 35
    if-eqz v0, :cond_1

    .line 37
    iget-object v3, p0, Landroidx/media3/extractor/mp3/g;->h:Landroidx/media3/extractor/k0;

    .line 39
    invoke-virtual {v3, v0}, Landroidx/media3/extractor/k0;->e(Landroidx/media3/common/g1;)Z

    .line 42
    :cond_1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->p()J

    .line 45
    move-result-wide v3

    .line 46
    long-to-int v0, v3

    .line 47
    if-nez p2, :cond_2

    .line 49
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 52
    :cond_2
    move v3, v2

    .line 53
    :goto_1
    move v4, v3

    .line 54
    move v5, v4

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    move v0, v2

    .line 57
    move v3, v0

    .line 58
    goto :goto_1

    .line 59
    :goto_2
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp3/g;->v(Landroidx/media3/extractor/t;)Z

    .line 62
    move-result v6

    .line 63
    const/4 v7, 0x1

    .line 64
    if-eqz v6, :cond_5

    .line 66
    if-lez v4, :cond_4

    .line 68
    goto :goto_4

    .line 69
    :cond_4
    invoke-direct {p0}, Landroidx/media3/extractor/mp3/g;->u()V

    .line 72
    new-instance p1, Ljava/io/EOFException;

    .line 74
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 77
    throw p1

    .line 78
    :cond_5
    iget-object v6, p0, Landroidx/media3/extractor/mp3/g;->f:Landroidx/media3/common/util/s0;

    .line 80
    invoke-virtual {v6, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 83
    iget-object v6, p0, Landroidx/media3/extractor/mp3/g;->f:Landroidx/media3/common/util/s0;

    .line 85
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->B()I

    .line 88
    move-result v6

    .line 89
    if-eqz v3, :cond_6

    .line 91
    int-to-long v8, v3

    .line 92
    invoke-static {v6, v8, v9}, Landroidx/media3/extractor/mp3/g;->r(IJ)Z

    .line 95
    move-result v8

    .line 96
    if-eqz v8, :cond_7

    .line 98
    :cond_6
    invoke-static {v6}, Landroidx/media3/extractor/o0;->j(I)I

    .line 101
    move-result v8

    .line 102
    const/4 v9, -0x1

    .line 103
    if-ne v8, v9, :cond_b

    .line 105
    :cond_7
    add-int/lit8 v3, v5, 0x1

    .line 107
    if-ne v5, v1, :cond_9

    .line 109
    if-eqz p2, :cond_8

    .line 111
    return v2

    .line 112
    :cond_8
    invoke-direct {p0}, Landroidx/media3/extractor/mp3/g;->u()V

    .line 115
    new-instance p1, Ljava/io/EOFException;

    .line 117
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 120
    throw p1

    .line 121
    :cond_9
    if-eqz p2, :cond_a

    .line 123
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 126
    add-int v4, v0, v3

    .line 128
    invoke-interface {p1, v4}, Landroidx/media3/extractor/t;->q(I)V

    .line 131
    goto :goto_3

    .line 132
    :cond_a
    invoke-interface {p1, v7}, Landroidx/media3/extractor/t;->r(I)V

    .line 135
    :goto_3
    move v4, v2

    .line 136
    move v5, v3

    .line 137
    move v3, v4

    .line 138
    goto :goto_2

    .line 139
    :cond_b
    add-int/lit8 v4, v4, 0x1

    .line 141
    if-ne v4, v7, :cond_c

    .line 143
    iget-object v3, p0, Landroidx/media3/extractor/mp3/g;->g:Landroidx/media3/extractor/o0$a;

    .line 145
    invoke-virtual {v3, v6}, Landroidx/media3/extractor/o0$a;->a(I)Z

    .line 148
    move v3, v6

    .line 149
    goto :goto_6

    .line 150
    :cond_c
    const/4 v6, 0x4

    .line 151
    if-ne v4, v6, :cond_e

    .line 153
    :goto_4
    if-eqz p2, :cond_d

    .line 155
    add-int/2addr v0, v5

    .line 156
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 159
    goto :goto_5

    .line 160
    :cond_d
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 163
    :goto_5
    iput v3, p0, Landroidx/media3/extractor/mp3/g;->n:I

    .line 165
    return v7

    .line 166
    :cond_e
    :goto_6
    add-int/lit8 v8, v8, -0x4

    .line 168
    invoke-interface {p1, v8}, Landroidx/media3/extractor/t;->q(I)V

    .line 171
    goto :goto_2
.end method


# virtual methods
.method public a(JJ)V
    .locals 2

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput p1, p0, Landroidx/media3/extractor/mp3/g;->n:I

    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide v0, p0, Landroidx/media3/extractor/mp3/g;->q:J

    .line 11
    const-wide/16 v0, 0x0

    .line 13
    iput-wide v0, p0, Landroidx/media3/extractor/mp3/g;->r:J

    .line 15
    iput p1, p0, Landroidx/media3/extractor/mp3/g;->u:I

    .line 17
    const-wide/16 p1, -0x1

    .line 19
    iput-wide p1, p0, Landroidx/media3/extractor/mp3/g;->t:J

    .line 21
    iput-wide p3, p0, Landroidx/media3/extractor/mp3/g;->y:J

    .line 23
    iget-object p1, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 25
    instance-of p2, p1, Landroidx/media3/extractor/mp3/b;

    .line 27
    if-eqz p2, :cond_0

    .line 29
    check-cast p1, Landroidx/media3/extractor/mp3/b;

    .line 31
    invoke-virtual {p1, p3, p4}, Landroidx/media3/extractor/mp3/b;->c(J)Z

    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_0

    .line 37
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, Landroidx/media3/extractor/mp3/g;->x:Z

    .line 40
    iget-object p1, p0, Landroidx/media3/extractor/mp3/g;->j:Landroidx/media3/extractor/a1;

    .line 42
    iput-object p1, p0, Landroidx/media3/extractor/mp3/g;->m:Landroidx/media3/extractor/a1;

    .line 44
    :cond_0
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/extractor/mp3/g;->j()V

    .line 4
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp3/g;->w(Landroidx/media3/extractor/t;)I

    .line 7
    move-result p1

    .line 8
    const/4 p2, -0x1

    .line 9
    if-ne p1, p2, :cond_0

    .line 11
    iget-object p2, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 13
    instance-of p2, p2, Landroidx/media3/extractor/mp3/b;

    .line 15
    if-eqz p2, :cond_0

    .line 17
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/g;->r:J

    .line 19
    invoke-direct {p0, v0, v1}, Landroidx/media3/extractor/mp3/g;->l(J)J

    .line 22
    move-result-wide v0

    .line 23
    iget-object p2, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 25
    invoke-interface {p2}, Landroidx/media3/extractor/s0;->k()J

    .line 28
    move-result-wide v2

    .line 29
    cmp-long p2, v2, v0

    .line 31
    if-eqz p2, :cond_0

    .line 33
    iget-object p2, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 35
    check-cast p2, Landroidx/media3/extractor/mp3/b;

    .line 37
    invoke-virtual {p2, v0, v1}, Landroidx/media3/extractor/mp3/b;->m(J)V

    .line 40
    iget-object p2, p0, Landroidx/media3/extractor/mp3/g;->k:Landroidx/media3/extractor/u;

    .line 42
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 44
    invoke-interface {p2, v0}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 47
    iget-object p2, p0, Landroidx/media3/extractor/mp3/g;->l:Landroidx/media3/extractor/a1;

    .line 49
    iget-object v0, p0, Landroidx/media3/extractor/mp3/g;->v:Landroidx/media3/extractor/mp3/i;

    .line 51
    invoke-interface {v0}, Landroidx/media3/extractor/s0;->k()J

    .line 54
    move-result-wide v0

    .line 55
    invoke-interface {p2, v0, v1}, Landroidx/media3/extractor/a1;->c(J)V

    .line 58
    :cond_0
    return p1
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/mp3/g;->z(Landroidx/media3/extractor/t;Z)Z

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 2

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/mp3/g;->k:Landroidx/media3/extractor/u;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Landroidx/media3/extractor/mp3/g;->l:Landroidx/media3/extractor/a1;

    .line 11
    iput-object p1, p0, Landroidx/media3/extractor/mp3/g;->m:Landroidx/media3/extractor/a1;

    .line 13
    iget-object p1, p0, Landroidx/media3/extractor/mp3/g;->k:Landroidx/media3/extractor/u;

    .line 15
    invoke-interface {p1}, Landroidx/media3/extractor/u;->o()V

    .line 18
    return-void
.end method

.method public m()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/extractor/mp3/g;->w:Z

    .line 4
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

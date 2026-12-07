.class public final Landroidx/media3/extractor/ts/c0;
.super Ljava/lang/Object;
.source "PsExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/ts/c0$a;
    }
.end annotation


# static fields
.field public static final A:I = 0xf0

.field public static final o:Landroidx/media3/extractor/x;

.field static final p:I = 0x1ba

.field static final q:I = 0x1bb

.field static final r:I = 0x1

.field static final s:I = 0x1b9

.field private static final t:I = 0x100

.field private static final u:J = 0x100000L

.field private static final v:J = 0x2000L

.field public static final w:I = 0xbd

.field public static final x:I = 0xc0

.field public static final y:I = 0xe0

.field public static final z:I = 0xe0


# instance fields
.field private final d:Landroidx/media3/common/util/c1;

.field private final e:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/extractor/ts/c0$a;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Landroidx/media3/common/util/s0;

.field private final g:Landroidx/media3/extractor/ts/a0;

.field private h:Z

.field private i:Z

.field private j:Z

.field private k:J

.field private l:Landroidx/media3/extractor/ts/z;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private m:Landroidx/media3/extractor/u;

.field private n:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/ts/b0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/extractor/ts/c0;->o:Landroidx/media3/extractor/x;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/util/c1;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/media3/common/util/c1;-><init>(J)V

    invoke-direct {p0, v0}, Landroidx/media3/extractor/ts/c0;-><init>(Landroidx/media3/common/util/c1;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/util/c1;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/extractor/ts/c0;->d:Landroidx/media3/common/util/c1;

    .line 4
    new-instance p1, Landroidx/media3/common/util/s0;

    const/16 v0, 0x1000

    invoke-direct {p1, v0}, Landroidx/media3/common/util/s0;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 5
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/ts/c0;->e:Landroid/util/SparseArray;

    .line 6
    new-instance p1, Landroidx/media3/extractor/ts/a0;

    invoke-direct {p1}, Landroidx/media3/extractor/ts/a0;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/ts/c0;->g:Landroidx/media3/extractor/ts/a0;

    return-void
.end method

.method public static synthetic g()[Landroidx/media3/extractor/s;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/ts/c0;

    .line 3
    invoke-direct {v0}, Landroidx/media3/extractor/ts/c0;-><init>()V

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

.method private h(J)V
    .locals 7
    .annotation runtime Lxc/m;
        value = {
            "output"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/c0;->n:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/c0;->n:Z

    .line 8
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0;->g:Landroidx/media3/extractor/ts/a0;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/a0;->c()J

    .line 13
    move-result-wide v0

    .line 14
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    cmp-long v0, v0, v2

    .line 21
    if-eqz v0, :cond_0

    .line 23
    new-instance v1, Landroidx/media3/extractor/ts/z;

    .line 25
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0;->g:Landroidx/media3/extractor/ts/a0;

    .line 27
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/a0;->d()Landroidx/media3/common/util/c1;

    .line 30
    move-result-object v2

    .line 31
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0;->g:Landroidx/media3/extractor/ts/a0;

    .line 33
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/a0;->c()J

    .line 36
    move-result-wide v3

    .line 37
    move-wide v5, p1

    .line 38
    invoke-direct/range {v1 .. v6}, Landroidx/media3/extractor/ts/z;-><init>(Landroidx/media3/common/util/c1;JJ)V

    .line 41
    iput-object v1, p0, Landroidx/media3/extractor/ts/c0;->l:Landroidx/media3/extractor/ts/z;

    .line 43
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->m:Landroidx/media3/extractor/u;

    .line 45
    invoke-virtual {v1}, Landroidx/media3/extractor/e;->b()Landroidx/media3/extractor/s0;

    .line 48
    move-result-object p2

    .line 49
    invoke-interface {p1, p2}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 52
    return-void

    .line 53
    :cond_0
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->m:Landroidx/media3/extractor/u;

    .line 55
    new-instance p2, Landroidx/media3/extractor/s0$b;

    .line 57
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0;->g:Landroidx/media3/extractor/ts/a0;

    .line 59
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/a0;->c()J

    .line 62
    move-result-wide v0

    .line 63
    invoke-direct {p2, v0, v1}, Landroidx/media3/extractor/s0$b;-><init>(J)V

    .line 66
    invoke-interface {p1, p2}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 69
    :cond_1
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 5

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->d:Landroidx/media3/common/util/c1;

    .line 3
    invoke-virtual {p1}, Landroidx/media3/common/util/c1;->f()J

    .line 6
    move-result-wide p1

    .line 7
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    cmp-long p1, p1, v0

    .line 14
    const/4 p2, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-nez p1, :cond_0

    .line 18
    move p1, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move p1, p2

    .line 21
    :goto_0
    if-nez p1, :cond_2

    .line 23
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->d:Landroidx/media3/common/util/c1;

    .line 25
    invoke-virtual {p1}, Landroidx/media3/common/util/c1;->d()J

    .line 28
    move-result-wide v3

    .line 29
    cmp-long p1, v3, v0

    .line 31
    if-eqz p1, :cond_1

    .line 33
    const-wide/16 v0, 0x0

    .line 35
    cmp-long p1, v3, v0

    .line 37
    if-eqz p1, :cond_1

    .line 39
    cmp-long p1, v3, p3

    .line 41
    if-eqz p1, :cond_1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move v2, p2

    .line 45
    :goto_1
    move p1, v2

    .line 46
    :cond_2
    if-eqz p1, :cond_3

    .line 48
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->d:Landroidx/media3/common/util/c1;

    .line 50
    invoke-virtual {p1, p3, p4}, Landroidx/media3/common/util/c1;->i(J)V

    .line 53
    :cond_3
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->l:Landroidx/media3/extractor/ts/z;

    .line 55
    if-eqz p1, :cond_4

    .line 57
    invoke-virtual {p1, p3, p4}, Landroidx/media3/extractor/e;->h(J)V

    .line 60
    :cond_4
    :goto_2
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->e:Landroid/util/SparseArray;

    .line 62
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 65
    move-result p1

    .line 66
    if-ge p2, p1, :cond_5

    .line 68
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->e:Landroid/util/SparseArray;

    .line 70
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Landroidx/media3/extractor/ts/c0$a;

    .line 76
    invoke-virtual {p1}, Landroidx/media3/extractor/ts/c0$a;->d()V

    .line 79
    add-int/lit8 p2, p2, 0x1

    .line 81
    goto :goto_2

    .line 82
    :cond_5
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0;->m:Landroidx/media3/extractor/u;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 9
    move-result-wide v0

    .line 10
    const-wide/16 v2, -0x1

    .line 12
    cmp-long v4, v0, v2

    .line 14
    if-eqz v4, :cond_0

    .line 16
    iget-object v5, p0, Landroidx/media3/extractor/ts/c0;->g:Landroidx/media3/extractor/ts/a0;

    .line 18
    invoke-virtual {v5}, Landroidx/media3/extractor/ts/a0;->e()Z

    .line 21
    move-result v5

    .line 22
    if-nez v5, :cond_0

    .line 24
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0;->g:Landroidx/media3/extractor/ts/a0;

    .line 26
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/ts/a0;->g(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :cond_0
    invoke-direct {p0, v0, v1}, Landroidx/media3/extractor/ts/c0;->h(J)V

    .line 34
    iget-object v5, p0, Landroidx/media3/extractor/ts/c0;->l:Landroidx/media3/extractor/ts/z;

    .line 36
    if-eqz v5, :cond_1

    .line 38
    invoke-virtual {v5}, Landroidx/media3/extractor/e;->d()Z

    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_1

    .line 44
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0;->l:Landroidx/media3/extractor/ts/z;

    .line 46
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/e;->c(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 49
    move-result p1

    .line 50
    return p1

    .line 51
    :cond_1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 54
    if-eqz v4, :cond_2

    .line 56
    invoke-interface {p1}, Landroidx/media3/extractor/t;->p()J

    .line 59
    move-result-wide v4

    .line 60
    sub-long/2addr v0, v4

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move-wide v0, v2

    .line 63
    :goto_0
    cmp-long p2, v0, v2

    .line 65
    if-eqz p2, :cond_3

    .line 67
    const-wide/16 v2, 0x4

    .line 69
    cmp-long p2, v0, v2

    .line 71
    if-gez p2, :cond_3

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 76
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->f()[B

    .line 79
    move-result-object p2

    .line 80
    const/4 v0, 0x0

    .line 81
    const/4 v1, 0x4

    .line 82
    const/4 v2, 0x1

    .line 83
    invoke-interface {p1, p2, v0, v1, v2}, Landroidx/media3/extractor/t;->n([BIIZ)Z

    .line 86
    move-result p2

    .line 87
    if-nez p2, :cond_4

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 92
    invoke-virtual {p2, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 95
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 97
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->B()I

    .line 100
    move-result p2

    .line 101
    const/16 v1, 0x1b9

    .line 103
    if-ne p2, v1, :cond_5

    .line 105
    :goto_1
    const/4 p1, -0x1

    .line 106
    return p1

    .line 107
    :cond_5
    const/16 v1, 0x1ba

    .line 109
    if-ne p2, v1, :cond_6

    .line 111
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 113
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->f()[B

    .line 116
    move-result-object p2

    .line 117
    const/16 v1, 0xa

    .line 119
    invoke-interface {p1, p2, v0, v1}, Landroidx/media3/extractor/t;->j([BII)V

    .line 122
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 124
    const/16 v1, 0x9

    .line 126
    invoke-virtual {p2, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 129
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 131
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->U()I

    .line 134
    move-result p2

    .line 135
    and-int/lit8 p2, p2, 0x7

    .line 137
    add-int/lit8 p2, p2, 0xe

    .line 139
    invoke-interface {p1, p2}, Landroidx/media3/extractor/t;->r(I)V

    .line 142
    return v0

    .line 143
    :cond_6
    const/16 v1, 0x1bb

    .line 145
    const/4 v3, 0x2

    .line 146
    const/4 v4, 0x6

    .line 147
    if-ne p2, v1, :cond_7

    .line 149
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 151
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->f()[B

    .line 154
    move-result-object p2

    .line 155
    invoke-interface {p1, p2, v0, v3}, Landroidx/media3/extractor/t;->j([BII)V

    .line 158
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 160
    invoke-virtual {p2, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 163
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 165
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->c0()I

    .line 168
    move-result p2

    .line 169
    add-int/2addr p2, v4

    .line 170
    invoke-interface {p1, p2}, Landroidx/media3/extractor/t;->r(I)V

    .line 173
    return v0

    .line 174
    :cond_7
    and-int/lit16 v1, p2, -0x100

    .line 176
    shr-int/lit8 v1, v1, 0x8

    .line 178
    if-eq v1, v2, :cond_8

    .line 180
    invoke-interface {p1, v2}, Landroidx/media3/extractor/t;->r(I)V

    .line 183
    return v0

    .line 184
    :cond_8
    and-int/lit16 v1, p2, 0xff

    .line 186
    iget-object v5, p0, Landroidx/media3/extractor/ts/c0;->e:Landroid/util/SparseArray;

    .line 188
    invoke-virtual {v5, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 191
    move-result-object v5

    .line 192
    check-cast v5, Landroidx/media3/extractor/ts/c0$a;

    .line 194
    iget-boolean v6, p0, Landroidx/media3/extractor/ts/c0;->h:Z

    .line 196
    if-nez v6, :cond_e

    .line 198
    if-nez v5, :cond_c

    .line 200
    const/16 v6, 0xbd

    .line 202
    const-string v7, "video/mp2p"

    .line 204
    if-ne v1, v6, :cond_9

    .line 206
    new-instance p2, Landroidx/media3/extractor/ts/c;

    .line 208
    invoke-direct {p2, v7}, Landroidx/media3/extractor/ts/c;-><init>(Ljava/lang/String;)V

    .line 211
    iput-boolean v2, p0, Landroidx/media3/extractor/ts/c0;->i:Z

    .line 213
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 216
    move-result-wide v6

    .line 217
    iput-wide v6, p0, Landroidx/media3/extractor/ts/c0;->k:J

    .line 219
    goto :goto_2

    .line 220
    :cond_9
    and-int/lit16 v6, p2, 0xe0

    .line 222
    const/16 v8, 0xc0

    .line 224
    if-ne v6, v8, :cond_a

    .line 226
    new-instance p2, Landroidx/media3/extractor/ts/t;

    .line 228
    invoke-direct {p2, v7}, Landroidx/media3/extractor/ts/t;-><init>(Ljava/lang/String;)V

    .line 231
    iput-boolean v2, p0, Landroidx/media3/extractor/ts/c0;->i:Z

    .line 233
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 236
    move-result-wide v6

    .line 237
    iput-wide v6, p0, Landroidx/media3/extractor/ts/c0;->k:J

    .line 239
    goto :goto_2

    .line 240
    :cond_a
    and-int/lit16 p2, p2, 0xf0

    .line 242
    const/16 v6, 0xe0

    .line 244
    const/4 v8, 0x0

    .line 245
    if-ne p2, v6, :cond_b

    .line 247
    new-instance p2, Landroidx/media3/extractor/ts/n;

    .line 249
    invoke-direct {p2, v8, v7}, Landroidx/media3/extractor/ts/n;-><init>(Landroidx/media3/extractor/ts/p0;Ljava/lang/String;)V

    .line 252
    iput-boolean v2, p0, Landroidx/media3/extractor/ts/c0;->j:Z

    .line 254
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 257
    move-result-wide v6

    .line 258
    iput-wide v6, p0, Landroidx/media3/extractor/ts/c0;->k:J

    .line 260
    goto :goto_2

    .line 261
    :cond_b
    move-object p2, v8

    .line 262
    :goto_2
    if-eqz p2, :cond_c

    .line 264
    new-instance v5, Landroidx/media3/extractor/ts/m0$e;

    .line 266
    const/16 v6, 0x100

    .line 268
    invoke-direct {v5, v1, v6}, Landroidx/media3/extractor/ts/m0$e;-><init>(II)V

    .line 271
    iget-object v6, p0, Landroidx/media3/extractor/ts/c0;->m:Landroidx/media3/extractor/u;

    .line 273
    invoke-interface {p2, v6, v5}, Landroidx/media3/extractor/ts/m;->c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V

    .line 276
    new-instance v5, Landroidx/media3/extractor/ts/c0$a;

    .line 278
    iget-object v6, p0, Landroidx/media3/extractor/ts/c0;->d:Landroidx/media3/common/util/c1;

    .line 280
    invoke-direct {v5, p2, v6}, Landroidx/media3/extractor/ts/c0$a;-><init>(Landroidx/media3/extractor/ts/m;Landroidx/media3/common/util/c1;)V

    .line 283
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->e:Landroid/util/SparseArray;

    .line 285
    invoke-virtual {p2, v1, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 288
    :cond_c
    iget-boolean p2, p0, Landroidx/media3/extractor/ts/c0;->i:Z

    .line 290
    if-eqz p2, :cond_d

    .line 292
    iget-boolean p2, p0, Landroidx/media3/extractor/ts/c0;->j:Z

    .line 294
    if-eqz p2, :cond_d

    .line 296
    iget-wide v6, p0, Landroidx/media3/extractor/ts/c0;->k:J

    .line 298
    const-wide/16 v8, 0x2000

    .line 300
    add-long/2addr v6, v8

    .line 301
    goto :goto_3

    .line 302
    :cond_d
    const-wide/32 v6, 0x100000

    .line 305
    :goto_3
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 308
    move-result-wide v8

    .line 309
    cmp-long p2, v8, v6

    .line 311
    if-lez p2, :cond_e

    .line 313
    iput-boolean v2, p0, Landroidx/media3/extractor/ts/c0;->h:Z

    .line 315
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->m:Landroidx/media3/extractor/u;

    .line 317
    invoke-interface {p2}, Landroidx/media3/extractor/u;->o()V

    .line 320
    :cond_e
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 322
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->f()[B

    .line 325
    move-result-object p2

    .line 326
    invoke-interface {p1, p2, v0, v3}, Landroidx/media3/extractor/t;->j([BII)V

    .line 329
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 331
    invoke-virtual {p2, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 334
    iget-object p2, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 336
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->c0()I

    .line 339
    move-result p2

    .line 340
    add-int/2addr p2, v4

    .line 341
    if-nez v5, :cond_f

    .line 343
    invoke-interface {p1, p2}, Landroidx/media3/extractor/t;->r(I)V

    .line 346
    return v0

    .line 347
    :cond_f
    iget-object v1, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 349
    invoke-virtual {v1, p2}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 352
    iget-object v1, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 354
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->f()[B

    .line 357
    move-result-object v1

    .line 358
    invoke-interface {p1, v1, v0, p2}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 361
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 363
    invoke-virtual {p1, v4}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 366
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 368
    invoke-virtual {v5, p1}, Landroidx/media3/extractor/ts/c0$a;->a(Landroidx/media3/common/util/s0;)V

    .line 371
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0;->f:Landroidx/media3/common/util/s0;

    .line 373
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->b()I

    .line 376
    move-result p2

    .line 377
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 380
    return v0
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xe

    .line 3
    new-array v1, v0, [B

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-interface {p1, v1, v2, v0}, Landroidx/media3/extractor/t;->j([BII)V

    .line 9
    aget-byte v0, v1, v2

    .line 11
    and-int/lit16 v0, v0, 0xff

    .line 13
    shl-int/lit8 v0, v0, 0x18

    .line 15
    const/4 v3, 0x1

    .line 16
    aget-byte v4, v1, v3

    .line 18
    and-int/lit16 v4, v4, 0xff

    .line 20
    shl-int/lit8 v4, v4, 0x10

    .line 22
    or-int/2addr v0, v4

    .line 23
    const/4 v4, 0x2

    .line 24
    aget-byte v5, v1, v4

    .line 26
    and-int/lit16 v5, v5, 0xff

    .line 28
    const/16 v6, 0x8

    .line 30
    shl-int/2addr v5, v6

    .line 31
    or-int/2addr v0, v5

    .line 32
    const/4 v5, 0x3

    .line 33
    aget-byte v7, v1, v5

    .line 35
    and-int/lit16 v7, v7, 0xff

    .line 37
    or-int/2addr v0, v7

    .line 38
    const/16 v7, 0x1ba

    .line 40
    if-eq v7, v0, :cond_0

    .line 42
    return v2

    .line 43
    :cond_0
    const/4 v0, 0x4

    .line 44
    aget-byte v7, v1, v0

    .line 46
    and-int/lit16 v7, v7, 0xc4

    .line 48
    const/16 v8, 0x44

    .line 50
    if-eq v7, v8, :cond_1

    .line 52
    return v2

    .line 53
    :cond_1
    const/4 v7, 0x6

    .line 54
    aget-byte v7, v1, v7

    .line 56
    and-int/2addr v7, v0

    .line 57
    if-eq v7, v0, :cond_2

    .line 59
    return v2

    .line 60
    :cond_2
    aget-byte v7, v1, v6

    .line 62
    and-int/2addr v7, v0

    .line 63
    if-eq v7, v0, :cond_3

    .line 65
    return v2

    .line 66
    :cond_3
    const/16 v0, 0x9

    .line 68
    aget-byte v0, v1, v0

    .line 70
    and-int/2addr v0, v3

    .line 71
    if-eq v0, v3, :cond_4

    .line 73
    return v2

    .line 74
    :cond_4
    const/16 v0, 0xc

    .line 76
    aget-byte v0, v1, v0

    .line 78
    and-int/2addr v0, v5

    .line 79
    if-eq v0, v5, :cond_5

    .line 81
    return v2

    .line 82
    :cond_5
    const/16 v0, 0xd

    .line 84
    aget-byte v0, v1, v0

    .line 86
    and-int/lit8 v0, v0, 0x7

    .line 88
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->q(I)V

    .line 91
    invoke-interface {p1, v1, v2, v5}, Landroidx/media3/extractor/t;->j([BII)V

    .line 94
    aget-byte p1, v1, v2

    .line 96
    and-int/lit16 p1, p1, 0xff

    .line 98
    shl-int/lit8 p1, p1, 0x10

    .line 100
    aget-byte v0, v1, v3

    .line 102
    and-int/lit16 v0, v0, 0xff

    .line 104
    shl-int/2addr v0, v6

    .line 105
    or-int/2addr p1, v0

    .line 106
    aget-byte v0, v1, v4

    .line 108
    and-int/lit16 v0, v0, 0xff

    .line 110
    or-int/2addr p1, v0

    .line 111
    if-ne v3, p1, :cond_6

    .line 113
    return v3

    .line 114
    :cond_6
    return v2
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/ts/c0;->m:Landroidx/media3/extractor/u;

    .line 3
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

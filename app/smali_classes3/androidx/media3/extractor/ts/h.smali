.class public final Landroidx/media3/extractor/ts/h;
.super Ljava/lang/Object;
.source "AdtsExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/ts/h$a;
    }
.end annotation


# static fields
.field public static final p:Landroidx/media3/extractor/x;

.field public static final q:I = 0x1

.field public static final r:I = 0x2

.field private static final s:I = 0x800

.field private static final t:I = 0x2000

.field private static final u:I = 0x3e8


# instance fields
.field private final d:I

.field private final e:Landroidx/media3/extractor/ts/i;

.field private final f:Landroidx/media3/common/util/s0;

.field private final g:Landroidx/media3/common/util/s0;

.field private final h:Landroidx/media3/common/util/r0;

.field private i:Landroidx/media3/extractor/u;

.field private j:J

.field private k:J

.field private l:I

.field private m:Z

.field private n:Z

.field private o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/ts/g;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/extractor/ts/h;->p:Landroidx/media3/extractor/x;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/extractor/ts/h;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x2

    if-eqz v0, :cond_0

    or-int/lit8 p1, p1, 0x1

    .line 3
    :cond_0
    iput p1, p0, Landroidx/media3/extractor/ts/h;->d:I

    .line 4
    new-instance p1, Landroidx/media3/extractor/ts/i;

    const-string v0, "audio/mp4a-latm"

    const/4 v1, 0x1

    invoke-direct {p1, v1, v0}, Landroidx/media3/extractor/ts/i;-><init>(ZLjava/lang/String;)V

    iput-object p1, p0, Landroidx/media3/extractor/ts/h;->e:Landroidx/media3/extractor/ts/i;

    .line 5
    new-instance p1, Landroidx/media3/common/util/s0;

    const/16 v0, 0x800

    invoke-direct {p1, v0}, Landroidx/media3/common/util/s0;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/extractor/ts/h;->f:Landroidx/media3/common/util/s0;

    const/4 p1, -0x1

    .line 6
    iput p1, p0, Landroidx/media3/extractor/ts/h;->l:I

    const-wide/16 v0, -0x1

    .line 7
    iput-wide v0, p0, Landroidx/media3/extractor/ts/h;->k:J

    .line 8
    new-instance p1, Landroidx/media3/common/util/s0;

    const/16 v0, 0xa

    invoke-direct {p1, v0}, Landroidx/media3/common/util/s0;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 9
    new-instance v0, Landroidx/media3/common/util/r0;

    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    move-result-object p1

    .line 10
    array-length v1, p1

    invoke-direct {v0, p1, v1}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 11
    iput-object v0, p0, Landroidx/media3/extractor/ts/h;->h:Landroidx/media3/common/util/r0;

    return-void
.end method

.method public static g()[Landroidx/media3/extractor/s;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Landroidx/media3/extractor/ts/h;

    .line 4
    invoke-direct {v1, v0}, Landroidx/media3/extractor/ts/h;-><init>(I)V

    .line 7
    const/4 v2, 0x1

    .line 8
    new-array v2, v2, [Landroidx/media3/extractor/s;

    .line 10
    aput-object v1, v2, v0

    .line 12
    return-object v2
.end method

.method private h(Landroidx/media3/extractor/t;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/h;->m:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, -0x1

    .line 7
    iput v0, p0, Landroidx/media3/extractor/ts/h;->l:I

    .line 9
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 12
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 15
    move-result-wide v1

    .line 16
    const-wide/16 v3, 0x0

    .line 18
    cmp-long v1, v1, v3

    .line 20
    if-nez v1, :cond_1

    .line 22
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/h;->l(Landroidx/media3/extractor/t;)I

    .line 25
    :cond_1
    const/4 v1, 0x0

    .line 26
    move v2, v1

    .line 27
    :cond_2
    const/4 v5, 0x1

    .line 28
    :try_start_0
    iget-object v6, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 30
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->f()[B

    .line 33
    move-result-object v6

    .line 34
    const/4 v7, 0x2

    .line 35
    invoke-interface {p1, v6, v1, v7, v5}, Landroidx/media3/extractor/t;->n([BIIZ)Z

    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_7

    .line 41
    iget-object v6, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 43
    invoke-virtual {v6, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 46
    iget-object v6, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 48
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->c0()I

    .line 51
    move-result v6

    .line 52
    invoke-static {v6}, Landroidx/media3/extractor/ts/i;->m(I)Z

    .line 55
    move-result v6

    .line 56
    if-nez v6, :cond_3

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    iget-object v6, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 61
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->f()[B

    .line 64
    move-result-object v6

    .line 65
    const/4 v7, 0x4

    .line 66
    invoke-interface {p1, v6, v1, v7, v5}, Landroidx/media3/extractor/t;->n([BIIZ)Z

    .line 69
    move-result v6

    .line 70
    if-nez v6, :cond_4

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    iget-object v6, p0, Landroidx/media3/extractor/ts/h;->h:Landroidx/media3/common/util/r0;

    .line 75
    const/16 v7, 0xe

    .line 77
    invoke-virtual {v6, v7}, Landroidx/media3/common/util/r0;->q(I)V

    .line 80
    iget-object v6, p0, Landroidx/media3/extractor/ts/h;->h:Landroidx/media3/common/util/r0;

    .line 82
    const/16 v7, 0xd

    .line 84
    invoke-virtual {v6, v7}, Landroidx/media3/common/util/r0;->h(I)I

    .line 87
    move-result v6

    .line 88
    const/4 v7, 0x6

    .line 89
    if-le v6, v7, :cond_6

    .line 91
    int-to-long v7, v6

    .line 92
    add-long/2addr v3, v7

    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 95
    const/16 v7, 0x3e8

    .line 97
    if-ne v2, v7, :cond_5

    .line 99
    goto :goto_0

    .line 100
    :cond_5
    add-int/lit8 v6, v6, -0x6

    .line 102
    invoke-interface {p1, v6, v5}, Landroidx/media3/extractor/t;->s(IZ)Z

    .line 105
    move-result v6

    .line 106
    if-nez v6, :cond_2

    .line 108
    :goto_0
    goto :goto_1

    .line 109
    :cond_6
    iput-boolean v5, p0, Landroidx/media3/extractor/ts/h;->m:Z

    .line 111
    const-string v1, "Malformed ADTS stream"

    .line 113
    const/4 v6, 0x0

    .line 114
    invoke-static {v1, v6}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 117
    move-result-object v1

    .line 118
    throw v1
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 119
    :catch_0
    :cond_7
    :goto_1
    move v1, v2

    .line 120
    :goto_2
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 123
    if-lez v1, :cond_8

    .line 125
    int-to-long v0, v1

    .line 126
    div-long/2addr v3, v0

    .line 127
    long-to-int p1, v3

    .line 128
    iput p1, p0, Landroidx/media3/extractor/ts/h;->l:I

    .line 130
    goto :goto_3

    .line 131
    :cond_8
    iput v0, p0, Landroidx/media3/extractor/ts/h;->l:I

    .line 133
    :goto_3
    iput-boolean v5, p0, Landroidx/media3/extractor/ts/h;->m:Z

    .line 135
    return-void
.end method

.method private static i(IJ)I
    .locals 4

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/32 v2, 0x7a1200

    .line 5
    mul-long/2addr v0, v2

    .line 6
    div-long/2addr v0, p1

    .line 7
    long-to-int p0, v0

    .line 8
    return p0
.end method

.method private j(JZ)Landroidx/media3/extractor/s0;
    .locals 11

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/ts/h;->l:I

    .line 3
    iget-object v1, p0, Landroidx/media3/extractor/ts/h;->e:Landroidx/media3/extractor/ts/i;

    .line 5
    invoke-virtual {v1}, Landroidx/media3/extractor/ts/i;->k()J

    .line 8
    move-result-wide v1

    .line 9
    invoke-static {v0, v1, v2}, Landroidx/media3/extractor/ts/h;->i(IJ)I

    .line 12
    move-result v8

    .line 13
    new-instance v3, Landroidx/media3/extractor/j;

    .line 15
    iget-wide v6, p0, Landroidx/media3/extractor/ts/h;->k:J

    .line 17
    iget v9, p0, Landroidx/media3/extractor/ts/h;->l:I

    .line 19
    move-wide v4, p1

    .line 20
    move v10, p3

    .line 21
    invoke-direct/range {v3 .. v10}, Landroidx/media3/extractor/j;-><init>(JJIIZ)V

    .line 24
    return-object v3
.end method

.method private k(JZ)V
    .locals 7
    .annotation runtime Lxc/m;
        value = {
            "extractorOutput"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/h;->o:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget v0, p0, Landroidx/media3/extractor/ts/h;->d:I

    .line 8
    const/4 v1, 0x1

    .line 9
    and-int/2addr v0, v1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget v0, p0, Landroidx/media3/extractor/ts/h;->l:I

    .line 15
    if-lez v0, :cond_1

    .line 17
    move v0, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move v0, v2

    .line 20
    :goto_0
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 25
    if-eqz v0, :cond_2

    .line 27
    iget-object v5, p0, Landroidx/media3/extractor/ts/h;->e:Landroidx/media3/extractor/ts/i;

    .line 29
    invoke-virtual {v5}, Landroidx/media3/extractor/ts/i;->k()J

    .line 32
    move-result-wide v5

    .line 33
    cmp-long v5, v5, v3

    .line 35
    if-nez v5, :cond_2

    .line 37
    if-nez p3, :cond_2

    .line 39
    :goto_1
    return-void

    .line 40
    :cond_2
    if-eqz v0, :cond_4

    .line 42
    iget-object p3, p0, Landroidx/media3/extractor/ts/h;->e:Landroidx/media3/extractor/ts/i;

    .line 44
    invoke-virtual {p3}, Landroidx/media3/extractor/ts/i;->k()J

    .line 47
    move-result-wide v5

    .line 48
    cmp-long p3, v5, v3

    .line 50
    if-eqz p3, :cond_4

    .line 52
    iget-object p3, p0, Landroidx/media3/extractor/ts/h;->i:Landroidx/media3/extractor/u;

    .line 54
    iget v0, p0, Landroidx/media3/extractor/ts/h;->d:I

    .line 56
    and-int/lit8 v0, v0, 0x2

    .line 58
    if-eqz v0, :cond_3

    .line 60
    move v2, v1

    .line 61
    :cond_3
    invoke-direct {p0, p1, p2, v2}, Landroidx/media3/extractor/ts/h;->j(JZ)Landroidx/media3/extractor/s0;

    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p3, p1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 68
    goto :goto_2

    .line 69
    :cond_4
    iget-object p1, p0, Landroidx/media3/extractor/ts/h;->i:Landroidx/media3/extractor/u;

    .line 71
    new-instance p2, Landroidx/media3/extractor/s0$b;

    .line 73
    invoke-direct {p2, v3, v4}, Landroidx/media3/extractor/s0$b;-><init>(J)V

    .line 76
    invoke-interface {p1, p2}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 79
    :goto_2
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/h;->o:Z

    .line 81
    return-void
.end method

.method private l(Landroidx/media3/extractor/t;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 5
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->f()[B

    .line 8
    move-result-object v2

    .line 9
    const/16 v3, 0xa

    .line 11
    invoke-interface {p1, v2, v0, v3}, Landroidx/media3/extractor/t;->j([BII)V

    .line 14
    iget-object v2, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 16
    invoke-virtual {v2, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 19
    iget-object v2, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 21
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->X()I

    .line 24
    move-result v2

    .line 25
    const v3, 0x494433

    .line 28
    if-eq v2, v3, :cond_1

    .line 30
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 33
    invoke-interface {p1, v1}, Landroidx/media3/extractor/t;->q(I)V

    .line 36
    iget-wide v2, p0, Landroidx/media3/extractor/ts/h;->k:J

    .line 38
    const-wide/16 v4, -0x1

    .line 40
    cmp-long p1, v2, v4

    .line 42
    if-nez p1, :cond_0

    .line 44
    int-to-long v2, v1

    .line 45
    iput-wide v2, p0, Landroidx/media3/extractor/ts/h;->k:J

    .line 47
    :cond_0
    return v1

    .line 48
    :cond_1
    iget-object v2, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 50
    const/4 v3, 0x3

    .line 51
    invoke-virtual {v2, v3}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 54
    iget-object v2, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 56
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->T()I

    .line 59
    move-result v2

    .line 60
    add-int/lit8 v3, v2, 0xa

    .line 62
    add-int/2addr v1, v3

    .line 63
    invoke-interface {p1, v2}, Landroidx/media3/extractor/t;->q(I)V

    .line 66
    goto :goto_0
.end method


# virtual methods
.method public a(JJ)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/h;->n:Z

    .line 4
    iget-object p1, p0, Landroidx/media3/extractor/ts/h;->e:Landroidx/media3/extractor/ts/i;

    .line 6
    invoke-virtual {p1}, Landroidx/media3/extractor/ts/i;->b()V

    .line 9
    iput-wide p3, p0, Landroidx/media3/extractor/ts/h;->j:J

    .line 11
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/media3/extractor/ts/h;->i:Landroidx/media3/extractor/u;

    .line 3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 9
    move-result-wide v0

    .line 10
    iget p2, p0, Landroidx/media3/extractor/ts/h;->d:I

    .line 12
    and-int/lit8 v2, p2, 0x2

    .line 14
    const/4 v3, 0x1

    .line 15
    if-nez v2, :cond_0

    .line 17
    and-int/2addr p2, v3

    .line 18
    if-eqz p2, :cond_1

    .line 20
    const-wide/16 v4, -0x1

    .line 22
    cmp-long p2, v0, v4

    .line 24
    if-eqz p2, :cond_1

    .line 26
    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/h;->h(Landroidx/media3/extractor/t;)V

    .line 29
    :cond_1
    iget-object p2, p0, Landroidx/media3/extractor/ts/h;->f:Landroidx/media3/common/util/s0;

    .line 31
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->f()[B

    .line 34
    move-result-object p2

    .line 35
    const/16 v2, 0x800

    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-interface {p1, p2, v4, v2}, Landroidx/media3/extractor/t;->read([BII)I

    .line 41
    move-result p1

    .line 42
    const/4 p2, -0x1

    .line 43
    if-ne p1, p2, :cond_2

    .line 45
    move v2, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    move v2, v4

    .line 48
    :goto_0
    invoke-direct {p0, v0, v1, v2}, Landroidx/media3/extractor/ts/h;->k(JZ)V

    .line 51
    if-eqz v2, :cond_3

    .line 53
    return p2

    .line 54
    :cond_3
    iget-object p2, p0, Landroidx/media3/extractor/ts/h;->f:Landroidx/media3/common/util/s0;

    .line 56
    invoke-virtual {p2, v4}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 59
    iget-object p2, p0, Landroidx/media3/extractor/ts/h;->f:Landroidx/media3/common/util/s0;

    .line 61
    invoke-virtual {p2, p1}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 64
    iget-boolean p1, p0, Landroidx/media3/extractor/ts/h;->n:Z

    .line 66
    if-nez p1, :cond_4

    .line 68
    iget-object p1, p0, Landroidx/media3/extractor/ts/h;->e:Landroidx/media3/extractor/ts/i;

    .line 70
    iget-wide v0, p0, Landroidx/media3/extractor/ts/h;->j:J

    .line 72
    const/4 p2, 0x4

    .line 73
    invoke-virtual {p1, v0, v1, p2}, Landroidx/media3/extractor/ts/i;->d(JI)V

    .line 76
    iput-boolean v3, p0, Landroidx/media3/extractor/ts/h;->n:Z

    .line 78
    :cond_4
    iget-object p1, p0, Landroidx/media3/extractor/ts/h;->e:Landroidx/media3/extractor/ts/i;

    .line 80
    iget-object p2, p0, Landroidx/media3/extractor/ts/h;->f:Landroidx/media3/common/util/s0;

    .line 82
    invoke-virtual {p1, p2}, Landroidx/media3/extractor/ts/i;->a(Landroidx/media3/common/util/s0;)V

    .line 85
    return v4
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/h;->l(Landroidx/media3/extractor/t;)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v3, v0

    .line 7
    move v2, v1

    .line 8
    move v4, v2

    .line 9
    :cond_0
    iget-object v5, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 11
    invoke-virtual {v5}, Landroidx/media3/common/util/s0;->f()[B

    .line 14
    move-result-object v5

    .line 15
    const/4 v6, 0x2

    .line 16
    invoke-interface {p1, v5, v1, v6}, Landroidx/media3/extractor/t;->j([BII)V

    .line 19
    iget-object v5, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 21
    invoke-virtual {v5, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 24
    iget-object v5, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 26
    invoke-virtual {v5}, Landroidx/media3/common/util/s0;->c0()I

    .line 29
    move-result v5

    .line 30
    invoke-static {v5}, Landroidx/media3/extractor/ts/i;->m(I)Z

    .line 33
    move-result v5

    .line 34
    if-nez v5, :cond_1

    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 38
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 41
    invoke-interface {p1, v3}, Landroidx/media3/extractor/t;->q(I)V

    .line 44
    :goto_0
    move v2, v1

    .line 45
    move v4, v2

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/4 v5, 0x1

    .line 48
    add-int/2addr v2, v5

    .line 49
    const/4 v6, 0x4

    .line 50
    if-lt v2, v6, :cond_2

    .line 52
    const/16 v7, 0xbc

    .line 54
    if-le v4, v7, :cond_2

    .line 56
    return v5

    .line 57
    :cond_2
    iget-object v5, p0, Landroidx/media3/extractor/ts/h;->g:Landroidx/media3/common/util/s0;

    .line 59
    invoke-virtual {v5}, Landroidx/media3/common/util/s0;->f()[B

    .line 62
    move-result-object v5

    .line 63
    invoke-interface {p1, v5, v1, v6}, Landroidx/media3/extractor/t;->j([BII)V

    .line 66
    iget-object v5, p0, Landroidx/media3/extractor/ts/h;->h:Landroidx/media3/common/util/r0;

    .line 68
    const/16 v6, 0xe

    .line 70
    invoke-virtual {v5, v6}, Landroidx/media3/common/util/r0;->q(I)V

    .line 73
    iget-object v5, p0, Landroidx/media3/extractor/ts/h;->h:Landroidx/media3/common/util/r0;

    .line 75
    const/16 v6, 0xd

    .line 77
    invoke-virtual {v5, v6}, Landroidx/media3/common/util/r0;->h(I)I

    .line 80
    move-result v5

    .line 81
    const/4 v6, 0x6

    .line 82
    if-gt v5, v6, :cond_3

    .line 84
    add-int/lit8 v3, v3, 0x1

    .line 86
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 89
    invoke-interface {p1, v3}, Landroidx/media3/extractor/t;->q(I)V

    .line 92
    goto :goto_0

    .line 93
    :cond_3
    add-int/lit8 v6, v5, -0x6

    .line 95
    invoke-interface {p1, v6}, Landroidx/media3/extractor/t;->q(I)V

    .line 98
    add-int/2addr v4, v5

    .line 99
    :goto_1
    sub-int v5, v3, v0

    .line 101
    const/16 v6, 0x2000

    .line 103
    if-lt v5, v6, :cond_0

    .line 105
    return v1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 4

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/ts/h;->i:Landroidx/media3/extractor/u;

    .line 3
    iget-object v0, p0, Landroidx/media3/extractor/ts/h;->e:Landroidx/media3/extractor/ts/i;

    .line 5
    new-instance v1, Landroidx/media3/extractor/ts/m0$e;

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    invoke-direct {v1, v2, v3}, Landroidx/media3/extractor/ts/m0$e;-><init>(II)V

    .line 12
    invoke-virtual {v0, p1, v1}, Landroidx/media3/extractor/ts/i;->c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V

    .line 15
    invoke-interface {p1}, Landroidx/media3/extractor/u;->o()V

    .line 18
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.class final Landroidx/media3/extractor/heif/a;
.super Ljava/lang/Object;
.source "HeicMotionPhotoExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# static fields
.field private static final o:I = 0x0

.field private static final p:I = 0x1

.field private static final q:I = 0x2

.field private static final r:I = 0x3

.field private static final s:I = 0x4


# instance fields
.field private final d:Landroidx/media3/common/util/s0;

.field private e:Landroidx/media3/extractor/u;

.field private f:Landroidx/media3/extractor/metadata/c;

.field private g:Landroidx/media3/extractor/t;

.field private h:Landroidx/media3/extractor/x0;

.field private i:Landroidx/media3/extractor/mp4/s;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:I

.field private k:I

.field private l:J

.field private m:I

.field private n:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 6
    const/16 v1, 0x10

    .line 8
    invoke-direct {v0, v1}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 11
    iput-object v0, p0, Landroidx/media3/extractor/heif/a;->d:Landroidx/media3/common/util/s0;

    .line 13
    const-wide/16 v0, -0x1

    .line 15
    iput-wide v0, p0, Landroidx/media3/extractor/heif/a;->n:J

    .line 17
    const/4 v0, 0x0

    .line 18
    iput v0, p0, Landroidx/media3/extractor/heif/a;->j:I

    .line 20
    return-void
.end method

.method private g()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->e:Landroidx/media3/extractor/u;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {v0}, Landroidx/media3/extractor/u;->o()V

    .line 9
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->e:Landroidx/media3/extractor/u;

    .line 11
    new-instance v1, Landroidx/media3/extractor/s0$b;

    .line 13
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    invoke-direct {v1, v2, v3}, Landroidx/media3/extractor/s0$b;-><init>(J)V

    .line 21
    invoke-interface {v0, v1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 24
    const/4 v0, 0x4

    .line 25
    iput v0, p0, Landroidx/media3/extractor/heif/a;->j:I

    .line 27
    return-void
.end method

.method private h(Landroidx/media3/extractor/metadata/c;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->e:Landroidx/media3/extractor/u;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    const/16 v1, 0x400

    .line 8
    const/4 v2, 0x4

    .line 9
    invoke-interface {v0, v1, v2}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Landroidx/media3/common/m0$b;

    .line 15
    invoke-direct {v1}, Landroidx/media3/common/m0$b;-><init>()V

    .line 18
    const-string v2, "image/heic"

    .line 20
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 23
    new-instance v2, Landroidx/media3/common/g1;

    .line 25
    const/4 v3, 0x1

    .line 26
    new-array v3, v3, [Landroidx/media3/common/g1$a;

    .line 28
    const/4 v4, 0x0

    .line 29
    aput-object p1, v3, v4

    .line 31
    invoke-direct {v2, v3}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 34
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->s0(Landroidx/media3/common/g1;)Landroidx/media3/common/m0$b;

    .line 37
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 40
    move-result-object p1

    .line 41
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 44
    return-void
.end method

.method private i(Landroidx/media3/extractor/t;)Z
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/heif/a;->m:I

    .line 3
    const/4 v1, 0x1

    .line 4
    const/16 v2, 0x8

    .line 6
    if-nez v0, :cond_1

    .line 8
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->d:Landroidx/media3/common/util/s0;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 13
    move-result-object v0

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-interface {p1, v0, v3, v2, v1}, Landroidx/media3/extractor/t;->e([BIIZ)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 21
    return v3

    .line 22
    :cond_0
    iput v2, p0, Landroidx/media3/extractor/heif/a;->m:I

    .line 24
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->d:Landroidx/media3/common/util/s0;

    .line 26
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 29
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->d:Landroidx/media3/common/util/s0;

    .line 31
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    .line 34
    move-result-wide v3

    .line 35
    iput-wide v3, p0, Landroidx/media3/extractor/heif/a;->l:J

    .line 37
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->d:Landroidx/media3/common/util/s0;

    .line 39
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 42
    move-result v0

    .line 43
    iput v0, p0, Landroidx/media3/extractor/heif/a;->k:I

    .line 45
    :cond_1
    iget-wide v3, p0, Landroidx/media3/extractor/heif/a;->l:J

    .line 47
    const-wide/16 v5, 0x1

    .line 49
    cmp-long v0, v3, v5

    .line 51
    if-nez v0, :cond_2

    .line 53
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->d:Landroidx/media3/common/util/s0;

    .line 55
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 58
    move-result-object v0

    .line 59
    invoke-interface {p1, v0, v2, v2}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 62
    iget v0, p0, Landroidx/media3/extractor/heif/a;->m:I

    .line 64
    add-int/2addr v0, v2

    .line 65
    iput v0, p0, Landroidx/media3/extractor/heif/a;->m:I

    .line 67
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->d:Landroidx/media3/common/util/s0;

    .line 69
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->b0()J

    .line 72
    move-result-wide v2

    .line 73
    iput-wide v2, p0, Landroidx/media3/extractor/heif/a;->l:J

    .line 75
    :cond_2
    iget v0, p0, Landroidx/media3/extractor/heif/a;->k:I

    .line 77
    const v2, 0x6d707664

    .line 80
    if-ne v0, v2, :cond_3

    .line 82
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 85
    move-result-wide v10

    .line 86
    iput-wide v10, p0, Landroidx/media3/extractor/heif/a;->n:J

    .line 88
    iget p1, p0, Landroidx/media3/extractor/heif/a;->m:I

    .line 90
    int-to-long v2, p1

    .line 91
    sub-long v6, v10, v2

    .line 93
    new-instance v3, Landroidx/media3/extractor/metadata/c;

    .line 95
    iget-wide v4, p0, Landroidx/media3/extractor/heif/a;->l:J

    .line 97
    int-to-long v8, p1

    .line 98
    sub-long v12, v4, v8

    .line 100
    const-wide/16 v4, 0x0

    .line 102
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 107
    invoke-direct/range {v3 .. v13}, Landroidx/media3/extractor/metadata/mp4/a;-><init>(JJJJJ)V

    .line 110
    iput-object v3, p0, Landroidx/media3/extractor/heif/a;->f:Landroidx/media3/extractor/metadata/c;

    .line 112
    invoke-direct {p0, v3}, Landroidx/media3/extractor/heif/a;->h(Landroidx/media3/extractor/metadata/c;)V

    .line 115
    const/4 p1, 0x2

    .line 116
    iput p1, p0, Landroidx/media3/extractor/heif/a;->j:I

    .line 118
    goto :goto_0

    .line 119
    :cond_3
    iput v1, p0, Landroidx/media3/extractor/heif/a;->j:I

    .line 121
    :goto_0
    return v1
.end method

.method private j(Landroidx/media3/extractor/t;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/heif/a;->l:J

    .line 3
    iget v2, p0, Landroidx/media3/extractor/heif/a;->m:I

    .line 5
    int-to-long v2, v2

    .line 6
    sub-long/2addr v0, v2

    .line 7
    long-to-int v0, v0

    .line 8
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 11
    const/4 p1, 0x0

    .line 12
    iput p1, p0, Landroidx/media3/extractor/heif/a;->m:I

    .line 14
    iput p1, p0, Landroidx/media3/extractor/heif/a;->j:I

    .line 16
    return-void
.end method

.method private k(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->h:Landroidx/media3/extractor/x0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->g:Landroidx/media3/extractor/t;

    .line 7
    if-eq p1, v0, :cond_1

    .line 9
    :cond_0
    iput-object p1, p0, Landroidx/media3/extractor/heif/a;->g:Landroidx/media3/extractor/t;

    .line 11
    new-instance v0, Landroidx/media3/extractor/x0;

    .line 13
    iget-wide v1, p0, Landroidx/media3/extractor/heif/a;->n:J

    .line 15
    invoke-direct {v0, p1, v1, v2}, Landroidx/media3/extractor/x0;-><init>(Landroidx/media3/extractor/t;J)V

    .line 18
    iput-object v0, p0, Landroidx/media3/extractor/heif/a;->h:Landroidx/media3/extractor/x0;

    .line 20
    :cond_1
    iget-object p1, p0, Landroidx/media3/extractor/heif/a;->i:Landroidx/media3/extractor/mp4/s;

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->h:Landroidx/media3/extractor/x0;

    .line 27
    invoke-virtual {p1, v0, p2}, Landroidx/media3/extractor/mp4/s;->d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 30
    move-result p1

    .line 31
    const/4 v0, 0x1

    .line 32
    if-ne p1, v0, :cond_2

    .line 34
    iget-wide v0, p2, Landroidx/media3/extractor/q0;->a:J

    .line 36
    iget-wide v2, p0, Landroidx/media3/extractor/heif/a;->n:J

    .line 38
    add-long/2addr v0, v2

    .line 39
    iput-wide v0, p2, Landroidx/media3/extractor/q0;->a:J

    .line 41
    :cond_2
    return p1
.end method

.method private l(Landroidx/media3/extractor/t;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->i:Landroidx/media3/extractor/mp4/s;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/media3/extractor/mp4/s;

    .line 7
    sget-object v1, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    .line 9
    const/16 v2, 0x8

    .line 11
    invoke-direct {v0, v1, v2}, Landroidx/media3/extractor/mp4/s;-><init>(Landroidx/media3/extractor/text/q$a;I)V

    .line 14
    iput-object v0, p0, Landroidx/media3/extractor/heif/a;->i:Landroidx/media3/extractor/mp4/s;

    .line 16
    :cond_0
    new-instance v0, Landroidx/media3/extractor/x0;

    .line 18
    iget-wide v1, p0, Landroidx/media3/extractor/heif/a;->n:J

    .line 20
    invoke-direct {v0, p1, v1, v2}, Landroidx/media3/extractor/x0;-><init>(Landroidx/media3/extractor/t;J)V

    .line 23
    iput-object v0, p0, Landroidx/media3/extractor/heif/a;->h:Landroidx/media3/extractor/x0;

    .line 25
    iget-object p1, p0, Landroidx/media3/extractor/heif/a;->i:Landroidx/media3/extractor/mp4/s;

    .line 27
    invoke-virtual {p1, v0}, Landroidx/media3/extractor/mp4/s;->e(Landroidx/media3/extractor/t;)Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    iget-object p1, p0, Landroidx/media3/extractor/heif/a;->i:Landroidx/media3/extractor/mp4/s;

    .line 35
    new-instance v0, Landroidx/media3/extractor/y0;

    .line 37
    iget-wide v1, p0, Landroidx/media3/extractor/heif/a;->n:J

    .line 39
    iget-object v3, p0, Landroidx/media3/extractor/heif/a;->e:Landroidx/media3/extractor/u;

    .line 41
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-direct {v0, v1, v2, v3}, Landroidx/media3/extractor/y0;-><init>(JLandroidx/media3/extractor/u;)V

    .line 47
    invoke-virtual {p1, v0}, Landroidx/media3/extractor/mp4/s;->f(Landroidx/media3/extractor/u;)V

    .line 50
    const/4 p1, 0x3

    .line 51
    iput p1, p0, Landroidx/media3/extractor/heif/a;->j:I

    .line 53
    return-void

    .line 54
    :cond_1
    invoke-direct {p0}, Landroidx/media3/extractor/heif/a;->g()V

    .line 57
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    iput p1, p0, Landroidx/media3/extractor/heif/a;->j:I

    .line 10
    iput p1, p0, Landroidx/media3/extractor/heif/a;->m:I

    .line 12
    const-wide/16 p1, -0x1

    .line 14
    iput-wide p1, p0, Landroidx/media3/extractor/heif/a;->n:J

    .line 16
    iget-object p1, p0, Landroidx/media3/extractor/heif/a;->i:Landroidx/media3/extractor/mp4/s;

    .line 18
    if-eqz p1, :cond_1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, Landroidx/media3/extractor/heif/a;->i:Landroidx/media3/extractor/mp4/s;

    .line 26
    return-void

    .line 27
    :cond_0
    iget v0, p0, Landroidx/media3/extractor/heif/a;->j:I

    .line 29
    const/4 v1, 0x3

    .line 30
    if-ne v0, v1, :cond_1

    .line 32
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->i:Landroidx/media3/extractor/mp4/s;

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/mp4/s;->a(JJ)V

    .line 40
    :cond_1
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    :goto_0
    iget v0, p0, Landroidx/media3/extractor/heif/a;->j:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_5

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_4

    .line 9
    const/4 v2, 0x2

    .line 10
    if-eq v0, v2, :cond_3

    .line 12
    const/4 v2, 0x3

    .line 13
    if-eq v0, v2, :cond_2

    .line 15
    const/4 p1, 0x4

    .line 16
    if-ne v0, p1, :cond_1

    .line 18
    return v1

    .line 19
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 24
    throw p1

    .line 25
    :cond_2
    invoke-direct {p0, p1, p2}, Landroidx/media3/extractor/heif/a;->k(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_3
    invoke-direct {p0, p1}, Landroidx/media3/extractor/heif/a;->l(Landroidx/media3/extractor/t;)V

    .line 33
    goto :goto_0

    .line 34
    :cond_4
    invoke-direct {p0, p1}, Landroidx/media3/extractor/heif/a;->j(Landroidx/media3/extractor/t;)V

    .line 37
    goto :goto_0

    .line 38
    :cond_5
    invoke-direct {p0, p1}, Landroidx/media3/extractor/heif/a;->i(Landroidx/media3/extractor/t;)Z

    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_0

    .line 44
    invoke-direct {p0}, Landroidx/media3/extractor/heif/a;->g()V

    .line 47
    return v1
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
    invoke-static {p1, v0}, Landroidx/media3/extractor/heif/c;->a(Landroidx/media3/extractor/t;Z)Z

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/heif/a;->e:Landroidx/media3/extractor/u;

    .line 3
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/heif/a;->i:Landroidx/media3/extractor/mp4/s;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/heif/a;->i:Landroidx/media3/extractor/mp4/s;

    .line 11
    :cond_0
    return-void
.end method

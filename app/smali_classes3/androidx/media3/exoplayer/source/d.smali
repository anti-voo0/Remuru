.class public final Landroidx/media3/exoplayer/source/d;
.super Ljava/lang/Object;
.source "ClippingMediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0;
.implements Landroidx/media3/exoplayer/source/r0$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/d$a;
    }
.end annotation


# instance fields
.field public final a:Landroidx/media3/exoplayer/source/r0;

.field private final b:Z

.field private c:Landroidx/media3/exoplayer/source/r0$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:[Landroidx/media3/exoplayer/source/d$a;

.field private e:J

.field private f:J

.field g:J

.field h:J

.field private i:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Z


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/r0;ZJJ)V
    .locals 8

    .prologue
    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-wide v3, p3

    move-wide v5, p5

    .line 1
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/source/d;-><init>(Landroidx/media3/exoplayer/source/r0;ZJJZ)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/source/r0;ZJJZ)V
    .locals 2
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    const/4 p1, 0x0

    .line 4
    new-array p1, p1, [Landroidx/media3/exoplayer/source/d$a;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/d;->d:[Landroidx/media3/exoplayer/source/d$a;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz p2, :cond_0

    move-wide p1, p3

    goto :goto_0

    :cond_0
    move-wide p1, v0

    .line 5
    :goto_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/d;->e:J

    .line 6
    iput-wide v0, p0, Landroidx/media3/exoplayer/source/d;->f:J

    .line 7
    iput-boolean p7, p0, Landroidx/media3/exoplayer/source/d;->b:Z

    .line 8
    invoke-virtual {p0, p3, p4, p5, p6}, Landroidx/media3/exoplayer/source/d;->B(JJ)V

    return-void
.end method

.method private static A(JJ[Landroidx/media3/exoplayer/trackselection/v;)Z
    .locals 2

    .prologue
    .line 1
    cmp-long p2, p0, p2

    .line 3
    const/4 p3, 0x1

    .line 4
    if-gez p2, :cond_0

    .line 6
    return p3

    .line 7
    :cond_0
    const-wide/16 v0, 0x0

    .line 9
    cmp-long p0, p0, v0

    .line 11
    const/4 p1, 0x0

    .line 12
    if-eqz p0, :cond_2

    .line 14
    array-length p0, p4

    .line 15
    move p2, p1

    .line 16
    :goto_0
    if-ge p2, p0, :cond_2

    .line 18
    aget-object v0, p4, p2

    .line 20
    if-eqz v0, :cond_1

    .line 22
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->n()Landroidx/media3/common/m0;

    .line 25
    move-result-object v0

    .line 26
    iget-object v1, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 28
    iget-object v0, v0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 30
    invoke-static {v1, v0}, Landroidx/media3/common/h1;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 36
    return p3

    .line 37
    :cond_1
    add-int/lit8 p2, p2, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    return p1
.end method

.method private static C(Landroidx/media3/exoplayer/s3;JJ)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget v1, v0, Landroidx/media3/common/m0;->K:I

    .line 8
    if-nez v1, :cond_1

    .line 10
    iget v2, v0, Landroidx/media3/common/m0;->L:I

    .line 12
    if-eqz v2, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    :goto_0
    const-wide/16 v2, 0x0

    .line 18
    cmp-long p1, p1, v2

    .line 20
    const/4 p2, 0x0

    .line 21
    if-eqz p1, :cond_2

    .line 23
    move v1, p2

    .line 24
    :cond_2
    const-wide/high16 v2, -0x8000000000000000L

    .line 26
    cmp-long p1, p3, v2

    .line 28
    if-eqz p1, :cond_3

    .line 30
    goto :goto_1

    .line 31
    :cond_3
    iget p2, v0, Landroidx/media3/common/m0;->L:I

    .line 33
    :goto_1
    invoke-virtual {v0}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1, v1}, Landroidx/media3/common/m0$b;->e0(I)Landroidx/media3/common/m0$b;

    .line 40
    invoke-virtual {p1, p2}, Landroidx/media3/common/m0$b;->f0(I)Landroidx/media3/common/m0$b;

    .line 43
    invoke-virtual {p1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 49
    return-void
.end method

.method static synthetic b(Landroidx/media3/exoplayer/source/d;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/source/d;->j:Z

    .line 3
    return p0
.end method

.method static synthetic n(Landroidx/media3/exoplayer/s3;JJ)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/d;->C(Landroidx/media3/exoplayer/s3;JJ)V

    .line 4
    return-void
.end method

.method static synthetic o(Landroidx/media3/exoplayer/source/d;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/d;->f:J

    .line 3
    return-wide v0
.end method

.method static synthetic q(Landroidx/media3/exoplayer/source/d;J)J
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/d;->f:J

    .line 3
    return-wide p1
.end method

.method private r(JLandroidx/media3/exoplayer/o5;)Landroidx/media3/exoplayer/o5;
    .locals 8

    .prologue
    .line 1
    iget-wide v0, p3, Landroidx/media3/exoplayer/o5;->a:J

    .line 3
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/d;->g:J

    .line 5
    sub-long v4, p1, v2

    .line 7
    const-wide/16 v2, 0x0

    .line 9
    invoke-static/range {v0 .. v5}, Landroidx/media3/common/util/r1;->y(JJJ)J

    .line 12
    move-result-wide v0

    .line 13
    iget-wide v2, p3, Landroidx/media3/exoplayer/o5;->b:J

    .line 15
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/d;->h:J

    .line 17
    const-wide/high16 v6, -0x8000000000000000L

    .line 19
    cmp-long v6, v4, v6

    .line 21
    if-nez v6, :cond_0

    .line 23
    const-wide p1, 0x7fffffffffffffffL

    .line 28
    :goto_0
    move-wide v6, p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    sub-long p1, v4, p1

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    const-wide/16 v4, 0x0

    .line 35
    invoke-static/range {v2 .. v7}, Landroidx/media3/common/util/r1;->y(JJJ)J

    .line 38
    move-result-wide p1

    .line 39
    iget-wide v2, p3, Landroidx/media3/exoplayer/o5;->a:J

    .line 41
    cmp-long v2, v0, v2

    .line 43
    if-nez v2, :cond_1

    .line 45
    iget-wide v2, p3, Landroidx/media3/exoplayer/o5;->b:J

    .line 47
    cmp-long v2, p1, v2

    .line 49
    if-nez v2, :cond_1

    .line 51
    return-object p3

    .line 52
    :cond_1
    new-instance p3, Landroidx/media3/exoplayer/o5;

    .line 54
    invoke-direct {p3, v0, v1, p1, p2}, Landroidx/media3/exoplayer/o5;-><init>(JJ)V

    .line 57
    return-object p3
.end method

.method private static t(JJJ)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Ljava/lang/Math;->max(JJ)J

    .line 4
    move-result-wide p0

    .line 5
    const-wide/high16 p2, -0x8000000000000000L

    .line 7
    cmp-long p2, p4, p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    invoke-static {p0, p1, p4, p5}, Ljava/lang/Math;->min(JJ)J

    .line 14
    move-result-wide p0

    .line 15
    :cond_0
    return-wide p0
.end method


# virtual methods
.method public B(JJ)V
    .locals 7

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/d;->g:J

    .line 3
    iput-wide p3, p0, Landroidx/media3/exoplayer/source/d;->h:J

    .line 5
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/d;->b:Z

    .line 7
    if-eqz p1, :cond_3

    .line 9
    iget-object p1, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 11
    invoke-interface {p1, p3, p4}, Landroidx/media3/exoplayer/source/r0;->l(J)J

    .line 14
    move-result-wide v2

    .line 15
    const-wide/high16 p1, -0x8000000000000000L

    .line 17
    cmp-long p1, v2, p1

    .line 19
    const/4 p2, 0x1

    .line 20
    const/4 v6, 0x0

    .line 21
    if-eqz p1, :cond_1

    .line 23
    cmp-long p1, v2, p3

    .line 25
    if-nez p1, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v0, v6

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    move v0, p2

    .line 31
    :goto_1
    const-string v1, "Period updating end positions not supported, %s!=%s"

    .line 33
    move-wide v4, p3

    .line 34
    invoke-static/range {v0 .. v5}, Lcom/google/common/base/j0;->v0(ZLjava/lang/String;JJ)V

    .line 37
    cmp-long p1, v2, v4

    .line 39
    if-nez p1, :cond_2

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    move p2, v6

    .line 43
    :goto_2
    iput-boolean p2, p0, Landroidx/media3/exoplayer/source/d;->j:Z

    .line 45
    :cond_3
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->a()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c(JLandroidx/media3/exoplayer/o5;)J
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/d;->g:J

    .line 3
    cmp-long v2, p1, v0

    .line 5
    if-nez v2, :cond_0

    .line 7
    return-wide v0

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/d;->r(JLandroidx/media3/exoplayer/o5;)Landroidx/media3/exoplayer/o5;

    .line 11
    move-result-object p3

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 14
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/r0;->c(JLandroidx/media3/exoplayer/o5;)J

    .line 17
    move-result-wide p1

    .line 18
    return-wide p1
.end method

.method public d()J
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->d()J

    .line 6
    move-result-wide v0

    .line 7
    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/d;->j:Z

    .line 9
    const-wide/high16 v3, -0x8000000000000000L

    .line 11
    if-eqz v2, :cond_0

    .line 13
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/d;->h:J

    .line 15
    cmp-long v2, v5, v3

    .line 17
    if-eqz v2, :cond_1

    .line 19
    cmp-long v2, v0, v3

    .line 21
    if-eqz v2, :cond_1

    .line 23
    invoke-static {v5, v6, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 26
    move-result-wide v0

    .line 27
    return-wide v0

    .line 28
    :cond_0
    cmp-long v2, v0, v3

    .line 30
    if-eqz v2, :cond_2

    .line 32
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/d;->h:J

    .line 34
    cmp-long v2, v5, v3

    .line 36
    if-eqz v2, :cond_1

    .line 38
    cmp-long v2, v0, v5

    .line 40
    if-ltz v2, :cond_1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-wide v0

    .line 44
    :cond_2
    :goto_0
    return-wide v3
.end method

.method public e(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/r0;->e(J)V

    .line 6
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/w3;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r0;->f(Landroidx/media3/exoplayer/w3;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g()J
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->g()J

    .line 6
    move-result-wide v0

    .line 7
    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/d;->j:Z

    .line 9
    const-wide/high16 v3, -0x8000000000000000L

    .line 11
    if-eqz v2, :cond_0

    .line 13
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/d;->h:J

    .line 15
    cmp-long v2, v5, v3

    .line 17
    if-eqz v2, :cond_1

    .line 19
    cmp-long v2, v0, v3

    .line 21
    if-eqz v2, :cond_1

    .line 23
    invoke-static {v5, v6, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 26
    move-result-wide v0

    .line 27
    return-wide v0

    .line 28
    :cond_0
    cmp-long v2, v0, v3

    .line 30
    if-eqz v2, :cond_2

    .line 32
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/d;->h:J

    .line 34
    cmp-long v2, v5, v3

    .line 36
    if-eqz v2, :cond_1

    .line 38
    cmp-long v2, v0, v5

    .line 40
    if-ltz v2, :cond_1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-wide v0

    .line 44
    :cond_2
    :goto_0
    return-wide v3
.end method

.method public h(Landroidx/media3/exoplayer/source/r0;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/d;->i:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/d;->c:Landroidx/media3/exoplayer/source/r0$a;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r0$a;->h(Landroidx/media3/exoplayer/source/r0;)V

    .line 14
    return-void
.end method

.method public i(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/v;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/media3/common/StreamKey;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r0;->i(Ljava/util/List;)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public j(J)J
    .locals 7

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    iput-wide v0, p0, Landroidx/media3/exoplayer/source/d;->e:J

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->d:[Landroidx/media3/exoplayer/source/d$a;

    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 14
    aget-object v3, v0, v2

    .line 16
    if-eqz v3, :cond_0

    .line 18
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/d$a;->a()V

    .line 21
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 26
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/r0;->j(J)J

    .line 29
    move-result-wide v1

    .line 30
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/d;->g:J

    .line 32
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/d;->h:J

    .line 34
    invoke-static/range {v1 .. v6}, Landroidx/media3/exoplayer/source/d;->t(JJJ)J

    .line 37
    move-result-wide p1

    .line 38
    return-wide p1
.end method

.method public k()J
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/d;->w()Z

    .line 4
    move-result v0

    .line 5
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/d;->e:J

    .line 14
    iput-wide v1, p0, Landroidx/media3/exoplayer/source/d;->e:J

    .line 16
    iput-wide v3, p0, Landroidx/media3/exoplayer/source/d;->f:J

    .line 18
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/d;->k()J

    .line 21
    move-result-wide v5

    .line 22
    cmp-long v0, v5, v1

    .line 24
    if-eqz v0, :cond_0

    .line 26
    return-wide v5

    .line 27
    :cond_0
    return-wide v3

    .line 28
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 30
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->k()J

    .line 33
    move-result-wide v3

    .line 34
    cmp-long v0, v3, v1

    .line 36
    if-nez v0, :cond_2

    .line 38
    return-wide v1

    .line 39
    :cond_2
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/d;->g:J

    .line 41
    iget-wide v7, p0, Landroidx/media3/exoplayer/source/d;->h:J

    .line 43
    invoke-static/range {v3 .. v8}, Landroidx/media3/exoplayer/source/d;->t(JJJ)J

    .line 46
    move-result-wide v3

    .line 47
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/d;->f:J

    .line 49
    cmp-long v0, v3, v5

    .line 51
    if-nez v0, :cond_3

    .line 53
    return-wide v1

    .line 54
    :cond_3
    iput-wide v3, p0, Landroidx/media3/exoplayer/source/d;->f:J

    .line 56
    return-wide v3
.end method

.method public bridge synthetic m(Landroidx/media3/exoplayer/source/r1;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/d;->y(Landroidx/media3/exoplayer/source/r0;)V

    .line 6
    return-void
.end method

.method public p()Landroidx/media3/exoplayer/source/f2;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->p()Landroidx/media3/exoplayer/source/f2;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p3

    .line 5
    array-length v2, v1

    .line 6
    new-array v2, v2, [Landroidx/media3/exoplayer/source/d$a;

    .line 8
    iput-object v2, v0, Landroidx/media3/exoplayer/source/d;->d:[Landroidx/media3/exoplayer/source/d$a;

    .line 10
    array-length v2, v1

    .line 11
    new-array v6, v2, [Landroidx/media3/exoplayer/source/q1;

    .line 13
    const/4 v2, 0x0

    .line 14
    move v3, v2

    .line 15
    :goto_0
    array-length v4, v1

    .line 16
    const/4 v10, 0x0

    .line 17
    if-ge v3, v4, :cond_1

    .line 19
    iget-object v4, v0, Landroidx/media3/exoplayer/source/d;->d:[Landroidx/media3/exoplayer/source/d$a;

    .line 21
    aget-object v5, v1, v3

    .line 23
    check-cast v5, Landroidx/media3/exoplayer/source/d$a;

    .line 25
    aput-object v5, v4, v3

    .line 27
    if-eqz v5, :cond_0

    .line 29
    iget-object v10, v5, Landroidx/media3/exoplayer/source/d$a;->a:Landroidx/media3/exoplayer/source/q1;

    .line 31
    :cond_0
    aput-object v10, v6, v3

    .line 33
    add-int/lit8 v3, v3, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v3, v0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 38
    move-object/from16 v4, p1

    .line 40
    move-object/from16 v5, p2

    .line 42
    move-object/from16 v7, p4

    .line 44
    move-wide/from16 v8, p5

    .line 46
    invoke-interface/range {v3 .. v9}, Landroidx/media3/exoplayer/source/r0;->s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J

    .line 49
    move-result-wide v11

    .line 50
    iget-wide v3, v0, Landroidx/media3/exoplayer/source/d;->h:J

    .line 52
    move-wide/from16 v13, p5

    .line 54
    move-wide v15, v3

    .line 55
    invoke-static/range {v11 .. v16}, Landroidx/media3/exoplayer/source/d;->t(JJJ)J

    .line 58
    move-result-wide v3

    .line 59
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/d;->w()Z

    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_2

    .line 65
    move-object/from16 v5, p1

    .line 67
    move-wide/from16 v13, p5

    .line 69
    invoke-static {v11, v12, v13, v14, v5}, Landroidx/media3/exoplayer/source/d;->A(JJ[Landroidx/media3/exoplayer/trackselection/v;)Z

    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_2

    .line 75
    move-wide v7, v3

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 82
    :goto_1
    iput-wide v7, v0, Landroidx/media3/exoplayer/source/d;->e:J

    .line 84
    :goto_2
    array-length v5, v1

    .line 85
    if-ge v2, v5, :cond_6

    .line 87
    aget-object v5, v6, v2

    .line 89
    if-nez v5, :cond_3

    .line 91
    iget-object v5, v0, Landroidx/media3/exoplayer/source/d;->d:[Landroidx/media3/exoplayer/source/d$a;

    .line 93
    aput-object v10, v5, v2

    .line 95
    goto :goto_3

    .line 96
    :cond_3
    iget-object v7, v0, Landroidx/media3/exoplayer/source/d;->d:[Landroidx/media3/exoplayer/source/d$a;

    .line 98
    aget-object v8, v7, v2

    .line 100
    if-eqz v8, :cond_4

    .line 102
    iget-object v8, v8, Landroidx/media3/exoplayer/source/d$a;->a:Landroidx/media3/exoplayer/source/q1;

    .line 104
    if-eq v8, v5, :cond_5

    .line 106
    :cond_4
    new-instance v8, Landroidx/media3/exoplayer/source/d$a;

    .line 108
    invoke-direct {v8, v0, v5}, Landroidx/media3/exoplayer/source/d$a;-><init>(Landroidx/media3/exoplayer/source/d;Landroidx/media3/exoplayer/source/q1;)V

    .line 111
    aput-object v8, v7, v2

    .line 113
    :cond_5
    :goto_3
    iget-object v5, v0, Landroidx/media3/exoplayer/source/d;->d:[Landroidx/media3/exoplayer/source/d$a;

    .line 115
    aget-object v5, v5, v2

    .line 117
    aput-object v5, v1, v2

    .line 119
    add-int/lit8 v2, v2, 0x1

    .line 121
    goto :goto_2

    .line 122
    :cond_6
    return-wide v3
.end method

.method public u()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->i:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 7
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->u()V

    .line 10
    return-void

    .line 11
    :cond_0
    throw v0
.end method

.method public v(Landroidx/media3/exoplayer/source/r0$a;J)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/d;->c:Landroidx/media3/exoplayer/source/r0$a;

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 5
    invoke-interface {p1, p0, p2, p3}, Landroidx/media3/exoplayer/source/r0;->v(Landroidx/media3/exoplayer/source/r0$a;J)V

    .line 8
    return-void
.end method

.method w()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/d;->e:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public x(JZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/r0;->x(JZ)V

    .line 6
    return-void
.end method

.method public y(Landroidx/media3/exoplayer/source/r0;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/d;->c:Landroidx/media3/exoplayer/source/r0$a;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 9
    return-void
.end method

.method public z(Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/d;->i:Landroidx/media3/exoplayer/source/ClippingMediaSource$IllegalClippingException;

    .line 3
    return-void
.end method

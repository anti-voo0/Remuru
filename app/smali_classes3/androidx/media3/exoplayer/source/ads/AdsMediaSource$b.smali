.class final Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;
.super Ljava/lang/Object;
.source "AdsMediaSource.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/ads/AdsMediaSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/source/s0$b;

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/r0;",
            ">;"
        }
    .end annotation
.end field

.field private c:Landroidx/media3/common/z0;

.field private d:Landroidx/media3/exoplayer/source/s0;

.field private e:Landroidx/media3/common/o4;

.field private f:J

.field final synthetic g:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/s0$b;J)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 2
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->g:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 4
    iput-wide p3, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->f:J

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/s0$b;JLandroidx/media3/exoplayer/source/ads/AdsMediaSource$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/s0$b;J)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;JZ)Landroidx/media3/exoplayer/source/r0;
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->k(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;JZ)Landroidx/media3/exoplayer/source/r0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;)J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->m()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;Landroidx/media3/exoplayer/source/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->s(Landroidx/media3/exoplayer/source/r0;)V

    .line 4
    return-void
.end method

.method static d(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    .line 3
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->r()V

    .line 4
    return-void
.end method

.method static synthetic f(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;Landroidx/media3/common/o4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->n(Landroidx/media3/common/o4;)V

    .line 4
    return-void
.end method

.method static synthetic g(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    return-object p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->t(J)V

    .line 4
    return-void
.end method

.method static synthetic i(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->o()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic j(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/z0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->p(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/z0;)V

    .line 4
    return-void
.end method

.method private k(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;JZ)Landroidx/media3/exoplayer/source/r0;
    .locals 8

    .prologue
    .line 1
    new-instance v1, Landroidx/media3/exoplayer/source/e0;

    .line 3
    invoke-direct {v1, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/e0;-><init>(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)V

    .line 6
    if-eqz p5, :cond_0

    .line 8
    new-instance v0, Landroidx/media3/exoplayer/source/d;

    .line 10
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->f:J

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    move-wide v3, p3

    .line 15
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/source/d;-><init>(Landroidx/media3/exoplayer/source/r0;ZJJZ)V

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v1

    .line 20
    :goto_0
    iget-object p2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    .line 22
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    iget-object p2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->d:Landroidx/media3/exoplayer/source/s0;

    .line 27
    if-eqz p2, :cond_1

    .line 29
    invoke-virtual {v1, p2}, Landroidx/media3/exoplayer/source/e0;->y(Landroidx/media3/exoplayer/source/s0;)V

    .line 32
    new-instance p2, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;

    .line 34
    iget-object p3, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->g:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 36
    iget-object p4, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->c:Landroidx/media3/common/z0;

    .line 38
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-direct {p2, p3, p4}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/common/z0;)V

    .line 44
    invoke-virtual {v1, p2}, Landroidx/media3/exoplayer/source/e0;->z(Landroidx/media3/exoplayer/source/e0$a;)V

    .line 47
    :cond_1
    iget-object p2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->e:Landroidx/media3/common/o4;

    .line 49
    if-eqz p2, :cond_2

    .line 51
    const/4 p3, 0x0

    .line 52
    invoke-virtual {p2, p3}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 55
    move-result-object p2

    .line 56
    new-instance p3, Landroidx/media3/exoplayer/source/s0$b;

    .line 58
    iget-wide p4, p1, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 60
    invoke-direct {p3, p2, p4, p5}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;J)V

    .line 63
    invoke-virtual {v1, p3}, Landroidx/media3/exoplayer/source/e0;->b(Landroidx/media3/exoplayer/source/s0$b;)V

    .line 66
    :cond_2
    return-object v0
.end method

.method private l(I)Landroidx/media3/exoplayer/source/e0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/source/r0;

    .line 9
    instance-of v0, p1, Landroidx/media3/exoplayer/source/d;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    check-cast p1, Landroidx/media3/exoplayer/source/d;

    .line 15
    iget-object p1, p1, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 17
    :cond_0
    check-cast p1, Landroidx/media3/exoplayer/source/e0;

    .line 19
    return-object p1
.end method

.method private m()J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->e:Landroidx/media3/common/o4;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    return-wide v0

    .line 11
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->g:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 13
    invoke-static {v1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->P0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)Landroidx/media3/common/o4$b;

    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v2, v1, v2}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 21
    move-result-object v0

    .line 22
    iget-wide v0, v0, Landroidx/media3/common/o4$b;->d:J

    .line 24
    return-wide v0
.end method

.method private n(Landroidx/media3/common/o4;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/o4;->p()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v0, v2, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v2, v1

    .line 11
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->e:Landroidx/media3/common/o4;

    .line 16
    if-nez v0, :cond_2

    .line 18
    invoke-virtual {p1, v1}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    :goto_1
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    .line 24
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 27
    move-result v2

    .line 28
    if-ge v1, v2, :cond_1

    .line 30
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->l(I)Landroidx/media3/exoplayer/source/e0;

    .line 33
    move-result-object v2

    .line 34
    new-instance v3, Landroidx/media3/exoplayer/source/s0$b;

    .line 36
    iget-object v4, v2, Landroidx/media3/exoplayer/source/e0;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 38
    iget-wide v4, v4, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 40
    invoke-direct {v3, v0, v4, v5}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;J)V

    .line 43
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/source/e0;->b(Landroidx/media3/exoplayer/source/s0$b;)V

    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->f:J

    .line 51
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->t(J)V

    .line 54
    :cond_2
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->e:Landroidx/media3/common/o4;

    .line 56
    return-void
.end method

.method private o()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->d:Landroidx/media3/exoplayer/source/s0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method private p(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/z0;)V
    .locals 4

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->d:Landroidx/media3/exoplayer/source/s0;

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->c:Landroidx/media3/common/z0;

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 11
    move-result v1

    .line 12
    if-ge v0, v1, :cond_0

    .line 14
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->l(I)Landroidx/media3/exoplayer/source/e0;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/source/e0;->y(Landroidx/media3/exoplayer/source/s0;)V

    .line 21
    new-instance v2, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;

    .line 23
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->g:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 25
    invoke-direct {v2, v3, p2}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/common/z0;)V

    .line 28
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/source/e0;->z(Landroidx/media3/exoplayer/source/e0$a;)V

    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object p2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->g:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 38
    invoke-static {p2, v0, p1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->N0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0;)V

    .line 41
    return-void
.end method

.method private q()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private r()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->o()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->g:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 11
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->Q0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Ljava/lang/Object;)V

    .line 14
    :cond_0
    return-void
.end method

.method private s(Landroidx/media3/exoplayer/source/r0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 6
    instance-of v0, p1, Landroidx/media3/exoplayer/source/d;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    check-cast p1, Landroidx/media3/exoplayer/source/d;

    .line 12
    iget-object p1, p1, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 14
    :cond_0
    check-cast p1, Landroidx/media3/exoplayer/source/e0;

    .line 16
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/e0;->w()V

    .line 19
    return-void
.end method

.method private t(J)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->g:Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->O0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->f:J

    .line 11
    const-wide/high16 v2, -0x8000000000000000L

    .line 13
    cmp-long v0, v0, v2

    .line 15
    if-nez v0, :cond_2

    .line 17
    cmp-long v0, p1, v2

    .line 19
    if-nez v0, :cond_0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->f:J

    .line 24
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    .line 27
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 30
    move-result v1

    .line 31
    if-ge v0, v1, :cond_2

    .line 33
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    .line 35
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v1

    .line 39
    instance-of v1, v1, Landroidx/media3/exoplayer/source/d;

    .line 41
    if-eqz v1, :cond_1

    .line 43
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b:Ljava/util/List;

    .line 45
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Landroidx/media3/exoplayer/source/d;

    .line 51
    const-wide/16 v2, 0x0

    .line 53
    invoke-virtual {v1, v2, v3, p1, p2}, Landroidx/media3/exoplayer/source/d;->B(JJ)V

    .line 56
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    :goto_1
    return-void
.end method

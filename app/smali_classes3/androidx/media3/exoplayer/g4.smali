.class final Landroidx/media3/exoplayer/g4;
.super Ljava/lang/Object;
.source "MediaPeriodQueue.java"


# static fields
.field public static final s:J = 0xe8d4a51000L

.field private static final t:I = 0x64

.field private static final u:J = 0x4c4b40L

.field static final v:I = 0x1

.field static final w:I = 0x2


# instance fields
.field private final a:Landroidx/media3/common/o4$b;

.field private final b:Landroidx/media3/common/o4$d;

.field private final c:Landroidx/media3/exoplayer/analytics/a;

.field private final d:Landroidx/media3/common/util/x;

.field private final e:Landroidx/media3/exoplayer/d4$a;

.field private f:J

.field private g:I

.field private h:Z

.field private i:Landroidx/media3/exoplayer/ExoPlayer$c;

.field private j:Landroidx/media3/exoplayer/d4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:Landroidx/media3/exoplayer/d4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Landroidx/media3/exoplayer/d4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private m:Landroidx/media3/exoplayer/d4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private n:Landroidx/media3/exoplayer/d4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private o:I

.field private p:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private q:J

.field private r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/d4;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/analytics/a;Landroidx/media3/common/util/x;Landroidx/media3/exoplayer/d4$a;Landroidx/media3/exoplayer/ExoPlayer$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/g4;->c:Landroidx/media3/exoplayer/analytics/a;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/g4;->d:Landroidx/media3/common/util/x;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/g4;->e:Landroidx/media3/exoplayer/d4$a;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/g4;->i:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 12
    new-instance p1, Landroidx/media3/common/o4$b;

    .line 14
    invoke-direct {p1}, Landroidx/media3/common/o4$b;-><init>()V

    .line 17
    iput-object p1, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 19
    new-instance p1, Landroidx/media3/common/o4$d;

    .line 21
    invoke-direct {p1}, Landroidx/media3/common/o4$d;-><init>()V

    .line 24
    iput-object p1, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 26
    new-instance p1, Ljava/util/ArrayList;

    .line 28
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 31
    iput-object p1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 33
    return-void
.end method

.method private A(Ljava/lang/Object;Landroidx/media3/common/o4;)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 3
    invoke-virtual {p2, p1, v0}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 6
    move-result-object p1

    .line 7
    iget-object p1, p1, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 9
    iget p1, p1, Landroidx/media3/common/b;->b:I

    .line 11
    iget-object p2, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 13
    iget-object v0, p2, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 15
    iget v0, v0, Landroidx/media3/common/b;->e:I

    .line 17
    if-lez p1, :cond_1

    .line 19
    invoke-virtual {p2, v0}, Landroidx/media3/common/o4$b;->v(I)Z

    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_1

    .line 25
    const/4 p2, 0x1

    .line 26
    if-gt p1, p2, :cond_0

    .line 28
    iget-object p1, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 30
    invoke-virtual {p1, v0}, Landroidx/media3/common/o4$b;->h(I)J

    .line 33
    move-result-wide v0

    .line 34
    const-wide/high16 v2, -0x8000000000000000L

    .line 36
    cmp-long p1, v0, v2

    .line 38
    if-eqz p1, :cond_1

    .line 40
    :cond_0
    return p2

    .line 41
    :cond_1
    const/4 p1, 0x0

    .line 42
    return p1
.end method

.method private C(Landroidx/media3/exoplayer/source/s0$b;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget p1, p1, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 9
    const/4 v0, -0x1

    .line 10
    if-ne p1, v0, :cond_0

    .line 12
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method private D(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;Z)Z
    .locals 7

    .prologue
    .line 1
    iget-object p2, p2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 3
    invoke-virtual {p1, p2}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 6
    move-result v1

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 9
    const/4 v6, 0x0

    .line 10
    invoke-virtual {p1, v1, p2, v6}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 13
    move-result-object p2

    .line 14
    iget p2, p2, Landroidx/media3/common/o4$b;->c:I

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 18
    const-wide/16 v2, 0x0

    .line 20
    invoke-virtual {p1, p2, v0, v2, v3}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 23
    move-result-object p2

    .line 24
    iget-boolean p2, p2, Landroidx/media3/common/o4$d;->i:Z

    .line 26
    if-nez p2, :cond_0

    .line 28
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 30
    iget-object v3, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 32
    iget v4, p0, Landroidx/media3/exoplayer/g4;->g:I

    .line 34
    iget-boolean v5, p0, Landroidx/media3/exoplayer/g4;->h:Z

    .line 36
    move-object v0, p1

    .line 37
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/common/o4;->A(ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;IZ)Z

    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_0

    .line 43
    if-eqz p3, :cond_0

    .line 45
    const/4 p1, 0x1

    .line 46
    return p1

    .line 47
    :cond_0
    return v6
.end method

.method private E(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;)Z
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/g4;->C(Landroidx/media3/exoplayer/source/s0$b;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 11
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 13
    invoke-virtual {p1, v0, v2}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 16
    move-result-object v0

    .line 17
    iget v0, v0, Landroidx/media3/common/o4$b;->c:I

    .line 19
    iget-object p2, p2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 21
    invoke-virtual {p1, p2}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 24
    move-result p2

    .line 25
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 27
    const-wide/16 v3, 0x0

    .line 29
    invoke-virtual {p1, v0, v2, v3, v4}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 32
    move-result-object p1

    .line 33
    iget p1, p1, Landroidx/media3/common/o4$d;->o:I

    .line 35
    if-ne p1, p2, :cond_1

    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_1
    return v1
.end method

.method private static H(Landroidx/media3/common/o4$b;)Z
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 3
    iget v0, v0, Landroidx/media3/common/b;->b:I

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_5

    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne v0, v2, :cond_0

    .line 11
    invoke-virtual {p0, v1}, Landroidx/media3/common/o4$b;->u(I)Z

    .line 14
    move-result v3

    .line 15
    if-nez v3, :cond_5

    .line 17
    :cond_0
    iget-object v3, p0, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 19
    iget v3, v3, Landroidx/media3/common/b;->e:I

    .line 21
    invoke-virtual {p0, v3}, Landroidx/media3/common/o4$b;->v(I)Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_5

    .line 27
    const-wide/16 v3, 0x0

    .line 29
    invoke-virtual {p0, v3, v4}, Landroidx/media3/common/o4$b;->g(J)I

    .line 32
    move-result v5

    .line 33
    const/4 v6, -0x1

    .line 34
    if-eq v5, v6, :cond_1

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    iget-wide v5, p0, Landroidx/media3/common/o4$b;->d:J

    .line 39
    cmp-long v5, v5, v3

    .line 41
    if-nez v5, :cond_2

    .line 43
    return v2

    .line 44
    :cond_2
    add-int/lit8 v5, v0, -0x1

    .line 46
    invoke-virtual {p0, v5}, Landroidx/media3/common/o4$b;->u(I)Z

    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_3

    .line 52
    const/4 v5, 0x2

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    move v5, v2

    .line 55
    :goto_0
    sub-int/2addr v0, v5

    .line 56
    move v5, v1

    .line 57
    :goto_1
    if-gt v5, v0, :cond_4

    .line 59
    invoke-virtual {p0, v5}, Landroidx/media3/common/o4$b;->l(I)J

    .line 62
    move-result-wide v6

    .line 63
    add-long/2addr v3, v6

    .line 64
    add-int/lit8 v5, v5, 0x1

    .line 66
    goto :goto_1

    .line 67
    :cond_4
    iget-wide v5, p0, Landroidx/media3/common/o4$b;->d:J

    .line 69
    cmp-long p0, v5, v3

    .line 71
    if-gtz p0, :cond_5

    .line 73
    return v2

    .line 74
    :cond_5
    :goto_2
    return v1
.end method

.method private J()V
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/k6;->s()Lcom/google/common/collect/k6$a;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 7
    :goto_0
    if-eqz v1, :cond_0

    .line 9
    iget-object v2, v1, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 11
    iget-object v2, v2, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 13
    invoke-virtual {v0, v2}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 16
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 19
    move-result-object v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 23
    if-nez v1, :cond_1

    .line 25
    const/4 v1, 0x0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    iget-object v1, v1, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 29
    iget-object v1, v1, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 31
    :goto_1
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->d:Landroidx/media3/common/util/x;

    .line 33
    new-instance v3, Landroidx/media3/exoplayer/f4;

    .line 35
    invoke-direct {v3, p0, v0, v1}, Landroidx/media3/exoplayer/f4;-><init>(Landroidx/media3/exoplayer/g4;Lcom/google/common/collect/k6$a;Landroidx/media3/exoplayer/source/s0$b;)V

    .line 38
    invoke-interface {v2, v3}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 41
    return-void
.end method

.method private L(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/d4;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/exoplayer/d4;

    .line 18
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d4;->x()V

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 26
    const/4 p1, 0x0

    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/g4;->n:Landroidx/media3/exoplayer/d4;

    .line 29
    invoke-virtual {p0}, Landroidx/media3/exoplayer/g4;->I()V

    .line 32
    return-void
.end method

.method private O(Landroidx/media3/exoplayer/e4;)Landroidx/media3/exoplayer/d4;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/exoplayer/d4;

    .line 18
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/d4;->d(Landroidx/media3/exoplayer/e4;)Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 24
    iget-object p1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 26
    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroidx/media3/exoplayer/d4;

    .line 32
    return-object p1

    .line 33
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    return-object p1
.end method

.method private static Q(Landroidx/media3/common/o4;Ljava/lang/Object;JJLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1, p7}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 4
    iget v0, p7, Landroidx/media3/common/o4$b;->c:I

    .line 6
    invoke-virtual {p0, v0, p6}, Landroidx/media3/common/o4;->w(ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;

    .line 9
    invoke-virtual {p0, p1}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 12
    move-result v0

    .line 13
    :goto_0
    invoke-static {p7}, Landroidx/media3/exoplayer/g4;->H(Landroidx/media3/common/o4$b;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    iget v1, p6, Landroidx/media3/common/o4$d;->o:I

    .line 21
    if-gt v0, v1, :cond_0

    .line 23
    const/4 p1, 0x1

    .line 24
    invoke-virtual {p0, v0, p7, p1}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 27
    iget-object p1, p7, Landroidx/media3/common/o4$b;->b:Ljava/lang/Object;

    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    add-int/lit8 v0, v0, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {p0, p1, p7}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 38
    move-wide v0, p2

    .line 39
    invoke-virtual {p7, v0, v1}, Landroidx/media3/common/o4$b;->g(J)I

    .line 42
    move-result p2

    .line 43
    const/4 p0, -0x1

    .line 44
    if-ne p2, p0, :cond_1

    .line 46
    invoke-virtual {p7, v0, v1}, Landroidx/media3/common/o4$b;->f(J)I

    .line 49
    move-result p0

    .line 50
    new-instance p2, Landroidx/media3/exoplayer/source/s0$b;

    .line 52
    invoke-direct {p2, p1, p4, p5, p0}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;JI)V

    .line 55
    return-object p2

    .line 56
    :cond_1
    invoke-virtual {p7, p2}, Landroidx/media3/common/o4$b;->o(I)I

    .line 59
    move-result p3

    .line 60
    new-instance p0, Landroidx/media3/exoplayer/source/s0$b;

    .line 62
    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;IIJ)V

    .line 65
    return-object p0
.end method

.method private S(Landroidx/media3/common/o4;Ljava/lang/Object;)J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 3
    invoke-virtual {p1, p2, v0}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroidx/media3/common/o4$b;->c:I

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->p:Ljava/lang/Object;

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, -0x1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {p1, v1}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 18
    move-result v1

    .line 19
    if-eq v1, v3, :cond_0

    .line 21
    iget-object v4, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 23
    invoke-virtual {p1, v1, v4, v2}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 26
    move-result-object v1

    .line 27
    iget v1, v1, Landroidx/media3/common/o4$b;->c:I

    .line 29
    if-ne v1, v0, :cond_0

    .line 31
    iget-wide p1, p0, Landroidx/media3/exoplayer/g4;->q:J

    .line 33
    return-wide p1

    .line 34
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 36
    :goto_0
    if-eqz v1, :cond_2

    .line 38
    iget-object v4, v1, Landroidx/media3/exoplayer/d4;->b:Ljava/lang/Object;

    .line 40
    invoke-virtual {v4, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_1

    .line 46
    iget-object p1, v1, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 48
    iget-object p1, p1, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 50
    iget-wide p1, p1, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 52
    return-wide p1

    .line 53
    :cond_1
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 56
    move-result-object v1

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 60
    :goto_1
    if-eqz v1, :cond_4

    .line 62
    iget-object v4, v1, Landroidx/media3/exoplayer/d4;->b:Ljava/lang/Object;

    .line 64
    invoke-virtual {p1, v4}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 67
    move-result v4

    .line 68
    if-eq v4, v3, :cond_3

    .line 70
    iget-object v5, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 72
    invoke-virtual {p1, v4, v5, v2}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 75
    move-result-object v4

    .line 76
    iget v4, v4, Landroidx/media3/common/o4$b;->c:I

    .line 78
    if-ne v4, v0, :cond_3

    .line 80
    iget-object p1, v1, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 82
    iget-object p1, p1, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 84
    iget-wide p1, p1, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 86
    return-wide p1

    .line 87
    :cond_3
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 90
    move-result-object v1

    .line 91
    goto :goto_1

    .line 92
    :cond_4
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/g4;->T(Ljava/lang/Object;)J

    .line 95
    move-result-wide v0

    .line 96
    const-wide/16 v2, -0x1

    .line 98
    cmp-long p1, v0, v2

    .line 100
    if-eqz p1, :cond_5

    .line 102
    return-wide v0

    .line 103
    :cond_5
    iget-wide v0, p0, Landroidx/media3/exoplayer/g4;->f:J

    .line 105
    const-wide/16 v2, 0x1

    .line 107
    add-long/2addr v2, v0

    .line 108
    iput-wide v2, p0, Landroidx/media3/exoplayer/g4;->f:J

    .line 110
    iget-object p1, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 112
    if-nez p1, :cond_6

    .line 114
    iput-object p2, p0, Landroidx/media3/exoplayer/g4;->p:Ljava/lang/Object;

    .line 116
    iput-wide v0, p0, Landroidx/media3/exoplayer/g4;->q:J

    .line 118
    :cond_6
    return-wide v0
.end method

.method private T(Ljava/lang/Object;)J
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/exoplayer/d4;

    .line 18
    iget-object v2, v1, Landroidx/media3/exoplayer/d4;->b:Ljava/lang/Object;

    .line 20
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    iget-object p1, v1, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 28
    iget-object p1, p1, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 30
    iget-wide v0, p1, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 32
    return-wide v0

    .line 33
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const-wide/16 v0, -0x1

    .line 38
    return-wide v0
.end method

.method private static V(Landroidx/media3/common/o4;IJLandroidx/media3/common/o4$d;)Z
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long p2, p2, v0

    .line 8
    const/4 p3, 0x0

    .line 9
    if-eqz p2, :cond_0

    .line 11
    return p3

    .line 12
    :cond_0
    invoke-virtual {p0, p1, p4}, Landroidx/media3/common/o4;->w(ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;

    .line 15
    iget-boolean p0, p4, Landroidx/media3/common/o4$d;->i:Z

    .line 17
    if-eqz p0, :cond_1

    .line 19
    iget-boolean p0, p4, Landroidx/media3/common/o4$d;->k:Z

    .line 21
    if-nez p0, :cond_1

    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    return p3
.end method

.method private W(Landroidx/media3/common/o4;)I
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    iget-object v1, v0, Landroidx/media3/exoplayer/d4;->b:Ljava/lang/Object;

    .line 9
    invoke-virtual {p1, v1}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 12
    move-result v1

    .line 13
    move v2, v1

    .line 14
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 16
    iget-object v4, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 18
    iget v5, p0, Landroidx/media3/exoplayer/g4;->g:I

    .line 20
    iget-boolean v6, p0, Landroidx/media3/exoplayer/g4;->h:Z

    .line 22
    move-object v1, p1

    .line 23
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/common/o4;->k(ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;IZ)I

    .line 26
    move-result v2

    .line 27
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_1

    .line 36
    iget-object p1, v0, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 38
    iget-boolean p1, p1, Landroidx/media3/exoplayer/e4;->i:Z

    .line 40
    if-nez p1, :cond_1

    .line 42
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 45
    move-result-object v0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 50
    move-result-object p1

    .line 51
    const/4 v3, -0x1

    .line 52
    if-eq v2, v3, :cond_4

    .line 54
    if-nez p1, :cond_2

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    iget-object v3, p1, Landroidx/media3/exoplayer/d4;->b:Ljava/lang/Object;

    .line 59
    invoke-virtual {v1, v3}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 62
    move-result v3

    .line 63
    if-eq v3, v2, :cond_3

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    move-object v0, p1

    .line 67
    move-object p1, v1

    .line 68
    goto :goto_0

    .line 69
    :cond_4
    :goto_2
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/g4;->N(Landroidx/media3/exoplayer/d4;)I

    .line 72
    move-result p1

    .line 73
    iget-object v2, v0, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 75
    invoke-virtual {p0, v1, v2}, Landroidx/media3/exoplayer/g4;->z(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/e4;)Landroidx/media3/exoplayer/e4;

    .line 78
    move-result-object v1

    .line 79
    iput-object v1, v0, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 81
    return p1
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/g4;Lcom/google/common/collect/k6$a;Landroidx/media3/exoplayer/source/s0$b;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/g4;->c:Landroidx/media3/exoplayer/analytics/a;

    .line 3
    invoke-virtual {p1}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1, p2}, Landroidx/media3/exoplayer/analytics/a;->E(Ljava/util/List;Landroidx/media3/exoplayer/source/s0$b;)V

    .line 10
    return-void
.end method

.method static e(JJ)Z
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p0, v0

    .line 8
    if-eqz v0, :cond_1

    .line 10
    cmp-long p0, p0, p2

    .line 12
    if-nez p0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method private f(Landroidx/media3/exoplayer/e4;Landroidx/media3/exoplayer/e4;)Z
    .locals 11

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    iget-object v1, p2, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/s0$b;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 12
    return v1

    .line 13
    :cond_0
    iget-wide v2, p1, Landroidx/media3/exoplayer/e4;->b:J

    .line 15
    iget-wide v4, p2, Landroidx/media3/exoplayer/e4;->b:J

    .line 17
    cmp-long v0, v2, v4

    .line 19
    const/4 v6, 0x1

    .line 20
    if-nez v0, :cond_1

    .line 22
    return v6

    .line 23
    :cond_1
    iget-wide v7, p1, Landroidx/media3/exoplayer/e4;->c:J

    .line 25
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    cmp-long p1, v7, v9

    .line 32
    if-eqz p1, :cond_3

    .line 34
    iget-wide p1, p2, Landroidx/media3/exoplayer/e4;->c:J

    .line 36
    cmp-long v0, p1, v9

    .line 38
    if-nez v0, :cond_2

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    sub-long/2addr v2, v7

    .line 42
    sub-long/2addr v4, p1

    .line 43
    sub-long/2addr v4, v2

    .line 44
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    .line 47
    move-result-wide p1

    .line 48
    const-wide/32 v2, 0x4c4b40

    .line 51
    cmp-long p1, p1, v2

    .line 53
    if-gez p1, :cond_3

    .line 55
    return v6

    .line 56
    :cond_3
    :goto_0
    return v1
.end method

.method private i(Landroidx/media3/common/o4;Ljava/lang/Object;J)Landroid/util/Pair;
    .locals 10
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/o4;",
            "Ljava/lang/Object;",
            "J)",
            "Landroid/util/Pair<",
            "Ljava/lang/Object;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 3
    invoke-virtual {p1, p2, v0}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 6
    move-result-object p2

    .line 7
    iget p2, p2, Landroidx/media3/common/o4$b;->c:I

    .line 9
    iget v0, p0, Landroidx/media3/exoplayer/g4;->g:I

    .line 11
    iget-boolean v1, p0, Landroidx/media3/exoplayer/g4;->h:Z

    .line 13
    invoke-virtual {p1, p2, v0, v1}, Landroidx/media3/common/o4;->l(IIZ)I

    .line 16
    move-result v5

    .line 17
    const/4 p2, -0x1

    .line 18
    if-eq v5, p2, :cond_0

    .line 20
    iget-object v3, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 22
    iget-object v4, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 24
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    move-object v2, p1

    .line 30
    move-wide v8, p3

    .line 31
    invoke-virtual/range {v2 .. v9}, Landroidx/media3/common/o4;->t(Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;IJJ)Landroid/util/Pair;

    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_0
    const/4 p1, 0x0

    .line 37
    return-object p1
.end method

.method private j(Landroidx/media3/exoplayer/c5;)Landroidx/media3/exoplayer/e4;
    .locals 9
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v1, p1, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 3
    iget-object v2, p1, Landroidx/media3/exoplayer/c5;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    iget-wide v3, p1, Landroidx/media3/exoplayer/c5;->c:J

    .line 7
    iget-wide v5, p1, Landroidx/media3/exoplayer/c5;->s:J

    .line 9
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    move-object v0, p0

    .line 15
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/g4;->o(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJJ)Landroidx/media3/exoplayer/e4;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method private k(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/d4;J)Landroidx/media3/exoplayer/e4;
    .locals 18
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v9, p2

    .line 7
    iget-object v10, v9, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 9
    iget-object v2, v10, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 11
    iget-object v2, v2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 13
    invoke-virtual {v1, v2}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 16
    move-result v2

    .line 17
    iget-object v3, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 19
    iget-object v4, v0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 21
    iget v5, v0, Landroidx/media3/exoplayer/g4;->g:I

    .line 23
    iget-boolean v6, v0, Landroidx/media3/exoplayer/g4;->h:Z

    .line 25
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/common/o4;->k(ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;IZ)I

    .line 28
    move-result v2

    .line 29
    const/4 v3, -0x1

    .line 30
    const/4 v11, 0x0

    .line 31
    if-ne v2, v3, :cond_0

    .line 33
    return-object v11

    .line 34
    :cond_0
    iget-object v3, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 36
    const/4 v4, 0x1

    .line 37
    invoke-virtual {v1, v2, v3, v4}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 40
    move-result-object v3

    .line 41
    iget v4, v3, Landroidx/media3/common/o4$b;->c:I

    .line 43
    iget-object v3, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 45
    iget-object v3, v3, Landroidx/media3/common/o4$b;->b:Ljava/lang/Object;

    .line 47
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    iget-object v5, v10, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 52
    iget-wide v5, v5, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 54
    iget-object v7, v0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 56
    const-wide/16 v12, 0x0

    .line 58
    invoke-virtual {v1, v4, v7, v12, v13}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 61
    move-result-object v7

    .line 62
    iget v7, v7, Landroidx/media3/common/o4$d;->n:I

    .line 64
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 69
    if-ne v7, v2, :cond_5

    .line 71
    iget-object v2, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 73
    iget v3, v2, Landroidx/media3/common/o4$b;->c:I

    .line 75
    iget-wide v5, v2, Landroidx/media3/common/o4$b;->d:J

    .line 77
    iget-object v2, v0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 79
    invoke-static {v1, v3, v5, v6, v2}, Landroidx/media3/exoplayer/g4;->V(Landroidx/media3/common/o4;IJLandroidx/media3/common/o4$d;)Z

    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_1

    .line 85
    move-wide/from16 v2, p3

    .line 87
    invoke-static {v12, v13, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 90
    move-result-wide v2

    .line 91
    move-wide v7, v2

    .line 92
    goto :goto_0

    .line 93
    :cond_1
    move-wide v7, v14

    .line 94
    :goto_0
    iget-object v2, v0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 96
    iget-object v3, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 98
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 103
    invoke-virtual/range {v1 .. v8}, Landroidx/media3/common/o4;->t(Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;IJJ)Landroid/util/Pair;

    .line 106
    move-result-object v2

    .line 107
    if-nez v2, :cond_2

    .line 109
    return-object v11

    .line 110
    :cond_2
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 112
    iget-object v1, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 114
    check-cast v1, Ljava/lang/Long;

    .line 116
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 119
    move-result-wide v12

    .line 120
    invoke-virtual {v9}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 123
    move-result-object v1

    .line 124
    if-eqz v1, :cond_3

    .line 126
    iget-object v2, v1, Landroidx/media3/exoplayer/d4;->b:Ljava/lang/Object;

    .line 128
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 131
    move-result v2

    .line 132
    if-eqz v2, :cond_3

    .line 134
    iget-object v1, v1, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 136
    iget-object v1, v1, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 138
    iget-wide v5, v1, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 140
    :goto_1
    move-object v2, v3

    .line 141
    move-wide v3, v12

    .line 142
    move-wide/from16 v16, v14

    .line 144
    move-wide v11, v7

    .line 145
    goto :goto_2

    .line 146
    :cond_3
    invoke-direct {v0, v3}, Landroidx/media3/exoplayer/g4;->T(Ljava/lang/Object;)J

    .line 149
    move-result-wide v1

    .line 150
    const-wide/16 v4, -0x1

    .line 152
    cmp-long v4, v1, v4

    .line 154
    if-nez v4, :cond_4

    .line 156
    iget-wide v1, v0, Landroidx/media3/exoplayer/g4;->f:J

    .line 158
    const-wide/16 v4, 0x1

    .line 160
    add-long/2addr v4, v1

    .line 161
    iput-wide v4, v0, Landroidx/media3/exoplayer/g4;->f:J

    .line 163
    :cond_4
    move-wide v5, v1

    .line 164
    goto :goto_1

    .line 165
    :cond_5
    move-object v2, v3

    .line 166
    move-wide v3, v12

    .line 167
    move-wide/from16 v16, v3

    .line 169
    move-wide v11, v14

    .line 170
    :goto_2
    iget-object v7, v0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 172
    iget-object v8, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 174
    move-object/from16 v1, p1

    .line 176
    invoke-static/range {v1 .. v8}, Landroidx/media3/exoplayer/g4;->Q(Landroidx/media3/common/o4;Ljava/lang/Object;JJLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)Landroidx/media3/exoplayer/source/s0$b;

    .line 179
    move-result-object v2

    .line 180
    cmp-long v5, v16, v14

    .line 182
    if-eqz v5, :cond_7

    .line 184
    iget-wide v5, v10, Landroidx/media3/exoplayer/e4;->d:J

    .line 186
    cmp-long v5, v5, v14

    .line 188
    if-eqz v5, :cond_7

    .line 190
    iget-object v5, v10, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 192
    iget-object v5, v5, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 194
    invoke-direct {v0, v5, v1}, Landroidx/media3/exoplayer/g4;->A(Ljava/lang/Object;Landroidx/media3/common/o4;)Z

    .line 197
    move-result v5

    .line 198
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 201
    move-result v6

    .line 202
    if-eqz v6, :cond_6

    .line 204
    if-eqz v5, :cond_6

    .line 206
    iget-wide v5, v10, Landroidx/media3/exoplayer/e4;->d:J

    .line 208
    move-wide v7, v5

    .line 209
    move-wide v5, v3

    .line 210
    move-wide v3, v7

    .line 211
    move-wide v7, v11

    .line 212
    goto :goto_3

    .line 213
    :cond_6
    if-eqz v5, :cond_7

    .line 215
    iget-wide v3, v10, Landroidx/media3/exoplayer/e4;->d:J

    .line 217
    :cond_7
    move-wide v5, v3

    .line 218
    move-wide v7, v11

    .line 219
    move-wide/from16 v3, v16

    .line 221
    :goto_3
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/g4;->o(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJJ)Landroidx/media3/exoplayer/e4;

    .line 224
    move-result-object v1

    .line 225
    return-object v1
.end method

.method private l(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/d4;J)Landroidx/media3/exoplayer/e4;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p2, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 3
    invoke-virtual {p2}, Landroidx/media3/exoplayer/d4;->m()J

    .line 6
    move-result-wide v1

    .line 7
    iget-wide v3, v0, Landroidx/media3/exoplayer/e4;->f:J

    .line 9
    add-long/2addr v1, v3

    .line 10
    sub-long/2addr v1, p3

    .line 11
    iget-boolean p3, v0, Landroidx/media3/exoplayer/e4;->i:Z

    .line 13
    if-eqz p3, :cond_0

    .line 15
    invoke-direct {p0, p1, p2, v1, v2}, Landroidx/media3/exoplayer/g4;->k(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/d4;J)Landroidx/media3/exoplayer/e4;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    invoke-direct {p0, p1, p2, v1, v2}, Landroidx/media3/exoplayer/g4;->m(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/d4;J)Landroidx/media3/exoplayer/e4;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method private m(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/d4;J)Landroidx/media3/exoplayer/e4;
    .locals 15
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p1

    .line 3
    move-object/from16 v0, p2

    .line 5
    iget-object v8, v0, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 7
    iget-object v9, v8, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    iget-object v2, v9, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 11
    iget-object v3, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 13
    invoke-virtual {v1, v2, v3}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 16
    iget-boolean v11, v8, Landroidx/media3/exoplayer/e4;->h:Z

    .line 18
    invoke-virtual {v9}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 21
    move-result v2

    .line 22
    const/4 v3, -0x1

    .line 23
    if-eqz v2, :cond_5

    .line 25
    iget v0, v9, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 27
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 29
    invoke-virtual {v2, v0}, Landroidx/media3/common/o4$b;->c(I)I

    .line 32
    move-result v2

    .line 33
    const/4 v10, 0x0

    .line 34
    if-ne v2, v3, :cond_0

    .line 36
    return-object v10

    .line 37
    :cond_0
    iget-object v3, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 39
    iget v4, v9, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 41
    invoke-virtual {v3, v0, v4}, Landroidx/media3/common/o4$b;->p(II)I

    .line 44
    move-result v4

    .line 45
    if-ge v4, v2, :cond_1

    .line 47
    iget-object v2, v9, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 49
    iget-wide v5, v8, Landroidx/media3/exoplayer/e4;->d:J

    .line 51
    iget-wide v7, v9, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 53
    move v3, v0

    .line 54
    move v9, v11

    .line 55
    move-object v0, p0

    .line 56
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/g4;->p(Landroidx/media3/common/o4;Ljava/lang/Object;IIJJZ)Landroidx/media3/exoplayer/e4;

    .line 59
    move-result-object v1

    .line 60
    return-object v1

    .line 61
    :cond_1
    move v12, v11

    .line 62
    iget-wide v2, v8, Landroidx/media3/exoplayer/e4;->d:J

    .line 64
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 69
    cmp-long v0, v2, v4

    .line 71
    if-nez v0, :cond_4

    .line 73
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 75
    iget v2, v0, Landroidx/media3/common/o4$b;->c:I

    .line 77
    iget-wide v6, v0, Landroidx/media3/common/o4$b;->d:J

    .line 79
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 81
    invoke-static {v1, v2, v6, v7, v0}, Landroidx/media3/exoplayer/g4;->V(Landroidx/media3/common/o4;IJLandroidx/media3/common/o4$d;)Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_2

    .line 87
    const-wide/16 v2, 0x0

    .line 89
    move-wide/from16 v4, p3

    .line 91
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 94
    move-result-wide v4

    .line 95
    :cond_2
    move-wide v6, v4

    .line 96
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 98
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 100
    iget v3, v2, Landroidx/media3/common/o4$b;->c:I

    .line 102
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 107
    move-object/from16 v0, p1

    .line 109
    invoke-virtual/range {v0 .. v7}, Landroidx/media3/common/o4;->t(Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;IJJ)Landroid/util/Pair;

    .line 112
    move-result-object v1

    .line 113
    if-nez v1, :cond_3

    .line 115
    return-object v10

    .line 116
    :cond_3
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 118
    check-cast v1, Ljava/lang/Long;

    .line 120
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 123
    move-result-wide v2

    .line 124
    move-wide v5, v6

    .line 125
    goto :goto_0

    .line 126
    :cond_4
    move-object v0, v1

    .line 127
    move-wide v5, v4

    .line 128
    :goto_0
    iget-object v1, v9, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 130
    iget v4, v9, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 132
    invoke-direct {p0, v0, v1, v4}, Landroidx/media3/exoplayer/g4;->s(Landroidx/media3/common/o4;Ljava/lang/Object;I)J

    .line 135
    move-result-wide v13

    .line 136
    iget-object v1, v9, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 138
    invoke-static {v13, v14, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 141
    move-result-wide v3

    .line 142
    iget-wide v7, v8, Landroidx/media3/exoplayer/e4;->d:J

    .line 144
    iget-wide v9, v9, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 146
    move-object v2, v1

    .line 147
    move v11, v12

    .line 148
    move-object v1, v0

    .line 149
    move-object v0, p0

    .line 150
    invoke-direct/range {v0 .. v11}, Landroidx/media3/exoplayer/g4;->q(Landroidx/media3/common/o4;Ljava/lang/Object;JJJJZ)Landroidx/media3/exoplayer/e4;

    .line 153
    move-result-object v1

    .line 154
    return-object v1

    .line 155
    :cond_5
    move-wide/from16 v4, p3

    .line 157
    move v12, v11

    .line 158
    iget v1, v9, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 160
    if-eq v1, v3, :cond_6

    .line 162
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 164
    invoke-virtual {v2, v1}, Landroidx/media3/common/o4$b;->u(I)Z

    .line 167
    move-result v1

    .line 168
    if-eqz v1, :cond_6

    .line 170
    invoke-direct/range {p0 .. p4}, Landroidx/media3/exoplayer/g4;->k(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/d4;J)Landroidx/media3/exoplayer/e4;

    .line 173
    move-result-object v0

    .line 174
    return-object v0

    .line 175
    :cond_6
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 177
    iget v1, v9, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 179
    invoke-virtual {v0, v1}, Landroidx/media3/common/o4$b;->o(I)I

    .line 182
    move-result v4

    .line 183
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 185
    iget v1, v9, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 187
    invoke-virtual {v0, v1}, Landroidx/media3/common/o4$b;->v(I)Z

    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_7

    .line 193
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 195
    iget v1, v9, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 197
    invoke-virtual {v0, v1, v4}, Landroidx/media3/common/o4$b;->j(II)I

    .line 200
    move-result v0

    .line 201
    const/4 v1, 0x3

    .line 202
    if-ne v0, v1, :cond_7

    .line 204
    const/4 v0, 0x1

    .line 205
    goto :goto_1

    .line 206
    :cond_7
    const/4 v0, 0x0

    .line 207
    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 209
    iget v2, v9, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 211
    invoke-virtual {v1, v2}, Landroidx/media3/common/o4$b;->c(I)I

    .line 214
    move-result v1

    .line 215
    if-eq v4, v1, :cond_8

    .line 217
    if-eqz v0, :cond_9

    .line 219
    :cond_8
    move-object/from16 v1, p1

    .line 221
    goto :goto_2

    .line 222
    :cond_9
    iget-object v2, v9, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 224
    iget v3, v9, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 226
    iget-wide v5, v8, Landroidx/media3/exoplayer/e4;->f:J

    .line 228
    iget-wide v7, v9, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 230
    move-object v0, p0

    .line 231
    move-object/from16 v1, p1

    .line 233
    move v9, v12

    .line 234
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/g4;->p(Landroidx/media3/common/o4;Ljava/lang/Object;IIJJZ)Landroidx/media3/exoplayer/e4;

    .line 237
    move-result-object v1

    .line 238
    return-object v1

    .line 239
    :goto_2
    iget-object v2, v9, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 241
    iget v3, v9, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 243
    invoke-direct {p0, v1, v2, v3}, Landroidx/media3/exoplayer/g4;->s(Landroidx/media3/common/o4;Ljava/lang/Object;I)J

    .line 246
    move-result-wide v3

    .line 247
    iget-object v2, v9, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 249
    iget-wide v7, v8, Landroidx/media3/exoplayer/e4;->f:J

    .line 251
    iget-wide v9, v9, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 253
    const/4 v11, 0x0

    .line 254
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 259
    move-object v0, p0

    .line 260
    invoke-direct/range {v0 .. v11}, Landroidx/media3/exoplayer/g4;->q(Landroidx/media3/common/o4;Ljava/lang/Object;JJJJZ)Landroidx/media3/exoplayer/e4;

    .line 263
    move-result-object v1

    .line 264
    return-object v1
.end method

.method private o(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JJJ)Landroidx/media3/exoplayer/e4;
    .locals 12

    .prologue
    .line 1
    iget-object v1, p2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 3
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 5
    invoke-virtual {p1, v1, v2}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 8
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    iget-object v4, p2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 16
    iget v5, p2, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 18
    iget v6, p2, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 20
    iget-wide v9, p2, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 22
    const/4 v11, 0x0

    .line 23
    move-object v2, p0

    .line 24
    move-object v3, p1

    .line 25
    move-wide v7, p3

    .line 26
    invoke-direct/range {v2 .. v11}, Landroidx/media3/exoplayer/g4;->p(Landroidx/media3/common/o4;Ljava/lang/Object;IIJJZ)Landroidx/media3/exoplayer/e4;

    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    iget-object v2, p2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 33
    iget-wide v9, p2, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 35
    const/4 v11, 0x0

    .line 36
    move-object v0, p0

    .line 37
    move-object v1, p1

    .line 38
    move-wide v7, p3

    .line 39
    move-wide/from16 v3, p5

    .line 41
    move-wide/from16 v5, p7

    .line 43
    invoke-direct/range {v0 .. v11}, Landroidx/media3/exoplayer/g4;->q(Landroidx/media3/common/o4;Ljava/lang/Object;JJJJZ)Landroidx/media3/exoplayer/e4;

    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method private p(Landroidx/media3/common/o4;Ljava/lang/Object;IIJJZ)Landroidx/media3/exoplayer/e4;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    move-object/from16 v2, p2

    .line 7
    move/from16 v3, p3

    .line 9
    move/from16 v4, p4

    .line 11
    move-wide/from16 v5, p7

    .line 13
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;IIJ)V

    .line 16
    iget-object v2, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 18
    move-object/from16 v5, p1

    .line 20
    move-object/from16 v6, p2

    .line 22
    invoke-virtual {v5, v6, v2}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2, v3, v4}, Landroidx/media3/common/o4$b;->d(II)J

    .line 29
    move-result-wide v11

    .line 30
    iget-object v2, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 32
    invoke-virtual {v2, v3}, Landroidx/media3/common/o4$b;->o(I)I

    .line 35
    move-result v2

    .line 36
    const-wide/16 v5, 0x0

    .line 38
    if-ne v4, v2, :cond_0

    .line 40
    iget-object v2, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 42
    iget-object v2, v2, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 44
    iget-wide v7, v2, Landroidx/media3/common/b;->c:J

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move-wide v7, v5

    .line 48
    :goto_0
    iget-object v2, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 50
    invoke-virtual {v2, v3}, Landroidx/media3/common/o4$b;->v(I)Z

    .line 53
    move-result v14

    .line 54
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 59
    cmp-long v2, v11, v2

    .line 61
    if-eqz v2, :cond_1

    .line 63
    cmp-long v2, v7, v11

    .line 65
    if-ltz v2, :cond_1

    .line 67
    const-wide/16 v2, 0x1

    .line 69
    sub-long v2, v11, v2

    .line 71
    invoke-static {v5, v6, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 74
    move-result-wide v7

    .line 75
    :cond_1
    move-object v2, v1

    .line 76
    move-wide v3, v7

    .line 77
    new-instance v1, Landroidx/media3/exoplayer/e4;

    .line 79
    const/16 v16, 0x0

    .line 81
    const/16 v17, 0x0

    .line 83
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 88
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 93
    const/4 v15, 0x0

    .line 94
    move-wide/from16 v7, p5

    .line 96
    move/from16 v13, p9

    .line 98
    invoke-direct/range {v1 .. v17}, Landroidx/media3/exoplayer/e4;-><init>(Landroidx/media3/exoplayer/source/s0$b;JJJJJZZZZZ)V

    .line 101
    return-object v1
.end method

.method private q(Landroidx/media3/common/o4;Ljava/lang/Object;JJJJZ)Landroidx/media3/exoplayer/e4;
    .locals 27

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-wide/from16 v3, p3

    .line 9
    iget-object v5, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 11
    invoke-virtual {v1, v2, v5}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 14
    iget-object v5, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 16
    invoke-virtual {v5, v3, v4}, Landroidx/media3/common/o4$b;->f(J)I

    .line 19
    move-result v5

    .line 20
    const/4 v6, 0x1

    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v8, -0x1

    .line 23
    if-ne v5, v8, :cond_0

    .line 25
    iget-object v9, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 27
    iget-object v10, v9, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 29
    iget v11, v10, Landroidx/media3/common/b;->b:I

    .line 31
    if-lez v11, :cond_1

    .line 33
    iget v10, v10, Landroidx/media3/common/b;->e:I

    .line 35
    invoke-virtual {v9, v10}, Landroidx/media3/common/o4$b;->v(I)Z

    .line 38
    move-result v9

    .line 39
    if-eqz v9, :cond_1

    .line 41
    move v9, v6

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object v9, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 45
    invoke-virtual {v9, v5}, Landroidx/media3/common/o4$b;->v(I)Z

    .line 48
    move-result v9

    .line 49
    if-eqz v9, :cond_1

    .line 51
    iget-object v9, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 53
    invoke-virtual {v9, v5}, Landroidx/media3/common/o4$b;->h(I)J

    .line 56
    move-result-wide v9

    .line 57
    iget-object v11, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 59
    iget-wide v12, v11, Landroidx/media3/common/o4$b;->d:J

    .line 61
    cmp-long v9, v9, v12

    .line 63
    if-nez v9, :cond_1

    .line 65
    invoke-virtual {v11, v5}, Landroidx/media3/common/o4$b;->t(I)Z

    .line 68
    move-result v9

    .line 69
    if-eqz v9, :cond_1

    .line 71
    move v9, v6

    .line 72
    move v5, v8

    .line 73
    goto :goto_0

    .line 74
    :cond_1
    move v9, v7

    .line 75
    :goto_0
    new-instance v11, Landroidx/media3/exoplayer/source/s0$b;

    .line 77
    move-wide/from16 v12, p9

    .line 79
    invoke-direct {v11, v2, v12, v13, v5}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;JI)V

    .line 82
    invoke-direct {v0, v11}, Landroidx/media3/exoplayer/g4;->C(Landroidx/media3/exoplayer/source/s0$b;)Z

    .line 85
    move-result v2

    .line 86
    invoke-direct {v0, v1, v11}, Landroidx/media3/exoplayer/g4;->E(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;)Z

    .line 89
    move-result v25

    .line 90
    invoke-direct {v0, v1, v11, v2}, Landroidx/media3/exoplayer/g4;->D(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;Z)Z

    .line 93
    move-result v26

    .line 94
    if-eq v5, v8, :cond_2

    .line 96
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 98
    invoke-virtual {v1, v5}, Landroidx/media3/common/o4$b;->v(I)Z

    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_2

    .line 104
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 106
    invoke-virtual {v1, v5}, Landroidx/media3/common/o4$b;->u(I)Z

    .line 109
    move-result v1

    .line 110
    if-nez v1, :cond_2

    .line 112
    move/from16 v23, v6

    .line 114
    goto :goto_1

    .line 115
    :cond_2
    move/from16 v23, v7

    .line 117
    :goto_1
    if-eq v5, v8, :cond_3

    .line 119
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 121
    invoke-virtual {v1, v5}, Landroidx/media3/common/o4$b;->u(I)Z

    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_3

    .line 127
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 129
    invoke-virtual {v1, v5}, Landroidx/media3/common/o4$b;->v(I)Z

    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_3

    .line 135
    move v1, v6

    .line 136
    goto :goto_2

    .line 137
    :cond_3
    move v1, v7

    .line 138
    :goto_2
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 143
    if-eq v5, v8, :cond_4

    .line 145
    if-nez v1, :cond_4

    .line 147
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 149
    invoke-virtual {v1, v5}, Landroidx/media3/common/o4$b;->h(I)J

    .line 152
    move-result-wide v14

    .line 153
    :goto_3
    move-wide/from16 v18, v14

    .line 155
    goto :goto_4

    .line 156
    :cond_4
    if-eqz v9, :cond_5

    .line 158
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 160
    iget-wide v14, v1, Landroidx/media3/common/o4$b;->d:J

    .line 162
    goto :goto_3

    .line 163
    :cond_5
    move-wide/from16 v18, v12

    .line 165
    :goto_4
    cmp-long v1, v18, v12

    .line 167
    if-eqz v1, :cond_7

    .line 169
    const-wide/high16 v14, -0x8000000000000000L

    .line 171
    cmp-long v1, v18, v14

    .line 173
    if-nez v1, :cond_6

    .line 175
    goto :goto_5

    .line 176
    :cond_6
    move-wide/from16 v20, v18

    .line 178
    goto :goto_6

    .line 179
    :cond_7
    :goto_5
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 181
    iget-wide v14, v1, Landroidx/media3/common/o4$b;->d:J

    .line 183
    move-wide/from16 v20, v14

    .line 185
    :goto_6
    cmp-long v1, v20, v12

    .line 187
    if-eqz v1, :cond_a

    .line 189
    cmp-long v1, v3, v20

    .line 191
    if-ltz v1, :cond_a

    .line 193
    if-nez v26, :cond_9

    .line 195
    if-nez v9, :cond_8

    .line 197
    goto :goto_7

    .line 198
    :cond_8
    move v6, v7

    .line 199
    :cond_9
    :goto_7
    int-to-long v3, v6

    .line 200
    sub-long v3, v20, v3

    .line 202
    const-wide/16 v5, 0x0

    .line 204
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 207
    move-result-wide v3

    .line 208
    :cond_a
    move-wide v12, v3

    .line 209
    new-instance v10, Landroidx/media3/exoplayer/e4;

    .line 211
    move-wide/from16 v14, p5

    .line 213
    move-wide/from16 v16, p7

    .line 215
    move/from16 v22, p11

    .line 217
    move/from16 v24, v2

    .line 219
    invoke-direct/range {v10 .. v26}, Landroidx/media3/exoplayer/e4;-><init>(Landroidx/media3/exoplayer/source/s0$b;JJJJJZZZZZ)V

    .line 222
    return-object v10
.end method

.method private r(Landroidx/media3/common/o4;Ljava/lang/Object;JJ)Landroidx/media3/exoplayer/e4;
    .locals 12

    .prologue
    .line 1
    iget-object v6, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 3
    iget-object v7, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 5
    move-object v0, p1

    .line 6
    move-object v1, p2

    .line 7
    move-wide v2, p3

    .line 8
    move-wide/from16 v4, p5

    .line 10
    invoke-static/range {v0 .. v7}, Landroidx/media3/exoplayer/g4;->Q(Landroidx/media3/common/o4;Ljava/lang/Object;JJLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)Landroidx/media3/exoplayer/source/s0$b;

    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v2, p2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 22
    iget v3, p2, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 24
    iget v4, p2, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 26
    iget-wide v7, p2, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 28
    const/4 v9, 0x0

    .line 29
    move-object v0, p0

    .line 30
    move-object v1, p1

    .line 31
    move-wide v5, p3

    .line 32
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/g4;->p(Landroidx/media3/common/o4;Ljava/lang/Object;IIJJZ)Landroidx/media3/exoplayer/e4;

    .line 35
    move-result-object p1

    .line 36
    return-object p1

    .line 37
    :cond_0
    iget-object v2, p2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 39
    iget-wide v9, p2, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 41
    const/4 v11, 0x0

    .line 42
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 47
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    move-object v0, p0

    .line 53
    move-object v1, p1

    .line 54
    move-wide v3, p3

    .line 55
    invoke-direct/range {v0 .. v11}, Landroidx/media3/exoplayer/g4;->q(Landroidx/media3/common/o4;Ljava/lang/Object;JJJJZ)Landroidx/media3/exoplayer/e4;

    .line 58
    move-result-object p1

    .line 59
    return-object p1
.end method

.method private s(Landroidx/media3/common/o4;Ljava/lang/Object;I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 3
    invoke-virtual {p1, p2, v0}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 6
    iget-object p1, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 8
    invoke-virtual {p1, p3}, Landroidx/media3/common/o4$b;->h(I)J

    .line 11
    move-result-wide p1

    .line 12
    const-wide/high16 v0, -0x8000000000000000L

    .line 14
    cmp-long v0, p1, v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    iget-object p1, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 20
    iget-wide p1, p1, Landroidx/media3/common/o4$b;->d:J

    .line 22
    return-wide p1

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 25
    invoke-virtual {v0, p3}, Landroidx/media3/common/o4$b;->l(I)J

    .line 28
    move-result-wide v0

    .line 29
    add-long/2addr v0, p1

    .line 30
    return-wide v0
.end method


# virtual methods
.method public B(Landroidx/media3/common/o4;)V
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->i:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 3
    iget-wide v0, v0, Landroidx/media3/exoplayer/ExoPlayer$c;->a:J

    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    cmp-long v0, v0, v2

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 16
    if-nez v0, :cond_1

    .line 18
    :cond_0
    move-object v7, p0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 22
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 25
    iget-object v2, v0, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 27
    iget-object v2, v2, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 29
    iget-object v2, v2, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 31
    const-wide/16 v3, 0x0

    .line 33
    invoke-direct {p0, p1, v2, v3, v4}, Landroidx/media3/exoplayer/g4;->i(Landroidx/media3/common/o4;Ljava/lang/Object;J)Landroid/util/Pair;

    .line 36
    move-result-object v2

    .line 37
    if-eqz v2, :cond_4

    .line 39
    iget-object v5, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 41
    iget-object v6, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 43
    invoke-virtual {p1, v5, v6}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 46
    move-result-object v5

    .line 47
    iget v5, v5, Landroidx/media3/common/o4$b;->c:I

    .line 49
    iget-object v6, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 51
    invoke-virtual {p1, v5, v6, v3, v4}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, Landroidx/media3/common/o4$d;->j()Z

    .line 58
    move-result v3

    .line 59
    if-nez v3, :cond_4

    .line 61
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 63
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/g4;->T(Ljava/lang/Object;)J

    .line 66
    move-result-wide v3

    .line 67
    const-wide/16 v5, -0x1

    .line 69
    cmp-long v5, v3, v5

    .line 71
    if-nez v5, :cond_2

    .line 73
    iget-wide v3, p0, Landroidx/media3/exoplayer/g4;->f:J

    .line 75
    const-wide/16 v5, 0x1

    .line 77
    add-long/2addr v5, v3

    .line 78
    iput-wide v5, p0, Landroidx/media3/exoplayer/g4;->f:J

    .line 80
    :cond_2
    move-wide v12, v3

    .line 81
    iget-object v9, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 83
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 85
    check-cast v2, Ljava/lang/Long;

    .line 87
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 90
    move-result-wide v10

    .line 91
    move-object v7, p0

    .line 92
    move-object v8, p1

    .line 93
    invoke-direct/range {v7 .. v13}, Landroidx/media3/exoplayer/g4;->r(Landroidx/media3/common/o4;Ljava/lang/Object;JJ)Landroidx/media3/exoplayer/e4;

    .line 96
    move-result-object p1

    .line 97
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/g4;->O(Landroidx/media3/exoplayer/e4;)Landroidx/media3/exoplayer/d4;

    .line 100
    move-result-object v2

    .line 101
    if-nez v2, :cond_3

    .line 103
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->m()J

    .line 106
    move-result-wide v2

    .line 107
    iget-object v0, v0, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 109
    iget-wide v4, v0, Landroidx/media3/exoplayer/e4;->f:J

    .line 111
    add-long/2addr v2, v4

    .line 112
    iget-wide v4, p1, Landroidx/media3/exoplayer/e4;->b:J

    .line 114
    sub-long/2addr v2, v4

    .line 115
    iget-object v0, v7, Landroidx/media3/exoplayer/g4;->e:Landroidx/media3/exoplayer/d4$a;

    .line 117
    invoke-interface {v0, p1, v2, v3}, Landroidx/media3/exoplayer/d4$a;->a(Landroidx/media3/exoplayer/e4;J)Landroidx/media3/exoplayer/d4;

    .line 120
    move-result-object v2

    .line 121
    :cond_3
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    goto :goto_0

    .line 125
    :cond_4
    move-object v7, p0

    .line 126
    :goto_0
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/g4;->L(Ljava/util/List;)V

    .line 129
    return-void

    .line 130
    :goto_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/g4;->M()V

    .line 133
    return-void
.end method

.method public F(Landroidx/media3/exoplayer/source/r0;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Landroidx/media3/exoplayer/d4;->a:Landroidx/media3/exoplayer/source/r0;

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public G(Landroidx/media3/exoplayer/source/r0;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->n:Landroidx/media3/exoplayer/d4;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Landroidx/media3/exoplayer/d4;->a:Landroidx/media3/exoplayer/source/r0;

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public I()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->n:Landroidx/media3/exoplayer/d4;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->t()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->n:Landroidx/media3/exoplayer/d4;

    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 18
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 21
    move-result v1

    .line 22
    if-ge v0, v1, :cond_2

    .line 24
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 26
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroidx/media3/exoplayer/d4;

    .line 32
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d4;->t()Z

    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_1

    .line 38
    iput-object v1, p0, Landroidx/media3/exoplayer/g4;->n:Landroidx/media3/exoplayer/d4;

    .line 40
    return-void

    .line 41
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    :goto_1
    return-void
.end method

.method public K(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/d4;->w(J)V

    .line 8
    :cond_0
    return-void
.end method

.method public M()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/g4;->L(Ljava/util/List;)V

    .line 17
    :cond_0
    return-void
.end method

.method public N(Landroidx/media3/exoplayer/d4;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 6
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 16
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_3

    .line 22
    invoke-virtual {p1}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 31
    if-ne p1, v0, :cond_1

    .line 33
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 35
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 37
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 39
    const/4 v1, 0x3

    .line 40
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 42
    if-ne p1, v0, :cond_2

    .line 44
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 46
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 48
    or-int/lit8 v0, v1, 0x2

    .line 50
    move v1, v0

    .line 51
    :cond_2
    invoke-virtual {p1}, Landroidx/media3/exoplayer/d4;->x()V

    .line 54
    iget v0, p0, Landroidx/media3/exoplayer/g4;->o:I

    .line 56
    add-int/lit8 v0, v0, -0x1

    .line 58
    iput v0, p0, Landroidx/media3/exoplayer/g4;->o:I

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 63
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    const/4 v0, 0x0

    .line 67
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/d4;->A(Landroidx/media3/exoplayer/d4;)V

    .line 70
    invoke-direct {p0}, Landroidx/media3/exoplayer/g4;->J()V

    .line 73
    return v1
.end method

.method public P(Landroidx/media3/common/o4;Ljava/lang/Object;J)Landroidx/media3/exoplayer/source/s0$b;
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/g4;->S(Landroidx/media3/common/o4;Ljava/lang/Object;)J

    .line 4
    move-result-wide v4

    .line 5
    iget-object v6, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 7
    iget-object v7, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 9
    move-object v0, p1

    .line 10
    move-object v1, p2

    .line 11
    move-wide v2, p3

    .line 12
    invoke-static/range {v0 .. v7}, Landroidx/media3/exoplayer/g4;->Q(Landroidx/media3/common/o4;Ljava/lang/Object;JJLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)Landroidx/media3/exoplayer/source/s0$b;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public R(Landroidx/media3/common/o4;Ljava/lang/Object;J)Landroidx/media3/exoplayer/source/s0$b;
    .locals 10

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/g4;->S(Landroidx/media3/common/o4;Ljava/lang/Object;)J

    .line 4
    move-result-wide v4

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 7
    invoke-virtual {p1, p2, v0}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 12
    iget v0, v0, Landroidx/media3/common/o4$b;->c:I

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 16
    invoke-virtual {p1, v0, v1}, Landroidx/media3/common/o4;->w(ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;

    .line 19
    invoke-virtual {p1, p2}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x0

    .line 24
    move v2, v1

    .line 25
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 27
    iget v3, v3, Landroidx/media3/common/o4$d;->n:I

    .line 29
    if-lt v0, v3, :cond_2

    .line 31
    iget-object v3, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 33
    const/4 v6, 0x1

    .line 34
    invoke-virtual {p1, v0, v3, v6}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 37
    iget-object v3, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 39
    iget-object v7, v3, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 41
    iget v7, v7, Landroidx/media3/common/b;->b:I

    .line 43
    if-lez v7, :cond_0

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    move v6, v1

    .line 47
    :goto_1
    or-int/2addr v2, v6

    .line 48
    iget-wide v7, v3, Landroidx/media3/common/o4$b;->d:J

    .line 50
    invoke-virtual {v3, v7, v8}, Landroidx/media3/common/o4$b;->g(J)I

    .line 53
    move-result v3

    .line 54
    const/4 v7, -0x1

    .line 55
    if-eq v3, v7, :cond_1

    .line 57
    iget-object p2, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 59
    iget-object p2, p2, Landroidx/media3/common/o4$b;->b:Ljava/lang/Object;

    .line 61
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    :cond_1
    if-eqz v2, :cond_3

    .line 66
    if-eqz v6, :cond_2

    .line 68
    iget-object v3, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 70
    iget-wide v6, v3, Landroidx/media3/common/o4$b;->d:J

    .line 72
    const-wide/16 v8, 0x0

    .line 74
    cmp-long v3, v6, v8

    .line 76
    if-eqz v3, :cond_3

    .line 78
    :cond_2
    move-object v1, p2

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    add-int/lit8 v0, v0, -0x1

    .line 82
    goto :goto_0

    .line 83
    :goto_2
    iget-object v6, p0, Landroidx/media3/exoplayer/g4;->b:Landroidx/media3/common/o4$d;

    .line 85
    iget-object v7, p0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 87
    move-object v0, p1

    .line 88
    move-wide v2, p3

    .line 89
    invoke-static/range {v0 .. v7}, Landroidx/media3/exoplayer/g4;->Q(Landroidx/media3/common/o4;Ljava/lang/Object;JJLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)Landroidx/media3/exoplayer/source/s0$b;

    .line 92
    move-result-object p1

    .line 93
    return-object p1
.end method

.method public U()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v1, v0, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 7
    iget-boolean v1, v1, Landroidx/media3/exoplayer/e4;->k:Z

    .line 9
    if-nez v1, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->s()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 19
    iget-object v0, v0, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 21
    iget-wide v0, v0, Landroidx/media3/exoplayer/e4;->f:J

    .line 23
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 28
    cmp-long v0, v0, v2

    .line 30
    if-eqz v0, :cond_0

    .line 32
    iget v0, p0, Landroidx/media3/exoplayer/g4;->o:I

    .line 34
    const/16 v1, 0x64

    .line 36
    if-ge v0, v1, :cond_0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, 0x0

    .line 40
    return v0

    .line 41
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 42
    return v0
.end method

.method public X(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/ExoPlayer$c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/media3/exoplayer/g4;->i:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/g4;->B(Landroidx/media3/common/o4;)V

    .line 6
    return-void
.end method

.method public Y(Landroidx/media3/common/o4;JJJ)I
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    if-eqz v2, :cond_f

    .line 10
    iget-object v5, v2, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 12
    if-nez v3, :cond_0

    .line 14
    invoke-virtual {v0, v1, v5}, Landroidx/media3/exoplayer/g4;->z(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/e4;)Landroidx/media3/exoplayer/e4;

    .line 17
    move-result-object v3

    .line 18
    move-wide/from16 v6, p2

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    move-wide/from16 v6, p2

    .line 23
    invoke-direct {v0, v1, v3, v6, v7}, Landroidx/media3/exoplayer/g4;->l(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/d4;J)Landroidx/media3/exoplayer/e4;

    .line 26
    move-result-object v8

    .line 27
    if-eqz v8, :cond_e

    .line 29
    invoke-direct {v0, v5, v8}, Landroidx/media3/exoplayer/g4;->f(Landroidx/media3/exoplayer/e4;Landroidx/media3/exoplayer/e4;)Z

    .line 32
    move-result v9

    .line 33
    if-nez v9, :cond_1

    .line 35
    goto/16 :goto_7

    .line 37
    :cond_1
    iget-wide v9, v5, Landroidx/media3/exoplayer/e4;->b:J

    .line 39
    iget-wide v11, v8, Landroidx/media3/exoplayer/e4;->b:J

    .line 41
    cmp-long v3, v9, v11

    .line 43
    if-eqz v3, :cond_2

    .line 45
    iget-wide v11, v5, Landroidx/media3/exoplayer/e4;->c:J

    .line 47
    invoke-virtual {v8, v9, v10, v11, v12}, Landroidx/media3/exoplayer/e4;->b(JJ)Landroidx/media3/exoplayer/e4;

    .line 50
    move-result-object v3

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    move-object v3, v8

    .line 53
    :goto_1
    iget-wide v8, v5, Landroidx/media3/exoplayer/e4;->d:J

    .line 55
    invoke-virtual {v3, v8, v9}, Landroidx/media3/exoplayer/e4;->a(J)Landroidx/media3/exoplayer/e4;

    .line 58
    move-result-object v8

    .line 59
    iput-object v8, v2, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 61
    iget-wide v8, v5, Landroidx/media3/exoplayer/e4;->f:J

    .line 63
    iget-wide v10, v3, Landroidx/media3/exoplayer/e4;->f:J

    .line 65
    cmp-long v8, v8, v10

    .line 67
    if-eqz v8, :cond_d

    .line 69
    invoke-virtual {v2}, Landroidx/media3/exoplayer/d4;->E()V

    .line 72
    iget-wide v6, v3, Landroidx/media3/exoplayer/e4;->f:J

    .line 74
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 79
    cmp-long v1, v6, v8

    .line 81
    if-nez v1, :cond_3

    .line 83
    const-wide v6, 0x7fffffffffffffffL

    .line 88
    goto :goto_2

    .line 89
    :cond_3
    invoke-virtual {v2, v6, v7}, Landroidx/media3/exoplayer/d4;->D(J)J

    .line 92
    move-result-wide v6

    .line 93
    :goto_2
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 95
    const/4 v10, 0x1

    .line 96
    const-wide/high16 v11, -0x8000000000000000L

    .line 98
    if-ne v2, v1, :cond_5

    .line 100
    iget-object v1, v2, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 102
    iget-boolean v1, v1, Landroidx/media3/exoplayer/e4;->h:Z

    .line 104
    if-nez v1, :cond_5

    .line 106
    cmp-long v1, p4, v11

    .line 108
    if-eqz v1, :cond_4

    .line 110
    cmp-long v1, p4, v6

    .line 112
    if-ltz v1, :cond_5

    .line 114
    :cond_4
    move v1, v10

    .line 115
    goto :goto_3

    .line 116
    :cond_5
    const/4 v1, 0x0

    .line 117
    :goto_3
    iget-object v13, v0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 119
    if-ne v2, v13, :cond_7

    .line 121
    cmp-long v13, p6, v11

    .line 123
    if-eqz v13, :cond_6

    .line 125
    cmp-long v6, p6, v6

    .line 127
    if-ltz v6, :cond_7

    .line 129
    :cond_6
    move v6, v10

    .line 130
    goto :goto_4

    .line 131
    :cond_7
    const/4 v6, 0x0

    .line 132
    :goto_4
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/g4;->N(Landroidx/media3/exoplayer/d4;)I

    .line 135
    move-result v2

    .line 136
    if-eqz v2, :cond_8

    .line 138
    return v2

    .line 139
    :cond_8
    iget-wide v13, v5, Landroidx/media3/exoplayer/e4;->f:J

    .line 141
    cmp-long v2, v13, v8

    .line 143
    const/4 v15, 0x0

    .line 144
    if-nez v2, :cond_9

    .line 146
    iget-wide v4, v5, Landroidx/media3/exoplayer/e4;->e:J

    .line 148
    cmp-long v2, v4, v11

    .line 150
    if-nez v2, :cond_9

    .line 152
    iget-wide v2, v3, Landroidx/media3/exoplayer/e4;->e:J

    .line 154
    cmp-long v4, v2, v8

    .line 156
    if-eqz v4, :cond_9

    .line 158
    cmp-long v2, v2, v11

    .line 160
    if-eqz v2, :cond_9

    .line 162
    move v2, v10

    .line 163
    goto :goto_5

    .line 164
    :cond_9
    move v2, v15

    .line 165
    :goto_5
    if-eqz v1, :cond_b

    .line 167
    cmp-long v1, v13, v8

    .line 169
    if-nez v1, :cond_a

    .line 171
    if-eqz v2, :cond_b

    .line 173
    :cond_a
    move v4, v10

    .line 174
    goto :goto_6

    .line 175
    :cond_b
    move v4, v15

    .line 176
    :goto_6
    if-eqz v6, :cond_c

    .line 178
    or-int/lit8 v1, v4, 0x2

    .line 180
    return v1

    .line 181
    :cond_c
    return v4

    .line 182
    :cond_d
    invoke-virtual {v2}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 185
    move-result-object v3

    .line 186
    move-object/from16 v16, v3

    .line 188
    move-object v3, v2

    .line 189
    move-object/from16 v2, v16

    .line 191
    goto/16 :goto_0

    .line 193
    :cond_e
    :goto_7
    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/g4;->N(Landroidx/media3/exoplayer/d4;)I

    .line 196
    move-result v1

    .line 197
    return v1

    .line 198
    :cond_f
    const/4 v15, 0x0

    .line 199
    return v15
.end method

.method public Z(Landroidx/media3/common/o4;I)I
    .locals 0

    .prologue
    .line 1
    iput p2, p0, Landroidx/media3/exoplayer/g4;->g:I

    .line 3
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/g4;->W(Landroidx/media3/common/o4;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public a0(Landroidx/media3/common/o4;Z)I
    .locals 0

    .prologue
    .line 1
    iput-boolean p2, p0, Landroidx/media3/exoplayer/g4;->h:Z

    .line 3
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/g4;->W(Landroidx/media3/common/o4;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b()Landroidx/media3/exoplayer/d4;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 9
    if-ne v0, v2, :cond_1

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 17
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 19
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 21
    if-ne v0, v2, :cond_2

    .line 23
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 29
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 31
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->x()V

    .line 34
    iget v0, p0, Landroidx/media3/exoplayer/g4;->o:I

    .line 36
    add-int/lit8 v0, v0, -0x1

    .line 38
    iput v0, p0, Landroidx/media3/exoplayer/g4;->o:I

    .line 40
    if-nez v0, :cond_3

    .line 42
    iput-object v1, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 44
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 46
    iget-object v1, v0, Landroidx/media3/exoplayer/d4;->b:Ljava/lang/Object;

    .line 48
    iput-object v1, p0, Landroidx/media3/exoplayer/g4;->p:Ljava/lang/Object;

    .line 50
    iget-object v0, v0, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 52
    iget-object v0, v0, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 54
    iget-wide v0, v0, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 56
    iput-wide v0, p0, Landroidx/media3/exoplayer/g4;->q:J

    .line 58
    :cond_3
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 60
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 66
    invoke-direct {p0}, Landroidx/media3/exoplayer/g4;->J()V

    .line 69
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 71
    return-object v0
.end method

.method public c()Landroidx/media3/exoplayer/d4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 12
    invoke-direct {p0}, Landroidx/media3/exoplayer/g4;->J()V

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    return-object v0
.end method

.method public d()Landroidx/media3/exoplayer/d4;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 27
    invoke-direct {p0}, Landroidx/media3/exoplayer/g4;->J()V

    .line 30
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    return-object v0
.end method

.method public g()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/g4;->o:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object v1, v0, Landroidx/media3/exoplayer/d4;->b:Ljava/lang/Object;

    .line 13
    iput-object v1, p0, Landroidx/media3/exoplayer/g4;->p:Ljava/lang/Object;

    .line 15
    iget-object v1, v0, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 17
    iget-object v1, v1, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    iget-wide v1, v1, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 21
    iput-wide v1, p0, Landroidx/media3/exoplayer/g4;->q:J

    .line 23
    :goto_0
    if-eqz v0, :cond_1

    .line 25
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->x()V

    .line 28
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->k()Landroidx/media3/exoplayer/d4;

    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 36
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 38
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 40
    iput-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 42
    const/4 v0, 0x0

    .line 43
    iput v0, p0, Landroidx/media3/exoplayer/g4;->o:I

    .line 45
    invoke-direct {p0}, Landroidx/media3/exoplayer/g4;->J()V

    .line 48
    return-void
.end method

.method public h(Landroidx/media3/exoplayer/e4;)Landroidx/media3/exoplayer/d4;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide v0, 0xe8d4a51000L

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/d4;->m()J

    .line 14
    move-result-wide v0

    .line 15
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 17
    iget-object v2, v2, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 19
    iget-wide v2, v2, Landroidx/media3/exoplayer/e4;->f:J

    .line 21
    add-long/2addr v0, v2

    .line 22
    iget-wide v2, p1, Landroidx/media3/exoplayer/e4;->b:J

    .line 24
    sub-long/2addr v0, v2

    .line 25
    :goto_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/g4;->O(Landroidx/media3/exoplayer/e4;)Landroidx/media3/exoplayer/d4;

    .line 28
    move-result-object v2

    .line 29
    if-nez v2, :cond_1

    .line 31
    iget-object v2, p0, Landroidx/media3/exoplayer/g4;->e:Landroidx/media3/exoplayer/d4$a;

    .line 33
    invoke-interface {v2, p1, v0, v1}, Landroidx/media3/exoplayer/d4$a;->a(Landroidx/media3/exoplayer/e4;J)Landroidx/media3/exoplayer/d4;

    .line 36
    move-result-object v2

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iput-object p1, v2, Landroidx/media3/exoplayer/d4;->h:Landroidx/media3/exoplayer/e4;

    .line 40
    invoke-virtual {v2, v0, v1}, Landroidx/media3/exoplayer/d4;->B(J)V

    .line 43
    :goto_1
    iget-object p1, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 45
    if-eqz p1, :cond_2

    .line 47
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/d4;->A(Landroidx/media3/exoplayer/d4;)V

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    iput-object v2, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 53
    iput-object v2, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 55
    iput-object v2, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 57
    :goto_2
    const/4 p1, 0x0

    .line 58
    iput-object p1, p0, Landroidx/media3/exoplayer/g4;->p:Ljava/lang/Object;

    .line 60
    iput-object v2, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 62
    iget p1, p0, Landroidx/media3/exoplayer/g4;->o:I

    .line 64
    add-int/lit8 p1, p1, 0x1

    .line 66
    iput p1, p0, Landroidx/media3/exoplayer/g4;->o:I

    .line 68
    invoke-direct {p0}, Landroidx/media3/exoplayer/g4;->J()V

    .line 71
    return-object v2
.end method

.method public n()Landroidx/media3/exoplayer/d4;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 3
    return-object v0
.end method

.method public t(JLandroidx/media3/exoplayer/c5;)Landroidx/media3/exoplayer/e4;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->m:Landroidx/media3/exoplayer/d4;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0, p3}, Landroidx/media3/exoplayer/g4;->j(Landroidx/media3/exoplayer/c5;)Landroidx/media3/exoplayer/e4;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object p3, p3, Landroidx/media3/exoplayer/c5;->a:Landroidx/media3/common/o4;

    .line 12
    invoke-direct {p0, p3, v0, p1, p2}, Landroidx/media3/exoplayer/g4;->l(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/d4;J)Landroidx/media3/exoplayer/e4;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public u()Landroidx/media3/exoplayer/d4;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->j:Landroidx/media3/exoplayer/d4;

    .line 3
    return-object v0
.end method

.method public v(Landroidx/media3/exoplayer/source/r0;)Landroidx/media3/exoplayer/d4;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/g4;->r:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/exoplayer/d4;

    .line 18
    iget-object v2, v1, Landroidx/media3/exoplayer/d4;->a:Landroidx/media3/exoplayer/source/r0;

    .line 20
    if-ne v2, p1, :cond_0

    .line 22
    return-object v1

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    return-object p1
.end method

.method public w()Landroidx/media3/exoplayer/d4;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->n:Landroidx/media3/exoplayer/d4;

    .line 3
    return-object v0
.end method

.method public x()Landroidx/media3/exoplayer/d4;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->l:Landroidx/media3/exoplayer/d4;

    .line 3
    return-object v0
.end method

.method public y()Landroidx/media3/exoplayer/d4;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g4;->k:Landroidx/media3/exoplayer/d4;

    .line 3
    return-object v0
.end method

.method public z(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/e4;)Landroidx/media3/exoplayer/e4;
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    iget-object v3, v2, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    invoke-direct {v0, v3}, Landroidx/media3/exoplayer/g4;->C(Landroidx/media3/exoplayer/source/s0$b;)Z

    .line 12
    move-result v15

    .line 13
    invoke-direct {v0, v1, v3}, Landroidx/media3/exoplayer/g4;->E(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;)Z

    .line 16
    move-result v16

    .line 17
    invoke-direct {v0, v1, v3, v15}, Landroidx/media3/exoplayer/g4;->D(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;Z)Z

    .line 20
    move-result v17

    .line 21
    iget-object v4, v2, Landroidx/media3/exoplayer/e4;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 23
    iget-object v4, v4, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 25
    iget-object v5, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 27
    invoke-virtual {v1, v4, v5}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 30
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 33
    move-result v1

    .line 34
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 39
    const/4 v6, -0x1

    .line 40
    if-nez v1, :cond_1

    .line 42
    iget v1, v3, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 44
    if-ne v1, v6, :cond_0

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object v7, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 49
    invoke-virtual {v7, v1}, Landroidx/media3/common/o4$b;->h(I)J

    .line 52
    move-result-wide v7

    .line 53
    move-wide v9, v7

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    :goto_0
    move-wide v9, v4

    .line 56
    :goto_1
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_2

    .line 62
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 64
    iget v4, v3, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 66
    iget v5, v3, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 68
    invoke-virtual {v1, v4, v5}, Landroidx/media3/common/o4$b;->d(II)J

    .line 71
    move-result-wide v4

    .line 72
    :goto_2
    move-wide v11, v4

    .line 73
    goto :goto_4

    .line 74
    :cond_2
    cmp-long v1, v9, v4

    .line 76
    if-eqz v1, :cond_4

    .line 78
    const-wide/high16 v4, -0x8000000000000000L

    .line 80
    cmp-long v1, v9, v4

    .line 82
    if-nez v1, :cond_3

    .line 84
    goto :goto_3

    .line 85
    :cond_3
    move-wide v11, v9

    .line 86
    goto :goto_4

    .line 87
    :cond_4
    :goto_3
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 89
    iget-wide v4, v1, Landroidx/media3/common/o4$b;->d:J

    .line 91
    goto :goto_2

    .line 92
    :goto_4
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_5

    .line 98
    iget-object v1, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 100
    iget v4, v3, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 102
    invoke-virtual {v1, v4}, Landroidx/media3/common/o4$b;->v(I)Z

    .line 105
    move-result v1

    .line 106
    :goto_5
    move v14, v1

    .line 107
    goto :goto_6

    .line 108
    :cond_5
    iget v1, v3, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 110
    if-eq v1, v6, :cond_6

    .line 112
    iget-object v4, v0, Landroidx/media3/exoplayer/g4;->a:Landroidx/media3/common/o4$b;

    .line 114
    invoke-virtual {v4, v1}, Landroidx/media3/common/o4$b;->v(I)Z

    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_6

    .line 120
    const/4 v1, 0x1

    .line 121
    goto :goto_5

    .line 122
    :cond_6
    const/4 v1, 0x0

    .line 123
    goto :goto_5

    .line 124
    :goto_6
    new-instance v1, Landroidx/media3/exoplayer/e4;

    .line 126
    move-object v5, v3

    .line 127
    iget-wide v3, v2, Landroidx/media3/exoplayer/e4;->b:J

    .line 129
    move-object v7, v5

    .line 130
    iget-wide v5, v2, Landroidx/media3/exoplayer/e4;->c:J

    .line 132
    move-object v13, v7

    .line 133
    iget-wide v7, v2, Landroidx/media3/exoplayer/e4;->d:J

    .line 135
    iget-boolean v2, v2, Landroidx/media3/exoplayer/e4;->g:Z

    .line 137
    move-object/from16 v18, v13

    .line 139
    move v13, v2

    .line 140
    move-object/from16 v2, v18

    .line 142
    invoke-direct/range {v1 .. v17}, Landroidx/media3/exoplayer/e4;-><init>(Landroidx/media3/exoplayer/source/s0$b;JJJJJZZZZZ)V

    .line 145
    return-object v1
.end method

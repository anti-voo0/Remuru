.class final Landroidx/media3/exoplayer/source/ads/j$e;
.super Ljava/lang/Object;
.source "ServerSideAdInsertionMediaSource.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/ads/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "e"
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/source/r0;

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/ads/j$b;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/source/c0;",
            "Landroidx/media3/exoplayer/source/g0;",
            ">;>;"
        }
    .end annotation
.end field

.field private final d:Ljava/lang/Object;

.field private e:Landroidx/media3/common/b;

.field private f:Landroidx/media3/exoplayer/source/ads/j$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Z

.field private h:Z

.field public i:[Landroidx/media3/exoplayer/trackselection/v;

.field public j:[Landroidx/media3/exoplayer/source/q1;

.field public k:[Landroidx/media3/exoplayer/source/g0;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/r0;Ljava/lang/Object;Landroidx/media3/common/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/ads/j$e;->d:Ljava/lang/Object;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 10
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 17
    new-instance p1, Ljava/util/HashMap;

    .line 19
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 22
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->c:Ljava/util/Map;

    .line 24
    const/4 p1, 0x0

    .line 25
    new-array p2, p1, [Landroidx/media3/exoplayer/trackselection/v;

    .line 27
    iput-object p2, p0, Landroidx/media3/exoplayer/source/ads/j$e;->i:[Landroidx/media3/exoplayer/trackselection/v;

    .line 29
    new-array p2, p1, [Landroidx/media3/exoplayer/source/q1;

    .line 31
    iput-object p2, p0, Landroidx/media3/exoplayer/source/ads/j$e;->j:[Landroidx/media3/exoplayer/source/q1;

    .line 33
    new-array p1, p1, [Landroidx/media3/exoplayer/source/g0;

    .line 35
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->k:[Landroidx/media3/exoplayer/source/g0;

    .line 37
    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/source/ads/j$e;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->d:Ljava/lang/Object;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/source/ads/j$e;)Landroidx/media3/exoplayer/source/ads/j$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->f:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/source/ads/j$e;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method private i(Landroidx/media3/exoplayer/source/g0;)I
    .locals 8

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/source/g0;->c:Landroidx/media3/common/m0;

    .line 3
    const/4 v1, -0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    move v2, v0

    .line 9
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->i:[Landroidx/media3/exoplayer/trackselection/v;

    .line 11
    array-length v4, v3

    .line 12
    if-ge v2, v4, :cond_5

    .line 14
    aget-object v3, v3, v2

    .line 16
    if-eqz v3, :cond_4

    .line 18
    invoke-interface {v3}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 21
    move-result-object v3

    .line 22
    iget v4, p1, Landroidx/media3/exoplayer/source/g0;->b:I

    .line 24
    if-nez v4, :cond_1

    .line 26
    iget-object v4, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 28
    invoke-interface {v4}, Landroidx/media3/exoplayer/source/r0;->p()Landroidx/media3/exoplayer/source/f2;

    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v4, v0}, Landroidx/media3/exoplayer/source/f2;->c(I)Landroidx/media3/common/q4;

    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v3, v4}, Landroidx/media3/common/q4;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_1

    .line 42
    const/4 v4, 0x1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move v4, v0

    .line 45
    :goto_1
    move v5, v0

    .line 46
    :goto_2
    iget v6, v3, Landroidx/media3/common/q4;->a:I

    .line 48
    if-ge v5, v6, :cond_4

    .line 50
    invoke-virtual {v3, v5}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 53
    move-result-object v6

    .line 54
    iget-object v7, p1, Landroidx/media3/exoplayer/source/g0;->c:Landroidx/media3/common/m0;

    .line 56
    invoke-virtual {v6, v7}, Landroidx/media3/common/m0;->equals(Ljava/lang/Object;)Z

    .line 59
    move-result v7

    .line 60
    if-nez v7, :cond_3

    .line 62
    if-eqz v4, :cond_2

    .line 64
    iget-object v6, v6, Landroidx/media3/common/m0;->a:Ljava/lang/String;

    .line 66
    if-eqz v6, :cond_2

    .line 68
    iget-object v7, p1, Landroidx/media3/exoplayer/source/g0;->c:Landroidx/media3/common/m0;

    .line 70
    iget-object v7, v7, Landroidx/media3/common/m0;->a:Ljava/lang/String;

    .line 72
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    move-result v6

    .line 76
    if-eqz v6, :cond_2

    .line 78
    goto :goto_3

    .line 79
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    :goto_3
    return v2

    .line 83
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_5
    return v1
.end method

.method private n(Landroidx/media3/exoplayer/source/ads/j$b;J)J
    .locals 4

    .prologue
    .line 1
    const-wide/high16 v0, -0x8000000000000000L

    .line 3
    cmp-long v2, p2, v0

    .line 5
    if-nez v2, :cond_0

    .line 7
    return-wide v0

    .line 8
    :cond_0
    iget-object v2, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 10
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 12
    invoke-static {p2, p3, v2, v3}, Landroidx/media3/exoplayer/source/ads/k;->d(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 15
    move-result-wide p2

    .line 16
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 18
    invoke-static {p1, v2}, Landroidx/media3/exoplayer/source/ads/j;->w0(Landroidx/media3/exoplayer/source/ads/j$b;Landroidx/media3/common/b;)J

    .line 21
    move-result-wide v2

    .line 22
    cmp-long p1, p2, v2

    .line 24
    if-ltz p1, :cond_1

    .line 26
    return-wide v0

    .line 27
    :cond_1
    return-wide p2
.end method

.method private q(Landroidx/media3/exoplayer/source/ads/j$b;J)J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p1, Landroidx/media3/exoplayer/source/ads/j$b;->f:J

    .line 3
    cmp-long v2, p2, v0

    .line 5
    if-gez v2, :cond_0

    .line 7
    iget-object v2, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 11
    invoke-static {v0, v1, v2, v3}, Landroidx/media3/exoplayer/source/ads/k;->g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 14
    move-result-wide v0

    .line 15
    iget-wide v2, p1, Landroidx/media3/exoplayer/source/ads/j$b;->f:J

    .line 17
    sub-long/2addr v2, p2

    .line 18
    sub-long/2addr v0, v2

    .line 19
    return-wide v0

    .line 20
    :cond_0
    iget-object p1, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 24
    invoke-static {p2, p3, p1, v0}, Landroidx/media3/exoplayer/source/ads/k;->g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 27
    move-result-wide p1

    .line 28
    return-wide p1
.end method

.method private v(Landroidx/media3/exoplayer/source/ads/j$b;I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/source/ads/j$b;->g:[Z

    .line 3
    aget-boolean v1, v0, p2

    .line 5
    if-nez v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->k:[Landroidx/media3/exoplayer/source/g0;

    .line 9
    aget-object v1, v1, p2

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v2, 0x1

    .line 14
    aput-boolean v2, v0, p2

    .line 16
    iget-object p2, p1, Landroidx/media3/exoplayer/source/ads/j$b;->c:Landroidx/media3/exoplayer/source/a1$a;

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 20
    invoke-static {p1, v1, v0}, Landroidx/media3/exoplayer/source/ads/j;->x0(Landroidx/media3/exoplayer/source/ads/j$b;Landroidx/media3/exoplayer/source/g0;Landroidx/media3/common/b;)Landroidx/media3/exoplayer/source/g0;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/source/a1$a;->k(Landroidx/media3/exoplayer/source/g0;)V

    .line 27
    :cond_0
    return-void
.end method


# virtual methods
.method public A(Landroidx/media3/exoplayer/source/c0;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->c:Ljava/util/Map;

    .line 3
    iget-wide v1, p1, Landroidx/media3/exoplayer/source/c0;->a:J

    .line 5
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    return-void
.end method

.method public B(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->c:Ljava/util/Map;

    .line 3
    iget-wide v1, p1, Landroidx/media3/exoplayer/source/c0;->a:J

    .line 5
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    return-void
.end method

.method public C(Landroidx/media3/exoplayer/source/ads/j$b;J)V
    .locals 1

    .prologue
    .line 1
    iput-wide p2, p1, Landroidx/media3/exoplayer/source/ads/j$b;->f:J

    .line 3
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->g:Z

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/ads/j$e;->h:Z

    .line 9
    if-eqz p2, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/ads/j$b;->b()V

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->g:Z

    .line 18
    iget-object p1, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 22
    invoke-static {p2, p3, p1, v0}, Landroidx/media3/exoplayer/source/ads/k;->g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 25
    move-result-wide p1

    .line 26
    iget-object p3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 28
    invoke-interface {p3, p0, p1, p2}, Landroidx/media3/exoplayer/source/r0;->v(Landroidx/media3/exoplayer/source/r0$a;J)V

    .line 31
    return-void
.end method

.method public D(Landroidx/media3/exoplayer/source/ads/j$b;ILandroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 9

    .prologue
    .line 1
    or-int/lit8 v0, p5, 0x5

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/ads/j$e;->k(Landroidx/media3/exoplayer/source/ads/j$b;)J

    .line 6
    move-result-wide v1

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->j:[Landroidx/media3/exoplayer/source/q1;

    .line 9
    aget-object v3, v3, p2

    .line 11
    invoke-static {v3}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    check-cast v3, Landroidx/media3/exoplayer/source/q1;

    .line 16
    invoke-interface {v3, p3, p4, v0}, Landroidx/media3/exoplayer/source/q1;->o(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 19
    move-result v0

    .line 20
    iget-wide v3, p4, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 22
    invoke-direct {p0, p1, v3, v4}, Landroidx/media3/exoplayer/source/ads/j$e;->n(Landroidx/media3/exoplayer/source/ads/j$b;J)J

    .line 25
    move-result-wide v3

    .line 26
    const-wide/high16 v5, -0x8000000000000000L

    .line 28
    const/4 v7, -0x4

    .line 29
    if-ne v0, v7, :cond_0

    .line 31
    cmp-long v8, v3, v5

    .line 33
    if-eqz v8, :cond_1

    .line 35
    :cond_0
    const/4 v8, -0x3

    .line 36
    if-ne v0, v8, :cond_2

    .line 38
    cmp-long v1, v1, v5

    .line 40
    if-nez v1, :cond_2

    .line 42
    iget-boolean v1, p4, Landroidx/media3/decoder/DecoderInputBuffer;->e:Z

    .line 44
    if-nez v1, :cond_2

    .line 46
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/source/ads/j$e;->v(Landroidx/media3/exoplayer/source/ads/j$b;I)V

    .line 49
    invoke-virtual {p4}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 52
    const/4 p1, 0x4

    .line 53
    invoke-virtual {p4, p1}, Landroidx/media3/decoder/a;->e(I)V

    .line 56
    return v7

    .line 57
    :cond_2
    if-ne v0, v7, :cond_3

    .line 59
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/source/ads/j$e;->v(Landroidx/media3/exoplayer/source/ads/j$b;I)V

    .line 62
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->j:[Landroidx/media3/exoplayer/source/q1;

    .line 64
    aget-object p1, p1, p2

    .line 66
    invoke-interface {p1, p3, p4, p5}, Landroidx/media3/exoplayer/source/q1;->o(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 69
    iput-wide v3, p4, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 71
    :cond_3
    return v0
.end method

.method public E(Landroidx/media3/exoplayer/source/ads/j$b;)J
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    if-nez v0, :cond_0

    .line 19
    return-wide v1

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 22
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->k()J

    .line 25
    move-result-wide v3

    .line 26
    cmp-long v0, v3, v1

    .line 28
    if-nez v0, :cond_1

    .line 30
    return-wide v1

    .line 31
    :cond_1
    iget-object p1, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 33
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 35
    invoke-static {v3, v4, p1, v0}, Landroidx/media3/exoplayer/source/ads/k;->d(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 38
    move-result-wide v0

    .line 39
    return-wide v0
.end method

.method public F(Landroidx/media3/exoplayer/source/ads/j$b;J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/ads/j$e;->q(Landroidx/media3/exoplayer/source/ads/j$b;J)J

    .line 6
    move-result-wide p1

    .line 7
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/r0;->e(J)V

    .line 10
    return-void
.end method

.method public G(Landroidx/media3/exoplayer/source/s0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/s0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 6
    return-void
.end method

.method public H(Landroidx/media3/exoplayer/source/ads/j$b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->f:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->f:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->c:Ljava/util/Map;

    .line 14
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 19
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 22
    return-void
.end method

.method public I(Landroidx/media3/exoplayer/source/ads/j$b;J)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 5
    invoke-static {p2, p3, v0, v1}, Landroidx/media3/exoplayer/source/ads/k;->g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 8
    move-result-wide p2

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 11
    invoke-interface {v0, p2, p3}, Landroidx/media3/exoplayer/source/r0;->j(J)J

    .line 14
    move-result-wide p2

    .line 15
    iget-object p1, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 19
    invoke-static {p2, p3, p1, v0}, Landroidx/media3/exoplayer/source/ads/k;->d(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 22
    move-result-wide p1

    .line 23
    return-wide p1
.end method

.method public J(Landroidx/media3/exoplayer/source/ads/j$b;[Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J
    .locals 10

    .prologue
    .line 1
    move-wide/from16 v3, p6

    .line 3
    iput-wide v3, p1, Landroidx/media3/exoplayer/source/ads/j$b;->f:J

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 7
    const/4 v8, 0x0

    .line 8
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    const/4 v9, 0x0

    .line 17
    if-eqz v1, :cond_5

    .line 19
    array-length v1, p2

    .line 20
    invoke-static {p2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, [Landroidx/media3/exoplayer/trackselection/v;

    .line 26
    iput-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->i:[Landroidx/media3/exoplayer/trackselection/v;

    .line 28
    iget-object v1, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 30
    iget-object v5, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 32
    invoke-static {v3, v4, v1, v5}, Landroidx/media3/exoplayer/source/ads/k;->g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 35
    move-result-wide v6

    .line 36
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->j:[Landroidx/media3/exoplayer/source/q1;

    .line 38
    array-length v3, v1

    .line 39
    if-nez v3, :cond_0

    .line 41
    array-length v1, p2

    .line 42
    new-array v1, v1, [Landroidx/media3/exoplayer/source/q1;

    .line 44
    :goto_0
    move-object v4, v1

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    array-length v3, v1

    .line 47
    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 50
    move-result-object v1

    .line 51
    check-cast v1, [Landroidx/media3/exoplayer/source/q1;

    .line 53
    goto :goto_0

    .line 54
    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 56
    move-object v2, p2

    .line 57
    move-object v3, p3

    .line 58
    move-object v5, p5

    .line 59
    invoke-interface/range {v1 .. v7}, Landroidx/media3/exoplayer/source/r0;->s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J

    .line 62
    move-result-wide v1

    .line 63
    array-length v3, v4

    .line 64
    invoke-static {v4, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 67
    move-result-object v3

    .line 68
    check-cast v3, [Landroidx/media3/exoplayer/source/q1;

    .line 70
    iput-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->j:[Landroidx/media3/exoplayer/source/q1;

    .line 72
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->k:[Landroidx/media3/exoplayer/source/g0;

    .line 74
    array-length v5, v4

    .line 75
    invoke-static {v3, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 78
    move-result-object v3

    .line 79
    check-cast v3, [Landroidx/media3/exoplayer/source/g0;

    .line 81
    iput-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->k:[Landroidx/media3/exoplayer/source/g0;

    .line 83
    :goto_2
    array-length v3, v4

    .line 84
    if-ge v8, v3, :cond_4

    .line 86
    aget-object v3, v4, v8

    .line 88
    if-nez v3, :cond_1

    .line 90
    aput-object v9, p4, v8

    .line 92
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->k:[Landroidx/media3/exoplayer/source/g0;

    .line 94
    aput-object v9, v3, v8

    .line 96
    goto :goto_3

    .line 97
    :cond_1
    aget-object v3, p4, v8

    .line 99
    if-eqz v3, :cond_2

    .line 101
    aget-boolean v3, p5, v8

    .line 103
    if-eqz v3, :cond_3

    .line 105
    :cond_2
    new-instance v3, Landroidx/media3/exoplayer/source/ads/j$c;

    .line 107
    invoke-direct {v3, p1, v8}, Landroidx/media3/exoplayer/source/ads/j$c;-><init>(Landroidx/media3/exoplayer/source/ads/j$b;I)V

    .line 110
    aput-object v3, p4, v8

    .line 112
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->k:[Landroidx/media3/exoplayer/source/g0;

    .line 114
    aput-object v9, v3, v8

    .line 116
    :cond_3
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    iget-object v0, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 121
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 123
    invoke-static {v1, v2, v0, v3}, Landroidx/media3/exoplayer/source/ads/k;->d(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 126
    move-result-wide v0

    .line 127
    return-wide v0

    .line 128
    :cond_5
    move v1, v8

    .line 129
    :goto_4
    array-length v5, p2

    .line 130
    if-ge v1, v5, :cond_b

    .line 132
    aget-object v5, p2, v1

    .line 134
    const/4 v6, 0x1

    .line 135
    if-eqz v5, :cond_9

    .line 137
    aget-boolean v7, p3, v1

    .line 139
    if-eqz v7, :cond_7

    .line 141
    aget-object v7, p4, v1

    .line 143
    if-nez v7, :cond_6

    .line 145
    goto :goto_5

    .line 146
    :cond_6
    move v6, v8

    .line 147
    :cond_7
    :goto_5
    aput-boolean v6, p5, v1

    .line 149
    if-eqz v6, :cond_a

    .line 151
    iget-object v6, p0, Landroidx/media3/exoplayer/source/ads/j$e;->i:[Landroidx/media3/exoplayer/trackselection/v;

    .line 153
    aget-object v6, v6, v1

    .line 155
    invoke-static {v6, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    move-result v5

    .line 159
    if-eqz v5, :cond_8

    .line 161
    new-instance v5, Landroidx/media3/exoplayer/source/ads/j$c;

    .line 163
    invoke-direct {v5, p1, v1}, Landroidx/media3/exoplayer/source/ads/j$c;-><init>(Landroidx/media3/exoplayer/source/ads/j$b;I)V

    .line 166
    goto :goto_6

    .line 167
    :cond_8
    new-instance v5, Landroidx/media3/exoplayer/source/u;

    .line 169
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 172
    :goto_6
    aput-object v5, p4, v1

    .line 174
    goto :goto_7

    .line 175
    :cond_9
    aput-object v9, p4, v1

    .line 177
    aput-boolean v6, p5, v1

    .line 179
    :cond_a
    :goto_7
    add-int/lit8 v1, v1, 0x1

    .line 181
    goto :goto_4

    .line 182
    :cond_b
    return-wide v3
.end method

.method public K(Landroidx/media3/exoplayer/source/ads/j$b;IJ)I
    .locals 1

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 5
    invoke-static {p3, p4, p1, v0}, Landroidx/media3/exoplayer/source/ads/k;->g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 8
    move-result-wide p3

    .line 9
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->j:[Landroidx/media3/exoplayer/source/q1;

    .line 11
    aget-object p1, p1, p2

    .line 13
    invoke-static {p1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    check-cast p1, Landroidx/media3/exoplayer/source/q1;

    .line 18
    invoke-interface {p1, p3, p4}, Landroidx/media3/exoplayer/source/q1;->r(J)I

    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public L(Landroidx/media3/common/b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 3
    return-void
.end method

.method public d(Landroidx/media3/exoplayer/source/ads/j$b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public e(Landroidx/media3/exoplayer/source/s0$b;J)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 3
    invoke-static {v0}, Lcom/google/common/collect/n7;->w(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/ads/j$b;

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 11
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/source/ads/j;->w0(Landroidx/media3/exoplayer/source/ads/j$b;Landroidx/media3/common/b;)J

    .line 14
    move-result-wide v1

    .line 15
    iget-object v0, v0, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 17
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 19
    invoke-static {v1, v2, v0, v3}, Landroidx/media3/exoplayer/source/ads/k;->g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 22
    move-result-wide v0

    .line 23
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 25
    invoke-static {p2, p3, p1, v2}, Landroidx/media3/exoplayer/source/ads/k;->g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 28
    move-result-wide p1

    .line 29
    cmp-long p1, p1, v0

    .line 31
    if-nez p1, :cond_0

    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public f(Landroidx/media3/exoplayer/source/ads/j$b;Landroidx/media3/exoplayer/w3;)Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->f:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->c:Ljava/util/Map;

    .line 13
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object v1

    .line 21
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Landroid/util/Pair;

    .line 33
    iget-object v3, v0, Landroidx/media3/exoplayer/source/ads/j$b;->c:Landroidx/media3/exoplayer/source/a1$a;

    .line 35
    iget-object v4, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 37
    check-cast v4, Landroidx/media3/exoplayer/source/c0;

    .line 39
    iget-object v5, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 41
    check-cast v5, Landroidx/media3/exoplayer/source/g0;

    .line 43
    iget-object v6, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 45
    invoke-static {v0, v5, v6}, Landroidx/media3/exoplayer/source/ads/j;->x0(Landroidx/media3/exoplayer/source/ads/j$b;Landroidx/media3/exoplayer/source/g0;Landroidx/media3/common/b;)Landroidx/media3/exoplayer/source/g0;

    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v3, v4, v5}, Landroidx/media3/exoplayer/source/a1$a;->q(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 52
    iget-object v3, p1, Landroidx/media3/exoplayer/source/ads/j$b;->c:Landroidx/media3/exoplayer/source/a1$a;

    .line 54
    iget-object v4, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 56
    check-cast v4, Landroidx/media3/exoplayer/source/c0;

    .line 58
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 60
    check-cast v2, Landroidx/media3/exoplayer/source/g0;

    .line 62
    iget-object v5, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 64
    invoke-static {p1, v2, v5}, Landroidx/media3/exoplayer/source/ads/j;->x0(Landroidx/media3/exoplayer/source/ads/j$b;Landroidx/media3/exoplayer/source/g0;Landroidx/media3/common/b;)Landroidx/media3/exoplayer/source/g0;

    .line 67
    move-result-object v2

    .line 68
    const/4 v5, 0x0

    .line 69
    invoke-virtual {v3, v4, v2, v5}, Landroidx/media3/exoplayer/source/a1$a;->z(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->f:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 75
    iget-wide v0, p2, Landroidx/media3/exoplayer/w3;->a:J

    .line 77
    invoke-direct {p0, p1, v0, v1}, Landroidx/media3/exoplayer/source/ads/j$e;->q(Landroidx/media3/exoplayer/source/ads/j$b;J)J

    .line 80
    move-result-wide v0

    .line 81
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 83
    invoke-virtual {p2}, Landroidx/media3/exoplayer/w3;->a()Landroidx/media3/exoplayer/w3$b;

    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p2, v0, v1}, Landroidx/media3/exoplayer/w3$b;->f(J)Landroidx/media3/exoplayer/w3$b;

    .line 90
    invoke-virtual {p2}, Landroidx/media3/exoplayer/w3$b;->d()Landroidx/media3/exoplayer/w3;

    .line 93
    move-result-object p2

    .line 94
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/source/r0;->f(Landroidx/media3/exoplayer/w3;)Z

    .line 97
    move-result p1

    .line 98
    return p1
.end method

.method public g(Landroidx/media3/exoplayer/source/ads/j$b;JZ)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 5
    invoke-static {p2, p3, p1, v0}, Landroidx/media3/exoplayer/source/ads/k;->g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 8
    move-result-wide p1

    .line 9
    iget-object p3, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 11
    invoke-interface {p3, p1, p2, p4}, Landroidx/media3/exoplayer/source/r0;->x(JZ)V

    .line 14
    return-void
.end method

.method public h(Landroidx/media3/exoplayer/source/r0;)V
    .locals 1

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->h:Z

    .line 4
    const/4 p1, 0x0

    .line 5
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    move-result v0

    .line 11
    if-ge p1, v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 15
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroidx/media3/exoplayer/source/ads/j$b;

    .line 21
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/ads/j$b;->b()V

    .line 24
    add-int/lit8 p1, p1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public j(Landroidx/media3/exoplayer/source/ads/j$b;JLandroidx/media3/exoplayer/o5;)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 5
    invoke-static {p2, p3, v0, v1}, Landroidx/media3/exoplayer/source/ads/k;->g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 8
    move-result-wide p2

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 11
    invoke-interface {v0, p2, p3, p4}, Landroidx/media3/exoplayer/source/r0;->c(JLandroidx/media3/exoplayer/o5;)J

    .line 14
    move-result-wide p2

    .line 15
    iget-object p1, p1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 17
    iget-object p4, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 19
    invoke-static {p2, p3, p1, p4}, Landroidx/media3/exoplayer/source/ads/k;->d(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 22
    move-result-wide p1

    .line 23
    return-wide p1
.end method

.method public k(Landroidx/media3/exoplayer/source/ads/j$b;)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->d()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-direct {p0, p1, v0, v1}, Landroidx/media3/exoplayer/source/ads/j$e;->n(Landroidx/media3/exoplayer/source/ads/j$b;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public l(Landroidx/media3/exoplayer/source/g0;)Landroidx/media3/exoplayer/source/ads/j$b;
    .locals 8
    .param p1    # Landroidx/media3/exoplayer/source/g0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    iget-wide v0, p1, Landroidx/media3/exoplayer/source/g0;->f:J

    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    cmp-long v0, v0, v2

    .line 12
    if-eqz v0, :cond_2

    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 17
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 20
    move-result v1

    .line 21
    if-ge v0, v1, :cond_2

    .line 23
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 25
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroidx/media3/exoplayer/source/ads/j$b;

    .line 31
    iget-boolean v2, v1, Landroidx/media3/exoplayer/source/ads/j$b;->h:Z

    .line 33
    if-nez v2, :cond_0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iget-wide v2, p1, Landroidx/media3/exoplayer/source/g0;->f:J

    .line 38
    invoke-static {v2, v3}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 41
    move-result-wide v2

    .line 42
    iget-object v4, v1, Landroidx/media3/exoplayer/source/ads/j$b;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 44
    iget-object v5, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 46
    invoke-static {v2, v3, v4, v5}, Landroidx/media3/exoplayer/source/ads/k;->d(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J

    .line 49
    move-result-wide v2

    .line 50
    iget-object v4, p0, Landroidx/media3/exoplayer/source/ads/j$e;->e:Landroidx/media3/common/b;

    .line 52
    invoke-static {v1, v4}, Landroidx/media3/exoplayer/source/ads/j;->w0(Landroidx/media3/exoplayer/source/ads/j$b;Landroidx/media3/common/b;)J

    .line 55
    move-result-wide v4

    .line 56
    const-wide/16 v6, 0x0

    .line 58
    cmp-long v6, v2, v6

    .line 60
    if-ltz v6, :cond_1

    .line 62
    cmp-long v2, v2, v4

    .line 64
    if-gez v2, :cond_1

    .line 66
    return-object v1

    .line 67
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    const/4 p1, 0x0

    .line 71
    return-object p1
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
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/ads/j$e;->y(Landroidx/media3/exoplayer/source/r0;)V

    .line 6
    return-void
.end method

.method public o(Landroidx/media3/exoplayer/source/ads/j$b;)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->g()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-direct {p0, p1, v0, v1}, Landroidx/media3/exoplayer/source/ads/j$e;->n(Landroidx/media3/exoplayer/source/ads/j$b;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public p(Ljava/util/List;)Ljava/util/List;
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
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r0;->i(Ljava/util/List;)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public r()Landroidx/media3/exoplayer/source/f2;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->p()Landroidx/media3/exoplayer/source/f2;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public s(Landroidx/media3/exoplayer/source/ads/j$b;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->f:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 11
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/r0;->a()Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public t(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->j:[Landroidx/media3/exoplayer/source/q1;

    .line 3
    aget-object p1, v0, p1

    .line 5
    invoke-static {p1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    check-cast p1, Landroidx/media3/exoplayer/source/q1;

    .line 10
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/q1;->isReady()Z

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public u()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->j:[Landroidx/media3/exoplayer/source/q1;

    .line 3
    aget-object p1, v0, p1

    .line 5
    invoke-static {p1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    check-cast p1, Landroidx/media3/exoplayer/source/q1;

    .line 10
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/q1;->b()V

    .line 13
    return-void
.end method

.method public x()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->u()V

    .line 6
    return-void
.end method

.method public y(Landroidx/media3/exoplayer/source/r0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->f:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 3
    if-nez p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p1, Landroidx/media3/exoplayer/source/ads/j$b;->e:Landroidx/media3/exoplayer/source/r0$a;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$e;->f:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 13
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 16
    return-void
.end method

.method public z(Landroidx/media3/exoplayer/source/ads/j$b;Landroidx/media3/exoplayer/source/g0;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/source/ads/j$e;->i(Landroidx/media3/exoplayer/source/g0;)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$e;->k:[Landroidx/media3/exoplayer/source/g0;

    .line 10
    aput-object p2, v1, v0

    .line 12
    iget-object p1, p1, Landroidx/media3/exoplayer/source/ads/j$b;->g:[Z

    .line 14
    const/4 p2, 0x1

    .line 15
    aput-boolean p2, p1, v0

    .line 17
    :cond_0
    return-void
.end method

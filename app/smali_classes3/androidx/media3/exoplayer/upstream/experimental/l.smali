.class public Landroidx/media3/exoplayer/upstream/experimental/l;
.super Ljava/lang/Object;
.source "SlidingWeightedAverageBandwidthStatistic.java"

# interfaces
.implements Landroidx/media3/exoplayer/upstream/experimental/b;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/upstream/experimental/l$b;,
        Landroidx/media3/exoplayer/upstream/experimental/l$a;
    }
.end annotation


# static fields
.field public static final f:I = 0xa


# instance fields
.field private final a:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/exoplayer/upstream/experimental/l$a;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Landroidx/media3/exoplayer/upstream/experimental/l$b;

.field private final c:Landroidx/media3/common/util/k;

.field private d:D

.field private e:D


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/upstream/experimental/k;

    const-wide/16 v1, 0xa

    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/upstream/experimental/k;-><init>(J)V

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/upstream/experimental/l;-><init>(Landroidx/media3/exoplayer/upstream/experimental/l$b;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/upstream/experimental/l$b;)V
    .locals 1

    .prologue
    .line 3
    sget-object v0, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/upstream/experimental/l;-><init>(Landroidx/media3/exoplayer/upstream/experimental/l$b;Landroidx/media3/common/util/k;)V

    return-void
.end method

.method constructor <init>(Landroidx/media3/exoplayer/upstream/experimental/l$b;Landroidx/media3/common/util/k;)V
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->a:Ljava/util/ArrayDeque;

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->b:Landroidx/media3/exoplayer/upstream/experimental/l$b;

    .line 7
    iput-object p2, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->c:Landroidx/media3/common/util/k;

    return-void
.end method

.method public static synthetic c(JLandroidx/media3/common/util/k;Ljava/util/Deque;)Z
    .locals 2

    .prologue
    .line 1
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p3}, Ljava/util/Deque;->peek()Ljava/lang/Object;

    .line 11
    move-result-object p3

    .line 12
    check-cast p3, Landroidx/media3/exoplayer/upstream/experimental/l$a;

    .line 14
    invoke-static {p3}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    iget-wide v0, p3, Landroidx/media3/exoplayer/upstream/experimental/l$a;->c:J

    .line 19
    add-long/2addr v0, p0

    .line 20
    invoke-interface {p2}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 23
    move-result-wide p0

    .line 24
    cmp-long p0, v0, p0

    .line 26
    if-gez p0, :cond_1

    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public static synthetic d(JLjava/util/Deque;)Z
    .locals 2

    .prologue
    .line 1
    invoke-interface {p2}, Ljava/util/Deque;->size()I

    .line 4
    move-result p2

    .line 5
    int-to-long v0, p2

    .line 6
    cmp-long p0, v0, p0

    .line 8
    if-ltz p0, :cond_0

    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public static e(J)Landroidx/media3/exoplayer/upstream/experimental/l$b;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/upstream/experimental/j;

    .line 5
    invoke-direct {v1, p0, p1, v0}, Landroidx/media3/exoplayer/upstream/experimental/j;-><init>(JLandroidx/media3/common/util/k;)V

    .line 8
    return-object v1
.end method

.method static f(JLandroidx/media3/common/util/k;)Landroidx/media3/exoplayer/upstream/experimental/l$b;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/upstream/experimental/j;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/media3/exoplayer/upstream/experimental/j;-><init>(JLandroidx/media3/common/util/k;)V

    .line 6
    return-object v0
.end method

.method public static g(J)Landroidx/media3/exoplayer/upstream/experimental/l$b;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/upstream/experimental/k;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/upstream/experimental/k;-><init>(J)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public a(JJ)V
    .locals 9

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->b:Landroidx/media3/exoplayer/upstream/experimental/l$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->a:Ljava/util/ArrayDeque;

    .line 5
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/upstream/experimental/l$b;->a(Ljava/util/Deque;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->a:Ljava/util/ArrayDeque;

    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/media3/exoplayer/upstream/experimental/l$a;

    .line 19
    iget-wide v1, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->d:D

    .line 21
    iget-wide v3, v0, Landroidx/media3/exoplayer/upstream/experimental/l$a;->a:J

    .line 23
    long-to-double v3, v3

    .line 24
    iget-wide v5, v0, Landroidx/media3/exoplayer/upstream/experimental/l$a;->b:D

    .line 26
    mul-double/2addr v3, v5

    .line 27
    sub-double/2addr v1, v3

    .line 28
    iput-wide v1, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->d:D

    .line 30
    iget-wide v0, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->e:D

    .line 32
    sub-double/2addr v0, v5

    .line 33
    iput-wide v0, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->e:D

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    long-to-double v0, p1

    .line 37
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 40
    move-result-wide v5

    .line 41
    const-wide/32 v0, 0x7a1200

    .line 44
    mul-long/2addr p1, v0

    .line 45
    div-long v3, p1, p3

    .line 47
    new-instance v2, Landroidx/media3/exoplayer/upstream/experimental/l$a;

    .line 49
    iget-object p1, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->c:Landroidx/media3/common/util/k;

    .line 51
    invoke-interface {p1}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 54
    move-result-wide v7

    .line 55
    invoke-direct/range {v2 .. v8}, Landroidx/media3/exoplayer/upstream/experimental/l$a;-><init>(JDJ)V

    .line 58
    iget-object p1, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->a:Ljava/util/ArrayDeque;

    .line 60
    invoke-virtual {p1, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 63
    iget-wide p1, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->d:D

    .line 65
    long-to-double p3, v3

    .line 66
    mul-double/2addr p3, v5

    .line 67
    add-double/2addr p3, p1

    .line 68
    iput-wide p3, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->d:D

    .line 70
    iget-wide p1, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->e:D

    .line 72
    add-double/2addr p1, v5

    .line 73
    iput-wide p1, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->e:D

    .line 75
    return-void
.end method

.method public b()J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->a:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-wide/high16 v0, -0x8000000000000000L

    .line 11
    return-wide v0

    .line 12
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->d:D

    .line 14
    iget-wide v2, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->e:D

    .line 16
    div-double/2addr v0, v2

    .line 17
    double-to-long v0, v0

    .line 18
    return-wide v0
.end method

.method public reset()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->a:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    iput-wide v0, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->d:D

    .line 10
    iput-wide v0, p0, Landroidx/media3/exoplayer/upstream/experimental/l;->e:D

    .line 12
    return-void
.end method

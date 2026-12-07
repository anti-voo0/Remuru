.class public final Landroidx/media3/container/m;
.super Ljava/lang/Object;
.source "ReorderingBufferQueue.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/container/m$b;,
        Landroidx/media3/container/m$a;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/container/m$b;

.field private final b:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/common/util/s0;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/container/m$a;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/PriorityQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/PriorityQueue<",
            "Landroidx/media3/container/m$a;",
            ">;"
        }
    .end annotation
.end field

.field private e:I

.field private f:Landroidx/media3/container/m$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/media3/container/m$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/container/m;->a:Landroidx/media3/container/m$b;

    .line 6
    new-instance p1, Ljava/util/ArrayDeque;

    .line 8
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 11
    iput-object p1, p0, Landroidx/media3/container/m;->b:Ljava/util/ArrayDeque;

    .line 13
    new-instance p1, Ljava/util/ArrayDeque;

    .line 15
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 18
    iput-object p1, p0, Landroidx/media3/container/m;->c:Ljava/util/ArrayDeque;

    .line 20
    new-instance p1, Ljava/util/PriorityQueue;

    .line 22
    invoke-direct {p1}, Ljava/util/PriorityQueue;-><init>()V

    .line 25
    iput-object p1, p0, Landroidx/media3/container/m;->d:Ljava/util/PriorityQueue;

    .line 27
    const/4 p1, -0x1

    .line 28
    iput p1, p0, Landroidx/media3/container/m;->e:I

    .line 30
    return-void
.end method

.method private c(Landroidx/media3/common/util/s0;)Landroidx/media3/common/util/s0;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/container/m;->b:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 11
    invoke-direct {v0}, Landroidx/media3/common/util/s0;-><init>()V

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/container/m;->b:Ljava/util/ArrayDeque;

    .line 17
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/media3/common/util/s0;

    .line 23
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 26
    move-result v1

    .line 27
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 30
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 37
    move-result p1

    .line 38
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 41
    move-result-object v2

    .line 42
    const/4 v3, 0x0

    .line 43
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->a()I

    .line 46
    move-result v4

    .line 47
    invoke-static {v1, p1, v2, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 50
    return-object v0
.end method

.method private e(I)V
    .locals 6

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/media3/container/m;->d:Ljava/util/PriorityQueue;

    .line 3
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->size()I

    .line 6
    move-result v0

    .line 7
    if-le v0, p1, :cond_2

    .line 9
    iget-object v0, p0, Landroidx/media3/container/m;->d:Ljava/util/PriorityQueue;

    .line 11
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/container/m$a;

    .line 17
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_1
    iget-object v2, v0, Landroidx/media3/container/m$a;->a:Ljava/util/List;

    .line 23
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 26
    move-result v2

    .line 27
    if-ge v1, v2, :cond_0

    .line 29
    iget-object v2, p0, Landroidx/media3/container/m;->a:Landroidx/media3/container/m$b;

    .line 31
    iget-wide v3, v0, Landroidx/media3/container/m$a;->b:J

    .line 33
    iget-object v5, v0, Landroidx/media3/container/m$a;->a:Ljava/util/List;

    .line 35
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Landroidx/media3/common/util/s0;

    .line 41
    invoke-interface {v2, v3, v4, v5}, Landroidx/media3/container/m$b;->a(JLandroidx/media3/common/util/s0;)V

    .line 44
    iget-object v2, p0, Landroidx/media3/container/m;->b:Ljava/util/ArrayDeque;

    .line 46
    iget-object v3, v0, Landroidx/media3/container/m$a;->a:Ljava/util/List;

    .line 48
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Landroidx/media3/common/util/s0;

    .line 54
    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 57
    add-int/lit8 v1, v1, 0x1

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    iget-object v1, v0, Landroidx/media3/container/m$a;->a:Ljava/util/List;

    .line 62
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 65
    iget-object v1, p0, Landroidx/media3/container/m;->f:Landroidx/media3/container/m$a;

    .line 67
    if-eqz v1, :cond_1

    .line 69
    iget-wide v1, v1, Landroidx/media3/container/m$a;->b:J

    .line 71
    iget-wide v3, v0, Landroidx/media3/container/m$a;->b:J

    .line 73
    cmp-long v1, v1, v3

    .line 75
    if-nez v1, :cond_1

    .line 77
    const/4 v1, 0x0

    .line 78
    iput-object v1, p0, Landroidx/media3/container/m;->f:Landroidx/media3/container/m$a;

    .line 80
    :cond_1
    iget-object v1, p0, Landroidx/media3/container/m;->c:Ljava/util/ArrayDeque;

    .line 82
    invoke-virtual {v1, v0}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    return-void
.end method


# virtual methods
.method public a(JLandroidx/media3/common/util/s0;)V
    .locals 4

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p1, v0

    .line 8
    if-eqz v0, :cond_4

    .line 10
    iget v0, p0, Landroidx/media3/container/m;->e:I

    .line 12
    if-eqz v0, :cond_4

    .line 14
    const/4 v1, -0x1

    .line 15
    if-eq v0, v1, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/media3/container/m;->d:Ljava/util/PriorityQueue;

    .line 19
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->size()I

    .line 22
    move-result v0

    .line 23
    iget v2, p0, Landroidx/media3/container/m;->e:I

    .line 25
    if-lt v0, v2, :cond_0

    .line 27
    iget-object v0, p0, Landroidx/media3/container/m;->d:Ljava/util/PriorityQueue;

    .line 29
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroidx/media3/container/m$a;

    .line 35
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    iget-wide v2, v0, Landroidx/media3/container/m$a;->b:J

    .line 40
    cmp-long v0, p1, v2

    .line 42
    if-gez v0, :cond_0

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-direct {p0, p3}, Landroidx/media3/container/m;->c(Landroidx/media3/common/util/s0;)Landroidx/media3/common/util/s0;

    .line 48
    move-result-object p3

    .line 49
    iget-object v0, p0, Landroidx/media3/container/m;->f:Landroidx/media3/container/m$a;

    .line 51
    if-eqz v0, :cond_1

    .line 53
    iget-wide v2, v0, Landroidx/media3/container/m$a;->b:J

    .line 55
    cmp-long v2, p1, v2

    .line 57
    if-nez v2, :cond_1

    .line 59
    iget-object p1, v0, Landroidx/media3/container/m$a;->a:Ljava/util/List;

    .line 61
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 64
    return-void

    .line 65
    :cond_1
    iget-object v0, p0, Landroidx/media3/container/m;->c:Ljava/util/ArrayDeque;

    .line 67
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_2

    .line 73
    new-instance v0, Landroidx/media3/container/m$a;

    .line 75
    invoke-direct {v0}, Landroidx/media3/container/m$a;-><init>()V

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    iget-object v0, p0, Landroidx/media3/container/m;->c:Ljava/util/ArrayDeque;

    .line 81
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Landroidx/media3/container/m$a;

    .line 87
    :goto_0
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/container/m$a;->b(JLandroidx/media3/common/util/s0;)V

    .line 90
    iget-object p1, p0, Landroidx/media3/container/m;->d:Ljava/util/PriorityQueue;

    .line 92
    invoke-virtual {p1, v0}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 95
    iput-object v0, p0, Landroidx/media3/container/m;->f:Landroidx/media3/container/m$a;

    .line 97
    iget p1, p0, Landroidx/media3/container/m;->e:I

    .line 99
    if-eq p1, v1, :cond_3

    .line 101
    invoke-direct {p0, p1}, Landroidx/media3/container/m;->e(I)V

    .line 104
    :cond_3
    return-void

    .line 105
    :cond_4
    :goto_1
    iget-object v0, p0, Landroidx/media3/container/m;->a:Landroidx/media3/container/m$b;

    .line 107
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/container/m$b;->a(JLandroidx/media3/common/util/s0;)V

    .line 110
    return-void
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/container/m;->d:Ljava/util/PriorityQueue;

    .line 3
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->clear()V

    .line 6
    return-void
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/container/m;->e(I)V

    .line 5
    return-void
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/container/m;->e:I

    .line 3
    return v0
.end method

.method public g(I)V
    .locals 1

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 9
    iput p1, p0, Landroidx/media3/container/m;->e:I

    .line 11
    invoke-direct {p0, p1}, Landroidx/media3/container/m;->e(I)V

    .line 14
    return-void
.end method

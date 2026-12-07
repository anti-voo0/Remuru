.class final Lio/reactivex/internal/operators/parallel/h$a$a;
.super Ljava/lang/Object;
.source "ParallelFromPublisher.java"

# interfaces
.implements Lorg/reactivestreams/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/parallel/h$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "a"
.end annotation


# instance fields
.field final a:I

.field final b:I

.field final synthetic c:Lio/reactivex/internal/operators/parallel/h$a;


# direct methods
.method constructor <init>(Lio/reactivex/internal/operators/parallel/h$a;II)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->c:Lio/reactivex/internal/operators/parallel/h$a;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->a:I

    .line 8
    iput p3, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->b:I

    .line 10
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->c:Lio/reactivex/internal/operators/parallel/h$a;

    .line 3
    iget-object v1, v0, Lio/reactivex/internal/operators/parallel/h$a;->b:Ljava/util/concurrent/atomic/AtomicLongArray;

    .line 5
    iget v0, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->b:I

    .line 7
    iget v2, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->a:I

    .line 9
    add-int/2addr v2, v0

    .line 10
    const-wide/16 v3, 0x0

    .line 12
    const-wide/16 v5, 0x1

    .line 14
    invoke-virtual/range {v1 .. v6}, Ljava/util/concurrent/atomic/AtomicLongArray;->compareAndSet(IJJ)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->c:Lio/reactivex/internal/operators/parallel/h$a;

    .line 22
    iget v1, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->b:I

    .line 24
    add-int/2addr v1, v1

    .line 25
    invoke-virtual {v0, v1}, Lio/reactivex/internal/operators/parallel/h$a;->a(I)V

    .line 28
    :cond_0
    return-void
.end method

.method public request(J)V
    .locals 7

    .prologue
    .line 1
    invoke-static {p1, p2}, Lio/reactivex/internal/subscriptions/j;->j(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->c:Lio/reactivex/internal/operators/parallel/h$a;

    .line 9
    iget-object v1, v0, Lio/reactivex/internal/operators/parallel/h$a;->b:Ljava/util/concurrent/atomic/AtomicLongArray;

    .line 11
    :cond_0
    iget v0, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->a:I

    .line 13
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicLongArray;->get(I)J

    .line 16
    move-result-wide v3

    .line 17
    const-wide v5, 0x7fffffffffffffffL

    .line 22
    cmp-long v0, v3, v5

    .line 24
    if-nez v0, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {v3, v4, p1, p2}, Lio/reactivex/internal/util/d;->c(JJ)J

    .line 30
    move-result-wide v5

    .line 31
    iget v2, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->a:I

    .line 33
    invoke-virtual/range {v1 .. v6}, Ljava/util/concurrent/atomic/AtomicLongArray;->compareAndSet(IJJ)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 39
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->c:Lio/reactivex/internal/operators/parallel/h$a;

    .line 41
    iget-object p1, p1, Lio/reactivex/internal/operators/parallel/h$a;->l:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 43
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 46
    move-result p1

    .line 47
    iget p2, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->b:I

    .line 49
    if-ne p1, p2, :cond_2

    .line 51
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/h$a$a;->c:Lio/reactivex/internal/operators/parallel/h$a;

    .line 53
    invoke-virtual {p1}, Lio/reactivex/internal/operators/parallel/h$a;->b()V

    .line 56
    :cond_2
    :goto_0
    return-void
.end method

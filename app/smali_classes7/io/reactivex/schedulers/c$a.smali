.class final Lio/reactivex/schedulers/c$a;
.super Lio/reactivex/j0$c;
.source "TestScheduler.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/schedulers/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/schedulers/c$a$a;
    }
.end annotation


# instance fields
.field volatile a:Z

.field final synthetic b:Lio/reactivex/schedulers/c;


# direct methods
.method constructor <init>(Lio/reactivex/schedulers/c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/schedulers/c$a;->b:Lio/reactivex/schedulers/c;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/util/concurrent/TimeUnit;)J
    .locals 2
    .param p1    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lpb/f;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/schedulers/c$a;->b:Lio/reactivex/schedulers/c;

    .line 3
    invoke-virtual {v0, p1}, Lio/reactivex/schedulers/c;->e(Ljava/util/concurrent/TimeUnit;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public b(Ljava/lang/Runnable;)Lio/reactivex/disposables/c;
    .locals 8
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/schedulers/c$a;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p1, Lio/reactivex/internal/disposables/e;->INSTANCE:Lio/reactivex/internal/disposables/e;

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance v0, Lio/reactivex/schedulers/c$b;

    .line 10
    iget-object v7, p0, Lio/reactivex/schedulers/c$a;->b:Lio/reactivex/schedulers/c;

    .line 12
    iget-wide v5, v7, Lio/reactivex/schedulers/c;->d:J

    .line 14
    const-wide/16 v1, 0x1

    .line 16
    add-long/2addr v1, v5

    .line 17
    iput-wide v1, v7, Lio/reactivex/schedulers/c;->d:J

    .line 19
    const-wide/16 v2, 0x0

    .line 21
    move-object v1, p0

    .line 22
    move-object v4, p1

    .line 23
    invoke-direct/range {v0 .. v6}, Lio/reactivex/schedulers/c$b;-><init>(Lio/reactivex/schedulers/c$a;JLjava/lang/Runnable;J)V

    .line 26
    iget-object p1, v7, Lio/reactivex/schedulers/c;->c:Ljava/util/Queue;

    .line 28
    invoke-interface {p1, v0}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 31
    new-instance p1, Lio/reactivex/schedulers/c$a$a;

    .line 33
    invoke-direct {p1, p0, v0}, Lio/reactivex/schedulers/c$a$a;-><init>(Lio/reactivex/schedulers/c$a;Lio/reactivex/schedulers/c$b;)V

    .line 36
    invoke-static {p1}, Lio/reactivex/disposables/d;->f(Ljava/lang/Runnable;)Lio/reactivex/disposables/c;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method public c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;
    .locals 7
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .param p4    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/schedulers/c$a;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p1, Lio/reactivex/internal/disposables/e;->INSTANCE:Lio/reactivex/internal/disposables/e;

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance v0, Lio/reactivex/schedulers/c$b;

    .line 10
    iget-object v1, p0, Lio/reactivex/schedulers/c$a;->b:Lio/reactivex/schedulers/c;

    .line 12
    iget-wide v1, v1, Lio/reactivex/schedulers/c;->e:J

    .line 14
    invoke-virtual {p4, p2, p3}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 17
    move-result-wide p2

    .line 18
    add-long v2, p2, v1

    .line 20
    iget-object p2, p0, Lio/reactivex/schedulers/c$a;->b:Lio/reactivex/schedulers/c;

    .line 22
    iget-wide v5, p2, Lio/reactivex/schedulers/c;->d:J

    .line 24
    const-wide/16 p3, 0x1

    .line 26
    add-long/2addr p3, v5

    .line 27
    iput-wide p3, p2, Lio/reactivex/schedulers/c;->d:J

    .line 29
    move-object v1, p0

    .line 30
    move-object v4, p1

    .line 31
    invoke-direct/range {v0 .. v6}, Lio/reactivex/schedulers/c$b;-><init>(Lio/reactivex/schedulers/c$a;JLjava/lang/Runnable;J)V

    .line 34
    iget-object p1, p2, Lio/reactivex/schedulers/c;->c:Ljava/util/Queue;

    .line 36
    invoke-interface {p1, v0}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 39
    new-instance p1, Lio/reactivex/schedulers/c$a$a;

    .line 41
    invoke-direct {p1, p0, v0}, Lio/reactivex/schedulers/c$a$a;-><init>(Lio/reactivex/schedulers/c$a;Lio/reactivex/schedulers/c$b;)V

    .line 44
    invoke-static {p1}, Lio/reactivex/disposables/d;->f(Ljava/lang/Runnable;)Lio/reactivex/disposables/c;

    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public dispose()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/schedulers/c$a;->a:Z

    .line 4
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/schedulers/c$a;->a:Z

    .line 3
    return v0
.end method

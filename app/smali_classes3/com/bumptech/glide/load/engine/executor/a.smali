.class public final Lcom/bumptech/glide/load/engine/executor/a;
.super Ljava/lang/Object;
.source "GlideExecutor.java"

# interfaces
.implements Ljava/util/concurrent/ExecutorService;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/load/engine/executor/a$a;,
        Lcom/bumptech/glide/load/engine/executor/a$b;,
        Lcom/bumptech/glide/load/engine/executor/a$c;
    }
.end annotation


# static fields
.field private static final b:Ljava/lang/String;

.field private static final c:Ljava/lang/String;

.field private static final d:I = 0x1

.field private static final e:Ljava/lang/String;

.field private static final f:Ljava/lang/String;

.field private static final g:Ljava/lang/String;

.field private static final h:J

.field private static final i:I = 0x4

.field private static volatile j:I


# instance fields
.field private final a:Ljava/util/concurrent/ExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "source"

    sput-object v0, Lcom/bumptech/glide/load/engine/executor/a;->b:Ljava/lang/String;

    const-string v0, "disk-cache"

    sput-object v0, Lcom/bumptech/glide/load/engine/executor/a;->c:Ljava/lang/String;

    const-string v0, "GlideExecutor"

    sput-object v0, Lcom/bumptech/glide/load/engine/executor/a;->e:Ljava/lang/String;

    const-string v0, "source-unlimited"

    sput-object v0, Lcom/bumptech/glide/load/engine/executor/a;->f:Ljava/lang/String;

    const-string v0, "animation"

    sput-object v0, Lcom/bumptech/glide/load/engine/executor/a;->g:Ljava/lang/String;

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 3
    const-wide/16 v1, 0xa

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 8
    move-result-wide v0

    .line 9
    sput-wide v0, Lcom/bumptech/glide/load/engine/executor/a;->h:J

    .line 11
    return-void
.end method

.method constructor <init>(Ljava/util/concurrent/ExecutorService;)V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 6
    return-void
.end method

.method public static a()I
    .locals 2

    .prologue
    .line 1
    sget v0, Lcom/bumptech/glide/load/engine/executor/a;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x4

    .line 6
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/b;->a()I

    .line 9
    move-result v1

    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 13
    move-result v0

    .line 14
    sput v0, Lcom/bumptech/glide/load/engine/executor/a;->j:I

    .line 16
    :cond_0
    sget v0, Lcom/bumptech/glide/load/engine/executor/a;->j:I

    .line 18
    return v0
.end method

.method public static b()Lcom/bumptech/glide/load/engine/executor/a$a;
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    const/4 v2, 0x1

    .line 7
    if-lt v0, v1, :cond_0

    .line 9
    const/4 v0, 0x2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v2

    .line 12
    :goto_0
    new-instance v1, Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 14
    invoke-direct {v1, v2}, Lcom/bumptech/glide/load/engine/executor/a$a;-><init>(Z)V

    .line 17
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/load/engine/executor/a$a;->c(I)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 20
    const-string v0, "animation"

    .line 22
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/load/engine/executor/a$a;->b(Ljava/lang/String;)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 25
    return-object v1
.end method

.method public static c()Lcom/bumptech/glide/load/engine/executor/a;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->b()Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/executor/a$a;->a()Lcom/bumptech/glide/load/engine/executor/a;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static d(ILcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->b()Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/load/engine/executor/a$a;->c(I)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 8
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/load/engine/executor/a$a;->e(Lcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 11
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/executor/a$a;->a()Lcom/bumptech/glide/load/engine/executor/a;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static e()Lcom/bumptech/glide/load/engine/executor/a$a;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lcom/bumptech/glide/load/engine/executor/a$a;-><init>(Z)V

    .line 7
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/load/engine/executor/a$a;->c(I)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 10
    const-string v1, "disk-cache"

    .line 12
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/load/engine/executor/a$a;->b(Ljava/lang/String;)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 15
    return-object v0
.end method

.method public static f()Lcom/bumptech/glide/load/engine/executor/a;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->e()Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/executor/a$a;->a()Lcom/bumptech/glide/load/engine/executor/a;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static g(ILjava/lang/String;Lcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->e()Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/load/engine/executor/a$a;->c(I)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 8
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/load/engine/executor/a$a;->b(Ljava/lang/String;)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 11
    invoke-virtual {v0, p2}, Lcom/bumptech/glide/load/engine/executor/a$a;->e(Lcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 14
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/executor/a$a;->a()Lcom/bumptech/glide/load/engine/executor/a;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static h(Lcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->e()Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/load/engine/executor/a$a;->e(Lcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 8
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/executor/a$a;->a()Lcom/bumptech/glide/load/engine/executor/a;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static i()Lcom/bumptech/glide/load/engine/executor/a$a;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/bumptech/glide/load/engine/executor/a$a;-><init>(Z)V

    .line 7
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->a()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/load/engine/executor/a$a;->c(I)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 14
    const-string v1, "source"

    .line 16
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/load/engine/executor/a$a;->b(Ljava/lang/String;)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 19
    return-object v0
.end method

.method public static k()Lcom/bumptech/glide/load/engine/executor/a;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->i()Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/executor/a$a;->a()Lcom/bumptech/glide/load/engine/executor/a;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static o(ILjava/lang/String;Lcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->i()Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/load/engine/executor/a$a;->c(I)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 8
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/load/engine/executor/a$a;->b(Ljava/lang/String;)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 11
    invoke-virtual {v0, p2}, Lcom/bumptech/glide/load/engine/executor/a$a;->e(Lcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 14
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/executor/a$a;->a()Lcom/bumptech/glide/load/engine/executor/a;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static p(Lcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->i()Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/load/engine/executor/a$a;->e(Lcom/bumptech/glide/load/engine/executor/a$c;)Lcom/bumptech/glide/load/engine/executor/a$a;

    .line 8
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/executor/a$a;->a()Lcom/bumptech/glide/load/engine/executor/a;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static r()Lcom/bumptech/glide/load/engine/executor/a;
    .locals 10

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/engine/executor/a;

    .line 3
    new-instance v1, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 5
    sget-wide v4, Lcom/bumptech/glide/load/engine/executor/a;->h:J

    .line 7
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    new-instance v7, Ljava/util/concurrent/SynchronousQueue;

    .line 11
    invoke-direct {v7}, Ljava/util/concurrent/SynchronousQueue;-><init>()V

    .line 14
    new-instance v8, Lcom/bumptech/glide/load/engine/executor/a$b;

    .line 16
    sget-object v2, Lcom/bumptech/glide/load/engine/executor/a$c;->d:Lcom/bumptech/glide/load/engine/executor/a$c;

    .line 18
    const/4 v3, 0x0

    .line 19
    const-string v9, "source-unlimited"

    .line 21
    invoke-direct {v8, v9, v2, v3}, Lcom/bumptech/glide/load/engine/executor/a$b;-><init>(Ljava/lang/String;Lcom/bumptech/glide/load/engine/executor/a$c;Z)V

    .line 24
    const/4 v2, 0x0

    .line 25
    const v3, 0x7fffffff

    .line 28
    invoke-direct/range {v1 .. v8}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 31
    invoke-direct {v0, v1}, Lcom/bumptech/glide/load/engine/executor/a;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 34
    return-object v0
.end method


# virtual methods
.method public awaitTermination(JLjava/util/concurrent/TimeUnit;)Z
    .locals 1
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Ljava/util/concurrent/ExecutorService;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public synthetic close()V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/activity/d1;->a(Ljava/util/concurrent/ExecutorService;)V

    .line 4
    return-void
.end method

.method public execute(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 6
    return-void
.end method

.method public invokeAll(Ljava/util/Collection;)Ljava/util/List;
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/util/concurrent/Callable<",
            "TT;>;>;)",
            "Ljava/util/List<",
            "Ljava/util/concurrent/Future<",
            "TT;>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0, p1}, Ljava/util/concurrent/ExecutorService;->invokeAll(Ljava/util/Collection;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public invokeAll(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/util/List;
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Ljava/util/concurrent/TimeUnit;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/util/concurrent/Callable<",
            "TT;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/concurrent/Future<",
            "TT;>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0, p1, p2, p3, p4}, Ljava/util/concurrent/ExecutorService;->invokeAll(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public invokeAny(Ljava/util/Collection;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/util/concurrent/Callable<",
            "TT;>;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0, p1}, Ljava/util/concurrent/ExecutorService;->invokeAny(Ljava/util/Collection;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public invokeAny(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Ljava/util/concurrent/TimeUnit;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/util/concurrent/Callable<",
            "TT;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0, p1, p2, p3, p4}, Ljava/util/concurrent/ExecutorService;->invokeAny(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public isShutdown()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isTerminated()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->isTerminated()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public shutdown()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 6
    return-void
.end method

.method public shutdownNow()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Runnable;",
            ")",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public submit(Ljava/lang/Runnable;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Runnable;",
            "TT;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0, p1, p2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;Ljava/lang/Object;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;
    .locals 1
    .param p1    # Ljava/util/concurrent/Callable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 3
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/executor/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

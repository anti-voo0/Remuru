.class public Landroidx/work/impl/background/systemalarm/f;
.super Ljava/lang/Object;
.source "DelayMetCommandHandler.java"

# interfaces
.implements Landroidx/work/impl/constraints/f;
.implements Landroidx/work/impl/utils/w0$a;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field private static final o:Ljava/lang/String;

.field private static final p:I = 0x0

.field private static final q:I = 0x1

.field private static final r:I = 0x2


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:I

.field private final c:Landroidx/work/impl/model/p;

.field private final d:Landroidx/work/impl/background/systemalarm/g;

.field private final e:Landroidx/work/impl/constraints/i;

.field private final f:Ljava/lang/Object;

.field private g:I

.field private final h:Ljava/util/concurrent/Executor;

.field private final i:Ljava/util/concurrent/Executor;

.field private j:Landroid/os/PowerManager$WakeLock;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:Z

.field private final l:Landroidx/work/impl/z;

.field private final m:Lkotlinx/coroutines/m0;

.field private volatile n:Lkotlinx/coroutines/m2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "DelayMetCommandHandler"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/work/impl/background/systemalarm/f;->o:Ljava/lang/String;

    .line 9
    return-void
.end method

.method constructor <init>(Landroid/content/Context;ILandroidx/work/impl/background/systemalarm/g;Landroidx/work/impl/z;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/work/impl/background/systemalarm/g;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroidx/work/impl/z;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "startId",
            "dispatcher",
            "startStopToken"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/background/systemalarm/f;->a:Landroid/content/Context;

    .line 6
    iput p2, p0, Landroidx/work/impl/background/systemalarm/f;->b:I

    .line 8
    iput-object p3, p0, Landroidx/work/impl/background/systemalarm/f;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 10
    invoke-virtual {p4}, Landroidx/work/impl/z;->a()Landroidx/work/impl/model/p;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 16
    iput-object p4, p0, Landroidx/work/impl/background/systemalarm/f;->l:Landroidx/work/impl/z;

    .line 18
    invoke-virtual {p3}, Landroidx/work/impl/background/systemalarm/g;->g()Landroidx/work/impl/c1;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroidx/work/impl/c1;->T()Landroidx/work/impl/constraints/trackers/n;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p3}, Landroidx/work/impl/background/systemalarm/g;->f()Landroidx/work/impl/utils/taskexecutor/b;

    .line 29
    move-result-object p2

    .line 30
    invoke-interface {p2}, Landroidx/work/impl/utils/taskexecutor/b;->d()Landroidx/work/impl/utils/taskexecutor/a;

    .line 33
    move-result-object p2

    .line 34
    iput-object p2, p0, Landroidx/work/impl/background/systemalarm/f;->h:Ljava/util/concurrent/Executor;

    .line 36
    invoke-virtual {p3}, Landroidx/work/impl/background/systemalarm/g;->f()Landroidx/work/impl/utils/taskexecutor/b;

    .line 39
    move-result-object p2

    .line 40
    invoke-interface {p2}, Landroidx/work/impl/utils/taskexecutor/b;->c()Ljava/util/concurrent/Executor;

    .line 43
    move-result-object p2

    .line 44
    iput-object p2, p0, Landroidx/work/impl/background/systemalarm/f;->i:Ljava/util/concurrent/Executor;

    .line 46
    invoke-virtual {p3}, Landroidx/work/impl/background/systemalarm/g;->f()Landroidx/work/impl/utils/taskexecutor/b;

    .line 49
    move-result-object p2

    .line 50
    invoke-interface {p2}, Landroidx/work/impl/utils/taskexecutor/b;->a()Lkotlinx/coroutines/m0;

    .line 53
    move-result-object p2

    .line 54
    iput-object p2, p0, Landroidx/work/impl/background/systemalarm/f;->m:Lkotlinx/coroutines/m0;

    .line 56
    new-instance p2, Landroidx/work/impl/constraints/i;

    .line 58
    invoke-direct {p2, p1}, Landroidx/work/impl/constraints/i;-><init>(Landroidx/work/impl/constraints/trackers/n;)V

    .line 61
    iput-object p2, p0, Landroidx/work/impl/background/systemalarm/f;->e:Landroidx/work/impl/constraints/i;

    .line 63
    const/4 p1, 0x0

    .line 64
    iput-boolean p1, p0, Landroidx/work/impl/background/systemalarm/f;->k:Z

    .line 66
    iput p1, p0, Landroidx/work/impl/background/systemalarm/f;->g:I

    .line 68
    new-instance p1, Ljava/lang/Object;

    .line 70
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 73
    iput-object p1, p0, Landroidx/work/impl/background/systemalarm/f;->f:Ljava/lang/Object;

    .line 75
    return-void
.end method

.method public static synthetic b(Landroidx/work/impl/background/systemalarm/f;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/work/impl/background/systemalarm/f;->i()V

    .line 4
    return-void
.end method

.method public static synthetic c(Landroidx/work/impl/background/systemalarm/f;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/work/impl/background/systemalarm/f;->h()V

    .line 4
    return-void
.end method

.method private d()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->f:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->n:Lkotlinx/coroutines/m2;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->n:Lkotlinx/coroutines/m2;

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-interface {v1, v2}, Lkotlinx/coroutines/m2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 19
    invoke-virtual {v1}, Landroidx/work/impl/background/systemalarm/g;->h()Landroidx/work/impl/utils/w0;

    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 25
    invoke-virtual {v1, v2}, Landroidx/work/impl/utils/w0;->d(Landroidx/work/impl/model/p;)V

    .line 28
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->j:Landroid/os/PowerManager$WakeLock;

    .line 30
    if-eqz v1, :cond_1

    .line 32
    invoke-virtual {v1}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 38
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 41
    move-result-object v1

    .line 42
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/f;->j:Landroid/os/PowerManager$WakeLock;

    .line 44
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 49
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->j:Landroid/os/PowerManager$WakeLock;

    .line 57
    invoke-virtual {v1}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 60
    :cond_1
    monitor-exit v0

    .line 61
    return-void

    .line 62
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    throw v1
.end method

.method private h()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/work/impl/background/systemalarm/f;->g:I

    .line 3
    if-nez v0, :cond_1

    .line 5
    const/4 v0, 0x1

    .line 6
    iput v0, p0, Landroidx/work/impl/background/systemalarm/f;->g:I

    .line 8
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 14
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 22
    invoke-virtual {v0}, Landroidx/work/impl/background/systemalarm/g;->e()Landroidx/work/impl/t;

    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->l:Landroidx/work/impl/z;

    .line 28
    invoke-virtual {v0, v1}, Landroidx/work/impl/t;->p(Landroidx/work/impl/z;)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 34
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 36
    invoke-virtual {v0}, Landroidx/work/impl/background/systemalarm/g;->h()Landroidx/work/impl/utils/w0;

    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 42
    const-wide/32 v2, 0x927c0

    .line 45
    invoke-virtual {v0, v1, v2, v3, p0}, Landroidx/work/impl/utils/w0;->c(Landroidx/work/impl/model/p;JLandroidx/work/impl/utils/w0$a;)V

    .line 48
    return-void

    .line 49
    :cond_0
    invoke-direct {p0}, Landroidx/work/impl/background/systemalarm/f;->d()V

    .line 52
    return-void

    .line 53
    :cond_1
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 59
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    return-void
.end method

.method private i()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/model/p;->f()Ljava/lang/String;

    .line 6
    iget v0, p0, Landroidx/work/impl/background/systemalarm/f;->g:I

    .line 8
    const/4 v1, 0x2

    .line 9
    if-ge v0, v1, :cond_1

    .line 11
    iput v1, p0, Landroidx/work/impl/background/systemalarm/f;->g:I

    .line 13
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->a:Landroid/content/Context;

    .line 22
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 24
    invoke-static {v0, v1}, Landroidx/work/impl/background/systemalarm/b;->g(Landroid/content/Context;Landroidx/work/impl/model/p;)Landroid/content/Intent;

    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->i:Ljava/util/concurrent/Executor;

    .line 30
    new-instance v2, Landroidx/work/impl/background/systemalarm/g$b;

    .line 32
    iget-object v3, p0, Landroidx/work/impl/background/systemalarm/f;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 34
    iget v4, p0, Landroidx/work/impl/background/systemalarm/f;->b:I

    .line 36
    invoke-direct {v2, v3, v0, v4}, Landroidx/work/impl/background/systemalarm/g$b;-><init>(Landroidx/work/impl/background/systemalarm/g;Landroid/content/Intent;I)V

    .line 39
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 42
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 44
    invoke-virtual {v0}, Landroidx/work/impl/background/systemalarm/g;->e()Landroidx/work/impl/t;

    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 50
    invoke-virtual {v1}, Landroidx/work/impl/model/p;->f()Ljava/lang/String;

    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Landroidx/work/impl/t;->l(Ljava/lang/String;)Z

    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_0

    .line 60
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->a:Landroid/content/Context;

    .line 69
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 71
    invoke-static {v0, v1}, Landroidx/work/impl/background/systemalarm/b;->f(Landroid/content/Context;Landroidx/work/impl/model/p;)Landroid/content/Intent;

    .line 74
    move-result-object v0

    .line 75
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->i:Ljava/util/concurrent/Executor;

    .line 77
    new-instance v2, Landroidx/work/impl/background/systemalarm/g$b;

    .line 79
    iget-object v3, p0, Landroidx/work/impl/background/systemalarm/f;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 81
    iget v4, p0, Landroidx/work/impl/background/systemalarm/f;->b:I

    .line 83
    invoke-direct {v2, v3, v0, v4}, Landroidx/work/impl/background/systemalarm/g$b;-><init>(Landroidx/work/impl/background/systemalarm/g;Landroid/content/Intent;I)V

    .line 86
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 89
    return-void

    .line 90
    :cond_0
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    return-void

    .line 98
    :cond_1
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    return-void
.end method


# virtual methods
.method public a(Landroidx/work/impl/model/p;)V
    .locals 1
    .param p1    # Landroidx/work/impl/model/p;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object p1, p0, Landroidx/work/impl/background/systemalarm/f;->h:Ljava/util/concurrent/Executor;

    .line 13
    new-instance v0, Landroidx/work/impl/background/systemalarm/d;

    .line 15
    invoke-direct {v0, p0}, Landroidx/work/impl/background/systemalarm/d;-><init>(Landroidx/work/impl/background/systemalarm/f;)V

    .line 18
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 21
    return-void
.end method

.method public e(Landroidx/work/impl/model/x;Landroidx/work/impl/constraints/b;)V
    .locals 0
    .param p1    # Landroidx/work/impl/model/x;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/constraints/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "workSpec",
            "state"
        }
    .end annotation

    .prologue
    .line 1
    instance-of p1, p2, Landroidx/work/impl/constraints/b$a;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/work/impl/background/systemalarm/f;->h:Ljava/util/concurrent/Executor;

    .line 7
    new-instance p2, Landroidx/work/impl/background/systemalarm/e;

    .line 9
    invoke-direct {p2, p0}, Landroidx/work/impl/background/systemalarm/e;-><init>(Landroidx/work/impl/background/systemalarm/f;)V

    .line 12
    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p1, p0, Landroidx/work/impl/background/systemalarm/f;->h:Ljava/util/concurrent/Executor;

    .line 18
    new-instance p2, Landroidx/work/impl/background/systemalarm/d;

    .line 20
    invoke-direct {p2, p0}, Landroidx/work/impl/background/systemalarm/d;-><init>(Landroidx/work/impl/background/systemalarm/f;)V

    .line 23
    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 26
    return-void
.end method

.method f()V
    .locals 4
    .annotation build Landroidx/annotation/n1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/model/p;->f()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->a:Landroid/content/Context;

    .line 9
    const-string v2, " ("

    .line 11
    invoke-static {v0, v2}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    move-result-object v2

    .line 15
    iget v3, p0, Landroidx/work/impl/background/systemalarm/f;->b:I

    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    const-string v3, ")"

    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object v2

    .line 29
    invoke-static {v1, v2}, Landroidx/work/impl/utils/p0;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->j:Landroid/os/PowerManager$WakeLock;

    .line 35
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 38
    move-result-object v1

    .line 39
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/f;->j:Landroid/os/PowerManager$WakeLock;

    .line 41
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->j:Landroid/os/PowerManager$WakeLock;

    .line 49
    invoke-virtual {v1}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 52
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 54
    invoke-virtual {v1}, Landroidx/work/impl/background/systemalarm/g;->g()Landroidx/work/impl/c1;

    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 65
    move-result-object v1

    .line 66
    invoke-interface {v1, v0}, Landroidx/work/impl/model/y;->G(Ljava/lang/String;)Landroidx/work/impl/model/x;

    .line 69
    move-result-object v0

    .line 70
    if-nez v0, :cond_0

    .line 72
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->h:Ljava/util/concurrent/Executor;

    .line 74
    new-instance v1, Landroidx/work/impl/background/systemalarm/d;

    .line 76
    invoke-direct {v1, p0}, Landroidx/work/impl/background/systemalarm/d;-><init>(Landroidx/work/impl/background/systemalarm/f;)V

    .line 79
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 82
    return-void

    .line 83
    :cond_0
    invoke-virtual {v0}, Landroidx/work/impl/model/x;->J()Z

    .line 86
    move-result v1

    .line 87
    iput-boolean v1, p0, Landroidx/work/impl/background/systemalarm/f;->k:Z

    .line 89
    if-nez v1, :cond_1

    .line 91
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->h:Ljava/util/concurrent/Executor;

    .line 100
    new-instance v1, Landroidx/work/impl/background/systemalarm/e;

    .line 102
    invoke-direct {v1, p0}, Landroidx/work/impl/background/systemalarm/e;-><init>(Landroidx/work/impl/background/systemalarm/f;)V

    .line 105
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 108
    return-void

    .line 109
    :cond_1
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->e:Landroidx/work/impl/constraints/i;

    .line 111
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/f;->m:Lkotlinx/coroutines/m0;

    .line 113
    invoke-static {v1, v0, v2, p0}, Landroidx/work/impl/constraints/j;->c(Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlinx/coroutines/m0;Landroidx/work/impl/constraints/f;)Lkotlinx/coroutines/m2;

    .line 116
    move-result-object v0

    .line 117
    iput-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->n:Lkotlinx/coroutines/m2;

    .line 119
    return-void
.end method

.method g(Z)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "needsReschedule"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 7
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-direct {p0}, Landroidx/work/impl/background/systemalarm/f;->d()V

    .line 16
    if-eqz p1, :cond_0

    .line 18
    iget-object p1, p0, Landroidx/work/impl/background/systemalarm/f;->a:Landroid/content/Context;

    .line 20
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->c:Landroidx/work/impl/model/p;

    .line 22
    invoke-static {p1, v0}, Landroidx/work/impl/background/systemalarm/b;->f(Landroid/content/Context;Landroidx/work/impl/model/p;)Landroid/content/Intent;

    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->i:Ljava/util/concurrent/Executor;

    .line 28
    new-instance v1, Landroidx/work/impl/background/systemalarm/g$b;

    .line 30
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/f;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 32
    iget v3, p0, Landroidx/work/impl/background/systemalarm/f;->b:I

    .line 34
    invoke-direct {v1, v2, p1, v3}, Landroidx/work/impl/background/systemalarm/g$b;-><init>(Landroidx/work/impl/background/systemalarm/g;Landroid/content/Intent;I)V

    .line 37
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 40
    :cond_0
    iget-boolean p1, p0, Landroidx/work/impl/background/systemalarm/f;->k:Z

    .line 42
    if-eqz p1, :cond_1

    .line 44
    iget-object p1, p0, Landroidx/work/impl/background/systemalarm/f;->a:Landroid/content/Context;

    .line 46
    invoke-static {p1}, Landroidx/work/impl/background/systemalarm/b;->a(Landroid/content/Context;)Landroid/content/Intent;

    .line 49
    move-result-object p1

    .line 50
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/f;->i:Ljava/util/concurrent/Executor;

    .line 52
    new-instance v1, Landroidx/work/impl/background/systemalarm/g$b;

    .line 54
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/f;->d:Landroidx/work/impl/background/systemalarm/g;

    .line 56
    iget v3, p0, Landroidx/work/impl/background/systemalarm/f;->b:I

    .line 58
    invoke-direct {v1, v2, p1, v3}, Landroidx/work/impl/background/systemalarm/g$b;-><init>(Landroidx/work/impl/background/systemalarm/g;Landroid/content/Intent;I)V

    .line 61
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 64
    :cond_1
    return-void
.end method

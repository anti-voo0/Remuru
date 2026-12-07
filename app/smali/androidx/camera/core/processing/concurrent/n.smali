.class public Landroidx/camera/core/processing/concurrent/n;
.super Ljava/lang/Object;
.source "DualSurfaceProcessor.java"

# interfaces
.implements Landroidx/camera/core/processing/r0;
.implements Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/processing/concurrent/n$a;
    }
.end annotation


# static fields
.field private static final k:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/camera/core/processing/concurrent/c;

.field final b:Landroid/os/HandlerThread;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private final c:Ljava/util/concurrent/Executor;

.field final d:Landroid/os/Handler;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private e:I

.field private f:Z

.field private final g:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final h:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/camera/core/g3;",
            "Landroid/view/Surface;",
            ">;"
        }
    .end annotation
.end field

.field private i:Landroid/graphics/SurfaceTexture;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Landroid/graphics/SurfaceTexture;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DualSurfaceProcessor"

    sput-object v0, Landroidx/camera/core/processing/concurrent/n;->k:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroidx/camera/core/m0;Landroidx/camera/core/i2;Landroidx/camera/core/i2;)V
    .locals 1
    .param p1    # Landroidx/camera/core/m0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/i2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/camera/core/i2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-direct {p0, p1, v0, p2, p3}, Landroidx/camera/core/processing/concurrent/n;-><init>(Landroidx/camera/core/m0;Ljava/util/Map;Landroidx/camera/core/i2;Landroidx/camera/core/i2;)V

    return-void
.end method

.method constructor <init>(Landroidx/camera/core/m0;Ljava/util/Map;Landroidx/camera/core/i2;Landroidx/camera/core/i2;)V
    .locals 2
    .param p1    # Landroidx/camera/core/m0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/camera/core/i2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroidx/camera/core/i2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/m0;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/processing/util/f$e;",
            "Landroidx/camera/core/processing/c0;",
            ">;",
            "Landroidx/camera/core/i2;",
            "Landroidx/camera/core/i2;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Landroidx/camera/core/processing/concurrent/n;->e:I

    .line 4
    iput-boolean v0, p0, Landroidx/camera/core/processing/concurrent/n;->f:Z

    .line 5
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Landroidx/camera/core/processing/concurrent/n;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->h:Ljava/util/Map;

    .line 7
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "GL Thread"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->b:Landroid/os/HandlerThread;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 9
    new-instance v1, Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Landroidx/camera/core/processing/concurrent/n;->d:Landroid/os/Handler;

    .line 10
    invoke-static {v1}, Landroidx/camera/core/impl/utils/executor/c;->h(Landroid/os/Handler;)Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    iput-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->c:Ljava/util/concurrent/Executor;

    .line 11
    new-instance v0, Landroidx/camera/core/processing/concurrent/c;

    invoke-direct {v0, p3, p4}, Landroidx/camera/core/processing/concurrent/c;-><init>(Landroidx/camera/core/i2;Landroidx/camera/core/i2;)V

    iput-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->a:Landroidx/camera/core/processing/concurrent/c;

    .line 12
    :try_start_0
    invoke-direct {p0, p1, p2}, Landroidx/camera/core/processing/concurrent/n;->p(Landroidx/camera/core/m0;Ljava/util/Map;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 13
    invoke-virtual {p0}, Landroidx/camera/core/processing/concurrent/n;->release()V

    .line 14
    throw p1
.end method

.method public static synthetic d(Landroidx/camera/core/processing/concurrent/n;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/camera/core/processing/concurrent/n;->f:Z

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 12
    return-void
.end method

.method public static synthetic e()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic f(Landroidx/camera/core/processing/concurrent/n;Landroid/graphics/SurfaceTexture;Landroid/view/Surface;Landroidx/camera/core/r3$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p3}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V

    .line 8
    invoke-virtual {p1}, Landroid/graphics/SurfaceTexture;->release()V

    .line 11
    invoke-virtual {p2}, Landroid/view/Surface;->release()V

    .line 14
    iget p1, p0, Landroidx/camera/core/processing/concurrent/n;->e:I

    .line 16
    add-int/lit8 p1, p1, -0x1

    .line 18
    iput p1, p0, Landroidx/camera/core/processing/concurrent/n;->e:I

    .line 20
    invoke-direct {p0}, Landroidx/camera/core/processing/concurrent/n;->m()V

    .line 23
    return-void
.end method

.method public static synthetic g(Landroidx/camera/core/processing/concurrent/n;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/camera/core/processing/concurrent/n;->f:Z

    .line 4
    invoke-direct {p0}, Landroidx/camera/core/processing/concurrent/n;->m()V

    .line 7
    return-void
.end method

.method public static synthetic h(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/g3;Landroidx/camera/core/g3$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-interface {p1}, Landroidx/camera/core/g3;->close()V

    .line 7
    iget-object p2, p0, Landroidx/camera/core/processing/concurrent/n;->h:Ljava/util/Map;

    .line 9
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroid/view/Surface;

    .line 15
    if-eqz p1, :cond_0

    .line 17
    iget-object p0, p0, Landroidx/camera/core/processing/concurrent/n;->a:Landroidx/camera/core/processing/concurrent/c;

    .line 19
    invoke-virtual {p0, p1}, Landroidx/camera/core/processing/z;->s(Landroid/view/Surface;)V

    .line 22
    :cond_0
    return-void
.end method

.method public static synthetic i(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/g3;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->c:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/core/processing/concurrent/j;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/camera/core/processing/concurrent/j;-><init>(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/g3;)V

    .line 8
    invoke-interface {p1, v0, v1}, Landroidx/camera/core/g3;->V3(Ljava/util/concurrent/Executor;Landroidx/core/util/e;)Landroid/view/Surface;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Landroidx/camera/core/processing/concurrent/n;->a:Landroidx/camera/core/processing/concurrent/c;

    .line 14
    invoke-virtual {v1, v0}, Landroidx/camera/core/processing/z;->k(Landroid/view/Surface;)V

    .line 17
    iget-object p0, p0, Landroidx/camera/core/processing/concurrent/n;->h:Ljava/util/Map;

    .line 19
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    return-void
.end method

.method public static synthetic j(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/r3;)V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/core/processing/concurrent/n;->e:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Landroidx/camera/core/processing/concurrent/n;->e:I

    .line 7
    new-instance v0, Landroid/graphics/SurfaceTexture;

    .line 9
    iget-object v1, p0, Landroidx/camera/core/processing/concurrent/n;->a:Landroidx/camera/core/processing/concurrent/c;

    .line 11
    invoke-virtual {p1}, Landroidx/camera/core/r3;->s()Z

    .line 14
    move-result v2

    .line 15
    invoke-virtual {v1, v2}, Landroidx/camera/core/processing/concurrent/c;->u(Z)I

    .line 18
    move-result v1

    .line 19
    invoke-direct {v0, v1}, Landroid/graphics/SurfaceTexture;-><init>(I)V

    .line 22
    invoke-virtual {p1}, Landroidx/camera/core/r3;->p()Landroid/util/Size;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Landroid/util/Size;->getWidth()I

    .line 29
    move-result v1

    .line 30
    invoke-virtual {p1}, Landroidx/camera/core/r3;->p()Landroid/util/Size;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Landroid/util/Size;->getHeight()I

    .line 37
    move-result v2

    .line 38
    invoke-virtual {v0, v1, v2}, Landroid/graphics/SurfaceTexture;->setDefaultBufferSize(II)V

    .line 41
    new-instance v1, Landroid/view/Surface;

    .line 43
    invoke-direct {v1, v0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 46
    iget-object v2, p0, Landroidx/camera/core/processing/concurrent/n;->c:Ljava/util/concurrent/Executor;

    .line 48
    new-instance v3, Landroidx/camera/core/processing/concurrent/l;

    .line 50
    invoke-direct {v3, p0, v0, v1}, Landroidx/camera/core/processing/concurrent/l;-><init>(Landroidx/camera/core/processing/concurrent/n;Landroid/graphics/SurfaceTexture;Landroid/view/Surface;)V

    .line 53
    invoke-virtual {p1, v1, v2, v3}, Landroidx/camera/core/r3;->u(Landroid/view/Surface;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V

    .line 56
    invoke-virtual {p1}, Landroidx/camera/core/r3;->s()Z

    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_0

    .line 62
    iput-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->i:Landroid/graphics/SurfaceTexture;

    .line 64
    return-void

    .line 65
    :cond_0
    iput-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->j:Landroid/graphics/SurfaceTexture;

    .line 67
    iget-object p1, p0, Landroidx/camera/core/processing/concurrent/n;->d:Landroid/os/Handler;

    .line 69
    invoke-virtual {v0, p0, p1}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;Landroid/os/Handler;)V

    .line 72
    return-void
.end method

.method public static synthetic k(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/m0;Ljava/util/Map;Landroidx/concurrent/futures/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    iget-object p0, p0, Landroidx/camera/core/processing/concurrent/n;->a:Landroidx/camera/core/processing/concurrent/c;

    .line 6
    invoke-virtual {p0, p1, p2}, Landroidx/camera/core/processing/concurrent/c;->i(Landroidx/camera/core/m0;Ljava/util/Map;)Landroidx/camera/core/processing/util/g;

    .line 9
    const/4 p0, 0x0

    .line 10
    invoke-virtual {p3, p0}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-void

    .line 14
    :catch_0
    move-exception p0

    .line 15
    invoke-virtual {p3, p0}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 18
    return-void
.end method

.method public static synthetic l(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/m0;Ljava/util/Map;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/camera/core/processing/concurrent/h;

    .line 6
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/camera/core/processing/concurrent/h;-><init>(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/m0;Ljava/util/Map;Landroidx/concurrent/futures/d$a;)V

    .line 9
    invoke-direct {p0, v0}, Landroidx/camera/core/processing/concurrent/n;->n(Ljava/lang/Runnable;)V

    .line 12
    const-string p0, "Init GlRenderer"

    .line 14
    return-object p0
.end method

.method private m()V
    .locals 2
    .annotation build Landroidx/annotation/n1;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/core/processing/concurrent/n;->f:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget v0, p0, Landroidx/camera/core/processing/concurrent/n;->e:I

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->h:Ljava/util/Map;

    .line 11
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    move-result-object v0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroidx/camera/core/g3;

    .line 31
    invoke-interface {v1}, Landroidx/camera/core/g3;->close()V

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->h:Ljava/util/Map;

    .line 37
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 40
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->a:Landroidx/camera/core/processing/concurrent/c;

    .line 42
    invoke-virtual {v0}, Landroidx/camera/core/processing/concurrent/c;->l()V

    .line 45
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->b:Landroid/os/HandlerThread;

    .line 47
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 50
    :cond_1
    return-void
.end method

.method private n(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/camera2/internal/p;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-direct {p0, p1, v0}, Landroidx/camera/core/processing/concurrent/n;->o(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 9
    return-void
.end method

.method private o(Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 2
    .param p1    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->c:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/core/processing/concurrent/k;

    .line 5
    invoke-direct {v1, p0, p2, p1}, Landroidx/camera/core/processing/concurrent/k;-><init>(Landroidx/camera/core/processing/concurrent/n;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return-void

    .line 12
    :catch_0
    move-exception p1

    .line 13
    const-string v0, "DualSurfaceProcessor"

    .line 15
    const-string v1, "Unable to executor runnable"

    .line 17
    invoke-static {v0, v1, p1}, Landroidx/camera/core/j2;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 23
    return-void
.end method

.method private p(Landroidx/camera/core/m0;Ljava/util/Map;)V
    .locals 1
    .param p1    # Landroidx/camera/core/m0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/m0;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/processing/util/f$e;",
            "Landroidx/camera/core/processing/c0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/processing/concurrent/g;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/camera/core/processing/concurrent/g;-><init>(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/m0;Ljava/util/Map;)V

    .line 6
    invoke-static {v0}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-void

    .line 14
    :catch_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :catch_1
    move-exception p1

    .line 17
    :goto_0
    instance-of p2, p1, Ljava/util/concurrent/ExecutionException;

    .line 19
    if-eqz p2, :cond_0

    .line 21
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 24
    move-result-object p1

    .line 25
    :cond_0
    instance-of p2, p1, Ljava/lang/RuntimeException;

    .line 27
    if-eqz p2, :cond_1

    .line 29
    check-cast p1, Ljava/lang/RuntimeException;

    .line 31
    throw p1

    .line 32
    :cond_1
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 34
    const-string v0, "Failed to create DefaultSurfaceProcessor"

    .line 36
    invoke-direct {p2, v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    throw p2
.end method

.method private static synthetic q()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public b(Landroidx/camera/core/r3;)V
    .locals 2
    .param p1    # Landroidx/camera/core/r3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/camera/core/ProcessingException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p1}, Landroidx/camera/core/r3;->x()Z

    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Landroidx/camera/core/processing/concurrent/f;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/camera/core/processing/concurrent/f;-><init>(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/r3;)V

    .line 18
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    new-instance v1, Landroidx/camera/core/processing/e;

    .line 23
    invoke-direct {v1, p1}, Landroidx/camera/core/processing/e;-><init>(Landroidx/camera/core/r3;)V

    .line 26
    invoke-direct {p0, v0, v1}, Landroidx/camera/core/processing/concurrent/n;->o(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 29
    return-void
.end method

.method public c(Landroidx/camera/core/g3;)V
    .locals 2
    .param p1    # Landroidx/camera/core/g3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/camera/core/ProcessingException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {p1}, Landroidx/camera/core/g3;->close()V

    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Landroidx/camera/core/processing/concurrent/i;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/camera/core/processing/concurrent/i;-><init>(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/g3;)V

    .line 18
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    new-instance v1, Landroidx/camera/core/processing/p;

    .line 23
    invoke-direct {v1, p1}, Landroidx/camera/core/processing/p;-><init>(Landroidx/camera/core/g3;)V

    .line 26
    invoke-direct {p0, v0, v1}, Landroidx/camera/core/processing/concurrent/n;->o(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 29
    return-void
.end method

.method public onFrameAvailable(Landroid/graphics/SurfaceTexture;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->i:Landroid/graphics/SurfaceTexture;

    .line 12
    if-eqz v0, :cond_3

    .line 14
    iget-object v1, p0, Landroidx/camera/core/processing/concurrent/n;->j:Landroid/graphics/SurfaceTexture;

    .line 16
    if-nez v1, :cond_1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->updateTexImage()V

    .line 22
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->j:Landroid/graphics/SurfaceTexture;

    .line 24
    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->updateTexImage()V

    .line 27
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->h:Ljava/util/Map;

    .line 29
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 36
    move-result-object v1

    .line 37
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_3

    .line 43
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Ljava/util/Map$Entry;

    .line 49
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 52
    move-result-object v2

    .line 53
    move-object v6, v2

    .line 54
    check-cast v6, Landroid/view/Surface;

    .line 56
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 59
    move-result-object v0

    .line 60
    move-object v7, v0

    .line 61
    check-cast v7, Landroidx/camera/core/g3;

    .line 63
    invoke-interface {v7}, Landroidx/camera/core/g3;->getFormat()I

    .line 66
    move-result v0

    .line 67
    const/16 v2, 0x22

    .line 69
    if-ne v0, v2, :cond_2

    .line 71
    :try_start_0
    iget-object v3, p0, Landroidx/camera/core/processing/concurrent/n;->a:Landroidx/camera/core/processing/concurrent/c;

    .line 73
    invoke-virtual {p1}, Landroid/graphics/SurfaceTexture;->getTimestamp()J

    .line 76
    move-result-wide v4

    .line 77
    iget-object v8, p0, Landroidx/camera/core/processing/concurrent/n;->i:Landroid/graphics/SurfaceTexture;

    .line 79
    iget-object v9, p0, Landroidx/camera/core/processing/concurrent/n;->j:Landroid/graphics/SurfaceTexture;

    .line 81
    invoke-virtual/range {v3 .. v9}, Landroidx/camera/core/processing/concurrent/c;->w(JLandroid/view/Surface;Landroidx/camera/core/g3;Landroid/graphics/SurfaceTexture;Landroid/graphics/SurfaceTexture;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    goto :goto_0

    .line 85
    :catch_0
    move-exception v0

    .line 86
    const-string v2, "DualSurfaceProcessor"

    .line 88
    const-string v3, "Failed to render with OpenGL."

    .line 90
    invoke-static {v2, v3, v0}, Landroidx/camera/core/j2;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 93
    goto :goto_0

    .line 94
    :cond_3
    :goto_1
    return-void
.end method

.method public release()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/n;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Landroidx/camera/core/processing/concurrent/e;

    .line 13
    invoke-direct {v0, p0}, Landroidx/camera/core/processing/concurrent/e;-><init>(Landroidx/camera/core/processing/concurrent/n;)V

    .line 16
    invoke-direct {p0, v0}, Landroidx/camera/core/processing/concurrent/n;->n(Ljava/lang/Runnable;)V

    .line 19
    return-void
.end method

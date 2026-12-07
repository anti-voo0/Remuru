.class public Landroidx/camera/core/processing/s;
.super Ljava/lang/Object;
.source "DefaultSurfaceProcessor.java"

# interfaces
.implements Landroidx/camera/core/processing/r0;
.implements Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/processing/s$b;,
        Landroidx/camera/core/processing/s$a;
    }
.end annotation


# static fields
.field private static final l:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/camera/core/processing/z;

.field final b:Landroid/os/HandlerThread;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private final c:Ljava/util/concurrent/Executor;

.field final d:Landroid/os/Handler;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private final e:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final f:[F

.field private final g:[F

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

.field private i:I

.field private j:Z

.field private final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/processing/s$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DefaultSurfaceProcessor"

    sput-object v0, Landroidx/camera/core/processing/s;->l:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroidx/camera/core/m0;)V
    .locals 1
    .param p1    # Landroidx/camera/core/m0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-direct {p0, p1, v0}, Landroidx/camera/core/processing/s;-><init>(Landroidx/camera/core/m0;Ljava/util/Map;)V

    return-void
.end method

.method constructor <init>(Landroidx/camera/core/m0;Ljava/util/Map;)V
    .locals 3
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
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Landroidx/camera/core/processing/s;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/16 v0, 0x10

    .line 4
    new-array v2, v0, [F

    iput-object v2, p0, Landroidx/camera/core/processing/s;->f:[F

    .line 5
    new-array v0, v0, [F

    iput-object v0, p0, Landroidx/camera/core/processing/s;->g:[F

    .line 6
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Landroidx/camera/core/processing/s;->h:Ljava/util/Map;

    .line 7
    iput v1, p0, Landroidx/camera/core/processing/s;->i:I

    .line 8
    iput-boolean v1, p0, Landroidx/camera/core/processing/s;->j:Z

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/camera/core/processing/s;->k:Ljava/util/List;

    .line 10
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "GL Thread"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Landroidx/camera/core/processing/s;->b:Landroid/os/HandlerThread;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    new-instance v1, Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Landroidx/camera/core/processing/s;->d:Landroid/os/Handler;

    .line 13
    invoke-static {v1}, Landroidx/camera/core/impl/utils/executor/c;->h(Landroid/os/Handler;)Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    iput-object v0, p0, Landroidx/camera/core/processing/s;->c:Ljava/util/concurrent/Executor;

    .line 14
    new-instance v0, Landroidx/camera/core/processing/z;

    invoke-direct {v0}, Landroidx/camera/core/processing/z;-><init>()V

    iput-object v0, p0, Landroidx/camera/core/processing/s;->a:Landroidx/camera/core/processing/z;

    .line 15
    :try_start_0
    invoke-direct {p0, p1, p2}, Landroidx/camera/core/processing/s;->v(Landroidx/camera/core/m0;Ljava/util/Map;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 16
    invoke-virtual {p0}, Landroidx/camera/core/processing/s;->release()V

    .line 17
    throw p1
.end method

.method public static synthetic d(Landroidx/camera/core/processing/s;Landroidx/camera/core/processing/s$b;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/camera/core/processing/s;->k:Ljava/util/List;

    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public static synthetic e(Landroidx/camera/core/processing/s;Landroidx/camera/core/r3;Landroid/graphics/SurfaceTexture;Landroid/view/Surface;Landroidx/camera/core/r3$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p1}, Landroidx/camera/core/r3;->k()V

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p2, p1}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V

    .line 11
    invoke-virtual {p2}, Landroid/graphics/SurfaceTexture;->release()V

    .line 14
    invoke-virtual {p3}, Landroid/view/Surface;->release()V

    .line 17
    iget p1, p0, Landroidx/camera/core/processing/s;->i:I

    .line 19
    add-int/lit8 p1, p1, -0x1

    .line 21
    iput p1, p0, Landroidx/camera/core/processing/s;->i:I

    .line 23
    invoke-direct {p0}, Landroidx/camera/core/processing/s;->q()V

    .line 26
    return-void
.end method

.method public static synthetic f(Landroidx/camera/core/processing/s;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/camera/core/processing/s;->j:Z

    .line 4
    invoke-direct {p0}, Landroidx/camera/core/processing/s;->q()V

    .line 7
    return-void
.end method

.method public static synthetic g(Landroidx/camera/core/processing/s;Landroidx/camera/core/m0;Ljava/util/Map;Landroidx/concurrent/futures/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    iget-object p0, p0, Landroidx/camera/core/processing/s;->a:Landroidx/camera/core/processing/z;

    .line 6
    invoke-virtual {p0, p1, p2}, Landroidx/camera/core/processing/z;->i(Landroidx/camera/core/m0;Ljava/util/Map;)Landroidx/camera/core/processing/util/g;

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

.method public static h(Landroidx/camera/core/processing/s;IILandroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/camera/core/processing/a;

    .line 6
    invoke-direct {v0, p1, p2, p3}, Landroidx/camera/core/processing/a;-><init>(IILandroidx/concurrent/futures/d$a;)V

    .line 9
    new-instance p1, Landroidx/camera/core/processing/d;

    .line 11
    invoke-direct {p1, p0, v0}, Landroidx/camera/core/processing/d;-><init>(Landroidx/camera/core/processing/s;Landroidx/camera/core/processing/s$b;)V

    .line 14
    new-instance p2, Landroidx/camera/core/processing/i;

    .line 16
    invoke-direct {p2, p3}, Landroidx/camera/core/processing/i;-><init>(Landroidx/concurrent/futures/d$a;)V

    .line 19
    invoke-direct {p0, p1, p2}, Landroidx/camera/core/processing/s;->s(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 22
    const-string p0, "DefaultSurfaceProcessor#snapshot"

    .line 24
    return-object p0
.end method

.method public static synthetic i(Landroidx/camera/core/processing/s;Landroidx/camera/core/r3;Landroidx/camera/core/r3$h;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget-object v0, Landroidx/camera/core/processing/util/f$e;->DEFAULT:Landroidx/camera/core/processing/util/f$e;

    .line 6
    invoke-virtual {p1}, Landroidx/camera/core/r3;->n()Landroidx/camera/core/m0;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroidx/camera/core/m0;->d()Z

    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 16
    invoke-virtual {p2}, Landroidx/camera/core/r3$h;->e()Z

    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 22
    sget-object v0, Landroidx/camera/core/processing/util/f$e;->YUV:Landroidx/camera/core/processing/util/f$e;

    .line 24
    :cond_0
    iget-object p0, p0, Landroidx/camera/core/processing/s;->a:Landroidx/camera/core/processing/z;

    .line 26
    invoke-virtual {p0, v0}, Landroidx/camera/core/processing/z;->p(Landroidx/camera/core/processing/util/f$e;)V

    .line 29
    return-void
.end method

.method public static synthetic j(Landroidx/camera/core/processing/s;Landroidx/camera/core/g3;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/s;->c:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/core/processing/j;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/camera/core/processing/j;-><init>(Landroidx/camera/core/processing/s;Landroidx/camera/core/g3;)V

    .line 8
    invoke-interface {p1, v0, v1}, Landroidx/camera/core/g3;->V3(Ljava/util/concurrent/Executor;Landroidx/core/util/e;)Landroid/view/Surface;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Landroidx/camera/core/processing/s;->a:Landroidx/camera/core/processing/z;

    .line 14
    invoke-virtual {v1, v0}, Landroidx/camera/core/processing/z;->k(Landroid/view/Surface;)V

    .line 17
    iget-object p0, p0, Landroidx/camera/core/processing/s;->h:Ljava/util/Map;

    .line 19
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    return-void
.end method

.method public static synthetic k(Landroidx/camera/core/processing/s;Landroidx/camera/core/g3;Landroidx/camera/core/g3$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-interface {p1}, Landroidx/camera/core/g3;->close()V

    .line 7
    iget-object p2, p0, Landroidx/camera/core/processing/s;->h:Ljava/util/Map;

    .line 9
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroid/view/Surface;

    .line 15
    if-eqz p1, :cond_0

    .line 17
    iget-object p0, p0, Landroidx/camera/core/processing/s;->a:Landroidx/camera/core/processing/z;

    .line 19
    invoke-virtual {p0, p1}, Landroidx/camera/core/processing/z;->s(Landroid/view/Surface;)V

    .line 22
    :cond_0
    return-void
.end method

.method public static synthetic l(Landroidx/camera/core/processing/s;Landroidx/camera/core/m0;Ljava/util/Map;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/camera/core/processing/n;

    .line 6
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/camera/core/processing/n;-><init>(Landroidx/camera/core/processing/s;Landroidx/camera/core/m0;Ljava/util/Map;Landroidx/concurrent/futures/d$a;)V

    .line 9
    invoke-direct {p0, v0}, Landroidx/camera/core/processing/s;->r(Ljava/lang/Runnable;)V

    .line 12
    const-string p0, "Init GlRenderer"

    .line 14
    return-object p0
.end method

.method public static synthetic m()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic n(Landroidx/concurrent/futures/d$a;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Exception;

    .line 3
    const-string v1, "Failed to snapshot: OpenGLRenderer not ready."

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0, v0}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 11
    return-void
.end method

.method public static synthetic o(Landroidx/camera/core/processing/s;Landroidx/camera/core/r3;)V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/core/processing/s;->i:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Landroidx/camera/core/processing/s;->i:I

    .line 7
    new-instance v0, Landroid/graphics/SurfaceTexture;

    .line 9
    iget-object v1, p0, Landroidx/camera/core/processing/s;->a:Landroidx/camera/core/processing/z;

    .line 11
    invoke-virtual {v1}, Landroidx/camera/core/processing/z;->g()I

    .line 14
    move-result v1

    .line 15
    invoke-direct {v0, v1}, Landroid/graphics/SurfaceTexture;-><init>(I)V

    .line 18
    invoke-virtual {p1}, Landroidx/camera/core/r3;->p()Landroid/util/Size;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Landroid/util/Size;->getWidth()I

    .line 25
    move-result v1

    .line 26
    invoke-virtual {p1}, Landroidx/camera/core/r3;->p()Landroid/util/Size;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Landroid/util/Size;->getHeight()I

    .line 33
    move-result v2

    .line 34
    invoke-virtual {v0, v1, v2}, Landroid/graphics/SurfaceTexture;->setDefaultBufferSize(II)V

    .line 37
    new-instance v1, Landroid/view/Surface;

    .line 39
    invoke-direct {v1, v0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 42
    iget-object v2, p0, Landroidx/camera/core/processing/s;->c:Ljava/util/concurrent/Executor;

    .line 44
    new-instance v3, Landroidx/camera/core/processing/k;

    .line 46
    invoke-direct {v3, p0, p1}, Landroidx/camera/core/processing/k;-><init>(Landroidx/camera/core/processing/s;Landroidx/camera/core/r3;)V

    .line 49
    invoke-virtual {p1, v2, v3}, Landroidx/camera/core/r3;->v(Ljava/util/concurrent/Executor;Landroidx/camera/core/r3$i;)V

    .line 52
    iget-object v2, p0, Landroidx/camera/core/processing/s;->c:Ljava/util/concurrent/Executor;

    .line 54
    new-instance v3, Landroidx/camera/core/processing/l;

    .line 56
    invoke-direct {v3, p0, p1, v0, v1}, Landroidx/camera/core/processing/l;-><init>(Landroidx/camera/core/processing/s;Landroidx/camera/core/r3;Landroid/graphics/SurfaceTexture;Landroid/view/Surface;)V

    .line 59
    invoke-virtual {p1, v1, v2, v3}, Landroidx/camera/core/r3;->u(Landroid/view/Surface;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V

    .line 62
    iget-object p1, p0, Landroidx/camera/core/processing/s;->d:Landroid/os/Handler;

    .line 64
    invoke-virtual {v0, p0, p1}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;Landroid/os/Handler;)V

    .line 67
    return-void
.end method

.method public static synthetic p(Landroidx/camera/core/processing/s;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/camera/core/processing/s;->j:Z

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

.method private q()V
    .locals 4
    .annotation build Landroidx/annotation/n1;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/core/processing/s;->j:Z

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget v0, p0, Landroidx/camera/core/processing/s;->i:I

    .line 7
    if-nez v0, :cond_2

    .line 9
    iget-object v0, p0, Landroidx/camera/core/processing/s;->h:Ljava/util/Map;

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
    iget-object v0, p0, Landroidx/camera/core/processing/s;->k:Ljava/util/List;

    .line 37
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    move-result-object v0

    .line 41
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_1

    .line 47
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Landroidx/camera/core/processing/s$b;

    .line 53
    invoke-virtual {v1}, Landroidx/camera/core/processing/s$b;->a()Landroidx/concurrent/futures/d$a;

    .line 56
    move-result-object v1

    .line 57
    new-instance v2, Ljava/lang/Exception;

    .line 59
    const-string v3, "Failed to snapshot: DefaultSurfaceProcessor is released."

    .line 61
    invoke-direct {v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 64
    invoke-virtual {v1, v2}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    iget-object v0, p0, Landroidx/camera/core/processing/s;->h:Ljava/util/Map;

    .line 70
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 73
    iget-object v0, p0, Landroidx/camera/core/processing/s;->a:Landroidx/camera/core/processing/z;

    .line 75
    invoke-virtual {v0}, Landroidx/camera/core/processing/z;->l()V

    .line 78
    iget-object v0, p0, Landroidx/camera/core/processing/s;->b:Landroid/os/HandlerThread;

    .line 80
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 83
    :cond_2
    return-void
.end method

.method private r(Ljava/lang/Runnable;)V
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
    invoke-direct {p0, p1, v0}, Landroidx/camera/core/processing/s;->s(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 9
    return-void
.end method

.method private s(Ljava/lang/Runnable;Ljava/lang/Runnable;)V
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
    iget-object v0, p0, Landroidx/camera/core/processing/s;->c:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/core/processing/f;

    .line 5
    invoke-direct {v1, p0, p2, p1}, Landroidx/camera/core/processing/f;-><init>(Landroidx/camera/core/processing/s;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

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
    const-string v0, "DefaultSurfaceProcessor"

    .line 15
    const-string v1, "Unable to executor runnable"

    .line 17
    invoke-static {v0, v1, p1}, Landroidx/camera/core/j2;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 23
    return-void
.end method

.method private t(Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/s;->k:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/camera/core/processing/s$b;

    .line 19
    invoke-virtual {v1}, Landroidx/camera/core/processing/s$b;->a()Landroidx/concurrent/futures/d$a;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1, p1}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Landroidx/camera/core/processing/s;->k:Ljava/util/List;

    .line 29
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 32
    return-void
.end method

.method private u(Landroid/util/Size;[FI)Landroid/graphics/Bitmap;
    .locals 2
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # [F
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, [F->clone()Ljava/lang/Object;

    .line 4
    move-result-object p2

    .line 5
    check-cast p2, [F

    .line 7
    int-to-float v0, p3

    .line 8
    const/high16 v1, 0x3f000000    # 0.5f

    .line 10
    invoke-static {p2, v0, v1, v1}, Landroidx/camera/core/impl/utils/r;->d([FFFF)V

    .line 13
    invoke-static {p2, v1}, Landroidx/camera/core/impl/utils/r;->e([FF)V

    .line 16
    invoke-static {p1, p3}, Landroidx/camera/core/impl/utils/y;->v(Landroid/util/Size;I)Landroid/util/Size;

    .line 19
    move-result-object p1

    .line 20
    iget-object p3, p0, Landroidx/camera/core/processing/s;->a:Landroidx/camera/core/processing/z;

    .line 22
    invoke-virtual {p3, p1, p2}, Landroidx/camera/core/processing/z;->q(Landroid/util/Size;[F)Landroid/graphics/Bitmap;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method private v(Landroidx/camera/core/m0;Ljava/util/Map;)V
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
    new-instance v0, Landroidx/camera/core/processing/m;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/camera/core/processing/m;-><init>(Landroidx/camera/core/processing/s;Landroidx/camera/core/m0;Ljava/util/Map;)V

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

.method private static synthetic w()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private x(Lkotlin/Triple;)V
    .locals 10
    .param p1    # Lkotlin/Triple;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/n1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Triple<",
            "Landroid/view/Surface;",
            "Landroid/util/Size;",
            "[F>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/s;->k:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto/16 :goto_5

    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 13
    new-instance p1, Ljava/lang/Exception;

    .line 15
    const-string v0, "Failed to snapshot: no JPEG Surface."

    .line 17
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-direct {p0, p1}, Landroidx/camera/core/processing/s;->t(Ljava/lang/Throwable;)V

    .line 23
    return-void

    .line 24
    :cond_1
    :try_start_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 26
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    :try_start_1
    iget-object v1, p0, Landroidx/camera/core/processing/s;->k:Ljava/util/List;

    .line 31
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 34
    move-result-object v1

    .line 35
    const/4 v2, -0x1

    .line 36
    const/4 v3, 0x0

    .line 37
    move v4, v2

    .line 38
    move v6, v4

    .line 39
    move-object v5, v3

    .line 40
    move-object v7, v5

    .line 41
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    move-result v8

    .line 45
    if-eqz v8, :cond_6

    .line 47
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    move-result-object v8

    .line 51
    check-cast v8, Landroidx/camera/core/processing/s$b;

    .line 53
    invoke-virtual {v8}, Landroidx/camera/core/processing/s$b;->c()I

    .line 56
    move-result v9

    .line 57
    if-ne v4, v9, :cond_2

    .line 59
    if-nez v5, :cond_4

    .line 61
    :cond_2
    invoke-virtual {v8}, Landroidx/camera/core/processing/s$b;->c()I

    .line 64
    move-result v4

    .line 65
    if-eqz v5, :cond_3

    .line 67
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    .line 70
    goto :goto_1

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    :goto_1
    invoke-virtual {p1}, Lkotlin/Triple;->g()Ljava/lang/Object;

    .line 76
    move-result-object v5

    .line 77
    check-cast v5, Landroid/util/Size;

    .line 79
    invoke-virtual {p1}, Lkotlin/Triple;->h()Ljava/lang/Object;

    .line 82
    move-result-object v6

    .line 83
    check-cast v6, [F

    .line 85
    invoke-direct {p0, v5, v6, v4}, Landroidx/camera/core/processing/s;->u(Landroid/util/Size;[FI)Landroid/graphics/Bitmap;

    .line 88
    move-result-object v5

    .line 89
    move v6, v2

    .line 90
    :cond_4
    invoke-virtual {v8}, Landroidx/camera/core/processing/s$b;->b()I

    .line 93
    move-result v9

    .line 94
    if-eq v6, v9, :cond_5

    .line 96
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 99
    invoke-virtual {v8}, Landroidx/camera/core/processing/s$b;->b()I

    .line 102
    move-result v6

    .line 103
    sget-object v7, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 105
    invoke-virtual {v5, v7, v6, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 108
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 111
    move-result-object v7

    .line 112
    :cond_5
    invoke-virtual {p1}, Lkotlin/Triple;->f()Ljava/lang/Object;

    .line 115
    move-result-object v9

    .line 116
    check-cast v9, Landroid/view/Surface;

    .line 118
    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    invoke-static {v9, v7}, Landroidx/camera/core/ImageProcessingUtil;->q(Landroid/view/Surface;[B)Z

    .line 124
    invoke-virtual {v8}, Landroidx/camera/core/processing/s$b;->a()Landroidx/concurrent/futures/d$a;

    .line 127
    move-result-object v8

    .line 128
    invoke-virtual {v8, v3}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 131
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 134
    goto :goto_0

    .line 135
    :cond_6
    :try_start_2
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 138
    return-void

    .line 139
    :catch_0
    move-exception p1

    .line 140
    goto :goto_4

    .line 141
    :goto_2
    :try_start_3
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 144
    goto :goto_3

    .line 145
    :catchall_1
    move-exception v0

    .line 146
    :try_start_4
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 149
    :goto_3
    throw p1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 150
    :goto_4
    invoke-direct {p0, p1}, Landroidx/camera/core/processing/s;->t(Ljava/lang/Throwable;)V

    .line 153
    :goto_5
    return-void
.end method


# virtual methods
.method public a(II)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0x64L
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0x167L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/processing/h;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/camera/core/processing/h;-><init>(Landroidx/camera/core/processing/s;II)V

    .line 6
    invoke-static {v0}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Landroidx/camera/core/impl/utils/futures/n;->s(Lcom/google/common/util/concurrent/t1;)Lcom/google/common/util/concurrent/t1;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public b(Landroidx/camera/core/r3;)V
    .locals 2
    .param p1    # Landroidx/camera/core/r3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/s;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    new-instance v0, Landroidx/camera/core/processing/q;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/camera/core/processing/q;-><init>(Landroidx/camera/core/processing/s;Landroidx/camera/core/r3;)V

    .line 18
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    new-instance v1, Landroidx/camera/core/processing/e;

    .line 23
    invoke-direct {v1, p1}, Landroidx/camera/core/processing/e;-><init>(Landroidx/camera/core/r3;)V

    .line 26
    invoke-direct {p0, v0, v1}, Landroidx/camera/core/processing/s;->s(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 29
    return-void
.end method

.method public c(Landroidx/camera/core/g3;)V
    .locals 2
    .param p1    # Landroidx/camera/core/g3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/s;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    new-instance v0, Landroidx/camera/core/processing/o;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/camera/core/processing/o;-><init>(Landroidx/camera/core/processing/s;Landroidx/camera/core/g3;)V

    .line 18
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    new-instance v1, Landroidx/camera/core/processing/p;

    .line 23
    invoke-direct {v1, p1}, Landroidx/camera/core/processing/p;-><init>(Landroidx/camera/core/g3;)V

    .line 26
    invoke-direct {p0, v0, v1}, Landroidx/camera/core/processing/s;->s(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 29
    return-void
.end method

.method public onFrameAvailable(Landroid/graphics/SurfaceTexture;)V
    .locals 9
    .param p1    # Landroid/graphics/SurfaceTexture;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/s;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto/16 :goto_2

    .line 11
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/SurfaceTexture;->updateTexImage()V

    .line 14
    iget-object v0, p0, Landroidx/camera/core/processing/s;->f:[F

    .line 16
    invoke-virtual {p1, v0}, Landroid/graphics/SurfaceTexture;->getTransformMatrix([F)V

    .line 19
    iget-object v0, p0, Landroidx/camera/core/processing/s;->h:Ljava/util/Map;

    .line 21
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_4

    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/util/Map$Entry;

    .line 42
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Landroid/view/Surface;

    .line 48
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Landroidx/camera/core/g3;

    .line 54
    iget-object v4, p0, Landroidx/camera/core/processing/s;->g:[F

    .line 56
    iget-object v5, p0, Landroidx/camera/core/processing/s;->f:[F

    .line 58
    invoke-interface {v2, v4, v5}, Landroidx/camera/core/g3;->G1([F[F)V

    .line 61
    invoke-interface {v2}, Landroidx/camera/core/g3;->getFormat()I

    .line 64
    move-result v4

    .line 65
    const/16 v5, 0x22

    .line 67
    if-ne v4, v5, :cond_1

    .line 69
    :try_start_0
    iget-object v2, p0, Landroidx/camera/core/processing/s;->a:Landroidx/camera/core/processing/z;

    .line 71
    invoke-virtual {p1}, Landroid/graphics/SurfaceTexture;->getTimestamp()J

    .line 74
    move-result-wide v4

    .line 75
    iget-object v6, p0, Landroidx/camera/core/processing/s;->g:[F

    .line 77
    invoke-virtual {v2, v4, v5, v6, v3}, Landroidx/camera/core/processing/z;->o(J[FLandroid/view/Surface;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    goto :goto_0

    .line 81
    :catch_0
    move-exception v2

    .line 82
    const-string v3, "DefaultSurfaceProcessor"

    .line 84
    const-string v4, "Failed to render with OpenGL."

    .line 86
    invoke-static {v3, v4, v2}, Landroidx/camera/core/j2;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    goto :goto_0

    .line 90
    :cond_1
    invoke-interface {v2}, Landroidx/camera/core/g3;->getFormat()I

    .line 93
    move-result v4

    .line 94
    const/16 v5, 0x100

    .line 96
    const/4 v6, 0x0

    .line 97
    const/4 v7, 0x1

    .line 98
    if-ne v4, v5, :cond_2

    .line 100
    move v4, v7

    .line 101
    goto :goto_1

    .line 102
    :cond_2
    move v4, v6

    .line 103
    :goto_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 105
    const-string v8, "Unsupported format: "

    .line 107
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    invoke-interface {v2}, Landroidx/camera/core/g3;->getFormat()I

    .line 113
    move-result v8

    .line 114
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 117
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    move-result-object v5

    .line 121
    invoke-static {v4, v5}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 124
    if-nez v1, :cond_3

    .line 126
    move v6, v7

    .line 127
    :cond_3
    const-string v1, "Only one JPEG output is supported."

    .line 129
    invoke-static {v6, v1}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 132
    new-instance v1, Lkotlin/Triple;

    .line 134
    invoke-interface {v2}, Landroidx/camera/core/g3;->m()Landroid/util/Size;

    .line 137
    move-result-object v2

    .line 138
    iget-object v4, p0, Landroidx/camera/core/processing/s;->g:[F

    .line 140
    invoke-virtual {v4}, [F->clone()Ljava/lang/Object;

    .line 143
    move-result-object v4

    .line 144
    check-cast v4, [F

    .line 146
    invoke-direct {v1, v3, v2, v4}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 149
    goto :goto_0

    .line 150
    :cond_4
    :try_start_1
    invoke-direct {p0, v1}, Landroidx/camera/core/processing/s;->x(Lkotlin/Triple;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 153
    goto :goto_2

    .line 154
    :catch_1
    move-exception p1

    .line 155
    invoke-direct {p0, p1}, Landroidx/camera/core/processing/s;->t(Ljava/lang/Throwable;)V

    .line 158
    :goto_2
    return-void
.end method

.method public release()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/s;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    new-instance v0, Landroidx/camera/core/processing/g;

    .line 13
    invoke-direct {v0, p0}, Landroidx/camera/core/processing/g;-><init>(Landroidx/camera/core/processing/s;)V

    .line 16
    invoke-direct {p0, v0}, Landroidx/camera/core/processing/s;->r(Ljava/lang/Runnable;)V

    .line 19
    return-void
.end method

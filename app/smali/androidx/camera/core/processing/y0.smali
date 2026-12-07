.class public Landroidx/camera/core/processing/y0;
.super Ljava/lang/Object;
.source "SurfaceProcessorWithExecutor.java"

# interfaces
.implements Landroidx/camera/core/processing/r0;


# static fields
.field private static final d:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/camera/core/h3;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final b:Ljava/util/concurrent/Executor;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final c:Landroidx/core/util/e;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/e<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SurfaceProcessor"

    sput-object v0, Landroidx/camera/core/processing/y0;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/camera/core/r;)V
    .locals 1
    .param p1    # Landroidx/camera/core/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroidx/camera/core/r;->f()Landroidx/camera/core/h3;

    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    iput-object v0, p0, Landroidx/camera/core/processing/y0;->a:Landroidx/camera/core/h3;

    .line 13
    invoke-virtual {p1}, Landroidx/camera/core/r;->c()Ljava/util/concurrent/Executor;

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Landroidx/camera/core/processing/y0;->b:Ljava/util/concurrent/Executor;

    .line 19
    invoke-virtual {p1}, Landroidx/camera/core/r;->b()Landroidx/core/util/e;

    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Landroidx/camera/core/processing/y0;->c:Landroidx/core/util/e;

    .line 25
    return-void
.end method

.method public static synthetic d(Landroidx/camera/core/processing/y0;Landroidx/camera/core/g3;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    iget-object v0, p0, Landroidx/camera/core/processing/y0;->a:Landroidx/camera/core/h3;

    .line 6
    invoke-interface {v0, p1}, Landroidx/camera/core/h3;->c(Landroidx/camera/core/g3;)V
    :try_end_0
    .catch Landroidx/camera/core/ProcessingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-void

    .line 10
    :catch_0
    move-exception p1

    .line 11
    const-string v0, "SurfaceProcessor"

    .line 13
    const-string v1, "Failed to setup SurfaceProcessor output."

    .line 15
    invoke-static {v0, v1, p1}, Landroidx/camera/core/j2;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    iget-object p0, p0, Landroidx/camera/core/processing/y0;->c:Landroidx/core/util/e;

    .line 20
    invoke-interface {p0, p1}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 23
    return-void
.end method

.method public static synthetic e(Landroidx/camera/core/processing/y0;Landroidx/camera/core/r3;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    iget-object v0, p0, Landroidx/camera/core/processing/y0;->a:Landroidx/camera/core/h3;

    .line 6
    invoke-interface {v0, p1}, Landroidx/camera/core/h3;->b(Landroidx/camera/core/r3;)V
    :try_end_0
    .catch Landroidx/camera/core/ProcessingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-void

    .line 10
    :catch_0
    move-exception p1

    .line 11
    const-string v0, "SurfaceProcessor"

    .line 13
    const-string v1, "Failed to setup SurfaceProcessor input."

    .line 15
    invoke-static {v0, v1, p1}, Landroidx/camera/core/j2;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    iget-object p0, p0, Landroidx/camera/core/processing/y0;->c:Landroidx/core/util/e;

    .line 20
    invoke-interface {p0, p1}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 23
    return-void
.end method


# virtual methods
.method public a(II)Lcom/google/common/util/concurrent/t1;
    .locals 0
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
    new-instance p1, Ljava/lang/Exception;

    .line 3
    const-string p2, "Snapshot not supported by external SurfaceProcessor"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-static {p1}, Landroidx/camera/core/impl/utils/futures/n;->n(Ljava/lang/Throwable;)Lcom/google/common/util/concurrent/t1;

    .line 11
    move-result-object p1

    .line 12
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
    iget-object v0, p0, Landroidx/camera/core/processing/y0;->b:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/core/processing/w0;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/camera/core/processing/w0;-><init>(Landroidx/camera/core/processing/y0;Landroidx/camera/core/r3;)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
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
    iget-object v0, p0, Landroidx/camera/core/processing/y0;->b:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Landroidx/camera/core/processing/x0;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/camera/core/processing/x0;-><init>(Landroidx/camera/core/processing/y0;Landroidx/camera/core/g3;)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    return-void
.end method

.method public f()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/y0;->b:Ljava/util/concurrent/Executor;

    .line 3
    return-object v0
.end method

.method public g()Landroidx/camera/core/h3;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/y0;->a:Landroidx/camera/core/h3;

    .line 3
    return-object v0
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.class public Landroidx/camera/core/processing/n0;
.super Ljava/lang/Object;
.source "SurfaceEdge.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/processing/n0$a;
    }
.end annotation


# instance fields
.field private final a:I

.field private final b:Landroid/graphics/Matrix;

.field private final c:Z

.field private final d:Landroid/graphics/Rect;

.field private final e:Z

.field private final f:I

.field private final g:Landroidx/camera/core/impl/f3;

.field private h:I

.field private i:I

.field private j:Z

.field private k:Landroidx/camera/core/r3;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Landroidx/camera/core/processing/n0$a;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final m:Ljava/util/Set;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field private n:Z

.field private final o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/core/util/e<",
            "Landroidx/camera/core/r3$h;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IILandroidx/camera/core/impl/f3;Landroid/graphics/Matrix;ZLandroid/graphics/Rect;IIZ)V
    .locals 2
    .param p3    # Landroidx/camera/core/impl/f3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/Matrix;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p6    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/camera/core/processing/n0;->j:Z

    .line 7
    new-instance v1, Ljava/util/HashSet;

    .line 9
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 12
    iput-object v1, p0, Landroidx/camera/core/processing/n0;->m:Ljava/util/Set;

    .line 14
    iput-boolean v0, p0, Landroidx/camera/core/processing/n0;->n:Z

    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    iput-object v0, p0, Landroidx/camera/core/processing/n0;->o:Ljava/util/List;

    .line 23
    iput p1, p0, Landroidx/camera/core/processing/n0;->f:I

    .line 25
    iput p2, p0, Landroidx/camera/core/processing/n0;->a:I

    .line 27
    iput-object p3, p0, Landroidx/camera/core/processing/n0;->g:Landroidx/camera/core/impl/f3;

    .line 29
    iput-object p4, p0, Landroidx/camera/core/processing/n0;->b:Landroid/graphics/Matrix;

    .line 31
    iput-boolean p5, p0, Landroidx/camera/core/processing/n0;->c:Z

    .line 33
    iput-object p6, p0, Landroidx/camera/core/processing/n0;->d:Landroid/graphics/Rect;

    .line 35
    iput p7, p0, Landroidx/camera/core/processing/n0;->i:I

    .line 37
    iput p8, p0, Landroidx/camera/core/processing/n0;->h:I

    .line 39
    iput-boolean p9, p0, Landroidx/camera/core/processing/n0;->e:Z

    .line 41
    new-instance p1, Landroidx/camera/core/processing/n0$a;

    .line 43
    invoke-virtual {p3}, Landroidx/camera/core/impl/f3;->e()Landroid/util/Size;

    .line 46
    move-result-object p3

    .line 47
    invoke-direct {p1, p3, p2}, Landroidx/camera/core/processing/n0$a;-><init>(Landroid/util/Size;I)V

    .line 50
    iput-object p1, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 52
    return-void
.end method

.method private A()V
    .locals 6
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->d:Landroid/graphics/Rect;

    .line 6
    iget v1, p0, Landroidx/camera/core/processing/n0;->i:I

    .line 8
    iget v2, p0, Landroidx/camera/core/processing/n0;->h:I

    .line 10
    invoke-virtual {p0}, Landroidx/camera/core/processing/n0;->v()Z

    .line 13
    move-result v3

    .line 14
    iget-object v4, p0, Landroidx/camera/core/processing/n0;->b:Landroid/graphics/Matrix;

    .line 16
    iget-boolean v5, p0, Landroidx/camera/core/processing/n0;->e:Z

    .line 18
    invoke-static/range {v0 .. v5}, Landroidx/camera/core/r3$h;->g(Landroid/graphics/Rect;IIZLandroid/graphics/Matrix;Z)Landroidx/camera/core/r3$h;

    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Landroidx/camera/core/processing/n0;->k:Landroidx/camera/core/r3;

    .line 24
    if-eqz v1, :cond_0

    .line 26
    invoke-virtual {v1, v0}, Landroidx/camera/core/r3;->w(Landroidx/camera/core/r3$h;)V

    .line 29
    :cond_0
    iget-object v1, p0, Landroidx/camera/core/processing/n0;->o:Ljava/util/List;

    .line 31
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 34
    move-result-object v1

    .line 35
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_1

    .line 41
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Landroidx/core/util/e;

    .line 47
    invoke-interface {v2, v0}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

.method public static synthetic a(Landroidx/camera/core/processing/n0;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->f()Ljava/util/concurrent/ScheduledExecutorService;

    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Landroidx/camera/core/processing/j0;

    .line 10
    invoke-direct {v1, p0}, Landroidx/camera/core/processing/j0;-><init>(Landroidx/camera/core/processing/n0;)V

    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    return-void
.end method

.method public static synthetic b(Landroidx/camera/core/processing/n0;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/core/processing/n0;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/camera/core/processing/n0;->x()V

    .line 8
    :cond_0
    return-void
.end method

.method public static synthetic c(Landroidx/camera/core/processing/n0;II)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/core/processing/n0;->i:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, p1, :cond_0

    .line 6
    iput p1, p0, Landroidx/camera/core/processing/n0;->i:I

    .line 8
    move p1, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    iget v0, p0, Landroidx/camera/core/processing/n0;->h:I

    .line 13
    if-eq v0, p2, :cond_1

    .line 15
    iput p2, p0, Landroidx/camera/core/processing/n0;->h:I

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move v1, p1

    .line 19
    :goto_1
    if-eqz v1, :cond_2

    .line 21
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->A()V

    .line 24
    :cond_2
    return-void
.end method

.method public static d(Landroidx/camera/core/processing/n0;Landroidx/camera/core/processing/n0$a;ILandroidx/camera/core/g3$a;Landroidx/camera/core/g3$a;Landroid/view/Surface;)Lcom/google/common/util/concurrent/t1;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    :try_start_0
    invoke-virtual {p1}, Landroidx/camera/core/impl/DeferrableSurface;->m()V
    :try_end_0
    .catch Landroidx/camera/core/impl/DeferrableSurface$SurfaceClosedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    new-instance v0, Landroidx/camera/core/processing/q0;

    .line 12
    invoke-virtual {p0}, Landroidx/camera/core/processing/n0;->u()I

    .line 15
    move-result v2

    .line 16
    iget-object v1, p0, Landroidx/camera/core/processing/n0;->g:Landroidx/camera/core/impl/f3;

    .line 18
    invoke-virtual {v1}, Landroidx/camera/core/impl/f3;->e()Landroid/util/Size;

    .line 21
    move-result-object v4

    .line 22
    iget-object v7, p0, Landroidx/camera/core/processing/n0;->b:Landroid/graphics/Matrix;

    .line 24
    move v3, p2

    .line 25
    move-object v5, p3

    .line 26
    move-object v6, p4

    .line 27
    move-object v1, p5

    .line 28
    invoke-direct/range {v0 .. v7}, Landroidx/camera/core/processing/q0;-><init>(Landroid/view/Surface;IILandroid/util/Size;Landroidx/camera/core/g3$a;Landroidx/camera/core/g3$a;Landroid/graphics/Matrix;)V

    .line 31
    invoke-virtual {v0}, Landroidx/camera/core/processing/q0;->f()Lcom/google/common/util/concurrent/t1;

    .line 34
    move-result-object p0

    .line 35
    new-instance p2, Landroidx/camera/core/processing/i0;

    .line 37
    invoke-direct {p2, p1}, Landroidx/camera/core/processing/i0;-><init>(Landroidx/camera/core/processing/n0$a;)V

    .line 40
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->b()Ljava/util/concurrent/Executor;

    .line 43
    move-result-object p3

    .line 44
    invoke-interface {p0, p2, p3}, Lcom/google/common/util/concurrent/t1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 47
    invoke-virtual {p1, v0}, Landroidx/camera/core/processing/n0$a;->v(Landroidx/camera/core/processing/q0;)V

    .line 50
    invoke-static {v0}, Landroidx/camera/core/impl/utils/futures/n;->p(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :catch_0
    move-exception v0

    .line 56
    move-object p0, v0

    .line 57
    invoke-static {p0}, Landroidx/camera/core/impl/utils/futures/n;->n(Ljava/lang/Throwable;)Lcom/google/common/util/concurrent/t1;

    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method private g()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/core/processing/n0;->j:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    const-string v2, "Consumer can only be linked once."

    .line 7
    invoke-static {v0, v2}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 10
    iput-boolean v1, p0, Landroidx/camera/core/processing/n0;->j:Z

    .line 12
    return-void
.end method

.method private h()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/core/processing/n0;->n:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    const-string v1, "Edge is already closed."

    .line 7
    invoke-static {v0, v1}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 10
    return-void
.end method


# virtual methods
.method public B(Landroidx/core/util/e;)V
    .locals 1
    .param p1    # Landroidx/core/util/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/util/e<",
            "Landroidx/camera/core/r3$h;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->o:Ljava/util/List;

    .line 6
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 9
    return-void
.end method

.method public C(Landroidx/camera/core/impl/DeferrableSurface;)V
    .locals 2
    .param p1    # Landroidx/camera/core/impl/DeferrableSurface;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/camera/core/impl/DeferrableSurface$SurfaceClosedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->h()V

    .line 7
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 9
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    new-instance v1, Landroidx/camera/core/processing/f0;

    .line 14
    invoke-direct {v1, v0}, Landroidx/camera/core/processing/f0;-><init>(Landroidx/camera/core/processing/n0$a;)V

    .line 17
    invoke-virtual {v0, p1, v1}, Landroidx/camera/core/processing/n0$a;->w(Landroidx/camera/core/impl/DeferrableSurface;Ljava/lang/Runnable;)Z

    .line 20
    return-void
.end method

.method public D(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/camera/core/processing/n0;->E(II)V

    .line 5
    return-void
.end method

.method public E(II)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/processing/h0;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/camera/core/processing/h0;-><init>(Landroidx/camera/core/processing/n0;II)V

    .line 6
    invoke-static {v0}, Landroidx/camera/core/impl/utils/x;->g(Ljava/lang/Runnable;)V

    .line 9
    return-void
.end method

.method public e(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->h()V

    .line 7
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->m:Ljava/util/Set;

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 12
    return-void
.end method

.method public f(Landroidx/core/util/e;)V
    .locals 1
    .param p1    # Landroidx/core/util/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/util/e<",
            "Landroidx/camera/core/r3$h;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->o:Ljava/util/List;

    .line 6
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    return-void
.end method

.method public final i()V
    .locals 1
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 6
    invoke-virtual {v0}, Landroidx/camera/core/processing/n0$a;->d()V

    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Landroidx/camera/core/processing/n0;->n:Z

    .line 12
    return-void
.end method

.method public j(ILandroidx/camera/core/g3$a;Landroidx/camera/core/g3$a;)Lcom/google/common/util/concurrent/t1;
    .locals 7
    .param p2    # Landroidx/camera/core/g3$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/camera/core/g3$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/camera/core/g3$a;",
            "Landroidx/camera/core/g3$a;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/camera/core/g3;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->h()V

    .line 7
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->g()V

    .line 10
    iget-object v2, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 12
    invoke-virtual {v2}, Landroidx/camera/core/impl/DeferrableSurface;->j()Lcom/google/common/util/concurrent/t1;

    .line 15
    move-result-object v6

    .line 16
    new-instance v0, Landroidx/camera/core/processing/d0;

    .line 18
    move-object v1, p0

    .line 19
    move v3, p1

    .line 20
    move-object v4, p2

    .line 21
    move-object v5, p3

    .line 22
    invoke-direct/range {v0 .. v5}, Landroidx/camera/core/processing/d0;-><init>(Landroidx/camera/core/processing/n0;Landroidx/camera/core/processing/n0$a;ILandroidx/camera/core/g3$a;Landroidx/camera/core/g3$a;)V

    .line 25
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->f()Ljava/util/concurrent/ScheduledExecutorService;

    .line 28
    move-result-object p1

    .line 29
    invoke-static {v6, v0, p1}, Landroidx/camera/core/impl/utils/futures/n;->y(Lcom/google/common/util/concurrent/t1;Landroidx/camera/core/impl/utils/futures/a;Ljava/util/concurrent/Executor;)Lcom/google/common/util/concurrent/t1;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public k(Landroidx/camera/core/impl/i0;)Landroidx/camera/core/r3;
    .locals 1
    .param p1    # Landroidx/camera/core/impl/i0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/camera/core/processing/n0;->l(Landroidx/camera/core/impl/i0;Z)Landroidx/camera/core/r3;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public l(Landroidx/camera/core/impl/i0;Z)Landroidx/camera/core/r3;
    .locals 8
    .param p1    # Landroidx/camera/core/impl/i0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->h()V

    .line 7
    new-instance v1, Landroidx/camera/core/r3;

    .line 9
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->g:Landroidx/camera/core/impl/f3;

    .line 11
    invoke-virtual {v0}, Landroidx/camera/core/impl/f3;->e()Landroid/util/Size;

    .line 14
    move-result-object v2

    .line 15
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->g:Landroidx/camera/core/impl/f3;

    .line 17
    invoke-virtual {v0}, Landroidx/camera/core/impl/f3;->b()Landroidx/camera/core/m0;

    .line 20
    move-result-object v5

    .line 21
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->g:Landroidx/camera/core/impl/f3;

    .line 23
    invoke-virtual {v0}, Landroidx/camera/core/impl/f3;->c()Landroid/util/Range;

    .line 26
    move-result-object v6

    .line 27
    new-instance v7, Landroidx/camera/core/processing/e0;

    .line 29
    invoke-direct {v7, p0}, Landroidx/camera/core/processing/e0;-><init>(Landroidx/camera/core/processing/n0;)V

    .line 32
    move-object v3, p1

    .line 33
    move v4, p2

    .line 34
    invoke-direct/range {v1 .. v7}, Landroidx/camera/core/r3;-><init>(Landroid/util/Size;Landroidx/camera/core/impl/i0;ZLandroidx/camera/core/m0;Landroid/util/Range;Ljava/lang/Runnable;)V

    .line 37
    :try_start_0
    invoke-virtual {v1}, Landroidx/camera/core/r3;->m()Landroidx/camera/core/impl/DeferrableSurface;

    .line 40
    move-result-object p1

    .line 41
    iget-object p2, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 43
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    new-instance v0, Landroidx/camera/core/processing/f0;

    .line 48
    invoke-direct {v0, p2}, Landroidx/camera/core/processing/f0;-><init>(Landroidx/camera/core/processing/n0$a;)V

    .line 51
    invoke-virtual {p2, p1, v0}, Landroidx/camera/core/processing/n0$a;->w(Landroidx/camera/core/impl/DeferrableSurface;Ljava/lang/Runnable;)Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_0

    .line 57
    invoke-virtual {p2}, Landroidx/camera/core/impl/DeferrableSurface;->k()Lcom/google/common/util/concurrent/t1;

    .line 60
    move-result-object p2

    .line 61
    new-instance v0, Landroidx/camera/core/processing/g0;

    .line 63
    invoke-direct {v0, p1}, Landroidx/camera/core/processing/g0;-><init>(Landroidx/camera/core/impl/DeferrableSurface;)V

    .line 66
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->b()Ljava/util/concurrent/Executor;

    .line 69
    move-result-object p1

    .line 70
    invoke-interface {p2, v0, p1}, Lcom/google/common/util/concurrent/t1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catch Landroidx/camera/core/impl/DeferrableSurface$SurfaceClosedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    goto :goto_0

    .line 74
    :catch_0
    move-exception v0

    .line 75
    move-object p1, v0

    .line 76
    goto :goto_1

    .line 77
    :catch_1
    move-exception v0

    .line 78
    move-object p1, v0

    .line 79
    goto :goto_2

    .line 80
    :cond_0
    :goto_0
    iput-object v1, p0, Landroidx/camera/core/processing/n0;->k:Landroidx/camera/core/r3;

    .line 82
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->A()V

    .line 85
    return-object v1

    .line 86
    :goto_1
    invoke-virtual {v1}, Landroidx/camera/core/r3;->x()Z

    .line 89
    throw p1

    .line 90
    :goto_2
    new-instance p2, Ljava/lang/AssertionError;

    .line 92
    const-string v0, "Surface is somehow already closed"

    .line 94
    invoke-direct {p2, v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 97
    throw p2
.end method

.method public final m()V
    .locals 1
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->h()V

    .line 7
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 9
    invoke-virtual {v0}, Landroidx/camera/core/processing/n0$a;->d()V

    .line 12
    return-void
.end method

.method public n()Landroid/graphics/Rect;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->d:Landroid/graphics/Rect;

    .line 3
    return-object v0
.end method

.method public o()Landroidx/camera/core/impl/DeferrableSurface;
    .locals 1
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->h()V

    .line 7
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->g()V

    .line 10
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 12
    return-object v0
.end method

.method public p()Landroidx/camera/core/impl/DeferrableSurface;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 3
    return-object v0
.end method

.method public q()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/core/processing/n0;->a:I

    .line 3
    return v0
.end method

.method public r()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/core/processing/n0;->i:I

    .line 3
    return v0
.end method

.method public s()Landroid/graphics/Matrix;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->b:Landroid/graphics/Matrix;

    .line 3
    return-object v0
.end method

.method public t()Landroidx/camera/core/impl/f3;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->g:Landroidx/camera/core/impl/f3;

    .line 3
    return-object v0
.end method

.method public u()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/core/processing/n0;->f:I

    .line 3
    return v0
.end method

.method public v()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/core/processing/n0;->c:Z

    .line 3
    return v0
.end method

.method public w()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 3
    invoke-virtual {v0}, Landroidx/camera/core/processing/n0$a;->u()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public x()V
    .locals 3
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    invoke-direct {p0}, Landroidx/camera/core/processing/n0;->h()V

    .line 7
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 9
    invoke-virtual {v0}, Landroidx/camera/core/processing/n0$a;->t()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Landroidx/camera/core/processing/n0;->j:Z

    .line 19
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 21
    invoke-virtual {v0}, Landroidx/camera/core/processing/n0$a;->d()V

    .line 24
    new-instance v0, Landroidx/camera/core/processing/n0$a;

    .line 26
    iget-object v1, p0, Landroidx/camera/core/processing/n0;->g:Landroidx/camera/core/impl/f3;

    .line 28
    invoke-virtual {v1}, Landroidx/camera/core/impl/f3;->e()Landroid/util/Size;

    .line 31
    move-result-object v1

    .line 32
    iget v2, p0, Landroidx/camera/core/processing/n0;->a:I

    .line 34
    invoke-direct {v0, v1, v2}, Landroidx/camera/core/processing/n0$a;-><init>(Landroid/util/Size;I)V

    .line 37
    iput-object v0, p0, Landroidx/camera/core/processing/n0;->l:Landroidx/camera/core/processing/n0$a;

    .line 39
    iget-object v0, p0, Landroidx/camera/core/processing/n0;->m:Ljava/util/Set;

    .line 41
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 44
    move-result-object v0

    .line 45
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_1

    .line 51
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Ljava/lang/Runnable;

    .line 57
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    :goto_1
    return-void
.end method

.method public y()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/core/processing/n0;->n:Z

    .line 3
    return v0
.end method

.method public z()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/core/processing/n0;->e:Z

    .line 3
    return v0
.end method

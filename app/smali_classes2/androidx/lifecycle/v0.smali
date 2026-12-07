.class public abstract Landroidx/lifecycle/v0;
.super Ljava/lang/Object;
.source "LiveData.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/v0$d;,
        Landroidx/lifecycle/v0$c;,
        Landroidx/lifecycle/v0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field static final k:I = -0x1

.field static final l:Ljava/lang/Object;


# instance fields
.field final a:Ljava/lang/Object;

.field private b:Landroidx/arch/core/internal/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/arch/core/internal/b<",
            "Landroidx/lifecycle/c1<",
            "-TT;>;",
            "Landroidx/lifecycle/v0<",
            "TT;>.d;>;"
        }
    .end annotation
.end field

.field c:I

.field private d:Z

.field private volatile e:Ljava/lang/Object;

.field volatile f:Ljava/lang/Object;

.field private g:I

.field private h:Z

.field private i:Z

.field private final j:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/lifecycle/v0;->l:Ljava/lang/Object;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/v0;->a:Ljava/lang/Object;

    .line 11
    new-instance v0, Landroidx/arch/core/internal/b;

    invoke-direct {v0}, Landroidx/arch/core/internal/b;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/v0;->b:Landroidx/arch/core/internal/b;

    const/4 v0, 0x0

    .line 12
    iput v0, p0, Landroidx/lifecycle/v0;->c:I

    .line 13
    sget-object v0, Landroidx/lifecycle/v0;->l:Ljava/lang/Object;

    iput-object v0, p0, Landroidx/lifecycle/v0;->f:Ljava/lang/Object;

    .line 14
    new-instance v1, Landroidx/lifecycle/v0$a;

    invoke-direct {v1, p0}, Landroidx/lifecycle/v0$a;-><init>(Landroidx/lifecycle/v0;)V

    iput-object v1, p0, Landroidx/lifecycle/v0;->j:Ljava/lang/Runnable;

    .line 15
    iput-object v0, p0, Landroidx/lifecycle/v0;->e:Ljava/lang/Object;

    const/4 v0, -0x1

    .line 16
    iput v0, p0, Landroidx/lifecycle/v0;->g:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/v0;->a:Ljava/lang/Object;

    .line 3
    new-instance v0, Landroidx/arch/core/internal/b;

    invoke-direct {v0}, Landroidx/arch/core/internal/b;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/v0;->b:Landroidx/arch/core/internal/b;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Landroidx/lifecycle/v0;->c:I

    .line 5
    sget-object v1, Landroidx/lifecycle/v0;->l:Ljava/lang/Object;

    iput-object v1, p0, Landroidx/lifecycle/v0;->f:Ljava/lang/Object;

    .line 6
    new-instance v1, Landroidx/lifecycle/v0$a;

    invoke-direct {v1, p0}, Landroidx/lifecycle/v0$a;-><init>(Landroidx/lifecycle/v0;)V

    iput-object v1, p0, Landroidx/lifecycle/v0;->j:Ljava/lang/Runnable;

    .line 7
    iput-object p1, p0, Landroidx/lifecycle/v0;->e:Ljava/lang/Object;

    .line 8
    iput v0, p0, Landroidx/lifecycle/v0;->g:I

    return-void
.end method

.method static b(Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Landroidx/arch/core/executor/c;->h()Landroidx/arch/core/executor/c;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/arch/core/executor/c;->c()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 14
    const-string v1, "Cannot invoke "

    .line 16
    const-string v2, " on a background thread"

    .line 18
    invoke-static {v1, p0, v2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    throw v0
.end method

.method private d(Landroidx/lifecycle/v0$d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/v0<",
            "TT;>.d;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p1, Landroidx/lifecycle/v0$d;->b:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroidx/lifecycle/v0$d;->d()Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0}, Landroidx/lifecycle/v0$d;->a(Z)V

    .line 16
    return-void

    .line 17
    :cond_1
    iget v0, p1, Landroidx/lifecycle/v0$d;->c:I

    .line 19
    iget v1, p0, Landroidx/lifecycle/v0;->g:I

    .line 21
    if-lt v0, v1, :cond_2

    .line 23
    :goto_0
    return-void

    .line 24
    :cond_2
    iput v1, p1, Landroidx/lifecycle/v0$d;->c:I

    .line 26
    iget-object p1, p1, Landroidx/lifecycle/v0$d;->a:Landroidx/lifecycle/c1;

    .line 28
    iget-object v0, p0, Landroidx/lifecycle/v0;->e:Ljava/lang/Object;

    .line 30
    invoke-interface {p1, v0}, Landroidx/lifecycle/c1;->onChanged(Ljava/lang/Object;)V

    .line 33
    return-void
.end method


# virtual methods
.method c(I)V
    .locals 4
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/lifecycle/v0;->c:I

    .line 3
    add-int/2addr p1, v0

    .line 4
    iput p1, p0, Landroidx/lifecycle/v0;->c:I

    .line 6
    iget-boolean p1, p0, Landroidx/lifecycle/v0;->d:Z

    .line 8
    if-eqz p1, :cond_0

    .line 10
    return-void

    .line 11
    :cond_0
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Landroidx/lifecycle/v0;->d:Z

    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    :try_start_0
    iget v2, p0, Landroidx/lifecycle/v0;->c:I

    .line 17
    if-eq v0, v2, :cond_5

    .line 19
    if-nez v0, :cond_1

    .line 21
    if-lez v2, :cond_1

    .line 23
    move v3, p1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v3, v1

    .line 26
    :goto_1
    if-lez v0, :cond_2

    .line 28
    if-nez v2, :cond_2

    .line 30
    move v0, p1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v0, v1

    .line 33
    :goto_2
    if-eqz v3, :cond_3

    .line 35
    invoke-virtual {p0}, Landroidx/lifecycle/v0;->m()V

    .line 38
    goto :goto_3

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_4

    .line 41
    :cond_3
    if-eqz v0, :cond_4

    .line 43
    invoke-virtual {p0}, Landroidx/lifecycle/v0;->n()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    :cond_4
    :goto_3
    move v0, v2

    .line 47
    goto :goto_0

    .line 48
    :cond_5
    iput-boolean v1, p0, Landroidx/lifecycle/v0;->d:Z

    .line 50
    return-void

    .line 51
    :goto_4
    iput-boolean v1, p0, Landroidx/lifecycle/v0;->d:Z

    .line 53
    throw p1
.end method

.method e(Landroidx/lifecycle/v0$d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/v0<",
            "TT;>.d;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/lifecycle/v0;->h:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iput-boolean v1, p0, Landroidx/lifecycle/v0;->i:Z

    .line 8
    return-void

    .line 9
    :cond_0
    iput-boolean v1, p0, Landroidx/lifecycle/v0;->h:Z

    .line 11
    :cond_1
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Landroidx/lifecycle/v0;->i:Z

    .line 14
    if-eqz p1, :cond_2

    .line 16
    invoke-direct {p0, p1}, Landroidx/lifecycle/v0;->d(Landroidx/lifecycle/v0$d;)V

    .line 19
    const/4 p1, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_2
    iget-object v1, p0, Landroidx/lifecycle/v0;->b:Landroidx/arch/core/internal/b;

    .line 23
    invoke-virtual {v1}, Landroidx/arch/core/internal/b;->e()Landroidx/arch/core/internal/b$d;

    .line 26
    move-result-object v1

    .line 27
    :cond_3
    invoke-virtual {v1}, Landroidx/arch/core/internal/b$d;->hasNext()Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_4

    .line 33
    invoke-virtual {v1}, Landroidx/arch/core/internal/b$d;->b()Ljava/util/Map$Entry;

    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Landroidx/lifecycle/v0$d;

    .line 43
    invoke-direct {p0, v2}, Landroidx/lifecycle/v0;->d(Landroidx/lifecycle/v0$d;)V

    .line 46
    iget-boolean v2, p0, Landroidx/lifecycle/v0;->i:Z

    .line 48
    if-eqz v2, :cond_3

    .line 50
    :cond_4
    :goto_0
    iget-boolean v1, p0, Landroidx/lifecycle/v0;->i:Z

    .line 52
    if-nez v1, :cond_1

    .line 54
    iput-boolean v0, p0, Landroidx/lifecycle/v0;->h:Z

    .line 56
    return-void
.end method

.method public f()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/v0;->e:Ljava/lang/Object;

    .line 3
    sget-object v1, Landroidx/lifecycle/v0;->l:Ljava/lang/Object;

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/lifecycle/v0;->g:I

    .line 3
    return v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/lifecycle/v0;->c:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/v0;->b:Landroidx/arch/core/internal/b;

    .line 3
    invoke-virtual {v0}, Landroidx/arch/core/internal/b;->size()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public j()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/v0;->e:Ljava/lang/Object;

    .line 3
    sget-object v1, Landroidx/lifecycle/v0;->l:Ljava/lang/Object;

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V
    .locals 2
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/o0;",
            "Landroidx/lifecycle/c1<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "observe"

    .line 3
    invoke-static {v0}, Landroidx/lifecycle/v0;->b(Ljava/lang/String;)V

    .line 6
    invoke-interface {p1}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->d()Landroidx/lifecycle/d0$b;

    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Landroidx/lifecycle/d0$b;->DESTROYED:Landroidx/lifecycle/d0$b;

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    new-instance v0, Landroidx/lifecycle/v0$c;

    .line 21
    invoke-direct {v0, p0, p1, p2}, Landroidx/lifecycle/v0$c;-><init>(Landroidx/lifecycle/v0;Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 24
    iget-object v1, p0, Landroidx/lifecycle/v0;->b:Landroidx/arch/core/internal/b;

    .line 26
    invoke-virtual {v1, p2, v0}, Landroidx/arch/core/internal/b;->j(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Landroidx/lifecycle/v0$d;

    .line 32
    if-eqz p2, :cond_2

    .line 34
    invoke-virtual {p2, p1}, Landroidx/lifecycle/v0$d;->c(Landroidx/lifecycle/o0;)Z

    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 43
    const-string p2, "Cannot add the same observer with different lifecycles"

    .line 45
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p1

    .line 49
    :cond_2
    :goto_0
    if-eqz p2, :cond_3

    .line 51
    :goto_1
    return-void

    .line 52
    :cond_3
    invoke-interface {p1}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1, v0}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 59
    return-void
.end method

.method public l(Landroidx/lifecycle/c1;)V
    .locals 2
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/c1<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "observeForever"

    .line 3
    invoke-static {v0}, Landroidx/lifecycle/v0;->b(Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/lifecycle/v0$b;

    .line 8
    invoke-direct {v0, p0, p1}, Landroidx/lifecycle/v0$b;-><init>(Landroidx/lifecycle/v0;Landroidx/lifecycle/c1;)V

    .line 11
    iget-object v1, p0, Landroidx/lifecycle/v0;->b:Landroidx/arch/core/internal/b;

    .line 13
    invoke-virtual {v1, p1, v0}, Landroidx/arch/core/internal/b;->j(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroidx/lifecycle/v0$d;

    .line 19
    instance-of v1, p1, Landroidx/lifecycle/v0$c;

    .line 21
    if-nez v1, :cond_1

    .line 23
    if-eqz p1, :cond_0

    .line 25
    return-void

    .line 26
    :cond_0
    const/4 p1, 0x1

    .line 27
    invoke-virtual {v0, p1}, Landroidx/lifecycle/v0$d;->a(Z)V

    .line 30
    return-void

    .line 31
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 33
    const-string v0, "Cannot add the same observer with different lifecycles"

    .line 35
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    throw p1
.end method

.method protected m()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected n()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected o(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/v0;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/lifecycle/v0;->f:Ljava/lang/Object;

    .line 6
    sget-object v2, Landroidx/lifecycle/v0;->l:Ljava/lang/Object;

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    iput-object p1, p0, Landroidx/lifecycle/v0;->f:Ljava/lang/Object;

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-nez v1, :cond_1

    .line 18
    return-void

    .line 19
    :cond_1
    invoke-static {}, Landroidx/arch/core/executor/c;->h()Landroidx/arch/core/executor/c;

    .line 22
    move-result-object p1

    .line 23
    iget-object v0, p0, Landroidx/lifecycle/v0;->j:Ljava/lang/Runnable;

    .line 25
    invoke-virtual {p1, v0}, Landroidx/arch/core/executor/c;->d(Ljava/lang/Runnable;)V

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw p1
.end method

.method public p(Landroidx/lifecycle/c1;)V
    .locals 1
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/c1<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "removeObserver"

    .line 3
    invoke-static {v0}, Landroidx/lifecycle/v0;->b(Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/lifecycle/v0;->b:Landroidx/arch/core/internal/b;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/arch/core/internal/b;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/lifecycle/v0$d;

    .line 14
    if-nez p1, :cond_0

    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroidx/lifecycle/v0$d;->b()V

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Landroidx/lifecycle/v0$d;->a(Z)V

    .line 24
    return-void
.end method

.method public q(Landroidx/lifecycle/o0;)V
    .locals 3
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "removeObservers"

    .line 3
    invoke-static {v0}, Landroidx/lifecycle/v0;->b(Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/lifecycle/v0;->b:Landroidx/arch/core/internal/b;

    .line 8
    invoke-virtual {v0}, Landroidx/arch/core/internal/b;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/util/Map$Entry;

    .line 24
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroidx/lifecycle/v0$d;

    .line 30
    invoke-virtual {v2, p1}, Landroidx/lifecycle/v0$d;->c(Landroidx/lifecycle/o0;)Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 36
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroidx/lifecycle/c1;

    .line 42
    invoke-virtual {p0, v1}, Landroidx/lifecycle/v0;->p(Landroidx/lifecycle/c1;)V

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void
.end method

.method protected r(Ljava/lang/Object;)V
    .locals 1
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "setValue"

    .line 3
    invoke-static {v0}, Landroidx/lifecycle/v0;->b(Ljava/lang/String;)V

    .line 6
    iget v0, p0, Landroidx/lifecycle/v0;->g:I

    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 10
    iput v0, p0, Landroidx/lifecycle/v0;->g:I

    .line 12
    iput-object p1, p0, Landroidx/lifecycle/v0;->e:Ljava/lang/Object;

    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-virtual {p0, p1}, Landroidx/lifecycle/v0;->e(Landroidx/lifecycle/v0$d;)V

    .line 18
    return-void
.end method

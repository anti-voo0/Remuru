.class public abstract Landroidx/lifecycle/k;
.super Ljava/lang/Object;
.source "ComputableLiveData.kt"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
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

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\'\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002B\u0013\u0008\u0007\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00028\u0000H%\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\"\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u0012\u001a\u0004\u0008\u0014\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00178\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u00178\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0019\u001a\u0004\u0008\u0018\u0010\u001bR\u001a\u0010!\u001a\u00020\u001e8\u0000X\u0081\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001f\u0012\u0004\u0008 \u0010\tR\u001a\u0010#\u001a\u00020\u001e8\u0000X\u0081\u0004\u00a2\u0006\u000c\n\u0004\u0008\"\u0010\u001f\u0012\u0004\u0008\"\u0010\t\u00a8\u0006$"
    }
    d2 = {
        "Landroidx/lifecycle/k;",
        "T",
        "",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "<init>",
        "(Ljava/util/concurrent/Executor;)V",
        "",
        "j",
        "()V",
        "c",
        "()Ljava/lang/Object;",
        "a",
        "Ljava/util/concurrent/Executor;",
        "e",
        "()Ljava/util/concurrent/Executor;",
        "Landroidx/lifecycle/v0;",
        "b",
        "Landroidx/lifecycle/v0;",
        "_liveData",
        "h",
        "()Landroidx/lifecycle/v0;",
        "liveData",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "d",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "f",
        "()Ljava/util/concurrent/atomic/AtomicBoolean;",
        "invalid",
        "computing",
        "Ljava/lang/Runnable;",
        "Ljava/lang/Runnable;",
        "i",
        "refreshRunnable",
        "g",
        "invalidationRunnable",
        "lifecycle-livedata_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/Executor;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/lifecycle/v0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/v0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/lifecycle/v0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/v0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Ljava/util/concurrent/atomic/AtomicBoolean;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Ljava/util/concurrent/atomic/AtomicBoolean;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public final f:Ljava/lang/Runnable;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public final g:Ljava/lang/Runnable;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/lifecycle/k;-><init>(Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;)V
    .locals 1
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    const-string v0, "executor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/lifecycle/k;->a:Ljava/util/concurrent/Executor;

    .line 4
    new-instance p1, Landroidx/lifecycle/k$a;

    invoke-direct {p1, p0}, Landroidx/lifecycle/k$a;-><init>(Landroidx/lifecycle/k;)V

    iput-object p1, p0, Landroidx/lifecycle/k;->b:Landroidx/lifecycle/v0;

    .line 5
    iput-object p1, p0, Landroidx/lifecycle/k;->c:Landroidx/lifecycle/v0;

    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Landroidx/lifecycle/k;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Landroidx/lifecycle/k;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    new-instance p1, Landroidx/lifecycle/i;

    invoke-direct {p1, p0}, Landroidx/lifecycle/i;-><init>(Landroidx/lifecycle/k;)V

    iput-object p1, p0, Landroidx/lifecycle/k;->f:Ljava/lang/Runnable;

    .line 9
    new-instance p1, Landroidx/lifecycle/j;

    invoke-direct {p1, p0}, Landroidx/lifecycle/j;-><init>(Landroidx/lifecycle/k;)V

    iput-object p1, p0, Landroidx/lifecycle/k;->g:Ljava/lang/Runnable;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 10
    invoke-static {}, Landroidx/arch/core/executor/c;->g()Ljava/util/concurrent/Executor;

    move-result-object p1

    .line 11
    :cond_0
    invoke-direct {p0, p1}, Landroidx/lifecycle/k;-><init>(Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static synthetic a(Landroidx/lifecycle/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/lifecycle/k;->l(Landroidx/lifecycle/k;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Landroidx/lifecycle/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/lifecycle/k;->k(Landroidx/lifecycle/k;)V

    .line 4
    return-void
.end method

.method public static synthetic g()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic i()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final k(Landroidx/lifecycle/k;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/k;->h()Landroidx/lifecycle/v0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/lifecycle/v0;->h()Z

    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Landroidx/lifecycle/k;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    iget-object v0, p0, Landroidx/lifecycle/k;->a:Ljava/util/concurrent/Executor;

    .line 23
    iget-object p0, p0, Landroidx/lifecycle/k;->f:Ljava/lang/Runnable;

    .line 25
    invoke-interface {v0, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 28
    :cond_0
    return-void
.end method

.method private static final l(Landroidx/lifecycle/k;)V
    .locals 5

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Landroidx/lifecycle/k;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_3

    .line 11
    const/4 v0, 0x0

    .line 12
    move v3, v1

    .line 13
    :goto_0
    :try_start_0
    iget-object v4, p0, Landroidx/lifecycle/k;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    invoke-virtual {v4, v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_1

    .line 21
    invoke-virtual {p0}, Landroidx/lifecycle/k;->c()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    move v3, v2

    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    if-eqz v3, :cond_2

    .line 31
    invoke-virtual {p0}, Landroidx/lifecycle/k;->h()Landroidx/lifecycle/v0;

    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2, v0}, Landroidx/lifecycle/v0;->o(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    :cond_2
    iget-object v0, p0, Landroidx/lifecycle/k;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 40
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 43
    move v1, v3

    .line 44
    goto :goto_2

    .line 45
    :goto_1
    iget-object p0, p0, Landroidx/lifecycle/k;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 47
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 50
    throw v0

    .line 51
    :cond_3
    :goto_2
    if-eqz v1, :cond_4

    .line 53
    iget-object v0, p0, Landroidx/lifecycle/k;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 55
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_0

    .line 61
    :cond_4
    return-void
.end method


# virtual methods
.method protected abstract c()Ljava/lang/Object;
    .annotation build Landroidx/annotation/n1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public final d()Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/k;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    return-object v0
.end method

.method public final e()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/k;->a:Ljava/util/concurrent/Executor;

    .line 3
    return-object v0
.end method

.method public final f()Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/k;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    return-object v0
.end method

.method public h()Landroidx/lifecycle/v0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/v0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/k;->c:Landroidx/lifecycle/v0;

    .line 3
    return-object v0
.end method

.method public j()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/arch/core/executor/c;->h()Landroidx/arch/core/executor/c;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/lifecycle/k;->g:Ljava/lang/Runnable;

    .line 7
    invoke-virtual {v0, v1}, Landroidx/arch/core/executor/e;->b(Ljava/lang/Runnable;)V

    .line 10
    return-void
.end method

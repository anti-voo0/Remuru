.class public final Landroidx/paging/m5;
.super Landroidx/paging/b1;
.source "WrapperItemKeyedDataSource.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "A:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/b1<",
        "TK;TB;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0000\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u0001*\u0008\u0008\u0002\u0010\u0004*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u0008\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020\u00080\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J!\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u00082\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0008\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J+\u0010\u0002\u001a\u00020\u000e2\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00162\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u001aJ+\u0010\u001d\u001a\u00020\u000e2\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001b2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ+\u0010\u001f\u001a\u00020\u000e2\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001b2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u0002H\u0016\u00a2\u0006\u0004\u0008!\u0010\"R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010#R,\u0010\t\u001a\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u0008\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020\u00080\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R \u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00000&8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010,\u00a8\u0006."
    }
    d2 = {
        "Landroidx/paging/m5;",
        "",
        "K",
        "A",
        "B",
        "Landroidx/paging/b1;",
        "source",
        "Li/a;",
        "",
        "listFunction",
        "<init>",
        "(Landroidx/paging/b1;Li/a;)V",
        "Landroidx/paging/d0$d;",
        "onInvalidatedCallback",
        "",
        "f",
        "(Landroidx/paging/d0$d;)V",
        "x",
        "k",
        "()V",
        "R",
        "(Ljava/util/List;)Ljava/util/List;",
        "Landroidx/paging/b1$c;",
        "params",
        "Landroidx/paging/b1$b;",
        "callback",
        "(Landroidx/paging/b1$c;Landroidx/paging/b1$b;)V",
        "Landroidx/paging/b1$d;",
        "Landroidx/paging/b1$a;",
        "G",
        "(Landroidx/paging/b1$d;Landroidx/paging/b1$a;)V",
        "I",
        "item",
        "D",
        "(Ljava/lang/Object;)Ljava/lang/Object;",
        "Landroidx/paging/b1;",
        "g",
        "Li/a;",
        "Ljava/util/IdentityHashMap;",
        "h",
        "Ljava/util/IdentityHashMap;",
        "keyMap",
        "",
        "o",
        "()Z",
        "isInvalid",
        "paging-common"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final f:Landroidx/paging/b1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/b1<",
            "TK;TA;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Li/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li/a<",
            "Ljava/util/List<",
            "TA;>;",
            "Ljava/util/List<",
            "TB;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Ljava/util/IdentityHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/IdentityHashMap<",
            "TB;TK;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/b1;Li/a;)V
    .locals 1
    .param p1    # Landroidx/paging/b1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Li/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b1<",
            "TK;TA;>;",
            "Li/a<",
            "Ljava/util/List<",
            "TA;>;",
            "Ljava/util/List<",
            "TB;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "listFunction"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Landroidx/paging/b1;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/paging/m5;->f:Landroidx/paging/b1;

    .line 16
    iput-object p2, p0, Landroidx/paging/m5;->g:Li/a;

    .line 18
    new-instance p1, Ljava/util/IdentityHashMap;

    .line 20
    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 23
    iput-object p1, p0, Landroidx/paging/m5;->h:Ljava/util/IdentityHashMap;

    .line 25
    return-void
.end method


# virtual methods
.method public D(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TB;)TK;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "item"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/m5;->h:Ljava/util/IdentityHashMap;

    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Landroidx/paging/m5;->h:Ljava/util/IdentityHashMap;

    .line 11
    invoke-virtual {v1, p1}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    monitor-exit v0

    .line 19
    return-object p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit v0

    .line 22
    throw p1
.end method

.method public G(Landroidx/paging/b1$d;Landroidx/paging/b1$a;)V
    .locals 2
    .param p1    # Landroidx/paging/b1$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/b1$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b1$d<",
            "TK;>;",
            "Landroidx/paging/b1$a<",
            "TB;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "params"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "callback"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/paging/m5;->f:Landroidx/paging/b1;

    .line 13
    new-instance v1, Landroidx/paging/m5$a;

    .line 15
    invoke-direct {v1, p2, p0}, Landroidx/paging/m5$a;-><init>(Landroidx/paging/b1$a;Landroidx/paging/m5;)V

    .line 18
    invoke-virtual {v0, p1, v1}, Landroidx/paging/b1;->G(Landroidx/paging/b1$d;Landroidx/paging/b1$a;)V

    .line 21
    return-void
.end method

.method public I(Landroidx/paging/b1$d;Landroidx/paging/b1$a;)V
    .locals 2
    .param p1    # Landroidx/paging/b1$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/b1$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b1$d<",
            "TK;>;",
            "Landroidx/paging/b1$a<",
            "TB;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "params"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "callback"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/paging/m5;->f:Landroidx/paging/b1;

    .line 13
    new-instance v1, Landroidx/paging/m5$b;

    .line 15
    invoke-direct {v1, p2, p0}, Landroidx/paging/m5$b;-><init>(Landroidx/paging/b1$a;Landroidx/paging/m5;)V

    .line 18
    invoke-virtual {v0, p1, v1}, Landroidx/paging/b1;->I(Landroidx/paging/b1$d;Landroidx/paging/b1$a;)V

    .line 21
    return-void
.end method

.method public K(Landroidx/paging/b1$c;Landroidx/paging/b1$b;)V
    .locals 2
    .param p1    # Landroidx/paging/b1$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/b1$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b1$c<",
            "TK;>;",
            "Landroidx/paging/b1$b<",
            "TB;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "params"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "callback"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/paging/m5;->f:Landroidx/paging/b1;

    .line 13
    new-instance v1, Landroidx/paging/m5$c;

    .line 15
    invoke-direct {v1, p2, p0}, Landroidx/paging/m5$c;-><init>(Landroidx/paging/b1$b;Landroidx/paging/m5;)V

    .line 18
    invoke-virtual {v0, p1, v1}, Landroidx/paging/b1;->K(Landroidx/paging/b1$c;Landroidx/paging/b1$b;)V

    .line 21
    return-void
.end method

.method public final R(Ljava/util/List;)Ljava/util/List;
    .locals 8
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+TA;>;)",
            "Ljava/util/List<",
            "TB;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/paging/d0;->e:Landroidx/paging/d0$b;

    .line 8
    iget-object v1, p0, Landroidx/paging/m5;->g:Li/a;

    .line 10
    invoke-virtual {v0, v1, p1}, Landroidx/paging/d0$b;->a(Li/a;Ljava/util/List;)Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/paging/m5;->h:Ljava/util/IdentityHashMap;

    .line 16
    monitor-enter v1

    .line 17
    :try_start_0
    move-object v2, v0

    .line 18
    check-cast v2, Ljava/util/Collection;

    .line 20
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    if-ge v3, v2, :cond_0

    .line 27
    iget-object v4, p0, Landroidx/paging/m5;->h:Ljava/util/IdentityHashMap;

    .line 29
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v5

    .line 33
    iget-object v6, p0, Landroidx/paging/m5;->f:Landroidx/paging/b1;

    .line 35
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v7

    .line 39
    invoke-virtual {v6, v7}, Landroidx/paging/b1;->D(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    move-result-object v6

    .line 43
    invoke-interface {v4, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    add-int/lit8 v3, v3, 0x1

    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    monitor-exit v1

    .line 54
    return-object v0

    .line 55
    :goto_1
    monitor-exit v1

    .line 56
    throw p1
.end method

.method public f(Landroidx/paging/d0$d;)V
    .locals 1
    .param p1    # Landroidx/paging/d0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "onInvalidatedCallback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/m5;->f:Landroidx/paging/b1;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/paging/d0;->f(Landroidx/paging/d0$d;)V

    .line 11
    return-void
.end method

.method public k()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/m5;->f:Landroidx/paging/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/d0;->k()V

    .line 6
    return-void
.end method

.method public o()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/m5;->f:Landroidx/paging/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/d0;->o()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public x(Landroidx/paging/d0$d;)V
    .locals 1
    .param p1    # Landroidx/paging/d0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "onInvalidatedCallback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/m5;->f:Landroidx/paging/b1;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/paging/d0;->x(Landroidx/paging/d0$d;)V

    .line 11
    return-void
.end method

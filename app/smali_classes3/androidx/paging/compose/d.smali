.class public final Landroidx/paging/compose/d;
.super Ljava/lang/Object;
.source "LazyPagingItems.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyPagingItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItems\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,211:1\n85#2:212\n117#2,2:213\n85#2:215\n117#2,2:216\n*S KotlinDebug\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItems\n*L\n84#1:212\n84#1:213,2\n153#1:215\n153#1:216,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t*\u0001\u001b\u0008\u0007\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u001d\u0008\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001a\u0010\r\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000c\u001a\u00020\u000bH\u0086\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\nJ\r\u0010\u0011\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0011\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0008H\u0080@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0008H\u0080@\u00a2\u0006\u0004\u0008\u0014\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR7\u0010&\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001f2\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001f8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010!\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%R+\u0010,\u001a\u00020\'2\u0006\u0010 \u001a\u00020\'8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010!\u001a\u0004\u0008(\u0010)\"\u0004\u0008*\u0010+R\u0011\u0010/\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\u0008-\u0010.\u00a8\u00060"
    }
    d2 = {
        "Landroidx/paging/compose/d;",
        "",
        "T",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/paging/d3;",
        "flow",
        "<init>",
        "(Lkotlinx/coroutines/flow/i;)V",
        "",
        "o",
        "()V",
        "",
        "index",
        "f",
        "(I)Ljava/lang/Object;",
        "j",
        "l",
        "k",
        "d",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "e",
        "a",
        "Lkotlinx/coroutines/flow/i;",
        "Lkotlin/coroutines/CoroutineContext;",
        "b",
        "Lkotlin/coroutines/CoroutineContext;",
        "mainDispatcher",
        "androidx/paging/compose/d$c",
        "c",
        "Landroidx/paging/compose/d$c;",
        "pagingDataPresenter",
        "Landroidx/paging/c1;",
        "<set-?>",
        "Landroidx/compose/runtime/e5;",
        "h",
        "()Landroidx/paging/c1;",
        "m",
        "(Landroidx/paging/c1;)V",
        "itemSnapshotList",
        "Landroidx/paging/t;",
        "i",
        "()Landroidx/paging/t;",
        "n",
        "(Landroidx/paging/t;)V",
        "loadState",
        "g",
        "()I",
        "itemCount",
        "paging-compose"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLazyPagingItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItems\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,211:1\n85#2:212\n117#2,2:213\n85#2:215\n117#2,2:216\n*S KotlinDebug\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItems\n*L\n84#1:212\n84#1:213,2\n153#1:215\n153#1:216,2\n*E\n"
    }
.end annotation


# static fields
.field public static final f:I = 0x8


# instance fields
.field private final a:Lkotlinx/coroutines/flow/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/paging/d3<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/coroutines/CoroutineContext;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/paging/compose/d$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Lkotlinx/coroutines/flow/i;)V
    .locals 11
    .param p1    # Lkotlinx/coroutines/flow/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/paging/d3<",
            "TT;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/compose/d;->a:Lkotlinx/coroutines/flow/i;

    .line 6
    invoke-static {}, Landroidx/paging/compose/i;->a()Lkotlin/coroutines/CoroutineContext;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Landroidx/paging/compose/d;->b:Lkotlin/coroutines/CoroutineContext;

    .line 12
    instance-of v1, p1, Lkotlinx/coroutines/flow/m0;

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 17
    check-cast p1, Lkotlinx/coroutines/flow/m0;

    .line 19
    invoke-interface {p1}, Lkotlinx/coroutines/flow/m0;->a()Ljava/util/List;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroidx/paging/d3;

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object p1, v2

    .line 31
    :goto_0
    new-instance v1, Landroidx/paging/compose/d$c;

    .line 33
    invoke-direct {v1, p0, v0, p1}, Landroidx/paging/compose/d$c;-><init>(Landroidx/paging/compose/d;Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d3;)V

    .line 36
    iput-object v1, p0, Landroidx/paging/compose/d;->c:Landroidx/paging/compose/d$c;

    .line 38
    invoke-virtual {v1}, Landroidx/paging/o3;->C()Landroidx/paging/c1;

    .line 41
    move-result-object p1

    .line 42
    const/4 v0, 0x2

    .line 43
    invoke-static {p1, v2, v0, v2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Landroidx/paging/compose/d;->d:Landroidx/compose/runtime/e5;

    .line 49
    invoke-virtual {v1}, Landroidx/paging/o3;->r()Lkotlinx/coroutines/flow/x0;

    .line 52
    move-result-object p1

    .line 53
    invoke-interface {p1}, Lkotlinx/coroutines/flow/x0;->getValue()Ljava/lang/Object;

    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Landroidx/paging/t;

    .line 59
    if-nez p1, :cond_1

    .line 61
    new-instance v3, Landroidx/paging/t;

    .line 63
    invoke-static {}, Landroidx/paging/compose/e;->a()Landroidx/paging/q1;

    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Landroidx/paging/q1;->k()Landroidx/paging/o1;

    .line 70
    move-result-object v4

    .line 71
    invoke-static {}, Landroidx/paging/compose/e;->a()Landroidx/paging/q1;

    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Landroidx/paging/q1;->j()Landroidx/paging/o1;

    .line 78
    move-result-object v5

    .line 79
    invoke-static {}, Landroidx/paging/compose/e;->a()Landroidx/paging/q1;

    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Landroidx/paging/q1;->i()Landroidx/paging/o1;

    .line 86
    move-result-object v6

    .line 87
    invoke-static {}, Landroidx/paging/compose/e;->a()Landroidx/paging/q1;

    .line 90
    move-result-object v7

    .line 91
    const/16 v9, 0x10

    .line 93
    const/4 v10, 0x0

    .line 94
    const/4 v8, 0x0

    .line 95
    invoke-direct/range {v3 .. v10}, Landroidx/paging/t;-><init>(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/q1;Landroidx/paging/q1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 98
    move-object p1, v3

    .line 99
    :cond_1
    invoke-static {p1, v2, v0, v2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 102
    move-result-object p1

    .line 103
    iput-object p1, p0, Landroidx/paging/compose/d;->e:Landroidx/compose/runtime/e5;

    .line 105
    return-void
.end method

.method public static final synthetic a(Landroidx/paging/compose/d;)Landroidx/paging/compose/d$c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/compose/d;->c:Landroidx/paging/compose/d$c;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/paging/compose/d;Landroidx/paging/t;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/paging/compose/d;->n(Landroidx/paging/t;)V

    .line 4
    return-void
.end method

.method public static final synthetic c(Landroidx/paging/compose/d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/paging/compose/d;->o()V

    .line 4
    return-void
.end method

.method private final m(Landroidx/paging/c1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/c1<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/compose/d;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final n(Landroidx/paging/t;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/compose/d;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final o()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/compose/d;->c:Landroidx/paging/compose/d$c;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/o3;->C()Landroidx/paging/c1;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Landroidx/paging/compose/d;->m(Landroidx/paging/c1;)V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/compose/d;->c:Landroidx/paging/compose/d$c;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/o3;->r()Lkotlinx/coroutines/flow/x0;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lkotlinx/coroutines/flow/e0$g;

    .line 9
    invoke-direct {v1, v0}, Lkotlinx/coroutines/flow/e0$g;-><init>(Lkotlinx/coroutines/flow/i;)V

    .line 12
    new-instance v0, Landroidx/paging/compose/d$a;

    .line 14
    invoke-direct {v0, p0}, Landroidx/paging/compose/d$a;-><init>(Landroidx/paging/compose/d;)V

    .line 17
    invoke-virtual {v1, v0, p1}, Lkotlinx/coroutines/flow/e0$g;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 23
    if-ne p1, v0, :cond_0

    .line 25
    return-object p1

    .line 26
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p1
.end method

.method public final e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/compose/d;->a:Lkotlinx/coroutines/flow/i;

    .line 3
    new-instance v1, Landroidx/paging/compose/d$b;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Landroidx/paging/compose/d$b;-><init>(Landroidx/paging/compose/d;Lkotlin/coroutines/Continuation;)V

    .line 9
    invoke-static {v0, v1, p1}, Lkotlinx/coroutines/flow/k;->A(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 15
    if-ne p1, v0, :cond_0

    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method

.method public final f(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/compose/d;->c:Landroidx/paging/compose/d$c;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/paging/o3;->q(I)Ljava/lang/Object;

    .line 6
    invoke-virtual {p0}, Landroidx/paging/compose/d;->h()Landroidx/paging/c1;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Landroidx/paging/c1;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final g()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/compose/d;->h()Landroidx/paging/c1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/paging/c1;->c()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final h()Landroidx/paging/c1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/c1<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/compose/d;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/paging/c1;

    .line 9
    return-object v0
.end method

.method public final i()Landroidx/paging/t;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/compose/d;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/paging/t;

    .line 9
    return-object v0
.end method

.method public final j(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/compose/d;->h()Landroidx/paging/c1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/paging/c1;->get(I)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final k()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/compose/d;->c:Landroidx/paging/compose/d$c;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/o3;->x()V

    .line 6
    return-void
.end method

.method public final l()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/compose/d;->c:Landroidx/paging/compose/d$c;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/o3;->A()V

    .line 6
    return-void
.end method

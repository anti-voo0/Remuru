.class final Landroidx/paging/u1;
.super Ljava/lang/Object;
.source "CachedPagingData.kt"


# annotations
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
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0013\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0005\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\u000e\u001a\u00020\rH\u0086@\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u000cR\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/paging/u1;",
        "",
        "T",
        "Lkotlinx/coroutines/r0;",
        "scope",
        "Landroidx/paging/d3;",
        "parent",
        "Landroidx/paging/d;",
        "tracker",
        "<init>",
        "(Lkotlinx/coroutines/r0;Landroidx/paging/d3;Landroidx/paging/d;)V",
        "b",
        "()Landroidx/paging/d3;",
        "",
        "d",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "a",
        "Lkotlinx/coroutines/r0;",
        "f",
        "()Lkotlinx/coroutines/r0;",
        "Landroidx/paging/d3;",
        "e",
        "c",
        "Landroidx/paging/d;",
        "g",
        "()Landroidx/paging/d;",
        "Landroidx/paging/n;",
        "Landroidx/paging/n;",
        "accumulated",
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
.field private final a:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/paging/d3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/d3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/paging/d;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Landroidx/paging/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/n<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/r0;Landroidx/paging/d3;Landroidx/paging/d;)V
    .locals 1
    .param p1    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/d;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/paging/d3<",
            "TT;>;",
            "Landroidx/paging/d;",
            ")V"
        }
    .end annotation

    .prologue
    const-string v0, "scope"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parent"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/paging/u1;->a:Lkotlinx/coroutines/r0;

    .line 3
    iput-object p2, p0, Landroidx/paging/u1;->b:Landroidx/paging/d3;

    .line 4
    iput-object p3, p0, Landroidx/paging/u1;->c:Landroidx/paging/d;

    .line 5
    new-instance v0, Landroidx/paging/n;

    invoke-virtual {p2}, Landroidx/paging/d3;->n()Lkotlinx/coroutines/flow/i;

    move-result-object p2

    invoke-direct {v0, p2, p1}, Landroidx/paging/n;-><init>(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/r0;)V

    if-eqz p3, :cond_0

    .line 6
    invoke-interface {p3, v0}, Landroidx/paging/d;->b(Landroidx/paging/n;)V

    .line 7
    :cond_0
    iput-object v0, p0, Landroidx/paging/u1;->d:Landroidx/paging/n;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlinx/coroutines/r0;Landroidx/paging/d3;Landroidx/paging/d;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/paging/u1;-><init>(Lkotlinx/coroutines/r0;Landroidx/paging/d3;Landroidx/paging/d;)V

    return-void
.end method

.method public static a(Landroidx/paging/u1;)Landroidx/paging/b2$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/u1;->d:Landroidx/paging/n;

    .line 3
    invoke-virtual {p0}, Landroidx/paging/n;->g()Landroidx/paging/b2$b;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final c(Landroidx/paging/u1;)Landroidx/paging/b2$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/u1;->d:Landroidx/paging/n;

    .line 3
    invoke-virtual {p0}, Landroidx/paging/n;->g()Landroidx/paging/b2$b;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final b()Landroidx/paging/d3;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/d3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/d3;

    .line 3
    iget-object v1, p0, Landroidx/paging/u1;->d:Landroidx/paging/n;

    .line 5
    invoke-virtual {v1}, Landroidx/paging/n;->h()Lkotlinx/coroutines/flow/i;

    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Landroidx/paging/u1$a;

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, p0, v3}, Landroidx/paging/u1$a;-><init>(Landroidx/paging/u1;Lkotlin/coroutines/Continuation;)V

    .line 15
    new-instance v4, Lkotlinx/coroutines/flow/w$e;

    .line 17
    invoke-direct {v4, v2, v1}, Lkotlinx/coroutines/flow/w$e;-><init>(Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/flow/i;)V

    .line 20
    new-instance v1, Landroidx/paging/u1$b;

    .line 22
    invoke-direct {v1, p0, v3}, Landroidx/paging/u1$b;-><init>(Landroidx/paging/u1;Lkotlin/coroutines/Continuation;)V

    .line 25
    new-instance v2, Lkotlinx/coroutines/flow/w$b;

    .line 27
    invoke-direct {v2, v4, v1}, Lkotlinx/coroutines/flow/w$b;-><init>(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;)V

    .line 30
    iget-object v1, p0, Landroidx/paging/u1;->b:Landroidx/paging/d3;

    .line 32
    invoke-virtual {v1}, Landroidx/paging/d3;->p()Landroidx/paging/i5;

    .line 35
    move-result-object v1

    .line 36
    iget-object v3, p0, Landroidx/paging/u1;->b:Landroidx/paging/d3;

    .line 38
    invoke-virtual {v3}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 41
    move-result-object v3

    .line 42
    new-instance v4, Landroidx/paging/t1;

    .line 44
    invoke-direct {v4, p0}, Landroidx/paging/t1;-><init>(Landroidx/paging/u1;)V

    .line 47
    invoke-direct {v0, v2, v1, v3, v4}, Landroidx/paging/d3;-><init>(Lkotlinx/coroutines/flow/i;Landroidx/paging/i5;Landroidx/paging/t0;Lkotlin/jvm/functions/Function0;)V

    .line 50
    return-object v0
.end method

.method public final d(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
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
    iget-object p1, p0, Landroidx/paging/u1;->d:Landroidx/paging/n;

    .line 3
    invoke-virtual {p1}, Landroidx/paging/n;->f()V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method

.method public final e()Landroidx/paging/d3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/d3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/u1;->b:Landroidx/paging/d3;

    .line 3
    return-object v0
.end method

.method public final f()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/u1;->a:Lkotlinx/coroutines/r0;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/paging/d;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/u1;->c:Landroidx/paging/d;

    .line 3
    return-object v0
.end method

.class public Lkotlinx/coroutines/n2;
.super Lkotlinx/coroutines/s2;
.source "JobSupport.kt"

# interfaces
.implements Lkotlinx/coroutines/a0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0002\u0008\n\u0008\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00078\u0010X\u0090\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078PX\u0090\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\t\u00a8\u0006\u0015"
    }
    d2 = {
        "Lkotlinx/coroutines/n2;",
        "Lkotlinx/coroutines/s2;",
        "Lkotlinx/coroutines/a0;",
        "Lkotlinx/coroutines/m2;",
        "parent",
        "<init>",
        "(Lkotlinx/coroutines/m2;)V",
        "",
        "a2",
        "()Z",
        "b",
        "",
        "exception",
        "g",
        "(Ljava/lang/Throwable;)Z",
        "c",
        "Z",
        "Z0",
        "handlesException",
        "c1",
        "onCancelComplete",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/PublishedApi;
.end annotation


# instance fields
.field private final c:Z


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/m2;)V
    .locals 1
    .param p1    # Lkotlinx/coroutines/m2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlinx/coroutines/s2;-><init>(Z)V

    .line 5
    invoke-virtual {p0, p1}, Lkotlinx/coroutines/s2;->n1(Lkotlinx/coroutines/m2;)V

    .line 8
    invoke-direct {p0}, Lkotlinx/coroutines/n2;->a2()Z

    .line 11
    move-result p1

    .line 12
    iput-boolean p1, p0, Lkotlinx/coroutines/n2;->c:Z

    .line 14
    return-void
.end method

.method private final a2()Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/s2;->f1()Lkotlinx/coroutines/u;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lkotlinx/coroutines/v;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    check-cast v0, Lkotlinx/coroutines/v;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-eqz v0, :cond_3

    .line 16
    invoke-virtual {v0}, Lkotlinx/coroutines/r2;->B()Lkotlinx/coroutines/s2;

    .line 19
    move-result-object v0

    .line 20
    :goto_1
    invoke-virtual {v0}, Lkotlinx/coroutines/s2;->Z0()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 26
    const/4 v0, 0x1

    .line 27
    return v0

    .line 28
    :cond_1
    invoke-virtual {v0}, Lkotlinx/coroutines/s2;->f1()Lkotlinx/coroutines/u;

    .line 31
    move-result-object v0

    .line 32
    instance-of v1, v0, Lkotlinx/coroutines/v;

    .line 34
    if-eqz v1, :cond_2

    .line 36
    check-cast v0, Lkotlinx/coroutines/v;

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object v0, v2

    .line 40
    :goto_2
    if-eqz v0, :cond_3

    .line 42
    invoke-virtual {v0}, Lkotlinx/coroutines/r2;->B()Lkotlinx/coroutines/s2;

    .line 45
    move-result-object v0

    .line 46
    goto :goto_1

    .line 47
    :cond_3
    const/4 v0, 0x0

    .line 48
    return v0
.end method


# virtual methods
.method public Z0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lkotlinx/coroutines/n2;->c:Z

    .line 3
    return v0
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    invoke-virtual {p0, v0}, Lkotlinx/coroutines/s2;->w1(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c1()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public g(Ljava/lang/Throwable;)Z
    .locals 4
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Lkotlinx/coroutines/c0;

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, p1, v3, v1, v2}, Lkotlinx/coroutines/c0;-><init>(Ljava/lang/Throwable;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    invoke-virtual {p0, v0}, Lkotlinx/coroutines/s2;->w1(Ljava/lang/Object;)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

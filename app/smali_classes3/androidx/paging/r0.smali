.class public final Landroidx/paging/r0;
.super Ljava/lang/Object;
.source "HintHandler.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/r0$a;,
        Landroidx/paging/r0$b;,
        Landroidx/paging/r0$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001:\u0002\u0018\u0011B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001b\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u00060\u0010R\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00148F\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/paging/r0;",
        "",
        "<init>",
        "()V",
        "Landroidx/paging/r1;",
        "loadType",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/paging/k5;",
        "f",
        "(Landroidx/paging/r1;)Lkotlinx/coroutines/flow/i;",
        "viewportHint",
        "",
        "c",
        "(Landroidx/paging/r1;Landroidx/paging/k5;)V",
        "g",
        "(Landroidx/paging/k5;)V",
        "Landroidx/paging/r0$b;",
        "a",
        "Landroidx/paging/r0$b;",
        "state",
        "Landroidx/paging/k5$a;",
        "e",
        "()Landroidx/paging/k5$a;",
        "lastAccessHint",
        "b",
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
.field private final a:Landroidx/paging/r0$b;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/paging/r0$b;

    .line 6
    invoke-direct {v0, p0}, Landroidx/paging/r0$b;-><init>(Landroidx/paging/r0;)V

    .line 9
    iput-object v0, p0, Landroidx/paging/r0;->a:Landroidx/paging/r0$b;

    .line 11
    return-void
.end method

.method public static synthetic a(Landroidx/paging/k5;Landroidx/paging/r0$a;Landroidx/paging/r0$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/paging/r0;->h(Landroidx/paging/k5;Landroidx/paging/r0$a;Landroidx/paging/r0$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/paging/r1;Landroidx/paging/k5;Landroidx/paging/r0$a;Landroidx/paging/r0$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/paging/r0;->d(Landroidx/paging/r1;Landroidx/paging/k5;Landroidx/paging/r0$a;Landroidx/paging/r0$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/paging/r1;Landroidx/paging/k5;Landroidx/paging/r0$a;Landroidx/paging/r0$a;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const-string v0, "prependHint"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "appendHint"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 13
    if-ne p0, v0, :cond_0

    .line 15
    invoke-virtual {p2, p1}, Landroidx/paging/r0$a;->c(Landroidx/paging/k5;)V

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p3, p1}, Landroidx/paging/r0$a;->c(Landroidx/paging/k5;)V

    .line 22
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    return-object p0
.end method

.method private static final h(Landroidx/paging/k5;Landroidx/paging/r0$a;Landroidx/paging/r0$a;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    const-string v0, "prependHint"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "appendHint"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroidx/paging/r0$a;->b()Landroidx/paging/k5;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 17
    invoke-static {p0, v0, v1}, Landroidx/paging/s0;->a(Landroidx/paging/k5;Landroidx/paging/k5;Landroidx/paging/r1;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    invoke-virtual {p1, p0}, Landroidx/paging/r0$a;->c(Landroidx/paging/k5;)V

    .line 26
    :cond_0
    invoke-virtual {p2}, Landroidx/paging/r0$a;->b()Landroidx/paging/k5;

    .line 29
    move-result-object p1

    .line 30
    sget-object v0, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 32
    invoke-static {p0, p1, v0}, Landroidx/paging/s0;->a(Landroidx/paging/k5;Landroidx/paging/k5;Landroidx/paging/r1;)Z

    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 38
    invoke-virtual {p2, p0}, Landroidx/paging/r0$a;->c(Landroidx/paging/k5;)V

    .line 41
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    return-object p0
.end method


# virtual methods
.method public final c(Landroidx/paging/r1;Landroidx/paging/k5;)V
    .locals 2
    .param p1    # Landroidx/paging/r1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/k5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "loadType"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "viewportHint"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 13
    if-eq p1, v0, :cond_1

    .line 15
    sget-object v0, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 17
    if-ne p1, v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 22
    const-string v0, "invalid load type for reset: "

    .line 24
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 36
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p2

    .line 44
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/paging/r0;->a:Landroidx/paging/r0$b;

    .line 46
    new-instance v1, Landroidx/paging/q0;

    .line 48
    invoke-direct {v1, p1, p2}, Landroidx/paging/q0;-><init>(Landroidx/paging/r1;Landroidx/paging/k5;)V

    .line 51
    const/4 p1, 0x0

    .line 52
    invoke-virtual {v0, p1, v1}, Landroidx/paging/r0$b;->d(Landroidx/paging/k5$a;Lkotlin/jvm/functions/Function2;)V

    .line 55
    return-void
.end method

.method public final e()Landroidx/paging/k5$a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/r0;->a:Landroidx/paging/r0$b;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/r0$b;->b()Landroidx/paging/k5$a;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final f(Landroidx/paging/r1;)Lkotlinx/coroutines/flow/i;
    .locals 1
    .param p1    # Landroidx/paging/r1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r1;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/paging/k5;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "loadType"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/paging/r0$c;->a:[I

    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 17
    const/4 v0, 0x2

    .line 18
    if-ne p1, v0, :cond_0

    .line 20
    iget-object p1, p0, Landroidx/paging/r0;->a:Landroidx/paging/r0$b;

    .line 22
    invoke-virtual {p1}, Landroidx/paging/r0$b;->a()Lkotlinx/coroutines/flow/i;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 29
    const-string v0, "invalid load type for hints"

    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p1

    .line 35
    :cond_1
    iget-object p1, p0, Landroidx/paging/r0;->a:Landroidx/paging/r0$b;

    .line 37
    invoke-virtual {p1}, Landroidx/paging/r0$b;->c()Lkotlinx/coroutines/flow/i;

    .line 40
    move-result-object p1

    .line 41
    return-object p1
.end method

.method public final g(Landroidx/paging/k5;)V
    .locals 3
    .param p1    # Landroidx/paging/k5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "viewportHint"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/r0;->a:Landroidx/paging/r0$b;

    .line 8
    instance-of v1, p1, Landroidx/paging/k5$a;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    move-object v1, p1

    .line 13
    check-cast v1, Landroidx/paging/k5$a;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    new-instance v2, Landroidx/paging/p0;

    .line 19
    invoke-direct {v2, p1}, Landroidx/paging/p0;-><init>(Landroidx/paging/k5;)V

    .line 22
    invoke-virtual {v0, v1, v2}, Landroidx/paging/r0$b;->d(Landroidx/paging/k5$a;Lkotlin/jvm/functions/Function2;)V

    .line 25
    return-void
.end method

.class public final Landroidx/work/impl/constraints/j;
.super Ljava/lang/Object;
.source "WorkConstraintsTracker.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u001a)\u0010\u0008\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014*$\u0008\u0002\u0010\u0019\"\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/work/impl/constraints/i;",
        "Landroidx/work/impl/model/x;",
        "spec",
        "Lkotlinx/coroutines/m0;",
        "dispatcher",
        "Landroidx/work/impl/constraints/f;",
        "listener",
        "Lkotlinx/coroutines/m2;",
        "c",
        "(Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlinx/coroutines/m0;Landroidx/work/impl/constraints/f;)Lkotlinx/coroutines/m2;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/impl/constraints/d;",
        "a",
        "(Landroid/content/Context;)Landroidx/work/impl/constraints/d;",
        "",
        "Ljava/lang/String;",
        "TAG",
        "",
        "b",
        "J",
        "DefaultNetworkRequestTimeoutMs",
        "Lkotlin/Function1;",
        "Landroidx/work/impl/constraints/b;",
        "",
        "OnConstraintState",
        "work-runtime_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:J = 0x3e8L


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-string v0, "WorkConstraintsTracker"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "tagWithPrefix(\"WorkConstraintsTracker\")"

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    sput-object v0, Landroidx/work/impl/constraints/j;->a:Ljava/lang/String;

    .line 14
    return-void
.end method

.method public static final a(Landroid/content/Context;)Landroidx/work/impl/constraints/d;
    .locals 7
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1c
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "connectivity"

    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    const-string v0, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    move-object v2, p0

    .line 18
    check-cast v2, Landroid/net/ConnectivityManager;

    .line 20
    new-instance v1, Landroidx/work/impl/constraints/d;

    .line 22
    const/4 v5, 0x2

    .line 23
    const/4 v6, 0x0

    .line 24
    const-wide/16 v3, 0x0

    .line 26
    invoke-direct/range {v1 .. v6}, Landroidx/work/impl/constraints/d;-><init>(Landroid/net/ConnectivityManager;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 29
    return-object v1
.end method

.method public static final synthetic b()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/work/impl/constraints/j;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public static final c(Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlinx/coroutines/m0;Landroidx/work/impl/constraints/f;)Lkotlinx/coroutines/m2;
    .locals 7
    .param p0    # Landroidx/work/impl/constraints/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/model/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlinx/coroutines/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/work/impl/constraints/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "spec"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "dispatcher"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "listener"

    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-static {p2}, Lkotlinx/coroutines/s0;->a(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/r0;

    .line 24
    move-result-object v1

    .line 25
    new-instance v4, Landroidx/work/impl/constraints/j$a;

    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-direct {v4, p0, p1, p3, p2}, Landroidx/work/impl/constraints/j$a;-><init>(Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Landroidx/work/impl/constraints/f;Lkotlin/coroutines/Continuation;)V

    .line 31
    const/4 v5, 0x3

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v2, 0x0

    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.class public final Landroidx/core/os/l0;
.super Ljava/lang/Object;
.source "Profiling.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u001a\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0008H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a%\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0008H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a9\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0008H\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00138\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0014\"\u0014\u0010\u001a\u001a\u00020\u00138\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0014\"\u0014\u0010\u001c\u001a\u00020\u00138\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0014\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001f\u00a8\u0006#"
    }
    d2 = {
        "Landroid/content/Context;",
        "context",
        "Lkotlinx/coroutines/flow/i;",
        "Landroid/os/ProfilingResult;",
        "a",
        "(Landroid/content/Context;)Lkotlinx/coroutines/flow/i;",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Ljava/util/function/Consumer;",
        "listener",
        "",
        "b",
        "(Landroid/content/Context;Ljava/util/concurrent/Executor;Ljava/util/function/Consumer;)V",
        "d",
        "(Landroid/content/Context;Ljava/util/function/Consumer;)V",
        "Landroidx/core/os/m0;",
        "profilingRequest",
        "c",
        "(Landroid/content/Context;Landroidx/core/os/m0;Ljava/util/concurrent/Executor;Ljava/util/function/Consumer;)V",
        "",
        "Ljava/lang/String;",
        "KEY_DURATION_MS",
        "KEY_SAMPLING_INTERVAL_BYTES",
        "KEY_TRACK_JAVA_ALLOCATIONS",
        "KEY_FREQUENCY_HZ",
        "e",
        "KEY_SIZE_KB",
        "f",
        "KEY_BUFFER_FILL_POLICY",
        "",
        "g",
        "I",
        "VALUE_BUFFER_FILL_POLICY_DISCARD",
        "h",
        "VALUE_BUFFER_FILL_POLICY_RING_BUFFER",
        "core_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/JvmName;
    name = "Profiling"
.end annotation


# static fields
.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:I = 0x1

.field private static final h:I = 0x2


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "KEY_DURATION_MS"

    sput-object v0, Landroidx/core/os/l0;->a:Ljava/lang/String;

    const-string v0, "KEY_SAMPLING_INTERVAL_BYTES"

    sput-object v0, Landroidx/core/os/l0;->b:Ljava/lang/String;

    const-string v0, "KEY_TRACK_JAVA_ALLOCATIONS"

    sput-object v0, Landroidx/core/os/l0;->c:Ljava/lang/String;

    const-string v0, "KEY_FREQUENCY_HZ"

    sput-object v0, Landroidx/core/os/l0;->d:Ljava/lang/String;

    const-string v0, "KEY_SIZE_KB"

    sput-object v0, Landroidx/core/os/l0;->e:Ljava/lang/String;

    const-string v0, "KEY_BUFFER_FILL_POLICY"

    sput-object v0, Landroidx/core/os/l0;->f:Ljava/lang/String;

    return-void
.end method

.method public static final a(Landroid/content/Context;)Lkotlinx/coroutines/flow/i;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        api = 0x23
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Landroid/os/ProfilingResult;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/core/os/l0$a;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Landroidx/core/os/l0$a;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 12
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->r(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final b(Landroid/content/Context;Ljava/util/concurrent/Executor;Ljava/util/function/Consumer;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/Consumer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        api = 0x23
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/concurrent/Executor;",
            "Ljava/util/function/Consumer<",
            "Landroid/os/ProfilingResult;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "executor"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "listener"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-static {}, Landroidx/core/os/e0;->a()Ljava/lang/Class;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Landroidx/core/os/f0;->a(Ljava/lang/Object;)Landroid/os/ProfilingManager;

    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0, p1, p2}, Landroidx/core/os/i0;->a(Landroid/os/ProfilingManager;Ljava/util/concurrent/Executor;Ljava/util/function/Consumer;)V

    .line 31
    return-void
.end method

.method public static final c(Landroid/content/Context;Landroidx/core/os/m0;Ljava/util/concurrent/Executor;Ljava/util/function/Consumer;)V
    .locals 7
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/core/os/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Ljava/util/function/Consumer;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        api = 0x23
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/core/os/m0;",
            "Ljava/util/concurrent/Executor;",
            "Ljava/util/function/Consumer<",
            "Landroid/os/ProfilingResult;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "profilingRequest"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {}, Landroidx/core/os/e0;->a()Ljava/lang/Class;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Landroidx/core/os/f0;->a(Ljava/lang/Object;)Landroid/os/ProfilingManager;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1}, Landroidx/core/os/m0;->c()I

    .line 26
    move-result v1

    .line 27
    invoke-virtual {p1}, Landroidx/core/os/m0;->b()Landroid/os/Bundle;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p1}, Landroidx/core/os/m0;->d()Ljava/lang/String;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {p1}, Landroidx/core/os/m0;->a()Landroid/os/CancellationSignal;

    .line 38
    move-result-object v4

    .line 39
    move-object v5, p2

    .line 40
    move-object v6, p3

    .line 41
    invoke-static/range {v0 .. v6}, Landroidx/core/os/h0;->a(Landroid/os/ProfilingManager;ILandroid/os/Bundle;Ljava/lang/String;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Ljava/util/function/Consumer;)V

    .line 44
    return-void
.end method

.method public static final d(Landroid/content/Context;Ljava/util/function/Consumer;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/function/Consumer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        api = 0x23
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/function/Consumer<",
            "Landroid/os/ProfilingResult;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "listener"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {}, Landroidx/core/os/e0;->a()Ljava/lang/Class;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Landroidx/core/os/f0;->a(Ljava/lang/Object;)Landroid/os/ProfilingManager;

    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0, p1}, Landroidx/core/os/g0;->a(Landroid/os/ProfilingManager;Ljava/util/function/Consumer;)V

    .line 26
    return-void
.end method

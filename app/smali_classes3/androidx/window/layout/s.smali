.class public final Landroidx/window/layout/s;
.super Ljava/lang/Object;
.source "WindowInfoTrackerImpl.kt"

# interfaces
.implements Landroidx/window/layout/o;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "Landroidx/window/layout/s;",
        "Landroidx/window/layout/o;",
        "Landroidx/window/layout/z;",
        "windowMetricsCalculator",
        "Lh4/a;",
        "windowBackend",
        "Landroidx/window/h;",
        "windowSdkExtensions",
        "<init>",
        "(Landroidx/window/layout/z;Lh4/a;Landroidx/window/h;)V",
        "Landroid/content/Context;",
        "context",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/window/layout/v;",
        "g",
        "(Landroid/content/Context;)Lkotlinx/coroutines/flow/i;",
        "Landroid/app/Activity;",
        "activity",
        "f",
        "(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;",
        "b",
        "(Landroid/content/Context;)Landroidx/window/layout/v;",
        "Landroidx/window/layout/z;",
        "c",
        "Lh4/a;",
        "d",
        "Landroidx/window/h;",
        "",
        "Landroidx/window/layout/m;",
        "()Ljava/util/List;",
        "supportedPostures",
        "window_release"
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
.field private final b:Landroidx/window/layout/z;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lh4/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/window/h;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/window/layout/z;Lh4/a;Landroidx/window/h;)V
    .locals 1
    .param p1    # Landroidx/window/layout/z;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lh4/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/window/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "windowMetricsCalculator"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "windowBackend"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "windowSdkExtensions"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-object p1, p0, Landroidx/window/layout/s;->b:Landroidx/window/layout/z;

    .line 21
    iput-object p2, p0, Landroidx/window/layout/s;->c:Lh4/a;

    .line 23
    iput-object p3, p0, Landroidx/window/layout/s;->d:Landroidx/window/h;

    .line 25
    return-void
.end method

.method public static final synthetic h(Landroidx/window/layout/s;)Lh4/a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/window/layout/s;->c:Lh4/a;

    .line 3
    return-object p0
.end method


# virtual methods
.method public b(Landroid/content/Context;)Landroidx/window/layout/v;
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/layout/s;->d:Landroidx/window/h;

    .line 8
    const/16 v1, 0x9

    .line 10
    invoke-virtual {v0, v1}, Landroidx/window/h;->e(I)V

    .line 13
    iget-object v0, p0, Landroidx/window/layout/s;->c:Lh4/a;

    .line 15
    invoke-interface {v0, p1}, Lh4/a;->b(Landroid/content/Context;)Landroidx/window/layout/v;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public c()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/window/layout/m;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/layout/s;->d:Landroidx/window/h;

    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-virtual {v0, v1}, Landroidx/window/h;->e(I)V

    .line 7
    iget-object v0, p0, Landroidx/window/layout/s;->c:Lh4/a;

    .line 9
    invoke-interface {v0}, Lh4/a;->c()Ljava/util/List;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public f(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;
    .locals 2
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/window/layout/v;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/window/layout/s$b;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Landroidx/window/layout/s$b;-><init>(Landroidx/window/layout/s;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 12
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->r(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    .line 15
    move-result-object p1

    .line 16
    invoke-static {}, Lkotlinx/coroutines/j1;->e()Lkotlinx/coroutines/w2;

    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lkotlinx/coroutines/flow/k;->N0(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/flow/i;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public g(Landroid/content/Context;)Lkotlinx/coroutines/flow/i;
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/window/layout/v;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/window/layout/s$a;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Landroidx/window/layout/s$a;-><init>(Landroidx/window/layout/s;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 12
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->r(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    .line 15
    move-result-object p1

    .line 16
    invoke-static {}, Lkotlinx/coroutines/j1;->e()Lkotlinx/coroutines/w2;

    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lkotlinx/coroutines/flow/k;->N0(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/flow/i;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

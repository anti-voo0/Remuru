.class public final Landroidx/compose/runtime/l5;
.super Ljava/lang/Object;
.source "NextFrameEndCallbackQueue.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/l5$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\u0014B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\u00082\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u001b\u0010\u0011\u001a\u00020\u00032\u000c\u0008\u0002\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u001cR\u0011\u0010 \u001a\u00020\u001d8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001e\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Landroidx/compose/runtime/l5;",
        "",
        "Lkotlin/Function0;",
        "",
        "onNewAwaiters",
        "<init>",
        "(Lkotlin/jvm/functions/Function0;)V",
        "action",
        "Landroidx/compose/runtime/m;",
        "j",
        "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;",
        "h",
        "()V",
        "f",
        "Ljava/util/concurrent/CancellationException;",
        "Lkotlinx/coroutines/CancellationException;",
        "cancellationException",
        "c",
        "(Ljava/util/concurrent/CancellationException;)V",
        "Landroidx/compose/runtime/internal/b;",
        "a",
        "Landroidx/compose/runtime/internal/c;",
        "isFrameOngoing",
        "Landroidx/compose/runtime/internal/f;",
        "Landroidx/compose/runtime/l5$a;",
        "b",
        "Landroidx/compose/runtime/internal/f;",
        "frameEndQueue",
        "Lkotlin/jvm/functions/Function0;",
        "",
        "e",
        "()Z",
        "hasAwaiters",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final a:Landroidx/compose/runtime/internal/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/internal/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/internal/f<",
            "Landroidx/compose/runtime/l5$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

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

.method public constructor <init>(Lkotlin/jvm/functions/Function0;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/runtime/internal/c;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 10
    iput-object v0, p0, Landroidx/compose/runtime/l5;->a:Landroidx/compose/runtime/internal/c;

    .line 12
    new-instance v0, Landroidx/compose/runtime/internal/f;

    .line 14
    invoke-direct {v0}, Landroidx/compose/runtime/internal/f;-><init>()V

    .line 17
    iput-object v0, p0, Landroidx/compose/runtime/l5;->b:Landroidx/compose/runtime/internal/f;

    .line 19
    new-instance v0, Landroidx/compose/runtime/k5;

    .line 21
    invoke-direct {v0, p0, p1}, Landroidx/compose/runtime/k5;-><init>(Landroidx/compose/runtime/l5;Lkotlin/jvm/functions/Function0;)V

    .line 24
    iput-object v0, p0, Landroidx/compose/runtime/l5;->c:Lkotlin/jvm/functions/Function0;

    .line 26
    return-void
.end method

.method public static synthetic a(Landroidx/compose/runtime/l5;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/l5;->i(Landroidx/compose/runtime/l5;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/runtime/l5$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/l5$a;->c()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/runtime/l5;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    new-instance p1, Ljava/util/concurrent/CancellationException;

    .line 7
    const-string p2, "scheduler cancelled"

    .line 9
    invoke-direct {p1, p2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/l5;->c(Ljava/util/concurrent/CancellationException;)V

    .line 15
    return-void
.end method

.method private static final g(Landroidx/compose/runtime/l5$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/l5$a;->c()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final i(Landroidx/compose/runtime/l5;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/l5;->a:Landroidx/compose/runtime/internal/c;

    .line 3
    invoke-static {p0}, Landroidx/compose/runtime/internal/b;->g(Landroidx/compose/runtime/internal/c;)Z

    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 9
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 12
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method


# virtual methods
.method public final c(Ljava/util/concurrent/CancellationException;)V
    .locals 1
    .param p1    # Ljava/util/concurrent/CancellationException;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/l5;->b:Landroidx/compose/runtime/internal/f;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/internal/f;->d(Ljava/lang/Throwable;)V

    .line 6
    return-void
.end method

.method public final e()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/l5;->b:Landroidx/compose/runtime/internal/f;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/internal/f;->f()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final f()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/l5;->a:Landroidx/compose/runtime/internal/c;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/l5;->b:Landroidx/compose/runtime/internal/f;

    .line 9
    new-instance v1, Landroidx/compose/runtime/j5;

    .line 11
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 14
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/internal/f;->e(Lkotlin/jvm/functions/Function1;)V

    .line 17
    return-void
.end method

.method public final h()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/l5;->a:Landroidx/compose/runtime/internal/c;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 7
    return-void
.end method

.method public final j(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/runtime/m;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/l5;->b:Landroidx/compose/runtime/internal/f;

    .line 3
    new-instance v1, Landroidx/compose/runtime/l5$a;

    .line 5
    invoke-direct {v1, p1}, Landroidx/compose/runtime/l5$a;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 8
    iget-object p1, p0, Landroidx/compose/runtime/l5;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    invoke-virtual {v0, v1, p1}, Landroidx/compose/runtime/internal/f;->b(Landroidx/compose/runtime/internal/f$a;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

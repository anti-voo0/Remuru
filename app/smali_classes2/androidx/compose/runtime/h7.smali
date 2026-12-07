.class public final Landroidx/compose/runtime/h7;
.super Ljava/lang/Object;
.source "Effects.kt"

# interfaces
.implements Lkotlinx/coroutines/r0;
.implements Landroidx/compose/runtime/f7;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/h7$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/RememberedCoroutineScope\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,629:1\n26#2:630\n33#2:635\n33#2:636\n46#3,4:631\n*S KotlinDebug\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/RememberedCoroutineScope\n*L\n464#1:630\n502#1:635\n536#1:636\n484#1:631,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u000eB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\u000f\u0010\r\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\r\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u000fR\u0018\u0010\u0015\u001a\u00060\u0011j\u0002`\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/compose/runtime/h7;",
        "Lkotlinx/coroutines/r0;",
        "Landroidx/compose/runtime/f7;",
        "Lkotlin/coroutines/CoroutineContext;",
        "parentContext",
        "overlayContext",
        "<init>",
        "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)V",
        "",
        "d",
        "()V",
        "j",
        "w",
        "q",
        "a",
        "Lkotlin/coroutines/CoroutineContext;",
        "b",
        "",
        "Landroidx/compose/runtime/platform/SynchronizedObject;",
        "c",
        "Ljava/lang/Object;",
        "lock",
        "_coroutineContext",
        "getCoroutineContext",
        "()Lkotlin/coroutines/CoroutineContext;",
        "coroutineContext",
        "e",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/RememberedCoroutineScope\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,629:1\n26#2:630\n33#2:635\n33#2:636\n46#3,4:631\n*S KotlinDebug\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/RememberedCoroutineScope\n*L\n464#1:630\n502#1:635\n536#1:636\n484#1:631,4\n*E\n"
    }
.end annotation


# static fields
.field public static final e:Landroidx/compose/runtime/h7$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I = 0x8

.field public static final g:Lkotlin/coroutines/CoroutineContext;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Lkotlin/coroutines/CoroutineContext;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/coroutines/CoroutineContext;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private volatile d:Lkotlin/coroutines/CoroutineContext;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/h7$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/h7;->e:Landroidx/compose/runtime/h7$a;

    .line 8
    new-instance v0, Landroidx/compose/runtime/n;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/compose/runtime/h7;->g:Lkotlin/coroutines/CoroutineContext;

    .line 15
    return-void
.end method

.method public constructor <init>(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)V
    .locals 0
    .param p1    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/h7;->a:Lkotlin/coroutines/CoroutineContext;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/h7;->b:Lkotlin/coroutines/CoroutineContext;

    .line 8
    iput-object p0, p0, Landroidx/compose/runtime/h7;->c:Ljava/lang/Object;

    .line 10
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/runtime/h7;)Lkotlin/coroutines/CoroutineContext;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/h7;->b:Lkotlin/coroutines/CoroutineContext;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/runtime/h7;)Lkotlin/coroutines/CoroutineContext;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/h7;->a:Lkotlin/coroutines/CoroutineContext;

    .line 3
    return-object p0
.end method


# virtual methods
.method public final d()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/h7;->c:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/h7;->d:Lkotlin/coroutines/CoroutineContext;

    .line 6
    if-nez v1, :cond_0

    .line 8
    sget-object v1, Landroidx/compose/runtime/h7;->g:Lkotlin/coroutines/CoroutineContext;

    .line 10
    iput-object v1, p0, Landroidx/compose/runtime/h7;->d:Lkotlin/coroutines/CoroutineContext;

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    new-instance v2, Landroidx/compose/runtime/e2;

    .line 17
    invoke-direct {v2}, Landroidx/compose/runtime/e2;-><init>()V

    .line 20
    invoke-static {v1, v2}, Lkotlinx/coroutines/o2;->f(Lkotlin/coroutines/CoroutineContext;Ljava/util/concurrent/CancellationException;)V

    .line 23
    :goto_0
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v0

    .line 28
    throw v1
.end method

.method public getCoroutineContext()Lkotlin/coroutines/CoroutineContext;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/h7;->d:Lkotlin/coroutines/CoroutineContext;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v1, Landroidx/compose/runtime/h7;->g:Lkotlin/coroutines/CoroutineContext;

    .line 7
    if-ne v0, v1, :cond_4

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/h7;->a:Lkotlin/coroutines/CoroutineContext;

    .line 11
    sget-object v1, Landroidx/compose/runtime/tooling/n;->b:Landroidx/compose/runtime/tooling/n$a;

    .line 13
    invoke-interface {v0, v1}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/compose/runtime/tooling/n;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    sget-object v1, Lkotlinx/coroutines/n0;->Y1:Lkotlinx/coroutines/n0$b;

    .line 23
    new-instance v2, Landroidx/compose/runtime/h7$b;

    .line 25
    invoke-direct {v2, v1, v0, p0}, Landroidx/compose/runtime/h7$b;-><init>(Lkotlinx/coroutines/n0$b;Landroidx/compose/runtime/tooling/n;Landroidx/compose/runtime/h7;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sget-object v2, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 31
    :goto_0
    iget-object v0, p0, Landroidx/compose/runtime/h7;->c:Ljava/lang/Object;

    .line 33
    monitor-enter v0

    .line 34
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/h7;->d:Lkotlin/coroutines/CoroutineContext;

    .line 36
    if-nez v1, :cond_2

    .line 38
    iget-object v1, p0, Landroidx/compose/runtime/h7;->a:Lkotlin/coroutines/CoroutineContext;

    .line 40
    sget-object v3, Lkotlinx/coroutines/m2;->Z1:Lkotlinx/coroutines/m2$b;

    .line 42
    invoke-interface {v1, v3}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Lkotlinx/coroutines/m2;

    .line 48
    new-instance v4, Lkotlinx/coroutines/n2;

    .line 50
    invoke-direct {v4, v3}, Lkotlinx/coroutines/n2;-><init>(Lkotlinx/coroutines/m2;)V

    .line 53
    invoke-interface {v1, v4}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 56
    move-result-object v1

    .line 57
    iget-object v3, p0, Landroidx/compose/runtime/h7;->b:Lkotlin/coroutines/CoroutineContext;

    .line 59
    invoke-interface {v1, v3}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v1, v2}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 66
    move-result-object v1

    .line 67
    goto :goto_1

    .line 68
    :catchall_0
    move-exception v1

    .line 69
    goto :goto_2

    .line 70
    :cond_2
    sget-object v3, Landroidx/compose/runtime/h7;->g:Lkotlin/coroutines/CoroutineContext;

    .line 72
    if-ne v1, v3, :cond_3

    .line 74
    iget-object v1, p0, Landroidx/compose/runtime/h7;->a:Lkotlin/coroutines/CoroutineContext;

    .line 76
    sget-object v3, Lkotlinx/coroutines/m2;->Z1:Lkotlinx/coroutines/m2$b;

    .line 78
    invoke-interface {v1, v3}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 81
    move-result-object v3

    .line 82
    check-cast v3, Lkotlinx/coroutines/m2;

    .line 84
    new-instance v4, Lkotlinx/coroutines/n2;

    .line 86
    invoke-direct {v4, v3}, Lkotlinx/coroutines/n2;-><init>(Lkotlinx/coroutines/m2;)V

    .line 89
    new-instance v3, Landroidx/compose/runtime/e2;

    .line 91
    invoke-direct {v3}, Landroidx/compose/runtime/e2;-><init>()V

    .line 94
    invoke-virtual {v4, v3}, Lkotlinx/coroutines/s2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 97
    invoke-interface {v1, v4}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 100
    move-result-object v1

    .line 101
    iget-object v3, p0, Landroidx/compose/runtime/h7;->b:Lkotlin/coroutines/CoroutineContext;

    .line 103
    invoke-interface {v1, v3}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 106
    move-result-object v1

    .line 107
    invoke-interface {v1, v2}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 110
    move-result-object v1

    .line 111
    sget-boolean v2, Landroidx/compose/runtime/tooling/h;->b:Z

    .line 113
    if-eqz v2, :cond_3

    .line 115
    sget-object v2, Landroidx/compose/runtime/i7;->d:Landroidx/compose/runtime/i7;

    .line 117
    invoke-interface {v1, v2}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 120
    move-result-object v1

    .line 121
    :cond_3
    :goto_1
    iput-object v1, p0, Landroidx/compose/runtime/h7;->d:Lkotlin/coroutines/CoroutineContext;

    .line 123
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    monitor-exit v0

    .line 126
    move-object v0, v1

    .line 127
    :cond_4
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 130
    return-object v0

    .line 131
    :goto_2
    monitor-exit v0

    .line 132
    throw v1
.end method

.method public j()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public q()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/h7;->d()V

    .line 4
    return-void
.end method

.method public w()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/h7;->d()V

    .line 4
    return-void
.end method

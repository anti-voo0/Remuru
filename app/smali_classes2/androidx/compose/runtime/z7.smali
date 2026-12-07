.class public final Landroidx/compose/runtime/z7;
.super Ljava/lang/Object;
.source "SnapshotFlow.kt"


# annotations
.annotation build Landroidx/compose/runtime/a2;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotFlowManager\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,587:1\n49#2,4:588\n49#2,4:592\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotFlowManager\n*L\n103#1:588,4\n140#1:592,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J1\u0010\n\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00042\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0008H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\u000c\u001a\u00020\u00062\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000e\u0010\u0003R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/runtime/z7;",
        "",
        "<init>",
        "()V",
        "T",
        "Lkotlinx/coroutines/channels/m0;",
        "",
        "channel",
        "Lkotlin/Function0;",
        "block",
        "c",
        "(Lkotlinx/coroutines/channels/m0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "b",
        "(Lkotlinx/coroutines/channels/m0;)V",
        "a",
        "Landroidx/compose/runtime/a8;",
        "Landroidx/compose/runtime/a8;",
        "managerImpl",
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
        "SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotFlowManager\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,587:1\n49#2,4:588\n49#2,4:592\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotFlowManager\n*L\n103#1:588,4\n140#1:592,4\n*E\n"
    }
.end annotation


# static fields
.field public static final b:I = 0x8


# instance fields
.field private a:Landroidx/compose/runtime/a8;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/runtime/s7;

    .line 6
    invoke-direct {v0}, Landroidx/compose/runtime/s7;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/compose/runtime/z7;->a:Landroidx/compose/runtime/a8;

    .line 11
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/z7;->a:Landroidx/compose/runtime/a8;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-nez v1, :cond_1

    .line 10
    const-string v1, "Called dispose on a manager that has been disposed of"

    .line 12
    invoke-static {v1}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 15
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/runtime/a8;->c()V

    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Landroidx/compose/runtime/z7;->a:Landroidx/compose/runtime/a8;

    .line 21
    return-void
.end method

.method public final b(Lkotlinx/coroutines/channels/m0;)V
    .locals 1
    .param p1    # Lkotlinx/coroutines/channels/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/m0<",
            "-",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/z7;->a:Landroidx/compose/runtime/a8;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/a8;->f(Lkotlinx/coroutines/channels/m0;)V

    .line 8
    :cond_0
    return-void
.end method

.method public final c(Lkotlinx/coroutines/channels/m0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lkotlinx/coroutines/channels/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/channels/m0<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/z7;->a:Landroidx/compose/runtime/a8;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-nez v0, :cond_1

    .line 10
    const-string v0, "Called runAndWatch on a manager that has been disposed of"

    .line 12
    invoke-static {v0}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 15
    :cond_1
    iget-object v0, p0, Landroidx/compose/runtime/z7;->a:Landroidx/compose/runtime/a8;

    .line 17
    instance-of v1, v0, Landroidx/compose/runtime/s7;

    .line 19
    if-eqz v1, :cond_2

    .line 21
    check-cast v0, Landroidx/compose/runtime/s7;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/runtime/s7;->l()Lkotlinx/coroutines/channels/m0;

    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_2

    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_2

    .line 35
    invoke-virtual {v0}, Landroidx/compose/runtime/s7;->m()Landroidx/compose/runtime/z4;

    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Landroidx/compose/runtime/z7;->a:Landroidx/compose/runtime/a8;

    .line 41
    :cond_2
    iget-object v0, p0, Landroidx/compose/runtime/z7;->a:Landroidx/compose/runtime/a8;

    .line 43
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 46
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/a8;->g(Lkotlinx/coroutines/channels/m0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

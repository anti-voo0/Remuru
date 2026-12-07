.class public final Landroidx/work/impl/e0;
.super Ljava/lang/Object;
.source "UnfinishedWorkListener.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\u001a+\u0010\u0008\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "Landroid/content/Context;",
        "appContext",
        "Landroidx/work/c;",
        "configuration",
        "Landroidx/work/impl/WorkDatabase;",
        "db",
        "",
        "c",
        "(Lkotlinx/coroutines/r0;Landroid/content/Context;Landroidx/work/c;Landroidx/work/impl/WorkDatabase;)V",
        "",
        "a",
        "Ljava/lang/String;",
        "TAG",
        "",
        "b",
        "I",
        "DELAY_MS",
        "",
        "J",
        "MAX_DELAY_MS",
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

.field private static final b:I = 0x7530

.field private static final c:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-string v0, "UnfinishedWorkListener"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "tagWithPrefix(\"UnfinishedWorkListener\")"

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    sput-object v0, Landroidx/work/impl/e0;->a:Ljava/lang/String;

    .line 14
    sget-object v0, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 16
    const-wide/16 v1, 0x1

    .line 18
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 21
    move-result-wide v0

    .line 22
    sput-wide v0, Landroidx/work/impl/e0;->c:J

    .line 24
    return-void
.end method

.method public static final synthetic a()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/work/impl/e0;->c:J

    .line 3
    return-wide v0
.end method

.method public static final synthetic b()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/work/impl/e0;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public static final c(Lkotlinx/coroutines/r0;Landroid/content/Context;Landroidx/work/c;Landroidx/work/impl/WorkDatabase;)V
    .locals 2
    .param p0    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/work/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "appContext"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "configuration"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "db"

    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-static {p1, p2}, Landroidx/work/impl/utils/i0;->b(Landroid/content/Context;Landroidx/work/c;)Z

    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_0

    .line 27
    invoke-virtual {p3}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 30
    move-result-object p2

    .line 31
    invoke-interface {p2}, Landroidx/work/impl/model/y;->L()Lkotlinx/coroutines/flow/i;

    .line 34
    move-result-object p2

    .line 35
    new-instance p3, Landroidx/work/impl/e0$a;

    .line 37
    const/4 v0, 0x4

    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-direct {p3, v0, v1}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 42
    new-instance v0, Lkotlinx/coroutines/flow/x$f;

    .line 44
    invoke-direct {v0, p2, p3}, Lkotlinx/coroutines/flow/x$f;-><init>(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function4;)V

    .line 47
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->W(Lkotlinx/coroutines/flow/i;)Lkotlinx/coroutines/flow/i;

    .line 50
    move-result-object p2

    .line 51
    invoke-static {p2}, Lkotlinx/coroutines/flow/k;->g0(Lkotlinx/coroutines/flow/i;)Lkotlinx/coroutines/flow/i;

    .line 54
    move-result-object p2

    .line 55
    new-instance p3, Landroidx/work/impl/e0$b;

    .line 57
    invoke-direct {p3, p1, v1}, Landroidx/work/impl/e0$b;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 60
    new-instance p1, Lkotlinx/coroutines/flow/e0$j;

    .line 62
    invoke-direct {p1, p2, p3}, Lkotlinx/coroutines/flow/e0$j;-><init>(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)V

    .line 65
    invoke-static {p1, p0}, Lkotlinx/coroutines/flow/k;->U0(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;

    .line 68
    :cond_0
    return-void
.end method

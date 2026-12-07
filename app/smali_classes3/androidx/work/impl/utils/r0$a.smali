.class final Landroidx/work/impl/utils/r0$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "WorkForeground.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/utils/r0;->b(Landroid/content/Context;Landroidx/work/impl/model/x;Landroidx/work/c0;Landroidx/work/r;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/r0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Void;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWorkForeground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkForeground.kt\nandroidx/work/impl/utils/WorkForegroundKt$workForeground$2\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,55:1\n19#2:56\n*S KotlinDebug\n*F\n+ 1 WorkForeground.kt\nandroidx/work/impl/utils/WorkForegroundKt$workForeground$2\n*L\n49#1:56\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "Ljava/lang/Void;",
        "kotlin.jvm.PlatformType",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)Ljava/lang/Void;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2"
    f = "WorkForeground.kt"
    i = {}
    l = {
        0x2a,
        0x32
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nWorkForeground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkForeground.kt\nandroidx/work/impl/utils/WorkForegroundKt$workForeground$2\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,55:1\n19#2:56\n*S KotlinDebug\n*F\n+ 1 WorkForeground.kt\nandroidx/work/impl/utils/WorkForegroundKt$workForeground$2\n*L\n49#1:56\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/work/c0;

.field final synthetic c:Landroidx/work/impl/model/x;

.field final synthetic d:Landroidx/work/r;

.field final synthetic e:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroidx/work/c0;Landroidx/work/impl/model/x;Landroidx/work/r;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/c0;",
            "Landroidx/work/impl/model/x;",
            "Landroidx/work/r;",
            "Landroid/content/Context;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/impl/utils/r0$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/utils/r0$a;->b:Landroidx/work/c0;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/utils/r0$a;->c:Landroidx/work/impl/model/x;

    .line 5
    iput-object p3, p0, Landroidx/work/impl/utils/r0$a;->d:Landroidx/work/r;

    .line 7
    iput-object p4, p0, Landroidx/work/impl/utils/r0$a;->e:Landroid/content/Context;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/work/impl/utils/r0$a;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/utils/r0$a;->b:Landroidx/work/c0;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/utils/r0$a;->c:Landroidx/work/impl/model/x;

    .line 7
    iget-object v3, p0, Landroidx/work/impl/utils/r0$a;->d:Landroidx/work/r;

    .line 9
    iget-object v4, p0, Landroidx/work/impl/utils/r0$a;->e:Landroid/content/Context;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/work/impl/utils/r0$a;-><init>(Landroidx/work/c0;Landroidx/work/impl/model/x;Landroidx/work/r;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/utils/r0$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/work/impl/utils/r0$a;->a:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 9
    if-eq v1, v3, :cond_1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 16
    return-object p1

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1

    .line 25
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 32
    iget-object p1, p0, Landroidx/work/impl/utils/r0$a;->b:Landroidx/work/c0;

    .line 34
    invoke-virtual {p1}, Landroidx/work/c0;->d()Lcom/google/common/util/concurrent/t1;

    .line 37
    move-result-object p1

    .line 38
    iget-object v1, p0, Landroidx/work/impl/utils/r0$a;->b:Landroidx/work/c0;

    .line 40
    iput v3, p0, Landroidx/work/impl/utils/r0$a;->a:I

    .line 42
    invoke-static {p1, v1, p0}, Landroidx/work/impl/m1;->d(Lcom/google/common/util/concurrent/t1;Landroidx/work/c0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    if-ne p1, v0, :cond_3

    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_0
    check-cast p1, Landroidx/work/q;

    .line 51
    if-eqz p1, :cond_5

    .line 53
    invoke-static {}, Landroidx/work/impl/utils/r0;->a()Ljava/lang/String;

    .line 56
    iget-object v1, p0, Landroidx/work/impl/utils/r0$a;->c:Landroidx/work/impl/model/x;

    .line 58
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 61
    move-result-object v3

    .line 62
    iget-object v1, v1, Landroidx/work/impl/model/x;->c:Ljava/lang/String;

    .line 64
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    iget-object v1, p0, Landroidx/work/impl/utils/r0$a;->d:Landroidx/work/r;

    .line 69
    iget-object v3, p0, Landroidx/work/impl/utils/r0$a;->e:Landroid/content/Context;

    .line 71
    iget-object v4, p0, Landroidx/work/impl/utils/r0$a;->b:Landroidx/work/c0;

    .line 73
    invoke-virtual {v4}, Landroidx/work/c0;->e()Ljava/util/UUID;

    .line 76
    move-result-object v4

    .line 77
    invoke-interface {v1, v3, v4, p1}, Landroidx/work/r;->a(Landroid/content/Context;Ljava/util/UUID;Landroidx/work/q;)Lcom/google/common/util/concurrent/t1;

    .line 80
    move-result-object p1

    .line 81
    iput v2, p0, Landroidx/work/impl/utils/r0$a;->a:I

    .line 83
    invoke-static {p1, p0}, Landroidx/concurrent/futures/f;->b(Lcom/google/common/util/concurrent/t1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v0, :cond_4

    .line 89
    :goto_1
    return-object v0

    .line 90
    :cond_4
    return-object p1

    .line 91
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 93
    const-string v0, "Worker was marked important ("

    .line 95
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    iget-object v0, p0, Landroidx/work/impl/utils/r0$a;->c:Landroidx/work/impl/model/x;

    .line 100
    iget-object v0, v0, Landroidx/work/impl/model/x;->c:Ljava/lang/String;

    .line 102
    const-string v1, ") but did not provide ForegroundInfo"

    .line 104
    invoke-static {p1, v0, v1}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 107
    move-result-object p1

    .line 108
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 110
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 113
    throw v0
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Void;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/utils/r0$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/work/impl/utils/r0$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/work/impl/utils/r0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

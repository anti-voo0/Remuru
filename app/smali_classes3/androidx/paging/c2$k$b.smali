.class public final Landroidx/paging/c2$k$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "FlowExt.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/c2$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/paging/b5<",
        "Landroidx/paging/b2<",
        "TValue;>;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,208:1\n13537#2,3:209\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n*L\n129#1:209,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0002\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u0001H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "R",
        "Landroidx/paging/b5;",
        "",
        "<anonymous>",
        "(Landroidx/paging/b5;)V",
        "androidx/paging/n0$a"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1"
    f = "PageFetcher.kt"
    i = {}
    l = {
        0x92
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,208:1\n13537#2,3:209\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n*L\n129#1:209,3\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Lkotlinx/coroutines/flow/i;

.field final synthetic d:Lkotlinx/coroutines/flow/i;

.field final synthetic e:Landroidx/paging/z1;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/Continuation;Landroidx/paging/z1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/c2$k$b;->c:Lkotlinx/coroutines/flow/i;

    .line 3
    iput-object p2, p0, Landroidx/paging/c2$k$b;->d:Lkotlinx/coroutines/flow/i;

    .line 5
    iput-object p4, p0, Landroidx/paging/c2$k$b;->e:Landroidx/paging/z1;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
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
    new-instance v0, Landroidx/paging/c2$k$b;

    .line 3
    iget-object v1, p0, Landroidx/paging/c2$k$b;->c:Lkotlinx/coroutines/flow/i;

    .line 5
    iget-object v2, p0, Landroidx/paging/c2$k$b;->d:Lkotlinx/coroutines/flow/i;

    .line 7
    iget-object v3, p0, Landroidx/paging/c2$k$b;->e:Landroidx/paging/z1;

    .line 9
    invoke-direct {v0, v1, v2, p2, v3}, Landroidx/paging/c2$k$b;-><init>(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/Continuation;Landroidx/paging/z1;)V

    .line 12
    iput-object p1, v0, Landroidx/paging/c2$k$b;->b:Ljava/lang/Object;

    .line 14
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/paging/b5;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/paging/c2$k$b;->j(Landroidx/paging/b5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    sget-object v4, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 8
    iget v5, v0, Landroidx/paging/c2$k$b;->a:I

    .line 10
    if-eqz v5, :cond_1

    .line 12
    if-ne v5, v3, :cond_0

    .line 14
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 17
    goto/16 :goto_1

    .line 19
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 21
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    throw v1

    .line 27
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 30
    iget-object v5, v0, Landroidx/paging/c2$k$b;->b:Ljava/lang/Object;

    .line 32
    move-object v6, v5

    .line 33
    check-cast v6, Landroidx/paging/b5;

    .line 35
    new-instance v8, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 37
    invoke-direct {v8, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 40
    new-instance v10, Landroidx/paging/j5;

    .line 42
    new-instance v5, Landroidx/paging/c2$k$b$a;

    .line 44
    iget-object v7, v0, Landroidx/paging/c2$k$b;->e:Landroidx/paging/z1;

    .line 46
    const/4 v9, 0x0

    .line 47
    invoke-direct {v5, v6, v9, v7}, Landroidx/paging/c2$k$b$a;-><init>(Landroidx/paging/b5;Lkotlin/coroutines/Continuation;Landroidx/paging/z1;)V

    .line 50
    invoke-direct {v10, v5}, Landroidx/paging/j5;-><init>(Lkotlin/jvm/functions/Function4;)V

    .line 53
    invoke-static {v9, v3, v9}, Lkotlinx/coroutines/o2;->c(Lkotlinx/coroutines/m2;ILjava/lang/Object;)Lkotlinx/coroutines/a0;

    .line 56
    move-result-object v5

    .line 57
    iget-object v7, v0, Landroidx/paging/c2$k$b;->c:Lkotlinx/coroutines/flow/i;

    .line 59
    iget-object v9, v0, Landroidx/paging/c2$k$b;->d:Lkotlinx/coroutines/flow/i;

    .line 61
    new-array v13, v2, [Lkotlinx/coroutines/flow/i;

    .line 63
    aput-object v7, v13, v1

    .line 65
    aput-object v9, v13, v3

    .line 67
    move v11, v1

    .line 68
    :goto_0
    if-ge v1, v2, :cond_2

    .line 70
    aget-object v7, v13, v1

    .line 72
    add-int/lit8 v14, v11, 0x1

    .line 74
    new-instance v9, Landroidx/paging/c2$k$b$b;

    .line 76
    const/4 v12, 0x0

    .line 77
    move-object/from16 v16, v9

    .line 79
    move-object v9, v6

    .line 80
    move-object/from16 v6, v16

    .line 82
    invoke-direct/range {v6 .. v12}, Landroidx/paging/c2$k$b$b;-><init>(Lkotlinx/coroutines/flow/i;Ljava/util/concurrent/atomic/AtomicInteger;Landroidx/paging/b5;Landroidx/paging/j5;ILkotlin/coroutines/Continuation;)V

    .line 85
    move-object v12, v9

    .line 86
    move-object v9, v6

    .line 87
    move-object v6, v12

    .line 88
    move-object v12, v8

    .line 89
    move-object v15, v10

    .line 90
    const/4 v10, 0x2

    .line 91
    const/4 v11, 0x0

    .line 92
    const/4 v8, 0x0

    .line 93
    move-object v7, v5

    .line 94
    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 97
    add-int/2addr v1, v3

    .line 98
    move-object v8, v12

    .line 99
    move v11, v14

    .line 100
    move-object v10, v15

    .line 101
    goto :goto_0

    .line 102
    :cond_2
    move-object v7, v5

    .line 103
    new-instance v1, Landroidx/paging/c2$k$b$c;

    .line 105
    invoke-direct {v1, v7}, Landroidx/paging/c2$k$b$c;-><init>(Lkotlinx/coroutines/a0;)V

    .line 108
    iput v3, v0, Landroidx/paging/c2$k$b;->a:I

    .line 110
    invoke-interface {v6, v1, v0}, Landroidx/paging/b5;->l0(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 113
    move-result-object v1

    .line 114
    if-ne v1, v4, :cond_3

    .line 116
    return-object v4

    .line 117
    :cond_3
    :goto_1
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    return-object v1
.end method

.method public final j(Landroidx/paging/b5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b5<",
            "Landroidx/paging/b2<",
            "TValue;>;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/paging/c2$k$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/paging/c2$k$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/paging/c2$k$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

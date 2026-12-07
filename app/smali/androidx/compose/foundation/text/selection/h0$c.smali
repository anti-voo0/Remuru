.class final Landroidx/compose/foundation/text/selection/h0$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "PlatformSelectionBehaviors.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/h0;->s(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "-TT;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,363:1\n116#2,11:364\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2\n*L\n269#1:364,11\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u0000*\u00020\u0001H\n"
    }
    d2 = {
        "T",
        "Lkotlinx/coroutines/r0;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2"
    f = "PlatformSelectionBehaviors.android.kt"
    i = {
        0x0,
        0x1
    }
    l = {
        0x171,
        0x111,
        0x11a
    }
    m = "invokeSuspend"
    n = {
        "$this$withLock_u24default$iv",
        "$this$withLock_u24default$iv"
    }
    s = {
        "L$0",
        "L$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,363:1\n116#2,11:364\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2\n*L\n269#1:364,11\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Landroidx/compose/foundation/text/selection/h0;

.field final synthetic e:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroid/view/textclassifier/TextClassifier;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/h0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/h0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroid/view/textclassifier/TextClassifier;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/selection/h0$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/h0$c;->d:Landroidx/compose/foundation/text/selection/h0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/h0$c;->e:Lkotlin/jvm/functions/Function2;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Landroidx/compose/foundation/text/selection/h0$c;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/h0$c;->d:Landroidx/compose/foundation/text/selection/h0;

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/h0$c;->e:Lkotlin/jvm/functions/Function2;

    .line 7
    invoke-direct {p1, v0, v1, p2}, Landroidx/compose/foundation/text/selection/h0$c;-><init>(Landroidx/compose/foundation/text/selection/h0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 10
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/h0$c;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/selection/h0$c;->c:I

    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 11
    if-eq v1, v4, :cond_2

    .line 13
    if-eq v1, v3, :cond_1

    .line 15
    if-ne v1, v2, :cond_0

    .line 17
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1

    .line 29
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/h0$c;->a:Ljava/lang/Object;

    .line 31
    check-cast v1, Lkotlinx/coroutines/sync/a;

    .line 33
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    goto :goto_2

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto/16 :goto_4

    .line 40
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/h0$c;->b:Ljava/lang/Object;

    .line 42
    check-cast v1, Landroidx/compose/foundation/text/selection/h0;

    .line 44
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/h0$c;->a:Ljava/lang/Object;

    .line 46
    check-cast v4, Lkotlinx/coroutines/sync/a;

    .line 48
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    move-object p1, v4

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 56
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/h0$c;->d:Landroidx/compose/foundation/text/selection/h0;

    .line 58
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/h0;->g(Landroidx/compose/foundation/text/selection/h0;)Lkotlinx/coroutines/sync/a;

    .line 61
    move-result-object p1

    .line 62
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/h0$c;->d:Landroidx/compose/foundation/text/selection/h0;

    .line 64
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/h0$c;->a:Ljava/lang/Object;

    .line 66
    iput-object v1, p0, Landroidx/compose/foundation/text/selection/h0$c;->b:Ljava/lang/Object;

    .line 68
    iput v4, p0, Landroidx/compose/foundation/text/selection/h0$c;->c:I

    .line 70
    invoke-interface {p1, v5, p0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    move-result-object v4

    .line 74
    if-ne v4, v0, :cond_4

    .line 76
    goto :goto_3

    .line 77
    :cond_4
    :goto_0
    :try_start_1
    invoke-static {v1}, Landroidx/compose/foundation/text/selection/h0;->i(Landroidx/compose/foundation/text/selection/h0;)Landroid/view/textclassifier/TextClassifier;

    .line 80
    move-result-object v4

    .line 81
    if-eqz v4, :cond_5

    .line 83
    invoke-static {v4}, Landroidx/compose/foundation/text/selection/i0;->a(Landroid/view/textclassifier/TextClassifier;)Z

    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_7

    .line 89
    goto :goto_1

    .line 90
    :catchall_1
    move-exception v0

    .line 91
    move-object v1, p1

    .line 92
    move-object p1, v0

    .line 93
    goto :goto_4

    .line 94
    :cond_5
    :goto_1
    new-instance v4, Landroidx/compose/foundation/text/selection/h0$c$b;

    .line 96
    invoke-direct {v4, v1, v5}, Landroidx/compose/foundation/text/selection/h0$c$b;-><init>(Landroidx/compose/foundation/text/selection/h0;Lkotlin/coroutines/Continuation;)V

    .line 99
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/h0$c;->a:Ljava/lang/Object;

    .line 101
    iput-object v5, p0, Landroidx/compose/foundation/text/selection/h0$c;->b:Ljava/lang/Object;

    .line 103
    iput v3, p0, Landroidx/compose/foundation/text/selection/h0$c;->c:I

    .line 105
    const-wide/16 v6, 0x12c

    .line 107
    invoke-static {v6, v7, v4, p0}, Lkotlinx/coroutines/w3;->e(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 111
    if-ne v1, v0, :cond_6

    .line 113
    goto :goto_3

    .line 114
    :cond_6
    move-object v8, v1

    .line 115
    move-object v1, p1

    .line 116
    move-object p1, v8

    .line 117
    :goto_2
    :try_start_2
    move-object v4, p1

    .line 118
    check-cast v4, Landroid/view/textclassifier/TextClassifier;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 120
    move-object p1, v1

    .line 121
    :cond_7
    invoke-interface {p1, v5}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 124
    new-instance p1, Landroidx/compose/foundation/text/selection/h0$c$a;

    .line 126
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/h0$c;->e:Lkotlin/jvm/functions/Function2;

    .line 128
    invoke-direct {p1, v4, v1, v5}, Landroidx/compose/foundation/text/selection/h0$c$a;-><init>(Landroid/view/textclassifier/TextClassifier;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 131
    iput-object v5, p0, Landroidx/compose/foundation/text/selection/h0$c;->a:Ljava/lang/Object;

    .line 133
    iput-object v5, p0, Landroidx/compose/foundation/text/selection/h0$c;->b:Ljava/lang/Object;

    .line 135
    iput v2, p0, Landroidx/compose/foundation/text/selection/h0$c;->c:I

    .line 137
    const-wide/16 v1, 0xc8

    .line 139
    invoke-static {v1, v2, p1, p0}, Lkotlinx/coroutines/w3;->e(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 142
    move-result-object p1

    .line 143
    if-ne p1, v0, :cond_8

    .line 145
    :goto_3
    return-object v0

    .line 146
    :cond_8
    return-object p1

    .line 147
    :goto_4
    invoke-interface {v1, v5}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 150
    throw p1
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/h0$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/selection/h0$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/h0$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

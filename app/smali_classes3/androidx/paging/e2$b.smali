.class public final Landroidx/paging/e2$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "FlowExt.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/e2;->s(Lkotlinx/coroutines/flow/i;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function3<",
        "Lkotlinx/coroutines/flow/j<",
        "-",
        "Landroidx/paging/o0;",
        ">;",
        "Ljava/lang/Integer;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$simpleFlatMapLatest$1\n+ 2 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n+ 3 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 6 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 7 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,208:1\n269#2:209\n273#2,2:219\n275#2,4:222\n280#2,5:227\n471#3:210\n116#4,8:211\n125#4:221\n126#4:226\n49#5:232\n51#5:236\n46#6:233\n51#6:235\n105#7:234\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n*L\n269#1:210\n269#1:211,8\n269#1:221\n269#1:226\n284#1:232\n284#1:236\n284#1:233\n284#1:235\n284#1:234\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0006\u001a\u00020\u0004\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n\u00a8\u0006\u0005"
    }
    d2 = {
        "R",
        "T",
        "Lkotlinx/coroutines/flow/j;",
        "it",
        "",
        "androidx/paging/n0$b",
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
    c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1"
    f = "PageFetcherSnapshot.kt"
    i = {
        0x0,
        0x0,
        0x0
    }
    l = {
        0xd8,
        0x56
    }
    m = "invokeSuspend"
    n = {
        "this_$iv",
        "$this$withLock_u24default$iv$iv",
        "generationId"
    }
    s = {
        "L$1",
        "L$2",
        "I$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$simpleFlatMapLatest$1\n+ 2 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n+ 3 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 6 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 7 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,208:1\n269#2:209\n273#2,2:219\n275#2,4:222\n280#2,5:227\n471#3:210\n116#4,8:211\n125#4:221\n126#4:226\n49#5:232\n51#5:236\n46#6:233\n51#6:235\n105#7:234\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n*L\n269#1:210\n269#1:211,8\n269#1:221\n269#1:226\n284#1:232\n284#1:236\n284#1:233\n284#1:235\n284#1:234\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/paging/e2;

.field final synthetic e:Landroidx/paging/r1;

.field f:Ljava/lang/Object;

.field g:I


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Landroidx/paging/e2;Landroidx/paging/r1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/paging/e2$b;->d:Landroidx/paging/e2;

    .line 3
    iput-object p3, p0, Landroidx/paging/e2$b;->e:Landroidx/paging/r1;

    .line 5
    const/4 p2, 0x3

    .line 6
    invoke-direct {p0, p2, p1}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/paging/e2$b;->a:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 10
    if-eq v1, v3, :cond_1

    .line 12
    if-ne v1, v2, :cond_0

    .line 14
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 17
    goto/16 :goto_3

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    throw p1

    .line 27
    :cond_1
    iget v1, p0, Landroidx/paging/e2$b;->g:I

    .line 29
    iget-object v5, p0, Landroidx/paging/e2$b;->f:Ljava/lang/Object;

    .line 31
    check-cast v5, Lkotlinx/coroutines/sync/a;

    .line 33
    iget-object v6, p0, Landroidx/paging/e2$b;->c:Ljava/lang/Object;

    .line 35
    check-cast v6, Landroidx/paging/g2$a;

    .line 37
    iget-object v7, p0, Landroidx/paging/e2$b;->b:Ljava/lang/Object;

    .line 39
    check-cast v7, Lkotlinx/coroutines/flow/j;

    .line 41
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 48
    iget-object p1, p0, Landroidx/paging/e2$b;->b:Ljava/lang/Object;

    .line 50
    move-object v7, p1

    .line 51
    check-cast v7, Lkotlinx/coroutines/flow/j;

    .line 53
    iget-object p1, p0, Landroidx/paging/e2$b;->c:Ljava/lang/Object;

    .line 55
    check-cast p1, Ljava/lang/Number;

    .line 57
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 60
    move-result v1

    .line 61
    iget-object p1, p0, Landroidx/paging/e2$b;->d:Landroidx/paging/e2;

    .line 63
    invoke-static {p1}, Landroidx/paging/e2;->m(Landroidx/paging/e2;)Landroidx/paging/g2$a;

    .line 66
    move-result-object v6

    .line 67
    invoke-static {v6}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 70
    move-result-object v5

    .line 71
    iput-object v7, p0, Landroidx/paging/e2$b;->b:Ljava/lang/Object;

    .line 73
    iput-object v6, p0, Landroidx/paging/e2$b;->c:Ljava/lang/Object;

    .line 75
    iput-object v5, p0, Landroidx/paging/e2$b;->f:Ljava/lang/Object;

    .line 77
    iput v1, p0, Landroidx/paging/e2$b;->g:I

    .line 79
    iput v3, p0, Landroidx/paging/e2$b;->a:I

    .line 81
    invoke-interface {v5, v4, p0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v0, :cond_3

    .line 87
    goto/16 :goto_2

    .line 89
    :cond_3
    :goto_0
    :try_start_0
    invoke-static {v6}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 96
    move-result-object v6

    .line 97
    iget-object v8, p0, Landroidx/paging/e2$b;->e:Landroidx/paging/r1;

    .line 99
    invoke-virtual {v6, v8}, Landroidx/paging/z1;->a(Landroidx/paging/r1;)Landroidx/paging/o1;

    .line 102
    move-result-object v6

    .line 103
    sget-object v8, Landroidx/paging/o1$c;->b:Landroidx/paging/o1$c$a;

    .line 105
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    invoke-static {}, Landroidx/paging/o1$c;->b()Landroidx/paging/o1$c;

    .line 111
    move-result-object v9

    .line 112
    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    move-result v6

    .line 116
    const/4 v9, 0x0

    .line 117
    if-eqz v6, :cond_4

    .line 119
    new-array p1, v9, [Landroidx/paging/o0;

    .line 121
    new-instance v1, Lkotlinx/coroutines/flow/l$k;

    .line 123
    invoke-direct {v1, p1}, Lkotlinx/coroutines/flow/l$k;-><init>([Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    invoke-interface {v5, v4}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 129
    goto :goto_1

    .line 130
    :catchall_0
    move-exception p1

    .line 131
    goto :goto_4

    .line 132
    :cond_4
    :try_start_1
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 135
    move-result-object v6

    .line 136
    iget-object v10, p0, Landroidx/paging/e2$b;->e:Landroidx/paging/r1;

    .line 138
    invoke-virtual {v6, v10}, Landroidx/paging/z1;->a(Landroidx/paging/r1;)Landroidx/paging/o1;

    .line 141
    move-result-object v6

    .line 142
    instance-of v6, v6, Landroidx/paging/o1$a;

    .line 144
    if-nez v6, :cond_5

    .line 146
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 149
    move-result-object p1

    .line 150
    iget-object v6, p0, Landroidx/paging/e2$b;->e:Landroidx/paging/r1;

    .line 152
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    invoke-static {}, Landroidx/paging/o1$c;->c()Landroidx/paging/o1$c;

    .line 158
    move-result-object v8

    .line 159
    invoke-virtual {p1, v6, v8}, Landroidx/paging/z1;->f(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 162
    :cond_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 164
    invoke-interface {v5, v4}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 167
    iget-object p1, p0, Landroidx/paging/e2$b;->d:Landroidx/paging/e2;

    .line 169
    invoke-static {p1}, Landroidx/paging/e2;->h(Landroidx/paging/e2;)Landroidx/paging/r0;

    .line 172
    move-result-object p1

    .line 173
    iget-object v5, p0, Landroidx/paging/e2$b;->e:Landroidx/paging/r1;

    .line 175
    invoke-virtual {p1, v5}, Landroidx/paging/r0;->f(Landroidx/paging/r1;)Lkotlinx/coroutines/flow/i;

    .line 178
    move-result-object p1

    .line 179
    if-nez v1, :cond_6

    .line 181
    move v3, v9

    .line 182
    :cond_6
    invoke-static {p1, v3}, Lkotlinx/coroutines/flow/k;->j0(Lkotlinx/coroutines/flow/i;I)Lkotlinx/coroutines/flow/i;

    .line 185
    move-result-object p1

    .line 186
    new-instance v3, Landroidx/paging/e2$e;

    .line 188
    invoke-direct {v3, p1, v1}, Landroidx/paging/e2$e;-><init>(Lkotlinx/coroutines/flow/i;I)V

    .line 191
    move-object v1, v3

    .line 192
    :goto_1
    iput-object v4, p0, Landroidx/paging/e2$b;->b:Ljava/lang/Object;

    .line 194
    iput-object v4, p0, Landroidx/paging/e2$b;->c:Ljava/lang/Object;

    .line 196
    iput-object v4, p0, Landroidx/paging/e2$b;->f:Ljava/lang/Object;

    .line 198
    iput v2, p0, Landroidx/paging/e2$b;->a:I

    .line 200
    invoke-static {v7, v1, p0}, Lkotlinx/coroutines/flow/k;->m0(Lkotlinx/coroutines/flow/j;Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 203
    move-result-object p1

    .line 204
    if-ne p1, v0, :cond_7

    .line 206
    :goto_2
    return-object v0

    .line 207
    :cond_7
    :goto_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    return-object p1

    .line 210
    :goto_4
    invoke-interface {v5, v4}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 213
    throw p1
.end method

.method public final j(Lkotlinx/coroutines/flow/j;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/j<",
            "-",
            "Landroidx/paging/o0;",
            ">;",
            "Ljava/lang/Integer;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/e2$b;

    .line 3
    iget-object v1, p0, Landroidx/paging/e2$b;->d:Landroidx/paging/e2;

    .line 5
    iget-object v2, p0, Landroidx/paging/e2$b;->e:Landroidx/paging/r1;

    .line 7
    invoke-direct {v0, p3, v1, v2}, Landroidx/paging/e2$b;-><init>(Lkotlin/coroutines/Continuation;Landroidx/paging/e2;Landroidx/paging/r1;)V

    .line 10
    iput-object p1, v0, Landroidx/paging/e2$b;->b:Ljava/lang/Object;

    .line 12
    iput-object p2, v0, Landroidx/paging/e2$b;->c:Ljava/lang/Object;

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    invoke-virtual {v0, p1}, Landroidx/paging/e2$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/flow/j;

    .line 3
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Landroidx/paging/e2$b;->j(Lkotlinx/coroutines/flow/j;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

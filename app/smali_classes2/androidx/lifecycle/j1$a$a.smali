.class final Landroidx/lifecycle/j1$a$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "RepeatOnLifecycle.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/j1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n318#2,11:161\n1#3:172\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n*L\n96#1:161,11\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1"
    f = "RepeatOnLifecycle.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0xa1
    }
    m = "invokeSuspend"
    n = {
        "launchedJob",
        "observer"
    }
    s = {
        "L$0",
        "L$1"
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n318#2,11:161\n1#3:172\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n*L\n96#1:161,11\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field e:Ljava/lang/Object;

.field f:Ljava/lang/Object;

.field g:I

.field final synthetic h:Landroidx/lifecycle/d0;

.field final synthetic i:Landroidx/lifecycle/d0$b;

.field final synthetic j:Lkotlinx/coroutines/r0;

.field final synthetic k:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/lifecycle/d0;Landroidx/lifecycle/d0$b;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/d0;",
            "Landroidx/lifecycle/d0$b;",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lkotlinx/coroutines/r0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/lifecycle/j1$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/lifecycle/j1$a$a;->h:Landroidx/lifecycle/d0;

    .line 3
    iput-object p2, p0, Landroidx/lifecycle/j1$a$a;->i:Landroidx/lifecycle/d0$b;

    .line 5
    iput-object p3, p0, Landroidx/lifecycle/j1$a$a;->j:Lkotlinx/coroutines/r0;

    .line 7
    iput-object p4, p0, Landroidx/lifecycle/j1$a$a;->k:Lkotlin/jvm/functions/Function2;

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
    new-instance v0, Landroidx/lifecycle/j1$a$a;

    .line 3
    iget-object v1, p0, Landroidx/lifecycle/j1$a$a;->h:Landroidx/lifecycle/d0;

    .line 5
    iget-object v2, p0, Landroidx/lifecycle/j1$a$a;->i:Landroidx/lifecycle/d0$b;

    .line 7
    iget-object v3, p0, Landroidx/lifecycle/j1$a$a;->j:Lkotlinx/coroutines/r0;

    .line 9
    iget-object v4, p0, Landroidx/lifecycle/j1$a$a;->k:Lkotlin/jvm/functions/Function2;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/lifecycle/j1$a$a;-><init>(Landroidx/lifecycle/d0;Landroidx/lifecycle/d0$b;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/j1$a$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/lifecycle/j1$a$a;->g:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-ne v1, v3, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/lifecycle/j1$a$a;->f:Ljava/lang/Object;

    .line 13
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 15
    iget-object v0, p0, Landroidx/lifecycle/j1$a$a;->e:Ljava/lang/Object;

    .line 17
    check-cast v0, Lkotlinx/coroutines/r0;

    .line 19
    iget-object v0, p0, Landroidx/lifecycle/j1$a$a;->d:Ljava/lang/Object;

    .line 21
    check-cast v0, Landroidx/lifecycle/d0;

    .line 23
    iget-object v0, p0, Landroidx/lifecycle/j1$a$a;->c:Ljava/lang/Object;

    .line 25
    check-cast v0, Landroidx/lifecycle/d0$b;

    .line 27
    iget-object v0, p0, Landroidx/lifecycle/j1$a$a;->b:Ljava/lang/Object;

    .line 29
    move-object v1, v0

    .line 30
    check-cast v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 32
    iget-object v0, p0, Landroidx/lifecycle/j1$a$a;->a:Ljava/lang/Object;

    .line 34
    move-object v4, v0

    .line 35
    check-cast v4, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 37
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    move-object p1, v0

    .line 43
    goto/16 :goto_1

    .line 45
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 47
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    throw p1

    .line 53
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 56
    iget-object p1, p0, Landroidx/lifecycle/j1$a$a;->h:Landroidx/lifecycle/d0;

    .line 58
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->d()Landroidx/lifecycle/d0$b;

    .line 61
    move-result-object p1

    .line 62
    sget-object v1, Landroidx/lifecycle/d0$b;->DESTROYED:Landroidx/lifecycle/d0$b;

    .line 64
    if-ne p1, v1, :cond_2

    .line 66
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    return-object p1

    .line 69
    :cond_2
    new-instance v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 71
    invoke-direct {v6}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 74
    new-instance v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 76
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 79
    :try_start_1
    iget-object p1, p0, Landroidx/lifecycle/j1$a$a;->i:Landroidx/lifecycle/d0$b;

    .line 81
    iget-object v12, p0, Landroidx/lifecycle/j1$a$a;->h:Landroidx/lifecycle/d0;

    .line 83
    iget-object v7, p0, Landroidx/lifecycle/j1$a$a;->j:Lkotlinx/coroutines/r0;

    .line 85
    iget-object v11, p0, Landroidx/lifecycle/j1$a$a;->k:Lkotlin/jvm/functions/Function2;

    .line 87
    iput-object v6, p0, Landroidx/lifecycle/j1$a$a;->a:Ljava/lang/Object;

    .line 89
    iput-object v1, p0, Landroidx/lifecycle/j1$a$a;->b:Ljava/lang/Object;

    .line 91
    iput-object p1, p0, Landroidx/lifecycle/j1$a$a;->c:Ljava/lang/Object;

    .line 93
    iput-object v12, p0, Landroidx/lifecycle/j1$a$a;->d:Ljava/lang/Object;

    .line 95
    iput-object v7, p0, Landroidx/lifecycle/j1$a$a;->e:Ljava/lang/Object;

    .line 97
    iput-object v11, p0, Landroidx/lifecycle/j1$a$a;->f:Ljava/lang/Object;

    .line 99
    iput v3, p0, Landroidx/lifecycle/j1$a$a;->g:I

    .line 101
    new-instance v9, Lkotlinx/coroutines/p;

    .line 103
    invoke-static {p0}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 106
    move-result-object v4

    .line 107
    invoke-direct {v9, v4, v3}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 110
    invoke-virtual {v9}, Lkotlinx/coroutines/p;->j0()V

    .line 113
    sget-object v4, Landroidx/lifecycle/d0$a;->Companion:Landroidx/lifecycle/d0$a$a;

    .line 115
    invoke-virtual {v4, p1}, Landroidx/lifecycle/d0$a$a;->d(Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$a;

    .line 118
    move-result-object v5

    .line 119
    invoke-virtual {v4, p1}, Landroidx/lifecycle/d0$a$a;->a(Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$a;

    .line 122
    move-result-object v8

    .line 123
    const/4 p1, 0x0

    .line 124
    invoke-static {p1, v3, v2}, Lkotlinx/coroutines/sync/g;->b(ZILjava/lang/Object;)Lkotlinx/coroutines/sync/a;

    .line 127
    move-result-object v10

    .line 128
    new-instance v4, Landroidx/lifecycle/j1$a$a$a;

    .line 130
    invoke-direct/range {v4 .. v11}, Landroidx/lifecycle/j1$a$a$a;-><init>(Landroidx/lifecycle/d0$a;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlinx/coroutines/r0;Landroidx/lifecycle/d0$a;Lkotlinx/coroutines/n;Lkotlinx/coroutines/sync/a;Lkotlin/jvm/functions/Function2;)V

    .line 133
    iput-object v4, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 135
    invoke-virtual {v12, v4}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 138
    invoke-virtual {v9}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 141
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 142
    if-ne p1, v0, :cond_3

    .line 144
    return-object v0

    .line 145
    :cond_3
    move-object v4, v6

    .line 146
    :goto_0
    iget-object p1, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 148
    check-cast p1, Lkotlinx/coroutines/m2;

    .line 150
    if-eqz p1, :cond_4

    .line 152
    invoke-static {p1, v2, v3, v2}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 155
    :cond_4
    iget-object p1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 157
    check-cast p1, Landroidx/lifecycle/j0;

    .line 159
    if-eqz p1, :cond_5

    .line 161
    iget-object v0, p0, Landroidx/lifecycle/j1$a$a;->h:Landroidx/lifecycle/d0;

    .line 163
    invoke-virtual {v0, p1}, Landroidx/lifecycle/d0;->g(Landroidx/lifecycle/n0;)V

    .line 166
    :cond_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 168
    return-object p1

    .line 169
    :catchall_1
    move-exception v0

    .line 170
    move-object p1, v0

    .line 171
    move-object v4, v6

    .line 172
    :goto_1
    iget-object v0, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 174
    check-cast v0, Lkotlinx/coroutines/m2;

    .line 176
    if-eqz v0, :cond_6

    .line 178
    invoke-static {v0, v2, v3, v2}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 181
    :cond_6
    iget-object v0, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 183
    check-cast v0, Landroidx/lifecycle/j0;

    .line 185
    if-eqz v0, :cond_7

    .line 187
    iget-object v1, p0, Landroidx/lifecycle/j1$a$a;->h:Landroidx/lifecycle/d0;

    .line 189
    invoke-virtual {v1, v0}, Landroidx/lifecycle/d0;->g(Landroidx/lifecycle/n0;)V

    .line 192
    :cond_7
    throw p1
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/j1$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/lifecycle/j1$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/lifecycle/j1$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

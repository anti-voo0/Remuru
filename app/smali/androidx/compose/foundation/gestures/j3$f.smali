.class final Landroidx/compose/foundation/gestures/j3$f;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MouseWheelScrollingLogic.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/j3;->k(Lkotlinx/coroutines/r0;)V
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
    value = "SMAP\nMouseWheelScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic$startReceivingEvents$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n1#2:322\n*E\n"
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
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingEvents$1"
    f = "MouseWheelScrollingLogic.kt"
    i = {
        0x0,
        0x1
    }
    l = {
        0x6d,
        0x70
    }
    m = "invokeSuspend"
    n = {
        "$this$launch",
        "$this$launch"
    }
    s = {
        "L$0",
        "L$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMouseWheelScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic$startReceivingEvents$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n1#2:322\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/gestures/j3;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/j3;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/j3;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/j3$f;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/j3$f;->c:Landroidx/compose/foundation/gestures/j3;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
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
    new-instance v0, Landroidx/compose/foundation/gestures/j3$f;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/j3$f;->c:Landroidx/compose/foundation/gestures/j3;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/foundation/gestures/j3$f;-><init>(Landroidx/compose/foundation/gestures/j3;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/compose/foundation/gestures/j3$f;->b:Ljava/lang/Object;

    .line 10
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/j3$f;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/j3$f;->a:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_3

    .line 10
    if-eq v1, v4, :cond_2

    .line 12
    if-ne v1, v3, :cond_1

    .line 14
    iget-object v1, p0, Landroidx/compose/foundation/gestures/j3$f;->b:Ljava/lang/Object;

    .line 16
    check-cast v1, Lkotlinx/coroutines/r0;

    .line 18
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    move-object v10, p0

    .line 22
    :cond_0
    move-object p1, v1

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    move-object p1, v0

    .line 26
    move-object v10, p0

    .line 27
    goto/16 :goto_4

    .line 29
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 31
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    throw p1

    .line 37
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/gestures/j3$f;->b:Ljava/lang/Object;

    .line 39
    check-cast v1, Lkotlinx/coroutines/r0;

    .line 41
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 48
    iget-object p1, p0, Landroidx/compose/foundation/gestures/j3$f;->b:Ljava/lang/Object;

    .line 50
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 52
    :goto_0
    :try_start_2
    invoke-interface {p1}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1}, Lkotlinx/coroutines/o2;->D(Lkotlin/coroutines/CoroutineContext;)Z

    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_5

    .line 62
    iget-object v1, p0, Landroidx/compose/foundation/gestures/j3$f;->c:Landroidx/compose/foundation/gestures/j3;

    .line 64
    invoke-static {v1}, Landroidx/compose/foundation/gestures/j3;->t(Landroidx/compose/foundation/gestures/j3;)Lkotlinx/coroutines/channels/p;

    .line 67
    move-result-object v1

    .line 68
    iput-object p1, p0, Landroidx/compose/foundation/gestures/j3$f;->b:Ljava/lang/Object;

    .line 70
    iput v4, p0, Landroidx/compose/foundation/gestures/j3$f;->a:I

    .line 72
    invoke-interface {v1, p0}, Lkotlinx/coroutines/channels/l0;->X(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    move-result-object v1

    .line 76
    if-ne v1, v0, :cond_4

    .line 78
    move-object v10, p0

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move-object v11, v1

    .line 81
    move-object v1, p1

    .line 82
    move-object p1, v11

    .line 83
    :goto_1
    move-object v7, p1

    .line 84
    check-cast v7, Landroidx/compose/foundation/gestures/j3$a;

    .line 86
    iget-object p1, p0, Landroidx/compose/foundation/gestures/j3$f;->c:Landroidx/compose/foundation/gestures/j3;

    .line 88
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/n3;->b()Landroidx/compose/ui/unit/e;

    .line 91
    move-result-object p1

    .line 92
    invoke-static {}, Landroidx/compose/foundation/gestures/l3;->b()F

    .line 95
    move-result v5

    .line 96
    invoke-interface {p1, v5}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 99
    move-result v8

    .line 100
    iget-object p1, p0, Landroidx/compose/foundation/gestures/j3$f;->c:Landroidx/compose/foundation/gestures/j3;

    .line 102
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/n3;->b()Landroidx/compose/ui/unit/e;

    .line 105
    move-result-object p1

    .line 106
    invoke-static {}, Landroidx/compose/foundation/gestures/l3;->a()F

    .line 109
    move-result v5

    .line 110
    invoke-interface {p1, v5}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 113
    move-result v9

    .line 114
    iget-object v5, p0, Landroidx/compose/foundation/gestures/j3$f;->c:Landroidx/compose/foundation/gestures/j3;

    .line 116
    invoke-virtual {v5}, Landroidx/compose/foundation/gestures/n3;->d()Landroidx/compose/foundation/gestures/g5;

    .line 119
    move-result-object v6

    .line 120
    iput-object v1, p0, Landroidx/compose/foundation/gestures/j3$f;->b:Ljava/lang/Object;

    .line 122
    iput v3, p0, Landroidx/compose/foundation/gestures/j3$f;->a:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 124
    move-object v10, p0

    .line 125
    :try_start_3
    invoke-static/range {v5 .. v10}, Landroidx/compose/foundation/gestures/j3;->r(Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/j3$a;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 128
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 129
    if-ne p1, v0, :cond_0

    .line 131
    :goto_2
    return-object v0

    .line 132
    :catchall_1
    move-exception v0

    .line 133
    :goto_3
    move-object p1, v0

    .line 134
    goto :goto_4

    .line 135
    :catchall_2
    move-exception v0

    .line 136
    move-object v10, p0

    .line 137
    goto :goto_3

    .line 138
    :cond_5
    move-object v10, p0

    .line 139
    iget-object p1, v10, Landroidx/compose/foundation/gestures/j3$f;->c:Landroidx/compose/foundation/gestures/j3;

    .line 141
    invoke-static {p1, v2}, Landroidx/compose/foundation/gestures/j3;->u(Landroidx/compose/foundation/gestures/j3;Lkotlinx/coroutines/m2;)V

    .line 144
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    return-object p1

    .line 147
    :goto_4
    iget-object v0, v10, Landroidx/compose/foundation/gestures/j3$f;->c:Landroidx/compose/foundation/gestures/j3;

    .line 149
    invoke-static {v0, v2}, Landroidx/compose/foundation/gestures/j3;->u(Landroidx/compose/foundation/gestures/j3;Lkotlinx/coroutines/m2;)V

    .line 152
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/j3$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/j3$f;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/j3$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

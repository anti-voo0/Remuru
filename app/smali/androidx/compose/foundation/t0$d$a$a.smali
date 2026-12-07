.class final Landroidx/compose/foundation/t0$d$a$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "BasicTooltip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/t0$d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/input/pointer/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/c;",
        "",
        "<anonymous>",
        "(Landroidx/compose/ui/input/pointer/c;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.BasicTooltipKt$handleGestures$1$1$1"
    f = "BasicTooltip.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1
    }
    l = {
        0xc7,
        0xca,
        0xd0
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitEachGesture",
        "pass",
        "$this$awaitEachGesture",
        "pass"
    }
    s = {
        "L$0",
        "L$1",
        "L$0",
        "L$1"
    }
    v = 0x1
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field private synthetic d:Ljava/lang/Object;

.field final synthetic e:Lkotlinx/coroutines/r0;

.field final synthetic f:Landroidx/compose/foundation/u0;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/u0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/foundation/u0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/t0$d$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/t0$d$a$a;->e:Lkotlinx/coroutines/r0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/t0$d$a$a;->f:Landroidx/compose/foundation/u0;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Landroidx/compose/foundation/t0$d$a$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/t0$d$a$a;->e:Lkotlinx/coroutines/r0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/t0$d$a$a;->f:Landroidx/compose/foundation/u0;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/compose/foundation/t0$d$a$a;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/u0;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/foundation/t0$d$a$a;->d:Ljava/lang/Object;

    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/input/pointer/c;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/t0$d$a$a;->j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 15

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/t0$d$a$a;->c:I

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    if-eqz v1, :cond_3

    .line 10
    if-eq v1, v2, :cond_2

    .line 12
    if-eq v1, v4, :cond_1

    .line 14
    if-ne v1, v3, :cond_0

    .line 16
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 19
    move-object/from16 v1, p1

    .line 21
    goto/16 :goto_4

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    throw v0

    .line 31
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/t0$d$a$a;->b:Ljava/lang/Object;

    .line 33
    check-cast v1, Landroidx/compose/ui/input/pointer/u;

    .line 35
    iget-object v2, p0, Landroidx/compose/foundation/t0$d$a$a;->d:Ljava/lang/Object;

    .line 37
    check-cast v2, Landroidx/compose/ui/input/pointer/c;

    .line 39
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 42
    move-object v7, v1

    .line 43
    move-object/from16 v1, p1

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/t0$d$a$a;->b:Ljava/lang/Object;

    .line 48
    check-cast v1, Landroidx/compose/ui/input/pointer/u;

    .line 50
    iget-object v2, p0, Landroidx/compose/foundation/t0$d$a$a;->d:Ljava/lang/Object;

    .line 52
    check-cast v2, Landroidx/compose/ui/input/pointer/c;

    .line 54
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 57
    move-object v7, v1

    .line 58
    move-object/from16 v1, p1

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 64
    iget-object v1, p0, Landroidx/compose/foundation/t0$d$a$a;->d:Ljava/lang/Object;

    .line 66
    move-object v5, v1

    .line 67
    check-cast v5, Landroidx/compose/ui/input/pointer/c;

    .line 69
    sget-object v7, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 71
    iput-object v5, p0, Landroidx/compose/foundation/t0$d$a$a;->d:Ljava/lang/Object;

    .line 73
    iput-object v7, p0, Landroidx/compose/foundation/t0$d$a$a;->b:Ljava/lang/Object;

    .line 75
    iput v2, p0, Landroidx/compose/foundation/t0$d$a$a;->c:I

    .line 77
    const/4 v9, 0x1

    .line 78
    const/4 v10, 0x0

    .line 79
    const/4 v6, 0x0

    .line 80
    move-object v8, p0

    .line 81
    invoke-static/range {v5 .. v10}, Landroidx/compose/foundation/gestures/j5;->f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 84
    move-result-object v1

    .line 85
    if-ne v1, v0, :cond_4

    .line 87
    goto :goto_3

    .line 88
    :cond_4
    move-object v2, v5

    .line 89
    :goto_0
    check-cast v1, Landroidx/compose/ui/input/pointer/f0;

    .line 91
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 94
    move-result v1

    .line 95
    sget-object v5, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 97
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    .line 103
    move-result v5

    .line 104
    if-ne v1, v5, :cond_5

    .line 106
    goto :goto_1

    .line 107
    :cond_5
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->c()I

    .line 110
    move-result v5

    .line 111
    if-ne v1, v5, :cond_8

    .line 113
    :goto_1
    iput-object v2, p0, Landroidx/compose/foundation/t0$d$a$a;->d:Ljava/lang/Object;

    .line 115
    iput-object v7, p0, Landroidx/compose/foundation/t0$d$a$a;->b:Ljava/lang/Object;

    .line 117
    iput v4, p0, Landroidx/compose/foundation/t0$d$a$a;->c:I

    .line 119
    invoke-static {v2, v7, p0}, Landroidx/compose/foundation/gestures/j5;->u(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 122
    move-result-object v1

    .line 123
    if-ne v1, v0, :cond_6

    .line 125
    goto :goto_3

    .line 126
    :cond_6
    :goto_2
    check-cast v1, Landroidx/compose/foundation/gestures/f3;

    .line 128
    instance-of v1, v1, Landroidx/compose/foundation/gestures/f3$c;

    .line 130
    if-eqz v1, :cond_8

    .line 132
    iget-object v9, p0, Landroidx/compose/foundation/t0$d$a$a;->e:Lkotlinx/coroutines/r0;

    .line 134
    new-instance v12, Landroidx/compose/foundation/t0$d$a$a$a;

    .line 136
    iget-object v1, p0, Landroidx/compose/foundation/t0$d$a$a;->f:Landroidx/compose/foundation/u0;

    .line 138
    const/4 v4, 0x0

    .line 139
    invoke-direct {v12, v1, v4}, Landroidx/compose/foundation/t0$d$a$a$a;-><init>(Landroidx/compose/foundation/u0;Lkotlin/coroutines/Continuation;)V

    .line 142
    const/4 v10, 0x0

    .line 143
    const/4 v11, 0x0

    .line 144
    const/4 v13, 0x3

    .line 145
    const/4 v14, 0x0

    .line 146
    invoke-static/range {v9 .. v14}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 149
    iput-object v4, p0, Landroidx/compose/foundation/t0$d$a$a;->d:Ljava/lang/Object;

    .line 151
    iput-object v4, p0, Landroidx/compose/foundation/t0$d$a$a;->b:Ljava/lang/Object;

    .line 153
    iput v3, p0, Landroidx/compose/foundation/t0$d$a$a;->c:I

    .line 155
    invoke-interface {v2, v7, p0}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 158
    move-result-object v1

    .line 159
    if-ne v1, v0, :cond_7

    .line 161
    :goto_3
    return-object v0

    .line 162
    :cond_7
    :goto_4
    check-cast v1, Landroidx/compose/ui/input/pointer/s;

    .line 164
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 167
    move-result-object v0

    .line 168
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 171
    move-result v1

    .line 172
    const/4 v2, 0x0

    .line 173
    :goto_5
    if-ge v2, v1, :cond_8

    .line 175
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 178
    move-result-object v3

    .line 179
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 181
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 184
    add-int/lit8 v2, v2, 0x1

    .line 186
    goto :goto_5

    .line 187
    :cond_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    return-object v0
.end method

.method public final j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/t0$d$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/t0$d$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/t0$d$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

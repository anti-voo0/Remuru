.class final Landroidx/compose/material3/internal/c1$e$a$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "BasicTooltip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/internal/c1$e$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1"
    f = "BasicTooltip.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x2
    }
    l = {
        0xd2,
        0xd8,
        0xee
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitEachGesture",
        "isLongPressedFlow",
        "pass",
        "longPressTimeout",
        "$this$awaitEachGesture",
        "isLongPressedFlow",
        "pass",
        "isLongPressedFlow"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "J$0",
        "L$0",
        "L$1",
        "L$2",
        "L$0"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:J

.field e:I

.field private synthetic f:Ljava/lang/Object;

.field final synthetic g:Lkotlinx/coroutines/r0;

.field final synthetic h:Landroidx/compose/material3/o90;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/material3/o90;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/internal/c1$e$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/c1$e$a$a;->g:Lkotlinx/coroutines/r0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/internal/c1$e$a$a;->h:Landroidx/compose/material3/o90;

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
    new-instance v0, Landroidx/compose/material3/internal/c1$e$a$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/c1$e$a$a;->g:Lkotlinx/coroutines/r0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/internal/c1$e$a$a;->h:Landroidx/compose/material3/o90;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/compose/material3/internal/c1$e$a$a;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/material3/internal/c1$e$a$a;->f:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/c1$e$a$a;->j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v3, p0

    .line 3
    sget-object v6, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v3, Landroidx/compose/material3/internal/c1$e$a$a;->e:I

    .line 7
    const/4 v7, 0x3

    .line 8
    const/4 v8, 0x2

    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v9, 0x0

    .line 11
    if-eqz v0, :cond_3

    .line 13
    if-eq v0, v1, :cond_2

    .line 15
    if-eq v0, v8, :cond_1

    .line 17
    if-ne v0, v7, :cond_0

    .line 19
    iget-object v0, v3, Landroidx/compose/material3/internal/c1$e$a$a;->f:Ljava/lang/Object;

    .line 21
    move-object v1, v0

    .line 22
    check-cast v1, Lkotlinx/coroutines/flow/i0;

    .line 24
    :try_start_0
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    move-object/from16 v0, p1

    .line 29
    goto/16 :goto_4

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto/16 :goto_5

    .line 34
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 36
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 38
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    throw v0

    .line 42
    :cond_1
    iget-object v0, v3, Landroidx/compose/material3/internal/c1$e$a$a;->c:Ljava/lang/Object;

    .line 44
    check-cast v0, Landroidx/compose/ui/input/pointer/u;

    .line 46
    iget-object v1, v3, Landroidx/compose/material3/internal/c1$e$a$a;->b:Ljava/lang/Object;

    .line 48
    check-cast v1, Lkotlinx/coroutines/flow/i0;

    .line 50
    iget-object v2, v3, Landroidx/compose/material3/internal/c1$e$a$a;->f:Ljava/lang/Object;

    .line 52
    check-cast v2, Landroidx/compose/ui/input/pointer/c;

    .line 54
    :try_start_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catch Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    goto/16 :goto_2

    .line 59
    :cond_2
    iget-wide v0, v3, Landroidx/compose/material3/internal/c1$e$a$a;->d:J

    .line 61
    iget-object v2, v3, Landroidx/compose/material3/internal/c1$e$a$a;->c:Ljava/lang/Object;

    .line 63
    check-cast v2, Landroidx/compose/ui/input/pointer/u;

    .line 65
    iget-object v4, v3, Landroidx/compose/material3/internal/c1$e$a$a;->b:Ljava/lang/Object;

    .line 67
    check-cast v4, Lkotlinx/coroutines/flow/i0;

    .line 69
    iget-object v5, v3, Landroidx/compose/material3/internal/c1$e$a$a;->f:Ljava/lang/Object;

    .line 71
    check-cast v5, Landroidx/compose/ui/input/pointer/c;

    .line 73
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 76
    move-wide v11, v0

    .line 77
    move-object v0, v2

    .line 78
    move-object v2, v5

    .line 79
    move-object/from16 v1, p1

    .line 81
    goto :goto_0

    .line 82
    :cond_3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 85
    iget-object v0, v3, Landroidx/compose/material3/internal/c1$e$a$a;->f:Ljava/lang/Object;

    .line 87
    check-cast v0, Landroidx/compose/ui/input/pointer/c;

    .line 89
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 91
    invoke-static {v2}, Lkotlinx/coroutines/flow/z0;->a(Ljava/lang/Object;)Lkotlinx/coroutines/flow/i0;

    .line 94
    move-result-object v10

    .line 95
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/c;->c()Landroidx/compose/ui/platform/l5;

    .line 98
    move-result-object v2

    .line 99
    invoke-interface {v2}, Landroidx/compose/ui/platform/l5;->j()J

    .line 102
    move-result-wide v11

    .line 103
    sget-object v2, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 105
    iput-object v0, v3, Landroidx/compose/material3/internal/c1$e$a$a;->f:Ljava/lang/Object;

    .line 107
    iput-object v10, v3, Landroidx/compose/material3/internal/c1$e$a$a;->b:Ljava/lang/Object;

    .line 109
    iput-object v2, v3, Landroidx/compose/material3/internal/c1$e$a$a;->c:Ljava/lang/Object;

    .line 111
    iput-wide v11, v3, Landroidx/compose/material3/internal/c1$e$a$a;->d:J

    .line 113
    iput v1, v3, Landroidx/compose/material3/internal/c1$e$a$a;->e:I

    .line 115
    const/4 v1, 0x0

    .line 116
    const/4 v4, 0x1

    .line 117
    const/4 v5, 0x0

    .line 118
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/j5;->f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 121
    move-result-object v1

    .line 122
    if-ne v1, v6, :cond_4

    .line 124
    goto :goto_3

    .line 125
    :cond_4
    move-object v4, v2

    .line 126
    move-object v2, v0

    .line 127
    move-object v0, v4

    .line 128
    move-object v4, v10

    .line 129
    :goto_0
    check-cast v1, Landroidx/compose/ui/input/pointer/f0;

    .line 131
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 134
    move-result v1

    .line 135
    sget-object v5, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 137
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    .line 143
    move-result v10

    .line 144
    if-ne v1, v10, :cond_5

    .line 146
    goto :goto_1

    .line 147
    :cond_5
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->c()I

    .line 153
    move-result v5

    .line 154
    if-ne v1, v5, :cond_9

    .line 156
    :goto_1
    :try_start_2
    new-instance v1, Landroidx/compose/material3/internal/c1$e$a$a$a;

    .line 158
    invoke-direct {v1, v0, v9}, Landroidx/compose/material3/internal/c1$e$a$a$a;-><init>(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)V

    .line 161
    iput-object v2, v3, Landroidx/compose/material3/internal/c1$e$a$a;->f:Ljava/lang/Object;

    .line 163
    iput-object v4, v3, Landroidx/compose/material3/internal/c1$e$a$a;->b:Ljava/lang/Object;

    .line 165
    iput-object v0, v3, Landroidx/compose/material3/internal/c1$e$a$a;->c:Ljava/lang/Object;

    .line 167
    iput v8, v3, Landroidx/compose/material3/internal/c1$e$a$a;->e:I

    .line 169
    invoke-interface {v2, v11, v12, v1, v3}, Landroidx/compose/ui/input/pointer/c;->G2(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 172
    move-result-object v0
    :try_end_2
    .catch Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 173
    if-ne v0, v6, :cond_6

    .line 175
    goto :goto_3

    .line 176
    :cond_6
    move-object v1, v4

    .line 177
    :cond_7
    :goto_2
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 179
    invoke-interface {v1, v0}, Lkotlinx/coroutines/flow/h0;->e(Ljava/lang/Object;)Z

    .line 182
    goto :goto_6

    .line 183
    :catchall_1
    move-exception v0

    .line 184
    move-object v1, v4

    .line 185
    goto :goto_5

    .line 186
    :catch_0
    move-object v1, v4

    .line 187
    :catch_1
    :try_start_3
    iget-object v10, v3, Landroidx/compose/material3/internal/c1$e$a$a;->g:Lkotlinx/coroutines/r0;

    .line 189
    sget-object v12, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 191
    new-instance v13, Landroidx/compose/material3/internal/c1$e$a$a$b;

    .line 193
    iget-object v4, v3, Landroidx/compose/material3/internal/c1$e$a$a;->h:Landroidx/compose/material3/o90;

    .line 195
    invoke-direct {v13, v1, v4, v9}, Landroidx/compose/material3/internal/c1$e$a$a$b;-><init>(Lkotlinx/coroutines/flow/i0;Landroidx/compose/material3/o90;Lkotlin/coroutines/Continuation;)V

    .line 198
    const/4 v14, 0x1

    .line 199
    const/4 v15, 0x0

    .line 200
    const/4 v11, 0x0

    .line 201
    invoke-static/range {v10 .. v15}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 204
    iput-object v1, v3, Landroidx/compose/material3/internal/c1$e$a$a;->f:Ljava/lang/Object;

    .line 206
    iput-object v9, v3, Landroidx/compose/material3/internal/c1$e$a$a;->b:Ljava/lang/Object;

    .line 208
    iput-object v9, v3, Landroidx/compose/material3/internal/c1$e$a$a;->c:Ljava/lang/Object;

    .line 210
    iput v7, v3, Landroidx/compose/material3/internal/c1$e$a$a;->e:I

    .line 212
    invoke-static {v2, v0, v3}, Landroidx/compose/foundation/gestures/j5;->w(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 215
    move-result-object v0

    .line 216
    if-ne v0, v6, :cond_8

    .line 218
    :goto_3
    return-object v6

    .line 219
    :cond_8
    :goto_4
    check-cast v0, Landroidx/compose/ui/input/pointer/f0;

    .line 221
    if-eqz v0, :cond_7

    .line 223
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->a()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 226
    goto :goto_2

    .line 227
    :goto_5
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 229
    invoke-interface {v1, v2}, Lkotlinx/coroutines/flow/h0;->e(Ljava/lang/Object;)Z

    .line 232
    throw v0

    .line 233
    :cond_9
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 235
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/c1$e$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/internal/c1$e$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/internal/c1$e$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

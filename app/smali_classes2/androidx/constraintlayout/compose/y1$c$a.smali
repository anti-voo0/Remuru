.class final Landroidx/constraintlayout/compose/y1$c$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MotionDragHandler.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/y1$c;->d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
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

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.constraintlayout.compose.MotionDragHandlerKt$motionPointerInput$2$1$1"
    f = "MotionDragHandler.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x1,
        0x2,
        0x2
    }
    l = {
        0x4d,
        0x50,
        0x55
    }
    m = "invokeSuspend"
    n = {
        "$this$effectScope",
        "dragState",
        "isTouchUp",
        "$this$effectScope",
        "$this$effectScope",
        "isTouchUp"
    }
    s = {
        "L$0",
        "L$1",
        "I$0",
        "L$0",
        "L$0",
        "I$0"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field c:I

.field private synthetic d:Ljava/lang/Object;

.field final synthetic e:Landroidx/constraintlayout/compose/e3;

.field final synthetic f:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/z1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/constraintlayout/compose/e3;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/compose/e3;",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/z1;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/constraintlayout/compose/y1$c$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/y1$c$a;->e:Landroidx/constraintlayout/compose/e3;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/y1$c$a;->f:Lkotlinx/coroutines/channels/p;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Landroidx/constraintlayout/compose/y1$c$a;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$c$a;->e:Landroidx/constraintlayout/compose/e3;

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/compose/y1$c$a;->f:Lkotlinx/coroutines/channels/p;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/constraintlayout/compose/y1$c$a;-><init>(Landroidx/constraintlayout/compose/e3;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/constraintlayout/compose/y1$c$a;->d:Ljava/lang/Object;

    .line 12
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
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/y1$c$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/constraintlayout/compose/y1$c$a;->c:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    const/4 v6, 0x0

    .line 10
    if-eqz v1, :cond_3

    .line 12
    if-eq v1, v5, :cond_2

    .line 14
    if-eq v1, v4, :cond_1

    .line 16
    if-ne v1, v3, :cond_0

    .line 18
    iget v1, p0, Landroidx/constraintlayout/compose/y1$c$a;->b:I

    .line 20
    iget-object v7, p0, Landroidx/constraintlayout/compose/y1$c$a;->d:Ljava/lang/Object;

    .line 22
    check-cast v7, Lkotlinx/coroutines/r0;

    .line 24
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 27
    goto/16 :goto_4

    .line 29
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 31
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    throw p1

    .line 37
    :cond_1
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$c$a;->d:Ljava/lang/Object;

    .line 39
    check-cast v1, Lkotlinx/coroutines/r0;

    .line 41
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    iget v1, p0, Landroidx/constraintlayout/compose/y1$c$a;->b:I

    .line 47
    iget-object v7, p0, Landroidx/constraintlayout/compose/y1$c$a;->a:Ljava/lang/Object;

    .line 49
    check-cast v7, Landroidx/constraintlayout/compose/z1;

    .line 51
    iget-object v8, p0, Landroidx/constraintlayout/compose/y1$c$a;->d:Ljava/lang/Object;

    .line 53
    check-cast v8, Lkotlinx/coroutines/r0;

    .line 55
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 62
    iget-object p1, p0, Landroidx/constraintlayout/compose/y1$c$a;->d:Ljava/lang/Object;

    .line 64
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 66
    move-object v1, p1

    .line 67
    move p1, v2

    .line 68
    move-object v7, v6

    .line 69
    :cond_4
    :goto_0
    invoke-interface {v1}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 72
    move-result-object v8

    .line 73
    invoke-static {v8}, Lkotlinx/coroutines/o2;->D(Lkotlin/coroutines/CoroutineContext;)Z

    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_b

    .line 79
    if-eqz p1, :cond_6

    .line 81
    iget-object v8, p0, Landroidx/constraintlayout/compose/y1$c$a;->e:Landroidx/constraintlayout/compose/e3;

    .line 83
    invoke-virtual {v8}, Landroidx/constraintlayout/compose/e3;->f()Z

    .line 86
    move-result v8

    .line 87
    if-eqz v8, :cond_6

    .line 89
    iget-object v8, p0, Landroidx/constraintlayout/compose/y1$c$a;->e:Landroidx/constraintlayout/compose/e3;

    .line 91
    iput-object v1, p0, Landroidx/constraintlayout/compose/y1$c$a;->d:Ljava/lang/Object;

    .line 93
    iput-object v7, p0, Landroidx/constraintlayout/compose/y1$c$a;->a:Ljava/lang/Object;

    .line 95
    iput p1, p0, Landroidx/constraintlayout/compose/y1$c$a;->b:I

    .line 97
    iput v5, p0, Landroidx/constraintlayout/compose/y1$c$a;->c:I

    .line 99
    invoke-virtual {v8, p0}, Landroidx/constraintlayout/compose/e3;->h(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 102
    move-result-object v8

    .line 103
    if-ne v8, v0, :cond_5

    .line 105
    goto :goto_3

    .line 106
    :cond_5
    move-object v8, v1

    .line 107
    move v1, p1

    .line 108
    :goto_1
    move p1, v1

    .line 109
    move-object v1, v8

    .line 110
    goto :goto_6

    .line 111
    :cond_6
    if-nez v7, :cond_8

    .line 113
    iget-object p1, p0, Landroidx/constraintlayout/compose/y1$c$a;->f:Lkotlinx/coroutines/channels/p;

    .line 115
    iput-object v1, p0, Landroidx/constraintlayout/compose/y1$c$a;->d:Ljava/lang/Object;

    .line 117
    iput-object v6, p0, Landroidx/constraintlayout/compose/y1$c$a;->a:Ljava/lang/Object;

    .line 119
    iput v4, p0, Landroidx/constraintlayout/compose/y1$c$a;->c:I

    .line 121
    invoke-interface {p1, p0}, Lkotlinx/coroutines/channels/l0;->X(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 124
    move-result-object p1

    .line 125
    if-ne p1, v0, :cond_7

    .line 127
    goto :goto_3

    .line 128
    :cond_7
    :goto_2
    move-object v7, p1

    .line 129
    check-cast v7, Landroidx/constraintlayout/compose/z1;

    .line 131
    :cond_8
    move-object p1, v7

    .line 132
    move-object v7, v1

    .line 133
    invoke-interface {v7}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 136
    move-result-object v1

    .line 137
    invoke-static {v1}, Lkotlinx/coroutines/o2;->y(Lkotlin/coroutines/CoroutineContext;)V

    .line 140
    invoke-virtual {p1}, Landroidx/constraintlayout/compose/z1;->h()Z

    .line 143
    move-result v1

    .line 144
    xor-int/lit8 v8, v1, 0x1

    .line 146
    if-nez v1, :cond_a

    .line 148
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$c$a;->e:Landroidx/constraintlayout/compose/e3;

    .line 150
    invoke-virtual {p1}, Landroidx/constraintlayout/compose/z1;->g()J

    .line 153
    move-result-wide v9

    .line 154
    iput-object v7, p0, Landroidx/constraintlayout/compose/y1$c$a;->d:Ljava/lang/Object;

    .line 156
    iput-object v6, p0, Landroidx/constraintlayout/compose/y1$c$a;->a:Ljava/lang/Object;

    .line 158
    iput v8, p0, Landroidx/constraintlayout/compose/y1$c$a;->b:I

    .line 160
    iput v3, p0, Landroidx/constraintlayout/compose/y1$c$a;->c:I

    .line 162
    invoke-virtual {v1, v9, v10, p0}, Landroidx/constraintlayout/compose/e3;->e(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 165
    move-result-object p1

    .line 166
    if-ne p1, v0, :cond_9

    .line 168
    :goto_3
    return-object v0

    .line 169
    :cond_9
    move v1, v8

    .line 170
    :goto_4
    move v8, v1

    .line 171
    goto :goto_5

    .line 172
    :cond_a
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$c$a;->e:Landroidx/constraintlayout/compose/e3;

    .line 174
    invoke-virtual {p1}, Landroidx/constraintlayout/compose/z1;->f()J

    .line 177
    move-result-wide v9

    .line 178
    invoke-virtual {v1, v9, v10}, Landroidx/constraintlayout/compose/e3;->g(J)V

    .line 181
    :goto_5
    move-object v1, v7

    .line 182
    move p1, v8

    .line 183
    move-object v7, v6

    .line 184
    :goto_6
    iget-object v8, p0, Landroidx/constraintlayout/compose/y1$c$a;->f:Lkotlinx/coroutines/channels/p;

    .line 186
    invoke-interface {v8}, Lkotlinx/coroutines/channels/l0;->B()Ljava/lang/Object;

    .line 189
    move-result-object v8

    .line 190
    instance-of v9, v8, Lkotlinx/coroutines/channels/t$c;

    .line 192
    if-nez v9, :cond_4

    .line 194
    invoke-static {v8}, Lkotlinx/coroutines/channels/t;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    move-object v7, v8

    .line 198
    check-cast v7, Landroidx/constraintlayout/compose/z1;

    .line 200
    invoke-virtual {v7}, Landroidx/constraintlayout/compose/z1;->h()Z

    .line 203
    move-result v8

    .line 204
    if-eqz v8, :cond_4

    .line 206
    move p1, v2

    .line 207
    goto/16 :goto_0

    .line 209
    :cond_b
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 211
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/y1$c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/constraintlayout/compose/y1$c$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/compose/y1$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

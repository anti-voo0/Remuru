.class final Landroidx/compose/foundation/gestures/e2$e;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Draggable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/e2;->md()V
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
    c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1"
    f = "Draggable.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1,
        0x2,
        0x2,
        0x3,
        0x4,
        0x5
    }
    l = {
        0x1fc,
        0x1fe,
        0x200,
        0x207,
        0x209,
        0x20c
    }
    m = "invokeSuspend"
    n = {
        "$this$launch",
        "event",
        "$this$launch",
        "event",
        "$this$launch",
        "event",
        "$this$launch",
        "$this$launch",
        "$this$launch"
    }
    s = {
        "L$0",
        "L$1",
        "L$0",
        "L$1",
        "L$0",
        "L$1",
        "L$0",
        "L$0",
        "L$0"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field private synthetic d:Ljava/lang/Object;

.field final synthetic e:Landroidx/compose/foundation/gestures/e2;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/e2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/e2;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/e2$e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/e2$e;->e:Landroidx/compose/foundation/gestures/e2;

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
    new-instance v0, Landroidx/compose/foundation/gestures/e2$e;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->e:Landroidx/compose/foundation/gestures/e2;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/foundation/gestures/e2$e;-><init>(Landroidx/compose/foundation/gestures/e2;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/e2$e;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/e2$e;->c:I

    .line 5
    const/4 v2, 0x0

    .line 6
    packed-switch v1, :pswitch_data_0

    .line 9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 11
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    throw p1

    .line 17
    :pswitch_0
    iget-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 19
    check-cast v1, Lkotlinx/coroutines/r0;

    .line 21
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 24
    goto :goto_1

    .line 25
    :pswitch_1
    iget-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 27
    check-cast v1, Lkotlinx/coroutines/r0;

    .line 29
    :goto_0
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2

    .line 32
    goto :goto_1

    .line 33
    :pswitch_2
    iget-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 35
    check-cast v1, Lkotlinx/coroutines/r0;

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    :goto_1
    move-object v4, v1

    .line 39
    goto :goto_2

    .line 40
    :pswitch_3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->a:Ljava/lang/Object;

    .line 42
    check-cast v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 44
    iget-object v3, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 46
    check-cast v3, Lkotlinx/coroutines/r0;

    .line 48
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 51
    :cond_1
    move-object v4, v3

    .line 52
    goto/16 :goto_6

    .line 54
    :catch_0
    move-object v1, v3

    .line 55
    goto/16 :goto_7

    .line 57
    :pswitch_4
    iget-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->a:Ljava/lang/Object;

    .line 59
    check-cast v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 61
    iget-object v3, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 63
    check-cast v3, Lkotlinx/coroutines/r0;

    .line 65
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 68
    goto :goto_5

    .line 69
    :pswitch_5
    iget-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->b:Ljava/lang/Object;

    .line 71
    check-cast v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 73
    iget-object v3, p0, Landroidx/compose/foundation/gestures/e2$e;->a:Ljava/lang/Object;

    .line 75
    check-cast v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 77
    iget-object v4, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 79
    check-cast v4, Lkotlinx/coroutines/r0;

    .line 81
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 84
    goto :goto_3

    .line 85
    :pswitch_6
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 88
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 90
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 92
    move-object v4, p1

    .line 93
    :cond_2
    :goto_2
    invoke-static {v4}, Lkotlinx/coroutines/s0;->k(Lkotlinx/coroutines/r0;)Z

    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_7

    .line 99
    new-instance v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 101
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 104
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2$e;->e:Landroidx/compose/foundation/gestures/e2;

    .line 106
    invoke-static {p1}, Landroidx/compose/foundation/gestures/e2;->tc(Landroidx/compose/foundation/gestures/e2;)Lkotlinx/coroutines/channels/p;

    .line 109
    move-result-object p1

    .line 110
    if-eqz p1, :cond_4

    .line 112
    iput-object v4, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 114
    iput-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->a:Ljava/lang/Object;

    .line 116
    iput-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->b:Ljava/lang/Object;

    .line 118
    const/4 v3, 0x1

    .line 119
    iput v3, p0, Landroidx/compose/foundation/gestures/e2$e;->c:I

    .line 121
    invoke-interface {p1, p0}, Lkotlinx/coroutines/channels/l0;->X(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 124
    move-result-object p1

    .line 125
    if-ne p1, v0, :cond_3

    .line 127
    goto/16 :goto_8

    .line 129
    :cond_3
    move-object v3, v1

    .line 130
    :goto_3
    check-cast p1, Landroidx/compose/foundation/gestures/d1;

    .line 132
    goto :goto_4

    .line 133
    :cond_4
    move-object v3, v1

    .line 134
    move-object p1, v2

    .line 135
    :goto_4
    iput-object p1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 137
    iget-object p1, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 139
    instance-of v1, p1, Landroidx/compose/foundation/gestures/d1$c;

    .line 141
    if-eqz v1, :cond_2

    .line 143
    iget-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->e:Landroidx/compose/foundation/gestures/e2;

    .line 145
    check-cast p1, Landroidx/compose/foundation/gestures/d1$c;

    .line 147
    iput-object v4, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 149
    iput-object v3, p0, Landroidx/compose/foundation/gestures/e2$e;->a:Ljava/lang/Object;

    .line 151
    iput-object v2, p0, Landroidx/compose/foundation/gestures/e2$e;->b:Ljava/lang/Object;

    .line 153
    const/4 v5, 0x2

    .line 154
    iput v5, p0, Landroidx/compose/foundation/gestures/e2$e;->c:I

    .line 156
    invoke-static {v1, p1, p0}, Landroidx/compose/foundation/gestures/e2;->vc(Landroidx/compose/foundation/gestures/e2;Landroidx/compose/foundation/gestures/d1$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 159
    move-result-object p1

    .line 160
    if-ne p1, v0, :cond_5

    .line 162
    goto :goto_8

    .line 163
    :cond_5
    move-object v1, v3

    .line 164
    move-object v3, v4

    .line 165
    :goto_5
    :try_start_2
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2$e;->e:Landroidx/compose/foundation/gestures/e2;

    .line 167
    new-instance v4, Landroidx/compose/foundation/gestures/e2$e$a;

    .line 169
    invoke-direct {v4, v1, p1, v2}, Landroidx/compose/foundation/gestures/e2$e$a;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/gestures/e2;Lkotlin/coroutines/Continuation;)V

    .line 172
    iput-object v3, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 174
    iput-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->a:Ljava/lang/Object;

    .line 176
    const/4 v5, 0x3

    .line 177
    iput v5, p0, Landroidx/compose/foundation/gestures/e2$e;->c:I

    .line 179
    invoke-virtual {p1, v4, p0}, Landroidx/compose/foundation/gestures/e2;->yc(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 182
    move-result-object p1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 183
    if-ne p1, v0, :cond_1

    .line 185
    goto :goto_8

    .line 186
    :goto_6
    :try_start_3
    iget-object p1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 188
    instance-of v1, p1, Landroidx/compose/foundation/gestures/d1$d;

    .line 190
    if-eqz v1, :cond_6

    .line 192
    iget-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->e:Landroidx/compose/foundation/gestures/e2;

    .line 194
    const-string v3, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped"

    .line 196
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    check-cast p1, Landroidx/compose/foundation/gestures/d1$d;

    .line 201
    iput-object v4, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 203
    iput-object v2, p0, Landroidx/compose/foundation/gestures/e2$e;->a:Ljava/lang/Object;

    .line 205
    const/4 v3, 0x4

    .line 206
    iput v3, p0, Landroidx/compose/foundation/gestures/e2$e;->c:I

    .line 208
    invoke-static {v1, p1, p0}, Landroidx/compose/foundation/gestures/e2;->wc(Landroidx/compose/foundation/gestures/e2;Landroidx/compose/foundation/gestures/d1$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 211
    move-result-object p1

    .line 212
    if-ne p1, v0, :cond_2

    .line 214
    goto :goto_8

    .line 215
    :catch_1
    move-object v1, v4

    .line 216
    goto :goto_7

    .line 217
    :cond_6
    instance-of p1, p1, Landroidx/compose/foundation/gestures/d1$a;

    .line 219
    if-eqz p1, :cond_2

    .line 221
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2$e;->e:Landroidx/compose/foundation/gestures/e2;

    .line 223
    iput-object v4, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 225
    iput-object v2, p0, Landroidx/compose/foundation/gestures/e2$e;->a:Ljava/lang/Object;

    .line 227
    const/4 v1, 0x5

    .line 228
    iput v1, p0, Landroidx/compose/foundation/gestures/e2$e;->c:I

    .line 230
    invoke-static {p1, p0}, Landroidx/compose/foundation/gestures/e2;->uc(Landroidx/compose/foundation/gestures/e2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 233
    move-result-object p1
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1

    .line 234
    if-ne p1, v0, :cond_2

    .line 236
    goto :goto_8

    .line 237
    :catch_2
    :goto_7
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2$e;->e:Landroidx/compose/foundation/gestures/e2;

    .line 239
    iput-object v1, p0, Landroidx/compose/foundation/gestures/e2$e;->d:Ljava/lang/Object;

    .line 241
    iput-object v2, p0, Landroidx/compose/foundation/gestures/e2$e;->a:Ljava/lang/Object;

    .line 243
    const/4 v3, 0x6

    .line 244
    iput v3, p0, Landroidx/compose/foundation/gestures/e2$e;->c:I

    .line 246
    invoke-static {p1, p0}, Landroidx/compose/foundation/gestures/e2;->uc(Landroidx/compose/foundation/gestures/e2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 249
    move-result-object p1

    .line 250
    if-ne p1, v0, :cond_0

    .line 252
    :goto_8
    return-object v0

    .line 253
    :cond_7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 255
    return-object p1

    .line 6
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/e2$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/e2$e;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/e2$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

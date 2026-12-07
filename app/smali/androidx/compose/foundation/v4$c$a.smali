.class final Landroidx/compose/foundation/v4$c$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "BasicMarquee.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/v4$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/lang/Float;",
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
        "\u0000\u000c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "contentWithSpacingWidth",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2"
    f = "BasicMarquee.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x1ab,
        0x1ad,
        0x1b1,
        0x1b1
    }
    m = "invokeSuspend"
    n = {
        "contentWithSpacingWidth",
        "spec"
    }
    s = {
        "L$0",
        "L$1"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/compose/foundation/v4;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/v4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/v4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/v4$c$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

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
    new-instance v0, Landroidx/compose/foundation/v4$c$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/foundation/v4$c$a;-><init>(Landroidx/compose/foundation/v4;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/compose/foundation/v4$c$a;->c:Ljava/lang/Object;

    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Float;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/v4$c$a;->j(Ljava/lang/Float;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v5, p0

    .line 3
    sget-object v8, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v5, Landroidx/compose/foundation/v4$c$a;->b:I

    .line 7
    const/4 v9, 0x4

    .line 8
    const/4 v10, 0x3

    .line 9
    const/4 v1, 0x2

    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v11, 0x0

    .line 12
    const/4 v12, 0x0

    .line 13
    if-eqz v0, :cond_4

    .line 15
    if-eq v0, v2, :cond_3

    .line 17
    if-eq v0, v1, :cond_2

    .line 19
    if-eq v0, v10, :cond_1

    .line 21
    if-eq v0, v9, :cond_0

    .line 23
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    throw v0

    .line 31
    :cond_0
    iget-object v0, v5, Landroidx/compose/foundation/v4$c$a;->c:Ljava/lang/Object;

    .line 33
    check-cast v0, Ljava/lang/Throwable;

    .line 35
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 38
    goto/16 :goto_5

    .line 40
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    goto/16 :goto_2

    .line 45
    :cond_2
    :try_start_0
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    move-object/from16 v0, p1

    .line 50
    goto/16 :goto_1

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    goto/16 :goto_3

    .line 55
    :cond_3
    iget-object v0, v5, Landroidx/compose/foundation/v4$c$a;->a:Ljava/lang/Object;

    .line 57
    check-cast v0, Landroidx/compose/animation/core/n;

    .line 59
    iget-object v2, v5, Landroidx/compose/foundation/v4$c$a;->c:Ljava/lang/Object;

    .line 61
    check-cast v2, Ljava/lang/Float;

    .line 63
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 66
    move-object/from16 v19, v2

    .line 68
    move-object v2, v0

    .line 69
    move-object/from16 v0, v19

    .line 71
    goto :goto_0

    .line 72
    :cond_4
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 75
    iget-object v0, v5, Landroidx/compose/foundation/v4$c$a;->c:Ljava/lang/Object;

    .line 77
    check-cast v0, Ljava/lang/Float;

    .line 79
    if-nez v0, :cond_5

    .line 81
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    return-object v0

    .line 84
    :cond_5
    iget-object v3, v5, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

    .line 86
    invoke-static {v3}, Landroidx/compose/foundation/v4;->oc(Landroidx/compose/foundation/v4;)I

    .line 89
    move-result v13

    .line 90
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 93
    move-result v14

    .line 94
    iget-object v3, v5, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

    .line 96
    invoke-static {v3}, Landroidx/compose/foundation/v4;->nc(Landroidx/compose/foundation/v4;)I

    .line 99
    move-result v15

    .line 100
    iget-object v3, v5, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

    .line 102
    invoke-static {v3}, Landroidx/compose/foundation/v4;->lc(Landroidx/compose/foundation/v4;)I

    .line 105
    move-result v16

    .line 106
    iget-object v3, v5, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

    .line 108
    invoke-static {v3}, Landroidx/compose/foundation/v4;->rc(Landroidx/compose/foundation/v4;)F

    .line 111
    move-result v17

    .line 112
    iget-object v3, v5, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

    .line 114
    invoke-static {v3}, Landroidx/compose/ui/node/k;->v(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/unit/e;

    .line 117
    move-result-object v18

    .line 118
    invoke-static/range {v13 .. v18}, Landroidx/compose/foundation/d0;->d(IFIIFLandroidx/compose/ui/unit/e;)Landroidx/compose/animation/core/n;

    .line 121
    move-result-object v3

    .line 122
    iget-object v4, v5, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

    .line 124
    invoke-static {v4}, Landroidx/compose/foundation/v4;->pc(Landroidx/compose/foundation/v4;)Landroidx/compose/animation/core/c;

    .line 127
    move-result-object v4

    .line 128
    new-instance v6, Ljava/lang/Float;

    .line 130
    invoke-direct {v6, v12}, Ljava/lang/Float;-><init>(F)V

    .line 133
    iput-object v0, v5, Landroidx/compose/foundation/v4$c$a;->c:Ljava/lang/Object;

    .line 135
    iput-object v3, v5, Landroidx/compose/foundation/v4$c$a;->a:Ljava/lang/Object;

    .line 137
    iput v2, v5, Landroidx/compose/foundation/v4$c$a;->b:I

    .line 139
    invoke-virtual {v4, v6, v5}, Landroidx/compose/animation/core/c;->C(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 142
    move-result-object v2

    .line 143
    if-ne v2, v8, :cond_6

    .line 145
    goto :goto_4

    .line 146
    :cond_6
    move-object v2, v3

    .line 147
    :goto_0
    :try_start_1
    iget-object v3, v5, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

    .line 149
    invoke-static {v3}, Landroidx/compose/foundation/v4;->pc(Landroidx/compose/foundation/v4;)Landroidx/compose/animation/core/c;

    .line 152
    move-result-object v3

    .line 153
    iput-object v11, v5, Landroidx/compose/foundation/v4$c$a;->c:Ljava/lang/Object;

    .line 155
    iput-object v11, v5, Landroidx/compose/foundation/v4$c$a;->a:Ljava/lang/Object;

    .line 157
    iput v1, v5, Landroidx/compose/foundation/v4$c$a;->b:I

    .line 159
    move-object v1, v0

    .line 160
    move-object v0, v3

    .line 161
    const/4 v3, 0x0

    .line 162
    const/4 v4, 0x0

    .line 163
    const/16 v6, 0xc

    .line 165
    const/4 v7, 0x0

    .line 166
    invoke-static/range {v0 .. v7}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 169
    move-result-object v0

    .line 170
    if-ne v0, v8, :cond_7

    .line 172
    goto :goto_4

    .line 173
    :cond_7
    :goto_1
    check-cast v0, Landroidx/compose/animation/core/l;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 175
    iget-object v0, v5, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

    .line 177
    invoke-static {v0}, Landroidx/compose/foundation/v4;->pc(Landroidx/compose/foundation/v4;)Landroidx/compose/animation/core/c;

    .line 180
    move-result-object v0

    .line 181
    new-instance v1, Ljava/lang/Float;

    .line 183
    invoke-direct {v1, v12}, Ljava/lang/Float;-><init>(F)V

    .line 186
    iput v10, v5, Landroidx/compose/foundation/v4$c$a;->b:I

    .line 188
    invoke-virtual {v0, v1, v5}, Landroidx/compose/animation/core/c;->C(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 191
    move-result-object v0

    .line 192
    if-ne v0, v8, :cond_8

    .line 194
    goto :goto_4

    .line 195
    :cond_8
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    return-object v0

    .line 198
    :goto_3
    iget-object v1, v5, Landroidx/compose/foundation/v4$c$a;->d:Landroidx/compose/foundation/v4;

    .line 200
    invoke-static {v1}, Landroidx/compose/foundation/v4;->pc(Landroidx/compose/foundation/v4;)Landroidx/compose/animation/core/c;

    .line 203
    move-result-object v1

    .line 204
    new-instance v2, Ljava/lang/Float;

    .line 206
    invoke-direct {v2, v12}, Ljava/lang/Float;-><init>(F)V

    .line 209
    iput-object v0, v5, Landroidx/compose/foundation/v4$c$a;->c:Ljava/lang/Object;

    .line 211
    iput-object v11, v5, Landroidx/compose/foundation/v4$c$a;->a:Ljava/lang/Object;

    .line 213
    iput v9, v5, Landroidx/compose/foundation/v4$c$a;->b:I

    .line 215
    invoke-virtual {v1, v2, v5}, Landroidx/compose/animation/core/c;->C(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 218
    move-result-object v1

    .line 219
    if-ne v1, v8, :cond_9

    .line 221
    :goto_4
    return-object v8

    .line 222
    :cond_9
    :goto_5
    throw v0
.end method

.method public final j(Ljava/lang/Float;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Float;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/v4$c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/v4$c$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/v4$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

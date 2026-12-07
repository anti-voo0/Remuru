.class final Lcom/airbnb/lottie/compose/t$g;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "rememberLottieComposition.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/airbnb/lottie/compose/t;->v(Lcom/airbnb/lottie/compose/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)Lcom/airbnb/lottie/compose/i;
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$3"
    f = "rememberLottieComposition.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1
    }
    l = {
        0x5b,
        0x5d
    }
    m = "invokeSuspend"
    n = {
        "exception",
        "failedCount",
        "exception",
        "failedCount"
    }
    s = {
        "L$0",
        "I$0",
        "L$0",
        "I$0"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field c:I

.field final synthetic d:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Throwable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroid/content/Context;

.field final synthetic f:Lcom/airbnb/lottie/compose/l;

.field final synthetic g:Ljava/lang/String;

.field final synthetic h:Ljava/lang/String;

.field final synthetic i:Ljava/lang/String;

.field final synthetic j:Ljava/lang/String;

.field final synthetic k:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Lcom/airbnb/lottie/compose/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function3;Landroid/content/Context;Lcom/airbnb/lottie/compose/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Throwable;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Landroid/content/Context;",
            "Lcom/airbnb/lottie/compose/l;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Landroidx/compose/runtime/e5<",
            "Lcom/airbnb/lottie/compose/j;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/airbnb/lottie/compose/t$g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/airbnb/lottie/compose/t$g;->d:Lkotlin/jvm/functions/Function3;

    .line 3
    iput-object p2, p0, Lcom/airbnb/lottie/compose/t$g;->e:Landroid/content/Context;

    .line 5
    iput-object p3, p0, Lcom/airbnb/lottie/compose/t$g;->f:Lcom/airbnb/lottie/compose/l;

    .line 7
    iput-object p4, p0, Lcom/airbnb/lottie/compose/t$g;->g:Ljava/lang/String;

    .line 9
    iput-object p5, p0, Lcom/airbnb/lottie/compose/t$g;->h:Ljava/lang/String;

    .line 11
    iput-object p6, p0, Lcom/airbnb/lottie/compose/t$g;->i:Ljava/lang/String;

    .line 13
    iput-object p7, p0, Lcom/airbnb/lottie/compose/t$g;->j:Ljava/lang/String;

    .line 15
    iput-object p8, p0, Lcom/airbnb/lottie/compose/t$g;->k:Landroidx/compose/runtime/e5;

    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1, p9}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 21
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 10
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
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

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/airbnb/lottie/compose/t$g;

    .line 3
    iget-object v1, p0, Lcom/airbnb/lottie/compose/t$g;->d:Lkotlin/jvm/functions/Function3;

    .line 5
    iget-object v2, p0, Lcom/airbnb/lottie/compose/t$g;->e:Landroid/content/Context;

    .line 7
    iget-object v3, p0, Lcom/airbnb/lottie/compose/t$g;->f:Lcom/airbnb/lottie/compose/l;

    .line 9
    iget-object v4, p0, Lcom/airbnb/lottie/compose/t$g;->g:Ljava/lang/String;

    .line 11
    iget-object v5, p0, Lcom/airbnb/lottie/compose/t$g;->h:Ljava/lang/String;

    .line 13
    iget-object v6, p0, Lcom/airbnb/lottie/compose/t$g;->i:Ljava/lang/String;

    .line 15
    iget-object v7, p0, Lcom/airbnb/lottie/compose/t$g;->j:Ljava/lang/String;

    .line 17
    iget-object v8, p0, Lcom/airbnb/lottie/compose/t$g;->k:Landroidx/compose/runtime/e5;

    .line 19
    move-object v9, p2

    .line 20
    invoke-direct/range {v0 .. v9}, Lcom/airbnb/lottie/compose/t$g;-><init>(Lkotlin/jvm/functions/Function3;Landroid/content/Context;Lcom/airbnb/lottie/compose/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 23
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
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/lottie/compose/t$g;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v0, p0, Lcom/airbnb/lottie/compose/t$g;->c:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v0, :cond_2

    .line 9
    if-eq v0, v3, :cond_1

    .line 11
    if-ne v0, v2, :cond_0

    .line 13
    iget v4, p0, Lcom/airbnb/lottie/compose/t$g;->b:I

    .line 15
    iget-object v0, p0, Lcom/airbnb/lottie/compose/t$g;->a:Ljava/lang/Object;

    .line 17
    check-cast v0, Ljava/lang/Throwable;

    .line 19
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    move-object v11, p0

    .line 23
    goto/16 :goto_4

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    move-object p1, v0

    .line 27
    move v11, v4

    .line 28
    move-object v4, p1

    .line 29
    move p1, v11

    .line 30
    move-object v11, p0

    .line 31
    goto/16 :goto_6

    .line 33
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 35
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    throw p1

    .line 41
    :cond_1
    iget v0, p0, Lcom/airbnb/lottie/compose/t$g;->b:I

    .line 43
    iget-object v4, p0, Lcom/airbnb/lottie/compose/t$g;->a:Ljava/lang/Object;

    .line 45
    check-cast v4, Ljava/lang/Throwable;

    .line 47
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 54
    const/4 p1, 0x0

    .line 55
    const/4 v0, 0x0

    .line 56
    move-object v4, p1

    .line 57
    :goto_0
    iget-object p1, p0, Lcom/airbnb/lottie/compose/t$g;->k:Landroidx/compose/runtime/e5;

    .line 59
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lcom/airbnb/lottie/compose/j;

    .line 65
    invoke-virtual {p1}, Lcom/airbnb/lottie/compose/j;->isSuccess()Z

    .line 68
    move-result p1

    .line 69
    if-nez p1, :cond_5

    .line 71
    if-eqz v0, :cond_4

    .line 73
    iget-object p1, p0, Lcom/airbnb/lottie/compose/t$g;->d:Lkotlin/jvm/functions/Function3;

    .line 75
    new-instance v5, Ljava/lang/Integer;

    .line 77
    invoke-direct {v5, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 80
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 83
    iput-object v4, p0, Lcom/airbnb/lottie/compose/t$g;->a:Ljava/lang/Object;

    .line 85
    iput v0, p0, Lcom/airbnb/lottie/compose/t$g;->b:I

    .line 87
    iput v3, p0, Lcom/airbnb/lottie/compose/t$g;->c:I

    .line 89
    invoke-interface {p1, v5, v4, p0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v1, :cond_3

    .line 95
    move-object v11, p0

    .line 96
    goto :goto_3

    .line 97
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 99
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_5

    .line 105
    :cond_4
    move-object v12, v4

    .line 106
    move v4, v0

    .line 107
    move-object v0, v12

    .line 108
    goto :goto_2

    .line 109
    :cond_5
    move-object v11, p0

    .line 110
    goto :goto_7

    .line 111
    :goto_2
    :try_start_1
    iget-object v5, p0, Lcom/airbnb/lottie/compose/t$g;->e:Landroid/content/Context;

    .line 113
    iget-object v6, p0, Lcom/airbnb/lottie/compose/t$g;->f:Lcom/airbnb/lottie/compose/l;

    .line 115
    iget-object p1, p0, Lcom/airbnb/lottie/compose/t$g;->g:Ljava/lang/String;

    .line 117
    invoke-static {p1}, Lcom/airbnb/lottie/compose/t;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 120
    move-result-object v7

    .line 121
    iget-object p1, p0, Lcom/airbnb/lottie/compose/t$g;->h:Ljava/lang/String;

    .line 123
    invoke-static {p1}, Lcom/airbnb/lottie/compose/t;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    move-result-object v8

    .line 127
    iget-object p1, p0, Lcom/airbnb/lottie/compose/t$g;->i:Ljava/lang/String;

    .line 129
    invoke-static {p1}, Lcom/airbnb/lottie/compose/t;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    move-result-object v9

    .line 133
    iget-object v10, p0, Lcom/airbnb/lottie/compose/t$g;->j:Ljava/lang/String;

    .line 135
    iput-object v0, p0, Lcom/airbnb/lottie/compose/t$g;->a:Ljava/lang/Object;

    .line 137
    iput v4, p0, Lcom/airbnb/lottie/compose/t$g;->b:I

    .line 139
    iput v2, p0, Lcom/airbnb/lottie/compose/t$g;->c:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 141
    move-object v11, p0

    .line 142
    :try_start_2
    invoke-static/range {v5 .. v11}, Lcom/airbnb/lottie/compose/t;->f(Landroid/content/Context;Lcom/airbnb/lottie/compose/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 145
    move-result-object p1

    .line 146
    if-ne p1, v1, :cond_6

    .line 148
    :goto_3
    return-object v1

    .line 149
    :cond_6
    :goto_4
    check-cast p1, Lcom/airbnb/lottie/k;

    .line 151
    iget-object v5, v11, Lcom/airbnb/lottie/compose/t$g;->k:Landroidx/compose/runtime/e5;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 153
    :try_start_3
    invoke-interface {v5}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 156
    move-result-object v5

    .line 157
    check-cast v5, Lcom/airbnb/lottie/compose/j;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 159
    :try_start_4
    invoke-virtual {v5, p1}, Lcom/airbnb/lottie/compose/j;->c(Lcom/airbnb/lottie/k;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 162
    move v12, v4

    .line 163
    move-object v4, v0

    .line 164
    move v0, v12

    .line 165
    goto :goto_0

    .line 166
    :catchall_1
    move-exception v0

    .line 167
    :goto_5
    move-object p1, v0

    .line 168
    move v12, v4

    .line 169
    move-object v4, p1

    .line 170
    move p1, v12

    .line 171
    goto :goto_6

    .line 172
    :catchall_2
    move-exception v0

    .line 173
    goto :goto_5

    .line 174
    :catchall_3
    move-exception v0

    .line 175
    move-object v11, p0

    .line 176
    goto :goto_5

    .line 177
    :goto_6
    add-int/lit8 v0, p1, 0x1

    .line 179
    goto :goto_0

    .line 180
    :goto_7
    iget-object p1, v11, Lcom/airbnb/lottie/compose/t$g;->k:Landroidx/compose/runtime/e5;

    .line 182
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 185
    move-result-object p1

    .line 186
    check-cast p1, Lcom/airbnb/lottie/compose/j;

    .line 188
    invoke-virtual {p1}, Lcom/airbnb/lottie/compose/j;->b()Z

    .line 191
    move-result p1

    .line 192
    if-nez p1, :cond_7

    .line 194
    if-eqz v4, :cond_7

    .line 196
    iget-object p1, v11, Lcom/airbnb/lottie/compose/t$g;->k:Landroidx/compose/runtime/e5;

    .line 198
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 201
    move-result-object p1

    .line 202
    check-cast p1, Lcom/airbnb/lottie/compose/j;

    .line 204
    invoke-virtual {p1, v4}, Lcom/airbnb/lottie/compose/j;->w(Ljava/lang/Throwable;)V

    .line 207
    :cond_7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    return-object p1
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/m;
        .end annotation
    .end param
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

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/lottie/compose/t$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/airbnb/lottie/compose/t$g;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Lcom/airbnb/lottie/compose/t$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

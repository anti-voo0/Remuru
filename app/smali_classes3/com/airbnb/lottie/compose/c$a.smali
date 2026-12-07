.class final Lcom/airbnb/lottie/compose/c$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "LottieAnimatable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/airbnb/lottie/compose/c;->G(Lcom/airbnb/lottie/k;IIZFLcom/airbnb/lottie/compose/h;FZLcom/airbnb/lottie/compose/g;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/lottie/compose/c$a$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function1<",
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
        "\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"
    }
    d2 = {
        "<anonymous>",
        ""
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2"
    f = "LottieAnimatable.kt"
    i = {}
    l = {
        0x10d
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Lcom/airbnb/lottie/compose/c;

.field final synthetic c:I

.field final synthetic d:I

.field final synthetic e:Z

.field final synthetic f:F

.field final synthetic g:Lcom/airbnb/lottie/compose/h;

.field final synthetic h:Lcom/airbnb/lottie/k;

.field final synthetic i:F

.field final synthetic j:Z

.field final synthetic k:Z

.field final synthetic l:Lcom/airbnb/lottie/compose/g;


# direct methods
.method constructor <init>(Lcom/airbnb/lottie/compose/c;IIZFLcom/airbnb/lottie/compose/h;Lcom/airbnb/lottie/k;FZZLcom/airbnb/lottie/compose/g;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/compose/c;",
            "IIZF",
            "Lcom/airbnb/lottie/compose/h;",
            "Lcom/airbnb/lottie/k;",
            "FZZ",
            "Lcom/airbnb/lottie/compose/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/airbnb/lottie/compose/c$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 3
    iput p2, p0, Lcom/airbnb/lottie/compose/c$a;->c:I

    .line 5
    iput p3, p0, Lcom/airbnb/lottie/compose/c$a;->d:I

    .line 7
    iput-boolean p4, p0, Lcom/airbnb/lottie/compose/c$a;->e:Z

    .line 9
    iput p5, p0, Lcom/airbnb/lottie/compose/c$a;->f:F

    .line 11
    iput-object p6, p0, Lcom/airbnb/lottie/compose/c$a;->g:Lcom/airbnb/lottie/compose/h;

    .line 13
    iput-object p7, p0, Lcom/airbnb/lottie/compose/c$a;->h:Lcom/airbnb/lottie/k;

    .line 15
    iput p8, p0, Lcom/airbnb/lottie/compose/c$a;->i:F

    .line 17
    iput-boolean p9, p0, Lcom/airbnb/lottie/compose/c$a;->j:Z

    .line 19
    iput-boolean p10, p0, Lcom/airbnb/lottie/compose/c$a;->k:Z

    .line 21
    iput-object p11, p0, Lcom/airbnb/lottie/compose/c$a;->l:Lcom/airbnb/lottie/compose/g;

    .line 23
    const/4 p1, 0x1

    .line 24
    invoke-direct {p0, p1, p12}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 27
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 13
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    new-instance v0, Lcom/airbnb/lottie/compose/c$a;

    .line 3
    iget-object v1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 5
    iget v2, p0, Lcom/airbnb/lottie/compose/c$a;->c:I

    .line 7
    iget v3, p0, Lcom/airbnb/lottie/compose/c$a;->d:I

    .line 9
    iget-boolean v4, p0, Lcom/airbnb/lottie/compose/c$a;->e:Z

    .line 11
    iget v5, p0, Lcom/airbnb/lottie/compose/c$a;->f:F

    .line 13
    iget-object v6, p0, Lcom/airbnb/lottie/compose/c$a;->g:Lcom/airbnb/lottie/compose/h;

    .line 15
    iget-object v7, p0, Lcom/airbnb/lottie/compose/c$a;->h:Lcom/airbnb/lottie/k;

    .line 17
    iget v8, p0, Lcom/airbnb/lottie/compose/c$a;->i:F

    .line 19
    iget-boolean v9, p0, Lcom/airbnb/lottie/compose/c$a;->j:Z

    .line 21
    iget-boolean v10, p0, Lcom/airbnb/lottie/compose/c$a;->k:Z

    .line 23
    iget-object v11, p0, Lcom/airbnb/lottie/compose/c$a;->l:Lcom/airbnb/lottie/compose/g;

    .line 25
    move-object v12, p1

    .line 26
    invoke-direct/range {v0 .. v12}, Lcom/airbnb/lottie/compose/c$a;-><init>(Lcom/airbnb/lottie/compose/c;IIZFLcom/airbnb/lottie/compose/h;Lcom/airbnb/lottie/k;FZZLcom/airbnb/lottie/compose/g;Lkotlin/coroutines/Continuation;)V

    .line 29
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/lottie/compose/c$a;->j(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Lcom/airbnb/lottie/compose/c$a;->a:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-ne v1, v3, :cond_0

    .line 11
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    goto/16 :goto_1

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    move-object p1, v0

    .line 18
    goto/16 :goto_2

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p1

    .line 28
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 31
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 33
    iget v1, p0, Lcom/airbnb/lottie/compose/c$a;->c:I

    .line 35
    invoke-static {p1, v1}, Lcom/airbnb/lottie/compose/c;->X(Lcom/airbnb/lottie/compose/c;I)V

    .line 38
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 40
    iget v1, p0, Lcom/airbnb/lottie/compose/c$a;->d:I

    .line 42
    invoke-static {p1, v1}, Lcom/airbnb/lottie/compose/c;->Y(Lcom/airbnb/lottie/compose/c;I)V

    .line 45
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 47
    iget-boolean v1, p0, Lcom/airbnb/lottie/compose/c$a;->e:Z

    .line 49
    invoke-static {p1, v1}, Lcom/airbnb/lottie/compose/c;->b0(Lcom/airbnb/lottie/compose/c;Z)V

    .line 52
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 54
    iget v1, p0, Lcom/airbnb/lottie/compose/c$a;->f:F

    .line 56
    invoke-static {p1, v1}, Lcom/airbnb/lottie/compose/c;->c0(Lcom/airbnb/lottie/compose/c;F)V

    .line 59
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 61
    iget-object v1, p0, Lcom/airbnb/lottie/compose/c$a;->g:Lcom/airbnb/lottie/compose/h;

    .line 63
    invoke-static {p1, v1}, Lcom/airbnb/lottie/compose/c;->M(Lcom/airbnb/lottie/compose/c;Lcom/airbnb/lottie/compose/h;)V

    .line 66
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 68
    iget-object v1, p0, Lcom/airbnb/lottie/compose/c$a;->h:Lcom/airbnb/lottie/k;

    .line 70
    invoke-static {p1, v1}, Lcom/airbnb/lottie/compose/c;->Q(Lcom/airbnb/lottie/compose/c;Lcom/airbnb/lottie/k;)V

    .line 73
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 75
    iget v1, p0, Lcom/airbnb/lottie/compose/c$a;->i:F

    .line 77
    invoke-static {p1, v1}, Lcom/airbnb/lottie/compose/c;->e0(Lcom/airbnb/lottie/compose/c;F)V

    .line 80
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 82
    iget-boolean v1, p0, Lcom/airbnb/lottie/compose/c$a;->j:Z

    .line 84
    invoke-static {p1, v1}, Lcom/airbnb/lottie/compose/c;->d0(Lcom/airbnb/lottie/compose/c;Z)V

    .line 87
    iget-boolean p1, p0, Lcom/airbnb/lottie/compose/c$a;->k:Z

    .line 89
    if-nez p1, :cond_2

    .line 91
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 93
    const-wide/high16 v4, -0x8000000000000000L

    .line 95
    invoke-static {p1, v4, v5}, Lcom/airbnb/lottie/compose/c;->Z(Lcom/airbnb/lottie/compose/c;J)V

    .line 98
    :cond_2
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->h:Lcom/airbnb/lottie/k;

    .line 100
    if-nez p1, :cond_3

    .line 102
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 104
    invoke-static {p1, v2}, Lcom/airbnb/lottie/compose/c;->a0(Lcom/airbnb/lottie/compose/c;Z)V

    .line 107
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    return-object p1

    .line 110
    :cond_3
    iget p1, p0, Lcom/airbnb/lottie/compose/c$a;->f:F

    .line 112
    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_4

    .line 118
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 120
    invoke-static {p1}, Lcom/airbnb/lottie/compose/c;->w(Lcom/airbnb/lottie/compose/c;)F

    .line 123
    move-result v0

    .line 124
    invoke-static {p1, v0}, Lcom/airbnb/lottie/compose/c;->e0(Lcom/airbnb/lottie/compose/c;F)V

    .line 127
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 129
    invoke-static {p1, v2}, Lcom/airbnb/lottie/compose/c;->a0(Lcom/airbnb/lottie/compose/c;Z)V

    .line 132
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 134
    iget v0, p0, Lcom/airbnb/lottie/compose/c$a;->d:I

    .line 136
    invoke-static {p1, v0}, Lcom/airbnb/lottie/compose/c;->X(Lcom/airbnb/lottie/compose/c;I)V

    .line 139
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    return-object p1

    .line 142
    :cond_4
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 144
    invoke-static {p1, v3}, Lcom/airbnb/lottie/compose/c;->a0(Lcom/airbnb/lottie/compose/c;Z)V

    .line 147
    :try_start_1
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->l:Lcom/airbnb/lottie/compose/g;

    .line 149
    sget-object v1, Lcom/airbnb/lottie/compose/c$a$b;->a:[I

    .line 151
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 154
    move-result p1

    .line 155
    aget p1, v1, p1

    .line 157
    if-eq p1, v3, :cond_6

    .line 159
    const/4 v1, 0x2

    .line 160
    if-ne p1, v1, :cond_5

    .line 162
    sget-object p1, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 164
    goto :goto_0

    .line 165
    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 167
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 170
    throw p1

    .line 171
    :cond_6
    sget-object p1, Lkotlinx/coroutines/y2;->b:Lkotlinx/coroutines/y2;

    .line 173
    :goto_0
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 176
    move-result-object v1

    .line 177
    invoke-static {v1}, Lkotlinx/coroutines/o2;->A(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m2;

    .line 180
    move-result-object v6

    .line 181
    new-instance v4, Lcom/airbnb/lottie/compose/c$a$a;

    .line 183
    iget-object v5, p0, Lcom/airbnb/lottie/compose/c$a;->l:Lcom/airbnb/lottie/compose/g;

    .line 185
    iget v7, p0, Lcom/airbnb/lottie/compose/c$a;->d:I

    .line 187
    iget v8, p0, Lcom/airbnb/lottie/compose/c$a;->c:I

    .line 189
    iget-object v9, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 191
    const/4 v10, 0x0

    .line 192
    invoke-direct/range {v4 .. v10}, Lcom/airbnb/lottie/compose/c$a$a;-><init>(Lcom/airbnb/lottie/compose/g;Lkotlinx/coroutines/m2;IILcom/airbnb/lottie/compose/c;Lkotlin/coroutines/Continuation;)V

    .line 195
    iput v3, p0, Lcom/airbnb/lottie/compose/c$a;->a:I

    .line 197
    invoke-static {p1, v4, p0}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 200
    move-result-object p1

    .line 201
    if-ne p1, v0, :cond_7

    .line 203
    return-object v0

    .line 204
    :cond_7
    :goto_1
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 207
    move-result-object p1

    .line 208
    invoke-static {p1}, Lkotlinx/coroutines/o2;->y(Lkotlin/coroutines/CoroutineContext;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 211
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 213
    invoke-static {p1, v2}, Lcom/airbnb/lottie/compose/c;->a0(Lcom/airbnb/lottie/compose/c;Z)V

    .line 216
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    return-object p1

    .line 219
    :goto_2
    iget-object v0, p0, Lcom/airbnb/lottie/compose/c$a;->b:Lcom/airbnb/lottie/compose/c;

    .line 221
    invoke-static {v0, v2}, Lcom/airbnb/lottie/compose/c;->a0(Lcom/airbnb/lottie/compose/c;Z)V

    .line 224
    throw p1
.end method

.method public final j(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    invoke-virtual {p0, p1}, Lcom/airbnb/lottie/compose/c$a;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/airbnb/lottie/compose/c$a;

    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, v0}, Lcom/airbnb/lottie/compose/c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

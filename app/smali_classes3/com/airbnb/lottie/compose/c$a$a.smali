.class final Lcom/airbnb/lottie/compose/c$a$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "LottieAnimatable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/airbnb/lottie/compose/c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/lottie/compose/c$a$a$a;
    }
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
    c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2$1"
    f = "LottieAnimatable.kt"
    i = {}
    l = {
        0x115
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Lcom/airbnb/lottie/compose/g;

.field final synthetic c:Lkotlinx/coroutines/m2;

.field final synthetic d:I

.field final synthetic e:I

.field final synthetic f:Lcom/airbnb/lottie/compose/c;


# direct methods
.method constructor <init>(Lcom/airbnb/lottie/compose/g;Lkotlinx/coroutines/m2;IILcom/airbnb/lottie/compose/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/compose/g;",
            "Lkotlinx/coroutines/m2;",
            "II",
            "Lcom/airbnb/lottie/compose/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/airbnb/lottie/compose/c$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/airbnb/lottie/compose/c$a$a;->b:Lcom/airbnb/lottie/compose/g;

    .line 3
    iput-object p2, p0, Lcom/airbnb/lottie/compose/c$a$a;->c:Lkotlinx/coroutines/m2;

    .line 5
    iput p3, p0, Lcom/airbnb/lottie/compose/c$a$a;->d:I

    .line 7
    iput p4, p0, Lcom/airbnb/lottie/compose/c$a$a;->e:I

    .line 9
    iput-object p5, p0, Lcom/airbnb/lottie/compose/c$a$a;->f:Lcom/airbnb/lottie/compose/c;

    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/airbnb/lottie/compose/c$a$a;

    .line 3
    iget-object v1, p0, Lcom/airbnb/lottie/compose/c$a$a;->b:Lcom/airbnb/lottie/compose/g;

    .line 5
    iget-object v2, p0, Lcom/airbnb/lottie/compose/c$a$a;->c:Lkotlinx/coroutines/m2;

    .line 7
    iget v3, p0, Lcom/airbnb/lottie/compose/c$a$a;->d:I

    .line 9
    iget v4, p0, Lcom/airbnb/lottie/compose/c$a$a;->e:I

    .line 11
    iget-object v5, p0, Lcom/airbnb/lottie/compose/c$a$a;->f:Lcom/airbnb/lottie/compose/c;

    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/airbnb/lottie/compose/c$a$a;-><init>(Lcom/airbnb/lottie/compose/g;Lkotlinx/coroutines/m2;IILcom/airbnb/lottie/compose/c;Lkotlin/coroutines/Continuation;)V

    .line 17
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
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/lottie/compose/c$a$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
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
    iget v1, p0, Lcom/airbnb/lottie/compose/c$a$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 25
    :cond_2
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a$a;->b:Lcom/airbnb/lottie/compose/g;

    .line 27
    sget-object v1, Lcom/airbnb/lottie/compose/c$a$a$a;->a:[I

    .line 29
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 32
    move-result p1

    .line 33
    aget p1, v1, p1

    .line 35
    if-ne p1, v2, :cond_4

    .line 37
    iget-object p1, p0, Lcom/airbnb/lottie/compose/c$a$a;->c:Lkotlinx/coroutines/m2;

    .line 39
    invoke-interface {p1}, Lkotlinx/coroutines/m2;->isActive()Z

    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_3

    .line 45
    iget p1, p0, Lcom/airbnb/lottie/compose/c$a$a;->d:I

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    iget p1, p0, Lcom/airbnb/lottie/compose/c$a$a;->e:I

    .line 50
    goto :goto_0

    .line 51
    :cond_4
    iget p1, p0, Lcom/airbnb/lottie/compose/c$a$a;->d:I

    .line 53
    :goto_0
    iget-object v1, p0, Lcom/airbnb/lottie/compose/c$a$a;->f:Lcom/airbnb/lottie/compose/c;

    .line 55
    iput v2, p0, Lcom/airbnb/lottie/compose/c$a$a;->a:I

    .line 57
    invoke-static {v1, p1, p0}, Lcom/airbnb/lottie/compose/c;->c(Lcom/airbnb/lottie/compose/c;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v0, :cond_5

    .line 63
    return-object v0

    .line 64
    :cond_5
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 66
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    move-result p1

    .line 70
    if-nez p1, :cond_2

    .line 72
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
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
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/lottie/compose/c$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/airbnb/lottie/compose/c$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Lcom/airbnb/lottie/compose/c$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.class final Landroidx/constraintlayout/compose/v1$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MotionCarousel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/v1;->b(Landroidx/constraintlayout/compose/i2;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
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
    c = "androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$1$1"
    f = "MotionCarousel.kt"
    i = {}
    l = {
        0xc5
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/constraintlayout/compose/a2;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/constraintlayout/compose/carousel/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/constraintlayout/compose/carousel/b<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Ljava/lang/String;

.field final synthetic e:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/runtime/d9;Landroidx/constraintlayout/compose/carousel/b;Ljava/lang/String;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Landroidx/constraintlayout/compose/a2;",
            ">;",
            "Landroidx/constraintlayout/compose/carousel/b<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/j;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/constraintlayout/compose/v1$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/v1$c;->b:Landroidx/compose/runtime/d9;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/v1$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/v1$c;->d:Ljava/lang/String;

    .line 7
    iput-object p4, p0, Landroidx/constraintlayout/compose/v1$c;->e:Landroidx/compose/runtime/e5;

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
    new-instance v0, Landroidx/constraintlayout/compose/v1$c;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/v1$c;->b:Landroidx/compose/runtime/d9;

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/compose/v1$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 7
    iget-object v3, p0, Landroidx/constraintlayout/compose/v1$c;->d:Ljava/lang/String;

    .line 9
    iget-object v4, p0, Landroidx/constraintlayout/compose/v1$c;->e:Landroidx/compose/runtime/e5;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/compose/v1$c;-><init>(Landroidx/compose/runtime/d9;Landroidx/constraintlayout/compose/carousel/b;Ljava/lang/String;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/v1$c;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/constraintlayout/compose/v1$c;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto :goto_0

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
    iget-object p1, p0, Landroidx/constraintlayout/compose/v1$c;->e:Landroidx/compose/runtime/e5;

    .line 27
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Landroidx/constraintlayout/compose/j;

    .line 33
    invoke-virtual {p1}, Landroidx/constraintlayout/compose/j;->j()I

    .line 36
    move-result p1

    .line 37
    add-int/2addr p1, v2

    .line 38
    iget-object v1, p0, Landroidx/constraintlayout/compose/v1$c;->b:Landroidx/compose/runtime/d9;

    .line 40
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroidx/constraintlayout/compose/a2;

    .line 46
    invoke-interface {v1}, Landroidx/constraintlayout/compose/a2;->count()I

    .line 49
    move-result v1

    .line 50
    if-ge p1, v1, :cond_3

    .line 52
    iget-object p1, p0, Landroidx/constraintlayout/compose/v1$c;->e:Landroidx/compose/runtime/e5;

    .line 54
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Landroidx/constraintlayout/compose/j;

    .line 60
    invoke-virtual {p1}, Landroidx/constraintlayout/compose/j;->j()I

    .line 63
    move-result v1

    .line 64
    add-int/2addr v1, v2

    .line 65
    invoke-virtual {p1, v1}, Landroidx/constraintlayout/compose/j;->o(I)V

    .line 68
    iget-object p1, p0, Landroidx/constraintlayout/compose/v1$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 70
    iget-object v1, p0, Landroidx/constraintlayout/compose/v1$c;->d:Ljava/lang/String;

    .line 72
    iput v2, p0, Landroidx/constraintlayout/compose/v1$c;->a:I

    .line 74
    invoke-virtual {p1, v1, p0}, Landroidx/constraintlayout/compose/carousel/b;->O(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    move-result-object p1

    .line 78
    if-ne p1, v0, :cond_2

    .line 80
    return-object v0

    .line 81
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/constraintlayout/compose/v1$c;->e:Landroidx/compose/runtime/e5;

    .line 83
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Landroidx/constraintlayout/compose/j;

    .line 89
    sget-object v0, Landroidx/constraintlayout/compose/u1;->FORWARD:Landroidx/constraintlayout/compose/u1;

    .line 91
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/compose/j;->n(Landroidx/constraintlayout/compose/u1;)V

    .line 94
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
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
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/v1$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/constraintlayout/compose/v1$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/compose/v1$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

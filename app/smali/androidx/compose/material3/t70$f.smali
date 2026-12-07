.class final Landroidx/compose/material3/t70$f;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/t70;->x0(Landroidx/compose/ui/g0;Landroidx/compose/material3/v50;Landroidx/compose/material3/i80;Landroidx/compose/runtime/h0;I)V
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
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1"
    f = "TimePicker.kt"
    i = {}
    l = {}
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/ui/node/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/node/h2<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/material3/i80;

.field final synthetic d:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/input/y0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/input/y0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/node/h2;Landroidx/compose/material3/i80;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/node/h2<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/material3/i80;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/input/y0;",
            ">;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/input/y0;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/t70$f;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/t70$f;->b:Landroidx/compose/ui/node/h2;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/t70$f;->c:Landroidx/compose/material3/i80;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/t70$f;->d:Landroidx/compose/runtime/e5;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/t70$f;->e:Landroidx/compose/runtime/e5;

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
    new-instance v0, Landroidx/compose/material3/t70$f;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/t70$f;->b:Landroidx/compose/ui/node/h2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/t70$f;->c:Landroidx/compose/material3/i80;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/t70$f;->d:Landroidx/compose/runtime/e5;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/t70$f;->e:Landroidx/compose/runtime/e5;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/t70$f;-><init>(Landroidx/compose/ui/node/h2;Landroidx/compose/material3/i80;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/t70$f;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v0, p0, Landroidx/compose/material3/t70$f;->a:I

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 10
    iget-object p1, p0, Landroidx/compose/material3/t70$f;->b:Landroidx/compose/ui/node/h2;

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/node/h2;->a()Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 24
    iget-object p1, p0, Landroidx/compose/material3/t70$f;->d:Landroidx/compose/runtime/e5;

    .line 26
    iget-object v1, p0, Landroidx/compose/material3/t70$f;->c:Landroidx/compose/material3/i80;

    .line 28
    invoke-static {v1}, Landroidx/compose/material3/t70;->i1(Landroidx/compose/material3/i80;)Landroidx/compose/ui/text/input/y0;

    .line 31
    move-result-object v1

    .line 32
    invoke-interface {p1, v1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 35
    iget-object p1, p0, Landroidx/compose/material3/t70$f;->e:Landroidx/compose/runtime/e5;

    .line 37
    iget-object v1, p0, Landroidx/compose/material3/t70$f;->c:Landroidx/compose/material3/i80;

    .line 39
    invoke-static {v1}, Landroidx/compose/material3/t70;->n1(Landroidx/compose/material3/i80;)Landroidx/compose/ui/text/input/y0;

    .line 42
    move-result-object v1

    .line 43
    invoke-interface {p1, v1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 46
    :cond_0
    iget-object p1, p0, Landroidx/compose/material3/t70$f;->b:Landroidx/compose/ui/node/h2;

    .line 48
    invoke-virtual {p1, v0}, Landroidx/compose/ui/node/h2;->b(Ljava/lang/Object;)V

    .line 51
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    return-object p1

    .line 54
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 56
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/t70$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/t70$f;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/t70$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

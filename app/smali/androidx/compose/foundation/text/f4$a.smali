.class final Landroidx/compose/foundation/text/f4$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "CoreTextField.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/f4;->w(Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;ZIILandroidx/compose/ui/text/input/u;Landroidx/compose/foundation/text/k5;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/text/h8;Landroidx/compose/runtime/h0;III)V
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
    c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1"
    f = "CoreTextField.kt"
    i = {}
    l = {
        0x16b
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/s5;

.field final synthetic c:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/ui/text/input/a1;

.field final synthetic e:Landroidx/compose/foundation/text/selection/s4;

.field final synthetic f:Landroidx/compose/ui/text/input/u;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/s5;Landroidx/compose/runtime/d9;Landroidx/compose/ui/text/input/a1;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/s5;",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/text/input/a1;",
            "Landroidx/compose/foundation/text/selection/s4;",
            "Landroidx/compose/ui/text/input/u;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/f4$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/f4$a;->b:Landroidx/compose/foundation/text/s5;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/f4$a;->c:Landroidx/compose/runtime/d9;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/f4$a;->d:Landroidx/compose/ui/text/input/a1;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/text/f4$a;->e:Landroidx/compose/foundation/text/selection/s4;

    .line 9
    iput-object p5, p0, Landroidx/compose/foundation/text/f4$a;->f:Landroidx/compose/ui/text/input/u;

    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    return-void
.end method

.method public static j(Landroidx/compose/runtime/d9;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/f4;->W(Landroidx/compose/runtime/d9;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final n(Landroidx/compose/runtime/d9;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/f4;->W(Landroidx/compose/runtime/d9;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Landroidx/compose/foundation/text/f4$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/f4$a;->b:Landroidx/compose/foundation/text/s5;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/f4$a;->c:Landroidx/compose/runtime/d9;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/f4$a;->d:Landroidx/compose/ui/text/input/a1;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/f4$a;->e:Landroidx/compose/foundation/text/selection/s4;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/text/f4$a;->f:Landroidx/compose/ui/text/input/u;

    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/f4$a;-><init>(Landroidx/compose/foundation/text/s5;Landroidx/compose/runtime/d9;Landroidx/compose/ui/text/input/a1;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/f4$a;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/f4$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 27
    :try_start_1
    iget-object p1, p0, Landroidx/compose/foundation/text/f4$a;->c:Landroidx/compose/runtime/d9;

    .line 29
    new-instance v1, Landroidx/compose/foundation/text/e4;

    .line 31
    invoke-direct {v1, p1}, Landroidx/compose/foundation/text/e4;-><init>(Landroidx/compose/runtime/d9;)V

    .line 34
    invoke-static {v1}, Landroidx/compose/runtime/t8;->z(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;

    .line 37
    move-result-object p1

    .line 38
    new-instance v1, Landroidx/compose/foundation/text/f4$a$a;

    .line 40
    iget-object v3, p0, Landroidx/compose/foundation/text/f4$a;->b:Landroidx/compose/foundation/text/s5;

    .line 42
    iget-object v4, p0, Landroidx/compose/foundation/text/f4$a;->d:Landroidx/compose/ui/text/input/a1;

    .line 44
    iget-object v5, p0, Landroidx/compose/foundation/text/f4$a;->e:Landroidx/compose/foundation/text/selection/s4;

    .line 46
    iget-object v6, p0, Landroidx/compose/foundation/text/f4$a;->f:Landroidx/compose/ui/text/input/u;

    .line 48
    invoke-direct {v1, v3, v4, v5, v6}, Landroidx/compose/foundation/text/f4$a$a;-><init>(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/a1;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;)V

    .line 51
    iput v2, p0, Landroidx/compose/foundation/text/f4$a;->a:I

    .line 53
    check-cast p1, Lkotlinx/coroutines/flow/a;

    .line 55
    invoke-virtual {p1, v1, p0}, Lkotlinx/coroutines/flow/a;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 58
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    if-ne p1, v0, :cond_2

    .line 61
    return-object v0

    .line 62
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/text/f4$a;->b:Landroidx/compose/foundation/text/s5;

    .line 64
    invoke-static {p1}, Landroidx/compose/foundation/text/f4;->X(Landroidx/compose/foundation/text/s5;)V

    .line 67
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    return-object p1

    .line 70
    :goto_1
    iget-object v0, p0, Landroidx/compose/foundation/text/f4$a;->b:Landroidx/compose/foundation/text/s5;

    .line 72
    invoke-static {v0}, Landroidx/compose/foundation/text/f4;->X(Landroidx/compose/foundation/text/s5;)V

    .line 75
    throw p1
.end method

.method public final l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/f4$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/f4$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/f4$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

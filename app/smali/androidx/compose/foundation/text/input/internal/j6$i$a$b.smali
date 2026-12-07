.class final Landroidx/compose/foundation/text/input/internal/j6$i$a$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldDecoratorModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/j6$i$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2"
    f = "TextFieldDecoratorModifier.kt"
    i = {}
    l = {
        0xff
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/input/internal/j6;

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field final synthetic d:Landroidx/compose/ui/input/pointer/n0;

.field final synthetic e:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/j6;",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/j6$i$a$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->b:Landroidx/compose/foundation/text/input/internal/j6;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->d:Landroidx/compose/ui/input/pointer/n0;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->e:Lkotlin/jvm/functions/Function0;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->n(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Uc(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlinx/coroutines/m2;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Yc(Landroidx/compose/foundation/text/input/internal/j6;)Landroidx/compose/ui/platform/v4;

    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Landroidx/compose/ui/platform/v4;->a()V

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    invoke-static {p0, v0}, Landroidx/compose/foundation/text/input/internal/j6;->ad(Landroidx/compose/foundation/text/input/internal/j6;Z)V

    .line 19
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p0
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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->b:Landroidx/compose/foundation/text/input/internal/j6;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->d:Landroidx/compose/ui/input/pointer/n0;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;-><init>(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->b:Landroidx/compose/foundation/text/input/internal/j6;

    .line 27
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/j6;->Cd()Landroidx/compose/foundation/interaction/j;

    .line 30
    move-result-object v5

    .line 31
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 33
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->d:Landroidx/compose/ui/input/pointer/n0;

    .line 35
    iget-object v6, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->e:Lkotlin/jvm/functions/Function0;

    .line 37
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->b:Landroidx/compose/foundation/text/input/internal/j6;

    .line 39
    new-instance v7, Landroidx/compose/foundation/text/input/internal/l6;

    .line 41
    invoke-direct {v7, p1}, Landroidx/compose/foundation/text/input/internal/l6;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 44
    iput v2, p0, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->a:I

    .line 46
    move-object v8, p0

    .line 47
    invoke-virtual/range {v3 .. v8}, Landroidx/compose/foundation/text/input/internal/selection/a0;->d0(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    if-ne p1, v0, :cond_2

    .line 53
    return-object v0

    .line 54
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/j6$i$a$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

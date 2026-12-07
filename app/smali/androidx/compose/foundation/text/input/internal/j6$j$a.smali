.class final Landroidx/compose/foundation/text/input/internal/j6$j$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldDecoratorModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/j6$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/platform/i3;",
        "Lkotlin/coroutines/Continuation<",
        "*>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/platform/i3;",
        "",
        "<anonymous>",
        "(Landroidx/compose/ui/platform/i3;)Ljava/lang/Void;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1"
    f = "TextFieldDecoratorModifier.kt"
    i = {}
    l = {
        0x332
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/j6;

.field final synthetic d:Landroidx/compose/foundation/content/internal/c;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/foundation/content/internal/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/j6;",
            "Landroidx/compose/foundation/content/internal/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/j6$j$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->d:Landroidx/compose/foundation/content/internal/c;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/text/input/internal/j6;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/j6$j$a;->z(Landroidx/compose/foundation/text/input/internal/j6;Z)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/j6$j$a;->q(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final q(Landroidx/compose/foundation/text/input/internal/j6;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Id()Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Landroidx/compose/foundation/text/input/internal/selection/r0;->Selection:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 7
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->x1(Landroidx/compose/foundation/text/input/internal/selection/r0;)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final z(Landroidx/compose/foundation/text/input/internal/j6;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/j6;->Id()Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->g1(Z)V

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/j6$j$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->d:Landroidx/compose/foundation/content/internal/c;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/compose/foundation/text/input/internal/j6$j$a;-><init>(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/foundation/content/internal/c;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->b:Ljava/lang/Object;

    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/platform/i3;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6$j$a;->n(Landroidx/compose/ui/platform/i3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-eq v1, v2, :cond_0

    .line 10
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    throw p1

    .line 18
    :cond_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 25
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->b:Ljava/lang/Object;

    .line 27
    move-object v3, p1

    .line 28
    check-cast v3, Landroidx/compose/ui/platform/i3;

    .line 30
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 32
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/j6;->Jd()Landroidx/compose/foundation/text/input/internal/n7;

    .line 35
    move-result-object v4

    .line 36
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 38
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/j6;->Kd()Landroidx/compose/foundation/text/input/internal/d7;

    .line 41
    move-result-object v5

    .line 42
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 44
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/j6;->Ed()Landroidx/compose/foundation/text/m5;

    .line 47
    move-result-object p1

    .line 48
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 50
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/j6;->Gd()Z

    .line 53
    move-result v1

    .line 54
    invoke-virtual {p1, v1}, Landroidx/compose/foundation/text/m5;->E(Z)Landroidx/compose/ui/text/input/u;

    .line 57
    move-result-object v6

    .line 58
    iget-object v7, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->d:Landroidx/compose/foundation/content/internal/c;

    .line 60
    new-instance v8, Landroidx/compose/foundation/text/input/internal/j6$j$a$a;

    .line 62
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 64
    invoke-direct {v8, p1}, Landroidx/compose/foundation/text/input/internal/j6$j$a$a;-><init>(Ljava/lang/Object;)V

    .line 67
    new-instance v9, Landroidx/compose/foundation/text/input/internal/m6;

    .line 69
    invoke-direct {v9, p1}, Landroidx/compose/foundation/text/input/internal/m6;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 72
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/j6;->Hd()Lkotlinx/coroutines/flow/h0;

    .line 75
    move-result-object v10

    .line 76
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 78
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 81
    move-result-object v1

    .line 82
    invoke-static {p1, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 85
    move-result-object p1

    .line 86
    move-object v11, p1

    .line 87
    check-cast v11, Landroidx/compose/ui/platform/l5;

    .line 89
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 91
    new-instance v12, Landroidx/compose/foundation/text/input/internal/n6;

    .line 93
    invoke-direct {v12, p1}, Landroidx/compose/foundation/text/input/internal/n6;-><init>(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 96
    iput v2, p0, Landroidx/compose/foundation/text/input/internal/j6$j$a;->a:I

    .line 98
    move-object v13, p0

    .line 99
    invoke-static/range {v3 .. v13}, Landroidx/compose/foundation/text/input/internal/e;->f(Landroidx/compose/ui/platform/h3;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/ui/text/input/u;Landroidx/compose/foundation/content/internal/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/flow/h0;Landroidx/compose/ui/platform/l5;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 102
    move-result-object p1

    .line 103
    if-ne p1, v0, :cond_2

    .line 105
    return-object v0

    .line 106
    :cond_2
    :goto_0
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 108
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 111
    throw p1
.end method

.method public final n(Landroidx/compose/ui/platform/i3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/i3;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6$j$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/j6$j$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/j6$j$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

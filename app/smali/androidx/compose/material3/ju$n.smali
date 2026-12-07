.class final Landroidx/compose/material3/ju$n;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "SearchBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ju;->p(Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V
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
    c = "androidx.compose.material3.SearchBarDefaults$InputField$9$1"
    f = "SearchBar.kt"
    i = {}
    l = {
        0x5a2
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/material3/xv;

.field final synthetic c:Landroidx/compose/foundation/text/input/q;

.field final synthetic d:Lkotlinx/coroutines/r0;

.field final synthetic e:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/material3/xv;Landroidx/compose/foundation/text/input/q;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/xv;",
            "Landroidx/compose/foundation/text/input/q;",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/ju$n;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ju$n;->b:Landroidx/compose/material3/xv;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/ju$n;->c:Landroidx/compose/foundation/text/input/q;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/ju$n;->d:Lkotlinx/coroutines/r0;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/ju$n;->e:Landroidx/compose/runtime/d9;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method

.method public static j(Landroidx/compose/foundation/text/input/q;)Ljava/lang/CharSequence;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->q()Ljava/lang/CharSequence;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/text/input/q;)Ljava/lang/CharSequence;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->q()Ljava/lang/CharSequence;

    .line 4
    move-result-object p0

    .line 5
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
    new-instance v0, Landroidx/compose/material3/ju$n;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/ju$n;->b:Landroidx/compose/material3/xv;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/ju$n;->c:Landroidx/compose/foundation/text/input/q;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/ju$n;->d:Lkotlinx/coroutines/r0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/ju$n;->e:Landroidx/compose/runtime/d9;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/ju$n;-><init>(Landroidx/compose/material3/xv;Landroidx/compose/foundation/text/input/q;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ju$n;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/material3/ju$n;->a:I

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
    iget-object p1, p0, Landroidx/compose/material3/ju$n;->b:Landroidx/compose/material3/xv;

    .line 27
    invoke-static {p1}, Landroidx/compose/material3/nv;->K0(Landroidx/compose/material3/xv;)Z

    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_2

    .line 33
    new-instance v4, Lkotlin/jvm/internal/Ref$IntRef;

    .line 35
    invoke-direct {v4}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 38
    iget-object p1, p0, Landroidx/compose/material3/ju$n;->c:Landroidx/compose/foundation/text/input/q;

    .line 40
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/q;->q()Ljava/lang/CharSequence;

    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 47
    move-result p1

    .line 48
    iput p1, v4, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 50
    iget-object p1, p0, Landroidx/compose/material3/ju$n;->c:Landroidx/compose/foundation/text/input/q;

    .line 52
    new-instance v1, Landroidx/compose/material3/ku;

    .line 54
    invoke-direct {v1, p1}, Landroidx/compose/material3/ku;-><init>(Landroidx/compose/foundation/text/input/q;)V

    .line 57
    invoke-static {v1}, Landroidx/compose/runtime/t8;->z(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;

    .line 60
    move-result-object p1

    .line 61
    new-instance v3, Landroidx/compose/material3/ju$n$a;

    .line 63
    iget-object v5, p0, Landroidx/compose/material3/ju$n;->b:Landroidx/compose/material3/xv;

    .line 65
    iget-object v6, p0, Landroidx/compose/material3/ju$n;->d:Lkotlinx/coroutines/r0;

    .line 67
    iget-object v7, p0, Landroidx/compose/material3/ju$n;->e:Landroidx/compose/runtime/d9;

    .line 69
    const/4 v8, 0x0

    .line 70
    invoke-direct/range {v3 .. v8}, Landroidx/compose/material3/ju$n$a;-><init>(Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/material3/xv;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V

    .line 73
    new-instance v1, Lkotlinx/coroutines/flow/e0$j;

    .line 75
    invoke-direct {v1, p1, v3}, Lkotlinx/coroutines/flow/e0$j;-><init>(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)V

    .line 78
    sget-object p1, Landroidx/compose/material3/ju$n$b;->a:Landroidx/compose/material3/ju$n$b;

    .line 80
    iput v2, p0, Landroidx/compose/material3/ju$n;->a:I

    .line 82
    invoke-virtual {v1, p1, p0}, Lkotlinx/coroutines/flow/e0$j;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v0, :cond_2

    .line 88
    return-object v0

    .line 89
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ju$n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/ju$n;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/ju$n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.class final Landroidx/compose/foundation/text/input/internal/c$a$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "LegacyPlatformTextInputServiceAdapter.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)Ljava/lang/Void;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1"
    f = "LegacyPlatformTextInputServiceAdapter.android.kt"
    i = {}
    l = {
        0x95
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/ui/platform/h3;

.field final synthetic d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/foundation/text/input/internal/i4;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/foundation/text/input/internal/c;

.field final synthetic f:Landroidx/compose/foundation/text/input/internal/d4$a;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/h3;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/c;Landroidx/compose/foundation/text/input/internal/d4$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/h3;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/i4;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/input/internal/c;",
            "Landroidx/compose/foundation/text/input/internal/d4$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/c$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->c:Landroidx/compose/ui/platform/h3;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->d:Lkotlin/jvm/functions/Function1;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->e:Landroidx/compose/foundation/text/input/internal/c;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->f:Landroidx/compose/foundation/text/input/internal/d4$a;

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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/c$a$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->c:Landroidx/compose/ui/platform/h3;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->d:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->e:Landroidx/compose/foundation/text/input/internal/c;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->f:Landroidx/compose/foundation/text/input/internal/d4$a;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/c$a$a;-><init>(Landroidx/compose/ui/platform/h3;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/c;Landroidx/compose/foundation/text/input/internal/d4$a;Lkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Landroidx/compose/foundation/text/input/internal/c$a$a;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/c$a$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->a:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-eq v1, v3, :cond_0

    .line 11
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    throw p1

    .line 19
    :cond_0
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    move-object p1, v0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 29
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->b:Ljava/lang/Object;

    .line 31
    move-object v4, p1

    .line 32
    check-cast v4, Lkotlinx/coroutines/r0;

    .line 34
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/e4;->c()Lkotlin/jvm/functions/Function1;

    .line 37
    move-result-object p1

    .line 38
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->c:Landroidx/compose/ui/platform/h3;

    .line 40
    invoke-interface {v1}, Landroidx/compose/ui/platform/h3;->getView()Landroid/view/View;

    .line 43
    move-result-object v1

    .line 44
    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroidx/compose/foundation/text/input/internal/t3;

    .line 50
    new-instance v1, Landroidx/compose/foundation/text/input/internal/i4;

    .line 52
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->c:Landroidx/compose/ui/platform/h3;

    .line 54
    invoke-interface {v5}, Landroidx/compose/ui/platform/h3;->getView()Landroid/view/View;

    .line 57
    move-result-object v5

    .line 58
    new-instance v6, Landroidx/compose/foundation/text/input/internal/c$a$a$b;

    .line 60
    iget-object v7, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->f:Landroidx/compose/foundation/text/input/internal/d4$a;

    .line 62
    invoke-direct {v6, v7}, Landroidx/compose/foundation/text/input/internal/c$a$a$b;-><init>(Landroidx/compose/foundation/text/input/internal/d4$a;)V

    .line 65
    invoke-direct {v1, v5, v6, p1}, Landroidx/compose/foundation/text/input/internal/i4;-><init>(Landroid/view/View;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/t3;)V

    .line 68
    invoke-static {}, Landroidx/compose/foundation/text/handwriting/m;->a()Z

    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_2

    .line 74
    new-instance v7, Landroidx/compose/foundation/text/input/internal/c$a$a$a;

    .line 76
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->e:Landroidx/compose/foundation/text/input/internal/c;

    .line 78
    invoke-direct {v7, v5, p1, v2}, Landroidx/compose/foundation/text/input/internal/c$a$a$a;-><init>(Landroidx/compose/foundation/text/input/internal/c;Landroidx/compose/foundation/text/input/internal/t3;Lkotlin/coroutines/Continuation;)V

    .line 81
    const/4 v5, 0x0

    .line 82
    const/4 v6, 0x0

    .line 83
    const/4 v8, 0x3

    .line 84
    const/4 v9, 0x0

    .line 85
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 88
    :cond_2
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->d:Lkotlin/jvm/functions/Function1;

    .line 90
    if-eqz p1, :cond_3

    .line 92
    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    :cond_3
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->e:Landroidx/compose/foundation/text/input/internal/c;

    .line 97
    invoke-static {p1, v1}, Landroidx/compose/foundation/text/input/internal/c;->o(Landroidx/compose/foundation/text/input/internal/c;Landroidx/compose/foundation/text/input/internal/i4;)V

    .line 100
    :try_start_1
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->c:Landroidx/compose/ui/platform/h3;

    .line 102
    iput v3, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->a:I

    .line 104
    invoke-interface {p1, v1, p0}, Landroidx/compose/ui/platform/h3;->a(Landroidx/compose/ui/platform/e3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    move-result-object p1

    .line 108
    if-ne p1, v0, :cond_4

    .line 110
    return-object v0

    .line 111
    :cond_4
    :goto_0
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 113
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 116
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 117
    :goto_1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/c$a$a;->e:Landroidx/compose/foundation/text/input/internal/c;

    .line 119
    invoke-static {v0, v2}, Landroidx/compose/foundation/text/input/internal/c;->o(Landroidx/compose/foundation/text/input/internal/c;Landroidx/compose/foundation/text/input/internal/i4;)V

    .line 122
    throw p1
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/c$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/c$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/c$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.class final Landroidx/compose/material3/q7$e;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "DateInput.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/q7;->i(Landroidx/compose/ui/g0;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/material3/s7;Landroidx/compose/material3/internal/t1;Ljava/util/Locale;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V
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
    c = "androidx.compose.material3.DateInputKt$DateInputTextField$5$1"
    f = "DateInput.kt"
    i = {}
    l = {}
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Ljava/lang/Long;

.field final synthetic c:Landroidx/compose/material3/internal/h1;

.field final synthetic d:Landroidx/compose/material3/internal/t1;

.field final synthetic e:Ljava/util/Locale;

.field final synthetic f:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/input/y0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ljava/lang/Long;Landroidx/compose/material3/internal/h1;Landroidx/compose/material3/internal/t1;Ljava/util/Locale;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Landroidx/compose/material3/internal/h1;",
            "Landroidx/compose/material3/internal/t1;",
            "Ljava/util/Locale;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/input/y0;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/q7$e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/q7$e;->b:Ljava/lang/Long;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/q7$e;->c:Landroidx/compose/material3/internal/h1;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/q7$e;->d:Landroidx/compose/material3/internal/t1;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/q7$e;->e:Ljava/util/Locale;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/q7$e;->f:Landroidx/compose/runtime/e5;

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
    new-instance v0, Landroidx/compose/material3/q7$e;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/q7$e;->b:Ljava/lang/Long;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/q7$e;->c:Landroidx/compose/material3/internal/h1;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/q7$e;->d:Landroidx/compose/material3/internal/t1;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/q7$e;->e:Ljava/util/Locale;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/q7$e;->f:Landroidx/compose/runtime/e5;

    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/q7$e;-><init>(Ljava/lang/Long;Landroidx/compose/material3/internal/h1;Landroidx/compose/material3/internal/t1;Ljava/util/Locale;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/q7$e;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v0, p0, Landroidx/compose/material3/q7$e;->a:I

    .line 5
    if-nez v0, :cond_2

    .line 7
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 10
    iget-object p1, p0, Landroidx/compose/material3/q7$e;->b:Ljava/lang/Long;

    .line 12
    if-eqz p1, :cond_1

    .line 14
    iget-object v0, p0, Landroidx/compose/material3/q7$e;->c:Landroidx/compose/material3/internal/h1;

    .line 16
    iget-object v1, p0, Landroidx/compose/material3/q7$e;->d:Landroidx/compose/material3/internal/t1;

    .line 18
    iget-object v2, p0, Landroidx/compose/material3/q7$e;->e:Ljava/util/Locale;

    .line 20
    iget-object v3, p0, Landroidx/compose/material3/q7$e;->f:Landroidx/compose/runtime/e5;

    .line 22
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 25
    move-result-wide v4

    .line 26
    invoke-virtual {v1}, Landroidx/compose/material3/internal/t1;->g()Ljava/lang/String;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, v4, v5, p1, v2}, Landroidx/compose/material3/internal/h1;->a(JLjava/lang/String;Ljava/util/Locale;)Ljava/lang/String;

    .line 33
    move-result-object v7

    .line 34
    new-instance v6, Landroidx/compose/ui/text/input/y0;

    .line 36
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_0

    .line 42
    sget-object p1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 44
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 50
    move-result-wide v0

    .line 51
    :goto_0
    move-wide v8, v0

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 56
    move-result p1

    .line 57
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 60
    move-result v0

    .line 61
    invoke-static {p1, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 64
    move-result-wide v0

    .line 65
    goto :goto_0

    .line 66
    :goto_1
    const/4 v11, 0x4

    .line 67
    const/4 v12, 0x0

    .line 68
    const/4 v10, 0x0

    .line 69
    invoke-direct/range {v6 .. v12}, Landroidx/compose/ui/text/input/y0;-><init>(Ljava/lang/String;JLandroidx/compose/ui/text/t4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 72
    invoke-static {v3, v6}, Landroidx/compose/material3/q7;->q(Landroidx/compose/runtime/e5;Landroidx/compose/ui/text/input/y0;)V

    .line 75
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    return-object p1

    .line 78
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 80
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 82
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/q7$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/q7$e;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/q7$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

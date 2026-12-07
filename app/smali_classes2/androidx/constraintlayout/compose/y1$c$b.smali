.class final Landroidx/constraintlayout/compose/y1$c$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MotionDragHandler.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/y1$c;->d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/input/pointer/n0;",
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
        "Landroidx/compose/ui/input/pointer/n0;",
        "",
        "<anonymous>",
        "(Landroidx/compose/ui/input/pointer/n0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.constraintlayout.compose.MotionDragHandlerKt$motionPointerInput$2$2$1"
    f = "MotionDragHandler.kt"
    i = {}
    l = {
        0x6e
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/constraintlayout/compose/e3;

.field final synthetic d:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/z1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/constraintlayout/compose/e3;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/compose/e3;",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/z1;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/constraintlayout/compose/y1$c$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/y1$c$b;->c:Landroidx/constraintlayout/compose/e3;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/y1$c$b;->d:Lkotlinx/coroutines/channels/p;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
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
    new-instance v0, Landroidx/constraintlayout/compose/y1$c$b;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$c$b;->c:Landroidx/constraintlayout/compose/e3;

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/compose/y1$c$b;->d:Lkotlinx/coroutines/channels/p;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/constraintlayout/compose/y1$c$b;-><init>(Landroidx/constraintlayout/compose/e3;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/constraintlayout/compose/y1$c$b;->b:Ljava/lang/Object;

    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/input/pointer/n0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/y1$c$b;->j(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/constraintlayout/compose/y1$c$b;->a:I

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
    iget-object p1, p0, Landroidx/constraintlayout/compose/y1$c$b;->b:Ljava/lang/Object;

    .line 27
    move-object v3, p1

    .line 28
    check-cast v3, Landroidx/compose/ui/input/pointer/n0;

    .line 30
    new-instance p1, Lt0/h;

    .line 32
    invoke-direct {p1}, Lt0/h;-><init>()V

    .line 35
    new-instance v4, Landroidx/constraintlayout/compose/y1$c$b$a;

    .line 37
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$c$b;->c:Landroidx/constraintlayout/compose/e3;

    .line 39
    invoke-direct {v4, v1}, Landroidx/constraintlayout/compose/y1$c$b$a;-><init>(Landroidx/constraintlayout/compose/e3;)V

    .line 42
    new-instance v5, Landroidx/constraintlayout/compose/y1$c$b$b;

    .line 44
    invoke-direct {v5, p1}, Landroidx/constraintlayout/compose/y1$c$b$b;-><init>(Lt0/h;)V

    .line 47
    new-instance v6, Landroidx/constraintlayout/compose/y1$c$b$c;

    .line 49
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$c$b;->d:Lkotlinx/coroutines/channels/p;

    .line 51
    invoke-direct {v6, v1, p1}, Landroidx/constraintlayout/compose/y1$c$b$c;-><init>(Lkotlinx/coroutines/channels/p;Lt0/h;)V

    .line 54
    new-instance v7, Landroidx/constraintlayout/compose/y1$c$b$d;

    .line 56
    invoke-direct {v7, v1, p1}, Landroidx/constraintlayout/compose/y1$c$b$d;-><init>(Lkotlinx/coroutines/channels/p;Lt0/h;)V

    .line 59
    new-instance v8, Landroidx/constraintlayout/compose/y1$c$b$e;

    .line 61
    invoke-direct {v8, p1, v1}, Landroidx/constraintlayout/compose/y1$c$b$e;-><init>(Lt0/h;Lkotlinx/coroutines/channels/p;)V

    .line 64
    iput v2, p0, Landroidx/constraintlayout/compose/y1$c$b;->a:I

    .line 66
    move-object v9, p0

    .line 67
    invoke-static/range {v3 .. v9}, Landroidx/constraintlayout/compose/y1;->a(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v0, :cond_2

    .line 73
    return-object v0

    .line 74
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    return-object p1
.end method

.method public final j(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/y1$c$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/constraintlayout/compose/y1$c$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/compose/y1$c$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.class final Landroidx/compose/material/rm$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Switch.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/rm;->i(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/gm;Landroidx/compose/runtime/h0;II)V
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
    c = "androidx.compose.material.SwitchKt$Switch$1$1"
    f = "Switch.kt"
    i = {}
    l = {
        0x81
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/material/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/material/z<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/material/z;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/z<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;>;",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material/rm$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/rm$a;->b:Landroidx/compose/material/z;

    .line 3
    iput-object p2, p0, Landroidx/compose/material/rm$a;->c:Landroidx/compose/runtime/d9;

    .line 5
    iput-object p3, p0, Landroidx/compose/material/rm$a;->d:Landroidx/compose/runtime/d9;

    .line 7
    iput-object p4, p0, Landroidx/compose/material/rm$a;->e:Landroidx/compose/runtime/e5;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method

.method public static synthetic j(Landroidx/compose/material/z;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/rm$a;->n(Landroidx/compose/material/z;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final n(Landroidx/compose/material/z;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/z;->y()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p0

    .line 11
    return p0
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
    new-instance v0, Landroidx/compose/material/rm$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/rm$a;->b:Landroidx/compose/material/z;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/rm$a;->c:Landroidx/compose/runtime/d9;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/rm$a;->d:Landroidx/compose/runtime/d9;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/rm$a;->e:Landroidx/compose/runtime/e5;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/rm$a;-><init>(Landroidx/compose/material/z;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/rm$a;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/material/rm$a;->a:I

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
    iget-object p1, p0, Landroidx/compose/material/rm$a;->b:Landroidx/compose/material/z;

    .line 27
    new-instance v1, Landroidx/compose/material/qm;

    .line 29
    invoke-direct {v1, p1}, Landroidx/compose/material/qm;-><init>(Landroidx/compose/material/z;)V

    .line 32
    invoke-static {v1}, Landroidx/compose/runtime/t8;->z(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;

    .line 35
    move-result-object p1

    .line 36
    new-instance v1, Landroidx/compose/material/rm$a$a;

    .line 38
    iget-object v3, p0, Landroidx/compose/material/rm$a;->c:Landroidx/compose/runtime/d9;

    .line 40
    iget-object v4, p0, Landroidx/compose/material/rm$a;->d:Landroidx/compose/runtime/d9;

    .line 42
    iget-object v5, p0, Landroidx/compose/material/rm$a;->e:Landroidx/compose/runtime/e5;

    .line 44
    const/4 v6, 0x0

    .line 45
    invoke-direct {v1, v3, v4, v5, v6}, Landroidx/compose/material/rm$a$a;-><init>(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 48
    iput v2, p0, Landroidx/compose/material/rm$a;->a:I

    .line 50
    invoke-static {p1, v1, p0}, Lkotlinx/coroutines/flow/k;->A(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    move-result-object p1

    .line 54
    if-ne p1, v0, :cond_2

    .line 56
    return-object v0

    .line 57
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/rm$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material/rm$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material/rm$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

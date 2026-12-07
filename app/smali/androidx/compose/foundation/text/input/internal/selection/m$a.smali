.class final Landroidx/compose/foundation/text/input/internal/selection/m$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AndroidTextFieldMagnifier.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/selection/m;->Dc()V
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
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1"
    f = "AndroidTextFieldMagnifier.android.kt"
    i = {}
    l = {
        0x90
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/selection/m;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/selection/m;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/selection/m;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/selection/m$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/m$a;->c:Landroidx/compose/foundation/text/input/internal/selection/m;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/text/input/internal/selection/m;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/selection/m$a;->n(Landroidx/compose/foundation/text/input/internal/selection/m;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/text/input/internal/selection/m;)Lo0/g;
    .locals 5

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/selection/m;->zc(Landroidx/compose/foundation/text/input/internal/selection/m;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/selection/m;->wc(Landroidx/compose/foundation/text/input/internal/selection/m;)Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->l0()Landroidx/compose/foundation/text/input/internal/selection/a0$a;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Landroidx/compose/foundation/text/input/internal/selection/a0$a;->Touch:Landroidx/compose/foundation/text/input/internal/selection/a0$a;

    .line 17
    if-eq v0, v1, :cond_0

    .line 19
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Lo0/g;->b()J

    .line 27
    move-result-wide v0

    .line 28
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/selection/m;->xc(Landroidx/compose/foundation/text/input/internal/selection/m;)Landroidx/compose/foundation/text/input/internal/n7;

    .line 36
    move-result-object v0

    .line 37
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/selection/m;->wc(Landroidx/compose/foundation/text/input/internal/selection/m;)Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 40
    move-result-object v1

    .line 41
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/selection/m;->yc(Landroidx/compose/foundation/text/input/internal/selection/m;)Landroidx/compose/foundation/text/input/internal/d7;

    .line 44
    move-result-object v2

    .line 45
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/selection/m;->vc(Landroidx/compose/foundation/text/input/internal/selection/m;)J

    .line 48
    move-result-wide v3

    .line 49
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/compose/foundation/text/input/internal/selection/h;->a(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;J)J

    .line 52
    move-result-wide v0

    .line 53
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/m$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/m$a;->c:Landroidx/compose/foundation/text/input/internal/selection/m;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/foundation/text/input/internal/selection/m$a;-><init>(Landroidx/compose/foundation/text/input/internal/selection/m;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/compose/foundation/text/input/internal/selection/m$a;->b:Ljava/lang/Object;

    .line 10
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/m$a;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/selection/m$a;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/m$a;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 29
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/m$a;->c:Landroidx/compose/foundation/text/input/internal/selection/m;

    .line 31
    new-instance v3, Landroidx/compose/foundation/text/input/internal/selection/l;

    .line 33
    invoke-direct {v3, v1}, Landroidx/compose/foundation/text/input/internal/selection/l;-><init>(Landroidx/compose/foundation/text/input/internal/selection/m;)V

    .line 36
    invoke-static {v3}, Landroidx/compose/runtime/t8;->z(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;

    .line 39
    move-result-object v1

    .line 40
    new-instance v3, Landroidx/compose/foundation/text/input/internal/selection/m$a$a;

    .line 42
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/selection/m$a;->c:Landroidx/compose/foundation/text/input/internal/selection/m;

    .line 44
    invoke-direct {v3, v4, p1}, Landroidx/compose/foundation/text/input/internal/selection/m$a$a;-><init>(Landroidx/compose/foundation/text/input/internal/selection/m;Lkotlinx/coroutines/r0;)V

    .line 47
    iput v2, p0, Landroidx/compose/foundation/text/input/internal/selection/m$a;->a:I

    .line 49
    check-cast v1, Lkotlinx/coroutines/flow/a;

    .line 51
    invoke-virtual {v1, v3, p0}, Lkotlinx/coroutines/flow/a;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_2

    .line 57
    return-object v0

    .line 58
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/m$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/selection/m$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/m$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

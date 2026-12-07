.class final Landroidx/compose/foundation/text/input/internal/e$c$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AndroidTextInputSession.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/e$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1"
    f = "AndroidTextInputSession.android.kt"
    i = {}
    l = {
        0x59
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/input/internal/n7;

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/u;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/u;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/foundation/text/input/internal/u;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/e$c$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/e$c$a;->b:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/e$c$a;->c:Landroidx/compose/foundation/text/input/internal/u;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/text/input/internal/u;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/e$c$a;->n(Landroidx/compose/foundation/text/input/internal/u;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 4
    return-void
.end method

.method private static final n(Landroidx/compose/foundation/text/input/internal/u;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->d()Landroidx/compose/ui/text/t4;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 12
    move-result-wide v2

    .line 13
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->d()Landroidx/compose/ui/text/t4;

    .line 16
    move-result-object p2

    .line 17
    if-eqz p3, :cond_0

    .line 19
    invoke-interface {p0}, Landroidx/compose/foundation/text/input/internal/u;->b()V

    .line 22
    return-void

    .line 23
    :cond_0
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 26
    move-result p3

    .line 27
    if-eqz p3, :cond_2

    .line 29
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void

    .line 37
    :cond_2
    :goto_0
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 40
    move-result p1

    .line 41
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 44
    move-result p3

    .line 45
    const/4 v0, -0x1

    .line 46
    if-eqz p2, :cond_3

    .line 48
    invoke-virtual {p2}, Landroidx/compose/ui/text/t4;->r()J

    .line 51
    move-result-wide v1

    .line 52
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 55
    move-result v1

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    move v1, v0

    .line 58
    :goto_1
    if-eqz p2, :cond_4

    .line 60
    invoke-virtual {p2}, Landroidx/compose/ui/text/t4;->r()J

    .line 63
    move-result-wide v2

    .line 64
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 67
    move-result v0

    .line 68
    :cond_4
    invoke-interface {p0, p1, p3, v1, v0}, Landroidx/compose/foundation/text/input/internal/u;->a(IIII)V

    .line 71
    return-void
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
    new-instance p1, Landroidx/compose/foundation/text/input/internal/e$c$a;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$a;->b:Landroidx/compose/foundation/text/input/internal/n7;

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e$c$a;->c:Landroidx/compose/foundation/text/input/internal/u;

    .line 7
    invoke-direct {p1, v0, v1, p2}, Landroidx/compose/foundation/text/input/internal/e$c$a;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/u;Lkotlin/coroutines/Continuation;)V

    .line 10
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/e$c$a;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/e$c$a;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/e$c$a;->b:Landroidx/compose/foundation/text/input/internal/n7;

    .line 27
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e$c$a;->c:Landroidx/compose/foundation/text/input/internal/u;

    .line 29
    new-instance v3, Landroidx/compose/foundation/text/input/internal/g;

    .line 31
    invoke-direct {v3, v1}, Landroidx/compose/foundation/text/input/internal/g;-><init>(Landroidx/compose/foundation/text/input/internal/u;)V

    .line 34
    iput v2, p0, Landroidx/compose/foundation/text/input/internal/e$c$a;->a:I

    .line 36
    invoke-virtual {p1, v3, p0}, Landroidx/compose/foundation/text/input/internal/n7;->m(Landroidx/compose/foundation/text/input/q$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 39
    move-result-object p1

    .line 40
    if-ne p1, v0, :cond_2

    .line 42
    return-object v0

    .line 43
    :cond_2
    :goto_0
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 45
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 48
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/e$c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/e$c$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/e$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

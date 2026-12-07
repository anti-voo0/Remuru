.class final Landroidx/compose/foundation/layout/kb$e$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "WindowInsetsConnection.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/layout/kb$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1"
    f = "WindowInsetsConnection.android.kt"
    i = {}
    l = {
        0x163
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:I

.field final synthetic c:I

.field final synthetic d:F

.field final synthetic e:Landroid/view/WindowInsetsAnimationController;

.field final synthetic f:Z

.field final synthetic g:Landroidx/compose/foundation/layout/kb;


# direct methods
.method constructor <init>(IIFLandroid/view/WindowInsetsAnimationController;ZLandroidx/compose/foundation/layout/kb;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIF",
            "Landroid/view/WindowInsetsAnimationController;",
            "Z",
            "Landroidx/compose/foundation/layout/kb;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/layout/kb$e$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/kb$e$a;->b:I

    .line 3
    iput p2, p0, Landroidx/compose/foundation/layout/kb$e$a;->c:I

    .line 5
    iput p3, p0, Landroidx/compose/foundation/layout/kb$e$a;->d:F

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/layout/kb$e$a;->e:Landroid/view/WindowInsetsAnimationController;

    .line 9
    iput-boolean p5, p0, Landroidx/compose/foundation/layout/kb$e$a;->f:Z

    .line 11
    iput-object p6, p0, Landroidx/compose/foundation/layout/kb$e$a;->g:Landroidx/compose/foundation/layout/kb;

    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/layout/kb;Landroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/kb$e$a;->n(Landroidx/compose/foundation/layout/kb;Landroidx/compose/animation/core/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/layout/kb;Landroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Number;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p1

    .line 11
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/kb;->b(Landroidx/compose/foundation/layout/kb;F)V

    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Landroidx/compose/foundation/layout/kb$e$a;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/kb$e$a;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/kb$e$a;->c:I

    .line 7
    iget v3, p0, Landroidx/compose/foundation/layout/kb$e$a;->d:F

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/layout/kb$e$a;->e:Landroid/view/WindowInsetsAnimationController;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/foundation/layout/kb$e$a;->f:Z

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/layout/kb$e$a;->g:Landroidx/compose/foundation/layout/kb;

    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/layout/kb$e$a;-><init>(IIFLandroid/view/WindowInsetsAnimationController;ZLandroidx/compose/foundation/layout/kb;Lkotlin/coroutines/Continuation;)V

    .line 19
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/kb$e$a;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/layout/kb$e$a;->a:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-ne v1, v3, :cond_0

    .line 11
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 14
    move-object v10, p0

    .line 15
    goto :goto_0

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
    iget p1, p0, Landroidx/compose/foundation/layout/kb$e$a;->b:I

    .line 29
    int-to-float p1, p1

    .line 30
    const/4 v1, 0x0

    .line 31
    const/4 v4, 0x2

    .line 32
    invoke-static {p1, v1, v4, v2}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 35
    move-result-object v5

    .line 36
    iget p1, p0, Landroidx/compose/foundation/layout/kb$e$a;->c:I

    .line 38
    int-to-float p1, p1

    .line 39
    new-instance v6, Ljava/lang/Float;

    .line 41
    invoke-direct {v6, p1}, Ljava/lang/Float;-><init>(F)V

    .line 44
    iget p1, p0, Landroidx/compose/foundation/layout/kb$e$a;->d:F

    .line 46
    new-instance v8, Ljava/lang/Float;

    .line 48
    invoke-direct {v8, p1}, Ljava/lang/Float;-><init>(F)V

    .line 51
    iget-object p1, p0, Landroidx/compose/foundation/layout/kb$e$a;->g:Landroidx/compose/foundation/layout/kb;

    .line 53
    new-instance v9, Landroidx/compose/foundation/layout/mb;

    .line 55
    invoke-direct {v9, p1}, Landroidx/compose/foundation/layout/mb;-><init>(Landroidx/compose/foundation/layout/kb;)V

    .line 58
    iput v3, p0, Landroidx/compose/foundation/layout/kb$e$a;->a:I

    .line 60
    const/4 v7, 0x0

    .line 61
    const/4 v11, 0x2

    .line 62
    const/4 v12, 0x0

    .line 63
    move-object v10, p0

    .line 64
    invoke-static/range {v5 .. v12}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v0, :cond_2

    .line 70
    return-object v0

    .line 71
    :cond_2
    :goto_0
    iget-object p1, v10, Landroidx/compose/foundation/layout/kb$e$a;->e:Landroid/view/WindowInsetsAnimationController;

    .line 73
    iget-boolean v0, v10, Landroidx/compose/foundation/layout/kb$e$a;->f:Z

    .line 75
    invoke-static {p1, v0}, Landroidx/compose/foundation/layout/hb;->a(Landroid/view/WindowInsetsAnimationController;Z)V

    .line 78
    iget-object p1, v10, Landroidx/compose/foundation/layout/kb$e$a;->g:Landroidx/compose/foundation/layout/kb;

    .line 80
    invoke-static {p1, v2}, Landroidx/compose/foundation/layout/kb;->g(Landroidx/compose/foundation/layout/kb;Landroid/view/WindowInsetsAnimationController;)V

    .line 83
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/kb$e$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/layout/kb$e$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/layout/kb$e$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.class final Landroidx/compose/foundation/layout/kb$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "WindowInsetsConnection.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/layout/kb;->m(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2"
    f = "WindowInsetsConnection.android.kt"
    i = {}
    l = {
        0x159
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/layout/kb;

.field final synthetic d:I

.field final synthetic e:F

.field final synthetic f:Landroidx/compose/foundation/layout/aa;

.field final synthetic g:I

.field final synthetic h:I

.field final synthetic i:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic j:Landroid/view/WindowInsetsAnimationController;

.field final synthetic k:Z


# direct methods
.method constructor <init>(Landroidx/compose/foundation/layout/kb;IFLandroidx/compose/foundation/layout/aa;IILkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/kb;",
            "IF",
            "Landroidx/compose/foundation/layout/aa;",
            "II",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Landroid/view/WindowInsetsAnimationController;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/layout/kb$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/kb$d;->c:Landroidx/compose/foundation/layout/kb;

    .line 3
    iput p2, p0, Landroidx/compose/foundation/layout/kb$d;->d:I

    .line 5
    iput p3, p0, Landroidx/compose/foundation/layout/kb$d;->e:F

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/layout/kb$d;->f:Landroidx/compose/foundation/layout/aa;

    .line 9
    iput p5, p0, Landroidx/compose/foundation/layout/kb$d;->g:I

    .line 11
    iput p6, p0, Landroidx/compose/foundation/layout/kb$d;->h:I

    .line 13
    iput-object p7, p0, Landroidx/compose/foundation/layout/kb$d;->i:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 15
    iput-object p8, p0, Landroidx/compose/foundation/layout/kb$d;->j:Landroid/view/WindowInsetsAnimationController;

    .line 17
    iput-boolean p9, p0, Landroidx/compose/foundation/layout/kb$d;->k:Z

    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1, p10}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 23
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 11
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
    new-instance v0, Landroidx/compose/foundation/layout/kb$d;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/kb$d;->c:Landroidx/compose/foundation/layout/kb;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/kb$d;->d:I

    .line 7
    iget v3, p0, Landroidx/compose/foundation/layout/kb$d;->e:F

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/layout/kb$d;->f:Landroidx/compose/foundation/layout/aa;

    .line 11
    iget v5, p0, Landroidx/compose/foundation/layout/kb$d;->g:I

    .line 13
    iget v6, p0, Landroidx/compose/foundation/layout/kb$d;->h:I

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/layout/kb$d;->i:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 17
    iget-object v8, p0, Landroidx/compose/foundation/layout/kb$d;->j:Landroid/view/WindowInsetsAnimationController;

    .line 19
    iget-boolean v9, p0, Landroidx/compose/foundation/layout/kb$d;->k:Z

    .line 21
    move-object v10, p2

    .line 22
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/layout/kb$d;-><init>(Landroidx/compose/foundation/layout/kb;IFLandroidx/compose/foundation/layout/aa;IILkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;ZLkotlin/coroutines/Continuation;)V

    .line 25
    iput-object p1, v0, Landroidx/compose/foundation/layout/kb$d;->b:Ljava/lang/Object;

    .line 27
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/kb$d;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v2, v0, Landroidx/compose/foundation/layout/kb$d;->a:I

    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v2, :cond_1

    .line 10
    if-ne v2, v3, :cond_0

    .line 12
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 18
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    throw v1

    .line 24
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 27
    iget-object v2, v0, Landroidx/compose/foundation/layout/kb$d;->b:Ljava/lang/Object;

    .line 29
    move-object v4, v2

    .line 30
    check-cast v4, Lkotlinx/coroutines/r0;

    .line 32
    iget-object v11, v0, Landroidx/compose/foundation/layout/kb$d;->c:Landroidx/compose/foundation/layout/kb;

    .line 34
    new-instance v5, Landroidx/compose/foundation/layout/kb$d$a;

    .line 36
    iget v6, v0, Landroidx/compose/foundation/layout/kb$d;->d:I

    .line 38
    iget v7, v0, Landroidx/compose/foundation/layout/kb$d;->e:F

    .line 40
    iget-object v8, v0, Landroidx/compose/foundation/layout/kb$d;->f:Landroidx/compose/foundation/layout/aa;

    .line 42
    iget v9, v0, Landroidx/compose/foundation/layout/kb$d;->g:I

    .line 44
    iget v10, v0, Landroidx/compose/foundation/layout/kb$d;->h:I

    .line 46
    iget-object v12, v0, Landroidx/compose/foundation/layout/kb$d;->i:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 48
    iget-object v13, v0, Landroidx/compose/foundation/layout/kb$d;->j:Landroid/view/WindowInsetsAnimationController;

    .line 50
    iget-boolean v14, v0, Landroidx/compose/foundation/layout/kb$d;->k:Z

    .line 52
    const/4 v15, 0x0

    .line 53
    invoke-direct/range {v5 .. v15}, Landroidx/compose/foundation/layout/kb$d$a;-><init>(IFLandroidx/compose/foundation/layout/aa;IILandroidx/compose/foundation/layout/kb;Lkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;ZLkotlin/coroutines/Continuation;)V

    .line 56
    const/4 v8, 0x3

    .line 57
    const/4 v9, 0x0

    .line 58
    move-object v7, v5

    .line 59
    const/4 v5, 0x0

    .line 60
    const/4 v6, 0x0

    .line 61
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 64
    move-result-object v2

    .line 65
    invoke-static {v11, v2}, Landroidx/compose/foundation/layout/kb;->h(Landroidx/compose/foundation/layout/kb;Lkotlinx/coroutines/m2;)V

    .line 68
    iget-object v2, v0, Landroidx/compose/foundation/layout/kb$d;->c:Landroidx/compose/foundation/layout/kb;

    .line 70
    invoke-static {v2}, Landroidx/compose/foundation/layout/kb;->e(Landroidx/compose/foundation/layout/kb;)Lkotlinx/coroutines/m2;

    .line 73
    move-result-object v2

    .line 74
    if-eqz v2, :cond_2

    .line 76
    iput v3, v0, Landroidx/compose/foundation/layout/kb$d;->a:I

    .line 78
    invoke-interface {v2, v0}, Lkotlinx/coroutines/m2;->o0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 81
    move-result-object v2

    .line 82
    if-ne v2, v1, :cond_2

    .line 84
    return-object v1

    .line 85
    :cond_2
    :goto_0
    iget-object v1, v0, Landroidx/compose/foundation/layout/kb$d;->c:Landroidx/compose/foundation/layout/kb;

    .line 87
    const/4 v2, 0x0

    .line 88
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/kb;->h(Landroidx/compose/foundation/layout/kb;Lkotlinx/coroutines/m2;)V

    .line 91
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    return-object v1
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/kb$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/layout/kb$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/layout/kb$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

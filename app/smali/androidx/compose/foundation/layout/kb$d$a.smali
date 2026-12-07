.class final Landroidx/compose/foundation/layout/kb$d$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "WindowInsetsConnection.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/layout/kb$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1"
    f = "WindowInsetsConnection.android.kt"
    i = {}
    l = {
        0x149
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:I

.field final synthetic c:F

.field final synthetic d:Landroidx/compose/foundation/layout/aa;

.field final synthetic e:I

.field final synthetic f:I

.field final synthetic g:Landroidx/compose/foundation/layout/kb;

.field final synthetic h:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic i:Landroid/view/WindowInsetsAnimationController;

.field final synthetic j:Z


# direct methods
.method constructor <init>(IFLandroidx/compose/foundation/layout/aa;IILandroidx/compose/foundation/layout/kb;Lkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IF",
            "Landroidx/compose/foundation/layout/aa;",
            "II",
            "Landroidx/compose/foundation/layout/kb;",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Landroid/view/WindowInsetsAnimationController;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/layout/kb$d$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/kb$d$a;->b:I

    .line 3
    iput p2, p0, Landroidx/compose/foundation/layout/kb$d$a;->c:F

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/layout/kb$d$a;->d:Landroidx/compose/foundation/layout/aa;

    .line 7
    iput p4, p0, Landroidx/compose/foundation/layout/kb$d$a;->e:I

    .line 9
    iput p5, p0, Landroidx/compose/foundation/layout/kb$d$a;->f:I

    .line 11
    iput-object p6, p0, Landroidx/compose/foundation/layout/kb$d$a;->g:Landroidx/compose/foundation/layout/kb;

    .line 13
    iput-object p7, p0, Landroidx/compose/foundation/layout/kb$d$a;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 15
    iput-object p8, p0, Landroidx/compose/foundation/layout/kb$d$a;->i:Landroid/view/WindowInsetsAnimationController;

    .line 17
    iput-boolean p9, p0, Landroidx/compose/foundation/layout/kb$d$a;->j:Z

    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1, p10}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 23
    return-void
.end method

.method public static synthetic j(IILandroidx/compose/foundation/layout/kb;Lkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;ZFF)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/foundation/layout/kb$d$a;->n(IILandroidx/compose/foundation/layout/kb;Lkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;ZFF)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(IILandroidx/compose/foundation/layout/kb;Lkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;ZFF)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    int-to-float p0, p0

    .line 2
    int-to-float p1, p1

    .line 3
    cmpg-float p1, p6, p1

    .line 5
    if-gtz p1, :cond_0

    .line 7
    cmpg-float p0, p0, p6

    .line 9
    if-gtz p0, :cond_0

    .line 11
    invoke-static {p2, p6}, Landroidx/compose/foundation/layout/kb;->b(Landroidx/compose/foundation/layout/kb;F)V

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iput p7, p3, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 17
    invoke-static {p4, p5}, Landroidx/compose/foundation/layout/hb;->a(Landroid/view/WindowInsetsAnimationController;Z)V

    .line 20
    const/4 p0, 0x0

    .line 21
    invoke-static {p2, p0}, Landroidx/compose/foundation/layout/kb;->g(Landroidx/compose/foundation/layout/kb;Landroid/view/WindowInsetsAnimationController;)V

    .line 24
    invoke-static {p2}, Landroidx/compose/foundation/layout/kb;->e(Landroidx/compose/foundation/layout/kb;)Lkotlinx/coroutines/m2;

    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_1

    .line 30
    new-instance p1, Landroidx/compose/foundation/layout/ra;

    .line 32
    invoke-direct {p1}, Landroidx/compose/foundation/layout/ra;-><init>()V

    .line 35
    invoke-interface {p0, p1}, Lkotlinx/coroutines/m2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 38
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object p0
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
    new-instance v0, Landroidx/compose/foundation/layout/kb$d$a;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/kb$d$a;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/kb$d$a;->c:F

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/layout/kb$d$a;->d:Landroidx/compose/foundation/layout/aa;

    .line 9
    iget v4, p0, Landroidx/compose/foundation/layout/kb$d$a;->e:I

    .line 11
    iget v5, p0, Landroidx/compose/foundation/layout/kb$d$a;->f:I

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/layout/kb$d$a;->g:Landroidx/compose/foundation/layout/kb;

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/layout/kb$d$a;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 17
    iget-object v8, p0, Landroidx/compose/foundation/layout/kb$d$a;->i:Landroid/view/WindowInsetsAnimationController;

    .line 19
    iget-boolean v9, p0, Landroidx/compose/foundation/layout/kb$d$a;->j:Z

    .line 21
    move-object v10, p2

    .line 22
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/layout/kb$d$a;-><init>(IFLandroidx/compose/foundation/layout/aa;IILandroidx/compose/foundation/layout/kb;Lkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;ZLkotlin/coroutines/Continuation;)V

    .line 25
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/kb$d$a;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/kb$d$a;->a:I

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
    iget p1, p0, Landroidx/compose/foundation/layout/kb$d$a;->b:I

    .line 27
    int-to-float p1, p1

    .line 28
    iget v1, p0, Landroidx/compose/foundation/layout/kb$d$a;->c:F

    .line 30
    iget-object v3, p0, Landroidx/compose/foundation/layout/kb$d$a;->d:Landroidx/compose/foundation/layout/aa;

    .line 32
    iget v5, p0, Landroidx/compose/foundation/layout/kb$d$a;->e:I

    .line 34
    iget v6, p0, Landroidx/compose/foundation/layout/kb$d$a;->f:I

    .line 36
    iget-object v7, p0, Landroidx/compose/foundation/layout/kb$d$a;->g:Landroidx/compose/foundation/layout/kb;

    .line 38
    iget-object v8, p0, Landroidx/compose/foundation/layout/kb$d$a;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 40
    iget-object v9, p0, Landroidx/compose/foundation/layout/kb$d$a;->i:Landroid/view/WindowInsetsAnimationController;

    .line 42
    iget-boolean v10, p0, Landroidx/compose/foundation/layout/kb$d$a;->j:Z

    .line 44
    new-instance v4, Landroidx/compose/foundation/layout/lb;

    .line 46
    invoke-direct/range {v4 .. v10}, Landroidx/compose/foundation/layout/lb;-><init>(IILandroidx/compose/foundation/layout/kb;Lkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;Z)V

    .line 49
    iput v2, p0, Landroidx/compose/foundation/layout/kb$d$a;->a:I

    .line 51
    invoke-static {p1, v1, v3, v4, p0}, Landroidx/compose/animation/core/h3;->x(FFLandroidx/compose/animation/core/b1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/kb$d$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/layout/kb$d$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/layout/kb$d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

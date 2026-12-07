.class final Landroidx/compose/material3/internal/s$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnchoredDraggable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/internal/s;->f(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function4<",
        "Landroidx/compose/material3/internal/q;",
        "Landroidx/compose/material3/internal/z1<",
        "TT;>;TT;",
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
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"
    }
    d2 = {
        "T",
        "Landroidx/compose/material3/internal/q;",
        "Landroidx/compose/material3/internal/z1;",
        "anchors",
        "latestTarget",
        "",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2"
    f = "AnchoredDraggable.kt"
    i = {}
    l = {
        0x2aa
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field synthetic c:Ljava/lang/Object;

.field synthetic d:Ljava/lang/Object;

.field final synthetic e:Landroidx/compose/material3/internal/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/material3/internal/a0<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic f:F


# direct methods
.method constructor <init>(Landroidx/compose/material3/internal/a0;FLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/internal/a0<",
            "TT;>;F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/internal/s$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/s$b;->e:Landroidx/compose/material3/internal/a0;

    .line 3
    iput p2, p0, Landroidx/compose/material3/internal/s$b;->f:F

    .line 5
    const/4 p1, 0x4

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method

.method public static synthetic j(Landroidx/compose/material3/internal/q;Lkotlin/jvm/internal/Ref$FloatRef;FF)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/internal/s$b;->n(Landroidx/compose/material3/internal/q;Lkotlin/jvm/internal/Ref$FloatRef;FF)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/material3/internal/q;Lkotlin/jvm/internal/Ref$FloatRef;FF)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p2, p3}, Landroidx/compose/material3/internal/q;->a(FF)V

    .line 4
    iput p2, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p0
.end method


# virtual methods
.method public bridge synthetic H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/material3/internal/q;

    .line 3
    check-cast p2, Landroidx/compose/material3/internal/z1;

    .line 5
    check-cast p4, Lkotlin/coroutines/Continuation;

    .line 7
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/material3/internal/s$b;->l(Landroidx/compose/material3/internal/q;Landroidx/compose/material3/internal/z1;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material3/internal/s$b;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto :goto_2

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
    iget-object p1, p0, Landroidx/compose/material3/internal/s$b;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Landroidx/compose/material3/internal/q;

    .line 29
    iget-object v1, p0, Landroidx/compose/material3/internal/s$b;->c:Ljava/lang/Object;

    .line 31
    check-cast v1, Landroidx/compose/material3/internal/z1;

    .line 33
    iget-object v3, p0, Landroidx/compose/material3/internal/s$b;->d:Ljava/lang/Object;

    .line 35
    invoke-interface {v1, v3}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 38
    move-result v5

    .line 39
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_3

    .line 45
    new-instance v1, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 47
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 50
    iget-object v3, p0, Landroidx/compose/material3/internal/s$b;->e:Landroidx/compose/material3/internal/a0;

    .line 52
    invoke-virtual {v3}, Landroidx/compose/material3/internal/a0;->C()F

    .line 55
    move-result v3

    .line 56
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_2

    .line 62
    const/4 v3, 0x0

    .line 63
    :goto_0
    move v4, v3

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    iget-object v3, p0, Landroidx/compose/material3/internal/s$b;->e:Landroidx/compose/material3/internal/a0;

    .line 67
    invoke-virtual {v3}, Landroidx/compose/material3/internal/a0;->C()F

    .line 70
    move-result v3

    .line 71
    goto :goto_0

    .line 72
    :goto_1
    iput v4, v1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 74
    iget v6, p0, Landroidx/compose/material3/internal/s$b;->f:F

    .line 76
    iget-object v3, p0, Landroidx/compose/material3/internal/s$b;->e:Landroidx/compose/material3/internal/a0;

    .line 78
    invoke-virtual {v3}, Landroidx/compose/material3/internal/a0;->v()Lkotlin/jvm/functions/Function0;

    .line 81
    move-result-object v3

    .line 82
    invoke-interface {v3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 85
    move-result-object v3

    .line 86
    move-object v7, v3

    .line 87
    check-cast v7, Landroidx/compose/animation/core/n;

    .line 89
    new-instance v8, Landroidx/compose/material3/internal/t;

    .line 91
    invoke-direct {v8, p1, v1}, Landroidx/compose/material3/internal/t;-><init>(Landroidx/compose/material3/internal/q;Lkotlin/jvm/internal/Ref$FloatRef;)V

    .line 94
    const/4 p1, 0x0

    .line 95
    iput-object p1, p0, Landroidx/compose/material3/internal/s$b;->b:Ljava/lang/Object;

    .line 97
    iput-object p1, p0, Landroidx/compose/material3/internal/s$b;->c:Ljava/lang/Object;

    .line 99
    iput v2, p0, Landroidx/compose/material3/internal/s$b;->a:I

    .line 101
    move-object v9, p0

    .line 102
    invoke-static/range {v4 .. v9}, Landroidx/compose/animation/core/h3;->l(FFFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 105
    move-result-object p1

    .line 106
    if-ne p1, v0, :cond_3

    .line 108
    return-object v0

    .line 109
    :cond_3
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    return-object p1
.end method

.method public final l(Landroidx/compose/material3/internal/q;Landroidx/compose/material3/internal/z1;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/internal/q;",
            "Landroidx/compose/material3/internal/z1<",
            "TT;>;TT;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/internal/s$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/s$b;->e:Landroidx/compose/material3/internal/a0;

    .line 5
    iget v2, p0, Landroidx/compose/material3/internal/s$b;->f:F

    .line 7
    invoke-direct {v0, v1, v2, p4}, Landroidx/compose/material3/internal/s$b;-><init>(Landroidx/compose/material3/internal/a0;FLkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/material3/internal/s$b;->b:Ljava/lang/Object;

    .line 12
    iput-object p2, v0, Landroidx/compose/material3/internal/s$b;->c:Ljava/lang/Object;

    .line 14
    iput-object p3, v0, Landroidx/compose/material3/internal/s$b;->d:Ljava/lang/Object;

    .line 16
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    invoke-virtual {v0, p1}, Landroidx/compose/material3/internal/s$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

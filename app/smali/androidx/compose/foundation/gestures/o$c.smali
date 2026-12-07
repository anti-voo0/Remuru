.class final Landroidx/compose/foundation/gestures/o$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnchoredDraggable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/o;->yd(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/foundation/gestures/a;",
        "Landroidx/compose/foundation/gestures/p2<",
        "TT;>;",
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
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "T",
        "Landroidx/compose/foundation/gestures/a;",
        "Landroidx/compose/foundation/gestures/p2;",
        "it",
        "",
        "<anonymous>",
        "(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$2"
    f = "AnchoredDraggable.kt"
    i = {}
    l = {
        0x1d9
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/gestures/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic e:F


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/o;Lkotlin/jvm/internal/Ref$FloatRef;FLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/o$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/o$c;->c:Landroidx/compose/foundation/gestures/o;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/o$c;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 5
    iput p3, p0, Landroidx/compose/foundation/gestures/o$c;->e:F

    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/o$c;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o$c;->b:Ljava/lang/Object;

    .line 12
    check-cast v0, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 14
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p1

    .line 26
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 29
    iget-object p1, p0, Landroidx/compose/foundation/gestures/o$c;->b:Ljava/lang/Object;

    .line 31
    check-cast p1, Landroidx/compose/foundation/gestures/a;

    .line 33
    new-instance v1, Landroidx/compose/foundation/gestures/o$c$a;

    .line 35
    iget-object v3, p0, Landroidx/compose/foundation/gestures/o$c;->c:Landroidx/compose/foundation/gestures/o;

    .line 37
    invoke-direct {v1, v3, p1}, Landroidx/compose/foundation/gestures/o$c$a;-><init>(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/a;)V

    .line 40
    invoke-virtual {v3}, Landroidx/compose/foundation/gestures/o;->zd()Landroidx/compose/foundation/gestures/y2;

    .line 43
    move-result-object p1

    .line 44
    iget-object v3, p0, Landroidx/compose/foundation/gestures/o$c;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 46
    iget v4, p0, Landroidx/compose/foundation/gestures/o$c;->e:F

    .line 48
    iput-object v3, p0, Landroidx/compose/foundation/gestures/o$c;->b:Ljava/lang/Object;

    .line 50
    iput v2, p0, Landroidx/compose/foundation/gestures/o$c;->a:I

    .line 52
    invoke-interface {p1, v1, v4, p0}, Landroidx/compose/foundation/gestures/y2;->a(Landroidx/compose/foundation/gestures/d4;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_2

    .line 58
    return-object v0

    .line 59
    :cond_2
    move-object v0, v3

    .line 60
    :goto_0
    check-cast p1, Ljava/lang/Number;

    .line 62
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 65
    move-result p1

    .line 66
    iput p1, v0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 68
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object p1
.end method

.method public final j(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/a;",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p2, Landroidx/compose/foundation/gestures/o$c;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o$c;->c:Landroidx/compose/foundation/gestures/o;

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o$c;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    iget v2, p0, Landroidx/compose/foundation/gestures/o$c;->e:F

    .line 9
    invoke-direct {p2, v0, v1, v2, p3}, Landroidx/compose/foundation/gestures/o$c;-><init>(Landroidx/compose/foundation/gestures/o;Lkotlin/jvm/internal/Ref$FloatRef;FLkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, p2, Landroidx/compose/foundation/gestures/o$c;->b:Ljava/lang/Object;

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/gestures/o$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/a;

    .line 3
    check-cast p2, Landroidx/compose/foundation/gestures/p2;

    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/o$c;->j(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

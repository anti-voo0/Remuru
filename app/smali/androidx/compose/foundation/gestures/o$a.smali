.class final Landroidx/compose/foundation/gestures/o$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnchoredDraggable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/o;->yc(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2"
    f = "AnchoredDraggable.kt"
    i = {}
    l = {
        0x19c
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/gestures/d1$b;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/foundation/gestures/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/o;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/gestures/d1$b;",
            "Lkotlin/Unit;",
            ">;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/o$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/o$a;->c:Lkotlin/jvm/functions/Function2;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/o$a;->d:Landroidx/compose/foundation/gestures/o;

    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/a;Lo0/g;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/o$a;->z(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/a;Lo0/g;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/d1$b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/o$a;->q(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/d1$b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final q(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/d1$b;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/foundation/gestures/d1$b;->a()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/gestures/o;->td(Landroidx/compose/foundation/gestures/o;J)J

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/gestures/o;->vd(Landroidx/compose/foundation/gestures/o;J)F

    .line 12
    move-result p2

    .line 13
    invoke-static {p0}, Landroidx/compose/foundation/gestures/o;->qd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/f5;

    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    invoke-static {p0}, Landroidx/compose/foundation/gestures/o;->rd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/gestures/y;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/gestures/y;->M(F)F

    .line 26
    move-result p0

    .line 27
    const/4 p2, 0x2

    .line 28
    const/4 v0, 0x0

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-static {p1, p0, v1, p2, v0}, Landroidx/compose/foundation/gestures/a;->b(Landroidx/compose/foundation/gestures/a;FFILjava/lang/Object;)V

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {p0}, Landroidx/compose/foundation/gestures/o;->qd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/f5;

    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 41
    invoke-static {p0, p2}, Landroidx/compose/foundation/gestures/o;->wd(Landroidx/compose/foundation/gestures/o;F)J

    .line 44
    move-result-wide v1

    .line 45
    sget-object p2, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 47
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 53
    move-result p2

    .line 54
    new-instance v3, Landroidx/compose/foundation/gestures/m;

    .line 56
    invoke-direct {v3, p0, p1}, Landroidx/compose/foundation/gestures/m;-><init>(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/a;)V

    .line 59
    invoke-interface {v0, v1, v2, p2, v3}, Landroidx/compose/foundation/f5;->C(JILkotlin/jvm/functions/Function1;)J

    .line 62
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    return-object p0
.end method

.method private static final z(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/a;Lo0/g;)Lo0/g;
    .locals 4

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/o;->rd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/gestures/y;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, Lo0/g;->B()J

    .line 8
    move-result-wide v1

    .line 9
    invoke-static {p0, v1, v2}, Landroidx/compose/foundation/gestures/o;->vd(Landroidx/compose/foundation/gestures/o;J)F

    .line 12
    move-result p2

    .line 13
    invoke-virtual {v0, p2}, Landroidx/compose/foundation/gestures/y;->M(F)F

    .line 16
    move-result p2

    .line 17
    invoke-static {p0}, Landroidx/compose/foundation/gestures/o;->rd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/gestures/y;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->P()F

    .line 24
    move-result v0

    .line 25
    sub-float v0, p2, v0

    .line 27
    invoke-static {p0, v0}, Landroidx/compose/foundation/gestures/o;->wd(Landroidx/compose/foundation/gestures/o;F)J

    .line 30
    move-result-wide v0

    .line 31
    const/4 p0, 0x2

    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-static {p1, p2, v3, p0, v2}, Landroidx/compose/foundation/gestures/a;->b(Landroidx/compose/foundation/gestures/a;FFILjava/lang/Object;)V

    .line 37
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/o$a;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/gestures/o$a;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Landroidx/compose/foundation/gestures/a;

    .line 29
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o$a;->c:Lkotlin/jvm/functions/Function2;

    .line 31
    iget-object v3, p0, Landroidx/compose/foundation/gestures/o$a;->d:Landroidx/compose/foundation/gestures/o;

    .line 33
    new-instance v4, Landroidx/compose/foundation/gestures/n;

    .line 35
    invoke-direct {v4, v3, p1}, Landroidx/compose/foundation/gestures/n;-><init>(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/a;)V

    .line 38
    iput v2, p0, Landroidx/compose/foundation/gestures/o$a;->a:I

    .line 40
    invoke-interface {v1, v4, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    move-result-object p1

    .line 44
    if-ne p1, v0, :cond_2

    .line 46
    return-object v0

    .line 47
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    return-object p1
.end method

.method public final n(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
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
    new-instance p2, Landroidx/compose/foundation/gestures/o$a;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o$a;->c:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o$a;->d:Landroidx/compose/foundation/gestures/o;

    .line 7
    invoke-direct {p2, v0, v1, p3}, Landroidx/compose/foundation/gestures/o$a;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/o;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, p2, Landroidx/compose/foundation/gestures/o$a;->b:Ljava/lang/Object;

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/gestures/o$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/o$a;->n(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

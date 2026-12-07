.class final Landroidx/compose/foundation/gestures/t4$e;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Scrollable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/t4;->n(Landroidx/compose/foundation/gestures/g5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/foundation/gestures/m3;",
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
        "Landroidx/compose/foundation/gestures/m3;",
        "",
        "<anonymous>",
        "(Landroidx/compose/foundation/gestures/m3;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2"
    f = "Scrollable.kt"
    i = {}
    l = {
        0x47e
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/gestures/g5;

.field final synthetic d:J

.field final synthetic e:Lkotlin/jvm/internal/Ref$FloatRef;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/g5;JLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/g5;",
            "J",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/t4$e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/t4$e;->c:Landroidx/compose/foundation/gestures/g5;

    .line 3
    iput-wide p2, p0, Landroidx/compose/foundation/gestures/t4$e;->d:J

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/gestures/t4$e;->e:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static synthetic j(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/m3;FF)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/t4$e;->n(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/m3;FF)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/m3;FF)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget p4, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 3
    sub-float/2addr p3, p4

    .line 4
    invoke-virtual {p1, p3}, Landroidx/compose/foundation/gestures/g5;->z(F)F

    .line 7
    move-result p3

    .line 8
    invoke-virtual {p1, p3}, Landroidx/compose/foundation/gestures/g5;->J(F)J

    .line 11
    move-result-wide p3

    .line 12
    sget-object v0, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 20
    move-result v0

    .line 21
    invoke-interface {p2, p3, p4, v0}, Landroidx/compose/foundation/gestures/m3;->b(JI)J

    .line 24
    move-result-wide p2

    .line 25
    invoke-virtual {p1, p2, p3}, Landroidx/compose/foundation/gestures/g5;->I(J)F

    .line 28
    move-result p2

    .line 29
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/g5;->z(F)F

    .line 32
    move-result p1

    .line 33
    iget p2, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 35
    add-float/2addr p2, p1

    .line 36
    iput p2, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object p0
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
    new-instance v0, Landroidx/compose/foundation/gestures/t4$e;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/t4$e;->c:Landroidx/compose/foundation/gestures/g5;

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/gestures/t4$e;->d:J

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/gestures/t4$e;->e:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/t4$e;-><init>(Landroidx/compose/foundation/gestures/g5;JLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/coroutines/Continuation;)V

    .line 13
    iput-object p1, v0, Landroidx/compose/foundation/gestures/t4$e;->b:Ljava/lang/Object;

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/m3;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/t4$e;->l(Landroidx/compose/foundation/gestures/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/gestures/t4$e;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/gestures/t4$e;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Landroidx/compose/foundation/gestures/m3;

    .line 29
    iget-object v1, p0, Landroidx/compose/foundation/gestures/t4$e;->c:Landroidx/compose/foundation/gestures/g5;

    .line 31
    iget-wide v3, p0, Landroidx/compose/foundation/gestures/t4$e;->d:J

    .line 33
    invoke-virtual {v1, v3, v4}, Landroidx/compose/foundation/gestures/g5;->I(J)F

    .line 36
    move-result v6

    .line 37
    iget-object v1, p0, Landroidx/compose/foundation/gestures/t4$e;->e:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 39
    iget-object v3, p0, Landroidx/compose/foundation/gestures/t4$e;->c:Landroidx/compose/foundation/gestures/g5;

    .line 41
    new-instance v9, Landroidx/compose/foundation/gestures/u4;

    .line 43
    invoke-direct {v9, v1, v3, p1}, Landroidx/compose/foundation/gestures/u4;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/m3;)V

    .line 46
    iput v2, p0, Landroidx/compose/foundation/gestures/t4$e;->a:I

    .line 48
    const/4 v5, 0x0

    .line 49
    const/4 v7, 0x0

    .line 50
    const/4 v8, 0x0

    .line 51
    const/16 v11, 0xc

    .line 53
    const/4 v12, 0x0

    .line 54
    move-object v10, p0

    .line 55
    invoke-static/range {v5 .. v12}, Landroidx/compose/animation/core/h3;->o(FFFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v0, :cond_2

    .line 61
    return-object v0

    .line 62
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    return-object p1
.end method

.method public final l(Landroidx/compose/foundation/gestures/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/m3;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/t4$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/t4$e;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/t4$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

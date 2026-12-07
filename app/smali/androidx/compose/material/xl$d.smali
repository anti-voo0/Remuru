.class final Landroidx/compose/material/xl$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Swipeable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/xl;->u(Landroidx/compose/ui/g0;Landroidx/compose/material/em;Ljava/util/Map;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/fh;F)Landroidx/compose/ui/g0;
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

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt$swipeable$3$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,881:1\n1#2:882\n*E\n"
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
    c = "androidx.compose.material.SwipeableKt$swipeable$3$3$1"
    f = "Swipeable.kt"
    i = {}
    l = {
        0x25a
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt$swipeable$3$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,881:1\n1#2:882\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/material/em;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/material/em<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Float;",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/material/fh;

.field final synthetic e:Landroidx/compose/ui/unit/e;

.field final synthetic f:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "TT;TT;",
            "Landroidx/compose/material/lq;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic g:F


# direct methods
.method constructor <init>(Landroidx/compose/material/em;Ljava/util/Map;Landroidx/compose/material/fh;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;FLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/em<",
            "TT;>;",
            "Ljava/util/Map<",
            "Ljava/lang/Float;",
            "+TT;>;",
            "Landroidx/compose/material/fh;",
            "Landroidx/compose/ui/unit/e;",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-TT;+",
            "Landroidx/compose/material/lq;",
            ">;F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material/xl$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/xl$d;->b:Landroidx/compose/material/em;

    .line 3
    iput-object p2, p0, Landroidx/compose/material/xl$d;->c:Ljava/util/Map;

    .line 5
    iput-object p3, p0, Landroidx/compose/material/xl$d;->d:Landroidx/compose/material/fh;

    .line 7
    iput-object p4, p0, Landroidx/compose/material/xl$d;->e:Landroidx/compose/ui/unit/e;

    .line 9
    iput-object p5, p0, Landroidx/compose/material/xl$d;->f:Lkotlin/jvm/functions/Function2;

    .line 11
    iput p6, p0, Landroidx/compose/material/xl$d;->g:F

    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    return-void
.end method

.method public static synthetic j(Ljava/util/Map;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;FF)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material/xl$d;->n(Ljava/util/Map;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;FF)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final n(Ljava/util/Map;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;FF)F
    .locals 2

    .prologue
    .line 1
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 12
    move-result-object v1

    .line 13
    invoke-static {p0, v1}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p1, v0, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Landroidx/compose/material/lq;

    .line 23
    invoke-interface {p0, p2, p3, p4}, Landroidx/compose/material/lq;->a(Landroidx/compose/ui/unit/e;FF)F

    .line 26
    move-result p0

    .line 27
    return p0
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
    new-instance v0, Landroidx/compose/material/xl$d;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/xl$d;->b:Landroidx/compose/material/em;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/xl$d;->c:Ljava/util/Map;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/xl$d;->d:Landroidx/compose/material/fh;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/xl$d;->e:Landroidx/compose/ui/unit/e;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/xl$d;->f:Lkotlin/jvm/functions/Function2;

    .line 13
    iget v6, p0, Landroidx/compose/material/xl$d;->g:F

    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material/xl$d;-><init>(Landroidx/compose/material/em;Ljava/util/Map;Landroidx/compose/material/fh;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function2;FLkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/xl$d;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/material/xl$d;->a:I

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
    iget-object p1, p0, Landroidx/compose/material/xl$d;->b:Landroidx/compose/material/em;

    .line 27
    invoke-virtual {p1}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Landroidx/compose/material/xl$d;->b:Landroidx/compose/material/em;

    .line 33
    iget-object v3, p0, Landroidx/compose/material/xl$d;->c:Ljava/util/Map;

    .line 35
    invoke-virtual {v1, v3}, Landroidx/compose/material/em;->N(Ljava/util/Map;)V

    .line 38
    iget-object v1, p0, Landroidx/compose/material/xl$d;->b:Landroidx/compose/material/em;

    .line 40
    iget-object v3, p0, Landroidx/compose/material/xl$d;->d:Landroidx/compose/material/fh;

    .line 42
    invoke-virtual {v1, v3}, Landroidx/compose/material/em;->S(Landroidx/compose/material/fh;)V

    .line 45
    iget-object v1, p0, Landroidx/compose/material/xl$d;->b:Landroidx/compose/material/em;

    .line 47
    iget-object v3, p0, Landroidx/compose/material/xl$d;->c:Ljava/util/Map;

    .line 49
    iget-object v4, p0, Landroidx/compose/material/xl$d;->f:Lkotlin/jvm/functions/Function2;

    .line 51
    iget-object v5, p0, Landroidx/compose/material/xl$d;->e:Landroidx/compose/ui/unit/e;

    .line 53
    new-instance v6, Landroidx/compose/material/yl;

    .line 55
    invoke-direct {v6, v3, v4, v5}, Landroidx/compose/material/yl;-><init>(Ljava/util/Map;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V

    .line 58
    invoke-virtual {v1, v6}, Landroidx/compose/material/em;->T(Lkotlin/jvm/functions/Function2;)V

    .line 61
    iget-object v1, p0, Landroidx/compose/material/xl$d;->e:Landroidx/compose/ui/unit/e;

    .line 63
    iget-object v3, p0, Landroidx/compose/material/xl$d;->b:Landroidx/compose/material/em;

    .line 65
    iget v4, p0, Landroidx/compose/material/xl$d;->g:F

    .line 67
    invoke-interface {v1, v4}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 70
    move-result v1

    .line 71
    invoke-virtual {v3, v1}, Landroidx/compose/material/em;->U(F)V

    .line 74
    iget-object v1, p0, Landroidx/compose/material/xl$d;->b:Landroidx/compose/material/em;

    .line 76
    iget-object v3, p0, Landroidx/compose/material/xl$d;->c:Ljava/util/Map;

    .line 78
    iput v2, p0, Landroidx/compose/material/xl$d;->a:I

    .line 80
    invoke-virtual {v1, p1, v3, p0}, Landroidx/compose/material/em;->M(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    move-result-object p1

    .line 84
    if-ne p1, v0, :cond_2

    .line 86
    return-object v0

    .line 87
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/xl$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material/xl$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material/xl$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

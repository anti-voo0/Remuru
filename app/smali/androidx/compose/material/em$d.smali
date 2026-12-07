.class final Landroidx/compose/material/em$d;
.super Ljava/lang/Object;
.source "Swipeable.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/em;->L(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/j;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material/em;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/material/em<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic b:F


# direct methods
.method constructor <init>(Landroidx/compose/material/em;F)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/em<",
            "TT;>;F)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/em$d;->a:Landroidx/compose/material/em;

    .line 3
    iput p2, p0, Landroidx/compose/material/em$d;->b:F

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Float;",
            "+TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em$d;->a:Landroidx/compose/material/em;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/em;->t()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, v0}, Landroidx/compose/material/xl;->i(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 17
    move-result v2

    .line 18
    iget-object v0, p0, Landroidx/compose/material/em$d;->a:Landroidx/compose/material/em;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/material/em;->z()Landroidx/compose/runtime/d9;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/Number;

    .line 30
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 33
    move-result v1

    .line 34
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 37
    move-result-object v3

    .line 38
    iget-object v0, p0, Landroidx/compose/material/em$d;->a:Landroidx/compose/material/em;

    .line 40
    invoke-virtual {v0}, Landroidx/compose/material/em;->G()Lkotlin/jvm/functions/Function2;

    .line 43
    move-result-object v4

    .line 44
    iget v5, p0, Landroidx/compose/material/em$d;->b:F

    .line 46
    iget-object v0, p0, Landroidx/compose/material/em$d;->a:Landroidx/compose/material/em;

    .line 48
    invoke-virtual {v0}, Landroidx/compose/material/em;->H()F

    .line 51
    move-result v6

    .line 52
    invoke-static/range {v1 .. v6}, Landroidx/compose/material/xl;->g(FFLjava/util/Set;Lkotlin/jvm/functions/Function2;FF)F

    .line 55
    move-result v0

    .line 56
    new-instance v1, Ljava/lang/Float;

    .line 58
    invoke-direct {v1, v0}, Ljava/lang/Float;-><init>(F)V

    .line 61
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    move-result-object v4

    .line 65
    if-eqz v4, :cond_1

    .line 67
    iget-object p1, p0, Landroidx/compose/material/em$d;->a:Landroidx/compose/material/em;

    .line 69
    invoke-virtual {p1}, Landroidx/compose/material/em;->s()Lkotlin/jvm/functions/Function1;

    .line 72
    move-result-object p1

    .line 73
    invoke-interface {p1, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Ljava/lang/Boolean;

    .line 79
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_1

    .line 85
    iget-object v3, p0, Landroidx/compose/material/em$d;->a:Landroidx/compose/material/em;

    .line 87
    const/4 v8, 0x0

    .line 88
    const/4 v5, 0x0

    .line 89
    const/4 v7, 0x2

    .line 90
    move-object v6, p2

    .line 91
    invoke-static/range {v3 .. v8}, Landroidx/compose/material/em;->n(Landroidx/compose/material/em;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 94
    move-result-object p1

    .line 95
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 97
    if-ne p1, p2, :cond_0

    .line 99
    return-object p1

    .line 100
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    return-object p1

    .line 103
    :cond_1
    move-object v6, p2

    .line 104
    iget-object p1, p0, Landroidx/compose/material/em$d;->a:Landroidx/compose/material/em;

    .line 106
    invoke-virtual {p1}, Landroidx/compose/material/em;->r()Landroidx/compose/animation/core/n;

    .line 109
    move-result-object p2

    .line 110
    invoke-static {p1, v2, p2, v6}, Landroidx/compose/material/em;->f(Landroidx/compose/material/em;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 113
    move-result-object p1

    .line 114
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 116
    if-ne p1, p2, :cond_2

    .line 118
    return-object p1

    .line 119
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/util/Map;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/em$d;->a(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

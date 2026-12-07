.class public final Landroidx/compose/material3/internal/e0;
.super Ljava/lang/Object;
.source "AnimatedShape.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimatedShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,148:1\n75#2:149\n1282#3,6:150\n1282#3,6:156\n1282#3,6:162\n1282#3,6:168\n1282#3,6:174\n*S KotlinDebug\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeKt\n*L\n91#1:149\n94#1:150,6\n134#1:156,6\n136#1:162,6\n138#1:168,6\n139#1:174,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a%\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007H\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/material3/internal/f0;",
        "state",
        "Landroidx/compose/ui/graphics/j5;",
        "c",
        "(Landroidx/compose/material3/internal/f0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;",
        "Landroidx/compose/foundation/shape/n;",
        "currentShape",
        "Landroidx/compose/animation/core/z0;",
        "",
        "animationSpec",
        "b",
        "(Landroidx/compose/foundation/shape/n;Landroidx/compose/animation/core/z0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAnimatedShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,148:1\n75#2:149\n1282#3,6:150\n1282#3,6:156\n1282#3,6:162\n1282#3,6:168\n1282#3,6:174\n*S KotlinDebug\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeKt\n*L\n91#1:149\n94#1:150,6\n134#1:156,6\n136#1:162,6\n138#1:168,6\n139#1:174,6\n*E\n"
    }
.end annotation


# direct methods
.method public static a(Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/shape/n;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final b(Landroidx/compose/foundation/shape/n;Landroidx/compose/animation/core/z0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 8
    .param p0    # Landroidx/compose/foundation/shape/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/shape/n;",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/ui/graphics/j5;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    const v0, -0x11356f75

    .line 11
    const-string v2, "androidx.compose.material3.internal.rememberAnimatedShape (AnimatedShape.kt:131)"

    .line 13
    invoke-static {v0, p3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 19
    move-result v0

    .line 20
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    if-nez v0, :cond_1

    .line 26
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 28
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    if-ne v2, v0, :cond_2

    .line 34
    :cond_1
    new-instance v2, Landroidx/compose/material3/internal/f0;

    .line 36
    invoke-direct {v2, p0, p1}, Landroidx/compose/material3/internal/f0;-><init>(Landroidx/compose/foundation/shape/n;Landroidx/compose/animation/core/z0;)V

    .line 39
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 42
    :cond_2
    check-cast v2, Landroidx/compose/material3/internal/f0;

    .line 44
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 50
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 53
    move-result-object v3

    .line 54
    const/4 v4, 0x6

    .line 55
    const/4 v5, 0x0

    .line 56
    if-ne p1, v3, :cond_3

    .line 58
    invoke-static {v1, v5, v5, v4, v5}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 61
    move-result-object p1

    .line 62
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 65
    :cond_3
    check-cast p1, Lkotlinx/coroutines/channels/p;

    .line 67
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 70
    move-result v1

    .line 71
    and-int/lit8 v3, p3, 0xe

    .line 73
    xor-int/2addr v3, v4

    .line 74
    const/4 v6, 0x4

    .line 75
    const/4 v7, 0x0

    .line 76
    if-le v3, v6, :cond_4

    .line 78
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 81
    move-result v3

    .line 82
    if-nez v3, :cond_5

    .line 84
    :cond_4
    and-int/2addr p3, v4

    .line 85
    if-ne p3, v6, :cond_6

    .line 87
    :cond_5
    const/4 p3, 0x1

    .line 88
    goto :goto_0

    .line 89
    :cond_6
    move p3, v7

    .line 90
    :goto_0
    or-int/2addr p3, v1

    .line 91
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 94
    move-result-object v1

    .line 95
    if-nez p3, :cond_7

    .line 97
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 100
    move-result-object p3

    .line 101
    if-ne v1, p3, :cond_8

    .line 103
    :cond_7
    new-instance v1, Landroidx/compose/material3/internal/d0;

    .line 105
    invoke-direct {v1, p1, p0}, Landroidx/compose/material3/internal/d0;-><init>(Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/shape/n;)V

    .line 108
    invoke-interface {p2, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 111
    :cond_8
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 113
    invoke-static {v1, p2, v7}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 116
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 119
    move-result p0

    .line 120
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 123
    move-result p3

    .line 124
    or-int/2addr p0, p3

    .line 125
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 128
    move-result-object p3

    .line 129
    if-nez p0, :cond_9

    .line 131
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 134
    move-result-object p0

    .line 135
    if-ne p3, p0, :cond_a

    .line 137
    :cond_9
    new-instance p3, Landroidx/compose/material3/internal/e0$b;

    .line 139
    invoke-direct {p3, p1, v2, v5}, Landroidx/compose/material3/internal/e0$b;-><init>(Lkotlinx/coroutines/channels/p;Landroidx/compose/material3/internal/f0;Lkotlin/coroutines/Continuation;)V

    .line 142
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 145
    :cond_a
    check-cast p3, Lkotlin/jvm/functions/Function2;

    .line 147
    invoke-static {v2, p1, p3, p2, v7}, Landroidx/compose/runtime/y1;->h(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 150
    invoke-static {v2, p2, v7}, Landroidx/compose/material3/internal/e0;->c(Landroidx/compose/material3/internal/f0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 153
    move-result-object p0

    .line 154
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 157
    move-result p1

    .line 158
    if-eqz p1, :cond_b

    .line 160
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 163
    :cond_b
    return-object p0
.end method

.method private static final c(Landroidx/compose/material3/internal/f0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.internal.rememberAnimatedShape (AnimatedShape.kt:89)"

    .line 9
    const v1, -0x52748485

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 26
    invoke-virtual {p0, v0}, Landroidx/compose/material3/internal/f0;->n(Landroidx/compose/ui/unit/e;)V

    .line 29
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    and-int/lit8 v1, p2, 0xe

    .line 35
    xor-int/lit8 v1, v1, 0x6

    .line 37
    const/4 v2, 0x4

    .line 38
    if-le v1, v2, :cond_1

    .line 40
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_2

    .line 46
    :cond_1
    and-int/lit8 p2, p2, 0x6

    .line 48
    if-ne p2, v2, :cond_3

    .line 50
    :cond_2
    const/4 p2, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    const/4 p2, 0x0

    .line 53
    :goto_0
    or-int/2addr p2, v0

    .line 54
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 57
    move-result-object v0

    .line 58
    if-nez p2, :cond_4

    .line 60
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 62
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 65
    move-result-object p2

    .line 66
    if-ne v0, p2, :cond_5

    .line 68
    :cond_4
    new-instance v0, Landroidx/compose/material3/internal/e0$a;

    .line 70
    invoke-direct {v0, p0}, Landroidx/compose/material3/internal/e0$a;-><init>(Landroidx/compose/material3/internal/f0;)V

    .line 73
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 76
    :cond_5
    check-cast v0, Landroidx/compose/material3/internal/e0$a;

    .line 78
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 81
    move-result p0

    .line 82
    if-eqz p0, :cond_6

    .line 84
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 87
    :cond_6
    return-object v0
.end method

.method private static final d(Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/shape/n;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

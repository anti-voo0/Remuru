.class public final Landroidx/compose/material/pullrefresh/t;
.super Ljava/lang/Object;
.source "PullRefreshState.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPullRefreshState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefreshState.kt\nandroidx/compose/material/pullrefresh/PullRefreshStateKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,241:1\n113#2:242\n1#3:243\n615#4:244\n612#4,6:245\n1047#5,3:251\n1050#5,3:255\n1047#5,6:259\n1047#5,6:265\n613#6:254\n75#7:258\n*S KotlinDebug\n*F\n+ 1 PullRefreshState.kt\nandroidx/compose/material/pullrefresh/PullRefreshStateKt\n*L\n63#1:242\n65#1:244\n65#1:245,6\n65#1:251,3\n65#1:255,3\n76#1:259,6\n78#1:265,6\n65#1:254\n70#1:258\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u001a9\u0010\t\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "",
        "refreshing",
        "Lkotlin/Function0;",
        "",
        "onRefresh",
        "Landroidx/compose/ui/unit/i;",
        "refreshThreshold",
        "refreshingOffset",
        "Landroidx/compose/material/pullrefresh/r;",
        "b",
        "(ZLkotlin/jvm/functions/Function0;FFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/pullrefresh/r;",
        "",
        "a",
        "F",
        "DragMultiplier",
        "material"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPullRefreshState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefreshState.kt\nandroidx/compose/material/pullrefresh/PullRefreshStateKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,241:1\n113#2:242\n1#3:243\n615#4:244\n612#4,6:245\n1047#5,3:251\n1050#5,3:255\n1047#5,6:259\n1047#5,6:265\n613#6:254\n75#7:258\n*S KotlinDebug\n*F\n+ 1 PullRefreshState.kt\nandroidx/compose/material/pullrefresh/PullRefreshStateKt\n*L\n63#1:242\n65#1:244\n65#1:245,6\n65#1:251,3\n65#1:255,3\n76#1:259,6\n78#1:265,6\n65#1:254\n70#1:258\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F = 0.5f


# direct methods
.method public static synthetic a(Landroidx/compose/material/pullrefresh/r;ZLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/pullrefresh/t;->c(Landroidx/compose/material/pullrefresh/r;ZLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(ZLkotlin/jvm/functions/Function0;FFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/pullrefresh/r;
    .locals 5
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xc8e
        key = -0xa6df1e8
        startOffset = 0x8f8
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;FF",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/material/pullrefresh/r;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p6, 0x4

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p2, Landroidx/compose/material/pullrefresh/b;->a:Landroidx/compose/material/pullrefresh/b;

    .line 7
    invoke-virtual {p2}, Landroidx/compose/material/pullrefresh/b;->a()F

    .line 10
    move-result p2

    .line 11
    :cond_0
    and-int/lit8 p6, p6, 0x8

    .line 13
    if-eqz p6, :cond_1

    .line 15
    sget-object p3, Landroidx/compose/material/pullrefresh/b;->a:Landroidx/compose/material/pullrefresh/b;

    .line 17
    invoke-virtual {p3}, Landroidx/compose/material/pullrefresh/b;->b()F

    .line 20
    move-result p3

    .line 21
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 24
    move-result p6

    .line 25
    if-eqz p6, :cond_2

    .line 27
    const-string p6, "androidx.compose.material.pullrefresh.rememberPullRefreshState (PullRefreshState.kt:61)"

    .line 29
    const v0, -0xa6df1e8

    .line 32
    const/4 v1, -0x1

    .line 33
    invoke-static {v0, p5, v1, p6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 36
    :cond_2
    const/4 p6, 0x0

    .line 37
    int-to-float v0, p6

    .line 38
    invoke-static {p2, v0}, Landroidx/compose/ui/unit/i;->f(FF)I

    .line 41
    move-result v0

    .line 42
    if-lez v0, :cond_c

    .line 44
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 47
    move-result-object v0

    .line 48
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 50
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 53
    move-result-object v2

    .line 54
    if-ne v0, v2, :cond_3

    .line 56
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 58
    invoke-static {v0, p4}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 61
    move-result-object v0

    .line 62
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 65
    :cond_3
    check-cast v0, Lkotlinx/coroutines/r0;

    .line 67
    shr-int/lit8 v2, p5, 0x3

    .line 69
    and-int/lit8 v2, v2, 0xe

    .line 71
    invoke-static {p1, p4, v2}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 74
    move-result-object p1

    .line 75
    new-instance v2, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 77
    invoke-direct {v2}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 80
    new-instance v3, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 82
    invoke-direct {v3}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 85
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 88
    move-result-object v4

    .line 89
    invoke-interface {p4, v4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 92
    move-result-object v4

    .line 93
    check-cast v4, Landroidx/compose/ui/unit/e;

    .line 95
    invoke-interface {v4, p2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 98
    move-result p2

    .line 99
    iput p2, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 101
    invoke-interface {v4, p3}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 104
    move-result p2

    .line 105
    iput p2, v3, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 107
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 110
    move-result p2

    .line 111
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 114
    move-result-object p3

    .line 115
    if-nez p2, :cond_4

    .line 117
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 120
    move-result-object p2

    .line 121
    if-ne p3, p2, :cond_5

    .line 123
    :cond_4
    new-instance p3, Landroidx/compose/material/pullrefresh/r;

    .line 125
    iget p2, v3, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 127
    iget v4, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 129
    invoke-direct {p3, v0, p1, p2, v4}, Landroidx/compose/material/pullrefresh/r;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/runtime/d9;FF)V

    .line 132
    invoke-interface {p4, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 135
    :cond_5
    check-cast p3, Landroidx/compose/material/pullrefresh/r;

    .line 137
    invoke-interface {p4, p3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 140
    move-result p1

    .line 141
    and-int/lit8 p2, p5, 0xe

    .line 143
    xor-int/lit8 p2, p2, 0x6

    .line 145
    const/4 v0, 0x4

    .line 146
    if-le p2, v0, :cond_6

    .line 148
    invoke-interface {p4, p0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 151
    move-result p2

    .line 152
    if-nez p2, :cond_7

    .line 154
    :cond_6
    and-int/lit8 p2, p5, 0x6

    .line 156
    if-ne p2, v0, :cond_8

    .line 158
    :cond_7
    const/4 p2, 0x1

    .line 159
    goto :goto_0

    .line 160
    :cond_8
    move p2, p6

    .line 161
    :goto_0
    or-int/2addr p1, p2

    .line 162
    iget p2, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 164
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 167
    move-result p2

    .line 168
    or-int/2addr p1, p2

    .line 169
    iget p2, v3, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 171
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 174
    move-result p2

    .line 175
    or-int/2addr p1, p2

    .line 176
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 179
    move-result-object p2

    .line 180
    if-nez p1, :cond_9

    .line 182
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 185
    move-result-object p1

    .line 186
    if-ne p2, p1, :cond_a

    .line 188
    :cond_9
    new-instance p2, Landroidx/compose/material/pullrefresh/s;

    .line 190
    invoke-direct {p2, p3, p0, v2, v3}, Landroidx/compose/material/pullrefresh/s;-><init>(Landroidx/compose/material/pullrefresh/r;ZLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;)V

    .line 193
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 196
    :cond_a
    check-cast p2, Lkotlin/jvm/functions/Function0;

    .line 198
    invoke-static {p2, p4, p6}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 201
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 204
    move-result p0

    .line 205
    if-eqz p0, :cond_b

    .line 207
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 210
    :cond_b
    return-object p3

    .line 211
    :cond_c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 213
    const-string p1, "The refresh trigger must be greater than zero!"

    .line 215
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 218
    throw p0
.end method

.method private static final c(Landroidx/compose/material/pullrefresh/r;ZLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/material/pullrefresh/r;->u(Z)V

    .line 4
    iget p1, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 6
    invoke-virtual {p0, p1}, Landroidx/compose/material/pullrefresh/r;->w(F)V

    .line 9
    iget p1, p3, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 11
    invoke-virtual {p0, p1}, Landroidx/compose/material/pullrefresh/r;->v(F)V

    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method

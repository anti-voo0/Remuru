.class public final Landroidx/compose/foundation/lazy/grid/f2;
.super Ljava/lang/Object;
.source "LazyGridState.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,772:1\n1047#2,6:773\n1047#2,6:779\n1047#2,6:785\n1047#2,6:791\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridStateKt\n*L\n81#1:773,6\n103#1:779,6\n105#1:785,6\n133#1:791,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a-\u0010\u0008\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a+\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "",
        "initialFirstVisibleItemIndex",
        "initialFirstVisibleItemScrollOffset",
        "Landroidx/compose/foundation/lazy/grid/y1;",
        "j",
        "(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;",
        "Landroidx/compose/foundation/lazy/grid/e1;",
        "prefetchStrategy",
        "i",
        "(IILandroidx/compose/foundation/lazy/grid/e1;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;",
        "Landroidx/compose/foundation/lazy/layout/b0;",
        "cacheWindow",
        "k",
        "(Landroidx/compose/foundation/lazy/layout/b0;IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;",
        "Landroidx/compose/foundation/lazy/grid/v0;",
        "a",
        "Landroidx/compose/foundation/lazy/grid/v0;",
        "EmptyLazyGridLayoutInfo",
        "foundation"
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
        "SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,772:1\n1047#2,6:773\n1047#2,6:779\n1047#2,6:785\n1047#2,6:791\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridStateKt\n*L\n81#1:773,6\n103#1:779,6\n105#1:785,6\n133#1:791,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/foundation/lazy/grid/v0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .prologue
    .line 1
    new-instance v5, Landroidx/compose/foundation/lazy/grid/f2$a;

    .line 3
    invoke-direct {v5}, Landroidx/compose/foundation/lazy/grid/f2$a;-><init>()V

    .line 6
    sget-object v13, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 8
    sget-object v18, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 10
    const/4 v0, 0x2

    .line 11
    const/4 v1, 0x0

    .line 12
    const/high16 v2, 0x3f800000    # 1.0f

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/unit/g;->b(FFILjava/lang/Object;)Landroidx/compose/ui/unit/e;

    .line 18
    move-result-object v9

    .line 19
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 21
    invoke-static {v0}, Lkotlinx/coroutines/s0;->a(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/r0;

    .line 24
    move-result-object v8

    .line 25
    new-instance v0, Landroidx/compose/foundation/lazy/grid/v0;

    .line 27
    new-instance v11, Landroidx/compose/foundation/lazy/grid/d2;

    .line 29
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 32
    new-instance v12, Landroidx/compose/foundation/lazy/grid/e2;

    .line 34
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 37
    const/16 v19, 0x0

    .line 39
    const/16 v20, 0x0

    .line 41
    const/4 v1, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    const/4 v3, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v6, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    const/4 v10, 0x0

    .line 48
    const/4 v14, 0x0

    .line 49
    const/4 v15, 0x0

    .line 50
    const/16 v16, 0x0

    .line 52
    const/16 v17, 0x0

    .line 54
    invoke-direct/range {v0 .. v20}, Landroidx/compose/foundation/lazy/grid/v0;-><init>(Landroidx/compose/foundation/lazy/grid/z0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;II)V

    .line 57
    sput-object v0, Landroidx/compose/foundation/lazy/grid/f2;->a:Landroidx/compose/foundation/lazy/grid/v0;

    .line 59
    return-void
.end method

.method public static a(Landroidx/compose/foundation/lazy/layout/b0;II)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(Landroidx/compose/foundation/lazy/layout/b0;II)V

    .line 6
    return-object v0
.end method

.method public static synthetic b(I)I
    .locals 0

    .prologue
    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public static c(IILandroidx/compose/foundation/lazy/grid/e1;)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(IILandroidx/compose/foundation/lazy/grid/e1;)V

    .line 6
    return-object v0
.end method

.method public static d(I)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 3
    return-object p0
.end method

.method public static e(II)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(II)V

    .line 6
    return-object v0
.end method

.method private static final f(I)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 3
    return-object p0
.end method

.method private static final g(I)I
    .locals 0

    .prologue
    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public static final synthetic h()Landroidx/compose/foundation/lazy/grid/v0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/lazy/grid/f2;->a:Landroidx/compose/foundation/lazy/grid/v0;

    .line 3
    return-object v0
.end method

.method public static final i(IILandroidx/compose/foundation/lazy/grid/e1;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 6
    .param p2    # Landroidx/compose/foundation/lazy/grid/e1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x13ab
        key = -0x1364c70
        startOffset = 0x11c6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move p0, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p5, 0x2

    .line 9
    if-eqz v0, :cond_1

    .line 11
    move p1, v1

    .line 12
    :cond_1
    const/4 v0, 0x4

    .line 13
    and-int/2addr p5, v0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz p5, :cond_3

    .line 17
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 20
    move-result-object p2

    .line 21
    sget-object p5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 23
    invoke-virtual {p5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 26
    move-result-object p5

    .line 27
    if-ne p2, p5, :cond_2

    .line 29
    const/4 p2, 0x0

    .line 30
    invoke-static {v1, v2, p2}, Landroidx/compose/foundation/lazy/grid/f1;->b(IILjava/lang/Object;)Landroidx/compose/foundation/lazy/grid/e1;

    .line 33
    move-result-object p2

    .line 34
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 37
    :cond_2
    check-cast p2, Landroidx/compose/foundation/lazy/grid/e1;

    .line 39
    :cond_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 42
    move-result p5

    .line 43
    if-eqz p5, :cond_4

    .line 45
    const-string p5, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:103)"

    .line 47
    const v3, -0x1364c70

    .line 50
    const/4 v4, -0x1

    .line 51
    invoke-static {v3, p4, v4, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 54
    :cond_4
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 57
    move-result-object p5

    .line 58
    sget-object v3, Landroidx/compose/foundation/lazy/grid/y1;->z:Landroidx/compose/foundation/lazy/grid/y1$a;

    .line 60
    invoke-virtual {v3, p2}, Landroidx/compose/foundation/lazy/grid/y1$a;->f(Landroidx/compose/foundation/lazy/grid/e1;)Landroidx/compose/runtime/saveable/d0;

    .line 63
    move-result-object v3

    .line 64
    and-int/lit8 v4, p4, 0xe

    .line 66
    xor-int/lit8 v4, v4, 0x6

    .line 68
    if-le v4, v0, :cond_5

    .line 70
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 73
    move-result v4

    .line 74
    if-nez v4, :cond_6

    .line 76
    :cond_5
    and-int/lit8 v4, p4, 0x6

    .line 78
    if-ne v4, v0, :cond_7

    .line 80
    :cond_6
    move v0, v2

    .line 81
    goto :goto_0

    .line 82
    :cond_7
    move v0, v1

    .line 83
    :goto_0
    and-int/lit8 v4, p4, 0x70

    .line 85
    xor-int/lit8 v4, v4, 0x30

    .line 87
    const/16 v5, 0x20

    .line 89
    if-le v4, v5, :cond_8

    .line 91
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 94
    move-result v4

    .line 95
    if-nez v4, :cond_9

    .line 97
    :cond_8
    and-int/lit8 v4, p4, 0x30

    .line 99
    if-ne v4, v5, :cond_a

    .line 101
    :cond_9
    move v4, v2

    .line 102
    goto :goto_1

    .line 103
    :cond_a
    move v4, v1

    .line 104
    :goto_1
    or-int/2addr v0, v4

    .line 105
    and-int/lit16 v4, p4, 0x380

    .line 107
    xor-int/lit16 v4, v4, 0x180

    .line 109
    const/16 v5, 0x100

    .line 111
    if-le v4, v5, :cond_b

    .line 113
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 116
    move-result v4

    .line 117
    if-nez v4, :cond_d

    .line 119
    :cond_b
    and-int/lit16 p4, p4, 0x180

    .line 121
    if-ne p4, v5, :cond_c

    .line 123
    goto :goto_2

    .line 124
    :cond_c
    move v2, v1

    .line 125
    :cond_d
    :goto_2
    or-int p4, v0, v2

    .line 127
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 130
    move-result-object v0

    .line 131
    if-nez p4, :cond_e

    .line 133
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 135
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 138
    move-result-object p4

    .line 139
    if-ne v0, p4, :cond_f

    .line 141
    :cond_e
    new-instance v0, Landroidx/compose/foundation/lazy/grid/c2;

    .line 143
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/c2;-><init>(IILandroidx/compose/foundation/lazy/grid/e1;)V

    .line 146
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 149
    :cond_f
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 151
    invoke-static {p5, v3, v0, p3, v1}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 154
    move-result-object p0

    .line 155
    check-cast p0, Landroidx/compose/foundation/lazy/grid/y1;

    .line 157
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_10

    .line 163
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 166
    :cond_10
    return-object p0
.end method

.method public static final j(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 6
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xf72
        key = 0x1bd5b8c
        startOffset = 0xe4c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move p0, v1

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    if-eqz p4, :cond_1

    .line 11
    move p1, v1

    .line 12
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 15
    move-result p4

    .line 16
    if-eqz p4, :cond_2

    .line 18
    const-string p4, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:79)"

    .line 20
    const v0, 0x1bd5b8c

    .line 23
    const/4 v2, -0x1

    .line 24
    invoke-static {v0, p3, v2, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 27
    :cond_2
    new-array p4, v1, [Ljava/lang/Object;

    .line 29
    sget-object v0, Landroidx/compose/foundation/lazy/grid/y1;->z:Landroidx/compose/foundation/lazy/grid/y1$a;

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/foundation/lazy/grid/y1;->y()Landroidx/compose/runtime/saveable/d0;

    .line 37
    move-result-object v0

    .line 38
    and-int/lit8 v2, p3, 0xe

    .line 40
    xor-int/lit8 v2, v2, 0x6

    .line 42
    const/4 v3, 0x1

    .line 43
    const/4 v4, 0x4

    .line 44
    if-le v2, v4, :cond_3

    .line 46
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_4

    .line 52
    :cond_3
    and-int/lit8 v2, p3, 0x6

    .line 54
    if-ne v2, v4, :cond_5

    .line 56
    :cond_4
    move v2, v3

    .line 57
    goto :goto_0

    .line 58
    :cond_5
    move v2, v1

    .line 59
    :goto_0
    and-int/lit8 v4, p3, 0x70

    .line 61
    xor-int/lit8 v4, v4, 0x30

    .line 63
    const/16 v5, 0x20

    .line 65
    if-le v4, v5, :cond_6

    .line 67
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 70
    move-result v4

    .line 71
    if-nez v4, :cond_8

    .line 73
    :cond_6
    and-int/lit8 p3, p3, 0x30

    .line 75
    if-ne p3, v5, :cond_7

    .line 77
    goto :goto_1

    .line 78
    :cond_7
    move v3, v1

    .line 79
    :cond_8
    :goto_1
    or-int p3, v2, v3

    .line 81
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 84
    move-result-object v2

    .line 85
    if-nez p3, :cond_9

    .line 87
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 89
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 92
    move-result-object p3

    .line 93
    if-ne v2, p3, :cond_a

    .line 95
    :cond_9
    new-instance v2, Landroidx/compose/foundation/lazy/grid/b2;

    .line 97
    invoke-direct {v2, p0, p1}, Landroidx/compose/foundation/lazy/grid/b2;-><init>(II)V

    .line 100
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 103
    :cond_a
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 105
    invoke-static {p4, v0, v2, p2, v1}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 108
    move-result-object p0

    .line 109
    check-cast p0, Landroidx/compose/foundation/lazy/grid/y1;

    .line 111
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_b

    .line 117
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 120
    :cond_b
    return-object p0
.end method

.method public static final k(Landroidx/compose/foundation/lazy/layout/b0;IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 6
    .param p0    # Landroidx/compose/foundation/lazy/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x17b0
        key = -0x5ba16fcc
        startOffset = 0x160c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x2

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move p1, v1

    .line 7
    :cond_0
    const/4 v0, 0x4

    .line 8
    and-int/2addr p5, v0

    .line 9
    if-eqz p5, :cond_1

    .line 11
    move p2, v1

    .line 12
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 15
    move-result p5

    .line 16
    if-eqz p5, :cond_2

    .line 18
    const-string p5, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:131)"

    .line 20
    const v2, -0x5ba16fcc

    .line 23
    const/4 v3, -0x1

    .line 24
    invoke-static {v2, p4, v3, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 27
    :cond_2
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 30
    move-result-object p5

    .line 31
    sget-object v2, Landroidx/compose/foundation/lazy/grid/y1;->z:Landroidx/compose/foundation/lazy/grid/y1$a;

    .line 33
    invoke-virtual {v2, p0}, Landroidx/compose/foundation/lazy/grid/y1$a;->g(Landroidx/compose/foundation/lazy/layout/b0;)Landroidx/compose/runtime/saveable/d0;

    .line 36
    move-result-object v2

    .line 37
    and-int/lit8 v3, p4, 0xe

    .line 39
    xor-int/lit8 v3, v3, 0x6

    .line 41
    const/4 v4, 0x1

    .line 42
    if-le v3, v0, :cond_3

    .line 44
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_4

    .line 50
    :cond_3
    and-int/lit8 v3, p4, 0x6

    .line 52
    if-ne v3, v0, :cond_5

    .line 54
    :cond_4
    move v0, v4

    .line 55
    goto :goto_0

    .line 56
    :cond_5
    move v0, v1

    .line 57
    :goto_0
    and-int/lit8 v3, p4, 0x70

    .line 59
    xor-int/lit8 v3, v3, 0x30

    .line 61
    const/16 v5, 0x20

    .line 63
    if-le v3, v5, :cond_6

    .line 65
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 68
    move-result v3

    .line 69
    if-nez v3, :cond_7

    .line 71
    :cond_6
    and-int/lit8 v3, p4, 0x30

    .line 73
    if-ne v3, v5, :cond_8

    .line 75
    :cond_7
    move v3, v4

    .line 76
    goto :goto_1

    .line 77
    :cond_8
    move v3, v1

    .line 78
    :goto_1
    or-int/2addr v0, v3

    .line 79
    and-int/lit16 v3, p4, 0x380

    .line 81
    xor-int/lit16 v3, v3, 0x180

    .line 83
    const/16 v5, 0x100

    .line 85
    if-le v3, v5, :cond_9

    .line 87
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 90
    move-result v3

    .line 91
    if-nez v3, :cond_b

    .line 93
    :cond_9
    and-int/lit16 p4, p4, 0x180

    .line 95
    if-ne p4, v5, :cond_a

    .line 97
    goto :goto_2

    .line 98
    :cond_a
    move v4, v1

    .line 99
    :cond_b
    :goto_2
    or-int p4, v0, v4

    .line 101
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 104
    move-result-object v0

    .line 105
    if-nez p4, :cond_c

    .line 107
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 109
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 112
    move-result-object p4

    .line 113
    if-ne v0, p4, :cond_d

    .line 115
    :cond_c
    new-instance v0, Landroidx/compose/foundation/lazy/grid/a2;

    .line 117
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/a2;-><init>(Landroidx/compose/foundation/lazy/layout/b0;II)V

    .line 120
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 123
    :cond_d
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 125
    invoke-static {p5, v2, v0, p3, v1}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 128
    move-result-object p0

    .line 129
    check-cast p0, Landroidx/compose/foundation/lazy/grid/y1;

    .line 131
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 134
    move-result p1

    .line 135
    if-eqz p1, :cond_e

    .line 137
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 140
    :cond_e
    return-object p0
.end method

.method private static final l(II)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(II)V

    .line 6
    return-object v0
.end method

.method private static final m(IILandroidx/compose/foundation/lazy/grid/e1;)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(IILandroidx/compose/foundation/lazy/grid/e1;)V

    .line 6
    return-object v0
.end method

.method private static final n(Landroidx/compose/foundation/lazy/layout/b0;II)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(Landroidx/compose/foundation/lazy/layout/b0;II)V

    .line 6
    return-object v0
.end method

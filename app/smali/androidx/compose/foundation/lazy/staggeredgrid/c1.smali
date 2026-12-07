.class public final Landroidx/compose/foundation/lazy/staggeredgrid/c1;
.super Ljava/lang/Object;
.source "LazyStaggeredGridState.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyStaggeredGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,687:1\n1047#2,6:688\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridStateKt\n*L\n85#1:688,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a#\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "",
        "initialFirstVisibleItemIndex",
        "initialFirstVisibleItemScrollOffset",
        "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
        "b",
        "(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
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
        "SMAP\nLazyStaggeredGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,687:1\n1047#2,6:688\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridStateKt\n*L\n85#1:688,6\n*E\n"
    }
.end annotation


# direct methods
.method public static a(II)Landroidx/compose/foundation/lazy/staggeredgrid/a1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;-><init>(II)V

    .line 6
    return-object v0
.end method

.method public static final b(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/staggeredgrid/a1;
    .locals 6
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x10bf
        key = 0x99ae3c4
        startOffset = 0xf7e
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
    const-string p4, "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState (LazyStaggeredGridState.kt:84)"

    .line 20
    const v0, 0x99ae3c4

    .line 23
    const/4 v2, -0x1

    .line 24
    invoke-static {v0, p3, v2, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 27
    :cond_2
    new-array p4, v1, [Ljava/lang/Object;

    .line 29
    sget-object v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->z:Landroidx/compose/foundation/lazy/staggeredgrid/a1$a;

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->v()Landroidx/compose/runtime/saveable/d0;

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
    new-instance v2, Landroidx/compose/foundation/lazy/staggeredgrid/b1;

    .line 97
    invoke-direct {v2, p0, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/b1;-><init>(II)V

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
    check-cast p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;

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

.method private static final c(II)Landroidx/compose/foundation/lazy/staggeredgrid/a1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;-><init>(II)V

    .line 6
    return-object v0
.end method

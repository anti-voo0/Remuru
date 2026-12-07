.class public final Landroidx/compose/material3/xb0;
.super Ljava/lang/Object;
.source "WideNavigationRailState.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWideNavigationRailState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRailState.kt\nandroidx/compose/material3/WideNavigationRailStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,261:1\n1282#2,6:262\n*S KotlinDebug\n*F\n+ 1 WideNavigationRailState.kt\nandroidx/compose/material3/WideNavigationRailStateKt\n*L\n90#1:262,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0080\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\"\u0018\u0010\n\u001a\u00020\u0007*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/material3/yb0;",
        "initialValue",
        "Landroidx/compose/material3/rb0;",
        "d",
        "(Landroidx/compose/material3/yb0;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/rb0;",
        "c",
        "(Landroidx/compose/material3/yb0;)Landroidx/compose/material3/yb0;",
        "",
        "b",
        "(Landroidx/compose/material3/yb0;)Z",
        "isExpanded",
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
        "SMAP\nWideNavigationRailState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRailState.kt\nandroidx/compose/material3/WideNavigationRailStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,261:1\n1282#2,6:262\n*S KotlinDebug\n*F\n+ 1 WideNavigationRailState.kt\nandroidx/compose/material3/WideNavigationRailStateKt\n*L\n90#1:262,6\n*E\n"
    }
.end annotation


# direct methods
.method public static a(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/z0;)Landroidx/compose/material3/rb0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/vb0;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/material3/vb0;-><init>(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/n;)V

    .line 6
    return-object v0
.end method

.method public static final b(Landroidx/compose/material3/yb0;)Z
    .locals 1
    .param p0    # Landroidx/compose/material3/yb0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/yb0;->Expanded:Landroidx/compose/material3/yb0;

    .line 3
    if-ne p0, v0, :cond_0

    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public static final c(Landroidx/compose/material3/yb0;)Landroidx/compose/material3/yb0;
    .locals 1
    .param p0    # Landroidx/compose/material3/yb0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/yb0;->Collapsed:Landroidx/compose/material3/yb0;

    .line 3
    if-ne p0, v0, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/material3/yb0;->Expanded:Landroidx/compose/material3/yb0;

    .line 7
    return-object p0

    .line 8
    :cond_0
    return-object v0
.end method

.method public static final d(Landroidx/compose/material3/yb0;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/rb0;
    .locals 7
    .param p0    # Landroidx/compose/material3/yb0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p3, v0

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/material3/yb0;->Collapsed:Landroidx/compose/material3/yb0;

    .line 7
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result p3

    .line 11
    if-eqz p3, :cond_1

    .line 13
    const-string p3, "androidx.compose.material3.rememberWideNavigationRailState (WideNavigationRailState.kt:86)"

    .line 15
    const v1, 0x5f15f100

    .line 18
    const/4 v2, -0x1

    .line 19
    invoke-static {v1, p2, v2, p3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 22
    :cond_1
    sget-object p3, Lc0/h1;->DefaultSpatial:Lc0/h1;

    .line 24
    const/4 v1, 0x6

    .line 25
    invoke-static {p3, p1, v1}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 28
    move-result-object p3

    .line 29
    const/4 v2, 0x0

    .line 30
    new-array v3, v2, [Ljava/lang/Object;

    .line 32
    sget-object v4, Landroidx/compose/material3/vb0;->f:Landroidx/compose/material3/vb0$a;

    .line 34
    invoke-virtual {v4, p3}, Landroidx/compose/material3/vb0$a;->c(Landroidx/compose/animation/core/n;)Landroidx/compose/runtime/saveable/d0;

    .line 37
    move-result-object v4

    .line 38
    and-int/lit8 v5, p2, 0xe

    .line 40
    xor-int/2addr v5, v1

    .line 41
    const/4 v6, 0x4

    .line 42
    if-le v5, v6, :cond_2

    .line 44
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 47
    move-result v5

    .line 48
    invoke-interface {p1, v5}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_4

    .line 54
    :cond_2
    and-int/2addr p2, v1

    .line 55
    if-ne p2, v6, :cond_3

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    move v0, v2

    .line 59
    :cond_4
    :goto_0
    invoke-interface {p1, p3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 62
    move-result p2

    .line 63
    or-int/2addr p2, v0

    .line 64
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 67
    move-result-object v0

    .line 68
    if-nez p2, :cond_5

    .line 70
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 72
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 75
    move-result-object p2

    .line 76
    if-ne v0, p2, :cond_6

    .line 78
    :cond_5
    new-instance v0, Landroidx/compose/material3/wb0;

    .line 80
    invoke-direct {v0, p0, p3}, Landroidx/compose/material3/wb0;-><init>(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/z0;)V

    .line 83
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 86
    :cond_6
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 88
    invoke-static {v3, v4, v0, p1, v2}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 91
    move-result-object p0

    .line 92
    check-cast p0, Landroidx/compose/material3/rb0;

    .line 94
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_7

    .line 100
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 103
    :cond_7
    return-object p0
.end method

.method private static final e(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/z0;)Landroidx/compose/material3/rb0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/vb0;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/material3/vb0;-><init>(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/n;)V

    .line 6
    return-object v0
.end method

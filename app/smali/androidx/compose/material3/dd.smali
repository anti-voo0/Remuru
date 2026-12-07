.class public final Landroidx/compose/material3/dd;
.super Ljava/lang/Object;
.source "WideNavigationRail.kt"

# interfaces
.implements Landroidx/compose/material3/pb0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/material3/dd;",
        "Landroidx/compose/material3/pb0;",
        "<init>",
        "()V",
        "Landroidx/compose/material3/qb0;",
        "",
        "a",
        "(Landroidx/compose/material3/qb0;Landroidx/compose/runtime/h0;I)V",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/dd;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/dd;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/dd;->a:Landroidx/compose/material3/dd;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic b(Landroidx/compose/material3/dd;Landroidx/compose/material3/qb0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/dd;->c(Landroidx/compose/material3/dd;Landroidx/compose/material3/qb0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroidx/compose/material3/dd;Landroidx/compose/material3/qb0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p3, p2}, Landroidx/compose/material3/dd;->a(Landroidx/compose/material3/qb0;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/material3/qb0;Landroidx/compose/runtime/h0;I)V
    .locals 12
    .param p1    # Landroidx/compose/material3/qb0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    const v0, -0x6d0c57b2

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v10

    .line 8
    and-int/lit8 p2, p3, 0x6

    .line 10
    const/4 v1, 0x2

    .line 11
    if-nez p2, :cond_2

    .line 13
    and-int/lit8 p2, p3, 0x8

    .line 15
    if-nez p2, :cond_0

    .line 17
    invoke-interface {v10, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 20
    move-result p2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v10, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 25
    move-result p2

    .line 26
    :goto_0
    if-eqz p2, :cond_1

    .line 28
    const/4 p2, 0x4

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move p2, v1

    .line 31
    :goto_1
    or-int/2addr p2, p3

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move p2, p3

    .line 34
    :goto_2
    and-int/lit8 v2, p2, 0x3

    .line 36
    if-eq v2, v1, :cond_3

    .line 38
    const/4 v1, 0x1

    .line 39
    goto :goto_3

    .line 40
    :cond_3
    const/4 v1, 0x0

    .line 41
    :goto_3
    and-int/lit8 v2, p2, 0x1

    .line 43
    invoke-interface {v10, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_5

    .line 49
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_4

    .line 55
    const/4 v1, -0x1

    .line 56
    const-string v2, "androidx.compose.material3.DefaultWideNavigationRailOverride.WideNavigationRail (WideNavigationRail.kt:192)"

    .line 58
    invoke-static {v0, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 61
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/material3/qb0;->e()Landroidx/compose/ui/g0;

    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {p1}, Landroidx/compose/material3/qb0;->g()Landroidx/compose/material3/rb0;

    .line 68
    move-result-object p2

    .line 69
    invoke-interface {p2}, Landroidx/compose/material3/rb0;->c()Landroidx/compose/material3/yb0;

    .line 72
    move-result-object p2

    .line 73
    invoke-static {p2}, Landroidx/compose/material3/xb0;->b(Landroidx/compose/material3/yb0;)Z

    .line 76
    move-result v3

    .line 77
    invoke-virtual {p1}, Landroidx/compose/material3/qb0;->b()Landroidx/compose/material3/ra0;

    .line 80
    move-result-object v4

    .line 81
    invoke-virtual {p1}, Landroidx/compose/material3/qb0;->f()Landroidx/compose/ui/graphics/j5;

    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {p1}, Landroidx/compose/material3/qb0;->d()Lkotlin/jvm/functions/Function2;

    .line 88
    move-result-object v6

    .line 89
    invoke-virtual {p1}, Landroidx/compose/material3/qb0;->h()Landroidx/compose/foundation/layout/qa;

    .line 92
    move-result-object v7

    .line 93
    invoke-virtual {p1}, Landroidx/compose/material3/qb0;->a()Landroidx/compose/foundation/layout/t$n;

    .line 96
    move-result-object v8

    .line 97
    invoke-virtual {p1}, Landroidx/compose/material3/qb0;->c()Lkotlin/jvm/functions/Function2;

    .line 100
    move-result-object v9

    .line 101
    const/16 v11, 0x30

    .line 103
    const/4 v2, 0x0

    .line 104
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/jb0;->Z(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/ra0;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/t$n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 107
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 110
    move-result p2

    .line 111
    if-eqz p2, :cond_6

    .line 113
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 116
    goto :goto_4

    .line 117
    :cond_5
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->E()V

    .line 120
    :cond_6
    :goto_4
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 123
    move-result-object p2

    .line 124
    if-eqz p2, :cond_7

    .line 126
    new-instance v0, Landroidx/compose/material3/cd;

    .line 128
    invoke-direct {v0, p0, p1, p3}, Landroidx/compose/material3/cd;-><init>(Landroidx/compose/material3/dd;Landroidx/compose/material3/qb0;I)V

    .line 131
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 133
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 136
    :cond_7
    return-void
.end method

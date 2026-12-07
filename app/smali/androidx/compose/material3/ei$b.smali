.class final Landroidx/compose/material3/ei$b;
.super Ljava/lang/Object;
.source "IconButton.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ei;->X(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt$SurfaceIconToggleButton$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,935:1\n70#2:936\n68#2,8:937\n77#2:975\n79#3,6:945\n86#3,3:960\n89#3,2:969\n93#3:974\n347#4,9:951\n356#4,3:971\n4206#5,6:963\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt$SurfaceIconToggleButton$2\n*L\n741#1:936\n741#1:937,8\n741#1:975\n741#1:945,6\n741#1:960,3\n741#1:969,2\n741#1:974\n741#1:951,9\n741#1:971,3\n741#1:963,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt$SurfaceIconToggleButton$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,935:1\n70#2:936\n68#2,8:937\n77#2:975\n79#3,6:945\n86#3,3:960\n89#3,2:969\n93#3:974\n347#4,9:951\n356#4,3:971\n4206#5,6:963\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt$SurfaceIconToggleButton$2\n*L\n741#1:936\n741#1:937,8\n741#1:975\n741#1:945,6\n741#1:960,3\n741#1:969,2\n741#1:974\n741#1:951,9\n741#1:971,3\n741#1:963,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ei$b;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 9
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v3

    .line 11
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 13
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_7

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material3.SurfaceIconToggleButton.<anonymous> (IconButton.kt:740)"

    .line 27
    const v1, 0x58ee8afe

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p2, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    sget-object v0, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-static {v0, v3, v2, v1}, Landroidx/compose/material3/kh;->S(Landroidx/compose/material3/kh;IILjava/lang/Object;)J

    .line 42
    move-result-wide v4

    .line 43
    invoke-static {p2, v4, v5}, Landroidx/compose/foundation/layout/u9;->x(Landroidx/compose/ui/g0;J)Landroidx/compose/ui/g0;

    .line 46
    move-result-object p2

    .line 47
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 49
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 52
    move-result-object v0

    .line 53
    iget-object v2, p0, Landroidx/compose/material3/ei$b;->a:Lkotlin/jvm/functions/Function2;

    .line 55
    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 58
    move-result-object v0

    .line 59
    invoke-static {p1, v3}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 62
    move-result v4

    .line 63
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 66
    move-result-object v5

    .line 67
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 70
    move-result-object p2

    .line 71
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 73
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 76
    move-result-object v7

    .line 77
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 80
    move-result-object v8

    .line 81
    if-eqz v8, :cond_6

    .line 83
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 86
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_2

    .line 92
    invoke-interface {p1, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 99
    :goto_1
    invoke-static {v6, p1, v0, p1, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 102
    move-result-object v0

    .line 103
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 106
    move-result v1

    .line 107
    if-nez v1, :cond_3

    .line 109
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 112
    move-result-object v1

    .line 113
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    move-result-object v5

    .line 117
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    move-result v1

    .line 121
    if-nez v1, :cond_4

    .line 123
    :cond_3
    invoke-static {v4, p1, v4, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 126
    :cond_4
    invoke-static {v6, p1, p2, v3}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 129
    move-result-object p2

    .line 130
    invoke-static {v2, p1, p2}, Landroidx/compose/material/sb;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;Ljava/lang/Integer;)Z

    .line 133
    move-result p1

    .line 134
    if-eqz p1, :cond_5

    .line 136
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 139
    :cond_5
    return-void

    .line 140
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 143
    throw v1

    .line 144
    :cond_7
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 147
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ei$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

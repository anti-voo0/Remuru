.class final Landroidx/compose/material3/pc$b;
.super Ljava/lang/Object;
.source "AppBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/pc;->a(Landroidx/compose/material3/iy;Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$actionsRow$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,3517:1\n99#2:3518\n95#2,10:3519\n106#2:3559\n79#3,6:3529\n86#3,3:3544\n89#3,2:3553\n93#3:3558\n347#4,9:3535\n356#4,3:3555\n4206#5,6:3547\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$actionsRow$1\n*L\n2538#1:3518\n2538#1:3519,10\n2538#1:3559\n2538#1:3529,6\n2538#1:3544,3\n2538#1:3553,2\n2538#1:3558\n2538#1:3535,9\n2538#1:3555,3\n2538#1:3547,6\n*E\n"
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
        "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$actionsRow$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,3517:1\n99#2:3518\n95#2,10:3519\n106#2:3559\n79#3,6:3529\n86#3,3:3544\n89#3,2:3553\n93#3:3558\n347#4,9:3535\n356#4,3:3555\n4206#5,6:3547\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$actionsRow$1\n*L\n2538#1:3518\n2538#1:3519,10\n2538#1:3559\n2538#1:3529,6\n2538#1:3544,3\n2538#1:3553,2\n2538#1:3558\n2538#1:3535,9\n2538#1:3555,3\n2538#1:3547,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/iy;


# direct methods
.method constructor <init>(Landroidx/compose/material3/iy;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/pc$b;->a:Landroidx/compose/material3/iy;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 7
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
    const/4 v2, 0x0

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 12
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_7

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.material3.DefaultSingleRowTopAppBarOverride.SingleRowTopAppBar.<anonymous> (AppBar.kt:2537)"

    .line 26
    const v1, -0x62e0c0ee

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    sget-object p2, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 35
    invoke-virtual {p2}, Landroidx/compose/foundation/layout/t;->o()Landroidx/compose/foundation/layout/t$e;

    .line 38
    move-result-object p2

    .line 39
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 41
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 44
    move-result-object v0

    .line 45
    iget-object v1, p0, Landroidx/compose/material3/pc$b;->a:Landroidx/compose/material3/iy;

    .line 47
    invoke-virtual {v1}, Landroidx/compose/material3/iy;->a()Lkotlin/jvm/functions/Function3;

    .line 50
    move-result-object v1

    .line 51
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 53
    const/16 v4, 0x36

    .line 55
    invoke-static {p2, v0, p1, v4}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 58
    move-result-object p2

    .line 59
    invoke-static {p1, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 62
    move-result v0

    .line 63
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 66
    move-result-object v2

    .line 67
    invoke-static {p1, v3}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 70
    move-result-object v3

    .line 71
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 73
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 76
    move-result-object v5

    .line 77
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 80
    move-result-object v6

    .line 81
    if-eqz v6, :cond_6

    .line 83
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 86
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_2

    .line 92
    invoke-interface {p1, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 99
    :goto_1
    invoke-static {v4, p1, p2, p1, v2}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 102
    move-result-object p2

    .line 103
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 106
    move-result v2

    .line 107
    if-nez v2, :cond_3

    .line 109
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 112
    move-result-object v2

    .line 113
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    move-result-object v5

    .line 117
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    move-result v2

    .line 121
    if-nez v2, :cond_4

    .line 123
    :cond_3
    invoke-static {v0, p1, v0, p2}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 126
    :cond_4
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 129
    move-result-object p2

    .line 130
    invoke-static {p1, v3, p2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 133
    sget-object p2, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 135
    const/4 v0, 0x6

    .line 136
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 139
    move-result-object v0

    .line 140
    invoke-interface {v1, p2, p1, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->y()V

    .line 146
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 149
    move-result p1

    .line 150
    if-eqz p1, :cond_5

    .line 152
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 155
    :cond_5
    return-void

    .line 156
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 159
    const/4 p1, 0x0

    .line 160
    throw p1

    .line 161
    :cond_7
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 164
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/pc$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

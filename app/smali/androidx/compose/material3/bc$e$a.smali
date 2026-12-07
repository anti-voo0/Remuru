.class final Landroidx/compose/material3/bc$e$a;
.super Ljava/lang/Object;
.source "WideNavigationRail.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/bc$e;->d(Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nWideNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$7$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1263:1\n70#2:1264\n67#2,9:1265\n77#2:1304\n79#3,6:1274\n86#3,3:1289\n89#3,2:1298\n93#3:1303\n347#4,9:1280\n356#4,3:1300\n4206#5,6:1292\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$7$1$1\n*L\n627#1:1264\n627#1:1265,9\n627#1:1304\n627#1:1274,6\n627#1:1289,3\n627#1:1298,2\n627#1:1303\n627#1:1280,9\n627#1:1300,3\n627#1:1292,6\n*E\n"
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
        "SMAP\nWideNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$7$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1263:1\n70#2:1264\n67#2,9:1265\n77#2:1304\n79#3,6:1274\n86#3,3:1289\n89#3,2:1298\n93#3:1303\n347#4,9:1280\n356#4,3:1300\n4206#5,6:1292\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$7$1$1\n*L\n627#1:1264\n627#1:1265,9\n627#1:1304\n627#1:1274,6\n627#1:1289,3\n627#1:1298,2\n627#1:1303\n627#1:1280,9\n627#1:1300,3\n627#1:1292,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/bm;


# direct methods
.method constructor <init>(Landroidx/compose/material3/bm;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/bc$e$a;->a:Landroidx/compose/material3/bm;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 11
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
    if-eqz v0, :cond_8

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.material3.DefaultModalWideNavigationRailOverride.ModalWideNavigationRail.<anonymous>.<anonymous>.<anonymous> (WideNavigationRail.kt:626)"

    .line 26
    const v1, 0xc72a91d

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 35
    iget-object p2, p0, Landroidx/compose/material3/bc$e$a;->a:Landroidx/compose/material3/bm;

    .line 37
    invoke-virtual {p2}, Landroidx/compose/material3/bm;->e()F

    .line 40
    move-result v6

    .line 41
    const/4 v7, 0x0

    .line 42
    const/4 v8, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    const/16 v9, 0xd

    .line 46
    const/4 v10, 0x0

    .line 47
    invoke-static/range {v4 .. v10}, Landroidx/compose/foundation/layout/d8;->w(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 50
    move-result-object p2

    .line 51
    iget-object v0, p0, Landroidx/compose/material3/bc$e$a;->a:Landroidx/compose/material3/bm;

    .line 53
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 55
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 58
    move-result-object v1

    .line 59
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 62
    move-result-object v1

    .line 63
    invoke-static {p1, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 66
    move-result v3

    .line 67
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 70
    move-result-object v4

    .line 71
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 74
    move-result-object p2

    .line 75
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 77
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 80
    move-result-object v6

    .line 81
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 84
    move-result-object v7

    .line 85
    if-eqz v7, :cond_7

    .line 87
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 90
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 93
    move-result v7

    .line 94
    if-eqz v7, :cond_2

    .line 96
    invoke-interface {p1, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 99
    goto :goto_1

    .line 100
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 103
    :goto_1
    invoke-static {v5, p1, v1, p1, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 106
    move-result-object v1

    .line 107
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 110
    move-result v4

    .line 111
    if-nez v4, :cond_3

    .line 113
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 116
    move-result-object v4

    .line 117
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    move-result-object v6

    .line 121
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    move-result v4

    .line 125
    if-nez v4, :cond_4

    .line 127
    :cond_3
    invoke-static {v3, p1, v3, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 130
    :cond_4
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 133
    move-result-object v1

    .line 134
    invoke-static {p1, p2, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 137
    invoke-virtual {v0}, Landroidx/compose/material3/bm;->h()Lkotlin/jvm/functions/Function2;

    .line 140
    move-result-object p2

    .line 141
    if-nez p2, :cond_5

    .line 143
    const p2, -0x610646ca

    .line 146
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 149
    :goto_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 152
    goto :goto_3

    .line 153
    :cond_5
    const v0, -0x7f0033d5

    .line 156
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 159
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    move-result-object v0

    .line 163
    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    goto :goto_2

    .line 167
    :goto_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->y()V

    .line 170
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 173
    move-result p1

    .line 174
    if-eqz p1, :cond_6

    .line 176
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 179
    :cond_6
    return-void

    .line 180
    :cond_7
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 183
    const/4 p1, 0x0

    .line 184
    throw p1

    .line 185
    :cond_8
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 188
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/bc$e$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

.class final Landroidx/compose/material3/i90$a;
.super Ljava/lang/Object;
.source "Tooltip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i90;->m(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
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
    value = "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$PlainTooltip$4\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n70#2:1655\n67#2,9:1656\n77#2:1695\n79#3,6:1665\n86#3,3:1680\n89#3,2:1689\n93#3:1694\n347#4,9:1671\n356#4,3:1691\n4206#5,6:1683\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$PlainTooltip$4\n*L\n463#1:1655\n463#1:1656,9\n463#1:1695\n463#1:1665,6\n463#1:1680,3\n463#1:1689,2\n463#1:1694\n463#1:1671,9\n463#1:1691,3\n463#1:1683,6\n*E\n"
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
        "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$PlainTooltip$4\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n70#2:1655\n67#2,9:1656\n77#2:1695\n79#3,6:1665\n86#3,3:1680\n89#3,2:1689\n93#3:1694\n347#4,9:1671\n356#4,3:1691\n4206#5,6:1683\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$PlainTooltip$4\n*L\n463#1:1655\n463#1:1656,9\n463#1:1695\n463#1:1665,6\n463#1:1680,3\n463#1:1689,2\n463#1:1694\n463#1:1671,9\n463#1:1691,3\n463#1:1683,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:F

.field final synthetic b:J

.field final synthetic c:Lkotlin/jvm/functions/Function2;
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
.method constructor <init>(FJLkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FJ",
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
    iput p1, p0, Landroidx/compose/material3/i90$a;->a:F

    .line 3
    iput-wide p2, p0, Landroidx/compose/material3/i90$a;->b:J

    .line 5
    iput-object p4, p0, Landroidx/compose/material3/i90$a;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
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
    if-eqz v0, :cond_7

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.kt:462)"

    .line 26
    const v1, -0x5dd15193

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 35
    invoke-static {}, Landroidx/compose/material3/i90;->O()F

    .line 38
    move-result v5

    .line 39
    invoke-static {}, Landroidx/compose/material3/i90;->N()F

    .line 42
    move-result v6

    .line 43
    iget v7, p0, Landroidx/compose/material3/i90$a;->a:F

    .line 45
    const/4 v10, 0x0

    .line 46
    const/4 v8, 0x0

    .line 47
    const/16 v9, 0x8

    .line 49
    invoke-static/range {v4 .. v10}, Landroidx/compose/foundation/layout/u9;->A(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 52
    move-result-object p2

    .line 53
    invoke-static {}, Landroidx/compose/material3/i90;->K()Landroidx/compose/foundation/layout/g8;

    .line 56
    move-result-object v0

    .line 57
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/d8;->q(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;

    .line 60
    move-result-object p2

    .line 61
    iget-wide v0, p0, Landroidx/compose/material3/i90$a;->b:J

    .line 63
    iget-object v3, p0, Landroidx/compose/material3/i90$a;->c:Lkotlin/jvm/functions/Function2;

    .line 65
    sget-object v4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 67
    invoke-virtual {v4}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 70
    move-result-object v4

    .line 71
    invoke-static {v4, v2}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 74
    move-result-object v4

    .line 75
    invoke-static {p1, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 78
    move-result v2

    .line 79
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 82
    move-result-object v5

    .line 83
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 86
    move-result-object p2

    .line 87
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 89
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 92
    move-result-object v7

    .line 93
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 96
    move-result-object v8

    .line 97
    if-eqz v8, :cond_6

    .line 99
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 102
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 105
    move-result v8

    .line 106
    if-eqz v8, :cond_2

    .line 108
    invoke-interface {p1, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 111
    goto :goto_1

    .line 112
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 115
    :goto_1
    invoke-static {v6, p1, v4, p1, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 118
    move-result-object v4

    .line 119
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 122
    move-result v5

    .line 123
    if-nez v5, :cond_3

    .line 125
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 128
    move-result-object v5

    .line 129
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    move-result-object v7

    .line 133
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    move-result v5

    .line 137
    if-nez v5, :cond_4

    .line 139
    :cond_3
    invoke-static {v2, p1, v2, v4}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 142
    :cond_4
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 145
    move-result-object v2

    .line 146
    invoke-static {p1, p2, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 149
    sget-object p2, Lc0/a2;->a:Lc0/a2;

    .line 151
    invoke-virtual {p2}, Lc0/a2;->d()Lc0/f3;

    .line 154
    move-result-object p2

    .line 155
    const/4 v2, 0x6

    .line 156
    invoke-static {p2, p1, v2}, Landroidx/compose/material3/ma0;->e(Lc0/f3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;

    .line 159
    move-result-object p2

    .line 160
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 163
    move-result-object v2

    .line 164
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v2, v0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 171
    move-result-object v0

    .line 172
    invoke-static {}, Landroidx/compose/material3/q50;->I()Landroidx/compose/runtime/g6;

    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v1, p2}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 179
    move-result-object p2

    .line 180
    filled-new-array {v0, p2}, [Landroidx/compose/runtime/h6;

    .line 183
    move-result-object p2

    .line 184
    sget v0, Landroidx/compose/runtime/h6;->i:I

    .line 186
    invoke-static {p2, v3, p1, v0}, Landroidx/compose/runtime/y0;->g([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 189
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->y()V

    .line 192
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 195
    move-result p1

    .line 196
    if-eqz p1, :cond_5

    .line 198
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 201
    :cond_5
    return-void

    .line 202
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 205
    const/4 p1, 0x0

    .line 206
    throw p1

    .line 207
    :cond_7
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 210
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/i90$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

.class final Landroidx/compose/material3/ck$a;
.super Ljava/lang/Object;
.source "Menu.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ck;->d(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuContent$2\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n87#2:536\n84#2,9:537\n94#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuContent$2\n*L\n407#1:536\n407#1:537,9\n407#1:576\n407#1:546,6\n407#1:561,3\n407#1:570,2\n407#1:575\n407#1:552,9\n407#1:572,3\n407#1:564,6\n*E\n"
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
        "SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuContent$2\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n87#2:536\n84#2,9:537\n94#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuContent$2\n*L\n407#1:536\n407#1:537,9\n407#1:576\n407#1:546,6\n407#1:561,3\n407#1:570,2\n407#1:575\n407#1:552,9\n407#1:572,3\n407#1:564,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/ui/g0;

.field final synthetic b:Landroidx/compose/foundation/m6;

.field final synthetic c:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/layout/s0;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;Lkotlin/jvm/functions/Function3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/m6;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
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
    iput-object p1, p0, Landroidx/compose/material3/ck$a;->a:Landroidx/compose/ui/g0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/ck$a;->b:Landroidx/compose/foundation/m6;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/ck$a;->c:Lkotlin/jvm/functions/Function3;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 12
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
    const/4 v3, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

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
    const-string v0, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:406)"

    .line 27
    const v1, -0x5739c786

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p2, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    iget-object p2, p0, Landroidx/compose/material3/ck$a;->a:Landroidx/compose/ui/g0;

    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-static {}, Landroidx/compose/material3/ck;->m()F

    .line 40
    move-result v1

    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-static {p2, v0, v1, v3, v4}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 45
    move-result-object p2

    .line 46
    sget-object v0, Landroidx/compose/foundation/layout/z6;->Max:Landroidx/compose/foundation/layout/z6;

    .line 48
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/x6;->d(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/z6;)Landroidx/compose/ui/g0;

    .line 51
    move-result-object v5

    .line 52
    iget-object v6, p0, Landroidx/compose/material3/ck$a;->b:Landroidx/compose/foundation/m6;

    .line 54
    const/4 v8, 0x0

    .line 55
    const/4 v9, 0x0

    .line 56
    const/4 v7, 0x0

    .line 57
    const/16 v10, 0xe

    .line 59
    const/4 v11, 0x0

    .line 60
    invoke-static/range {v5 .. v11}, Landroidx/compose/foundation/b6;->m(Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;ZLandroidx/compose/foundation/gestures/y2;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 63
    move-result-object p2

    .line 64
    iget-object v0, p0, Landroidx/compose/material3/ck$a;->c:Lkotlin/jvm/functions/Function3;

    .line 66
    sget-object v1, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 68
    invoke-virtual {v1}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 71
    move-result-object v1

    .line 72
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 74
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->u()Landroidx/compose/ui/e$b;

    .line 77
    move-result-object v3

    .line 78
    invoke-static {v1, v3, p1, v2}, Landroidx/compose/foundation/layout/p0;->b(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 81
    move-result-object v1

    .line 82
    invoke-static {p1, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 85
    move-result v2

    .line 86
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 89
    move-result-object v3

    .line 90
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 93
    move-result-object p2

    .line 94
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 96
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 99
    move-result-object v6

    .line 100
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 103
    move-result-object v7

    .line 104
    if-eqz v7, :cond_6

    .line 106
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 109
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_2

    .line 115
    invoke-interface {p1, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 118
    goto :goto_1

    .line 119
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 122
    :goto_1
    invoke-static {v5, p1, v1, p1, v3}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 125
    move-result-object v1

    .line 126
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 129
    move-result v3

    .line 130
    if-nez v3, :cond_3

    .line 132
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 135
    move-result-object v3

    .line 136
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 139
    move-result-object v4

    .line 140
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 143
    move-result v3

    .line 144
    if-nez v3, :cond_4

    .line 146
    :cond_3
    invoke-static {v2, p1, v2, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 149
    :cond_4
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 152
    move-result-object v1

    .line 153
    invoke-static {p1, p2, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 156
    sget-object p2, Landroidx/compose/foundation/layout/u0;->a:Landroidx/compose/foundation/layout/u0;

    .line 158
    const/4 v1, 0x6

    .line 159
    invoke-static {v1, v0, p2, p1}, Landroidx/compose/foundation/contextmenu/e0;->a(ILkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/u0;Landroidx/compose/runtime/h0;)Z

    .line 162
    move-result p1

    .line 163
    if-eqz p1, :cond_5

    .line 165
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 168
    :cond_5
    return-void

    .line 169
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 172
    throw v4

    .line 173
    :cond_7
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 176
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ck$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

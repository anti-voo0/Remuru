.class final Landroidx/compose/material3/qt$b;
.super Ljava/lang/Object;
.source "Scaffold.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/qt;->g(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bodyContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bodyContent$1$1\n*L\n163#1:365\n163#1:366,10\n163#1:406\n163#1:376,6\n163#1:391,3\n163#1:400,2\n163#1:405\n163#1:382,9\n163#1:402,3\n163#1:394,6\n*E\n"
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
        "SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bodyContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bodyContent$1$1\n*L\n163#1:365\n163#1:366,10\n163#1:406\n163#1:376,6\n163#1:391,3\n163#1:400,2\n163#1:405\n163#1:382,9\n163#1:402,3\n163#1:394,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/layout/g8;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/material3/qt$d;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/qt$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/g8;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/material3/qt$d;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/qt$b;->a:Lkotlin/jvm/functions/Function3;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/qt$b;->b:Landroidx/compose/material3/qt$d;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 8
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
    const-string v0, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:162)"

    .line 26
    const v1, -0x69e1890d

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget-object p2, p0, Landroidx/compose/material3/qt$b;->a:Lkotlin/jvm/functions/Function3;

    .line 35
    iget-object v0, p0, Landroidx/compose/material3/qt$b;->b:Landroidx/compose/material3/qt$d;

    .line 37
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 39
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 41
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 44
    move-result-object v3

    .line 45
    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 48
    move-result-object v3

    .line 49
    invoke-static {p1, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 52
    move-result v2

    .line 53
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 56
    move-result-object v4

    .line 57
    invoke-static {p1, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 60
    move-result-object v1

    .line 61
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 63
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 66
    move-result-object v6

    .line 67
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 70
    move-result-object v7

    .line 71
    if-eqz v7, :cond_6

    .line 73
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 76
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 79
    move-result v7

    .line 80
    if-eqz v7, :cond_2

    .line 82
    invoke-interface {p1, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 89
    :goto_1
    invoke-static {v5, p1, v3, p1, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 92
    move-result-object v3

    .line 93
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 96
    move-result v4

    .line 97
    if-nez v4, :cond_3

    .line 99
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 102
    move-result-object v4

    .line 103
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    move-result-object v6

    .line 107
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    move-result v4

    .line 111
    if-nez v4, :cond_4

    .line 113
    :cond_3
    invoke-static {v2, p1, v2, v3}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 116
    :cond_4
    const/4 v2, 0x6

    .line 117
    invoke-static {v5, p1, v1, v2}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 120
    move-result-object v1

    .line 121
    invoke-interface {p2, v0, p1, v1}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->y()V

    .line 127
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_5

    .line 133
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 136
    :cond_5
    return-void

    .line 137
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 140
    const/4 p1, 0x0

    .line 141
    throw p1

    .line 142
    :cond_7
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 145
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/qt$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

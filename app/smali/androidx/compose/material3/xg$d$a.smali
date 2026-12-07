.class final Landroidx/compose/material3/xg$d$a;
.super Ljava/lang/Object;
.source "FloatingActionButton.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/xg$d;->d(Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$FloatingActionButton$3$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,815:1\n70#2:816\n68#2,8:817\n77#2:855\n79#3,6:825\n86#3,3:840\n89#3,2:849\n93#3:854\n347#4,9:831\n356#4,3:851\n4206#5,6:843\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$FloatingActionButton$3$1\n*L\n160#1:816\n160#1:817,8\n160#1:855\n160#1:825,6\n160#1:840,3\n160#1:849,2\n160#1:854\n160#1:831,9\n160#1:851,3\n160#1:843,6\n*E\n"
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
        "SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$FloatingActionButton$3$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,815:1\n70#2:816\n68#2,8:817\n77#2:855\n79#3,6:825\n86#3,3:840\n89#3,2:849\n93#3:854\n347#4,9:831\n356#4,3:851\n4206#5,6:843\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$FloatingActionButton$3$1\n*L\n160#1:816\n160#1:817,8\n160#1:855\n160#1:825,6\n160#1:840,3\n160#1:849,2\n160#1:854\n160#1:831,9\n160#1:851,3\n160#1:843,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:F

.field final synthetic b:F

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
.method constructor <init>(FFLkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF",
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
    iput p1, p0, Landroidx/compose/material3/xg$d$a;->a:F

    .line 3
    iput p2, p0, Landroidx/compose/material3/xg$d$a;->b:F

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/xg$d$a;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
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
    const-string v0, "androidx.compose.material3.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:159)"

    .line 26
    const v1, -0x6957d1e1

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 35
    iget v0, p0, Landroidx/compose/material3/xg$d$a;->a:F

    .line 37
    iget v1, p0, Landroidx/compose/material3/xg$d$a;->b:F

    .line 39
    invoke-static {p2, v0, v1}, Landroidx/compose/foundation/layout/u9;->a(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 42
    move-result-object p2

    .line 43
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 45
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 48
    move-result-object v0

    .line 49
    iget-object v1, p0, Landroidx/compose/material3/xg$d$a;->c:Lkotlin/jvm/functions/Function2;

    .line 51
    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 54
    move-result-object v0

    .line 55
    invoke-static {p1, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 58
    move-result v3

    .line 59
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 62
    move-result-object v4

    .line 63
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 66
    move-result-object p2

    .line 67
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 69
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 72
    move-result-object v6

    .line 73
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 76
    move-result-object v7

    .line 77
    if-eqz v7, :cond_6

    .line 79
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 82
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_2

    .line 88
    invoke-interface {p1, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 95
    :goto_1
    invoke-static {v5, p1, v0, p1, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 98
    move-result-object v0

    .line 99
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 102
    move-result v4

    .line 103
    if-nez v4, :cond_3

    .line 105
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 108
    move-result-object v4

    .line 109
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    move-result-object v6

    .line 113
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    move-result v4

    .line 117
    if-nez v4, :cond_4

    .line 119
    :cond_3
    invoke-static {v3, p1, v3, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 122
    :cond_4
    invoke-static {v5, p1, p2, v2}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 125
    move-result-object p2

    .line 126
    invoke-static {v1, p1, p2}, Landroidx/compose/material/sb;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;Ljava/lang/Integer;)Z

    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_5

    .line 132
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 135
    :cond_5
    return-void

    .line 136
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 139
    const/4 p1, 0x0

    .line 140
    throw p1

    .line 141
    :cond_7
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 144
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/xg$d$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

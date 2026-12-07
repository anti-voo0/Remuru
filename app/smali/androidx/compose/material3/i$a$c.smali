.class final Landroidx/compose/material3/i$a$c;
.super Ljava/lang/Object;
.source "AlertDialog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i$a;->d(Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$3$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$3$1\n*L\n350#1:514\n350#1:515,9\n350#1:554\n350#1:524,6\n350#1:539,3\n350#1:548,2\n350#1:553\n350#1:530,9\n350#1:550,3\n350#1:542,6\n*E\n"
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
        "SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$3$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$3$1\n*L\n350#1:514\n350#1:515,9\n350#1:554\n350#1:524,6\n350#1:539,3\n350#1:548,2\n350#1:553\n350#1:530,9\n350#1:550,3\n350#1:542,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/layout/s0;

.field final synthetic b:Lkotlin/jvm/functions/Function2;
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
.method constructor <init>(Landroidx/compose/foundation/layout/s0;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/s0;",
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
    iput-object p1, p0, Landroidx/compose/material3/i$a$c;->a:Landroidx/compose/foundation/layout/s0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/i$a$c;->b:Lkotlin/jvm/functions/Function2;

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
    const-string v0, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:349)"

    .line 26
    const v1, 0x2a0e58f2

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget-object p2, p0, Landroidx/compose/material3/i$a$c;->a:Landroidx/compose/foundation/layout/s0;

    .line 35
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 37
    const/high16 v1, 0x3f800000    # 1.0f

    .line 39
    invoke-interface {p2, v0, v1, v2}, Landroidx/compose/foundation/layout/s0;->g(Landroidx/compose/ui/g0;FZ)Landroidx/compose/ui/g0;

    .line 42
    move-result-object v0

    .line 43
    invoke-static {}, Landroidx/compose/material3/i;->v()Landroidx/compose/foundation/layout/g8;

    .line 46
    move-result-object v1

    .line 47
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/d8;->q(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;

    .line 50
    move-result-object v0

    .line 51
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 53
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->u()Landroidx/compose/ui/e$b;

    .line 56
    move-result-object v3

    .line 57
    invoke-interface {p2, v0, v3}, Landroidx/compose/foundation/layout/s0;->p(Landroidx/compose/ui/g0;Landroidx/compose/ui/e$b;)Landroidx/compose/ui/g0;

    .line 60
    move-result-object p2

    .line 61
    iget-object v0, p0, Landroidx/compose/material3/i$a$c;->b:Lkotlin/jvm/functions/Function2;

    .line 63
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 66
    move-result-object v1

    .line 67
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 70
    move-result-object v1

    .line 71
    invoke-static {p1, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 74
    move-result v3

    .line 75
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 78
    move-result-object v4

    .line 79
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 82
    move-result-object p2

    .line 83
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 85
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 88
    move-result-object v6

    .line 89
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 92
    move-result-object v7

    .line 93
    if-eqz v7, :cond_6

    .line 95
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 98
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 101
    move-result v7

    .line 102
    if-eqz v7, :cond_2

    .line 104
    invoke-interface {p1, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 107
    goto :goto_1

    .line 108
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 111
    :goto_1
    invoke-static {v5, p1, v1, p1, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 114
    move-result-object v1

    .line 115
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 118
    move-result v4

    .line 119
    if-nez v4, :cond_3

    .line 121
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 124
    move-result-object v4

    .line 125
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    move-result-object v6

    .line 129
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    move-result v4

    .line 133
    if-nez v4, :cond_4

    .line 135
    :cond_3
    invoke-static {v3, p1, v3, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 138
    :cond_4
    invoke-static {v5, p1, p2, v2}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 141
    move-result-object p2

    .line 142
    invoke-static {v0, p1, p2}, Landroidx/compose/material/sb;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;Ljava/lang/Integer;)Z

    .line 145
    move-result p1

    .line 146
    if-eqz p1, :cond_5

    .line 148
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 151
    :cond_5
    return-void

    .line 152
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 155
    const/4 p1, 0x0

    .line 156
    throw p1

    .line 157
    :cond_7
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 160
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/i$a$c;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

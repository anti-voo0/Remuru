.class final Landroidx/compose/material3/internal/c1$c;
.super Ljava/lang/Object;
.source "BasicTooltip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/internal/c1;->n(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt$TooltipPopup$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,462:1\n1282#2,6:463\n70#3:469\n67#3,9:470\n77#3:509\n79#4,6:479\n86#4,3:494\n89#4,2:503\n93#4:508\n347#5,9:485\n356#5,3:505\n4206#6,6:497\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt$TooltipPopup$2\n*L\n189#1:463,6\n187#1:469\n187#1:470,9\n187#1:509\n187#1:479,6\n187#1:494,3\n187#1:503,2\n187#1:508\n187#1:485,9\n187#1:505,3\n187#1:497,6\n*E\n"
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
        "SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt$TooltipPopup$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,462:1\n1282#2,6:463\n70#3:469\n67#3,9:470\n77#3:509\n79#4,6:479\n86#4,3:494\n89#4,2:503\n93#4:508\n347#5,9:485\n356#5,3:505\n4206#6,6:497\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt$TooltipPopup$2\n*L\n189#1:463,6\n187#1:469\n187#1:470,9\n187#1:509\n187#1:479,6\n187#1:494,3\n187#1:503,2\n187#1:508\n187#1:485,9\n187#1:505,3\n187#1:497,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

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
.method constructor <init>(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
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
    iput-object p1, p0, Landroidx/compose/material3/internal/c1$c;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/internal/c1$c;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static synthetic d(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/internal/c1$c;->h(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/k;->b:Landroidx/compose/ui/semantics/k$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/semantics/k;->a()I

    .line 9
    move-result v0

    .line 10
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->O1(Landroidx/compose/ui/semantics/k0;I)V

    .line 13
    invoke-static {p1, p0}, Landroidx/compose/ui/semantics/h0;->Q1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method


# virtual methods
.method public final e(Landroidx/compose/runtime/h0;I)V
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
    if-eqz v0, :cond_9

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material3.internal.TooltipPopup.<anonymous> (BasicTooltip.kt:186)"

    .line 27
    const v1, -0x4cc0d43c

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p2, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    iget-object v0, p0, Landroidx/compose/material3/internal/c1$c;->a:Ljava/lang/String;

    .line 38
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 41
    move-result v0

    .line 42
    iget-object v1, p0, Landroidx/compose/material3/internal/c1$c;->a:Ljava/lang/String;

    .line 44
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 47
    move-result-object v4

    .line 48
    if-nez v0, :cond_2

    .line 50
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 52
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 55
    move-result-object v0

    .line 56
    if-ne v4, v0, :cond_3

    .line 58
    :cond_2
    new-instance v4, Landroidx/compose/material3/internal/d1;

    .line 60
    invoke-direct {v4, v1}, Landroidx/compose/material3/internal/d1;-><init>(Ljava/lang/String;)V

    .line 63
    invoke-interface {p1, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 66
    :cond_3
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 68
    const/4 v0, 0x0

    .line 69
    invoke-static {p2, v3, v4, v2, v0}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 72
    move-result-object p2

    .line 73
    iget-object v1, p0, Landroidx/compose/material3/internal/c1$c;->b:Lkotlin/jvm/functions/Function2;

    .line 75
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 77
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 80
    move-result-object v2

    .line 81
    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 84
    move-result-object v2

    .line 85
    invoke-static {p1, v3}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 88
    move-result v4

    .line 89
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 92
    move-result-object v5

    .line 93
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 96
    move-result-object p2

    .line 97
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 99
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 102
    move-result-object v7

    .line 103
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 106
    move-result-object v8

    .line 107
    if-eqz v8, :cond_8

    .line 109
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 112
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_4

    .line 118
    invoke-interface {p1, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 121
    goto :goto_1

    .line 122
    :cond_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 125
    :goto_1
    invoke-static {v6, p1, v2, p1, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 128
    move-result-object v0

    .line 129
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 132
    move-result v2

    .line 133
    if-nez v2, :cond_5

    .line 135
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 138
    move-result-object v2

    .line 139
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    move-result-object v5

    .line 143
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    move-result v2

    .line 147
    if-nez v2, :cond_6

    .line 149
    :cond_5
    invoke-static {v4, p1, v4, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 152
    :cond_6
    invoke-static {v6, p1, p2, v3}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 155
    move-result-object p2

    .line 156
    invoke-static {v1, p1, p2}, Landroidx/compose/material/sb;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;Ljava/lang/Integer;)Z

    .line 159
    move-result p1

    .line 160
    if-eqz p1, :cond_7

    .line 162
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 165
    :cond_7
    return-void

    .line 166
    :cond_8
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 169
    throw v0

    .line 170
    :cond_9
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 173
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/c1$c;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

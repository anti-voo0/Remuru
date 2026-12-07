.class final Landroidx/compose/material3/x5$a$b;
.super Ljava/lang/Object;
.source "Chip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/x5$a;->d(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/animation/q;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2969:1\n70#2:2970\n66#2,10:2971\n77#2:3011\n79#3,6:2981\n86#3,3:2996\n89#3,2:3005\n93#3:3010\n347#4,9:2987\n356#4,3:3007\n4206#5,6:2999\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$3\n*L\n2189#1:2970\n2189#1:2971,10\n2189#1:3011\n2189#1:2981,6\n2189#1:2996,3\n2189#1:3005,2\n2189#1:3010\n2189#1:2987,9\n2189#1:3007,3\n2189#1:2999,6\n*E\n"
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
        "SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2969:1\n70#2:2970\n66#2,10:2971\n77#2:3011\n79#3,6:2981\n86#3,3:2996\n89#3,2:3005\n93#3:3010\n347#4,9:2987\n356#4,3:3007\n4206#5,6:2999\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$3\n*L\n2189#1:2970\n2189#1:2971,10\n2189#1:3011\n2189#1:2981,6\n2189#1:2996,3\n2189#1:3005,2\n2189#1:3010\n2189#1:2987,9\n2189#1:3007,3\n2189#1:2999,6\n*E\n"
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

.field final synthetic b:J


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;J)V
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
            ">;J)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/x5$a$b;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iput-wide p2, p0, Landroidx/compose/material3/x5$a$b;->b:J

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/q;Landroidx/compose/runtime/h0;I)V
    .locals 7
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const-string p1, "androidx.compose.material3.AnimatingChipContent.<anonymous>.<anonymous>.<anonymous> (Chip.kt:2183)"

    .line 9
    const v0, 0x718fd7d0

    .line 12
    const/4 v1, -0x1

    .line 13
    invoke-static {v0, p3, v1, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    iget-object p1, p0, Landroidx/compose/material3/x5$a$b;->a:Lkotlin/jvm/functions/Function2;

    .line 18
    iget-wide v0, p0, Landroidx/compose/material3/x5$a$b;->b:J

    .line 20
    const/4 p3, 0x0

    .line 21
    invoke-static {p1, v0, v1, p2, p3}, Landroidx/compose/material3/x5;->c0(Lkotlin/jvm/functions/Function2;JLandroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function2;

    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1, p2, p3}, Landroidx/compose/material3/x5;->b0(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 28
    move-result-object p1

    .line 29
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 37
    invoke-static {v0, p3}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {p2, p3}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 44
    move-result v2

    .line 45
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 48
    move-result-object v3

    .line 49
    invoke-static {p2, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 52
    move-result-object v1

    .line 53
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 55
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 58
    move-result-object v5

    .line 59
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 62
    move-result-object v6

    .line 63
    if-eqz v6, :cond_6

    .line 65
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->A()V

    .line 68
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_1

    .line 74
    invoke-interface {p2, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 77
    goto :goto_0

    .line 78
    :cond_1
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->v()V

    .line 81
    :goto_0
    invoke-static {v4, p2, v0, p2, v3}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 84
    move-result-object v0

    .line 85
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 88
    move-result v3

    .line 89
    if-nez v3, :cond_2

    .line 91
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 94
    move-result-object v3

    .line 95
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    move-result-object v5

    .line 99
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    move-result v3

    .line 103
    if-nez v3, :cond_3

    .line 105
    :cond_2
    invoke-static {v2, p2, v2, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 108
    :cond_3
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 111
    move-result-object v0

    .line 112
    invoke-static {p2, v1, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 115
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 118
    move-result-object p1

    .line 119
    check-cast p1, Lkotlin/jvm/functions/Function2;

    .line 121
    if-nez p1, :cond_4

    .line 123
    const p1, -0x7d46ab11

    .line 126
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 129
    :goto_1
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 132
    goto :goto_2

    .line 133
    :cond_4
    const v0, -0x148eaaae

    .line 136
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 139
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    move-result-object p3

    .line 143
    invoke-interface {p1, p2, p3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    goto :goto_1

    .line 147
    :goto_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->y()V

    .line 150
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 153
    move-result p1

    .line 154
    if-eqz p1, :cond_5

    .line 156
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 159
    :cond_5
    return-void

    .line 160
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 163
    const/4 p1, 0x0

    .line 164
    throw p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/q;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/x5$a$b;->d(Landroidx/compose/animation/q;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method

.class final Landroidx/compose/material3/ic$a;
.super Ljava/lang/Object;
.source "ShortNavigationBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ic;->a(Landroidx/compose/material3/ey;Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/DefaultShortNavigationBarOverride$ShortNavigationBar$1\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,541:1\n79#2,6:542\n86#2,3:557\n89#2,2:566\n93#2:571\n347#3,9:548\n356#3,3:568\n4206#4,6:560\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/DefaultShortNavigationBarOverride$ShortNavigationBar$1\n*L\n125#1:542,6\n125#1:557,3\n125#1:566,2\n125#1:571\n125#1:548,9\n125#1:568,3\n125#1:560,6\n*E\n"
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
        "SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/DefaultShortNavigationBarOverride$ShortNavigationBar$1\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,541:1\n79#2,6:542\n86#2,3:557\n89#2,2:566\n93#2:571\n347#3,9:548\n356#3,3:568\n4206#4,6:560\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/DefaultShortNavigationBarOverride$ShortNavigationBar$1\n*L\n125#1:542,6\n125#1:557,3\n125#1:566,2\n125#1:571\n125#1:548,9\n125#1:568,3\n125#1:560,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/ey;


# direct methods
.method constructor <init>(Landroidx/compose/material3/ey;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ic$a;->a:Landroidx/compose/material3/ey;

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
    if-eqz v0, :cond_9

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material3.DefaultShortNavigationBarOverride.ShortNavigationBar.<anonymous> (ShortNavigationBar.kt:124)"

    .line 27
    const v1, 0xe14aee7

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p2, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    iget-object v0, p0, Landroidx/compose/material3/ic$a;->a:Landroidx/compose/material3/ey;

    .line 38
    invoke-virtual {v0}, Landroidx/compose/material3/ey;->f()Landroidx/compose/foundation/layout/qa;

    .line 41
    move-result-object v0

    .line 42
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/nb;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/qa;)Landroidx/compose/ui/g0;

    .line 45
    move-result-object p2

    .line 46
    sget-object v0, Lc0/k1;->a:Lc0/k1;

    .line 48
    invoke-virtual {v0}, Lc0/k1;->c()F

    .line 51
    move-result v0

    .line 52
    const/4 v1, 0x0

    .line 53
    const/4 v4, 0x0

    .line 54
    invoke-static {p2, v1, v0, v3, v4}, Landroidx/compose/foundation/layout/u9;->b(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 57
    move-result-object p2

    .line 58
    invoke-static {p2}, Landroidx/compose/foundation/selection/c;->b(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 61
    move-result-object p2

    .line 62
    iget-object v0, p0, Landroidx/compose/material3/ic$a;->a:Landroidx/compose/material3/ey;

    .line 64
    invoke-virtual {v0}, Landroidx/compose/material3/ey;->c()Lkotlin/jvm/functions/Function2;

    .line 67
    move-result-object v0

    .line 68
    iget-object v1, p0, Landroidx/compose/material3/ic$a;->a:Landroidx/compose/material3/ey;

    .line 70
    invoke-virtual {v1}, Landroidx/compose/material3/ey;->a()I

    .line 73
    move-result v1

    .line 74
    sget-object v3, Landroidx/compose/material3/vx;->b:Landroidx/compose/material3/vx$a;

    .line 76
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    invoke-static {}, Landroidx/compose/material3/vx;->b()I

    .line 82
    move-result v3

    .line 83
    if-ne v1, v3, :cond_2

    .line 85
    new-instance v1, Landroidx/compose/material3/xe;

    .line 87
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    invoke-static {}, Landroidx/compose/material3/vx;->a()I

    .line 94
    move-result v3

    .line 95
    if-ne v1, v3, :cond_8

    .line 97
    new-instance v1, Landroidx/compose/material3/q4;

    .line 99
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 102
    :goto_1
    invoke-static {p1, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 105
    move-result v3

    .line 106
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 109
    move-result-object v5

    .line 110
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 113
    move-result-object p2

    .line 114
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 116
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 119
    move-result-object v7

    .line 120
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 123
    move-result-object v8

    .line 124
    if-eqz v8, :cond_7

    .line 126
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 129
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 132
    move-result v4

    .line 133
    if-eqz v4, :cond_3

    .line 135
    invoke-interface {p1, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 138
    goto :goto_2

    .line 139
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 142
    :goto_2
    invoke-static {v6, p1, v1, p1, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 145
    move-result-object v1

    .line 146
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 149
    move-result v4

    .line 150
    if-nez v4, :cond_4

    .line 152
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 155
    move-result-object v4

    .line 156
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    move-result-object v5

    .line 160
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 163
    move-result v4

    .line 164
    if-nez v4, :cond_5

    .line 166
    :cond_4
    invoke-static {v3, p1, v3, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 169
    :cond_5
    invoke-static {v6, p1, p2, v2}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 172
    move-result-object p2

    .line 173
    invoke-static {v0, p1, p2}, Landroidx/compose/material/sb;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;Ljava/lang/Integer;)Z

    .line 176
    move-result p1

    .line 177
    if-eqz p1, :cond_6

    .line 179
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 182
    :cond_6
    return-void

    .line 183
    :cond_7
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 186
    throw v4

    .line 187
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 189
    const-string p2, "Invalid ItemsArrangement value."

    .line 191
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 194
    throw p1

    .line 195
    :cond_9
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 198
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ic$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

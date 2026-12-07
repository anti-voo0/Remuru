.class final Landroidx/compose/material3/gc$a;
.super Ljava/lang/Object;
.source "NavigationRail.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/gc;->a(Landroidx/compose/material3/jq;Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/DefaultNavigationRailOverride$NavigationRail$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,838:1\n1282#2,6:839\n87#3,6:845\n94#3:881\n79#4,6:851\n86#4,3:866\n89#4,2:875\n93#4:880\n347#5,9:857\n356#5,3:877\n4206#6,6:869\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/DefaultNavigationRailOverride$NavigationRail$1\n*L\n156#1:839,6\n150#1:845,6\n150#1:881\n150#1:851,6\n150#1:866,3\n150#1:875,2\n150#1:880\n150#1:857,9\n150#1:877,3\n150#1:869,6\n*E\n"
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
        "SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/DefaultNavigationRailOverride$NavigationRail$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,838:1\n1282#2,6:839\n87#3,6:845\n94#3:881\n79#4,6:851\n86#4,3:866\n89#4,2:875\n93#4:880\n347#5,9:857\n356#5,3:877\n4206#6,6:869\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/DefaultNavigationRailOverride$NavigationRail$1\n*L\n156#1:839,6\n150#1:845,6\n150#1:881\n150#1:851,6\n150#1:866,3\n150#1:875,2\n150#1:880\n150#1:857,9\n150#1:877,3\n150#1:869,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/jq;


# direct methods
.method constructor <init>(Landroidx/compose/material3/jq;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/gc$a;->a:Landroidx/compose/material3/jq;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static synthetic d(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/gc$a;->h(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Landroidx/compose/ui/semantics/h0;->m2(Landroidx/compose/ui/semantics/k0;Z)V

    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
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
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x2

    .line 6
    if-eq v0, v3, :cond_0

    .line 8
    move v0, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v1

    .line 11
    :goto_0
    and-int/lit8 v4, p2, 0x1

    .line 13
    invoke-interface {p1, v0, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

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
    const-string v0, "androidx.compose.material3.DefaultNavigationRailOverride.NavigationRail.<anonymous> (NavigationRail.kt:149)"

    .line 27
    const v4, -0x3d3ed533

    .line 30
    const/4 v5, -0x1

    .line 31
    invoke-static {v4, p2, v5, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    const/4 v0, 0x0

    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-static {p2, v0, v2, v4}, Landroidx/compose/foundation/layout/u9;->d(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object v5

    .line 42
    iget-object v6, p0, Landroidx/compose/material3/gc$a;->a:Landroidx/compose/material3/jq;

    .line 44
    invoke-virtual {v6}, Landroidx/compose/material3/jq;->f()Landroidx/compose/foundation/layout/qa;

    .line 47
    move-result-object v6

    .line 48
    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/nb;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/qa;)Landroidx/compose/ui/g0;

    .line 51
    move-result-object v5

    .line 52
    sget-object v6, Lc0/o1;->a:Lc0/o1;

    .line 54
    invoke-virtual {v6}, Lc0/o1;->f()F

    .line 57
    move-result v6

    .line 58
    invoke-static {v5, v6, v0, v3, v4}, Landroidx/compose/foundation/layout/u9;->D(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 61
    move-result-object v3

    .line 62
    invoke-static {}, Landroidx/compose/material3/gq;->D()F

    .line 65
    move-result v5

    .line 66
    invoke-static {v3, v0, v5, v2, v4}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, Landroidx/compose/foundation/selection/c;->b(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 73
    move-result-object v0

    .line 74
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 77
    move-result-object v3

    .line 78
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 80
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 83
    move-result-object v5

    .line 84
    if-ne v3, v5, :cond_2

    .line 86
    new-instance v3, Landroidx/compose/material3/fc;

    .line 88
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 91
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 94
    :cond_2
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 96
    invoke-static {v0, v1, v3, v2, v4}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 99
    move-result-object v0

    .line 100
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 102
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->m()Landroidx/compose/ui/e$b;

    .line 105
    move-result-object v2

    .line 106
    sget-object v3, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 108
    invoke-static {}, Landroidx/compose/material3/gq;->D()F

    .line 111
    move-result v5

    .line 112
    invoke-virtual {v3, v5}, Landroidx/compose/foundation/layout/t;->G(F)Landroidx/compose/foundation/layout/t$f;

    .line 115
    move-result-object v3

    .line 116
    iget-object v5, p0, Landroidx/compose/material3/gc$a;->a:Landroidx/compose/material3/jq;

    .line 118
    const/16 v6, 0x36

    .line 120
    invoke-static {v3, v2, p1, v6}, Landroidx/compose/foundation/layout/p0;->b(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 123
    move-result-object v2

    .line 124
    invoke-static {p1, v1}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 127
    move-result v1

    .line 128
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 131
    move-result-object v3

    .line 132
    invoke-static {p1, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 135
    move-result-object v0

    .line 136
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 138
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 141
    move-result-object v7

    .line 142
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 145
    move-result-object v8

    .line 146
    if-eqz v8, :cond_8

    .line 148
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 151
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 154
    move-result v4

    .line 155
    if-eqz v4, :cond_3

    .line 157
    invoke-interface {p1, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 160
    goto :goto_1

    .line 161
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 164
    :goto_1
    invoke-static {v6, p1, v2, p1, v3}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 167
    move-result-object v2

    .line 168
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 171
    move-result v3

    .line 172
    if-nez v3, :cond_4

    .line 174
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 177
    move-result-object v3

    .line 178
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 181
    move-result-object v4

    .line 182
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 185
    move-result v3

    .line 186
    if-nez v3, :cond_5

    .line 188
    :cond_4
    invoke-static {v1, p1, v1, v2}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 191
    :cond_5
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 194
    move-result-object v1

    .line 195
    invoke-static {p1, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 198
    sget-object v0, Landroidx/compose/foundation/layout/u0;->a:Landroidx/compose/foundation/layout/u0;

    .line 200
    invoke-virtual {v5}, Landroidx/compose/material3/jq;->d()Lkotlin/jvm/functions/Function3;

    .line 203
    move-result-object v1

    .line 204
    const/4 v2, 0x6

    .line 205
    if-eqz v1, :cond_6

    .line 207
    const v3, -0x20ae5f3a

    .line 210
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 213
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 216
    move-result-object v3

    .line 217
    invoke-interface {v1, v0, p1, v3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    invoke-static {}, Landroidx/compose/material3/gq;->w()F

    .line 223
    move-result v1

    .line 224
    invoke-static {p2, v1}, Landroidx/compose/foundation/layout/u9;->i(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 227
    move-result-object p2

    .line 228
    invoke-static {p2, p1, v2}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 231
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 234
    goto :goto_2

    .line 235
    :cond_6
    const p2, -0x20ac9901

    .line 238
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 241
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 244
    :goto_2
    invoke-virtual {v5}, Landroidx/compose/material3/jq;->b()Lkotlin/jvm/functions/Function3;

    .line 247
    move-result-object p2

    .line 248
    invoke-static {v2, p2, v0, p1}, Landroidx/compose/foundation/contextmenu/e0;->a(ILkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/u0;Landroidx/compose/runtime/h0;)Z

    .line 251
    move-result p1

    .line 252
    if-eqz p1, :cond_7

    .line 254
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 257
    :cond_7
    return-void

    .line 258
    :cond_8
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 261
    throw v4

    .line 262
    :cond_9
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 265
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/gc$a;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

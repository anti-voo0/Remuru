.class final Landroidx/compose/material3/nv$b$a;
.super Ljava/lang/Object;
.source "SearchBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/nv$b;->d(Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBar$1$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n66#2:2759\n87#3:2760\n84#3,9:2761\n94#3:2800\n79#4,6:2770\n86#4,3:2785\n89#4,2:2794\n93#4:2799\n347#5,9:2776\n356#5,3:2796\n4206#6,6:2788\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBar$1$1$1\n*L\n676#1:2759\n679#1:2760\n679#1:2761,9\n679#1:2800\n679#1:2770,6\n679#1:2785,3\n679#1:2794,2\n679#1:2799\n679#1:2776,9\n679#1:2796,3\n679#1:2788,6\n*E\n"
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
        "SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBar$1$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n66#2:2759\n87#3:2760\n84#3,9:2761\n94#3:2800\n79#4,6:2770\n86#4,3:2785\n89#4,2:2794\n93#4:2799\n347#5,9:2776\n356#5,3:2796\n4206#6,6:2788\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBar$1$1$1\n*L\n676#1:2759\n679#1:2760\n679#1:2761,9\n679#1:2800\n679#1:2770,6\n679#1:2785,3\n679#1:2794,2\n679#1:2799\n679#1:2776,9\n679#1:2796,3\n679#1:2788,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/tt;

.field final synthetic b:Lkotlin/jvm/functions/Function3;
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
.method constructor <init>(Landroidx/compose/material3/tt;Lkotlin/jvm/functions/Function3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/tt;",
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
    iput-object p1, p0, Landroidx/compose/material3/nv$b$a;->a:Landroidx/compose/material3/tt;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/nv$b$a;->b:Lkotlin/jvm/functions/Function3;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/q;Landroidx/compose/runtime/h0;I)V
    .locals 9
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
    const-string p1, "androidx.compose.material3.DockedSearchBar.<anonymous>.<anonymous>.<anonymous> (SearchBar.kt:674)"

    .line 9
    const v0, -0x48fd3681

    .line 12
    const/4 v1, -0x1

    .line 13
    invoke-static {v0, p3, v1, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    invoke-static {p2, p1}, Landroidx/compose/material3/zv;->a(Landroidx/compose/runtime/h0;I)F

    .line 20
    move-result p3

    .line 21
    const v0, 0x3f2aaaab

    .line 24
    mul-float/2addr p3, v0

    .line 25
    invoke-static {}, Landroidx/compose/material3/nv;->R0()F

    .line 28
    move-result v0

    .line 29
    invoke-static {v0}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 32
    move-result-object v0

    .line 33
    invoke-static {p3}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 36
    move-result-object v1

    .line 37
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->D(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroidx/compose/ui/unit/i;

    .line 43
    invoke-virtual {v0}, Landroidx/compose/ui/unit/i;->u()F

    .line 46
    move-result v0

    .line 47
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 49
    invoke-static {v1, v0, p3}, Landroidx/compose/foundation/layout/u9;->j(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 52
    move-result-object p3

    .line 53
    iget-object v0, p0, Landroidx/compose/material3/nv$b$a;->a:Landroidx/compose/material3/tt;

    .line 55
    iget-object v1, p0, Landroidx/compose/material3/nv$b$a;->b:Lkotlin/jvm/functions/Function3;

    .line 57
    sget-object v2, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 59
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 62
    move-result-object v2

    .line 63
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 65
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->u()Landroidx/compose/ui/e$b;

    .line 68
    move-result-object v3

    .line 69
    invoke-static {v2, v3, p2, p1}, Landroidx/compose/foundation/layout/p0;->b(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 72
    move-result-object v2

    .line 73
    invoke-static {p2, p1}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 76
    move-result p1

    .line 77
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 80
    move-result-object v3

    .line 81
    invoke-static {p2, p3}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 84
    move-result-object p3

    .line 85
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 87
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 90
    move-result-object v5

    .line 91
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 94
    move-result-object v6

    .line 95
    if-eqz v6, :cond_5

    .line 97
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->A()V

    .line 100
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_1

    .line 106
    invoke-interface {p2, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 109
    goto :goto_0

    .line 110
    :cond_1
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->v()V

    .line 113
    :goto_0
    invoke-static {v4, p2, v2, p2, v3}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 116
    move-result-object v2

    .line 117
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 120
    move-result v3

    .line 121
    if-nez v3, :cond_2

    .line 123
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 126
    move-result-object v3

    .line 127
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    move-result-object v5

    .line 131
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    move-result v3

    .line 135
    if-nez v3, :cond_3

    .line 137
    :cond_2
    invoke-static {p1, p2, p1, v2}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 140
    :cond_3
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 143
    move-result-object p1

    .line 144
    invoke-static {p2, p3, p1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 147
    sget-object p1, Landroidx/compose/foundation/layout/u0;->a:Landroidx/compose/foundation/layout/u0;

    .line 149
    invoke-virtual {v0}, Landroidx/compose/material3/tt;->b()J

    .line 152
    move-result-wide v4

    .line 153
    const/4 v2, 0x0

    .line 154
    const/4 v3, 0x0

    .line 155
    const/4 v7, 0x0

    .line 156
    const/4 v8, 0x3

    .line 157
    move-object v6, p2

    .line 158
    invoke-static/range {v2 .. v8}, Landroidx/compose/material3/od;->h(Landroidx/compose/ui/g0;FJLandroidx/compose/runtime/h0;II)V

    .line 161
    const/4 p2, 0x6

    .line 162
    invoke-static {p2, v1, p1, v6}, Landroidx/compose/foundation/contextmenu/e0;->a(ILkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/u0;Landroidx/compose/runtime/h0;)Z

    .line 165
    move-result p1

    .line 166
    if-eqz p1, :cond_4

    .line 168
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 171
    :cond_4
    return-void

    .line 172
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 175
    const/4 p1, 0x0

    .line 176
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/nv$b$a;->d(Landroidx/compose/animation/q;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method

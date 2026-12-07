.class public final Landroidx/compose/ui/spatial/h;
.super Ljava/lang/Object;
.source "RectListDebugger.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRectListDebugger.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebugger_androidKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,93:1\n124#2,6:94\n131#2,6:109\n138#2:117\n327#3,9:100\n336#3,2:115\n*S KotlinDebug\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebugger_androidKt\n*L\n41#1:94,6\n41#1:109,6\n41#1:117\n41#1:100,9\n41#1:115,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRectListDebugger.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebugger_androidKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,93:1\n124#2,6:94\n131#2,6:109\n138#2:117\n327#3,9:100\n336#3,2:115\n*S KotlinDebug\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebugger_androidKt\n*L\n41#1:94,6\n41#1:109,6\n41#1:117\n41#1:100,9\n41#1:115,2\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V
    .locals 7
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x69c
        key = 0x3891d537
        startOffset = 0x612
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    const v0, 0x3891d537

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v1, p3, 0x1

    .line 10
    const/4 v2, 0x2

    .line 11
    if-eqz v1, :cond_0

    .line 13
    or-int/lit8 v3, p2, 0x6

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    and-int/lit8 v3, p2, 0x6

    .line 18
    if-nez v3, :cond_2

    .line 20
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v3, v2

    .line 29
    :goto_0
    or-int/2addr v3, p2

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    move v3, p2

    .line 32
    :goto_1
    and-int/lit8 v4, v3, 0x3

    .line 34
    const/4 v5, 0x0

    .line 35
    if-eq v4, v2, :cond_3

    .line 37
    const/4 v2, 0x1

    .line 38
    goto :goto_2

    .line 39
    :cond_3
    move v2, v5

    .line 40
    :goto_2
    and-int/lit8 v4, v3, 0x1

    .line 42
    invoke-interface {p1, v2, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_8

    .line 48
    if-eqz v1, :cond_4

    .line 50
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 52
    :cond_4
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_5

    .line 58
    const/4 v1, -0x1

    .line 59
    const-string v2, "androidx.compose.ui.spatial.RectListDebugger (RectListDebugger.android.kt:39)"

    .line 61
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 64
    :cond_5
    sget-object v0, Landroidx/compose/ui/spatial/f;->c:Landroidx/compose/ui/spatial/f;

    .line 66
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 69
    move-result-object v0

    .line 70
    sget-object v1, Landroidx/compose/ui/spatial/a;->a:Landroidx/compose/ui/spatial/a;

    .line 72
    invoke-static {p1, v5}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 75
    move-result-wide v2

    .line 76
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 79
    move-result v2

    .line 80
    invoke-static {p1, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 83
    move-result-object v0

    .line 84
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 87
    move-result-object v3

    .line 88
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 90
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 93
    move-result-object v5

    .line 94
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 97
    move-result-object v6

    .line 98
    if-eqz v6, :cond_7

    .line 100
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 103
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 106
    move-result v6

    .line 107
    if-eqz v6, :cond_6

    .line 109
    invoke-interface {p1, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 112
    goto :goto_3

    .line 113
    :cond_6
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 116
    :goto_3
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->f()Lkotlin/jvm/functions/Function2;

    .line 119
    move-result-object v5

    .line 120
    invoke-static {p1, v1, v5}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 123
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->h()Lkotlin/jvm/functions/Function2;

    .line 126
    move-result-object v1

    .line 127
    invoke-static {p1, v3, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 130
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->a()Lkotlin/jvm/functions/Function1;

    .line 133
    move-result-object v1

    .line 134
    invoke-static {p1, v1}, Landroidx/compose/runtime/q9;->l(Landroidx/compose/runtime/h0;Lkotlin/jvm/functions/Function1;)V

    .line 137
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 140
    move-result-object v1

    .line 141
    invoke-static {p1, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 144
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 151
    move-result-object v1

    .line 152
    invoke-static {p1, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 155
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->y()V

    .line 158
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_9

    .line 164
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 167
    goto :goto_4

    .line 168
    :cond_7
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 171
    const/4 p0, 0x0

    .line 172
    throw p0

    .line 173
    :cond_8
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 176
    :cond_9
    :goto_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 179
    move-result-object p1

    .line 180
    if-eqz p1, :cond_a

    .line 182
    new-instance v0, Landroidx/compose/ui/spatial/h$a;

    .line 184
    invoke-direct {v0, p0, p2, p3}, Landroidx/compose/ui/spatial/h$a;-><init>(Landroidx/compose/ui/g0;II)V

    .line 187
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 189
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 192
    :cond_a
    return-void
.end method

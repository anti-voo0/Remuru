.class public final Landroidx/compose/foundation/layout/x9;
.super Ljava/lang/Object;
.source "Spacer.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSpacer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,55:1\n124#2,6:56\n131#2,6:71\n138#2:79\n327#3,9:62\n336#3,2:77\n*S KotlinDebug\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n*L\n39#1:56,6\n39#1:71,6\n39#1:79\n39#1:62,9\n39#1:77,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V",
        "foundation-layout"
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
        "SMAP\nSpacer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,55:1\n124#2,6:56\n131#2,6:71\n138#2:79\n327#3,9:62\n336#3,2:77\n*S KotlinDebug\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n*L\n39#1:56,6\n39#1:71,6\n39#1:79\n39#1:62,9\n39#1:77,2\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V
    .locals 5
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5d8
        key = -0x4581923
        startOffset = 0x571
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.foundation.layout.Spacer (Spacer.kt:37)"

    .line 9
    const v1, -0x4581923

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/foundation/layout/z9;->a:Landroidx/compose/foundation/layout/z9;

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-static {p1, v0}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 22
    move-result-wide v0

    .line 23
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 26
    move-result v0

    .line 27
    invoke-static {p1, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 34
    move-result-object v1

    .line 35
    sget-object v2, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 37
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 40
    move-result-object v3

    .line 41
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 44
    move-result-object v4

    .line 45
    if-eqz v4, :cond_3

    .line 47
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 50
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_1

    .line 56
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 63
    :goto_0
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->f()Lkotlin/jvm/functions/Function2;

    .line 66
    move-result-object v3

    .line 67
    invoke-static {p1, p2, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 70
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->h()Lkotlin/jvm/functions/Function2;

    .line 73
    move-result-object p2

    .line 74
    invoke-static {p1, v1, p2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 77
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->a()Lkotlin/jvm/functions/Function1;

    .line 80
    move-result-object p2

    .line 81
    invoke-static {p1, p2}, Landroidx/compose/runtime/q9;->l(Landroidx/compose/runtime/h0;Lkotlin/jvm/functions/Function1;)V

    .line 84
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 87
    move-result-object p2

    .line 88
    invoke-static {p1, p0, p2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 91
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 98
    move-result-object p2

    .line 99
    invoke-static {p1, p0, p2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 102
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->y()V

    .line 105
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 108
    move-result p0

    .line 109
    if-eqz p0, :cond_2

    .line 111
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 114
    :cond_2
    return-void

    .line 115
    :cond_3
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 118
    const/4 p0, 0x0

    .line 119
    throw p0
.end method

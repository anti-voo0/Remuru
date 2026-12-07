.class public final Landroidx/compose/foundation/text/selection/h4;
.super Ljava/lang/Object;
.source "SimpleLayout.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSimpleLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,45:1\n1047#2,6:46\n81#3,6:52\n88#3,6:67\n96#3:76\n402#4,9:58\n411#4,3:73\n*S KotlinDebug\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt\n*L\n32#1:46,6\n32#1:52,6\n32#1:67,6\n32#1:76\n32#1:58,9\n32#1:73,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a,\u0010\u0006\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0004H\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "b",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "foundation"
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
        "SMAP\nSimpleLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,45:1\n1047#2,6:46\n81#3,6:52\n88#3,6:67\n96#3:76\n402#4,9:58\n411#4,3:73\n*S KotlinDebug\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt\n*L\n32#1:46,6\n32#1:52,6\n32#1:67,6\n32#1:76\n32#1:58,9\n32#1:73,3\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/text/selection/h4;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 8
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x665
        key = -0x6e8e8303
        startOffset = 0x411
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x6e8e8303

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v1, p4, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    or-int/lit8 v2, p3, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v2, p3, 0x6

    .line 17
    if-nez v2, :cond_2

    .line 19
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    const/4 v2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v2, 0x2

    .line 28
    :goto_0
    or-int/2addr v2, p3

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v2, p3

    .line 31
    :goto_1
    and-int/lit8 v3, p3, 0x30

    .line 33
    if-nez v3, :cond_4

    .line 35
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_3

    .line 41
    const/16 v3, 0x20

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    const/16 v3, 0x10

    .line 46
    :goto_2
    or-int/2addr v2, v3

    .line 47
    :cond_4
    and-int/lit8 v3, v2, 0x13

    .line 49
    const/16 v4, 0x12

    .line 51
    const/4 v5, 0x0

    .line 52
    if-eq v3, v4, :cond_5

    .line 54
    const/4 v3, 0x1

    .line 55
    goto :goto_3

    .line 56
    :cond_5
    move v3, v5

    .line 57
    :goto_3
    and-int/lit8 v4, v2, 0x1

    .line 59
    invoke-interface {p2, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_b

    .line 65
    if-eqz v1, :cond_6

    .line 67
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 69
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_7

    .line 75
    const/4 v1, -0x1

    .line 76
    const-string v3, "androidx.compose.foundation.text.selection.SimpleLayout (SimpleLayout.kt:30)"

    .line 78
    invoke-static {v0, v2, v1, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 81
    :cond_7
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 84
    move-result-object v0

    .line 85
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 87
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 90
    move-result-object v1

    .line 91
    if-ne v0, v1, :cond_8

    .line 93
    sget-object v0, Landroidx/compose/foundation/text/selection/h4$a;->a:Landroidx/compose/foundation/text/selection/h4$a;

    .line 95
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 98
    :cond_8
    check-cast v0, Landroidx/compose/ui/layout/f1;

    .line 100
    shr-int/lit8 v1, v2, 0x3

    .line 102
    and-int/lit8 v1, v1, 0xe

    .line 104
    or-int/lit16 v1, v1, 0x180

    .line 106
    shl-int/lit8 v2, v2, 0x3

    .line 108
    and-int/lit8 v2, v2, 0x70

    .line 110
    or-int/2addr v1, v2

    .line 111
    invoke-static {p2, v5}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 114
    move-result-wide v2

    .line 115
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 118
    move-result v2

    .line 119
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 122
    move-result-object v3

    .line 123
    invoke-static {p2, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 126
    move-result-object v4

    .line 127
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 129
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 132
    move-result-object v6

    .line 133
    shl-int/lit8 v1, v1, 0x6

    .line 135
    and-int/lit16 v1, v1, 0x380

    .line 137
    or-int/lit8 v1, v1, 0x6

    .line 139
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 142
    move-result-object v7

    .line 143
    if-eqz v7, :cond_a

    .line 145
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->A()V

    .line 148
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 151
    move-result v7

    .line 152
    if-eqz v7, :cond_9

    .line 154
    invoke-interface {p2, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 157
    goto :goto_4

    .line 158
    :cond_9
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->v()V

    .line 161
    :goto_4
    invoke-static {v5, p2, v0, p2, v3}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 164
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    move-result-object v0

    .line 168
    invoke-static {v5, p2, v0, p2}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 171
    move-result-object v0

    .line 172
    invoke-static {p2, v4, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 175
    shr-int/lit8 v0, v1, 0x6

    .line 177
    and-int/lit8 v0, v0, 0xe

    .line 179
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/r0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 182
    move-result v0

    .line 183
    if-eqz v0, :cond_c

    .line 185
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 188
    goto :goto_5

    .line 189
    :cond_a
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 192
    const/4 p0, 0x0

    .line 193
    throw p0

    .line 194
    :cond_b
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 197
    :cond_c
    :goto_5
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 200
    move-result-object p2

    .line 201
    if-eqz p2, :cond_d

    .line 203
    new-instance v0, Landroidx/compose/foundation/text/selection/f4;

    .line 205
    invoke-direct {v0, p0, p1, p3, p4}, Landroidx/compose/foundation/text/selection/f4;-><init>(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;II)V

    .line 208
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 210
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 213
    :cond_d
    return-void
.end method

.method private static final c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p4, p2, p3}, Landroidx/compose/foundation/text/selection/h4;->b(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

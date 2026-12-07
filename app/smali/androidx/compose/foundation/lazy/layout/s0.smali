.class public final Landroidx/compose/foundation/lazy/layout/s0;
.super Ljava/lang/Object;
.source "LazyLayoutItemContentFactory.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0002H\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/t0;",
        "itemProvider",
        "Landroidx/compose/foundation/lazy/layout/m3;",
        "Landroidx/compose/runtime/saveable/n;",
        "saveableStateHolder",
        "",
        "index",
        "",
        "key",
        "",
        "c",
        "(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V",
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


# direct methods
.method public static synthetic a(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/lazy/layout/s0;->e(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/lazy/layout/t0;ILjava/lang/Object;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/lazy/layout/s0;->d(Landroidx/compose/foundation/lazy/layout/t0;ILjava/lang/Object;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V
    .locals 6
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x129a
        key = 0x55d242fd
        startOffset = 0x117f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, 0x55d242fd

    .line 4
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p4

    .line 8
    and-int/lit8 v1, p5, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p4, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p5

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p5

    .line 24
    :goto_1
    and-int/lit8 v2, p5, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p4, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    const/16 v2, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v2, 0x10

    .line 39
    :goto_2
    or-int/2addr v1, v2

    .line 40
    :cond_3
    and-int/lit16 v2, p5, 0x180

    .line 42
    if-nez v2, :cond_5

    .line 44
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_4

    .line 50
    const/16 v2, 0x100

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v2, 0x80

    .line 55
    :goto_3
    or-int/2addr v1, v2

    .line 56
    :cond_5
    and-int/lit16 v2, p5, 0xc00

    .line 58
    if-nez v2, :cond_7

    .line 60
    invoke-interface {p4, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_6

    .line 66
    const/16 v2, 0x800

    .line 68
    goto :goto_4

    .line 69
    :cond_6
    const/16 v2, 0x400

    .line 71
    :goto_4
    or-int/2addr v1, v2

    .line 72
    :cond_7
    and-int/lit16 v2, v1, 0x493

    .line 74
    const/16 v3, 0x492

    .line 76
    const/4 v4, 0x1

    .line 77
    if-eq v2, v3, :cond_8

    .line 79
    move v2, v4

    .line 80
    goto :goto_5

    .line 81
    :cond_8
    const/4 v2, 0x0

    .line 82
    :goto_5
    and-int/lit8 v3, v1, 0x1

    .line 84
    invoke-interface {p4, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_a

    .line 90
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_9

    .line 96
    const/4 v2, -0x1

    .line 97
    const-string v3, "androidx.compose.foundation.lazy.layout.SkippableItem (LazyLayoutItemContentFactory.kt:124)"

    .line 99
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 102
    :cond_9
    move-object v0, p1

    .line 103
    check-cast v0, Landroidx/compose/runtime/saveable/n;

    .line 105
    new-instance v1, Landroidx/compose/foundation/lazy/layout/q0;

    .line 107
    invoke-direct {v1, p0, p2, p3}, Landroidx/compose/foundation/lazy/layout/q0;-><init>(Landroidx/compose/foundation/lazy/layout/t0;ILjava/lang/Object;)V

    .line 110
    const/16 v2, 0x36

    .line 112
    const v3, 0x3a785bde

    .line 115
    invoke-static {v3, v4, v1, p4, v2}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 118
    move-result-object v1

    .line 119
    const/16 v2, 0x30

    .line 121
    invoke-interface {v0, p3, v1, p4, v2}, Landroidx/compose/runtime/saveable/n;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 124
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_b

    .line 130
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 133
    goto :goto_6

    .line 134
    :cond_a
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->E()V

    .line 137
    :cond_b
    :goto_6
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 140
    move-result-object p4

    .line 141
    if-eqz p4, :cond_c

    .line 143
    new-instance v0, Landroidx/compose/foundation/lazy/layout/r0;

    .line 145
    move-object v1, p0

    .line 146
    move-object v2, p1

    .line 147
    move v3, p2

    .line 148
    move-object v4, p3

    .line 149
    move v5, p5

    .line 150
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/r0;-><init>(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;I)V

    .line 153
    check-cast p4, Landroidx/compose/runtime/m6;

    .line 155
    invoke-virtual {p4, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 158
    :cond_c
    return-void
.end method

.method private static final d(Landroidx/compose/foundation/lazy/layout/t0;ILjava/lang/Object;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1298
        key = 0x3a785bde
        startOffset = 0x1265
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x3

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
    and-int/lit8 v1, p4, 0x1

    .line 12
    invoke-interface {p3, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.foundation.lazy.layout.SkippableItem.<anonymous> (LazyLayoutItemContentFactory.kt:126)"

    .line 26
    const v1, 0x3a785bde

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p4, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-interface {p0, p1, p2, p3, v2}, Landroidx/compose/foundation/lazy/layout/t0;->j0(ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V

    .line 36
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_3

    .line 42
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 49
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    return-object p0
.end method

.method private static final e(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 3
    invoke-static {p4}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/s0;->c(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/lazy/layout/s0;->c(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V

    .line 4
    return-void
.end method

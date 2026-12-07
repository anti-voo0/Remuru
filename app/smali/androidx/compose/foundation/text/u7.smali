.class public final Landroidx/compose/foundation/text/u7;
.super Ljava/lang/Object;
.source "TextFieldPointerModifier.common.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aM\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/text/selection/s4;",
        "manager",
        "",
        "enabled",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/foundation/text/s5;",
        "state",
        "Landroidx/compose/ui/focus/k0;",
        "focusRequester",
        "readOnly",
        "Landroidx/compose/ui/text/input/m0;",
        "offsetMapping",
        "c",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZLandroidx/compose/ui/text/input/m0;)Landroidx/compose/ui/g0;",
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
.method public static synthetic a(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZZLandroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/m0;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/text/u7;->e(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZZLandroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/m0;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/foundation/text/s5;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/s5;->N(Z)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZLandroidx/compose/ui/text/input/m0;)Landroidx/compose/ui/g0;
    .locals 7
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/s5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/text/input/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/s7;

    .line 3
    invoke-direct {v0, p4}, Landroidx/compose/foundation/text/s7;-><init>(Landroidx/compose/foundation/text/s5;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/foundation/text/selection/y1;->r(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Landroidx/compose/foundation/text/t7;

    .line 12
    move-object v5, p1

    .line 13
    move v4, p2

    .line 14
    move-object v1, p4

    .line 15
    move-object v2, p5

    .line 16
    move v3, p6

    .line 17
    move-object v6, p7

    .line 18
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/t7;-><init>(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZZLandroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/m0;)V

    .line 21
    invoke-static {p0, p3, v4, v0}, Landroidx/compose/foundation/text/y7;->c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/s4;->g0()Landroidx/compose/foundation/text/selection/v;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/s4;->s0()Landroidx/compose/foundation/text/r6;

    .line 32
    move-result-object p2

    .line 33
    new-instance p3, Landroidx/compose/foundation/text/u7$a;

    .line 35
    invoke-direct {p3, v5}, Landroidx/compose/foundation/text/u7$a;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 38
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/input/pointer/a1;->f(Landroidx/compose/ui/g0;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object p0

    .line 42
    sget-object p1, Landroidx/compose/ui/input/pointer/a0;->a:Landroidx/compose/ui/input/pointer/a0$a;

    .line 44
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/a0$a;->d()Landroidx/compose/ui/input/pointer/a0;

    .line 47
    move-result-object p1

    .line 48
    const/4 p2, 0x2

    .line 49
    const/4 p3, 0x0

    .line 50
    const/4 p4, 0x0

    .line 51
    invoke-static {p0, p1, p4, p2, p3}, Landroidx/compose/ui/input/pointer/b0;->b(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method private static final d(Landroidx/compose/foundation/text/s5;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/s5;->N(Z)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final e(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZZLandroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/m0;Lo0/g;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    xor-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/f4;->h0(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;Z)V

    .line 6
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->h()Z

    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_1

    .line 12
    if-eqz p3, :cond_1

    .line 14
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->g()Landroidx/compose/foundation/text/n4;

    .line 17
    move-result-object p1

    .line 18
    sget-object p2, Landroidx/compose/foundation/text/n4;->Selection:Landroidx/compose/foundation/text/n4;

    .line 20
    if-eq p1, p2, :cond_0

    .line 22
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_1

    .line 28
    sget-object v0, Landroidx/compose/foundation/text/y6;->a:Landroidx/compose/foundation/text/y6$a;

    .line 30
    invoke-virtual {p6}, Lo0/g;->B()J

    .line 33
    move-result-wide v1

    .line 34
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->s()Landroidx/compose/ui/text/input/m;

    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->r()Lkotlin/jvm/functions/Function1;

    .line 41
    move-result-object v6

    .line 42
    move-object v5, p5

    .line 43
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/foundation/text/y6$a;->o(JLandroidx/compose/foundation/text/r8;Landroidx/compose/ui/text/input/m;Landroidx/compose/ui/text/input/m0;Lkotlin/jvm/functions/Function1;)V

    .line 46
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->A()Landroidx/compose/foundation/text/p6;

    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroidx/compose/foundation/text/p6;->n()Landroidx/compose/ui/text/f;

    .line 53
    move-result-object p1

    .line 54
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 57
    move-result p1

    .line 58
    if-lez p1, :cond_1

    .line 60
    sget-object p1, Landroidx/compose/foundation/text/n4;->Cursor:Landroidx/compose/foundation/text/n4;

    .line 62
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/s5;->L(Landroidx/compose/foundation/text/n4;)V

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    invoke-virtual {p4, p6}, Landroidx/compose/foundation/text/selection/s4;->K(Lo0/g;)V

    .line 69
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    return-object p0
.end method

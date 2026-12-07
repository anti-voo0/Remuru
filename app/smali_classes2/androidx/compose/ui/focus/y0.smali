.class public final Landroidx/compose/ui/focus/y0;
.super Ljava/lang/Object;
.source "FocusTargetModifierNode.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001aU\u0010\r\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032:\u0008\u0002\u0010\u000c\u001a4\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008\u0007\u0012\u0008\u0008\u0008\u0012\u0004\u0008\u0008(\t\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008\u0007\u0012\u0008\u0008\u0008\u0012\u0004\u0008\u0008(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/ui/focus/x0;",
        "a",
        "()Landroidx/compose/ui/focus/x0;",
        "Landroidx/compose/ui/focus/d1;",
        "focusability",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/focus/v0;",
        "Lkotlin/ParameterName;",
        "name",
        "previous",
        "current",
        "",
        "onFocusChange",
        "b",
        "(ILkotlin/jvm/functions/Function2;)Landroidx/compose/ui/focus/x0;",
        "Lo0/j;",
        "d",
        "(Landroidx/compose/ui/focus/x0;)Lo0/j;",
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


# direct methods
.method public static final synthetic a()Landroidx/compose/ui/focus/x0;
    .locals 7
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use the other overload with added parameters for focusability and onFocusChange"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/focus/z0;

    .line 3
    new-instance v4, Landroidx/compose/ui/focus/y0$a;

    .line 5
    sget-object v1, Landroidx/compose/ui/focus/f1;->a:Landroidx/compose/ui/focus/f1;

    .line 7
    invoke-direct {v4, v1}, Landroidx/compose/ui/focus/y0$a;-><init>(Ljava/lang/Object;)V

    .line 10
    const/4 v5, 0x7

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/focus/z0;-><init>(IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    return-object v0
.end method

.method public static final b(ILkotlin/jvm/functions/Function2;)Landroidx/compose/ui/focus/x0;
    .locals 7
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/focus/v0;",
            "-",
            "Landroidx/compose/ui/focus/v0;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/focus/x0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/focus/z0;

    .line 3
    const/16 v5, 0xa

    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move v1, p0

    .line 9
    move-object v3, p1

    .line 10
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/focus/z0;-><init>(IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    return-object v0
.end method

.method public static c(ILkotlin/jvm/functions/Function2;ILjava/lang/Object;)Landroidx/compose/ui/focus/x0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/ui/focus/d1;->b:Landroidx/compose/ui/focus/d1$a;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/focus/d1;->a()I

    .line 13
    move-result p0

    .line 14
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 16
    if-eqz p2, :cond_1

    .line 18
    const/4 p1, 0x0

    .line 19
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/ui/focus/y0;->b(ILkotlin/jvm/functions/Function2;)Landroidx/compose/ui/focus/x0;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final d(Landroidx/compose/ui/focus/x0;)Lo0/j;
    .locals 3
    .param p0    # Landroidx/compose/ui/focus/x0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p0}, Landroidx/compose/ui/focus/x0;->K6()Landroidx/compose/ui/focus/v0;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/compose/ui/focus/w0;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/focus/w0;->c()Z

    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/focus/w0;->a()Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_2

    .line 32
    check-cast p0, Landroidx/compose/ui/focus/z0;

    .line 34
    const/4 v0, 0x1

    .line 35
    invoke-static {p0, v1, v0, v1}, Landroidx/compose/ui/focus/z0;->sc(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/layout/j0;ILjava/lang/Object;)Lo0/j;

    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_2
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 47
    move-result-object v0

    .line 48
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_3

    .line 54
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {v0, p0}, Landroidx/compose/ui/focus/z0;->rc(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_3
    :goto_0
    return-object v1
.end method

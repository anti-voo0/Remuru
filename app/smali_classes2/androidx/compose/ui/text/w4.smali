.class public final Landroidx/compose/ui/text/w4;
.super Ljava/lang/Object;
.source "TextStyle.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/w4$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/compose/ui/text/v4;",
        "start",
        "stop",
        "",
        "fraction",
        "c",
        "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;F)Landroidx/compose/ui/text/v4;",
        "style",
        "Landroidx/compose/ui/unit/x;",
        "direction",
        "d",
        "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;",
        "layoutDirection",
        "Landroidx/compose/ui/text/style/o;",
        "textDirection",
        "e",
        "(Landroidx/compose/ui/unit/x;I)I",
        "Landroidx/compose/ui/text/z0;",
        "platformSpanStyle",
        "Landroidx/compose/ui/text/y0;",
        "platformParagraphStyle",
        "Landroidx/compose/ui/text/b1;",
        "b",
        "(Landroidx/compose/ui/text/z0;Landroidx/compose/ui/text/y0;)Landroidx/compose/ui/text/b1;",
        "ui-text"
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
.method public static final synthetic a(Landroidx/compose/ui/text/z0;Landroidx/compose/ui/text/y0;)Landroidx/compose/ui/text/b1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/text/w4;->b(Landroidx/compose/ui/text/z0;Landroidx/compose/ui/text/y0;)Landroidx/compose/ui/text/b1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Landroidx/compose/ui/text/z0;Landroidx/compose/ui/text/y0;)Landroidx/compose/ui/text/b1;
    .locals 1

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    if-nez p1, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    new-instance v0, Landroidx/compose/ui/text/b1;

    .line 9
    invoke-direct {v0, p0, p1}, Landroidx/compose/ui/text/b1;-><init>(Landroidx/compose/ui/text/z0;Landroidx/compose/ui/text/y0;)V

    .line 12
    return-object v0
.end method

.method public static final c(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;F)Landroidx/compose/ui/text/v4;
    .locals 3
    .param p0    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/v4;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/text/v4;->o0()Landroidx/compose/ui/text/z3;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/text/v4;->o0()Landroidx/compose/ui/text/z3;

    .line 10
    move-result-object v2

    .line 11
    invoke-static {v1, v2, p2}, Landroidx/compose/ui/text/b4;->d(Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/z3;F)Landroidx/compose/ui/text/z3;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/text/v4;->n0()Landroidx/compose/ui/text/u0;

    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/text/v4;->n0()Landroidx/compose/ui/text/u0;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/text/v0;->b(Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/u0;F)Landroidx/compose/ui/text/u0;

    .line 26
    move-result-object p0

    .line 27
    invoke-direct {v0, v1, p0}, Landroidx/compose/ui/text/v4;-><init>(Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/u0;)V

    .line 30
    return-object v0
.end method

.method public static final d(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;
    .locals 3
    .param p0    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/v4;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/text/v4;->O()Landroidx/compose/ui/text/z3;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Landroidx/compose/ui/text/b4;->j(Landroidx/compose/ui/text/z3;)Landroidx/compose/ui/text/z3;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Landroidx/compose/ui/text/v4;->L()Landroidx/compose/ui/text/u0;

    .line 14
    move-result-object v2

    .line 15
    invoke-static {v2, p1}, Landroidx/compose/ui/text/v0;->e(Landroidx/compose/ui/text/u0;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/u0;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0}, Landroidx/compose/ui/text/v4;->M()Landroidx/compose/ui/text/b1;

    .line 22
    move-result-object p0

    .line 23
    invoke-direct {v0, v1, p1, p0}, Landroidx/compose/ui/text/v4;-><init>(Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/b1;)V

    .line 26
    return-object v0
.end method

.method public static final e(Landroidx/compose/ui/unit/x;I)I
    .locals 4
    .param p0    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/style/o;->b:Landroidx/compose/ui/text/style/o$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/text/style/o;->a()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x2

    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne p1, v1, :cond_2

    .line 14
    sget-object p1, Landroidx/compose/ui/text/w4$a;->a:[I

    .line 16
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 19
    move-result p0

    .line 20
    aget p0, p1, p0

    .line 22
    if-eq p0, v3, :cond_1

    .line 24
    if-ne p0, v2, :cond_0

    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Landroidx/compose/ui/text/style/o;->c()I

    .line 32
    move-result p0

    .line 33
    return p0

    .line 34
    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 36
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 39
    throw p0

    .line 40
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/compose/ui/text/style/o;->b()I

    .line 46
    move-result p0

    .line 47
    return p0

    .line 48
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {}, Landroidx/compose/ui/text/style/o;->f()I

    .line 54
    move-result v1

    .line 55
    if-ne p1, v1, :cond_5

    .line 57
    sget-object p1, Landroidx/compose/ui/text/w4$a;->a:[I

    .line 59
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 62
    move-result p0

    .line 63
    aget p0, p1, p0

    .line 65
    if-eq p0, v3, :cond_4

    .line 67
    if-ne p0, v2, :cond_3

    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    invoke-static {}, Landroidx/compose/ui/text/style/o;->e()I

    .line 75
    move-result p0

    .line 76
    return p0

    .line 77
    :cond_3
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 79
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 82
    throw p0

    .line 83
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    invoke-static {}, Landroidx/compose/ui/text/style/o;->d()I

    .line 89
    move-result p0

    .line 90
    return p0

    .line 91
    :cond_5
    return p1
.end method

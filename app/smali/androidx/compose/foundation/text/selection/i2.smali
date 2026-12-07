.class public final Landroidx/compose/foundation/text/selection/i2;
.super Ljava/lang/Object;
.source "SelectionLayout.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/selection/i2$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001aG\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u0008*\u0004\u0018\u00010\u00132\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\"\u0014\u0010\u0019\u001a\u00020\u00028\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/compose/ui/text/m4;",
        "layoutResult",
        "",
        "rawStartHandleOffset",
        "rawEndHandleOffset",
        "rawPreviousHandleOffset",
        "Landroidx/compose/ui/text/t4;",
        "previousSelectionRange",
        "",
        "isStartOfSelection",
        "isStartHandle",
        "Landroidx/compose/foundation/text/selection/f2;",
        "b",
        "(Landroidx/compose/ui/text/m4;IIIJZZ)Landroidx/compose/foundation/text/selection/f2;",
        "Landroidx/compose/foundation/text/selection/r;",
        "x",
        "y",
        "e",
        "(Landroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;)Landroidx/compose/foundation/text/selection/r;",
        "Landroidx/compose/foundation/text/selection/w0;",
        "layout",
        "c",
        "(Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/f2;)Z",
        "a",
        "I",
        "UNASSIGNED_SLOT",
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


# static fields
.field public static final a:I = -0x1


# direct methods
.method public static synthetic a(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/foundation/text/selection/u0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/i2;->d(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/foundation/text/selection/u0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/text/m4;IIIJZZ)Landroidx/compose/foundation/text/selection/f2;
    .locals 8
    .param p0    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object v7, p0

    .line 2
    new-instance p0, Landroidx/compose/foundation/text/selection/i4;

    .line 4
    if-eqz p6, :cond_0

    .line 6
    const/4 p4, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance p6, Landroidx/compose/foundation/text/selection/w0;

    .line 10
    new-instance v0, Landroidx/compose/foundation/text/selection/w0$a;

    .line 12
    invoke-static {p4, p5}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 15
    move-result v1

    .line 16
    invoke-static {v7, v1}, Landroidx/compose/foundation/text/selection/e2;->a(Landroidx/compose/ui/text/m4;I)Landroidx/compose/ui/text/style/k;

    .line 19
    move-result-object v1

    .line 20
    const/16 v2, 0x20

    .line 22
    shr-long v2, p4, v2

    .line 24
    long-to-int v2, v2

    .line 25
    const-wide/16 v3, 0x1

    .line 27
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/compose/foundation/text/selection/w0$a;-><init>(Landroidx/compose/ui/text/style/k;IJ)V

    .line 30
    new-instance v1, Landroidx/compose/foundation/text/selection/w0$a;

    .line 32
    const-wide v5, 0xffffffffL

    .line 37
    and-long/2addr v5, p4

    .line 38
    long-to-int v2, v5

    .line 39
    invoke-static {v7, v2}, Landroidx/compose/foundation/text/selection/e2;->a(Landroidx/compose/ui/text/m4;I)Landroidx/compose/ui/text/style/k;

    .line 42
    move-result-object v5

    .line 43
    invoke-direct {v1, v5, v2, v3, v4}, Landroidx/compose/foundation/text/selection/w0$a;-><init>(Landroidx/compose/ui/text/style/k;IJ)V

    .line 46
    invoke-static {p4, p5}, Landroidx/compose/ui/text/t4;->m(J)Z

    .line 49
    move-result p4

    .line 50
    invoke-direct {p6, v0, v1, p4}, Landroidx/compose/foundation/text/selection/w0;-><init>(Landroidx/compose/foundation/text/selection/w0$a;Landroidx/compose/foundation/text/selection/w0$a;Z)V

    .line 53
    move-object p4, p6

    .line 54
    :goto_0
    new-instance p5, Landroidx/compose/foundation/text/selection/u0;

    .line 56
    const-wide/16 v1, 0x1

    .line 58
    const/4 v3, 0x1

    .line 59
    move v4, p1

    .line 60
    move v5, p2

    .line 61
    move v6, p3

    .line 62
    move-object v0, p5

    .line 63
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/selection/u0;-><init>(JIIIILandroidx/compose/ui/text/m4;)V

    .line 66
    const/4 p2, 0x1

    .line 67
    const/4 p3, 0x1

    .line 68
    move p1, p7

    .line 69
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/text/selection/i4;-><init>(ZIILandroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;)V

    .line 72
    return-object p0
.end method

.method public static final c(Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/f2;)Z
    .locals 5
    .param p0    # Landroidx/compose/foundation/text/selection/w0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/f2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    if-nez p1, :cond_1

    .line 7
    return v0

    .line 8
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 15
    move-result-wide v1

    .line 16
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 23
    move-result-wide v3

    .line 24
    cmp-long v1, v1, v3

    .line 26
    const/4 v2, 0x0

    .line 27
    if-nez v1, :cond_3

    .line 29
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 44
    move-result p0

    .line 45
    if-ne p1, p0, :cond_2

    .line 47
    return v0

    .line 48
    :cond_2
    return v2

    .line 49
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0;->g()Z

    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_4

    .line 55
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 58
    move-result-object v1

    .line 59
    goto :goto_0

    .line 60
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 63
    move-result-object v1

    .line 64
    :goto_0
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_5

    .line 70
    return v2

    .line 71
    :cond_5
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0;->g()Z

    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_6

    .line 77
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 80
    move-result-object p0

    .line 81
    goto :goto_1

    .line 82
    :cond_6
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 85
    move-result-object p0

    .line 86
    :goto_1
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/f2;->j()Landroidx/compose/foundation/text/selection/u0;

    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/u0;->l()I

    .line 93
    move-result v1

    .line 94
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 97
    move-result p0

    .line 98
    if-eq v1, p0, :cond_7

    .line 100
    return v2

    .line 101
    :cond_7
    new-instance p0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 103
    invoke-direct {p0}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 106
    iput-boolean v0, p0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 108
    new-instance v0, Landroidx/compose/foundation/text/selection/h2;

    .line 110
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/selection/h2;-><init>(Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 113
    invoke-interface {p1, v0}, Landroidx/compose/foundation/text/selection/f2;->l(Lkotlin/jvm/functions/Function1;)V

    .line 116
    iget-boolean p0, p0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 118
    return p0
.end method

.method private static final d(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/foundation/text/selection/u0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/u0;->c()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 8
    move-result p1

    .line 9
    if-lez p1, :cond_0

    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method

.method public static final e(Landroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;)Landroidx/compose/foundation/text/selection/r;
    .locals 4
    .param p0    # Landroidx/compose/foundation/text/selection/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/selection/i2$a;->a:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq p1, v1, :cond_5

    .line 12
    const/4 v2, 0x3

    .line 13
    const/4 v3, 0x2

    .line 14
    if-eq p1, v3, :cond_1

    .line 16
    if-ne p1, v2, :cond_0

    .line 18
    sget-object p0, Landroidx/compose/foundation/text/selection/r;->AFTER:Landroidx/compose/foundation/text/selection/r;

    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 23
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 30
    move-result p0

    .line 31
    aget p0, v0, p0

    .line 33
    if-eq p0, v1, :cond_4

    .line 35
    if-eq p0, v3, :cond_3

    .line 37
    if-ne p0, v2, :cond_2

    .line 39
    sget-object p0, Landroidx/compose/foundation/text/selection/r;->AFTER:Landroidx/compose/foundation/text/selection/r;

    .line 41
    return-object p0

    .line 42
    :cond_2
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 44
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 47
    throw p0

    .line 48
    :cond_3
    sget-object p0, Landroidx/compose/foundation/text/selection/r;->ON:Landroidx/compose/foundation/text/selection/r;

    .line 50
    return-object p0

    .line 51
    :cond_4
    sget-object p0, Landroidx/compose/foundation/text/selection/r;->BEFORE:Landroidx/compose/foundation/text/selection/r;

    .line 53
    return-object p0

    .line 54
    :cond_5
    sget-object p0, Landroidx/compose/foundation/text/selection/r;->BEFORE:Landroidx/compose/foundation/text/selection/r;

    .line 56
    return-object p0
.end method

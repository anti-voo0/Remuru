.class public final Landroidx/compose/foundation/text/input/internal/q3;
.super Ljava/lang/Object;
.source "ImeEditCommand.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nImeEditCommand.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImeEditCommand.android.kt\nandroidx/compose/foundation/text/input/internal/ImeEditCommand_androidKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 MathUtils.kt\nandroidx/compose/foundation/text/input/internal/MathUtilsKt\n*L\n1#1,515:1\n105#2:516\n105#2:517\n101#2,10:533\n101#2,10:543\n97#3,4:518\n97#3,4:529\n25#4,3:522\n32#4,4:525\n*S KotlinDebug\n*F\n+ 1 ImeEditCommand.android.kt\nandroidx/compose/foundation/text/input/internal/ImeEditCommand_androidKt\n*L\n214#1:516\n215#1:517\n415#1:533,10\n416#1:543,10\n306#1:518,4\n352#1:529,4\n320#1:522,3\n327#1:525,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000c\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0008\u0005\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a#\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a?\u0010\u0011\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u001a\u0008\u0002\u0010\u0010\u001a\u0014\u0012\u000e\u0012\u000c\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f\u0018\u00010\u000cH\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a#\u0010\u0015\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u000b\u001a#\u0010\u0016\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u000b\u001a\u0013\u0010\u0017\u001a\u00020\u0005*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a#\u0010\u0019\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u000b\u001a\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a+\u0010\"\u001a\u00020\u0005*\u00020 2\u0006\u0010\u0008\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020!H\u0001\u00a2\u0006\u0004\u0008\"\u0010#\u001a#\u0010$\u001a\u00020\u0005*\u00020 2\u0006\u0010\u0008\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0001\u00a2\u0006\u0004\u0008$\u0010%\u00a8\u0006&"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/i3;",
        "",
        "text",
        "",
        "newCursorPosition",
        "",
        "h",
        "(Landroidx/compose/foundation/text/input/internal/i3;Ljava/lang/String;I)V",
        "start",
        "end",
        "s",
        "(Landroidx/compose/foundation/text/input/internal/i3;II)V",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/f$a;",
        "Landroidx/compose/foundation/text/input/PlacedAnnotation;",
        "annotations",
        "u",
        "(Landroidx/compose/foundation/text/input/internal/i3;Ljava/lang/String;ILjava/util/List;)V",
        "lengthBeforeCursor",
        "lengthAfterCursor",
        "j",
        "l",
        "n",
        "(Landroidx/compose/foundation/text/input/internal/i3;)V",
        "x",
        "",
        "high",
        "low",
        "",
        "r",
        "(CC)Z",
        "Landroidx/compose/foundation/text/input/k;",
        "",
        "q",
        "(Landroidx/compose/foundation/text/input/k;IILjava/lang/CharSequence;)V",
        "p",
        "(Landroidx/compose/foundation/text/input/k;II)V",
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
        "SMAP\nImeEditCommand.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImeEditCommand.android.kt\nandroidx/compose/foundation/text/input/internal/ImeEditCommand_androidKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 MathUtils.kt\nandroidx/compose/foundation/text/input/internal/MathUtilsKt\n*L\n1#1,515:1\n105#2:516\n105#2:517\n101#2,10:533\n101#2,10:543\n97#3,4:518\n97#3,4:529\n25#4,3:522\n32#4,4:525\n*S KotlinDebug\n*F\n+ 1 ImeEditCommand.android.kt\nandroidx/compose/foundation/text/input/internal/ImeEditCommand_androidKt\n*L\n214#1:516\n215#1:517\n415#1:533,10\n416#1:543,10\n306#1:518,4\n352#1:529,4\n320#1:522,3\n327#1:525,4\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(IILandroidx/compose/foundation/text/input/internal/i3;Landroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/q3;->t(IILandroidx/compose/foundation/text/input/internal/i3;Landroidx/compose/foundation/text/input/k;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/String;ILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/q3;->i(Ljava/lang/String;ILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/String;Ljava/util/List;ILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/q3;->w(Ljava/lang/String;Ljava/util/List;ILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(IILandroidx/compose/foundation/text/input/internal/i3;Landroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/q3;->k(IILandroidx/compose/foundation/text/input/internal/i3;Landroidx/compose/foundation/text/input/k;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/foundation/text/input/internal/i3;IILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/q3;->y(Landroidx/compose/foundation/text/input/internal/i3;IILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(IILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/q3;->m(IILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static g(Landroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->i()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final h(Landroidx/compose/foundation/text/input/internal/i3;Ljava/lang/String;I)V
    .locals 1
    .param p0    # Landroidx/compose/foundation/text/input/internal/i3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/m3;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/text/input/internal/m3;-><init>(Ljava/lang/String;I)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/foundation/text/input/internal/i3;->c(Lkotlin/jvm/functions/Function1;)V

    .line 9
    return-void
.end method

.method private static final i(Ljava/lang/String;ILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->p()Landroidx/compose/ui/text/t4;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 10
    move-result-wide v1

    .line 11
    const/16 v3, 0x20

    .line 13
    shr-long/2addr v1, v3

    .line 14
    long-to-int v1, v1

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 18
    move-result-wide v2

    .line 19
    const-wide v4, 0xffffffffL

    .line 24
    and-long/2addr v2, v4

    .line 25
    long-to-int v0, v2

    .line 26
    invoke-static {p2, v1, v0, p0}, Landroidx/compose/foundation/text/input/internal/q3;->q(Landroidx/compose/foundation/text/input/k;IILjava/lang/CharSequence;)V

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 33
    move-result-wide v0

    .line 34
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 37
    move-result v0

    .line 38
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 41
    move-result-wide v1

    .line 42
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 45
    move-result v1

    .line 46
    invoke-static {p2, v0, v1, p0}, Landroidx/compose/foundation/text/input/internal/q3;->q(Landroidx/compose/foundation/text/input/k;IILjava/lang/CharSequence;)V

    .line 49
    :goto_0
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 52
    move-result-wide v0

    .line 53
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 56
    move-result v0

    .line 57
    if-lez p1, :cond_1

    .line 59
    add-int/2addr v0, p1

    .line 60
    add-int/lit8 v0, v0, -0x1

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    add-int/2addr v0, p1

    .line 64
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 67
    move-result p0

    .line 68
    sub-int/2addr v0, p0

    .line 69
    :goto_1
    const/4 p0, 0x0

    .line 70
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->r()I

    .line 73
    move-result p1

    .line 74
    invoke-static {v0, p0, p1}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 77
    move-result p0

    .line 78
    invoke-static {p0, p0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 81
    move-result-wide p0

    .line 82
    invoke-virtual {p2, p0, p1}, Landroidx/compose/foundation/text/input/k;->O(J)V

    .line 85
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    return-object p0
.end method

.method public static final j(Landroidx/compose/foundation/text/input/internal/i3;II)V
    .locals 1
    .param p0    # Landroidx/compose/foundation/text/input/internal/i3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/n3;

    .line 3
    invoke-direct {v0, p1, p2, p0}, Landroidx/compose/foundation/text/input/internal/n3;-><init>(IILandroidx/compose/foundation/text/input/internal/i3;)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/foundation/text/input/internal/i3;->c(Lkotlin/jvm/functions/Function1;)V

    .line 9
    return-void
.end method

.method private static final k(IILandroidx/compose/foundation/text/input/internal/i3;Landroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p0, :cond_0

    .line 4
    if-ltz p1, :cond_0

    .line 6
    const/4 v1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v1, v0

    .line 9
    :goto_0
    if-nez v1, :cond_1

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    const-string v2, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were "

    .line 15
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    const-string v2, " and "

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    const-string v2, " respectively."

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 41
    :cond_1
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 44
    move-result-wide v1

    .line 45
    invoke-interface {p2, v1, v2}, Landroidx/compose/foundation/text/input/internal/i3;->h(J)J

    .line 48
    move-result-wide v1

    .line 49
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 52
    move-result v3

    .line 53
    add-int v4, v3, p1

    .line 55
    xor-int/2addr v3, v4

    .line 56
    xor-int/2addr p1, v4

    .line 57
    and-int/2addr p1, v3

    .line 58
    if-gez p1, :cond_2

    .line 60
    invoke-interface {p2}, Landroidx/compose/foundation/text/input/internal/i3;->e()I

    .line 63
    move-result v4

    .line 64
    :cond_2
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 67
    move-result p1

    .line 68
    invoke-interface {p2}, Landroidx/compose/foundation/text/input/internal/i3;->e()I

    .line 71
    move-result v3

    .line 72
    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    .line 75
    move-result v3

    .line 76
    invoke-static {p1, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 79
    move-result-wide v3

    .line 80
    invoke-interface {p2, v3, v4}, Landroidx/compose/foundation/text/input/internal/i3;->i(J)J

    .line 83
    move-result-wide v3

    .line 84
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 87
    move-result p1

    .line 88
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 91
    move-result v3

    .line 92
    invoke-static {p3, p1, v3}, Landroidx/compose/foundation/text/input/internal/q3;->p(Landroidx/compose/foundation/text/input/k;II)V

    .line 95
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 98
    move-result p1

    .line 99
    sub-int v3, p1, p0

    .line 101
    xor-int/2addr p0, p1

    .line 102
    xor-int/2addr p1, v3

    .line 103
    and-int/2addr p0, p1

    .line 104
    if-gez p0, :cond_3

    .line 106
    move v3, v0

    .line 107
    :cond_3
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 110
    move-result p0

    .line 111
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 114
    move-result p1

    .line 115
    invoke-static {p0, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 118
    move-result-wide p0

    .line 119
    invoke-interface {p2, p0, p1}, Landroidx/compose/foundation/text/input/internal/i3;->i(J)J

    .line 122
    move-result-wide p0

    .line 123
    invoke-static {p0, p1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 126
    move-result p2

    .line 127
    invoke-static {p0, p1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 130
    move-result p0

    .line 131
    invoke-static {p3, p2, p0}, Landroidx/compose/foundation/text/input/internal/q3;->p(Landroidx/compose/foundation/text/input/k;II)V

    .line 134
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    return-object p0
.end method

.method public static final l(Landroidx/compose/foundation/text/input/internal/i3;II)V
    .locals 1
    .param p0    # Landroidx/compose/foundation/text/input/internal/i3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/j3;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j3;-><init>(II)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/foundation/text/input/internal/i3;->c(Lkotlin/jvm/functions/Function1;)V

    .line 9
    return-void
.end method

.method private static final m(IILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ltz p0, :cond_0

    .line 5
    if-ltz p1, :cond_0

    .line 7
    move v2, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v2, v0

    .line 10
    :goto_0
    if-nez v2, :cond_1

    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    const-string v3, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were "

    .line 16
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    const-string v3, " and "

    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    const-string v3, " respectively."

    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    move-result-object v2

    .line 39
    invoke-static {v2}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 42
    :cond_1
    move v2, v0

    .line 43
    move v3, v2

    .line 44
    :goto_1
    if-ge v2, p0, :cond_4

    .line 46
    add-int/lit8 v4, v3, 0x1

    .line 48
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 51
    move-result-wide v5

    .line 52
    invoke-static {v5, v6}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 55
    move-result v5

    .line 56
    if-le v5, v4, :cond_3

    .line 58
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->e()Ljava/lang/CharSequence;

    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 65
    move-result-wide v6

    .line 66
    invoke-static {v6, v7}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 69
    move-result v6

    .line 70
    sub-int/2addr v6, v4

    .line 71
    sub-int/2addr v6, v1

    .line 72
    check-cast v5, Landroidx/compose/foundation/text/input/internal/q4;

    .line 74
    invoke-virtual {v5, v6}, Landroidx/compose/foundation/text/input/internal/q4;->b(I)C

    .line 77
    move-result v5

    .line 78
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->e()Ljava/lang/CharSequence;

    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 85
    move-result-wide v7

    .line 86
    invoke-static {v7, v8}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 89
    move-result v7

    .line 90
    sub-int/2addr v7, v4

    .line 91
    check-cast v6, Landroidx/compose/foundation/text/input/internal/q4;

    .line 93
    invoke-virtual {v6, v7}, Landroidx/compose/foundation/text/input/internal/q4;->b(I)C

    .line 96
    move-result v6

    .line 97
    invoke-static {v5, v6}, Landroidx/compose/foundation/text/input/internal/q3;->r(CC)Z

    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_2

    .line 103
    add-int/lit8 v3, v3, 0x2

    .line 105
    goto :goto_2

    .line 106
    :cond_2
    move v3, v4

    .line 107
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 109
    goto :goto_1

    .line 110
    :cond_3
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 113
    move-result-wide v2

    .line 114
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 117
    move-result v3

    .line 118
    :cond_4
    move p0, v0

    .line 119
    :goto_3
    if-ge v0, p1, :cond_7

    .line 121
    add-int/lit8 v2, p0, 0x1

    .line 123
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 126
    move-result-wide v4

    .line 127
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 130
    move-result v4

    .line 131
    add-int/2addr v4, v2

    .line 132
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->r()I

    .line 135
    move-result v5

    .line 136
    if-ge v4, v5, :cond_6

    .line 138
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->e()Ljava/lang/CharSequence;

    .line 141
    move-result-object v4

    .line 142
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 145
    move-result-wide v5

    .line 146
    invoke-static {v5, v6}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 149
    move-result v5

    .line 150
    add-int/2addr v5, v2

    .line 151
    sub-int/2addr v5, v1

    .line 152
    check-cast v4, Landroidx/compose/foundation/text/input/internal/q4;

    .line 154
    invoke-virtual {v4, v5}, Landroidx/compose/foundation/text/input/internal/q4;->b(I)C

    .line 157
    move-result v4

    .line 158
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->e()Ljava/lang/CharSequence;

    .line 161
    move-result-object v5

    .line 162
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 165
    move-result-wide v6

    .line 166
    invoke-static {v6, v7}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 169
    move-result v6

    .line 170
    add-int/2addr v6, v2

    .line 171
    check-cast v5, Landroidx/compose/foundation/text/input/internal/q4;

    .line 173
    invoke-virtual {v5, v6}, Landroidx/compose/foundation/text/input/internal/q4;->b(I)C

    .line 176
    move-result v5

    .line 177
    invoke-static {v4, v5}, Landroidx/compose/foundation/text/input/internal/q3;->r(CC)Z

    .line 180
    move-result v4

    .line 181
    if-eqz v4, :cond_5

    .line 183
    add-int/lit8 p0, p0, 0x2

    .line 185
    goto :goto_4

    .line 186
    :cond_5
    move p0, v2

    .line 187
    :goto_4
    add-int/lit8 v0, v0, 0x1

    .line 189
    goto :goto_3

    .line 190
    :cond_6
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->r()I

    .line 193
    move-result p0

    .line 194
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 197
    move-result-wide v0

    .line 198
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 201
    move-result p1

    .line 202
    sub-int/2addr p0, p1

    .line 203
    :cond_7
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 206
    move-result-wide v0

    .line 207
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 210
    move-result p1

    .line 211
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 214
    move-result-wide v0

    .line 215
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 218
    move-result v0

    .line 219
    add-int/2addr v0, p0

    .line 220
    invoke-static {p2, p1, v0}, Landroidx/compose/foundation/text/input/internal/q3;->p(Landroidx/compose/foundation/text/input/k;II)V

    .line 223
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 226
    move-result-wide p0

    .line 227
    invoke-static {p0, p1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 230
    move-result p0

    .line 231
    sub-int/2addr p0, v3

    .line 232
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 235
    move-result-wide v0

    .line 236
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 239
    move-result p1

    .line 240
    invoke-static {p2, p0, p1}, Landroidx/compose/foundation/text/input/internal/q3;->p(Landroidx/compose/foundation/text/input/k;II)V

    .line 243
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 245
    return-object p0
.end method

.method public static final n(Landroidx/compose/foundation/text/input/internal/i3;)V
    .locals 1
    .param p0    # Landroidx/compose/foundation/text/input/internal/i3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/o3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/foundation/text/input/internal/i3;->c(Lkotlin/jvm/functions/Function1;)V

    .line 9
    return-void
.end method

.method private static final o(Landroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->i()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final p(Landroidx/compose/foundation/text/input/k;II)V
    .locals 7
    .param p0    # Landroidx/compose/foundation/text/input/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->p()Landroidx/compose/ui/text/t4;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 8
    move-result v1

    .line 9
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 12
    move-result p1

    .line 13
    invoke-static {p0, v1, p1}, Landroidx/compose/foundation/text/input/l;->b(Landroidx/compose/foundation/text/input/k;II)V

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 21
    move-result-wide v2

    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-static {v2, v3, v1, p1, p2}, Landroidx/compose/foundation/text/input/l;->a(JIII)J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 33
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->i()V

    .line 36
    return-void

    .line 37
    :cond_0
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 40
    move-result v2

    .line 41
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 44
    move-result v3

    .line 45
    const/4 v5, 0x4

    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    move-object v1, p0

    .line 49
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/text/input/k;->K(Landroidx/compose/foundation/text/input/k;IILjava/util/List;ILjava/lang/Object;)V

    .line 52
    :cond_1
    return-void
.end method

.method public static final q(Landroidx/compose/foundation/text/input/k;IILjava/lang/CharSequence;)V
    .locals 6
    .param p0    # Landroidx/compose/foundation/text/input/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 4
    move-result v0

    .line 5
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 8
    move-result p1

    .line 9
    const/4 p2, 0x0

    .line 10
    move v1, v0

    .line 11
    :goto_0
    if-ge v1, p1, :cond_0

    .line 13
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 16
    move-result v2

    .line 17
    if-ge p2, v2, :cond_0

    .line 19
    invoke-interface {p3, p2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 22
    move-result v2

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->e()Ljava/lang/CharSequence;

    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Landroidx/compose/foundation/text/input/internal/q4;

    .line 29
    invoke-virtual {v3, v1}, Landroidx/compose/foundation/text/input/internal/q4;->b(I)C

    .line 32
    move-result v3

    .line 33
    if-ne v2, v3, :cond_0

    .line 35
    add-int/lit8 p2, p2, 0x1

    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 43
    move-result v2

    .line 44
    :goto_1
    if-le p1, v1, :cond_1

    .line 46
    if-le v2, p2, :cond_1

    .line 48
    add-int/lit8 v3, v2, -0x1

    .line 50
    invoke-interface {p3, v3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 53
    move-result v3

    .line 54
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->e()Ljava/lang/CharSequence;

    .line 57
    move-result-object v4

    .line 58
    add-int/lit8 v5, p1, -0x1

    .line 60
    check-cast v4, Landroidx/compose/foundation/text/input/internal/q4;

    .line 62
    invoke-virtual {v4, v5}, Landroidx/compose/foundation/text/input/internal/q4;->b(I)C

    .line 65
    move-result v4

    .line 66
    if-ne v3, v4, :cond_1

    .line 68
    add-int/lit8 v2, v2, -0x1

    .line 70
    add-int/lit8 p1, p1, -0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    if-ne v1, p1, :cond_3

    .line 75
    if-eq p2, v2, :cond_2

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->i()V

    .line 81
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->h()V

    .line 84
    goto :goto_3

    .line 85
    :cond_3
    :goto_2
    invoke-interface {p3, p2, v2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 88
    move-result-object p2

    .line 89
    invoke-virtual {p0, v1, p1, p2}, Landroidx/compose/foundation/text/input/k;->C(IILjava/lang/CharSequence;)V

    .line 92
    :goto_3
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 95
    move-result p1

    .line 96
    add-int/2addr p1, v0

    .line 97
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 100
    move-result-wide p1

    .line 101
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/k;->O(J)V

    .line 104
    return-void
.end method

.method private static final r(CC)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-static {p1}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static final s(Landroidx/compose/foundation/text/input/internal/i3;II)V
    .locals 1
    .param p0    # Landroidx/compose/foundation/text/input/internal/i3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/p3;

    .line 3
    invoke-direct {v0, p1, p2, p0}, Landroidx/compose/foundation/text/input/internal/p3;-><init>(IILandroidx/compose/foundation/text/input/internal/i3;)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/foundation/text/input/internal/i3;->c(Lkotlin/jvm/functions/Function1;)V

    .line 9
    return-void
.end method

.method private static final t(IILandroidx/compose/foundation/text/input/internal/i3;Landroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->x()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->i()V

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    if-gez p0, :cond_1

    .line 13
    move p0, v0

    .line 14
    :cond_1
    if-gez p1, :cond_2

    .line 16
    move p1, v0

    .line 17
    :cond_2
    invoke-static {p0, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 20
    move-result-wide p0

    .line 21
    invoke-interface {p2, p0, p1}, Landroidx/compose/foundation/text/input/internal/i3;->i(J)J

    .line 24
    move-result-wide p0

    .line 25
    invoke-static {p0, p1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 28
    move-result p2

    .line 29
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->r()I

    .line 32
    move-result v1

    .line 33
    invoke-static {p2, v0, v1}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 36
    move-result v3

    .line 37
    invoke-static {p0, p1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 40
    move-result p0

    .line 41
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->r()I

    .line 44
    move-result p1

    .line 45
    invoke-static {p0, v0, p1}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 48
    move-result v4

    .line 49
    if-eq v3, v4, :cond_4

    .line 51
    if-ge v3, v4, :cond_3

    .line 53
    const/4 v6, 0x4

    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v5, 0x0

    .line 56
    move-object v2, p3

    .line 57
    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/text/input/k;->K(Landroidx/compose/foundation/text/input/k;IILjava/util/List;ILjava/lang/Object;)V

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    move-object v2, p3

    .line 62
    const/4 v6, 0x4

    .line 63
    const/4 v7, 0x0

    .line 64
    const/4 v5, 0x0

    .line 65
    move v8, v4

    .line 66
    move v4, v3

    .line 67
    move v3, v8

    .line 68
    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/text/input/k;->K(Landroidx/compose/foundation/text/input/k;IILjava/util/List;ILjava/lang/Object;)V

    .line 71
    :cond_4
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    return-object p0
.end method

.method public static final u(Landroidx/compose/foundation/text/input/internal/i3;Ljava/lang/String;ILjava/util/List;)V
    .locals 1
    .param p0    # Landroidx/compose/foundation/text/input/internal/i3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/i3;",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/l3;

    .line 3
    invoke-direct {v0, p1, p3, p2}, Landroidx/compose/foundation/text/input/internal/l3;-><init>(Ljava/lang/String;Ljava/util/List;I)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/foundation/text/input/internal/i3;->c(Lkotlin/jvm/functions/Function1;)V

    .line 9
    return-void
.end method

.method public static synthetic v(Landroidx/compose/foundation/text/input/internal/i3;Ljava/lang/String;ILjava/util/List;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/q3;->u(Landroidx/compose/foundation/text/input/internal/i3;Ljava/lang/String;ILjava/util/List;)V

    .line 9
    return-void
.end method

.method private static final w(Ljava/lang/String;Ljava/util/List;ILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->p()Landroidx/compose/ui/text/t4;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 10
    move-result-wide v1

    .line 11
    const/16 v3, 0x20

    .line 13
    shr-long/2addr v1, v3

    .line 14
    long-to-int v1, v1

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 18
    move-result-wide v4

    .line 19
    const-wide v6, 0xffffffffL

    .line 24
    and-long/2addr v4, v6

    .line 25
    long-to-int v2, v4

    .line 26
    invoke-static {p3, v1, v2, p0}, Landroidx/compose/foundation/text/input/internal/q3;->q(Landroidx/compose/foundation/text/input/k;IILjava/lang/CharSequence;)V

    .line 29
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 32
    move-result v1

    .line 33
    if-lez v1, :cond_1

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 38
    move-result-wide v1

    .line 39
    shr-long/2addr v1, v3

    .line 40
    long-to-int v1, v1

    .line 41
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 44
    move-result-wide v4

    .line 45
    shr-long v2, v4, v3

    .line 47
    long-to-int v0, v2

    .line 48
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 51
    move-result v2

    .line 52
    add-int/2addr v2, v0

    .line 53
    invoke-virtual {p3, v1, v2, p1}, Landroidx/compose/foundation/text/input/k;->J(IILjava/util/List;)V

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 60
    move-result-wide v0

    .line 61
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 64
    move-result v0

    .line 65
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 68
    move-result-wide v1

    .line 69
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 72
    move-result v1

    .line 73
    invoke-static {p3, v0, v1, p0}, Landroidx/compose/foundation/text/input/internal/q3;->q(Landroidx/compose/foundation/text/input/k;IILjava/lang/CharSequence;)V

    .line 76
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 79
    move-result v1

    .line 80
    if-lez v1, :cond_1

    .line 82
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 85
    move-result v1

    .line 86
    add-int/2addr v1, v0

    .line 87
    invoke-virtual {p3, v0, v1, p1}, Landroidx/compose/foundation/text/input/k;->J(IILjava/util/List;)V

    .line 90
    :cond_1
    :goto_0
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 93
    move-result-wide v0

    .line 94
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 97
    move-result p1

    .line 98
    if-lez p2, :cond_2

    .line 100
    add-int/2addr p1, p2

    .line 101
    add-int/lit8 p1, p1, -0x1

    .line 103
    goto :goto_1

    .line 104
    :cond_2
    add-int/2addr p1, p2

    .line 105
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 108
    move-result p0

    .line 109
    sub-int/2addr p1, p0

    .line 110
    :goto_1
    const/4 p0, 0x0

    .line 111
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->r()I

    .line 114
    move-result p2

    .line 115
    invoke-static {p1, p0, p2}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 118
    move-result p0

    .line 119
    invoke-static {p0, p0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 122
    move-result-wide p0

    .line 123
    invoke-virtual {p3, p0, p1}, Landroidx/compose/foundation/text/input/k;->O(J)V

    .line 126
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    return-object p0
.end method

.method public static final x(Landroidx/compose/foundation/text/input/internal/i3;II)V
    .locals 1
    .param p0    # Landroidx/compose/foundation/text/input/internal/i3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/k3;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/k3;-><init>(Landroidx/compose/foundation/text/input/internal/i3;II)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/foundation/text/input/internal/i3;->c(Lkotlin/jvm/functions/Function1;)V

    .line 9
    return-void
.end method

.method private static final y(Landroidx/compose/foundation/text/input/internal/i3;IILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/k;->r()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v1, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 9
    move-result-wide v0

    .line 10
    invoke-interface {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/i3;->h(J)J

    .line 13
    move-result-wide v0

    .line 14
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 17
    move-result v2

    .line 18
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 21
    move-result v3

    .line 22
    if-ge p1, v2, :cond_0

    .line 24
    move p1, v2

    .line 25
    :cond_0
    if-le p1, v3, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v3, p1

    .line 29
    :goto_0
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 32
    move-result p1

    .line 33
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 36
    move-result v0

    .line 37
    if-ge p2, p1, :cond_2

    .line 39
    move p2, p1

    .line 40
    :cond_2
    if-le p2, v0, :cond_3

    .line 42
    goto :goto_1

    .line 43
    :cond_3
    move v0, p2

    .line 44
    :goto_1
    invoke-static {v3, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 47
    move-result-wide p1

    .line 48
    invoke-interface {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/i3;->i(J)J

    .line 51
    move-result-wide p0

    .line 52
    invoke-virtual {p3, p0, p1}, Landroidx/compose/foundation/text/input/k;->O(J)V

    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    return-object p0
.end method

.class public final Landroidx/compose/foundation/text/i6;
.super Ljava/lang/Object;
.source "StringHelpers.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nStringHelpers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringHelpers.android.kt\nandroidx/compose/foundation/text/StringHelpers_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\r\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0004\u001a#\u0010\u0008\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a#\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "",
        "",
        "index",
        "d",
        "(Ljava/lang/String;I)I",
        "c",
        "",
        "ifNotFound",
        "a",
        "(Ljava/lang/CharSequence;II)I",
        "b",
        "(Ljava/lang/String;II)I",
        "Landroidx/emoji2/text/g;",
        "e",
        "()Landroidx/emoji2/text/g;",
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
        "SMAP\nStringHelpers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringHelpers.android.kt\nandroidx/compose/foundation/text/StringHelpers_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"
    }
.end annotation


# direct methods
.method private static final a(Ljava/lang/CharSequence;II)I
    .locals 0

    .prologue
    .line 1
    if-gtz p1, :cond_0

    .line 3
    return p2

    .line 4
    :cond_0
    const/4 p2, -0x1

    .line 5
    invoke-static {p0, p1, p2}, Ljava/lang/Character;->offsetByCodePoints(Ljava/lang/CharSequence;II)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final b(Ljava/lang/String;II)I
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-gtz p1, :cond_0

    .line 3
    return p2

    .line 4
    :cond_0
    invoke-static {}, Landroidx/compose/foundation/text/i6;->e()Landroidx/emoji2/text/g;

    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_1

    .line 10
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/i6;->a(Ljava/lang/CharSequence;II)I

    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_1
    add-int/lit8 v1, p1, -0x1

    .line 17
    invoke-virtual {v0, p0, v1}, Landroidx/emoji2/text/g;->h(Ljava/lang/CharSequence;I)I

    .line 20
    move-result v0

    .line 21
    if-gez v0, :cond_2

    .line 23
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/i6;->a(Ljava/lang/CharSequence;II)I

    .line 26
    move-result p0

    .line 27
    return p0

    .line 28
    :cond_2
    return v0
.end method

.method public static final c(Ljava/lang/String;I)I
    .locals 4
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/text/i6;->e()Landroidx/emoji2/text/g;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-virtual {v0, p0, p1}, Landroidx/emoji2/text/g;->e(Ljava/lang/CharSequence;I)I

    .line 11
    move-result v0

    .line 12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object v2

    .line 16
    const/4 v3, -0x1

    .line 17
    if-ne v0, v3, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v1, v2

    .line 21
    :cond_1
    :goto_0
    if-eqz v1, :cond_2

    .line 23
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 26
    move-result p0

    .line 27
    return p0

    .line 28
    :cond_2
    invoke-static {}, Ljava/text/BreakIterator;->getCharacterInstance()Ljava/text/BreakIterator;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, p0}, Ljava/text/BreakIterator;->setText(Ljava/lang/String;)V

    .line 35
    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->following(I)I

    .line 38
    move-result p0

    .line 39
    return p0
.end method

.method public static final d(Ljava/lang/String;I)I
    .locals 4
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/text/i6;->e()Landroidx/emoji2/text/g;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    add-int/lit8 v2, p1, -0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 14
    move-result v2

    .line 15
    invoke-virtual {v0, p0, v2}, Landroidx/emoji2/text/g;->h(Ljava/lang/CharSequence;I)I

    .line 18
    move-result v0

    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    move-result-object v2

    .line 23
    const/4 v3, -0x1

    .line 24
    if-ne v0, v3, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v1, v2

    .line 28
    :cond_1
    :goto_0
    if-eqz v1, :cond_2

    .line 30
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 33
    move-result p0

    .line 34
    return p0

    .line 35
    :cond_2
    invoke-static {}, Ljava/text/BreakIterator;->getCharacterInstance()Ljava/text/BreakIterator;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, p0}, Ljava/text/BreakIterator;->setText(Ljava/lang/String;)V

    .line 42
    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->preceding(I)I

    .line 45
    move-result p0

    .line 46
    return p0
.end method

.method private static final e()Landroidx/emoji2/text/g;
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Landroidx/emoji2/text/g;->q()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {}, Landroidx/emoji2/text/g;->c()Landroidx/emoji2/text/g;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/emoji2/text/g;->i()I

    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x1

    .line 17
    if-ne v2, v3, :cond_0

    .line 19
    return-object v0

    .line 20
    :cond_0
    return-object v1
.end method

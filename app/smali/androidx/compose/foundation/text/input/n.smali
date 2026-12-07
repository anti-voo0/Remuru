.class public final Landroidx/compose/foundation/text/input/n;
.super Ljava/lang/Object;
.source "TextFieldCharSequence.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldCharSequence.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCharSequence.kt\nandroidx/compose/foundation/text/input/TextFieldCharSequenceKt\n+ 2 MathUtils.kt\nandroidx/compose/foundation/text/input/internal/MathUtilsKt\n*L\n1#1,184:1\n32#2,4:185\n25#2,3:189\n*S KotlinDebug\n*F\n+ 1 TextFieldCharSequence.kt\nandroidx/compose/foundation/text/input/TextFieldCharSequenceKt\n*L\n169#1:185,4\n179#1:189,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\r\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0003*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008*\u0018\u0008\u0000\u0010\u000b\"\u0008\u0012\u0004\u0012\u00020\n0\t2\u0008\u0012\u0004\u0012\u00020\n0\t\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/m;",
        "",
        "maxChars",
        "",
        "c",
        "(Landroidx/compose/foundation/text/input/m;I)Ljava/lang/CharSequence;",
        "b",
        "a",
        "(Landroidx/compose/foundation/text/input/m;)Ljava/lang/CharSequence;",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/f$a;",
        "PlacedAnnotation",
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
        "SMAP\nTextFieldCharSequence.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCharSequence.kt\nandroidx/compose/foundation/text/input/TextFieldCharSequenceKt\n+ 2 MathUtils.kt\nandroidx/compose/foundation/text/input/internal/MathUtilsKt\n*L\n1#1,184:1\n32#2,4:185\n25#2,3:189\n*S KotlinDebug\n*F\n+ 1 TextFieldCharSequence.kt\nandroidx/compose/foundation/text/input/TextFieldCharSequenceKt\n*L\n169#1:185,4\n179#1:189,3\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/foundation/text/input/m;)Ljava/lang/CharSequence;
    .locals 3
    .param p0    # Landroidx/compose/foundation/text/input/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 12
    move-result-wide v1

    .line 13
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 16
    move-result v1

    .line 17
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/input/m;->subSequence(II)Ljava/lang/CharSequence;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static final b(Landroidx/compose/foundation/text/input/m;I)Ljava/lang/CharSequence;
    .locals 3
    .param p0    # Landroidx/compose/foundation/text/input/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 12
    move-result-wide v1

    .line 13
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 16
    move-result v1

    .line 17
    add-int v2, v1, p1

    .line 19
    xor-int/2addr v1, v2

    .line 20
    xor-int/2addr p1, v2

    .line 21
    and-int/2addr p1, v1

    .line 22
    if-gez p1, :cond_0

    .line 24
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->length()I

    .line 27
    move-result v2

    .line 28
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->length()I

    .line 31
    move-result p1

    .line 32
    invoke-static {v2, p1}, Ljava/lang/Math;->min(II)I

    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0, v0, p1}, Landroidx/compose/foundation/text/input/m;->subSequence(II)Ljava/lang/CharSequence;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static final c(Landroidx/compose/foundation/text/input/m;I)Ljava/lang/CharSequence;
    .locals 2
    .param p0    # Landroidx/compose/foundation/text/input/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 8
    move-result v0

    .line 9
    sub-int v1, v0, p1

    .line 11
    xor-int/2addr p1, v0

    .line 12
    xor-int/2addr v0, v1

    .line 13
    and-int/2addr p1, v0

    .line 14
    const/4 v0, 0x0

    .line 15
    if-gez p1, :cond_0

    .line 17
    move v1, v0

    .line 18
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 25
    move-result-wide v0

    .line 26
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 29
    move-result v0

    .line 30
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/text/input/m;->subSequence(II)Ljava/lang/CharSequence;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

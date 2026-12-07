.class public final Landroidx/compose/ui/text/input/z0;
.super Ljava/lang/Object;
.source "TextFieldValue.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldValue.kt\nandroidx/compose/ui/text/input/TextFieldValueKt\n+ 2 MathUtils.kt\nandroidx/compose/ui/text/input/MathUtilsKt\n*L\n1#1,198:1\n38#2,4:199\n28#2,3:203\n*S KotlinDebug\n*F\n+ 1 TextFieldValue.kt\nandroidx/compose/ui/text/input/TextFieldValueKt\n*L\n179#1:199,4\n193#1:203,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/text/input/y0;",
        "",
        "maxChars",
        "Landroidx/compose/ui/text/f;",
        "c",
        "(Landroidx/compose/ui/text/input/y0;I)Landroidx/compose/ui/text/f;",
        "b",
        "a",
        "(Landroidx/compose/ui/text/input/y0;)Landroidx/compose/ui/text/f;",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextFieldValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldValue.kt\nandroidx/compose/ui/text/input/TextFieldValueKt\n+ 2 MathUtils.kt\nandroidx/compose/ui/text/input/MathUtilsKt\n*L\n1#1,198:1\n38#2,4:199\n28#2,3:203\n*S KotlinDebug\n*F\n+ 1 TextFieldValue.kt\nandroidx/compose/ui/text/input/TextFieldValueKt\n*L\n179#1:199,4\n193#1:203,3\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/text/input/y0;)Landroidx/compose/ui/text/f;
    .locals 3
    .param p0    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 8
    move-result-wide v1

    .line 9
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/text/f;->v(J)Landroidx/compose/ui/text/f;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/text/input/y0;I)Landroidx/compose/ui/text/f;
    .locals 4
    .param p0    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 8
    move-result-wide v1

    .line 9
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 16
    move-result-wide v2

    .line 17
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 20
    move-result v2

    .line 21
    add-int v3, v2, p1

    .line 23
    xor-int/2addr v2, v3

    .line 24
    xor-int/2addr p1, v3

    .line 25
    and-int/2addr p1, v2

    .line 26
    if-gez p1, :cond_0

    .line 28
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 35
    move-result v3

    .line 36
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 43
    move-result p0

    .line 44
    invoke-static {v3, p0}, Ljava/lang/Math;->min(II)I

    .line 47
    move-result p0

    .line 48
    invoke-virtual {v0, v1, p0}, Landroidx/compose/ui/text/f;->u(II)Landroidx/compose/ui/text/f;

    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/text/input/y0;I)Landroidx/compose/ui/text/f;
    .locals 3
    .param p0    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 8
    move-result-wide v1

    .line 9
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 12
    move-result v1

    .line 13
    sub-int v2, v1, p1

    .line 15
    xor-int/2addr p1, v1

    .line 16
    xor-int/2addr v1, v2

    .line 17
    and-int/2addr p1, v1

    .line 18
    const/4 v1, 0x0

    .line 19
    if-gez p1, :cond_0

    .line 21
    move v2, v1

    .line 22
    :cond_0
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 29
    move-result-wide v1

    .line 30
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 33
    move-result p0

    .line 34
    invoke-virtual {v0, p1, p0}, Landroidx/compose/ui/text/f;->u(II)Landroidx/compose/ui/text/f;

    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

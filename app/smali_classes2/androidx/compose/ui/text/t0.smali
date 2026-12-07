.class public final Landroidx/compose/ui/text/t0;
.super Ljava/lang/Object;
.source "Paragraph.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u001aw\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0008\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\u0008\u0002\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00050\u00042\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001aw\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0014\u0008\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\u0008\u0002\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00050\u00042\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001aw\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0014\u0008\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\u0008\u0002\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00050\u00042\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001au\u0010!\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0014\u0008\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\u0008\u0002\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00050\u00042\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008!\u0010\"\u001a3\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008%\u0010&\u001a3\u0010\'\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008\'\u0010(\u001a1\u0010)\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008)\u0010*\u001a\u0013\u0010+\u001a\u00020\n*\u00020\u000eH\u0000\u00a2\u0006\u0004\u0008+\u0010,\"\u0014\u0010.\u001a\u00020\n8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008%\u0010-\u00a8\u0006/"
    }
    d2 = {
        "",
        "text",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/z3;",
        "spanStyles",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "",
        "maxLines",
        "",
        "ellipsis",
        "",
        "width",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/text/font/x$b;",
        "resourceLoader",
        "Landroidx/compose/ui/text/o0;",
        "c",
        "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)Landroidx/compose/ui/text/o0;",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "b",
        "(Ljava/lang/String;Landroidx/compose/ui/text/v4;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IZ)Landroidx/compose/ui/text/o0;",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "g",
        "(Ljava/lang/String;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IZ)Landroidx/compose/ui/text/o0;",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "i",
        "(Ljava/lang/String;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;II)Landroidx/compose/ui/text/o0;",
        "Landroidx/compose/ui/text/r0;",
        "paragraphIntrinsics",
        "a",
        "(Landroidx/compose/ui/text/r0;IZF)Landroidx/compose/ui/text/o0;",
        "k",
        "(Landroidx/compose/ui/text/r0;JIZ)Landroidx/compose/ui/text/o0;",
        "m",
        "(Landroidx/compose/ui/text/r0;JII)Landroidx/compose/ui/text/o0;",
        "o",
        "(F)I",
        "I",
        "DefaultMaxLines",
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


# static fields
.field public static final a:I = 0x7fffffff


# direct methods
.method public static final a(Landroidx/compose/ui/text/r0;IZF)Landroidx/compose/ui/text/o0;
    .locals 6
    .param p0    # Landroidx/compose/ui/text/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Paragraph that takes maximum allowed width is deprecated, pass constraints instead."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Paragraph(paragraphIntrinsics, Constraints(maxWidth = ceil(width).toInt()), maxLines, ellipsis)"
            imports = {
                "kotlin.math.ceil",
                "androidx.compose.ui.unit.Constraints"
            }
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    sget-object p2, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    .line 11
    move-result p2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object p2, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 21
    move-result p2

    .line 22
    :goto_0
    invoke-static {p3}, Landroidx/compose/ui/text/t0;->o(F)I

    .line 25
    move-result v1

    .line 26
    const/16 v4, 0xd

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v0, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 35
    move-result-wide v0

    .line 36
    invoke-static {p0, p1, p2, v0, v1}, Landroidx/compose/ui/text/platform/j;->b(Landroidx/compose/ui/text/r0;IIJ)Landroidx/compose/ui/text/o0;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static final b(Ljava/lang/String;Landroidx/compose/ui/text/v4;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IZ)Landroidx/compose/ui/text/o0;
    .locals 11
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/text/v4;",
            "F",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/y$b;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/z3;",
            ">;>;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;IZ)",
            "Landroidx/compose/ui/text/o0;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Paragraph that takes maximum allowed width is deprecated, pass constraints instead."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Paragraph(text, style, Constraints(maxWidth = ceil(width).toInt()), density, fontFamilyResolver, spanStyles, placeholders, maxLines, ellipsis)"
            imports = {
                "kotlin.math.ceil",
                "androidx.compose.ui.unit.Constraints"
            }
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    if-eqz p8, :cond_0

    .line 8
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    .line 11
    move-result v0

    .line 12
    :goto_0
    move v6, v0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :goto_1
    invoke-static {p2}, Landroidx/compose/ui/text/t0;->o(F)I

    .line 22
    move-result v1

    .line 23
    const/16 v4, 0xd

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v0, 0x0

    .line 27
    const/4 v2, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 32
    move-result-wide v7

    .line 33
    move-object v1, p0

    .line 34
    move-object v2, p1

    .line 35
    move-object v9, p3

    .line 36
    move-object v10, p4

    .line 37
    move-object/from16 v3, p5

    .line 39
    move-object/from16 v4, p6

    .line 41
    move/from16 v5, p7

    .line 43
    invoke-static/range {v1 .. v10}, Landroidx/compose/ui/text/platform/j;->c(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/ui/text/o0;

    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method public static final c(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)Landroidx/compose/ui/text/o0;
    .locals 0
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/text/font/x$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/text/v4;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/z3;",
            ">;>;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;IZF",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/x$b;",
            ")",
            "Landroidx/compose/ui/text/o0;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Font.ResourceLoader is deprecated, instead pass FontFamily.Resolver"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Paragraph(text, style, spanStyles, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/ui/text/platform/j;->a(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)Landroidx/compose/ui/text/o0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/text/r0;IZFILjava/lang/Object;)Landroidx/compose/ui/text/o0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const p1, 0x7fffffff

    .line 8
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 10
    if-eqz p4, :cond_1

    .line 12
    const/4 p2, 0x0

    .line 13
    :cond_1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/text/t0;->a(Landroidx/compose/ui/text/r0;IZF)Landroidx/compose/ui/text/o0;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static e(Ljava/lang/String;Landroidx/compose/ui/text/v4;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IZILjava/lang/Object;)Landroidx/compose/ui/text/o0;
    .locals 11

    .prologue
    .line 1
    move/from16 v0, p9

    .line 3
    and-int/lit8 v1, v0, 0x20

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 9
    move-object v7, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object/from16 v7, p5

    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x40

    .line 15
    if-eqz v1, :cond_1

    .line 17
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 19
    move-object v8, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object/from16 v8, p6

    .line 23
    :goto_1
    and-int/lit16 v1, v0, 0x80

    .line 25
    if-eqz v1, :cond_2

    .line 27
    const v1, 0x7fffffff

    .line 30
    move v9, v1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move/from16 v9, p7

    .line 34
    :goto_2
    and-int/lit16 v0, v0, 0x100

    .line 36
    if-eqz v0, :cond_3

    .line 38
    const/4 v0, 0x0

    .line 39
    move v10, v0

    .line 40
    :goto_3
    move-object v2, p0

    .line 41
    move-object v3, p1

    .line 42
    move v4, p2

    .line 43
    move-object v5, p3

    .line 44
    move-object v6, p4

    .line 45
    goto :goto_4

    .line 46
    :cond_3
    move/from16 v10, p8

    .line 48
    goto :goto_3

    .line 49
    :goto_4
    invoke-static/range {v2 .. v10}, Landroidx/compose/ui/text/t0;->b(Ljava/lang/String;Landroidx/compose/ui/text/v4;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IZ)Landroidx/compose/ui/text/o0;

    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method

.method public static f(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;ILjava/lang/Object;)Landroidx/compose/ui/text/o0;
    .locals 9

    .prologue
    .line 1
    and-int/lit8 v0, p9, 0x4

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 7
    :cond_0
    move-object v2, p2

    .line 8
    and-int/lit8 p2, p9, 0x8

    .line 10
    if-eqz p2, :cond_1

    .line 12
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    and-int/lit8 p2, p9, 0x10

    .line 17
    if-eqz p2, :cond_2

    .line 19
    const p4, 0x7fffffff

    .line 22
    :cond_2
    move v4, p4

    .line 23
    and-int/lit8 p2, p9, 0x20

    .line 25
    if-eqz p2, :cond_3

    .line 27
    const/4 p5, 0x0

    .line 28
    :cond_3
    move-object v0, p0

    .line 29
    move-object v1, p1

    .line 30
    move v5, p5

    .line 31
    move v6, p6

    .line 32
    move-object/from16 v7, p7

    .line 34
    move-object/from16 v8, p8

    .line 36
    invoke-static/range {v0 .. v8}, Landroidx/compose/ui/text/platform/j;->a(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)Landroidx/compose/ui/text/o0;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static final g(Ljava/lang/String;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IZ)Landroidx/compose/ui/text/o0;
    .locals 11
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Paragraph that takes `ellipsis: Boolean` is deprecated, pass TextOverflow instead."
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    if-eqz p9, :cond_0

    .line 8
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    .line 11
    move-result v0

    .line 12
    :goto_0
    move-object v1, p0

    .line 13
    move-object v2, p1

    .line 14
    move-wide v7, p2

    .line 15
    move-object v9, p4

    .line 16
    move-object/from16 v10, p5

    .line 18
    move-object/from16 v3, p6

    .line 20
    move-object/from16 v4, p7

    .line 22
    move/from16 v5, p8

    .line 24
    move v6, v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 29
    move-result v0

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    invoke-static/range {v1 .. v10}, Landroidx/compose/ui/text/platform/j;->c(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/ui/text/o0;

    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static h(Ljava/lang/String;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IZILjava/lang/Object;)Landroidx/compose/ui/text/o0;
    .locals 12

    .prologue
    .line 1
    move/from16 v0, p10

    .line 3
    and-int/lit8 v1, v0, 0x20

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 9
    move-object v8, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object/from16 v8, p6

    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x40

    .line 15
    if-eqz v1, :cond_1

    .line 17
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 19
    move-object v9, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object/from16 v9, p7

    .line 23
    :goto_1
    and-int/lit16 v1, v0, 0x80

    .line 25
    if-eqz v1, :cond_2

    .line 27
    const v1, 0x7fffffff

    .line 30
    move v10, v1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move/from16 v10, p8

    .line 34
    :goto_2
    and-int/lit16 v0, v0, 0x100

    .line 36
    if-eqz v0, :cond_3

    .line 38
    const/4 v0, 0x0

    .line 39
    move v11, v0

    .line 40
    :goto_3
    move-object v2, p0

    .line 41
    move-object v3, p1

    .line 42
    move-wide v4, p2

    .line 43
    move-object/from16 v6, p4

    .line 45
    move-object/from16 v7, p5

    .line 47
    goto :goto_4

    .line 48
    :cond_3
    move/from16 v11, p9

    .line 50
    goto :goto_3

    .line 51
    :goto_4
    invoke-static/range {v2 .. v11}, Landroidx/compose/ui/text/t0;->g(Ljava/lang/String;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IZ)Landroidx/compose/ui/text/o0;

    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public static final i(Ljava/lang/String;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;II)Landroidx/compose/ui/text/o0;
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/text/v4;",
            "J",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/y$b;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/z3;",
            ">;>;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;II)",
            "Landroidx/compose/ui/text/o0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move v0, p8

    .line 2
    move-object p8, p4

    .line 3
    move p4, v0

    .line 4
    move v0, p9

    .line 5
    move-object p9, p5

    .line 6
    move p5, v0

    .line 7
    move-wide v0, p2

    .line 8
    move-object p2, p6

    .line 9
    move-object p3, p7

    .line 10
    move-wide p6, v0

    .line 11
    invoke-static/range {p0 .. p9}, Landroidx/compose/ui/text/platform/j;->c(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/ui/text/o0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static j(Ljava/lang/String;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IIILjava/lang/Object;)Landroidx/compose/ui/text/o0;
    .locals 12

    .prologue
    .line 1
    move/from16 v0, p10

    .line 3
    and-int/lit8 v1, v0, 0x20

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 9
    move-object v4, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object/from16 v4, p6

    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x40

    .line 15
    if-eqz v1, :cond_1

    .line 17
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 19
    move-object v5, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object/from16 v5, p7

    .line 23
    :goto_1
    and-int/lit16 v1, v0, 0x80

    .line 25
    if-eqz v1, :cond_2

    .line 27
    const v1, 0x7fffffff

    .line 30
    move v6, v1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move/from16 v6, p8

    .line 34
    :goto_2
    and-int/lit16 v0, v0, 0x100

    .line 36
    if-eqz v0, :cond_3

    .line 38
    sget-object v0, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 46
    move-result v0

    .line 47
    move v7, v0

    .line 48
    :goto_3
    move-object v2, p0

    .line 49
    move-object v3, p1

    .line 50
    move-wide v8, p2

    .line 51
    move-object/from16 v10, p4

    .line 53
    move-object/from16 v11, p5

    .line 55
    goto :goto_4

    .line 56
    :cond_3
    move/from16 v7, p9

    .line 58
    goto :goto_3

    .line 59
    :goto_4
    invoke-static/range {v2 .. v11}, Landroidx/compose/ui/text/platform/j;->c(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/ui/text/o0;

    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public static final k(Landroidx/compose/ui/text/r0;JIZ)Landroidx/compose/ui/text/o0;
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Paragraph that takes ellipsis: Boolean is deprecated, pass TextOverflow instead."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Paragraph(paragraphIntrinsics, constraints, maxLines, if (ellipsis) TextOverflow.Ellipsis else TextOverflow.Clip"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    if-eqz p4, :cond_0

    .line 3
    sget-object p4, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 5
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    .line 11
    move-result p4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object p4, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 15
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 21
    move-result p4

    .line 22
    :goto_0
    invoke-static {p0, p3, p4, p1, p2}, Landroidx/compose/ui/text/platform/j;->b(Landroidx/compose/ui/text/r0;IIJ)Landroidx/compose/ui/text/o0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static synthetic l(Landroidx/compose/ui/text/r0;JIZILjava/lang/Object;)Landroidx/compose/ui/text/o0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const p3, 0x7fffffff

    .line 8
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 10
    if-eqz p5, :cond_1

    .line 12
    const/4 p4, 0x0

    .line 13
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/t0;->k(Landroidx/compose/ui/text/r0;JIZ)Landroidx/compose/ui/text/o0;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final m(Landroidx/compose/ui/text/r0;JII)Landroidx/compose/ui/text/o0;
    .locals 0
    .param p0    # Landroidx/compose/ui/text/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p3, p4, p1, p2}, Landroidx/compose/ui/text/platform/j;->b(Landroidx/compose/ui/text/r0;IIJ)Landroidx/compose/ui/text/o0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static n(Landroidx/compose/ui/text/r0;JIIILjava/lang/Object;)Landroidx/compose/ui/text/o0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const p3, 0x7fffffff

    .line 8
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 10
    if-eqz p5, :cond_1

    .line 12
    sget-object p4, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 14
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 20
    move-result p4

    .line 21
    :cond_1
    invoke-static {p0, p3, p4, p1, p2}, Landroidx/compose/ui/text/platform/j;->b(Landroidx/compose/ui/text/r0;IIJ)Landroidx/compose/ui/text/o0;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static final o(F)I
    .locals 2

    .prologue
    .line 1
    float-to-double v0, p0

    .line 2
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 5
    move-result-wide v0

    .line 6
    double-to-float p0, v0

    .line 7
    float-to-int p0, p0

    .line 8
    return p0
.end method

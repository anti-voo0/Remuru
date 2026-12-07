.class public final Landroidx/compose/ui/text/j0;
.super Ljava/lang/Object;
.source "MultiParagraphIntrinsics.kt"

# interfaces
.implements Landroidx/compose/ui/text/r0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMultiParagraphIntrinsics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,157:1\n1284#2:158\n1286#2:164\n1285#2,3:165\n151#3,2:159\n35#3,3:161\n39#3:168\n153#3:169\n103#3:170\n35#3,5:171\n104#3:176\n169#3,12:177\n169#3,12:189\n*S KotlinDebug\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics\n*L\n98#1:158\n98#1:164\n98#1:165,3\n98#1:159,2\n98#1:161,3\n98#1:168\n98#1:169\n125#1:170\n125#1:171,5\n125#1:176\n79#1:177,12\n85#1:189,12\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fB=\u0008\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u000e\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR#\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u001b\u0010#\u001a\u00020\u001f8VX\u0096\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\u001b\u0010\"R\u001b\u0010&\u001a\u00020\u001f8VX\u0096\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008$\u0010!\u001a\u0004\u0008%\u0010\"R \u0010)\u001a\u0008\u0012\u0004\u0012\u00020\'0\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008%\u0010\u001c\u001a\u0004\u0008(\u0010\u001eR\u0014\u0010,\u001a\u00020*8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010+\u00a8\u0006-"
    }
    d2 = {
        "Landroidx/compose/ui/text/j0;",
        "Landroidx/compose/ui/text/r0;",
        "Landroidx/compose/ui/text/f;",
        "annotatedString",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "<init>",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V",
        "Landroidx/compose/ui/text/font/x$b;",
        "resourceLoader",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)V",
        "Landroidx/compose/ui/text/u0;",
        "defaultStyle",
        "l",
        "(Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/u0;",
        "a",
        "Landroidx/compose/ui/text/f;",
        "g",
        "()Landroidx/compose/ui/text/f;",
        "b",
        "Ljava/util/List;",
        "i",
        "()Ljava/util/List;",
        "",
        "c",
        "Lkotlin/Lazy;",
        "()F",
        "minIntrinsicWidth",
        "d",
        "e",
        "maxIntrinsicWidth",
        "Landroidx/compose/ui/text/q0;",
        "h",
        "infoList",
        "",
        "()Z",
        "hasStaleResolvedFonts",
        "ui-text"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMultiParagraphIntrinsics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,157:1\n1284#2:158\n1286#2:164\n1285#2,3:165\n151#3,2:159\n35#3,3:161\n39#3:168\n153#3:169\n103#3:170\n35#3,5:171\n104#3:176\n169#3,12:177\n169#3,12:189\n*S KotlinDebug\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics\n*L\n98#1:158\n98#1:164\n98#1:165,3\n98#1:159,2\n98#1:161,3\n98#1:168\n98#1:169\n125#1:170\n125#1:171,5\n125#1:176\n79#1:177,12\n85#1:189,12\n*E\n"
    }
.end annotation


# static fields
.field public static final f:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/text/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/q0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/font/x$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/x$b;",
            ")V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Font.ResourceLoader is deprecated, call with fontFamilyResolver"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "MultiParagraphIntrinsics(annotatedString, style, placeholders, density, fontFamilyResolver)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 30
    invoke-static {p5}, Landroidx/compose/ui/text/font/s;->a(Landroidx/compose/ui/text/font/x$b;)Landroidx/compose/ui/text/font/y$b;

    move-result-object v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 31
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/j0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V
    .locals 18
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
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
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/y$b;",
            ")V"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v1, v0, Landroidx/compose/ui/text/j0;->a:Landroidx/compose/ui/text/f;

    move-object/from16 v2, p3

    .line 3
    iput-object v2, v0, Landroidx/compose/ui/text/j0;->b:Ljava/util/List;

    .line 4
    sget-object v2, Lkotlin/LazyThreadSafetyMode;->NONE:Lkotlin/LazyThreadSafetyMode;

    new-instance v3, Landroidx/compose/ui/text/h0;

    invoke-direct {v3, v0}, Landroidx/compose/ui/text/h0;-><init>(Landroidx/compose/ui/text/j0;)V

    invoke-static {v2, v3}, Lkotlin/LazyKt;->b(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v3

    iput-object v3, v0, Landroidx/compose/ui/text/j0;->c:Lkotlin/Lazy;

    .line 5
    new-instance v3, Landroidx/compose/ui/text/i0;

    invoke-direct {v3, v0}, Landroidx/compose/ui/text/i0;-><init>(Landroidx/compose/ui/text/j0;)V

    invoke-static {v2, v3}, Lkotlin/LazyKt;->b(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v2

    iput-object v2, v0, Landroidx/compose/ui/text/j0;->d:Lkotlin/Lazy;

    .line 6
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/text/v4;->n0()Landroidx/compose/ui/text/u0;

    move-result-object v2

    .line 7
    invoke-static {v1, v2}, Landroidx/compose/ui/text/l;->B(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/u0;)Ljava/util/List;

    move-result-object v3

    .line 8
    new-instance v4, Ljava/util/ArrayList;

    move-object v5, v3

    check-cast v5, Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 9
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v3, :cond_1

    .line 10
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    .line 11
    check-cast v7, Landroidx/compose/ui/text/f$e;

    .line 12
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->i()I

    move-result v8

    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->g()I

    move-result v9

    invoke-static {v1, v8, v9}, Landroidx/compose/ui/text/l;->k(Landroidx/compose/ui/text/f;II)Landroidx/compose/ui/text/f;

    move-result-object v8

    .line 13
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroidx/compose/ui/text/u0;

    .line 14
    invoke-direct {v0, v9, v2}, Landroidx/compose/ui/text/j0;->l(Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/u0;

    move-result-object v9

    .line 15
    new-instance v10, Landroidx/compose/ui/text/q0;

    .line 16
    invoke-virtual {v8}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    move-result-object v12

    move-object/from16 v11, p2

    .line 17
    invoke-virtual {v11, v9}, Landroidx/compose/ui/text/v4;->c0(Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/v4;

    move-result-object v13

    .line 18
    invoke-virtual {v8}, Landroidx/compose/ui/text/f;->d()Ljava/util/List;

    move-result-object v8

    if-nez v8, :cond_0

    .line 19
    sget-object v8, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    :cond_0
    move-object v14, v8

    .line 20
    iget-object v8, v0, Landroidx/compose/ui/text/j0;->b:Ljava/util/List;

    .line 21
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->i()I

    move-result v9

    .line 22
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->g()I

    move-result v15

    .line 23
    invoke-static {v8, v9, v15}, Landroidx/compose/ui/text/k0;->a(Ljava/util/List;II)Ljava/util/List;

    move-result-object v15

    .line 24
    new-instance v11, Landroidx/compose/ui/text/platform/h;

    move-object/from16 v17, p4

    move-object/from16 v16, p5

    invoke-direct/range {v11 .. v17}, Landroidx/compose/ui/text/platform/h;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;)V

    .line 25
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->i()I

    move-result v8

    .line 26
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->g()I

    move-result v7

    .line 27
    invoke-direct {v10, v11, v8, v7}, Landroidx/compose/ui/text/q0;-><init>(Landroidx/compose/ui/text/r0;II)V

    .line 28
    invoke-interface {v4, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    .line 29
    :cond_1
    iput-object v4, v0, Landroidx/compose/ui/text/j0;->e:Ljava/util/List;

    return-void
.end method

.method public static synthetic c(Landroidx/compose/ui/text/j0;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/text/j0;->j(Landroidx/compose/ui/text/j0;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Landroidx/compose/ui/text/j0;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/text/j0;->k(Landroidx/compose/ui/text/j0;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic f(Landroidx/compose/ui/text/j0;Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/u0;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/text/j0;->l(Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/u0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final j(Landroidx/compose/ui/text/j0;)F
    .locals 7

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/text/j0;->e:Ljava/util/List;

    .line 3
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 p0, 0x0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Landroidx/compose/ui/text/q0;

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/text/q0;->g()Landroidx/compose/ui/text/r0;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Landroidx/compose/ui/text/r0;->e()F

    .line 26
    move-result v1

    .line 27
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 30
    move-result v2

    .line 31
    const/4 v3, 0x1

    .line 32
    if-gt v3, v2, :cond_2

    .line 34
    :goto_0
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    move-result-object v4

    .line 38
    move-object v5, v4

    .line 39
    check-cast v5, Landroidx/compose/ui/text/q0;

    .line 41
    invoke-virtual {v5}, Landroidx/compose/ui/text/q0;->g()Landroidx/compose/ui/text/r0;

    .line 44
    move-result-object v5

    .line 45
    invoke-interface {v5}, Landroidx/compose/ui/text/r0;->e()F

    .line 48
    move-result v5

    .line 49
    invoke-static {v1, v5}, Ljava/lang/Float;->compare(FF)I

    .line 52
    move-result v6

    .line 53
    if-gez v6, :cond_1

    .line 55
    move-object v0, v4

    .line 56
    move v1, v5

    .line 57
    :cond_1
    if-eq v3, v2, :cond_2

    .line 59
    add-int/lit8 v3, v3, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move-object p0, v0

    .line 63
    :goto_1
    check-cast p0, Landroidx/compose/ui/text/q0;

    .line 65
    if-eqz p0, :cond_3

    .line 67
    invoke-virtual {p0}, Landroidx/compose/ui/text/q0;->g()Landroidx/compose/ui/text/r0;

    .line 70
    move-result-object p0

    .line 71
    if-eqz p0, :cond_3

    .line 73
    invoke-interface {p0}, Landroidx/compose/ui/text/r0;->e()F

    .line 76
    move-result p0

    .line 77
    return p0

    .line 78
    :cond_3
    const/4 p0, 0x0

    .line 79
    return p0
.end method

.method private static final k(Landroidx/compose/ui/text/j0;)F
    .locals 7

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/text/j0;->e:Ljava/util/List;

    .line 3
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 p0, 0x0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Landroidx/compose/ui/text/q0;

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/text/q0;->g()Landroidx/compose/ui/text/r0;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Landroidx/compose/ui/text/r0;->b()F

    .line 26
    move-result v1

    .line 27
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 30
    move-result v2

    .line 31
    const/4 v3, 0x1

    .line 32
    if-gt v3, v2, :cond_2

    .line 34
    :goto_0
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    move-result-object v4

    .line 38
    move-object v5, v4

    .line 39
    check-cast v5, Landroidx/compose/ui/text/q0;

    .line 41
    invoke-virtual {v5}, Landroidx/compose/ui/text/q0;->g()Landroidx/compose/ui/text/r0;

    .line 44
    move-result-object v5

    .line 45
    invoke-interface {v5}, Landroidx/compose/ui/text/r0;->b()F

    .line 48
    move-result v5

    .line 49
    invoke-static {v1, v5}, Ljava/lang/Float;->compare(FF)I

    .line 52
    move-result v6

    .line 53
    if-gez v6, :cond_1

    .line 55
    move-object v0, v4

    .line 56
    move v1, v5

    .line 57
    :cond_1
    if-eq v3, v2, :cond_2

    .line 59
    add-int/lit8 v3, v3, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move-object p0, v0

    .line 63
    :goto_1
    check-cast p0, Landroidx/compose/ui/text/q0;

    .line 65
    if-eqz p0, :cond_3

    .line 67
    invoke-virtual {p0}, Landroidx/compose/ui/text/q0;->g()Landroidx/compose/ui/text/r0;

    .line 70
    move-result-object p0

    .line 71
    if-eqz p0, :cond_3

    .line 73
    invoke-interface {p0}, Landroidx/compose/ui/text/r0;->b()F

    .line 76
    move-result p0

    .line 77
    return p0

    .line 78
    :cond_3
    const/4 p0, 0x0

    .line 79
    return p0
.end method

.method private final l(Landroidx/compose/ui/text/u0;Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/u0;
    .locals 15

    .prologue
    .line 1
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/u0;->y()I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Landroidx/compose/ui/text/style/o;->b:Landroidx/compose/ui/text/style/o$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/text/style/o;->f()I

    .line 13
    move-result v1

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/text/u0;->y()I

    .line 19
    move-result v4

    .line 20
    const/16 v13, 0x1fd

    .line 22
    const/4 v14, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const-wide/16 v5, 0x0

    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v8, 0x0

    .line 28
    const/4 v9, 0x0

    .line 29
    const/4 v10, 0x0

    .line 30
    const/4 v11, 0x0

    .line 31
    const/4 v12, 0x0

    .line 32
    move-object/from16 v2, p1

    .line 34
    invoke-static/range {v2 .. v14}, Landroidx/compose/ui/text/u0;->j(Landroidx/compose/ui/text/u0;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/u0;

    .line 37
    move-result-object v0

    .line 38
    return-object v0

    .line 39
    :cond_0
    return-object p1
.end method


# virtual methods
.method public a()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/j0;->e:Ljava/util/List;

    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Ljava/util/Collection;

    .line 6
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    if-ge v3, v1, :cond_1

    .line 14
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Landroidx/compose/ui/text/q0;

    .line 20
    invoke-virtual {v4}, Landroidx/compose/ui/text/q0;->g()Landroidx/compose/ui/text/r0;

    .line 23
    move-result-object v4

    .line 24
    invoke-interface {v4}, Landroidx/compose/ui/text/r0;->a()Z

    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 30
    const/4 v0, 0x1

    .line 31
    return v0

    .line 32
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return v2
.end method

.method public b()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/j0;->c:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public e()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/j0;->d:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final g()Landroidx/compose/ui/text/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/j0;->a:Landroidx/compose/ui/text/f;

    .line 3
    return-object v0
.end method

.method public final h()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/q0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/j0;->e:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/j0;->b:Ljava/util/List;

    .line 3
    return-object v0
.end method

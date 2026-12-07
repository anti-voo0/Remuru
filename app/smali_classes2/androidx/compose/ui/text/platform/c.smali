.class public final Landroidx/compose/ui/text/platform/c;
.super Ljava/lang/Object;
.source "AndroidFontListTypeface.android.kt"

# interfaces
.implements Landroidx/compose/ui/text/platform/q;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/platform/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidFontListTypeface.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidFontListTypeface\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,175:1\n231#2,2:176\n35#2,5:178\n233#2:183\n151#2,2:184\n35#2,5:186\n153#2:191\n483#2,3:192\n35#2,3:195\n486#2,3:198\n39#2:201\n489#2:202\n35#2,5:207\n81#3,4:203\n99#3,5:236\n99#3,5:241\n365#4,3:212\n329#4,6:215\n339#4,3:222\n342#4,9:226\n368#4:235\n1399#5:221\n1270#5:225\n*S KotlinDebug\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidFontListTypeface\n*L\n68#1:176,2\n68#1:178,5\n68#1:183\n71#1:184,2\n71#1:186,5\n71#1:191\n75#1:192,3\n75#1:195,3\n75#1:198,3\n75#1:201\n75#1:202\n80#1:207,5\n77#1:203,4\n101#1:236,5\n104#1:241,5\n99#1:212,3\n99#1:215,6\n99#1:222,3\n99#1:226,9\n99#1:235\n99#1:221\n99#1:225\n*E\n"
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "This is not supported after downloadable fonts."
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0016B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001c\u0008\u0002\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007\u0018\u00010\u0006\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u000c\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00130\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u001e8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008\u0016\u0010!\u00a8\u0006\""
    }
    d2 = {
        "Landroidx/compose/ui/text/platform/c;",
        "Landroidx/compose/ui/text/platform/q;",
        "Landroidx/compose/ui/text/font/k0;",
        "fontFamily",
        "Landroid/content/Context;",
        "context",
        "",
        "Lkotlin/Pair;",
        "Landroidx/compose/ui/text/font/v0;",
        "Landroidx/compose/ui/text/font/q0;",
        "necessaryStyles",
        "Landroidx/compose/ui/text/font/p0;",
        "fontMatcher",
        "<init>",
        "(Landroidx/compose/ui/text/font/k0;Landroid/content/Context;Ljava/util/List;Landroidx/compose/ui/text/font/p0;)V",
        "fontWeight",
        "fontStyle",
        "Landroidx/compose/ui/text/font/r0;",
        "synthesis",
        "Landroid/graphics/Typeface;",
        "b",
        "(Landroidx/compose/ui/text/font/v0;II)Landroid/graphics/Typeface;",
        "a",
        "Landroidx/compose/ui/text/font/p0;",
        "d",
        "()Landroidx/compose/ui/text/font/p0;",
        "Landroidx/collection/h3;",
        "Landroidx/compose/ui/text/font/x;",
        "Landroidx/collection/h3;",
        "loadedTypefaces",
        "Landroidx/compose/ui/text/font/y;",
        "c",
        "Landroidx/compose/ui/text/font/y;",
        "()Landroidx/compose/ui/text/font/y;",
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
        "SMAP\nAndroidFontListTypeface.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidFontListTypeface\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,175:1\n231#2,2:176\n35#2,5:178\n233#2:183\n151#2,2:184\n35#2,5:186\n153#2:191\n483#2,3:192\n35#2,3:195\n486#2,3:198\n39#2:201\n489#2:202\n35#2,5:207\n81#3,4:203\n99#3,5:236\n99#3,5:241\n365#4,3:212\n329#4,6:215\n339#4,3:222\n342#4,9:226\n368#4:235\n1399#5:221\n1270#5:225\n*S KotlinDebug\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidFontListTypeface\n*L\n68#1:176,2\n68#1:178,5\n68#1:183\n71#1:184,2\n71#1:186,5\n71#1:191\n75#1:192,3\n75#1:195,3\n75#1:198,3\n75#1:201\n75#1:202\n80#1:207,5\n77#1:203,4\n101#1:236,5\n104#1:241,5\n99#1:212,3\n99#1:215,6\n99#1:222,3\n99#1:226,9\n99#1:235\n99#1:221\n99#1:225\n*E\n"
    }
.end annotation


# static fields
.field private static final d:Landroidx/compose/ui/text/platform/c$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final e:I = 0x8

.field private static final f:Landroidx/compose/ui/text/font/p0;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/compose/ui/text/font/p0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/h3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/h3<",
            "Landroidx/compose/ui/text/font/x;",
            "Landroid/graphics/Typeface;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/text/font/y;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/platform/c$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/text/platform/c;->d:Landroidx/compose/ui/text/platform/c$a;

    .line 8
    new-instance v0, Landroidx/compose/ui/text/font/p0;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/compose/ui/text/platform/c;->f:Landroidx/compose/ui/text/font/p0;

    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/font/k0;Landroid/content/Context;Ljava/util/List;Landroidx/compose/ui/text/font/p0;)V
    .locals 7
    .param p1    # Landroidx/compose/ui/text/font/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/text/font/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/font/k0;",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Landroidx/compose/ui/text/font/v0;",
            "Landroidx/compose/ui/text/font/q0;",
            ">;>;",
            "Landroidx/compose/ui/text/font/p0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p4, p0, Landroidx/compose/ui/text/platform/c;->a:Landroidx/compose/ui/text/font/p0;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/k0;->x()Ljava/util/List;

    move-result-object p4

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p4}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    move-object v1, p4

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    .line 6
    invoke-interface {p4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 7
    move-object v5, v4

    check-cast v5, Landroidx/compose/ui/text/font/x;

    .line 8
    invoke-interface {v5}, Landroidx/compose/ui/text/font/x;->c()I

    move-result v5

    sget-object v6, Landroidx/compose/ui/text/font/o0;->b:Landroidx/compose/ui/text/font/o0$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Landroidx/compose/ui/text/font/o0;->b()I

    move-result v6

    if-ne v5, v6, :cond_0

    .line 10
    invoke-interface {v0, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    if-eqz p3, :cond_4

    .line 11
    new-instance p4, Ljava/util/ArrayList;

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {p4, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    move-object v1, p3

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    move v3, v2

    :goto_1
    if-ge v3, v1, :cond_2

    .line 13
    invoke-interface {p3, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 14
    check-cast v4, Lkotlin/Pair;

    invoke-virtual {v4}, Lkotlin/Pair;->a()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/text/font/v0;

    invoke-virtual {v4}, Lkotlin/Pair;->b()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/compose/ui/text/font/q0;

    invoke-virtual {v4}, Landroidx/compose/ui/text/font/q0;->j()I

    move-result v4

    .line 15
    iget-object v6, p0, Landroidx/compose/ui/text/platform/c;->a:Landroidx/compose/ui/text/font/p0;

    invoke-virtual {v6, v0, v5, v4}, Landroidx/compose/ui/text/font/p0;->e(Ljava/util/List;Landroidx/compose/ui/text/font/v0;I)Ljava/util/List;

    move-result-object v4

    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/compose/ui/text/font/x;

    .line 16
    invoke-interface {p4, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    .line 17
    :cond_2
    invoke-static {p4}, Landroidx/compose/ui/util/e;->f(Ljava/util/List;)Ljava/util/List;

    move-result-object p3

    .line 18
    new-instance p4, Landroidx/collection/s2;

    move-object v1, p3

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-direct {p4, v3}, Landroidx/collection/s2;-><init>(I)V

    .line 19
    new-instance v3, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    invoke-interface {p3}, Ljava/util/Collection;->size()I

    move-result p3

    move v4, v2

    :goto_2
    if-ge v4, p3, :cond_5

    .line 21
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    .line 22
    move-object v6, v5

    check-cast v6, Landroidx/compose/ui/text/font/x;

    .line 23
    invoke-virtual {p4, v6}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_4
    const/4 v3, 0x0

    :cond_5
    if-nez v3, :cond_6

    goto :goto_3

    :cond_6
    move-object v0, v3

    .line 24
    :goto_3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result p3

    if-eqz p3, :cond_7

    const-string p3, "Could not match font"

    .line 25
    invoke-static {p3}, Lz0/a;->g(Ljava/lang/String;)V

    .line 26
    :cond_7
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    move-result-object p3

    .line 27
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result p4

    :goto_4
    if-ge v2, p4, :cond_8

    .line 28
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 29
    check-cast v1, Landroidx/compose/ui/text/font/x;

    .line 30
    :try_start_0
    sget-object v3, Landroidx/compose/ui/text/platform/r;->a:Landroidx/compose/ui/text/platform/r;

    invoke-virtual {v3, p2, v1}, Landroidx/compose/ui/text/platform/r;->b(Landroid/content/Context;Landroidx/compose/ui/text/font/x;)Landroid/graphics/Typeface;

    move-result-object v3

    invoke-virtual {p3, v1, v3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    .line 31
    :catch_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Cannot create Typeface from "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lz0/a;->g(Ljava/lang/String;)V

    :goto_5
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    .line 32
    :cond_8
    iput-object p3, p0, Landroidx/compose/ui/text/platform/c;->b:Landroidx/collection/h3;

    .line 33
    iput-object p1, p0, Landroidx/compose/ui/text/platform/c;->c:Landroidx/compose/ui/text/font/y;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/font/k0;Landroid/content/Context;Ljava/util/List;Landroidx/compose/ui/text/font/p0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    .line 34
    sget-object p4, Landroidx/compose/ui/text/platform/c;->f:Landroidx/compose/ui/text/font/p0;

    .line 35
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/platform/c;-><init>(Landroidx/compose/ui/text/font/k0;Landroid/content/Context;Ljava/util/List;Landroidx/compose/ui/text/font/p0;)V

    return-void
.end method

.method public static final synthetic c()Landroidx/compose/ui/text/font/p0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/platform/c;->f:Landroidx/compose/ui/text/font/p0;

    .line 3
    return-object v0
.end method


# virtual methods
.method public a()Landroidx/compose/ui/text/font/y;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/c;->c:Landroidx/compose/ui/text/font/y;

    .line 3
    return-object v0
.end method

.method public b(Landroidx/compose/ui/text/font/v0;II)Landroid/graphics/Typeface;
    .locals 18
    .param p1    # Landroidx/compose/ui/text/font/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    new-instance v3, Ljava/util/ArrayList;

    .line 9
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 12
    iget-object v4, v0, Landroidx/compose/ui/text/platform/c;->b:Landroidx/collection/h3;

    .line 14
    iget-object v5, v4, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 16
    iget-object v4, v4, Landroidx/collection/h3;->a:[J

    .line 18
    array-length v6, v4

    .line 19
    add-int/lit8 v6, v6, -0x2

    .line 21
    if-ltz v6, :cond_3

    .line 23
    const/4 v7, 0x0

    .line 24
    move v8, v7

    .line 25
    :goto_0
    aget-wide v9, v4, v8

    .line 27
    not-long v11, v9

    .line 28
    const/4 v13, 0x7

    .line 29
    shl-long/2addr v11, v13

    .line 30
    and-long/2addr v11, v9

    .line 31
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 36
    and-long/2addr v11, v13

    .line 37
    cmp-long v11, v11, v13

    .line 39
    if-eqz v11, :cond_2

    .line 41
    sub-int v11, v8, v6

    .line 43
    not-int v11, v11

    .line 44
    ushr-int/lit8 v11, v11, 0x1f

    .line 46
    const/16 v12, 0x8

    .line 48
    rsub-int/lit8 v11, v11, 0x8

    .line 50
    move v13, v7

    .line 51
    :goto_1
    if-ge v13, v11, :cond_1

    .line 53
    const-wide/16 v14, 0xff

    .line 55
    and-long/2addr v14, v9

    .line 56
    const-wide/16 v16, 0x80

    .line 58
    cmp-long v14, v14, v16

    .line 60
    if-gez v14, :cond_0

    .line 62
    shl-int/lit8 v14, v8, 0x3

    .line 64
    add-int/2addr v14, v13

    .line 65
    aget-object v14, v5, v14

    .line 67
    check-cast v14, Landroidx/compose/ui/text/font/x;

    .line 69
    invoke-interface {v3, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 72
    :cond_0
    shr-long/2addr v9, v12

    .line 73
    add-int/lit8 v13, v13, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    if-ne v11, v12, :cond_3

    .line 78
    :cond_2
    if-eq v8, v6, :cond_3

    .line 80
    add-int/lit8 v8, v8, 0x1

    .line 82
    goto :goto_0

    .line 83
    :cond_3
    iget-object v4, v0, Landroidx/compose/ui/text/platform/c;->a:Landroidx/compose/ui/text/font/p0;

    .line 85
    invoke-virtual {v4, v3, v1, v2}, Landroidx/compose/ui/text/font/p0;->e(Ljava/util/List;Landroidx/compose/ui/text/font/v0;I)Ljava/util/List;

    .line 88
    move-result-object v3

    .line 89
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Landroidx/compose/ui/text/font/x;

    .line 95
    if-eqz v3, :cond_5

    .line 97
    iget-object v4, v0, Landroidx/compose/ui/text/platform/c;->b:Landroidx/collection/h3;

    .line 99
    invoke-virtual {v4, v3}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    move-result-object v4

    .line 103
    check-cast v4, Landroid/graphics/Typeface;

    .line 105
    if-eqz v4, :cond_4

    .line 107
    move/from16 v5, p3

    .line 109
    invoke-static {v5, v4, v3, v1, v2}, Landroidx/compose/ui/text/font/t0;->a(ILjava/lang/Object;Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/v0;I)Ljava/lang/Object;

    .line 112
    move-result-object v1

    .line 113
    const-string v2, "null cannot be cast to non-null type android.graphics.Typeface"

    .line 115
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    check-cast v1, Landroid/graphics/Typeface;

    .line 120
    return-object v1

    .line 121
    :cond_4
    const-string v1, "Could not load typeface"

    .line 123
    invoke-static {v1}, Lz0/a;->h(Ljava/lang/String;)Ljava/lang/Void;

    .line 126
    new-instance v1, Lkotlin/KotlinNothingValueException;

    .line 128
    invoke-direct {v1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 131
    throw v1

    .line 132
    :cond_5
    const-string v1, "Could not load font"

    .line 134
    invoke-static {v1}, Lz0/a;->h(Ljava/lang/String;)Ljava/lang/Void;

    .line 137
    new-instance v1, Lkotlin/KotlinNothingValueException;

    .line 139
    invoke-direct {v1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 142
    throw v1
.end method

.method public final d()Landroidx/compose/ui/text/font/p0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/c;->a:Landroidx/compose/ui/text/font/p0;

    .line 3
    return-object v0
.end method

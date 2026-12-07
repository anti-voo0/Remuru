.class public final Lb1/b;
.super Ljava/lang/Object;
.source "PlaceholderExtensions.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPlaceholderExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/PlaceholderExtensions_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,93:1\n35#2,5:94\n13472#3,2:99\n*S KotlinDebug\n*F\n+ 1 PlaceholderExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/PlaceholderExtensions_androidKt\n*L\n35#1:94,5\n48#1:99,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a/\u0010\u0008\u001a\u00020\u0007*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a3\u0010\u000e\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\"\u001e\u0010\u0015\u001a\u00020\u000b*\u00020\u00108BX\u0082\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0011\u0010\u0012\"\u001e\u0010\u001b\u001a\u00020\u000b*\u00020\u00168BX\u0082\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroid/text/Spannable;",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "",
        "f",
        "(Landroid/text/Spannable;Ljava/util/List;Landroidx/compose/ui/unit/e;)V",
        "placeholder",
        "",
        "start",
        "end",
        "e",
        "(Landroid/text/Spannable;Landroidx/compose/ui/text/w0;IILandroidx/compose/ui/unit/e;)V",
        "Landroidx/compose/ui/unit/a0;",
        "a",
        "(J)I",
        "b",
        "(J)V",
        "spanUnit",
        "Landroidx/compose/ui/text/x0;",
        "c",
        "(I)I",
        "d",
        "(I)V",
        "spanVerticalAlign",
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
        "SMAP\nPlaceholderExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/PlaceholderExtensions_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,93:1\n35#2,5:94\n13472#3,2:99\n*S KotlinDebug\n*F\n+ 1 PlaceholderExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/PlaceholderExtensions_androidKt\n*L\n35#1:94,5\n48#1:99,2\n*E\n"
    }
.end annotation


# direct methods
.method private static final a(J)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/a0;->m(J)J

    .line 4
    move-result-wide p0

    .line 5
    sget-object v0, Landroidx/compose/ui/unit/c0;->b:Landroidx/compose/ui/unit/c0$a;

    .line 7
    invoke-static {v0, p0, p1}, Landroidx/compose/foundation/internal/d;->a(Landroidx/compose/ui/unit/c0$a;J)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/unit/c0;->a()J

    .line 21
    move-result-wide v0

    .line 22
    invoke-static {p0, p1, v0, v1}, Landroidx/compose/ui/unit/c0;->g(JJ)Z

    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_1

    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_1
    const/4 p0, 0x2

    .line 31
    return p0
.end method

.method private static synthetic b(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static final c(I)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/x0;->b:Landroidx/compose/ui/text/x0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/text/x0;->a()I

    .line 9
    move-result v1

    .line 10
    if-ne p0, v1, :cond_0

    .line 12
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/text/x0;->g()I

    .line 20
    move-result v1

    .line 21
    if-ne p0, v1, :cond_1

    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/text/x0;->b()I

    .line 31
    move-result v1

    .line 32
    if-ne p0, v1, :cond_2

    .line 34
    const/4 p0, 0x2

    .line 35
    return p0

    .line 36
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Landroidx/compose/ui/text/x0;->c()I

    .line 42
    move-result v1

    .line 43
    if-ne p0, v1, :cond_3

    .line 45
    const/4 p0, 0x3

    .line 46
    return p0

    .line 47
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Landroidx/compose/ui/text/x0;->f()I

    .line 53
    move-result v1

    .line 54
    if-ne p0, v1, :cond_4

    .line 56
    const/4 p0, 0x4

    .line 57
    return p0

    .line 58
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    invoke-static {}, Landroidx/compose/ui/text/x0;->d()I

    .line 64
    move-result v1

    .line 65
    if-ne p0, v1, :cond_5

    .line 67
    const/4 p0, 0x5

    .line 68
    return p0

    .line 69
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    invoke-static {}, Landroidx/compose/ui/text/x0;->e()I

    .line 75
    move-result v0

    .line 76
    if-ne p0, v0, :cond_6

    .line 78
    const/4 p0, 0x6

    .line 79
    return p0

    .line 80
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 82
    const-string v0, "Invalid PlaceholderVerticalAlign"

    .line 84
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    throw p0
.end method

.method private static synthetic d(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static final e(Landroid/text/Spannable;Landroidx/compose/ui/text/w0;IILandroidx/compose/ui/unit/e;)V
    .locals 10

    .prologue
    .line 1
    const-class v0, Landroidx/emoji2/text/l;

    .line 3
    invoke-interface {p0, p2, p3, v0}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    aget-object v3, v0, v2

    .line 13
    check-cast v3, Landroidx/emoji2/text/l;

    .line 15
    invoke-interface {p0, v3}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v3, Ly0/j;

    .line 23
    invoke-virtual {p1}, Landroidx/compose/ui/text/w0;->e()J

    .line 26
    move-result-wide v0

    .line 27
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 30
    move-result v4

    .line 31
    invoke-virtual {p1}, Landroidx/compose/ui/text/w0;->e()J

    .line 34
    move-result-wide v0

    .line 35
    invoke-static {v0, v1}, Lb1/b;->a(J)I

    .line 38
    move-result v5

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/text/w0;->c()J

    .line 42
    move-result-wide v0

    .line 43
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 46
    move-result v6

    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/text/w0;->c()J

    .line 50
    move-result-wide v0

    .line 51
    invoke-static {v0, v1}, Lb1/b;->a(J)I

    .line 54
    move-result v7

    .line 55
    invoke-virtual {p1}, Landroidx/compose/ui/text/w0;->d()I

    .line 58
    move-result p1

    .line 59
    invoke-static {p1}, Lb1/b;->c(I)I

    .line 62
    move-result v9

    .line 63
    move-object v8, p4

    .line 64
    invoke-direct/range {v3 .. v9}, Ly0/j;-><init>(FIFILandroidx/compose/ui/unit/e;I)V

    .line 67
    const/16 p1, 0x21

    .line 69
    invoke-interface {p0, v3, p2, p3, p1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 72
    return-void
.end method

.method public static final f(Landroid/text/Spannable;Ljava/util/List;Landroidx/compose/ui/unit/e;)V
    .locals 5
    .param p0    # Landroid/text/Spannable;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/text/Spannable;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;",
            "Landroidx/compose/ui/unit/e;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_0

    .line 11
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Landroidx/compose/ui/text/f$e;

    .line 17
    invoke-virtual {v2}, Landroidx/compose/ui/text/f$e;->a()Ljava/lang/Object;

    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Landroidx/compose/ui/text/w0;

    .line 23
    invoke-virtual {v2}, Landroidx/compose/ui/text/f$e;->b()I

    .line 26
    move-result v4

    .line 27
    invoke-virtual {v2}, Landroidx/compose/ui/text/f$e;->c()I

    .line 30
    move-result v2

    .line 31
    invoke-static {p0, v3, v4, v2, p2}, Lb1/b;->e(Landroid/text/Spannable;Landroidx/compose/ui/text/w0;IILandroidx/compose/ui/unit/e;)V

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-void
.end method

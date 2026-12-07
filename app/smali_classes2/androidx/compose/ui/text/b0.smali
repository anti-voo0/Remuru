.class public final Landroidx/compose/ui/text/b0;
.super Ljava/lang/Object;
.source "JvmAnnotatedString.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nJvmAnnotatedString.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmAnnotatedString.jvmAndAndroid.kt\nandroidx/compose/ui/text/JvmAnnotatedString_jvmAndAndroidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,65:1\n151#2,2:66\n35#2,5:68\n153#2:73\n270#2,2:74\n35#2,5:76\n272#2:81\n*S KotlinDebug\n*F\n+ 1 JvmAnnotatedString.jvmAndAndroid.kt\nandroidx/compose/ui/text/JvmAnnotatedString_jvmAndAndroidKt\n*L\n46#1:66,2\n46#1:68,5\n46#1:73\n58#1:74,2\n58#1:76,5\n58#1:81\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a3\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u001e\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a1\u0010\r\u001a\u00020\u000c2\u0012\u0010\t\u001a\u000e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0008\u0018\u00010\u00072\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00030\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/ui/text/f;",
        "Lkotlin/Function3;",
        "",
        "",
        "transform",
        "c",
        "(Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/text/f;",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "ranges",
        "Ljava/util/SortedSet;",
        "target",
        "",
        "b",
        "(Ljava/util/List;Ljava/util/SortedSet;)V",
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
        "SMAP\nJvmAnnotatedString.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmAnnotatedString.jvmAndAndroid.kt\nandroidx/compose/ui/text/JvmAnnotatedString_jvmAndAndroidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,65:1\n151#2,2:66\n35#2,5:68\n153#2:73\n270#2,2:74\n35#2,5:76\n272#2:81\n*S KotlinDebug\n*F\n+ 1 JvmAnnotatedString.jvmAndAndroid.kt\nandroidx/compose/ui/text/JvmAnnotatedString_jvmAndAndroidKt\n*L\n46#1:66,2\n46#1:68,5\n46#1:73\n58#1:74,2\n58#1:76,5\n58#1:81\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/text/f;Landroidx/collection/x1;Ljava/util/List;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/b0;->d(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/text/f;Landroidx/collection/x1;Ljava/util/List;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Ljava/util/List;Ljava/util/SortedSet;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/text/f$e<",
            "*>;>;",
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    move-object v0, p0

    .line 4
    check-cast v0, Ljava/util/Collection;

    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroidx/compose/ui/text/f$e;

    .line 19
    invoke-virtual {v2}, Landroidx/compose/ui/text/f$e;->i()I

    .line 22
    move-result v3

    .line 23
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    move-result-object v3

    .line 27
    invoke-interface {p1, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 30
    invoke-virtual {v2}, Landroidx/compose/ui/text/f$e;->g()I

    .line 33
    move-result v2

    .line 34
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object v2

    .line 38
    invoke-interface {p1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 41
    add-int/lit8 v1, v1, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    return-void
.end method

.method public static final c(Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/text/f;
    .locals 10
    .param p0    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/compose/ui/text/f;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 13
    move-result v2

    .line 14
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    move-result-object v2

    .line 18
    filled-new-array {v1, v2}, [Ljava/lang/Integer;

    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lkotlin/collections/SetsKt;->h([Ljava/lang/Object;)Ljava/util/TreeSet;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p0}, Landroidx/compose/ui/text/f;->d()Ljava/util/List;

    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1, v2}, Landroidx/compose/ui/text/b0;->b(Ljava/util/List;Ljava/util/SortedSet;)V

    .line 33
    new-instance v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 35
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 38
    const-string v3, ""

    .line 40
    iput-object v3, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 42
    invoke-static {}, Landroidx/collection/i0;->j()Landroidx/collection/x1;

    .line 45
    move-result-object v9

    .line 46
    invoke-virtual {v9, v0, v0}, Landroidx/collection/x1;->k0(II)V

    .line 49
    new-instance v6, Landroidx/compose/ui/text/a0;

    .line 51
    invoke-direct {v6, v1, p1, p0, v9}, Landroidx/compose/ui/text/a0;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/text/f;Landroidx/collection/x1;)V

    .line 54
    const/4 v7, 0x6

    .line 55
    const/4 v8, 0x0

    .line 56
    const/4 v3, 0x2

    .line 57
    const/4 v4, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    invoke-static/range {v2 .. v8}, Lkotlin/collections/CollectionsKt;->l6(Ljava/lang/Iterable;IIZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/util/List;

    .line 62
    invoke-virtual {p0}, Landroidx/compose/ui/text/f;->d()Ljava/util/List;

    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_0

    .line 68
    new-instance p1, Ljava/util/ArrayList;

    .line 70
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 73
    move-result v2

    .line 74
    invoke-direct {p1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 77
    move-object v2, p0

    .line 78
    check-cast v2, Ljava/util/Collection;

    .line 80
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 83
    move-result v2

    .line 84
    :goto_0
    if-ge v0, v2, :cond_1

    .line 86
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    move-result-object v3

    .line 90
    check-cast v3, Landroidx/compose/ui/text/f$e;

    .line 92
    new-instance v4, Landroidx/compose/ui/text/f$e;

    .line 94
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 97
    move-result-object v5

    .line 98
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->i()I

    .line 101
    move-result v6

    .line 102
    invoke-virtual {v9, v6}, Landroidx/collection/h0;->n(I)I

    .line 105
    move-result v6

    .line 106
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->g()I

    .line 109
    move-result v3

    .line 110
    invoke-virtual {v9, v3}, Landroidx/collection/h0;->n(I)I

    .line 113
    move-result v3

    .line 114
    invoke-direct {v4, v5, v6, v3}, Landroidx/compose/ui/text/f$e;-><init>(Ljava/lang/Object;II)V

    .line 117
    invoke-interface {p1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 120
    add-int/lit8 v0, v0, 0x1

    .line 122
    goto :goto_0

    .line 123
    :cond_0
    const/4 p1, 0x0

    .line 124
    :cond_1
    new-instance p0, Landroidx/compose/ui/text/f;

    .line 126
    iget-object v0, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 128
    check-cast v0, Ljava/lang/String;

    .line 130
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/text/f;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 133
    return-object p0
.end method

.method private static final d(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/text/f;Landroidx/collection/x1;Ljava/util/List;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    move-result-object v0

    .line 6
    check-cast v0, Ljava/lang/Number;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {p4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object p4

    .line 17
    check-cast p4, Ljava/lang/Number;

    .line 19
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 22
    move-result p4

    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    iget-object v2, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 30
    check-cast v2, Ljava/lang/String;

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {p2}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 38
    move-result-object p2

    .line 39
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    move-result-object v0

    .line 43
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    move-result-object v2

    .line 47
    invoke-interface {p1, p2, v0, v2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Ljava/lang/String;

    .line 53
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    move-result-object p1

    .line 60
    iput-object p1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 62
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 65
    move-result p0

    .line 66
    invoke-virtual {p3, p4, p0}, Landroidx/collection/x1;->k0(II)V

    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    return-object p0
.end method

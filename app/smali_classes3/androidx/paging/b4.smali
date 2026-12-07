.class public final Landroidx/paging/b4;
.super Ljava/lang/Object;
.source "PlaceholderPaddedListDiffHelper.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPlaceholderPaddedListDiffHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderPaddedListDiffHelper.kt\nandroidx/paging/PlaceholderPaddedListDiffHelperKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n1761#2,3:516\n*S KotlinDebug\n*F\n+ 1 PlaceholderPaddedListDiffHelper.kt\nandroidx/paging/PlaceholderPaddedListDiffHelperKt\n*L\n89#1:516,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u001a?\u0010\u0007\u001a\u00020\u0006\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001aA\u0010\r\u001a\u00020\u000c\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000b\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a3\u0010\u0011\u001a\u00020\u000f*\u0006\u0012\u0002\u0008\u00030\u00022\u0006\u0010\u000b\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\u0008\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "",
        "T",
        "Landroidx/paging/a4;",
        "newList",
        "Landroidx/recyclerview/widget/k$f;",
        "diffCallback",
        "Landroidx/paging/z3;",
        "a",
        "(Landroidx/paging/a4;Landroidx/paging/a4;Landroidx/recyclerview/widget/k$f;)Landroidx/paging/z3;",
        "Landroidx/recyclerview/widget/v;",
        "callback",
        "diffResult",
        "",
        "b",
        "(Landroidx/paging/a4;Landroidx/recyclerview/widget/v;Landroidx/paging/a4;Landroidx/paging/z3;)V",
        "",
        "oldPosition",
        "c",
        "(Landroidx/paging/a4;Landroidx/paging/z3;Landroidx/paging/a4;I)I",
        "paging-runtime"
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
        "SMAP\nPlaceholderPaddedListDiffHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderPaddedListDiffHelper.kt\nandroidx/paging/PlaceholderPaddedListDiffHelperKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n1761#2,3:516\n*S KotlinDebug\n*F\n+ 1 PlaceholderPaddedListDiffHelper.kt\nandroidx/paging/PlaceholderPaddedListDiffHelperKt\n*L\n89#1:516,3\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/paging/a4;Landroidx/paging/a4;Landroidx/recyclerview/widget/k$f;)Landroidx/paging/z3;
    .locals 7
    .param p0    # Landroidx/paging/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/paging/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/k$f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/a4<",
            "TT;>;",
            "Landroidx/paging/a4<",
            "TT;>;",
            "Landroidx/recyclerview/widget/k$f<",
            "TT;>;)",
            "Landroidx/paging/z3;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "newList"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "diffCallback"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-interface {p0}, Landroidx/paging/a4;->b()I

    .line 19
    move-result v5

    .line 20
    invoke-interface {p1}, Landroidx/paging/a4;->b()I

    .line 23
    move-result v6

    .line 24
    new-instance v1, Landroidx/paging/b4$a;

    .line 26
    move-object v2, p0

    .line 27
    move-object v3, p1

    .line 28
    move-object v4, p2

    .line 29
    invoke-direct/range {v1 .. v6}, Landroidx/paging/b4$a;-><init>(Landroidx/paging/a4;Landroidx/paging/a4;Landroidx/recyclerview/widget/k$f;II)V

    .line 32
    const/4 p0, 0x1

    .line 33
    invoke-static {v1, p0}, Landroidx/recyclerview/widget/k;->c(Landroidx/recyclerview/widget/k$b;Z)Landroidx/recyclerview/widget/k$e;

    .line 36
    move-result-object p1

    .line 37
    invoke-interface {v2}, Landroidx/paging/a4;->b()I

    .line 40
    move-result p2

    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-static {v0, p2}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 45
    move-result-object p2

    .line 46
    instance-of v1, p2, Ljava/util/Collection;

    .line 48
    if-eqz v1, :cond_1

    .line 50
    move-object v1, p2

    .line 51
    check-cast v1, Ljava/util/Collection;

    .line 53
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_1

    .line 59
    :cond_0
    move p0, v0

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    invoke-virtual {p2}, Lkotlin/ranges/IntProgression;->n()Lkotlin/collections/IntIterator;

    .line 64
    move-result-object p2

    .line 65
    :cond_2
    move-object v1, p2

    .line 66
    check-cast v1, Lkotlin/ranges/IntProgressionIterator;

    .line 68
    invoke-virtual {v1}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_0

    .line 74
    invoke-virtual {p2}, Lkotlin/collections/IntIterator;->b()I

    .line 77
    move-result v1

    .line 78
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/k$e;->c(I)I

    .line 81
    move-result v1

    .line 82
    const/4 v2, -0x1

    .line 83
    if-eq v1, v2, :cond_2

    .line 85
    :goto_0
    new-instance p2, Landroidx/paging/z3;

    .line 87
    invoke-direct {p2, p1, p0}, Landroidx/paging/z3;-><init>(Landroidx/recyclerview/widget/k$e;Z)V

    .line 90
    return-object p2
.end method

.method public static final b(Landroidx/paging/a4;Landroidx/recyclerview/widget/v;Landroidx/paging/a4;Landroidx/paging/z3;)V
    .locals 1
    .param p0    # Landroidx/paging/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/recyclerview/widget/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/a4<",
            "TT;>;",
            "Landroidx/recyclerview/widget/v;",
            "Landroidx/paging/a4<",
            "TT;>;",
            "Landroidx/paging/z3;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "callback"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "newList"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "diffResult"

    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-virtual {p3}, Landroidx/paging/z3;->b()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    sget-object v0, Landroidx/paging/a2;->a:Landroidx/paging/a2;

    .line 29
    invoke-virtual {v0, p0, p2, p1, p3}, Landroidx/paging/a2;->a(Landroidx/paging/a4;Landroidx/paging/a4;Landroidx/recyclerview/widget/v;Landroidx/paging/z3;)V

    .line 32
    return-void

    .line 33
    :cond_0
    sget-object p3, Landroidx/paging/j0;->a:Landroidx/paging/j0;

    .line 35
    invoke-virtual {p3, p1, p0, p2}, Landroidx/paging/j0;->b(Landroidx/recyclerview/widget/v;Landroidx/paging/a4;Landroidx/paging/a4;)V

    .line 38
    return-void
.end method

.method public static final c(Landroidx/paging/a4;Landroidx/paging/z3;Landroidx/paging/a4;I)I
    .locals 7
    .param p0    # Landroidx/paging/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/paging/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/a4<",
            "*>;",
            "Landroidx/paging/z3;",
            "Landroidx/paging/a4<",
            "*>;I)I"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "diffResult"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "newList"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-virtual {p1}, Landroidx/paging/z3;->b()Z

    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    if-nez v0, :cond_0

    .line 23
    invoke-interface {p2}, Landroidx/paging/a4;->m()I

    .line 26
    move-result p0

    .line 27
    invoke-static {v1, p0}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 30
    move-result-object p0

    .line 31
    invoke-static {p3, p0}, Lkotlin/ranges/RangesKt;->J(ILkotlin/ranges/ClosedRange;)I

    .line 34
    move-result p0

    .line 35
    return p0

    .line 36
    :cond_0
    invoke-interface {p0}, Landroidx/paging/a4;->c()I

    .line 39
    move-result v0

    .line 40
    sub-int v0, p3, v0

    .line 42
    invoke-interface {p0}, Landroidx/paging/a4;->b()I

    .line 45
    move-result v2

    .line 46
    if-ltz v0, :cond_4

    .line 48
    if-ge v0, v2, :cond_4

    .line 50
    move v2, v1

    .line 51
    :goto_0
    const/16 v3, 0x1e

    .line 53
    if-ge v2, v3, :cond_4

    .line 55
    div-int/lit8 v3, v2, 0x2

    .line 57
    rem-int/lit8 v4, v2, 0x2

    .line 59
    const/4 v5, 0x1

    .line 60
    const/4 v6, -0x1

    .line 61
    if-ne v4, v5, :cond_1

    .line 63
    move v5, v6

    .line 64
    :cond_1
    mul-int/2addr v3, v5

    .line 65
    add-int/2addr v3, v0

    .line 66
    if-ltz v3, :cond_3

    .line 68
    invoke-interface {p0}, Landroidx/paging/a4;->b()I

    .line 71
    move-result v4

    .line 72
    if-lt v3, v4, :cond_2

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    invoke-virtual {p1}, Landroidx/paging/z3;->a()Landroidx/recyclerview/widget/k$e;

    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v4, v3}, Landroidx/recyclerview/widget/k$e;->c(I)I

    .line 82
    move-result v3

    .line 83
    if-eq v3, v6, :cond_3

    .line 85
    invoke-interface {p2}, Landroidx/paging/a4;->c()I

    .line 88
    move-result p0

    .line 89
    add-int/2addr p0, v3

    .line 90
    return p0

    .line 91
    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 93
    goto :goto_0

    .line 94
    :cond_4
    invoke-interface {p2}, Landroidx/paging/a4;->m()I

    .line 97
    move-result p0

    .line 98
    invoke-static {v1, p0}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 101
    move-result-object p0

    .line 102
    invoke-static {p3, p0}, Lkotlin/ranges/RangesKt;->J(ILkotlin/ranges/ClosedRange;)I

    .line 105
    move-result p0

    .line 106
    return p0
.end method

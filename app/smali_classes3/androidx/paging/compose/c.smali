.class public final Landroidx/paging/compose/c;
.super Ljava/lang/Object;
.source "LazyFoundationExtensions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u001ah\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\n\u0012\u0004\u0012\u00020\u00000\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00022*\u0008\u0002\u0010\u0008\u001a$\u0012\u0018\u0012\u00168\u0000\u00a2\u0006\u0002\u0008\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001al\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00022,\u0008\u0002\u0010\r\u001a&\u0012\u0018\u0012\u00168\u0000\u00a2\u0006\u0002\u0008\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000c\u00a8\u0006\u000f"
    }
    d2 = {
        "",
        "T",
        "Landroidx/paging/compose/d;",
        "Lkotlin/Function1;",
        "Lkotlin/jvm/JvmSuppressWildcards;",
        "Lkotlin/ParameterName;",
        "name",
        "item",
        "key",
        "",
        "index",
        "f",
        "(Landroidx/paging/compose/d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;",
        "contentType",
        "c",
        "paging-compose"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic a(Lkotlin/jvm/functions/Function1;Landroidx/paging/compose/d;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/paging/compose/c;->e(Lkotlin/jvm/functions/Function1;Landroidx/paging/compose/d;I)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function1;Landroidx/paging/compose/d;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/paging/compose/c;->h(Lkotlin/jvm/functions/Function1;Landroidx/paging/compose/d;I)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(Landroidx/paging/compose/d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;
    .locals 1
    .param p0    # Landroidx/paging/compose/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/compose/d<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "TT;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/compose/a;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/paging/compose/a;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/paging/compose/d;)V

    .line 6
    return-object v0
.end method

.method public static d(Landroidx/paging/compose/d;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    new-instance p2, Landroidx/paging/compose/a;

    .line 8
    invoke-direct {p2, p1, p0}, Landroidx/paging/compose/a;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/paging/compose/d;)V

    .line 11
    return-object p2
.end method

.method private static final e(Lkotlin/jvm/functions/Function1;Landroidx/paging/compose/d;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-virtual {p1, p2}, Landroidx/paging/compose/d;->j(I)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_1

    .line 11
    sget-object p0, Landroidx/paging/compose/f;->a:Landroidx/paging/compose/f;

    .line 13
    return-object p0

    .line 14
    :cond_1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final f(Landroidx/paging/compose/d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;
    .locals 1
    .param p0    # Landroidx/paging/compose/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/compose/d<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "TT;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/compose/b;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/paging/compose/b;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/paging/compose/d;)V

    .line 6
    return-object v0
.end method

.method public static g(Landroidx/paging/compose/d;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    new-instance p2, Landroidx/paging/compose/b;

    .line 8
    invoke-direct {p2, p1, p0}, Landroidx/paging/compose/b;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/paging/compose/d;)V

    .line 11
    return-object p2
.end method

.method private static final h(Lkotlin/jvm/functions/Function1;Landroidx/paging/compose/d;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    new-instance p0, Landroidx/paging/compose/PagingPlaceholderKey;

    .line 5
    invoke-direct {p0, p2}, Landroidx/paging/compose/PagingPlaceholderKey;-><init>(I)V

    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-virtual {p1, p2}, Landroidx/paging/compose/d;->j(I)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    if-nez p1, :cond_1

    .line 15
    new-instance p0, Landroidx/paging/compose/PagingPlaceholderKey;

    .line 17
    invoke-direct {p0, p2}, Landroidx/paging/compose/PagingPlaceholderKey;-><init>(I)V

    .line 20
    return-object p0

    .line 21
    :cond_1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

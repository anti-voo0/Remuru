.class public final Landroidx/paging/y2;
.super Ljava/lang/Object;
.source "PagedListConfig.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a=\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "",
        "pageSize",
        "prefetchDistance",
        "",
        "enablePlaceholders",
        "initialLoadSizeHint",
        "maxSize",
        "Landroidx/paging/r2$e;",
        "a",
        "(IIZII)Landroidx/paging/r2$e;",
        "paging-common"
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
.method public static final synthetic a(IIZII)Landroidx/paging/r2$e;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/r2$e$a;

    .line 3
    invoke-direct {v0}, Landroidx/paging/r2$e$a;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Landroidx/paging/r2$e$a;->e(I)Landroidx/paging/r2$e$a;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/paging/r2$e$a;->f(I)Landroidx/paging/r2$e$a;

    .line 12
    invoke-virtual {v0, p2}, Landroidx/paging/r2$e$a;->b(Z)Landroidx/paging/r2$e$a;

    .line 15
    invoke-virtual {v0, p3}, Landroidx/paging/r2$e$a;->c(I)Landroidx/paging/r2$e$a;

    .line 18
    invoke-virtual {v0, p4}, Landroidx/paging/r2$e$a;->d(I)Landroidx/paging/r2$e$a;

    .line 21
    invoke-virtual {v0}, Landroidx/paging/r2$e$a;->a()Landroidx/paging/r2$e;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static synthetic b(IIZIIILjava/lang/Object;)Landroidx/paging/r2$e;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    if-eqz p6, :cond_0

    .line 5
    move p1, p0

    .line 6
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 8
    if-eqz p6, :cond_1

    .line 10
    const/4 p2, 0x1

    .line 11
    :cond_1
    and-int/lit8 p6, p5, 0x8

    .line 13
    if-eqz p6, :cond_2

    .line 15
    mul-int/lit8 p3, p0, 0x3

    .line 17
    :cond_2
    and-int/lit8 p5, p5, 0x10

    .line 19
    if-eqz p5, :cond_3

    .line 21
    const p4, 0x7fffffff

    .line 24
    :cond_3
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/paging/y2;->a(IIZII)Landroidx/paging/r2$e;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

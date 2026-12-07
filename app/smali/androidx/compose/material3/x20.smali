.class public interface abstract Landroidx/compose/material3/x20;
.super Ljava/lang/Object;
.source "TabRow.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001JD\u0010\u000c\u001a\u00020\u0002*\u00020\u00022/\u0010\u000b\u001a+\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u0012\u0004\u0012\u00020\t0\u0003\u00a2\u0006\u0002\u0008\nH&\u00a2\u0006\u0004\u0008\u000c\u0010\rJ%\u0010\u0012\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010H&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0014\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/material3/x20;",
        "",
        "Landroidx/compose/ui/g0;",
        "Lkotlin/Function4;",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "Landroidx/compose/ui/unit/c;",
        "",
        "Landroidx/compose/material3/f30;",
        "Landroidx/compose/ui/layout/g1;",
        "Lkotlin/ExtensionFunctionType;",
        "measure",
        "a",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function4;)Landroidx/compose/ui/g0;",
        "",
        "selectedTabIndex",
        "",
        "matchContentSize",
        "b",
        "(Landroidx/compose/ui/g0;IZ)Landroidx/compose/ui/g0;",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic d(Landroidx/compose/material3/x20;Landroidx/compose/ui/g0;IZILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 5
    if-eqz p4, :cond_0

    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2, p3}, Landroidx/compose/material3/x20;->b(Landroidx/compose/ui/g0;IZ)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: tabIndicatorOffset"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method


# virtual methods
.method public abstract a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function4;)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/ui/layout/h1;",
            "-",
            "Landroidx/compose/ui/layout/e1;",
            "-",
            "Landroidx/compose/ui/unit/c;",
            "-",
            "Ljava/util/List<",
            "Landroidx/compose/material3/f30;",
            ">;+",
            "Landroidx/compose/ui/layout/g1;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract b(Landroidx/compose/ui/g0;IZ)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.class public final Lh4/b;
.super Ljava/lang/Object;
.source "WindowSizeClassFactory.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "",
        "Lg4/b;",
        "Landroidx/window/layout/w;",
        "windowMetrics",
        "a",
        "(Ljava/util/Set;Landroidx/window/layout/w;)Lg4/b;",
        "window_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/JvmName;
    name = "WindowSizeClassFactory"
.end annotation


# direct methods
.method public static final a(Ljava/util/Set;Landroidx/window/layout/w;)Lg4/b;
    .locals 1
    .param p0    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/window/layout/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lg4/b;",
            ">;",
            "Landroidx/window/layout/w;",
            ")",
            "Lg4/b;"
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
    const-string v0, "windowMetrics"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroidx/window/layout/w;->d()F

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Landroidx/window/layout/w;->c()F

    .line 18
    move-result p1

    .line 19
    invoke-static {p0, v0, p1}, Lg4/c;->a(Ljava/util/Set;FF)Lg4/b;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

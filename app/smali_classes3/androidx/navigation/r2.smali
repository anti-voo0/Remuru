.class public final Landroidx/navigation/r2;
.super Ljava/lang/Object;
.source "NavGraphViewModelLazy.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001aE\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0008\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u00032\u0010\u0008\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u001aW\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0008\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u00032\u0010\u0008\n\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00052\u0010\u0008\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001aC\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0008\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\u0008\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001aU\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0008\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\u0008\n\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00052\u0010\u0008\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0017\u00b2\u0006\u000c\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/lifecycle/g2;",
        "VM",
        "Landroidx/fragment/app/Fragment;",
        "",
        "navGraphId",
        "Lkotlin/Function0;",
        "Landroidx/lifecycle/k2$c;",
        "factoryProducer",
        "Lkotlin/Lazy;",
        "e",
        "(Landroidx/fragment/app/Fragment;ILkotlin/jvm/functions/Function0;)Lkotlin/Lazy;",
        "Lx2/a;",
        "extrasProducer",
        "f",
        "(Landroidx/fragment/app/Fragment;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;",
        "",
        "navGraphRoute",
        "g",
        "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;",
        "h",
        "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;",
        "Landroidx/navigation/p0;",
        "backStackEntry",
        "navigation-fragment_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Lkotlin/Lazy;)Landroidx/navigation/p0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/navigation/p0;

    .line 7
    return-object p0
.end method

.method public static final b(Lkotlin/Lazy;)Landroidx/navigation/p0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/navigation/p0;

    .line 7
    return-object p0
.end method

.method public static final c(Lkotlin/Lazy;)Landroidx/navigation/p0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/navigation/p0;

    .line 7
    return-object p0
.end method

.method public static final d(Lkotlin/Lazy;)Landroidx/navigation/p0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/navigation/p0;

    .line 7
    return-object p0
.end method

.method public static final e(Landroidx/fragment/app/Fragment;ILkotlin/jvm/functions/Function0;)Lkotlin/Lazy;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<VM:",
            "Landroidx/lifecycle/g2;",
            ">(",
            "Landroidx/fragment/app/Fragment;",
            "I",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/lifecycle/k2$c;",
            ">;)",
            "Lkotlin/Lazy<",
            "TVM;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Superseded by navGraphViewModels that takes a CreationExtras producer"
    .end annotation

    .prologue
    .line 1
    const-string p2, "<this>"

    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p2, Landroidx/navigation/r2$j;

    .line 8
    invoke-direct {p2, p0, p1}, Landroidx/navigation/r2$j;-><init>(Landroidx/fragment/app/Fragment;I)V

    .line 11
    invoke-static {p2}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 14
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public static final f(Landroidx/fragment/app/Fragment;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<VM:",
            "Landroidx/lifecycle/g2;",
            ">(",
            "Landroidx/fragment/app/Fragment;",
            "I",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Lx2/a;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/lifecycle/k2$c;",
            ">;)",
            "Lkotlin/Lazy<",
            "TVM;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string p2, "<this>"

    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p2, Landroidx/navigation/r2$k;

    .line 8
    invoke-direct {p2, p0, p1}, Landroidx/navigation/r2$k;-><init>(Landroidx/fragment/app/Fragment;I)V

    .line 11
    invoke-static {p2}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 14
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public static final g(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;
    .locals 0
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<VM:",
            "Landroidx/lifecycle/g2;",
            ">(",
            "Landroidx/fragment/app/Fragment;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/lifecycle/k2$c;",
            ">;)",
            "Lkotlin/Lazy<",
            "TVM;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Superseded by navGraphViewModels that takes a CreationExtras producer"
    .end annotation

    .prologue
    .line 1
    const-string p2, "<this>"

    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p2, "navGraphRoute"

    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance p2, Landroidx/navigation/r2$l;

    .line 13
    invoke-direct {p2, p0, p1}, Landroidx/navigation/r2$l;-><init>(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 16
    invoke-static {p2}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 22
    const/4 p0, 0x0

    .line 23
    throw p0
.end method

.method public static final h(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;
    .locals 0
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<VM:",
            "Landroidx/lifecycle/g2;",
            ">(",
            "Landroidx/fragment/app/Fragment;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Lx2/a;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/lifecycle/k2$c;",
            ">;)",
            "Lkotlin/Lazy<",
            "TVM;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string p2, "<this>"

    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p2, "navGraphRoute"

    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance p2, Landroidx/navigation/r2$i;

    .line 13
    invoke-direct {p2, p0, p1}, Landroidx/navigation/r2$i;-><init>(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 16
    invoke-static {p2}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 22
    const/4 p0, 0x0

    .line 23
    throw p0
.end method

.method public static i(Landroidx/fragment/app/Fragment;ILkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lkotlin/Lazy;
    .locals 0

    .prologue
    .line 1
    const-string p2, "<this>"

    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p2, Landroidx/navigation/r2$j;

    .line 8
    invoke-direct {p2, p0, p1}, Landroidx/navigation/r2$j;-><init>(Landroidx/fragment/app/Fragment;I)V

    .line 11
    invoke-static {p2}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 14
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public static j(Landroidx/fragment/app/Fragment;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lkotlin/Lazy;
    .locals 0

    .prologue
    .line 1
    const-string p2, "<this>"

    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p2, Landroidx/navigation/r2$k;

    .line 8
    invoke-direct {p2, p0, p1}, Landroidx/navigation/r2$k;-><init>(Landroidx/fragment/app/Fragment;I)V

    .line 11
    invoke-static {p2}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 14
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public static k(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lkotlin/Lazy;
    .locals 0

    .prologue
    .line 1
    const-string p2, "<this>"

    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p2, "navGraphRoute"

    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance p2, Landroidx/navigation/r2$l;

    .line 13
    invoke-direct {p2, p0, p1}, Landroidx/navigation/r2$l;-><init>(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 16
    invoke-static {p2}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 22
    const/4 p0, 0x0

    .line 23
    throw p0
.end method

.method public static l(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lkotlin/Lazy;
    .locals 0

    .prologue
    .line 1
    const-string p2, "<this>"

    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p2, "navGraphRoute"

    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance p2, Landroidx/navigation/r2$i;

    .line 13
    invoke-direct {p2, p0, p1}, Landroidx/navigation/r2$i;-><init>(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 16
    invoke-static {p2}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 22
    const/4 p0, 0x0

    .line 23
    throw p0
.end method

.method private static final m(Lkotlin/Lazy;)Landroidx/navigation/p0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Lazy<",
            "Landroidx/navigation/p0;",
            ">;)",
            "Landroidx/navigation/p0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/navigation/p0;

    .line 7
    return-object p0
.end method

.method private static final n(Lkotlin/Lazy;)Landroidx/navigation/p0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Lazy<",
            "Landroidx/navigation/p0;",
            ">;)",
            "Landroidx/navigation/p0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/navigation/p0;

    .line 7
    return-object p0
.end method

.method private static final o(Lkotlin/Lazy;)Landroidx/navigation/p0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Lazy<",
            "Landroidx/navigation/p0;",
            ">;)",
            "Landroidx/navigation/p0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/navigation/p0;

    .line 7
    return-object p0
.end method

.method private static final p(Lkotlin/Lazy;)Landroidx/navigation/p0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Lazy<",
            "Landroidx/navigation/p0;",
            ">;)",
            "Landroidx/navigation/p0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/navigation/p0;

    .line 7
    return-object p0
.end method

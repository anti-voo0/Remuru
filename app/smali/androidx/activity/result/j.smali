.class public final Landroidx/activity/result/j;
.super Ljava/lang/Object;
.source "ActivityResultLauncher.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001a%\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u0004*\u0008\u0012\u0004\u0012\u00020\u00040\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/activity/result/i;",
        "Ljava/lang/Void;",
        "Landroidx/core/app/g;",
        "options",
        "",
        "a",
        "(Landroidx/activity/result/i;Landroidx/core/app/g;)V",
        "c",
        "activity"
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
.method public static final a(Landroidx/activity/result/i;Landroidx/core/app/g;)V
    .locals 1
    .param p0    # Landroidx/activity/result/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/core/app/g;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/activity/result/i<",
            "Ljava/lang/Void;",
            ">;",
            "Landroidx/core/app/g;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0, p1}, Landroidx/activity/result/i;->c(Ljava/lang/Object;Landroidx/core/app/g;)V

    .line 10
    return-void
.end method

.method public static synthetic b(Landroidx/activity/result/i;Landroidx/core/app/g;ILjava/lang/Object;)V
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
    invoke-static {p0, p1}, Landroidx/activity/result/j;->a(Landroidx/activity/result/i;Landroidx/core/app/g;)V

    .line 9
    return-void
.end method

.method public static final c(Landroidx/activity/result/i;Landroidx/core/app/g;)V
    .locals 1
    .param p0    # Landroidx/activity/result/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/core/app/g;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/activity/result/i<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/core/app/g;",
            ")V"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "launchUnit"
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    invoke-virtual {p0, v0, p1}, Landroidx/activity/result/i;->c(Ljava/lang/Object;Landroidx/core/app/g;)V

    .line 11
    return-void
.end method

.method public static synthetic d(Landroidx/activity/result/i;Landroidx/core/app/g;ILjava/lang/Object;)V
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
    invoke-static {p0, p1}, Landroidx/activity/result/j;->c(Landroidx/activity/result/i;Landroidx/core/app/g;)V

    .line 9
    return-void
.end method

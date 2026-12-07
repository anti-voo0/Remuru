.class public final Landroidx/activity/k1;
.super Ljava/lang/Object;
.source "OnBackPressedDispatcher.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a@\u0010\n\u001a\u00020\u0006*\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\u0002\u0008\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/activity/j1;",
        "Landroidx/lifecycle/o0;",
        "owner",
        "",
        "enabled",
        "Lkotlin/Function1;",
        "Landroidx/activity/f1;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "onBackPressed",
        "a",
        "(Landroidx/activity/j1;Landroidx/lifecycle/o0;ZLkotlin/jvm/functions/Function1;)Landroidx/activity/f1;",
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
.method public static final a(Landroidx/activity/j1;Landroidx/lifecycle/o0;ZLkotlin/jvm/functions/Function1;)Landroidx/activity/f1;
    .locals 1
    .param p0    # Landroidx/activity/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/activity/j1;",
            "Landroidx/lifecycle/o0;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/activity/f1;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/activity/f1;"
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
    const-string v0, "onBackPressed"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/activity/k1$a;

    .line 13
    invoke-direct {v0, p2, p3}, Landroidx/activity/k1$a;-><init>(ZLkotlin/jvm/functions/Function1;)V

    .line 16
    if-eqz p1, :cond_0

    .line 18
    invoke-virtual {p0, p1, v0}, Landroidx/activity/j1;->f(Landroidx/lifecycle/o0;Landroidx/activity/f1;)V

    .line 21
    return-object v0

    .line 22
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/activity/j1;->e(Landroidx/activity/f1;)V

    .line 25
    return-object v0
.end method

.method public static synthetic b(Landroidx/activity/j1;Landroidx/lifecycle/o0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/activity/f1;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    if-eqz p4, :cond_1

    .line 10
    const/4 p2, 0x1

    .line 11
    :cond_1
    invoke-static {p0, p1, p2, p3}, Landroidx/activity/k1;->a(Landroidx/activity/j1;Landroidx/lifecycle/o0;ZLkotlin/jvm/functions/Function1;)Landroidx/activity/f1;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

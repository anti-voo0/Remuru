.class public final Landroidx/window/embedding/d;
.super Ljava/lang/Object;
.source "ActivityEmbeddingOptions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroid/os/Bundle;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/window/embedding/h;",
        "activityStack",
        "a",
        "(Landroid/os/Bundle;Landroid/content/Context;Landroidx/window/embedding/h;)Landroid/os/Bundle;",
        "Landroid/app/Activity;",
        "activity",
        "Landroidx/window/embedding/i1;",
        "overlayCreateParams",
        "b",
        "(Landroid/os/Bundle;Landroid/app/Activity;Landroidx/window/embedding/i1;)Landroid/os/Bundle;",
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
    name = "ActivityEmbeddingOptions"
.end annotation


# direct methods
.method public static final a(Landroid/os/Bundle;Landroid/content/Context;Landroidx/window/embedding/h;)Landroid/os/Bundle;
    .locals 1
    .param p0    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "context"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "activityStack"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    sget-object v0, Landroidx/window/embedding/a;->b:Landroidx/window/embedding/a$a;

    .line 18
    invoke-virtual {v0, p1}, Landroidx/window/embedding/a$a;->a(Landroid/content/Context;)Landroidx/window/embedding/a;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, p0, p2}, Landroidx/window/embedding/a;->i(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final b(Landroid/os/Bundle;Landroid/app/Activity;Landroidx/window/embedding/i1;)Landroid/os/Bundle;
    .locals 1
    .param p0    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/i1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "activity"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "overlayCreateParams"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    sget-object v0, Landroidx/window/embedding/a1;->b:Landroidx/window/embedding/a1$a;

    .line 18
    invoke-virtual {v0, p1}, Landroidx/window/embedding/a1$a;->a(Landroid/content/Context;)Landroidx/window/embedding/a1;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, p0, p2}, Landroidx/window/embedding/a1;->f(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

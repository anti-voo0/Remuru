.class final synthetic Landroidx/navigation/w3;
.super Ljava/lang/Object;
.source "NavigatorProvider.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a.\u0010\u0006\u001a\u00028\u0000\"\u0010\u0008\u0000\u0010\u0002*\n\u0012\u0006\u0008\u0001\u0012\u00020\u00010\u0000*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a6\u0010\t\u001a\u000c\u0012\u0006\u0008\u0001\u0012\u00020\u0001\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0008\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00010\u0000H\u0086\n\u00a2\u0006\u0004\u0008\t\u0010\n\u001a$\u0010\u000c\u001a\u00020\u000b*\u00020\u00032\u000e\u0010\u0008\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00010\u0000H\u0086\n\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/navigation/t3;",
        "Landroidx/navigation/a2;",
        "T",
        "Landroidx/navigation/u3;",
        "",
        "name",
        "a",
        "(Landroidx/navigation/u3;Ljava/lang/String;)Landroidx/navigation/t3;",
        "navigator",
        "c",
        "(Landroidx/navigation/u3;Ljava/lang/String;Landroidx/navigation/t3;)Landroidx/navigation/t3;",
        "",
        "b",
        "(Landroidx/navigation/u3;Landroidx/navigation/t3;)V",
        "navigation-common_release"
    }
    k = 0x5
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
    xs = "androidx/navigation/NavigatorProviderKt"
.end annotation


# direct methods
.method public static final a(Landroidx/navigation/u3;Ljava/lang/String;)Landroidx/navigation/t3;
    .locals 1
    .param p0    # Landroidx/navigation/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/navigation/t3<",
            "+",
            "Landroidx/navigation/a2;",
            ">;>(",
            "Landroidx/navigation/u3;",
            "Ljava/lang/String;",
            ")TT;"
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
    const-string v0, "name"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p1}, Landroidx/navigation/u3;->f(Ljava/lang/String;)Landroidx/navigation/t3;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final b(Landroidx/navigation/u3;Landroidx/navigation/t3;)V
    .locals 1
    .param p0    # Landroidx/navigation/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/navigation/t3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/u3;",
            "Landroidx/navigation/t3<",
            "+",
            "Landroidx/navigation/a2;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "navigator"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p1}, Landroidx/navigation/u3;->b(Landroidx/navigation/t3;)Landroidx/navigation/t3;

    .line 14
    return-void
.end method

.method public static final c(Landroidx/navigation/u3;Ljava/lang/String;Landroidx/navigation/t3;)Landroidx/navigation/t3;
    .locals 1
    .param p0    # Landroidx/navigation/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/navigation/t3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/u3;",
            "Ljava/lang/String;",
            "Landroidx/navigation/t3<",
            "+",
            "Landroidx/navigation/a2;",
            ">;)",
            "Landroidx/navigation/t3<",
            "+",
            "Landroidx/navigation/a2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "name"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "navigator"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/u3;->c(Ljava/lang/String;Landroidx/navigation/t3;)Landroidx/navigation/t3;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.class public final Landroidx/navigation/serialization/i;
.super Ljava/lang/Object;
.source "RouteDeserializer.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aC\u0010\t\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0016\u0010\u0008\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00070\u0005H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001a?\u0010\r\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000c\u001a\u00020\u000b2\u0016\u0010\u0008\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00070\u0005H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "T",
        "Lkotlinx/serialization/j;",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "bundle",
        "",
        "",
        "Landroidx/navigation/g3;",
        "typeMap",
        "a",
        "(Lkotlinx/serialization/j;Landroid/os/Bundle;Ljava/util/Map;)Ljava/lang/Object;",
        "Landroidx/lifecycle/m1;",
        "handle",
        "b",
        "(Lkotlinx/serialization/j;Landroidx/lifecycle/m1;Ljava/util/Map;)Ljava/lang/Object;",
        "navigation-common_release"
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
.method public static final a(Lkotlinx/serialization/j;Landroid/os/Bundle;Ljava/util/Map;)Ljava/lang/Object;
    .locals 1
    .param p0    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TT;>;",
            "Landroid/os/Bundle;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Landroidx/navigation/g3<",
            "*>;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "bundle"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "typeMap"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/navigation/serialization/h;

    .line 18
    invoke-direct {v0, p1, p2}, Landroidx/navigation/serialization/h;-><init>(Landroid/os/Bundle;Ljava/util/Map;)V

    .line 21
    check-cast p0, Lkotlinx/serialization/e;

    .line 23
    invoke-static {v0, p0}, Lkotlinx/serialization/encoding/f$a;->b(Lkotlinx/serialization/encoding/f;Lkotlinx/serialization/e;)Ljava/lang/Object;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static final b(Lkotlinx/serialization/j;Landroidx/lifecycle/m1;Ljava/util/Map;)Ljava/lang/Object;
    .locals 1
    .param p0    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TT;>;",
            "Landroidx/lifecycle/m1;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Landroidx/navigation/g3<",
            "*>;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "handle"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "typeMap"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/navigation/serialization/h;

    .line 18
    invoke-direct {v0, p1, p2}, Landroidx/navigation/serialization/h;-><init>(Landroidx/lifecycle/m1;Ljava/util/Map;)V

    .line 21
    check-cast p0, Lkotlinx/serialization/e;

    .line 23
    invoke-static {v0, p0}, Lkotlinx/serialization/encoding/f$a;->b(Lkotlinx/serialization/encoding/f;Lkotlinx/serialization/e;)Ljava/lang/Object;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

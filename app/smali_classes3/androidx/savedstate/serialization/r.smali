.class public final Landroidx/savedstate/serialization/r;
.super Ljava/lang/Object;
.source "SavedStateRegistryOwnerDelegate.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aW\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\t\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u000e\u0008\u0008\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a[\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\t\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000c2\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0010"
    }
    d2 = {
        "",
        "T",
        "Landroidx/savedstate/m;",
        "",
        "key",
        "Landroidx/savedstate/serialization/h;",
        "configuration",
        "Lkotlin/Function0;",
        "init",
        "Lkotlin/properties/ReadWriteProperty;",
        "a",
        "(Landroidx/savedstate/m;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadWriteProperty;",
        "Lkotlinx/serialization/j;",
        "serializer",
        "b",
        "(Landroidx/savedstate/m;Lkotlinx/serialization/j;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadWriteProperty;",
        "savedstate_release"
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
.method public static final a(Landroidx/savedstate/m;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadWriteProperty;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/savedstate/m;",
            "Ljava/lang/String;",
            "Landroidx/savedstate/serialization/h;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)",
            "Lkotlin/properties/ReadWriteProperty<",
            "Ljava/lang/Object;",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string p1, "<this>"

    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p0, "configuration"

    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string p0, "init"

    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 19
    const/4 p0, 0x0

    .line 20
    throw p0
.end method

.method public static final b(Landroidx/savedstate/m;Lkotlinx/serialization/j;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadWriteProperty;
    .locals 7
    .param p0    # Landroidx/savedstate/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/savedstate/serialization/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/savedstate/m;",
            "Lkotlinx/serialization/j<",
            "TT;>;",
            "Ljava/lang/String;",
            "Landroidx/savedstate/serialization/h;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)",
            "Lkotlin/properties/ReadWriteProperty<",
            "Ljava/lang/Object;",
            "TT;>;"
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
    const-string v0, "serializer"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "configuration"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "init"

    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    new-instance v1, Landroidx/savedstate/serialization/q;

    .line 23
    invoke-interface {p0}, Landroidx/savedstate/m;->getSavedStateRegistry()Landroidx/savedstate/j;

    .line 26
    move-result-object v2

    .line 27
    move-object v3, p1

    .line 28
    move-object v4, p2

    .line 29
    move-object v5, p3

    .line 30
    move-object v6, p4

    .line 31
    invoke-direct/range {v1 .. v6}, Landroidx/savedstate/serialization/q;-><init>(Landroidx/savedstate/j;Lkotlinx/serialization/j;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)V

    .line 34
    return-object v1
.end method

.method public static c(Landroidx/savedstate/m;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lkotlin/properties/ReadWriteProperty;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p1, p4, 0x2

    .line 3
    if-eqz p1, :cond_0

    .line 5
    sget-object p2, Landroidx/savedstate/serialization/h;->e:Landroidx/savedstate/serialization/h;

    .line 7
    :cond_0
    const-string p1, "<this>"

    .line 9
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    const-string p0, "configuration"

    .line 14
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string p0, "init"

    .line 19
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 25
    const/4 p0, 0x0

    .line 26
    throw p0
.end method

.method public static synthetic d(Landroidx/savedstate/m;Lkotlinx/serialization/j;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lkotlin/properties/ReadWriteProperty;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 8
    if-eqz p5, :cond_1

    .line 10
    sget-object p3, Landroidx/savedstate/serialization/h;->e:Landroidx/savedstate/serialization/h;

    .line 12
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/savedstate/serialization/r;->b(Landroidx/savedstate/m;Lkotlinx/serialization/j;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadWriteProperty;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

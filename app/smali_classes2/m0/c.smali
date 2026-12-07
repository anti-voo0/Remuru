.class public final Lm0/c;
.super Ljava/lang/Object;
.source "SerializableSaver.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a6\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0008\u0012\u00060\u0005j\u0002`\u00060\u0004\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001aA\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0008\u0012\u00060\u0005j\u0002`\u00060\u0004\"\u0008\u0008\u0000\u0010\u0001*\u00020\u00002\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00000\t2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "",
        "Serializable",
        "Landroidx/savedstate/serialization/h;",
        "configuration",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "c",
        "(Landroidx/savedstate/serialization/h;)Landroidx/compose/runtime/saveable/d0;",
        "Lkotlinx/serialization/j;",
        "serializer",
        "d",
        "(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;)Landroidx/compose/runtime/saveable/d0;",
        "runtime-saveable"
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
.method public static a(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;Landroid/os/Bundle;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p0, Lkotlinx/serialization/e;

    .line 3
    invoke-static {p0, p2, p1}, Landroidx/savedstate/serialization/k;->c(Lkotlinx/serialization/e;Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static b(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;Landroidx/compose/runtime/saveable/h0;Ljava/lang/Object;)Landroid/os/Bundle;
    .locals 0

    .prologue
    .line 1
    check-cast p0, Lkotlinx/serialization/b0;

    .line 3
    invoke-static {p0, p3, p1}, Landroidx/savedstate/serialization/n;->c(Lkotlinx/serialization/b0;Ljava/lang/Object;Landroidx/savedstate/serialization/h;)Landroid/os/Bundle;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final c(Landroidx/savedstate/serialization/h;)Landroidx/compose/runtime/saveable/d0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Serializable:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/savedstate/serialization/h;",
            ")",
            "Landroidx/compose/runtime/saveable/d0<",
            "TSerializable;",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/savedstate/serialization/h;->c()Lkotlinx/serialization/modules/f;

    .line 4
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 7
    const/4 p0, 0x0

    .line 8
    throw p0
.end method

.method public static final d(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .param p0    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/savedstate/serialization/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Serializable:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TSerializable;>;",
            "Landroidx/savedstate/serialization/h;",
            ")",
            "Landroidx/compose/runtime/saveable/d0<",
            "TSerializable;",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lm0/a;

    .line 3
    invoke-direct {v0, p0, p1}, Lm0/a;-><init>(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;)V

    .line 6
    new-instance v1, Lm0/b;

    .line 8
    invoke-direct {v1, p0, p1}, Lm0/b;-><init>(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static e(Landroidx/savedstate/serialization/h;ILjava/lang/Object;)Landroidx/compose/runtime/saveable/d0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 5
    sget-object p0, Landroidx/savedstate/serialization/h;->e:Landroidx/savedstate/serialization/h;

    .line 7
    :cond_0
    invoke-virtual {p0}, Landroidx/savedstate/serialization/h;->c()Lkotlinx/serialization/modules/f;

    .line 10
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 13
    const/4 p0, 0x0

    .line 14
    throw p0
.end method

.method public static synthetic f(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;ILjava/lang/Object;)Landroidx/compose/runtime/saveable/d0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p1, Landroidx/savedstate/serialization/h;->e:Landroidx/savedstate/serialization/h;

    .line 7
    :cond_0
    invoke-static {p0, p1}, Lm0/c;->d(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;)Landroidx/compose/runtime/saveable/d0;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final g(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;Landroidx/compose/runtime/saveable/h0;Ljava/lang/Object;)Landroid/os/Bundle;
    .locals 0

    .prologue
    .line 1
    check-cast p0, Lkotlinx/serialization/b0;

    .line 3
    invoke-static {p0, p3, p1}, Landroidx/savedstate/serialization/n;->c(Lkotlinx/serialization/b0;Ljava/lang/Object;Landroidx/savedstate/serialization/h;)Landroid/os/Bundle;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final h(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;Landroid/os/Bundle;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p0, Lkotlinx/serialization/e;

    .line 3
    invoke-static {p0, p2, p1}, Landroidx/savedstate/serialization/k;->c(Lkotlinx/serialization/e;Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

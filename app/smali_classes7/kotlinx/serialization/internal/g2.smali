.class public final Lkotlinx/serialization/internal/g2;
.super Ljava/lang/Object;
.source "PluginExceptions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0015\n\u0002\u0008\u0005\u001a\'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\'\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010\u0004\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "",
        "seen",
        "goldenMask",
        "Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "",
        "b",
        "(IILkotlinx/serialization/descriptors/f;)V",
        "",
        "seenArray",
        "goldenMaskArray",
        "a",
        "([I[ILkotlinx/serialization/descriptors/f;)V",
        "kotlinx-serialization-core"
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
.method public static final a([I[ILkotlinx/serialization/descriptors/f;)V
    .locals 7
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlinx/serialization/i;
    .end annotation

    .prologue
    .line 1
    const-string v0, "seenArray"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "goldenMaskArray"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "descriptor"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    array-length v1, p1

    .line 22
    const/4 v2, 0x0

    .line 23
    move v3, v2

    .line 24
    :goto_0
    if-ge v3, v1, :cond_2

    .line 26
    aget v4, p1, v3

    .line 28
    aget v5, p0, v3

    .line 30
    not-int v5, v5

    .line 31
    and-int/2addr v4, v5

    .line 32
    if-eqz v4, :cond_1

    .line 34
    move v5, v2

    .line 35
    :goto_1
    const/16 v6, 0x20

    .line 37
    if-ge v5, v6, :cond_1

    .line 39
    and-int/lit8 v6, v4, 0x1

    .line 41
    if-eqz v6, :cond_0

    .line 43
    mul-int/lit8 v6, v3, 0x20

    .line 45
    add-int/2addr v6, v5

    .line 46
    invoke-interface {p2, v6}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 49
    move-result-object v6

    .line 50
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    :cond_0
    ushr-int/lit8 v4, v4, 0x1

    .line 55
    add-int/lit8 v5, v5, 0x1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    new-instance p0, Lkotlinx/serialization/MissingFieldException;

    .line 63
    invoke-interface {p2}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 66
    move-result-object p1

    .line 67
    invoke-direct {p0, v0, p1}, Lkotlinx/serialization/MissingFieldException;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 70
    throw p0
.end method

.method public static final b(IILkotlinx/serialization/descriptors/f;)V
    .locals 2
    .param p2    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlinx/serialization/i;
    .end annotation

    .prologue
    .line 1
    const-string v0, "descriptor"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    not-int p0, p0

    .line 12
    and-int/2addr p0, p1

    .line 13
    const/4 p1, 0x0

    .line 14
    :goto_0
    const/16 v1, 0x20

    .line 16
    if-ge p1, v1, :cond_1

    .line 18
    and-int/lit8 v1, p0, 0x1

    .line 20
    if-eqz v1, :cond_0

    .line 22
    invoke-interface {p2, p1}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    :cond_0
    ushr-int/lit8 p0, p0, 0x1

    .line 31
    add-int/lit8 p1, p1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    new-instance p0, Lkotlinx/serialization/MissingFieldException;

    .line 36
    invoke-interface {p2}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0, v0, p1}, Lkotlinx/serialization/MissingFieldException;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 43
    throw p0
.end method

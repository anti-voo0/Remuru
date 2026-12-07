.class public final Lkotlinx/serialization/internal/v0;
.super Ljava/lang/Object;
.source "InlineClassDescriptor.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a+\u0010\u0006\u001a\u00020\u0005\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "T",
        "",
        "name",
        "Lkotlinx/serialization/j;",
        "primitiveSerializer",
        "Lkotlinx/serialization/descriptors/f;",
        "a",
        "(Ljava/lang/String;Lkotlinx/serialization/j;)Lkotlinx/serialization/descriptors/f;",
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
.method public static final a(Ljava/lang/String;Lkotlinx/serialization/j;)Lkotlinx/serialization/descriptors/f;
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lkotlinx/serialization/j<",
            "TT;>;)",
            "Lkotlinx/serialization/descriptors/f;"
        }
    .end annotation

    .annotation runtime Lkotlinx/serialization/i;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "name"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "primitiveSerializer"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Lkotlinx/serialization/internal/u0;

    .line 13
    new-instance v1, Lkotlinx/serialization/internal/v0$a;

    .line 15
    invoke-direct {v1, p1}, Lkotlinx/serialization/internal/v0$a;-><init>(Lkotlinx/serialization/j;)V

    .line 18
    invoke-direct {v0, p0, v1}, Lkotlinx/serialization/internal/u0;-><init>(Ljava/lang/String;Lkotlinx/serialization/internal/p0;)V

    .line 21
    return-object v0
.end method

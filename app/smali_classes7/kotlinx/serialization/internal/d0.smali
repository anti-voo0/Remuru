.class public final Lkotlinx/serialization/internal/d0;
.super Lkotlinx/serialization/internal/q2;
.source "PrimitiveArraysSerializers.kt"

# interfaces
.implements Lkotlinx/serialization/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlinx/serialization/internal/q2<",
        "Ljava/lang/Double;",
        "[D",
        "Lkotlinx/serialization/internal/c0;",
        ">;",
        "Lkotlinx/serialization/j<",
        "[D>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c1\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0008*\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "Lkotlinx/serialization/internal/d0;",
        "Lkotlinx/serialization/j;",
        "",
        "Lkotlinx/serialization/internal/q2;",
        "",
        "Lkotlinx/serialization/internal/c0;",
        "<init>",
        "()V",
        "",
        "B",
        "([D)I",
        "E",
        "([D)Lkotlinx/serialization/internal/c0;",
        "C",
        "()[D",
        "Lkotlinx/serialization/encoding/d;",
        "decoder",
        "index",
        "builder",
        "",
        "checkIndex",
        "",
        "D",
        "(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/c0;Z)V",
        "Lkotlinx/serialization/encoding/e;",
        "encoder",
        "content",
        "size",
        "F",
        "(Lkotlinx/serialization/encoding/e;[DI)V",
        "kotlinx-serialization-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/PublishedApi;
.end annotation


# static fields
.field public static final c:Lkotlinx/serialization/internal/d0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lkotlinx/serialization/internal/d0;

    .line 3
    invoke-direct {v0}, Lkotlinx/serialization/internal/d0;-><init>()V

    .line 6
    sput-object v0, Lkotlinx/serialization/internal/d0;->c:Lkotlinx/serialization/internal/d0;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/jvm/internal/DoubleCompanionObject;->a:Lkotlin/jvm/internal/DoubleCompanionObject;

    .line 3
    invoke-static {v0}, Lcc/a;->F(Lkotlin/jvm/internal/DoubleCompanionObject;)Lkotlinx/serialization/j;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lkotlinx/serialization/internal/q2;-><init>(Lkotlinx/serialization/j;)V

    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic A(Lkotlinx/serialization/encoding/e;Ljava/lang/Object;I)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, [D

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lkotlinx/serialization/internal/d0;->F(Lkotlinx/serialization/encoding/e;[DI)V

    .line 6
    return-void
.end method

.method protected B([D)I
    .locals 1
    .param p1    # [D
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    array-length p1, p1

    .line 7
    return p1
.end method

.method protected C()[D
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [D

    .line 4
    return-object v0
.end method

.method protected D(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/c0;Z)V
    .locals 0
    .param p1    # Lkotlinx/serialization/encoding/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/serialization/internal/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string p4, "decoder"

    .line 3
    invoke-static {p1, p4}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p4, "builder"

    .line 8
    invoke-static {p3, p4}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0}, Lkotlinx/serialization/internal/q2;->a()Lkotlinx/serialization/descriptors/f;

    .line 14
    move-result-object p4

    .line 15
    invoke-interface {p1, p4, p2}, Lkotlinx/serialization/encoding/d;->D(Lkotlinx/serialization/descriptors/f;I)D

    .line 18
    move-result-wide p1

    .line 19
    invoke-virtual {p3, p1, p2}, Lkotlinx/serialization/internal/c0;->e(D)V

    .line 22
    return-void
.end method

.method protected E([D)Lkotlinx/serialization/internal/c0;
    .locals 1
    .param p1    # [D
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lkotlinx/serialization/internal/c0;

    .line 8
    invoke-direct {v0, p1}, Lkotlinx/serialization/internal/c0;-><init>([D)V

    .line 11
    return-object v0
.end method

.method protected F(Lkotlinx/serialization/encoding/e;[DI)V
    .locals 4
    .param p1    # Lkotlinx/serialization/encoding/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [D
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "encoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "content"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    if-ge v0, p3, :cond_0

    .line 14
    invoke-virtual {p0}, Lkotlinx/serialization/internal/q2;->a()Lkotlinx/serialization/descriptors/f;

    .line 17
    move-result-object v1

    .line 18
    aget-wide v2, p2, v0

    .line 20
    invoke-interface {p1, v1, v0, v2, v3}, Lkotlinx/serialization/encoding/e;->F(Lkotlinx/serialization/descriptors/f;ID)V

    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public bridge synthetic j(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, [D

    .line 3
    invoke-virtual {p0, p1}, Lkotlinx/serialization/internal/d0;->B([D)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic m(Lkotlinx/serialization/encoding/d;ILjava/lang/Object;Z)V
    .locals 0

    .prologue
    .line 1
    check-cast p3, Lkotlinx/serialization/internal/c0;

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lkotlinx/serialization/internal/d0;->D(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/c0;Z)V

    .line 6
    return-void
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, [D

    .line 3
    invoke-virtual {p0, p1}, Lkotlinx/serialization/internal/d0;->E([D)Lkotlinx/serialization/internal/c0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public w()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [D

    .line 4
    return-object v0
.end method

.method public bridge synthetic y(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/o2;Z)V
    .locals 0

    .prologue
    .line 1
    check-cast p3, Lkotlinx/serialization/internal/c0;

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lkotlinx/serialization/internal/d0;->D(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/c0;Z)V

    .line 6
    return-void
.end method

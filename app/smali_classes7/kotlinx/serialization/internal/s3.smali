.class public final Lkotlinx/serialization/internal/s3;
.super Lkotlinx/serialization/internal/q2;
.source "PrimitiveArraysSerializers.kt"

# interfaces
.implements Lkotlinx/serialization/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlinx/serialization/internal/q2<",
        "Lkotlin/ULong;",
        "Lkotlin/ULongArray;",
        "Lkotlinx/serialization/internal/r3;",
        ">;",
        "Lkotlinx/serialization/j<",
        "Lkotlin/ULongArray;",
        ">;"
    }
.end annotation

.annotation build Lkotlin/ExperimentalUnsignedTypes;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c1\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0008*\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "Lkotlinx/serialization/internal/s3;",
        "Lkotlinx/serialization/j;",
        "Lkotlin/ULongArray;",
        "Lkotlinx/serialization/internal/q2;",
        "Lkotlin/ULong;",
        "Lkotlinx/serialization/internal/r3;",
        "<init>",
        "()V",
        "",
        "B",
        "([J)I",
        "E",
        "([J)Lkotlinx/serialization/internal/r3;",
        "C",
        "()[J",
        "Lkotlinx/serialization/encoding/d;",
        "decoder",
        "index",
        "builder",
        "",
        "checkIndex",
        "",
        "D",
        "(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/r3;Z)V",
        "Lkotlinx/serialization/encoding/e;",
        "encoder",
        "content",
        "size",
        "F",
        "(Lkotlinx/serialization/encoding/e;[JI)V",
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

.annotation runtime Lkotlinx/serialization/g;
.end annotation


# static fields
.field public static final c:Lkotlinx/serialization/internal/s3;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lkotlinx/serialization/internal/s3;

    .line 3
    invoke-direct {v0}, Lkotlinx/serialization/internal/s3;-><init>()V

    .line 6
    sput-object v0, Lkotlinx/serialization/internal/s3;->c:Lkotlinx/serialization/internal/s3;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/ULong;->b:Lkotlin/ULong$Companion;

    .line 3
    invoke-static {v0}, Lcc/a;->z(Lkotlin/ULong$Companion;)Lkotlinx/serialization/j;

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
    check-cast p2, Lkotlin/ULongArray;

    .line 3
    invoke-virtual {p2}, Lkotlin/ULongArray;->G()[J

    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lkotlinx/serialization/internal/s3;->F(Lkotlinx/serialization/encoding/e;[JI)V

    .line 10
    return-void
.end method

.method protected B([J)I
    .locals 1
    .param p1    # [J
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "$this$collectionSize"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    array-length p1, p1

    .line 7
    return p1
.end method

.method protected C()[J
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [J

    .line 4
    return-object v0
.end method

.method protected D(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/r3;Z)V
    .locals 0
    .param p1    # Lkotlinx/serialization/encoding/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/serialization/internal/r3;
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
    invoke-interface {p1, p4, p2}, Lkotlinx/serialization/encoding/d;->k(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/f;

    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Lkotlinx/serialization/encoding/f;->g()J

    .line 22
    move-result-wide p1

    .line 23
    invoke-virtual {p3, p1, p2}, Lkotlinx/serialization/internal/r3;->e(J)V

    .line 26
    return-void
.end method

.method protected E([J)Lkotlinx/serialization/internal/r3;
    .locals 2
    .param p1    # [J
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "$this$toBuilder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lkotlinx/serialization/internal/r3;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, v1}, Lkotlinx/serialization/internal/r3;-><init>([JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    return-object v0
.end method

.method protected F(Lkotlinx/serialization/encoding/e;[JI)V
    .locals 4
    .param p1    # Lkotlinx/serialization/encoding/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [J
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
    invoke-interface {p1, v1, v0}, Lkotlinx/serialization/encoding/e;->u(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/h;

    .line 21
    move-result-object v1

    .line 22
    aget-wide v2, p2, v0

    .line 24
    invoke-interface {v1, v2, v3}, Lkotlinx/serialization/encoding/h;->z(J)V

    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public bridge synthetic j(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/ULongArray;

    .line 3
    invoke-virtual {p1}, Lkotlin/ULongArray;->G()[J

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lkotlinx/serialization/internal/s3;->B([J)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public bridge synthetic m(Lkotlinx/serialization/encoding/d;ILjava/lang/Object;Z)V
    .locals 0

    .prologue
    .line 1
    check-cast p3, Lkotlinx/serialization/internal/r3;

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lkotlinx/serialization/internal/s3;->D(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/r3;Z)V

    .line 6
    return-void
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/ULongArray;

    .line 3
    invoke-virtual {p1}, Lkotlin/ULongArray;->G()[J

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lkotlinx/serialization/internal/s3;->E([J)Lkotlinx/serialization/internal/r3;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public w()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [J

    .line 4
    invoke-static {v0}, Lkotlin/ULongArray;->c([J)Lkotlin/ULongArray;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public bridge synthetic y(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/o2;Z)V
    .locals 0

    .prologue
    .line 1
    check-cast p3, Lkotlinx/serialization/internal/r3;

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lkotlinx/serialization/internal/s3;->D(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/r3;Z)V

    .line 6
    return-void
.end method

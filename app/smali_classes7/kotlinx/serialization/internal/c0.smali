.class public final Lkotlinx/serialization/internal/c0;
.super Lkotlinx/serialization/internal/o2;
.source "PrimitiveArraysSerializers.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlinx/serialization/internal/o2<",
        "[D>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u000e\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0010\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0010\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0010@RX\u0090\u000e\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Lkotlinx/serialization/internal/c0;",
        "Lkotlinx/serialization/internal/o2;",
        "",
        "bufferWithData",
        "<init>",
        "([D)V",
        "",
        "requiredCapacity",
        "",
        "b",
        "(I)V",
        "",
        "c",
        "e",
        "(D)V",
        "f",
        "()[D",
        "a",
        "[D",
        "buffer",
        "value",
        "I",
        "d",
        "()I",
        "position",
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


# instance fields
.field private a:[D
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I


# direct methods
.method public constructor <init>([D)V
    .locals 1
    .param p1    # [D
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "bufferWithData"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Lkotlinx/serialization/internal/o2;-><init>()V

    .line 9
    iput-object p1, p0, Lkotlinx/serialization/internal/c0;->a:[D

    .line 11
    array-length p1, p1

    .line 12
    iput p1, p0, Lkotlinx/serialization/internal/c0;->b:I

    .line 14
    const/16 p1, 0xa

    .line 16
    invoke-virtual {p0, p1}, Lkotlinx/serialization/internal/c0;->b(I)V

    .line 19
    return-void
.end method


# virtual methods
.method public bridge synthetic a()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lkotlinx/serialization/internal/c0;->f()[D

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/c0;->a:[D

    .line 3
    array-length v1, v0

    .line 4
    if-ge v1, p1, :cond_1

    .line 6
    array-length v1, v0

    .line 7
    mul-int/lit8 v1, v1, 0x2

    .line 9
    if-ge p1, v1, :cond_0

    .line 11
    move p1, v1

    .line 12
    :cond_0
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 15
    move-result-object p1

    .line 16
    const-string v0, "copyOf(...)"

    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    iput-object p1, p0, Lkotlinx/serialization/internal/c0;->a:[D

    .line 23
    :cond_1
    return-void
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlinx/serialization/internal/c0;->b:I

    .line 3
    return v0
.end method

.method public final e(D)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0, v2, v0, v1}, Lkotlinx/serialization/internal/o2;->c(Lkotlinx/serialization/internal/o2;IILjava/lang/Object;)V

    .line 7
    iget-object v0, p0, Lkotlinx/serialization/internal/c0;->a:[D

    .line 9
    iget v1, p0, Lkotlinx/serialization/internal/c0;->b:I

    .line 11
    add-int/lit8 v2, v1, 0x1

    .line 13
    iput v2, p0, Lkotlinx/serialization/internal/c0;->b:I

    .line 15
    aput-wide p1, v0, v1

    .line 17
    return-void
.end method

.method public f()[D
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/c0;->a:[D

    .line 3
    iget v1, p0, Lkotlinx/serialization/internal/c0;->b:I

    .line 5
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 8
    move-result-object v0

    .line 9
    const-string v1, "copyOf(...)"

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    return-object v0
.end method

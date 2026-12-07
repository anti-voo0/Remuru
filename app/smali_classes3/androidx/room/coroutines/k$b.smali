.class final Landroidx/room/coroutines/k$b;
.super Landroidx/collection/k1;
.source "ConnectionPoolImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/coroutines/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/collection/k1<",
        "Ljava/lang/String;",
        "Lu3/f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\u0008\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\t\u0010\nJ1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00032\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/room/coroutines/k$b;",
        "Landroidx/collection/k1;",
        "",
        "Lu3/f;",
        "",
        "maxSize",
        "<init>",
        "(Landroidx/room/coroutines/k;I)V",
        "key",
        "a",
        "(Ljava/lang/String;)Lu3/f;",
        "",
        "evicted",
        "oldValue",
        "newValue",
        "",
        "b",
        "(ZLjava/lang/String;Lu3/f;Lu3/f;)V",
        "room-runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/room/coroutines/k;


# direct methods
.method public constructor <init>(Landroidx/room/coroutines/k;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/room/coroutines/k$b;->a:Landroidx/room/coroutines/k;

    .line 2
    invoke-direct {p0, p2}, Landroidx/collection/k1;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/room/coroutines/k;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    const/16 p2, 0x19

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/room/coroutines/k$b;-><init>(Landroidx/room/coroutines/k;I)V

    return-void
.end method


# virtual methods
.method protected a(Ljava/lang/String;)Lu3/f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/room/coroutines/k$b;->a:Landroidx/room/coroutines/k;

    .line 8
    invoke-static {v0}, Landroidx/room/coroutines/k;->a(Landroidx/room/coroutines/k;)Lu3/c;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lu3/c;->F2(Ljava/lang/String;)Lu3/f;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method protected b(ZLjava/lang/String;Lu3/f;Lu3/f;)V
    .locals 1
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lu3/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lu3/f;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "oldValue"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-interface {p3}, Lu3/f;->close()V

    .line 14
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/collection/k1;->entryRemoved(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    return-void
.end method

.method public bridge synthetic create(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/String;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/room/coroutines/k$b;->a(Ljava/lang/String;)Lu3/f;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic entryRemoved(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Ljava/lang/String;

    .line 3
    check-cast p3, Lu3/f;

    .line 5
    check-cast p4, Lu3/f;

    .line 7
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/room/coroutines/k$b;->b(ZLjava/lang/String;Lu3/f;Lu3/f;)V

    .line 10
    return-void
.end method

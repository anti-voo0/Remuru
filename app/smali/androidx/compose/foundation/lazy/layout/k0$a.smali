.class final Landroidx/compose/foundation/lazy/layout/k0$a;
.super Landroidx/compose/ui/node/g1;
.source "LazyLayoutItemAnimator.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/lazy/layout/k0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/foundation/lazy/layout/k0$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0082\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\u0008\u00030\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u0006\u0012\u0002\u0008\u00030\u0003H\u00c2\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000c*\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00002\u000c\u0008\u0002\u0010\u0004\u001a\u0006\u0012\u0002\u0008\u00030\u0003H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u00d6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eR\u0018\u0010\u0004\u001a\u0006\u0012\u0002\u0008\u00030\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u001f\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/k0$a;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/foundation/lazy/layout/k0$b;",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "animator",
        "<init>",
        "(Landroidx/compose/foundation/lazy/layout/k0;)V",
        "e",
        "()Landroidx/compose/foundation/lazy/layout/k0;",
        "h",
        "()Landroidx/compose/foundation/lazy/layout/k0$b;",
        "node",
        "",
        "j",
        "(Landroidx/compose/foundation/lazy/layout/k0$b;)V",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "f",
        "(Landroidx/compose/foundation/lazy/layout/k0;)Landroidx/compose/foundation/lazy/layout/k0$a;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "foundation"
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
.field private final c:Landroidx/compose/foundation/lazy/layout/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/layout/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/k0$a;->c:Landroidx/compose/foundation/lazy/layout/k0;

    .line 6
    return-void
.end method

.method private final e()Landroidx/compose/foundation/lazy/layout/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0$a;->c:Landroidx/compose/foundation/lazy/layout/k0;

    .line 3
    return-object v0
.end method

.method public static g(Landroidx/compose/foundation/lazy/layout/k0$a;Landroidx/compose/foundation/lazy/layout/k0;ILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/k0$a;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/k0$a;->c:Landroidx/compose/foundation/lazy/layout/k0;

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    new-instance p0, Landroidx/compose/foundation/lazy/layout/k0$a;

    .line 12
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/k0$a;-><init>(Landroidx/compose/foundation/lazy/layout/k0;)V

    .line 15
    return-object p0
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/k0$a;->h()Landroidx/compose/foundation/lazy/layout/k0$b;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "DisplayingDisappearingItemsElement"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/lazy/layout/k0$b;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/lazy/layout/k0$a;->j(Landroidx/compose/foundation/lazy/layout/k0$b;)V

    .line 6
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/lazy/layout/k0$a;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/foundation/lazy/layout/k0$a;

    .line 13
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/k0$a;->c:Landroidx/compose/foundation/lazy/layout/k0;

    .line 15
    iget-object p1, p1, Landroidx/compose/foundation/lazy/layout/k0$a;->c:Landroidx/compose/foundation/lazy/layout/k0;

    .line 17
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final f(Landroidx/compose/foundation/lazy/layout/k0;)Landroidx/compose/foundation/lazy/layout/k0$a;
    .locals 1
    .param p1    # Landroidx/compose/foundation/lazy/layout/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "*>;)",
            "Landroidx/compose/foundation/lazy/layout/k0$a;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/k0$a;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/lazy/layout/k0$a;-><init>(Landroidx/compose/foundation/lazy/layout/k0;)V

    .line 6
    return-object v0
.end method

.method public h()Landroidx/compose/foundation/lazy/layout/k0$b;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/k0$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/k0$a;->c:Landroidx/compose/foundation/lazy/layout/k0;

    .line 5
    invoke-direct {v0, v1}, Landroidx/compose/foundation/lazy/layout/k0$b;-><init>(Landroidx/compose/foundation/lazy/layout/k0;)V

    .line 8
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0$a;->c:Landroidx/compose/foundation/lazy/layout/k0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j(Landroidx/compose/foundation/lazy/layout/k0$b;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/lazy/layout/k0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0$a;->c:Landroidx/compose/foundation/lazy/layout/k0;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/lazy/layout/k0$b;->jc(Landroidx/compose/foundation/lazy/layout/k0;)V

    .line 6
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "DisplayingDisappearingItemsElement(animator="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/k0$a;->c:Landroidx/compose/foundation/lazy/layout/k0;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const/16 v1, 0x29

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

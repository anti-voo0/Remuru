.class final Landroidx/compose/animation/e3;
.super Landroidx/compose/ui/node/g1;
.source "EnterExitTransition.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/animation/f3;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000c\u0008\u0082\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006R\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0013*\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ&\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006R\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\nH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000cH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010 JT\u0010!\u001a\u00020\u00002\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u001e\u0008\u0002\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006R\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000cH\u00c6\u0001\u00a2\u0006\u0004\u0008!\u0010\"J\u0010\u0010$\u001a\u00020#H\u00d6\u0001\u00a2\u0006\u0004\u0008$\u0010%J\u0010\u0010\'\u001a\u00020&H\u00d6\u0001\u00a2\u0006\u0004\u0008\'\u0010(J\u001a\u0010,\u001a\u00020+2\u0008\u0010*\u001a\u0004\u0018\u00010)H\u00d6\u0003\u00a2\u0006\u0004\u0008,\u0010-R\u001d\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010.\u001a\u0004\u0008/\u0010\u001aR-\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006R\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0006\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u00103\u001a\u0004\u00084\u0010\u001eR\u0017\u0010\r\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u00105\u001a\u0004\u00086\u0010 \u00a8\u00067"
    }
    d2 = {
        "Landroidx/compose/animation/e3;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/animation/f3;",
        "Landroidx/compose/animation/core/n3;",
        "Landroidx/compose/animation/i0;",
        "transition",
        "Landroidx/compose/animation/core/n3$a;",
        "Landroidx/compose/ui/graphics/h2;",
        "Landroidx/compose/animation/core/u;",
        "veilAnimation",
        "Landroidx/compose/animation/n0;",
        "enter",
        "Landroidx/compose/animation/p0;",
        "exit",
        "<init>",
        "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V",
        "l",
        "()Landroidx/compose/animation/f3;",
        "node",
        "",
        "r",
        "(Landroidx/compose/animation/f3;)V",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "e",
        "()Landroidx/compose/animation/core/n3;",
        "f",
        "()Landroidx/compose/animation/core/n3$a;",
        "g",
        "()Landroidx/compose/animation/n0;",
        "h",
        "()Landroidx/compose/animation/p0;",
        "j",
        "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)Landroidx/compose/animation/e3;",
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
        "Landroidx/compose/animation/core/n3;",
        "p",
        "d",
        "Landroidx/compose/animation/core/n3$a;",
        "q",
        "Landroidx/compose/animation/n0;",
        "m",
        "Landroidx/compose/animation/p0;",
        "n",
        "animation"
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
.field private final c:Landroidx/compose/animation/core/n3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/animation/core/n3$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/graphics/h2;",
            "Landroidx/compose/animation/core/u;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/animation/n0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/animation/p0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n3$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">;",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/graphics/h2;",
            "Landroidx/compose/animation/core/u;",
            ">;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 8
    iput-object p3, p0, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 10
    iput-object p4, p0, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 12
    return-void
.end method

.method public static k(Landroidx/compose/animation/e3;Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;ILjava/lang/Object;)Landroidx/compose/animation/e3;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 3
    if-eqz p6, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 9
    if-eqz p6, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 13
    :cond_1
    and-int/lit8 p6, p5, 0x4

    .line 15
    if-eqz p6, :cond_2

    .line 17
    iget-object p3, p0, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 19
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 21
    if-eqz p5, :cond_3

    .line 23
    iget-object p4, p0, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 25
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    new-instance p0, Landroidx/compose/animation/e3;

    .line 30
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/animation/e3;-><init>(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V

    .line 33
    return-object p0
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/e3;->l()Landroidx/compose/animation/f3;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "veil"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "transition"

    .line 12
    iget-object v2, p0, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 14
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 20
    move-result-object v0

    .line 21
    const-string v1, "veilAnimation"

    .line 23
    iget-object v2, p0, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 25
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 31
    move-result-object v0

    .line 32
    const-string v1, "enter"

    .line 34
    iget-object v2, p0, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 36
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 42
    move-result-object p1

    .line 43
    const-string v0, "exit"

    .line 45
    iget-object v1, p0, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 47
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/f3;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/e3;->r(Landroidx/compose/animation/f3;)V

    .line 6
    return-void
.end method

.method public final e()Landroidx/compose/animation/core/n3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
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
    instance-of v1, p1, Landroidx/compose/animation/e3;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/animation/e3;

    .line 13
    iget-object v1, p0, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 15
    iget-object v3, p1, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 26
    iget-object v3, p1, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 37
    iget-object v3, p1, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 48
    iget-object p1, p1, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 50
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_5

    .line 56
    return v2

    .line 57
    :cond_5
    return v0
.end method

.method public final f()Landroidx/compose/animation/core/n3$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/graphics/h2;",
            "Landroidx/compose/animation/core/u;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/animation/n0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/animation/p0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 18
    iget-object v0, p0, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/animation/n0;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 27
    iget-object v1, p0, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 29
    invoke-virtual {v1}, Landroidx/compose/animation/p0;->hashCode()I

    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, v0

    .line 34
    return v1
.end method

.method public final j(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)Landroidx/compose/animation/e3;
    .locals 1
    .param p1    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n3$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">;",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/graphics/h2;",
            "Landroidx/compose/animation/core/u;",
            ">;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            ")",
            "Landroidx/compose/animation/e3;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/e3;

    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/compose/animation/e3;-><init>(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V

    .line 6
    return-object v0
.end method

.method public l()Landroidx/compose/animation/f3;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/f3;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 7
    iget-object v3, p0, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 9
    iget-object v4, p0, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/compose/animation/f3;-><init>(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V

    .line 14
    return-object v0
.end method

.method public final m()Landroidx/compose/animation/n0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 3
    return-object v0
.end method

.method public final n()Landroidx/compose/animation/p0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 3
    return-object v0
.end method

.method public final p()Landroidx/compose/animation/core/n3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 3
    return-object v0
.end method

.method public final q()Landroidx/compose/animation/core/n3$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/graphics/h2;",
            "Landroidx/compose/animation/core/u;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 3
    return-object v0
.end method

.method public r(Landroidx/compose/animation/f3;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/animation/f3;->mc(Landroidx/compose/animation/core/n3;)V

    .line 6
    iget-object v0, p0, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 8
    invoke-virtual {p1, v0}, Landroidx/compose/animation/f3;->nc(Landroidx/compose/animation/core/n3$a;)V

    .line 11
    iget-object v0, p0, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 13
    invoke-virtual {p1, v0}, Landroidx/compose/animation/f3;->kc(Landroidx/compose/animation/n0;)V

    .line 16
    iget-object v0, p0, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 18
    invoke-virtual {p1, v0}, Landroidx/compose/animation/f3;->lc(Landroidx/compose/animation/p0;)V

    .line 21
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
    const-string v1, "VeilModifierElement(transition="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/animation/e3;->c:Landroidx/compose/animation/core/n3;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", veilAnimation="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/animation/e3;->d:Landroidx/compose/animation/core/n3$a;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", enter="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/compose/animation/e3;->e:Landroidx/compose/animation/n0;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", exit="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-object v1, p0, Landroidx/compose/animation/e3;->f:Landroidx/compose/animation/p0;

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    const/16 v1, 0x29

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    return-object v0
.end method

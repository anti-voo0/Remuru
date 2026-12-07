.class final Landroidx/compose/foundation/style/d;
.super Ljava/lang/Object;
.source "StyleState.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Landroidx/compose/foundation/interaction/g;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000cR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/foundation/style/d;",
        "Landroidx/compose/foundation/interaction/g;",
        "T",
        "",
        "<init>",
        "()V",
        "",
        "b",
        "()Z",
        "interaction",
        "",
        "a",
        "(Landroidx/compose/foundation/interaction/g;)V",
        "c",
        "Ljava/lang/Object;",
        "setOrValue",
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
.field private a:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/foundation/interaction/g;)V
    .locals 2
    .param p1    # Landroidx/compose/foundation/interaction/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/d;->a:Ljava/lang/Object;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iput-object p1, p0, Landroidx/compose/foundation/style/d;->a:Ljava/lang/Object;

    .line 7
    return-void

    .line 8
    :cond_0
    instance-of v1, v0, Landroidx/collection/s2;

    .line 10
    if-eqz v1, :cond_1

    .line 12
    check-cast v0, Landroidx/collection/s2;

    .line 14
    invoke-virtual {v0, p1}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 17
    return-void

    .line 18
    :cond_1
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_2

    .line 24
    check-cast v0, Landroidx/compose/foundation/interaction/g;

    .line 26
    invoke-static {v0, p1}, Landroidx/collection/k3;->d(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/s2;

    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Landroidx/compose/foundation/style/d;->a:Ljava/lang/Object;

    .line 32
    :cond_2
    return-void
.end method

.method public final b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/d;->a:Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final c(Landroidx/compose/foundation/interaction/g;)V
    .locals 3
    .param p1    # Landroidx/compose/foundation/interaction/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/d;->a:Ljava/lang/Object;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    iput-object v2, p0, Landroidx/compose/foundation/style/d;->a:Ljava/lang/Object;

    .line 12
    return-void

    .line 13
    :cond_0
    instance-of v1, v0, Landroidx/collection/s2;

    .line 15
    if-eqz v1, :cond_3

    .line 17
    check-cast v0, Landroidx/collection/s2;

    .line 19
    invoke-virtual {v0, p1}, Landroidx/collection/s2;->g0(Ljava/lang/Object;)Z

    .line 22
    iget p1, v0, Landroidx/collection/j3;->d:I

    .line 24
    if-eqz p1, :cond_2

    .line 26
    const/4 v1, 0x1

    .line 27
    if-eq p1, v1, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {v0}, Landroidx/collection/j3;->i()Ljava/lang/Object;

    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Landroidx/compose/foundation/style/d;->a:Ljava/lang/Object;

    .line 36
    return-void

    .line 37
    :cond_2
    iput-object v2, p0, Landroidx/compose/foundation/style/d;->a:Ljava/lang/Object;

    .line 39
    :cond_3
    :goto_0
    return-void
.end method

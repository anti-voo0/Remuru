.class final Landroidx/compose/ui/node/u0$c;
.super Ljava/lang/Object;
.source "LookaheadDelegate.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f3;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/node/u0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001c\u0010\u0008\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001c\u0010\u000b\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR\"\u0010 \u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u0017\u001a\u0004\u0008\u0016\u0010\u0019\"\u0004\u0008\u001f\u0010\u001bR\u0014\u0010$\u001a\u00020!8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010#R\u0014\u0010&\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010%R\u0014\u0010(\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010%\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/compose/ui/node/u0$c;",
        "Landroidx/compose/ui/layout/f3;",
        "<init>",
        "(Landroidx/compose/ui/node/u0;)V",
        "Landroidx/compose/ui/layout/d3;",
        "",
        "value",
        "",
        "Q2",
        "(Landroidx/compose/ui/layout/d3;F)V",
        "Landroidx/compose/ui/layout/u3;",
        "C6",
        "(Landroidx/compose/ui/layout/u3;F)V",
        "",
        "a",
        "Z",
        "i",
        "()Z",
        "w",
        "(Z)V",
        "coordinatesAccessed",
        "Landroidx/compose/ui/unit/r;",
        "b",
        "J",
        "o",
        "()J",
        "z",
        "(J)V",
        "positionOnScreen",
        "Landroidx/compose/ui/unit/v;",
        "c",
        "G",
        "size",
        "Landroidx/compose/ui/layout/j0;",
        "X",
        "()Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "()F",
        "density",
        "s0",
        "fontScale",
        "ui"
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
.field private a:Z

.field private b:J

.field private c:J

.field final synthetic d:Landroidx/compose/ui/node/u0;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/node/u0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/u0$c;->d:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, Landroidx/compose/ui/node/u0$c;->b:J

    .line 17
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 25
    move-result-wide v0

    .line 26
    iput-wide v0, p0, Landroidx/compose/ui/node/u0$c;->c:J

    .line 28
    return-void
.end method


# virtual methods
.method public C6(Landroidx/compose/ui/layout/u3;F)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u0$c;->d:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/u0;->v3(Landroidx/compose/ui/layout/d3;F)V

    .line 6
    return-void
.end method

.method public final G(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/node/u0$c;->c:J

    .line 3
    return-void
.end method

.method public Q2(Landroidx/compose/ui/layout/d3;F)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u0$c;->d:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/u0;->w3(Landroidx/compose/ui/layout/d3;F)V

    .line 6
    return-void
.end method

.method public X()Landroidx/compose/ui/layout/j0;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/node/u0$c;->a:Z

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/u0$c;->d:Landroidx/compose/ui/node/u0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->X()Landroidx/compose/ui/layout/j0;

    .line 9
    move-result-object v0

    .line 10
    iget-wide v1, p0, Landroidx/compose/ui/node/u0$c;->b:J

    .line 12
    sget-object v3, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 14
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 20
    move-result-wide v3

    .line 21
    invoke-static {v1, v2, v3, v4}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 27
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->j(Landroidx/compose/ui/layout/j0;)J

    .line 30
    move-result-wide v1

    .line 31
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/s;->g(J)J

    .line 34
    move-result-wide v1

    .line 35
    iput-wide v1, p0, Landroidx/compose/ui/node/u0$c;->b:J

    .line 37
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->b()J

    .line 40
    move-result-wide v1

    .line 41
    iput-wide v1, p0, Landroidx/compose/ui/node/u0$c;->c:J

    .line 43
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/node/u0$c;->d:Landroidx/compose/ui/node/u0;

    .line 45
    invoke-virtual {v1}, Landroidx/compose/ui/node/u0;->C5()Landroidx/compose/ui/node/l0;

    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->H()V

    .line 56
    return-object v0
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u0$c;->d:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/node/u0$c;->c:J

    .line 3
    return-wide v0
.end method

.method public final i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/u0$c;->a:Z

    .line 3
    return v0
.end method

.method public final o()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/node/u0$c;->b:J

    .line 3
    return-wide v0
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u0$c;->d:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final w(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/u0$c;->a:Z

    .line 3
    return-void
.end method

.method public final z(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/node/u0$c;->b:J

    .line 3
    return-void
.end method

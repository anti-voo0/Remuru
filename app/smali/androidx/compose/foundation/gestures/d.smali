.class final Landroidx/compose/foundation/gestures/d;
.super Landroidx/compose/ui/node/g1;
.source "AnchoredDraggable.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/foundation/gestures/o<",
        "TT;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0002\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00030\u0002B[\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00172\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00082\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0013\u0010\"\u001a\u00020\u0017*\u00020!H\u0016\u00a2\u0006\u0004\u0008\"\u0010#R\u001a\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\'R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010(R\u0016\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0016\u0010\r\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010(R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/\u00a8\u00060"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/d;",
        "T",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/foundation/gestures/o;",
        "Landroidx/compose/foundation/gestures/y;",
        "state",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "",
        "enabled",
        "reverseDirection",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "startDragImmediately",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "<init>",
        "(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Ljava/lang/Boolean;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)V",
        "e",
        "()Landroidx/compose/foundation/gestures/o;",
        "node",
        "",
        "f",
        "(Landroidx/compose/foundation/gestures/o;)V",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "Landroidx/compose/foundation/gestures/y;",
        "d",
        "Landroidx/compose/foundation/gestures/u3;",
        "Z",
        "Ljava/lang/Boolean;",
        "g",
        "Landroidx/compose/foundation/interaction/j;",
        "h",
        "i",
        "Landroidx/compose/foundation/f5;",
        "j",
        "Landroidx/compose/foundation/gestures/y2;",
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
.field private final c:Landroidx/compose/foundation/gestures/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Z

.field private final f:Ljava/lang/Boolean;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Ljava/lang/Boolean;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Landroidx/compose/foundation/f5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final j:Landroidx/compose/foundation/gestures/y2;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Ljava/lang/Boolean;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Boolean;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Boolean;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Landroidx/compose/foundation/gestures/u3;",
            "Z",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/foundation/interaction/j;",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/foundation/f5;",
            "Landroidx/compose/foundation/gestures/y2;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/foundation/gestures/d;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/d;->d:Landroidx/compose/foundation/gestures/u3;

    .line 4
    iput-boolean p3, p0, Landroidx/compose/foundation/gestures/d;->e:Z

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/gestures/d;->f:Ljava/lang/Boolean;

    .line 6
    iput-object p5, p0, Landroidx/compose/foundation/gestures/d;->g:Landroidx/compose/foundation/interaction/j;

    .line 7
    iput-object p6, p0, Landroidx/compose/foundation/gestures/d;->h:Ljava/lang/Boolean;

    .line 8
    iput-object p7, p0, Landroidx/compose/foundation/gestures/d;->i:Landroidx/compose/foundation/f5;

    .line 9
    iput-object p8, p0, Landroidx/compose/foundation/gestures/d;->j:Landroidx/compose/foundation/gestures/y2;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Ljava/lang/Boolean;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p10, p9, 0x20

    const/4 v0, 0x0

    if-eqz p10, :cond_0

    move-object p6, v0

    :cond_0
    and-int/lit16 p9, p9, 0x80

    if-eqz p9, :cond_1

    move-object p9, v0

    :goto_0
    move-object p8, p7

    move-object p7, p6

    move-object p6, p5

    move-object p5, p4

    move p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_1
    move-object p9, p8

    goto :goto_0

    .line 10
    :goto_1
    invoke-direct/range {p1 .. p9}, Landroidx/compose/foundation/gestures/d;-><init>(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Ljava/lang/Boolean;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/d;->e()Landroidx/compose/foundation/gestures/o;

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
    const-string v0, "anchoredDraggable"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "state"

    .line 12
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->c:Landroidx/compose/foundation/gestures/y;

    .line 14
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 20
    move-result-object v0

    .line 21
    const-string v1, "orientation"

    .line 23
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->d:Landroidx/compose/foundation/gestures/u3;

    .line 25
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 31
    move-result-object v0

    .line 32
    iget-boolean v1, p0, Landroidx/compose/foundation/gestures/d;->e:Z

    .line 34
    const-string v2, "enabled"

    .line 36
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/s1;->a(ZLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 39
    move-result-object v0

    .line 40
    const-string v1, "reverseDirection"

    .line 42
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->f:Ljava/lang/Boolean;

    .line 44
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 50
    move-result-object v0

    .line 51
    const-string v1, "interactionSource"

    .line 53
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->g:Landroidx/compose/foundation/interaction/j;

    .line 55
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 58
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 61
    move-result-object v0

    .line 62
    const-string v1, "startDragImmediately"

    .line 64
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->h:Ljava/lang/Boolean;

    .line 66
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 69
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 72
    move-result-object v0

    .line 73
    const-string v1, "overscrollEffect"

    .line 75
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->i:Landroidx/compose/foundation/f5;

    .line 77
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 80
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 83
    move-result-object p1

    .line 84
    const-string v0, "flingBehavior"

    .line 86
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->j:Landroidx/compose/foundation/gestures/y2;

    .line 88
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 91
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/o;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/d;->f(Landroidx/compose/foundation/gestures/o;)V

    .line 6
    return-void
.end method

.method public e()Landroidx/compose/foundation/gestures/o;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/o;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->c:Landroidx/compose/foundation/gestures/y;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->d:Landroidx/compose/foundation/gestures/u3;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/gestures/d;->e:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/gestures/d;->f:Ljava/lang/Boolean;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/gestures/d;->g:Landroidx/compose/foundation/interaction/j;

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/gestures/d;->i:Landroidx/compose/foundation/f5;

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/gestures/d;->h:Ljava/lang/Boolean;

    .line 17
    iget-object v8, p0, Landroidx/compose/foundation/gestures/d;->j:Landroidx/compose/foundation/gestures/y2;

    .line 19
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/gestures/o;-><init>(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Ljava/lang/Boolean;Landroidx/compose/foundation/gestures/y2;)V

    .line 22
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
    instance-of v1, p1, Landroidx/compose/foundation/gestures/d;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->c:Landroidx/compose/foundation/gestures/y;

    .line 13
    check-cast p1, Landroidx/compose/foundation/gestures/d;

    .line 15
    iget-object v3, p1, Landroidx/compose/foundation/gestures/d;->c:Landroidx/compose/foundation/gestures/y;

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
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->d:Landroidx/compose/foundation/gestures/u3;

    .line 26
    iget-object v3, p1, Landroidx/compose/foundation/gestures/d;->d:Landroidx/compose/foundation/gestures/u3;

    .line 28
    if-eq v1, v3, :cond_3

    .line 30
    return v2

    .line 31
    :cond_3
    iget-boolean v1, p0, Landroidx/compose/foundation/gestures/d;->e:Z

    .line 33
    iget-boolean v3, p1, Landroidx/compose/foundation/gestures/d;->e:Z

    .line 35
    if-eq v1, v3, :cond_4

    .line 37
    return v2

    .line 38
    :cond_4
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->f:Ljava/lang/Boolean;

    .line 40
    iget-object v3, p1, Landroidx/compose/foundation/gestures/d;->f:Ljava/lang/Boolean;

    .line 42
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_5

    .line 48
    return v2

    .line 49
    :cond_5
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->g:Landroidx/compose/foundation/interaction/j;

    .line 51
    iget-object v3, p1, Landroidx/compose/foundation/gestures/d;->g:Landroidx/compose/foundation/interaction/j;

    .line 53
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_6

    .line 59
    return v2

    .line 60
    :cond_6
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->h:Ljava/lang/Boolean;

    .line 62
    iget-object v3, p1, Landroidx/compose/foundation/gestures/d;->h:Ljava/lang/Boolean;

    .line 64
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_7

    .line 70
    return v2

    .line 71
    :cond_7
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->i:Landroidx/compose/foundation/f5;

    .line 73
    iget-object v3, p1, Landroidx/compose/foundation/gestures/d;->i:Landroidx/compose/foundation/f5;

    .line 75
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_8

    .line 81
    return v2

    .line 82
    :cond_8
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->j:Landroidx/compose/foundation/gestures/y2;

    .line 84
    iget-object p1, p1, Landroidx/compose/foundation/gestures/d;->j:Landroidx/compose/foundation/gestures/y2;

    .line 86
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    move-result p1

    .line 90
    if-nez p1, :cond_9

    .line 92
    return v2

    .line 93
    :cond_9
    return v0
.end method

.method public f(Landroidx/compose/foundation/gestures/o;)V
    .locals 9
    .param p1    # Landroidx/compose/foundation/gestures/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->d:Landroidx/compose/foundation/gestures/u3;

    .line 5
    iget-boolean v3, p0, Landroidx/compose/foundation/gestures/d;->e:Z

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/gestures/d;->f:Ljava/lang/Boolean;

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/gestures/d;->g:Landroidx/compose/foundation/interaction/j;

    .line 11
    iget-object v6, p0, Landroidx/compose/foundation/gestures/d;->i:Landroidx/compose/foundation/f5;

    .line 13
    iget-object v7, p0, Landroidx/compose/foundation/gestures/d;->h:Ljava/lang/Boolean;

    .line 15
    iget-object v8, p0, Landroidx/compose/foundation/gestures/d;->j:Landroidx/compose/foundation/gestures/y2;

    .line 17
    move-object v0, p1

    .line 18
    invoke-virtual/range {v0 .. v8}, Landroidx/compose/foundation/gestures/o;->Id(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Ljava/lang/Boolean;Landroidx/compose/foundation/gestures/y2;)V

    .line 21
    return-void
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/d;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->d:Landroidx/compose/foundation/gestures/u3;

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/d;->e:Z

    .line 20
    invoke-static {v0, v2, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 23
    move-result v0

    .line 24
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->f:Ljava/lang/Boolean;

    .line 26
    const/4 v3, 0x0

    .line 27
    if-eqz v2, :cond_0

    .line 29
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 32
    move-result v2

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v2, v3

    .line 35
    :goto_0
    add-int/2addr v0, v2

    .line 36
    mul-int/2addr v0, v1

    .line 37
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->g:Landroidx/compose/foundation/interaction/j;

    .line 39
    if-eqz v2, :cond_1

    .line 41
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 44
    move-result v2

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move v2, v3

    .line 47
    :goto_1
    add-int/2addr v0, v2

    .line 48
    mul-int/2addr v0, v1

    .line 49
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->h:Ljava/lang/Boolean;

    .line 51
    if-eqz v2, :cond_2

    .line 53
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 56
    move-result v2

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    move v2, v3

    .line 59
    :goto_2
    add-int/2addr v0, v2

    .line 60
    mul-int/2addr v0, v1

    .line 61
    iget-object v2, p0, Landroidx/compose/foundation/gestures/d;->i:Landroidx/compose/foundation/f5;

    .line 63
    if-eqz v2, :cond_3

    .line 65
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 68
    move-result v2

    .line 69
    goto :goto_3

    .line 70
    :cond_3
    move v2, v3

    .line 71
    :goto_3
    add-int/2addr v0, v2

    .line 72
    mul-int/2addr v0, v1

    .line 73
    iget-object v1, p0, Landroidx/compose/foundation/gestures/d;->j:Landroidx/compose/foundation/gestures/y2;

    .line 75
    if-eqz v1, :cond_4

    .line 77
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 80
    move-result v3

    .line 81
    :cond_4
    add-int/2addr v0, v3

    .line 82
    return v0
.end method

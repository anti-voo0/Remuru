.class final Landroidx/compose/animation/j0;
.super Landroidx/compose/ui/node/g1;
.source "EnterExitTransition.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/animation/m0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008&\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u009b\u0001\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006R\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006R\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\u000c\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006R\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u001a\u0010&\u001a\u00020\u00122\u0008\u0010%\u001a\u0004\u0018\u00010$H\u0096\u0002\u00a2\u0006\u0004\u0008&\u0010\'R\u001d\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010(\u001a\u0004\u0008)\u0010*R:\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006R\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.\"\u0004\u0008/\u00100R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006R\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010,\u001a\u0004\u00081\u0010.\"\u0004\u00082\u00100R:\u0010\u000c\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006R\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00083\u0010,\u001a\u0004\u00084\u0010.\"\u0004\u00085\u00100R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00086\u00107\u001a\u0004\u00083\u00108\"\u0004\u00089\u0010:R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u0010<\u001a\u0004\u00086\u0010=\"\u0004\u0008>\u0010?R(\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010C\"\u0004\u0008D\u0010ER\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00081\u0010F\u001a\u0004\u0008;\u0010G\"\u0004\u0008H\u0010I\u00a8\u0006J"
    }
    d2 = {
        "Landroidx/compose/animation/j0;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/animation/m0;",
        "Landroidx/compose/animation/core/n3;",
        "Landroidx/compose/animation/i0;",
        "transition",
        "Landroidx/compose/animation/core/n3$a;",
        "Landroidx/compose/ui/unit/v;",
        "Landroidx/compose/animation/core/s;",
        "sizeAnimation",
        "Landroidx/compose/ui/unit/r;",
        "offsetAnimation",
        "slideAnimation",
        "Landroidx/compose/animation/n0;",
        "enter",
        "Landroidx/compose/animation/p0;",
        "exit",
        "Lkotlin/Function0;",
        "",
        "isEnabled",
        "Landroidx/compose/animation/y0;",
        "graphicsLayerBlock",
        "<init>",
        "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/y0;)V",
        "e",
        "()Landroidx/compose/animation/m0;",
        "node",
        "",
        "x",
        "(Landroidx/compose/animation/m0;)V",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/compose/animation/core/n3;",
        "m",
        "()Landroidx/compose/animation/core/n3;",
        "d",
        "Landroidx/compose/animation/core/n3$a;",
        "k",
        "()Landroidx/compose/animation/core/n3$a;",
        "u",
        "(Landroidx/compose/animation/core/n3$a;)V",
        "j",
        "t",
        "f",
        "l",
        "v",
        "g",
        "Landroidx/compose/animation/n0;",
        "()Landroidx/compose/animation/n0;",
        "q",
        "(Landroidx/compose/animation/n0;)V",
        "h",
        "Landroidx/compose/animation/p0;",
        "()Landroidx/compose/animation/p0;",
        "r",
        "(Landroidx/compose/animation/p0;)V",
        "i",
        "Lkotlin/jvm/functions/Function0;",
        "n",
        "()Lkotlin/jvm/functions/Function0;",
        "p",
        "(Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/animation/y0;",
        "()Landroidx/compose/animation/y0;",
        "s",
        "(Landroidx/compose/animation/y0;)V",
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

.field private d:Landroidx/compose/animation/core/n3$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroidx/compose/animation/core/n3$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Landroidx/compose/animation/core/n3$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Landroidx/compose/animation/n0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Landroidx/compose/animation/p0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Landroidx/compose/animation/y0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/y0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n3$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/n3$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/n3$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/animation/y0;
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
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/animation/core/s;",
            ">;",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/animation/y0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/j0;->c:Landroidx/compose/animation/core/n3;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/j0;->d:Landroidx/compose/animation/core/n3$a;

    .line 8
    iput-object p3, p0, Landroidx/compose/animation/j0;->e:Landroidx/compose/animation/core/n3$a;

    .line 10
    iput-object p4, p0, Landroidx/compose/animation/j0;->f:Landroidx/compose/animation/core/n3$a;

    .line 12
    iput-object p5, p0, Landroidx/compose/animation/j0;->g:Landroidx/compose/animation/n0;

    .line 14
    iput-object p6, p0, Landroidx/compose/animation/j0;->h:Landroidx/compose/animation/p0;

    .line 16
    iput-object p7, p0, Landroidx/compose/animation/j0;->i:Lkotlin/jvm/functions/Function0;

    .line 18
    iput-object p8, p0, Landroidx/compose/animation/j0;->j:Landroidx/compose/animation/y0;

    .line 20
    return-void
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/j0;->e()Landroidx/compose/animation/m0;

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
    const-string v0, "enterExitTransition"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "transition"

    .line 12
    iget-object v2, p0, Landroidx/compose/animation/j0;->c:Landroidx/compose/animation/core/n3;

    .line 14
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 20
    move-result-object v0

    .line 21
    const-string v1, "sizeAnimation"

    .line 23
    iget-object v2, p0, Landroidx/compose/animation/j0;->d:Landroidx/compose/animation/core/n3$a;

    .line 25
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 31
    move-result-object v0

    .line 32
    const-string v1, "offsetAnimation"

    .line 34
    iget-object v2, p0, Landroidx/compose/animation/j0;->e:Landroidx/compose/animation/core/n3$a;

    .line 36
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 42
    move-result-object v0

    .line 43
    const-string v1, "slideAnimation"

    .line 45
    iget-object v2, p0, Landroidx/compose/animation/j0;->f:Landroidx/compose/animation/core/n3$a;

    .line 47
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 53
    move-result-object v0

    .line 54
    const-string v1, "enter"

    .line 56
    iget-object v2, p0, Landroidx/compose/animation/j0;->g:Landroidx/compose/animation/n0;

    .line 58
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 61
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 64
    move-result-object v0

    .line 65
    const-string v1, "exit"

    .line 67
    iget-object v2, p0, Landroidx/compose/animation/j0;->h:Landroidx/compose/animation/p0;

    .line 69
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 72
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 75
    move-result-object p1

    .line 76
    const-string v0, "graphicsLayerBlock"

    .line 78
    iget-object v1, p0, Landroidx/compose/animation/j0;->j:Landroidx/compose/animation/y0;

    .line 80
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 83
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/m0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/j0;->x(Landroidx/compose/animation/m0;)V

    .line 6
    return-void
.end method

.method public e()Landroidx/compose/animation/m0;
    .locals 9
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/m0;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/j0;->c:Landroidx/compose/animation/core/n3;

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/j0;->d:Landroidx/compose/animation/core/n3$a;

    .line 7
    iget-object v3, p0, Landroidx/compose/animation/j0;->e:Landroidx/compose/animation/core/n3$a;

    .line 9
    iget-object v4, p0, Landroidx/compose/animation/j0;->f:Landroidx/compose/animation/core/n3$a;

    .line 11
    iget-object v5, p0, Landroidx/compose/animation/j0;->g:Landroidx/compose/animation/n0;

    .line 13
    iget-object v6, p0, Landroidx/compose/animation/j0;->h:Landroidx/compose/animation/p0;

    .line 15
    iget-object v7, p0, Landroidx/compose/animation/j0;->i:Lkotlin/jvm/functions/Function0;

    .line 17
    iget-object v8, p0, Landroidx/compose/animation/j0;->j:Landroidx/compose/animation/y0;

    .line 19
    invoke-direct/range {v0 .. v8}, Landroidx/compose/animation/m0;-><init>(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/y0;)V

    .line 22
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/animation/j0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/animation/j0;

    .line 7
    iget-object v0, p1, Landroidx/compose/animation/j0;->c:Landroidx/compose/animation/core/n3;

    .line 9
    iget-object v1, p0, Landroidx/compose/animation/j0;->c:Landroidx/compose/animation/core/n3;

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p1, Landroidx/compose/animation/j0;->d:Landroidx/compose/animation/core/n3$a;

    .line 19
    iget-object v1, p0, Landroidx/compose/animation/j0;->d:Landroidx/compose/animation/core/n3$a;

    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    iget-object v0, p1, Landroidx/compose/animation/j0;->e:Landroidx/compose/animation/core/n3$a;

    .line 29
    iget-object v1, p0, Landroidx/compose/animation/j0;->e:Landroidx/compose/animation/core/n3$a;

    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    iget-object v0, p1, Landroidx/compose/animation/j0;->f:Landroidx/compose/animation/core/n3$a;

    .line 39
    iget-object v1, p0, Landroidx/compose/animation/j0;->f:Landroidx/compose/animation/core/n3$a;

    .line 41
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_0

    .line 47
    iget-object v0, p1, Landroidx/compose/animation/j0;->g:Landroidx/compose/animation/n0;

    .line 49
    iget-object v1, p0, Landroidx/compose/animation/j0;->g:Landroidx/compose/animation/n0;

    .line 51
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_0

    .line 57
    iget-object v0, p1, Landroidx/compose/animation/j0;->h:Landroidx/compose/animation/p0;

    .line 59
    iget-object v1, p0, Landroidx/compose/animation/j0;->h:Landroidx/compose/animation/p0;

    .line 61
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_0

    .line 67
    iget-object v0, p1, Landroidx/compose/animation/j0;->i:Lkotlin/jvm/functions/Function0;

    .line 69
    iget-object v1, p0, Landroidx/compose/animation/j0;->i:Lkotlin/jvm/functions/Function0;

    .line 71
    if-ne v0, v1, :cond_0

    .line 73
    iget-object p1, p1, Landroidx/compose/animation/j0;->j:Landroidx/compose/animation/y0;

    .line 75
    iget-object v0, p0, Landroidx/compose/animation/j0;->j:Landroidx/compose/animation/y0;

    .line 77
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_0

    .line 83
    const/4 p1, 0x1

    .line 84
    return p1

    .line 85
    :cond_0
    const/4 p1, 0x0

    .line 86
    return p1
.end method

.method public final f()Landroidx/compose/animation/n0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/j0;->g:Landroidx/compose/animation/n0;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/animation/p0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/j0;->h:Landroidx/compose/animation/p0;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/animation/y0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/j0;->j:Landroidx/compose/animation/y0;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/j0;->c:Landroidx/compose/animation/core/n3;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/compose/animation/j0;->d:Landroidx/compose/animation/core/n3$a;

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 17
    move-result v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v1, v2

    .line 20
    :goto_0
    add-int/2addr v0, v1

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 23
    iget-object v1, p0, Landroidx/compose/animation/j0;->e:Landroidx/compose/animation/core/n3$a;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 30
    move-result v1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v1, v2

    .line 33
    :goto_1
    add-int/2addr v0, v1

    .line 34
    mul-int/lit8 v0, v0, 0x1f

    .line 36
    iget-object v1, p0, Landroidx/compose/animation/j0;->f:Landroidx/compose/animation/core/n3$a;

    .line 38
    if-eqz v1, :cond_2

    .line 40
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 43
    move-result v2

    .line 44
    :cond_2
    add-int/2addr v0, v2

    .line 45
    mul-int/lit8 v0, v0, 0x1f

    .line 47
    iget-object v1, p0, Landroidx/compose/animation/j0;->g:Landroidx/compose/animation/n0;

    .line 49
    invoke-virtual {v1}, Landroidx/compose/animation/n0;->hashCode()I

    .line 52
    move-result v1

    .line 53
    add-int/2addr v1, v0

    .line 54
    mul-int/lit8 v1, v1, 0x1f

    .line 56
    iget-object v0, p0, Landroidx/compose/animation/j0;->h:Landroidx/compose/animation/p0;

    .line 58
    invoke-virtual {v0}, Landroidx/compose/animation/p0;->hashCode()I

    .line 61
    move-result v0

    .line 62
    add-int/2addr v0, v1

    .line 63
    mul-int/lit8 v0, v0, 0x1f

    .line 65
    iget-object v1, p0, Landroidx/compose/animation/j0;->i:Lkotlin/jvm/functions/Function0;

    .line 67
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 70
    move-result v1

    .line 71
    add-int/2addr v1, v0

    .line 72
    mul-int/lit8 v1, v1, 0x1f

    .line 74
    iget-object v0, p0, Landroidx/compose/animation/j0;->j:Landroidx/compose/animation/y0;

    .line 76
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 79
    move-result v0

    .line 80
    add-int/2addr v0, v1

    .line 81
    return v0
.end method

.method public final j()Landroidx/compose/animation/core/n3$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/j0;->e:Landroidx/compose/animation/core/n3$a;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/compose/animation/core/n3$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/j0;->d:Landroidx/compose/animation/core/n3$a;

    .line 3
    return-object v0
.end method

.method public final l()Landroidx/compose/animation/core/n3$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/j0;->f:Landroidx/compose/animation/core/n3$a;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/compose/animation/core/n3;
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
    iget-object v0, p0, Landroidx/compose/animation/j0;->c:Landroidx/compose/animation/core/n3;

    .line 3
    return-object v0
.end method

.method public final n()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/j0;->i:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final p(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/j0;->i:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final q(Landroidx/compose/animation/n0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/j0;->g:Landroidx/compose/animation/n0;

    .line 3
    return-void
.end method

.method public final r(Landroidx/compose/animation/p0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/j0;->h:Landroidx/compose/animation/p0;

    .line 3
    return-void
.end method

.method public final s(Landroidx/compose/animation/y0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/j0;->j:Landroidx/compose/animation/y0;

    .line 3
    return-void
.end method

.method public final t(Landroidx/compose/animation/core/n3$a;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/n3$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/j0;->e:Landroidx/compose/animation/core/n3$a;

    .line 3
    return-void
.end method

.method public final u(Landroidx/compose/animation/core/n3$a;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/n3$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/animation/core/s;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/j0;->d:Landroidx/compose/animation/core/n3$a;

    .line 3
    return-void
.end method

.method public final v(Landroidx/compose/animation/core/n3$a;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/n3$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">.a<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/j0;->f:Landroidx/compose/animation/core/n3$a;

    .line 3
    return-void
.end method

.method public x(Landroidx/compose/animation/m0;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/j0;->c:Landroidx/compose/animation/core/n3;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/animation/m0;->Bc(Landroidx/compose/animation/core/n3;)V

    .line 6
    iget-object v0, p0, Landroidx/compose/animation/j0;->d:Landroidx/compose/animation/core/n3$a;

    .line 8
    invoke-virtual {p1, v0}, Landroidx/compose/animation/m0;->zc(Landroidx/compose/animation/core/n3$a;)V

    .line 11
    iget-object v0, p0, Landroidx/compose/animation/j0;->e:Landroidx/compose/animation/core/n3$a;

    .line 13
    invoke-virtual {p1, v0}, Landroidx/compose/animation/m0;->yc(Landroidx/compose/animation/core/n3$a;)V

    .line 16
    iget-object v0, p0, Landroidx/compose/animation/j0;->f:Landroidx/compose/animation/core/n3$a;

    .line 18
    invoke-virtual {p1, v0}, Landroidx/compose/animation/m0;->Ac(Landroidx/compose/animation/core/n3$a;)V

    .line 21
    iget-object v0, p0, Landroidx/compose/animation/j0;->g:Landroidx/compose/animation/n0;

    .line 23
    invoke-virtual {p1, v0}, Landroidx/compose/animation/m0;->uc(Landroidx/compose/animation/n0;)V

    .line 26
    iget-object v0, p0, Landroidx/compose/animation/j0;->h:Landroidx/compose/animation/p0;

    .line 28
    invoke-virtual {p1, v0}, Landroidx/compose/animation/m0;->vc(Landroidx/compose/animation/p0;)V

    .line 31
    iget-object v0, p0, Landroidx/compose/animation/j0;->i:Lkotlin/jvm/functions/Function0;

    .line 33
    invoke-virtual {p1, v0}, Landroidx/compose/animation/m0;->tc(Lkotlin/jvm/functions/Function0;)V

    .line 36
    iget-object v0, p0, Landroidx/compose/animation/j0;->j:Landroidx/compose/animation/y0;

    .line 38
    invoke-virtual {p1, v0}, Landroidx/compose/animation/m0;->wc(Landroidx/compose/animation/y0;)V

    .line 41
    return-void
.end method

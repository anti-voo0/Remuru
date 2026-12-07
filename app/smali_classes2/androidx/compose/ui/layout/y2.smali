.class final Landroidx/compose/ui/layout/y2;
.super Ljava/lang/Object;
.source "RectRulers.kt"

# interfaces
.implements Landroidx/compose/ui/layout/x2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000b\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R\"\u0010\u001a\u001a\u00020\n8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u000c\u001a\u0004\u0008\u0019\u0010\u000e\"\u0004\u0008\u0012\u0010\u000fR\"\u0010\u001c\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u0013\u001a\u0004\u0008\u0008\u0010\u0015\"\u0004\u0008\u001b\u0010\u0017\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/ui/layout/y2;",
        "Landroidx/compose/ui/layout/x2;",
        "",
        "name",
        "<init>",
        "(Ljava/lang/String;)V",
        "toString",
        "()Ljava/lang/String;",
        "b",
        "Ljava/lang/String;",
        "Landroidx/compose/ui/layout/u3;",
        "c",
        "Landroidx/compose/ui/layout/u3;",
        "H",
        "()Landroidx/compose/ui/layout/u3;",
        "(Landroidx/compose/ui/layout/u3;)V",
        "left",
        "Landroidx/compose/ui/layout/v;",
        "d",
        "Landroidx/compose/ui/layout/v;",
        "e",
        "()Landroidx/compose/ui/layout/v;",
        "f",
        "(Landroidx/compose/ui/layout/v;)V",
        "top",
        "G",
        "right",
        "a",
        "bottom",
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
.field private final b:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/layout/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/compose/ui/layout/v;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/compose/ui/layout/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Landroidx/compose/ui/layout/v;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/layout/y2;->b:Ljava/lang/String;

    .line 6
    new-instance p1, Landroidx/compose/ui/layout/u3;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, v0, v0}, Landroidx/compose/ui/layout/d3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    iput-object p1, p0, Landroidx/compose/ui/layout/y2;->c:Landroidx/compose/ui/layout/u3;

    .line 14
    new-instance p1, Landroidx/compose/ui/layout/v;

    .line 16
    invoke-direct {p1, v0, v0}, Landroidx/compose/ui/layout/d3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    iput-object p1, p0, Landroidx/compose/ui/layout/y2;->d:Landroidx/compose/ui/layout/v;

    .line 21
    new-instance p1, Landroidx/compose/ui/layout/u3;

    .line 23
    invoke-direct {p1, v0, v0}, Landroidx/compose/ui/layout/d3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 26
    iput-object p1, p0, Landroidx/compose/ui/layout/y2;->e:Landroidx/compose/ui/layout/u3;

    .line 28
    new-instance p1, Landroidx/compose/ui/layout/v;

    .line 30
    invoke-direct {p1, v0, v0}, Landroidx/compose/ui/layout/d3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 33
    iput-object p1, p0, Landroidx/compose/ui/layout/y2;->f:Landroidx/compose/ui/layout/v;

    .line 35
    return-void
.end method


# virtual methods
.method public G()Landroidx/compose/ui/layout/u3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y2;->e:Landroidx/compose/ui/layout/u3;

    .line 3
    return-object v0
.end method

.method public H()Landroidx/compose/ui/layout/u3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y2;->c:Landroidx/compose/ui/layout/u3;

    .line 3
    return-object v0
.end method

.method public a(Landroidx/compose/ui/layout/v;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/v;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/y2;->f:Landroidx/compose/ui/layout/v;

    .line 3
    return-void
.end method

.method public b()Landroidx/compose/ui/layout/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y2;->f:Landroidx/compose/ui/layout/v;

    .line 3
    return-object v0
.end method

.method public c(Landroidx/compose/ui/layout/u3;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/y2;->c:Landroidx/compose/ui/layout/u3;

    .line 3
    return-void
.end method

.method public d(Landroidx/compose/ui/layout/u3;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/y2;->e:Landroidx/compose/ui/layout/u3;

    .line 3
    return-void
.end method

.method public e()Landroidx/compose/ui/layout/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y2;->d:Landroidx/compose/ui/layout/v;

    .line 3
    return-object v0
.end method

.method public f(Landroidx/compose/ui/layout/v;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/v;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/y2;->d:Landroidx/compose/ui/layout/v;

    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y2;->b:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    const-string v1, "RectRulers("

    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    iget-object v1, p0, Landroidx/compose/ui/layout/y2;->b:Ljava/lang/String;

    .line 14
    const/16 v2, 0x29

    .line 16
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/layout/bc;->a(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_0
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

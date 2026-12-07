.class final Landroidx/compose/foundation/text/contextmenu/internal/m0;
.super Ljava/lang/Object;
.source "DefaultTextContextMenuDropdownProvider.android.kt"

# interfaces
.implements Landroidx/compose/ui/window/v;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001b\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J/\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0002\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R$\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u0018\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR$\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u0012\u001a\u0004\u0008\u001e\u0010\u0014\"\u0004\u0008\u001f\u0010\u0016R$\u0010&\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010\"\u001a\u0004\u0008!\u0010#\"\u0004\u0008$\u0010%\u00a8\u0006\'"
    }
    d2 = {
        "Landroidx/compose/foundation/text/contextmenu/internal/m0;",
        "Landroidx/compose/ui/window/v;",
        "popupPositionProvider",
        "<init>",
        "(Landroidx/compose/ui/window/v;)V",
        "Landroidx/compose/ui/unit/t;",
        "anchorBounds",
        "Landroidx/compose/ui/unit/v;",
        "windowSize",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "popupContentSize",
        "Landroidx/compose/ui/unit/r;",
        "a",
        "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J",
        "Landroidx/compose/ui/window/v;",
        "b",
        "()Landroidx/compose/ui/window/v;",
        "Landroidx/compose/ui/unit/v;",
        "f",
        "()Landroidx/compose/ui/unit/v;",
        "j",
        "(Landroidx/compose/ui/unit/v;)V",
        "previousWindowSize",
        "c",
        "Landroidx/compose/ui/unit/x;",
        "()Landroidx/compose/ui/unit/x;",
        "g",
        "(Landroidx/compose/ui/unit/x;)V",
        "previousLayoutDirection",
        "d",
        "h",
        "previousPopupContentSize",
        "e",
        "Landroidx/compose/ui/unit/r;",
        "()Landroidx/compose/ui/unit/r;",
        "i",
        "(Landroidx/compose/ui/unit/r;)V",
        "previousPosition",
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
.field private final a:Landroidx/compose/ui/window/v;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/unit/v;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Landroidx/compose/ui/unit/v;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroidx/compose/ui/unit/r;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/window/v;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->a:Landroidx/compose/ui/window/v;

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J
    .locals 7
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->e:Landroidx/compose/ui/unit/r;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->b:Landroidx/compose/ui/unit/v;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 10
    move v1, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/unit/v;->q()J

    .line 15
    move-result-wide v3

    .line 16
    invoke-static {v3, v4, p2, p3}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 19
    move-result v1

    .line 20
    :goto_0
    if-eqz v1, :cond_2

    .line 22
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->c:Landroidx/compose/ui/unit/x;

    .line 24
    if-ne v1, p4, :cond_2

    .line 26
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->d:Landroidx/compose/ui/unit/v;

    .line 28
    if-nez v1, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {v1}, Landroidx/compose/ui/unit/v;->q()J

    .line 34
    move-result-wide v1

    .line 35
    invoke-static {v1, v2, p5, p6}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 38
    move-result v2

    .line 39
    :goto_1
    if-eqz v2, :cond_2

    .line 41
    invoke-virtual {v0}, Landroidx/compose/ui/unit/r;->x()J

    .line 44
    move-result-wide p1

    .line 45
    return-wide p1

    .line 46
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->a:Landroidx/compose/ui/window/v;

    .line 48
    move-object v1, p1

    .line 49
    move-wide v2, p2

    .line 50
    move-object v4, p4

    .line 51
    move-wide v5, p5

    .line 52
    invoke-interface/range {v0 .. v6}, Landroidx/compose/ui/window/v;->a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J

    .line 55
    move-result-wide p1

    .line 56
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 59
    move-result-object p3

    .line 60
    iput-object p3, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->b:Landroidx/compose/ui/unit/v;

    .line 62
    iput-object v4, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->c:Landroidx/compose/ui/unit/x;

    .line 64
    invoke-static {v5, v6}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 67
    move-result-object p3

    .line 68
    iput-object p3, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->d:Landroidx/compose/ui/unit/v;

    .line 70
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 73
    move-result-object p3

    .line 74
    iput-object p3, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->e:Landroidx/compose/ui/unit/r;

    .line 76
    return-wide p1
.end method

.method public final b()Landroidx/compose/ui/window/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->a:Landroidx/compose/ui/window/v;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->c:Landroidx/compose/ui/unit/x;

    .line 3
    return-object v0
.end method

.method public final d()Landroidx/compose/ui/unit/v;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->d:Landroidx/compose/ui/unit/v;

    .line 3
    return-object v0
.end method

.method public final e()Landroidx/compose/ui/unit/r;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->e:Landroidx/compose/ui/unit/r;

    .line 3
    return-object v0
.end method

.method public final f()Landroidx/compose/ui/unit/v;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->b:Landroidx/compose/ui/unit/v;

    .line 3
    return-object v0
.end method

.method public final g(Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->c:Landroidx/compose/ui/unit/x;

    .line 3
    return-void
.end method

.method public final h(Landroidx/compose/ui/unit/v;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/v;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->d:Landroidx/compose/ui/unit/v;

    .line 3
    return-void
.end method

.method public final i(Landroidx/compose/ui/unit/r;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/r;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->e:Landroidx/compose/ui/unit/r;

    .line 3
    return-void
.end method

.method public final j(Landroidx/compose/ui/unit/v;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/v;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/m0;->b:Landroidx/compose/ui/unit/v;

    .line 3
    return-void
.end method

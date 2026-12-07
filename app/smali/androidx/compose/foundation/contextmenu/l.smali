.class public final Landroidx/compose/foundation/contextmenu/l;
.super Ljava/lang/Object;
.source "ContextMenuGestures.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\'\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/contextmenu/u;",
        "state",
        "b",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/u;)Landroidx/compose/ui/g0;",
        "Lkotlin/Function1;",
        "Lo0/g;",
        "",
        "onOpenGesture",
        "c",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/foundation/contextmenu/u;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/contextmenu/l;->d(Landroidx/compose/foundation/contextmenu/u;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/u;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/contextmenu/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/contextmenu/k;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/contextmenu/k;-><init>(Landroidx/compose/foundation/contextmenu/u;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/foundation/contextmenu/l;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;
    .locals 2
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/contextmenu/m;->a:Landroidx/compose/foundation/contextmenu/m;

    .line 3
    new-instance v1, Landroidx/compose/foundation/contextmenu/l$a;

    .line 5
    invoke-direct {v1, p1}, Landroidx/compose/foundation/contextmenu/l$a;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 8
    invoke-static {p0, v0, v1}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method private static final d(Landroidx/compose/foundation/contextmenu/u;Lo0/g;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/contextmenu/u$a$b;

    .line 3
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 6
    move-result-wide v1

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {v0, v1, v2, p1}, Landroidx/compose/foundation/contextmenu/u$a$b;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/contextmenu/u;->b(Landroidx/compose/foundation/contextmenu/u$a;)V

    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method

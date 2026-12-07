.class public final Landroidx/compose/foundation/text/contextmenu/modifier/s;
.super Landroidx/compose/ui/node/m;
.source "TextContextMenuToolbarHandlerModifier.kt"

# interfaces
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/foundation/text/contextmenu/provider/k;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextContextMenuToolbarHandlerModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,259:1\n85#2:260\n*S KotlinDebug\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode\n*L\n166#1:260\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Be\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\n\u001a\u001a\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006\u0012\u001e\u0010\u000b\u001a\u001a\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0017\u0010\u0015J\r\u0010\u0018\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0018\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008 \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\u0013R:\u0010\n\u001a\u001a\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*\"\u0004\u0008+\u0010,R:\u0010\u000b\u001a\u001a\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008-\u0010(\u001a\u0004\u0008.\u0010*\"\u0004\u0008/\u0010,R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00080\u0010(\u001a\u0004\u00081\u0010*\"\u0004\u00082\u0010,R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u001b\u0010:\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00087\u00108\u001a\u0004\u00089\u0010!R\u0016\u0010=\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<\u00a8\u0006>"
    }
    d2 = {
        "Landroidx/compose/foundation/text/contextmenu/modifier/s;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/foundation/text/contextmenu/provider/k;",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "requester",
        "Lkotlin/Function1;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "",
        "onShow",
        "onHide",
        "Landroidx/compose/ui/layout/j0;",
        "Lo0/j;",
        "computeContentBounds",
        "<init>",
        "(Landroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "toolbarRequester",
        "Ec",
        "(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V",
        "Pb",
        "()V",
        "Qb",
        "Dc",
        "yc",
        "destinationCoordinates",
        "Lo0/g;",
        "H5",
        "(Landroidx/compose/ui/layout/j0;)J",
        "Oa",
        "(Landroidx/compose/ui/layout/j0;)Lo0/j;",
        "La0/d;",
        "o",
        "()La0/d;",
        "s",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "xc",
        "()Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "Cc",
        "t",
        "Lkotlin/jvm/functions/Function1;",
        "wc",
        "()Lkotlin/jvm/functions/Function1;",
        "Bc",
        "(Lkotlin/jvm/functions/Function1;)V",
        "u",
        "vc",
        "Ac",
        "v",
        "tc",
        "zc",
        "Lkotlinx/coroutines/m2;",
        "w",
        "Lkotlinx/coroutines/m2;",
        "textToolbarJob",
        "x",
        "Landroidx/compose/runtime/d9;",
        "uc",
        "derivedData",
        "y",
        "Lo0/j;",
        "previousContentBounds",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextContextMenuToolbarHandlerModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,259:1\n85#2:260\n*S KotlinDebug\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode\n*L\n166#1:260\n*E\n"
    }
.end annotation


# static fields
.field public static final z:I = 0x8


# instance fields
.field private s:Landroidx/compose/foundation/text/contextmenu/modifier/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private u:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private v:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/j0;",
            "Lo0/j;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final x:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private y:Lo0/j;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/contextmenu/modifier/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/j0;",
            "Lo0/j;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->s:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->t:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->u:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->v:Lkotlin/jvm/functions/Function1;

    .line 12
    new-instance p1, Landroidx/compose/foundation/text/contextmenu/modifier/r;

    .line 14
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/contextmenu/modifier/r;-><init>(Landroidx/compose/foundation/text/contextmenu/modifier/s;)V

    .line 17
    invoke-static {p1}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->x:Landroidx/compose/runtime/d9;

    .line 23
    sget-object p1, Lo0/j;->e:Lo0/j$a;

    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->y:Lo0/j;

    .line 34
    return-void
.end method

.method public static synthetic rc(Landroidx/compose/foundation/text/contextmenu/modifier/s;)La0/d;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/contextmenu/modifier/s;->sc(Landroidx/compose/foundation/text/contextmenu/modifier/s;)La0/d;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final sc(Landroidx/compose/foundation/text/contextmenu/modifier/s;)La0/d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/compose/foundation/text/contextmenu/modifier/n;->d(Landroidx/compose/ui/node/j;)La0/d;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, La0/d;->b:La0/d$a;

    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, La0/d;->a()La0/d;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private final uc()La0/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->x:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, La0/d;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final Ac(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->u:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final Bc(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->t:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final Cc(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/contextmenu/modifier/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->s:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 3
    return-void
.end method

.method public final Dc()V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->w:Lkotlinx/coroutines/m2;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {v0}, Lkotlinx/coroutines/m2;->isActive()Z

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {}, Landroidx/compose/foundation/text/contextmenu/provider/o;->f()Landroidx/compose/runtime/g6;

    .line 22
    move-result-object v0

    .line 23
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroidx/compose/foundation/text/contextmenu/provider/l;

    .line 29
    if-nez v0, :cond_1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 35
    move-result-object v1

    .line 36
    sget-object v3, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 38
    new-instance v4, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;

    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-direct {v4, p0, v0, v2}, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;-><init>(Landroidx/compose/foundation/text/contextmenu/modifier/s;Landroidx/compose/foundation/text/contextmenu/provider/l;Lkotlin/coroutines/Continuation;)V

    .line 44
    const/4 v5, 0x1

    .line 45
    const/4 v6, 0x0

    .line 46
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->w:Lkotlinx/coroutines/m2;

    .line 52
    :cond_2
    :goto_0
    return-void
.end method

.method public final Ec(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V
    .locals 2
    .param p1    # Landroidx/compose/foundation/text/contextmenu/modifier/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->s:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->e(Landroidx/compose/foundation/text/contextmenu/modifier/s;)V

    .line 7
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->s:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 9
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->e(Landroidx/compose/foundation/text/contextmenu/modifier/s;)V

    .line 12
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->s:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    sget-object v0, Landroidx/compose/foundation/text/contextmenu/modifier/t;->Attached:Landroidx/compose/foundation/text/contextmenu/modifier/t;

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v0, Landroidx/compose/foundation/text/contextmenu/modifier/t;->Detached:Landroidx/compose/foundation/text/contextmenu/modifier/t;

    .line 25
    :goto_0
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->f(Landroidx/compose/foundation/text/contextmenu/modifier/t;)V

    .line 28
    return-void
.end method

.method public H5(Landroidx/compose/ui/layout/j0;)J
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/contextmenu/modifier/s;->Oa(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lo0/j;->E()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public Oa(Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->y:Lo0/j;

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->v:Lkotlin/jvm/functions/Function1;

    .line 12
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lo0/j;

    .line 18
    if-nez p1, :cond_1

    .line 20
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->y:Lo0/j;

    .line 22
    return-object p1

    .line 23
    :cond_1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->y:Lo0/j;

    .line 25
    return-object p1
.end method

.method public Pb()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->s:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 3
    sget-object v1, Landroidx/compose/foundation/text/contextmenu/modifier/t;->Attached:Landroidx/compose/foundation/text/contextmenu/modifier/t;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->f(Landroidx/compose/foundation/text/contextmenu/modifier/t;)V

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->s:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 10
    invoke-virtual {v0, p0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->e(Landroidx/compose/foundation/text/contextmenu/modifier/s;)V

    .line 13
    return-void
.end method

.method public Qb()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->s:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 3
    sget-object v1, Landroidx/compose/foundation/text/contextmenu/modifier/t;->Detached:Landroidx/compose/foundation/text/contextmenu/modifier/t;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->f(Landroidx/compose/foundation/text/contextmenu/modifier/t;)V

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->s:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->e(Landroidx/compose/foundation/text/contextmenu/modifier/s;)V

    .line 14
    return-void
.end method

.method public o()La0/d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/contextmenu/modifier/s;->uc()La0/d;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final tc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/layout/j0;",
            "Lo0/j;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->v:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final vc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->u:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final wc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->t:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final xc()Landroidx/compose/foundation/text/contextmenu/modifier/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->s:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 3
    return-object v0
.end method

.method public final yc()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->w:Lkotlinx/coroutines/m2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v0, v2, v1, v2}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 11
    iput-object v2, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->w:Lkotlinx/coroutines/m2;

    .line 13
    return-void
.end method

.method public final zc(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/j0;",
            "Lo0/j;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s;->v:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

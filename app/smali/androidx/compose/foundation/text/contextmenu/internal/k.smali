.class public final Landroidx/compose/foundation/text/contextmenu/internal/k;
.super Ljava/lang/Object;
.source "AndroidTextContextMenuToolbarProvider.android.kt"

# interfaces
.implements Landroidx/compose/foundation/text/contextmenu/provider/l;


# annotations
.annotation build Landroidx/annotation/m1;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/contextmenu/internal/k$a;,
        Landroidx/compose/foundation/text/contextmenu/internal/k$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n1#2:515\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001:\u0002!\'B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017JM\u0010\u001f\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0019*\u00020\u0018\"\u0008\u0008\u0001\u0010\u001a*\u00020\u00182\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u001c0\u00042\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0018\u0010!\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0004\u0008!\u0010\"J\r\u0010#\u001a\u00020\u001c\u00a2\u0006\u0004\u0008#\u0010$J\r\u0010%\u001a\u00020\u001c\u00a2\u0006\u0004\u0008%\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010&R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u001a\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010(R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u0010(R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010=\u00a8\u0006A"
    }
    d2 = {
        "Landroidx/compose/foundation/text/contextmenu/internal/k;",
        "Landroidx/compose/foundation/text/contextmenu/provider/l;",
        "Landroid/view/View;",
        "view",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/text/contextmenu/internal/v0;",
        "callbackInjector",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/layout/j0;",
        "coordinatesProvider",
        "<init>",
        "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/foundation/text/contextmenu/internal/k$b;",
        "session",
        "Landroidx/compose/foundation/text/contextmenu/provider/k;",
        "dataProvider",
        "t",
        "(Landroidx/compose/foundation/text/contextmenu/internal/k$b;Landroidx/compose/foundation/text/contextmenu/provider/k;)Landroidx/compose/foundation/text/contextmenu/internal/v0;",
        "La0/d;",
        "z",
        "(Landroidx/compose/foundation/text/contextmenu/provider/k;)La0/d;",
        "Lo0/j;",
        "x",
        "(Landroidx/compose/foundation/text/contextmenu/provider/k;)Lo0/j;",
        "",
        "T",
        "S",
        "scope",
        "",
        "onValueChanged",
        "block",
        "B",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "a",
        "(Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "H",
        "()V",
        "w",
        "Landroid/view/View;",
        "b",
        "Lkotlin/jvm/functions/Function1;",
        "c",
        "Lkotlin/jvm/functions/Function0;",
        "Landroidx/compose/foundation/a5;",
        "d",
        "Landroidx/compose/foundation/a5;",
        "mutatorMutex",
        "Landroidx/compose/runtime/snapshots/q0;",
        "e",
        "Landroidx/compose/runtime/snapshots/q0;",
        "snapshotStateObserver",
        "f",
        "onDataChange",
        "g",
        "onPositionChange",
        "Landroid/view/ActionMode;",
        "h",
        "Landroid/view/ActionMode;",
        "actionMode",
        "Ljava/lang/Runnable;",
        "i",
        "Ljava/lang/Runnable;",
        "startActionModeRunnable",
        "j",
        "finishActionModeRunnable",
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
        "SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n1#2:515\n*E\n"
    }
.end annotation


# static fields
.field public static final k:I = 0x8


# instance fields
.field private final a:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/foundation/text/contextmenu/internal/v0;",
            "Landroidx/compose/foundation/text/contextmenu/internal/v0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/layout/j0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/foundation/a5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/snapshots/q0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Landroid/view/ActionMode;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Ljava/lang/Runnable;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Ljava/lang/Runnable;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/contextmenu/internal/v0;",
            "+",
            "Landroidx/compose/foundation/text/contextmenu/internal/v0;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->a:Landroid/view/View;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    new-instance p1, Landroidx/compose/foundation/a5;

    .line 12
    invoke-direct {p1}, Landroidx/compose/foundation/a5;-><init>()V

    .line 15
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->d:Landroidx/compose/foundation/a5;

    .line 17
    new-instance p1, Landroidx/compose/runtime/snapshots/q0;

    .line 19
    new-instance p2, Landroidx/compose/foundation/text/contextmenu/internal/e;

    .line 21
    invoke-direct {p2, p0}, Landroidx/compose/foundation/text/contextmenu/internal/e;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;)V

    .line 24
    invoke-direct {p1, p2}, Landroidx/compose/runtime/snapshots/q0;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 27
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->e:Landroidx/compose/runtime/snapshots/q0;

    .line 29
    new-instance p1, Landroidx/compose/foundation/text/contextmenu/internal/f;

    .line 31
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/contextmenu/internal/f;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;)V

    .line 34
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->f:Lkotlin/jvm/functions/Function1;

    .line 36
    new-instance p1, Landroidx/compose/foundation/text/contextmenu/internal/g;

    .line 38
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/contextmenu/internal/g;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;)V

    .line 41
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->g:Lkotlin/jvm/functions/Function1;

    .line 43
    return-void
.end method

.method private static final A(Landroidx/compose/foundation/text/contextmenu/provider/k;)La0/d;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/contextmenu/provider/k;->o()La0/d;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final B(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(TS;",
            "Lkotlin/jvm/functions/Function1<",
            "-TS;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->e:Landroidx/compose/runtime/snapshots/q0;

    .line 8
    new-instance v2, Landroidx/compose/foundation/text/contextmenu/internal/d;

    .line 10
    invoke-direct {v2, v0, p3}, Landroidx/compose/foundation/text/contextmenu/internal/d;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function0;)V

    .line 13
    invoke-virtual {v1, p1, p2, v2}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 16
    iget-object p1, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 18
    if-eqz p1, :cond_0

    .line 20
    return-object p1

    .line 21
    :cond_0
    const-string p1, "result"

    .line 23
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 26
    const/4 p1, 0x0

    .line 27
    throw p1
.end method

.method private static final C(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    return-object p0
.end method

.method private static final D(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->h:Landroid/view/ActionMode;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroid/view/ActionMode;->invalidate()V

    .line 8
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method

.method private static final E(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->h:Landroid/view/ActionMode;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/text/contextmenu/internal/m1;->a:Landroidx/compose/foundation/text/contextmenu/internal/m1;

    .line 7
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/contextmenu/internal/m1;->a(Landroid/view/ActionMode;)V

    .line 10
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final F(Landroidx/compose/foundation/text/contextmenu/internal/k;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->a:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 18
    move-result-object v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 21
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget-object p0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->a:Landroid/view/View;

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 30
    move-result-object p0

    .line 31
    if-eqz p0, :cond_2

    .line 33
    new-instance v0, Landroidx/compose/foundation/text/contextmenu/internal/i;

    .line 35
    invoke-direct {v0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/i;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 38
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 41
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    return-object p0
.end method

.method private static final G(Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    return-void
.end method

.method public static synthetic b(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->C(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->y(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->D(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Object;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->x(Landroidx/compose/foundation/text/contextmenu/provider/k;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;)La0/d;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->z(Landroidx/compose/foundation/text/contextmenu/provider/k;)La0/d;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->E(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Object;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static h(Landroidx/compose/foundation/text/contextmenu/provider/k;)La0/d;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/contextmenu/provider/k;->o()La0/d;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/foundation/text/contextmenu/internal/k;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->F(Landroidx/compose/foundation/text/contextmenu/internal/k;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static j(Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    return-void
.end method

.method public static final synthetic k(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/internal/k$b;Landroidx/compose/foundation/text/contextmenu/provider/k;)Landroidx/compose/foundation/text/contextmenu/internal/v0;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/contextmenu/internal/k;->t(Landroidx/compose/foundation/text/contextmenu/internal/k$b;Landroidx/compose/foundation/text/contextmenu/provider/k;)Landroidx/compose/foundation/text/contextmenu/internal/v0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic l(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/ActionMode;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->h:Landroid/view/ActionMode;

    .line 3
    return-object p0
.end method

.method public static final synthetic m(Landroidx/compose/foundation/text/contextmenu/internal/k;)Ljava/lang/Runnable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->j:Ljava/lang/Runnable;

    .line 3
    return-object p0
.end method

.method public static final synthetic n(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroidx/compose/runtime/snapshots/q0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->e:Landroidx/compose/runtime/snapshots/q0;

    .line 3
    return-object p0
.end method

.method public static final synthetic o(Landroidx/compose/foundation/text/contextmenu/internal/k;)Ljava/lang/Runnable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->i:Ljava/lang/Runnable;

    .line 3
    return-object p0
.end method

.method public static final synthetic p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->a:Landroid/view/View;

    .line 3
    return-object p0
.end method

.method public static final synthetic q(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroid/view/ActionMode;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->h:Landroid/view/ActionMode;

    .line 3
    return-void
.end method

.method public static final synthetic r(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->j:Ljava/lang/Runnable;

    .line 3
    return-void
.end method

.method public static final synthetic s(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->i:Ljava/lang/Runnable;

    .line 3
    return-void
.end method

.method private final t(Landroidx/compose/foundation/text/contextmenu/internal/k$b;Landroidx/compose/foundation/text/contextmenu/provider/k;)Landroidx/compose/foundation/text/contextmenu/internal/v0;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/contextmenu/internal/k$a;

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/contextmenu/internal/b;

    .line 5
    invoke-direct {v1, p0, p2}, Landroidx/compose/foundation/text/contextmenu/internal/b;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;)V

    .line 8
    new-instance v2, Landroidx/compose/foundation/text/contextmenu/internal/c;

    .line 10
    invoke-direct {v2, p0, p2}, Landroidx/compose/foundation/text/contextmenu/internal/c;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;)V

    .line 13
    iget-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->a:Landroid/view/View;

    .line 15
    invoke-direct {v0, p1, v1, v2, p2}, Landroidx/compose/foundation/text/contextmenu/internal/k$a;-><init>(La0/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroid/view/View;)V

    .line 18
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->b:Lkotlin/jvm/functions/Function1;

    .line 20
    if-eqz p1, :cond_1

    .line 22
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Landroidx/compose/foundation/text/contextmenu/internal/v0;

    .line 28
    if-nez p1, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-object p1

    .line 32
    :cond_1
    :goto_0
    return-object v0
.end method

.method private static final u(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;)La0/d;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->z(Landroidx/compose/foundation/text/contextmenu/provider/k;)La0/d;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final v(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->x(Landroidx/compose/foundation/text/contextmenu/provider/k;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final x(Landroidx/compose/foundation/text/contextmenu/provider/k;)Lo0/j;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->g:Lkotlin/jvm/functions/Function1;

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/contextmenu/internal/h;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/h;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;)V

    .line 8
    const-string p1, "positioner"

    .line 10
    invoke-direct {p0, p1, v0, v1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->B(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lo0/j;

    .line 16
    return-object p1
.end method

.method private static final y(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;)Lo0/j;
    .locals 2

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    move-object v0, p0

    .line 8
    check-cast v0, Landroidx/compose/ui/layout/j0;

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    :goto_0
    check-cast p0, Landroidx/compose/ui/layout/j0;

    .line 20
    if-nez p0, :cond_1

    .line 22
    sget-object p0, Lo0/j;->e:Lo0/j$a;

    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_1
    invoke-interface {p1, p0}, Landroidx/compose/foundation/text/contextmenu/provider/k;->Oa(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 35
    move-result-object p1

    .line 36
    invoke-static {p0}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 39
    move-result-wide v0

    .line 40
    invoke-virtual {p1, v0, v1}, Lo0/j;->T(J)Lo0/j;

    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method private final z(Landroidx/compose/foundation/text/contextmenu/provider/k;)La0/d;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->f:Lkotlin/jvm/functions/Function1;

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/contextmenu/internal/a;

    .line 5
    invoke-direct {v1, p1}, Landroidx/compose/foundation/text/contextmenu/internal/a;-><init>(Landroidx/compose/foundation/text/contextmenu/provider/k;)V

    .line 8
    const-string p1, "dataBuilder"

    .line 10
    invoke-direct {p0, p1, v0, v1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->B(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, La0/d;

    .line 16
    return-object p1
.end method


# virtual methods
.method public final H()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->e:Landroidx/compose/runtime/snapshots/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/q0;->t()V

    .line 6
    return-void
.end method

.method public a(Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p1    # Landroidx/compose/foundation/text/contextmenu/provider/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/contextmenu/provider/k;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->d:Landroidx/compose/foundation/a5;

    .line 3
    new-instance v2, Landroidx/compose/foundation/text/contextmenu/internal/k$c;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v2, p0, p1, v1}, Landroidx/compose/foundation/text/contextmenu/internal/k$c;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)V

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v3, p2

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/a5;->e(Landroidx/compose/foundation/a5;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 18
    if-ne p1, p2, :cond_0

    .line 20
    return-object p1

    .line 21
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p1
.end method

.method public final w()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->e:Landroidx/compose/runtime/snapshots/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/q0;->u()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->e:Landroidx/compose/runtime/snapshots/q0;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/q0;->f()V

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->h:Landroid/view/ActionMode;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {v0}, Landroid/view/ActionMode;->finish()V

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k;->h:Landroid/view/ActionMode;

    .line 21
    return-void
.end method

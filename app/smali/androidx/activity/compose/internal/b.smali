.class public final Landroidx/activity/compose/internal/b;
.super Ljava/lang/Object;
.source "BackHandlerDispatcherCompat.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\r\u0010\u000cR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/activity/compose/internal/b;",
        "",
        "Landroidx/navigationevent/c;",
        "navigationEventDispatcher",
        "Landroidx/activity/j1;",
        "onBackPressedDispatcher",
        "<init>",
        "(Landroidx/navigationevent/c;Landroidx/activity/j1;)V",
        "Landroidx/activity/compose/internal/a;",
        "handler",
        "",
        "a",
        "(Landroidx/activity/compose/internal/a;)V",
        "b",
        "Landroidx/navigationevent/c;",
        "Landroidx/activity/j1;",
        "activity-compose"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Landroidx/navigationevent/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final b:Landroidx/activity/j1;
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

.method public constructor <init>(Landroidx/navigationevent/c;Landroidx/activity/j1;)V
    .locals 0
    .param p1    # Landroidx/navigationevent/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/activity/j1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/compose/internal/b;->a:Landroidx/navigationevent/c;

    .line 6
    iput-object p2, p0, Landroidx/activity/compose/internal/b;->b:Landroidx/activity/j1;

    .line 8
    if-nez p1, :cond_0

    .line 10
    move-object p1, p2

    .line 11
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    return-void

    .line 14
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 16
    const-string p2, "At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null."

    .line 18
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p1
.end method


# virtual methods
.method public final a(Landroidx/activity/compose/internal/a;)V
    .locals 4
    .param p1    # Landroidx/activity/compose/internal/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/b;->a:Landroidx/navigationevent/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1}, Landroidx/activity/compose/internal/a;->b()Landroidx/navigationevent/e;

    .line 8
    move-result-object p1

    .line 9
    const/4 v1, 0x2

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-static {v0, p1, v3, v1, v2}, Landroidx/navigationevent/c;->c(Landroidx/navigationevent/c;Landroidx/navigationevent/e;IILjava/lang/Object;)V

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/activity/compose/internal/b;->b:Landroidx/activity/j1;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {p1}, Landroidx/activity/compose/internal/a;->c()Landroidx/activity/f1;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Landroidx/activity/j1;->e(Landroidx/activity/f1;)V

    .line 27
    return-void

    .line 28
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    const-string v0, "Unreachable"

    .line 32
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    throw p1
.end method

.method public final b(Landroidx/activity/compose/internal/a;)V
    .locals 1
    .param p1    # Landroidx/activity/compose/internal/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/b;->a:Landroidx/navigationevent/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1}, Landroidx/activity/compose/internal/a;->b()Landroidx/navigationevent/e;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroidx/navigationevent/e;->x()V

    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/activity/compose/internal/b;->b:Landroidx/activity/j1;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    invoke-virtual {p1}, Landroidx/activity/compose/internal/a;->c()Landroidx/activity/f1;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Landroidx/activity/f1;->remove()V

    .line 24
    return-void

    .line 25
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    const-string v0, "Unreachable"

    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p1
.end method

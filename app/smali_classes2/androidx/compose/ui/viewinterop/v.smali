.class final Landroidx/compose/ui/viewinterop/v;
.super Landroidx/compose/ui/node/m;
.source "FocusGroupNode.android.kt"

# interfaces
.implements Landroidx/compose/ui/node/s1;
.implements Landroidx/compose/ui/node/h;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0005R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/compose/ui/viewinterop/v;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/ui/node/h;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/focus/v0;",
        "previousState",
        "currentState",
        "",
        "sc",
        "(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V",
        "Landroidx/compose/ui/layout/r2;",
        "tc",
        "()Landroidx/compose/ui/layout/r2;",
        "X7",
        "Landroidx/compose/ui/focus/z0;",
        "s",
        "Landroidx/compose/ui/focus/z0;",
        "focusTargetNode",
        "Landroidx/compose/ui/layout/r2$a;",
        "t",
        "Landroidx/compose/ui/layout/r2$a;",
        "pinnedHandle",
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
.field private final s:Landroidx/compose/ui/focus/z0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Landroidx/compose/ui/layout/r2$a;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/ui/focus/z0;

    .line 6
    new-instance v3, Landroidx/compose/ui/viewinterop/v$a;

    .line 8
    invoke-direct {v3, p0}, Landroidx/compose/ui/viewinterop/v$a;-><init>(Ljava/lang/Object;)V

    .line 11
    const/16 v5, 0x9

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/focus/z0;-><init>(IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 20
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 23
    iput-object v0, p0, Landroidx/compose/ui/viewinterop/v;->s:Landroidx/compose/ui/focus/z0;

    .line 25
    return-void
.end method

.method public static final synthetic rc(Landroidx/compose/ui/viewinterop/v;Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/viewinterop/v;->sc(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V

    .line 4
    return-void
.end method

.method private final sc(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p2}, Landroidx/compose/ui/focus/v0;->a()Z

    .line 11
    move-result p2

    .line 12
    invoke-interface {p1}, Landroidx/compose/ui/focus/v0;->a()Z

    .line 15
    move-result p1

    .line 16
    if-ne p2, p1, :cond_1

    .line 18
    :goto_0
    return-void

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    if-eqz p2, :cond_3

    .line 22
    invoke-direct {p0}, Landroidx/compose/ui/viewinterop/v;->tc()Landroidx/compose/ui/layout/r2;

    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_2

    .line 28
    invoke-interface {p2}, Landroidx/compose/ui/layout/r2;->a()Landroidx/compose/ui/layout/r2$a;

    .line 31
    move-result-object p1

    .line 32
    :cond_2
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/v;->t:Landroidx/compose/ui/layout/r2$a;

    .line 34
    return-void

    .line 35
    :cond_3
    iget-object p2, p0, Landroidx/compose/ui/viewinterop/v;->t:Landroidx/compose/ui/layout/r2$a;

    .line 37
    if-eqz p2, :cond_4

    .line 39
    invoke-interface {p2}, Landroidx/compose/ui/layout/r2$a;->release()V

    .line 42
    :cond_4
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/v;->t:Landroidx/compose/ui/layout/r2$a;

    .line 44
    return-void
.end method

.method private final tc()Landroidx/compose/ui/layout/r2;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/ui/viewinterop/v$b;

    .line 8
    invoke-direct {v1, v0, p0}, Landroidx/compose/ui/viewinterop/v$b;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/viewinterop/v;)V

    .line 11
    invoke-static {p0, v1}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 14
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 16
    check-cast v0, Landroidx/compose/ui/layout/r2;

    .line 18
    return-object v0
.end method


# virtual methods
.method public X7()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/viewinterop/v;->tc()Landroidx/compose/ui/layout/r2;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/viewinterop/v;->s:Landroidx/compose/ui/focus/z0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroidx/compose/ui/focus/w0;->a()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 17
    iget-object v1, p0, Landroidx/compose/ui/viewinterop/v;->t:Landroidx/compose/ui/layout/r2$a;

    .line 19
    if-eqz v1, :cond_0

    .line 21
    invoke-interface {v1}, Landroidx/compose/ui/layout/r2$a;->release()V

    .line 24
    :cond_0
    if-eqz v0, :cond_1

    .line 26
    invoke-interface {v0}, Landroidx/compose/ui/layout/r2;->a()Landroidx/compose/ui/layout/r2$a;

    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    :goto_0
    iput-object v0, p0, Landroidx/compose/ui/viewinterop/v;->t:Landroidx/compose/ui/layout/r2$a;

    .line 34
    :cond_2
    return-void
.end method

.class public final Landroidx/window/area/n$b;
.super Ljava/lang/Object;
.source "WindowAreaControllerImpl.kt"

# interfaces
.implements Landroidx/window/reflection/Consumer2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/area/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/window/reflection/Consumer2<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u000b\u0008\u0080\u0004\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0011R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/window/area/n$b;",
        "Landroidx/window/reflection/Consumer2;",
        "",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Landroidx/window/area/v;",
        "windowAreaPresentationSessionCallback",
        "Landroidx/window/extensions/area/WindowAreaComponent;",
        "windowAreaComponent",
        "<init>",
        "(Landroidx/window/area/n;Ljava/util/concurrent/Executor;Landroidx/window/area/v;Landroidx/window/extensions/area/WindowAreaComponent;)V",
        "value",
        "",
        "b",
        "(I)V",
        "a",
        "Ljava/util/concurrent/Executor;",
        "Landroidx/window/area/v;",
        "c",
        "Landroidx/window/extensions/area/WindowAreaComponent;",
        "d",
        "I",
        "lastReportedSessionStatus",
        "window_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/Executor;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/window/area/v;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/window/extensions/area/WindowAreaComponent;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:I

.field final synthetic e:Landroidx/window/area/n;


# direct methods
.method public constructor <init>(Landroidx/window/area/n;Ljava/util/concurrent/Executor;Landroidx/window/area/v;Landroidx/window/extensions/area/WindowAreaComponent;)V
    .locals 1
    .param p1    # Landroidx/window/area/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/window/area/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Landroidx/window/area/v;",
            "Landroidx/window/extensions/area/WindowAreaComponent;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "executor"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "windowAreaPresentationSessionCallback"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "windowAreaComponent"

    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    iput-object p1, p0, Landroidx/window/area/n$b;->e:Landroidx/window/area/n;

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    iput-object p2, p0, Landroidx/window/area/n$b;->a:Ljava/util/concurrent/Executor;

    .line 23
    iput-object p3, p0, Landroidx/window/area/n$b;->b:Landroidx/window/area/v;

    .line 25
    iput-object p4, p0, Landroidx/window/area/n$b;->c:Landroidx/window/extensions/area/WindowAreaComponent;

    .line 27
    return-void
.end method

.method public static synthetic a(IILandroidx/window/area/n$b;Landroidx/window/area/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/window/area/n$b;->c(IILandroidx/window/area/n$b;Landroidx/window/area/n;)V

    .line 4
    return-void
.end method

.method private static final c(IILandroidx/window/area/n$b;Landroidx/window/area/n;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_3

    .line 4
    const/4 p3, 0x2

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq p0, v1, :cond_1

    .line 8
    if-eq p0, p3, :cond_0

    .line 10
    invoke-static {}, Landroidx/window/area/n;->o()Ljava/lang/String;

    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p0, p2, Landroidx/window/area/n$b;->b:Landroidx/window/area/v;

    .line 16
    invoke-interface {p0, v1}, Landroidx/window/area/v;->b(Z)V

    .line 19
    return-void

    .line 20
    :cond_1
    if-ne p1, p3, :cond_2

    .line 22
    iget-object p0, p2, Landroidx/window/area/n$b;->b:Landroidx/window/area/v;

    .line 24
    invoke-interface {p0, v0}, Landroidx/window/area/v;->b(Z)V

    .line 27
    return-void

    .line 28
    :cond_2
    iget-object p0, p2, Landroidx/window/area/n$b;->b:Landroidx/window/area/v;

    .line 30
    new-instance p1, Landroidx/window/area/c;

    .line 32
    iget-object p2, p2, Landroidx/window/area/n$b;->c:Landroidx/window/extensions/area/WindowAreaComponent;

    .line 34
    invoke-interface {p2}, Landroidx/window/extensions/area/WindowAreaComponent;->getRearDisplayPresentation()Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;

    .line 37
    move-result-object p3

    .line 38
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 41
    sget-object v0, Landroidx/window/core/h;->a:Landroidx/window/core/h;

    .line 43
    invoke-virtual {v0}, Landroidx/window/core/h;->a()I

    .line 46
    move-result v0

    .line 47
    invoke-direct {p1, p2, p3, v0}, Landroidx/window/area/c;-><init>(Landroidx/window/extensions/area/WindowAreaComponent;Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;I)V

    .line 50
    invoke-interface {p0, p1}, Landroidx/window/area/v;->c(Landroidx/window/area/y;)V

    .line 53
    return-void

    .line 54
    :cond_3
    invoke-static {p3, v0}, Landroidx/window/area/n;->r(Landroidx/window/area/n;Z)V

    .line 57
    iget-object p0, p2, Landroidx/window/area/n$b;->b:Landroidx/window/area/v;

    .line 59
    const/4 p1, 0x0

    .line 60
    invoke-interface {p0, p1}, Landroidx/window/area/v;->a(Ljava/lang/Throwable;)V

    .line 63
    return-void
.end method


# virtual methods
.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/window/area/n$b;->b(I)V

    .line 10
    return-void
.end method

.method public b(I)V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/window/area/n$b;->d:I

    .line 3
    iput p1, p0, Landroidx/window/area/n$b;->d:I

    .line 5
    iget-object v1, p0, Landroidx/window/area/n$b;->a:Ljava/util/concurrent/Executor;

    .line 7
    iget-object v2, p0, Landroidx/window/area/n$b;->e:Landroidx/window/area/n;

    .line 9
    new-instance v3, Landroidx/window/area/o;

    .line 11
    invoke-direct {v3, p1, v0, p0, v2}, Landroidx/window/area/o;-><init>(IILandroidx/window/area/n$b;Landroidx/window/area/n;)V

    .line 14
    invoke-interface {v1, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 17
    return-void
.end method

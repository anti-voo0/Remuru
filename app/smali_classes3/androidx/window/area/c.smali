.class public final Landroidx/window/area/c;
.super Ljava/lang/Object;
.source "RearDisplayPresentationSessionPresenterImpl.kt"

# interfaces
.implements Landroidx/window/area/y;


# annotations
.annotation build Landroidx/window/core/f;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/window/area/c;",
        "Landroidx/window/area/y;",
        "Landroidx/window/extensions/area/WindowAreaComponent;",
        "windowAreaComponent",
        "Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;",
        "presentation",
        "",
        "vendorApiLevel",
        "<init>",
        "(Landroidx/window/extensions/area/WindowAreaComponent;Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;I)V",
        "Landroid/view/View;",
        "view",
        "",
        "a",
        "(Landroid/view/View;)V",
        "close",
        "()V",
        "Landroidx/window/extensions/area/WindowAreaComponent;",
        "b",
        "Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;",
        "Landroid/content/Context;",
        "c",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "context",
        "Landroid/view/Window;",
        "d",
        "Landroid/view/Window;",
        "getWindow",
        "()Landroid/view/Window;",
        "window",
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
.field private final a:Landroidx/window/extensions/area/WindowAreaComponent;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroid/view/Window;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/window/extensions/area/WindowAreaComponent;Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;I)V
    .locals 1
    .param p1    # Landroidx/window/extensions/area/WindowAreaComponent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "windowAreaComponent"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "presentation"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/window/area/c;->a:Landroidx/window/extensions/area/WindowAreaComponent;

    .line 16
    iput-object p2, p0, Landroidx/window/area/c;->b:Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;

    .line 18
    invoke-interface {p2}, Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;->getPresentationContext()Landroid/content/Context;

    .line 21
    move-result-object p1

    .line 22
    const-string v0, "getPresentationContext(...)"

    .line 24
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    iput-object p1, p0, Landroidx/window/area/c;->c:Landroid/content/Context;

    .line 29
    const/4 p1, 0x4

    .line 30
    if-lt p3, p1, :cond_0

    .line 32
    invoke-interface {p2}, Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;->getWindow()Landroid/view/Window;

    .line 35
    move-result-object p1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object p1, Lf4/a;->a:Lf4/a;

    .line 39
    invoke-virtual {p1, p2}, Lf4/a;->a(Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;)Landroid/view/Window;

    .line 42
    move-result-object p1

    .line 43
    :goto_0
    iput-object p1, p0, Landroidx/window/area/c;->d:Landroid/view/Window;

    .line 45
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "view"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/area/c;->b:Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;

    .line 8
    invoke-interface {v0, p1}, Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;->setPresentationView(Landroid/view/View;)V

    .line 11
    return-void
.end method

.method public close()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/c;->a:Landroidx/window/extensions/area/WindowAreaComponent;

    .line 3
    invoke-interface {v0}, Landroidx/window/extensions/area/WindowAreaComponent;->endRearDisplayPresentationSession()V

    .line 6
    return-void
.end method

.method public getContext()Landroid/content/Context;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/c;->c:Landroid/content/Context;

    .line 3
    return-object v0
.end method

.method public getWindow()Landroid/view/Window;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/c;->d:Landroid/view/Window;

    .line 3
    return-object v0
.end method

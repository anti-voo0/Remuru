.class public interface abstract Landroidx/compose/ui/node/i2;
.super Ljava/lang/Object;
.source "RootForTest.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/i2$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001:\u0001\u001fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0017\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000c2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00198&X\u00a7\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u001c\u0010\u0014\u001a\u0004\u0008\u001a\u0010\u001bR\u0014\u0010!\u001a\u00020\u001e8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008#\u0010$\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006&\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/node/i2;",
        "",
        "Landroidx/compose/ui/input/key/c;",
        "keyEvent",
        "",
        "L",
        "(Landroid/view/KeyEvent;)Z",
        "Ls0/c;",
        "indirectPointerEvent",
        "O",
        "(Ls0/c;)Z",
        "enable",
        "",
        "A0",
        "(Z)V",
        "",
        "intervalMillis",
        "K",
        "(J)V",
        "x",
        "()V",
        "Landroidx/compose/ui/node/i2$a;",
        "handler",
        "H0",
        "(Landroidx/compose/ui/node/i2$a;)V",
        "Landroidx/compose/ui/text/input/a1;",
        "h",
        "()Landroidx/compose/ui/text/input/a1;",
        "j0",
        "textInputService",
        "Landroidx/compose/ui/unit/e;",
        "a",
        "()Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/semantics/d0;",
        "b",
        "()Landroidx/compose/ui/semantics/d0;",
        "semanticsOwner",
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


# direct methods
.method public static synthetic j0()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Use PlatformTextInputModifierNode instead."
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public A0(Z)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public H0(Landroidx/compose/ui/node/i2$a;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/i2$a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public K(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract L(Landroid/view/KeyEvent;)Z
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public O(Ls0/c;)Z
    .locals 0
    .param p1    # Ls0/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/ui/r;
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public abstract a()Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract b()Landroidx/compose/ui/semantics/d0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract h()Landroidx/compose/ui/text/input/a1;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public x()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.class public interface abstract Landroidx/compose/ui/node/g;
.super Ljava/lang/Object;
.source "ComposeUiNode.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/g$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0008a\u0018\u0000 ,2\u00020\u0001:\u0001\u000fR\u001c\u0010\u0007\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0003\u0010\u0004\"\u0004\u0008\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\u00088&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\t\u0010\n\"\u0004\u0008\u000b\u0010\u000cR\u001c\u0010\u0013\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u00020\u00148&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eR\u001c\u0010%\u001a\u00020 8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R\u001c\u0010+\u001a\u00020&8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006-\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/node/g;",
        "",
        "Landroidx/compose/ui/layout/f1;",
        "s",
        "()Landroidx/compose/ui/layout/f1;",
        "k",
        "(Landroidx/compose/ui/layout/f1;)V",
        "measurePolicy",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "d",
        "(Landroidx/compose/ui/unit/x;)V",
        "layoutDirection",
        "Landroidx/compose/ui/unit/e;",
        "a",
        "()Landroidx/compose/ui/unit/e;",
        "f",
        "(Landroidx/compose/ui/unit/e;)V",
        "density",
        "Landroidx/compose/ui/g0;",
        "b",
        "()Landroidx/compose/ui/g0;",
        "l",
        "(Landroidx/compose/ui/g0;)V",
        "modifier",
        "Landroidx/compose/ui/platform/l5;",
        "c",
        "()Landroidx/compose/ui/platform/l5;",
        "p",
        "(Landroidx/compose/ui/platform/l5;)V",
        "viewConfiguration",
        "Landroidx/compose/runtime/z0;",
        "o",
        "()Landroidx/compose/runtime/z0;",
        "n",
        "(Landroidx/compose/runtime/z0;)V",
        "compositionLocalMap",
        "",
        "h",
        "()I",
        "g",
        "(I)V",
        "compositeKeyHash",
        "S",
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

.annotation build Lkotlin/PublishedApi;
.end annotation


# static fields
.field public static final S:Landroidx/compose/ui/node/g$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/g$a;->a:Landroidx/compose/ui/node/g$a;

    .line 3
    sput-object v0, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 5
    return-void
.end method


# virtual methods
.method public abstract a()Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract b()Landroidx/compose/ui/g0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract c()Landroidx/compose/ui/platform/l5;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract d(Landroidx/compose/ui/unit/x;)V
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract f(Landroidx/compose/ui/unit/e;)V
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract g(I)V
.end method

.method public abstract getLayoutDirection()Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract h()I
.end method

.method public abstract k(Landroidx/compose/ui/layout/f1;)V
    .param p1    # Landroidx/compose/ui/layout/f1;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract l(Landroidx/compose/ui/g0;)V
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract n(Landroidx/compose/runtime/z0;)V
    .param p1    # Landroidx/compose/runtime/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract o()Landroidx/compose/runtime/z0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract p(Landroidx/compose/ui/platform/l5;)V
    .param p1    # Landroidx/compose/ui/platform/l5;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract s()Landroidx/compose/ui/layout/f1;
    .annotation build Lqd/l;
    .end annotation
.end method

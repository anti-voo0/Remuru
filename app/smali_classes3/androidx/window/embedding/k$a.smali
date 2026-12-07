.class public final Landroidx/window/embedding/k$a;
.super Ljava/lang/Object;
.source "ActivityWindowInfoCallbackController.kt"


# annotations
.annotation build Landroidx/annotation/m1;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\r\u0008\u0081\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0012R\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0013\u0010\u0015R$\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0016\u0010\u0018\"\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/window/embedding/k$a;",
        "",
        "Landroid/app/Activity;",
        "activity",
        "Landroidx/core/util/e;",
        "Landroidx/window/embedding/m;",
        "callback",
        "<init>",
        "(Landroidx/window/embedding/k;Landroid/app/Activity;Landroidx/core/util/e;)V",
        "newInfo",
        "",
        "e",
        "(Landroidx/window/embedding/m;)Z",
        "Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;",
        "extensionsActivityWindowInfo",
        "",
        "a",
        "(Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;)V",
        "Landroid/app/Activity;",
        "b",
        "Landroidx/core/util/e;",
        "()Landroidx/core/util/e;",
        "c",
        "Landroidx/window/embedding/m;",
        "()Landroidx/window/embedding/m;",
        "d",
        "(Landroidx/window/embedding/m;)V",
        "lastReportedInfo",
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
.field private final a:Landroid/app/Activity;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/core/util/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/m;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/window/embedding/m;
    .annotation build Lqd/m;
    .end annotation
.end field

.field final synthetic d:Landroidx/window/embedding/k;


# direct methods
.method public constructor <init>(Landroidx/window/embedding/k;Landroid/app/Activity;Landroidx/core/util/e;)V
    .locals 1
    .param p1    # Landroidx/window/embedding/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/m;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "callback"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iput-object p1, p0, Landroidx/window/embedding/k$a;->d:Landroidx/window/embedding/k;

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p2, p0, Landroidx/window/embedding/k$a;->a:Landroid/app/Activity;

    .line 18
    iput-object p3, p0, Landroidx/window/embedding/k$a;->b:Landroidx/core/util/e;

    .line 20
    return-void
.end method

.method private final e(Landroidx/window/embedding/m;)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/k$a;->c:Landroidx/window/embedding/m;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    invoke-virtual {v0}, Landroidx/window/embedding/m;->c()Z

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroidx/window/embedding/m;->c()Z

    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq v1, v2, :cond_0

    .line 16
    return v3

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroidx/window/embedding/m;->c()Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    const/4 p1, 0x0

    .line 24
    return p1

    .line 25
    :cond_1
    invoke-virtual {v0, p1}, Landroidx/window/embedding/m;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result p1

    .line 29
    xor-int/2addr p1, v3

    .line 30
    return p1

    .line 31
    :cond_2
    invoke-virtual {p1}, Landroidx/window/embedding/m;->c()Z

    .line 34
    move-result p1

    .line 35
    return p1
.end method


# virtual methods
.method public final a(Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;)V
    .locals 2
    .param p1    # Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "extensionsActivityWindowInfo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;->getActivity()Landroid/app/Activity;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "getActivity(...)"

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    iget-object v1, p0, Landroidx/window/embedding/k$a;->a:Landroid/app/Activity;

    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/window/embedding/k$a;->d:Landroidx/window/embedding/k;

    .line 26
    invoke-virtual {v0, p1}, Landroidx/window/embedding/k;->h(Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;)Landroidx/window/embedding/m;

    .line 29
    move-result-object p1

    .line 30
    invoke-direct {p0, p1}, Landroidx/window/embedding/k$a;->e(Landroidx/window/embedding/m;)Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 36
    iput-object p1, p0, Landroidx/window/embedding/k$a;->c:Landroidx/window/embedding/m;

    .line 38
    iget-object v0, p0, Landroidx/window/embedding/k$a;->b:Landroidx/core/util/e;

    .line 40
    invoke-interface {v0, p1}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 43
    :cond_1
    :goto_0
    return-void
.end method

.method public final b()Landroidx/core/util/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/m;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/k$a;->b:Landroidx/core/util/e;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/window/embedding/m;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/k$a;->c:Landroidx/window/embedding/m;

    .line 3
    return-object v0
.end method

.method public final d(Landroidx/window/embedding/m;)V
    .locals 0
    .param p1    # Landroidx/window/embedding/m;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/window/embedding/k$a;->c:Landroidx/window/embedding/m;

    .line 3
    return-void
.end method

.class final Landroidx/window/embedding/x$d;
.super Ljava/lang/Object;
.source "EmbeddingAdapter.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/window/embedding/x$d;",
        "",
        "<init>",
        "(Landroidx/window/embedding/x;)V",
        "Landroidx/window/extensions/embedding/SplitInfo;",
        "splitInfo",
        "Landroidx/window/embedding/f4;",
        "a",
        "(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;",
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
.field final synthetic a:Landroidx/window/embedding/x;


# direct methods
.method public constructor <init>(Landroidx/window/embedding/x;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/window/embedding/x$d;->a:Landroidx/window/embedding/x;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;
    .locals 6
    .param p1    # Landroidx/window/extensions/embedding/SplitInfo;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "splitInfo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/window/embedding/f4;

    .line 8
    iget-object v1, p0, Landroidx/window/embedding/x$d;->a:Landroidx/window/embedding/x;

    .line 10
    invoke-static {v1}, Landroidx/window/embedding/x;->k(Landroidx/window/embedding/x;)Landroidx/window/embedding/x$b;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitInfo;->getPrimaryActivityStack()Landroidx/window/extensions/embedding/ActivityStack;

    .line 17
    move-result-object v2

    .line 18
    const-string v3, "getPrimaryActivityStack(...)"

    .line 20
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    invoke-virtual {v1, v2}, Landroidx/window/embedding/x$b;->r(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;

    .line 26
    move-result-object v1

    .line 27
    iget-object v2, p0, Landroidx/window/embedding/x$d;->a:Landroidx/window/embedding/x;

    .line 29
    invoke-static {v2}, Landroidx/window/embedding/x;->k(Landroidx/window/embedding/x;)Landroidx/window/embedding/x$b;

    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitInfo;->getSecondaryActivityStack()Landroidx/window/extensions/embedding/ActivityStack;

    .line 36
    move-result-object v3

    .line 37
    const-string v4, "getSecondaryActivityStack(...)"

    .line 39
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    invoke-virtual {v2, v3}, Landroidx/window/embedding/x$b;->r(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;

    .line 45
    move-result-object v2

    .line 46
    iget-object v3, p0, Landroidx/window/embedding/x$d;->a:Landroidx/window/embedding/x;

    .line 48
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitInfo;->getSplitAttributes()Landroidx/window/extensions/embedding/SplitAttributes;

    .line 51
    move-result-object v4

    .line 52
    const-string v5, "getSplitAttributes(...)"

    .line 54
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    invoke-virtual {v3, v4}, Landroidx/window/embedding/x;->x(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/embedding/z3;

    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitInfo;->getToken()Landroid/os/IBinder;

    .line 64
    move-result-object p1

    .line 65
    const-string v4, "getToken(...)"

    .line 67
    invoke-static {p1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/window/embedding/f4;-><init>(Landroidx/window/embedding/h;Landroidx/window/embedding/h;Landroidx/window/embedding/z3;Landroid/os/IBinder;)V

    .line 73
    return-object v0
.end method

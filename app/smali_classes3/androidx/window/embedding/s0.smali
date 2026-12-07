.class public interface abstract Landroidx/window/embedding/s0;
.super Ljava/lang/Object;
.source "EmbeddingInterfaceCompat.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/s0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a2\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008`\u0018\u00002\u00020\u0001:\u0001>J\u001d\u0010\u0006\u001a\u00020\u00052\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\'\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\'\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J#\u0010\u001d\u001a\u00020\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\'\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\'\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\'\u00a2\u0006\u0004\u0008%\u0010&J\u001f\u0010)\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010(\u001a\u00020\'H\'\u00a2\u0006\u0004\u0008)\u0010*J\u001d\u0010,\u001a\u00020\u00052\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00020#0\u0002H\'\u00a2\u0006\u0004\u0008,\u0010\u0007J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020-H\'\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020\u0005H\'\u00a2\u0006\u0004\u00081\u0010 J\u001f\u00105\u001a\u00020\u00052\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u001bH\'\u00a2\u0006\u0004\u00085\u00106J#\u00109\u001a\u00020\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u0019H\'\u00a2\u0006\u0004\u00089\u0010\u001eJ\u000f\u0010:\u001a\u00020\u0005H\'\u00a2\u0006\u0004\u0008:\u0010 J\u001f\u0010>\u001a\u00020\u00052\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u000208H\'\u00a2\u0006\u0004\u0008>\u0010?J-\u0010E\u001a\u00020\u00052\u0006\u0010<\u001a\u00020;2\u0006\u0010A\u001a\u00020@2\u000c\u0010D\u001a\u0008\u0012\u0004\u0012\u00020C0BH\'\u00a2\u0006\u0004\u0008E\u0010FJ\u001d\u0010G\u001a\u00020\u00052\u000c\u0010D\u001a\u0008\u0012\u0004\u0012\u00020C0BH\'\u00a2\u0006\u0004\u0008G\u0010HJ%\u0010K\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000c2\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020I0BH\'\u00a2\u0006\u0004\u0008K\u0010LJ\u001d\u0010M\u001a\u00020\u00052\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020I0BH\'\u00a2\u0006\u0004\u0008M\u0010H\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006N\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/window/embedding/s0;",
        "",
        "",
        "Landroidx/window/embedding/t0;",
        "rules",
        "",
        "h",
        "(Ljava/util/Set;)V",
        "Landroidx/window/embedding/s0$a;",
        "embeddingCallback",
        "t",
        "(Landroidx/window/embedding/s0$a;)V",
        "Landroid/app/Activity;",
        "activity",
        "",
        "m",
        "(Landroid/app/Activity;)Z",
        "",
        "taskId",
        "Landroidx/window/embedding/i4;",
        "splitPinRule",
        "q",
        "(ILandroidx/window/embedding/i4;)Z",
        "c",
        "(I)V",
        "Lkotlin/Function1;",
        "Landroidx/window/embedding/b4;",
        "Landroidx/window/embedding/z3;",
        "calculator",
        "f",
        "(Lkotlin/jvm/functions/Function1;)V",
        "p",
        "()V",
        "Landroid/os/Bundle;",
        "options",
        "Landroidx/window/embedding/h;",
        "activityStack",
        "j",
        "(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;",
        "Landroidx/window/embedding/i1;",
        "overlayCreateParams",
        "n",
        "(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;",
        "activityStacks",
        "d",
        "Landroidx/window/embedding/r0;",
        "embeddingConfig",
        "l",
        "(Landroidx/window/embedding/r0;)V",
        "g",
        "Landroidx/window/embedding/f4;",
        "splitInfo",
        "splitAttributes",
        "i",
        "(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V",
        "Landroidx/window/embedding/z0;",
        "Landroidx/window/embedding/y0;",
        "b",
        "o",
        "",
        "overlayTag",
        "overlayAttributes",
        "a",
        "(Ljava/lang/String;Landroidx/window/embedding/y0;)V",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Landroidx/core/util/e;",
        "Landroidx/window/embedding/j1;",
        "overlayInfoCallback",
        "k",
        "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V",
        "e",
        "(Landroidx/core/util/e;)V",
        "Landroidx/window/embedding/m;",
        "callback",
        "s",
        "(Landroid/app/Activity;Landroidx/core/util/e;)V",
        "r",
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


# virtual methods
.method public abstract a(Ljava/lang/String;Landroidx/window/embedding/y0;)V
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation
.end method

.method public abstract b(Lkotlin/jvm/functions/Function1;)V
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/window/embedding/z0;",
            "Landroidx/window/embedding/y0;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract c(I)V
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation
.end method

.method public abstract d(Ljava/util/Set;)V
    .param p1    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Landroidx/window/embedding/h;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract e(Landroidx/core/util/e;)V
    .param p1    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/j1;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract f(Lkotlin/jvm/functions/Function1;)V
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x2
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/window/embedding/b4;",
            "Landroidx/window/embedding/z3;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract g()V
    .annotation build Landroidx/window/c;
        version = 0x3
    .end annotation
.end method

.method public abstract h(Ljava/util/Set;)V
    .param p1    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "+",
            "Landroidx/window/embedding/t0;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract i(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V
    .param p1    # Landroidx/window/embedding/f4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x3
    .end annotation
.end method

.method public abstract j(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract k(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/Executor;",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/j1;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract l(Landroidx/window/embedding/r0;)V
    .param p1    # Landroidx/window/embedding/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation
.end method

.method public abstract m(Landroid/app/Activity;)Z
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract n(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/i1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract o()V
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation
.end method

.method public abstract p()V
    .annotation build Landroidx/window/c;
        version = 0x2
    .end annotation
.end method

.method public abstract q(ILandroidx/window/embedding/i4;)Z
    .param p2    # Landroidx/window/embedding/i4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation
.end method

.method public abstract r(Landroidx/core/util/e;)V
    .param p1    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/m;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract s(Landroid/app/Activity;Landroidx/core/util/e;)V
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Landroidx/core/util/e<",
            "Landroidx/window/embedding/m;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract t(Landroidx/window/embedding/s0$a;)V
    .param p1    # Landroidx/window/embedding/s0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

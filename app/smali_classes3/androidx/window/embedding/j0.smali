.class public interface abstract Landroidx/window/embedding/j0;
.super Ljava/lang/Object;
.source "EmbeddingBackend.kt"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/j0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008g\u0018\u0000 L2\u00020\u0001:\u0001LJ\u001d\u0010\u0006\u001a\u00020\u00052\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H&\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\r\u0010\u000cJ3\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00140\u00130\u0012H&\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J#\u0010\u0019\u001a\u00020\u00052\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00140\u00130\u0012H&\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000eH&\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\'\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\'\u00a2\u0006\u0004\u0008$\u0010%J#\u0010*\u001a\u00020\u00052\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\'\u0012\u0004\u0012\u00020(0&H\'\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\'\u00a2\u0006\u0004\u0008,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010\u000f\u001a\u00020\u000eH&\u00a2\u0006\u0004\u0008/\u00100J\u001f\u00104\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020.H\'\u00a2\u0006\u0004\u00084\u00105J\u001f\u00108\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00107\u001a\u000206H\'\u00a2\u0006\u0004\u00088\u00109J\u001d\u0010;\u001a\u00020\u00052\u000c\u0010:\u001a\u0008\u0012\u0004\u0012\u00020.0\u0002H\'\u00a2\u0006\u0004\u0008;\u0010\u0007J\u0017\u0010>\u001a\u00020\u00052\u0006\u0010=\u001a\u00020<H\'\u00a2\u0006\u0004\u0008>\u0010?J\u000f\u0010@\u001a\u00020\u0005H\'\u00a2\u0006\u0004\u0008@\u0010-J\u001f\u0010C\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00142\u0006\u0010B\u001a\u00020(H\'\u00a2\u0006\u0004\u0008C\u0010DJ#\u0010G\u001a\u00020\u00052\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020F0&H\'\u00a2\u0006\u0004\u0008G\u0010+J\u000f\u0010H\u001a\u00020\u0005H\'\u00a2\u0006\u0004\u0008H\u0010-J\u001f\u0010L\u001a\u00020\u00052\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020FH\'\u00a2\u0006\u0004\u0008L\u0010MJ-\u0010P\u001a\u00020\u00052\u0006\u0010J\u001a\u00020I2\u0006\u0010\u0011\u001a\u00020\u00102\u000c\u0010O\u001a\u0008\u0012\u0004\u0012\u00020N0\u0012H\'\u00a2\u0006\u0004\u0008P\u0010QJ\u001d\u0010R\u001a\u00020\u00052\u000c\u0010O\u001a\u0008\u0012\u0004\u0012\u00020N0\u0012H\'\u00a2\u0006\u0004\u0008R\u0010\u001aJ%\u0010T\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020S0\u0012H\'\u00a2\u0006\u0004\u0008T\u0010UJ\u001d\u0010V\u001a\u00020\u00052\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020S0\u0012H\'\u00a2\u0006\u0004\u0008V\u0010\u001aR\u0014\u0010Z\u001a\u00020W8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008X\u0010Y\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006[\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/window/embedding/j0;",
        "",
        "",
        "Landroidx/window/embedding/t0;",
        "rules",
        "",
        "h",
        "(Ljava/util/Set;)V",
        "B",
        "()Ljava/util/Set;",
        "rule",
        "u",
        "(Landroidx/window/embedding/t0;)V",
        "w",
        "Landroid/app/Activity;",
        "activity",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Landroidx/core/util/e;",
        "",
        "Landroidx/window/embedding/f4;",
        "callback",
        "A",
        "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V",
        "consumer",
        "v",
        "(Landroidx/core/util/e;)V",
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
        "Landroidx/window/embedding/h;",
        "z",
        "(Landroid/app/Activity;)Landroidx/window/embedding/h;",
        "Landroid/os/Bundle;",
        "options",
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
        "Landroidx/window/embedding/j1;",
        "overlayInfoCallback",
        "k",
        "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V",
        "e",
        "Landroidx/window/embedding/m;",
        "s",
        "(Landroid/app/Activity;Landroidx/core/util/e;)V",
        "r",
        "Landroidx/window/embedding/c4$b;",
        "y",
        "()Landroidx/window/embedding/c4$b;",
        "splitSupportStatus",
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


# static fields
.field public static final a:Landroidx/window/embedding/j0$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/j0$a;->a:Landroidx/window/embedding/j0$a;

    .line 3
    sput-object v0, Landroidx/window/embedding/j0;->a:Landroidx/window/embedding/j0$a;

    .line 5
    return-void
.end method

.method public static reset()V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/j0;->a:Landroidx/window/embedding/j0$a;

    .line 3
    invoke-virtual {v0}, Landroidx/window/embedding/j0$a;->f()V

    .line 6
    return-void
.end method

.method public static t(Landroidx/window/embedding/k0;)V
    .locals 1
    .param p0    # Landroidx/window/embedding/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/j0;->a:Landroidx/window/embedding/j0$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/window/embedding/j0$a;->e(Landroidx/window/embedding/k0;)V

    .line 6
    return-void
.end method

.method public static x(Landroid/content/Context;)Landroidx/window/embedding/j0;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/j0;->a:Landroidx/window/embedding/j0$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/window/embedding/j0$a;->d(Landroid/content/Context;)Landroidx/window/embedding/j0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public abstract A(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V
    .param p1    # Landroid/app/Activity;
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
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/util/concurrent/Executor;",
            "Landroidx/core/util/e<",
            "Ljava/util/List<",
            "Landroidx/window/embedding/f4;",
            ">;>;)V"
        }
    .end annotation
.end method

.method public abstract B()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroidx/window/embedding/t0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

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
        version = 0x5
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

.method public abstract u(Landroidx/window/embedding/t0;)V
    .param p1    # Landroidx/window/embedding/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract v(Landroidx/core/util/e;)V
    .param p1    # Landroidx/core/util/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/util/e<",
            "Ljava/util/List<",
            "Landroidx/window/embedding/f4;",
            ">;>;)V"
        }
    .end annotation
.end method

.method public abstract w(Landroidx/window/embedding/t0;)V
    .param p1    # Landroidx/window/embedding/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract y()Landroidx/window/embedding/c4$b;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract z(Landroid/app/Activity;)Landroidx/window/embedding/h;
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation
.end method

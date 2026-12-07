.class public abstract Landroidx/window/area/i;
.super Ljava/lang/Object;
.source "WindowAreaController.kt"


# annotations
.annotation build Landroidx/window/core/f;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/area/i$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\'\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\t\u0008\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J/\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u000fH&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R \u0010\u0018\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150\u00140\u00138&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/window/area/i;",
        "",
        "<init>",
        "()V",
        "Landroid/os/Binder;",
        "token",
        "Landroid/app/Activity;",
        "activity",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Landroidx/window/area/x;",
        "windowAreaSessionCallback",
        "",
        "j",
        "(Landroid/os/Binder;Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/window/area/x;)V",
        "Landroidx/window/area/v;",
        "windowAreaPresentationSessionCallback",
        "h",
        "(Landroid/os/Binder;Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/window/area/v;)V",
        "Lkotlinx/coroutines/flow/i;",
        "",
        "Landroidx/window/area/u;",
        "f",
        "()Lkotlinx/coroutines/flow/i;",
        "windowAreaInfos",
        "a",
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
.field public static final a:Landroidx/window/area/i$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private static c:Landroidx/window/area/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Lkotlin/Lazy;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Lazy<",
            "Landroidx/window/area/i;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/area/i$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/area/i;->a:Landroidx/window/area/i$a;

    .line 8
    const-class v0, Landroidx/window/area/i;

    .line 10
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lkotlin/jvm/internal/ClassReference;

    .line 16
    invoke-virtual {v0}, Lkotlin/jvm/internal/ClassReference;->V()Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Landroidx/window/area/i;->b:Ljava/lang/String;

    .line 22
    sget-object v0, Landroidx/window/area/a;->a:Landroidx/window/area/a;

    .line 24
    sput-object v0, Landroidx/window/area/i;->c:Landroidx/window/area/j;

    .line 26
    new-instance v0, Landroidx/window/area/h;

    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 31
    invoke-static {v0}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Landroidx/window/area/i;->d:Lkotlin/Lazy;

    .line 37
    return-void
.end method

.method public constructor <init>()V
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a()Landroidx/window/area/i;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/area/i;->k()Landroidx/window/area/i;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic b()Landroidx/window/area/j;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/area/i;->c:Landroidx/window/area/j;

    .line 3
    return-object v0
.end method

.method public static final synthetic c()Lkotlin/Lazy;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/area/i;->d:Lkotlin/Lazy;

    .line 3
    return-object v0
.end method

.method public static final synthetic d(Landroidx/window/area/j;)V
    .locals 0

    .prologue
    .line 1
    sput-object p0, Landroidx/window/area/i;->c:Landroidx/window/area/j;

    .line 3
    return-void
.end method

.method public static final e()Landroidx/window/area/i;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "getOrCreate"
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/area/i;->a:Landroidx/window/area/i$a;

    .line 3
    invoke-virtual {v0}, Landroidx/window/area/i$a;->a()Landroidx/window/area/i;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static final g(Landroidx/window/area/j;)V
    .locals 1
    .param p0    # Landroidx/window/area/j;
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
    sget-object v0, Landroidx/window/area/i;->a:Landroidx/window/area/i$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/window/area/i$a;->c(Landroidx/window/area/j;)V

    .line 6
    return-void
.end method

.method public static final i()V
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
    sget-object v0, Landroidx/window/area/i;->a:Landroidx/window/area/i$a;

    .line 3
    invoke-virtual {v0}, Landroidx/window/area/i$a;->d()V

    .line 6
    return-void
.end method

.method private static final k()Landroidx/window/area/i;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Landroidx/window/area/i;->a:Landroidx/window/area/i$a;

    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    new-instance v2, Landroidx/window/area/f;

    .line 16
    invoke-direct {v2, v1}, Landroidx/window/area/f;-><init>(Ljava/lang/ClassLoader;)V

    .line 19
    invoke-virtual {v2}, Landroidx/window/area/f;->d()Landroidx/window/extensions/area/WindowAreaComponent;

    .line 22
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    sget-object v1, Landroidx/window/core/d;->a:Landroidx/window/core/d;

    .line 26
    invoke-virtual {v1}, Landroidx/window/core/d;->a()Landroidx/window/core/o;

    .line 29
    sget-object v1, Landroidx/window/core/o;->LOG:Landroidx/window/core/o;

    .line 31
    :cond_0
    :goto_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    const/16 v2, 0x1d

    .line 35
    if-le v1, v2, :cond_1

    .line 37
    if-eqz v0, :cond_1

    .line 39
    sget-object v1, Landroidx/window/core/h;->a:Landroidx/window/core/h;

    .line 41
    invoke-virtual {v1}, Landroidx/window/core/h;->a()I

    .line 44
    move-result v1

    .line 45
    const/4 v2, 0x3

    .line 46
    if-lt v1, v2, :cond_1

    .line 48
    new-instance v1, Landroidx/window/area/n;

    .line 50
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 53
    invoke-direct {v1, v0}, Landroidx/window/area/n;-><init>(Landroidx/window/extensions/area/WindowAreaComponent;)V

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    new-instance v1, Landroidx/window/area/b;

    .line 59
    invoke-direct {v1}, Landroidx/window/area/i;-><init>()V

    .line 62
    :goto_1
    return-object v1
.end method


# virtual methods
.method public abstract f()Lkotlinx/coroutines/flow/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/i<",
            "Ljava/util/List<",
            "Landroidx/window/area/u;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract h(Landroid/os/Binder;Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/window/area/v;)V
    .param p1    # Landroid/os/Binder;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/window/area/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract j(Landroid/os/Binder;Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/window/area/x;)V
    .param p1    # Landroid/os/Binder;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/window/area/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

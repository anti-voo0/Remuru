.class public final Landroidx/window/area/f;
.super Ljava/lang/Object;
.source "SafeWindowAreaComponentProvider.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0006\u0012\u0002\u0008\u00030\u000f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0006\u0012\u0002\u0008\u00030\u000f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0011R\u0018\u0010\u0015\u001a\u0006\u0012\u0002\u0008\u00030\u000f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u0011R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/window/area/f;",
        "",
        "Ljava/lang/ClassLoader;",
        "loader",
        "<init>",
        "(Ljava/lang/ClassLoader;)V",
        "windowExtensions",
        "",
        "f",
        "(Ljava/lang/Object;)Z",
        "a",
        "Ljava/lang/ClassLoader;",
        "Landroidx/window/extensions/WindowExtensions;",
        "b",
        "Landroidx/window/extensions/WindowExtensions;",
        "Ljava/lang/Class;",
        "e",
        "()Ljava/lang/Class;",
        "windowAreaComponentClass",
        "c",
        "extensionWindowAreaStatusClass",
        "extensionWindowAreaPresentationClass",
        "Landroidx/window/extensions/area/WindowAreaComponent;",
        "d",
        "()Landroidx/window/extensions/area/WindowAreaComponent;",
        "windowAreaComponent",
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
.field private final a:Ljava/lang/ClassLoader;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/window/extensions/WindowExtensions;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/ClassLoader;)V
    .locals 1
    .param p1    # Ljava/lang/ClassLoader;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "loader"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/window/area/f;->a:Ljava/lang/ClassLoader;

    .line 11
    new-instance v0, Landroidx/window/f;

    .line 13
    invoke-direct {v0, p1}, Landroidx/window/f;-><init>(Ljava/lang/ClassLoader;)V

    .line 16
    invoke-virtual {v0}, Landroidx/window/f;->c()Landroidx/window/extensions/WindowExtensions;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Landroidx/window/area/f;->b:Landroidx/window/extensions/WindowExtensions;

    .line 22
    return-void
.end method

.method public static synthetic a(Ljava/lang/Object;Landroidx/window/area/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/area/f;->g(Ljava/lang/Object;Landroidx/window/area/f;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final b()Ljava/lang/Class;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/f;->a:Ljava/lang/ClassLoader;

    .line 3
    const-string v1, "androidx.window.extensions.area.ExtensionWindowAreaPresentation"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 8
    move-result-object v0

    .line 9
    const-string v1, "loadClass(...)"

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    return-object v0
.end method

.method private final c()Ljava/lang/Class;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/f;->a:Ljava/lang/ClassLoader;

    .line 3
    const-string v1, "androidx.window.extensions.area.ExtensionWindowAreaStatus"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 8
    move-result-object v0

    .line 9
    const-string v1, "loadClass(...)"

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    return-object v0
.end method

.method private final e()Ljava/lang/Class;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/f;->a:Ljava/lang/ClassLoader;

    .line 3
    const-string v1, "androidx.window.extensions.area.WindowAreaComponent"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 8
    move-result-object v0

    .line 9
    const-string v1, "loadClass(...)"

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    return-object v0
.end method

.method private final f(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/area/e;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/window/area/e;-><init>(Ljava/lang/Object;Landroidx/window/area/f;)V

    .line 6
    const-string p1, "WindowExtensions#getWindowAreaComponent is not valid"

    .line 8
    invoke-static {p1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method private static final g(Ljava/lang/Object;Landroidx/window/area/f;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "getWindowAreaComponent"

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Li4/b;->a:Li4/b;

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-direct {p1}, Landroidx/window/area/f;->e()Ljava/lang/Class;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, p0, p1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_0

    .line 33
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_0
    const/4 p0, 0x0

    .line 36
    return p0
.end method


# virtual methods
.method public final d()Landroidx/window/extensions/area/WindowAreaComponent;
    .locals 5
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Landroidx/window/area/f;->b:Landroidx/window/extensions/WindowExtensions;

    .line 4
    if-eqz v1, :cond_0

    .line 6
    invoke-direct {p0, v1}, Landroidx/window/area/f;->f(Ljava/lang/Object;)Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    const/16 v2, 0x1d

    .line 16
    if-lt v1, v2, :cond_0

    .line 18
    sget-object v1, Le4/a;->a:Le4/a;

    .line 20
    invoke-direct {p0}, Landroidx/window/area/f;->e()Ljava/lang/Class;

    .line 23
    move-result-object v2

    .line 24
    sget-object v3, Landroidx/window/core/h;->a:Landroidx/window/core/h;

    .line 26
    invoke-virtual {v3}, Landroidx/window/core/h;->a()I

    .line 29
    move-result v4

    .line 30
    invoke-virtual {v1, v2, v4}, Le4/a;->c(Ljava/lang/Class;I)Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 36
    invoke-direct {p0}, Landroidx/window/area/f;->c()Ljava/lang/Class;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v3}, Landroidx/window/core/h;->a()I

    .line 43
    move-result v4

    .line 44
    invoke-virtual {v1, v2, v4}, Le4/a;->b(Ljava/lang/Class;I)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_0

    .line 50
    invoke-direct {p0}, Landroidx/window/area/f;->b()Ljava/lang/Class;

    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v3}, Landroidx/window/core/h;->a()I

    .line 57
    move-result v3

    .line 58
    invoke-virtual {v1, v2, v3}, Le4/a;->a(Ljava/lang/Class;I)Z

    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_0

    .line 64
    iget-object v1, p0, Landroidx/window/area/f;->b:Landroidx/window/extensions/WindowExtensions;

    .line 66
    invoke-interface {v1}, Landroidx/window/extensions/WindowExtensions;->getWindowAreaComponent()Landroidx/window/extensions/area/WindowAreaComponent;

    .line 69
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    :catchall_0
    :cond_0
    return-object v0
.end method

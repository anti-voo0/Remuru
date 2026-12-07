.class public final Landroidx/window/layout/o$a;
.super Ljava/lang/Object;
.source "WindowInfoTracker.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/layout/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u0003R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R#\u0010\u001b\u001a\u0004\u0018\u00010\u00178@X\u0080\u0084\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0019\u0012\u0004\u0008\u0018\u0010\u0003\u001a\u0004\u0008\u0014\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/window/layout/o$a;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Landroidx/window/layout/o;",
        "e",
        "(Landroid/content/Context;)Landroidx/window/layout/o;",
        "Landroidx/window/layout/p;",
        "overridingDecorator",
        "",
        "f",
        "(Landroidx/window/layout/p;)V",
        "g",
        "",
        "b",
        "Z",
        "DEBUG",
        "",
        "c",
        "Ljava/lang/String;",
        "TAG",
        "Lh4/a;",
        "d",
        "Lkotlin/Lazy;",
        "()Lh4/a;",
        "extensionBackend",
        "Landroidx/window/layout/p;",
        "decorator",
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
.field static final synthetic a:Landroidx/window/layout/o$a;

.field private static final b:Z

.field private static final c:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private static final d:Lkotlin/Lazy;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Lazy<",
            "Lh4/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static e:Landroidx/window/layout/p;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/layout/o$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/layout/o$a;->a:Landroidx/window/layout/o$a;

    .line 8
    const-class v0, Landroidx/window/layout/o;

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
    sput-object v0, Landroidx/window/layout/o$a;->c:Ljava/lang/String;

    .line 22
    new-instance v0, Landroidx/window/layout/n;

    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    invoke-static {v0}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Landroidx/window/layout/o$a;->d:Lkotlin/Lazy;

    .line 33
    sget-object v0, Landroidx/window/layout/b;->a:Landroidx/window/layout/b;

    .line 35
    sput-object v0, Landroidx/window/layout/o$a;->e:Landroidx/window/layout/p;

    .line 37
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a()Lh4/a;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/layout/o$a;->b()Lh4/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final b()Lh4/a;
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-class v1, Landroidx/window/layout/o;

    .line 4
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    new-instance v2, Landroidx/window/layout/l;

    .line 12
    new-instance v3, Landroidx/window/core/e;

    .line 14
    invoke-direct {v3, v1}, Landroidx/window/core/e;-><init>(Ljava/lang/ClassLoader;)V

    .line 17
    invoke-direct {v2, v1, v3}, Landroidx/window/layout/l;-><init>(Ljava/lang/ClassLoader;Landroidx/window/core/e;)V

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v2, v0

    .line 22
    :goto_0
    if-eqz v2, :cond_1

    .line 24
    invoke-virtual {v2}, Landroidx/window/layout/l;->l()Landroidx/window/extensions/layout/WindowLayoutComponent;

    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_1

    .line 30
    sget-object v3, Landroidx/window/layout/adapter/extensions/a;->b:Landroidx/window/layout/adapter/extensions/a$a;

    .line 32
    new-instance v4, Landroidx/window/core/e;

    .line 34
    invoke-direct {v4, v1}, Landroidx/window/core/e;-><init>(Ljava/lang/ClassLoader;)V

    .line 37
    invoke-virtual {v3, v2, v4}, Landroidx/window/layout/adapter/extensions/a$a;->a(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)Lh4/a;

    .line 40
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    :catchall_0
    :cond_1
    return-object v0
.end method

.method public static synthetic d()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final c()Lh4/a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/layout/o$a;->d:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lh4/a;

    .line 9
    return-object v0
.end method

.method public final e(Landroid/content/Context;)Landroidx/window/layout/o;
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmName;
        name = "getOrCreate"
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/window/layout/o$a;->c()Lh4/a;

    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    sget-object v0, Landroidx/window/layout/adapter/sidecar/h;->c:Landroidx/window/layout/adapter/sidecar/h$a;

    .line 14
    invoke-virtual {v0, p1}, Landroidx/window/layout/adapter/sidecar/h$a;->a(Landroid/content/Context;)Landroidx/window/layout/adapter/sidecar/h;

    .line 17
    move-result-object v0

    .line 18
    :cond_0
    new-instance p1, Landroidx/window/layout/s;

    .line 20
    new-instance v1, Landroidx/window/layout/a0;

    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-direct {v1, v3, v2, v3}, Landroidx/window/layout/a0;-><init>(Landroidx/window/layout/util/l;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    sget-object v2, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 29
    invoke-virtual {v2}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 32
    move-result-object v2

    .line 33
    invoke-direct {p1, v1, v0, v2}, Landroidx/window/layout/s;-><init>(Landroidx/window/layout/z;Lh4/a;Landroidx/window/h;)V

    .line 36
    sget-object v0, Landroidx/window/layout/o$a;->e:Landroidx/window/layout/p;

    .line 38
    invoke-interface {v0, p1}, Landroidx/window/layout/p;->a(Landroidx/window/layout/o;)Landroidx/window/layout/o;

    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public final f(Landroidx/window/layout/p;)V
    .locals 1
    .param p1    # Landroidx/window/layout/p;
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
    const-string v0, "overridingDecorator"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sput-object p1, Landroidx/window/layout/o$a;->e:Landroidx/window/layout/p;

    .line 8
    return-void
.end method

.method public final g()V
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
    sget-object v0, Landroidx/window/layout/b;->a:Landroidx/window/layout/b;

    .line 3
    sput-object v0, Landroidx/window/layout/o$a;->e:Landroidx/window/layout/p;

    .line 5
    return-void
.end method

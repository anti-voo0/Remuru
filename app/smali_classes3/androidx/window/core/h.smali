.class public final Landroidx/window/core/h;
.super Ljava/lang/Object;
.source "ExtensionsUtil.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00088G\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/window/core/h;",
        "",
        "<init>",
        "()V",
        "",
        "b",
        "Ljava/lang/String;",
        "TAG",
        "",
        "a",
        "()I",
        "safeVendorApiLevel",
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
.field public static final a:Landroidx/window/core/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/core/h;

    .line 3
    invoke-direct {v0}, Landroidx/window/core/h;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/core/h;->a:Landroidx/window/core/h;

    .line 8
    const-class v0, Landroidx/window/core/h;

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
    sput-object v0, Landroidx/window/core/h;->b:Ljava/lang/String;

    .line 22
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


# virtual methods
.method public final a()I
    .locals 1
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-static {}, Landroidx/window/extensions/WindowExtensionsProvider;->getWindowExtensions()Landroidx/window/extensions/WindowExtensions;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/window/extensions/WindowExtensions;->getVendorApiLevel()I

    .line 8
    move-result v0
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return v0

    .line 10
    :catch_0
    sget-object v0, Landroidx/window/core/d;->a:Landroidx/window/core/d;

    .line 12
    invoke-virtual {v0}, Landroidx/window/core/d;->a()Landroidx/window/core/o;

    .line 15
    sget-object v0, Landroidx/window/core/o;->LOG:Landroidx/window/core/o;

    .line 17
    goto :goto_0

    .line 18
    :catch_1
    sget-object v0, Landroidx/window/core/d;->a:Landroidx/window/core/d;

    .line 20
    invoke-virtual {v0}, Landroidx/window/core/d;->a()Landroidx/window/core/o;

    .line 23
    sget-object v0, Landroidx/window/core/o;->LOG:Landroidx/window/core/o;

    .line 25
    goto :goto_0

    .line 26
    :catch_2
    sget-object v0, Landroidx/window/core/d;->a:Landroidx/window/core/d;

    .line 28
    invoke-virtual {v0}, Landroidx/window/core/d;->a()Landroidx/window/core/o;

    .line 31
    sget-object v0, Landroidx/window/core/o;->LOG:Landroidx/window/core/o;

    .line 33
    :goto_0
    const/4 v0, 0x0

    .line 34
    return v0
.end method

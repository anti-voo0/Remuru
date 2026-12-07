.class final Landroidx/window/embedding/v0$a;
.super Ljava/lang/Object;
.source "ExtensionEmbeddingBackend.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1f
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/v0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c3\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/window/embedding/v0$a;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Landroidx/window/embedding/c4$b;",
        "a",
        "(Landroid/content/Context;)Landroidx/window/embedding/c4$b;",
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
.field public static final a:Landroidx/window/embedding/v0$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/v0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/embedding/v0$a;->a:Landroidx/window/embedding/v0$a;

    .line 8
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
.method public final a(Landroid/content/Context;)Landroidx/window/embedding/c4$b;
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED"

    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0, v1, p1}, Landroid/content/pm/PackageManager;->getProperty(Ljava/lang/String;Ljava/lang/String;)Landroid/content/pm/PackageManager$Property;

    .line 19
    move-result-object p1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 23
    invoke-virtual {p1}, Landroid/content/pm/PackageManager$Property;->isBoolean()Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 29
    sget-object p1, Landroidx/window/core/d;->a:Landroidx/window/core/d;

    .line 31
    invoke-virtual {p1}, Landroidx/window/core/d;->a()Landroidx/window/core/o;

    .line 34
    sget-object p1, Landroidx/window/core/o;->LOG:Landroidx/window/core/o;

    .line 36
    sget-object p1, Landroidx/window/embedding/c4$b;->e:Landroidx/window/embedding/c4$b;

    .line 38
    return-object p1

    .line 39
    :cond_0
    invoke-virtual {p1}, Landroid/content/pm/PackageManager$Property;->getBoolean()Z

    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_1

    .line 45
    sget-object p1, Landroidx/window/embedding/c4$b;->c:Landroidx/window/embedding/c4$b;

    .line 47
    return-object p1

    .line 48
    :cond_1
    sget-object p1, Landroidx/window/embedding/c4$b;->d:Landroidx/window/embedding/c4$b;

    .line 50
    return-object p1

    .line 51
    :catch_0
    sget-object p1, Landroidx/window/core/d;->a:Landroidx/window/core/d;

    .line 53
    invoke-virtual {p1}, Landroidx/window/core/d;->a()Landroidx/window/core/o;

    .line 56
    sget-object p1, Landroidx/window/core/o;->LOG:Landroidx/window/core/o;

    .line 58
    sget-object p1, Landroidx/window/embedding/c4$b;->e:Landroidx/window/embedding/c4$b;

    .line 60
    return-object p1

    .line 61
    :catch_1
    sget-object p1, Landroidx/window/core/d;->a:Landroidx/window/core/d;

    .line 63
    invoke-virtual {p1}, Landroidx/window/core/d;->a()Landroidx/window/core/o;

    .line 66
    sget-object p1, Landroidx/window/core/o;->LOG:Landroidx/window/core/o;

    .line 68
    sget-object p1, Landroidx/window/embedding/c4$b;->e:Landroidx/window/embedding/c4$b;

    .line 70
    return-object p1
.end method

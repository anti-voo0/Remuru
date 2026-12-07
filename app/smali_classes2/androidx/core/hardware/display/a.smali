.class public final Landroidx/core/hardware/display/a;
.super Ljava/lang/Object;
.source "DisplayManagerCompat.java"


# static fields
.field static final b:Ljava/lang/String;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field static final c:I = 0x1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field public static final d:Ljava/lang/String;

.field public static final e:Ljava/lang/String;
    .annotation build Landroidx/core/hardware/display/b;
    .end annotation
.end field


# instance fields
.field private final a:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "android.hardware.display.category.ALL_INCLUDING_DISABLED"

    sput-object v0, Landroidx/core/hardware/display/a;->b:Ljava/lang/String;

    const-string v0, "android.hardware.display.category.PRESENTATION"

    sput-object v0, Landroidx/core/hardware/display/a;->d:Ljava/lang/String;

    const-string v0, "android.hardware.display.category.BUILT_IN_DISPLAYS"

    sput-object v0, Landroidx/core/hardware/display/a;->e:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/hardware/display/a;->a:Landroid/content/Context;

    .line 6
    return-void
.end method

.method private static a(Landroid/hardware/display/DisplayManager;)[Landroid/view/Display;
    .locals 6

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x20

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    const-string v0, "android.hardware.display.category.ALL_INCLUDING_DISABLED"

    .line 9
    invoke-virtual {p0, v0}, Landroid/hardware/display/DisplayManager;->getDisplays(Ljava/lang/String;)[Landroid/view/Display;

    .line 12
    move-result-object p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/hardware/display/DisplayManager;->getDisplays()[Landroid/view/Display;

    .line 17
    move-result-object p0

    .line 18
    :goto_0
    const/4 v0, 0x1

    .line 19
    invoke-static {v0, p0}, Landroidx/core/hardware/display/a;->g(I[Landroid/view/Display;)I

    .line 22
    move-result v1

    .line 23
    new-array v1, v1, [Landroid/view/Display;

    .line 25
    const/4 v2, 0x0

    .line 26
    move v3, v2

    .line 27
    :goto_1
    array-length v4, p0

    .line 28
    if-ge v2, v4, :cond_2

    .line 30
    aget-object v4, p0, v2

    .line 32
    invoke-static {v4}, Landroidx/core/hardware/display/a;->f(Landroid/view/Display;)I

    .line 35
    move-result v5

    .line 36
    if-ne v0, v5, :cond_1

    .line 38
    aput-object v4, v1, v3

    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 42
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    return-object v1
.end method

.method public static e(Landroid/content/Context;)Landroidx/core/hardware/display/a;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/core/hardware/display/a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/core/hardware/display/a;-><init>(Landroid/content/Context;)V

    .line 6
    return-object v0
.end method

.method static f(Landroid/view/Display;)I
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BanUncheckedReflection"
        }
    .end annotation

    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    const-class v0, Landroid/view/Display;

    .line 3
    const-string v1, "getType"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    check-cast p0, Ljava/lang/Integer;

    .line 19
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 22
    move-result p0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return p0

    .line 24
    :catch_0
    move-exception p0

    .line 25
    new-instance v0, Ljava/lang/RuntimeException;

    .line 27
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 30
    throw v0

    .line 31
    :catch_1
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method private static g(I[Landroid/view/Display;)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    if-ge v0, v2, :cond_1

    .line 6
    aget-object v2, p1, v0

    .line 8
    invoke-static {v2}, Landroidx/core/hardware/display/a;->f(Landroid/view/Display;)I

    .line 11
    move-result v2

    .line 12
    if-ne p0, v2, :cond_0

    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 16
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return v1
.end method


# virtual methods
.method public b(I)Landroid/view/Display;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/hardware/display/a;->a:Landroid/content/Context;

    .line 3
    const-string v1, "display"

    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/hardware/display/DisplayManager;

    .line 11
    invoke-virtual {v0, p1}, Landroid/hardware/display/DisplayManager;->getDisplay(I)Landroid/view/Display;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public c()[Landroid/view/Display;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/hardware/display/a;->a:Landroid/content/Context;

    .line 3
    const-string v1, "display"

    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/hardware/display/DisplayManager;

    .line 11
    invoke-virtual {v0}, Landroid/hardware/display/DisplayManager;->getDisplays()[Landroid/view/Display;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public d(Ljava/lang/String;)[Landroid/view/Display;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/hardware/display/a;->a:Landroid/content/Context;

    .line 3
    const-string v1, "display"

    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/hardware/display/DisplayManager;

    .line 11
    const-string v2, "android.hardware.display.category.BUILT_IN_DISPLAYS"

    .line 13
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 19
    invoke-static {v0}, Landroidx/core/hardware/display/a;->a(Landroid/hardware/display/DisplayManager;)[Landroid/view/Display;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/core/hardware/display/a;->a:Landroid/content/Context;

    .line 26
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/hardware/display/DisplayManager;

    .line 32
    invoke-virtual {v0, p1}, Landroid/hardware/display/DisplayManager;->getDisplays(Ljava/lang/String;)[Landroid/view/Display;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

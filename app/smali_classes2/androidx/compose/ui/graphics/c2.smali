.class public final Landroidx/compose/ui/graphics/c2;
.super Ljava/lang/Object;
.source "CanvasUtils.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\rR\u0016\u0010\u0013\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/c2;",
        "",
        "<init>",
        "()V",
        "Landroid/graphics/Canvas;",
        "canvas",
        "",
        "enable",
        "",
        "a",
        "(Landroid/graphics/Canvas;Z)V",
        "Ljava/lang/reflect/Method;",
        "b",
        "Ljava/lang/reflect/Method;",
        "reorderBarrierMethod",
        "c",
        "inorderBarrierMethod",
        "d",
        "Z",
        "orderMethodsFetched",
        "ui-graphics"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/ui/graphics/c2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static b:Ljava/lang/reflect/Method; = null
    .annotation build Lqd/m;
    .end annotation
.end field

.field private static c:Ljava/lang/reflect/Method; = null
    .annotation build Lqd/m;
    .end annotation
.end field

.field private static d:Z = false

.field public static final e:I = 0x8


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/c2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/graphics/c2;->a:Landroidx/compose/ui/graphics/c2;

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
.method public final a(Landroid/graphics/Canvas;Z)V
    .locals 10
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SoonBlockedPrivateApi"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/graphics/f2;->a:Landroidx/compose/ui/graphics/f2;

    .line 9
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/graphics/f2;->a(Landroid/graphics/Canvas;Z)V

    .line 12
    return-void

    .line 13
    :cond_0
    sget-boolean v1, Landroidx/compose/ui/graphics/c2;->d:Z

    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v1, :cond_4

    .line 18
    const/16 v1, 0x1c

    .line 20
    const-string v3, "insertInorderBarrier"

    .line 22
    const-string v4, "insertReorderBarrier"

    .line 24
    const/4 v5, 0x1

    .line 25
    const-class v6, Landroid/graphics/Canvas;

    .line 27
    if-ne v0, v1, :cond_1

    .line 29
    :try_start_0
    const-class v0, Ljava/lang/Class;

    .line 31
    const-string v1, "getDeclaredMethod"

    .line 33
    const-class v7, Ljava/lang/String;

    .line 35
    const/4 v8, 0x0

    .line 36
    new-array v9, v8, [Ljava/lang/Class;

    .line 38
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    move-result-object v9

    .line 42
    filled-new-array {v7, v9}, [Ljava/lang/Class;

    .line 45
    move-result-object v7

    .line 46
    invoke-virtual {v0, v1, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 49
    move-result-object v0

    .line 50
    new-array v1, v8, [Ljava/lang/Class;

    .line 52
    filled-new-array {v4, v1}, [Ljava/lang/Object;

    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v6, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Ljava/lang/reflect/Method;

    .line 62
    sput-object v1, Landroidx/compose/ui/graphics/c2;->b:Ljava/lang/reflect/Method;

    .line 64
    new-array v1, v8, [Ljava/lang/Class;

    .line 66
    filled-new-array {v3, v1}, [Ljava/lang/Object;

    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v6, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Ljava/lang/reflect/Method;

    .line 76
    sput-object v0, Landroidx/compose/ui/graphics/c2;->c:Ljava/lang/reflect/Method;

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-virtual {v6, v4, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 82
    move-result-object v0

    .line 83
    sput-object v0, Landroidx/compose/ui/graphics/c2;->b:Ljava/lang/reflect/Method;

    .line 85
    invoke-virtual {v6, v3, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Landroidx/compose/ui/graphics/c2;->c:Ljava/lang/reflect/Method;

    .line 91
    :goto_0
    sget-object v0, Landroidx/compose/ui/graphics/c2;->b:Ljava/lang/reflect/Method;

    .line 93
    if-eqz v0, :cond_2

    .line 95
    invoke-virtual {v0, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 98
    :cond_2
    sget-object v0, Landroidx/compose/ui/graphics/c2;->c:Ljava/lang/reflect/Method;

    .line 100
    if-eqz v0, :cond_3

    .line 102
    invoke-virtual {v0, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 105
    :catch_0
    :cond_3
    sput-boolean v5, Landroidx/compose/ui/graphics/c2;->d:Z

    .line 107
    :cond_4
    if-eqz p2, :cond_5

    .line 109
    :try_start_1
    sget-object v0, Landroidx/compose/ui/graphics/c2;->b:Ljava/lang/reflect/Method;

    .line 111
    if-eqz v0, :cond_5

    .line 113
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 116
    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    :cond_5
    if-nez p2, :cond_6

    .line 121
    sget-object p2, Landroidx/compose/ui/graphics/c2;->c:Ljava/lang/reflect/Method;

    .line 123
    if-eqz p2, :cond_6

    .line 125
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 128
    invoke-virtual {p2, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_1

    .line 131
    :catch_1
    :cond_6
    return-void
.end method

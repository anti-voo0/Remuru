.class public final Landroidx/window/layout/util/b$a;
.super Ljava/lang/Object;
.source "BoundsHelper.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/layout/util/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\u0008\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/window/layout/util/b$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/window/layout/util/b;",
        "a",
        "()Landroidx/window/layout/util/b;",
        "",
        "b",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "TAG",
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
.field static final synthetic a:Landroidx/window/layout/util/b$a;

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/layout/util/b$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/layout/util/b$a;->a:Landroidx/window/layout/util/b$a;

    .line 8
    const-class v0, Landroidx/window/layout/util/b;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Landroidx/window/layout/util/b$a;->b:Ljava/lang/String;

    .line 16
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
.method public final a()Landroidx/window/layout/util/b;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1e

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/window/layout/util/g;->b:Landroidx/window/layout/util/g;

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/16 v1, 0x1d

    .line 12
    if-lt v0, v1, :cond_1

    .line 14
    sget-object v0, Landroidx/window/layout/util/f;->b:Landroidx/window/layout/util/f;

    .line 16
    return-object v0

    .line 17
    :cond_1
    const/16 v1, 0x1c

    .line 19
    if-lt v0, v1, :cond_2

    .line 21
    sget-object v0, Landroidx/window/layout/util/e;->b:Landroidx/window/layout/util/e;

    .line 23
    return-object v0

    .line 24
    :cond_2
    sget-object v0, Landroidx/window/layout/util/d;->b:Landroidx/window/layout/util/d;

    .line 26
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/layout/util/b$a;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

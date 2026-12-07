.class public abstract Landroidx/window/embedding/e0;
.super Ljava/lang/Object;
.source "EmbeddingAnimationBackground.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/e0$a;,
        Landroidx/window/embedding/e0$b;,
        Landroidx/window/embedding/e0$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\u0008&\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/window/embedding/e0;",
        "",
        "<init>",
        "()V",
        "a",
        "c",
        "b",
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
.field public static final a:Landroidx/window/embedding/e0$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:Landroidx/window/embedding/e0;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/e0$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/embedding/e0;->a:Landroidx/window/embedding/e0$b;

    .line 8
    new-instance v0, Landroidx/window/embedding/e0$c;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Landroidx/window/embedding/e0;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    sput-object v0, Landroidx/window/embedding/e0;->b:Landroidx/window/embedding/e0;

    .line 16
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/e0;-><init>()V

    return-void
.end method

.method public static final a(I)Landroidx/window/embedding/e0$a;
    .locals 1
    .param p0    # I
        .annotation build Landroidx/annotation/g0;
            from = -0x1000000L
            to = -0x1L
        .end annotation

        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/e0;->a:Landroidx/window/embedding/e0$b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    new-instance v0, Landroidx/window/embedding/e0$a;

    .line 8
    invoke-direct {v0, p0}, Landroidx/window/embedding/e0$a;-><init>(I)V

    .line 11
    return-object v0
.end method

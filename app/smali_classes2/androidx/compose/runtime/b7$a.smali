.class final Landroidx/compose/runtime/b7$a;
.super Ljava/lang/Object;
.source "Recomposer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/b7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0082\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\"\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0083\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u0012\u0004\u0008\u0006\u0010\u0003\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/runtime/b7$a;",
        "",
        "<init>",
        "()V",
        "Lkotlinx/coroutines/flow/x0;",
        "Landroidx/compose/runtime/a7;",
        "b",
        "Lkotlinx/coroutines/flow/x0;",
        "DefaultErrorStateFlow",
        "runtime"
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
.field static final synthetic a:Landroidx/compose/runtime/b7$a;

.field private static final b:Lkotlinx/coroutines/flow/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/x0<",
            "Landroidx/compose/runtime/a7;",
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
    new-instance v0, Landroidx/compose/runtime/b7$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/b7$a;->a:Landroidx/compose/runtime/b7$a;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0}, Lkotlinx/coroutines/flow/z0;->a(Ljava/lang/Object;)Lkotlinx/coroutines/flow/i0;

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Landroidx/compose/runtime/b7$a;->b:Lkotlinx/coroutines/flow/x0;

    .line 15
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

.method public static final synthetic a()Lkotlinx/coroutines/flow/x0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/b7$a;->b:Lkotlinx/coroutines/flow/x0;

    .line 3
    return-object v0
.end method

.method private static synthetic b()V
    .locals 0
    .annotation build Landroidx/compose/runtime/tooling/g;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

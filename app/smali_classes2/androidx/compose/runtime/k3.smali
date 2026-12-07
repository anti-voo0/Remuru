.class final Landroidx/compose/runtime/k3;
.super Landroidx/compose/runtime/j9;
.source "Effects.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/compose/runtime/k3;",
        "Landroidx/compose/runtime/j9;",
        "<init>",
        "()V",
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
.field public static final d:Landroidx/compose/runtime/k3;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/k3;

    .line 3
    invoke-direct {v0}, Landroidx/compose/runtime/k3;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/k3;->d:Landroidx/compose/runtime/k3;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "Compose:LaunchedEffect"

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/runtime/j9;-><init>(Ljava/lang/String;)V

    .line 6
    return-void
.end method

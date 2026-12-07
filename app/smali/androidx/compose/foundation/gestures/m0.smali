.class public final Landroidx/compose/foundation/gestures/m0;
.super Ljava/lang/Object;
.source "BringIntoViewSpec.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\"&\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00008\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0002\u0010\u0003\u0012\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0004\u0010\u0005\" \u0010\u000e\u001a\u00020\u00018\u0000X\u0080\u0004\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\n\u0012\u0004\u0008\r\u0010\u0007\u001a\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/foundation/gestures/k0;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "c",
        "()Landroidx/compose/runtime/g6;",
        "d",
        "()V",
        "LocalBringIntoViewSpec",
        "b",
        "Landroidx/compose/foundation/gestures/k0;",
        "e",
        "()Landroidx/compose/foundation/gestures/k0;",
        "f",
        "PivotBringIntoViewSpec",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/foundation/gestures/k0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/foundation/gestures/k0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/l0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/runtime/h1;

    .line 8
    invoke-direct {v1, v0}, Landroidx/compose/runtime/h1;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 11
    sput-object v1, Landroidx/compose/foundation/gestures/m0;->a:Landroidx/compose/runtime/g6;

    .line 13
    new-instance v0, Landroidx/compose/foundation/gestures/m0$a;

    .line 15
    invoke-direct {v0}, Landroidx/compose/foundation/gestures/m0$a;-><init>()V

    .line 18
    sput-object v0, Landroidx/compose/foundation/gestures/m0;->b:Landroidx/compose/foundation/gestures/k0;

    .line 20
    return-void
.end method

.method public static synthetic a(Landroidx/compose/runtime/s0;)Landroidx/compose/foundation/gestures/k0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/m0;->b(Landroidx/compose/runtime/s0;)Landroidx/compose/foundation/gestures/k0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Landroidx/compose/runtime/s0;)Landroidx/compose/foundation/gestures/k0;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0, v0}, Landroidx/compose/runtime/s0;->T(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroid/content/Context;

    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 14
    move-result-object p0

    .line 15
    const-string v0, "android.software.leanback"

    .line 17
    invoke-virtual {p0, v0}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_0

    .line 23
    sget-object p0, Landroidx/compose/foundation/gestures/k0;->a:Landroidx/compose/foundation/gestures/k0$a;

    .line 25
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/k0$a;->b()Landroidx/compose/foundation/gestures/k0;

    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    sget-object p0, Landroidx/compose/foundation/gestures/m0;->b:Landroidx/compose/foundation/gestures/k0;

    .line 32
    return-object p0
.end method

.method public static final c()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/foundation/gestures/k0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/m0;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static synthetic d()V
    .locals 0
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final e()Landroidx/compose/foundation/gestures/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/m0;->b:Landroidx/compose/foundation/gestures/k0;

    .line 3
    return-object v0
.end method

.method public static synthetic f()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.class public final Landroidx/constraintlayout/compose/m2;
.super Ljava/lang/Object;
.source "MotionSceneScope.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a(\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000\u00a2\u0006\u0002\u0008\u0003H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\"\u0014\u0010\n\u001a\u00020\u00088\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Landroidx/constraintlayout/compose/l2;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "motionSceneContent",
        "Landroidx/constraintlayout/compose/i2;",
        "a",
        "(Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/i2;",
        "",
        "Ljava/lang/String;",
        "UNDEFINED_NAME_PREFIX",
        "constraintlayout-compose_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "androidx.constraintlayout"

    sput-object v0, Landroidx/constraintlayout/compose/m2;->a:Ljava/lang/String;

    return-void
.end method

.method public static final a(Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/i2;
    .locals 2
    .param p0    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/constraintlayout/compose/s0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/constraintlayout/compose/l2;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/constraintlayout/compose/i2;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/l2;

    .line 3
    invoke-direct {v0}, Landroidx/constraintlayout/compose/l2;-><init>()V

    .line 6
    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    new-instance p0, Landroidx/constraintlayout/compose/j2;

    .line 11
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/l2;->v()Ljava/util/HashMap;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/l2;->x()Ljava/util/HashMap;

    .line 18
    move-result-object v0

    .line 19
    invoke-direct {p0, v1, v0}, Landroidx/constraintlayout/compose/j2;-><init>(Ljava/util/Map;Ljava/util/Map;)V

    .line 22
    return-object p0
.end method

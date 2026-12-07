.class public final Landroidx/compose/ui/node/l0$b;
.super Ljava/lang/Object;
.source "LayoutNode.kt"

# interfaces
.implements Landroidx/compose/ui/platform/l5;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/node/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\u0004R\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0010\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0004\u00a8\u0006\u0011"
    }
    d2 = {
        "androidx/compose/ui/node/l0$b",
        "Landroidx/compose/ui/platform/l5;",
        "",
        "j",
        "()J",
        "longPressTimeoutMillis",
        "i",
        "doubleTapTimeoutMillis",
        "a",
        "doubleTapMinTimeMillis",
        "",
        "g",
        "()F",
        "touchSlop",
        "Landroidx/compose/ui/unit/m;",
        "l",
        "minimumTouchTargetSize",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a()J
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x28

    .line 3
    return-wide v0
.end method

.method public g()F
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x41800000    # 16.0f

    .line 3
    return v0
.end method

.method public i()J
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x12c

    .line 3
    return-wide v0
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x190

    .line 3
    return-wide v0
.end method

.method public l()J
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/unit/m;->b:Landroidx/compose/ui/unit/m$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/unit/m;->b()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

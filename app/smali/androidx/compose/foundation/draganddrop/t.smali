.class public interface abstract Landroidx/compose/foundation/draganddrop/t;
.super Ljava/lang/Object;
.source "DragAndDropSource.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/n0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008`\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0007\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/draganddrop/t;",
        "Landroidx/compose/ui/input/pointer/n0;",
        "Lo0/g;",
        "offset",
        "",
        "J",
        "(J)V",
        "foundation"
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
.method public static tb(Landroidx/compose/foundation/draganddrop/t;JILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x1

    .line 5
    if-eqz p3, :cond_0

    .line 7
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->b()J

    .line 15
    move-result-wide p1

    .line 16
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/foundation/draganddrop/t;->J(J)V

    .line 19
    return-void

    .line 20
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 22
    const-string p1, "Super calls with default arguments not supported in this target, function: requestDragAndDropTransfer-k-4lQ0M"

    .line 24
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p0
.end method


# virtual methods
.method public abstract J(J)V
.end method

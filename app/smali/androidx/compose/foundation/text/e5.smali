.class public final Landroidx/compose/foundation/text/e5;
.super Ljava/lang/Object;
.source "KeyMapping.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u001a\u0010\u0008\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0005\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/foundation/text/g5;",
        "systemShortcutModifiers",
        "Landroidx/compose/foundation/text/d5;",
        "a",
        "(I)Landroidx/compose/foundation/text/d5;",
        "Landroidx/compose/foundation/text/d5;",
        "b",
        "()Landroidx/compose/foundation/text/d5;",
        "defaultKeyMapping",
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
.field private static final a:Landroidx/compose/foundation/text/d5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/text/g5;->d()I

    .line 9
    move-result v0

    .line 10
    new-instance v1, Landroidx/compose/foundation/text/e5$a;

    .line 12
    invoke-direct {v1, v0}, Landroidx/compose/foundation/text/e5$a;-><init>(I)V

    .line 15
    new-instance v0, Landroidx/compose/foundation/text/e5$b;

    .line 17
    invoke-direct {v0, v1}, Landroidx/compose/foundation/text/e5$b;-><init>(Landroidx/compose/foundation/text/d5;)V

    .line 20
    sput-object v0, Landroidx/compose/foundation/text/e5;->a:Landroidx/compose/foundation/text/d5;

    .line 22
    return-void
.end method

.method public static final a(I)Landroidx/compose/foundation/text/d5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/e5$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/e5$a;-><init>(I)V

    .line 6
    return-object v0
.end method

.method public static final b()Landroidx/compose/foundation/text/d5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/e5;->a:Landroidx/compose/foundation/text/d5;

    .line 3
    return-object v0
.end method

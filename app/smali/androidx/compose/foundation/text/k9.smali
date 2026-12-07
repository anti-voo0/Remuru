.class public final Landroidx/compose/foundation/text/k9;
.super Ljava/lang/Object;
.source "TextPointerIcon.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0001\u0010\u0002\u001a\u0004\u0008\u0001\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/a0;",
        "a",
        "Landroidx/compose/ui/input/pointer/a0;",
        "()Landroidx/compose/ui/input/pointer/a0;",
        "handwritingPointerIcon",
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
.field private static final a:Landroidx/compose/ui/input/pointer/a0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/input/pointer/b;

    .line 3
    const/16 v1, 0x3fe

    .line 5
    invoke-direct {v0, v1}, Landroidx/compose/ui/input/pointer/b;-><init>(I)V

    .line 8
    sput-object v0, Landroidx/compose/foundation/text/k9;->a:Landroidx/compose/ui/input/pointer/a0;

    .line 10
    return-void
.end method

.method public static final a()Landroidx/compose/ui/input/pointer/a0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/k9;->a:Landroidx/compose/ui/input/pointer/a0;

    .line 3
    return-object v0
.end method

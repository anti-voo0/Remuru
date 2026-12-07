.class final Landroidx/compose/foundation/j3;
.super Landroidx/compose/ui/g0$d;
.source "GestureNode.kt"

# interfaces
.implements Landroidx/compose/ui/node/r2;
.implements Landroidx/compose/ui/node/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/j3$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0000\n\u0002\u0008\u0006\u0008\u0002\u0018\u0000 \u00102\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0011B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u000c8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/foundation/j3;",
        "Landroidx/compose/ui/node/r2;",
        "Landroidx/compose/ui/node/j;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/foundation/i3;",
        "gestureConnection",
        "<init>",
        "(Landroidx/compose/foundation/i3;)V",
        "p",
        "Landroidx/compose/foundation/i3;",
        "gc",
        "()Landroidx/compose/foundation/i3;",
        "",
        "v6",
        "()Ljava/lang/Object;",
        "traverseKey",
        "q",
        "a",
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


# static fields
.field public static final q:Landroidx/compose/foundation/j3$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final p:Landroidx/compose/foundation/i3;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/j3$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/j3;->q:Landroidx/compose/foundation/j3$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/i3;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/i3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/j3;->p:Landroidx/compose/foundation/i3;

    .line 6
    return-void
.end method


# virtual methods
.method public final gc()Landroidx/compose/foundation/i3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/j3;->p:Landroidx/compose/foundation/i3;

    .line 3
    return-object v0
.end method

.method public v6()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/j3;->q:Landroidx/compose/foundation/j3$a;

    .line 3
    return-object v0
.end method

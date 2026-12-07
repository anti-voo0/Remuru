.class public final Landroidx/compose/ui/input/pointer/y0;
.super Landroidx/compose/ui/input/pointer/g;
.source "PointerIcon.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/y0;",
        "Landroidx/compose/ui/input/pointer/g;",
        "Landroidx/compose/ui/input/pointer/a0;",
        "icon",
        "",
        "overrideDescendants",
        "Landroidx/compose/ui/node/s;",
        "touchBoundsExpansion",
        "<init>",
        "(Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)V",
        "Landroidx/compose/ui/input/pointer/t0;",
        "pointerType",
        "sc",
        "(I)Z",
        "",
        "ic",
        "(Landroidx/compose/ui/input/pointer/a0;)V",
        "",
        "u",
        "Ljava/lang/String;",
        "yc",
        "()Ljava/lang/String;",
        "traverseKey",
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


# static fields
.field public static final v:I = 0x8


# instance fields
.field private final u:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/input/pointer/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/node/s;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/input/pointer/g;-><init>(Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)V

    .line 2
    const-string p1, "androidx.compose.ui.input.pointer.StylusHoverIcon"

    iput-object p1, p0, Landroidx/compose/ui/input/pointer/y0;->u:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 3
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/input/pointer/y0;-><init>(Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)V

    return-void
.end method


# virtual methods
.method public ic(Landroidx/compose/ui/input/pointer/a0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/input/pointer/a0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/g;->rc()Landroidx/compose/ui/input/pointer/c0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/ui/input/pointer/c0;->a(Landroidx/compose/ui/input/pointer/a0;)V

    .line 10
    :cond_0
    return-void
.end method

.method public sc(I)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->c()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->a()I

    .line 19
    move-result v0

    .line 20
    if-ne p1, v0, :cond_1

    .line 22
    :goto_0
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method public v6()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/y0;->u:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public yc()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/y0;->u:Ljava/lang/String;

    .line 3
    return-object v0
.end method

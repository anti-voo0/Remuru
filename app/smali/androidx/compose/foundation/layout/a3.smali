.class public final Landroidx/compose/foundation/layout/a3;
.super Landroidx/compose/ui/g0$d;
.source "FlexBox.kt"

# interfaces
.implements Landroidx/compose/ui/node/c2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\t\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u0008*\u00020\u00072\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0006\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/a3;",
        "Landroidx/compose/ui/node/c2;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/foundation/layout/k3;",
        "config",
        "<init>",
        "(Landroidx/compose/foundation/layout/k3;)V",
        "Landroidx/compose/ui/unit/e;",
        "",
        "parentData",
        "Z",
        "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;",
        "p",
        "Landroidx/compose/foundation/layout/k3;",
        "gc",
        "()Landroidx/compose/foundation/layout/k3;",
        "hc",
        "foundation-layout"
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
.field public static final q:I = 0x8


# instance fields
.field private p:Landroidx/compose/foundation/layout/k3;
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

.method public constructor <init>(Landroidx/compose/foundation/layout/k3;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/k3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/a3;->p:Landroidx/compose/foundation/layout/k3;

    .line 6
    return-void
.end method


# virtual methods
.method public Z(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public final gc()Landroidx/compose/foundation/layout/k3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/a3;->p:Landroidx/compose/foundation/layout/k3;

    .line 3
    return-object v0
.end method

.method public final hc(Landroidx/compose/foundation/layout/k3;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/k3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/a3;->p:Landroidx/compose/foundation/layout/k3;

    .line 3
    return-void
.end method

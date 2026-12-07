.class final Landroidx/compose/foundation/layout/x8;
.super Ljava/lang/Object;
.source "Grid.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/x8;",
        "",
        "Landroidx/collection/n2;",
        "Landroidx/compose/foundation/layout/y5;",
        "gridItems",
        "Landroidx/compose/ui/unit/v;",
        "gridSize",
        "<init>",
        "(Landroidx/collection/n2;JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "a",
        "Landroidx/collection/n2;",
        "()Landroidx/collection/n2;",
        "b",
        "J",
        "()J",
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


# instance fields
.field private final a:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Landroidx/compose/foundation/layout/y5;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:J


# direct methods
.method private constructor <init>(Landroidx/collection/n2;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/n2<",
            "Landroidx/compose/foundation/layout/y5;",
            ">;J)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/layout/x8;->a:Landroidx/collection/n2;

    .line 4
    iput-wide p2, p0, Landroidx/compose/foundation/layout/x8;->b:J

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/collection/n2;JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/layout/x8;-><init>(Landroidx/collection/n2;J)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/collection/n2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/n2<",
            "Landroidx/compose/foundation/layout/y5;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/x8;->a:Landroidx/collection/n2;

    .line 3
    return-object v0
.end method

.method public final b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/layout/x8;->b:J

    .line 3
    return-wide v0
.end method

.class final Landroidx/compose/foundation/layout/a2$a;
.super Landroidx/compose/foundation/layout/a2;
.source "RowColumnImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/layout/a2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0010\u00a2\u0006\u0004\u0008\t\u0010\nJ7\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0008H\u0010\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/a2$a;",
        "Landroidx/compose/foundation/layout/a2;",
        "Landroidx/compose/foundation/layout/h;",
        "alignmentLineProvider",
        "<init>",
        "(Landroidx/compose/foundation/layout/h;)V",
        "Landroidx/compose/ui/layout/t2;",
        "placeable",
        "",
        "b",
        "(Landroidx/compose/ui/layout/t2;)Ljava/lang/Integer;",
        "size",
        "itemCrossAxisSize",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "beforeCrossAxisAlignmentLine",
        "a",
        "(IILandroidx/compose/ui/unit/x;Landroidx/compose/ui/layout/t2;I)I",
        "c",
        "Landroidx/compose/foundation/layout/h;",
        "d",
        "()Landroidx/compose/foundation/layout/h;",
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
.field private final c:Landroidx/compose/foundation/layout/h;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/layout/h;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/layout/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/foundation/layout/a2;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    iput-object p1, p0, Landroidx/compose/foundation/layout/a2$a;->c:Landroidx/compose/foundation/layout/h;

    .line 7
    return-void
.end method


# virtual methods
.method public a(IILandroidx/compose/ui/unit/x;Landroidx/compose/ui/layout/t2;I)I
    .locals 1
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/a2$a;->c:Landroidx/compose/foundation/layout/h;

    .line 3
    invoke-virtual {v0, p4}, Landroidx/compose/foundation/layout/h;->a(Landroidx/compose/ui/layout/t2;)I

    .line 6
    move-result p4

    .line 7
    const/high16 v0, -0x80000000

    .line 9
    if-eq p4, v0, :cond_1

    .line 11
    sub-int/2addr p5, p4

    .line 12
    sget-object p4, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 14
    if-ne p3, p4, :cond_0

    .line 16
    sub-int/2addr p1, p2

    .line 17
    sub-int/2addr p1, p5

    .line 18
    return p1

    .line 19
    :cond_0
    return p5

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public b(Landroidx/compose/ui/layout/t2;)Ljava/lang/Integer;
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/a2$a;->c:Landroidx/compose/foundation/layout/h;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/layout/h;->a(Landroidx/compose/ui/layout/t2;)I

    .line 6
    move-result p1

    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final d()Landroidx/compose/foundation/layout/h;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/a2$a;->c:Landroidx/compose/foundation/layout/h;

    .line 3
    return-object v0
.end method

.class public final Landroidx/compose/ui/layout/b;
.super Ljava/lang/Object;
.source "AlignmentLine.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\"\u0017\u0010\n\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\u0007\u0010\t\"\u0017\u0010\u000c\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u0008\u001a\u0004\u0008\u000b\u0010\t\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/compose/ui/layout/a;",
        "",
        "position1",
        "position2",
        "c",
        "(Landroidx/compose/ui/layout/a;II)I",
        "Landroidx/compose/ui/layout/u;",
        "a",
        "Landroidx/compose/ui/layout/u;",
        "()Landroidx/compose/ui/layout/u;",
        "FirstBaseline",
        "b",
        "LastBaseline",
        "ui"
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
.field private static final a:Landroidx/compose/ui/layout/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/ui/layout/u;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/u;

    .line 3
    sget-object v1, Landroidx/compose/ui/layout/b$a;->a:Landroidx/compose/ui/layout/b$a;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/layout/a;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    sput-object v0, Landroidx/compose/ui/layout/b;->a:Landroidx/compose/ui/layout/u;

    .line 11
    new-instance v0, Landroidx/compose/ui/layout/u;

    .line 13
    sget-object v1, Landroidx/compose/ui/layout/b$b;->a:Landroidx/compose/ui/layout/b$b;

    .line 15
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/layout/a;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    sput-object v0, Landroidx/compose/ui/layout/b;->b:Landroidx/compose/ui/layout/u;

    .line 20
    return-void
.end method

.method public static final a()Landroidx/compose/ui/layout/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/layout/b;->a:Landroidx/compose/ui/layout/u;

    .line 3
    return-object v0
.end method

.method public static final b()Landroidx/compose/ui/layout/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/layout/b;->b:Landroidx/compose/ui/layout/u;

    .line 3
    return-object v0
.end method

.method public static final c(Landroidx/compose/ui/layout/a;II)I
    .locals 0
    .param p0    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/a;->a()Lkotlin/jvm/functions/Function2;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Ljava/lang/Number;

    .line 19
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 22
    move-result p0

    .line 23
    return p0
.end method

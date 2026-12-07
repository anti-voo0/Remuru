.class public interface abstract Landroidx/compose/foundation/layout/e6;
.super Ljava/lang/Object;
.source "Grid.kt"


# annotations
.annotation runtime Landroidx/compose/foundation/layout/f7;
.end annotation

.annotation build Landroidx/compose/foundation/layout/n2;
.end annotation

.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/layout/e6$a;,
        Landroidx/compose/foundation/layout/e6$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008g\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011JE\u0010\n\u001a\u00020\u0002*\u00020\u00022\u0008\u0008\u0003\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0003\u0010\u0005\u001a\u00020\u00032\u0008\u0008\u0003\u0010\u0006\u001a\u00020\u00032\u0008\u0008\u0003\u0010\u0007\u001a\u00020\u00032\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H\'\u00a2\u0006\u0004\u0008\n\u0010\u000bJ-\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H\'\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0012\u00c0\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/e6;",
        "",
        "Landroidx/compose/ui/g0;",
        "",
        "row",
        "column",
        "rowSpan",
        "columnSpan",
        "Landroidx/compose/ui/e;",
        "alignment",
        "d",
        "(Landroidx/compose/ui/g0;IIIILandroidx/compose/ui/e;)Landroidx/compose/ui/g0;",
        "Lkotlin/ranges/IntRange;",
        "rows",
        "columns",
        "c",
        "(Landroidx/compose/ui/g0;Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;",
        "a",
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
.field public static final a:Landroidx/compose/foundation/layout/e6$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I = 0x3e8

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/e6$a;->a:Landroidx/compose/foundation/layout/e6$a;

    .line 3
    sput-object v0, Landroidx/compose/foundation/layout/e6;->a:Landroidx/compose/foundation/layout/e6$a;

    .line 5
    return-void
.end method

.method public static synthetic a(Landroidx/compose/foundation/layout/e6;Landroidx/compose/ui/g0;IIIILandroidx/compose/ui/e;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 1

    .prologue
    .line 1
    if-nez p8, :cond_5

    .line 3
    and-int/lit8 p8, p7, 0x1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p8, :cond_0

    .line 8
    move p2, v0

    .line 9
    :cond_0
    and-int/lit8 p8, p7, 0x2

    .line 11
    if-eqz p8, :cond_1

    .line 13
    move p3, v0

    .line 14
    :cond_1
    and-int/lit8 p8, p7, 0x4

    .line 16
    const/4 v0, 0x1

    .line 17
    if-eqz p8, :cond_2

    .line 19
    move p4, v0

    .line 20
    :cond_2
    and-int/lit8 p8, p7, 0x8

    .line 22
    if-eqz p8, :cond_3

    .line 24
    move p5, v0

    .line 25
    :cond_3
    and-int/lit8 p7, p7, 0x10

    .line 27
    if-eqz p7, :cond_4

    .line 29
    sget-object p6, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 31
    invoke-virtual {p6}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 34
    move-result-object p6

    .line 35
    :cond_4
    invoke-interface/range {p0 .. p6}, Landroidx/compose/foundation/layout/e6;->d(Landroidx/compose/ui/g0;IIIILandroidx/compose/ui/e;)Landroidx/compose/ui/g0;

    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_5
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 42
    const-string p1, "Super calls with default arguments not supported in this target, function: gridItem"

    .line 44
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/layout/e6;Landroidx/compose/ui/g0;Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Landroidx/compose/ui/e;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-nez p6, :cond_1

    .line 3
    and-int/lit8 p5, p5, 0x4

    .line 5
    if-eqz p5, :cond_0

    .line 7
    sget-object p4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 9
    invoke-virtual {p4}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 12
    move-result-object p4

    .line 13
    :cond_0
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/layout/e6;->c(Landroidx/compose/ui/g0;Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 20
    const-string p1, "Super calls with default arguments not supported in this target, function: gridItem"

    .line 22
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p0
.end method


# virtual methods
.method public abstract c(Landroidx/compose/ui/g0;Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/ranges/IntRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/ranges/IntRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract d(Landroidx/compose/ui/g0;IIIILandroidx/compose/ui/e;)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = -0x3e8L
            to = 0x3e8L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/g0;
            from = -0x3e8L
            to = 0x3e8L
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

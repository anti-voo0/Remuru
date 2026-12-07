.class public final Landroidx/compose/foundation/pager/c1;
.super Ljava/lang/Object;
.source "PagerScrollPosition.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagerScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPositionKt\n*L\n1#1,137:1\n78#2:138\n111#2,2:139\n80#3:141\n113#3,2:142\n127#4,4:144\n*S KotlinDebug\n*F\n+ 1 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPosition\n*L\n37#1:138\n37#1:139,2\n40#1:141\n40#1:142,2\n106#1:144,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B#\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\r\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ\u001d\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000c2\u0006\u0010\u001b\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\"\u0010#\u001a\u0004\u0008\"\u0010$\"\u0004\u0008%\u0010\u001dR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00048F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008&\u0010\'\u001a\u0004\u0008&\u0010(\"\u0004\u0008)\u0010\u001aR\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010.R\u0017\u00103\u001a\u0002008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u00101\u001a\u0004\u0008+\u00102\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/c1;",
        "",
        "",
        "currentPage",
        "",
        "currentPageOffsetFraction",
        "Landroidx/compose/foundation/pager/o1;",
        "state",
        "<init>",
        "(IFLandroidx/compose/foundation/pager/o1;)V",
        "page",
        "offsetFraction",
        "",
        "j",
        "(IF)V",
        "Landroidx/compose/foundation/pager/z0;",
        "measureResult",
        "l",
        "(Landroidx/compose/foundation/pager/z0;)V",
        "index",
        "g",
        "Landroidx/compose/foundation/pager/q0;",
        "itemProvider",
        "f",
        "(Landroidx/compose/foundation/pager/q0;I)I",
        "k",
        "(F)V",
        "delta",
        "a",
        "(I)V",
        "Landroidx/compose/foundation/pager/o1;",
        "e",
        "()Landroidx/compose/foundation/pager/o1;",
        "<set-?>",
        "b",
        "Landroidx/compose/runtime/c5;",
        "()I",
        "h",
        "c",
        "Landroidx/compose/runtime/b5;",
        "()F",
        "i",
        "",
        "d",
        "Z",
        "hadFirstNotEmptyLayout",
        "Ljava/lang/Object;",
        "lastKnownCurrentPageKey",
        "Landroidx/compose/foundation/lazy/layout/n1;",
        "Landroidx/compose/foundation/lazy/layout/n1;",
        "()Landroidx/compose/foundation/lazy/layout/n1;",
        "nearestRangeState",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPagerScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPositionKt\n*L\n1#1,137:1\n78#2:138\n111#2,2:139\n80#3:141\n113#3,2:142\n127#4,4:144\n*S KotlinDebug\n*F\n+ 1 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPosition\n*L\n37#1:138\n37#1:139,2\n40#1:141\n40#1:142,2\n106#1:144,4\n*E\n"
    }
.end annotation


# static fields
.field public static final g:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/pager/o1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Z

.field private e:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Landroidx/compose/foundation/lazy/layout/n1;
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

.method public constructor <init>(IFLandroidx/compose/foundation/pager/o1;)V
    .locals 1
    .param p3    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p3, p0, Landroidx/compose/foundation/pager/c1;->a:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/foundation/pager/c1;->b:Landroidx/compose/runtime/c5;

    .line 4
    invoke-static {p2}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/pager/c1;->c:Landroidx/compose/runtime/b5;

    .line 5
    new-instance p2, Landroidx/compose/foundation/lazy/layout/n1;

    const/16 p3, 0x1e

    const/16 v0, 0x64

    invoke-direct {p2, p1, p3, v0}, Landroidx/compose/foundation/lazy/layout/n1;-><init>(III)V

    iput-object p2, p0, Landroidx/compose/foundation/pager/c1;->f:Landroidx/compose/foundation/lazy/layout/n1;

    return-void
.end method

.method public synthetic constructor <init>(IFLandroidx/compose/foundation/pager/o1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_1

    const/4 p2, 0x0

    .line 6
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/pager/c1;-><init>(IFLandroidx/compose/foundation/pager/o1;)V

    return-void
.end method

.method private final h(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->b:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method private final i(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->c:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final j(IF)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/c1;->h(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->f:Landroidx/compose/foundation/lazy/layout/n1;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/lazy/layout/n1;->z(I)V

    .line 9
    invoke-direct {p0, p2}, Landroidx/compose/foundation/pager/c1;->i(F)V

    .line 12
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->a:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    int-to-float p1, p1

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->a:Landroidx/compose/foundation/pager/o1;

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 17
    move-result v0

    .line 18
    int-to-float v0, v0

    .line 19
    div-float/2addr p1, v0

    .line 20
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->c:Landroidx/compose/runtime/b5;

    .line 22
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 25
    move-result v0

    .line 26
    add-float/2addr v0, p1

    .line 27
    invoke-direct {p0, v0}, Landroidx/compose/foundation/pager/c1;->i(F)V

    .line 30
    return-void
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->b:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->c:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final d()Landroidx/compose/foundation/lazy/layout/n1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->f:Landroidx/compose/foundation/lazy/layout/n1;

    .line 3
    return-object v0
.end method

.method public final e()Landroidx/compose/foundation/pager/o1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->a:Landroidx/compose/foundation/pager/o1;

    .line 3
    return-object v0
.end method

.method public final f(Landroidx/compose/foundation/pager/q0;I)I
    .locals 1
    .param p1    # Landroidx/compose/foundation/pager/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->e:Ljava/lang/Object;

    .line 3
    invoke-static {p1, v0, p2}, Landroidx/compose/foundation/lazy/layout/u0;->a(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;I)I

    .line 6
    move-result p1

    .line 7
    if-eq p2, p1, :cond_0

    .line 9
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/c1;->h(I)V

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/pager/c1;->f:Landroidx/compose/foundation/lazy/layout/n1;

    .line 14
    invoke-virtual {v0, p2}, Landroidx/compose/foundation/lazy/layout/n1;->z(I)V

    .line 17
    :cond_0
    return p1
.end method

.method public final g(IF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/pager/c1;->j(IF)V

    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Landroidx/compose/foundation/pager/c1;->e:Ljava/lang/Object;

    .line 7
    return-void
.end method

.method public final k(F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/c1;->i(F)V

    .line 4
    return-void
.end method

.method public final l(Landroidx/compose/foundation/pager/z0;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/pager/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->m()Landroidx/compose/foundation/pager/n;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/n;->getKey()Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    iput-object v0, p0, Landroidx/compose/foundation/pager/c1;->e:Ljava/lang/Object;

    .line 15
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/c1;->d:Z

    .line 17
    if-nez v0, :cond_2

    .line 19
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/util/Collection;

    .line 25
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    return-void

    .line 33
    :cond_2
    :goto_1
    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, Landroidx/compose/foundation/pager/c1;->d:Z

    .line 36
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->m()Landroidx/compose/foundation/pager/n;

    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_3

    .line 42
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/n;->getIndex()I

    .line 45
    move-result v0

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    const/4 v0, 0x0

    .line 48
    :goto_2
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->n()F

    .line 51
    move-result p1

    .line 52
    invoke-direct {p0, v0, p1}, Landroidx/compose/foundation/pager/c1;->j(IF)V

    .line 55
    return-void
.end method

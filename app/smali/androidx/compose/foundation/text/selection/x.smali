.class final Landroidx/compose/foundation/text/selection/x;
.super Ljava/lang/Object;
.source "SelectionLayout.kt"

# interfaces
.implements Landroidx/compose/foundation/text/selection/f2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/selection/x$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionLayout.kt\nandroidx/compose/foundation/text/selection/MultiSelectionLayout\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,739:1\n51#2,4:740\n51#2,4:744\n51#2,4:749\n1#3:748\n71#4,5:753\n*S KotlinDebug\n*F\n+ 1 SelectionLayout.kt\nandroidx/compose/foundation/text/selection/MultiSelectionLayout\n*L\n147#1:740,4\n224#1:744,4\n264#1:749,4\n281#1:753,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J9\u0010\u0019\u001a\u00020\u0018*\u0008\u0012\u0004\u0012\u00020\u000c0\u00132\u0006\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008 \u0010\u001eJ\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008#\u0010$J#\u0010\'\u001a\u00020\u00182\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180%H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u0019\u0010)\u001a\u00020\n2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u001d\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\u000c0+2\u0006\u0010\u0014\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016\u00a2\u0006\u0004\u0008/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104R\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108R\u001a\u0010\u0008\u001a\u00020\u00078\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<R\u001a\u0010\t\u001a\u00020\u00078\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008=\u0010:\u001a\u0004\u0008>\u0010<R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008?\u0010@\u001a\u0004\u00081\u0010AR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010B\u001a\u0004\u0008?\u0010CR\u0014\u0010E\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010<R\u0014\u0010H\u001a\u00020F8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010GR\u0014\u0010K\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008I\u0010JR\u0014\u0010M\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010JR\u0014\u0010N\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u0010JR\u0014\u0010P\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008O\u0010JR\u0014\u0010Q\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00085\u0010J\u00a8\u0006R"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/x;",
        "Landroidx/compose/foundation/text/selection/f2;",
        "Landroidx/collection/x0;",
        "selectableIdToInfoListIndex",
        "",
        "Landroidx/compose/foundation/text/selection/u0;",
        "infoList",
        "",
        "startSlot",
        "endSlot",
        "",
        "isStartHandle",
        "Landroidx/compose/foundation/text/selection/w0;",
        "previousSelection",
        "<init>",
        "(Landroidx/collection/x0;Ljava/util/List;IIZLandroidx/compose/foundation/text/selection/w0;)V",
        "other",
        "u",
        "(Landroidx/compose/foundation/text/selection/x;)Z",
        "Landroidx/collection/h2;",
        "selection",
        "info",
        "minOffset",
        "maxOffset",
        "",
        "p",
        "(Landroidx/collection/h2;Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;II)V",
        "slot",
        "isStartSlot",
        "w",
        "(IZ)I",
        "isMinimumSlot",
        "v",
        "",
        "id",
        "s",
        "(J)I",
        "Lkotlin/Function1;",
        "block",
        "l",
        "(Lkotlin/jvm/functions/Function1;)V",
        "f",
        "(Landroidx/compose/foundation/text/selection/f2;)Z",
        "Landroidx/collection/e1;",
        "n",
        "(Landroidx/compose/foundation/text/selection/w0;)Landroidx/collection/e1;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Landroidx/collection/x0;",
        "t",
        "()Landroidx/collection/x0;",
        "b",
        "Ljava/util/List;",
        "r",
        "()Ljava/util/List;",
        "c",
        "I",
        "i",
        "()I",
        "d",
        "k",
        "e",
        "Z",
        "()Z",
        "Landroidx/compose/foundation/text/selection/w0;",
        "()Landroidx/compose/foundation/text/selection/w0;",
        "m",
        "size",
        "Landroidx/compose/foundation/text/selection/p;",
        "()Landroidx/compose/foundation/text/selection/p;",
        "crossStatus",
        "h",
        "()Landroidx/compose/foundation/text/selection/u0;",
        "startInfo",
        "g",
        "endInfo",
        "currentInfo",
        "j",
        "firstInfo",
        "lastInfo",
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
        "SMAP\nSelectionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionLayout.kt\nandroidx/compose/foundation/text/selection/MultiSelectionLayout\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,739:1\n51#2,4:740\n51#2,4:744\n51#2,4:749\n1#3:748\n71#4,5:753\n*S KotlinDebug\n*F\n+ 1 SelectionLayout.kt\nandroidx/compose/foundation/text/selection/MultiSelectionLayout\n*L\n147#1:740,4\n224#1:744,4\n264#1:749,4\n281#1:753,5\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/collection/x0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/text/selection/u0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:I

.field private final d:I

.field private final e:Z

.field private final f:Landroidx/compose/foundation/text/selection/w0;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/collection/x0;Ljava/util/List;IIZLandroidx/compose/foundation/text/selection/w0;)V
    .locals 0
    .param p1    # Landroidx/collection/x0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/text/selection/w0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/x0;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/text/selection/u0;",
            ">;IIZ",
            "Landroidx/compose/foundation/text/selection/w0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/x;->a:Landroidx/collection/x0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 8
    iput p3, p0, Landroidx/compose/foundation/text/selection/x;->c:I

    .line 10
    iput p4, p0, Landroidx/compose/foundation/text/selection/x;->d:I

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/text/selection/x;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/text/selection/x;->f:Landroidx/compose/foundation/text/selection/w0;

    .line 16
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 19
    move-result p1

    .line 20
    const/4 p3, 0x1

    .line 21
    if-le p1, p3, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p3, 0x0

    .line 25
    :goto_0
    if-nez p3, :cond_1

    .line 27
    new-instance p1, Ljava/lang/StringBuilder;

    .line 29
    const-string p3, "MultiSelectionLayout requires an infoList size greater than 1, was "

    .line 31
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 37
    move-result p2

    .line 38
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    const/16 p2, 0x2e

    .line 43
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 53
    :cond_1
    return-void
.end method

.method public static synthetic o(Landroidx/compose/foundation/text/selection/x;Landroidx/collection/h2;Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/x;->q(Landroidx/compose/foundation/text/selection/x;Landroidx/collection/h2;Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final p(Landroidx/collection/h2;Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/h2<",
            "Landroidx/compose/foundation/text/selection/w0;",
            ">;",
            "Landroidx/compose/foundation/text/selection/w0;",
            "Landroidx/compose/foundation/text/selection/u0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/foundation/text/selection/w0;->g()Z

    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 7
    invoke-virtual {p3, p5, p4}, Landroidx/compose/foundation/text/selection/u0;->m(II)Landroidx/compose/foundation/text/selection/w0;

    .line 10
    move-result-object p2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p3, p4, p5}, Landroidx/compose/foundation/text/selection/u0;->m(II)Landroidx/compose/foundation/text/selection/w0;

    .line 15
    move-result-object p2

    .line 16
    :goto_0
    if-gt p4, p5, :cond_1

    .line 18
    const/4 p4, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const/4 p4, 0x0

    .line 21
    :goto_1
    if-nez p4, :cond_2

    .line 23
    new-instance p4, Ljava/lang/StringBuilder;

    .line 25
    const-string p5, "minOffset should be less than or equal to maxOffset: "

    .line 27
    invoke-direct {p4, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object p4

    .line 37
    invoke-static {p4}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 40
    :cond_2
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/u0;->h()J

    .line 43
    move-result-wide p3

    .line 44
    invoke-virtual {p1, p3, p4, p2}, Landroidx/collection/h2;->c0(JLjava/lang/Object;)Ljava/lang/Object;

    .line 47
    return-void
.end method

.method private static final q(Landroidx/compose/foundation/text/selection/x;Landroidx/collection/h2;Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/u0;->l()I

    .line 4
    move-result v5

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/x;->p(Landroidx/collection/h2;Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;II)V

    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method

.method private final s(J)I
    .locals 3

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/x;->a:Landroidx/collection/x0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/collection/x0;->n(J)I

    .line 6
    move-result p1
    :try_end_0
    .catch Ljava/util/NoSuchElementException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return p1

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 11
    const-string v2, "Invalid selectableId: "

    .line 13
    invoke-static {v2, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v1, p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    throw v1
.end method

.method private final u(Landroidx/compose/foundation/text/selection/x;)Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p1, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 16
    return v2

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 19
    check-cast v0, Ljava/util/Collection;

    .line 21
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x0

    .line 26
    move v3, v1

    .line 27
    :goto_0
    if-ge v3, v0, :cond_2

    .line 29
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 31
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Landroidx/compose/foundation/text/selection/u0;

    .line 37
    iget-object v5, p1, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 39
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v5

    .line 43
    check-cast v5, Landroidx/compose/foundation/text/selection/u0;

    .line 45
    invoke-virtual {v4, v5}, Landroidx/compose/foundation/text/selection/u0;->n(Landroidx/compose/foundation/text/selection/u0;)Z

    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_1

    .line 51
    return v2

    .line 52
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    return v1
.end method

.method private final v(IZ)I
    .locals 0

    .prologue
    .line 1
    xor-int/lit8 p2, p2, 0x1

    .line 3
    sub-int/2addr p1, p2

    .line 4
    div-int/lit8 p1, p1, 0x2

    .line 6
    return p1
.end method

.method private final w(IZ)I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->d()Landroidx/compose/foundation/text/selection/p;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/text/selection/x$a;->a:[I

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq v0, v2, :cond_3

    .line 19
    const/4 v2, 0x3

    .line 20
    if-ne v0, v2, :cond_2

    .line 22
    if-nez p2, :cond_1

    .line 24
    :cond_0
    move p2, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p2, 0x0

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 30
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 33
    throw p1

    .line 34
    :cond_3
    :goto_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/selection/x;->v(IZ)I

    .line 37
    move-result p1

    .line 38
    return p1
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/x;->e:Z

    .line 3
    return v0
.end method

.method public b()Landroidx/compose/foundation/text/selection/u0;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->d()Landroidx/compose/foundation/text/selection/p;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/text/selection/p;->CROSSED:Landroidx/compose/foundation/text/selection/p;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->h()Landroidx/compose/foundation/text/selection/u0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->g()Landroidx/compose/foundation/text/selection/u0;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public c()Landroidx/compose/foundation/text/selection/u0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/x;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->h()Landroidx/compose/foundation/text/selection/u0;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->g()Landroidx/compose/foundation/text/selection/u0;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public d()Landroidx/compose/foundation/text/selection/p;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/selection/x;->c:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/selection/x;->d:I

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/foundation/text/selection/p;->NOT_CROSSED:Landroidx/compose/foundation/text/selection/p;

    .line 9
    return-object v0

    .line 10
    :cond_0
    if-le v0, v1, :cond_1

    .line 12
    sget-object v0, Landroidx/compose/foundation/text/selection/p;->CROSSED:Landroidx/compose/foundation/text/selection/p;

    .line 14
    return-object v0

    .line 15
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 17
    div-int/lit8 v0, v0, 0x2

    .line 19
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/compose/foundation/text/selection/u0;

    .line 25
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/u0;->d()Landroidx/compose/foundation/text/selection/p;

    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public e()Landroidx/compose/foundation/text/selection/w0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/x;->f:Landroidx/compose/foundation/text/selection/w0;

    .line 3
    return-object v0
.end method

.method public f(Landroidx/compose/foundation/text/selection/f2;)Z
    .locals 2
    .param p1    # Landroidx/compose/foundation/text/selection/f2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/x;->f:Landroidx/compose/foundation/text/selection/w0;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    if-eqz p1, :cond_1

    .line 7
    instance-of v0, p1, Landroidx/compose/foundation/text/selection/x;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/x;->e:Z

    .line 13
    check-cast p1, Landroidx/compose/foundation/text/selection/x;

    .line 15
    iget-boolean v1, p1, Landroidx/compose/foundation/text/selection/x;->e:Z

    .line 17
    if-ne v0, v1, :cond_1

    .line 19
    iget v0, p0, Landroidx/compose/foundation/text/selection/x;->c:I

    .line 21
    iget v1, p1, Landroidx/compose/foundation/text/selection/x;->c:I

    .line 23
    if-ne v0, v1, :cond_1

    .line 25
    iget v0, p0, Landroidx/compose/foundation/text/selection/x;->d:I

    .line 27
    iget v1, p1, Landroidx/compose/foundation/text/selection/x;->d:I

    .line 29
    if-ne v0, v1, :cond_1

    .line 31
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/x;->u(Landroidx/compose/foundation/text/selection/x;)Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    return p1

    .line 40
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 41
    return p1
.end method

.method public g()Landroidx/compose/foundation/text/selection/u0;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/selection/x;->d:I

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {p0, v1, v2}, Landroidx/compose/foundation/text/selection/x;->w(IZ)I

    .line 9
    move-result v1

    .line 10
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/compose/foundation/text/selection/u0;

    .line 16
    return-object v0
.end method

.method public h()Landroidx/compose/foundation/text/selection/u0;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/selection/x;->c:I

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {p0, v1, v2}, Landroidx/compose/foundation/text/selection/x;->w(IZ)I

    .line 9
    move-result v1

    .line 10
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/compose/foundation/text/selection/u0;

    .line 16
    return-object v0
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/selection/x;->c:I

    .line 3
    return v0
.end method

.method public j()Landroidx/compose/foundation/text/selection/u0;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->d()Landroidx/compose/foundation/text/selection/p;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/text/selection/p;->CROSSED:Landroidx/compose/foundation/text/selection/p;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->g()Landroidx/compose/foundation/text/selection/u0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->h()Landroidx/compose/foundation/text/selection/u0;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/selection/x;->d:I

    .line 3
    return v0
.end method

.method public l(Lkotlin/jvm/functions/Function1;)V
    .locals 3
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/selection/u0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->j()Landroidx/compose/foundation/text/selection/u0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/u0;->h()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/selection/x;->s(J)I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->b()Landroidx/compose/foundation/text/selection/u0;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/u0;->h()J

    .line 20
    move-result-wide v1

    .line 21
    invoke-direct {p0, v1, v2}, Landroidx/compose/foundation/text/selection/x;->s(J)I

    .line 24
    move-result v1

    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 27
    if-lt v0, v1, :cond_0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    if-ge v0, v1, :cond_1

    .line 32
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 34
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    add-int/lit8 v0, v0, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    :goto_1
    return-void
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public n(Landroidx/compose/foundation/text/selection/w0;)Landroidx/collection/e1;
    .locals 6
    .param p1    # Landroidx/compose/foundation/text/selection/w0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/w0;",
            ")",
            "Landroidx/collection/e1<",
            "Landroidx/compose/foundation/text/selection/w0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 16
    move-result-wide v2

    .line 17
    cmp-long v0, v0, v2

    .line 19
    if-nez v0, :cond_4

    .line 21
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->g()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 34
    move-result v0

    .line 35
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 42
    move-result v1

    .line 43
    if-ge v0, v1, :cond_1

    .line 45
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->g()Z

    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_2

    .line 51
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 58
    move-result v0

    .line 59
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 66
    move-result v1

    .line 67
    if-gt v0, v1, :cond_2

    .line 69
    :cond_1
    const/4 v0, 0x1

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    const/4 v0, 0x0

    .line 72
    :goto_0
    if-nez v0, :cond_3

    .line 74
    new-instance v0, Ljava/lang/StringBuilder;

    .line 76
    const-string v1, "unexpectedly miss-crossed selection: "

    .line 78
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    move-result-object v0

    .line 88
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 91
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 98
    move-result-wide v0

    .line 99
    invoke-static {v0, v1, p1}, Landroidx/collection/f1;->e(JLjava/lang/Object;)Landroidx/collection/e1;

    .line 102
    move-result-object p1

    .line 103
    return-object p1

    .line 104
    :cond_4
    invoke-static {}, Landroidx/collection/f1;->j()Landroidx/collection/h2;

    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->g()Z

    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_5

    .line 114
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 117
    move-result-object v0

    .line 118
    goto :goto_1

    .line 119
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 122
    move-result-object v0

    .line 123
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->j()Landroidx/compose/foundation/text/selection/u0;

    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 130
    move-result v4

    .line 131
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->j()Landroidx/compose/foundation/text/selection/u0;

    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/u0;->l()I

    .line 138
    move-result v5

    .line 139
    move-object v0, p0

    .line 140
    move-object v2, p1

    .line 141
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/x;->p(Landroidx/collection/h2;Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;II)V

    .line 144
    new-instance p1, Landroidx/compose/foundation/text/selection/w;

    .line 146
    invoke-direct {p1, p0, v1, v2}, Landroidx/compose/foundation/text/selection/w;-><init>(Landroidx/compose/foundation/text/selection/x;Landroidx/collection/h2;Landroidx/compose/foundation/text/selection/w0;)V

    .line 149
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/x;->l(Lkotlin/jvm/functions/Function1;)V

    .line 152
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0;->g()Z

    .line 155
    move-result p1

    .line 156
    if-eqz p1, :cond_6

    .line 158
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 161
    move-result-object p1

    .line 162
    goto :goto_2

    .line 163
    :cond_6
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 166
    move-result-object p1

    .line 167
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->b()Landroidx/compose/foundation/text/selection/u0;

    .line 170
    move-result-object v3

    .line 171
    const/4 v4, 0x0

    .line 172
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 175
    move-result v5

    .line 176
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/x;->p(Landroidx/collection/h2;Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;II)V

    .line 179
    return-object v1
.end method

.method public final r()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/text/selection/u0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final t()Landroidx/collection/x0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/x;->a:Landroidx/collection/x0;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 10
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "MultiSelectionLayout(isStartHandle="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-boolean v1, p0, Landroidx/compose/foundation/text/selection/x;->e:Z

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", startPosition="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Landroidx/compose/foundation/text/selection/x;->c:I

    .line 20
    const/4 v2, 0x1

    .line 21
    add-int/2addr v1, v2

    .line 22
    int-to-float v1, v1

    .line 23
    const/4 v3, 0x2

    .line 24
    int-to-float v3, v3

    .line 25
    div-float/2addr v1, v3

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 29
    const-string v1, ", endPosition="

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    iget v1, p0, Landroidx/compose/foundation/text/selection/x;->d:I

    .line 36
    add-int/2addr v1, v2

    .line 37
    int-to-float v1, v1

    .line 38
    div-float/2addr v1, v3

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 42
    const-string v1, ", crossed="

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/x;->d()Landroidx/compose/foundation/text/selection/p;

    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    const-string v1, ", infos="

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    .line 61
    const-string v3, "[\n\t"

    .line 63
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/x;->b:Ljava/util/List;

    .line 68
    move-object v4, v3

    .line 69
    check-cast v4, Ljava/util/Collection;

    .line 71
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 74
    move-result v4

    .line 75
    const/4 v5, 0x0

    .line 76
    move v6, v5

    .line 77
    :goto_0
    if-ge v6, v4, :cond_1

    .line 79
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    move-result-object v7

    .line 83
    check-cast v7, Landroidx/compose/foundation/text/selection/u0;

    .line 85
    if-eqz v2, :cond_0

    .line 87
    move v2, v5

    .line 88
    goto :goto_1

    .line 89
    :cond_0
    const-string v8, ",\n\t"

    .line 91
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    :goto_1
    new-instance v8, Ljava/lang/StringBuilder;

    .line 96
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    add-int/lit8 v6, v6, 0x1

    .line 101
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    const-string v9, " -> "

    .line 106
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    move-result-object v7

    .line 116
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    goto :goto_0

    .line 120
    :cond_1
    const-string v2, "\n]"

    .line 122
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    const/16 v1, 0x29

    .line 134
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 137
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    move-result-object v0

    .line 141
    return-object v0
.end method

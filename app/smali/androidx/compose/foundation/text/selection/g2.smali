.class public final Landroidx/compose/foundation/text/selection/g2;
.super Ljava/lang/Object;
.source "SelectionLayout.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/selection/g2$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\t\u0008\u0001\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000c0\u000bj\u0008\u0012\u0004\u0012\u00020\u000c`\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\'\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJU\u0010&\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\u0008&\u0010\'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010(\u001a\u0004\u0008)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010(\u001a\u0004\u0008+\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008,\u0010.R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010/\u001a\u0004\u00080\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u00102\u001a\u0004\u00083\u00104R\'\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000c0\u000bj\u0008\u0012\u0004\u0012\u00020\u000c`\r8\u0006\u00a2\u0006\u000c\n\u0004\u00083\u00105\u001a\u0004\u00086\u00107R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00109R\u001a\u0010=\u001a\u0008\u0012\u0004\u0012\u00020%0;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u0010<R\u0016\u0010?\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010>R\u0016\u0010A\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010>R\u0016\u0010C\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010>\u00a8\u0006D"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/g2;",
        "",
        "Lo0/g;",
        "currentPosition",
        "previousHandlePosition",
        "Landroidx/compose/ui/layout/j0;",
        "containerCoordinates",
        "",
        "isStartHandle",
        "Landroidx/compose/foundation/text/selection/w0;",
        "previousSelection",
        "Ljava/util/Comparator;",
        "",
        "Lkotlin/Comparator;",
        "selectableIdOrderingComparator",
        "<init>",
        "(JJLandroidx/compose/ui/layout/j0;ZLandroidx/compose/foundation/text/selection/w0;Ljava/util/Comparator;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "slot",
        "Landroidx/compose/foundation/text/selection/r;",
        "xPositionDirection",
        "yPositionDirection",
        "i",
        "(ILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;)I",
        "Landroidx/compose/foundation/text/selection/f2;",
        "b",
        "()Landroidx/compose/foundation/text/selection/f2;",
        "selectableId",
        "rawStartHandleOffset",
        "startXHandleDirection",
        "startYHandleDirection",
        "rawEndHandleOffset",
        "endXHandleDirection",
        "endYHandleDirection",
        "rawPreviousHandleOffset",
        "Landroidx/compose/ui/text/m4;",
        "textLayoutResult",
        "Landroidx/compose/foundation/text/selection/u0;",
        "a",
        "(JILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;ILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;ILandroidx/compose/ui/text/m4;)Landroidx/compose/foundation/text/selection/u0;",
        "J",
        "d",
        "()J",
        "e",
        "c",
        "Landroidx/compose/ui/layout/j0;",
        "()Landroidx/compose/ui/layout/j0;",
        "Z",
        "h",
        "()Z",
        "Landroidx/compose/foundation/text/selection/w0;",
        "f",
        "()Landroidx/compose/foundation/text/selection/w0;",
        "Ljava/util/Comparator;",
        "g",
        "()Ljava/util/Comparator;",
        "Landroidx/collection/e2;",
        "Landroidx/collection/e2;",
        "selectableIdToInfoListIndex",
        "",
        "Ljava/util/List;",
        "infoList",
        "I",
        "startSlot",
        "j",
        "endSlot",
        "k",
        "currentSlot",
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
.field public static final l:I = 0x8


# instance fields
.field private final a:J

.field private final b:J

.field private final c:Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Z

.field private final e:Landroidx/compose/foundation/text/selection/w0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/collection/e2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Ljava/util/List;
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

.field private i:I

.field private j:I

.field private k:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(JJLandroidx/compose/ui/layout/j0;ZLandroidx/compose/foundation/text/selection/w0;Ljava/util/Comparator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Landroidx/compose/ui/layout/j0;",
            "Z",
            "Landroidx/compose/foundation/text/selection/w0;",
            "Ljava/util/Comparator<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/foundation/text/selection/g2;->a:J

    .line 4
    iput-wide p3, p0, Landroidx/compose/foundation/text/selection/g2;->b:J

    .line 5
    iput-object p5, p0, Landroidx/compose/foundation/text/selection/g2;->c:Landroidx/compose/ui/layout/j0;

    .line 6
    iput-boolean p6, p0, Landroidx/compose/foundation/text/selection/g2;->d:Z

    .line 7
    iput-object p7, p0, Landroidx/compose/foundation/text/selection/g2;->e:Landroidx/compose/foundation/text/selection/w0;

    .line 8
    iput-object p8, p0, Landroidx/compose/foundation/text/selection/g2;->f:Ljava/util/Comparator;

    .line 9
    invoke-static {}, Landroidx/collection/y0;->j()Landroidx/collection/e2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/text/selection/g2;->g:Landroidx/collection/e2;

    .line 10
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/text/selection/g2;->h:Ljava/util/List;

    const/4 p1, -0x1

    .line 11
    iput p1, p0, Landroidx/compose/foundation/text/selection/g2;->i:I

    .line 12
    iput p1, p0, Landroidx/compose/foundation/text/selection/g2;->j:I

    .line 13
    iput p1, p0, Landroidx/compose/foundation/text/selection/g2;->k:I

    return-void
.end method

.method public synthetic constructor <init>(JJLandroidx/compose/ui/layout/j0;ZLandroidx/compose/foundation/text/selection/w0;Ljava/util/Comparator;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p8}, Landroidx/compose/foundation/text/selection/g2;-><init>(JJLandroidx/compose/ui/layout/j0;ZLandroidx/compose/foundation/text/selection/w0;Ljava/util/Comparator;)V

    return-void
.end method

.method private final i(ILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p2, p3}, Landroidx/compose/foundation/text/selection/i2;->e(Landroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;)Landroidx/compose/foundation/text/selection/r;

    .line 8
    move-result-object p2

    .line 9
    sget-object p3, Landroidx/compose/foundation/text/selection/g2$a;->a:[I

    .line 11
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result p2

    .line 15
    aget p2, p3, p2

    .line 17
    const/4 p3, 0x1

    .line 18
    if-eq p2, p3, :cond_3

    .line 20
    const/4 p3, 0x2

    .line 21
    if-eq p2, p3, :cond_2

    .line 23
    const/4 p3, 0x3

    .line 24
    if-ne p2, p3, :cond_1

    .line 26
    :goto_0
    return p1

    .line 27
    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 29
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 32
    throw p1

    .line 33
    :cond_2
    iget p1, p0, Landroidx/compose/foundation/text/selection/g2;->k:I

    .line 35
    return p1

    .line 36
    :cond_3
    iget p1, p0, Landroidx/compose/foundation/text/selection/g2;->k:I

    .line 38
    sub-int/2addr p1, p3

    .line 39
    return p1
.end method


# virtual methods
.method public final a(JILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;ILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;ILandroidx/compose/ui/text/m4;)Landroidx/compose/foundation/text/selection/u0;
    .locals 9
    .param p4    # Landroidx/compose/foundation/text/selection/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/text/selection/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/text/selection/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/selection/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/selection/g2;->k:I

    .line 3
    add-int/lit8 v0, v0, 0x2

    .line 5
    iput v0, p0, Landroidx/compose/foundation/text/selection/g2;->k:I

    .line 7
    new-instance v1, Landroidx/compose/foundation/text/selection/u0;

    .line 9
    iget v4, p0, Landroidx/compose/foundation/text/selection/g2;->k:I

    .line 11
    move-wide v2, p1

    .line 12
    move v5, p3

    .line 13
    move v6, p6

    .line 14
    move/from16 v7, p9

    .line 16
    move-object/from16 v8, p10

    .line 18
    invoke-direct/range {v1 .. v8}, Landroidx/compose/foundation/text/selection/u0;-><init>(JIIIILandroidx/compose/ui/text/m4;)V

    .line 21
    iget p3, p0, Landroidx/compose/foundation/text/selection/g2;->i:I

    .line 23
    invoke-direct {p0, p3, p4, p5}, Landroidx/compose/foundation/text/selection/g2;->i(ILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;)I

    .line 26
    move-result p3

    .line 27
    iput p3, p0, Landroidx/compose/foundation/text/selection/g2;->i:I

    .line 29
    iget p3, p0, Landroidx/compose/foundation/text/selection/g2;->j:I

    .line 31
    move-object/from16 p4, p7

    .line 33
    move-object/from16 p5, p8

    .line 35
    invoke-direct {p0, p3, p4, p5}, Landroidx/compose/foundation/text/selection/g2;->i(ILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;)I

    .line 38
    move-result p3

    .line 39
    iput p3, p0, Landroidx/compose/foundation/text/selection/g2;->j:I

    .line 41
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/g2;->g:Landroidx/collection/e2;

    .line 43
    iget-object p4, p0, Landroidx/compose/foundation/text/selection/g2;->h:Ljava/util/List;

    .line 45
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 48
    move-result p4

    .line 49
    invoke-virtual {p3, p1, p2, p4}, Landroidx/collection/e2;->k0(JI)V

    .line 52
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/g2;->h:Ljava/util/List;

    .line 54
    check-cast p1, Ljava/util/Collection;

    .line 56
    invoke-interface {p1, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 59
    return-object v1
.end method

.method public final b()Landroidx/compose/foundation/text/selection/f2;
    .locals 11
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/selection/g2;->k:I

    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/g2;->h:Ljava/util/List;

    .line 7
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_5

    .line 13
    const/4 v3, -0x1

    .line 14
    if-eq v2, v1, :cond_2

    .line 16
    new-instance v4, Landroidx/compose/foundation/text/selection/x;

    .line 18
    iget-object v5, p0, Landroidx/compose/foundation/text/selection/g2;->g:Landroidx/collection/e2;

    .line 20
    iget-object v6, p0, Landroidx/compose/foundation/text/selection/g2;->h:Ljava/util/List;

    .line 22
    iget v1, p0, Landroidx/compose/foundation/text/selection/g2;->i:I

    .line 24
    if-ne v1, v3, :cond_0

    .line 26
    move v7, v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v7, v1

    .line 29
    :goto_0
    iget v1, p0, Landroidx/compose/foundation/text/selection/g2;->j:I

    .line 31
    if-ne v1, v3, :cond_1

    .line 33
    move v8, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v8, v1

    .line 36
    :goto_1
    iget-boolean v9, p0, Landroidx/compose/foundation/text/selection/g2;->d:Z

    .line 38
    iget-object v10, p0, Landroidx/compose/foundation/text/selection/g2;->e:Landroidx/compose/foundation/text/selection/w0;

    .line 40
    invoke-direct/range {v4 .. v10}, Landroidx/compose/foundation/text/selection/x;-><init>(Landroidx/collection/x0;Ljava/util/List;IIZLandroidx/compose/foundation/text/selection/w0;)V

    .line 43
    return-object v4

    .line 44
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/g2;->h:Ljava/util/List;

    .line 46
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->m5(Ljava/util/List;)Ljava/lang/Object;

    .line 49
    move-result-object v1

    .line 50
    move-object v9, v1

    .line 51
    check-cast v9, Landroidx/compose/foundation/text/selection/u0;

    .line 53
    iget v1, p0, Landroidx/compose/foundation/text/selection/g2;->i:I

    .line 55
    if-ne v1, v3, :cond_3

    .line 57
    move v6, v0

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    move v6, v1

    .line 60
    :goto_2
    iget v1, p0, Landroidx/compose/foundation/text/selection/g2;->j:I

    .line 62
    if-ne v1, v3, :cond_4

    .line 64
    move v7, v0

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    move v7, v1

    .line 67
    :goto_3
    iget-object v8, p0, Landroidx/compose/foundation/text/selection/g2;->e:Landroidx/compose/foundation/text/selection/w0;

    .line 69
    iget-boolean v5, p0, Landroidx/compose/foundation/text/selection/g2;->d:Z

    .line 71
    new-instance v4, Landroidx/compose/foundation/text/selection/i4;

    .line 73
    invoke-direct/range {v4 .. v9}, Landroidx/compose/foundation/text/selection/i4;-><init>(ZIILandroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;)V

    .line 76
    return-object v4

    .line 77
    :cond_5
    const/4 v0, 0x0

    .line 78
    return-object v0
.end method

.method public final c()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/g2;->c:Landroidx/compose/ui/layout/j0;

    .line 3
    return-object v0
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/selection/g2;->a:J

    .line 3
    return-wide v0
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/selection/g2;->b:J

    .line 3
    return-wide v0
.end method

.method public final f()Landroidx/compose/foundation/text/selection/w0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/g2;->e:Landroidx/compose/foundation/text/selection/w0;

    .line 3
    return-object v0
.end method

.method public final g()Ljava/util/Comparator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Comparator<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/g2;->f:Ljava/util/Comparator;

    .line 3
    return-object v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/g2;->d:Z

    .line 3
    return v0
.end method

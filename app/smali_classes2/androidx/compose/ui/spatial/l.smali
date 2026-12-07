.class public final Landroidx/compose/ui/spatial/l;
.super Ljava/lang/Object;
.source "RelativeLayoutBounds.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRelativeLayoutBounds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RelativeLayoutBounds.kt\nandroidx/compose/ui/spatial/RelativeLayoutBounds\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 RectList.kt\nandroidx/compose/ui/spatial/RectList\n*L\n1#1,306:1\n1137#2:307\n1139#2:308\n1137#2:311\n1139#2:312\n1137#2:315\n1137#2:316\n1139#2:317\n1139#2:318\n1137#2:319\n1139#2:320\n1137#2:321\n1139#2:322\n1137#2:323\n1139#2:324\n1137#2:325\n1139#2:326\n1137#2:327\n1139#2:328\n1137#2:329\n1139#2:330\n1160#2,2:347\n1137#2:351\n1139#2:353\n1137#2:355\n1139#2:357\n1072#2:359\n1137#2:363\n1139#2:364\n1137#2:365\n1139#2:366\n1137#2:367\n1139#2:368\n1137#2:369\n1139#2:370\n1137#2,3:371\n1137#2:374\n1139#2:375\n32#3:309\n32#3:313\n80#4:310\n80#4:314\n782#5,16:331\n798#5,2:349\n800#5:352\n801#5:354\n802#5:356\n803#5:358\n806#5,3:360\n*S KotlinDebug\n*F\n+ 1 RelativeLayoutBounds.kt\nandroidx/compose/ui/spatial/RelativeLayoutBounds\n*L\n58#1:307\n59#1:308\n68#1:311\n69#1:312\n76#1:315\n77#1:316\n84#1:317\n85#1:318\n94#1:319\n95#1:320\n96#1:321\n97#1:322\n104#1:323\n105#1:324\n106#1:325\n107#1:326\n134#1:327\n135#1:328\n136#1:329\n137#1:330\n174#1:347,2\n174#1:351\n174#1:353\n174#1:355\n174#1:357\n174#1:359\n197#1:363\n198#1:364\n199#1:365\n200#1:366\n216#1:367\n219#1:368\n222#1:369\n225#1:370\n248#1:371,3\n273#1:374\n274#1:375\n60#1:309\n70#1:313\n60#1:310\n70#1:314\n174#1:331,16\n174#1:349,2\n174#1:352\n174#1:354\n174#1:356\n174#1:358\n174#1:360,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0010\u000b\n\u0002\u0008\u001a\u0008\u0007\u0018\u00002\u00020\u0001BC\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J-\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\"\u0010#J\u001a\u0010&\u001a\u00020%2\u0008\u0010$\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010*R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010*R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010*R\u0014\u0010\u0008\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010*R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0011\u00101\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u0008/\u00100R\u0011\u00103\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u00082\u00100R\u0011\u00105\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u00084\u00100R\u0011\u00107\u001a\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\u00086\u0010)R\u0011\u00109\u001a\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\u00088\u0010)R\u0011\u0010;\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010:R\u0011\u0010=\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008<\u0010:R\u0011\u0010>\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008-\u0010:\u00a8\u0006?"
    }
    d2 = {
        "Landroidx/compose/ui/spatial/l;",
        "",
        "",
        "topLeft",
        "bottomRight",
        "Landroidx/compose/ui/unit/r;",
        "windowOffset",
        "screenOffset",
        "windowSize",
        "Landroidx/compose/ui/graphics/v3;",
        "viewToWindowMatrix",
        "Landroidx/compose/ui/node/j;",
        "node",
        "<init>",
        "(JJJJJ[FLandroidx/compose/ui/node/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "Landroidx/compose/ui/unit/t;",
        "a",
        "()Ljava/util/List;",
        "viewport",
        "",
        "b",
        "(Landroidx/compose/ui/spatial/l;)F",
        "",
        "left",
        "top",
        "right",
        "bottom",
        "c",
        "(IIII)F",
        "d",
        "()F",
        "topLeftInset",
        "bottomRightInset",
        "e",
        "(JJ)F",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "J",
        "f",
        "[F",
        "g",
        "Landroidx/compose/ui/node/j;",
        "j",
        "()J",
        "positionInRoot",
        "l",
        "positionInWindow",
        "k",
        "positionInScreen",
        "m",
        "width",
        "i",
        "height",
        "()Landroidx/compose/ui/unit/t;",
        "boundsInRoot",
        "h",
        "boundsInWindow",
        "boundsInScreen",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRelativeLayoutBounds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RelativeLayoutBounds.kt\nandroidx/compose/ui/spatial/RelativeLayoutBounds\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 RectList.kt\nandroidx/compose/ui/spatial/RectList\n*L\n1#1,306:1\n1137#2:307\n1139#2:308\n1137#2:311\n1139#2:312\n1137#2:315\n1137#2:316\n1139#2:317\n1139#2:318\n1137#2:319\n1139#2:320\n1137#2:321\n1139#2:322\n1137#2:323\n1139#2:324\n1137#2:325\n1139#2:326\n1137#2:327\n1139#2:328\n1137#2:329\n1139#2:330\n1160#2,2:347\n1137#2:351\n1139#2:353\n1137#2:355\n1139#2:357\n1072#2:359\n1137#2:363\n1139#2:364\n1137#2:365\n1139#2:366\n1137#2:367\n1139#2:368\n1137#2:369\n1139#2:370\n1137#2,3:371\n1137#2:374\n1139#2:375\n32#3:309\n32#3:313\n80#4:310\n80#4:314\n782#5,16:331\n798#5,2:349\n800#5:352\n801#5:354\n802#5:356\n803#5:358\n806#5,3:360\n*S KotlinDebug\n*F\n+ 1 RelativeLayoutBounds.kt\nandroidx/compose/ui/spatial/RelativeLayoutBounds\n*L\n58#1:307\n59#1:308\n68#1:311\n69#1:312\n76#1:315\n77#1:316\n84#1:317\n85#1:318\n94#1:319\n95#1:320\n96#1:321\n97#1:322\n104#1:323\n105#1:324\n106#1:325\n107#1:326\n134#1:327\n135#1:328\n136#1:329\n137#1:330\n174#1:347,2\n174#1:351\n174#1:353\n174#1:355\n174#1:357\n174#1:359\n197#1:363\n198#1:364\n199#1:365\n200#1:366\n216#1:367\n219#1:368\n222#1:369\n225#1:370\n248#1:371,3\n273#1:374\n274#1:375\n60#1:309\n70#1:313\n60#1:310\n70#1:314\n174#1:331,16\n174#1:349,2\n174#1:352\n174#1:354\n174#1:356\n174#1:358\n174#1:360,3\n*E\n"
    }
.end annotation


# static fields
.field public static final h:I = 0x8


# instance fields
.field private final a:J

.field private final b:J

.field private final c:J

.field private final d:J

.field private final e:J

.field private final f:[F
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Landroidx/compose/ui/node/j;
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

.method private constructor <init>(JJJJJ[FLandroidx/compose/ui/node/j;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 4
    iput-wide p3, p0, Landroidx/compose/ui/spatial/l;->b:J

    .line 5
    iput-wide p5, p0, Landroidx/compose/ui/spatial/l;->c:J

    .line 6
    iput-wide p7, p0, Landroidx/compose/ui/spatial/l;->d:J

    .line 7
    iput-wide p9, p0, Landroidx/compose/ui/spatial/l;->e:J

    .line 8
    iput-object p11, p0, Landroidx/compose/ui/spatial/l;->f:[F

    .line 9
    iput-object p12, p0, Landroidx/compose/ui/spatial/l;->g:Landroidx/compose/ui/node/j;

    return-void
.end method

.method public synthetic constructor <init>(JJJJJ[FLandroidx/compose/ui/node/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p12}, Landroidx/compose/ui/spatial/l;-><init>(JJJJJ[FLandroidx/compose/ui/node/j;)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/unit/t;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/spatial/l;->g:Landroidx/compose/ui/node/j;

    .line 5
    invoke-static {v1}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->m0()Landroidx/compose/ui/spatial/j;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, v0, Landroidx/compose/ui/spatial/l;->g:Landroidx/compose/ui/node/j;

    .line 15
    invoke-static {v2}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->Z()I

    .line 22
    move-result v2

    .line 23
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/j;->f()Landroidx/compose/ui/spatial/e;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3, v2}, Landroidx/compose/ui/spatial/e;->q(I)I

    .line 30
    move-result v4

    .line 31
    if-gez v4, :cond_0

    .line 33
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 35
    return-object v1

    .line 36
    :cond_0
    invoke-static {}, Lkotlin/collections/CollectionsKt;->j()Ljava/util/List;

    .line 39
    move-result-object v5

    .line 40
    iget-object v6, v3, Landroidx/compose/ui/spatial/e;->a:[J

    .line 42
    iget v3, v3, Landroidx/compose/ui/spatial/e;->c:I

    .line 44
    aget-wide v7, v6, v4

    .line 46
    add-int/lit8 v9, v4, 0x1

    .line 48
    aget-wide v9, v6, v9

    .line 50
    const/4 v11, 0x0

    .line 51
    :goto_0
    array-length v12, v6

    .line 52
    add-int/lit8 v12, v12, -0x2

    .line 54
    if-ge v11, v12, :cond_4

    .line 56
    if-ge v11, v3, :cond_4

    .line 58
    if-ne v11, v4, :cond_1

    .line 60
    add-int/lit8 v11, v11, 0x3

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    aget-wide v12, v6, v11

    .line 65
    add-int/lit8 v14, v11, 0x1

    .line 67
    aget-wide v14, v6, v14

    .line 69
    sub-long v16, v9, v12

    .line 71
    const-wide v18, 0x100000001L

    .line 76
    sub-long v16, v16, v18

    .line 78
    sub-long v20, v14, v7

    .line 80
    sub-long v20, v20, v18

    .line 82
    or-long v16, v16, v20

    .line 84
    const-wide v18, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 89
    and-long v16, v16, v18

    .line 91
    const-wide/16 v18, 0x0

    .line 93
    cmp-long v16, v16, v18

    .line 95
    if-nez v16, :cond_2

    .line 97
    const/16 v16, 0x20

    .line 99
    move/from16 v18, v3

    .line 101
    move/from16 v17, v4

    .line 103
    shr-long v3, v12, v16

    .line 105
    long-to-int v3, v3

    .line 106
    long-to-int v4, v12

    .line 107
    shr-long v12, v14, v16

    .line 109
    long-to-int v12, v12

    .line 110
    long-to-int v13, v14

    .line 111
    add-int/lit8 v14, v11, 0x2

    .line 113
    aget-wide v14, v6, v14

    .line 115
    long-to-int v14, v14

    .line 116
    const v15, 0x1ffffff

    .line 119
    and-int/2addr v14, v15

    .line 120
    invoke-virtual {v1, v2, v14}, Landroidx/compose/ui/spatial/j;->p(II)Z

    .line 123
    move-result v14

    .line 124
    if-eqz v14, :cond_3

    .line 126
    new-instance v14, Landroidx/compose/ui/unit/t;

    .line 128
    invoke-direct {v14, v3, v4, v12, v13}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 131
    move-object v3, v5

    .line 132
    check-cast v3, Lkotlin/collections/builders/ListBuilder;

    .line 134
    invoke-virtual {v3, v14}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 137
    goto :goto_1

    .line 138
    :cond_2
    move/from16 v18, v3

    .line 140
    move/from16 v17, v4

    .line 142
    :cond_3
    :goto_1
    add-int/lit8 v11, v11, 0x3

    .line 144
    move/from16 v4, v17

    .line 146
    move/from16 v3, v18

    .line 148
    goto :goto_0

    .line 149
    :cond_4
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->b(Ljava/util/List;)Ljava/util/List;

    .line 152
    move-result-object v1

    .line 153
    return-object v1
.end method

.method public final b(Landroidx/compose/ui/spatial/l;)F
    .locals 7
    .param p1    # Landroidx/compose/ui/spatial/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-wide v0, p1, Landroidx/compose/ui/spatial/l;->a:J

    .line 3
    iget-wide v2, p1, Landroidx/compose/ui/spatial/l;->b:J

    .line 5
    const/16 p1, 0x20

    .line 7
    shr-long v4, v0, p1

    .line 9
    long-to-int v4, v4

    .line 10
    long-to-int v0, v0

    .line 11
    shr-long v5, v2, p1

    .line 13
    long-to-int p1, v5

    .line 14
    long-to-int v1, v2

    .line 15
    invoke-virtual {p0, v4, v0, p1, v1}, Landroidx/compose/ui/spatial/l;->c(IIII)F

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public final c(IIII)F
    .locals 8

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 3
    const/16 v2, 0x20

    .line 5
    shr-long/2addr v0, v2

    .line 6
    long-to-int v0, v0

    .line 7
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 10
    move-result v1

    .line 11
    invoke-static {v1, p3}, Ljava/lang/Math;->min(II)I

    .line 14
    move-result v1

    .line 15
    iget-wide v3, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 17
    long-to-int v3, v3

    .line 18
    invoke-static {v3, p2}, Ljava/lang/Math;->max(II)I

    .line 21
    move-result v4

    .line 22
    invoke-static {v4, p4}, Ljava/lang/Math;->min(II)I

    .line 25
    move-result v4

    .line 26
    iget-wide v5, p0, Landroidx/compose/ui/spatial/l;->b:J

    .line 28
    shr-long/2addr v5, v2

    .line 29
    long-to-int v2, v5

    .line 30
    invoke-static {v2, p3}, Ljava/lang/Math;->min(II)I

    .line 33
    move-result v5

    .line 34
    invoke-static {v5, p1}, Ljava/lang/Math;->max(II)I

    .line 37
    move-result v5

    .line 38
    iget-wide v6, p0, Landroidx/compose/ui/spatial/l;->b:J

    .line 40
    long-to-int v6, v6

    .line 41
    invoke-static {v6, p4}, Ljava/lang/Math;->min(II)I

    .line 44
    move-result v7

    .line 45
    invoke-static {v7, p2}, Ljava/lang/Math;->max(II)I

    .line 48
    move-result v7

    .line 49
    sub-int/2addr p3, p1

    .line 50
    sub-int/2addr p4, p2

    .line 51
    mul-int/2addr p4, p3

    .line 52
    sub-int/2addr v2, v0

    .line 53
    sub-int/2addr v6, v3

    .line 54
    mul-int/2addr v6, v2

    .line 55
    sub-int/2addr v5, v1

    .line 56
    sub-int/2addr v7, v4

    .line 57
    mul-int/2addr v7, v5

    .line 58
    const/4 p1, 0x0

    .line 59
    invoke-static {v7, p1}, Ljava/lang/Math;->max(II)I

    .line 62
    move-result p1

    .line 63
    invoke-static {p4, v6}, Ljava/lang/Math;->min(II)I

    .line 66
    move-result p2

    .line 67
    int-to-float p1, p1

    .line 68
    int-to-float p2, p2

    .line 69
    div-float/2addr p1, p2

    .line 70
    return p1
.end method

.method public final d()F
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->e:J

    .line 3
    const/16 v2, 0x20

    .line 5
    shr-long v2, v0, v2

    .line 7
    long-to-int v2, v2

    .line 8
    long-to-int v0, v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v1, v1, v2, v0}, Landroidx/compose/ui/spatial/l;->c(IIII)F

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public final e(JJ)F
    .locals 10

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->e:J

    .line 3
    iget-wide v2, p0, Landroidx/compose/ui/spatial/l;->c:J

    .line 5
    const/16 v4, 0x20

    .line 7
    shr-long v5, v2, v4

    .line 9
    long-to-int v5, v5

    .line 10
    const-wide v6, 0xffffffffL

    .line 15
    and-long/2addr v2, v6

    .line 16
    long-to-int v2, v2

    .line 17
    shr-long v8, p1, v4

    .line 19
    long-to-int v3, v8

    .line 20
    add-int/2addr v3, v5

    .line 21
    and-long/2addr p1, v6

    .line 22
    long-to-int p1, p1

    .line 23
    add-int/2addr p1, v2

    .line 24
    shr-long v8, v0, v4

    .line 26
    long-to-int p2, v8

    .line 27
    add-int/2addr v5, p2

    .line 28
    shr-long v8, p3, v4

    .line 30
    long-to-int p2, v8

    .line 31
    sub-int/2addr v5, p2

    .line 32
    long-to-int p2, v0

    .line 33
    add-int/2addr v2, p2

    .line 34
    and-long p2, p3, v6

    .line 36
    long-to-int p2, p2

    .line 37
    sub-int/2addr v2, p2

    .line 38
    invoke-virtual {p0, v3, p1, v5, v2}, Landroidx/compose/ui/spatial/l;->c(IIII)F

    .line 41
    move-result p1

    .line 42
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_c

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Landroidx/compose/ui/spatial/l;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_2

    .line 17
    :cond_1
    check-cast p1, Landroidx/compose/ui/spatial/l;

    .line 19
    iget-wide v2, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 21
    iget-wide v4, p1, Landroidx/compose/ui/spatial/l;->a:J

    .line 23
    cmp-long v2, v2, v4

    .line 25
    if-eqz v2, :cond_2

    .line 27
    return v1

    .line 28
    :cond_2
    iget-wide v2, p0, Landroidx/compose/ui/spatial/l;->b:J

    .line 30
    iget-wide v4, p1, Landroidx/compose/ui/spatial/l;->b:J

    .line 32
    cmp-long v2, v2, v4

    .line 34
    if-eqz v2, :cond_3

    .line 36
    return v1

    .line 37
    :cond_3
    iget-wide v2, p0, Landroidx/compose/ui/spatial/l;->e:J

    .line 39
    iget-wide v4, p1, Landroidx/compose/ui/spatial/l;->e:J

    .line 41
    cmp-long v2, v2, v4

    .line 43
    if-eqz v2, :cond_4

    .line 45
    return v1

    .line 46
    :cond_4
    iget-wide v2, p0, Landroidx/compose/ui/spatial/l;->c:J

    .line 48
    iget-wide v4, p1, Landroidx/compose/ui/spatial/l;->c:J

    .line 50
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_5

    .line 56
    return v1

    .line 57
    :cond_5
    iget-wide v2, p0, Landroidx/compose/ui/spatial/l;->d:J

    .line 59
    iget-wide v4, p1, Landroidx/compose/ui/spatial/l;->d:J

    .line 61
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_6

    .line 67
    return v1

    .line 68
    :cond_6
    iget-object v2, p0, Landroidx/compose/ui/spatial/l;->f:[F

    .line 70
    iget-object v3, p1, Landroidx/compose/ui/spatial/l;->f:[F

    .line 72
    if-nez v2, :cond_8

    .line 74
    if-nez v3, :cond_7

    .line 76
    move v2, v0

    .line 77
    goto :goto_1

    .line 78
    :cond_7
    :goto_0
    move v2, v1

    .line 79
    goto :goto_1

    .line 80
    :cond_8
    if-nez v3, :cond_9

    .line 82
    goto :goto_0

    .line 83
    :cond_9
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    move-result v2

    .line 87
    :goto_1
    if-nez v2, :cond_a

    .line 89
    return v1

    .line 90
    :cond_a
    iget-object v2, p0, Landroidx/compose/ui/spatial/l;->g:Landroidx/compose/ui/node/j;

    .line 92
    iget-object p1, p1, Landroidx/compose/ui/spatial/l;->g:Landroidx/compose/ui/node/j;

    .line 94
    invoke-static {v2, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    move-result p1

    .line 98
    if-nez p1, :cond_b

    .line 100
    return v1

    .line 101
    :cond_b
    return v0

    .line 102
    :cond_c
    :goto_2
    return v1
.end method

.method public final f()Landroidx/compose/ui/unit/t;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 3
    const/16 v2, 0x20

    .line 5
    shr-long v3, v0, v2

    .line 7
    long-to-int v3, v3

    .line 8
    long-to-int v0, v0

    .line 9
    iget-wide v4, p0, Landroidx/compose/ui/spatial/l;->b:J

    .line 11
    shr-long v1, v4, v2

    .line 13
    long-to-int v1, v1

    .line 14
    long-to-int v2, v4

    .line 15
    new-instance v4, Landroidx/compose/ui/unit/t;

    .line 17
    invoke-direct {v4, v3, v0, v1, v2}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 20
    return-object v4
.end method

.method public final g()Landroidx/compose/ui/unit/t;
    .locals 12
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/l;->f:[F

    .line 3
    const-wide v1, 0xffffffffL

    .line 8
    const/16 v3, 0x20

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {p0}, Landroidx/compose/ui/spatial/l;->h()Landroidx/compose/ui/unit/t;

    .line 15
    move-result-object v0

    .line 16
    iget-wide v4, p0, Landroidx/compose/ui/spatial/l;->c:J

    .line 18
    new-instance v6, Landroidx/compose/ui/unit/t;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/unit/t;->t()I

    .line 23
    move-result v7

    .line 24
    shr-long v8, v4, v3

    .line 26
    long-to-int v3, v8

    .line 27
    add-int/2addr v7, v3

    .line 28
    invoke-virtual {v0}, Landroidx/compose/ui/unit/t;->B()I

    .line 31
    move-result v8

    .line 32
    and-long/2addr v1, v4

    .line 33
    long-to-int v1, v1

    .line 34
    add-int/2addr v8, v1

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/unit/t;->x()I

    .line 38
    move-result v2

    .line 39
    add-int/2addr v2, v3

    .line 40
    invoke-virtual {v0}, Landroidx/compose/ui/unit/t;->j()I

    .line 43
    move-result v0

    .line 44
    add-int/2addr v0, v1

    .line 45
    invoke-direct {v6, v7, v8, v2, v0}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 48
    return-object v6

    .line 49
    :cond_0
    iget-wide v4, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 51
    shr-long v6, v4, v3

    .line 53
    long-to-int v0, v6

    .line 54
    long-to-int v4, v4

    .line 55
    iget-wide v5, p0, Landroidx/compose/ui/spatial/l;->b:J

    .line 57
    shr-long v7, v5, v3

    .line 59
    long-to-int v7, v7

    .line 60
    long-to-int v5, v5

    .line 61
    iget-wide v8, p0, Landroidx/compose/ui/spatial/l;->d:J

    .line 63
    shr-long v10, v8, v3

    .line 65
    long-to-int v3, v10

    .line 66
    and-long/2addr v1, v8

    .line 67
    long-to-int v1, v1

    .line 68
    new-instance v2, Landroidx/compose/ui/unit/t;

    .line 70
    add-int/2addr v0, v3

    .line 71
    add-int/2addr v4, v1

    .line 72
    add-int/2addr v7, v3

    .line 73
    add-int/2addr v5, v1

    .line 74
    invoke-direct {v2, v0, v4, v7, v5}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 77
    return-object v2
.end method

.method public final h()Landroidx/compose/ui/unit/t;
    .locals 12
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 3
    const/16 v2, 0x20

    .line 5
    shr-long v3, v0, v2

    .line 7
    long-to-int v3, v3

    .line 8
    long-to-int v0, v0

    .line 9
    iget-wide v4, p0, Landroidx/compose/ui/spatial/l;->b:J

    .line 11
    shr-long v6, v4, v2

    .line 13
    long-to-int v1, v6

    .line 14
    long-to-int v4, v4

    .line 15
    iget-object v5, p0, Landroidx/compose/ui/spatial/l;->f:[F

    .line 17
    if-eqz v5, :cond_0

    .line 19
    new-instance v2, Lo0/j;

    .line 21
    int-to-float v3, v3

    .line 22
    int-to-float v0, v0

    .line 23
    int-to-float v1, v1

    .line 24
    int-to-float v4, v4

    .line 25
    invoke-direct {v2, v3, v0, v1, v4}, Lo0/j;-><init>(FFFF)V

    .line 28
    invoke-static {v5, v2}, Landroidx/compose/ui/graphics/v3;->k([FLo0/j;)Lo0/j;

    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Landroidx/compose/ui/unit/u;->e(Lo0/j;)Landroidx/compose/ui/unit/t;

    .line 35
    move-result-object v0

    .line 36
    return-object v0

    .line 37
    :cond_0
    iget-wide v5, p0, Landroidx/compose/ui/spatial/l;->d:J

    .line 39
    shr-long v7, v5, v2

    .line 41
    long-to-int v7, v7

    .line 42
    iget-wide v8, p0, Landroidx/compose/ui/spatial/l;->c:J

    .line 44
    shr-long v10, v8, v2

    .line 46
    long-to-int v2, v10

    .line 47
    sub-int/2addr v7, v2

    .line 48
    const-wide v10, 0xffffffffL

    .line 53
    and-long/2addr v5, v10

    .line 54
    long-to-int v2, v5

    .line 55
    and-long v5, v8, v10

    .line 57
    long-to-int v5, v5

    .line 58
    sub-int/2addr v2, v5

    .line 59
    new-instance v5, Landroidx/compose/ui/unit/t;

    .line 61
    add-int/2addr v3, v7

    .line 62
    add-int/2addr v0, v2

    .line 63
    add-int/2addr v1, v7

    .line 64
    add-int/2addr v4, v2

    .line 65
    invoke-direct {v5, v3, v0, v1, v4}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 68
    return-object v5
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Landroidx/compose/ui/spatial/l;->b:J

    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Landroidx/compose/ui/spatial/l;->e:J

    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 21
    move-result v0

    .line 22
    iget-wide v2, p0, Landroidx/compose/ui/spatial/l;->c:J

    .line 24
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 27
    move-result v0

    .line 28
    iget-wide v2, p0, Landroidx/compose/ui/spatial/l;->d:J

    .line 30
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 33
    move-result v0

    .line 34
    iget-object v2, p0, Landroidx/compose/ui/spatial/l;->f:[F

    .line 36
    if-eqz v2, :cond_0

    .line 38
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([F)I

    .line 41
    move-result v2

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v2, 0x0

    .line 44
    :goto_0
    add-int/2addr v0, v2

    .line 45
    mul-int/2addr v0, v1

    .line 46
    iget-object v1, p0, Landroidx/compose/ui/spatial/l;->g:Landroidx/compose/ui/node/j;

    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 51
    move-result v1

    .line 52
    add-int/2addr v1, v0

    .line 53
    return v1
.end method

.method public final i()I
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 3
    long-to-int v0, v0

    .line 4
    iget-wide v1, p0, Landroidx/compose/ui/spatial/l;->b:J

    .line 6
    long-to-int v1, v1

    .line 7
    sub-int/2addr v1, v0

    .line 8
    return v1
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 3
    return-wide v0
.end method

.method public final k()J
    .locals 10

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->d:J

    .line 3
    const/16 v2, 0x20

    .line 5
    shr-long v3, v0, v2

    .line 7
    long-to-int v3, v3

    .line 8
    const-wide v4, 0xffffffffL

    .line 13
    and-long/2addr v0, v4

    .line 14
    long-to-int v0, v0

    .line 15
    iget-wide v6, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 17
    shr-long v8, v6, v2

    .line 19
    long-to-int v1, v8

    .line 20
    long-to-int v6, v6

    .line 21
    add-int/2addr v1, v3

    .line 22
    add-int/2addr v6, v0

    .line 23
    int-to-long v0, v1

    .line 24
    shl-long/2addr v0, v2

    .line 25
    int-to-long v2, v6

    .line 26
    and-long/2addr v2, v4

    .line 27
    or-long/2addr v0, v2

    .line 28
    return-wide v0
.end method

.method public final l()J
    .locals 10

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->d:J

    .line 3
    const/16 v2, 0x20

    .line 5
    shr-long v3, v0, v2

    .line 7
    long-to-int v3, v3

    .line 8
    iget-wide v4, p0, Landroidx/compose/ui/spatial/l;->c:J

    .line 10
    shr-long v6, v4, v2

    .line 12
    long-to-int v6, v6

    .line 13
    sub-int/2addr v3, v6

    .line 14
    const-wide v6, 0xffffffffL

    .line 19
    and-long/2addr v0, v6

    .line 20
    long-to-int v0, v0

    .line 21
    and-long/2addr v4, v6

    .line 22
    long-to-int v1, v4

    .line 23
    sub-int/2addr v0, v1

    .line 24
    iget-wide v4, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 26
    shr-long v8, v4, v2

    .line 28
    long-to-int v1, v8

    .line 29
    long-to-int v4, v4

    .line 30
    add-int/2addr v1, v3

    .line 31
    add-int/2addr v4, v0

    .line 32
    int-to-long v0, v1

    .line 33
    shl-long/2addr v0, v2

    .line 34
    int-to-long v2, v4

    .line 35
    and-long/2addr v2, v6

    .line 36
    or-long/2addr v0, v2

    .line 37
    return-wide v0
.end method

.method public final m()I
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/l;->a:J

    .line 3
    const/16 v2, 0x20

    .line 5
    shr-long/2addr v0, v2

    .line 6
    long-to-int v0, v0

    .line 7
    iget-wide v3, p0, Landroidx/compose/ui/spatial/l;->b:J

    .line 9
    shr-long v1, v3, v2

    .line 11
    long-to-int v1, v1

    .line 12
    sub-int/2addr v1, v0

    .line 13
    return v1
.end method

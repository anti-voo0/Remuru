.class public final Landroidx/compose/foundation/text/selection/i3;
.super Ljava/lang/Object;
.source "SelectionManager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/selection/i3$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManagerKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt\n*L\n1#1,1372:1\n35#2,3:1373\n39#2:1396\n30#3:1376\n30#3:1380\n30#3:1402\n53#4,3:1377\n53#4,3:1381\n60#4:1385\n70#4:1388\n60#4:1391\n70#4:1394\n60#4:1398\n85#4:1401\n53#4,3:1403\n60#4:1407\n70#4:1410\n65#5:1384\n69#5:1387\n65#5:1390\n69#5:1393\n65#5:1397\n65#5:1406\n69#5:1409\n23#6:1386\n23#6:1389\n23#6:1392\n23#6:1395\n23#6:1399\n23#6:1408\n54#7:1400\n190#8,7:1411\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManagerKt\n*L\n1246#1:1373,3\n1246#1:1396\n1269#1:1376\n1270#1:1380\n1357#1:1402\n1269#1:1377,3\n1270#1:1381,3\n1276#1:1385\n1277#1:1388\n1278#1:1391\n1279#1:1394\n1313#1:1398\n1345#1:1401\n1357#1:1403,3\n1371#1:1407\n1371#1:1410\n1276#1:1384\n1277#1:1387\n1278#1:1390\n1279#1:1393\n1313#1:1397\n1371#1:1406\n1371#1:1409\n1276#1:1386\n1277#1:1389\n1278#1:1392\n1279#1:1395\n1313#1:1399\n1371#1:1408\n1345#1:1400\n1210#1:1411,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u001a%\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a,\u0010\u000c\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u000b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a%\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\u0008\u0000\u0010\u000e*\u0008\u0012\u0004\u0012\u00028\u00000\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a1\u0010\u0018\u001a\u00020\u00172\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00000\u00120\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0001\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a\'\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0017*\u00020\u0015H\u0000\u00a2\u0006\u0004\u0008$\u0010%\u001a\u001b\u0010(\u001a\u00020\'*\u00020\u00172\u0006\u0010&\u001a\u00020\u001dH\u0000\u00a2\u0006\u0004\u0008(\u0010)\"\u0014\u0010,\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010+\u00a8\u0006-"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/w0;",
        "lhs",
        "rhs",
        "p",
        "(Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/w0;)Landroidx/compose/foundation/text/selection/w0;",
        "Landroidx/compose/foundation/text/selection/e3;",
        "Landroidx/compose/foundation/contextmenu/u;",
        "state",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/contextmenu/s;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "h",
        "(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/contextmenu/u;)Lkotlin/jvm/functions/Function1;",
        "T",
        "",
        "m",
        "(Ljava/util/List;)Ljava/util/List;",
        "Lkotlin/Pair;",
        "Landroidx/compose/foundation/text/selection/t0;",
        "selectableSubSelectionPairs",
        "Landroidx/compose/ui/layout/j0;",
        "containerCoordinates",
        "Lo0/j;",
        "o",
        "(Ljava/util/List;Landroidx/compose/ui/layout/j0;)Lo0/j;",
        "manager",
        "Landroidx/compose/ui/unit/v;",
        "magnifierSize",
        "Lo0/g;",
        "f",
        "(Landroidx/compose/foundation/text/selection/e3;J)J",
        "Landroidx/compose/foundation/text/selection/w0$a;",
        "anchor",
        "n",
        "(Landroidx/compose/foundation/text/selection/e3;JLandroidx/compose/foundation/text/selection/w0$a;)J",
        "q",
        "(Landroidx/compose/ui/layout/j0;)Lo0/j;",
        "offset",
        "",
        "g",
        "(Lo0/j;J)Z",
        "a",
        "Lo0/j;",
        "invertedInfiniteRect",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManagerKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt\n*L\n1#1,1372:1\n35#2,3:1373\n39#2:1396\n30#3:1376\n30#3:1380\n30#3:1402\n53#4,3:1377\n53#4,3:1381\n60#4:1385\n70#4:1388\n60#4:1391\n70#4:1394\n60#4:1398\n85#4:1401\n53#4,3:1403\n60#4:1407\n70#4:1410\n65#5:1384\n69#5:1387\n65#5:1390\n69#5:1393\n65#5:1397\n65#5:1406\n69#5:1409\n23#6:1386\n23#6:1389\n23#6:1392\n23#6:1395\n23#6:1399\n23#6:1408\n54#7:1400\n190#8,7:1411\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManagerKt\n*L\n1246#1:1373,3\n1246#1:1396\n1269#1:1376\n1270#1:1380\n1357#1:1402\n1269#1:1377,3\n1270#1:1381,3\n1276#1:1385\n1277#1:1388\n1278#1:1391\n1279#1:1394\n1313#1:1398\n1345#1:1401\n1357#1:1403,3\n1371#1:1407\n1371#1:1410\n1276#1:1384\n1277#1:1387\n1278#1:1390\n1279#1:1393\n1313#1:1397\n1371#1:1406\n1371#1:1409\n1276#1:1386\n1277#1:1389\n1278#1:1392\n1279#1:1395\n1313#1:1399\n1371#1:1408\n1345#1:1400\n1210#1:1411,7\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Lo0/j;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 5
    const/high16 v2, -0x800000    # Float.NEGATIVE_INFINITY

    .line 7
    invoke-direct {v0, v1, v1, v2, v2}, Lo0/j;-><init>(FFFF)V

    .line 10
    sput-object v0, Landroidx/compose/foundation/text/selection/i3;->a:Lo0/j;

    .line 12
    return-void
.end method

.method public static a(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->H0()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/foundation/contextmenu/s;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/i3;->i(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/foundation/contextmenu/s;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->M()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final synthetic d(Ljava/util/List;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/i3;->m(Ljava/util/List;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e()Lo0/j;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/selection/i3;->a:Lo0/j;

    .line 3
    return-object v0
.end method

.method public static final f(Landroidx/compose/foundation/text/selection/e3;J)J
    .locals 4
    .param p0    # Landroidx/compose/foundation/text/selection/e3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->b()J

    .line 15
    move-result-wide p0

    .line 16
    return-wide p0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->Z()Landroidx/compose/foundation/text/m4;

    .line 20
    move-result-object v1

    .line 21
    const/4 v2, -0x1

    .line 22
    if-nez v1, :cond_1

    .line 24
    move v1, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    sget-object v3, Landroidx/compose/foundation/text/selection/i3$a;->a:[I

    .line 28
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 31
    move-result v1

    .line 32
    aget v1, v3, v1

    .line 34
    :goto_0
    if-eq v1, v2, :cond_5

    .line 36
    const/4 v2, 0x1

    .line 37
    if-eq v1, v2, :cond_4

    .line 39
    const/4 v2, 0x2

    .line 40
    if-eq v1, v2, :cond_3

    .line 42
    const/4 p0, 0x3

    .line 43
    if-eq v1, p0, :cond_2

    .line 45
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 47
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 50
    throw p0

    .line 51
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    const-string p1, "SelectionContainer does not support cursor"

    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    throw p0

    .line 59
    :cond_3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 62
    move-result-object v0

    .line 63
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/foundation/text/selection/i3;->n(Landroidx/compose/foundation/text/selection/e3;JLandroidx/compose/foundation/text/selection/w0$a;)J

    .line 66
    move-result-wide p0

    .line 67
    return-wide p0

    .line 68
    :cond_4
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 71
    move-result-object v0

    .line 72
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/foundation/text/selection/i3;->n(Landroidx/compose/foundation/text/selection/e3;JLandroidx/compose/foundation/text/selection/w0$a;)J

    .line 75
    move-result-wide p0

    .line 76
    return-wide p0

    .line 77
    :cond_5
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 79
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    invoke-static {}, Lo0/g;->b()J

    .line 85
    move-result-wide p0

    .line 86
    return-wide p0
.end method

.method public static final g(Lo0/j;J)Z
    .locals 4
    .param p0    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 8
    move-result v1

    .line 9
    const/16 v2, 0x20

    .line 11
    shr-long v2, p1, v2

    .line 13
    long-to-int v2, v2

    .line 14
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 17
    move-result v2

    .line 18
    cmpg-float v0, v0, v2

    .line 20
    if-gtz v0, :cond_0

    .line 22
    cmpg-float v0, v2, v1

    .line 24
    if-gtz v0, :cond_0

    .line 26
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 29
    move-result v0

    .line 30
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 33
    move-result p0

    .line 34
    const-wide v1, 0xffffffffL

    .line 39
    and-long/2addr p1, v1

    .line 40
    long-to-int p1, p1

    .line 41
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 44
    move-result p1

    .line 45
    cmpg-float p2, v0, p1

    .line 47
    if-gtz p2, :cond_0

    .line 49
    cmpg-float p0, p1, p0

    .line 51
    if-gtz p0, :cond_0

    .line 53
    const/4 p0, 0x1

    .line 54
    return p0

    .line 55
    :cond_0
    const/4 p0, 0x0

    .line 56
    return p0
.end method

.method public static final h(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/contextmenu/u;)Lkotlin/jvm/functions/Function1;
    .locals 1
    .param p0    # Landroidx/compose/foundation/text/selection/e3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/contextmenu/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/e3;",
            "Landroidx/compose/foundation/contextmenu/u;",
            ")",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/foundation/contextmenu/s;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/f3;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/selection/f3;-><init>(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/contextmenu/u;)V

    .line 6
    return-object v0
.end method

.method private static final i(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/foundation/contextmenu/s;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/o6;->Copy:Landroidx/compose/foundation/text/o6;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->B0()Z

    .line 6
    move-result v1

    .line 7
    new-instance v2, Landroidx/compose/foundation/text/selection/g3;

    .line 9
    invoke-direct {v2, p0}, Landroidx/compose/foundation/text/selection/g3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 12
    invoke-static {p2, p1, v0, v1, v2}, Landroidx/compose/foundation/text/selection/i3;->l(Landroidx/compose/foundation/contextmenu/s;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;)V

    .line 15
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    sget-object v1, Landroidx/compose/foundation/text/o6;->SelectAll:Landroidx/compose/foundation/text/o6;

    .line 19
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->z0()Z

    .line 22
    move-result v2

    .line 23
    xor-int/lit8 v2, v2, 0x1

    .line 25
    new-instance v3, Landroidx/compose/foundation/text/selection/h3;

    .line 27
    invoke-direct {v3, p0}, Landroidx/compose/foundation/text/selection/h3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 30
    invoke-static {p2, p1, v1, v2, v3}, Landroidx/compose/foundation/text/selection/i3;->l(Landroidx/compose/foundation/contextmenu/s;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;)V

    .line 33
    filled-new-array {v0, v0}, [Lkotlin/Unit;

    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 40
    return-object v0
.end method

.method private static final j(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->M()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final k(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->H0()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final l(Landroidx/compose/foundation/contextmenu/s;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/contextmenu/s;",
            "Landroidx/compose/foundation/contextmenu/u;",
            "Landroidx/compose/foundation/text/o6;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/s2$e;

    .line 5
    invoke-direct {v1, p2}, Landroidx/compose/foundation/text/s2$e;-><init>(Landroidx/compose/foundation/text/o6;)V

    .line 8
    new-instance v5, Landroidx/compose/foundation/text/s2$f;

    .line 10
    invoke-direct {v5, p4, p1}, Landroidx/compose/foundation/text/s2$f;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/contextmenu/u;)V

    .line 13
    const/16 v6, 0xe

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v0, p0

    .line 20
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/contextmenu/s;->g(Landroidx/compose/foundation/contextmenu/s;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 23
    :cond_0
    return-void
.end method

.method private static final m(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "+TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 10
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    move-result-object p0

    .line 26
    :cond_0
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/text/selection/e3;JLandroidx/compose/foundation/text/selection/w0$a;)J
    .locals 11

    .prologue
    .line 1
    invoke-virtual {p0, p3}, Landroidx/compose/foundation/text/selection/e3;->P(Landroidx/compose/foundation/text/selection/w0$a;)Landroidx/compose/foundation/text/selection/t0;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->b()J

    .line 15
    move-result-wide p0

    .line 16
    return-wide p0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->Q()Landroidx/compose/ui/layout/j0;

    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 25
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Lo0/g;->b()J

    .line 31
    move-result-wide p0

    .line 32
    return-wide p0

    .line 33
    :cond_1
    invoke-interface {v0}, Landroidx/compose/foundation/text/selection/t0;->O()Landroidx/compose/ui/layout/j0;

    .line 36
    move-result-object v2

    .line 37
    if-nez v2, :cond_2

    .line 39
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Lo0/g;->b()J

    .line 47
    move-result-wide p0

    .line 48
    return-wide p0

    .line 49
    :cond_2
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 52
    move-result p3

    .line 53
    invoke-interface {v0}, Landroidx/compose/foundation/text/selection/t0;->i()I

    .line 56
    move-result v3

    .line 57
    if-le p3, v3, :cond_3

    .line 59
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 61
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    invoke-static {}, Lo0/g;->b()J

    .line 67
    move-result-wide p0

    .line 68
    return-wide p0

    .line 69
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->V()Lo0/g;

    .line 72
    move-result-object p0

    .line 73
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 76
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 79
    move-result-wide v3

    .line 80
    invoke-interface {v2, v1, v3, v4}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 83
    move-result-wide v3

    .line 84
    const/16 p0, 0x20

    .line 86
    shr-long/2addr v3, p0

    .line 87
    long-to-int v3, v3

    .line 88
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 91
    move-result v3

    .line 92
    invoke-interface {v0, p3}, Landroidx/compose/foundation/text/selection/t0;->n(I)J

    .line 95
    move-result-wide v4

    .line 96
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 99
    move-result v6

    .line 100
    const-wide v7, 0xffffffffL

    .line 105
    if-eqz v6, :cond_4

    .line 107
    invoke-interface {v0, p3}, Landroidx/compose/foundation/text/selection/t0;->c(I)F

    .line 110
    move-result v4

    .line 111
    goto :goto_0

    .line 112
    :cond_4
    shr-long v9, v4, p0

    .line 114
    long-to-int v6, v9

    .line 115
    invoke-interface {v0, v6}, Landroidx/compose/foundation/text/selection/t0;->c(I)F

    .line 118
    move-result v6

    .line 119
    and-long/2addr v4, v7

    .line 120
    long-to-int v4, v4

    .line 121
    add-int/lit8 v4, v4, -0x1

    .line 123
    invoke-interface {v0, v4}, Landroidx/compose/foundation/text/selection/t0;->d(I)F

    .line 126
    move-result v4

    .line 127
    invoke-static {v6, v4}, Ljava/lang/Math;->min(FF)F

    .line 130
    move-result v5

    .line 131
    invoke-static {v6, v4}, Ljava/lang/Math;->max(FF)F

    .line 134
    move-result v4

    .line 135
    invoke-static {v3, v5, v4}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 138
    move-result v4

    .line 139
    :goto_0
    const/high16 v5, -0x40800000    # -1.0f

    .line 141
    cmpg-float v6, v4, v5

    .line 143
    if-nez v6, :cond_5

    .line 145
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 147
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    invoke-static {}, Lo0/g;->b()J

    .line 153
    move-result-wide p0

    .line 154
    return-wide p0

    .line 155
    :cond_5
    sget-object v6, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 157
    invoke-static {v6, p1, p2}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 160
    move-result v6

    .line 161
    if-nez v6, :cond_6

    .line 163
    sub-float/2addr v3, v4

    .line 164
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 167
    move-result v3

    .line 168
    shr-long/2addr p1, p0

    .line 169
    long-to-int p1, p1

    .line 170
    div-int/lit8 p1, p1, 0x2

    .line 172
    int-to-float p1, p1

    .line 173
    cmpl-float p1, v3, p1

    .line 175
    if-lez p1, :cond_6

    .line 177
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 179
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    invoke-static {}, Lo0/g;->b()J

    .line 185
    move-result-wide p0

    .line 186
    return-wide p0

    .line 187
    :cond_6
    invoke-interface {v0, p3}, Landroidx/compose/foundation/text/selection/t0;->j(I)F

    .line 190
    move-result p1

    .line 191
    cmpg-float p2, p1, v5

    .line 193
    if-nez p2, :cond_7

    .line 195
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 197
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    invoke-static {}, Lo0/g;->b()J

    .line 203
    move-result-wide p0

    .line 204
    return-wide p0

    .line 205
    :cond_7
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 208
    move-result p2

    .line 209
    int-to-long p2, p2

    .line 210
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 213
    move-result p1

    .line 214
    int-to-long v3, p1

    .line 215
    shl-long p0, p2, p0

    .line 217
    and-long p2, v3, v7

    .line 219
    or-long/2addr p0, p2

    .line 220
    invoke-interface {v1, v2, p0, p1}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 223
    move-result-wide p0

    .line 224
    return-wide p0
.end method

.method public static final o(Ljava/util/List;Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 18
    .param p0    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lkotlin/Pair<",
            "+",
            "Landroidx/compose/foundation/text/selection/t0;",
            "Landroidx/compose/foundation/text/selection/w0;",
            ">;>;",
            "Landroidx/compose/ui/layout/j0;",
            ")",
            "Lo0/j;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v2

    .line 7
    if-eqz v2, :cond_0

    .line 9
    sget-object v0, Landroidx/compose/foundation/text/selection/i3;->a:Lo0/j;

    .line 11
    return-object v0

    .line 12
    :cond_0
    sget-object v2, Landroidx/compose/foundation/text/selection/i3;->a:Lo0/j;

    .line 14
    invoke-virtual {v2}, Lo0/j;->b()F

    .line 17
    move-result v3

    .line 18
    invoke-virtual {v2}, Lo0/j;->c()F

    .line 21
    move-result v4

    .line 22
    invoke-virtual {v2}, Lo0/j;->d()F

    .line 25
    move-result v5

    .line 26
    invoke-virtual {v2}, Lo0/j;->e()F

    .line 29
    move-result v2

    .line 30
    move-object v6, v0

    .line 31
    check-cast v6, Ljava/util/Collection;

    .line 33
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 36
    move-result v6

    .line 37
    const/4 v7, 0x0

    .line 38
    move v8, v7

    .line 39
    :goto_0
    if-ge v8, v6, :cond_5

    .line 41
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v9

    .line 45
    check-cast v9, Lkotlin/Pair;

    .line 47
    invoke-virtual {v9}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 50
    move-result-object v10

    .line 51
    check-cast v10, Landroidx/compose/foundation/text/selection/t0;

    .line 53
    invoke-virtual {v9}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 56
    move-result-object v9

    .line 57
    check-cast v9, Landroidx/compose/foundation/text/selection/w0;

    .line 59
    invoke-virtual {v9}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 62
    move-result-object v11

    .line 63
    invoke-virtual {v11}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 66
    move-result v11

    .line 67
    invoke-virtual {v9}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 70
    move-result-object v9

    .line 71
    invoke-virtual {v9}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 74
    move-result v9

    .line 75
    if-eq v11, v9, :cond_1

    .line 77
    invoke-interface {v10}, Landroidx/compose/foundation/text/selection/t0;->O()Landroidx/compose/ui/layout/j0;

    .line 80
    move-result-object v12

    .line 81
    if-nez v12, :cond_2

    .line 83
    :cond_1
    move-object/from16 v7, p1

    .line 85
    goto/16 :goto_3

    .line 87
    :cond_2
    invoke-static {v11, v9}, Ljava/lang/Math;->min(II)I

    .line 90
    move-result v13

    .line 91
    invoke-static {v11, v9}, Ljava/lang/Math;->max(II)I

    .line 94
    move-result v9

    .line 95
    const/4 v11, 0x1

    .line 96
    sub-int/2addr v9, v11

    .line 97
    if-ne v13, v9, :cond_3

    .line 99
    new-array v9, v11, [I

    .line 101
    aput v13, v9, v7

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    const/4 v14, 0x2

    .line 105
    new-array v14, v14, [I

    .line 107
    aput v13, v14, v7

    .line 109
    aput v9, v14, v11

    .line 111
    move-object v9, v14

    .line 112
    :goto_1
    sget-object v11, Landroidx/compose/foundation/text/selection/i3;->a:Lo0/j;

    .line 114
    invoke-virtual {v11}, Lo0/j;->b()F

    .line 117
    move-result v13

    .line 118
    invoke-virtual {v11}, Lo0/j;->c()F

    .line 121
    move-result v14

    .line 122
    invoke-virtual {v11}, Lo0/j;->d()F

    .line 125
    move-result v15

    .line 126
    invoke-virtual {v11}, Lo0/j;->e()F

    .line 129
    move-result v11

    .line 130
    array-length v7, v9

    .line 131
    const/4 v0, 0x0

    .line 132
    :goto_2
    if-ge v0, v7, :cond_4

    .line 134
    move/from16 v16, v0

    .line 136
    aget v0, v9, v16

    .line 138
    invoke-interface {v10, v0}, Landroidx/compose/foundation/text/selection/t0;->f(I)Lo0/j;

    .line 141
    move-result-object v0

    .line 142
    move-object/from16 v17, v0

    .line 144
    invoke-virtual/range {v17 .. v17}, Lo0/j;->t()F

    .line 147
    move-result v0

    .line 148
    invoke-static {v13, v0}, Ljava/lang/Math;->min(FF)F

    .line 151
    move-result v13

    .line 152
    invoke-virtual/range {v17 .. v17}, Lo0/j;->B()F

    .line 155
    move-result v0

    .line 156
    invoke-static {v14, v0}, Ljava/lang/Math;->min(FF)F

    .line 159
    move-result v14

    .line 160
    invoke-virtual/range {v17 .. v17}, Lo0/j;->x()F

    .line 163
    move-result v0

    .line 164
    invoke-static {v15, v0}, Ljava/lang/Math;->max(FF)F

    .line 167
    move-result v15

    .line 168
    invoke-virtual/range {v17 .. v17}, Lo0/j;->j()F

    .line 171
    move-result v0

    .line 172
    invoke-static {v11, v0}, Ljava/lang/Math;->max(FF)F

    .line 175
    move-result v11

    .line 176
    add-int/lit8 v0, v16, 0x1

    .line 178
    goto :goto_2

    .line 179
    :cond_4
    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 182
    move-result v0

    .line 183
    int-to-long v9, v0

    .line 184
    invoke-static {v14}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 187
    move-result v0

    .line 188
    int-to-long v13, v0

    .line 189
    const/16 v0, 0x20

    .line 191
    shl-long/2addr v9, v0

    .line 192
    const-wide v16, 0xffffffffL

    .line 197
    and-long v13, v13, v16

    .line 199
    or-long/2addr v9, v13

    .line 200
    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 203
    move-result v7

    .line 204
    int-to-long v13, v7

    .line 205
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 208
    move-result v7

    .line 209
    move v11, v0

    .line 210
    int-to-long v0, v7

    .line 211
    shl-long/2addr v13, v11

    .line 212
    and-long v0, v0, v16

    .line 214
    or-long/2addr v0, v13

    .line 215
    move-object/from16 v7, p1

    .line 217
    invoke-interface {v7, v12, v9, v10}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 220
    move-result-wide v9

    .line 221
    invoke-interface {v7, v12, v0, v1}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 224
    move-result-wide v0

    .line 225
    shr-long v12, v9, v11

    .line 227
    long-to-int v12, v12

    .line 228
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 231
    move-result v12

    .line 232
    invoke-static {v3, v12}, Ljava/lang/Math;->min(FF)F

    .line 235
    move-result v3

    .line 236
    and-long v9, v9, v16

    .line 238
    long-to-int v9, v9

    .line 239
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 242
    move-result v9

    .line 243
    invoke-static {v4, v9}, Ljava/lang/Math;->min(FF)F

    .line 246
    move-result v4

    .line 247
    shr-long v9, v0, v11

    .line 249
    long-to-int v9, v9

    .line 250
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 253
    move-result v9

    .line 254
    invoke-static {v5, v9}, Ljava/lang/Math;->max(FF)F

    .line 257
    move-result v5

    .line 258
    and-long v0, v0, v16

    .line 260
    long-to-int v0, v0

    .line 261
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 264
    move-result v0

    .line 265
    invoke-static {v2, v0}, Ljava/lang/Math;->max(FF)F

    .line 268
    move-result v0

    .line 269
    move v2, v0

    .line 270
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 272
    move-object/from16 v0, p0

    .line 274
    const/4 v7, 0x0

    .line 275
    goto/16 :goto_0

    .line 277
    :cond_5
    new-instance v0, Lo0/j;

    .line 279
    invoke-direct {v0, v3, v4, v5, v2}, Lo0/j;-><init>(FFFF)V

    .line 282
    return-object v0
.end method

.method public static final p(Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/w0;)Landroidx/compose/foundation/text/selection/w0;
    .locals 0
    .param p0    # Landroidx/compose/foundation/text/selection/w0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/w0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/w0;->i(Landroidx/compose/foundation/text/selection/w0;)Landroidx/compose/foundation/text/selection/w0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    return-object p1
.end method

.method public static final q(Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 5
    .param p0    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0, v2, v0, v1}, Landroidx/compose/ui/layout/k0;->e(Landroidx/compose/ui/layout/j0;ZILjava/lang/Object;)Lo0/j;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lo0/j;->E()J

    .line 11
    move-result-wide v1

    .line 12
    invoke-interface {p0, v1, v2}, Landroidx/compose/ui/layout/j0;->C0(J)J

    .line 15
    move-result-wide v1

    .line 16
    invoke-virtual {v0}, Lo0/j;->n()J

    .line 19
    move-result-wide v3

    .line 20
    invoke-interface {p0, v3, v4}, Landroidx/compose/ui/layout/j0;->C0(J)J

    .line 23
    move-result-wide v3

    .line 24
    invoke-static {v1, v2, v3, v4}, Lo0/k;->a(JJ)Lo0/j;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

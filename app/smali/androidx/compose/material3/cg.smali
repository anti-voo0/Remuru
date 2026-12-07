.class public final Landroidx/compose/material3/cg;
.super Ljava/lang/Object;
.source "ExposedDropdownMenu.kt"

# interfaces
.implements Landroidx/compose/ui/window/v;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1537:1\n1#2:1538\n54#3:1539\n59#3:1541\n54#3:1545\n54#3:1547\n54#3:1549\n59#3:1551\n59#3:1553\n59#3:1555\n85#4:1540\n90#4:1542\n80#4:1544\n85#4:1546\n85#4:1548\n85#4:1550\n90#4:1552\n90#4:1554\n90#4:1556\n80#4:1558\n30#5:1543\n32#6:1557\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuPositionProvider\n*L\n1313#1:1539\n1313#1:1541\n1319#1:1545\n1331#1:1547\n1336#1:1549\n1347#1:1551\n1359#1:1553\n1363#1:1555\n1313#1:1540\n1313#1:1542\n1313#1:1544\n1319#1:1546\n1331#1:1548\n1336#1:1550\n1347#1:1552\n1359#1:1554\n1363#1:1556\n1370#1:1558\n1313#1:1543\n1370#1:1557\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0004\u00128\u0008\u0002\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\u000c\u0008\u000c\u0012\u0008\u0008\r\u0012\u0004\u0008\u0008(\u000e\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\u000c\u0008\u000c\u0012\u0008\u0008\r\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u00070\n\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!R\u001f\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001f\u001a\u0004\u0008&\u0010!RG\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\u000c\u0008\u000c\u0012\u0008\u0008\r\u0012\u0004\u0008\u0008(\u000e\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\u000c\u0008\u000c\u0012\u0008\u0008\r\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u00070\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010\'\u001a\u0004\u0008(\u0010)R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010+R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010+R\u0014\u0010.\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010+R\u0014\u00100\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u0010+R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0014\u00106\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00103R\u0014\u00108\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00103R\u0014\u0010:\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u00103\u00a8\u0006;"
    }
    d2 = {
        "Landroidx/compose/material3/cg;",
        "Landroidx/compose/ui/window/v;",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "",
        "topWindowInsets",
        "Landroidx/compose/runtime/d9;",
        "",
        "keyboardSignalState",
        "verticalMargin",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/unit/t;",
        "Lkotlin/ParameterName;",
        "name",
        "anchorBounds",
        "menuBounds",
        "onPositionCalculated",
        "<init>",
        "(Landroidx/compose/ui/unit/e;ILandroidx/compose/runtime/d9;ILkotlin/jvm/functions/Function2;)V",
        "Landroidx/compose/ui/unit/v;",
        "windowSize",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "popupContentSize",
        "Landroidx/compose/ui/unit/r;",
        "a",
        "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J",
        "Landroidx/compose/ui/unit/e;",
        "d",
        "()Landroidx/compose/ui/unit/e;",
        "b",
        "I",
        "g",
        "()I",
        "c",
        "Landroidx/compose/runtime/d9;",
        "e",
        "()Landroidx/compose/runtime/d9;",
        "h",
        "Lkotlin/jvm/functions/Function2;",
        "f",
        "()Lkotlin/jvm/functions/Function2;",
        "Landroidx/compose/material3/internal/a3$a;",
        "Landroidx/compose/material3/internal/a3$a;",
        "startToAnchorStart",
        "endToAnchorEnd",
        "leftToWindowLeft",
        "i",
        "rightToWindowRight",
        "Landroidx/compose/material3/internal/a3$b;",
        "j",
        "Landroidx/compose/material3/internal/a3$b;",
        "topToAnchorBottom",
        "k",
        "bottomToAnchorTop",
        "l",
        "topToWindowTop",
        "m",
        "bottomToWindowBottom",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1537:1\n1#2:1538\n54#3:1539\n59#3:1541\n54#3:1545\n54#3:1547\n54#3:1549\n59#3:1551\n59#3:1553\n59#3:1555\n85#4:1540\n90#4:1542\n80#4:1544\n85#4:1546\n85#4:1548\n85#4:1550\n90#4:1552\n90#4:1554\n90#4:1556\n80#4:1558\n30#5:1543\n32#6:1557\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuPositionProvider\n*L\n1313#1:1539\n1313#1:1541\n1319#1:1545\n1331#1:1547\n1336#1:1549\n1347#1:1551\n1359#1:1553\n1363#1:1555\n1313#1:1540\n1313#1:1542\n1313#1:1544\n1319#1:1546\n1331#1:1548\n1336#1:1550\n1347#1:1552\n1359#1:1554\n1363#1:1556\n1370#1:1558\n1313#1:1543\n1370#1:1557\n*E\n"
    }
.end annotation


# static fields
.field public static final n:I


# instance fields
.field private final a:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private final c:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:I

.field private final e:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/t;",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/material3/internal/a3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/material3/internal/a3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/material3/internal/a3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/material3/internal/a3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/material3/internal/a3$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/material3/internal/a3$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/material3/internal/a3$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroidx/compose/material3/internal/a3$b;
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

.method public constructor <init>(Landroidx/compose/ui/unit/e;ILandroidx/compose/runtime/d9;ILkotlin/jvm/functions/Function2;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/d9;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/unit/e;",
            "I",
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/Unit;",
            ">;I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/material3/cg;->a:Landroidx/compose/ui/unit/e;

    .line 3
    iput p2, p0, Landroidx/compose/material3/cg;->b:I

    .line 4
    iput-object p3, p0, Landroidx/compose/material3/cg;->c:Landroidx/compose/runtime/d9;

    .line 5
    iput p4, p0, Landroidx/compose/material3/cg;->d:I

    .line 6
    iput-object p5, p0, Landroidx/compose/material3/cg;->e:Lkotlin/jvm/functions/Function2;

    .line 7
    sget-object p1, Landroidx/compose/material3/internal/a3;->a:Landroidx/compose/material3/internal/a3;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const/4 p5, 0x0

    invoke-static {p1, p2, p3, p5}, Landroidx/compose/material3/internal/a3;->n(Landroidx/compose/material3/internal/a3;IILjava/lang/Object;)Landroidx/compose/material3/internal/a3$a;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material3/cg;->f:Landroidx/compose/material3/internal/a3$a;

    .line 8
    invoke-static {p1, p2, p3, p5}, Landroidx/compose/material3/internal/a3;->h(Landroidx/compose/material3/internal/a3;IILjava/lang/Object;)Landroidx/compose/material3/internal/a3$a;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material3/cg;->g:Landroidx/compose/material3/internal/a3$a;

    .line 9
    invoke-static {p1, p2, p3, p5}, Landroidx/compose/material3/internal/a3;->j(Landroidx/compose/material3/internal/a3;IILjava/lang/Object;)Landroidx/compose/material3/internal/a3$a;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material3/cg;->h:Landroidx/compose/material3/internal/a3$a;

    .line 10
    invoke-static {p1, p2, p3, p5}, Landroidx/compose/material3/internal/a3;->l(Landroidx/compose/material3/internal/a3;IILjava/lang/Object;)Landroidx/compose/material3/internal/a3$a;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material3/cg;->i:Landroidx/compose/material3/internal/a3$a;

    .line 11
    invoke-static {p1, p2, p3, p5}, Landroidx/compose/material3/internal/a3;->p(Landroidx/compose/material3/internal/a3;IILjava/lang/Object;)Landroidx/compose/material3/internal/a3$b;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material3/cg;->j:Landroidx/compose/material3/internal/a3$b;

    .line 12
    invoke-static {p1, p2, p3, p5}, Landroidx/compose/material3/internal/a3;->b(Landroidx/compose/material3/internal/a3;IILjava/lang/Object;)Landroidx/compose/material3/internal/a3$b;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/cg;->k:Landroidx/compose/material3/internal/a3$b;

    .line 13
    invoke-virtual {p1, p4}, Landroidx/compose/material3/internal/a3;->q(I)Landroidx/compose/material3/internal/a3$b;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/cg;->l:Landroidx/compose/material3/internal/a3$b;

    .line 14
    invoke-virtual {p1, p4}, Landroidx/compose/material3/internal/a3;->c(I)Landroidx/compose/material3/internal/a3$b;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/cg;->m:Landroidx/compose/material3/internal/a3$b;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/unit/e;ILandroidx/compose/runtime/d9;ILkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    const/4 p3, 0x0

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    .line 15
    invoke-static {}, Landroidx/compose/material3/ck;->n()F

    move-result p3

    invoke-interface {p1, p3}, Landroidx/compose/ui/unit/e;->f8(F)I

    move-result p4

    :cond_1
    move v4, p4

    and-int/lit8 p3, p6, 0x10

    if-eqz p3, :cond_2

    .line 16
    new-instance p5, Landroidx/compose/material3/bg;

    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    :cond_2
    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v5, p5

    .line 17
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/cg;-><init>(Landroidx/compose/ui/unit/e;ILandroidx/compose/runtime/d9;ILkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public static b(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final c(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J
    .locals 20
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v7, p5

    .line 5
    const/4 v9, 0x3

    .line 6
    const/4 v12, 0x2

    .line 7
    iget-object v1, v0, Landroidx/compose/material3/cg;->c:Landroidx/compose/runtime/d9;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 14
    :cond_0
    const/16 v13, 0x20

    .line 16
    shr-long v1, p2, v13

    .line 18
    long-to-int v1, v1

    .line 19
    const-wide v14, 0xffffffffL

    .line 24
    and-long v2, p2, v14

    .line 26
    long-to-int v2, v2

    .line 27
    iget v3, v0, Landroidx/compose/material3/cg;->b:I

    .line 29
    add-int/2addr v2, v3

    .line 30
    int-to-long v3, v1

    .line 31
    shl-long/2addr v3, v13

    .line 32
    int-to-long v1, v2

    .line 33
    and-long/2addr v1, v14

    .line 34
    or-long/2addr v3, v1

    .line 35
    iget-object v1, v0, Landroidx/compose/material3/cg;->f:Landroidx/compose/material3/internal/a3$a;

    .line 37
    iget-object v2, v0, Landroidx/compose/material3/cg;->g:Landroidx/compose/material3/internal/a3$a;

    .line 39
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/unit/t;->o()J

    .line 42
    move-result-wide v5

    .line 43
    shr-long/2addr v5, v13

    .line 44
    long-to-int v5, v5

    .line 45
    const/16 v16, 0x0

    .line 47
    const/16 v17, 0x1

    .line 49
    shr-long v10, v3, v13

    .line 51
    long-to-int v10, v10

    .line 52
    div-int/lit8 v6, v10, 0x2

    .line 54
    if-ge v5, v6, :cond_1

    .line 56
    iget-object v5, v0, Landroidx/compose/material3/cg;->h:Landroidx/compose/material3/internal/a3$a;

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-object v5, v0, Landroidx/compose/material3/cg;->i:Landroidx/compose/material3/internal/a3$a;

    .line 61
    :goto_0
    new-array v6, v9, [Landroidx/compose/material3/internal/a3$a;

    .line 63
    aput-object v1, v6, v16

    .line 65
    aput-object v2, v6, v17

    .line 67
    aput-object v5, v6, v12

    .line 69
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 72
    move-result-object v11

    .line 73
    move-object v1, v11

    .line 74
    check-cast v1, Ljava/util/Collection;

    .line 76
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 79
    move-result v1

    .line 80
    move/from16 v2, v16

    .line 82
    :goto_1
    if-ge v2, v1, :cond_3

    .line 84
    invoke-interface {v11, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    move-result-object v5

    .line 88
    check-cast v5, Landroidx/compose/material3/internal/a3$a;

    .line 90
    move/from16 v18, v12

    .line 92
    move/from16 v19, v13

    .line 94
    shr-long v12, v7, v19

    .line 96
    long-to-int v6, v12

    .line 97
    move v12, v1

    .line 98
    move v13, v2

    .line 99
    move-object v1, v5

    .line 100
    move v5, v6

    .line 101
    move-object/from16 v2, p1

    .line 103
    move-object/from16 v6, p4

    .line 105
    invoke-interface/range {v1 .. v6}, Landroidx/compose/material3/internal/a3$a;->a(Landroidx/compose/ui/unit/t;JILandroidx/compose/ui/unit/x;)I

    .line 108
    move-result v1

    .line 109
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 112
    move-result v6

    .line 113
    if-eq v13, v6, :cond_4

    .line 115
    if-ltz v1, :cond_2

    .line 117
    add-int v6, v1, v5

    .line 119
    if-gt v6, v10, :cond_2

    .line 121
    goto :goto_2

    .line 122
    :cond_2
    add-int/lit8 v1, v13, 0x1

    .line 124
    move v2, v1

    .line 125
    move v1, v12

    .line 126
    move/from16 v12, v18

    .line 128
    move/from16 v13, v19

    .line 130
    goto :goto_1

    .line 131
    :cond_3
    move-object/from16 v2, p1

    .line 133
    move/from16 v18, v12

    .line 135
    move/from16 v19, v13

    .line 137
    move/from16 v1, v16

    .line 139
    :cond_4
    :goto_2
    iget-object v5, v0, Landroidx/compose/material3/cg;->j:Landroidx/compose/material3/internal/a3$b;

    .line 141
    iget-object v6, v0, Landroidx/compose/material3/cg;->k:Landroidx/compose/material3/internal/a3$b;

    .line 143
    invoke-virtual {v2}, Landroidx/compose/ui/unit/t;->o()J

    .line 146
    move-result-wide v10

    .line 147
    and-long/2addr v10, v14

    .line 148
    long-to-int v10, v10

    .line 149
    and-long v11, v3, v14

    .line 151
    long-to-int v11, v11

    .line 152
    div-int/lit8 v12, v11, 0x2

    .line 154
    if-ge v10, v12, :cond_5

    .line 156
    iget-object v10, v0, Landroidx/compose/material3/cg;->l:Landroidx/compose/material3/internal/a3$b;

    .line 158
    goto :goto_3

    .line 159
    :cond_5
    iget-object v10, v0, Landroidx/compose/material3/cg;->m:Landroidx/compose/material3/internal/a3$b;

    .line 161
    :goto_3
    new-array v9, v9, [Landroidx/compose/material3/internal/a3$b;

    .line 163
    aput-object v5, v9, v16

    .line 165
    aput-object v6, v9, v17

    .line 167
    aput-object v10, v9, v18

    .line 169
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 172
    move-result-object v5

    .line 173
    move-object v6, v5

    .line 174
    check-cast v6, Ljava/util/Collection;

    .line 176
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 179
    move-result v6

    .line 180
    move/from16 v9, v16

    .line 182
    :goto_4
    if-ge v9, v6, :cond_7

    .line 184
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 187
    move-result-object v10

    .line 188
    check-cast v10, Landroidx/compose/material3/internal/a3$b;

    .line 190
    and-long v12, v7, v14

    .line 192
    long-to-int v12, v12

    .line 193
    invoke-interface {v10, v2, v3, v4, v12}, Landroidx/compose/material3/internal/a3$b;->a(Landroidx/compose/ui/unit/t;JI)I

    .line 196
    move-result v10

    .line 197
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 200
    move-result v13

    .line 201
    if-eq v9, v13, :cond_8

    .line 203
    if-ltz v10, :cond_6

    .line 205
    add-int/2addr v12, v10

    .line 206
    if-gt v12, v11, :cond_6

    .line 208
    goto :goto_5

    .line 209
    :cond_6
    add-int/lit8 v9, v9, 0x1

    .line 211
    goto :goto_4

    .line 212
    :cond_7
    move/from16 v10, v16

    .line 214
    :cond_8
    :goto_5
    int-to-long v3, v1

    .line 215
    shl-long v3, v3, v19

    .line 217
    int-to-long v5, v10

    .line 218
    and-long/2addr v5, v14

    .line 219
    or-long/2addr v3, v5

    .line 220
    iget-object v1, v0, Landroidx/compose/material3/cg;->e:Lkotlin/jvm/functions/Function2;

    .line 222
    invoke-static {v3, v4, v7, v8}, Landroidx/compose/ui/unit/u;->b(JJ)Landroidx/compose/ui/unit/t;

    .line 225
    move-result-object v5

    .line 226
    invoke-interface {v1, v2, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 229
    return-wide v3
.end method

.method public final d()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/cg;->a:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final e()Landroidx/compose/runtime/d9;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/cg;->c:Landroidx/compose/runtime/d9;

    .line 3
    return-object v0
.end method

.method public final f()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/t;",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/cg;->e:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/cg;->b:I

    .line 3
    return v0
.end method

.method public final h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/cg;->d:I

    .line 3
    return v0
.end method

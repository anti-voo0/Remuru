.class public final Landroidx/compose/foundation/layout/u8;
.super Ljava/lang/Object;
.source "FlexBox.kt"

# interfaces
.implements Landroidx/compose/foundation/layout/d3;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFlexBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n+ 2 FlexBox.kt\nandroidx/compose/foundation/layout/FlexDirection$Companion\n+ 3 FlexBox.kt\nandroidx/compose/foundation/layout/FlexWrap$Companion\n+ 4 FlexBox.kt\nandroidx/compose/foundation/layout/FlexJustifyContent$Companion\n+ 5 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignItems$Companion\n+ 6 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignContent$Companion\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2499:1\n2050#1:2531\n2050#1:2534\n1304#2:2500\n1304#2:2510\n1304#2:2517\n1322#2:2518\n1304#2:2532\n1322#2:2533\n1304#2:2535\n1322#2:2536\n1359#3:2501\n1359#3:2511\n1367#3,10:2519\n1376#3:2529\n1579#4:2502\n1579#4:2512\n1404#5:2503\n1423#5:2508\n1423#5:2509\n1404#5:2513\n1423#5:2530\n1512#6:2504\n1512#6:2514\n118#7:2505\n118#7:2506\n118#7:2515\n118#7:2516\n1#8:2507\n*S KotlinDebug\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n*L\n2062#1:2531\n2065#1:2534\n1946#1:2500\n2038#1:2510\n2050#1:2517\n2050#1:2518\n2062#1:2532\n2062#1:2533\n2065#1:2535\n2065#1:2536\n1948#1:2501\n2039#1:2511\n2053#1:2519,10\n2056#1:2529\n1950#1:2502\n2040#1:2512\n1952#1:2503\n1982#1:2508\n1988#1:2509\n2041#1:2513\n2059#1:2530\n1954#1:2504\n2042#1:2514\n1956#1:2505\n1958#1:2506\n2043#1:2515\n2044#1:2516\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\'\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\u0008\u001a\u00020\u0004*\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ#\u0010\u001f\u001a\u00020\u000c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008\"\u0010\u000eJ\u0017\u0010#\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008#\u0010\u0016J\u0017\u0010$\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008$\u0010\u0016J\u001f\u0010\'\u001a\u00020\u000c2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010+\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)H\u0000\u00a2\u0006\u0004\u0008+\u0010,J\u001d\u00101\u001a\u00020\u000c2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/\u00a2\u0006\u0004\u00081\u00102J\r\u00103\u001a\u00020\u001d\u00a2\u0006\u0004\u00083\u00104J\r\u00105\u001a\u00020\u001d\u00a2\u0006\u0004\u00085\u00104J\u000f\u00107\u001a\u000206H\u0016\u00a2\u0006\u0004\u00087\u00108R\u0016\u0010;\u001a\u00020-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R(\u0010@\u001a\u0004\u0018\u00010\u00172\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u00178\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008<\u0010=\u001a\u0004\u0008>\u0010?R(\u0010F\u001a\u0004\u0018\u00010A2\u0008\u0010\u000b\u001a\u0004\u0018\u00010A8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008B\u0010C\u001a\u0004\u0008D\u0010ER$\u00100\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020/8\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008G\u0010H\u001a\u0004\u0008I\u0010JR\"\u0010O\u001a\u00020\n8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008K\u0010L\u001a\u0004\u0008M\u00104\"\u0004\u0008N\u0010\u000eR\"\u0010S\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008P\u0010L\u001a\u0004\u0008Q\u00104\"\u0004\u0008R\u0010\u000eR\"\u0010W\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008T\u0010L\u001a\u0004\u0008U\u00104\"\u0004\u0008V\u0010\u000eR\"\u0010[\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u0010L\u001a\u0004\u0008Y\u00104\"\u0004\u0008Z\u0010\u000eR\"\u0010_\u001a\u00020!8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\\\u0010L\u001a\u0004\u0008]\u00104\"\u0004\u0008^\u0010\u000eR\"\u0010d\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010`\u001a\u0004\u0008a\u0010b\"\u0004\u0008c\u0010\u0016R\"\u0010h\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010`\u001a\u0004\u0008f\u0010b\"\u0004\u0008g\u0010\u0016R\u0014\u0010.\u001a\u00020i8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u0010bR\u0014\u0010k\u001a\u00020i8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008j\u0010bR\u0012\u0010o\u001a\u00020l8\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\u0008m\u0010nR\u0012\u0010q\u001a\u00020l8\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\u0008p\u0010nR\u0012\u0010s\u001a\u00020l8\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\u0008r\u0010nR\u0012\u0010u\u001a\u00020l8\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\u0008t\u0010n\u00a8\u0006v"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/u8;",
        "Landroidx/compose/foundation/layout/d3;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/i;",
        "Landroidx/compose/ui/unit/a0;",
        "i0",
        "(F)J",
        "H",
        "(J)F",
        "Landroidx/compose/foundation/layout/m3;",
        "value",
        "",
        "N2",
        "(I)V",
        "Landroidx/compose/foundation/layout/p3;",
        "r8",
        "Landroidx/compose/foundation/layout/n3;",
        "o2",
        "Landroidx/compose/foundation/layout/x2;",
        "X4",
        "g0",
        "(F)V",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLine",
        "M9",
        "(Landroidx/compose/ui/layout/a;)V",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/j1;",
        "",
        "alignmentLineBlock",
        "i6",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/foundation/layout/w2;",
        "S2",
        "p0",
        "a0",
        "row",
        "column",
        "v0",
        "(FF)V",
        "Landroidx/compose/ui/layout/t2;",
        "placeable",
        "L",
        "(Landroidx/compose/ui/layout/t2;)I",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "j0",
        "(Landroidx/compose/ui/unit/e;J)V",
        "h0",
        "()I",
        "w",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Landroidx/compose/ui/unit/e;",
        "_density",
        "b",
        "Landroidx/compose/ui/layout/a;",
        "O",
        "()Landroidx/compose/ui/layout/a;",
        "baselineAlignmentLine",
        "Landroidx/compose/foundation/layout/i;",
        "c",
        "Landroidx/compose/foundation/layout/i;",
        "M",
        "()Landroidx/compose/foundation/layout/i;",
        "baselineAlignmentBlock",
        "d",
        "J",
        "j",
        "()J",
        "e",
        "I",
        "S",
        "t0",
        "direction",
        "f",
        "Z",
        "y0",
        "wrap",
        "g",
        "W",
        "w0",
        "justifyContent",
        "h",
        "G",
        "q0",
        "alignItems",
        "i",
        "z",
        "l0",
        "alignContent",
        "F",
        "Y",
        "()F",
        "x0",
        "rowGap",
        "k",
        "P",
        "r0",
        "columnGap",
        "",
        "s0",
        "fontScale",
        "",
        "c0",
        "()Z",
        "isHorizontal",
        "e0",
        "isWrapEnabled",
        "b0",
        "isCrossAxisReverse",
        "T",
        "hasBaseline",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFlexBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n+ 2 FlexBox.kt\nandroidx/compose/foundation/layout/FlexDirection$Companion\n+ 3 FlexBox.kt\nandroidx/compose/foundation/layout/FlexWrap$Companion\n+ 4 FlexBox.kt\nandroidx/compose/foundation/layout/FlexJustifyContent$Companion\n+ 5 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignItems$Companion\n+ 6 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignContent$Companion\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2499:1\n2050#1:2531\n2050#1:2534\n1304#2:2500\n1304#2:2510\n1304#2:2517\n1322#2:2518\n1304#2:2532\n1322#2:2533\n1304#2:2535\n1322#2:2536\n1359#3:2501\n1359#3:2511\n1367#3,10:2519\n1376#3:2529\n1579#4:2502\n1579#4:2512\n1404#5:2503\n1423#5:2508\n1423#5:2509\n1404#5:2513\n1423#5:2530\n1512#6:2504\n1512#6:2514\n118#7:2505\n118#7:2506\n118#7:2515\n118#7:2516\n1#8:2507\n*S KotlinDebug\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n*L\n2062#1:2531\n2065#1:2534\n1946#1:2500\n2038#1:2510\n2050#1:2517\n2050#1:2518\n2062#1:2532\n2062#1:2533\n2065#1:2535\n2065#1:2536\n1948#1:2501\n2039#1:2511\n2053#1:2519,10\n2056#1:2529\n1950#1:2502\n2040#1:2512\n1952#1:2503\n1982#1:2508\n1988#1:2509\n2041#1:2513\n2059#1:2530\n1954#1:2504\n2042#1:2514\n1956#1:2505\n1958#1:2506\n2043#1:2515\n2044#1:2516\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I


# instance fields
.field private a:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/layout/a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/foundation/layout/i;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:J

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:F

.field private k:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Landroidx/compose/foundation/layout/e3;->e()Landroidx/compose/ui/unit/e;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/foundation/layout/u8;->a:Landroidx/compose/ui/unit/e;

    .line 10
    const/16 v5, 0xf

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 20
    move-result-wide v0

    .line 21
    iput-wide v0, p0, Landroidx/compose/foundation/layout/u8;->d:J

    .line 23
    const/4 v0, 0x0

    .line 24
    iput v0, p0, Landroidx/compose/foundation/layout/u8;->e:I

    .line 26
    iput v0, p0, Landroidx/compose/foundation/layout/u8;->f:I

    .line 28
    iput v0, p0, Landroidx/compose/foundation/layout/u8;->g:I

    .line 30
    iput v0, p0, Landroidx/compose/foundation/layout/u8;->h:I

    .line 32
    iput v0, p0, Landroidx/compose/foundation/layout/u8;->i:I

    .line 34
    int-to-float v0, v0

    .line 35
    iput v0, p0, Landroidx/compose/foundation/layout/u8;->j:F

    .line 37
    iput v0, p0, Landroidx/compose/foundation/layout/u8;->k:F

    .line 39
    return-void
.end method

.method public static synthetic i(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/j1;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/u8;->o(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/j1;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final o(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/j1;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p0

    .line 11
    return p0
.end method


# virtual methods
.method public final G()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->h:I

    .line 3
    return v0
.end method

.method public H(J)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/u8;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final L(Landroidx/compose/ui/layout/t2;)I
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/u8;->c:Landroidx/compose/foundation/layout/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    invoke-interface {v0, p1}, Landroidx/compose/foundation/layout/i;->a(Landroidx/compose/ui/layout/j1;)I

    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/layout/u8;->b:Landroidx/compose/ui/layout/a;

    .line 15
    const/high16 v1, -0x80000000

    .line 17
    if-eqz v0, :cond_3

    .line 19
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-interface {p1, v0}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 25
    move-result v0

    .line 26
    if-eq v0, v1, :cond_1

    .line 28
    return v0

    .line 29
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/layout/u8;->b:Landroidx/compose/ui/layout/a;

    .line 31
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 34
    instance-of v0, v0, Landroidx/compose/ui/layout/t3;

    .line 36
    if-eqz v0, :cond_2

    .line 38
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 41
    move-result p1

    .line 42
    return p1

    .line 43
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 46
    move-result p1

    .line 47
    return p1

    .line 48
    :cond_3
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 51
    move-result-object v0

    .line 52
    invoke-interface {p1, v0}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 55
    move-result v0

    .line 56
    if-eq v0, v1, :cond_4

    .line 58
    return v0

    .line 59
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 62
    move-result p1

    .line 63
    return p1
.end method

.method public final M()Landroidx/compose/foundation/layout/i;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/u8;->c:Landroidx/compose/foundation/layout/i;

    .line 3
    return-object v0
.end method

.method public M9(Landroidx/compose/ui/layout/a;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    iput v0, p0, Landroidx/compose/foundation/layout/u8;->h:I

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/u8;->b:Landroidx/compose/ui/layout/a;

    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Landroidx/compose/foundation/layout/u8;->c:Landroidx/compose/foundation/layout/i;

    .line 9
    return-void
.end method

.method public N2(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->e:I

    .line 3
    return-void
.end method

.method public final O()Landroidx/compose/ui/layout/a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/u8;->b:Landroidx/compose/ui/layout/a;

    .line 3
    return-object v0
.end method

.method public final P()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->k:F

    .line 3
    return v0
.end method

.method public final S()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->e:I

    .line 3
    return v0
.end method

.method public S2(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->i:I

    .line 3
    return-void
.end method

.method public final T()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->h:I

    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final W()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->g:I

    .line 3
    return v0
.end method

.method public X4(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->h:I

    .line 3
    return-void
.end method

.method public final Y()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->j:F

    .line 3
    return v0
.end method

.method public final Z()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->f:I

    .line 3
    return v0
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/u8;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->k:F

    .line 3
    return-void
.end method

.method public final b0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->f:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final c0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x2

    .line 7
    if-ne v0, v1, :cond_1

    .line 9
    :goto_0
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_1
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final e0()Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->f:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v2, 0x2

    .line 8
    if-ne v0, v2, :cond_1

    .line 10
    :goto_0
    return v1

    .line 11
    :cond_1
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public g0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->j:F

    .line 3
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->k:F

    .line 5
    return-void
.end method

.method public final h0()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x2

    .line 7
    if-ne v0, v1, :cond_1

    .line 9
    :goto_0
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->k:F

    .line 11
    :goto_1
    invoke-interface {p0, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->j:F

    .line 18
    goto :goto_1
.end method

.method public i0(F)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/u8;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public i6(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/j1;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    iput v0, p0, Landroidx/compose/foundation/layout/u8;->h:I

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/compose/foundation/layout/u8;->b:Landroidx/compose/ui/layout/a;

    .line 7
    new-instance v0, Landroidx/compose/foundation/layout/t8;

    .line 9
    invoke-direct {v0, p1}, Landroidx/compose/foundation/layout/t8;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 12
    iput-object v0, p0, Landroidx/compose/foundation/layout/u8;->c:Landroidx/compose/foundation/layout/i;

    .line 14
    return-void
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/layout/u8;->d:J

    .line 3
    return-wide v0
.end method

.method public final j0(Landroidx/compose/ui/unit/e;J)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/u8;->a:Landroidx/compose/ui/unit/e;

    .line 3
    iput-wide p2, p0, Landroidx/compose/foundation/layout/u8;->d:J

    .line 5
    const/4 p1, 0x0

    .line 6
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->e:I

    .line 8
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->f:I

    .line 10
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->g:I

    .line 12
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->h:I

    .line 14
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->i:I

    .line 16
    int-to-float p1, p1

    .line 17
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->j:F

    .line 19
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->k:F

    .line 21
    const/4 p1, 0x0

    .line 22
    iput-object p1, p0, Landroidx/compose/foundation/layout/u8;->b:Landroidx/compose/ui/layout/a;

    .line 24
    iput-object p1, p0, Landroidx/compose/foundation/layout/u8;->c:Landroidx/compose/foundation/layout/i;

    .line 26
    return-void
.end method

.method public final l0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->i:I

    .line 3
    return-void
.end method

.method public o2(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->g:I

    .line 3
    return-void
.end method

.method public p0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->j:F

    .line 3
    return-void
.end method

.method public final q0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->h:I

    .line 3
    return-void
.end method

.method public final r0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->k:F

    .line 3
    return-void
.end method

.method public r8(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->f:I

    .line 3
    return-void
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/u8;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final t0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->e:I

    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "\n        FlexBoxConfig(\n            direction = "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/compose/foundation/layout/u8;->e:I

    .line 10
    invoke-static {v1}, Landroidx/compose/foundation/layout/m3;->f(I)Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, ",\n            wrap = "

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget v1, p0, Landroidx/compose/foundation/layout/u8;->f:I

    .line 24
    invoke-static {v1}, Landroidx/compose/foundation/layout/p3;->f(I)Ljava/lang/String;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    const-string v1, ",\n            justifyContent = "

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    iget v1, p0, Landroidx/compose/foundation/layout/u8;->g:I

    .line 38
    invoke-static {v1}, Landroidx/compose/foundation/layout/n3;->f(I)Ljava/lang/String;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    const-string v1, ",\n            alignItems = "

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    iget v1, p0, Landroidx/compose/foundation/layout/u8;->h:I

    .line 52
    invoke-static {v1}, Landroidx/compose/foundation/layout/x2;->f(I)Ljava/lang/String;

    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    const-string v1, ",\n            alignContent = "

    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    iget v1, p0, Landroidx/compose/foundation/layout/u8;->i:I

    .line 66
    invoke-static {v1}, Landroidx/compose/foundation/layout/w2;->f(I)Ljava/lang/String;

    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    const-string v1, ",\n            rowGap = "

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    iget v1, p0, Landroidx/compose/foundation/layout/u8;->j:F

    .line 80
    const-string v2, ",\n            columnGap = "

    .line 82
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/j1;->a(FLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 85
    iget v1, p0, Landroidx/compose/foundation/layout/u8;->k:F

    .line 87
    invoke-static {v1}, Landroidx/compose/ui/unit/i;->s(F)Ljava/lang/String;

    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    const-string v1, "\n        )\n    "

    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0}, Lkotlin/text/StringsKt;->v(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    move-result-object v0

    .line 107
    return-object v0
.end method

.method public v0(FF)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->j:F

    .line 3
    iput p2, p0, Landroidx/compose/foundation/layout/u8;->k:F

    .line 5
    return-void
.end method

.method public final w()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x2

    .line 7
    if-ne v0, v1, :cond_1

    .line 9
    :goto_0
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->j:F

    .line 11
    :goto_1
    invoke-interface {p0, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->k:F

    .line 18
    goto :goto_1
.end method

.method public final w0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->g:I

    .line 3
    return-void
.end method

.method public final x0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->j:F

    .line 3
    return-void
.end method

.method public final y0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u8;->f:I

    .line 3
    return-void
.end method

.method public final z()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/u8;->i:I

    .line 3
    return v0
.end method

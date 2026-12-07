.class public final Landroidx/compose/foundation/layout/w8;
.super Ljava/lang/Object;
.source "FlexBox.kt"

# interfaces
.implements Landroidx/compose/foundation/layout/l3;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFlexBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexItemInfo\n+ 2 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignSelf$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n+ 5 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n+ 6 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignItems$Companion\n+ 7 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,2499:1\n1458#2:2500\n1481#2:2502\n1481#2:2503\n1481#2:2512\n1458#2:2515\n1481#2:2516\n1#3:2501\n93#4,4:2504\n93#4,4:2508\n2059#5:2513\n1423#6:2514\n169#7:2517\n166#7:2518\n175#7:2519\n172#7:2520\n*S KotlinDebug\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexItemInfo\n*L\n2344#1:2500\n2315#1:2502\n2321#1:2503\n2378#1:2512\n2379#1:2515\n2386#1:2516\n2331#1:2504,4\n2336#1:2508,4\n2379#1:2513\n2379#1:2514\n2390#1:2517\n2391#1:2518\n2392#1:2519\n2393#1:2520\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008.\n\u0002\u0018\u0002\n\u0002\u0008;\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\u0008\u001a\u00020\u0004*\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u000c2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u000eJ\u0017\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008!\u0010\u001cJ\u0019\u0010\"\u001a\u00020\u000c2\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\"\u0010\u001cJ\u001d\u0010\'\u001a\u00020\u00152\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%\u00a2\u0006\u0004\u0008\'\u0010(J\u001d\u0010-\u001a\u00020\u000c2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u00101\u001a\u00020\u00152\u0006\u00100\u001a\u00020/H\u0000\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\u00152\u0006\u00100\u001a\u00020/H\u0000\u00a2\u0006\u0004\u00083\u00102R(\u00108\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u00084\u00105\u001a\u0004\u00086\u00107R(\u0010>\u001a\u0004\u0018\u0001092\u0008\u0010\u000b\u001a\u0004\u0018\u0001098\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=R\u0016\u0010A\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R$\u0010F\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00158\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008B\u0010C\u001a\u0004\u0008D\u0010ER$\u0010I\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00158\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008G\u0010C\u001a\u0004\u0008H\u0010ER$\u0010L\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00158\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008J\u0010C\u001a\u0004\u0008K\u0010ER$\u0010O\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00158\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008M\u0010C\u001a\u0004\u0008N\u0010ER\"\u0010S\u001a\u00020\n8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008P\u0010C\u001a\u0004\u0008Q\u0010E\"\u0004\u0008R\u0010\u000eR\"\u0010W\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008T\u0010C\u001a\u0004\u0008U\u0010E\"\u0004\u0008V\u0010\u000eR\"\u0010]\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u0010Y\u001a\u0004\u0008Z\u0010[\"\u0004\u0008\\\u0010\u001cR\"\u0010a\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008^\u0010Y\u001a\u0004\u0008_\u0010[\"\u0004\u0008`\u0010\u001cR\"\u0010g\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010c\u001a\u0004\u0008d\u0010e\"\u0004\u0008f\u0010 R$\u0010o\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008i\u0010j\u001a\u0004\u0008k\u0010l\"\u0004\u0008m\u0010nR\u0016\u0010q\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008p\u0010CR\u0016\u0010s\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008r\u0010CR\"\u0010w\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008t\u0010C\u001a\u0004\u0008u\u0010E\"\u0004\u0008v\u0010\u000eR\"\u0010{\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008x\u0010C\u001a\u0004\u0008y\u0010E\"\u0004\u0008z\u0010\u000eR\"\u0010\u007f\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008|\u0010C\u001a\u0004\u0008}\u0010E\"\u0004\u0008~\u0010\u000eR(\u0010\u0085\u0001\u001a\u00020/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008\u0080\u0001\u0010y\u001a\u0006\u0008\u0081\u0001\u0010\u0082\u0001\"\u0006\u0008\u0083\u0001\u0010\u0084\u0001R&\u0010\u0089\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0086\u0001\u0010C\u001a\u0005\u0008\u0087\u0001\u0010E\"\u0005\u0008\u0088\u0001\u0010\u000eR&\u0010\u008d\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u008a\u0001\u0010C\u001a\u0005\u0008\u008b\u0001\u0010E\"\u0005\u0008\u008c\u0001\u0010\u000eR*\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u008e\u0001\u0010\u008f\u0001\u001a\u0006\u0008\u0090\u0001\u0010\u0091\u0001\"\u0006\u0008\u0092\u0001\u0010\u0093\u0001R%\u0010\u0096\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\u0008Q\u0010C\u001a\u0005\u0008\u0094\u0001\u0010E\"\u0005\u0008\u0095\u0001\u0010\u000eR&\u0010\u009a\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0097\u0001\u0010C\u001a\u0005\u0008\u0098\u0001\u0010E\"\u0005\u0008\u0099\u0001\u0010\u000eR&\u0010\u009e\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u009b\u0001\u0010C\u001a\u0005\u0008\u009c\u0001\u0010E\"\u0005\u0008\u009d\u0001\u0010\u000eR\u0014\u0010*\u001a\u00020\u001a8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00084\u0010[R\u0016\u0010\u00a0\u0001\u001a\u00020\u001a8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u009f\u0001\u0010[R\u0014\u0010\u00a2\u0001\u001a\u00020/8F\u00a2\u0006\u0008\u001a\u0006\u0008\u00a1\u0001\u0010\u0082\u0001\u00a8\u0006\u00a3\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/w8;",
        "Landroidx/compose/foundation/layout/l3;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/i;",
        "Landroidx/compose/ui/unit/a0;",
        "i0",
        "(F)J",
        "H",
        "(J)F",
        "Landroidx/compose/foundation/layout/y2;",
        "value",
        "",
        "O2",
        "(I)V",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLine",
        "T0",
        "(Landroidx/compose/ui/layout/a;)V",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/j1;",
        "",
        "alignmentLineBlock",
        "z8",
        "(Lkotlin/jvm/functions/Function1;)V",
        "n5",
        "",
        "Ea",
        "(F)V",
        "U9",
        "Landroidx/compose/foundation/layout/z2;",
        "o3",
        "(J)V",
        "V8",
        "D4",
        "Landroidx/compose/ui/layout/t2;",
        "placeable",
        "Landroidx/compose/foundation/layout/u8;",
        "fallback",
        "G",
        "(Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/u8;)I",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/foundation/layout/w7;",
        "constraints",
        "x0",
        "(Landroidx/compose/ui/unit/e;J)V",
        "",
        "isHorizontal",
        "j0",
        "(Z)I",
        "e0",
        "a",
        "Landroidx/compose/ui/layout/a;",
        "M",
        "()Landroidx/compose/ui/layout/a;",
        "baselineAlignmentLine",
        "Landroidx/compose/foundation/layout/i;",
        "b",
        "Landroidx/compose/foundation/layout/i;",
        "L",
        "()Landroidx/compose/foundation/layout/i;",
        "baselineAlignmentBlock",
        "c",
        "Landroidx/compose/ui/unit/e;",
        "_density",
        "d",
        "I",
        "Q6",
        "()I",
        "flexBoxMainAxisMax",
        "e",
        "W6",
        "flexBoxMainAxisMin",
        "f",
        "x2",
        "flexBoxCrossAxisMax",
        "g",
        "b2",
        "flexBoxCrossAxisMin",
        "h",
        "w",
        "y0",
        "alignSelf",
        "i",
        "l0",
        "Y0",
        "order",
        "j",
        "F",
        "W",
        "()F",
        "L0",
        "grow",
        "k",
        "r0",
        "a1",
        "shrink",
        "l",
        "J",
        "O",
        "()J",
        "C0",
        "basis",
        "Landroidx/compose/ui/layout/e1;",
        "m",
        "Landroidx/compose/ui/layout/e1;",
        "h0",
        "()Landroidx/compose/ui/layout/e1;",
        "U0",
        "(Landroidx/compose/ui/layout/e1;)V",
        "measurable",
        "n",
        "_minMainAxisSize",
        "o",
        "_maxContentSize",
        "p",
        "T",
        "H0",
        "flexBaseSize",
        "q",
        "Z",
        "M0",
        "hypotheticalMainSize",
        "r",
        "t0",
        "b1",
        "targetMainSize",
        "s",
        "w0",
        "()Z",
        "K0",
        "(Z)V",
        "isFrozen",
        "t",
        "c0",
        "Q0",
        "mainPosition",
        "u",
        "S",
        "F0",
        "crossPosition",
        "v",
        "Landroidx/compose/ui/layout/t2;",
        "q0",
        "()Landroidx/compose/ui/layout/t2;",
        "Z0",
        "(Landroidx/compose/ui/layout/t2;)V",
        "z",
        "z0",
        "baseline",
        "x",
        "b0",
        "P0",
        "mainAxisSize",
        "y",
        "P",
        "E0",
        "crossAxisSize",
        "s0",
        "fontScale",
        "Y",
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
        "SMAP\nFlexBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexItemInfo\n+ 2 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignSelf$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n+ 5 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n+ 6 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignItems$Companion\n+ 7 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,2499:1\n1458#2:2500\n1481#2:2502\n1481#2:2503\n1481#2:2512\n1458#2:2515\n1481#2:2516\n1#3:2501\n93#4,4:2504\n93#4,4:2508\n2059#5:2513\n1423#6:2514\n169#7:2517\n166#7:2518\n175#7:2519\n172#7:2520\n*S KotlinDebug\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexItemInfo\n*L\n2344#1:2500\n2315#1:2502\n2321#1:2503\n2378#1:2512\n2379#1:2515\n2386#1:2516\n2331#1:2504,4\n2336#1:2508,4\n2379#1:2513\n2379#1:2514\n2390#1:2517\n2391#1:2518\n2392#1:2519\n2393#1:2520\n*E\n"
    }
.end annotation


# static fields
.field public static final z:I


# instance fields
.field private a:Landroidx/compose/ui/layout/a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Landroidx/compose/foundation/layout/i;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:F

.field private k:F

.field private l:J

.field private m:Landroidx/compose/ui/layout/e1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:I

.field private o:I

.field private p:I

.field private q:I

.field private r:I

.field private s:Z

.field private t:I

.field private u:I

.field private v:Landroidx/compose/ui/layout/t2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:I

.field private x:I

.field private y:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Landroidx/compose/foundation/layout/e3;->e()Landroidx/compose/ui/unit/e;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/foundation/layout/w8;->c:Landroidx/compose/ui/unit/e;

    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, Landroidx/compose/foundation/layout/w8;->h:I

    .line 13
    const/high16 v0, 0x3f800000    # 1.0f

    .line 15
    iput v0, p0, Landroidx/compose/foundation/layout/w8;->k:F

    .line 17
    sget-object v0, Landroidx/compose/foundation/layout/z2;->b:Landroidx/compose/foundation/layout/z2$a;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/foundation/layout/z2;->a()J

    .line 25
    move-result-wide v0

    .line 26
    iput-wide v0, p0, Landroidx/compose/foundation/layout/w8;->l:J

    .line 28
    const/4 v0, -0x1

    .line 29
    iput v0, p0, Landroidx/compose/foundation/layout/w8;->n:I

    .line 31
    iput v0, p0, Landroidx/compose/foundation/layout/w8;->o:I

    .line 33
    const/high16 v0, -0x80000000

    .line 35
    iput v0, p0, Landroidx/compose/foundation/layout/w8;->w:I

    .line 37
    return-void
.end method

.method public static synthetic i(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/j1;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/w8;->o(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/j1;)I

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
.method public final C0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/layout/w8;->l:J

    .line 3
    return-void
.end method

.method public D4(F)V
    .locals 2
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/z2;->b:Landroidx/compose/foundation/layout/z2$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/layout/z2$a;->b(F)J

    .line 6
    move-result-wide v0

    .line 7
    iput-wide v0, p0, Landroidx/compose/foundation/layout/w8;->l:J

    .line 9
    return-void
.end method

.method public final E0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->y:I

    .line 3
    return-void
.end method

.method public Ea(F)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "Flex grow cannot be negative: "

    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lw/a;->f(Ljava/lang/String;)V

    .line 28
    :cond_1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->j:F

    .line 30
    return-void
.end method

.method public final F0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->u:I

    .line 3
    return-void
.end method

.method public final G(Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/u8;)I
    .locals 3
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/u8;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w8;->b:Landroidx/compose/foundation/layout/i;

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
    iget-object v0, p0, Landroidx/compose/foundation/layout/w8;->a:Landroidx/compose/ui/layout/a;

    .line 15
    const/high16 v1, -0x80000000

    .line 17
    if-eqz v0, :cond_3

    .line 19
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-interface {p1, v0}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 25
    move-result p2

    .line 26
    if-eq p2, v1, :cond_1

    .line 28
    return p2

    .line 29
    :cond_1
    iget-object p2, p0, Landroidx/compose/foundation/layout/w8;->a:Landroidx/compose/ui/layout/a;

    .line 31
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 34
    instance-of p2, p2, Landroidx/compose/ui/layout/t3;

    .line 36
    if-eqz p2, :cond_2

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
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->h:I

    .line 50
    const/4 v2, 0x5

    .line 51
    if-ne v0, v2, :cond_4

    .line 53
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/layout/u8;->L(Landroidx/compose/ui/layout/t2;)I

    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :cond_4
    invoke-virtual {p2}, Landroidx/compose/foundation/layout/u8;->G()I

    .line 61
    move-result v0

    .line 62
    const/4 v2, 0x4

    .line 63
    if-ne v0, v2, :cond_5

    .line 65
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->h:I

    .line 67
    if-nez v0, :cond_5

    .line 69
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/layout/u8;->L(Landroidx/compose/ui/layout/t2;)I

    .line 72
    move-result p1

    .line 73
    return p1

    .line 74
    :cond_5
    return v1
.end method

.method public H(J)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w8;->c:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final H0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->p:I

    .line 3
    return-void
.end method

.method public final K0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/w8;->s:Z

    .line 3
    return-void
.end method

.method public final L()Landroidx/compose/foundation/layout/i;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w8;->b:Landroidx/compose/foundation/layout/i;

    .line 3
    return-object v0
.end method

.method public final L0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->j:F

    .line 3
    return-void
.end method

.method public final M()Landroidx/compose/ui/layout/a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w8;->a:Landroidx/compose/ui/layout/a;

    .line 3
    return-object v0
.end method

.method public final M0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->q:I

    .line 3
    return-void
.end method

.method public final O()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/layout/w8;->l:J

    .line 3
    return-wide v0
.end method

.method public O2(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->h:I

    .line 3
    return-void
.end method

.method public final P()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->y:I

    .line 3
    return v0
.end method

.method public final P0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->x:I

    .line 3
    return-void
.end method

.method public final Q0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->t:I

    .line 3
    return-void
.end method

.method public Q6()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->d:I

    .line 3
    return v0
.end method

.method public final S()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->u:I

    .line 3
    return v0
.end method

.method public final T()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->p:I

    .line 3
    return v0
.end method

.method public T0(Landroidx/compose/ui/layout/a;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    iput v0, p0, Landroidx/compose/foundation/layout/w8;->h:I

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/w8;->a:Landroidx/compose/ui/layout/a;

    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Landroidx/compose/foundation/layout/w8;->b:Landroidx/compose/foundation/layout/i;

    .line 9
    return-void
.end method

.method public final U0(Landroidx/compose/ui/layout/e1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/w8;->m:Landroidx/compose/ui/layout/e1;

    .line 3
    return-void
.end method

.method public U9(F)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "Flex shrink cannot be negative: "

    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lw/a;->f(Ljava/lang/String;)V

    .line 28
    :cond_1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->k:F

    .line 30
    return-void
.end method

.method public V8(F)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/z2;->b:Landroidx/compose/foundation/layout/z2$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/layout/z2$a;->a(F)J

    .line 6
    move-result-wide v0

    .line 7
    iput-wide v0, p0, Landroidx/compose/foundation/layout/w8;->l:J

    .line 9
    return-void
.end method

.method public final W()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->j:F

    .line 3
    return v0
.end method

.method public W6()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->e:I

    .line 3
    return v0
.end method

.method public final Y()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->h:I

    .line 3
    const/4 v1, 0x5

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

.method public final Y0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->i:I

    .line 3
    return-void
.end method

.method public final Z()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->q:I

    .line 3
    return v0
.end method

.method public final Z0(Landroidx/compose/ui/layout/t2;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/w8;->v:Landroidx/compose/ui/layout/t2;

    .line 3
    return-void
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w8;->c:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final a1(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->k:F

    .line 3
    return-void
.end method

.method public final b0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->x:I

    .line 3
    return v0
.end method

.method public final b1(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->r:I

    .line 3
    return-void
.end method

.method public b2()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->g:I

    .line 3
    return v0
.end method

.method public final c0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->t:I

    .line 3
    return v0
.end method

.method public final e0(Z)I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->o:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_2

    .line 6
    const/4 v0, 0x0

    .line 7
    const v1, 0x7fffffff

    .line 10
    if-eqz p1, :cond_0

    .line 12
    iget-object p1, p0, Landroidx/compose/foundation/layout/w8;->m:Landroidx/compose/ui/layout/e1;

    .line 14
    if-eqz p1, :cond_1

    .line 16
    invoke-interface {p1, v1}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/layout/w8;->m:Landroidx/compose/ui/layout/e1;

    .line 23
    if-eqz p1, :cond_1

    .line 25
    invoke-interface {p1, v1}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 28
    move-result v0

    .line 29
    :cond_1
    :goto_0
    iput v0, p0, Landroidx/compose/foundation/layout/w8;->o:I

    .line 31
    :cond_2
    iget p1, p0, Landroidx/compose/foundation/layout/w8;->o:I

    .line 33
    return p1
.end method

.method public final h0()Landroidx/compose/ui/layout/e1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w8;->m:Landroidx/compose/ui/layout/e1;

    .line 3
    return-object v0
.end method

.method public i0(F)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w8;->c:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final j0(Z)I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->n:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_2

    .line 6
    const/4 v0, 0x0

    .line 7
    const v1, 0x7fffffff

    .line 10
    if-eqz p1, :cond_0

    .line 12
    iget-object p1, p0, Landroidx/compose/foundation/layout/w8;->m:Landroidx/compose/ui/layout/e1;

    .line 14
    if-eqz p1, :cond_1

    .line 16
    invoke-interface {p1, v1}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/layout/w8;->m:Landroidx/compose/ui/layout/e1;

    .line 23
    if-eqz p1, :cond_1

    .line 25
    invoke-interface {p1, v1}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 28
    move-result v0

    .line 29
    :cond_1
    :goto_0
    iput v0, p0, Landroidx/compose/foundation/layout/w8;->n:I

    .line 31
    :cond_2
    iget p1, p0, Landroidx/compose/foundation/layout/w8;->n:I

    .line 33
    return p1
.end method

.method public final l0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->i:I

    .line 3
    return v0
.end method

.method public n5(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->i:I

    .line 3
    return-void
.end method

.method public o3(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/layout/w8;->l:J

    .line 3
    return-void
.end method

.method public final q0()Landroidx/compose/ui/layout/t2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w8;->v:Landroidx/compose/ui/layout/t2;

    .line 3
    return-object v0
.end method

.method public final r0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->k:F

    .line 3
    return v0
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w8;->c:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final t0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->r:I

    .line 3
    return v0
.end method

.method public final w()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->h:I

    .line 3
    return v0
.end method

.method public final w0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/w8;->s:Z

    .line 3
    return v0
.end method

.method public final x0(Landroidx/compose/ui/unit/e;J)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/w8;->c:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->d:I

    .line 9
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 12
    move-result p1

    .line 13
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->e:I

    .line 15
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 18
    move-result p1

    .line 19
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->f:I

    .line 21
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 24
    move-result p1

    .line 25
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->g:I

    .line 27
    return-void
.end method

.method public x2()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->f:I

    .line 3
    return v0
.end method

.method public final y0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->h:I

    .line 3
    return-void
.end method

.method public final z()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w8;->w:I

    .line 3
    return v0
.end method

.method public final z0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w8;->w:I

    .line 3
    return-void
.end method

.method public z8(Lkotlin/jvm/functions/Function1;)V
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
    const/4 v0, 0x5

    .line 2
    iput v0, p0, Landroidx/compose/foundation/layout/w8;->h:I

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/compose/foundation/layout/w8;->a:Landroidx/compose/ui/layout/a;

    .line 7
    new-instance v0, Landroidx/compose/foundation/layout/v8;

    .line 9
    invoke-direct {v0, p1}, Landroidx/compose/foundation/layout/v8;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 12
    iput-object v0, p0, Landroidx/compose/foundation/layout/w8;->b:Landroidx/compose/foundation/layout/i;

    .line 14
    return-void
.end method

.class public final Landroidx/compose/ui/draw/c;
.super Landroidx/compose/ui/g0$d;
.source "Shadow.kt"

# interfaces
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/node/s1;
.implements Landroidx/compose/ui/draw/v;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nShadow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/BlockDropShadowNode\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,895:1\n635#2:896\n1#3:897\n65#4:898\n69#4:901\n60#5:899\n70#5:902\n53#5,3:904\n23#6:900\n193#7:903\n*S KotlinDebug\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/BlockDropShadowNode\n*L\n720#1:896\n794#1:898\n794#1:901\n794#1:899\n794#1:902\n794#1:904,3\n794#1:900\n794#1:903\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0010\u0007\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B(\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0008\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ.\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0008\t\u00a2\u0006\u0004\u0008\u0015\u0010\u000cJ\u0013\u0010\u0017\u001a\u00020\u0008*\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u000eJ\u001a\u0010\u001d\u001a\u00020\u001c2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008 \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0016\u0010/\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R$\u0010\u0006\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00058\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u00081\u00102\"\u0004\u00083\u00104RF\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0008\t2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0008\t8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u00085\u00106\"\u0004\u00087\u00108R*\u0010@\u001a\u0002092\u0006\u00100\u001a\u0002098\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R*\u0010D\u001a\u0002092\u0006\u00100\u001a\u0002098\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008A\u0010;\u001a\u0004\u0008B\u0010=\"\u0004\u0008C\u0010?R*\u0010L\u001a\u00020E2\u0006\u00100\u001a\u00020E8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008F\u0010G\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010KR*\u0010Q\u001a\u00020M2\u0006\u00100\u001a\u00020M8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008N\u0010G\u001a\u0004\u0008O\u0010I\"\u0004\u0008P\u0010KR.\u0010Y\u001a\u0004\u0018\u00010R2\u0008\u00100\u001a\u0004\u0018\u00010R8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010XR*\u0010]\u001a\u0002092\u0006\u00100\u001a\u0002098\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008Z\u0010;\u001a\u0004\u0008[\u0010=\"\u0004\u0008\\\u0010?R*\u0010d\u001a\u00020^2\u0006\u00100\u001a\u00020^8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008_\u0010`\u001a\u0004\u0008a\u0010!\"\u0004\u0008b\u0010cR\u0014\u0010f\u001a\u0002098VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008e\u0010=R\u0014\u0010h\u001a\u0002098VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010=\u00a8\u0006i"
    }
    d2 = {
        "Landroidx/compose/ui/draw/c;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/ui/draw/v;",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Lkotlin/Function1;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "<init>",
        "(Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function1;)V",
        "lc",
        "()V",
        "Landroidx/compose/ui/graphics/shadow/e;",
        "ic",
        "()Landroidx/compose/ui/graphics/shadow/e;",
        "hc",
        "Pb",
        "r0",
        "kc",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "X7",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "Landroidx/compose/ui/unit/e;",
        "p",
        "Landroidx/compose/ui/unit/e;",
        "densityObject",
        "Landroidx/compose/ui/graphics/shadow/l;",
        "q",
        "Landroidx/compose/ui/graphics/shadow/l;",
        "targetShadow",
        "r",
        "Landroidx/compose/ui/graphics/shadow/e;",
        "shadowPainter",
        "s",
        "Z",
        "blockRead",
        "value",
        "t",
        "Landroidx/compose/ui/graphics/j5;",
        "Y4",
        "(Landroidx/compose/ui/graphics/j5;)V",
        "u",
        "Lkotlin/jvm/functions/Function1;",
        "jc",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "v",
        "F",
        "getRadius",
        "()F",
        "M2",
        "(F)V",
        "radius",
        "w",
        "H7",
        "B4",
        "spread",
        "Lo0/g;",
        "x",
        "J",
        "V4",
        "()J",
        "R9",
        "(J)V",
        "offset",
        "Landroidx/compose/ui/graphics/h2;",
        "y",
        "l",
        "R",
        "color",
        "Landroidx/compose/ui/graphics/x1;",
        "z",
        "Landroidx/compose/ui/graphics/x1;",
        "u0",
        "()Landroidx/compose/ui/graphics/x1;",
        "g9",
        "(Landroidx/compose/ui/graphics/x1;)V",
        "brush",
        "A",
        "getAlpha",
        "setAlpha",
        "alpha",
        "Landroidx/compose/ui/graphics/n1;",
        "B",
        "I",
        "h",
        "f",
        "(I)V",
        "blendMode",
        "a",
        "density",
        "s0",
        "fontScale",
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
        "SMAP\nShadow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/BlockDropShadowNode\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,895:1\n635#2:896\n1#3:897\n65#4:898\n69#4:901\n60#5:899\n70#5:902\n53#5,3:904\n23#6:900\n193#7:903\n*S KotlinDebug\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/BlockDropShadowNode\n*L\n720#1:896\n794#1:898\n794#1:901\n794#1:899\n794#1:902\n794#1:904,3\n794#1:900\n794#1:903\n*E\n"
    }
.end annotation


# static fields
.field public static final C:I


# instance fields
.field private A:F

.field private B:I

.field private p:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private q:Landroidx/compose/ui/graphics/shadow/l;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private r:Landroidx/compose/ui/graphics/shadow/e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private s:Z

.field private t:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draw/v;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:F

.field private w:F

.field private x:J

.field private y:J

.field private z:Landroidx/compose/ui/graphics/x1;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/j5;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draw/v;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/draw/c;->t:Landroidx/compose/ui/graphics/j5;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/draw/c;->u:Lkotlin/jvm/functions/Function1;

    .line 8
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Lo0/g;->c()J

    .line 16
    move-result-wide p1

    .line 17
    iput-wide p1, p0, Landroidx/compose/ui/draw/c;->x:J

    .line 19
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 27
    move-result-wide p1

    .line 28
    iput-wide p1, p0, Landroidx/compose/ui/draw/c;->y:J

    .line 30
    const/high16 p1, 0x3f800000    # 1.0f

    .line 32
    iput p1, p0, Landroidx/compose/ui/draw/c;->A:F

    .line 34
    sget-object p1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 36
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 42
    move-result p1

    .line 43
    iput p1, p0, Landroidx/compose/ui/draw/c;->B:I

    .line 45
    return-void
.end method

.method private final Y4(Landroidx/compose/ui/graphics/j5;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/c;->t:Landroidx/compose/ui/graphics/j5;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/compose/ui/draw/c;->t:Landroidx/compose/ui/graphics/j5;

    .line 11
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->hc()V

    .line 14
    :cond_0
    return-void
.end method

.method public static final synthetic gc(Landroidx/compose/ui/draw/c;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/draw/c;->u:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object p0
.end method

.method private final hc()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/ui/draw/c;->q:Landroidx/compose/ui/graphics/shadow/l;

    .line 4
    iput-object v0, p0, Landroidx/compose/ui/draw/c;->r:Landroidx/compose/ui/graphics/shadow/e;

    .line 6
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 9
    return-void
.end method

.method private final ic()Landroidx/compose/ui/graphics/shadow/e;
    .locals 15

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/draw/c;->s:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/draw/c;->s:Z

    .line 8
    invoke-static {p0}, Landroidx/compose/ui/draw/f0;->a(Landroidx/compose/ui/draw/g0;)V

    .line 11
    new-instance v0, Landroidx/compose/ui/draw/c$a;

    .line 13
    invoke-direct {v0, p0}, Landroidx/compose/ui/draw/c$a;-><init>(Landroidx/compose/ui/draw/c;)V

    .line 16
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/draw/c;->q:Landroidx/compose/ui/graphics/shadow/l;

    .line 21
    iget-object v1, p0, Landroidx/compose/ui/draw/c;->r:Landroidx/compose/ui/graphics/shadow/e;

    .line 23
    iget-object v4, p0, Landroidx/compose/ui/draw/c;->z:Landroidx/compose/ui/graphics/x1;

    .line 25
    iget v2, p0, Landroidx/compose/ui/draw/c;->v:F

    .line 27
    invoke-virtual {p0}, Landroidx/compose/ui/draw/c;->a()F

    .line 30
    move-result v3

    .line 31
    div-float v3, v2, v3

    .line 33
    iget v2, p0, Landroidx/compose/ui/draw/c;->w:F

    .line 35
    invoke-virtual {p0}, Landroidx/compose/ui/draw/c;->a()F

    .line 38
    move-result v5

    .line 39
    div-float v5, v2, v5

    .line 41
    iget-wide v6, p0, Landroidx/compose/ui/draw/c;->x:J

    .line 43
    const/16 v2, 0x20

    .line 45
    shr-long/2addr v6, v2

    .line 46
    long-to-int v6, v6

    .line 47
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 50
    move-result v6

    .line 51
    invoke-virtual {p0}, Landroidx/compose/ui/draw/c;->a()F

    .line 54
    move-result v7

    .line 55
    div-float/2addr v6, v7

    .line 56
    iget-wide v7, p0, Landroidx/compose/ui/draw/c;->x:J

    .line 58
    const-wide v9, 0xffffffffL

    .line 63
    and-long/2addr v7, v9

    .line 64
    long-to-int v7, v7

    .line 65
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 68
    move-result v7

    .line 69
    invoke-virtual {p0}, Landroidx/compose/ui/draw/c;->a()F

    .line 72
    move-result v8

    .line 73
    div-float/2addr v7, v8

    .line 74
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 77
    move-result v6

    .line 78
    int-to-long v11, v6

    .line 79
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 82
    move-result v6

    .line 83
    int-to-long v6, v6

    .line 84
    shl-long/2addr v11, v2

    .line 85
    and-long/2addr v6, v9

    .line 86
    or-long/2addr v6, v11

    .line 87
    if-eqz v1, :cond_2

    .line 89
    if-eqz v0, :cond_2

    .line 91
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/shadow/l;->g()F

    .line 94
    move-result v2

    .line 95
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_2

    .line 101
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/shadow/l;->h()F

    .line 104
    move-result v2

    .line 105
    invoke-static {v2, v5}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_2

    .line 111
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/shadow/l;->e()J

    .line 114
    move-result-wide v8

    .line 115
    iget-wide v10, p0, Landroidx/compose/ui/draw/c;->y:J

    .line 117
    invoke-static {v8, v9, v10, v11}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_2

    .line 123
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/shadow/l;->d()Landroidx/compose/ui/graphics/x1;

    .line 126
    move-result-object v2

    .line 127
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    move-result v2

    .line 131
    if-eqz v2, :cond_2

    .line 133
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/shadow/l;->b()F

    .line 136
    move-result v2

    .line 137
    iget v8, p0, Landroidx/compose/ui/draw/c;->A:F

    .line 139
    cmpg-float v2, v2, v8

    .line 141
    if-nez v2, :cond_2

    .line 143
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/shadow/l;->c()I

    .line 146
    move-result v2

    .line 147
    iget v8, p0, Landroidx/compose/ui/draw/c;->B:I

    .line 149
    if-ne v2, v8, :cond_2

    .line 151
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/shadow/l;->f()J

    .line 154
    move-result-wide v8

    .line 155
    invoke-static {v8, v9, v6, v7}, Landroidx/compose/ui/unit/k;->h(JJ)Z

    .line 158
    move-result v0

    .line 159
    if-nez v0, :cond_1

    .line 161
    goto :goto_0

    .line 162
    :cond_1
    return-object v1

    .line 163
    :cond_2
    :goto_0
    if-eqz v4, :cond_3

    .line 165
    new-instance v2, Landroidx/compose/ui/graphics/shadow/l;

    .line 167
    iget v8, p0, Landroidx/compose/ui/draw/c;->A:F

    .line 169
    iget v9, p0, Landroidx/compose/ui/draw/c;->B:I

    .line 171
    const/4 v10, 0x0

    .line 172
    invoke-direct/range {v2 .. v10}, Landroidx/compose/ui/graphics/shadow/l;-><init>(FLandroidx/compose/ui/graphics/x1;FJFILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 175
    goto :goto_1

    .line 176
    :cond_3
    new-instance v0, Landroidx/compose/ui/graphics/shadow/l;

    .line 178
    move-wide v10, v6

    .line 179
    iget-wide v7, p0, Landroidx/compose/ui/draw/c;->y:J

    .line 181
    iget v12, p0, Landroidx/compose/ui/draw/c;->A:F

    .line 183
    iget v13, p0, Landroidx/compose/ui/draw/c;->B:I

    .line 185
    const/4 v14, 0x0

    .line 186
    move v6, v3

    .line 187
    move v9, v5

    .line 188
    move-object v5, v0

    .line 189
    invoke-direct/range {v5 .. v14}, Landroidx/compose/ui/graphics/shadow/l;-><init>(FJFJFILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 192
    move-object v2, v5

    .line 193
    :goto_1
    iput-object v2, p0, Landroidx/compose/ui/draw/c;->q:Landroidx/compose/ui/graphics/shadow/l;

    .line 195
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 198
    move-result-object v0

    .line 199
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 202
    move-result-object v0

    .line 203
    invoke-interface {v0}, Landroidx/compose/ui/graphics/f3;->a()Landroidx/compose/ui/graphics/shadow/m;

    .line 206
    move-result-object v0

    .line 207
    iget-object v1, p0, Landroidx/compose/ui/draw/c;->t:Landroidx/compose/ui/graphics/j5;

    .line 209
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/graphics/shadow/m;->c(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/e;

    .line 212
    move-result-object v0

    .line 213
    iput-object v0, p0, Landroidx/compose/ui/draw/c;->r:Landroidx/compose/ui/graphics/shadow/e;

    .line 215
    return-object v0
.end method

.method private final jc(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draw/v;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/c;->u:Lkotlin/jvm/functions/Function1;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Landroidx/compose/ui/draw/c;->u:Lkotlin/jvm/functions/Function1;

    .line 7
    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Landroidx/compose/ui/draw/c;->s:Z

    .line 10
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 13
    :cond_0
    return-void
.end method

.method private final lc()V
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/draw/c;->p:Landroidx/compose/ui/unit/e;

    .line 11
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    iput-object v0, p0, Landroidx/compose/ui/draw/c;->p:Landroidx/compose/ui/unit/e;

    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Landroidx/compose/ui/draw/c;->s:Z

    .line 22
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->hc()V

    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public B4(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/c;->w:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/compose/ui/draw/c;->w:F

    .line 10
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->hc()V

    .line 13
    return-void
.end method

.method public H7()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/c;->w:F

    .line 3
    return v0
.end method

.method public M2(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/c;->v:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/compose/ui/draw/c;->v:F

    .line 10
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->hc()V

    .line 13
    return-void
.end method

.method public Pb()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->lc()V

    .line 4
    return-void
.end method

.method public R(J)V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x10

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 16
    move-result-wide p1

    .line 17
    :goto_0
    iget-wide v0, p0, Landroidx/compose/ui/draw/c;->y:J

    .line 19
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    iput-wide p1, p0, Landroidx/compose/ui/draw/c;->y:J

    .line 27
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->hc()V

    .line 30
    :cond_1
    return-void
.end method

.method public R9(J)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/draw/c;->x:J

    .line 3
    invoke-static {v0, v1, p1, p2}, Lo0/g;->l(JJ)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-wide p1, p0, Landroidx/compose/ui/draw/c;->x:J

    .line 11
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 14
    :cond_0
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->ic()Landroidx/compose/ui/graphics/shadow/e;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 8
    move-result-wide v2

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x6

    .line 12
    const/4 v7, 0x0

    .line 13
    move-object v1, p1

    .line 14
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/painter/e;->h(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/ui/graphics/i2;ILjava/lang/Object;)V

    .line 17
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 20
    return-void
.end method

.method public V4()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/draw/c;->x:J

    .line 3
    return-wide v0
.end method

.method public X7()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/draw/c;->s:Z

    .line 4
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->hc()V

    .line 7
    return-void
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/c;->p:Landroidx/compose/ui/unit/e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 12
    return v0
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
    if-eqz p1, :cond_7

    .line 8
    instance-of v2, p1, Landroidx/compose/ui/draw/c;

    .line 10
    if-nez v2, :cond_1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget v2, p0, Landroidx/compose/ui/draw/c;->A:F

    .line 15
    check-cast p1, Landroidx/compose/ui/draw/c;

    .line 17
    iget v3, p1, Landroidx/compose/ui/draw/c;->A:F

    .line 19
    cmpg-float v2, v2, v3

    .line 21
    if-nez v2, :cond_7

    .line 23
    iget-object v2, p0, Landroidx/compose/ui/draw/c;->t:Landroidx/compose/ui/graphics/j5;

    .line 25
    iget-object v3, p1, Landroidx/compose/ui/draw/c;->t:Landroidx/compose/ui/graphics/j5;

    .line 27
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_2

    .line 33
    return v1

    .line 34
    :cond_2
    iget-object v2, p0, Landroidx/compose/ui/draw/c;->u:Lkotlin/jvm/functions/Function1;

    .line 36
    iget-object v3, p1, Landroidx/compose/ui/draw/c;->u:Lkotlin/jvm/functions/Function1;

    .line 38
    if-eq v2, v3, :cond_3

    .line 40
    return v1

    .line 41
    :cond_3
    iget v2, p0, Landroidx/compose/ui/draw/c;->v:F

    .line 43
    iget v3, p1, Landroidx/compose/ui/draw/c;->v:F

    .line 45
    cmpg-float v2, v2, v3

    .line 47
    if-nez v2, :cond_7

    .line 49
    iget v2, p0, Landroidx/compose/ui/draw/c;->w:F

    .line 51
    iget v3, p1, Landroidx/compose/ui/draw/c;->w:F

    .line 53
    cmpg-float v2, v2, v3

    .line 55
    if-nez v2, :cond_7

    .line 57
    iget-wide v2, p0, Landroidx/compose/ui/draw/c;->x:J

    .line 59
    iget-wide v4, p1, Landroidx/compose/ui/draw/c;->x:J

    .line 61
    invoke-static {v2, v3, v4, v5}, Lo0/g;->l(JJ)Z

    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_4

    .line 67
    return v1

    .line 68
    :cond_4
    iget-wide v2, p0, Landroidx/compose/ui/draw/c;->y:J

    .line 70
    iget-wide v4, p1, Landroidx/compose/ui/draw/c;->y:J

    .line 72
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_5

    .line 78
    return v1

    .line 79
    :cond_5
    iget-object v2, p0, Landroidx/compose/ui/draw/c;->z:Landroidx/compose/ui/graphics/x1;

    .line 81
    iget-object v3, p1, Landroidx/compose/ui/draw/c;->z:Landroidx/compose/ui/graphics/x1;

    .line 83
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    move-result v2

    .line 87
    if-nez v2, :cond_6

    .line 89
    return v1

    .line 90
    :cond_6
    iget v2, p0, Landroidx/compose/ui/draw/c;->B:I

    .line 92
    iget p1, p1, Landroidx/compose/ui/draw/c;->B:I

    .line 94
    if-ne v2, p1, :cond_7

    .line 96
    return v0

    .line 97
    :cond_7
    :goto_0
    return v1
.end method

.method public f(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/c;->B:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/compose/ui/draw/c;->B:I

    .line 8
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->hc()V

    .line 11
    return-void
.end method

.method public g9(Landroidx/compose/ui/graphics/x1;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/c;->z:Landroidx/compose/ui/graphics/x1;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/compose/ui/draw/c;->z:Landroidx/compose/ui/graphics/x1;

    .line 11
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->hc()V

    .line 14
    :cond_0
    return-void
.end method

.method public getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/c;->A:F

    .line 3
    return v0
.end method

.method public getRadius()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/c;->v:F

    .line 3
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/c;->B:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/c;->A:F

    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/ui/draw/c;->t:Landroidx/compose/ui/graphics/j5;

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, Landroidx/compose/ui/draw/c;->u:Lkotlin/jvm/functions/Function1;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    iget v2, p0, Landroidx/compose/ui/draw/c;->v:F

    .line 28
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 31
    move-result v0

    .line 32
    iget v2, p0, Landroidx/compose/ui/draw/c;->w:F

    .line 34
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 37
    move-result v0

    .line 38
    iget-wide v2, p0, Landroidx/compose/ui/draw/c;->x:J

    .line 40
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 43
    move-result v0

    .line 44
    iget-wide v2, p0, Landroidx/compose/ui/draw/c;->y:J

    .line 46
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/h2;->K(J)I

    .line 49
    move-result v2

    .line 50
    add-int/2addr v2, v0

    .line 51
    mul-int/2addr v2, v1

    .line 52
    iget-object v0, p0, Landroidx/compose/ui/draw/c;->z:Landroidx/compose/ui/graphics/x1;

    .line 54
    if-eqz v0, :cond_0

    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 59
    move-result v0

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/4 v0, 0x0

    .line 62
    :goto_0
    add-int/2addr v2, v0

    .line 63
    mul-int/2addr v2, v1

    .line 64
    iget v0, p0, Landroidx/compose/ui/draw/c;->B:I

    .line 66
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 69
    move-result v0

    .line 70
    add-int/2addr v0, v2

    .line 71
    return v0
.end method

.method public final kc(Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/j5;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draw/v;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/draw/c;->Y4(Landroidx/compose/ui/graphics/j5;)V

    .line 4
    invoke-direct {p0, p2}, Landroidx/compose/ui/draw/c;->jc(Lkotlin/jvm/functions/Function1;)V

    .line 7
    return-void
.end method

.method public l()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/draw/c;->y:J

    .line 3
    return-wide v0
.end method

.method public r0()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->lc()V

    .line 10
    :cond_0
    return-void
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/c;->p:Landroidx/compose/ui/unit/e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 12
    return v0
.end method

.method public setAlpha(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/c;->A:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/compose/ui/draw/c;->A:F

    .line 10
    invoke-direct {p0}, Landroidx/compose/ui/draw/c;->hc()V

    .line 13
    return-void
.end method

.method public u0()Landroidx/compose/ui/graphics/x1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/c;->z:Landroidx/compose/ui/graphics/x1;

    .line 3
    return-object v0
.end method

.class public final Landroidx/compose/ui/graphics/g0;
.super Ljava/lang/Object;
.source "AndroidCanvas.android.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/z1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidCanvas.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,368:1\n36#2,5:369\n36#2,5:384\n65#3:374\n69#3:377\n65#3:379\n69#3:382\n65#3:389\n69#3:392\n65#3:406\n69#3:409\n65#3:412\n69#3:415\n60#4:375\n70#4:378\n60#4:380\n70#4:383\n60#4:390\n70#4:393\n85#4:396\n90#4:398\n85#4:400\n90#4:402\n60#4:407\n70#4:410\n60#4:413\n70#4:416\n23#5:376\n23#5:381\n23#5:391\n23#5:394\n23#5:408\n23#5:414\n54#6:395\n59#6:397\n54#6:399\n59#6:401\n35#7,3:403\n39#7:411\n*S KotlinDebug\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas\n*L\n132#1:369,5\n195#1:384,5\n143#1:374\n143#1:377\n168#1:379\n168#1:382\n202#1:389\n203#1:392\n267#1:406\n267#1:409\n289#1:412\n289#1:415\n143#1:375\n143#1:378\n168#1:380\n168#1:383\n202#1:390\n203#1:393\n229#1:396\n230#1:398\n235#1:400\n236#1:402\n267#1:407\n267#1:410\n289#1:413\n289#1:416\n143#1:376\n168#1:381\n202#1:391\n203#1:394\n267#1:408\n289#1:414\n229#1:395\n230#1:397\n235#1:399\n236#1:401\n266#1:403,3\n266#1:411\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0014\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ-\u0010\u000e\u001a\u00020\t2\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0003J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008!\u0010\u001eJ\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u001f\u0010%\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008%\u0010\u001eJ\u0017\u0010(\u001a\u00020\t2\u0006\u0010\'\u001a\u00020&H\u0016\u00a2\u0006\u0004\u0008(\u0010)J7\u00100\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020.H\u0016\u00a2\u0006\u0004\u00080\u00101J\u001f\u00104\u001a\u00020\t2\u0006\u00103\u001a\u0002022\u0006\u0010/\u001a\u00020.H\u0016\u00a2\u0006\u0004\u00084\u00105J\u0011\u00107\u001a\u000206*\u00020.\u00a2\u0006\u0004\u00087\u00108J\'\u0010;\u001a\u00020\t2\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008;\u0010<J7\u0010=\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008=\u0010>JG\u0010A\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u001a2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008A\u0010BJ7\u0010C\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008C\u0010>J\'\u0010F\u001a\u00020\t2\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u001a2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008F\u0010GJO\u0010L\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010H\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020J2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008L\u0010MJ\u001f\u0010N\u001a\u00020\t2\u0006\u00103\u001a\u0002022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008N\u0010OJ\'\u0010S\u001a\u00020\t2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008S\u0010TJ?\u0010[\u001a\u00020\t2\u0006\u0010Q\u001a\u00020P2\u0006\u0010V\u001a\u00020U2\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020U2\u0006\u0010Z\u001a\u00020W2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008[\u0010\\J-\u0010_\u001a\u00020\t2\u0006\u0010^\u001a\u00020]2\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008_\u0010`J\u000f\u0010a\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008a\u0010\u0003J\u000f\u0010b\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008b\u0010\u0003J\'\u0010c\u001a\u00020\t2\u0006\u0010^\u001a\u00020]2\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008c\u0010dJ\'\u0010i\u001a\u00020\t2\u0006\u0010f\u001a\u00020e2\u0006\u0010h\u001a\u00020g2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008i\u0010jR(\u0010r\u001a\u00020k8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000e\u0010l\u0012\u0004\u0008q\u0010\u0003\u001a\u0004\u0008m\u0010n\"\u0004\u0008o\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010t\u00a8\u0006w"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/g0;",
        "Landroidx/compose/ui/graphics/z1;",
        "<init>",
        "()V",
        "",
        "Lo0/g;",
        "points",
        "Landroidx/compose/ui/graphics/a4;",
        "paint",
        "",
        "Q",
        "(Ljava/util/List;Landroidx/compose/ui/graphics/a4;)V",
        "",
        "stepBy",
        "a",
        "(Ljava/util/List;Landroidx/compose/ui/graphics/a4;I)V",
        "",
        "S",
        "([FLandroidx/compose/ui/graphics/a4;I)V",
        "R",
        "I",
        "x",
        "Lo0/j;",
        "bounds",
        "L",
        "(Lo0/j;Landroidx/compose/ui/graphics/a4;)V",
        "",
        "dx",
        "dy",
        "c",
        "(FF)V",
        "sx",
        "sy",
        "s",
        "degrees",
        "F",
        "(F)V",
        "H",
        "Landroidx/compose/ui/graphics/v3;",
        "matrix",
        "J",
        "([F)V",
        "left",
        "top",
        "right",
        "bottom",
        "Landroidx/compose/ui/graphics/g2;",
        "clipOp",
        "b",
        "(FFFFI)V",
        "Landroidx/compose/ui/graphics/d4;",
        "path",
        "d",
        "(Landroidx/compose/ui/graphics/d4;I)V",
        "Landroid/graphics/Region$Op;",
        "W",
        "(I)Landroid/graphics/Region$Op;",
        "p1",
        "p2",
        "D",
        "(JJLandroidx/compose/ui/graphics/a4;)V",
        "t",
        "(FFFFLandroidx/compose/ui/graphics/a4;)V",
        "radiusX",
        "radiusY",
        "P",
        "(FFFFFFLandroidx/compose/ui/graphics/a4;)V",
        "u",
        "center",
        "radius",
        "M",
        "(JFLandroidx/compose/ui/graphics/a4;)V",
        "startAngle",
        "sweepAngle",
        "",
        "useCenter",
        "n",
        "(FFFFFFZLandroidx/compose/ui/graphics/a4;)V",
        "K",
        "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V",
        "Landroidx/compose/ui/graphics/l3;",
        "image",
        "topLeftOffset",
        "w",
        "(Landroidx/compose/ui/graphics/l3;JLandroidx/compose/ui/graphics/a4;)V",
        "Landroidx/compose/ui/unit/r;",
        "srcOffset",
        "Landroidx/compose/ui/unit/v;",
        "srcSize",
        "dstOffset",
        "dstSize",
        "h",
        "(Landroidx/compose/ui/graphics/l3;JJJJLandroidx/compose/ui/graphics/a4;)V",
        "Landroidx/compose/ui/graphics/s4;",
        "pointMode",
        "g",
        "(ILjava/util/List;Landroidx/compose/ui/graphics/a4;)V",
        "A",
        "p",
        "i",
        "(I[FLandroidx/compose/ui/graphics/a4;)V",
        "Landroidx/compose/ui/graphics/w5;",
        "vertices",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "k",
        "(Landroidx/compose/ui/graphics/w5;ILandroidx/compose/ui/graphics/a4;)V",
        "Landroid/graphics/Canvas;",
        "Landroid/graphics/Canvas;",
        "T",
        "()Landroid/graphics/Canvas;",
        "V",
        "(Landroid/graphics/Canvas;)V",
        "U",
        "internalCanvas",
        "Landroid/graphics/Rect;",
        "Landroid/graphics/Rect;",
        "srcRect",
        "dstRect",
        "ui-graphics"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/PublishedApi;
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidCanvas.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,368:1\n36#2,5:369\n36#2,5:384\n65#3:374\n69#3:377\n65#3:379\n69#3:382\n65#3:389\n69#3:392\n65#3:406\n69#3:409\n65#3:412\n69#3:415\n60#4:375\n70#4:378\n60#4:380\n70#4:383\n60#4:390\n70#4:393\n85#4:396\n90#4:398\n85#4:400\n90#4:402\n60#4:407\n70#4:410\n60#4:413\n70#4:416\n23#5:376\n23#5:381\n23#5:391\n23#5:394\n23#5:408\n23#5:414\n54#6:395\n59#6:397\n54#6:399\n59#6:401\n35#7,3:403\n39#7:411\n*S KotlinDebug\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas\n*L\n132#1:369,5\n195#1:384,5\n143#1:374\n143#1:377\n168#1:379\n168#1:382\n202#1:389\n203#1:392\n267#1:406\n267#1:409\n289#1:412\n289#1:415\n143#1:375\n143#1:378\n168#1:380\n168#1:383\n202#1:390\n203#1:393\n229#1:396\n230#1:398\n235#1:400\n236#1:402\n267#1:407\n267#1:410\n289#1:413\n289#1:416\n143#1:376\n168#1:381\n202#1:391\n203#1:394\n267#1:408\n289#1:414\n229#1:395\n230#1:397\n235#1:399\n236#1:401\n266#1:403,3\n266#1:411\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private a:Landroid/graphics/Canvas;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroid/graphics/Rect;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroid/graphics/Rect;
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

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Landroidx/compose/ui/graphics/h0;->d()Landroid/graphics/Canvas;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 10
    return-void
.end method

.method private final Q(Ljava/util/List;Landroidx/compose/ui/graphics/a4;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lo0/g;",
            ">;",
            "Landroidx/compose/ui/graphics/a4;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_0

    .line 11
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lo0/g;

    .line 17
    invoke-virtual {v2}, Lo0/g;->B()J

    .line 20
    move-result-wide v2

    .line 21
    iget-object v4, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 23
    const/16 v5, 0x20

    .line 25
    shr-long v5, v2, v5

    .line 27
    long-to-int v5, v5

    .line 28
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    move-result v5

    .line 32
    const-wide v6, 0xffffffffL

    .line 37
    and-long/2addr v2, v6

    .line 38
    long-to-int v2, v2

    .line 39
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 42
    move-result v2

    .line 43
    invoke-static {p2}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v4, v5, v2, v3}, Landroid/graphics/Canvas;->drawPoint(FFLandroid/graphics/Paint;)V

    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    return-void
.end method

.method private final R([FLandroidx/compose/ui/graphics/a4;I)V
    .locals 7

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x4

    .line 3
    if-lt v0, v1, :cond_0

    .line 5
    array-length v0, p1

    .line 6
    rem-int/lit8 v0, v0, 0x2

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-static {p2}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 13
    move-result-object v6

    .line 14
    const/4 p2, 0x0

    .line 15
    :goto_0
    array-length v0, p1

    .line 16
    add-int/lit8 v0, v0, -0x3

    .line 18
    if-ge p2, v0, :cond_0

    .line 20
    aget v2, p1, p2

    .line 22
    add-int/lit8 v0, p2, 0x1

    .line 24
    aget v3, p1, v0

    .line 26
    add-int/lit8 v0, p2, 0x2

    .line 28
    aget v4, p1, v0

    .line 30
    add-int/lit8 v0, p2, 0x3

    .line 32
    aget v5, p1, v0

    .line 34
    iget-object v1, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 36
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 39
    mul-int/lit8 v0, p3, 0x2

    .line 41
    add-int/2addr p2, v0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-void
.end method

.method private final S([FLandroidx/compose/ui/graphics/a4;I)V
    .locals 4

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    rem-int/lit8 v0, v0, 0x2

    .line 4
    if-nez v0, :cond_0

    .line 6
    invoke-static {p2}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 9
    move-result-object p2

    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    array-length v1, p1

    .line 12
    add-int/lit8 v1, v1, -0x1

    .line 14
    if-ge v0, v1, :cond_0

    .line 16
    aget v1, p1, v0

    .line 18
    add-int/lit8 v2, v0, 0x1

    .line 20
    aget v2, p1, v2

    .line 22
    iget-object v3, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 24
    invoke-virtual {v3, v1, v2, p2}, Landroid/graphics/Canvas;->drawPoint(FFLandroid/graphics/Paint;)V

    .line 27
    add-int/2addr v0, p3

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method

.method public static synthetic U()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final a(Ljava/util/List;Landroidx/compose/ui/graphics/a4;I)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lo0/g;",
            ">;",
            "Landroidx/compose/ui/graphics/a4;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    invoke-static {p2}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 11
    move-result-object v7

    .line 12
    const/4 p2, 0x0

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    move-result v0

    .line 17
    add-int/lit8 v0, v0, -0x1

    .line 19
    if-ge p2, v0, :cond_0

    .line 21
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lo0/g;

    .line 27
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 30
    move-result-wide v0

    .line 31
    add-int/lit8 v2, p2, 0x1

    .line 33
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lo0/g;

    .line 39
    invoke-virtual {v2}, Lo0/g;->B()J

    .line 42
    move-result-wide v2

    .line 43
    move-wide v3, v2

    .line 44
    iget-object v2, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 46
    const/16 v5, 0x20

    .line 48
    shr-long v8, v0, v5

    .line 50
    long-to-int v6, v8

    .line 51
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 54
    move-result v6

    .line 55
    const-wide v8, 0xffffffffL

    .line 60
    and-long/2addr v0, v8

    .line 61
    long-to-int v0, v0

    .line 62
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    move-result v0

    .line 66
    shr-long v10, v3, v5

    .line 68
    long-to-int v1, v10

    .line 69
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 72
    move-result v5

    .line 73
    and-long/2addr v3, v8

    .line 74
    long-to-int v1, v3

    .line 75
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 78
    move-result v1

    .line 79
    move v4, v0

    .line 80
    move v3, v6

    .line 81
    move v6, v1

    .line 82
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 85
    add-int/2addr p2, p3

    .line 86
    goto :goto_0

    .line 87
    :cond_0
    return-void
.end method


# virtual methods
.method public A()V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/c2;->a:Landroidx/compose/ui/graphics/c2;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/graphics/c2;->a(Landroid/graphics/Canvas;Z)V

    .line 9
    return-void
.end method

.method public D(JJLandroidx/compose/ui/graphics/a4;)V
    .locals 7
    .param p5    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    const/16 v1, 0x20

    .line 5
    shr-long v2, p1, v1

    .line 7
    long-to-int v2, v2

    .line 8
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    move-result v2

    .line 12
    const-wide v3, 0xffffffffL

    .line 17
    and-long/2addr p1, v3

    .line 18
    long-to-int p1, p1

    .line 19
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    move-result p1

    .line 23
    shr-long v5, p3, v1

    .line 25
    long-to-int p2, v5

    .line 26
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 29
    move-result p2

    .line 30
    and-long/2addr p3, v3

    .line 31
    long-to-int p3, p3

    .line 32
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 35
    move-result v4

    .line 36
    invoke-static {p5}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 39
    move-result-object v5

    .line 40
    move v3, p2

    .line 41
    move v1, v2

    .line 42
    move v2, p1

    .line 43
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 46
    return-void
.end method

.method public F(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Canvas;->rotate(F)V

    .line 6
    return-void
.end method

.method public H(FF)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/graphics/Canvas;->skew(FF)V

    .line 6
    return-void
.end method

.method public I()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 6
    return-void
.end method

.method public J([F)V
    .locals 1
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/graphics/w3;->b([F)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Landroid/graphics/Matrix;

    .line 9
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 12
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/s0;->a(Landroid/graphics/Matrix;[F)V

    .line 15
    iget-object p1, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 17
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 20
    :cond_0
    return-void
.end method

.method public K(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    instance-of v1, p1, Landroidx/compose/ui/graphics/v0;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast p1, Landroidx/compose/ui/graphics/v0;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/v0;->Y()Landroid/graphics/Path;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {p2}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {v0, p1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 20
    return-void

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 23
    const-string p2, "Unable to obtain android.graphics.Path"

    .line 25
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1
.end method

.method public L(Lo0/j;Landroidx/compose/ui/graphics/a4;)V
    .locals 7
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 18
    move-result v4

    .line 19
    invoke-static {p2}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 22
    move-result-object v5

    .line 23
    const/16 v6, 0x1f

    .line 25
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;I)I

    .line 28
    return-void
.end method

.method public M(JFLandroidx/compose/ui/graphics/a4;)V
    .locals 4
    .param p4    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    const/16 v1, 0x20

    .line 5
    shr-long v1, p1, v1

    .line 7
    long-to-int v1, v1

    .line 8
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    move-result v1

    .line 12
    const-wide v2, 0xffffffffL

    .line 17
    and-long/2addr p1, v2

    .line 18
    long-to-int p1, p1

    .line 19
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    move-result p1

    .line 23
    invoke-static {p4}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {v0, v1, p1, p3, p2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 30
    return-void
.end method

.method public P(FFFFFFLandroidx/compose/ui/graphics/a4;)V
    .locals 8
    .param p7    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-static {p7}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 6
    move-result-object v7

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    move v5, p5

    .line 12
    move v6, p6

    .line 13
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 16
    return-void
.end method

.method public final T()Landroid/graphics/Canvas;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    return-object v0
.end method

.method public final V(Landroid/graphics/Canvas;)V
    .locals 0
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    return-void
.end method

.method public final W(I)Landroid/graphics/Region$Op;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/g2;->b:Landroidx/compose/ui/graphics/g2$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/g2;->a()I

    .line 9
    move-result v0

    .line 10
    if-ne p1, v0, :cond_0

    .line 12
    sget-object p1, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 14
    return-object p1

    .line 15
    :cond_0
    sget-object p1, Landroid/graphics/Region$Op;->INTERSECT:Landroid/graphics/Region$Op;

    .line 17
    return-object p1
.end method

.method public b(FFFFI)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-virtual {p0, p5}, Landroidx/compose/ui/graphics/g0;->W(I)Landroid/graphics/Region$Op;

    .line 6
    move-result-object v5

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->clipRect(FFFFLandroid/graphics/Region$Op;)Z

    .line 14
    return-void
.end method

.method public c(FF)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 6
    return-void
.end method

.method public d(Landroidx/compose/ui/graphics/d4;I)V
    .locals 2
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    instance-of v1, p1, Landroidx/compose/ui/graphics/v0;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast p1, Landroidx/compose/ui/graphics/v0;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/v0;->Y()Landroid/graphics/Path;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p2}, Landroidx/compose/ui/graphics/g0;->W(I)Landroid/graphics/Region$Op;

    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {v0, p1, p2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z

    .line 20
    return-void

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 23
    const-string p2, "Unable to obtain android.graphics.Path"

    .line 25
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1
.end method

.method public g(ILjava/util/List;Landroidx/compose/ui/graphics/a4;)V
    .locals 2
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lo0/g;",
            ">;",
            "Landroidx/compose/ui/graphics/a4;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/s4;->b:Landroidx/compose/ui/graphics/s4$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/s4;->a()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    const/4 p1, 0x2

    .line 13
    invoke-direct {p0, p2, p3, p1}, Landroidx/compose/ui/graphics/g0;->a(Ljava/util/List;Landroidx/compose/ui/graphics/a4;I)V

    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/graphics/s4;->c()I

    .line 23
    move-result v1

    .line 24
    if-ne p1, v1, :cond_1

    .line 26
    const/4 p1, 0x1

    .line 27
    invoke-direct {p0, p2, p3, p1}, Landroidx/compose/ui/graphics/g0;->a(Ljava/util/List;Landroidx/compose/ui/graphics/a4;I)V

    .line 30
    return-void

    .line 31
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/ui/graphics/s4;->b()I

    .line 37
    move-result v0

    .line 38
    if-ne p1, v0, :cond_2

    .line 40
    invoke-direct {p0, p2, p3}, Landroidx/compose/ui/graphics/g0;->Q(Ljava/util/List;Landroidx/compose/ui/graphics/a4;)V

    .line 43
    :cond_2
    return-void
.end method

.method public h(Landroidx/compose/ui/graphics/l3;JJJJLandroidx/compose/ui/graphics/a4;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/graphics/l3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->b:Landroid/graphics/Rect;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroid/graphics/Rect;

    .line 7
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/graphics/g0;->b:Landroid/graphics/Rect;

    .line 12
    new-instance v0, Landroid/graphics/Rect;

    .line 14
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 17
    iput-object v0, p0, Landroidx/compose/ui/graphics/g0;->c:Landroid/graphics/Rect;

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 21
    invoke-static {p1}, Landroidx/compose/ui/graphics/r0;->b(Landroidx/compose/ui/graphics/l3;)Landroid/graphics/Bitmap;

    .line 24
    move-result-object p1

    .line 25
    iget-object v1, p0, Landroidx/compose/ui/graphics/g0;->b:Landroid/graphics/Rect;

    .line 27
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 30
    const/16 v2, 0x20

    .line 32
    shr-long v3, p2, v2

    .line 34
    long-to-int v3, v3

    .line 35
    iput v3, v1, Landroid/graphics/Rect;->left:I

    .line 37
    const-wide v4, 0xffffffffL

    .line 42
    and-long/2addr p2, v4

    .line 43
    long-to-int p2, p2

    .line 44
    iput p2, v1, Landroid/graphics/Rect;->top:I

    .line 46
    shr-long v6, p4, v2

    .line 48
    long-to-int p3, v6

    .line 49
    add-int/2addr v3, p3

    .line 50
    iput v3, v1, Landroid/graphics/Rect;->right:I

    .line 52
    and-long v6, p4, v4

    .line 54
    long-to-int p3, v6

    .line 55
    add-int/2addr p2, p3

    .line 56
    iput p2, v1, Landroid/graphics/Rect;->bottom:I

    .line 58
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    iget-object p2, p0, Landroidx/compose/ui/graphics/g0;->c:Landroid/graphics/Rect;

    .line 62
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 65
    shr-long v6, p6, v2

    .line 67
    long-to-int p3, v6

    .line 68
    iput p3, p2, Landroid/graphics/Rect;->left:I

    .line 70
    and-long v6, p6, v4

    .line 72
    long-to-int v3, v6

    .line 73
    iput v3, p2, Landroid/graphics/Rect;->top:I

    .line 75
    shr-long v6, p8, v2

    .line 77
    long-to-int v2, v6

    .line 78
    add-int/2addr p3, v2

    .line 79
    iput p3, p2, Landroid/graphics/Rect;->right:I

    .line 81
    and-long v4, p8, v4

    .line 83
    long-to-int p3, v4

    .line 84
    add-int/2addr v3, p3

    .line 85
    iput v3, p2, Landroid/graphics/Rect;->bottom:I

    .line 87
    invoke-static/range {p10 .. p10}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 90
    move-result-object p3

    .line 91
    invoke-virtual {v0, p1, v1, p2, p3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 94
    return-void
.end method

.method public i(I[FLandroidx/compose/ui/graphics/a4;)V
    .locals 3
    .param p2    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    array-length v0, p2

    .line 2
    const/4 v1, 0x2

    .line 3
    rem-int/2addr v0, v1

    .line 4
    if-nez v0, :cond_3

    .line 6
    sget-object v0, Landroidx/compose/ui/graphics/s4;->b:Landroidx/compose/ui/graphics/s4$a;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/ui/graphics/s4;->a()I

    .line 14
    move-result v2

    .line 15
    if-ne p1, v2, :cond_0

    .line 17
    invoke-direct {p0, p2, p3, v1}, Landroidx/compose/ui/graphics/g0;->R([FLandroidx/compose/ui/graphics/a4;I)V

    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/graphics/s4;->c()I

    .line 27
    move-result v2

    .line 28
    if-ne p1, v2, :cond_1

    .line 30
    const/4 p1, 0x1

    .line 31
    invoke-direct {p0, p2, p3, p1}, Landroidx/compose/ui/graphics/g0;->R([FLandroidx/compose/ui/graphics/a4;I)V

    .line 34
    return-void

    .line 35
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/graphics/s4;->b()I

    .line 41
    move-result v0

    .line 42
    if-ne p1, v0, :cond_2

    .line 44
    invoke-direct {p0, p2, p3, v1}, Landroidx/compose/ui/graphics/g0;->S([FLandroidx/compose/ui/graphics/a4;I)V

    .line 47
    :cond_2
    return-void

    .line 48
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 50
    const-string p2, "points must have an even number of values"

    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1
.end method

.method public k(Landroidx/compose/ui/graphics/w5;ILandroidx/compose/ui/graphics/a4;)V
    .locals 13
    .param p1    # Landroidx/compose/ui/graphics/w5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/w5;->g()I

    .line 6
    move-result p2

    .line 7
    invoke-static {p2}, Landroidx/compose/ui/graphics/k1;->a(I)Landroid/graphics/Canvas$VertexMode;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/w5;->e()[F

    .line 14
    move-result-object p2

    .line 15
    array-length v2, p2

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/w5;->e()[F

    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/w5;->f()[F

    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/w5;->c()[I

    .line 27
    move-result-object v7

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/w5;->d()[S

    .line 31
    move-result-object v9

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/w5;->d()[S

    .line 35
    move-result-object p1

    .line 36
    array-length v11, p1

    .line 37
    invoke-static/range {p3 .. p3}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 40
    move-result-object v12

    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v8, 0x0

    .line 44
    const/4 v10, 0x0

    .line 45
    invoke-virtual/range {v0 .. v12}, Landroid/graphics/Canvas;->drawVertices(Landroid/graphics/Canvas$VertexMode;I[FI[FI[II[SIILandroid/graphics/Paint;)V

    .line 48
    return-void
.end method

.method public n(FFFFFFZLandroidx/compose/ui/graphics/a4;)V
    .locals 9
    .param p8    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-static/range {p8 .. p8}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 6
    move-result-object v8

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    move v5, p5

    .line 12
    move v6, p6

    .line 13
    move/from16 v7, p7

    .line 15
    invoke-virtual/range {v0 .. v8}, Landroid/graphics/Canvas;->drawArc(FFFFFFZLandroid/graphics/Paint;)V

    .line 18
    return-void
.end method

.method public p()V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/c2;->a:Landroidx/compose/ui/graphics/c2;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/graphics/c2;->a(Landroid/graphics/Canvas;Z)V

    .line 9
    return-void
.end method

.method public s(FF)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/graphics/Canvas;->scale(FF)V

    .line 6
    return-void
.end method

.method public t(FFFFLandroidx/compose/ui/graphics/a4;)V
    .locals 6
    .param p5    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-static {p5}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 6
    move-result-object v5

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 14
    return-void
.end method

.method public u(FFFFLandroidx/compose/ui/graphics/a4;)V
    .locals 6
    .param p5    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-static {p5}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 6
    move-result-object v5

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V

    .line 14
    return-void
.end method

.method public w(Landroidx/compose/ui/graphics/l3;JLandroidx/compose/ui/graphics/a4;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/graphics/l3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-static {p1}, Landroidx/compose/ui/graphics/r0;->b(Landroidx/compose/ui/graphics/l3;)Landroid/graphics/Bitmap;

    .line 6
    move-result-object p1

    .line 7
    const/16 v1, 0x20

    .line 9
    shr-long v1, p2, v1

    .line 11
    long-to-int v1, v1

    .line 12
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result v1

    .line 16
    const-wide v2, 0xffffffffL

    .line 21
    and-long/2addr p2, v2

    .line 22
    long-to-int p2, p2

    .line 23
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    move-result p2

    .line 27
    invoke-static {p4}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {v0, p1, v1, p2, p3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 34
    return-void
.end method

.method public x()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/g0;->a:Landroid/graphics/Canvas;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 6
    return-void
.end method

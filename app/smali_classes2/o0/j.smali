.class public final Lo0/j;
.super Ljava/lang/Object;
.source "Rect.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/j$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,288:1\n57#1,6:289\n57#1,6:304\n57#1,6:310\n57#1:320\n62#1:329\n57#1,6:334\n62#1:344\n57#1:353\n33#2:295\n53#3,3:296\n60#3:300\n70#3:303\n53#3,3:317\n53#3,3:322\n53#3,3:326\n53#3,3:331\n53#3,3:341\n53#3,3:346\n53#3,3:350\n53#3,3:355\n53#3,3:359\n60#3:363\n70#3:366\n65#4:299\n69#4:302\n65#4:362\n69#4:365\n23#5:301\n23#5:364\n23#5:367\n30#6:316\n30#6:321\n30#6:325\n30#6:330\n30#6:340\n30#6:345\n30#6:349\n30#6:354\n30#6:358\n*S KotlinDebug\n*F\n+ 1 Rect.kt\nandroidx/compose/ui/geometry/Rect\n*L\n67#1:289,6\n162#1:304,6\n166#1:310,6\n174#1:320\n182#1:329\n191#1:334,6\n195#1:344\n204#1:353\n67#1:295\n67#1:296,3\n101#1:300\n101#1:303\n170#1:317,3\n174#1:322,3\n178#1:326,3\n182#1:331,3\n191#1:341,3\n195#1:346,3\n199#1:350,3\n204#1:355,3\n210#1:359,3\n220#1:363\n221#1:366\n101#1:299\n101#1:302\n220#1:362\n221#1:365\n101#1:301\n220#1:364\n221#1:367\n170#1:316\n174#1:321\n178#1:325\n182#1:330\n191#1:340\n195#1:345\n199#1:349\n204#1:354\n210#1:358\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008$\u0008\u0087\u0008\u0018\u0000 *2\u00020\u0001:\u00011B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J/\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\tH\u0086\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0010\u0010&\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008&\u0010\'J\u0010\u0010(\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010\'J\u0010\u0010)\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010\'J\u0010\u0010*\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008*\u0010\'J8\u0010+\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008+\u0010\u001dJ\u0010\u0010-\u001a\u00020,H\u00d6\u0001\u00a2\u0006\u0004\u0008-\u0010.J\u001a\u0010/\u001a\u00020\u001e2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008/\u00100R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u00081\u00102\u0012\u0004\u00084\u00105\u001a\u0004\u00083\u0010\'R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008&\u00102\u0012\u0004\u00087\u00105\u001a\u0004\u00086\u0010\'R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008(\u00102\u0012\u0004\u00089\u00105\u001a\u0004\u00088\u0010\'R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008)\u00102\u0012\u0004\u0008;\u00105\u001a\u0004\u0008:\u0010\'R\u001b\u0010>\u001a\u00020\u00028\u00c6\u0002X\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008=\u00105\u001a\u0004\u0008<\u0010\'R\u001b\u0010A\u001a\u00020\u00028\u00c6\u0002X\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008@\u00105\u001a\u0004\u0008?\u0010\'R\u001a\u0010F\u001a\u00020B8FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008E\u00105\u001a\u0004\u0008C\u0010DR\u001a\u0010J\u001a\u00020\u001e8FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008I\u00105\u001a\u0004\u0008G\u0010HR\u001a\u0010M\u001a\u00020\u001e8FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008L\u00105\u001a\u0004\u0008K\u0010HR\u001a\u0010P\u001a\u00020\u001e8FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008O\u00105\u001a\u0004\u0008N\u0010HR\u0011\u0010R\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010\'R\u0011\u0010T\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010\'R\u0011\u0010V\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010DR\u0011\u0010X\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010DR\u0011\u0010Y\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u00082\u0010DR\u0011\u0010[\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010DR\u0011\u0010]\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010DR\u0011\u0010_\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008^\u0010DR\u0011\u0010a\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010DR\u0011\u0010c\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008b\u0010DR\u0011\u0010e\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010D\u00a8\u0006f"
    }
    d2 = {
        "Lo0/j;",
        "",
        "",
        "left",
        "top",
        "right",
        "bottom",
        "<init>",
        "(FFFF)V",
        "Lo0/g;",
        "offset",
        "T",
        "(J)Lo0/j;",
        "translateX",
        "translateY",
        "S",
        "(FF)Lo0/j;",
        "delta",
        "I",
        "(F)Lo0/j;",
        "i",
        "other",
        "K",
        "(Lo0/j;)Lo0/j;",
        "otherLeft",
        "otherTop",
        "otherRight",
        "otherBottom",
        "J",
        "(FFFF)Lo0/j;",
        "",
        "R",
        "(Lo0/j;)Z",
        "f",
        "(J)Z",
        "",
        "toString",
        "()Ljava/lang/String;",
        "b",
        "()F",
        "c",
        "d",
        "e",
        "g",
        "",
        "hashCode",
        "()I",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "F",
        "t",
        "u",
        "()V",
        "B",
        "C",
        "x",
        "y",
        "j",
        "k",
        "G",
        "H",
        "width",
        "r",
        "s",
        "height",
        "Lo0/n;",
        "z",
        "()J",
        "A",
        "size",
        "P",
        "()Z",
        "Q",
        "isInfinite",
        "N",
        "O",
        "isFinite",
        "L",
        "M",
        "isEmpty",
        "w",
        "minDimension",
        "v",
        "maxDimension",
        "E",
        "topLeft",
        "D",
        "topCenter",
        "topRight",
        "p",
        "centerLeft",
        "o",
        "center",
        "q",
        "centerRight",
        "m",
        "bottomLeft",
        "l",
        "bottomCenter",
        "n",
        "bottomRight",
        "ui-geometry"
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
        "SMAP\nRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,288:1\n57#1,6:289\n57#1,6:304\n57#1,6:310\n57#1:320\n62#1:329\n57#1,6:334\n62#1:344\n57#1:353\n33#2:295\n53#3,3:296\n60#3:300\n70#3:303\n53#3,3:317\n53#3,3:322\n53#3,3:326\n53#3,3:331\n53#3,3:341\n53#3,3:346\n53#3,3:350\n53#3,3:355\n53#3,3:359\n60#3:363\n70#3:366\n65#4:299\n69#4:302\n65#4:362\n69#4:365\n23#5:301\n23#5:364\n23#5:367\n30#6:316\n30#6:321\n30#6:325\n30#6:330\n30#6:340\n30#6:345\n30#6:349\n30#6:354\n30#6:358\n*S KotlinDebug\n*F\n+ 1 Rect.kt\nandroidx/compose/ui/geometry/Rect\n*L\n67#1:289,6\n162#1:304,6\n166#1:310,6\n174#1:320\n182#1:329\n191#1:334,6\n195#1:344\n204#1:353\n67#1:295\n67#1:296,3\n101#1:300\n101#1:303\n170#1:317,3\n174#1:322,3\n178#1:326,3\n182#1:331,3\n191#1:341,3\n195#1:346,3\n199#1:350,3\n204#1:355,3\n210#1:359,3\n220#1:363\n221#1:366\n101#1:299\n101#1:302\n220#1:362\n221#1:365\n101#1:301\n220#1:364\n221#1:367\n170#1:316\n174#1:321\n178#1:325\n182#1:330\n191#1:340\n195#1:345\n199#1:349\n204#1:354\n210#1:358\n*E\n"
    }
.end annotation


# static fields
.field public static final e:Lo0/j$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I

.field private static final g:Lo0/j;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:F

.field private final b:F

.field private final c:F

.field private final d:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lo0/j$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lo0/j;->e:Lo0/j$a;

    .line 8
    new-instance v0, Lo0/j;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1, v1, v1, v1}, Lo0/j;-><init>(FFFF)V

    .line 14
    sput-object v0, Lo0/j;->g:Lo0/j;

    .line 16
    return-void
.end method

.method public constructor <init>(FFFF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lo0/j;->a:F

    .line 6
    iput p2, p0, Lo0/j;->b:F

    .line 8
    iput p3, p0, Lo0/j;->c:F

    .line 10
    iput p4, p0, Lo0/j;->d:F

    .line 12
    return-void
.end method

.method public static synthetic A()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic C()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic H()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic M()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic O()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic Q()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final synthetic a()Lo0/j;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lo0/j;->g:Lo0/j;

    .line 3
    return-object v0
.end method

.method public static h(Lo0/j;FFFFILjava/lang/Object;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 3
    if-eqz p6, :cond_0

    .line 5
    iget p1, p0, Lo0/j;->a:F

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 9
    if-eqz p6, :cond_1

    .line 11
    iget p2, p0, Lo0/j;->b:F

    .line 13
    :cond_1
    and-int/lit8 p6, p5, 0x4

    .line 15
    if-eqz p6, :cond_2

    .line 17
    iget p3, p0, Lo0/j;->c:F

    .line 19
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 21
    if-eqz p5, :cond_3

    .line 23
    iget p4, p0, Lo0/j;->d:F

    .line 25
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    new-instance p0, Lo0/j;

    .line 30
    invoke-direct {p0, p1, p2, p3, p4}, Lo0/j;-><init>(FFFF)V

    .line 33
    return-object p0
.end method

.method public static synthetic k()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic s()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic u()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic y()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final B()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->b:F

    .line 3
    return v0
.end method

.method public final D()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    iget v1, p0, Lo0/j;->c:F

    .line 5
    const/high16 v2, 0x40000000    # 2.0f

    .line 7
    invoke-static {v1, v0, v2, v0}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lo0/j;->b:F

    .line 13
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 16
    move-result v0

    .line 17
    int-to-long v2, v0

    .line 18
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 21
    move-result v0

    .line 22
    int-to-long v0, v0

    .line 23
    const/16 v4, 0x20

    .line 25
    shl-long/2addr v2, v4

    .line 26
    const-wide v4, 0xffffffffL

    .line 31
    and-long/2addr v0, v4

    .line 32
    or-long/2addr v0, v2

    .line 33
    return-wide v0
.end method

.method public final E()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    iget v1, p0, Lo0/j;->b:F

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 8
    move-result v0

    .line 9
    int-to-long v2, v0

    .line 10
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 13
    move-result v0

    .line 14
    int-to-long v0, v0

    .line 15
    const/16 v4, 0x20

    .line 17
    shl-long/2addr v2, v4

    .line 18
    const-wide v4, 0xffffffffL

    .line 23
    and-long/2addr v0, v4

    .line 24
    or-long/2addr v0, v2

    .line 25
    return-wide v0
.end method

.method public final F()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->c:F

    .line 3
    iget v1, p0, Lo0/j;->b:F

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 8
    move-result v0

    .line 9
    int-to-long v2, v0

    .line 10
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 13
    move-result v0

    .line 14
    int-to-long v0, v0

    .line 15
    const/16 v4, 0x20

    .line 17
    shl-long/2addr v2, v4

    .line 18
    const-wide v4, 0xffffffffL

    .line 23
    and-long/2addr v0, v4

    .line 24
    or-long/2addr v0, v2

    .line 25
    return-wide v0
.end method

.method public final G()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->c:F

    .line 3
    iget v1, p0, Lo0/j;->a:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    return v0
.end method

.method public final I(F)Lo0/j;
    .locals 5
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    iget v1, p0, Lo0/j;->a:F

    .line 5
    sub-float/2addr v1, p1

    .line 6
    iget v2, p0, Lo0/j;->b:F

    .line 8
    sub-float/2addr v2, p1

    .line 9
    iget v3, p0, Lo0/j;->c:F

    .line 11
    add-float/2addr v3, p1

    .line 12
    iget v4, p0, Lo0/j;->d:F

    .line 14
    add-float/2addr v4, p1

    .line 15
    invoke-direct {v0, v1, v2, v3, v4}, Lo0/j;-><init>(FFFF)V

    .line 18
    return-object v0
.end method

.method public final J(FFFF)Lo0/j;
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    iget v1, p0, Lo0/j;->a:F

    .line 5
    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    .line 8
    move-result p1

    .line 9
    iget v1, p0, Lo0/j;->b:F

    .line 11
    invoke-static {v1, p2}, Ljava/lang/Math;->max(FF)F

    .line 14
    move-result p2

    .line 15
    iget v1, p0, Lo0/j;->c:F

    .line 17
    invoke-static {v1, p3}, Ljava/lang/Math;->min(FF)F

    .line 20
    move-result p3

    .line 21
    iget v1, p0, Lo0/j;->d:F

    .line 23
    invoke-static {v1, p4}, Ljava/lang/Math;->min(FF)F

    .line 26
    move-result p4

    .line 27
    invoke-direct {v0, p1, p2, p3, p4}, Lo0/j;-><init>(FFFF)V

    .line 30
    return-object v0
.end method

.method public final K(Lo0/j;)Lo0/j;
    .locals 5
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    iget v1, p0, Lo0/j;->a:F

    .line 5
    iget v2, p1, Lo0/j;->a:F

    .line 7
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 10
    move-result v1

    .line 11
    iget v2, p0, Lo0/j;->b:F

    .line 13
    iget v3, p1, Lo0/j;->b:F

    .line 15
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 18
    move-result v2

    .line 19
    iget v3, p0, Lo0/j;->c:F

    .line 21
    iget v4, p1, Lo0/j;->c:F

    .line 23
    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    .line 26
    move-result v3

    .line 27
    iget v4, p0, Lo0/j;->d:F

    .line 29
    iget p1, p1, Lo0/j;->d:F

    .line 31
    invoke-static {v4, p1}, Ljava/lang/Math;->min(FF)F

    .line 34
    move-result p1

    .line 35
    invoke-direct {v0, v1, v2, v3, p1}, Lo0/j;-><init>(FFFF)V

    .line 38
    return-object v0
.end method

.method public final L()Z
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    iget v1, p0, Lo0/j;->c:F

    .line 5
    cmpl-float v0, v0, v1

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-ltz v0, :cond_0

    .line 11
    move v0, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    iget v3, p0, Lo0/j;->b:F

    .line 16
    iget v4, p0, Lo0/j;->d:F

    .line 18
    cmpl-float v3, v3, v4

    .line 20
    if-ltz v3, :cond_1

    .line 22
    move v1, v2

    .line 23
    :cond_1
    or-int/2addr v0, v1

    .line 24
    return v0
.end method

.method public final N()Z
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 6
    move-result v0

    .line 7
    const v1, 0x7fffffff

    .line 10
    and-int/2addr v0, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    const/high16 v4, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 15
    if-ge v0, v4, :cond_0

    .line 17
    move v0, v3

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v2

    .line 20
    :goto_0
    iget v5, p0, Lo0/j;->b:F

    .line 22
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 25
    move-result v5

    .line 26
    and-int/2addr v5, v1

    .line 27
    if-ge v5, v4, :cond_1

    .line 29
    move v5, v3

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v5, v2

    .line 32
    :goto_1
    and-int/2addr v0, v5

    .line 33
    iget v5, p0, Lo0/j;->c:F

    .line 35
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 38
    move-result v5

    .line 39
    and-int/2addr v5, v1

    .line 40
    if-ge v5, v4, :cond_2

    .line 42
    move v5, v3

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move v5, v2

    .line 45
    :goto_2
    and-int/2addr v0, v5

    .line 46
    iget v5, p0, Lo0/j;->d:F

    .line 48
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 51
    move-result v5

    .line 52
    and-int/2addr v1, v5

    .line 53
    if-ge v1, v4, :cond_3

    .line 55
    move v2, v3

    .line 56
    :cond_3
    and-int/2addr v0, v2

    .line 57
    return v0
.end method

.method public final P()Z
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 5
    cmpg-float v0, v0, v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-nez v0, :cond_0

    .line 11
    move v0, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v2

    .line 14
    :goto_0
    iget v4, p0, Lo0/j;->b:F

    .line 16
    cmpg-float v4, v4, v1

    .line 18
    if-nez v4, :cond_1

    .line 20
    move v4, v3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v4, v2

    .line 23
    :goto_1
    or-int/2addr v0, v4

    .line 24
    iget v4, p0, Lo0/j;->c:F

    .line 26
    cmpg-float v4, v4, v1

    .line 28
    if-nez v4, :cond_2

    .line 30
    move v4, v3

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v4, v2

    .line 33
    :goto_2
    or-int/2addr v0, v4

    .line 34
    iget v4, p0, Lo0/j;->d:F

    .line 36
    cmpg-float v1, v4, v1

    .line 38
    if-nez v1, :cond_3

    .line 40
    move v2, v3

    .line 41
    :cond_3
    or-int/2addr v0, v2

    .line 42
    return v0
.end method

.method public final R(Lo0/j;)Z
    .locals 5
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    iget v1, p1, Lo0/j;->c:F

    .line 5
    cmpg-float v0, v0, v1

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-gez v0, :cond_0

    .line 11
    move v0, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    iget v3, p1, Lo0/j;->a:F

    .line 16
    iget v4, p0, Lo0/j;->c:F

    .line 18
    cmpg-float v3, v3, v4

    .line 20
    if-gez v3, :cond_1

    .line 22
    move v3, v2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v3, v1

    .line 25
    :goto_1
    and-int/2addr v0, v3

    .line 26
    iget v3, p0, Lo0/j;->b:F

    .line 28
    iget v4, p1, Lo0/j;->d:F

    .line 30
    cmpg-float v3, v3, v4

    .line 32
    if-gez v3, :cond_2

    .line 34
    move v3, v2

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    move v3, v1

    .line 37
    :goto_2
    and-int/2addr v0, v3

    .line 38
    iget p1, p1, Lo0/j;->b:F

    .line 40
    iget v3, p0, Lo0/j;->d:F

    .line 42
    cmpg-float p1, p1, v3

    .line 44
    if-gez p1, :cond_3

    .line 46
    move v1, v2

    .line 47
    :cond_3
    and-int p1, v0, v1

    .line 49
    return p1
.end method

.method public final S(FF)Lo0/j;
    .locals 4
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    iget v1, p0, Lo0/j;->a:F

    .line 5
    add-float/2addr v1, p1

    .line 6
    iget v2, p0, Lo0/j;->b:F

    .line 8
    add-float/2addr v2, p2

    .line 9
    iget v3, p0, Lo0/j;->c:F

    .line 11
    add-float/2addr v3, p1

    .line 12
    iget p1, p0, Lo0/j;->d:F

    .line 14
    add-float/2addr p1, p2

    .line 15
    invoke-direct {v0, v1, v2, v3, p1}, Lo0/j;-><init>(FFFF)V

    .line 18
    return-object v0
.end method

.method public final T(J)Lo0/j;
    .locals 6
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    iget v1, p0, Lo0/j;->a:F

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long v2, p1, v2

    .line 9
    long-to-int v2, v2

    .line 10
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 13
    move-result v3

    .line 14
    add-float/2addr v3, v1

    .line 15
    iget v1, p0, Lo0/j;->b:F

    .line 17
    const-wide v4, 0xffffffffL

    .line 22
    and-long/2addr p1, v4

    .line 23
    long-to-int p1, p1

    .line 24
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    move-result p2

    .line 28
    add-float/2addr p2, v1

    .line 29
    iget v1, p0, Lo0/j;->c:F

    .line 31
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    move-result v2

    .line 35
    add-float/2addr v2, v1

    .line 36
    iget v1, p0, Lo0/j;->d:F

    .line 38
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    move-result p1

    .line 42
    add-float/2addr p1, v1

    .line 43
    invoke-direct {v0, v3, p2, v2, p1}, Lo0/j;-><init>(FFFF)V

    .line 46
    return-object v0
.end method

.method public final b()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    return v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->b:F

    .line 3
    return v0
.end method

.method public final d()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->c:F

    .line 3
    return v0
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->d:F

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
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
    instance-of v1, p1, Lo0/j;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lo0/j;

    .line 13
    iget v1, p0, Lo0/j;->a:F

    .line 15
    iget v3, p1, Lo0/j;->a:F

    .line 17
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget v1, p0, Lo0/j;->b:F

    .line 26
    iget v3, p1, Lo0/j;->b:F

    .line 28
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget v1, p0, Lo0/j;->c:F

    .line 37
    iget v3, p1, Lo0/j;->c:F

    .line 39
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_4

    .line 45
    return v2

    .line 46
    :cond_4
    iget v1, p0, Lo0/j;->d:F

    .line 48
    iget p1, p1, Lo0/j;->d:F

    .line 50
    invoke-static {v1, p1}, Ljava/lang/Float;->compare(FF)I

    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_5

    .line 56
    return v2

    .line 57
    :cond_5
    return v0
.end method

.method public final f(J)Z
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v0, p1, v0

    .line 5
    long-to-int v0, v0

    .line 6
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v0

    .line 10
    const-wide v1, 0xffffffffL

    .line 15
    and-long/2addr p1, v1

    .line 16
    long-to-int p1, p1

    .line 17
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    move-result p1

    .line 21
    iget p2, p0, Lo0/j;->a:F

    .line 23
    cmpl-float p2, v0, p2

    .line 25
    const/4 v1, 0x0

    .line 26
    const/4 v2, 0x1

    .line 27
    if-ltz p2, :cond_0

    .line 29
    move p2, v2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move p2, v1

    .line 32
    :goto_0
    iget v3, p0, Lo0/j;->c:F

    .line 34
    cmpg-float v0, v0, v3

    .line 36
    if-gez v0, :cond_1

    .line 38
    move v0, v2

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v0, v1

    .line 41
    :goto_1
    and-int/2addr p2, v0

    .line 42
    iget v0, p0, Lo0/j;->b:F

    .line 44
    cmpl-float v0, p1, v0

    .line 46
    if-ltz v0, :cond_2

    .line 48
    move v0, v2

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move v0, v1

    .line 51
    :goto_2
    and-int/2addr p2, v0

    .line 52
    iget v0, p0, Lo0/j;->d:F

    .line 54
    cmpg-float p1, p1, v0

    .line 56
    if-gez p1, :cond_3

    .line 58
    move v1, v2

    .line 59
    :cond_3
    and-int p1, p2, v1

    .line 61
    return p1
.end method

.method public final g(FFFF)Lo0/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Lo0/j;-><init>(FFFF)V

    .line 6
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Lo0/j;->b:F

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 15
    move-result v0

    .line 16
    iget v2, p0, Lo0/j;->c:F

    .line 18
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 21
    move-result v0

    .line 22
    iget v1, p0, Lo0/j;->d:F

    .line 24
    invoke-static {v1}, Ljava/lang/Float;->hashCode(F)I

    .line 27
    move-result v1

    .line 28
    add-int/2addr v1, v0

    .line 29
    return v1
.end method

.method public final i(F)Lo0/j;
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    neg-float p1, p1

    .line 2
    invoke-virtual {p0, p1}, Lo0/j;->I(F)Lo0/j;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final j()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->d:F

    .line 3
    return v0
.end method

.method public final l()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    iget v1, p0, Lo0/j;->c:F

    .line 5
    const/high16 v2, 0x40000000    # 2.0f

    .line 7
    invoke-static {v1, v0, v2, v0}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lo0/j;->d:F

    .line 13
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 16
    move-result v0

    .line 17
    int-to-long v2, v0

    .line 18
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 21
    move-result v0

    .line 22
    int-to-long v0, v0

    .line 23
    const/16 v4, 0x20

    .line 25
    shl-long/2addr v2, v4

    .line 26
    const-wide v4, 0xffffffffL

    .line 31
    and-long/2addr v0, v4

    .line 32
    or-long/2addr v0, v2

    .line 33
    return-wide v0
.end method

.method public final m()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    iget v1, p0, Lo0/j;->d:F

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 8
    move-result v0

    .line 9
    int-to-long v2, v0

    .line 10
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 13
    move-result v0

    .line 14
    int-to-long v0, v0

    .line 15
    const/16 v4, 0x20

    .line 17
    shl-long/2addr v2, v4

    .line 18
    const-wide v4, 0xffffffffL

    .line 23
    and-long/2addr v0, v4

    .line 24
    or-long/2addr v0, v2

    .line 25
    return-wide v0
.end method

.method public final n()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->c:F

    .line 3
    iget v1, p0, Lo0/j;->d:F

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 8
    move-result v0

    .line 9
    int-to-long v2, v0

    .line 10
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 13
    move-result v0

    .line 14
    int-to-long v0, v0

    .line 15
    const/16 v4, 0x20

    .line 17
    shl-long/2addr v2, v4

    .line 18
    const-wide v4, 0xffffffffL

    .line 23
    and-long/2addr v0, v4

    .line 24
    or-long/2addr v0, v2

    .line 25
    return-wide v0
.end method

.method public final o()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    iget v1, p0, Lo0/j;->c:F

    .line 5
    const/high16 v2, 0x40000000    # 2.0f

    .line 7
    invoke-static {v1, v0, v2, v0}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lo0/j;->b:F

    .line 13
    iget v3, p0, Lo0/j;->d:F

    .line 15
    invoke-static {v3, v1, v2, v1}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 18
    move-result v1

    .line 19
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 22
    move-result v0

    .line 23
    int-to-long v2, v0

    .line 24
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 27
    move-result v0

    .line 28
    int-to-long v0, v0

    .line 29
    const/16 v4, 0x20

    .line 31
    shl-long/2addr v2, v4

    .line 32
    const-wide v4, 0xffffffffL

    .line 37
    and-long/2addr v0, v4

    .line 38
    or-long/2addr v0, v2

    .line 39
    return-wide v0
.end method

.method public final p()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    iget v1, p0, Lo0/j;->b:F

    .line 5
    iget v2, p0, Lo0/j;->d:F

    .line 7
    const/high16 v3, 0x40000000    # 2.0f

    .line 9
    invoke-static {v2, v1, v3, v1}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 12
    move-result v1

    .line 13
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 16
    move-result v0

    .line 17
    int-to-long v2, v0

    .line 18
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 21
    move-result v0

    .line 22
    int-to-long v0, v0

    .line 23
    const/16 v4, 0x20

    .line 25
    shl-long/2addr v2, v4

    .line 26
    const-wide v4, 0xffffffffL

    .line 31
    and-long/2addr v0, v4

    .line 32
    or-long/2addr v0, v2

    .line 33
    return-wide v0
.end method

.method public final q()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->c:F

    .line 3
    iget v1, p0, Lo0/j;->b:F

    .line 5
    iget v2, p0, Lo0/j;->d:F

    .line 7
    const/high16 v3, 0x40000000    # 2.0f

    .line 9
    invoke-static {v2, v1, v3, v1}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 12
    move-result v1

    .line 13
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 16
    move-result v0

    .line 17
    int-to-long v2, v0

    .line 18
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 21
    move-result v0

    .line 22
    int-to-long v0, v0

    .line 23
    const/16 v4, 0x20

    .line 25
    shl-long/2addr v2, v4

    .line 26
    const-wide v4, 0xffffffffL

    .line 31
    and-long/2addr v0, v4

    .line 32
    or-long/2addr v0, v2

    .line 33
    return-wide v0
.end method

.method public final r()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->d:F

    .line 3
    iget v1, p0, Lo0/j;->b:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    return v0
.end method

.method public final t()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->a:F

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Rect.fromLTRB("

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Lo0/j;->a:F

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-static {v1, v2}, Lo0/c;->a(FI)Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    const-string v1, ", "

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    iget v3, p0, Lo0/j;->b:F

    .line 25
    invoke-static {v3, v2}, Lo0/c;->a(FI)Ljava/lang/String;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    iget v3, p0, Lo0/j;->c:F

    .line 37
    invoke-static {v3, v2}, Lo0/c;->a(FI)Ljava/lang/String;

    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    iget v1, p0, Lo0/j;->d:F

    .line 49
    invoke-static {v1, v2}, Lo0/c;->a(FI)Ljava/lang/String;

    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    const/16 v1, 0x29

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object v0

    .line 65
    return-object v0
.end method

.method public final v()F
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->c:F

    .line 3
    iget v1, p0, Lo0/j;->a:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 9
    move-result v0

    .line 10
    iget v1, p0, Lo0/j;->d:F

    .line 12
    iget v2, p0, Lo0/j;->b:F

    .line 14
    sub-float/2addr v1, v2

    .line 15
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 18
    move-result v1

    .line 19
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 22
    move-result v0

    .line 23
    return v0
.end method

.method public final w()F
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->c:F

    .line 3
    iget v1, p0, Lo0/j;->a:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 9
    move-result v0

    .line 10
    iget v1, p0, Lo0/j;->d:F

    .line 12
    iget v2, p0, Lo0/j;->b:F

    .line 14
    sub-float/2addr v1, v2

    .line 15
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 18
    move-result v1

    .line 19
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 22
    move-result v0

    .line 23
    return v0
.end method

.method public final x()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->c:F

    .line 3
    return v0
.end method

.method public final z()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/j;->c:F

    .line 3
    iget v1, p0, Lo0/j;->a:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    iget v1, p0, Lo0/j;->d:F

    .line 8
    iget v2, p0, Lo0/j;->b:F

    .line 10
    sub-float/2addr v1, v2

    .line 11
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 14
    move-result v0

    .line 15
    int-to-long v2, v0

    .line 16
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 19
    move-result v0

    .line 20
    int-to-long v0, v0

    .line 21
    const/16 v4, 0x20

    .line 23
    shl-long/2addr v2, v4

    .line 24
    const-wide v4, 0xffffffffL

    .line 29
    and-long/2addr v0, v4

    .line 30
    or-long/2addr v0, v2

    .line 31
    return-wide v0
.end method

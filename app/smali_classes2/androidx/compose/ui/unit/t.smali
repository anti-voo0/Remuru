.class public final Landroidx/compose/ui/unit/t;
.super Ljava/lang/Object;
.source "IntRect.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/unit/t$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIntRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRect\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,276:1\n30#2:277\n80#3:278\n80#3:280\n80#3:282\n80#3:284\n80#3:286\n80#3:288\n80#3:290\n80#3:292\n80#3:294\n80#3:296\n32#4:279\n32#4:281\n32#4:283\n32#4:285\n32#4:287\n32#4:289\n32#4:291\n32#4:293\n32#4:295\n*S KotlinDebug\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRect\n*L\n71#1:277\n71#1:278\n139#1:280\n143#1:282\n147#1:284\n151#1:286\n160#1:288\n164#1:290\n168#1:292\n173#1:294\n179#1:296\n139#1:279\n143#1:281\n147#1:283\n151#1:285\n160#1:287\n164#1:289\n168#1:291\n173#1:293\n179#1:295\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u001f\u0008\u0087\u0008\u0018\u0000 $2\u00020\u0001:\u0001*B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010\"\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010!J\u0010\u0010#\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008#\u0010!J\u0010\u0010$\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008$\u0010!J8\u0010%\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008%\u0010&J\u0010\u0010\'\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\'\u0010!J\u001a\u0010(\u001a\u00020\u00182\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008(\u0010)R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008*\u0010\u0012\u0012\u0004\u0008,\u0010-\u001a\u0004\u0008+\u0010!R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008 \u0010\u0012\u0012\u0004\u0008/\u0010-\u001a\u0004\u0008.\u0010!R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\"\u0010\u0012\u0012\u0004\u00081\u0010-\u001a\u0004\u00080\u0010!R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008#\u0010\u0012\u0012\u0004\u00083\u0010-\u001a\u0004\u00082\u0010!R\u001a\u00106\u001a\u00020\u00028FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u00085\u0010-\u001a\u0004\u00084\u0010!R\u001a\u00109\u001a\u00020\u00028FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u00088\u0010-\u001a\u0004\u00087\u0010!R\u001a\u0010>\u001a\u00020:8FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008=\u0010-\u001a\u0004\u0008;\u0010<R\u001a\u0010B\u001a\u00020\u00188FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008A\u0010-\u001a\u0004\u0008?\u0010@R\u0011\u0010D\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010!R\u0011\u0010F\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008E\u0010!R\u0011\u0010H\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010<R\u0011\u0010J\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008I\u0010<R\u0011\u0010L\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008K\u0010<R\u0011\u0010N\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008M\u0010<R\u0011\u0010P\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008O\u0010<R\u0011\u0010R\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010<R\u0011\u0010T\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010<R\u0011\u0010V\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010<R\u0011\u0010X\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010<\u00a8\u0006Y"
    }
    d2 = {
        "Landroidx/compose/ui/unit/t;",
        "",
        "",
        "left",
        "top",
        "right",
        "bottom",
        "<init>",
        "(IIII)V",
        "Landroidx/compose/ui/unit/r;",
        "offset",
        "O",
        "(J)Landroidx/compose/ui/unit/t;",
        "translateX",
        "translateY",
        "N",
        "(II)Landroidx/compose/ui/unit/t;",
        "delta",
        "I",
        "(I)Landroidx/compose/ui/unit/t;",
        "i",
        "other",
        "J",
        "(Landroidx/compose/ui/unit/t;)Landroidx/compose/ui/unit/t;",
        "",
        "M",
        "(Landroidx/compose/ui/unit/t;)Z",
        "f",
        "(J)Z",
        "",
        "toString",
        "()Ljava/lang/String;",
        "b",
        "()I",
        "c",
        "d",
        "e",
        "g",
        "(IIII)Landroidx/compose/ui/unit/t;",
        "hashCode",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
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
        "Landroidx/compose/ui/unit/v;",
        "z",
        "()J",
        "A",
        "size",
        "K",
        "()Z",
        "L",
        "isEmpty",
        "w",
        "minDimension",
        "v",
        "maxDimension",
        "E",
        "topLeft",
        "D",
        "topCenter",
        "F",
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
        "ui-unit"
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
        "SMAP\nIntRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRect\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,276:1\n30#2:277\n80#3:278\n80#3:280\n80#3:282\n80#3:284\n80#3:286\n80#3:288\n80#3:290\n80#3:292\n80#3:294\n80#3:296\n32#4:279\n32#4:281\n32#4:283\n32#4:285\n32#4:287\n32#4:289\n32#4:291\n32#4:293\n32#4:295\n*S KotlinDebug\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRect\n*L\n71#1:277\n71#1:278\n139#1:280\n143#1:282\n147#1:284\n151#1:286\n160#1:288\n164#1:290\n168#1:292\n173#1:294\n179#1:296\n139#1:279\n143#1:281\n147#1:283\n151#1:285\n160#1:287\n164#1:289\n168#1:291\n173#1:293\n179#1:295\n*E\n"
    }
.end annotation


# static fields
.field public static final e:Landroidx/compose/ui/unit/t$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I

.field private static final g:Landroidx/compose/ui/unit/t;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:I

.field private final b:I

.field private final c:I

.field private final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/unit/t$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/unit/t;->e:Landroidx/compose/ui/unit/t$a;

    .line 8
    new-instance v0, Landroidx/compose/ui/unit/t;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1, v1, v1, v1}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 14
    sput-object v0, Landroidx/compose/ui/unit/t;->g:Landroidx/compose/ui/unit/t;

    .line 16
    return-void
.end method

.method public constructor <init>(IIII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 6
    iput p2, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 8
    iput p3, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 10
    iput p4, p0, Landroidx/compose/ui/unit/t;->d:I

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

.method public static synthetic L()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final synthetic a()Landroidx/compose/ui/unit/t;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/unit/t;->g:Landroidx/compose/ui/unit/t;

    .line 3
    return-object v0
.end method

.method public static h(Landroidx/compose/ui/unit/t;IIIIILjava/lang/Object;)Landroidx/compose/ui/unit/t;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 3
    if-eqz p6, :cond_0

    .line 5
    iget p1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 9
    if-eqz p6, :cond_1

    .line 11
    iget p2, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 13
    :cond_1
    and-int/lit8 p6, p5, 0x4

    .line 15
    if-eqz p6, :cond_2

    .line 17
    iget p3, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 19
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 21
    if-eqz p5, :cond_3

    .line 23
    iget p4, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 25
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    new-instance p0, Landroidx/compose/ui/unit/t;

    .line 30
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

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
.method public final B()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 3
    return v0
.end method

.method public final D()J
    .locals 7

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->G()I

    .line 6
    move-result v1

    .line 7
    div-int/lit8 v1, v1, 0x2

    .line 9
    add-int/2addr v1, v0

    .line 10
    iget v0, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 12
    int-to-long v1, v1

    .line 13
    const/16 v3, 0x20

    .line 15
    shl-long/2addr v1, v3

    .line 16
    int-to-long v3, v0

    .line 17
    const-wide v5, 0xffffffffL

    .line 22
    and-long/2addr v3, v5

    .line 23
    or-long v0, v1, v3

    .line 25
    return-wide v0
.end method

.method public final E()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 5
    int-to-long v2, v0

    .line 6
    const/16 v0, 0x20

    .line 8
    shl-long/2addr v2, v0

    .line 9
    int-to-long v0, v1

    .line 10
    const-wide v4, 0xffffffffL

    .line 15
    and-long/2addr v0, v4

    .line 16
    or-long/2addr v0, v2

    .line 17
    return-wide v0
.end method

.method public final F()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 5
    int-to-long v2, v0

    .line 6
    const/16 v0, 0x20

    .line 8
    shl-long/2addr v2, v0

    .line 9
    int-to-long v0, v1

    .line 10
    const-wide v4, 0xffffffffL

    .line 15
    and-long/2addr v0, v4

    .line 16
    or-long/2addr v0, v2

    .line 17
    return-wide v0
.end method

.method public final G()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public final I(I)Landroidx/compose/ui/unit/t;
    .locals 5
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/unit/t;

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 5
    sub-int/2addr v1, p1

    .line 6
    iget v2, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 8
    sub-int/2addr v2, p1

    .line 9
    iget v3, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 11
    add-int/2addr v3, p1

    .line 12
    iget v4, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 14
    add-int/2addr v4, p1

    .line 15
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 18
    return-object v0
.end method

.method public final J(Landroidx/compose/ui/unit/t;)Landroidx/compose/ui/unit/t;
    .locals 5
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/unit/t;

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 5
    iget v2, p1, Landroidx/compose/ui/unit/t;->a:I

    .line 7
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 10
    move-result v1

    .line 11
    iget v2, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 13
    iget v3, p1, Landroidx/compose/ui/unit/t;->b:I

    .line 15
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 18
    move-result v2

    .line 19
    iget v3, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 21
    iget v4, p1, Landroidx/compose/ui/unit/t;->c:I

    .line 23
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 26
    move-result v3

    .line 27
    iget v4, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 29
    iget p1, p1, Landroidx/compose/ui/unit/t;->d:I

    .line 31
    invoke-static {v4, p1}, Ljava/lang/Math;->min(II)I

    .line 34
    move-result p1

    .line 35
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 38
    return-object v0
.end method

.method public final K()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 5
    if-ge v0, v1, :cond_1

    .line 7
    iget v0, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 9
    iget v1, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 11
    if-lt v0, v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method public final M(Landroidx/compose/ui/unit/t;)Z
    .locals 3
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 3
    iget v1, p1, Landroidx/compose/ui/unit/t;->a:I

    .line 5
    const/4 v2, 0x0

    .line 6
    if-le v0, v1, :cond_2

    .line 8
    iget v0, p1, Landroidx/compose/ui/unit/t;->c:I

    .line 10
    iget v1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 12
    if-gt v0, v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget v0, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 17
    iget v1, p1, Landroidx/compose/ui/unit/t;->b:I

    .line 19
    if-le v0, v1, :cond_2

    .line 21
    iget p1, p1, Landroidx/compose/ui/unit/t;->d:I

    .line 23
    iget v0, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 25
    if-gt p1, v0, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_2
    :goto_0
    return v2
.end method

.method public final N(II)Landroidx/compose/ui/unit/t;
    .locals 4
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/unit/t;

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 5
    add-int/2addr v1, p1

    .line 6
    iget v2, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 8
    add-int/2addr v2, p2

    .line 9
    iget v3, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 11
    add-int/2addr v3, p1

    .line 12
    iget p1, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 14
    add-int/2addr p1, p2

    .line 15
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 18
    return-object v0
.end method

.method public final O(J)Landroidx/compose/ui/unit/t;
    .locals 6
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/unit/t;

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long v2, p1, v2

    .line 9
    long-to-int v2, v2

    .line 10
    add-int/2addr v1, v2

    .line 11
    iget v3, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 13
    const-wide v4, 0xffffffffL

    .line 18
    and-long/2addr p1, v4

    .line 19
    long-to-int p1, p1

    .line 20
    add-int/2addr v3, p1

    .line 21
    iget p2, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 23
    add-int/2addr p2, v2

    .line 24
    iget v2, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 26
    add-int/2addr v2, p1

    .line 27
    invoke-direct {v0, v1, v3, p2, v2}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 30
    return-object v0
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 3
    return v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 3
    return v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 3
    return v0
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->d:I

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
    instance-of v1, p1, Landroidx/compose/ui/unit/t;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/ui/unit/t;

    .line 13
    iget v1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 15
    iget v3, p1, Landroidx/compose/ui/unit/t;->a:I

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget v1, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 22
    iget v3, p1, Landroidx/compose/ui/unit/t;->b:I

    .line 24
    if-eq v1, v3, :cond_3

    .line 26
    return v2

    .line 27
    :cond_3
    iget v1, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 29
    iget v3, p1, Landroidx/compose/ui/unit/t;->c:I

    .line 31
    if-eq v1, v3, :cond_4

    .line 33
    return v2

    .line 34
    :cond_4
    iget v1, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 36
    iget p1, p1, Landroidx/compose/ui/unit/t;->d:I

    .line 38
    if-eq v1, p1, :cond_5

    .line 40
    return v2

    .line 41
    :cond_5
    return v0
.end method

.method public final f(J)Z
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v0, p1, v0

    .line 5
    long-to-int v0, v0

    .line 6
    iget v1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 8
    if-lt v0, v1, :cond_0

    .line 10
    iget v1, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 12
    if-ge v0, v1, :cond_0

    .line 14
    const-wide v0, 0xffffffffL

    .line 19
    and-long/2addr p1, v0

    .line 20
    long-to-int p1, p1

    .line 21
    iget p2, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 23
    if-lt p1, p2, :cond_0

    .line 25
    iget p2, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 27
    if-ge p1, p2, :cond_0

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method public final g(IIII)Landroidx/compose/ui/unit/t;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/unit/t;

    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 6
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 15
    move-result v0

    .line 16
    iget v2, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 18
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 21
    move-result v0

    .line 22
    iget v1, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 24
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 27
    move-result v1

    .line 28
    add-int/2addr v1, v0

    .line 29
    return v1
.end method

.method public final i(I)Landroidx/compose/ui/unit/t;
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    neg-int p1, p1

    .line 2
    invoke-virtual {p0, p1}, Landroidx/compose/ui/unit/t;->I(I)Landroidx/compose/ui/unit/t;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 3
    return v0
.end method

.method public final l()J
    .locals 7

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->G()I

    .line 6
    move-result v1

    .line 7
    div-int/lit8 v1, v1, 0x2

    .line 9
    add-int/2addr v1, v0

    .line 10
    iget v0, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 12
    int-to-long v1, v1

    .line 13
    const/16 v3, 0x20

    .line 15
    shl-long/2addr v1, v3

    .line 16
    int-to-long v3, v0

    .line 17
    const-wide v5, 0xffffffffL

    .line 22
    and-long/2addr v3, v5

    .line 23
    or-long v0, v1, v3

    .line 25
    return-wide v0
.end method

.method public final m()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 5
    int-to-long v2, v0

    .line 6
    const/16 v0, 0x20

    .line 8
    shl-long/2addr v2, v0

    .line 9
    int-to-long v0, v1

    .line 10
    const-wide v4, 0xffffffffL

    .line 15
    and-long/2addr v0, v4

    .line 16
    or-long/2addr v0, v2

    .line 17
    return-wide v0
.end method

.method public final n()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 5
    int-to-long v2, v0

    .line 6
    const/16 v0, 0x20

    .line 8
    shl-long/2addr v2, v0

    .line 9
    int-to-long v0, v1

    .line 10
    const-wide v4, 0xffffffffL

    .line 15
    and-long/2addr v0, v4

    .line 16
    or-long/2addr v0, v2

    .line 17
    return-wide v0
.end method

.method public final o()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->G()I

    .line 6
    move-result v1

    .line 7
    div-int/lit8 v1, v1, 0x2

    .line 9
    add-int/2addr v1, v0

    .line 10
    iget v0, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 12
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->r()I

    .line 15
    move-result v2

    .line 16
    div-int/lit8 v2, v2, 0x2

    .line 18
    add-int/2addr v2, v0

    .line 19
    int-to-long v0, v1

    .line 20
    const/16 v3, 0x20

    .line 22
    shl-long/2addr v0, v3

    .line 23
    int-to-long v2, v2

    .line 24
    const-wide v4, 0xffffffffL

    .line 29
    and-long/2addr v2, v4

    .line 30
    or-long/2addr v0, v2

    .line 31
    return-wide v0
.end method

.method public final p()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->r()I

    .line 8
    move-result v2

    .line 9
    div-int/lit8 v2, v2, 0x2

    .line 11
    add-int/2addr v2, v1

    .line 12
    int-to-long v0, v0

    .line 13
    const/16 v3, 0x20

    .line 15
    shl-long/2addr v0, v3

    .line 16
    int-to-long v2, v2

    .line 17
    const-wide v4, 0xffffffffL

    .line 22
    and-long/2addr v2, v4

    .line 23
    or-long/2addr v0, v2

    .line 24
    return-wide v0
.end method

.method public final q()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->r()I

    .line 8
    move-result v2

    .line 9
    div-int/lit8 v2, v2, 0x2

    .line 11
    add-int/2addr v2, v1

    .line 12
    int-to-long v0, v0

    .line 13
    const/16 v3, 0x20

    .line 15
    shl-long/2addr v0, v3

    .line 16
    int-to-long v2, v2

    .line 17
    const-wide v4, 0xffffffffL

    .line 22
    and-long/2addr v2, v4

    .line 23
    or-long/2addr v0, v2

    .line 24
    return-wide v0
.end method

.method public final r()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public final t()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "IntRect.fromLTRB("

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/compose/ui/unit/t;->a:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", "

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v2, p0, Landroidx/compose/ui/unit/t;->b:I

    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    iget v2, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    iget v1, p0, Landroidx/compose/ui/unit/t;->d:I

    .line 36
    const/16 v2, 0x29

    .line 38
    invoke-static {v0, v1, v2}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method

.method public final v()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->G()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->r()I

    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 16
    move-result v1

    .line 17
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public final w()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->G()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->r()I

    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 16
    move-result v1

    .line 17
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public final x()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/unit/t;->c:I

    .line 3
    return v0
.end method

.method public final z()J
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->G()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->r()I

    .line 8
    move-result v1

    .line 9
    int-to-long v2, v0

    .line 10
    const/16 v0, 0x20

    .line 12
    shl-long/2addr v2, v0

    .line 13
    int-to-long v0, v1

    .line 14
    const-wide v4, 0xffffffffL

    .line 19
    and-long/2addr v0, v4

    .line 20
    or-long/2addr v0, v2

    .line 21
    return-wide v0
.end method

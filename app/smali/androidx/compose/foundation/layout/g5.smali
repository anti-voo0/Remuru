.class final Landroidx/compose/foundation/layout/g5;
.super Ljava/lang/Object;
.source "FlowLayout.kt"

# interfaces
.implements Landroidx/compose/ui/layout/m1;
.implements Landroidx/compose/foundation/layout/w4;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowMeasurePolicy\n+ 2 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1585:1\n967#2,33:1586\n1000#2,40:1620\n933#2,4:1660\n937#2,11:1667\n948#2:1679\n1085#2,111:1680\n1#3:1619\n71#4,3:1664\n75#4:1678\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowMeasurePolicy\n*L\n869#1:1586,33\n869#1:1620,40\n886#1:1660,4\n886#1:1667,11\n886#1:1679\n903#1:1680,111\n869#1:1619\n886#1:1664,3\n886#1:1678\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001f\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0011\u0008\u0082\u0008\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tH\u00c2\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tH\u00c2\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u000eH\u00c2\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000eH\u00c2\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0011H\u00c2\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ/\u0010$\u001a\u00020#*\u00020\u001d2\u0012\u0010 \u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001f0\u001e0\u001e2\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008$\u0010%J/\u0010)\u001a\u00020\u000e*\u00020&2\u0012\u0010 \u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\'0\u001e0\u001e2\u0006\u0010(\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008)\u0010*J/\u0010,\u001a\u00020\u000e*\u00020&2\u0012\u0010 \u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\'0\u001e0\u001e2\u0006\u0010+\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008,\u0010*J/\u0010-\u001a\u00020\u000e*\u00020&2\u0012\u0010 \u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\'0\u001e0\u001e2\u0006\u0010+\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008-\u0010*J/\u0010.\u001a\u00020\u000e*\u00020&2\u0012\u0010 \u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\'0\u001e0\u001e2\u0006\u0010(\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008.\u0010*JK\u00101\u001a\u00020\u000e2\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\'0\u001e2\u0006\u0010/\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u00081\u00102J+\u00104\u001a\u00020\u000e2\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\'0\u001e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000e\u00a2\u0006\u0004\u00084\u00105JK\u00107\u001a\u00020\u000e2\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\'0\u001e2\u0006\u00106\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u00087\u00102J\u0019\u00109\u001a\u00020\u000e*\u00020\'2\u0006\u00108\u001a\u00020\u000e\u00a2\u0006\u0004\u00089\u0010:J\u0019\u0010;\u001a\u00020\u000e*\u00020\'2\u0006\u00108\u001a\u00020\u000e\u00a2\u0006\u0004\u0008;\u0010:J\u0019\u0010<\u001a\u00020\u000e*\u00020\'2\u0006\u00108\u001a\u00020\u000e\u00a2\u0006\u0004\u0008<\u0010:J\u0010\u0010=\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008=\u0010>J\u0010\u0010?\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008?\u0010@J\u0010\u0010A\u001a\u00020\u0007H\u00c6\u0003\u00a2\u0006\u0004\u0008A\u0010BJ\u0010\u0010C\u001a\u00020\u000bH\u00c6\u0003\u00a2\u0006\u0004\u0008C\u0010DJj\u0010E\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\r\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0011H\u00c6\u0001\u00a2\u0006\u0004\u0008E\u0010FJ\u0010\u0010H\u001a\u00020GH\u00d6\u0001\u00a2\u0006\u0004\u0008H\u0010IJ\u0010\u0010J\u001a\u00020\u000eH\u00d6\u0001\u00a2\u0006\u0004\u0008J\u0010\u0019J\u001a\u0010M\u001a\u00020\u00032\u0008\u0010L\u001a\u0004\u0018\u00010KH\u00d6\u0003\u00a2\u0006\u0004\u0008M\u0010NR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008$\u0010O\u001a\u0004\u0008P\u0010>R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008,\u0010Q\u001a\u0004\u0008R\u0010@R\u001a\u0010\u0008\u001a\u00020\u00078\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010S\u001a\u0004\u0008T\u0010BR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u00107R\u001a\u0010\u000c\u001a\u00020\u000b8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008.\u0010U\u001a\u0004\u0008V\u0010DR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008W\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Z\u0010YR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010[\u00a8\u0006\\"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/g5;",
        "Landroidx/compose/ui/layout/m1;",
        "Landroidx/compose/foundation/layout/w4;",
        "",
        "isHorizontal",
        "Landroidx/compose/foundation/layout/t$e;",
        "horizontalArrangement",
        "Landroidx/compose/foundation/layout/t$n;",
        "verticalArrangement",
        "Landroidx/compose/ui/unit/i;",
        "mainAxisSpacing",
        "Landroidx/compose/foundation/layout/a2;",
        "crossAxisAlignment",
        "crossAxisArrangementSpacing",
        "",
        "maxItemsInMainAxis",
        "maxLines",
        "Landroidx/compose/foundation/layout/t4;",
        "overflow",
        "<init>",
        "(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "x",
        "()F",
        "z",
        "A",
        "()I",
        "B",
        "C",
        "()Landroidx/compose/foundation/layout/t4;",
        "Landroidx/compose/ui/layout/h1;",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "a",
        "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/ui/layout/a0;",
        "height",
        "c",
        "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I",
        "width",
        "b",
        "d",
        "e",
        "crossAxisAvailable",
        "crossAxisSpacing",
        "L",
        "(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/t4;)I",
        "arrangementSpacing",
        "G",
        "(Ljava/util/List;II)I",
        "mainAxisAvailable",
        "F",
        "size",
        "H",
        "(Landroidx/compose/ui/layout/a0;I)I",
        "K",
        "M",
        "s",
        "()Z",
        "v",
        "()Landroidx/compose/foundation/layout/t$e;",
        "w",
        "()Landroidx/compose/foundation/layout/t$n;",
        "y",
        "()Landroidx/compose/foundation/layout/a2;",
        "D",
        "(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;)Landroidx/compose/foundation/layout/g5;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Z",
        "i",
        "Landroidx/compose/foundation/layout/t$e;",
        "u",
        "Landroidx/compose/foundation/layout/t$n;",
        "q",
        "Landroidx/compose/foundation/layout/a2;",
        "l",
        "f",
        "g",
        "I",
        "h",
        "Landroidx/compose/foundation/layout/t4;",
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
        "SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowMeasurePolicy\n+ 2 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1585:1\n967#2,33:1586\n1000#2,40:1620\n933#2,4:1660\n937#2,11:1667\n948#2:1679\n1085#2,111:1680\n1#3:1619\n71#4,3:1664\n75#4:1678\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowMeasurePolicy\n*L\n869#1:1586,33\n869#1:1620,40\n886#1:1660,4\n886#1:1667,11\n886#1:1679\n903#1:1680,111\n869#1:1619\n886#1:1664,3\n886#1:1678\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Z

.field private final b:Landroidx/compose/foundation/layout/t$e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/layout/t$n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:F

.field private final e:Landroidx/compose/foundation/layout/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:F

.field private final g:I

.field private final h:I

.field private final i:Landroidx/compose/foundation/layout/t4;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private constructor <init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/layout/g5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/layout/g5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 6
    iput p4, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/layout/g5;->e:Landroidx/compose/foundation/layout/a2;

    .line 8
    iput p6, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 9
    iput p7, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 10
    iput p8, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 11
    iput-object p9, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    return-void
.end method

.method public synthetic constructor <init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p9}, Landroidx/compose/foundation/layout/g5;-><init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;)V

    return-void
.end method

.method private final A()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 3
    return v0
.end method

.method private final B()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 3
    return v0
.end method

.method private final C()Landroidx/compose/foundation/layout/t4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 3
    return-object v0
.end method

.method public static E(Landroidx/compose/foundation/layout/g5;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;ILjava/lang/Object;)Landroidx/compose/foundation/layout/g5;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p11, p10, 0x1

    .line 3
    if-eqz p11, :cond_0

    .line 5
    iget-boolean p1, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 7
    :cond_0
    and-int/lit8 p11, p10, 0x2

    .line 9
    if-eqz p11, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/compose/foundation/layout/g5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 13
    :cond_1
    and-int/lit8 p11, p10, 0x4

    .line 15
    if-eqz p11, :cond_2

    .line 17
    iget-object p3, p0, Landroidx/compose/foundation/layout/g5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 19
    :cond_2
    and-int/lit8 p11, p10, 0x8

    .line 21
    if-eqz p11, :cond_3

    .line 23
    iget p4, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 25
    :cond_3
    and-int/lit8 p11, p10, 0x10

    .line 27
    if-eqz p11, :cond_4

    .line 29
    iget-object p5, p0, Landroidx/compose/foundation/layout/g5;->e:Landroidx/compose/foundation/layout/a2;

    .line 31
    :cond_4
    and-int/lit8 p11, p10, 0x20

    .line 33
    if-eqz p11, :cond_5

    .line 35
    iget p6, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 37
    :cond_5
    and-int/lit8 p11, p10, 0x40

    .line 39
    if-eqz p11, :cond_6

    .line 41
    iget p7, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 43
    :cond_6
    and-int/lit16 p11, p10, 0x80

    .line 45
    if-eqz p11, :cond_7

    .line 47
    iget p8, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 49
    :cond_7
    and-int/lit16 p10, p10, 0x100

    .line 51
    if-eqz p10, :cond_8

    .line 53
    iget-object p9, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 55
    :cond_8
    move-object p11, p9

    .line 56
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    move p10, p8

    .line 60
    move p8, p6

    .line 61
    move p6, p4

    .line 62
    move-object p4, p2

    .line 63
    new-instance p2, Landroidx/compose/foundation/layout/g5;

    .line 65
    move p9, p7

    .line 66
    move-object p7, p5

    .line 67
    move-object p5, p3

    .line 68
    move p3, p1

    .line 69
    invoke-direct/range {p2 .. p11}, Landroidx/compose/foundation/layout/g5;-><init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;)V

    .line 72
    return-object p2
.end method

.method private static final I(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final J(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static m(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static o(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private final x()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 3
    return v0
.end method

.method private final z()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 3
    return v0
.end method


# virtual methods
.method public final D(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;)Landroidx/compose/foundation/layout/g5;
    .locals 10
    .param p2    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/layout/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/layout/t4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/g5;

    .line 3
    move v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move/from16 v6, p6

    .line 10
    move/from16 v7, p7

    .line 12
    move/from16 v8, p8

    .line 14
    move-object/from16 v9, p9

    .line 16
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/layout/g5;-><init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;)V

    .line 19
    return-object v0
.end method

.method public final F(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/t4;)I
    .locals 27
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/layout/t4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;IIIII",
            "Landroidx/compose/foundation/layout/t4;",
            ")I"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v3, :cond_0

    .line 14
    invoke-static {v4, v4}, Landroidx/collection/k0;->d(II)J

    .line 17
    move-result-wide v1

    .line 18
    goto/16 :goto_11

    .line 20
    :cond_0
    const v3, 0x7fffffff

    .line 23
    invoke-static {v4, v2, v4, v3}, Landroidx/compose/ui/unit/d;->a(IIII)J

    .line 26
    move-result-wide v8

    .line 27
    new-instance v10, Landroidx/compose/foundation/layout/d4;

    .line 29
    const/4 v13, 0x0

    .line 30
    move/from16 v11, p3

    .line 32
    move/from16 v12, p4

    .line 34
    move/from16 v6, p5

    .line 36
    move-object/from16 v7, p7

    .line 38
    move-object v5, v10

    .line 39
    move/from16 v10, p6

    .line 41
    invoke-direct/range {v5 .. v13}, Landroidx/compose/foundation/layout/d4;-><init>(ILandroidx/compose/foundation/layout/t4;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 44
    move-object v10, v5

    .line 45
    invoke-static {v1, v4}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 48
    move-result-object v5

    .line 49
    check-cast v5, Landroidx/compose/ui/layout/a0;

    .line 51
    if-eqz v5, :cond_1

    .line 53
    invoke-virtual {v0, v5, v2}, Landroidx/compose/foundation/layout/g5;->K(Landroidx/compose/ui/layout/a0;I)I

    .line 56
    move-result v6

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move v6, v4

    .line 59
    :goto_0
    if-eqz v5, :cond_2

    .line 61
    invoke-virtual {v0, v5, v6}, Landroidx/compose/foundation/layout/g5;->M(Landroidx/compose/ui/layout/a0;I)I

    .line 64
    move-result v7

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    move v7, v4

    .line 67
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 70
    move-result v8

    .line 71
    const/4 v9, 0x1

    .line 72
    if-le v8, v9, :cond_3

    .line 74
    move v11, v9

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    move v11, v4

    .line 77
    :goto_2
    invoke-static {v2, v3}, Landroidx/collection/k0;->d(II)J

    .line 80
    move-result-wide v13

    .line 81
    const/4 v8, 0x0

    .line 82
    if-nez v5, :cond_4

    .line 84
    move-object v15, v8

    .line 85
    goto :goto_3

    .line 86
    :cond_4
    invoke-static {v7, v6}, Landroidx/collection/k0;->d(II)J

    .line 89
    move-result-wide v15

    .line 90
    invoke-static/range {v15 .. v16}, Landroidx/collection/k0;->a(J)Landroidx/collection/k0;

    .line 93
    move-result-object v12

    .line 94
    move-object v15, v12

    .line 95
    :goto_3
    const/16 v19, 0x0

    .line 97
    const/16 v20, 0x0

    .line 99
    const/4 v12, 0x0

    .line 100
    const/16 v16, 0x0

    .line 102
    const/16 v17, 0x0

    .line 104
    const/16 v18, 0x0

    .line 106
    invoke-virtual/range {v10 .. v20}, Landroidx/compose/foundation/layout/d4;->b(ZIJLandroidx/collection/k0;IIIZZ)Landroidx/compose/foundation/layout/d4$b;

    .line 109
    move-result-object v11

    .line 110
    invoke-virtual {v11}, Landroidx/compose/foundation/layout/d4$b;->a()Z

    .line 113
    move-result v11

    .line 114
    const-wide v21, 0xffffffffL

    .line 119
    if-eqz v11, :cond_7

    .line 121
    if-eqz v5, :cond_5

    .line 123
    :goto_4
    move-object/from16 v7, p7

    .line 125
    goto :goto_5

    .line 126
    :cond_5
    move v9, v4

    .line 127
    goto :goto_4

    .line 128
    :goto_5
    invoke-virtual {v7, v9, v4, v4}, Landroidx/compose/foundation/layout/t4;->i(ZII)Landroidx/collection/k0;

    .line 131
    move-result-object v1

    .line 132
    if-eqz v1, :cond_6

    .line 134
    iget-wide v1, v1, Landroidx/collection/k0;->a:J

    .line 136
    and-long v1, v1, v21

    .line 138
    long-to-int v1, v1

    .line 139
    goto :goto_6

    .line 140
    :cond_6
    move v1, v4

    .line 141
    :goto_6
    invoke-static {v1, v4}, Landroidx/collection/k0;->d(II)J

    .line 144
    move-result-wide v1

    .line 145
    goto/16 :goto_11

    .line 147
    :cond_7
    move-object v5, v1

    .line 148
    check-cast v5, Ljava/util/Collection;

    .line 150
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 153
    move-result v5

    .line 154
    move v14, v2

    .line 155
    move v12, v4

    .line 156
    move v15, v12

    .line 157
    move/from16 v23, v15

    .line 159
    move/from16 v13, v16

    .line 161
    move/from16 v11, v18

    .line 163
    :goto_7
    if-ge v12, v5, :cond_10

    .line 165
    sub-int v7, v14, v7

    .line 167
    add-int/lit8 v14, v12, 0x1

    .line 169
    invoke-static {v11, v6}, Ljava/lang/Math;->max(II)I

    .line 172
    move-result v18

    .line 173
    invoke-static {v1, v14}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 176
    move-result-object v6

    .line 177
    check-cast v6, Landroidx/compose/ui/layout/a0;

    .line 179
    if-eqz v6, :cond_8

    .line 181
    invoke-virtual {v0, v6, v2}, Landroidx/compose/foundation/layout/g5;->K(Landroidx/compose/ui/layout/a0;I)I

    .line 184
    move-result v11

    .line 185
    goto :goto_8

    .line 186
    :cond_8
    move v11, v4

    .line 187
    :goto_8
    if-eqz v6, :cond_9

    .line 189
    invoke-virtual {v0, v6, v11}, Landroidx/compose/foundation/layout/g5;->M(Landroidx/compose/ui/layout/a0;I)I

    .line 192
    move-result v15

    .line 193
    add-int v15, v15, p3

    .line 195
    goto :goto_9

    .line 196
    :cond_9
    move v15, v4

    .line 197
    :goto_9
    add-int/lit8 v12, v12, 0x2

    .line 199
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 202
    move-result v4

    .line 203
    if-ge v12, v4, :cond_a

    .line 205
    move v4, v9

    .line 206
    goto :goto_a

    .line 207
    :cond_a
    const/4 v4, 0x0

    .line 208
    :goto_a
    sub-int v12, v14, v23

    .line 210
    move/from16 v16, v13

    .line 212
    move/from16 v19, v14

    .line 214
    invoke-static {v7, v3}, Landroidx/collection/k0;->d(II)J

    .line 217
    move-result-wide v13

    .line 218
    if-nez v6, :cond_b

    .line 220
    move-object/from16 v20, v8

    .line 222
    :goto_b
    move/from16 v24, v19

    .line 224
    goto :goto_c

    .line 225
    :cond_b
    invoke-static {v15, v11}, Landroidx/collection/k0;->d(II)J

    .line 228
    move-result-wide v24

    .line 229
    invoke-static/range {v24 .. v25}, Landroidx/collection/k0;->a(J)Landroidx/collection/k0;

    .line 232
    move-result-object v20

    .line 233
    goto :goto_b

    .line 234
    :goto_c
    const/16 v19, 0x0

    .line 236
    move/from16 v25, v15

    .line 238
    move-object/from16 v15, v20

    .line 240
    const/16 v20, 0x0

    .line 242
    move/from16 v26, v11

    .line 244
    move v11, v4

    .line 245
    move/from16 v4, v26

    .line 247
    invoke-virtual/range {v10 .. v20}, Landroidx/compose/foundation/layout/d4;->b(ZIJLandroidx/collection/k0;IIIZZ)Landroidx/compose/foundation/layout/d4$b;

    .line 250
    move-result-object v11

    .line 251
    invoke-virtual {v11}, Landroidx/compose/foundation/layout/d4$b;->b()Z

    .line 254
    move-result v13

    .line 255
    if-eqz v13, :cond_f

    .line 257
    add-int v18, v18, p4

    .line 259
    add-int v14, v18, v17

    .line 261
    move/from16 v13, v16

    .line 263
    move/from16 v16, v12

    .line 265
    if-eqz v6, :cond_c

    .line 267
    move v12, v9

    .line 268
    :goto_d
    move v15, v7

    .line 269
    goto :goto_e

    .line 270
    :cond_c
    const/4 v12, 0x0

    .line 271
    goto :goto_d

    .line 272
    :goto_e
    invoke-virtual/range {v10 .. v16}, Landroidx/compose/foundation/layout/d4;->a(Landroidx/compose/foundation/layout/d4$b;ZIIII)Landroidx/compose/foundation/layout/d4$a;

    .line 275
    move-result-object v6

    .line 276
    move/from16 v16, v13

    .line 278
    sub-int v15, v25, p3

    .line 280
    add-int/lit8 v13, v16, 0x1

    .line 282
    invoke-virtual {v11}, Landroidx/compose/foundation/layout/d4$b;->a()Z

    .line 285
    move-result v7

    .line 286
    if-eqz v7, :cond_e

    .line 288
    if-eqz v6, :cond_d

    .line 290
    invoke-virtual {v6}, Landroidx/compose/foundation/layout/d4$a;->b()J

    .line 293
    move-result-wide v1

    .line 294
    invoke-virtual {v6}, Landroidx/compose/foundation/layout/d4$a;->c()Z

    .line 297
    move-result v3

    .line 298
    if-nez v3, :cond_d

    .line 300
    and-long v1, v1, v21

    .line 302
    long-to-int v1, v1

    .line 303
    add-int v1, v1, p4

    .line 305
    add-int/2addr v14, v1

    .line 306
    :cond_d
    move/from16 v17, v14

    .line 308
    move/from16 v15, v24

    .line 310
    goto :goto_10

    .line 311
    :cond_e
    move/from16 v17, v14

    .line 313
    move v7, v15

    .line 314
    move/from16 v23, v24

    .line 316
    const/4 v11, 0x0

    .line 317
    move v14, v2

    .line 318
    goto :goto_f

    .line 319
    :cond_f
    move v15, v7

    .line 320
    move v14, v15

    .line 321
    move/from16 v13, v16

    .line 323
    move/from16 v11, v18

    .line 325
    move/from16 v7, v25

    .line 327
    :goto_f
    move v6, v4

    .line 328
    move/from16 v12, v24

    .line 330
    move v15, v12

    .line 331
    const/4 v4, 0x0

    .line 332
    goto/16 :goto_7

    .line 334
    :cond_10
    :goto_10
    sub-int v1, v17, p4

    .line 336
    invoke-static {v1, v15}, Landroidx/collection/k0;->d(II)J

    .line 339
    move-result-wide v1

    .line 340
    :goto_11
    const/16 v3, 0x20

    .line 342
    shr-long/2addr v1, v3

    .line 343
    long-to-int v1, v1

    .line 344
    return v1
.end method

.method public final G(Ljava/util/List;II)I
    .locals 10
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 3
    move-object v1, p1

    .line 4
    check-cast v1, Ljava/util/Collection;

    .line 6
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    move v4, v3

    .line 13
    move v5, v4

    .line 14
    move v6, v5

    .line 15
    :goto_0
    if-ge v3, v1, :cond_2

    .line 17
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v7

    .line 21
    check-cast v7, Landroidx/compose/ui/layout/a0;

    .line 23
    invoke-virtual {p0, v7, p2}, Landroidx/compose/foundation/layout/g5;->H(Landroidx/compose/ui/layout/a0;I)I

    .line 26
    move-result v7

    .line 27
    add-int/2addr v7, p3

    .line 28
    add-int/lit8 v8, v3, 0x1

    .line 30
    sub-int v9, v8, v5

    .line 32
    if-eq v9, v0, :cond_1

    .line 34
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 37
    move-result v9

    .line 38
    if-ne v8, v9, :cond_0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    add-int/2addr v6, v7

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    :goto_1
    add-int/2addr v6, v7

    .line 44
    sub-int/2addr v6, p3

    .line 45
    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    .line 48
    move-result v4

    .line 49
    move v6, v2

    .line 50
    move v5, v3

    .line 51
    :goto_2
    move v3, v8

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return v4
.end method

.method public final H(Landroidx/compose/ui/layout/a0;I)I
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1, p2}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-interface {p1, p2}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final K(Landroidx/compose/ui/layout/a0;I)I
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1, p2}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-interface {p1, p2}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final L(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/t4;)I
    .locals 16
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/layout/t4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;IIIII",
            "Landroidx/compose/foundation/layout/t4;",
            ")I"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v10, p2

    .line 7
    move/from16 v7, p5

    .line 9
    move/from16 v8, p6

    .line 11
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 18
    return v3

    .line 19
    :cond_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 22
    move-result v2

    .line 23
    move v4, v2

    .line 24
    new-array v2, v4, [I

    .line 26
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 29
    move-result v5

    .line 30
    move v6, v3

    .line 31
    new-array v3, v5, [I

    .line 33
    move-object v9, v1

    .line 34
    check-cast v9, Ljava/util/Collection;

    .line 36
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 39
    move-result v9

    .line 40
    move v11, v6

    .line 41
    :goto_0
    if-ge v11, v9, :cond_1

    .line 43
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    move-result-object v12

    .line 47
    check-cast v12, Landroidx/compose/ui/layout/a0;

    .line 49
    invoke-virtual {v0, v12, v10}, Landroidx/compose/foundation/layout/g5;->M(Landroidx/compose/ui/layout/a0;I)I

    .line 52
    move-result v13

    .line 53
    aput v13, v2, v11

    .line 55
    invoke-virtual {v0, v12, v13}, Landroidx/compose/foundation/layout/g5;->K(Landroidx/compose/ui/layout/a0;I)I

    .line 58
    move-result v12

    .line 59
    aput v12, v3, v11

    .line 61
    add-int/lit8 v11, v11, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    const v9, 0x7fffffff

    .line 67
    if-eq v8, v9, :cond_2

    .line 69
    if-eq v7, v9, :cond_2

    .line 71
    mul-int v9, v7, v8

    .line 73
    :cond_2
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 76
    move-result v11

    .line 77
    const/4 v12, 0x1

    .line 78
    if-ge v9, v11, :cond_4

    .line 80
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/foundation/layout/t4;->p()Landroidx/compose/foundation/layout/p4$a;

    .line 83
    move-result-object v11

    .line 84
    sget-object v13, Landroidx/compose/foundation/layout/p4$a;->ExpandIndicator:Landroidx/compose/foundation/layout/p4$a;

    .line 86
    if-eq v11, v13, :cond_3

    .line 88
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/foundation/layout/t4;->p()Landroidx/compose/foundation/layout/p4$a;

    .line 91
    move-result-object v11

    .line 92
    sget-object v13, Landroidx/compose/foundation/layout/p4$a;->ExpandOrCollapseIndicator:Landroidx/compose/foundation/layout/p4$a;

    .line 94
    if-ne v11, v13, :cond_4

    .line 96
    :cond_3
    :goto_1
    move v11, v12

    .line 97
    goto :goto_2

    .line 98
    :cond_4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 101
    move-result v11

    .line 102
    if-lt v9, v11, :cond_5

    .line 104
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/foundation/layout/t4;->m()I

    .line 107
    move-result v11

    .line 108
    if-lt v8, v11, :cond_5

    .line 110
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/foundation/layout/t4;->p()Landroidx/compose/foundation/layout/p4$a;

    .line 113
    move-result-object v11

    .line 114
    sget-object v13, Landroidx/compose/foundation/layout/p4$a;->ExpandOrCollapseIndicator:Landroidx/compose/foundation/layout/p4$a;

    .line 116
    if-ne v11, v13, :cond_5

    .line 118
    goto :goto_1

    .line 119
    :cond_5
    move v11, v6

    .line 120
    :goto_2
    sub-int/2addr v9, v11

    .line 121
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 124
    move-result v11

    .line 125
    invoke-static {v9, v11}, Ljava/lang/Math;->min(II)I

    .line 128
    move-result v11

    .line 129
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->tw([I)I

    .line 132
    move-result v9

    .line 133
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 136
    move-result v13

    .line 137
    sub-int/2addr v13, v12

    .line 138
    mul-int v13, v13, p3

    .line 140
    add-int/2addr v13, v9

    .line 141
    if-eqz v5, :cond_11

    .line 143
    aget v5, v3, v6

    .line 145
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->Me([I)I

    .line 148
    move-result v9

    .line 149
    if-gt v12, v9, :cond_7

    .line 151
    move v14, v12

    .line 152
    :goto_3
    aget v15, v3, v14

    .line 154
    if-ge v5, v15, :cond_6

    .line 156
    move v5, v15

    .line 157
    :cond_6
    if-eq v14, v9, :cond_7

    .line 159
    add-int/lit8 v14, v14, 0x1

    .line 161
    goto :goto_3

    .line 162
    :cond_7
    if-eqz v4, :cond_10

    .line 164
    aget v4, v2, v6

    .line 166
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->Me([I)I

    .line 169
    move-result v6

    .line 170
    if-gt v12, v6, :cond_9

    .line 172
    :goto_4
    aget v9, v2, v12

    .line 174
    if-ge v4, v9, :cond_8

    .line 176
    move v4, v9

    .line 177
    :cond_8
    if-eq v12, v6, :cond_9

    .line 179
    add-int/lit8 v12, v12, 0x1

    .line 181
    goto :goto_4

    .line 182
    :cond_9
    move v12, v4

    .line 183
    move v4, v13

    .line 184
    :goto_5
    if-gt v12, v13, :cond_f

    .line 186
    if-ne v5, v10, :cond_a

    .line 188
    goto :goto_7

    .line 189
    :cond_a
    add-int v4, v12, v13

    .line 191
    div-int/lit8 v4, v4, 0x2

    .line 193
    move/from16 v5, p3

    .line 195
    move/from16 v6, p4

    .line 197
    move-object/from16 v9, p7

    .line 199
    invoke-static/range {v1 .. v9}, Landroidx/compose/foundation/layout/o4;->t(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/t4;)J

    .line 202
    move-result-wide v14

    .line 203
    const/16 v1, 0x20

    .line 205
    shr-long v5, v14, v1

    .line 207
    long-to-int v5, v5

    .line 208
    const-wide v6, 0xffffffffL

    .line 213
    and-long/2addr v6, v14

    .line 214
    long-to-int v1, v6

    .line 215
    if-gt v5, v10, :cond_e

    .line 217
    if-ge v1, v11, :cond_b

    .line 219
    goto :goto_6

    .line 220
    :cond_b
    if-ge v5, v10, :cond_d

    .line 222
    add-int/lit8 v13, v4, -0x1

    .line 224
    :cond_c
    move-object/from16 v1, p1

    .line 226
    move/from16 v7, p5

    .line 228
    move/from16 v8, p6

    .line 230
    goto :goto_5

    .line 231
    :cond_d
    return v4

    .line 232
    :cond_e
    :goto_6
    add-int/lit8 v12, v4, 0x1

    .line 234
    if-le v12, v13, :cond_c

    .line 236
    return v12

    .line 237
    :cond_f
    :goto_7
    return v4

    .line 238
    :cond_10
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 240
    invoke-direct {v1}, Ljava/util/NoSuchElementException;-><init>()V

    .line 243
    throw v1

    .line 244
    :cond_11
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 246
    invoke-direct {v1}, Ljava/util/NoSuchElementException;-><init>()V

    .line 249
    throw v1
.end method

.method public final M(Landroidx/compose/ui/layout/a0;I)I
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1, p2}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-interface {p1, p2}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 10
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;>;J)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 21
    iget-object v0, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/foundation/layout/t4;->p()Landroidx/compose/foundation/layout/p4$a;

    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Landroidx/compose/foundation/layout/p4$a;->Visible:Landroidx/compose/foundation/layout/p4$a;

    .line 29
    if-eq v0, v1, :cond_1

    .line 31
    :cond_0
    move-object v0, p1

    .line 32
    goto/16 :goto_2

    .line 34
    :cond_1
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/util/List;

    .line 40
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 46
    new-instance v6, Landroidx/compose/foundation/layout/f5;

    .line 48
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 51
    const/4 v7, 0x4

    .line 52
    const/4 v8, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v4, 0x0

    .line 55
    const/4 v5, 0x0

    .line 56
    move-object v2, p1

    .line 57
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :cond_2
    move-object v2, p1

    .line 63
    const/4 p1, 0x1

    .line 64
    invoke-static {p2, p1}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Ljava/util/List;

    .line 70
    const/4 v1, 0x0

    .line 71
    if-eqz p1, :cond_3

    .line 73
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Landroidx/compose/ui/layout/e1;

    .line 79
    move-object v5, p1

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    move-object v5, v1

    .line 82
    :goto_0
    const/4 p1, 0x2

    .line 83
    invoke-static {p2, p1}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Ljava/util/List;

    .line 89
    if-eqz p1, :cond_4

    .line 91
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 94
    move-result-object p1

    .line 95
    move-object v1, p1

    .line 96
    check-cast v1, Landroidx/compose/ui/layout/e1;

    .line 98
    :cond_4
    move-object v6, v1

    .line 99
    iget-object p1, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 101
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 104
    move-result p2

    .line 105
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/layout/t4;->q(I)V

    .line 108
    iget-object v3, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 110
    move-object v4, p0

    .line 111
    move-wide v7, p3

    .line 112
    invoke-virtual/range {v3 .. v8}, Landroidx/compose/foundation/layout/t4;->s(Landroidx/compose/foundation/layout/w4;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/layout/e1;J)V

    .line 115
    move-object v1, v4

    .line 116
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 119
    move-result-object p1

    .line 120
    iget v3, v1, Landroidx/compose/foundation/layout/g5;->d:F

    .line 122
    iget v4, v1, Landroidx/compose/foundation/layout/g5;->f:F

    .line 124
    iget-boolean p2, v1, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 126
    if-eqz p2, :cond_5

    .line 128
    sget-object p2, Landroidx/compose/foundation/layout/e7;->Horizontal:Landroidx/compose/foundation/layout/e7;

    .line 130
    goto :goto_1

    .line 131
    :cond_5
    sget-object p2, Landroidx/compose/foundation/layout/e7;->Vertical:Landroidx/compose/foundation/layout/e7;

    .line 133
    :goto_1
    invoke-static {v7, v8, p2}, Landroidx/compose/foundation/layout/w7;->d(JLandroidx/compose/foundation/layout/e7;)J

    .line 136
    move-result-wide v5

    .line 137
    iget v7, v1, Landroidx/compose/foundation/layout/g5;->g:I

    .line 139
    iget v8, v1, Landroidx/compose/foundation/layout/g5;->h:I

    .line 141
    iget-object v9, v1, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 143
    move-object v0, v2

    .line 144
    move-object v2, p1

    .line 145
    invoke-static/range {v0 .. v9}, Landroidx/compose/foundation/layout/o4;->u(Landroidx/compose/ui/layout/h1;Landroidx/compose/foundation/layout/w4;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/t4;)Landroidx/compose/ui/layout/g1;

    .line 148
    move-result-object p1

    .line 149
    return-object p1

    .line 150
    :goto_2
    new-instance v4, Landroidx/compose/foundation/layout/e5;

    .line 152
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 155
    const/4 v5, 0x4

    .line 156
    const/4 v6, 0x0

    .line 157
    const/4 v1, 0x0

    .line 158
    const/4 v2, 0x0

    .line 159
    const/4 v3, 0x0

    .line 160
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 163
    move-result-object p1

    .line 164
    return-object p1
.end method

.method public b(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 13
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/b0;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;>;I)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v3, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 3
    const/4 v4, 0x1

    .line 4
    invoke-static {p2, v4}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 7
    move-result-object v4

    .line 8
    check-cast v4, Ljava/util/List;

    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v4, :cond_0

    .line 13
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Landroidx/compose/ui/layout/a0;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v4, v5

    .line 21
    :goto_0
    const/4 v6, 0x2

    .line 22
    invoke-static {p2, v6}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Ljava/util/List;

    .line 28
    if-eqz v6, :cond_1

    .line 30
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 33
    move-result-object v5

    .line 34
    check-cast v5, Landroidx/compose/ui/layout/a0;

    .line 36
    :cond_1
    iget-boolean v6, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 38
    const/16 v11, 0xd

    .line 40
    const/4 v12, 0x0

    .line 41
    const/4 v7, 0x0

    .line 42
    const/4 v9, 0x0

    .line 43
    const/4 v10, 0x0

    .line 44
    move/from16 v8, p3

    .line 46
    invoke-static/range {v7 .. v12}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 49
    move-result-wide v9

    .line 50
    move-wide v7, v9

    .line 51
    invoke-virtual/range {v3 .. v8}, Landroidx/compose/foundation/layout/t4;->t(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/layout/a0;ZJ)V

    .line 54
    iget-boolean v3, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 56
    if-eqz v3, :cond_3

    .line 58
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Ljava/util/List;

    .line 64
    if-nez v2, :cond_2

    .line 66
    sget-object v2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 68
    :cond_2
    iget v3, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 70
    invoke-interface {p1, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 73
    move-result v3

    .line 74
    iget v4, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 76
    invoke-interface {p1, v4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 79
    move-result v4

    .line 80
    iget v6, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 82
    iget v5, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 84
    iget-object v7, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 86
    move-object v0, p0

    .line 87
    move-object v1, v2

    .line 88
    move/from16 v2, p3

    .line 90
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/foundation/layout/g5;->F(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/t4;)I

    .line 93
    move-result v1

    .line 94
    return v1

    .line 95
    :cond_3
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Ljava/util/List;

    .line 101
    if-nez v2, :cond_4

    .line 103
    sget-object v2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 105
    :cond_4
    iget v3, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 107
    invoke-interface {p1, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 110
    move-result v3

    .line 111
    iget v4, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 113
    invoke-interface {p1, v4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 116
    move-result v4

    .line 117
    iget v6, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 119
    iget v5, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 121
    iget-object v7, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 123
    move-object v0, p0

    .line 124
    move-object v1, v2

    .line 125
    move/from16 v2, p3

    .line 127
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/foundation/layout/g5;->L(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/t4;)I

    .line 130
    move-result v1

    .line 131
    return v1
.end method

.method public c(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 13
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/b0;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;>;I)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v3, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 3
    const/4 v4, 0x1

    .line 4
    invoke-static {p2, v4}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 7
    move-result-object v4

    .line 8
    check-cast v4, Ljava/util/List;

    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v4, :cond_0

    .line 13
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Landroidx/compose/ui/layout/a0;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v4, v5

    .line 21
    :goto_0
    const/4 v6, 0x2

    .line 22
    invoke-static {p2, v6}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Ljava/util/List;

    .line 28
    if-eqz v6, :cond_1

    .line 30
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 33
    move-result-object v5

    .line 34
    check-cast v5, Landroidx/compose/ui/layout/a0;

    .line 36
    :cond_1
    iget-boolean v6, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 38
    const/4 v11, 0x7

    .line 39
    const/4 v12, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v9, 0x0

    .line 43
    move/from16 v10, p3

    .line 45
    invoke-static/range {v7 .. v12}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 48
    move-result-wide v7

    .line 49
    invoke-virtual/range {v3 .. v8}, Landroidx/compose/foundation/layout/t4;->t(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/layout/a0;ZJ)V

    .line 52
    iget-boolean v3, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 54
    if-eqz v3, :cond_3

    .line 56
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Ljava/util/List;

    .line 62
    if-nez v2, :cond_2

    .line 64
    sget-object v2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 66
    :cond_2
    iget v3, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 68
    invoke-interface {p1, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 71
    move-result v3

    .line 72
    iget v4, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 74
    invoke-interface {p1, v4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 77
    move-result v4

    .line 78
    iget v6, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 80
    iget v5, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 82
    iget-object v7, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 84
    move-object v0, p0

    .line 85
    move-object v1, v2

    .line 86
    move/from16 v2, p3

    .line 88
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/foundation/layout/g5;->L(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/t4;)I

    .line 91
    move-result v1

    .line 92
    return v1

    .line 93
    :cond_3
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Ljava/util/List;

    .line 99
    if-nez v2, :cond_4

    .line 101
    sget-object v2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 103
    :cond_4
    iget v3, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 105
    invoke-interface {p1, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 108
    move-result v3

    .line 109
    iget v4, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 111
    invoke-interface {p1, v4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 114
    move-result v4

    .line 115
    iget v6, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 117
    iget v5, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 119
    iget-object v7, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 121
    move-object v0, p0

    .line 122
    move-object v1, v2

    .line 123
    move/from16 v2, p3

    .line 125
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/foundation/layout/g5;->F(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/t4;)I

    .line 128
    move-result v1

    .line 129
    return v1
.end method

.method public d(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 13
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/b0;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;>;I)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v3, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 3
    const/4 v4, 0x1

    .line 4
    invoke-static {p2, v4}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 7
    move-result-object v4

    .line 8
    check-cast v4, Ljava/util/List;

    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v4, :cond_0

    .line 13
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Landroidx/compose/ui/layout/a0;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v4, v5

    .line 21
    :goto_0
    const/4 v6, 0x2

    .line 22
    invoke-static {p2, v6}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Ljava/util/List;

    .line 28
    if-eqz v6, :cond_1

    .line 30
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 33
    move-result-object v5

    .line 34
    check-cast v5, Landroidx/compose/ui/layout/a0;

    .line 36
    :cond_1
    iget-boolean v6, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 38
    const/16 v11, 0xd

    .line 40
    const/4 v12, 0x0

    .line 41
    const/4 v7, 0x0

    .line 42
    const/4 v9, 0x0

    .line 43
    const/4 v10, 0x0

    .line 44
    move/from16 v8, p3

    .line 46
    invoke-static/range {v7 .. v12}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 49
    move-result-wide v9

    .line 50
    move-wide v7, v9

    .line 51
    invoke-virtual/range {v3 .. v8}, Landroidx/compose/foundation/layout/t4;->t(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/layout/a0;ZJ)V

    .line 54
    iget-boolean v3, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 56
    if-eqz v3, :cond_3

    .line 58
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Ljava/util/List;

    .line 64
    if-nez v2, :cond_2

    .line 66
    sget-object v2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 68
    :cond_2
    iget v3, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 70
    invoke-interface {p1, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 73
    move-result v3

    .line 74
    iget v4, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 76
    invoke-interface {p1, v4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 79
    move-result v4

    .line 80
    iget v6, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 82
    iget v5, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 84
    iget-object v7, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 86
    move-object v0, p0

    .line 87
    move-object v1, v2

    .line 88
    move/from16 v2, p3

    .line 90
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/foundation/layout/g5;->F(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/t4;)I

    .line 93
    move-result v1

    .line 94
    return v1

    .line 95
    :cond_3
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Ljava/util/List;

    .line 101
    if-nez v2, :cond_4

    .line 103
    sget-object v2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 105
    :cond_4
    iget v3, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 107
    invoke-interface {p1, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 110
    move-result v1

    .line 111
    move/from16 v8, p3

    .line 113
    invoke-virtual {p0, v2, v8, v1}, Landroidx/compose/foundation/layout/g5;->G(Ljava/util/List;II)I

    .line 116
    move-result v1

    .line 117
    return v1
.end method

.method public e(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 13
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/b0;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;>;I)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v3, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 3
    const/4 v4, 0x1

    .line 4
    invoke-static {p2, v4}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 7
    move-result-object v4

    .line 8
    check-cast v4, Ljava/util/List;

    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v4, :cond_0

    .line 13
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Landroidx/compose/ui/layout/a0;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v4, v5

    .line 21
    :goto_0
    const/4 v6, 0x2

    .line 22
    invoke-static {p2, v6}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Ljava/util/List;

    .line 28
    if-eqz v6, :cond_1

    .line 30
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 33
    move-result-object v5

    .line 34
    check-cast v5, Landroidx/compose/ui/layout/a0;

    .line 36
    :cond_1
    iget-boolean v6, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 38
    const/4 v11, 0x7

    .line 39
    const/4 v12, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v9, 0x0

    .line 43
    move/from16 v10, p3

    .line 45
    invoke-static/range {v7 .. v12}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 48
    move-result-wide v7

    .line 49
    invoke-virtual/range {v3 .. v8}, Landroidx/compose/foundation/layout/t4;->t(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/layout/a0;ZJ)V

    .line 52
    iget-boolean v3, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 54
    if-eqz v3, :cond_3

    .line 56
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Ljava/util/List;

    .line 62
    if-nez v2, :cond_2

    .line 64
    sget-object v2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 66
    :cond_2
    iget v3, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 68
    invoke-interface {p1, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 71
    move-result v1

    .line 72
    move/from16 v10, p3

    .line 74
    invoke-virtual {p0, v2, v10, v1}, Landroidx/compose/foundation/layout/g5;->G(Ljava/util/List;II)I

    .line 77
    move-result v1

    .line 78
    return v1

    .line 79
    :cond_3
    move/from16 v10, p3

    .line 81
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Ljava/util/List;

    .line 87
    if-nez v2, :cond_4

    .line 89
    sget-object v2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 91
    :cond_4
    iget v3, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 93
    invoke-interface {p1, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 96
    move-result v3

    .line 97
    iget v4, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 99
    invoke-interface {p1, v4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 102
    move-result v4

    .line 103
    iget v6, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 105
    iget v5, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 107
    iget-object v7, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 109
    move-object v0, p0

    .line 110
    move-object v1, v2

    .line 111
    move v2, v10

    .line 112
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/foundation/layout/g5;->F(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/t4;)I

    .line 115
    move-result v1

    .line 116
    return v1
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
    instance-of v1, p1, Landroidx/compose/foundation/layout/g5;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/foundation/layout/g5;

    .line 13
    iget-boolean v1, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 15
    iget-boolean v3, p1, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/layout/g5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 22
    iget-object v3, p1, Landroidx/compose/foundation/layout/g5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/layout/g5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 33
    iget-object v3, p1, Landroidx/compose/foundation/layout/g5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 41
    return v2

    .line 42
    :cond_4
    iget v1, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 44
    iget v3, p1, Landroidx/compose/foundation/layout/g5;->d:F

    .line 46
    invoke-static {v1, v3}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 52
    return v2

    .line 53
    :cond_5
    iget-object v1, p0, Landroidx/compose/foundation/layout/g5;->e:Landroidx/compose/foundation/layout/a2;

    .line 55
    iget-object v3, p1, Landroidx/compose/foundation/layout/g5;->e:Landroidx/compose/foundation/layout/a2;

    .line 57
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_6

    .line 63
    return v2

    .line 64
    :cond_6
    iget v1, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 66
    iget v3, p1, Landroidx/compose/foundation/layout/g5;->f:F

    .line 68
    invoke-static {v1, v3}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_7

    .line 74
    return v2

    .line 75
    :cond_7
    iget v1, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 77
    iget v3, p1, Landroidx/compose/foundation/layout/g5;->g:I

    .line 79
    if-eq v1, v3, :cond_8

    .line 81
    return v2

    .line 82
    :cond_8
    iget v1, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 84
    iget v3, p1, Landroidx/compose/foundation/layout/g5;->h:I

    .line 86
    if-eq v1, v3, :cond_9

    .line 88
    return v2

    .line 89
    :cond_9
    iget-object v1, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 91
    iget-object p1, p1, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 93
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    move-result p1

    .line 97
    if-nez p1, :cond_a

    .line 99
    return v2

    .line 100
    :cond_a
    return v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/foundation/layout/g5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/layout/g5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    iget v2, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 28
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 31
    move-result v0

    .line 32
    iget-object v2, p0, Landroidx/compose/foundation/layout/g5;->e:Landroidx/compose/foundation/layout/a2;

    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 37
    move-result v2

    .line 38
    add-int/2addr v2, v0

    .line 39
    mul-int/2addr v2, v1

    .line 40
    iget v0, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 42
    invoke-static {v0, v2, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 45
    move-result v0

    .line 46
    iget v2, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 48
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 51
    move-result v0

    .line 52
    iget v2, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 54
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 57
    move-result v0

    .line 58
    iget-object v1, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 60
    invoke-virtual {v1}, Landroidx/compose/foundation/layout/t4;->hashCode()I

    .line 63
    move-result v1

    .line 64
    add-int/2addr v1, v0

    .line 65
    return v1
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 3
    return v0
.end method

.method public l()Landroidx/compose/foundation/layout/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/g5;->e:Landroidx/compose/foundation/layout/a2;

    .line 3
    return-object v0
.end method

.method public q()Landroidx/compose/foundation/layout/t$n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/g5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 3
    return-object v0
.end method

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/g5;->a:Z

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
    const-string v1, "FlowMeasurePolicy(isHorizontal="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-boolean v1, p0, Landroidx/compose/foundation/layout/g5;->a:Z

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", horizontalArrangement="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/foundation/layout/g5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", verticalArrangement="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/compose/foundation/layout/g5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", mainAxisSpacing="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget v1, p0, Landroidx/compose/foundation/layout/g5;->d:F

    .line 40
    const-string v2, ", crossAxisAlignment="

    .line 42
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/j1;->a(FLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 45
    iget-object v1, p0, Landroidx/compose/foundation/layout/g5;->e:Landroidx/compose/foundation/layout/a2;

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    const-string v1, ", crossAxisArrangementSpacing="

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    iget v1, p0, Landroidx/compose/foundation/layout/g5;->f:F

    .line 57
    const-string v2, ", maxItemsInMainAxis="

    .line 59
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/j1;->a(FLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 62
    iget v1, p0, Landroidx/compose/foundation/layout/g5;->g:I

    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    const-string v1, ", maxLines="

    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    iget v1, p0, Landroidx/compose/foundation/layout/g5;->h:I

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    const-string v1, ", overflow="

    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    iget-object v1, p0, Landroidx/compose/foundation/layout/g5;->i:Landroidx/compose/foundation/layout/t4;

    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 87
    const/16 v1, 0x29

    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    move-result-object v0

    .line 96
    return-object v0
.end method

.method public u()Landroidx/compose/foundation/layout/t$e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/g5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 3
    return-object v0
.end method

.method public final v()Landroidx/compose/foundation/layout/t$e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/g5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 3
    return-object v0
.end method

.method public final w()Landroidx/compose/foundation/layout/t$n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/g5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 3
    return-object v0
.end method

.method public final y()Landroidx/compose/foundation/layout/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/g5;->e:Landroidx/compose/foundation/layout/a2;

    .line 3
    return-object v0
.end method

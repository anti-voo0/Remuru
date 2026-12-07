.class public final Landroidx/compose/ui/text/p0;
.super Ljava/lang/Object;
.source "MultiParagraph.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/ParagraphInfo\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1227:1\n65#2:1228\n69#2:1231\n60#3:1229\n70#3:1232\n53#3,3:1234\n53#3,3:1238\n53#3,3:1242\n53#3,3:1246\n23#4:1230\n30#5:1233\n30#5:1237\n30#5:1241\n30#5:1245\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/ParagraphInfo\n*L\n1183#1:1228\n1183#1:1231\n1183#1:1229\n1183#1:1232\n1183#1:1234,3\n1191#1:1238,3\n1199#1:1242,3\n1209#1:1246,3\n1183#1:1230\n1183#1:1233\n1191#1:1237\n1199#1:1241\n1209#1:1245\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000f\n\u0002\u0010\u000e\n\u0002\u0008\u0018\u0008\u0081\u0008\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0011\u0010\u000e\u001a\u00020\u0004*\u00020\u0004\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\u0004*\u00020\u0004\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u00020\u0004*\u00020\u0004\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ\u0011\u0010\u0012\u001a\u00020\u0004*\u00020\u0004\u00a2\u0006\u0004\u0008\u0012\u0010\u000fJ\u0011\u0010\u0013\u001a\u00020\t*\u00020\t\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u00020\t*\u00020\t\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J\u0011\u0010\u0017\u001a\u00020\u0016*\u00020\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u00020\u0019*\u00020\u0019\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u00020\u0019*\u00020\u0019\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ\u0011\u0010\u001e\u001a\u00020\u001d*\u00020\u001d\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001b\u0010#\u001a\u00020 *\u00020 2\u0008\u0008\u0002\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008#\u0010$J\u0010\u0010%\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008%\u0010&J\u0010\u0010\'\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\'\u0010(J\u0010\u0010)\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010(J\u0010\u0010*\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008*\u0010(J\u0010\u0010+\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008+\u0010(J\u0010\u0010,\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008,\u0010-J\u0010\u0010.\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008.\u0010-JV\u0010/\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00042\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\tH\u00c6\u0001\u00a2\u0006\u0004\u0008/\u00100J\u0010\u00102\u001a\u000201H\u00d6\u0001\u00a2\u0006\u0004\u00082\u00103J\u0010\u00104\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u00084\u0010(J\u001a\u00106\u001a\u00020!2\u0008\u00105\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u00086\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u00108\u001a\u0004\u00089\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010:\u001a\u0004\u0008;\u0010(R\u0017\u0010\u0006\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010:\u001a\u0004\u0008<\u0010(R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010:\u001a\u0004\u0008=\u0010(\"\u0004\u0008>\u0010?R\"\u0010\u0008\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010:\u001a\u0004\u0008@\u0010(\"\u0004\u0008A\u0010?R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008,\u0010\u0011\u001a\u0004\u0008B\u0010-\"\u0004\u0008C\u0010DR\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010\u0011\u001a\u0004\u0008E\u0010-\"\u0004\u0008F\u0010DR\u0011\u0010H\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010(\u00a8\u0006I"
    }
    d2 = {
        "Landroidx/compose/ui/text/p0;",
        "",
        "Landroidx/compose/ui/text/o0;",
        "paragraph",
        "",
        "startIndex",
        "endIndex",
        "startLineIndex",
        "endLineIndex",
        "",
        "top",
        "bottom",
        "<init>",
        "(Landroidx/compose/ui/text/o0;IIIIFF)V",
        "E",
        "(I)I",
        "z",
        "F",
        "A",
        "B",
        "(F)F",
        "G",
        "Lo0/g;",
        "D",
        "(J)J",
        "Lo0/j;",
        "w",
        "(Lo0/j;)Lo0/j;",
        "C",
        "Landroidx/compose/ui/graphics/d4;",
        "v",
        "(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;",
        "Landroidx/compose/ui/text/t4;",
        "",
        "treatZeroAsNull",
        "x",
        "(JZ)J",
        "a",
        "()Landroidx/compose/ui/text/o0;",
        "b",
        "()I",
        "c",
        "d",
        "e",
        "f",
        "()F",
        "g",
        "h",
        "(Landroidx/compose/ui/text/o0;IIIIFF)Landroidx/compose/ui/text/p0;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/compose/ui/text/o0;",
        "n",
        "I",
        "o",
        "k",
        "p",
        "t",
        "(I)V",
        "l",
        "s",
        "q",
        "u",
        "(F)V",
        "j",
        "r",
        "m",
        "length",
        "ui-text"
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
        "SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/ParagraphInfo\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1227:1\n65#2:1228\n69#2:1231\n60#3:1229\n70#3:1232\n53#3,3:1234\n53#3,3:1238\n53#3,3:1242\n53#3,3:1246\n23#4:1230\n30#5:1233\n30#5:1237\n30#5:1241\n30#5:1245\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/ParagraphInfo\n*L\n1183#1:1228\n1183#1:1231\n1183#1:1229\n1183#1:1232\n1183#1:1234,3\n1191#1:1238,3\n1199#1:1242,3\n1209#1:1246,3\n1183#1:1230\n1183#1:1233\n1191#1:1237\n1199#1:1241\n1209#1:1245\n*E\n"
    }
.end annotation


# static fields
.field public static final h:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/text/o0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private final c:I

.field private d:I

.field private e:I

.field private f:F

.field private g:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/o0;IIIIFF)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/ui/text/p0;->a:Landroidx/compose/ui/text/o0;

    .line 3
    iput p2, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 4
    iput p3, p0, Landroidx/compose/ui/text/p0;->c:I

    .line 5
    iput p4, p0, Landroidx/compose/ui/text/p0;->d:I

    .line 6
    iput p5, p0, Landroidx/compose/ui/text/p0;->e:I

    .line 7
    iput p6, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 8
    iput p7, p0, Landroidx/compose/ui/text/p0;->g:F

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/o0;IIIIFFILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p9, p8, 0x8

    const/4 v0, -0x1

    if-eqz p9, :cond_0

    move p4, v0

    :cond_0
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_1

    move p5, v0

    :cond_1
    and-int/lit8 p9, p8, 0x20

    const/high16 v0, -0x40800000    # -1.0f

    if-eqz p9, :cond_2

    move p6, v0

    :cond_2
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_3

    move p8, v0

    :goto_0
    move p7, p6

    move p6, p5

    move p5, p4

    move p4, p3

    move p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_3
    move p8, p7

    goto :goto_0

    .line 9
    :goto_1
    invoke-direct/range {p1 .. p8}, Landroidx/compose/ui/text/p0;-><init>(Landroidx/compose/ui/text/o0;IIIIFF)V

    return-void
.end method

.method public static i(Landroidx/compose/ui/text/p0;Landroidx/compose/ui/text/o0;IIIIFFILjava/lang/Object;)Landroidx/compose/ui/text/p0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 3
    if-eqz p9, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/ui/text/p0;->a:Landroidx/compose/ui/text/o0;

    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 9
    if-eqz p9, :cond_1

    .line 11
    iget p2, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 15
    if-eqz p9, :cond_2

    .line 17
    iget p3, p0, Landroidx/compose/ui/text/p0;->c:I

    .line 19
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 21
    if-eqz p9, :cond_3

    .line 23
    iget p4, p0, Landroidx/compose/ui/text/p0;->d:I

    .line 25
    :cond_3
    and-int/lit8 p9, p8, 0x10

    .line 27
    if-eqz p9, :cond_4

    .line 29
    iget p5, p0, Landroidx/compose/ui/text/p0;->e:I

    .line 31
    :cond_4
    and-int/lit8 p9, p8, 0x20

    .line 33
    if-eqz p9, :cond_5

    .line 35
    iget p6, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 37
    :cond_5
    and-int/lit8 p8, p8, 0x40

    .line 39
    if-eqz p8, :cond_6

    .line 41
    iget p7, p0, Landroidx/compose/ui/text/p0;->g:F

    .line 43
    :cond_6
    move p9, p7

    .line 44
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    move p8, p6

    .line 48
    move p6, p4

    .line 49
    move p4, p2

    .line 50
    new-instance p2, Landroidx/compose/ui/text/p0;

    .line 52
    move p7, p5

    .line 53
    move p5, p3

    .line 54
    move-object p3, p1

    .line 55
    invoke-direct/range {p2 .. p9}, Landroidx/compose/ui/text/p0;-><init>(Landroidx/compose/ui/text/o0;IIIIFF)V

    .line 58
    return-object p2
.end method

.method public static synthetic y(Landroidx/compose/ui/text/p0;JZILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    const/4 p5, 0x1

    .line 2
    and-int/2addr p4, p5

    .line 3
    if-eqz p4, :cond_0

    .line 5
    move p3, p5

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/text/p0;->x(JZ)J

    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method


# virtual methods
.method public final A(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->d:I

    .line 3
    add-int/2addr p1, v0

    .line 4
    return p1
.end method

.method public final B(F)F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 3
    add-float/2addr p1, v0

    .line 4
    return p1
.end method

.method public final C(Lo0/j;)Lo0/j;
    .locals 7
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 3
    neg-float v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 8
    move-result v1

    .line 9
    int-to-long v1, v1

    .line 10
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 13
    move-result v0

    .line 14
    int-to-long v3, v0

    .line 15
    const/16 v0, 0x20

    .line 17
    shl-long v0, v1, v0

    .line 19
    const-wide v5, 0xffffffffL

    .line 24
    and-long v2, v3, v5

    .line 26
    or-long/2addr v0, v2

    .line 27
    invoke-virtual {p1, v0, v1}, Lo0/j;->T(J)Lo0/j;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public final D(J)J
    .locals 6

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v1, p1, v0

    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v1

    .line 10
    const-wide v2, 0xffffffffL

    .line 15
    and-long/2addr p1, v2

    .line 16
    long-to-int p1, p1

    .line 17
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    move-result p1

    .line 21
    iget p2, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 23
    sub-float/2addr p1, p2

    .line 24
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 27
    move-result p2

    .line 28
    int-to-long v4, p2

    .line 29
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 32
    move-result p1

    .line 33
    int-to-long p1, p1

    .line 34
    shl-long v0, v4, v0

    .line 36
    and-long/2addr p1, v2

    .line 37
    or-long/2addr p1, v0

    .line 38
    return-wide p1
.end method

.method public final E(I)I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/text/p0;->c:I

    .line 5
    invoke-static {p1, v0, v1}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 8
    move-result p1

    .line 9
    iget v0, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 11
    sub-int/2addr p1, v0

    .line 12
    return p1
.end method

.method public final F(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->d:I

    .line 3
    sub-int/2addr p1, v0

    .line 4
    return p1
.end method

.method public final G(F)F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 3
    sub-float/2addr p1, v0

    .line 4
    return p1
.end method

.method public final a()Landroidx/compose/ui/text/o0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/p0;->a:Landroidx/compose/ui/text/o0;

    .line 3
    return-object v0
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 3
    return v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->c:I

    .line 3
    return v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->d:I

    .line 3
    return v0
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->e:I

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
    instance-of v1, p1, Landroidx/compose/ui/text/p0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/ui/text/p0;

    .line 13
    iget-object v1, p0, Landroidx/compose/ui/text/p0;->a:Landroidx/compose/ui/text/o0;

    .line 15
    iget-object v3, p1, Landroidx/compose/ui/text/p0;->a:Landroidx/compose/ui/text/o0;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget v1, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 26
    iget v3, p1, Landroidx/compose/ui/text/p0;->b:I

    .line 28
    if-eq v1, v3, :cond_3

    .line 30
    return v2

    .line 31
    :cond_3
    iget v1, p0, Landroidx/compose/ui/text/p0;->c:I

    .line 33
    iget v3, p1, Landroidx/compose/ui/text/p0;->c:I

    .line 35
    if-eq v1, v3, :cond_4

    .line 37
    return v2

    .line 38
    :cond_4
    iget v1, p0, Landroidx/compose/ui/text/p0;->d:I

    .line 40
    iget v3, p1, Landroidx/compose/ui/text/p0;->d:I

    .line 42
    if-eq v1, v3, :cond_5

    .line 44
    return v2

    .line 45
    :cond_5
    iget v1, p0, Landroidx/compose/ui/text/p0;->e:I

    .line 47
    iget v3, p1, Landroidx/compose/ui/text/p0;->e:I

    .line 49
    if-eq v1, v3, :cond_6

    .line 51
    return v2

    .line 52
    :cond_6
    iget v1, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 54
    iget v3, p1, Landroidx/compose/ui/text/p0;->f:F

    .line 56
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_7

    .line 62
    return v2

    .line 63
    :cond_7
    iget v1, p0, Landroidx/compose/ui/text/p0;->g:F

    .line 65
    iget p1, p1, Landroidx/compose/ui/text/p0;->g:F

    .line 67
    invoke-static {v1, p1}, Ljava/lang/Float;->compare(FF)I

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_8

    .line 73
    return v2

    .line 74
    :cond_8
    return v0
.end method

.method public final f()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 3
    return v0
.end method

.method public final g()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->g:F

    .line 3
    return v0
.end method

.method public final h(Landroidx/compose/ui/text/o0;IIIIFF)Landroidx/compose/ui/text/p0;
    .locals 8
    .param p1    # Landroidx/compose/ui/text/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/p0;

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move v5, p5

    .line 8
    move v6, p6

    .line 9
    move v7, p7

    .line 10
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/text/p0;-><init>(Landroidx/compose/ui/text/o0;IIIIFF)V

    .line 13
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/p0;->a:Landroidx/compose/ui/text/o0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 15
    move-result v0

    .line 16
    iget v2, p0, Landroidx/compose/ui/text/p0;->c:I

    .line 18
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 21
    move-result v0

    .line 22
    iget v2, p0, Landroidx/compose/ui/text/p0;->d:I

    .line 24
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 27
    move-result v0

    .line 28
    iget v2, p0, Landroidx/compose/ui/text/p0;->e:I

    .line 30
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 33
    move-result v0

    .line 34
    iget v2, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 36
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 39
    move-result v0

    .line 40
    iget v1, p0, Landroidx/compose/ui/text/p0;->g:F

    .line 42
    invoke-static {v1}, Ljava/lang/Float;->hashCode(F)I

    .line 45
    move-result v1

    .line 46
    add-int/2addr v1, v0

    .line 47
    return v1
.end method

.method public final j()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->g:F

    .line 3
    return v0
.end method

.method public final k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->c:I

    .line 3
    return v0
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->e:I

    .line 3
    return v0
.end method

.method public final m()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->c:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public final n()Landroidx/compose/ui/text/o0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/p0;->a:Landroidx/compose/ui/text/o0;

    .line 3
    return-object v0
.end method

.method public final o()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 3
    return v0
.end method

.method public final p()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->d:I

    .line 3
    return v0
.end method

.method public final q()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 3
    return v0
.end method

.method public final r(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/text/p0;->g:F

    .line 3
    return-void
.end method

.method public final s(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/text/p0;->e:I

    .line 3
    return-void
.end method

.method public final t(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/text/p0;->d:I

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
    const-string v1, "ParagraphInfo(paragraph="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/ui/text/p0;->a:Landroidx/compose/ui/text/o0;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", startIndex="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", endIndex="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget v1, p0, Landroidx/compose/ui/text/p0;->c:I

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", startLineIndex="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget v1, p0, Landroidx/compose/ui/text/p0;->d:I

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", endLineIndex="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget v1, p0, Landroidx/compose/ui/text/p0;->e:I

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    const-string v1, ", top="

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    iget v1, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 63
    const-string v1, ", bottom="

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    iget v1, p0, Landroidx/compose/ui/text/p0;->g:F

    .line 70
    const/16 v2, 0x29

    .line 72
    invoke-static {v0, v1, v2}, Landroidx/compose/animation/e;->a(Ljava/lang/StringBuilder;FC)Ljava/lang/String;

    .line 75
    move-result-object v0

    .line 76
    return-object v0
.end method

.method public final u(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 3
    return-void
.end method

.method public final v(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 7
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 7
    move-result v1

    .line 8
    int-to-long v1, v1

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 12
    move-result v0

    .line 13
    int-to-long v3, v0

    .line 14
    const/16 v0, 0x20

    .line 16
    shl-long v0, v1, v0

    .line 18
    const-wide v5, 0xffffffffL

    .line 23
    and-long v2, v3, v5

    .line 25
    or-long/2addr v0, v2

    .line 26
    invoke-interface {p1, v0, v1}, Landroidx/compose/ui/graphics/d4;->m(J)V

    .line 29
    return-object p1
.end method

.method public final w(Lo0/j;)Lo0/j;
    .locals 7
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->f:F

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 7
    move-result v1

    .line 8
    int-to-long v1, v1

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 12
    move-result v0

    .line 13
    int-to-long v3, v0

    .line 14
    const/16 v0, 0x20

    .line 16
    shl-long v0, v1, v0

    .line 18
    const-wide v5, 0xffffffffL

    .line 23
    and-long v2, v3, v5

    .line 25
    or-long/2addr v0, v2

    .line 26
    invoke-virtual {p1, v0, v1}, Lo0/j;->T(J)Lo0/j;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final x(JZ)J
    .locals 3

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    sget-object p3, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 5
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 11
    move-result-wide v0

    .line 12
    invoke-static {p1, p2, v0, v1}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 24
    move-result-wide p1

    .line 25
    return-wide p1

    .line 26
    :cond_0
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 29
    move-result p3

    .line 30
    iget v0, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 32
    add-int/2addr p3, v0

    .line 33
    const-wide v1, 0xffffffffL

    .line 38
    and-long/2addr p1, v1

    .line 39
    long-to-int p1, p1

    .line 40
    add-int/2addr p1, v0

    .line 41
    invoke-static {p3, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 44
    move-result-wide p1

    .line 45
    return-wide p1
.end method

.method public final z(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/p0;->b:I

    .line 3
    add-int/2addr p1, v0

    .line 4
    return p1
.end method

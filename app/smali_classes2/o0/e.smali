.class public final Lo0/e;
.super Ljava/lang/Object;
.source "MutableRect.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMutableRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,232:1\n37#1,5:233\n37#1,5:247\n37#1,5:252\n37#1:261\n41#1:270\n37#1,5:275\n41#1:284\n37#1:293\n33#2:238\n53#3,3:239\n60#3:243\n70#3:246\n53#3,3:258\n53#3,3:263\n53#3,3:267\n53#3,3:272\n53#3,3:281\n53#3,3:286\n53#3,3:290\n53#3,3:295\n53#3,3:299\n60#3:303\n70#3:306\n65#4:242\n69#4:245\n65#4:302\n69#4:305\n23#5:244\n23#5:304\n23#5:307\n30#6:257\n30#6:262\n30#6:266\n30#6:271\n30#6:280\n30#6:285\n30#6:289\n30#6:294\n30#6:298\n*S KotlinDebug\n*F\n+ 1 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n*L\n45#1:233,5\n121#1:247,5\n125#1:252,5\n133#1:261\n141#1:270\n150#1:275,5\n154#1:284\n163#1:293\n45#1:238\n45#1:239,3\n69#1:243\n69#1:246\n129#1:258,3\n133#1:263,3\n137#1:267,3\n141#1:272,3\n150#1:281,3\n154#1:286,3\n158#1:290,3\n163#1:295,3\n169#1:299,3\n179#1:303\n180#1:306\n69#1:242\n69#1:245\n179#1:302\n180#1:305\n69#1:244\n179#1:304\n180#1:307\n129#1:257\n133#1:262\n137#1:266\n141#1:271\n150#1:280\n154#1:285\n158#1:289\n163#1:294\n169#1:298\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008 \u0008\u0007\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J-\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0008J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tH\u0086\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ-\u0010 \u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008 \u0010\u0008J\u000f\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010$\u001a\u0004\u0008%\u0010&\"\u0004\u0008\'\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010$\u001a\u0004\u0008(\u0010&\"\u0004\u0008$\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008)\u0010$\u001a\u0004\u0008*\u0010&\"\u0004\u0008+\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008,\u0010$\u001a\u0004\u0008)\u0010&\"\u0004\u0008-\u0010\u0014R\u0012\u0010/\u001a\u00020\u00028\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010&R\u0012\u00101\u001a\u00020\u00028\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\u00080\u0010&R\u0011\u00105\u001a\u0002028F\u00a2\u0006\u0006\u001a\u0004\u00083\u00104R\u0011\u00108\u001a\u00020\u00198F\u00a2\u0006\u0006\u001a\u0004\u00086\u00107R\u0011\u0010:\u001a\u00020\u00198F\u00a2\u0006\u0006\u001a\u0004\u00089\u00107R\u0011\u0010<\u001a\u00020\u00198F\u00a2\u0006\u0006\u001a\u0004\u0008;\u00107R\u0011\u0010>\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010&R\u0011\u0010@\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008?\u0010&R\u0011\u0010B\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008A\u00104R\u0011\u0010D\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008C\u00104R\u0011\u0010F\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008E\u00104R\u0011\u0010H\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008G\u00104R\u0011\u0010J\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008I\u00104R\u0011\u0010L\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008K\u00104R\u0011\u0010N\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008M\u00104R\u0011\u0010O\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008,\u00104R\u0011\u0010Q\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008P\u00104\u00a8\u0006R"
    }
    d2 = {
        "Lo0/e;",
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
        "",
        "H",
        "(J)V",
        "translateX",
        "translateY",
        "G",
        "(FF)V",
        "delta",
        "u",
        "(F)V",
        "b",
        "v",
        "Lo0/j;",
        "other",
        "",
        "A",
        "(Lo0/j;)Z",
        "z",
        "(Lo0/e;)Z",
        "a",
        "(J)Z",
        "B",
        "",
        "toString",
        "()Ljava/lang/String;",
        "F",
        "k",
        "()F",
        "D",
        "p",
        "c",
        "n",
        "E",
        "d",
        "C",
        "t",
        "width",
        "j",
        "height",
        "Lo0/n;",
        "o",
        "()J",
        "size",
        "y",
        "()Z",
        "isInfinite",
        "x",
        "isFinite",
        "w",
        "isEmpty",
        "m",
        "minDimension",
        "l",
        "maxDimension",
        "r",
        "topLeft",
        "q",
        "topCenter",
        "s",
        "topRight",
        "h",
        "centerLeft",
        "g",
        "center",
        "i",
        "centerRight",
        "e",
        "bottomLeft",
        "bottomCenter",
        "f",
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
        "SMAP\nMutableRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,232:1\n37#1,5:233\n37#1,5:247\n37#1,5:252\n37#1:261\n41#1:270\n37#1,5:275\n41#1:284\n37#1:293\n33#2:238\n53#3,3:239\n60#3:243\n70#3:246\n53#3,3:258\n53#3,3:263\n53#3,3:267\n53#3,3:272\n53#3,3:281\n53#3,3:286\n53#3,3:290\n53#3,3:295\n53#3,3:299\n60#3:303\n70#3:306\n65#4:242\n69#4:245\n65#4:302\n69#4:305\n23#5:244\n23#5:304\n23#5:307\n30#6:257\n30#6:262\n30#6:266\n30#6:271\n30#6:280\n30#6:285\n30#6:289\n30#6:294\n30#6:298\n*S KotlinDebug\n*F\n+ 1 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n*L\n45#1:233,5\n121#1:247,5\n125#1:252,5\n133#1:261\n141#1:270\n150#1:275,5\n154#1:284\n163#1:293\n45#1:238\n45#1:239,3\n69#1:243\n69#1:246\n129#1:258,3\n133#1:263,3\n137#1:267,3\n141#1:272,3\n150#1:281,3\n154#1:286,3\n158#1:290,3\n163#1:295,3\n169#1:299,3\n179#1:303\n180#1:306\n69#1:242\n69#1:245\n179#1:302\n180#1:305\n69#1:244\n179#1:304\n180#1:307\n129#1:257\n133#1:262\n137#1:266\n141#1:271\n150#1:280\n154#1:285\n158#1:289\n163#1:294\n169#1:298\n*E\n"
    }
.end annotation


# static fields
.field public static final e:I = 0x8


# instance fields
.field private a:F

.field private b:F

.field private c:F

.field private d:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(FFFF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lo0/e;->a:F

    .line 6
    iput p2, p0, Lo0/e;->b:F

    .line 8
    iput p3, p0, Lo0/e;->c:F

    .line 10
    iput p4, p0, Lo0/e;->d:F

    .line 12
    return-void
.end method


# virtual methods
.method public final A(Lo0/j;)Z
    .locals 5
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 6
    move-result v1

    .line 7
    cmpg-float v0, v0, v1

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-gez v0, :cond_0

    .line 13
    move v0, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 19
    move-result v3

    .line 20
    iget v4, p0, Lo0/e;->c:F

    .line 22
    cmpg-float v3, v3, v4

    .line 24
    if-gez v3, :cond_1

    .line 26
    move v3, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v3, v1

    .line 29
    :goto_1
    and-int/2addr v0, v3

    .line 30
    iget v3, p0, Lo0/e;->b:F

    .line 32
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 35
    move-result v4

    .line 36
    cmpg-float v3, v3, v4

    .line 38
    if-gez v3, :cond_2

    .line 40
    move v3, v2

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    move v3, v1

    .line 43
    :goto_2
    and-int/2addr v0, v3

    .line 44
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 47
    move-result p1

    .line 48
    iget v3, p0, Lo0/e;->d:F

    .line 50
    cmpg-float p1, p1, v3

    .line 52
    if-gez p1, :cond_3

    .line 54
    move v1, v2

    .line 55
    :cond_3
    and-int p1, v0, v1

    .line 57
    return p1
.end method

.method public final B(FFFF)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lo0/e;->a:F

    .line 3
    iput p2, p0, Lo0/e;->b:F

    .line 5
    iput p3, p0, Lo0/e;->c:F

    .line 7
    iput p4, p0, Lo0/e;->d:F

    .line 9
    return-void
.end method

.method public final C(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lo0/e;->d:F

    .line 3
    return-void
.end method

.method public final D(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lo0/e;->a:F

    .line 3
    return-void
.end method

.method public final E(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lo0/e;->c:F

    .line 3
    return-void
.end method

.method public final F(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lo0/e;->b:F

    .line 3
    return-void
.end method

.method public final G(FF)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    add-float/2addr v0, p1

    .line 4
    iput v0, p0, Lo0/e;->a:F

    .line 6
    iget v0, p0, Lo0/e;->b:F

    .line 8
    add-float/2addr v0, p2

    .line 9
    iput v0, p0, Lo0/e;->b:F

    .line 11
    iget v0, p0, Lo0/e;->c:F

    .line 13
    add-float/2addr v0, p1

    .line 14
    iput v0, p0, Lo0/e;->c:F

    .line 16
    iget p1, p0, Lo0/e;->d:F

    .line 18
    add-float/2addr p1, p2

    .line 19
    iput p1, p0, Lo0/e;->d:F

    .line 21
    return-void
.end method

.method public final H(J)V
    .locals 3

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
    invoke-virtual {p0, v0, p1}, Lo0/e;->G(FF)V

    .line 24
    return-void
.end method

.method public final a(J)Z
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
    iget p2, p0, Lo0/e;->a:F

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
    iget v3, p0, Lo0/e;->c:F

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
    iget v0, p0, Lo0/e;->b:F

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
    iget v0, p0, Lo0/e;->d:F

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

.method public final b(F)V
    .locals 0

    .prologue
    .line 1
    neg-float p1, p1

    .line 2
    invoke-virtual {p0, p1}, Lo0/e;->u(F)V

    .line 5
    return-void
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->d:F

    .line 3
    return v0
.end method

.method public final d()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    iget v1, p0, Lo0/e;->c:F

    .line 5
    const/high16 v2, 0x40000000    # 2.0f

    .line 7
    invoke-static {v1, v0, v2, v0}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lo0/e;->d:F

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

.method public final e()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    iget v1, p0, Lo0/e;->d:F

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

.method public final f()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->c:F

    .line 3
    iget v1, p0, Lo0/e;->d:F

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

.method public final g()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    iget v1, p0, Lo0/e;->c:F

    .line 5
    const/high16 v2, 0x40000000    # 2.0f

    .line 7
    invoke-static {v1, v0, v2, v0}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lo0/e;->b:F

    .line 13
    iget v3, p0, Lo0/e;->d:F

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

.method public final h()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    iget v1, p0, Lo0/e;->b:F

    .line 5
    iget v2, p0, Lo0/e;->d:F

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

.method public final i()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->c:F

    .line 3
    iget v1, p0, Lo0/e;->b:F

    .line 5
    iget v2, p0, Lo0/e;->d:F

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

.method public final j()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->d:F

    .line 3
    iget v1, p0, Lo0/e;->b:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    return v0
.end method

.method public final k()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    return v0
.end method

.method public final l()F
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->c:F

    .line 3
    iget v1, p0, Lo0/e;->a:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 9
    move-result v0

    .line 10
    iget v1, p0, Lo0/e;->d:F

    .line 12
    iget v2, p0, Lo0/e;->b:F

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

.method public final m()F
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->c:F

    .line 3
    iget v1, p0, Lo0/e;->a:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 9
    move-result v0

    .line 10
    iget v1, p0, Lo0/e;->d:F

    .line 12
    iget v2, p0, Lo0/e;->b:F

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

.method public final n()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->c:F

    .line 3
    return v0
.end method

.method public final o()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->c:F

    .line 3
    iget v1, p0, Lo0/e;->a:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    iget v1, p0, Lo0/e;->d:F

    .line 8
    iget v2, p0, Lo0/e;->b:F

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

.method public final p()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->b:F

    .line 3
    return v0
.end method

.method public final q()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    iget v1, p0, Lo0/e;->c:F

    .line 5
    const/high16 v2, 0x40000000    # 2.0f

    .line 7
    invoke-static {v1, v0, v2, v0}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lo0/e;->b:F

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

.method public final r()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    iget v1, p0, Lo0/e;->b:F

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

.method public final s()J
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->c:F

    .line 3
    iget v1, p0, Lo0/e;->b:F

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

.method public final t()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->c:F

    .line 3
    iget v1, p0, Lo0/e;->a:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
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
    const-string v1, "MutableRect("

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Lo0/e;->a:F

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
    iget v3, p0, Lo0/e;->b:F

    .line 25
    invoke-static {v3, v2}, Lo0/c;->a(FI)Ljava/lang/String;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    iget v3, p0, Lo0/e;->c:F

    .line 37
    invoke-static {v3, v2}, Lo0/c;->a(FI)Ljava/lang/String;

    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    iget v1, p0, Lo0/e;->d:F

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

.method public final u(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    sub-float/2addr v0, p1

    .line 4
    iput v0, p0, Lo0/e;->a:F

    .line 6
    iget v0, p0, Lo0/e;->b:F

    .line 8
    sub-float/2addr v0, p1

    .line 9
    iput v0, p0, Lo0/e;->b:F

    .line 11
    iget v0, p0, Lo0/e;->c:F

    .line 13
    add-float/2addr v0, p1

    .line 14
    iput v0, p0, Lo0/e;->c:F

    .line 16
    iget v0, p0, Lo0/e;->d:F

    .line 18
    add-float/2addr v0, p1

    .line 19
    iput v0, p0, Lo0/e;->d:F

    .line 21
    return-void
.end method

.method public final v(FFFF)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    invoke-static {p1, v0}, Ljava/lang/Math;->max(FF)F

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lo0/e;->a:F

    .line 9
    iget p1, p0, Lo0/e;->b:F

    .line 11
    invoke-static {p2, p1}, Ljava/lang/Math;->max(FF)F

    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lo0/e;->b:F

    .line 17
    iget p1, p0, Lo0/e;->c:F

    .line 19
    invoke-static {p3, p1}, Ljava/lang/Math;->min(FF)F

    .line 22
    move-result p1

    .line 23
    iput p1, p0, Lo0/e;->c:F

    .line 25
    iget p1, p0, Lo0/e;->d:F

    .line 27
    invoke-static {p4, p1}, Ljava/lang/Math;->min(FF)F

    .line 30
    move-result p1

    .line 31
    iput p1, p0, Lo0/e;->d:F

    .line 33
    return-void
.end method

.method public final w()Z
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

    .line 3
    iget v1, p0, Lo0/e;->c:F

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
    iget v3, p0, Lo0/e;->b:F

    .line 16
    iget v4, p0, Lo0/e;->d:F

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

.method public final x()Z
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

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
    iget v5, p0, Lo0/e;->b:F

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
    iget v5, p0, Lo0/e;->c:F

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
    iget v5, p0, Lo0/e;->d:F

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

.method public final y()Z
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->a:F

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
    iget v4, p0, Lo0/e;->b:F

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
    iget v4, p0, Lo0/e;->c:F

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
    iget v4, p0, Lo0/e;->d:F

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

.method public final z(Lo0/e;)Z
    .locals 3
    .param p1    # Lo0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lo0/e;->c:F

    .line 3
    iget v1, p1, Lo0/e;->a:F

    .line 5
    cmpg-float v0, v0, v1

    .line 7
    const/4 v1, 0x0

    .line 8
    if-lez v0, :cond_2

    .line 10
    iget v0, p1, Lo0/e;->c:F

    .line 12
    iget v2, p0, Lo0/e;->a:F

    .line 14
    cmpg-float v0, v0, v2

    .line 16
    if-gtz v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget v0, p0, Lo0/e;->d:F

    .line 21
    iget v2, p1, Lo0/e;->b:F

    .line 23
    cmpg-float v0, v0, v2

    .line 25
    if-lez v0, :cond_2

    .line 27
    iget p1, p1, Lo0/e;->d:F

    .line 29
    iget v0, p0, Lo0/e;->b:F

    .line 31
    cmpg-float p1, p1, v0

    .line 33
    if-gtz p1, :cond_1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    :cond_2
    :goto_0
    return v1
.end method

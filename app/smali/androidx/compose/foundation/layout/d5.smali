.class final Landroidx/compose/foundation/layout/d5;
.super Ljava/lang/Object;
.source "ContextualFlowLayout.kt"

# interfaces
.implements Landroidx/compose/foundation/layout/w4;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u001a\u0008\u0082\u0008\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\u0008\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0017\u0010\u0017\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00150\u0014\u00a2\u0006\u0002\u0008\u00160\u0013\u0012;\u0010\u001e\u001a7\u0012\u0013\u0012\u00110\r\u00a2\u0006\u000c\u0008\u0019\u0012\u0008\u0008\u001a\u0012\u0004\u0008\u0008(\u001b\u0012\u0013\u0012\u00110\u001c\u00a2\u0006\u000c\u0008\u0019\u0012\u0008\u0008\u001a\u0012\u0004\u0008\u0008(\u001d\u0012\u0004\u0012\u00020\u00150\u0018\u00a2\u0006\u0002\u0008\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001b\u0010%\u001a\u00020$*\u00020!2\u0006\u0010#\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u0010\u0010\'\u001a\u00020\u0008H\u00c2\u0003\u00a2\u0006\u0004\u0008\'\u0010(J\u0010\u0010)\u001a\u00020\u0008H\u00c2\u0003\u00a2\u0006\u0004\u0008)\u0010(J\u0010\u0010*\u001a\u00020\rH\u00c2\u0003\u00a2\u0006\u0004\u0008*\u0010+J\u0010\u0010,\u001a\u00020\rH\u00c2\u0003\u00a2\u0006\u0004\u0008,\u0010+J\u0010\u0010-\u001a\u00020\rH\u00c2\u0003\u00a2\u0006\u0004\u0008-\u0010+J\u0010\u0010.\u001a\u00020\u0011H\u00c2\u0003\u00a2\u0006\u0004\u0008.\u0010/J!\u00100\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00150\u0014\u00a2\u0006\u0002\u0008\u00160\u0013H\u00c2\u0003\u00a2\u0006\u0004\u00080\u00101JE\u00102\u001a7\u0012\u0013\u0012\u00110\r\u00a2\u0006\u000c\u0008\u0019\u0012\u0008\u0008\u001a\u0012\u0004\u0008\u0008(\u001b\u0012\u0013\u0012\u00110\u001c\u00a2\u0006\u000c\u0008\u0019\u0012\u0008\u0008\u001a\u0012\u0004\u0008\u0008(\u001d\u0012\u0004\u0012\u00020\u00150\u0018\u00a2\u0006\u0002\u0008\u0016H\u00c2\u0003\u00a2\u0006\u0004\u00082\u00103J\u001f\u00104\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020$0\u0018\u00a2\u0006\u0004\u00084\u00105J\u0010\u00106\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u00086\u00107J\u0010\u00108\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u00088\u00109J\u0010\u0010:\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008:\u0010;J\u0010\u0010<\u001a\u00020\nH\u00c6\u0003\u00a2\u0006\u0004\u0008<\u0010=J\u00ce\u0001\u0010>\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00112\u0019\u0008\u0002\u0010\u0017\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00150\u0014\u00a2\u0006\u0002\u0008\u00160\u00132=\u0008\u0002\u0010\u001e\u001a7\u0012\u0013\u0012\u00110\r\u00a2\u0006\u000c\u0008\u0019\u0012\u0008\u0008\u001a\u0012\u0004\u0008\u0008(\u001b\u0012\u0013\u0012\u00110\u001c\u00a2\u0006\u000c\u0008\u0019\u0012\u0008\u0008\u001a\u0012\u0004\u0008\u0008(\u001d\u0012\u0004\u0012\u00020\u00150\u0018\u00a2\u0006\u0002\u0008\u0016H\u00c6\u0001\u00a2\u0006\u0004\u0008>\u0010?J\u0010\u0010A\u001a\u00020@H\u00d6\u0001\u00a2\u0006\u0004\u0008A\u0010BJ\u0010\u0010C\u001a\u00020\rH\u00d6\u0001\u00a2\u0006\u0004\u0008C\u0010+J\u001a\u0010F\u001a\u00020\u00022\u0008\u0010E\u001a\u0004\u0018\u00010DH\u00d6\u0003\u00a2\u0006\u0004\u0008F\u0010GR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u00107R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008K\u0010L\u001a\u0004\u0008M\u00109R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008N\u0010O\u001a\u0004\u0008P\u0010;R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010=R\u0014\u0010\u000c\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008V\u0010RR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008W\u0010%R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010%R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010%R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR%\u0010\u0017\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00150\u0014\u00a2\u0006\u0002\u0008\u00160\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\RI\u0010\u001e\u001a7\u0012\u0013\u0012\u00110\r\u00a2\u0006\u000c\u0008\u0019\u0012\u0008\u0008\u001a\u0012\u0004\u0008\u0008(\u001b\u0012\u0013\u0012\u00110\u001c\u00a2\u0006\u000c\u0008\u0019\u0012\u0008\u0008\u001a\u0012\u0004\u0008\u0008(\u001d\u0012\u0004\u0012\u00020\u00150\u0018\u00a2\u0006\u0002\u0008\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010]\u00a8\u0006^"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/d5;",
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
        "itemCount",
        "maxLines",
        "maxItemsInMainAxis",
        "Landroidx/compose/foundation/layout/t4;",
        "overflow",
        "",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "overflowComposables",
        "Lkotlin/Function2;",
        "Lkotlin/ParameterName;",
        "name",
        "index",
        "Landroidx/compose/foundation/layout/u4;",
        "info",
        "getComposable",
        "<init>",
        "(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/layout/n3;",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "I",
        "(Landroidx/compose/ui/layout/n3;J)Landroidx/compose/ui/layout/g1;",
        "y",
        "()F",
        "A",
        "B",
        "()I",
        "C",
        "D",
        "o",
        "()Landroidx/compose/foundation/layout/t4;",
        "s",
        "()Ljava/util/List;",
        "v",
        "()Lkotlin/jvm/functions/Function4;",
        "G",
        "()Lkotlin/jvm/functions/Function2;",
        "m",
        "()Z",
        "w",
        "()Landroidx/compose/foundation/layout/t$e;",
        "x",
        "()Landroidx/compose/foundation/layout/t$n;",
        "z",
        "()Landroidx/compose/foundation/layout/a2;",
        "E",
        "(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;)Landroidx/compose/foundation/layout/d5;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "Z",
        "i",
        "b",
        "Landroidx/compose/foundation/layout/t$e;",
        "u",
        "c",
        "Landroidx/compose/foundation/layout/t$n;",
        "q",
        "d",
        "F",
        "e",
        "Landroidx/compose/foundation/layout/a2;",
        "l",
        "f",
        "g",
        "h",
        "j",
        "Landroidx/compose/foundation/layout/t4;",
        "k",
        "Ljava/util/List;",
        "Lkotlin/jvm/functions/Function4;",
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

.field private final i:I

.field private final j:Landroidx/compose/foundation/layout/t4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Lkotlin/jvm/functions/Function4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function4<",
            "Ljava/lang/Integer;",
            "Landroidx/compose/foundation/layout/u4;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private constructor <init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/compose/foundation/layout/t$e;",
            "Landroidx/compose/foundation/layout/t$n;",
            "F",
            "Landroidx/compose/foundation/layout/a2;",
            "FIII",
            "Landroidx/compose/foundation/layout/t4;",
            "Ljava/util/List<",
            "+",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/foundation/layout/u4;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/d5;->a:Z

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/layout/d5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/layout/d5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 6
    iput p4, p0, Landroidx/compose/foundation/layout/d5;->d:F

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/layout/d5;->e:Landroidx/compose/foundation/layout/a2;

    .line 8
    iput p6, p0, Landroidx/compose/foundation/layout/d5;->f:F

    .line 9
    iput p7, p0, Landroidx/compose/foundation/layout/d5;->g:I

    .line 10
    iput p8, p0, Landroidx/compose/foundation/layout/d5;->h:I

    .line 11
    iput p9, p0, Landroidx/compose/foundation/layout/d5;->i:I

    .line 12
    iput-object p10, p0, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 13
    iput-object p11, p0, Landroidx/compose/foundation/layout/d5;->k:Ljava/util/List;

    .line 14
    iput-object p12, p0, Landroidx/compose/foundation/layout/d5;->l:Lkotlin/jvm/functions/Function4;

    return-void
.end method

.method public synthetic constructor <init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p12}, Landroidx/compose/foundation/layout/d5;-><init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V

    return-void
.end method

.method private final A()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/d5;->f:F

    .line 3
    return v0
.end method

.method private final B()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/d5;->g:I

    .line 3
    return v0
.end method

.method private final C()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/d5;->h:I

    .line 3
    return v0
.end method

.method private final D()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/d5;->i:I

    .line 3
    return v0
.end method

.method public static F(Landroidx/compose/foundation/layout/d5;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;ILjava/lang/Object;)Landroidx/compose/foundation/layout/d5;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p14, p13, 0x1

    .line 3
    if-eqz p14, :cond_0

    .line 5
    iget-boolean p1, p0, Landroidx/compose/foundation/layout/d5;->a:Z

    .line 7
    :cond_0
    and-int/lit8 p14, p13, 0x2

    .line 9
    if-eqz p14, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/compose/foundation/layout/d5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 13
    :cond_1
    and-int/lit8 p14, p13, 0x4

    .line 15
    if-eqz p14, :cond_2

    .line 17
    iget-object p3, p0, Landroidx/compose/foundation/layout/d5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 19
    :cond_2
    and-int/lit8 p14, p13, 0x8

    .line 21
    if-eqz p14, :cond_3

    .line 23
    iget p4, p0, Landroidx/compose/foundation/layout/d5;->d:F

    .line 25
    :cond_3
    and-int/lit8 p14, p13, 0x10

    .line 27
    if-eqz p14, :cond_4

    .line 29
    iget-object p5, p0, Landroidx/compose/foundation/layout/d5;->e:Landroidx/compose/foundation/layout/a2;

    .line 31
    :cond_4
    and-int/lit8 p14, p13, 0x20

    .line 33
    if-eqz p14, :cond_5

    .line 35
    iget p6, p0, Landroidx/compose/foundation/layout/d5;->f:F

    .line 37
    :cond_5
    and-int/lit8 p14, p13, 0x40

    .line 39
    if-eqz p14, :cond_6

    .line 41
    iget p7, p0, Landroidx/compose/foundation/layout/d5;->g:I

    .line 43
    :cond_6
    and-int/lit16 p14, p13, 0x80

    .line 45
    if-eqz p14, :cond_7

    .line 47
    iget p8, p0, Landroidx/compose/foundation/layout/d5;->h:I

    .line 49
    :cond_7
    and-int/lit16 p14, p13, 0x100

    .line 51
    if-eqz p14, :cond_8

    .line 53
    iget p9, p0, Landroidx/compose/foundation/layout/d5;->i:I

    .line 55
    :cond_8
    and-int/lit16 p14, p13, 0x200

    .line 57
    if-eqz p14, :cond_9

    .line 59
    iget-object p10, p0, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 61
    :cond_9
    and-int/lit16 p14, p13, 0x400

    .line 63
    if-eqz p14, :cond_a

    .line 65
    iget-object p11, p0, Landroidx/compose/foundation/layout/d5;->k:Ljava/util/List;

    .line 67
    :cond_a
    and-int/lit16 p13, p13, 0x800

    .line 69
    if-eqz p13, :cond_b

    .line 71
    iget-object p12, p0, Landroidx/compose/foundation/layout/d5;->l:Lkotlin/jvm/functions/Function4;

    .line 73
    :cond_b
    move-object p14, p12

    .line 74
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    move-object p12, p10

    .line 78
    move p10, p8

    .line 79
    move p8, p6

    .line 80
    move p6, p4

    .line 81
    move-object p4, p2

    .line 82
    new-instance p2, Landroidx/compose/foundation/layout/d5;

    .line 84
    move-object p13, p11

    .line 85
    move p11, p9

    .line 86
    move p9, p7

    .line 87
    move-object p7, p5

    .line 88
    move-object p5, p3

    .line 89
    move p3, p1

    .line 90
    invoke-direct/range {p2 .. p14}, Landroidx/compose/foundation/layout/d5;-><init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V

    .line 93
    return-object p2
.end method

.method private static final H(Landroidx/compose/foundation/layout/d5;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/unit/c;->x()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, p1, v0, v1}, Landroidx/compose/foundation/layout/d5;->I(Landroidx/compose/ui/layout/n3;J)Landroidx/compose/ui/layout/g1;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private final I(Landroidx/compose/ui/layout/n3;J)Landroidx/compose/ui/layout/g1;
    .locals 12

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/d5;->g:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/compose/foundation/layout/d5;->h:I

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/compose/foundation/layout/d5;->i:I

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 19
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/layout/t4;->p()Landroidx/compose/foundation/layout/p4$a;

    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Landroidx/compose/foundation/layout/p4$a;->Visible:Landroidx/compose/foundation/layout/p4$a;

    .line 27
    if-eq v0, v1, :cond_1

    .line 29
    :cond_0
    move-object v0, p1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    new-instance v4, Landroidx/compose/foundation/layout/j1;

    .line 33
    iget v0, p0, Landroidx/compose/foundation/layout/d5;->g:I

    .line 35
    new-instance v1, Landroidx/compose/foundation/layout/a5;

    .line 37
    invoke-direct {v1, p1, p0}, Landroidx/compose/foundation/layout/a5;-><init>(Landroidx/compose/ui/layout/n3;Landroidx/compose/foundation/layout/d5;)V

    .line 40
    invoke-direct {v4, v0, v1}, Landroidx/compose/foundation/layout/j1;-><init>(ILkotlin/jvm/functions/Function2;)V

    .line 43
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 45
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->g:I

    .line 47
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/layout/t4;->q(I)V

    .line 50
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 52
    new-instance v1, Landroidx/compose/foundation/layout/b5;

    .line 54
    invoke-direct {v1, p0, p1}, Landroidx/compose/foundation/layout/b5;-><init>(Landroidx/compose/foundation/layout/d5;Landroidx/compose/ui/layout/n3;)V

    .line 57
    invoke-virtual {v0, p0, p2, p3, v1}, Landroidx/compose/foundation/layout/t4;->u(Landroidx/compose/foundation/layout/w4;JLkotlin/jvm/functions/Function2;)V

    .line 60
    iget v5, p0, Landroidx/compose/foundation/layout/d5;->d:F

    .line 62
    iget v6, p0, Landroidx/compose/foundation/layout/d5;->f:F

    .line 64
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/d5;->a:Z

    .line 66
    if-eqz v0, :cond_2

    .line 68
    sget-object v0, Landroidx/compose/foundation/layout/e7;->Horizontal:Landroidx/compose/foundation/layout/e7;

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    sget-object v0, Landroidx/compose/foundation/layout/e7;->Vertical:Landroidx/compose/foundation/layout/e7;

    .line 73
    :goto_0
    invoke-static {p2, p3, v0}, Landroidx/compose/foundation/layout/w7;->d(JLandroidx/compose/foundation/layout/e7;)J

    .line 76
    move-result-wide v7

    .line 77
    iget v9, p0, Landroidx/compose/foundation/layout/d5;->i:I

    .line 79
    iget v10, p0, Landroidx/compose/foundation/layout/d5;->h:I

    .line 81
    iget-object v11, p0, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 83
    move-object v3, p0

    .line 84
    move-object v2, p1

    .line 85
    invoke-static/range {v2 .. v11}, Landroidx/compose/foundation/layout/o4;->u(Landroidx/compose/ui/layout/h1;Landroidx/compose/foundation/layout/w4;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/t4;)Landroidx/compose/ui/layout/g1;

    .line 88
    move-result-object p1

    .line 89
    return-object p1

    .line 90
    :goto_1
    new-instance v4, Landroidx/compose/foundation/layout/z4;

    .line 92
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 95
    const/4 v5, 0x4

    .line 96
    const/4 v6, 0x0

    .line 97
    const/4 v1, 0x0

    .line 98
    const/4 v2, 0x0

    .line 99
    const/4 v3, 0x0

    .line 100
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 103
    move-result-object p1

    .line 104
    return-object p1
.end method

.method private static final J(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final K(Landroidx/compose/ui/layout/n3;Landroidx/compose/foundation/layout/d5;ILandroidx/compose/foundation/layout/u4;)Ljava/util/List;
    .locals 2

    .prologue
    .line 1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/compose/foundation/layout/x4;

    .line 7
    invoke-direct {v1, p1, p2, p3}, Landroidx/compose/foundation/layout/x4;-><init>(Landroidx/compose/foundation/layout/d5;ILandroidx/compose/foundation/layout/u4;)V

    .line 10
    new-instance p1, Landroidx/compose/runtime/internal/z;

    .line 12
    const p2, -0xba06400

    .line 15
    const/4 p3, 0x1

    .line 16
    invoke-direct {p1, p2, p3, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 19
    invoke-interface {p0, v0, p1}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method private static final L(Landroidx/compose/foundation/layout/d5;ILandroidx/compose/foundation/layout/u4;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x50cb
        key = -0xba06400
        startOffset = 0x50ad
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p4, 0x1

    .line 12
    invoke-interface {p3, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 v0, -0x1

    .line 25
    const-string v1, "androidx.compose.foundation.layout.FlowMeasureLazyPolicy.measure.<anonymous>.<anonymous> (ContextualFlowLayout.kt:486)"

    .line 27
    const v3, -0xba06400

    .line 30
    invoke-static {v3, p4, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget-object p0, p0, Landroidx/compose/foundation/layout/d5;->l:Lkotlin/jvm/functions/Function4;

    .line 35
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    move-result-object p1

    .line 39
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    move-result-object p4

    .line 43
    invoke-interface {p0, p1, p2, p3, p4}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_3

    .line 52
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 59
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    return-object p0
.end method

.method private static final M(Landroidx/compose/foundation/layout/d5;Landroidx/compose/ui/layout/n3;ZI)Landroidx/compose/ui/layout/e1;
    .locals 2

    .prologue
    .line 1
    xor-int/lit8 v0, p2, 0x1

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->k:Ljava/util/List;

    .line 5
    invoke-static {v1, v0}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    iget p0, p0, Landroidx/compose/foundation/layout/d5;->g:I

    .line 23
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p1, p0, v0}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 36
    move-result-object p0

    .line 37
    const/4 p1, 0x0

    .line 38
    invoke-static {p0, p1}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Landroidx/compose/ui/layout/e1;

    .line 44
    return-object p0

    .line 45
    :cond_0
    const/4 p0, 0x0

    .line 46
    return-object p0
.end method

.method public static synthetic a(Landroidx/compose/foundation/layout/d5;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/layout/d5;->H(Landroidx/compose/foundation/layout/d5;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/layout/n3;Landroidx/compose/foundation/layout/d5;ILandroidx/compose/foundation/layout/u4;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/layout/d5;->K(Landroidx/compose/ui/layout/n3;Landroidx/compose/foundation/layout/d5;ILandroidx/compose/foundation/layout/u4;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/layout/d5;Landroidx/compose/ui/layout/n3;ZI)Landroidx/compose/ui/layout/e1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/layout/d5;->M(Landroidx/compose/foundation/layout/d5;Landroidx/compose/ui/layout/n3;ZI)Landroidx/compose/ui/layout/e1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/foundation/layout/d5;ILandroidx/compose/foundation/layout/u4;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/layout/d5;->L(Landroidx/compose/foundation/layout/d5;ILandroidx/compose/foundation/layout/u4;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final o()Landroidx/compose/foundation/layout/t4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 3
    return-object v0
.end method

.method private final s()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->k:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method private final v()Lkotlin/jvm/functions/Function4;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function4<",
            "Ljava/lang/Integer;",
            "Landroidx/compose/foundation/layout/u4;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->l:Lkotlin/jvm/functions/Function4;

    .line 3
    return-object v0
.end method

.method private final y()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/d5;->d:F

    .line 3
    return v0
.end method


# virtual methods
.method public final E(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;)Landroidx/compose/foundation/layout/d5;
    .locals 13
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
    .param p10    # Landroidx/compose/foundation/layout/t4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/compose/foundation/layout/t$e;",
            "Landroidx/compose/foundation/layout/t$n;",
            "F",
            "Landroidx/compose/foundation/layout/a2;",
            "FIII",
            "Landroidx/compose/foundation/layout/t4;",
            "Ljava/util/List<",
            "+",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/foundation/layout/u4;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/foundation/layout/d5;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/d5;

    .line 3
    move v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object/from16 v3, p3

    .line 7
    move/from16 v4, p4

    .line 9
    move-object/from16 v5, p5

    .line 11
    move/from16 v6, p6

    .line 13
    move/from16 v7, p7

    .line 15
    move/from16 v8, p8

    .line 17
    move/from16 v9, p9

    .line 19
    move-object/from16 v10, p10

    .line 21
    move-object/from16 v11, p11

    .line 23
    move-object/from16 v12, p12

    .line 25
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/layout/d5;-><init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIIILandroidx/compose/foundation/layout/t4;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V

    .line 28
    return-object v0
.end method

.method public final G()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/layout/n3;",
            "Landroidx/compose/ui/unit/c;",
            "Landroidx/compose/ui/layout/g1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/y4;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/layout/y4;-><init>(Landroidx/compose/foundation/layout/d5;)V

    .line 6
    return-object v0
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
    instance-of v1, p1, Landroidx/compose/foundation/layout/d5;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/foundation/layout/d5;

    .line 13
    iget-boolean v1, p0, Landroidx/compose/foundation/layout/d5;->a:Z

    .line 15
    iget-boolean v3, p1, Landroidx/compose/foundation/layout/d5;->a:Z

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 22
    iget-object v3, p1, Landroidx/compose/foundation/layout/d5;->b:Landroidx/compose/foundation/layout/t$e;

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
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 33
    iget-object v3, p1, Landroidx/compose/foundation/layout/d5;->c:Landroidx/compose/foundation/layout/t$n;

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
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->d:F

    .line 44
    iget v3, p1, Landroidx/compose/foundation/layout/d5;->d:F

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
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->e:Landroidx/compose/foundation/layout/a2;

    .line 55
    iget-object v3, p1, Landroidx/compose/foundation/layout/d5;->e:Landroidx/compose/foundation/layout/a2;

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
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->f:F

    .line 66
    iget v3, p1, Landroidx/compose/foundation/layout/d5;->f:F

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
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->g:I

    .line 77
    iget v3, p1, Landroidx/compose/foundation/layout/d5;->g:I

    .line 79
    if-eq v1, v3, :cond_8

    .line 81
    return v2

    .line 82
    :cond_8
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->h:I

    .line 84
    iget v3, p1, Landroidx/compose/foundation/layout/d5;->h:I

    .line 86
    if-eq v1, v3, :cond_9

    .line 88
    return v2

    .line 89
    :cond_9
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->i:I

    .line 91
    iget v3, p1, Landroidx/compose/foundation/layout/d5;->i:I

    .line 93
    if-eq v1, v3, :cond_a

    .line 95
    return v2

    .line 96
    :cond_a
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 98
    iget-object v3, p1, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 100
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    move-result v1

    .line 104
    if-nez v1, :cond_b

    .line 106
    return v2

    .line 107
    :cond_b
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->k:Ljava/util/List;

    .line 109
    iget-object v3, p1, Landroidx/compose/foundation/layout/d5;->k:Ljava/util/List;

    .line 111
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_c

    .line 117
    return v2

    .line 118
    :cond_c
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->l:Lkotlin/jvm/functions/Function4;

    .line 120
    iget-object p1, p1, Landroidx/compose/foundation/layout/d5;->l:Lkotlin/jvm/functions/Function4;

    .line 122
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_d

    .line 128
    return v2

    .line 129
    :cond_d
    return v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/d5;->a:Z

    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/foundation/layout/d5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    iget v2, p0, Landroidx/compose/foundation/layout/d5;->d:F

    .line 28
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 31
    move-result v0

    .line 32
    iget-object v2, p0, Landroidx/compose/foundation/layout/d5;->e:Landroidx/compose/foundation/layout/a2;

    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 37
    move-result v2

    .line 38
    add-int/2addr v2, v0

    .line 39
    mul-int/2addr v2, v1

    .line 40
    iget v0, p0, Landroidx/compose/foundation/layout/d5;->f:F

    .line 42
    invoke-static {v0, v2, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 45
    move-result v0

    .line 46
    iget v2, p0, Landroidx/compose/foundation/layout/d5;->g:I

    .line 48
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 51
    move-result v0

    .line 52
    iget v2, p0, Landroidx/compose/foundation/layout/d5;->h:I

    .line 54
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 57
    move-result v0

    .line 58
    iget v2, p0, Landroidx/compose/foundation/layout/d5;->i:I

    .line 60
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 63
    move-result v0

    .line 64
    iget-object v2, p0, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 66
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/t4;->hashCode()I

    .line 69
    move-result v2

    .line 70
    add-int/2addr v2, v0

    .line 71
    mul-int/2addr v2, v1

    .line 72
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->k:Ljava/util/List;

    .line 74
    invoke-static {v0, v2, v1}, Landroidx/compose/foundation/layout/c5;->a(Ljava/util/List;II)I

    .line 77
    move-result v0

    .line 78
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->l:Lkotlin/jvm/functions/Function4;

    .line 80
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 83
    move-result v1

    .line 84
    add-int/2addr v1, v0

    .line 85
    return v1
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/d5;->a:Z

    .line 3
    return v0
.end method

.method public l()Landroidx/compose/foundation/layout/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->e:Landroidx/compose/foundation/layout/a2;

    .line 3
    return-object v0
.end method

.method public final m()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/d5;->a:Z

    .line 3
    return v0
.end method

.method public q()Landroidx/compose/foundation/layout/t$n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "FlowMeasureLazyPolicy(isHorizontal="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-boolean v1, p0, Landroidx/compose/foundation/layout/d5;->a:Z

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", horizontalArrangement="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", verticalArrangement="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", mainAxisSpacing="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->d:F

    .line 40
    const-string v2, ", crossAxisAlignment="

    .line 42
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/j1;->a(FLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 45
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->e:Landroidx/compose/foundation/layout/a2;

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    const-string v1, ", crossAxisArrangementSpacing="

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->f:F

    .line 57
    const-string v2, ", itemCount="

    .line 59
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/j1;->a(FLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 62
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->g:I

    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    const-string v1, ", maxLines="

    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->h:I

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    const-string v1, ", maxItemsInMainAxis="

    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    iget v1, p0, Landroidx/compose/foundation/layout/d5;->i:I

    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 87
    const-string v1, ", overflow="

    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->j:Landroidx/compose/foundation/layout/t4;

    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 97
    const-string v1, ", overflowComposables="

    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->k:Ljava/util/List;

    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    const-string v1, ", getComposable="

    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    iget-object v1, p0, Landroidx/compose/foundation/layout/d5;->l:Lkotlin/jvm/functions/Function4;

    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 117
    const/16 v1, 0x29

    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 122
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    move-result-object v0

    .line 126
    return-object v0
.end method

.method public u()Landroidx/compose/foundation/layout/t$e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 3
    return-object v0
.end method

.method public final w()Landroidx/compose/foundation/layout/t$e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->b:Landroidx/compose/foundation/layout/t$e;

    .line 3
    return-object v0
.end method

.method public final x()Landroidx/compose/foundation/layout/t$n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->c:Landroidx/compose/foundation/layout/t$n;

    .line 3
    return-object v0
.end method

.method public final z()Landroidx/compose/foundation/layout/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d5;->e:Landroidx/compose/foundation/layout/a2;

    .line 3
    return-object v0
.end method

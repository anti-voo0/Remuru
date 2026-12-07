.class public final Landroidx/compose/foundation/layout/e9;
.super Ljava/lang/Object;
.source "Row.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;
.implements Landroidx/compose/foundation/layout/z8;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowMeasurePolicy\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,411:1\n13537#2,3:412\n*S KotlinDebug\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowMeasurePolicy\n*L\n186#1:412,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0000\n\u0002\u0008\u0006\u0008\u0081\u0008\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J1\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003H\u00c2\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005H\u00c2\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\r*\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\r*\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J)\u0010 \u001a\u00020\u001f*\u00020\u00192\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008 \u0010!J/\u0010(\u001a\u00020\'2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008(\u0010)Ji\u00100\u001a\u00020\u001f2\u000e\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0*2\u0006\u0010&\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010%\u001a\u00020#2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0010,\u001a\u0004\u0018\u00010#2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u00080\u00101J7\u00108\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\r2\u0006\u00107\u001a\u000206H\u0016\u00a2\u0006\u0004\u00088\u00109J)\u0010=\u001a\u00020\r*\u00020:2\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020;0\u001a2\u0006\u0010<\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008=\u0010>J)\u0010@\u001a\u00020\r*\u00020:2\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020;0\u001a2\u0006\u0010?\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008@\u0010>J)\u0010A\u001a\u00020\r*\u00020:2\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020;0\u001a2\u0006\u0010<\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008A\u0010>J)\u0010B\u001a\u00020\r*\u00020:2\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020;0\u001a2\u0006\u0010?\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008B\u0010>J$\u0010C\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0004\u0008C\u0010DJ\u0010\u0010F\u001a\u00020EH\u00d6\u0001\u00a2\u0006\u0004\u0008F\u0010GJ\u0010\u0010H\u001a\u00020\rH\u00d6\u0001\u00a2\u0006\u0004\u0008H\u0010IJ\u001a\u0010L\u001a\u0002062\u0008\u0010K\u001a\u0004\u0018\u00010JH\u00d6\u0003\u00a2\u0006\u0004\u0008L\u0010MR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010NR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010O\u00a8\u0006P"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/e9;",
        "Landroidx/compose/ui/layout/f1;",
        "Landroidx/compose/foundation/layout/z8;",
        "Landroidx/compose/foundation/layout/t$e;",
        "horizontalArrangement",
        "Landroidx/compose/ui/e$c;",
        "verticalAlignment",
        "<init>",
        "(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;)V",
        "Landroidx/compose/ui/layout/t2;",
        "placeable",
        "Landroidx/compose/foundation/layout/b9;",
        "parentData",
        "",
        "crossAxisLayoutSize",
        "beforeCrossAxisAlignmentLine",
        "B",
        "(Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/b9;II)I",
        "x",
        "()Landroidx/compose/foundation/layout/t$e;",
        "y",
        "()Landroidx/compose/ui/e$c;",
        "k",
        "(Landroidx/compose/ui/layout/t2;)I",
        "h",
        "Landroidx/compose/ui/layout/h1;",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "a",
        "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;",
        "mainAxisLayoutSize",
        "",
        "childrenMainAxisSize",
        "mainAxisPositions",
        "measureScope",
        "",
        "g",
        "(I[I[ILandroidx/compose/ui/layout/h1;)V",
        "",
        "placeables",
        "crossAxisOffset",
        "currentLineIndex",
        "startIndex",
        "endIndex",
        "j",
        "([Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;I[III[IIII)Landroidx/compose/ui/layout/g1;",
        "mainAxisMin",
        "crossAxisMin",
        "mainAxisMax",
        "crossAxisMax",
        "",
        "isPrioritizing",
        "f",
        "(IIIIZ)J",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/ui/layout/a0;",
        "height",
        "c",
        "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I",
        "width",
        "b",
        "e",
        "d",
        "z",
        "(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;)Landroidx/compose/foundation/layout/e9;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "()I",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/compose/foundation/layout/t$e;",
        "Landroidx/compose/ui/e$c;",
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
        "SMAP\nRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowMeasurePolicy\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,411:1\n13537#2,3:412\n*S KotlinDebug\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowMeasurePolicy\n*L\n186#1:412,3\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I


# instance fields
.field private final a:Landroidx/compose/foundation/layout/t$e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/e$c;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/e9;->b:Landroidx/compose/ui/e$c;

    .line 8
    return-void
.end method

.method public static A(Landroidx/compose/foundation/layout/e9;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;ILjava/lang/Object;)Landroidx/compose/foundation/layout/e9;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 9
    if-eqz p3, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/compose/foundation/layout/e9;->b:Landroidx/compose/ui/e$c;

    .line 13
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    new-instance p0, Landroidx/compose/foundation/layout/e9;

    .line 18
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/layout/e9;-><init>(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;)V

    .line 21
    return-object p0
.end method

.method private final B(Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/b9;II)I
    .locals 6

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2}, Landroidx/compose/foundation/layout/b9;->g()Landroidx/compose/foundation/layout/a2;

    .line 6
    move-result-object p2

    .line 7
    :goto_0
    move-object v0, p2

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 p2, 0x0

    .line 10
    goto :goto_0

    .line 11
    :goto_1
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 16
    move-result v2

    .line 17
    sget-object v3, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 19
    move-object v4, p1

    .line 20
    move v1, p3

    .line 21
    move v5, p4

    .line 22
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/layout/a2;->a(IILandroidx/compose/ui/unit/x;Landroidx/compose/ui/layout/t2;I)I

    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_1
    move-object v4, p1

    .line 28
    move v1, p3

    .line 29
    iget-object p1, p0, Landroidx/compose/foundation/layout/e9;->b:Landroidx/compose/ui/e$c;

    .line 31
    invoke-virtual {v4}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 34
    move-result p2

    .line 35
    invoke-interface {p1, p2, v1}, Landroidx/compose/ui/e$c;->a(II)I

    .line 38
    move-result p1

    .line 39
    return p1
.end method

.method private static final C([Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/e9;II[ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v1, v0, :cond_0

    .line 6
    aget-object v4, p0, v1

    .line 8
    add-int/lit8 v10, v2, 0x1

    .line 10
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 13
    invoke-static {v4}, Landroidx/compose/foundation/layout/y8;->d(Landroidx/compose/ui/layout/t2;)Landroidx/compose/foundation/layout/b9;

    .line 16
    move-result-object v3

    .line 17
    move v11, p2

    .line 18
    move/from16 v12, p3

    .line 20
    invoke-direct {p1, v4, v3, p2, v12}, Landroidx/compose/foundation/layout/e9;->B(Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/b9;II)I

    .line 23
    move-result v6

    .line 24
    aget v5, p4, v2

    .line 26
    const/4 v8, 0x4

    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    move-object/from16 v3, p5

    .line 31
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 36
    move v2, v10

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object p0
.end method

.method public static synthetic w([Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/e9;II[ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/layout/e9;->C([Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/e9;II[ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final x()Landroidx/compose/foundation/layout/t$e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 3
    return-object v0
.end method

.method private final y()Landroidx/compose/ui/e$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/e9;->b:Landroidx/compose/ui/e$c;

    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 15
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
            "Landroidx/compose/ui/layout/e1;",
            ">;J)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 4
    move-result v1

    .line 5
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 8
    move-result v2

    .line 9
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 12
    move-result v3

    .line 13
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 16
    move-result v4

    .line 17
    iget-object v0, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 19
    invoke-interface {v0}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 22
    move-result v0

    .line 23
    move-object/from16 v6, p1

    .line 25
    invoke-interface {v6, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 28
    move-result v5

    .line 29
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 32
    move-result v0

    .line 33
    new-array v8, v0, [Landroidx/compose/ui/layout/t2;

    .line 35
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 38
    move-result v10

    .line 39
    const/4 v11, 0x0

    .line 40
    const/4 v12, 0x0

    .line 41
    const/4 v9, 0x0

    .line 42
    const/16 v13, 0xc00

    .line 44
    const/4 v14, 0x0

    .line 45
    move-object v0, p0

    .line 46
    move-object/from16 v7, p2

    .line 48
    invoke-static/range {v0 .. v14}, Landroidx/compose/foundation/layout/a9;->b(Landroidx/compose/foundation/layout/z8;IIIIILandroidx/compose/ui/layout/h1;Ljava/util/List;[Landroidx/compose/ui/layout/t2;II[IIILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 51
    move-result-object v1

    .line 52
    return-object v1
.end method

.method public b(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 2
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
            "Landroidx/compose/ui/layout/a0;",
            ">;I)I"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/y6;->a:Landroidx/compose/foundation/layout/y6;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 5
    invoke-interface {v1}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 8
    move-result v1

    .line 9
    invoke-interface {p1, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p2, p3, p1}, Landroidx/compose/foundation/layout/y6;->c(Ljava/util/List;II)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public c(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 2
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
            "Landroidx/compose/ui/layout/a0;",
            ">;I)I"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/y6;->a:Landroidx/compose/foundation/layout/y6;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 5
    invoke-interface {v1}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 8
    move-result v1

    .line 9
    invoke-interface {p1, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p2, p3, p1}, Landroidx/compose/foundation/layout/y6;->d(Ljava/util/List;II)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public d(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 2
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
            "Landroidx/compose/ui/layout/a0;",
            ">;I)I"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/y6;->a:Landroidx/compose/foundation/layout/y6;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 5
    invoke-interface {v1}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 8
    move-result v1

    .line 9
    invoke-interface {p1, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p2, p3, p1}, Landroidx/compose/foundation/layout/y6;->a(Ljava/util/List;II)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public e(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 2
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
            "Landroidx/compose/ui/layout/a0;",
            ">;I)I"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/y6;->a:Landroidx/compose/foundation/layout/y6;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 5
    invoke-interface {v1}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 8
    move-result v1

    .line 9
    invoke-interface {p1, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p2, p3, p1}, Landroidx/compose/foundation/layout/y6;->b(Ljava/util/List;II)I

    .line 16
    move-result p1

    .line 17
    return p1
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
    instance-of v1, p1, Landroidx/compose/foundation/layout/e9;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/foundation/layout/e9;

    .line 13
    iget-object v1, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 15
    iget-object v3, p1, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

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
    iget-object v1, p0, Landroidx/compose/foundation/layout/e9;->b:Landroidx/compose/ui/e$c;

    .line 26
    iget-object p1, p1, Landroidx/compose/foundation/layout/e9;->b:Landroidx/compose/ui/e$c;

    .line 28
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    return v0
.end method

.method public f(IIIIZ)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p5, p1, p2, p3, p4}, Landroidx/compose/foundation/layout/c9;->b(ZIIII)J

    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public g(I[I[ILandroidx/compose/ui/layout/h1;)V
    .locals 6
    .param p2    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 3
    invoke-interface {p4}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 6
    move-result-object v4

    .line 7
    move v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v5, p3

    .line 10
    move-object v1, p4

    .line 11
    invoke-interface/range {v0 .. v5}, Landroidx/compose/foundation/layout/t$e;->c(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V

    .line 14
    return-void
.end method

.method public h(Landroidx/compose/ui/layout/t2;)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/compose/foundation/layout/e9;->b:Landroidx/compose/ui/e$c;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    return v1
.end method

.method public j([Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;I[III[IIII)Landroidx/compose/ui/layout/g1;
    .locals 7
    .param p1    # [Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # [I
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/d9;

    .line 3
    move-object v2, p0

    .line 4
    move-object v1, p1

    .line 5
    move v4, p3

    .line 6
    move-object v5, p4

    .line 7
    move v3, p6

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/layout/d9;-><init>([Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/e9;II[I)V

    .line 11
    const/4 v5, 0x4

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    move v1, p5

    .line 15
    move v2, p6

    .line 16
    move-object v4, v0

    .line 17
    move-object v0, p2

    .line 18
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public k(Landroidx/compose/ui/layout/t2;)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "RowMeasurePolicy(horizontalArrangement="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/foundation/layout/e9;->a:Landroidx/compose/foundation/layout/t$e;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", verticalAlignment="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/foundation/layout/e9;->b:Landroidx/compose/ui/e$c;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const/16 v1, 0x29

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public final z(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;)Landroidx/compose/foundation/layout/e9;
    .locals 1
    .param p1    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/e9;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/layout/e9;-><init>(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;)V

    .line 6
    return-object v0
.end method

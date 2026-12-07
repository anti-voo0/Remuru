.class public final Landroidx/compose/foundation/pager/n;
.super Ljava/lang/Object;
.source "MeasuredPage.kt"

# interfaces
.implements Landroidx/compose/foundation/pager/p;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMeasuredPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasuredPage.kt\nandroidx/compose/foundation/pager/MeasuredPage\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,129:1\n125#1:153\n35#2,5:130\n71#2,3:135\n75#2:148\n109#3,5:138\n109#3,5:143\n97#3,4:149\n32#4:154\n32#4:156\n32#4:158\n80#5:155\n80#5:157\n80#5:159\n*S KotlinDebug\n*F\n+ 1 MeasuredPage.kt\nandroidx/compose/foundation/pager/MeasuredPage\n*L\n94#1:153\n52#1:130,5\n68#1:135,3\n68#1:148\n72#1:138,5\n79#1:143,5\n88#1:149,4\n94#1:154\n119#1:156\n125#1:158\n94#1:155\n119#1:157\n125#1:159\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0010\u0015\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J(\u0010\u001c\u001a\u00020\u0008*\u00020\u00082\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001aH\u0082\u0008\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ%\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0015\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020$\u00a2\u0006\u0004\u0008&\u0010\'J\u0015\u0010)\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0002\u00a2\u0006\u0004\u0008)\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010+\u001a\u0004\u0008,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010+\u001a\u0004\u0008/\u0010-R\u001a\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u00100R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00083\u00104\u001a\u0004\u00085\u00106R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u00107R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00108R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u00109R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010:R\u0014\u0010<\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010:R\u0017\u0010>\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008=\u0010+\u001a\u0004\u00081\u0010-R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR$\u0010\u001e\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\u00028\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008D\u0010+\u001a\u0004\u0008.\u0010-R\u0016\u0010F\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010+R\u0018\u0010H\u001a\u00020\u0002*\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00083\u0010G\u00a8\u0006I"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/n;",
        "Landroidx/compose/foundation/pager/p;",
        "",
        "index",
        "size",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "placeables",
        "Landroidx/compose/ui/unit/r;",
        "visualOffset",
        "",
        "key",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "Landroidx/compose/ui/e$b;",
        "horizontalAlignment",
        "Landroidx/compose/ui/e$c;",
        "verticalAlignment",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "",
        "reverseLayout",
        "<init>",
        "(IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "f",
        "(I)J",
        "Lkotlin/Function1;",
        "mainAxisMap",
        "c",
        "(JLkotlin/jvm/functions/Function1;)J",
        "offset",
        "layoutWidth",
        "layoutHeight",
        "",
        "i",
        "(III)V",
        "Landroidx/compose/ui/layout/t2$a;",
        "scope",
        "h",
        "(Landroidx/compose/ui/layout/t2$a;)V",
        "delta",
        "a",
        "(I)V",
        "I",
        "getIndex",
        "()I",
        "b",
        "g",
        "Ljava/util/List;",
        "d",
        "J",
        "e",
        "Ljava/lang/Object;",
        "getKey",
        "()Ljava/lang/Object;",
        "Landroidx/compose/ui/e$b;",
        "Landroidx/compose/ui/e$c;",
        "Landroidx/compose/ui/unit/x;",
        "Z",
        "j",
        "isVertical",
        "k",
        "crossAxisSize",
        "",
        "l",
        "[I",
        "placeableOffsets",
        "value",
        "m",
        "n",
        "mainAxisLayoutSize",
        "(Landroidx/compose/ui/layout/t2;)I",
        "mainAxisSize",
        "foundation"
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
        "SMAP\nMeasuredPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasuredPage.kt\nandroidx/compose/foundation/pager/MeasuredPage\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,129:1\n125#1:153\n35#2,5:130\n71#2,3:135\n75#2:148\n109#3,5:138\n109#3,5:143\n97#3,4:149\n32#4:154\n32#4:156\n32#4:158\n80#5:155\n80#5:157\n80#5:159\n*S KotlinDebug\n*F\n+ 1 MeasuredPage.kt\nandroidx/compose/foundation/pager/MeasuredPage\n*L\n94#1:153\n52#1:130,5\n68#1:135,3\n68#1:148\n72#1:138,5\n79#1:143,5\n88#1:149,4\n94#1:154\n119#1:156\n125#1:158\n94#1:155\n119#1:157\n125#1:159\n*E\n"
    }
.end annotation


# static fields
.field public static final o:I = 0x8


# instance fields
.field private final a:I

.field private final b:I

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/t2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:J

.field private final e:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/ui/e$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Landroidx/compose/ui/e$c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Z

.field private final j:Z

.field private final k:I

.field private final l:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:I

.field private n:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/t2;",
            ">;J",
            "Ljava/lang/Object;",
            "Landroidx/compose/foundation/gestures/u3;",
            "Landroidx/compose/ui/e$b;",
            "Landroidx/compose/ui/e$c;",
            "Landroidx/compose/ui/unit/x;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/foundation/pager/n;->a:I

    .line 4
    iput p2, p0, Landroidx/compose/foundation/pager/n;->b:I

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/pager/n;->c:Ljava/util/List;

    .line 6
    iput-wide p4, p0, Landroidx/compose/foundation/pager/n;->d:J

    .line 7
    iput-object p6, p0, Landroidx/compose/foundation/pager/n;->e:Ljava/lang/Object;

    .line 8
    iput-object p8, p0, Landroidx/compose/foundation/pager/n;->f:Landroidx/compose/ui/e$b;

    .line 9
    iput-object p9, p0, Landroidx/compose/foundation/pager/n;->g:Landroidx/compose/ui/e$c;

    .line 10
    iput-object p10, p0, Landroidx/compose/foundation/pager/n;->h:Landroidx/compose/ui/unit/x;

    .line 11
    iput-boolean p11, p0, Landroidx/compose/foundation/pager/n;->i:Z

    .line 12
    sget-object p1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    const/4 p2, 0x0

    if-ne p7, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    move p1, p2

    :goto_0
    iput-boolean p1, p0, Landroidx/compose/foundation/pager/n;->j:Z

    .line 13
    move-object p1, p3

    check-cast p1, Ljava/util/Collection;

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    move p4, p2

    :goto_1
    if-ge p2, p1, :cond_2

    .line 14
    invoke-interface {p3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p5

    .line 15
    check-cast p5, Landroidx/compose/ui/layout/t2;

    .line 16
    iget-boolean p6, p0, Landroidx/compose/foundation/pager/n;->j:Z

    if-nez p6, :cond_1

    invoke-virtual {p5}, Landroidx/compose/ui/layout/t2;->t1()I

    move-result p5

    goto :goto_2

    :cond_1
    invoke-virtual {p5}, Landroidx/compose/ui/layout/t2;->w1()I

    move-result p5

    :goto_2
    invoke-static {p4, p5}, Ljava/lang/Math;->max(II)I

    move-result p4

    add-int/lit8 p2, p2, 0x1

    goto :goto_1

    .line 17
    :cond_2
    iput p4, p0, Landroidx/compose/foundation/pager/n;->k:I

    .line 18
    iget-object p1, p0, Landroidx/compose/foundation/pager/n;->c:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    mul-int/lit8 p1, p1, 0x2

    new-array p1, p1, [I

    iput-object p1, p0, Landroidx/compose/foundation/pager/n;->l:[I

    const/high16 p1, -0x80000000

    .line 19
    iput p1, p0, Landroidx/compose/foundation/pager/n;->n:I

    return-void
.end method

.method public synthetic constructor <init>(IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p11}, Landroidx/compose/foundation/pager/n;-><init>(IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;Z)V

    return-void
.end method

.method private final c(JLkotlin/jvm/functions/Function1;)J
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/n;->j:Z

    .line 3
    const/16 v1, 0x20

    .line 5
    if-eqz v0, :cond_0

    .line 7
    shr-long v2, p1, v1

    .line 9
    long-to-int v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    shr-long v2, p1, v1

    .line 13
    long-to-int v0, v2

    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Number;

    .line 24
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 27
    move-result v0

    .line 28
    :goto_0
    iget-boolean v2, p0, Landroidx/compose/foundation/pager/n;->j:Z

    .line 30
    const-wide v3, 0xffffffffL

    .line 35
    if-eqz v2, :cond_1

    .line 37
    and-long/2addr p1, v3

    .line 38
    long-to-int p1, p1

    .line 39
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Ljava/lang/Number;

    .line 49
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 52
    move-result p1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    and-long/2addr p1, v3

    .line 55
    long-to-int p1, p1

    .line 56
    :goto_1
    int-to-long p2, v0

    .line 57
    shl-long/2addr p2, v1

    .line 58
    int-to-long v0, p1

    .line 59
    and-long/2addr v0, v3

    .line 60
    or-long p1, p2, v0

    .line 62
    return-wide p1
.end method

.method private final e(Landroidx/compose/ui/layout/t2;)I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/n;->j:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method private final f(I)J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/n;->l:[I

    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 5
    aget v1, v0, p1

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    aget p1, v0, p1

    .line 11
    int-to-long v0, v1

    .line 12
    const/16 v2, 0x20

    .line 14
    shl-long/2addr v0, v2

    .line 15
    int-to-long v2, p1

    .line 16
    const-wide v4, 0xffffffffL

    .line 21
    and-long/2addr v2, v4

    .line 22
    or-long/2addr v0, v2

    .line 23
    return-wide v0
.end method


# virtual methods
.method public final a(I)V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/n;->m:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Landroidx/compose/foundation/pager/n;->m:I

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/pager/n;->l:[I

    .line 8
    array-length v0, v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_3

    .line 12
    iget-boolean v2, p0, Landroidx/compose/foundation/pager/n;->j:Z

    .line 14
    if-eqz v2, :cond_0

    .line 16
    rem-int/lit8 v3, v1, 0x2

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eq v3, v4, :cond_1

    .line 21
    :cond_0
    if-nez v2, :cond_2

    .line 23
    rem-int/lit8 v2, v1, 0x2

    .line 25
    if-nez v2, :cond_2

    .line 27
    :cond_1
    iget-object v2, p0, Landroidx/compose/foundation/pager/n;->l:[I

    .line 29
    aget v3, v2, v1

    .line 31
    add-int/2addr v3, p1

    .line 32
    aput v3, v2, v1

    .line 34
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_3
    return-void
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/n;->m:I

    .line 3
    return v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/n;->k:I

    .line 3
    return v0
.end method

.method public final g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/n;->b:I

    .line 3
    return v0
.end method

.method public getIndex()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/n;->a:I

    .line 3
    return v0
.end method

.method public getKey()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/n;->e:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final h(Landroidx/compose/ui/layout/t2$a;)V
    .locals 12
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/n;->n:I

    .line 3
    const/high16 v1, -0x80000000

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    if-nez v0, :cond_1

    .line 13
    const-string v0, "position() should be called first"

    .line 15
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 18
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/pager/n;->c:Ljava/util/List;

    .line 20
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 23
    move-result v0

    .line 24
    :goto_1
    if-ge v2, v0, :cond_6

    .line 26
    iget-object v1, p0, Landroidx/compose/foundation/pager/n;->c:Ljava/util/List;

    .line 28
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    move-object v4, v1

    .line 33
    check-cast v4, Landroidx/compose/ui/layout/t2;

    .line 35
    invoke-direct {p0, v2}, Landroidx/compose/foundation/pager/n;->f(I)J

    .line 38
    move-result-wide v5

    .line 39
    iget-boolean v1, p0, Landroidx/compose/foundation/pager/n;->i:Z

    .line 41
    if-eqz v1, :cond_4

    .line 43
    iget-boolean v1, p0, Landroidx/compose/foundation/pager/n;->j:Z

    .line 45
    const/16 v3, 0x20

    .line 47
    if-eqz v1, :cond_2

    .line 49
    shr-long v7, v5, v3

    .line 51
    long-to-int v1, v7

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    shr-long v7, v5, v3

    .line 55
    long-to-int v1, v7

    .line 56
    iget v7, p0, Landroidx/compose/foundation/pager/n;->n:I

    .line 58
    sub-int/2addr v7, v1

    .line 59
    invoke-direct {p0, v4}, Landroidx/compose/foundation/pager/n;->e(Landroidx/compose/ui/layout/t2;)I

    .line 62
    move-result v1

    .line 63
    sub-int v1, v7, v1

    .line 65
    :goto_2
    iget-boolean v7, p0, Landroidx/compose/foundation/pager/n;->j:Z

    .line 67
    const-wide v8, 0xffffffffL

    .line 72
    if-eqz v7, :cond_3

    .line 74
    and-long/2addr v5, v8

    .line 75
    long-to-int v5, v5

    .line 76
    iget v6, p0, Landroidx/compose/foundation/pager/n;->n:I

    .line 78
    sub-int/2addr v6, v5

    .line 79
    invoke-direct {p0, v4}, Landroidx/compose/foundation/pager/n;->e(Landroidx/compose/ui/layout/t2;)I

    .line 82
    move-result v5

    .line 83
    sub-int/2addr v6, v5

    .line 84
    goto :goto_3

    .line 85
    :cond_3
    and-long/2addr v5, v8

    .line 86
    long-to-int v6, v5

    .line 87
    :goto_3
    int-to-long v10, v1

    .line 88
    shl-long/2addr v10, v3

    .line 89
    int-to-long v5, v6

    .line 90
    and-long/2addr v5, v8

    .line 91
    or-long/2addr v5, v10

    .line 92
    :cond_4
    iget-wide v7, p0, Landroidx/compose/foundation/pager/n;->d:J

    .line 94
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 97
    move-result-wide v5

    .line 98
    iget-boolean v1, p0, Landroidx/compose/foundation/pager/n;->j:Z

    .line 100
    if-eqz v1, :cond_5

    .line 102
    const/4 v9, 0x6

    .line 103
    const/4 v10, 0x0

    .line 104
    const/4 v7, 0x0

    .line 105
    const/4 v8, 0x0

    .line 106
    move-object v3, p1

    .line 107
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/layout/t2$a;->M0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 110
    goto :goto_4

    .line 111
    :cond_5
    move-object v3, p1

    .line 112
    const/4 v9, 0x6

    .line 113
    const/4 v10, 0x0

    .line 114
    const/4 v7, 0x0

    .line 115
    const/4 v8, 0x0

    .line 116
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/layout/t2$a;->y0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 119
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 121
    move-object p1, v3

    .line 122
    goto :goto_1

    .line 123
    :cond_6
    return-void
.end method

.method public final i(III)V
    .locals 9

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/pager/n;->m:I

    .line 3
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/n;->j:Z

    .line 5
    if-eqz v0, :cond_0

    .line 7
    move v0, p3

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, p2

    .line 10
    :goto_0
    iput v0, p0, Landroidx/compose/foundation/pager/n;->n:I

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/pager/n;->c:Ljava/util/List;

    .line 14
    move-object v1, v0

    .line 15
    check-cast v1, Ljava/util/Collection;

    .line 17
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    :goto_1
    if-ge v2, v1, :cond_4

    .line 24
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroidx/compose/ui/layout/t2;

    .line 30
    mul-int/lit8 v4, v2, 0x2

    .line 32
    iget-boolean v5, p0, Landroidx/compose/foundation/pager/n;->j:Z

    .line 34
    if-eqz v5, :cond_2

    .line 36
    iget-object v5, p0, Landroidx/compose/foundation/pager/n;->l:[I

    .line 38
    iget-object v6, p0, Landroidx/compose/foundation/pager/n;->f:Landroidx/compose/ui/e$b;

    .line 40
    if-eqz v6, :cond_1

    .line 42
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 45
    move-result v7

    .line 46
    iget-object v8, p0, Landroidx/compose/foundation/pager/n;->h:Landroidx/compose/ui/unit/x;

    .line 48
    invoke-interface {v6, v7, p2, v8}, Landroidx/compose/ui/e$b;->a(IILandroidx/compose/ui/unit/x;)I

    .line 51
    move-result v6

    .line 52
    aput v6, v5, v4

    .line 54
    iget-object v5, p0, Landroidx/compose/foundation/pager/n;->l:[I

    .line 56
    add-int/lit8 v4, v4, 0x1

    .line 58
    aput p1, v5, v4

    .line 60
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 63
    move-result v3

    .line 64
    :goto_2
    add-int/2addr v3, p1

    .line 65
    move p1, v3

    .line 66
    goto :goto_3

    .line 67
    :cond_1
    const-string p1, "null horizontalAlignment"

    .line 69
    invoke-static {p1}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 72
    move-result-object p1

    .line 73
    throw p1

    .line 74
    :cond_2
    iget-object v5, p0, Landroidx/compose/foundation/pager/n;->l:[I

    .line 76
    aput p1, v5, v4

    .line 78
    add-int/lit8 v4, v4, 0x1

    .line 80
    iget-object v6, p0, Landroidx/compose/foundation/pager/n;->g:Landroidx/compose/ui/e$c;

    .line 82
    if-eqz v6, :cond_3

    .line 84
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 87
    move-result v7

    .line 88
    invoke-interface {v6, v7, p3}, Landroidx/compose/ui/e$c;->a(II)I

    .line 91
    move-result v6

    .line 92
    aput v6, v5, v4

    .line 94
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 97
    move-result v3

    .line 98
    goto :goto_2

    .line 99
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    const-string p1, "null verticalAlignment"

    .line 104
    invoke-static {p1}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 107
    move-result-object p1

    .line 108
    throw p1

    .line 109
    :cond_4
    return-void
.end method

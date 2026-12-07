.class public final Landroidx/compose/foundation/lazy/grid/w0;
.super Ljava/lang/Object;
.source "LazyGridMeasuredItem.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/grid/x;
.implements Landroidx/compose/foundation/lazy/layout/j1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredItem.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,259:1\n255#1:273\n255#1:276\n255#1:283\n35#2,5:260\n30#3:265\n30#3:267\n80#4:266\n80#4:268\n80#4:270\n80#4:272\n80#4:275\n80#4:278\n80#4:285\n80#4:287\n32#5:269\n32#5:271\n32#5:274\n32#5:277\n32#5:284\n32#5:286\n97#6,4:279\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasuredItem.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem\n*L\n173#1:273\n178#1:276\n224#1:283\n78#1:260,5\n87#1:265\n89#1:267\n87#1:266\n89#1:268\n150#1:270\n152#1:272\n173#1:275\n178#1:278\n224#1:285\n255#1:287\n150#1:269\n152#1:271\n173#1:274\n178#1:277\n224#1:284\n255#1:286\n186#1:279,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008#\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0095\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ(\u0010 \u001a\u00020\u0013*\u00020\u00132\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001eH\u0082\u0008\u00a2\u0006\u0004\u0008 \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008$\u0010%J/\u0010+\u001a\u00020*2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008+\u0010,J=\u0010/\u001a\u00020*2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003\u00a2\u0006\u0004\u0008/\u00100J\u0015\u00102\u001a\u00020*2\u0006\u00101\u001a\u00020\u0003\u00a2\u0006\u0004\u00082\u00103J\u001d\u00106\u001a\u00020*2\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u0007\u00a2\u0006\u0004\u00086\u00107J\u001d\u0010;\u001a\u00020*2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u0007\u00a2\u0006\u0004\u0008;\u0010<R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008=\u0010>\u001a\u0004\u0008?\u0010@R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010DR\u001a\u0010\u0008\u001a\u00020\u00078\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010HR\u0017\u0010\t\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008I\u0010>\u001a\u0004\u0008J\u0010@R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010FR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010>R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010>R\u001a\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u0010PR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008Q\u0010B\u001a\u0004\u0008R\u0010DR\u001a\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010SR\u001a\u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008$\u0010P\u001a\u0004\u0008M\u0010TR\u001a\u0010\u001a\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008 \u0010>\u001a\u0004\u0008A\u0010@R\u001a\u0010\u001b\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008J\u0010>\u001a\u0004\u0008=\u0010@R\u0017\u0010W\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008U\u0010>\u001a\u0004\u0008V\u0010@R\u001a\u0010X\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008V\u0010>\u001a\u0004\u0008Q\u0010@R\u0016\u00101\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Y\u0010>R\u0016\u0010Z\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010>R\u0016\u0010[\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010>R\u001a\u0010^\u001a\u00020\\8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00082\u0010P\u001a\u0004\u0008]\u0010TR$\u0010b\u001a\u00020\u00132\u0006\u0010_\u001a\u00020\u00138\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008`\u0010P\u001a\u0004\u0008a\u0010TR$\u0010-\u001a\u00020\u00032\u0006\u0010_\u001a\u00020\u00038\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008c\u0010>\u001a\u0004\u0008N\u0010@R$\u0010.\u001a\u00020\u00032\u0006\u0010_\u001a\u00020\u00038\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008d\u0010>\u001a\u0004\u0008K\u0010@R\"\u0010g\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010F\u001a\u0004\u0008I\u0010H\"\u0004\u0008E\u0010fR\u0018\u0010i\u001a\u00020\u0003*\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010hR\u0018\u0010W\u001a\u00020\u0003*\u00020\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Y\u0010jR\u0014\u0010l\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010@\u00a8\u0006m"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/grid/w0;",
        "Landroidx/compose/foundation/lazy/grid/x;",
        "Landroidx/compose/foundation/lazy/layout/j1;",
        "",
        "index",
        "",
        "key",
        "",
        "isVertical",
        "crossAxisSize",
        "mainAxisSpacing",
        "reverseLayout",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "beforeContentPadding",
        "afterContentPadding",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "placeables",
        "Landroidx/compose/ui/unit/r;",
        "visualOffset",
        "contentType",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "animator",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "lane",
        "span",
        "<init>",
        "(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/x;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Lkotlin/Function1;",
        "mainAxisMap",
        "q",
        "(JLkotlin/jvm/functions/Function1;)J",
        "o",
        "(I)Ljava/lang/Object;",
        "p",
        "(I)J",
        "mainAxisOffset",
        "crossAxisOffset",
        "layoutWidth",
        "layoutHeight",
        "",
        "k",
        "(IIII)V",
        "row",
        "column",
        "w",
        "(IIIIII)V",
        "mainAxisLayoutSize",
        "x",
        "(I)V",
        "delta",
        "updateAnimations",
        "m",
        "(IZ)V",
        "Landroidx/compose/ui/layout/t2$a;",
        "scope",
        "isLookingAhead",
        "v",
        "(Landroidx/compose/ui/layout/t2$a;Z)V",
        "d",
        "I",
        "getIndex",
        "()I",
        "e",
        "Ljava/lang/Object;",
        "getKey",
        "()Ljava/lang/Object;",
        "f",
        "Z",
        "h",
        "()Z",
        "g",
        "r",
        "i",
        "Landroidx/compose/ui/unit/x;",
        "j",
        "l",
        "Ljava/util/List;",
        "J",
        "n",
        "getContentType",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "()J",
        "s",
        "t",
        "mainAxisSize",
        "mainAxisSizeWithSpacings",
        "u",
        "minMainAxisOffset",
        "maxMainAxisOffset",
        "Landroidx/compose/ui/unit/v;",
        "b",
        "size",
        "value",
        "y",
        "c",
        "offset",
        "z",
        "A",
        "B",
        "(Z)V",
        "nonScrollableItem",
        "(J)I",
        "mainAxis",
        "(Landroidx/compose/ui/layout/t2;)I",
        "a",
        "placeablesCount",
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
        "SMAP\nLazyGridMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredItem.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,259:1\n255#1:273\n255#1:276\n255#1:283\n35#2,5:260\n30#3:265\n30#3:267\n80#4:266\n80#4:268\n80#4:270\n80#4:272\n80#4:275\n80#4:278\n80#4:285\n80#4:287\n32#5:269\n32#5:271\n32#5:274\n32#5:277\n32#5:284\n32#5:286\n97#6,4:279\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasuredItem.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem\n*L\n173#1:273\n178#1:276\n224#1:283\n78#1:260,5\n87#1:265\n89#1:267\n87#1:266\n89#1:268\n150#1:270\n152#1:272\n173#1:275\n178#1:278\n224#1:285\n255#1:287\n150#1:269\n152#1:271\n173#1:274\n178#1:277\n224#1:284\n255#1:286\n186#1:279,4\n*E\n"
    }
.end annotation


# static fields
.field public static final C:I = 0x8


# instance fields
.field private A:I

.field private B:Z

.field private final d:I

.field private final e:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Z

.field private final g:I

.field private final h:Z

.field private final i:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:I

.field private final k:I

.field private final l:Ljava/util/List;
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

.field private final m:J

.field private final n:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final o:Landroidx/compose/foundation/lazy/layout/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:J

.field private final q:I

.field private final r:I

.field private final s:I

.field private final t:I

.field private u:I

.field private v:I

.field private w:I

.field private final x:J

.field private y:J

.field private z:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/x;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Object;",
            "ZIIZ",
            "Landroidx/compose/ui/unit/x;",
            "II",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/t2;",
            ">;J",
            "Ljava/lang/Object;",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;JII)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->d:I

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/lazy/grid/w0;->e:Ljava/lang/Object;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    .line 6
    iput p4, p0, Landroidx/compose/foundation/lazy/grid/w0;->g:I

    .line 7
    iput-boolean p6, p0, Landroidx/compose/foundation/lazy/grid/w0;->h:Z

    .line 8
    iput-object p7, p0, Landroidx/compose/foundation/lazy/grid/w0;->i:Landroidx/compose/ui/unit/x;

    .line 9
    iput p8, p0, Landroidx/compose/foundation/lazy/grid/w0;->j:I

    .line 10
    iput p9, p0, Landroidx/compose/foundation/lazy/grid/w0;->k:I

    .line 11
    iput-object p10, p0, Landroidx/compose/foundation/lazy/grid/w0;->l:Ljava/util/List;

    .line 12
    iput-wide p11, p0, Landroidx/compose/foundation/lazy/grid/w0;->m:J

    .line 13
    iput-object p13, p0, Landroidx/compose/foundation/lazy/grid/w0;->n:Ljava/lang/Object;

    .line 14
    iput-object p14, p0, Landroidx/compose/foundation/lazy/grid/w0;->o:Landroidx/compose/foundation/lazy/layout/k0;

    move-wide p1, p15

    .line 15
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->p:J

    move/from16 p1, p17

    .line 16
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->q:I

    move/from16 p1, p18

    .line 17
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->r:I

    const/high16 p1, -0x80000000

    .line 18
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->u:I

    .line 19
    move-object p1, p10

    check-cast p1, Ljava/util/Collection;

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    const/4 p2, 0x0

    move p3, p2

    move p4, p3

    :goto_0
    if-ge p3, p1, :cond_1

    .line 20
    invoke-interface {p10, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p6

    .line 21
    check-cast p6, Landroidx/compose/ui/layout/t2;

    .line 22
    iget-boolean p7, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    if-eqz p7, :cond_0

    .line 23
    invoke-virtual {p6}, Landroidx/compose/ui/layout/t2;->t1()I

    move-result p6

    goto :goto_1

    :cond_0
    invoke-virtual {p6}, Landroidx/compose/ui/layout/t2;->w1()I

    move-result p6

    :goto_1
    invoke-static {p4, p6}, Ljava/lang/Math;->max(II)I

    move-result p4

    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    .line 24
    :cond_1
    iput p4, p0, Landroidx/compose/foundation/lazy/grid/w0;->s:I

    add-int/2addr p5, p4

    if-gez p5, :cond_2

    goto :goto_2

    :cond_2
    move p2, p5

    .line 25
    :goto_2
    iput p2, p0, Landroidx/compose/foundation/lazy/grid/w0;->t:I

    .line 26
    iget-boolean p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    const-wide p2, 0xffffffffL

    const/16 p5, 0x20

    if-eqz p1, :cond_3

    .line 27
    iget p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->g:I

    int-to-long p6, p1

    shl-long p5, p6, p5

    int-to-long p7, p4

    and-long p1, p7, p2

    or-long/2addr p1, p5

    goto :goto_3

    .line 28
    :cond_3
    iget p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->g:I

    int-to-long p6, p4

    shl-long p4, p6, p5

    int-to-long p6, p1

    and-long p1, p6, p2

    or-long/2addr p1, p4

    .line 29
    :goto_3
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->x:J

    .line 30
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    move-result-wide p1

    .line 32
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->y:J

    const/4 p1, -0x1

    .line 33
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->z:I

    .line 34
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->A:I

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/x;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p18}, Landroidx/compose/foundation/lazy/grid/w0;-><init>(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/x;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JII)V

    return-void
.end method

.method private final q(JLkotlin/jvm/functions/Function1;)J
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
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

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
    iget-boolean v2, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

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

.method private final s(J)I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-wide v0, 0xffffffffL

    .line 10
    and-long/2addr p1, v0

    .line 11
    :goto_0
    long-to-int p1, p1

    .line 12
    return p1

    .line 13
    :cond_0
    const/16 v0, 0x20

    .line 15
    shr-long/2addr p1, v0

    .line 16
    goto :goto_0
.end method

.method private final u(Landroidx/compose/ui/layout/t2;)I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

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


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->l:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->x:J

    .line 3
    return-wide v0
.end method

.method public c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->y:J

    .line 3
    return-wide v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->r:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->q:I

    .line 3
    return v0
.end method

.method public f(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->B:Z

    .line 3
    return-void
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->B:Z

    .line 3
    return v0
.end method

.method public getContentType()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->n:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public getIndex()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->d:I

    .line 3
    return v0
.end method

.method public getKey()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->e:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    .line 3
    return v0
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->A:I

    .line 3
    return v0
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->p:J

    .line 3
    return-wide v0
.end method

.method public k(IIII)V
    .locals 7

    .prologue
    .line 1
    const/4 v5, -0x1

    .line 2
    const/4 v6, -0x1

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/foundation/lazy/grid/w0;->w(IIIIII)V

    .line 11
    return-void
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->z:I

    .line 3
    return v0
.end method

.method public final m(IZ)V
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->B:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto/16 :goto_5

    .line 7
    :cond_0
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->y:J

    .line 9
    iget-boolean v2, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    .line 11
    const/16 v3, 0x20

    .line 13
    if-eqz v2, :cond_1

    .line 15
    shr-long v4, v0, v3

    .line 17
    long-to-int v4, v4

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    shr-long v4, v0, v3

    .line 21
    long-to-int v4, v4

    .line 22
    add-int/2addr v4, p1

    .line 23
    :goto_0
    const-wide v5, 0xffffffffL

    .line 28
    if-eqz v2, :cond_2

    .line 30
    and-long/2addr v0, v5

    .line 31
    long-to-int v0, v0

    .line 32
    add-int/2addr v0, p1

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    and-long/2addr v0, v5

    .line 35
    long-to-int v0, v0

    .line 36
    :goto_1
    int-to-long v1, v4

    .line 37
    shl-long/2addr v1, v3

    .line 38
    int-to-long v7, v0

    .line 39
    and-long/2addr v7, v5

    .line 40
    or-long v0, v1, v7

    .line 42
    iput-wide v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->y:J

    .line 44
    if-eqz p2, :cond_6

    .line 46
    iget-object p2, p0, Landroidx/compose/foundation/lazy/grid/w0;->l:Ljava/util/List;

    .line 48
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 51
    move-result p2

    .line 52
    const/4 v0, 0x0

    .line 53
    :goto_2
    if-ge v0, p2, :cond_6

    .line 55
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/w0;->o:Landroidx/compose/foundation/lazy/layout/k0;

    .line 57
    iget-object v2, p0, Landroidx/compose/foundation/lazy/grid/w0;->e:Ljava/lang/Object;

    .line 59
    invoke-virtual {v1, v2, v0}, Landroidx/compose/foundation/lazy/layout/k0;->e(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/f0;

    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_5

    .line 65
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/layout/f0;->x()J

    .line 68
    move-result-wide v7

    .line 69
    iget-boolean v2, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    .line 71
    if-eqz v2, :cond_3

    .line 73
    shr-long v9, v7, v3

    .line 75
    long-to-int v2, v9

    .line 76
    goto :goto_3

    .line 77
    :cond_3
    shr-long v9, v7, v3

    .line 79
    long-to-int v2, v9

    .line 80
    add-int/2addr v2, p1

    .line 81
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 88
    move-result v2

    .line 89
    :goto_3
    iget-boolean v4, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    .line 91
    if-eqz v4, :cond_4

    .line 93
    and-long/2addr v7, v5

    .line 94
    long-to-int v4, v7

    .line 95
    add-int/2addr v4, p1

    .line 96
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 103
    move-result v4

    .line 104
    goto :goto_4

    .line 105
    :cond_4
    and-long/2addr v7, v5

    .line 106
    long-to-int v4, v7

    .line 107
    :goto_4
    int-to-long v7, v2

    .line 108
    shl-long/2addr v7, v3

    .line 109
    int-to-long v9, v4

    .line 110
    and-long/2addr v9, v5

    .line 111
    or-long/2addr v7, v9

    .line 112
    invoke-virtual {v1, v7, v8}, Landroidx/compose/foundation/lazy/layout/f0;->O(J)V

    .line 115
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 117
    goto :goto_2

    .line 118
    :cond_6
    :goto_5
    return-void
.end method

.method public n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->t:I

    .line 3
    return v0
.end method

.method public o(I)Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->l:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/compose/ui/layout/t2;

    .line 9
    invoke-interface {p1}, Landroidx/compose/ui/layout/j1;->i()Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public p(I)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->y:J

    .line 3
    return-wide v0
.end method

.method public final r()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->g:I

    .line 3
    return v0
.end method

.method public final t()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->s:I

    .line 3
    return v0
.end method

.method public final v(Landroidx/compose/ui/layout/t2$a;Z)V
    .locals 14
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->u:I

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->l:Ljava/util/List;

    .line 20
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 23
    move-result v0

    .line 24
    :goto_1
    if-ge v2, v0, :cond_f

    .line 26
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/w0;->l:Ljava/util/List;

    .line 28
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    move-object v4, v1

    .line 33
    check-cast v4, Landroidx/compose/ui/layout/t2;

    .line 35
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/w0;->v:I

    .line 37
    invoke-direct {p0, v4}, Landroidx/compose/foundation/lazy/grid/w0;->u(Landroidx/compose/ui/layout/t2;)I

    .line 40
    move-result v3

    .line 41
    sub-int/2addr v1, v3

    .line 42
    iget v3, p0, Landroidx/compose/foundation/lazy/grid/w0;->w:I

    .line 44
    iget-wide v5, p0, Landroidx/compose/foundation/lazy/grid/w0;->y:J

    .line 46
    iget-object v7, p0, Landroidx/compose/foundation/lazy/grid/w0;->o:Landroidx/compose/foundation/lazy/layout/k0;

    .line 48
    iget-object v8, p0, Landroidx/compose/foundation/lazy/grid/w0;->e:Ljava/lang/Object;

    .line 50
    invoke-virtual {v7, v8, v2}, Landroidx/compose/foundation/lazy/layout/k0;->e(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/f0;

    .line 53
    move-result-object v7

    .line 54
    if-eqz v7, :cond_7

    .line 56
    if-eqz p2, :cond_2

    .line 58
    invoke-virtual {v7, v5, v6}, Landroidx/compose/foundation/lazy/layout/f0;->K(J)V

    .line 61
    goto :goto_3

    .line 62
    :cond_2
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/layout/f0;->u()J

    .line 65
    move-result-wide v8

    .line 66
    sget-object v10, Landroidx/compose/foundation/lazy/layout/f0;->s:Landroidx/compose/foundation/lazy/layout/f0$a;

    .line 68
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    invoke-static {}, Landroidx/compose/foundation/lazy/layout/f0;->c()J

    .line 74
    move-result-wide v10

    .line 75
    invoke-static {v8, v9, v10, v11}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 78
    move-result v8

    .line 79
    if-nez v8, :cond_3

    .line 81
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/layout/f0;->u()J

    .line 84
    move-result-wide v8

    .line 85
    goto :goto_2

    .line 86
    :cond_3
    move-wide v8, v5

    .line 87
    :goto_2
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/layout/f0;->v()J

    .line 90
    move-result-wide v10

    .line 91
    invoke-static {v8, v9, v10, v11}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 94
    move-result-wide v8

    .line 95
    invoke-direct {p0, v5, v6}, Landroidx/compose/foundation/lazy/grid/w0;->s(J)I

    .line 98
    move-result v10

    .line 99
    if-gt v10, v1, :cond_4

    .line 101
    invoke-direct {p0, v8, v9}, Landroidx/compose/foundation/lazy/grid/w0;->s(J)I

    .line 104
    move-result v10

    .line 105
    if-le v10, v1, :cond_5

    .line 107
    :cond_4
    invoke-direct {p0, v5, v6}, Landroidx/compose/foundation/lazy/grid/w0;->s(J)I

    .line 110
    move-result v1

    .line 111
    if-lt v1, v3, :cond_6

    .line 113
    invoke-direct {p0, v8, v9}, Landroidx/compose/foundation/lazy/grid/w0;->s(J)I

    .line 116
    move-result v1

    .line 117
    if-lt v1, v3, :cond_6

    .line 119
    :cond_5
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/layout/f0;->p()V

    .line 122
    :cond_6
    move-wide v5, v8

    .line 123
    :goto_3
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/layout/f0;->t()Landroidx/compose/ui/graphics/layer/c;

    .line 126
    move-result-object v1

    .line 127
    goto :goto_4

    .line 128
    :cond_7
    const/4 v1, 0x0

    .line 129
    :goto_4
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/grid/w0;->h:Z

    .line 131
    if-eqz v3, :cond_a

    .line 133
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    .line 135
    const/16 v8, 0x20

    .line 137
    if-eqz v3, :cond_8

    .line 139
    shr-long v9, v5, v8

    .line 141
    long-to-int v3, v9

    .line 142
    goto :goto_5

    .line 143
    :cond_8
    shr-long v9, v5, v8

    .line 145
    long-to-int v3, v9

    .line 146
    iget v9, p0, Landroidx/compose/foundation/lazy/grid/w0;->u:I

    .line 148
    sub-int/2addr v9, v3

    .line 149
    invoke-direct {p0, v4}, Landroidx/compose/foundation/lazy/grid/w0;->u(Landroidx/compose/ui/layout/t2;)I

    .line 152
    move-result v3

    .line 153
    sub-int v3, v9, v3

    .line 155
    :goto_5
    iget-boolean v9, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    .line 157
    const-wide v10, 0xffffffffL

    .line 162
    if-eqz v9, :cond_9

    .line 164
    and-long/2addr v5, v10

    .line 165
    long-to-int v5, v5

    .line 166
    iget v6, p0, Landroidx/compose/foundation/lazy/grid/w0;->u:I

    .line 168
    sub-int/2addr v6, v5

    .line 169
    invoke-direct {p0, v4}, Landroidx/compose/foundation/lazy/grid/w0;->u(Landroidx/compose/ui/layout/t2;)I

    .line 172
    move-result v5

    .line 173
    sub-int/2addr v6, v5

    .line 174
    goto :goto_6

    .line 175
    :cond_9
    and-long/2addr v5, v10

    .line 176
    long-to-int v6, v5

    .line 177
    :goto_6
    int-to-long v12, v3

    .line 178
    shl-long v8, v12, v8

    .line 180
    int-to-long v5, v6

    .line 181
    and-long/2addr v5, v10

    .line 182
    or-long/2addr v5, v8

    .line 183
    :cond_a
    iget-wide v8, p0, Landroidx/compose/foundation/lazy/grid/w0;->m:J

    .line 185
    invoke-static {v5, v6, v8, v9}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 188
    move-result-wide v5

    .line 189
    if-nez p2, :cond_b

    .line 191
    if-eqz v7, :cond_b

    .line 193
    invoke-virtual {v7, v5, v6}, Landroidx/compose/foundation/lazy/layout/f0;->J(J)V

    .line 196
    :cond_b
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    .line 198
    if-eqz v3, :cond_d

    .line 200
    if-eqz v1, :cond_c

    .line 202
    const/4 v9, 0x4

    .line 203
    const/4 v10, 0x0

    .line 204
    const/4 v8, 0x0

    .line 205
    move-object v3, p1

    .line 206
    move-object v7, v1

    .line 207
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/layout/t2$a;->P0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;FILjava/lang/Object;)V

    .line 210
    goto :goto_7

    .line 211
    :cond_c
    const/4 v9, 0x6

    .line 212
    const/4 v10, 0x0

    .line 213
    const/4 v7, 0x0

    .line 214
    const/4 v8, 0x0

    .line 215
    move-object v3, p1

    .line 216
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/layout/t2$a;->M0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 219
    goto :goto_7

    .line 220
    :cond_d
    move-object v7, v1

    .line 221
    if-eqz v7, :cond_e

    .line 223
    const/4 v9, 0x4

    .line 224
    const/4 v10, 0x0

    .line 225
    const/4 v8, 0x0

    .line 226
    move-object v3, p1

    .line 227
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/layout/t2$a;->z0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;FILjava/lang/Object;)V

    .line 230
    goto :goto_7

    .line 231
    :cond_e
    const/4 v9, 0x6

    .line 232
    const/4 v10, 0x0

    .line 233
    const/4 v7, 0x0

    .line 234
    const/4 v8, 0x0

    .line 235
    move-object v3, p1

    .line 236
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/layout/t2$a;->y0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 239
    :goto_7
    add-int/lit8 v2, v2, 0x1

    .line 241
    goto/16 :goto_1

    .line 243
    :cond_f
    return-void
.end method

.method public final w(IIIIII)V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move v1, p4

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v1, p3

    .line 8
    :goto_0
    iput v1, p0, Landroidx/compose/foundation/lazy/grid/w0;->u:I

    .line 10
    if-eqz v0, :cond_1

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    move p3, p4

    .line 14
    :goto_1
    if-eqz v0, :cond_2

    .line 16
    iget-object p4, p0, Landroidx/compose/foundation/lazy/grid/w0;->i:Landroidx/compose/ui/unit/x;

    .line 18
    sget-object v2, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 20
    if-ne p4, v2, :cond_2

    .line 22
    sub-int/2addr p3, p2

    .line 23
    iget p2, p0, Landroidx/compose/foundation/lazy/grid/w0;->g:I

    .line 25
    sub-int p2, p3, p2

    .line 27
    :cond_2
    const-wide p3, 0xffffffffL

    .line 32
    const/16 v2, 0x20

    .line 34
    if-eqz v0, :cond_3

    .line 36
    int-to-long v3, p2

    .line 37
    shl-long v2, v3, v2

    .line 39
    int-to-long p1, p1

    .line 40
    :goto_2
    and-long/2addr p1, p3

    .line 41
    or-long/2addr p1, v2

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    int-to-long v3, p1

    .line 44
    shl-long v2, v3, v2

    .line 46
    int-to-long p1, p2

    .line 47
    goto :goto_2

    .line 48
    :goto_3
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->y:J

    .line 50
    iput p5, p0, Landroidx/compose/foundation/lazy/grid/w0;->z:I

    .line 52
    iput p6, p0, Landroidx/compose/foundation/lazy/grid/w0;->A:I

    .line 54
    iget p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->j:I

    .line 56
    neg-int p1, p1

    .line 57
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->v:I

    .line 59
    iget p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->k:I

    .line 61
    add-int/2addr v1, p1

    .line 62
    iput v1, p0, Landroidx/compose/foundation/lazy/grid/w0;->w:I

    .line 64
    return-void
.end method

.method public final x(I)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->u:I

    .line 3
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/w0;->k:I

    .line 5
    add-int/2addr p1, v0

    .line 6
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/w0;->w:I

    .line 8
    return-void
.end method

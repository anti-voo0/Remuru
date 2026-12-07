.class public final Landroidx/compose/foundation/lazy/q0;
.super Ljava/lang/Object;
.source "LazyListMeasuredItem.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/x;
.implements Landroidx/compose/foundation/lazy/layout/j1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyListMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasuredItem.kt\nandroidx/compose/foundation/lazy/LazyListMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,268:1\n264#1:292\n264#1:299\n35#2,5:269\n71#2,3:274\n75#2:287\n109#3,5:277\n109#3,5:282\n97#3,4:295\n32#4:288\n32#4:290\n32#4:293\n32#4:300\n32#4:302\n80#5:289\n80#5:291\n80#5:294\n80#5:301\n80#5:303\n*S KotlinDebug\n*F\n+ 1 LazyListMeasuredItem.kt\nandroidx/compose/foundation/lazy/LazyListMeasuredItem\n*L\n187#1:292\n233#1:299\n97#1:269,5\n129#1:274,3\n129#1:287\n133#1:277,5\n142#1:282,5\n195#1:295,4\n164#1:288\n166#1:290\n187#1:293\n233#1:300\n264#1:302\n164#1:289\n166#1:291\n187#1:294\n233#1:301\n264#1:303\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u00082\n\u0002\u0010\u0015\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0091\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0008\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\u000c\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ(\u0010!\u001a\u00020\u0014*\u00020\u00142\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001fH\u0082\u0008\u00a2\u0006\u0004\u0008!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008#\u0010$J/\u0010*\u001a\u00020)2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008*\u0010+J%\u0010,\u001a\u00020)2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010\'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u0010/\u001a\u00020)2\u0006\u0010.\u001a\u00020\u0003\u00a2\u0006\u0004\u0008/\u00100J\u0017\u00101\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u00081\u00102J\u001d\u00105\u001a\u00020)2\u0006\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u0008\u00a2\u0006\u0004\u00085\u00106J\u001d\u0010:\u001a\u00020)2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0008\u00a2\u0006\u0004\u0008:\u0010;R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008<\u0010=\u001a\u0004\u0008>\u0010?R\u001a\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u001a\u0010\t\u001a\u00020\u00088\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008B\u0010C\u001a\u0004\u0008D\u0010ER\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010HR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010IR\u0014\u0010\u0010\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010CR\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010=R\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010=R\u0014\u0010\u0013\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010=R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008#\u0010O\u001a\u0004\u0008P\u0010QR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00081\u0010O\u001a\u0004\u0008R\u0010QR\u001a\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008U\u0010N\u001a\u0004\u0008J\u0010VR$\u0010Y\u001a\u00020\u00032\u0006\u0010W\u001a\u00020\u00038\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008:\u0010=\u001a\u0004\u0008X\u0010?R\u001a\u0010Z\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008,\u0010=\u001a\u0004\u0008L\u0010?R\u001a\u0010[\u001a\u00020\u00038\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008/\u0010=\u001a\u0004\u0008@\u0010?R\u001a\u0010]\u001a\u00020\u00038\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\\\u0010=\u001a\u0004\u0008<\u0010?R\u001a\u0010_\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008^\u0010=\u001a\u0004\u0008M\u0010?R\u0017\u0010a\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008`\u0010=\u001a\u0004\u0008K\u0010?R\"\u0010d\u001a\u00020\u00088\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010C\u001a\u0004\u0008F\u0010E\"\u0004\u0008B\u0010cR\u0016\u0010.\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008e\u0010=R\u0016\u0010g\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008f\u0010=R\u0016\u0010i\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010=R\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008k\u0010lR\u0018\u0010o\u001a\u00020\u0003*\u00020\u00148BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010nR\u0018\u0010q\u001a\u00020\u0003*\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010pR\u0014\u0010s\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008r\u0010?\u00a8\u0006t"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/q0;",
        "Landroidx/compose/foundation/lazy/x;",
        "Landroidx/compose/foundation/lazy/layout/j1;",
        "",
        "index",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "placeables",
        "",
        "isVertical",
        "Landroidx/compose/ui/e$b;",
        "horizontalAlignment",
        "Landroidx/compose/ui/e$c;",
        "verticalAlignment",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "reverseLayout",
        "beforeContentPadding",
        "afterContentPadding",
        "spacing",
        "Landroidx/compose/ui/unit/r;",
        "visualOffset",
        "",
        "key",
        "contentType",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "animator",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "<init>",
        "(ILjava/util/List;ZLandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Lkotlin/Function1;",
        "mainAxisMap",
        "i",
        "(JLkotlin/jvm/functions/Function1;)J",
        "o",
        "(I)Ljava/lang/Object;",
        "mainAxisOffset",
        "crossAxisOffset",
        "layoutWidth",
        "layoutHeight",
        "",
        "k",
        "(IIII)V",
        "t",
        "(III)V",
        "mainAxisLayoutSize",
        "u",
        "(I)V",
        "p",
        "(I)J",
        "delta",
        "updateAnimations",
        "c",
        "(IZ)V",
        "Landroidx/compose/ui/layout/t2$a;",
        "scope",
        "isLookingAhead",
        "s",
        "(Landroidx/compose/ui/layout/t2$a;Z)V",
        "d",
        "I",
        "getIndex",
        "()I",
        "e",
        "Ljava/util/List;",
        "f",
        "Z",
        "h",
        "()Z",
        "g",
        "Landroidx/compose/ui/e$b;",
        "Landroidx/compose/ui/e$c;",
        "Landroidx/compose/ui/unit/x;",
        "j",
        "l",
        "m",
        "n",
        "J",
        "Ljava/lang/Object;",
        "getKey",
        "()Ljava/lang/Object;",
        "getContentType",
        "q",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "r",
        "()J",
        "value",
        "b",
        "offset",
        "size",
        "lane",
        "v",
        "span",
        "w",
        "mainAxisSizeWithSpacings",
        "x",
        "crossAxisSize",
        "y",
        "(Z)V",
        "nonScrollableItem",
        "z",
        "A",
        "minMainAxisOffset",
        "B",
        "maxMainAxisOffset",
        "",
        "C",
        "[I",
        "placeableOffsets",
        "(J)I",
        "mainAxis",
        "(Landroidx/compose/ui/layout/t2;)I",
        "mainAxisSize",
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
        "SMAP\nLazyListMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasuredItem.kt\nandroidx/compose/foundation/lazy/LazyListMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,268:1\n264#1:292\n264#1:299\n35#2,5:269\n71#2,3:274\n75#2:287\n109#3,5:277\n109#3,5:282\n97#3,4:295\n32#4:288\n32#4:290\n32#4:293\n32#4:300\n32#4:302\n80#5:289\n80#5:291\n80#5:294\n80#5:301\n80#5:303\n*S KotlinDebug\n*F\n+ 1 LazyListMeasuredItem.kt\nandroidx/compose/foundation/lazy/LazyListMeasuredItem\n*L\n187#1:292\n233#1:299\n97#1:269,5\n129#1:274,3\n129#1:287\n133#1:277,5\n142#1:282,5\n195#1:295,4\n164#1:288\n166#1:290\n187#1:293\n233#1:300\n264#1:302\n164#1:289\n166#1:291\n187#1:294\n233#1:301\n264#1:303\n*E\n"
    }
.end annotation


# static fields
.field public static final D:I = 0x8


# instance fields
.field private A:I

.field private B:I

.field private final C:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:I

.field private final e:Ljava/util/List;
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

.field private final f:Z

.field private final g:Landroidx/compose/ui/e$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Landroidx/compose/ui/e$c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Z

.field private final k:I

.field private final l:I

.field private final m:I

.field private final n:J

.field private final o:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final q:Landroidx/compose/foundation/lazy/layout/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:J

.field private s:I

.field private final t:I

.field private final u:I

.field private final v:I

.field private final w:I

.field private final x:I

.field private y:Z

.field private z:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(ILjava/util/List;ZLandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/t2;",
            ">;Z",
            "Landroidx/compose/ui/e$b;",
            "Landroidx/compose/ui/e$c;",
            "Landroidx/compose/ui/unit/x;",
            "ZIIIJ",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;J)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/foundation/lazy/q0;->d:I

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/lazy/q0;->e:Ljava/util/List;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    .line 6
    iput-object p4, p0, Landroidx/compose/foundation/lazy/q0;->g:Landroidx/compose/ui/e$b;

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/lazy/q0;->h:Landroidx/compose/ui/e$c;

    .line 8
    iput-object p6, p0, Landroidx/compose/foundation/lazy/q0;->i:Landroidx/compose/ui/unit/x;

    .line 9
    iput-boolean p7, p0, Landroidx/compose/foundation/lazy/q0;->j:Z

    .line 10
    iput p8, p0, Landroidx/compose/foundation/lazy/q0;->k:I

    .line 11
    iput p9, p0, Landroidx/compose/foundation/lazy/q0;->l:I

    .line 12
    iput p10, p0, Landroidx/compose/foundation/lazy/q0;->m:I

    .line 13
    iput-wide p11, p0, Landroidx/compose/foundation/lazy/q0;->n:J

    .line 14
    iput-object p13, p0, Landroidx/compose/foundation/lazy/q0;->o:Ljava/lang/Object;

    .line 15
    iput-object p14, p0, Landroidx/compose/foundation/lazy/q0;->p:Ljava/lang/Object;

    move-object/from16 p1, p15

    .line 16
    iput-object p1, p0, Landroidx/compose/foundation/lazy/q0;->q:Landroidx/compose/foundation/lazy/layout/k0;

    move-wide/from16 p3, p16

    .line 17
    iput-wide p3, p0, Landroidx/compose/foundation/lazy/q0;->r:J

    const/4 p1, 0x1

    .line 18
    iput p1, p0, Landroidx/compose/foundation/lazy/q0;->v:I

    const/high16 p1, -0x80000000

    .line 19
    iput p1, p0, Landroidx/compose/foundation/lazy/q0;->z:I

    .line 20
    move-object p1, p2

    check-cast p1, Ljava/util/Collection;

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    const/4 p3, 0x0

    move p4, p3

    move p5, p4

    move p6, p5

    :goto_0
    if-ge p4, p1, :cond_2

    .line 21
    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p7

    .line 22
    check-cast p7, Landroidx/compose/ui/layout/t2;

    .line 23
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    if-eqz v0, :cond_0

    .line 24
    invoke-virtual {p7}, Landroidx/compose/ui/layout/t2;->t1()I

    move-result v0

    goto :goto_1

    :cond_0
    invoke-virtual {p7}, Landroidx/compose/ui/layout/t2;->w1()I

    move-result v0

    :goto_1
    add-int/2addr p5, v0

    .line 25
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    if-nez v0, :cond_1

    .line 26
    invoke-virtual {p7}, Landroidx/compose/ui/layout/t2;->t1()I

    move-result p7

    goto :goto_2

    :cond_1
    invoke-virtual {p7}, Landroidx/compose/ui/layout/t2;->w1()I

    move-result p7

    :goto_2
    invoke-static {p6, p7}, Ljava/lang/Math;->max(II)I

    move-result p6

    add-int/lit8 p4, p4, 0x1

    goto :goto_0

    .line 27
    :cond_2
    iput p5, p0, Landroidx/compose/foundation/lazy/q0;->t:I

    .line 28
    iget p1, p0, Landroidx/compose/foundation/lazy/q0;->m:I

    add-int/2addr p5, p1

    if-gez p5, :cond_3

    goto :goto_3

    :cond_3
    move p3, p5

    :goto_3
    iput p3, p0, Landroidx/compose/foundation/lazy/q0;->w:I

    .line 29
    iput p6, p0, Landroidx/compose/foundation/lazy/q0;->x:I

    .line 30
    iget-object p1, p0, Landroidx/compose/foundation/lazy/q0;->e:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    mul-int/lit8 p1, p1, 0x2

    new-array p1, p1, [I

    iput-object p1, p0, Landroidx/compose/foundation/lazy/q0;->C:[I

    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;ZLandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p17}, Landroidx/compose/foundation/lazy/q0;-><init>(ILjava/util/List;ZLandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;J)V

    return-void
.end method

.method private final i(JLkotlin/jvm/functions/Function1;)J
    .locals 6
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
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    .line 3
    const-wide v1, 0xffffffffL

    .line 8
    const/16 v3, 0x20

    .line 10
    if-eqz v0, :cond_0

    .line 12
    shr-long v4, p1, v3

    .line 14
    long-to-int v0, v4

    .line 15
    and-long/2addr p1, v1

    .line 16
    long-to-int p1, p1

    .line 17
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Number;

    .line 27
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 30
    move-result p1

    .line 31
    int-to-long p2, v0

    .line 32
    :goto_0
    shl-long/2addr p2, v3

    .line 33
    int-to-long v3, p1

    .line 34
    and-long v0, v3, v1

    .line 36
    or-long p1, p2, v0

    .line 38
    return-wide p1

    .line 39
    :cond_0
    shr-long v4, p1, v3

    .line 41
    long-to-int v0, v4

    .line 42
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v0

    .line 46
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    move-result-object p3

    .line 50
    check-cast p3, Ljava/lang/Number;

    .line 52
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 55
    move-result p3

    .line 56
    and-long/2addr p1, v1

    .line 57
    long-to-int p1, p1

    .line 58
    int-to-long p2, p3

    .line 59
    goto :goto_0
.end method

.method private final q(J)I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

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

.method private final r(Landroidx/compose/ui/layout/t2;)I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q0;->e:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/q0;->s:I

    .line 3
    return v0
.end method

.method public final c(IZ)V
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/q0;->y:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto/16 :goto_4

    .line 7
    :cond_0
    iget v0, p0, Landroidx/compose/foundation/lazy/q0;->s:I

    .line 9
    add-int/2addr v0, p1

    .line 10
    iput v0, p0, Landroidx/compose/foundation/lazy/q0;->s:I

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q0;->C:[I

    .line 14
    array-length v0, v0

    .line 15
    const/4 v1, 0x0

    .line 16
    move v2, v1

    .line 17
    :goto_0
    if-ge v2, v0, :cond_4

    .line 19
    and-int/lit8 v3, v2, 0x1

    .line 21
    iget-boolean v4, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    .line 23
    if-eqz v4, :cond_1

    .line 25
    if-nez v3, :cond_2

    .line 27
    :cond_1
    if-nez v4, :cond_3

    .line 29
    if-nez v3, :cond_3

    .line 31
    :cond_2
    iget-object v3, p0, Landroidx/compose/foundation/lazy/q0;->C:[I

    .line 33
    aget v4, v3, v2

    .line 35
    add-int/2addr v4, p1

    .line 36
    aput v4, v3, v2

    .line 38
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_4
    if-eqz p2, :cond_7

    .line 43
    iget-object p2, p0, Landroidx/compose/foundation/lazy/q0;->e:Ljava/util/List;

    .line 45
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 48
    move-result p2

    .line 49
    :goto_1
    if-ge v1, p2, :cond_7

    .line 51
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q0;->q:Landroidx/compose/foundation/lazy/layout/k0;

    .line 53
    iget-object v2, p0, Landroidx/compose/foundation/lazy/q0;->o:Ljava/lang/Object;

    .line 55
    invoke-virtual {v0, v2, v1}, Landroidx/compose/foundation/lazy/layout/k0;->e(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/f0;

    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_6

    .line 61
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/f0;->x()J

    .line 64
    move-result-wide v2

    .line 65
    iget-boolean v4, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    .line 67
    const-wide v5, 0xffffffffL

    .line 72
    const/16 v7, 0x20

    .line 74
    if-eqz v4, :cond_5

    .line 76
    shr-long v8, v2, v7

    .line 78
    long-to-int v4, v8

    .line 79
    and-long/2addr v2, v5

    .line 80
    long-to-int v2, v2

    .line 81
    add-int/2addr v2, p1

    .line 82
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 89
    move-result v2

    .line 90
    :goto_2
    int-to-long v3, v4

    .line 91
    shl-long/2addr v3, v7

    .line 92
    int-to-long v7, v2

    .line 93
    and-long/2addr v5, v7

    .line 94
    or-long v2, v3, v5

    .line 96
    goto :goto_3

    .line 97
    :cond_5
    shr-long v8, v2, v7

    .line 99
    long-to-int v4, v8

    .line 100
    add-int/2addr v4, p1

    .line 101
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 108
    move-result v4

    .line 109
    and-long/2addr v2, v5

    .line 110
    long-to-int v2, v2

    .line 111
    goto :goto_2

    .line 112
    :goto_3
    invoke-virtual {v0, v2, v3}, Landroidx/compose/foundation/lazy/layout/f0;->O(J)V

    .line 115
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 117
    goto :goto_1

    .line 118
    :cond_7
    :goto_4
    return-void
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/q0;->v:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/q0;->u:I

    .line 3
    return v0
.end method

.method public f(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/q0;->y:Z

    .line 3
    return-void
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/q0;->y:Z

    .line 3
    return v0
.end method

.method public getContentType()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q0;->p:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public getIndex()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/q0;->d:I

    .line 3
    return v0
.end method

.method public getKey()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q0;->o:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    .line 3
    return v0
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/q0;->r:J

    .line 3
    return-wide v0
.end method

.method public k(IIII)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p3, p4}, Landroidx/compose/foundation/lazy/q0;->t(III)V

    .line 4
    return-void
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/q0;->x:I

    .line 3
    return v0
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/q0;->t:I

    .line 3
    return v0
.end method

.method public n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/q0;->w:I

    .line 3
    return v0
.end method

.method public o(I)Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q0;->e:Ljava/util/List;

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
    .locals 6

    .prologue
    .line 1
    const-wide v0, 0xffffffffL

    .line 6
    const/16 v2, 0x20

    .line 8
    if-nez p1, :cond_1

    .line 10
    iget-object v3, p0, Landroidx/compose/foundation/lazy/q0;->e:Ljava/util/List;

    .line 12
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 15
    move-result v3

    .line 16
    if-nez v3, :cond_1

    .line 18
    iget-boolean p1, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz p1, :cond_0

    .line 23
    iget p1, p0, Landroidx/compose/foundation/lazy/q0;->s:I

    .line 25
    int-to-long v3, v3

    .line 26
    shl-long v2, v3, v2

    .line 28
    int-to-long v4, p1

    .line 29
    and-long/2addr v0, v4

    .line 30
    or-long/2addr v0, v2

    .line 31
    return-wide v0

    .line 32
    :cond_0
    iget p1, p0, Landroidx/compose/foundation/lazy/q0;->s:I

    .line 34
    int-to-long v4, p1

    .line 35
    shl-long/2addr v4, v2

    .line 36
    int-to-long v2, v3

    .line 37
    and-long/2addr v0, v2

    .line 38
    or-long/2addr v0, v4

    .line 39
    return-wide v0

    .line 40
    :cond_1
    iget-object v3, p0, Landroidx/compose/foundation/lazy/q0;->C:[I

    .line 42
    mul-int/lit8 p1, p1, 0x2

    .line 44
    aget v4, v3, p1

    .line 46
    add-int/lit8 p1, p1, 0x1

    .line 48
    aget p1, v3, p1

    .line 50
    int-to-long v3, v4

    .line 51
    shl-long v2, v3, v2

    .line 53
    int-to-long v4, p1

    .line 54
    and-long/2addr v0, v4

    .line 55
    or-long/2addr v0, v2

    .line 56
    return-wide v0
.end method

.method public final s(Landroidx/compose/ui/layout/t2$a;Z)V
    .locals 13
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/q0;->z:I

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q0;->e:Ljava/util/List;

    .line 20
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 23
    move-result v0

    .line 24
    :goto_1
    if-ge v2, v0, :cond_e

    .line 26
    iget-object v1, p0, Landroidx/compose/foundation/lazy/q0;->e:Ljava/util/List;

    .line 28
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    move-object v4, v1

    .line 33
    check-cast v4, Landroidx/compose/ui/layout/t2;

    .line 35
    iget v1, p0, Landroidx/compose/foundation/lazy/q0;->A:I

    .line 37
    invoke-direct {p0, v4}, Landroidx/compose/foundation/lazy/q0;->r(Landroidx/compose/ui/layout/t2;)I

    .line 40
    move-result v3

    .line 41
    sub-int/2addr v1, v3

    .line 42
    iget v3, p0, Landroidx/compose/foundation/lazy/q0;->B:I

    .line 44
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/lazy/q0;->p(I)J

    .line 47
    move-result-wide v5

    .line 48
    iget-object v7, p0, Landroidx/compose/foundation/lazy/q0;->q:Landroidx/compose/foundation/lazy/layout/k0;

    .line 50
    iget-object v8, p0, Landroidx/compose/foundation/lazy/q0;->o:Ljava/lang/Object;

    .line 52
    invoke-virtual {v7, v8, v2}, Landroidx/compose/foundation/lazy/layout/k0;->e(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/f0;

    .line 55
    move-result-object v7

    .line 56
    if-eqz v7, :cond_7

    .line 58
    if-eqz p2, :cond_2

    .line 60
    invoke-virtual {v7, v5, v6}, Landroidx/compose/foundation/lazy/layout/f0;->K(J)V

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/layout/f0;->u()J

    .line 67
    move-result-wide v8

    .line 68
    sget-object v10, Landroidx/compose/foundation/lazy/layout/f0;->s:Landroidx/compose/foundation/lazy/layout/f0$a;

    .line 70
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    invoke-static {}, Landroidx/compose/foundation/lazy/layout/f0;->c()J

    .line 76
    move-result-wide v10

    .line 77
    invoke-static {v8, v9, v10, v11}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 80
    move-result v8

    .line 81
    if-nez v8, :cond_3

    .line 83
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/layout/f0;->u()J

    .line 86
    move-result-wide v5

    .line 87
    :cond_3
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/layout/f0;->v()J

    .line 90
    move-result-wide v8

    .line 91
    invoke-static {v5, v6, v8, v9}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 94
    move-result-wide v8

    .line 95
    invoke-direct {p0, v5, v6}, Landroidx/compose/foundation/lazy/q0;->q(J)I

    .line 98
    move-result v10

    .line 99
    if-gt v10, v1, :cond_4

    .line 101
    invoke-direct {p0, v8, v9}, Landroidx/compose/foundation/lazy/q0;->q(J)I

    .line 104
    move-result v10

    .line 105
    if-le v10, v1, :cond_5

    .line 107
    :cond_4
    invoke-direct {p0, v5, v6}, Landroidx/compose/foundation/lazy/q0;->q(J)I

    .line 110
    move-result v1

    .line 111
    if-lt v1, v3, :cond_6

    .line 113
    invoke-direct {p0, v8, v9}, Landroidx/compose/foundation/lazy/q0;->q(J)I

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
    :goto_2
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/layout/f0;->t()Landroidx/compose/ui/graphics/layer/c;

    .line 126
    move-result-object v1

    .line 127
    goto :goto_3

    .line 128
    :cond_7
    const/4 v1, 0x0

    .line 129
    :goto_3
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/q0;->j:Z

    .line 131
    if-eqz v3, :cond_9

    .line 133
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    .line 135
    const-wide v8, 0xffffffffL

    .line 140
    const/16 v10, 0x20

    .line 142
    if-eqz v3, :cond_8

    .line 144
    shr-long v11, v5, v10

    .line 146
    long-to-int v3, v11

    .line 147
    and-long/2addr v5, v8

    .line 148
    long-to-int v5, v5

    .line 149
    iget v6, p0, Landroidx/compose/foundation/lazy/q0;->z:I

    .line 151
    sub-int/2addr v6, v5

    .line 152
    invoke-direct {p0, v4}, Landroidx/compose/foundation/lazy/q0;->r(Landroidx/compose/ui/layout/t2;)I

    .line 155
    move-result v5

    .line 156
    sub-int/2addr v6, v5

    .line 157
    int-to-long v11, v3

    .line 158
    shl-long v10, v11, v10

    .line 160
    int-to-long v5, v6

    .line 161
    and-long/2addr v5, v8

    .line 162
    or-long/2addr v5, v10

    .line 163
    goto :goto_4

    .line 164
    :cond_8
    shr-long v11, v5, v10

    .line 166
    long-to-int v3, v11

    .line 167
    iget v11, p0, Landroidx/compose/foundation/lazy/q0;->z:I

    .line 169
    sub-int/2addr v11, v3

    .line 170
    invoke-direct {p0, v4}, Landroidx/compose/foundation/lazy/q0;->r(Landroidx/compose/ui/layout/t2;)I

    .line 173
    move-result v3

    .line 174
    sub-int/2addr v11, v3

    .line 175
    and-long/2addr v5, v8

    .line 176
    long-to-int v3, v5

    .line 177
    int-to-long v5, v11

    .line 178
    shl-long/2addr v5, v10

    .line 179
    int-to-long v10, v3

    .line 180
    and-long/2addr v8, v10

    .line 181
    or-long/2addr v5, v8

    .line 182
    :cond_9
    :goto_4
    iget-wide v8, p0, Landroidx/compose/foundation/lazy/q0;->n:J

    .line 184
    invoke-static {v5, v6, v8, v9}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 187
    move-result-wide v5

    .line 188
    if-nez p2, :cond_a

    .line 190
    if-eqz v7, :cond_a

    .line 192
    invoke-virtual {v7, v5, v6}, Landroidx/compose/foundation/lazy/layout/f0;->J(J)V

    .line 195
    :cond_a
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    .line 197
    if-eqz v3, :cond_c

    .line 199
    if-eqz v1, :cond_b

    .line 201
    const/4 v9, 0x4

    .line 202
    const/4 v10, 0x0

    .line 203
    const/4 v8, 0x0

    .line 204
    move-object v3, p1

    .line 205
    move-object v7, v1

    .line 206
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/layout/t2$a;->P0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;FILjava/lang/Object;)V

    .line 209
    goto :goto_5

    .line 210
    :cond_b
    move-object v3, p1

    .line 211
    const/4 v9, 0x6

    .line 212
    const/4 v10, 0x0

    .line 213
    const/4 v7, 0x0

    .line 214
    const/4 v8, 0x0

    .line 215
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/layout/t2$a;->M0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 218
    goto :goto_5

    .line 219
    :cond_c
    move-object v3, p1

    .line 220
    move-object v7, v1

    .line 221
    if-eqz v7, :cond_d

    .line 223
    const/4 v9, 0x4

    .line 224
    const/4 v10, 0x0

    .line 225
    const/4 v8, 0x0

    .line 226
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/layout/t2$a;->z0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;FILjava/lang/Object;)V

    .line 229
    goto :goto_5

    .line 230
    :cond_d
    const/4 v9, 0x6

    .line 231
    const/4 v10, 0x0

    .line 232
    const/4 v7, 0x0

    .line 233
    const/4 v8, 0x0

    .line 234
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/layout/t2$a;->y0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 237
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 239
    move-object p1, v3

    .line 240
    goto/16 :goto_1

    .line 242
    :cond_e
    return-void
.end method

.method public final t(III)V
    .locals 9

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/lazy/q0;->s:I

    .line 3
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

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
    iput v0, p0, Landroidx/compose/foundation/lazy/q0;->z:I

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q0;->e:Ljava/util/List;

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
    iget-boolean v5, p0, Landroidx/compose/foundation/lazy/q0;->f:Z

    .line 34
    if-eqz v5, :cond_2

    .line 36
    iget-object v5, p0, Landroidx/compose/foundation/lazy/q0;->C:[I

    .line 38
    iget-object v6, p0, Landroidx/compose/foundation/lazy/q0;->g:Landroidx/compose/ui/e$b;

    .line 40
    if-eqz v6, :cond_1

    .line 42
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 45
    move-result v7

    .line 46
    iget-object v8, p0, Landroidx/compose/foundation/lazy/q0;->i:Landroidx/compose/ui/unit/x;

    .line 48
    invoke-interface {v6, v7, p2, v8}, Landroidx/compose/ui/e$b;->a(IILandroidx/compose/ui/unit/x;)I

    .line 51
    move-result v6

    .line 52
    aput v6, v5, v4

    .line 54
    iget-object v5, p0, Landroidx/compose/foundation/lazy/q0;->C:[I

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
    const-string p1, "null horizontalAlignment when isVertical == true"

    .line 69
    invoke-static {p1}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 72
    move-result-object p1

    .line 73
    throw p1

    .line 74
    :cond_2
    iget-object v5, p0, Landroidx/compose/foundation/lazy/q0;->C:[I

    .line 76
    aput p1, v5, v4

    .line 78
    add-int/lit8 v4, v4, 0x1

    .line 80
    iget-object v6, p0, Landroidx/compose/foundation/lazy/q0;->h:Landroidx/compose/ui/e$c;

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
    const-string p1, "null verticalAlignment when isVertical == false"

    .line 104
    invoke-static {p1}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 107
    move-result-object p1

    .line 108
    throw p1

    .line 109
    :cond_4
    iget p1, p0, Landroidx/compose/foundation/lazy/q0;->k:I

    .line 111
    neg-int p1, p1

    .line 112
    iput p1, p0, Landroidx/compose/foundation/lazy/q0;->A:I

    .line 114
    iget p1, p0, Landroidx/compose/foundation/lazy/q0;->z:I

    .line 116
    iget p2, p0, Landroidx/compose/foundation/lazy/q0;->l:I

    .line 118
    add-int/2addr p1, p2

    .line 119
    iput p1, p0, Landroidx/compose/foundation/lazy/q0;->B:I

    .line 121
    return-void
.end method

.method public final u(I)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/lazy/q0;->z:I

    .line 3
    iget v0, p0, Landroidx/compose/foundation/lazy/q0;->l:I

    .line 5
    add-int/2addr p1, v0

    .line 6
    iput p1, p0, Landroidx/compose/foundation/lazy/q0;->B:I

    .line 8
    return-void
.end method

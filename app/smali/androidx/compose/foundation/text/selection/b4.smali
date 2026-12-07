.class public final Landroidx/compose/foundation/text/selection/b4;
.super Ljava/lang/Object;
.source "SelectionRegistrarImpl.kt"

# interfaces
.implements Landroidx/compose/foundation/text/selection/w3;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/selection/b4$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionRegistrarImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionRegistrarImpl.kt\nandroidx/compose/foundation/text/selection/SelectionRegistrarImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,300:1\n85#2:301\n117#2,2:302\n97#3,4:304\n97#3,4:308\n65#4:312\n69#4:317\n65#4:326\n69#4:331\n65#4:340\n69#4:343\n60#5:313\n85#5:316\n70#5:318\n90#5:321\n53#5,3:323\n60#5:327\n85#5:330\n70#5:332\n90#5:335\n53#5,3:337\n60#5:341\n70#5:344\n23#6:314\n23#6:319\n23#6:328\n23#6:333\n23#6:342\n23#6:345\n54#7:315\n59#7:320\n54#7:329\n59#7:334\n30#8:322\n30#8:336\n*S KotlinDebug\n*F\n+ 1 SelectionRegistrarImpl.kt\nandroidx/compose/foundation/text/selection/SelectionRegistrarImpl\n*L\n102#1:301\n102#1:302,2\n105#1:304,4\n108#1:308,4\n154#1:312\n155#1:317\n167#1:326\n168#1:331\n195#1:340\n197#1:343\n154#1:313\n154#1:316\n155#1:318\n155#1:321\n153#1:323,3\n167#1:327\n167#1:330\n168#1:332\n168#1:335\n166#1:337,3\n195#1:341\n197#1:344\n154#1:314\n155#1:319\n167#1:328\n168#1:333\n195#1:342\n197#1:345\n154#1:315\n155#1:320\n167#1:329\n168#1:334\n153#1:322\n166#1:336\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0012\n\u0002\u0010!\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0001\u0018\u0000 t2\u00020\u0001:\u0001\u0016B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0005J/\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008 \u0010!J?\u0010%\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\'\u0010\u0006J\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008(\u0010\u0005R\"\u0010.\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u0010)\u001a\u0004\u0008*\u0010+\"\u0004\u0008,\u0010-R\u001a\u00101\u001a\u0008\u0012\u0004\u0012\u00020\u00070/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u00100R\u001a\u00104\u001a\u0008\u0012\u0004\u0012\u00020\u0007028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u00103R\u001a\u00109\u001a\u000605j\u0002`68\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R0\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010:8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008(\u0010;\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?RB\u0010G\u001a\"\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b\u0018\u00010A8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010B\u001a\u0004\u0008C\u0010D\"\u0004\u0008E\u0010FR6\u0010N\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010H8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010I\u001a\u0004\u0008J\u0010K\"\u0004\u0008L\u0010MRN\u0010U\u001a.\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c\u0018\u00010O8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008 \u0010P\u001a\u0004\u0008Q\u0010R\"\u0004\u0008S\u0010TR*\u0010]\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010V8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008W\u0010X\u001a\u0004\u0008Y\u0010Z\"\u0004\u0008[\u0010\\R0\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010:8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008^\u0010;\u001a\u0004\u0008_\u0010=\"\u0004\u0008`\u0010?R0\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010:8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010;\u001a\u0004\u0008c\u0010=\"\u0004\u0008d\u0010?R7\u0010n\u001a\u0008\u0012\u0004\u0012\u00020g0f2\u000c\u0010h\u001a\u0008\u0012\u0004\u0012\u00020g0f8V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008i\u0010j\u001a\u0004\u00087\u0010k\"\u0004\u0008l\u0010mR\u001a\u0010q\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00128@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008o\u0010pR\u001a\u0010s\u001a\u0008\u0012\u0004\u0012\u00020\u00070f8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008r\u0010k\u00a8\u0006u"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/b4;",
        "Landroidx/compose/foundation/text/selection/w3;",
        "",
        "initialIncrementId",
        "<init>",
        "(J)V",
        "()V",
        "Landroidx/compose/foundation/text/selection/t0;",
        "selectable",
        "h",
        "(Landroidx/compose/foundation/text/selection/t0;)Landroidx/compose/foundation/text/selection/t0;",
        "",
        "b",
        "(Landroidx/compose/foundation/text/selection/t0;)V",
        "e",
        "()J",
        "Landroidx/compose/ui/layout/j0;",
        "containerLayoutCoordinates",
        "",
        "K",
        "(Landroidx/compose/ui/layout/j0;)Ljava/util/List;",
        "selectableId",
        "a",
        "layoutCoordinates",
        "Lo0/g;",
        "startPosition",
        "Landroidx/compose/foundation/text/selection/c1;",
        "adjustment",
        "",
        "isInTouchMode",
        "i",
        "(Landroidx/compose/ui/layout/j0;JLandroidx/compose/foundation/text/selection/c1;Z)V",
        "j",
        "(JZ)V",
        "newPosition",
        "previousPosition",
        "isStartHandle",
        "c",
        "(Landroidx/compose/ui/layout/j0;JJZLandroidx/compose/foundation/text/selection/c1;Z)Z",
        "d",
        "g",
        "Z",
        "A",
        "()Z",
        "I",
        "(Z)V",
        "sorted",
        "",
        "Ljava/util/List;",
        "_selectables",
        "Landroidx/collection/h2;",
        "Landroidx/collection/h2;",
        "_selectableMap",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        "Landroidx/compose/foundation/AtomicLong;",
        "f",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        "incrementId",
        "Lkotlin/Function1;",
        "Lkotlin/jvm/functions/Function1;",
        "s",
        "()Lkotlin/jvm/functions/Function1;",
        "C",
        "(Lkotlin/jvm/functions/Function1;)V",
        "onPositionChangeCallback",
        "Lkotlin/Function4;",
        "Lkotlin/jvm/functions/Function4;",
        "x",
        "()Lkotlin/jvm/functions/Function4;",
        "H",
        "(Lkotlin/jvm/functions/Function4;)V",
        "onSelectionUpdateStartCallback",
        "Lkotlin/Function2;",
        "Lkotlin/jvm/functions/Function2;",
        "w",
        "()Lkotlin/jvm/functions/Function2;",
        "G",
        "(Lkotlin/jvm/functions/Function2;)V",
        "onSelectionUpdateSelectAll",
        "Lkotlin/Function6;",
        "Lkotlin/jvm/functions/Function6;",
        "u",
        "()Lkotlin/jvm/functions/Function6;",
        "E",
        "(Lkotlin/jvm/functions/Function6;)V",
        "onSelectionUpdateCallback",
        "Lkotlin/Function0;",
        "k",
        "Lkotlin/jvm/functions/Function0;",
        "v",
        "()Lkotlin/jvm/functions/Function0;",
        "F",
        "(Lkotlin/jvm/functions/Function0;)V",
        "onSelectionUpdateEndCallback",
        "l",
        "t",
        "D",
        "onSelectableChangeCallback",
        "m",
        "r",
        "B",
        "afterSelectableUnsubscribe",
        "Landroidx/collection/e1;",
        "Landroidx/compose/foundation/text/selection/w0;",
        "<set-?>",
        "n",
        "Landroidx/compose/runtime/e5;",
        "()Landroidx/collection/e1;",
        "J",
        "(Landroidx/collection/e1;)V",
        "subselections",
        "z",
        "()Ljava/util/List;",
        "selectables",
        "y",
        "selectableMap",
        "o",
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
        "SMAP\nSelectionRegistrarImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionRegistrarImpl.kt\nandroidx/compose/foundation/text/selection/SelectionRegistrarImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,300:1\n85#2:301\n117#2,2:302\n97#3,4:304\n97#3,4:308\n65#4:312\n69#4:317\n65#4:326\n69#4:331\n65#4:340\n69#4:343\n60#5:313\n85#5:316\n70#5:318\n90#5:321\n53#5,3:323\n60#5:327\n85#5:330\n70#5:332\n90#5:335\n53#5,3:337\n60#5:341\n70#5:344\n23#6:314\n23#6:319\n23#6:328\n23#6:333\n23#6:342\n23#6:345\n54#7:315\n59#7:320\n54#7:329\n59#7:334\n30#8:322\n30#8:336\n*S KotlinDebug\n*F\n+ 1 SelectionRegistrarImpl.kt\nandroidx/compose/foundation/text/selection/SelectionRegistrarImpl\n*L\n102#1:301\n102#1:302,2\n105#1:304,4\n108#1:308,4\n154#1:312\n155#1:317\n167#1:326\n168#1:331\n195#1:340\n197#1:343\n154#1:313\n154#1:316\n155#1:318\n155#1:321\n153#1:323,3\n167#1:327\n167#1:330\n168#1:332\n168#1:335\n166#1:337,3\n195#1:341\n197#1:344\n154#1:314\n155#1:319\n167#1:328\n168#1:333\n195#1:342\n197#1:345\n154#1:315\n155#1:320\n167#1:329\n168#1:334\n153#1:322\n166#1:336\n*E\n"
    }
.end annotation


# static fields
.field public static final o:Landroidx/compose/foundation/text/selection/b4$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final p:I = 0x8

.field private static final q:Landroidx/compose/runtime/saveable/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/foundation/text/selection/b4;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private c:Z

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/text/selection/t0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/collection/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/h2<",
            "Landroidx/compose/foundation/text/selection/t0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Ljava/util/concurrent/atomic/AtomicLong;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Lkotlin/jvm/functions/Function4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Landroidx/compose/ui/layout/j0;",
            "-",
            "Lo0/g;",
            "-",
            "Landroidx/compose/foundation/text/selection/c1;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Lkotlin/jvm/functions/Function6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function6<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Landroidx/compose/ui/layout/j0;",
            "-",
            "Lo0/g;",
            "-",
            "Lo0/g;",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Landroidx/compose/foundation/text/selection/c1;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private l:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private m:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final n:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/b4$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/selection/b4;->o:Landroidx/compose/foundation/text/selection/b4$a;

    .line 8
    new-instance v0, Landroidx/compose/foundation/text/selection/x3;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/foundation/text/selection/y3;

    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/compose/foundation/text/selection/b4;->q:Landroidx/compose/runtime/saveable/d0;

    .line 24
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    const-wide/16 v0, 0x1

    .line 6
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/selection/b4;-><init>(J)V

    return-void
.end method

.method private constructor <init>(J)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->d:Ljava/util/List;

    .line 3
    invoke-static {}, Landroidx/collection/f1;->j()Landroidx/collection/h2;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->e:Landroidx/collection/h2;

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {v0, p1, p2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 5
    invoke-static {}, Landroidx/collection/f1;->c()Landroidx/collection/e1;

    move-result-object p1

    const/4 p2, 0x0

    const/4 v0, 0x2

    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/text/selection/b4;->n:Landroidx/compose/runtime/e5;

    return-void
.end method

.method private static final L(Landroidx/compose/ui/layout/j0;Landroidx/compose/foundation/text/selection/t0;Landroidx/compose/foundation/text/selection/t0;)I
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-interface/range {p1 .. p1}, Landroidx/compose/foundation/text/selection/t0;->O()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface/range {p2 .. p2}, Landroidx/compose/foundation/text/selection/t0;->O()Landroidx/compose/ui/layout/j0;

    .line 10
    move-result-object v2

    .line 11
    const-wide v3, 0xffffffffL

    .line 16
    const/16 v5, 0x20

    .line 18
    if-eqz v1, :cond_0

    .line 20
    sget-object v6, Lo0/g;->b:Lo0/g$a;

    .line 22
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Lo0/g;->c()J

    .line 28
    move-result-wide v6

    .line 29
    invoke-interface {v0, v1, v6, v7}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 32
    move-result-wide v6

    .line 33
    shr-long v8, v6, v5

    .line 35
    long-to-int v8, v8

    .line 36
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    move-result v8

    .line 40
    invoke-interface {v1}, Landroidx/compose/ui/layout/j0;->b()J

    .line 43
    move-result-wide v9

    .line 44
    shr-long/2addr v9, v5

    .line 45
    long-to-int v9, v9

    .line 46
    int-to-float v9, v9

    .line 47
    add-float/2addr v8, v9

    .line 48
    and-long v9, v6, v3

    .line 50
    long-to-int v9, v9

    .line 51
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 54
    move-result v9

    .line 55
    invoke-interface {v1}, Landroidx/compose/ui/layout/j0;->b()J

    .line 58
    move-result-wide v10

    .line 59
    and-long/2addr v10, v3

    .line 60
    long-to-int v1, v10

    .line 61
    int-to-float v1, v1

    .line 62
    add-float/2addr v9, v1

    .line 63
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 66
    move-result v1

    .line 67
    int-to-long v10, v1

    .line 68
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 71
    move-result v1

    .line 72
    int-to-long v8, v1

    .line 73
    shl-long/2addr v10, v5

    .line 74
    and-long/2addr v8, v3

    .line 75
    or-long/2addr v8, v10

    .line 76
    :goto_0
    move-wide v10, v6

    .line 77
    move-wide v12, v8

    .line 78
    goto :goto_1

    .line 79
    :cond_0
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 81
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    invoke-static {}, Lo0/g;->c()J

    .line 87
    move-result-wide v6

    .line 88
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    invoke-static {}, Lo0/g;->c()J

    .line 94
    move-result-wide v8

    .line 95
    goto :goto_0

    .line 96
    :goto_1
    if-eqz v2, :cond_1

    .line 98
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 100
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    invoke-static {}, Lo0/g;->c()J

    .line 106
    move-result-wide v6

    .line 107
    invoke-interface {v0, v2, v6, v7}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 110
    move-result-wide v0

    .line 111
    shr-long v6, v0, v5

    .line 113
    long-to-int v6, v6

    .line 114
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 117
    move-result v6

    .line 118
    invoke-interface {v2}, Landroidx/compose/ui/layout/j0;->b()J

    .line 121
    move-result-wide v7

    .line 122
    shr-long/2addr v7, v5

    .line 123
    long-to-int v7, v7

    .line 124
    int-to-float v7, v7

    .line 125
    add-float/2addr v6, v7

    .line 126
    and-long v7, v0, v3

    .line 128
    long-to-int v7, v7

    .line 129
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 132
    move-result v7

    .line 133
    invoke-interface {v2}, Landroidx/compose/ui/layout/j0;->b()J

    .line 136
    move-result-wide v8

    .line 137
    and-long/2addr v8, v3

    .line 138
    long-to-int v2, v8

    .line 139
    int-to-float v2, v2

    .line 140
    add-float/2addr v7, v2

    .line 141
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 144
    move-result v2

    .line 145
    int-to-long v8, v2

    .line 146
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 149
    move-result v2

    .line 150
    int-to-long v6, v2

    .line 151
    shl-long/2addr v8, v5

    .line 152
    and-long/2addr v6, v3

    .line 153
    or-long/2addr v6, v8

    .line 154
    move-wide v14, v0

    .line 155
    :goto_2
    move-wide/from16 v16, v6

    .line 157
    goto :goto_3

    .line 158
    :cond_1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 160
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    invoke-static {}, Lo0/g;->c()J

    .line 166
    move-result-wide v1

    .line 167
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    invoke-static {}, Lo0/g;->c()J

    .line 173
    move-result-wide v6

    .line 174
    move-wide v14, v1

    .line 175
    goto :goto_2

    .line 176
    :goto_3
    invoke-static/range {v10 .. v17}, Landroidx/compose/foundation/text/selection/c4;->a(JJJJ)Z

    .line 179
    move-result v0

    .line 180
    move-wide v1, v14

    .line 181
    if-eqz v0, :cond_2

    .line 183
    shr-long v3, v10, v5

    .line 185
    long-to-int v0, v3

    .line 186
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 189
    move-result v0

    .line 190
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 193
    move-result-object v0

    .line 194
    shr-long/2addr v1, v5

    .line 195
    long-to-int v1, v1

    .line 196
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 199
    move-result v1

    .line 200
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 203
    move-result-object v1

    .line 204
    invoke-static {v0, v1}, Lkotlin/comparisons/ComparisonsKt;->l(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 207
    move-result v0

    .line 208
    return v0

    .line 209
    :cond_2
    and-long v5, v10, v3

    .line 211
    long-to-int v0, v5

    .line 212
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 215
    move-result v0

    .line 216
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 219
    move-result-object v0

    .line 220
    and-long/2addr v1, v3

    .line 221
    long-to-int v1, v1

    .line 222
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 225
    move-result v1

    .line 226
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 229
    move-result-object v1

    .line 230
    invoke-static {v0, v1}, Lkotlin/comparisons/ComparisonsKt;->l(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 233
    move-result v0

    .line 234
    return v0
.end method

.method private static final M(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static synthetic k(Landroidx/compose/ui/layout/j0;Landroidx/compose/foundation/text/selection/t0;Landroidx/compose/foundation/text/selection/t0;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/b4;->L(Landroidx/compose/ui/layout/j0;Landroidx/compose/foundation/text/selection/t0;Landroidx/compose/foundation/text/selection/t0;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic l(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/b4;->M(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static m(J)Landroidx/compose/foundation/text/selection/b4;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/b4;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/selection/b4;-><init>(J)V

    .line 6
    return-object v0
.end method

.method public static synthetic n(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/selection/b4;)Ljava/lang/Long;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/b4;->o(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/selection/b4;)Ljava/lang/Long;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final o(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/selection/b4;)Ljava/lang/Long;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p1, Landroidx/compose/foundation/text/selection/b4;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 6
    move-result-wide p0

    .line 7
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final p(J)Landroidx/compose/foundation/text/selection/b4;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/b4;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/selection/b4;-><init>(J)V

    .line 6
    return-object v0
.end method

.method public static final synthetic q()Landroidx/compose/runtime/saveable/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/selection/b4;->q:Landroidx/compose/runtime/saveable/d0;

    .line 3
    return-object v0
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/b4;->c:Z

    .line 3
    return v0
.end method

.method public final B(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/b4;->m:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final C(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/b4;->g:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final D(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/b4;->l:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final E(Lkotlin/jvm/functions/Function6;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function6;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function6<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Landroidx/compose/ui/layout/j0;",
            "-",
            "Lo0/g;",
            "-",
            "Lo0/g;",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Landroidx/compose/foundation/text/selection/c1;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/b4;->j:Lkotlin/jvm/functions/Function6;

    .line 3
    return-void
.end method

.method public final F(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/b4;->k:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final G(Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/b4;->i:Lkotlin/jvm/functions/Function2;

    .line 3
    return-void
.end method

.method public final H(Lkotlin/jvm/functions/Function4;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Landroidx/compose/ui/layout/j0;",
            "-",
            "Lo0/g;",
            "-",
            "Landroidx/compose/foundation/text/selection/c1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/b4;->h:Lkotlin/jvm/functions/Function4;

    .line 3
    return-void
.end method

.method public final I(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/selection/b4;->c:Z

    .line 3
    return-void
.end method

.method public J(Landroidx/collection/e1;)V
    .locals 1
    .param p1    # Landroidx/collection/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/e1<",
            "Landroidx/compose/foundation/text/selection/w0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/j0;",
            ")",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/text/selection/t0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/b4;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->d:Ljava/util/List;

    .line 7
    new-instance v1, Landroidx/compose/foundation/text/selection/z3;

    .line 9
    invoke-direct {v1, p1}, Landroidx/compose/foundation/text/selection/z3;-><init>(Landroidx/compose/ui/layout/j0;)V

    .line 12
    new-instance p1, Landroidx/compose/foundation/text/selection/a4;

    .line 14
    invoke-direct {p1, v1}, Landroidx/compose/foundation/text/selection/a4;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 17
    invoke-static {v0, p1}, Lkotlin/collections/CollectionsKt;->r0(Ljava/util/List;Ljava/util/Comparator;)V

    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Landroidx/compose/foundation/text/selection/b4;->c:Z

    .line 23
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/b4;->d:Ljava/util/List;

    .line 25
    return-object p1
.end method

.method public a(J)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/text/selection/b4;->c:Z

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->g:Lkotlin/jvm/functions/Function1;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    :cond_0
    return-void
.end method

.method public b(Landroidx/compose/foundation/text/selection/t0;)V
    .locals 3
    .param p1    # Landroidx/compose/foundation/text/selection/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->e:Landroidx/collection/h2;

    .line 3
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 6
    move-result-wide v1

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/collection/e1;->e(J)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->d:Ljava/util/List;

    .line 16
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 19
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->e:Landroidx/collection/h2;

    .line 21
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 24
    move-result-wide v1

    .line 25
    invoke-virtual {v0, v1, v2}, Landroidx/collection/h2;->e0(J)Ljava/lang/Object;

    .line 28
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->m:Lkotlin/jvm/functions/Function1;

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 35
    move-result-wide v1

    .line 36
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    move-result-object p1

    .line 40
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    :cond_1
    :goto_0
    return-void
.end method

.method public c(Landroidx/compose/ui/layout/j0;JJZLandroidx/compose/foundation/text/selection/c1;Z)Z
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/text/selection/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-wide v0, p2

    .line 2
    move-object p3, p1

    .line 3
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/b4;->j:Lkotlin/jvm/functions/Function6;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-static {p8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    move-result-object p2

    .line 11
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 14
    move-result-object p8

    .line 15
    invoke-static {p4, p5}, Lo0/g;->d(J)Lo0/g;

    .line 18
    move-result-object p5

    .line 19
    invoke-static {p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    move-result-object p6

    .line 23
    move-object p4, p8

    .line 24
    invoke-interface/range {p1 .. p7}, Lkotlin/jvm/functions/Function6;->K(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Boolean;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    move-result p1

    .line 34
    return p1

    .line 35
    :cond_0
    const/4 p1, 0x1

    .line 36
    return p1
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->k:Lkotlin/jvm/functions/Function0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    :cond_0
    return-void
.end method

.method public e()J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 6
    move-result-wide v0

    .line 7
    :goto_0
    const-wide/16 v2, 0x0

    .line 9
    cmp-long v2, v0, v2

    .line 11
    if-nez v2, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 18
    move-result-wide v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-wide v0
.end method

.method public f()Landroidx/collection/e1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/e1<",
            "Landroidx/compose/foundation/text/selection/w0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/collection/e1;

    .line 9
    return-object v0
.end method

.method public g(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->l:Lkotlin/jvm/functions/Function1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    :cond_0
    return-void
.end method

.method public h(Landroidx/compose/foundation/text/selection/t0;)Landroidx/compose/foundation/text/selection/t0;
    .locals 4
    .param p1    # Landroidx/compose/foundation/text/selection/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v0, v0, v2

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    const-string v1, "The selectable contains an invalid id: "

    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 22
    move-result-wide v1

    .line 23
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 33
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->e:Landroidx/collection/h2;

    .line 35
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 38
    move-result-wide v1

    .line 39
    invoke-virtual {v0, v1, v2}, Landroidx/collection/e1;->e(J)Z

    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    const-string v1, "Another selectable with the id: "

    .line 49
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    const-string v1, ".selectableId has already subscribed."

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 67
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->e:Landroidx/collection/h2;

    .line 69
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 72
    move-result-wide v1

    .line 73
    invoke-virtual {v0, v1, v2, p1}, Landroidx/collection/h2;->j0(JLjava/lang/Object;)V

    .line 76
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->d:Ljava/util/List;

    .line 78
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 81
    const/4 v0, 0x0

    .line 82
    iput-boolean v0, p0, Landroidx/compose/foundation/text/selection/b4;->c:Z

    .line 84
    return-object p1
.end method

.method public i(Landroidx/compose/ui/layout/j0;JLandroidx/compose/foundation/text/selection/c1;Z)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/selection/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->h:Lkotlin/jvm/functions/Function4;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    move-result-object p5

    .line 9
    invoke-static {p2, p3}, Lo0/g;->d(J)Lo0/g;

    .line 12
    move-result-object p2

    .line 13
    invoke-interface {v0, p5, p1, p2, p4}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    :cond_0
    return-void
.end method

.method public j(JZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->i:Lkotlin/jvm/functions/Function2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    move-result-object p3

    .line 9
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {v0, p3, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    :cond_0
    return-void
.end method

.method public final r()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->m:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final s()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->g:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final t()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->l:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final u()Lkotlin/jvm/functions/Function6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function6<",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/ui/layout/j0;",
            "Lo0/g;",
            "Lo0/g;",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/foundation/text/selection/c1;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->j:Lkotlin/jvm/functions/Function6;

    .line 3
    return-object v0
.end method

.method public final v()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->k:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final w()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->i:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final x()Lkotlin/jvm/functions/Function4;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function4<",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/ui/layout/j0;",
            "Lo0/g;",
            "Landroidx/compose/foundation/text/selection/c1;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->h:Lkotlin/jvm/functions/Function4;

    .line 3
    return-object v0
.end method

.method public final y()Landroidx/collection/e1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/e1<",
            "Landroidx/compose/foundation/text/selection/t0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->e:Landroidx/collection/h2;

    .line 3
    return-object v0
.end method

.method public final z()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/text/selection/t0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/b4;->d:Ljava/util/List;

    .line 3
    return-object v0
.end method

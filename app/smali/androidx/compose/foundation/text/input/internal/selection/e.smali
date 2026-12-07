.class public final Landroidx/compose/foundation/text/input/internal/selection/e;
.super Ljava/lang/Object;
.source "TextPreparedSelection.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/internal/selection/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/SelectionMovementDeletionContext\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,587:1\n127#1,11:595\n127#1,11:606\n127#1,11:617\n127#1,11:628\n131#1,7:639\n197#1,5:646\n131#1,5:651\n202#1,15:656\n137#1:671\n197#1,5:672\n131#1,5:677\n202#1,15:682\n137#1:697\n197#1,5:698\n131#1,5:703\n202#1,15:708\n137#1:723\n197#1,5:724\n131#1,5:729\n202#1,15:734\n137#1:749\n197#1,5:750\n131#1,5:755\n202#1,15:760\n137#1:775\n197#1,5:776\n131#1,5:781\n202#1,15:786\n137#1:801\n197#1,5:802\n131#1,5:807\n202#1,15:812\n137#1:827\n197#1,5:828\n131#1,5:833\n202#1,15:838\n137#1:853\n197#1,5:854\n131#1,5:859\n202#1,15:864\n137#1:879\n201#1:880\n131#1,5:881\n202#1,15:886\n137#1:901\n201#1:902\n131#1,5:903\n202#1,15:908\n137#1:923\n197#1,5:924\n131#1,5:929\n202#1,15:934\n137#1:949\n197#1,5:950\n131#1,5:955\n202#1,15:960\n137#1:975\n201#1:976\n131#1,5:977\n202#1,15:982\n137#1:997\n201#1:998\n131#1,5:999\n202#1,15:1004\n137#1:1019\n131#1,7:1020\n131#1,7:1027\n614#2,7:588\n30#3:1034\n53#4,3:1035\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/SelectionMovementDeletionContext\n*L\n140#1:595,11\n142#1:606,11\n159#1:617,11\n172#1:628,11\n201#1:639,7\n218#1:646,5\n218#1:651,5\n218#1:656,15\n218#1:671\n222#1:672,5\n222#1:677,5\n222#1:682,15\n222#1:697\n224#1:698,5\n224#1:703,5\n224#1:708,15\n224#1:723\n226#1:724,5\n226#1:729,5\n226#1:734,15\n226#1:749\n228#1:750,5\n228#1:755,5\n228#1:760,15\n228#1:775\n244#1:776,5\n244#1:781,5\n244#1:786,15\n244#1:801\n248#1:802,5\n248#1:807,5\n248#1:812,15\n248#1:827\n252#1:828,5\n252#1:833,5\n252#1:838,15\n252#1:853\n260#1:854,5\n260#1:859,5\n260#1:864,15\n260#1:879\n271#1:880\n271#1:881,5\n271#1:886,15\n271#1:901\n277#1:902\n277#1:903,5\n277#1:908,15\n277#1:923\n296#1:924,5\n296#1:929,5\n296#1:934,15\n296#1:949\n300#1:950,5\n300#1:955,5\n300#1:960,15\n300#1:975\n305#1:976\n305#1:977,5\n305#1:982,15\n305#1:997\n308#1:998\n308#1:999,5\n308#1:1004,15\n308#1:1019\n312#1:1020,7\n317#1:1027,7\n107#1:588,7\n422#1:1034\n422#1:1035,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008:\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0001\u0018\u0000 S2\u00020\u0001:\u0001JB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ3\u0010\u0013\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00062\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\u0002\u0008\u0011H\u0082\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J(\u0010\u0018\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00062\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015H\u0082\u0008\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001e\u0010\u001d\u001a\u00020\u0016*\u00020\u00042\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u0016H\u0082\u0010\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u0016*\u00020\u00042\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u0016H\u0082\u0010\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\u001d\u0010 \u001a\u00020\u0016*\u00020\u00042\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008 \u0010\u001eJ\u001d\u0010!\u001a\u00020\u0016*\u00020\u00042\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008!\u0010\u001eJ\u001b\u0010#\u001a\u00020\u0016*\u00020\u00042\u0006\u0010\"\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008#\u0010\u001eJ\u0017\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010\'\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008(\u0010&J\r\u0010)\u001a\u00020\u0000\u00a2\u0006\u0004\u0008)\u0010*J\r\u0010+\u001a\u00020\u0000\u00a2\u0006\u0004\u0008+\u0010*J\r\u0010,\u001a\u00020\u0000\u00a2\u0006\u0004\u0008,\u0010*J\r\u0010-\u001a\u00020\u0000\u00a2\u0006\u0004\u0008-\u0010*J&\u0010/\u001a\u00020\u00002\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0004\u0008/\u00100J&\u00101\u001a\u00020\u00002\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0004\u00081\u00100J\r\u00102\u001a\u00020\u0016\u00a2\u0006\u0004\u00082\u00103J\r\u00104\u001a\u00020\u0016\u00a2\u0006\u0004\u00084\u00103J\r\u00105\u001a\u00020\u0000\u00a2\u0006\u0004\u00085\u0010*J\r\u00106\u001a\u00020\u0000\u00a2\u0006\u0004\u00086\u0010*J\r\u00107\u001a\u00020\u0000\u00a2\u0006\u0004\u00087\u0010*J\r\u00108\u001a\u00020\u0000\u00a2\u0006\u0004\u00088\u0010*J\r\u00109\u001a\u00020\u0000\u00a2\u0006\u0004\u00089\u0010*J\r\u0010:\u001a\u00020\u0000\u00a2\u0006\u0004\u0008:\u0010*J\r\u0010;\u001a\u00020\u0000\u00a2\u0006\u0004\u0008;\u0010*J\r\u0010<\u001a\u00020\u0000\u00a2\u0006\u0004\u0008<\u0010*J\r\u0010=\u001a\u00020\u0000\u00a2\u0006\u0004\u0008=\u0010*J\r\u0010>\u001a\u00020\u0000\u00a2\u0006\u0004\u0008>\u0010*J\r\u0010?\u001a\u00020\u0000\u00a2\u0006\u0004\u0008?\u0010*J\r\u0010@\u001a\u00020\u0000\u00a2\u0006\u0004\u0008@\u0010*J\r\u0010A\u001a\u00020\u0000\u00a2\u0006\u0004\u0008A\u0010*J\r\u0010B\u001a\u00020\u0000\u00a2\u0006\u0004\u0008B\u0010*J\r\u0010C\u001a\u00020\u0000\u00a2\u0006\u0004\u0008C\u0010*J\r\u0010D\u001a\u00020\u0000\u00a2\u0006\u0004\u0008D\u0010*J\r\u0010E\u001a\u00020\u0000\u00a2\u0006\u0004\u0008E\u0010*J\r\u0010F\u001a\u00020\u0000\u00a2\u0006\u0004\u0008F\u0010*J\r\u0010G\u001a\u00020\u0000\u00a2\u0006\u0004\u0008G\u0010*J\r\u0010H\u001a\u00020\u0000\u00a2\u0006\u0004\u0008H\u0010*J\r\u0010I\u001a\u00020\u0000\u00a2\u0006\u0004\u0008I\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010HR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u0017\u0010U\u001a\u00020Q8\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010R\u001a\u0004\u0008S\u0010TR\u0017\u0010Z\u001a\u00020V8\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u0010W\u001a\u0004\u0008X\u0010YR\"\u0010`\u001a\u00020[8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00081\u00105\u001a\u0004\u0008\\\u0010]\"\u0004\u0008^\u0010_R$\u0010g\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010b\u001a\u0004\u0008c\u0010d\"\u0004\u0008e\u0010fR\u0014\u0010j\u001a\u00020h8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010i\u00a8\u0006k"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/selection/e;",
        "",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "state",
        "Landroidx/compose/ui/text/m4;",
        "textLayoutResult",
        "",
        "isFromSoftKeyboard",
        "",
        "visibleTextLayoutHeight",
        "Landroidx/compose/foundation/text/input/internal/selection/n;",
        "textPreparedSelectionState",
        "<init>",
        "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/m4;ZFLandroidx/compose/foundation/text/input/internal/selection/n;)V",
        "resetCachedX",
        "Lkotlin/Function1;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "d",
        "(ZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/input/internal/selection/e;",
        "Lkotlin/Function0;",
        "",
        "proposedCursorMovement",
        "O",
        "(ZLkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/text/input/internal/selection/e;",
        "y",
        "()Z",
        "currentOffset",
        "r",
        "(Landroidx/compose/ui/text/m4;I)I",
        "u",
        "o",
        "m",
        "linesAmount",
        "z",
        "pagesAmount",
        "A",
        "(I)I",
        "offset",
        "f",
        "Y",
        "()Landroidx/compose/foundation/text/input/internal/selection/e;",
        "j",
        "D",
        "M",
        "or",
        "g",
        "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/input/internal/selection/e;",
        "h",
        "t",
        "()I",
        "q",
        "J",
        "I",
        "F",
        "R",
        "Q",
        "E",
        "N",
        "H",
        "L",
        "K",
        "G",
        "W",
        "B",
        "T",
        "U",
        "V",
        "S",
        "X",
        "C",
        "Z",
        "i",
        "a",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "b",
        "Landroidx/compose/ui/text/m4;",
        "c",
        "e",
        "Landroidx/compose/foundation/text/input/internal/selection/n;",
        "Landroidx/compose/foundation/text/input/m;",
        "Landroidx/compose/foundation/text/input/m;",
        "k",
        "()Landroidx/compose/foundation/text/input/m;",
        "initialValue",
        "Landroidx/compose/foundation/text/input/internal/u4;",
        "Landroidx/compose/foundation/text/input/internal/u4;",
        "l",
        "()Landroidx/compose/foundation/text/input/internal/u4;",
        "initialWedgeAffinity",
        "Landroidx/compose/ui/text/t4;",
        "w",
        "()J",
        "a0",
        "(J)V",
        "selection",
        "Landroidx/compose/foundation/text/input/internal/p7;",
        "Landroidx/compose/foundation/text/input/internal/p7;",
        "x",
        "()Landroidx/compose/foundation/text/input/internal/p7;",
        "b0",
        "(Landroidx/compose/foundation/text/input/internal/p7;)V",
        "wedgeAffinity",
        "",
        "Ljava/lang/String;",
        "text",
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
        "SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/SelectionMovementDeletionContext\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,587:1\n127#1,11:595\n127#1,11:606\n127#1,11:617\n127#1,11:628\n131#1,7:639\n197#1,5:646\n131#1,5:651\n202#1,15:656\n137#1:671\n197#1,5:672\n131#1,5:677\n202#1,15:682\n137#1:697\n197#1,5:698\n131#1,5:703\n202#1,15:708\n137#1:723\n197#1,5:724\n131#1,5:729\n202#1,15:734\n137#1:749\n197#1,5:750\n131#1,5:755\n202#1,15:760\n137#1:775\n197#1,5:776\n131#1,5:781\n202#1,15:786\n137#1:801\n197#1,5:802\n131#1,5:807\n202#1,15:812\n137#1:827\n197#1,5:828\n131#1,5:833\n202#1,15:838\n137#1:853\n197#1,5:854\n131#1,5:859\n202#1,15:864\n137#1:879\n201#1:880\n131#1,5:881\n202#1,15:886\n137#1:901\n201#1:902\n131#1,5:903\n202#1,15:908\n137#1:923\n197#1,5:924\n131#1,5:929\n202#1,15:934\n137#1:949\n197#1,5:950\n131#1,5:955\n202#1,15:960\n137#1:975\n201#1:976\n131#1,5:977\n202#1,15:982\n137#1:997\n201#1:998\n131#1,5:999\n202#1,15:1004\n137#1:1019\n131#1,7:1020\n131#1,7:1027\n614#2,7:588\n30#3:1034\n53#4,3:1035\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/SelectionMovementDeletionContext\n*L\n140#1:595,11\n142#1:606,11\n159#1:617,11\n172#1:628,11\n201#1:639,7\n218#1:646,5\n218#1:651,5\n218#1:656,15\n218#1:671\n222#1:672,5\n222#1:677,5\n222#1:682,15\n222#1:697\n224#1:698,5\n224#1:703,5\n224#1:708,15\n224#1:723\n226#1:724,5\n226#1:729,5\n226#1:734,15\n226#1:749\n228#1:750,5\n228#1:755,5\n228#1:760,15\n228#1:775\n244#1:776,5\n244#1:781,5\n244#1:786,15\n244#1:801\n248#1:802,5\n248#1:807,5\n248#1:812,15\n248#1:827\n252#1:828,5\n252#1:833,5\n252#1:838,15\n252#1:853\n260#1:854,5\n260#1:859,5\n260#1:864,15\n260#1:879\n271#1:880\n271#1:881,5\n271#1:886,15\n271#1:901\n277#1:902\n277#1:903,5\n277#1:908,15\n277#1:923\n296#1:924,5\n296#1:929,5\n296#1:934,15\n296#1:949\n300#1:950,5\n300#1:955,5\n300#1:960,15\n300#1:975\n305#1:976\n305#1:977,5\n305#1:982,15\n305#1:997\n308#1:998\n308#1:999,5\n308#1:1004,15\n308#1:1019\n312#1:1020,7\n317#1:1027,7\n107#1:588,7\n422#1:1034\n422#1:1035,3\n*E\n"
    }
.end annotation


# static fields
.field public static final k:Landroidx/compose/foundation/text/input/internal/selection/e$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final l:I = 0x8

.field public static final m:I = -0x1


# instance fields
.field private final a:Landroidx/compose/foundation/text/input/internal/n7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/text/m4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Z

.field private final d:F

.field private final e:Landroidx/compose/foundation/text/input/internal/selection/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/foundation/text/input/m;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/foundation/text/input/internal/u4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:J

.field private i:Landroidx/compose/foundation/text/input/internal/p7;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final j:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/e$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/input/internal/selection/e;->k:Landroidx/compose/foundation/text/input/internal/selection/e$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/m4;ZFLandroidx/compose/foundation/text/input/internal/selection/n;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/text/input/internal/selection/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->c:Z

    .line 10
    iput p4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->d:F

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 14
    sget-object p2, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 16
    invoke-virtual {p2}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 19
    move-result-object p3

    .line 20
    if-eqz p3, :cond_0

    .line 22
    invoke-virtual {p3}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 25
    move-result-object p4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p4, 0x0

    .line 28
    :goto_0
    invoke-virtual {p2, p3}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 31
    move-result-object p5

    .line 32
    :try_start_0
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->f:Landroidx/compose/foundation/text/input/m;

    .line 38
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/n7;->s()Landroidx/compose/foundation/text/input/internal/u4;

    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->g:Landroidx/compose/foundation/text/input/internal/u4;

    .line 44
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    invoke-virtual {p2, p3, p5, p4}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 49
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 52
    move-result-wide p1

    .line 53
    iput-wide p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 55
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->i()Ljava/lang/CharSequence;

    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 65
    return-void

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    invoke-virtual {p2, p3, p5, p4}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 70
    throw p1
.end method

.method private final A(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->f:Landroidx/compose/foundation/text/input/m;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 13
    if-eqz v1, :cond_2

    .line 15
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->d:F

    .line 17
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 26
    invoke-virtual {v1, v0}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 29
    move-result-object v0

    .line 30
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->d:F

    .line 32
    int-to-float p1, p1

    .line 33
    mul-float/2addr v1, p1

    .line 34
    const/4 p1, 0x0

    .line 35
    invoke-virtual {v0, p1, v1}, Lo0/j;->S(FF)Lo0/j;

    .line 38
    move-result-object p1

    .line 39
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 41
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 44
    move-result v1

    .line 45
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/m4;->s(F)I

    .line 48
    move-result v0

    .line 49
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 51
    invoke-virtual {v1, v0}, Landroidx/compose/ui/text/m4;->n(I)F

    .line 54
    move-result v0

    .line 55
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 58
    move-result v1

    .line 59
    sub-float/2addr v1, v0

    .line 60
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 63
    move-result v1

    .line 64
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 67
    move-result v2

    .line 68
    sub-float/2addr v2, v0

    .line 69
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 72
    move-result v0

    .line 73
    cmpl-float v0, v1, v0

    .line 75
    if-lez v0, :cond_1

    .line 77
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 79
    invoke-virtual {p1}, Lo0/j;->E()J

    .line 82
    move-result-wide v1

    .line 83
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/text/m4;->y(J)I

    .line 86
    move-result p1

    .line 87
    return p1

    .line 88
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 90
    invoke-virtual {p1}, Lo0/j;->m()J

    .line 93
    move-result-wide v1

    .line 94
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/text/m4;->y(J)I

    .line 97
    move-result p1

    .line 98
    return p1

    .line 99
    :cond_2
    :goto_0
    return v0
.end method

.method private final O(ZLkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/foundation/text/input/internal/selection/e;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 8
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 10
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 13
    move-result p1

    .line 14
    if-lez p1, :cond_3

    .line 16
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 18
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 21
    move-result p1

    .line 22
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 25
    move-result-object p2

    .line 26
    check-cast p2, Ljava/lang/Number;

    .line 28
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 31
    move-result p2

    .line 32
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 34
    invoke-static {p2, p1, v0}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 37
    move-result-wide v0

    .line 38
    const/16 p2, 0x20

    .line 40
    shr-long v2, v0, p2

    .line 42
    long-to-int p2, v2

    .line 43
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 46
    move-result-object v0

    .line 47
    if-ne p2, p1, :cond_1

    .line 49
    iget-wide v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 51
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_2

    .line 57
    :cond_1
    invoke-static {p2, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 60
    move-result-wide p1

    .line 61
    iput-wide p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 63
    :cond_2
    if-eqz v0, :cond_3

    .line 65
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 67
    :cond_3
    return-object p0
.end method

.method static P(Landroidx/compose/foundation/text/input/internal/selection/e;ZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 2

    .prologue
    .line 1
    const/4 p4, 0x1

    .line 2
    and-int/2addr p3, p4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    move p1, p4

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 10
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 13
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 15
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 18
    move-result p1

    .line 19
    if-lez p1, :cond_4

    .line 21
    iget-wide p3, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 23
    invoke-static {p3, p4}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 26
    move-result p1

    .line 27
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Ljava/lang/Number;

    .line 33
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 36
    move-result p2

    .line 37
    iget-object p3, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 39
    invoke-static {p2, p1, p3}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 42
    move-result-wide p2

    .line 43
    const/16 p4, 0x20

    .line 45
    shr-long v0, p2, p4

    .line 47
    long-to-int p4, v0

    .line 48
    invoke-static {p2, p3}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 51
    move-result-object p2

    .line 52
    if-ne p4, p1, :cond_2

    .line 54
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 56
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_3

    .line 62
    :cond_2
    invoke-static {p4, p4}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 65
    move-result-wide p3

    .line 66
    iput-wide p3, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 68
    :cond_3
    if-eqz p2, :cond_4

    .line 70
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 72
    :cond_4
    return-object p0
.end method

.method public static final synthetic a(Landroidx/compose/foundation/text/input/internal/selection/e;)Landroidx/compose/foundation/text/input/internal/n7;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/foundation/text/input/internal/selection/e;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/foundation/text/input/internal/selection/e;)Landroidx/compose/foundation/text/input/internal/selection/n;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    return-object p0
.end method

.method private final d(ZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/selection/e;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/foundation/text/input/internal/selection/e;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 8
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 10
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 13
    move-result p1

    .line 14
    if-lez p1, :cond_1

    .line 16
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    :cond_1
    return-object p0
.end method

.method static synthetic e(Landroidx/compose/foundation/text/input/internal/selection/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 0

    .prologue
    .line 1
    const/4 p4, 0x1

    .line 2
    and-int/2addr p3, p4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    move p1, p4

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 10
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 13
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 15
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 18
    move-result p1

    .line 19
    if-lez p1, :cond_2

    .line 21
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    :cond_2
    return-object p0
.end method

.method private final f(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    if-le p1, v0, :cond_0

    .line 11
    return v0

    .line 12
    :cond_0
    return p1
.end method

.method private final m(Landroidx/compose/ui/text/m4;I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p1, p2, v0}, Landroidx/compose/ui/text/m4;->p(IZ)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method static synthetic n(Landroidx/compose/foundation/text/input/internal/selection/e;Landroidx/compose/ui/text/m4;IILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    iget-wide p2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 7
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 10
    move-result p2

    .line 11
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/e;->m(Landroidx/compose/ui/text/m4;I)I

    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private final o(Landroidx/compose/ui/text/m4;I)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 4
    move-result p2

    .line 5
    invoke-virtual {p1, p2}, Landroidx/compose/ui/text/m4;->v(I)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method static synthetic p(Landroidx/compose/foundation/text/input/internal/selection/e;Landroidx/compose/ui/text/m4;IILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    iget-wide p2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 7
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 10
    move-result p2

    .line 11
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/e;->o(Landroidx/compose/ui/text/m4;I)I

    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private final r(Landroidx/compose/ui/text/m4;I)I
    .locals 3

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->f:Landroidx/compose/foundation/text/input/m;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->length()I

    .line 6
    move-result v0

    .line 7
    if-lt p2, v0, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->f:Landroidx/compose/foundation/text/input/m;

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->length()I

    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/selection/e;->f(I)I

    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->D(I)J

    .line 23
    move-result-wide v0

    .line 24
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 27
    move-result v2

    .line 28
    if-gt v2, p2, :cond_1

    .line 30
    add-int/lit8 p2, p2, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const-wide p1, 0xffffffffL

    .line 38
    and-long/2addr p1, v0

    .line 39
    long-to-int p1, p1

    .line 40
    return p1
.end method

.method static synthetic s(Landroidx/compose/foundation/text/input/internal/selection/e;Landroidx/compose/ui/text/m4;IILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    iget-wide p2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 7
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 10
    move-result p2

    .line 11
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/e;->r(Landroidx/compose/ui/text/m4;I)I

    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private final u(Landroidx/compose/ui/text/m4;I)I
    .locals 3

    .prologue
    .line 1
    :goto_0
    if-gtz p2, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/selection/e;->f(I)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->D(I)J

    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 16
    move-result v2

    .line 17
    if-lt v2, p2, :cond_1

    .line 19
    add-int/lit8 p2, p2, -0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/16 p1, 0x20

    .line 24
    shr-long p1, v0, p1

    .line 26
    long-to-int p1, p1

    .line 27
    return p1
.end method

.method static synthetic v(Landroidx/compose/foundation/text/input/internal/selection/e;Landroidx/compose/ui/text/m4;IILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    iget-wide p2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 7
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 10
    move-result p2

    .line 11
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/e;->u(Landroidx/compose/ui/text/m4;I)I

    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private final y()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 6
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 8
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 11
    move-result v2

    .line 12
    invoke-virtual {v0, v2}, Landroidx/compose/ui/text/m4;->z(I)Landroidx/compose/ui/text/style/k;

    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object v2, Landroidx/compose/ui/text/style/k;->Ltr:Landroidx/compose/ui/text/style/k;

    .line 21
    if-ne v0, v2, :cond_1

    .line 23
    return v1

    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    return v0

    .line 26
    :cond_2
    :goto_0
    return v1
.end method

.method private final z(Landroidx/compose/ui/text/m4;I)I
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/selection/n;->a()F

    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 21
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Lo0/j;->t()F

    .line 28
    move-result v2

    .line 29
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/n;->c(F)V

    .line 32
    :cond_0
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 35
    move-result v0

    .line 36
    add-int/2addr v0, p2

    .line 37
    if-gez v0, :cond_1

    .line 39
    const/high16 p1, -0x80000000

    .line 41
    return p1

    .line 42
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->o()I

    .line 45
    move-result p2

    .line 46
    if-lt v0, p2, :cond_2

    .line 48
    const p1, 0x7fffffff

    .line 51
    return p1

    .line 52
    :cond_2
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->n(I)F

    .line 55
    move-result p2

    .line 56
    const/4 v1, 0x1

    .line 57
    int-to-float v2, v1

    .line 58
    sub-float/2addr p2, v2

    .line 59
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 61
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/selection/n;->a()F

    .line 64
    move-result v2

    .line 65
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->y()Z

    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_3

    .line 71
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->u(I)F

    .line 74
    move-result v3

    .line 75
    cmpl-float v3, v2, v3

    .line 77
    if-gez v3, :cond_4

    .line 79
    :cond_3
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->y()Z

    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_5

    .line 85
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->t(I)F

    .line 88
    move-result v3

    .line 89
    cmpg-float v3, v2, v3

    .line 91
    if-gtz v3, :cond_5

    .line 93
    :cond_4
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/text/m4;->p(IZ)I

    .line 96
    move-result p1

    .line 97
    return p1

    .line 98
    :cond_5
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 101
    move-result v0

    .line 102
    int-to-long v0, v0

    .line 103
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 106
    move-result p2

    .line 107
    int-to-long v2, p2

    .line 108
    const/16 p2, 0x20

    .line 110
    shl-long/2addr v0, p2

    .line 111
    const-wide v4, 0xffffffffL

    .line 116
    and-long/2addr v2, v4

    .line 117
    or-long/2addr v0, v2

    .line 118
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/text/m4;->y(J)I

    .line 121
    move-result p1

    .line 122
    return p1
.end method


# virtual methods
.method public final B()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 3
    const v1, 0x7fffffff

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/e;->z(Landroidx/compose/ui/text/m4;I)I

    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v1

    .line 15
    :goto_0
    if-ne v0, v1, :cond_1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 v2, 0x0

    .line 19
    :goto_1
    if-eqz v2, :cond_2

    .line 21
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 23
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 26
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 28
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 31
    move-result v1

    .line 32
    if-lez v1, :cond_6

    .line 34
    iget-wide v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 36
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 39
    move-result v1

    .line 40
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 42
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 45
    move-result v2

    .line 46
    if-le v0, v2, :cond_3

    .line 48
    move v0, v2

    .line 49
    :cond_3
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 51
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 54
    move-result-wide v2

    .line 55
    const/16 v0, 0x20

    .line 57
    shr-long v4, v2, v0

    .line 59
    long-to-int v0, v4

    .line 60
    invoke-static {v2, v3}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 63
    move-result-object v2

    .line 64
    if-ne v0, v1, :cond_4

    .line 66
    iget-wide v3, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 68
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_5

    .line 74
    :cond_4
    invoke-static {v0, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 77
    move-result-wide v0

    .line 78
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 80
    :cond_5
    if-eqz v2, :cond_6

    .line 82
    iput-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 84
    :cond_6
    return-object p0
.end method

.method public final C()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 3
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_2

    .line 9
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-direct {p0, v1}, Landroidx/compose/foundation/text/input/internal/selection/e;->A(I)I

    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 22
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 25
    move-result-wide v1

    .line 26
    const/16 v3, 0x20

    .line 28
    shr-long v3, v1, v3

    .line 30
    long-to-int v3, v3

    .line 31
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 34
    move-result-object v1

    .line 35
    if-ne v3, v0, :cond_0

    .line 37
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 39
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 45
    :cond_0
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 48
    move-result-wide v2

    .line 49
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 51
    :cond_1
    if-eqz v1, :cond_2

    .line 53
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 55
    :cond_2
    return-object p0
.end method

.method public final D()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->y()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->I()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->F()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 14
    return-object p0
.end method

.method public final E()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->y()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->L()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->H()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 14
    return-object p0
.end method

.method public final F()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_2

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 22
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 24
    const-wide v4, 0xffffffffL

    .line 29
    and-long/2addr v2, v4

    .line 30
    long-to-int v2, v2

    .line 31
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/i6;->c(Ljava/lang/String;I)I

    .line 34
    move-result v1

    .line 35
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 37
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 40
    move-result-wide v1

    .line 41
    const/16 v3, 0x20

    .line 43
    shr-long v3, v1, v3

    .line 45
    long-to-int v3, v3

    .line 46
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 49
    move-result-object v1

    .line 50
    if-ne v3, v0, :cond_0

    .line 52
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 54
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_1

    .line 60
    :cond_0
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 63
    move-result-wide v2

    .line 64
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 66
    :cond_1
    if-eqz v1, :cond_2

    .line 68
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 70
    :cond_2
    return-object p0
.end method

.method public final G()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_3

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 22
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 24
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 27
    move-result v2

    .line 28
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/h6;->a(Ljava/lang/CharSequence;I)I

    .line 31
    move-result v1

    .line 32
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 34
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 37
    move-result v2

    .line 38
    if-ne v1, v2, :cond_0

    .line 40
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 42
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 45
    move-result v2

    .line 46
    if-eq v1, v2, :cond_0

    .line 48
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 52
    invoke-static {v2, v1}, Landroidx/compose/foundation/text/h6;->a(Ljava/lang/CharSequence;I)I

    .line 55
    move-result v1

    .line 56
    :cond_0
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 58
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 61
    move-result-wide v1

    .line 62
    const/16 v3, 0x20

    .line 64
    shr-long v3, v1, v3

    .line 66
    long-to-int v3, v3

    .line 67
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 70
    move-result-object v1

    .line 71
    if-ne v3, v0, :cond_1

    .line 73
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 75
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_2

    .line 81
    :cond_1
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 84
    move-result-wide v2

    .line 85
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 87
    :cond_2
    if-eqz v1, :cond_3

    .line 89
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 91
    :cond_3
    return-object p0
.end method

.method public final H()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_3

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 22
    if-eqz v1, :cond_0

    .line 24
    const/4 v2, 0x1

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-static {p0, v1, v4, v2, v3}, Landroidx/compose/foundation/text/input/internal/selection/e;->s(Landroidx/compose/foundation/text/input/internal/selection/e;Landroidx/compose/ui/text/m4;IILjava/lang/Object;)I

    .line 30
    move-result v1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 34
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 37
    move-result v1

    .line 38
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 40
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 43
    move-result-wide v1

    .line 44
    const/16 v3, 0x20

    .line 46
    shr-long v3, v1, v3

    .line 48
    long-to-int v3, v3

    .line 49
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 52
    move-result-object v1

    .line 53
    if-ne v3, v0, :cond_1

    .line 55
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 57
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_2

    .line 63
    :cond_1
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 66
    move-result-wide v2

    .line 67
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 69
    :cond_2
    if-eqz v1, :cond_3

    .line 71
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 73
    :cond_3
    return-object p0
.end method

.method public final I()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_2

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 22
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 24
    const-wide v4, 0xffffffffL

    .line 29
    and-long/2addr v2, v4

    .line 30
    long-to-int v2, v2

    .line 31
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/i6;->d(Ljava/lang/String;I)I

    .line 34
    move-result v1

    .line 35
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 37
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 40
    move-result-wide v1

    .line 41
    const/16 v3, 0x20

    .line 43
    shr-long v3, v1, v3

    .line 45
    long-to-int v3, v3

    .line 46
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 49
    move-result-object v1

    .line 50
    if-ne v3, v0, :cond_0

    .line 52
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 54
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_1

    .line 60
    :cond_0
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 63
    move-result-wide v2

    .line 64
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 66
    :cond_1
    if-eqz v1, :cond_2

    .line 68
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 70
    :cond_2
    return-object p0
.end method

.method public final J()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_2

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 22
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 24
    const-wide v4, 0xffffffffL

    .line 29
    and-long/2addr v2, v4

    .line 30
    long-to-int v2, v2

    .line 31
    const/4 v3, -0x1

    .line 32
    invoke-static {v1, v2, v3}, Landroidx/compose/foundation/text/i6;->b(Ljava/lang/String;II)I

    .line 35
    move-result v1

    .line 36
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 38
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 41
    move-result-wide v1

    .line 42
    const/16 v3, 0x20

    .line 44
    shr-long v3, v1, v3

    .line 46
    long-to-int v3, v3

    .line 47
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 50
    move-result-object v1

    .line 51
    if-ne v3, v0, :cond_0

    .line 53
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 55
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_1

    .line 61
    :cond_0
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 64
    move-result-wide v2

    .line 65
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 67
    :cond_1
    if-eqz v1, :cond_2

    .line 69
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 71
    :cond_2
    return-object p0
.end method

.method public final K()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_3

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 22
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 24
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 27
    move-result v2

    .line 28
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/h6;->b(Ljava/lang/CharSequence;I)I

    .line 31
    move-result v1

    .line 32
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 34
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 37
    move-result v2

    .line 38
    if-ne v1, v2, :cond_0

    .line 40
    if-eqz v1, :cond_0

    .line 42
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 44
    add-int/lit8 v1, v1, -0x1

    .line 46
    invoke-static {v2, v1}, Landroidx/compose/foundation/text/h6;->b(Ljava/lang/CharSequence;I)I

    .line 49
    move-result v1

    .line 50
    :cond_0
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 52
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 55
    move-result-wide v1

    .line 56
    const/16 v3, 0x20

    .line 58
    shr-long v3, v1, v3

    .line 60
    long-to-int v3, v3

    .line 61
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 64
    move-result-object v1

    .line 65
    if-ne v3, v0, :cond_1

    .line 67
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 69
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_2

    .line 75
    :cond_1
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 78
    move-result-wide v2

    .line 79
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 81
    :cond_2
    if-eqz v1, :cond_3

    .line 83
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 85
    :cond_3
    return-object p0
.end method

.method public final L()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_3

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v1, :cond_0

    .line 25
    const/4 v3, 0x1

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/compose/foundation/text/input/internal/selection/e;->v(Landroidx/compose/foundation/text/input/internal/selection/e;Landroidx/compose/ui/text/m4;IILjava/lang/Object;)I

    .line 30
    move-result v2

    .line 31
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 33
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 36
    move-result-wide v1

    .line 37
    const/16 v3, 0x20

    .line 39
    shr-long v3, v1, v3

    .line 41
    long-to-int v3, v3

    .line 42
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 45
    move-result-object v1

    .line 46
    if-ne v3, v0, :cond_1

    .line 48
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 50
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_2

    .line 56
    :cond_1
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 59
    move-result-wide v2

    .line 60
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 62
    :cond_2
    if-eqz v1, :cond_3

    .line 64
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 66
    :cond_3
    return-object p0
.end method

.method public final M()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->y()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->F()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->I()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 14
    return-object p0
.end method

.method public final N()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->y()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->H()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->L()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 14
    return-object p0
.end method

.method public final Q()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_2

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 22
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 25
    move-result v1

    .line 26
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 28
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 31
    move-result-wide v1

    .line 32
    const/16 v3, 0x20

    .line 34
    shr-long v3, v1, v3

    .line 36
    long-to-int v3, v3

    .line 37
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 40
    move-result-object v1

    .line 41
    if-ne v3, v0, :cond_0

    .line 43
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 45
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_1

    .line 51
    :cond_0
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 54
    move-result-wide v2

    .line 55
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 57
    :cond_1
    if-eqz v1, :cond_2

    .line 59
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 61
    :cond_2
    return-object p0
.end method

.method public final R()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_2

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 26
    move-result-wide v1

    .line 27
    const/16 v3, 0x20

    .line 29
    shr-long v3, v1, v3

    .line 31
    long-to-int v3, v3

    .line 32
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 35
    move-result-object v1

    .line 36
    if-ne v3, v0, :cond_0

    .line 38
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 40
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_1

    .line 46
    :cond_0
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 49
    move-result-wide v2

    .line 50
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 52
    :cond_1
    if-eqz v1, :cond_2

    .line 54
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 56
    :cond_2
    return-object p0
.end method

.method public final S()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_3

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 22
    if-eqz v1, :cond_0

    .line 24
    const/4 v2, 0x1

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-static {p0, v1, v4, v2, v3}, Landroidx/compose/foundation/text/input/internal/selection/e;->n(Landroidx/compose/foundation/text/input/internal/selection/e;Landroidx/compose/ui/text/m4;IILjava/lang/Object;)I

    .line 30
    move-result v1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 34
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 37
    move-result v1

    .line 38
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 40
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 43
    move-result-wide v1

    .line 44
    const/16 v3, 0x20

    .line 46
    shr-long v3, v1, v3

    .line 48
    long-to-int v3, v3

    .line 49
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 52
    move-result-object v1

    .line 53
    if-ne v3, v0, :cond_1

    .line 55
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 57
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_2

    .line 63
    :cond_1
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 66
    move-result-wide v2

    .line 67
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 69
    :cond_2
    if-eqz v1, :cond_3

    .line 71
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 73
    :cond_3
    return-object p0
.end method

.method public final T()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->y()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->V()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->S()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 14
    return-object p0
.end method

.method public final U()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->y()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->S()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->V()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 14
    return-object p0
.end method

.method public final V()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_3

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v1, :cond_0

    .line 25
    const/4 v3, 0x1

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/compose/foundation/text/input/internal/selection/e;->p(Landroidx/compose/foundation/text/input/internal/selection/e;Landroidx/compose/ui/text/m4;IILjava/lang/Object;)I

    .line 30
    move-result v2

    .line 31
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 33
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 36
    move-result-wide v1

    .line 37
    const/16 v3, 0x20

    .line 39
    shr-long v3, v1, v3

    .line 41
    long-to-int v3, v3

    .line 42
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 45
    move-result-object v1

    .line 46
    if-ne v3, v0, :cond_1

    .line 48
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 50
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_2

    .line 56
    :cond_1
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 59
    move-result-wide v2

    .line 60
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 62
    :cond_2
    if-eqz v1, :cond_3

    .line 64
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 66
    :cond_3
    return-object p0
.end method

.method public final W()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->b:Landroidx/compose/ui/text/m4;

    .line 3
    const/high16 v1, -0x80000000

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v2, -0x1

    .line 8
    invoke-direct {p0, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/e;->z(Landroidx/compose/ui/text/m4;I)I

    .line 11
    move-result v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    const/4 v2, 0x0

    .line 15
    if-ne v0, v1, :cond_1

    .line 17
    const/4 v1, 0x1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move v1, v2

    .line 20
    :goto_1
    if-eqz v1, :cond_2

    .line 22
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 24
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 27
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 29
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 32
    move-result v1

    .line 33
    if-lez v1, :cond_6

    .line 35
    iget-wide v3, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 37
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 40
    move-result v1

    .line 41
    if-gez v0, :cond_3

    .line 43
    move v0, v2

    .line 44
    :cond_3
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 46
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 49
    move-result-wide v2

    .line 50
    const/16 v0, 0x20

    .line 52
    shr-long v4, v2, v0

    .line 54
    long-to-int v0, v4

    .line 55
    invoke-static {v2, v3}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 58
    move-result-object v2

    .line 59
    if-ne v0, v1, :cond_4

    .line 61
    iget-wide v3, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 63
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_5

    .line 69
    :cond_4
    invoke-static {v0, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 72
    move-result-wide v0

    .line 73
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 75
    :cond_5
    if-eqz v2, :cond_6

    .line 77
    iput-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 79
    :cond_6
    return-object p0
.end method

.method public final X()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 3
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_2

    .line 9
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 14
    move-result v0

    .line 15
    const/4 v1, -0x1

    .line 16
    invoke-direct {p0, v1}, Landroidx/compose/foundation/text/input/internal/selection/e;->A(I)I

    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 22
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/p0;->a(IILandroidx/compose/foundation/text/input/internal/n7;)J

    .line 25
    move-result-wide v1

    .line 26
    const/16 v3, 0x20

    .line 28
    shr-long v3, v1, v3

    .line 30
    long-to-int v3, v3

    .line 31
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/c;->j(J)Landroidx/compose/foundation/text/input/internal/p7;

    .line 34
    move-result-object v1

    .line 35
    if-ne v3, v0, :cond_0

    .line 37
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 39
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 45
    :cond_0
    invoke-static {v3, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 48
    move-result-wide v2

    .line 49
    iput-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 51
    :cond_1
    if-eqz v1, :cond_2

    .line 53
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 55
    :cond_2
    return-object p0
.end method

.method public final Y()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 16
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {v1, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 24
    move-result-wide v0

    .line 25
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 27
    :cond_0
    return-object p0
.end method

.method public final Z()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 3
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->f:Landroidx/compose/foundation/text/input/m;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 18
    move-result v0

    .line 19
    iget-wide v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 21
    const-wide v3, 0xffffffffL

    .line 26
    and-long/2addr v1, v3

    .line 27
    long-to-int v1, v1

    .line 28
    invoke-static {v0, v1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 31
    move-result-wide v0

    .line 32
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 34
    :cond_0
    return-object p0
.end method

.method public final a0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 3
    return-void
.end method

.method public final b0(Landroidx/compose/foundation/text/input/internal/p7;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/internal/p7;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 3
    return-void
.end method

.method public final g(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/selection/e;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/foundation/text/input/internal/selection/e;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_2

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    return-object p0

    .line 26
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->y()Z

    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 32
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 34
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 37
    move-result p1

    .line 38
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 41
    move-result-wide v0

    .line 42
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 44
    return-object p0

    .line 45
    :cond_1
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 47
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 50
    move-result p1

    .line 51
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 54
    move-result-wide v0

    .line 55
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 57
    :cond_2
    return-object p0
.end method

.method public final h(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/selection/e;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/foundation/text/input/internal/selection/e;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_2

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    return-object p0

    .line 26
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->y()Z

    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 32
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 34
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 37
    move-result p1

    .line 38
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 41
    move-result-wide v0

    .line 42
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 44
    return-object p0

    .line 45
    :cond_1
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 47
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 50
    move-result p1

    .line 51
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 54
    move-result-wide v0

    .line 55
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 57
    :cond_2
    return-object p0
.end method

.method public final i()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 9
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 3
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->f:Landroidx/compose/foundation/text/input/m;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 21
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->o()V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 29
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->f:Landroidx/compose/foundation/text/input/m;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 34
    move-result-wide v2

    .line 35
    const/16 v0, 0x20

    .line 37
    shr-long/2addr v2, v0

    .line 38
    long-to-int v0, v2

    .line 39
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 41
    const-wide v4, 0xffffffffL

    .line 46
    and-long/2addr v2, v4

    .line 47
    long-to-int v2, v2

    .line 48
    invoke-static {v0, v2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 51
    move-result-wide v3

    .line 52
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->c:Z

    .line 54
    xor-int/lit8 v6, v0, 0x1

    .line 56
    const/4 v7, 0x4

    .line 57
    const/4 v8, 0x0

    .line 58
    const-string v2, ""

    .line 60
    const/4 v5, 0x0

    .line 61
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/text/input/internal/n7;->M(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V

    .line 64
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 66
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 73
    move-result-wide v0

    .line 74
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 76
    sget-object v0, Landroidx/compose/foundation/text/input/internal/p7;->Start:Landroidx/compose/foundation/text/input/internal/p7;

    .line 78
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 80
    :cond_1
    return-object p0
.end method

.method public final j()Landroidx/compose/foundation/text/input/internal/selection/e;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->e:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_0

    .line 14
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 19
    move-result v0

    .line 20
    invoke-static {v0, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 23
    move-result-wide v0

    .line 24
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 26
    :cond_0
    return-object p0
.end method

.method public final k()Landroidx/compose/foundation/text/input/m;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->f:Landroidx/compose/foundation/text/input/m;

    .line 3
    return-object v0
.end method

.method public final l()Landroidx/compose/foundation/text/input/internal/u4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->g:Landroidx/compose/foundation/text/input/internal/u4;

    .line 3
    return-object v0
.end method

.method public final q()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 5
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/i6;->c(Ljava/lang/String;I)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final t()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->j:Ljava/lang/String;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 5
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/i6;->d(Ljava/lang/String;I)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final w()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->h:J

    .line 3
    return-wide v0
.end method

.method public final x()Landroidx/compose/foundation/text/input/internal/p7;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/e;->i:Landroidx/compose/foundation/text/input/internal/p7;

    .line 3
    return-object v0
.end method

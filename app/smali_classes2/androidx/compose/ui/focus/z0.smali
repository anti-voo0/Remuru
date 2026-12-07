.class public final Landroidx/compose/ui/focus/z0;
.super Landroidx/compose/ui/g0$d;
.source "FocusTargetNode.kt"

# interfaces
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/node/f0;
.implements Landroidx/compose/ui/focus/x0;
.implements Landroidx/compose/ui/node/s1;
.implements Landroidx/compose/ui/modifier/j;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/focus/z0$a;,
        Landroidx/compose/ui/focus/z0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFocusTargetNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,394:1\n283#1,12:559\n283#1,12:571\n119#2:395\n123#2:476\n119#2:477\n127#2:583\n119#2:584\n269#3,6:396\n101#3:402\n102#3,8:407\n586#3,12:415\n602#3,2:428\n604#3,8:433\n612#3,9:444\n621#3,8:456\n111#3,7:464\n281#3,2:478\n101#3:480\n102#3,8:485\n283#3:493\n284#3,2:495\n573#3:497\n586#3,18:498\n604#3,8:519\n612#3,9:530\n621#3,8:542\n287#3:550\n111#3,7:551\n288#3:558\n281#3,2:585\n101#3:587\n102#3,8:592\n283#3:600\n284#3,2:602\n573#3:604\n586#3,18:605\n604#3,8:626\n612#3,9:637\n621#3,8:649\n287#3:657\n111#3,7:658\n288#3:665\n57#4,4:403\n57#4,4:481\n57#4,4:588\n247#5:427\n247#5:494\n247#5:601\n240#6,3:430\n243#6,3:453\n240#6,3:516\n243#6,3:539\n240#6,3:623\n243#6,3:646\n1107#7:441\n1085#7,2:442\n1107#7:527\n1085#7,2:528\n1107#7:634\n1085#7,2:635\n27#8,5:471\n*S KotlinDebug\n*F\n+ 1 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n*L\n313#1:559,12\n337#1:571,12\n86#1:395\n243#1:476\n243#1:477\n366#1:583\n366#1:584\n86#1:396,6\n86#1:402\n86#1:407,8\n86#1:415,12\n86#1:428,2\n86#1:433,8\n86#1:444,9\n86#1:456,8\n86#1:464,7\n243#1:478,2\n243#1:480\n243#1:485,8\n243#1:493\n243#1:495,2\n243#1:497\n243#1:498,18\n243#1:519,8\n243#1:530,9\n243#1:542,8\n243#1:550\n243#1:551,7\n243#1:558\n366#1:585,2\n366#1:587\n366#1:592,8\n366#1:600\n366#1:602,2\n366#1:604\n366#1:605,18\n366#1:626,8\n366#1:637,9\n366#1:649,8\n366#1:657\n366#1:658,7\n366#1:665\n86#1:403,4\n243#1:481,4\n366#1:588,4\n86#1:427\n243#1:494\n366#1:601\n86#1:430,3\n86#1:453,3\n243#1:516,3\n243#1:539,3\n366#1:623,3\n366#1:646,3\n86#1:441\n86#1:442,2\n243#1:527\n243#1:528,2\n366#1:634\n366#1:635,2\n104#1:471,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u0008\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001dBo\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012:\u0008\u0002\u0010\u0012\u001a4\u0012\u0013\u0012\u00110\u000c\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u000e\u0012\u0004\u0008\u0008(\u000f\u0012\u0013\u0012\u00110\u000c\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u000e\u0012\u0004\u0008\u0008(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b\u0012\u0016\u0008\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJK\u0010!\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u00132\u001d\u0010 \u001a\u0019\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00110\u000b\u00a2\u0006\u0002\u0008\u001fH\u0082\u0008\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0017\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008%\u0010\u001aJ\u000f\u0010&\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008(\u0010\'J\u000f\u0010)\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008)\u0010\'J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020\u001dH\u0000\u00a2\u0006\u0004\u0008.\u0010/J\u001b\u00102\u001a\u0002012\n\u0008\u0002\u00100\u001a\u0004\u0018\u00010*H\u0000\u00a2\u0006\u0004\u00082\u00103J,\u00104\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u0013H\u0080\u0008\u00a2\u0006\u0004\u00084\u00105J,\u00106\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u0013H\u0080\u0008\u00a2\u0006\u0004\u00086\u00105J\u000f\u00107\u001a\u00020\u0011H\u0000\u00a2\u0006\u0004\u00087\u0010\'J\u001f\u0010:\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u000c2\u0006\u00109\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008:\u0010;R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008<\u0010=\u001a\u0004\u0008>\u0010$RF\u0010\u0012\u001a4\u0012\u0013\u0012\u00110\u000c\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u000e\u0012\u0004\u0008\u0008(\u000f\u0012\u0013\u0012\u00110\u000c\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u000e\u0012\u0004\u0008\u0008(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR\u0016\u0010D\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010=R\u0016\u0010F\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010=R\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u001a\u0010M\u001a\u00020\t8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008K\u0010=\u001a\u0004\u0008L\u0010$R*\u0010\u0008\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00078\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008O\u0010P\u001a\u0004\u0008Q\u0010R\"\u0004\u0008S\u0010TR$\u0010\\\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008V\u0010W\u001a\u0004\u0008X\u0010Y\"\u0004\u0008Z\u0010[R\u0014\u0010_\u001a\u00020G8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008]\u0010^R\u0013\u0010c\u001a\u0004\u0018\u00010`8F\u00a2\u0006\u0006\u001a\u0004\u0008a\u0010b\u00a8\u0006e"
    }
    d2 = {
        "Landroidx/compose/ui/focus/z0;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/node/f0;",
        "Landroidx/compose/ui/focus/x0;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/ui/modifier/j;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/focus/d1;",
        "focusability",
        "",
        "isInteropViewHost",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/focus/v0;",
        "Lkotlin/ParameterName;",
        "name",
        "previous",
        "current",
        "",
        "onFocusChange",
        "Lkotlin/Function1;",
        "onDispatchEventsCompleted",
        "<init>",
        "(IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/focus/h;",
        "focusDirection",
        "lc",
        "(I)Z",
        "Landroidx/compose/ui/focus/k0;",
        "block",
        "Landroidx/compose/ui/focus/c0;",
        "Landroidx/compose/ui/focus/i;",
        "Lkotlin/ExtensionFunctionType;",
        "enterOrExit",
        "oc",
        "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V",
        "n4",
        "()Z",
        "n6",
        "X7",
        "()V",
        "Rb",
        "Qb",
        "Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "G",
        "(Landroidx/compose/ui/layout/j0;)V",
        "qc",
        "()Landroidx/compose/ui/focus/c0;",
        "relativeCoordinates",
        "Lo0/j;",
        "rc",
        "(Landroidx/compose/ui/layout/j0;)Lo0/j;",
        "nc",
        "(ILkotlin/jvm/functions/Function1;)V",
        "pc",
        "wc",
        "previousState",
        "newState",
        "mc",
        "(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V",
        "p",
        "Z",
        "xc",
        "q",
        "Lkotlin/jvm/functions/Function2;",
        "r",
        "Lkotlin/jvm/functions/Function1;",
        "s",
        "isProcessingCustomExit",
        "t",
        "isProcessingCustomEnter",
        "Landroidx/compose/ui/focus/w0;",
        "u",
        "Landroidx/compose/ui/focus/w0;",
        "committedFocusState",
        "v",
        "Ib",
        "shouldAutoInvalidate",
        "value",
        "w",
        "I",
        "Z3",
        "()I",
        "v3",
        "(I)V",
        "",
        "x",
        "Ljava/lang/Integer;",
        "vc",
        "()Ljava/lang/Integer;",
        "yc",
        "(Ljava/lang/Integer;)V",
        "previouslyFocusedChildHash",
        "uc",
        "()Landroidx/compose/ui/focus/w0;",
        "focusState",
        "Landroidx/compose/ui/layout/j;",
        "tc",
        "()Landroidx/compose/ui/layout/j;",
        "beyondBoundsLayoutParent",
        "a",
        "ui"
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
        "SMAP\nFocusTargetNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,394:1\n283#1,12:559\n283#1,12:571\n119#2:395\n123#2:476\n119#2:477\n127#2:583\n119#2:584\n269#3,6:396\n101#3:402\n102#3,8:407\n586#3,12:415\n602#3,2:428\n604#3,8:433\n612#3,9:444\n621#3,8:456\n111#3,7:464\n281#3,2:478\n101#3:480\n102#3,8:485\n283#3:493\n284#3,2:495\n573#3:497\n586#3,18:498\n604#3,8:519\n612#3,9:530\n621#3,8:542\n287#3:550\n111#3,7:551\n288#3:558\n281#3,2:585\n101#3:587\n102#3,8:592\n283#3:600\n284#3,2:602\n573#3:604\n586#3,18:605\n604#3,8:626\n612#3,9:637\n621#3,8:649\n287#3:657\n111#3,7:658\n288#3:665\n57#4,4:403\n57#4,4:481\n57#4,4:588\n247#5:427\n247#5:494\n247#5:601\n240#6,3:430\n243#6,3:453\n240#6,3:516\n243#6,3:539\n240#6,3:623\n243#6,3:646\n1107#7:441\n1085#7,2:442\n1107#7:527\n1085#7,2:528\n1107#7:634\n1085#7,2:635\n27#8,5:471\n*S KotlinDebug\n*F\n+ 1 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n*L\n313#1:559,12\n337#1:571,12\n86#1:395\n243#1:476\n243#1:477\n366#1:583\n366#1:584\n86#1:396,6\n86#1:402\n86#1:407,8\n86#1:415,12\n86#1:428,2\n86#1:433,8\n86#1:444,9\n86#1:456,8\n86#1:464,7\n243#1:478,2\n243#1:480\n243#1:485,8\n243#1:493\n243#1:495,2\n243#1:497\n243#1:498,18\n243#1:519,8\n243#1:530,9\n243#1:542,8\n243#1:550\n243#1:551,7\n243#1:558\n366#1:585,2\n366#1:587\n366#1:592,8\n366#1:600\n366#1:602,2\n366#1:604\n366#1:605,18\n366#1:626,8\n366#1:637,9\n366#1:649,8\n366#1:657\n366#1:658,7\n366#1:665\n86#1:403,4\n243#1:481,4\n366#1:588,4\n86#1:427\n243#1:494\n366#1:601\n86#1:430,3\n86#1:453,3\n243#1:516,3\n243#1:539,3\n366#1:623,3\n366#1:646,3\n86#1:441\n86#1:442,2\n243#1:527\n243#1:528,2\n366#1:634\n366#1:635,2\n104#1:471,5\n*E\n"
    }
.end annotation


# static fields
.field public static final y:I = 0x8


# instance fields
.field private final p:Z

.field private final q:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/focus/v0;",
            "Landroidx/compose/ui/focus/v0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final r:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/z0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private s:Z

.field private t:Z

.field private u:Landroidx/compose/ui/focus/w0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final v:Z

.field private w:I

.field private x:Ljava/lang/Integer;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/focus/v0;",
            "-",
            "Landroidx/compose/ui/focus/v0;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/z0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 3
    iput-boolean p2, p0, Landroidx/compose/ui/focus/z0;->p:Z

    .line 4
    iput-object p3, p0, Landroidx/compose/ui/focus/z0;->q:Lkotlin/jvm/functions/Function2;

    .line 5
    iput-object p4, p0, Landroidx/compose/ui/focus/z0;->r:Lkotlin/jvm/functions/Function1;

    .line 6
    iput p1, p0, Landroidx/compose/ui/focus/z0;->w:I

    return-void
.end method

.method public constructor <init>(IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 7
    sget-object p1, Landroidx/compose/ui/focus/d1;->b:Landroidx/compose/ui/focus/d1$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/focus/d1;->a()I

    move-result p1

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    const/4 p2, 0x0

    :cond_1
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_2

    move-object p3, v0

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    move-object p4, v0

    .line 9
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/focus/z0;-><init>(IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public synthetic constructor <init>(IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/focus/z0;-><init>(IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static final synthetic gc(Landroidx/compose/ui/focus/z0;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/focus/z0;->lc(I)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic hc(Landroidx/compose/ui/focus/z0;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/ui/focus/z0;->t:Z

    .line 3
    return p0
.end method

.method public static final synthetic ic(Landroidx/compose/ui/focus/z0;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/ui/focus/z0;->s:Z

    .line 3
    return p0
.end method

.method public static final synthetic jc(Landroidx/compose/ui/focus/z0;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/focus/z0;->t:Z

    .line 3
    return-void
.end method

.method public static final synthetic kc(Landroidx/compose/ui/focus/z0;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/focus/z0;->s:Z

    .line 3
    return-void
.end method

.method private final lc(I)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/focus/b1;->k(Landroidx/compose/ui/focus/z0;I)Landroidx/compose/ui/focus/d;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Landroidx/compose/ui/focus/z0$b;->a:[I

    .line 7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result p1

    .line 11
    aget p1, v0, p1

    .line 13
    const/4 v0, 0x1

    .line 14
    if-eq p1, v0, :cond_3

    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq p1, v1, :cond_2

    .line 19
    const/4 v0, 0x3

    .line 20
    if-eq p1, v0, :cond_1

    .line 22
    const/4 v0, 0x4

    .line 23
    if-ne p1, v0, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 28
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 31
    throw p1

    .line 32
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 33
    return p1

    .line 34
    :cond_2
    return v0

    .line 35
    :cond_3
    invoke-static {p0}, Landroidx/compose/ui/focus/b1;->l(Landroidx/compose/ui/focus/z0;)Z

    .line 38
    move-result p1

    .line 39
    return p1
.end method

.method private final oc(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/k0;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/focus/c0;",
            "-",
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->qc()Landroidx/compose/ui/focus/c0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/compose/ui/focus/c;

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p1, v2}, Landroidx/compose/ui/focus/c;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 22
    move-result-object v2

    .line 23
    invoke-interface {p3, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    invoke-interface {p1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v1}, Landroidx/compose/ui/focus/c;->d()Z

    .line 33
    move-result p3

    .line 34
    if-eqz p3, :cond_0

    .line 36
    sget-object p1, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {}, Landroidx/compose/ui/focus/k0;->a()Landroidx/compose/ui/focus/k0;

    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    return-void

    .line 49
    :cond_0
    if-eq v2, p1, :cond_1

    .line 51
    if-eqz p1, :cond_1

    .line 53
    sget-object p1, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    invoke-static {}, Landroidx/compose/ui/focus/k0;->c()Landroidx/compose/ui/focus/k0;

    .line 61
    move-result-object p1

    .line 62
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    :cond_1
    return-void
.end method

.method public static synthetic sc(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/layout/j0;ILjava/lang/Object;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/ui/focus/z0;->rc(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public G(Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-boolean p1, Landroidx/compose/ui/l;->d:Z

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, Landroidx/compose/ui/focus/y;->f()V

    .line 20
    :cond_0
    return-void
.end method

.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/focus/z0;->v:Z

    .line 3
    return v0
.end method

.method public bridge synthetic K6()Landroidx/compose/ui/focus/v0;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Qb()V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/focus/z0$b;->b:[I

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eq v0, v1, :cond_2

    .line 17
    const/4 v3, 0x2

    .line 18
    if-eq v0, v3, :cond_2

    .line 20
    const/4 v3, 0x3

    .line 21
    if-eq v0, v3, :cond_1

    .line 23
    const/4 v1, 0x4

    .line 24
    if-ne v0, v1, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 29
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 32
    throw v0

    .line 33
    :cond_1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {p0}, Landroidx/compose/ui/focus/c1;->b(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;

    .line 44
    move-result-object v3

    .line 45
    if-eqz v3, :cond_4

    .line 47
    iget-boolean v3, v3, Landroidx/compose/ui/focus/z0;->p:Z

    .line 49
    if-ne v3, v1, :cond_4

    .line 51
    invoke-interface {v0, v2, v2}, Landroidx/compose/ui/focus/y;->d(Landroidx/compose/ui/focus/h;Lo0/j;)Z

    .line 54
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->o()V

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 61
    move-result-object v0

    .line 62
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 65
    move-result-object v0

    .line 66
    sget-object v3, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 68
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    invoke-static {}, Landroidx/compose/ui/focus/h;->c()I

    .line 74
    move-result v3

    .line 75
    const/4 v4, 0x0

    .line 76
    invoke-interface {v0, v1, v1, v4, v3}, Landroidx/compose/ui/focus/y;->s(ZZZI)Z

    .line 79
    iget-boolean v1, p0, Landroidx/compose/ui/focus/z0;->p:Z

    .line 81
    if-eqz v1, :cond_3

    .line 83
    invoke-interface {v0, v2, v2}, Landroidx/compose/ui/focus/y;->d(Landroidx/compose/ui/focus/h;Lo0/j;)Z

    .line 86
    :cond_3
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->o()V

    .line 89
    :cond_4
    :goto_0
    iput-object v2, p0, Landroidx/compose/ui/focus/z0;->u:Landroidx/compose/ui/focus/w0;

    .line 91
    iput-object v2, p0, Landroidx/compose/ui/focus/z0;->x:Ljava/lang/Integer;

    .line 93
    return-void
.end method

.method public Rb()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/focus/w0;->a()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/focus/h;->c()I

    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x1

    .line 29
    invoke-interface {v0, v2, v2, v2, v1}, Landroidx/compose/ui/focus/y;->s(ZZZI)Z

    .line 32
    :cond_0
    return-void
.end method

.method public X7()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->wc()V

    .line 4
    return-void
.end method

.method public Z3()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/focus/z0;->w:I

    .line 3
    return v0
.end method

.method public final mc(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V
    .locals 12
    .param p1    # Landroidx/compose/ui/focus/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/focus/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 12
    move-result-object v1

    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_0

    .line 19
    iget-object v2, p0, Landroidx/compose/ui/focus/z0;->q:Lkotlin/jvm/functions/Function2;

    .line 21
    if-eqz v2, :cond_0

    .line 23
    invoke-interface {v2, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_1

    .line 40
    const-string v2, "visitAncestors called on an unattached node"

    .line 42
    invoke-static {v2}, Lu0/a;->i(Ljava/lang/String;)V

    .line 45
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 48
    move-result-object v2

    .line 49
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 52
    move-result-object v3

    .line 53
    :goto_0
    if-eqz v3, :cond_e

    .line 55
    invoke-static {v3}, Landroidx/compose/ui/focus/a;->a(Landroidx/compose/ui/node/l0;)I

    .line 58
    move-result v4

    .line 59
    and-int/lit16 v4, v4, 0x1400

    .line 61
    const/4 v5, 0x0

    .line 62
    if-eqz v4, :cond_c

    .line 64
    :goto_1
    if-eqz v2, :cond_c

    .line 66
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 69
    move-result v4

    .line 70
    and-int/lit16 v4, v4, 0x1400

    .line 72
    if-eqz v4, :cond_b

    .line 74
    if-eq v2, p1, :cond_2

    .line 76
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 79
    move-result v4

    .line 80
    and-int/lit16 v4, v4, 0x400

    .line 82
    if-eqz v4, :cond_2

    .line 84
    goto/16 :goto_6

    .line 86
    :cond_2
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 89
    move-result v4

    .line 90
    and-int/lit16 v4, v4, 0x1000

    .line 92
    if-eqz v4, :cond_b

    .line 94
    move-object v4, v2

    .line 95
    move-object v6, v5

    .line 96
    :goto_2
    if-eqz v4, :cond_b

    .line 98
    instance-of v7, v4, Landroidx/compose/ui/focus/m;

    .line 100
    if-eqz v7, :cond_4

    .line 102
    check-cast v4, Landroidx/compose/ui/focus/m;

    .line 104
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 107
    move-result-object v7

    .line 108
    if-eq v1, v7, :cond_3

    .line 110
    goto :goto_5

    .line 111
    :cond_3
    invoke-interface {v4, p2}, Landroidx/compose/ui/focus/m;->e0(Landroidx/compose/ui/focus/v0;)V

    .line 114
    goto :goto_5

    .line 115
    :cond_4
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 118
    move-result v7

    .line 119
    and-int/lit16 v7, v7, 0x1000

    .line 121
    if-eqz v7, :cond_a

    .line 123
    instance-of v7, v4, Landroidx/compose/ui/node/m;

    .line 125
    if-eqz v7, :cond_a

    .line 127
    move-object v7, v4

    .line 128
    check-cast v7, Landroidx/compose/ui/node/m;

    .line 130
    invoke-virtual {v7}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 133
    move-result-object v7

    .line 134
    const/4 v8, 0x0

    .line 135
    move v9, v8

    .line 136
    :goto_3
    const/4 v10, 0x1

    .line 137
    if-eqz v7, :cond_9

    .line 139
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 142
    move-result v11

    .line 143
    and-int/lit16 v11, v11, 0x1000

    .line 145
    if-eqz v11, :cond_8

    .line 147
    add-int/lit8 v9, v9, 0x1

    .line 149
    if-ne v9, v10, :cond_5

    .line 151
    move-object v4, v7

    .line 152
    goto :goto_4

    .line 153
    :cond_5
    if-nez v6, :cond_6

    .line 155
    new-instance v6, Landroidx/compose/runtime/collection/d;

    .line 157
    const/16 v10, 0x10

    .line 159
    new-array v10, v10, [Landroidx/compose/ui/g0$d;

    .line 161
    invoke-direct {v6, v10, v8}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 164
    :cond_6
    if-eqz v4, :cond_7

    .line 166
    invoke-virtual {v6, v4}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 169
    move-object v4, v5

    .line 170
    :cond_7
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 173
    :cond_8
    :goto_4
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 176
    move-result-object v7

    .line 177
    goto :goto_3

    .line 178
    :cond_9
    if-ne v9, v10, :cond_a

    .line 180
    goto :goto_2

    .line 181
    :cond_a
    :goto_5
    invoke-static {v6}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 184
    move-result-object v4

    .line 185
    goto :goto_2

    .line 186
    :cond_b
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 189
    move-result-object v2

    .line 190
    goto :goto_1

    .line 191
    :cond_c
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 194
    move-result-object v3

    .line 195
    if-eqz v3, :cond_d

    .line 197
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 200
    move-result-object v2

    .line 201
    if-eqz v2, :cond_d

    .line 203
    invoke-virtual {v2}, Landroidx/compose/ui/node/k1;->q()Landroidx/compose/ui/g0$d;

    .line 206
    move-result-object v2

    .line 207
    goto/16 :goto_0

    .line 209
    :cond_d
    move-object v2, v5

    .line 210
    goto/16 :goto_0

    .line 212
    :cond_e
    :goto_6
    iget-object p1, p0, Landroidx/compose/ui/focus/z0;->r:Lkotlin/jvm/functions/Function1;

    .line 214
    if-eqz p1, :cond_f

    .line 216
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    :cond_f
    return-void
.end method

.method public n4()Z
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use the version accepting FocusDirection"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "this.requestFocus()"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->b()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, v0}, Landroidx/compose/ui/focus/z0;->n6(I)Z

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public n6(I)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "FocusTransactions:requestFocus"

    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->qc()Landroidx/compose/ui/focus/c0;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->Z()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-direct {p0, p1}, Landroidx/compose/ui/focus/z0;->lc(I)Z

    .line 21
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 25
    return p1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_1
    new-instance v0, Landroidx/compose/ui/focus/z0$d;

    .line 30
    invoke-direct {v0, p1}, Landroidx/compose/ui/focus/z0$d;-><init>(I)V

    .line 33
    invoke-static {p0, p1, v0}, Landroidx/compose/ui/focus/j1;->k(Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z

    .line 36
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 40
    return p1

    .line 41
    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 44
    throw p1
.end method

.method public final nc(ILkotlin/jvm/functions/Function1;)V
    .locals 4
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/k0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/focus/z0;->t:Z

    .line 3
    if-nez v0, :cond_2

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/focus/z0;->t:Z

    .line 8
    const/4 v0, 0x0

    .line 9
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->qc()Landroidx/compose/ui/focus/c0;

    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Landroidx/compose/ui/focus/c;

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v2, p1, v3}, Landroidx/compose/ui/focus/c;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 30
    move-result-object v3

    .line 31
    check-cast v1, Landroidx/compose/ui/focus/e0;

    .line 33
    invoke-virtual {v1}, Landroidx/compose/ui/focus/e0;->a0()Lkotlin/jvm/functions/Function1;

    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    invoke-interface {p1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v2}, Landroidx/compose/ui/focus/c;->d()Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 50
    sget-object p1, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Landroidx/compose/ui/focus/k0;->a()Landroidx/compose/ui/focus/k0;

    .line 58
    move-result-object p1

    .line 59
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    if-eq v3, p1, :cond_1

    .line 67
    if-eqz p1, :cond_1

    .line 69
    sget-object p1, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-static {}, Landroidx/compose/ui/focus/k0;->c()Landroidx/compose/ui/focus/k0;

    .line 77
    move-result-object p1

    .line 78
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    :cond_1
    :goto_0
    iput-boolean v0, p0, Landroidx/compose/ui/focus/z0;->t:Z

    .line 83
    return-void

    .line 84
    :goto_1
    iput-boolean v0, p0, Landroidx/compose/ui/focus/z0;->t:Z

    .line 86
    throw p1

    .line 87
    :cond_2
    return-void
.end method

.method public final pc(ILkotlin/jvm/functions/Function1;)V
    .locals 4
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/k0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/focus/z0;->s:Z

    .line 3
    if-nez v0, :cond_2

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/focus/z0;->s:Z

    .line 8
    const/4 v0, 0x0

    .line 9
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->qc()Landroidx/compose/ui/focus/c0;

    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Landroidx/compose/ui/focus/c;

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v2, p1, v3}, Landroidx/compose/ui/focus/c;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 30
    move-result-object v3

    .line 31
    check-cast v1, Landroidx/compose/ui/focus/e0;

    .line 33
    invoke-virtual {v1}, Landroidx/compose/ui/focus/e0;->b0()Lkotlin/jvm/functions/Function1;

    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    invoke-interface {p1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v2}, Landroidx/compose/ui/focus/c;->d()Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 50
    sget-object p1, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Landroidx/compose/ui/focus/k0;->a()Landroidx/compose/ui/focus/k0;

    .line 58
    move-result-object p1

    .line 59
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    if-eq v3, p1, :cond_1

    .line 67
    if-eqz p1, :cond_1

    .line 69
    sget-object p1, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-static {}, Landroidx/compose/ui/focus/k0;->c()Landroidx/compose/ui/focus/k0;

    .line 77
    move-result-object p1

    .line 78
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    :cond_1
    :goto_0
    iput-boolean v0, p0, Landroidx/compose/ui/focus/z0;->s:Z

    .line 83
    return-void

    .line 84
    :goto_1
    iput-boolean v0, p0, Landroidx/compose/ui/focus/z0;->s:Z

    .line 86
    throw p1

    .line 87
    :cond_2
    return-void
.end method

.method public final qc()Landroidx/compose/ui/focus/c0;
    .locals 12
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/focus/e0;

    .line 3
    invoke-direct {v0}, Landroidx/compose/ui/focus/e0;-><init>()V

    .line 6
    iget v1, p0, Landroidx/compose/ui/focus/z0;->w:I

    .line 8
    invoke-static {v1, p0}, Landroidx/compose/ui/focus/d1;->e(ILandroidx/compose/ui/node/h;)Z

    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, Landroidx/compose/ui/focus/e0;->M(Z)V

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 29
    const-string v2, "visitAncestors called on an unattached node"

    .line 31
    invoke-static {v2}, Lu0/a;->i(Ljava/lang/String;)V

    .line 34
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 37
    move-result-object v2

    .line 38
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 41
    move-result-object v3

    .line 42
    :goto_0
    if-eqz v3, :cond_c

    .line 44
    invoke-static {v3}, Landroidx/compose/ui/focus/a;->a(Landroidx/compose/ui/node/l0;)I

    .line 47
    move-result v4

    .line 48
    and-int/lit16 v4, v4, 0xc00

    .line 50
    const/4 v5, 0x0

    .line 51
    if-eqz v4, :cond_a

    .line 53
    :goto_1
    if-eqz v2, :cond_a

    .line 55
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 58
    move-result v4

    .line 59
    and-int/lit16 v4, v4, 0xc00

    .line 61
    if-eqz v4, :cond_9

    .line 63
    if-eq v2, v1, :cond_1

    .line 65
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 68
    move-result v4

    .line 69
    and-int/lit16 v4, v4, 0x400

    .line 71
    if-eqz v4, :cond_1

    .line 73
    goto/16 :goto_6

    .line 75
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 78
    move-result v4

    .line 79
    and-int/lit16 v4, v4, 0x800

    .line 81
    if-eqz v4, :cond_9

    .line 83
    move-object v4, v2

    .line 84
    move-object v6, v5

    .line 85
    :goto_2
    if-eqz v4, :cond_9

    .line 87
    instance-of v7, v4, Landroidx/compose/ui/focus/g0;

    .line 89
    if-eqz v7, :cond_2

    .line 91
    check-cast v4, Landroidx/compose/ui/focus/g0;

    .line 93
    invoke-interface {v4, v0}, Landroidx/compose/ui/focus/g0;->u9(Landroidx/compose/ui/focus/c0;)V

    .line 96
    goto :goto_5

    .line 97
    :cond_2
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 100
    move-result v7

    .line 101
    and-int/lit16 v7, v7, 0x800

    .line 103
    if-eqz v7, :cond_8

    .line 105
    instance-of v7, v4, Landroidx/compose/ui/node/m;

    .line 107
    if-eqz v7, :cond_8

    .line 109
    move-object v7, v4

    .line 110
    check-cast v7, Landroidx/compose/ui/node/m;

    .line 112
    invoke-virtual {v7}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 115
    move-result-object v7

    .line 116
    const/4 v8, 0x0

    .line 117
    move v9, v8

    .line 118
    :goto_3
    const/4 v10, 0x1

    .line 119
    if-eqz v7, :cond_7

    .line 121
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 124
    move-result v11

    .line 125
    and-int/lit16 v11, v11, 0x800

    .line 127
    if-eqz v11, :cond_6

    .line 129
    add-int/lit8 v9, v9, 0x1

    .line 131
    if-ne v9, v10, :cond_3

    .line 133
    move-object v4, v7

    .line 134
    goto :goto_4

    .line 135
    :cond_3
    if-nez v6, :cond_4

    .line 137
    new-instance v6, Landroidx/compose/runtime/collection/d;

    .line 139
    const/16 v10, 0x10

    .line 141
    new-array v10, v10, [Landroidx/compose/ui/g0$d;

    .line 143
    invoke-direct {v6, v10, v8}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 146
    :cond_4
    if-eqz v4, :cond_5

    .line 148
    invoke-virtual {v6, v4}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 151
    move-object v4, v5

    .line 152
    :cond_5
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 155
    :cond_6
    :goto_4
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 158
    move-result-object v7

    .line 159
    goto :goto_3

    .line 160
    :cond_7
    if-ne v9, v10, :cond_8

    .line 162
    goto :goto_2

    .line 163
    :cond_8
    :goto_5
    invoke-static {v6}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 166
    move-result-object v4

    .line 167
    goto :goto_2

    .line 168
    :cond_9
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 171
    move-result-object v2

    .line 172
    goto :goto_1

    .line 173
    :cond_a
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 176
    move-result-object v3

    .line 177
    if-eqz v3, :cond_b

    .line 179
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 182
    move-result-object v2

    .line 183
    if-eqz v2, :cond_b

    .line 185
    invoke-virtual {v2}, Landroidx/compose/ui/node/k1;->q()Landroidx/compose/ui/g0$d;

    .line 188
    move-result-object v2

    .line 189
    goto/16 :goto_0

    .line 191
    :cond_b
    move-object v2, v5

    .line 192
    goto/16 :goto_0

    .line 194
    :cond_c
    :goto_6
    return-object v0
.end method

.method public final rc(Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 9
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->qc()Landroidx/compose/ui/focus/c0;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->h()Lo0/j;

    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Landroidx/compose/ui/focus/c0;->a:Landroidx/compose/ui/focus/c0$a;

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/focus/c0$a;->a()Lo0/j;

    .line 16
    move-result-object v1

    .line 17
    if-eq v0, v1, :cond_1

    .line 19
    if-nez p1, :cond_0

    .line 21
    return-object v0

    .line 22
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 25
    move-result-object v3

    .line 26
    const-wide/16 v4, 0x0

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x6

    .line 30
    const/4 v8, 0x0

    .line 31
    move-object v2, p1

    .line 32
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/j0;->F0(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZILjava/lang/Object;)J

    .line 35
    move-result-wide v1

    .line 36
    invoke-virtual {v0, v1, v2}, Lo0/j;->T(J)Lo0/j;

    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_1
    move-object v2, p1

    .line 42
    if-eqz v2, :cond_2

    .line 44
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 47
    move-result-object p1

    .line 48
    const/4 v0, 0x0

    .line 49
    invoke-interface {v2, p1, v0}, Landroidx/compose/ui/layout/j0;->c0(Landroidx/compose/ui/layout/j0;Z)Lo0/j;

    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_2

    .line 55
    return-object p1

    .line 56
    :cond_2
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 58
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    invoke-static {}, Lo0/g;->c()J

    .line 64
    move-result-wide v0

    .line 65
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 68
    move-result-object p1

    .line 69
    invoke-interface {p1}, Landroidx/compose/ui/layout/j0;->b()J

    .line 72
    move-result-wide v2

    .line 73
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 76
    move-result-wide v2

    .line 77
    invoke-static {v0, v1, v2, v3}, Lo0/k;->c(JJ)Lo0/j;

    .line 80
    move-result-object p1

    .line 81
    return-object p1
.end method

.method public final tc()Landroidx/compose/ui/layout/j;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->j(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public uc()Landroidx/compose/ui/focus/w0;
    .locals 10
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/focus/w0;->Inactive:Landroidx/compose/ui/focus/w0;

    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_1

    .line 24
    sget-object v0, Landroidx/compose/ui/focus/w0;->Inactive:Landroidx/compose/ui/focus/w0;

    .line 26
    return-object v0

    .line 27
    :cond_1
    if-ne p0, v1, :cond_3

    .line 29
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->r()Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 35
    sget-object v0, Landroidx/compose/ui/focus/w0;->Captured:Landroidx/compose/ui/focus/w0;

    .line 37
    return-object v0

    .line 38
    :cond_2
    sget-object v0, Landroidx/compose/ui/focus/w0;->Active:Landroidx/compose/ui/focus/w0;

    .line 40
    return-object v0

    .line 41
    :cond_3
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_f

    .line 47
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_4

    .line 57
    const-string v0, "visitAncestors called on an unattached node"

    .line 59
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 62
    :cond_4
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 69
    move-result-object v0

    .line 70
    invoke-static {v1}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 73
    move-result-object v1

    .line 74
    :goto_0
    if-eqz v1, :cond_f

    .line 76
    invoke-static {v1}, Landroidx/compose/ui/focus/a;->a(Landroidx/compose/ui/node/l0;)I

    .line 79
    move-result v2

    .line 80
    and-int/lit16 v2, v2, 0x400

    .line 82
    const/4 v3, 0x0

    .line 83
    if-eqz v2, :cond_d

    .line 85
    :goto_1
    if-eqz v0, :cond_d

    .line 87
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 90
    move-result v2

    .line 91
    and-int/lit16 v2, v2, 0x400

    .line 93
    if-eqz v2, :cond_c

    .line 95
    move-object v2, v0

    .line 96
    move-object v4, v3

    .line 97
    :goto_2
    if-eqz v2, :cond_c

    .line 99
    instance-of v5, v2, Landroidx/compose/ui/focus/z0;

    .line 101
    if-eqz v5, :cond_5

    .line 103
    check-cast v2, Landroidx/compose/ui/focus/z0;

    .line 105
    if-ne p0, v2, :cond_b

    .line 107
    sget-object v0, Landroidx/compose/ui/focus/w0;->ActiveParent:Landroidx/compose/ui/focus/w0;

    .line 109
    return-object v0

    .line 110
    :cond_5
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 113
    move-result v5

    .line 114
    and-int/lit16 v5, v5, 0x400

    .line 116
    if-eqz v5, :cond_b

    .line 118
    instance-of v5, v2, Landroidx/compose/ui/node/m;

    .line 120
    if-eqz v5, :cond_b

    .line 122
    move-object v5, v2

    .line 123
    check-cast v5, Landroidx/compose/ui/node/m;

    .line 125
    invoke-virtual {v5}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 128
    move-result-object v5

    .line 129
    const/4 v6, 0x0

    .line 130
    move v7, v6

    .line 131
    :goto_3
    const/4 v8, 0x1

    .line 132
    if-eqz v5, :cond_a

    .line 134
    invoke-virtual {v5}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 137
    move-result v9

    .line 138
    and-int/lit16 v9, v9, 0x400

    .line 140
    if-eqz v9, :cond_9

    .line 142
    add-int/lit8 v7, v7, 0x1

    .line 144
    if-ne v7, v8, :cond_6

    .line 146
    move-object v2, v5

    .line 147
    goto :goto_4

    .line 148
    :cond_6
    if-nez v4, :cond_7

    .line 150
    new-instance v4, Landroidx/compose/runtime/collection/d;

    .line 152
    const/16 v8, 0x10

    .line 154
    new-array v8, v8, [Landroidx/compose/ui/g0$d;

    .line 156
    invoke-direct {v4, v8, v6}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 159
    :cond_7
    if-eqz v2, :cond_8

    .line 161
    invoke-virtual {v4, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 164
    move-object v2, v3

    .line 165
    :cond_8
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 168
    :cond_9
    :goto_4
    invoke-virtual {v5}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 171
    move-result-object v5

    .line 172
    goto :goto_3

    .line 173
    :cond_a
    if-ne v7, v8, :cond_b

    .line 175
    goto :goto_2

    .line 176
    :cond_b
    invoke-static {v4}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 179
    move-result-object v2

    .line 180
    goto :goto_2

    .line 181
    :cond_c
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 184
    move-result-object v0

    .line 185
    goto :goto_1

    .line 186
    :cond_d
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 189
    move-result-object v1

    .line 190
    if-eqz v1, :cond_e

    .line 192
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 195
    move-result-object v0

    .line 196
    if-eqz v0, :cond_e

    .line 198
    invoke-virtual {v0}, Landroidx/compose/ui/node/k1;->q()Landroidx/compose/ui/g0$d;

    .line 201
    move-result-object v0

    .line 202
    goto/16 :goto_0

    .line 204
    :cond_e
    move-object v0, v3

    .line 205
    goto/16 :goto_0

    .line 207
    :cond_f
    sget-object v0, Landroidx/compose/ui/focus/w0;->Inactive:Landroidx/compose/ui/focus/w0;

    .line 209
    return-object v0
.end method

.method public v3(I)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/focus/z0;->w:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iput p1, p0, Landroidx/compose/ui/focus/z0;->w:I

    .line 8
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_2

    .line 14
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 25
    move-result-object p1

    .line 26
    if-ne p0, p1, :cond_2

    .line 28
    iget p1, p0, Landroidx/compose/ui/focus/z0;->w:I

    .line 30
    invoke-static {p1, p0}, Landroidx/compose/ui/focus/d1;->e(ILandroidx/compose/ui/node/h;)Z

    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_2

    .line 36
    sget-boolean p1, Landroidx/compose/ui/l;->g:Z

    .line 38
    const/4 v0, 0x1

    .line 39
    if-eqz p1, :cond_1

    .line 41
    invoke-static {p0, v0, v0}, Landroidx/compose/ui/focus/b1;->d(Landroidx/compose/ui/focus/z0;ZZ)Z

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 47
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 54
    move-result-object p1

    .line 55
    invoke-interface {p1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 58
    move-result-object p1

    .line 59
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 62
    move-result-object v0

    .line 63
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 66
    move-result-object v0

    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-interface {v0, v1}, Landroidx/compose/ui/focus/y;->v(Landroidx/compose/ui/focus/z0;)V

    .line 71
    if-eqz p1, :cond_2

    .line 73
    sget-object v0, Landroidx/compose/ui/focus/w0;->Active:Landroidx/compose/ui/focus/w0;

    .line 75
    sget-object v1, Landroidx/compose/ui/focus/w0;->Inactive:Landroidx/compose/ui/focus/w0;

    .line 77
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/focus/z0;->mc(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V

    .line 80
    return-void

    .line 81
    :cond_1
    invoke-static {p0, v0, v0}, Landroidx/compose/ui/focus/b1;->d(Landroidx/compose/ui/focus/z0;ZZ)Z

    .line 84
    :cond_2
    :goto_0
    return-void
.end method

.method public final vc()Ljava/lang/Integer;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/z0;->x:Ljava/lang/Integer;

    .line 3
    return-object v0
.end method

.method public final wc()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/focus/z0$b;->b:[I

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq v0, v2, :cond_1

    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq v0, v1, :cond_2

    .line 22
    const/4 v1, 0x4

    .line 23
    if-ne v0, v1, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 28
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 31
    throw v0

    .line 32
    :cond_1
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 34
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 37
    new-instance v2, Landroidx/compose/ui/focus/z0$c;

    .line 39
    invoke-direct {v2, v0, p0}, Landroidx/compose/ui/focus/z0$c;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/focus/z0;)V

    .line 42
    invoke-static {p0, v2}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 45
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 47
    if-eqz v0, :cond_3

    .line 49
    check-cast v0, Landroidx/compose/ui/focus/c0;

    .line 51
    invoke-interface {v0}, Landroidx/compose/ui/focus/c0;->Z()Z

    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_2

    .line 57
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 64
    move-result-object v0

    .line 65
    invoke-interface {v0, v1}, Landroidx/compose/ui/focus/s;->e(Z)V

    .line 68
    :cond_2
    :goto_0
    return-void

    .line 69
    :cond_3
    const-string v0, "focusProperties"

    .line 71
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 74
    const/4 v0, 0x0

    .line 75
    throw v0
.end method

.method public final xc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/focus/z0;->p:Z

    .line 3
    return v0
.end method

.method public final yc(Ljava/lang/Integer;)V
    .locals 0
    .param p1    # Ljava/lang/Integer;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/focus/z0;->x:Ljava/lang/Integer;

    .line 3
    return-void
.end method

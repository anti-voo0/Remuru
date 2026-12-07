.class public final Landroidx/compose/foundation/text/input/internal/e5;
.super Landroidx/compose/ui/node/m;
.source "TextFieldCoreModifier.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/node/v;
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldCoreModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,734:1\n1#2:735\n646#3:736\n635#3:737\n233#4:738\n85#5,5:739\n*S KotlinDebug\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode\n*L\n539#1:736\n539#1:737\n553#1:738\n221#1:739,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ea\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006Ba\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ#\u0010#\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008#\u0010$J#\u0010%\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008%\u0010$J\'\u0010+\u001a\u00020(2\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008+\u0010,J3\u00103\u001a\u000202*\u00020-2\u0006\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020(2\u0006\u0010\'\u001a\u00020&2\u0006\u00101\u001a\u000200H\u0002\u00a2\u0006\u0004\u00083\u00104J/\u0010;\u001a\u000202*\u0002052\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020&062\u0006\u0010:\u001a\u000209H\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u001b\u0010=\u001a\u000202*\u0002052\u0006\u0010:\u001a\u000209H\u0002\u00a2\u0006\u0004\u0008=\u0010>J\u000f\u0010?\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008?\u0010@J\u000f\u0010A\u001a\u000202H\u0016\u00a2\u0006\u0004\u0008A\u0010@Jg\u0010B\u001a\u0002022\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\u0008B\u0010\u001cJ#\u0010C\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008C\u0010$J\u0013\u0010E\u001a\u000202*\u00020DH\u0016\u00a2\u0006\u0004\u0008E\u0010FJ\u0017\u0010I\u001a\u0002022\u0006\u0010H\u001a\u00020GH\u0016\u00a2\u0006\u0004\u0008I\u0010JJ\u0013\u0010L\u001a\u000202*\u00020KH\u0016\u00a2\u0006\u0004\u0008L\u0010MR\u0016\u0010\u0008\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010OR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0016\u0010\r\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0016\u0010\u0012\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Y\u0010OR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR\u0018\u0010l\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008j\u0010kR\u0016\u0010p\u001a\u00020m8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010oR\u0016\u0010s\u001a\u00020(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008q\u0010rR\u0016\u0010t\u001a\u00020(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008r\u0010rR\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008v\u0010wR\u0014\u0010|\u001a\u00020y8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008z\u0010{R\u0014\u0010\u007f\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008}\u0010~\u00a8\u0006\u0080\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/e5;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/node/v;",
        "Landroidx/compose/ui/node/k2;",
        "",
        "isFocused",
        "isDragHovered",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "textFieldSelectionState",
        "Landroidx/compose/ui/graphics/x1;",
        "cursorBrush",
        "writeable",
        "Landroidx/compose/foundation/m6;",
        "scrollState",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "toolbarRequester",
        "Landroidx/compose/foundation/text/selection/b0;",
        "platformSelectionBehaviors",
        "<init>",
        "(ZZLandroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/graphics/x1;ZLandroidx/compose/foundation/m6;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/text/contextmenu/modifier/u;Landroidx/compose/foundation/text/selection/b0;)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "Gc",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Ec",
        "Landroidx/compose/ui/text/t4;",
        "currSelection",
        "",
        "currContainerSize",
        "currTextLayoutSize",
        "Ac",
        "(JII)I",
        "Landroidx/compose/ui/unit/e;",
        "containerSize",
        "textLayoutSize",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "",
        "Lc",
        "(Landroidx/compose/ui/unit/e;IIJLandroidx/compose/ui/unit/x;)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Lkotlin/Pair;",
        "Landroidx/compose/foundation/text/input/t;",
        "highlight",
        "Landroidx/compose/ui/text/m4;",
        "textLayoutResult",
        "Bc",
        "(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/Pair;Landroidx/compose/ui/text/m4;)V",
        "Cc",
        "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;)V",
        "Ic",
        "()V",
        "Pb",
        "Kc",
        "i",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "t0",
        "(Landroidx/compose/ui/layout/j0;)V",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "s",
        "Z",
        "t",
        "u",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "v",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "w",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "x",
        "Landroidx/compose/ui/graphics/x1;",
        "y",
        "z",
        "Landroidx/compose/foundation/m6;",
        "A",
        "Landroidx/compose/foundation/gestures/u3;",
        "B",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "C",
        "Landroidx/compose/foundation/text/selection/b0;",
        "Landroidx/compose/foundation/text/input/internal/d1;",
        "D",
        "Landroidx/compose/foundation/text/input/internal/d1;",
        "cursorAnimation",
        "Lkotlinx/coroutines/m2;",
        "E",
        "Lkotlinx/coroutines/m2;",
        "changeObserverJob",
        "F",
        "Landroidx/compose/ui/text/t4;",
        "previousSelection",
        "Lo0/j;",
        "G",
        "Lo0/j;",
        "previousCursorRect",
        "H",
        "I",
        "previousTextLayoutSize",
        "previousContainerSize",
        "Landroidx/compose/foundation/text/input/internal/selection/i;",
        "L",
        "Landroidx/compose/foundation/text/input/internal/selection/i;",
        "textFieldMagnifierNode",
        "Landroidx/compose/foundation/text/contextmenu/modifier/s;",
        "M",
        "Landroidx/compose/foundation/text/contextmenu/modifier/s;",
        "textContextMenuToolbarHandlerNode",
        "Dc",
        "()Z",
        "showCursor",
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
        "SMAP\nTextFieldCoreModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,734:1\n1#2:735\n646#3:736\n635#3:737\n233#4:738\n85#5,5:739\n*S KotlinDebug\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode\n*L\n539#1:736\n539#1:737\n553#1:738\n221#1:739,5\n*E\n"
    }
.end annotation


# static fields
.field public static final Q:I = 0x8


# instance fields
.field private A:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private B:Landroidx/compose/foundation/text/contextmenu/modifier/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private C:Landroidx/compose/foundation/text/selection/b0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private D:Landroidx/compose/foundation/text/input/internal/d1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private E:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private F:Landroidx/compose/ui/text/t4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private G:Lo0/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private H:I

.field private I:I

.field private final L:Landroidx/compose/foundation/text/input/internal/selection/i;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final M:Landroidx/compose/foundation/text/contextmenu/modifier/s;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Z

.field private t:Z

.field private u:Landroidx/compose/foundation/text/input/internal/d7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:Landroidx/compose/foundation/text/input/internal/n7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:Landroidx/compose/foundation/text/input/internal/selection/a0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private x:Landroidx/compose/ui/graphics/x1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private y:Z

.field private z:Landroidx/compose/foundation/m6;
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

.method public constructor <init>(ZZLandroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/graphics/x1;ZLandroidx/compose/foundation/m6;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/text/contextmenu/modifier/u;Landroidx/compose/foundation/text/selection/b0;)V
    .locals 0
    .param p3    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/text/contextmenu/modifier/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/foundation/text/selection/b0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/e5;->s:Z

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/text/input/internal/e5;->t:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/e5;->u:Landroidx/compose/foundation/text/input/internal/d7;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/e5;->v:Landroidx/compose/foundation/text/input/internal/n7;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/e5;->w:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/text/input/internal/e5;->x:Landroidx/compose/ui/graphics/x1;

    .line 16
    iput-boolean p7, p0, Landroidx/compose/foundation/text/input/internal/e5;->y:Z

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/text/input/internal/e5;->z:Landroidx/compose/foundation/m6;

    .line 20
    iput-object p9, p0, Landroidx/compose/foundation/text/input/internal/e5;->A:Landroidx/compose/foundation/gestures/u3;

    .line 22
    iput-object p10, p0, Landroidx/compose/foundation/text/input/internal/e5;->B:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 24
    iput-object p11, p0, Landroidx/compose/foundation/text/input/internal/e5;->C:Landroidx/compose/foundation/text/selection/b0;

    .line 26
    new-instance p6, Lo0/j;

    .line 28
    const/high16 p7, -0x40800000    # -1.0f

    .line 30
    invoke-direct {p6, p7, p7, p7, p7}, Lo0/j;-><init>(FFFF)V

    .line 33
    iput-object p6, p0, Landroidx/compose/foundation/text/input/internal/e5;->G:Lo0/j;

    .line 35
    if-nez p1, :cond_1

    .line 37
    if-eqz p2, :cond_0

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p1, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 43
    :goto_1
    invoke-static {p4, p5, p3, p1}, Landroidx/compose/foundation/text/input/internal/selection/a;->a(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)Landroidx/compose/foundation/text/input/internal/selection/i;

    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 50
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/e5;->L:Landroidx/compose/foundation/text/input/internal/selection/i;

    .line 52
    new-instance p1, Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 54
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/e5;->B:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 56
    new-instance p3, Landroidx/compose/foundation/text/input/internal/e5$b;

    .line 58
    const/4 p4, 0x0

    .line 59
    invoke-direct {p3, p0, p4}, Landroidx/compose/foundation/text/input/internal/e5$b;-><init>(Landroidx/compose/foundation/text/input/internal/e5;Lkotlin/coroutines/Continuation;)V

    .line 62
    new-instance p5, Landroidx/compose/foundation/text/input/internal/e5$c;

    .line 64
    invoke-direct {p5, p0, p4}, Landroidx/compose/foundation/text/input/internal/e5$c;-><init>(Landroidx/compose/foundation/text/input/internal/e5;Lkotlin/coroutines/Continuation;)V

    .line 67
    new-instance p4, Landroidx/compose/foundation/text/input/internal/b5;

    .line 69
    invoke-direct {p4, p0}, Landroidx/compose/foundation/text/input/internal/b5;-><init>(Landroidx/compose/foundation/text/input/internal/e5;)V

    .line 72
    invoke-direct {p1, p2, p3, p5, p4}, Landroidx/compose/foundation/text/contextmenu/modifier/s;-><init>(Landroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 75
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 78
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/e5;->M:Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 80
    return-void
.end method

.method private final Ac(JII)I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->F:Landroidx/compose/ui/text/t4;

    .line 3
    if-eqz v0, :cond_3

    .line 5
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 12
    move-result-wide v2

    .line 13
    const-wide v4, 0xffffffffL

    .line 18
    and-long/2addr v2, v4

    .line 19
    long-to-int v0, v2

    .line 20
    if-ne v1, v0, :cond_3

    .line 22
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->F:Landroidx/compose/ui/text/t4;

    .line 24
    if-eqz v0, :cond_2

    .line 26
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 33
    move-result-wide v2

    .line 34
    const/16 v0, 0x20

    .line 36
    shr-long/2addr v2, v0

    .line 37
    long-to-int v0, v2

    .line 38
    if-ne v1, v0, :cond_2

    .line 40
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->H:I

    .line 42
    if-ne p4, v0, :cond_1

    .line 44
    iget p4, p0, Landroidx/compose/foundation/text/input/internal/e5;->I:I

    .line 46
    if-eq p3, p4, :cond_0

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p1, -0x1

    .line 50
    return p1

    .line 51
    :cond_1
    :goto_0
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 54
    move-result p1

    .line 55
    return p1

    .line 56
    :cond_2
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 59
    move-result p1

    .line 60
    return p1

    .line 61
    :cond_3
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 64
    move-result p1

    .line 65
    return p1
.end method

.method private final Bc(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/Pair;Landroidx/compose/ui/text/m4;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Pair<",
            "Landroidx/compose/foundation/text/input/t;",
            "Landroidx/compose/ui/text/t4;",
            ">;",
            "Landroidx/compose/ui/text/m4;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/compose/foundation/text/input/t;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/t;->i()I

    .line 10
    move-result v0

    .line 11
    invoke-virtual {p2}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Landroidx/compose/ui/text/t4;

    .line 17
    invoke-virtual {p2}, Landroidx/compose/ui/text/t4;->r()J

    .line 20
    move-result-wide v1

    .line 21
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_0

    .line 27
    return-void

    .line 28
    :cond_0
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 31
    move-result p2

    .line 32
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 35
    move-result v1

    .line 36
    invoke-virtual {p3, p2, v1}, Landroidx/compose/ui/text/m4;->A(II)Landroidx/compose/ui/graphics/d4;

    .line 39
    move-result-object v3

    .line 40
    sget-object p2, Landroidx/compose/foundation/text/input/t;->b:Landroidx/compose/foundation/text/input/t$a;

    .line 42
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-static {}, Landroidx/compose/foundation/text/input/t;->a()I

    .line 48
    move-result p2

    .line 49
    if-ne v0, p2, :cond_3

    .line 51
    invoke-virtual {p3}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p2}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->s()Landroidx/compose/ui/graphics/x1;

    .line 62
    move-result-object v4

    .line 63
    if-eqz v4, :cond_1

    .line 65
    const/4 v7, 0x0

    .line 66
    const/4 v8, 0x0

    .line 67
    const v5, 0x3e4ccccd    # 0.2f

    .line 70
    const/4 v6, 0x0

    .line 71
    const/16 v9, 0x38

    .line 73
    const/4 v10, 0x0

    .line 74
    move-object v2, p1

    .line 75
    invoke-static/range {v2 .. v10}, Landroidx/compose/ui/graphics/drawscope/f;->Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 78
    return-void

    .line 79
    :cond_1
    move-object v2, p1

    .line 80
    invoke-virtual {p3}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Landroidx/compose/ui/text/v4;->t()J

    .line 91
    move-result-wide p1

    .line 92
    const-wide/16 v0, 0x10

    .line 94
    cmp-long p3, p1, v0

    .line 96
    if-eqz p3, :cond_2

    .line 98
    :goto_0
    move-wide v4, p1

    .line 99
    goto :goto_1

    .line 100
    :cond_2
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 102
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 108
    move-result-wide p1

    .line 109
    goto :goto_0

    .line 110
    :goto_1
    invoke-static {v4, v5}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 113
    move-result p1

    .line 114
    const p2, 0x3e4ccccd    # 0.2f

    .line 117
    mul-float v6, p1, p2

    .line 119
    const/4 v8, 0x0

    .line 120
    const/4 v9, 0x0

    .line 121
    const/4 v7, 0x0

    .line 122
    const/16 v10, 0xe

    .line 124
    const/4 v11, 0x0

    .line 125
    invoke-static/range {v4 .. v11}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 128
    move-result-wide v4

    .line 129
    const/4 v8, 0x0

    .line 130
    const/4 v9, 0x0

    .line 131
    const/4 v6, 0x0

    .line 132
    const/4 v7, 0x0

    .line 133
    const/16 v10, 0x3c

    .line 135
    invoke-static/range {v2 .. v11}, Landroidx/compose/ui/graphics/drawscope/f;->m2(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 138
    return-void

    .line 139
    :cond_3
    move-object v2, p1

    .line 140
    invoke-static {}, Landroidx/compose/foundation/text/selection/x5;->c()Landroidx/compose/runtime/g6;

    .line 143
    move-result-object p1

    .line 144
    invoke-static {p0, p1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 147
    move-result-object p1

    .line 148
    check-cast p1, Landroidx/compose/foundation/text/selection/v5;

    .line 150
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/v5;->a()J

    .line 153
    move-result-wide v4

    .line 154
    const/4 v8, 0x0

    .line 155
    const/4 v9, 0x0

    .line 156
    const/4 v6, 0x0

    .line 157
    const/4 v7, 0x0

    .line 158
    const/16 v10, 0x3c

    .line 160
    const/4 v11, 0x0

    .line 161
    invoke-static/range {v2 .. v11}, Landroidx/compose/ui/graphics/drawscope/f;->m2(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 164
    return-void
.end method

.method private final Cc(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;)V
    .locals 1

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 8
    move-result-object p1

    .line 9
    sget-object v0, Landroidx/compose/ui/text/r4;->a:Landroidx/compose/ui/text/r4;

    .line 11
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/text/r4;->a(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/text/m4;)V

    .line 14
    return-void
.end method

.method private final Dc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->y:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->s:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->t:Z

    .line 11
    if-eqz v0, :cond_1

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->x:Landroidx/compose/ui/graphics/x1;

    .line 15
    invoke-static {v0}, Landroidx/compose/foundation/text/input/internal/z4;->b(Landroidx/compose/ui/graphics/x1;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method private final Ec(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 8

    .prologue
    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const v3, 0x7fffffff

    .line 7
    const/16 v6, 0xd

    .line 9
    const/4 v7, 0x0

    .line 10
    move-wide v0, p3

    .line 11
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 14
    move-result-wide p3

    .line 15
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 22
    move-result p3

    .line 23
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 26
    move-result p4

    .line 27
    invoke-static {p3, p4}, Ljava/lang/Math;->min(II)I

    .line 30
    move-result v1

    .line 31
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 34
    move-result v2

    .line 35
    new-instance v4, Landroidx/compose/foundation/text/input/internal/a5;

    .line 37
    invoke-direct {v4, p0, v1, p2, p1}, Landroidx/compose/foundation/text/input/internal/a5;-><init>(Landroidx/compose/foundation/text/input/internal/e5;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;)V

    .line 40
    const/4 v6, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v5, 0x4

    .line 43
    move-object v0, p1

    .line 44
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method private static final Fc(Landroidx/compose/foundation/text/input/internal/e5;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 4
    move-result v3

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->v:Landroidx/compose/foundation/text/input/internal/n7;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 14
    move-result-wide v4

    .line 15
    invoke-interface {p3}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 18
    move-result-object v6

    .line 19
    move-object v0, p0

    .line 20
    move v2, p1

    .line 21
    move-object v1, p4

    .line 22
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/e5;->Lc(Landroidx/compose/ui/unit/e;IIJLandroidx/compose/ui/unit/x;)V

    .line 25
    iget-object p0, v0, Landroidx/compose/foundation/text/input/internal/e5;->z:Landroidx/compose/foundation/m6;

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/m6;->E()I

    .line 30
    move-result p0

    .line 31
    neg-int v2, p0

    .line 32
    const/4 v5, 0x4

    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    move-object v0, v1

    .line 37
    move-object v1, p2

    .line 38
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    return-object p0
.end method

.method private final Gc(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 8

    .prologue
    .line 1
    const/4 v4, 0x0

    .line 2
    const v5, 0x7fffffff

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v6, 0x7

    .line 8
    const/4 v7, 0x0

    .line 9
    move-wide v0, p3

    .line 10
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 13
    move-result-wide p3

    .line 14
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 21
    move-result p3

    .line 22
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 25
    move-result p4

    .line 26
    invoke-static {p3, p4}, Ljava/lang/Math;->min(II)I

    .line 29
    move-result v2

    .line 30
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 33
    move-result v1

    .line 34
    new-instance v4, Landroidx/compose/foundation/text/input/internal/c5;

    .line 36
    invoke-direct {v4, p0, v2, p2, p1}, Landroidx/compose/foundation/text/input/internal/c5;-><init>(Landroidx/compose/foundation/text/input/internal/e5;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;)V

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v5, 0x4

    .line 42
    move-object v0, p1

    .line 43
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method private static final Hc(Landroidx/compose/foundation/text/input/internal/e5;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 4
    move-result v3

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->v:Landroidx/compose/foundation/text/input/internal/n7;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 14
    move-result-wide v4

    .line 15
    invoke-interface {p3}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 18
    move-result-object v6

    .line 19
    move-object v0, p0

    .line 20
    move v2, p1

    .line 21
    move-object v1, p4

    .line 22
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/e5;->Lc(Landroidx/compose/ui/unit/e;IIJLandroidx/compose/ui/unit/x;)V

    .line 25
    iget-object p0, v0, Landroidx/compose/foundation/text/input/internal/e5;->z:Landroidx/compose/foundation/m6;

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/m6;->E()I

    .line 30
    move-result p0

    .line 31
    neg-int v3, p0

    .line 32
    const/4 v5, 0x4

    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v2, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    move-object v0, v1

    .line 37
    move-object v1, p2

    .line 38
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    return-object p0
.end method

.method private final Ic()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->D:Landroidx/compose/foundation/text/input/internal/d1;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/text/input/internal/d1;

    .line 7
    invoke-static {}, Landroidx/compose/ui/platform/o1;->l()Landroidx/compose/runtime/g6;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {p0, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/Boolean;

    .line 17
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    move-result v1

    .line 21
    invoke-direct {v0, v1}, Landroidx/compose/foundation/text/input/internal/d1;-><init>(Z)V

    .line 24
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->D:Landroidx/compose/foundation/text/input/internal/d1;

    .line 26
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 29
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 32
    move-result-object v2

    .line 33
    new-instance v5, Landroidx/compose/foundation/text/input/internal/e5$a;

    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-direct {v5, p0, v0}, Landroidx/compose/foundation/text/input/internal/e5$a;-><init>(Landroidx/compose/foundation/text/input/internal/e5;Lkotlin/coroutines/Continuation;)V

    .line 39
    const/4 v6, 0x3

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->E:Lkotlinx/coroutines/m2;

    .line 49
    return-void
.end method

.method private static final Jc(Landroidx/compose/foundation/text/input/internal/e5;Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->w:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->k0()Lo0/j;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 17
    move-result-object v0

    .line 18
    :cond_0
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/e5;->u:Landroidx/compose/foundation/text/input/internal/d7;

    .line 20
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/d7;->k()Landroidx/compose/ui/layout/j0;

    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_1

    .line 26
    invoke-static {v0, p0, p1}, Landroidx/compose/foundation/text/contextmenu/modifier/q;->c(Lo0/j;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    const-string p0, "Required value was null."

    .line 33
    invoke-static {p0}, Landroidx/compose/foundation/internal/g;->j(Ljava/lang/String;)Ljava/lang/Void;

    .line 36
    new-instance p0, Lkotlin/KotlinNothingValueException;

    .line 38
    invoke-direct {p0}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 41
    throw p0
.end method

.method private final Lc(Landroidx/compose/ui/unit/e;IIJLandroidx/compose/ui/unit/x;)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->z:Landroidx/compose/foundation/m6;

    .line 3
    invoke-virtual {v0, p2}, Landroidx/compose/foundation/m6;->L(I)V

    .line 6
    sub-int v0, p3, p2

    .line 8
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e5;->z:Landroidx/compose/foundation/m6;

    .line 10
    invoke-virtual {v1, v0}, Landroidx/compose/foundation/m6;->J(I)V

    .line 13
    invoke-direct {p0, p4, p5, p2, p3}, Landroidx/compose/foundation/text/input/internal/e5;->Ac(JII)I

    .line 16
    move-result v0

    .line 17
    if-ltz v0, :cond_c

    .line 19
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/e5;->Dc()Z

    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_0

    .line 25
    goto/16 :goto_7

    .line 27
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e5;->u:Landroidx/compose/foundation/text/input/internal/d7;

    .line 29
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 32
    move-result-object v1

    .line 33
    if-nez v1, :cond_1

    .line 35
    goto/16 :goto_7

    .line 37
    :cond_1
    new-instance v2, Lkotlin/ranges/IntRange;

    .line 39
    invoke-virtual {v1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v3}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v3}, Landroidx/compose/ui/text/f;->length()I

    .line 50
    move-result v3

    .line 51
    const/4 v4, 0x0

    .line 52
    const/4 v5, 0x1

    .line 53
    invoke-direct {v2, v4, v3, v5}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 56
    invoke-static {v0, v2}, Lkotlin/ranges/RangesKt;->J(ILkotlin/ranges/ClosedRange;)I

    .line 59
    move-result v0

    .line 60
    invoke-virtual {v1, v0}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 63
    move-result-object v0

    .line 64
    sget-object v1, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 66
    if-ne p6, v1, :cond_2

    .line 68
    move p6, v5

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    move p6, v4

    .line 71
    :goto_0
    invoke-static {p1, v0, p6, p3}, Landroidx/compose/foundation/text/input/internal/z4;->a(Landroidx/compose/ui/unit/e;Lo0/j;ZI)Lo0/j;

    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 78
    move-result p6

    .line 79
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e5;->G:Lo0/j;

    .line 81
    invoke-virtual {v1}, Lo0/j;->t()F

    .line 84
    move-result v1

    .line 85
    cmpg-float p6, p6, v1

    .line 87
    if-nez p6, :cond_4

    .line 89
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 92
    move-result p6

    .line 93
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e5;->G:Lo0/j;

    .line 95
    invoke-virtual {v1}, Lo0/j;->B()F

    .line 98
    move-result v1

    .line 99
    cmpg-float p6, p6, v1

    .line 101
    if-nez p6, :cond_4

    .line 103
    iget p6, p0, Landroidx/compose/foundation/text/input/internal/e5;->H:I

    .line 105
    if-eq p3, p6, :cond_3

    .line 107
    goto :goto_1

    .line 108
    :cond_3
    move-wide p5, p4

    .line 109
    move p4, v4

    .line 110
    goto :goto_2

    .line 111
    :cond_4
    :goto_1
    move-wide p5, p4

    .line 112
    move p4, v5

    .line 113
    :goto_2
    if-nez p4, :cond_5

    .line 115
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/e5;->I:I

    .line 117
    if-eq p2, v1, :cond_c

    .line 119
    :cond_5
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e5;->A:Landroidx/compose/foundation/gestures/u3;

    .line 121
    sget-object v2, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 123
    if-ne v1, v2, :cond_6

    .line 125
    move v4, v5

    .line 126
    :cond_6
    if-eqz v4, :cond_7

    .line 128
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 131
    move-result v1

    .line 132
    goto :goto_3

    .line 133
    :cond_7
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 136
    move-result v1

    .line 137
    :goto_3
    if-eqz v4, :cond_8

    .line 139
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 142
    move-result v2

    .line 143
    goto :goto_4

    .line 144
    :cond_8
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 147
    move-result v2

    .line 148
    :goto_4
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/e5;->z:Landroidx/compose/foundation/m6;

    .line 150
    invoke-virtual {v3}, Landroidx/compose/foundation/m6;->E()I

    .line 153
    move-result v3

    .line 154
    add-int v4, v3, p2

    .line 156
    int-to-float v4, v4

    .line 157
    cmpl-float v5, v2, v4

    .line 159
    if-lez v5, :cond_9

    .line 161
    :goto_5
    sub-float/2addr v2, v4

    .line 162
    goto :goto_6

    .line 163
    :cond_9
    int-to-float v3, v3

    .line 164
    cmpg-float v5, v1, v3

    .line 166
    if-gez v5, :cond_a

    .line 168
    sub-float v6, v2, v1

    .line 170
    int-to-float v7, p2

    .line 171
    cmpl-float v6, v6, v7

    .line 173
    if-lez v6, :cond_a

    .line 175
    goto :goto_5

    .line 176
    :cond_a
    if-gez v5, :cond_b

    .line 178
    sub-float/2addr v2, v1

    .line 179
    int-to-float v4, p2

    .line 180
    cmpg-float v2, v2, v4

    .line 182
    if-gtz v2, :cond_b

    .line 184
    sub-float v2, v1, v3

    .line 186
    goto :goto_6

    .line 187
    :cond_b
    const/4 v2, 0x0

    .line 188
    :goto_6
    invoke-static {p5, p6}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 191
    move-result-object p5

    .line 192
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/e5;->F:Landroidx/compose/ui/text/t4;

    .line 194
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/e5;->G:Lo0/j;

    .line 196
    iput p2, p0, Landroidx/compose/foundation/text/input/internal/e5;->I:I

    .line 198
    iput p3, p0, Landroidx/compose/foundation/text/input/internal/e5;->H:I

    .line 200
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 203
    move-result-object v3

    .line 204
    sget-object v5, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 206
    new-instance p1, Landroidx/compose/foundation/text/input/internal/e5$d;

    .line 208
    const/4 p6, 0x0

    .line 209
    move-object p2, p0

    .line 210
    move-object p5, v0

    .line 211
    move p3, v2

    .line 212
    invoke-direct/range {p1 .. p6}, Landroidx/compose/foundation/text/input/internal/e5$d;-><init>(Landroidx/compose/foundation/text/input/internal/e5;FZLo0/j;Lkotlin/coroutines/Continuation;)V

    .line 215
    const/4 v8, 0x0

    .line 216
    const/4 v4, 0x0

    .line 217
    const/4 v7, 0x1

    .line 218
    move-object v6, p1

    .line 219
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 222
    :cond_c
    :goto_7
    return-void
.end method

.method public static synthetic rc(Landroidx/compose/foundation/text/input/internal/e5;Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/e5;->Jc(Landroidx/compose/foundation/text/input/internal/e5;Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic sc(Landroidx/compose/foundation/text/input/internal/e5;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/e5;->Fc(Landroidx/compose/foundation/text/input/internal/e5;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic tc(Landroidx/compose/foundation/text/input/internal/e5;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/e5;->Hc(Landroidx/compose/foundation/text/input/internal/e5;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic uc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/input/internal/d1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/e5;->D:Landroidx/compose/foundation/text/input/internal/d1;

    .line 3
    return-object p0
.end method

.method public static final synthetic vc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/selection/b0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/e5;->C:Landroidx/compose/foundation/text/selection/b0;

    .line 3
    return-object p0
.end method

.method public static final synthetic wc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/m6;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/e5;->z:Landroidx/compose/foundation/m6;

    .line 3
    return-object p0
.end method

.method public static final synthetic xc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/input/internal/selection/a0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/e5;->w:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    return-object p0
.end method

.method public static final synthetic yc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/input/internal/n7;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/e5;->v:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    return-object p0
.end method

.method public static final synthetic zc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/input/internal/d7;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/e5;->u:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    return-object p0
.end method


# virtual methods
.method public final Kc(ZZLandroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/graphics/x1;ZLandroidx/compose/foundation/m6;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/text/contextmenu/modifier/u;Landroidx/compose/foundation/text/selection/b0;)V
    .locals 16
    .param p3    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/text/contextmenu/modifier/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/foundation/text/selection/b0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p4

    .line 11
    move-object/from16 v5, p5

    .line 13
    move-object/from16 v6, p8

    .line 15
    move-object/from16 v7, p10

    .line 17
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/e5;->Dc()Z

    .line 20
    move-result v8

    .line 21
    iget-boolean v9, v0, Landroidx/compose/foundation/text/input/internal/e5;->s:Z

    .line 23
    iget-object v10, v0, Landroidx/compose/foundation/text/input/internal/e5;->v:Landroidx/compose/foundation/text/input/internal/n7;

    .line 25
    iget-object v11, v0, Landroidx/compose/foundation/text/input/internal/e5;->u:Landroidx/compose/foundation/text/input/internal/d7;

    .line 27
    iget-object v12, v0, Landroidx/compose/foundation/text/input/internal/e5;->w:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 29
    iget-object v13, v0, Landroidx/compose/foundation/text/input/internal/e5;->z:Landroidx/compose/foundation/m6;

    .line 31
    iput-boolean v1, v0, Landroidx/compose/foundation/text/input/internal/e5;->s:Z

    .line 33
    iput-boolean v2, v0, Landroidx/compose/foundation/text/input/internal/e5;->t:Z

    .line 35
    iput-object v3, v0, Landroidx/compose/foundation/text/input/internal/e5;->u:Landroidx/compose/foundation/text/input/internal/d7;

    .line 37
    iput-object v4, v0, Landroidx/compose/foundation/text/input/internal/e5;->v:Landroidx/compose/foundation/text/input/internal/n7;

    .line 39
    iput-object v5, v0, Landroidx/compose/foundation/text/input/internal/e5;->w:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 41
    move-object/from16 v14, p6

    .line 43
    iput-object v14, v0, Landroidx/compose/foundation/text/input/internal/e5;->x:Landroidx/compose/ui/graphics/x1;

    .line 45
    move/from16 v14, p7

    .line 47
    iput-boolean v14, v0, Landroidx/compose/foundation/text/input/internal/e5;->y:Z

    .line 49
    iput-object v6, v0, Landroidx/compose/foundation/text/input/internal/e5;->z:Landroidx/compose/foundation/m6;

    .line 51
    move-object/from16 v14, p9

    .line 53
    iput-object v14, v0, Landroidx/compose/foundation/text/input/internal/e5;->A:Landroidx/compose/foundation/gestures/u3;

    .line 55
    iput-object v7, v0, Landroidx/compose/foundation/text/input/internal/e5;->B:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 57
    move-object/from16 v14, p11

    .line 59
    iput-object v14, v0, Landroidx/compose/foundation/text/input/internal/e5;->C:Landroidx/compose/foundation/text/selection/b0;

    .line 61
    iget-object v14, v0, Landroidx/compose/foundation/text/input/internal/e5;->L:Landroidx/compose/foundation/text/input/internal/selection/i;

    .line 63
    const/4 v15, 0x1

    .line 64
    if-nez v1, :cond_1

    .line 66
    if-eqz v2, :cond_0

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    const/4 v1, 0x0

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    :goto_0
    move v1, v15

    .line 72
    :goto_1
    invoke-virtual {v14, v4, v5, v3, v1}, Landroidx/compose/foundation/text/input/internal/selection/i;->rc(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)V

    .line 75
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/e5;->M:Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 77
    invoke-virtual {v1, v7}, Landroidx/compose/foundation/text/contextmenu/modifier/s;->Ec(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V

    .line 80
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/e5;->Dc()Z

    .line 83
    move-result v1

    .line 84
    if-nez v1, :cond_3

    .line 86
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/e5;->E:Lkotlinx/coroutines/m2;

    .line 88
    const/4 v2, 0x0

    .line 89
    if-eqz v1, :cond_2

    .line 91
    invoke-static {v1, v2, v15, v2}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 94
    :cond_2
    iput-object v2, v0, Landroidx/compose/foundation/text/input/internal/e5;->E:Lkotlinx/coroutines/m2;

    .line 96
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/e5;->D:Landroidx/compose/foundation/text/input/internal/d1;

    .line 98
    if-eqz v1, :cond_5

    .line 100
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/d1;->c()V

    .line 103
    goto :goto_2

    .line 104
    :cond_3
    if-eqz v9, :cond_4

    .line 106
    invoke-static {v10, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_4

    .line 112
    if-nez v8, :cond_5

    .line 114
    :cond_4
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/e5;->Ic()V

    .line 117
    :cond_5
    :goto_2
    invoke-static {v10, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_7

    .line 123
    invoke-static {v11, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    move-result v1

    .line 127
    if-eqz v1, :cond_7

    .line 129
    invoke-static {v12, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_7

    .line 135
    invoke-static {v13, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    move-result v1

    .line 139
    if-nez v1, :cond_6

    .line 141
    goto :goto_3

    .line 142
    :cond_6
    return-void

    .line 143
    :cond_7
    :goto_3
    invoke-static {v0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->f1()V

    .line 150
    return-void
.end method

.method public Pb()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->s:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/e5;->Dc()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/e5;->Ic()V

    .line 14
    :cond_0
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 7
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->v:Landroidx/compose/foundation/text/input/internal/n7;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e5;->u:Landroidx/compose/foundation/text/input/internal/d7;

    .line 12
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_0

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->e()Lkotlin/Pair;

    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    invoke-direct {p0, p1, v2, v1}, Landroidx/compose/foundation/text/input/internal/e5;->Bc(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/Pair;Landroidx/compose/ui/text/m4;)V

    .line 28
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 31
    move-result-wide v2

    .line 32
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_3

    .line 38
    invoke-direct {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/e5;->Cc(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;)V

    .line 41
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->j()Z

    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 47
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/e5;->x:Landroidx/compose/ui/graphics/x1;

    .line 49
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/e5;->Dc()Z

    .line 52
    move-result v4

    .line 53
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/e5;->D:Landroidx/compose/foundation/text/input/internal/d1;

    .line 55
    iget-object v6, p0, Landroidx/compose/foundation/text/input/internal/e5;->w:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 57
    move-object v1, p0

    .line 58
    move-object v2, p1

    .line 59
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/text/input/internal/z4;->d(Landroidx/compose/foundation/text/input/internal/e5;Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;ZLandroidx/compose/foundation/text/input/internal/d1;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 62
    move-object p1, v1

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    move-object v2, p1

    .line 65
    move-object p1, p0

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    move-object v2, p1

    .line 68
    move-object p1, p0

    .line 69
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->j()Z

    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_4

    .line 75
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 78
    move-result-wide v3

    .line 79
    invoke-static {p0, v2, v3, v4, v1}, Landroidx/compose/foundation/text/input/internal/z4;->e(Landroidx/compose/foundation/text/input/internal/e5;Landroidx/compose/ui/graphics/drawscope/f;JLandroidx/compose/ui/text/m4;)V

    .line 82
    :cond_4
    invoke-direct {p0, v2, v1}, Landroidx/compose/foundation/text/input/internal/e5;->Cc(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;)V

    .line 85
    :goto_0
    iget-object v0, p1, Landroidx/compose/foundation/text/input/internal/e5;->L:Landroidx/compose/foundation/text/input/internal/selection/i;

    .line 87
    invoke-virtual {v0, v2}, Landroidx/compose/foundation/text/input/internal/selection/i;->S(Landroidx/compose/ui/graphics/drawscope/c;)V

    .line 90
    return-void
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->A:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/e5;->Gc(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/e5;->Ec(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public t0(Landroidx/compose/ui/layout/j0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->u:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/internal/d7;->o(Landroidx/compose/ui/layout/j0;)V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->L:Landroidx/compose/foundation/text/input/internal/selection/i;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/internal/selection/i;->t0(Landroidx/compose/ui/layout/j0;)V

    .line 11
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e5;->L:Landroidx/compose/foundation/text/input/internal/selection/i;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/internal/selection/i;->w0(Landroidx/compose/ui/semantics/k0;)V

    .line 6
    return-void
.end method
